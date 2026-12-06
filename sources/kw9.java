// default package

import android.app.ApplicationExitInfo;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.telegram.messenger.voip.NativeInstance;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.RtpParameters;
import org.webrtc.RtpReceiver;
import org.webrtc.RtpSender;
import org.webrtc.RtpTransceiver;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class kw9 implements lw9, NativeInstance.AudioLevelsCallback, la4, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativePointerRunnable, dz9, ov2, td, nwb, owb, ota, pta, Continuation, ly4 {
    public final /* synthetic */ byte a;

    public static /* bridge */ /* synthetic */ ApplicationExitInfo b(Object obj) {
        return (ApplicationExitInfo) obj;
    }

    public static /* synthetic */ void f(String str, Object obj, Throwable th) {
        throw new RuntimeException(str + obj, th);
    }

    @Override // lw9
    public final void a(int i) {
        switch (this.a) {
            case 0:
                eqd.e.b(i == 0 ? ew9.b : ew9.c);
                return;
            default:
                tv5 tv5Var = eqd.f;
                int i2 = mw9.d[i];
                synchronized (tv5Var) {
                    tv5Var.b = i2;
                    tv5Var.a = true;
                    eja.a.edit().putInt("round_video_video_bitrate", i2).apply();
                }
                return;
        }
    }

    @Override // ov2
    public final void accept(Object obj) {
        ((yz9) obj).b.release();
    }

    @Override // dz9
    public final Object apply(Object obj) {
        Cursor rawQuery = ((SQLiteDatabase) obj).rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]);
        try {
            ArrayList arrayList = new ArrayList();
            while (rawQuery.moveToNext()) {
                f27 a = wb0.a();
                a.n0(rawQuery.getString(1));
                a.d = nt8.b(rawQuery.getInt(2));
                String string = rawQuery.getString(3);
                a.c = string == null ? null : Base64.decode(string, 0);
                arrayList.add(a.m());
            }
            return arrayList;
        } finally {
            rawQuery.close();
        }
    }

    @Override // pta
    public final void c(Object obj, float f) {
        hfa hfaVar = (hfa) obj;
        hfaVar.n = f;
        hfaVar.invalidate();
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        RtpParameters lambda$getParameters$0;
        String lambda$id$1;
        String lambda$id$6;
        RtpParameters lambda$getParameters$5;
        List lambda$getStreams$3;
        RtpTransceiver.RtpTransceiverDirection lambda$getCurrentDirection$4;
        String lambda$getMid$1;
        Boolean lambda$isStopped$2;
        RtpTransceiver.RtpTransceiverDirection lambda$getDirection$3;
        MediaStreamTrack.MediaType lambda$getMediaType$0;
        switch (this.a) {
            case 4:
                lambda$getParameters$0 = RtpReceiver.lambda$getParameters$0(j);
                return lambda$getParameters$0;
            case 5:
                lambda$id$1 = RtpReceiver.lambda$id$1(j);
                return lambda$id$1;
            case 6:
                lambda$id$6 = RtpSender.lambda$id$6(j);
                return lambda$id$6;
            case 7:
                lambda$getParameters$5 = RtpSender.lambda$getParameters$5(j);
                return lambda$getParameters$5;
            case 8:
                lambda$getStreams$3 = RtpSender.lambda$getStreams$3(j);
                return lambda$getStreams$3;
            case 9:
                lambda$getCurrentDirection$4 = RtpTransceiver.lambda$getCurrentDirection$4(j);
                return lambda$getCurrentDirection$4;
            case 10:
            case 13:
            default:
                lambda$getMediaType$0 = RtpTransceiver.lambda$getMediaType$0(j);
                return lambda$getMediaType$0;
            case 11:
                lambda$getMid$1 = RtpTransceiver.lambda$getMid$1(j);
                return lambda$getMid$1;
            case 12:
                lambda$isStopped$2 = RtpTransceiver.lambda$isStopped$2(j);
                return lambda$isStopped$2;
            case 14:
                lambda$getDirection$3 = RtpTransceiver.lambda$getDirection$3(j);
                return lambda$getDirection$3;
        }
    }

    @Override // owb
    public final void e(int i, View view) {
        int i2 = n4a.x;
        ((n4a) view).setTextColor(i);
    }

    @Override // la4
    public final ia4[] g(Uri uri, Map map) {
        return new ia4[]{new ne3()};
    }

    @Override // ota
    public final float get(Object obj) {
        return ((hfa) obj).n;
    }

    @Override // nwb
    public final int h(View view) {
        return ((n4a) view).w;
    }

    @Override // ly4
    public final Object l(Object obj) {
        int i = qla.P2;
        return 0;
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        switch (this.a) {
            case 20:
                wdVar.dismiss();
                break;
            default:
                wdVar.dismiss();
                break;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerRunnable
    public final void run(long j) {
        switch (this.a) {
            case 10:
                RtpTransceiver.lambda$stop$6(j);
                break;
            case 13:
                RtpTransceiver.lambda$stopInternal$8(j);
                break;
            default:
                RtpTransceiver.lambda$stopStandard$9(j);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        boolean z;
        if (task.isSuccessful()) {
            g90 g90Var = (g90) task.getResult();
            fje fjeVar = fje.b;
            fjeVar.g("Crashlytics report successfully enqueued to DataTransport: " + g90Var.b);
            File file = g90Var.c;
            if (file.delete()) {
                fjeVar.g("Deleted report file: " + file.getPath());
            } else {
                fjeVar.l("Crashlytics could not delete report file: " + file.getPath(), null);
            }
            z = true;
        } else {
            Log.w("FirebaseCrashlytics", "Crashlytics report could not be enqueued to DataTransport", task.getException());
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public /* synthetic */ kw9(byte b) {
        this.a = b;
    }

    @Override // org.telegram.messenger.voip.NativeInstance.AudioLevelsCallback
    public final void run(int[] iArr, float[] fArr, boolean[] zArr) {
    }
}

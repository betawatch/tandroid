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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gx9 implements hx9, NativeInstance.AudioLevelsCallback, pa4, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativePointerRunnable, yz9, uv2, vd, ixb, jxb, lua, mua, Continuation, py4 {
    public final /* synthetic */ byte a;

    public static /* bridge */ /* synthetic */ ApplicationExitInfo d(Object obj) {
        return (ApplicationExitInfo) obj;
    }

    public static /* synthetic */ void i(String str, Object obj, Throwable th) {
        throw new RuntimeException(str + obj, th);
    }

    @Override // hx9
    public final void a(int i) {
        switch (this.a) {
            case 0:
                xqd.e.b(i == 0 ? ax9.b : ax9.c);
                return;
            default:
                xw5 xw5Var = xqd.f;
                int i2 = ix9.d[i];
                synchronized (xw5Var) {
                    xw5Var.b = i2;
                    xw5Var.a = true;
                    zja.a.edit().putInt("round_video_video_bitrate", i2).apply();
                }
                return;
        }
    }

    @Override // uv2
    public final void accept(Object obj) {
        ((t0a) obj).b.release();
    }

    @Override // yz9
    public final Object apply(Object obj) {
        Cursor rawQuery = ((SQLiteDatabase) obj).rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]);
        try {
            ArrayList arrayList = new ArrayList();
            while (rawQuery.moveToNext()) {
                j37 a = bc0.a();
                a.p0(rawQuery.getString(1));
                a.d = tu8.b(rawQuery.getInt(2));
                String string = rawQuery.getString(3);
                a.c = string == null ? null : Base64.decode(string, 0);
                arrayList.add(a.q());
            }
            return arrayList;
        } finally {
            rawQuery.close();
        }
    }

    @Override // mua
    public final void b(Object obj, float f) {
        cga cgaVar = (cga) obj;
        cgaVar.n = f;
        cgaVar.invalidate();
    }

    @Override // jxb
    public final void c(int i, View view) {
        int i2 = h5a.x;
        ((h5a) view).setTextColor(i);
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

    @Override // ixb
    public final int e(View view) {
        return ((h5a) view).w;
    }

    @Override // pa4
    public final ma4[] g(Uri uri, Map map) {
        return new ma4[]{new se3()};
    }

    @Override // lua
    public final float get(Object obj) {
        return ((cga) obj).n;
    }

    @Override // py4
    public final Object h(Object obj) {
        int i = nma.P2;
        return 0;
    }

    @Override // vd
    public final void m(de deVar, int i) {
        switch (this.a) {
            case 20:
                deVar.dismiss();
                break;
            default:
                deVar.dismiss();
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
            l90 l90Var = (l90) task.getResult();
            yje yjeVar = yje.b;
            yjeVar.g("Crashlytics report successfully enqueued to DataTransport: " + l90Var.b);
            File file = l90Var.c;
            if (file.delete()) {
                yjeVar.g("Deleted report file: " + file.getPath());
            } else {
                yjeVar.m("Crashlytics could not delete report file: " + file.getPath(), null);
            }
            z = true;
        } else {
            Log.w("FirebaseCrashlytics", "Crashlytics report could not be enqueued to DataTransport", task.getException());
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public /* synthetic */ gx9(byte b) {
        this.a = b;
    }

    @Override // org.telegram.messenger.voip.NativeInstance.AudioLevelsCallback
    public final void run(int[] iArr, float[] fArr, boolean[] zArr) {
    }
}

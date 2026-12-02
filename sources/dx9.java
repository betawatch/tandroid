// default package

import android.app.ApplicationExitInfo;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.RtpParameters;
import org.webrtc.RtpReceiver;
import org.webrtc.RtpSender;
import org.webrtc.RtpTransceiver;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class dx9 implements NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativePointerRunnable, lx9, kv2, md, sub, tub, pra, qra, Continuation, wx4 {
    public final /* synthetic */ byte a;

    public static /* bridge */ /* synthetic */ ApplicationExitInfo b(Object obj) {
        return (ApplicationExitInfo) obj;
    }

    public static /* synthetic */ void f(String str, Object obj, Throwable th) {
        throw new RuntimeException(str + obj, th);
    }

    @Override // tub
    public final void a(int i, View view) {
        int i2 = w2a.x;
        ((w2a) view).setTextColor(i);
    }

    @Override // kv2
    public final void accept(Object obj) {
        ((gy9) obj).b.release();
    }

    @Override // lx9
    public final Object apply(Object obj) {
        Cursor rawQuery = ((SQLiteDatabase) obj).rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]);
        try {
            ArrayList arrayList = new ArrayList();
            while (rawQuery.moveToNext()) {
                o17 a = qb0.a();
                a.o0(rawQuery.getString(1));
                a.d = xr8.b(rawQuery.getInt(2));
                String string = rawQuery.getString(3);
                a.c = string == null ? null : Base64.decode(string, 0);
                arrayList.add(a.v());
            }
            return arrayList;
        } finally {
            rawQuery.close();
        }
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
            case 0:
                lambda$getParameters$0 = RtpReceiver.lambda$getParameters$0(j);
                return lambda$getParameters$0;
            case 1:
                lambda$id$1 = RtpReceiver.lambda$id$1(j);
                return lambda$id$1;
            case 2:
                lambda$id$6 = RtpSender.lambda$id$6(j);
                return lambda$id$6;
            case 3:
                lambda$getParameters$5 = RtpSender.lambda$getParameters$5(j);
                return lambda$getParameters$5;
            case 4:
                lambda$getStreams$3 = RtpSender.lambda$getStreams$3(j);
                return lambda$getStreams$3;
            case 5:
                lambda$getCurrentDirection$4 = RtpTransceiver.lambda$getCurrentDirection$4(j);
                return lambda$getCurrentDirection$4;
            case 6:
            case 9:
            default:
                lambda$getMediaType$0 = RtpTransceiver.lambda$getMediaType$0(j);
                return lambda$getMediaType$0;
            case 7:
                lambda$getMid$1 = RtpTransceiver.lambda$getMid$1(j);
                return lambda$getMid$1;
            case 8:
                lambda$isStopped$2 = RtpTransceiver.lambda$isStopped$2(j);
                return lambda$isStopped$2;
            case 10:
                lambda$getDirection$3 = RtpTransceiver.lambda$getDirection$3(j);
                return lambda$getDirection$3;
        }
    }

    @Override // qra
    public final void d(Object obj, float f) {
        pda pdaVar = (pda) obj;
        pdaVar.n = f;
        pdaVar.invalidate();
    }

    @Override // sub
    public final int e(View view) {
        return ((w2a) view).w;
    }

    @Override // pra
    public final float get(Object obj) {
        return ((pda) obj).n;
    }

    @Override // wx4
    public final Object j(Object obj) {
        int i = zja.P2;
        return 0;
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        switch (this.a) {
            case 16:
                pdVar.dismiss();
                break;
            case 17:
                pdVar.dismiss();
                break;
            case 26:
                break;
            case 27:
                pdVar.dismiss();
                break;
            case 28:
                pdVar.dismiss();
                break;
            default:
                pdVar.dismiss();
                break;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerRunnable
    public final void run(long j) {
        switch (this.a) {
            case 6:
                RtpTransceiver.lambda$stop$6(j);
                break;
            case 9:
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
            a90 a90Var = (a90) task.getResult();
            lhe lheVar = lhe.b;
            lheVar.h("Crashlytics report successfully enqueued to DataTransport: " + a90Var.b);
            File file = a90Var.c;
            if (file.delete()) {
                lheVar.h("Deleted report file: " + file.getPath());
            } else {
                lheVar.l("Crashlytics could not delete report file: " + file.getPath(), null);
            }
            z = true;
        } else {
            Log.w("FirebaseCrashlytics", "Crashlytics report could not be enqueued to DataTransport", task.getException());
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public /* synthetic */ dx9(byte b) {
        this.a = b;
    }

    private final void g(pd pdVar, int i) {
    }
}

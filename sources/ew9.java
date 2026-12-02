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
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.RtpParameters;
import org.webrtc.RtpReceiver;
import org.webrtc.RtpSender;
import org.webrtc.RtpTransceiver;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final /* synthetic */ class ew9 implements n94, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativePointerRunnable, vw9, ru2, ed, ztb, aub, zqa, ara, Continuation, bx4 {
    public final /* synthetic */ byte a;

    public static /* bridge */ /* synthetic */ ApplicationExitInfo b(Object obj) {
        return (ApplicationExitInfo) obj;
    }

    public static /* synthetic */ void g(String str, Object obj, Throwable th) {
        throw new RuntimeException(str + obj, th);
    }

    @Override // aub
    public final void a(int i, View view) {
        int i2 = g2a.x;
        ((g2a) view).setTextColor(i);
    }

    @Override // ru2
    public final void accept(Object obj) {
        ((qx9) obj).b.release();
    }

    @Override // vw9
    public final Object apply(Object obj) {
        Cursor rawQuery = ((SQLiteDatabase) obj).rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]);
        try {
            ArrayList arrayList = new ArrayList();
            while (rawQuery.moveToNext()) {
                u07 a = db0.a();
                a.o0(rawQuery.getString(1));
                a.d = ir8.b(rawQuery.getInt(2));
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
            case 1:
                lambda$getParameters$0 = RtpReceiver.lambda$getParameters$0(j);
                return lambda$getParameters$0;
            case 2:
                lambda$id$1 = RtpReceiver.lambda$id$1(j);
                return lambda$id$1;
            case 3:
                lambda$id$6 = RtpSender.lambda$id$6(j);
                return lambda$id$6;
            case 4:
                lambda$getParameters$5 = RtpSender.lambda$getParameters$5(j);
                return lambda$getParameters$5;
            case 5:
                lambda$getStreams$3 = RtpSender.lambda$getStreams$3(j);
                return lambda$getStreams$3;
            case 6:
                lambda$getCurrentDirection$4 = RtpTransceiver.lambda$getCurrentDirection$4(j);
                return lambda$getCurrentDirection$4;
            case 7:
            case 10:
            default:
                lambda$getMediaType$0 = RtpTransceiver.lambda$getMediaType$0(j);
                return lambda$getMediaType$0;
            case 8:
                lambda$getMid$1 = RtpTransceiver.lambda$getMid$1(j);
                return lambda$getMid$1;
            case 9:
                lambda$isStopped$2 = RtpTransceiver.lambda$isStopped$2(j);
                return lambda$isStopped$2;
            case 11:
                lambda$getDirection$3 = RtpTransceiver.lambda$getDirection$3(j);
                return lambda$getDirection$3;
        }
    }

    @Override // ara
    public final void d(Object obj, float f) {
        ada adaVar = (ada) obj;
        adaVar.n = f;
        adaVar.invalidate();
    }

    @Override // ztb
    public final int e(View view) {
        return ((g2a) view).w;
    }

    @Override // n94
    public final k94[] f(Uri uri, Map map) {
        return new k94[]{new od3()};
    }

    @Override // zqa
    public final float get(Object obj) {
        return ((ada) obj).n;
    }

    @Override // bx4
    public final Object j(Object obj) {
        int i = jja.P2;
        return 0;
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        switch (this.a) {
            case 17:
                hdVar.dismiss();
                break;
            case 18:
                hdVar.dismiss();
                break;
            case 27:
                break;
            case 28:
                hdVar.dismiss();
                break;
            default:
                hdVar.dismiss();
                break;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerRunnable
    public final void run(long j) {
        switch (this.a) {
            case 7:
                RtpTransceiver.lambda$stop$6(j);
                break;
            case 10:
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
            n80 n80Var = (n80) task.getResult();
            nge ngeVar = nge.b;
            ngeVar.g("Crashlytics report successfully enqueued to DataTransport: " + n80Var.b);
            File file = n80Var.c;
            if (file.delete()) {
                ngeVar.g("Deleted report file: " + file.getPath());
            } else {
                ngeVar.l("Crashlytics could not delete report file: " + file.getPath(), null);
            }
            z = true;
        } else {
            Log.w("FirebaseCrashlytics", "Crashlytics report could not be enqueued to DataTransport", task.getException());
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public /* synthetic */ ew9(byte b) {
        this.a = b;
    }

    private final void h(hd hdVar, int i) {
    }
}

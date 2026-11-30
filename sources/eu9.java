// default package

import android.app.ApplicationExitInfo;
import android.content.pm.ShortcutManager;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.io.File;
import java.util.ArrayList;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.RtpTransceiver;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class eu9 implements NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativePointerRunnable, ku9, xt2, ed, krb, lrb, loa, moa, Continuation, kv4, afc {
    public final /* synthetic */ byte a;

    public /* synthetic */ eu9(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ ApplicationExitInfo a(Object obj) {
        return (ApplicationExitInfo) obj;
    }

    public static /* bridge */ /* synthetic */ ShortcutManager c(Object obj) {
        return (ShortcutManager) obj;
    }

    public static /* bridge */ /* synthetic */ Class g() {
        return ShortcutManager.class;
    }

    public static /* synthetic */ void k(String str, Object obj, Throwable th) {
        throw new RuntimeException(str + obj, th);
    }

    public static /* synthetic */ void l(Throwable th) {
        throw new IllegalStateException(th);
    }

    @Override // xt2
    public final void accept(Object obj) {
        ((fv9) obj).b.release();
    }

    @Override // ku9
    public final Object apply(Object obj) {
        Cursor rawQuery = ((SQLiteDatabase) obj).rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]);
        try {
            ArrayList arrayList = new ArrayList();
            while (rawQuery.moveToNext()) {
                vy6 a = ta0.a();
                a.o0(rawQuery.getString(1));
                a.d = vo8.b(rawQuery.getInt(2));
                String string = rawQuery.getString(3);
                a.c = string == null ? null : Base64.decode(string, 0);
                arrayList.add(a.t());
            }
            return arrayList;
        } finally {
            rawQuery.close();
        }
    }

    @Override // moa
    public final void b(Object obj, float f) {
        paa paaVar = (paa) obj;
        paaVar.n = f;
        paaVar.invalidate();
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        RtpTransceiver.RtpTransceiverDirection lambda$getDirection$3;
        MediaStreamTrack.MediaType lambda$getMediaType$0;
        switch (this.a) {
            case 0:
                lambda$getDirection$3 = RtpTransceiver.lambda$getDirection$3(j);
                return lambda$getDirection$3;
            default:
                lambda$getMediaType$0 = RtpTransceiver.lambda$getMediaType$0(j);
                return lambda$getMediaType$0;
        }
    }

    @Override // lrb
    public final void d(int i, View view) {
        switch (this.a) {
            case 9:
                int i2 = wz9.x;
                ((wz9) view).setTextColor(i);
                break;
            default:
                ((vza) view).setColor(i);
                break;
        }
    }

    @Override // krb
    public final int f(View view) {
        switch (this.a) {
            case 8:
                return ((wz9) view).w;
            default:
                return ((vza) view).y;
        }
    }

    @Override // loa
    public final float get(Object obj) {
        return ((paa) obj).n;
    }

    @Override // afc
    public final Object h(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        return num.intValue() == 0 ? sc6.G(num2.intValue(), "MaximumReactionsValue", new Object[0]) : String.valueOf(num2);
    }

    @Override // kv4
    public final Object j(Object obj) {
        int i = xga.T2;
        return 0;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerRunnable
    public final void run(long j) {
        RtpTransceiver.lambda$stopStandard$9(j);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        boolean z;
        if (task.isSuccessful()) {
            d80 d80Var = (d80) task.getResult();
            pde pdeVar = pde.b;
            pdeVar.f("Crashlytics report successfully enqueued to DataTransport: " + d80Var.b);
            File file = d80Var.c;
            if (file.delete()) {
                pdeVar.f("Deleted report file: " + file.getPath());
            } else {
                pdeVar.l("Crashlytics could not delete report file: " + file.getPath(), null);
            }
            z = true;
        } else {
            Log.w("FirebaseCrashlytics", "Crashlytics report could not be enqueued to DataTransport", task.getException());
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // ed
    public final void w(hd hdVar, int i) {
        switch (this.a) {
            case 6:
                hdVar.dismiss();
                break;
            case 7:
                hdVar.dismiss();
                break;
            case 16:
                break;
            case 17:
                hdVar.dismiss();
                break;
            case 18:
                hdVar.dismiss();
                break;
            case 19:
                hdVar.dismiss();
                break;
            default:
                kxa.h2(new gac(6, null));
                break;
        }
    }

    private final void m(hd hdVar, int i) {
    }
}

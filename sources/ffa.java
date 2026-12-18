// default package

import android.app.ApplicationExitInfo;
import android.content.pm.ShortcutManager;
import android.util.Log;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import java.io.File;
import java.io.FileNotFoundException;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ffa implements as4, o3b, p3b, Continuation, h35, wd, svc, j7c, k7c, c2b, OnFailureListener, awc {
    public final /* synthetic */ byte a;

    public /* synthetic */ ffa(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ ApplicationExitInfo a(Object obj) {
        return (ApplicationExitInfo) obj;
    }

    public static /* bridge */ /* synthetic */ ShortcutManager c(Object obj) {
        return (ShortcutManager) obj;
    }

    public static /* bridge */ /* synthetic */ Class h() {
        return ShortcutManager.class;
    }

    public static /* synthetic */ void l(Object obj) {
        throw new IllegalArgumentException(obj.toString());
    }

    public static /* synthetic */ void n(Object obj, String str) {
        throw new FileNotFoundException(str + obj);
    }

    public static /* synthetic */ void o(Throwable th) {
        throw new IllegalStateException(th);
    }

    @Override // p3b
    public final void b(Object obj, float f) {
        zoa zoaVar = (zoa) obj;
        zoaVar.n = f;
        zoaVar.invalidate();
    }

    @Override // k7c
    public final void d(int i, View view) {
        ((zeb) view).setColor(i);
    }

    @Override // j7c
    public final int f(View view) {
        return ((zeb) view).y;
    }

    @Override // c2b
    public final float g(RecyclerView recyclerView) {
        return e2b.j(recyclerView);
    }

    @Override // o3b
    public final float get(Object obj) {
        return ((zoa) obj).n;
    }

    @Override // svc
    public final Object i(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        switch (this.a) {
            case 16:
                if (num.intValue() != 0) {
                    break;
                } else {
                    break;
                }
            default:
                if (num.intValue() != 0) {
                    break;
                } else if (num2.intValue() != 0) {
                    break;
                } else {
                    break;
                }
        }
        return String.valueOf(num2);
    }

    @Override // c2b
    public final RecyclerView j(View view) {
        return ((chb) view).a;
    }

    @Override // h35
    public final Object m(Object obj) {
        int i = tva.S2;
        return 0;
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        switch (this.a) {
            case 8:
                break;
            case 9:
                eeVar.dismiss();
                break;
            case 10:
                eeVar.dismiss();
                break;
            case 11:
                eeVar.dismiss();
                break;
            case 18:
                pcb.e2(new mqc(6, null));
                break;
            default:
                eeVar.dismiss();
                break;
        }
    }

    @Override // as4
    public final boolean run() {
        return true;
    }

    @Override // c2b
    public final /* synthetic */ void s(RecyclerView recyclerView) {
        le9.b(recyclerView);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        boolean z;
        if (task.isSuccessful()) {
            x90 x90Var = (x90) task.getResult();
            ipf ipfVar = ipf.d;
            ipfVar.F1("Crashlytics report successfully enqueued to DataTransport: " + x90Var.b);
            File file = x90Var.c;
            if (file.delete()) {
                ipfVar.F1("Deleted report file: " + file.getPath());
            } else {
                ipfVar.z4("Crashlytics could not delete report file: " + file.getPath(), null);
            }
            z = true;
        } else {
            Log.w("FirebaseCrashlytics", "Crashlytics report could not be enqueued to DataTransport", task.getException());
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public /* synthetic */ ffa(Object obj, byte b) {
        this.a = b;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
    }

    private final void q(ee eeVar, int i) {
    }
}

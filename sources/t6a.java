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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class t6a implements bp4, cua, dua, Continuation, f05, re, x7f, zje, ake, ksa, OnFailureListener, f8f {
    public final /* synthetic */ byte a;

    public /* synthetic */ t6a(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ ApplicationExitInfo a(Object obj) {
        return (ApplicationExitInfo) obj;
    }

    public static /* bridge */ /* synthetic */ ShortcutManager d(Object obj) {
        return (ShortcutManager) obj;
    }

    public static /* bridge */ /* synthetic */ Class l() {
        return ShortcutManager.class;
    }

    public static /* synthetic */ void o(Object obj) {
        throw new IllegalArgumentException(obj.toString());
    }

    public static /* synthetic */ void p(Object obj, String str) {
        throw new FileNotFoundException(str + obj);
    }

    public static /* synthetic */ void q(Throwable th) {
        throw new IllegalStateException(th);
    }

    @Override // ake
    public final void b(int i, View view) {
        ((n5b) view).setColor(i);
    }

    @Override // dua
    public final void c(Object obj, float f) {
        fga fgaVar = (fga) obj;
        fgaVar.n = f;
        fgaVar.invalidate();
    }

    @Override // zje
    public final int f(View view) {
        return ((n5b) view).y;
    }

    @Override // ksa
    public final float g(RecyclerView recyclerView) {
        return msa.j(recyclerView);
    }

    @Override // cua
    public final float get(Object obj) {
        return ((fga) obj).n;
    }

    @Override // x7f
    public final Object h(Integer num, Object obj) {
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

    @Override // ksa
    public final RecyclerView i(View view) {
        return ((p7b) view).a;
    }

    @Override // f05
    public final Object k(Object obj) {
        int i = rma.S2;
        return 0;
    }

    @Override // ksa
    public final /* synthetic */ void n(RecyclerView recyclerView) {
        g59.a(recyclerView);
    }

    @Override // bp4
    public final boolean run() {
        return true;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        boolean z;
        if (task.isSuccessful()) {
            fa0 fa0Var = (fa0) task.getResult();
            k1i k1iVar = k1i.d;
            k1iVar.h("Crashlytics report successfully enqueued to DataTransport: " + fa0Var.b);
            File file = fa0Var.c;
            if (file.delete()) {
                k1iVar.h("Deleted report file: " + file.getPath());
            } else {
                k1iVar.k("Crashlytics could not delete report file: " + file.getPath(), null);
            }
            z = true;
        } else {
            Log.w("FirebaseCrashlytics", "Crashlytics report could not be enqueued to DataTransport", task.getException());
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        switch (this.a) {
            case 8:
                break;
            case 9:
                zeVar.dismiss();
                break;
            case 10:
                zeVar.dismiss();
                break;
            case 11:
                zeVar.dismiss();
                break;
            case 18:
                c3b.h2(new q2f(6, null));
                break;
            default:
                zeVar.dismiss();
                break;
        }
    }

    public /* synthetic */ t6a(Object obj, byte b) {
        this.a = b;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
    }

    private final void r(ze zeVar, int i) {
    }
}

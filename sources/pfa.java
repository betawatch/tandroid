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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pfa implements ys4, e4b, f4b, Continuation, f45, ve, yfe, erd, frd, j2b, OnFailureListener, gge {
    public final /* synthetic */ byte a;

    public /* synthetic */ pfa(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ ApplicationExitInfo a(Object obj) {
        return (ApplicationExitInfo) obj;
    }

    public static /* bridge */ /* synthetic */ ShortcutManager c(Object obj) {
        return (ShortcutManager) obj;
    }

    public static /* bridge */ /* synthetic */ Class l() {
        return ShortcutManager.class;
    }

    public static /* synthetic */ void p(Object obj) {
        throw new IllegalArgumentException(obj.toString());
    }

    public static /* synthetic */ void q(Object obj, String str) {
        throw new FileNotFoundException(str + obj);
    }

    public static /* synthetic */ void r(Throwable th) {
        throw new IllegalStateException(th);
    }

    @Override // f4b
    public final void b(Object obj, float f) {
        jpa jpaVar = (jpa) obj;
        jpaVar.n = f;
        jpaVar.invalidate();
    }

    @Override // frd
    public final void d(int i, View view) {
        ((sfb) view).setColor(i);
    }

    @Override // erd
    public final int e(View view) {
        return ((sfb) view).y;
    }

    @Override // j2b
    public final float g(RecyclerView recyclerView) {
        return l2b.j(recyclerView);
    }

    @Override // e4b
    public final float get(Object obj) {
        return ((jpa) obj).n;
    }

    @Override // yfe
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

    @Override // j2b
    public final RecyclerView i(View view) {
        return ((uhb) view).a;
    }

    @Override // f45
    public final Object k(Object obj) {
        int i = bwa.S2;
        return 0;
    }

    @Override // j2b
    public final /* synthetic */ void n(RecyclerView recyclerView) {
        dd9.a(recyclerView);
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        switch (this.a) {
            case 8:
                break;
            case 9:
                dfVar.dismiss();
                break;
            case 10:
                dfVar.dismiss();
                break;
            case 11:
                dfVar.dismiss();
                break;
            case 18:
                hdb.h2(new mae(6, null));
                break;
            default:
                dfVar.dismiss();
                break;
        }
    }

    @Override // ys4
    public final boolean run() {
        return true;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        boolean z;
        if (task.isSuccessful()) {
            va0 va0Var = (va0) task.getResult();
            m9h m9hVar = m9h.d;
            m9hVar.C1("Crashlytics report successfully enqueued to DataTransport: " + va0Var.b);
            File file = va0Var.c;
            if (file.delete()) {
                m9hVar.C1("Deleted report file: " + file.getPath());
            } else {
                m9hVar.z4("Crashlytics could not delete report file: " + file.getPath(), null);
            }
            z = true;
        } else {
            Log.w("FirebaseCrashlytics", "Crashlytics report could not be enqueued to DataTransport", task.getException());
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public /* synthetic */ pfa(Object obj, byte b) {
        this.a = b;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
    }

    private final void s(df dfVar, int i) {
    }
}

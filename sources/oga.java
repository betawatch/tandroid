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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class oga implements zs4, d5b, e5b, Continuation, g45, ve, khe, nsd, osd, i3b, OnFailureListener, she {
    public final /* synthetic */ byte a;

    public /* synthetic */ oga(byte b) {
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

    @Override // e5b
    public final void b(Object obj, float f) {
        iqa iqaVar = (iqa) obj;
        iqaVar.n = f;
        iqaVar.invalidate();
    }

    @Override // osd
    public final void d(int i, View view) {
        ((rgb) view).setColor(i);
    }

    @Override // nsd
    public final int e(View view) {
        return ((rgb) view).y;
    }

    @Override // i3b
    public final float g(RecyclerView recyclerView) {
        return k3b.j(recyclerView);
    }

    @Override // d5b
    public final float get(Object obj) {
        return ((iqa) obj).n;
    }

    @Override // khe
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

    @Override // i3b
    public final RecyclerView i(View view) {
        return ((tib) view).a;
    }

    @Override // g45
    public final Object k(Object obj) {
        int i = bxa.S2;
        return 0;
    }

    @Override // i3b
    public final /* synthetic */ void n(RecyclerView recyclerView) {
        de9.a(recyclerView);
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
                geb.h2(new ybe(6, null));
                break;
            default:
                dfVar.dismiss();
                break;
        }
    }

    @Override // zs4
    public final boolean run() {
        return true;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        boolean z;
        if (task.isSuccessful()) {
            va0 va0Var = (va0) task.getResult();
            bbh bbhVar = bbh.d;
            bbhVar.D1("Crashlytics report successfully enqueued to DataTransport: " + va0Var.b);
            File file = va0Var.c;
            if (file.delete()) {
                bbhVar.D1("Deleted report file: " + file.getPath());
            } else {
                bbhVar.z4("Crashlytics could not delete report file: " + file.getPath(), null);
            }
            z = true;
        } else {
            Log.w("FirebaseCrashlytics", "Crashlytics report could not be enqueued to DataTransport", task.getException());
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public /* synthetic */ oga(Object obj, byte b) {
        this.a = b;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
    }

    private final void s(df dfVar, int i) {
    }
}

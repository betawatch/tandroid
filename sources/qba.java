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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class qba implements fpa, gpa, Continuation, qx4, te, sjf, yve, zve, mna, OnFailureListener, akf {
    public final /* synthetic */ byte a;

    public /* synthetic */ qba(byte b) {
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

    public static /* synthetic */ void n(Object obj) {
        throw new IllegalArgumentException(obj.toString());
    }

    public static /* synthetic */ void o(Object obj, String str) {
        throw new FileNotFoundException(str + obj);
    }

    public static /* synthetic */ void p(Throwable th) {
        throw new IllegalStateException(th);
    }

    @Override // zve
    public final void b(int i, View view) {
        ((k0b) view).setColor(i);
    }

    @Override // gpa
    public final void c(Object obj, float f) {
        sba sbaVar = (sba) obj;
        sbaVar.n = f;
        sbaVar.invalidate();
    }

    @Override // yve
    public final int f(View view) {
        return ((k0b) view).y;
    }

    @Override // mna
    public final float g(RecyclerView recyclerView) {
        return ona.j(recyclerView);
    }

    @Override // fpa
    public final float get(Object obj) {
        return ((sba) obj).n;
    }

    @Override // sjf
    public final Object h(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        switch (this.a) {
            case 15:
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

    @Override // mna
    public final RecyclerView i(View view) {
        return ((k2b) view).a;
    }

    @Override // qx4
    public final Object k(Object obj) {
        int i = bia.S2;
        return 0;
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        switch (this.a) {
            case 7:
                break;
            case 8:
                bfVar.dismiss();
                break;
            case 9:
                bfVar.dismiss();
                break;
            case 10:
                bfVar.dismiss();
                break;
            case 17:
                zxa.i2(new nef(6, null));
                break;
            default:
                bfVar.dismiss();
                break;
        }
    }

    @Override // mna
    public final /* synthetic */ void t(RecyclerView recyclerView) {
        dd8.a(recyclerView);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        boolean z;
        if (task.isSuccessful()) {
            aa0 aa0Var = (aa0) task.getResult();
            qci qciVar = qci.d;
            qciVar.g("Crashlytics report successfully enqueued to DataTransport: " + aa0Var.b);
            File file = aa0Var.c;
            if (file.delete()) {
                qciVar.g("Deleted report file: " + file.getPath());
            } else {
                qciVar.j("Crashlytics could not delete report file: " + file.getPath(), null);
            }
            z = true;
        } else {
            Log.w("FirebaseCrashlytics", "Crashlytics report could not be enqueued to DataTransport", task.getException());
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public /* synthetic */ qba(Object obj, byte b) {
        this.a = b;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
    }

    private final void r(bf bfVar, int i) {
    }
}

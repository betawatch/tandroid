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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class d7a implements ika, jka, Continuation, wv4, te, rjf, cwe, dwe, pia, OnFailureListener, zjf {
    public final /* synthetic */ byte a;

    public /* synthetic */ d7a(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ ApplicationExitInfo d(Object obj) {
        return (ApplicationExitInfo) obj;
    }

    public static /* bridge */ /* synthetic */ ShortcutManager f(Object obj) {
        return (ShortcutManager) obj;
    }

    public static /* bridge */ /* synthetic */ Class l() {
        return ShortcutManager.class;
    }

    public static /* synthetic */ void n(Object obj) {
        throw new IllegalArgumentException(obj.toString());
    }

    public static /* synthetic */ void p(Object obj, String str) {
        throw new FileNotFoundException(str + obj);
    }

    public static /* synthetic */ void q(Throwable th) {
        throw new IllegalStateException(th);
    }

    @Override // dwe
    public final void a(int i, View view) {
        ((mva) view).setColor(i);
    }

    @Override // jka
    public final void b(Object obj, float f) {
        f7a f7aVar = (f7a) obj;
        f7aVar.n = f;
        f7aVar.invalidate();
    }

    @Override // cwe
    public final int c(View view) {
        return ((mva) view).y;
    }

    @Override // pia
    public final float e(RecyclerView recyclerView) {
        return ria.j(recyclerView);
    }

    @Override // ika
    public final float get(Object obj) {
        return ((f7a) obj).n;
    }

    @Override // rjf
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

    @Override // pia
    public final RecyclerView i(View view) {
        return ((lxa) view).a;
    }

    @Override // wv4
    public final Object j(Object obj) {
        int i = lda.S2;
        return 0;
    }

    @Override // pia
    public final /* synthetic */ void o(RecyclerView recyclerView) {
        s98.a(recyclerView);
    }

    @Override // te
    public final void r(bf bfVar, int i) {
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
                bta.i2(new mef(6, null));
                break;
            default:
                bfVar.dismiss();
                break;
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        boolean z;
        if (task.isSuccessful()) {
            z90 z90Var = (z90) task.getResult();
            kci kciVar = kci.d;
            kciVar.g("Crashlytics report successfully enqueued to DataTransport: " + z90Var.b);
            File file = z90Var.c;
            if (file.delete()) {
                kciVar.g("Deleted report file: " + file.getPath());
            } else {
                kciVar.i("Crashlytics could not delete report file: " + file.getPath(), null);
            }
            z = true;
        } else {
            Log.w("FirebaseCrashlytics", "Crashlytics report could not be enqueued to DataTransport", task.getException());
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public /* synthetic */ d7a(Object obj, byte b) {
        this.a = b;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
    }

    private final void s(bf bfVar, int i) {
    }
}

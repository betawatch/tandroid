// default package

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class nc3 implements k56 {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;

    public nc3(Object obj) {
        this.a = (byte) 2;
        this.b = obj;
        wi2 wi2Var = wi2.c;
        Class<?> cls = obj.getClass();
        ui2 ui2Var = (ui2) wi2Var.a.get(cls);
        this.c = ui2Var == null ? wi2Var.a(cls, null) : ui2Var;
    }

    @Override // k56
    public final void b(n56 n56Var, d56 d56Var) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                tx3 tx3Var = (tx3) obj;
                int i = mc3.a[d56Var.ordinal()];
                if (i == 3) {
                    (Build.VERSION.SDK_INT >= 28 ? wr2.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new sv((byte) 7), 500L);
                    tx3Var.a.b(tx3Var);
                } else if (i == 7) {
                    wd6.i("ON_ANY must not been send by anybody");
                    break;
                }
                k56 k56Var = (k56) obj2;
                if (k56Var != null) {
                    k56Var.b(n56Var, d56Var);
                    break;
                }
                break;
            case 1:
                if (d56Var == d56.ON_START) {
                    ((f56) obj).b(this);
                    ((oo) obj2).g();
                    break;
                }
                break;
            default:
                HashMap hashMap = ((ui2) obj2).a;
                ui2.a((List) hashMap.get(d56Var), n56Var, d56Var, obj);
                ui2.a((List) hashMap.get(d56.ON_ANY), n56Var, d56Var, obj);
                break;
        }
    }

    public /* synthetic */ nc3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}

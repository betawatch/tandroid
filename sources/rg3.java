// default package

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class rg3 implements bf6 {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;

    public rg3(Object obj) {
        this.a = (byte) 2;
        this.b = obj;
        am2 am2Var = am2.c;
        Class<?> cls = obj.getClass();
        yl2 yl2Var = (yl2) am2Var.a.get(cls);
        this.c = yl2Var == null ? am2Var.a(cls, null) : yl2Var;
    }

    @Override // bf6
    public final void b(ef6 ef6Var, ue6 ue6Var) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                d34 d34Var = (d34) obj;
                int i = qg3.a[ue6Var.ordinal()];
                if (i == 3) {
                    (Build.VERSION.SDK_INT >= 28 ? iv2.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new rw((byte) 7), 500L);
                    d34Var.a.b(d34Var);
                } else if (i == 7) {
                    nn6.k("ON_ANY must not been send by anybody");
                    break;
                }
                bf6 bf6Var = (bf6) obj2;
                if (bf6Var != null) {
                    bf6Var.b(ef6Var, ue6Var);
                    break;
                }
                break;
            case 1:
                if (ue6Var == ue6.ON_START) {
                    ((we6) obj).b(this);
                    ((pp) obj2).g();
                    break;
                }
                break;
            default:
                HashMap hashMap = ((yl2) obj2).a;
                yl2.a((List) hashMap.get(ue6Var), ef6Var, ue6Var, obj);
                yl2.a((List) hashMap.get(ue6.ON_ANY), ef6Var, ue6Var, obj);
                break;
        }
    }

    public /* synthetic */ rg3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}

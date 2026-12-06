// default package

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ge3 implements r76 {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;

    public ge3(Object obj) {
        this.a = (byte) 2;
        this.b = obj;
        hk2 hk2Var = hk2.c;
        Class<?> cls = obj.getClass();
        fk2 fk2Var = (fk2) hk2Var.a.get(cls);
        this.c = fk2Var == null ? hk2Var.a(cls, null) : fk2Var;
    }

    @Override // r76
    public final void b(u76 u76Var, k76 k76Var) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                qz3 qz3Var = (qz3) obj;
                int i = fe3.a[k76Var.ordinal()];
                if (i == 3) {
                    (Build.VERSION.SDK_INT >= 28 ? mt2.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new kw((byte) 7), 500L);
                    qz3Var.a.b(qz3Var);
                } else if (i == 7) {
                    eg6.i("ON_ANY must not been send by anybody");
                    break;
                }
                r76 r76Var = (r76) obj2;
                if (r76Var != null) {
                    r76Var.b(u76Var, k76Var);
                    break;
                }
                break;
            case 1:
                if (k76Var == k76.ON_START) {
                    ((m76) obj).b(this);
                    ((gp) obj2).g();
                    break;
                }
                break;
            default:
                HashMap hashMap = ((fk2) obj2).a;
                fk2.a((List) hashMap.get(k76Var), u76Var, k76Var, obj);
                fk2.a((List) hashMap.get(k76.ON_ANY), u76Var, k76Var, obj);
                break;
        }
    }

    public /* synthetic */ ge3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}

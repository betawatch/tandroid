// default package

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class nh3 implements cg6 {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;

    public nh3(Object obj) {
        this.a = (byte) 2;
        this.b = obj;
        vm2 vm2Var = vm2.c;
        Class<?> cls = obj.getClass();
        tm2 tm2Var = (tm2) vm2Var.a.get(cls);
        this.c = tm2Var == null ? vm2Var.a(cls, null) : tm2Var;
    }

    @Override // cg6
    public final void b(fg6 fg6Var, vf6 vf6Var) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                g44 g44Var = (g44) obj;
                int i = mh3.a[vf6Var.ordinal()];
                if (i == 3) {
                    (Build.VERSION.SDK_INT >= 28 ? dw2.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new px((byte) 7), 500L);
                    g44Var.a.b(g44Var);
                } else if (i == 7) {
                    po6.j("ON_ANY must not been send by anybody");
                    break;
                }
                cg6 cg6Var = (cg6) obj2;
                if (cg6Var != null) {
                    cg6Var.b(fg6Var, vf6Var);
                    break;
                }
                break;
            case 1:
                if (vf6Var == vf6.ON_START) {
                    ((xf6) obj).b(this);
                    ((nq) obj2).g();
                    break;
                }
                break;
            default:
                HashMap hashMap = ((tm2) obj2).a;
                tm2.a((List) hashMap.get(vf6Var), fg6Var, vf6Var, obj);
                tm2.a((List) hashMap.get(vf6.ON_ANY), fg6Var, vf6Var, obj);
                break;
        }
    }

    public /* synthetic */ nh3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}

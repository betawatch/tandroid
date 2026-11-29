// default package

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class jd3 implements c56 {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;

    public jd3(Object obj) {
        this.a = (byte) 2;
        this.b = obj;
        uj2 uj2Var = uj2.c;
        Class<?> cls = obj.getClass();
        sj2 sj2Var = (sj2) uj2Var.a.get(cls);
        this.c = sj2Var == null ? uj2Var.a(cls, null) : sj2Var;
    }

    @Override // c56
    public final void b(f56 f56Var, v46 v46Var) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ny3 ny3Var = (ny3) obj;
                int i = id3.a[v46Var.ordinal()];
                if (i == 3) {
                    (Build.VERSION.SDK_INT >= 28 ? ss2.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new sw((byte) 7), 500L);
                    ny3Var.a.b(ny3Var);
                } else if (i == 7) {
                    no5.i("ON_ANY must not been send by anybody");
                    break;
                }
                c56 c56Var = (c56) obj2;
                if (c56Var != null) {
                    c56Var.b(f56Var, v46Var);
                    break;
                }
                break;
            case 1:
                if (v46Var == v46.ON_START) {
                    ((x46) obj).b(this);
                    ((op) obj2).g();
                    break;
                }
                break;
            default:
                HashMap hashMap = ((sj2) obj2).a;
                sj2.a((List) hashMap.get(v46Var), f56Var, v46Var, obj);
                sj2.a((List) hashMap.get(v46.ON_ANY), f56Var, v46Var, obj);
                break;
        }
    }

    public /* synthetic */ jd3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}

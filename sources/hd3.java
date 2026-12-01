// default package

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class hd3 implements i66 {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;

    public hd3(Object obj) {
        this.a = (byte) 2;
        this.b = obj;
        pj2 pj2Var = pj2.c;
        Class<?> cls = obj.getClass();
        nj2 nj2Var = (nj2) pj2Var.a.get(cls);
        this.c = nj2Var == null ? pj2Var.a(cls, null) : nj2Var;
    }

    @Override // i66
    public final void b(l66 l66Var, b66 b66Var) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ry3 ry3Var = (ry3) obj;
                int i = gd3.a[b66Var.ordinal()];
                if (i == 3) {
                    (Build.VERSION.SDK_INT >= 28 ? ps2.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new rv((byte) 7), 500L);
                    ry3Var.a.b(ry3Var);
                } else if (i == 7) {
                    ue6.j("ON_ANY must not been send by anybody");
                    break;
                }
                i66 i66Var = (i66) obj2;
                if (i66Var != null) {
                    i66Var.b(l66Var, b66Var);
                    break;
                }
                break;
            case 1:
                if (b66Var == b66.ON_START) {
                    ((d66) obj).b(this);
                    ((no) obj2).g();
                    break;
                }
                break;
            default:
                HashMap hashMap = ((nj2) obj2).a;
                nj2.a((List) hashMap.get(b66Var), l66Var, b66Var, obj);
                nj2.a((List) hashMap.get(b66.ON_ANY), l66Var, b66Var, obj);
                break;
        }
    }

    public /* synthetic */ hd3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}

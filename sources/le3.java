// default package

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class le3 implements y86 {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;

    public le3(Object obj) {
        this.a = (byte) 2;
        this.b = obj;
        lk2 lk2Var = lk2.c;
        Class<?> cls = obj.getClass();
        jk2 jk2Var = (jk2) lk2Var.a.get(cls);
        this.c = jk2Var == null ? lk2Var.a(cls, null) : jk2Var;
    }

    @Override // y86
    public final void b(b96 b96Var, r86 r86Var) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                uz3 uz3Var = (uz3) obj;
                int i = ke3.a[r86Var.ordinal()];
                if (i == 3) {
                    (Build.VERSION.SDK_INT >= 28 ? rt2.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new pw((byte) 7), 500L);
                    uz3Var.a.b(uz3Var);
                } else if (i == 7) {
                    jh6.j("ON_ANY must not been send by anybody");
                    break;
                }
                y86 y86Var = (y86) obj2;
                if (y86Var != null) {
                    y86Var.b(b96Var, r86Var);
                    break;
                }
                break;
            case 1:
                if (r86Var == r86.ON_START) {
                    ((t86) obj).b(this);
                    ((np) obj2).g();
                    break;
                }
                break;
            default:
                HashMap hashMap = ((jk2) obj2).a;
                jk2.a((List) hashMap.get(r86Var), b96Var, r86Var, obj);
                jk2.a((List) hashMap.get(r86.ON_ANY), b96Var, r86Var, obj);
                break;
        }
    }

    public /* synthetic */ le3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}

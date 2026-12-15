// default package

import android.util.Pair;
import java.util.HashMap;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class m81 implements umc {
    public final /* synthetic */ n81 a;
    public final /* synthetic */ Pair b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ m81(n81 n81Var, Pair pair, Object obj, int i, Object obj2) {
        this.a = n81Var;
        this.b = pair;
        this.c = obj;
        this.d = i;
        this.e = obj2;
    }

    @Override // umc
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        Boolean bool = (Boolean) obj;
        Long l = (Long) obj3;
        n81 n81Var = this.a;
        n81Var.getClass();
        boolean booleanValue = ((Boolean) obj4).booleanValue();
        Pair pair = this.b;
        if (booleanValue) {
            if (n81Var.d == null) {
                n81Var.d = new HashMap();
            }
            long currentTimeMillis = System.currentTimeMillis();
            n81Var.d.put(pair, Long.valueOf(currentTimeMillis));
            if (n81Var instanceof ii7) {
                n81Var.h(pair.hashCode(), currentTimeMillis);
            }
        }
        boolean z = true;
        if (bool.booleanValue()) {
            Object obj5 = this.c;
            n81Var.a(pair, obj5);
            bm.f3(new fh((Object) n81Var, (Object) pair, obj5, z, (byte) 2));
        } else {
            if (obj2 != null) {
                l.getClass();
                n81Var.g(this.d, this.e, obj2);
                n81Var.a(pair, obj2);
            }
            bm.f3(new fh((Object) n81Var, (Object) pair, obj2, z, (byte) 2));
        }
    }
}

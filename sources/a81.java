// default package

import android.util.Pair;
import java.util.HashMap;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class a81 implements ofc {
    public final /* synthetic */ b81 a;
    public final /* synthetic */ Pair b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ a81(b81 b81Var, Pair pair, Object obj, int i, Object obj2) {
        this.a = b81Var;
        this.b = pair;
        this.c = obj;
        this.d = i;
        this.e = obj2;
    }

    @Override // ofc
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        Boolean bool = (Boolean) obj;
        Long l = (Long) obj3;
        b81 b81Var = this.a;
        b81Var.getClass();
        boolean booleanValue = ((Boolean) obj4).booleanValue();
        Pair pair = this.b;
        if (booleanValue) {
            if (b81Var.d == null) {
                b81Var.d = new HashMap();
            }
            long currentTimeMillis = System.currentTimeMillis();
            b81Var.d.put(pair, Long.valueOf(currentTimeMillis));
            if (b81Var instanceof yd7) {
                b81Var.h(pair.hashCode(), currentTimeMillis);
            }
        }
        boolean z = true;
        if (bool.booleanValue()) {
            Object obj5 = this.c;
            b81Var.a(pair, obj5);
            hm.c3(new lh((Object) b81Var, (Object) pair, obj5, z, (byte) 2));
        } else {
            if (obj2 != null) {
                l.getClass();
                b81Var.g(this.d, this.e, obj2);
                b81Var.a(pair, obj2);
            }
            hm.c3(new lh((Object) b81Var, (Object) pair, obj2, z, (byte) 2));
        }
    }
}

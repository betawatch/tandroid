// default package

import android.util.Pair;
import java.util.HashMap;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class t81 implements a8f {
    public final /* synthetic */ u81 a;
    public final /* synthetic */ Pair b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ t81(u81 u81Var, Pair pair, Object obj, int i, Object obj2) {
        this.a = u81Var;
        this.b = pair;
        this.c = obj;
        this.d = i;
        this.e = obj2;
    }

    @Override // a8f
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        Boolean bool = (Boolean) obj;
        Long l = (Long) obj3;
        u81 u81Var = this.a;
        u81Var.getClass();
        boolean booleanValue = ((Boolean) obj4).booleanValue();
        Pair pair = this.b;
        if (booleanValue) {
            if (u81Var.d == null) {
                u81Var.d = new HashMap();
            }
            long currentTimeMillis = System.currentTimeMillis();
            u81Var.d.put(pair, Long.valueOf(currentTimeMillis));
            if (u81Var instanceof gi7) {
                u81Var.h(pair.hashCode(), currentTimeMillis);
            }
        }
        boolean z = true;
        if (bool.booleanValue()) {
            Object obj5 = this.c;
            u81Var.a(pair, obj5);
            nm.h3(new di((Object) u81Var, (Object) pair, obj5, z, (byte) 2));
        } else {
            if (obj2 != null) {
                l.getClass();
                u81Var.g(this.d, this.e, obj2);
                u81Var.a(pair, obj2);
            }
            nm.h3(new di((Object) u81Var, (Object) pair, obj2, z, (byte) 2));
        }
    }
}

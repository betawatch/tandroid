// default package

import android.util.Pair;
import java.util.HashMap;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class ea1 implements hyc {
    public final /* synthetic */ fa1 a;
    public final /* synthetic */ Pair b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ea1(fa1 fa1Var, Pair pair, Object obj, int i, Object obj2) {
        this.a = fa1Var;
        this.b = pair;
        this.c = obj;
        this.d = i;
        this.e = obj2;
    }

    @Override // hyc
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        Boolean bool = (Boolean) obj;
        Long l = (Long) obj3;
        fa1 fa1Var = this.a;
        fa1Var.getClass();
        boolean booleanValue = ((Boolean) obj4).booleanValue();
        Pair pair = this.b;
        if (booleanValue) {
            if (fa1Var.d == null) {
                fa1Var.d = new HashMap();
            }
            long currentTimeMillis = System.currentTimeMillis();
            fa1Var.d.put(pair, Long.valueOf(currentTimeMillis));
            if (fa1Var instanceof op7) {
                fa1Var.h(pair.hashCode(), currentTimeMillis);
            }
        }
        boolean z = true;
        if (bool.booleanValue()) {
            Object obj5 = this.c;
            fa1Var.a(pair, obj5);
            cn.g3(new gi((Object) fa1Var, (Object) pair, obj5, z, (byte) 2));
        } else {
            if (obj2 != null) {
                l.getClass();
                fa1Var.g(this.d, this.e, obj2);
                fa1Var.a(pair, obj2);
            }
            cn.g3(new gi((Object) fa1Var, (Object) pair, obj2, z, (byte) 2));
        }
    }
}

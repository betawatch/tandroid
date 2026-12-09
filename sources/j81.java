// default package

import android.util.Pair;
import java.util.HashMap;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class j81 implements dlc {
    public final /* synthetic */ k81 a;
    public final /* synthetic */ Pair b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ j81(k81 k81Var, Pair pair, Object obj, int i, Object obj2) {
        this.a = k81Var;
        this.b = pair;
        this.c = obj;
        this.d = i;
        this.e = obj2;
    }

    @Override // dlc
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        Boolean bool = (Boolean) obj;
        Long l = (Long) obj3;
        k81 k81Var = this.a;
        k81Var.getClass();
        boolean booleanValue = ((Boolean) obj4).booleanValue();
        Pair pair = this.b;
        if (booleanValue) {
            if (k81Var.d == null) {
                k81Var.d = new HashMap();
            }
            long currentTimeMillis = System.currentTimeMillis();
            k81Var.d.put(pair, Long.valueOf(currentTimeMillis));
            if (k81Var instanceof wh7) {
                k81Var.h(pair.hashCode(), currentTimeMillis);
            }
        }
        boolean z = true;
        if (bool.booleanValue()) {
            Object obj5 = this.c;
            k81Var.a(pair, obj5);
            bm.f3(new fh((Object) k81Var, (Object) pair, obj5, z, (byte) 2));
        } else {
            if (obj2 != null) {
                l.getClass();
                k81Var.g(this.d, this.e, obj2);
                k81Var.a(pair, obj2);
            }
            bm.f3(new fh((Object) k81Var, (Object) pair, obj2, z, (byte) 2));
        }
    }
}

// default package

import android.util.Pair;
import java.util.HashMap;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class ca1 implements zwc {
    public final /* synthetic */ da1 a;
    public final /* synthetic */ Pair b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ca1(da1 da1Var, Pair pair, Object obj, int i, Object obj2) {
        this.a = da1Var;
        this.b = pair;
        this.c = obj;
        this.d = i;
        this.e = obj2;
    }

    @Override // zwc
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        Boolean bool = (Boolean) obj;
        Long l = (Long) obj3;
        da1 da1Var = this.a;
        da1Var.getClass();
        boolean booleanValue = ((Boolean) obj4).booleanValue();
        Pair pair = this.b;
        if (booleanValue) {
            if (da1Var.d == null) {
                da1Var.d = new HashMap();
            }
            long currentTimeMillis = System.currentTimeMillis();
            da1Var.d.put(pair, Long.valueOf(currentTimeMillis));
            if (da1Var instanceof bp7) {
                da1Var.h(pair.hashCode(), currentTimeMillis);
            }
        }
        boolean z = true;
        if (bool.booleanValue()) {
            Object obj5 = this.c;
            da1Var.a(pair, obj5);
            cn.g3(new gi((Object) da1Var, (Object) pair, obj5, z, (byte) 2));
        } else {
            if (obj2 != null) {
                l.getClass();
                da1Var.g(this.d, this.e, obj2);
                da1Var.a(pair, obj2);
            }
            cn.g3(new gi((Object) da1Var, (Object) pair, obj2, z, (byte) 2));
        }
    }
}

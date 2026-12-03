// default package

import java.util.Arrays;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class uy5 extends tlb implements zu4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ wy5 c;
    public final /* synthetic */ ep8 d;
    public final /* synthetic */ Long e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uy5(wy5 wy5Var, ep8 ep8Var, Long l, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.c = wy5Var;
        this.d = ep8Var;
        this.e = l;
    }

    @Override // ng0
    public final wy2 create(Object obj, wy2 wy2Var) {
        switch (this.a) {
            case 0:
                return new uy5(this.c, this.d, this.e, wy2Var, (byte) 0);
            default:
                return new uy5(this.c, this.d, this.e, wy2Var, (byte) 1);
        }
    }

    @Override // zu4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        ffc ffcVar = ffc.a;
        rz2 rz2Var = (rz2) obj;
        wy2 wy2Var = (wy2) obj2;
        switch (b) {
        }
        return ((uy5) create(rz2Var, wy2Var)).invokeSuspend(ffcVar);
    }

    @Override // ng0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Long l = this.e;
        ep8 ep8Var = this.d;
        wy5 wy5Var = this.c;
        sz2 sz2Var = sz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    j4f.b(obj);
                    ep4 data = wy5Var.c.a.getData();
                    this.b = true;
                    obj = qte.b(data, this);
                    if (obj == sz2Var) {
                        return sz2Var;
                    }
                } else {
                    if (!z) {
                        jnb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j4f.b(obj);
                }
                sn7 sn7Var = (sn7) obj;
                if (sn7Var == null) {
                    return l;
                }
                ep8Var.getClass();
                Object obj2 = sn7Var.a.get(ep8Var);
                if (obj2 instanceof byte[]) {
                    byte[] bArr = (byte[]) obj2;
                    obj2 = Arrays.copyOf(bArr, bArr.length);
                }
                return obj2 != null ? obj2 : l;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        j4f.b(obj);
                        return obj;
                    }
                    jnb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j4f.b(obj);
                cp8 cp8Var = wy5Var.c;
                vy5 vy5Var = new vy5(ep8Var, l, null);
                this.b = true;
                Object a = cp8Var.a(new bp8(vy5Var, null, (byte) 1), this);
                return a == sz2Var ? sz2Var : a;
        }
    }
}

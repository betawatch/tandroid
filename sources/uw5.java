// default package

import java.util.Arrays;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class uw5 extends yib implements kt4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ ww5 c;
    public final /* synthetic */ lm8 d;
    public final /* synthetic */ Long e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uw5(ww5 ww5Var, lm8 lm8Var, Long l, fy2 fy2Var, byte b) {
        super(2, fy2Var);
        this.a = b;
        this.c = ww5Var;
        this.d = lm8Var;
        this.e = l;
    }

    @Override // qg0
    public final fy2 create(Object obj, fy2 fy2Var) {
        switch (this.a) {
            case 0:
                return new uw5(this.c, this.d, this.e, fy2Var, (byte) 0);
            default:
                return new uw5(this.c, this.d, this.e, fy2Var, (byte) 1);
        }
    }

    @Override // kt4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        icc iccVar = icc.a;
        az2 az2Var = (az2) obj;
        fy2 fy2Var = (fy2) obj2;
        switch (b) {
        }
        return ((uw5) create(az2Var, fy2Var)).invokeSuspend(iccVar);
    }

    @Override // qg0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Long l = this.e;
        lm8 lm8Var = this.d;
        ww5 ww5Var = this.c;
        bz2 bz2Var = bz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    w0f.b(obj);
                    pn4 data = ww5Var.c.a.getData();
                    this.b = true;
                    obj = cqe.b(data, this);
                    if (obj == bz2Var) {
                        return bz2Var;
                    }
                } else {
                    if (!z) {
                        okb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    w0f.b(obj);
                }
                wl7 wl7Var = (wl7) obj;
                if (wl7Var == null) {
                    return l;
                }
                lm8Var.getClass();
                Object obj2 = wl7Var.a.get(lm8Var);
                if (obj2 instanceof byte[]) {
                    byte[] bArr = (byte[]) obj2;
                    obj2 = Arrays.copyOf(bArr, bArr.length);
                }
                return obj2 != null ? obj2 : l;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        w0f.b(obj);
                        return obj;
                    }
                    okb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                w0f.b(obj);
                jm8 jm8Var = ww5Var.c;
                vw5 vw5Var = new vw5(lm8Var, l, null);
                this.b = true;
                Object a = jm8Var.a(new im8(vw5Var, null, (byte) 1), this);
                return a == bz2Var ? bz2Var : a;
        }
    }
}

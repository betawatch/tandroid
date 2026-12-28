// default package

import java.util.Arrays;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class b26 extends dob implements kx4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ d26 c;
    public final /* synthetic */ ms8 d;
    public final /* synthetic */ Long e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b26(d26 d26Var, ms8 ms8Var, Long l, uy2 uy2Var, byte b) {
        super(2, uy2Var);
        this.a = b;
        this.c = d26Var;
        this.d = ms8Var;
        this.e = l;
    }

    @Override // oh0
    public final uy2 create(Object obj, uy2 uy2Var) {
        switch (this.a) {
            case 0:
                return new b26(this.c, this.d, this.e, uy2Var, (byte) 0);
            default:
                return new b26(this.c, this.d, this.e, uy2Var, (byte) 1);
        }
    }

    @Override // kx4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        j4f j4fVar = j4f.a;
        pz2 pz2Var = (pz2) obj;
        uy2 uy2Var = (uy2) obj2;
        switch (b) {
        }
        return ((b26) create(pz2Var, uy2Var)).invokeSuspend(j4fVar);
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Long l = this.e;
        ms8 ms8Var = this.d;
        d26 d26Var = this.c;
        qz2 qz2Var = qz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    gwh.b(obj);
                    er4 data = d26Var.c.a.getData();
                    this.b = true;
                    obj = slh.b(data, this);
                    if (obj == qz2Var) {
                        return qz2Var;
                    }
                } else {
                    if (!z) {
                        vce.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    gwh.b(obj);
                }
                iq7 iq7Var = (iq7) obj;
                if (iq7Var == null) {
                    return l;
                }
                ms8Var.getClass();
                Object obj2 = iq7Var.a.get(ms8Var);
                if (obj2 instanceof byte[]) {
                    byte[] bArr = (byte[]) obj2;
                    obj2 = Arrays.copyOf(bArr, bArr.length);
                }
                return obj2 != null ? obj2 : l;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        gwh.b(obj);
                        return obj;
                    }
                    vce.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                gwh.b(obj);
                ks8 ks8Var = d26Var.c;
                c26 c26Var = new c26(ms8Var, l, null);
                this.b = true;
                Object a = ks8Var.a(new js8(c26Var, null, (byte) 1), this);
                return a == qz2Var ? qz2Var : a;
        }
    }
}

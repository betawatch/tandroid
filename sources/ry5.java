// default package

import java.util.Arrays;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ry5 extends ajb implements vu4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ ty5 c;
    public final /* synthetic */ hp8 d;
    public final /* synthetic */ Long e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ry5(ty5 ty5Var, hp8 hp8Var, Long l, hx2 hx2Var, byte b) {
        super(2, hx2Var);
        this.a = b;
        this.c = ty5Var;
        this.d = hp8Var;
        this.e = l;
    }

    @Override // ih0
    public final hx2 create(Object obj, hx2 hx2Var) {
        switch (this.a) {
            case 0:
                return new ry5(this.c, this.d, this.e, hx2Var, (byte) 0);
            default:
                return new ry5(this.c, this.d, this.e, hx2Var, (byte) 1);
        }
    }

    @Override // vu4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fgf fgfVar = fgf.a;
        cy2 cy2Var = (cy2) obj;
        hx2 hx2Var = (hx2) obj2;
        switch (b) {
        }
        return ((ry5) create(cy2Var, hx2Var)).invokeSuspend(fgfVar);
    }

    @Override // ih0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Long l = this.e;
        hp8 hp8Var = this.d;
        ty5 ty5Var = this.c;
        dy2 dy2Var = dy2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    x7i.b(obj);
                    to4 data = ty5Var.c.a.getData();
                    this.b = true;
                    obj = pxh.b(data, this);
                    if (obj == dy2Var) {
                        return dy2Var;
                    }
                } else {
                    if (!z) {
                        une.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x7i.b(obj);
                }
                in7 in7Var = (in7) obj;
                if (in7Var == null) {
                    return l;
                }
                hp8Var.getClass();
                Object obj2 = in7Var.a.get(hp8Var);
                if (obj2 instanceof byte[]) {
                    byte[] bArr = (byte[]) obj2;
                    obj2 = Arrays.copyOf(bArr, bArr.length);
                }
                return obj2 != null ? obj2 : l;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        x7i.b(obj);
                        return obj;
                    }
                    une.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x7i.b(obj);
                fp8 fp8Var = ty5Var.c;
                sy5 sy5Var = new sy5(hp8Var, l, null);
                this.b = true;
                Object a = fp8Var.a(new ep8(sy5Var, null, (byte) 1), this);
                return a == dy2Var ? dy2Var : a;
        }
    }
}

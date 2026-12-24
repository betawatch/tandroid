// default package

import java.util.Arrays;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class b86 extends i0c implements q15 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ d86 c;
    public final /* synthetic */ a19 d;
    public final /* synthetic */ Long e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b86(d86 d86Var, a19 a19Var, Long l, x13 x13Var, byte b) {
        super(2, x13Var);
        this.a = b;
        this.c = d86Var;
        this.d = a19Var;
        this.e = l;
    }

    @Override // ki0
    public final x13 create(Object obj, x13 x13Var) {
        switch (this.a) {
            case 0:
                return new b86(this.c, this.d, this.e, x13Var, (byte) 0);
            default:
                return new b86(this.c, this.d, this.e, x13Var, (byte) 1);
        }
    }

    @Override // q15
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        nuc nucVar = nuc.a;
        s23 s23Var = (s23) obj;
        x13 x13Var = (x13) obj2;
        switch (b) {
        }
        return ((b86) create(s23Var, x13Var)).invokeSuspend(nucVar);
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Long l = this.e;
        a19 a19Var = this.d;
        d86 d86Var = this.c;
        t23 t23Var = t23.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    jmf.b(obj);
                    iv4 data = d86Var.c.a.getData();
                    this.b = true;
                    obj = obf.b(data, this);
                    if (obj == t23Var) {
                        return t23Var;
                    }
                } else {
                    if (!z) {
                        w5c.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    jmf.b(obj);
                }
                qx7 qx7Var = (qx7) obj;
                if (qx7Var == null) {
                    return l;
                }
                a19Var.getClass();
                Object obj2 = qx7Var.a.get(a19Var);
                if (obj2 instanceof byte[]) {
                    byte[] bArr = (byte[]) obj2;
                    obj2 = Arrays.copyOf(bArr, bArr.length);
                }
                return obj2 != null ? obj2 : l;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        jmf.b(obj);
                        return obj;
                    }
                    w5c.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                jmf.b(obj);
                y09 y09Var = d86Var.c;
                c86 c86Var = new c86(a19Var, l, null);
                this.b = true;
                Object a = y09Var.a(new x09(c86Var, null, (byte) 1), this);
                return a == t23Var ? t23Var : a;
        }
    }
}

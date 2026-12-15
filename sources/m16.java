// default package

import java.util.Arrays;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class m16 extends dqb implements hw4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ o16 c;
    public final /* synthetic */ us8 d;
    public final /* synthetic */ Long e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m16(o16 o16Var, us8 us8Var, Long l, qz2 qz2Var, byte b) {
        super(2, qz2Var);
        this.a = b;
        this.c = o16Var;
        this.d = us8Var;
        this.e = l;
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        switch (this.a) {
            case 0:
                return new m16(this.c, this.d, this.e, qz2Var, (byte) 0);
            default:
                return new m16(this.c, this.d, this.e, qz2Var, (byte) 1);
        }
    }

    @Override // hw4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        ojc ojcVar = ojc.a;
        l03 l03Var = (l03) obj;
        qz2 qz2Var = (qz2) obj2;
        switch (b) {
        }
        return ((m16) create(l03Var, qz2Var)).invokeSuspend(ojcVar);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Long l = this.e;
        us8 us8Var = this.d;
        o16 o16Var = this.c;
        m03 m03Var = m03.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    c9f.b(obj);
                    kq4 data = o16Var.c.a.getData();
                    this.b = true;
                    obj = gye.b(data, this);
                    if (obj == m03Var) {
                        return m03Var;
                    }
                } else {
                    if (!z) {
                        trb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    c9f.b(obj);
                }
                eq7 eq7Var = (eq7) obj;
                if (eq7Var == null) {
                    return l;
                }
                us8Var.getClass();
                Object obj2 = eq7Var.a.get(us8Var);
                if (obj2 instanceof byte[]) {
                    byte[] bArr = (byte[]) obj2;
                    obj2 = Arrays.copyOf(bArr, bArr.length);
                }
                return obj2 != null ? obj2 : l;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        c9f.b(obj);
                        return obj;
                    }
                    trb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                c9f.b(obj);
                ss8 ss8Var = o16Var.c;
                n16 n16Var = new n16(us8Var, l, null);
                this.b = true;
                Object a = ss8Var.a(new rs8(n16Var, null, (byte) 1), this);
                return a == m03Var ? m03Var : a;
        }
    }
}

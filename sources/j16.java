// default package

import java.util.Arrays;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class j16 extends spb implements ew4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ l16 c;
    public final /* synthetic */ qs8 d;
    public final /* synthetic */ Long e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j16(l16 l16Var, qs8 qs8Var, Long l, qz2 qz2Var, byte b) {
        super(2, qz2Var);
        this.a = b;
        this.c = l16Var;
        this.d = qs8Var;
        this.e = l;
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        switch (this.a) {
            case 0:
                return new j16(this.c, this.d, this.e, qz2Var, (byte) 0);
            default:
                return new j16(this.c, this.d, this.e, qz2Var, (byte) 1);
        }
    }

    @Override // ew4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fjc fjcVar = fjc.a;
        l03 l03Var = (l03) obj;
        qz2 qz2Var = (qz2) obj2;
        switch (b) {
        }
        return ((j16) create(l03Var, qz2Var)).invokeSuspend(fjcVar);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Long l = this.e;
        qs8 qs8Var = this.d;
        l16 l16Var = this.c;
        m03 m03Var = m03.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    q8f.b(obj);
                    hq4 data = l16Var.c.a.getData();
                    this.b = true;
                    obj = uxe.b(data, this);
                    if (obj == m03Var) {
                        return m03Var;
                    }
                } else {
                    if (!z) {
                        irb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    q8f.b(obj);
                }
                aq7 aq7Var = (aq7) obj;
                if (aq7Var == null) {
                    return l;
                }
                qs8Var.getClass();
                Object obj2 = aq7Var.a.get(qs8Var);
                if (obj2 instanceof byte[]) {
                    byte[] bArr = (byte[]) obj2;
                    obj2 = Arrays.copyOf(bArr, bArr.length);
                }
                return obj2 != null ? obj2 : l;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        q8f.b(obj);
                        return obj;
                    }
                    irb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                q8f.b(obj);
                os8 os8Var = l16Var.c;
                k16 k16Var = new k16(qs8Var, l, null);
                this.b = true;
                Object a = os8Var.a(new ns8(k16Var, null, (byte) 1), this);
                return a == m03Var ? m03Var : a;
        }
    }
}

// default package

import java.util.Arrays;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class o16 extends fqb implements jw4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ q16 c;
    public final /* synthetic */ ws8 d;
    public final /* synthetic */ Long e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o16(q16 q16Var, ws8 ws8Var, Long l, qz2 qz2Var, byte b) {
        super(2, qz2Var);
        this.a = b;
        this.c = q16Var;
        this.d = ws8Var;
        this.e = l;
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        switch (this.a) {
            case 0:
                return new o16(this.c, this.d, this.e, qz2Var, (byte) 0);
            default:
                return new o16(this.c, this.d, this.e, qz2Var, (byte) 1);
        }
    }

    @Override // jw4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        qjc qjcVar = qjc.a;
        l03 l03Var = (l03) obj;
        qz2 qz2Var = (qz2) obj2;
        switch (b) {
        }
        return ((o16) create(l03Var, qz2Var)).invokeSuspend(qjcVar);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Long l = this.e;
        ws8 ws8Var = this.d;
        q16 q16Var = this.c;
        m03 m03Var = m03.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    e9f.b(obj);
                    kq4 data = q16Var.c.a.getData();
                    this.b = true;
                    obj = iye.b(data, this);
                    if (obj == m03Var) {
                        return m03Var;
                    }
                } else {
                    if (!z) {
                        vrb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    e9f.b(obj);
                }
                gq7 gq7Var = (gq7) obj;
                if (gq7Var == null) {
                    return l;
                }
                ws8Var.getClass();
                Object obj2 = gq7Var.a.get(ws8Var);
                if (obj2 instanceof byte[]) {
                    byte[] bArr = (byte[]) obj2;
                    obj2 = Arrays.copyOf(bArr, bArr.length);
                }
                return obj2 != null ? obj2 : l;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        e9f.b(obj);
                        return obj;
                    }
                    vrb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                e9f.b(obj);
                us8 us8Var = q16Var.c;
                p16 p16Var = new p16(ws8Var, l, null);
                this.b = true;
                Object a = us8Var.a(new ts8(p16Var, null, (byte) 1), this);
                return a == m03Var ? m03Var : a;
        }
    }
}

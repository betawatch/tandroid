// default package

import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ow5 extends sdb implements bt4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ qw5 c;
    public final /* synthetic */ hm8 d;
    public final /* synthetic */ Long e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ow5(qw5 qw5Var, hm8 hm8Var, Long l, iw2 iw2Var, byte b) {
        super(2, iw2Var);
        this.a = b;
        this.c = qw5Var;
        this.d = hm8Var;
        this.e = l;
    }

    @Override // hh0
    public final iw2 create(Object obj, iw2 iw2Var) {
        switch (this.a) {
            case 0:
                return new ow5(this.c, this.d, this.e, iw2Var, (byte) 0);
            default:
                return new ow5(this.c, this.d, this.e, iw2Var, (byte) 1);
        }
    }

    @Override // bt4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        egf egfVar = egf.a;
        cx2 cx2Var = (cx2) obj;
        iw2 iw2Var = (iw2) obj2;
        switch (b) {
        }
        return ((ow5) create(cx2Var, iw2Var)).invokeSuspend(egfVar);
    }

    @Override // hh0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Long l = this.e;
        hm8 hm8Var = this.d;
        qw5 qw5Var = this.c;
        dx2 dx2Var = dx2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    d8i.b(obj);
                    zm4 data = qw5Var.c.a.getData();
                    this.b = true;
                    obj = vxh.b(data, this);
                    if (obj == dx2Var) {
                        return dx2Var;
                    }
                } else {
                    if (!z) {
                        fce.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d8i.b(obj);
                }
                tk7 tk7Var = (tk7) obj;
                if (tk7Var == null) {
                    return l;
                }
                hm8Var.getClass();
                Object obj2 = tk7Var.a.get(hm8Var);
                if (obj2 instanceof byte[]) {
                    byte[] bArr = (byte[]) obj2;
                    obj2 = Arrays.copyOf(bArr, bArr.length);
                }
                return obj2 != null ? obj2 : l;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        d8i.b(obj);
                        return obj;
                    }
                    fce.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d8i.b(obj);
                fm8 fm8Var = qw5Var.c;
                pw5 pw5Var = new pw5(hm8Var, l, null);
                this.b = true;
                Object a = fm8Var.a(new em8(pw5Var, null, (byte) 1), this);
                return a == dx2Var ? dx2Var : a;
        }
    }
}

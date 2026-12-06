// default package

import java.util.Arrays;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class lz5 extends pnb implements ov4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ nz5 c;
    public final /* synthetic */ vq8 d;
    public final /* synthetic */ Long e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lz5(nz5 nz5Var, vq8 vq8Var, Long l, bz2 bz2Var, byte b) {
        super(2, bz2Var);
        this.a = b;
        this.c = nz5Var;
        this.d = vq8Var;
        this.e = l;
    }

    @Override // tg0
    public final bz2 create(Object obj, bz2 bz2Var) {
        switch (this.a) {
            case 0:
                return new lz5(this.c, this.d, this.e, bz2Var, (byte) 0);
            default:
                return new lz5(this.c, this.d, this.e, bz2Var, (byte) 1);
        }
    }

    @Override // ov4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        chc chcVar = chc.a;
        wz2 wz2Var = (wz2) obj;
        bz2 bz2Var = (bz2) obj2;
        switch (b) {
        }
        return ((lz5) create(wz2Var, bz2Var)).invokeSuspend(chcVar);
    }

    @Override // tg0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Long l = this.e;
        vq8 vq8Var = this.d;
        nz5 nz5Var = this.c;
        xz2 xz2Var = xz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    i6f.b(obj);
                    qp4 data = nz5Var.c.a.getData();
                    this.b = true;
                    obj = lve.b(data, this);
                    if (obj == xz2Var) {
                        return xz2Var;
                    }
                } else {
                    if (!z) {
                        fpb.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    i6f.b(obj);
                }
                ko7 ko7Var = (ko7) obj;
                if (ko7Var == null) {
                    return l;
                }
                vq8Var.getClass();
                Object obj2 = ko7Var.a.get(vq8Var);
                if (obj2 instanceof byte[]) {
                    byte[] bArr = (byte[]) obj2;
                    obj2 = Arrays.copyOf(bArr, bArr.length);
                }
                return obj2 != null ? obj2 : l;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        i6f.b(obj);
                        return obj;
                    }
                    fpb.c("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i6f.b(obj);
                tq8 tq8Var = nz5Var.c;
                mz5 mz5Var = new mz5(vq8Var, l, null);
                this.b = true;
                Object a = tq8Var.a(new sq8(mz5Var, null, (byte) 1), this);
                return a == xz2Var ? xz2Var : a;
        }
    }
}

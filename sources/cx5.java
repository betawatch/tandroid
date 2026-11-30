// default package

import java.util.Arrays;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class cx5 extends vjb implements kt4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ ex5 c;
    public final /* synthetic */ kn8 d;
    public final /* synthetic */ Long e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cx5(ex5 ex5Var, kn8 kn8Var, Long l, kx2 kx2Var, byte b) {
        super(2, kx2Var);
        this.a = b;
        this.c = ex5Var;
        this.d = kn8Var;
        this.e = l;
    }

    @Override // qf0
    public final kx2 create(Object obj, kx2 kx2Var) {
        switch (this.a) {
            case 0:
                return new cx5(this.c, this.d, this.e, kx2Var, (byte) 0);
            default:
                return new cx5(this.c, this.d, this.e, kx2Var, (byte) 1);
        }
    }

    @Override // kt4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        edc edcVar = edc.a;
        fy2 fy2Var = (fy2) obj;
        kx2 kx2Var = (kx2) obj2;
        switch (b) {
        }
        return ((cx5) create(fy2Var, kx2Var)).invokeSuspend(edcVar);
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Long l = this.e;
        kn8 kn8Var = this.d;
        ex5 ex5Var = this.c;
        gy2 gy2Var = gy2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    e2f.b(obj);
                    on4 data = ex5Var.c.a.getData();
                    this.b = true;
                    obj = ore.b(data, this);
                    if (obj == gy2Var) {
                        return gy2Var;
                    }
                } else {
                    if (!z) {
                        llb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    e2f.b(obj);
                }
                dm7 dm7Var = (dm7) obj;
                if (dm7Var == null) {
                    return l;
                }
                kn8Var.getClass();
                Object obj2 = dm7Var.a.get(kn8Var);
                if (obj2 instanceof byte[]) {
                    byte[] bArr = (byte[]) obj2;
                    obj2 = Arrays.copyOf(bArr, bArr.length);
                }
                return obj2 != null ? obj2 : l;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        e2f.b(obj);
                        return obj;
                    }
                    llb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                e2f.b(obj);
                in8 in8Var = ex5Var.c;
                dx5 dx5Var = new dx5(kn8Var, l, null);
                this.b = true;
                Object a = in8Var.a(new hn8(dx5Var, null, (byte) 1), this);
                return a == gy2Var ? gy2Var : a;
        }
    }
}

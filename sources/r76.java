// default package

import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class r76 extends uyb implements j15 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ t76 c;
    public final /* synthetic */ xz8 d;
    public final /* synthetic */ Long e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r76(t76 t76Var, xz8 xz8Var, Long l, o13 o13Var, byte b) {
        super(2, o13Var);
        this.a = b;
        this.c = t76Var;
        this.d = xz8Var;
        this.e = l;
    }

    @Override // hi0
    public final o13 create(Object obj, o13 o13Var) {
        switch (this.a) {
            case 0:
                return new r76(this.c, this.d, this.e, o13Var, (byte) 0);
            default:
                return new r76(this.c, this.d, this.e, o13Var, (byte) 1);
        }
    }

    @Override // j15
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fce fceVar = fce.a;
        j23 j23Var = (j23) obj;
        o13 o13Var = (o13) obj2;
        switch (b) {
        }
        return ((r76) create(j23Var, o13Var)).invokeSuspend(fceVar);
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Long l = this.e;
        xz8 xz8Var = this.d;
        t76 t76Var = this.c;
        k23 k23Var = k23.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    c4h.b(obj);
                    bv4 data = t76Var.c.a.getData();
                    this.b = true;
                    obj = htg.b(data, this);
                    if (obj == k23Var) {
                        return k23Var;
                    }
                } else {
                    if (!z) {
                        ujd.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    c4h.b(obj);
                }
                yw7 yw7Var = (yw7) obj;
                if (yw7Var == null) {
                    return l;
                }
                xz8Var.getClass();
                Object obj2 = yw7Var.a.get(xz8Var);
                if (obj2 instanceof byte[]) {
                    byte[] bArr = (byte[]) obj2;
                    obj2 = Arrays.copyOf(bArr, bArr.length);
                }
                return obj2 != null ? obj2 : l;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        c4h.b(obj);
                        return obj;
                    }
                    ujd.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                c4h.b(obj);
                vz8 vz8Var = t76Var.c;
                s76 s76Var = new s76(xz8Var, l, null);
                this.b = true;
                Object a = vz8Var.a(new uz8(s76Var, null, (byte) 1), this);
                return a == k23Var ? k23Var : a;
        }
    }
}

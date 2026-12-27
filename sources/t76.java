// default package

import java.util.Arrays;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class t76 extends b0c implements k15 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ v76 c;
    public final /* synthetic */ x09 d;
    public final /* synthetic */ Long e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t76(v76 v76Var, x09 x09Var, Long l, p13 p13Var, byte b) {
        super(2, p13Var);
        this.a = b;
        this.c = v76Var;
        this.d = x09Var;
        this.e = l;
    }

    @Override // hi0
    public final p13 create(Object obj, p13 p13Var) {
        switch (this.a) {
            case 0:
                return new t76(this.c, this.d, this.e, p13Var, (byte) 0);
            default:
                return new t76(this.c, this.d, this.e, p13Var, (byte) 1);
        }
    }

    @Override // k15
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        rde rdeVar = rde.a;
        k23 k23Var = (k23) obj;
        p13 p13Var = (p13) obj2;
        switch (b) {
        }
        return ((t76) create(k23Var, p13Var)).invokeSuspend(rdeVar);
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Long l = this.e;
        x09 x09Var = this.d;
        v76 v76Var = this.c;
        l23 l23Var = l23.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    q5h.b(obj);
                    cv4 data = v76Var.c.a.getData();
                    this.b = true;
                    obj = vug.b(data, this);
                    if (obj == l23Var) {
                        return l23Var;
                    }
                } else {
                    if (!z) {
                        dld.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    q5h.b(obj);
                }
                mx7 mx7Var = (mx7) obj;
                if (mx7Var == null) {
                    return l;
                }
                x09Var.getClass();
                Object obj2 = mx7Var.a.get(x09Var);
                if (obj2 instanceof byte[]) {
                    byte[] bArr = (byte[]) obj2;
                    obj2 = Arrays.copyOf(bArr, bArr.length);
                }
                return obj2 != null ? obj2 : l;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        q5h.b(obj);
                        return obj;
                    }
                    dld.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                q5h.b(obj);
                v09 v09Var = v76Var.c;
                u76 u76Var = new u76(x09Var, l, null);
                this.b = true;
                Object a = v09Var.a(new u09(u76Var, null, (byte) 1), this);
                return a == l23Var ? l23Var : a;
        }
    }
}

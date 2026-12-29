// default package

import java.util.HashSet;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class uv7 implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv7 b;

    public /* synthetic */ uv7(yv7 yv7Var, byte b) {
        this.a = b;
        this.b = yv7Var;
    }

    @Override // ubf
    public final void a(Object obj) {
        byte b = this.a;
        yv7 yv7Var = this.b;
        switch (b) {
            case 0:
                yv7Var.n0((HashSet) obj);
                break;
            case 1:
                yv7Var.t0((String) obj);
                break;
            case 2:
                int parseInt = Integer.parseInt((String) obj);
                HashSet hashSet = yv7Var.s;
                if (!hashSet.remove(Integer.valueOf(parseInt))) {
                    hashSet.add(Integer.valueOf(parseInt));
                }
                yv7Var.l0();
                break;
            case 3:
                yv7Var.o0((String) obj);
                break;
            case 4:
                yv7Var.p0((String) obj);
                break;
            default:
                yv7Var.f = true;
                yv7Var.L = ((Integer) obj).intValue();
                break;
        }
    }
}

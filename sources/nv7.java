// default package

import java.util.HashSet;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nv7 implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rv7 b;

    public /* synthetic */ nv7(rv7 rv7Var, byte b) {
        this.a = b;
        this.b = rv7Var;
    }

    @Override // cqc
    public final void a(Object obj) {
        byte b = this.a;
        rv7 rv7Var = this.b;
        switch (b) {
            case 0:
                rv7Var.f0((HashSet) obj);
                break;
            case 1:
                rv7Var.l0((String) obj);
                break;
            case 2:
                int parseInt = Integer.parseInt((String) obj);
                HashSet hashSet = rv7Var.s;
                if (!hashSet.remove(Integer.valueOf(parseInt))) {
                    hashSet.add(Integer.valueOf(parseInt));
                }
                rv7Var.d0();
                break;
            case 3:
                rv7Var.g0((String) obj);
                break;
            case 4:
                rv7Var.h0((String) obj);
                break;
            default:
                rv7Var.f = true;
                rv7Var.I = ((Integer) obj).intValue();
                break;
        }
    }
}

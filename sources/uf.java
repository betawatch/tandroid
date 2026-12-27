// default package

import j$.time.LocalDate;
import j$.time.ZoneOffset;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uf implements y58, io0, zn9, bl6, fy2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ uf(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // fy2
    public final void accept(Object obj) {
        byte b = this.a;
        int i = this.b;
        kx8 kx8Var = (kx8) obj;
        switch (b) {
            case 7:
                kx8Var.e0(i);
                break;
            case 8:
                kx8Var.K(i);
                break;
            case 9:
                kx8Var.n0(i);
                break;
            default:
                kx8Var.I0(i);
                break;
        }
    }

    @Override // y58
    public final String c(int i) {
        byte b = this.a;
        int i2 = this.b;
        switch (b) {
            case 0:
                return i == i2 ? "—" : String.format("%02d", Integer.valueOf(i));
            default:
                if (i == 0) {
                    return qo6.M0(2131748170, null);
                }
                LocalDate plusDays = LocalDate.now().plusDays(i);
                int year = plusDays.getYear();
                long epochMilli = plusDays.atStartOfDay().toInstant(ZoneOffset.UTC).toEpochMilli();
                if (year != i2) {
                    return qo6.D0().x0().format(epochMilli);
                }
                return qo6.D0().z0().format(epochMilli) + ", " + qo6.D0().v0().format(epochMilli);
        }
    }

    @Override // io0
    public final int f(krd krdVar, boolean z) {
        return r1g.n(il6.e(262144) ? 0.85f : 0.8f, ord.u0(this.b, krdVar), ord.u0(ord.X5, krdVar));
    }

    @Override // bl6
    public final void invoke(Object obj) {
        byte b = this.a;
        int i = this.b;
        xw8 xw8Var = (xw8) obj;
        switch (b) {
            case 4:
                xw8Var.g(i);
                break;
            default:
                xw8Var.h(i);
                break;
        }
    }

    @Override // zn9
    public final int run() {
        return this.b;
    }
}

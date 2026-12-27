// default package

import j$.time.LocalDate;
import j$.time.ZoneOffset;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uf implements k58, io0, an9, zk6, ey2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ uf(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // ey2
    public final void accept(Object obj) {
        byte b = this.a;
        int i = this.b;
        kw8 kw8Var = (kw8) obj;
        switch (b) {
            case 7:
                kw8Var.e0(i);
                break;
            case 8:
                kw8Var.K(i);
                break;
            case 9:
                kw8Var.n0(i);
                break;
            default:
                kw8Var.I0(i);
                break;
        }
    }

    @Override // k58
    public final String c(int i) {
        byte b = this.a;
        int i2 = this.b;
        switch (b) {
            case 0:
                return i == i2 ? "—" : String.format("%02d", Integer.valueOf(i));
            default:
                if (i == 0) {
                    return oo6.M0(2131748170, null);
                }
                LocalDate plusDays = LocalDate.now().plusDays(i);
                int year = plusDays.getYear();
                long epochMilli = plusDays.atStartOfDay().toInstant(ZoneOffset.UTC).toEpochMilli();
                if (year != i2) {
                    return oo6.D0().x0().format(epochMilli);
                }
                return oo6.D0().z0().format(epochMilli) + ", " + oo6.D0().v0().format(epochMilli);
        }
    }

    @Override // io0
    public final int f(bqd bqdVar, boolean z) {
        return d0g.n(gl6.e(262144) ? 0.85f : 0.8f, fqd.u0(this.b, bqdVar), fqd.u0(fqd.X5, bqdVar));
    }

    @Override // zk6
    public final void invoke(Object obj) {
        byte b = this.a;
        int i = this.b;
        xv8 xv8Var = (xv8) obj;
        switch (b) {
            case 4:
                xv8Var.g(i);
                break;
            default:
                xv8Var.h(i);
                break;
        }
    }

    @Override // an9
    public final int run() {
        return this.b;
    }
}

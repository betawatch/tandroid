// default package

import j$.time.LocalDate;
import j$.time.ZoneOffset;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class te implements qz7, um0, mh9, gf6, cw2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ te(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // cw2
    public final void accept(Object obj) {
        byte b = this.a;
        int i = this.b;
        br8 br8Var = (br8) obj;
        switch (b) {
            case 7:
                br8Var.e0(i);
                break;
            case 8:
                br8Var.K(i);
                break;
            case 9:
                br8Var.n0(i);
                break;
            default:
                br8Var.I0(i);
                break;
        }
    }

    @Override // qz7
    public final String c(int i) {
        byte b = this.a;
        int i2 = this.b;
        switch (b) {
            case 0:
                return i == i2 ? "—" : String.format("%02d", Integer.valueOf(i));
            default:
                if (i == 0) {
                    return wi6.M0(2131748200, null);
                }
                LocalDate plusDays = LocalDate.now().plusDays(i);
                int year = plusDays.getYear();
                long epochMilli = plusDays.atStartOfDay().toInstant(ZoneOffset.UTC).toEpochMilli();
                if (year != i2) {
                    return wi6.D0().x0().format(epochMilli);
                }
                return wi6.D0().z0().format(epochMilli) + ", " + wi6.D0().v0().format(epochMilli);
        }
    }

    @Override // gf6
    public final void invoke(Object obj) {
        byte b = this.a;
        int i = this.b;
        oq8 oq8Var = (oq8) obj;
        switch (b) {
            case 4:
                oq8Var.g(i);
                break;
            default:
                oq8Var.f(i);
                break;
        }
    }

    @Override // um0
    public final int m(k0c k0cVar, boolean z) {
        return v7e.n(nf6.e(262144) ? 0.85f : 0.8f, p0c.u0(this.b, k0cVar), p0c.u0(p0c.X5, k0cVar));
    }

    @Override // mh9
    public final int run() {
        return this.b;
    }
}

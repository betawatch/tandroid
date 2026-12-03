// default package

import j$.time.LocalDate;
import j$.time.ZoneOffset;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ge implements bv7, xb9, ac6, lv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ ge(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // lv2
    public final void accept(Object obj) {
        byte b = this.a;
        int i = this.b;
        ul8 ul8Var = (ul8) obj;
        switch (b) {
            case 6:
                ul8Var.e0(i);
                break;
            case 7:
                ul8Var.K(i);
                break;
            case 8:
                ul8Var.n0(i);
                break;
            default:
                ul8Var.I0(i);
                break;
        }
    }

    @Override // bv7
    public final String c(int i) {
        byte b = this.a;
        int i2 = this.b;
        switch (b) {
            case 0:
                return i == i2 ? "—" : String.format("%02d", Integer.valueOf(i));
            default:
                if (i == 0) {
                    return qf6.M0(2131748274, null);
                }
                LocalDate plusDays = LocalDate.now().plusDays(i);
                int year = plusDays.getYear();
                long epochMilli = plusDays.atStartOfDay().toInstant(ZoneOffset.UTC).toEpochMilli();
                if (year != i2) {
                    return qf6.D0().x0().format(epochMilli);
                }
                return qf6.D0().z0().format(epochMilli) + ", " + qf6.D0().v0().format(epochMilli);
        }
    }

    @Override // ac6
    public final void invoke(Object obj) {
        byte b = this.a;
        int i = this.b;
        hl8 hl8Var = (hl8) obj;
        switch (b) {
            case 3:
                hl8Var.g(i);
                break;
            default:
                hl8Var.f(i);
                break;
        }
    }

    @Override // xb9
    public final int run() {
        return this.b;
    }
}

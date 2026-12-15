// default package

import j$.time.LocalDate;
import j$.time.ZoneOffset;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class te implements ky7, of9, re6, ew2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ te(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // ew2
    public final void accept(Object obj) {
        byte b = this.a;
        int i = this.b;
        ip8 ip8Var = (ip8) obj;
        switch (b) {
            case 6:
                ip8Var.e0(i);
                break;
            case 7:
                ip8Var.K(i);
                break;
            case 8:
                ip8Var.n0(i);
                break;
            default:
                ip8Var.I0(i);
                break;
        }
    }

    @Override // ky7
    public final String c(int i) {
        byte b = this.a;
        int i2 = this.b;
        switch (b) {
            case 0:
                return i == i2 ? "—" : String.format("%02d", Integer.valueOf(i));
            default:
                if (i == 0) {
                    return hi6.M0(2131748249, null);
                }
                LocalDate plusDays = LocalDate.now().plusDays(i);
                int year = plusDays.getYear();
                long epochMilli = plusDays.atStartOfDay().toInstant(ZoneOffset.UTC).toEpochMilli();
                if (year != i2) {
                    return hi6.D0().x0().format(epochMilli);
                }
                return hi6.D0().z0().format(epochMilli) + ", " + hi6.D0().v0().format(epochMilli);
        }
    }

    @Override // re6
    public final void invoke(Object obj) {
        byte b = this.a;
        int i = this.b;
        vo8 vo8Var = (vo8) obj;
        switch (b) {
            case 3:
                vo8Var.g(i);
                break;
            default:
                vo8Var.e(i);
                break;
        }
    }

    @Override // of9
    public final int run() {
        return this.b;
    }
}

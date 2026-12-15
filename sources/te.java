// default package

import j$.time.LocalDate;
import j$.time.ZoneOffset;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class te implements ly7, pf9, se6, ew2 {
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
        jp8 jp8Var = (jp8) obj;
        switch (b) {
            case 6:
                jp8Var.e0(i);
                break;
            case 7:
                jp8Var.K(i);
                break;
            case 8:
                jp8Var.n0(i);
                break;
            default:
                jp8Var.I0(i);
                break;
        }
    }

    @Override // ly7
    public final String c(int i) {
        byte b = this.a;
        int i2 = this.b;
        switch (b) {
            case 0:
                return i == i2 ? "—" : String.format("%02d", Integer.valueOf(i));
            default:
                if (i == 0) {
                    return ii6.M0(2131748249, null);
                }
                LocalDate plusDays = LocalDate.now().plusDays(i);
                int year = plusDays.getYear();
                long epochMilli = plusDays.atStartOfDay().toInstant(ZoneOffset.UTC).toEpochMilli();
                if (year != i2) {
                    return ii6.D0().x0().format(epochMilli);
                }
                return ii6.D0().z0().format(epochMilli) + ", " + ii6.D0().v0().format(epochMilli);
        }
    }

    @Override // se6
    public final void invoke(Object obj) {
        byte b = this.a;
        int i = this.b;
        wo8 wo8Var = (wo8) obj;
        switch (b) {
            case 3:
                wo8Var.g(i);
                break;
            default:
                wo8Var.e(i);
                break;
        }
    }

    @Override // pf9
    public final int run() {
        return this.b;
    }
}

// default package

import j$.time.LocalDate;
import j$.time.ZoneOffset;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class te implements hy7, lf9, pe6, ew2 {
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
        fp8 fp8Var = (fp8) obj;
        switch (b) {
            case 6:
                fp8Var.e0(i);
                break;
            case 7:
                fp8Var.K(i);
                break;
            case 8:
                fp8Var.n0(i);
                break;
            default:
                fp8Var.I0(i);
                break;
        }
    }

    @Override // hy7
    public final String c(int i) {
        byte b = this.a;
        int i2 = this.b;
        switch (b) {
            case 0:
                return i == i2 ? "—" : String.format("%02d", Integer.valueOf(i));
            default:
                if (i == 0) {
                    return fi6.M0(2131748249, null);
                }
                LocalDate plusDays = LocalDate.now().plusDays(i);
                int year = plusDays.getYear();
                long epochMilli = plusDays.atStartOfDay().toInstant(ZoneOffset.UTC).toEpochMilli();
                if (year != i2) {
                    return fi6.D0().x0().format(epochMilli);
                }
                return fi6.D0().z0().format(epochMilli) + ", " + fi6.D0().v0().format(epochMilli);
        }
    }

    @Override // pe6
    public final void invoke(Object obj) {
        byte b = this.a;
        int i = this.b;
        so8 so8Var = (so8) obj;
        switch (b) {
            case 3:
                so8Var.g(i);
                break;
            default:
                so8Var.e(i);
                break;
        }
    }

    @Override // lf9
    public final int run() {
        return this.b;
    }
}

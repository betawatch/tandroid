// default package

import j$.time.LocalDate;
import j$.time.ZoneOffset;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ue implements o48, mm9, yj6, kx2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ ue(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // kx2
    public final void accept(Object obj) {
        byte b = this.a;
        int i = this.b;
        cw8 cw8Var = (cw8) obj;
        switch (b) {
            case 6:
                cw8Var.e0(i);
                break;
            case 7:
                cw8Var.K(i);
                break;
            case 8:
                cw8Var.n0(i);
                break;
            default:
                cw8Var.I0(i);
                break;
        }
    }

    @Override // o48
    public final String c(int i) {
        byte b = this.a;
        int i2 = this.b;
        switch (b) {
            case 0:
                return i == i2 ? "—" : String.format("%02d", Integer.valueOf(i));
            default:
                if (i == 0) {
                    return on6.M0(2131748213, null);
                }
                LocalDate plusDays = LocalDate.now().plusDays(i);
                int year = plusDays.getYear();
                long epochMilli = plusDays.atStartOfDay().toInstant(ZoneOffset.UTC).toEpochMilli();
                if (year != i2) {
                    return on6.D0().x0().format(epochMilli);
                }
                return on6.D0().z0().format(epochMilli) + ", " + on6.D0().v0().format(epochMilli);
        }
    }

    @Override // yj6
    public final void invoke(Object obj) {
        byte b = this.a;
        int i = this.b;
        pv8 pv8Var = (pv8) obj;
        switch (b) {
            case 3:
                pv8Var.g(i);
                break;
            default:
                pv8Var.h(i);
                break;
        }
    }

    @Override // mm9
    public final int run() {
        return this.b;
    }
}

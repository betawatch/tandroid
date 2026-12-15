// default package

import j$.time.LocalDate;
import j$.time.ZoneOffset;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class te implements ny7, rf9, ue6, ew2 {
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
        lp8 lp8Var = (lp8) obj;
        switch (b) {
            case 6:
                lp8Var.e0(i);
                break;
            case 7:
                lp8Var.K(i);
                break;
            case 8:
                lp8Var.n0(i);
                break;
            default:
                lp8Var.I0(i);
                break;
        }
    }

    @Override // ny7
    public final String c(int i) {
        byte b = this.a;
        int i2 = this.b;
        switch (b) {
            case 0:
                return i == i2 ? "—" : String.format("%02d", Integer.valueOf(i));
            default:
                if (i == 0) {
                    return ki6.M0(2131748249, null);
                }
                LocalDate plusDays = LocalDate.now().plusDays(i);
                int year = plusDays.getYear();
                long epochMilli = plusDays.atStartOfDay().toInstant(ZoneOffset.UTC).toEpochMilli();
                if (year != i2) {
                    return ki6.D0().x0().format(epochMilli);
                }
                return ki6.D0().z0().format(epochMilli) + ", " + ki6.D0().v0().format(epochMilli);
        }
    }

    @Override // ue6
    public final void invoke(Object obj) {
        byte b = this.a;
        int i = this.b;
        yo8 yo8Var = (yo8) obj;
        switch (b) {
            case 3:
                yo8Var.g(i);
                break;
            default:
                yo8Var.e(i);
                break;
        }
    }

    @Override // rf9
    public final int run() {
        return this.b;
    }
}

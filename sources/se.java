// default package

import j$.time.LocalDate;
import j$.time.ZoneOffset;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class se implements kx7, je9, td6, sv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ se(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // sv2
    public final void accept(Object obj) {
        byte b = this.a;
        int i = this.b;
        fo8 fo8Var = (fo8) obj;
        switch (b) {
            case 6:
                fo8Var.e0(i);
                break;
            case 7:
                fo8Var.K(i);
                break;
            case 8:
                fo8Var.n0(i);
                break;
            default:
                fo8Var.I0(i);
                break;
        }
    }

    @Override // kx7
    public final String d(int i) {
        byte b = this.a;
        int i2 = this.b;
        switch (b) {
            case 0:
                return i == i2 ? "—" : String.format("%02d", Integer.valueOf(i));
            default:
                if (i == 0) {
                    return jh6.M0(2131748258, null);
                }
                LocalDate plusDays = LocalDate.now().plusDays(i);
                int year = plusDays.getYear();
                long epochMilli = plusDays.atStartOfDay().toInstant(ZoneOffset.UTC).toEpochMilli();
                if (year != i2) {
                    return jh6.D0().x0().format(epochMilli);
                }
                return jh6.D0().z0().format(epochMilli) + ", " + jh6.D0().v0().format(epochMilli);
        }
    }

    @Override // td6
    public final void invoke(Object obj) {
        byte b = this.a;
        int i = this.b;
        sn8 sn8Var = (sn8) obj;
        switch (b) {
            case 3:
                sn8Var.g(i);
                break;
            default:
                sn8Var.d(i);
                break;
        }
    }

    @Override // je9
    public final int run() {
        return this.b;
    }
}

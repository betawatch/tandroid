// default package

import j$.time.LocalDate;
import j$.time.ZoneOffset;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fe implements av7, wb9, yb6, kv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ fe(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // kv2
    public final void accept(Object obj) {
        byte b = this.a;
        int i = this.b;
        tl8 tl8Var = (tl8) obj;
        switch (b) {
            case 6:
                tl8Var.e0(i);
                break;
            case 7:
                tl8Var.K(i);
                break;
            case 8:
                tl8Var.n0(i);
                break;
            default:
                tl8Var.I0(i);
                break;
        }
    }

    @Override // av7
    public final String c(int i) {
        byte b = this.a;
        int i2 = this.b;
        switch (b) {
            case 0:
                return i == i2 ? "—" : String.format("%02d", Integer.valueOf(i));
            default:
                if (i == 0) {
                    return of6.M0(2131748274, null);
                }
                LocalDate plusDays = LocalDate.now().plusDays(i);
                int year = plusDays.getYear();
                long epochMilli = plusDays.atStartOfDay().toInstant(ZoneOffset.UTC).toEpochMilli();
                if (year != i2) {
                    return of6.D0().x0().format(epochMilli);
                }
                return of6.D0().z0().format(epochMilli) + ", " + of6.D0().v0().format(epochMilli);
        }
    }

    @Override // yb6
    public final void invoke(Object obj) {
        byte b = this.a;
        int i = this.b;
        gl8 gl8Var = (gl8) obj;
        switch (b) {
            case 3:
                gl8Var.g(i);
                break;
            default:
                gl8Var.f(i);
                break;
        }
    }

    @Override // wb9
    public final int run() {
        return this.b;
    }
}

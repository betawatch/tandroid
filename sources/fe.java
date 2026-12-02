// default package

import j$.time.LocalDate;
import j$.time.ZoneOffset;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fe implements bv7, xb9, zb6, kv2 {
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
                    return pf6.M0(2131748274, null);
                }
                LocalDate plusDays = LocalDate.now().plusDays(i);
                int year = plusDays.getYear();
                long epochMilli = plusDays.atStartOfDay().toInstant(ZoneOffset.UTC).toEpochMilli();
                if (year != i2) {
                    return pf6.D0().x0().format(epochMilli);
                }
                return pf6.D0().z0().format(epochMilli) + ", " + pf6.D0().v0().format(epochMilli);
        }
    }

    @Override // zb6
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

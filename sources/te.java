// default package

import j$.time.LocalDate;
import j$.time.ZoneOffset;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class te implements xx7, se9, ud6, uv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ te(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // uv2
    public final void accept(Object obj) {
        byte b = this.a;
        int i = this.b;
        po8 po8Var = (po8) obj;
        switch (b) {
            case 6:
                po8Var.e0(i);
                break;
            case 7:
                po8Var.K(i);
                break;
            case 8:
                po8Var.n0(i);
                break;
            default:
                po8Var.I0(i);
                break;
        }
    }

    @Override // xx7
    public final String d(int i) {
        byte b = this.a;
        int i2 = this.b;
        switch (b) {
            case 0:
                return i == i2 ? "—" : String.format("%02d", Integer.valueOf(i));
            default:
                if (i == 0) {
                    return kh6.M0(2131748266, null);
                }
                LocalDate plusDays = LocalDate.now().plusDays(i);
                int year = plusDays.getYear();
                long epochMilli = plusDays.atStartOfDay().toInstant(ZoneOffset.UTC).toEpochMilli();
                if (year != i2) {
                    return kh6.D0().x0().format(epochMilli);
                }
                return kh6.D0().z0().format(epochMilli) + ", " + kh6.D0().v0().format(epochMilli);
        }
    }

    @Override // ud6
    public final void invoke(Object obj) {
        byte b = this.a;
        int i = this.b;
        co8 co8Var = (co8) obj;
        switch (b) {
            case 3:
                co8Var.g(i);
                break;
            default:
                co8Var.d(i);
                break;
        }
    }

    @Override // se9
    public final int run() {
        return this.b;
    }
}

// default package

import j$.time.LocalDate;
import j$.time.ZoneOffset;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ge implements lw7, ed9, kc6, kv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ ge(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // kv2
    public final void accept(Object obj) {
        byte b = this.a;
        int i = this.b;
        bn8 bn8Var = (bn8) obj;
        switch (b) {
            case 6:
                bn8Var.e0(i);
                break;
            case 7:
                bn8Var.K(i);
                break;
            case 8:
                bn8Var.n0(i);
                break;
            default:
                bn8Var.I0(i);
                break;
        }
    }

    @Override // lw7
    public final String c(int i) {
        byte b = this.a;
        int i2 = this.b;
        switch (b) {
            case 0:
                return i == i2 ? "—" : String.format("%02d", Integer.valueOf(i));
            default:
                if (i == 0) {
                    return ag6.M0(2131748274, null);
                }
                LocalDate plusDays = LocalDate.now().plusDays(i);
                int year = plusDays.getYear();
                long epochMilli = plusDays.atStartOfDay().toInstant(ZoneOffset.UTC).toEpochMilli();
                if (year != i2) {
                    return ag6.D0().x0().format(epochMilli);
                }
                return ag6.D0().z0().format(epochMilli) + ", " + ag6.D0().v0().format(epochMilli);
        }
    }

    @Override // kc6
    public final void invoke(Object obj) {
        byte b = this.a;
        int i = this.b;
        om8 om8Var = (om8) obj;
        switch (b) {
            case 3:
                om8Var.g(i);
                break;
            default:
                om8Var.e(i);
                break;
        }
    }

    @Override // ed9
    public final int run() {
        return this.b;
    }
}

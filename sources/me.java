// default package

import j$.time.LocalDate;
import j$.time.ZoneOffset;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class me implements sw7, nd9, pc6, ov2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ me(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // ov2
    public final void accept(Object obj) {
        byte b = this.a;
        int i = this.b;
        in8 in8Var = (in8) obj;
        switch (b) {
            case 6:
                in8Var.e0(i);
                break;
            case 7:
                in8Var.K(i);
                break;
            case 8:
                in8Var.n0(i);
                break;
            default:
                in8Var.I0(i);
                break;
        }
    }

    @Override // sw7
    public final String d(int i) {
        byte b = this.a;
        int i2 = this.b;
        switch (b) {
            case 0:
                return i == i2 ? "—" : String.format("%02d", Integer.valueOf(i));
            default:
                if (i == 0) {
                    return fg6.M0(2131748275, null);
                }
                LocalDate plusDays = LocalDate.now().plusDays(i);
                int year = plusDays.getYear();
                long epochMilli = plusDays.atStartOfDay().toInstant(ZoneOffset.UTC).toEpochMilli();
                if (year != i2) {
                    return fg6.D0().x0().format(epochMilli);
                }
                return fg6.D0().z0().format(epochMilli) + ", " + fg6.D0().v0().format(epochMilli);
        }
    }

    @Override // pc6
    public final void invoke(Object obj) {
        byte b = this.a;
        int i = this.b;
        vm8 vm8Var = (vm8) obj;
        switch (b) {
            case 3:
                vm8Var.g(i);
                break;
            default:
                vm8Var.d(i);
                break;
        }
    }

    @Override // nd9
    public final int run() {
        return this.b;
    }
}

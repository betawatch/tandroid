// default package

import java.util.Calendar;
import java.util.Locale;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e implements f26, lu7, ed {
    public final /* synthetic */ byte a;

    public /* synthetic */ e(byte b) {
        this.a = b;
    }

    @Override // lu7
    public final String c(int i) {
        switch (this.a) {
            case 16:
                return String.valueOf(i);
            case 17:
                switch (i) {
                    case 0:
                        return ue6.M0(2131748832, null);
                    case 1:
                        return ue6.M0(2131750786, null);
                    case 2:
                        return ue6.M0(2131748426, null);
                    case 3:
                        return ue6.M0(2131754158, null);
                    case 4:
                        return ue6.M0(2131748405, null);
                    case 5:
                        return ue6.M0(2131748810, null);
                    case 6:
                        return ue6.M0(2131748812, null);
                    case 7:
                        return ue6.M0(2131753880, null);
                    case 8:
                        return ue6.M0(2131745280, null);
                    case 9:
                        return ue6.M0(2131747544, null);
                    case 10:
                        return ue6.M0(2131747549, null);
                    default:
                        return ue6.M0(2131751562, null);
                }
            case 18:
                if (i == 0) {
                    return ue6.M0(2131748274, null);
                }
                Calendar calendar = Calendar.getInstance();
                int i2 = calendar.get(1);
                calendar.add(6, i);
                long timeInMillis = calendar.getTimeInMillis();
                if (calendar.get(1) != i2) {
                    return ue6.D0().x0().format(timeInMillis);
                }
                return ue6.D0().z0().format(timeInMillis) + ", " + ue6.D0().v0().format(timeInMillis);
            case 19:
            default:
                return ue6.G(i + 1, "Minutes", new Object[0]);
            case 20:
                return String.format("%02d", Integer.valueOf(i));
            case 21:
                return String.format("%02d", Integer.valueOf(i));
            case 22:
                Calendar calendar2 = Calendar.getInstance();
                calendar2.set(5, 1);
                calendar2.set(2, i);
                return calendar2.getDisplayName(2, 1, Locale.getDefault());
            case 23:
                return String.format("%02d", Integer.valueOf(i));
            case 24:
                return String.format("%02d", Integer.valueOf(i));
            case 25:
                if (i == 0) {
                    return ue6.M0(2131748274, null);
                }
                Calendar calendar3 = Calendar.getInstance();
                int i3 = calendar3.get(1);
                calendar3.add(6, i);
                long timeInMillis2 = calendar3.getTimeInMillis();
                return calendar3.get(1) == i3 ? ue6.D0().v0().format(timeInMillis2) : ue6.D0().x0().format(timeInMillis2);
            case 26:
                return String.format("%02d", Integer.valueOf(i));
            case 27:
                return String.format("%02d", Integer.valueOf(i));
            case 28:
                return ue6.G(i + 1, "Times", new Object[0]);
        }
    }

    @Override // f26
    public final void l(Exception exc) {
        switch (this.a) {
            case 0:
                zd4.g(exc, true);
                break;
            default:
                zd4.g(exc, true);
                break;
        }
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        hdVar.dismiss();
    }
}

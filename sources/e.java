// default package

import java.util.Calendar;
import java.util.Locale;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e implements r56, ly7, vd {
    public final /* synthetic */ byte a;

    public /* synthetic */ e(byte b) {
        this.a = b;
    }

    @Override // ly7
    public final String c(int i) {
        switch (this.a) {
            case 16:
                return String.valueOf(i);
            case 17:
                switch (i) {
                    case 0:
                        return ii6.M0(2131748807, null);
                    case 1:
                        return ii6.M0(2131750788, null);
                    case 2:
                        return ii6.M0(2131748401, null);
                    case 3:
                        return ii6.M0(2131754158, null);
                    case 4:
                        return ii6.M0(2131748380, null);
                    case 5:
                        return ii6.M0(2131748785, null);
                    case 6:
                        return ii6.M0(2131748787, null);
                    case 7:
                        return ii6.M0(2131753881, null);
                    case 8:
                        return ii6.M0(2131745199, null);
                    case 9:
                        return ii6.M0(2131747472, null);
                    case 10:
                        return ii6.M0(2131747477, null);
                    default:
                        return ii6.M0(2131751564, null);
                }
            case 18:
                if (i == 0) {
                    return ii6.M0(2131748249, null);
                }
                Calendar calendar = Calendar.getInstance();
                int i2 = calendar.get(1);
                calendar.add(6, i);
                long timeInMillis = calendar.getTimeInMillis();
                if (calendar.get(1) != i2) {
                    return ii6.D0().x0().format(timeInMillis);
                }
                return ii6.D0().z0().format(timeInMillis) + ", " + ii6.D0().v0().format(timeInMillis);
            case 19:
            default:
                return ii6.G(i + 1, "Minutes", new Object[0]);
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
                    return ii6.M0(2131748249, null);
                }
                Calendar calendar3 = Calendar.getInstance();
                int i3 = calendar3.get(1);
                calendar3.add(6, i);
                long timeInMillis2 = calendar3.getTimeInMillis();
                return calendar3.get(1) == i3 ? ii6.D0().v0().format(timeInMillis2) : ii6.D0().x0().format(timeInMillis2);
            case 26:
                return String.format("%02d", Integer.valueOf(i));
            case 27:
                return String.format("%02d", Integer.valueOf(i));
            case 28:
                return ii6.G(i + 1, "Times", new Object[0]);
        }
    }

    @Override // r56
    public final void k(Exception exc) {
        switch (this.a) {
            case 0:
                cg4.g(exc, true);
                break;
            default:
                cg4.g(exc, true);
                break;
        }
    }

    @Override // vd
    public final void o(de deVar, int i) {
        deVar.dismiss();
    }
}

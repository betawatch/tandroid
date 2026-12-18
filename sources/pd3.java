// default package

import java.util.Calendar;
import java.util.Locale;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pd3 implements ya6, o48, wd {
    public static final pd3 b = new pd3(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ pd3(byte b2) {
        this.a = b2;
    }

    @Override // o48
    public final String c(int i) {
        switch (this.a) {
            case 17:
                return String.valueOf(i);
            case 18:
                switch (i) {
                    case 0:
                        return on6.M0(2131748771, null);
                    case 1:
                        return on6.M0(2131750788, null);
                    case 2:
                        return on6.M0(2131748365, null);
                    case 3:
                        return on6.M0(2131754158, null);
                    case 4:
                        return on6.M0(2131748344, null);
                    case 5:
                        return on6.M0(2131748749, null);
                    case 6:
                        return on6.M0(2131748751, null);
                    case 7:
                        return on6.M0(2131753881, null);
                    case 8:
                        return on6.M0(2131745163, null);
                    case 9:
                        return on6.M0(2131747436, null);
                    case 10:
                        return on6.M0(2131747441, null);
                    default:
                        return on6.M0(2131751564, null);
                }
            case 19:
                if (i == 0) {
                    return on6.M0(2131748213, null);
                }
                Calendar calendar = Calendar.getInstance();
                int i2 = calendar.get(1);
                calendar.add(6, i);
                long timeInMillis = calendar.getTimeInMillis();
                if (calendar.get(1) != i2) {
                    return on6.D0().x0().format(timeInMillis);
                }
                return on6.D0().z0().format(timeInMillis) + ", " + on6.D0().v0().format(timeInMillis);
            case 20:
            default:
                return on6.G(i + 1, "Times", new Object[0]);
            case 21:
                return String.format("%02d", Integer.valueOf(i));
            case 22:
                return String.format("%02d", Integer.valueOf(i));
            case 23:
                Calendar calendar2 = Calendar.getInstance();
                calendar2.set(5, 1);
                calendar2.set(2, i);
                return calendar2.getDisplayName(2, 1, Locale.getDefault());
            case 24:
                return String.format("%02d", Integer.valueOf(i));
            case 25:
                return String.format("%02d", Integer.valueOf(i));
            case 26:
                if (i == 0) {
                    return on6.M0(2131748213, null);
                }
                Calendar calendar3 = Calendar.getInstance();
                int i3 = calendar3.get(1);
                calendar3.add(6, i);
                long timeInMillis2 = calendar3.getTimeInMillis();
                return calendar3.get(1) == i3 ? on6.D0().v0().format(timeInMillis2) : on6.D0().x0().format(timeInMillis2);
            case 27:
                return String.format("%02d", Integer.valueOf(i));
            case 28:
                return String.format("%02d", Integer.valueOf(i));
        }
    }

    @Override // ya6
    public final void j(Exception exc) {
        switch (this.a) {
            case 1:
                pj4.g(exc, true);
                break;
            default:
                pj4.g(exc, true);
                break;
        }
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        eeVar.dismiss();
    }
}

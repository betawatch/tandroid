// default package

import java.util.Calendar;
import java.util.Locale;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class e implements s46, kx7, ud {
    public final /* synthetic */ byte a;

    public /* synthetic */ e(byte b) {
        this.a = b;
    }

    @Override // kx7
    public final String d(int i) {
        switch (this.a) {
            case 16:
                return String.valueOf(i);
            case 17:
                switch (i) {
                    case 0:
                        return jh6.M0(2131748816, null);
                    case 1:
                        return jh6.M0(2131750788, null);
                    case 2:
                        return jh6.M0(2131748410, null);
                    case 3:
                        return jh6.M0(2131754158, null);
                    case 4:
                        return jh6.M0(2131748389, null);
                    case 5:
                        return jh6.M0(2131748794, null);
                    case 6:
                        return jh6.M0(2131748796, null);
                    case 7:
                        return jh6.M0(2131753881, null);
                    case 8:
                        return jh6.M0(2131745215, null);
                    case 9:
                        return jh6.M0(2131747488, null);
                    case 10:
                        return jh6.M0(2131747493, null);
                    default:
                        return jh6.M0(2131751564, null);
                }
            case 18:
                if (i == 0) {
                    return jh6.M0(2131748258, null);
                }
                Calendar calendar = Calendar.getInstance();
                int i2 = calendar.get(1);
                calendar.add(6, i);
                long timeInMillis = calendar.getTimeInMillis();
                if (calendar.get(1) != i2) {
                    return jh6.D0().x0().format(timeInMillis);
                }
                return jh6.D0().z0().format(timeInMillis) + ", " + jh6.D0().v0().format(timeInMillis);
            case 19:
            default:
                return jh6.G(i + 1, "Minutes", new Object[0]);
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
                    return jh6.M0(2131748258, null);
                }
                Calendar calendar3 = Calendar.getInstance();
                int i3 = calendar3.get(1);
                calendar3.add(6, i);
                long timeInMillis2 = calendar3.getTimeInMillis();
                return calendar3.get(1) == i3 ? jh6.D0().v0().format(timeInMillis2) : jh6.D0().x0().format(timeInMillis2);
            case 26:
                return String.format("%02d", Integer.valueOf(i));
            case 27:
                return String.format("%02d", Integer.valueOf(i));
            case 28:
                return jh6.G(i + 1, "Times", new Object[0]);
        }
    }

    @Override // ud
    public final void p(ce ceVar, int i) {
        ceVar.dismiss();
    }

    @Override // s46
    public final void r(Exception exc) {
        switch (this.a) {
            case 0:
                lf4.g(exc, true);
                break;
            default:
                lf4.g(exc, true);
                break;
        }
    }
}

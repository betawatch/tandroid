// default package

import java.util.Calendar;
import java.util.Locale;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ke3 implements wb6, k58, ve {
    public static final ke3 b = new ke3(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ ke3(byte b2) {
        this.a = b2;
    }

    @Override // k58
    public final String c(int i) {
        switch (this.a) {
            case 17:
                return String.valueOf(i);
            case 18:
                switch (i) {
                    case 0:
                        return oo6.M0(2131748728, null);
                    case 1:
                        return oo6.M0(2131750752, null);
                    case 2:
                        return oo6.M0(2131748322, null);
                    case 3:
                        return oo6.M0(2131754126, null);
                    case 4:
                        return oo6.M0(2131748301, null);
                    case 5:
                        return oo6.M0(2131748706, null);
                    case 6:
                        return oo6.M0(2131748708, null);
                    case 7:
                        return oo6.M0(2131753849, null);
                    case 8:
                        return oo6.M0(2131745121, null);
                    case 9:
                        return oo6.M0(2131747395, null);
                    case 10:
                        return oo6.M0(2131747400, null);
                    default:
                        return oo6.M0(2131751528, null);
                }
            case 19:
                if (i == 0) {
                    return oo6.M0(2131748170, null);
                }
                Calendar calendar = Calendar.getInstance();
                int i2 = calendar.get(1);
                calendar.add(6, i);
                long timeInMillis = calendar.getTimeInMillis();
                if (calendar.get(1) != i2) {
                    return oo6.D0().x0().format(timeInMillis);
                }
                return oo6.D0().z0().format(timeInMillis) + ", " + oo6.D0().v0().format(timeInMillis);
            case 20:
            default:
                return oo6.G(i + 1, "Times", new Object[0]);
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
                    return oo6.M0(2131748170, null);
                }
                Calendar calendar3 = Calendar.getInstance();
                int i3 = calendar3.get(1);
                calendar3.add(6, i);
                long timeInMillis2 = calendar3.getTimeInMillis();
                return calendar3.get(1) == i3 ? oo6.D0().v0().format(timeInMillis2) : oo6.D0().x0().format(timeInMillis2);
            case 27:
                return String.format("%02d", Integer.valueOf(i));
            case 28:
                return String.format("%02d", Integer.valueOf(i));
        }
    }

    @Override // wb6
    public final void n(Exception exc) {
        switch (this.a) {
            case 1:
                lk4.g(exc, true);
                break;
            default:
                lk4.g(exc, true);
                break;
        }
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        dfVar.dismiss();
    }
}

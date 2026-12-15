// default package

import java.util.Calendar;
import java.util.Locale;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e implements o56, hy7, vd {
    public final /* synthetic */ byte a;

    public /* synthetic */ e(byte b) {
        this.a = b;
    }

    @Override // hy7
    public final String c(int i) {
        switch (this.a) {
            case 16:
                return String.valueOf(i);
            case 17:
                switch (i) {
                    case 0:
                        return fi6.M0(2131748807, null);
                    case 1:
                        return fi6.M0(2131750788, null);
                    case 2:
                        return fi6.M0(2131748401, null);
                    case 3:
                        return fi6.M0(2131754158, null);
                    case 4:
                        return fi6.M0(2131748380, null);
                    case 5:
                        return fi6.M0(2131748785, null);
                    case 6:
                        return fi6.M0(2131748787, null);
                    case 7:
                        return fi6.M0(2131753881, null);
                    case 8:
                        return fi6.M0(2131745199, null);
                    case 9:
                        return fi6.M0(2131747472, null);
                    case 10:
                        return fi6.M0(2131747477, null);
                    default:
                        return fi6.M0(2131751564, null);
                }
            case 18:
                if (i == 0) {
                    return fi6.M0(2131748249, null);
                }
                Calendar calendar = Calendar.getInstance();
                int i2 = calendar.get(1);
                calendar.add(6, i);
                long timeInMillis = calendar.getTimeInMillis();
                if (calendar.get(1) != i2) {
                    return fi6.D0().x0().format(timeInMillis);
                }
                return fi6.D0().z0().format(timeInMillis) + ", " + fi6.D0().v0().format(timeInMillis);
            case 19:
            default:
                return fi6.G(i + 1, "Minutes", new Object[0]);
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
                    return fi6.M0(2131748249, null);
                }
                Calendar calendar3 = Calendar.getInstance();
                int i3 = calendar3.get(1);
                calendar3.add(6, i);
                long timeInMillis2 = calendar3.getTimeInMillis();
                return calendar3.get(1) == i3 ? fi6.D0().v0().format(timeInMillis2) : fi6.D0().x0().format(timeInMillis2);
            case 26:
                return String.format("%02d", Integer.valueOf(i));
            case 27:
                return String.format("%02d", Integer.valueOf(i));
            case 28:
                return fi6.G(i + 1, "Times", new Object[0]);
        }
    }

    @Override // o56
    public final void k(Exception exc) {
        switch (this.a) {
            case 0:
                zf4.g(exc, true);
                break;
            default:
                zf4.g(exc, true);
                break;
        }
    }

    @Override // vd
    public final void o(de deVar, int i) {
        deVar.dismiss();
    }
}

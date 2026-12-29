// default package

import android.content.DialogInterface;
import android.content.SharedPreferences;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.c0;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class dy3 implements DialogInterface.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ dy3(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                iy3 iy3Var = (iy3) ((ey3) obj).c;
                if (i == 0) {
                    iy3Var.e.remove(i2 - iy3Var.n);
                    iy3Var.m0();
                    hy3 hy3Var = iy3Var.f;
                    if (hy3Var != null) {
                        hy3Var.a();
                        break;
                    }
                }
                break;
            case 1:
                ((NotificationsSettingsActivity) obj).K0(i2, i);
                break;
            default:
                ThemeActivity themeActivity = (ThemeActivity) obj;
                themeActivity.getClass();
                SharedPreferences.Editor edit = mk7.g1().edit();
                edit.putInt("sortContactsBy", i);
                edit.commit();
                c0 c0Var = themeActivity.a;
                if (c0Var != null) {
                    c0Var.g(i2);
                    break;
                }
                break;
        }
    }
}

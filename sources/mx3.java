// default package

import android.content.DialogInterface;
import android.content.SharedPreferences;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.f0;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mx3 implements DialogInterface.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ mx3(Object obj, int i, byte b) {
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
                rx3 rx3Var = (rx3) ((vj2) obj).c;
                if (i == 0) {
                    rx3Var.e.remove(i2 - rx3Var.n);
                    rx3Var.f0();
                    qx3 qx3Var = rx3Var.f;
                    if (qx3Var != null) {
                        qx3Var.a();
                        break;
                    }
                }
                break;
            case 1:
                ((NotificationsSettingsActivity) obj).D0(i2, i);
                break;
            default:
                ThemeActivity themeActivity = (ThemeActivity) obj;
                themeActivity.getClass();
                SharedPreferences.Editor edit = ij7.e1().edit();
                edit.putInt("sortContactsBy", i);
                edit.commit();
                f0 f0Var = themeActivity.a;
                if (f0Var != null) {
                    f0Var.g(i2);
                    break;
                }
                break;
        }
    }
}

// default package

import android.content.Context;
import android.content.pm.PackageManager;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class cve {
    public static boolean a(d46 d46Var) {
        Context context = a.b;
        int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(d46Var.a(context));
        return componentEnabledSetting == 1 || (componentEnabledSetting == 0 && d46Var == d46.h);
    }

    public static void b(d46 d46Var) {
        Context context = a.b;
        PackageManager packageManager = context.getPackageManager();
        d46[] values = d46.values();
        int length = values.length;
        for (int i = 0; i < length; i++) {
            d46 d46Var2 = values[i];
            packageManager.setComponentEnabledSetting(d46Var2.a(context), d46Var2 == d46Var ? 1 : 2, 1);
        }
    }
}

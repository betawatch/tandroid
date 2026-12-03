// default package

import android.content.Context;
import android.content.pm.PackageManager;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public abstract class rye {
    public static boolean a(c66 c66Var) {
        Context context = a.b;
        int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(c66Var.a(context));
        return componentEnabledSetting == 1 || (componentEnabledSetting == 0 && c66Var == c66.h);
    }

    public static void b(c66 c66Var) {
        Context context = a.b;
        PackageManager packageManager = context.getPackageManager();
        c66[] values = c66.values();
        int length = values.length;
        for (int i = 0; i < length; i++) {
            c66 c66Var2 = values[i];
            packageManager.setComponentEnabledSetting(c66Var2.a(context), c66Var2 == c66Var ? 1 : 2, 1);
        }
    }
}

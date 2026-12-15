// default package

import android.content.Context;
import android.content.pm.PackageManager;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public abstract class g3f {
    public static boolean a(w86 w86Var) {
        Context context = a.b;
        int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(w86Var.a(context));
        return componentEnabledSetting == 1 || (componentEnabledSetting == 0 && w86Var == w86.h);
    }

    public static void b(w86 w86Var) {
        Context context = a.b;
        PackageManager packageManager = context.getPackageManager();
        w86[] values = w86.values();
        int length = values.length;
        for (int i = 0; i < length; i++) {
            w86 w86Var2 = values[i];
            packageManager.setComponentEnabledSetting(w86Var2.a(context), w86Var2 == w86Var ? 1 : 2, 1);
        }
    }
}

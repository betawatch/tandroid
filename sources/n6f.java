// default package

import android.content.Context;
import android.content.pm.PackageManager;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public abstract class n6f {
    public static boolean a(k96 k96Var) {
        Context context = a.b;
        int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(k96Var.a(context));
        return componentEnabledSetting == 1 || (componentEnabledSetting == 0 && k96Var == k96.h);
    }

    public static void b(k96 k96Var) {
        Context context = a.b;
        PackageManager packageManager = context.getPackageManager();
        k96[] values = k96.values();
        int length = values.length;
        for (int i = 0; i < length; i++) {
            k96 k96Var2 = values[i];
            packageManager.setComponentEnabledSetting(k96Var2.a(context), k96Var2 == k96Var ? 1 : 2, 1);
        }
    }
}

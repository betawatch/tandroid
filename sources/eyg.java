// default package

import android.content.Context;
import android.content.pm.PackageManager;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class eyg {
    public static boolean a(bf6 bf6Var) {
        Context context = a.b;
        int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(bf6Var.a(context));
        return componentEnabledSetting == 1 || (componentEnabledSetting == 0 && bf6Var == bf6.h);
    }

    public static void b(bf6 bf6Var) {
        Context context = a.b;
        PackageManager packageManager = context.getPackageManager();
        bf6[] values = bf6.values();
        int length = values.length;
        for (int i = 0; i < length; i++) {
            bf6 bf6Var2 = values[i];
            packageManager.setComponentEnabledSetting(bf6Var2.a(context), bf6Var2 == bf6Var ? 1 : 2, 1);
        }
    }
}

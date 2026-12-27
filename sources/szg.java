// default package

import android.content.Context;
import android.content.pm.PackageManager;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class szg {
    public static boolean a(df6 df6Var) {
        Context context = a.b;
        int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(df6Var.a(context));
        return componentEnabledSetting == 1 || (componentEnabledSetting == 0 && df6Var == df6.h);
    }

    public static void b(df6 df6Var) {
        Context context = a.b;
        PackageManager packageManager = context.getPackageManager();
        df6[] values = df6.values();
        int length = values.length;
        for (int i = 0; i < length; i++) {
            df6 df6Var2 = values[i];
            packageManager.setComponentEnabledSetting(df6Var2.a(context), df6Var2 == df6Var ? 1 : 2, 1);
        }
    }
}

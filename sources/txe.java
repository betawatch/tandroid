// default package

import android.content.Context;
import android.content.pm.PackageManager;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public abstract class txe {
    public static boolean a(j56 j56Var) {
        Context context = a.b;
        int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(j56Var.a(context));
        return componentEnabledSetting == 1 || (componentEnabledSetting == 0 && j56Var == j56.h);
    }

    public static void b(j56 j56Var) {
        Context context = a.b;
        PackageManager packageManager = context.getPackageManager();
        j56[] values = j56.values();
        int length = values.length;
        for (int i = 0; i < length; i++) {
            j56 j56Var2 = values[i];
            packageManager.setComponentEnabledSetting(j56Var2.a(context), j56Var2 == j56Var ? 1 : 2, 1);
        }
    }
}

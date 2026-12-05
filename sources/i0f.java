// default package

import android.content.Context;
import android.content.pm.PackageManager;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public abstract class i0f {
    public static boolean a(n66 n66Var) {
        Context context = a.b;
        int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(n66Var.a(context));
        return componentEnabledSetting == 1 || (componentEnabledSetting == 0 && n66Var == n66.h);
    }

    public static void b(n66 n66Var) {
        Context context = a.b;
        PackageManager packageManager = context.getPackageManager();
        n66[] values = n66.values();
        int length = values.length;
        for (int i = 0; i < length; i++) {
            n66 n66Var2 = values[i];
            packageManager.setComponentEnabledSetting(n66Var2.a(context), n66Var2 == n66Var ? 1 : 2, 1);
        }
    }
}

// default package

import android.content.Context;
import android.content.pm.PackageManager;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public abstract class uxe {
    public static boolean a(i56 i56Var) {
        Context context = a.b;
        int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(i56Var.a(context));
        return componentEnabledSetting == 1 || (componentEnabledSetting == 0 && i56Var == i56.h);
    }

    public static void b(i56 i56Var) {
        Context context = a.b;
        PackageManager packageManager = context.getPackageManager();
        i56[] values = i56.values();
        int length = values.length;
        for (int i = 0; i < length; i++) {
            i56 i56Var2 = values[i];
            packageManager.setComponentEnabledSetting(i56Var2.a(context), i56Var2 == i56Var ? 1 : 2, 1);
        }
    }
}

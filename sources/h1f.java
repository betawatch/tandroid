// default package

import android.content.Context;
import android.content.pm.PackageManager;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public abstract class h1f {
    public static boolean a(z76 z76Var) {
        Context context = a.b;
        int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(z76Var.a(context));
        return componentEnabledSetting == 1 || (componentEnabledSetting == 0 && z76Var == z76.h);
    }

    public static void b(z76 z76Var) {
        Context context = a.b;
        PackageManager packageManager = context.getPackageManager();
        z76[] values = z76.values();
        int length = values.length;
        for (int i = 0; i < length; i++) {
            z76 z76Var2 = values[i];
            packageManager.setComponentEnabledSetting(z76Var2.a(context), z76Var2 == z76Var ? 1 : 2, 1);
        }
    }
}

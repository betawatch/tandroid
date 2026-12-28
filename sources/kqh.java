// default package

import android.content.Context;
import android.content.pm.PackageManager;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class kqh {
    public static boolean a(b96 b96Var) {
        Context context = a.b;
        int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(b96Var.a(context));
        return componentEnabledSetting == 1 || (componentEnabledSetting == 0 && b96Var == b96.h);
    }

    public static void b(b96 b96Var) {
        Context context = a.b;
        PackageManager packageManager = context.getPackageManager();
        b96[] values = b96.values();
        int length = values.length;
        for (int i = 0; i < length; i++) {
            b96 b96Var2 = values[i];
            packageManager.setComponentEnabledSetting(b96Var2.a(context), b96Var2 == b96Var ? 1 : 2, 1);
        }
    }
}

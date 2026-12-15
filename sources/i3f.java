// default package

import android.content.Context;
import android.content.pm.PackageManager;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public abstract class i3f {
    public static boolean a(y86 y86Var) {
        Context context = a.b;
        int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(y86Var.a(context));
        return componentEnabledSetting == 1 || (componentEnabledSetting == 0 && y86Var == y86.h);
    }

    public static void b(y86 y86Var) {
        Context context = a.b;
        PackageManager packageManager = context.getPackageManager();
        y86[] values = y86.values();
        int length = values.length;
        for (int i = 0; i < length; i++) {
            y86 y86Var2 = values[i];
            packageManager.setComponentEnabledSetting(y86Var2.a(context), y86Var2 == y86Var ? 1 : 2, 1);
        }
    }
}

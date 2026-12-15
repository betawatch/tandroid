// default package

import android.content.Context;
import android.content.pm.PackageManager;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public abstract class u2f {
    public static boolean a(t86 t86Var) {
        Context context = a.b;
        int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(t86Var.a(context));
        return componentEnabledSetting == 1 || (componentEnabledSetting == 0 && t86Var == t86.h);
    }

    public static void b(t86 t86Var) {
        Context context = a.b;
        PackageManager packageManager = context.getPackageManager();
        t86[] values = t86.values();
        int length = values.length;
        for (int i = 0; i < length; i++) {
            t86 t86Var2 = values[i];
            packageManager.setComponentEnabledSetting(t86Var2.a(context), t86Var2 == t86Var ? 1 : 2, 1);
        }
    }
}

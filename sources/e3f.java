// default package

import android.content.Context;
import android.content.pm.PackageManager;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public abstract class e3f {
    public static boolean a(v86 v86Var) {
        Context context = a.b;
        int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(v86Var.a(context));
        return componentEnabledSetting == 1 || (componentEnabledSetting == 0 && v86Var == v86.h);
    }

    public static void b(v86 v86Var) {
        Context context = a.b;
        PackageManager packageManager = context.getPackageManager();
        v86[] values = v86.values();
        int length = values.length;
        for (int i = 0; i < length; i++) {
            v86 v86Var2 = values[i];
            packageManager.setComponentEnabledSetting(v86Var2.a(context), v86Var2 == v86Var ? 1 : 2, 1);
        }
    }
}

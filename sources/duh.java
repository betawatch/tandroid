// default package

import android.content.Context;
import android.content.pm.PackageManager;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class duh {
    public static boolean a(f96 f96Var) {
        Context context = a.b;
        int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(f96Var.a(context));
        return componentEnabledSetting == 1 || (componentEnabledSetting == 0 && f96Var == f96.h);
    }

    public static void b(f96 f96Var) {
        Context context = a.b;
        PackageManager packageManager = context.getPackageManager();
        f96[] values = f96.values();
        int length = values.length;
        for (int i = 0; i < length; i++) {
            f96 f96Var2 = values[i];
            packageManager.setComponentEnabledSetting(f96Var2.a(context), f96Var2 == f96Var ? 1 : 2, 1);
        }
    }
}

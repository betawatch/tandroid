// default package

import android.content.Context;
import android.content.pm.PackageManager;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class f2i {
    public static boolean a(u56 u56Var) {
        Context context = a.b;
        int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(u56Var.a(context));
        return componentEnabledSetting == 1 || (componentEnabledSetting == 0 && u56Var == u56.h);
    }

    public static void b(u56 u56Var) {
        Context context = a.b;
        PackageManager packageManager = context.getPackageManager();
        u56[] values = u56.values();
        int length = values.length;
        for (int i = 0; i < length; i++) {
            u56 u56Var2 = values[i];
            packageManager.setComponentEnabledSetting(u56Var2.a(context), u56Var2 == u56Var ? 1 : 2, 1);
        }
    }
}

// default package

import android.content.Context;
import android.content.pm.PackageManager;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class lgf {
    public static boolean a(lf6 lf6Var) {
        Context context = a.b;
        int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(lf6Var.a(context));
        return componentEnabledSetting == 1 || (componentEnabledSetting == 0 && lf6Var == lf6.h);
    }

    public static void b(lf6 lf6Var) {
        Context context = a.b;
        PackageManager packageManager = context.getPackageManager();
        lf6[] values = lf6.values();
        int length = values.length;
        for (int i = 0; i < length; i++) {
            lf6 lf6Var2 = values[i];
            packageManager.setComponentEnabledSetting(lf6Var2.a(context), lf6Var2 == lf6Var ? 1 : 2, 1);
        }
    }
}

// default package

import android.content.Context;
import android.content.pm.PackageManager;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public abstract class sye {
    public static boolean a(d66 d66Var) {
        Context context = a.b;
        int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(d66Var.a(context));
        return componentEnabledSetting == 1 || (componentEnabledSetting == 0 && d66Var == d66.h);
    }

    public static void b(d66 d66Var) {
        Context context = a.b;
        PackageManager packageManager = context.getPackageManager();
        d66[] values = d66.values();
        int length = values.length;
        for (int i = 0; i < length; i++) {
            d66 d66Var2 = values[i];
            packageManager.setComponentEnabledSetting(d66Var2.a(context), d66Var2 == d66Var ? 1 : 2, 1);
        }
    }
}

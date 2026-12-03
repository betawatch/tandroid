// default package

import android.content.Context;
import android.content.pm.PackageManager;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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

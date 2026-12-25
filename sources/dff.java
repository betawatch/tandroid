// default package

import android.content.Context;
import android.content.pm.PackageManager;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class dff {
    public static boolean a(if6 if6Var) {
        Context context = a.b;
        int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(if6Var.a(context));
        return componentEnabledSetting == 1 || (componentEnabledSetting == 0 && if6Var == if6.h);
    }

    public static void b(if6 if6Var) {
        Context context = a.b;
        PackageManager packageManager = context.getPackageManager();
        if6[] values = if6.values();
        int length = values.length;
        for (int i = 0; i < length; i++) {
            if6 if6Var2 = values[i];
            packageManager.setComponentEnabledSetting(if6Var2.a(context), if6Var2 == if6Var ? 1 : 2, 1);
        }
    }
}

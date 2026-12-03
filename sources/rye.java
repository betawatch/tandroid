// default package

import android.content.Context;
import android.content.pm.PackageManager;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public abstract class rye {
    public static boolean a(e66 e66Var) {
        Context context = a.b;
        int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(e66Var.a(context));
        return componentEnabledSetting == 1 || (componentEnabledSetting == 0 && e66Var == e66.h);
    }

    public static void b(e66 e66Var) {
        Context context = a.b;
        PackageManager packageManager = context.getPackageManager();
        e66[] values = e66.values();
        int length = values.length;
        for (int i = 0; i < length; i++) {
            e66 e66Var2 = values[i];
            packageManager.setComponentEnabledSetting(e66Var2.a(context), e66Var2 == e66Var ? 1 : 2, 1);
        }
    }
}

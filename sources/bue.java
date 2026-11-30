// default package

import android.content.Context;
import android.content.pm.PackageManager;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class bue {
    public static boolean a(i36 i36Var) {
        Context context = a.b;
        int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(i36Var.a(context));
        return componentEnabledSetting == 1 || (componentEnabledSetting == 0 && i36Var == i36.h);
    }

    public static void b(i36 i36Var) {
        Context context = a.b;
        PackageManager packageManager = context.getPackageManager();
        i36[] values = i36.values();
        int length = values.length;
        for (int i = 0; i < length; i++) {
            i36 i36Var2 = values[i];
            packageManager.setComponentEnabledSetting(i36Var2.a(context), i36Var2 == i36Var ? 1 : 2, 1);
        }
    }
}

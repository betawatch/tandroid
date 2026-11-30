// default package

import android.content.Context;
import android.content.pm.PackageManager;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class kwe {
    public static boolean a(l46 l46Var) {
        Context context = a.b;
        int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(l46Var.a(context));
        return componentEnabledSetting == 1 || (componentEnabledSetting == 0 && l46Var == l46.h);
    }

    public static void b(l46 l46Var) {
        Context context = a.b;
        PackageManager packageManager = context.getPackageManager();
        l46[] values = l46.values();
        int length = values.length;
        for (int i = 0; i < length; i++) {
            l46 l46Var2 = values[i];
            packageManager.setComponentEnabledSetting(l46Var2.a(context), l46Var2 == l46Var ? 1 : 2, 1);
        }
    }
}

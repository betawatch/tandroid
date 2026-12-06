// default package

import android.content.Context;
import android.content.pm.PackageManager;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class m0f {
    public static boolean a(s66 s66Var) {
        Context context = a.b;
        int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(s66Var.a(context));
        return componentEnabledSetting == 1 || (componentEnabledSetting == 0 && s66Var == s66.h);
    }

    public static void b(s66 s66Var) {
        Context context = a.b;
        PackageManager packageManager = context.getPackageManager();
        s66[] values = s66.values();
        int length = values.length;
        for (int i = 0; i < length; i++) {
            s66 s66Var2 = values[i];
            packageManager.setComponentEnabledSetting(s66Var2.a(context), s66Var2 == s66Var ? 1 : 2, 1);
        }
    }
}

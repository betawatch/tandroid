// default package

import android.content.Context;
import android.content.pm.PackageManager;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class e2i {
    public static boolean a(p36 p36Var) {
        Context context = a.b;
        int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(p36Var.a(context));
        return componentEnabledSetting == 1 || (componentEnabledSetting == 0 && p36Var == p36.h);
    }

    public static void b(p36 p36Var) {
        Context context = a.b;
        PackageManager packageManager = context.getPackageManager();
        p36[] values = p36.values();
        int length = values.length;
        for (int i = 0; i < length; i++) {
            p36 p36Var2 = values[i];
            packageManager.setComponentEnabledSetting(p36Var2.a(context), p36Var2 == p36Var ? 1 : 2, 1);
        }
    }
}

// default package

import java.util.Locale;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fj0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xp6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ fj0(xp6 xp6Var, String str, byte b) {
        this.a = b;
        this.b = xp6Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Locale locale;
        byte b = 1;
        switch (this.a) {
            case 0:
                xp6 xp6Var = this.b;
                String str = this.c;
                xp6Var.getClass();
                an.h3(new fj0(xp6Var, str, b));
                break;
            default:
                xp6 xp6Var2 = this.b;
                String str2 = this.c;
                Locale locale2 = null;
                xp6Var2.r = null;
                int i = xp6Var2.s + 1;
                xp6Var2.s = i;
                Locale locale3 = oo6.D0().y;
                if (xp6Var2.d) {
                    if (locale3.getLanguage().contains("en")) {
                        locale = locale3;
                        Utilities.e.b(new ek7((Object) xp6Var2, (Object) locale3, (Object) str2, (Object) locale, i, (byte) 5));
                        break;
                    } else {
                        locale2 = Locale.US;
                    }
                }
                locale = locale2;
                Utilities.e.b(new ek7((Object) xp6Var2, (Object) locale3, (Object) str2, (Object) locale, i, (byte) 5));
        }
    }
}

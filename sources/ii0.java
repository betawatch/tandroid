// default package

import java.util.Locale;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ii0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xo6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ ii0(xo6 xo6Var, String str, byte b) {
        this.a = b;
        this.b = xo6Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Locale locale;
        byte b = 1;
        switch (this.a) {
            case 0:
                xo6 xo6Var = this.b;
                String str = this.c;
                xo6Var.getClass();
                cm.f3(new ii0(xo6Var, str, b));
                break;
            default:
                xo6 xo6Var2 = this.b;
                String str2 = this.c;
                Locale locale2 = null;
                xo6Var2.r = null;
                int i = xo6Var2.s + 1;
                xo6Var2.s = i;
                Locale locale3 = on6.D0().y;
                if (xo6Var2.d) {
                    if (locale3.getLanguage().contains("en")) {
                        locale = locale3;
                        Utilities.e.b(new tj7((Object) xo6Var2, (Object) locale3, (Object) str2, (Object) locale, i, (byte) 5));
                        break;
                    } else {
                        locale2 = Locale.US;
                    }
                }
                locale = locale2;
                Utilities.e.b(new tj7((Object) xo6Var2, (Object) locale3, (Object) str2, (Object) locale, i, (byte) 5));
        }
    }
}

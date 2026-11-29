// default package

import java.util.Locale;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nh0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ve6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ nh0(ve6 ve6Var, String str, byte b) {
        this.a = b;
        this.b = ve6Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Locale locale;
        byte b = 1;
        switch (this.a) {
            case 0:
                ve6 ve6Var = this.b;
                String str = this.c;
                ve6Var.getClass();
                hm.c3(new nh0(ve6Var, str, b));
                break;
            default:
                ve6 ve6Var2 = this.b;
                String str2 = this.c;
                Locale locale2 = null;
                ve6Var2.r = null;
                int i = ve6Var2.s + 1;
                ve6Var2.s = i;
                Locale locale3 = nd6.D0().y;
                if (ve6Var2.d) {
                    if (locale3.getLanguage().contains("en")) {
                        locale = locale3;
                        Utilities.e.c(new o97((Object) ve6Var2, (Object) locale3, (Object) str2, (Object) locale, i, (byte) 5));
                        break;
                    } else {
                        locale2 = Locale.US;
                    }
                }
                locale = locale2;
                Utilities.e.c(new o97((Object) ve6Var2, (Object) locale3, (Object) str2, (Object) locale, i, (byte) 5));
        }
    }
}

// default package

import java.util.Locale;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kh0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wg6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ kh0(wg6 wg6Var, String str, byte b) {
        this.a = b;
        this.b = wg6Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Locale locale;
        byte b = 1;
        switch (this.a) {
            case 0:
                wg6 wg6Var = this.b;
                String str = this.c;
                wg6Var.getClass();
                ol.d3(new kh0(wg6Var, str, b));
                break;
            default:
                wg6 wg6Var2 = this.b;
                String str2 = this.c;
                Locale locale2 = null;
                wg6Var2.r = null;
                int i = wg6Var2.s + 1;
                wg6Var2.s = i;
                Locale locale3 = of6.D0().y;
                if (wg6Var2.d) {
                    if (locale3.getLanguage().contains("en")) {
                        locale = locale3;
                        Utilities.e.c(new nb7((Object) wg6Var2, (Object) locale3, (Object) str2, (Object) locale, i, (byte) 5));
                        break;
                    } else {
                        locale2 = Locale.US;
                    }
                }
                locale = locale2;
                Utilities.e.c(new nb7((Object) wg6Var2, (Object) locale3, (Object) str2, (Object) locale, i, (byte) 5));
        }
    }
}

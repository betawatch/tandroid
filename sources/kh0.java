// default package

import java.util.Locale;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kh0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xg6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ kh0(xg6 xg6Var, String str, byte b) {
        this.a = b;
        this.b = xg6Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Locale locale;
        byte b = 1;
        switch (this.a) {
            case 0:
                xg6 xg6Var = this.b;
                String str = this.c;
                xg6Var.getClass();
                ol.d3(new kh0(xg6Var, str, b));
                break;
            default:
                xg6 xg6Var2 = this.b;
                String str2 = this.c;
                Locale locale2 = null;
                xg6Var2.r = null;
                int i = xg6Var2.s + 1;
                xg6Var2.s = i;
                Locale locale3 = pf6.D0().y;
                if (xg6Var2.d) {
                    if (locale3.getLanguage().contains("en")) {
                        locale = locale3;
                        Utilities.e.c(new ob7((Object) xg6Var2, (Object) locale3, (Object) str2, (Object) locale, i, (byte) 5));
                        break;
                    } else {
                        locale2 = Locale.US;
                    }
                }
                locale = locale2;
                Utilities.e.c(new ob7((Object) xg6Var2, (Object) locale3, (Object) str2, (Object) locale, i, (byte) 5));
        }
    }
}

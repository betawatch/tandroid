// default package

import java.util.Locale;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lh0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yg6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ lh0(yg6 yg6Var, String str, byte b) {
        this.a = b;
        this.b = yg6Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Locale locale;
        byte b = 1;
        switch (this.a) {
            case 0:
                yg6 yg6Var = this.b;
                String str = this.c;
                yg6Var.getClass();
                pl.e3(new lh0(yg6Var, str, b));
                break;
            default:
                yg6 yg6Var2 = this.b;
                String str2 = this.c;
                Locale locale2 = null;
                yg6Var2.r = null;
                int i = yg6Var2.s + 1;
                yg6Var2.s = i;
                Locale locale3 = qf6.D0().y;
                if (yg6Var2.d) {
                    if (locale3.getLanguage().contains("en")) {
                        locale = locale3;
                        Utilities.e.b(new ob7((Object) yg6Var2, (Object) locale3, (Object) str2, (Object) locale, i, (byte) 5));
                        break;
                    } else {
                        locale2 = Locale.US;
                    }
                }
                locale = locale2;
                Utilities.e.b(new ob7((Object) yg6Var2, (Object) locale3, (Object) str2, (Object) locale, i, (byte) 5));
        }
    }
}

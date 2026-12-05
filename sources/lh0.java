// default package

import java.util.Locale;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lh0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ih6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ lh0(ih6 ih6Var, String str, byte b) {
        this.a = b;
        this.b = ih6Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Locale locale;
        byte b = 1;
        switch (this.a) {
            case 0:
                ih6 ih6Var = this.b;
                String str = this.c;
                ih6Var.getClass();
                pl.e3(new lh0(ih6Var, str, b));
                break;
            default:
                ih6 ih6Var2 = this.b;
                String str2 = this.c;
                Locale locale2 = null;
                ih6Var2.r = null;
                int i = ih6Var2.s + 1;
                ih6Var2.s = i;
                Locale locale3 = ag6.D0().y;
                if (ih6Var2.d) {
                    if (locale3.getLanguage().contains("en")) {
                        locale = locale3;
                        Utilities.e.b(new zb7((Object) ih6Var2, (Object) locale3, (Object) str2, (Object) locale, i, (byte) 5));
                        break;
                    } else {
                        locale2 = Locale.US;
                    }
                }
                locale = locale2;
                Utilities.e.b(new zb7((Object) ih6Var2, (Object) locale3, (Object) str2, (Object) locale, i, (byte) 5));
        }
    }
}

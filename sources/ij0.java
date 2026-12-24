// default package

import java.util.Locale;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ij0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gq6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ ij0(gq6 gq6Var, String str, byte b) {
        this.a = b;
        this.b = gq6Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Locale locale;
        byte b = 1;
        switch (this.a) {
            case 0:
                gq6 gq6Var = this.b;
                String str = this.c;
                gq6Var.getClass();
                cn.g3(new ij0(gq6Var, str, b));
                break;
            default:
                gq6 gq6Var2 = this.b;
                String str2 = this.c;
                Locale locale2 = null;
                gq6Var2.r = null;
                int i = gq6Var2.s + 1;
                gq6Var2.s = i;
                Locale locale3 = xo6.D0().y;
                if (gq6Var2.d) {
                    if (locale3.getLanguage().contains("en")) {
                        locale = locale3;
                        Utilities.e.b(new fl7((Object) gq6Var2, (Object) locale3, (Object) str2, (Object) locale, i, (byte) 5));
                        break;
                    } else {
                        locale2 = Locale.US;
                    }
                }
                locale = locale2;
                Utilities.e.b(new fl7((Object) gq6Var2, (Object) locale3, (Object) str2, (Object) locale, i, (byte) 5));
        }
    }
}

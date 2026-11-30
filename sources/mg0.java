// default package

import java.util.Locale;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mg0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ff6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ mg0(ff6 ff6Var, String str, byte b) {
        this.a = b;
        this.b = ff6Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Locale locale;
        byte b = 1;
        switch (this.a) {
            case 0:
                ff6 ff6Var = this.b;
                String str = this.c;
                ff6Var.getClass();
                hl.d3(new mg0(ff6Var, str, b));
                break;
            default:
                ff6 ff6Var2 = this.b;
                String str2 = this.c;
                Locale locale2 = null;
                ff6Var2.r = null;
                int i = ff6Var2.s + 1;
                ff6Var2.s = i;
                Locale locale3 = xd6.D0().y;
                if (ff6Var2.d) {
                    if (locale3.getLanguage().contains("en")) {
                        locale = locale3;
                        Utilities.e.c(new u97((Object) ff6Var2, (Object) locale3, (Object) str2, (Object) locale, i, (byte) 5));
                        break;
                    } else {
                        locale2 = Locale.US;
                    }
                }
                locale = locale2;
                Utilities.e.c(new u97((Object) ff6Var2, (Object) locale3, (Object) str2, (Object) locale, i, (byte) 5));
        }
    }
}

// default package

import java.util.Locale;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ph0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nh6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ ph0(nh6 nh6Var, String str, byte b) {
        this.a = b;
        this.b = nh6Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Locale locale;
        byte b = 1;
        switch (this.a) {
            case 0:
                nh6 nh6Var = this.b;
                String str = this.c;
                nh6Var.getClass();
                ul.e3(new ph0(nh6Var, str, b));
                break;
            default:
                nh6 nh6Var2 = this.b;
                String str2 = this.c;
                Locale locale2 = null;
                nh6Var2.r = null;
                int i = nh6Var2.s + 1;
                nh6Var2.s = i;
                Locale locale3 = fg6.D0().y;
                if (nh6Var2.d) {
                    if (locale3.getLanguage().contains("en")) {
                        locale = locale3;
                        Utilities.e.b(new hc7((Object) nh6Var2, (Object) locale3, (Object) str2, (Object) locale, i, (byte) 5));
                        break;
                    } else {
                        locale2 = Locale.US;
                    }
                }
                locale = locale2;
                Utilities.e.b(new hc7((Object) nh6Var2, (Object) locale3, (Object) str2, (Object) locale, i, (byte) 5));
        }
    }
}

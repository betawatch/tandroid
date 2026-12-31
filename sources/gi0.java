// default package

import java.util.Locale;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class gi0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u42 b;
    public final /* synthetic */ String c;

    public /* synthetic */ gi0(u42 u42Var, String str, byte b) {
        this.a = b;
        this.b = u42Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Locale locale;
        byte b = 1;
        switch (this.a) {
            case 0:
                u42 u42Var = this.b;
                String str = this.c;
                u42Var.getClass();
                pm.h3(new gi0(u42Var, str, b));
                break;
            default:
                u42 u42Var2 = this.b;
                String str2 = this.c;
                Locale locale2 = null;
                u42Var2.r = null;
                int i = u42Var2.s + 1;
                u42Var2.s = i;
                Locale locale3 = rf6.D0().y;
                if (u42Var2.d) {
                    if (locale3.getLanguage().contains("en")) {
                        locale = locale3;
                        Utilities.e.b(new ua7((Object) u42Var2, (Object) locale3, (Object) str2, (Object) locale, i, (byte) 5));
                        break;
                    } else {
                        locale2 = Locale.US;
                    }
                }
                locale = locale2;
                Utilities.e.b(new ua7((Object) u42Var2, (Object) locale3, (Object) str2, (Object) locale, i, (byte) 5));
        }
    }
}

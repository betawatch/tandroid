// default package

import java.util.Locale;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class mi0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nk6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ mi0(nk6 nk6Var, String str, byte b) {
        this.a = b;
        this.b = nk6Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Locale locale;
        byte b = 1;
        switch (this.a) {
            case 0:
                nk6 nk6Var = this.b;
                String str = this.c;
                nk6Var.getClass();
                nm.h3(new mi0(nk6Var, str, b));
                break;
            default:
                nk6 nk6Var2 = this.b;
                String str2 = this.c;
                Locale locale2 = null;
                nk6Var2.r = null;
                int i = nk6Var2.s + 1;
                nk6Var2.s = i;
                Locale locale3 = fj6.D0().y;
                if (nk6Var2.d) {
                    if (locale3.getLanguage().contains("en")) {
                        locale = locale3;
                        Utilities.e.b(new xe7((Object) nk6Var2, (Object) locale3, (Object) str2, (Object) locale, i, (byte) 5));
                        break;
                    } else {
                        locale2 = Locale.US;
                    }
                }
                locale = locale2;
                Utilities.e.b(new xe7((Object) nk6Var2, (Object) locale3, (Object) str2, (Object) locale, i, (byte) 5));
        }
    }
}

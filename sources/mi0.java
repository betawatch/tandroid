// default package

import java.util.Locale;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mi0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sj6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ mi0(sj6 sj6Var, String str, byte b) {
        this.a = b;
        this.b = sj6Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Locale locale;
        byte b = 1;
        switch (this.a) {
            case 0:
                sj6 sj6Var = this.b;
                String str = this.c;
                sj6Var.getClass();
                nm.h3(new mi0(sj6Var, str, b));
                break;
            default:
                sj6 sj6Var2 = this.b;
                String str2 = this.c;
                Locale locale2 = null;
                sj6Var2.r = null;
                int i = sj6Var2.s + 1;
                sj6Var2.s = i;
                Locale locale3 = ki6.D0().y;
                if (sj6Var2.d) {
                    if (locale3.getLanguage().contains("en")) {
                        locale = locale3;
                        Utilities.e.b(new qd7((Object) sj6Var2, (Object) locale3, (Object) str2, (Object) locale, i, (byte) 5));
                        break;
                    } else {
                        locale2 = Locale.US;
                    }
                }
                locale = locale2;
                Utilities.e.b(new qd7((Object) sj6Var2, (Object) locale3, (Object) str2, (Object) locale, i, (byte) 5));
        }
    }
}

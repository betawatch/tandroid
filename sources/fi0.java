// default package

import java.util.Locale;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class fi0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h42 b;
    public final /* synthetic */ String c;

    public /* synthetic */ fi0(h42 h42Var, String str, byte b) {
        this.a = b;
        this.b = h42Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Locale locale;
        byte b = 1;
        switch (this.a) {
            case 0:
                h42 h42Var = this.b;
                String str = this.c;
                h42Var.getClass();
                pm.h3(new fi0(h42Var, str, b));
                break;
            default:
                h42 h42Var2 = this.b;
                String str2 = this.c;
                Locale locale2 = null;
                h42Var2.r = null;
                int i = h42Var2.s + 1;
                h42Var2.s = i;
                Locale locale3 = md6.D0().y;
                if (h42Var2.d) {
                    if (locale3.getLanguage().contains("en")) {
                        locale = locale3;
                        Utilities.e.b(new h87((Object) h42Var2, (Object) locale3, (Object) str2, (Object) locale, i, (byte) 5));
                        break;
                    } else {
                        locale2 = Locale.US;
                    }
                }
                locale = locale2;
                Utilities.e.b(new h87((Object) h42Var2, (Object) locale3, (Object) str2, (Object) locale, i, (byte) 5));
        }
    }
}

// default package

import java.util.Locale;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ij0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dq6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ ij0(dq6 dq6Var, String str, byte b) {
        this.a = b;
        this.b = dq6Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Locale locale;
        byte b = 1;
        switch (this.a) {
            case 0:
                dq6 dq6Var = this.b;
                String str = this.c;
                dq6Var.getClass();
                cn.g3(new ij0(dq6Var, str, b));
                break;
            default:
                dq6 dq6Var2 = this.b;
                String str2 = this.c;
                Locale locale2 = null;
                dq6Var2.r = null;
                int i = dq6Var2.s + 1;
                dq6Var2.s = i;
                Locale locale3 = uo6.D0().y;
                if (dq6Var2.d) {
                    if (locale3.getLanguage().contains("en")) {
                        locale = locale3;
                        Utilities.e.b(new pk7((Object) dq6Var2, (Object) locale3, (Object) str2, (Object) locale, i, (byte) 5));
                        break;
                    } else {
                        locale2 = Locale.US;
                    }
                }
                locale = locale2;
                Utilities.e.b(new pk7((Object) dq6Var2, (Object) locale3, (Object) str2, (Object) locale, i, (byte) 5));
        }
    }
}

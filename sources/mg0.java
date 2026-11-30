// default package

import java.util.Locale;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mg0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ae6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ mg0(ae6 ae6Var, String str, byte b) {
        this.a = b;
        this.b = ae6Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Locale locale;
        byte b = 1;
        switch (this.a) {
            case 0:
                ae6 ae6Var = this.b;
                String str = this.c;
                ae6Var.getClass();
                gl.d3(new mg0(ae6Var, str, b));
                break;
            default:
                ae6 ae6Var2 = this.b;
                String str2 = this.c;
                Locale locale2 = null;
                ae6Var2.r = null;
                int i = ae6Var2.s + 1;
                ae6Var2.s = i;
                Locale locale3 = sc6.D0().y;
                if (ae6Var2.d) {
                    if (locale3.getLanguage().contains("en")) {
                        locale = locale3;
                        Utilities.e.c(new s87((Object) ae6Var2, (Object) locale3, (Object) str2, (Object) locale, i, (byte) 5));
                        break;
                    } else {
                        locale2 = Locale.US;
                    }
                }
                locale = locale2;
                Utilities.e.c(new s87((Object) ae6Var2, (Object) locale3, (Object) str2, (Object) locale, i, (byte) 5));
        }
    }
}

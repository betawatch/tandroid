// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b62 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c62 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ int d;

    public /* synthetic */ b62(c62 c62Var, String str, int i, byte b) {
        this.a = b;
        this.b = c62Var;
        this.c = str;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                c62 c62Var = this.b;
                String str = this.c;
                int i = this.d;
                c62Var.getClass();
                an.h3(new b62(c62Var, str, i, (byte) 1));
                break;
            default:
                c62 c62Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                c62Var2.getClass();
                int i3 = mfe.w0;
                Utilities.g.b(new b21(c62Var2, str2, new ArrayList(b03.r(i3).c0.values()), new ArrayList(b03.r(i3).i0), i3, i2));
                break;
        }
    }
}

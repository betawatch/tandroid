// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class je2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ke2 b;
    public final /* synthetic */ String c;

    public /* synthetic */ je2(ke2 ke2Var, String str, byte b) {
        this.a = b;
        this.b = ke2Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ke2 ke2Var = this.b;
                String str = this.c;
                ke2Var.getClass();
                an.h3(new je2(ke2Var, str, (byte) 1));
                break;
            default:
                ke2 ke2Var2 = this.b;
                String str2 = this.c;
                ke2Var2.f = null;
                Utilities.g.b(new dr1(ke2Var2, str2, new ArrayList(ke2Var2.h.w), (byte) 15));
                break;
        }
    }
}

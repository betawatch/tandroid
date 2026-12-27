// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ie2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ je2 b;
    public final /* synthetic */ String c;

    public /* synthetic */ ie2(je2 je2Var, String str, byte b) {
        this.a = b;
        this.b = je2Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                je2 je2Var = this.b;
                String str = this.c;
                je2Var.getClass();
                an.h3(new ie2(je2Var, str, (byte) 1));
                break;
            default:
                je2 je2Var2 = this.b;
                String str2 = this.c;
                je2Var2.f = null;
                Utilities.g.b(new cr1(je2Var2, str2, new ArrayList(je2Var2.h.w), (byte) 15));
                break;
        }
    }
}

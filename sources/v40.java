// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v40 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x40 b;
    public final /* synthetic */ String c;

    public /* synthetic */ v40(x40 x40Var, String str, byte b) {
        this.a = b;
        this.b = x40Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                x40 x40Var = this.b;
                String str = this.c;
                x40Var.f = null;
                an.h3(new v40(x40Var, str, (byte) 1));
                break;
            default:
                x40 x40Var2 = this.b;
                String str2 = this.c;
                x40Var2.getClass();
                Utilities.g.b(new w40(x40Var2, str2, new ArrayList(x40Var2.n.p2)));
                break;
        }
    }
}

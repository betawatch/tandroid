// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nb2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ob2 b;
    public final /* synthetic */ String c;

    public /* synthetic */ nb2(ob2 ob2Var, String str, byte b) {
        this.a = b;
        this.b = ob2Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ob2 ob2Var = this.b;
                String str = this.c;
                ob2Var.getClass();
                gl.d3(new nb2(ob2Var, str, (byte) 1));
                break;
            default:
                ob2 ob2Var2 = this.b;
                String str2 = this.c;
                ob2Var2.f = null;
                Utilities.g.c(new co1(ob2Var2, str2, new ArrayList(ob2Var2.h.w), (byte) 17));
                break;
        }
    }
}

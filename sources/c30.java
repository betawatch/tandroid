// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class c30 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e30 b;
    public final /* synthetic */ String c;

    public /* synthetic */ c30(e30 e30Var, String str, byte b) {
        this.a = b;
        this.b = e30Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                e30 e30Var = this.b;
                String str = this.c;
                e30Var.f = null;
                ol.d3(new c30(e30Var, str, (byte) 1));
                break;
            default:
                e30 e30Var2 = this.b;
                String str2 = this.c;
                e30Var2.getClass();
                Utilities.g.c(new d30(e30Var2, str2, new ArrayList(e30Var2.n.m2)));
                break;
        }
    }
}

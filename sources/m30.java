// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class m30 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o30 b;
    public final /* synthetic */ String c;

    public /* synthetic */ m30(o30 o30Var, String str, byte b) {
        this.a = b;
        this.b = o30Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                o30 o30Var = this.b;
                String str = this.c;
                o30Var.f = null;
                am.f3(new m30(o30Var, str, (byte) 1));
                break;
            default:
                o30 o30Var2 = this.b;
                String str2 = this.c;
                o30Var2.getClass();
                Utilities.g.b(new n30(o30Var2, str2, new ArrayList(o30Var2.n.m2)));
                break;
        }
    }
}

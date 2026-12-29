// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class gg4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pg4 b;
    public final /* synthetic */ String c;

    public /* synthetic */ gg4(pg4 pg4Var, String str, byte b) {
        this.a = b;
        this.b = pg4Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 7;
        switch (this.a) {
            case 0:
                pg4 pg4Var = this.b;
                ag4 ag4Var = (ag4) pg4Var.w.remove(this.c);
                if (ag4Var != null && ((ArrayList) ag4Var.b1.d).remove(ag4Var)) {
                    Utilities.d.b(new qf4(ag4Var, b));
                    break;
                }
                break;
            default:
                pg4 pg4Var2 = this.b;
                ag4 ag4Var2 = (ag4) pg4Var2.w.remove(this.c);
                if (ag4Var2 != null && ((ArrayList) ag4Var2.b1.d).remove(ag4Var2)) {
                    Utilities.d.b(new qf4(ag4Var2, b));
                    break;
                }
                break;
        }
    }
}

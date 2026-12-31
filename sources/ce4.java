// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class ce4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ le4 b;
    public final /* synthetic */ String c;

    public /* synthetic */ ce4(le4 le4Var, String str, byte b) {
        this.a = b;
        this.b = le4Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 7;
        switch (this.a) {
            case 0:
                le4 le4Var = this.b;
                wd4 wd4Var = (wd4) le4Var.w.remove(this.c);
                if (wd4Var != null && ((ArrayList) wd4Var.b1.d).remove(wd4Var)) {
                    Utilities.d.b(new md4(wd4Var, b));
                    break;
                }
                break;
            default:
                le4 le4Var2 = this.b;
                wd4 wd4Var2 = (wd4) le4Var2.w.remove(this.c);
                if (wd4Var2 != null && ((ArrayList) wd4Var2.b1.d).remove(wd4Var2)) {
                    Utilities.d.b(new md4(wd4Var2, b));
                    break;
                }
                break;
        }
    }
}

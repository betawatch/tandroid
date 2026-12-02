// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p20 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r20 b;
    public final /* synthetic */ String c;

    public /* synthetic */ p20(r20 r20Var, String str, byte b) {
        this.a = b;
        this.b = r20Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                r20 r20Var = this.b;
                String str = this.c;
                r20Var.f = null;
                gl.d3(new p20(r20Var, str, (byte) 1));
                break;
            default:
                r20 r20Var2 = this.b;
                String str2 = this.c;
                r20Var2.getClass();
                Utilities.g.c(new q20(r20Var2, str2, new ArrayList(r20Var2.n.m2)));
                break;
        }
    }
}

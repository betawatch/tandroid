// default package

import java.util.Collections;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final /* synthetic */ class ii0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ni0 b;

    public /* synthetic */ ii0(ni0 ni0Var, byte b) {
        this.a = b;
        this.b = ni0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ni0 ni0Var = this.b;
        switch (b) {
            case 0:
                ni0Var.getClass();
                try {
                    ni0Var.o(Collections.singletonList(ni0.k), new ji0(ni0Var, (byte) 0));
                    break;
                } catch (Exception e) {
                    zd4.g(e, true);
                    return;
                }
            default:
                ni0Var.q();
                break;
        }
    }
}

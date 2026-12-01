// default package

import java.util.Collections;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
                    ae4.g(e, true);
                    return;
                }
            default:
                ni0Var.q();
                break;
        }
    }
}

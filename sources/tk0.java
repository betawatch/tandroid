// default package

import java.util.Collections;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class tk0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yk0 b;

    public /* synthetic */ tk0(yk0 yk0Var, byte b) {
        this.a = b;
        this.b = yk0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yk0 yk0Var = this.b;
        switch (b) {
            case 0:
                yk0Var.getClass();
                try {
                    yk0Var.o(Collections.singletonList(yk0.k), new uk0(yk0Var, (byte) 0));
                    break;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            default:
                yk0Var.q();
                break;
        }
    }
}

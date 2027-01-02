// default package

import java.util.Collections;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class qj0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vj0 b;

    public /* synthetic */ qj0(vj0 vj0Var, byte b) {
        this.a = b;
        this.b = vj0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vj0 vj0Var = this.b;
        switch (b) {
            case 0:
                vj0Var.getClass();
                try {
                    vj0Var.o(Collections.singletonList(vj0.k), new rj0(vj0Var, (byte) 0));
                    break;
                } catch (Exception e) {
                    xc4.g(e, true);
                    return;
                }
            default:
                vj0Var.q();
                break;
        }
    }
}

// default package

import org.telegram.ui.FiltersSetupActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hl3 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ jl3 b;
    public final /* synthetic */ gg7 c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ hl3(jl3 jl3Var, gg7 gg7Var, boolean z) {
        this.b = jl3Var;
        this.c = gg7Var;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        gg7 gg7Var = this.c;
        jl3 jl3Var = this.b;
        switch (b) {
            case 0:
                jl3Var.b.presentFragment(z ? new FiltersSetupActivity() : new hi4(gg7Var, null));
                break;
            default:
                jl3Var.b.getMessagesController().X4(gg7Var, !z);
                break;
        }
    }

    public /* synthetic */ hl3(jl3 jl3Var, boolean z, gg7 gg7Var) {
        this.b = jl3Var;
        this.d = z;
        this.c = gg7Var;
    }
}

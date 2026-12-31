// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class pi3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jl3 b;
    public final /* synthetic */ mkb c;
    public final /* synthetic */ LaunchActivity d;

    public /* synthetic */ pi3(jl3 jl3Var, mkb mkbVar, LaunchActivity launchActivity, byte b) {
        this.a = b;
        this.b = jl3Var;
        this.c = mkbVar;
        this.d = launchActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        LaunchActivity launchActivity = this.d;
        mkb mkbVar = this.c;
        jl3 jl3Var = this.b;
        switch (b) {
            case 0:
                jl3Var.l4(mkbVar, launchActivity);
                break;
            default:
                jl3Var.j4(mkbVar, launchActivity);
                break;
        }
    }
}

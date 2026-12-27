// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class it3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nt3 b;
    public final /* synthetic */ String c;

    public /* synthetic */ it3(nt3 nt3Var, String str, byte b) {
        this.a = b;
        this.b = nt3Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        nt3 nt3Var = this.b;
        switch (b) {
            case 0:
                nt3Var.D(str);
                break;
            default:
                nt3Var.O = str;
                hs3 hs3Var = new hs3(a8e.B0(a8e.G0(str, null, null)), 0L, null, false);
                hs3Var.e = str;
                hs3Var.f = R.drawable.outline_ai_translate2;
                nt3Var.b(hs3Var);
                break;
        }
    }
}

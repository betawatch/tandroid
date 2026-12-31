// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class so3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xo3 b;
    public final /* synthetic */ String c;

    public /* synthetic */ so3(xo3 xo3Var, String str, byte b) {
        this.a = b;
        this.b = xo3Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        xo3 xo3Var = this.b;
        switch (b) {
            case 0:
                xo3Var.E(str);
                break;
            default:
                xo3Var.O = str;
                rn3 rn3Var = new rn3(paf.A0(paf.H0(str, null, null)), 0L, null, false);
                rn3Var.e = str;
                rn3Var.f = R.drawable.outline_ai_translate2;
                xo3Var.c(rn3Var);
                break;
        }
    }
}

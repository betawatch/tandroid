// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class nt3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ st3 b;
    public final /* synthetic */ String c;

    public /* synthetic */ nt3(st3 st3Var, String str, byte b) {
        this.a = b;
        this.b = st3Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        st3 st3Var = this.b;
        switch (b) {
            case 0:
                st3Var.D(str);
                break;
            default:
                st3Var.O = str;
                ls3 ls3Var = new ls3(onc.B0(onc.G0(str, null, null)), 0L, null, false);
                ls3Var.e = str;
                ls3Var.f = R.drawable.outline_ai_translate2;
                st3Var.b(ls3Var);
                break;
        }
    }
}

// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class dq0 extends b3h {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dq0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // b3h
    public final void a(int i, CharSequence charSequence) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                xc4.b("BotBiometry onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                fq0 fq0Var = (fq0) obj;
                de2 de2Var = fq0Var.j;
                if (de2Var != null) {
                    fq0Var.j = null;
                    de2Var.a(Boolean.FALSE, null);
                    break;
                }
                break;
            default:
                xc4.b("PasscodeView onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                ((q28) obj).o(true);
                break;
        }
    }

    @Override // b3h
    public final void b() {
        switch (this.a) {
            case 0:
                xc4.b("BotBiometry onAuthenticationFailed");
                break;
            default:
                xc4.b("PasscodeView onAuthenticationFailed");
                ((q28) this.b).o(true);
                break;
        }
    }

    @Override // b3h
    public final void c(wk0 wk0Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                xc4.b("BotBiometry onAuthenticationSucceeded");
                fq0 fq0Var = (fq0) obj;
                de2 de2Var = fq0Var.j;
                if (de2Var != null) {
                    fq0Var.j = null;
                    de2Var.a(Boolean.TRUE, wk0Var);
                    break;
                }
                break;
            default:
                xc4.b("PasscodeView onAuthenticationSucceeded");
                ((q28) obj).n(true);
                break;
        }
    }
}

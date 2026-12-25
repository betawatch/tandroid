// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class qr0 extends gge {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qr0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // gge
    public final void a(int i, CharSequence charSequence) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                rk4.b("BotBiometry onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                sr0 sr0Var = (sr0) obj;
                cj2 cj2Var = sr0Var.j;
                if (cj2Var != null) {
                    sr0Var.j = null;
                    cj2Var.a(Boolean.FALSE, null);
                    break;
                }
                break;
            default:
                rk4.b("PasscodeView onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                ((af8) obj).o(true);
                break;
        }
    }

    @Override // gge
    public final void b() {
        switch (this.a) {
            case 0:
                rk4.b("BotBiometry onAuthenticationFailed");
                break;
            default:
                rk4.b("PasscodeView onAuthenticationFailed");
                ((af8) this.b).o(true);
                break;
        }
    }

    @Override // gge
    public final void c(bm0 bm0Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                rk4.b("BotBiometry onAuthenticationSucceeded");
                sr0 sr0Var = (sr0) obj;
                cj2 cj2Var = sr0Var.j;
                if (cj2Var != null) {
                    sr0Var.j = null;
                    cj2Var.a(Boolean.TRUE, bm0Var);
                    break;
                }
                break;
            default:
                rk4.b("PasscodeView onAuthenticationSucceeded");
                ((af8) obj).n(true);
                break;
        }
    }
}

// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class pp0 extends vzd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ pp0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // vzd
    public final void a(int i, CharSequence charSequence) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ue4.b("BotBiometry onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                rp0 rp0Var = (rp0) obj;
                gg2 gg2Var = rp0Var.j;
                if (gg2Var != null) {
                    rp0Var.j = null;
                    gg2Var.a(Boolean.FALSE, null);
                    break;
                }
                break;
            default:
                ue4.b("PasscodeView onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                ((d48) obj).o(true);
                break;
        }
    }

    @Override // vzd
    public final void b() {
        switch (this.a) {
            case 0:
                ue4.b("BotBiometry onAuthenticationFailed");
                break;
            default:
                ue4.b("PasscodeView onAuthenticationFailed");
                ((d48) this.b).o(true);
                break;
        }
    }

    @Override // vzd
    public final void c(ek0 ek0Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ue4.b("BotBiometry onAuthenticationSucceeded");
                rp0 rp0Var = (rp0) obj;
                gg2 gg2Var = rp0Var.j;
                if (gg2Var != null) {
                    rp0Var.j = null;
                    gg2Var.a(Boolean.TRUE, ek0Var);
                    break;
                }
                break;
            default:
                ue4.b("PasscodeView onAuthenticationSucceeded");
                ((d48) obj).n(true);
                break;
        }
    }
}

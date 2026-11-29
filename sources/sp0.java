// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class sp0 extends fwd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ sp0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // fwd
    public final void a(int i, CharSequence charSequence) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                fd4.b("BotBiometry onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                up0 up0Var = (up0) obj;
                wf2 wf2Var = up0Var.j;
                if (wf2Var != null) {
                    up0Var.j = null;
                    wf2Var.a(Boolean.FALSE, null);
                    break;
                }
                break;
            default:
                fd4.b("PasscodeView onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                ((o18) obj).o(true);
                break;
        }
    }

    @Override // fwd
    public final void b() {
        switch (this.a) {
            case 0:
                fd4.b("BotBiometry onAuthenticationFailed");
                break;
            default:
                fd4.b("PasscodeView onAuthenticationFailed");
                ((o18) this.b).o(true);
                break;
        }
    }

    @Override // fwd
    public final void c(gk0 gk0Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                fd4.b("BotBiometry onAuthenticationSucceeded");
                up0 up0Var = (up0) obj;
                wf2 wf2Var = up0Var.j;
                if (wf2Var != null) {
                    up0Var.j = null;
                    wf2Var.a(Boolean.TRUE, gk0Var);
                    break;
                }
                break;
            default:
                fd4.b("PasscodeView onAuthenticationSucceeded");
                ((o18) obj).n(true);
                break;
        }
    }
}

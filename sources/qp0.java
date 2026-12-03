// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class qp0 extends vzd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qp0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // vzd
    public final void a(int i, CharSequence charSequence) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ve4.b("BotBiometry onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                sp0 sp0Var = (sp0) obj;
                hg2 hg2Var = sp0Var.j;
                if (hg2Var != null) {
                    sp0Var.j = null;
                    hg2Var.a(Boolean.FALSE, null);
                    break;
                }
                break;
            default:
                ve4.b("PasscodeView onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                ((e48) obj).o(true);
                break;
        }
    }

    @Override // vzd
    public final void b() {
        switch (this.a) {
            case 0:
                ve4.b("BotBiometry onAuthenticationFailed");
                break;
            default:
                ve4.b("PasscodeView onAuthenticationFailed");
                ((e48) this.b).o(true);
                break;
        }
    }

    @Override // vzd
    public final void c(fk0 fk0Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ve4.b("BotBiometry onAuthenticationSucceeded");
                sp0 sp0Var = (sp0) obj;
                hg2 hg2Var = sp0Var.j;
                if (hg2Var != null) {
                    sp0Var.j = null;
                    hg2Var.a(Boolean.TRUE, fk0Var);
                    break;
                }
                break;
            default:
                ve4.b("PasscodeView onAuthenticationSucceeded");
                ((e48) obj).n(true);
                break;
        }
    }
}

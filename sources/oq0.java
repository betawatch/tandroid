// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class oq0 extends nvg {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ oq0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // nvg
    public final void a(int i, CharSequence charSequence) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ug4.b("BotBiometry onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                qq0 qq0Var = (qq0) obj;
                kg2 kg2Var = qq0Var.j;
                if (kg2Var != null) {
                    qq0Var.j = null;
                    kg2Var.a(Boolean.FALSE, null);
                    break;
                }
                break;
            default:
                ug4.b("PasscodeView onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                ((r98) obj).o(true);
                break;
        }
    }

    @Override // nvg
    public final void b() {
        switch (this.a) {
            case 0:
                ug4.b("BotBiometry onAuthenticationFailed");
                break;
            default:
                ug4.b("PasscodeView onAuthenticationFailed");
                ((r98) this.b).o(true);
                break;
        }
    }

    @Override // nvg
    public final void c(el0 el0Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ug4.b("BotBiometry onAuthenticationSucceeded");
                qq0 qq0Var = (qq0) obj;
                kg2 kg2Var = qq0Var.j;
                if (kg2Var != null) {
                    qq0Var.j = null;
                    kg2Var.a(Boolean.TRUE, el0Var);
                    break;
                }
                break;
            default:
                ug4.b("PasscodeView onAuthenticationSucceeded");
                ((r98) obj).n(true);
                break;
        }
    }
}

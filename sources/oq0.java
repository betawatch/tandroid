// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class oq0 extends yrg {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ oq0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // yrg
    public final void a(int i, CharSequence charSequence) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                tg4.b("BotBiometry onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                qq0 qq0Var = (qq0) obj;
                jg2 jg2Var = qq0Var.j;
                if (jg2Var != null) {
                    qq0Var.j = null;
                    jg2Var.a(Boolean.FALSE, null);
                    break;
                }
                break;
            default:
                tg4.b("PasscodeView onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                ((a88) obj).o(true);
                break;
        }
    }

    @Override // yrg
    public final void b() {
        switch (this.a) {
            case 0:
                tg4.b("BotBiometry onAuthenticationFailed");
                break;
            default:
                tg4.b("PasscodeView onAuthenticationFailed");
                ((a88) this.b).o(true);
                break;
        }
    }

    @Override // yrg
    public final void c(el0 el0Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                tg4.b("BotBiometry onAuthenticationSucceeded");
                qq0 qq0Var = (qq0) obj;
                jg2 jg2Var = qq0Var.j;
                if (jg2Var != null) {
                    qq0Var.j = null;
                    jg2Var.a(Boolean.TRUE, el0Var);
                    break;
                }
                break;
            default:
                tg4.b("PasscodeView onAuthenticationSucceeded");
                ((a88) obj).n(true);
                break;
        }
    }
}

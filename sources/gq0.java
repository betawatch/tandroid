// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class gq0 extends i3h {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gq0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // i3h
    public final void a(int i, CharSequence charSequence) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                qe4.b("BotBiometry onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                iq0 iq0Var = (iq0) obj;
                ye2 ye2Var = iq0Var.j;
                if (ye2Var != null) {
                    iq0Var.j = null;
                    ye2Var.a(Boolean.FALSE, null);
                    break;
                }
                break;
            default:
                qe4.b("PasscodeView onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                ((g58) obj).o(true);
                break;
        }
    }

    @Override // i3h
    public final void b() {
        switch (this.a) {
            case 0:
                qe4.b("BotBiometry onAuthenticationFailed");
                break;
            default:
                qe4.b("PasscodeView onAuthenticationFailed");
                ((g58) this.b).o(true);
                break;
        }
    }

    @Override // i3h
    public final void c(yk0 yk0Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                qe4.b("BotBiometry onAuthenticationSucceeded");
                iq0 iq0Var = (iq0) obj;
                ye2 ye2Var = iq0Var.j;
                if (ye2Var != null) {
                    iq0Var.j = null;
                    ye2Var.a(Boolean.TRUE, yk0Var);
                    break;
                }
                break;
            default:
                qe4.b("PasscodeView onAuthenticationSucceeded");
                ((g58) obj).n(true);
                break;
        }
    }
}

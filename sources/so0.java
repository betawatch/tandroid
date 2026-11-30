// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class so0 extends mxd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ so0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // mxd
    public final void a(int i, CharSequence charSequence) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ed4.b("BotBiometry onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                uo0 uo0Var = (uo0) obj;
                af2 af2Var = uo0Var.j;
                if (af2Var != null) {
                    uo0Var.j = null;
                    af2Var.a(Boolean.FALSE, null);
                    break;
                }
                break;
            default:
                ed4.b("PasscodeView onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                ((k28) obj).o(true);
                break;
        }
    }

    @Override // mxd
    public final void b() {
        switch (this.a) {
            case 0:
                ed4.b("BotBiometry onAuthenticationFailed");
                break;
            default:
                ed4.b("PasscodeView onAuthenticationFailed");
                ((k28) this.b).o(true);
                break;
        }
    }

    @Override // mxd
    public final void c(gj0 gj0Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ed4.b("BotBiometry onAuthenticationSucceeded");
                uo0 uo0Var = (uo0) obj;
                af2 af2Var = uo0Var.j;
                if (af2Var != null) {
                    uo0Var.j = null;
                    af2Var.a(Boolean.TRUE, gj0Var);
                    break;
                }
                break;
            default:
                ed4.b("PasscodeView onAuthenticationSucceeded");
                ((k28) obj).n(true);
                break;
        }
    }
}

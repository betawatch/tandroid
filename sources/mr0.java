// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class mr0 extends v0g {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mr0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // v0g
    public final void a(int i, CharSequence charSequence) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                mk4.b("BotBiometry onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                or0 or0Var = (or0) obj;
                vi2 vi2Var = or0Var.j;
                if (vi2Var != null) {
                    or0Var.j = null;
                    vi2Var.a(Boolean.FALSE, null);
                    break;
                }
                break;
            default:
                mk4.b("PasscodeView onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                ((vf8) obj).o(true);
                break;
        }
    }

    @Override // v0g
    public final void b() {
        switch (this.a) {
            case 0:
                mk4.b("BotBiometry onAuthenticationFailed");
                break;
            default:
                mk4.b("PasscodeView onAuthenticationFailed");
                ((vf8) this.b).o(true);
                break;
        }
    }

    @Override // v0g
    public final void c(yl0 yl0Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                mk4.b("BotBiometry onAuthenticationSucceeded");
                or0 or0Var = (or0) obj;
                vi2 vi2Var = or0Var.j;
                if (vi2Var != null) {
                    or0Var.j = null;
                    vi2Var.a(Boolean.TRUE, yl0Var);
                    break;
                }
                break;
            default:
                mk4.b("PasscodeView onAuthenticationSucceeded");
                ((vf8) obj).n(true);
                break;
        }
    }
}

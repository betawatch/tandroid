// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class mr0 extends kzf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mr0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // kzf
    public final void a(int i, CharSequence charSequence) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                lk4.b("BotBiometry onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                or0 or0Var = (or0) obj;
                ui2 ui2Var = or0Var.j;
                if (ui2Var != null) {
                    or0Var.j = null;
                    ui2Var.a(Boolean.FALSE, null);
                    break;
                }
                break;
            default:
                lk4.b("PasscodeView onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                ((ve8) obj).o(true);
                break;
        }
    }

    @Override // kzf
    public final void b() {
        switch (this.a) {
            case 0:
                lk4.b("BotBiometry onAuthenticationFailed");
                break;
            default:
                lk4.b("PasscodeView onAuthenticationFailed");
                ((ve8) this.b).o(true);
                break;
        }
    }

    @Override // kzf
    public final void c(yl0 yl0Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                lk4.b("BotBiometry onAuthenticationSucceeded");
                or0 or0Var = (or0) obj;
                ui2 ui2Var = or0Var.j;
                if (ui2Var != null) {
                    or0Var.j = null;
                    ui2Var.a(Boolean.TRUE, yl0Var);
                    break;
                }
                break;
            default:
                lk4.b("PasscodeView onAuthenticationSucceeded");
                ((ve8) obj).n(true);
                break;
        }
    }
}

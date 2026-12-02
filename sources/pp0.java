// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class pp0 extends wzd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ pp0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // wzd
    public final void a(int i, CharSequence charSequence) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ve4.b("BotBiometry onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                rp0 rp0Var = (rp0) obj;
                gg2 gg2Var = rp0Var.j;
                if (gg2Var != null) {
                    rp0Var.j = null;
                    gg2Var.a(Boolean.FALSE, null);
                    break;
                }
                break;
            default:
                ve4.b("PasscodeView onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                ((e48) obj).o(true);
                break;
        }
    }

    @Override // wzd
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

    @Override // wzd
    public final void c(ek0 ek0Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ve4.b("BotBiometry onAuthenticationSucceeded");
                rp0 rp0Var = (rp0) obj;
                gg2 gg2Var = rp0Var.j;
                if (gg2Var != null) {
                    rp0Var.j = null;
                    gg2Var.a(Boolean.TRUE, ek0Var);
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

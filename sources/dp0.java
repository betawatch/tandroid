// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class dp0 extends wyd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dp0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // wyd
    public final void a(int i, CharSequence charSequence) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                zd4.b("BotBiometry onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                fp0 fp0Var = (fp0) obj;
                tf2 tf2Var = fp0Var.j;
                if (tf2Var != null) {
                    fp0Var.j = null;
                    tf2Var.a(Boolean.FALSE, null);
                    break;
                }
                break;
            default:
                zd4.b("PasscodeView onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                ((o38) obj).o(true);
                break;
        }
    }

    @Override // wyd
    public final void b() {
        switch (this.a) {
            case 0:
                zd4.b("BotBiometry onAuthenticationFailed");
                break;
            default:
                zd4.b("PasscodeView onAuthenticationFailed");
                ((o38) this.b).o(true);
                break;
        }
    }

    @Override // wyd
    public final void c(rj0 rj0Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                zd4.b("BotBiometry onAuthenticationSucceeded");
                fp0 fp0Var = (fp0) obj;
                tf2 tf2Var = fp0Var.j;
                if (tf2Var != null) {
                    fp0Var.j = null;
                    tf2Var.a(Boolean.TRUE, rj0Var);
                    break;
                }
                break;
            default:
                zd4.b("PasscodeView onAuthenticationSucceeded");
                ((o38) obj).n(true);
                break;
        }
    }
}

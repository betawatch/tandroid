// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class so0 extends ovd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ so0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ovd
    public final void a(int i, CharSequence charSequence) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                yc4.b("BotBiometry onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                uo0 uo0Var = (uo0) obj;
                ze2 ze2Var = uo0Var.j;
                if (ze2Var != null) {
                    uo0Var.j = null;
                    ze2Var.a(Boolean.FALSE, null);
                    break;
                }
                break;
            default:
                yc4.b("PasscodeView onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                ((e18) obj).o(true);
                break;
        }
    }

    @Override // ovd
    public final void b() {
        switch (this.a) {
            case 0:
                yc4.b("BotBiometry onAuthenticationFailed");
                break;
            default:
                yc4.b("PasscodeView onAuthenticationFailed");
                ((e18) this.b).o(true);
                break;
        }
    }

    @Override // ovd
    public final void c(gj0 gj0Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                yc4.b("BotBiometry onAuthenticationSucceeded");
                uo0 uo0Var = (uo0) obj;
                ze2 ze2Var = uo0Var.j;
                if (ze2Var != null) {
                    uo0Var.j = null;
                    ze2Var.a(Boolean.TRUE, gj0Var);
                    break;
                }
                break;
            default:
                yc4.b("PasscodeView onAuthenticationSucceeded");
                ((e18) obj).n(true);
                break;
        }
    }
}

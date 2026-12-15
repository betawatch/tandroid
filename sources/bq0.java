// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class bq0 extends g4e {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bq0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // g4e
    public final void a(int i, CharSequence charSequence) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                cg4.b("BotBiometry onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                dq0 dq0Var = (dq0) obj;
                xg2 xg2Var = dq0Var.j;
                if (xg2Var != null) {
                    dq0Var.j = null;
                    xg2Var.a(Boolean.FALSE, null);
                    break;
                }
                break;
            default:
                cg4.b("PasscodeView onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                ((u78) obj).o(true);
                break;
        }
    }

    @Override // g4e
    public final void b() {
        switch (this.a) {
            case 0:
                cg4.b("BotBiometry onAuthenticationFailed");
                break;
            default:
                cg4.b("PasscodeView onAuthenticationFailed");
                ((u78) this.b).o(true);
                break;
        }
    }

    @Override // g4e
    public final void c(qk0 qk0Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                cg4.b("BotBiometry onAuthenticationSucceeded");
                dq0 dq0Var = (dq0) obj;
                xg2 xg2Var = dq0Var.j;
                if (xg2Var != null) {
                    dq0Var.j = null;
                    xg2Var.a(Boolean.TRUE, qk0Var);
                    break;
                }
                break;
            default:
                cg4.b("PasscodeView onAuthenticationSucceeded");
                ((u78) obj).n(true);
                break;
        }
    }
}

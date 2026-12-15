// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class bq0 extends i4e {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bq0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // i4e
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
                ((w78) obj).o(true);
                break;
        }
    }

    @Override // i4e
    public final void b() {
        switch (this.a) {
            case 0:
                cg4.b("BotBiometry onAuthenticationFailed");
                break;
            default:
                cg4.b("PasscodeView onAuthenticationFailed");
                ((w78) this.b).o(true);
                break;
        }
    }

    @Override // i4e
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
                ((w78) obj).n(true);
                break;
        }
    }
}

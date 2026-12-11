// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class bq0 extends c2e {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bq0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // c2e
    public final void a(int i, CharSequence charSequence) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                lf4.b("BotBiometry onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                dq0 dq0Var = (dq0) obj;
                og2 og2Var = dq0Var.j;
                if (og2Var != null) {
                    dq0Var.j = null;
                    og2Var.a(Boolean.FALSE, null);
                    break;
                }
                break;
            default:
                lf4.b("PasscodeView onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                ((q68) obj).o(true);
                break;
        }
    }

    @Override // c2e
    public final void b() {
        switch (this.a) {
            case 0:
                lf4.b("BotBiometry onAuthenticationFailed");
                break;
            default:
                lf4.b("PasscodeView onAuthenticationFailed");
                ((q68) this.b).o(true);
                break;
        }
    }

    @Override // c2e
    public final void c(qk0 qk0Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                lf4.b("BotBiometry onAuthenticationSucceeded");
                dq0 dq0Var = (dq0) obj;
                og2 og2Var = dq0Var.j;
                if (og2Var != null) {
                    dq0Var.j = null;
                    og2Var.a(Boolean.TRUE, qk0Var);
                    break;
                }
                break;
            default:
                lf4.b("PasscodeView onAuthenticationSucceeded");
                ((q68) obj).n(true);
                break;
        }
    }
}

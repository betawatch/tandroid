// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class bq0 extends u3e {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bq0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // u3e
    public final void a(int i, CharSequence charSequence) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                zf4.b("BotBiometry onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                dq0 dq0Var = (dq0) obj;
                xg2 xg2Var = dq0Var.j;
                if (xg2Var != null) {
                    dq0Var.j = null;
                    xg2Var.a(Boolean.FALSE, null);
                    break;
                }
                break;
            default:
                zf4.b("PasscodeView onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                ((q78) obj).o(true);
                break;
        }
    }

    @Override // u3e
    public final void b() {
        switch (this.a) {
            case 0:
                zf4.b("BotBiometry onAuthenticationFailed");
                break;
            default:
                zf4.b("PasscodeView onAuthenticationFailed");
                ((q78) this.b).o(true);
                break;
        }
    }

    @Override // u3e
    public final void c(qk0 qk0Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                zf4.b("BotBiometry onAuthenticationSucceeded");
                dq0 dq0Var = (dq0) obj;
                xg2 xg2Var = dq0Var.j;
                if (xg2Var != null) {
                    dq0Var.j = null;
                    xg2Var.a(Boolean.TRUE, qk0Var);
                    break;
                }
                break;
            default:
                zf4.b("PasscodeView onAuthenticationSucceeded");
                ((q78) obj).n(true);
                break;
        }
    }
}

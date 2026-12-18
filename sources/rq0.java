// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class rq0 extends wee {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rq0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // wee
    public final void a(int i, CharSequence charSequence) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                pj4.b("BotBiometry onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                tq0 tq0Var = (tq0) obj;
                ai2 ai2Var = tq0Var.j;
                if (ai2Var != null) {
                    tq0Var.j = null;
                    ai2Var.a(Boolean.FALSE, null);
                    break;
                }
                break;
            default:
                pj4.b("PasscodeView onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                ((me8) obj).o(true);
                break;
        }
    }

    @Override // wee
    public final void b() {
        switch (this.a) {
            case 0:
                pj4.b("BotBiometry onAuthenticationFailed");
                break;
            default:
                pj4.b("PasscodeView onAuthenticationFailed");
                ((me8) this.b).o(true);
                break;
        }
    }

    @Override // wee
    public final void c(bl0 bl0Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                pj4.b("BotBiometry onAuthenticationSucceeded");
                tq0 tq0Var = (tq0) obj;
                ai2 ai2Var = tq0Var.j;
                if (ai2Var != null) {
                    tq0Var.j = null;
                    ai2Var.a(Boolean.TRUE, bl0Var);
                    break;
                }
                break;
            default:
                pj4.b("PasscodeView onAuthenticationSucceeded");
                ((me8) obj).n(true);
                break;
        }
    }
}

// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class d92 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m92 b;

    public /* synthetic */ d92(m92 m92Var, byte b) {
        this.a = b;
        this.b = m92Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        m92 m92Var = this.b;
        switch (b) {
            case 0:
                m92Var.g0 = true;
                m92Var.p0();
                break;
            case 1:
                m92Var.b0 = m92Var.getMessagesController().O0(Long.valueOf(m92Var.d0));
                m92Var.l0();
                break;
            case 2:
                m92Var.n0(false);
                break;
            case 3:
                m92Var.g0 = true;
                if (m92Var.b.length() > 0) {
                    m92Var.i0(m92Var.b.getText().toString());
                }
                m92Var.p0();
                break;
            case 4:
                m92Var.l0();
                break;
            default:
                m92Var.n0(true);
                break;
        }
    }
}

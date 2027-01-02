// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class g82 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m82 b;

    public /* synthetic */ g82(m82 m82Var, byte b) {
        this.a = b;
        this.b = m82Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        m82 m82Var = this.b;
        switch (b) {
            case 0:
                m82Var.h.requestFocus();
                break;
            case 1:
                m82Var.k0(false);
                break;
            case 2:
                m82Var.h.setFocusableInTouchMode(true);
                break;
            case 3:
                m82Var.finishFragment();
                break;
            case 4:
                if (m82Var.T && !m82Var.S) {
                    m82Var.S = true;
                    jq7.e().k(101, 512);
                    m82Var.c.setVisibility(0);
                    m82Var.c.setLayerType(2, null);
                    m82Var.r0(m82Var.U.e);
                    m82Var.U.a(true, true);
                    break;
                }
                break;
            case 5:
                i4h.u(m82Var.getParentActivity(), "https://t.me/stickers");
                break;
            default:
                i4h.u(m82Var.getParentActivity(), md6.M0(2131752340, null));
                break;
        }
    }
}

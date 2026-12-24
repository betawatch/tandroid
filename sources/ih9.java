// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ih9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mh9 b;

    public /* synthetic */ ih9(mh9 mh9Var, byte b) {
        this.a = b;
        this.b = mh9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mh9 mh9Var = this.b;
        switch (b) {
            case 0:
                if (mh9Var.h == null && mh9Var.d != null && !mh9Var.isFinished && mh9Var.getParentActivity() != null) {
                    mh9Var.n0(mh9Var.d.H0(), 0.0f, true);
                    mh9Var.h.setVisibility(4);
                    q54 q54Var = mh9Var.y;
                    if (q54Var != null) {
                        q54Var.setVisibility(4);
                        break;
                    }
                }
                break;
            case 1:
                q54 q54Var2 = mh9Var.y;
                if (q54Var2 != null) {
                    q54Var2.invalidate();
                }
                mh9Var.u0();
                break;
            default:
                mh9Var.s0();
                break;
        }
    }
}

// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ag5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bg5 b;

    public /* synthetic */ ag5(bg5 bg5Var, byte b) {
        this.a = b;
        this.b = bg5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bg5 bg5Var = this.b;
        switch (b) {
            case 0:
                ub ubVar = bg5Var.b;
                if (ubVar != null) {
                    ubVar.setVisibility(0);
                }
                nm.i3(new ag5(bg5Var, (byte) 2), 16L);
                break;
            case 1:
                ub ubVar2 = bg5Var.b;
                if (ubVar2 != null) {
                    ubVar2.setVisibility(4);
                    break;
                }
                break;
            default:
                bg5Var.b();
                break;
        }
    }
}

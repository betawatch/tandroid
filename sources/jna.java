// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class jna implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ noa b;

    public /* synthetic */ jna(noa noaVar, byte b) {
        this.a = b;
        this.b = noaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        noa noaVar = this.b;
        switch (b) {
            case 0:
                noaVar.u2 = true;
                jv4 jv4Var = noaVar.s2;
                jv4Var.r.setText("");
                nm.J3(jv4Var.r);
                break;
            default:
                ln6 ln6Var = new ln6((byte) 26);
                if (!noaVar.d) {
                    ln6Var.run();
                    break;
                } else {
                    jv4 jv4Var2 = noaVar.s2;
                    if (jv4Var2 != null) {
                        nm.x1(jv4Var2.r);
                    }
                    nm.i3(ln6Var, 300L);
                    break;
                }
        }
    }
}

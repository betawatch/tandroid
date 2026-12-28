// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class du1 extends hl8 {
    public final /* synthetic */ xa7 a;
    public final /* synthetic */ uu6 b;
    public final /* synthetic */ eu1 c;

    public du1(eu1 eu1Var, xa7 xa7Var, uu6 uu6Var) {
        this.c = eu1Var;
        this.a = xa7Var;
        this.b = uu6Var;
    }

    @Override // hl8, nl8
    public final void L(int i, daf dafVar, boolean z, int i2, int i3, boolean z2) {
        ku1 ku1Var = this.c.a;
        xa7 xa7Var = this.a;
        xa7Var.q = true;
        uu6 uu6Var = this.b;
        byte b = 0;
        if (uu6Var.h != null || uu6Var.b) {
            yv1 yv1Var = ku1Var.U;
            cu1 cu1Var = new cu1(xa7Var, b);
            jr5 parentLayout = yv1Var.getParentLayout();
            int currentAccount = yv1Var.getCurrentAccount();
            ou5 ou5Var = new ou5(0, true, true);
            ou5Var.a = yv1Var;
            ou5Var.s(uu6Var);
            ou5Var.b = new no(currentAccount, cu1Var, parentLayout, ou5Var);
            return;
        }
        c9e c9eVar = new c9e();
        f6c f6cVar = new f6c((byte) 0);
        c9eVar.id = f6cVar;
        TLRPC.Photo photo = xa7Var.k.action.photo;
        f6cVar.id = photo.id;
        f6cVar.access_hash = photo.access_hash;
        f6cVar.file_reference = photo.file_reference;
        ku1Var.U.getConnectionsManager().sendRequest(c9eVar, new wm(this, xa7Var, (byte) 17));
    }

    @Override // hl8, nl8
    public final ol8 M(xa7 xa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        return this.c.a.U.pb.M(this.a, fileLocation, i, z, false);
    }
}

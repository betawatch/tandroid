// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class eu1 extends zm8 {
    public final /* synthetic */ dc7 a;
    public final /* synthetic */ bw6 b;
    public final /* synthetic */ fu1 c;

    public eu1(fu1 fu1Var, dc7 dc7Var, bw6 bw6Var) {
        this.c = fu1Var;
        this.a = dc7Var;
        this.b = bw6Var;
    }

    @Override // zm8, fn8
    public final void L(int i, ydf ydfVar, boolean z, int i2, int i3, boolean z2) {
        lu1 lu1Var = this.c.a;
        dc7 dc7Var = this.a;
        dc7Var.q = true;
        bw6 bw6Var = this.b;
        byte b = 0;
        if (bw6Var.h != null || bw6Var.b) {
            yv1 yv1Var = lu1Var.U;
            du1 du1Var = new du1(dc7Var, b);
            lr5 parentLayout = yv1Var.getParentLayout();
            int currentAccount = yv1Var.getCurrentAccount();
            qu5 qu5Var = new qu5(0, true, true);
            qu5Var.a = yv1Var;
            qu5Var.s(bw6Var);
            qu5Var.b = new no(currentAccount, du1Var, parentLayout, qu5Var);
            return;
        }
        zbe zbeVar = new zbe();
        w8c w8cVar = new w8c((byte) 0);
        zbeVar.id = w8cVar;
        TLRPC.Photo photo = dc7Var.k.action.photo;
        w8cVar.id = photo.id;
        w8cVar.access_hash = photo.access_hash;
        w8cVar.file_reference = photo.file_reference;
        lu1Var.U.getConnectionsManager().sendRequest(zbeVar, new wm(this, dc7Var, (byte) 17));
    }

    @Override // zm8, fn8
    public final gn8 M(dc7 dc7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        return this.c.a.U.pb.M(this.a, fileLocation, i, z, false);
    }
}

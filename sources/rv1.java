// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class rv1 extends ss8 {
    public final /* synthetic */ hh7 a;
    public final /* synthetic */ f17 b;
    public final /* synthetic */ sv1 c;

    public rv1(sv1 sv1Var, hh7 hh7Var, f17 f17Var) {
        this.c = sv1Var;
        this.a = hh7Var;
        this.b = f17Var;
    }

    @Override // ss8, ys8
    public final void L(int i, die dieVar, boolean z, int i2, int i3, boolean z2) {
        yv1 yv1Var = this.c.a;
        hh7 hh7Var = this.a;
        hh7Var.q = true;
        f17 f17Var = this.b;
        if (f17Var.h != null || f17Var.b) {
            qx1 qx1Var = yv1Var.U;
            qv1 qv1Var = new qv1(hh7Var, (byte) 0);
            ww5 parentLayout = qx1Var.getParentLayout();
            int currentAccount = qx1Var.getCurrentAccount();
            c06 c06Var = new c06(0, true, true);
            c06Var.a = qx1Var;
            c06Var.s(f17Var);
            c06Var.b = new ap(currentAccount, qv1Var, parentLayout, c06Var);
            return;
        }
        ufd ufdVar = new ufd();
        TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
        ufdVar.id = tL_inputPhoto;
        TLRPC.Photo photo = hh7Var.k.action.photo;
        tL_inputPhoto.id = photo.id;
        tL_inputPhoto.access_hash = photo.access_hash;
        tL_inputPhoto.file_reference = photo.file_reference;
        yv1Var.U.getConnectionsManager().sendRequest(ufdVar, new jn(this, hh7Var, (byte) 17));
    }

    @Override // ss8, ys8
    public final zs8 M(hh7 hh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        return this.c.a.U.pb.M(this.a, fileLocation, i, z, false);
    }
}

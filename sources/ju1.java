// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ju1 extends sl8 {
    public final /* synthetic */ bb7 a;
    public final /* synthetic */ uu6 b;
    public final /* synthetic */ ku1 c;

    public ju1(ku1 ku1Var, bb7 bb7Var, uu6 uu6Var) {
        this.c = ku1Var;
        this.a = bb7Var;
        this.b = uu6Var;
    }

    @Override // sl8, yl8
    public final void L(int i, zoc zocVar, boolean z, int i2, int i3, boolean z2) {
        pu1 pu1Var = this.c.a;
        bb7 bb7Var = this.a;
        bb7Var.q = true;
        uu6 uu6Var = this.b;
        if (uu6Var.h != null || uu6Var.b) {
            gw1 gw1Var = pu1Var.R;
            iu1 iu1Var = new iu1(bb7Var, (byte) 0);
            gr5 parentLayout = gw1Var.getParentLayout();
            int currentAccount = gw1Var.getCurrentAccount();
            ju5 ju5Var = new ju5(0, true, true);
            ju5Var.a = gw1Var;
            ju5Var.s(uu6Var);
            ju5Var.b = new ao(currentAccount, iu1Var, parentLayout, ju5Var);
            return;
        }
        TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
        TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
        tL_photos_updateProfilePhoto.id = tL_inputPhoto;
        TLRPC.Photo photo = bb7Var.k.action.photo;
        tL_inputPhoto.id = photo.id;
        tL_inputPhoto.access_hash = photo.access_hash;
        tL_inputPhoto.file_reference = photo.file_reference;
        pu1Var.R.getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new km(this, bb7Var, (byte) 17));
    }

    @Override // sl8, yl8
    public final zl8 M(bb7 bb7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        return this.c.a.R.ib.M(this.a, fileLocation, i, z, false);
    }
}

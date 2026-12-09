// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class nu1 extends xk8 {
    public final /* synthetic */ pa7 a;
    public final /* synthetic */ hu6 b;
    public final /* synthetic */ ou1 c;

    public nu1(ou1 ou1Var, pa7 pa7Var, hu6 hu6Var) {
        this.c = ou1Var;
        this.a = pa7Var;
        this.b = hu6Var;
    }

    @Override // xk8, dl8
    public final void L(int i, gnc gncVar, boolean z, int i2, int i3, boolean z2) {
        tu1 tu1Var = this.c.a;
        pa7 pa7Var = this.a;
        pa7Var.q = true;
        hu6 hu6Var = this.b;
        if (hu6Var.h != null || hu6Var.b) {
            kw1 kw1Var = tu1Var.R;
            mu1 mu1Var = new mu1(pa7Var, (byte) 0);
            jq5 parentLayout = kw1Var.getParentLayout();
            int currentAccount = kw1Var.getCurrentAccount();
            mt5 mt5Var = new mt5(0, true, true);
            mt5Var.a = kw1Var;
            mt5Var.s(hu6Var);
            mt5Var.b = new zn(currentAccount, mu1Var, parentLayout, mt5Var);
            return;
        }
        TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
        TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
        tL_photos_updateProfilePhoto.id = tL_inputPhoto;
        TLRPC.Photo photo = pa7Var.k.action.photo;
        tL_inputPhoto.id = photo.id;
        tL_inputPhoto.access_hash = photo.access_hash;
        tL_inputPhoto.file_reference = photo.file_reference;
        tu1Var.R.getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new km(this, pa7Var, (byte) 17));
    }

    @Override // xk8, dl8
    public final el8 M(pa7 pa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        return this.c.a.R.fb.M(this.a, fileLocation, i, z, false);
    }
}

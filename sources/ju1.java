// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ju1 extends ul8 {
    public final /* synthetic */ db7 a;
    public final /* synthetic */ wu6 b;
    public final /* synthetic */ ku1 c;

    public ju1(ku1 ku1Var, db7 db7Var, wu6 wu6Var) {
        this.c = ku1Var;
        this.a = db7Var;
        this.b = wu6Var;
    }

    @Override // ul8, am8
    public final void L(int i, bpc bpcVar, boolean z, int i2, int i3, boolean z2) {
        pu1 pu1Var = this.c.a;
        db7 db7Var = this.a;
        db7Var.q = true;
        wu6 wu6Var = this.b;
        if (wu6Var.h != null || wu6Var.b) {
            gw1 gw1Var = pu1Var.R;
            iu1 iu1Var = new iu1(db7Var, (byte) 0);
            ir5 parentLayout = gw1Var.getParentLayout();
            int currentAccount = gw1Var.getCurrentAccount();
            lu5 lu5Var = new lu5(0, true, true);
            lu5Var.a = gw1Var;
            lu5Var.s(wu6Var);
            lu5Var.b = new ao(currentAccount, iu1Var, parentLayout, lu5Var);
            return;
        }
        TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
        TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
        tL_photos_updateProfilePhoto.id = tL_inputPhoto;
        TLRPC.Photo photo = db7Var.k.action.photo;
        tL_inputPhoto.id = photo.id;
        tL_inputPhoto.access_hash = photo.access_hash;
        tL_inputPhoto.file_reference = photo.file_reference;
        pu1Var.R.getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new km(this, db7Var, (byte) 17));
    }

    @Override // ul8, am8
    public final bm8 M(db7 db7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        return this.c.a.R.ib.M(this.a, fileLocation, i, z, false);
    }
}

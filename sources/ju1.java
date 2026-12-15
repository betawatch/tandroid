// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ju1 extends rl8 {
    public final /* synthetic */ ab7 a;
    public final /* synthetic */ tu6 b;
    public final /* synthetic */ ku1 c;

    public ju1(ku1 ku1Var, ab7 ab7Var, tu6 tu6Var) {
        this.c = ku1Var;
        this.a = ab7Var;
        this.b = tu6Var;
    }

    @Override // rl8, xl8
    public final void L(int i, xoc xocVar, boolean z, int i2, int i3, boolean z2) {
        pu1 pu1Var = this.c.a;
        ab7 ab7Var = this.a;
        ab7Var.q = true;
        tu6 tu6Var = this.b;
        if (tu6Var.h != null || tu6Var.b) {
            gw1 gw1Var = pu1Var.R;
            iu1 iu1Var = new iu1(ab7Var, (byte) 0);
            fr5 parentLayout = gw1Var.getParentLayout();
            int currentAccount = gw1Var.getCurrentAccount();
            iu5 iu5Var = new iu5(0, true, true);
            iu5Var.a = gw1Var;
            iu5Var.s(tu6Var);
            iu5Var.b = new ao(currentAccount, iu1Var, parentLayout, iu5Var);
            return;
        }
        TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
        TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
        tL_photos_updateProfilePhoto.id = tL_inputPhoto;
        TLRPC.Photo photo = ab7Var.k.action.photo;
        tL_inputPhoto.id = photo.id;
        tL_inputPhoto.access_hash = photo.access_hash;
        tL_inputPhoto.file_reference = photo.file_reference;
        pu1Var.R.getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new km(this, ab7Var, (byte) 17));
    }

    @Override // rl8, xl8
    public final yl8 M(ab7 ab7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        return this.c.a.R.ib.M(this.a, fileLocation, i, z, false);
    }
}

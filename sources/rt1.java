// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class rt1 extends lh8 {
    public final /* synthetic */ z77 a;
    public final /* synthetic */ rr6 b;
    public final /* synthetic */ st1 c;

    public rt1(st1 st1Var, z77 z77Var, rr6 rr6Var) {
        this.c = st1Var;
        this.a = z77Var;
        this.b = rr6Var;
    }

    @Override // lh8, rh8
    public final void L(int i, vjc vjcVar, boolean z, int i2, int i3, boolean z2) {
        xt1 xt1Var = this.c.a;
        z77 z77Var = this.a;
        z77Var.q = true;
        rr6 rr6Var = this.b;
        if (rr6Var.h != null || rr6Var.b) {
            ov1 ov1Var = xt1Var.R;
            qt1 qt1Var = new qt1(z77Var, (byte) 0);
            wn5 parentLayout = ov1Var.getParentLayout();
            int currentAccount = ov1Var.getCurrentAccount();
            yq5 yq5Var = new yq5(0, true, true);
            yq5Var.a = ov1Var;
            yq5Var.s(rr6Var);
            yq5Var.b = new zm(currentAccount, qt1Var, parentLayout, yq5Var);
            return;
        }
        TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
        TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
        tL_photos_updateProfilePhoto.id = tL_inputPhoto;
        TLRPC.Photo photo = z77Var.k.action.photo;
        tL_inputPhoto.id = photo.id;
        tL_inputPhoto.access_hash = photo.access_hash;
        tL_inputPhoto.file_reference = photo.file_reference;
        xt1Var.R.getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new pl(this, z77Var, (byte) 17));
    }

    @Override // lh8, rh8
    public final sh8 M(z77 z77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        return this.c.a.R.fb.M(this.a, fileLocation, i, z, false);
    }
}

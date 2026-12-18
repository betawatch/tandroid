// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class bv1 extends js8 {
    public final /* synthetic */ ug7 a;
    public final /* synthetic */ p07 b;
    public final /* synthetic */ cv1 c;

    public bv1(cv1 cv1Var, ug7 ug7Var, p07 p07Var) {
        this.c = cv1Var;
        this.a = ug7Var;
        this.b = p07Var;
    }

    @Override // js8, ps8
    public final void L(int i, byc bycVar, boolean z, int i2, int i3, boolean z2) {
        iv1 iv1Var = this.c.a;
        ug7 ug7Var = this.a;
        ug7Var.q = true;
        p07 p07Var = this.b;
        if (p07Var.h != null || p07Var.b) {
            zw1 zw1Var = iv1Var.U;
            av1 av1Var = new av1(ug7Var, (byte) 0);
            aw5 parentLayout = zw1Var.getParentLayout();
            int currentAccount = zw1Var.getCurrentAccount();
            fz5 fz5Var = new fz5(0, true, true);
            fz5Var.a = zw1Var;
            fz5Var.s(p07Var);
            fz5Var.b = new bo(currentAccount, av1Var, parentLayout, fz5Var);
            return;
        }
        TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
        TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
        tL_photos_updateProfilePhoto.id = tL_inputPhoto;
        TLRPC.Photo photo = ug7Var.k.action.photo;
        tL_inputPhoto.id = photo.id;
        tL_inputPhoto.access_hash = photo.access_hash;
        tL_inputPhoto.file_reference = photo.file_reference;
        iv1Var.U.getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new lm(this, ug7Var, (byte) 17));
    }

    @Override // js8, ps8
    public final qs8 M(ug7 ug7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        return this.c.a.U.mb.M(this.a, fileLocation, i, z, false);
    }
}

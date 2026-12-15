// default package

import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class oz8 extends y9a {
    public final /* synthetic */ ProfileActivity e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oz8(ProfileActivity profileActivity, nz8 nz8Var) {
        super(nz8Var);
        this.e = profileActivity;
    }

    @Override // y9a, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.k6 = null;
    }
}

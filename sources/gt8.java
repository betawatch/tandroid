// default package

import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class gt8 extends w3a {
    public final /* synthetic */ ProfileActivity e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gt8(ProfileActivity profileActivity, ft8 ft8Var) {
        super(ft8Var);
        this.e = profileActivity;
    }

    @Override // w3a, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.Y5 = null;
    }
}

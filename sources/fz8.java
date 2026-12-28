// default package

import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class fz8 extends m9a {
    public final /* synthetic */ ProfileActivity e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fz8(ProfileActivity profileActivity, ez8 ez8Var) {
        super(ez8Var);
        this.e = profileActivity;
    }

    @Override // m9a, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.f6 = null;
    }
}

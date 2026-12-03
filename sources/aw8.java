// default package

import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class aw8 extends o6a {
    public final /* synthetic */ ProfileActivity e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aw8(ProfileActivity profileActivity, zv8 zv8Var) {
        super(zv8Var);
        this.e = profileActivity;
    }

    @Override // o6a, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.T5 = null;
    }
}

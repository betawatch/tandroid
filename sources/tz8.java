// default package

import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class tz8 extends caa {
    public final /* synthetic */ ProfileActivity e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tz8(ProfileActivity profileActivity, sz8 sz8Var) {
        super(sz8Var);
        this.e = profileActivity;
    }

    @Override // caa, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.k6 = null;
    }
}

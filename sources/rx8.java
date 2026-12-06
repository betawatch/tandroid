// default package

import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class rx8 extends h8a {
    public final /* synthetic */ ProfileActivity e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rx8(ProfileActivity profileActivity, qx8 qx8Var) {
        super(qx8Var);
        this.e = profileActivity;
    }

    @Override // h8a, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.k6 = null;
    }
}

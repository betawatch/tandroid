// default package

import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class o69 extends zha {
    public final /* synthetic */ ProfileActivity e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o69(ProfileActivity profileActivity, n69 n69Var) {
        super(n69Var);
        this.e = profileActivity;
    }

    @Override // zha, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.n6 = null;
    }
}

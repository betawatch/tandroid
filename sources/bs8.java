// default package

import android.graphics.RectF;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class bs8 implements q7, v80 {
    public final /* synthetic */ ProfileActivity a;

    public /* synthetic */ bs8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override // v80
    public final void J() {
        this.a.presentFragment(new s80());
        dismiss();
    }

    @Override // v80
    public final void dismiss() {
        this.a.W0.V(null, null);
    }

    @Override // q7
    public final void n() {
        RectF rectF = ProfileActivity.o7;
        fu9.d(new uk8(this.a, (byte) 5));
    }

    @Override // v80
    public final void t(int i, int i2) {
        RectF rectF = ProfileActivity.o7;
        ProfileActivity profileActivity = this.a;
        long a = profileActivity.a();
        profileActivity.getMessagesController().a5(i, a);
        if (profileActivity.z2 == null && profileActivity.y2 == null) {
            return;
        }
        UndoView undoView = profileActivity.P;
        w8d b2 = profileActivity.getMessagesController().b2(Long.valueOf(a));
        x8d x8dVar = profileActivity.z2;
        undoView.k(a, i2, b2, Integer.valueOf(x8dVar != null ? x8dVar.ttl_period : profileActivity.y2.ttl_period), null, null);
    }

    @Override // q7
    public final void m() {
    }
}

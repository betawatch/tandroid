// default package

import android.graphics.RectF;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ev8 implements q7, w80 {
    public final /* synthetic */ ProfileActivity a;

    public /* synthetic */ ev8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override // w80
    public final void J0(int i, int i2) {
        RectF rectF = ProfileActivity.o7;
        ProfileActivity profileActivity = this.a;
        long a = profileActivity.a();
        profileActivity.getMessagesController().a5(i, a);
        if (profileActivity.z2 == null && profileActivity.y2 == null) {
            return;
        }
        UndoView undoView = profileActivity.P;
        s8d b2 = profileActivity.getMessagesController().b2(Long.valueOf(a));
        t8d t8dVar = profileActivity.z2;
        undoView.k(a, i2, b2, Integer.valueOf(t8dVar != null ? t8dVar.ttl_period : profileActivity.y2.ttl_period), null, null);
    }

    @Override // q7
    public final void V() {
        RectF rectF = ProfileActivity.o7;
        ny9.d(new un8(this.a, (byte) 5));
    }

    @Override // w80, xc2
    public final void dismiss() {
        this.a.W0.V(null, null);
    }

    @Override // w80
    public final void p1() {
        this.a.presentFragment(new t80());
        dismiss();
    }

    @Override // q7
    public final void x() {
    }
}

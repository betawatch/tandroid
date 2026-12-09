// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class kd8 implements lw5 {
    public final /* synthetic */ ie8 a;

    public kd8(ie8 ie8Var) {
        this.a = ie8Var;
    }

    @Override // lw5
    public final void I(hu6 hu6Var, gnc gncVar, boolean z, int i, boolean z2, long j) {
        k5 accountInstance;
        k5 accountInstance2;
        k5 accountInstance3;
        ie8 ie8Var = this.a;
        TL_stories.StoryItem storyItem = ie8Var.o1.a;
        if (storyItem == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        storyItem.dialogId = ie8Var.b1;
        if (hu6Var.b) {
            accountInstance3 = ie8Var.getAccountInstance();
            String str = hu6Var.I;
            qfa.a0(hu6Var.x, i, ie8Var.b1, 0L, j, 0L, accountInstance3, null, null, null, null, null, null, gncVar, hu6Var.a, str, null, hu6Var.n, null, storyItem, z, false, hu6Var.M);
        } else if (hu6Var.h != null) {
            accountInstance2 = ie8Var.getAccountInstance();
            qfa.Y(accountInstance2, hu6Var.h, hu6Var.c, null, ie8Var.b1, null, null, null, hu6Var.n, hu6Var.r, null, hu6Var.x, null, gncVar, z, i, false, hu6Var.a, null, 0L, j, 0L, null);
        } else if (hu6Var.I != null) {
            accountInstance = ie8Var.getAccountInstance();
            qfa.Y(accountInstance, hu6Var.I, hu6Var.c, null, ie8Var.b1, null, null, null, hu6Var.n, hu6Var.r, null, hu6Var.x, null, gncVar, z, i, false, hu6Var.a, null, 0L, j, 0L, null);
        }
        ie8Var.U(j <= 0);
    }

    @Override // lw5
    public final int getClassGuid() {
        return this.a.Z1;
    }

    @Override // lw5
    public final View getFragmentView() {
        return this.a;
    }

    @Override // lw5
    public final Activity getParentActivity() {
        return bm.X(this.a.getContext());
    }

    @Override // lw5
    public final boolean z() {
        return false;
    }
}

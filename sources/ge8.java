// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ge8 implements hx5 {
    public final /* synthetic */ ef8 a;

    public ge8(ef8 ef8Var) {
        this.a = ef8Var;
    }

    @Override // hx5
    public final void I(tu6 tu6Var, xoc xocVar, boolean z, int i, boolean z2, long j) {
        k5 accountInstance;
        k5 accountInstance2;
        k5 accountInstance3;
        ef8 ef8Var = this.a;
        TL_stories.StoryItem storyItem = ef8Var.p1.a;
        if (storyItem == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        storyItem.dialogId = ef8Var.c1;
        if (tu6Var.b) {
            accountInstance3 = ef8Var.getAccountInstance();
            String str = tu6Var.I;
            qga.a0(tu6Var.x, i, ef8Var.c1, 0L, j, 0L, accountInstance3, null, null, null, null, null, null, xocVar, tu6Var.a, str, null, tu6Var.n, null, storyItem, z, false, tu6Var.M);
        } else if (tu6Var.h != null) {
            accountInstance2 = ef8Var.getAccountInstance();
            qga.Y(accountInstance2, tu6Var.h, tu6Var.c, null, ef8Var.c1, null, null, null, tu6Var.n, tu6Var.r, null, tu6Var.x, null, xocVar, z, i, false, tu6Var.a, null, 0L, j, 0L, null);
        } else if (tu6Var.I != null) {
            accountInstance = ef8Var.getAccountInstance();
            qga.Y(accountInstance, tu6Var.I, tu6Var.c, null, ef8Var.c1, null, null, null, tu6Var.n, tu6Var.r, null, tu6Var.x, null, xocVar, z, i, false, tu6Var.a, null, 0L, j, 0L, null);
        }
        ef8Var.U(j <= 0);
    }

    @Override // hx5
    public final int getClassGuid() {
        return this.a.a2;
    }

    @Override // hx5
    public final View getFragmentView() {
        return this.a;
    }

    @Override // hx5
    public final Activity getParentActivity() {
        return bm.X(this.a.getContext());
    }

    @Override // hx5
    public final boolean z() {
        return false;
    }
}

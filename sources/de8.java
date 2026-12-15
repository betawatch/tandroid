// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class de8 implements fx5 {
    public final /* synthetic */ bf8 a;

    public de8(bf8 bf8Var) {
        this.a = bf8Var;
    }

    @Override // fx5
    public final void I(qu6 qu6Var, qoc qocVar, boolean z, int i, boolean z2, long j) {
        k5 accountInstance;
        k5 accountInstance2;
        k5 accountInstance3;
        bf8 bf8Var = this.a;
        TL_stories.StoryItem storyItem = bf8Var.p1.a;
        if (storyItem == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        storyItem.dialogId = bf8Var.c1;
        if (qu6Var.b) {
            accountInstance3 = bf8Var.getAccountInstance();
            String str = qu6Var.I;
            nga.a0(qu6Var.x, i, bf8Var.c1, 0L, j, 0L, accountInstance3, null, null, null, null, null, null, qocVar, qu6Var.a, str, null, qu6Var.n, null, storyItem, z, false, qu6Var.M);
        } else if (qu6Var.h != null) {
            accountInstance2 = bf8Var.getAccountInstance();
            nga.Y(accountInstance2, qu6Var.h, qu6Var.c, null, bf8Var.c1, null, null, null, qu6Var.n, qu6Var.r, null, qu6Var.x, null, qocVar, z, i, false, qu6Var.a, null, 0L, j, 0L, null);
        } else if (qu6Var.I != null) {
            accountInstance = bf8Var.getAccountInstance();
            nga.Y(accountInstance, qu6Var.I, qu6Var.c, null, bf8Var.c1, null, null, null, qu6Var.n, qu6Var.r, null, qu6Var.x, null, qocVar, z, i, false, qu6Var.a, null, 0L, j, 0L, null);
        }
        bf8Var.U(j <= 0);
    }

    @Override // fx5
    public final int getClassGuid() {
        return this.a.a2;
    }

    @Override // fx5
    public final View getFragmentView() {
        return this.a;
    }

    @Override // fx5
    public final Activity getParentActivity() {
        return bm.X(this.a.getContext());
    }

    @Override // fx5
    public final boolean z() {
        return false;
    }
}

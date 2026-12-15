// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class he8 implements ix5 {
    public final /* synthetic */ ff8 a;

    public he8(ff8 ff8Var) {
        this.a = ff8Var;
    }

    @Override // ix5
    public final void I(uu6 uu6Var, zoc zocVar, boolean z, int i, boolean z2, long j) {
        k5 accountInstance;
        k5 accountInstance2;
        k5 accountInstance3;
        ff8 ff8Var = this.a;
        TL_stories.StoryItem storyItem = ff8Var.p1.a;
        if (storyItem == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        storyItem.dialogId = ff8Var.c1;
        if (uu6Var.b) {
            accountInstance3 = ff8Var.getAccountInstance();
            String str = uu6Var.I;
            rga.a0(uu6Var.x, i, ff8Var.c1, 0L, j, 0L, accountInstance3, null, null, null, null, null, null, zocVar, uu6Var.a, str, null, uu6Var.n, null, storyItem, z, false, uu6Var.M);
        } else if (uu6Var.h != null) {
            accountInstance2 = ff8Var.getAccountInstance();
            rga.Y(accountInstance2, uu6Var.h, uu6Var.c, null, ff8Var.c1, null, null, null, uu6Var.n, uu6Var.r, null, uu6Var.x, null, zocVar, z, i, false, uu6Var.a, null, 0L, j, 0L, null);
        } else if (uu6Var.I != null) {
            accountInstance = ff8Var.getAccountInstance();
            rga.Y(accountInstance, uu6Var.I, uu6Var.c, null, ff8Var.c1, null, null, null, uu6Var.n, uu6Var.r, null, uu6Var.x, null, zocVar, z, i, false, uu6Var.a, null, 0L, j, 0L, null);
        }
        ff8Var.U(j <= 0);
    }

    @Override // ix5
    public final int getClassGuid() {
        return this.a.a2;
    }

    @Override // ix5
    public final View getFragmentView() {
        return this.a;
    }

    @Override // ix5
    public final Activity getParentActivity() {
        return bm.X(this.a.getContext());
    }

    @Override // ix5
    public final boolean z() {
        return false;
    }
}

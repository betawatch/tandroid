// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class oa8 implements su5 {
    public final /* synthetic */ nb8 a;

    public oa8(nb8 nb8Var) {
        this.a = nb8Var;
    }

    @Override // su5
    public final void I(ks6 ks6Var, okc okcVar, boolean z, int i, boolean z2, long j) {
        k5 accountInstance;
        k5 accountInstance2;
        k5 accountInstance3;
        nb8 nb8Var = this.a;
        TL_stories.StoryItem storyItem = nb8Var.I1.a;
        if (storyItem == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        storyItem.dialogId = nb8Var.v1;
        if (ks6Var.b) {
            accountInstance3 = nb8Var.getAccountInstance();
            String str = ks6Var.I;
            cda.a0(ks6Var.x, i, nb8Var.v1, 0L, j, 0L, accountInstance3, null, null, null, null, null, null, okcVar, ks6Var.a, str, null, ks6Var.n, null, storyItem, z, false, ks6Var.M);
        } else if (ks6Var.h != null) {
            accountInstance2 = nb8Var.getAccountInstance();
            cda.Y(accountInstance2, ks6Var.h, ks6Var.c, null, nb8Var.v1, null, null, null, ks6Var.n, ks6Var.r, null, ks6Var.x, null, okcVar, z, i, false, ks6Var.a, null, 0L, j, 0L, null);
        } else if (ks6Var.I != null) {
            accountInstance = nb8Var.getAccountInstance();
            cda.Y(accountInstance, ks6Var.I, ks6Var.c, null, nb8Var.v1, null, null, null, ks6Var.n, ks6Var.r, null, ks6Var.x, null, okcVar, z, i, false, ks6Var.a, null, 0L, j, 0L, null);
        }
        nb8Var.c0(j <= 0);
    }

    @Override // su5
    public final int getClassGuid() {
        return this.a.t2;
    }

    @Override // su5
    public final View getFragmentView() {
        return this.a;
    }

    @Override // su5
    public final Activity getParentActivity() {
        return ol.X(this.a.getContext());
    }

    @Override // su5
    public final boolean y() {
        return false;
    }
}

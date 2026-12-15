// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class je8 implements kx5 {
    public final /* synthetic */ hf8 a;

    public je8(hf8 hf8Var) {
        this.a = hf8Var;
    }

    @Override // kx5
    public final void I(wu6 wu6Var, bpc bpcVar, boolean z, int i, boolean z2, long j) {
        k5 accountInstance;
        k5 accountInstance2;
        k5 accountInstance3;
        hf8 hf8Var = this.a;
        TL_stories.StoryItem storyItem = hf8Var.p1.a;
        if (storyItem == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        storyItem.dialogId = hf8Var.c1;
        if (wu6Var.b) {
            accountInstance3 = hf8Var.getAccountInstance();
            String str = wu6Var.I;
            tga.a0(wu6Var.x, i, hf8Var.c1, 0L, j, 0L, accountInstance3, null, null, null, null, null, null, bpcVar, wu6Var.a, str, null, wu6Var.n, null, storyItem, z, false, wu6Var.M);
        } else if (wu6Var.h != null) {
            accountInstance2 = hf8Var.getAccountInstance();
            tga.Y(accountInstance2, wu6Var.h, wu6Var.c, null, hf8Var.c1, null, null, null, wu6Var.n, wu6Var.r, null, wu6Var.x, null, bpcVar, z, i, false, wu6Var.a, null, 0L, j, 0L, null);
        } else if (wu6Var.I != null) {
            accountInstance = hf8Var.getAccountInstance();
            tga.Y(accountInstance, wu6Var.I, wu6Var.c, null, hf8Var.c1, null, null, null, wu6Var.n, wu6Var.r, null, wu6Var.x, null, bpcVar, z, i, false, wu6Var.a, null, 0L, j, 0L, null);
        }
        hf8Var.U(j <= 0);
    }

    @Override // kx5
    public final int getClassGuid() {
        return this.a.a2;
    }

    @Override // kx5
    public final View getFragmentView() {
        return this.a;
    }

    @Override // kx5
    public final Activity getParentActivity() {
        return bm.X(this.a.getContext());
    }

    @Override // kx5
    public final boolean z() {
        return false;
    }
}

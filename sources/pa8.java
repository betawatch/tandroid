// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class pa8 implements uu5 {
    public final /* synthetic */ ob8 a;

    public pa8(ob8 ob8Var) {
        this.a = ob8Var;
    }

    @Override // uu5
    public final void I(ms6 ms6Var, pkc pkcVar, boolean z, int i, boolean z2, long j) {
        k5 accountInstance;
        k5 accountInstance2;
        k5 accountInstance3;
        ob8 ob8Var = this.a;
        TL_stories.StoryItem storyItem = ob8Var.I1.a;
        if (storyItem == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        storyItem.dialogId = ob8Var.v1;
        if (ms6Var.b) {
            accountInstance3 = ob8Var.getAccountInstance();
            String str = ms6Var.I;
            dda.a0(ms6Var.x, i, ob8Var.v1, 0L, j, 0L, accountInstance3, null, null, null, null, null, null, pkcVar, ms6Var.a, str, null, ms6Var.n, null, storyItem, z, false, ms6Var.M);
        } else if (ms6Var.h != null) {
            accountInstance2 = ob8Var.getAccountInstance();
            dda.Y(accountInstance2, ms6Var.h, ms6Var.c, null, ob8Var.v1, null, null, null, ms6Var.n, ms6Var.r, null, ms6Var.x, null, pkcVar, z, i, false, ms6Var.a, null, 0L, j, 0L, null);
        } else if (ms6Var.I != null) {
            accountInstance = ob8Var.getAccountInstance();
            dda.Y(accountInstance, ms6Var.I, ms6Var.c, null, ob8Var.v1, null, null, null, ms6Var.n, ms6Var.r, null, ms6Var.x, null, pkcVar, z, i, false, ms6Var.a, null, 0L, j, 0L, null);
        }
        ob8Var.c0(j <= 0);
    }

    @Override // uu5
    public final int getClassGuid() {
        return this.a.t2;
    }

    @Override // uu5
    public final View getFragmentView() {
        return this.a;
    }

    @Override // uu5
    public final Activity getParentActivity() {
        return pl.X(this.a.getContext());
    }

    @Override // uu5
    public final boolean y() {
        return false;
    }
}

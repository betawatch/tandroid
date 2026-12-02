// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class pa8 implements tu5 {
    public final /* synthetic */ ob8 a;

    public pa8(ob8 ob8Var) {
        this.a = ob8Var;
    }

    @Override // tu5
    public final void I(ls6 ls6Var, pkc pkcVar, boolean z, int i, boolean z2, long j) {
        k5 accountInstance;
        k5 accountInstance2;
        k5 accountInstance3;
        ob8 ob8Var = this.a;
        TL_stories.StoryItem storyItem = ob8Var.I1.a;
        if (storyItem == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        storyItem.dialogId = ob8Var.v1;
        if (ls6Var.b) {
            accountInstance3 = ob8Var.getAccountInstance();
            String str = ls6Var.I;
            dda.a0(ls6Var.x, i, ob8Var.v1, 0L, j, 0L, accountInstance3, null, null, null, null, null, null, pkcVar, ls6Var.a, str, null, ls6Var.n, null, storyItem, z, false, ls6Var.M);
        } else if (ls6Var.h != null) {
            accountInstance2 = ob8Var.getAccountInstance();
            dda.Y(accountInstance2, ls6Var.h, ls6Var.c, null, ob8Var.v1, null, null, null, ls6Var.n, ls6Var.r, null, ls6Var.x, null, pkcVar, z, i, false, ls6Var.a, null, 0L, j, 0L, null);
        } else if (ls6Var.I != null) {
            accountInstance = ob8Var.getAccountInstance();
            dda.Y(accountInstance, ls6Var.I, ls6Var.c, null, ob8Var.v1, null, null, null, ls6Var.n, ls6Var.r, null, ls6Var.x, null, pkcVar, z, i, false, ls6Var.a, null, 0L, j, 0L, null);
        }
        ob8Var.c0(j <= 0);
    }

    @Override // tu5
    public final int getClassGuid() {
        return this.a.t2;
    }

    @Override // tu5
    public final View getFragmentView() {
        return this.a;
    }

    @Override // tu5
    public final Activity getParentActivity() {
        return ol.X(this.a.getContext());
    }

    @Override // tu5
    public final boolean y() {
        return false;
    }
}

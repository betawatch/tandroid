// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class o78 implements yr5 {
    public final /* synthetic */ m88 a;

    public o78(m88 m88Var) {
        this.a = m88Var;
    }

    @Override // yr5
    public final void F(rp6 rp6Var, fhc fhcVar, boolean z, int i, boolean z2, long j) {
        k5 accountInstance;
        k5 accountInstance2;
        k5 accountInstance3;
        m88 m88Var = this.a;
        TL_stories.StoryItem storyItem = m88Var.y1.a;
        if (storyItem == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        storyItem.dialogId = m88Var.l1;
        if (rp6Var.b) {
            accountInstance3 = m88Var.getAccountInstance();
            String str = rp6Var.I;
            eaa.a0(rp6Var.x, i, m88Var.l1, 0L, j, 0L, accountInstance3, null, null, null, null, null, null, fhcVar, rp6Var.a, str, null, rp6Var.n, null, storyItem, z, false, rp6Var.M);
        } else if (rp6Var.h != null) {
            accountInstance2 = m88Var.getAccountInstance();
            eaa.Y(accountInstance2, rp6Var.h, rp6Var.c, null, m88Var.l1, null, null, null, rp6Var.n, rp6Var.r, null, rp6Var.x, null, fhcVar, z, i, false, rp6Var.a, null, 0L, j, 0L, null);
        } else if (rp6Var.I != null) {
            accountInstance = m88Var.getAccountInstance();
            eaa.Y(accountInstance, rp6Var.I, rp6Var.c, null, m88Var.l1, null, null, null, rp6Var.n, rp6Var.r, null, rp6Var.x, null, fhcVar, z, i, false, rp6Var.a, null, 0L, j, 0L, null);
        }
        m88Var.a0(j <= 0);
    }

    @Override // yr5
    public final int getClassGuid() {
        return this.a.j2;
    }

    @Override // yr5
    public final View getFragmentView() {
        return this.a;
    }

    @Override // yr5
    public final Activity getParentActivity() {
        return gl.X(this.a.getContext());
    }

    @Override // yr5
    public final boolean y() {
        return false;
    }
}

// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class bd8 implements jw5 {
    public final /* synthetic */ zd8 a;

    public bd8(zd8 zd8Var) {
        this.a = zd8Var;
    }

    @Override // jw5
    public final void H(vt6 vt6Var, wmc wmcVar, boolean z, int i, boolean z2, long j) {
        k5 accountInstance;
        k5 accountInstance2;
        k5 accountInstance3;
        zd8 zd8Var = this.a;
        TL_stories.StoryItem storyItem = zd8Var.o1.a;
        if (storyItem == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        storyItem.dialogId = zd8Var.b1;
        if (vt6Var.b) {
            accountInstance3 = zd8Var.getAccountInstance();
            String str = vt6Var.I;
            ifa.a0(vt6Var.x, i, zd8Var.b1, 0L, j, 0L, accountInstance3, null, null, null, null, null, null, wmcVar, vt6Var.a, str, null, vt6Var.n, null, storyItem, z, false, vt6Var.M);
        } else if (vt6Var.h != null) {
            accountInstance2 = zd8Var.getAccountInstance();
            ifa.Y(accountInstance2, vt6Var.h, vt6Var.c, null, zd8Var.b1, null, null, null, vt6Var.n, vt6Var.r, null, vt6Var.x, null, wmcVar, z, i, false, vt6Var.a, null, 0L, j, 0L, null);
        } else if (vt6Var.I != null) {
            accountInstance = zd8Var.getAccountInstance();
            ifa.Y(accountInstance, vt6Var.I, vt6Var.c, null, zd8Var.b1, null, null, null, vt6Var.n, vt6Var.r, null, vt6Var.x, null, wmcVar, z, i, false, vt6Var.a, null, 0L, j, 0L, null);
        }
        zd8Var.U(j <= 0);
    }

    @Override // jw5
    public final int getClassGuid() {
        return this.a.Z1;
    }

    @Override // jw5
    public final View getFragmentView() {
        return this.a;
    }

    @Override // jw5
    public final Activity getParentActivity() {
        return am.X(this.a.getContext());
    }

    @Override // jw5
    public final boolean z() {
        return false;
    }
}

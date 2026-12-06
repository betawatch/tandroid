// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class fc8 implements hv5 {
    public final /* synthetic */ dd8 a;

    public fc8(dd8 dd8Var) {
        this.a = dd8Var;
    }

    @Override // hv5
    public final void H(ct6 ct6Var, lmc lmcVar, boolean z, int i, boolean z2, long j) {
        k5 accountInstance;
        k5 accountInstance2;
        k5 accountInstance3;
        dd8 dd8Var = this.a;
        TL_stories.StoryItem storyItem = dd8Var.o1.a;
        if (storyItem == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        storyItem.dialogId = dd8Var.b1;
        if (ct6Var.b) {
            accountInstance3 = dd8Var.getAccountInstance();
            String str = ct6Var.I;
            vea.a0(ct6Var.x, i, dd8Var.b1, 0L, j, 0L, accountInstance3, null, null, null, null, null, null, lmcVar, ct6Var.a, str, null, ct6Var.n, null, storyItem, z, false, ct6Var.M);
        } else if (ct6Var.h != null) {
            accountInstance2 = dd8Var.getAccountInstance();
            vea.Y(accountInstance2, ct6Var.h, ct6Var.c, null, dd8Var.b1, null, null, null, ct6Var.n, ct6Var.r, null, ct6Var.x, null, lmcVar, z, i, false, ct6Var.a, null, 0L, j, 0L, null);
        } else if (ct6Var.I != null) {
            accountInstance = dd8Var.getAccountInstance();
            vea.Y(accountInstance, ct6Var.I, ct6Var.c, null, dd8Var.b1, null, null, null, ct6Var.n, ct6Var.r, null, ct6Var.x, null, lmcVar, z, i, false, ct6Var.a, null, 0L, j, 0L, null);
        }
        dd8Var.U(j <= 0);
    }

    @Override // hv5
    public final int getClassGuid() {
        return this.a.Z1;
    }

    @Override // hv5
    public final View getFragmentView() {
        return this.a;
    }

    @Override // hv5
    public final Activity getParentActivity() {
        return ul.X(this.a.getContext());
    }

    @Override // hv5
    public final boolean z() {
        return false;
    }
}

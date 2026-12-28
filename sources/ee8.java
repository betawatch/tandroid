// default package

import android.app.Activity;
import android.graphics.Bitmap;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ee8 implements yx5 {
    public final /* synthetic */ bf8 a;

    public ee8(bf8 bf8Var) {
        this.a = bf8Var;
    }

    @Override // yx5
    public final boolean A() {
        return false;
    }

    @Override // yx5
    public final boolean C() {
        return false;
    }

    @Override // yx5
    public final boolean D(int[] iArr) {
        return false;
    }

    @Override // yx5
    public final void M(uu6 uu6Var, daf dafVar, boolean z, int i, boolean z2, long j) {
        j5 accountInstance;
        j5 accountInstance2;
        j5 accountInstance3;
        bf8 bf8Var = this.a;
        TL_stories.StoryItem storyItem = bf8Var.s1.a;
        if (storyItem == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        storyItem.dialogId = bf8Var.f1;
        if (uu6Var.b) {
            accountInstance3 = bf8Var.getAccountInstance();
            String str = uu6Var.I;
            vfa.a0(uu6Var.x, i, bf8Var.f1, 0L, j, 0L, accountInstance3, null, null, null, null, null, null, dafVar, uu6Var.a, str, null, uu6Var.n, null, storyItem, z, false, uu6Var.M);
        } else if (uu6Var.h != null) {
            accountInstance2 = bf8Var.getAccountInstance();
            vfa.Y(accountInstance2, uu6Var.h, uu6Var.c, null, bf8Var.f1, null, null, null, uu6Var.n, uu6Var.r, null, uu6Var.x, null, dafVar, z, i, false, uu6Var.a, null, 0L, j, 0L, null);
        } else if (uu6Var.I != null) {
            accountInstance = bf8Var.getAccountInstance();
            vfa.Y(accountInstance, uu6Var.I, uu6Var.c, null, bf8Var.f1, null, null, null, uu6Var.n, uu6Var.r, null, uu6Var.x, null, dafVar, z, i, false, uu6Var.a, null, 0L, j, 0L, null);
        }
        bf8Var.U(j <= 0);
    }

    @Override // yx5
    public final boolean P() {
        return false;
    }

    @Override // yx5
    public final boolean U(int[] iArr) {
        return false;
    }

    @Override // yx5
    public final void b0(ArrayList arrayList) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Bitmap) obj).recycle();
        }
    }

    @Override // yx5
    public final float g() {
        return 0.0f;
    }

    @Override // yx5
    public final int getClassGuid() {
        return this.a.d2;
    }

    @Override // yx5
    public final View getFragmentView() {
        return this.a;
    }

    @Override // yx5
    public final Activity getParentActivity() {
        return nm.X(this.a.getContext());
    }

    @Override // yx5
    public final void v(Bitmap bitmap) {
    }
}

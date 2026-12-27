// default package

import android.app.Activity;
import android.graphics.Bitmap;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class il8 implements k36 {
    public final /* synthetic */ fm8 a;

    public il8(fm8 fm8Var) {
        this.a = fm8Var;
    }

    @Override // k36
    public final boolean B() {
        return false;
    }

    @Override // k36
    public final boolean C(int[] iArr) {
        return false;
    }

    @Override // k36
    public final void K(f17 f17Var, die dieVar, boolean z, int i, boolean z2, long j) {
        k5 accountInstance;
        k5 accountInstance2;
        k5 accountInstance3;
        fm8 fm8Var = this.a;
        TL_stories.StoryItem storyItem = fm8Var.s1.a;
        if (storyItem == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        storyItem.dialogId = fm8Var.f1;
        if (f17Var.b) {
            accountInstance3 = fm8Var.getAccountInstance();
            String str = f17Var.I;
            xoa.a0(f17Var.x, i, fm8Var.f1, 0L, j, 0L, accountInstance3, null, null, null, null, null, null, dieVar, f17Var.a, str, null, f17Var.n, null, storyItem, z, false, f17Var.M);
        } else if (f17Var.h != null) {
            accountInstance2 = fm8Var.getAccountInstance();
            xoa.Y(accountInstance2, f17Var.h, f17Var.c, null, fm8Var.f1, null, null, null, f17Var.n, f17Var.r, null, f17Var.x, null, dieVar, z, i, false, f17Var.a, null, 0L, j, 0L, null);
        } else if (f17Var.I != null) {
            accountInstance = fm8Var.getAccountInstance();
            xoa.Y(accountInstance, f17Var.I, f17Var.c, null, fm8Var.f1, null, null, null, f17Var.n, f17Var.r, null, f17Var.x, null, dieVar, z, i, false, f17Var.a, null, 0L, j, 0L, null);
        }
        fm8Var.U(j <= 0);
    }

    @Override // k36
    public final boolean N() {
        return false;
    }

    @Override // k36
    public final boolean T(int[] iArr) {
        return false;
    }

    @Override // k36
    public final void Z(ArrayList arrayList) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Bitmap) obj).recycle();
        }
    }

    @Override // k36
    public final float f() {
        return 0.0f;
    }

    @Override // k36
    public final int getClassGuid() {
        return this.a.d2;
    }

    @Override // k36
    public final View getFragmentView() {
        return this.a;
    }

    @Override // k36
    public final Activity getParentActivity() {
        return an.X(this.a.getContext());
    }

    @Override // k36
    public final boolean z() {
        return false;
    }

    @Override // k36
    public final void u(Bitmap bitmap) {
    }
}

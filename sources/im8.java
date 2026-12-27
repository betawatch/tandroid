// default package

import android.app.Activity;
import android.graphics.Bitmap;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class im8 implements m36 {
    public final /* synthetic */ fn8 a;

    public im8(fn8 fn8Var) {
        this.a = fn8Var;
    }

    @Override // m36
    public final boolean B() {
        return false;
    }

    @Override // m36
    public final boolean C(int[] iArr) {
        return false;
    }

    @Override // m36
    public final void K(t17 t17Var, sje sjeVar, boolean z, int i, boolean z2, long j) {
        k5 accountInstance;
        k5 accountInstance2;
        k5 accountInstance3;
        fn8 fn8Var = this.a;
        TL_stories.StoryItem storyItem = fn8Var.s1.a;
        if (storyItem == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        storyItem.dialogId = fn8Var.f1;
        if (t17Var.b) {
            accountInstance3 = fn8Var.getAccountInstance();
            String str = t17Var.I;
            wpa.a0(t17Var.x, i, fn8Var.f1, 0L, j, 0L, accountInstance3, null, null, null, null, null, null, sjeVar, t17Var.a, str, null, t17Var.n, null, storyItem, z, false, t17Var.M);
        } else if (t17Var.h != null) {
            accountInstance2 = fn8Var.getAccountInstance();
            wpa.Y(accountInstance2, t17Var.h, t17Var.c, null, fn8Var.f1, null, null, null, t17Var.n, t17Var.r, null, t17Var.x, null, sjeVar, z, i, false, t17Var.a, null, 0L, j, 0L, null);
        } else if (t17Var.I != null) {
            accountInstance = fn8Var.getAccountInstance();
            wpa.Y(accountInstance, t17Var.I, t17Var.c, null, fn8Var.f1, null, null, null, t17Var.n, t17Var.r, null, t17Var.x, null, sjeVar, z, i, false, t17Var.a, null, 0L, j, 0L, null);
        }
        fn8Var.U(j <= 0);
    }

    @Override // m36
    public final boolean N() {
        return false;
    }

    @Override // m36
    public final boolean T(int[] iArr) {
        return false;
    }

    @Override // m36
    public final void Z(ArrayList arrayList) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Bitmap) obj).recycle();
        }
    }

    @Override // m36
    public final float f() {
        return 0.0f;
    }

    @Override // m36
    public final int getClassGuid() {
        return this.a.d2;
    }

    @Override // m36
    public final View getFragmentView() {
        return this.a;
    }

    @Override // m36
    public final Activity getParentActivity() {
        return an.X(this.a.getContext());
    }

    @Override // m36
    public final boolean z() {
        return false;
    }

    @Override // m36
    public final void u(Bitmap bitmap) {
    }
}

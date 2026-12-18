// default package

import android.app.Activity;
import android.graphics.Bitmap;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class al8 implements n26 {
    public final /* synthetic */ xl8 a;

    public al8(xl8 xl8Var) {
        this.a = xl8Var;
    }

    @Override // n26
    public final boolean B() {
        return false;
    }

    @Override // n26
    public final boolean C(int[] iArr) {
        return false;
    }

    @Override // n26
    public final void K(p07 p07Var, byc bycVar, boolean z, int i, boolean z2, long j) {
        k5 accountInstance;
        k5 accountInstance2;
        k5 accountInstance3;
        xl8 xl8Var = this.a;
        TL_stories.StoryItem storyItem = xl8Var.s1.a;
        if (storyItem == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        storyItem.dialogId = xl8Var.f1;
        if (p07Var.b) {
            accountInstance3 = xl8Var.getAccountInstance();
            String str = p07Var.I;
            noa.a0(p07Var.x, i, xl8Var.f1, 0L, j, 0L, accountInstance3, null, null, null, null, null, null, bycVar, p07Var.a, str, null, p07Var.n, null, storyItem, z, false, p07Var.M);
        } else if (p07Var.h != null) {
            accountInstance2 = xl8Var.getAccountInstance();
            noa.Y(accountInstance2, p07Var.h, p07Var.c, null, xl8Var.f1, null, null, null, p07Var.n, p07Var.r, null, p07Var.x, null, bycVar, z, i, false, p07Var.a, null, 0L, j, 0L, null);
        } else if (p07Var.I != null) {
            accountInstance = xl8Var.getAccountInstance();
            noa.Y(accountInstance, p07Var.I, p07Var.c, null, xl8Var.f1, null, null, null, p07Var.n, p07Var.r, null, p07Var.x, null, bycVar, z, i, false, p07Var.a, null, 0L, j, 0L, null);
        }
        xl8Var.U(j <= 0);
    }

    @Override // n26
    public final boolean O() {
        return false;
    }

    @Override // n26
    public final boolean T(int[] iArr) {
        return false;
    }

    @Override // n26
    public final void Z(ArrayList arrayList) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Bitmap) obj).recycle();
        }
    }

    @Override // n26
    public final float g() {
        return 0.0f;
    }

    @Override // n26
    public final int getClassGuid() {
        return this.a.d2;
    }

    @Override // n26
    public final View getFragmentView() {
        return this.a;
    }

    @Override // n26
    public final Activity getParentActivity() {
        return cm.X(this.a.getContext());
    }

    @Override // n26
    public final boolean z() {
        return false;
    }

    @Override // n26
    public final void u(Bitmap bitmap) {
    }
}

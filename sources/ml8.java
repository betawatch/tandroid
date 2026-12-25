// default package

import android.app.Activity;
import android.graphics.Bitmap;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ml8 implements r36 {
    public final /* synthetic */ jm8 a;

    public ml8(jm8 jm8Var) {
        this.a = jm8Var;
    }

    @Override // r36
    public final boolean A() {
        return false;
    }

    @Override // r36
    public final boolean B() {
        return false;
    }

    @Override // r36
    public final boolean D(int[] iArr) {
        return false;
    }

    @Override // r36
    public final void L(l17 l17Var, bzc bzcVar, boolean z, int i, boolean z2, long j) {
        k5 accountInstance;
        k5 accountInstance2;
        k5 accountInstance3;
        jm8 jm8Var = this.a;
        TL_stories.StoryItem storyItem = jm8Var.s1.a;
        if (storyItem == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        storyItem.dialogId = jm8Var.f1;
        if (l17Var.b) {
            accountInstance3 = jm8Var.getAccountInstance();
            String str = l17Var.I;
            epa.a0(l17Var.x, i, jm8Var.f1, 0L, j, 0L, accountInstance3, null, null, null, null, null, null, bzcVar, l17Var.a, str, null, l17Var.n, null, storyItem, z, false, l17Var.M);
        } else if (l17Var.h != null) {
            accountInstance2 = jm8Var.getAccountInstance();
            epa.Y(accountInstance2, l17Var.h, l17Var.c, null, jm8Var.f1, null, null, null, l17Var.n, l17Var.r, null, l17Var.x, null, bzcVar, z, i, false, l17Var.a, null, 0L, j, 0L, null);
        } else if (l17Var.I != null) {
            accountInstance = jm8Var.getAccountInstance();
            epa.Y(accountInstance, l17Var.I, l17Var.c, null, jm8Var.f1, null, null, null, l17Var.n, l17Var.r, null, l17Var.x, null, bzcVar, z, i, false, l17Var.a, null, 0L, j, 0L, null);
        }
        jm8Var.U(j <= 0);
    }

    @Override // r36
    public final boolean O() {
        return false;
    }

    @Override // r36
    public final boolean T(int[] iArr) {
        return false;
    }

    @Override // r36
    public final void Z(ArrayList arrayList) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Bitmap) obj).recycle();
        }
    }

    @Override // r36
    public final float g() {
        return 0.0f;
    }

    @Override // r36
    public final int getClassGuid() {
        return this.a.d2;
    }

    @Override // r36
    public final View getFragmentView() {
        return this.a;
    }

    @Override // r36
    public final Activity getParentActivity() {
        return cn.X(this.a.getContext());
    }

    @Override // r36
    public final void u(Bitmap bitmap) {
    }
}

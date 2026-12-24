// default package

import android.app.Activity;
import android.graphics.Bitmap;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class mm8 implements u36 {
    public final /* synthetic */ jn8 a;

    public mm8(jn8 jn8Var) {
        this.a = jn8Var;
    }

    @Override // u36
    public final boolean A() {
        return false;
    }

    @Override // u36
    public final boolean B() {
        return false;
    }

    @Override // u36
    public final boolean D(int[] iArr) {
        return false;
    }

    @Override // u36
    public final void L(a27 a27Var, n0d n0dVar, boolean z, int i, boolean z2, long j) {
        k5 accountInstance;
        k5 accountInstance2;
        k5 accountInstance3;
        jn8 jn8Var = this.a;
        TL_stories.StoryItem storyItem = jn8Var.s1.a;
        if (storyItem == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        storyItem.dialogId = jn8Var.f1;
        if (a27Var.b) {
            accountInstance3 = jn8Var.getAccountInstance();
            String str = a27Var.I;
            eqa.a0(a27Var.x, i, jn8Var.f1, 0L, j, 0L, accountInstance3, null, null, null, null, null, null, n0dVar, a27Var.a, str, null, a27Var.n, null, storyItem, z, false, a27Var.M);
        } else if (a27Var.h != null) {
            accountInstance2 = jn8Var.getAccountInstance();
            eqa.Y(accountInstance2, a27Var.h, a27Var.c, null, jn8Var.f1, null, null, null, a27Var.n, a27Var.r, null, a27Var.x, null, n0dVar, z, i, false, a27Var.a, null, 0L, j, 0L, null);
        } else if (a27Var.I != null) {
            accountInstance = jn8Var.getAccountInstance();
            eqa.Y(accountInstance, a27Var.I, a27Var.c, null, jn8Var.f1, null, null, null, a27Var.n, a27Var.r, null, a27Var.x, null, n0dVar, z, i, false, a27Var.a, null, 0L, j, 0L, null);
        }
        jn8Var.U(j <= 0);
    }

    @Override // u36
    public final boolean O() {
        return false;
    }

    @Override // u36
    public final boolean T(int[] iArr) {
        return false;
    }

    @Override // u36
    public final void Z(ArrayList arrayList) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Bitmap) obj).recycle();
        }
    }

    @Override // u36
    public final float g() {
        return 0.0f;
    }

    @Override // u36
    public final int getClassGuid() {
        return this.a.d2;
    }

    @Override // u36
    public final View getFragmentView() {
        return this.a;
    }

    @Override // u36
    public final Activity getParentActivity() {
        return cn.X(this.a.getContext());
    }

    @Override // u36
    public final void u(Bitmap bitmap) {
    }
}

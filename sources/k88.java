// default package

import android.app.Activity;
import android.graphics.Bitmap;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class k88 implements qs5 {
    public final /* synthetic */ f98 a;

    public k88(f98 f98Var) {
        this.a = f98Var;
    }

    @Override // qs5
    public final boolean B() {
        return false;
    }

    @Override // qs5
    public final boolean C(int[] iArr) {
        return false;
    }

    @Override // qs5
    public final void L(vp6 vp6Var, bmf bmfVar, boolean z, int i, boolean z2, long j) {
        l5 accountInstance;
        l5 accountInstance2;
        l5 accountInstance3;
        f98 f98Var = this.a;
        i0d i0dVar = f98Var.s1.a;
        if (i0dVar == null || (i0dVar instanceof m0d)) {
            return;
        }
        i0dVar.dialogId = f98Var.f1;
        if (vp6Var.b) {
            accountInstance3 = f98Var.getAccountInstance();
            String str = vp6Var.I;
            u6a.a0(vp6Var.x, i, f98Var.f1, 0L, j, 0L, accountInstance3, null, null, null, null, null, null, i0dVar, bmfVar, vp6Var.a, str, null, vp6Var.n, null, z, false, vp6Var.M);
        } else if (vp6Var.h != null) {
            accountInstance2 = f98Var.getAccountInstance();
            u6a.Y(accountInstance2, vp6Var.h, vp6Var.c, null, f98Var.f1, null, null, null, vp6Var.n, vp6Var.r, null, vp6Var.x, null, bmfVar, z, i, false, vp6Var.a, null, 0L, j, 0L, null);
        } else if (vp6Var.I != null) {
            accountInstance = f98Var.getAccountInstance();
            u6a.Y(accountInstance, vp6Var.I, vp6Var.c, null, f98Var.f1, null, null, null, vp6Var.n, vp6Var.r, null, vp6Var.x, null, bmfVar, z, i, false, vp6Var.a, null, 0L, j, 0L, null);
        }
        f98Var.U(j <= 0);
    }

    @Override // qs5
    public final boolean O() {
        return false;
    }

    @Override // qs5
    public final boolean U(int[] iArr) {
        return false;
    }

    @Override // qs5
    public final void a0(ArrayList arrayList) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Bitmap) obj).recycle();
        }
    }

    @Override // qs5
    public final float c() {
        return 0.0f;
    }

    @Override // qs5
    public final int getClassGuid() {
        return this.a.d2;
    }

    @Override // qs5
    public final View getFragmentView() {
        return this.a;
    }

    @Override // qs5
    public final Activity getParentActivity() {
        return pm.X(this.a.getContext());
    }

    @Override // qs5
    public final boolean z() {
        return false;
    }

    @Override // qs5
    public final void u(Bitmap bitmap) {
    }
}

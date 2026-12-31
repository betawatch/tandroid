// default package

import android.app.Activity;
import android.graphics.Bitmap;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ab8 implements pu5 {
    public final /* synthetic */ xb8 a;

    public ab8(xb8 xb8Var) {
        this.a = xb8Var;
    }

    @Override // pu5
    public final boolean B() {
        return false;
    }

    @Override // pu5
    public final boolean C(int[] iArr) {
        return false;
    }

    @Override // pu5
    public final void L(ds6 ds6Var, bmf bmfVar, boolean z, int i, boolean z2, long j) {
        l5 accountInstance;
        l5 accountInstance2;
        l5 accountInstance3;
        xb8 xb8Var = this.a;
        e0d e0dVar = xb8Var.s1.a;
        if (e0dVar == null || (e0dVar instanceof h0d)) {
            return;
        }
        e0dVar.dialogId = xb8Var.f1;
        if (ds6Var.b) {
            accountInstance3 = xb8Var.getAccountInstance();
            String str = ds6Var.I;
            hba.a0(ds6Var.x, i, xb8Var.f1, 0L, j, 0L, accountInstance3, null, null, null, null, null, null, e0dVar, bmfVar, ds6Var.a, str, null, ds6Var.n, null, z, false, ds6Var.M);
        } else if (ds6Var.h != null) {
            accountInstance2 = xb8Var.getAccountInstance();
            hba.Y(accountInstance2, ds6Var.h, ds6Var.c, null, xb8Var.f1, null, null, null, ds6Var.n, ds6Var.r, null, ds6Var.x, null, bmfVar, z, i, false, ds6Var.a, null, 0L, j, 0L, null);
        } else if (ds6Var.I != null) {
            accountInstance = xb8Var.getAccountInstance();
            hba.Y(accountInstance, ds6Var.I, ds6Var.c, null, xb8Var.f1, null, null, null, ds6Var.n, ds6Var.r, null, ds6Var.x, null, bmfVar, z, i, false, ds6Var.a, null, 0L, j, 0L, null);
        }
        xb8Var.U(j <= 0);
    }

    @Override // pu5
    public final boolean N() {
        return false;
    }

    @Override // pu5
    public final boolean U(int[] iArr) {
        return false;
    }

    @Override // pu5
    public final void a0(ArrayList arrayList) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Bitmap) obj).recycle();
        }
    }

    @Override // pu5
    public final float d() {
        return 0.0f;
    }

    @Override // pu5
    public final int getClassGuid() {
        return this.a.d2;
    }

    @Override // pu5
    public final View getFragmentView() {
        return this.a;
    }

    @Override // pu5
    public final Activity getParentActivity() {
        return pm.X(this.a.getContext());
    }

    @Override // pu5
    public final boolean z() {
        return false;
    }

    @Override // pu5
    public final void u(Bitmap bitmap) {
    }
}

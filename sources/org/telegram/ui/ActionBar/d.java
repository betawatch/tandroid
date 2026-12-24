package org.telegram.ui.ActionBar;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class d extends i01 {
    public final /* synthetic */ wi0 k1;
    public final /* synthetic */ boolean l1;
    public final /* synthetic */ e m1;
    public final /* synthetic */ hx5[] n1;
    public final /* synthetic */ i01[] o1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Activity activity, h8c h8cVar, wi0 wi0Var, boolean z, e eVar, hx5[] hx5VarArr, i01[] i01VarArr) {
        super(1, h8cVar, (Context) activity, true);
        this.k1 = wi0Var;
        this.l1 = z;
        this.m1 = eVar;
        this.n1 = hx5VarArr;
        this.o1 = i01VarArr;
        boolean z2 = wi0Var != null && wi0Var.e;
        this.w = z2;
        this.x = z && !z2;
        this.I = z && !z2;
        this.h = (z2 || z) ? false : true;
        if (!z && eVar.useSimpleActionBar()) {
            this.d0 = l8c.U6;
        }
        hx5VarArr[0].setFragmentStack(new ArrayList());
        ((ActionBarLayout) hx5VarArr[0]).b(-1, eVar);
        ((ActionBarLayout) hx5VarArr[0]).e0();
        ViewGroup view = hx5VarArr[0].getView();
        int i = this.v0;
        view.setPadding(i, 0, i, 0);
        this.b = hx5VarArr[0].getView();
        this.x0 = false;
        setOnDismissListener(new ch(eVar, wi0Var, (byte) 3));
    }

    @Override // i01
    public final boolean A() {
        return false;
    }

    @Override // i01
    public final boolean C(MotionEvent motionEvent) {
        hx5[] hx5VarArr;
        hx5 hx5Var;
        wi0 wi0Var = this.k1;
        if (wi0Var != null && wi0Var.a && (hx5Var = (hx5VarArr = this.n1)[0]) != null && hx5Var.getFragmentStack().size() <= 1) {
            if (hx5VarArr[0].getFragmentStack().size() == 1) {
                e eVar = (e) hx5VarArr[0].getFragmentStack().get(0);
                if (eVar.isSwipeBackEnabled(motionEvent)) {
                    View fragmentView = eVar.getFragmentView();
                    if (motionEvent != null && (fragmentView instanceof ViewGroup) && fragmentView.isAttachedToWindow()) {
                        fragmentView.getLocationOnScreen(new int[2]);
                        if (ActionBarLayout.s((ViewGroup) fragmentView, motionEvent.getRawX() - r1[0], motionEvent.getRawY() - r1[1]) == null) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // i01, android.app.Dialog, android.content.DialogInterface, vi0
    public final void dismiss() {
        wi0 wi0Var;
        Runnable runnable;
        if (!this.L && (wi0Var = this.k1) != null && (runnable = wi0Var.d) != null) {
            runnable.run();
        }
        super.dismiss();
        ArrayList arrayList = LaunchActivity.O1.T;
        hx5[] hx5VarArr = this.n1;
        arrayList.remove(hx5VarArr[0]);
        hx5VarArr[0] = null;
    }

    @Override // i01
    public final void h0() {
        ViewGroup viewGroup;
        WindowInsets windowInsets = this.f;
        hx5[] hx5VarArr = this.n1;
        boolean z = this.l1;
        if (z && hx5VarArr[0] != null && windowInsets != null) {
            b36 J0 = cn.J0(rqd.h(null, windowInsets), false);
            b36 b = b36.b(0, J0.b, 0, windowInsets.getSystemWindowInsetBottom() > cn.M(10.0f) + cn.n ? 0 : J0.d);
            ViewGroup view = hx5VarArr[0].getView();
            int i = Build.VERSION.SDK_INT;
            hqd gqdVar = i >= 34 ? new gqd() : i >= 30 ? new fqd() : i >= 29 ? new eqd() : new dqd();
            gqdVar.c(519, b);
            gqdVar.d(519, b);
            m4d.b(view, gqdVar.b());
        }
        hx5 hx5Var = hx5VarArr[0];
        if (hx5Var != null) {
            for (e eVar : hx5Var.getFragmentStack()) {
                if (eVar.getFragmentView() != null) {
                    if (!z) {
                        viewGroup = eVar.listViewForSimpleGlass;
                        if (viewGroup != null) {
                            int i2 = Build.VERSION.SDK_INT;
                            hqd gqdVar2 = i2 >= 34 ? new gqd() : i2 >= 30 ? new fqd() : i2 >= 29 ? new eqd() : new dqd();
                            gqdVar2.c(519, b36.b(0, (int) (this.i0 * 1.0f), 0, this.w ? J() : 0));
                            eVar.onInsetsInternal(eVar.getFragmentView(), gqdVar2.b());
                        }
                    }
                    eVar.getFragmentView().requestLayout();
                }
            }
        }
    }

    @Override // i01
    public final void i0() {
        Runnable runnable;
        this.m1.onTransitionAnimationEnd(true, false);
        wi0 wi0Var = this.k1;
        if (wi0Var == null || (runnable = wi0Var.c) == null) {
            return;
        }
        runnable.run();
    }

    @Override // i01, android.app.Dialog
    public final void onBackPressed() {
        hx5[] hx5VarArr = this.n1;
        hx5 hx5Var = hx5VarArr[0];
        if (hx5Var != null && hx5Var.getFragmentStack().size() > 1) {
            ((ActionBarLayout) hx5VarArr[0]).F();
            return;
        }
        hx5 hx5Var2 = hx5VarArr[0];
        if (hx5Var2 != null && !hx5Var2.getFragmentStack().isEmpty()) {
            e eVar = (e) hx5VarArr[0].getFragmentStack().get(0);
            if (eVar.closeOpenMenuOverlay(true)) {
                return;
            }
            v4b v4bVar = eVar.simpleActionBar;
            if ((v4bVar != null && v4bVar.R()) || !eVar.onBackPressed(true)) {
                return;
            }
        }
        super.onBackPressed();
    }

    @Override // i01, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        hx5 hx5Var = this.n1[0];
        i01[] i01VarArr = this.o1;
        hx5Var.setWindow(i01VarArr[0].getWindow());
        boolean z = this.l1;
        wi0 wi0Var = this.k1;
        e eVar = this.m1;
        if (z && (wi0Var == null || !wi0Var.e)) {
            cn.m3(i01VarArr[0], cn.B(eVar.getNavigationBarColor()) >= 0.721f);
        } else if (wi0Var == null || !wi0Var.e) {
            H(eVar.useSimpleActionBar() ? l8c.U6 : l8c.c5);
        } else {
            cn.m3(i01VarArr[0], true);
        }
        cn.p3(this, eVar.isLightStatusBar());
        eVar.onBottomSheetCreated();
    }
}

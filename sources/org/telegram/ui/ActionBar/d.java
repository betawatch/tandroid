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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class d extends ry0 {
    public final /* synthetic */ kh0 h1;
    public final /* synthetic */ boolean i1;
    public final /* synthetic */ e j1;
    public final /* synthetic */ tr5[] k1;
    public final /* synthetic */ ry0[] l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Activity activity, k0c k0cVar, kh0 kh0Var, boolean z, e eVar, tr5[] tr5VarArr, ry0[] ry0VarArr) {
        super(1, k0cVar, (Context) activity, true);
        this.h1 = kh0Var;
        this.i1 = z;
        this.j1 = eVar;
        this.k1 = tr5VarArr;
        this.l1 = ry0VarArr;
        boolean z2 = kh0Var != null && kh0Var.e;
        this.w = z2;
        this.x = z && !z2;
        this.F = z && !z2;
        this.h = (z2 || z) ? false : true;
        if (!z && eVar.useSimpleActionBar()) {
            this.a0 = p0c.U6;
        }
        tr5VarArr[0].setFragmentStack(new ArrayList());
        ((ActionBarLayout) tr5VarArr[0]).b(-1, eVar);
        ((ActionBarLayout) tr5VarArr[0]).d0();
        ViewGroup view = tr5VarArr[0].getView();
        int i = this.s0;
        view.setPadding(i, 0, i, 0);
        this.b = tr5VarArr[0].getView();
        this.u0 = false;
        setOnDismissListener(new bg(eVar, kh0Var, (byte) 3));
    }

    @Override // ry0
    public final boolean A() {
        return false;
    }

    @Override // ry0
    public final boolean D(MotionEvent motionEvent) {
        tr5[] tr5VarArr;
        tr5 tr5Var;
        kh0 kh0Var = this.h1;
        if (kh0Var != null && kh0Var.a && (tr5Var = (tr5VarArr = this.k1)[0]) != null && tr5Var.getFragmentStack().size() <= 1) {
            if (tr5VarArr[0].getFragmentStack().size() == 1) {
                e eVar = (e) tr5VarArr[0].getFragmentStack().get(0);
                if (eVar.isSwipeBackEnabled(motionEvent)) {
                    View fragmentView = eVar.getFragmentView();
                    if (motionEvent != null && (fragmentView instanceof ViewGroup) && fragmentView.isAttachedToWindow()) {
                        fragmentView.getLocationOnScreen(new int[2]);
                        if (ActionBarLayout.r((ViewGroup) fragmentView, motionEvent.getRawX() - r1[0], motionEvent.getRawY() - r1[1]) == null) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // ry0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        kh0 kh0Var;
        Runnable runnable;
        if (!this.I && (kh0Var = this.h1) != null && (runnable = kh0Var.d) != null) {
            runnable.run();
        }
        super.dismiss();
        ArrayList arrayList = LaunchActivity.L1.Q;
        tr5[] tr5VarArr = this.k1;
        arrayList.remove(tr5VarArr[0]);
        tr5VarArr[0] = null;
    }

    @Override // ry0
    public final void h0() {
        ViewGroup viewGroup;
        WindowInsets windowInsets = this.f;
        tr5[] tr5VarArr = this.k1;
        boolean z = this.i1;
        if (z && tr5VarArr[0] != null && windowInsets != null) {
            hx5 J0 = bm.J0(bhd.h(null, windowInsets), false);
            hx5 b = hx5.b(0, J0.b, 0, windowInsets.getSystemWindowInsetBottom() > bm.M(10.0f) + bm.n ? 0 : J0.d);
            ViewGroup view = tr5VarArr[0].getView();
            int i = Build.VERSION.SDK_INT;
            rgd qgdVar = i >= 34 ? new qgd() : i >= 30 ? new pgd() : i >= 29 ? new ogd() : new ngd();
            qgdVar.c(519, b);
            qgdVar.d(519, b);
            cvc.b(view, qgdVar.b());
        }
        tr5 tr5Var = tr5VarArr[0];
        if (tr5Var != null) {
            for (e eVar : tr5Var.getFragmentStack()) {
                if (eVar.getFragmentView() != null) {
                    if (!z) {
                        viewGroup = eVar.listViewForSimpleGlass;
                        if (viewGroup != null) {
                            int i2 = Build.VERSION.SDK_INT;
                            rgd qgdVar2 = i2 >= 34 ? new qgd() : i2 >= 30 ? new pgd() : i2 >= 29 ? new ogd() : new ngd();
                            qgdVar2.c(519, hx5.b(0, (int) (this.f0 * 1.0f), 0, this.w ? J() : 0));
                            eVar.onInsetsInternal(eVar.getFragmentView(), qgdVar2.b());
                        }
                    }
                    eVar.getFragmentView().requestLayout();
                }
            }
        }
    }

    @Override // ry0
    public final void i0() {
        Runnable runnable;
        this.j1.onTransitionAnimationEnd(true, false);
        kh0 kh0Var = this.h1;
        if (kh0Var == null || (runnable = kh0Var.c) == null) {
            return;
        }
        runnable.run();
    }

    @Override // ry0, android.app.Dialog
    public final void onBackPressed() {
        tr5[] tr5VarArr = this.k1;
        tr5 tr5Var = tr5VarArr[0];
        if (tr5Var != null && tr5Var.getFragmentStack().size() > 1) {
            ((ActionBarLayout) tr5VarArr[0]).F();
            return;
        }
        tr5 tr5Var2 = tr5VarArr[0];
        if (tr5Var2 != null && !tr5Var2.getFragmentStack().isEmpty()) {
            e eVar = (e) tr5VarArr[0].getFragmentStack().get(0);
            if (eVar.closeOpenMenuOverlay(true)) {
                return;
            }
            dxa dxaVar = eVar.simpleActionBar;
            if ((dxaVar != null && dxaVar.Q()) || !eVar.onBackPressed(true)) {
                return;
            }
        }
        super.onBackPressed();
    }

    @Override // ry0, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        tr5 tr5Var = this.k1[0];
        ry0[] ry0VarArr = this.l1;
        tr5Var.setWindow(ry0VarArr[0].getWindow());
        boolean z = this.i1;
        kh0 kh0Var = this.h1;
        e eVar = this.j1;
        if (z && (kh0Var == null || !kh0Var.e)) {
            bm.m3(ry0VarArr[0], bm.B(eVar.getNavigationBarColor()) >= 0.721f);
        } else if (kh0Var == null || !kh0Var.e) {
            H(eVar.useSimpleActionBar() ? p0c.U6 : p0c.c5);
        } else {
            bm.m3(ry0VarArr[0], true);
        }
        bm.p3(this, eVar.isLightStatusBar());
        eVar.onBottomSheetCreated();
    }
}

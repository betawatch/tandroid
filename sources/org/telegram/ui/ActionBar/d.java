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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class d extends sy0 {
    public final /* synthetic */ uh0 k1;
    public final /* synthetic */ boolean l1;
    public final /* synthetic */ e m1;
    public final /* synthetic */ fo5[] n1;
    public final /* synthetic */ sy0[] o1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Activity activity, wue wueVar, uh0 uh0Var, boolean z, e eVar, fo5[] fo5VarArr, sy0[] sy0VarArr) {
        super(1, wueVar, (Context) activity, true);
        this.k1 = uh0Var;
        this.l1 = z;
        this.m1 = eVar;
        this.n1 = fo5VarArr;
        this.o1 = sy0VarArr;
        boolean z2 = uh0Var != null && uh0Var.e;
        this.w = z2;
        this.x = z && !z2;
        this.I = z && !z2;
        this.h = (z2 || z) ? false : true;
        if (!z && eVar.useSimpleActionBar()) {
            this.d0 = ave.U6;
        }
        fo5VarArr[0].setFragmentStack(new ArrayList());
        ((ActionBarLayout) fo5VarArr[0]).b(-1, eVar);
        ((ActionBarLayout) fo5VarArr[0]).e0();
        ViewGroup view = fo5VarArr[0].getView();
        int i = this.v0;
        view.setPadding(i, 0, i, 0);
        this.b = fo5VarArr[0].getView();
        this.x0 = false;
        setOnDismissListener(new ah(eVar, uh0Var, (byte) 3));
    }

    @Override // sy0
    public final boolean B(MotionEvent motionEvent) {
        fo5[] fo5VarArr;
        fo5 fo5Var;
        uh0 uh0Var = this.k1;
        if (uh0Var != null && uh0Var.a && (fo5Var = (fo5VarArr = this.n1)[0]) != null && fo5Var.getFragmentStack().size() <= 1) {
            if (fo5VarArr[0].getFragmentStack().size() == 1) {
                e eVar = (e) fo5VarArr[0].getFragmentStack().get(0);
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

    @Override // sy0, android.app.Dialog, android.content.DialogInterface, th0
    public final void dismiss() {
        uh0 uh0Var;
        Runnable runnable;
        if (!this.L && (uh0Var = this.k1) != null && (runnable = uh0Var.d) != null) {
            runnable.run();
        }
        super.dismiss();
        ArrayList arrayList = LaunchActivity.N1.T;
        fo5[] fo5VarArr = this.n1;
        arrayList.remove(fo5VarArr[0]);
        fo5VarArr[0] = null;
    }

    @Override // sy0
    public final void h0() {
        ViewGroup viewGroup;
        WindowInsets windowInsets = this.f;
        fo5[] fo5VarArr = this.n1;
        boolean z = this.l1;
        if (z && fo5VarArr[0] != null && windowInsets != null) {
            ut5 J0 = pm.J0(qbg.h(null, windowInsets), false);
            ut5 b = ut5.b(0, J0.b, 0, windowInsets.getSystemWindowInsetBottom() > pm.M(10.0f) + pm.n ? 0 : J0.d);
            ViewGroup view = fo5VarArr[0].getView();
            int i = Build.VERSION.SDK_INT;
            gbg fbgVar = i >= 34 ? new fbg() : i >= 30 ? new ebg() : i >= 29 ? new dbg() : new cbg();
            fbgVar.c(519, b);
            fbgVar.d(519, b);
            fqf.b(view, fbgVar.b());
        }
        fo5 fo5Var = fo5VarArr[0];
        if (fo5Var != null) {
            for (e eVar : fo5Var.getFragmentStack()) {
                if (eVar.getFragmentView() != null) {
                    if (!z) {
                        viewGroup = eVar.listViewForSimpleGlass;
                        if (viewGroup != null) {
                            int i2 = Build.VERSION.SDK_INT;
                            gbg fbgVar2 = i2 >= 34 ? new fbg() : i2 >= 30 ? new ebg() : i2 >= 29 ? new dbg() : new cbg();
                            fbgVar2.c(519, ut5.b(0, (int) (this.i0 * 1.0f), 0, this.w ? I() : 0));
                            eVar.onInsetsInternal(eVar.getFragmentView(), fbgVar2.b());
                        }
                    }
                    eVar.getFragmentView().requestLayout();
                }
            }
        }
    }

    @Override // sy0
    public final void i0() {
        Runnable runnable;
        this.m1.onTransitionAnimationEnd(true, false);
        uh0 uh0Var = this.k1;
        if (uh0Var == null || (runnable = uh0Var.c) == null) {
            return;
        }
        runnable.run();
    }

    @Override // sy0, android.app.Dialog
    public final void onBackPressed() {
        fo5[] fo5VarArr = this.n1;
        fo5 fo5Var = fo5VarArr[0];
        if (fo5Var != null && fo5Var.getFragmentStack().size() > 1) {
            ((ActionBarLayout) fo5VarArr[0]).F();
            return;
        }
        fo5 fo5Var2 = fo5VarArr[0];
        if (fo5Var2 != null && !fo5Var2.getFragmentStack().isEmpty()) {
            e eVar = (e) fo5VarArr[0].getFragmentStack().get(0);
            if (eVar.closeOpenMenuOverlay(true)) {
                return;
            }
            poa poaVar = eVar.simpleActionBar;
            if ((poaVar != null && poaVar.S()) || !eVar.onBackPressed(true)) {
                return;
            }
        }
        super.onBackPressed();
    }

    @Override // sy0, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        fo5 fo5Var = this.n1[0];
        sy0[] sy0VarArr = this.o1;
        fo5Var.setWindow(sy0VarArr[0].getWindow());
        boolean z = this.l1;
        uh0 uh0Var = this.k1;
        e eVar = this.m1;
        if (z && (uh0Var == null || !uh0Var.e)) {
            pm.n3(sy0VarArr[0], pm.B(eVar.getNavigationBarColor()) >= 0.721f);
        } else if (uh0Var == null || !uh0Var.e) {
            F(eVar.useSimpleActionBar() ? ave.U6 : ave.c5);
        } else {
            pm.n3(sy0VarArr[0], true);
        }
        pm.q3(this, eVar.isLightStatusBar());
        eVar.onBottomSheetCreated();
    }

    @Override // sy0
    public final boolean z() {
        return false;
    }
}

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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class d extends vy0 {
    public final /* synthetic */ kh0 h1;
    public final /* synthetic */ boolean i1;
    public final /* synthetic */ e j1;
    public final /* synthetic */ gr5[] k1;
    public final /* synthetic */ vy0[] l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Activity activity, ayb aybVar, kh0 kh0Var, boolean z, e eVar, gr5[] gr5VarArr, vy0[] vy0VarArr) {
        super(1, aybVar, (Context) activity, true);
        this.h1 = kh0Var;
        this.i1 = z;
        this.j1 = eVar;
        this.k1 = gr5VarArr;
        this.l1 = vy0VarArr;
        boolean z2 = kh0Var != null && kh0Var.e;
        this.w = z2;
        this.x = z && !z2;
        this.F = z && !z2;
        this.h = (z2 || z) ? false : true;
        if (!z && eVar.useSimpleActionBar()) {
            this.a0 = eyb.U6;
        }
        gr5VarArr[0].setFragmentStack(new ArrayList());
        ((ActionBarLayout) gr5VarArr[0]).b(-1, eVar);
        ((ActionBarLayout) gr5VarArr[0]).d0();
        ViewGroup view = gr5VarArr[0].getView();
        int i = this.s0;
        view.setPadding(i, 0, i, 0);
        this.b = gr5VarArr[0].getView();
        this.u0 = false;
        setOnDismissListener(new bg(eVar, kh0Var, (byte) 3));
    }

    @Override // vy0
    public final boolean A() {
        return false;
    }

    @Override // vy0
    public final boolean D(MotionEvent motionEvent) {
        gr5[] gr5VarArr;
        gr5 gr5Var;
        kh0 kh0Var = this.h1;
        if (kh0Var != null && kh0Var.a && (gr5Var = (gr5VarArr = this.k1)[0]) != null && gr5Var.getFragmentStack().size() <= 1) {
            if (gr5VarArr[0].getFragmentStack().size() == 1) {
                e eVar = (e) gr5VarArr[0].getFragmentStack().get(0);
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

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        kh0 kh0Var;
        Runnable runnable;
        if (!this.I && (kh0Var = this.h1) != null && (runnable = kh0Var.d) != null) {
            runnable.run();
        }
        super.dismiss();
        ArrayList arrayList = LaunchActivity.I1.Q;
        gr5[] gr5VarArr = this.k1;
        arrayList.remove(gr5VarArr[0]);
        gr5VarArr[0] = null;
    }

    @Override // vy0
    public final void h0() {
        ViewGroup viewGroup;
        WindowInsets windowInsets = this.f;
        gr5[] gr5VarArr = this.k1;
        boolean z = this.i1;
        if (z && gr5VarArr[0] != null && windowInsets != null) {
            vw5 I0 = bm.I0(pdd.h(null, windowInsets), false);
            vw5 b = vw5.b(0, I0.b, 0, windowInsets.getSystemWindowInsetBottom() > bm.M(10.0f) + bm.n ? 0 : I0.d);
            ViewGroup view = gr5VarArr[0].getView();
            int i = Build.VERSION.SDK_INT;
            fdd eddVar = i >= 34 ? new edd() : i >= 30 ? new ddd() : i >= 29 ? new cdd() : new bdd();
            eddVar.c(519, b);
            eddVar.d(519, b);
            trc.b(view, eddVar.b());
        }
        gr5 gr5Var = gr5VarArr[0];
        if (gr5Var != null) {
            for (e eVar : gr5Var.getFragmentStack()) {
                if (eVar.getFragmentView() != null) {
                    if (!z) {
                        viewGroup = eVar.listViewForSimpleGlass;
                        if (viewGroup != null) {
                            int i2 = Build.VERSION.SDK_INT;
                            fdd eddVar2 = i2 >= 34 ? new edd() : i2 >= 30 ? new ddd() : i2 >= 29 ? new cdd() : new bdd();
                            eddVar2.c(519, vw5.b(0, (int) (this.f0 * 1.0f), 0, this.w ? K() : 0));
                            eVar.onInsetsInternal(eVar.getFragmentView(), eddVar2.b());
                        }
                    }
                    eVar.getFragmentView().requestLayout();
                }
            }
        }
    }

    @Override // vy0
    public final void i0() {
        Runnable runnable;
        this.j1.onTransitionAnimationEnd(true, false);
        kh0 kh0Var = this.h1;
        if (kh0Var == null || (runnable = kh0Var.c) == null) {
            return;
        }
        runnable.run();
    }

    @Override // vy0, android.app.Dialog
    public final void onBackPressed() {
        gr5[] gr5VarArr = this.k1;
        gr5 gr5Var = gr5VarArr[0];
        if (gr5Var != null && gr5Var.getFragmentStack().size() > 1) {
            ((ActionBarLayout) gr5VarArr[0]).E();
            return;
        }
        gr5 gr5Var2 = gr5VarArr[0];
        if (gr5Var2 != null && !gr5Var2.getFragmentStack().isEmpty()) {
            e eVar = (e) gr5VarArr[0].getFragmentStack().get(0);
            if (eVar.closeOpenMenuOverlay(true)) {
                return;
            }
            cva cvaVar = eVar.simpleActionBar;
            if ((cvaVar != null && cvaVar.R()) || !eVar.onBackPressed(true)) {
                return;
            }
        }
        super.onBackPressed();
    }

    @Override // vy0, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        gr5 gr5Var = this.k1[0];
        vy0[] vy0VarArr = this.l1;
        gr5Var.setWindow(vy0VarArr[0].getWindow());
        boolean z = this.i1;
        kh0 kh0Var = this.h1;
        e eVar = this.j1;
        if (z && (kh0Var == null || !kh0Var.e)) {
            bm.l3(vy0VarArr[0], bm.B(eVar.getNavigationBarColor()) >= 0.721f);
        } else if (kh0Var == null || !kh0Var.e) {
            I(eVar.useSimpleActionBar() ? eyb.U6 : eyb.c5);
        } else {
            bm.l3(vy0VarArr[0], true);
        }
        bm.o3(this, eVar.isLightStatusBar());
        eVar.onBottomSheetCreated();
    }
}

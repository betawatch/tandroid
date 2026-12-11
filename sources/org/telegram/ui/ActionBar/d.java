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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class d extends vy0 {
    public final /* synthetic */ kh0 h1;
    public final /* synthetic */ boolean i1;
    public final /* synthetic */ e j1;
    public final /* synthetic */ iq5[] k1;
    public final /* synthetic */ vy0[] l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Activity activity, ewb ewbVar, kh0 kh0Var, boolean z, e eVar, iq5[] iq5VarArr, vy0[] vy0VarArr) {
        super(1, ewbVar, (Context) activity, true);
        this.h1 = kh0Var;
        this.i1 = z;
        this.j1 = eVar;
        this.k1 = iq5VarArr;
        this.l1 = vy0VarArr;
        boolean z2 = kh0Var != null && kh0Var.e;
        this.w = z2;
        this.x = z && !z2;
        this.F = z && !z2;
        this.h = (z2 || z) ? false : true;
        if (!z && eVar.useSimpleActionBar()) {
            this.a0 = jwb.a7;
        }
        iq5VarArr[0].setFragmentStack(new ArrayList());
        ((ActionBarLayout) iq5VarArr[0]).b(-1, eVar);
        ((ActionBarLayout) iq5VarArr[0]).d0();
        ViewGroup view = iq5VarArr[0].getView();
        int i = this.s0;
        view.setPadding(i, 0, i, 0);
        this.b = iq5VarArr[0].getView();
        this.u0 = false;
        setOnDismissListener(new ag(eVar, kh0Var, (byte) 3));
    }

    @Override // vy0
    public final boolean A() {
        return false;
    }

    @Override // vy0
    public final boolean D(MotionEvent motionEvent) {
        iq5[] iq5VarArr;
        iq5 iq5Var;
        kh0 kh0Var = this.h1;
        if (kh0Var != null && kh0Var.a && (iq5Var = (iq5VarArr = this.k1)[0]) != null && iq5Var.getFragmentStack().size() <= 1) {
            if (iq5VarArr[0].getFragmentStack().size() == 1) {
                e eVar = (e) iq5VarArr[0].getFragmentStack().get(0);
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
        iq5[] iq5VarArr = this.k1;
        arrayList.remove(iq5VarArr[0]);
        iq5VarArr[0] = null;
    }

    @Override // vy0
    public final void h0() {
        ViewGroup viewGroup;
        WindowInsets windowInsets = this.f;
        iq5[] iq5VarArr = this.k1;
        boolean z = this.i1;
        if (z && iq5VarArr[0] != null && windowInsets != null) {
            xv5 I0 = am.I0(kbd.h(null, windowInsets), false);
            xv5 b = xv5.b(0, I0.b, 0, windowInsets.getSystemWindowInsetBottom() > am.M(10.0f) + am.n ? 0 : I0.d);
            ViewGroup view = iq5VarArr[0].getView();
            int i = Build.VERSION.SDK_INT;
            abd zadVar = i >= 34 ? new zad() : i >= 30 ? new yad() : i >= 29 ? new xad() : new wad();
            zadVar.c(519, b);
            zadVar.d(519, b);
            qpc.b(view, zadVar.b());
        }
        iq5 iq5Var = iq5VarArr[0];
        if (iq5Var != null) {
            for (e eVar : iq5Var.getFragmentStack()) {
                if (eVar.getFragmentView() != null) {
                    if (!z) {
                        viewGroup = eVar.listViewForSimpleGlass;
                        if (viewGroup != null) {
                            int i2 = Build.VERSION.SDK_INT;
                            abd zadVar2 = i2 >= 34 ? new zad() : i2 >= 30 ? new yad() : i2 >= 29 ? new xad() : new wad();
                            zadVar2.c(519, xv5.b(0, (int) (this.f0 * 1.0f), 0, this.w ? K() : 0));
                            eVar.onInsetsInternal(eVar.getFragmentView(), zadVar2.b());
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
        iq5[] iq5VarArr = this.k1;
        iq5 iq5Var = iq5VarArr[0];
        if (iq5Var != null && iq5Var.getFragmentStack().size() > 1) {
            ((ActionBarLayout) iq5VarArr[0]).F();
            return;
        }
        iq5 iq5Var2 = iq5VarArr[0];
        if (iq5Var2 != null && !iq5Var2.getFragmentStack().isEmpty()) {
            e eVar = (e) iq5VarArr[0].getFragmentStack().get(0);
            if (eVar.closeOpenMenuOverlay(true)) {
                return;
            }
            qta qtaVar = eVar.simpleActionBar;
            if ((qtaVar != null && qtaVar.R()) || !eVar.onBackPressed(true)) {
                return;
            }
        }
        super.onBackPressed();
    }

    @Override // vy0, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        iq5 iq5Var = this.k1[0];
        vy0[] vy0VarArr = this.l1;
        iq5Var.setWindow(vy0VarArr[0].getWindow());
        boolean z = this.i1;
        kh0 kh0Var = this.h1;
        e eVar = this.j1;
        if (z && (kh0Var == null || !kh0Var.e)) {
            am.l3(vy0VarArr[0], am.B(eVar.getNavigationBarColor()) >= 0.721f);
        } else if (kh0Var == null || !kh0Var.e) {
            H(eVar.useSimpleActionBar() ? jwb.a7 : jwb.i5);
        } else {
            am.l3(vy0VarArr[0], true);
        }
        am.o3(this, eVar.isLightStatusBar());
        eVar.onBottomSheetCreated();
    }
}

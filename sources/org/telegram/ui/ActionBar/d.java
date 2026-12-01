package org.telegram.ui.ActionBar;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class d extends yx0 {
    public final /* synthetic */ lg0 h1;
    public final /* synthetic */ xn5[] i1;
    public final /* synthetic */ e j1;
    public final /* synthetic */ yx0[] k1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Activity activity, ysb ysbVar, lg0 lg0Var, xn5[] xn5VarArr, e eVar, yx0[] yx0VarArr) {
        super(1, ysbVar, (Context) activity, true);
        this.h1 = lg0Var;
        this.i1 = xn5VarArr;
        this.j1 = eVar;
        this.k1 = yx0VarArr;
        boolean z = lg0Var != null && lg0Var.e;
        this.w = z;
        this.h = !z;
        xn5VarArr[0].setFragmentStack(new ArrayList());
        ((ActionBarLayout) xn5VarArr[0]).b(-1, eVar);
        ((ActionBarLayout) xn5VarArr[0]).e0();
        ViewGroup view = xn5VarArr[0].getView();
        int i = this.s0;
        view.setPadding(i, 0, i, 0);
        this.b = xn5VarArr[0].getView();
        this.u0 = false;
        setOnDismissListener(new ff(eVar, lg0Var, (byte) 3));
    }

    @Override // yx0
    public final boolean A() {
        return false;
    }

    @Override // yx0
    public final boolean E(MotionEvent motionEvent) {
        xn5[] xn5VarArr;
        xn5 xn5Var;
        lg0 lg0Var = this.h1;
        if (lg0Var != null && lg0Var.a && (xn5Var = (xn5VarArr = this.i1)[0]) != null && xn5Var.getFragmentStack().size() <= 1) {
            if (xn5VarArr[0].getFragmentStack().size() == 1) {
                e eVar = (e) xn5VarArr[0].getFragmentStack().get(0);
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

    @Override // yx0, android.app.Dialog, android.content.DialogInterface, kg0
    public final void dismiss() {
        lg0 lg0Var;
        Runnable runnable;
        if (!this.I && (lg0Var = this.h1) != null && (runnable = lg0Var.d) != null) {
            runnable.run();
        }
        super.dismiss();
        ArrayList arrayList = LaunchActivity.H1.Q;
        xn5[] xn5VarArr = this.i1;
        arrayList.remove(xn5VarArr[0]);
        xn5VarArr[0] = null;
    }

    @Override // yx0
    public final void h0() {
        xn5 xn5Var = this.i1[0];
        if (xn5Var != null) {
            for (e eVar : xn5Var.getFragmentStack()) {
                if (eVar.getFragmentView() != null) {
                    eVar.getFragmentView().requestLayout();
                }
            }
        }
    }

    @Override // yx0
    public final void i0() {
        Runnable runnable;
        this.j1.onTransitionAnimationEnd(true, false);
        lg0 lg0Var = this.h1;
        if (lg0Var == null || (runnable = lg0Var.c) == null) {
            return;
        }
        runnable.run();
    }

    @Override // yx0, android.app.Dialog
    public final void onBackPressed() {
        xn5[] xn5VarArr = this.i1;
        xn5 xn5Var = xn5VarArr[0];
        if (xn5Var != null && xn5Var.getFragmentStack().size() > 1) {
            ((ActionBarLayout) xn5VarArr[0]).G();
            return;
        }
        xn5 xn5Var2 = xn5VarArr[0];
        if (xn5Var2 != null && !xn5Var2.getFragmentStack().isEmpty()) {
            e eVar = (e) xn5VarArr[0].getFragmentStack().get(0);
            if (eVar.closeOpenMenuOverlay(true)) {
                return;
            }
            kqa kqaVar = eVar.simpleActionBar;
            if (kqaVar != null && kqaVar.S()) {
                return;
            }
        }
        super.onBackPressed();
    }

    @Override // yx0, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        xn5 xn5Var = this.i1[0];
        yx0[] yx0VarArr = this.k1;
        xn5Var.setWindow(yx0VarArr[0].getWindow());
        lg0 lg0Var = this.h1;
        if (lg0Var == null || !lg0Var.e) {
            I(ctb.i5);
        } else {
            gl.j3(yx0VarArr[0], true);
        }
        e eVar = this.j1;
        gl.m3(this, eVar.isLightStatusBar());
        eVar.onBottomSheetCreated();
    }
}

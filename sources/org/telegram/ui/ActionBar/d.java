package org.telegram.ui.ActionBar;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class d extends yx0 {
    public final /* synthetic */ lg0 h1;
    public final /* synthetic */ wn5[] i1;
    public final /* synthetic */ e j1;
    public final /* synthetic */ yx0[] k1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Activity activity, atb atbVar, lg0 lg0Var, wn5[] wn5VarArr, e eVar, yx0[] yx0VarArr) {
        super(1, atbVar, (Context) activity, true);
        this.h1 = lg0Var;
        this.i1 = wn5VarArr;
        this.j1 = eVar;
        this.k1 = yx0VarArr;
        boolean z = lg0Var != null && lg0Var.e;
        this.w = z;
        this.h = !z;
        wn5VarArr[0].setFragmentStack(new ArrayList());
        ((ActionBarLayout) wn5VarArr[0]).b(-1, eVar);
        ((ActionBarLayout) wn5VarArr[0]).e0();
        ViewGroup view = wn5VarArr[0].getView();
        int i = this.s0;
        view.setPadding(i, 0, i, 0);
        this.b = wn5VarArr[0].getView();
        this.u0 = false;
        setOnDismissListener(new ff(eVar, lg0Var, (byte) 3));
    }

    @Override // yx0
    public final boolean A() {
        return false;
    }

    @Override // yx0
    public final boolean E(MotionEvent motionEvent) {
        wn5[] wn5VarArr;
        wn5 wn5Var;
        lg0 lg0Var = this.h1;
        if (lg0Var != null && lg0Var.a && (wn5Var = (wn5VarArr = this.i1)[0]) != null && wn5Var.getFragmentStack().size() <= 1) {
            if (wn5VarArr[0].getFragmentStack().size() == 1) {
                e eVar = (e) wn5VarArr[0].getFragmentStack().get(0);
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
        wn5[] wn5VarArr = this.i1;
        arrayList.remove(wn5VarArr[0]);
        wn5VarArr[0] = null;
    }

    @Override // yx0
    public final void h0() {
        wn5 wn5Var = this.i1[0];
        if (wn5Var != null) {
            for (e eVar : wn5Var.getFragmentStack()) {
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
        wn5[] wn5VarArr = this.i1;
        wn5 wn5Var = wn5VarArr[0];
        if (wn5Var != null && wn5Var.getFragmentStack().size() > 1) {
            ((ActionBarLayout) wn5VarArr[0]).G();
            return;
        }
        wn5 wn5Var2 = wn5VarArr[0];
        if (wn5Var2 != null && !wn5Var2.getFragmentStack().isEmpty()) {
            e eVar = (e) wn5VarArr[0].getFragmentStack().get(0);
            if (eVar.closeOpenMenuOverlay(true)) {
                return;
            }
            lqa lqaVar = eVar.simpleActionBar;
            if (lqaVar != null && lqaVar.S()) {
                return;
            }
        }
        super.onBackPressed();
    }

    @Override // yx0, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        wn5 wn5Var = this.i1[0];
        yx0[] yx0VarArr = this.k1;
        wn5Var.setWindow(yx0VarArr[0].getWindow());
        lg0 lg0Var = this.h1;
        if (lg0Var == null || !lg0Var.e) {
            I(etb.i5);
        } else {
            gl.j3(yx0VarArr[0], true);
        }
        e eVar = this.j1;
        gl.m3(this, eVar.isLightStatusBar());
        eVar.onBottomSheetCreated();
    }
}

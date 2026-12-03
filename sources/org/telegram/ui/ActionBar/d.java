package org.telegram.ui.ActionBar;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class d extends ky0 {
    public final /* synthetic */ yg0 h1;
    public final /* synthetic */ qo5[] i1;
    public final /* synthetic */ e j1;
    public final /* synthetic */ ky0[] k1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Activity activity, rtb rtbVar, yg0 yg0Var, qo5[] qo5VarArr, e eVar, ky0[] ky0VarArr) {
        super(1, rtbVar, (Context) activity, true);
        this.h1 = yg0Var;
        this.i1 = qo5VarArr;
        this.j1 = eVar;
        this.k1 = ky0VarArr;
        boolean z = yg0Var != null && yg0Var.e;
        this.w = z;
        this.h = !z;
        qo5VarArr[0].setFragmentStack(new ArrayList());
        ((ActionBarLayout) qo5VarArr[0]).b(-1, eVar);
        ((ActionBarLayout) qo5VarArr[0]).e0();
        ViewGroup view = qo5VarArr[0].getView();
        int i = this.s0;
        view.setPadding(i, 0, i, 0);
        this.b = qo5VarArr[0].getView();
        this.u0 = false;
        setOnDismissListener(new of(eVar, yg0Var, (byte) 3));
    }

    @Override // ky0
    public final boolean C(MotionEvent motionEvent) {
        qo5[] qo5VarArr;
        qo5 qo5Var;
        yg0 yg0Var = this.h1;
        if (yg0Var != null && yg0Var.a && (qo5Var = (qo5VarArr = this.i1)[0]) != null && qo5Var.getFragmentStack().size() <= 1) {
            if (qo5VarArr[0].getFragmentStack().size() == 1) {
                e eVar = (e) qo5VarArr[0].getFragmentStack().get(0);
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

    @Override // ky0, android.app.Dialog, android.content.DialogInterface, xg0
    public final void dismiss() {
        yg0 yg0Var;
        Runnable runnable;
        if (!this.I && (yg0Var = this.h1) != null && (runnable = yg0Var.d) != null) {
            runnable.run();
        }
        super.dismiss();
        ArrayList arrayList = LaunchActivity.H1.Q;
        qo5[] qo5VarArr = this.i1;
        arrayList.remove(qo5VarArr[0]);
        qo5VarArr[0] = null;
    }

    @Override // ky0
    public final void h0() {
        qo5 qo5Var = this.i1[0];
        if (qo5Var != null) {
            for (e eVar : qo5Var.getFragmentStack()) {
                if (eVar.getFragmentView() != null) {
                    eVar.getFragmentView().requestLayout();
                }
            }
        }
    }

    @Override // ky0
    public final void i0() {
        Runnable runnable;
        this.j1.onTransitionAnimationEnd(true, false);
        yg0 yg0Var = this.h1;
        if (yg0Var == null || (runnable = yg0Var.c) == null) {
            return;
        }
        runnable.run();
    }

    @Override // ky0, android.app.Dialog
    public final void onBackPressed() {
        qo5[] qo5VarArr = this.i1;
        qo5 qo5Var = qo5VarArr[0];
        if (qo5Var != null && qo5Var.getFragmentStack().size() > 1) {
            ((ActionBarLayout) qo5VarArr[0]).G();
            return;
        }
        qo5 qo5Var2 = qo5VarArr[0];
        if (qo5Var2 != null && !qo5Var2.getFragmentStack().isEmpty()) {
            e eVar = (e) qo5VarArr[0].getFragmentStack().get(0);
            if (eVar.closeOpenMenuOverlay(true)) {
                return;
            }
            ara araVar = eVar.simpleActionBar;
            if (araVar != null && araVar.S()) {
                return;
            }
        }
        super.onBackPressed();
    }

    @Override // ky0, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        qo5 qo5Var = this.i1[0];
        ky0[] ky0VarArr = this.k1;
        qo5Var.setWindow(ky0VarArr[0].getWindow());
        yg0 yg0Var = this.h1;
        if (yg0Var == null || !yg0Var.e) {
            I(wtb.i5);
        } else {
            ol.j3(ky0VarArr[0], true);
        }
        e eVar = this.j1;
        ol.m3(this, eVar.isLightStatusBar());
        eVar.onBottomSheetCreated();
    }

    @Override // ky0
    public final boolean z() {
        return false;
    }
}

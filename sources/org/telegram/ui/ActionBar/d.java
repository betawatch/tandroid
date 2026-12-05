package org.telegram.ui.ActionBar;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class d extends ly0 {
    public final /* synthetic */ zg0 h1;
    public final /* synthetic */ zo5[] i1;
    public final /* synthetic */ e j1;
    public final /* synthetic */ ly0[] k1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Activity activity, hvb hvbVar, zg0 zg0Var, zo5[] zo5VarArr, e eVar, ly0[] ly0VarArr) {
        super(1, hvbVar, (Context) activity, true);
        this.h1 = zg0Var;
        this.i1 = zo5VarArr;
        this.j1 = eVar;
        this.k1 = ly0VarArr;
        boolean z = zg0Var != null && zg0Var.e;
        this.w = z;
        this.h = !z;
        zo5VarArr[0].setFragmentStack(new ArrayList());
        ((ActionBarLayout) zo5VarArr[0]).b(-1, eVar);
        ((ActionBarLayout) zo5VarArr[0]).e0();
        ViewGroup view = zo5VarArr[0].getView();
        int i = this.s0;
        view.setPadding(i, 0, i, 0);
        this.b = zo5VarArr[0].getView();
        this.u0 = false;
        setOnDismissListener(new pf(eVar, zg0Var, (byte) 3));
    }

    @Override // ly0
    public final boolean D(MotionEvent motionEvent) {
        zo5[] zo5VarArr;
        zo5 zo5Var;
        zg0 zg0Var = this.h1;
        if (zg0Var != null && zg0Var.a && (zo5Var = (zo5VarArr = this.i1)[0]) != null && zo5Var.getFragmentStack().size() <= 1) {
            if (zo5VarArr[0].getFragmentStack().size() == 1) {
                e eVar = (e) zo5VarArr[0].getFragmentStack().get(0);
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

    @Override // ly0, android.app.Dialog, android.content.DialogInterface, yg0
    public final void dismiss() {
        zg0 zg0Var;
        Runnable runnable;
        if (!this.I && (zg0Var = this.h1) != null && (runnable = zg0Var.d) != null) {
            runnable.run();
        }
        super.dismiss();
        ArrayList arrayList = LaunchActivity.H1.Q;
        zo5[] zo5VarArr = this.i1;
        arrayList.remove(zo5VarArr[0]);
        zo5VarArr[0] = null;
    }

    @Override // ly0
    public final void h0() {
        zo5 zo5Var = this.i1[0];
        if (zo5Var != null) {
            for (e eVar : zo5Var.getFragmentStack()) {
                if (eVar.getFragmentView() != null) {
                    eVar.getFragmentView().requestLayout();
                }
            }
        }
    }

    @Override // ly0
    public final void i0() {
        Runnable runnable;
        this.j1.onTransitionAnimationEnd(true, false);
        zg0 zg0Var = this.h1;
        if (zg0Var == null || (runnable = zg0Var.c) == null) {
            return;
        }
        runnable.run();
    }

    @Override // ly0, android.app.Dialog
    public final void onBackPressed() {
        zo5[] zo5VarArr = this.i1;
        zo5 zo5Var = zo5VarArr[0];
        if (zo5Var != null && zo5Var.getFragmentStack().size() > 1) {
            ((ActionBarLayout) zo5VarArr[0]).G();
            return;
        }
        zo5 zo5Var2 = zo5VarArr[0];
        if (zo5Var2 != null && !zo5Var2.getFragmentStack().isEmpty()) {
            e eVar = (e) zo5VarArr[0].getFragmentStack().get(0);
            if (eVar.closeOpenMenuOverlay(true)) {
                return;
            }
            nsa nsaVar = eVar.simpleActionBar;
            if (nsaVar != null && nsaVar.R()) {
                return;
            }
        }
        super.onBackPressed();
    }

    @Override // ly0, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        zo5 zo5Var = this.i1[0];
        ly0[] ly0VarArr = this.k1;
        zo5Var.setWindow(ly0VarArr[0].getWindow());
        zg0 zg0Var = this.h1;
        if (zg0Var == null || !zg0Var.e) {
            H(lvb.i5);
        } else {
            pl.k3(ly0VarArr[0], true);
        }
        e eVar = this.j1;
        pl.n3(this, eVar.isLightStatusBar());
        eVar.onBottomSheetCreated();
    }

    @Override // ly0
    public final boolean z() {
        return false;
    }
}

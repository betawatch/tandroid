package org.telegram.ui.ActionBar;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class d extends ky0 {
    public final /* synthetic */ yg0 h1;
    public final /* synthetic */ ro5[] i1;
    public final /* synthetic */ e j1;
    public final /* synthetic */ ky0[] k1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Activity activity, stb stbVar, yg0 yg0Var, ro5[] ro5VarArr, e eVar, ky0[] ky0VarArr) {
        super(1, stbVar, (Context) activity, true);
        this.h1 = yg0Var;
        this.i1 = ro5VarArr;
        this.j1 = eVar;
        this.k1 = ky0VarArr;
        boolean z = yg0Var != null && yg0Var.e;
        this.w = z;
        this.h = !z;
        ro5VarArr[0].setFragmentStack(new ArrayList());
        ((ActionBarLayout) ro5VarArr[0]).b(-1, eVar);
        ((ActionBarLayout) ro5VarArr[0]).e0();
        ViewGroup view = ro5VarArr[0].getView();
        int i = this.s0;
        view.setPadding(i, 0, i, 0);
        this.b = ro5VarArr[0].getView();
        this.u0 = false;
        setOnDismissListener(new of(eVar, yg0Var, (byte) 3));
    }

    @Override // ky0
    public final boolean C(MotionEvent motionEvent) {
        ro5[] ro5VarArr;
        ro5 ro5Var;
        yg0 yg0Var = this.h1;
        if (yg0Var != null && yg0Var.a && (ro5Var = (ro5VarArr = this.i1)[0]) != null && ro5Var.getFragmentStack().size() <= 1) {
            if (ro5VarArr[0].getFragmentStack().size() == 1) {
                e eVar = (e) ro5VarArr[0].getFragmentStack().get(0);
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
        ro5[] ro5VarArr = this.i1;
        arrayList.remove(ro5VarArr[0]);
        ro5VarArr[0] = null;
    }

    @Override // ky0
    public final void h0() {
        ro5 ro5Var = this.i1[0];
        if (ro5Var != null) {
            for (e eVar : ro5Var.getFragmentStack()) {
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
        ro5[] ro5VarArr = this.i1;
        ro5 ro5Var = ro5VarArr[0];
        if (ro5Var != null && ro5Var.getFragmentStack().size() > 1) {
            ((ActionBarLayout) ro5VarArr[0]).G();
            return;
        }
        ro5 ro5Var2 = ro5VarArr[0];
        if (ro5Var2 != null && !ro5Var2.getFragmentStack().isEmpty()) {
            e eVar = (e) ro5VarArr[0].getFragmentStack().get(0);
            if (eVar.closeOpenMenuOverlay(true)) {
                return;
            }
            bra braVar = eVar.simpleActionBar;
            if (braVar != null && braVar.S()) {
                return;
            }
        }
        super.onBackPressed();
    }

    @Override // ky0, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ro5 ro5Var = this.i1[0];
        ky0[] ky0VarArr = this.k1;
        ro5Var.setWindow(ky0VarArr[0].getWindow());
        yg0 yg0Var = this.h1;
        if (yg0Var == null || !yg0Var.e) {
            I(xtb.i5);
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

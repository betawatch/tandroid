package org.telegram.ui.ActionBar;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class d extends vy0 {
    public final /* synthetic */ jh0 h1;
    public final /* synthetic */ jq5[] i1;
    public final /* synthetic */ e j1;
    public final /* synthetic */ vy0[] k1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Activity activity, iwb iwbVar, jh0 jh0Var, jq5[] jq5VarArr, e eVar, vy0[] vy0VarArr) {
        super(1, iwbVar, (Context) activity, true);
        this.h1 = jh0Var;
        this.i1 = jq5VarArr;
        this.j1 = eVar;
        this.k1 = vy0VarArr;
        boolean z = jh0Var != null && jh0Var.e;
        this.w = z;
        this.h = !z;
        jq5VarArr[0].setFragmentStack(new ArrayList());
        ((ActionBarLayout) jq5VarArr[0]).b(-1, eVar);
        ((ActionBarLayout) jq5VarArr[0]).e0();
        ViewGroup view = jq5VarArr[0].getView();
        int i = this.s0;
        view.setPadding(i, 0, i, 0);
        this.b = jq5VarArr[0].getView();
        this.u0 = false;
        setOnDismissListener(new bg(eVar, jh0Var, (byte) 3));
    }

    @Override // vy0
    public final boolean A() {
        return false;
    }

    @Override // vy0
    public final boolean E(MotionEvent motionEvent) {
        jq5[] jq5VarArr;
        jq5 jq5Var;
        jh0 jh0Var = this.h1;
        if (jh0Var != null && jh0Var.a && (jq5Var = (jq5VarArr = this.i1)[0]) != null && jq5Var.getFragmentStack().size() <= 1) {
            if (jq5VarArr[0].getFragmentStack().size() == 1) {
                e eVar = (e) jq5VarArr[0].getFragmentStack().get(0);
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

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, ih0
    public final void dismiss() {
        jh0 jh0Var;
        Runnable runnable;
        if (!this.I && (jh0Var = this.h1) != null && (runnable = jh0Var.d) != null) {
            runnable.run();
        }
        super.dismiss();
        ArrayList arrayList = LaunchActivity.H1.Q;
        jq5[] jq5VarArr = this.i1;
        arrayList.remove(jq5VarArr[0]);
        jq5VarArr[0] = null;
    }

    @Override // vy0
    public final void h0() {
        jq5 jq5Var = this.i1[0];
        if (jq5Var != null) {
            for (e eVar : jq5Var.getFragmentStack()) {
                if (eVar.getFragmentView() != null) {
                    eVar.getFragmentView().requestLayout();
                }
            }
        }
    }

    @Override // vy0
    public final void i0() {
        Runnable runnable;
        this.j1.onTransitionAnimationEnd(true, false);
        jh0 jh0Var = this.h1;
        if (jh0Var == null || (runnable = jh0Var.c) == null) {
            return;
        }
        runnable.run();
    }

    @Override // vy0, android.app.Dialog
    public final void onBackPressed() {
        jq5[] jq5VarArr = this.i1;
        jq5 jq5Var = jq5VarArr[0];
        if (jq5Var != null && jq5Var.getFragmentStack().size() > 1) {
            ((ActionBarLayout) jq5VarArr[0]).G();
            return;
        }
        jq5 jq5Var2 = jq5VarArr[0];
        if (jq5Var2 != null && !jq5Var2.getFragmentStack().isEmpty()) {
            e eVar = (e) jq5VarArr[0].getFragmentStack().get(0);
            if (eVar.closeOpenMenuOverlay(true)) {
                return;
            }
            xta xtaVar = eVar.simpleActionBar;
            if (xtaVar != null && xtaVar.R()) {
                return;
            }
        }
        super.onBackPressed();
    }

    @Override // vy0, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        jq5 jq5Var = this.i1[0];
        vy0[] vy0VarArr = this.k1;
        jq5Var.setWindow(vy0VarArr[0].getWindow());
        jh0 jh0Var = this.h1;
        if (jh0Var == null || !jh0Var.e) {
            I(nwb.i5);
        } else {
            bm.l3(vy0VarArr[0], true);
        }
        e eVar = this.j1;
        bm.o3(this, eVar.isLightStatusBar());
        eVar.onBottomSheetCreated();
    }
}

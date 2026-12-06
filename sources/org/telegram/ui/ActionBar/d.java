package org.telegram.ui.ActionBar;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class d extends qy0 {
    public final /* synthetic */ eh0 h1;
    public final /* synthetic */ fp5[] i1;
    public final /* synthetic */ e j1;
    public final /* synthetic */ qy0[] k1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Activity activity, nvb nvbVar, eh0 eh0Var, fp5[] fp5VarArr, e eVar, qy0[] qy0VarArr) {
        super(1, nvbVar, (Context) activity, true);
        this.h1 = eh0Var;
        this.i1 = fp5VarArr;
        this.j1 = eVar;
        this.k1 = qy0VarArr;
        boolean z = eh0Var != null && eh0Var.e;
        this.w = z;
        this.h = !z;
        fp5VarArr[0].setFragmentStack(new ArrayList());
        ((ActionBarLayout) fp5VarArr[0]).b(-1, eVar);
        ((ActionBarLayout) fp5VarArr[0]).e0();
        ViewGroup view = fp5VarArr[0].getView();
        int i = this.s0;
        view.setPadding(i, 0, i, 0);
        this.b = fp5VarArr[0].getView();
        this.u0 = false;
        setOnDismissListener(new vf(eVar, eh0Var, (byte) 3));
    }

    @Override // qy0
    public final boolean A() {
        return false;
    }

    @Override // qy0
    public final boolean D(MotionEvent motionEvent) {
        fp5[] fp5VarArr;
        fp5 fp5Var;
        eh0 eh0Var = this.h1;
        if (eh0Var != null && eh0Var.a && (fp5Var = (fp5VarArr = this.i1)[0]) != null && fp5Var.getFragmentStack().size() <= 1) {
            if (fp5VarArr[0].getFragmentStack().size() == 1) {
                e eVar = (e) fp5VarArr[0].getFragmentStack().get(0);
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

    @Override // qy0, android.app.Dialog, android.content.DialogInterface, dh0
    public final void dismiss() {
        eh0 eh0Var;
        Runnable runnable;
        if (!this.I && (eh0Var = this.h1) != null && (runnable = eh0Var.d) != null) {
            runnable.run();
        }
        super.dismiss();
        ArrayList arrayList = LaunchActivity.H1.Q;
        fp5[] fp5VarArr = this.i1;
        arrayList.remove(fp5VarArr[0]);
        fp5VarArr[0] = null;
    }

    @Override // qy0
    public final void h0() {
        fp5 fp5Var = this.i1[0];
        if (fp5Var != null) {
            for (e eVar : fp5Var.getFragmentStack()) {
                if (eVar.getFragmentView() != null) {
                    eVar.getFragmentView().requestLayout();
                }
            }
        }
    }

    @Override // qy0
    public final void i0() {
        Runnable runnable;
        this.j1.onTransitionAnimationEnd(true, false);
        eh0 eh0Var = this.h1;
        if (eh0Var == null || (runnable = eh0Var.c) == null) {
            return;
        }
        runnable.run();
    }

    @Override // qy0, android.app.Dialog
    public final void onBackPressed() {
        fp5[] fp5VarArr = this.i1;
        fp5 fp5Var = fp5VarArr[0];
        if (fp5Var != null && fp5Var.getFragmentStack().size() > 1) {
            ((ActionBarLayout) fp5VarArr[0]).G();
            return;
        }
        fp5 fp5Var2 = fp5VarArr[0];
        if (fp5Var2 != null && !fp5Var2.getFragmentStack().isEmpty()) {
            e eVar = (e) fp5VarArr[0].getFragmentStack().get(0);
            if (eVar.closeOpenMenuOverlay(true)) {
                return;
            }
            ata ataVar = eVar.simpleActionBar;
            if (ataVar != null && ataVar.R()) {
                return;
            }
        }
        super.onBackPressed();
    }

    @Override // qy0, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        fp5 fp5Var = this.i1[0];
        qy0[] qy0VarArr = this.k1;
        fp5Var.setWindow(qy0VarArr[0].getWindow());
        eh0 eh0Var = this.h1;
        if (eh0Var == null || !eh0Var.e) {
            H(svb.i5);
        } else {
            ul.k3(qy0VarArr[0], true);
        }
        e eVar = this.j1;
        ul.n3(this, eVar.isLightStatusBar());
        eVar.onBottomSheetCreated();
    }
}

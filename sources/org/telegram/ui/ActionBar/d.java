package org.telegram.ui.ActionBar;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class d extends my0 {
    public final /* synthetic */ ch0 l1;
    public final /* synthetic */ qm5[] m1;
    public final /* synthetic */ e n1;
    public final /* synthetic */ my0[] o1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Activity activity, wqb wqbVar, ch0 ch0Var, qm5[] qm5VarArr, e eVar, my0[] my0VarArr) {
        super(1, wqbVar, (Context) activity, true);
        this.l1 = ch0Var;
        this.m1 = qm5VarArr;
        this.n1 = eVar;
        this.o1 = my0VarArr;
        boolean z = ch0Var != null && ch0Var.e;
        this.x = z;
        this.n = !z;
        qm5VarArr[0].setFragmentStack(new ArrayList());
        ((ActionBarLayout) qm5VarArr[0]).b(-1, eVar);
        ((ActionBarLayout) qm5VarArr[0]).e0();
        ViewGroup view = qm5VarArr[0].getView();
        int i = this.u0;
        view.setPadding(i, 0, i, 0);
        this.b = qm5VarArr[0].getView();
        this.w0 = false;
        setOnDismissListener(new hg(eVar, ch0Var, (byte) 3));
    }

    @Override // my0
    public final boolean D() {
        return false;
    }

    @Override // my0
    public final boolean F(MotionEvent motionEvent) {
        qm5[] qm5VarArr;
        qm5 qm5Var;
        ch0 ch0Var = this.l1;
        if (ch0Var != null && ch0Var.a && (qm5Var = (qm5VarArr = this.m1)[0]) != null && qm5Var.getFragmentStack().size() <= 1) {
            if (qm5VarArr[0].getFragmentStack().size() == 1) {
                e eVar = (e) qm5VarArr[0].getFragmentStack().get(0);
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

    @Override // my0, android.app.Dialog, android.content.DialogInterface, bh0
    public final void dismiss() {
        ch0 ch0Var;
        Runnable runnable;
        if (!this.J && (ch0Var = this.l1) != null && (runnable = ch0Var.d) != null) {
            runnable.run();
        }
        super.dismiss();
        ArrayList arrayList = LaunchActivity.H1.Q;
        qm5[] qm5VarArr = this.m1;
        arrayList.remove(qm5VarArr[0]);
        qm5VarArr[0] = null;
    }

    @Override // my0
    public final void n0() {
        qm5 qm5Var = this.m1[0];
        if (qm5Var != null) {
            for (e eVar : qm5Var.getFragmentStack()) {
                if (eVar.getFragmentView() != null) {
                    eVar.getFragmentView().requestLayout();
                }
            }
        }
    }

    @Override // my0, android.app.Dialog
    public final void onBackPressed() {
        qm5[] qm5VarArr = this.m1;
        qm5 qm5Var = qm5VarArr[0];
        if (qm5Var != null && qm5Var.getFragmentStack().size() > 1) {
            ((ActionBarLayout) qm5VarArr[0]).G();
            return;
        }
        qm5 qm5Var2 = qm5VarArr[0];
        if (qm5Var2 != null && !qm5Var2.getFragmentStack().isEmpty()) {
            e eVar = (e) qm5VarArr[0].getFragmentStack().get(0);
            if (eVar.closeOpenMenuOverlay(true)) {
                return;
            }
            eoa eoaVar = eVar.simpleActionBar;
            if (eoaVar != null && eoaVar.F()) {
                return;
            }
        }
        super.onBackPressed();
    }

    @Override // my0, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        qm5 qm5Var = this.m1[0];
        my0[] my0VarArr = this.o1;
        qm5Var.setWindow(my0VarArr[0].getWindow());
        ch0 ch0Var = this.l1;
        if (ch0Var == null || !ch0Var.e) {
            L(brb.i5);
        } else {
            hm.i3(my0VarArr[0], true);
        }
        e eVar = this.n1;
        hm.l3(this, eVar.isLightStatusBar());
        eVar.onBottomSheetCreated();
    }

    @Override // my0
    public final void w() {
        Runnable runnable;
        this.n1.onTransitionAnimationEnd(true, false);
        ch0 ch0Var = this.l1;
        if (ch0Var == null || (runnable = ch0Var.c) == null) {
            return;
        }
        runnable.run();
    }
}

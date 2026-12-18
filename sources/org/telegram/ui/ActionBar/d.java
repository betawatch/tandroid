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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class d extends jz0 {
    public final /* synthetic */ vh0 k1;
    public final /* synthetic */ boolean l1;
    public final /* synthetic */ e m1;
    public final /* synthetic */ aw5[] n1;
    public final /* synthetic */ jz0[] o1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Activity activity, f6c f6cVar, vh0 vh0Var, boolean z, e eVar, aw5[] aw5VarArr, jz0[] jz0VarArr) {
        super(1, f6cVar, (Context) activity, true);
        this.k1 = vh0Var;
        this.l1 = z;
        this.m1 = eVar;
        this.n1 = aw5VarArr;
        this.o1 = jz0VarArr;
        boolean z2 = vh0Var != null && vh0Var.e;
        this.w = z2;
        this.x = z && !z2;
        this.I = z && !z2;
        this.h = (z2 || z) ? false : true;
        if (!z && eVar.useSimpleActionBar()) {
            this.d0 = j6c.U6;
        }
        aw5VarArr[0].setFragmentStack(new ArrayList());
        ((ActionBarLayout) aw5VarArr[0]).b(-1, eVar);
        ((ActionBarLayout) aw5VarArr[0]).d0();
        ViewGroup view = aw5VarArr[0].getView();
        int i = this.v0;
        view.setPadding(i, 0, i, 0);
        this.b = aw5VarArr[0].getView();
        this.x0 = false;
        setOnDismissListener(new cg(eVar, vh0Var, (byte) 3));
    }

    @Override // jz0
    public final boolean B(MotionEvent motionEvent) {
        aw5[] aw5VarArr;
        aw5 aw5Var;
        vh0 vh0Var = this.k1;
        if (vh0Var != null && vh0Var.a && (aw5Var = (aw5VarArr = this.n1)[0]) != null && aw5Var.getFragmentStack().size() <= 1) {
            if (aw5VarArr[0].getFragmentStack().size() == 1) {
                e eVar = (e) aw5VarArr[0].getFragmentStack().get(0);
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

    @Override // jz0, android.app.Dialog, android.content.DialogInterface, uh0
    public final void dismiss() {
        vh0 vh0Var;
        Runnable runnable;
        if (!this.L && (vh0Var = this.k1) != null && (runnable = vh0Var.d) != null) {
            runnable.run();
        }
        super.dismiss();
        ArrayList arrayList = LaunchActivity.L1.T;
        aw5[] aw5VarArr = this.n1;
        arrayList.remove(aw5VarArr[0]);
        aw5VarArr[0] = null;
    }

    @Override // jz0
    public final void g0() {
        ViewGroup viewGroup;
        WindowInsets windowInsets = this.f;
        aw5[] aw5VarArr = this.n1;
        boolean z = this.l1;
        if (z && aw5VarArr[0] != null && windowInsets != null) {
            u16 I0 = cm.I0(cod.h(null, windowInsets), false);
            u16 b = u16.b(0, I0.b, 0, windowInsets.getSystemWindowInsetBottom() > cm.M(10.0f) + cm.n ? 0 : I0.d);
            ViewGroup view = aw5VarArr[0].getView();
            int i = Build.VERSION.SDK_INT;
            snd rndVar = i >= 34 ? new rnd() : i >= 30 ? new qnd() : i >= 29 ? new pnd() : new ond();
            rndVar.c(519, b);
            rndVar.d(519, b);
            c2d.b(view, rndVar.b());
        }
        aw5 aw5Var = aw5VarArr[0];
        if (aw5Var != null) {
            for (e eVar : aw5Var.getFragmentStack()) {
                if (eVar.getFragmentView() != null) {
                    if (!z) {
                        viewGroup = eVar.listViewForSimpleGlass;
                        if (viewGroup != null) {
                            int i2 = Build.VERSION.SDK_INT;
                            snd rndVar2 = i2 >= 34 ? new rnd() : i2 >= 30 ? new qnd() : i2 >= 29 ? new pnd() : new ond();
                            rndVar2.c(519, u16.b(0, (int) (this.i0 * 1.0f), 0, this.w ? I() : 0));
                            eVar.onInsetsInternal(eVar.getFragmentView(), rndVar2.b());
                        }
                    }
                    eVar.getFragmentView().requestLayout();
                }
            }
        }
    }

    @Override // jz0
    public final void h0() {
        Runnable runnable;
        this.m1.onTransitionAnimationEnd(true, false);
        vh0 vh0Var = this.k1;
        if (vh0Var == null || (runnable = vh0Var.c) == null) {
            return;
        }
        runnable.run();
    }

    @Override // jz0, android.app.Dialog
    public final void onBackPressed() {
        aw5[] aw5VarArr = this.n1;
        aw5 aw5Var = aw5VarArr[0];
        if (aw5Var != null && aw5Var.getFragmentStack().size() > 1) {
            ((ActionBarLayout) aw5VarArr[0]).E();
            return;
        }
        aw5 aw5Var2 = aw5VarArr[0];
        if (aw5Var2 != null && !aw5Var2.getFragmentStack().isEmpty()) {
            e eVar = (e) aw5VarArr[0].getFragmentStack().get(0);
            if (eVar.closeOpenMenuOverlay(true)) {
                return;
            }
            z2b z2bVar = eVar.simpleActionBar;
            if ((z2bVar != null && z2bVar.Q()) || !eVar.onBackPressed(true)) {
                return;
            }
        }
        super.onBackPressed();
    }

    @Override // jz0, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        aw5 aw5Var = this.n1[0];
        jz0[] jz0VarArr = this.o1;
        aw5Var.setWindow(jz0VarArr[0].getWindow());
        boolean z = this.l1;
        vh0 vh0Var = this.k1;
        e eVar = this.m1;
        if (z && (vh0Var == null || !vh0Var.e)) {
            cm.l3(jz0VarArr[0], cm.B(eVar.getNavigationBarColor()) >= 0.721f);
        } else if (vh0Var == null || !vh0Var.e) {
            G(eVar.useSimpleActionBar() ? j6c.U6 : j6c.c5);
        } else {
            cm.l3(jz0VarArr[0], true);
        }
        cm.o3(this, eVar.isLightStatusBar());
        eVar.onBottomSheetCreated();
    }

    @Override // jz0
    public final boolean z() {
        return false;
    }
}

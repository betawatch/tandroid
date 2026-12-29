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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class d extends dz0 {
    public final /* synthetic */ ai0 k1;
    public final /* synthetic */ boolean l1;
    public final /* synthetic */ e m1;
    public final /* synthetic */ lr5[] n1;
    public final /* synthetic */ dz0[] o1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Activity activity, ule uleVar, ai0 ai0Var, boolean z, e eVar, lr5[] lr5VarArr, dz0[] dz0VarArr) {
        super(1, uleVar, (Context) activity, true);
        this.k1 = ai0Var;
        this.l1 = z;
        this.m1 = eVar;
        this.n1 = lr5VarArr;
        this.o1 = dz0VarArr;
        boolean z2 = ai0Var != null && ai0Var.e;
        this.w = z2;
        this.x = z && !z2;
        this.I = z && !z2;
        this.h = (z2 || z) ? false : true;
        if (!z && eVar.useSimpleActionBar()) {
            this.d0 = yle.U6;
        }
        lr5VarArr[0].setFragmentStack(new ArrayList());
        ((ActionBarLayout) lr5VarArr[0]).b(-1, eVar);
        ((ActionBarLayout) lr5VarArr[0]).e0();
        ViewGroup view = lr5VarArr[0].getView();
        int i = this.v0;
        view.setPadding(i, 0, i, 0);
        this.b = lr5VarArr[0].getView();
        this.x0 = false;
        setOnDismissListener(new yg(eVar, ai0Var, (byte) 3));
    }

    @Override // dz0
    public final boolean B(MotionEvent motionEvent) {
        lr5[] lr5VarArr;
        lr5 lr5Var;
        ai0 ai0Var = this.k1;
        if (ai0Var != null && ai0Var.a && (lr5Var = (lr5VarArr = this.n1)[0]) != null && lr5Var.getFragmentStack().size() <= 1) {
            if (lr5VarArr[0].getFragmentStack().size() == 1) {
                e eVar = (e) lr5VarArr[0].getFragmentStack().get(0);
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

    @Override // dz0, android.app.Dialog, android.content.DialogInterface, zh0
    public final void dismiss() {
        ai0 ai0Var;
        Runnable runnable;
        if (!this.L && (ai0Var = this.k1) != null && (runnable = ai0Var.d) != null) {
            runnable.run();
        }
        super.dismiss();
        ArrayList arrayList = LaunchActivity.N1.T;
        lr5[] lr5VarArr = this.n1;
        arrayList.remove(lr5VarArr[0]);
        lr5VarArr[0] = null;
    }

    @Override // dz0
    public final void i0() {
        ViewGroup viewGroup;
        WindowInsets windowInsets = this.f;
        lr5[] lr5VarArr = this.n1;
        boolean z = this.l1;
        if (z && lr5VarArr[0] != null && windowInsets != null) {
            ex5 J0 = nm.J0(b4g.h(null, windowInsets), false);
            ex5 b = ex5.b(0, J0.b, 0, windowInsets.getSystemWindowInsetBottom() > nm.M(10.0f) + nm.n ? 0 : J0.d);
            ViewGroup view = lr5VarArr[0].getView();
            int i = Build.VERSION.SDK_INT;
            r3g q3gVar = i >= 34 ? new q3g() : i >= 30 ? new p3g() : i >= 29 ? new o3g() : new n3g();
            q3gVar.c(519, b);
            q3gVar.d(519, b);
            cif.b(view, q3gVar.b());
        }
        lr5 lr5Var = lr5VarArr[0];
        if (lr5Var != null) {
            for (e eVar : lr5Var.getFragmentStack()) {
                if (eVar.getFragmentView() != null) {
                    if (!z) {
                        viewGroup = eVar.listViewForSimpleGlass;
                        if (viewGroup != null) {
                            int i2 = Build.VERSION.SDK_INT;
                            r3g q3gVar2 = i2 >= 34 ? new q3g() : i2 >= 30 ? new p3g() : i2 >= 29 ? new o3g() : new n3g();
                            q3gVar2.c(519, ex5.b(0, (int) (this.i0 * 1.0f), 0, this.w ? J() : 0));
                            eVar.onInsetsInternal(eVar.getFragmentView(), q3gVar2.b());
                        }
                    }
                    eVar.getFragmentView().requestLayout();
                }
            }
        }
    }

    @Override // dz0
    public final void j0() {
        Runnable runnable;
        this.m1.onTransitionAnimationEnd(true, false);
        ai0 ai0Var = this.k1;
        if (ai0Var == null || (runnable = ai0Var.c) == null) {
            return;
        }
        runnable.run();
    }

    @Override // dz0, android.app.Dialog
    public final void onBackPressed() {
        lr5[] lr5VarArr = this.n1;
        lr5 lr5Var = lr5VarArr[0];
        if (lr5Var != null && lr5Var.getFragmentStack().size() > 1) {
            ((ActionBarLayout) lr5VarArr[0]).F();
            return;
        }
        lr5 lr5Var2 = lr5VarArr[0];
        if (lr5Var2 != null && !lr5Var2.getFragmentStack().isEmpty()) {
            e eVar = (e) lr5VarArr[0].getFragmentStack().get(0);
            if (eVar.closeOpenMenuOverlay(true)) {
                return;
            }
            gva gvaVar = eVar.simpleActionBar;
            if ((gvaVar != null && gvaVar.S()) || !eVar.onBackPressed(true)) {
                return;
            }
        }
        super.onBackPressed();
    }

    @Override // dz0, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        lr5 lr5Var = this.n1[0];
        dz0[] dz0VarArr = this.o1;
        lr5Var.setWindow(dz0VarArr[0].getWindow());
        boolean z = this.l1;
        ai0 ai0Var = this.k1;
        e eVar = this.m1;
        if (z && (ai0Var == null || !ai0Var.e)) {
            nm.n3(dz0VarArr[0], nm.B(eVar.getNavigationBarColor()) >= 0.721f);
        } else if (ai0Var == null || !ai0Var.e) {
            F(eVar.useSimpleActionBar() ? yle.U6 : yle.c5);
        } else {
            nm.n3(dz0VarArr[0], true);
        }
        nm.q3(this, eVar.isLightStatusBar());
        eVar.onBottomSheetCreated();
    }

    @Override // dz0
    public final boolean z() {
        return false;
    }
}

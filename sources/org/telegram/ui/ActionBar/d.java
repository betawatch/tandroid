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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class d extends dz0 {
    public final /* synthetic */ ai0 k1;
    public final /* synthetic */ boolean l1;
    public final /* synthetic */ e m1;
    public final /* synthetic */ jr5[] n1;
    public final /* synthetic */ dz0[] o1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Activity activity, wie wieVar, ai0 ai0Var, boolean z, e eVar, jr5[] jr5VarArr, dz0[] dz0VarArr) {
        super(1, wieVar, (Context) activity, true);
        this.k1 = ai0Var;
        this.l1 = z;
        this.m1 = eVar;
        this.n1 = jr5VarArr;
        this.o1 = dz0VarArr;
        boolean z2 = ai0Var != null && ai0Var.e;
        this.w = z2;
        this.x = z && !z2;
        this.I = z && !z2;
        this.h = (z2 || z) ? false : true;
        if (!z && eVar.useSimpleActionBar()) {
            this.d0 = aje.U6;
        }
        jr5VarArr[0].setFragmentStack(new ArrayList());
        ((ActionBarLayout) jr5VarArr[0]).b(-1, eVar);
        ((ActionBarLayout) jr5VarArr[0]).e0();
        ViewGroup view = jr5VarArr[0].getView();
        int i = this.v0;
        view.setPadding(i, 0, i, 0);
        this.b = jr5VarArr[0].getView();
        this.x0 = false;
        setOnDismissListener(new yg(eVar, ai0Var, (byte) 3));
    }

    @Override // dz0
    public final boolean B(MotionEvent motionEvent) {
        jr5[] jr5VarArr;
        jr5 jr5Var;
        ai0 ai0Var = this.k1;
        if (ai0Var != null && ai0Var.a && (jr5Var = (jr5VarArr = this.n1)[0]) != null && jr5Var.getFragmentStack().size() <= 1) {
            if (jr5VarArr[0].getFragmentStack().size() == 1) {
                e eVar = (e) jr5VarArr[0].getFragmentStack().get(0);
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
        jr5[] jr5VarArr = this.n1;
        arrayList.remove(jr5VarArr[0]);
        jr5VarArr[0] = null;
    }

    @Override // dz0
    public final void i0() {
        ViewGroup viewGroup;
        WindowInsets windowInsets = this.f;
        jr5[] jr5VarArr = this.n1;
        boolean z = this.l1;
        if (z && jr5VarArr[0] != null && windowInsets != null) {
            dx5 J0 = nm.J0(g0g.h(null, windowInsets), false);
            dx5 b = dx5.b(0, J0.b, 0, windowInsets.getSystemWindowInsetBottom() > nm.M(10.0f) + nm.n ? 0 : J0.d);
            ViewGroup view = jr5VarArr[0].getView();
            int i = Build.VERSION.SDK_INT;
            wzf vzfVar = i >= 34 ? new vzf() : i >= 30 ? new uzf() : i >= 29 ? new tzf() : new szf();
            vzfVar.c(519, b);
            vzfVar.d(519, b);
            fef.b(view, vzfVar.b());
        }
        jr5 jr5Var = jr5VarArr[0];
        if (jr5Var != null) {
            for (e eVar : jr5Var.getFragmentStack()) {
                if (eVar.getFragmentView() != null) {
                    if (!z) {
                        viewGroup = eVar.listViewForSimpleGlass;
                        if (viewGroup != null) {
                            int i2 = Build.VERSION.SDK_INT;
                            wzf vzfVar2 = i2 >= 34 ? new vzf() : i2 >= 30 ? new uzf() : i2 >= 29 ? new tzf() : new szf();
                            vzfVar2.c(519, dx5.b(0, (int) (this.i0 * 1.0f), 0, this.w ? J() : 0));
                            eVar.onInsetsInternal(eVar.getFragmentView(), vzfVar2.b());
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
        jr5[] jr5VarArr = this.n1;
        jr5 jr5Var = jr5VarArr[0];
        if (jr5Var != null && jr5Var.getFragmentStack().size() > 1) {
            ((ActionBarLayout) jr5VarArr[0]).F();
            return;
        }
        jr5 jr5Var2 = jr5VarArr[0];
        if (jr5Var2 != null && !jr5Var2.getFragmentStack().isEmpty()) {
            e eVar = (e) jr5VarArr[0].getFragmentStack().get(0);
            if (eVar.closeOpenMenuOverlay(true)) {
                return;
            }
            mta mtaVar = eVar.simpleActionBar;
            if ((mtaVar != null && mtaVar.S()) || !eVar.onBackPressed(true)) {
                return;
            }
        }
        super.onBackPressed();
    }

    @Override // dz0, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        jr5 jr5Var = this.n1[0];
        dz0[] dz0VarArr = this.o1;
        jr5Var.setWindow(dz0VarArr[0].getWindow());
        boolean z = this.l1;
        ai0 ai0Var = this.k1;
        e eVar = this.m1;
        if (z && (ai0Var == null || !ai0Var.e)) {
            nm.n3(dz0VarArr[0], nm.B(eVar.getNavigationBarColor()) >= 0.721f);
        } else if (ai0Var == null || !ai0Var.e) {
            F(eVar.useSimpleActionBar() ? aje.U6 : aje.c5);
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

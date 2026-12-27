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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class d extends d01 {
    public final /* synthetic */ ti0 k1;
    public final /* synthetic */ boolean l1;
    public final /* synthetic */ e m1;
    public final /* synthetic */ yw5[] n1;
    public final /* synthetic */ d01[] o1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Activity activity, krd krdVar, ti0 ti0Var, boolean z, e eVar, yw5[] yw5VarArr, d01[] d01VarArr) {
        super(1, krdVar, (Context) activity, true);
        this.k1 = ti0Var;
        this.l1 = z;
        this.m1 = eVar;
        this.n1 = yw5VarArr;
        this.o1 = d01VarArr;
        boolean z2 = ti0Var != null && ti0Var.e;
        this.w = z2;
        this.x = z && !z2;
        this.I = z && !z2;
        this.h = (z2 || z) ? false : true;
        if (!z && eVar.useSimpleActionBar()) {
            this.d0 = ord.U6;
        }
        yw5VarArr[0].setFragmentStack(new ArrayList());
        ((ActionBarLayout) yw5VarArr[0]).b(-1, eVar);
        ((ActionBarLayout) yw5VarArr[0]).e0();
        ViewGroup view = yw5VarArr[0].getView();
        int i = this.v0;
        view.setPadding(i, 0, i, 0);
        this.b = yw5VarArr[0].getView();
        this.x0 = false;
        setOnDismissListener(new bh(eVar, ti0Var, (byte) 3));
    }

    @Override // d01
    public final boolean B(MotionEvent motionEvent) {
        yw5[] yw5VarArr;
        yw5 yw5Var;
        ti0 ti0Var = this.k1;
        if (ti0Var != null && ti0Var.a && (yw5Var = (yw5VarArr = this.n1)[0]) != null && yw5Var.getFragmentStack().size() <= 1) {
            if (yw5VarArr[0].getFragmentStack().size() == 1) {
                e eVar = (e) yw5VarArr[0].getFragmentStack().get(0);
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

    @Override // d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        ti0 ti0Var;
        Runnable runnable;
        if (!this.L && (ti0Var = this.k1) != null && (runnable = ti0Var.d) != null) {
            runnable.run();
        }
        super.dismiss();
        ArrayList arrayList = LaunchActivity.N1.T;
        yw5[] yw5VarArr = this.n1;
        arrayList.remove(yw5VarArr[0]);
        yw5VarArr[0] = null;
    }

    @Override // d01
    public final void i0() {
        ViewGroup viewGroup;
        WindowInsets windowInsets = this.f;
        yw5[] yw5VarArr = this.n1;
        boolean z = this.l1;
        if (z && yw5VarArr[0] != null && windowInsets != null) {
            t26 J0 = an.J0(w9f.h(null, windowInsets), false);
            t26 b = t26.b(0, J0.b, 0, windowInsets.getSystemWindowInsetBottom() > an.M(10.0f) + an.n ? 0 : J0.d);
            ViewGroup view = yw5VarArr[0].getView();
            int i = Build.VERSION.SDK_INT;
            m9f l9fVar = i >= 34 ? new l9f() : i >= 30 ? new k9f() : i >= 29 ? new j9f() : new i9f();
            l9fVar.c(519, b);
            l9fVar.d(519, b);
            sne.b(view, l9fVar.b());
        }
        yw5 yw5Var = yw5VarArr[0];
        if (yw5Var != null) {
            for (e eVar : yw5Var.getFragmentStack()) {
                if (eVar.getFragmentView() != null) {
                    if (!z) {
                        viewGroup = eVar.listViewForSimpleGlass;
                        if (viewGroup != null) {
                            int i2 = Build.VERSION.SDK_INT;
                            m9f l9fVar2 = i2 >= 34 ? new l9f() : i2 >= 30 ? new k9f() : i2 >= 29 ? new j9f() : new i9f();
                            l9fVar2.c(519, t26.b(0, (int) (this.i0 * 1.0f), 0, this.w ? I() : 0));
                            eVar.onInsetsInternal(eVar.getFragmentView(), l9fVar2.b());
                        }
                    }
                    eVar.getFragmentView().requestLayout();
                }
            }
        }
    }

    @Override // d01
    public final void j0() {
        Runnable runnable;
        this.m1.onTransitionAnimationEnd(true, false);
        ti0 ti0Var = this.k1;
        if (ti0Var == null || (runnable = ti0Var.c) == null) {
            return;
        }
        runnable.run();
    }

    @Override // d01, android.app.Dialog
    public final void onBackPressed() {
        yw5[] yw5VarArr = this.n1;
        yw5 yw5Var = yw5VarArr[0];
        if (yw5Var != null && yw5Var.getFragmentStack().size() > 1) {
            ((ActionBarLayout) yw5VarArr[0]).F();
            return;
        }
        yw5 yw5Var2 = yw5VarArr[0];
        if (yw5Var2 != null && !yw5Var2.getFragmentStack().isEmpty()) {
            e eVar = (e) yw5VarArr[0].getFragmentStack().get(0);
            if (eVar.closeOpenMenuOverlay(true)) {
                return;
            }
            n4b n4bVar = eVar.simpleActionBar;
            if ((n4bVar != null && n4bVar.S()) || !eVar.onBackPressed(true)) {
                return;
            }
        }
        super.onBackPressed();
    }

    @Override // d01, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        yw5 yw5Var = this.n1[0];
        d01[] d01VarArr = this.o1;
        yw5Var.setWindow(d01VarArr[0].getWindow());
        boolean z = this.l1;
        ti0 ti0Var = this.k1;
        e eVar = this.m1;
        if (z && (ti0Var == null || !ti0Var.e)) {
            an.n3(d01VarArr[0], an.B(eVar.getNavigationBarColor()) >= 0.721f);
        } else if (ti0Var == null || !ti0Var.e) {
            G(eVar.useSimpleActionBar() ? ord.U6 : ord.c5);
        } else {
            an.n3(d01VarArr[0], true);
        }
        an.q3(this, eVar.isLightStatusBar());
        eVar.onBottomSheetCreated();
    }

    @Override // d01
    public final boolean z() {
        return false;
    }
}

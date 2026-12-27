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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class d extends d01 {
    public final /* synthetic */ ti0 k1;
    public final /* synthetic */ boolean l1;
    public final /* synthetic */ e m1;
    public final /* synthetic */ ww5[] n1;
    public final /* synthetic */ d01[] o1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Activity activity, bqd bqdVar, ti0 ti0Var, boolean z, e eVar, ww5[] ww5VarArr, d01[] d01VarArr) {
        super(1, bqdVar, (Context) activity, true);
        this.k1 = ti0Var;
        this.l1 = z;
        this.m1 = eVar;
        this.n1 = ww5VarArr;
        this.o1 = d01VarArr;
        boolean z2 = ti0Var != null && ti0Var.e;
        this.w = z2;
        this.x = z && !z2;
        this.I = z && !z2;
        this.h = (z2 || z) ? false : true;
        if (!z && eVar.useSimpleActionBar()) {
            this.d0 = fqd.U6;
        }
        ww5VarArr[0].setFragmentStack(new ArrayList());
        ((ActionBarLayout) ww5VarArr[0]).b(-1, eVar);
        ((ActionBarLayout) ww5VarArr[0]).e0();
        ViewGroup view = ww5VarArr[0].getView();
        int i = this.v0;
        view.setPadding(i, 0, i, 0);
        this.b = ww5VarArr[0].getView();
        this.x0 = false;
        setOnDismissListener(new bh(eVar, ti0Var, (byte) 3));
    }

    @Override // d01
    public final boolean B(MotionEvent motionEvent) {
        ww5[] ww5VarArr;
        ww5 ww5Var;
        ti0 ti0Var = this.k1;
        if (ti0Var != null && ti0Var.a && (ww5Var = (ww5VarArr = this.n1)[0]) != null && ww5Var.getFragmentStack().size() <= 1) {
            if (ww5VarArr[0].getFragmentStack().size() == 1) {
                e eVar = (e) ww5VarArr[0].getFragmentStack().get(0);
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
        ww5[] ww5VarArr = this.n1;
        arrayList.remove(ww5VarArr[0]);
        ww5VarArr[0] = null;
    }

    @Override // d01
    public final void i0() {
        ViewGroup viewGroup;
        WindowInsets windowInsets = this.f;
        ww5[] ww5VarArr = this.n1;
        boolean z = this.l1;
        if (z && ww5VarArr[0] != null && windowInsets != null) {
            r26 J0 = an.J0(h8f.h(null, windowInsets), false);
            r26 b = r26.b(0, J0.b, 0, windowInsets.getSystemWindowInsetBottom() > an.M(10.0f) + an.n ? 0 : J0.d);
            ViewGroup view = ww5VarArr[0].getView();
            int i = Build.VERSION.SDK_INT;
            x7f w7fVar = i >= 34 ? new w7f() : i >= 30 ? new v7f() : i >= 29 ? new u7f() : new t7f();
            w7fVar.c(519, b);
            w7fVar.d(519, b);
            dme.b(view, w7fVar.b());
        }
        ww5 ww5Var = ww5VarArr[0];
        if (ww5Var != null) {
            for (e eVar : ww5Var.getFragmentStack()) {
                if (eVar.getFragmentView() != null) {
                    if (!z) {
                        viewGroup = eVar.listViewForSimpleGlass;
                        if (viewGroup != null) {
                            int i2 = Build.VERSION.SDK_INT;
                            x7f w7fVar2 = i2 >= 34 ? new w7f() : i2 >= 30 ? new v7f() : i2 >= 29 ? new u7f() : new t7f();
                            w7fVar2.c(519, r26.b(0, (int) (this.i0 * 1.0f), 0, this.w ? I() : 0));
                            eVar.onInsetsInternal(eVar.getFragmentView(), w7fVar2.b());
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
        ww5[] ww5VarArr = this.n1;
        ww5 ww5Var = ww5VarArr[0];
        if (ww5Var != null && ww5Var.getFragmentStack().size() > 1) {
            ((ActionBarLayout) ww5VarArr[0]).F();
            return;
        }
        ww5 ww5Var2 = ww5VarArr[0];
        if (ww5Var2 != null && !ww5Var2.getFragmentStack().isEmpty()) {
            e eVar = (e) ww5VarArr[0].getFragmentStack().get(0);
            if (eVar.closeOpenMenuOverlay(true)) {
                return;
            }
            o3b o3bVar = eVar.simpleActionBar;
            if ((o3bVar != null && o3bVar.S()) || !eVar.onBackPressed(true)) {
                return;
            }
        }
        super.onBackPressed();
    }

    @Override // d01, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ww5 ww5Var = this.n1[0];
        d01[] d01VarArr = this.o1;
        ww5Var.setWindow(d01VarArr[0].getWindow());
        boolean z = this.l1;
        ti0 ti0Var = this.k1;
        e eVar = this.m1;
        if (z && (ti0Var == null || !ti0Var.e)) {
            an.n3(d01VarArr[0], an.B(eVar.getNavigationBarColor()) >= 0.721f);
        } else if (ti0Var == null || !ti0Var.e) {
            G(eVar.useSimpleActionBar() ? fqd.U6 : fqd.c5);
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

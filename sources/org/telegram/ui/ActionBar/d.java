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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class d extends ny0 {
    public final /* synthetic */ th0 k1;
    public final /* synthetic */ boolean l1;
    public final /* synthetic */ e m1;
    public final /* synthetic */ hm5[] n1;
    public final /* synthetic */ ny0[] o1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Activity activity, ave aveVar, th0 th0Var, boolean z, e eVar, hm5[] hm5VarArr, ny0[] ny0VarArr) {
        super(1, aveVar, (Context) activity, true);
        this.k1 = th0Var;
        this.l1 = z;
        this.m1 = eVar;
        this.n1 = hm5VarArr;
        this.o1 = ny0VarArr;
        boolean z2 = th0Var != null && th0Var.e;
        this.w = z2;
        this.x = z && !z2;
        this.I = z && !z2;
        this.h = (z2 || z) ? false : true;
        if (!z && eVar.useSimpleActionBar()) {
            this.d0 = eve.U6;
        }
        hm5VarArr[0].setFragmentStack(new ArrayList());
        ((ActionBarLayout) hm5VarArr[0]).b(-1, eVar);
        ((ActionBarLayout) hm5VarArr[0]).e0();
        ViewGroup view = hm5VarArr[0].getView();
        int i = this.v0;
        view.setPadding(i, 0, i, 0);
        this.b = hm5VarArr[0].getView();
        this.x0 = false;
        setOnDismissListener(new ch(eVar, th0Var, (byte) 3));
    }

    @Override // ny0
    public final boolean B(MotionEvent motionEvent) {
        hm5[] hm5VarArr;
        hm5 hm5Var;
        th0 th0Var = this.k1;
        if (th0Var != null && th0Var.a && (hm5Var = (hm5VarArr = this.n1)[0]) != null && hm5Var.getFragmentStack().size() <= 1) {
            if (hm5VarArr[0].getFragmentStack().size() == 1) {
                e eVar = (e) hm5VarArr[0].getFragmentStack().get(0);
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

    @Override // ny0, android.app.Dialog, android.content.DialogInterface, sh0
    public final void dismiss() {
        th0 th0Var;
        Runnable runnable;
        if (!this.L && (th0Var = this.k1) != null && (runnable = th0Var.d) != null) {
            runnable.run();
        }
        super.dismiss();
        ArrayList arrayList = LaunchActivity.N1.T;
        hm5[] hm5VarArr = this.n1;
        arrayList.remove(hm5VarArr[0]);
        hm5VarArr[0] = null;
    }

    @Override // ny0
    public final void i0() {
        ViewGroup viewGroup;
        WindowInsets windowInsets = this.f;
        hm5[] hm5VarArr = this.n1;
        boolean z = this.l1;
        if (z && hm5VarArr[0] != null && windowInsets != null) {
            wr5 J0 = pm.J0(mbg.h(null, windowInsets), false);
            wr5 b = wr5.b(0, J0.b, 0, windowInsets.getSystemWindowInsetBottom() > pm.M(10.0f) + pm.n ? 0 : J0.d);
            ViewGroup view = hm5VarArr[0].getView();
            int i = Build.VERSION.SDK_INT;
            cbg bbgVar = i >= 34 ? new bbg() : i >= 30 ? new abg() : i >= 29 ? new zag() : new yag();
            bbgVar.c(519, b);
            bbgVar.d(519, b);
            eqf.b(view, bbgVar.b());
        }
        hm5 hm5Var = hm5VarArr[0];
        if (hm5Var != null) {
            for (e eVar : hm5Var.getFragmentStack()) {
                if (eVar.getFragmentView() != null) {
                    if (!z) {
                        viewGroup = eVar.listViewForSimpleGlass;
                        if (viewGroup != null) {
                            int i2 = Build.VERSION.SDK_INT;
                            cbg bbgVar2 = i2 >= 34 ? new bbg() : i2 >= 30 ? new abg() : i2 >= 29 ? new zag() : new yag();
                            bbgVar2.c(519, wr5.b(0, (int) (this.i0 * 1.0f), 0, this.w ? I() : 0));
                            eVar.onInsetsInternal(eVar.getFragmentView(), bbgVar2.b());
                        }
                    }
                    eVar.getFragmentView().requestLayout();
                }
            }
        }
    }

    @Override // ny0
    public final void j0() {
        Runnable runnable;
        this.m1.onTransitionAnimationEnd(true, false);
        th0 th0Var = this.k1;
        if (th0Var == null || (runnable = th0Var.c) == null) {
            return;
        }
        runnable.run();
    }

    @Override // ny0, android.app.Dialog
    public final void onBackPressed() {
        hm5[] hm5VarArr = this.n1;
        hm5 hm5Var = hm5VarArr[0];
        if (hm5Var != null && hm5Var.getFragmentStack().size() > 1) {
            ((ActionBarLayout) hm5VarArr[0]).F();
            return;
        }
        hm5 hm5Var2 = hm5VarArr[0];
        if (hm5Var2 != null && !hm5Var2.getFragmentStack().isEmpty()) {
            e eVar = (e) hm5VarArr[0].getFragmentStack().get(0);
            if (eVar.closeOpenMenuOverlay(true)) {
                return;
            }
            sja sjaVar = eVar.simpleActionBar;
            if ((sjaVar != null && sjaVar.S()) || !eVar.onBackPressed(true)) {
                return;
            }
        }
        super.onBackPressed();
    }

    @Override // ny0, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        hm5 hm5Var = this.n1[0];
        ny0[] ny0VarArr = this.o1;
        hm5Var.setWindow(ny0VarArr[0].getWindow());
        boolean z = this.l1;
        th0 th0Var = this.k1;
        e eVar = this.m1;
        if (z && (th0Var == null || !th0Var.e)) {
            pm.n3(ny0VarArr[0], pm.B(eVar.getNavigationBarColor()) >= 0.721f);
        } else if (th0Var == null || !th0Var.e) {
            G(eVar.useSimpleActionBar() ? eve.U6 : eve.c5);
        } else {
            pm.n3(ny0VarArr[0], true);
        }
        pm.q3(this, eVar.isLightStatusBar());
        eVar.onBottomSheetCreated();
    }

    @Override // ny0
    public final boolean z() {
        return false;
    }
}

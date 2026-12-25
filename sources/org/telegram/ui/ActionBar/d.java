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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class d extends h01 {
    public final /* synthetic */ wi0 k1;
    public final /* synthetic */ boolean l1;
    public final /* synthetic */ e m1;
    public final /* synthetic */ dx5[] n1;
    public final /* synthetic */ h01[] o1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Activity activity, z6c z6cVar, wi0 wi0Var, boolean z, e eVar, dx5[] dx5VarArr, h01[] h01VarArr) {
        super(1, z6cVar, (Context) activity, true);
        this.k1 = wi0Var;
        this.l1 = z;
        this.m1 = eVar;
        this.n1 = dx5VarArr;
        this.o1 = h01VarArr;
        boolean z2 = wi0Var != null && wi0Var.e;
        this.w = z2;
        this.x = z && !z2;
        this.I = z && !z2;
        this.h = (z2 || z) ? false : true;
        if (!z && eVar.useSimpleActionBar()) {
            this.d0 = d7c.U6;
        }
        dx5VarArr[0].setFragmentStack(new ArrayList());
        ((ActionBarLayout) dx5VarArr[0]).b(-1, eVar);
        ((ActionBarLayout) dx5VarArr[0]).e0();
        ViewGroup view = dx5VarArr[0].getView();
        int i = this.v0;
        view.setPadding(i, 0, i, 0);
        this.b = dx5VarArr[0].getView();
        this.x0 = false;
        setOnDismissListener(new ch(eVar, wi0Var, (byte) 3));
    }

    @Override // h01
    public final boolean A() {
        return false;
    }

    @Override // h01
    public final boolean C(MotionEvent motionEvent) {
        dx5[] dx5VarArr;
        dx5 dx5Var;
        wi0 wi0Var = this.k1;
        if (wi0Var != null && wi0Var.a && (dx5Var = (dx5VarArr = this.n1)[0]) != null && dx5Var.getFragmentStack().size() <= 1) {
            if (dx5VarArr[0].getFragmentStack().size() == 1) {
                e eVar = (e) dx5VarArr[0].getFragmentStack().get(0);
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

    @Override // h01, android.app.Dialog, android.content.DialogInterface, vi0
    public final void dismiss() {
        wi0 wi0Var;
        Runnable runnable;
        if (!this.L && (wi0Var = this.k1) != null && (runnable = wi0Var.d) != null) {
            runnable.run();
        }
        super.dismiss();
        ArrayList arrayList = LaunchActivity.N1.T;
        dx5[] dx5VarArr = this.n1;
        arrayList.remove(dx5VarArr[0]);
        dx5VarArr[0] = null;
    }

    @Override // h01
    public final void h0() {
        ViewGroup viewGroup;
        WindowInsets windowInsets = this.f;
        dx5[] dx5VarArr = this.n1;
        boolean z = this.l1;
        if (z && dx5VarArr[0] != null && windowInsets != null) {
            x26 J0 = cn.J0(ipd.h(null, windowInsets), false);
            x26 b = x26.b(0, J0.b, 0, windowInsets.getSystemWindowInsetBottom() > cn.M(10.0f) + cn.n ? 0 : J0.d);
            ViewGroup view = dx5VarArr[0].getView();
            int i = Build.VERSION.SDK_INT;
            yod xodVar = i >= 34 ? new xod() : i >= 30 ? new wod() : i >= 29 ? new vod() : new uod();
            xodVar.c(519, b);
            xodVar.d(519, b);
            b3d.b(view, xodVar.b());
        }
        dx5 dx5Var = dx5VarArr[0];
        if (dx5Var != null) {
            for (e eVar : dx5Var.getFragmentStack()) {
                if (eVar.getFragmentView() != null) {
                    if (!z) {
                        viewGroup = eVar.listViewForSimpleGlass;
                        if (viewGroup != null) {
                            int i2 = Build.VERSION.SDK_INT;
                            yod xodVar2 = i2 >= 34 ? new xod() : i2 >= 30 ? new wod() : i2 >= 29 ? new vod() : new uod();
                            xodVar2.c(519, x26.b(0, (int) (this.i0 * 1.0f), 0, this.w ? J() : 0));
                            eVar.onInsetsInternal(eVar.getFragmentView(), xodVar2.b());
                        }
                    }
                    eVar.getFragmentView().requestLayout();
                }
            }
        }
    }

    @Override // h01
    public final void i0() {
        Runnable runnable;
        this.m1.onTransitionAnimationEnd(true, false);
        wi0 wi0Var = this.k1;
        if (wi0Var == null || (runnable = wi0Var.c) == null) {
            return;
        }
        runnable.run();
    }

    @Override // h01, android.app.Dialog
    public final void onBackPressed() {
        dx5[] dx5VarArr = this.n1;
        dx5 dx5Var = dx5VarArr[0];
        if (dx5Var != null && dx5Var.getFragmentStack().size() > 1) {
            ((ActionBarLayout) dx5VarArr[0]).F();
            return;
        }
        dx5 dx5Var2 = dx5VarArr[0];
        if (dx5Var2 != null && !dx5Var2.getFragmentStack().isEmpty()) {
            e eVar = (e) dx5VarArr[0].getFragmentStack().get(0);
            if (eVar.closeOpenMenuOverlay(true)) {
                return;
            }
            v3b v3bVar = eVar.simpleActionBar;
            if ((v3bVar != null && v3bVar.S()) || !eVar.onBackPressed(true)) {
                return;
            }
        }
        super.onBackPressed();
    }

    @Override // h01, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        dx5 dx5Var = this.n1[0];
        h01[] h01VarArr = this.o1;
        dx5Var.setWindow(h01VarArr[0].getWindow());
        boolean z = this.l1;
        wi0 wi0Var = this.k1;
        e eVar = this.m1;
        if (z && (wi0Var == null || !wi0Var.e)) {
            cn.m3(h01VarArr[0], cn.B(eVar.getNavigationBarColor()) >= 0.721f);
        } else if (wi0Var == null || !wi0Var.e) {
            H(eVar.useSimpleActionBar() ? d7c.U6 : d7c.c5);
        } else {
            cn.m3(h01VarArr[0], true);
        }
        cn.p3(this, eVar.isLightStatusBar());
        eVar.onBottomSheetCreated();
    }
}

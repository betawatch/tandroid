// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class nxa extends LinearLayout implements fq7 {
    public final int a;
    public final srf b;
    public final mxa c;
    public final FrameLayout d;
    public final ria e;
    public final long f;

    public nxa(Context context, int i, boolean z, long j, int i2, ave aveVar, ria riaVar) {
        super(context);
        this.e = riaVar;
        this.a = i;
        this.f = j;
        setOrientation(1);
        srf srfVar = riaVar == null ? new srf(context, null) : new b89(context, aveVar, riaVar);
        this.b = srfVar;
        mxa mxaVar = new mxa(context, i, z, j, i2, aveVar);
        this.c = mxaVar;
        mxaVar.g = riaVar == null ? null : (b89) srfVar;
        srfVar.setAdapter(mxaVar);
        View m = srfVar.m(riaVar == null ? 3 : -2, true);
        View view = new View(context);
        fwe.h(eve.X6, aveVar, view);
        if (riaVar == null) {
            this.d = null;
            addView(m, f2i.o(-1, 48));
            addView(view, new LinearLayout.LayoutParams(f2i.z(-1.0f), f2i.z(1.0f / pm.p)));
            setBackgroundColor(eve.u0(eve.b5, aveVar));
        } else {
            setClipChildren(false);
            setClipToPadding(false);
            FrameLayout frameLayout = new FrameLayout(context);
            this.d = frameLayout;
            frameLayout.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(4.0f), pm.M(4.0f));
            frameLayout.addView(m, f2i.e(-1, 48, 48));
        }
        addView(srfVar, f2i.o(-1, -1));
    }

    public final void a(boolean z) {
        srf srfVar = this.b;
        ria riaVar = this.e;
        mxa mxaVar = this.c;
        if (riaVar == null) {
            mxaVar.i();
            srfVar.n(z);
            return;
        }
        ArrayList arrayList = mxaVar.i;
        ArrayList arrayList2 = mxaVar.i;
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            i |= 1 << ((zef) arrayList.get(i2)).A;
        }
        View currentView = srfVar.getCurrentView();
        int i3 = currentView instanceof lxa ? ((lxa) currentView).d : 0;
        mxaVar.i();
        int i4 = 0;
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            i4 |= 1 << ((zef) arrayList2.get(i5)).A;
        }
        if (i == i4) {
            if (z) {
                return;
            }
            srfVar.n(false);
            return;
        }
        srfVar.onTouchEvent(null);
        int i6 = 0;
        while (true) {
            if (i6 >= arrayList2.size()) {
                i6 = 0;
                break;
            } else if (((zef) arrayList2.get(i6)).A == i3) {
                break;
            } else {
                i6++;
            }
        }
        srfVar.setPosition(i6);
        srfVar.J();
        srfVar.n(false);
        riaVar.s();
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = jq7.F3;
        long j = this.f;
        if ((i == i3 && j == 0) || (i == jq7.J3 && j != 0 && ((Long) objArr[0]).longValue() == j)) {
            a(true);
        }
    }

    public a89 getCurrentListView() {
        View currentView = this.b.getCurrentView();
        if (currentView instanceof lxa) {
            return ((lxa) currentView).a;
        }
        return null;
    }

    public FrameLayout getTabsContainer() {
        return this.d;
    }

    public srf getViewPager() {
        return this.b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        a(false);
        jq7.f(this.a).b(this, this.f == 0 ? jq7.F3 : jq7.J3);
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        jq7.f(this.a).n(this, this.f == 0 ? jq7.F3 : jq7.J3);
        super.onDetachedFromWindow();
    }

    public void setGlassEngine(n15 n15Var) {
        if (n15Var != null) {
            mxa mxaVar = this.c;
            if (mxaVar.h != n15Var) {
                mxaVar.h = n15Var;
                srf srfVar = this.b;
                n15Var.c(srfVar);
                for (View view : srfVar.getViewPages()) {
                    if (view instanceof lxa) {
                        n15Var.b(((lxa) view).a);
                    }
                }
            }
        }
    }
}

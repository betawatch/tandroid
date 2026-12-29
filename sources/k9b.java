// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class k9b extends LinearLayout implements ax7 {
    public final int a;
    public final qjf b;
    public final j9b c;
    public final FrameLayout d;
    public final fua e;
    public final long f;

    public k9b(Context context, int i, boolean z, long j, int i2, ule uleVar, fua fuaVar) {
        super(context);
        this.e = fuaVar;
        this.a = i;
        this.f = j;
        setOrientation(1);
        qjf qjfVar = fuaVar == null ? new qjf(context, null) : new eh9(context, uleVar, fuaVar);
        this.b = qjfVar;
        j9b j9bVar = new j9b(context, i, z, j, i2, uleVar);
        this.c = j9bVar;
        j9bVar.g = fuaVar == null ? null : (eh9) qjfVar;
        qjfVar.setAdapter(j9bVar);
        View l = qjfVar.l(fuaVar == null ? 3 : -2, true);
        View view = new View(context);
        ane.h(yle.X6, uleVar, view);
        if (fuaVar == null) {
            this.d = null;
            addView(l, euh.o(-1, 48));
            addView(view, new LinearLayout.LayoutParams(euh.z(-1.0f), euh.z(1.0f / nm.p)));
            setBackgroundColor(yle.u0(yle.b5, uleVar));
        } else {
            setClipChildren(false);
            setClipToPadding(false);
            FrameLayout frameLayout = new FrameLayout(context);
            this.d = frameLayout;
            frameLayout.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
            frameLayout.addView(l, euh.e(-1, 48, 48));
        }
        addView(qjfVar, euh.o(-1, -1));
    }

    public final void a(boolean z) {
        qjf qjfVar = this.b;
        fua fuaVar = this.e;
        j9b j9bVar = this.c;
        if (fuaVar == null) {
            j9bVar.i();
            qjfVar.n(z);
            return;
        }
        ArrayList arrayList = j9bVar.i;
        ArrayList arrayList2 = j9bVar.i;
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            i |= 1 << ((v6f) arrayList.get(i2)).A;
        }
        View currentView = qjfVar.getCurrentView();
        int i3 = currentView instanceof i9b ? ((i9b) currentView).d : 0;
        j9bVar.i();
        int i4 = 0;
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            i4 |= 1 << ((v6f) arrayList2.get(i5)).A;
        }
        if (i == i4) {
            if (z) {
                return;
            }
            qjfVar.n(false);
            return;
        }
        qjfVar.onTouchEvent(null);
        int i6 = 0;
        while (true) {
            if (i6 >= arrayList2.size()) {
                i6 = 0;
                break;
            } else if (((v6f) arrayList2.get(i6)).A == i3) {
                break;
            } else {
                i6++;
            }
        }
        qjfVar.setPosition(i6);
        qjfVar.J();
        qjfVar.n(false);
        fuaVar.s();
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ex7.F3;
        long j = this.f;
        if ((i == i3 && j == 0) || (i == ex7.J3 && j != 0 && ((Long) objArr[0]).longValue() == j)) {
            a(true);
        }
    }

    public ch9 getCurrentListView() {
        View currentView = this.b.getCurrentView();
        if (currentView instanceof i9b) {
            return ((i9b) currentView).a;
        }
        return null;
    }

    public FrameLayout getTabsContainer() {
        return this.d;
    }

    public qjf getViewPager() {
        return this.b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        a(false);
        ex7.f(this.a).b(this, this.f == 0 ? ex7.F3 : ex7.J3);
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ex7.f(this.a).n(this, this.f == 0 ? ex7.F3 : ex7.J3);
        super.onDetachedFromWindow();
    }

    public void setGlassEngine(d65 d65Var) {
        if (d65Var != null) {
            j9b j9bVar = this.c;
            if (j9bVar.h != d65Var) {
                j9bVar.h = d65Var;
                qjf qjfVar = this.b;
                d65Var.c(qjfVar);
                for (View view : qjfVar.getViewPages()) {
                    if (view instanceof i9b) {
                        d65Var.b(((i9b) view).a);
                    }
                }
            }
        }
    }
}

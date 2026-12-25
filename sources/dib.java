// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class dib extends LinearLayout implements r28 {
    public final int a;
    public final o4d b;
    public final cib c;
    public final FrameLayout d;
    public final s2b e;
    public final long f;

    public dib(Context context, int i, boolean z, long j, int i2, z6c z6cVar, s2b s2bVar) {
        super(context);
        this.e = s2bVar;
        this.a = i;
        this.f = j;
        setOrientation(1);
        o4d o4dVar = s2bVar == null ? new o4d(context, null) : new xn9(context, z6cVar, s2bVar);
        this.b = o4dVar;
        cib cibVar = new cib(context, i, z, j, i2, z6cVar);
        this.c = cibVar;
        cibVar.g = s2bVar == null ? null : (xn9) o4dVar;
        o4dVar.setAdapter(cibVar);
        View m = o4dVar.m(s2bVar == null ? 3 : -2, true);
        View view = new View(context);
        f8c.h(d7c.X6, z6cVar, view);
        if (s2bVar == null) {
            this.d = null;
            addView(m, eff.o(-1, 48));
            addView(view, new LinearLayout.LayoutParams(eff.z(-1.0f), eff.z(1.0f / cn.p)));
            setBackgroundColor(d7c.u0(d7c.b5, z6cVar));
        } else {
            setClipChildren(false);
            setClipToPadding(false);
            FrameLayout frameLayout = new FrameLayout(context);
            this.d = frameLayout;
            frameLayout.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
            frameLayout.addView(m, eff.e(-1, 48, 48));
        }
        addView(o4dVar, eff.o(-1, -1));
    }

    public final void a(boolean z) {
        o4d o4dVar = this.b;
        s2b s2bVar = this.e;
        cib cibVar = this.c;
        if (s2bVar == null) {
            cibVar.i();
            o4dVar.n(z);
            return;
        }
        ArrayList arrayList = cibVar.i;
        ArrayList arrayList2 = cibVar.i;
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            i |= 1 << ((yrc) arrayList.get(i2)).A;
        }
        View currentView = o4dVar.getCurrentView();
        int i3 = currentView instanceof bib ? ((bib) currentView).d : 0;
        cibVar.i();
        int i4 = 0;
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            i4 |= 1 << ((yrc) arrayList2.get(i5)).A;
        }
        if (i == i4) {
            if (z) {
                return;
            }
            o4dVar.n(false);
            return;
        }
        o4dVar.onTouchEvent(null);
        int i6 = 0;
        while (true) {
            if (i6 >= arrayList2.size()) {
                i6 = 0;
                break;
            } else if (((yrc) arrayList2.get(i6)).A == i3) {
                break;
            } else {
                i6++;
            }
        }
        o4dVar.setPosition(i6);
        o4dVar.J();
        o4dVar.n(false);
        s2bVar.s();
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = v28.F3;
        long j = this.f;
        if ((i == i3 && j == 0) || (i == v28.J3 && j != 0 && ((Long) objArr[0]).longValue() == j)) {
            a(true);
        }
    }

    public un9 getCurrentListView() {
        View currentView = this.b.getCurrentView();
        if (currentView instanceof bib) {
            return ((bib) currentView).a;
        }
        return null;
    }

    public FrameLayout getTabsContainer() {
        return this.d;
    }

    public o4d getViewPager() {
        return this.b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        a(false);
        v28.f(this.a).b(this, this.f == 0 ? v28.F3 : v28.J3);
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        v28.f(this.a).n(this, this.f == 0 ? v28.F3 : v28.J3);
        super.onDetachedFromWindow();
    }

    public void setGlassEngine(ia5 ia5Var) {
        if (ia5Var != null) {
            cib cibVar = this.c;
            if (cibVar.h != ia5Var) {
                cibVar.h = ia5Var;
                o4d o4dVar = this.b;
                ia5Var.c(o4dVar);
                for (View view : o4dVar.getViewPages()) {
                    if (view instanceof bib) {
                        ia5Var.b(((bib) view).a);
                    }
                }
            }
        }
    }
}

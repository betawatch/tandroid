// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class b7b extends LinearLayout implements ut7 {
    public final int a;
    public final tqc b;
    public final a7b c;
    public final FrameLayout d;
    public final gsa e;
    public final long f;

    public b7b(Context context, int i, boolean z, long j, int i2, nvb nvbVar, gsa gsaVar) {
        super(context);
        this.e = gsaVar;
        this.a = i;
        this.f = j;
        setOrientation(1);
        tqc tqcVar = gsaVar == null ? new tqc(context, null) : new fe9(context, nvbVar, gsaVar);
        this.b = tqcVar;
        a7b a7bVar = new a7b(context, i, z, j, i2, nvbVar);
        this.c = a7bVar;
        a7bVar.g = gsaVar == null ? null : (fe9) tqcVar;
        tqcVar.setAdapter(a7bVar);
        View k = tqcVar.k(gsaVar == null ? 3 : -2, true);
        View view = new View(context);
        qwb.h(svb.d7, nvbVar, view);
        if (gsaVar == null) {
            this.d = null;
            addView(k, n0f.o(-1, 48));
            addView(view, new LinearLayout.LayoutParams(n0f.z(-1.0f), n0f.z(1.0f / ul.p)));
            setBackgroundColor(svb.w0(svb.h5, nvbVar));
        } else {
            setClipChildren(false);
            setClipToPadding(false);
            FrameLayout frameLayout = new FrameLayout(context);
            this.d = frameLayout;
            frameLayout.setPadding(ul.M(4.0f), ul.M(4.0f), ul.M(4.0f), ul.M(4.0f));
            frameLayout.addView(k, n0f.e(-1, 48, 48));
        }
        addView(tqcVar, n0f.o(-1, -1));
    }

    public final void a(boolean z) {
        tqc tqcVar = this.b;
        gsa gsaVar = this.e;
        a7b a7bVar = this.c;
        if (gsaVar == null) {
            a7bVar.i();
            tqcVar.l(z);
            return;
        }
        ArrayList arrayList = a7bVar.i;
        ArrayList arrayList2 = a7bVar.i;
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            i |= 1 << ((yfc) arrayList.get(i2)).A;
        }
        View currentView = tqcVar.getCurrentView();
        int i3 = currentView instanceof z6b ? ((z6b) currentView).d : 0;
        a7bVar.i();
        int i4 = 0;
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            i4 |= 1 << ((yfc) arrayList2.get(i5)).A;
        }
        if (i == i4) {
            if (z) {
                return;
            }
            tqcVar.l(false);
            return;
        }
        tqcVar.onTouchEvent(null);
        int i6 = 0;
        while (true) {
            if (i6 >= arrayList2.size()) {
                i6 = 0;
                break;
            } else if (((yfc) arrayList2.get(i6)).A == i3) {
                break;
            } else {
                i6++;
            }
        }
        tqcVar.setPosition(i6);
        tqcVar.J();
        tqcVar.l(false);
        gsaVar.s();
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = yt7.C3;
        long j = this.f;
        if ((i == i3 && j == 0) || (i == yt7.G3 && j != 0 && ((Long) objArr[0]).longValue() == j)) {
            a(true);
        }
    }

    public ce9 getCurrentListView() {
        View currentView = this.b.getCurrentView();
        if (currentView instanceof z6b) {
            return ((z6b) currentView).a;
        }
        return null;
    }

    public FrameLayout getTabsContainer() {
        return this.d;
    }

    public tqc getViewPager() {
        return this.b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        a(false);
        yt7.f(this.a).b(this, this.f == 0 ? yt7.C3 : yt7.G3);
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        yt7.f(this.a).n(this, this.f == 0 ? yt7.C3 : yt7.G3);
        super.onDetachedFromWindow();
    }

    public void setGlassEngine(t25 t25Var) {
        if (t25Var != null) {
            a7b a7bVar = this.c;
            if (a7bVar.h != t25Var) {
                a7bVar.h = t25Var;
                tqc tqcVar = this.b;
                t25Var.c(tqcVar);
                for (View view : tqcVar.getViewPages()) {
                    if (view instanceof z6b) {
                        t25Var.b(((z6b) view).a);
                    }
                }
            }
        }
    }
}

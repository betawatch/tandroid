// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class ebb extends LinearLayout implements tw7 {
    public final int a;
    public final owc b;
    public final dbb c;
    public final FrameLayout d;
    public final bwa e;
    public final long f;

    public ebb(Context context, int i, boolean z, long j, int i2, k0c k0cVar, bwa bwaVar) {
        super(context);
        this.e = bwaVar;
        this.a = i;
        this.f = j;
        setOrientation(1);
        owc owcVar = bwaVar == null ? new owc(context, null) : new ei9(context, k0cVar, bwaVar);
        this.b = owcVar;
        dbb dbbVar = new dbb(context, i, z, j, i2, k0cVar);
        this.c = dbbVar;
        dbbVar.g = bwaVar == null ? null : (ei9) owcVar;
        owcVar.setAdapter(dbbVar);
        View n = owcVar.n(bwaVar == null ? 3 : -2, true);
        View view = new View(context);
        r1c.h(p0c.X6, k0cVar, view);
        if (bwaVar == null) {
            this.d = null;
            addView(n, o6f.o(-1, 48));
            addView(view, new LinearLayout.LayoutParams(o6f.z(-1.0f), o6f.z(1.0f / bm.p)));
            setBackgroundColor(p0c.u0(p0c.b5, k0cVar));
        } else {
            setClipChildren(false);
            setClipToPadding(false);
            FrameLayout frameLayout = new FrameLayout(context);
            this.d = frameLayout;
            frameLayout.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
            frameLayout.addView(n, o6f.e(-1, 48, 48));
        }
        addView(owcVar, o6f.o(-1, -1));
    }

    public final void a(boolean z) {
        owc owcVar = this.b;
        bwa bwaVar = this.e;
        dbb dbbVar = this.c;
        if (bwaVar == null) {
            dbbVar.i();
            owcVar.o(z);
            return;
        }
        ArrayList arrayList = dbbVar.i;
        ArrayList arrayList2 = dbbVar.i;
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            i |= 1 << ((ykc) arrayList.get(i2)).A;
        }
        View currentView = owcVar.getCurrentView();
        int i3 = currentView instanceof cbb ? ((cbb) currentView).d : 0;
        dbbVar.i();
        int i4 = 0;
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            i4 |= 1 << ((ykc) arrayList2.get(i5)).A;
        }
        if (i == i4) {
            if (z) {
                return;
            }
            owcVar.o(false);
            return;
        }
        owcVar.onTouchEvent(null);
        int i6 = 0;
        while (true) {
            if (i6 >= arrayList2.size()) {
                i6 = 0;
                break;
            } else if (((ykc) arrayList2.get(i6)).A == i3) {
                break;
            } else {
                i6++;
            }
        }
        owcVar.setPosition(i6);
        owcVar.J();
        owcVar.o(false);
        bwaVar.s();
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = xw7.F3;
        long j = this.f;
        if ((i == i3 && j == 0) || (i == xw7.J3 && j != 0 && ((Long) objArr[0]).longValue() == j)) {
            a(true);
        }
    }

    public bi9 getCurrentListView() {
        View currentView = this.b.getCurrentView();
        if (currentView instanceof cbb) {
            return ((cbb) currentView).a;
        }
        return null;
    }

    public FrameLayout getTabsContainer() {
        return this.d;
    }

    public owc getViewPager() {
        return this.b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        a(false);
        xw7.f(this.a).b(this, this.f == 0 ? xw7.F3 : xw7.J3);
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        xw7.f(this.a).n(this, this.f == 0 ? xw7.F3 : xw7.J3);
        super.onDetachedFromWindow();
    }

    public void setGlassEngine(x45 x45Var) {
        if (x45Var != null) {
            dbb dbbVar = this.c;
            if (dbbVar.h != x45Var) {
                dbbVar.h = x45Var;
                owc owcVar = this.b;
                x45Var.c(owcVar);
                for (View view : owcVar.getViewPages()) {
                    if (view instanceof cbb) {
                        x45Var.b(((cbb) view).a);
                    }
                }
            }
        }
    }
}

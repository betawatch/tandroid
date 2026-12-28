// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class r7b extends LinearLayout implements uv7 {
    public final int a;
    public final tff b;
    public final q7b c;
    public final FrameLayout d;
    public final msa e;
    public final long f;

    public r7b(Context context, int i, boolean z, long j, int i2, wie wieVar, msa msaVar) {
        super(context);
        this.e = msaVar;
        this.a = i;
        this.f = j;
        setOrientation(1);
        tff tffVar = msaVar == null ? new tff(context, null) : new mf9(context, wieVar, msaVar);
        this.b = tffVar;
        q7b q7bVar = new q7b(context, i, z, j, i2, wieVar);
        this.c = q7bVar;
        q7bVar.g = msaVar == null ? null : (mf9) tffVar;
        tffVar.setAdapter(q7bVar);
        View l = tffVar.l(msaVar == null ? 3 : -2, true);
        View view = new View(context);
        cke.h(aje.X6, wieVar, view);
        if (msaVar == null) {
            this.d = null;
            addView(l, nqh.o(-1, 48));
            addView(view, new LinearLayout.LayoutParams(nqh.z(-1.0f), nqh.z(1.0f / nm.p)));
            setBackgroundColor(aje.u0(aje.b5, wieVar));
        } else {
            setClipChildren(false);
            setClipToPadding(false);
            FrameLayout frameLayout = new FrameLayout(context);
            this.d = frameLayout;
            frameLayout.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
            frameLayout.addView(l, nqh.e(-1, 48, 48));
        }
        addView(tffVar, nqh.o(-1, -1));
    }

    public final void a(boolean z) {
        tff tffVar = this.b;
        msa msaVar = this.e;
        q7b q7bVar = this.c;
        if (msaVar == null) {
            q7bVar.i();
            tffVar.n(z);
            return;
        }
        ArrayList arrayList = q7bVar.i;
        ArrayList arrayList2 = q7bVar.i;
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            i |= 1 << ((d3f) arrayList.get(i2)).A;
        }
        View currentView = tffVar.getCurrentView();
        int i3 = currentView instanceof p7b ? ((p7b) currentView).d : 0;
        q7bVar.i();
        int i4 = 0;
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            i4 |= 1 << ((d3f) arrayList2.get(i5)).A;
        }
        if (i == i4) {
            if (z) {
                return;
            }
            tffVar.n(false);
            return;
        }
        tffVar.onTouchEvent(null);
        int i6 = 0;
        while (true) {
            if (i6 >= arrayList2.size()) {
                i6 = 0;
                break;
            } else if (((d3f) arrayList2.get(i6)).A == i3) {
                break;
            } else {
                i6++;
            }
        }
        tffVar.setPosition(i6);
        tffVar.J();
        tffVar.n(false);
        msaVar.s();
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = yv7.F3;
        long j = this.f;
        if ((i == i3 && j == 0) || (i == yv7.J3 && j != 0 && ((Long) objArr[0]).longValue() == j)) {
            a(true);
        }
    }

    public kf9 getCurrentListView() {
        View currentView = this.b.getCurrentView();
        if (currentView instanceof p7b) {
            return ((p7b) currentView).a;
        }
        return null;
    }

    public FrameLayout getTabsContainer() {
        return this.d;
    }

    public tff getViewPager() {
        return this.b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        a(false);
        yv7.f(this.a).b(this, this.f == 0 ? yv7.F3 : yv7.J3);
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        yv7.f(this.a).n(this, this.f == 0 ? yv7.F3 : yv7.J3);
        super.onDetachedFromWindow();
    }

    public void setGlassEngine(c65 c65Var) {
        if (c65Var != null) {
            q7b q7bVar = this.c;
            if (q7bVar.h != c65Var) {
                q7bVar.h = c65Var;
                tff tffVar = this.b;
                c65Var.c(tffVar);
                for (View view : tffVar.getViewPages()) {
                    if (view instanceof p7b) {
                        c65Var.b(((p7b) view).a);
                    }
                }
            }
        }
    }
}

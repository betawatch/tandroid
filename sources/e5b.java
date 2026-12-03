// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class e5b extends LinearLayout implements as7 {
    public final int a;
    public final woc b;
    public final d5b c;
    public final FrameLayout d;
    public final nqa e;
    public final long f;

    public e5b(Context context, int i, boolean z, long j, int i2, stb stbVar, nqa nqaVar) {
        super(context);
        this.e = nqaVar;
        this.a = i;
        this.f = j;
        setOrientation(1);
        woc wocVar = nqaVar == null ? new woc(context, null) : new qc9(context, stbVar, nqaVar);
        this.b = wocVar;
        d5b d5bVar = new d5b(context, i, z, j, i2, stbVar);
        this.c = d5bVar;
        d5bVar.g = nqaVar == null ? null : (qc9) wocVar;
        wocVar.setAdapter(d5bVar);
        View k = wocVar.k(nqaVar == null ? 3 : -2, true);
        View view = new View(context);
        uub.h(wtb.d7, stbVar, view);
        if (nqaVar == null) {
            this.d = null;
            addView(k, sye.o(-1, 48));
            addView(view, new LinearLayout.LayoutParams(sye.z(-1.0f), sye.z(1.0f / pl.p)));
            setBackgroundColor(wtb.v0(wtb.h5, stbVar));
        } else {
            setClipChildren(false);
            setClipToPadding(false);
            FrameLayout frameLayout = new FrameLayout(context);
            this.d = frameLayout;
            frameLayout.setPadding(pl.M(4.0f), pl.M(4.0f), pl.M(4.0f), pl.M(4.0f));
            frameLayout.addView(k, sye.e(-1, 48, 48));
        }
        addView(wocVar, sye.o(-1, -1));
    }

    public final void a(boolean z) {
        woc wocVar = this.b;
        nqa nqaVar = this.e;
        d5b d5bVar = this.c;
        if (nqaVar == null) {
            d5bVar.i();
            wocVar.l(z);
            return;
        }
        ArrayList arrayList = d5bVar.i;
        ArrayList arrayList2 = d5bVar.i;
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            i |= 1 << ((cec) arrayList.get(i2)).A;
        }
        View currentView = wocVar.getCurrentView();
        int i3 = currentView instanceof c5b ? ((c5b) currentView).d : 0;
        d5bVar.i();
        int i4 = 0;
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            i4 |= 1 << ((cec) arrayList2.get(i5)).A;
        }
        if (i == i4) {
            if (z) {
                return;
            }
            wocVar.l(false);
            return;
        }
        wocVar.onTouchEvent(null);
        int i6 = 0;
        while (true) {
            if (i6 >= arrayList2.size()) {
                i6 = 0;
                break;
            } else if (((cec) arrayList2.get(i6)).A == i3) {
                break;
            } else {
                i6++;
            }
        }
        wocVar.setPosition(i6);
        wocVar.I();
        wocVar.l(false);
        nqaVar.s();
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = es7.A3;
        long j = this.f;
        if ((i == i3 && j == 0) || (i == es7.E3 && j != 0 && ((Long) objArr[0]).longValue() == j)) {
            a(true);
        }
    }

    public mc9 getCurrentListView() {
        View currentView = this.b.getCurrentView();
        if (currentView instanceof c5b) {
            return ((c5b) currentView).a;
        }
        return null;
    }

    public FrameLayout getTabsContainer() {
        return this.d;
    }

    public woc getViewPager() {
        return this.b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        a(false);
        es7.f(this.a).b(this, this.f == 0 ? es7.A3 : es7.E3);
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        es7.f(this.a).n(this, this.f == 0 ? es7.A3 : es7.E3);
        super.onDetachedFromWindow();
    }

    public void setGlassEngine(f25 f25Var) {
        if (f25Var != null) {
            d5b d5bVar = this.c;
            if (d5bVar.h != f25Var) {
                d5bVar.h = f25Var;
                woc wocVar = this.b;
                f25Var.c(wocVar);
                for (View view : wocVar.getViewPages()) {
                    if (view instanceof c5b) {
                        f25Var.b(((c5b) view).a);
                    }
                }
            }
        }
    }
}

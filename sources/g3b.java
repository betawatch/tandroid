// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class g3b extends LinearLayout implements hq7 {
    public final int a;
    public final umc b;
    public final f3b c;
    public final FrameLayout d;
    public final poa e;
    public final long f;

    public g3b(Context context, int i, boolean z, long j, int i2, trb trbVar, poa poaVar) {
        super(context);
        this.e = poaVar;
        this.a = i;
        this.f = j;
        setOrientation(1);
        umc umcVar = poaVar == null ? new umc(context, null) : new va9(context, trbVar, poaVar);
        this.b = umcVar;
        f3b f3bVar = new f3b(context, i, z, j, i2, trbVar);
        this.c = f3bVar;
        f3bVar.g = poaVar == null ? null : (va9) umcVar;
        umcVar.setAdapter(f3bVar);
        View l = umcVar.l(poaVar == null ? 3 : -2, true);
        View view = new View(context);
        vsb.h(xrb.d7, trbVar, view);
        if (poaVar == null) {
            this.d = null;
            addView(l, rwe.o(-1, 48));
            addView(view, new LinearLayout.LayoutParams(rwe.z(-1.0f), rwe.z(1.0f / hl.p)));
            setBackgroundColor(xrb.v0(xrb.h5, trbVar));
        } else {
            setClipChildren(false);
            setClipToPadding(false);
            FrameLayout frameLayout = new FrameLayout(context);
            this.d = frameLayout;
            frameLayout.setPadding(hl.M(4.0f), hl.M(4.0f), hl.M(4.0f), hl.M(4.0f));
            frameLayout.addView(l, rwe.e(-1, 48, 48));
        }
        addView(umcVar, rwe.o(-1, -1));
    }

    public final void a(boolean z) {
        umc umcVar = this.b;
        poa poaVar = this.e;
        f3b f3bVar = this.c;
        if (poaVar == null) {
            f3bVar.i();
            umcVar.m(z);
            return;
        }
        ArrayList arrayList = f3bVar.i;
        ArrayList arrayList2 = f3bVar.i;
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            i |= 1 << ((acc) arrayList.get(i2)).A;
        }
        View currentView = umcVar.getCurrentView();
        int i3 = currentView instanceof e3b ? ((e3b) currentView).d : 0;
        f3bVar.i();
        int i4 = 0;
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            i4 |= 1 << ((acc) arrayList2.get(i5)).A;
        }
        if (i == i4) {
            if (z) {
                return;
            }
            umcVar.m(false);
            return;
        }
        umcVar.onTouchEvent(null);
        int i6 = 0;
        while (true) {
            if (i6 >= arrayList2.size()) {
                i6 = 0;
                break;
            } else if (((acc) arrayList2.get(i6)).A == i3) {
                break;
            } else {
                i6++;
            }
        }
        umcVar.setPosition(i6);
        umcVar.K();
        umcVar.m(false);
        poaVar.s();
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = lq7.A3;
        long j = this.f;
        if ((i == i3 && j == 0) || (i == lq7.E3 && j != 0 && ((Long) objArr[0]).longValue() == j)) {
            a(true);
        }
    }

    public ra9 getCurrentListView() {
        View currentView = this.b.getCurrentView();
        if (currentView instanceof e3b) {
            return ((e3b) currentView).a;
        }
        return null;
    }

    public FrameLayout getTabsContainer() {
        return this.d;
    }

    public umc getViewPager() {
        return this.b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        a(false);
        lq7.f(this.a).b(this, this.f == 0 ? lq7.A3 : lq7.E3);
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        lq7.f(this.a).n(this, this.f == 0 ? lq7.A3 : lq7.E3);
        super.onDetachedFromWindow();
    }

    public void setGlassEngine(n05 n05Var) {
        if (n05Var != null) {
            f3b f3bVar = this.c;
            if (f3bVar.h != n05Var) {
                f3bVar.h = n05Var;
                umc umcVar = this.b;
                n05Var.c(umcVar);
                for (View view : umcVar.getViewPages()) {
                    if (view instanceof e3b) {
                        n05Var.b(((e3b) view).a);
                    }
                }
            }
        }
    }
}

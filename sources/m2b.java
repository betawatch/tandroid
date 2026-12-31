// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class m2b extends LinearLayout implements ss7 {
    public final int a;
    public final urf b;
    public final l2b c;
    public final FrameLayout d;
    public final ona e;
    public final long f;

    public m2b(Context context, int i, boolean z, long j, int i2, wue wueVar, ona onaVar) {
        super(context);
        this.e = onaVar;
        this.a = i;
        this.f = j;
        setOrientation(1);
        urf urfVar = onaVar == null ? new urf(context, null) : new tb9(context, wueVar, onaVar);
        this.b = urfVar;
        l2b l2bVar = new l2b(context, i, z, j, i2, wueVar);
        this.c = l2bVar;
        l2bVar.g = onaVar == null ? null : (tb9) urfVar;
        urfVar.setAdapter(l2bVar);
        View k = urfVar.k(onaVar == null ? 3 : -2, true);
        View view = new View(context);
        bwe.h(ave.X6, wueVar, view);
        if (onaVar == null) {
            this.d = null;
            addView(k, g2i.o(-1, 48));
            addView(view, new LinearLayout.LayoutParams(g2i.z(-1.0f), g2i.z(1.0f / pm.p)));
            setBackgroundColor(ave.u0(ave.b5, wueVar));
        } else {
            setClipChildren(false);
            setClipToPadding(false);
            FrameLayout frameLayout = new FrameLayout(context);
            this.d = frameLayout;
            frameLayout.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(4.0f), pm.M(4.0f));
            frameLayout.addView(k, g2i.e(-1, 48, 48));
        }
        addView(urfVar, g2i.o(-1, -1));
    }

    public final void a(boolean z) {
        urf urfVar = this.b;
        ona onaVar = this.e;
        l2b l2bVar = this.c;
        if (onaVar == null) {
            l2bVar.i();
            urfVar.l(z);
            return;
        }
        ArrayList arrayList = l2bVar.i;
        ArrayList arrayList2 = l2bVar.i;
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            i |= 1 << ((aff) arrayList.get(i2)).A;
        }
        View currentView = urfVar.getCurrentView();
        int i3 = currentView instanceof k2b ? ((k2b) currentView).d : 0;
        l2bVar.i();
        int i4 = 0;
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            i4 |= 1 << ((aff) arrayList2.get(i5)).A;
        }
        if (i == i4) {
            if (z) {
                return;
            }
            urfVar.l(false);
            return;
        }
        urfVar.onTouchEvent(null);
        int i6 = 0;
        while (true) {
            if (i6 >= arrayList2.size()) {
                i6 = 0;
                break;
            } else if (((aff) arrayList2.get(i6)).A == i3) {
                break;
            } else {
                i6++;
            }
        }
        urfVar.setPosition(i6);
        urfVar.I();
        urfVar.l(false);
        onaVar.s();
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ws7.F3;
        long j = this.f;
        if ((i == i3 && j == 0) || (i == ws7.J3 && j != 0 && ((Long) objArr[0]).longValue() == j)) {
            a(true);
        }
    }

    public rb9 getCurrentListView() {
        View currentView = this.b.getCurrentView();
        if (currentView instanceof k2b) {
            return ((k2b) currentView).a;
        }
        return null;
    }

    public FrameLayout getTabsContainer() {
        return this.d;
    }

    public urf getViewPager() {
        return this.b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        a(false);
        ws7.f(this.a).b(this, this.f == 0 ? ws7.F3 : ws7.J3);
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ws7.f(this.a).n(this, this.f == 0 ? ws7.F3 : ws7.J3);
        super.onDetachedFromWindow();
    }

    public void setGlassEngine(j35 j35Var) {
        if (j35Var != null) {
            l2b l2bVar = this.c;
            if (l2bVar.h != j35Var) {
                l2bVar.h = j35Var;
                urf urfVar = this.b;
                j35Var.c(urfVar);
                for (View view : urfVar.getViewPages()) {
                    if (view instanceof k2b) {
                        j35Var.b(((k2b) view).a);
                    }
                }
            }
        }
    }
}

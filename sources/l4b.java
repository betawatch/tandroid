// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class l4b extends LinearLayout implements kr7 {
    public final int a;
    public final boc b;
    public final k4b c;
    public final FrameLayout d;
    public final xpa e;
    public final long f;

    public l4b(Context context, int i, boolean z, long j, int i2, atb atbVar, xpa xpaVar) {
        super(context);
        this.e = xpaVar;
        this.a = i;
        this.f = j;
        setOrientation(1);
        boc bocVar = xpaVar == null ? new boc(context, null) : new zb9(context, atbVar, xpaVar);
        this.b = bocVar;
        k4b k4bVar = new k4b(context, i, z, j, i2, atbVar);
        this.c = k4bVar;
        k4bVar.g = xpaVar == null ? null : (zb9) bocVar;
        bocVar.setAdapter(k4bVar);
        View k = bocVar.k(xpaVar == null ? 3 : -2, true);
        View view = new View(context);
        cub.h(etb.d7, atbVar, view);
        if (xpaVar == null) {
            this.d = null;
            addView(k, vxe.o(-1, 48));
            addView(view, new LinearLayout.LayoutParams(vxe.z(-1.0f), vxe.z(1.0f / gl.p)));
            setBackgroundColor(etb.v0(etb.h5, atbVar));
        } else {
            setClipChildren(false);
            setClipToPadding(false);
            FrameLayout frameLayout = new FrameLayout(context);
            this.d = frameLayout;
            frameLayout.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
            frameLayout.addView(k, vxe.e(-1, 48, 48));
        }
        addView(bocVar, vxe.o(-1, -1));
    }

    public final void a(boolean z) {
        boc bocVar = this.b;
        xpa xpaVar = this.e;
        k4b k4bVar = this.c;
        if (xpaVar == null) {
            k4bVar.i();
            bocVar.l(z);
            return;
        }
        ArrayList arrayList = k4bVar.i;
        ArrayList arrayList2 = k4bVar.i;
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            i |= 1 << ((hdc) arrayList.get(i2)).A;
        }
        View currentView = bocVar.getCurrentView();
        int i3 = currentView instanceof j4b ? ((j4b) currentView).d : 0;
        k4bVar.i();
        int i4 = 0;
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            i4 |= 1 << ((hdc) arrayList2.get(i5)).A;
        }
        if (i == i4) {
            if (z) {
                return;
            }
            bocVar.l(false);
            return;
        }
        bocVar.onTouchEvent(null);
        int i6 = 0;
        while (true) {
            if (i6 >= arrayList2.size()) {
                i6 = 0;
                break;
            } else if (((hdc) arrayList2.get(i6)).A == i3) {
                break;
            } else {
                i6++;
            }
        }
        bocVar.setPosition(i6);
        bocVar.J();
        bocVar.l(false);
        xpaVar.s();
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = or7.A3;
        long j = this.f;
        if ((i == i3 && j == 0) || (i == or7.E3 && j != 0 && ((Long) objArr[0]).longValue() == j)) {
            a(true);
        }
    }

    public ub9 getCurrentListView() {
        View currentView = this.b.getCurrentView();
        if (currentView instanceof j4b) {
            return ((j4b) currentView).a;
        }
        return null;
    }

    public FrameLayout getTabsContainer() {
        return this.d;
    }

    public boc getViewPager() {
        return this.b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        a(false);
        or7.f(this.a).b(this, this.f == 0 ? or7.A3 : or7.E3);
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        or7.f(this.a).n(this, this.f == 0 ? or7.A3 : or7.E3);
        super.onDetachedFromWindow();
    }

    public void setGlassEngine(j15 j15Var) {
        if (j15Var != null) {
            k4b k4bVar = this.c;
            if (k4bVar.h != j15Var) {
                k4bVar.h = j15Var;
                boc bocVar = this.b;
                j15Var.c(bocVar);
                for (View view : bocVar.getViewPages()) {
                    if (view instanceof j4b) {
                        j15Var.b(((j4b) view).a);
                    }
                }
            }
        }
    }
}

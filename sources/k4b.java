// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class k4b extends LinearLayout implements jr7 {
    public final int a;
    public final xnc b;
    public final j4b c;
    public final FrameLayout d;
    public final wpa e;
    public final long f;

    public k4b(Context context, int i, boolean z, long j, int i2, ysb ysbVar, wpa wpaVar) {
        super(context);
        this.e = wpaVar;
        this.a = i;
        this.f = j;
        setOrientation(1);
        xnc xncVar = wpaVar == null ? new xnc(context, null) : new yb9(context, ysbVar, wpaVar);
        this.b = xncVar;
        j4b j4bVar = new j4b(context, i, z, j, i2, ysbVar);
        this.c = j4bVar;
        j4bVar.g = wpaVar == null ? null : (yb9) xncVar;
        xncVar.setAdapter(j4bVar);
        View k = xncVar.k(wpaVar == null ? 3 : -2, true);
        View view = new View(context);
        aub.h(ctb.d7, ysbVar, view);
        if (wpaVar == null) {
            this.d = null;
            addView(k, uxe.o(-1, 48));
            addView(view, new LinearLayout.LayoutParams(uxe.z(-1.0f), uxe.z(1.0f / gl.p)));
            setBackgroundColor(ctb.v0(ctb.h5, ysbVar));
        } else {
            setClipChildren(false);
            setClipToPadding(false);
            FrameLayout frameLayout = new FrameLayout(context);
            this.d = frameLayout;
            frameLayout.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
            frameLayout.addView(k, uxe.e(-1, 48, 48));
        }
        addView(xncVar, uxe.o(-1, -1));
    }

    public final void a(boolean z) {
        xnc xncVar = this.b;
        wpa wpaVar = this.e;
        j4b j4bVar = this.c;
        if (wpaVar == null) {
            j4bVar.i();
            xncVar.l(z);
            return;
        }
        ArrayList arrayList = j4bVar.i;
        ArrayList arrayList2 = j4bVar.i;
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            i |= 1 << ((fdc) arrayList.get(i2)).A;
        }
        View currentView = xncVar.getCurrentView();
        int i3 = currentView instanceof i4b ? ((i4b) currentView).d : 0;
        j4bVar.i();
        int i4 = 0;
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            i4 |= 1 << ((fdc) arrayList2.get(i5)).A;
        }
        if (i == i4) {
            if (z) {
                return;
            }
            xncVar.l(false);
            return;
        }
        xncVar.onTouchEvent(null);
        int i6 = 0;
        while (true) {
            if (i6 >= arrayList2.size()) {
                i6 = 0;
                break;
            } else if (((fdc) arrayList2.get(i6)).A == i3) {
                break;
            } else {
                i6++;
            }
        }
        xncVar.setPosition(i6);
        xncVar.J();
        xncVar.l(false);
        wpaVar.s();
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = nr7.A3;
        long j = this.f;
        if ((i == i3 && j == 0) || (i == nr7.E3 && j != 0 && ((Long) objArr[0]).longValue() == j)) {
            a(true);
        }
    }

    public tb9 getCurrentListView() {
        View currentView = this.b.getCurrentView();
        if (currentView instanceof i4b) {
            return ((i4b) currentView).a;
        }
        return null;
    }

    public FrameLayout getTabsContainer() {
        return this.d;
    }

    public xnc getViewPager() {
        return this.b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        a(false);
        nr7.f(this.a).b(this, this.f == 0 ? nr7.A3 : nr7.E3);
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        nr7.f(this.a).n(this, this.f == 0 ? nr7.A3 : nr7.E3);
        super.onDetachedFromWindow();
    }

    public void setGlassEngine(k15 k15Var) {
        if (k15Var != null) {
            j4b j4bVar = this.c;
            if (j4bVar.h != k15Var) {
                j4bVar.h = k15Var;
                xnc xncVar = this.b;
                k15Var.c(xncVar);
                for (View view : xncVar.getViewPages()) {
                    if (view instanceof i4b) {
                        k15Var.b(((i4b) view).a);
                    }
                }
            }
        }
    }
}

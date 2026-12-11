// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class s7b extends LinearLayout implements nu7 {
    public final int a;
    public final crc b;
    public final r7b c;
    public final FrameLayout d;
    public final vsa e;
    public final long f;

    public s7b(Context context, int i, boolean z, long j, int i2, ewb ewbVar, vsa vsaVar) {
        super(context);
        this.e = vsaVar;
        this.a = i;
        this.f = j;
        setOrientation(1);
        crc crcVar = vsaVar == null ? new crc(context, null) : new bf9(context, ewbVar, vsaVar);
        this.b = crcVar;
        r7b r7bVar = new r7b(context, i, z, j, i2, ewbVar);
        this.c = r7bVar;
        r7bVar.g = vsaVar == null ? null : (bf9) crcVar;
        crcVar.setAdapter(r7bVar);
        View k = crcVar.k(vsaVar == null ? 3 : -2, true);
        View view = new View(context);
        hxb.h(jwb.d7, ewbVar, view);
        if (vsaVar == null) {
            this.d = null;
            addView(k, b1f.o(-1, 48));
            addView(view, new LinearLayout.LayoutParams(b1f.z(-1.0f), b1f.z(1.0f / am.p)));
            setBackgroundColor(jwb.w0(jwb.h5, ewbVar));
        } else {
            setClipChildren(false);
            setClipToPadding(false);
            FrameLayout frameLayout = new FrameLayout(context);
            this.d = frameLayout;
            frameLayout.setPadding(am.M(4.0f), am.M(4.0f), am.M(4.0f), am.M(4.0f));
            frameLayout.addView(k, b1f.e(-1, 48, 48));
        }
        addView(crcVar, b1f.o(-1, -1));
    }

    public final void a(boolean z) {
        crc crcVar = this.b;
        vsa vsaVar = this.e;
        r7b r7bVar = this.c;
        if (vsaVar == null) {
            r7bVar.i();
            crcVar.l(z);
            return;
        }
        ArrayList arrayList = r7bVar.i;
        ArrayList arrayList2 = r7bVar.i;
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            i |= 1 << ((ggc) arrayList.get(i2)).A;
        }
        View currentView = crcVar.getCurrentView();
        int i3 = currentView instanceof q7b ? ((q7b) currentView).d : 0;
        r7bVar.i();
        int i4 = 0;
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            i4 |= 1 << ((ggc) arrayList2.get(i5)).A;
        }
        if (i == i4) {
            if (z) {
                return;
            }
            crcVar.l(false);
            return;
        }
        crcVar.onTouchEvent(null);
        int i6 = 0;
        while (true) {
            if (i6 >= arrayList2.size()) {
                i6 = 0;
                break;
            } else if (((ggc) arrayList2.get(i6)).A == i3) {
                break;
            } else {
                i6++;
            }
        }
        crcVar.setPosition(i6);
        crcVar.I();
        crcVar.l(false);
        vsaVar.s();
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ru7.C3;
        long j = this.f;
        if ((i == i3 && j == 0) || (i == ru7.G3 && j != 0 && ((Long) objArr[0]).longValue() == j)) {
            a(true);
        }
    }

    public ye9 getCurrentListView() {
        View currentView = this.b.getCurrentView();
        if (currentView instanceof q7b) {
            return ((q7b) currentView).a;
        }
        return null;
    }

    public FrameLayout getTabsContainer() {
        return this.d;
    }

    public crc getViewPager() {
        return this.b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        a(false);
        ru7.f(this.a).b(this, this.f == 0 ? ru7.C3 : ru7.G3);
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ru7.f(this.a).n(this, this.f == 0 ? ru7.C3 : ru7.G3);
        super.onDetachedFromWindow();
    }

    public void setGlassEngine(y35 y35Var) {
        if (y35Var != null) {
            r7b r7bVar = this.c;
            if (r7bVar.h != y35Var) {
                r7bVar.h = y35Var;
                crc crcVar = this.b;
                y35Var.c(crcVar);
                for (View view : crcVar.getViewPages()) {
                    if (view instanceof q7b) {
                        y35Var.b(((q7b) view).a);
                    }
                }
            }
        }
    }
}

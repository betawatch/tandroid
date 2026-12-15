// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class i9b extends LinearLayout implements nv7 {
    public final int a;
    public final dtc b;
    public final h9b c;
    public final FrameLayout d;
    public final hua e;
    public final long f;

    public i9b(Context context, int i, boolean z, long j, int i2, yxb yxbVar, hua huaVar) {
        super(context);
        this.e = huaVar;
        this.a = i;
        this.f = j;
        setOrientation(1);
        dtc dtcVar = huaVar == null ? new dtc(context, null) : new gg9(context, yxbVar, huaVar);
        this.b = dtcVar;
        h9b h9bVar = new h9b(context, i, z, j, i2, yxbVar);
        this.c = h9bVar;
        h9bVar.g = huaVar == null ? null : (gg9) dtcVar;
        dtcVar.setAdapter(h9bVar);
        View l = dtcVar.l(huaVar == null ? 3 : -2, true);
        View view = new View(context);
        ezb.h(cyb.X6, yxbVar, view);
        if (huaVar == null) {
            this.d = null;
            addView(l, h3f.o(-1, 48));
            addView(view, new LinearLayout.LayoutParams(h3f.z(-1.0f), h3f.z(1.0f / bm.p)));
            setBackgroundColor(cyb.u0(cyb.b5, yxbVar));
        } else {
            setClipChildren(false);
            setClipToPadding(false);
            FrameLayout frameLayout = new FrameLayout(context);
            this.d = frameLayout;
            frameLayout.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
            frameLayout.addView(l, h3f.e(-1, 48, 48));
        }
        addView(dtcVar, h3f.o(-1, -1));
    }

    public final void a(boolean z) {
        dtc dtcVar = this.b;
        hua huaVar = this.e;
        h9b h9bVar = this.c;
        if (huaVar == null) {
            h9bVar.i();
            dtcVar.m(z);
            return;
        }
        ArrayList arrayList = h9bVar.i;
        ArrayList arrayList2 = h9bVar.i;
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            i |= 1 << ((gic) arrayList.get(i2)).A;
        }
        View currentView = dtcVar.getCurrentView();
        int i3 = currentView instanceof g9b ? ((g9b) currentView).d : 0;
        h9bVar.i();
        int i4 = 0;
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            i4 |= 1 << ((gic) arrayList2.get(i5)).A;
        }
        if (i == i4) {
            if (z) {
                return;
            }
            dtcVar.m(false);
            return;
        }
        dtcVar.onTouchEvent(null);
        int i6 = 0;
        while (true) {
            if (i6 >= arrayList2.size()) {
                i6 = 0;
                break;
            } else if (((gic) arrayList2.get(i6)).A == i3) {
                break;
            } else {
                i6++;
            }
        }
        dtcVar.setPosition(i6);
        dtcVar.J();
        dtcVar.m(false);
        huaVar.s();
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = rv7.C3;
        long j = this.f;
        if ((i == i3 && j == 0) || (i == rv7.G3 && j != 0 && ((Long) objArr[0]).longValue() == j)) {
            a(true);
        }
    }

    public dg9 getCurrentListView() {
        View currentView = this.b.getCurrentView();
        if (currentView instanceof g9b) {
            return ((g9b) currentView).a;
        }
        return null;
    }

    public FrameLayout getTabsContainer() {
        return this.d;
    }

    public dtc getViewPager() {
        return this.b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        a(false);
        rv7.f(this.a).b(this, this.f == 0 ? rv7.C3 : rv7.G3);
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        rv7.f(this.a).n(this, this.f == 0 ? rv7.C3 : rv7.G3);
        super.onDetachedFromWindow();
    }

    public void setGlassEngine(l45 l45Var) {
        if (l45Var != null) {
            h9b h9bVar = this.c;
            if (h9bVar.h != l45Var) {
                h9bVar.h = l45Var;
                dtc dtcVar = this.b;
                l45Var.c(dtcVar);
                for (View view : dtcVar.getViewPages()) {
                    if (view instanceof g9b) {
                        l45Var.b(((g9b) view).a);
                    }
                }
            }
        }
    }
}

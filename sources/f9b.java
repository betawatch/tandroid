// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class f9b extends LinearLayout implements kv7 {
    public final int a;
    public final vsc b;
    public final e9b c;
    public final FrameLayout d;
    public final eua e;
    public final long f;

    public f9b(Context context, int i, boolean z, long j, int i2, rxb rxbVar, eua euaVar) {
        super(context);
        this.e = euaVar;
        this.a = i;
        this.f = j;
        setOrientation(1);
        vsc vscVar = euaVar == null ? new vsc(context, null) : new dg9(context, rxbVar, euaVar);
        this.b = vscVar;
        e9b e9bVar = new e9b(context, i, z, j, i2, rxbVar);
        this.c = e9bVar;
        e9bVar.g = euaVar == null ? null : (dg9) vscVar;
        vscVar.setAdapter(e9bVar);
        View l = vscVar.l(euaVar == null ? 3 : -2, true);
        View view = new View(context);
        xyb.h(vxb.X6, rxbVar, view);
        if (euaVar == null) {
            this.d = null;
            addView(l, x2f.o(-1, 48));
            addView(view, new LinearLayout.LayoutParams(x2f.z(-1.0f), x2f.z(1.0f / bm.p)));
            setBackgroundColor(vxb.u0(vxb.b5, rxbVar));
        } else {
            setClipChildren(false);
            setClipToPadding(false);
            FrameLayout frameLayout = new FrameLayout(context);
            this.d = frameLayout;
            frameLayout.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
            frameLayout.addView(l, x2f.e(-1, 48, 48));
        }
        addView(vscVar, x2f.o(-1, -1));
    }

    public final void a(boolean z) {
        vsc vscVar = this.b;
        eua euaVar = this.e;
        e9b e9bVar = this.c;
        if (euaVar == null) {
            e9bVar.i();
            vscVar.m(z);
            return;
        }
        ArrayList arrayList = e9bVar.i;
        ArrayList arrayList2 = e9bVar.i;
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            i |= 1 << ((zhc) arrayList.get(i2)).A;
        }
        View currentView = vscVar.getCurrentView();
        int i3 = currentView instanceof d9b ? ((d9b) currentView).d : 0;
        e9bVar.i();
        int i4 = 0;
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            i4 |= 1 << ((zhc) arrayList2.get(i5)).A;
        }
        if (i == i4) {
            if (z) {
                return;
            }
            vscVar.m(false);
            return;
        }
        vscVar.onTouchEvent(null);
        int i6 = 0;
        while (true) {
            if (i6 >= arrayList2.size()) {
                i6 = 0;
                break;
            } else if (((zhc) arrayList2.get(i6)).A == i3) {
                break;
            } else {
                i6++;
            }
        }
        vscVar.setPosition(i6);
        vscVar.J();
        vscVar.m(false);
        euaVar.s();
    }

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ov7.C3;
        long j = this.f;
        if ((i == i3 && j == 0) || (i == ov7.G3 && j != 0 && ((Long) objArr[0]).longValue() == j)) {
            a(true);
        }
    }

    public ag9 getCurrentListView() {
        View currentView = this.b.getCurrentView();
        if (currentView instanceof d9b) {
            return ((d9b) currentView).a;
        }
        return null;
    }

    public FrameLayout getTabsContainer() {
        return this.d;
    }

    public vsc getViewPager() {
        return this.b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        a(false);
        ov7.f(this.a).b(this, this.f == 0 ? ov7.C3 : ov7.G3);
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ov7.f(this.a).n(this, this.f == 0 ? ov7.C3 : ov7.G3);
        super.onDetachedFromWindow();
    }

    public void setGlassEngine(j45 j45Var) {
        if (j45Var != null) {
            e9b e9bVar = this.c;
            if (e9bVar.h != j45Var) {
                e9bVar.h = j45Var;
                vsc vscVar = this.b;
                j45Var.c(vscVar);
                for (View view : vscVar.getViewPages()) {
                    if (view instanceof d9b) {
                        j45Var.b(((d9b) view).a);
                    }
                }
            }
        }
    }
}

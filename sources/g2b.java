// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class g2b extends LinearLayout implements kp7 {
    public final int a;
    public final xlc b;
    public final f2b c;
    public final FrameLayout d;
    public final rna e;
    public final long f;

    public g2b(Context context, int i, boolean z, long j, int i2, wqb wqbVar, rna rnaVar) {
        super(context);
        this.e = rnaVar;
        this.a = i;
        this.f = j;
        setOrientation(1);
        xlc xlcVar = rnaVar == null ? new xlc(context, null) : new y99(context, wqbVar, rnaVar);
        this.b = xlcVar;
        f2b f2bVar = new f2b(context, i, z, j, i2, wqbVar);
        this.c = f2bVar;
        f2bVar.g = rnaVar == null ? null : (y99) xlcVar;
        xlcVar.setAdapter(f2bVar);
        View l = xlcVar.l(rnaVar == null ? 3 : -2, true);
        View view = new View(context);
        asb.h(brb.d7, wqbVar, view);
        if (rnaVar == null) {
            this.d = null;
            addView(l, dve.o(-1, 48));
            addView(view, new LinearLayout.LayoutParams(dve.z(-1.0f), dve.z(1.0f / hm.p)));
            setBackgroundColor(brb.v0(brb.h5, wqbVar));
        } else {
            setClipChildren(false);
            setClipToPadding(false);
            FrameLayout frameLayout = new FrameLayout(context);
            this.d = frameLayout;
            frameLayout.setPadding(hm.L(4.0f), hm.L(4.0f), hm.L(4.0f), hm.L(4.0f));
            frameLayout.addView(l, dve.e(-1, 48, 48));
        }
        addView(xlcVar, dve.o(-1, -1));
    }

    public final void a(boolean z) {
        xlc xlcVar = this.b;
        rna rnaVar = this.e;
        f2b f2bVar = this.c;
        if (rnaVar == null) {
            f2bVar.i();
            xlcVar.m(z);
            return;
        }
        ArrayList arrayList = f2bVar.i;
        ArrayList arrayList2 = f2bVar.i;
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            i |= 1 << ((ebc) arrayList.get(i2)).A;
        }
        View currentView = xlcVar.getCurrentView();
        int i3 = currentView instanceof e2b ? ((e2b) currentView).d : 0;
        f2bVar.i();
        int i4 = 0;
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            i4 |= 1 << ((ebc) arrayList2.get(i5)).A;
        }
        if (i == i4) {
            if (z) {
                return;
            }
            xlcVar.m(false);
            return;
        }
        xlcVar.onTouchEvent(null);
        int i6 = 0;
        while (true) {
            if (i6 >= arrayList2.size()) {
                i6 = 0;
                break;
            } else if (((ebc) arrayList2.get(i6)).A == i3) {
                break;
            } else {
                i6++;
            }
        }
        xlcVar.setPosition(i6);
        xlcVar.K();
        xlcVar.m(false);
        rnaVar.s();
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = op7.A3;
        long j = this.f;
        if ((i == i3 && j == 0) || (i == op7.E3 && j != 0 && ((Long) objArr[0]).longValue() == j)) {
            a(true);
        }
    }

    public u99 getCurrentListView() {
        View currentView = this.b.getCurrentView();
        if (currentView instanceof e2b) {
            return ((e2b) currentView).a;
        }
        return null;
    }

    public FrameLayout getTabsContainer() {
        return this.d;
    }

    public xlc getViewPager() {
        return this.b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        a(false);
        op7.f(this.a).b(this, this.f == 0 ? op7.A3 : op7.E3);
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        op7.f(this.a).n(this, this.f == 0 ? op7.A3 : op7.E3);
        super.onDetachedFromWindow();
    }

    public void setGlassEngine(o05 o05Var) {
        if (o05Var != null) {
            f2b f2bVar = this.c;
            if (f2bVar.h != o05Var) {
                f2bVar.h = o05Var;
                xlc xlcVar = this.b;
                o05Var.c(xlcVar);
                for (View view : xlcVar.getViewPages()) {
                    if (view instanceof e2b) {
                        o05Var.b(((e2b) view).a);
                    }
                }
            }
        }
    }
}

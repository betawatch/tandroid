// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class a2b extends LinearLayout implements ap7 {
    public final int a;
    public final mlc b;
    public final z1b c;
    public final FrameLayout d;
    public final ina e;
    public final long f;

    public a2b(Context context, int i, boolean z, long j, int i2, kqb kqbVar, ina inaVar) {
        super(context);
        this.e = inaVar;
        this.a = i;
        this.f = j;
        setOrientation(1);
        mlc mlcVar = inaVar == null ? new mlc(context, null) : new p99(context, kqbVar, inaVar);
        this.b = mlcVar;
        z1b z1bVar = new z1b(context, i, z, j, i2, kqbVar);
        this.c = z1bVar;
        z1bVar.g = inaVar == null ? null : (p99) mlcVar;
        mlcVar.setAdapter(z1bVar);
        View l = mlcVar.l(inaVar == null ? 3 : -2, true);
        View view = new View(context);
        nrb.h(pqb.d7, kqbVar, view);
        if (inaVar == null) {
            this.d = null;
            addView(l, que.o(-1, 48));
            addView(view, new LinearLayout.LayoutParams(que.z(-1.0f), que.z(1.0f / gl.p)));
            setBackgroundColor(pqb.v0(pqb.h5, kqbVar));
        } else {
            setClipChildren(false);
            setClipToPadding(false);
            FrameLayout frameLayout = new FrameLayout(context);
            this.d = frameLayout;
            frameLayout.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
            frameLayout.addView(l, que.e(-1, 48, 48));
        }
        addView(mlcVar, que.o(-1, -1));
    }

    public final void a(boolean z) {
        mlc mlcVar = this.b;
        ina inaVar = this.e;
        z1b z1bVar = this.c;
        if (inaVar == null) {
            z1bVar.i();
            mlcVar.m(z);
            return;
        }
        ArrayList arrayList = z1bVar.i;
        ArrayList arrayList2 = z1bVar.i;
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            i |= 1 << ((tac) arrayList.get(i2)).A;
        }
        View currentView = mlcVar.getCurrentView();
        int i3 = currentView instanceof y1b ? ((y1b) currentView).d : 0;
        z1bVar.i();
        int i4 = 0;
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            i4 |= 1 << ((tac) arrayList2.get(i5)).A;
        }
        if (i == i4) {
            if (z) {
                return;
            }
            mlcVar.m(false);
            return;
        }
        mlcVar.onTouchEvent(null);
        int i6 = 0;
        while (true) {
            if (i6 >= arrayList2.size()) {
                i6 = 0;
                break;
            } else if (((tac) arrayList2.get(i6)).A == i3) {
                break;
            } else {
                i6++;
            }
        }
        mlcVar.setPosition(i6);
        mlcVar.K();
        mlcVar.m(false);
        inaVar.s();
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ep7.B3;
        long j = this.f;
        if ((i == i3 && j == 0) || (i == ep7.F3 && j != 0 && ((Long) objArr[0]).longValue() == j)) {
            a(true);
        }
    }

    public l99 getCurrentListView() {
        View currentView = this.b.getCurrentView();
        if (currentView instanceof y1b) {
            return ((y1b) currentView).a;
        }
        return null;
    }

    public FrameLayout getTabsContainer() {
        return this.d;
    }

    public mlc getViewPager() {
        return this.b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        a(false);
        ep7.f(this.a).b(this, this.f == 0 ? ep7.B3 : ep7.F3);
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ep7.f(this.a).n(this, this.f == 0 ? ep7.B3 : ep7.F3);
        super.onDetachedFromWindow();
    }

    public void setGlassEngine(sz4 sz4Var) {
        if (sz4Var != null) {
            z1b z1bVar = this.c;
            if (z1bVar.h != sz4Var) {
                z1bVar.h = sz4Var;
                mlc mlcVar = this.b;
                sz4Var.c(mlcVar);
                for (View view : mlcVar.getViewPages()) {
                    if (view instanceof y1b) {
                        sz4Var.b(((y1b) view).a);
                    }
                }
            }
        }
    }
}

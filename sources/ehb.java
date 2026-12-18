// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ehb extends LinearLayout implements r18 {
    public final int a;
    public final p3d b;
    public final dhb c;
    public final FrameLayout d;
    public final e2b e;
    public final long f;

    public ehb(Context context, int i, boolean z, long j, int i2, f6c f6cVar, e2b e2bVar) {
        super(context);
        this.e = e2bVar;
        this.a = i;
        this.f = j;
        setOrientation(1);
        p3d p3dVar = e2bVar == null ? new p3d(context, null) : new en9(context, f6cVar, e2bVar);
        this.b = p3dVar;
        dhb dhbVar = new dhb(context, i, z, j, i2, f6cVar);
        this.c = dhbVar;
        dhbVar.g = e2bVar == null ? null : (en9) p3dVar;
        p3dVar.setAdapter(dhbVar);
        View n = p3dVar.n(e2bVar == null ? 3 : -2, true);
        View view = new View(context);
        m7c.h(j6c.X6, f6cVar, view);
        if (e2bVar == null) {
            this.d = null;
            addView(n, zdf.o(-1, 48));
            addView(view, new LinearLayout.LayoutParams(zdf.z(-1.0f), zdf.z(1.0f / cm.p)));
            setBackgroundColor(j6c.u0(j6c.b5, f6cVar));
        } else {
            setClipChildren(false);
            setClipToPadding(false);
            FrameLayout frameLayout = new FrameLayout(context);
            this.d = frameLayout;
            frameLayout.setPadding(cm.M(4.0f), cm.M(4.0f), cm.M(4.0f), cm.M(4.0f));
            frameLayout.addView(n, zdf.e(-1, 48, 48));
        }
        addView(p3dVar, zdf.o(-1, -1));
    }

    public final void a(boolean z) {
        p3d p3dVar = this.b;
        e2b e2bVar = this.e;
        dhb dhbVar = this.c;
        if (e2bVar == null) {
            dhbVar.i();
            p3dVar.o(z);
            return;
        }
        ArrayList arrayList = dhbVar.i;
        ArrayList arrayList2 = dhbVar.i;
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            i |= 1 << ((zqc) arrayList.get(i2)).A;
        }
        View currentView = p3dVar.getCurrentView();
        int i3 = currentView instanceof chb ? ((chb) currentView).d : 0;
        dhbVar.i();
        int i4 = 0;
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            i4 |= 1 << ((zqc) arrayList2.get(i5)).A;
        }
        if (i == i4) {
            if (z) {
                return;
            }
            p3dVar.o(false);
            return;
        }
        p3dVar.onTouchEvent(null);
        int i6 = 0;
        while (true) {
            if (i6 >= arrayList2.size()) {
                i6 = 0;
                break;
            } else if (((zqc) arrayList2.get(i6)).A == i3) {
                break;
            } else {
                i6++;
            }
        }
        p3dVar.setPosition(i6);
        p3dVar.J();
        p3dVar.o(false);
        e2bVar.s();
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = v18.C3;
        long j = this.f;
        if ((i == i3 && j == 0) || (i == v18.G3 && j != 0 && ((Long) objArr[0]).longValue() == j)) {
            a(true);
        }
    }

    public bn9 getCurrentListView() {
        View currentView = this.b.getCurrentView();
        if (currentView instanceof chb) {
            return ((chb) currentView).a;
        }
        return null;
    }

    public FrameLayout getTabsContainer() {
        return this.d;
    }

    public p3d getViewPager() {
        return this.b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        a(false);
        v18.f(this.a).b(this, this.f == 0 ? v18.C3 : v18.G3);
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        v18.f(this.a).n(this, this.f == 0 ? v18.C3 : v18.G3);
        super.onDetachedFromWindow();
    }

    public void setGlassEngine(b95 b95Var) {
        if (b95Var != null) {
            dhb dhbVar = this.c;
            if (dhbVar.h != b95Var) {
                dhbVar.h = b95Var;
                p3d p3dVar = this.b;
                b95Var.c(p3dVar);
                for (View view : p3dVar.getViewPages()) {
                    if (view instanceof chb) {
                        b95Var.b(((chb) view).a);
                    }
                }
            }
        }
    }
}

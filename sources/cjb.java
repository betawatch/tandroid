// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class cjb extends LinearLayout implements f38 {
    public final int a;
    public final z5d b;
    public final bjb c;
    public final FrameLayout d;
    public final s3b e;
    public final long f;

    public cjb(Context context, int i, boolean z, long j, int i2, h8c h8cVar, s3b s3bVar) {
        super(context);
        this.e = s3bVar;
        this.a = i;
        this.f = j;
        setOrientation(1);
        z5d z5dVar = s3bVar == null ? new z5d(context, null) : new xo9(context, h8cVar, s3bVar);
        this.b = z5dVar;
        bjb bjbVar = new bjb(context, i, z, j, i2, h8cVar);
        this.c = bjbVar;
        bjbVar.g = s3bVar == null ? null : (xo9) z5dVar;
        z5dVar.setAdapter(bjbVar);
        View m = z5dVar.m(s3bVar == null ? 3 : -2, true);
        View view = new View(context);
        n9c.h(l8c.X6, h8cVar, view);
        if (s3bVar == null) {
            this.d = null;
            addView(m, mgf.o(-1, 48));
            addView(view, new LinearLayout.LayoutParams(mgf.z(-1.0f), mgf.z(1.0f / cn.p)));
            setBackgroundColor(l8c.u0(l8c.b5, h8cVar));
        } else {
            setClipChildren(false);
            setClipToPadding(false);
            FrameLayout frameLayout = new FrameLayout(context);
            this.d = frameLayout;
            frameLayout.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
            frameLayout.addView(m, mgf.e(-1, 48, 48));
        }
        addView(z5dVar, mgf.o(-1, -1));
    }

    public final void a(boolean z) {
        z5d z5dVar = this.b;
        s3b s3bVar = this.e;
        bjb bjbVar = this.c;
        if (s3bVar == null) {
            bjbVar.i();
            z5dVar.n(z);
            return;
        }
        ArrayList arrayList = bjbVar.i;
        ArrayList arrayList2 = bjbVar.i;
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            i |= 1 << ((htc) arrayList.get(i2)).A;
        }
        View currentView = z5dVar.getCurrentView();
        int i3 = currentView instanceof ajb ? ((ajb) currentView).d : 0;
        bjbVar.i();
        int i4 = 0;
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            i4 |= 1 << ((htc) arrayList2.get(i5)).A;
        }
        if (i == i4) {
            if (z) {
                return;
            }
            z5dVar.n(false);
            return;
        }
        z5dVar.onTouchEvent(null);
        int i6 = 0;
        while (true) {
            if (i6 >= arrayList2.size()) {
                i6 = 0;
                break;
            } else if (((htc) arrayList2.get(i6)).A == i3) {
                break;
            } else {
                i6++;
            }
        }
        z5dVar.setPosition(i6);
        z5dVar.J();
        z5dVar.n(false);
        s3bVar.s();
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = j38.F3;
        long j = this.f;
        if ((i == i3 && j == 0) || (i == j38.J3 && j != 0 && ((Long) objArr[0]).longValue() == j)) {
            a(true);
        }
    }

    public uo9 getCurrentListView() {
        View currentView = this.b.getCurrentView();
        if (currentView instanceof ajb) {
            return ((ajb) currentView).a;
        }
        return null;
    }

    public FrameLayout getTabsContainer() {
        return this.d;
    }

    public z5d getViewPager() {
        return this.b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        a(false);
        j38.f(this.a).b(this, this.f == 0 ? j38.F3 : j38.J3);
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        j38.f(this.a).n(this, this.f == 0 ? j38.F3 : j38.J3);
        super.onDetachedFromWindow();
    }

    public void setGlassEngine(ka5 ka5Var) {
        if (ka5Var != null) {
            bjb bjbVar = this.c;
            if (bjbVar.h != ka5Var) {
                bjbVar.h = ka5Var;
                z5d z5dVar = this.b;
                ka5Var.c(z5dVar);
                for (View view : z5dVar.getViewPages()) {
                    if (view instanceof ajb) {
                        ka5Var.b(((ajb) view).a);
                    }
                }
            }
        }
    }
}

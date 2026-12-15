// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class l9b extends LinearLayout implements qv7 {
    public final int a;
    public final htc b;
    public final k9b c;
    public final FrameLayout d;
    public final kua e;
    public final long f;

    public l9b(Context context, int i, boolean z, long j, int i2, cyb cybVar, kua kuaVar) {
        super(context);
        this.e = kuaVar;
        this.a = i;
        this.f = j;
        setOrientation(1);
        htc htcVar = kuaVar == null ? new htc(context, null) : new jg9(context, cybVar, kuaVar);
        this.b = htcVar;
        k9b k9bVar = new k9b(context, i, z, j, i2, cybVar);
        this.c = k9bVar;
        k9bVar.g = kuaVar == null ? null : (jg9) htcVar;
        htcVar.setAdapter(k9bVar);
        View l = htcVar.l(kuaVar == null ? 3 : -2, true);
        View view = new View(context);
        izb.h(gyb.X6, cybVar, view);
        if (kuaVar == null) {
            this.d = null;
            addView(l, l3f.o(-1, 48));
            addView(view, new LinearLayout.LayoutParams(l3f.z(-1.0f), l3f.z(1.0f / bm.p)));
            setBackgroundColor(gyb.u0(gyb.b5, cybVar));
        } else {
            setClipChildren(false);
            setClipToPadding(false);
            FrameLayout frameLayout = new FrameLayout(context);
            this.d = frameLayout;
            frameLayout.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
            frameLayout.addView(l, l3f.e(-1, 48, 48));
        }
        addView(htcVar, l3f.o(-1, -1));
    }

    public final void a(boolean z) {
        htc htcVar = this.b;
        kua kuaVar = this.e;
        k9b k9bVar = this.c;
        if (kuaVar == null) {
            k9bVar.i();
            htcVar.m(z);
            return;
        }
        ArrayList arrayList = k9bVar.i;
        ArrayList arrayList2 = k9bVar.i;
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            i |= 1 << ((kic) arrayList.get(i2)).A;
        }
        View currentView = htcVar.getCurrentView();
        int i3 = currentView instanceof j9b ? ((j9b) currentView).d : 0;
        k9bVar.i();
        int i4 = 0;
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            i4 |= 1 << ((kic) arrayList2.get(i5)).A;
        }
        if (i == i4) {
            if (z) {
                return;
            }
            htcVar.m(false);
            return;
        }
        htcVar.onTouchEvent(null);
        int i6 = 0;
        while (true) {
            if (i6 >= arrayList2.size()) {
                i6 = 0;
                break;
            } else if (((kic) arrayList2.get(i6)).A == i3) {
                break;
            } else {
                i6++;
            }
        }
        htcVar.setPosition(i6);
        htcVar.J();
        htcVar.m(false);
        kuaVar.s();
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = uv7.C3;
        long j = this.f;
        if ((i == i3 && j == 0) || (i == uv7.G3 && j != 0 && ((Long) objArr[0]).longValue() == j)) {
            a(true);
        }
    }

    public gg9 getCurrentListView() {
        View currentView = this.b.getCurrentView();
        if (currentView instanceof j9b) {
            return ((j9b) currentView).a;
        }
        return null;
    }

    public FrameLayout getTabsContainer() {
        return this.d;
    }

    public htc getViewPager() {
        return this.b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        a(false);
        uv7.f(this.a).b(this, this.f == 0 ? uv7.C3 : uv7.G3);
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        uv7.f(this.a).n(this, this.f == 0 ? uv7.C3 : uv7.G3);
        super.onDetachedFromWindow();
    }

    public void setGlassEngine(o45 o45Var) {
        if (o45Var != null) {
            k9b k9bVar = this.c;
            if (k9bVar.h != o45Var) {
                k9bVar.h = o45Var;
                htc htcVar = this.b;
                o45Var.c(htcVar);
                for (View view : htcVar.getViewPages()) {
                    if (view instanceof j9b) {
                        o45Var.b(((j9b) view).a);
                    }
                }
            }
        }
    }
}

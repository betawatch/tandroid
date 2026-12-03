// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class d5b extends LinearLayout implements zr7 {
    public final int a;
    public final voc b;
    public final c5b c;
    public final FrameLayout d;
    public final mqa e;
    public final long f;

    public d5b(Context context, int i, boolean z, long j, int i2, rtb rtbVar, mqa mqaVar) {
        super(context);
        this.e = mqaVar;
        this.a = i;
        this.f = j;
        setOrientation(1);
        voc vocVar = mqaVar == null ? new voc(context, null) : new pc9(context, rtbVar, mqaVar);
        this.b = vocVar;
        c5b c5bVar = new c5b(context, i, z, j, i2, rtbVar);
        this.c = c5bVar;
        c5bVar.g = mqaVar == null ? null : (pc9) vocVar;
        vocVar.setAdapter(c5bVar);
        View k = vocVar.k(mqaVar == null ? 3 : -2, true);
        View view = new View(context);
        uub.h(wtb.d7, rtbVar, view);
        if (mqaVar == null) {
            this.d = null;
            addView(k, sye.o(-1, 48));
            addView(view, new LinearLayout.LayoutParams(sye.z(-1.0f), sye.z(1.0f / ol.p)));
            setBackgroundColor(wtb.v0(wtb.h5, rtbVar));
        } else {
            setClipChildren(false);
            setClipToPadding(false);
            FrameLayout frameLayout = new FrameLayout(context);
            this.d = frameLayout;
            frameLayout.setPadding(ol.M(4.0f), ol.M(4.0f), ol.M(4.0f), ol.M(4.0f));
            frameLayout.addView(k, sye.e(-1, 48, 48));
        }
        addView(vocVar, sye.o(-1, -1));
    }

    public final void a(boolean z) {
        voc vocVar = this.b;
        mqa mqaVar = this.e;
        c5b c5bVar = this.c;
        if (mqaVar == null) {
            c5bVar.i();
            vocVar.l(z);
            return;
        }
        ArrayList arrayList = c5bVar.i;
        ArrayList arrayList2 = c5bVar.i;
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            i |= 1 << ((bec) arrayList.get(i2)).A;
        }
        View currentView = vocVar.getCurrentView();
        int i3 = currentView instanceof b5b ? ((b5b) currentView).d : 0;
        c5bVar.i();
        int i4 = 0;
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            i4 |= 1 << ((bec) arrayList2.get(i5)).A;
        }
        if (i == i4) {
            if (z) {
                return;
            }
            vocVar.l(false);
            return;
        }
        vocVar.onTouchEvent(null);
        int i6 = 0;
        while (true) {
            if (i6 >= arrayList2.size()) {
                i6 = 0;
                break;
            } else if (((bec) arrayList2.get(i6)).A == i3) {
                break;
            } else {
                i6++;
            }
        }
        vocVar.setPosition(i6);
        vocVar.I();
        vocVar.l(false);
        mqaVar.s();
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ds7.A3;
        long j = this.f;
        if ((i == i3 && j == 0) || (i == ds7.E3 && j != 0 && ((Long) objArr[0]).longValue() == j)) {
            a(true);
        }
    }

    public lc9 getCurrentListView() {
        View currentView = this.b.getCurrentView();
        if (currentView instanceof b5b) {
            return ((b5b) currentView).a;
        }
        return null;
    }

    public FrameLayout getTabsContainer() {
        return this.d;
    }

    public voc getViewPager() {
        return this.b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        a(false);
        ds7.f(this.a).b(this, this.f == 0 ? ds7.A3 : ds7.E3);
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ds7.f(this.a).n(this, this.f == 0 ? ds7.A3 : ds7.E3);
        super.onDetachedFromWindow();
    }

    public void setGlassEngine(d25 d25Var) {
        if (d25Var != null) {
            c5b c5bVar = this.c;
            if (c5bVar.h != d25Var) {
                c5bVar.h = d25Var;
                voc vocVar = this.b;
                d25Var.c(vocVar);
                for (View view : vocVar.getViewPages()) {
                    if (view instanceof b5b) {
                        d25Var.b(((b5b) view).a);
                    }
                }
            }
        }
    }
}

// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class s6b extends LinearLayout implements nt7 {
    public final int a;
    public final mqc b;
    public final r6b c;
    public final FrameLayout d;
    public final tra e;
    public final long f;

    public s6b(Context context, int i, boolean z, long j, int i2, hvb hvbVar, tra traVar) {
        super(context);
        this.e = traVar;
        this.a = i;
        this.f = j;
        setOrientation(1);
        mqc mqcVar = traVar == null ? new mqc(context, null) : new wd9(context, hvbVar, traVar);
        this.b = mqcVar;
        r6b r6bVar = new r6b(context, i, z, j, i2, hvbVar);
        this.c = r6bVar;
        r6bVar.g = traVar == null ? null : (wd9) mqcVar;
        mqcVar.setAdapter(r6bVar);
        View k = mqcVar.k(traVar == null ? 3 : -2, true);
        View view = new View(context);
        jwb.h(lvb.d7, hvbVar, view);
        if (traVar == null) {
            this.d = null;
            addView(k, j0f.o(-1, 48));
            addView(view, new LinearLayout.LayoutParams(j0f.z(-1.0f), j0f.z(1.0f / pl.p)));
            setBackgroundColor(lvb.v0(lvb.h5, hvbVar));
        } else {
            setClipChildren(false);
            setClipToPadding(false);
            FrameLayout frameLayout = new FrameLayout(context);
            this.d = frameLayout;
            frameLayout.setPadding(pl.M(4.0f), pl.M(4.0f), pl.M(4.0f), pl.M(4.0f));
            frameLayout.addView(k, j0f.e(-1, 48, 48));
        }
        addView(mqcVar, j0f.o(-1, -1));
    }

    public final void a(boolean z) {
        mqc mqcVar = this.b;
        tra traVar = this.e;
        r6b r6bVar = this.c;
        if (traVar == null) {
            r6bVar.i();
            mqcVar.l(z);
            return;
        }
        ArrayList arrayList = r6bVar.i;
        ArrayList arrayList2 = r6bVar.i;
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            i |= 1 << ((rfc) arrayList.get(i2)).A;
        }
        View currentView = mqcVar.getCurrentView();
        int i3 = currentView instanceof q6b ? ((q6b) currentView).d : 0;
        r6bVar.i();
        int i4 = 0;
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            i4 |= 1 << ((rfc) arrayList2.get(i5)).A;
        }
        if (i == i4) {
            if (z) {
                return;
            }
            mqcVar.l(false);
            return;
        }
        mqcVar.onTouchEvent(null);
        int i6 = 0;
        while (true) {
            if (i6 >= arrayList2.size()) {
                i6 = 0;
                break;
            } else if (((rfc) arrayList2.get(i6)).A == i3) {
                break;
            } else {
                i6++;
            }
        }
        mqcVar.setPosition(i6);
        mqcVar.I();
        mqcVar.l(false);
        traVar.s();
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = rt7.C3;
        long j = this.f;
        if ((i == i3 && j == 0) || (i == rt7.G3 && j != 0 && ((Long) objArr[0]).longValue() == j)) {
            a(true);
        }
    }

    public td9 getCurrentListView() {
        View currentView = this.b.getCurrentView();
        if (currentView instanceof q6b) {
            return ((q6b) currentView).a;
        }
        return null;
    }

    public FrameLayout getTabsContainer() {
        return this.d;
    }

    public mqc getViewPager() {
        return this.b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        a(false);
        rt7.f(this.a).b(this, this.f == 0 ? rt7.C3 : rt7.G3);
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        rt7.f(this.a).n(this, this.f == 0 ? rt7.C3 : rt7.G3);
        super.onDetachedFromWindow();
    }

    public void setGlassEngine(n25 n25Var) {
        if (n25Var != null) {
            r6b r6bVar = this.c;
            if (r6bVar.h != n25Var) {
                r6bVar.h = n25Var;
                mqc mqcVar = this.b;
                n25Var.c(mqcVar);
                for (View view : mqcVar.getViewPages()) {
                    if (view instanceof q6b) {
                        n25Var.b(((q6b) view).a);
                    }
                }
            }
        }
    }
}

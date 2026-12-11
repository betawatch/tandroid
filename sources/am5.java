// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.TimeZone;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class am5 extends thc {
    public final xkc e;
    public ArrayList f = e3e.a(new fm3(this, (byte) 18));
    public final ArrayList h = new ArrayList();
    public boolean n;
    public String r;
    public xta s;
    public gbb w;

    public am5(wt wtVar, xkc xkcVar) {
        this.e = xkcVar;
    }

    @Override // thc
    public final void a0(ArrayList arrayList, rhc rhcVar) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeZone(TimeZone.getDefault());
        int i = 5;
        int i2 = 2;
        if (TextUtils.isEmpty(this.r)) {
            ArrayList arrayList2 = this.f;
            if (arrayList2 != null) {
                int size = arrayList2.size() - 1;
                int i3 = 0;
                while (size >= 0) {
                    w11 w11Var = (w11) this.f.get(size);
                    calendar.setTimeInMillis(w11Var.b);
                    int i4 = calendar.get(i) + (calendar.get(i2) * 100) + (calendar.get(1) * 10000);
                    if (i3 != i4) {
                        if (i3 != 0) {
                            arrayList.add(ggc.D(null));
                        }
                        arrayList.add(ggc.v(jh6.u(w11Var.b / 1000, false)));
                        i3 = i4;
                    }
                    String str = this.r;
                    int i5 = db.b;
                    ggc L = ggc.L(db.class);
                    L.A = 3;
                    L.r = false;
                    L.I = w11Var;
                    L.n = str;
                    arrayList.add(L);
                    size--;
                    i = 5;
                    i2 = 2;
                }
            }
        } else {
            ArrayList arrayList3 = this.h;
            int i6 = 0;
            for (int size2 = arrayList3.size() - 1; size2 >= 0; size2--) {
                w11 w11Var2 = (w11) arrayList3.get(size2);
                calendar.setTimeInMillis(w11Var2.b);
                int i7 = calendar.get(5) + (calendar.get(2) * 100) + (calendar.get(1) * 10000);
                if (i6 != i7) {
                    if (i6 != 0) {
                        arrayList.add(ggc.D(null));
                    }
                    arrayList.add(ggc.v(jh6.u(w11Var2.b / 1000, false)));
                    i6 = i7;
                }
                String str2 = this.r;
                int i8 = db.b;
                ggc L2 = ggc.L(db.class);
                L2.A = 3;
                L2.r = false;
                L2.I = w11Var2;
                L2.n = str2;
                arrayList.add(L2);
            }
            if (this.n) {
                arrayList.add(ggc.p(32));
                arrayList.add(ggc.p(32));
                arrayList.add(ggc.p(32));
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        arrayList.add(ggc.D(null));
    }

    @Override // thc
    public final CharSequence b0() {
        return jh6.M0(2131742397, null);
    }

    @Override // thc
    public final void c0(ggc ggcVar, View view) {
        if (ggcVar.I(db.class)) {
            finishFragment();
            this.e.a((w11) ggcVar.I);
        }
    }

    @Override // thc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        View createView = super.createView(context);
        this.fragmentView = createView;
        hxb.h(jwb.a7, getResourceProvider(), createView);
        this.a.y1();
        wta D = this.simpleActionBar.D();
        getResourceProvider();
        xta a = D.a(0, R.drawable.outline_header_search);
        a.N();
        a.E0 = new ln0(this);
        this.s = a;
        a.setSearchFieldHint(jh6.M0(2131745492, null));
        this.s.setContentDescription(jh6.M0(2131745492, null));
        gbb gbbVar = new gbb(context, null, 1, null);
        this.w = gbbVar;
        gbbVar.d.setText(jh6.M0(TextUtils.isEmpty(this.r) ? 2131742395 : 2131742394, null));
        this.w.e.setVisibility(8);
        this.w.e(false, false);
        this.w.setAnimateLayoutChange(true);
        ((FrameLayout) this.fragmentView).addView(this.w, b1f.c(-1.0f, -1));
        this.a.setEmptyView(this.w);
        this.a.j(new pq2(this, (byte) 22));
        return this.fragmentView;
    }

    @Override // thc
    public final boolean d0(ggc ggcVar, View view) {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ye9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}

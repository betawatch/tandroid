// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.TimeZone;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class os5 extends mce {
    public final ege e;
    public ArrayList f = p0g.a(new dq3(this, 19));
    public final ArrayList h = new ArrayList();
    public boolean n;
    public String r;
    public v3b s;
    public ilb w;

    public os5(xu xuVar, ege egeVar) {
        this.e = egeVar;
    }

    @Override // mce, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        View createView = super.createView(context);
        this.fragmentView = createView;
        hrd.h(fqd.U6, getResourceProvider(), createView);
        this.a.z1();
        u3b E = this.simpleActionBar.E();
        getResourceProvider();
        v3b a = E.a(0, R.drawable.outline_header_search);
        a.N();
        a.H0 = new yo0(this);
        this.s = a;
        a.setSearchFieldHint(oo6.M0(2131745398, null));
        this.s.setContentDescription(oo6.M0(2131745398, null));
        ilb ilbVar = new ilb(context, null, 1, null);
        this.w = ilbVar;
        ilbVar.d.setText(oo6.M0(TextUtils.isEmpty(this.r) ? 2131742264 : 2131742263, null));
        this.w.e.setVisibility(8);
        this.w.e(false, false);
        this.w.setAnimateLayoutChange(true);
        ((FrameLayout) this.fragmentView).addView(this.w, hyg.c(-1.0f, -1));
        this.a.setEmptyView(this.w);
        this.a.l(new ss2(this, (byte) 23));
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final pn9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // mce
    public final void h0(ArrayList arrayList, kce kceVar) {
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
                    g31 g31Var = (g31) this.f.get(size);
                    calendar.setTimeInMillis(g31Var.b);
                    int i4 = calendar.get(i) + (calendar.get(i2) * 100) + (calendar.get(1) * 10000);
                    if (i3 != i4) {
                        if (i3 != 0) {
                            arrayList.add(zae.E(null));
                        }
                        arrayList.add(zae.v(oo6.u(g31Var.b / 1000, false)));
                        i3 = i4;
                    }
                    String str = this.r;
                    int i5 = eb.b;
                    zae M = zae.M(eb.class);
                    M.A = 3;
                    M.r = false;
                    M.I = g31Var;
                    M.n = str;
                    arrayList.add(M);
                    size--;
                    i = 5;
                    i2 = 2;
                }
            }
        } else {
            ArrayList arrayList3 = this.h;
            int i6 = 0;
            for (int size2 = arrayList3.size() - 1; size2 >= 0; size2--) {
                g31 g31Var2 = (g31) arrayList3.get(size2);
                calendar.setTimeInMillis(g31Var2.b);
                int i7 = calendar.get(5) + (calendar.get(2) * 100) + (calendar.get(1) * 10000);
                if (i6 != i7) {
                    if (i6 != 0) {
                        arrayList.add(zae.E(null));
                    }
                    arrayList.add(zae.v(oo6.u(g31Var2.b / 1000, false)));
                    i6 = i7;
                }
                String str2 = this.r;
                int i8 = eb.b;
                zae M2 = zae.M(eb.class);
                M2.A = 3;
                M2.r = false;
                M2.I = g31Var2;
                M2.n = str2;
                arrayList.add(M2);
            }
            if (this.n) {
                arrayList.add(zae.p(32));
                arrayList.add(zae.p(32));
                arrayList.add(zae.p(32));
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        arrayList.add(zae.E(null));
    }

    @Override // mce
    public final CharSequence i0() {
        return oo6.M0(2131742266, null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // mce
    public final void j0(zae zaeVar, View view) {
        if (zaeVar.J(eb.class)) {
            finishFragment();
            this.e.a((g31) zaeVar.I);
        }
    }

    @Override // mce
    public final boolean k0(zae zaeVar, View view) {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}

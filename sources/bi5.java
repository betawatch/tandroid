// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.TimeZone;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class bi5 extends lgf {
    public final xjf e;
    public ArrayList f = j4h.a(new ik3(this, 19));
    public final ArrayList h = new ArrayList();
    public boolean n;
    public String r;
    public zja s;
    public r0b w;

    public bi5(ku kuVar, xjf xjfVar) {
        this.e = xjfVar;
    }

    @Override // lgf, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        View createView = super.createView(context);
        this.fragmentView = createView;
        fwe.h(eve.U6, getResourceProvider(), createView);
        this.a.z1();
        yja E = this.simpleActionBar.E();
        getResourceProvider();
        zja a = E.a(0, R.drawable.outline_header_search);
        a.O();
        a.H0 = new tn0(this);
        this.s = a;
        a.setSearchFieldHint(md6.M0(2131745365, null));
        this.s.setContentDescription(md6.M0(2131745365, null));
        r0b r0bVar = new r0b(context, null, 1, null);
        this.w = r0bVar;
        r0bVar.d.setText(md6.M0(TextUtils.isEmpty(this.r) ? 2131742165 : 2131742164, null));
        this.w.e.setVisibility(8);
        this.w.e(false, false);
        this.w.setAnimateLayoutChange(true);
        ((FrameLayout) this.fragmentView).addView(this.w, f2i.c(-1.0f, -1));
        this.a.setEmptyView(this.w);
        this.a.l(new un2(this, (byte) 24));
        return this.fragmentView;
    }

    @Override // lgf
    public final void e0(ArrayList arrayList, jgf jgfVar) {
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
                    p11 p11Var = (p11) this.f.get(size);
                    calendar.setTimeInMillis(p11Var.b);
                    int i4 = calendar.get(i) + (calendar.get(i2) * 100) + (calendar.get(1) * 10000);
                    if (i3 != i4) {
                        if (i3 != 0) {
                            arrayList.add(zef.E(null));
                        }
                        arrayList.add(zef.v(md6.u(p11Var.b / 1000, false)));
                        i3 = i4;
                    }
                    String str = this.r;
                    int i5 = eb.b;
                    zef M = zef.M(eb.class);
                    M.A = 3;
                    M.r = false;
                    M.I = p11Var;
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
                p11 p11Var2 = (p11) arrayList3.get(size2);
                calendar.setTimeInMillis(p11Var2.b);
                int i7 = calendar.get(5) + (calendar.get(2) * 100) + (calendar.get(1) * 10000);
                if (i6 != i7) {
                    if (i6 != 0) {
                        arrayList.add(zef.E(null));
                    }
                    arrayList.add(zef.v(md6.u(p11Var2.b / 1000, false)));
                    i6 = i7;
                }
                String str2 = this.r;
                int i8 = eb.b;
                zef M2 = zef.M(eb.class);
                M2.A = 3;
                M2.r = false;
                M2.I = p11Var2;
                M2.n = str2;
                arrayList.add(M2);
            }
            if (this.n) {
                arrayList.add(zef.p(32));
                arrayList.add(zef.p(32));
                arrayList.add(zef.p(32));
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        arrayList.add(zef.E(null));
    }

    @Override // lgf
    public final CharSequence g0() {
        return md6.M0(2131742167, null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a89 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // lgf
    public final void h0(zef zefVar, View view) {
        if (zefVar.J(eb.class)) {
            finishFragment();
            this.e.a((p11) zefVar.I);
        }
    }

    @Override // lgf
    public final boolean i0(zef zefVar, View view) {
        return false;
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

// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashSet;
import java.util.TimeZone;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.NumberTextView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class ri5 extends ldc {
    public final ngc e;
    public boolean n;
    public String r;
    public NumberTextView s;
    public r7 x;
    public u6b y;
    public ArrayList f = oyd.a(new lk3(this, 18));
    public final ArrayList h = new ArrayList();
    public final HashSet w = new HashSet();

    public ri5(xs xsVar, ngc ngcVar) {
        this.e = ngcVar;
    }

    @Override // ldc
    public final void Y(ArrayList arrayList, jdc jdcVar) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeZone(TimeZone.getDefault());
        int i = 5;
        int i2 = 2;
        if (TextUtils.isEmpty(this.r)) {
            ArrayList arrayList2 = this.f;
            if (arrayList2 != null) {
                int i3 = 0;
                for (int size = arrayList2.size() - 1; size >= 0; size--) {
                    o01 o01Var = (o01) this.f.get(size);
                    calendar.setTimeInMillis(o01Var.b);
                    int i4 = calendar.get(5) + (calendar.get(2) * 100) + (calendar.get(1) * 10000);
                    if (i3 != i4) {
                        arrayList.add(acc.r(xd6.u(o01Var.b / 1000, false)));
                        i3 = i4;
                    }
                    String str = this.r;
                    int i5 = bb.b;
                    acc K = acc.K(bb.class);
                    K.A = 3;
                    K.r = false;
                    K.I = o01Var;
                    K.n = str;
                    arrayList.add(K);
                }
            }
        } else {
            ArrayList arrayList3 = this.h;
            int size2 = arrayList3.size() - 1;
            int i6 = 0;
            while (size2 >= 0) {
                o01 o01Var2 = (o01) arrayList3.get(size2);
                calendar.setTimeInMillis(o01Var2.b);
                int i7 = calendar.get(i) + (calendar.get(i2) * 100) + (calendar.get(1) * 10000);
                if (i6 != i7) {
                    arrayList.add(acc.r(xd6.u(o01Var2.b / 1000, false)));
                    i6 = i7;
                }
                String str2 = this.r;
                int i8 = bb.b;
                acc K2 = acc.K(bb.class);
                K2.A = 3;
                K2.r = false;
                K2.I = o01Var2;
                K2.n = str2;
                arrayList.add(K2);
                size2--;
                i = 5;
                i2 = 2;
            }
            if (this.n) {
                arrayList.add(acc.p(32));
                arrayList.add(acc.p(32));
                arrayList.add(acc.p(32));
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        arrayList.add(acc.C(null));
    }

    @Override // ldc
    public final CharSequence Z() {
        return xd6.M0(2131742470, null);
    }

    @Override // ldc
    public final void a0(acc accVar, View view) {
        if (!accVar.H(bb.class) || this.actionBar.y()) {
            return;
        }
        finishFragment();
        this.e.a((o01) accVar.I);
    }

    @Override // ldc
    public final boolean b0(acc accVar, View view) {
        return false;
    }

    @Override // ldc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.fragmentView = super.createView(context);
        a aVar = this.actionBar;
        int i = xrb.d6;
        vsb.h(i, getResourceProvider(), aVar);
        this.actionBar.setActionModeColor(xrb.w0(null, i, false));
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        a aVar2 = this.actionBar;
        int i2 = xrb.G6;
        vsb.l(aVar2, 5, i2, getResourceProvider());
        vsb.l(this.actionBar, 3, xrb.z8, getResourceProvider());
        vsb.l(this.actionBar, 1, i2, getResourceProvider());
        vsb.b(this.actionBar, i2, getResourceProvider(), true);
        this.actionBar.setCastShadows(true);
        this.actionBar.setActionBarMenuOnItemClick(new ug2(this, (byte) 29));
        r6 q = this.actionBar.q(null);
        NumberTextView numberTextView = new NumberTextView(q.getContext());
        this.s = numberTextView;
        numberTextView.setTextSize(18);
        this.s.setTypeface(hl.o());
        this.s.setTextColor(getThemedColor(xrb.y8));
        this.s.setOnTouchListener(new e02((byte) 11));
        q.addView(this.s, rwe.m(1.0f, 0, -1, 65, 0, 0));
        r7 b = this.actionBar.t().b(0, R.drawable.outline_header_search, getResourceProvider());
        b.N();
        b.I = new cm0(this);
        this.x = b;
        b.setSearchFieldHint(xd6.M0(2131745556, null));
        this.x.setContentDescription(xd6.M0(2131745556, null));
        EditTextBoldCursor searchField = this.x.getSearchField();
        vsb.X(searchField, i2, getResourceProvider());
        vsb.D(searchField, xrb.Jj, getResourceProvider());
        vsb.v(searchField, i2, getResourceProvider());
        u6b u6bVar = new u6b(context, null, 1, null);
        this.y = u6bVar;
        u6bVar.d.setText(xd6.M0(TextUtils.isEmpty(this.r) ? 2131742468 : 2131742467, null));
        this.y.e.setVisibility(8);
        this.y.e(false, false);
        this.y.setAnimateLayoutChange(true);
        ((FrameLayout) this.fragmentView).addView(this.y, rwe.c(-1.0f, -1));
        this.a.setEmptyView(this.y);
        this.a.j(new dp2(this, (byte) 20));
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return hl.B(getThemedColor(xrb.d6)) > 0.721f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.setActionModeColor(xrb.w0(null, xrb.d6, false));
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
        try {
            NumberTextView numberTextView = this.s;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(xrb.y8));
            }
            r7 r7Var = this.x;
            if (r7Var == null || r7Var.getSearchField() == null) {
                return;
            }
            this.x.getSearchField().setCursorColor(getThemedColor(xrb.G6));
        } catch (Exception e2) {
            ed4.g(e2, true);
        }
    }
}

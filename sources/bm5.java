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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class bm5 extends dic {
    public final glc e;
    public boolean n;
    public String r;
    public NumberTextView s;
    public t7 x;
    public kbb y;
    public ArrayList f = l3e.a(new gm3(this, 18));
    public final ArrayList h = new ArrayList();
    public final HashSet w = new HashSet();

    public bm5(wt wtVar, glc glcVar) {
        this.e = glcVar;
    }

    @Override // dic
    public final void Z(ArrayList arrayList, bic bicVar) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeZone(TimeZone.getDefault());
        int i = 5;
        int i2 = 2;
        if (TextUtils.isEmpty(this.r)) {
            ArrayList arrayList2 = this.f;
            if (arrayList2 != null) {
                int i3 = 0;
                for (int size = arrayList2.size() - 1; size >= 0; size--) {
                    w11 w11Var = (w11) this.f.get(size);
                    calendar.setTimeInMillis(w11Var.b);
                    int i4 = calendar.get(5) + (calendar.get(2) * 100) + (calendar.get(1) * 10000);
                    if (i3 != i4) {
                        arrayList.add(sgc.s(kh6.u(w11Var.b / 1000, false)));
                        i3 = i4;
                    }
                    String str = this.r;
                    int i5 = eb.b;
                    sgc L = sgc.L(eb.class);
                    L.A = 3;
                    L.r = false;
                    L.I = w11Var;
                    L.n = str;
                    arrayList.add(L);
                }
            }
        } else {
            ArrayList arrayList3 = this.h;
            int size2 = arrayList3.size() - 1;
            int i6 = 0;
            while (size2 >= 0) {
                w11 w11Var2 = (w11) arrayList3.get(size2);
                calendar.setTimeInMillis(w11Var2.b);
                int i7 = calendar.get(i) + (calendar.get(i2) * 100) + (calendar.get(1) * 10000);
                if (i6 != i7) {
                    arrayList.add(sgc.s(kh6.u(w11Var2.b / 1000, false)));
                    i6 = i7;
                }
                String str2 = this.r;
                int i8 = eb.b;
                sgc L2 = sgc.L(eb.class);
                L2.A = 3;
                L2.r = false;
                L2.I = w11Var2;
                L2.n = str2;
                arrayList.add(L2);
                size2--;
                i = 5;
                i2 = 2;
            }
            if (this.n) {
                arrayList.add(sgc.p(32));
                arrayList.add(sgc.p(32));
                arrayList.add(sgc.p(32));
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        arrayList.add(sgc.D(null));
    }

    @Override // dic
    public final CharSequence a0() {
        return kh6.M0(2131742411, null);
    }

    @Override // dic
    public final void b0(sgc sgcVar, View view) {
        if (!sgcVar.I(eb.class) || this.actionBar.C()) {
            return;
        }
        finishFragment();
        this.e.a((w11) sgcVar.I);
    }

    @Override // dic
    public final boolean c0(sgc sgcVar, View view) {
        return false;
    }

    @Override // dic, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.fragmentView = super.createView(context);
        a aVar = this.actionBar;
        int i = nwb.d6;
        lxb.h(i, getResourceProvider(), aVar);
        this.actionBar.setActionModeColor(nwb.x0(null, i, false));
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        a aVar2 = this.actionBar;
        int i2 = nwb.G6;
        lxb.l(aVar2, 5, i2, getResourceProvider());
        lxb.l(this.actionBar, 3, nwb.z8, getResourceProvider());
        lxb.l(this.actionBar, 1, i2, getResourceProvider());
        lxb.b(this.actionBar, i2, getResourceProvider(), true);
        this.actionBar.setCastShadows(true);
        this.actionBar.setActionBarMenuOnItemClick(new op2(this, (byte) 28));
        s6 u = this.actionBar.u(null);
        NumberTextView numberTextView = new NumberTextView(u.getContext());
        this.s = numberTextView;
        numberTextView.setTextSize(18);
        this.s.setTypeface(bm.o());
        this.s.setTextColor(getThemedColor(nwb.y8));
        this.s.setOnTouchListener(new m12((byte) 11));
        u.addView(this.s, k1f.m(1.0f, 0, -1, 65, 0, 0));
        t7 b = this.actionBar.x().b(0, R.drawable.outline_header_search, getResourceProvider());
        b.N();
        b.I = new kn0(this);
        this.x = b;
        b.setSearchFieldHint(kh6.M0(2131745500, null));
        this.x.setContentDescription(kh6.M0(2131745500, null));
        EditTextBoldCursor searchField = this.x.getSearchField();
        lxb.X(searchField, i2, getResourceProvider());
        lxb.D(searchField, nwb.Hj, getResourceProvider());
        lxb.v(searchField, i2, getResourceProvider());
        kbb kbbVar = new kbb(context, null, 1, null);
        this.y = kbbVar;
        kbbVar.d.setText(kh6.M0(TextUtils.isEmpty(this.r) ? 2131742409 : 2131742408, null));
        this.y.e.setVisibility(8);
        this.y.e(false, false);
        this.y.setAnimateLayoutChange(true);
        ((FrameLayout) this.fragmentView).addView(this.y, k1f.c(-1.0f, -1));
        this.a.setEmptyView(this.y);
        this.a.j(new qq2(this, (byte) 22));
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return bm.B(getThemedColor(nwb.d6)) > 0.721f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.setActionModeColor(nwb.x0(null, nwb.d6, false));
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
        try {
            NumberTextView numberTextView = this.s;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(nwb.y8));
            }
            t7 t7Var = this.x;
            if (t7Var == null || t7Var.getSearchField() == null) {
                return;
            }
            this.x.getSearchField().setCursorColor(getThemedColor(nwb.G6));
        } catch (Exception e2) {
            mf4.g(e2, true);
        }
    }
}

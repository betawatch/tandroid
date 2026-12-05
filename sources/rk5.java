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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class rk5 extends chc {
    public final fkc e;
    public boolean n;
    public String r;
    public NumberTextView s;
    public s7 x;
    public gab y;
    public ArrayList f = n2e.a(new wl3(this, 18));
    public final ArrayList h = new ArrayList();
    public final HashSet w = new HashSet();

    public rk5(lt ltVar, fkc fkcVar) {
        this.e = fkcVar;
    }

    @Override // chc
    public final void Z(ArrayList arrayList, ahc ahcVar) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeZone(TimeZone.getDefault());
        int i = 5;
        int i2 = 2;
        if (TextUtils.isEmpty(this.r)) {
            ArrayList arrayList2 = this.f;
            if (arrayList2 != null) {
                int i3 = 0;
                for (int size = arrayList2.size() - 1; size >= 0; size--) {
                    m11 m11Var = (m11) this.f.get(size);
                    calendar.setTimeInMillis(m11Var.b);
                    int i4 = calendar.get(5) + (calendar.get(2) * 100) + (calendar.get(1) * 10000);
                    if (i3 != i4) {
                        arrayList.add(rfc.s(ag6.u(m11Var.b / 1000, false)));
                        i3 = i4;
                    }
                    String str = this.r;
                    int i5 = bb.b;
                    rfc L = rfc.L(bb.class);
                    L.A = 3;
                    L.r = false;
                    L.I = m11Var;
                    L.n = str;
                    arrayList.add(L);
                }
            }
        } else {
            ArrayList arrayList3 = this.h;
            int size2 = arrayList3.size() - 1;
            int i6 = 0;
            while (size2 >= 0) {
                m11 m11Var2 = (m11) arrayList3.get(size2);
                calendar.setTimeInMillis(m11Var2.b);
                int i7 = calendar.get(i) + (calendar.get(i2) * 100) + (calendar.get(1) * 10000);
                if (i6 != i7) {
                    arrayList.add(rfc.s(ag6.u(m11Var2.b / 1000, false)));
                    i6 = i7;
                }
                String str2 = this.r;
                int i8 = bb.b;
                rfc L2 = rfc.L(bb.class);
                L2.A = 3;
                L2.r = false;
                L2.I = m11Var2;
                L2.n = str2;
                arrayList.add(L2);
                size2--;
                i = 5;
                i2 = 2;
            }
            if (this.n) {
                arrayList.add(rfc.p(32));
                arrayList.add(rfc.p(32));
                arrayList.add(rfc.p(32));
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        arrayList.add(rfc.D(null));
    }

    @Override // chc
    public final CharSequence a0() {
        return ag6.M0(2131742419, null);
    }

    @Override // chc
    public final void b0(rfc rfcVar, View view) {
        if (!rfcVar.I(bb.class) || this.actionBar.C()) {
            return;
        }
        finishFragment();
        this.e.a((m11) rfcVar.I);
    }

    @Override // chc
    public final boolean c0(rfc rfcVar, View view) {
        return false;
    }

    @Override // chc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.fragmentView = super.createView(context);
        a aVar = this.actionBar;
        int i = lvb.d6;
        jwb.h(i, getResourceProvider(), aVar);
        this.actionBar.setActionModeColor(lvb.w0(null, i, false));
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        a aVar2 = this.actionBar;
        int i2 = lvb.G6;
        jwb.l(aVar2, 5, i2, getResourceProvider());
        jwb.l(this.actionBar, 3, lvb.z8, getResourceProvider());
        jwb.l(this.actionBar, 1, i2, getResourceProvider());
        jwb.b(this.actionBar, i2, getResourceProvider(), true);
        this.actionBar.setCastShadows(true);
        this.actionBar.setActionBarMenuOnItemClick(new fp2(this, (byte) 28));
        r6 t = this.actionBar.t(null);
        NumberTextView numberTextView = new NumberTextView(t.getContext());
        this.s = numberTextView;
        numberTextView.setTextSize(18);
        this.s.setTypeface(pl.o());
        this.s.setTextColor(getThemedColor(lvb.y8));
        this.s.setOnTouchListener(new d12((byte) 11));
        t.addView(this.s, j0f.m(1.0f, 0, -1, 65, 0, 0));
        s7 b = this.actionBar.w().b(0, R.drawable.outline_header_search, getResourceProvider());
        b.N();
        b.I = new an0(this);
        this.x = b;
        b.setSearchFieldHint(ag6.M0(2131745508, null));
        this.x.setContentDescription(ag6.M0(2131745508, null));
        EditTextBoldCursor searchField = this.x.getSearchField();
        jwb.X(searchField, i2, getResourceProvider());
        jwb.D(searchField, lvb.Jj, getResourceProvider());
        jwb.v(searchField, i2, getResourceProvider());
        gab gabVar = new gab(context, null, 1, null);
        this.y = gabVar;
        gabVar.d.setText(ag6.M0(TextUtils.isEmpty(this.r) ? 2131742417 : 2131742416, null));
        this.y.e.setVisibility(8);
        this.y.e(false, false);
        this.y.setAnimateLayoutChange(true);
        ((FrameLayout) this.fragmentView).addView(this.y, j0f.c(-1.0f, -1));
        this.a.setEmptyView(this.y);
        this.a.j(new hq2(this, (byte) 21));
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return pl.B(getThemedColor(lvb.d6)) > 0.721f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.setActionModeColor(lvb.w0(null, lvb.d6, false));
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
        try {
            NumberTextView numberTextView = this.s;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(lvb.y8));
            }
            s7 s7Var = this.x;
            if (s7Var == null || s7Var.getSearchField() == null) {
                return;
            }
            this.x.getSearchField().setCursorColor(getThemedColor(lvb.G6));
        } catch (Exception e2) {
            ef4.g(e2, true);
        }
    }
}

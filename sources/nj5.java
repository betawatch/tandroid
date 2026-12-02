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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class nj5 extends sec {
    public final vhc e;
    public boolean n;
    public String r;
    public NumberTextView s;
    public r7 x;
    public a8b y;
    public ArrayList f = yzd.a(new dl3(this, 18));
    public final ArrayList h = new ArrayList();
    public final HashSet w = new HashSet();

    public nj5(ws wsVar, vhc vhcVar) {
        this.e = vhcVar;
    }

    @Override // sec
    public final void Z(ArrayList arrayList, qec qecVar) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeZone(TimeZone.getDefault());
        int i = 5;
        int i2 = 2;
        if (TextUtils.isEmpty(this.r)) {
            ArrayList arrayList2 = this.f;
            if (arrayList2 != null) {
                int i3 = 0;
                for (int size = arrayList2.size() - 1; size >= 0; size--) {
                    z01 z01Var = (z01) this.f.get(size);
                    calendar.setTimeInMillis(z01Var.b);
                    int i4 = calendar.get(5) + (calendar.get(2) * 100) + (calendar.get(1) * 10000);
                    if (i3 != i4) {
                        arrayList.add(hdc.s(ue6.u(z01Var.b / 1000, false)));
                        i3 = i4;
                    }
                    String str = this.r;
                    int i5 = ab.b;
                    hdc L = hdc.L(ab.class);
                    L.A = 3;
                    L.r = false;
                    L.I = z01Var;
                    L.n = str;
                    arrayList.add(L);
                }
            }
        } else {
            ArrayList arrayList3 = this.h;
            int size2 = arrayList3.size() - 1;
            int i6 = 0;
            while (size2 >= 0) {
                z01 z01Var2 = (z01) arrayList3.get(size2);
                calendar.setTimeInMillis(z01Var2.b);
                int i7 = calendar.get(i) + (calendar.get(i2) * 100) + (calendar.get(1) * 10000);
                if (i6 != i7) {
                    arrayList.add(hdc.s(ue6.u(z01Var2.b / 1000, false)));
                    i6 = i7;
                }
                String str2 = this.r;
                int i8 = ab.b;
                hdc L2 = hdc.L(ab.class);
                L2.A = 3;
                L2.r = false;
                L2.I = z01Var2;
                L2.n = str2;
                arrayList.add(L2);
                size2--;
                i = 5;
                i2 = 2;
            }
            if (this.n) {
                arrayList.add(hdc.p(32));
                arrayList.add(hdc.p(32));
                arrayList.add(hdc.p(32));
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        arrayList.add(hdc.D(null));
    }

    @Override // sec
    public final CharSequence a0() {
        return ue6.M0(2131742465, null);
    }

    @Override // sec
    public final void b0(hdc hdcVar, View view) {
        if (!hdcVar.I(ab.class) || this.actionBar.C()) {
            return;
        }
        finishFragment();
        this.e.a((z01) hdcVar.I);
    }

    @Override // sec
    public final boolean c0(hdc hdcVar, View view) {
        return false;
    }

    @Override // sec, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.fragmentView = super.createView(context);
        a aVar = this.actionBar;
        int i = etb.d6;
        cub.h(i, getResourceProvider(), aVar);
        this.actionBar.setActionModeColor(etb.w0(null, i, false));
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        a aVar2 = this.actionBar;
        int i2 = etb.G6;
        cub.l(aVar2, 5, i2, getResourceProvider());
        cub.l(this.actionBar, 3, etb.z8, getResourceProvider());
        cub.l(this.actionBar, 1, i2, getResourceProvider());
        cub.b(this.actionBar, i2, getResourceProvider(), true);
        this.actionBar.setCastShadows(true);
        this.actionBar.setActionBarMenuOnItemClick(new ro2(this, (byte) 28));
        r6 t = this.actionBar.t(null);
        NumberTextView numberTextView = new NumberTextView(t.getContext());
        this.s = numberTextView;
        numberTextView.setTextSize(18);
        this.s.setTypeface(gl.o());
        this.s.setTextColor(getThemedColor(etb.y8));
        this.s.setOnTouchListener(new q02((byte) 11));
        t.addView(this.s, vxe.m(1.0f, 0, -1, 65, 0, 0));
        r7 b = this.actionBar.x().b(0, R.drawable.outline_header_search, getResourceProvider());
        b.N();
        b.I = new nm0(this);
        this.x = b;
        b.setSearchFieldHint(ue6.M0(2131745551, null));
        this.x.setContentDescription(ue6.M0(2131745551, null));
        EditTextBoldCursor searchField = this.x.getSearchField();
        cub.X(searchField, i2, getResourceProvider());
        cub.D(searchField, etb.Jj, getResourceProvider());
        cub.v(searchField, i2, getResourceProvider());
        a8b a8bVar = new a8b(context, null, 1, null);
        this.y = a8bVar;
        a8bVar.d.setText(ue6.M0(TextUtils.isEmpty(this.r) ? 2131742463 : 2131742462, null));
        this.y.e.setVisibility(8);
        this.y.e(false, false);
        this.y.setAnimateLayoutChange(true);
        ((FrameLayout) this.fragmentView).addView(this.y, vxe.c(-1.0f, -1));
        this.a.setEmptyView(this.y);
        this.a.j(new tp2(this, (byte) 21));
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return gl.B(getThemedColor(etb.d6)) > 0.721f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.setActionModeColor(etb.w0(null, etb.d6, false));
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
        try {
            NumberTextView numberTextView = this.s;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(etb.y8));
            }
            r7 r7Var = this.x;
            if (r7Var == null || r7Var.getSearchField() == null) {
                return;
            }
            this.x.getSearchField().setCursorColor(getThemedColor(etb.G6));
        } catch (Exception e2) {
            zd4.g(e2, true);
        }
    }
}

// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class jtd extends e implements m28 {
    public String H;
    public yob I;
    public boolean J;
    public SpannableStringBuilder K;
    public final boolean L;
    public final eqd M;
    public final dqd N;
    public final TLRPC.TL_theme O;
    public EditTextBoldCursor a;
    public EditTextBoldCursor b;
    public t7 c;
    public ond d;
    public ond e;
    public ftd f;
    public wod h;
    public ond n;
    public df r;
    public mr5 s;
    public EditTextBoldCursor w;
    public LinearLayout x;
    public int y;

    public jtd(eqd eqdVar, dqd dqdVar, boolean z) {
        super(null);
        this.M = eqdVar;
        this.N = dqdVar;
        this.O = dqdVar != null ? dqdVar.r : eqdVar.J;
        this.currentAccount = dqdVar != null ? dqdVar.t : eqdVar.I;
        this.L = z;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(fqd.dd));
        hashSet.add(Integer.valueOf(fqd.xb));
        hashSet.add(Integer.valueOf(fqd.wb));
        hashSet.add(Integer.valueOf(fqd.vb));
        hashSet.add(Integer.valueOf(fqd.ub));
        hashSet.add(Integer.valueOf(fqd.nb));
        hashSet.add(Integer.valueOf(fqd.mb));
        hashSet.add(Integer.valueOf(fqd.qb));
        hashSet.add(Integer.valueOf(fqd.pb));
        hashSet.add(Integer.valueOf(fqd.ob));
        hashSet.add(Integer.valueOf(fqd.lb));
        hashSet.add(Integer.valueOf(fqd.na));
        hashSet.add(Integer.valueOf(fqd.Oc));
        hashSet.add(Integer.valueOf(fqd.la));
        hashSet.add(Integer.valueOf(fqd.X6));
        hashSet.add(Integer.valueOf(fqd.q6));
        hashSet.add(Integer.valueOf(fqd.z6));
        hashSet.add(Integer.valueOf(fqd.j7));
        hashSet.add(Integer.valueOf(fqd.v6));
        hashSet.add(Integer.valueOf(fqd.F6));
        hashSet.add(Integer.valueOf(fqd.n8));
        hashSet.add(Integer.valueOf(fqd.u8));
        hashSet.add(Integer.valueOf(fqd.p8));
        hashSet.add(Integer.valueOf(fqd.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        final byte b = 1;
        this.actionBar.setAllowOverlayTitle(true);
        a aVar = this.actionBar;
        boolean z = this.L;
        if (z) {
            aVar.setTitle(oo6.M0(2131747886, null));
        } else {
            aVar.setTitle(oo6.M0(2131751141, null));
        }
        this.actionBar.setActionBarMenuOnItemClick(new t39(this, (byte) 19));
        this.c = this.actionBar.y().d(1, oo6.M0(2131751277, null).toUpperCase());
        LinearLayout linearLayout = new LinearLayout(context);
        this.fragmentView = linearLayout;
        hrd.h(fqd.U6, null, linearLayout);
        LinearLayout linearLayout2 = (LinearLayout) this.fragmentView;
        linearLayout2.setOrientation(1);
        this.fragmentView.setOnTouchListener(new p72((byte) 25));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.x = linearLayout3;
        linearLayout3.setOrientation(1);
        LinearLayout linearLayout4 = this.x;
        int i = fqd.X5;
        hrd.h(i, null, linearLayout4);
        linearLayout2.addView(this.x, hyg.o(-1, -2));
        mr5 mr5Var = new mr5(context, 23);
        this.s = mr5Var;
        mr5Var.setText(oo6.M0(2131748839, null));
        this.x.addView(this.s);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.b = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 18.0f);
        EditTextBoldCursor editTextBoldCursor2 = this.b;
        int i2 = fqd.B6;
        hrd.D(editTextBoldCursor2, i2, null);
        EditTextBoldCursor editTextBoldCursor3 = this.b;
        int i3 = fqd.A6;
        hrd.X(editTextBoldCursor3, i3, null);
        this.b.setMaxLines(1);
        this.b.setLines(1);
        this.b.setGravity((oo6.a0 ? 5 : 3) | 16);
        this.b.setBackgroundDrawable(null);
        final byte b2 = 0;
        this.b.setPadding(0, 0, 0, 0);
        this.b.setSingleLine(true);
        this.b.setFilters(new InputFilter[]{new InputFilter.LengthFilter(128)});
        this.b.setInputType(163872);
        this.b.setImeOptions(6);
        this.b.setHint(oo6.M0(2131743625, null));
        hrd.v(this.b, i3, null);
        this.b.setCursorSize(an.M(20.0f));
        this.b.setCursorWidth(1.5f);
        this.x.addView(this.b, hyg.k(23.0f, 0.0f, 23.0f, 0.0f, -1, 50));
        this.b.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: htd
            public final /* synthetic */ jtd b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i4, KeyEvent keyEvent) {
                t7 t7Var;
                byte b3 = b2;
                jtd jtdVar = this.b;
                switch (b3) {
                    case 0:
                        if (i4 == 6) {
                            an.x1(jtdVar.b);
                            break;
                        }
                        break;
                    default:
                        if (i4 == 6 && (t7Var = jtdVar.c) != null) {
                            t7Var.performClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        this.x.addView(new m6e(context, (byte) 1), new LinearLayout.LayoutParams(-1, 1));
        LinearLayout linearLayout5 = new LinearLayout(context);
        linearLayout5.setOrientation(0);
        this.x.addView(linearLayout5, hyg.k(23.0f, 0.0f, 23.0f, 0.0f, -1, 50));
        EditTextBoldCursor editTextBoldCursor4 = new EditTextBoldCursor(context);
        this.w = editTextBoldCursor4;
        editTextBoldCursor4.setText(getMessagesController().S2 + "/addtheme/");
        this.w.setTextSize(1, 18.0f);
        hrd.D(this.w, i2, null);
        hrd.X(this.w, i3, null);
        this.w.setMaxLines(1);
        this.w.setLines(1);
        this.w.setEnabled(false);
        this.w.setBackgroundDrawable(null);
        this.w.setPadding(0, 0, 0, 0);
        this.w.setSingleLine(true);
        this.w.setInputType(163840);
        this.w.setImeOptions(6);
        linearLayout5.addView(this.w, hyg.o(-2, 50));
        EditTextBoldCursor editTextBoldCursor5 = new EditTextBoldCursor(context);
        this.a = editTextBoldCursor5;
        editTextBoldCursor5.setTextSize(1, 18.0f);
        hrd.D(this.a, i2, null);
        hrd.X(this.a, i3, null);
        this.a.setMaxLines(1);
        this.a.setLines(1);
        this.a.setBackgroundDrawable(null);
        this.a.setPadding(0, 0, 0, 0);
        this.a.setSingleLine(true);
        this.a.setInputType(163872);
        this.a.setImeOptions(6);
        this.a.setHint(oo6.M0(2131745057, null));
        hrd.v(this.a, i3, null);
        this.a.setCursorSize(an.M(20.0f));
        this.a.setCursorWidth(1.5f);
        linearLayout5.addView(this.a, hyg.o(-1, 50));
        this.a.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: htd
            public final /* synthetic */ jtd b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i4, KeyEvent keyEvent) {
                t7 t7Var;
                byte b3 = b;
                jtd jtdVar = this.b;
                switch (b3) {
                    case 0:
                        if (i4 == 6) {
                            an.x1(jtdVar.b);
                            break;
                        }
                        break;
                    default:
                        if (i4 == 6 && (t7Var = jtdVar.c) != null) {
                            t7Var.performClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        this.a.addTextChangedListener(new gs6(this, (byte) 22));
        if (z) {
            this.a.setOnFocusChangeListener(new lv0(this, (byte) 19));
        }
        ond ondVar = new ond(context);
        this.e = ondVar;
        int i4 = fqd.V6;
        hrd.Z(ondVar, context, R.drawable.greydivider_bottom, i4);
        this.e.setVisibility(8);
        this.e.setBottomPadding(0);
        linearLayout2.addView(this.e, hyg.o(-1, -2));
        ond ondVar2 = new ond(context);
        this.d = ondVar2;
        ondVar2.getTextView().setMovementMethod(new wm((byte) 3));
        hrd.C(this.d.getTextView(), fqd.E6, null);
        ond ondVar3 = this.d;
        if (z) {
            ondVar3.setText(an.X2(oo6.M0(2131743634, null)));
        } else {
            SpannableStringBuilder X2 = an.X2(oo6.M0(2131743593, null));
            this.K = X2;
            ondVar3.setText(X2);
        }
        linearLayout2.addView(this.d, hyg.o(-1, -2));
        ond ondVar4 = this.d;
        if (z) {
            hrd.Z(ondVar4, context, R.drawable.greydivider, i4);
            ftd ftdVar = new ftd(context, this.parentLayout, 1);
            this.f = ftdVar;
            linearLayout2.addView(ftdVar, hyg.o(-1, -2));
            wod wodVar = new wod(context);
            this.h = wodVar;
            f3a L0 = fqd.L0(true);
            drd M = hrd.M(i);
            drd M2 = hrd.M(fqd.c6);
            wodVar.setBackground(L0);
            hrd.j(wodVar, L0, M, M2, null);
            this.h.b(oo6.M0(2131743248, null), false);
            linearLayout2.addView(this.h, hyg.o(-1, -2));
            this.h.setOnClickListener(new kkd(this, context, (byte) 4));
            ond ondVar5 = new ond(context);
            this.n = ondVar5;
            ondVar5.setText(an.X2(oo6.M0(2131743247, null)));
            hrd.Z(this.n, context, R.drawable.greydivider_bottom, i4);
            linearLayout2.addView(this.n, hyg.o(-1, -2));
        } else {
            hrd.Z(ondVar4, context, R.drawable.greydivider_bottom, i4);
        }
        TLRPC.TL_theme tL_theme = this.O;
        if (tL_theme != null) {
            this.J = true;
            this.b.setText(tL_theme.title);
            EditTextBoldCursor editTextBoldCursor6 = this.b;
            editTextBoldCursor6.setSelection(editTextBoldCursor6.length());
            this.a.setText(tL_theme.slug);
            EditTextBoldCursor editTextBoldCursor7 = this.a;
            editTextBoldCursor7.setSelection(editTextBoldCursor7.length());
            this.J = false;
        }
        return this.fragmentView;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        df dfVar;
        df dfVar2;
        int i3 = q28.N2;
        dqd dqdVar = this.N;
        eqd eqdVar = this.M;
        if (i == i3) {
            eqd eqdVar2 = (eqd) objArr[0];
            dqd dqdVar2 = (dqd) objArr[1];
            if (eqdVar2 == eqdVar && dqdVar2 == dqdVar && (dfVar2 = this.r) != null) {
                try {
                    dfVar2.dismiss();
                    this.r = null;
                } catch (Exception e) {
                    lk4.g(e, true);
                }
                fqd.q(eqdVar, true, false);
                finishFragment();
                return;
            }
            return;
        }
        if (i == q28.O2) {
            eqd eqdVar3 = (eqd) objArr[0];
            dqd dqdVar3 = (dqd) objArr[1];
            if (eqdVar3 == eqdVar && dqdVar3 == dqdVar && (dfVar = this.r) != null) {
                try {
                    dfVar.dismiss();
                    this.r = null;
                } catch (Exception e2) {
                    lk4.g(e2, true);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jrd(this.a, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.e6));
        arrayList.add(new jrd(this.a, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.f6));
        arrayList.add(new jrd(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.Pc));
        arrayList.add(new jrd(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.Qc));
        arrayList.add(new jrd(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.Fd));
        arrayList.add(new jrd(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.Lb));
        arrayList.add(new jrd(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.Hd));
        arrayList.add(new jrd(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.Nb));
        arrayList.add(new jrd(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.Jd));
        arrayList.add(new jrd(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.Ob));
        arrayList.add(new jrd(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.Ld));
        arrayList.add(new jrd(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.Qb));
        arrayList.add(new jrd(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.Yd));
        arrayList.add(new jrd(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.dc));
        arrayList.add(new jrd(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.Zd));
        arrayList.add(new jrd(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.Yb));
        return arrayList;
    }

    public final boolean h0(String str, boolean z) {
        String str2;
        yob yobVar = this.I;
        if (yobVar != null) {
            an.r(yobVar);
            this.I = null;
            this.H = null;
            if (this.y != 0) {
                ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.y, true);
            }
        }
        if (str != null) {
            if (str.startsWith("_") || str.endsWith("_")) {
                n0(fqd.j7, oo6.M0(2131745061, null));
                return false;
            }
            for (int i = 0; i < str.length(); i++) {
                char charAt = str.charAt(i);
                if (i == 0 && charAt >= '0' && charAt <= '9') {
                    if (z) {
                        dl.r0(this, oo6.M0(2131743639, null), oo6.M0(2131745058, null), null);
                        return false;
                    }
                    n0(fqd.j7, oo6.M0(2131745058, null));
                    return false;
                }
                if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                    if (z) {
                        dl.r0(this, oo6.M0(2131743639, null), oo6.M0(2131745061, null), null);
                        return false;
                    }
                    n0(fqd.j7, oo6.M0(2131745061, null));
                    return false;
                }
            }
        }
        if (str == null || str.length() < 5) {
            if (z) {
                dl.r0(this, oo6.M0(2131743639, null), oo6.M0(2131745059, null), null);
                return false;
            }
            n0(fqd.j7, oo6.M0(2131745059, null));
            return false;
        }
        if (str.length() > 64) {
            if (z) {
                dl.r0(this, oo6.M0(2131743639, null), oo6.M0(2131745060, null), null);
                return false;
            }
            n0(fqd.j7, oo6.M0(2131745060, null));
            return false;
        }
        if (!z) {
            TLRPC.TL_theme tL_theme = this.O;
            if (tL_theme == null || (str2 = tL_theme.slug) == null) {
                str2 = "";
            }
            if (str.equals(str2)) {
                n0(fqd.q6, oo6.a0("SetUrlAvailable", null, 2131745064, str));
                return true;
            }
            n0(fqd.z6, oo6.M0(2131745063, null));
            this.H = str;
            yob yobVar2 = new yob(this, str, (byte) 27);
            this.I = yobVar2;
            an.i3(yobVar2, 300L);
        }
        return true;
    }

    public final void i0(String str) {
        jqc jqcVar = new jqc();
        jqcVar.slug = str;
        jqcVar.title = "";
        this.y = ConnectionsManager.getInstance(this.currentAccount).sendRequest(jqcVar, new z2b(this, str, (byte) 17), 2);
    }

    public final void j0(TLRPC.TL_theme tL_theme) {
        try {
            this.r.dismiss();
            this.r = null;
        } catch (Exception e) {
            lk4.g(e, true);
        }
        fqd.I1(this.M, this.N, tL_theme, this.currentAccount, false);
        finishFragment();
    }

    public final void k0(TLRPC.TL_error tL_error, ztc ztcVar) {
        try {
            this.r.dismiss();
            this.r = null;
        } catch (Exception e) {
            lk4.g(e, true);
        }
        dl.c0(this.currentAccount, tL_error, this, ztcVar, new Object[0]);
    }

    public final /* synthetic */ void l0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    public final void m0() {
        if (!h0(this.a.getText().toString(), true) || getParentActivity() == null) {
            return;
        }
        if (this.b.length() == 0) {
            dl.r0(this, oo6.M0(2131743639, null), oo6.M0(2131743626, null), null);
            return;
        }
        boolean z = this.L;
        TLRPC.TL_theme tL_theme = this.O;
        if (z) {
            String str = tL_theme.title;
            df dfVar = new df(3, null, getParentActivity());
            this.r = dfVar;
            dfVar.setOnCancelListener(new itd());
            this.r.show();
            String obj = this.b.getText().toString();
            tL_theme.title = obj;
            eqd eqdVar = this.M;
            eqdVar.a = obj;
            eqdVar.J.slug = this.a.getText().toString();
            fqd.w1(eqdVar, true, true, true);
            return;
        }
        String str2 = tL_theme.slug;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = tL_theme.title;
        String str4 = str3 != null ? str3 : "";
        String obj2 = this.a.getText().toString();
        String obj3 = this.b.getText().toString();
        if (str2.equals(obj2) && str4.equals(obj3)) {
            finishFragment();
            return;
        }
        this.r = new df(3, null, getParentActivity());
        ztc ztcVar = new ztc();
        b4c b4cVar = new b4c();
        b4cVar.id = tL_theme.id;
        b4cVar.access_hash = tL_theme.access_hash;
        ztcVar.theme = b4cVar;
        ztcVar.format = "android";
        ztcVar.slug = obj2;
        ztcVar.title = obj3;
        int sendRequest = ConnectionsManager.getInstance(this.currentAccount).sendRequest(ztcVar, new z2b(this, ztcVar, (byte) 18), 2);
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(sendRequest, this.classGuid);
        this.r.setOnCancelListener(new xv0(this, sendRequest, (byte) 9));
        this.r.show();
    }

    public final void n0(int i, String str) {
        boolean isEmpty = TextUtils.isEmpty(str);
        ond ondVar = this.e;
        boolean z = this.L;
        if (isEmpty) {
            ondVar.setVisibility(8);
            ond ondVar2 = this.d;
            if (z) {
                hrd.Z(ondVar2, getParentActivity(), R.drawable.greydivider, fqd.V6);
                return;
            } else {
                hrd.Z(ondVar2, getParentActivity(), R.drawable.greydivider_bottom, fqd.V6);
                return;
            }
        }
        ondVar.setVisibility(0);
        this.e.setText(str);
        this.e.setTag(Integer.valueOf(i));
        this.e.setTextColorByKey(i);
        ond ondVar3 = this.d;
        if (z) {
            hrd.Z(ondVar3, getParentActivity(), R.drawable.greydivider_top, fqd.V6);
        } else {
            ondVar3.setBackgroundDrawable(null);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, q28.N2);
        getNotificationCenter().b(this, q28.O2);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, q28.N2);
        getNotificationCenter().n(this, q28.O2);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        if (!wp7.g1().getBoolean("view_animations", true) && this.L) {
            this.a.requestFocus();
            an.J3(this.a);
        }
        an.a3(getParentActivity(), this.classGuid);
        an.C2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            EditTextBoldCursor editTextBoldCursor = this.b;
            if (editTextBoldCursor != null) {
                hrd.l(editTextBoldCursor, 30, fqd.A6, null);
            }
            EditTextBoldCursor editTextBoldCursor2 = this.a;
            if (editTextBoldCursor2 != null) {
                hrd.l(editTextBoldCursor2, 30, fqd.A6, null);
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z || this.L) {
            return;
        }
        this.a.requestFocus();
        an.J3(this.a);
    }
}

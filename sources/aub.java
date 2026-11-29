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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class aub extends e implements kp7 {
    public String E;
    public wbb F;
    public boolean G;
    public SpannableStringBuilder H;
    public final boolean I;
    public final arb J;
    public final zqb K;
    public final TLRPC.TL_theme L;
    public EditTextBoldCursor a;
    public EditTextBoldCursor b;
    public r7 c;
    public job d;
    public job e;
    public vtb f;
    public rpb h;
    public job n;
    public ie r;
    public fh5 s;
    public EditTextBoldCursor w;
    public LinearLayout x;
    public int y;

    public aub(arb arbVar, zqb zqbVar, boolean z) {
        super(null);
        this.J = arbVar;
        this.K = zqbVar;
        this.L = zqbVar != null ? zqbVar.r : arbVar.G;
        this.currentAccount = zqbVar != null ? zqbVar.t : arbVar.F;
        this.I = z;
    }

    public final boolean Z(String str, boolean z) {
        String str2;
        wbb wbbVar = this.F;
        if (wbbVar != null) {
            hm.r(wbbVar);
            this.F = null;
            this.E = null;
            if (this.y != 0) {
                ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.y, true);
            }
        }
        if (str != null) {
            if (str.startsWith("_") || str.endsWith("_")) {
                f0(brb.p7, nd6.M0(2131745201, null));
                return false;
            }
            for (int i = 0; i < str.length(); i++) {
                char charAt = str.charAt(i);
                if (i == 0 && charAt >= '0' && charAt <= '9') {
                    if (z) {
                        jk.r0(this, nd6.M0(2131743811, null), nd6.M0(2131745198, null), null);
                        return false;
                    }
                    f0(brb.p7, nd6.M0(2131745198, null));
                    return false;
                }
                if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                    if (z) {
                        jk.r0(this, nd6.M0(2131743811, null), nd6.M0(2131745201, null), null);
                        return false;
                    }
                    f0(brb.p7, nd6.M0(2131745201, null));
                    return false;
                }
            }
        }
        if (str == null || str.length() < 5) {
            if (z) {
                jk.r0(this, nd6.M0(2131743811, null), nd6.M0(2131745199, null), null);
                return false;
            }
            f0(brb.p7, nd6.M0(2131745199, null));
            return false;
        }
        if (str.length() > 64) {
            if (z) {
                jk.r0(this, nd6.M0(2131743811, null), nd6.M0(2131745200, null), null);
                return false;
            }
            f0(brb.p7, nd6.M0(2131745200, null));
            return false;
        }
        if (!z) {
            TLRPC.TL_theme tL_theme = this.L;
            if (tL_theme == null || (str2 = tL_theme.slug) == null) {
                str2 = "";
            }
            if (str.equals(str2)) {
                f0(brb.w6, nd6.a0("SetUrlAvailable", null, 2131745204, str));
                return true;
            }
            f0(brb.F6, nd6.M0(2131745203, null));
            this.E = str;
            wbb wbbVar2 = new wbb(this, str, (byte) 11);
            this.F = wbbVar2;
            hm.d3(wbbVar2, 300L);
        }
        return true;
    }

    public final /* synthetic */ void a0(String str) {
        TL_account.createTheme createtheme = new TL_account.createTheme();
        createtheme.slug = str;
        createtheme.title = "";
        createtheme.document = new TLRPC.TL_inputDocumentEmpty();
        this.y = ConnectionsManager.getInstance(this.currentAccount).sendRequest(createtheme, new dva(this, str, (byte) 14), 2);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(brb.jd));
        hashSet.add(Integer.valueOf(brb.Db));
        hashSet.add(Integer.valueOf(brb.Cb));
        hashSet.add(Integer.valueOf(brb.Bb));
        hashSet.add(Integer.valueOf(brb.Ab));
        hashSet.add(Integer.valueOf(brb.tb));
        hashSet.add(Integer.valueOf(brb.sb));
        hashSet.add(Integer.valueOf(brb.wb));
        hashSet.add(Integer.valueOf(brb.vb));
        hashSet.add(Integer.valueOf(brb.ub));
        hashSet.add(Integer.valueOf(brb.rb));
        hashSet.add(Integer.valueOf(brb.ta));
        hashSet.add(Integer.valueOf(brb.Uc));
        hashSet.add(Integer.valueOf(brb.ra));
        hashSet.add(Integer.valueOf(brb.d7));
        hashSet.add(Integer.valueOf(brb.w6));
        hashSet.add(Integer.valueOf(brb.F6));
        hashSet.add(Integer.valueOf(brb.p7));
        hashSet.add(Integer.valueOf(brb.B6));
        hashSet.add(Integer.valueOf(brb.L6));
        hashSet.add(Integer.valueOf(brb.t8));
        hashSet.add(Integer.valueOf(brb.A8));
        hashSet.add(Integer.valueOf(brb.v8));
        hashSet.add(Integer.valueOf(brb.s8));
    }

    public final void b0(TLRPC.TL_theme tL_theme) {
        try {
            this.r.dismiss();
            this.r = null;
        } catch (Exception e) {
            fd4.g(e, true);
        }
        brb.G1(this.J, this.K, tL_theme, this.currentAccount, false);
        finishFragment();
    }

    public final void c0(TLRPC.TL_error tL_error, TL_account.updateTheme updatetheme) {
        try {
            this.r.dismiss();
            this.r = null;
        } catch (Exception e) {
            fd4.g(e, true);
        }
        jk.c0(this.currentAccount, tL_error, this, updatetheme, new Object[0]);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        final byte b = 1;
        this.actionBar.setAllowOverlayTitle(true);
        a aVar = this.actionBar;
        boolean z = this.I;
        if (z) {
            aVar.setTitle(nd6.M0(2131747974, null));
        } else {
            aVar.setTitle(nd6.M0(2131751151, null));
        }
        this.actionBar.setActionBarMenuOnItemClick(new eq8(this, (byte) 20));
        this.c = this.actionBar.u().e(1, nd6.M0(2131751287, null).toUpperCase());
        LinearLayout linearLayout = new LinearLayout(context);
        this.fragmentView = linearLayout;
        asb.h(brb.a7, null, linearLayout);
        LinearLayout linearLayout2 = (LinearLayout) this.fragmentView;
        linearLayout2.setOrientation(1);
        this.fragmentView.setOnTouchListener(new a12((byte) 29));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.x = linearLayout3;
        linearLayout3.setOrientation(1);
        LinearLayout linearLayout4 = this.x;
        int i = brb.d6;
        asb.h(i, null, linearLayout4);
        linearLayout2.addView(this.x, dve.o(-1, -2));
        fh5 fh5Var = new fh5(context, 23);
        this.s = fh5Var;
        fh5Var.setText(nd6.M0(2131748919, null));
        this.x.addView(this.s);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.b = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 18.0f);
        EditTextBoldCursor editTextBoldCursor2 = this.b;
        int i2 = brb.H6;
        asb.D(editTextBoldCursor2, i2, null);
        EditTextBoldCursor editTextBoldCursor3 = this.b;
        int i3 = brb.G6;
        asb.X(editTextBoldCursor3, i3, null);
        this.b.setMaxLines(1);
        this.b.setLines(1);
        this.b.setGravity((nd6.a0 ? 5 : 3) | 16);
        this.b.setBackgroundDrawable(null);
        final byte b2 = 0;
        this.b.setPadding(0, 0, 0, 0);
        this.b.setSingleLine(true);
        this.b.setFilters(new InputFilter[]{new InputFilter.LengthFilter(128)});
        this.b.setInputType(163872);
        this.b.setImeOptions(6);
        this.b.setHint(nd6.M0(2131743797, null));
        asb.v(this.b, i3, null);
        this.b.setCursorSize(hm.L(20.0f));
        this.b.setCursorWidth(1.5f);
        this.x.addView(this.b, dve.k(23.0f, 0.0f, 23.0f, 0.0f, -1, 50));
        this.b.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: xtb
            public final /* synthetic */ aub b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i4, KeyEvent keyEvent) {
                r7 r7Var;
                byte b3 = b2;
                aub aubVar = this.b;
                switch (b3) {
                    case 0:
                        if (i4 == 6) {
                            hm.t1(aubVar.b);
                            break;
                        }
                        break;
                    default:
                        if (i4 == 6 && (r7Var = aubVar.c) != null) {
                            r7Var.performClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        this.x.addView(new q6c(context, (byte) 1), new LinearLayout.LayoutParams(-1, 1));
        LinearLayout linearLayout5 = new LinearLayout(context);
        linearLayout5.setOrientation(0);
        this.x.addView(linearLayout5, dve.k(23.0f, 0.0f, 23.0f, 0.0f, -1, 50));
        EditTextBoldCursor editTextBoldCursor4 = new EditTextBoldCursor(context);
        this.w = editTextBoldCursor4;
        editTextBoldCursor4.setText(getMessagesController().N2 + "/addtheme/");
        this.w.setTextSize(1, 18.0f);
        asb.D(this.w, i2, null);
        asb.X(this.w, i3, null);
        this.w.setMaxLines(1);
        this.w.setLines(1);
        this.w.setEnabled(false);
        this.w.setBackgroundDrawable(null);
        this.w.setPadding(0, 0, 0, 0);
        this.w.setSingleLine(true);
        this.w.setInputType(163840);
        this.w.setImeOptions(6);
        linearLayout5.addView(this.w, dve.o(-2, 50));
        EditTextBoldCursor editTextBoldCursor5 = new EditTextBoldCursor(context);
        this.a = editTextBoldCursor5;
        editTextBoldCursor5.setTextSize(1, 18.0f);
        asb.D(this.a, i2, null);
        asb.X(this.a, i3, null);
        this.a.setMaxLines(1);
        this.a.setLines(1);
        this.a.setBackgroundDrawable(null);
        this.a.setPadding(0, 0, 0, 0);
        this.a.setSingleLine(true);
        this.a.setInputType(163872);
        this.a.setImeOptions(6);
        this.a.setHint(nd6.M0(2131745197, null));
        asb.v(this.a, i3, null);
        this.a.setCursorSize(hm.L(20.0f));
        this.a.setCursorWidth(1.5f);
        linearLayout5.addView(this.a, dve.o(-1, 50));
        this.a.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: xtb
            public final /* synthetic */ aub b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i4, KeyEvent keyEvent) {
                r7 r7Var;
                byte b3 = b;
                aub aubVar = this.b;
                switch (b3) {
                    case 0:
                        if (i4 == 6) {
                            hm.t1(aubVar.b);
                            break;
                        }
                        break;
                    default:
                        if (i4 == 6 && (r7Var = aubVar.c) != null) {
                            r7Var.performClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        byte b3 = 19;
        this.a.addTextChangedListener(new ti6(this, b3));
        if (z) {
            this.a.setOnFocusChangeListener(new ut0(this, b3));
        }
        job jobVar = new job(context);
        this.e = jobVar;
        int i4 = brb.b7;
        asb.Z(jobVar, context, R.drawable.greydivider_bottom, i4);
        this.e.setVisibility(8);
        this.e.setBottomPadding(0);
        linearLayout2.addView(this.e, dve.o(-1, -2));
        job jobVar2 = new job(context);
        this.d = jobVar2;
        jobVar2.getTextView().setMovementMethod(new dm((byte) 3));
        asb.C(this.d.getTextView(), brb.K6, null);
        job jobVar3 = this.d;
        if (z) {
            jobVar3.setText(hm.S2(nd6.M0(2131743806, null)));
        } else {
            SpannableStringBuilder S2 = hm.S2(nd6.M0(2131743765, null));
            this.H = S2;
            jobVar3.setText(S2);
        }
        linearLayout2.addView(this.d, dve.o(-1, -2));
        job jobVar4 = this.d;
        if (z) {
            asb.Z(jobVar4, context, R.drawable.greydivider, i4);
            vtb vtbVar = new vtb(context, this.parentLayout, 1);
            this.f = vtbVar;
            linearLayout2.addView(vtbVar, dve.o(-1, -2));
            rpb rpbVar = new rpb(context);
            this.h = rpbVar;
            hg0 L0 = brb.L0(true);
            wrb M = asb.M(i);
            wrb M2 = asb.M(brb.i6);
            rpbVar.setBackground(L0);
            asb.j(rpbVar, L0, M, M2, null);
            this.h.b(nd6.M0(2131743422, null), false);
            linearLayout2.addView(this.h, dve.o(-1, -2));
            this.h.setOnClickListener(new jmb(this, context, (byte) 1));
            job jobVar5 = new job(context);
            this.n = jobVar5;
            jobVar5.setText(hm.S2(nd6.M0(2131743421, null)));
            asb.Z(this.n, context, R.drawable.greydivider_bottom, i4);
            linearLayout2.addView(this.n, dve.o(-1, -2));
        } else {
            asb.Z(jobVar4, context, R.drawable.greydivider_bottom, i4);
        }
        TLRPC.TL_theme tL_theme = this.L;
        if (tL_theme != null) {
            this.G = true;
            this.b.setText(tL_theme.title);
            EditTextBoldCursor editTextBoldCursor6 = this.b;
            editTextBoldCursor6.setSelection(editTextBoldCursor6.length());
            this.a.setText(tL_theme.slug);
            EditTextBoldCursor editTextBoldCursor7 = this.a;
            editTextBoldCursor7.setSelection(editTextBoldCursor7.length());
            this.G = false;
        }
        return this.fragmentView;
    }

    public final /* synthetic */ void d0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ie ieVar;
        ie ieVar2;
        int i3 = op7.L2;
        zqb zqbVar = this.K;
        arb arbVar = this.J;
        if (i == i3) {
            arb arbVar2 = (arb) objArr[0];
            zqb zqbVar2 = (zqb) objArr[1];
            if (arbVar2 == arbVar && zqbVar2 == zqbVar && (ieVar2 = this.r) != null) {
                try {
                    ieVar2.dismiss();
                    this.r = null;
                } catch (Exception e) {
                    fd4.g(e, true);
                }
                brb.t(arbVar, true, false);
                finishFragment();
                return;
            }
            return;
        }
        if (i == op7.M2) {
            arb arbVar3 = (arb) objArr[0];
            zqb zqbVar3 = (zqb) objArr[1];
            if (arbVar3 == arbVar && zqbVar3 == zqbVar && (ieVar = this.r) != null) {
                try {
                    ieVar.dismiss();
                    this.r = null;
                } catch (Exception e2) {
                    fd4.g(e2, true);
                }
            }
        }
    }

    public final void e0() {
        if (!Z(this.a.getText().toString(), true) || getParentActivity() == null) {
            return;
        }
        if (this.b.length() == 0) {
            jk.r0(this, nd6.M0(2131743811, null), nd6.M0(2131743798, null), null);
            return;
        }
        boolean z = this.I;
        TLRPC.TL_theme tL_theme = this.L;
        if (z) {
            String str = tL_theme.title;
            ie ieVar = new ie(3, null, getParentActivity());
            this.r = ieVar;
            ieVar.setOnCancelListener(new ztb());
            this.r.show();
            String obj = this.b.getText().toString();
            tL_theme.title = obj;
            arb arbVar = this.J;
            arbVar.a = obj;
            arbVar.G.slug = this.a.getText().toString();
            brb.v1(arbVar, true, true, true);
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
        this.r = new ie(3, null, getParentActivity());
        TL_account.updateTheme updatetheme = new TL_account.updateTheme();
        TLRPC.TL_inputTheme tL_inputTheme = new TLRPC.TL_inputTheme();
        tL_inputTheme.id = tL_theme.id;
        tL_inputTheme.access_hash = tL_theme.access_hash;
        updatetheme.theme = tL_inputTheme;
        updatetheme.format = "android";
        updatetheme.slug = obj2;
        int i = updatetheme.flags;
        updatetheme.title = obj3;
        updatetheme.flags = i | 3;
        int sendRequest = ConnectionsManager.getInstance(this.currentAccount).sendRequest(updatetheme, new dva(this, updatetheme, (byte) 15), 2);
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(sendRequest, this.classGuid);
        this.r.setOnCancelListener(new gu0(this, sendRequest, (byte) 9));
        this.r.show();
    }

    public final void f0(int i, String str) {
        boolean isEmpty = TextUtils.isEmpty(str);
        job jobVar = this.e;
        boolean z = this.I;
        if (isEmpty) {
            jobVar.setVisibility(8);
            job jobVar2 = this.d;
            if (z) {
                asb.Z(jobVar2, getParentActivity(), R.drawable.greydivider, brb.b7);
                return;
            } else {
                asb.Z(jobVar2, getParentActivity(), R.drawable.greydivider_bottom, brb.b7);
                return;
            }
        }
        jobVar.setVisibility(0);
        this.e.setText(str);
        this.e.setTag(Integer.valueOf(i));
        this.e.setTextColorByKey(i);
        job jobVar3 = this.d;
        if (z) {
            asb.Z(jobVar3, getParentActivity(), R.drawable.greydivider_top, brb.b7);
        } else {
            jobVar3.setBackgroundDrawable(null);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new csb(this.a, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.k6));
        arrayList.add(new csb(this.a, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.l6));
        arrayList.add(new csb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Vc));
        arrayList.add(new csb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Wc));
        arrayList.add(new csb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Ld));
        arrayList.add(new csb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Rb));
        arrayList.add(new csb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Nd));
        arrayList.add(new csb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Tb));
        arrayList.add(new csb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Pd));
        arrayList.add(new csb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Ub));
        arrayList.add(new csb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Rd));
        arrayList.add(new csb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Wb));
        arrayList.add(new csb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.ee));
        arrayList.add(new csb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.jc));
        arrayList.add(new csb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.fe));
        arrayList.add(new csb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.ec));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, op7.L2);
        getNotificationCenter().b(this, op7.M2);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, op7.L2);
        getNotificationCenter().n(this, op7.M2);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        if (!ye7.f1().getBoolean("view_animations", true) && this.I) {
            this.a.requestFocus();
            hm.E3(this.a);
        }
        hm.V2(getParentActivity(), this.classGuid);
        hm.y2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            EditTextBoldCursor editTextBoldCursor = this.b;
            if (editTextBoldCursor != null) {
                asb.l(editTextBoldCursor, 30, brb.G6, null);
            }
            EditTextBoldCursor editTextBoldCursor2 = this.a;
            if (editTextBoldCursor2 != null) {
                asb.l(editTextBoldCursor2, 30, brb.G6, null);
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z || this.I) {
            return;
        }
        this.a.requestFocus();
        hm.E3(this.a);
    }
}

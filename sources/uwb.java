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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class uwb extends e implements zr7 {
    public String E;
    public heb F;
    public boolean G;
    public SpannableStringBuilder H;
    public final boolean I;
    public final vtb J;
    public final utb K;
    public final TLRPC.TL_theme L;
    public EditTextBoldCursor a;
    public EditTextBoldCursor b;
    public r7 c;
    public frb d;
    public frb e;
    public pwb f;
    public nsb h;
    public frb n;
    public pd r;
    public fj5 s;
    public EditTextBoldCursor w;
    public LinearLayout x;
    public int y;

    public uwb(vtb vtbVar, utb utbVar, boolean z) {
        super(null);
        this.J = vtbVar;
        this.K = utbVar;
        this.L = utbVar != null ? utbVar.r : vtbVar.G;
        this.currentAccount = utbVar != null ? utbVar.t : vtbVar.F;
        this.I = z;
    }

    public final boolean Z(String str, boolean z) {
        String str2;
        heb hebVar = this.F;
        if (hebVar != null) {
            ol.r(hebVar);
            this.F = null;
            this.E = null;
            if (this.y != 0) {
                ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.y, true);
            }
        }
        if (str != null) {
            if (str.startsWith("_") || str.endsWith("_")) {
                f0(wtb.p7, of6.M0(2131745220, null));
                return false;
            }
            for (int i = 0; i < str.length(); i++) {
                char charAt = str.charAt(i);
                if (i == 0 && charAt >= '0' && charAt <= '9') {
                    if (z) {
                        qj.r0(this, of6.M0(2131743829, null), of6.M0(2131745217, null), null);
                        return false;
                    }
                    f0(wtb.p7, of6.M0(2131745217, null));
                    return false;
                }
                if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                    if (z) {
                        qj.r0(this, of6.M0(2131743829, null), of6.M0(2131745220, null), null);
                        return false;
                    }
                    f0(wtb.p7, of6.M0(2131745220, null));
                    return false;
                }
            }
        }
        if (str == null || str.length() < 5) {
            if (z) {
                qj.r0(this, of6.M0(2131743829, null), of6.M0(2131745218, null), null);
                return false;
            }
            f0(wtb.p7, of6.M0(2131745218, null));
            return false;
        }
        if (str.length() > 64) {
            if (z) {
                qj.r0(this, of6.M0(2131743829, null), of6.M0(2131745219, null), null);
                return false;
            }
            f0(wtb.p7, of6.M0(2131745219, null));
            return false;
        }
        if (!z) {
            TLRPC.TL_theme tL_theme = this.L;
            if (tL_theme == null || (str2 = tL_theme.slug) == null) {
                str2 = "";
            }
            if (str.equals(str2)) {
                f0(wtb.w6, of6.a0("SetUrlAvailable", null, 2131745223, str));
                return true;
            }
            f0(wtb.F6, of6.M0(2131745222, null));
            this.E = str;
            heb hebVar2 = new heb(this, str, (byte) 15);
            this.F = hebVar2;
            ol.e3(hebVar2, 300L);
        }
        return true;
    }

    public final /* synthetic */ void a0(String str) {
        TL_account.createTheme createtheme = new TL_account.createTheme();
        createtheme.slug = str;
        createtheme.title = "";
        createtheme.document = new TLRPC.TL_inputDocumentEmpty();
        this.y = ConnectionsManager.getInstance(this.currentAccount).sendRequest(createtheme, new yxa(this, str, (byte) 14), 2);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(wtb.jd));
        hashSet.add(Integer.valueOf(wtb.Db));
        hashSet.add(Integer.valueOf(wtb.Cb));
        hashSet.add(Integer.valueOf(wtb.Bb));
        hashSet.add(Integer.valueOf(wtb.Ab));
        hashSet.add(Integer.valueOf(wtb.tb));
        hashSet.add(Integer.valueOf(wtb.sb));
        hashSet.add(Integer.valueOf(wtb.wb));
        hashSet.add(Integer.valueOf(wtb.vb));
        hashSet.add(Integer.valueOf(wtb.ub));
        hashSet.add(Integer.valueOf(wtb.rb));
        hashSet.add(Integer.valueOf(wtb.ta));
        hashSet.add(Integer.valueOf(wtb.Uc));
        hashSet.add(Integer.valueOf(wtb.ra));
        hashSet.add(Integer.valueOf(wtb.d7));
        hashSet.add(Integer.valueOf(wtb.w6));
        hashSet.add(Integer.valueOf(wtb.F6));
        hashSet.add(Integer.valueOf(wtb.p7));
        hashSet.add(Integer.valueOf(wtb.B6));
        hashSet.add(Integer.valueOf(wtb.L6));
        hashSet.add(Integer.valueOf(wtb.t8));
        hashSet.add(Integer.valueOf(wtb.A8));
        hashSet.add(Integer.valueOf(wtb.v8));
        hashSet.add(Integer.valueOf(wtb.s8));
    }

    public final void b0(TLRPC.TL_theme tL_theme) {
        try {
            this.r.dismiss();
            this.r = null;
        } catch (Exception e) {
            ue4.g(e, true);
        }
        wtb.G1(this.J, this.K, tL_theme, this.currentAccount, false);
        finishFragment();
    }

    public final void c0(TLRPC.TL_error tL_error, TL_account.updateTheme updatetheme) {
        try {
            this.r.dismiss();
            this.r = null;
        } catch (Exception e) {
            ue4.g(e, true);
        }
        qj.c0(this.currentAccount, tL_error, this, updatetheme, new Object[0]);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        final byte b = 1;
        this.actionBar.setAllowOverlayTitle(true);
        a aVar = this.actionBar;
        boolean z = this.I;
        if (z) {
            aVar.setTitle(of6.M0(2131747995, null));
        } else {
            aVar.setTitle(of6.M0(2131751175, null));
        }
        this.actionBar.setActionBarMenuOnItemClick(new at8(this, (byte) 19));
        this.c = this.actionBar.w().e(1, of6.M0(2131751311, null).toUpperCase());
        LinearLayout linearLayout = new LinearLayout(context);
        this.fragmentView = linearLayout;
        uub.h(wtb.a7, null, linearLayout);
        LinearLayout linearLayout2 = (LinearLayout) this.fragmentView;
        linearLayout2.setOrientation(1);
        this.fragmentView.setOnTouchListener(new d12((byte) 29));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.x = linearLayout3;
        linearLayout3.setOrientation(1);
        LinearLayout linearLayout4 = this.x;
        int i = wtb.d6;
        uub.h(i, null, linearLayout4);
        linearLayout2.addView(this.x, sye.o(-1, -2));
        fj5 fj5Var = new fj5(context, 23);
        this.s = fj5Var;
        fj5Var.setText(of6.M0(2131748943, null));
        this.x.addView(this.s);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.b = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 18.0f);
        EditTextBoldCursor editTextBoldCursor2 = this.b;
        int i2 = wtb.H6;
        uub.D(editTextBoldCursor2, i2, null);
        EditTextBoldCursor editTextBoldCursor3 = this.b;
        int i3 = wtb.G6;
        uub.X(editTextBoldCursor3, i3, null);
        this.b.setMaxLines(1);
        this.b.setLines(1);
        this.b.setGravity((of6.a0 ? 5 : 3) | 16);
        this.b.setBackgroundDrawable(null);
        final byte b2 = 0;
        this.b.setPadding(0, 0, 0, 0);
        this.b.setSingleLine(true);
        this.b.setFilters(new InputFilter[]{new InputFilter.LengthFilter(128)});
        this.b.setInputType(163872);
        this.b.setImeOptions(6);
        this.b.setHint(of6.M0(2131743815, null));
        uub.v(this.b, i3, null);
        this.b.setCursorSize(ol.M(20.0f));
        this.b.setCursorWidth(1.5f);
        this.x.addView(this.b, sye.k(23.0f, 0.0f, 23.0f, 0.0f, -1, 50));
        this.b.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: rwb
            public final /* synthetic */ uwb b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i4, KeyEvent keyEvent) {
                r7 r7Var;
                byte b3 = b2;
                uwb uwbVar = this.b;
                switch (b3) {
                    case 0:
                        if (i4 == 6) {
                            ol.u1(uwbVar.b);
                            break;
                        }
                        break;
                    default:
                        if (i4 == 6 && (r7Var = uwbVar.c) != null) {
                            r7Var.performClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        this.x.addView(new m9c(context, (byte) 1), new LinearLayout.LayoutParams(-1, 1));
        LinearLayout linearLayout5 = new LinearLayout(context);
        linearLayout5.setOrientation(0);
        this.x.addView(linearLayout5, sye.k(23.0f, 0.0f, 23.0f, 0.0f, -1, 50));
        EditTextBoldCursor editTextBoldCursor4 = new EditTextBoldCursor(context);
        this.w = editTextBoldCursor4;
        editTextBoldCursor4.setText(getMessagesController().N2 + "/addtheme/");
        this.w.setTextSize(1, 18.0f);
        uub.D(this.w, i2, null);
        uub.X(this.w, i3, null);
        this.w.setMaxLines(1);
        this.w.setLines(1);
        this.w.setEnabled(false);
        this.w.setBackgroundDrawable(null);
        this.w.setPadding(0, 0, 0, 0);
        this.w.setSingleLine(true);
        this.w.setInputType(163840);
        this.w.setImeOptions(6);
        linearLayout5.addView(this.w, sye.o(-2, 50));
        EditTextBoldCursor editTextBoldCursor5 = new EditTextBoldCursor(context);
        this.a = editTextBoldCursor5;
        editTextBoldCursor5.setTextSize(1, 18.0f);
        uub.D(this.a, i2, null);
        uub.X(this.a, i3, null);
        this.a.setMaxLines(1);
        this.a.setLines(1);
        this.a.setBackgroundDrawable(null);
        this.a.setPadding(0, 0, 0, 0);
        this.a.setSingleLine(true);
        this.a.setInputType(163872);
        this.a.setImeOptions(6);
        this.a.setHint(of6.M0(2131745216, null));
        uub.v(this.a, i3, null);
        this.a.setCursorSize(ol.M(20.0f));
        this.a.setCursorWidth(1.5f);
        linearLayout5.addView(this.a, sye.o(-1, 50));
        this.a.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: rwb
            public final /* synthetic */ uwb b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i4, KeyEvent keyEvent) {
                r7 r7Var;
                byte b3 = b;
                uwb uwbVar = this.b;
                switch (b3) {
                    case 0:
                        if (i4 == 6) {
                            ol.u1(uwbVar.b);
                            break;
                        }
                        break;
                    default:
                        if (i4 == 6 && (r7Var = uwbVar.c) != null) {
                            r7Var.performClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        this.a.addTextChangedListener(new ol6(this, (byte) 18));
        if (z) {
            this.a.setOnFocusChangeListener(new rt0(this, (byte) 19));
        }
        frb frbVar = new frb(context);
        this.e = frbVar;
        int i4 = wtb.b7;
        uub.Z(frbVar, context, R.drawable.greydivider_bottom, i4);
        this.e.setVisibility(8);
        this.e.setBottomPadding(0);
        linearLayout2.addView(this.e, sye.o(-1, -2));
        frb frbVar2 = new frb(context);
        this.d = frbVar2;
        frbVar2.getTextView().setMovementMethod(new kl((byte) 3));
        uub.C(this.d.getTextView(), wtb.K6, null);
        frb frbVar3 = this.d;
        if (z) {
            frbVar3.setText(ol.T2(of6.M0(2131743824, null)));
        } else {
            SpannableStringBuilder T2 = ol.T2(of6.M0(2131743783, null));
            this.H = T2;
            frbVar3.setText(T2);
        }
        linearLayout2.addView(this.d, sye.o(-1, -2));
        frb frbVar4 = this.d;
        if (z) {
            uub.Z(frbVar4, context, R.drawable.greydivider, i4);
            pwb pwbVar = new pwb(context, this.parentLayout, 1);
            this.f = pwbVar;
            linearLayout2.addView(pwbVar, sye.o(-1, -2));
            nsb nsbVar = new nsb(context);
            this.h = nsbVar;
            eg0 L0 = wtb.L0(true);
            qub M = uub.M(i);
            qub M2 = uub.M(wtb.i6);
            nsbVar.setBackground(L0);
            uub.j(nsbVar, L0, M, M2, null);
            this.h.b(of6.M0(2131743440, null), false);
            linearLayout2.addView(this.h, sye.o(-1, -2));
            this.h.setOnClickListener(new znb(this, context, (byte) 3));
            frb frbVar5 = new frb(context);
            this.n = frbVar5;
            frbVar5.setText(ol.T2(of6.M0(2131743439, null)));
            uub.Z(this.n, context, R.drawable.greydivider_bottom, i4);
            linearLayout2.addView(this.n, sye.o(-1, -2));
        } else {
            uub.Z(frbVar4, context, R.drawable.greydivider_bottom, i4);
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

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        pd pdVar;
        pd pdVar2;
        int i3 = ds7.L2;
        utb utbVar = this.K;
        vtb vtbVar = this.J;
        if (i == i3) {
            vtb vtbVar2 = (vtb) objArr[0];
            utb utbVar2 = (utb) objArr[1];
            if (vtbVar2 == vtbVar && utbVar2 == utbVar && (pdVar2 = this.r) != null) {
                try {
                    pdVar2.dismiss();
                    this.r = null;
                } catch (Exception e) {
                    ue4.g(e, true);
                }
                wtb.t(vtbVar, true, false);
                finishFragment();
                return;
            }
            return;
        }
        if (i == ds7.M2) {
            vtb vtbVar3 = (vtb) objArr[0];
            utb utbVar3 = (utb) objArr[1];
            if (vtbVar3 == vtbVar && utbVar3 == utbVar && (pdVar = this.r) != null) {
                try {
                    pdVar.dismiss();
                    this.r = null;
                } catch (Exception e2) {
                    ue4.g(e2, true);
                }
            }
        }
    }

    public final void e0() {
        if (!Z(this.a.getText().toString(), true) || getParentActivity() == null) {
            return;
        }
        if (this.b.length() == 0) {
            qj.r0(this, of6.M0(2131743829, null), of6.M0(2131743816, null), null);
            return;
        }
        boolean z = this.I;
        TLRPC.TL_theme tL_theme = this.L;
        if (z) {
            String str = tL_theme.title;
            pd pdVar = new pd(3, null, getParentActivity());
            this.r = pdVar;
            pdVar.setOnCancelListener(new twb());
            this.r.show();
            String obj = this.b.getText().toString();
            tL_theme.title = obj;
            vtb vtbVar = this.J;
            vtbVar.a = obj;
            vtbVar.G.slug = this.a.getText().toString();
            wtb.v1(vtbVar, true, true, true);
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
        this.r = new pd(3, null, getParentActivity());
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
        int sendRequest = ConnectionsManager.getInstance(this.currentAccount).sendRequest(updatetheme, new yxa(this, updatetheme, (byte) 15), 2);
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(sendRequest, this.classGuid);
        this.r.setOnCancelListener(new eu0(this, sendRequest, (byte) 9));
        this.r.show();
    }

    public final void f0(int i, String str) {
        boolean isEmpty = TextUtils.isEmpty(str);
        frb frbVar = this.e;
        boolean z = this.I;
        if (isEmpty) {
            frbVar.setVisibility(8);
            frb frbVar2 = this.d;
            if (z) {
                uub.Z(frbVar2, getParentActivity(), R.drawable.greydivider, wtb.b7);
                return;
            } else {
                uub.Z(frbVar2, getParentActivity(), R.drawable.greydivider_bottom, wtb.b7);
                return;
            }
        }
        frbVar.setVisibility(0);
        this.e.setText(str);
        this.e.setTag(Integer.valueOf(i));
        this.e.setTextColorByKey(i);
        frb frbVar3 = this.d;
        if (z) {
            uub.Z(frbVar3, getParentActivity(), R.drawable.greydivider_top, wtb.b7);
        } else {
            frbVar3.setBackgroundDrawable(null);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new wub(this.a, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.k6));
        arrayList.add(new wub(this.a, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.l6));
        arrayList.add(new wub(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Vc));
        arrayList.add(new wub(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Wc));
        arrayList.add(new wub(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Ld));
        arrayList.add(new wub(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Rb));
        arrayList.add(new wub(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Nd));
        arrayList.add(new wub(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Tb));
        arrayList.add(new wub(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Pd));
        arrayList.add(new wub(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Ub));
        arrayList.add(new wub(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Rd));
        arrayList.add(new wub(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Wb));
        arrayList.add(new wub(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.ee));
        arrayList.add(new wub(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.jc));
        arrayList.add(new wub(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.fe));
        arrayList.add(new wub(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.ec));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, ds7.L2);
        getNotificationCenter().b(this, ds7.M2);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ds7.L2);
        getNotificationCenter().n(this, ds7.M2);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        if (!yg7.e1().getBoolean("view_animations", true) && this.I) {
            this.a.requestFocus();
            ol.F3(this.a);
        }
        ol.W2(getParentActivity(), this.classGuid);
        ol.z2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            EditTextBoldCursor editTextBoldCursor = this.b;
            if (editTextBoldCursor != null) {
                uub.l(editTextBoldCursor, 30, wtb.G6, null);
            }
            EditTextBoldCursor editTextBoldCursor2 = this.a;
            if (editTextBoldCursor2 != null) {
                uub.l(editTextBoldCursor2, 30, wtb.G6, null);
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z || this.I) {
            return;
        }
        this.a.requestFocus();
        ol.F3(this.a);
    }
}

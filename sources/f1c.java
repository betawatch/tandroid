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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class f1c extends e implements nv7 {
    public String E;
    public gsb F;
    public boolean G;
    public SpannableStringBuilder H;
    public final boolean I;
    public final byb J;
    public final ayb K;
    public final TLRPC.TL_theme L;
    public EditTextBoldCursor a;
    public EditTextBoldCursor b;
    public t7 c;
    public mvb d;
    public mvb e;
    public b1c f;
    public uwb h;
    public mvb n;
    public de r;
    public vl5 s;
    public EditTextBoldCursor w;
    public LinearLayout x;
    public int y;

    public f1c(byb bybVar, ayb aybVar, boolean z) {
        super(null);
        this.J = bybVar;
        this.K = aybVar;
        this.L = aybVar != null ? aybVar.r : bybVar.G;
        this.currentAccount = aybVar != null ? aybVar.t : bybVar.F;
        this.I = z;
    }

    public final boolean a0(String str, boolean z) {
        String str2;
        gsb gsbVar = this.F;
        if (gsbVar != null) {
            bm.r(gsbVar);
            this.F = null;
            this.E = null;
            if (this.y != 0) {
                ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.y, true);
            }
        }
        if (str != null) {
            if (str.startsWith("_") || str.endsWith("_")) {
                g0(cyb.j7, hi6.M0(2131745139, null));
                return false;
            }
            for (int i = 0; i < str.length(); i++) {
                char charAt = str.charAt(i);
                if (i == 0 && charAt >= '0' && charAt <= '9') {
                    if (z) {
                        dk.r0(this, hi6.M0(2131743746, null), hi6.M0(2131745136, null), null);
                        return false;
                    }
                    g0(cyb.j7, hi6.M0(2131745136, null));
                    return false;
                }
                if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                    if (z) {
                        dk.r0(this, hi6.M0(2131743746, null), hi6.M0(2131745139, null), null);
                        return false;
                    }
                    g0(cyb.j7, hi6.M0(2131745139, null));
                    return false;
                }
            }
        }
        if (str == null || str.length() < 5) {
            if (z) {
                dk.r0(this, hi6.M0(2131743746, null), hi6.M0(2131745137, null), null);
                return false;
            }
            g0(cyb.j7, hi6.M0(2131745137, null));
            return false;
        }
        if (str.length() > 64) {
            if (z) {
                dk.r0(this, hi6.M0(2131743746, null), hi6.M0(2131745138, null), null);
                return false;
            }
            g0(cyb.j7, hi6.M0(2131745138, null));
            return false;
        }
        if (!z) {
            TLRPC.TL_theme tL_theme = this.L;
            if (tL_theme == null || (str2 = tL_theme.slug) == null) {
                str2 = "";
            }
            if (str.equals(str2)) {
                g0(cyb.q6, hi6.a0("SetUrlAvailable", null, 2131745142, str));
                return true;
            }
            g0(cyb.z6, hi6.M0(2131745141, null));
            this.E = str;
            gsb gsbVar2 = new gsb(this, str, (byte) 6);
            this.F = gsbVar2;
            bm.g3(gsbVar2, 300L);
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(cyb.dd));
        hashSet.add(Integer.valueOf(cyb.xb));
        hashSet.add(Integer.valueOf(cyb.wb));
        hashSet.add(Integer.valueOf(cyb.vb));
        hashSet.add(Integer.valueOf(cyb.ub));
        hashSet.add(Integer.valueOf(cyb.nb));
        hashSet.add(Integer.valueOf(cyb.mb));
        hashSet.add(Integer.valueOf(cyb.qb));
        hashSet.add(Integer.valueOf(cyb.pb));
        hashSet.add(Integer.valueOf(cyb.ob));
        hashSet.add(Integer.valueOf(cyb.lb));
        hashSet.add(Integer.valueOf(cyb.na));
        hashSet.add(Integer.valueOf(cyb.Oc));
        hashSet.add(Integer.valueOf(cyb.la));
        hashSet.add(Integer.valueOf(cyb.X6));
        hashSet.add(Integer.valueOf(cyb.q6));
        hashSet.add(Integer.valueOf(cyb.z6));
        hashSet.add(Integer.valueOf(cyb.j7));
        hashSet.add(Integer.valueOf(cyb.v6));
        hashSet.add(Integer.valueOf(cyb.F6));
        hashSet.add(Integer.valueOf(cyb.n8));
        hashSet.add(Integer.valueOf(cyb.u8));
        hashSet.add(Integer.valueOf(cyb.p8));
        hashSet.add(Integer.valueOf(cyb.m8));
    }

    public final /* synthetic */ void b0(String str) {
        TL_account.createTheme createtheme = new TL_account.createTheme();
        createtheme.slug = str;
        createtheme.title = "";
        createtheme.document = new TLRPC.TL_inputDocumentEmpty();
        this.y = ConnectionsManager.getInstance(this.currentAccount).sendRequest(createtheme, new t2b(this, str, (byte) 13), 2);
    }

    public final void c0(TLRPC.TL_theme tL_theme) {
        try {
            this.r.dismiss();
            this.r = null;
        } catch (Exception e) {
            bg4.g(e, true);
        }
        cyb.H1(this.J, this.K, tL_theme, this.currentAccount, false);
        finishFragment();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        final byte b = 1;
        this.actionBar.setAllowOverlayTitle(true);
        a aVar = this.actionBar;
        boolean z = this.I;
        if (z) {
            aVar.setTitle(hi6.M0(2131747963, null));
        } else {
            aVar.setTitle(hi6.M0(2131751177, null));
        }
        this.actionBar.setActionBarMenuOnItemClick(new ow8(this, (byte) 19));
        this.c = this.actionBar.x().d(1, hi6.M0(2131751313, null).toUpperCase());
        LinearLayout linearLayout = new LinearLayout(context);
        this.fragmentView = linearLayout;
        ezb.h(cyb.U6, null, linearLayout);
        LinearLayout linearLayout2 = (LinearLayout) this.fragmentView;
        linearLayout2.setOrientation(1);
        this.fragmentView.setOnTouchListener(new y52((byte) 25));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.x = linearLayout3;
        linearLayout3.setOrientation(1);
        LinearLayout linearLayout4 = this.x;
        int i = cyb.X5;
        ezb.h(i, null, linearLayout4);
        linearLayout2.addView(this.x, h3f.o(-1, -2));
        vl5 vl5Var = new vl5(context, 23);
        this.s = vl5Var;
        vl5Var.setText(hi6.M0(2131748918, null));
        this.x.addView(this.s);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.b = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 18.0f);
        EditTextBoldCursor editTextBoldCursor2 = this.b;
        int i2 = cyb.B6;
        ezb.D(editTextBoldCursor2, i2, null);
        EditTextBoldCursor editTextBoldCursor3 = this.b;
        int i3 = cyb.A6;
        ezb.X(editTextBoldCursor3, i3, null);
        this.b.setMaxLines(1);
        this.b.setLines(1);
        this.b.setGravity((hi6.a0 ? 5 : 3) | 16);
        this.b.setBackgroundDrawable(null);
        final byte b2 = 0;
        this.b.setPadding(0, 0, 0, 0);
        this.b.setSingleLine(true);
        this.b.setFilters(new InputFilter[]{new InputFilter.LengthFilter(128)});
        this.b.setInputType(163872);
        this.b.setImeOptions(6);
        this.b.setHint(hi6.M0(2131743732, null));
        ezb.v(this.b, i3, null);
        this.b.setCursorSize(bm.M(20.0f));
        this.b.setCursorWidth(1.5f);
        this.x.addView(this.b, h3f.k(23.0f, 0.0f, 23.0f, 0.0f, -1, 50));
        this.b.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: d1c
            public final /* synthetic */ f1c b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i4, KeyEvent keyEvent) {
                t7 t7Var;
                byte b3 = b2;
                f1c f1cVar = this.b;
                switch (b3) {
                    case 0:
                        if (i4 == 6) {
                            bm.w1(f1cVar.b);
                            break;
                        }
                        break;
                    default:
                        if (i4 == 6 && (t7Var = f1cVar.c) != null) {
                            t7Var.performClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        this.x.addView(new vdc(context, (byte) 1), new LinearLayout.LayoutParams(-1, 1));
        LinearLayout linearLayout5 = new LinearLayout(context);
        linearLayout5.setOrientation(0);
        this.x.addView(linearLayout5, h3f.k(23.0f, 0.0f, 23.0f, 0.0f, -1, 50));
        EditTextBoldCursor editTextBoldCursor4 = new EditTextBoldCursor(context);
        this.w = editTextBoldCursor4;
        editTextBoldCursor4.setText(getMessagesController().P2 + "/addtheme/");
        this.w.setTextSize(1, 18.0f);
        ezb.D(this.w, i2, null);
        ezb.X(this.w, i3, null);
        this.w.setMaxLines(1);
        this.w.setLines(1);
        this.w.setEnabled(false);
        this.w.setBackgroundDrawable(null);
        this.w.setPadding(0, 0, 0, 0);
        this.w.setSingleLine(true);
        this.w.setInputType(163840);
        this.w.setImeOptions(6);
        linearLayout5.addView(this.w, h3f.o(-2, 50));
        EditTextBoldCursor editTextBoldCursor5 = new EditTextBoldCursor(context);
        this.a = editTextBoldCursor5;
        editTextBoldCursor5.setTextSize(1, 18.0f);
        ezb.D(this.a, i2, null);
        ezb.X(this.a, i3, null);
        this.a.setMaxLines(1);
        this.a.setLines(1);
        this.a.setBackgroundDrawable(null);
        this.a.setPadding(0, 0, 0, 0);
        this.a.setSingleLine(true);
        this.a.setInputType(163872);
        this.a.setImeOptions(6);
        this.a.setHint(hi6.M0(2131745135, null));
        ezb.v(this.a, i3, null);
        this.a.setCursorSize(bm.M(20.0f));
        this.a.setCursorWidth(1.5f);
        linearLayout5.addView(this.a, h3f.o(-1, 50));
        this.a.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: d1c
            public final /* synthetic */ f1c b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i4, KeyEvent keyEvent) {
                t7 t7Var;
                byte b3 = b;
                f1c f1cVar = this.b;
                switch (b3) {
                    case 0:
                        if (i4 == 6) {
                            bm.w1(f1cVar.b);
                            break;
                        }
                        break;
                    default:
                        if (i4 == 6 && (t7Var = f1cVar.c) != null) {
                            t7Var.performClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        this.a.addTextChangedListener(new pm6(this, (byte) 20));
        if (z) {
            this.a.setOnFocusChangeListener(new cu0(this, (byte) 19));
        }
        mvb mvbVar = new mvb(context);
        this.e = mvbVar;
        int i4 = cyb.V6;
        ezb.Z(mvbVar, context, R.drawable.greydivider_bottom, i4);
        this.e.setVisibility(8);
        this.e.setBottomPadding(0);
        linearLayout2.addView(this.e, h3f.o(-1, -2));
        mvb mvbVar2 = new mvb(context);
        this.d = mvbVar2;
        mvbVar2.getTextView().setMovementMethod(new xl((byte) 3));
        ezb.C(this.d.getTextView(), cyb.E6, null);
        mvb mvbVar3 = this.d;
        if (z) {
            mvbVar3.setText(bm.V2(hi6.M0(2131743741, null)));
        } else {
            SpannableStringBuilder V2 = bm.V2(hi6.M0(2131743700, null));
            this.H = V2;
            mvbVar3.setText(V2);
        }
        linearLayout2.addView(this.d, h3f.o(-1, -2));
        mvb mvbVar4 = this.d;
        if (z) {
            ezb.Z(mvbVar4, context, R.drawable.greydivider, i4);
            b1c b1cVar = new b1c(context, this.parentLayout, 1);
            this.f = b1cVar;
            linearLayout2.addView(b1cVar, h3f.o(-1, -2));
            uwb uwbVar = new uwb(context);
            this.h = uwbVar;
            wv9 K0 = cyb.K0(true);
            azb M = ezb.M(i);
            azb M2 = ezb.M(cyb.c6);
            uwbVar.setBackground(K0);
            ezb.j(uwbVar, K0, M, M2, null);
            this.h.b(hi6.M0(2131743357, null), false);
            linearLayout2.addView(this.h, h3f.o(-1, -2));
            this.h.setOnClickListener(new fsb(this, context, (byte) 4));
            mvb mvbVar5 = new mvb(context);
            this.n = mvbVar5;
            mvbVar5.setText(bm.V2(hi6.M0(2131743356, null)));
            ezb.Z(this.n, context, R.drawable.greydivider_bottom, i4);
            linearLayout2.addView(this.n, h3f.o(-1, -2));
        } else {
            ezb.Z(mvbVar4, context, R.drawable.greydivider_bottom, i4);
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

    public final void d0(TLRPC.TL_error tL_error, TL_account.updateTheme updatetheme) {
        try {
            this.r.dismiss();
            this.r = null;
        } catch (Exception e) {
            bg4.g(e, true);
        }
        dk.c0(this.currentAccount, tL_error, this, updatetheme, new Object[0]);
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        de deVar;
        de deVar2;
        int i3 = rv7.N2;
        ayb aybVar = this.K;
        byb bybVar = this.J;
        if (i == i3) {
            byb bybVar2 = (byb) objArr[0];
            ayb aybVar2 = (ayb) objArr[1];
            if (bybVar2 == bybVar && aybVar2 == aybVar && (deVar2 = this.r) != null) {
                try {
                    deVar2.dismiss();
                    this.r = null;
                } catch (Exception e) {
                    bg4.g(e, true);
                }
                cyb.q(bybVar, true, false);
                finishFragment();
                return;
            }
            return;
        }
        if (i == rv7.O2) {
            byb bybVar3 = (byb) objArr[0];
            ayb aybVar3 = (ayb) objArr[1];
            if (bybVar3 == bybVar && aybVar3 == aybVar && (deVar = this.r) != null) {
                try {
                    deVar.dismiss();
                    this.r = null;
                } catch (Exception e2) {
                    bg4.g(e2, true);
                }
            }
        }
    }

    public final /* synthetic */ void e0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    public final void f0() {
        if (!a0(this.a.getText().toString(), true) || getParentActivity() == null) {
            return;
        }
        if (this.b.length() == 0) {
            dk.r0(this, hi6.M0(2131743746, null), hi6.M0(2131743733, null), null);
            return;
        }
        boolean z = this.I;
        TLRPC.TL_theme tL_theme = this.L;
        if (z) {
            String str = tL_theme.title;
            de deVar = new de(3, null, getParentActivity());
            this.r = deVar;
            deVar.setOnCancelListener(new e1c());
            this.r.show();
            String obj = this.b.getText().toString();
            tL_theme.title = obj;
            byb bybVar = this.J;
            bybVar.a = obj;
            bybVar.G.slug = this.a.getText().toString();
            cyb.v1(bybVar, true, true, true);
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
        this.r = new de(3, null, getParentActivity());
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
        int sendRequest = ConnectionsManager.getInstance(this.currentAccount).sendRequest(updatetheme, new t2b(this, updatetheme, (byte) 14), 2);
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(sendRequest, this.classGuid);
        this.r.setOnCancelListener(new pu0(this, sendRequest, (byte) 9));
        this.r.show();
    }

    public final void g0(int i, String str) {
        boolean isEmpty = TextUtils.isEmpty(str);
        mvb mvbVar = this.e;
        boolean z = this.I;
        if (isEmpty) {
            mvbVar.setVisibility(8);
            mvb mvbVar2 = this.d;
            if (z) {
                ezb.Z(mvbVar2, getParentActivity(), R.drawable.greydivider, cyb.V6);
                return;
            } else {
                ezb.Z(mvbVar2, getParentActivity(), R.drawable.greydivider_bottom, cyb.V6);
                return;
            }
        }
        mvbVar.setVisibility(0);
        this.e.setText(str);
        this.e.setTag(Integer.valueOf(i));
        this.e.setTextColorByKey(i);
        mvb mvbVar3 = this.d;
        if (z) {
            ezb.Z(mvbVar3, getParentActivity(), R.drawable.greydivider_top, cyb.V6);
        } else {
            mvbVar3.setBackgroundDrawable(null);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new gzb(this.a, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.e6));
        arrayList.add(new gzb(this.a, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.f6));
        arrayList.add(new gzb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Pc));
        arrayList.add(new gzb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Qc));
        arrayList.add(new gzb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Fd));
        arrayList.add(new gzb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Lb));
        arrayList.add(new gzb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Hd));
        arrayList.add(new gzb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Nb));
        arrayList.add(new gzb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Jd));
        arrayList.add(new gzb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Ob));
        arrayList.add(new gzb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Ld));
        arrayList.add(new gzb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Qb));
        arrayList.add(new gzb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Yd));
        arrayList.add(new gzb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.dc));
        arrayList.add(new gzb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Zd));
        arrayList.add(new gzb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Yb));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, rv7.N2);
        getNotificationCenter().b(this, rv7.O2);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, rv7.N2);
        getNotificationCenter().n(this, rv7.O2);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        if (!lj7.e1().getBoolean("view_animations", true) && this.I) {
            this.a.requestFocus();
            bm.H3(this.a);
        }
        bm.Y2(getParentActivity(), this.classGuid);
        bm.B2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            EditTextBoldCursor editTextBoldCursor = this.b;
            if (editTextBoldCursor != null) {
                ezb.l(editTextBoldCursor, 30, cyb.A6, null);
            }
            EditTextBoldCursor editTextBoldCursor2 = this.a;
            if (editTextBoldCursor2 != null) {
                ezb.l(editTextBoldCursor2, 30, cyb.A6, null);
            }
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z || this.I) {
            return;
        }
        this.a.requestFocus();
        bm.H3(this.a);
    }
}

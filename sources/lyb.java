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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class lyb extends e implements nt7 {
    public String E;
    public xdb F;
    public boolean G;
    public SpannableStringBuilder H;
    public final boolean I;
    public final kvb J;
    public final jvb K;
    public final TLRPC.TL_theme L;
    public EditTextBoldCursor a;
    public EditTextBoldCursor b;
    public s7 c;
    public tsb d;
    public tsb e;
    public fyb f;
    public bub h;
    public tsb n;
    public qd r;
    public pj5 s;
    public EditTextBoldCursor w;
    public LinearLayout x;
    public int y;

    public lyb(kvb kvbVar, jvb jvbVar, boolean z) {
        super(null);
        this.J = kvbVar;
        this.K = jvbVar;
        this.L = jvbVar != null ? jvbVar.r : kvbVar.G;
        this.currentAccount = jvbVar != null ? jvbVar.t : kvbVar.F;
        this.I = z;
    }

    public final boolean Z(String str, boolean z) {
        String str2;
        xdb xdbVar = this.F;
        if (xdbVar != null) {
            pl.r(xdbVar);
            this.F = null;
            this.E = null;
            if (this.y != 0) {
                ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.y, true);
            }
        }
        if (str != null) {
            if (str.startsWith("_") || str.endsWith("_")) {
                f0(lvb.p7, ag6.M0(2131745177, null));
                return false;
            }
            for (int i = 0; i < str.length(); i++) {
                char charAt = str.charAt(i);
                if (i == 0 && charAt >= '0' && charAt <= '9') {
                    if (z) {
                        rj.r0(this, ag6.M0(2131743784, null), ag6.M0(2131745174, null), null);
                        return false;
                    }
                    f0(lvb.p7, ag6.M0(2131745174, null));
                    return false;
                }
                if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                    if (z) {
                        rj.r0(this, ag6.M0(2131743784, null), ag6.M0(2131745177, null), null);
                        return false;
                    }
                    f0(lvb.p7, ag6.M0(2131745177, null));
                    return false;
                }
            }
        }
        if (str == null || str.length() < 5) {
            if (z) {
                rj.r0(this, ag6.M0(2131743784, null), ag6.M0(2131745175, null), null);
                return false;
            }
            f0(lvb.p7, ag6.M0(2131745175, null));
            return false;
        }
        if (str.length() > 64) {
            if (z) {
                rj.r0(this, ag6.M0(2131743784, null), ag6.M0(2131745176, null), null);
                return false;
            }
            f0(lvb.p7, ag6.M0(2131745176, null));
            return false;
        }
        if (!z) {
            TLRPC.TL_theme tL_theme = this.L;
            if (tL_theme == null || (str2 = tL_theme.slug) == null) {
                str2 = "";
            }
            if (str.equals(str2)) {
                f0(lvb.w6, ag6.a0("SetUrlAvailable", null, 2131745180, str));
                return true;
            }
            f0(lvb.F6, ag6.M0(2131745179, null));
            this.E = str;
            xdb xdbVar2 = new xdb(this, str, (byte) 26);
            this.F = xdbVar2;
            pl.f3(xdbVar2, 300L);
        }
        return true;
    }

    public final /* synthetic */ void a0(String str) {
        TL_account.createTheme createtheme = new TL_account.createTheme();
        createtheme.slug = str;
        createtheme.title = "";
        createtheme.document = new TLRPC.TL_inputDocumentEmpty();
        this.y = ConnectionsManager.getInstance(this.currentAccount).sendRequest(createtheme, new oza(this, str, (byte) 14), 2);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(lvb.jd));
        hashSet.add(Integer.valueOf(lvb.Db));
        hashSet.add(Integer.valueOf(lvb.Cb));
        hashSet.add(Integer.valueOf(lvb.Bb));
        hashSet.add(Integer.valueOf(lvb.Ab));
        hashSet.add(Integer.valueOf(lvb.tb));
        hashSet.add(Integer.valueOf(lvb.sb));
        hashSet.add(Integer.valueOf(lvb.wb));
        hashSet.add(Integer.valueOf(lvb.vb));
        hashSet.add(Integer.valueOf(lvb.ub));
        hashSet.add(Integer.valueOf(lvb.rb));
        hashSet.add(Integer.valueOf(lvb.ta));
        hashSet.add(Integer.valueOf(lvb.Uc));
        hashSet.add(Integer.valueOf(lvb.ra));
        hashSet.add(Integer.valueOf(lvb.d7));
        hashSet.add(Integer.valueOf(lvb.w6));
        hashSet.add(Integer.valueOf(lvb.F6));
        hashSet.add(Integer.valueOf(lvb.p7));
        hashSet.add(Integer.valueOf(lvb.B6));
        hashSet.add(Integer.valueOf(lvb.L6));
        hashSet.add(Integer.valueOf(lvb.t8));
        hashSet.add(Integer.valueOf(lvb.A8));
        hashSet.add(Integer.valueOf(lvb.v8));
        hashSet.add(Integer.valueOf(lvb.s8));
    }

    public final void b0(TLRPC.TL_theme tL_theme) {
        try {
            this.r.dismiss();
            this.r = null;
        } catch (Exception e) {
            ef4.g(e, true);
        }
        lvb.G1(this.J, this.K, tL_theme, this.currentAccount, false);
        finishFragment();
    }

    public final void c0(TLRPC.TL_error tL_error, TL_account.updateTheme updatetheme) {
        try {
            this.r.dismiss();
            this.r = null;
        } catch (Exception e) {
            ef4.g(e, true);
        }
        rj.c0(this.currentAccount, tL_error, this, updatetheme, new Object[0]);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        final byte b = 1;
        this.actionBar.setAllowOverlayTitle(true);
        a aVar = this.actionBar;
        boolean z = this.I;
        if (z) {
            aVar.setTitle(ag6.M0(2131747995, null));
        } else {
            aVar.setTitle(ag6.M0(2131751175, null));
        }
        this.actionBar.setActionBarMenuOnItemClick(new ku8(this, (byte) 19));
        this.c = this.actionBar.w().e(1, ag6.M0(2131751311, null).toUpperCase());
        LinearLayout linearLayout = new LinearLayout(context);
        this.fragmentView = linearLayout;
        jwb.h(lvb.a7, null, linearLayout);
        LinearLayout linearLayout2 = (LinearLayout) this.fragmentView;
        linearLayout2.setOrientation(1);
        this.fragmentView.setOnTouchListener(new d12((byte) 29));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.x = linearLayout3;
        linearLayout3.setOrientation(1);
        LinearLayout linearLayout4 = this.x;
        int i = lvb.d6;
        jwb.h(i, null, linearLayout4);
        linearLayout2.addView(this.x, j0f.o(-1, -2));
        pj5 pj5Var = new pj5(context, 23);
        this.s = pj5Var;
        pj5Var.setText(ag6.M0(2131748943, null));
        this.x.addView(this.s);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.b = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 18.0f);
        EditTextBoldCursor editTextBoldCursor2 = this.b;
        int i2 = lvb.H6;
        jwb.D(editTextBoldCursor2, i2, null);
        EditTextBoldCursor editTextBoldCursor3 = this.b;
        int i3 = lvb.G6;
        jwb.X(editTextBoldCursor3, i3, null);
        this.b.setMaxLines(1);
        this.b.setLines(1);
        this.b.setGravity((ag6.a0 ? 5 : 3) | 16);
        this.b.setBackgroundDrawable(null);
        final byte b2 = 0;
        this.b.setPadding(0, 0, 0, 0);
        this.b.setSingleLine(true);
        this.b.setFilters(new InputFilter[]{new InputFilter.LengthFilter(128)});
        this.b.setInputType(163872);
        this.b.setImeOptions(6);
        this.b.setHint(ag6.M0(2131743770, null));
        jwb.v(this.b, i3, null);
        this.b.setCursorSize(pl.M(20.0f));
        this.b.setCursorWidth(1.5f);
        this.x.addView(this.b, j0f.k(23.0f, 0.0f, 23.0f, 0.0f, -1, 50));
        this.b.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: iyb
            public final /* synthetic */ lyb b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i4, KeyEvent keyEvent) {
                s7 s7Var;
                byte b3 = b2;
                lyb lybVar = this.b;
                switch (b3) {
                    case 0:
                        if (i4 == 6) {
                            pl.v1(lybVar.b);
                            break;
                        }
                        break;
                    default:
                        if (i4 == 6 && (s7Var = lybVar.c) != null) {
                            s7Var.performClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        this.x.addView(new bbc(context, (byte) 1), new LinearLayout.LayoutParams(-1, 1));
        LinearLayout linearLayout5 = new LinearLayout(context);
        linearLayout5.setOrientation(0);
        this.x.addView(linearLayout5, j0f.k(23.0f, 0.0f, 23.0f, 0.0f, -1, 50));
        EditTextBoldCursor editTextBoldCursor4 = new EditTextBoldCursor(context);
        this.w = editTextBoldCursor4;
        editTextBoldCursor4.setText(getMessagesController().P2 + "/addtheme/");
        this.w.setTextSize(1, 18.0f);
        jwb.D(this.w, i2, null);
        jwb.X(this.w, i3, null);
        this.w.setMaxLines(1);
        this.w.setLines(1);
        this.w.setEnabled(false);
        this.w.setBackgroundDrawable(null);
        this.w.setPadding(0, 0, 0, 0);
        this.w.setSingleLine(true);
        this.w.setInputType(163840);
        this.w.setImeOptions(6);
        linearLayout5.addView(this.w, j0f.o(-2, 50));
        EditTextBoldCursor editTextBoldCursor5 = new EditTextBoldCursor(context);
        this.a = editTextBoldCursor5;
        editTextBoldCursor5.setTextSize(1, 18.0f);
        jwb.D(this.a, i2, null);
        jwb.X(this.a, i3, null);
        this.a.setMaxLines(1);
        this.a.setLines(1);
        this.a.setBackgroundDrawable(null);
        this.a.setPadding(0, 0, 0, 0);
        this.a.setSingleLine(true);
        this.a.setInputType(163872);
        this.a.setImeOptions(6);
        this.a.setHint(ag6.M0(2131745173, null));
        jwb.v(this.a, i3, null);
        this.a.setCursorSize(pl.M(20.0f));
        this.a.setCursorWidth(1.5f);
        linearLayout5.addView(this.a, j0f.o(-1, 50));
        this.a.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: iyb
            public final /* synthetic */ lyb b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i4, KeyEvent keyEvent) {
                s7 s7Var;
                byte b3 = b;
                lyb lybVar = this.b;
                switch (b3) {
                    case 0:
                        if (i4 == 6) {
                            pl.v1(lybVar.b);
                            break;
                        }
                        break;
                    default:
                        if (i4 == 6 && (s7Var = lybVar.c) != null) {
                            s7Var.performClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        this.a.addTextChangedListener(new am6(this, (byte) 18));
        if (z) {
            this.a.setOnFocusChangeListener(new st0(this, (byte) 19));
        }
        tsb tsbVar = new tsb(context);
        this.e = tsbVar;
        int i4 = lvb.b7;
        jwb.Z(tsbVar, context, R.drawable.greydivider_bottom, i4);
        this.e.setVisibility(8);
        this.e.setBottomPadding(0);
        linearLayout2.addView(this.e, j0f.o(-1, -2));
        tsb tsbVar2 = new tsb(context);
        this.d = tsbVar2;
        tsbVar2.getTextView().setMovementMethod(new ll((byte) 3));
        jwb.C(this.d.getTextView(), lvb.K6, null);
        tsb tsbVar3 = this.d;
        if (z) {
            tsbVar3.setText(pl.U2(ag6.M0(2131743779, null)));
        } else {
            SpannableStringBuilder U2 = pl.U2(ag6.M0(2131743738, null));
            this.H = U2;
            tsbVar3.setText(U2);
        }
        linearLayout2.addView(this.d, j0f.o(-1, -2));
        tsb tsbVar4 = this.d;
        if (z) {
            jwb.Z(tsbVar4, context, R.drawable.greydivider, i4);
            fyb fybVar = new fyb(context, this.parentLayout, 1);
            this.f = fybVar;
            linearLayout2.addView(fybVar, j0f.o(-1, -2));
            bub bubVar = new bub(context);
            this.h = bubVar;
            fg0 L0 = lvb.L0(true);
            fwb M = jwb.M(i);
            fwb M2 = jwb.M(lvb.i6);
            bubVar.setBackground(L0);
            jwb.j(bubVar, L0, M, M2, null);
            this.h.b(ag6.M0(2131743395, null), false);
            linearLayout2.addView(this.h, j0f.o(-1, -2));
            this.h.setOnClickListener(new npb(this, context, (byte) 4));
            tsb tsbVar5 = new tsb(context);
            this.n = tsbVar5;
            tsbVar5.setText(pl.U2(ag6.M0(2131743394, null)));
            jwb.Z(this.n, context, R.drawable.greydivider_bottom, i4);
            linearLayout2.addView(this.n, j0f.o(-1, -2));
        } else {
            jwb.Z(tsbVar4, context, R.drawable.greydivider_bottom, i4);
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

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        qd qdVar;
        qd qdVar2;
        int i3 = rt7.N2;
        jvb jvbVar = this.K;
        kvb kvbVar = this.J;
        if (i == i3) {
            kvb kvbVar2 = (kvb) objArr[0];
            jvb jvbVar2 = (jvb) objArr[1];
            if (kvbVar2 == kvbVar && jvbVar2 == jvbVar && (qdVar2 = this.r) != null) {
                try {
                    qdVar2.dismiss();
                    this.r = null;
                } catch (Exception e) {
                    ef4.g(e, true);
                }
                lvb.t(kvbVar, true, false);
                finishFragment();
                return;
            }
            return;
        }
        if (i == rt7.O2) {
            kvb kvbVar3 = (kvb) objArr[0];
            jvb jvbVar3 = (jvb) objArr[1];
            if (kvbVar3 == kvbVar && jvbVar3 == jvbVar && (qdVar = this.r) != null) {
                try {
                    qdVar.dismiss();
                    this.r = null;
                } catch (Exception e2) {
                    ef4.g(e2, true);
                }
            }
        }
    }

    public final void e0() {
        if (!Z(this.a.getText().toString(), true) || getParentActivity() == null) {
            return;
        }
        if (this.b.length() == 0) {
            rj.r0(this, ag6.M0(2131743784, null), ag6.M0(2131743771, null), null);
            return;
        }
        boolean z = this.I;
        TLRPC.TL_theme tL_theme = this.L;
        if (z) {
            String str = tL_theme.title;
            qd qdVar = new qd(3, null, getParentActivity());
            this.r = qdVar;
            qdVar.setOnCancelListener(new kyb());
            this.r.show();
            String obj = this.b.getText().toString();
            tL_theme.title = obj;
            kvb kvbVar = this.J;
            kvbVar.a = obj;
            kvbVar.G.slug = this.a.getText().toString();
            lvb.v1(kvbVar, true, true, true);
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
        this.r = new qd(3, null, getParentActivity());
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
        int sendRequest = ConnectionsManager.getInstance(this.currentAccount).sendRequest(updatetheme, new oza(this, updatetheme, (byte) 15), 2);
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(sendRequest, this.classGuid);
        this.r.setOnCancelListener(new fu0(this, sendRequest, (byte) 9));
        this.r.show();
    }

    public final void f0(int i, String str) {
        boolean isEmpty = TextUtils.isEmpty(str);
        tsb tsbVar = this.e;
        boolean z = this.I;
        if (isEmpty) {
            tsbVar.setVisibility(8);
            tsb tsbVar2 = this.d;
            if (z) {
                jwb.Z(tsbVar2, getParentActivity(), R.drawable.greydivider, lvb.b7);
                return;
            } else {
                jwb.Z(tsbVar2, getParentActivity(), R.drawable.greydivider_bottom, lvb.b7);
                return;
            }
        }
        tsbVar.setVisibility(0);
        this.e.setText(str);
        this.e.setTag(Integer.valueOf(i));
        this.e.setTextColorByKey(i);
        tsb tsbVar3 = this.d;
        if (z) {
            jwb.Z(tsbVar3, getParentActivity(), R.drawable.greydivider_top, lvb.b7);
        } else {
            tsbVar3.setBackgroundDrawable(null);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new lwb(this.a, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.k6));
        arrayList.add(new lwb(this.a, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.l6));
        arrayList.add(new lwb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Vc));
        arrayList.add(new lwb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Wc));
        arrayList.add(new lwb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Ld));
        arrayList.add(new lwb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Rb));
        arrayList.add(new lwb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Nd));
        arrayList.add(new lwb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Tb));
        arrayList.add(new lwb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Pd));
        arrayList.add(new lwb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Ub));
        arrayList.add(new lwb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Rd));
        arrayList.add(new lwb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Wb));
        arrayList.add(new lwb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.ee));
        arrayList.add(new lwb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.jc));
        arrayList.add(new lwb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.fe));
        arrayList.add(new lwb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.ec));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, rt7.N2);
        getNotificationCenter().b(this, rt7.O2);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, rt7.N2);
        getNotificationCenter().n(this, rt7.O2);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        if (!kh7.e1().getBoolean("view_animations", true) && this.I) {
            this.a.requestFocus();
            pl.G3(this.a);
        }
        pl.X2(getParentActivity(), this.classGuid);
        pl.A2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            EditTextBoldCursor editTextBoldCursor = this.b;
            if (editTextBoldCursor != null) {
                jwb.l(editTextBoldCursor, 30, lvb.G6, null);
            }
            EditTextBoldCursor editTextBoldCursor2 = this.a;
            if (editTextBoldCursor2 != null) {
                jwb.l(editTextBoldCursor2, 30, lvb.G6, null);
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z || this.I) {
            return;
        }
        this.a.requestFocus();
        pl.G3(this.a);
    }
}

// default package

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.regex.Pattern;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class o04 extends EditTextBoldCursor implements av4 {
    public static final int[] h2 = {1, 2, 4, 8, 16, 256, TLObject.FLAG_14, 32768};
    public String Q1;
    public StaticLayout R1;
    public eod S1;
    public int T1;
    public int U1;
    public int V1;
    public int W1;
    public m04 X1;
    public int Y1;
    public int Z1;
    public boolean a2;
    public int b2;
    public boolean c2;
    public final krd d2;
    public int e2;
    public df f2;
    public boolean g2;

    public o04(Context context, krd krdVar) {
        super(context);
        this.Y1 = -1;
        this.Z1 = -1;
        this.d2 = krdVar;
        int u0 = ord.u0(ord.Dd, krdVar);
        this.e2 = u0;
        this.H = u0;
        addTextChangedListener(new d7(this, (byte) 18));
        setClipToPadding(true);
    }

    public final void B(hqd hqdVar) {
        int selectionEnd;
        int i = this.Y1;
        if (i < 0 || (selectionEnd = this.Z1) < 0) {
            i = getSelectionStart();
            selectionEnd = getSelectionEnd();
        } else {
            this.Z1 = -1;
            this.Y1 = -1;
        }
        q57.f(hqdVar, i, selectionEnd, getText(), this.a2);
        if (hqdVar == null) {
            Editable text = getText();
            for (ro2 ro2Var : (ro2[]) text.getSpans(i, selectionEnd, ro2.class)) {
                text.removeSpan(ro2Var);
            }
            gj9[] gj9VarArr = (gj9[]) text.getSpans(i, selectionEnd, gj9.class);
            for (int i2 = 0; i2 < gj9VarArr.length; i2++) {
                text.removeSpan(gj9VarArr[i2]);
                text.removeSpan(gj9VarArr[i2].s);
                sm smVar = gj9VarArr[i2].w;
                if (smVar != null) {
                    text.removeSpan(smVar);
                }
            }
            if (gj9VarArr.length > 0) {
                g(true);
            }
        }
        m04 m04Var = this.X1;
        if (m04Var != null) {
            m04Var.h();
        }
    }

    public rce C(String str) {
        return new rce(str, null);
    }

    public final void D() {
        int selectionEnd;
        int v0;
        int v02;
        int i = this.Y1;
        if (i < 0 || (selectionEnd = this.Z1) < 0) {
            i = getSelectionStart();
            selectionEnd = getSelectionEnd();
        } else {
            this.Z1 = -1;
            this.Y1 = -1;
        }
        Context context = getContext();
        my3 my3Var = new my3(i, selectionEnd, this);
        wd wdVar = new wd((byte) 10);
        Pattern pattern = dl.a;
        if (context == null) {
            return;
        }
        krd krdVar = this.d2;
        int i2 = ord.d5;
        if (krdVar != null) {
            v0 = krdVar.f(i2);
            v02 = krdVar.f(ord.b5);
            krdVar.f(ord.sj);
            krdVar.f(ord.wj);
            krdVar.f(ord.y8);
            krdVar.f(ord.A8);
            krdVar.f(ord.c6);
            krdVar.f(ord.Bi);
            krdVar.f(ord.xi);
            krdVar.f(ord.zi);
        } else {
            v0 = ord.v0(null, i2, false);
            v02 = ord.v0(null, ord.b5, false);
            ord.v0(null, ord.sj, false);
            ord.v0(null, ord.wj, false);
            ord.v0(null, ord.y8, false);
            ord.v0(null, ord.A8, false);
            ord.v0(null, ord.c6, false);
            ord.v0(null, ord.Bi, false);
            ord.v0(null, ord.xi, false);
            ord.v0(null, ord.zi, false);
        }
        int i3 = v0;
        int i4 = v02;
        mgf mgfVar = new mgf(context, krdVar);
        Object obj = mgfVar.b;
        ((d01) obj).x0 = false;
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i5 = calendar.get(1);
        c68 c68Var = new c68(context, krdVar);
        c68Var.setTextColor(i3);
        c68Var.setTextOffset(an.M(10.0f));
        c68Var.setItemCount(5);
        c68Var.setMinValue(1);
        c68Var.setMaxValue(31);
        c68Var.setWrapSelectorWheel(false);
        c68Var.setFormatter(new vh((byte) 15));
        c68 c68Var2 = new c68(context, krdVar);
        c68Var2.setTextColor(i3);
        c68Var2.setTextOffset(-an.M(10.0f));
        c68Var2.setItemCount(5);
        c68Var2.setMinValue(0);
        c68Var2.setMaxValue(e38.O3);
        c68Var2.setValue(e38.E1);
        c68Var2.setWrapSelectorWheel(false);
        c68Var2.setFormatter(new qi((Object) calendar, i5, (byte) 0));
        c68 c68Var3 = new c68(context, krdVar);
        c68Var3.setContentDescriptionCallback(new vb((byte) 1));
        c68Var3.setWrapSelectorWheel(true);
        c68Var3.setAllItemsCount(24);
        c68Var3.setItemCount(5);
        c68Var3.setTextColor(i3);
        c68Var3.setTextOffset(an.M(10.0f));
        c68Var3.setMinValue(0);
        c68Var3.setMaxValue(23);
        c68Var3.setFormatter(new vh((byte) 16));
        c68 c68Var4 = new c68(context, krdVar);
        c68Var4.setContentDescriptionCallback(new vb((byte) 2));
        c68Var4.setWrapSelectorWheel(true);
        c68Var4.setAllItemsCount(60);
        c68Var4.setItemCount(5);
        c68Var4.setTextColor(i3);
        c68Var4.setTextOffset(-an.M(10.0f));
        c68Var4.setMinValue(0);
        c68Var4.setMaxValue(59);
        c68Var4.setValue(0);
        c68Var4.setFormatter(new vh((byte) 17));
        calendar.setTimeInMillis(currentTimeMillis);
        c68Var4.setValue(calendar.get(12));
        c68Var3.setValue(calendar.get(11));
        c68Var.setValue(calendar.get(5));
        c68Var2.setValue(calendar.get(2) + e38.E1);
        eod eodVar = new eod(qo6.a0(null, null, 2131742129, "", "").trim(), 16.0f, null);
        eodVar.o(an.M(100.0f));
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        eodVar.a();
        eodVar.l(1);
        eodVar.m(i3);
        eod eodVar2 = new eod(":", 18.0f, null);
        eodVar2.o(an.M(100.0f));
        eodVar2.a();
        eodVar2.l(1);
        eodVar2.a.setColor(i3);
        FrameLayout frameLayout = new FrameLayout(context);
        ek ekVar = new ek(context, c68Var2, c68Var, c68Var3, c68Var4);
        ekVar.setOrientation(1);
        frameLayout.addView(ekVar, tzg.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        ekVar.addView(frameLayout2, tzg.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(qo6.M0(2131745900, null));
        textView.setTextColor(i3);
        sw2.t(textView, 1, 20.0f);
        frameLayout2.addView(textView, tzg.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 11));
        h7 h7Var = new h7(context, eodVar2, c68Var4);
        h7Var.setOrientation(0);
        h7Var.setWeightSum(1.0f);
        ekVar.addView(h7Var, tzg.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        z71 z71Var = new z71(krdVar, context, true);
        ri riVar = new ri(z71Var, c68Var, c68Var2, c68Var3, c68Var4);
        h7Var.addView(c68Var, tzg.l(0.2f, 0, e38.s4));
        h7Var.addView(c68Var2, tzg.l(0.4f, 0, e38.s4));
        h7Var.addView(c68Var3, tzg.l(0.2f, 0, e38.s4));
        h7Var.addView(c68Var4, tzg.l(0.2f, 0, e38.s4));
        c68Var.setOnValueChangedListener(riVar);
        c68Var2.setOnValueChangedListener(riVar);
        c68Var3.setOnValueChangedListener(riVar);
        c68Var4.setOnValueChangedListener(riVar);
        boolean[] zArr = {true};
        z71Var.setPadding(an.M(34.0f), 0, an.M(34.0f), 0);
        z71Var.f();
        ekVar.addView(z71Var, tzg.t(-1, 48, 83, 16, 15, 16, 16));
        z71Var.setOnClickListener(new si(zArr, c68Var, c68Var2, c68Var3, c68Var4, my3Var, new int[1], mgfVar));
        d01 d01Var = (d01) obj;
        d01Var.Q = frameLayout;
        d01Var.show();
        d01Var.setOnDismissListener(new h5(wdVar, zArr, (byte) 4));
        d01Var.p0(i4);
        d01Var.E(i4);
        dl.c(z71Var, c68Var, c68Var2, c68Var3, c68Var4);
    }

    public final void E(bb2 bb2Var) {
        int selectionEnd;
        int i = this.Y1;
        if (i < 0 || (selectionEnd = this.Z1) < 0) {
            i = getSelectionStart();
            selectionEnd = getSelectionEnd();
        } else {
            this.Z1 = -1;
            this.Y1 = -1;
        }
        J(qo6.M0(2131751667, null), qo6.M0(2131743366, null), "http://", true, this.g2, new x11(this, i, selectionEnd, bb2Var));
    }

    public final boolean I(int i) {
        int selectionEnd;
        int selectionEnd2;
        if (i == R.id.menu_regular) {
            B(null);
            return true;
        }
        if (i == R.id.menu_bold) {
            gqd gqdVar = new gqd();
            gqdVar.a |= 1;
            B(new hqd(gqdVar, 0));
            return true;
        }
        byte b = 2;
        if (i == R.id.menu_italic) {
            gqd gqdVar2 = new gqd();
            gqdVar2.a |= 2;
            B(new hqd(gqdVar2, 0));
            return true;
        }
        if (i == R.id.menu_mono) {
            gqd gqdVar3 = new gqd();
            gqdVar3.a |= 4;
            B(new hqd(gqdVar3, 0));
            return true;
        }
        if (i == R.id.menu_link) {
            E(null);
            return true;
        }
        if (i == R.id.menu_strike) {
            gqd gqdVar4 = new gqd();
            gqdVar4.a |= 8;
            B(new hqd(gqdVar4, 0));
            return true;
        }
        if (i == R.id.menu_underline) {
            gqd gqdVar5 = new gqd();
            gqdVar5.a |= 16;
            B(new hqd(gqdVar5, 0));
            return true;
        }
        if (i == R.id.menu_spoiler) {
            gqd gqdVar6 = new gqd();
            gqdVar6.a |= 256;
            B(new hqd(gqdVar6, 0));
            h();
            return true;
        }
        if (i == R.id.menu_quote) {
            int i2 = this.Y1;
            if (i2 < 0 || (selectionEnd2 = this.Z1) < 0) {
                i2 = getSelectionStart();
                selectionEnd2 = getSelectionEnd();
            } else {
                this.Z1 = -1;
                this.Y1 = -1;
            }
            int e = gj9.e(getText(), i2, selectionEnd2, false);
            if (e >= 0) {
                setSelection(e);
                float textSize = getTextSize();
                setTextSize(0, 1.0f + textSize);
                setTextSize(0, textSize);
            }
            g(true);
            h();
            return true;
        }
        if (i == R.id.menu_date) {
            D();
            return true;
        }
        if (i != R.id.menu_translate) {
            return false;
        }
        int i3 = this.Y1;
        if (i3 < 0 || (selectionEnd = this.Z1) < 0) {
            i3 = getSelectionStart();
            selectionEnd = getSelectionEnd();
        } else {
            this.Z1 = -1;
            this.Y1 = -1;
        }
        CharSequence subSequence = getText().subSequence(i3, selectionEnd);
        e T = LaunchActivity.T();
        Context context = getContext();
        krd resourceProvider = T != null ? T.getResourceProvider() : null;
        l8e l8eVar = new l8e(context, null, false, false, 2, resourceProvider);
        krd krdVar = resourceProvider;
        l8eVar.a2 = 1;
        l8eVar.b2 = new String[]{"formal", "neutral", "casual"};
        l8eVar.c2 = new String[]{"Formal", "Neutral", "Casual"};
        l8eVar.e2 = true;
        l8eVar.f2 = -1;
        ImageView imageView = new ImageView(context);
        l8eVar.R1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        int i4 = ord.A6;
        qsd.s(imageView, i4, krdVar, PorterDuff.Mode.SRC_ATOP);
        e4a d0 = ord.d0(ord.q1(0.1f, ord.u0(i4, l8eVar.K0)), 1, -1);
        msd K = qsd.K(0.1f, i4);
        imageView.setBackground(d0);
        qsd.j(imageView, d0, null, K, krdVar);
        l8eVar.n1.addView(imageView, tzg.d(54, 54.0f, 85, 0.0f, 0.0f, 8.0f, 0.0f));
        m6h.b(imageView, 0.1f, 1.5f);
        imageView.setOnClickListener(new c8e(l8eVar, b));
        String D0 = a8e.D0();
        l8eVar.Z1 = D0;
        if (D0 == null) {
            l8eVar.Z1 = l9e.j();
        }
        l8eVar.E1 = false;
        l8eVar.D1 = an.M(12.0f);
        int i5 = ord.U6;
        l8eVar.p0(ord.u0(i5, l8eVar.K0));
        FrameLayout frameLayout = new FrameLayout(context);
        l8eVar.S1 = frameLayout;
        frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{ord.q1(0.0f, ord.u0(i5, l8eVar.K0)), ord.u0(i5, l8eVar.K0), ord.u0(i5, l8eVar.K0)}));
        z71 z71Var = new z71(krdVar, context, true);
        z71Var.setRoundRadius(24);
        l8eVar.T1 = z71Var;
        z71Var.setText(qo6.M0(2131747396, null));
        FrameLayout.LayoutParams d = tzg.d(-1, 48.0f, e38.D1, 12.0f, 6.0f, 12.0f, 12.0f);
        int i6 = d.leftMargin;
        int i7 = l8eVar.v0;
        d.leftMargin = i6 + i7;
        d.rightMargin += i7;
        frameLayout.addView(z71Var, d);
        l8eVar.b.addView(frameLayout, tzg.e(-1, -2, 80));
        int i8 = l8eVar.v0;
        int M = an.M(66.0f);
        oo9 oo9Var = l8eVar.m1;
        oo9Var.setPadding(i8, 0, i8, M);
        oo9Var.setClipToPadding(false);
        oo9Var.z1();
        oo9Var.setOnItemClickListener(new k0(l8eVar, krdVar, (byte) 23));
        lh3 lh3Var = new lh3();
        lh3Var.m = false;
        lh3Var.C = false;
        lh3Var.o(d93.h);
        lh3Var.n(350L);
        oo9Var.setItemAnimator(lh3Var);
        l8eVar.d2.O(false);
        l8eVar.U1 = subSequence;
        nzg.b(subSequence.toString(), new ryb((Object) l8eVar, (byte) 14), new zwd((byte) 6), false);
        l8eVar.X1 = new i04(this, i3, selectionEnd);
        l8eVar.show();
        setSelection(i3, selectionEnd);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r9v0, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    public final void J(String str, String str2, String str3, boolean z, boolean z2, n04 n04Var) {
        CharSequence charSequence;
        krd krdVar = this.d2;
        final byte b = 0;
        ?? jfVar = z2 ? new jf(0, krdVar, getContext()) : new AlertDialog$Builder(0, krdVar, getContext());
        df dfVar = jfVar.a;
        dfVar.V = str;
        ?? frameLayout = new FrameLayout(getContext());
        final ad adVar = new ad(getContext(), (byte) 4);
        String str4 = str3 == null ? "" : str3;
        final byte b2 = 1;
        adVar.setTextSize(1, 18.0f);
        adVar.setText(str4);
        qsd.X(adVar, ord.d5, krdVar);
        adVar.setHintText(str2);
        qsd.l(adVar, 35, ord.F6, krdVar);
        adVar.setSingleLine(true);
        adVar.setFocusable(true);
        adVar.setTransformHintToHeader(true);
        qsd.F(adVar, ord.e6, ord.f6, ord.j7, krdVar);
        adVar.setImeOptions(6);
        adVar.setBackgroundDrawable(null);
        adVar.requestFocus();
        adVar.setPadding(0, 0, 0, 0);
        qsd.C(adVar, ord.fg, krdVar);
        qsd.l(adVar, 36, ord.gg, krdVar);
        frameLayout.addView(adVar, tzg.e(-1, -1, e38.D1));
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 12.0f);
        textView.setTypeface(an.o());
        textView.setText(qo6.M0(2131747000, null));
        textView.setPadding(an.M(10.0f), 0, an.M(10.0f), 0);
        textView.setGravity(17);
        int i = ord.i6;
        int u0 = ord.u0(i, krdVar);
        qsd.X(textView, i, krdVar);
        int M = an.M(6.0f);
        int q1 = ord.q1(0.12f, u0);
        int q12 = ord.q1(0.15f, u0);
        e4a h0 = ord.h0(M, M, M, M, q1, q12, q12);
        msd K = qsd.K(0.12f, i);
        msd K2 = qsd.K(0.15f, i);
        textView.setBackground(h0);
        qsd.j(textView, h0, K, K2, krdVar);
        m6h.b(textView, 0.1f, 1.5f);
        frameLayout.addView(textView, tzg.d(-2, 26.0f, 21, 0.0f, 0.0f, 24.0f, 3.0f));
        textView.setVisibility(z ? 0 : 8);
        io7 io7Var = new io7((Object) this, z, (Object) adVar, (Object) str4, (Object) textView, (byte) 10);
        textView.setOnClickListener(new b0(this, adVar, io7Var, (byte) 27));
        byte b3 = 19;
        adVar.addTextChangedListener(new d7(io7Var, b3));
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
        if (z && TextUtils.equals(str4, "http://") && clipboardManager != null && clipboardManager.hasPrimaryClip()) {
            try {
                charSequence = clipboardManager.getPrimaryClip().getItemAt(0).coerceToText(getContext());
            } catch (Exception e) {
                mk4.g(e, true);
                charSequence = null;
            }
            if (charSequence != null) {
                adVar.setText(charSequence);
                adVar.setSelection(0, adVar.getText().length());
            }
        }
        io7Var.run();
        jfVar.n(frameLayout);
        jfVar.j(qo6.M0(2131747396, null), new j04(n04Var, adVar, b));
        jfVar.g(qo6.M0(2131752532, null), null);
        if (z2) {
            this.f2 = dfVar;
            dfVar.setOnDismissListener(new n1(this, b3));
            this.f2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: k04
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b4 = b;
                    ad adVar2 = adVar;
                    switch (b4) {
                        case 0:
                            adVar2.requestFocus();
                            an.J3(adVar2);
                            break;
                        default:
                            adVar2.requestFocus();
                            an.J3(adVar2);
                            break;
                    }
                }
            });
            this.f2.r(250L);
        } else {
            jfVar.o().setOnShowListener(new DialogInterface.OnShowListener() { // from class: k04
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b4 = b2;
                    ad adVar2 = adVar;
                    switch (b4) {
                        case 0:
                            adVar2.requestFocus();
                            an.J3(adVar2);
                            break;
                        default:
                            adVar2.requestFocus();
                            an.J3(adVar2);
                            break;
                    }
                }
            });
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) adVar.getLayoutParams();
        if (marginLayoutParams != null) {
            if (marginLayoutParams instanceof FrameLayout.LayoutParams) {
                ((FrameLayout.LayoutParams) marginLayoutParams).gravity = 1;
            }
            int M2 = an.M(24.0f);
            marginLayoutParams.leftMargin = M2;
            marginLayoutParams.rightMargin = M2;
            marginLayoutParams.height = an.M(36.0f);
            adVar.setLayoutParams(marginLayoutParams);
        }
        adVar.setSelection(0, adVar.getText().length());
    }

    public void a(int i, int i2, int i3) {
        int min;
        Editable text = getText();
        if (text == null || i2 < 0 || i3 < 0 || i2 >= i3 || i2 >= (min = Math.min(i3, text.length()))) {
            return;
        }
        gqd gqdVar = new gqd();
        gqdVar.a = i;
        q57.f(new hqd(gqdVar, 0), i2, min, text, true);
        if ((i & 256) != 0) {
            h();
        }
        m04 m04Var = this.X1;
        if (m04Var != null) {
            m04Var.h();
        }
    }

    public void b(int i, int i2, int i3) {
        Editable text = getText();
        if (text == null || i2 < 0 || i3 < 0 || i2 >= i3) {
            return;
        }
        int min = Math.min(i3, text.length());
        int i4 = i & 256;
        if (i4 != 0) {
            i |= 512;
        }
        for (hqd hqdVar : (hqd[]) text.getSpans(i2, min, hqd.class)) {
            gqd gqdVar = hqdVar.b;
            int i5 = gqdVar.a;
            if ((i5 & i) != 0) {
                int spanStart = text.getSpanStart(hqdVar);
                int spanEnd = text.getSpanEnd(hqdVar);
                text.removeSpan(hqdVar);
                if (spanStart < i2) {
                    text.setSpan(new hqd(new gqd(gqdVar), 0), spanStart, i2, 33);
                }
                if (spanEnd > min) {
                    text.setSpan(new hqd(new gqd(gqdVar), 0), min, spanEnd, 33);
                }
                int max = Math.max(spanStart, i2);
                int min2 = Math.min(spanEnd, min);
                int i6 = i5 & (~i);
                if (i6 != 0 && max < min2) {
                    gqd gqdVar2 = new gqd(gqdVar);
                    gqdVar2.a = i6;
                    text.setSpan(new hqd(gqdVar2, 0), max, min2, 33);
                }
            }
        }
        if (i4 != 0) {
            h();
        }
        m04 m04Var = this.X1;
        if (m04Var != null) {
            m04Var.h();
        }
    }

    public int c(int i, int i2) {
        Editable text = getText();
        if (text != null) {
            int max = Math.max(0, i);
            int min = Math.min(i2, text.length());
            if (max >= 0 && min >= 0 && max < min) {
                hqd[] hqdVarArr = (hqd[]) text.getSpans(max, min, hqd.class);
                int i3 = 0;
                for (int i4 = 0; i4 < 8; i4++) {
                    int i5 = h2[i4];
                    int i6 = max;
                    boolean z = true;
                    while (z && i6 < min) {
                        z = false;
                        for (int i7 = 0; i7 < hqdVarArr.length; i7++) {
                            hqd hqdVar = hqdVarArr[i7];
                            int i8 = hqdVar.b.a;
                            if ((i8 & 512) != 0) {
                                i8 |= 256;
                            }
                            if ((i8 & i5) != 0) {
                                int spanStart = text.getSpanStart(hqdVar);
                                int spanEnd = text.getSpanEnd(hqdVarArr[i7]);
                                if (spanStart <= i6 && spanEnd > i6) {
                                    z = true;
                                    i6 = spanEnd;
                                }
                            }
                        }
                    }
                    if (i6 >= min) {
                        i3 |= i5;
                    }
                }
                return i3;
            }
        }
        return 0;
    }

    public boolean getAllowTextEntitiesIntersection() {
        return this.a2;
    }

    public String getCaption() {
        return this.Q1;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, s04, android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        Layout layout;
        if (this.H == this.e2) {
            int u0 = ord.u0(ord.Dd, this.d2);
            this.e2 = u0;
            this.H = u0;
        }
        canvas.save();
        canvas.translate(0.0f, this.S);
        super.onDraw(canvas);
        try {
            if (this.R1 != null && this.T1 == length()) {
                TextPaint paint = getPaint();
                int color = getPaint().getColor();
                paint.setColor(this.W1);
                canvas.save();
                canvas.translate(this.U1, this.V1);
                this.R1.draw(canvas);
                canvas.restore();
                paint.setColor(color);
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
        if (this.S1 == null || length() == 0 || (layout = getLayout()) == null || layout.getLineCount() <= 0) {
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            this.S1.c(layout.getLineRight(0), (getHeight() / 2.0f) + an.M(1.0f), 1.0f, this.W1, canvas2);
        }
        canvas2.restore();
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        v4 v4Var = new v4(accessibilityNodeInfo);
        if (!TextUtils.isEmpty(this.Q1)) {
            v4Var.l(this.Q1);
        }
        ArrayList d = v4Var.d();
        int size = d.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            s4 s4Var = (s4) d.get(i);
            if (s4Var.a() == 268435456) {
                v4Var.a.removeAction((AccessibilityNodeInfo.AccessibilityAction) s4Var.a);
                break;
            }
            i++;
        }
        if (hasSelection()) {
            v4Var.b(new s4(R.id.menu_spoiler, qo6.M0(2131744715, null)));
            v4Var.b(new s4(R.id.menu_bold, qo6.M0(2131753626, null)));
            v4Var.b(new s4(R.id.menu_italic, qo6.M0(2131748729, null)));
            v4Var.b(new s4(R.id.menu_mono, qo6.M0(2131747984, null)));
            v4Var.b(new s4(R.id.menu_strike, qo6.M0(2131743886, null)));
            v4Var.b(new s4(R.id.menu_underline, qo6.M0(2131743338, null)));
            v4Var.b(new s4(R.id.menu_link, qo6.M0(2131751667, null)));
            v4Var.b(new s4(R.id.menu_regular, qo6.M0(2131745901, null)));
            v4Var.b(new s4(R.id.menu_date, qo6.M0(2131750508, null)));
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        int indexOf;
        try {
            this.c2 = getMeasuredWidth() == 0 && getMeasuredHeight() == 0;
            super.onMeasure(i, i2);
            if (this.c2) {
                this.b2 = getLineCount();
            }
            this.c2 = false;
        } catch (Exception e) {
            setMeasuredDimension(View.MeasureSpec.getSize(i), an.M(51.0f));
            mk4.g(e, true);
        }
        this.R1 = null;
        String str = this.Q1;
        if (str == null || str.length() <= 0) {
            return;
        }
        Editable text = getText();
        if (text.length() <= 1 || text.charAt(0) != '@' || (indexOf = TextUtils.indexOf((CharSequence) text, ' ')) == -1) {
            return;
        }
        TextPaint paint = getPaint();
        CharSequence subSequence = text.subSequence(0, indexOf + 1);
        int ceil = (int) Math.ceil(paint.measureText(text, 0, r14));
        int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        this.T1 = subSequence.length();
        int i3 = measuredWidth - ceil;
        CharSequence ellipsize = TextUtils.ellipsize(this.Q1, paint, i3, TextUtils.TruncateAt.END);
        this.U1 = ceil;
        try {
            StaticLayout staticLayout = new StaticLayout(ellipsize, getPaint(), i3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.R1 = staticLayout;
            if (staticLayout.getLineCount() > 0) {
                this.U1 = (int) (this.U1 + (-this.R1.getLineLeft(0)));
            }
            this.V1 = ((getMeasuredHeight() - this.R1.getLineBottom(0)) / 2) + an.M(0.5f);
        } catch (Exception e2) {
            mk4.g(e2, true);
        }
    }

    @Override // android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int i) {
        if (i == 16908322) {
            ClipData primaryClip = ((ClipboardManager) getContext().getSystemService("clipboard")).getPrimaryClip();
            if (primaryClip != null && primaryClip.getItemCount() == 1 && primaryClip.getDescription().hasMimeType("text/html")) {
                try {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(x13.a(primaryClip.getItemAt(0).getHtmlText()));
                    p24.m(spannableStringBuilder, getPaint().getFontMetricsInt(), false, null, 0);
                    ao[] aoVarArr = (ao[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ao.class);
                    if (aoVarArr != null) {
                        for (ao aoVar : aoVarArr) {
                            aoVar.applyFontMetrics(getPaint().getFontMetricsInt(), pn.f());
                        }
                    }
                    int max = Math.max(0, getSelectionStart());
                    int min = Math.min(getText().length(), getSelectionEnd());
                    fj9[] fj9VarArr = (fj9[]) getText().getSpans(max, min, fj9.class);
                    if (fj9VarArr == null || fj9VarArr.length <= 0) {
                        gj9.c(spannableStringBuilder);
                    } else {
                        fj9[] fj9VarArr2 = (fj9[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), fj9.class);
                        for (int i2 = 0; i2 < fj9VarArr2.length; i2++) {
                            spannableStringBuilder.removeSpan(fj9VarArr2[i2]);
                            spannableStringBuilder.removeSpan(fj9VarArr2[i2].a);
                        }
                    }
                    setText(getText().replace(max, min, spannableStringBuilder));
                    setSelection(spannableStringBuilder.length() + max, max + spannableStringBuilder.length());
                    return true;
                } catch (Exception e) {
                    mk4.g(e, true);
                }
            }
        } else {
            try {
                if (i == 16908321) {
                    int max2 = Math.max(0, getSelectionStart());
                    int min2 = Math.min(getText().length(), getSelectionEnd());
                    an.g(getText().subSequence(max2, min2));
                    an.X(getContext()).closeContextMenu();
                    rt4 rt4Var = this.c1;
                    if (rt4Var != null) {
                        rt4Var.finish();
                    }
                    setSelection(max2, min2);
                    return true;
                }
                if (i == 16908320) {
                    int max3 = Math.max(0, getSelectionStart());
                    int min3 = Math.min(getText().length(), getSelectionEnd());
                    an.g(getText().subSequence(max3, min3));
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                    if (max3 != 0) {
                        spannableStringBuilder2.append(getText().subSequence(0, max3));
                    }
                    if (min3 != getText().length()) {
                        spannableStringBuilder2.append(getText().subSequence(min3, getText().length()));
                    }
                    setText(spannableStringBuilder2);
                    setSelection(max3, max3);
                    return true;
                }
            } catch (Exception unused) {
            }
        }
        return super.onTextContextMenuItem(i);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onWindowFocusChanged(boolean z) {
        try {
            super.onWindowFocusChanged(z);
        } catch (Throwable th) {
            mk4.g(th, true);
        }
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        return I(i) || super.performAccessibilityAction(i, bundle);
    }

    public void setAllowTextEntitiesIntersection(boolean z) {
        this.a2 = z;
    }

    public void setCaption(String str) {
        String str2 = this.Q1;
        if ((str2 == null || str2.length() == 0) && (str == null || str.length() == 0)) {
            return;
        }
        String str3 = this.Q1;
        if (str3 == null || !str3.equals(str)) {
            this.Q1 = str;
            if (str != null) {
                this.Q1 = str.replace('\n', ' ');
            }
            requestLayout();
        }
    }

    public void setDelegate(m04 m04Var) {
        this.X1 = m04Var;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public void setHintColor(int i) {
        super.setHintColor(i);
        this.W1 = i;
        invalidate();
    }

    public void setRightText(CharSequence charSequence) {
        this.S1 = new eod(charSequence, 16.0f, getTypeface());
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.view.View
    public ActionMode startActionMode(ActionMode.Callback callback) {
        return super.startActionMode(new h04(new l04(this, callback), callback, (byte) 1));
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.view.View
    public ActionMode startActionMode(ActionMode.Callback callback, int i) {
        return super.startActionMode(new h04(new l04(this, callback), callback, (byte) 1), i);
    }

    public void F() {
    }

    public void G() {
    }

    public void H(int i, int i2) {
    }
}

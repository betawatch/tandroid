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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class n04 extends EditTextBoldCursor implements zu4 {
    public static final int[] h2 = {1, 2, 4, 8, 16, 256, TLObject.FLAG_14, 32768};
    public String Q1;
    public StaticLayout R1;
    public vmd S1;
    public int T1;
    public int U1;
    public int V1;
    public int W1;
    public l04 X1;
    public int Y1;
    public int Z1;
    public boolean a2;
    public int b2;
    public boolean c2;
    public final bqd d2;
    public int e2;
    public df f2;
    public boolean g2;

    public n04(Context context, bqd bqdVar) {
        super(context);
        this.Y1 = -1;
        this.Z1 = -1;
        this.d2 = bqdVar;
        int u0 = fqd.u0(fqd.Dd, bqdVar);
        this.e2 = u0;
        this.H = u0;
        addTextChangedListener(new d7(this, (byte) 18));
        setClipToPadding(true);
    }

    public final void B(yod yodVar) {
        int selectionEnd;
        int i = this.Y1;
        if (i < 0 || (selectionEnd = this.Z1) < 0) {
            i = getSelectionStart();
            selectionEnd = getSelectionEnd();
        } else {
            this.Z1 = -1;
            this.Y1 = -1;
        }
        c57.f(yodVar, i, selectionEnd, getText(), this.a2);
        if (yodVar == null) {
            Editable text = getText();
            for (qo2 qo2Var : (qo2[]) text.getSpans(i, selectionEnd, qo2.class)) {
                text.removeSpan(qo2Var);
            }
            gi9[] gi9VarArr = (gi9[]) text.getSpans(i, selectionEnd, gi9.class);
            for (int i2 = 0; i2 < gi9VarArr.length; i2++) {
                text.removeSpan(gi9VarArr[i2]);
                text.removeSpan(gi9VarArr[i2].s);
                sm smVar = gi9VarArr[i2].w;
                if (smVar != null) {
                    text.removeSpan(smVar);
                }
            }
            if (gi9VarArr.length > 0) {
                g(true);
            }
        }
        l04 l04Var = this.X1;
        if (l04Var != null) {
            l04Var.h();
        }
    }

    public fbe C(String str) {
        return new fbe(str, null);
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
        ly3 ly3Var = new ly3(i, selectionEnd, this);
        wd wdVar = new wd((byte) 10);
        Pattern pattern = dl.a;
        if (context == null) {
            return;
        }
        bqd bqdVar = this.d2;
        int i2 = fqd.d5;
        if (bqdVar != null) {
            v0 = bqdVar.f(i2);
            v02 = bqdVar.f(fqd.b5);
            bqdVar.f(fqd.sj);
            bqdVar.f(fqd.wj);
            bqdVar.f(fqd.y8);
            bqdVar.f(fqd.A8);
            bqdVar.f(fqd.c6);
            bqdVar.f(fqd.Bi);
            bqdVar.f(fqd.xi);
            bqdVar.f(fqd.zi);
        } else {
            v0 = fqd.v0(null, i2, false);
            v02 = fqd.v0(null, fqd.b5, false);
            fqd.v0(null, fqd.sj, false);
            fqd.v0(null, fqd.wj, false);
            fqd.v0(null, fqd.y8, false);
            fqd.v0(null, fqd.A8, false);
            fqd.v0(null, fqd.c6, false);
            fqd.v0(null, fqd.Bi, false);
            fqd.v0(null, fqd.xi, false);
            fqd.v0(null, fqd.zi, false);
        }
        int i3 = v0;
        int i4 = v02;
        xef xefVar = new xef(context, bqdVar);
        Object obj = xefVar.b;
        ((d01) obj).x0 = false;
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i5 = calendar.get(1);
        o58 o58Var = new o58(context, bqdVar);
        o58Var.setTextColor(i3);
        o58Var.setTextOffset(an.M(10.0f));
        o58Var.setItemCount(5);
        o58Var.setMinValue(1);
        o58Var.setMaxValue(31);
        o58Var.setWrapSelectorWheel(false);
        o58Var.setFormatter(new vh((byte) 15));
        o58 o58Var2 = new o58(context, bqdVar);
        o58Var2.setTextColor(i3);
        o58Var2.setTextOffset(-an.M(10.0f));
        o58Var2.setItemCount(5);
        o58Var2.setMinValue(0);
        o58Var2.setMaxValue(239);
        o58Var2.setValue(q28.E1);
        o58Var2.setWrapSelectorWheel(false);
        o58Var2.setFormatter(new qi((Object) calendar, i5, (byte) 0));
        o58 o58Var3 = new o58(context, bqdVar);
        o58Var3.setContentDescriptionCallback(new vb((byte) 1));
        o58Var3.setWrapSelectorWheel(true);
        o58Var3.setAllItemsCount(24);
        o58Var3.setItemCount(5);
        o58Var3.setTextColor(i3);
        o58Var3.setTextOffset(an.M(10.0f));
        o58Var3.setMinValue(0);
        o58Var3.setMaxValue(23);
        o58Var3.setFormatter(new vh((byte) 16));
        o58 o58Var4 = new o58(context, bqdVar);
        o58Var4.setContentDescriptionCallback(new vb((byte) 2));
        o58Var4.setWrapSelectorWheel(true);
        o58Var4.setAllItemsCount(60);
        o58Var4.setItemCount(5);
        o58Var4.setTextColor(i3);
        o58Var4.setTextOffset(-an.M(10.0f));
        o58Var4.setMinValue(0);
        o58Var4.setMaxValue(59);
        o58Var4.setValue(0);
        o58Var4.setFormatter(new vh((byte) 17));
        calendar.setTimeInMillis(currentTimeMillis);
        o58Var4.setValue(calendar.get(12));
        o58Var3.setValue(calendar.get(11));
        o58Var.setValue(calendar.get(5));
        o58Var2.setValue(calendar.get(2) + q28.E1);
        vmd vmdVar = new vmd(oo6.a0(null, null, 2131742129, "", "").trim(), 16.0f, null);
        vmdVar.o(an.M(100.0f));
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        vmdVar.a();
        vmdVar.l(1);
        vmdVar.m(i3);
        vmd vmdVar2 = new vmd(":", 18.0f, null);
        vmdVar2.o(an.M(100.0f));
        vmdVar2.a();
        vmdVar2.l(1);
        vmdVar2.a.setColor(i3);
        FrameLayout frameLayout = new FrameLayout(context);
        ek ekVar = new ek(context, o58Var2, o58Var, o58Var3, o58Var4);
        ekVar.setOrientation(1);
        frameLayout.addView(ekVar, hyg.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        ekVar.addView(frameLayout2, hyg.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(oo6.M0(2131745900, null));
        textView.setTextColor(i3);
        rw2.t(textView, 1, 20.0f);
        frameLayout2.addView(textView, hyg.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 11));
        h7 h7Var = new h7(context, vmdVar2, o58Var4);
        h7Var.setOrientation(0);
        h7Var.setWeightSum(1.0f);
        ekVar.addView(h7Var, hyg.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        y71 y71Var = new y71(bqdVar, context, true);
        ri riVar = new ri(y71Var, o58Var, o58Var2, o58Var3, o58Var4);
        h7Var.addView(o58Var, hyg.l(0.2f, 0, q28.s4));
        h7Var.addView(o58Var2, hyg.l(0.4f, 0, q28.s4));
        h7Var.addView(o58Var3, hyg.l(0.2f, 0, q28.s4));
        h7Var.addView(o58Var4, hyg.l(0.2f, 0, q28.s4));
        o58Var.setOnValueChangedListener(riVar);
        o58Var2.setOnValueChangedListener(riVar);
        o58Var3.setOnValueChangedListener(riVar);
        o58Var4.setOnValueChangedListener(riVar);
        boolean[] zArr = {true};
        y71Var.setPadding(an.M(34.0f), 0, an.M(34.0f), 0);
        y71Var.f();
        ekVar.addView(y71Var, hyg.t(-1, 48, 83, 16, 15, 16, 16));
        y71Var.setOnClickListener(new si(zArr, o58Var, o58Var2, o58Var3, o58Var4, ly3Var, new int[1], xefVar));
        d01 d01Var = (d01) obj;
        d01Var.Q = frameLayout;
        d01Var.show();
        d01Var.setOnDismissListener(new h5(wdVar, zArr, (byte) 4));
        d01Var.p0(i4);
        d01Var.E(i4);
        dl.c(y71Var, o58Var, o58Var2, o58Var3, o58Var4);
    }

    public final void E(ab2 ab2Var) {
        int selectionEnd;
        int i = this.Y1;
        if (i < 0 || (selectionEnd = this.Z1) < 0) {
            i = getSelectionStart();
            selectionEnd = getSelectionEnd();
        } else {
            this.Z1 = -1;
            this.Y1 = -1;
        }
        J(oo6.M0(2131751667, null), oo6.M0(2131743366, null), "http://", true, this.g2, new w11(this, i, selectionEnd, ab2Var));
    }

    public final boolean I(int i) {
        int selectionEnd;
        int selectionEnd2;
        if (i == R.id.menu_regular) {
            B(null);
            return true;
        }
        if (i == R.id.menu_bold) {
            xod xodVar = new xod();
            xodVar.a |= 1;
            B(new yod(xodVar, 0));
            return true;
        }
        byte b = 2;
        if (i == R.id.menu_italic) {
            xod xodVar2 = new xod();
            xodVar2.a |= 2;
            B(new yod(xodVar2, 0));
            return true;
        }
        if (i == R.id.menu_mono) {
            xod xodVar3 = new xod();
            xodVar3.a |= 4;
            B(new yod(xodVar3, 0));
            return true;
        }
        if (i == R.id.menu_link) {
            E(null);
            return true;
        }
        if (i == R.id.menu_strike) {
            xod xodVar4 = new xod();
            xodVar4.a |= 8;
            B(new yod(xodVar4, 0));
            return true;
        }
        if (i == R.id.menu_underline) {
            xod xodVar5 = new xod();
            xodVar5.a |= 16;
            B(new yod(xodVar5, 0));
            return true;
        }
        if (i == R.id.menu_spoiler) {
            xod xodVar6 = new xod();
            xodVar6.a |= 256;
            B(new yod(xodVar6, 0));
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
            int e = gi9.e(getText(), i2, selectionEnd2, false);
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
        bqd resourceProvider = T != null ? T.getResourceProvider() : null;
        z6e z6eVar = new z6e(context, null, false, false, 2, resourceProvider);
        bqd bqdVar = resourceProvider;
        z6eVar.a2 = 1;
        z6eVar.b2 = new String[]{"formal", "neutral", "casual"};
        z6eVar.c2 = new String[]{"Formal", "Neutral", "Casual"};
        z6eVar.e2 = true;
        z6eVar.f2 = -1;
        ImageView imageView = new ImageView(context);
        z6eVar.R1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        int i4 = fqd.A6;
        hrd.s(imageView, i4, bqdVar, PorterDuff.Mode.SRC_ATOP);
        f3a d0 = fqd.d0(fqd.q1(0.1f, fqd.u0(i4, z6eVar.K0)), 1, -1);
        drd K = hrd.K(0.1f, i4);
        imageView.setBackground(d0);
        hrd.j(imageView, d0, null, K, bqdVar);
        z6eVar.n1.addView(imageView, hyg.d(54, 54.0f, 85, 0.0f, 0.0f, 8.0f, 0.0f));
        y4h.b(imageView, 0.1f, 1.5f);
        imageView.setOnClickListener(new q6e(z6eVar, b));
        String D0 = o6e.D0();
        z6eVar.Z1 = D0;
        if (D0 == null) {
            z6eVar.Z1 = z7e.j();
        }
        z6eVar.E1 = false;
        z6eVar.D1 = an.M(12.0f);
        int i5 = fqd.U6;
        z6eVar.p0(fqd.u0(i5, z6eVar.K0));
        FrameLayout frameLayout = new FrameLayout(context);
        z6eVar.S1 = frameLayout;
        frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{fqd.q1(0.0f, fqd.u0(i5, z6eVar.K0)), fqd.u0(i5, z6eVar.K0), fqd.u0(i5, z6eVar.K0)}));
        y71 y71Var = new y71(bqdVar, context, true);
        y71Var.setRoundRadius(24);
        z6eVar.T1 = y71Var;
        y71Var.setText(oo6.M0(2131747396, null));
        FrameLayout.LayoutParams d = hyg.d(-1, 48.0f, q28.D1, 12.0f, 6.0f, 12.0f, 12.0f);
        int i6 = d.leftMargin;
        int i7 = z6eVar.v0;
        d.leftMargin = i6 + i7;
        d.rightMargin += i7;
        frameLayout.addView(y71Var, d);
        z6eVar.b.addView(frameLayout, hyg.e(-1, -2, 80));
        int i8 = z6eVar.v0;
        int M = an.M(66.0f);
        pn9 pn9Var = z6eVar.m1;
        pn9Var.setPadding(i8, 0, i8, M);
        pn9Var.setClipToPadding(false);
        pn9Var.z1();
        pn9Var.setOnItemClickListener(new k0(z6eVar, bqdVar, (byte) 23));
        kh3 kh3Var = new kh3();
        kh3Var.m = false;
        kh3Var.C = false;
        kh3Var.o(c93.h);
        kh3Var.n(350L);
        pn9Var.setItemAnimator(kh3Var);
        z6eVar.d2.O(false);
        z6eVar.U1 = subSequence;
        cyg.b(subSequence.toString(), new tjd((Object) z6eVar, (byte) 12), new mvd((byte) 6), false);
        z6eVar.X1 = new h04(this, i3, selectionEnd);
        z6eVar.show();
        setSelection(i3, selectionEnd);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r9v0, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    public final void J(String str, String str2, String str3, boolean z, boolean z2, m04 m04Var) {
        CharSequence charSequence;
        bqd bqdVar = this.d2;
        final byte b = 0;
        ?? jfVar = z2 ? new jf(0, bqdVar, getContext()) : new AlertDialog$Builder(0, bqdVar, getContext());
        df dfVar = jfVar.a;
        dfVar.V = str;
        ?? frameLayout = new FrameLayout(getContext());
        final ad adVar = new ad(getContext(), (byte) 4);
        String str4 = str3 == null ? "" : str3;
        final byte b2 = 1;
        adVar.setTextSize(1, 18.0f);
        adVar.setText(str4);
        hrd.X(adVar, fqd.d5, bqdVar);
        adVar.setHintText(str2);
        hrd.l(adVar, 35, fqd.F6, bqdVar);
        adVar.setSingleLine(true);
        adVar.setFocusable(true);
        adVar.setTransformHintToHeader(true);
        hrd.F(adVar, fqd.e6, fqd.f6, fqd.j7, bqdVar);
        adVar.setImeOptions(6);
        adVar.setBackgroundDrawable(null);
        adVar.requestFocus();
        adVar.setPadding(0, 0, 0, 0);
        hrd.C(adVar, fqd.fg, bqdVar);
        hrd.l(adVar, 36, fqd.gg, bqdVar);
        frameLayout.addView(adVar, hyg.e(-1, -1, q28.D1));
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 12.0f);
        textView.setTypeface(an.o());
        textView.setText(oo6.M0(2131747000, null));
        textView.setPadding(an.M(10.0f), 0, an.M(10.0f), 0);
        textView.setGravity(17);
        int i = fqd.i6;
        int u0 = fqd.u0(i, bqdVar);
        hrd.X(textView, i, bqdVar);
        int M = an.M(6.0f);
        int q1 = fqd.q1(0.12f, u0);
        int q12 = fqd.q1(0.15f, u0);
        f3a h0 = fqd.h0(M, M, M, M, q1, q12, q12);
        drd K = hrd.K(0.12f, i);
        drd K2 = hrd.K(0.15f, i);
        textView.setBackground(h0);
        hrd.j(textView, h0, K, K2, bqdVar);
        y4h.b(textView, 0.1f, 1.5f);
        frameLayout.addView(textView, hyg.d(-2, 26.0f, 21, 0.0f, 0.0f, 24.0f, 3.0f));
        textView.setVisibility(z ? 0 : 8);
        un7 un7Var = new un7((Object) this, z, (Object) adVar, (Object) str4, (Object) textView, (byte) 10);
        textView.setOnClickListener(new b0(this, adVar, un7Var, (byte) 27));
        byte b3 = 19;
        adVar.addTextChangedListener(new d7(un7Var, b3));
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
        if (z && TextUtils.equals(str4, "http://") && clipboardManager != null && clipboardManager.hasPrimaryClip()) {
            try {
                charSequence = clipboardManager.getPrimaryClip().getItemAt(0).coerceToText(getContext());
            } catch (Exception e) {
                lk4.g(e, true);
                charSequence = null;
            }
            if (charSequence != null) {
                adVar.setText(charSequence);
                adVar.setSelection(0, adVar.getText().length());
            }
        }
        un7Var.run();
        jfVar.n(frameLayout);
        jfVar.j(oo6.M0(2131747396, null), new i04(m04Var, adVar, b));
        jfVar.g(oo6.M0(2131752532, null), null);
        if (z2) {
            this.f2 = dfVar;
            dfVar.setOnDismissListener(new n1(this, b3));
            this.f2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: j04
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
            jfVar.o().setOnShowListener(new DialogInterface.OnShowListener() { // from class: j04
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
        xod xodVar = new xod();
        xodVar.a = i;
        c57.f(new yod(xodVar, 0), i2, min, text, true);
        if ((i & 256) != 0) {
            h();
        }
        l04 l04Var = this.X1;
        if (l04Var != null) {
            l04Var.h();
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
        for (yod yodVar : (yod[]) text.getSpans(i2, min, yod.class)) {
            xod xodVar = yodVar.b;
            int i5 = xodVar.a;
            if ((i5 & i) != 0) {
                int spanStart = text.getSpanStart(yodVar);
                int spanEnd = text.getSpanEnd(yodVar);
                text.removeSpan(yodVar);
                if (spanStart < i2) {
                    text.setSpan(new yod(new xod(xodVar), 0), spanStart, i2, 33);
                }
                if (spanEnd > min) {
                    text.setSpan(new yod(new xod(xodVar), 0), min, spanEnd, 33);
                }
                int max = Math.max(spanStart, i2);
                int min2 = Math.min(spanEnd, min);
                int i6 = i5 & (~i);
                if (i6 != 0 && max < min2) {
                    xod xodVar2 = new xod(xodVar);
                    xodVar2.a = i6;
                    text.setSpan(new yod(xodVar2, 0), max, min2, 33);
                }
            }
        }
        if (i4 != 0) {
            h();
        }
        l04 l04Var = this.X1;
        if (l04Var != null) {
            l04Var.h();
        }
    }

    public int c(int i, int i2) {
        Editable text = getText();
        if (text != null) {
            int max = Math.max(0, i);
            int min = Math.min(i2, text.length());
            if (max >= 0 && min >= 0 && max < min) {
                yod[] yodVarArr = (yod[]) text.getSpans(max, min, yod.class);
                int i3 = 0;
                for (int i4 = 0; i4 < 8; i4++) {
                    int i5 = h2[i4];
                    int i6 = max;
                    boolean z = true;
                    while (z && i6 < min) {
                        z = false;
                        for (int i7 = 0; i7 < yodVarArr.length; i7++) {
                            yod yodVar = yodVarArr[i7];
                            int i8 = yodVar.b.a;
                            if ((i8 & 512) != 0) {
                                i8 |= 256;
                            }
                            if ((i8 & i5) != 0) {
                                int spanStart = text.getSpanStart(yodVar);
                                int spanEnd = text.getSpanEnd(yodVarArr[i7]);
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

    @Override // org.telegram.ui.Components.EditTextBoldCursor, r04, android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        Layout layout;
        if (this.H == this.e2) {
            int u0 = fqd.u0(fqd.Dd, this.d2);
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
            lk4.g(e, true);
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
            v4Var.b(new s4(R.id.menu_spoiler, oo6.M0(2131744715, null)));
            v4Var.b(new s4(R.id.menu_bold, oo6.M0(2131753626, null)));
            v4Var.b(new s4(R.id.menu_italic, oo6.M0(2131748729, null)));
            v4Var.b(new s4(R.id.menu_mono, oo6.M0(2131747984, null)));
            v4Var.b(new s4(R.id.menu_strike, oo6.M0(2131743886, null)));
            v4Var.b(new s4(R.id.menu_underline, oo6.M0(2131743338, null)));
            v4Var.b(new s4(R.id.menu_link, oo6.M0(2131751667, null)));
            v4Var.b(new s4(R.id.menu_regular, oo6.M0(2131745901, null)));
            v4Var.b(new s4(R.id.menu_date, oo6.M0(2131750508, null)));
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
            lk4.g(e, true);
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
            lk4.g(e2, true);
        }
    }

    @Override // android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int i) {
        if (i == 16908322) {
            ClipData primaryClip = ((ClipboardManager) getContext().getSystemService("clipboard")).getPrimaryClip();
            if (primaryClip != null && primaryClip.getItemCount() == 1 && primaryClip.getDescription().hasMimeType("text/html")) {
                try {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(w13.a(primaryClip.getItemAt(0).getHtmlText()));
                    o24.m(spannableStringBuilder, getPaint().getFontMetricsInt(), false, null, 0);
                    ao[] aoVarArr = (ao[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ao.class);
                    if (aoVarArr != null) {
                        for (ao aoVar : aoVarArr) {
                            aoVar.applyFontMetrics(getPaint().getFontMetricsInt(), pn.f());
                        }
                    }
                    int max = Math.max(0, getSelectionStart());
                    int min = Math.min(getText().length(), getSelectionEnd());
                    fi9[] fi9VarArr = (fi9[]) getText().getSpans(max, min, fi9.class);
                    if (fi9VarArr == null || fi9VarArr.length <= 0) {
                        gi9.c(spannableStringBuilder);
                    } else {
                        fi9[] fi9VarArr2 = (fi9[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), fi9.class);
                        for (int i2 = 0; i2 < fi9VarArr2.length; i2++) {
                            spannableStringBuilder.removeSpan(fi9VarArr2[i2]);
                            spannableStringBuilder.removeSpan(fi9VarArr2[i2].a);
                        }
                    }
                    setText(getText().replace(max, min, spannableStringBuilder));
                    setSelection(spannableStringBuilder.length() + max, max + spannableStringBuilder.length());
                    return true;
                } catch (Exception e) {
                    lk4.g(e, true);
                }
            }
        } else {
            try {
                if (i == 16908321) {
                    int max2 = Math.max(0, getSelectionStart());
                    int min2 = Math.min(getText().length(), getSelectionEnd());
                    an.g(getText().subSequence(max2, min2));
                    an.X(getContext()).closeContextMenu();
                    qt4 qt4Var = this.c1;
                    if (qt4Var != null) {
                        qt4Var.finish();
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
            lk4.g(th, true);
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

    public void setDelegate(l04 l04Var) {
        this.X1 = l04Var;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public void setHintColor(int i) {
        super.setHintColor(i);
        this.W1 = i;
        invalidate();
    }

    public void setRightText(CharSequence charSequence) {
        this.S1 = new vmd(charSequence, 16.0f, getTypeface());
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.view.View
    public ActionMode startActionMode(ActionMode.Callback callback) {
        return super.startActionMode(new g04(new k04(this, callback), callback, (byte) 1));
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.view.View
    public ActionMode startActionMode(ActionMode.Callback callback, int i) {
        return super.startActionMode(new g04(new k04(this, callback), callback, (byte) 1), i);
    }

    public void F() {
    }

    public void G() {
    }

    public void H(int i, int i2) {
    }
}

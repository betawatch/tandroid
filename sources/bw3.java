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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public class bw3 extends EditTextBoldCursor implements mp4 {
    public static final int[] e2 = {1, 2, 4, 8, 16, 256, TLObject.FLAG_14, 32768};
    public String N1;
    public StaticLayout O1;
    public asb P1;
    public int Q1;
    public int R1;
    public int S1;
    public int T1;
    public zv3 U1;
    public int V1;
    public int W1;
    public boolean X1;
    public int Y1;
    public boolean Z1;
    public final hvb a2;
    public int b2;
    public qd c2;
    public boolean d2;

    public bw3(Context context, hvb hvbVar) {
        super(context);
        this.V1 = -1;
        this.W1 = -1;
        this.a2 = hvbVar;
        int v0 = lvb.v0(lvb.Jd, hvbVar);
        this.b2 = v0;
        this.E = v0;
        addTextChangedListener(new c7(this, (byte) 18));
        setClipToPadding(true);
    }

    public final void B(dub dubVar) {
        int selectionEnd;
        int i = this.V1;
        if (i < 0 || (selectionEnd = this.W1) < 0) {
            i = getSelectionStart();
            selectionEnd = getSelectionEnd();
        } else {
            this.W1 = -1;
            this.V1 = -1;
        }
        sw6.f(dubVar, i, selectionEnd, getText(), this.X1);
        if (dubVar == null) {
            Editable text = getText();
            for (zl2 zl2Var : (zl2[]) text.getSpans(i, selectionEnd, zl2.class)) {
                text.removeSpan(zl2Var);
            }
            k89[] k89VarArr = (k89[]) text.getSpans(i, selectionEnd, k89.class);
            for (int i2 = 0; i2 < k89VarArr.length; i2++) {
                text.removeSpan(k89VarArr[i2]);
                text.removeSpan(k89VarArr[i2].s);
                hl hlVar = k89VarArr[i2].w;
                if (hlVar != null) {
                    text.removeSpan(hlVar);
                }
            }
            if (k89VarArr.length > 0) {
                g(true);
            }
        }
        zv3 zv3Var = this.U1;
        if (zv3Var != null) {
            zv3Var.e();
        }
    }

    public xfc C(String str) {
        return new xfc(str, null);
    }

    public final void D() {
        int selectionEnd;
        int w0;
        int w02;
        int i = this.V1;
        if (i < 0 || (selectionEnd = this.W1) < 0) {
            i = getSelectionStart();
            selectionEnd = getSelectionEnd();
        } else {
            this.W1 = -1;
            this.V1 = -1;
        }
        Context context = getContext();
        au3 au3Var = new au3(i, selectionEnd, this);
        sc scVar = new sc((byte) 10);
        Pattern pattern = rj.a;
        if (context == null) {
            return;
        }
        byte b = 0;
        hvb hvbVar = this.a2;
        int i2 = lvb.j5;
        if (hvbVar != null) {
            w0 = hvbVar.g(i2);
            w02 = hvbVar.g(lvb.h5);
            hvbVar.g(lvb.Aj);
            hvbVar.g(lvb.Ej);
            hvbVar.g(lvb.E8);
            hvbVar.g(lvb.G8);
            hvbVar.g(lvb.i6);
            hvbVar.g(lvb.Ji);
            hvbVar.g(lvb.Fi);
            hvbVar.g(lvb.Hi);
        } else {
            w0 = lvb.w0(null, i2, false);
            w02 = lvb.w0(null, lvb.h5, false);
            lvb.w0(null, lvb.Aj, false);
            lvb.w0(null, lvb.Ej, false);
            lvb.w0(null, lvb.E8, false);
            lvb.w0(null, lvb.G8, false);
            lvb.w0(null, lvb.i6, false);
            lvb.w0(null, lvb.Ji, false);
            lvb.w0(null, lvb.Fi, false);
            lvb.w0(null, lvb.Hi, false);
        }
        int i3 = w0;
        int i4 = w02;
        ghd ghdVar = new ghd(context, hvbVar);
        ((ly0) ghdVar.a).u0 = false;
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i5 = calendar.get(1);
        pw7 pw7Var = new pw7(context, hvbVar);
        pw7Var.setTextColor(i3);
        pw7Var.setTextOffset(pl.M(10.0f));
        pw7Var.setItemCount(5);
        pw7Var.setMinValue(1);
        pw7Var.setMaxValue(31);
        pw7Var.setWrapSelectorWheel(false);
        pw7Var.setFormatter(new jg((byte) 14));
        pw7 pw7Var2 = new pw7(context, hvbVar);
        pw7Var2.setTextColor(i3);
        pw7Var2.setTextOffset(-pl.M(10.0f));
        pw7Var2.setItemCount(5);
        pw7Var2.setMinValue(0);
        pw7Var2.setMaxValue(rt7.N3);
        pw7Var2.setValue(rt7.E1);
        pw7Var2.setWrapSelectorWheel(false);
        pw7Var2.setFormatter(new eh(calendar, i5, b));
        pw7 pw7Var3 = new pw7(context, hvbVar);
        pw7Var3.setContentDescriptionCallback(new sb((byte) 1));
        pw7Var3.setWrapSelectorWheel(true);
        pw7Var3.setAllItemsCount(24);
        pw7Var3.setItemCount(5);
        pw7Var3.setTextColor(i3);
        pw7Var3.setTextOffset(pl.M(10.0f));
        pw7Var3.setMinValue(0);
        pw7Var3.setMaxValue(23);
        pw7Var3.setFormatter(new jg((byte) 15));
        pw7 pw7Var4 = new pw7(context, hvbVar);
        pw7Var4.setContentDescriptionCallback(new sb((byte) 2));
        pw7Var4.setWrapSelectorWheel(true);
        pw7Var4.setAllItemsCount(60);
        pw7Var4.setItemCount(5);
        pw7Var4.setTextColor(i3);
        pw7Var4.setTextOffset(-pl.M(10.0f));
        pw7Var4.setMinValue(0);
        pw7Var4.setMaxValue(59);
        pw7Var4.setValue(0);
        pw7Var4.setFormatter(new jg((byte) 16));
        calendar.setTimeInMillis(currentTimeMillis);
        pw7Var4.setValue(calendar.get(12));
        pw7Var3.setValue(calendar.get(11));
        pw7Var.setValue(calendar.get(5));
        pw7Var2.setValue(calendar.get(2) + rt7.E1);
        asb asbVar = new asb(ag6.a0(null, null, 2131742282, "", "").trim(), 16.0f, null);
        asbVar.o(pl.M(100.0f));
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        asbVar.a();
        asbVar.l(1);
        asbVar.m(i3);
        asb asbVar2 = new asb(":", 18.0f, null);
        asbVar2.o(pl.M(100.0f));
        asbVar2.a();
        asbVar2.l(1);
        asbVar2.a.setColor(i3);
        FrameLayout frameLayout = new FrameLayout(context);
        si siVar = new si(context, pw7Var2, pw7Var, pw7Var3, pw7Var4);
        siVar.setOrientation(1);
        frameLayout.addView(siVar, j0f.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        siVar.addView(frameLayout2, j0f.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(ag6.M0(2131746010, null));
        textView.setTextColor(i3);
        zt2.s(textView, 1, 20.0f);
        frameLayout2.addView(textView, j0f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new q8((byte) 11));
        g7 g7Var = new g7(context, asbVar2, pw7Var4);
        g7Var.setOrientation(0);
        g7Var.setWeightSum(1.0f);
        siVar.addView(g7Var, j0f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        b61 b61Var = new b61(hvbVar, context, true);
        fh fhVar = new fh(b61Var, pw7Var, pw7Var2, pw7Var3, pw7Var4);
        g7Var.addView(pw7Var, j0f.l(0.2f, 0, rt7.s4));
        g7Var.addView(pw7Var2, j0f.l(0.4f, 0, rt7.s4));
        g7Var.addView(pw7Var3, j0f.l(0.2f, 0, rt7.s4));
        g7Var.addView(pw7Var4, j0f.l(0.2f, 0, rt7.s4));
        pw7Var.setOnValueChangedListener(fhVar);
        pw7Var2.setOnValueChangedListener(fhVar);
        pw7Var3.setOnValueChangedListener(fhVar);
        pw7Var4.setOnValueChangedListener(fhVar);
        boolean[] zArr = {true};
        b61Var.setPadding(pl.M(34.0f), 0, pl.M(34.0f), 0);
        b61Var.f();
        siVar.addView(b61Var, j0f.t(-1, 48, 83, 16, 15, 16, 16));
        b61Var.setOnClickListener(new gh(zArr, pw7Var, pw7Var2, pw7Var3, pw7Var4, au3Var, new int[1], ghdVar));
        ly0 ly0Var = (ly0) ghdVar.a;
        ly0Var.N = frameLayout;
        ly0Var.show();
        ly0Var.setOnDismissListener(new h5(scVar, zArr, (byte) 4));
        ly0Var.o0(i4);
        ly0Var.G(i4);
        rj.c(b61Var, pw7Var, pw7Var2, pw7Var3, pw7Var4);
    }

    public final void E(b92 b92Var) {
        int selectionEnd;
        int i = this.V1;
        if (i < 0 || (selectionEnd = this.W1) < 0) {
            i = getSelectionStart();
            selectionEnd = getSelectionEnd();
        } else {
            this.W1 = -1;
            this.V1 = -1;
        }
        J(ag6.M0(2131751701, null), ag6.M0(2131743513, null), "http://", true, this.d2, new d01(this, i, selectionEnd, b92Var));
    }

    public final boolean I(int i) {
        int selectionEnd;
        int selectionEnd2;
        if (i == R.id.menu_regular) {
            B(null);
            return true;
        }
        if (i == R.id.menu_bold) {
            cub cubVar = new cub();
            cubVar.a |= 1;
            B(new dub(cubVar, 0));
            return true;
        }
        byte b = 2;
        if (i == R.id.menu_italic) {
            cub cubVar2 = new cub();
            cubVar2.a |= 2;
            B(new dub(cubVar2, 0));
            return true;
        }
        if (i == R.id.menu_mono) {
            cub cubVar3 = new cub();
            cubVar3.a |= 4;
            B(new dub(cubVar3, 0));
            return true;
        }
        if (i == R.id.menu_link) {
            E(null);
            return true;
        }
        if (i == R.id.menu_strike) {
            cub cubVar4 = new cub();
            cubVar4.a |= 8;
            B(new dub(cubVar4, 0));
            return true;
        }
        if (i == R.id.menu_underline) {
            cub cubVar5 = new cub();
            cubVar5.a |= 16;
            B(new dub(cubVar5, 0));
            return true;
        }
        if (i == R.id.menu_spoiler) {
            cub cubVar6 = new cub();
            cubVar6.a |= 256;
            B(new dub(cubVar6, 0));
            h();
            return true;
        }
        if (i == R.id.menu_quote) {
            int i2 = this.V1;
            if (i2 < 0 || (selectionEnd2 = this.W1) < 0) {
                i2 = getSelectionStart();
                selectionEnd2 = getSelectionEnd();
            } else {
                this.W1 = -1;
                this.V1 = -1;
            }
            int e = k89.e(getText(), i2, selectionEnd2, false);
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
        int i3 = this.V1;
        if (i3 < 0 || (selectionEnd = this.W1) < 0) {
            i3 = getSelectionStart();
            selectionEnd = getSelectionEnd();
        } else {
            this.W1 = -1;
            this.V1 = -1;
        }
        CharSequence subSequence = getText().subSequence(i3, selectionEnd);
        e S = LaunchActivity.S();
        Context context = getContext();
        hvb resourceProvider = S != null ? S.getResourceProvider() : null;
        nbc nbcVar = new nbc(context, null, false, false, 2, resourceProvider);
        hvb hvbVar = resourceProvider;
        nbcVar.X1 = 1;
        nbcVar.Y1 = new String[]{"formal", "neutral", "casual"};
        nbcVar.Z1 = new String[]{"Formal", "Neutral", "Casual"};
        nbcVar.b2 = true;
        nbcVar.c2 = -1;
        ImageView imageView = new ImageView(context);
        nbcVar.O1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        int i4 = lvb.G6;
        jwb.s(imageView, i4, hvbVar, PorterDuff.Mode.SRC_ATOP);
        fg0 f0 = lvb.f0(lvb.p1(0.1f, lvb.v0(i4, nbcVar.H0)), 1, -1);
        fwb K = jwb.K(0.1f, i4);
        imageView.setBackground(f0);
        jwb.j(imageView, f0, null, K, hvbVar);
        nbcVar.k1.addView(imageView, j0f.d(54, 54.0f, 85, 0.0f, 0.0f, 8.0f, 0.0f));
        x6f.b(imageView, 0.1f, 1.5f);
        imageView.setOnClickListener(new fbc(nbcVar, b));
        String C0 = dbc.C0();
        nbcVar.W1 = C0;
        if (C0 == null) {
            nbcVar.W1 = ncc.j();
        }
        nbcVar.B1 = false;
        nbcVar.A1 = pl.M(12.0f);
        int i5 = lvb.a7;
        nbcVar.o0(lvb.v0(i5, nbcVar.H0));
        FrameLayout frameLayout = new FrameLayout(context);
        nbcVar.P1 = frameLayout;
        frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{lvb.p1(0.0f, lvb.v0(i5, nbcVar.H0)), lvb.v0(i5, nbcVar.H0), lvb.v0(i5, nbcVar.H0)}));
        b61 b61Var = new b61(hvbVar, context, true);
        b61Var.setRoundRadius(24);
        nbcVar.Q1 = b61Var;
        b61Var.setText(ag6.M0(2131747505, null));
        FrameLayout.LayoutParams d = j0f.d(-1, 48.0f, rt7.D1, 12.0f, 6.0f, 12.0f, 12.0f);
        int i6 = d.leftMargin;
        int i7 = nbcVar.s0;
        d.leftMargin = i6 + i7;
        d.rightMargin += i7;
        frameLayout.addView(b61Var, d);
        nbcVar.b.addView(frameLayout, j0f.e(-1, -2, 80));
        int i8 = nbcVar.s0;
        int M = pl.M(66.0f);
        td9 td9Var = nbcVar.j1;
        td9Var.setPadding(i8, 0, i8, M);
        td9Var.setClipToPadding(false);
        td9Var.x1();
        td9Var.setOnItemClickListener(new l0(nbcVar, hvbVar, (byte) 23));
        yd3 yd3Var = new yd3();
        yd3Var.m = false;
        yd3Var.C = false;
        yd3Var.o(j63.h);
        yd3Var.n(350L);
        td9Var.setItemAnimator(yd3Var);
        nbcVar.a2.O(false);
        nbcVar.R1 = subSequence;
        a0f.b(subSequence.toString(), new t0c(nbcVar, (byte) 2), new xob((byte) 25), false);
        nbcVar.U1 = new wv3(this, i3, selectionEnd);
        nbcVar.show();
        setSelection(i3, selectionEnd);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r9v0, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    public final void J(String str, String str2, String str3, boolean z, boolean z2, aw3 aw3Var) {
        CharSequence charSequence;
        hvb hvbVar = this.a2;
        final byte b = 0;
        ?? vdVar = z2 ? new vd(0, hvbVar, getContext()) : new AlertDialog$Builder(0, hvbVar, getContext());
        qd qdVar = vdVar.a;
        qdVar.S = str;
        ?? frameLayout = new FrameLayout(getContext());
        final wt0 wt0Var = new wt0(getContext(), (byte) 3);
        String str4 = str3 == null ? "" : str3;
        final byte b2 = 1;
        wt0Var.setTextSize(1, 18.0f);
        wt0Var.setText(str4);
        jwb.X(wt0Var, lvb.j5, hvbVar);
        wt0Var.setHintText(str2);
        jwb.l(wt0Var, 35, lvb.L6, hvbVar);
        wt0Var.setSingleLine(true);
        wt0Var.setFocusable(true);
        wt0Var.setTransformHintToHeader(true);
        jwb.F(wt0Var, lvb.k6, lvb.l6, lvb.p7, hvbVar);
        wt0Var.setImeOptions(6);
        wt0Var.setBackgroundDrawable(null);
        wt0Var.requestFocus();
        wt0Var.setPadding(0, 0, 0, 0);
        jwb.C(wt0Var, lvb.lg, hvbVar);
        jwb.l(wt0Var, 36, lvb.mg, hvbVar);
        frameLayout.addView(wt0Var, j0f.e(-1, -1, rt7.D1));
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 12.0f);
        textView.setTypeface(pl.o());
        textView.setText(ag6.M0(2131747109, null));
        textView.setPadding(pl.M(10.0f), 0, pl.M(10.0f), 0);
        textView.setGravity(17);
        int i = lvb.o6;
        int v0 = lvb.v0(i, hvbVar);
        jwb.X(textView, i, hvbVar);
        int M = pl.M(6.0f);
        int p1 = lvb.p1(0.12f, v0);
        int p12 = lvb.p1(0.15f, v0);
        fg0 i0 = lvb.i0(M, M, M, M, p1, p12, p12);
        fwb K = jwb.K(0.12f, i);
        fwb K2 = jwb.K(0.15f, i);
        textView.setBackground(i0);
        jwb.j(textView, i0, K, K2, hvbVar);
        x6f.b(textView, 0.1f, 1.5f);
        frameLayout.addView(textView, j0f.d(-2, 26.0f, 21, 0.0f, 0.0f, 24.0f, 3.0f));
        textView.setVisibility(z ? 0 : 8);
        kf7 kf7Var = new kf7((Object) this, z, (Object) wt0Var, (Object) str4, (Object) textView, (byte) 10);
        textView.setOnClickListener(new c0(this, wt0Var, kf7Var, (byte) 27));
        byte b3 = 19;
        wt0Var.addTextChangedListener(new c7(kf7Var, b3));
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
        if (z && TextUtils.equals(str4, "http://") && clipboardManager != null && clipboardManager.hasPrimaryClip()) {
            try {
                charSequence = clipboardManager.getPrimaryClip().getItemAt(0).coerceToText(getContext());
            } catch (Exception e) {
                ef4.g(e, true);
                charSequence = null;
            }
            if (charSequence != null) {
                wt0Var.setText(charSequence);
                wt0Var.setSelection(0, wt0Var.getText().length());
            }
        }
        kf7Var.run();
        vdVar.n(frameLayout);
        vdVar.j(ag6.M0(2131747505, null), new e92((Object) aw3Var, (Object) wt0Var, (byte) 28));
        vdVar.g(ag6.M0(2131752562, null), null);
        if (z2) {
            this.c2 = qdVar;
            qdVar.setOnDismissListener(new o1(this, b3));
            this.c2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: xv3
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b4 = b;
                    wt0 wt0Var2 = wt0Var;
                    switch (b4) {
                        case 0:
                            wt0Var2.requestFocus();
                            pl.G3(wt0Var2);
                            break;
                        default:
                            wt0Var2.requestFocus();
                            pl.G3(wt0Var2);
                            break;
                    }
                }
            });
            this.c2.q(250L);
        } else {
            vdVar.o().setOnShowListener(new DialogInterface.OnShowListener() { // from class: xv3
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b4 = b2;
                    wt0 wt0Var2 = wt0Var;
                    switch (b4) {
                        case 0:
                            wt0Var2.requestFocus();
                            pl.G3(wt0Var2);
                            break;
                        default:
                            wt0Var2.requestFocus();
                            pl.G3(wt0Var2);
                            break;
                    }
                }
            });
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) wt0Var.getLayoutParams();
        if (marginLayoutParams != null) {
            if (marginLayoutParams instanceof FrameLayout.LayoutParams) {
                ((FrameLayout.LayoutParams) marginLayoutParams).gravity = 1;
            }
            int M2 = pl.M(24.0f);
            marginLayoutParams.leftMargin = M2;
            marginLayoutParams.rightMargin = M2;
            marginLayoutParams.height = pl.M(36.0f);
            wt0Var.setLayoutParams(marginLayoutParams);
        }
        wt0Var.setSelection(0, wt0Var.getText().length());
    }

    @Override // mp4
    public void a(int i, int i2, int i3) {
        int min;
        Editable text = getText();
        if (text == null || i2 < 0 || i3 < 0 || i2 >= i3 || i2 >= (min = Math.min(i3, text.length()))) {
            return;
        }
        cub cubVar = new cub();
        cubVar.a = i;
        sw6.f(new dub(cubVar, 0), i2, min, text, true);
        if ((i & 256) != 0) {
            h();
        }
        zv3 zv3Var = this.U1;
        if (zv3Var != null) {
            zv3Var.e();
        }
    }

    @Override // mp4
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
        for (dub dubVar : (dub[]) text.getSpans(i2, min, dub.class)) {
            cub cubVar = dubVar.b;
            int i5 = cubVar.a;
            if ((i5 & i) != 0) {
                int spanStart = text.getSpanStart(dubVar);
                int spanEnd = text.getSpanEnd(dubVar);
                text.removeSpan(dubVar);
                if (spanStart < i2) {
                    text.setSpan(new dub(new cub(cubVar), 0), spanStart, i2, 33);
                }
                if (spanEnd > min) {
                    text.setSpan(new dub(new cub(cubVar), 0), min, spanEnd, 33);
                }
                int max = Math.max(spanStart, i2);
                int min2 = Math.min(spanEnd, min);
                int i6 = i5 & (~i);
                if (i6 != 0 && max < min2) {
                    cub cubVar2 = new cub(cubVar);
                    cubVar2.a = i6;
                    text.setSpan(new dub(cubVar2, 0), max, min2, 33);
                }
            }
        }
        if (i4 != 0) {
            h();
        }
        zv3 zv3Var = this.U1;
        if (zv3Var != null) {
            zv3Var.e();
        }
    }

    @Override // mp4
    public int c(int i, int i2) {
        Editable text = getText();
        if (text != null) {
            int max = Math.max(0, i);
            int min = Math.min(i2, text.length());
            if (max >= 0 && min >= 0 && max < min) {
                dub[] dubVarArr = (dub[]) text.getSpans(max, min, dub.class);
                int i3 = 0;
                for (int i4 = 0; i4 < 8; i4++) {
                    int i5 = e2[i4];
                    int i6 = max;
                    boolean z = true;
                    while (z && i6 < min) {
                        z = false;
                        for (int i7 = 0; i7 < dubVarArr.length; i7++) {
                            dub dubVar = dubVarArr[i7];
                            int i8 = dubVar.b.a;
                            if ((i8 & 512) != 0) {
                                i8 |= 256;
                            }
                            if ((i8 & i5) != 0) {
                                int spanStart = text.getSpanStart(dubVar);
                                int spanEnd = text.getSpanEnd(dubVarArr[i7]);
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
        return this.X1;
    }

    public String getCaption() {
        return this.N1;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, fw3, android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        Layout layout;
        if (this.E == this.b2) {
            int v0 = lvb.v0(lvb.Jd, this.a2);
            this.b2 = v0;
            this.E = v0;
        }
        canvas.save();
        canvas.translate(0.0f, this.P);
        super.onDraw(canvas);
        try {
            if (this.O1 != null && this.Q1 == length()) {
                TextPaint paint = getPaint();
                int color = getPaint().getColor();
                paint.setColor(this.T1);
                canvas.save();
                canvas.translate(this.R1, this.S1);
                this.O1.draw(canvas);
                canvas.restore();
                paint.setColor(color);
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
        if (this.P1 == null || length() == 0 || (layout = getLayout()) == null || layout.getLineCount() <= 0) {
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            this.P1.c(layout.getLineRight(0), (getHeight() / 2.0f) + pl.M(1.0f), 1.0f, this.T1, canvas2);
        }
        canvas2.restore();
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        v4 v4Var = new v4(accessibilityNodeInfo);
        if (!TextUtils.isEmpty(this.N1)) {
            v4Var.l(this.N1);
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
            v4Var.b(new s4(R.id.menu_spoiler, ag6.M0(2131744860, null)));
            v4Var.b(new s4(R.id.menu_bold, ag6.M0(2131753656, null)));
            v4Var.b(new s4(R.id.menu_italic, ag6.M0(2131748833, null)));
            v4Var.b(new s4(R.id.menu_mono, ag6.M0(2131748093, null)));
            v4Var.b(new s4(R.id.menu_strike, ag6.M0(2131744031, null)));
            v4Var.b(new s4(R.id.menu_underline, ag6.M0(2131743485, null)));
            v4Var.b(new s4(R.id.menu_link, ag6.M0(2131751701, null)));
            v4Var.b(new s4(R.id.menu_regular, ag6.M0(2131746011, null)));
            v4Var.b(new s4(R.id.menu_date, ag6.M0(2131750542, null)));
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        int indexOf;
        try {
            this.Z1 = getMeasuredWidth() == 0 && getMeasuredHeight() == 0;
            super.onMeasure(i, i2);
            if (this.Z1) {
                this.Y1 = getLineCount();
            }
            this.Z1 = false;
        } catch (Exception e) {
            setMeasuredDimension(View.MeasureSpec.getSize(i), pl.M(51.0f));
            ef4.g(e, true);
        }
        this.O1 = null;
        String str = this.N1;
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
        this.Q1 = subSequence.length();
        int i3 = measuredWidth - ceil;
        CharSequence ellipsize = TextUtils.ellipsize(this.N1, paint, i3, TextUtils.TruncateAt.END);
        this.R1 = ceil;
        try {
            StaticLayout staticLayout = new StaticLayout(ellipsize, getPaint(), i3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.O1 = staticLayout;
            if (staticLayout.getLineCount() > 0) {
                this.R1 = (int) (this.R1 + (-this.O1.getLineLeft(0)));
            }
            this.S1 = ((getMeasuredHeight() - this.O1.getLineBottom(0)) / 2) + pl.M(0.5f);
        } catch (Exception e3) {
            ef4.g(e3, true);
        }
    }

    @Override // android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int i) {
        if (i == 16908322) {
            ClipData primaryClip = ((ClipboardManager) getContext().getSystemService("clipboard")).getPrimaryClip();
            if (primaryClip != null && primaryClip.getItemCount() == 1 && primaryClip.getDescription().hasMimeType("text/html")) {
                try {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ez2.a(primaryClip.getItemAt(0).getHtmlText()));
                    ux3.m(spannableStringBuilder, getPaint().getFontMetricsInt(), false, null, 0);
                    pm[] pmVarArr = (pm[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), pm.class);
                    if (pmVarArr != null) {
                        for (pm pmVar : pmVarArr) {
                            pmVar.applyFontMetrics(getPaint().getFontMetricsInt(), em.f());
                        }
                    }
                    int max = Math.max(0, getSelectionStart());
                    int min = Math.min(getText().length(), getSelectionEnd());
                    j89[] j89VarArr = (j89[]) getText().getSpans(max, min, j89.class);
                    if (j89VarArr == null || j89VarArr.length <= 0) {
                        k89.c(spannableStringBuilder);
                    } else {
                        j89[] j89VarArr2 = (j89[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), j89.class);
                        for (int i2 = 0; i2 < j89VarArr2.length; i2++) {
                            spannableStringBuilder.removeSpan(j89VarArr2[i2]);
                            spannableStringBuilder.removeSpan(j89VarArr2[i2].a);
                        }
                    }
                    setText(getText().replace(max, min, spannableStringBuilder));
                    setSelection(spannableStringBuilder.length() + max, max + spannableStringBuilder.length());
                    return true;
                } catch (Exception e) {
                    ef4.g(e, true);
                }
            }
        } else {
            try {
                if (i == 16908321) {
                    int max2 = Math.max(0, getSelectionStart());
                    int min2 = Math.min(getText().length(), getSelectionEnd());
                    pl.g(getText().subSequence(max2, min2));
                    pl.X(getContext()).closeContextMenu();
                    eo4 eo4Var = this.Z0;
                    if (eo4Var != null) {
                        eo4Var.finish();
                    }
                    setSelection(max2, min2);
                    return true;
                }
                if (i == 16908320) {
                    int max3 = Math.max(0, getSelectionStart());
                    int min3 = Math.min(getText().length(), getSelectionEnd());
                    pl.g(getText().subSequence(max3, min3));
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
            ef4.g(th, true);
        }
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        return I(i) || super.performAccessibilityAction(i, bundle);
    }

    public void setAllowTextEntitiesIntersection(boolean z) {
        this.X1 = z;
    }

    public void setCaption(String str) {
        String str2 = this.N1;
        if ((str2 == null || str2.length() == 0) && (str == null || str.length() == 0)) {
            return;
        }
        String str3 = this.N1;
        if (str3 == null || !str3.equals(str)) {
            this.N1 = str;
            if (str != null) {
                this.N1 = str.replace('\n', ' ');
            }
            requestLayout();
        }
    }

    public void setDelegate(zv3 zv3Var) {
        this.U1 = zv3Var;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public void setHintColor(int i) {
        super.setHintColor(i);
        this.T1 = i;
        invalidate();
    }

    public void setRightText(CharSequence charSequence) {
        this.P1 = new asb(charSequence, 16.0f, getTypeface());
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.view.View
    public ActionMode startActionMode(ActionMode.Callback callback) {
        return super.startActionMode(new vv3(new yv3(this, callback), callback, (byte) 1));
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.view.View
    public ActionMode startActionMode(ActionMode.Callback callback, int i) {
        return super.startActionMode(new vv3(new yv3(this, callback), callback, (byte) 1), i);
    }

    public void F() {
    }

    public void G() {
    }

    public void H(int i, int i2) {
    }
}

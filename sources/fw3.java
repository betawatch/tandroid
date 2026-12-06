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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class fw3 extends EditTextBoldCursor implements op4 {
    public static final int[] e2 = {1, 2, 4, 8, 16, 256, TLObject.FLAG_14, 32768};
    public String N1;
    public StaticLayout O1;
    public hsb P1;
    public int Q1;
    public int R1;
    public int S1;
    public int T1;
    public dw3 U1;
    public int V1;
    public int W1;
    public boolean X1;
    public int Y1;
    public boolean Z1;
    public final nvb a2;
    public int b2;
    public wd c2;
    public boolean d2;

    public fw3(Context context, nvb nvbVar) {
        super(context);
        this.V1 = -1;
        this.W1 = -1;
        this.a2 = nvbVar;
        int w0 = svb.w0(svb.Jd, nvbVar);
        this.b2 = w0;
        this.E = w0;
        addTextChangedListener(new d7(this, (byte) 18));
        setClipToPadding(true);
    }

    public final void B(kub kubVar) {
        int selectionEnd;
        int i = this.V1;
        if (i < 0 || (selectionEnd = this.W1) < 0) {
            i = getSelectionStart();
            selectionEnd = getSelectionEnd();
        } else {
            this.W1 = -1;
            this.V1 = -1;
        }
        yw6.f(kubVar, i, selectionEnd, getText(), this.X1);
        if (kubVar == null) {
            Editable text = getText();
            for (em2 em2Var : (em2[]) text.getSpans(i, selectionEnd, em2.class)) {
                text.removeSpan(em2Var);
            }
            t89[] t89VarArr = (t89[]) text.getSpans(i, selectionEnd, t89.class);
            for (int i2 = 0; i2 < t89VarArr.length; i2++) {
                text.removeSpan(t89VarArr[i2]);
                text.removeSpan(t89VarArr[i2].s);
                ml mlVar = t89VarArr[i2].w;
                if (mlVar != null) {
                    text.removeSpan(mlVar);
                }
            }
            if (t89VarArr.length > 0) {
                g(true);
            }
        }
        dw3 dw3Var = this.U1;
        if (dw3Var != null) {
            dw3Var.n();
        }
    }

    public egc C(String str) {
        return new egc(str, null);
    }

    public final void D() {
        int selectionEnd;
        int x0;
        int x02;
        int i = this.V1;
        if (i < 0 || (selectionEnd = this.W1) < 0) {
            i = getSelectionStart();
            selectionEnd = getSelectionEnd();
        } else {
            this.W1 = -1;
            this.V1 = -1;
        }
        Context context = getContext();
        eu3 eu3Var = new eu3(i, selectionEnd, this);
        uc ucVar = new uc((byte) 10);
        Pattern pattern = xj.a;
        if (context == null) {
            return;
        }
        byte b = 0;
        nvb nvbVar = this.a2;
        int i2 = svb.j5;
        if (nvbVar != null) {
            x0 = nvbVar.g(i2);
            x02 = nvbVar.g(svb.h5);
            nvbVar.g(svb.yj);
            nvbVar.g(svb.Cj);
            nvbVar.g(svb.E8);
            nvbVar.g(svb.G8);
            nvbVar.g(svb.i6);
            nvbVar.g(svb.Hi);
            nvbVar.g(svb.Di);
            nvbVar.g(svb.Fi);
        } else {
            x0 = svb.x0(null, i2, false);
            x02 = svb.x0(null, svb.h5, false);
            svb.x0(null, svb.yj, false);
            svb.x0(null, svb.Cj, false);
            svb.x0(null, svb.E8, false);
            svb.x0(null, svb.G8, false);
            svb.x0(null, svb.i6, false);
            svb.x0(null, svb.Hi, false);
            svb.x0(null, svb.Di, false);
            svb.x0(null, svb.Fi, false);
        }
        int i3 = x0;
        int i4 = x02;
        in6 in6Var = new in6(context, nvbVar);
        ((qy0) in6Var.a).u0 = false;
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i5 = calendar.get(1);
        ww7 ww7Var = new ww7(context, nvbVar);
        ww7Var.setTextColor(i3);
        ww7Var.setTextOffset(ul.M(10.0f));
        ww7Var.setItemCount(5);
        ww7Var.setMinValue(1);
        ww7Var.setMaxValue(31);
        ww7Var.setWrapSelectorWheel(false);
        ww7Var.setFormatter(new pg((byte) 14));
        ww7 ww7Var2 = new ww7(context, nvbVar);
        ww7Var2.setTextColor(i3);
        ww7Var2.setTextOffset(-ul.M(10.0f));
        ww7Var2.setItemCount(5);
        ww7Var2.setMinValue(0);
        ww7Var2.setMaxValue(yt7.N3);
        ww7Var2.setValue(yt7.E1);
        ww7Var2.setWrapSelectorWheel(false);
        ww7Var2.setFormatter(new kh(calendar, i5, b));
        ww7 ww7Var3 = new ww7(context, nvbVar);
        ww7Var3.setContentDescriptionCallback(new ub((byte) 1));
        ww7Var3.setWrapSelectorWheel(true);
        ww7Var3.setAllItemsCount(24);
        ww7Var3.setItemCount(5);
        ww7Var3.setTextColor(i3);
        ww7Var3.setTextOffset(ul.M(10.0f));
        ww7Var3.setMinValue(0);
        ww7Var3.setMaxValue(23);
        ww7Var3.setFormatter(new pg((byte) 15));
        ww7 ww7Var4 = new ww7(context, nvbVar);
        ww7Var4.setContentDescriptionCallback(new ub((byte) 2));
        ww7Var4.setWrapSelectorWheel(true);
        ww7Var4.setAllItemsCount(60);
        ww7Var4.setItemCount(5);
        ww7Var4.setTextColor(i3);
        ww7Var4.setTextOffset(-ul.M(10.0f));
        ww7Var4.setMinValue(0);
        ww7Var4.setMaxValue(59);
        ww7Var4.setValue(0);
        ww7Var4.setFormatter(new pg((byte) 16));
        calendar.setTimeInMillis(currentTimeMillis);
        ww7Var4.setValue(calendar.get(12));
        ww7Var3.setValue(calendar.get(11));
        ww7Var.setValue(calendar.get(5));
        ww7Var2.setValue(calendar.get(2) + yt7.E1);
        hsb hsbVar = new hsb(fg6.a0(null, null, 2131742283, "", "").trim(), 16.0f, null);
        hsbVar.o(ul.M(100.0f));
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        hsbVar.a();
        hsbVar.l(1);
        hsbVar.m(i3);
        hsb hsbVar2 = new hsb(":", 18.0f, null);
        hsbVar2.o(ul.M(100.0f));
        hsbVar2.a();
        hsbVar2.l(1);
        hsbVar2.a.setColor(i3);
        FrameLayout frameLayout = new FrameLayout(context);
        yi yiVar = new yi(context, ww7Var2, ww7Var, ww7Var3, ww7Var4);
        yiVar.setOrientation(1);
        frameLayout.addView(yiVar, n0f.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        yiVar.addView(frameLayout2, n0f.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(fg6.M0(2131746011, null));
        textView.setTextColor(i3);
        gu2.s(textView, 1, 20.0f);
        frameLayout2.addView(textView, n0f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new r8((byte) 11));
        h7 h7Var = new h7(context, hsbVar2, ww7Var4);
        h7Var.setOrientation(0);
        h7Var.setWeightSum(1.0f);
        yiVar.addView(h7Var, n0f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        g61 g61Var = new g61(nvbVar, context, true);
        lh lhVar = new lh(g61Var, ww7Var, ww7Var2, ww7Var3, ww7Var4);
        h7Var.addView(ww7Var, n0f.l(0.2f, 0, yt7.s4));
        h7Var.addView(ww7Var2, n0f.l(0.4f, 0, yt7.s4));
        h7Var.addView(ww7Var3, n0f.l(0.2f, 0, yt7.s4));
        h7Var.addView(ww7Var4, n0f.l(0.2f, 0, yt7.s4));
        ww7Var.setOnValueChangedListener(lhVar);
        ww7Var2.setOnValueChangedListener(lhVar);
        ww7Var3.setOnValueChangedListener(lhVar);
        ww7Var4.setOnValueChangedListener(lhVar);
        boolean[] zArr = {true};
        g61Var.setPadding(ul.M(34.0f), 0, ul.M(34.0f), 0);
        g61Var.f();
        yiVar.addView(g61Var, n0f.t(-1, 48, 83, 16, 15, 16, 16));
        g61Var.setOnClickListener(new mh(zArr, ww7Var, ww7Var2, ww7Var3, ww7Var4, eu3Var, new int[1], in6Var));
        qy0 qy0Var = (qy0) in6Var.a;
        qy0Var.N = frameLayout;
        qy0Var.show();
        qy0Var.setOnDismissListener(new h5(ucVar, zArr, (byte) 4));
        qy0Var.o0(i4);
        qy0Var.G(i4);
        xj.c(g61Var, ww7Var, ww7Var2, ww7Var3, ww7Var4);
    }

    public final void E(g92 g92Var) {
        int selectionEnd;
        int i = this.V1;
        if (i < 0 || (selectionEnd = this.W1) < 0) {
            i = getSelectionStart();
            selectionEnd = getSelectionEnd();
        } else {
            this.W1 = -1;
            this.V1 = -1;
        }
        J(fg6.M0(2131751702, null), fg6.M0(2131743514, null), "http://", true, this.d2, new i01(this, i, selectionEnd, g92Var));
    }

    public final boolean I(int i) {
        int selectionEnd;
        int selectionEnd2;
        if (i == R.id.menu_regular) {
            B(null);
            return true;
        }
        if (i == R.id.menu_bold) {
            jub jubVar = new jub();
            jubVar.a |= 1;
            B(new kub(jubVar, 0));
            return true;
        }
        byte b = 2;
        if (i == R.id.menu_italic) {
            jub jubVar2 = new jub();
            jubVar2.a |= 2;
            B(new kub(jubVar2, 0));
            return true;
        }
        if (i == R.id.menu_mono) {
            jub jubVar3 = new jub();
            jubVar3.a |= 4;
            B(new kub(jubVar3, 0));
            return true;
        }
        if (i == R.id.menu_link) {
            E(null);
            return true;
        }
        if (i == R.id.menu_strike) {
            jub jubVar4 = new jub();
            jubVar4.a |= 8;
            B(new kub(jubVar4, 0));
            return true;
        }
        if (i == R.id.menu_underline) {
            jub jubVar5 = new jub();
            jubVar5.a |= 16;
            B(new kub(jubVar5, 0));
            return true;
        }
        if (i == R.id.menu_spoiler) {
            jub jubVar6 = new jub();
            jubVar6.a |= 256;
            B(new kub(jubVar6, 0));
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
            int e = t89.e(getText(), i2, selectionEnd2, false);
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
        nvb resourceProvider = S != null ? S.getResourceProvider() : null;
        tbc tbcVar = new tbc(context, null, false, false, 2, resourceProvider);
        nvb nvbVar = resourceProvider;
        tbcVar.X1 = 1;
        tbcVar.Y1 = new String[]{"formal", "neutral", "casual"};
        tbcVar.Z1 = new String[]{"Formal", "Neutral", "Casual"};
        tbcVar.b2 = true;
        tbcVar.c2 = -1;
        ImageView imageView = new ImageView(context);
        tbcVar.O1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        int i4 = svb.G6;
        qwb.s(imageView, i4, nvbVar, PorterDuff.Mode.SRC_ATOP);
        kg0 f0 = svb.f0(svb.r1(0.1f, svb.w0(i4, tbcVar.H0)), 1, -1);
        mwb K = qwb.K(0.1f, i4);
        imageView.setBackground(f0);
        qwb.j(imageView, f0, null, K, nvbVar);
        tbcVar.k1.addView(imageView, n0f.d(54, 54.0f, 85, 0.0f, 0.0f, 8.0f, 0.0f));
        b7f.b(imageView, 0.1f, 1.5f);
        imageView.setOnClickListener(new lbc(tbcVar, b));
        String C0 = jbc.C0();
        tbcVar.W1 = C0;
        if (C0 == null) {
            tbcVar.W1 = tcc.j();
        }
        tbcVar.B1 = false;
        tbcVar.A1 = ul.M(12.0f);
        int i5 = svb.a7;
        tbcVar.o0(svb.w0(i5, tbcVar.H0));
        FrameLayout frameLayout = new FrameLayout(context);
        tbcVar.P1 = frameLayout;
        frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{svb.r1(0.0f, svb.w0(i5, tbcVar.H0)), svb.w0(i5, tbcVar.H0), svb.w0(i5, tbcVar.H0)}));
        g61 g61Var = new g61(nvbVar, context, true);
        g61Var.setRoundRadius(24);
        tbcVar.Q1 = g61Var;
        g61Var.setText(fg6.M0(2131747506, null));
        FrameLayout.LayoutParams d = n0f.d(-1, 48.0f, yt7.D1, 12.0f, 6.0f, 12.0f, 12.0f);
        int i6 = d.leftMargin;
        int i7 = tbcVar.s0;
        d.leftMargin = i6 + i7;
        d.rightMargin += i7;
        frameLayout.addView(g61Var, d);
        tbcVar.b.addView(frameLayout, n0f.e(-1, -2, 80));
        int i8 = tbcVar.s0;
        int M = ul.M(66.0f);
        ce9 ce9Var = tbcVar.j1;
        ce9Var.setPadding(i8, 0, i8, M);
        ce9Var.setClipToPadding(false);
        ce9Var.y1();
        ce9Var.setOnItemClickListener(new l0(tbcVar, nvbVar, (byte) 23));
        ee3 ee3Var = new ee3();
        ee3Var.m = false;
        ee3Var.C = false;
        ee3Var.o(n63.h);
        ee3Var.n(350L);
        ce9Var.setItemAnimator(ee3Var);
        tbcVar.a2.O(false);
        tbcVar.R1 = subSequence;
        e0f.b(subSequence.toString(), new a1c(tbcVar, (byte) 2), new fpb((byte) 24), false);
        tbcVar.U1 = new aw3(this, i3, selectionEnd);
        tbcVar.show();
        setSelection(i3, selectionEnd);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r9v0, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    public final void J(String str, String str2, String str3, boolean z, boolean z2, ew3 ew3Var) {
        CharSequence charSequence;
        nvb nvbVar = this.a2;
        final byte b = 0;
        ?? beVar = z2 ? new be(0, nvbVar, getContext()) : new AlertDialog$Builder(0, nvbVar, getContext());
        wd wdVar = beVar.a;
        wdVar.S = str;
        ?? frameLayout = new FrameLayout(getContext());
        final bu0 bu0Var = new bu0(getContext(), (byte) 3);
        String str4 = str3 == null ? "" : str3;
        final byte b2 = 1;
        bu0Var.setTextSize(1, 18.0f);
        bu0Var.setText(str4);
        qwb.X(bu0Var, svb.j5, nvbVar);
        bu0Var.setHintText(str2);
        qwb.l(bu0Var, 35, svb.L6, nvbVar);
        bu0Var.setSingleLine(true);
        bu0Var.setFocusable(true);
        bu0Var.setTransformHintToHeader(true);
        qwb.F(bu0Var, svb.k6, svb.l6, svb.p7, nvbVar);
        bu0Var.setImeOptions(6);
        bu0Var.setBackgroundDrawable(null);
        bu0Var.requestFocus();
        bu0Var.setPadding(0, 0, 0, 0);
        qwb.C(bu0Var, svb.lg, nvbVar);
        qwb.l(bu0Var, 36, svb.mg, nvbVar);
        frameLayout.addView(bu0Var, n0f.e(-1, -1, yt7.D1));
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 12.0f);
        textView.setTypeface(ul.o());
        textView.setText(fg6.M0(2131747110, null));
        textView.setPadding(ul.M(10.0f), 0, ul.M(10.0f), 0);
        textView.setGravity(17);
        int i = svb.o6;
        int w0 = svb.w0(i, nvbVar);
        qwb.X(textView, i, nvbVar);
        int M = ul.M(6.0f);
        int r1 = svb.r1(0.12f, w0);
        int r12 = svb.r1(0.15f, w0);
        kg0 i0 = svb.i0(M, M, M, M, r1, r12, r12);
        mwb K = qwb.K(0.12f, i);
        mwb K2 = qwb.K(0.15f, i);
        textView.setBackground(i0);
        qwb.j(textView, i0, K, K2, nvbVar);
        b7f.b(textView, 0.1f, 1.5f);
        frameLayout.addView(textView, n0f.d(-2, 26.0f, 21, 0.0f, 0.0f, 24.0f, 3.0f));
        textView.setVisibility(z ? 0 : 8);
        pf7 pf7Var = new pf7((Object) this, z, (Object) bu0Var, (Object) str4, (Object) textView, (byte) 10);
        textView.setOnClickListener(new c0(this, bu0Var, pf7Var, (byte) 27));
        byte b3 = 19;
        bu0Var.addTextChangedListener(new d7(pf7Var, b3));
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
        if (z && TextUtils.equals(str4, "http://") && clipboardManager != null && clipboardManager.hasPrimaryClip()) {
            try {
                charSequence = clipboardManager.getPrimaryClip().getItemAt(0).coerceToText(getContext());
            } catch (Exception e) {
                if4.g(e, true);
                charSequence = null;
            }
            if (charSequence != null) {
                bu0Var.setText(charSequence);
                bu0Var.setSelection(0, bu0Var.getText().length());
            }
        }
        pf7Var.run();
        beVar.n(frameLayout);
        beVar.j(fg6.M0(2131747506, null), new j92((Object) ew3Var, (Object) bu0Var, (byte) 28));
        beVar.g(fg6.M0(2131752563, null), null);
        if (z2) {
            this.c2 = wdVar;
            wdVar.setOnDismissListener(new o1(this, b3));
            this.c2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: bw3
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b4 = b;
                    bu0 bu0Var2 = bu0Var;
                    switch (b4) {
                        case 0:
                            bu0Var2.requestFocus();
                            ul.G3(bu0Var2);
                            break;
                        default:
                            bu0Var2.requestFocus();
                            ul.G3(bu0Var2);
                            break;
                    }
                }
            });
            this.c2.t(250L);
        } else {
            beVar.o().setOnShowListener(new DialogInterface.OnShowListener() { // from class: bw3
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b4 = b2;
                    bu0 bu0Var2 = bu0Var;
                    switch (b4) {
                        case 0:
                            bu0Var2.requestFocus();
                            ul.G3(bu0Var2);
                            break;
                        default:
                            bu0Var2.requestFocus();
                            ul.G3(bu0Var2);
                            break;
                    }
                }
            });
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) bu0Var.getLayoutParams();
        if (marginLayoutParams != null) {
            if (marginLayoutParams instanceof FrameLayout.LayoutParams) {
                ((FrameLayout.LayoutParams) marginLayoutParams).gravity = 1;
            }
            int M2 = ul.M(24.0f);
            marginLayoutParams.leftMargin = M2;
            marginLayoutParams.rightMargin = M2;
            marginLayoutParams.height = ul.M(36.0f);
            bu0Var.setLayoutParams(marginLayoutParams);
        }
        bu0Var.setSelection(0, bu0Var.getText().length());
    }

    public void a(int i, int i2, int i3) {
        int min;
        Editable text = getText();
        if (text == null || i2 < 0 || i3 < 0 || i2 >= i3 || i2 >= (min = Math.min(i3, text.length()))) {
            return;
        }
        jub jubVar = new jub();
        jubVar.a = i;
        yw6.f(new kub(jubVar, 0), i2, min, text, true);
        if ((i & 256) != 0) {
            h();
        }
        dw3 dw3Var = this.U1;
        if (dw3Var != null) {
            dw3Var.n();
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
        for (kub kubVar : (kub[]) text.getSpans(i2, min, kub.class)) {
            jub jubVar = kubVar.b;
            int i5 = jubVar.a;
            if ((i5 & i) != 0) {
                int spanStart = text.getSpanStart(kubVar);
                int spanEnd = text.getSpanEnd(kubVar);
                text.removeSpan(kubVar);
                if (spanStart < i2) {
                    text.setSpan(new kub(new jub(jubVar), 0), spanStart, i2, 33);
                }
                if (spanEnd > min) {
                    text.setSpan(new kub(new jub(jubVar), 0), min, spanEnd, 33);
                }
                int max = Math.max(spanStart, i2);
                int min2 = Math.min(spanEnd, min);
                int i6 = i5 & (~i);
                if (i6 != 0 && max < min2) {
                    jub jubVar2 = new jub(jubVar);
                    jubVar2.a = i6;
                    text.setSpan(new kub(jubVar2, 0), max, min2, 33);
                }
            }
        }
        if (i4 != 0) {
            h();
        }
        dw3 dw3Var = this.U1;
        if (dw3Var != null) {
            dw3Var.n();
        }
    }

    public int c(int i, int i2) {
        Editable text = getText();
        if (text != null) {
            int max = Math.max(0, i);
            int min = Math.min(i2, text.length());
            if (max >= 0 && min >= 0 && max < min) {
                kub[] kubVarArr = (kub[]) text.getSpans(max, min, kub.class);
                int i3 = 0;
                for (int i4 = 0; i4 < 8; i4++) {
                    int i5 = e2[i4];
                    int i6 = max;
                    boolean z = true;
                    while (z && i6 < min) {
                        z = false;
                        for (int i7 = 0; i7 < kubVarArr.length; i7++) {
                            kub kubVar = kubVarArr[i7];
                            int i8 = kubVar.b.a;
                            if ((i8 & 512) != 0) {
                                i8 |= 256;
                            }
                            if ((i8 & i5) != 0) {
                                int spanStart = text.getSpanStart(kubVar);
                                int spanEnd = text.getSpanEnd(kubVarArr[i7]);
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

    @Override // org.telegram.ui.Components.EditTextBoldCursor, jw3, android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        Layout layout;
        if (this.E == this.b2) {
            int w0 = svb.w0(svb.Jd, this.a2);
            this.b2 = w0;
            this.E = w0;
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
            if4.g(e, true);
        }
        if (this.P1 == null || length() == 0 || (layout = getLayout()) == null || layout.getLineCount() <= 0) {
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            this.P1.c(layout.getLineRight(0), (getHeight() / 2.0f) + ul.M(1.0f), 1.0f, this.T1, canvas2);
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
            v4Var.b(new s4(R.id.menu_spoiler, fg6.M0(2131744861, null)));
            v4Var.b(new s4(R.id.menu_bold, fg6.M0(2131753657, null)));
            v4Var.b(new s4(R.id.menu_italic, fg6.M0(2131748834, null)));
            v4Var.b(new s4(R.id.menu_mono, fg6.M0(2131748094, null)));
            v4Var.b(new s4(R.id.menu_strike, fg6.M0(2131744032, null)));
            v4Var.b(new s4(R.id.menu_underline, fg6.M0(2131743486, null)));
            v4Var.b(new s4(R.id.menu_link, fg6.M0(2131751702, null)));
            v4Var.b(new s4(R.id.menu_regular, fg6.M0(2131746012, null)));
            v4Var.b(new s4(R.id.menu_date, fg6.M0(2131750543, null)));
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
            setMeasuredDimension(View.MeasureSpec.getSize(i), ul.M(51.0f));
            if4.g(e, true);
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
            this.S1 = ((getMeasuredHeight() - this.O1.getLineBottom(0)) / 2) + ul.M(0.5f);
        } catch (Exception e3) {
            if4.g(e3, true);
        }
    }

    @Override // android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int i) {
        if (i == 16908322) {
            ClipData primaryClip = ((ClipboardManager) getContext().getSystemService("clipboard")).getPrimaryClip();
            if (primaryClip != null && primaryClip.getItemCount() == 1 && primaryClip.getDescription().hasMimeType("text/html")) {
                try {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(jz2.a(primaryClip.getItemAt(0).getHtmlText()));
                    yx3.m(spannableStringBuilder, getPaint().getFontMetricsInt(), false, null, 0);
                    um[] umVarArr = (um[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), um.class);
                    if (umVarArr != null) {
                        for (um umVar : umVarArr) {
                            umVar.applyFontMetrics(getPaint().getFontMetricsInt(), jm.f());
                        }
                    }
                    int max = Math.max(0, getSelectionStart());
                    int min = Math.min(getText().length(), getSelectionEnd());
                    s89[] s89VarArr = (s89[]) getText().getSpans(max, min, s89.class);
                    if (s89VarArr == null || s89VarArr.length <= 0) {
                        t89.c(spannableStringBuilder);
                    } else {
                        s89[] s89VarArr2 = (s89[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), s89.class);
                        for (int i2 = 0; i2 < s89VarArr2.length; i2++) {
                            spannableStringBuilder.removeSpan(s89VarArr2[i2]);
                            spannableStringBuilder.removeSpan(s89VarArr2[i2].a);
                        }
                    }
                    setText(getText().replace(max, min, spannableStringBuilder));
                    setSelection(spannableStringBuilder.length() + max, max + spannableStringBuilder.length());
                    return true;
                } catch (Exception e) {
                    if4.g(e, true);
                }
            }
        } else {
            try {
                if (i == 16908321) {
                    int max2 = Math.max(0, getSelectionStart());
                    int min2 = Math.min(getText().length(), getSelectionEnd());
                    ul.g(getText().subSequence(max2, min2));
                    ul.X(getContext()).closeContextMenu();
                    fo4 fo4Var = this.Z0;
                    if (fo4Var != null) {
                        fo4Var.finish();
                    }
                    setSelection(max2, min2);
                    return true;
                }
                if (i == 16908320) {
                    int max3 = Math.max(0, getSelectionStart());
                    int min3 = Math.min(getText().length(), getSelectionEnd());
                    ul.g(getText().subSequence(max3, min3));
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
            if4.g(th, true);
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

    public void setDelegate(dw3 dw3Var) {
        this.U1 = dw3Var;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public void setHintColor(int i) {
        super.setHintColor(i);
        this.T1 = i;
        invalidate();
    }

    public void setRightText(CharSequence charSequence) {
        this.P1 = new hsb(charSequence, 16.0f, getTypeface());
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.view.View
    public ActionMode startActionMode(ActionMode.Callback callback) {
        return super.startActionMode(new zv3(new cw3(this, callback), callback, (byte) 1));
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.view.View
    public ActionMode startActionMode(ActionMode.Callback callback, int i) {
        return super.startActionMode(new zv3(new cw3(this, callback), callback, (byte) 1), i);
    }

    public void F() {
    }

    public void G() {
    }

    public void H(int i, int i2) {
    }
}

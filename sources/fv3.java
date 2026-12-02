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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public class fv3 extends EditTextBoldCursor implements jo4 {
    public static final int[] e2 = {1, 2, 4, 8, 16, 256, TLObject.FLAG_14, 32768};
    public String N1;
    public StaticLayout O1;
    public upb P1;
    public int Q1;
    public int R1;
    public int S1;
    public int T1;
    public dv3 U1;
    public int V1;
    public int W1;
    public boolean X1;
    public int Y1;
    public boolean Z1;
    public final atb a2;
    public int b2;
    public hd c2;
    public boolean d2;

    public fv3(Context context, atb atbVar) {
        super(context);
        this.V1 = -1;
        this.W1 = -1;
        this.a2 = atbVar;
        int v0 = etb.v0(etb.Jd, atbVar);
        this.b2 = v0;
        this.E = v0;
        addTextChangedListener(new b7(this, (byte) 18));
        setClipToPadding(true);
    }

    public final void A(xrb xrbVar) {
        int selectionEnd;
        int i = this.V1;
        if (i < 0 || (selectionEnd = this.W1) < 0) {
            i = getSelectionStart();
            selectionEnd = getSelectionEnd();
        } else {
            this.W1 = -1;
            this.V1 = -1;
        }
        nv6.f(xrbVar, i, selectionEnd, getText(), this.X1);
        if (xrbVar == null) {
            Editable text = getText();
            for (ml2 ml2Var : (ml2[]) text.getSpans(i, selectionEnd, ml2.class)) {
                text.removeSpan(ml2Var);
            }
            j69[] j69VarArr = (j69[]) text.getSpans(i, selectionEnd, j69.class);
            for (int i2 = 0; i2 < j69VarArr.length; i2++) {
                text.removeSpan(j69VarArr[i2]);
                text.removeSpan(j69VarArr[i2].s);
                yk ykVar = j69VarArr[i2].w;
                if (ykVar != null) {
                    text.removeSpan(ykVar);
                }
            }
            if (j69VarArr.length > 0) {
                g(true);
            }
        }
        dv3 dv3Var = this.U1;
        if (dv3Var != null) {
            dv3Var.p();
        }
    }

    public ndc B(String str) {
        return new ndc(str, null);
    }

    public final void C() {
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
        et3 et3Var = new et3(i, selectionEnd, this);
        jc jcVar = new jc((byte) 10);
        Pattern pattern = ij.a;
        if (context == null) {
            return;
        }
        byte b = 0;
        atb atbVar = this.a2;
        int i2 = etb.j5;
        if (atbVar != null) {
            w0 = atbVar.g(i2);
            w02 = atbVar.g(etb.h5);
            atbVar.g(etb.Aj);
            atbVar.g(etb.Ej);
            atbVar.g(etb.E8);
            atbVar.g(etb.G8);
            atbVar.g(etb.i6);
            atbVar.g(etb.Ji);
            atbVar.g(etb.Fi);
            atbVar.g(etb.Hi);
        } else {
            w0 = etb.w0(null, i2, false);
            w02 = etb.w0(null, etb.h5, false);
            etb.w0(null, etb.Aj, false);
            etb.w0(null, etb.Ej, false);
            etb.w0(null, etb.E8, false);
            etb.w0(null, etb.G8, false);
            etb.w0(null, etb.i6, false);
            etb.w0(null, etb.Ji, false);
            etb.w0(null, etb.Fi, false);
            etb.w0(null, etb.Hi, false);
        }
        int i3 = w0;
        int i4 = w02;
        sed sedVar = new sed(context, atbVar);
        ((yx0) sedVar.a).u0 = false;
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i5 = calendar.get(1);
        pu7 pu7Var = new pu7(context, atbVar);
        pu7Var.setTextColor(i3);
        pu7Var.setTextOffset(gl.M(10.0f));
        pu7Var.setItemCount(5);
        pu7Var.setMinValue(1);
        pu7Var.setMaxValue(31);
        pu7Var.setWrapSelectorWheel(false);
        pu7Var.setFormatter(new ag((byte) 14));
        pu7 pu7Var2 = new pu7(context, atbVar);
        pu7Var2.setTextColor(i3);
        pu7Var2.setTextOffset(-gl.M(10.0f));
        pu7Var2.setItemCount(5);
        pu7Var2.setMinValue(0);
        pu7Var2.setMaxValue(or7.N3);
        pu7Var2.setValue(or7.E1);
        pu7Var2.setWrapSelectorWheel(false);
        pu7Var2.setFormatter(new vg(calendar, i5, b));
        pu7 pu7Var3 = new pu7(context, atbVar);
        pu7Var3.setContentDescriptionCallback(new rb((byte) 1));
        pu7Var3.setWrapSelectorWheel(true);
        pu7Var3.setAllItemsCount(24);
        pu7Var3.setItemCount(5);
        pu7Var3.setTextColor(i3);
        pu7Var3.setTextOffset(gl.M(10.0f));
        pu7Var3.setMinValue(0);
        pu7Var3.setMaxValue(23);
        pu7Var3.setFormatter(new ag((byte) 15));
        pu7 pu7Var4 = new pu7(context, atbVar);
        pu7Var4.setContentDescriptionCallback(new rb((byte) 2));
        pu7Var4.setWrapSelectorWheel(true);
        pu7Var4.setAllItemsCount(60);
        pu7Var4.setItemCount(5);
        pu7Var4.setTextColor(i3);
        pu7Var4.setTextOffset(-gl.M(10.0f));
        pu7Var4.setMinValue(0);
        pu7Var4.setMaxValue(59);
        pu7Var4.setValue(0);
        pu7Var4.setFormatter(new ag((byte) 16));
        calendar.setTimeInMillis(currentTimeMillis);
        pu7Var4.setValue(calendar.get(12));
        pu7Var3.setValue(calendar.get(11));
        pu7Var.setValue(calendar.get(5));
        pu7Var2.setValue(calendar.get(2) + or7.E1);
        upb upbVar = new upb(ue6.a0(null, null, 2131742328, "", "").trim(), 16.0f, null);
        upbVar.o(gl.M(100.0f));
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        upbVar.a();
        upbVar.l(1);
        upbVar.m(i3);
        upb upbVar2 = new upb(":", 18.0f, null);
        upbVar2.o(gl.M(100.0f));
        upbVar2.a();
        upbVar2.l(1);
        upbVar2.a.setColor(i3);
        FrameLayout frameLayout = new FrameLayout(context);
        ji jiVar = new ji(context, pu7Var2, pu7Var, pu7Var3, pu7Var4);
        jiVar.setOrientation(1);
        frameLayout.addView(jiVar, vxe.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        jiVar.addView(frameLayout2, vxe.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(ue6.M0(2131746050, null));
        textView.setTextColor(i3);
        et2.s(textView, 1, 20.0f);
        frameLayout2.addView(textView, vxe.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new p8((byte) 11));
        f7 f7Var = new f7(context, upbVar2, pu7Var4);
        f7Var.setOrientation(0);
        f7Var.setWeightSum(1.0f);
        jiVar.addView(f7Var, vxe.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        o51 o51Var = new o51(atbVar, context, true);
        wg wgVar = new wg(o51Var, pu7Var, pu7Var2, pu7Var3, pu7Var4);
        f7Var.addView(pu7Var, vxe.l(0.2f, 0, or7.s4));
        f7Var.addView(pu7Var2, vxe.l(0.4f, 0, or7.s4));
        f7Var.addView(pu7Var3, vxe.l(0.2f, 0, or7.s4));
        f7Var.addView(pu7Var4, vxe.l(0.2f, 0, or7.s4));
        pu7Var.setOnValueChangedListener(wgVar);
        pu7Var2.setOnValueChangedListener(wgVar);
        pu7Var3.setOnValueChangedListener(wgVar);
        pu7Var4.setOnValueChangedListener(wgVar);
        boolean[] zArr = {true};
        o51Var.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
        o51Var.f();
        jiVar.addView(o51Var, vxe.t(-1, 48, 83, 16, 15, 16, 16));
        o51Var.setOnClickListener(new xg(zArr, pu7Var, pu7Var2, pu7Var3, pu7Var4, et3Var, new int[1], sedVar));
        yx0 yx0Var = (yx0) sedVar.a;
        yx0Var.N = frameLayout;
        yx0Var.show();
        yx0Var.setOnDismissListener(new h5(jcVar, zArr, (byte) 4));
        yx0Var.o0(i4);
        yx0Var.H(i4);
        ij.c(o51Var, pu7Var, pu7Var2, pu7Var3, pu7Var4);
    }

    public final void D(o82 o82Var) {
        int selectionEnd;
        int i = this.V1;
        if (i < 0 || (selectionEnd = this.W1) < 0) {
            i = getSelectionStart();
            selectionEnd = getSelectionEnd();
        } else {
            this.W1 = -1;
            this.V1 = -1;
        }
        I(ue6.M0(2131751701, null), ue6.M0(2131743559, null), "http://", true, this.d2, new qz0(this, i, selectionEnd, o82Var));
    }

    public final boolean H(int i) {
        int selectionEnd;
        int selectionEnd2;
        if (i == R.id.menu_regular) {
            A(null);
            return true;
        }
        if (i == R.id.menu_bold) {
            wrb wrbVar = new wrb();
            wrbVar.a |= 1;
            A(new xrb(wrbVar, 0));
            return true;
        }
        byte b = 2;
        if (i == R.id.menu_italic) {
            wrb wrbVar2 = new wrb();
            wrbVar2.a |= 2;
            A(new xrb(wrbVar2, 0));
            return true;
        }
        if (i == R.id.menu_mono) {
            wrb wrbVar3 = new wrb();
            wrbVar3.a |= 4;
            A(new xrb(wrbVar3, 0));
            return true;
        }
        if (i == R.id.menu_link) {
            D(null);
            return true;
        }
        if (i == R.id.menu_strike) {
            wrb wrbVar4 = new wrb();
            wrbVar4.a |= 8;
            A(new xrb(wrbVar4, 0));
            return true;
        }
        if (i == R.id.menu_underline) {
            wrb wrbVar5 = new wrb();
            wrbVar5.a |= 16;
            A(new xrb(wrbVar5, 0));
            return true;
        }
        if (i == R.id.menu_spoiler) {
            wrb wrbVar6 = new wrb();
            wrbVar6.a |= 256;
            A(new xrb(wrbVar6, 0));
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
            int e = j69.e(getText(), i2, selectionEnd2, false);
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
            C();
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
        atb resourceProvider = S != null ? S.getResourceProvider() : null;
        g9c g9cVar = new g9c(context, null, false, false, 2, resourceProvider);
        atb atbVar = resourceProvider;
        g9cVar.X1 = 1;
        g9cVar.Y1 = new String[]{"formal", "neutral", "casual"};
        g9cVar.Z1 = new String[]{"Formal", "Neutral", "Casual"};
        g9cVar.b2 = true;
        g9cVar.c2 = -1;
        ImageView imageView = new ImageView(context);
        g9cVar.O1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        int i4 = etb.G6;
        cub.s(imageView, i4, atbVar, PorterDuff.Mode.SRC_ATOP);
        rf0 f0 = etb.f0(etb.p1(0.1f, etb.v0(i4, g9cVar.H0)), 1, -1);
        ytb K = cub.K(0.1f, i4);
        imageView.setBackground(f0);
        cub.j(imageView, f0, null, K, atbVar);
        g9cVar.k1.addView(imageView, vxe.d(54, 54.0f, 85, 0.0f, 0.0f, 8.0f, 0.0f));
        g4f.b(imageView, 0.1f, 1.5f);
        imageView.setOnClickListener(new y8c(g9cVar, b));
        String B0 = w8c.B0();
        g9cVar.W1 = B0;
        if (B0 == null) {
            g9cVar.W1 = gac.i();
        }
        g9cVar.B1 = false;
        g9cVar.A1 = gl.M(12.0f);
        int i5 = etb.a7;
        g9cVar.o0(etb.v0(i5, g9cVar.H0));
        FrameLayout frameLayout = new FrameLayout(context);
        g9cVar.P1 = frameLayout;
        frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{etb.p1(0.0f, etb.v0(i5, g9cVar.H0)), etb.v0(i5, g9cVar.H0), etb.v0(i5, g9cVar.H0)}));
        o51 o51Var = new o51(atbVar, context, true);
        o51Var.setRoundRadius(24);
        g9cVar.Q1 = o51Var;
        o51Var.setText(ue6.M0(2131747545, null));
        FrameLayout.LayoutParams d = vxe.d(-1, 48.0f, or7.D1, 12.0f, 6.0f, 12.0f, 12.0f);
        int i6 = d.leftMargin;
        int i7 = g9cVar.s0;
        d.leftMargin = i6 + i7;
        d.rightMargin += i7;
        frameLayout.addView(o51Var, d);
        g9cVar.b.addView(frameLayout, vxe.e(-1, -2, 80));
        int i8 = g9cVar.s0;
        int M = gl.M(66.0f);
        ub9 ub9Var = g9cVar.j1;
        ub9Var.setPadding(i8, 0, i8, M);
        ub9Var.setClipToPadding(false);
        ub9Var.x1();
        ub9Var.setOnItemClickListener(new l0(g9cVar, atbVar, (byte) 23));
        fd3 fd3Var = new fd3();
        fd3Var.m = false;
        fd3Var.C = false;
        fd3Var.o(q53.h);
        fd3Var.n(350L);
        ub9Var.setItemAnimator(fd3Var);
        g9cVar.a2.O(false);
        g9cVar.R1 = subSequence;
        mxe.b(subSequence.toString(), new lyb(g9cVar, (byte) 2), new rmb((byte) 19), false);
        g9cVar.U1 = new av3(this, i3, selectionEnd);
        g9cVar.show();
        setSelection(i3, selectionEnd);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r9v0, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    public final void I(String str, String str2, String str3, boolean z, boolean z2, ev3 ev3Var) {
        CharSequence charSequence;
        atb atbVar = this.a2;
        final byte b = 0;
        ?? mdVar = z2 ? new md(0, atbVar, getContext()) : new AlertDialog$Builder(0, atbVar, getContext());
        hd hdVar = mdVar.a;
        hdVar.S = str;
        ?? frameLayout = new FrameLayout(getContext());
        final jt0 jt0Var = new jt0(getContext(), (byte) 3);
        String str4 = str3 == null ? "" : str3;
        final byte b2 = 1;
        jt0Var.setTextSize(1, 18.0f);
        jt0Var.setText(str4);
        cub.X(jt0Var, etb.j5, atbVar);
        jt0Var.setHintText(str2);
        cub.l(jt0Var, 35, etb.L6, atbVar);
        jt0Var.setSingleLine(true);
        jt0Var.setFocusable(true);
        jt0Var.setTransformHintToHeader(true);
        cub.F(jt0Var, etb.k6, etb.l6, etb.p7, atbVar);
        jt0Var.setImeOptions(6);
        jt0Var.setBackgroundDrawable(null);
        jt0Var.requestFocus();
        jt0Var.setPadding(0, 0, 0, 0);
        cub.C(jt0Var, etb.lg, atbVar);
        cub.l(jt0Var, 36, etb.mg, atbVar);
        frameLayout.addView(jt0Var, vxe.e(-1, -1, or7.D1));
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 12.0f);
        textView.setTypeface(gl.o());
        textView.setText(ue6.M0(2131747149, null));
        textView.setPadding(gl.M(10.0f), 0, gl.M(10.0f), 0);
        textView.setGravity(17);
        int i = etb.o6;
        int v0 = etb.v0(i, atbVar);
        cub.X(textView, i, atbVar);
        int M = gl.M(6.0f);
        int p1 = etb.p1(0.12f, v0);
        int p12 = etb.p1(0.15f, v0);
        rf0 i0 = etb.i0(M, M, M, M, p1, p12, p12);
        ytb K = cub.K(0.12f, i);
        ytb K2 = cub.K(0.15f, i);
        textView.setBackground(i0);
        cub.j(textView, i0, K, K2, atbVar);
        g4f.b(textView, 0.1f, 1.5f);
        frameLayout.addView(textView, vxe.d(-2, 26.0f, 21, 0.0f, 0.0f, 24.0f, 3.0f));
        textView.setVisibility(z ? 0 : 8);
        ge7 ge7Var = new ge7((Object) this, z, (Object) jt0Var, (Object) str4, (Object) textView, (byte) 10);
        textView.setOnClickListener(new c0(this, jt0Var, ge7Var, (byte) 27));
        byte b3 = 19;
        jt0Var.addTextChangedListener(new b7(ge7Var, b3));
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
        if (z && TextUtils.equals(str4, "http://") && clipboardManager != null && clipboardManager.hasPrimaryClip()) {
            try {
                charSequence = clipboardManager.getPrimaryClip().getItemAt(0).coerceToText(getContext());
            } catch (Exception e) {
                zd4.g(e, true);
                charSequence = null;
            }
            if (charSequence != null) {
                jt0Var.setText(charSequence);
                jt0Var.setSelection(0, jt0Var.getText().length());
            }
        }
        ge7Var.run();
        mdVar.n(frameLayout);
        mdVar.j(ue6.M0(2131747545, null), new r82((Object) ev3Var, (Object) jt0Var, (byte) 28));
        mdVar.g(ue6.M0(2131752562, null), null);
        if (z2) {
            this.c2 = hdVar;
            hdVar.setOnDismissListener(new o1(this, b3));
            this.c2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: bv3
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b4 = b;
                    jt0 jt0Var2 = jt0Var;
                    switch (b4) {
                        case 0:
                            jt0Var2.requestFocus();
                            gl.F3(jt0Var2);
                            break;
                        default:
                            jt0Var2.requestFocus();
                            gl.F3(jt0Var2);
                            break;
                    }
                }
            });
            this.c2.q(250L);
        } else {
            mdVar.o().setOnShowListener(new DialogInterface.OnShowListener() { // from class: bv3
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b4 = b2;
                    jt0 jt0Var2 = jt0Var;
                    switch (b4) {
                        case 0:
                            jt0Var2.requestFocus();
                            gl.F3(jt0Var2);
                            break;
                        default:
                            jt0Var2.requestFocus();
                            gl.F3(jt0Var2);
                            break;
                    }
                }
            });
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) jt0Var.getLayoutParams();
        if (marginLayoutParams != null) {
            if (marginLayoutParams instanceof FrameLayout.LayoutParams) {
                ((FrameLayout.LayoutParams) marginLayoutParams).gravity = 1;
            }
            int M2 = gl.M(24.0f);
            marginLayoutParams.leftMargin = M2;
            marginLayoutParams.rightMargin = M2;
            marginLayoutParams.height = gl.M(36.0f);
            jt0Var.setLayoutParams(marginLayoutParams);
        }
        jt0Var.setSelection(0, jt0Var.getText().length());
    }

    @Override // jo4
    public void a(int i, int i2, int i3) {
        int min;
        Editable text = getText();
        if (text == null || i2 < 0 || i3 < 0 || i2 >= i3 || i2 >= (min = Math.min(i3, text.length()))) {
            return;
        }
        wrb wrbVar = new wrb();
        wrbVar.a = i;
        nv6.f(new xrb(wrbVar, 0), i2, min, text, true);
        if ((i & 256) != 0) {
            h();
        }
        dv3 dv3Var = this.U1;
        if (dv3Var != null) {
            dv3Var.p();
        }
    }

    @Override // jo4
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
        for (xrb xrbVar : (xrb[]) text.getSpans(i2, min, xrb.class)) {
            wrb wrbVar = xrbVar.b;
            int i5 = wrbVar.a;
            if ((i5 & i) != 0) {
                int spanStart = text.getSpanStart(xrbVar);
                int spanEnd = text.getSpanEnd(xrbVar);
                text.removeSpan(xrbVar);
                if (spanStart < i2) {
                    text.setSpan(new xrb(new wrb(wrbVar), 0), spanStart, i2, 33);
                }
                if (spanEnd > min) {
                    text.setSpan(new xrb(new wrb(wrbVar), 0), min, spanEnd, 33);
                }
                int max = Math.max(spanStart, i2);
                int min2 = Math.min(spanEnd, min);
                int i6 = i5 & (~i);
                if (i6 != 0 && max < min2) {
                    wrb wrbVar2 = new wrb(wrbVar);
                    wrbVar2.a = i6;
                    text.setSpan(new xrb(wrbVar2, 0), max, min2, 33);
                }
            }
        }
        if (i4 != 0) {
            h();
        }
        dv3 dv3Var = this.U1;
        if (dv3Var != null) {
            dv3Var.p();
        }
    }

    @Override // jo4
    public int c(int i, int i2) {
        Editable text = getText();
        if (text != null) {
            int max = Math.max(0, i);
            int min = Math.min(i2, text.length());
            if (max >= 0 && min >= 0 && max < min) {
                xrb[] xrbVarArr = (xrb[]) text.getSpans(max, min, xrb.class);
                int i3 = 0;
                for (int i4 = 0; i4 < 8; i4++) {
                    int i5 = e2[i4];
                    int i6 = max;
                    boolean z = true;
                    while (z && i6 < min) {
                        z = false;
                        for (int i7 = 0; i7 < xrbVarArr.length; i7++) {
                            xrb xrbVar = xrbVarArr[i7];
                            int i8 = xrbVar.b.a;
                            if ((i8 & 512) != 0) {
                                i8 |= 256;
                            }
                            if ((i8 & i5) != 0) {
                                int spanStart = text.getSpanStart(xrbVar);
                                int spanEnd = text.getSpanEnd(xrbVarArr[i7]);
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

    @Override // org.telegram.ui.Components.EditTextBoldCursor, jv3, android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        Layout layout;
        if (this.E == this.b2) {
            int v0 = etb.v0(etb.Jd, this.a2);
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
            zd4.g(e, true);
        }
        if (this.P1 == null || length() == 0 || (layout = getLayout()) == null || layout.getLineCount() <= 0) {
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            this.P1.c(layout.getLineRight(0), (getHeight() / 2.0f) + gl.M(1.0f), 1.0f, this.T1, canvas2);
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
            v4Var.b(new s4(R.id.menu_spoiler, ue6.M0(2131744906, null)));
            v4Var.b(new s4(R.id.menu_bold, ue6.M0(2131753656, null)));
            v4Var.b(new s4(R.id.menu_italic, ue6.M0(2131748833, null)));
            v4Var.b(new s4(R.id.menu_mono, ue6.M0(2131748093, null)));
            v4Var.b(new s4(R.id.menu_strike, ue6.M0(2131744077, null)));
            v4Var.b(new s4(R.id.menu_underline, ue6.M0(2131743531, null)));
            v4Var.b(new s4(R.id.menu_link, ue6.M0(2131751701, null)));
            v4Var.b(new s4(R.id.menu_regular, ue6.M0(2131746051, null)));
            v4Var.b(new s4(R.id.menu_date, ue6.M0(2131750542, null)));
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
            setMeasuredDimension(View.MeasureSpec.getSize(i), gl.M(51.0f));
            zd4.g(e, true);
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
            this.S1 = ((getMeasuredHeight() - this.O1.getLineBottom(0)) / 2) + gl.M(0.5f);
        } catch (Exception e3) {
            zd4.g(e3, true);
        }
    }

    @Override // android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int i) {
        if (i == 16908322) {
            ClipData primaryClip = ((ClipboardManager) getContext().getSystemService("clipboard")).getPrimaryClip();
            if (primaryClip != null && primaryClip.getItemCount() == 1 && primaryClip.getDescription().hasMimeType("text/html")) {
                try {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ly2.a(primaryClip.getItemAt(0).getHtmlText()));
                    yw3.m(spannableStringBuilder, getPaint().getFontMetricsInt(), false, null, 0);
                    gm[] gmVarArr = (gm[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), gm.class);
                    if (gmVarArr != null) {
                        for (gm gmVar : gmVarArr) {
                            gmVar.applyFontMetrics(getPaint().getFontMetricsInt(), vl.f());
                        }
                    }
                    int max = Math.max(0, getSelectionStart());
                    int min = Math.min(getText().length(), getSelectionEnd());
                    i69[] i69VarArr = (i69[]) getText().getSpans(max, min, i69.class);
                    if (i69VarArr == null || i69VarArr.length <= 0) {
                        j69.c(spannableStringBuilder);
                    } else {
                        i69[] i69VarArr2 = (i69[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), i69.class);
                        for (int i2 = 0; i2 < i69VarArr2.length; i2++) {
                            spannableStringBuilder.removeSpan(i69VarArr2[i2]);
                            spannableStringBuilder.removeSpan(i69VarArr2[i2].a);
                        }
                    }
                    setText(getText().replace(max, min, spannableStringBuilder));
                    setSelection(spannableStringBuilder.length() + max, max + spannableStringBuilder.length());
                    return true;
                } catch (Exception e) {
                    zd4.g(e, true);
                }
            }
        } else {
            try {
                if (i == 16908321) {
                    int max2 = Math.max(0, getSelectionStart());
                    int min2 = Math.min(getText().length(), getSelectionEnd());
                    gl.g(getText().subSequence(max2, min2));
                    gl.X(getContext()).closeContextMenu();
                    an4 an4Var = this.Z0;
                    if (an4Var != null) {
                        an4Var.finish();
                    }
                    setSelection(max2, min2);
                    return true;
                }
                if (i == 16908320) {
                    int max3 = Math.max(0, getSelectionStart());
                    int min3 = Math.min(getText().length(), getSelectionEnd());
                    gl.g(getText().subSequence(max3, min3));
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
            zd4.g(th, true);
        }
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        return H(i) || super.performAccessibilityAction(i, bundle);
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

    public void setDelegate(dv3 dv3Var) {
        this.U1 = dv3Var;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public void setHintColor(int i) {
        super.setHintColor(i);
        this.T1 = i;
        invalidate();
    }

    public void setRightText(CharSequence charSequence) {
        this.P1 = new upb(charSequence, 16.0f, getTypeface());
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.view.View
    public ActionMode startActionMode(ActionMode.Callback callback) {
        return super.startActionMode(new zu3(new cv3(this, callback), callback, (byte) 1));
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.view.View
    public ActionMode startActionMode(ActionMode.Callback callback, int i) {
        return super.startActionMode(new zu3(new cv3(this, callback), callback, (byte) 1), i);
    }

    public void E() {
    }

    public void F() {
    }

    public void G(int i, int i2) {
    }
}

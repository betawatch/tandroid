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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public class gv3 extends EditTextBoldCursor implements ko4 {
    public static final int[] e2 = {1, 2, 4, 8, 16, 256, TLObject.FLAG_14, 32768};
    public String N1;
    public StaticLayout O1;
    public spb P1;
    public int Q1;
    public int R1;
    public int S1;
    public int T1;
    public ev3 U1;
    public int V1;
    public int W1;
    public boolean X1;
    public int Y1;
    public boolean Z1;
    public final ysb a2;
    public int b2;
    public hd c2;
    public boolean d2;

    public gv3(Context context, ysb ysbVar) {
        super(context);
        this.V1 = -1;
        this.W1 = -1;
        this.a2 = ysbVar;
        int v0 = ctb.v0(ctb.Jd, ysbVar);
        this.b2 = v0;
        this.E = v0;
        addTextChangedListener(new b7(this, (byte) 18));
        setClipToPadding(true);
    }

    public final void A(vrb vrbVar) {
        int selectionEnd;
        int i = this.V1;
        if (i < 0 || (selectionEnd = this.W1) < 0) {
            i = getSelectionStart();
            selectionEnd = getSelectionEnd();
        } else {
            this.W1 = -1;
            this.V1 = -1;
        }
        ov6.f(vrbVar, i, selectionEnd, getText(), this.X1);
        if (vrbVar == null) {
            Editable text = getText();
            for (ml2 ml2Var : (ml2[]) text.getSpans(i, selectionEnd, ml2.class)) {
                text.removeSpan(ml2Var);
            }
            h69[] h69VarArr = (h69[]) text.getSpans(i, selectionEnd, h69.class);
            for (int i2 = 0; i2 < h69VarArr.length; i2++) {
                text.removeSpan(h69VarArr[i2]);
                text.removeSpan(h69VarArr[i2].s);
                yk ykVar = h69VarArr[i2].w;
                if (ykVar != null) {
                    text.removeSpan(ykVar);
                }
            }
            if (h69VarArr.length > 0) {
                g(true);
            }
        }
        ev3 ev3Var = this.U1;
        if (ev3Var != null) {
            ev3Var.e();
        }
    }

    public ldc B(String str) {
        return new ldc(str, null);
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
        ft3 ft3Var = new ft3(i, selectionEnd, this);
        jc jcVar = new jc((byte) 10);
        Pattern pattern = ij.a;
        if (context == null) {
            return;
        }
        byte b = 0;
        ysb ysbVar = this.a2;
        int i2 = ctb.j5;
        if (ysbVar != null) {
            w0 = ysbVar.g(i2);
            w02 = ysbVar.g(ctb.h5);
            ysbVar.g(ctb.Aj);
            ysbVar.g(ctb.Ej);
            ysbVar.g(ctb.E8);
            ysbVar.g(ctb.G8);
            ysbVar.g(ctb.i6);
            ysbVar.g(ctb.Ji);
            ysbVar.g(ctb.Fi);
            ysbVar.g(ctb.Hi);
        } else {
            w0 = ctb.w0(null, i2, false);
            w02 = ctb.w0(null, ctb.h5, false);
            ctb.w0(null, ctb.Aj, false);
            ctb.w0(null, ctb.Ej, false);
            ctb.w0(null, ctb.E8, false);
            ctb.w0(null, ctb.G8, false);
            ctb.w0(null, ctb.i6, false);
            ctb.w0(null, ctb.Ji, false);
            ctb.w0(null, ctb.Fi, false);
            ctb.w0(null, ctb.Hi, false);
        }
        int i3 = w0;
        int i4 = w02;
        red redVar = new red(context, ysbVar);
        ((yx0) redVar.a).u0 = false;
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i5 = calendar.get(1);
        ou7 ou7Var = new ou7(context, ysbVar);
        ou7Var.setTextColor(i3);
        ou7Var.setTextOffset(gl.M(10.0f));
        ou7Var.setItemCount(5);
        ou7Var.setMinValue(1);
        ou7Var.setMaxValue(31);
        ou7Var.setWrapSelectorWheel(false);
        ou7Var.setFormatter(new ag((byte) 14));
        ou7 ou7Var2 = new ou7(context, ysbVar);
        ou7Var2.setTextColor(i3);
        ou7Var2.setTextOffset(-gl.M(10.0f));
        ou7Var2.setItemCount(5);
        ou7Var2.setMinValue(0);
        ou7Var2.setMaxValue(nr7.N3);
        ou7Var2.setValue(nr7.E1);
        ou7Var2.setWrapSelectorWheel(false);
        ou7Var2.setFormatter(new vg(calendar, i5, b));
        ou7 ou7Var3 = new ou7(context, ysbVar);
        ou7Var3.setContentDescriptionCallback(new rb((byte) 1));
        ou7Var3.setWrapSelectorWheel(true);
        ou7Var3.setAllItemsCount(24);
        ou7Var3.setItemCount(5);
        ou7Var3.setTextColor(i3);
        ou7Var3.setTextOffset(gl.M(10.0f));
        ou7Var3.setMinValue(0);
        ou7Var3.setMaxValue(23);
        ou7Var3.setFormatter(new ag((byte) 15));
        ou7 ou7Var4 = new ou7(context, ysbVar);
        ou7Var4.setContentDescriptionCallback(new rb((byte) 2));
        ou7Var4.setWrapSelectorWheel(true);
        ou7Var4.setAllItemsCount(60);
        ou7Var4.setItemCount(5);
        ou7Var4.setTextColor(i3);
        ou7Var4.setTextOffset(-gl.M(10.0f));
        ou7Var4.setMinValue(0);
        ou7Var4.setMaxValue(59);
        ou7Var4.setValue(0);
        ou7Var4.setFormatter(new ag((byte) 16));
        calendar.setTimeInMillis(currentTimeMillis);
        ou7Var4.setValue(calendar.get(12));
        ou7Var3.setValue(calendar.get(11));
        ou7Var.setValue(calendar.get(5));
        ou7Var2.setValue(calendar.get(2) + nr7.E1);
        spb spbVar = new spb(ve6.a0(null, null, 2131742333, "", "").trim(), 16.0f, null);
        spbVar.o(gl.M(100.0f));
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        spbVar.a();
        spbVar.l(1);
        spbVar.m(i3);
        spb spbVar2 = new spb(":", 18.0f, null);
        spbVar2.o(gl.M(100.0f));
        spbVar2.a();
        spbVar2.l(1);
        spbVar2.a.setColor(i3);
        FrameLayout frameLayout = new FrameLayout(context);
        ji jiVar = new ji(context, ou7Var2, ou7Var, ou7Var3, ou7Var4);
        jiVar.setOrientation(1);
        frameLayout.addView(jiVar, uxe.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        jiVar.addView(frameLayout2, uxe.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(ve6.M0(2131746055, null));
        textView.setTextColor(i3);
        et2.s(textView, 1, 20.0f);
        frameLayout2.addView(textView, uxe.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new p8((byte) 11));
        f7 f7Var = new f7(context, spbVar2, ou7Var4);
        f7Var.setOrientation(0);
        f7Var.setWeightSum(1.0f);
        jiVar.addView(f7Var, uxe.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        o51 o51Var = new o51(ysbVar, context, true);
        wg wgVar = new wg(o51Var, ou7Var, ou7Var2, ou7Var3, ou7Var4);
        f7Var.addView(ou7Var, uxe.l(0.2f, 0, nr7.s4));
        f7Var.addView(ou7Var2, uxe.l(0.4f, 0, nr7.s4));
        f7Var.addView(ou7Var3, uxe.l(0.2f, 0, nr7.s4));
        f7Var.addView(ou7Var4, uxe.l(0.2f, 0, nr7.s4));
        ou7Var.setOnValueChangedListener(wgVar);
        ou7Var2.setOnValueChangedListener(wgVar);
        ou7Var3.setOnValueChangedListener(wgVar);
        ou7Var4.setOnValueChangedListener(wgVar);
        boolean[] zArr = {true};
        o51Var.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
        o51Var.f();
        jiVar.addView(o51Var, uxe.t(-1, 48, 83, 16, 15, 16, 16));
        o51Var.setOnClickListener(new xg(zArr, ou7Var, ou7Var2, ou7Var3, ou7Var4, ft3Var, new int[1], redVar));
        yx0 yx0Var = (yx0) redVar.a;
        yx0Var.N = frameLayout;
        yx0Var.show();
        yx0Var.setOnDismissListener(new h5(jcVar, zArr, (byte) 4));
        yx0Var.o0(i4);
        yx0Var.H(i4);
        ij.c(o51Var, ou7Var, ou7Var2, ou7Var3, ou7Var4);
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
        I(ve6.M0(2131751701, null), ve6.M0(2131743564, null), "http://", true, this.d2, new qz0(this, i, selectionEnd, o82Var));
    }

    public final boolean H(int i) {
        int selectionEnd;
        int selectionEnd2;
        if (i == R.id.menu_regular) {
            A(null);
            return true;
        }
        if (i == R.id.menu_bold) {
            urb urbVar = new urb();
            urbVar.a |= 1;
            A(new vrb(urbVar, 0));
            return true;
        }
        byte b = 2;
        if (i == R.id.menu_italic) {
            urb urbVar2 = new urb();
            urbVar2.a |= 2;
            A(new vrb(urbVar2, 0));
            return true;
        }
        if (i == R.id.menu_mono) {
            urb urbVar3 = new urb();
            urbVar3.a |= 4;
            A(new vrb(urbVar3, 0));
            return true;
        }
        if (i == R.id.menu_link) {
            D(null);
            return true;
        }
        if (i == R.id.menu_strike) {
            urb urbVar4 = new urb();
            urbVar4.a |= 8;
            A(new vrb(urbVar4, 0));
            return true;
        }
        if (i == R.id.menu_underline) {
            urb urbVar5 = new urb();
            urbVar5.a |= 16;
            A(new vrb(urbVar5, 0));
            return true;
        }
        if (i == R.id.menu_spoiler) {
            urb urbVar6 = new urb();
            urbVar6.a |= 256;
            A(new vrb(urbVar6, 0));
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
            int e = h69.e(getText(), i2, selectionEnd2, false);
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
        ysb resourceProvider = S != null ? S.getResourceProvider() : null;
        e9c e9cVar = new e9c(context, null, false, false, 2, resourceProvider);
        ysb ysbVar = resourceProvider;
        e9cVar.X1 = 1;
        e9cVar.Y1 = new String[]{"formal", "neutral", "casual"};
        e9cVar.Z1 = new String[]{"Formal", "Neutral", "Casual"};
        e9cVar.b2 = true;
        e9cVar.c2 = -1;
        ImageView imageView = new ImageView(context);
        e9cVar.O1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        int i4 = ctb.G6;
        aub.s(imageView, i4, ysbVar, PorterDuff.Mode.SRC_ATOP);
        rf0 f0 = ctb.f0(ctb.p1(0.1f, ctb.v0(i4, e9cVar.H0)), 1, -1);
        wtb K = aub.K(0.1f, i4);
        imageView.setBackground(f0);
        aub.j(imageView, f0, null, K, ysbVar);
        e9cVar.k1.addView(imageView, uxe.d(54, 54.0f, 85, 0.0f, 0.0f, 8.0f, 0.0f));
        f4f.b(imageView, 0.1f, 1.5f);
        imageView.setOnClickListener(new w8c(e9cVar, b));
        String B0 = u8c.B0();
        e9cVar.W1 = B0;
        if (B0 == null) {
            e9cVar.W1 = dac.i();
        }
        e9cVar.B1 = false;
        e9cVar.A1 = gl.M(12.0f);
        int i5 = ctb.a7;
        e9cVar.o0(ctb.v0(i5, e9cVar.H0));
        FrameLayout frameLayout = new FrameLayout(context);
        e9cVar.P1 = frameLayout;
        frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{ctb.p1(0.0f, ctb.v0(i5, e9cVar.H0)), ctb.v0(i5, e9cVar.H0), ctb.v0(i5, e9cVar.H0)}));
        o51 o51Var = new o51(ysbVar, context, true);
        o51Var.setRoundRadius(24);
        e9cVar.Q1 = o51Var;
        o51Var.setText(ve6.M0(2131747550, null));
        FrameLayout.LayoutParams d = uxe.d(-1, 48.0f, nr7.D1, 12.0f, 6.0f, 12.0f, 12.0f);
        int i6 = d.leftMargin;
        int i7 = e9cVar.s0;
        d.leftMargin = i6 + i7;
        d.rightMargin += i7;
        frameLayout.addView(o51Var, d);
        e9cVar.b.addView(frameLayout, uxe.e(-1, -2, 80));
        int i8 = e9cVar.s0;
        int M = gl.M(66.0f);
        tb9 tb9Var = e9cVar.j1;
        tb9Var.setPadding(i8, 0, i8, M);
        tb9Var.setClipToPadding(false);
        tb9Var.x1();
        tb9Var.setOnItemClickListener(new l0(e9cVar, ysbVar, (byte) 23));
        fd3 fd3Var = new fd3();
        fd3Var.m = false;
        fd3Var.C = false;
        fd3Var.o(q53.h);
        fd3Var.n(350L);
        tb9Var.setItemAnimator(fd3Var);
        e9cVar.a2.O(false);
        e9cVar.R1 = subSequence;
        lxe.b(subSequence.toString(), new yxb(e9cVar, (byte) 3), new qmb((byte) 19), false);
        e9cVar.U1 = new bv3(this, i3, selectionEnd);
        e9cVar.show();
        setSelection(i3, selectionEnd);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r9v0, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    public final void I(String str, String str2, String str3, boolean z, boolean z2, fv3 fv3Var) {
        CharSequence charSequence;
        ysb ysbVar = this.a2;
        final byte b = 0;
        ?? mdVar = z2 ? new md(0, ysbVar, getContext()) : new AlertDialog$Builder(0, ysbVar, getContext());
        hd hdVar = mdVar.a;
        hdVar.S = str;
        ?? frameLayout = new FrameLayout(getContext());
        final jt0 jt0Var = new jt0(getContext(), (byte) 3);
        String str4 = str3 == null ? "" : str3;
        final byte b2 = 1;
        jt0Var.setTextSize(1, 18.0f);
        jt0Var.setText(str4);
        aub.X(jt0Var, ctb.j5, ysbVar);
        jt0Var.setHintText(str2);
        aub.l(jt0Var, 35, ctb.L6, ysbVar);
        jt0Var.setSingleLine(true);
        jt0Var.setFocusable(true);
        jt0Var.setTransformHintToHeader(true);
        aub.F(jt0Var, ctb.k6, ctb.l6, ctb.p7, ysbVar);
        jt0Var.setImeOptions(6);
        jt0Var.setBackgroundDrawable(null);
        jt0Var.requestFocus();
        jt0Var.setPadding(0, 0, 0, 0);
        aub.C(jt0Var, ctb.lg, ysbVar);
        aub.l(jt0Var, 36, ctb.mg, ysbVar);
        frameLayout.addView(jt0Var, uxe.e(-1, -1, nr7.D1));
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 12.0f);
        textView.setTypeface(gl.o());
        textView.setText(ve6.M0(2131747154, null));
        textView.setPadding(gl.M(10.0f), 0, gl.M(10.0f), 0);
        textView.setGravity(17);
        int i = ctb.o6;
        int v0 = ctb.v0(i, ysbVar);
        aub.X(textView, i, ysbVar);
        int M = gl.M(6.0f);
        int p1 = ctb.p1(0.12f, v0);
        int p12 = ctb.p1(0.15f, v0);
        rf0 i0 = ctb.i0(M, M, M, M, p1, p12, p12);
        wtb K = aub.K(0.12f, i);
        wtb K2 = aub.K(0.15f, i);
        textView.setBackground(i0);
        aub.j(textView, i0, K, K2, ysbVar);
        f4f.b(textView, 0.1f, 1.5f);
        frameLayout.addView(textView, uxe.d(-2, 26.0f, 21, 0.0f, 0.0f, 24.0f, 3.0f));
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
                ae4.g(e, true);
                charSequence = null;
            }
            if (charSequence != null) {
                jt0Var.setText(charSequence);
                jt0Var.setSelection(0, jt0Var.getText().length());
            }
        }
        ge7Var.run();
        mdVar.n(frameLayout);
        mdVar.j(ve6.M0(2131747550, null), new r82((Object) fv3Var, (Object) jt0Var, (byte) 28));
        mdVar.g(ve6.M0(2131752562, null), null);
        if (z2) {
            this.c2 = hdVar;
            hdVar.setOnDismissListener(new o1(this, b3));
            this.c2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: cv3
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
            mdVar.o().setOnShowListener(new DialogInterface.OnShowListener() { // from class: cv3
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

    @Override // ko4
    public void a(int i, int i2, int i3) {
        int min;
        Editable text = getText();
        if (text == null || i2 < 0 || i3 < 0 || i2 >= i3 || i2 >= (min = Math.min(i3, text.length()))) {
            return;
        }
        urb urbVar = new urb();
        urbVar.a = i;
        ov6.f(new vrb(urbVar, 0), i2, min, text, true);
        if ((i & 256) != 0) {
            h();
        }
        ev3 ev3Var = this.U1;
        if (ev3Var != null) {
            ev3Var.e();
        }
    }

    @Override // ko4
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
        for (vrb vrbVar : (vrb[]) text.getSpans(i2, min, vrb.class)) {
            urb urbVar = vrbVar.b;
            int i5 = urbVar.a;
            if ((i5 & i) != 0) {
                int spanStart = text.getSpanStart(vrbVar);
                int spanEnd = text.getSpanEnd(vrbVar);
                text.removeSpan(vrbVar);
                if (spanStart < i2) {
                    text.setSpan(new vrb(new urb(urbVar), 0), spanStart, i2, 33);
                }
                if (spanEnd > min) {
                    text.setSpan(new vrb(new urb(urbVar), 0), min, spanEnd, 33);
                }
                int max = Math.max(spanStart, i2);
                int min2 = Math.min(spanEnd, min);
                int i6 = i5 & (~i);
                if (i6 != 0 && max < min2) {
                    urb urbVar2 = new urb(urbVar);
                    urbVar2.a = i6;
                    text.setSpan(new vrb(urbVar2, 0), max, min2, 33);
                }
            }
        }
        if (i4 != 0) {
            h();
        }
        ev3 ev3Var = this.U1;
        if (ev3Var != null) {
            ev3Var.e();
        }
    }

    @Override // ko4
    public int c(int i, int i2) {
        Editable text = getText();
        if (text != null) {
            int max = Math.max(0, i);
            int min = Math.min(i2, text.length());
            if (max >= 0 && min >= 0 && max < min) {
                vrb[] vrbVarArr = (vrb[]) text.getSpans(max, min, vrb.class);
                int i3 = 0;
                for (int i4 = 0; i4 < 8; i4++) {
                    int i5 = e2[i4];
                    int i6 = max;
                    boolean z = true;
                    while (z && i6 < min) {
                        z = false;
                        for (int i7 = 0; i7 < vrbVarArr.length; i7++) {
                            vrb vrbVar = vrbVarArr[i7];
                            int i8 = vrbVar.b.a;
                            if ((i8 & 512) != 0) {
                                i8 |= 256;
                            }
                            if ((i8 & i5) != 0) {
                                int spanStart = text.getSpanStart(vrbVar);
                                int spanEnd = text.getSpanEnd(vrbVarArr[i7]);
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

    @Override // org.telegram.ui.Components.EditTextBoldCursor, kv3, android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        Layout layout;
        if (this.E == this.b2) {
            int v0 = ctb.v0(ctb.Jd, this.a2);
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
            ae4.g(e, true);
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
            v4Var.b(new s4(R.id.menu_spoiler, ve6.M0(2131744911, null)));
            v4Var.b(new s4(R.id.menu_bold, ve6.M0(2131753656, null)));
            v4Var.b(new s4(R.id.menu_italic, ve6.M0(2131748833, null)));
            v4Var.b(new s4(R.id.menu_mono, ve6.M0(2131748096, null)));
            v4Var.b(new s4(R.id.menu_strike, ve6.M0(2131744082, null)));
            v4Var.b(new s4(R.id.menu_underline, ve6.M0(2131743536, null)));
            v4Var.b(new s4(R.id.menu_link, ve6.M0(2131751701, null)));
            v4Var.b(new s4(R.id.menu_regular, ve6.M0(2131746056, null)));
            v4Var.b(new s4(R.id.menu_date, ve6.M0(2131750542, null)));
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
            ae4.g(e, true);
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
            ae4.g(e3, true);
        }
    }

    @Override // android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int i) {
        if (i == 16908322) {
            ClipData primaryClip = ((ClipboardManager) getContext().getSystemService("clipboard")).getPrimaryClip();
            if (primaryClip != null && primaryClip.getItemCount() == 1 && primaryClip.getDescription().hasMimeType("text/html")) {
                try {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ly2.a(primaryClip.getItemAt(0).getHtmlText()));
                    zw3.m(spannableStringBuilder, getPaint().getFontMetricsInt(), false, null, 0);
                    gm[] gmVarArr = (gm[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), gm.class);
                    if (gmVarArr != null) {
                        for (gm gmVar : gmVarArr) {
                            gmVar.applyFontMetrics(getPaint().getFontMetricsInt(), vl.f());
                        }
                    }
                    int max = Math.max(0, getSelectionStart());
                    int min = Math.min(getText().length(), getSelectionEnd());
                    g69[] g69VarArr = (g69[]) getText().getSpans(max, min, g69.class);
                    if (g69VarArr == null || g69VarArr.length <= 0) {
                        h69.c(spannableStringBuilder);
                    } else {
                        g69[] g69VarArr2 = (g69[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), g69.class);
                        for (int i2 = 0; i2 < g69VarArr2.length; i2++) {
                            spannableStringBuilder.removeSpan(g69VarArr2[i2]);
                            spannableStringBuilder.removeSpan(g69VarArr2[i2].a);
                        }
                    }
                    setText(getText().replace(max, min, spannableStringBuilder));
                    setSelection(spannableStringBuilder.length() + max, max + spannableStringBuilder.length());
                    return true;
                } catch (Exception e) {
                    ae4.g(e, true);
                }
            }
        } else {
            try {
                if (i == 16908321) {
                    int max2 = Math.max(0, getSelectionStart());
                    int min2 = Math.min(getText().length(), getSelectionEnd());
                    gl.g(getText().subSequence(max2, min2));
                    gl.X(getContext()).closeContextMenu();
                    bn4 bn4Var = this.Z0;
                    if (bn4Var != null) {
                        bn4Var.finish();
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
            ae4.g(th, true);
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

    public void setDelegate(ev3 ev3Var) {
        this.U1 = ev3Var;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public void setHintColor(int i) {
        super.setHintColor(i);
        this.T1 = i;
        invalidate();
    }

    public void setRightText(CharSequence charSequence) {
        this.P1 = new spb(charSequence, 16.0f, getTypeface());
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.view.View
    public ActionMode startActionMode(ActionMode.Callback callback) {
        return super.startActionMode(new av3(new dv3(this, callback), callback, (byte) 1));
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.view.View
    public ActionMode startActionMode(ActionMode.Callback callback, int i) {
        return super.startActionMode(new av3(new dv3(this, callback), callback, (byte) 1), i);
    }

    public void E() {
    }

    public void F() {
    }

    public void G(int i, int i2) {
    }
}

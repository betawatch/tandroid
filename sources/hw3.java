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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class hw3 extends EditTextBoldCursor implements sp4 {
    public static final int[] e2 = {1, 2, 4, 8, 16, 256, TLObject.FLAG_14, 32768};
    public String N1;
    public StaticLayout O1;
    public ysb P1;
    public int Q1;
    public int R1;
    public int S1;
    public int T1;
    public fw3 U1;
    public int V1;
    public int W1;
    public boolean X1;
    public int Y1;
    public boolean Z1;
    public final ewb a2;
    public int b2;
    public ce c2;
    public boolean d2;

    public hw3(Context context, ewb ewbVar) {
        super(context);
        this.V1 = -1;
        this.W1 = -1;
        this.a2 = ewbVar;
        int w0 = jwb.w0(jwb.Jd, ewbVar);
        this.b2 = w0;
        this.E = w0;
        addTextChangedListener(new d7(this, (byte) 17));
        setClipToPadding(true);
    }

    public final void B(cvb cvbVar) {
        int selectionEnd;
        int i = this.V1;
        if (i < 0 || (selectionEnd = this.W1) < 0) {
            i = getSelectionStart();
            selectionEnd = getSelectionEnd();
        } else {
            this.W1 = -1;
            this.V1 = -1;
        }
        rx6.f(cvbVar, i, selectionEnd, getText(), this.X1);
        if (cvbVar == null) {
            Editable text = getText();
            for (im2 im2Var : (im2[]) text.getSpans(i, selectionEnd, im2.class)) {
                text.removeSpan(im2Var);
            }
            p99[] p99VarArr = (p99[]) text.getSpans(i, selectionEnd, p99.class);
            for (int i2 = 0; i2 < p99VarArr.length; i2++) {
                text.removeSpan(p99VarArr[i2]);
                text.removeSpan(p99VarArr[i2].s);
                sl slVar = p99VarArr[i2].w;
                if (slVar != null) {
                    text.removeSpan(slVar);
                }
            }
            if (p99VarArr.length > 0) {
                g(true);
            }
        }
        fw3 fw3Var = this.U1;
        if (fw3Var != null) {
            fw3Var.l();
        }
    }

    public mgc C(String str) {
        return new mgc(str, null);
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
        gu3 gu3Var = new gu3(i, selectionEnd, this);
        uc ucVar = new uc((byte) 10);
        Pattern pattern = ck.a;
        if (context == null) {
            return;
        }
        byte b = 0;
        ewb ewbVar = this.a2;
        int i2 = jwb.j5;
        if (ewbVar != null) {
            x0 = ewbVar.g(i2);
            x02 = ewbVar.g(jwb.h5);
            ewbVar.g(jwb.yj);
            ewbVar.g(jwb.Cj);
            ewbVar.g(jwb.E8);
            ewbVar.g(jwb.G8);
            ewbVar.g(jwb.i6);
            ewbVar.g(jwb.Hi);
            ewbVar.g(jwb.Di);
            ewbVar.g(jwb.Fi);
        } else {
            x0 = jwb.x0(null, i2, false);
            x02 = jwb.x0(null, jwb.h5, false);
            jwb.x0(null, jwb.yj, false);
            jwb.x0(null, jwb.Cj, false);
            jwb.x0(null, jwb.E8, false);
            jwb.x0(null, jwb.G8, false);
            jwb.x0(null, jwb.i6, false);
            jwb.x0(null, jwb.Hi, false);
            jwb.x0(null, jwb.Di, false);
            jwb.x0(null, jwb.Fi, false);
        }
        int i3 = x0;
        int i4 = x02;
        xhd xhdVar = new xhd(context, ewbVar);
        ((vy0) xhdVar.a).u0 = false;
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i5 = calendar.get(1);
        ox7 ox7Var = new ox7(context, ewbVar);
        ox7Var.setTextColor(i3);
        ox7Var.setTextOffset(am.M(10.0f));
        ox7Var.setItemCount(5);
        ox7Var.setMinValue(1);
        ox7Var.setMaxValue(31);
        ox7Var.setWrapSelectorWheel(false);
        ox7Var.setFormatter(new ug((byte) 14));
        ox7 ox7Var2 = new ox7(context, ewbVar);
        ox7Var2.setTextColor(i3);
        ox7Var2.setTextOffset(-am.M(10.0f));
        ox7Var2.setItemCount(5);
        ox7Var2.setMinValue(0);
        ox7Var2.setMaxValue(ru7.N3);
        ox7Var2.setValue(ru7.E1);
        ox7Var2.setWrapSelectorWheel(false);
        ox7Var2.setFormatter(new ph(calendar, i5, b));
        ox7 ox7Var3 = new ox7(context, ewbVar);
        ox7Var3.setContentDescriptionCallback(new ub((byte) 1));
        ox7Var3.setWrapSelectorWheel(true);
        ox7Var3.setAllItemsCount(24);
        ox7Var3.setItemCount(5);
        ox7Var3.setTextColor(i3);
        ox7Var3.setTextOffset(am.M(10.0f));
        ox7Var3.setMinValue(0);
        ox7Var3.setMaxValue(23);
        ox7Var3.setFormatter(new ug((byte) 15));
        ox7 ox7Var4 = new ox7(context, ewbVar);
        ox7Var4.setContentDescriptionCallback(new ub((byte) 2));
        ox7Var4.setWrapSelectorWheel(true);
        ox7Var4.setAllItemsCount(60);
        ox7Var4.setItemCount(5);
        ox7Var4.setTextColor(i3);
        ox7Var4.setTextOffset(-am.M(10.0f));
        ox7Var4.setMinValue(0);
        ox7Var4.setMaxValue(59);
        ox7Var4.setValue(0);
        ox7Var4.setFormatter(new ug((byte) 16));
        calendar.setTimeInMillis(currentTimeMillis);
        ox7Var4.setValue(calendar.get(12));
        ox7Var3.setValue(calendar.get(11));
        ox7Var.setValue(calendar.get(5));
        ox7Var2.setValue(calendar.get(2) + ru7.E1);
        ysb ysbVar = new ysb(jh6.a0(null, null, 2131742260, "", "").trim(), 16.0f, null);
        ysbVar.o(am.M(100.0f));
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        ysbVar.a();
        ysbVar.l(1);
        ysbVar.m(i3);
        ysb ysbVar2 = new ysb(":", 18.0f, null);
        ysbVar2.o(am.M(100.0f));
        ysbVar2.a();
        ysbVar2.l(1);
        ysbVar2.a.setColor(i3);
        FrameLayout frameLayout = new FrameLayout(context);
        dj djVar = new dj(context, ox7Var2, ox7Var, ox7Var3, ox7Var4);
        djVar.setOrientation(1);
        frameLayout.addView(djVar, b1f.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        djVar.addView(frameLayout2, b1f.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(jh6.M0(2131745994, null));
        textView.setTextColor(i3);
        ku2.s(textView, 1, 20.0f);
        frameLayout2.addView(textView, b1f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new r8((byte) 11));
        h7 h7Var = new h7(context, ysbVar2, ox7Var4);
        h7Var.setOrientation(0);
        h7Var.setWeightSum(1.0f);
        djVar.addView(h7Var, b1f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        l61 l61Var = new l61(ewbVar, context, true);
        qh qhVar = new qh(l61Var, ox7Var, ox7Var2, ox7Var3, ox7Var4);
        h7Var.addView(ox7Var, b1f.l(0.2f, 0, ru7.s4));
        h7Var.addView(ox7Var2, b1f.l(0.4f, 0, ru7.s4));
        h7Var.addView(ox7Var3, b1f.l(0.2f, 0, ru7.s4));
        h7Var.addView(ox7Var4, b1f.l(0.2f, 0, ru7.s4));
        ox7Var.setOnValueChangedListener(qhVar);
        ox7Var2.setOnValueChangedListener(qhVar);
        ox7Var3.setOnValueChangedListener(qhVar);
        ox7Var4.setOnValueChangedListener(qhVar);
        boolean[] zArr = {true};
        l61Var.setPadding(am.M(34.0f), 0, am.M(34.0f), 0);
        l61Var.f();
        djVar.addView(l61Var, b1f.t(-1, 48, 83, 16, 15, 16, 16));
        l61Var.setOnClickListener(new rh(zArr, ox7Var, ox7Var2, ox7Var3, ox7Var4, gu3Var, new int[1], xhdVar));
        vy0 vy0Var = (vy0) xhdVar.a;
        vy0Var.N = frameLayout;
        vy0Var.show();
        vy0Var.setOnDismissListener(new h5(ucVar, zArr, (byte) 4));
        vy0Var.o0(i4);
        vy0Var.G(i4);
        ck.c(l61Var, ox7Var, ox7Var2, ox7Var3, ox7Var4);
    }

    public final void E(i92 i92Var) {
        int selectionEnd;
        int i = this.V1;
        if (i < 0 || (selectionEnd = this.W1) < 0) {
            i = getSelectionStart();
            selectionEnd = getSelectionEnd();
        } else {
            this.W1 = -1;
            this.V1 = -1;
        }
        J(jh6.M0(2131751703, null), jh6.M0(2131743491, null), "http://", true, this.d2, new n01(this, i, selectionEnd, i92Var));
    }

    public final boolean I(int i) {
        int selectionEnd;
        int selectionEnd2;
        if (i == R.id.menu_regular) {
            B(null);
            return true;
        }
        if (i == R.id.menu_bold) {
            bvb bvbVar = new bvb();
            bvbVar.a |= 1;
            B(new cvb(bvbVar, 0));
            return true;
        }
        byte b = 2;
        if (i == R.id.menu_italic) {
            bvb bvbVar2 = new bvb();
            bvbVar2.a |= 2;
            B(new cvb(bvbVar2, 0));
            return true;
        }
        if (i == R.id.menu_mono) {
            bvb bvbVar3 = new bvb();
            bvbVar3.a |= 4;
            B(new cvb(bvbVar3, 0));
            return true;
        }
        if (i == R.id.menu_link) {
            E(null);
            return true;
        }
        if (i == R.id.menu_strike) {
            bvb bvbVar4 = new bvb();
            bvbVar4.a |= 8;
            B(new cvb(bvbVar4, 0));
            return true;
        }
        if (i == R.id.menu_underline) {
            bvb bvbVar5 = new bvb();
            bvbVar5.a |= 16;
            B(new cvb(bvbVar5, 0));
            return true;
        }
        if (i == R.id.menu_spoiler) {
            bvb bvbVar6 = new bvb();
            bvbVar6.a |= 256;
            B(new cvb(bvbVar6, 0));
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
            int e = p99.e(getText(), i2, selectionEnd2, false);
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
        ewb resourceProvider = S != null ? S.getResourceProvider() : null;
        hcc hccVar = new hcc(context, null, false, false, 2, resourceProvider);
        ewb ewbVar = resourceProvider;
        hccVar.X1 = 1;
        hccVar.Y1 = new String[]{"formal", "neutral", "casual"};
        hccVar.Z1 = new String[]{"Formal", "Neutral", "Casual"};
        hccVar.b2 = true;
        hccVar.c2 = -1;
        ImageView imageView = new ImageView(context);
        hccVar.O1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        int i4 = jwb.G6;
        hxb.s(imageView, i4, ewbVar, PorterDuff.Mode.SRC_ATOP);
        pg0 f0 = jwb.f0(jwb.r1(0.1f, jwb.w0(i4, hccVar.H0)), 1, -1);
        dxb K = hxb.K(0.1f, i4);
        imageView.setBackground(f0);
        hxb.j(imageView, f0, null, K, ewbVar);
        hccVar.k1.addView(imageView, b1f.d(54, 54.0f, 85, 0.0f, 0.0f, 8.0f, 0.0f));
        n7f.b(imageView, 0.1f, 1.5f);
        imageView.setOnClickListener(new zbc(hccVar, b));
        String C0 = xbc.C0();
        hccVar.W1 = C0;
        if (C0 == null) {
            hccVar.W1 = hdc.j();
        }
        hccVar.B1 = false;
        hccVar.A1 = am.M(12.0f);
        int i5 = jwb.a7;
        hccVar.o0(jwb.w0(i5, hccVar.H0));
        FrameLayout frameLayout = new FrameLayout(context);
        hccVar.P1 = frameLayout;
        frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{jwb.r1(0.0f, jwb.w0(i5, hccVar.H0)), jwb.w0(i5, hccVar.H0), jwb.w0(i5, hccVar.H0)}));
        l61 l61Var = new l61(ewbVar, context, true);
        l61Var.setRoundRadius(24);
        hccVar.Q1 = l61Var;
        l61Var.setText(jh6.M0(2131747489, null));
        FrameLayout.LayoutParams d = b1f.d(-1, 48.0f, ru7.D1, 12.0f, 6.0f, 12.0f, 12.0f);
        int i6 = d.leftMargin;
        int i7 = hccVar.s0;
        d.leftMargin = i6 + i7;
        d.rightMargin += i7;
        frameLayout.addView(l61Var, d);
        hccVar.b.addView(frameLayout, b1f.e(-1, -2, 80));
        int i8 = hccVar.s0;
        int M = am.M(66.0f);
        ye9 ye9Var = hccVar.j1;
        ye9Var.setPadding(i8, 0, i8, M);
        ye9Var.setClipToPadding(false);
        ye9Var.y1();
        ye9Var.setOnItemClickListener(new l0(hccVar, ewbVar, (byte) 23));
        he3 he3Var = new he3();
        he3Var.m = false;
        he3Var.C = false;
        he3Var.o(r63.h);
        he3Var.n(350L);
        ye9Var.setItemAnimator(he3Var);
        hccVar.a2.O(false);
        hccVar.R1 = subSequence;
        q0f.b(subSequence.toString(), new cyb(hccVar, (byte) 4), new xpb((byte) 25), false);
        hccVar.U1 = new cw3(this, i3, selectionEnd);
        hccVar.show();
        setSelection(i3, selectionEnd);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r9v0, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    public final void J(String str, String str2, String str3, boolean z, boolean z2, gw3 gw3Var) {
        CharSequence charSequence;
        ewb ewbVar = this.a2;
        final byte b = 0;
        ?? heVar = z2 ? new he(0, ewbVar, getContext()) : new AlertDialog$Builder(0, ewbVar, getContext());
        ce ceVar = heVar.a;
        ceVar.S = str;
        ?? frameLayout = new FrameLayout(getContext());
        final gu0 gu0Var = new gu0(getContext(), (byte) 3);
        String str4 = str3 == null ? "" : str3;
        final byte b2 = 1;
        gu0Var.setTextSize(1, 18.0f);
        gu0Var.setText(str4);
        hxb.X(gu0Var, jwb.j5, ewbVar);
        gu0Var.setHintText(str2);
        hxb.l(gu0Var, 35, jwb.L6, ewbVar);
        gu0Var.setSingleLine(true);
        gu0Var.setFocusable(true);
        gu0Var.setTransformHintToHeader(true);
        hxb.F(gu0Var, jwb.k6, jwb.l6, jwb.p7, ewbVar);
        gu0Var.setImeOptions(6);
        gu0Var.setBackgroundDrawable(null);
        gu0Var.requestFocus();
        gu0Var.setPadding(0, 0, 0, 0);
        hxb.C(gu0Var, jwb.lg, ewbVar);
        hxb.l(gu0Var, 36, jwb.mg, ewbVar);
        frameLayout.addView(gu0Var, b1f.e(-1, -1, ru7.D1));
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 12.0f);
        textView.setTypeface(am.o());
        textView.setText(jh6.M0(2131747093, null));
        textView.setPadding(am.M(10.0f), 0, am.M(10.0f), 0);
        textView.setGravity(17);
        int i = jwb.o6;
        int w0 = jwb.w0(i, ewbVar);
        hxb.X(textView, i, ewbVar);
        int M = am.M(6.0f);
        int r1 = jwb.r1(0.12f, w0);
        int r12 = jwb.r1(0.15f, w0);
        pg0 i0 = jwb.i0(M, M, M, M, r1, r12, r12);
        dxb K = hxb.K(0.12f, i);
        dxb K2 = hxb.K(0.15f, i);
        textView.setBackground(i0);
        hxb.j(textView, i0, K, K2, ewbVar);
        n7f.b(textView, 0.1f, 1.5f);
        frameLayout.addView(textView, b1f.d(-2, 26.0f, 21, 0.0f, 0.0f, 24.0f, 3.0f));
        textView.setVisibility(z ? 0 : 8);
        ig7 ig7Var = new ig7((Object) this, z, (Object) gu0Var, (Object) str4, (Object) textView, (byte) 10);
        textView.setOnClickListener(new c0(this, gu0Var, ig7Var, (byte) 27));
        gu0Var.addTextChangedListener(new d7(ig7Var, (byte) 18));
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
        if (z && TextUtils.equals(str4, "http://") && clipboardManager != null && clipboardManager.hasPrimaryClip()) {
            try {
                charSequence = clipboardManager.getPrimaryClip().getItemAt(0).coerceToText(getContext());
            } catch (Exception e) {
                lf4.g(e, true);
                charSequence = null;
            }
            if (charSequence != null) {
                gu0Var.setText(charSequence);
                gu0Var.setSelection(0, gu0Var.getText().length());
            }
        }
        ig7Var.run();
        heVar.n(frameLayout);
        heVar.j(jh6.M0(2131747489, null), new l92((Object) gw3Var, (Object) gu0Var, (byte) 28));
        heVar.g(jh6.M0(2131752564, null), null);
        if (z2) {
            this.c2 = ceVar;
            ceVar.setOnDismissListener(new o1(this, (byte) 19));
            this.c2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: dw3
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b3 = b;
                    gu0 gu0Var2 = gu0Var;
                    switch (b3) {
                        case 0:
                            gu0Var2.requestFocus();
                            am.H3(gu0Var2);
                            break;
                        default:
                            gu0Var2.requestFocus();
                            am.H3(gu0Var2);
                            break;
                    }
                }
            });
            this.c2.r(250L);
        } else {
            heVar.o().setOnShowListener(new DialogInterface.OnShowListener() { // from class: dw3
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b3 = b2;
                    gu0 gu0Var2 = gu0Var;
                    switch (b3) {
                        case 0:
                            gu0Var2.requestFocus();
                            am.H3(gu0Var2);
                            break;
                        default:
                            gu0Var2.requestFocus();
                            am.H3(gu0Var2);
                            break;
                    }
                }
            });
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) gu0Var.getLayoutParams();
        if (marginLayoutParams != null) {
            if (marginLayoutParams instanceof FrameLayout.LayoutParams) {
                ((FrameLayout.LayoutParams) marginLayoutParams).gravity = 1;
            }
            int M2 = am.M(24.0f);
            marginLayoutParams.leftMargin = M2;
            marginLayoutParams.rightMargin = M2;
            marginLayoutParams.height = am.M(36.0f);
            gu0Var.setLayoutParams(marginLayoutParams);
        }
        gu0Var.setSelection(0, gu0Var.getText().length());
    }

    @Override // sp4
    public void a(int i, int i2, int i3) {
        int min;
        Editable text = getText();
        if (text == null || i2 < 0 || i3 < 0 || i2 >= i3 || i2 >= (min = Math.min(i3, text.length()))) {
            return;
        }
        bvb bvbVar = new bvb();
        bvbVar.a = i;
        rx6.f(new cvb(bvbVar, 0), i2, min, text, true);
        if ((i & 256) != 0) {
            h();
        }
        fw3 fw3Var = this.U1;
        if (fw3Var != null) {
            fw3Var.l();
        }
    }

    @Override // sp4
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
        for (cvb cvbVar : (cvb[]) text.getSpans(i2, min, cvb.class)) {
            bvb bvbVar = cvbVar.b;
            int i5 = bvbVar.a;
            if ((i5 & i) != 0) {
                int spanStart = text.getSpanStart(cvbVar);
                int spanEnd = text.getSpanEnd(cvbVar);
                text.removeSpan(cvbVar);
                if (spanStart < i2) {
                    text.setSpan(new cvb(new bvb(bvbVar), 0), spanStart, i2, 33);
                }
                if (spanEnd > min) {
                    text.setSpan(new cvb(new bvb(bvbVar), 0), min, spanEnd, 33);
                }
                int max = Math.max(spanStart, i2);
                int min2 = Math.min(spanEnd, min);
                int i6 = i5 & (~i);
                if (i6 != 0 && max < min2) {
                    bvb bvbVar2 = new bvb(bvbVar);
                    bvbVar2.a = i6;
                    text.setSpan(new cvb(bvbVar2, 0), max, min2, 33);
                }
            }
        }
        if (i4 != 0) {
            h();
        }
        fw3 fw3Var = this.U1;
        if (fw3Var != null) {
            fw3Var.l();
        }
    }

    @Override // sp4
    public int c(int i, int i2) {
        Editable text = getText();
        if (text != null) {
            int max = Math.max(0, i);
            int min = Math.min(i2, text.length());
            if (max >= 0 && min >= 0 && max < min) {
                cvb[] cvbVarArr = (cvb[]) text.getSpans(max, min, cvb.class);
                int i3 = 0;
                for (int i4 = 0; i4 < 8; i4++) {
                    int i5 = e2[i4];
                    int i6 = max;
                    boolean z = true;
                    while (z && i6 < min) {
                        z = false;
                        for (int i7 = 0; i7 < cvbVarArr.length; i7++) {
                            cvb cvbVar = cvbVarArr[i7];
                            int i8 = cvbVar.b.a;
                            if ((i8 & 512) != 0) {
                                i8 |= 256;
                            }
                            if ((i8 & i5) != 0) {
                                int spanStart = text.getSpanStart(cvbVar);
                                int spanEnd = text.getSpanEnd(cvbVarArr[i7]);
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

    @Override // org.telegram.ui.Components.EditTextBoldCursor, mw3, android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        Layout layout;
        if (this.E == this.b2) {
            int w0 = jwb.w0(jwb.Jd, this.a2);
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
            lf4.g(e, true);
        }
        if (this.P1 == null || length() == 0 || (layout = getLayout()) == null || layout.getLineCount() <= 0) {
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            this.P1.c(layout.getLineRight(0), (getHeight() / 2.0f) + am.M(1.0f), 1.0f, this.T1, canvas2);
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
            v4Var.b(new s4(R.id.menu_spoiler, jh6.M0(2131744838, null)));
            v4Var.b(new s4(R.id.menu_bold, jh6.M0(2131753658, null)));
            v4Var.b(new s4(R.id.menu_italic, jh6.M0(2131748817, null)));
            v4Var.b(new s4(R.id.menu_mono, jh6.M0(2131748077, null)));
            v4Var.b(new s4(R.id.menu_strike, jh6.M0(2131744009, null)));
            v4Var.b(new s4(R.id.menu_underline, jh6.M0(2131743463, null)));
            v4Var.b(new s4(R.id.menu_link, jh6.M0(2131751703, null)));
            v4Var.b(new s4(R.id.menu_regular, jh6.M0(2131745995, null)));
            v4Var.b(new s4(R.id.menu_date, jh6.M0(2131750544, null)));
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
            setMeasuredDimension(View.MeasureSpec.getSize(i), am.M(51.0f));
            lf4.g(e, true);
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
            this.S1 = ((getMeasuredHeight() - this.O1.getLineBottom(0)) / 2) + am.M(0.5f);
        } catch (Exception e3) {
            lf4.g(e3, true);
        }
    }

    @Override // android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int i) {
        if (i == 16908322) {
            ClipData primaryClip = ((ClipboardManager) getContext().getSystemService("clipboard")).getPrimaryClip();
            if (primaryClip != null && primaryClip.getItemCount() == 1 && primaryClip.getDescription().hasMimeType("text/html")) {
                try {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(lz2.a(primaryClip.getItemAt(0).getHtmlText()));
                    ay3.m(spannableStringBuilder, getPaint().getFontMetricsInt(), false, null, 0);
                    an[] anVarArr = (an[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), an.class);
                    if (anVarArr != null) {
                        for (an anVar : anVarArr) {
                            anVar.applyFontMetrics(getPaint().getFontMetricsInt(), pm.f());
                        }
                    }
                    int max = Math.max(0, getSelectionStart());
                    int min = Math.min(getText().length(), getSelectionEnd());
                    o99[] o99VarArr = (o99[]) getText().getSpans(max, min, o99.class);
                    if (o99VarArr == null || o99VarArr.length <= 0) {
                        p99.c(spannableStringBuilder);
                    } else {
                        o99[] o99VarArr2 = (o99[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), o99.class);
                        for (int i2 = 0; i2 < o99VarArr2.length; i2++) {
                            spannableStringBuilder.removeSpan(o99VarArr2[i2]);
                            spannableStringBuilder.removeSpan(o99VarArr2[i2].a);
                        }
                    }
                    setText(getText().replace(max, min, spannableStringBuilder));
                    setSelection(spannableStringBuilder.length() + max, max + spannableStringBuilder.length());
                    return true;
                } catch (Exception e) {
                    lf4.g(e, true);
                }
            }
        } else {
            try {
                if (i == 16908321) {
                    int max2 = Math.max(0, getSelectionStart());
                    int min2 = Math.min(getText().length(), getSelectionEnd());
                    am.g(getText().subSequence(max2, min2));
                    am.X(getContext()).closeContextMenu();
                    jo4 jo4Var = this.Z0;
                    if (jo4Var != null) {
                        jo4Var.finish();
                    }
                    setSelection(max2, min2);
                    return true;
                }
                if (i == 16908320) {
                    int max3 = Math.max(0, getSelectionStart());
                    int min3 = Math.min(getText().length(), getSelectionEnd());
                    am.g(getText().subSequence(max3, min3));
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
            lf4.g(th, true);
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

    public void setDelegate(fw3 fw3Var) {
        this.U1 = fw3Var;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public void setHintColor(int i) {
        super.setHintColor(i);
        this.T1 = i;
        invalidate();
    }

    public void setRightText(CharSequence charSequence) {
        this.P1 = new ysb(charSequence, 16.0f, getTypeface());
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.view.View
    public ActionMode startActionMode(ActionMode.Callback callback) {
        return super.startActionMode(new bw3(new ew3(this, callback), callback, (byte) 1));
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.view.View
    public ActionMode startActionMode(ActionMode.Callback callback, int i) {
        return super.startActionMode(new bw3(new ew3(this, callback), callback, (byte) 1), i);
    }

    public void F() {
    }

    public void G() {
    }

    public void H(int i, int i2) {
    }
}

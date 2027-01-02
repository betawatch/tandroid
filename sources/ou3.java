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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class ou3 extends EditTextBoldCursor implements xm4 {
    public static final int[] h2 = {1, 2, 4, 8, 16, 256, TLObject.FLAG_14, 32768};
    public String Q1;
    public StaticLayout R1;
    public tre S1;
    public int T1;
    public int U1;
    public int V1;
    public int W1;
    public mu3 X1;
    public int Y1;
    public int Z1;
    public boolean a2;
    public int b2;
    public boolean c2;
    public final ave d2;
    public int e2;
    public bf f2;
    public boolean g2;

    public ou3(Context context, ave aveVar) {
        super(context);
        this.Y1 = -1;
        this.Z1 = -1;
        this.d2 = aveVar;
        int u0 = eve.u0(eve.Dd, aveVar);
        this.e2 = u0;
        this.H = u0;
        addTextChangedListener(new u(this, (byte) 23));
        setClipToPadding(true);
    }

    public final void B(vte vteVar) {
        int selectionEnd;
        int i = this.Y1;
        if (i < 0 || (selectionEnd = this.Z1) < 0) {
            i = getSelectionStart();
            selectionEnd = getSelectionEnd();
        } else {
            this.Z1 = -1;
            this.Y1 = -1;
        }
        ut6.f(vteVar, i, selectionEnd, getText(), this.a2);
        if (vteVar == null) {
            Editable text = getText();
            for (uj2 uj2Var : (uj2[]) text.getSpans(i, selectionEnd, uj2.class)) {
                text.removeSpan(uj2Var);
            }
            d39[] d39VarArr = (d39[]) text.getSpans(i, selectionEnd, d39.class);
            for (int i2 = 0; i2 < d39VarArr.length; i2++) {
                text.removeSpan(d39VarArr[i2]);
                text.removeSpan(d39VarArr[i2].s);
                hm hmVar = d39VarArr[i2].w;
                if (hmVar != null) {
                    text.removeSpan(hmVar);
                }
            }
            if (d39VarArr.length > 0) {
                g(true);
            }
        }
        mu3 mu3Var = this.X1;
        if (mu3Var != null) {
            mu3Var.i();
        }
    }

    public fff C(String str) {
        return new fff(str, null);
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
        ms3 ms3Var = new ms3(i, selectionEnd, this);
        ud udVar = new ud((byte) 10);
        Pattern pattern = sk.a;
        if (context == null) {
            return;
        }
        byte b = 0;
        ave aveVar = this.d2;
        int i2 = eve.d5;
        if (aveVar != null) {
            v0 = aveVar.f(i2);
            v02 = aveVar.f(eve.b5);
            aveVar.f(eve.sj);
            aveVar.f(eve.wj);
            aveVar.f(eve.y8);
            aveVar.f(eve.A8);
            aveVar.f(eve.c6);
            aveVar.f(eve.Bi);
            aveVar.f(eve.xi);
            aveVar.f(eve.zi);
        } else {
            v0 = eve.v0(null, i2, false);
            v02 = eve.v0(null, eve.b5, false);
            eve.v0(null, eve.sj, false);
            eve.v0(null, eve.wj, false);
            eve.v0(null, eve.y8, false);
            eve.v0(null, eve.A8, false);
            eve.v0(null, eve.c6, false);
            eve.v0(null, eve.Bi, false);
            eve.v0(null, eve.xi, false);
            eve.v0(null, eve.zi, false);
        }
        int i3 = v0;
        int i4 = v02;
        t25 t25Var = new t25(context, aveVar);
        ((ny0) t25Var.a).x0 = false;
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i5 = calendar.get(1);
        gt7 gt7Var = new gt7(context, aveVar);
        gt7Var.setTextColor(i3);
        gt7Var.setTextOffset(pm.M(10.0f));
        gt7Var.setItemCount(5);
        gt7Var.setMinValue(1);
        gt7Var.setMaxValue(31);
        gt7Var.setWrapSelectorWheel(false);
        gt7Var.setFormatter(new wh((byte) 15));
        gt7 gt7Var2 = new gt7(context, aveVar);
        gt7Var2.setTextColor(i3);
        gt7Var2.setTextOffset(-pm.M(10.0f));
        gt7Var2.setItemCount(5);
        gt7Var2.setMinValue(0);
        gt7Var2.setMaxValue(jq7.O3);
        gt7Var2.setValue(jq7.E1);
        gt7Var2.setWrapSelectorWheel(false);
        gt7Var2.setFormatter(new ri(calendar, i5, b));
        gt7 gt7Var3 = new gt7(context, aveVar);
        gt7Var3.setContentDescriptionCallback(new vb((byte) 1));
        gt7Var3.setWrapSelectorWheel(true);
        gt7Var3.setAllItemsCount(24);
        gt7Var3.setItemCount(5);
        gt7Var3.setTextColor(i3);
        gt7Var3.setTextOffset(pm.M(10.0f));
        gt7Var3.setMinValue(0);
        gt7Var3.setMaxValue(23);
        gt7Var3.setFormatter(new wh((byte) 16));
        gt7 gt7Var4 = new gt7(context, aveVar);
        gt7Var4.setContentDescriptionCallback(new vb((byte) 2));
        gt7Var4.setWrapSelectorWheel(true);
        gt7Var4.setAllItemsCount(60);
        gt7Var4.setItemCount(5);
        gt7Var4.setTextColor(i3);
        gt7Var4.setTextOffset(-pm.M(10.0f));
        gt7Var4.setMinValue(0);
        gt7Var4.setMaxValue(59);
        gt7Var4.setValue(0);
        gt7Var4.setFormatter(new wh((byte) 17));
        calendar.setTimeInMillis(currentTimeMillis);
        gt7Var4.setValue(calendar.get(12));
        gt7Var3.setValue(calendar.get(11));
        gt7Var.setValue(calendar.get(5));
        gt7Var2.setValue(calendar.get(2) + jq7.E1);
        tre treVar = new tre(md6.a0(null, null, 2131742030, "", "").trim(), 16.0f, null);
        treVar.o(pm.M(100.0f));
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        treVar.a();
        treVar.l(1);
        treVar.m(i3);
        tre treVar2 = new tre(":", 18.0f, null);
        treVar2.o(pm.M(100.0f));
        treVar2.a();
        treVar2.l(1);
        treVar2.a.setColor(i3);
        FrameLayout frameLayout = new FrameLayout(context);
        wj wjVar = new wj(context, gt7Var2, gt7Var, gt7Var3, gt7Var4);
        wjVar.setOrientation(1);
        frameLayout.addView(wjVar, f2i.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        wjVar.addView(frameLayout2, f2i.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(md6.M0(2131745867, null));
        textView.setTextColor(i3);
        sr2.s(textView, 1, 20.0f);
        frameLayout2.addView(textView, f2i.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 11));
        h7 h7Var = new h7(context, treVar2, gt7Var4);
        h7Var.setOrientation(0);
        h7Var.setWeightSum(1.0f);
        wjVar.addView(h7Var, f2i.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        e61 e61Var = new e61(aveVar, context, true);
        ti tiVar = new ti(e61Var, gt7Var, gt7Var2, gt7Var3, gt7Var4);
        h7Var.addView(gt7Var, f2i.l(0.2f, 0, jq7.s4));
        h7Var.addView(gt7Var2, f2i.l(0.4f, 0, jq7.s4));
        h7Var.addView(gt7Var3, f2i.l(0.2f, 0, jq7.s4));
        h7Var.addView(gt7Var4, f2i.l(0.2f, 0, jq7.s4));
        gt7Var.setOnValueChangedListener(tiVar);
        gt7Var2.setOnValueChangedListener(tiVar);
        gt7Var3.setOnValueChangedListener(tiVar);
        gt7Var4.setOnValueChangedListener(tiVar);
        boolean[] zArr = {true};
        e61Var.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
        e61Var.f();
        wjVar.addView(e61Var, f2i.t(-1, 48, 83, 16, 15, 16, 16));
        e61Var.setOnClickListener(new ui(zArr, gt7Var, gt7Var2, gt7Var3, gt7Var4, ms3Var, new int[1], t25Var));
        ny0 ny0Var = (ny0) t25Var.a;
        ny0Var.Q = frameLayout;
        ny0Var.show();
        ny0Var.setOnDismissListener(new j5(udVar, zArr, (byte) 4));
        ny0Var.p0(i4);
        ny0Var.E(i4);
        sk.c(e61Var, gt7Var, gt7Var2, gt7Var3, gt7Var4);
    }

    public final void E(f72 f72Var) {
        int selectionEnd;
        int i = this.Y1;
        if (i < 0 || (selectionEnd = this.Z1) < 0) {
            i = getSelectionStart();
            selectionEnd = getSelectionEnd();
        } else {
            this.Z1 = -1;
            this.Y1 = -1;
        }
        J(md6.M0(2131751667, null), md6.M0(2131743268, null), "http://", true, this.g2, new g01(this, i, selectionEnd, f72Var));
    }

    public final boolean I(int i) {
        int selectionEnd;
        int selectionEnd2;
        if (i == R.id.menu_regular) {
            B(null);
            return true;
        }
        if (i == R.id.menu_bold) {
            ute uteVar = new ute();
            uteVar.a |= 1;
            B(new vte(uteVar, 0));
            return true;
        }
        byte b = 2;
        if (i == R.id.menu_italic) {
            ute uteVar2 = new ute();
            uteVar2.a |= 2;
            B(new vte(uteVar2, 0));
            return true;
        }
        if (i == R.id.menu_mono) {
            ute uteVar3 = new ute();
            uteVar3.a |= 4;
            B(new vte(uteVar3, 0));
            return true;
        }
        if (i == R.id.menu_link) {
            E(null);
            return true;
        }
        if (i == R.id.menu_strike) {
            ute uteVar4 = new ute();
            uteVar4.a |= 8;
            B(new vte(uteVar4, 0));
            return true;
        }
        if (i == R.id.menu_underline) {
            ute uteVar5 = new ute();
            uteVar5.a |= 16;
            B(new vte(uteVar5, 0));
            return true;
        }
        if (i == R.id.menu_spoiler) {
            ute uteVar6 = new ute();
            uteVar6.a |= 256;
            B(new vte(uteVar6, 0));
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
            int e = d39.e(getText(), i2, selectionEnd2, false);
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
        ave resourceProvider = T != null ? T.getResourceProvider() : null;
        abf abfVar = new abf(context, null, false, false, 2, resourceProvider);
        ave aveVar = resourceProvider;
        abfVar.a2 = 1;
        abfVar.b2 = new String[]{"formal", "neutral", "casual"};
        abfVar.c2 = new String[]{"Formal", "Neutral", "Casual"};
        abfVar.e2 = true;
        abfVar.f2 = -1;
        ImageView imageView = new ImageView(context);
        abfVar.R1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        int i4 = eve.A6;
        fwe.s(imageView, i4, aveVar, PorterDuff.Mode.SRC_ATOP);
        km9 d0 = eve.d0(eve.q1(0.1f, eve.u0(i4, abfVar.K0)), 1, -1);
        bwe K = fwe.K(0.1f, i4);
        imageView.setBackground(d0);
        fwe.j(imageView, d0, null, K, aveVar);
        abfVar.n1.addView(imageView, f2i.d(54, 54.0f, 85, 0.0f, 0.0f, 8.0f, 0.0f));
        bai.b(imageView, 0.1f, 1.5f);
        imageView.setOnClickListener(new saf(abfVar, b));
        String E0 = qaf.E0();
        abfVar.Z1 = E0;
        if (E0 == null) {
            abfVar.Z1 = fcf.l();
        }
        abfVar.E1 = false;
        abfVar.D1 = pm.M(12.0f);
        int i5 = eve.U6;
        abfVar.p0(eve.u0(i5, abfVar.K0));
        FrameLayout frameLayout = new FrameLayout(context);
        abfVar.S1 = frameLayout;
        frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{eve.q1(0.0f, eve.u0(i5, abfVar.K0)), eve.u0(i5, abfVar.K0), eve.u0(i5, abfVar.K0)}));
        e61 e61Var = new e61(aveVar, context, true);
        e61Var.setRoundRadius(24);
        abfVar.T1 = e61Var;
        e61Var.setText(md6.M0(2131747363, null));
        FrameLayout.LayoutParams d = f2i.d(-1, 48.0f, jq7.D1, 12.0f, 6.0f, 12.0f, 12.0f);
        int i6 = d.leftMargin;
        int i7 = abfVar.v0;
        d.leftMargin = i6 + i7;
        d.rightMargin += i7;
        frameLayout.addView(e61Var, d);
        abfVar.b.addView(frameLayout, f2i.e(-1, -2, 80));
        int i8 = abfVar.v0;
        int M = pm.M(66.0f);
        a89 a89Var = abfVar.m1;
        a89Var.setPadding(i8, 0, i8, M);
        a89Var.setClipToPadding(false);
        a89Var.z1();
        a89Var.setOnItemClickListener(new k0(abfVar, aveVar, (byte) 23));
        wb3 wb3Var = new wb3();
        wb3Var.m = false;
        wb3Var.C = false;
        wb3Var.o(q33.h);
        wb3Var.n(350L);
        a89Var.setItemAnimator(wb3Var);
        abfVar.d2.O(false);
        abfVar.U1 = subSequence;
        Pattern pattern = q06.a;
        q06.b(subSequence.toString(), new d4b((Object) abfVar, (byte) 17), new o7f((byte) 4), false);
        abfVar.X1 = new iu3(this, i3, selectionEnd);
        abfVar.show();
        setSelection(i3, selectionEnd);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r9v0, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    public final void J(String str, String str2, String str3, boolean z, boolean z2, nu3 nu3Var) {
        CharSequence charSequence;
        ave aveVar = this.d2;
        final byte b = 0;
        ?? gfVar = z2 ? new gf(0, aveVar, getContext()) : new AlertDialog$Builder(0, aveVar, getContext());
        bf bfVar = gfVar.a;
        bfVar.V = str;
        ?? frameLayout = new FrameLayout(getContext());
        final yc ycVar = new yc(getContext(), (byte) 4);
        String str4 = str3 == null ? "" : str3;
        final byte b2 = 1;
        ycVar.setTextSize(1, 18.0f);
        ycVar.setText(str4);
        fwe.X(ycVar, eve.d5, aveVar);
        ycVar.setHintText(str2);
        fwe.l(ycVar, 35, eve.F6, aveVar);
        ycVar.setSingleLine(true);
        ycVar.setFocusable(true);
        ycVar.setTransformHintToHeader(true);
        fwe.F(ycVar, eve.e6, eve.f6, eve.j7, aveVar);
        ycVar.setImeOptions(6);
        ycVar.setBackgroundDrawable(null);
        ycVar.requestFocus();
        ycVar.setPadding(0, 0, 0, 0);
        fwe.C(ycVar, eve.fg, aveVar);
        fwe.l(ycVar, 36, eve.gg, aveVar);
        frameLayout.addView(ycVar, f2i.e(-1, -1, jq7.D1));
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 12.0f);
        textView.setTypeface(pm.o());
        textView.setText(md6.M0(2131746967, null));
        textView.setPadding(pm.M(10.0f), 0, pm.M(10.0f), 0);
        textView.setGravity(17);
        int i = eve.i6;
        int u0 = eve.u0(i, aveVar);
        fwe.X(textView, i, aveVar);
        int M = pm.M(6.0f);
        int q1 = eve.q1(0.12f, u0);
        int q12 = eve.q1(0.15f, u0);
        km9 h0 = eve.h0(M, M, M, M, q1, q12, q12);
        bwe K = fwe.K(0.12f, i);
        bwe K2 = fwe.K(0.15f, i);
        textView.setBackground(h0);
        fwe.j(textView, h0, K, K2, aveVar);
        bai.b(textView, 0.1f, 1.5f);
        frameLayout.addView(textView, f2i.d(-2, 26.0f, 21, 0.0f, 0.0f, 24.0f, 3.0f));
        textView.setVisibility(z ? 0 : 8);
        fb7 fb7Var = new fb7((Object) this, z, (Object) ycVar, (Object) str4, (Object) textView, (byte) 10);
        textView.setOnClickListener(new b0(this, ycVar, fb7Var, (byte) 27));
        ycVar.addTextChangedListener(new u(fb7Var, (byte) 24));
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
        if (z && TextUtils.equals(str4, "http://") && clipboardManager != null && clipboardManager.hasPrimaryClip()) {
            try {
                charSequence = clipboardManager.getPrimaryClip().getItemAt(0).coerceToText(getContext());
            } catch (Exception e) {
                xc4.g(e, true);
                charSequence = null;
            }
            if (charSequence != null) {
                ycVar.setText(charSequence);
                ycVar.setSelection(0, ycVar.getText().length());
            }
        }
        fb7Var.run();
        gfVar.n(frameLayout);
        gfVar.j(md6.M0(2131747363, null), new ju3(nu3Var, ycVar, b));
        gfVar.g(md6.M0(2131752532, null), null);
        if (z2) {
            this.f2 = bfVar;
            bfVar.setOnDismissListener(new n1(this, (byte) 19));
            this.f2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: ku3
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b3 = b;
                    yc ycVar2 = ycVar;
                    switch (b3) {
                        case 0:
                            ycVar2.requestFocus();
                            pm.J3(ycVar2);
                            break;
                        default:
                            ycVar2.requestFocus();
                            pm.J3(ycVar2);
                            break;
                    }
                }
            });
            this.f2.r(250L);
        } else {
            gfVar.o().setOnShowListener(new DialogInterface.OnShowListener() { // from class: ku3
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b3 = b2;
                    yc ycVar2 = ycVar;
                    switch (b3) {
                        case 0:
                            ycVar2.requestFocus();
                            pm.J3(ycVar2);
                            break;
                        default:
                            ycVar2.requestFocus();
                            pm.J3(ycVar2);
                            break;
                    }
                }
            });
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ycVar.getLayoutParams();
        if (marginLayoutParams != null) {
            if (marginLayoutParams instanceof FrameLayout.LayoutParams) {
                ((FrameLayout.LayoutParams) marginLayoutParams).gravity = 1;
            }
            int M2 = pm.M(24.0f);
            marginLayoutParams.leftMargin = M2;
            marginLayoutParams.rightMargin = M2;
            marginLayoutParams.height = pm.M(36.0f);
            ycVar.setLayoutParams(marginLayoutParams);
        }
        ycVar.setSelection(0, ycVar.getText().length());
    }

    public void a(int i, int i2, int i3) {
        int min;
        Editable text = getText();
        if (text == null || i2 < 0 || i3 < 0 || i2 >= i3 || i2 >= (min = Math.min(i3, text.length()))) {
            return;
        }
        ute uteVar = new ute();
        uteVar.a = i;
        ut6.f(new vte(uteVar, 0), i2, min, text, true);
        if ((i & 256) != 0) {
            h();
        }
        mu3 mu3Var = this.X1;
        if (mu3Var != null) {
            mu3Var.i();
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
        for (vte vteVar : (vte[]) text.getSpans(i2, min, vte.class)) {
            ute uteVar = vteVar.b;
            int i5 = uteVar.a;
            if ((i5 & i) != 0) {
                int spanStart = text.getSpanStart(vteVar);
                int spanEnd = text.getSpanEnd(vteVar);
                text.removeSpan(vteVar);
                if (spanStart < i2) {
                    text.setSpan(new vte(new ute(uteVar), 0), spanStart, i2, 33);
                }
                if (spanEnd > min) {
                    text.setSpan(new vte(new ute(uteVar), 0), min, spanEnd, 33);
                }
                int max = Math.max(spanStart, i2);
                int min2 = Math.min(spanEnd, min);
                int i6 = i5 & (~i);
                if (i6 != 0 && max < min2) {
                    ute uteVar2 = new ute(uteVar);
                    uteVar2.a = i6;
                    text.setSpan(new vte(uteVar2, 0), max, min2, 33);
                }
            }
        }
        if (i4 != 0) {
            h();
        }
        mu3 mu3Var = this.X1;
        if (mu3Var != null) {
            mu3Var.i();
        }
    }

    public int c(int i, int i2) {
        Editable text = getText();
        if (text != null) {
            int max = Math.max(0, i);
            int min = Math.min(i2, text.length());
            if (max >= 0 && min >= 0 && max < min) {
                vte[] vteVarArr = (vte[]) text.getSpans(max, min, vte.class);
                int i3 = 0;
                for (int i4 = 0; i4 < 8; i4++) {
                    int i5 = h2[i4];
                    int i6 = max;
                    boolean z = true;
                    while (z && i6 < min) {
                        z = false;
                        for (int i7 = 0; i7 < vteVarArr.length; i7++) {
                            vte vteVar = vteVarArr[i7];
                            int i8 = vteVar.b.a;
                            if ((i8 & 512) != 0) {
                                i8 |= 256;
                            }
                            if ((i8 & i5) != 0) {
                                int spanStart = text.getSpanStart(vteVar);
                                int spanEnd = text.getSpanEnd(vteVarArr[i7]);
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

    @Override // org.telegram.ui.Components.EditTextBoldCursor, su3, android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        Layout layout;
        if (this.H == this.e2) {
            int u0 = eve.u0(eve.Dd, this.d2);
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
            xc4.g(e, true);
        }
        if (this.S1 == null || length() == 0 || (layout = getLayout()) == null || layout.getLineCount() <= 0) {
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            this.S1.c(layout.getLineRight(0), (getHeight() / 2.0f) + pm.M(1.0f), 1.0f, this.W1, canvas2);
        }
        canvas2.restore();
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        x4 x4Var = new x4(accessibilityNodeInfo);
        if (!TextUtils.isEmpty(this.Q1)) {
            x4Var.l(this.Q1);
        }
        ArrayList d = x4Var.d();
        int size = d.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            u4 u4Var = (u4) d.get(i);
            if (u4Var.a() == 268435456) {
                x4Var.a.removeAction((AccessibilityNodeInfo.AccessibilityAction) u4Var.a);
                break;
            }
            i++;
        }
        if (hasSelection()) {
            x4Var.b(new u4(R.id.menu_spoiler, md6.M0(2131744679, null)));
            x4Var.b(new u4(R.id.menu_bold, md6.M0(2131753626, null)));
            x4Var.b(new u4(R.id.menu_italic, md6.M0(2131748729, null)));
            x4Var.b(new u4(R.id.menu_mono, md6.M0(2131747951, null)));
            x4Var.b(new u4(R.id.menu_strike, md6.M0(2131743788, null)));
            x4Var.b(new u4(R.id.menu_underline, md6.M0(2131743240, null)));
            x4Var.b(new u4(R.id.menu_link, md6.M0(2131751667, null)));
            x4Var.b(new u4(R.id.menu_regular, md6.M0(2131745868, null)));
            x4Var.b(new u4(R.id.menu_date, md6.M0(2131750508, null)));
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
            setMeasuredDimension(View.MeasureSpec.getSize(i), pm.M(51.0f));
            xc4.g(e, true);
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
            this.V1 = ((getMeasuredHeight() - this.R1.getLineBottom(0)) / 2) + pm.M(0.5f);
        } catch (Exception e2) {
            xc4.g(e2, true);
        }
    }

    @Override // android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int i) {
        if (i == 16908322) {
            ClipData primaryClip = ((ClipboardManager) getContext().getSystemService("clipboard")).getPrimaryClip();
            if (primaryClip != null && primaryClip.getItemCount() == 1 && primaryClip.getDescription().hasMimeType("text/html")) {
                try {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(dj0.l(primaryClip.getItemAt(0).getHtmlText()));
                    lw3.m(spannableStringBuilder, getPaint().getFontMetricsInt(), false, null, 0);
                    pn[] pnVarArr = (pn[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), pn.class);
                    if (pnVarArr != null) {
                        for (pn pnVar : pnVarArr) {
                            pnVar.applyFontMetrics(getPaint().getFontMetricsInt(), en.f());
                        }
                    }
                    int max = Math.max(0, getSelectionStart());
                    int min = Math.min(getText().length(), getSelectionEnd());
                    c39[] c39VarArr = (c39[]) getText().getSpans(max, min, c39.class);
                    if (c39VarArr == null || c39VarArr.length <= 0) {
                        d39.c(spannableStringBuilder);
                    } else {
                        c39[] c39VarArr2 = (c39[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), c39.class);
                        for (int i2 = 0; i2 < c39VarArr2.length; i2++) {
                            spannableStringBuilder.removeSpan(c39VarArr2[i2]);
                            spannableStringBuilder.removeSpan(c39VarArr2[i2].a);
                        }
                    }
                    setText(getText().replace(max, min, spannableStringBuilder));
                    setSelection(spannableStringBuilder.length() + max, max + spannableStringBuilder.length());
                    return true;
                } catch (Exception e) {
                    xc4.g(e, true);
                }
            }
        } else {
            try {
                if (i == 16908321) {
                    int max2 = Math.max(0, getSelectionStart());
                    int min2 = Math.min(getText().length(), getSelectionEnd());
                    pm.g(getText().subSequence(max2, min2));
                    pm.X(getContext()).closeContextMenu();
                    ol4 ol4Var = this.c1;
                    if (ol4Var != null) {
                        ol4Var.finish();
                    }
                    setSelection(max2, min2);
                    return true;
                }
                if (i == 16908320) {
                    int max3 = Math.max(0, getSelectionStart());
                    int min3 = Math.min(getText().length(), getSelectionEnd());
                    pm.g(getText().subSequence(max3, min3));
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
            xc4.g(th, true);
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

    public void setDelegate(mu3 mu3Var) {
        this.X1 = mu3Var;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public void setHintColor(int i) {
        super.setHintColor(i);
        this.W1 = i;
        invalidate();
    }

    public void setRightText(CharSequence charSequence) {
        this.S1 = new tre(charSequence, 16.0f, getTypeface());
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.view.View
    public ActionMode startActionMode(ActionMode.Callback callback) {
        return super.startActionMode(new hu3(new lu3(this, callback), callback, (byte) 1));
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.view.View
    public ActionMode startActionMode(ActionMode.Callback callback, int i) {
        return super.startActionMode(new hu3(new lu3(this, callback), callback, (byte) 1), i);
    }

    public void F() {
    }

    public void G() {
    }

    public void H(int i, int i2) {
    }
}

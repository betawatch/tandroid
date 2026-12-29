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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class ox3 extends EditTextBoldCursor implements dr4 {
    public static final int[] h2 = {1, 2, 4, 8, 16, 256, TLObject.FLAG_14, 32768};
    public String Q1;
    public StaticLayout R1;
    public mie S1;
    public int T1;
    public int U1;
    public int V1;
    public int W1;
    public mx3 X1;
    public int Y1;
    public int Z1;
    public boolean a2;
    public int b2;
    public boolean c2;
    public final ule d2;
    public int e2;
    public ze f2;
    public boolean g2;

    public ox3(Context context, ule uleVar) {
        super(context);
        this.Y1 = -1;
        this.Z1 = -1;
        this.d2 = uleVar;
        int u0 = yle.u0(yle.Dd, uleVar);
        this.e2 = u0;
        this.H = u0;
        addTextChangedListener(new u(this, (byte) 22));
        setClipToPadding(true);
    }

    public final void B(pke pkeVar) {
        int selectionEnd;
        int i = this.Y1;
        if (i < 0 || (selectionEnd = this.Z1) < 0) {
            i = getSelectionStart();
            selectionEnd = getSelectionEnd();
        } else {
            this.Z1 = -1;
            this.Y1 = -1;
        }
        zz6.f(pkeVar, i, selectionEnd, getText(), this.a2);
        if (pkeVar == null) {
            Editable text = getText();
            for (dm2 dm2Var : (dm2[]) text.getSpans(i, selectionEnd, dm2.class)) {
                text.removeSpan(dm2Var);
            }
            yb9[] yb9VarArr = (yb9[]) text.getSpans(i, selectionEnd, yb9.class);
            for (int i2 = 0; i2 < yb9VarArr.length; i2++) {
                text.removeSpan(yb9VarArr[i2]);
                text.removeSpan(yb9VarArr[i2].s);
                fm fmVar = yb9VarArr[i2].w;
                if (fmVar != null) {
                    text.removeSpan(fmVar);
                }
            }
            if (yb9VarArr.length > 0) {
                g(true);
            }
        }
        mx3 mx3Var = this.X1;
        if (mx3Var != null) {
            mx3Var.l();
        }
    }

    public b7f C(String str) {
        return new b7f(str, null);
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
        mv3 mv3Var = new mv3(i, selectionEnd, this);
        sd sdVar = new sd((byte) 10);
        Pattern pattern = qk.a;
        if (context == null) {
            return;
        }
        byte b = 0;
        ule uleVar = this.d2;
        int i2 = yle.d5;
        if (uleVar != null) {
            v0 = uleVar.f(i2);
            v02 = uleVar.f(yle.b5);
            uleVar.f(yle.sj);
            uleVar.f(yle.wj);
            uleVar.f(yle.y8);
            uleVar.f(yle.A8);
            uleVar.f(yle.c6);
            uleVar.f(yle.Bi);
            uleVar.f(yle.xi);
            uleVar.f(yle.zi);
        } else {
            v0 = yle.v0(null, i2, false);
            v02 = yle.v0(null, yle.b5, false);
            yle.v0(null, yle.sj, false);
            yle.v0(null, yle.wj, false);
            yle.v0(null, yle.y8, false);
            yle.v0(null, yle.A8, false);
            yle.v0(null, yle.c6, false);
            yle.v0(null, yle.Bi, false);
            yle.v0(null, yle.xi, false);
            yle.v0(null, yle.zi, false);
        }
        int i3 = v0;
        int i4 = v02;
        j75 j75Var = new j75(context, uleVar);
        ((dz0) j75Var.b).x0 = false;
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i5 = calendar.get(1);
        c08 c08Var = new c08(context, uleVar);
        c08Var.setTextColor(i3);
        c08Var.setTextOffset(nm.M(10.0f));
        c08Var.setItemCount(5);
        c08Var.setMinValue(1);
        c08Var.setMaxValue(31);
        c08Var.setWrapSelectorWheel(false);
        c08Var.setFormatter(new sh((byte) 15));
        c08 c08Var2 = new c08(context, uleVar);
        c08Var2.setTextColor(i3);
        c08Var2.setTextOffset(-nm.M(10.0f));
        c08Var2.setItemCount(5);
        c08Var2.setMinValue(0);
        c08Var2.setMaxValue(ex7.O3);
        c08Var2.setValue(ex7.E1);
        c08Var2.setWrapSelectorWheel(false);
        c08Var2.setFormatter(new oi(calendar, i5, b));
        c08 c08Var3 = new c08(context, uleVar);
        c08Var3.setContentDescriptionCallback(new tb((byte) 1));
        c08Var3.setWrapSelectorWheel(true);
        c08Var3.setAllItemsCount(24);
        c08Var3.setItemCount(5);
        c08Var3.setTextColor(i3);
        c08Var3.setTextOffset(nm.M(10.0f));
        c08Var3.setMinValue(0);
        c08Var3.setMaxValue(23);
        c08Var3.setFormatter(new sh((byte) 16));
        c08 c08Var4 = new c08(context, uleVar);
        c08Var4.setContentDescriptionCallback(new tb((byte) 2));
        c08Var4.setWrapSelectorWheel(true);
        c08Var4.setAllItemsCount(60);
        c08Var4.setItemCount(5);
        c08Var4.setTextColor(i3);
        c08Var4.setTextOffset(-nm.M(10.0f));
        c08Var4.setMinValue(0);
        c08Var4.setMaxValue(59);
        c08Var4.setValue(0);
        c08Var4.setFormatter(new sh((byte) 17));
        calendar.setTimeInMillis(currentTimeMillis);
        c08Var4.setValue(calendar.get(12));
        c08Var3.setValue(calendar.get(11));
        c08Var.setValue(calendar.get(5));
        c08Var2.setValue(calendar.get(2) + ex7.E1);
        mie mieVar = new mie(fj6.a0(null, null, 2131742094, "", "").trim(), 16.0f, null);
        mieVar.o(nm.M(100.0f));
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        mieVar.a();
        mieVar.l(1);
        mieVar.m(i3);
        mie mieVar2 = new mie(":", 18.0f, null);
        mieVar2.o(nm.M(100.0f));
        mieVar2.a();
        mieVar2.l(1);
        mieVar2.a.setColor(i3);
        FrameLayout frameLayout = new FrameLayout(context);
        uj ujVar = new uj(context, c08Var2, c08Var, c08Var3, c08Var4);
        ujVar.setOrientation(1);
        frameLayout.addView(ujVar, euh.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        ujVar.addView(frameLayout2, euh.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(fj6.M0(2131745867, null));
        textView.setTextColor(i3);
        eu2.t(textView, 1, 20.0f);
        frameLayout2.addView(textView, euh.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new q8((byte) 11));
        f7 f7Var = new f7(context, mieVar2, c08Var4);
        f7Var.setOrientation(0);
        f7Var.setWeightSum(1.0f);
        ujVar.addView(f7Var, euh.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        w61 w61Var = new w61(uleVar, context, true);
        qi qiVar = new qi(w61Var, c08Var, c08Var2, c08Var3, c08Var4);
        f7Var.addView(c08Var, euh.l(0.2f, 0, ex7.s4));
        f7Var.addView(c08Var2, euh.l(0.4f, 0, ex7.s4));
        f7Var.addView(c08Var3, euh.l(0.2f, 0, ex7.s4));
        f7Var.addView(c08Var4, euh.l(0.2f, 0, ex7.s4));
        c08Var.setOnValueChangedListener(qiVar);
        c08Var2.setOnValueChangedListener(qiVar);
        c08Var3.setOnValueChangedListener(qiVar);
        c08Var4.setOnValueChangedListener(qiVar);
        boolean[] zArr = {true};
        w61Var.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
        w61Var.f();
        ujVar.addView(w61Var, euh.t(-1, 48, 83, 16, 15, 16, 16));
        w61Var.setOnClickListener(new ri(zArr, c08Var, c08Var2, c08Var3, c08Var4, mv3Var, new int[1], j75Var));
        dz0 dz0Var = (dz0) j75Var.b;
        dz0Var.Q = frameLayout;
        dz0Var.show();
        dz0Var.setOnDismissListener(new h5(sdVar, zArr, (byte) 4));
        dz0Var.p0(i4);
        dz0Var.E(i4);
        qk.c(w61Var, c08Var, c08Var2, c08Var3, c08Var4);
    }

    public final void E(c92 c92Var) {
        int selectionEnd;
        int i = this.Y1;
        if (i < 0 || (selectionEnd = this.Z1) < 0) {
            i = getSelectionStart();
            selectionEnd = getSelectionEnd();
        } else {
            this.Z1 = -1;
            this.Y1 = -1;
        }
        J(fj6.M0(2131751667, null), fj6.M0(2131743332, null), "http://", true, this.g2, new w01(this, i, selectionEnd, c92Var));
    }

    public final boolean I(int i) {
        int selectionEnd;
        int selectionEnd2;
        if (i == R.id.menu_regular) {
            B(null);
            return true;
        }
        if (i == R.id.menu_bold) {
            oke okeVar = new oke();
            okeVar.a |= 1;
            B(new pke(okeVar, 0));
            return true;
        }
        byte b = 2;
        if (i == R.id.menu_italic) {
            oke okeVar2 = new oke();
            okeVar2.a |= 2;
            B(new pke(okeVar2, 0));
            return true;
        }
        if (i == R.id.menu_mono) {
            oke okeVar3 = new oke();
            okeVar3.a |= 4;
            B(new pke(okeVar3, 0));
            return true;
        }
        if (i == R.id.menu_link) {
            E(null);
            return true;
        }
        if (i == R.id.menu_strike) {
            oke okeVar4 = new oke();
            okeVar4.a |= 8;
            B(new pke(okeVar4, 0));
            return true;
        }
        if (i == R.id.menu_underline) {
            oke okeVar5 = new oke();
            okeVar5.a |= 16;
            B(new pke(okeVar5, 0));
            return true;
        }
        if (i == R.id.menu_spoiler) {
            oke okeVar6 = new oke();
            okeVar6.a |= 256;
            B(new pke(okeVar6, 0));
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
            int e = yb9.e(getText(), i2, selectionEnd2, false);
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
        ule resourceProvider = T != null ? T.getResourceProvider() : null;
        r2f r2fVar = new r2f(context, null, false, false, 2, resourceProvider);
        ule uleVar = resourceProvider;
        r2fVar.a2 = 1;
        r2fVar.b2 = new String[]{"formal", "neutral", "casual"};
        r2fVar.c2 = new String[]{"Formal", "Neutral", "Casual"};
        r2fVar.e2 = true;
        r2fVar.f2 = -1;
        ImageView imageView = new ImageView(context);
        r2fVar.R1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        int i4 = yle.A6;
        ane.s(imageView, i4, uleVar, PorterDuff.Mode.SRC_ATOP);
        qw9 d0 = yle.d0(yle.q1(0.1f, yle.u0(i4, r2fVar.K0)), 1, -1);
        wme K = ane.K(0.1f, i4);
        imageView.setBackground(d0);
        ane.j(imageView, d0, null, K, uleVar);
        r2fVar.n1.addView(imageView, euh.d(54, 54.0f, 85, 0.0f, 0.0f, 8.0f, 0.0f));
        u0i.b(imageView, 0.1f, 1.5f);
        imageView.setOnClickListener(new j2f(r2fVar, b));
        String E0 = h2f.E0();
        r2fVar.Z1 = E0;
        if (E0 == null) {
            r2fVar.Z1 = x3f.l();
        }
        r2fVar.E1 = false;
        r2fVar.D1 = nm.M(12.0f);
        int i5 = yle.U6;
        r2fVar.p0(yle.u0(i5, r2fVar.K0));
        FrameLayout frameLayout = new FrameLayout(context);
        r2fVar.S1 = frameLayout;
        frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{yle.q1(0.0f, yle.u0(i5, r2fVar.K0)), yle.u0(i5, r2fVar.K0), yle.u0(i5, r2fVar.K0)}));
        w61 w61Var = new w61(uleVar, context, true);
        w61Var.setRoundRadius(24);
        r2fVar.T1 = w61Var;
        w61Var.setText(fj6.M0(2131747363, null));
        FrameLayout.LayoutParams d = euh.d(-1, 48.0f, ex7.D1, 12.0f, 6.0f, 12.0f, 12.0f);
        int i6 = d.leftMargin;
        int i7 = r2fVar.v0;
        d.leftMargin = i6 + i7;
        d.rightMargin += i7;
        frameLayout.addView(w61Var, d);
        r2fVar.b.addView(frameLayout, euh.e(-1, -2, 80));
        int i8 = r2fVar.v0;
        int M = nm.M(66.0f);
        ch9 ch9Var = r2fVar.m1;
        ch9Var.setPadding(i8, 0, i8, M);
        ch9Var.setClipToPadding(false);
        ch9Var.z1();
        ch9Var.setOnItemClickListener(new k0(r2fVar, uleVar, (byte) 23));
        re3 re3Var = new re3();
        re3Var.m = false;
        re3Var.C = false;
        re3Var.o(i63.h);
        re3Var.n(350L);
        ch9Var.setItemAnimator(re3Var);
        r2fVar.d2.O(false);
        r2fVar.U1 = subSequence;
        Pattern pattern = e66.a;
        e66.b(subSequence.toString(), new tlb((Object) r2fVar, (byte) 16), new cze((byte) 4), false);
        r2fVar.X1 = new ix3(this, i3, selectionEnd);
        r2fVar.show();
        setSelection(i3, selectionEnd);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r9v0, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    public final void J(String str, String str2, String str3, boolean z, boolean z2, nx3 nx3Var) {
        CharSequence charSequence;
        ule uleVar = this.d2;
        final byte b = 0;
        ?? efVar = z2 ? new ef(0, uleVar, getContext()) : new AlertDialog$Builder(0, uleVar, getContext());
        ze zeVar = efVar.a;
        zeVar.V = str;
        ?? frameLayout = new FrameLayout(getContext());
        final wc wcVar = new wc(getContext(), (byte) 4);
        String str4 = str3 == null ? "" : str3;
        final byte b2 = 1;
        wcVar.setTextSize(1, 18.0f);
        wcVar.setText(str4);
        ane.X(wcVar, yle.d5, uleVar);
        wcVar.setHintText(str2);
        ane.l(wcVar, 35, yle.F6, uleVar);
        wcVar.setSingleLine(true);
        wcVar.setFocusable(true);
        wcVar.setTransformHintToHeader(true);
        ane.F(wcVar, yle.e6, yle.f6, yle.j7, uleVar);
        wcVar.setImeOptions(6);
        wcVar.setBackgroundDrawable(null);
        wcVar.requestFocus();
        wcVar.setPadding(0, 0, 0, 0);
        ane.C(wcVar, yle.fg, uleVar);
        ane.l(wcVar, 36, yle.gg, uleVar);
        frameLayout.addView(wcVar, euh.e(-1, -1, ex7.D1));
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 12.0f);
        textView.setTypeface(nm.o());
        textView.setText(fj6.M0(2131746967, null));
        textView.setPadding(nm.M(10.0f), 0, nm.M(10.0f), 0);
        textView.setGravity(17);
        int i = yle.i6;
        int u0 = yle.u0(i, uleVar);
        ane.X(textView, i, uleVar);
        int M = nm.M(6.0f);
        int q1 = yle.q1(0.12f, u0);
        int q12 = yle.q1(0.15f, u0);
        qw9 h0 = yle.h0(M, M, M, M, q1, q12, q12);
        wme K = ane.K(0.12f, i);
        wme K2 = ane.K(0.15f, i);
        textView.setBackground(h0);
        ane.j(textView, h0, K, K2, uleVar);
        u0i.b(textView, 0.1f, 1.5f);
        frameLayout.addView(textView, euh.d(-2, 26.0f, 21, 0.0f, 0.0f, 24.0f, 3.0f));
        textView.setVisibility(z ? 0 : 8);
        li7 li7Var = new li7((Object) this, z, (Object) wcVar, (Object) str4, (Object) textView, (byte) 10);
        textView.setOnClickListener(new b0(this, wcVar, li7Var, (byte) 27));
        wcVar.addTextChangedListener(new u(li7Var, (byte) 23));
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
        if (z && TextUtils.equals(str4, "http://") && clipboardManager != null && clipboardManager.hasPrimaryClip()) {
            try {
                charSequence = clipboardManager.getPrimaryClip().getItemAt(0).coerceToText(getContext());
            } catch (Exception e) {
                ug4.g(e, true);
                charSequence = null;
            }
            if (charSequence != null) {
                wcVar.setText(charSequence);
                wcVar.setSelection(0, wcVar.getText().length());
            }
        }
        li7Var.run();
        efVar.n(frameLayout);
        efVar.j(fj6.M0(2131747363, null), new jx3(nx3Var, wcVar, b));
        efVar.g(fj6.M0(2131752532, null), null);
        if (z2) {
            this.f2 = zeVar;
            zeVar.setOnDismissListener(new n1(this, (byte) 19));
            this.f2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: kx3
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b3 = b;
                    wc wcVar2 = wcVar;
                    switch (b3) {
                        case 0:
                            wcVar2.requestFocus();
                            nm.J3(wcVar2);
                            break;
                        default:
                            wcVar2.requestFocus();
                            nm.J3(wcVar2);
                            break;
                    }
                }
            });
            this.f2.r(250L);
        } else {
            efVar.o().setOnShowListener(new DialogInterface.OnShowListener() { // from class: kx3
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b3 = b2;
                    wc wcVar2 = wcVar;
                    switch (b3) {
                        case 0:
                            wcVar2.requestFocus();
                            nm.J3(wcVar2);
                            break;
                        default:
                            wcVar2.requestFocus();
                            nm.J3(wcVar2);
                            break;
                    }
                }
            });
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) wcVar.getLayoutParams();
        if (marginLayoutParams != null) {
            if (marginLayoutParams instanceof FrameLayout.LayoutParams) {
                ((FrameLayout.LayoutParams) marginLayoutParams).gravity = 1;
            }
            int M2 = nm.M(24.0f);
            marginLayoutParams.leftMargin = M2;
            marginLayoutParams.rightMargin = M2;
            marginLayoutParams.height = nm.M(36.0f);
            wcVar.setLayoutParams(marginLayoutParams);
        }
        wcVar.setSelection(0, wcVar.getText().length());
    }

    @Override // dr4
    public void a(int i, int i2, int i3) {
        int min;
        Editable text = getText();
        if (text == null || i2 < 0 || i3 < 0 || i2 >= i3 || i2 >= (min = Math.min(i3, text.length()))) {
            return;
        }
        oke okeVar = new oke();
        okeVar.a = i;
        zz6.f(new pke(okeVar, 0), i2, min, text, true);
        if ((i & 256) != 0) {
            h();
        }
        mx3 mx3Var = this.X1;
        if (mx3Var != null) {
            mx3Var.l();
        }
    }

    @Override // dr4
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
        for (pke pkeVar : (pke[]) text.getSpans(i2, min, pke.class)) {
            oke okeVar = pkeVar.b;
            int i5 = okeVar.a;
            if ((i5 & i) != 0) {
                int spanStart = text.getSpanStart(pkeVar);
                int spanEnd = text.getSpanEnd(pkeVar);
                text.removeSpan(pkeVar);
                if (spanStart < i2) {
                    text.setSpan(new pke(new oke(okeVar), 0), spanStart, i2, 33);
                }
                if (spanEnd > min) {
                    text.setSpan(new pke(new oke(okeVar), 0), min, spanEnd, 33);
                }
                int max = Math.max(spanStart, i2);
                int min2 = Math.min(spanEnd, min);
                int i6 = i5 & (~i);
                if (i6 != 0 && max < min2) {
                    oke okeVar2 = new oke(okeVar);
                    okeVar2.a = i6;
                    text.setSpan(new pke(okeVar2, 0), max, min2, 33);
                }
            }
        }
        if (i4 != 0) {
            h();
        }
        mx3 mx3Var = this.X1;
        if (mx3Var != null) {
            mx3Var.l();
        }
    }

    @Override // dr4
    public int c(int i, int i2) {
        Editable text = getText();
        if (text != null) {
            int max = Math.max(0, i);
            int min = Math.min(i2, text.length());
            if (max >= 0 && min >= 0 && max < min) {
                pke[] pkeVarArr = (pke[]) text.getSpans(max, min, pke.class);
                int i3 = 0;
                for (int i4 = 0; i4 < 8; i4++) {
                    int i5 = h2[i4];
                    int i6 = max;
                    boolean z = true;
                    while (z && i6 < min) {
                        z = false;
                        for (int i7 = 0; i7 < pkeVarArr.length; i7++) {
                            pke pkeVar = pkeVarArr[i7];
                            int i8 = pkeVar.b.a;
                            if ((i8 & 512) != 0) {
                                i8 |= 256;
                            }
                            if ((i8 & i5) != 0) {
                                int spanStart = text.getSpanStart(pkeVar);
                                int spanEnd = text.getSpanEnd(pkeVarArr[i7]);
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

    @Override // org.telegram.ui.Components.EditTextBoldCursor, sx3, android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        Layout layout;
        if (this.H == this.e2) {
            int u0 = yle.u0(yle.Dd, this.d2);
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
            ug4.g(e, true);
        }
        if (this.S1 == null || length() == 0 || (layout = getLayout()) == null || layout.getLineCount() <= 0) {
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            this.S1.c(layout.getLineRight(0), (getHeight() / 2.0f) + nm.M(1.0f), 1.0f, this.W1, canvas2);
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
            v4Var.b(new s4(R.id.menu_spoiler, fj6.M0(2131744682, null)));
            v4Var.b(new s4(R.id.menu_bold, fj6.M0(2131753626, null)));
            v4Var.b(new s4(R.id.menu_italic, fj6.M0(2131748729, null)));
            v4Var.b(new s4(R.id.menu_mono, fj6.M0(2131747951, null)));
            v4Var.b(new s4(R.id.menu_strike, fj6.M0(2131743852, null)));
            v4Var.b(new s4(R.id.menu_underline, fj6.M0(2131743304, null)));
            v4Var.b(new s4(R.id.menu_link, fj6.M0(2131751667, null)));
            v4Var.b(new s4(R.id.menu_regular, fj6.M0(2131745868, null)));
            v4Var.b(new s4(R.id.menu_date, fj6.M0(2131750508, null)));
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
            setMeasuredDimension(View.MeasureSpec.getSize(i), nm.M(51.0f));
            ug4.g(e, true);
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
            this.V1 = ((getMeasuredHeight() - this.R1.getLineBottom(0)) / 2) + nm.M(0.5f);
        } catch (Exception e2) {
            ug4.g(e2, true);
        }
    }

    @Override // android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int i) {
        if (i == 16908322) {
            ClipData primaryClip = ((ClipboardManager) getContext().getSystemService("clipboard")).getPrimaryClip();
            if (primaryClip != null && primaryClip.getItemCount() == 1 && primaryClip.getDescription().hasMimeType("text/html")) {
                try {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ez2.a(primaryClip.getItemAt(0).getHtmlText()));
                    oz3.m(spannableStringBuilder, getPaint().getFontMetricsInt(), false, null, 0);
                    nn[] nnVarArr = (nn[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), nn.class);
                    if (nnVarArr != null) {
                        for (nn nnVar : nnVarArr) {
                            nnVar.applyFontMetrics(getPaint().getFontMetricsInt(), cn.f());
                        }
                    }
                    int max = Math.max(0, getSelectionStart());
                    int min = Math.min(getText().length(), getSelectionEnd());
                    xb9[] xb9VarArr = (xb9[]) getText().getSpans(max, min, xb9.class);
                    if (xb9VarArr == null || xb9VarArr.length <= 0) {
                        yb9.c(spannableStringBuilder);
                    } else {
                        xb9[] xb9VarArr2 = (xb9[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), xb9.class);
                        for (int i2 = 0; i2 < xb9VarArr2.length; i2++) {
                            spannableStringBuilder.removeSpan(xb9VarArr2[i2]);
                            spannableStringBuilder.removeSpan(xb9VarArr2[i2].a);
                        }
                    }
                    setText(getText().replace(max, min, spannableStringBuilder));
                    setSelection(spannableStringBuilder.length() + max, max + spannableStringBuilder.length());
                    return true;
                } catch (Exception e) {
                    ug4.g(e, true);
                }
            }
        } else {
            try {
                if (i == 16908321) {
                    int max2 = Math.max(0, getSelectionStart());
                    int min2 = Math.min(getText().length(), getSelectionEnd());
                    nm.g(getText().subSequence(max2, min2));
                    nm.X(getContext()).closeContextMenu();
                    up4 up4Var = this.c1;
                    if (up4Var != null) {
                        up4Var.finish();
                    }
                    setSelection(max2, min2);
                    return true;
                }
                if (i == 16908320) {
                    int max3 = Math.max(0, getSelectionStart());
                    int min3 = Math.min(getText().length(), getSelectionEnd());
                    nm.g(getText().subSequence(max3, min3));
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
            ug4.g(th, true);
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

    public void setDelegate(mx3 mx3Var) {
        this.X1 = mx3Var;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public void setHintColor(int i) {
        super.setHintColor(i);
        this.W1 = i;
        invalidate();
    }

    public void setRightText(CharSequence charSequence) {
        this.S1 = new mie(charSequence, 16.0f, getTypeface());
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.view.View
    public ActionMode startActionMode(ActionMode.Callback callback) {
        return super.startActionMode(new hx3(new lx3(this, callback), callback, (byte) 1));
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.view.View
    public ActionMode startActionMode(ActionMode.Callback callback, int i) {
        return super.startActionMode(new hx3(new lx3(this, callback), callback, (byte) 1), i);
    }

    public void F() {
    }

    public void G() {
    }

    public void H(int i, int i2) {
    }
}

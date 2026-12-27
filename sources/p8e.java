// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.ImageSpan;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class p8e extends FrameLayout implements hrd {
    public final int a;
    public final long b;
    public final e c;
    public final krd d;
    public final mk e;
    public final Drawable f;
    public final SpannableString h;
    public final ImageView n;
    public final boolean[] r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p8e(rx1 rx1Var, krd krdVar, Activity activity) {
        super(activity);
        final int currentAccount = rx1Var.getCurrentAccount();
        final long a = rx1Var.a();
        boolean z = true;
        this.r = new boolean[1];
        this.a = currentAccount;
        this.b = a;
        this.c = rx1Var;
        this.d = krdVar;
        mk mkVar = new mk(activity, z, z, false, (byte) 4);
        this.e = mkVar;
        mkVar.b(0.3f, 450L, d93.h);
        mkVar.setTextSize(an.M(14.0f));
        mkVar.setTypeface(an.o());
        mkVar.setPadding(an.M(4.0f), 0, an.M(4.0f), 0);
        mkVar.setGravity(1);
        mkVar.setIgnoreRTL(!qo6.a0);
        mkVar.n = false;
        final qu1 qu1Var = (qu1) this;
        mkVar.setOnClickListener(new i7e(qu1Var, (byte) 1));
        addView(mkVar, tzg.d(-1, -1.0f, 3, 0.0f, 0.0f, 34.0f, 0.0f));
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_translate).mutate();
        this.f = mutate;
        mutate.setBounds(0, an.M(-6.0f), an.M(20.0f), an.M(14.0f));
        SpannableString spannableString = new SpannableString("x");
        this.h = spannableString;
        spannableString.setSpan(new ImageSpan(mutate, 0), 0, 1, 33);
        ImageView imageView = new ImageView(activity);
        this.n = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.msg_mini_customize);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: n8e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i;
                boolean p = kq7.w1(currentAccount).o4.p(a);
                qu1 qu1Var2 = qu1.this;
                if (!p) {
                    rx1 rx1Var2 = qu1Var2.H;
                    i = ((e) rx1Var2).currentAccount;
                    kq7.w1(i).c4.edit().putInt("dialog_show_translate_count" + rx1Var2.a(), e38.V1).commit();
                    rx1Var2.Sd(true);
                    return;
                }
                int i2 = qu1Var2.a;
                l9e l9eVar = kq7.w1(i2).o4;
                Context context = qu1Var2.getContext();
                krd krdVar2 = qu1Var2.d;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, 1, krdVar2, context);
                o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                qsd.h(ord.A8, krdVar2, actionBarPopupWindow$ActionBarPopupWindowLayout);
                LinearLayout linearLayout = new LinearLayout(qu1Var2.getContext());
                linearLayout.setOrientation(1);
                o8e o8eVar = new o8e(qu1Var2.getContext());
                o8eVar.b = new go(350L, o8eVar, d93.h);
                LinearLayout linearLayout2 = new LinearLayout(qu1Var2.getContext());
                o8eVar.addView(linearLayout2);
                linearLayout2.setOrientation(1);
                actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
                int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b(linearLayout);
                c8 c8Var = new c8(0, qu1Var2.d, qu1Var2.getContext(), true, false);
                c8Var.k(qo6.M0(2131743402, null), R.drawable.msg_translate, null);
                long j = qu1Var2.b;
                c8Var.setSubtext(a8e.B0(a8e.G0(l9eVar.m(j), null, null)));
                c8Var.setItemHeight(56);
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                c8 c8Var2 = new c8(0, qu1Var2.d, qu1Var2.getContext(), true, false);
                c8Var2.k(qo6.M0(2131753710, null), R.drawable.ic_ab_back, null);
                c8Var2.setOnClickListener(new zq1(actionBarPopupWindow$ActionBarPopupWindowLayout, (byte) 3));
                linearLayout.addView(c8Var2);
                linearLayout.addView(o8eVar, tzg.o(-1, 420));
                String str = (String) l9eVar.e.get(Long.valueOf(j));
                a8e.G0(str, null, null);
                boolean[] zArr = qu1Var2.r;
                String G0 = a8e.G0(str, zArr, null);
                String m = l9eVar.m(j);
                ArrayList o = l9e.o(m);
                ArrayList n = l9e.n();
                linearLayout2.addView(new l8(qu1Var2.getContext(), krdVar2), tzg.o(-1, 8));
                c8Var.setOnClickListener(new vf(new vf5(qu1Var2, new boolean[1], m, linearLayout2, o, str, l9eVar, o8Var, n), actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 19));
                if (mfe.h(i2).p() && G0 != null) {
                    c8 c8Var3 = new c8(0, qu1Var2.d, qu1Var2.getContext(), false, false);
                    String a0 = zArr[0] ? qo6.a0(null, null, 2131751280, G0) : qo6.a0(null, null, 2131751279, G0);
                    c8Var3.setMultiline(false);
                    c8Var3.k(ns5.b(a0, c8Var3.getTextView().getPaint()), R.drawable.msg_block2, null);
                    c8Var3.setOnClickListener(new hj(qu1Var2, str, l9eVar, G0, o8Var, (byte) 15));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var3);
                }
                c8 c8Var4 = new c8(0, qu1Var2.d, qu1Var2.getContext(), false, false);
                c8Var4.k(qo6.M0(2131748967, null), R.drawable.msg_cancel, null);
                c8Var4.setOnClickListener(new l75(qu1Var2, l9eVar, o8Var, (byte) 25));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var4);
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(new l8(qu1Var2.getContext(), krdVar2), tzg.o(-1, 8));
                pj6 pj6Var = new pj6(qu1Var2.getContext(), null);
                pj6Var.setPadding(an.M(13.0f), an.M(8.33f), an.M(13.0f), an.M(8.33f));
                pj6Var.setDisablePaddingsOffsetY(true);
                int i3 = ord.d5;
                qsd.X(pj6Var, i3, krdVar2);
                qsd.G(pj6Var, ord.Rc, krdVar2);
                pj6Var.setEmojiColor(ord.u0(i3, krdVar2));
                CharSequence concat = TextUtils.concat(an.X2(qo6.M0(2131751949, null)), " ", an.S2(qo6.M0(2131751948, null), -1, 2, new rud(qu1Var2, o8Var, (byte) 15), null));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("🥚");
                spannableStringBuilder.setSpan(new ao(5197252827247841976L, pj6Var.getPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
                spannableStringBuilder2.append((CharSequence) " ");
                pj6Var.setText(ns5.b(an.L2(an.L2(concat, spannableStringBuilder2, "🥚 "), spannableStringBuilder, "🥚"), pj6Var.getPaint()));
                int i4 = ord.c6;
                e4a W = ord.W(ord.u0(i4, krdVar2), 0, 12);
                msd M = qsd.M(i4);
                pj6Var.setBackground(W);
                qsd.j(pj6Var, W, null, M, krdVar2);
                pj6Var.setOnClickListener(new tld(qu1Var2, o8Var, (byte) 8));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(pj6Var);
                o8Var.e = true;
                o8Var.c = (short) 220;
                o8Var.setOutsideTouchable(true);
                o8Var.setClippingEnabled(true);
                o8Var.setAnimationStyle(R.style.PopupContextAnimation);
                o8Var.setFocusable(true);
                o8Var.setInputMethodMode(2);
                o8Var.setSoftInputMode(0);
                ImageView imageView2 = qu1Var2.n;
                o8Var.showAsDropDown(imageView2, 0, (-imageView2.getMeasuredHeight()) - an.M(8.0f));
            }
        });
        addView(imageView, tzg.d(30, 30.0f, 21, 0.0f, 0.0f, 7.0f, 0.0f));
        updateColors();
    }

    public static void a(Context context, krd krdVar) {
        d01 h = de9.h(1, krdVar, context, false);
        h.x0 = false;
        h.w0 = false;
        d01[] d01VarArr = new d01[1];
        LinearLayout j = de9.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setGradientType(1);
        gradientDrawable.setColors(new int[]{-15982491, -16379606});
        gradientDrawable.setGradientRadius(an.M(150.0f));
        float M = an.M(12.0f);
        gradientDrawable.setCornerRadii(new float[]{M, M, M, M, 0.0f, 0.0f, 0.0f, 0.0f});
        frameLayout.setBackground(gradientDrawable);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, tzg.e(-1, -1, e38.D1));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.cocoon_logo);
        linearLayout.addView(imageView, tzg.t(e38.P1, e38.P1, 49, 0, 33, 0, 0));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(R.drawable.cocoon_text);
        linearLayout.addView(imageView2, tzg.t(-2, -2, 49, 32, 12, 32, 0));
        TextView textView = new TextView(context);
        textView.setTextColor(-4666897);
        textView.setTextSize(1, 13.0f);
        textView.setGravity(17);
        SpannableStringBuilder X2 = an.X2(qo6.M0(2131751947, null));
        ice[] iceVarArr = (ice[]) X2.getSpans(0, X2.length(), ice.class);
        for (int i = 0; i < iceVarArr.length; i++) {
            X2.setSpan(new ForegroundColorSpan(-1), X2.getSpanStart(iceVarArr[i]), X2.getSpanEnd(iceVarArr[i]), X2.getSpanFlags(iceVarArr[i]));
        }
        textView.setText(X2);
        linearLayout.addView(textView, tzg.d(-1, -2.0f, 49, 32.0f, 14.0f, 32.0f, 20.0f));
        j.addView(frameLayout, tzg.c(-2.0f, -1));
        j.addView(new b6(context, R.drawable.menu_privacy, qo6.M0(2131751957, null), an.S2(qo6.M0(2131751959, null), -1, 0, new ehb(d01VarArr, context, (byte) 1), null), krdVar), tzg.t(-1, -2, 49, 32, 16, 32, 16));
        j.addView(new b6(context, R.drawable.msg_stats, qo6.M0(2131751955, null), qo6.M0(2131751956, null), krdVar), tzg.t(-1, -2, 49, 32, 0, 32, 16));
        j.addView(new b6(context, R.drawable.menu_gift, qo6.M0(2131751952, null), an.S2(qo6.M0(2131751954, null), -1, 0, new ehb(d01VarArr, context, (byte) 2), null), krdVar), tzg.t(-1, -2, 49, 32, 0, 32, 16));
        View view = new View(context);
        qsd.h(ord.X6, krdVar, view);
        j.addView(view, tzg.n(1.0f / an.p, -1, 7, 24, 0, 24, 0));
        pj6 pj6Var = new pj6(context, null);
        pj6Var.setTextSize(1, 12.0f);
        qsd.X(pj6Var, ord.s6, krdVar);
        qsd.G(pj6Var, ord.Rc, krdVar);
        pj6Var.setGravity(17);
        pj6Var.setText(an.S2(qo6.M0(2131751951, null), -1, 0, new ehb(d01VarArr, context, (byte) 3), null));
        pj6Var.setPadding(0, an.M(18.0f), 0, an.M(18.0f));
        pj6Var.setDisablePaddingsOffsetY(true);
        j.addView(pj6Var, tzg.t(-1, -2, 7, 32, 0, 32, 0));
        z71 g = ayb.g(24, krdVar, context, true);
        g.setText(geb.k2(qo6.M0(2131743337, null)));
        g.setOnClickListener(new g5(d01VarArr, (byte) 7));
        j.addView(g, tzg.t(-1, 48, 7, 16, 0, 16, 16));
        h.Q = j;
        d01VarArr[0] = h;
        h.D();
        d01VarArr[0].show();
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.Se));
        hashSet.add(Integer.valueOf(ord.Oe));
    }

    public final void b() {
        l9e l9eVar = kq7.w1(this.a).o4;
        long j = this.b;
        boolean C = l9eVar.C(j);
        mk mkVar = this.e;
        SpannableString spannableString = this.h;
        if (C) {
            String G0 = a8e.G0((String) l9eVar.e.get(Long.valueOf(j)), null, null);
            if (TextUtils.isEmpty(G0)) {
                mkVar.setText(TextUtils.concat(spannableString, " ", qo6.M0(2131744890, null)));
            } else {
                mkVar.setText(TextUtils.concat(spannableString, " ", qo6.a0(null, null, 2131744889, G0)));
            }
        } else {
            String m = l9eVar.m(j);
            if (m == null) {
                m = "en";
            }
            boolean[] zArr = this.r;
            String G02 = a8e.G0(m, zArr, null);
            mkVar.setText(TextUtils.concat(spannableString, " ", zArr[0] ? qo6.a0(null, null, 2131743401, G02) : qo6.a0(null, null, 2131743400, G02)));
        }
        this.n.setImageResource(l9eVar.p(j) ? R.drawable.msg_mini_customize : R.drawable.msg_close);
    }

    public void setLeftMargin(float f) {
        this.e.setTranslationX(f / 2.0f);
    }

    @Override // hrd
    public final void updateColors() {
        int i = ord.Se;
        krd krdVar = this.d;
        int u0 = ord.u0(i, krdVar);
        int i2 = ord.c6;
        int u02 = ord.u0(i2, krdVar);
        int i3 = ord.Oe;
        int u03 = ord.u0(i3, krdVar);
        if (this.y && u0 == this.s && u02 == this.w && u03 == this.x) {
            return;
        }
        this.y = true;
        this.s = u0;
        this.w = u02;
        this.x = u03;
        int u04 = ord.u0(i, krdVar);
        mk mkVar = this.e;
        mkVar.setTextColor(u04);
        int u05 = ord.u0(i, krdVar) & 436207615;
        float M = an.M(15.0f);
        int M2 = an.M(3.0f);
        mkVar.setBackground(ord.U(M, u05, M2, M2, M2, M2));
        e4a L = ord.L(ord.u0(i2, krdVar), 0, 0);
        ImageView imageView = this.n;
        imageView.setBackground(L);
        int u06 = ord.u0(i3, krdVar);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        imageView.setColorFilter(new PorterDuffColorFilter(u06, mode));
        this.f.setColorFilter(new PorterDuffColorFilter(ord.u0(i, krdVar), mode));
    }
}

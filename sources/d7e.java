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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class d7e extends FrameLayout implements ypd {
    public final int a;
    public final long b;
    public final e c;
    public final bqd d;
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
    public d7e(qx1 qx1Var, bqd bqdVar, Activity activity) {
        super(activity);
        final int currentAccount = qx1Var.getCurrentAccount();
        final long a = qx1Var.a();
        boolean z = true;
        this.r = new boolean[1];
        this.a = currentAccount;
        this.b = a;
        this.c = qx1Var;
        this.d = bqdVar;
        mk mkVar = new mk(activity, z, z, false, (byte) 4);
        this.e = mkVar;
        mkVar.b(0.3f, 450L, c93.h);
        mkVar.setTextSize(an.M(14.0f));
        mkVar.setTypeface(an.o());
        mkVar.setPadding(an.M(4.0f), 0, an.M(4.0f), 0);
        mkVar.setGravity(1);
        mkVar.setIgnoreRTL(!oo6.a0);
        mkVar.n = false;
        final pu1 pu1Var = (pu1) this;
        mkVar.setOnClickListener(new w5e(pu1Var, (byte) 1));
        addView(mkVar, hyg.d(-1, -1.0f, 3, 0.0f, 0.0f, 34.0f, 0.0f));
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
        imageView.setOnClickListener(new View.OnClickListener() { // from class: b7e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i;
                boolean p = wp7.w1(currentAccount).o4.p(a);
                pu1 pu1Var2 = pu1.this;
                if (!p) {
                    qx1 qx1Var2 = pu1Var2.H;
                    i = ((e) qx1Var2).currentAccount;
                    wp7.w1(i).c4.edit().putInt("dialog_show_translate_count" + qx1Var2.a(), q28.V1).commit();
                    qx1Var2.Sd(true);
                    return;
                }
                int i2 = pu1Var2.a;
                z7e z7eVar = wp7.w1(i2).o4;
                Context context = pu1Var2.getContext();
                bqd bqdVar2 = pu1Var2.d;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, 1, bqdVar2, context);
                o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                hrd.h(fqd.A8, bqdVar2, actionBarPopupWindow$ActionBarPopupWindowLayout);
                LinearLayout linearLayout = new LinearLayout(pu1Var2.getContext());
                linearLayout.setOrientation(1);
                c7e c7eVar = new c7e(pu1Var2.getContext());
                c7eVar.b = new go(350L, c7eVar, c93.h);
                LinearLayout linearLayout2 = new LinearLayout(pu1Var2.getContext());
                c7eVar.addView(linearLayout2);
                linearLayout2.setOrientation(1);
                actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
                int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b(linearLayout);
                c8 c8Var = new c8(0, pu1Var2.d, pu1Var2.getContext(), true, false);
                c8Var.k(oo6.M0(2131743402, null), R.drawable.msg_translate, null);
                long j = pu1Var2.b;
                c8Var.setSubtext(o6e.B0(o6e.G0(z7eVar.m(j), null, null)));
                c8Var.setItemHeight(56);
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                c8 c8Var2 = new c8(0, pu1Var2.d, pu1Var2.getContext(), true, false);
                c8Var2.k(oo6.M0(2131753710, null), R.drawable.ic_ab_back, null);
                c8Var2.setOnClickListener(new yq1(actionBarPopupWindow$ActionBarPopupWindowLayout, (byte) 3));
                linearLayout.addView(c8Var2);
                linearLayout.addView(c7eVar, hyg.o(-1, 420));
                String str = (String) z7eVar.e.get(Long.valueOf(j));
                o6e.G0(str, null, null);
                boolean[] zArr = pu1Var2.r;
                String G0 = o6e.G0(str, zArr, null);
                String m = z7eVar.m(j);
                ArrayList o = z7e.o(m);
                ArrayList n = z7e.n();
                linearLayout2.addView(new l8(pu1Var2.getContext(), bqdVar2), hyg.o(-1, 8));
                c8Var.setOnClickListener(new vf(new tf5(pu1Var2, new boolean[1], m, linearLayout2, o, str, z7eVar, o8Var, n), actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 19));
                if (aee.h(i2).p() && G0 != null) {
                    c8 c8Var3 = new c8(0, pu1Var2.d, pu1Var2.getContext(), false, false);
                    String a0 = zArr[0] ? oo6.a0(null, null, 2131751280, G0) : oo6.a0(null, null, 2131751279, G0);
                    c8Var3.setMultiline(false);
                    c8Var3.k(ls5.b(a0, c8Var3.getTextView().getPaint()), R.drawable.msg_block2, null);
                    c8Var3.setOnClickListener(new hj(pu1Var2, str, z7eVar, G0, o8Var, (byte) 15));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var3);
                }
                c8 c8Var4 = new c8(0, pu1Var2.d, pu1Var2.getContext(), false, false);
                c8Var4.k(oo6.M0(2131748967, null), R.drawable.msg_cancel, null);
                c8Var4.setOnClickListener(new k75(pu1Var2, z7eVar, o8Var, (byte) 25));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var4);
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(new l8(pu1Var2.getContext(), bqdVar2), hyg.o(-1, 8));
                nj6 nj6Var = new nj6(pu1Var2.getContext(), null);
                nj6Var.setPadding(an.M(13.0f), an.M(8.33f), an.M(13.0f), an.M(8.33f));
                nj6Var.setDisablePaddingsOffsetY(true);
                int i3 = fqd.d5;
                hrd.X(nj6Var, i3, bqdVar2);
                hrd.G(nj6Var, fqd.Rc, bqdVar2);
                nj6Var.setEmojiColor(fqd.u0(i3, bqdVar2));
                CharSequence concat = TextUtils.concat(an.X2(oo6.M0(2131751949, null)), " ", an.S2(oo6.M0(2131751948, null), -1, 2, new vvd(pu1Var2, o8Var, (byte) 12), null));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("🥚");
                spannableStringBuilder.setSpan(new ao(5197252827247841976L, nj6Var.getPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
                spannableStringBuilder2.append((CharSequence) " ");
                nj6Var.setText(ls5.b(an.L2(an.L2(concat, spannableStringBuilder2, "🥚 "), spannableStringBuilder, "🥚"), nj6Var.getPaint()));
                int i4 = fqd.c6;
                f3a W = fqd.W(fqd.u0(i4, bqdVar2), 0, 12);
                drd M = hrd.M(i4);
                nj6Var.setBackground(W);
                hrd.j(nj6Var, W, null, M, bqdVar2);
                nj6Var.setOnClickListener(new kkd(pu1Var2, o8Var, (byte) 8));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(nj6Var);
                o8Var.e = true;
                o8Var.c = (short) 220;
                o8Var.setOutsideTouchable(true);
                o8Var.setClippingEnabled(true);
                o8Var.setAnimationStyle(R.style.PopupContextAnimation);
                o8Var.setFocusable(true);
                o8Var.setInputMethodMode(2);
                o8Var.setSoftInputMode(0);
                ImageView imageView2 = pu1Var2.n;
                o8Var.showAsDropDown(imageView2, 0, (-imageView2.getMeasuredHeight()) - an.M(8.0f));
            }
        });
        addView(imageView, hyg.d(30, 30.0f, 21, 0.0f, 0.0f, 7.0f, 0.0f));
        updateColors();
    }

    public static void a(Context context, bqd bqdVar) {
        d01 h = dd9.h(1, bqdVar, context, false);
        h.x0 = false;
        h.w0 = false;
        d01[] d01VarArr = new d01[1];
        LinearLayout j = dd9.j(context, 1);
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
        frameLayout.addView(linearLayout, hyg.e(-1, -1, q28.D1));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.cocoon_logo);
        linearLayout.addView(imageView, hyg.t(q28.P1, q28.P1, 49, 0, 33, 0, 0));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(R.drawable.cocoon_text);
        linearLayout.addView(imageView2, hyg.t(-2, -2, 49, 32, 12, 32, 0));
        TextView textView = new TextView(context);
        textView.setTextColor(-4666897);
        textView.setTextSize(1, 13.0f);
        textView.setGravity(17);
        SpannableStringBuilder X2 = an.X2(oo6.M0(2131751947, null));
        wae[] waeVarArr = (wae[]) X2.getSpans(0, X2.length(), wae.class);
        for (int i = 0; i < waeVarArr.length; i++) {
            X2.setSpan(new ForegroundColorSpan(-1), X2.getSpanStart(waeVarArr[i]), X2.getSpanEnd(waeVarArr[i]), X2.getSpanFlags(waeVarArr[i]));
        }
        textView.setText(X2);
        linearLayout.addView(textView, hyg.d(-1, -2.0f, 49, 32.0f, 14.0f, 32.0f, 20.0f));
        j.addView(frameLayout, hyg.c(-2.0f, -1));
        j.addView(new b6(context, R.drawable.menu_privacy, oo6.M0(2131751957, null), an.S2(oo6.M0(2131751959, null), -1, 0, new fgb(d01VarArr, context, (byte) 1), null), bqdVar), hyg.t(-1, -2, 49, 32, 16, 32, 16));
        j.addView(new b6(context, R.drawable.msg_stats, oo6.M0(2131751955, null), oo6.M0(2131751956, null), bqdVar), hyg.t(-1, -2, 49, 32, 0, 32, 16));
        j.addView(new b6(context, R.drawable.menu_gift, oo6.M0(2131751952, null), an.S2(oo6.M0(2131751954, null), -1, 0, new fgb(d01VarArr, context, (byte) 2), null), bqdVar), hyg.t(-1, -2, 49, 32, 0, 32, 16));
        View view = new View(context);
        hrd.h(fqd.X6, bqdVar, view);
        j.addView(view, hyg.n(1.0f / an.p, -1, 7, 24, 0, 24, 0));
        nj6 nj6Var = new nj6(context, null);
        nj6Var.setTextSize(1, 12.0f);
        hrd.X(nj6Var, fqd.s6, bqdVar);
        hrd.G(nj6Var, fqd.Rc, bqdVar);
        nj6Var.setGravity(17);
        nj6Var.setText(an.S2(oo6.M0(2131751951, null), -1, 0, new fgb(d01VarArr, context, (byte) 3), null));
        nj6Var.setPadding(0, an.M(18.0f), 0, an.M(18.0f));
        nj6Var.setDisablePaddingsOffsetY(true);
        j.addView(nj6Var, hyg.t(-1, -2, 7, 32, 0, 32, 0));
        y71 g = uwb.g(24, bqdVar, context, true);
        g.setText(hdb.k2(oo6.M0(2131743337, null)));
        g.setOnClickListener(new g5(d01VarArr, (byte) 7));
        j.addView(g, hyg.t(-1, 48, 7, 16, 0, 16, 16));
        h.Q = j;
        d01VarArr[0] = h;
        h.D();
        d01VarArr[0].show();
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.Se));
        hashSet.add(Integer.valueOf(fqd.Oe));
    }

    public final void b() {
        z7e z7eVar = wp7.w1(this.a).o4;
        long j = this.b;
        boolean C = z7eVar.C(j);
        mk mkVar = this.e;
        SpannableString spannableString = this.h;
        if (C) {
            String G0 = o6e.G0((String) z7eVar.e.get(Long.valueOf(j)), null, null);
            if (TextUtils.isEmpty(G0)) {
                mkVar.setText(TextUtils.concat(spannableString, " ", oo6.M0(2131744890, null)));
            } else {
                mkVar.setText(TextUtils.concat(spannableString, " ", oo6.a0(null, null, 2131744889, G0)));
            }
        } else {
            String m = z7eVar.m(j);
            if (m == null) {
                m = "en";
            }
            boolean[] zArr = this.r;
            String G02 = o6e.G0(m, zArr, null);
            mkVar.setText(TextUtils.concat(spannableString, " ", zArr[0] ? oo6.a0(null, null, 2131743401, G02) : oo6.a0(null, null, 2131743400, G02)));
        }
        this.n.setImageResource(z7eVar.p(j) ? R.drawable.msg_mini_customize : R.drawable.msg_close);
    }

    public void setLeftMargin(float f) {
        this.e.setTranslationX(f / 2.0f);
    }

    @Override // ypd
    public final void updateColors() {
        int i = fqd.Se;
        bqd bqdVar = this.d;
        int u0 = fqd.u0(i, bqdVar);
        int i2 = fqd.c6;
        int u02 = fqd.u0(i2, bqdVar);
        int i3 = fqd.Oe;
        int u03 = fqd.u0(i3, bqdVar);
        if (this.y && u0 == this.s && u02 == this.w && u03 == this.x) {
            return;
        }
        this.y = true;
        this.s = u0;
        this.w = u02;
        this.x = u03;
        int u04 = fqd.u0(i, bqdVar);
        mk mkVar = this.e;
        mkVar.setTextColor(u04);
        int u05 = fqd.u0(i, bqdVar) & 436207615;
        float M = an.M(15.0f);
        int M2 = an.M(3.0f);
        mkVar.setBackground(fqd.U(M, u05, M2, M2, M2, M2));
        f3a L = fqd.L(fqd.u0(i2, bqdVar), 0, 0);
        ImageView imageView = this.n;
        imageView.setBackground(L);
        int u06 = fqd.u0(i3, bqdVar);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        imageView.setColorFilter(new PorterDuffColorFilter(u06, mode));
        this.f.setColorFilter(new PorterDuffColorFilter(fqd.u0(i, bqdVar), mode));
    }
}

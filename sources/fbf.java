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
import org.telegram.ui.LocalTranslate.LocalTranslate;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class fbf extends FrameLayout implements xue {
    public final int a;
    public final long b;
    public final e c;
    public final ave d;
    public final ek e;
    public final Drawable f;
    public final SpannableString h;
    public final ImageView n;
    public final boolean[] r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fbf(ku1 ku1Var, ave aveVar, Activity activity) {
        super(activity);
        final int currentAccount = ku1Var.getCurrentAccount();
        final long a = ku1Var.a();
        boolean z = true;
        this.r = new boolean[1];
        this.a = currentAccount;
        this.b = a;
        this.c = ku1Var;
        this.d = aveVar;
        ek ekVar = new ek(activity, z, z, false, (byte) 4);
        this.e = ekVar;
        ekVar.b(0.3f, 450L, q33.h);
        ekVar.setTextSize(pm.M(14.0f));
        ekVar.setTypeface(pm.o());
        ekVar.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
        ekVar.setGravity(1);
        ekVar.setIgnoreRTL(!md6.a0);
        ekVar.n = false;
        final zr1 zr1Var = (zr1) this;
        ekVar.setOnClickListener(new t4f(zr1Var, (byte) 2));
        addView(ekVar, f2i.d(-1, -1.0f, 3, 0.0f, 0.0f, 34.0f, 0.0f));
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_translate).mutate();
        this.f = mutate;
        mutate.setBounds(0, pm.M(-6.0f), pm.M(20.0f), pm.M(14.0f));
        SpannableString spannableString = new SpannableString("x");
        this.h = spannableString;
        spannableString.setSpan(new ImageSpan(mutate, 0), 0, 1, 33);
        ImageView imageView = new ImageView(activity);
        this.n = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.msg_mini_customize);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: cbf
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i;
                boolean s = rd7.w1(currentAccount).o4.s(a);
                final zr1 zr1Var2 = zr1.this;
                if (!s) {
                    ku1 ku1Var2 = zr1Var2.H;
                    i = ((e) ku1Var2).currentAccount;
                    rd7.w1(i).c4.edit().putInt("dialog_show_translate_count" + ku1Var2.a(), jq7.V1).commit();
                    ku1Var2.Ud(true);
                    return;
                }
                int i2 = zr1Var2.a;
                fcf fcfVar = rd7.w1(i2).o4;
                Context context = zr1Var2.getContext();
                ave aveVar2 = zr1Var2.d;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, 1, aveVar2, context);
                final o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                fwe.h(eve.A8, aveVar2, actionBarPopupWindow$ActionBarPopupWindowLayout);
                LinearLayout linearLayout = new LinearLayout(zr1Var2.getContext());
                linearLayout.setOrientation(1);
                ebf ebfVar = new ebf(zr1Var2.getContext());
                ebfVar.b = new un(350L, ebfVar, q33.h);
                LinearLayout linearLayout2 = new LinearLayout(zr1Var2.getContext());
                ebfVar.addView(linearLayout2);
                linearLayout2.setOrientation(1);
                actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
                int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b(linearLayout);
                c8 c8Var = new c8(0, zr1Var2.d, zr1Var2.getContext(), true, false);
                c8Var.k(md6.M0(2131743304, null), R.drawable.msg_translate, null);
                long j = zr1Var2.b;
                c8Var.setSubtext(qaf.B0(qaf.H0(fcfVar.o(j), null, null)));
                c8Var.setItemHeight(56);
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                c8 c8Var2 = new c8(0, zr1Var2.d, zr1Var2.getContext(), true, false);
                c8Var2.k(md6.M0(2131753710, null), R.drawable.ic_ab_back, null);
                c8Var2.setOnClickListener(new to1(actionBarPopupWindow$ActionBarPopupWindowLayout, (byte) 3));
                linearLayout.addView(c8Var2);
                linearLayout.addView(ebfVar, f2i.o(-1, 420));
                String str = (String) fcfVar.e.get(Long.valueOf(j));
                qaf.H0(str, null, null);
                boolean[] zArr = zr1Var2.r;
                String H0 = qaf.H0(str, zArr, null);
                String o = fcfVar.o(j);
                ArrayList q = fcf.q(o);
                ArrayList p = fcf.p();
                linearLayout2.addView(new l8(zr1Var2.getContext(), aveVar2), f2i.o(-1, 8));
                c8Var.setOnClickListener(new ag(new c75(zr1Var2, new boolean[1], o, linearLayout2, q, str, fcfVar, o8Var, p), actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 19));
                final byte b2 = 0;
                if ((yhf.h(i2).p() || LocalTranslate.g()) && H0 != null) {
                    c8 c8Var3 = new c8(0, zr1Var2.d, zr1Var2.getContext(), false, false);
                    String a0 = zArr[0] ? md6.a0(null, null, 2131751280, H0) : md6.a0(null, null, 2131751279, H0);
                    c8Var3.setMultiline(false);
                    c8Var3.k(yh5.b(a0, c8Var3.getTextView().getPaint()), R.drawable.msg_block2, null);
                    c8Var3.setOnClickListener(new aj(zr1Var2, str, fcfVar, H0, o8Var, (byte) 15));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var3);
                }
                c8 c8Var4 = new c8(0, zr1Var2.d, zr1Var2.getContext(), false, false);
                c8Var4.k(md6.M0(2131745018, null), R.drawable.msg_settings_old, null);
                c8Var4.setOnClickListener(new View.OnClickListener() { // from class: dbf
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b3 = b2;
                        o8 o8Var2 = o8Var;
                        zr1 zr1Var3 = zr1Var2;
                        switch (b3) {
                            case 0:
                                o8Var2.d(true);
                                e eVar = zr1Var3.c;
                                if (eVar != null) {
                                    eVar.presentFragment(new yte());
                                    break;
                                }
                                break;
                            default:
                                o8Var2.d(true);
                                fbf.a(zr1Var3.getContext(), zr1Var3.d);
                                break;
                        }
                    }
                });
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var4);
                c8 c8Var5 = new c8(0, zr1Var2.d, zr1Var2.getContext(), false, false);
                c8Var5.k(md6.M0(2131748967, null), R.drawable.msg_cancel, null);
                c8Var5.setOnClickListener(new zy4(zr1Var2, fcfVar, o8Var, (byte) 24));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var5);
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(new l8(zr1Var2.getContext(), aveVar2), f2i.o(-1, 8));
                x76 x76Var = new x76(zr1Var2.getContext(), null);
                x76Var.setPadding(pm.M(13.0f), pm.M(8.33f), pm.M(13.0f), pm.M(8.33f));
                x76Var.setDisablePaddingsOffsetY(true);
                int i3 = eve.d5;
                fwe.X(x76Var, i3, aveVar2);
                fwe.G(x76Var, eve.Rc, aveVar2);
                x76Var.setEmojiColor(eve.u0(i3, aveVar2));
                CharSequence concat = TextUtils.concat(pm.X2(md6.M0(2131751949, null)), " ", pm.S2(md6.M0(2131751948, null), -1, 2, new qwe(zr1Var2, o8Var, (byte) 18), null));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("🥚");
                spannableStringBuilder.setSpan(new pn(5197252827247841976L, x76Var.getPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
                spannableStringBuilder2.append((CharSequence) " ");
                x76Var.setText(yh5.b(pm.L2(pm.L2(concat, spannableStringBuilder2, "🥚 "), spannableStringBuilder, "🥚"), x76Var.getPaint()));
                int i4 = eve.c6;
                km9 W = eve.W(eve.u0(i4, aveVar2), 0, 12);
                bwe M = fwe.M(i4);
                x76Var.setBackground(W);
                fwe.j(x76Var, W, null, M, aveVar2);
                final byte b3 = 1;
                x76Var.setOnClickListener(new View.OnClickListener() { // from class: dbf
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b32 = b3;
                        o8 o8Var2 = o8Var;
                        zr1 zr1Var3 = zr1Var2;
                        switch (b32) {
                            case 0:
                                o8Var2.d(true);
                                e eVar = zr1Var3.c;
                                if (eVar != null) {
                                    eVar.presentFragment(new yte());
                                    break;
                                }
                                break;
                            default:
                                o8Var2.d(true);
                                fbf.a(zr1Var3.getContext(), zr1Var3.d);
                                break;
                        }
                    }
                });
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(x76Var);
                o8Var.e = true;
                o8Var.c = (short) 220;
                o8Var.setOutsideTouchable(true);
                o8Var.setClippingEnabled(true);
                o8Var.setAnimationStyle(R.style.PopupContextAnimation);
                o8Var.setFocusable(true);
                o8Var.setInputMethodMode(2);
                o8Var.setSoftInputMode(0);
                ImageView imageView2 = zr1Var2.n;
                o8Var.showAsDropDown(imageView2, 0, (-imageView2.getMeasuredHeight()) - pm.M(8.0f));
            }
        });
        addView(imageView, f2i.d(30, 30.0f, 21, 0.0f, 0.0f, 7.0f, 0.0f));
        updateColors();
    }

    public static void a(Context context, ave aveVar) {
        ny0 g = s98.g(1, aveVar, context, false);
        g.x0 = false;
        g.w0 = false;
        ny0[] ny0VarArr = new ny0[1];
        LinearLayout j = s98.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setGradientType(1);
        gradientDrawable.setColors(new int[]{-15982491, -16379606});
        gradientDrawable.setGradientRadius(pm.M(150.0f));
        float M = pm.M(12.0f);
        gradientDrawable.setCornerRadii(new float[]{M, M, M, M, 0.0f, 0.0f, 0.0f, 0.0f});
        frameLayout.setBackground(gradientDrawable);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, f2i.e(-1, -1, jq7.D1));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.cocoon_logo);
        linearLayout.addView(imageView, f2i.t(jq7.P1, jq7.P1, 49, 0, 33, 0, 0));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(R.drawable.cocoon_text);
        linearLayout.addView(imageView2, f2i.t(-2, -2, 49, 32, 12, 32, 0));
        TextView textView = new TextView(context);
        textView.setTextColor(-4666897);
        textView.setTextSize(1, 13.0f);
        textView.setGravity(17);
        SpannableStringBuilder X2 = pm.X2(md6.M0(2131751947, null));
        wef[] wefVarArr = (wef[]) X2.getSpans(0, X2.length(), wef.class);
        for (int i = 0; i < wefVarArr.length; i++) {
            X2.setSpan(new ForegroundColorSpan(-1), X2.getSpanStart(wefVarArr[i]), X2.getSpanEnd(wefVarArr[i]), X2.getSpanFlags(wefVarArr[i]));
        }
        textView.setText(X2);
        linearLayout.addView(textView, f2i.d(-1, -2.0f, 49, 32.0f, 14.0f, 32.0f, 20.0f));
        j.addView(frameLayout, f2i.c(-2.0f, -1));
        j.addView(new c6(context, R.drawable.menu_privacy, md6.M0(2131751957, null), pm.S2(md6.M0(2131751959, null), -1, 0, new zva(ny0VarArr, context, (byte) 1), null), aveVar), f2i.t(-1, -2, 49, 32, 16, 32, 16));
        j.addView(new c6(context, R.drawable.msg_stats, md6.M0(2131751955, null), md6.M0(2131751956, null), aveVar), f2i.t(-1, -2, 49, 32, 0, 32, 16));
        j.addView(new c6(context, R.drawable.menu_gift, md6.M0(2131751952, null), pm.S2(md6.M0(2131751954, null), -1, 0, new zva(ny0VarArr, context, (byte) 2), null), aveVar), f2i.t(-1, -2, 49, 32, 0, 32, 16));
        View view = new View(context);
        fwe.h(eve.X6, aveVar, view);
        j.addView(view, f2i.n(1.0f / pm.p, -1, 7, 24, 0, 24, 0));
        x76 x76Var = new x76(context, null);
        x76Var.setTextSize(1, 12.0f);
        fwe.X(x76Var, eve.s6, aveVar);
        fwe.G(x76Var, eve.Rc, aveVar);
        x76Var.setGravity(17);
        x76Var.setText(pm.S2(md6.M0(2131751951, null), -1, 0, new zva(ny0VarArr, context, (byte) 3), null));
        x76Var.setPadding(0, pm.M(18.0f), 0, pm.M(18.0f));
        x76Var.setDisablePaddingsOffsetY(true);
        j.addView(x76Var, f2i.t(-1, -2, 7, 32, 0, 32, 0));
        e61 g2 = dja.g(24, aveVar, context, true);
        g2.setText(bta.l2(md6.M0(2131743239, null)));
        g2.setOnClickListener(new i5(ny0VarArr, (byte) 7));
        j.addView(g2, f2i.t(-1, 48, 7, 16, 0, 16, 16));
        g.Q = j;
        ny0VarArr[0] = g;
        g.D();
        ny0VarArr[0].show();
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.Se));
        hashSet.add(Integer.valueOf(eve.Oe));
    }

    public final void b() {
        fcf fcfVar = rd7.w1(this.a).o4;
        long j = this.b;
        boolean F = fcfVar.F(j);
        ek ekVar = this.e;
        SpannableString spannableString = this.h;
        if (F) {
            String H0 = qaf.H0((String) fcfVar.e.get(Long.valueOf(j)), null, null);
            if (TextUtils.isEmpty(H0)) {
                ekVar.setText(TextUtils.concat(spannableString, " ", md6.M0(2131744857, null)));
            } else {
                ekVar.setText(TextUtils.concat(spannableString, " ", md6.a0(null, null, 2131744856, H0)));
            }
        } else {
            String o = fcfVar.o(j);
            if (o == null) {
                o = "en";
            }
            boolean[] zArr = this.r;
            String H02 = qaf.H0(o, zArr, null);
            ekVar.setText(TextUtils.concat(spannableString, " ", zArr[0] ? md6.a0(null, null, 2131743303, H02) : md6.a0(null, null, 2131743302, H02)));
        }
        this.n.setImageResource(fcfVar.s(j) ? R.drawable.msg_mini_customize : R.drawable.msg_close);
    }

    public void setLeftMargin(float f) {
        this.e.setTranslationX(f / 2.0f);
    }

    @Override // xue
    public final void updateColors() {
        int i = eve.Se;
        ave aveVar = this.d;
        int u0 = eve.u0(i, aveVar);
        int i2 = eve.c6;
        int u02 = eve.u0(i2, aveVar);
        int i3 = eve.Oe;
        int u03 = eve.u0(i3, aveVar);
        if (this.y && u0 == this.s && u02 == this.w && u03 == this.x) {
            return;
        }
        this.y = true;
        this.s = u0;
        this.w = u02;
        this.x = u03;
        int u04 = eve.u0(i, aveVar);
        ek ekVar = this.e;
        ekVar.setTextColor(u04);
        int u05 = eve.u0(i, aveVar) & 436207615;
        float M = pm.M(15.0f);
        int M2 = pm.M(3.0f);
        ekVar.setBackground(eve.U(M, u05, M2, M2, M2, M2));
        km9 L = eve.L(eve.u0(i2, aveVar), 0, 0);
        ImageView imageView = this.n;
        imageView.setBackground(L);
        int u06 = eve.u0(i3, aveVar);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        imageView.setColorFilter(new PorterDuffColorFilter(u06, mode));
        this.f.setColorFilter(new PorterDuffColorFilter(eve.u0(i, aveVar), mode));
    }
}

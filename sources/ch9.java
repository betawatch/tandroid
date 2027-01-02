// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.net.Uri;
import android.os.Build;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.IdentityHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class ch9 extends e implements fq7 {
    public p39 A0;
    public uv5 B0;
    public si3 C0;
    public s4f D0;
    public d24 E0;
    public boolean F0;
    public boolean G0;
    public RectF H;
    public int H0;
    public boolean I;
    public int I0;
    public final int[] J;
    public int J0;
    public int[] K;
    public boolean K0;
    public int[] L;
    public rg9 L0;
    public float M;
    public int M0;
    public ku1 N;
    public boolean N0;
    public Runnable O;
    public int O0;
    public Runnable P;
    public boolean P0;
    public boolean Q;
    public final Runnable Q0;
    public final ArrayList R;
    public sg9 R0;
    public wg9 S;
    public h77 S0;
    public ni9 T;
    public ValueAnimator T0;
    public View U;
    public float U0;
    public View V;
    public kg9 V0;
    public FrameLayout W;
    public int W0;
    public ImageView X;
    public int X0;
    public LinearLayout Y;
    public int Y0;
    public ImageView Z;
    public boolean Z0;
    public final Editable a;
    public ImageView a0;
    public int a1;
    public final prc b;
    public FrameLayout b0;
    public int b1;
    public int c;
    public FrameLayout c0;
    public int c1;
    public int d;
    public FrameLayout d0;
    public boolean d1;
    public boolean e;
    public LinearLayout e0;
    public final String f;
    public wy1 f0;
    public ImageView g0;
    public CharSequence h;
    public w94 h0;
    public LinearLayout i0;
    public final ArrayList j0;
    public ImageView k0;
    public rve l0;
    public LinearLayout m0;
    public CharSequence n;
    public xg9 n0;
    public int o0;
    public final ArrayList p0;
    public LinearLayout q0;
    public n57 r;
    public LinearLayout r0;
    public r92 s;
    public LinearLayout s0;
    public yg9 t0;
    public yg9 u0;
    public yg9 v0;
    public pr1 w;
    public yg9 w0;
    public final Rect x;
    public yg9 x0;
    public zm0 y;
    public yg9 y0;
    public FrameLayout z0;

    public ch9(prc prcVar) {
        super(null);
        this.c = -1;
        this.d = -1;
        this.x = new Rect();
        this.J = new int[2];
        this.M = 1.0f;
        this.R = new ArrayList();
        this.j0 = new ArrayList();
        this.o0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.p0 = new ArrayList();
        this.M0 = 0;
        this.O0 = -1;
        this.Q0 = new ng9(this, (byte) 0);
        this.b = prcVar;
    }

    public static String j0(int i) {
        if (i == 1) {
            return md6.M0(2131754849, null);
        }
        if (i == 2) {
            return md6.M0(2131754855, null);
        }
        if (i == 4) {
            return md6.M0(2131754850, null);
        }
        if (i == 7) {
            return md6.M0(2131754859, null);
        }
        if (i != 9) {
            return null;
        }
        return md6.M0(2131754864, null);
    }

    public static String l0(int i) {
        if (i == 1) {
            return md6.M0(2131753626, null);
        }
        if (i == 2) {
            return md6.M0(2131748729, null);
        }
        if (i == 16) {
            return md6.M0(2131743240, null);
        }
        if (i == 8) {
            return md6.M0(2131743788, null);
        }
        if (i == 256) {
            return md6.M0(2131744679, null);
        }
        if (i == 4) {
            return md6.M0(2131747951, null);
        }
        if (i == 65536) {
            return md6.M0(2131748945, null);
        }
        if (i == 16384) {
            return md6.M0(2131743776, null);
        }
        if (i == 32768) {
            return md6.M0(2131743678, null);
        }
        return null;
    }

    public static void z0(ave aveVar, Context context, Runnable runnable, Runnable runnable2) {
        ny0 g = s98.g(1, aveVar, context, false);
        LinearLayout j = s98.j(context, 1);
        g.Q = j;
        ImageView m = vd4.m(context, R.drawable.large_article);
        m.setScaleType(ImageView.ScaleType.CENTER);
        int M = pm.M(80.0f);
        int i = eve.xi;
        ShapeDrawable I = eve.I(M, eve.u0(i, aveVar));
        bwe M2 = fwe.M(i);
        m.setBackground(I);
        fwe.j(m, I, M2, null, aveVar);
        j.addView(m, f2i.t(80, 80, 1, 0, 18, 0, 0));
        TextView textView = new TextView(context);
        textView.setText(md6.M0(2131753994, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pm.o());
        textView.setGravity(17);
        int i2 = eve.A6;
        fwe.X(textView, i2, aveVar);
        TextView i3 = dja.i(j, textView, f2i.t(-1, -2, 49, 25, 16, 25, 0), context);
        i3.setText(pm.X2(md6.M0(2131753995, null)));
        i3.setTextSize(1, 14.0f);
        i3.setGravity(17);
        fwe.X(i3, i2, aveVar);
        j.addView(i3, f2i.t(-1, -2, 49, 25, 11, 25, 0));
        e61 g2 = dja.g(24, aveVar, context, true);
        g2.setText(md6.M0(2131753996, null));
        j.addView(g2, f2i.t(-1, 48, 49, 14, 31, 14, 0));
        e61 g3 = dja.g(24, aveVar, context, false);
        g3.setText(md6.M0(2131753997, null));
        j.addView(g3, f2i.t(-1, 48, 49, 14, 2, 14, 6));
        g.show();
        g2.setOnClickListener(new og9(g, runnable2, (byte) 0));
        g3.setOnClickListener(new og9(g, runnable, (byte) 1));
    }

    public final boolean A0() {
        Runnable runnable;
        if (this.N == null || this.r != null || !this.T.v2()) {
            return false;
        }
        prc n2 = this.Q ? null : this.T.n2();
        if (n2 == null && (runnable = this.P) != null) {
            runnable.run();
        }
        pr1 pr1Var = this.N.e0;
        if (n2 != null && !this.Q) {
            ni9 ni9Var = this.T;
            if (ni9Var.p3() && !n8i.d(ni9Var.w3, ni9Var.x3) && pr1Var != null) {
                SpannableStringBuilder g = n8i.g(this.T.w3);
                ku1 ku1Var = pr1Var.H3;
                if (pr1Var.I0 == null) {
                    return true;
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(g);
                lw3.m(spannableStringBuilder, pr1Var.I0.getPaint().getFontMetricsInt(), false, null, 0);
                pn[] pnVarArr = (pn[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), pn.class);
                if (pnVarArr != null) {
                    for (pn pnVar : pnVarArr) {
                        pnVar.applyFontMetrics(pr1Var.I0.getPaint().getFontMetricsInt(), en.f());
                    }
                }
                d39.c(spannableStringBuilder);
                if (ku1Var != null) {
                    CharSequence[] charSequenceArr = {new SpannableStringBuilder(spannableStringBuilder)};
                    ut6.e0(pr1Var.U).W1(ku1Var.a(), ku1Var.U5(ku1Var.K5), charSequenceArr[0], ut6.e0(pr1Var.U).Z(charSequenceArr, true, false), null, null, null, 0L, false, false, null);
                }
                pr1Var.setRichDraftPreview(null);
                if (pr1Var.I0.getText() != null) {
                    pr1Var.I0.getText().clear();
                }
                pr1Var.setFieldText(spannableStringBuilder);
                return true;
            }
        }
        ut6 mediaDataController = getMediaDataController();
        long a = this.N.a();
        ku1 ku1Var2 = this.N;
        mediaDataController.W1(a, ku1Var2.U5(ku1Var2.K5), "", null, null, null, null, 0L, false, false, n2);
        prc prcVar = n2;
        if (pr1Var == null) {
            return true;
        }
        pr1Var.setRichDraftPreview(prcVar);
        return true;
    }

    public final kg9 B0() {
        kg9 focusedEditTextOrNull = this.T.getFocusedEditTextOrNull();
        if (focusedEditTextOrNull == null) {
            kg9 kg9Var = this.V0;
            return kg9Var != null ? kg9Var : this.T.U2();
        }
        this.V0 = focusedEditTextOrNull;
        this.W0 = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
        return focusedEditTextOrNull;
    }

    public final int C0(kg9 kg9Var) {
        return (kg9Var != this.V0 || this.T.getFocusedEditTextOrNull() == kg9Var) ? Math.max(0, kg9Var.getSelectionEnd()) : Math.min(this.W0, kg9Var.length());
    }

    public final void D0() {
        byte b = 0;
        if (!r0()) {
            if (p0()) {
                sk.I(getParentActivity(), this.N.a(), new dk8(this, (byte) 10), getResourceProvider());
                return;
            } else {
                E0(0, 0, true);
                return;
            }
        }
        Activity parentActivity = getParentActivity();
        ni9 ni9Var = this.T;
        Objects.requireNonNull(ni9Var);
        z0(getResourceProvider(), parentActivity, new f72(ni9Var, b), new ng9(this, (byte) 4));
    }

    /* JADX WARN: Type inference failed for: r0v19, types: [sg9] */
    public final void E0(final int i, final int i2, final boolean z) {
        pr1 pr1Var;
        iy1 iy1Var;
        if (r0()) {
            Activity parentActivity = getParentActivity();
            ni9 ni9Var = this.T;
            Objects.requireNonNull(ni9Var);
            z0(getResourceProvider(), parentActivity, new f72(ni9Var, (byte) 0), new ng9(this, (byte) 4));
            return;
        }
        if (this.N == null || !this.T.p3() || this.T.r3()) {
            return;
        }
        if (!this.T.R3()) {
            O0();
            return;
        }
        if (!rd7.w1(this.currentAccount).I4()) {
            pr1 pr1Var2 = this.N.e0;
            if (pr1Var2 != null) {
                this.Q = true;
                Runnable runnable = this.O;
                if (runnable != null) {
                    runnable.run();
                }
                pr1Var2.K1(n8i.g(this.T.w3), z, i, i2);
                finishFragment();
                return;
            }
            return;
        }
        this.Q = true;
        final ArrayList e3 = this.T.e3();
        if (e3.isEmpty()) {
            return;
        }
        final ArrayList G2 = this.T.G2();
        final ArrayList D2 = this.T.D2();
        final ArrayList a = l8i.a(this.currentAccount, e3);
        final long a2 = this.N.a();
        ku1 ku1Var = this.N;
        final n57 n57Var = ku1Var.K5;
        final n57 n57Var2 = ku1Var.q4;
        final bu1 bu1Var = ku1Var.I5;
        final long t7 = ku1Var.t7();
        final j4a h7 = this.N.h7();
        final n57 n57Var3 = this.r;
        ?? r0 = new Runnable() { // from class: sg9
            @Override // java.lang.Runnable
            public final void run() {
                ch9.this.u0(n57Var3, e3, G2, D2, a, a2, n57Var, n57Var2, bu1Var, z, i, i2, h7, t7);
            }
        };
        Runnable runnable2 = this.O;
        if (runnable2 != null) {
            runnable2.run();
        }
        if (n57Var3 == null && (pr1Var = this.N.e0) != null && (iy1Var = pr1Var.R3) != null) {
            iy1Var.P(null, z, i, i2, 0L);
        }
        if (i == 0 || n57Var3 != null) {
            r0.run();
            finishFragment();
        } else {
            this.R0 = r0;
            finishFragment();
        }
    }

    public final void F0(boolean z) {
        ArrayList arrayList = this.p0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            yg9 yg9Var = (yg9) obj;
            if (((Integer) yg9Var.getTag()).intValue() == 1) {
                yg9Var.setEnabled(z);
            }
        }
    }

    public final void G0(boolean z, boolean z2) {
        yg9 yg9Var = this.u0;
        if (yg9Var != null) {
            yg9Var.setEnabled(z);
        }
        yg9 yg9Var2 = this.v0;
        if (yg9Var2 != null) {
            yg9Var2.setEnabled(z2);
        }
        yg9 yg9Var3 = this.w0;
        if (yg9Var3 != null) {
            yg9Var3.setEnabled(z);
        }
        yg9 yg9Var4 = this.x0;
        if (yg9Var4 != null) {
            yg9Var4.setEnabled(z);
        }
    }

    public final void H0(boolean z, boolean z2) {
        if (this.N0 == z && z2) {
            return;
        }
        this.N0 = z;
        float f = z ? 1.15f : 1.0f;
        p39 p39Var = this.A0;
        if (z2) {
            p39Var.animate().scaleX(f).scaleY(f).setDuration(180L).setInterpolator(q33.h).start();
        } else {
            p39Var.animate().cancel();
            this.A0.setScaleX(f);
            this.A0.setScaleY(f);
        }
        fwe.s(this.A0, z ? eve.k7 : eve.A6, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        n39 animatedDrawable = this.A0.getAnimatedDrawable();
        if (animatedDrawable != null) {
            if (z) {
                if (animatedDrawable.e0 > 34) {
                    animatedDrawable.J(0, false, false);
                }
                animatedDrawable.L(33);
            } else {
                animatedDrawable.L(0);
            }
            animatedDrawable.start();
        }
    }

    public final void I0() {
        this.s.getLocationInWindow(this.J);
        if (this.H == null) {
            this.H = new RectF();
        }
        RectF rectF = new RectF(this.y.getBounds());
        this.H = rectF;
        rectF.offset(r1[0], r1[1]);
        int[] iArr = this.K;
        if (iArr == null) {
            iArr = new int[2];
            this.K = iArr;
        }
        this.w.getLocationInWindow(iArr);
        int[] iArr2 = this.L;
        if (iArr2 == null) {
            iArr2 = new int[2];
            this.L = iArr2;
        }
        iArr2[0] = this.T.getPaddingLeft();
        this.L[1] = this.T.getPaddingTop();
        this.L[0] = (int) (r0[0] - (this.w.I0.getX() - pm.M(16.0f)));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void J0() {
        em0 V2;
        int i;
        int size;
        int i2;
        fte textSelectionHelper = this.T.getTextSelectionHelper();
        if (textSelectionHelper == null || !textSelectionHelper.w()) {
            V2 = this.T.V2();
        } else {
            int i3 = textSelectionHelper.p0;
            V2 = i3 == textSelectionHelper.s0 ? this.T.J4(i3) : null;
        }
        if (this.T.W2() == null) {
            if (V2 != null) {
                if (!V2.a() && !V2.b() && !V2.c()) {
                    oic oicVar = V2.b;
                    if (!(oicVar instanceof ejc)) {
                        if (!(oicVar instanceof kkc)) {
                            if (oicVar instanceof fjc) {
                                i = 8;
                            } else if ((oicVar instanceof ojc) || (oicVar instanceof pjc) || (oicVar instanceof qjc) || (oicVar instanceof rjc) || (oicVar instanceof sjc) || (oicVar instanceof tjc) || (oicVar instanceof akc) || (oicVar instanceof dkc) || (oicVar instanceof vic) || (oicVar instanceof ekc) || (oicVar instanceof ljc)) {
                                i = 1;
                            } else if ((oicVar instanceof bkc) || (oicVar instanceof okc) || (oicVar instanceof bjc) || (oicVar instanceof gkc)) {
                                i = 3;
                            } else if ((oicVar instanceof ric) || (oicVar instanceof gjc)) {
                                i = 5;
                            } else if (oicVar instanceof wjc) {
                                i = 6;
                            } else if (oicVar instanceof xjc) {
                                i = 7;
                            }
                            ArrayList arrayList = this.j0;
                            size = arrayList.size();
                            i2 = 0;
                            while (i2 < size) {
                                Object obj = arrayList.get(i2);
                                i2++;
                                yg9 yg9Var = (yg9) obj;
                                int intValue = ((Integer) yg9Var.getTag()).intValue();
                                yg9Var.setSelected(i == intValue);
                                if (i == intValue) {
                                    yg9Var.setEnabled(true);
                                    if (V2 == null) {
                                        yg9Var.a();
                                    } else if (i == 1) {
                                        oic oicVar2 = V2.b;
                                        if (oicVar2 instanceof ojc) {
                                            yg9Var.e(R.drawable.iv_h1);
                                        } else if (oicVar2 instanceof pjc) {
                                            yg9Var.e(R.drawable.iv_h2);
                                        } else if (oicVar2 instanceof qjc) {
                                            yg9Var.e(R.drawable.iv_h3);
                                        } else if (oicVar2 instanceof rjc) {
                                            yg9Var.e(R.drawable.iv_h4);
                                        } else if (oicVar2 instanceof sjc) {
                                            yg9Var.e(R.drawable.iv_h5);
                                        } else if (oicVar2 instanceof tjc) {
                                            yg9Var.e(R.drawable.iv_h6);
                                        } else if (oicVar2 instanceof dkc) {
                                            yg9Var.e(R.drawable.iv_code);
                                        } else if (oicVar2 instanceof vic) {
                                            yg9Var.e(R.drawable.iv_quote);
                                        } else if (oicVar2 instanceof ekc) {
                                            yg9Var.e(R.drawable.iv_pullquote);
                                        } else if (oicVar2 instanceof ljc) {
                                            yg9Var.e(R.drawable.iv_footer);
                                        } else {
                                            yg9Var.a();
                                        }
                                    } else if (i == 2) {
                                        if (V2.a()) {
                                            yg9Var.e(R.drawable.iv_todo);
                                        } else if (V2.c()) {
                                            yg9Var.e(R.drawable.iv_ordered_list);
                                        } else {
                                            yg9Var.a();
                                        }
                                    } else if (i == 8) {
                                        yg9Var.e(R.drawable.iv_details);
                                    } else {
                                        yg9Var.a();
                                    }
                                } else {
                                    yg9Var.setEnabled(i != 4);
                                    yg9Var.a();
                                }
                            }
                        }
                    }
                }
                i = 2;
                ArrayList arrayList2 = this.j0;
                size = arrayList2.size();
                i2 = 0;
                while (i2 < size) {
                }
            }
            i = 0;
            ArrayList arrayList22 = this.j0;
            size = arrayList22.size();
            i2 = 0;
            while (i2 < size) {
            }
        }
        i = 4;
        ArrayList arrayList222 = this.j0;
        size = arrayList222.size();
        i2 = 0;
        while (i2 < size) {
        }
    }

    public final void K0(int i, boolean z) {
        if (this.O0 == i) {
            return;
        }
        this.O0 = i;
        LinearLayout linearLayout = this.e0;
        if (z) {
            linearLayout.setVisibility(0);
            ViewPropertyAnimator duration = this.e0.animate().alpha(this.O0 == 0 ? 1.0f : 0.0f).scaleX(this.O0 == 0 ? 1.0f : 0.8f).scaleY(this.O0 == 0 ? 1.0f : 0.8f).translationY(this.O0 == 0 ? 0.0f : pm.M(30.0f)).setDuration(420L);
            q33 q33Var = q33.h;
            duration.setInterpolator(q33Var).withEndAction(new ng9(this, (byte) 1)).start();
            this.l0.setVisibility(0);
            this.l0.animate().alpha(this.O0 == 1 ? 1.0f : 0.0f).scaleX(this.O0 == 1 ? 1.0f : 0.8f).scaleY(this.O0 == 1 ? 1.0f : 0.8f).translationY(this.O0 == 1 ? 0.0f : pm.M(30.0f)).setDuration(420L).setInterpolator(q33Var).withEndAction(new ng9(this, (byte) 2)).start();
            this.z0.setVisibility(0);
            this.z0.animate().alpha(this.O0 == 2 ? 1.0f : 0.0f).scaleX(this.O0 == 2 ? 1.0f : 0.8f).scaleY(this.O0 == 2 ? 1.0f : 0.8f).setDuration(420L).setInterpolator(q33Var).withEndAction(new ng9(this, (byte) 3)).start();
            return;
        }
        linearLayout.setVisibility(i == 0 ? 0 : 8);
        this.e0.setAlpha(i == 0 ? 1.0f : 0.0f);
        this.e0.setScaleX(i == 0 ? 1.0f : 0.8f);
        this.e0.setScaleY(i == 0 ? 1.0f : 0.8f);
        this.e0.setTranslationY(i == 0 ? 0.0f : pm.M(30.0f));
        this.l0.setVisibility(i == 1 ? 0 : 8);
        this.l0.setAlpha(i == 1 ? 1.0f : 0.0f);
        this.l0.setScaleX(i == 1 ? 1.0f : 0.8f);
        this.l0.setScaleY(i == 1 ? 1.0f : 0.8f);
        this.l0.setTranslationY(i == 1 ? 0.0f : pm.M(30.0f));
        this.z0.setVisibility(i != 2 ? 8 : 0);
        this.z0.setAlpha(i == 2 ? 1.0f : 0.0f);
        this.z0.setScaleX(i == 2 ? 1.0f : 0.8f);
        this.z0.setScaleY(i == 2 ? 1.0f : 0.8f);
    }

    public final void L0() {
        boolean z;
        boolean z2;
        int max;
        int max2;
        fte textSelectionHelper = this.T.getTextSelectionHelper();
        ArrayList arrayList = this.p0;
        if (arrayList.isEmpty() || textSelectionHelper == null || !textSelectionHelper.w()) {
            return;
        }
        yg9 yg9Var = this.y0;
        boolean z3 = false;
        if (yg9Var != null) {
            ni9 ni9Var = this.T;
            int[] M4 = ni9Var.M4();
            yg9Var.setSelected(M4 != null && ni9Var.M3(M4[0], M4[1]));
        }
        boolean Q3 = this.T.Q3();
        ni9 ni9Var2 = this.T;
        if (Q3) {
            fte textSelectionHelper2 = ni9Var2.getTextSelectionHelper();
            int i = textSelectionHelper2.p0;
            int i2 = textSelectionHelper2.q0;
            int i3 = textSelectionHelper2.t0;
            int i4 = textSelectionHelper2.r0;
            int i5 = textSelectionHelper2.u0;
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList.get(i6);
                i6++;
                yg9 yg9Var2 = (yg9) obj;
                yg9Var2.setSelected(this.T.P3(((Integer) yg9Var2.getTag()).intValue(), i, i2, i4, i3, i5));
            }
            boolean z4 = i2 == i3;
            kg9 Z4 = z4 ? this.T.Z4(i, i2) : null;
            int max3 = Math.max(0, Math.min(i4, i5));
            int max4 = Z4 == null ? 0 : Math.max(0, Math.min(Math.max(i4, i5), Z4.length()));
            yg9 yg9Var3 = this.u0;
            if (yg9Var3 != null) {
                yg9Var3.setSelected(Z4 != null && max3 < max4 && gqg.h(Z4.getText(), max3, max4));
            }
            yg9 yg9Var4 = this.w0;
            if (yg9Var4 != null) {
                if (Z4 != null && max3 < max4 && gqg.g(Z4.getText(), max3, max4)) {
                    z3 = true;
                }
                yg9Var4.setSelected(z3);
            }
            F0(true);
            G0(z4, this.T.p2());
            return;
        }
        if (ni9Var2.B3()) {
            fte textSelectionHelper3 = this.T.getTextSelectionHelper();
            kg9 x2 = this.T.x2(textSelectionHelper3.p0);
            int i7 = textSelectionHelper3.r0;
            int i8 = textSelectionHelper3.u0;
            if (x2 == null) {
                max2 = 0;
                max = 0;
            } else {
                max = Math.max(0, Math.min(Math.min(i7, i8), x2.length()));
                max2 = Math.max(0, Math.min(Math.max(i7, i8), x2.length()));
            }
            int size2 = arrayList.size();
            int i9 = 0;
            while (i9 < size2) {
                Object obj2 = arrayList.get(i9);
                i9++;
                yg9 yg9Var5 = (yg9) obj2;
                yg9Var5.setSelected((x2 == null || max >= max2 || (x2.c(max, max2) & ((Integer) yg9Var5.getTag()).intValue()) == 0) ? false : true);
            }
            yg9 yg9Var6 = this.u0;
            if (yg9Var6 != null) {
                yg9Var6.setSelected(x2 != null && max < max2 && gqg.h(x2.getText(), max, max2));
            }
            yg9 yg9Var7 = this.w0;
            if (yg9Var7 != null) {
                if (x2 != null && max < max2 && gqg.g(x2.getText(), max, max2)) {
                    z3 = true;
                }
                yg9Var7.setSelected(z3);
            }
            F0(true);
            G0(true, this.T.p2());
            return;
        }
        int i10 = textSelectionHelper.p0;
        int i11 = textSelectionHelper.s0;
        int i12 = textSelectionHelper.r0;
        int i13 = textSelectionHelper.u0;
        boolean z5 = i10 >= 0 && i11 >= 0 && i11 >= i10 && i11 < this.T.A4.size();
        int size3 = arrayList.size();
        int i14 = 0;
        while (i14 < size3) {
            int i15 = i14 + 1;
            yg9 yg9Var8 = (yg9) arrayList.get(i14);
            yg9Var8.setSelected(z5 && this.T.O3(((Integer) yg9Var8.getTag()).intValue(), i10, i12, i11, i13));
            i14 = i15;
        }
        F0(!this.T.N3());
        yg9 yg9Var9 = this.u0;
        if (yg9Var9 != null) {
            if (z5) {
                Editable S4 = this.T.S4(i10, i12, i11, i13);
                if (S4 == null ? false : gqg.h(S4, Math.max(0, Math.min(i12, i13)), Math.max(i12, i13))) {
                    z2 = true;
                    yg9Var9.setSelected(z2);
                }
            }
            z2 = false;
            yg9Var9.setSelected(z2);
        }
        yg9 yg9Var10 = this.w0;
        if (yg9Var10 != null) {
            if (z5) {
                Editable S42 = this.T.S4(i10, i12, i11, i13);
                if (S42 == null ? false : gqg.g(S42, Math.max(0, Math.min(i12, i13)), Math.max(i12, i13))) {
                    z = true;
                    yg9Var10.setSelected(z);
                }
            }
            z = false;
            yg9Var10.setSelected(z);
        }
        if (z5 && i10 == i11) {
            z3 = true;
        }
        G0(z3, this.T.p2());
    }

    public final void M0() {
        boolean v2 = this.T.v2();
        gh9 gh9Var = this.T.U3;
        boolean z = (gh9Var == null || gh9Var.c.isEmpty()) ? false : true;
        ImageView imageView = this.Z;
        if (imageView != null) {
            imageView.setEnabled(v2);
            this.Z.setAlpha(v2 ? 1.0f : 0.35f);
        }
        ImageView imageView2 = this.a0;
        if (imageView2 != null) {
            imageView2.setEnabled(z);
            this.a0.setAlpha(z ? 1.0f : 0.35f);
        }
    }

    public final void N0() {
        int i = 0;
        boolean z = (rd7.w1(this.currentAccount).I4() || yhf.h(this.currentAccount).p()) ? false : true;
        ArrayList arrayList = this.R;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((yg9) obj).setPremiumLocked(z);
        }
    }

    public final void O0() {
        if (this.C0 == null) {
            return;
        }
        boolean R3 = this.T.R3();
        this.C0.setEnabled(R3);
        qm8.t(this.C0.animate(), R3 ? 1.0f : 0.5f, 150L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.actionBar.setCastShadows(false);
        this.actionBar.setAddToContainer(false);
        ArrayList arrayList = this.R;
        arrayList.clear();
        this.S = new wg9(this, context);
        setHasOwnBackground(true);
        this.S.setFocusable(true);
        this.S.setFocusableInTouchMode(true);
        if (Build.VERSION.SDK_INT >= 26) {
            this.S.setDefaultFocusHighlightEnabled(false);
        }
        this.I0 = rd7.f1().getInt("kbd_height", pm.M(200.0f));
        this.J0 = rd7.f1().getInt("kbd_height_land3", pm.M(200.0f));
        rg9 rg9Var = new rg9();
        this.L0 = rg9Var;
        this.S.r.add(rg9Var);
        byte b = 16;
        ni9 ni9Var = new ni9(context, this.currentAccount, getResourceProvider(), new i88(this, b));
        this.T = ni9Var;
        ni9Var.setFileRefParentObject(this.r);
        this.S.addView(this.T, f2i.e(-1, -1, jq7.D1));
        this.S.addView(this.T.getOverlayView(), f2i.c(-1.0f, -1));
        prc prcVar = this.b;
        if (prcVar != null) {
            ni9 ni9Var2 = this.T;
            ArrayList arrayList2 = ni9Var2.w3;
            ni9Var2.v3 = prcVar;
            ni9.b3(arrayList2, prcVar.blocks, ni9Var2.x3);
            ni9Var2.b4();
            for (int i = 0; i < arrayList2.size(); i++) {
                ni9Var2.F4((em0) arrayList2.get(i));
            }
            ni9Var2.j3.O(false);
        } else {
            String str = this.f;
            if (str != null) {
                ni9 ni9Var3 = this.T;
                CharSequence charSequence = this.h;
                CharSequence charSequence2 = this.n;
                HashMap hashMap = ni9Var3.x3;
                ArrayList arrayList3 = ni9Var3.w3;
                if (!TextUtils.isEmpty(charSequence)) {
                    ni9.b3(arrayList3, n8i.b(charSequence), hashMap);
                }
                arrayList3.addAll(ni9Var3.G4(j8i.z(str, hashMap)));
                if (!TextUtils.isEmpty(charSequence2)) {
                    ni9.b3(arrayList3, n8i.b(charSequence2), hashMap);
                }
                ni9Var3.b4();
                ni9Var3.j3.O(false);
            } else {
                Editable editable = this.a;
                if (editable != null) {
                    this.T.setInitialText(editable);
                }
            }
        }
        gh9 gh9Var = this.T.U3;
        if (gh9Var != null) {
            gh9Var.j();
        }
        View view = new View(context);
        this.U = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i2 = eve.X5;
        view.setBackground(new GradientDrawable(orientation, new int[]{getThemedColor(i2), eve.q1(0.0f, getThemedColor(i2))}));
        this.S.addView(this.U, f2i.e(-1, 68, 55));
        View view2 = new View(context);
        this.V = view2;
        view2.setBackground(new GradientDrawable(orientation, new int[]{eve.q1(0.0f, getThemedColor(i2)), getThemedColor(i2)}));
        this.S.addView(this.V, f2i.e(-1, 68, 87));
        FrameLayout frameLayout = new FrameLayout(context);
        this.W = frameLayout;
        frameLayout.setClipChildren(false);
        this.W.setClipToPadding(false);
        this.S.addView(this.W, f2i.e(-1, 68, 55));
        ImageView imageView = new ImageView(context);
        this.X = imageView;
        imageView.setImageResource(R.drawable.ic_ab_back);
        ImageView imageView2 = this.X;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        ImageView imageView3 = this.X;
        int themedColor = getThemedColor(i2);
        int themedColor2 = getThemedColor(i2);
        int i3 = eve.c6;
        imageView3.setBackground(new bh9(eve.X(themedColor, eve.s(themedColor2, getThemedColor(i3)), pm.M(22.0f), pm.M(22.0f))));
        ImageView imageView4 = this.X;
        int i4 = eve.A6;
        ave resourceProvider = getResourceProvider();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        fwe.s(imageView4, i4, resourceProvider, mode);
        bai.a(this.X);
        this.X.setContentDescription(md6.M0(2131754874, null));
        this.X.setOnClickListener(new mg9(this, (byte) 2));
        this.W.addView(this.X, f2i.d(44, 44.0f, 51, 8.0f, 8.0f, 8.0f, 8.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.Y = linearLayout;
        linearLayout.setOrientation(0);
        this.Y.setBackground(new bh9(eve.Z(pm.M(22.0f), getThemedColor(i2))));
        this.W.addView(this.Y, f2i.d(82, 44.0f, 53, 8.0f, 8.0f, 8.0f, 8.0f));
        ImageView imageView5 = new ImageView(context);
        this.Z = imageView5;
        imageView5.setImageResource(R.drawable.iv_undo);
        this.Z.setScaleType(scaleType);
        fwe.R(this.Z, eve.d0(getThemedColor(i3), 1, -1), null, fwe.M(i3), getResourceProvider());
        fwe.s(this.Z, i4, getResourceProvider(), mode);
        bai.a(this.Z);
        this.Z.setContentDescription(md6.M0(2131743238, null));
        this.Z.setOnClickListener(new mg9(this, (byte) 3));
        this.Y.addView(this.Z, f2i.r(41, 41, 16));
        ImageView imageView6 = new ImageView(context);
        this.a0 = imageView6;
        imageView6.setImageResource(R.drawable.iv_redo);
        this.a0.setScaleType(scaleType);
        fwe.R(this.a0, eve.d0(getThemedColor(i3), 1, -1), null, fwe.M(i3), getResourceProvider());
        fwe.s(this.a0, i4, getResourceProvider(), mode);
        bai.a(this.a0);
        this.a0.setContentDescription(md6.M0(2131745873, null));
        this.a0.setOnClickListener(new mg9(this, (byte) 4));
        this.Y.addView(this.a0, f2i.r(41, 41, 16));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.c0 = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.c0.setClipToPadding(false);
        this.S.addView(this.c0, f2i.e(-1, jq7.p2, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.d0 = frameLayout3;
        frameLayout3.setClipChildren(false);
        this.d0.setClipToPadding(false);
        this.c0.addView(this.d0, f2i.e(-1, jq7.p2, 87));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.e0 = linearLayout2;
        linearLayout2.setClipToPadding(false);
        this.e0.setClipChildren(false);
        this.e0.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
        this.d0.addView(this.e0, f2i.e(-1, 60, 87));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.b0 = frameLayout4;
        this.d0.addView(frameLayout4, f2i.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 60.0f));
        ImageView imageView7 = new ImageView(context);
        this.g0 = imageView7;
        imageView7.setImageDrawable(new sd(context));
        this.g0.setScaleType(scaleType);
        fwe.s(this.g0, i4, getResourceProvider(), mode);
        this.g0.setBackground(new bh9(eve.X(getThemedColor(i2), eve.s(getThemedColor(i2), getThemedColor(i3)), pm.M(22.0f), pm.M(22.0f))));
        this.e0.addView(this.g0, f2i.q(44, 44, 0.0f, 19, 0, 0, 8, 0));
        bai.a(this.g0);
        this.g0.setContentDescription(md6.M0(2131755003, null));
        this.g0.setOnClickListener(new mg9(this, (byte) 5));
        FrameLayout frameLayout5 = new FrameLayout(context);
        frameLayout5.setClipToPadding(false);
        frameLayout5.setClipChildren(false);
        FrameLayout frameLayout6 = new FrameLayout(context);
        frameLayout6.setBackground(new bh9(eve.Z(pm.M(22.0f), getThemedColor(i2))));
        frameLayout5.addView(frameLayout6, f2i.e(-2, 44, 81));
        w94 w94Var = new w94(context, (byte) 1);
        this.h0 = w94Var;
        w94Var.setClipToOutline(true);
        this.h0.setOutlineProvider(new jk((byte) 12));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.i0 = linearLayout3;
        linearLayout3.setPadding(pm.M(2.0f), 0, pm.M(2.0f), 0);
        this.i0.setOrientation(0);
        this.h0.addView(this.i0);
        frameLayout6.addView(this.h0, f2i.c(-1.0f, -1));
        wy1 wy1Var = new wy1(context, 24);
        this.f0 = wy1Var;
        wy1Var.setPadding(pm.M(7.0f), pm.M(7.0f), pm.M(7.0f), pm.M(7.0f));
        fwe.s(this.f0, i4, getResourceProvider(), mode);
        fwe.R(this.f0, eve.X(getThemedColor(i2), getThemedColor(i3), pm.M(20.0f), pm.M(20.0f)), fwe.M(i2), fwe.M(i3), getResourceProvider());
        this.f0.j(uy1.e, false);
        this.i0.addView(this.f0, f2i.r(38, 38, 16));
        bai.a(this.f0);
        this.f0.setContentDescription(md6.M0(2131754880, null));
        this.f0.setOnClickListener(new mg9(this, (byte) 6));
        byte b2 = 7;
        e0(R.drawable.iv_text, 1, false).setOnClickListener(new pr8(this, context, b2));
        e0(R.drawable.iv_lists, 2, true).setOnClickListener(new mg9(this, b2));
        e0(R.drawable.iv_table, 4, true).setOnClickListener(new mg9(this, (byte) 8));
        e0(R.drawable.iv_math, 7, true).setOnClickListener(new mg9(this, (byte) 9));
        ImageView imageView8 = new ImageView(context);
        this.k0 = imageView8;
        imageView8.setImageResource(R.drawable.outline_poll_attach_24);
        this.k0.setScaleType(scaleType);
        fwe.s(this.k0, i4, getResourceProvider(), mode);
        fwe.R(this.k0, eve.X(getThemedColor(i2), getThemedColor(i3), pm.M(20.0f), pm.M(20.0f)), fwe.M(i2), fwe.M(i3), getResourceProvider());
        this.i0.addView(this.k0, f2i.t(38, 38, 16, 2, 0, 0, 0));
        bai.a(this.k0);
        this.k0.setContentDescription(md6.M0(2131754917, null));
        this.k0.setOnClickListener(new mg9(this, (byte) 11));
        this.e0.addView(frameLayout5, f2i.l(1.0f, 0, 44));
        rve rveVar = new rve((byte) 14, context, this);
        this.l0 = rveVar;
        rveVar.setOrientation(0);
        this.l0.setClipToPadding(false);
        this.l0.setClipChildren(false);
        this.l0.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
        this.c0.addView(this.l0, f2i.e(-2, 60, 81));
        FrameLayout frameLayout7 = new FrameLayout(context);
        this.z0 = frameLayout7;
        frameLayout7.setClipChildren(false);
        this.z0.setClipToPadding(false);
        this.z0.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
        this.c0.addView(this.z0, f2i.e(80, 60, 81));
        p39 p39Var = new p39(context);
        this.A0 = p39Var;
        p39Var.f(R.raw.group_pip_delete_icon, pm.M(16.0f), pm.M(16.0f), null);
        n39 animatedDrawable = this.A0.getAnimatedDrawable();
        if (animatedDrawable != null) {
            animatedDrawable.h = true;
            animatedDrawable.G(0);
            animatedDrawable.L(0);
        }
        this.A0.setScaleType(scaleType);
        fwe.s(this.A0, i4, getResourceProvider(), mode);
        this.A0.setBackground(new bh9(eve.Z(pm.M(22.0f), getThemedColor(i2))));
        this.z0.addView(this.A0, f2i.e(-1, -1, jq7.D1));
        FrameLayout frameLayout8 = new FrameLayout(context);
        frameLayout8.setBackground(new bh9(eve.Z(pm.M(22.0f), getThemedColor(i2))));
        this.l0.addView(frameLayout8, f2i.c(44.0f, -2));
        xg9 xg9Var = new xg9(this, context);
        this.n0 = xg9Var;
        xg9Var.setHorizontalScrollBarEnabled(false);
        this.n0.setClipToOutline(true);
        byte b3 = 13;
        this.n0.setOutlineProvider(new jk(b3));
        frameLayout8.addView(this.n0, f2i.c(-1.0f, -1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.m0 = linearLayout4;
        linearLayout4.setOrientation(0);
        this.m0.setPadding(pm.M(2.0f), 0, pm.M(2.0f), 0);
        this.n0.addView(this.m0, new FrameLayout.LayoutParams(-2, -1));
        g0(context, R.drawable.formatting_bold, 1, false);
        g0(context, R.drawable.formatting_italic, 2, false);
        g0(context, R.drawable.formatting_underline, 16, false);
        g0(context, R.drawable.formatting_strikethrough, 8, false);
        g0(context, R.drawable.formatting_spoiler, 256, false);
        g0(context, R.drawable.iv_code, 4, false);
        g0(context, R.drawable.formatting_marked, 65536, true);
        g0(context, R.drawable.iv_sub, TLObject.FLAG_14, true);
        g0(context, R.drawable.iv_super, 32768, true);
        yg9 yg9Var = new yg9(R.drawable.iv_quote, getResourceProvider(), context);
        this.y0 = yg9Var;
        yg9Var.setContentDescription(md6.M0(2131745971, null));
        this.y0.setOnClickListener(new mg9(this, (byte) 12));
        LinearLayout linearLayout5 = this.m0;
        linearLayout5.addView(this.y0, f2i.t(38, 38, 16, linearLayout5.getChildCount() > 0 ? 2 : 0, 0, 0, 0));
        yg9 yg9Var2 = new yg9(R.drawable.iv_button, getResourceProvider(), context);
        this.v0 = yg9Var2;
        yg9Var2.setContentDescription(md6.M0(2131745539, null));
        this.v0.setOnClickListener(new mg9(this, b3));
        LinearLayout linearLayout6 = this.m0;
        linearLayout6.addView(this.v0, f2i.t(38, 38, 16, linearLayout6.getChildCount() > 0 ? 2 : 0, 0, 0, 0));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.r0 = linearLayout7;
        linearLayout7.setOrientation(0);
        this.r0.setPadding(pm.M(2.0f), 0, pm.M(2.0f), 0);
        this.r0.setBackground(new bh9(eve.Z(pm.M(22.0f), getThemedColor(i2))));
        this.l0.addView(this.r0, f2i.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        yg9 yg9Var3 = new yg9(R.drawable.media_link_24, getResourceProvider(), context);
        this.u0 = yg9Var3;
        yg9Var3.setContentDescription(md6.M0(2131751667, null));
        this.u0.setOnClickListener(new mg9(this, (byte) 14));
        this.r0.addView(this.u0, f2i.r(38, 38, 16));
        yg9 yg9Var4 = new yg9(R.drawable.msg_calendar2, getResourceProvider(), context);
        this.w0 = yg9Var4;
        yg9Var4.setContentDescription(md6.M0(2131754857, null));
        this.w0.setOnClickListener(new mg9(this, (byte) 15));
        this.r0.addView(this.w0, f2i.r(38, 38, 16));
        LinearLayout linearLayout8 = new LinearLayout(context);
        this.s0 = linearLayout8;
        linearLayout8.setOrientation(0);
        this.s0.setPadding(pm.M(2.0f), 0, pm.M(2.0f), 0);
        this.s0.setBackground(new bh9(eve.Z(pm.M(22.0f), getThemedColor(i2))));
        this.l0.addView(this.s0, f2i.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        yg9 yg9Var5 = new yg9(R.drawable.iv_math, getResourceProvider(), context);
        this.x0 = yg9Var5;
        yg9Var5.d();
        arrayList.add(this.x0);
        this.x0.setContentDescription(md6.M0(2131754859, null));
        this.x0.setOnClickListener(new mg9(this, b));
        this.s0.addView(this.x0, f2i.r(38, 38, 16));
        LinearLayout linearLayout9 = new LinearLayout(context);
        this.q0 = linearLayout9;
        linearLayout9.setOrientation(0);
        this.q0.setPadding(pm.M(2.0f), 0, pm.M(2.0f), 0);
        this.q0.setBackground(new bh9(eve.Z(pm.M(22.0f), getThemedColor(i2))));
        this.l0.addView(this.q0, 0, f2i.d(-2, 44.0f, 80, 0.0f, 0.0f, 8.0f, 0.0f));
        yg9 yg9Var6 = new yg9(0, getResourceProvider(), context);
        this.t0 = yg9Var6;
        yg9Var6.setImageDrawable(new sd(context));
        this.t0.setContentDescription(md6.M0(2131755003, null));
        this.t0.setOnClickListener(new mg9(this, (byte) 0));
        this.q0.addView(this.t0, f2i.r(38, 38, 16));
        si3 si3Var = new si3(this, context, this.r != null ? R.drawable.input_done : p0() ? R.drawable.input_schedule : R.drawable.send_plane_24, getResourceProvider());
        this.C0 = si3Var;
        si3Var.setBackground(new bh9(eve.Z(pm.M(22.0f), getThemedColor(eve.Je))));
        bai.a(this.C0);
        this.e0.addView(this.C0, f2i.q(44, 44, 0.0f, 5, 8, 0, 0, 0));
        this.C0.setContentDescription(md6.M0(2131745163, null));
        this.C0.setOnClickListener(new mg9(this, (byte) 1));
        this.C0.setOnLongClickListener(new lu(this, (byte) 14));
        si3 si3Var2 = this.C0;
        if (si3Var2 != null) {
            si3Var2.setLocked(r0());
        }
        this.S.setPadding(0, pm.m, 0, 0);
        k0();
        K0(0, false);
        M0();
        this.S.getViewTreeObserver().addOnGlobalFocusChangeListener(new h72(this, (byte) 2));
        N0();
        if (this.e) {
            this.T.H2();
            this.e = false;
        }
        wg9 wg9Var = this.S;
        this.fragmentView = wg9Var;
        return wg9Var;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.o5) {
            si3 si3Var = this.C0;
            if (si3Var != null) {
                si3Var.setLocked(r0());
            }
            N0();
        }
    }

    public final yg9 e0(int i, int i2, boolean z) {
        yg9 yg9Var = new yg9(i, getResourceProvider(), this.i0.getContext());
        if (z) {
            yg9Var.d();
            this.R.add(yg9Var);
        }
        yg9Var.setTag(Integer.valueOf(i2));
        yg9Var.setContentDescription(j0(i2));
        this.j0.add(yg9Var);
        LinearLayout linearLayout = this.i0;
        linearLayout.addView(yg9Var, f2i.t(38, 38, 16, linearLayout.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
        return yg9Var;
    }

    public final void g0(Context context, int i, int i2, boolean z) {
        yg9 yg9Var = new yg9(i, getResourceProvider(), context);
        if (z) {
            yg9Var.d();
            this.R.add(yg9Var);
        }
        yg9Var.setTag(Integer.valueOf(i2));
        yg9Var.setContentDescription(l0(i2));
        yg9Var.setOnClickListener(new v0(this, i2, (byte) 24));
        this.p0.add(yg9Var);
        LinearLayout linearLayout = this.m0;
        linearLayout.addView(yg9Var, f2i.t(38, 38, 16, linearLayout.getChildCount() > 0 ? 2 : 0, 0, 0, 0));
    }

    public final void h0(boolean z) {
        ValueAnimator valueAnimator = this.T0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.T0 = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.U0, z ? 1.0f : 0.0f);
        this.T0 = ofFloat;
        ofFloat.addUpdateListener(new pg9(this, (byte) 1));
        this.T0.setInterpolator(q33.h);
        this.T0.setDuration(250L);
        this.T0.start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean hideKeyboardOnShow() {
        return false;
    }

    public final void i0() {
        FrameLayout.LayoutParams layoutParams;
        d24 d24Var = this.E0;
        if (d24Var == null || (layoutParams = (FrameLayout.LayoutParams) d24Var.getLayoutParams()) == null) {
            return;
        }
        int round = Math.round((((this.S == null ? m0() : Math.max(m0(), ((r2.getMeasuredHeight() - this.S.getPaddingTop()) - pm.M(240.0f)) - this.X0)) - r1) * this.U0) + m0());
        if (layoutParams.height != round) {
            layoutParams.height = round;
            this.E0.setLayoutParams(layoutParams);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        ni9 ni9Var = this.T;
        if (ni9Var == null || !ni9Var.y3.w()) {
            return super.isSwipeBackEnabled(motionEvent);
        }
        return false;
    }

    public final void k0() {
        FrameLayout.LayoutParams layoutParams;
        d24 d24Var = this.E0;
        if (d24Var != null && (layoutParams = (FrameLayout.LayoutParams) d24Var.getLayoutParams()) != null) {
            int i = layoutParams.bottomMargin;
            int i2 = this.X0;
            if (i != i2) {
                layoutParams.bottomMargin = i2;
                this.E0.setLayoutParams(layoutParams);
            }
        }
        i0();
        int max = Math.max(Math.max(this.H0, this.X0), this.Y0);
        this.T.setPadding(0, pm.M(60.0f), 0, pm.M(110.0f) + max);
        ni9 ni9Var = this.T;
        int i3 = this.X0;
        int i4 = this.Y0;
        int i5 = this.H0;
        ni9Var.Z3 = i3;
        ni9Var.a4 = i4;
        ni9Var.b4 = i5;
        this.c0.setTranslationY(-max);
        this.V.setTranslationY(r0 + this.X0);
    }

    public final int m0() {
        Point point = pm.q;
        int i = point.x > point.y ? this.J0 : this.I0;
        return i <= 0 ? pm.M(200.0f) : i;
    }

    public final void n0(boolean z) {
        if (this.G0) {
            this.G0 = false;
            d24 d24Var = this.E0;
            if (d24Var != null) {
                d24Var.r(false);
                this.E0.y();
            }
        }
        ValueAnimator valueAnimator = this.T0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.T0 = null;
        }
        this.U0 = 0.0f;
        this.V0 = null;
        d24 d24Var2 = this.E0;
        if (d24Var2 != null) {
            d24Var2.setTranslationY(0.0f);
            this.E0.setVisibility(8);
        }
        if (this.F0 || this.H0 != 0) {
            this.F0 = false;
            this.H0 = 0;
            k0();
        }
        wy1 wy1Var = this.f0;
        if (wy1Var != null) {
            wy1Var.j(uy1.e, z);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        if (i2 == -1) {
            byte b = 1;
            if (i == 21) {
                if (intent == null || intent.getData() == null) {
                    return;
                }
                ni9 ni9Var = this.T;
                Uri data = intent.getData();
                if (data == null) {
                    ni9Var.getClass();
                    return;
                } else {
                    if (ni9Var.getContext() != null) {
                        Utilities.e.b(new hf9(ni9Var, data, b));
                        return;
                    }
                    return;
                }
            }
            if (i == 1 || i == 14) {
                if (intent == null || intent.getData() == null) {
                    return;
                }
                this.T.i2(intent.getData());
                return;
            }
        }
        super.onActivityResultFragment(i, i2, intent);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        boolean z2 = this.G0;
        if (z2) {
            if (z2) {
                this.G0 = false;
                d24 d24Var = this.E0;
                if (d24Var != null) {
                    d24Var.r(false);
                    this.E0.y();
                }
                h0(false);
                return false;
            }
        } else {
            if (this.F0) {
                n0(true);
                return false;
            }
            if (!this.T.K2()) {
                return super.onBackPressed(z);
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final AnimatorSet onCustomTransitionAnimation(boolean z, Runnable runnable) {
        if (!z && !this.Z0) {
            A0();
            this.Z0 = true;
        }
        if (pm.S1() || this.s == null || this.w == null) {
            return super.onCustomTransitionAnimation(z, runnable);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        r92 r92Var = this.s;
        this.y = r92Var.r;
        byte b = 0;
        r92Var.e = false;
        r92Var.invalidate();
        this.w.setAlpha(0.0f);
        this.w.s2.setVisibility(4);
        I0();
        float f = z ? 0.0f : 1.0f;
        this.M = f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
        this.I = true;
        this.S.invalidate();
        ofFloat.addUpdateListener(new pg9(this, b));
        ofFloat.addListener(new t38((Object) this, (Object) runnable, (byte) 12));
        FrameLayout frameLayout = this.W;
        if (z) {
            Property property = View.ALPHA;
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property, 0.0f, 1.0f);
            FrameLayout frameLayout2 = this.W;
            Property property2 = View.TRANSLATION_Y;
            animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(frameLayout2, (Property<FrameLayout, Float>) property2, -pm.M(16.0f), 0.0f), ObjectAnimator.ofFloat(this.d0, (Property<FrameLayout, Float>) property, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.d0, (Property<FrameLayout, Float>) property2, pm.M(16.0f), 0.0f), ObjectAnimator.ofFloat(this.T, (Property<ni9, Float>) property, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.U, (Property<View, Float>) property, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.V, (Property<View, Float>) property, 0.0f, 1.0f));
        } else {
            Property property3 = View.ALPHA;
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property3, 0.0f);
            FrameLayout frameLayout3 = this.W;
            Property property4 = View.TRANSLATION_Y;
            animatorSet.playTogether(ofFloat, ofFloat3, ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property4, -pm.M(16.0f)), ObjectAnimator.ofFloat(this.d0, (Property<FrameLayout, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.d0, (Property<FrameLayout, Float>) property4, pm.M(16.0f), 0.0f), ObjectAnimator.ofFloat(this.T, (Property<ni9, Float>) property3, 1.0f, 0.0f), ObjectAnimator.ofFloat(this.U, (Property<View, Float>) property3, 1.0f, 0.0f), ObjectAnimator.ofFloat(this.V, (Property<View, Float>) property3, 1.0f, 0.0f));
        }
        animatorSet.setDuration(420L);
        animatorSet.setInterpolator(q33.h);
        this.S.post(new mu(animatorSet, (byte) 1));
        return animatorSet;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        jq7.f(this.currentAccount).b(this, jq7.o5);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        rg9 rg9Var;
        jq7.f(this.currentAccount).n(this, jq7.o5);
        if (!this.Z0) {
            A0();
            this.Z0 = true;
        }
        sg9 sg9Var = this.R0;
        if (sg9Var != null) {
            this.R0 = null;
            pm.h3(sg9Var);
        }
        h77 h77Var = this.S0;
        if (h77Var != null) {
            h77Var.g();
            this.S0 = null;
        }
        ni9 ni9Var = this.T;
        if (ni9Var != null) {
            ni9Var.L2();
        }
        s4f s4fVar = this.D0;
        if (s4fVar != null) {
            s4fVar.b();
        }
        super.onFragmentDestroy();
        d24 d24Var = this.E0;
        if (d24Var != null) {
            d24Var.z();
        }
        wg9 wg9Var = this.S;
        if (wg9Var == null || (rg9Var = this.L0) == null) {
            return;
        }
        wg9Var.r.remove(rg9Var);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.X0 = i4;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.V.getLayoutParams();
        layoutParams.height = pm.M(68.0f) + this.X0;
        this.V.setLayoutParams(layoutParams);
        k0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final mbg onInsetsInternal(View view, mbg mbgVar) {
        uv5 uv5Var;
        wr5 f = mbgVar.a.f(3);
        int i = mbgVar.a.f(8).d;
        this.Y0 = i;
        int i2 = i - f.d;
        boolean z = this.K0;
        boolean z2 = i2 > pm.M(20.0f);
        this.K0 = z2;
        if (z2 && i2 > pm.M(50.0f) && !pm.E && !pm.S1()) {
            Point point = pm.q;
            if (point.x > point.y) {
                this.J0 = i2;
                rd7.f1().edit().putInt("kbd_height_land3", this.J0).commit();
            } else {
                this.I0 = i2;
                rd7.f1().edit().putInt("kbd_height", this.I0).commit();
            }
        }
        if (this.K0 && !z && this.F0 && !this.G0) {
            n0(false);
        }
        if (!this.K0 && z && (uv5Var = this.B0) != null) {
            uv5Var.v();
            this.B0 = null;
        }
        onInsets(f.a, f.b, f.c, f.d);
        return mbg.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            int i = eve.X5;
            int themedColor = getThemedColor(i);
            int i2 = eve.c6;
            int themedColor2 = getThemedColor(i2);
            int i3 = eve.Je;
            int themedColor3 = getThemedColor(i3);
            if (this.d1 && themedColor == this.a1 && themedColor2 == this.b1 && themedColor3 == this.c1) {
                return;
            }
            this.d1 = true;
            this.a1 = themedColor;
            this.b1 = themedColor2;
            this.c1 = themedColor3;
            View view = this.U;
            if (view != null) {
                view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{getThemedColor(i), eve.q1(0.0f, getThemedColor(i))}));
            }
            View view2 = this.V;
            if (view2 != null) {
                view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{eve.q1(0.0f, getThemedColor(i)), getThemedColor(i)}));
            }
            ImageView imageView = this.X;
            if (imageView != null) {
                imageView.setBackground(new bh9(eve.X(getThemedColor(i), eve.s(getThemedColor(i), getThemedColor(i2)), pm.M(22.0f), pm.M(22.0f))));
            }
            LinearLayout linearLayout = this.Y;
            if (linearLayout != null) {
                linearLayout.setBackground(new bh9(eve.Z(pm.M(22.0f), getThemedColor(i))));
            }
            ImageView imageView2 = this.g0;
            if (imageView2 != null) {
                imageView2.setBackground(new bh9(eve.X(getThemedColor(i), eve.s(getThemedColor(i), getThemedColor(i2)), pm.M(22.0f), pm.M(22.0f))));
            }
            p39 p39Var = this.A0;
            if (p39Var != null) {
                p39Var.setBackground(new bh9(eve.Z(pm.M(22.0f), getThemedColor(i))));
            }
            LinearLayout linearLayout2 = this.r0;
            if (linearLayout2 != null) {
                linearLayout2.setBackground(new bh9(eve.Z(pm.M(22.0f), getThemedColor(i))));
            }
            LinearLayout linearLayout3 = this.s0;
            if (linearLayout3 != null) {
                linearLayout3.setBackground(new bh9(eve.Z(pm.M(22.0f), getThemedColor(i))));
            }
            LinearLayout linearLayout4 = this.q0;
            if (linearLayout4 != null) {
                linearLayout4.setBackground(new bh9(eve.Z(pm.M(22.0f), getThemedColor(i))));
            }
            si3 si3Var = this.C0;
            if (si3Var != null) {
                si3Var.setBackground(new bh9(eve.Z(pm.M(22.0f), getThemedColor(i3))));
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        ni9 ni9Var;
        int i;
        ni9 ni9Var2;
        super.onTransitionAnimationStart(z, z2);
        if (z && !z2 && (i = this.c) >= 0 && (ni9Var2 = this.T) != null) {
            int i2 = this.d;
            this.d = -1;
            this.c = -1;
            if (ni9Var2.d2(i, i2)) {
                return;
            }
            ni9Var2.post(new ph9(ni9Var2, i, i2, (byte) 0));
            return;
        }
        if (!z || z2) {
            return;
        }
        if ((this.b == null && this.f == null) || (ni9Var = this.T) == null || ni9Var.f3()) {
            return;
        }
        ni9Var.post(new f72(ni9Var, (byte) 5));
    }

    public final boolean p0() {
        ku1 ku1Var;
        return this.r == null && (ku1Var = this.N) != null && ku1Var.f8();
    }

    public final boolean r0() {
        if (rd7.w1(this.currentAccount).I4() || yhf.h(this.currentAccount).p()) {
            return false;
        }
        ni9 ni9Var = this.T;
        return n8i.d(ni9Var.w3, ni9Var.x3);
    }

    public final void s0(Context context, View view) {
        uv5 uv5Var = this.B0;
        if (uv5Var != null) {
            uv5Var.v();
            this.B0 = null;
        }
        final byte b = 0;
        final byte b2 = 1;
        boolean z = (rd7.w1(this.currentAccount).I4() || yhf.h(this.currentAccount).p()) ? false : true;
        final em0 V2 = this.T.V2();
        final uv5 L = uv5.L(this, view);
        L.h0 = true;
        uv5 M = L.M();
        M.b(R.drawable.ic_ab_back, md6.M0(2131753710, null), new io1(L, (byte) 7), false);
        M.k();
        M.i(V2 != null && (V2.b instanceof ojc), R.drawable.iv_h1, null, md6.M0(2131753983, null), new Runnable(this) { // from class: qg9
            public final /* synthetic */ ch9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                uv5 uv5Var2 = L;
                em0 em0Var = V2;
                ch9 ch9Var = this.b;
                switch (b3) {
                    case 0:
                        ch9Var.T.h5(em0Var, new ojc());
                        uv5Var2.v();
                        break;
                    case 1:
                        ch9Var.T.h5(em0Var, new pjc());
                        uv5Var2.v();
                        break;
                    case 2:
                        ch9Var.T.h5(em0Var, new qjc());
                        uv5Var2.v();
                        break;
                    case 3:
                        ch9Var.T.h5(em0Var, new rjc());
                        uv5Var2.v();
                        break;
                    case 4:
                        ch9Var.T.h5(em0Var, new sjc());
                        uv5Var2.v();
                        break;
                    default:
                        ch9Var.T.h5(em0Var, new tjc());
                        uv5Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(pm.r1("fonts/mw_bold.ttf"));
        final byte b3 = 2;
        M.B().a.setTextSize(1, yda.S0 + 2);
        M.i(V2 != null && (V2.b instanceof pjc), R.drawable.iv_h2, null, md6.M0(2131753982, null), new Runnable(this) { // from class: qg9
            public final /* synthetic */ ch9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b2;
                uv5 uv5Var2 = L;
                em0 em0Var = V2;
                ch9 ch9Var = this.b;
                switch (b32) {
                    case 0:
                        ch9Var.T.h5(em0Var, new ojc());
                        uv5Var2.v();
                        break;
                    case 1:
                        ch9Var.T.h5(em0Var, new pjc());
                        uv5Var2.v();
                        break;
                    case 2:
                        ch9Var.T.h5(em0Var, new qjc());
                        uv5Var2.v();
                        break;
                    case 3:
                        ch9Var.T.h5(em0Var, new rjc());
                        uv5Var2.v();
                        break;
                    case 4:
                        ch9Var.T.h5(em0Var, new sjc());
                        uv5Var2.v();
                        break;
                    default:
                        ch9Var.T.h5(em0Var, new tjc());
                        uv5Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(pm.r1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, yda.S0 + 1);
        M.i(V2 != null && (V2.b instanceof qjc), R.drawable.iv_h3, null, md6.M0(2131753981, null), new Runnable(this) { // from class: qg9
            public final /* synthetic */ ch9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b3;
                uv5 uv5Var2 = L;
                em0 em0Var = V2;
                ch9 ch9Var = this.b;
                switch (b32) {
                    case 0:
                        ch9Var.T.h5(em0Var, new ojc());
                        uv5Var2.v();
                        break;
                    case 1:
                        ch9Var.T.h5(em0Var, new pjc());
                        uv5Var2.v();
                        break;
                    case 2:
                        ch9Var.T.h5(em0Var, new qjc());
                        uv5Var2.v();
                        break;
                    case 3:
                        ch9Var.T.h5(em0Var, new rjc());
                        uv5Var2.v();
                        break;
                    case 4:
                        ch9Var.T.h5(em0Var, new sjc());
                        uv5Var2.v();
                        break;
                    default:
                        ch9Var.T.h5(em0Var, new tjc());
                        uv5Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(pm.r1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, yda.S0);
        final byte b4 = 3;
        M.i(V2 != null && (V2.b instanceof rjc), R.drawable.iv_h4, null, md6.M0(2131753980, null), new Runnable(this) { // from class: qg9
            public final /* synthetic */ ch9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b4;
                uv5 uv5Var2 = L;
                em0 em0Var = V2;
                ch9 ch9Var = this.b;
                switch (b32) {
                    case 0:
                        ch9Var.T.h5(em0Var, new ojc());
                        uv5Var2.v();
                        break;
                    case 1:
                        ch9Var.T.h5(em0Var, new pjc());
                        uv5Var2.v();
                        break;
                    case 2:
                        ch9Var.T.h5(em0Var, new qjc());
                        uv5Var2.v();
                        break;
                    case 3:
                        ch9Var.T.h5(em0Var, new rjc());
                        uv5Var2.v();
                        break;
                    case 4:
                        ch9Var.T.h5(em0Var, new sjc());
                        uv5Var2.v();
                        break;
                    default:
                        ch9Var.T.h5(em0Var, new tjc());
                        uv5Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(pm.r1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, yda.S0 - 1);
        final byte b5 = 4;
        M.i(V2 != null && (V2.b instanceof sjc), R.drawable.iv_h5, null, md6.M0(2131753979, null), new Runnable(this) { // from class: qg9
            public final /* synthetic */ ch9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b5;
                uv5 uv5Var2 = L;
                em0 em0Var = V2;
                ch9 ch9Var = this.b;
                switch (b32) {
                    case 0:
                        ch9Var.T.h5(em0Var, new ojc());
                        uv5Var2.v();
                        break;
                    case 1:
                        ch9Var.T.h5(em0Var, new pjc());
                        uv5Var2.v();
                        break;
                    case 2:
                        ch9Var.T.h5(em0Var, new qjc());
                        uv5Var2.v();
                        break;
                    case 3:
                        ch9Var.T.h5(em0Var, new rjc());
                        uv5Var2.v();
                        break;
                    case 4:
                        ch9Var.T.h5(em0Var, new sjc());
                        uv5Var2.v();
                        break;
                    default:
                        ch9Var.T.h5(em0Var, new tjc());
                        uv5Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(pm.r1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, yda.S0 - 2);
        final byte b6 = 5;
        M.i(V2 != null && (V2.b instanceof tjc), R.drawable.iv_h6, null, md6.M0(2131753978, null), new Runnable(this) { // from class: qg9
            public final /* synthetic */ ch9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b6;
                uv5 uv5Var2 = L;
                em0 em0Var = V2;
                ch9 ch9Var = this.b;
                switch (b32) {
                    case 0:
                        ch9Var.T.h5(em0Var, new ojc());
                        uv5Var2.v();
                        break;
                    case 1:
                        ch9Var.T.h5(em0Var, new pjc());
                        uv5Var2.v();
                        break;
                    case 2:
                        ch9Var.T.h5(em0Var, new qjc());
                        uv5Var2.v();
                        break;
                    case 3:
                        ch9Var.T.h5(em0Var, new rjc());
                        uv5Var2.v();
                        break;
                    case 4:
                        ch9Var.T.h5(em0Var, new sjc());
                        uv5Var2.v();
                        break;
                    default:
                        ch9Var.T.h5(em0Var, new tjc());
                        uv5Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(pm.r1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, yda.S0 - 3);
        boolean z2 = V2 != null && ni9.H3(V2.b);
        ah9 ah9Var = new ah9(context, R.drawable.iv_h);
        ah9Var.a(z);
        int i = eve.A8;
        ah9Var.d = i;
        L.i(z2, 0, ah9Var, md6.M0(2131753984, null), new x20(L, M, (byte) 10));
        L.B().a.setTypeface(pm.o());
        L.B().setPadding(pm.M(md6.a0 ? 18.0f : 9.0f), 0, pm.M(md6.a0 ? 9.0f : 18.0f), 0);
        L.i(V2 != null && (V2.b instanceof akc), R.drawable.iv_text2, null, md6.M0(2131753941, null), new lg9(this, V2, b5));
        L.i(V2 != null && (V2.b instanceof vic), R.drawable.iv_quote, null, md6.M0(2131753949, null), new lg9(this, V2, (byte) 5));
        boolean z3 = V2 != null && (V2.b instanceof ekc);
        ah9 ah9Var2 = new ah9(context, R.drawable.iv_pullquote);
        ah9Var2.a(z);
        ah9Var2.d = i;
        L.i(z3, 0, ah9Var2, md6.M0(2131753950, null), new lg9(this, V2, b2));
        L.B().setPadding(pm.M(md6.a0 ? 18.0f : 9.0f), 0, pm.M(md6.a0 ? 9.0f : 18.0f), 0);
        L.i(V2 != null && (V2.b instanceof dkc), R.drawable.iv_code, null, md6.M0(2131754008, null), new lg9(this, V2, b3));
        boolean z4 = V2 != null && (V2.b instanceof ljc);
        ah9 ah9Var3 = new ah9(context, R.drawable.iv_footer);
        ah9Var3.a(z);
        ah9Var3.d = i;
        L.i(z4, 0, ah9Var3, md6.M0(2131753985, null), new lg9(this, V2, b4));
        L.B().setPadding(pm.M(md6.a0 ? 18.0f : 9.0f), 0, pm.M(md6.a0 ? 9.0f : 18.0f), 0);
        L.c0();
        this.B0 = L;
    }

    public final void t0() {
        di9 di9Var = this.T.y3;
        if (di9Var != null && di9Var.w()) {
            w0();
        } else {
            new if9(this.currentAccount, getResourceProvider(), new tg9(this, (byte) 0), getParentActivity()).show();
        }
    }

    public final void u0(n57 n57Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, long j, n57 n57Var2, n57 n57Var3, bu1 bu1Var, boolean z, int i, int i2, j4a j4aVar, long j2) {
        int i3 = this.currentAccount;
        if (n57Var == null) {
            u6a.Q(l5.a(i3), arrayList, arrayList2, arrayList3, arrayList4, j, n57Var2, n57Var3, bu1Var, z, i, i2, j4aVar, 0L, j2, 0L);
            return;
        }
        l5 a = l5.a(i3);
        ku1 ku1Var = this.N;
        kp3 kp3Var = u6a.M;
        if (arrayList.isEmpty()) {
            return;
        }
        prc prcVar = new prc();
        int i4 = 0;
        prcVar.rtl = false;
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList.get(i5);
            i5++;
            oic oicVar = (oic) obj;
            if (oicVar != null) {
                prcVar.blocks.add(oicVar);
            }
        }
        if (prcVar.blocks.isEmpty()) {
            return;
        }
        if (!arrayList2.isEmpty()) {
            prcVar.photos.addAll(arrayList2);
        }
        if (!arrayList3.isEmpty()) {
            prcVar.documents.addAll(arrayList3);
        }
        IdentityHashMap identityHashMap = new IdentityHashMap();
        ArrayList<oic> arrayList5 = prcVar.blocks;
        int size2 = arrayList5.size();
        while (i4 < size2) {
            oic oicVar2 = arrayList5.get(i4);
            i4++;
            u6a.j(oicVar2, identityHashMap);
        }
        u6a.B(a.a).u(n57Var, prcVar, arrayList4, ku1Var, false);
    }

    public final /* synthetic */ void v0() {
        if (yhf.h(this.currentAccount).p()) {
            return;
        }
        showDialog(new gn8((e) this, 43, true));
    }

    public final void w0() {
        gi9 l2 = this.T.l2();
        if (l2 != null) {
            prc a = l2.a();
            if (a.blocks.isEmpty()) {
                return;
            }
            a1 a1Var = new a1(getParentActivity(), getResourceProvider());
            a1Var.k1(a);
            a1Var.e2 = new fe2(l2, (byte) 20);
            a1Var.show();
        }
    }

    public final boolean x0(View view) {
        ku1 ku1Var = this.N;
        if (ku1Var != null && this.r == null && !ku1Var.f8() && this.T.p3() && !this.T.r3()) {
            if (!this.T.R3()) {
                O0();
                return false;
            }
            ArrayList<oic> e3 = this.T.e3();
            if (!e3.isEmpty()) {
                h77 h77Var = this.S0;
                if (h77Var != null) {
                    h77Var.f(false);
                    this.S0 = null;
                }
                h77 h77Var2 = new h77(getParentActivity(), getResourceProvider());
                this.S0 = h77Var2;
                byte b = 5;
                h77Var2.setOnDismissListener(new vc8(this, b));
                long a = this.N.a();
                n57 n57Var = this.N.K5;
                lgc lgcVar = new lgc();
                lgcVar.id = 0;
                lgcVar.out = true;
                lgcVar.peer_id = rd7.w1(this.currentAccount).C1(a);
                lgcVar.from_id = rd7.w1(this.currentAccount).C1(yhf.h(this.currentAccount).e());
                lgcVar.flags2 |= TLObject.FLAG_13;
                prc prcVar = new prc();
                lgcVar.rich_message = prcVar;
                prcVar.blocks = e3;
                prcVar.photos = this.T.G2();
                lgcVar.rich_message.documents = this.T.D2();
                if (n57Var != null && !n57Var.p) {
                    bgc bgcVar = new bgc();
                    bgcVar.flags |= 16;
                    bgcVar.reply_to_msg_id = n57Var.j1();
                    lgcVar.reply_to = bgcVar;
                }
                n57 n57Var2 = new n57(this.currentAccount, lgcVar, false, false);
                if (n57Var != null && !n57Var.p) {
                    n57Var2.C = n57Var;
                }
                n57Var2.B0 = true;
                n57Var2.d3 = Boolean.TRUE;
                n57Var2.o0(null);
                n57Var2.w1 = true;
                this.S0.r(tm6.u(n57Var2));
                this.C0.setScaleX(1.0f);
                this.C0.setScaleY(1.0f);
                oy1 s = this.S0.s(this.C0, true, new mg9(this, (byte) 10));
                if (s != null) {
                    s.setBackground(new bh9(eve.Z(pm.M(22.0f), getThemedColor(eve.xi))));
                    h77 h77Var3 = this.S0;
                    int M = pm.M(44.0f);
                    h77Var3.s0 = true;
                    h77Var3.b0 = M;
                }
                uv5 K = uv5.K(this, this.C0);
                boolean D = hif.D(this.N.l());
                if (this.N.T4()) {
                    K.b(R.drawable.msg_calendar2, md6.M0(D ? 2131745037 : 2131745388, null), new uu((Object) this, a, (byte) 29), false);
                    if (!D && a > 0) {
                        K.b(R.drawable.msg_online, md6.M0(2131745109, null), new ng9(this, b), false);
                    }
                }
                if (!D) {
                    K.b(R.drawable.input_notify_off, md6.M0(2131745106, null), new ng9(this, (byte) 6), false);
                }
                K.b0();
                this.S0.q(K);
                this.S0.show();
                try {
                    view.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                return true;
            }
        }
        return false;
    }

    public final void y0(int i, int i2) {
        ni9 ni9Var = this.T;
        ni9Var.n4 = ni9Var.V2();
        f12 f12Var = new f12(getParentActivity(), this, false, false, true, getResourceProvider());
        f12Var.g3 = new u38(this, f12Var, (byte) 12);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = f12Var.s1;
        chatAttachAlertPhotoLayout.setIncludeVideosInGallery(true);
        chatAttachAlertPhotoLayout.getClass();
        ChatAttachAlertPhotoLayout.D0();
        f12Var.X0(1, true);
        f12Var.Z(i);
        f12Var.y4 = new vg9(this, f12Var);
        f12Var.c1 = new vg9(this, f12Var);
        f12Var.b1 = new j72(this, f12Var, (byte) 1);
        f12Var.v0();
        if (i2 != 0) {
            f12Var.I0(i2);
        }
        f12Var.u(true, false);
        f12Var.show();
    }

    public ch9(Editable editable) {
        super(null);
        this.c = -1;
        this.d = -1;
        this.x = new Rect();
        this.J = new int[2];
        this.M = 1.0f;
        this.R = new ArrayList();
        this.j0 = new ArrayList();
        this.o0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.p0 = new ArrayList();
        this.M0 = 0;
        this.O0 = -1;
        this.Q0 = new ng9(this, (byte) 0);
        this.a = editable;
    }

    public ch9(String str) {
        super(null);
        this.c = -1;
        this.d = -1;
        this.x = new Rect();
        this.J = new int[2];
        this.M = 1.0f;
        this.R = new ArrayList();
        this.j0 = new ArrayList();
        this.o0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.p0 = new ArrayList();
        this.M0 = 0;
        this.O0 = -1;
        this.Q0 = new ng9(this, (byte) 0);
        this.f = str;
    }
}

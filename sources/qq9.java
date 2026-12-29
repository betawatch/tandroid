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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class qq9 extends e implements ax7 {
    public lc9 A0;
    public h16 B0;
    public ml3 C0;
    public sve D0;
    public u54 E0;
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
    public dq9 L0;
    public float M;
    public int M0;
    public yv1 N;
    public boolean N0;
    public Runnable O;
    public int O0;
    public Runnable P;
    public boolean P0;
    public boolean Q;
    public final Runnable Q0;
    public final ArrayList R;
    public eq9 R0;
    public kq9 S;
    public be7 S0;
    public fs9 T;
    public ValueAnimator T0;
    public View U;
    public float U0;
    public View V;
    public wp9 V0;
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
    public final qoc b;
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
    public n02 f0;
    public ImageView g0;
    public CharSequence h;
    public pd4 h0;
    public LinearLayout i0;
    public final ArrayList j0;
    public ImageView k0;
    public mme l0;
    public LinearLayout m0;
    public CharSequence n;
    public lq9 n0;
    public int o0;
    public final ArrayList p0;
    public LinearLayout q0;
    public dc7 r;
    public LinearLayout r0;
    public ub2 s;
    public LinearLayout s0;
    public mq9 t0;
    public mq9 u0;
    public mq9 v0;
    public ts1 w;
    public mq9 w0;
    public final Rect x;
    public mq9 x0;
    public in0 y;
    public mq9 y0;
    public FrameLayout z0;

    public qq9(qoc qocVar) {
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
        this.Q0 = new zp9(this, (byte) 0);
        this.b = qocVar;
    }

    public static String l0(int i) {
        if (i == 1) {
            return fj6.M0(2131754849, null);
        }
        if (i == 2) {
            return fj6.M0(2131754855, null);
        }
        if (i == 4) {
            return fj6.M0(2131754850, null);
        }
        if (i == 7) {
            return fj6.M0(2131754859, null);
        }
        if (i != 9) {
            return null;
        }
        return fj6.M0(2131754864, null);
    }

    public static String n0(int i) {
        if (i == 1) {
            return fj6.M0(2131753626, null);
        }
        if (i == 2) {
            return fj6.M0(2131748729, null);
        }
        if (i == 16) {
            return fj6.M0(2131743304, null);
        }
        if (i == 8) {
            return fj6.M0(2131743852, null);
        }
        if (i == 256) {
            return fj6.M0(2131744682, null);
        }
        if (i == 4) {
            return fj6.M0(2131747951, null);
        }
        if (i == 65536) {
            return fj6.M0(2131748945, null);
        }
        if (i == 16384) {
            return fj6.M0(2131743840, null);
        }
        if (i == 32768) {
            return fj6.M0(2131743742, null);
        }
        return null;
    }

    public static void z0(ule uleVar, Context context, Runnable runnable, Runnable runnable2) {
        dz0 h = y69.h(1, uleVar, context, false);
        LinearLayout j = y69.j(context, 1);
        h.Q = j;
        ImageView l = sh4.l(context, R.drawable.large_article);
        l.setScaleType(ImageView.ScaleType.CENTER);
        int M = nm.M(80.0f);
        int i = yle.xi;
        ShapeDrawable I = yle.I(M, yle.u0(i, uleVar));
        wme M2 = ane.M(i);
        l.setBackground(I);
        ane.j(l, I, M2, null, uleVar);
        j.addView(l, euh.t(80, 80, 1, 0, 18, 0, 0));
        TextView textView = new TextView(context);
        textView.setText(fj6.M0(2131753994, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(nm.o());
        textView.setGravity(17);
        int i2 = yle.A6;
        ane.X(textView, i2, uleVar);
        TextView l2 = y69.l(j, textView, euh.t(-1, -2, 49, 25, 16, 25, 0), context);
        l2.setText(nm.X2(fj6.M0(2131753995, null)));
        l2.setTextSize(1, 14.0f);
        l2.setGravity(17);
        ane.X(l2, i2, uleVar);
        j.addView(l2, euh.t(-1, -2, 49, 25, 11, 25, 0));
        w61 h2 = mob.h(24, uleVar, context, true);
        h2.setText(fj6.M0(2131753996, null));
        j.addView(h2, euh.t(-1, 48, 49, 14, 31, 14, 0));
        w61 h3 = mob.h(24, uleVar, context, false);
        h3.setText(fj6.M0(2131753997, null));
        j.addView(h3, euh.t(-1, 48, 49, 14, 2, 14, 6));
        h.show();
        h2.setOnClickListener(new aq9(h, runnable2, (byte) 0));
        h3.setOnClickListener(new aq9(h, runnable, (byte) 1));
    }

    public final boolean A0() {
        Runnable runnable;
        if (this.N == null || this.r != null || !this.T.v2()) {
            return false;
        }
        qoc n2 = this.Q ? null : this.T.n2();
        if (n2 == null && (runnable = this.P) != null) {
            runnable.run();
        }
        ts1 ts1Var = this.N.e0;
        if (n2 != null && !this.Q) {
            fs9 fs9Var = this.T;
            if (fs9Var.p3() && !kt9.d(fs9Var.w3, fs9Var.x3) && ts1Var != null) {
                SpannableStringBuilder g = kt9.g(this.T.w3);
                yv1 yv1Var = ts1Var.H3;
                if (ts1Var.I0 == null) {
                    return true;
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(g);
                oz3.m(spannableStringBuilder, ts1Var.I0.getPaint().getFontMetricsInt(), false, null, 0);
                nn[] nnVarArr = (nn[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), nn.class);
                if (nnVarArr != null) {
                    for (nn nnVar : nnVarArr) {
                        nnVar.applyFontMetrics(ts1Var.I0.getPaint().getFontMetricsInt(), cn.f());
                    }
                }
                yb9.c(spannableStringBuilder);
                if (yv1Var != null) {
                    CharSequence[] charSequenceArr = {new SpannableStringBuilder(spannableStringBuilder)};
                    zz6.e0(ts1Var.U).W1(yv1Var.a(), yv1Var.U5(yv1Var.K5), charSequenceArr[0], zz6.e0(ts1Var.U).Z(charSequenceArr, true, false), null, null, null, 0L, false, false, null);
                }
                ts1Var.setRichDraftPreview(null);
                if (ts1Var.I0.getText() != null) {
                    ts1Var.I0.getText().clear();
                }
                ts1Var.setFieldText(spannableStringBuilder);
                return true;
            }
        }
        zz6 mediaDataController = getMediaDataController();
        long a = this.N.a();
        yv1 yv1Var2 = this.N;
        mediaDataController.W1(a, yv1Var2.U5(yv1Var2.K5), "", null, null, null, null, 0L, false, false, n2);
        qoc qocVar = n2;
        if (ts1Var == null) {
            return true;
        }
        ts1Var.setRichDraftPreview(qocVar);
        return true;
    }

    public final wp9 B0() {
        wp9 focusedEditTextOrNull = this.T.getFocusedEditTextOrNull();
        if (focusedEditTextOrNull == null) {
            wp9 wp9Var = this.V0;
            return wp9Var != null ? wp9Var : this.T.U2();
        }
        this.V0 = focusedEditTextOrNull;
        this.W0 = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
        return focusedEditTextOrNull;
    }

    public final int C0(wp9 wp9Var) {
        return (wp9Var != this.V0 || this.T.getFocusedEditTextOrNull() == wp9Var) ? Math.max(0, wp9Var.getSelectionEnd()) : Math.min(this.W0, wp9Var.length());
    }

    public final void D0() {
        byte b = 0;
        if (!r0()) {
            if (q0()) {
                qk.I(getParentActivity(), this.N.a(), new v87((Object) this, (byte) 18), getResourceProvider());
                return;
            } else {
                E0(0, 0, true);
                return;
            }
        }
        Activity parentActivity = getParentActivity();
        fs9 fs9Var = this.T;
        Objects.requireNonNull(fs9Var);
        z0(getResourceProvider(), parentActivity, new c92(fs9Var, b), new zp9(this, (byte) 4));
    }

    /* JADX WARN: Type inference failed for: r0v19, types: [eq9] */
    public final void E0(final int i, final int i2, final boolean z) {
        ts1 ts1Var;
        zz1 zz1Var;
        if (r0()) {
            Activity parentActivity = getParentActivity();
            fs9 fs9Var = this.T;
            Objects.requireNonNull(fs9Var);
            z0(getResourceProvider(), parentActivity, new c92(fs9Var, (byte) 0), new zp9(this, (byte) 4));
            return;
        }
        if (this.N == null || !this.T.p3() || this.T.r3()) {
            return;
        }
        if (!this.T.R3()) {
            O0();
            return;
        }
        if (!mk7.w1(this.currentAccount).I4()) {
            ts1 ts1Var2 = this.N.e0;
            if (ts1Var2 != null) {
                this.Q = true;
                Runnable runnable = this.O;
                if (runnable != null) {
                    runnable.run();
                }
                ts1Var2.J1(kt9.g(this.T.w3), z, i, i2);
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
        final ArrayList a = jt9.a(this.currentAccount, e3);
        final long a2 = this.N.a();
        yv1 yv1Var = this.N;
        final dc7 dc7Var = yv1Var.K5;
        final dc7 dc7Var2 = yv1Var.q4;
        final pv1 pv1Var = yv1Var.I5;
        final long t7 = yv1Var.t7();
        final zea h7 = this.N.h7();
        final dc7 dc7Var3 = this.r;
        ?? r0 = new Runnable() { // from class: eq9
            @Override // java.lang.Runnable
            public final void run() {
                qq9.this.u0(dc7Var3, e3, G2, D2, a, a2, dc7Var, dc7Var2, pv1Var, z, i, i2, h7, t7);
            }
        };
        Runnable runnable2 = this.O;
        if (runnable2 != null) {
            runnable2.run();
        }
        if (dc7Var3 == null && (ts1Var = this.N.e0) != null && (zz1Var = ts1Var.R3) != null) {
            zz1Var.o(null, z, i, i2, 0L);
        }
        if (i == 0 || dc7Var3 != null) {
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
            mq9 mq9Var = (mq9) obj;
            if (((Integer) mq9Var.getTag()).intValue() == 1) {
                mq9Var.setEnabled(z);
            }
        }
    }

    public final void G0(boolean z, boolean z2) {
        mq9 mq9Var = this.u0;
        if (mq9Var != null) {
            mq9Var.setEnabled(z);
        }
        mq9 mq9Var2 = this.v0;
        if (mq9Var2 != null) {
            mq9Var2.setEnabled(z2);
        }
        mq9 mq9Var3 = this.w0;
        if (mq9Var3 != null) {
            mq9Var3.setEnabled(z);
        }
        mq9 mq9Var4 = this.x0;
        if (mq9Var4 != null) {
            mq9Var4.setEnabled(z);
        }
    }

    public final void H0(boolean z, boolean z2) {
        if (this.N0 == z && z2) {
            return;
        }
        this.N0 = z;
        float f = z ? 1.15f : 1.0f;
        lc9 lc9Var = this.A0;
        if (z2) {
            lc9Var.animate().scaleX(f).scaleY(f).setDuration(180L).setInterpolator(i63.h).start();
        } else {
            lc9Var.animate().cancel();
            this.A0.setScaleX(f);
            this.A0.setScaleY(f);
        }
        ane.s(this.A0, z ? yle.k7 : yle.A6, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        ic9 animatedDrawable = this.A0.getAnimatedDrawable();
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
        this.L[0] = (int) (r0[0] - (this.w.I0.getX() - nm.M(16.0f)));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void J0() {
        nm0 V2;
        int i;
        int size;
        int i2;
        yje textSelectionHelper = this.T.getTextSelectionHelper();
        if (textSelectionHelper == null || !textSelectionHelper.w()) {
            V2 = this.T.V2();
        } else {
            int i3 = textSelectionHelper.p0;
            V2 = i3 == textSelectionHelper.s0 ? this.T.J4(i3) : null;
        }
        if (this.T.W2() == null) {
            if (V2 != null) {
                if (!V2.a() && !V2.b() && !V2.c()) {
                    TL_iv.PageBlock pageBlock = V2.b;
                    if (!(pageBlock instanceof TL_iv.pageBlockDetails)) {
                        if (!(pageBlock instanceof TL_iv.pageBlockTable)) {
                            if (pageBlock instanceof TL_iv.pageBlockDivider) {
                                i = 8;
                            } else if ((pageBlock instanceof TL_iv.pageBlockHeading1) || (pageBlock instanceof TL_iv.pageBlockHeading2) || (pageBlock instanceof TL_iv.pageBlockHeading3) || (pageBlock instanceof TL_iv.pageBlockHeading4) || (pageBlock instanceof TL_iv.pageBlockHeading5) || (pageBlock instanceof TL_iv.pageBlockHeading6) || (pageBlock instanceof TL_iv.pageBlockParagraph) || (pageBlock instanceof TL_iv.pageBlockPreformatted) || (pageBlock instanceof TL_iv.pageBlockBlockquote) || (pageBlock instanceof TL_iv.pageBlockPullquote) || (pageBlock instanceof TL_iv.pageBlockFooter)) {
                                i = 1;
                            } else if ((pageBlock instanceof TL_iv.pageBlockPhoto) || (pageBlock instanceof TL_iv.pageBlockVideo) || (pageBlock instanceof TL_iv.pageBlockCollage) || (pageBlock instanceof TL_iv.pageBlockSlideshow)) {
                                i = 3;
                            } else if ((pageBlock instanceof TL_iv.pageBlockAudio) || (pageBlock instanceof TL_iv.pageBlockDocument)) {
                                i = 5;
                            } else if (pageBlock instanceof TL_iv.pageBlockMap) {
                                i = 6;
                            } else if (pageBlock instanceof TL_iv.pageBlockMath) {
                                i = 7;
                            }
                            ArrayList arrayList = this.j0;
                            size = arrayList.size();
                            i2 = 0;
                            while (i2 < size) {
                                Object obj = arrayList.get(i2);
                                i2++;
                                mq9 mq9Var = (mq9) obj;
                                int intValue = ((Integer) mq9Var.getTag()).intValue();
                                mq9Var.setSelected(i == intValue);
                                if (i == intValue) {
                                    mq9Var.setEnabled(true);
                                    if (V2 == null) {
                                        mq9Var.a();
                                    } else if (i == 1) {
                                        TL_iv.PageBlock pageBlock2 = V2.b;
                                        if (pageBlock2 instanceof TL_iv.pageBlockHeading1) {
                                            mq9Var.e(R.drawable.iv_h1);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockHeading2) {
                                            mq9Var.e(R.drawable.iv_h2);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockHeading3) {
                                            mq9Var.e(R.drawable.iv_h3);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockHeading4) {
                                            mq9Var.e(R.drawable.iv_h4);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockHeading5) {
                                            mq9Var.e(R.drawable.iv_h5);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockHeading6) {
                                            mq9Var.e(R.drawable.iv_h6);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockPreformatted) {
                                            mq9Var.e(R.drawable.iv_code);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockBlockquote) {
                                            mq9Var.e(R.drawable.iv_quote);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockPullquote) {
                                            mq9Var.e(R.drawable.iv_pullquote);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockFooter) {
                                            mq9Var.e(R.drawable.iv_footer);
                                        } else {
                                            mq9Var.a();
                                        }
                                    } else if (i == 2) {
                                        if (V2.a()) {
                                            mq9Var.e(R.drawable.iv_todo);
                                        } else if (V2.c()) {
                                            mq9Var.e(R.drawable.iv_ordered_list);
                                        } else {
                                            mq9Var.a();
                                        }
                                    } else if (i == 8) {
                                        mq9Var.e(R.drawable.iv_details);
                                    } else {
                                        mq9Var.a();
                                    }
                                } else {
                                    mq9Var.setEnabled(i != 4);
                                    mq9Var.a();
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
            ViewPropertyAnimator duration = this.e0.animate().alpha(this.O0 == 0 ? 1.0f : 0.0f).scaleX(this.O0 == 0 ? 1.0f : 0.8f).scaleY(this.O0 == 0 ? 1.0f : 0.8f).translationY(this.O0 == 0 ? 0.0f : nm.M(30.0f)).setDuration(420L);
            i63 i63Var = i63.h;
            duration.setInterpolator(i63Var).withEndAction(new zp9(this, (byte) 1)).start();
            this.l0.setVisibility(0);
            this.l0.animate().alpha(this.O0 == 1 ? 1.0f : 0.0f).scaleX(this.O0 == 1 ? 1.0f : 0.8f).scaleY(this.O0 == 1 ? 1.0f : 0.8f).translationY(this.O0 == 1 ? 0.0f : nm.M(30.0f)).setDuration(420L).setInterpolator(i63Var).withEndAction(new zp9(this, (byte) 2)).start();
            this.z0.setVisibility(0);
            this.z0.animate().alpha(this.O0 == 2 ? 1.0f : 0.0f).scaleX(this.O0 == 2 ? 1.0f : 0.8f).scaleY(this.O0 == 2 ? 1.0f : 0.8f).setDuration(420L).setInterpolator(i63Var).withEndAction(new zp9(this, (byte) 3)).start();
            return;
        }
        linearLayout.setVisibility(i == 0 ? 0 : 8);
        this.e0.setAlpha(i == 0 ? 1.0f : 0.0f);
        this.e0.setScaleX(i == 0 ? 1.0f : 0.8f);
        this.e0.setScaleY(i == 0 ? 1.0f : 0.8f);
        this.e0.setTranslationY(i == 0 ? 0.0f : nm.M(30.0f));
        this.l0.setVisibility(i == 1 ? 0 : 8);
        this.l0.setAlpha(i == 1 ? 1.0f : 0.0f);
        this.l0.setScaleX(i == 1 ? 1.0f : 0.8f);
        this.l0.setScaleY(i == 1 ? 1.0f : 0.8f);
        this.l0.setTranslationY(i == 1 ? 0.0f : nm.M(30.0f));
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
        yje textSelectionHelper = this.T.getTextSelectionHelper();
        ArrayList arrayList = this.p0;
        if (arrayList.isEmpty() || textSelectionHelper == null || !textSelectionHelper.w()) {
            return;
        }
        mq9 mq9Var = this.y0;
        boolean z3 = false;
        if (mq9Var != null) {
            fs9 fs9Var = this.T;
            int[] M4 = fs9Var.M4();
            mq9Var.setSelected(M4 != null && fs9Var.M3(M4[0], M4[1]));
        }
        boolean Q3 = this.T.Q3();
        fs9 fs9Var2 = this.T;
        if (Q3) {
            yje textSelectionHelper2 = fs9Var2.getTextSelectionHelper();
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
                mq9 mq9Var2 = (mq9) obj;
                mq9Var2.setSelected(this.T.P3(((Integer) mq9Var2.getTag()).intValue(), i, i2, i4, i3, i5));
            }
            boolean z4 = i2 == i3;
            wp9 Z4 = z4 ? this.T.Z4(i, i2) : null;
            int max3 = Math.max(0, Math.min(i4, i5));
            int max4 = Z4 == null ? 0 : Math.max(0, Math.min(Math.max(i4, i5), Z4.length()));
            mq9 mq9Var3 = this.u0;
            if (mq9Var3 != null) {
                mq9Var3.setSelected(Z4 != null && max3 < max4 && dw9.h(Z4.getText(), max3, max4));
            }
            mq9 mq9Var4 = this.w0;
            if (mq9Var4 != null) {
                if (Z4 != null && max3 < max4 && dw9.g(Z4.getText(), max3, max4)) {
                    z3 = true;
                }
                mq9Var4.setSelected(z3);
            }
            F0(true);
            G0(z4, this.T.p2());
            return;
        }
        if (fs9Var2.B3()) {
            yje textSelectionHelper3 = this.T.getTextSelectionHelper();
            wp9 x2 = this.T.x2(textSelectionHelper3.p0);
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
                mq9 mq9Var5 = (mq9) obj2;
                mq9Var5.setSelected((x2 == null || max >= max2 || (x2.c(max, max2) & ((Integer) mq9Var5.getTag()).intValue()) == 0) ? false : true);
            }
            mq9 mq9Var6 = this.u0;
            if (mq9Var6 != null) {
                mq9Var6.setSelected(x2 != null && max < max2 && dw9.h(x2.getText(), max, max2));
            }
            mq9 mq9Var7 = this.w0;
            if (mq9Var7 != null) {
                if (x2 != null && max < max2 && dw9.g(x2.getText(), max, max2)) {
                    z3 = true;
                }
                mq9Var7.setSelected(z3);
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
            mq9 mq9Var8 = (mq9) arrayList.get(i14);
            mq9Var8.setSelected(z5 && this.T.O3(((Integer) mq9Var8.getTag()).intValue(), i10, i12, i11, i13));
            i14 = i15;
        }
        F0(!this.T.N3());
        mq9 mq9Var9 = this.u0;
        if (mq9Var9 != null) {
            if (z5) {
                Editable S4 = this.T.S4(i10, i12, i11, i13);
                if (S4 == null ? false : dw9.h(S4, Math.max(0, Math.min(i12, i13)), Math.max(i12, i13))) {
                    z2 = true;
                    mq9Var9.setSelected(z2);
                }
            }
            z2 = false;
            mq9Var9.setSelected(z2);
        }
        mq9 mq9Var10 = this.w0;
        if (mq9Var10 != null) {
            if (z5) {
                Editable S42 = this.T.S4(i10, i12, i11, i13);
                if (S42 == null ? false : dw9.g(S42, Math.max(0, Math.min(i12, i13)), Math.max(i12, i13))) {
                    z = true;
                    mq9Var10.setSelected(z);
                }
            }
            z = false;
            mq9Var10.setSelected(z);
        }
        if (z5 && i10 == i11) {
            z3 = true;
        }
        G0(z3, this.T.p2());
    }

    public final void M0() {
        boolean v2 = this.T.v2();
        uq9 uq9Var = this.T.U3;
        boolean z = (uq9Var == null || uq9Var.c.isEmpty()) ? false : true;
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
        boolean z = (mk7.w1(this.currentAccount).I4() || t9f.h(this.currentAccount).p()) ? false : true;
        ArrayList arrayList = this.R;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((mq9) obj).setPremiumLocked(z);
        }
    }

    public final void O0() {
        if (this.C0 == null) {
            return;
        }
        boolean R3 = this.T.R3();
        this.C0.setEnabled(R3);
        nu8.t(this.C0.animate(), R3 ? 1.0f : 0.5f, 150L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 0;
        this.actionBar.setCastShadows(false);
        this.actionBar.setAddToContainer(false);
        ArrayList arrayList = this.R;
        arrayList.clear();
        this.S = new kq9(this, context);
        byte b2 = 1;
        setHasOwnBackground(true);
        this.S.setFocusable(true);
        this.S.setFocusableInTouchMode(true);
        if (Build.VERSION.SDK_INT >= 26) {
            this.S.setDefaultFocusHighlightEnabled(false);
        }
        this.I0 = mk7.f1().getInt("kbd_height", nm.M(200.0f));
        this.J0 = mk7.f1().getInt("kbd_height_land3", nm.M(200.0f));
        dq9 dq9Var = new dq9();
        this.L0 = dq9Var;
        this.S.r.add(dq9Var);
        fs9 fs9Var = new fs9(context, this.currentAccount, getResourceProvider(), new h39(this, (byte) 7));
        this.T = fs9Var;
        fs9Var.setFileRefParentObject(this.r);
        this.S.addView(this.T, euh.e(-1, -1, ex7.D1));
        this.S.addView(this.T.getOverlayView(), euh.c(-1.0f, -1));
        qoc qocVar = this.b;
        if (qocVar != null) {
            fs9 fs9Var2 = this.T;
            ArrayList arrayList2 = fs9Var2.w3;
            fs9Var2.v3 = qocVar;
            fs9.b3(arrayList2, qocVar.blocks, fs9Var2.x3);
            fs9Var2.b4();
            for (int i = 0; i < arrayList2.size(); i++) {
                fs9Var2.F4((nm0) arrayList2.get(i));
            }
            fs9Var2.j3.O(false);
        } else {
            String str = this.f;
            if (str != null) {
                fs9 fs9Var3 = this.T;
                CharSequence charSequence = this.h;
                CharSequence charSequence2 = this.n;
                HashMap hashMap = fs9Var3.x3;
                ArrayList arrayList3 = fs9Var3.w3;
                if (!TextUtils.isEmpty(charSequence)) {
                    fs9.b3(arrayList3, kt9.b(charSequence), hashMap);
                }
                arrayList3.addAll(fs9Var3.G4(ms9.z(str, hashMap)));
                if (!TextUtils.isEmpty(charSequence2)) {
                    fs9.b3(arrayList3, kt9.b(charSequence2), hashMap);
                }
                fs9Var3.b4();
                fs9Var3.j3.O(false);
            } else {
                Editable editable = this.a;
                if (editable != null) {
                    this.T.setInitialText(editable);
                }
            }
        }
        uq9 uq9Var = this.T.U3;
        if (uq9Var != null) {
            uq9Var.j();
        }
        View view = new View(context);
        this.U = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i2 = yle.X5;
        view.setBackground(new GradientDrawable(orientation, new int[]{getThemedColor(i2), yle.q1(0.0f, getThemedColor(i2))}));
        this.S.addView(this.U, euh.e(-1, 68, 55));
        View view2 = new View(context);
        this.V = view2;
        view2.setBackground(new GradientDrawable(orientation, new int[]{yle.q1(0.0f, getThemedColor(i2)), getThemedColor(i2)}));
        this.S.addView(this.V, euh.e(-1, 68, 87));
        FrameLayout frameLayout = new FrameLayout(context);
        this.W = frameLayout;
        frameLayout.setClipChildren(false);
        this.W.setClipToPadding(false);
        this.S.addView(this.W, euh.e(-1, 68, 55));
        ImageView imageView = new ImageView(context);
        this.X = imageView;
        imageView.setImageResource(R.drawable.ic_ab_back);
        ImageView imageView2 = this.X;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        ImageView imageView3 = this.X;
        int themedColor = getThemedColor(i2);
        int themedColor2 = getThemedColor(i2);
        int i3 = yle.c6;
        imageView3.setBackground(new pq9(yle.X(themedColor, yle.s(themedColor2, getThemedColor(i3)), nm.M(22.0f), nm.M(22.0f))));
        ImageView imageView4 = this.X;
        int i4 = yle.A6;
        ule resourceProvider = getResourceProvider();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        ane.s(imageView4, i4, resourceProvider, mode);
        u0i.a(this.X);
        this.X.setContentDescription(fj6.M0(2131754874, null));
        this.X.setOnClickListener(new yp9(this, (byte) 2));
        this.W.addView(this.X, euh.d(44, 44.0f, 51, 8.0f, 8.0f, 8.0f, 8.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.Y = linearLayout;
        linearLayout.setOrientation(0);
        this.Y.setBackground(new pq9(yle.Z(nm.M(22.0f), getThemedColor(i2))));
        this.W.addView(this.Y, euh.d(82, 44.0f, 53, 8.0f, 8.0f, 8.0f, 8.0f));
        ImageView imageView5 = new ImageView(context);
        this.Z = imageView5;
        imageView5.setImageResource(R.drawable.iv_undo);
        this.Z.setScaleType(scaleType);
        ane.R(this.Z, yle.d0(getThemedColor(i3), 1, -1), null, ane.M(i3), getResourceProvider());
        ane.s(this.Z, i4, getResourceProvider(), mode);
        u0i.a(this.Z);
        this.Z.setContentDescription(fj6.M0(2131743302, null));
        this.Z.setOnClickListener(new yp9(this, (byte) 3));
        this.Y.addView(this.Z, euh.r(41, 41, 16));
        ImageView imageView6 = new ImageView(context);
        this.a0 = imageView6;
        imageView6.setImageResource(R.drawable.iv_redo);
        this.a0.setScaleType(scaleType);
        ane.R(this.a0, yle.d0(getThemedColor(i3), 1, -1), null, ane.M(i3), getResourceProvider());
        ane.s(this.a0, i4, getResourceProvider(), mode);
        u0i.a(this.a0);
        this.a0.setContentDescription(fj6.M0(2131745873, null));
        this.a0.setOnClickListener(new yp9(this, (byte) 4));
        this.Y.addView(this.a0, euh.r(41, 41, 16));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.c0 = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.c0.setClipToPadding(false);
        this.S.addView(this.c0, euh.e(-1, ex7.p2, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.d0 = frameLayout3;
        frameLayout3.setClipChildren(false);
        this.d0.setClipToPadding(false);
        this.c0.addView(this.d0, euh.e(-1, ex7.p2, 87));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.e0 = linearLayout2;
        linearLayout2.setClipToPadding(false);
        this.e0.setClipChildren(false);
        this.e0.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
        this.d0.addView(this.e0, euh.e(-1, 60, 87));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.b0 = frameLayout4;
        this.d0.addView(frameLayout4, euh.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 60.0f));
        ImageView imageView7 = new ImageView(context);
        this.g0 = imageView7;
        imageView7.setImageDrawable(new qd(context));
        this.g0.setScaleType(scaleType);
        ane.s(this.g0, i4, getResourceProvider(), mode);
        this.g0.setBackground(new pq9(yle.X(getThemedColor(i2), yle.s(getThemedColor(i2), getThemedColor(i3)), nm.M(22.0f), nm.M(22.0f))));
        this.e0.addView(this.g0, euh.q(44, 44, 0.0f, 19, 0, 0, 8, 0));
        u0i.a(this.g0);
        this.g0.setContentDescription(fj6.M0(2131755003, null));
        this.g0.setOnClickListener(new yp9(this, (byte) 5));
        FrameLayout frameLayout5 = new FrameLayout(context);
        frameLayout5.setClipToPadding(false);
        frameLayout5.setClipChildren(false);
        FrameLayout frameLayout6 = new FrameLayout(context);
        frameLayout6.setBackground(new pq9(yle.Z(nm.M(22.0f), getThemedColor(i2))));
        frameLayout5.addView(frameLayout6, euh.e(-2, 44, 81));
        pd4 pd4Var = new pd4(context, (byte) 1);
        this.h0 = pd4Var;
        pd4Var.setClipToOutline(true);
        this.h0.setOutlineProvider(new hk((byte) 12));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.i0 = linearLayout3;
        linearLayout3.setPadding(nm.M(2.0f), 0, nm.M(2.0f), 0);
        this.i0.setOrientation(0);
        this.h0.addView(this.i0);
        frameLayout6.addView(this.h0, euh.c(-1.0f, -1));
        n02 n02Var = new n02(context, 24);
        this.f0 = n02Var;
        n02Var.setPadding(nm.M(7.0f), nm.M(7.0f), nm.M(7.0f), nm.M(7.0f));
        ane.s(this.f0, i4, getResourceProvider(), mode);
        ane.R(this.f0, yle.X(getThemedColor(i2), getThemedColor(i3), nm.M(20.0f), nm.M(20.0f)), ane.M(i2), ane.M(i3), getResourceProvider());
        this.f0.j(l02.e, false);
        this.i0.addView(this.f0, euh.r(38, 38, 16));
        u0i.a(this.f0);
        this.f0.setContentDescription(fj6.M0(2131754880, null));
        this.f0.setOnClickListener(new yp9(this, (byte) 6));
        h0(R.drawable.iv_text, 1, false).setOnClickListener(new rz8(this, context, (byte) 8));
        h0(R.drawable.iv_lists, 2, true).setOnClickListener(new yp9(this, (byte) 7));
        h0(R.drawable.iv_table, 4, true).setOnClickListener(new yp9(this, (byte) 8));
        h0(R.drawable.iv_math, 7, true).setOnClickListener(new yp9(this, (byte) 9));
        ImageView imageView8 = new ImageView(context);
        this.k0 = imageView8;
        imageView8.setImageResource(R.drawable.outline_poll_attach_24);
        this.k0.setScaleType(scaleType);
        ane.s(this.k0, i4, getResourceProvider(), mode);
        ane.R(this.k0, yle.X(getThemedColor(i2), getThemedColor(i3), nm.M(20.0f), nm.M(20.0f)), ane.M(i2), ane.M(i3), getResourceProvider());
        this.i0.addView(this.k0, euh.t(38, 38, 16, 2, 0, 0, 0));
        u0i.a(this.k0);
        this.k0.setContentDescription(fj6.M0(2131754917, null));
        this.k0.setOnClickListener(new yp9(this, (byte) 11));
        this.e0.addView(frameLayout5, euh.l(1.0f, 0, 44));
        mme mmeVar = new mme((byte) 14, context, this);
        this.l0 = mmeVar;
        mmeVar.setOrientation(0);
        this.l0.setClipToPadding(false);
        this.l0.setClipChildren(false);
        this.l0.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
        this.c0.addView(this.l0, euh.e(-2, 60, 81));
        FrameLayout frameLayout7 = new FrameLayout(context);
        this.z0 = frameLayout7;
        frameLayout7.setClipChildren(false);
        this.z0.setClipToPadding(false);
        this.z0.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
        this.c0.addView(this.z0, euh.e(80, 60, 81));
        lc9 lc9Var = new lc9(context);
        this.A0 = lc9Var;
        lc9Var.f(R.raw.group_pip_delete_icon, nm.M(16.0f), nm.M(16.0f), null);
        ic9 animatedDrawable = this.A0.getAnimatedDrawable();
        if (animatedDrawable != null) {
            animatedDrawable.h = true;
            animatedDrawable.G(0);
            animatedDrawable.L(0);
        }
        this.A0.setScaleType(scaleType);
        ane.s(this.A0, i4, getResourceProvider(), mode);
        this.A0.setBackground(new pq9(yle.Z(nm.M(22.0f), getThemedColor(i2))));
        this.z0.addView(this.A0, euh.e(-1, -1, ex7.D1));
        FrameLayout frameLayout8 = new FrameLayout(context);
        frameLayout8.setBackground(new pq9(yle.Z(nm.M(22.0f), getThemedColor(i2))));
        this.l0.addView(frameLayout8, euh.c(44.0f, -2));
        lq9 lq9Var = new lq9(this, context);
        this.n0 = lq9Var;
        lq9Var.setHorizontalScrollBarEnabled(false);
        this.n0.setClipToOutline(true);
        byte b3 = 13;
        this.n0.setOutlineProvider(new hk(b3));
        frameLayout8.addView(this.n0, euh.c(-1.0f, -1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.m0 = linearLayout4;
        linearLayout4.setOrientation(0);
        this.m0.setPadding(nm.M(2.0f), 0, nm.M(2.0f), 0);
        this.n0.addView(this.m0, new FrameLayout.LayoutParams(-2, -1));
        i0(context, R.drawable.formatting_bold, 1, false);
        i0(context, R.drawable.formatting_italic, 2, false);
        i0(context, R.drawable.formatting_underline, 16, false);
        i0(context, R.drawable.formatting_strikethrough, 8, false);
        i0(context, R.drawable.formatting_spoiler, 256, false);
        i0(context, R.drawable.iv_code, 4, false);
        i0(context, R.drawable.formatting_marked, 65536, true);
        i0(context, R.drawable.iv_sub, TLObject.FLAG_14, true);
        i0(context, R.drawable.iv_super, 32768, true);
        mq9 mq9Var = new mq9(R.drawable.iv_quote, getResourceProvider(), context);
        this.y0 = mq9Var;
        mq9Var.setContentDescription(fj6.M0(2131745971, null));
        this.y0.setOnClickListener(new yp9(this, (byte) 12));
        LinearLayout linearLayout5 = this.m0;
        linearLayout5.addView(this.y0, euh.t(38, 38, 16, linearLayout5.getChildCount() > 0 ? 2 : 0, 0, 0, 0));
        mq9 mq9Var2 = new mq9(R.drawable.iv_button, getResourceProvider(), context);
        this.v0 = mq9Var2;
        mq9Var2.setContentDescription(fj6.M0(2131745539, null));
        this.v0.setOnClickListener(new yp9(this, b3));
        LinearLayout linearLayout6 = this.m0;
        linearLayout6.addView(this.v0, euh.t(38, 38, 16, linearLayout6.getChildCount() > 0 ? 2 : 0, 0, 0, 0));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.r0 = linearLayout7;
        linearLayout7.setOrientation(0);
        this.r0.setPadding(nm.M(2.0f), 0, nm.M(2.0f), 0);
        this.r0.setBackground(new pq9(yle.Z(nm.M(22.0f), getThemedColor(i2))));
        this.l0.addView(this.r0, euh.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        mq9 mq9Var3 = new mq9(R.drawable.media_link_24, getResourceProvider(), context);
        this.u0 = mq9Var3;
        mq9Var3.setContentDescription(fj6.M0(2131751667, null));
        this.u0.setOnClickListener(new yp9(this, (byte) 14));
        this.r0.addView(this.u0, euh.r(38, 38, 16));
        mq9 mq9Var4 = new mq9(R.drawable.msg_calendar2, getResourceProvider(), context);
        this.w0 = mq9Var4;
        mq9Var4.setContentDescription(fj6.M0(2131754857, null));
        this.w0.setOnClickListener(new yp9(this, (byte) 15));
        this.r0.addView(this.w0, euh.r(38, 38, 16));
        LinearLayout linearLayout8 = new LinearLayout(context);
        this.s0 = linearLayout8;
        linearLayout8.setOrientation(0);
        this.s0.setPadding(nm.M(2.0f), 0, nm.M(2.0f), 0);
        this.s0.setBackground(new pq9(yle.Z(nm.M(22.0f), getThemedColor(i2))));
        this.l0.addView(this.s0, euh.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        mq9 mq9Var5 = new mq9(R.drawable.iv_math, getResourceProvider(), context);
        this.x0 = mq9Var5;
        mq9Var5.d();
        arrayList.add(this.x0);
        this.x0.setContentDescription(fj6.M0(2131754859, null));
        this.x0.setOnClickListener(new yp9(this, (byte) 16));
        this.s0.addView(this.x0, euh.r(38, 38, 16));
        LinearLayout linearLayout9 = new LinearLayout(context);
        this.q0 = linearLayout9;
        linearLayout9.setOrientation(0);
        this.q0.setPadding(nm.M(2.0f), 0, nm.M(2.0f), 0);
        this.q0.setBackground(new pq9(yle.Z(nm.M(22.0f), getThemedColor(i2))));
        this.l0.addView(this.q0, 0, euh.d(-2, 44.0f, 80, 0.0f, 0.0f, 8.0f, 0.0f));
        mq9 mq9Var6 = new mq9(0, getResourceProvider(), context);
        this.t0 = mq9Var6;
        mq9Var6.setImageDrawable(new qd(context));
        this.t0.setContentDescription(fj6.M0(2131755003, null));
        this.t0.setOnClickListener(new yp9(this, b));
        this.q0.addView(this.t0, euh.r(38, 38, 16));
        ml3 ml3Var = new ml3(this, context, this.r != null ? R.drawable.input_done : q0() ? R.drawable.input_schedule : R.drawable.send_plane_24, getResourceProvider());
        this.C0 = ml3Var;
        ml3Var.setBackground(new pq9(yle.Z(nm.M(22.0f), getThemedColor(yle.Je))));
        u0i.a(this.C0);
        this.e0.addView(this.C0, euh.q(44, 44, 0.0f, 5, 8, 0, 0, 0));
        this.C0.setContentDescription(fj6.M0(2131745163, null));
        this.C0.setOnClickListener(new yp9(this, b2));
        this.C0.setOnLongClickListener(new ku(this, (byte) 14));
        ml3 ml3Var2 = this.C0;
        if (ml3Var2 != null) {
            ml3Var2.setLocked(r0());
        }
        this.S.setPadding(0, nm.m, 0, 0);
        m0();
        K0(0, false);
        M0();
        this.S.getViewTreeObserver().addOnGlobalFocusChangeListener(new e92(this, (byte) 2));
        N0();
        if (this.e) {
            this.T.H2();
            this.e = false;
        }
        kq9 kq9Var = this.S;
        this.fragmentView = kq9Var;
        return kq9Var;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.o5) {
            ml3 ml3Var = this.C0;
            if (ml3Var != null) {
                ml3Var.setLocked(r0());
            }
            N0();
        }
    }

    public final mq9 h0(int i, int i2, boolean z) {
        mq9 mq9Var = new mq9(i, getResourceProvider(), this.i0.getContext());
        if (z) {
            mq9Var.d();
            this.R.add(mq9Var);
        }
        mq9Var.setTag(Integer.valueOf(i2));
        mq9Var.setContentDescription(l0(i2));
        this.j0.add(mq9Var);
        LinearLayout linearLayout = this.i0;
        linearLayout.addView(mq9Var, euh.t(38, 38, 16, linearLayout.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
        return mq9Var;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean hideKeyboardOnShow() {
        return false;
    }

    public final void i0(Context context, int i, int i2, boolean z) {
        mq9 mq9Var = new mq9(i, getResourceProvider(), context);
        if (z) {
            mq9Var.d();
            this.R.add(mq9Var);
        }
        mq9Var.setTag(Integer.valueOf(i2));
        mq9Var.setContentDescription(n0(i2));
        mq9Var.setOnClickListener(new v0(this, i2, (byte) 24));
        this.p0.add(mq9Var);
        LinearLayout linearLayout = this.m0;
        linearLayout.addView(mq9Var, euh.t(38, 38, 16, linearLayout.getChildCount() > 0 ? 2 : 0, 0, 0, 0));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        fs9 fs9Var = this.T;
        if (fs9Var == null || !fs9Var.y3.w()) {
            return super.isSwipeBackEnabled(motionEvent);
        }
        return false;
    }

    public final void j0(boolean z) {
        ValueAnimator valueAnimator = this.T0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.T0 = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.U0, z ? 1.0f : 0.0f);
        this.T0 = ofFloat;
        ofFloat.addUpdateListener(new bq9(this, (byte) 1));
        this.T0.setInterpolator(i63.h);
        this.T0.setDuration(250L);
        this.T0.start();
    }

    public final void k0() {
        FrameLayout.LayoutParams layoutParams;
        u54 u54Var = this.E0;
        if (u54Var == null || (layoutParams = (FrameLayout.LayoutParams) u54Var.getLayoutParams()) == null) {
            return;
        }
        int round = Math.round((((this.S == null ? o0() : Math.max(o0(), ((r2.getMeasuredHeight() - this.S.getPaddingTop()) - nm.M(240.0f)) - this.X0)) - r1) * this.U0) + o0());
        if (layoutParams.height != round) {
            layoutParams.height = round;
            this.E0.setLayoutParams(layoutParams);
        }
    }

    public final void m0() {
        FrameLayout.LayoutParams layoutParams;
        u54 u54Var = this.E0;
        if (u54Var != null && (layoutParams = (FrameLayout.LayoutParams) u54Var.getLayoutParams()) != null) {
            int i = layoutParams.bottomMargin;
            int i2 = this.X0;
            if (i != i2) {
                layoutParams.bottomMargin = i2;
                this.E0.setLayoutParams(layoutParams);
            }
        }
        k0();
        int max = Math.max(Math.max(this.H0, this.X0), this.Y0);
        this.T.setPadding(0, nm.M(60.0f), 0, nm.M(110.0f) + max);
        fs9 fs9Var = this.T;
        int i3 = this.X0;
        int i4 = this.Y0;
        int i5 = this.H0;
        fs9Var.Z3 = i3;
        fs9Var.a4 = i4;
        fs9Var.b4 = i5;
        this.c0.setTranslationY(-max);
        this.V.setTranslationY(r0 + this.X0);
    }

    public final int o0() {
        Point point = nm.q;
        int i = point.x > point.y ? this.J0 : this.I0;
        return i <= 0 ? nm.M(200.0f) : i;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        if (i2 == -1) {
            byte b = 1;
            if (i == 21) {
                if (intent == null || intent.getData() == null) {
                    return;
                }
                fs9 fs9Var = this.T;
                Uri data = intent.getData();
                if (data == null) {
                    fs9Var.getClass();
                    return;
                } else {
                    if (fs9Var.getContext() != null) {
                        Utilities.e.b(new po9(fs9Var, data, b));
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
                u54 u54Var = this.E0;
                if (u54Var != null) {
                    u54Var.r(false);
                    this.E0.y();
                }
                j0(false);
                return false;
            }
        } else {
            if (this.F0) {
                p0(true);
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
        if (nm.S1() || this.s == null || this.w == null) {
            return super.onCustomTransitionAnimation(z, runnable);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        ub2 ub2Var = this.s;
        this.y = ub2Var.r;
        byte b = 0;
        ub2Var.e = false;
        ub2Var.invalidate();
        this.w.setAlpha(0.0f);
        this.w.s2.setVisibility(4);
        I0();
        float f = z ? 0.0f : 1.0f;
        this.M = f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
        this.I = true;
        this.S.invalidate();
        ofFloat.addUpdateListener(new bq9(this, b));
        ofFloat.addListener(new wa8((Object) this, (Object) runnable, (byte) 12));
        FrameLayout frameLayout = this.W;
        if (z) {
            Property property = View.ALPHA;
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property, 0.0f, 1.0f);
            FrameLayout frameLayout2 = this.W;
            Property property2 = View.TRANSLATION_Y;
            animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(frameLayout2, (Property<FrameLayout, Float>) property2, -nm.M(16.0f), 0.0f), ObjectAnimator.ofFloat(this.d0, (Property<FrameLayout, Float>) property, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.d0, (Property<FrameLayout, Float>) property2, nm.M(16.0f), 0.0f), ObjectAnimator.ofFloat(this.T, (Property<fs9, Float>) property, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.U, (Property<View, Float>) property, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.V, (Property<View, Float>) property, 0.0f, 1.0f));
        } else {
            Property property3 = View.ALPHA;
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property3, 0.0f);
            FrameLayout frameLayout3 = this.W;
            Property property4 = View.TRANSLATION_Y;
            animatorSet.playTogether(ofFloat, ofFloat3, ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property4, -nm.M(16.0f)), ObjectAnimator.ofFloat(this.d0, (Property<FrameLayout, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.d0, (Property<FrameLayout, Float>) property4, nm.M(16.0f), 0.0f), ObjectAnimator.ofFloat(this.T, (Property<fs9, Float>) property3, 1.0f, 0.0f), ObjectAnimator.ofFloat(this.U, (Property<View, Float>) property3, 1.0f, 0.0f), ObjectAnimator.ofFloat(this.V, (Property<View, Float>) property3, 1.0f, 0.0f));
        }
        animatorSet.setDuration(420L);
        animatorSet.setInterpolator(i63.h);
        this.S.post(new lu(animatorSet, (byte) 1));
        return animatorSet;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ex7.f(this.currentAccount).b(this, ex7.o5);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        dq9 dq9Var;
        ex7.f(this.currentAccount).n(this, ex7.o5);
        if (!this.Z0) {
            A0();
            this.Z0 = true;
        }
        eq9 eq9Var = this.R0;
        if (eq9Var != null) {
            this.R0 = null;
            nm.h3(eq9Var);
        }
        be7 be7Var = this.S0;
        if (be7Var != null) {
            be7Var.g();
            this.S0 = null;
        }
        fs9 fs9Var = this.T;
        if (fs9Var != null) {
            fs9Var.L2();
        }
        sve sveVar = this.D0;
        if (sveVar != null) {
            sveVar.b();
        }
        super.onFragmentDestroy();
        u54 u54Var = this.E0;
        if (u54Var != null) {
            u54Var.z();
        }
        kq9 kq9Var = this.S;
        if (kq9Var == null || (dq9Var = this.L0) == null) {
            return;
        }
        kq9Var.r.remove(dq9Var);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.X0 = i4;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.V.getLayoutParams();
        layoutParams.height = nm.M(68.0f) + this.X0;
        this.V.setLayoutParams(layoutParams);
        m0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final b4g onInsetsInternal(View view, b4g b4gVar) {
        h16 h16Var;
        ex5 f = b4gVar.a.f(3);
        int i = b4gVar.a.f(8).d;
        this.Y0 = i;
        int i2 = i - f.d;
        boolean z = this.K0;
        boolean z2 = i2 > nm.M(20.0f);
        this.K0 = z2;
        if (z2 && i2 > nm.M(50.0f) && !nm.E && !nm.S1()) {
            Point point = nm.q;
            if (point.x > point.y) {
                this.J0 = i2;
                mk7.f1().edit().putInt("kbd_height_land3", this.J0).commit();
            } else {
                this.I0 = i2;
                mk7.f1().edit().putInt("kbd_height", this.I0).commit();
            }
        }
        if (this.K0 && !z && this.F0 && !this.G0) {
            p0(false);
        }
        if (!this.K0 && z && (h16Var = this.B0) != null) {
            h16Var.v();
            this.B0 = null;
        }
        onInsets(f.a, f.b, f.c, f.d);
        return b4g.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            int i = yle.X5;
            int themedColor = getThemedColor(i);
            int i2 = yle.c6;
            int themedColor2 = getThemedColor(i2);
            int i3 = yle.Je;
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
                view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{getThemedColor(i), yle.q1(0.0f, getThemedColor(i))}));
            }
            View view2 = this.V;
            if (view2 != null) {
                view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{yle.q1(0.0f, getThemedColor(i)), getThemedColor(i)}));
            }
            ImageView imageView = this.X;
            if (imageView != null) {
                imageView.setBackground(new pq9(yle.X(getThemedColor(i), yle.s(getThemedColor(i), getThemedColor(i2)), nm.M(22.0f), nm.M(22.0f))));
            }
            LinearLayout linearLayout = this.Y;
            if (linearLayout != null) {
                linearLayout.setBackground(new pq9(yle.Z(nm.M(22.0f), getThemedColor(i))));
            }
            ImageView imageView2 = this.g0;
            if (imageView2 != null) {
                imageView2.setBackground(new pq9(yle.X(getThemedColor(i), yle.s(getThemedColor(i), getThemedColor(i2)), nm.M(22.0f), nm.M(22.0f))));
            }
            lc9 lc9Var = this.A0;
            if (lc9Var != null) {
                lc9Var.setBackground(new pq9(yle.Z(nm.M(22.0f), getThemedColor(i))));
            }
            LinearLayout linearLayout2 = this.r0;
            if (linearLayout2 != null) {
                linearLayout2.setBackground(new pq9(yle.Z(nm.M(22.0f), getThemedColor(i))));
            }
            LinearLayout linearLayout3 = this.s0;
            if (linearLayout3 != null) {
                linearLayout3.setBackground(new pq9(yle.Z(nm.M(22.0f), getThemedColor(i))));
            }
            LinearLayout linearLayout4 = this.q0;
            if (linearLayout4 != null) {
                linearLayout4.setBackground(new pq9(yle.Z(nm.M(22.0f), getThemedColor(i))));
            }
            ml3 ml3Var = this.C0;
            if (ml3Var != null) {
                ml3Var.setBackground(new pq9(yle.Z(nm.M(22.0f), getThemedColor(i3))));
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        fs9 fs9Var;
        int i;
        fs9 fs9Var2;
        super.onTransitionAnimationStart(z, z2);
        if (z && !z2 && (i = this.c) >= 0 && (fs9Var2 = this.T) != null) {
            int i2 = this.d;
            this.d = -1;
            this.c = -1;
            if (fs9Var2.d2(i, i2)) {
                return;
            }
            fs9Var2.post(new er9(fs9Var2, i, i2, (byte) 0));
            return;
        }
        if (!z || z2) {
            return;
        }
        if ((this.b == null && this.f == null) || (fs9Var = this.T) == null || fs9Var.f3()) {
            return;
        }
        fs9Var.post(new c92(fs9Var, (byte) 5));
    }

    public final void p0(boolean z) {
        if (this.G0) {
            this.G0 = false;
            u54 u54Var = this.E0;
            if (u54Var != null) {
                u54Var.r(false);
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
        u54 u54Var2 = this.E0;
        if (u54Var2 != null) {
            u54Var2.setTranslationY(0.0f);
            this.E0.setVisibility(8);
        }
        if (this.F0 || this.H0 != 0) {
            this.F0 = false;
            this.H0 = 0;
            m0();
        }
        n02 n02Var = this.f0;
        if (n02Var != null) {
            n02Var.j(l02.e, z);
        }
    }

    public final boolean q0() {
        yv1 yv1Var;
        return this.r == null && (yv1Var = this.N) != null && yv1Var.f8();
    }

    public final boolean r0() {
        if (mk7.w1(this.currentAccount).I4() || t9f.h(this.currentAccount).p()) {
            return false;
        }
        fs9 fs9Var = this.T;
        return kt9.d(fs9Var.w3, fs9Var.x3);
    }

    public final void s0(Context context, View view) {
        h16 h16Var = this.B0;
        if (h16Var != null) {
            h16Var.v();
            this.B0 = null;
        }
        final byte b = 0;
        final byte b2 = 1;
        boolean z = (mk7.w1(this.currentAccount).I4() || t9f.h(this.currentAccount).p()) ? false : true;
        final nm0 V2 = this.T.V2();
        final h16 L = h16.L(this, view);
        L.h0 = true;
        h16 M = L.M();
        M.b(R.drawable.ic_ab_back, fj6.M0(2131753710, null), new hp1(L, (byte) 7), false);
        M.k();
        M.i(V2 != null && (V2.b instanceof TL_iv.pageBlockHeading1), R.drawable.iv_h1, null, fj6.M0(2131753983, null), new Runnable(this) { // from class: cq9
            public final /* synthetic */ qq9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                h16 h16Var2 = L;
                nm0 nm0Var = V2;
                qq9 qq9Var = this.b;
                switch (b3) {
                    case 0:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading1());
                        h16Var2.v();
                        break;
                    case 1:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading2());
                        h16Var2.v();
                        break;
                    case 2:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading3());
                        h16Var2.v();
                        break;
                    case 3:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading4());
                        h16Var2.v();
                        break;
                    case 4:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading5());
                        h16Var2.v();
                        break;
                    default:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading6());
                        h16Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(nm.r1("fonts/mw_bold.ttf"));
        final byte b3 = 2;
        M.B().a.setTextSize(1, apa.S0 + 2);
        M.i(V2 != null && (V2.b instanceof TL_iv.pageBlockHeading2), R.drawable.iv_h2, null, fj6.M0(2131753982, null), new Runnable(this) { // from class: cq9
            public final /* synthetic */ qq9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b2;
                h16 h16Var2 = L;
                nm0 nm0Var = V2;
                qq9 qq9Var = this.b;
                switch (b32) {
                    case 0:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading1());
                        h16Var2.v();
                        break;
                    case 1:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading2());
                        h16Var2.v();
                        break;
                    case 2:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading3());
                        h16Var2.v();
                        break;
                    case 3:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading4());
                        h16Var2.v();
                        break;
                    case 4:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading5());
                        h16Var2.v();
                        break;
                    default:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading6());
                        h16Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(nm.r1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, apa.S0 + 1);
        M.i(V2 != null && (V2.b instanceof TL_iv.pageBlockHeading3), R.drawable.iv_h3, null, fj6.M0(2131753981, null), new Runnable(this) { // from class: cq9
            public final /* synthetic */ qq9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b3;
                h16 h16Var2 = L;
                nm0 nm0Var = V2;
                qq9 qq9Var = this.b;
                switch (b32) {
                    case 0:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading1());
                        h16Var2.v();
                        break;
                    case 1:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading2());
                        h16Var2.v();
                        break;
                    case 2:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading3());
                        h16Var2.v();
                        break;
                    case 3:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading4());
                        h16Var2.v();
                        break;
                    case 4:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading5());
                        h16Var2.v();
                        break;
                    default:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading6());
                        h16Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(nm.r1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, apa.S0);
        final byte b4 = 3;
        M.i(V2 != null && (V2.b instanceof TL_iv.pageBlockHeading4), R.drawable.iv_h4, null, fj6.M0(2131753980, null), new Runnable(this) { // from class: cq9
            public final /* synthetic */ qq9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b4;
                h16 h16Var2 = L;
                nm0 nm0Var = V2;
                qq9 qq9Var = this.b;
                switch (b32) {
                    case 0:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading1());
                        h16Var2.v();
                        break;
                    case 1:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading2());
                        h16Var2.v();
                        break;
                    case 2:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading3());
                        h16Var2.v();
                        break;
                    case 3:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading4());
                        h16Var2.v();
                        break;
                    case 4:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading5());
                        h16Var2.v();
                        break;
                    default:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading6());
                        h16Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(nm.r1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, apa.S0 - 1);
        final byte b5 = 4;
        M.i(V2 != null && (V2.b instanceof TL_iv.pageBlockHeading5), R.drawable.iv_h5, null, fj6.M0(2131753979, null), new Runnable(this) { // from class: cq9
            public final /* synthetic */ qq9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b5;
                h16 h16Var2 = L;
                nm0 nm0Var = V2;
                qq9 qq9Var = this.b;
                switch (b32) {
                    case 0:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading1());
                        h16Var2.v();
                        break;
                    case 1:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading2());
                        h16Var2.v();
                        break;
                    case 2:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading3());
                        h16Var2.v();
                        break;
                    case 3:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading4());
                        h16Var2.v();
                        break;
                    case 4:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading5());
                        h16Var2.v();
                        break;
                    default:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading6());
                        h16Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(nm.r1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, apa.S0 - 2);
        final byte b6 = 5;
        M.i(V2 != null && (V2.b instanceof TL_iv.pageBlockHeading6), R.drawable.iv_h6, null, fj6.M0(2131753978, null), new Runnable(this) { // from class: cq9
            public final /* synthetic */ qq9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b6;
                h16 h16Var2 = L;
                nm0 nm0Var = V2;
                qq9 qq9Var = this.b;
                switch (b32) {
                    case 0:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading1());
                        h16Var2.v();
                        break;
                    case 1:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading2());
                        h16Var2.v();
                        break;
                    case 2:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading3());
                        h16Var2.v();
                        break;
                    case 3:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading4());
                        h16Var2.v();
                        break;
                    case 4:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading5());
                        h16Var2.v();
                        break;
                    default:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading6());
                        h16Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(nm.r1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, apa.S0 - 3);
        boolean z2 = V2 != null && fs9.H3(V2.b);
        oq9 oq9Var = new oq9(context, R.drawable.iv_h);
        oq9Var.a(z);
        int i = yle.A8;
        oq9Var.d = i;
        L.i(z2, 0, oq9Var, fj6.M0(2131753984, null), new d30(L, M, (byte) 10));
        L.B().a.setTypeface(nm.o());
        L.B().setPadding(nm.M(fj6.a0 ? 18.0f : 9.0f), 0, nm.M(fj6.a0 ? 9.0f : 18.0f), 0);
        L.i(V2 != null && (V2.b instanceof TL_iv.pageBlockParagraph), R.drawable.iv_text2, null, fj6.M0(2131753941, null), new xp9(this, V2, b5));
        L.i(V2 != null && (V2.b instanceof TL_iv.pageBlockBlockquote), R.drawable.iv_quote, null, fj6.M0(2131753949, null), new xp9(this, V2, (byte) 5));
        boolean z3 = V2 != null && (V2.b instanceof TL_iv.pageBlockPullquote);
        oq9 oq9Var2 = new oq9(context, R.drawable.iv_pullquote);
        oq9Var2.a(z);
        oq9Var2.d = i;
        L.i(z3, 0, oq9Var2, fj6.M0(2131753950, null), new xp9(this, V2, b2));
        L.B().setPadding(nm.M(fj6.a0 ? 18.0f : 9.0f), 0, nm.M(fj6.a0 ? 9.0f : 18.0f), 0);
        L.i(V2 != null && (V2.b instanceof TL_iv.pageBlockPreformatted), R.drawable.iv_code, null, fj6.M0(2131754008, null), new xp9(this, V2, b3));
        boolean z4 = V2 != null && (V2.b instanceof TL_iv.pageBlockFooter);
        oq9 oq9Var3 = new oq9(context, R.drawable.iv_footer);
        oq9Var3.a(z);
        oq9Var3.d = i;
        L.i(z4, 0, oq9Var3, fj6.M0(2131753985, null), new xp9(this, V2, b4));
        L.B().setPadding(nm.M(fj6.a0 ? 18.0f : 9.0f), 0, nm.M(fj6.a0 ? 9.0f : 18.0f), 0);
        L.c0();
        this.B0 = L;
    }

    public final void t0() {
        tr9 tr9Var = this.T.y3;
        if (tr9Var != null && tr9Var.w()) {
            w0();
        } else {
            new qo9(this.currentAccount, getResourceProvider(), new fq9(this, (byte) 0), getParentActivity()).show();
        }
    }

    public final void u0(dc7 dc7Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, long j, dc7 dc7Var2, dc7 dc7Var3, pv1 pv1Var, boolean z, int i, int i2, zea zeaVar, long j2) {
        int i3 = this.currentAccount;
        if (dc7Var == null) {
            oha.Q(j5.a(i3), arrayList, arrayList2, arrayList3, arrayList4, j, dc7Var2, dc7Var3, pv1Var, z, i, i2, zeaVar, 0L, j2, 0L);
            return;
        }
        j5 a = j5.a(i3);
        yv1 yv1Var = this.N;
        js3 js3Var = oha.M;
        if (arrayList.isEmpty()) {
            return;
        }
        qoc qocVar = new qoc();
        int i4 = 0;
        qocVar.rtl = false;
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList.get(i5);
            i5++;
            TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) obj;
            if (pageBlock != null) {
                qocVar.blocks.add(pageBlock);
            }
        }
        if (qocVar.blocks.isEmpty()) {
            return;
        }
        if (!arrayList2.isEmpty()) {
            qocVar.photos.addAll(arrayList2);
        }
        if (!arrayList3.isEmpty()) {
            qocVar.documents.addAll(arrayList3);
        }
        IdentityHashMap identityHashMap = new IdentityHashMap();
        ArrayList<TL_iv.PageBlock> arrayList5 = qocVar.blocks;
        int size2 = arrayList5.size();
        while (i4 < size2) {
            TL_iv.PageBlock pageBlock2 = arrayList5.get(i4);
            i4++;
            oha.j(pageBlock2, identityHashMap);
        }
        oha.B(a.a).u(dc7Var, qocVar, arrayList4, yv1Var, false);
    }

    public final /* synthetic */ void v0() {
        if (t9f.h(this.currentAccount).p()) {
            return;
        }
        showDialog(new dv8((e) this, 43, true));
    }

    public final void w0() {
        wr9 l2 = this.T.l2();
        if (l2 != null) {
            qoc a = l2.a();
            if (a.blocks.isEmpty()) {
                return;
            }
            a1 a1Var = new a1(getParentActivity(), getResourceProvider());
            a1Var.k1(a);
            a1Var.e2 = new ng2(l2, (byte) 20);
            a1Var.show();
        }
    }

    public final boolean x0(View view) {
        yv1 yv1Var = this.N;
        if (yv1Var != null && this.r == null && !yv1Var.f8() && this.T.p3() && !this.T.r3()) {
            if (!this.T.R3()) {
                O0();
                return false;
            }
            ArrayList<TL_iv.PageBlock> e3 = this.T.e3();
            if (!e3.isEmpty()) {
                be7 be7Var = this.S0;
                if (be7Var != null) {
                    be7Var.f(false);
                    this.S0 = null;
                }
                be7 be7Var2 = new be7(getParentActivity(), getResourceProvider());
                this.S0 = be7Var2;
                byte b = 5;
                be7Var2.setOnDismissListener(new jk8(this, b));
                long a = this.N.a();
                dc7 dc7Var = this.N.K5;
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.id = 0;
                tL_message.out = true;
                tL_message.peer_id = mk7.w1(this.currentAccount).C1(a);
                tL_message.from_id = mk7.w1(this.currentAccount).C1(t9f.h(this.currentAccount).e());
                tL_message.flags2 |= TLObject.FLAG_13;
                qoc qocVar = new qoc();
                tL_message.rich_message = qocVar;
                qocVar.blocks = e3;
                qocVar.photos = this.T.G2();
                tL_message.rich_message.documents = this.T.D2();
                if (dc7Var != null && !dc7Var.p) {
                    TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                    tL_messageReplyHeader.flags |= 16;
                    tL_messageReplyHeader.reply_to_msg_id = dc7Var.j1();
                    tL_message.reply_to = tL_messageReplyHeader;
                }
                dc7 dc7Var2 = new dc7(this.currentAccount, tL_message, false, false);
                if (dc7Var != null && !dc7Var.p) {
                    dc7Var2.C = dc7Var;
                }
                dc7Var2.B0 = true;
                dc7Var2.d3 = Boolean.TRUE;
                dc7Var2.o0(null);
                dc7Var2.w1 = true;
                this.S0.r(zt6.t(dc7Var2));
                this.C0.setScaleX(1.0f);
                this.C0.setScaleY(1.0f);
                f02 s = this.S0.s(this.C0, true, new yp9(this, (byte) 10));
                if (s != null) {
                    s.setBackground(new pq9(yle.Z(nm.M(22.0f), getThemedColor(yle.xi))));
                    be7 be7Var3 = this.S0;
                    int M = nm.M(44.0f);
                    be7Var3.s0 = true;
                    be7Var3.b0 = M;
                }
                h16 K = h16.K(this, this.C0);
                boolean D = faf.D(this.N.i());
                if (this.N.T4()) {
                    K.b(R.drawable.msg_calendar2, fj6.M0(D ? 2131745037 : 2131745388, null), new tu((Object) this, a, (byte) 29), false);
                    if (!D && a > 0) {
                        K.b(R.drawable.msg_online, fj6.M0(2131745109, null), new zp9(this, b), false);
                    }
                }
                if (!D) {
                    K.b(R.drawable.input_notify_off, fj6.M0(2131745106, null), new zp9(this, (byte) 6), false);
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
        fs9 fs9Var = this.T;
        fs9Var.n4 = fs9Var.V2();
        w22 w22Var = new w22(getParentActivity(), this, false, false, true, getResourceProvider());
        w22Var.g3 = new ul9(this, w22Var, (byte) 1);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = w22Var.s1;
        chatAttachAlertPhotoLayout.setIncludeVideosInGallery(true);
        chatAttachAlertPhotoLayout.getClass();
        ChatAttachAlertPhotoLayout.D0();
        w22Var.X0(1, true);
        w22Var.a0(i);
        w22Var.y4 = new hq9(this, w22Var);
        w22Var.c1 = new hq9(this, w22Var);
        w22Var.b1 = new iq9(this, w22Var);
        w22Var.v0();
        if (i2 != 0) {
            w22Var.I0(i2);
        }
        w22Var.u(true, false);
        w22Var.show();
    }

    public qq9(Editable editable) {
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
        this.Q0 = new zp9(this, (byte) 0);
        this.a = editable;
    }

    public qq9(String str) {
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
        this.Q0 = new zp9(this, (byte) 0);
        this.f = str;
    }
}

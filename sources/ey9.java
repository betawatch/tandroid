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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class ey9 extends e implements a38 {
    public tj9 A0;
    public y66 B0;
    public jo3 C0;
    public r1e D0;
    public j94 E0;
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
    public px9 L0;
    public float M;
    public int M0;
    public rx1 N;
    public boolean N0;
    public Runnable O;
    public int O0;
    public Runnable P;
    public boolean P0;
    public boolean Q;
    public final Runnable Q0;
    public final ArrayList R;
    public qx9 R0;
    public xx9 S;
    public vj7 S0;
    public uz9 T;
    public ValueAnimator T0;
    public View U;
    public float U0;
    public View V;
    public ix9 V0;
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
    public final r7c b;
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
    public h22 f0;
    public ImageView g0;
    public CharSequence h;
    public hh4 h0;
    public LinearLayout i0;
    public final ArrayList j0;
    public ImageView k0;
    public csd l0;
    public LinearLayout m0;
    public CharSequence n;
    public yx9 n0;
    public int o0;
    public final ArrayList p0;
    public LinearLayout q0;
    public vh7 r;
    public LinearLayout r0;
    public wd2 s;
    public LinearLayout s0;
    public zx9 t0;
    public zx9 u0;
    public zx9 v0;
    public eu1 w;
    public zx9 w0;
    public final Rect x;
    public zx9 x0;
    public eo0 y;
    public zx9 y0;
    public FrameLayout z0;

    public ey9(r7c r7cVar) {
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
        this.Q0 = new lx9(this, (byte) 0);
        this.b = r7cVar;
    }

    public static String l0(int i) {
        if (i == 1) {
            return qo6.M0(2131754849, null);
        }
        if (i == 2) {
            return qo6.M0(2131754855, null);
        }
        if (i == 4) {
            return qo6.M0(2131754850, null);
        }
        if (i == 7) {
            return qo6.M0(2131754859, null);
        }
        if (i != 9) {
            return null;
        }
        return qo6.M0(2131754864, null);
    }

    public static String n0(int i) {
        if (i == 1) {
            return qo6.M0(2131753626, null);
        }
        if (i == 2) {
            return qo6.M0(2131748729, null);
        }
        if (i == 16) {
            return qo6.M0(2131743338, null);
        }
        if (i == 8) {
            return qo6.M0(2131743886, null);
        }
        if (i == 256) {
            return qo6.M0(2131744715, null);
        }
        if (i == 4) {
            return qo6.M0(2131747984, null);
        }
        if (i == 65536) {
            return qo6.M0(2131748945, null);
        }
        if (i == 16384) {
            return qo6.M0(2131743874, null);
        }
        if (i == 32768) {
            return qo6.M0(2131743776, null);
        }
        return null;
    }

    public static void z0(krd krdVar, Context context, Runnable runnable, Runnable runnable2) {
        d01 h = de9.h(1, krdVar, context, false);
        LinearLayout j = de9.j(context, 1);
        h.Q = j;
        ImageView l = kl4.l(context, R.drawable.large_article);
        l.setScaleType(ImageView.ScaleType.CENTER);
        int M = an.M(80.0f);
        int i = ord.xi;
        ShapeDrawable I = ord.I(M, ord.u0(i, krdVar));
        msd M2 = qsd.M(i);
        l.setBackground(I);
        qsd.j(l, I, M2, null, krdVar);
        j.addView(l, tzg.t(80, 80, 1, 0, 18, 0, 0));
        TextView textView = new TextView(context);
        textView.setText(qo6.M0(2131753994, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(an.o());
        textView.setGravity(17);
        int i2 = ord.A6;
        qsd.X(textView, i2, krdVar);
        TextView l2 = de9.l(j, textView, tzg.t(-1, -2, 49, 25, 16, 25, 0), context);
        l2.setText(an.X2(qo6.M0(2131753995, null)));
        l2.setTextSize(1, 14.0f);
        l2.setGravity(17);
        qsd.X(l2, i2, krdVar);
        j.addView(l2, tzg.t(-1, -2, 49, 25, 11, 25, 0));
        z71 g = ayb.g(24, krdVar, context, true);
        g.setText(qo6.M0(2131753996, null));
        j.addView(g, tzg.t(-1, 48, 49, 14, 31, 14, 0));
        z71 g2 = ayb.g(24, krdVar, context, false);
        g2.setText(qo6.M0(2131753997, null));
        j.addView(g2, tzg.t(-1, 48, 49, 14, 2, 14, 6));
        h.show();
        g.setOnClickListener(new mx9(h, runnable2, (byte) 0));
        g2.setOnClickListener(new mx9(h, runnable, (byte) 1));
    }

    public final boolean A0() {
        Runnable runnable;
        if (this.N == null || this.r != null || !this.T.v2()) {
            return false;
        }
        r7c n2 = this.Q ? null : this.T.n2();
        if (n2 == null && (runnable = this.P) != null) {
            runnable.run();
        }
        eu1 eu1Var = this.N.e0;
        if (n2 != null && !this.Q) {
            uz9 uz9Var = this.T;
            if (uz9Var.p3() && !z0a.d(uz9Var.w3, uz9Var.x3) && eu1Var != null) {
                SpannableStringBuilder g = z0a.g(this.T.w3);
                rx1 rx1Var = eu1Var.H3;
                if (eu1Var.I0 == null) {
                    return true;
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(g);
                p24.m(spannableStringBuilder, eu1Var.I0.getPaint().getFontMetricsInt(), false, null, 0);
                ao[] aoVarArr = (ao[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ao.class);
                if (aoVarArr != null) {
                    for (ao aoVar : aoVarArr) {
                        aoVar.applyFontMetrics(eu1Var.I0.getPaint().getFontMetricsInt(), pn.f());
                    }
                }
                gj9.c(spannableStringBuilder);
                if (rx1Var != null) {
                    CharSequence[] charSequenceArr = {new SpannableStringBuilder(spannableStringBuilder)};
                    q57.e0(eu1Var.U).V1(rx1Var.a(), rx1Var.U5(rx1Var.K5), charSequenceArr[0], q57.e0(eu1Var.U).Z(charSequenceArr, true, false), null, null, null, 0L, false, false, null);
                }
                eu1Var.setRichDraftPreview(null);
                if (eu1Var.I0.getText() != null) {
                    eu1Var.I0.getText().clear();
                }
                eu1Var.setFieldText(spannableStringBuilder);
                return true;
            }
        }
        q57 mediaDataController = getMediaDataController();
        long a = this.N.a();
        rx1 rx1Var2 = this.N;
        mediaDataController.V1(a, rx1Var2.U5(rx1Var2.K5), "", null, null, null, null, 0L, false, false, n2);
        r7c r7cVar = n2;
        if (eu1Var == null) {
            return true;
        }
        eu1Var.setRichDraftPreview(r7cVar);
        return true;
    }

    public final ix9 B0() {
        ix9 focusedEditTextOrNull = this.T.getFocusedEditTextOrNull();
        if (focusedEditTextOrNull == null) {
            ix9 ix9Var = this.V0;
            return ix9Var != null ? ix9Var : this.T.U2();
        }
        this.V0 = focusedEditTextOrNull;
        this.W0 = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
        return focusedEditTextOrNull;
    }

    public final int C0(ix9 ix9Var) {
        return (ix9Var != this.V0 || this.T.getFocusedEditTextOrNull() == ix9Var) ? Math.max(0, ix9Var.getSelectionEnd()) : Math.min(this.W0, ix9Var.length());
    }

    public final void D0() {
        byte b = 0;
        if (!r0()) {
            if (q0()) {
                dl.I(getParentActivity(), this.N.a(), new qs8((Object) this, (byte) 9), getResourceProvider());
                return;
            } else {
                E0(0, 0, true);
                return;
            }
        }
        Activity parentActivity = getParentActivity();
        uz9 uz9Var = this.T;
        Objects.requireNonNull(uz9Var);
        z0(getResourceProvider(), parentActivity, new bb2(uz9Var, b), new lx9(this, (byte) 4));
    }

    /* JADX WARN: Type inference failed for: r0v19, types: [qx9] */
    public final void E0(final int i, final int i2, final boolean z) {
        eu1 eu1Var;
        t12 t12Var;
        if (r0()) {
            Activity parentActivity = getParentActivity();
            uz9 uz9Var = this.T;
            Objects.requireNonNull(uz9Var);
            z0(getResourceProvider(), parentActivity, new bb2(uz9Var, (byte) 0), new lx9(this, (byte) 4));
            return;
        }
        if (this.N == null || !this.T.p3() || this.T.r3()) {
            return;
        }
        if (!this.T.R3()) {
            O0();
            return;
        }
        if (!kq7.w1(this.currentAccount).K4()) {
            eu1 eu1Var2 = this.N.e0;
            if (eu1Var2 != null) {
                this.Q = true;
                Runnable runnable = this.O;
                if (runnable != null) {
                    runnable.run();
                }
                eu1Var2.J1(z0a.g(this.T.w3), z, i, i2);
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
        final ArrayList a = y0a.a(this.currentAccount, e3);
        final long a2 = this.N.a();
        rx1 rx1Var = this.N;
        final vh7 vh7Var = rx1Var.K5;
        final vh7 vh7Var2 = rx1Var.q4;
        final gx1 gx1Var = rx1Var.I5;
        final long t7 = rx1Var.t7();
        final hna h7 = this.N.h7();
        final vh7 vh7Var3 = this.r;
        ?? r0 = new Runnable() { // from class: qx9
            @Override // java.lang.Runnable
            public final void run() {
                ey9.this.u0(vh7Var3, e3, G2, D2, a, a2, vh7Var, vh7Var2, gx1Var, z, i, i2, h7, t7);
            }
        };
        Runnable runnable2 = this.O;
        if (runnable2 != null) {
            runnable2.run();
        }
        if (vh7Var3 == null && (eu1Var = this.N.e0) != null && (t12Var = eu1Var.R3) != null) {
            t12Var.o(null, z, i, i2, 0L);
        }
        if (i == 0 || vh7Var3 != null) {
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
            zx9 zx9Var = (zx9) obj;
            if (((Integer) zx9Var.getTag()).intValue() == 1) {
                zx9Var.setEnabled(z);
            }
        }
    }

    public final void G0(boolean z, boolean z2) {
        zx9 zx9Var = this.u0;
        if (zx9Var != null) {
            zx9Var.setEnabled(z);
        }
        zx9 zx9Var2 = this.v0;
        if (zx9Var2 != null) {
            zx9Var2.setEnabled(z2);
        }
        zx9 zx9Var3 = this.w0;
        if (zx9Var3 != null) {
            zx9Var3.setEnabled(z);
        }
        zx9 zx9Var4 = this.x0;
        if (zx9Var4 != null) {
            zx9Var4.setEnabled(z);
        }
    }

    public final void H0(boolean z, boolean z2) {
        if (this.N0 == z && z2) {
            return;
        }
        this.N0 = z;
        float f = z ? 1.15f : 1.0f;
        tj9 tj9Var = this.A0;
        if (z2) {
            tj9Var.animate().scaleX(f).scaleY(f).setDuration(180L).setInterpolator(d93.h).start();
        } else {
            tj9Var.animate().cancel();
            this.A0.setScaleX(f);
            this.A0.setScaleY(f);
        }
        qsd.s(this.A0, z ? ord.k7 : ord.A6, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        qj9 animatedDrawable = this.A0.getAnimatedDrawable();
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
        this.L[0] = (int) (r0[0] - (this.w.I0.getX() - an.M(16.0f)));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void J0() {
        jn0 V2;
        int i;
        int size;
        int i2;
        qpd textSelectionHelper = this.T.getTextSelectionHelper();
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
                                zx9 zx9Var = (zx9) obj;
                                int intValue = ((Integer) zx9Var.getTag()).intValue();
                                zx9Var.setSelected(i == intValue);
                                if (i == intValue) {
                                    zx9Var.setEnabled(true);
                                    if (V2 == null) {
                                        zx9Var.a();
                                    } else if (i == 1) {
                                        TL_iv.PageBlock pageBlock2 = V2.b;
                                        if (pageBlock2 instanceof TL_iv.pageBlockHeading1) {
                                            zx9Var.e(R.drawable.iv_h1);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockHeading2) {
                                            zx9Var.e(R.drawable.iv_h2);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockHeading3) {
                                            zx9Var.e(R.drawable.iv_h3);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockHeading4) {
                                            zx9Var.e(R.drawable.iv_h4);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockHeading5) {
                                            zx9Var.e(R.drawable.iv_h5);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockHeading6) {
                                            zx9Var.e(R.drawable.iv_h6);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockPreformatted) {
                                            zx9Var.e(R.drawable.iv_code);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockBlockquote) {
                                            zx9Var.e(R.drawable.iv_quote);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockPullquote) {
                                            zx9Var.e(R.drawable.iv_pullquote);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockFooter) {
                                            zx9Var.e(R.drawable.iv_footer);
                                        } else {
                                            zx9Var.a();
                                        }
                                    } else if (i == 2) {
                                        if (V2.a()) {
                                            zx9Var.e(R.drawable.iv_todo);
                                        } else if (V2.c()) {
                                            zx9Var.e(R.drawable.iv_ordered_list);
                                        } else {
                                            zx9Var.a();
                                        }
                                    } else if (i == 8) {
                                        zx9Var.e(R.drawable.iv_details);
                                    } else {
                                        zx9Var.a();
                                    }
                                } else {
                                    zx9Var.setEnabled(i != 4);
                                    zx9Var.a();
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
            ViewPropertyAnimator duration = this.e0.animate().alpha(this.O0 == 0 ? 1.0f : 0.0f).scaleX(this.O0 == 0 ? 1.0f : 0.8f).scaleY(this.O0 == 0 ? 1.0f : 0.8f).translationY(this.O0 == 0 ? 0.0f : an.M(30.0f)).setDuration(420L);
            d93 d93Var = d93.h;
            duration.setInterpolator(d93Var).withEndAction(new lx9(this, (byte) 1)).start();
            this.l0.setVisibility(0);
            this.l0.animate().alpha(this.O0 == 1 ? 1.0f : 0.0f).scaleX(this.O0 == 1 ? 1.0f : 0.8f).scaleY(this.O0 == 1 ? 1.0f : 0.8f).translationY(this.O0 == 1 ? 0.0f : an.M(30.0f)).setDuration(420L).setInterpolator(d93Var).withEndAction(new lx9(this, (byte) 2)).start();
            this.z0.setVisibility(0);
            this.z0.animate().alpha(this.O0 == 2 ? 1.0f : 0.0f).scaleX(this.O0 == 2 ? 1.0f : 0.8f).scaleY(this.O0 == 2 ? 1.0f : 0.8f).setDuration(420L).setInterpolator(d93Var).withEndAction(new lx9(this, (byte) 3)).start();
            return;
        }
        linearLayout.setVisibility(i == 0 ? 0 : 8);
        this.e0.setAlpha(i == 0 ? 1.0f : 0.0f);
        this.e0.setScaleX(i == 0 ? 1.0f : 0.8f);
        this.e0.setScaleY(i == 0 ? 1.0f : 0.8f);
        this.e0.setTranslationY(i == 0 ? 0.0f : an.M(30.0f));
        this.l0.setVisibility(i == 1 ? 0 : 8);
        this.l0.setAlpha(i == 1 ? 1.0f : 0.0f);
        this.l0.setScaleX(i == 1 ? 1.0f : 0.8f);
        this.l0.setScaleY(i == 1 ? 1.0f : 0.8f);
        this.l0.setTranslationY(i == 1 ? 0.0f : an.M(30.0f));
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
        qpd textSelectionHelper = this.T.getTextSelectionHelper();
        ArrayList arrayList = this.p0;
        if (arrayList.isEmpty() || textSelectionHelper == null || !textSelectionHelper.w()) {
            return;
        }
        zx9 zx9Var = this.y0;
        boolean z3 = false;
        if (zx9Var != null) {
            uz9 uz9Var = this.T;
            int[] M4 = uz9Var.M4();
            zx9Var.setSelected(M4 != null && uz9Var.M3(M4[0], M4[1]));
        }
        boolean Q3 = this.T.Q3();
        uz9 uz9Var2 = this.T;
        if (Q3) {
            qpd textSelectionHelper2 = uz9Var2.getTextSelectionHelper();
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
                zx9 zx9Var2 = (zx9) obj;
                zx9Var2.setSelected(this.T.P3(((Integer) zx9Var2.getTag()).intValue(), i, i2, i4, i3, i5));
            }
            boolean z4 = i2 == i3;
            ix9 Z4 = z4 ? this.T.Z4(i, i2) : null;
            int max3 = Math.max(0, Math.min(i4, i5));
            int max4 = Z4 == null ? 0 : Math.max(0, Math.min(Math.max(i4, i5), Z4.length()));
            zx9 zx9Var3 = this.u0;
            if (zx9Var3 != null) {
                zx9Var3.setSelected(Z4 != null && max3 < max4 && r3a.h(Z4.getText(), max3, max4));
            }
            zx9 zx9Var4 = this.w0;
            if (zx9Var4 != null) {
                if (Z4 != null && max3 < max4 && r3a.g(Z4.getText(), max3, max4)) {
                    z3 = true;
                }
                zx9Var4.setSelected(z3);
            }
            F0(true);
            G0(z4, this.T.p2());
            return;
        }
        if (uz9Var2.B3()) {
            qpd textSelectionHelper3 = this.T.getTextSelectionHelper();
            ix9 x2 = this.T.x2(textSelectionHelper3.p0);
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
                zx9 zx9Var5 = (zx9) obj2;
                zx9Var5.setSelected((x2 == null || max >= max2 || (x2.c(max, max2) & ((Integer) zx9Var5.getTag()).intValue()) == 0) ? false : true);
            }
            zx9 zx9Var6 = this.u0;
            if (zx9Var6 != null) {
                zx9Var6.setSelected(x2 != null && max < max2 && r3a.h(x2.getText(), max, max2));
            }
            zx9 zx9Var7 = this.w0;
            if (zx9Var7 != null) {
                if (x2 != null && max < max2 && r3a.g(x2.getText(), max, max2)) {
                    z3 = true;
                }
                zx9Var7.setSelected(z3);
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
            zx9 zx9Var8 = (zx9) arrayList.get(i14);
            zx9Var8.setSelected(z5 && this.T.O3(((Integer) zx9Var8.getTag()).intValue(), i10, i12, i11, i13));
            i14 = i15;
        }
        F0(!this.T.N3());
        zx9 zx9Var9 = this.u0;
        if (zx9Var9 != null) {
            if (z5) {
                Editable S4 = this.T.S4(i10, i12, i11, i13);
                if (S4 == null ? false : r3a.h(S4, Math.max(0, Math.min(i12, i13)), Math.max(i12, i13))) {
                    z2 = true;
                    zx9Var9.setSelected(z2);
                }
            }
            z2 = false;
            zx9Var9.setSelected(z2);
        }
        zx9 zx9Var10 = this.w0;
        if (zx9Var10 != null) {
            if (z5) {
                Editable S42 = this.T.S4(i10, i12, i11, i13);
                if (S42 == null ? false : r3a.g(S42, Math.max(0, Math.min(i12, i13)), Math.max(i12, i13))) {
                    z = true;
                    zx9Var10.setSelected(z);
                }
            }
            z = false;
            zx9Var10.setSelected(z);
        }
        if (z5 && i10 == i11) {
            z3 = true;
        }
        G0(z3, this.T.p2());
    }

    public final void M0() {
        boolean v2 = this.T.v2();
        iy9 iy9Var = this.T.U3;
        boolean z = (iy9Var == null || iy9Var.c.isEmpty()) ? false : true;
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
        boolean z = (kq7.w1(this.currentAccount).K4() || mfe.h(this.currentAccount).p()) ? false : true;
        ArrayList arrayList = this.R;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((zx9) obj).setPremiumLocked(z);
        }
    }

    public final void O0() {
        if (this.C0 == null) {
            return;
        }
        boolean R3 = this.T.R3();
        this.C0.setEnabled(R3);
        g19.t(this.C0.animate(), R3 ? 1.0f : 0.5f, 150L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 0;
        this.actionBar.setCastShadows(false);
        this.actionBar.setAddToContainer(false);
        ArrayList arrayList = this.R;
        arrayList.clear();
        this.S = new xx9(this, context);
        byte b2 = 1;
        setHasOwnBackground(true);
        this.S.setFocusable(true);
        this.S.setFocusableInTouchMode(true);
        if (Build.VERSION.SDK_INT >= 26) {
            this.S.setDefaultFocusHighlightEnabled(false);
        }
        this.I0 = kq7.f1().getInt("kbd_height", an.M(200.0f));
        this.J0 = kq7.f1().getInt("kbd_height_land3", an.M(200.0f));
        px9 px9Var = new px9();
        this.L0 = px9Var;
        this.S.r.add(px9Var);
        uz9 uz9Var = new uz9(context, this.currentAccount, getResourceProvider(), new kc5(this, (byte) 27));
        this.T = uz9Var;
        uz9Var.setFileRefParentObject(this.r);
        this.S.addView(this.T, tzg.e(-1, -1, e38.D1));
        this.S.addView(this.T.getOverlayView(), tzg.c(-1.0f, -1));
        r7c r7cVar = this.b;
        if (r7cVar != null) {
            uz9 uz9Var2 = this.T;
            ArrayList arrayList2 = uz9Var2.w3;
            uz9Var2.v3 = r7cVar;
            uz9.b3(arrayList2, r7cVar.blocks, uz9Var2.x3);
            uz9Var2.b4();
            for (int i = 0; i < arrayList2.size(); i++) {
                uz9Var2.F4((jn0) arrayList2.get(i));
            }
            uz9Var2.j3.O(false);
        } else {
            String str = this.f;
            if (str != null) {
                uz9 uz9Var3 = this.T;
                CharSequence charSequence = this.h;
                CharSequence charSequence2 = this.n;
                HashMap hashMap = uz9Var3.x3;
                ArrayList arrayList3 = uz9Var3.w3;
                if (!TextUtils.isEmpty(charSequence)) {
                    uz9.b3(arrayList3, z0a.b(charSequence), hashMap);
                }
                arrayList3.addAll(uz9Var3.G4(b0a.z(str, hashMap)));
                if (!TextUtils.isEmpty(charSequence2)) {
                    uz9.b3(arrayList3, z0a.b(charSequence2), hashMap);
                }
                uz9Var3.b4();
                uz9Var3.j3.O(false);
            } else {
                Editable editable = this.a;
                if (editable != null) {
                    this.T.setInitialText(editable);
                }
            }
        }
        iy9 iy9Var = this.T.U3;
        if (iy9Var != null) {
            iy9Var.j();
        }
        View view = new View(context);
        this.U = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i2 = ord.X5;
        view.setBackground(new GradientDrawable(orientation, new int[]{getThemedColor(i2), ord.q1(0.0f, getThemedColor(i2))}));
        this.S.addView(this.U, tzg.e(-1, 68, 55));
        View view2 = new View(context);
        this.V = view2;
        view2.setBackground(new GradientDrawable(orientation, new int[]{ord.q1(0.0f, getThemedColor(i2)), getThemedColor(i2)}));
        this.S.addView(this.V, tzg.e(-1, 68, 87));
        FrameLayout frameLayout = new FrameLayout(context);
        this.W = frameLayout;
        frameLayout.setClipChildren(false);
        this.W.setClipToPadding(false);
        this.S.addView(this.W, tzg.e(-1, 68, 55));
        ImageView imageView = new ImageView(context);
        this.X = imageView;
        imageView.setImageResource(R.drawable.ic_ab_back);
        ImageView imageView2 = this.X;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        ImageView imageView3 = this.X;
        int themedColor = getThemedColor(i2);
        int themedColor2 = getThemedColor(i2);
        int i3 = ord.c6;
        imageView3.setBackground(new dy9(ord.X(themedColor, ord.s(themedColor2, getThemedColor(i3)), an.M(22.0f), an.M(22.0f))));
        ImageView imageView4 = this.X;
        int i4 = ord.A6;
        krd resourceProvider = getResourceProvider();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        qsd.s(imageView4, i4, resourceProvider, mode);
        m6h.a(this.X);
        this.X.setContentDescription(qo6.M0(2131754874, null));
        this.X.setOnClickListener(new kx9(this, (byte) 2));
        this.W.addView(this.X, tzg.d(44, 44.0f, 51, 8.0f, 8.0f, 8.0f, 8.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.Y = linearLayout;
        linearLayout.setOrientation(0);
        this.Y.setBackground(new dy9(ord.Z(an.M(22.0f), getThemedColor(i2))));
        this.W.addView(this.Y, tzg.d(82, 44.0f, 53, 8.0f, 8.0f, 8.0f, 8.0f));
        ImageView imageView5 = new ImageView(context);
        this.Z = imageView5;
        imageView5.setImageResource(R.drawable.iv_undo);
        this.Z.setScaleType(scaleType);
        qsd.R(this.Z, ord.d0(getThemedColor(i3), 1, -1), null, qsd.M(i3), getResourceProvider());
        qsd.s(this.Z, i4, getResourceProvider(), mode);
        m6h.a(this.Z);
        this.Z.setContentDescription(qo6.M0(2131743336, null));
        this.Z.setOnClickListener(new kx9(this, (byte) 3));
        this.Y.addView(this.Z, tzg.r(41, 41, 16));
        ImageView imageView6 = new ImageView(context);
        this.a0 = imageView6;
        imageView6.setImageResource(R.drawable.iv_redo);
        this.a0.setScaleType(scaleType);
        qsd.R(this.a0, ord.d0(getThemedColor(i3), 1, -1), null, qsd.M(i3), getResourceProvider());
        qsd.s(this.a0, i4, getResourceProvider(), mode);
        m6h.a(this.a0);
        this.a0.setContentDescription(qo6.M0(2131745906, null));
        this.a0.setOnClickListener(new kx9(this, (byte) 4));
        this.Y.addView(this.a0, tzg.r(41, 41, 16));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.c0 = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.c0.setClipToPadding(false);
        this.S.addView(this.c0, tzg.e(-1, e38.p2, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.d0 = frameLayout3;
        frameLayout3.setClipChildren(false);
        this.d0.setClipToPadding(false);
        this.c0.addView(this.d0, tzg.e(-1, e38.p2, 87));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.e0 = linearLayout2;
        linearLayout2.setClipToPadding(false);
        this.e0.setClipChildren(false);
        this.e0.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
        this.d0.addView(this.e0, tzg.e(-1, 60, 87));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.b0 = frameLayout4;
        this.d0.addView(frameLayout4, tzg.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 60.0f));
        ImageView imageView7 = new ImageView(context);
        this.g0 = imageView7;
        imageView7.setImageDrawable(new ud(context));
        this.g0.setScaleType(scaleType);
        qsd.s(this.g0, i4, getResourceProvider(), mode);
        this.g0.setBackground(new dy9(ord.X(getThemedColor(i2), ord.s(getThemedColor(i2), getThemedColor(i3)), an.M(22.0f), an.M(22.0f))));
        this.e0.addView(this.g0, tzg.q(44, 44, 0.0f, 19, 0, 0, 8, 0));
        m6h.a(this.g0);
        this.g0.setContentDescription(qo6.M0(2131755003, null));
        this.g0.setOnClickListener(new kx9(this, (byte) 5));
        FrameLayout frameLayout5 = new FrameLayout(context);
        frameLayout5.setClipToPadding(false);
        frameLayout5.setClipChildren(false);
        FrameLayout frameLayout6 = new FrameLayout(context);
        frameLayout6.setBackground(new dy9(ord.Z(an.M(22.0f), getThemedColor(i2))));
        frameLayout5.addView(frameLayout6, tzg.e(-2, 44, 81));
        hh4 hh4Var = new hh4(context, (byte) 1);
        this.h0 = hh4Var;
        hh4Var.setClipToOutline(true);
        this.h0.setOutlineProvider(new sk((byte) 11));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.i0 = linearLayout3;
        linearLayout3.setPadding(an.M(2.0f), 0, an.M(2.0f), 0);
        this.i0.setOrientation(0);
        this.h0.addView(this.i0);
        frameLayout6.addView(this.h0, tzg.c(-1.0f, -1));
        h22 h22Var = new h22(context, 24);
        this.f0 = h22Var;
        h22Var.setPadding(an.M(7.0f), an.M(7.0f), an.M(7.0f), an.M(7.0f));
        qsd.s(this.f0, i4, getResourceProvider(), mode);
        qsd.R(this.f0, ord.X(getThemedColor(i2), getThemedColor(i3), an.M(20.0f), an.M(20.0f)), qsd.M(i2), qsd.M(i3), getResourceProvider());
        this.f0.j(f22.e, false);
        this.i0.addView(this.f0, tzg.r(38, 38, 16));
        m6h.a(this.f0);
        this.f0.setContentDescription(qo6.M0(2131754880, null));
        this.f0.setOnClickListener(new kx9(this, (byte) 6));
        h0(R.drawable.iv_text, 1, false).setOnClickListener(new n69(this, context, (byte) 8));
        h0(R.drawable.iv_lists, 2, true).setOnClickListener(new kx9(this, (byte) 7));
        h0(R.drawable.iv_table, 4, true).setOnClickListener(new kx9(this, (byte) 8));
        h0(R.drawable.iv_math, 7, true).setOnClickListener(new kx9(this, (byte) 9));
        ImageView imageView8 = new ImageView(context);
        this.k0 = imageView8;
        imageView8.setImageResource(R.drawable.outline_poll_attach_24);
        this.k0.setScaleType(scaleType);
        qsd.s(this.k0, i4, getResourceProvider(), mode);
        qsd.R(this.k0, ord.X(getThemedColor(i2), getThemedColor(i3), an.M(20.0f), an.M(20.0f)), qsd.M(i2), qsd.M(i3), getResourceProvider());
        this.i0.addView(this.k0, tzg.t(38, 38, 16, 2, 0, 0, 0));
        m6h.a(this.k0);
        this.k0.setContentDescription(qo6.M0(2131754917, null));
        this.k0.setOnClickListener(new kx9(this, (byte) 11));
        this.e0.addView(frameLayout5, tzg.l(1.0f, 0, 44));
        csd csdVar = new csd((byte) 13, context, this);
        this.l0 = csdVar;
        csdVar.setOrientation(0);
        this.l0.setClipToPadding(false);
        this.l0.setClipChildren(false);
        this.l0.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
        this.c0.addView(this.l0, tzg.e(-2, 60, 81));
        FrameLayout frameLayout7 = new FrameLayout(context);
        this.z0 = frameLayout7;
        frameLayout7.setClipChildren(false);
        this.z0.setClipToPadding(false);
        this.z0.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
        this.c0.addView(this.z0, tzg.e(80, 60, 81));
        tj9 tj9Var = new tj9(context);
        this.A0 = tj9Var;
        tj9Var.f(R.raw.group_pip_delete_icon, an.M(16.0f), an.M(16.0f), null);
        qj9 animatedDrawable = this.A0.getAnimatedDrawable();
        if (animatedDrawable != null) {
            animatedDrawable.h = true;
            animatedDrawable.G(0);
            animatedDrawable.L(0);
        }
        this.A0.setScaleType(scaleType);
        qsd.s(this.A0, i4, getResourceProvider(), mode);
        this.A0.setBackground(new dy9(ord.Z(an.M(22.0f), getThemedColor(i2))));
        this.z0.addView(this.A0, tzg.e(-1, -1, e38.D1));
        FrameLayout frameLayout8 = new FrameLayout(context);
        frameLayout8.setBackground(new dy9(ord.Z(an.M(22.0f), getThemedColor(i2))));
        this.l0.addView(frameLayout8, tzg.c(44.0f, -2));
        yx9 yx9Var = new yx9(this, context);
        this.n0 = yx9Var;
        yx9Var.setHorizontalScrollBarEnabled(false);
        this.n0.setClipToOutline(true);
        byte b3 = 12;
        this.n0.setOutlineProvider(new sk(b3));
        frameLayout8.addView(this.n0, tzg.c(-1.0f, -1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.m0 = linearLayout4;
        linearLayout4.setOrientation(0);
        this.m0.setPadding(an.M(2.0f), 0, an.M(2.0f), 0);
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
        zx9 zx9Var = new zx9(R.drawable.iv_quote, getResourceProvider(), context);
        this.y0 = zx9Var;
        zx9Var.setContentDescription(qo6.M0(2131746004, null));
        this.y0.setOnClickListener(new kx9(this, b3));
        LinearLayout linearLayout5 = this.m0;
        linearLayout5.addView(this.y0, tzg.t(38, 38, 16, linearLayout5.getChildCount() > 0 ? 2 : 0, 0, 0, 0));
        zx9 zx9Var2 = new zx9(R.drawable.iv_button, getResourceProvider(), context);
        this.v0 = zx9Var2;
        zx9Var2.setContentDescription(qo6.M0(2131745572, null));
        this.v0.setOnClickListener(new kx9(this, (byte) 13));
        LinearLayout linearLayout6 = this.m0;
        linearLayout6.addView(this.v0, tzg.t(38, 38, 16, linearLayout6.getChildCount() > 0 ? 2 : 0, 0, 0, 0));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.r0 = linearLayout7;
        linearLayout7.setOrientation(0);
        this.r0.setPadding(an.M(2.0f), 0, an.M(2.0f), 0);
        this.r0.setBackground(new dy9(ord.Z(an.M(22.0f), getThemedColor(i2))));
        this.l0.addView(this.r0, tzg.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        zx9 zx9Var3 = new zx9(R.drawable.media_link_24, getResourceProvider(), context);
        this.u0 = zx9Var3;
        zx9Var3.setContentDescription(qo6.M0(2131751667, null));
        byte b4 = 14;
        this.u0.setOnClickListener(new kx9(this, b4));
        this.r0.addView(this.u0, tzg.r(38, 38, 16));
        zx9 zx9Var4 = new zx9(R.drawable.msg_calendar2, getResourceProvider(), context);
        this.w0 = zx9Var4;
        zx9Var4.setContentDescription(qo6.M0(2131754857, null));
        this.w0.setOnClickListener(new kx9(this, (byte) 15));
        this.r0.addView(this.w0, tzg.r(38, 38, 16));
        LinearLayout linearLayout8 = new LinearLayout(context);
        this.s0 = linearLayout8;
        linearLayout8.setOrientation(0);
        this.s0.setPadding(an.M(2.0f), 0, an.M(2.0f), 0);
        this.s0.setBackground(new dy9(ord.Z(an.M(22.0f), getThemedColor(i2))));
        this.l0.addView(this.s0, tzg.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        zx9 zx9Var5 = new zx9(R.drawable.iv_math, getResourceProvider(), context);
        this.x0 = zx9Var5;
        zx9Var5.d();
        arrayList.add(this.x0);
        this.x0.setContentDescription(qo6.M0(2131754859, null));
        this.x0.setOnClickListener(new kx9(this, (byte) 16));
        this.s0.addView(this.x0, tzg.r(38, 38, 16));
        LinearLayout linearLayout9 = new LinearLayout(context);
        this.q0 = linearLayout9;
        linearLayout9.setOrientation(0);
        this.q0.setPadding(an.M(2.0f), 0, an.M(2.0f), 0);
        this.q0.setBackground(new dy9(ord.Z(an.M(22.0f), getThemedColor(i2))));
        this.l0.addView(this.q0, 0, tzg.d(-2, 44.0f, 80, 0.0f, 0.0f, 8.0f, 0.0f));
        zx9 zx9Var6 = new zx9(0, getResourceProvider(), context);
        this.t0 = zx9Var6;
        zx9Var6.setImageDrawable(new ud(context));
        this.t0.setContentDescription(qo6.M0(2131755003, null));
        this.t0.setOnClickListener(new kx9(this, b));
        this.q0.addView(this.t0, tzg.r(38, 38, 16));
        jo3 jo3Var = new jo3(this, context, this.r != null ? R.drawable.input_done : q0() ? R.drawable.input_schedule : R.drawable.send_plane_24, getResourceProvider());
        this.C0 = jo3Var;
        jo3Var.setBackground(new dy9(ord.Z(an.M(22.0f), getThemedColor(ord.Je))));
        m6h.a(this.C0);
        this.e0.addView(this.C0, tzg.q(44, 44, 0.0f, 5, 8, 0, 0, 0));
        this.C0.setContentDescription(qo6.M0(2131745196, null));
        this.C0.setOnClickListener(new kx9(this, b2));
        this.C0.setOnLongClickListener(new yu(this, b4));
        jo3 jo3Var2 = this.C0;
        if (jo3Var2 != null) {
            jo3Var2.setLocked(r0());
        }
        this.S.setPadding(0, an.m, 0, 0);
        m0();
        K0(0, false);
        M0();
        this.S.getViewTreeObserver().addOnGlobalFocusChangeListener(new db2(this, (byte) 2));
        N0();
        if (this.e) {
            this.T.H2();
            this.e = false;
        }
        xx9 xx9Var = this.S;
        this.fragmentView = xx9Var;
        return xx9Var;
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.o5) {
            jo3 jo3Var = this.C0;
            if (jo3Var != null) {
                jo3Var.setLocked(r0());
            }
            N0();
        }
    }

    public final zx9 h0(int i, int i2, boolean z) {
        zx9 zx9Var = new zx9(i, getResourceProvider(), this.i0.getContext());
        if (z) {
            zx9Var.d();
            this.R.add(zx9Var);
        }
        zx9Var.setTag(Integer.valueOf(i2));
        zx9Var.setContentDescription(l0(i2));
        this.j0.add(zx9Var);
        LinearLayout linearLayout = this.i0;
        linearLayout.addView(zx9Var, tzg.t(38, 38, 16, linearLayout.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
        return zx9Var;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean hideKeyboardOnShow() {
        return false;
    }

    public final void i0(Context context, int i, int i2, boolean z) {
        zx9 zx9Var = new zx9(i, getResourceProvider(), context);
        if (z) {
            zx9Var.d();
            this.R.add(zx9Var);
        }
        zx9Var.setTag(Integer.valueOf(i2));
        zx9Var.setContentDescription(n0(i2));
        zx9Var.setOnClickListener(new v0(this, i2, (byte) 24));
        this.p0.add(zx9Var);
        LinearLayout linearLayout = this.m0;
        linearLayout.addView(zx9Var, tzg.t(38, 38, 16, linearLayout.getChildCount() > 0 ? 2 : 0, 0, 0, 0));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        uz9 uz9Var = this.T;
        if (uz9Var == null || !uz9Var.y3.w()) {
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
        ofFloat.addUpdateListener(new nx9(this, (byte) 1));
        this.T0.setInterpolator(d93.h);
        this.T0.setDuration(250L);
        this.T0.start();
    }

    public final void k0() {
        FrameLayout.LayoutParams layoutParams;
        j94 j94Var = this.E0;
        if (j94Var == null || (layoutParams = (FrameLayout.LayoutParams) j94Var.getLayoutParams()) == null) {
            return;
        }
        int round = Math.round((((this.S == null ? o0() : Math.max(o0(), ((r2.getMeasuredHeight() - this.S.getPaddingTop()) - an.M(240.0f)) - this.X0)) - r1) * this.U0) + o0());
        if (layoutParams.height != round) {
            layoutParams.height = round;
            this.E0.setLayoutParams(layoutParams);
        }
    }

    public final void m0() {
        FrameLayout.LayoutParams layoutParams;
        j94 j94Var = this.E0;
        if (j94Var != null && (layoutParams = (FrameLayout.LayoutParams) j94Var.getLayoutParams()) != null) {
            int i = layoutParams.bottomMargin;
            int i2 = this.X0;
            if (i != i2) {
                layoutParams.bottomMargin = i2;
                this.E0.setLayoutParams(layoutParams);
            }
        }
        k0();
        int max = Math.max(Math.max(this.H0, this.X0), this.Y0);
        this.T.setPadding(0, an.M(60.0f), 0, an.M(110.0f) + max);
        uz9 uz9Var = this.T;
        int i3 = this.X0;
        int i4 = this.Y0;
        int i5 = this.H0;
        uz9Var.Z3 = i3;
        uz9Var.a4 = i4;
        uz9Var.b4 = i5;
        this.c0.setTranslationY(-max);
        this.V.setTranslationY(r0 + this.X0);
    }

    public final int o0() {
        Point point = an.q;
        int i = point.x > point.y ? this.J0 : this.I0;
        return i <= 0 ? an.M(200.0f) : i;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        if (i2 == -1) {
            if (i == 21) {
                if (intent == null || intent.getData() == null) {
                    return;
                }
                uz9 uz9Var = this.T;
                Uri data = intent.getData();
                if (data == null) {
                    uz9Var.getClass();
                    return;
                } else {
                    if (uz9Var.getContext() != null) {
                        Utilities.e.b(new wg9(uz9Var, data, (byte) 29));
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
                j94 j94Var = this.E0;
                if (j94Var != null) {
                    j94Var.r(false);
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
        if (an.S1() || this.s == null || this.w == null) {
            return super.onCustomTransitionAnimation(z, runnable);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        wd2 wd2Var = this.s;
        this.y = wd2Var.r;
        byte b = 0;
        wd2Var.e = false;
        wd2Var.invalidate();
        this.w.setAlpha(0.0f);
        this.w.s2.setVisibility(4);
        I0();
        float f = z ? 0.0f : 1.0f;
        this.M = f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
        this.I = true;
        this.S.invalidate();
        ofFloat.addUpdateListener(new nx9(this, b));
        ofFloat.addListener(new ah8((Object) this, (Object) runnable, (byte) 11));
        FrameLayout frameLayout = this.W;
        if (z) {
            Property property = View.ALPHA;
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property, 0.0f, 1.0f);
            FrameLayout frameLayout2 = this.W;
            Property property2 = View.TRANSLATION_Y;
            animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(frameLayout2, (Property<FrameLayout, Float>) property2, -an.M(16.0f), 0.0f), ObjectAnimator.ofFloat(this.d0, (Property<FrameLayout, Float>) property, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.d0, (Property<FrameLayout, Float>) property2, an.M(16.0f), 0.0f), ObjectAnimator.ofFloat(this.T, (Property<uz9, Float>) property, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.U, (Property<View, Float>) property, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.V, (Property<View, Float>) property, 0.0f, 1.0f));
        } else {
            Property property3 = View.ALPHA;
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property3, 0.0f);
            FrameLayout frameLayout3 = this.W;
            Property property4 = View.TRANSLATION_Y;
            animatorSet.playTogether(ofFloat, ofFloat3, ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property4, -an.M(16.0f)), ObjectAnimator.ofFloat(this.d0, (Property<FrameLayout, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.d0, (Property<FrameLayout, Float>) property4, an.M(16.0f), 0.0f), ObjectAnimator.ofFloat(this.T, (Property<uz9, Float>) property3, 1.0f, 0.0f), ObjectAnimator.ofFloat(this.U, (Property<View, Float>) property3, 1.0f, 0.0f), ObjectAnimator.ofFloat(this.V, (Property<View, Float>) property3, 1.0f, 0.0f));
        }
        animatorSet.setDuration(420L);
        animatorSet.setInterpolator(d93.h);
        this.S.post(new zu(animatorSet, (byte) 1));
        return animatorSet;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        e38.f(this.currentAccount).b(this, e38.o5);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        px9 px9Var;
        e38.f(this.currentAccount).n(this, e38.o5);
        if (!this.Z0) {
            A0();
            this.Z0 = true;
        }
        qx9 qx9Var = this.R0;
        if (qx9Var != null) {
            this.R0 = null;
            an.h3(qx9Var);
        }
        vj7 vj7Var = this.S0;
        if (vj7Var != null) {
            vj7Var.g();
            this.S0 = null;
        }
        uz9 uz9Var = this.T;
        if (uz9Var != null) {
            uz9Var.L2();
        }
        r1e r1eVar = this.D0;
        if (r1eVar != null) {
            r1eVar.b();
        }
        super.onFragmentDestroy();
        j94 j94Var = this.E0;
        if (j94Var != null) {
            j94Var.z();
        }
        xx9 xx9Var = this.S;
        if (xx9Var == null || (px9Var = this.L0) == null) {
            return;
        }
        xx9Var.r.remove(px9Var);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.X0 = i4;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.V.getLayoutParams();
        layoutParams.height = an.M(68.0f) + this.X0;
        this.V.setLayoutParams(layoutParams);
        m0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final w9f onInsetsInternal(View view, w9f w9fVar) {
        y66 y66Var;
        t26 f = w9fVar.a.f(3);
        int i = w9fVar.a.f(8).d;
        this.Y0 = i;
        int i2 = i - f.d;
        boolean z = this.K0;
        boolean z2 = i2 > an.M(20.0f);
        this.K0 = z2;
        if (z2 && i2 > an.M(50.0f) && !an.E && !an.S1()) {
            Point point = an.q;
            if (point.x > point.y) {
                this.J0 = i2;
                kq7.f1().edit().putInt("kbd_height_land3", this.J0).commit();
            } else {
                this.I0 = i2;
                kq7.f1().edit().putInt("kbd_height", this.I0).commit();
            }
        }
        if (this.K0 && !z && this.F0 && !this.G0) {
            p0(false);
        }
        if (!this.K0 && z && (y66Var = this.B0) != null) {
            y66Var.v();
            this.B0 = null;
        }
        onInsets(f.a, f.b, f.c, f.d);
        return w9f.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            int i = ord.X5;
            int themedColor = getThemedColor(i);
            int i2 = ord.c6;
            int themedColor2 = getThemedColor(i2);
            int i3 = ord.Je;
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
                view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{getThemedColor(i), ord.q1(0.0f, getThemedColor(i))}));
            }
            View view2 = this.V;
            if (view2 != null) {
                view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{ord.q1(0.0f, getThemedColor(i)), getThemedColor(i)}));
            }
            ImageView imageView = this.X;
            if (imageView != null) {
                imageView.setBackground(new dy9(ord.X(getThemedColor(i), ord.s(getThemedColor(i), getThemedColor(i2)), an.M(22.0f), an.M(22.0f))));
            }
            LinearLayout linearLayout = this.Y;
            if (linearLayout != null) {
                linearLayout.setBackground(new dy9(ord.Z(an.M(22.0f), getThemedColor(i))));
            }
            ImageView imageView2 = this.g0;
            if (imageView2 != null) {
                imageView2.setBackground(new dy9(ord.X(getThemedColor(i), ord.s(getThemedColor(i), getThemedColor(i2)), an.M(22.0f), an.M(22.0f))));
            }
            tj9 tj9Var = this.A0;
            if (tj9Var != null) {
                tj9Var.setBackground(new dy9(ord.Z(an.M(22.0f), getThemedColor(i))));
            }
            LinearLayout linearLayout2 = this.r0;
            if (linearLayout2 != null) {
                linearLayout2.setBackground(new dy9(ord.Z(an.M(22.0f), getThemedColor(i))));
            }
            LinearLayout linearLayout3 = this.s0;
            if (linearLayout3 != null) {
                linearLayout3.setBackground(new dy9(ord.Z(an.M(22.0f), getThemedColor(i))));
            }
            LinearLayout linearLayout4 = this.q0;
            if (linearLayout4 != null) {
                linearLayout4.setBackground(new dy9(ord.Z(an.M(22.0f), getThemedColor(i))));
            }
            jo3 jo3Var = this.C0;
            if (jo3Var != null) {
                jo3Var.setBackground(new dy9(ord.Z(an.M(22.0f), getThemedColor(i3))));
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        uz9 uz9Var;
        int i;
        uz9 uz9Var2;
        super.onTransitionAnimationStart(z, z2);
        if (z && !z2 && (i = this.c) >= 0 && (uz9Var2 = this.T) != null) {
            int i2 = this.d;
            this.d = -1;
            this.c = -1;
            if (uz9Var2.d2(i, i2)) {
                return;
            }
            uz9Var2.post(new sy9(uz9Var2, i, i2, (byte) 0));
            return;
        }
        if (!z || z2) {
            return;
        }
        if ((this.b == null && this.f == null) || (uz9Var = this.T) == null || uz9Var.f3()) {
            return;
        }
        uz9Var.post(new bb2(uz9Var, (byte) 5));
    }

    public final void p0(boolean z) {
        if (this.G0) {
            this.G0 = false;
            j94 j94Var = this.E0;
            if (j94Var != null) {
                j94Var.r(false);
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
        j94 j94Var2 = this.E0;
        if (j94Var2 != null) {
            j94Var2.setTranslationY(0.0f);
            this.E0.setVisibility(8);
        }
        if (this.F0 || this.H0 != 0) {
            this.F0 = false;
            this.H0 = 0;
            m0();
        }
        h22 h22Var = this.f0;
        if (h22Var != null) {
            h22Var.j(f22.e, z);
        }
    }

    public final boolean q0() {
        rx1 rx1Var;
        return this.r == null && (rx1Var = this.N) != null && rx1Var.f8();
    }

    public final boolean r0() {
        if (kq7.w1(this.currentAccount).K4() || mfe.h(this.currentAccount).p()) {
            return false;
        }
        uz9 uz9Var = this.T;
        return z0a.d(uz9Var.w3, uz9Var.x3);
    }

    public final void s0(Context context, View view) {
        y66 y66Var = this.B0;
        if (y66Var != null) {
            y66Var.v();
            this.B0 = null;
        }
        final byte b = 0;
        final byte b2 = 1;
        boolean z = (kq7.w1(this.currentAccount).K4() || mfe.h(this.currentAccount).p()) ? false : true;
        final jn0 V2 = this.T.V2();
        final y66 L = y66.L(this, view);
        L.h0 = true;
        y66 M = L.M();
        M.b(R.drawable.ic_ab_back, qo6.M0(2131753710, null), new sq1(L, (byte) 7), false);
        M.k();
        M.i(V2 != null && (V2.b instanceof TL_iv.pageBlockHeading1), R.drawable.iv_h1, null, qo6.M0(2131753983, null), new Runnable(this) { // from class: ox9
            public final /* synthetic */ ey9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                y66 y66Var2 = L;
                jn0 jn0Var = V2;
                ey9 ey9Var = this.b;
                switch (b3) {
                    case 0:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading1());
                        y66Var2.v();
                        break;
                    case 1:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading2());
                        y66Var2.v();
                        break;
                    case 2:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading3());
                        y66Var2.v();
                        break;
                    case 3:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading4());
                        y66Var2.v();
                        break;
                    case 4:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading5());
                        y66Var2.v();
                        break;
                    default:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading6());
                        y66Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(an.r1("fonts/mw_bold.ttf"));
        final byte b3 = 2;
        M.B().a.setTextSize(1, pxa.S0 + 2);
        M.i(V2 != null && (V2.b instanceof TL_iv.pageBlockHeading2), R.drawable.iv_h2, null, qo6.M0(2131753982, null), new Runnable(this) { // from class: ox9
            public final /* synthetic */ ey9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b2;
                y66 y66Var2 = L;
                jn0 jn0Var = V2;
                ey9 ey9Var = this.b;
                switch (b32) {
                    case 0:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading1());
                        y66Var2.v();
                        break;
                    case 1:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading2());
                        y66Var2.v();
                        break;
                    case 2:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading3());
                        y66Var2.v();
                        break;
                    case 3:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading4());
                        y66Var2.v();
                        break;
                    case 4:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading5());
                        y66Var2.v();
                        break;
                    default:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading6());
                        y66Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(an.r1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, pxa.S0 + 1);
        M.i(V2 != null && (V2.b instanceof TL_iv.pageBlockHeading3), R.drawable.iv_h3, null, qo6.M0(2131753981, null), new Runnable(this) { // from class: ox9
            public final /* synthetic */ ey9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b3;
                y66 y66Var2 = L;
                jn0 jn0Var = V2;
                ey9 ey9Var = this.b;
                switch (b32) {
                    case 0:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading1());
                        y66Var2.v();
                        break;
                    case 1:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading2());
                        y66Var2.v();
                        break;
                    case 2:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading3());
                        y66Var2.v();
                        break;
                    case 3:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading4());
                        y66Var2.v();
                        break;
                    case 4:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading5());
                        y66Var2.v();
                        break;
                    default:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading6());
                        y66Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(an.r1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, pxa.S0);
        final byte b4 = 3;
        M.i(V2 != null && (V2.b instanceof TL_iv.pageBlockHeading4), R.drawable.iv_h4, null, qo6.M0(2131753980, null), new Runnable(this) { // from class: ox9
            public final /* synthetic */ ey9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b4;
                y66 y66Var2 = L;
                jn0 jn0Var = V2;
                ey9 ey9Var = this.b;
                switch (b32) {
                    case 0:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading1());
                        y66Var2.v();
                        break;
                    case 1:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading2());
                        y66Var2.v();
                        break;
                    case 2:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading3());
                        y66Var2.v();
                        break;
                    case 3:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading4());
                        y66Var2.v();
                        break;
                    case 4:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading5());
                        y66Var2.v();
                        break;
                    default:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading6());
                        y66Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(an.r1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, pxa.S0 - 1);
        final byte b5 = 4;
        M.i(V2 != null && (V2.b instanceof TL_iv.pageBlockHeading5), R.drawable.iv_h5, null, qo6.M0(2131753979, null), new Runnable(this) { // from class: ox9
            public final /* synthetic */ ey9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b5;
                y66 y66Var2 = L;
                jn0 jn0Var = V2;
                ey9 ey9Var = this.b;
                switch (b32) {
                    case 0:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading1());
                        y66Var2.v();
                        break;
                    case 1:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading2());
                        y66Var2.v();
                        break;
                    case 2:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading3());
                        y66Var2.v();
                        break;
                    case 3:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading4());
                        y66Var2.v();
                        break;
                    case 4:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading5());
                        y66Var2.v();
                        break;
                    default:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading6());
                        y66Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(an.r1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, pxa.S0 - 2);
        final byte b6 = 5;
        M.i(V2 != null && (V2.b instanceof TL_iv.pageBlockHeading6), R.drawable.iv_h6, null, qo6.M0(2131753978, null), new Runnable(this) { // from class: ox9
            public final /* synthetic */ ey9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b6;
                y66 y66Var2 = L;
                jn0 jn0Var = V2;
                ey9 ey9Var = this.b;
                switch (b32) {
                    case 0:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading1());
                        y66Var2.v();
                        break;
                    case 1:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading2());
                        y66Var2.v();
                        break;
                    case 2:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading3());
                        y66Var2.v();
                        break;
                    case 3:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading4());
                        y66Var2.v();
                        break;
                    case 4:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading5());
                        y66Var2.v();
                        break;
                    default:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading6());
                        y66Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(an.r1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, pxa.S0 - 3);
        boolean z2 = V2 != null && uz9.H3(V2.b);
        cy9 cy9Var = new cy9(context, R.drawable.iv_h);
        cy9Var.a(z);
        int i = ord.A8;
        cy9Var.d = i;
        L.i(z2, 0, cy9Var, qo6.M0(2131753984, null), new s30(L, M, (byte) 10));
        L.B().a.setTypeface(an.o());
        L.B().setPadding(an.M(qo6.a0 ? 18.0f : 9.0f), 0, an.M(qo6.a0 ? 9.0f : 18.0f), 0);
        L.i(V2 != null && (V2.b instanceof TL_iv.pageBlockParagraph), R.drawable.iv_text2, null, qo6.M0(2131753941, null), new jx9(this, V2, b5));
        L.i(V2 != null && (V2.b instanceof TL_iv.pageBlockBlockquote), R.drawable.iv_quote, null, qo6.M0(2131753949, null), new jx9(this, V2, (byte) 5));
        boolean z3 = V2 != null && (V2.b instanceof TL_iv.pageBlockPullquote);
        cy9 cy9Var2 = new cy9(context, R.drawable.iv_pullquote);
        cy9Var2.a(z);
        cy9Var2.d = i;
        L.i(z3, 0, cy9Var2, qo6.M0(2131753950, null), new jx9(this, V2, b2));
        L.B().setPadding(an.M(qo6.a0 ? 18.0f : 9.0f), 0, an.M(qo6.a0 ? 9.0f : 18.0f), 0);
        L.i(V2 != null && (V2.b instanceof TL_iv.pageBlockPreformatted), R.drawable.iv_code, null, qo6.M0(2131754008, null), new jx9(this, V2, b3));
        boolean z4 = V2 != null && (V2.b instanceof TL_iv.pageBlockFooter);
        cy9 cy9Var3 = new cy9(context, R.drawable.iv_footer);
        cy9Var3.a(z);
        cy9Var3.d = i;
        L.i(z4, 0, cy9Var3, qo6.M0(2131753985, null), new jx9(this, V2, b4));
        L.B().setPadding(an.M(qo6.a0 ? 18.0f : 9.0f), 0, an.M(qo6.a0 ? 9.0f : 18.0f), 0);
        L.c0();
        this.B0 = L;
    }

    public final void t0() {
        iz9 iz9Var = this.T.y3;
        if (iz9Var != null && iz9Var.w()) {
            w0();
        } else {
            new cw9(this.currentAccount, getResourceProvider(), new rx9(this, (byte) 0), getParentActivity()).show();
        }
    }

    public final void u0(vh7 vh7Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, long j, vh7 vh7Var2, vh7 vh7Var3, gx1 gx1Var, boolean z, int i, int i2, hna hnaVar, long j2) {
        int i3 = this.currentAccount;
        if (vh7Var == null) {
            wpa.Q(k5.a(i3), arrayList, arrayList2, arrayList3, arrayList4, j, vh7Var2, vh7Var3, gx1Var, z, i, i2, hnaVar, 0L, j2, 0L);
            return;
        }
        k5 a = k5.a(i3);
        rx1 rx1Var = this.N;
        jv3 jv3Var = wpa.M;
        if (arrayList.isEmpty()) {
            return;
        }
        r7c r7cVar = new r7c();
        int i4 = 0;
        r7cVar.rtl = false;
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList.get(i5);
            i5++;
            TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) obj;
            if (pageBlock != null) {
                r7cVar.blocks.add(pageBlock);
            }
        }
        if (r7cVar.blocks.isEmpty()) {
            return;
        }
        if (!arrayList2.isEmpty()) {
            r7cVar.photos.addAll(arrayList2);
        }
        if (!arrayList3.isEmpty()) {
            r7cVar.documents.addAll(arrayList3);
        }
        IdentityHashMap identityHashMap = new IdentityHashMap();
        ArrayList<TL_iv.PageBlock> arrayList5 = r7cVar.blocks;
        int size2 = arrayList5.size();
        while (i4 < size2) {
            TL_iv.PageBlock pageBlock2 = arrayList5.get(i4);
            i4++;
            wpa.j(pageBlock2, identityHashMap);
        }
        wpa.B(a.a).u(vh7Var, r7cVar, arrayList4, rx1Var, false);
    }

    public final /* synthetic */ void v0() {
        if (mfe.h(this.currentAccount).p()) {
            return;
        }
        showDialog(new w19((e) this, 43, true));
    }

    public final void w0() {
        lz9 l2 = this.T.l2();
        if (l2 != null) {
            r7c a = l2.a();
            if (a.blocks.isEmpty()) {
                return;
            }
            a1 a1Var = new a1(getParentActivity(), getResourceProvider());
            a1Var.k1(a);
            a1Var.e2 = new yi2(l2, (byte) 20);
            a1Var.show();
        }
    }

    public final boolean x0(View view) {
        rx1 rx1Var = this.N;
        if (rx1Var != null && this.r == null && !rx1Var.f8() && this.T.p3() && !this.T.r3()) {
            if (!this.T.R3()) {
                O0();
                return false;
            }
            ArrayList<TL_iv.PageBlock> e3 = this.T.e3();
            if (!e3.isEmpty()) {
                vj7 vj7Var = this.S0;
                if (vj7Var != null) {
                    vj7Var.f(false);
                    this.S0 = null;
                }
                vj7 vj7Var2 = new vj7(getParentActivity(), getResourceProvider());
                this.S0 = vj7Var2;
                byte b = 5;
                vj7Var2.setOnDismissListener(new ar8(this, b));
                long a = this.N.a();
                vh7 vh7Var = this.N.K5;
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.id = 0;
                tL_message.out = true;
                tL_message.peer_id = kq7.w1(this.currentAccount).C1(a);
                tL_message.from_id = kq7.w1(this.currentAccount).C1(mfe.h(this.currentAccount).e());
                tL_message.flags2 |= TLObject.FLAG_13;
                r7c r7cVar = new r7c();
                tL_message.rich_message = r7cVar;
                r7cVar.blocks = e3;
                r7cVar.photos = this.T.G2();
                tL_message.rich_message.documents = this.T.D2();
                if (vh7Var != null && !vh7Var.p) {
                    TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                    tL_messageReplyHeader.flags |= 16;
                    tL_messageReplyHeader.reply_to_msg_id = vh7Var.i1();
                    tL_message.reply_to = tL_messageReplyHeader;
                }
                vh7 vh7Var2 = new vh7(this.currentAccount, tL_message, false, false);
                if (vh7Var != null && !vh7Var.p) {
                    vh7Var2.C = vh7Var;
                }
                vh7Var2.B0 = true;
                vh7Var2.c3 = Boolean.TRUE;
                vh7Var2.o0(null);
                vh7Var2.w1 = true;
                this.S0.r(qz6.s(vh7Var2));
                this.C0.setScaleX(1.0f);
                this.C0.setScaleY(1.0f);
                z12 s = this.S0.s(this.C0, true, new kx9(this, (byte) 10));
                if (s != null) {
                    s.setBackground(new dy9(ord.Z(an.M(22.0f), getThemedColor(ord.xi))));
                    vj7 vj7Var3 = this.S0;
                    int M = an.M(44.0f);
                    vj7Var3.s0 = true;
                    vj7Var3.b0 = M;
                }
                y66 K = y66.K(this, this.C0);
                boolean D = zfe.D(this.N.j());
                if (this.N.T4()) {
                    K.b(R.drawable.msg_calendar2, qo6.M0(D ? 2131745070 : 2131745421, null), new hv((Object) this, a, (byte) 29), false);
                    if (!D && a > 0) {
                        K.b(R.drawable.msg_online, qo6.M0(2131745142, null), new lx9(this, b), false);
                    }
                }
                if (!D) {
                    K.b(R.drawable.input_notify_off, qo6.M0(2131745139, null), new lx9(this, (byte) 6), false);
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
        uz9 uz9Var = this.T;
        uz9Var.n4 = uz9Var.V2();
        t42 t42Var = new t42(getParentActivity(), this, false, false, true, getResourceProvider());
        t42Var.g3 = new ux9(this, t42Var);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = t42Var.s1;
        chatAttachAlertPhotoLayout.setIncludeVideosInGallery(true);
        chatAttachAlertPhotoLayout.getClass();
        ChatAttachAlertPhotoLayout.D0();
        t42Var.X0(1, true);
        t42Var.Z(i);
        t42Var.y4 = new tx9(this, t42Var);
        t42Var.c1 = new tx9(this, t42Var);
        t42Var.b1 = new vx9(this, t42Var);
        t42Var.v0();
        if (i2 != 0) {
            t42Var.I0(i2);
        }
        t42Var.u(true, false);
        t42Var.show();
    }

    public ey9(Editable editable) {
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
        this.Q0 = new lx9(this, (byte) 0);
        this.a = editable;
    }

    public ey9(String str) {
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
        this.Q0 = new lx9(this, (byte) 0);
        this.f = str;
    }
}

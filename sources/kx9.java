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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class kx9 extends e implements r28 {
    public yi9 A0;
    public d76 B0;
    public oo3 C0;
    public ehc D0;
    public n94 E0;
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
    public ww9 L0;
    public float M;
    public int M0;
    public wx1 N;
    public boolean N0;
    public Runnable O;
    public int O0;
    public Runnable P;
    public boolean P0;
    public boolean Q;
    public final Runnable Q0;
    public final ArrayList R;
    public xw9 R0;
    public ex9 S;
    public qj7 S0;
    public az9 T;
    public ValueAnimator T0;
    public View U;
    public float U0;
    public View V;
    public pw9 V0;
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
    public final TL_iv.RichMessage b;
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
    public m22 f0;
    public ImageView g0;
    public CharSequence h;
    public mh4 h0;
    public LinearLayout i0;
    public final ArrayList j0;
    public ImageView k0;
    public r7c l0;
    public LinearLayout m0;
    public CharSequence n;
    public fx9 n0;
    public int o0;
    public final ArrayList p0;
    public LinearLayout q0;
    public qh7 r;
    public LinearLayout r0;
    public de2 s;
    public LinearLayout s0;
    public gx9 t0;
    public gx9 u0;
    public gx9 v0;
    public ju1 w;
    public gx9 w0;
    public final Rect x;
    public gx9 x0;
    public ho0 y;
    public gx9 y0;
    public FrameLayout z0;

    public kx9(Editable editable) {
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
        this.Q0 = new sw9(this, (byte) 0);
        this.a = editable;
    }

    public static String k0(int i) {
        if (i == 1) {
            return uo6.M0(2131754849, null);
        }
        if (i == 2) {
            return uo6.M0(2131754855, null);
        }
        if (i == 4) {
            return uo6.M0(2131754850, null);
        }
        if (i == 7) {
            return uo6.M0(2131754859, null);
        }
        if (i != 9) {
            return null;
        }
        return uo6.M0(2131754864, null);
    }

    public static String m0(int i) {
        if (i == 1) {
            return uo6.M0(2131753626, null);
        }
        if (i == 2) {
            return uo6.M0(2131748729, null);
        }
        if (i == 16) {
            return uo6.M0(2131743338, null);
        }
        if (i == 8) {
            return uo6.M0(2131743886, null);
        }
        if (i == 256) {
            return uo6.M0(2131744715, null);
        }
        if (i == 4) {
            return uo6.M0(2131747984, null);
        }
        if (i == 65536) {
            return uo6.M0(2131748945, null);
        }
        if (i == 16384) {
            return uo6.M0(2131743874, null);
        }
        if (i == 32768) {
            return uo6.M0(2131743776, null);
        }
        return null;
    }

    public static void z0(z6c z6cVar, Context context, Runnable runnable, Runnable runnable2) {
        h01 h = hd9.h(1, z6cVar, context, false);
        LinearLayout j = hd9.j(context, 1);
        h.Q = j;
        ImageView l = pl4.l(context, R.drawable.large_article);
        l.setScaleType(ImageView.ScaleType.CENTER);
        int M = cn.M(80.0f);
        int i = d7c.xi;
        ShapeDrawable I = d7c.I(M, d7c.u0(i, z6cVar));
        b8c M2 = f8c.M(i);
        l.setBackground(I);
        f8c.j(l, I, M2, null, z6cVar);
        j.addView(l, eff.t(80, 80, 1, 0, 18, 0, 0));
        TextView textView = new TextView(context);
        textView.setText(uo6.M0(2131753994, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(cn.o());
        textView.setGravity(17);
        int i2 = d7c.A6;
        f8c.X(textView, i2, z6cVar);
        TextView l2 = hd9.l(j, textView, eff.t(-1, -2, 49, 25, 16, 25, 0), context);
        l2.setText(cn.W2(uo6.M0(2131753995, null)));
        l2.setTextSize(1, 14.0f);
        l2.setGravity(17);
        f8c.X(l2, i2, z6cVar);
        j.addView(l2, eff.t(-1, -2, 49, 25, 11, 25, 0));
        d81 g = bxb.g(24, z6cVar, context, true);
        g.setText(uo6.M0(2131753996, null));
        j.addView(g, eff.t(-1, 48, 49, 14, 31, 14, 0));
        d81 g2 = bxb.g(24, z6cVar, context, false);
        g2.setText(uo6.M0(2131753997, null));
        j.addView(g2, eff.t(-1, 48, 49, 14, 2, 14, 6));
        h.show();
        g.setOnClickListener(new tw9(h, runnable2, (byte) 0));
        g2.setOnClickListener(new tw9(h, runnable, (byte) 1));
    }

    public final boolean A0() {
        Runnable runnable;
        if (this.N == null || this.r != null || !this.T.v2()) {
            return false;
        }
        TL_iv.RichMessage n2 = this.Q ? null : this.T.n2();
        if (n2 == null && (runnable = this.P) != null) {
            runnable.run();
        }
        ju1 ju1Var = this.N.e0;
        if (n2 != null && !this.Q) {
            az9 az9Var = this.T;
            if (az9Var.p3() && !f0a.d(az9Var.w3, az9Var.x3) && ju1Var != null) {
                SpannableStringBuilder g = f0a.g(this.T.w3);
                wx1 wx1Var = ju1Var.H3;
                if (ju1Var.I0 == null) {
                    return true;
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(g);
                s24.m(spannableStringBuilder, ju1Var.I0.getPaint().getFontMetricsInt(), false, null, 0);
                co[] coVarArr = (co[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), co.class);
                if (coVarArr != null) {
                    for (co coVar : coVarArr) {
                        coVar.applyFontMetrics(ju1Var.I0.getPaint().getFontMetricsInt(), rn.f());
                    }
                }
                li9.c(spannableStringBuilder);
                if (wx1Var != null) {
                    CharSequence[] charSequenceArr = {new SpannableStringBuilder(spannableStringBuilder)};
                    i57.e0(ju1Var.U).V1(wx1Var.a(), wx1Var.T5(wx1Var.J5), charSequenceArr[0], i57.e0(ju1Var.U).Z(charSequenceArr, true, false), null, null, null, 0L, false, false, null);
                }
                ju1Var.setRichDraftPreview(null);
                if (ju1Var.I0.getText() != null) {
                    ju1Var.I0.getText().clear();
                }
                ju1Var.setFieldText(spannableStringBuilder);
                return true;
            }
        }
        i57 mediaDataController = getMediaDataController();
        long a = this.N.a();
        wx1 wx1Var2 = this.N;
        mediaDataController.V1(a, wx1Var2.T5(wx1Var2.J5), "", null, null, null, null, 0L, false, false, n2);
        TL_iv.RichMessage richMessage = n2;
        if (ju1Var == null) {
            return true;
        }
        ju1Var.setRichDraftPreview(richMessage);
        return true;
    }

    public final pw9 B0() {
        pw9 focusedEditTextOrNull = this.T.getFocusedEditTextOrNull();
        if (focusedEditTextOrNull == null) {
            pw9 pw9Var = this.V0;
            return pw9Var != null ? pw9Var : this.T.U2();
        }
        this.V0 = focusedEditTextOrNull;
        this.W0 = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
        return focusedEditTextOrNull;
    }

    public final int C0(pw9 pw9Var) {
        return (pw9Var != this.V0 || this.T.getFocusedEditTextOrNull() == pw9Var) ? Math.max(0, pw9Var.getSelectionEnd()) : Math.min(this.W0, pw9Var.length());
    }

    public final void D0() {
        byte b = 0;
        if (!q0()) {
            if (p0()) {
                el.I(getParentActivity(), this.N.a(), new ap8(this, (byte) 12), getResourceProvider());
                return;
            } else {
                E0(0, 0, true);
                return;
            }
        }
        Activity parentActivity = getParentActivity();
        az9 az9Var = this.T;
        Objects.requireNonNull(az9Var);
        z0(getResourceProvider(), parentActivity, new gb2(az9Var, b), new sw9(this, (byte) 4));
    }

    /* JADX WARN: Type inference failed for: r0v19, types: [xw9] */
    public final void E0(final int i, final int i2, final boolean z) {
        ju1 ju1Var;
        y12 y12Var;
        if (q0()) {
            Activity parentActivity = getParentActivity();
            az9 az9Var = this.T;
            Objects.requireNonNull(az9Var);
            z0(getResourceProvider(), parentActivity, new gb2(az9Var, (byte) 0), new sw9(this, (byte) 4));
            return;
        }
        if (this.N == null || !this.T.p3() || this.T.r3()) {
            return;
        }
        if (!this.T.R3()) {
            O0();
            return;
        }
        if (!cq7.w1(this.currentAccount).J4()) {
            ju1 ju1Var2 = this.N.e0;
            if (ju1Var2 != null) {
                this.Q = true;
                Runnable runnable = this.O;
                if (runnable != null) {
                    runnable.run();
                }
                ju1Var2.J1(f0a.g(this.T.w3), z, i, i2);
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
        final ArrayList a = e0a.a(this.currentAccount, e3);
        final long a2 = this.N.a();
        wx1 wx1Var = this.N;
        final qh7 qh7Var = wx1Var.J5;
        final qh7 qh7Var2 = wx1Var.q4;
        final lx1 lx1Var = wx1Var.H5;
        final long q7 = wx1Var.q7();
        final pma e7 = this.N.e7();
        final qh7 qh7Var3 = this.r;
        ?? r0 = new Runnable() { // from class: xw9
            @Override // java.lang.Runnable
            public final void run() {
                kx9.this.t0(qh7Var3, e3, G2, D2, a, a2, qh7Var, qh7Var2, lx1Var, z, i, i2, e7, q7);
            }
        };
        Runnable runnable2 = this.O;
        if (runnable2 != null) {
            runnable2.run();
        }
        if (qh7Var3 == null && (ju1Var = this.N.e0) != null && (y12Var = ju1Var.R3) != null) {
            y12Var.p(null, z, i, i2, 0L);
        }
        if (i == 0 || qh7Var3 != null) {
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
            gx9 gx9Var = (gx9) obj;
            if (((Integer) gx9Var.getTag()).intValue() == 1) {
                gx9Var.setEnabled(z);
            }
        }
    }

    public final void G0(boolean z, boolean z2) {
        gx9 gx9Var = this.u0;
        if (gx9Var != null) {
            gx9Var.setEnabled(z);
        }
        gx9 gx9Var2 = this.v0;
        if (gx9Var2 != null) {
            gx9Var2.setEnabled(z2);
        }
        gx9 gx9Var3 = this.w0;
        if (gx9Var3 != null) {
            gx9Var3.setEnabled(z);
        }
        gx9 gx9Var4 = this.x0;
        if (gx9Var4 != null) {
            gx9Var4.setEnabled(z);
        }
    }

    public final void H0(boolean z, boolean z2) {
        if (this.N0 == z && z2) {
            return;
        }
        this.N0 = z;
        float f = z ? 1.15f : 1.0f;
        yi9 yi9Var = this.A0;
        if (z2) {
            yi9Var.animate().scaleX(f).scaleY(f).setDuration(180L).setInterpolator(k93.h).start();
        } else {
            yi9Var.animate().cancel();
            this.A0.setScaleX(f);
            this.A0.setScaleY(f);
        }
        f8c.s(this.A0, z ? d7c.k7 : d7c.A6, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        vi9 animatedDrawable = this.A0.getAnimatedDrawable();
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
        this.L[0] = (int) (r0[0] - (this.w.I0.getX() - cn.M(16.0f)));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void J0() {
        mn0 V2;
        int i;
        int size;
        int i2;
        f5c textSelectionHelper = this.T.getTextSelectionHelper();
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
                                gx9 gx9Var = (gx9) obj;
                                int intValue = ((Integer) gx9Var.getTag()).intValue();
                                gx9Var.setSelected(i == intValue);
                                if (i == intValue) {
                                    gx9Var.setEnabled(true);
                                    if (V2 == null) {
                                        gx9Var.a();
                                    } else if (i == 1) {
                                        TL_iv.PageBlock pageBlock2 = V2.b;
                                        if (pageBlock2 instanceof TL_iv.pageBlockHeading1) {
                                            gx9Var.e(R.drawable.iv_h1);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockHeading2) {
                                            gx9Var.e(R.drawable.iv_h2);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockHeading3) {
                                            gx9Var.e(R.drawable.iv_h3);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockHeading4) {
                                            gx9Var.e(R.drawable.iv_h4);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockHeading5) {
                                            gx9Var.e(R.drawable.iv_h5);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockHeading6) {
                                            gx9Var.e(R.drawable.iv_h6);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockPreformatted) {
                                            gx9Var.e(R.drawable.iv_code);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockBlockquote) {
                                            gx9Var.e(R.drawable.iv_quote);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockPullquote) {
                                            gx9Var.e(R.drawable.iv_pullquote);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockFooter) {
                                            gx9Var.e(R.drawable.iv_footer);
                                        } else {
                                            gx9Var.a();
                                        }
                                    } else if (i == 2) {
                                        if (V2.a()) {
                                            gx9Var.e(R.drawable.iv_todo);
                                        } else if (V2.c()) {
                                            gx9Var.e(R.drawable.iv_ordered_list);
                                        } else {
                                            gx9Var.a();
                                        }
                                    } else if (i == 8) {
                                        gx9Var.e(R.drawable.iv_details);
                                    } else {
                                        gx9Var.a();
                                    }
                                } else {
                                    gx9Var.setEnabled(i != 4);
                                    gx9Var.a();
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
            ViewPropertyAnimator duration = this.e0.animate().alpha(this.O0 == 0 ? 1.0f : 0.0f).scaleX(this.O0 == 0 ? 1.0f : 0.8f).scaleY(this.O0 == 0 ? 1.0f : 0.8f).translationY(this.O0 == 0 ? 0.0f : cn.M(30.0f)).setDuration(420L);
            k93 k93Var = k93.h;
            duration.setInterpolator(k93Var).withEndAction(new sw9(this, (byte) 1)).start();
            this.l0.setVisibility(0);
            this.l0.animate().alpha(this.O0 == 1 ? 1.0f : 0.0f).scaleX(this.O0 == 1 ? 1.0f : 0.8f).scaleY(this.O0 == 1 ? 1.0f : 0.8f).translationY(this.O0 == 1 ? 0.0f : cn.M(30.0f)).setDuration(420L).setInterpolator(k93Var).withEndAction(new sw9(this, (byte) 2)).start();
            this.z0.setVisibility(0);
            this.z0.animate().alpha(this.O0 == 2 ? 1.0f : 0.0f).scaleX(this.O0 == 2 ? 1.0f : 0.8f).scaleY(this.O0 == 2 ? 1.0f : 0.8f).setDuration(420L).setInterpolator(k93Var).withEndAction(new sw9(this, (byte) 3)).start();
            return;
        }
        linearLayout.setVisibility(i == 0 ? 0 : 8);
        this.e0.setAlpha(i == 0 ? 1.0f : 0.0f);
        this.e0.setScaleX(i == 0 ? 1.0f : 0.8f);
        this.e0.setScaleY(i == 0 ? 1.0f : 0.8f);
        this.e0.setTranslationY(i == 0 ? 0.0f : cn.M(30.0f));
        this.l0.setVisibility(i == 1 ? 0 : 8);
        this.l0.setAlpha(i == 1 ? 1.0f : 0.0f);
        this.l0.setScaleX(i == 1 ? 1.0f : 0.8f);
        this.l0.setScaleY(i == 1 ? 1.0f : 0.8f);
        this.l0.setTranslationY(i == 1 ? 0.0f : cn.M(30.0f));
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
        f5c textSelectionHelper = this.T.getTextSelectionHelper();
        ArrayList arrayList = this.p0;
        if (arrayList.isEmpty() || textSelectionHelper == null || !textSelectionHelper.w()) {
            return;
        }
        gx9 gx9Var = this.y0;
        boolean z3 = false;
        if (gx9Var != null) {
            az9 az9Var = this.T;
            int[] M4 = az9Var.M4();
            gx9Var.setSelected(M4 != null && az9Var.M3(M4[0], M4[1]));
        }
        boolean Q3 = this.T.Q3();
        az9 az9Var2 = this.T;
        if (Q3) {
            f5c textSelectionHelper2 = az9Var2.getTextSelectionHelper();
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
                gx9 gx9Var2 = (gx9) obj;
                gx9Var2.setSelected(this.T.P3(((Integer) gx9Var2.getTag()).intValue(), i, i2, i4, i3, i5));
            }
            boolean z4 = i2 == i3;
            pw9 Z4 = z4 ? this.T.Z4(i, i2) : null;
            int max3 = Math.max(0, Math.min(i4, i5));
            int max4 = Z4 == null ? 0 : Math.max(0, Math.min(Math.max(i4, i5), Z4.length()));
            gx9 gx9Var3 = this.u0;
            if (gx9Var3 != null) {
                gx9Var3.setSelected(Z4 != null && max3 < max4 && x2a.h(Z4.getText(), max3, max4));
            }
            gx9 gx9Var4 = this.w0;
            if (gx9Var4 != null) {
                if (Z4 != null && max3 < max4 && x2a.g(Z4.getText(), max3, max4)) {
                    z3 = true;
                }
                gx9Var4.setSelected(z3);
            }
            F0(true);
            G0(z4, this.T.p2());
            return;
        }
        if (az9Var2.B3()) {
            f5c textSelectionHelper3 = this.T.getTextSelectionHelper();
            pw9 x2 = this.T.x2(textSelectionHelper3.p0);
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
                gx9 gx9Var5 = (gx9) obj2;
                gx9Var5.setSelected((x2 == null || max >= max2 || (x2.c(max, max2) & ((Integer) gx9Var5.getTag()).intValue()) == 0) ? false : true);
            }
            gx9 gx9Var6 = this.u0;
            if (gx9Var6 != null) {
                gx9Var6.setSelected(x2 != null && max < max2 && x2a.h(x2.getText(), max, max2));
            }
            gx9 gx9Var7 = this.w0;
            if (gx9Var7 != null) {
                if (x2 != null && max < max2 && x2a.g(x2.getText(), max, max2)) {
                    z3 = true;
                }
                gx9Var7.setSelected(z3);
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
            gx9 gx9Var8 = (gx9) arrayList.get(i14);
            gx9Var8.setSelected(z5 && this.T.O3(((Integer) gx9Var8.getTag()).intValue(), i10, i12, i11, i13));
            i14 = i15;
        }
        F0(!this.T.N3());
        gx9 gx9Var9 = this.u0;
        if (gx9Var9 != null) {
            if (z5) {
                Editable S4 = this.T.S4(i10, i12, i11, i13);
                if (S4 == null ? false : x2a.h(S4, Math.max(0, Math.min(i12, i13)), Math.max(i12, i13))) {
                    z2 = true;
                    gx9Var9.setSelected(z2);
                }
            }
            z2 = false;
            gx9Var9.setSelected(z2);
        }
        gx9 gx9Var10 = this.w0;
        if (gx9Var10 != null) {
            if (z5) {
                Editable S42 = this.T.S4(i10, i12, i11, i13);
                if (S42 == null ? false : x2a.g(S42, Math.max(0, Math.min(i12, i13)), Math.max(i12, i13))) {
                    z = true;
                    gx9Var10.setSelected(z);
                }
            }
            z = false;
            gx9Var10.setSelected(z);
        }
        if (z5 && i10 == i11) {
            z3 = true;
        }
        G0(z3, this.T.p2());
    }

    public final void M0() {
        boolean v2 = this.T.v2();
        ox9 ox9Var = this.T.U3;
        boolean z = (ox9Var == null || ox9Var.c.isEmpty()) ? false : true;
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
        boolean z = (cq7.w1(this.currentAccount).J4() || yuc.h(this.currentAccount).p()) ? false : true;
        ArrayList arrayList = this.R;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((gx9) obj).setPremiumLocked(z);
        }
    }

    public final void O0() {
        if (this.C0 == null) {
            return;
        }
        boolean R3 = this.T.R3();
        this.C0.setEnabled(R3);
        k09.t(this.C0.animate(), R3 ? 1.0f : 0.5f, 150L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 0;
        this.actionBar.setCastShadows(false);
        this.actionBar.setAddToContainer(false);
        ArrayList arrayList = this.R;
        arrayList.clear();
        this.S = new ex9(this, context);
        byte b2 = 1;
        setHasOwnBackground(true);
        this.S.setFocusable(true);
        this.S.setFocusableInTouchMode(true);
        if (Build.VERSION.SDK_INT >= 26) {
            this.S.setDefaultFocusHighlightEnabled(false);
        }
        this.I0 = cq7.f1().getInt("kbd_height", cn.M(200.0f));
        this.J0 = cq7.f1().getInt("kbd_height_land3", cn.M(200.0f));
        ww9 ww9Var = new ww9();
        this.L0 = ww9Var;
        this.S.r.add(ww9Var);
        az9 az9Var = new az9(context, this.currentAccount, getResourceProvider(), new ef9(this, (byte) 6));
        this.T = az9Var;
        az9Var.setFileRefParentObject(this.r);
        this.S.addView(this.T, eff.e(-1, -1, v28.D1));
        this.S.addView(this.T.getOverlayView(), eff.c(-1.0f, -1));
        TL_iv.RichMessage richMessage = this.b;
        if (richMessage != null) {
            az9 az9Var2 = this.T;
            ArrayList arrayList2 = az9Var2.w3;
            az9Var2.v3 = richMessage;
            az9.b3(arrayList2, richMessage.blocks, az9Var2.x3);
            az9Var2.b4();
            for (int i = 0; i < arrayList2.size(); i++) {
                az9Var2.F4((mn0) arrayList2.get(i));
            }
            az9Var2.j3.O(false);
        } else {
            String str = this.f;
            if (str != null) {
                az9 az9Var3 = this.T;
                CharSequence charSequence = this.h;
                CharSequence charSequence2 = this.n;
                HashMap hashMap = az9Var3.x3;
                ArrayList arrayList3 = az9Var3.w3;
                if (!TextUtils.isEmpty(charSequence)) {
                    az9.b3(arrayList3, f0a.b(charSequence), hashMap);
                }
                arrayList3.addAll(az9Var3.G4(hz9.z(str, hashMap)));
                if (!TextUtils.isEmpty(charSequence2)) {
                    az9.b3(arrayList3, f0a.b(charSequence2), hashMap);
                }
                az9Var3.b4();
                az9Var3.j3.O(false);
            } else {
                Editable editable = this.a;
                if (editable != null) {
                    this.T.setInitialText(editable);
                }
            }
        }
        ox9 ox9Var = this.T.U3;
        if (ox9Var != null) {
            ox9Var.j();
        }
        View view = new View(context);
        this.U = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i2 = d7c.X5;
        view.setBackground(new GradientDrawable(orientation, new int[]{getThemedColor(i2), d7c.q1(0.0f, getThemedColor(i2))}));
        this.S.addView(this.U, eff.e(-1, 68, 55));
        View view2 = new View(context);
        this.V = view2;
        view2.setBackground(new GradientDrawable(orientation, new int[]{d7c.q1(0.0f, getThemedColor(i2)), getThemedColor(i2)}));
        this.S.addView(this.V, eff.e(-1, 68, 87));
        FrameLayout frameLayout = new FrameLayout(context);
        this.W = frameLayout;
        frameLayout.setClipChildren(false);
        this.W.setClipToPadding(false);
        this.S.addView(this.W, eff.e(-1, 68, 55));
        ImageView imageView = new ImageView(context);
        this.X = imageView;
        imageView.setImageResource(R.drawable.ic_ab_back);
        ImageView imageView2 = this.X;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        ImageView imageView3 = this.X;
        int themedColor = getThemedColor(i2);
        int themedColor2 = getThemedColor(i2);
        int i3 = d7c.c6;
        imageView3.setBackground(new jx9(d7c.X(themedColor, d7c.s(themedColor2, getThemedColor(i3)), cn.M(22.0f), cn.M(22.0f))));
        ImageView imageView4 = this.X;
        int i4 = d7c.A6;
        z6c resourceProvider = getResourceProvider();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        f8c.s(imageView4, i4, resourceProvider, mode);
        slf.a(this.X);
        this.X.setContentDescription(uo6.M0(2131754874, null));
        this.X.setOnClickListener(new rw9(this, (byte) 2));
        this.W.addView(this.X, eff.d(44, 44.0f, 51, 8.0f, 8.0f, 8.0f, 8.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.Y = linearLayout;
        linearLayout.setOrientation(0);
        this.Y.setBackground(new jx9(d7c.Z(cn.M(22.0f), getThemedColor(i2))));
        this.W.addView(this.Y, eff.d(82, 44.0f, 53, 8.0f, 8.0f, 8.0f, 8.0f));
        ImageView imageView5 = new ImageView(context);
        this.Z = imageView5;
        imageView5.setImageResource(R.drawable.iv_undo);
        this.Z.setScaleType(scaleType);
        f8c.R(this.Z, d7c.d0(getThemedColor(i3), 1, -1), null, f8c.M(i3), getResourceProvider());
        f8c.s(this.Z, i4, getResourceProvider(), mode);
        slf.a(this.Z);
        this.Z.setContentDescription(uo6.M0(2131743336, null));
        this.Z.setOnClickListener(new rw9(this, (byte) 3));
        this.Y.addView(this.Z, eff.r(41, 41, 16));
        ImageView imageView6 = new ImageView(context);
        this.a0 = imageView6;
        imageView6.setImageResource(R.drawable.iv_redo);
        this.a0.setScaleType(scaleType);
        f8c.R(this.a0, d7c.d0(getThemedColor(i3), 1, -1), null, f8c.M(i3), getResourceProvider());
        f8c.s(this.a0, i4, getResourceProvider(), mode);
        slf.a(this.a0);
        this.a0.setContentDescription(uo6.M0(2131745906, null));
        this.a0.setOnClickListener(new rw9(this, (byte) 4));
        this.Y.addView(this.a0, eff.r(41, 41, 16));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.c0 = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.c0.setClipToPadding(false);
        this.S.addView(this.c0, eff.e(-1, v28.p2, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.d0 = frameLayout3;
        frameLayout3.setClipChildren(false);
        this.d0.setClipToPadding(false);
        this.c0.addView(this.d0, eff.e(-1, v28.p2, 87));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.e0 = linearLayout2;
        linearLayout2.setClipToPadding(false);
        this.e0.setClipChildren(false);
        this.e0.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
        this.d0.addView(this.e0, eff.e(-1, 60, 87));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.b0 = frameLayout4;
        this.d0.addView(frameLayout4, eff.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 60.0f));
        ImageView imageView7 = new ImageView(context);
        this.g0 = imageView7;
        imageView7.setImageDrawable(new ud(context));
        this.g0.setScaleType(scaleType);
        f8c.s(this.g0, i4, getResourceProvider(), mode);
        this.g0.setBackground(new jx9(d7c.X(getThemedColor(i2), d7c.s(getThemedColor(i2), getThemedColor(i3)), cn.M(22.0f), cn.M(22.0f))));
        this.e0.addView(this.g0, eff.q(44, 44, 0.0f, 19, 0, 0, 8, 0));
        slf.a(this.g0);
        this.g0.setContentDescription(uo6.M0(2131755003, null));
        this.g0.setOnClickListener(new rw9(this, (byte) 5));
        FrameLayout frameLayout5 = new FrameLayout(context);
        frameLayout5.setClipToPadding(false);
        frameLayout5.setClipChildren(false);
        FrameLayout frameLayout6 = new FrameLayout(context);
        frameLayout6.setBackground(new jx9(d7c.Z(cn.M(22.0f), getThemedColor(i2))));
        frameLayout5.addView(frameLayout6, eff.e(-2, 44, 81));
        mh4 mh4Var = new mh4(context, (byte) 1);
        this.h0 = mh4Var;
        mh4Var.setClipToOutline(true);
        this.h0.setOutlineProvider(new tk((byte) 11));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.i0 = linearLayout3;
        linearLayout3.setPadding(cn.M(2.0f), 0, cn.M(2.0f), 0);
        this.i0.setOrientation(0);
        this.h0.addView(this.i0);
        frameLayout6.addView(this.h0, eff.c(-1.0f, -1));
        m22 m22Var = new m22(context, 24);
        this.f0 = m22Var;
        m22Var.setPadding(cn.M(7.0f), cn.M(7.0f), cn.M(7.0f), cn.M(7.0f));
        f8c.s(this.f0, i4, getResourceProvider(), mode);
        f8c.R(this.f0, d7c.X(getThemedColor(i2), getThemedColor(i3), cn.M(20.0f), cn.M(20.0f)), f8c.M(i2), f8c.M(i3), getResourceProvider());
        this.f0.j(k22.e, false);
        this.i0.addView(this.f0, eff.r(38, 38, 16));
        slf.a(this.f0);
        this.f0.setContentDescription(uo6.M0(2131754880, null));
        this.f0.setOnClickListener(new rw9(this, (byte) 6));
        g0(R.drawable.iv_text, 1, false).setOnClickListener(new t59(this, context, (byte) 8));
        g0(R.drawable.iv_lists, 2, true).setOnClickListener(new rw9(this, (byte) 7));
        g0(R.drawable.iv_table, 4, true).setOnClickListener(new rw9(this, (byte) 8));
        g0(R.drawable.iv_math, 7, true).setOnClickListener(new rw9(this, (byte) 9));
        ImageView imageView8 = new ImageView(context);
        this.k0 = imageView8;
        imageView8.setImageResource(R.drawable.outline_poll_attach_24);
        this.k0.setScaleType(scaleType);
        f8c.s(this.k0, i4, getResourceProvider(), mode);
        f8c.R(this.k0, d7c.X(getThemedColor(i2), getThemedColor(i3), cn.M(20.0f), cn.M(20.0f)), f8c.M(i2), f8c.M(i3), getResourceProvider());
        this.i0.addView(this.k0, eff.t(38, 38, 16, 2, 0, 0, 0));
        slf.a(this.k0);
        this.k0.setContentDescription(uo6.M0(2131754917, null));
        this.k0.setOnClickListener(new rw9(this, (byte) 11));
        this.e0.addView(frameLayout5, eff.l(1.0f, 0, 44));
        r7c r7cVar = new r7c((byte) 13, context, this);
        this.l0 = r7cVar;
        r7cVar.setOrientation(0);
        this.l0.setClipToPadding(false);
        this.l0.setClipChildren(false);
        this.l0.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
        this.c0.addView(this.l0, eff.e(-2, 60, 81));
        FrameLayout frameLayout7 = new FrameLayout(context);
        this.z0 = frameLayout7;
        frameLayout7.setClipChildren(false);
        this.z0.setClipToPadding(false);
        this.z0.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
        this.c0.addView(this.z0, eff.e(80, 60, 81));
        yi9 yi9Var = new yi9(context);
        this.A0 = yi9Var;
        yi9Var.f(R.raw.group_pip_delete_icon, cn.M(16.0f), cn.M(16.0f), null);
        vi9 animatedDrawable = this.A0.getAnimatedDrawable();
        if (animatedDrawable != null) {
            animatedDrawable.h = true;
            animatedDrawable.G(0);
            animatedDrawable.L(0);
        }
        this.A0.setScaleType(scaleType);
        f8c.s(this.A0, i4, getResourceProvider(), mode);
        this.A0.setBackground(new jx9(d7c.Z(cn.M(22.0f), getThemedColor(i2))));
        this.z0.addView(this.A0, eff.e(-1, -1, v28.D1));
        FrameLayout frameLayout8 = new FrameLayout(context);
        frameLayout8.setBackground(new jx9(d7c.Z(cn.M(22.0f), getThemedColor(i2))));
        this.l0.addView(frameLayout8, eff.c(44.0f, -2));
        fx9 fx9Var = new fx9(this, context);
        this.n0 = fx9Var;
        fx9Var.setHorizontalScrollBarEnabled(false);
        this.n0.setClipToOutline(true);
        byte b3 = 12;
        this.n0.setOutlineProvider(new tk(b3));
        frameLayout8.addView(this.n0, eff.c(-1.0f, -1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.m0 = linearLayout4;
        linearLayout4.setOrientation(0);
        this.m0.setPadding(cn.M(2.0f), 0, cn.M(2.0f), 0);
        this.n0.addView(this.m0, new FrameLayout.LayoutParams(-2, -1));
        h0(context, R.drawable.formatting_bold, 1, false);
        h0(context, R.drawable.formatting_italic, 2, false);
        h0(context, R.drawable.formatting_underline, 16, false);
        h0(context, R.drawable.formatting_strikethrough, 8, false);
        h0(context, R.drawable.formatting_spoiler, 256, false);
        h0(context, R.drawable.iv_code, 4, false);
        h0(context, R.drawable.formatting_marked, 65536, true);
        h0(context, R.drawable.iv_sub, TLObject.FLAG_14, true);
        h0(context, R.drawable.iv_super, 32768, true);
        gx9 gx9Var = new gx9(R.drawable.iv_quote, getResourceProvider(), context);
        this.y0 = gx9Var;
        gx9Var.setContentDescription(uo6.M0(2131746004, null));
        this.y0.setOnClickListener(new rw9(this, b3));
        LinearLayout linearLayout5 = this.m0;
        linearLayout5.addView(this.y0, eff.t(38, 38, 16, linearLayout5.getChildCount() > 0 ? 2 : 0, 0, 0, 0));
        gx9 gx9Var2 = new gx9(R.drawable.iv_button, getResourceProvider(), context);
        this.v0 = gx9Var2;
        gx9Var2.setContentDescription(uo6.M0(2131745572, null));
        this.v0.setOnClickListener(new rw9(this, (byte) 13));
        LinearLayout linearLayout6 = this.m0;
        linearLayout6.addView(this.v0, eff.t(38, 38, 16, linearLayout6.getChildCount() > 0 ? 2 : 0, 0, 0, 0));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.r0 = linearLayout7;
        linearLayout7.setOrientation(0);
        this.r0.setPadding(cn.M(2.0f), 0, cn.M(2.0f), 0);
        this.r0.setBackground(new jx9(d7c.Z(cn.M(22.0f), getThemedColor(i2))));
        this.l0.addView(this.r0, eff.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        gx9 gx9Var3 = new gx9(R.drawable.media_link_24, getResourceProvider(), context);
        this.u0 = gx9Var3;
        gx9Var3.setContentDescription(uo6.M0(2131751667, null));
        byte b4 = 14;
        this.u0.setOnClickListener(new rw9(this, b4));
        this.r0.addView(this.u0, eff.r(38, 38, 16));
        gx9 gx9Var4 = new gx9(R.drawable.msg_calendar2, getResourceProvider(), context);
        this.w0 = gx9Var4;
        gx9Var4.setContentDescription(uo6.M0(2131754857, null));
        this.w0.setOnClickListener(new rw9(this, (byte) 15));
        this.r0.addView(this.w0, eff.r(38, 38, 16));
        LinearLayout linearLayout8 = new LinearLayout(context);
        this.s0 = linearLayout8;
        linearLayout8.setOrientation(0);
        this.s0.setPadding(cn.M(2.0f), 0, cn.M(2.0f), 0);
        this.s0.setBackground(new jx9(d7c.Z(cn.M(22.0f), getThemedColor(i2))));
        this.l0.addView(this.s0, eff.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        gx9 gx9Var5 = new gx9(R.drawable.iv_math, getResourceProvider(), context);
        this.x0 = gx9Var5;
        gx9Var5.d();
        arrayList.add(this.x0);
        this.x0.setContentDescription(uo6.M0(2131754859, null));
        this.x0.setOnClickListener(new rw9(this, (byte) 16));
        this.s0.addView(this.x0, eff.r(38, 38, 16));
        LinearLayout linearLayout9 = new LinearLayout(context);
        this.q0 = linearLayout9;
        linearLayout9.setOrientation(0);
        this.q0.setPadding(cn.M(2.0f), 0, cn.M(2.0f), 0);
        this.q0.setBackground(new jx9(d7c.Z(cn.M(22.0f), getThemedColor(i2))));
        this.l0.addView(this.q0, 0, eff.d(-2, 44.0f, 80, 0.0f, 0.0f, 8.0f, 0.0f));
        gx9 gx9Var6 = new gx9(0, getResourceProvider(), context);
        this.t0 = gx9Var6;
        gx9Var6.setImageDrawable(new ud(context));
        this.t0.setContentDescription(uo6.M0(2131755003, null));
        this.t0.setOnClickListener(new rw9(this, b));
        this.q0.addView(this.t0, eff.r(38, 38, 16));
        oo3 oo3Var = new oo3(this, context, this.r != null ? R.drawable.input_done : p0() ? R.drawable.input_schedule : R.drawable.send_plane_24, getResourceProvider());
        this.C0 = oo3Var;
        oo3Var.setBackground(new jx9(d7c.Z(cn.M(22.0f), getThemedColor(d7c.Je))));
        slf.a(this.C0);
        this.e0.addView(this.C0, eff.q(44, 44, 0.0f, 5, 8, 0, 0, 0));
        this.C0.setContentDescription(uo6.M0(2131745196, null));
        this.C0.setOnClickListener(new rw9(this, b2));
        this.C0.setOnLongClickListener(new av(this, b4));
        oo3 oo3Var2 = this.C0;
        if (oo3Var2 != null) {
            oo3Var2.setLocked(q0());
        }
        this.S.setPadding(0, cn.m, 0, 0);
        l0();
        K0(0, false);
        M0();
        this.S.getViewTreeObserver().addOnGlobalFocusChangeListener(new ib2(this, (byte) 2));
        N0();
        if (this.e) {
            this.T.H2();
            this.e = false;
        }
        ex9 ex9Var = this.S;
        this.fragmentView = ex9Var;
        return ex9Var;
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.o5) {
            oo3 oo3Var = this.C0;
            if (oo3Var != null) {
                oo3Var.setLocked(q0());
            }
            N0();
        }
    }

    public final gx9 g0(int i, int i2, boolean z) {
        gx9 gx9Var = new gx9(i, getResourceProvider(), this.i0.getContext());
        if (z) {
            gx9Var.d();
            this.R.add(gx9Var);
        }
        gx9Var.setTag(Integer.valueOf(i2));
        gx9Var.setContentDescription(k0(i2));
        this.j0.add(gx9Var);
        LinearLayout linearLayout = this.i0;
        linearLayout.addView(gx9Var, eff.t(38, 38, 16, linearLayout.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
        return gx9Var;
    }

    public final void h0(Context context, int i, int i2, boolean z) {
        gx9 gx9Var = new gx9(i, getResourceProvider(), context);
        if (z) {
            gx9Var.d();
            this.R.add(gx9Var);
        }
        gx9Var.setTag(Integer.valueOf(i2));
        gx9Var.setContentDescription(m0(i2));
        gx9Var.setOnClickListener(new v0(this, i2, (byte) 24));
        this.p0.add(gx9Var);
        LinearLayout linearLayout = this.m0;
        linearLayout.addView(gx9Var, eff.t(38, 38, 16, linearLayout.getChildCount() > 0 ? 2 : 0, 0, 0, 0));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean hideKeyboardOnShow() {
        return false;
    }

    public final void i0(boolean z) {
        ValueAnimator valueAnimator = this.T0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.T0 = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.U0, z ? 1.0f : 0.0f);
        this.T0 = ofFloat;
        ofFloat.addUpdateListener(new uw9(this, (byte) 1));
        this.T0.setInterpolator(k93.h);
        this.T0.setDuration(250L);
        this.T0.start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        az9 az9Var = this.T;
        if (az9Var == null || !az9Var.y3.w()) {
            return super.isSwipeBackEnabled(motionEvent);
        }
        return false;
    }

    public final void j0() {
        FrameLayout.LayoutParams layoutParams;
        n94 n94Var = this.E0;
        if (n94Var == null || (layoutParams = (FrameLayout.LayoutParams) n94Var.getLayoutParams()) == null) {
            return;
        }
        int round = Math.round((((this.S == null ? n0() : Math.max(n0(), ((r2.getMeasuredHeight() - this.S.getPaddingTop()) - cn.M(240.0f)) - this.X0)) - r1) * this.U0) + n0());
        if (layoutParams.height != round) {
            layoutParams.height = round;
            this.E0.setLayoutParams(layoutParams);
        }
    }

    public final void l0() {
        FrameLayout.LayoutParams layoutParams;
        n94 n94Var = this.E0;
        if (n94Var != null && (layoutParams = (FrameLayout.LayoutParams) n94Var.getLayoutParams()) != null) {
            int i = layoutParams.bottomMargin;
            int i2 = this.X0;
            if (i != i2) {
                layoutParams.bottomMargin = i2;
                this.E0.setLayoutParams(layoutParams);
            }
        }
        j0();
        int max = Math.max(Math.max(this.H0, this.X0), this.Y0);
        this.T.setPadding(0, cn.M(60.0f), 0, cn.M(110.0f) + max);
        az9 az9Var = this.T;
        int i3 = this.X0;
        int i4 = this.Y0;
        int i5 = this.H0;
        az9Var.Z3 = i3;
        az9Var.a4 = i4;
        az9Var.b4 = i5;
        this.c0.setTranslationY(-max);
        this.V.setTranslationY(r0 + this.X0);
    }

    public final int n0() {
        Point point = cn.q;
        int i = point.x > point.y ? this.J0 : this.I0;
        return i <= 0 ? cn.M(200.0f) : i;
    }

    public final void o0(boolean z) {
        if (this.G0) {
            this.G0 = false;
            n94 n94Var = this.E0;
            if (n94Var != null) {
                n94Var.r(false);
                this.E0.z();
            }
        }
        ValueAnimator valueAnimator = this.T0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.T0 = null;
        }
        this.U0 = 0.0f;
        this.V0 = null;
        n94 n94Var2 = this.E0;
        if (n94Var2 != null) {
            n94Var2.setTranslationY(0.0f);
            this.E0.setVisibility(8);
        }
        if (this.F0 || this.H0 != 0) {
            this.F0 = false;
            this.H0 = 0;
            l0();
        }
        m22 m22Var = this.f0;
        if (m22Var != null) {
            m22Var.j(k22.e, z);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        if (i2 == -1) {
            if (i == 21) {
                if (intent == null || intent.getData() == null) {
                    return;
                }
                az9 az9Var = this.T;
                Uri data = intent.getData();
                if (data == null) {
                    az9Var.getClass();
                    return;
                } else {
                    if (az9Var.getContext() != null) {
                        Utilities.e.b(new jg9(az9Var, data, (byte) 27));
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
                n94 n94Var = this.E0;
                if (n94Var != null) {
                    n94Var.r(false);
                    this.E0.z();
                }
                i0(false);
                return false;
            }
        } else {
            if (this.F0) {
                o0(true);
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
        if (cn.S1() || this.s == null || this.w == null) {
            return super.onCustomTransitionAnimation(z, runnable);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        de2 de2Var = this.s;
        this.y = de2Var.r;
        byte b = 0;
        de2Var.e = false;
        de2Var.invalidate();
        this.w.setAlpha(0.0f);
        this.w.s2.setVisibility(4);
        I0();
        float f = z ? 0.0f : 1.0f;
        this.M = f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
        this.I = true;
        this.S.invalidate();
        ofFloat.addUpdateListener(new uw9(this, b));
        ofFloat.addListener(new fg8((Object) this, (Object) runnable, (byte) 11));
        FrameLayout frameLayout = this.W;
        if (z) {
            Property property = View.ALPHA;
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property, 0.0f, 1.0f);
            FrameLayout frameLayout2 = this.W;
            Property property2 = View.TRANSLATION_Y;
            animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(frameLayout2, (Property<FrameLayout, Float>) property2, -cn.M(16.0f), 0.0f), ObjectAnimator.ofFloat(this.d0, (Property<FrameLayout, Float>) property, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.d0, (Property<FrameLayout, Float>) property2, cn.M(16.0f), 0.0f), ObjectAnimator.ofFloat(this.T, (Property<az9, Float>) property, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.U, (Property<View, Float>) property, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.V, (Property<View, Float>) property, 0.0f, 1.0f));
        } else {
            Property property3 = View.ALPHA;
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property3, 0.0f);
            FrameLayout frameLayout3 = this.W;
            Property property4 = View.TRANSLATION_Y;
            animatorSet.playTogether(ofFloat, ofFloat3, ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property4, -cn.M(16.0f)), ObjectAnimator.ofFloat(this.d0, (Property<FrameLayout, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.d0, (Property<FrameLayout, Float>) property4, cn.M(16.0f), 0.0f), ObjectAnimator.ofFloat(this.T, (Property<az9, Float>) property3, 1.0f, 0.0f), ObjectAnimator.ofFloat(this.U, (Property<View, Float>) property3, 1.0f, 0.0f), ObjectAnimator.ofFloat(this.V, (Property<View, Float>) property3, 1.0f, 0.0f));
        }
        animatorSet.setDuration(420L);
        animatorSet.setInterpolator(k93.h);
        this.S.post(new bv(animatorSet, (byte) 1));
        return animatorSet;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        v28.f(this.currentAccount).b(this, v28.o5);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        ww9 ww9Var;
        v28.f(this.currentAccount).n(this, v28.o5);
        if (!this.Z0) {
            A0();
            this.Z0 = true;
        }
        xw9 xw9Var = this.R0;
        if (xw9Var != null) {
            this.R0 = null;
            cn.g3(xw9Var);
        }
        qj7 qj7Var = this.S0;
        if (qj7Var != null) {
            qj7Var.g();
            this.S0 = null;
        }
        az9 az9Var = this.T;
        if (az9Var != null) {
            az9Var.L2();
        }
        ehc ehcVar = this.D0;
        if (ehcVar != null) {
            ehcVar.b();
        }
        super.onFragmentDestroy();
        n94 n94Var = this.E0;
        if (n94Var != null) {
            n94Var.A();
        }
        ex9 ex9Var = this.S;
        if (ex9Var == null || (ww9Var = this.L0) == null) {
            return;
        }
        ex9Var.r.remove(ww9Var);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.X0 = i4;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.V.getLayoutParams();
        layoutParams.height = cn.M(68.0f) + this.X0;
        this.V.setLayoutParams(layoutParams);
        l0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ipd onInsetsInternal(View view, ipd ipdVar) {
        d76 d76Var;
        x26 f = ipdVar.a.f(3);
        int i = ipdVar.a.f(8).d;
        this.Y0 = i;
        int i2 = i - f.d;
        boolean z = this.K0;
        boolean z2 = i2 > cn.M(20.0f);
        this.K0 = z2;
        if (z2 && i2 > cn.M(50.0f) && !cn.E && !cn.S1()) {
            Point point = cn.q;
            if (point.x > point.y) {
                this.J0 = i2;
                cq7.f1().edit().putInt("kbd_height_land3", this.J0).commit();
            } else {
                this.I0 = i2;
                cq7.f1().edit().putInt("kbd_height", this.I0).commit();
            }
        }
        if (this.K0 && !z && this.F0 && !this.G0) {
            o0(false);
        }
        if (!this.K0 && z && (d76Var = this.B0) != null) {
            d76Var.v();
            this.B0 = null;
        }
        onInsets(f.a, f.b, f.c, f.d);
        return ipd.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            int i = d7c.X5;
            int themedColor = getThemedColor(i);
            int i2 = d7c.c6;
            int themedColor2 = getThemedColor(i2);
            int i3 = d7c.Je;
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
                view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{getThemedColor(i), d7c.q1(0.0f, getThemedColor(i))}));
            }
            View view2 = this.V;
            if (view2 != null) {
                view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{d7c.q1(0.0f, getThemedColor(i)), getThemedColor(i)}));
            }
            ImageView imageView = this.X;
            if (imageView != null) {
                imageView.setBackground(new jx9(d7c.X(getThemedColor(i), d7c.s(getThemedColor(i), getThemedColor(i2)), cn.M(22.0f), cn.M(22.0f))));
            }
            LinearLayout linearLayout = this.Y;
            if (linearLayout != null) {
                linearLayout.setBackground(new jx9(d7c.Z(cn.M(22.0f), getThemedColor(i))));
            }
            ImageView imageView2 = this.g0;
            if (imageView2 != null) {
                imageView2.setBackground(new jx9(d7c.X(getThemedColor(i), d7c.s(getThemedColor(i), getThemedColor(i2)), cn.M(22.0f), cn.M(22.0f))));
            }
            yi9 yi9Var = this.A0;
            if (yi9Var != null) {
                yi9Var.setBackground(new jx9(d7c.Z(cn.M(22.0f), getThemedColor(i))));
            }
            LinearLayout linearLayout2 = this.r0;
            if (linearLayout2 != null) {
                linearLayout2.setBackground(new jx9(d7c.Z(cn.M(22.0f), getThemedColor(i))));
            }
            LinearLayout linearLayout3 = this.s0;
            if (linearLayout3 != null) {
                linearLayout3.setBackground(new jx9(d7c.Z(cn.M(22.0f), getThemedColor(i))));
            }
            LinearLayout linearLayout4 = this.q0;
            if (linearLayout4 != null) {
                linearLayout4.setBackground(new jx9(d7c.Z(cn.M(22.0f), getThemedColor(i))));
            }
            oo3 oo3Var = this.C0;
            if (oo3Var != null) {
                oo3Var.setBackground(new jx9(d7c.Z(cn.M(22.0f), getThemedColor(i3))));
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        az9 az9Var;
        int i;
        az9 az9Var2;
        super.onTransitionAnimationStart(z, z2);
        if (z && !z2 && (i = this.c) >= 0 && (az9Var2 = this.T) != null) {
            int i2 = this.d;
            this.d = -1;
            this.c = -1;
            if (az9Var2.d2(i, i2)) {
                return;
            }
            az9Var2.post(new yx9(az9Var2, i, i2, (byte) 0));
            return;
        }
        if (!z || z2) {
            return;
        }
        if ((this.b == null && this.f == null) || (az9Var = this.T) == null || az9Var.f3()) {
            return;
        }
        az9Var.post(new gb2(az9Var, (byte) 5));
    }

    public final boolean p0() {
        wx1 wx1Var;
        return this.r == null && (wx1Var = this.N) != null && wx1Var.c8();
    }

    public final boolean q0() {
        if (cq7.w1(this.currentAccount).J4() || yuc.h(this.currentAccount).p()) {
            return false;
        }
        az9 az9Var = this.T;
        return f0a.d(az9Var.w3, az9Var.x3);
    }

    public final void r0(Context context, View view) {
        d76 d76Var = this.B0;
        if (d76Var != null) {
            d76Var.v();
            this.B0 = null;
        }
        final byte b = 0;
        final byte b2 = 1;
        boolean z = (cq7.w1(this.currentAccount).J4() || yuc.h(this.currentAccount).p()) ? false : true;
        final mn0 V2 = this.T.V2();
        final d76 L = d76.L(this, view);
        L.h0 = true;
        d76 M = L.M();
        M.b(R.drawable.ic_ab_back, uo6.M0(2131753710, null), new wq1(L, (byte) 7), false);
        M.k();
        M.i(V2 != null && (V2.b instanceof TL_iv.pageBlockHeading1), R.drawable.iv_h1, null, uo6.M0(2131753983, null), new Runnable(this) { // from class: vw9
            public final /* synthetic */ kx9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                d76 d76Var2 = L;
                mn0 mn0Var = V2;
                kx9 kx9Var = this.b;
                switch (b3) {
                    case 0:
                        kx9Var.T.h5(mn0Var, new TL_iv.pageBlockHeading1());
                        d76Var2.v();
                        break;
                    case 1:
                        kx9Var.T.h5(mn0Var, new TL_iv.pageBlockHeading2());
                        d76Var2.v();
                        break;
                    case 2:
                        kx9Var.T.h5(mn0Var, new TL_iv.pageBlockHeading3());
                        d76Var2.v();
                        break;
                    case 3:
                        kx9Var.T.h5(mn0Var, new TL_iv.pageBlockHeading4());
                        d76Var2.v();
                        break;
                    case 4:
                        kx9Var.T.h5(mn0Var, new TL_iv.pageBlockHeading5());
                        d76Var2.v();
                        break;
                    default:
                        kx9Var.T.h5(mn0Var, new TL_iv.pageBlockHeading6());
                        d76Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(cn.r1("fonts/mw_bold.ttf"));
        final byte b3 = 2;
        M.B().a.setTextSize(1, xwa.S0 + 2);
        M.i(V2 != null && (V2.b instanceof TL_iv.pageBlockHeading2), R.drawable.iv_h2, null, uo6.M0(2131753982, null), new Runnable(this) { // from class: vw9
            public final /* synthetic */ kx9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b2;
                d76 d76Var2 = L;
                mn0 mn0Var = V2;
                kx9 kx9Var = this.b;
                switch (b32) {
                    case 0:
                        kx9Var.T.h5(mn0Var, new TL_iv.pageBlockHeading1());
                        d76Var2.v();
                        break;
                    case 1:
                        kx9Var.T.h5(mn0Var, new TL_iv.pageBlockHeading2());
                        d76Var2.v();
                        break;
                    case 2:
                        kx9Var.T.h5(mn0Var, new TL_iv.pageBlockHeading3());
                        d76Var2.v();
                        break;
                    case 3:
                        kx9Var.T.h5(mn0Var, new TL_iv.pageBlockHeading4());
                        d76Var2.v();
                        break;
                    case 4:
                        kx9Var.T.h5(mn0Var, new TL_iv.pageBlockHeading5());
                        d76Var2.v();
                        break;
                    default:
                        kx9Var.T.h5(mn0Var, new TL_iv.pageBlockHeading6());
                        d76Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(cn.r1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, xwa.S0 + 1);
        M.i(V2 != null && (V2.b instanceof TL_iv.pageBlockHeading3), R.drawable.iv_h3, null, uo6.M0(2131753981, null), new Runnable(this) { // from class: vw9
            public final /* synthetic */ kx9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b3;
                d76 d76Var2 = L;
                mn0 mn0Var = V2;
                kx9 kx9Var = this.b;
                switch (b32) {
                    case 0:
                        kx9Var.T.h5(mn0Var, new TL_iv.pageBlockHeading1());
                        d76Var2.v();
                        break;
                    case 1:
                        kx9Var.T.h5(mn0Var, new TL_iv.pageBlockHeading2());
                        d76Var2.v();
                        break;
                    case 2:
                        kx9Var.T.h5(mn0Var, new TL_iv.pageBlockHeading3());
                        d76Var2.v();
                        break;
                    case 3:
                        kx9Var.T.h5(mn0Var, new TL_iv.pageBlockHeading4());
                        d76Var2.v();
                        break;
                    case 4:
                        kx9Var.T.h5(mn0Var, new TL_iv.pageBlockHeading5());
                        d76Var2.v();
                        break;
                    default:
                        kx9Var.T.h5(mn0Var, new TL_iv.pageBlockHeading6());
                        d76Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(cn.r1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, xwa.S0);
        final byte b4 = 3;
        M.i(V2 != null && (V2.b instanceof TL_iv.pageBlockHeading4), R.drawable.iv_h4, null, uo6.M0(2131753980, null), new Runnable(this) { // from class: vw9
            public final /* synthetic */ kx9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b4;
                d76 d76Var2 = L;
                mn0 mn0Var = V2;
                kx9 kx9Var = this.b;
                switch (b32) {
                    case 0:
                        kx9Var.T.h5(mn0Var, new TL_iv.pageBlockHeading1());
                        d76Var2.v();
                        break;
                    case 1:
                        kx9Var.T.h5(mn0Var, new TL_iv.pageBlockHeading2());
                        d76Var2.v();
                        break;
                    case 2:
                        kx9Var.T.h5(mn0Var, new TL_iv.pageBlockHeading3());
                        d76Var2.v();
                        break;
                    case 3:
                        kx9Var.T.h5(mn0Var, new TL_iv.pageBlockHeading4());
                        d76Var2.v();
                        break;
                    case 4:
                        kx9Var.T.h5(mn0Var, new TL_iv.pageBlockHeading5());
                        d76Var2.v();
                        break;
                    default:
                        kx9Var.T.h5(mn0Var, new TL_iv.pageBlockHeading6());
                        d76Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(cn.r1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, xwa.S0 - 1);
        final byte b5 = 4;
        M.i(V2 != null && (V2.b instanceof TL_iv.pageBlockHeading5), R.drawable.iv_h5, null, uo6.M0(2131753979, null), new Runnable(this) { // from class: vw9
            public final /* synthetic */ kx9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b5;
                d76 d76Var2 = L;
                mn0 mn0Var = V2;
                kx9 kx9Var = this.b;
                switch (b32) {
                    case 0:
                        kx9Var.T.h5(mn0Var, new TL_iv.pageBlockHeading1());
                        d76Var2.v();
                        break;
                    case 1:
                        kx9Var.T.h5(mn0Var, new TL_iv.pageBlockHeading2());
                        d76Var2.v();
                        break;
                    case 2:
                        kx9Var.T.h5(mn0Var, new TL_iv.pageBlockHeading3());
                        d76Var2.v();
                        break;
                    case 3:
                        kx9Var.T.h5(mn0Var, new TL_iv.pageBlockHeading4());
                        d76Var2.v();
                        break;
                    case 4:
                        kx9Var.T.h5(mn0Var, new TL_iv.pageBlockHeading5());
                        d76Var2.v();
                        break;
                    default:
                        kx9Var.T.h5(mn0Var, new TL_iv.pageBlockHeading6());
                        d76Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(cn.r1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, xwa.S0 - 2);
        final byte b6 = 5;
        M.i(V2 != null && (V2.b instanceof TL_iv.pageBlockHeading6), R.drawable.iv_h6, null, uo6.M0(2131753978, null), new Runnable(this) { // from class: vw9
            public final /* synthetic */ kx9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b6;
                d76 d76Var2 = L;
                mn0 mn0Var = V2;
                kx9 kx9Var = this.b;
                switch (b32) {
                    case 0:
                        kx9Var.T.h5(mn0Var, new TL_iv.pageBlockHeading1());
                        d76Var2.v();
                        break;
                    case 1:
                        kx9Var.T.h5(mn0Var, new TL_iv.pageBlockHeading2());
                        d76Var2.v();
                        break;
                    case 2:
                        kx9Var.T.h5(mn0Var, new TL_iv.pageBlockHeading3());
                        d76Var2.v();
                        break;
                    case 3:
                        kx9Var.T.h5(mn0Var, new TL_iv.pageBlockHeading4());
                        d76Var2.v();
                        break;
                    case 4:
                        kx9Var.T.h5(mn0Var, new TL_iv.pageBlockHeading5());
                        d76Var2.v();
                        break;
                    default:
                        kx9Var.T.h5(mn0Var, new TL_iv.pageBlockHeading6());
                        d76Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(cn.r1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, xwa.S0 - 3);
        boolean z2 = V2 != null && az9.H3(V2.b);
        ix9 ix9Var = new ix9(context, R.drawable.iv_h);
        ix9Var.a(z);
        int i = d7c.A8;
        ix9Var.d = i;
        L.i(z2, 0, ix9Var, uo6.M0(2131753984, null), new u30(L, M, (byte) 10));
        L.B().a.setTypeface(cn.o());
        L.B().setPadding(cn.M(uo6.a0 ? 18.0f : 9.0f), 0, cn.M(uo6.a0 ? 9.0f : 18.0f), 0);
        L.i(V2 != null && (V2.b instanceof TL_iv.pageBlockParagraph), R.drawable.iv_text2, null, uo6.M0(2131753941, null), new qw9(this, V2, b5));
        L.i(V2 != null && (V2.b instanceof TL_iv.pageBlockBlockquote), R.drawable.iv_quote, null, uo6.M0(2131753949, null), new qw9(this, V2, (byte) 5));
        boolean z3 = V2 != null && (V2.b instanceof TL_iv.pageBlockPullquote);
        ix9 ix9Var2 = new ix9(context, R.drawable.iv_pullquote);
        ix9Var2.a(z);
        ix9Var2.d = i;
        L.i(z3, 0, ix9Var2, uo6.M0(2131753950, null), new qw9(this, V2, b2));
        L.B().setPadding(cn.M(uo6.a0 ? 18.0f : 9.0f), 0, cn.M(uo6.a0 ? 9.0f : 18.0f), 0);
        L.i(V2 != null && (V2.b instanceof TL_iv.pageBlockPreformatted), R.drawable.iv_code, null, uo6.M0(2131754008, null), new qw9(this, V2, b3));
        boolean z4 = V2 != null && (V2.b instanceof TL_iv.pageBlockFooter);
        ix9 ix9Var3 = new ix9(context, R.drawable.iv_footer);
        ix9Var3.a(z);
        ix9Var3.d = i;
        L.i(z4, 0, ix9Var3, uo6.M0(2131753985, null), new qw9(this, V2, b4));
        L.B().setPadding(cn.M(uo6.a0 ? 18.0f : 9.0f), 0, cn.M(uo6.a0 ? 9.0f : 18.0f), 0);
        L.c0();
        this.B0 = L;
    }

    public final void s0() {
        ny9 ny9Var = this.T.y3;
        if (ny9Var != null && ny9Var.w()) {
            w0();
        } else {
            new iv9(this.currentAccount, getResourceProvider(), new yw9(this, (byte) 0), getParentActivity()).show();
        }
    }

    public final void t0(qh7 qh7Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, long j, qh7 qh7Var2, qh7 qh7Var3, lx1 lx1Var, boolean z, int i, int i2, pma pmaVar, long j2) {
        int i3 = this.currentAccount;
        if (qh7Var == null) {
            epa.Q(k5.a(i3), arrayList, arrayList2, arrayList3, arrayList4, j, qh7Var2, qh7Var3, lx1Var, z, i, i2, pmaVar, 0L, j2, 0L);
            return;
        }
        k5 a = k5.a(i3);
        wx1 wx1Var = this.N;
        nv3 nv3Var = epa.M;
        if (arrayList.isEmpty()) {
            return;
        }
        TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
        int i4 = 0;
        richMessage.rtl = false;
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList.get(i5);
            i5++;
            TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) obj;
            if (pageBlock != null) {
                richMessage.blocks.add(pageBlock);
            }
        }
        if (richMessage.blocks.isEmpty()) {
            return;
        }
        if (!arrayList2.isEmpty()) {
            richMessage.photos.addAll(arrayList2);
        }
        if (!arrayList3.isEmpty()) {
            richMessage.documents.addAll(arrayList3);
        }
        IdentityHashMap identityHashMap = new IdentityHashMap();
        ArrayList<TL_iv.PageBlock> arrayList5 = richMessage.blocks;
        int size2 = arrayList5.size();
        while (i4 < size2) {
            TL_iv.PageBlock pageBlock2 = arrayList5.get(i4);
            i4++;
            epa.j(pageBlock2, identityHashMap);
        }
        epa.B(a.a).u(qh7Var, richMessage, arrayList4, wx1Var, false);
    }

    public final /* synthetic */ void v0() {
        if (yuc.h(this.currentAccount).p()) {
            return;
        }
        showDialog(new a19((e) this, 43, true));
    }

    public final void w0() {
        ry9 l2 = this.T.l2();
        if (l2 != null) {
            TL_iv.RichMessage a = l2.a();
            if (a.blocks.isEmpty()) {
                return;
            }
            a1 a1Var = new a1(getParentActivity(), getResourceProvider());
            a1Var.k1(a);
            a1Var.e2 = new fj2(l2, (byte) 20);
            a1Var.show();
        }
    }

    public final boolean x0(View view) {
        wx1 wx1Var = this.N;
        if (wx1Var != null && this.r == null && !wx1Var.c8() && this.T.p3() && !this.T.r3()) {
            if (!this.T.R3()) {
                O0();
                return false;
            }
            ArrayList<TL_iv.PageBlock> e3 = this.T.e3();
            if (!e3.isEmpty()) {
                qj7 qj7Var = this.S0;
                if (qj7Var != null) {
                    qj7Var.f(false);
                    this.S0 = null;
                }
                qj7 qj7Var2 = new qj7(getParentActivity(), getResourceProvider());
                this.S0 = qj7Var2;
                byte b = 5;
                qj7Var2.setOnDismissListener(new fq8(this, b));
                long a = this.N.a();
                qh7 qh7Var = this.N.J5;
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.id = 0;
                tL_message.out = true;
                tL_message.peer_id = cq7.w1(this.currentAccount).C1(a);
                tL_message.from_id = cq7.w1(this.currentAccount).C1(yuc.h(this.currentAccount).e());
                tL_message.flags2 |= TLObject.FLAG_13;
                TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
                tL_message.rich_message = richMessage;
                richMessage.blocks = e3;
                richMessage.photos = this.T.G2();
                tL_message.rich_message.documents = this.T.D2();
                if (qh7Var != null && !qh7Var.p) {
                    TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                    tL_messageReplyHeader.flags |= 16;
                    tL_messageReplyHeader.reply_to_msg_id = qh7Var.i1();
                    tL_message.reply_to = tL_messageReplyHeader;
                }
                qh7 qh7Var2 = new qh7(this.currentAccount, tL_message, false, false);
                if (qh7Var != null && !qh7Var.p) {
                    qh7Var2.C = qh7Var;
                }
                qh7Var2.B0 = true;
                qh7Var2.c3 = Boolean.TRUE;
                qh7Var2.o0(null);
                qh7Var2.w1 = true;
                this.S0.r(jz6.s(qh7Var2));
                this.C0.setScaleX(1.0f);
                this.C0.setScaleY(1.0f);
                e22 s = this.S0.s(this.C0, true, new rw9(this, (byte) 10));
                if (s != null) {
                    s.setBackground(new jx9(d7c.Z(cn.M(22.0f), getThemedColor(d7c.xi))));
                    qj7 qj7Var3 = this.S0;
                    int M = cn.M(44.0f);
                    qj7Var3.s0 = true;
                    qj7Var3.b0 = M;
                }
                d76 K = d76.K(this, this.C0);
                boolean D = lvc.D(this.N.j());
                if (this.N.S4()) {
                    K.b(R.drawable.msg_calendar2, uo6.M0(D ? 2131745070 : 2131745421, null), new jv((Object) this, a, (byte) 29), false);
                    if (!D && a > 0) {
                        K.b(R.drawable.msg_online, uo6.M0(2131745142, null), new sw9(this, b), false);
                    }
                }
                if (!D) {
                    K.b(R.drawable.input_notify_off, uo6.M0(2131745139, null), new sw9(this, (byte) 6), false);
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
        az9 az9Var = this.T;
        az9Var.n4 = az9Var.V2();
        y42 y42Var = new y42(getParentActivity(), this, false, false, true, getResourceProvider());
        y42Var.g3 = new bx9(this, y42Var);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = y42Var.s1;
        chatAttachAlertPhotoLayout.setIncludeVideosInGallery(true);
        chatAttachAlertPhotoLayout.getClass();
        ChatAttachAlertPhotoLayout.D0();
        y42Var.X0(1, true);
        y42Var.Z(i);
        y42Var.y4 = new ax9(this, y42Var);
        y42Var.c1 = new ax9(this, y42Var);
        y42Var.b1 = new cx9(this, y42Var);
        y42Var.v0();
        if (i2 != 0) {
            y42Var.I0(i2);
        }
        y42Var.u(true, false);
        y42Var.show();
    }

    public kx9(String str) {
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
        this.Q0 = new sw9(this, (byte) 0);
        this.f = str;
    }

    public kx9(TL_iv.RichMessage richMessage) {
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
        this.Q0 = new sw9(this, (byte) 0);
        this.b = richMessage;
    }
}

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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class nn9 extends e implements nt7 {
    public c5c A0;
    public s44 B0;
    public boolean C0;
    public boolean D0;
    public RectF E;
    public int E0;
    public boolean F;
    public int F0;
    public final int[] G;
    public int G0;
    public int[] H;
    public boolean H0;
    public int[] I;
    public an9 I0;
    public float J;
    public int J0;
    public bw1 K;
    public boolean K0;
    public Runnable L;
    public int L0;
    public Runnable M;
    public boolean M0;
    public boolean N;
    public final Runnable N0;
    public final ArrayList O;
    public bn9 O0;
    public hn9 P;
    public eb7 P0;
    public dp9 Q;
    public ValueAnimator Q0;
    public View R;
    public float R0;
    public View S;
    public tm9 S0;
    public FrameLayout T;
    public int T0;
    public ImageView U;
    public int U0;
    public LinearLayout V;
    public int V0;
    public ImageView W;
    public boolean W0;
    public ImageView X;
    public int X0;
    public FrameLayout Y;
    public int Y0;
    public FrameLayout Z;
    public int Z0;
    public final Editable a;
    public FrameLayout a0;
    public boolean a1;
    public final TL_iv.RichMessage b;
    public LinearLayout b0;
    public int c;
    public j02 c0;
    public int d;
    public ImageView d0;
    public boolean e;
    public yb4 e0;
    public final String f;
    public LinearLayout f0;
    public final ArrayList g0;
    public CharSequence h;
    public ImageView h0;
    public zvb i0;
    public LinearLayout j0;
    public in9 k0;
    public int l0;
    public final ArrayList m0;
    public CharSequence n;
    public LinearLayout n0;
    public LinearLayout o0;
    public LinearLayout p0;
    public jn9 q0;
    public e97 r;
    public jn9 r0;
    public ob2 s;
    public jn9 s0;
    public jn9 t0;
    public jn9 u0;
    public jn9 v0;
    public ns1 w;
    public FrameLayout w0;
    public final Rect x;
    public x89 x0;
    public hm0 y;
    public ny5 y0;
    public bk3 z0;

    public nn9(Editable editable) {
        super(null);
        this.c = -1;
        this.d = -1;
        this.x = new Rect();
        this.G = new int[2];
        this.J = 1.0f;
        this.O = new ArrayList();
        this.g0 = new ArrayList();
        this.l0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.m0 = new ArrayList();
        this.J0 = 0;
        this.L0 = -1;
        this.N0 = new wm9(this, (byte) 0);
        this.a = editable;
    }

    public static String d0(int i) {
        if (i == 1) {
            return ag6.M0(2131754849, null);
        }
        if (i == 2) {
            return ag6.M0(2131754855, null);
        }
        if (i == 4) {
            return ag6.M0(2131754850, null);
        }
        if (i == 7) {
            return ag6.M0(2131754859, null);
        }
        if (i != 9) {
            return null;
        }
        return ag6.M0(2131754864, null);
    }

    public static String f0(int i) {
        if (i == 1) {
            return ag6.M0(2131753656, null);
        }
        if (i == 2) {
            return ag6.M0(2131748833, null);
        }
        if (i == 16) {
            return ag6.M0(2131743485, null);
        }
        if (i == 8) {
            return ag6.M0(2131744031, null);
        }
        if (i == 256) {
            return ag6.M0(2131744860, null);
        }
        if (i == 4) {
            return ag6.M0(2131748093, null);
        }
        if (i == 65536) {
            return ag6.M0(2131749049, null);
        }
        if (i == 16384) {
            return ag6.M0(2131744019, null);
        }
        if (i == 32768) {
            return ag6.M0(2131743921, null);
        }
        return null;
    }

    public static void r0(hvb hvbVar, Context context, final Runnable runnable, final Runnable runnable2) {
        final byte b = 1;
        final byte b2 = 0;
        final ly0 h = io9.h(1, hvbVar, context, false);
        LinearLayout i = io9.i(context, 1);
        h.N = i;
        ImageView k = tg4.k(context, R.drawable.large_article);
        k.setScaleType(ImageView.ScaleType.CENTER);
        int M = pl.M(80.0f);
        int i2 = lvb.Fi;
        ShapeDrawable K = lvb.K(M, lvb.v0(i2, hvbVar));
        fwb M2 = jwb.M(i2);
        k.setBackground(K);
        jwb.j(k, K, M2, null, hvbVar);
        i.addView(k, j0f.t(80, 80, 1, 0, 18, 0, 0));
        TextView textView = new TextView(context);
        textView.setText(ag6.M0(2131754026, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pl.o());
        textView.setGravity(17);
        int i3 = lvb.G6;
        jwb.X(textView, i3, hvbVar);
        TextView m = xq8.m(i, textView, j0f.t(-1, -2, 49, 25, 16, 25, 0), context);
        m.setText(pl.U2(ag6.M0(2131754027, null)));
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        jwb.X(m, i3, hvbVar);
        i.addView(m, j0f.t(-1, -2, 49, 25, 11, 25, 0));
        b61 i4 = wub.i(24, hvbVar, context, true);
        i4.setText(ag6.M0(2131754028, null));
        i.addView(i4, j0f.t(-1, 48, 49, 14, 31, 14, 0));
        b61 i5 = wub.i(24, hvbVar, context, false);
        i5.setText(ag6.M0(2131754029, null));
        i.addView(i5, j0f.t(-1, 48, 49, 14, 2, 14, 6));
        h.show();
        i4.setOnClickListener(new View.OnClickListener() { // from class: xm9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                Runnable runnable3 = runnable2;
                ly0 ly0Var = h;
                switch (b3) {
                    case 0:
                        ly0Var.dismiss();
                        runnable3.run();
                        break;
                    default:
                        ly0Var.dismiss();
                        runnable3.run();
                        break;
                }
            }
        });
        i5.setOnClickListener(new View.OnClickListener() { // from class: xm9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                Runnable runnable3 = runnable;
                ly0 ly0Var = h;
                switch (b3) {
                    case 0:
                        ly0Var.dismiss();
                        runnable3.run();
                        break;
                    default:
                        ly0Var.dismiss();
                        runnable3.run();
                        break;
                }
            }
        });
    }

    public final void A0() {
        this.s.getLocationInWindow(this.G);
        if (this.E == null) {
            this.E = new RectF();
        }
        RectF rectF = new RectF(this.y.getBounds());
        this.E = rectF;
        rectF.offset(r1[0], r1[1]);
        int[] iArr = this.H;
        if (iArr == null) {
            iArr = new int[2];
            this.H = iArr;
        }
        this.w.getLocationInWindow(iArr);
        int[] iArr2 = this.I;
        if (iArr2 == null) {
            iArr2 = new int[2];
            this.I = iArr2;
        }
        iArr2[0] = this.Q.getPaddingLeft();
        this.I[1] = this.Q.getPaddingTop();
        this.I[0] = (int) (r0[0] - (this.w.F0.getX() - pl.M(16.0f)));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B0() {
        kl0 S2;
        int i;
        int size;
        int i2;
        mtb textSelectionHelper = this.Q.getTextSelectionHelper();
        if (textSelectionHelper == null || !textSelectionHelper.w()) {
            S2 = this.Q.S2();
        } else {
            int i3 = textSelectionHelper.p0;
            S2 = i3 == textSelectionHelper.s0 ? this.Q.G4(i3) : null;
        }
        if (this.Q.T2() == null) {
            if (S2 != null) {
                if (!S2.a() && !S2.b() && !S2.c()) {
                    TL_iv.PageBlock pageBlock = S2.b;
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
                            ArrayList arrayList = this.g0;
                            size = arrayList.size();
                            i2 = 0;
                            while (i2 < size) {
                                Object obj = arrayList.get(i2);
                                i2++;
                                jn9 jn9Var = (jn9) obj;
                                int intValue = ((Integer) jn9Var.getTag()).intValue();
                                jn9Var.setSelected(i == intValue);
                                if (i == intValue) {
                                    jn9Var.setEnabled(true);
                                    if (S2 == null) {
                                        jn9Var.a();
                                    } else if (i == 1) {
                                        TL_iv.PageBlock pageBlock2 = S2.b;
                                        if (pageBlock2 instanceof TL_iv.pageBlockHeading1) {
                                            jn9Var.e(R.drawable.iv_h1);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockHeading2) {
                                            jn9Var.e(R.drawable.iv_h2);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockHeading3) {
                                            jn9Var.e(R.drawable.iv_h3);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockHeading4) {
                                            jn9Var.e(R.drawable.iv_h4);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockHeading5) {
                                            jn9Var.e(R.drawable.iv_h5);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockHeading6) {
                                            jn9Var.e(R.drawable.iv_h6);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockPreformatted) {
                                            jn9Var.e(R.drawable.iv_code);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockBlockquote) {
                                            jn9Var.e(R.drawable.iv_quote);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockPullquote) {
                                            jn9Var.e(R.drawable.iv_pullquote);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockFooter) {
                                            jn9Var.e(R.drawable.iv_footer);
                                        } else {
                                            jn9Var.a();
                                        }
                                    } else if (i == 2) {
                                        if (S2.a()) {
                                            jn9Var.e(R.drawable.iv_todo);
                                        } else if (S2.c()) {
                                            jn9Var.e(R.drawable.iv_ordered_list);
                                        } else {
                                            jn9Var.a();
                                        }
                                    } else if (i == 8) {
                                        jn9Var.e(R.drawable.iv_details);
                                    } else {
                                        jn9Var.a();
                                    }
                                } else {
                                    jn9Var.setEnabled(i != 4);
                                    jn9Var.a();
                                }
                            }
                        }
                    }
                }
                i = 2;
                ArrayList arrayList2 = this.g0;
                size = arrayList2.size();
                i2 = 0;
                while (i2 < size) {
                }
            }
            i = 0;
            ArrayList arrayList22 = this.g0;
            size = arrayList22.size();
            i2 = 0;
            while (i2 < size) {
            }
        }
        i = 4;
        ArrayList arrayList222 = this.g0;
        size = arrayList222.size();
        i2 = 0;
        while (i2 < size) {
        }
    }

    public final void C0(int i, boolean z) {
        if (this.L0 == i) {
            return;
        }
        this.L0 = i;
        LinearLayout linearLayout = this.b0;
        if (z) {
            linearLayout.setVisibility(0);
            ViewPropertyAnimator duration = this.b0.animate().alpha(this.L0 == 0 ? 1.0f : 0.0f).scaleX(this.L0 == 0 ? 1.0f : 0.8f).scaleY(this.L0 == 0 ? 1.0f : 0.8f).translationY(this.L0 == 0 ? 0.0f : pl.M(30.0f)).setDuration(420L);
            j63 j63Var = j63.h;
            duration.setInterpolator(j63Var).withEndAction(new wm9(this, (byte) 1)).start();
            this.i0.setVisibility(0);
            this.i0.animate().alpha(this.L0 == 1 ? 1.0f : 0.0f).scaleX(this.L0 == 1 ? 1.0f : 0.8f).scaleY(this.L0 == 1 ? 1.0f : 0.8f).translationY(this.L0 == 1 ? 0.0f : pl.M(30.0f)).setDuration(420L).setInterpolator(j63Var).withEndAction(new wm9(this, (byte) 2)).start();
            this.w0.setVisibility(0);
            this.w0.animate().alpha(this.L0 == 2 ? 1.0f : 0.0f).scaleX(this.L0 == 2 ? 1.0f : 0.8f).scaleY(this.L0 == 2 ? 1.0f : 0.8f).setDuration(420L).setInterpolator(j63Var).withEndAction(new wm9(this, (byte) 3)).start();
            return;
        }
        linearLayout.setVisibility(i == 0 ? 0 : 8);
        this.b0.setAlpha(i == 0 ? 1.0f : 0.0f);
        this.b0.setScaleX(i == 0 ? 1.0f : 0.8f);
        this.b0.setScaleY(i == 0 ? 1.0f : 0.8f);
        this.b0.setTranslationY(i == 0 ? 0.0f : pl.M(30.0f));
        this.i0.setVisibility(i == 1 ? 0 : 8);
        this.i0.setAlpha(i == 1 ? 1.0f : 0.0f);
        this.i0.setScaleX(i == 1 ? 1.0f : 0.8f);
        this.i0.setScaleY(i == 1 ? 1.0f : 0.8f);
        this.i0.setTranslationY(i == 1 ? 0.0f : pl.M(30.0f));
        this.w0.setVisibility(i != 2 ? 8 : 0);
        this.w0.setAlpha(i == 2 ? 1.0f : 0.0f);
        this.w0.setScaleX(i == 2 ? 1.0f : 0.8f);
        this.w0.setScaleY(i == 2 ? 1.0f : 0.8f);
    }

    public final void D0() {
        boolean z;
        boolean z2;
        int max;
        int max2;
        mtb textSelectionHelper = this.Q.getTextSelectionHelper();
        ArrayList arrayList = this.m0;
        if (arrayList.isEmpty() || textSelectionHelper == null || !textSelectionHelper.w()) {
            return;
        }
        jn9 jn9Var = this.v0;
        boolean z3 = false;
        if (jn9Var != null) {
            dp9 dp9Var = this.Q;
            int[] J4 = dp9Var.J4();
            jn9Var.setSelected(J4 != null && dp9Var.J3(J4[0], J4[1]));
        }
        boolean N3 = this.Q.N3();
        dp9 dp9Var2 = this.Q;
        if (N3) {
            mtb textSelectionHelper2 = dp9Var2.getTextSelectionHelper();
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
                jn9 jn9Var2 = (jn9) obj;
                jn9Var2.setSelected(this.Q.M3(((Integer) jn9Var2.getTag()).intValue(), i, i2, i4, i3, i5));
            }
            boolean z4 = i2 == i3;
            tm9 W4 = z4 ? this.Q.W4(i, i2) : null;
            int max3 = Math.max(0, Math.min(i4, i5));
            int max4 = W4 == null ? 0 : Math.max(0, Math.min(Math.max(i4, i5), W4.length()));
            jn9 jn9Var3 = this.r0;
            if (jn9Var3 != null) {
                jn9Var3.setSelected(W4 != null && max3 < max4 && bt9.h(W4.getText(), max3, max4));
            }
            jn9 jn9Var4 = this.t0;
            if (jn9Var4 != null) {
                if (W4 != null && max3 < max4 && bt9.g(W4.getText(), max3, max4)) {
                    z3 = true;
                }
                jn9Var4.setSelected(z3);
            }
            x0(true);
            y0(z4, this.Q.m2());
            return;
        }
        if (dp9Var2.y3()) {
            mtb textSelectionHelper3 = this.Q.getTextSelectionHelper();
            tm9 u2 = this.Q.u2(textSelectionHelper3.p0);
            int i7 = textSelectionHelper3.r0;
            int i8 = textSelectionHelper3.u0;
            if (u2 == null) {
                max2 = 0;
                max = 0;
            } else {
                max = Math.max(0, Math.min(Math.min(i7, i8), u2.length()));
                max2 = Math.max(0, Math.min(Math.max(i7, i8), u2.length()));
            }
            int size2 = arrayList.size();
            int i9 = 0;
            while (i9 < size2) {
                Object obj2 = arrayList.get(i9);
                i9++;
                jn9 jn9Var5 = (jn9) obj2;
                jn9Var5.setSelected((u2 == null || max >= max2 || (u2.c(max, max2) & ((Integer) jn9Var5.getTag()).intValue()) == 0) ? false : true);
            }
            jn9 jn9Var6 = this.r0;
            if (jn9Var6 != null) {
                jn9Var6.setSelected(u2 != null && max < max2 && bt9.h(u2.getText(), max, max2));
            }
            jn9 jn9Var7 = this.t0;
            if (jn9Var7 != null) {
                if (u2 != null && max < max2 && bt9.g(u2.getText(), max, max2)) {
                    z3 = true;
                }
                jn9Var7.setSelected(z3);
            }
            x0(true);
            y0(true, this.Q.m2());
            return;
        }
        int i10 = textSelectionHelper.p0;
        int i11 = textSelectionHelper.s0;
        int i12 = textSelectionHelper.r0;
        int i13 = textSelectionHelper.u0;
        boolean z5 = i10 >= 0 && i11 >= 0 && i11 >= i10 && i11 < this.Q.x4.size();
        int size3 = arrayList.size();
        int i14 = 0;
        while (i14 < size3) {
            int i15 = i14 + 1;
            jn9 jn9Var8 = (jn9) arrayList.get(i14);
            jn9Var8.setSelected(z5 && this.Q.L3(((Integer) jn9Var8.getTag()).intValue(), i10, i12, i11, i13));
            i14 = i15;
        }
        x0(!this.Q.K3());
        jn9 jn9Var9 = this.r0;
        if (jn9Var9 != null) {
            if (z5) {
                Editable P4 = this.Q.P4(i10, i12, i11, i13);
                if (P4 == null ? false : bt9.h(P4, Math.max(0, Math.min(i12, i13)), Math.max(i12, i13))) {
                    z2 = true;
                    jn9Var9.setSelected(z2);
                }
            }
            z2 = false;
            jn9Var9.setSelected(z2);
        }
        jn9 jn9Var10 = this.t0;
        if (jn9Var10 != null) {
            if (z5) {
                Editable P42 = this.Q.P4(i10, i12, i11, i13);
                if (P42 == null ? false : bt9.g(P42, Math.max(0, Math.min(i12, i13)), Math.max(i12, i13))) {
                    z = true;
                    jn9Var10.setSelected(z);
                }
            }
            z = false;
            jn9Var10.setSelected(z);
        }
        if (z5 && i10 == i11) {
            z3 = true;
        }
        y0(z3, this.Q.m2());
    }

    public final void E0() {
        boolean s2 = this.Q.s2();
        rn9 rn9Var = this.Q.R3;
        boolean z = (rn9Var == null || rn9Var.c.isEmpty()) ? false : true;
        ImageView imageView = this.W;
        if (imageView != null) {
            imageView.setEnabled(s2);
            this.W.setAlpha(s2 ? 1.0f : 0.35f);
        }
        ImageView imageView2 = this.X;
        if (imageView2 != null) {
            imageView2.setEnabled(z);
            this.X.setAlpha(z ? 1.0f : 0.35f);
        }
    }

    public final void F0() {
        int i = 0;
        boolean z = (kh7.s1(this.currentAccount).E4() || nic.h(this.currentAccount).p()) ? false : true;
        ArrayList arrayList = this.O;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((jn9) obj).setPremiumLocked(z);
        }
    }

    public final void G0() {
        if (this.z0 == null) {
            return;
        }
        boolean O3 = this.Q.O3();
        this.z0.setEnabled(O3);
        xq8.s(this.z0.animate(), O3 ? 1.0f : 0.5f, 150L);
    }

    public final jn9 Z(int i, int i2, boolean z) {
        jn9 jn9Var = new jn9(i, getResourceProvider(), this.f0.getContext());
        if (z) {
            jn9Var.d();
            this.O.add(jn9Var);
        }
        jn9Var.setTag(Integer.valueOf(i2));
        jn9Var.setContentDescription(d0(i2));
        this.g0.add(jn9Var);
        LinearLayout linearLayout = this.f0;
        linearLayout.addView(jn9Var, j0f.t(38, 38, 16, linearLayout.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
        return jn9Var;
    }

    public final void a0(Context context, int i, int i2, boolean z) {
        jn9 jn9Var = new jn9(i, getResourceProvider(), context);
        if (z) {
            jn9Var.d();
            this.O.add(jn9Var);
        }
        jn9Var.setTag(Integer.valueOf(i2));
        jn9Var.setContentDescription(f0(i2));
        jn9Var.setOnClickListener(new w0(this, i2, (byte) 24));
        this.m0.add(jn9Var);
        LinearLayout linearLayout = this.j0;
        linearLayout.addView(jn9Var, j0f.t(38, 38, 16, linearLayout.getChildCount() > 0 ? 2 : 0, 0, 0, 0));
    }

    public final void b0(boolean z) {
        ValueAnimator valueAnimator = this.Q0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.Q0 = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.R0, z ? 1.0f : 0.0f);
        this.Q0 = ofFloat;
        ofFloat.addUpdateListener(new ym9(this, (byte) 1));
        this.Q0.setInterpolator(j63.h);
        this.Q0.setDuration(250L);
        this.Q0.start();
    }

    public final void c0() {
        FrameLayout.LayoutParams layoutParams;
        s44 s44Var = this.B0;
        if (s44Var == null || (layoutParams = (FrameLayout.LayoutParams) s44Var.getLayoutParams()) == null) {
            return;
        }
        int round = Math.round((((this.P == null ? g0() : Math.max(g0(), ((r2.getMeasuredHeight() - this.P.getPaddingTop()) - pl.M(240.0f)) - this.U0)) - r1) * this.R0) + g0());
        if (layoutParams.height != round) {
            layoutParams.height = round;
            this.B0.setLayoutParams(layoutParams);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 0;
        this.actionBar.setCastShadows(false);
        this.actionBar.setAddToContainer(false);
        ArrayList arrayList = this.O;
        arrayList.clear();
        this.P = new hn9(this, context);
        byte b2 = 1;
        setHasOwnBackground(true);
        this.P.setFocusable(true);
        this.P.setFocusableInTouchMode(true);
        if (Build.VERSION.SDK_INT >= 26) {
            this.P.setDefaultFocusHighlightEnabled(false);
        }
        this.F0 = kh7.d1().getInt("kbd_height", pl.M(200.0f));
        this.G0 = kh7.d1().getInt("kbd_height_land3", pl.M(200.0f));
        an9 an9Var = new an9();
        this.I0 = an9Var;
        this.P.r.add(an9Var);
        dp9 dp9Var = new dp9(context, this.currentAccount, getResourceProvider(), new e59((Object) this, (byte) 6));
        this.Q = dp9Var;
        dp9Var.setFileRefParentObject(this.r);
        this.P.addView(this.Q, j0f.e(-1, -1, rt7.D1));
        this.P.addView(this.Q.getOverlayView(), j0f.c(-1.0f, -1));
        TL_iv.RichMessage richMessage = this.b;
        if (richMessage != null) {
            dp9 dp9Var2 = this.Q;
            ArrayList arrayList2 = dp9Var2.t3;
            dp9Var2.s3 = richMessage;
            dp9.Y2(arrayList2, richMessage.blocks, dp9Var2.u3);
            dp9Var2.Y3();
            for (int i = 0; i < arrayList2.size(); i++) {
                dp9Var2.C4((kl0) arrayList2.get(i));
            }
            dp9Var2.g3.O(false);
        } else {
            String str = this.f;
            if (str != null) {
                dp9 dp9Var3 = this.Q;
                CharSequence charSequence = this.h;
                CharSequence charSequence2 = this.n;
                HashMap hashMap = dp9Var3.u3;
                ArrayList arrayList3 = dp9Var3.t3;
                if (!TextUtils.isEmpty(charSequence)) {
                    dp9.Y2(arrayList3, iq9.b(charSequence), hashMap);
                }
                arrayList3.addAll(dp9Var3.D4(kp9.z(str, hashMap)));
                if (!TextUtils.isEmpty(charSequence2)) {
                    dp9.Y2(arrayList3, iq9.b(charSequence2), hashMap);
                }
                dp9Var3.Y3();
                dp9Var3.g3.O(false);
            } else {
                Editable editable = this.a;
                if (editable != null) {
                    this.Q.setInitialText(editable);
                }
            }
        }
        rn9 rn9Var = this.Q.R3;
        if (rn9Var != null) {
            rn9Var.j();
        }
        View view = new View(context);
        this.R = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i2 = lvb.d6;
        view.setBackground(new GradientDrawable(orientation, new int[]{getThemedColor(i2), lvb.p1(0.0f, getThemedColor(i2))}));
        this.P.addView(this.R, j0f.e(-1, 68, 55));
        View view2 = new View(context);
        this.S = view2;
        view2.setBackground(new GradientDrawable(orientation, new int[]{lvb.p1(0.0f, getThemedColor(i2)), getThemedColor(i2)}));
        this.P.addView(this.S, j0f.e(-1, 68, 87));
        FrameLayout frameLayout = new FrameLayout(context);
        this.T = frameLayout;
        frameLayout.setClipChildren(false);
        this.T.setClipToPadding(false);
        this.P.addView(this.T, j0f.e(-1, 68, 55));
        ImageView imageView = new ImageView(context);
        this.U = imageView;
        imageView.setImageResource(R.drawable.ic_ab_back);
        ImageView imageView2 = this.U;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        ImageView imageView3 = this.U;
        int themedColor = getThemedColor(i2);
        int themedColor2 = getThemedColor(i2);
        int i3 = lvb.i6;
        imageView3.setBackground(new mn9(lvb.Z(themedColor, lvb.v(themedColor2, getThemedColor(i3)), pl.M(22.0f), pl.M(22.0f))));
        ImageView imageView4 = this.U;
        int i4 = lvb.G6;
        hvb resourceProvider = getResourceProvider();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        jwb.s(imageView4, i4, resourceProvider, mode);
        x6f.a(this.U);
        this.U.setContentDescription(ag6.M0(2131754874, null));
        this.U.setOnClickListener(new vm9(this, (byte) 2));
        this.T.addView(this.U, j0f.d(44, 44.0f, 51, 8.0f, 8.0f, 8.0f, 8.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.V = linearLayout;
        linearLayout.setOrientation(0);
        this.V.setBackground(new mn9(lvb.b0(pl.M(22.0f), getThemedColor(i2))));
        this.T.addView(this.V, j0f.d(82, 44.0f, 53, 8.0f, 8.0f, 8.0f, 8.0f));
        ImageView imageView5 = new ImageView(context);
        this.W = imageView5;
        imageView5.setImageResource(R.drawable.iv_undo);
        this.W.setScaleType(scaleType);
        jwb.R(this.W, lvb.f0(getThemedColor(i3), 1, -1), null, jwb.M(i3), getResourceProvider());
        jwb.s(this.W, i4, getResourceProvider(), mode);
        x6f.a(this.W);
        this.W.setContentDescription(ag6.M0(2131743483, null));
        this.W.setOnClickListener(new vm9(this, (byte) 3));
        this.V.addView(this.W, j0f.r(41, 41, 16));
        ImageView imageView6 = new ImageView(context);
        this.X = imageView6;
        imageView6.setImageResource(R.drawable.iv_redo);
        this.X.setScaleType(scaleType);
        jwb.R(this.X, lvb.f0(getThemedColor(i3), 1, -1), null, jwb.M(i3), getResourceProvider());
        jwb.s(this.X, i4, getResourceProvider(), mode);
        x6f.a(this.X);
        this.X.setContentDescription(ag6.M0(2131746016, null));
        this.X.setOnClickListener(new vm9(this, (byte) 4));
        this.V.addView(this.X, j0f.r(41, 41, 16));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.Z = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.Z.setClipToPadding(false);
        this.P.addView(this.Z, j0f.e(-1, rt7.p2, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.a0 = frameLayout3;
        frameLayout3.setClipChildren(false);
        this.a0.setClipToPadding(false);
        this.Z.addView(this.a0, j0f.e(-1, rt7.p2, 87));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.b0 = linearLayout2;
        linearLayout2.setClipToPadding(false);
        this.b0.setClipChildren(false);
        this.b0.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
        this.a0.addView(this.b0, j0f.e(-1, 60, 87));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.Y = frameLayout4;
        this.a0.addView(frameLayout4, j0f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 60.0f));
        ImageView imageView7 = new ImageView(context);
        this.d0 = imageView7;
        imageView7.setImageDrawable(new pc(context));
        this.d0.setScaleType(scaleType);
        jwb.s(this.d0, i4, getResourceProvider(), mode);
        this.d0.setBackground(new mn9(lvb.Z(getThemedColor(i2), lvb.v(getThemedColor(i2), getThemedColor(i3)), pl.M(22.0f), pl.M(22.0f))));
        this.b0.addView(this.d0, j0f.q(44, 44, 0.0f, 19, 0, 0, 8, 0));
        x6f.a(this.d0);
        this.d0.setContentDescription(ag6.M0(2131755003, null));
        this.d0.setOnClickListener(new vm9(this, (byte) 5));
        FrameLayout frameLayout5 = new FrameLayout(context);
        frameLayout5.setClipToPadding(false);
        frameLayout5.setClipChildren(false);
        FrameLayout frameLayout6 = new FrameLayout(context);
        frameLayout6.setBackground(new mn9(lvb.b0(pl.M(22.0f), getThemedColor(i2))));
        frameLayout5.addView(frameLayout6, j0f.e(-2, 44, 81));
        yb4 yb4Var = new yb4(context, (byte) 1);
        this.e0 = yb4Var;
        yb4Var.setClipToOutline(true);
        this.e0.setOutlineProvider(new gj((byte) 13));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.f0 = linearLayout3;
        linearLayout3.setPadding(pl.M(2.0f), 0, pl.M(2.0f), 0);
        this.f0.setOrientation(0);
        this.e0.addView(this.f0);
        frameLayout6.addView(this.e0, j0f.c(-1.0f, -1));
        j02 j02Var = new j02(context, 24);
        this.c0 = j02Var;
        j02Var.setPadding(pl.M(7.0f), pl.M(7.0f), pl.M(7.0f), pl.M(7.0f));
        jwb.s(this.c0, i4, getResourceProvider(), mode);
        jwb.R(this.c0, lvb.Z(getThemedColor(i2), getThemedColor(i3), pl.M(20.0f), pl.M(20.0f)), jwb.M(i2), jwb.M(i3), getResourceProvider());
        this.c0.j(h02.e, false);
        this.f0.addView(this.c0, j0f.r(38, 38, 16));
        x6f.a(this.c0);
        this.c0.setContentDescription(ag6.M0(2131754880, null));
        this.c0.setOnClickListener(new vm9(this, (byte) 6));
        byte b3 = 7;
        Z(R.drawable.iv_text, 1, false).setOnClickListener(new o39(this, context, b3));
        Z(R.drawable.iv_lists, 2, true).setOnClickListener(new vm9(this, b3));
        Z(R.drawable.iv_table, 4, true).setOnClickListener(new vm9(this, (byte) 8));
        Z(R.drawable.iv_math, 7, true).setOnClickListener(new vm9(this, (byte) 9));
        ImageView imageView8 = new ImageView(context);
        this.h0 = imageView8;
        imageView8.setImageResource(R.drawable.outline_poll_attach_24);
        this.h0.setScaleType(scaleType);
        jwb.s(this.h0, i4, getResourceProvider(), mode);
        jwb.R(this.h0, lvb.Z(getThemedColor(i2), getThemedColor(i3), pl.M(20.0f), pl.M(20.0f)), jwb.M(i2), jwb.M(i3), getResourceProvider());
        this.f0.addView(this.h0, j0f.t(38, 38, 16, 2, 0, 0, 0));
        x6f.a(this.h0);
        this.h0.setContentDescription(ag6.M0(2131754917, null));
        this.h0.setOnClickListener(new vm9(this, (byte) 11));
        this.b0.addView(frameLayout5, j0f.l(1.0f, 0, 44));
        zvb zvbVar = new zvb((byte) 13, context, this);
        this.i0 = zvbVar;
        zvbVar.setOrientation(0);
        this.i0.setClipToPadding(false);
        this.i0.setClipChildren(false);
        this.i0.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
        this.Z.addView(this.i0, j0f.e(-2, 60, 81));
        FrameLayout frameLayout7 = new FrameLayout(context);
        this.w0 = frameLayout7;
        frameLayout7.setClipChildren(false);
        this.w0.setClipToPadding(false);
        this.w0.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
        this.Z.addView(this.w0, j0f.e(80, 60, 81));
        x89 x89Var = new x89(context);
        this.x0 = x89Var;
        x89Var.f(R.raw.group_pip_delete_icon, pl.M(16.0f), pl.M(16.0f), null);
        u89 animatedDrawable = this.x0.getAnimatedDrawable();
        if (animatedDrawable != null) {
            animatedDrawable.h = true;
            animatedDrawable.G(0);
            animatedDrawable.L(0);
        }
        this.x0.setScaleType(scaleType);
        jwb.s(this.x0, i4, getResourceProvider(), mode);
        this.x0.setBackground(new mn9(lvb.b0(pl.M(22.0f), getThemedColor(i2))));
        this.w0.addView(this.x0, j0f.e(-1, -1, rt7.D1));
        FrameLayout frameLayout8 = new FrameLayout(context);
        frameLayout8.setBackground(new mn9(lvb.b0(pl.M(22.0f), getThemedColor(i2))));
        this.i0.addView(frameLayout8, j0f.c(44.0f, -2));
        in9 in9Var = new in9(this, context);
        this.k0 = in9Var;
        in9Var.setHorizontalScrollBarEnabled(false);
        this.k0.setClipToOutline(true);
        byte b4 = 14;
        this.k0.setOutlineProvider(new gj(b4));
        frameLayout8.addView(this.k0, j0f.c(-1.0f, -1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.j0 = linearLayout4;
        linearLayout4.setOrientation(0);
        this.j0.setPadding(pl.M(2.0f), 0, pl.M(2.0f), 0);
        this.k0.addView(this.j0, new FrameLayout.LayoutParams(-2, -1));
        a0(context, R.drawable.formatting_bold, 1, false);
        a0(context, R.drawable.formatting_italic, 2, false);
        a0(context, R.drawable.formatting_underline, 16, false);
        a0(context, R.drawable.formatting_strikethrough, 8, false);
        a0(context, R.drawable.formatting_spoiler, 256, false);
        a0(context, R.drawable.iv_code, 4, false);
        a0(context, R.drawable.formatting_marked, 65536, true);
        a0(context, R.drawable.iv_sub, TLObject.FLAG_14, true);
        a0(context, R.drawable.iv_super, 32768, true);
        jn9 jn9Var = new jn9(R.drawable.iv_quote, getResourceProvider(), context);
        this.v0 = jn9Var;
        jn9Var.setContentDescription(ag6.M0(2131746114, null));
        this.v0.setOnClickListener(new vm9(this, (byte) 12));
        LinearLayout linearLayout5 = this.j0;
        linearLayout5.addView(this.v0, j0f.t(38, 38, 16, linearLayout5.getChildCount() > 0 ? 2 : 0, 0, 0, 0));
        jn9 jn9Var2 = new jn9(R.drawable.iv_button, getResourceProvider(), context);
        this.s0 = jn9Var2;
        jn9Var2.setContentDescription(ag6.M0(2131745682, null));
        this.s0.setOnClickListener(new vm9(this, (byte) 13));
        LinearLayout linearLayout6 = this.j0;
        linearLayout6.addView(this.s0, j0f.t(38, 38, 16, linearLayout6.getChildCount() > 0 ? 2 : 0, 0, 0, 0));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.o0 = linearLayout7;
        linearLayout7.setOrientation(0);
        this.o0.setPadding(pl.M(2.0f), 0, pl.M(2.0f), 0);
        this.o0.setBackground(new mn9(lvb.b0(pl.M(22.0f), getThemedColor(i2))));
        this.i0.addView(this.o0, j0f.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        jn9 jn9Var3 = new jn9(R.drawable.media_link_24, getResourceProvider(), context);
        this.r0 = jn9Var3;
        jn9Var3.setContentDescription(ag6.M0(2131751701, null));
        this.r0.setOnClickListener(new vm9(this, b4));
        this.o0.addView(this.r0, j0f.r(38, 38, 16));
        jn9 jn9Var4 = new jn9(R.drawable.msg_calendar2, getResourceProvider(), context);
        this.t0 = jn9Var4;
        jn9Var4.setContentDescription(ag6.M0(2131754857, null));
        this.t0.setOnClickListener(new vm9(this, (byte) 15));
        this.o0.addView(this.t0, j0f.r(38, 38, 16));
        LinearLayout linearLayout8 = new LinearLayout(context);
        this.p0 = linearLayout8;
        linearLayout8.setOrientation(0);
        this.p0.setPadding(pl.M(2.0f), 0, pl.M(2.0f), 0);
        this.p0.setBackground(new mn9(lvb.b0(pl.M(22.0f), getThemedColor(i2))));
        this.i0.addView(this.p0, j0f.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        jn9 jn9Var5 = new jn9(R.drawable.iv_math, getResourceProvider(), context);
        this.u0 = jn9Var5;
        jn9Var5.d();
        arrayList.add(this.u0);
        this.u0.setContentDescription(ag6.M0(2131754859, null));
        this.u0.setOnClickListener(new vm9(this, (byte) 16));
        this.p0.addView(this.u0, j0f.r(38, 38, 16));
        LinearLayout linearLayout9 = new LinearLayout(context);
        this.n0 = linearLayout9;
        linearLayout9.setOrientation(0);
        this.n0.setPadding(pl.M(2.0f), 0, pl.M(2.0f), 0);
        this.n0.setBackground(new mn9(lvb.b0(pl.M(22.0f), getThemedColor(i2))));
        this.i0.addView(this.n0, 0, j0f.d(-2, 44.0f, 80, 0.0f, 0.0f, 8.0f, 0.0f));
        jn9 jn9Var6 = new jn9(0, getResourceProvider(), context);
        this.q0 = jn9Var6;
        jn9Var6.setImageDrawable(new pc(context));
        this.q0.setContentDescription(ag6.M0(2131755003, null));
        this.q0.setOnClickListener(new vm9(this, b));
        this.n0.addView(this.q0, j0f.r(38, 38, 16));
        bk3 bk3Var = new bk3(this, context, this.r != null ? R.drawable.input_done : i0() ? R.drawable.input_schedule : R.drawable.send_plane_24, getResourceProvider());
        this.z0 = bk3Var;
        bk3Var.setBackground(new mn9(lvb.b0(pl.M(22.0f), getThemedColor(lvb.Pe))));
        x6f.a(this.z0);
        this.b0.addView(this.z0, j0f.q(44, 44, 0.0f, 5, 8, 0, 0, 0));
        this.z0.setContentDescription(ag6.M0(2131745312, null));
        this.z0.setOnClickListener(new vm9(this, b2));
        this.z0.setOnLongClickListener(new mt(this, (byte) 13));
        bk3 bk3Var2 = this.z0;
        if (bk3Var2 != null) {
            bk3Var2.setLocked(j0());
        }
        this.P.setPadding(0, pl.m, 0, 0);
        e0();
        C0(0, false);
        E0();
        this.P.getViewTreeObserver().addOnGlobalFocusChangeListener(new d92(this, (byte) 2));
        F0();
        if (this.e) {
            this.Q.E2();
            this.e = false;
        }
        hn9 hn9Var = this.P;
        this.fragmentView = hn9Var;
        return hn9Var;
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.k5) {
            bk3 bk3Var = this.z0;
            if (bk3Var != null) {
                bk3Var.setLocked(j0());
            }
            F0();
        }
    }

    public final void e0() {
        FrameLayout.LayoutParams layoutParams;
        s44 s44Var = this.B0;
        if (s44Var != null && (layoutParams = (FrameLayout.LayoutParams) s44Var.getLayoutParams()) != null) {
            int i = layoutParams.bottomMargin;
            int i2 = this.U0;
            if (i != i2) {
                layoutParams.bottomMargin = i2;
                this.B0.setLayoutParams(layoutParams);
            }
        }
        c0();
        int max = Math.max(Math.max(this.E0, this.U0), this.V0);
        this.Q.setPadding(0, pl.M(60.0f), 0, pl.M(110.0f) + max);
        dp9 dp9Var = this.Q;
        int i3 = this.U0;
        int i4 = this.V0;
        int i5 = this.E0;
        dp9Var.W3 = i3;
        dp9Var.X3 = i4;
        dp9Var.Y3 = i5;
        this.Z.setTranslationY(-max);
        this.S.setTranslationY(r0 + this.U0);
    }

    public final int g0() {
        Point point = pl.q;
        int i = point.x > point.y ? this.G0 : this.F0;
        return i <= 0 ? pl.M(200.0f) : i;
    }

    public final void h0(boolean z) {
        if (this.D0) {
            this.D0 = false;
            s44 s44Var = this.B0;
            if (s44Var != null) {
                s44Var.r(false);
                this.B0.y();
            }
        }
        ValueAnimator valueAnimator = this.Q0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.Q0 = null;
        }
        this.R0 = 0.0f;
        this.S0 = null;
        s44 s44Var2 = this.B0;
        if (s44Var2 != null) {
            s44Var2.setTranslationY(0.0f);
            this.B0.setVisibility(8);
        }
        if (this.C0 || this.E0 != 0) {
            this.C0 = false;
            this.E0 = 0;
            e0();
        }
        j02 j02Var = this.c0;
        if (j02Var != null) {
            j02Var.j(h02.e, z);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean hideKeyboardOnShow() {
        return false;
    }

    public final boolean i0() {
        bw1 bw1Var;
        return this.r == null && (bw1Var = this.K) != null && bw1Var.W7();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        dp9 dp9Var = this.Q;
        if (dp9Var == null || !dp9Var.v3.w()) {
            return super.isSwipeBackEnabled(motionEvent);
        }
        return false;
    }

    public final boolean j0() {
        if (kh7.s1(this.currentAccount).E4() || nic.h(this.currentAccount).p()) {
            return false;
        }
        dp9 dp9Var = this.Q;
        return iq9.d(dp9Var.t3, dp9Var.u3);
    }

    public final void k0(Context context, View view) {
        ny5 ny5Var = this.y0;
        if (ny5Var != null) {
            ny5Var.v();
            this.y0 = null;
        }
        final byte b = 0;
        final byte b2 = 1;
        boolean z = (kh7.s1(this.currentAccount).E4() || nic.h(this.currentAccount).p()) ? false : true;
        final kl0 S2 = this.Q.S2();
        final ny5 L = ny5.L(this, view);
        L.g0 = true;
        ny5 M = L.M();
        byte b3 = 10;
        M.b(R.drawable.ic_ab_back, ag6.M0(2131753741, null), new oo1(L, b3), false);
        M.k();
        M.i(S2 != null && (S2.b instanceof TL_iv.pageBlockHeading1), R.drawable.iv_h1, null, ag6.M0(2131754015, null), new Runnable(this) { // from class: zm9
            public final /* synthetic */ nn9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b4 = b;
                ny5 ny5Var2 = L;
                kl0 kl0Var = S2;
                nn9 nn9Var = this.b;
                switch (b4) {
                    case 0:
                        nn9Var.Q.e5(kl0Var, new TL_iv.pageBlockHeading1());
                        ny5Var2.v();
                        break;
                    case 1:
                        nn9Var.Q.e5(kl0Var, new TL_iv.pageBlockHeading2());
                        ny5Var2.v();
                        break;
                    case 2:
                        nn9Var.Q.e5(kl0Var, new TL_iv.pageBlockHeading3());
                        ny5Var2.v();
                        break;
                    case 3:
                        nn9Var.Q.e5(kl0Var, new TL_iv.pageBlockHeading4());
                        ny5Var2.v();
                        break;
                    case 4:
                        nn9Var.Q.e5(kl0Var, new TL_iv.pageBlockHeading5());
                        ny5Var2.v();
                        break;
                    default:
                        nn9Var.Q.e5(kl0Var, new TL_iv.pageBlockHeading6());
                        ny5Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(pl.p1("fonts/mw_bold.ttf"));
        final byte b4 = 2;
        M.B().a.setTextSize(1, tla.R0 + 2);
        M.i(S2 != null && (S2.b instanceof TL_iv.pageBlockHeading2), R.drawable.iv_h2, null, ag6.M0(2131754014, null), new Runnable(this) { // from class: zm9
            public final /* synthetic */ nn9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b2;
                ny5 ny5Var2 = L;
                kl0 kl0Var = S2;
                nn9 nn9Var = this.b;
                switch (b42) {
                    case 0:
                        nn9Var.Q.e5(kl0Var, new TL_iv.pageBlockHeading1());
                        ny5Var2.v();
                        break;
                    case 1:
                        nn9Var.Q.e5(kl0Var, new TL_iv.pageBlockHeading2());
                        ny5Var2.v();
                        break;
                    case 2:
                        nn9Var.Q.e5(kl0Var, new TL_iv.pageBlockHeading3());
                        ny5Var2.v();
                        break;
                    case 3:
                        nn9Var.Q.e5(kl0Var, new TL_iv.pageBlockHeading4());
                        ny5Var2.v();
                        break;
                    case 4:
                        nn9Var.Q.e5(kl0Var, new TL_iv.pageBlockHeading5());
                        ny5Var2.v();
                        break;
                    default:
                        nn9Var.Q.e5(kl0Var, new TL_iv.pageBlockHeading6());
                        ny5Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(pl.p1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, tla.R0 + 1);
        M.i(S2 != null && (S2.b instanceof TL_iv.pageBlockHeading3), R.drawable.iv_h3, null, ag6.M0(2131754013, null), new Runnable(this) { // from class: zm9
            public final /* synthetic */ nn9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b4;
                ny5 ny5Var2 = L;
                kl0 kl0Var = S2;
                nn9 nn9Var = this.b;
                switch (b42) {
                    case 0:
                        nn9Var.Q.e5(kl0Var, new TL_iv.pageBlockHeading1());
                        ny5Var2.v();
                        break;
                    case 1:
                        nn9Var.Q.e5(kl0Var, new TL_iv.pageBlockHeading2());
                        ny5Var2.v();
                        break;
                    case 2:
                        nn9Var.Q.e5(kl0Var, new TL_iv.pageBlockHeading3());
                        ny5Var2.v();
                        break;
                    case 3:
                        nn9Var.Q.e5(kl0Var, new TL_iv.pageBlockHeading4());
                        ny5Var2.v();
                        break;
                    case 4:
                        nn9Var.Q.e5(kl0Var, new TL_iv.pageBlockHeading5());
                        ny5Var2.v();
                        break;
                    default:
                        nn9Var.Q.e5(kl0Var, new TL_iv.pageBlockHeading6());
                        ny5Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(pl.p1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, tla.R0);
        final byte b5 = 3;
        M.i(S2 != null && (S2.b instanceof TL_iv.pageBlockHeading4), R.drawable.iv_h4, null, ag6.M0(2131754012, null), new Runnable(this) { // from class: zm9
            public final /* synthetic */ nn9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b5;
                ny5 ny5Var2 = L;
                kl0 kl0Var = S2;
                nn9 nn9Var = this.b;
                switch (b42) {
                    case 0:
                        nn9Var.Q.e5(kl0Var, new TL_iv.pageBlockHeading1());
                        ny5Var2.v();
                        break;
                    case 1:
                        nn9Var.Q.e5(kl0Var, new TL_iv.pageBlockHeading2());
                        ny5Var2.v();
                        break;
                    case 2:
                        nn9Var.Q.e5(kl0Var, new TL_iv.pageBlockHeading3());
                        ny5Var2.v();
                        break;
                    case 3:
                        nn9Var.Q.e5(kl0Var, new TL_iv.pageBlockHeading4());
                        ny5Var2.v();
                        break;
                    case 4:
                        nn9Var.Q.e5(kl0Var, new TL_iv.pageBlockHeading5());
                        ny5Var2.v();
                        break;
                    default:
                        nn9Var.Q.e5(kl0Var, new TL_iv.pageBlockHeading6());
                        ny5Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(pl.p1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, tla.R0 - 1);
        final byte b6 = 4;
        M.i(S2 != null && (S2.b instanceof TL_iv.pageBlockHeading5), R.drawable.iv_h5, null, ag6.M0(2131754011, null), new Runnable(this) { // from class: zm9
            public final /* synthetic */ nn9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b6;
                ny5 ny5Var2 = L;
                kl0 kl0Var = S2;
                nn9 nn9Var = this.b;
                switch (b42) {
                    case 0:
                        nn9Var.Q.e5(kl0Var, new TL_iv.pageBlockHeading1());
                        ny5Var2.v();
                        break;
                    case 1:
                        nn9Var.Q.e5(kl0Var, new TL_iv.pageBlockHeading2());
                        ny5Var2.v();
                        break;
                    case 2:
                        nn9Var.Q.e5(kl0Var, new TL_iv.pageBlockHeading3());
                        ny5Var2.v();
                        break;
                    case 3:
                        nn9Var.Q.e5(kl0Var, new TL_iv.pageBlockHeading4());
                        ny5Var2.v();
                        break;
                    case 4:
                        nn9Var.Q.e5(kl0Var, new TL_iv.pageBlockHeading5());
                        ny5Var2.v();
                        break;
                    default:
                        nn9Var.Q.e5(kl0Var, new TL_iv.pageBlockHeading6());
                        ny5Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(pl.p1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, tla.R0 - 2);
        final byte b7 = 5;
        M.i(S2 != null && (S2.b instanceof TL_iv.pageBlockHeading6), R.drawable.iv_h6, null, ag6.M0(2131754010, null), new Runnable(this) { // from class: zm9
            public final /* synthetic */ nn9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b7;
                ny5 ny5Var2 = L;
                kl0 kl0Var = S2;
                nn9 nn9Var = this.b;
                switch (b42) {
                    case 0:
                        nn9Var.Q.e5(kl0Var, new TL_iv.pageBlockHeading1());
                        ny5Var2.v();
                        break;
                    case 1:
                        nn9Var.Q.e5(kl0Var, new TL_iv.pageBlockHeading2());
                        ny5Var2.v();
                        break;
                    case 2:
                        nn9Var.Q.e5(kl0Var, new TL_iv.pageBlockHeading3());
                        ny5Var2.v();
                        break;
                    case 3:
                        nn9Var.Q.e5(kl0Var, new TL_iv.pageBlockHeading4());
                        ny5Var2.v();
                        break;
                    case 4:
                        nn9Var.Q.e5(kl0Var, new TL_iv.pageBlockHeading5());
                        ny5Var2.v();
                        break;
                    default:
                        nn9Var.Q.e5(kl0Var, new TL_iv.pageBlockHeading6());
                        ny5Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(pl.p1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, tla.R0 - 3);
        boolean z2 = S2 != null && dp9.E3(S2.b);
        ln9 ln9Var = new ln9(context, R.drawable.iv_h);
        ln9Var.a(z);
        int i = lvb.G8;
        ln9Var.d = i;
        L.i(z2, 0, ln9Var, ag6.M0(2131754016, null), new a20(L, M, b3));
        L.B().a.setTypeface(pl.o());
        L.B().setPadding(pl.M(ag6.a0 ? 18.0f : 9.0f), 0, pl.M(ag6.a0 ? 9.0f : 18.0f), 0);
        L.i(S2 != null && (S2.b instanceof TL_iv.pageBlockParagraph), R.drawable.iv_text2, null, ag6.M0(2131753973, null), new um9(this, S2, b6));
        L.i(S2 != null && (S2.b instanceof TL_iv.pageBlockBlockquote), R.drawable.iv_quote, null, ag6.M0(2131753981, null), new um9(this, S2, (byte) 5));
        boolean z3 = S2 != null && (S2.b instanceof TL_iv.pageBlockPullquote);
        ln9 ln9Var2 = new ln9(context, R.drawable.iv_pullquote);
        ln9Var2.a(z);
        ln9Var2.d = i;
        L.i(z3, 0, ln9Var2, ag6.M0(2131753982, null), new um9(this, S2, b2));
        L.B().setPadding(pl.M(ag6.a0 ? 18.0f : 9.0f), 0, pl.M(ag6.a0 ? 9.0f : 18.0f), 0);
        L.i(S2 != null && (S2.b instanceof TL_iv.pageBlockPreformatted), R.drawable.iv_code, null, ag6.M0(2131754040, null), new um9(this, S2, b4));
        boolean z4 = S2 != null && (S2.b instanceof TL_iv.pageBlockFooter);
        ln9 ln9Var3 = new ln9(context, R.drawable.iv_footer);
        ln9Var3.a(z);
        ln9Var3.d = i;
        L.i(z4, 0, ln9Var3, ag6.M0(2131754017, null), new um9(this, S2, b5));
        L.B().setPadding(pl.M(ag6.a0 ? 18.0f : 9.0f), 0, pl.M(ag6.a0 ? 9.0f : 18.0f), 0);
        L.c0();
        this.y0 = L;
    }

    public final void l0() {
        ro9 ro9Var = this.Q.v3;
        if (ro9Var != null && ro9Var.w()) {
            o0();
        } else {
            new ml9(this.currentAccount, getResourceProvider(), new wm7(this, (byte) 28), getParentActivity()).show();
        }
    }

    public final void m0(e97 e97Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, long j, e97 e97Var2, e97 e97Var3, qv1 qv1Var, boolean z, int i, int i2, vba vbaVar, long j2) {
        int i3 = this.currentAccount;
        if (e97Var == null) {
            kea.Q(k5.a(i3), arrayList, arrayList2, arrayList3, arrayList4, j, e97Var2, e97Var3, qv1Var, z, i, i2, vbaVar, 0L, j2, 0L);
            return;
        }
        k5 a = k5.a(i3);
        bw1 bw1Var = this.K;
        vq3 vq3Var = kea.J;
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
            kea.j(pageBlock2, identityHashMap);
        }
        kea.B(a.a).u(e97Var, richMessage, arrayList4, bw1Var, false);
    }

    public final /* synthetic */ void n0() {
        if (nic.h(this.currentAccount).p()) {
            return;
        }
        showDialog(new mr8((e) this, 43, true));
    }

    public final void o0() {
        uo9 i2 = this.Q.i2();
        if (i2 != null) {
            TL_iv.RichMessage a = i2.a();
            if (a.blocks.isEmpty()) {
                return;
            }
            b1 b1Var = new b1(getParentActivity(), getResourceProvider());
            b1Var.j1(a);
            b1Var.b2 = new jg2(i2, (byte) 20);
            b1Var.show();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        if (i2 == -1) {
            if (i == 21) {
                if (intent == null || intent.getData() == null) {
                    return;
                }
                dp9 dp9Var = this.Q;
                Uri data = intent.getData();
                if (data == null) {
                    dp9Var.getClass();
                    return;
                } else {
                    if (dp9Var.getContext() != null) {
                        Utilities.e.b(new hi9(dp9Var, data, (byte) 5));
                        return;
                    }
                    return;
                }
            }
            if (i == 1 || i == 14) {
                if (intent == null || intent.getData() == null) {
                    return;
                }
                this.Q.f2(intent.getData());
                return;
            }
        }
        super.onActivityResultFragment(i, i2, intent);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        boolean z2 = this.D0;
        if (z2) {
            if (z2) {
                this.D0 = false;
                s44 s44Var = this.B0;
                if (s44Var != null) {
                    s44Var.r(false);
                    this.B0.y();
                }
                b0(false);
                return false;
            }
        } else {
            if (this.C0) {
                h0(true);
                return false;
            }
            if (!this.Q.H2()) {
                return super.onBackPressed(z);
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final AnimatorSet onCustomTransitionAnimation(boolean z, Runnable runnable) {
        if (!z && !this.W0) {
            s0();
            this.W0 = true;
        }
        if (pl.Q1() || this.s == null || this.w == null) {
            return super.onCustomTransitionAnimation(z, runnable);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        ob2 ob2Var = this.s;
        this.y = ob2Var.r;
        byte b = 0;
        ob2Var.e = false;
        ob2Var.invalidate();
        this.w.setAlpha(0.0f);
        this.w.p2.setVisibility(4);
        A0();
        float f = z ? 0.0f : 1.0f;
        this.J = f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
        this.F = true;
        this.P.invalidate();
        ofFloat.addUpdateListener(new ym9(this, b));
        ofFloat.addListener(new ik8((Object) this, (Object) runnable, (byte) 9));
        FrameLayout frameLayout = this.T;
        if (z) {
            Property property = View.ALPHA;
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property, 0.0f, 1.0f);
            FrameLayout frameLayout2 = this.T;
            Property property2 = View.TRANSLATION_Y;
            animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(frameLayout2, (Property<FrameLayout, Float>) property2, -pl.M(16.0f), 0.0f), ObjectAnimator.ofFloat(this.a0, (Property<FrameLayout, Float>) property, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.a0, (Property<FrameLayout, Float>) property2, pl.M(16.0f), 0.0f), ObjectAnimator.ofFloat(this.Q, (Property<dp9, Float>) property, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.R, (Property<View, Float>) property, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.S, (Property<View, Float>) property, 0.0f, 1.0f));
        } else {
            Property property3 = View.ALPHA;
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property3, 0.0f);
            FrameLayout frameLayout3 = this.T;
            Property property4 = View.TRANSLATION_Y;
            animatorSet.playTogether(ofFloat, ofFloat3, ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property4, -pl.M(16.0f)), ObjectAnimator.ofFloat(this.a0, (Property<FrameLayout, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.a0, (Property<FrameLayout, Float>) property4, pl.M(16.0f), 0.0f), ObjectAnimator.ofFloat(this.Q, (Property<dp9, Float>) property3, 1.0f, 0.0f), ObjectAnimator.ofFloat(this.R, (Property<View, Float>) property3, 1.0f, 0.0f), ObjectAnimator.ofFloat(this.S, (Property<View, Float>) property3, 1.0f, 0.0f));
        }
        animatorSet.setDuration(420L);
        animatorSet.setInterpolator(j63.h);
        this.P.post(new nt(animatorSet, (byte) 1));
        return animatorSet;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        rt7.f(this.currentAccount).b(this, rt7.k5);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        an9 an9Var;
        rt7.f(this.currentAccount).n(this, rt7.k5);
        if (!this.W0) {
            s0();
            this.W0 = true;
        }
        bn9 bn9Var = this.O0;
        if (bn9Var != null) {
            this.O0 = null;
            pl.e3(bn9Var);
        }
        eb7 eb7Var = this.P0;
        if (eb7Var != null) {
            eb7Var.g();
            this.P0 = null;
        }
        dp9 dp9Var = this.Q;
        if (dp9Var != null) {
            dp9Var.I2();
        }
        c5c c5cVar = this.A0;
        if (c5cVar != null) {
            c5cVar.a();
        }
        super.onFragmentDestroy();
        s44 s44Var = this.B0;
        if (s44Var != null) {
            s44Var.z();
        }
        hn9 hn9Var = this.P;
        if (hn9Var == null || (an9Var = this.I0) == null) {
            return;
        }
        hn9Var.r.remove(an9Var);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.U0 = i4;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.S.getLayoutParams();
        layoutParams.height = pl.M(68.0f) + this.U0;
        this.S.setLayoutParams(layoutParams);
        e0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final tad onInsetsInternal(View view, tad tadVar) {
        ny5 ny5Var;
        nu5 f = tadVar.a.f(3);
        int i = tadVar.a.f(8).d;
        this.V0 = i;
        int i2 = i - f.d;
        boolean z = this.H0;
        boolean z2 = i2 > pl.M(20.0f);
        this.H0 = z2;
        if (z2 && i2 > pl.M(50.0f) && !pl.E && !pl.Q1()) {
            Point point = pl.q;
            if (point.x > point.y) {
                this.G0 = i2;
                kh7.d1().edit().putInt("kbd_height_land3", this.G0).commit();
            } else {
                this.F0 = i2;
                kh7.d1().edit().putInt("kbd_height", this.F0).commit();
            }
        }
        if (this.H0 && !z && this.C0 && !this.D0) {
            h0(false);
        }
        if (!this.H0 && z && (ny5Var = this.y0) != null) {
            ny5Var.v();
            this.y0 = null;
        }
        onInsets(f.a, f.b, f.c, f.d);
        return tad.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            int i = lvb.d6;
            int themedColor = getThemedColor(i);
            int i2 = lvb.i6;
            int themedColor2 = getThemedColor(i2);
            int i3 = lvb.Pe;
            int themedColor3 = getThemedColor(i3);
            if (this.a1 && themedColor == this.X0 && themedColor2 == this.Y0 && themedColor3 == this.Z0) {
                return;
            }
            this.a1 = true;
            this.X0 = themedColor;
            this.Y0 = themedColor2;
            this.Z0 = themedColor3;
            View view = this.R;
            if (view != null) {
                view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{getThemedColor(i), lvb.p1(0.0f, getThemedColor(i))}));
            }
            View view2 = this.S;
            if (view2 != null) {
                view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{lvb.p1(0.0f, getThemedColor(i)), getThemedColor(i)}));
            }
            ImageView imageView = this.U;
            if (imageView != null) {
                imageView.setBackground(new mn9(lvb.Z(getThemedColor(i), lvb.v(getThemedColor(i), getThemedColor(i2)), pl.M(22.0f), pl.M(22.0f))));
            }
            LinearLayout linearLayout = this.V;
            if (linearLayout != null) {
                linearLayout.setBackground(new mn9(lvb.b0(pl.M(22.0f), getThemedColor(i))));
            }
            ImageView imageView2 = this.d0;
            if (imageView2 != null) {
                imageView2.setBackground(new mn9(lvb.Z(getThemedColor(i), lvb.v(getThemedColor(i), getThemedColor(i2)), pl.M(22.0f), pl.M(22.0f))));
            }
            x89 x89Var = this.x0;
            if (x89Var != null) {
                x89Var.setBackground(new mn9(lvb.b0(pl.M(22.0f), getThemedColor(i))));
            }
            LinearLayout linearLayout2 = this.o0;
            if (linearLayout2 != null) {
                linearLayout2.setBackground(new mn9(lvb.b0(pl.M(22.0f), getThemedColor(i))));
            }
            LinearLayout linearLayout3 = this.p0;
            if (linearLayout3 != null) {
                linearLayout3.setBackground(new mn9(lvb.b0(pl.M(22.0f), getThemedColor(i))));
            }
            LinearLayout linearLayout4 = this.n0;
            if (linearLayout4 != null) {
                linearLayout4.setBackground(new mn9(lvb.b0(pl.M(22.0f), getThemedColor(i))));
            }
            bk3 bk3Var = this.z0;
            if (bk3Var != null) {
                bk3Var.setBackground(new mn9(lvb.b0(pl.M(22.0f), getThemedColor(i3))));
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        dp9 dp9Var;
        int i;
        dp9 dp9Var2;
        super.onTransitionAnimationStart(z, z2);
        if (z && !z2 && (i = this.c) >= 0 && (dp9Var2 = this.Q) != null) {
            int i2 = this.d;
            this.d = -1;
            this.c = -1;
            if (dp9Var2.a2(i, i2)) {
                return;
            }
            dp9Var2.post(new bo9(dp9Var2, i, i2, (byte) 0));
            return;
        }
        if (!z || z2) {
            return;
        }
        if ((this.b == null && this.f == null) || (dp9Var = this.Q) == null || dp9Var.c3()) {
            return;
        }
        dp9Var.post(new b92(dp9Var, (byte) 5));
    }

    public final boolean p0(View view) {
        bw1 bw1Var = this.K;
        if (bw1Var != null && this.r == null && !bw1Var.W7() && this.Q.m3() && !this.Q.o3()) {
            if (!this.Q.O3()) {
                G0();
                return false;
            }
            ArrayList<TL_iv.PageBlock> b3 = this.Q.b3();
            if (!b3.isEmpty()) {
                eb7 eb7Var = this.P0;
                if (eb7Var != null) {
                    eb7Var.f(false);
                    this.P0 = null;
                }
                eb7 eb7Var2 = new eb7(getParentActivity(), getResourceProvider());
                this.P0 = eb7Var2;
                byte b = 5;
                eb7Var2.setOnDismissListener(new rg8(this, b));
                long a = this.K.a();
                e97 e97Var = this.K.F5;
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.id = 0;
                tL_message.out = true;
                tL_message.peer_id = kh7.s1(this.currentAccount).y1(a);
                tL_message.from_id = kh7.s1(this.currentAccount).y1(nic.h(this.currentAccount).e());
                tL_message.flags2 |= TLObject.FLAG_13;
                TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
                tL_message.rich_message = richMessage;
                richMessage.blocks = b3;
                richMessage.photos = this.Q.D2();
                tL_message.rich_message.documents = this.Q.A2();
                if (e97Var != null && !e97Var.p) {
                    TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                    tL_messageReplyHeader.flags |= 16;
                    tL_messageReplyHeader.reply_to_msg_id = e97Var.f1();
                    tL_message.reply_to = tL_messageReplyHeader;
                }
                e97 e97Var2 = new e97(this.currentAccount, tL_message, false, false);
                if (e97Var != null && !e97Var.p) {
                    e97Var2.C = e97Var;
                }
                e97Var2.B0 = true;
                e97Var2.W2 = Boolean.TRUE;
                e97Var2.n0(null);
                e97Var2.w1 = true;
                this.P0.r(tg4.u(e97Var2));
                this.z0.setScaleX(1.0f);
                this.z0.setScaleY(1.0f);
                c02 s = this.P0.s(this.z0, true, new vm9(this, (byte) 10));
                if (s != null) {
                    s.setBackground(new mn9(lvb.b0(pl.M(22.0f), getThemedColor(lvb.Fi))));
                    eb7 eb7Var3 = this.P0;
                    int M = pl.M(44.0f);
                    eb7Var3.p0 = true;
                    eb7Var3.Y = M;
                }
                ny5 K = ny5.K(this, this.z0);
                boolean D = bjc.D(this.K.h());
                if (this.K.M4()) {
                    K.b(R.drawable.msg_calendar2, ag6.M0(D ? 2131745186 : 2131745531, null), new wt((Object) this, a, (byte) 28), false);
                    if (!D && a > 0) {
                        K.b(R.drawable.msg_online, ag6.M0(2131745258, null), new wm9(this, b), false);
                    }
                }
                if (!D) {
                    K.b(R.drawable.input_notify_off, ag6.M0(2131745255, null), new wm9(this, (byte) 6), false);
                }
                K.b0();
                this.P0.q(K);
                this.P0.show();
                try {
                    view.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                return true;
            }
        }
        return false;
    }

    public final void q0(int i, int i2) {
        dp9 dp9Var = this.Q;
        dp9Var.k4 = dp9Var.S2();
        w22 w22Var = new w22(getParentActivity(), this, false, false, true, getResourceProvider());
        w22Var.d3 = new en9(this, w22Var);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = w22Var.p1;
        chatAttachAlertPhotoLayout.setIncludeVideosInGallery(true);
        chatAttachAlertPhotoLayout.getClass();
        ChatAttachAlertPhotoLayout.x0();
        w22Var.X0(1, true);
        w22Var.a0(i);
        w22Var.v4 = new dn9(this, w22Var);
        w22Var.Z0 = new dn9(this, w22Var);
        w22Var.Y0 = new fn9(this, w22Var);
        w22Var.v0();
        if (i2 != 0) {
            w22Var.I0(i2);
        }
        w22Var.u(true, false);
        w22Var.show();
    }

    public final boolean s0() {
        Runnable runnable;
        if (this.K == null || this.r != null || !this.Q.s2()) {
            return false;
        }
        TL_iv.RichMessage k2 = this.N ? null : this.Q.k2();
        if (k2 == null && (runnable = this.M) != null) {
            runnable.run();
        }
        ns1 ns1Var = this.K.a0;
        if (k2 != null && !this.N) {
            dp9 dp9Var = this.Q;
            if (dp9Var.m3() && !iq9.d(dp9Var.t3, dp9Var.u3) && ns1Var != null) {
                SpannableStringBuilder g = iq9.g(this.Q.t3);
                bw1 bw1Var = ns1Var.E3;
                if (ns1Var.F0 == null) {
                    return true;
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(g);
                ux3.m(spannableStringBuilder, ns1Var.F0.getPaint().getFontMetricsInt(), false, null, 0);
                pm[] pmVarArr = (pm[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), pm.class);
                if (pmVarArr != null) {
                    for (pm pmVar : pmVarArr) {
                        pmVar.applyFontMetrics(ns1Var.F0.getPaint().getFontMetricsInt(), em.f());
                    }
                }
                k89.c(spannableStringBuilder);
                if (bw1Var != null) {
                    CharSequence[] charSequenceArr = {new SpannableStringBuilder(spannableStringBuilder)};
                    sw6.d0(ns1Var.R).U1(bw1Var.a(), bw1Var.N5(bw1Var.F5), charSequenceArr[0], sw6.d0(ns1Var.R).Y(charSequenceArr, true, false), null, null, null, 0L, false, false, null);
                }
                ns1Var.setRichDraftPreview(null);
                if (ns1Var.F0.getText() != null) {
                    ns1Var.F0.getText().clear();
                }
                ns1Var.setFieldText(spannableStringBuilder);
                return true;
            }
        }
        sw6 mediaDataController = getMediaDataController();
        long a = this.K.a();
        bw1 bw1Var2 = this.K;
        mediaDataController.U1(a, bw1Var2.N5(bw1Var2.F5), "", null, null, null, null, 0L, false, false, k2);
        TL_iv.RichMessage richMessage = k2;
        if (ns1Var == null) {
            return true;
        }
        ns1Var.setRichDraftPreview(richMessage);
        return true;
    }

    public final tm9 t0() {
        tm9 focusedEditTextOrNull = this.Q.getFocusedEditTextOrNull();
        if (focusedEditTextOrNull == null) {
            tm9 tm9Var = this.S0;
            return tm9Var != null ? tm9Var : this.Q.R2();
        }
        this.S0 = focusedEditTextOrNull;
        this.T0 = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
        return focusedEditTextOrNull;
    }

    public final int u0(tm9 tm9Var) {
        return (tm9Var != this.S0 || this.Q.getFocusedEditTextOrNull() == tm9Var) ? Math.max(0, tm9Var.getSelectionEnd()) : Math.min(this.T0, tm9Var.length());
    }

    public final void v0() {
        byte b = 0;
        if (!j0()) {
            if (i0()) {
                rj.I(getParentActivity(), this.K.a(), new mc9((Object) this, (byte) 3), getResourceProvider());
                return;
            } else {
                w0(0, 0, true);
                return;
            }
        }
        Activity parentActivity = getParentActivity();
        dp9 dp9Var = this.Q;
        Objects.requireNonNull(dp9Var);
        r0(getResourceProvider(), parentActivity, new b92(dp9Var, b), new wm9(this, (byte) 4));
    }

    /* JADX WARN: Type inference failed for: r0v19, types: [bn9] */
    public final void w0(final int i, final int i2, final boolean z) {
        ns1 ns1Var;
        zz1 zz1Var;
        if (j0()) {
            Activity parentActivity = getParentActivity();
            dp9 dp9Var = this.Q;
            Objects.requireNonNull(dp9Var);
            r0(getResourceProvider(), parentActivity, new b92(dp9Var, (byte) 0), new wm9(this, (byte) 4));
            return;
        }
        if (this.K == null || !this.Q.m3() || this.Q.o3()) {
            return;
        }
        if (!this.Q.O3()) {
            G0();
            return;
        }
        if (!kh7.s1(this.currentAccount).E4()) {
            ns1 ns1Var2 = this.K.a0;
            if (ns1Var2 != null) {
                this.N = true;
                Runnable runnable = this.L;
                if (runnable != null) {
                    runnable.run();
                }
                ns1Var2.C1(iq9.g(this.Q.t3), z, i, i2);
                finishFragment();
                return;
            }
            return;
        }
        this.N = true;
        final ArrayList b3 = this.Q.b3();
        if (b3.isEmpty()) {
            return;
        }
        final ArrayList D2 = this.Q.D2();
        final ArrayList A2 = this.Q.A2();
        final ArrayList a = hq9.a(this.currentAccount, b3);
        final long a2 = this.K.a();
        bw1 bw1Var = this.K;
        final e97 e97Var = bw1Var.F5;
        final e97 e97Var2 = bw1Var.m4;
        final qv1 qv1Var = bw1Var.D5;
        final long j7 = bw1Var.j7();
        final vba X6 = this.K.X6();
        final e97 e97Var3 = this.r;
        ?? r0 = new Runnable() { // from class: bn9
            @Override // java.lang.Runnable
            public final void run() {
                nn9.this.m0(e97Var3, b3, D2, A2, a, a2, e97Var, e97Var2, qv1Var, z, i, i2, X6, j7);
            }
        };
        Runnable runnable2 = this.L;
        if (runnable2 != null) {
            runnable2.run();
        }
        if (e97Var3 == null && (ns1Var = this.K.a0) != null && (zz1Var = ns1Var.O3) != null) {
            zz1Var.w(null, z, i, i2, 0L);
        }
        if (i == 0 || e97Var3 != null) {
            r0.run();
            finishFragment();
        } else {
            this.O0 = r0;
            finishFragment();
        }
    }

    public final void x0(boolean z) {
        ArrayList arrayList = this.m0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            jn9 jn9Var = (jn9) obj;
            if (((Integer) jn9Var.getTag()).intValue() == 1) {
                jn9Var.setEnabled(z);
            }
        }
    }

    public final void y0(boolean z, boolean z2) {
        jn9 jn9Var = this.r0;
        if (jn9Var != null) {
            jn9Var.setEnabled(z);
        }
        jn9 jn9Var2 = this.s0;
        if (jn9Var2 != null) {
            jn9Var2.setEnabled(z2);
        }
        jn9 jn9Var3 = this.t0;
        if (jn9Var3 != null) {
            jn9Var3.setEnabled(z);
        }
        jn9 jn9Var4 = this.u0;
        if (jn9Var4 != null) {
            jn9Var4.setEnabled(z);
        }
    }

    public final void z0(boolean z, boolean z2) {
        if (this.K0 == z && z2) {
            return;
        }
        this.K0 = z;
        float f = z ? 1.15f : 1.0f;
        x89 x89Var = this.x0;
        if (z2) {
            x89Var.animate().scaleX(f).scaleY(f).setDuration(180L).setInterpolator(j63.h).start();
        } else {
            x89Var.animate().cancel();
            this.x0.setScaleX(f);
            this.x0.setScaleY(f);
        }
        jwb.s(this.x0, z ? lvb.q7 : lvb.G6, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        u89 animatedDrawable = this.x0.getAnimatedDrawable();
        if (animatedDrawable != null) {
            if (z) {
                if (animatedDrawable.b0 > 34) {
                    animatedDrawable.J(0, false, false);
                }
                animatedDrawable.L(33);
            } else {
                animatedDrawable.L(0);
            }
            animatedDrawable.start();
        }
    }

    public nn9(String str) {
        super(null);
        this.c = -1;
        this.d = -1;
        this.x = new Rect();
        this.G = new int[2];
        this.J = 1.0f;
        this.O = new ArrayList();
        this.g0 = new ArrayList();
        this.l0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.m0 = new ArrayList();
        this.J0 = 0;
        this.L0 = -1;
        this.N0 = new wm9(this, (byte) 0);
        this.f = str;
    }

    public nn9(TL_iv.RichMessage richMessage) {
        super(null);
        this.c = -1;
        this.d = -1;
        this.x = new Rect();
        this.G = new int[2];
        this.J = 1.0f;
        this.O = new ArrayList();
        this.g0 = new ArrayList();
        this.l0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.m0 = new ArrayList();
        this.J0 = 0;
        this.L0 = -1;
        this.N0 = new wm9(this, (byte) 0);
        this.b = richMessage;
    }
}

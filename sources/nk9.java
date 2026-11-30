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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class nk9 extends e implements hq7 {
    public m1c A0;
    public a34 B0;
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
    public ak9 I0;
    public float J;
    public int J0;
    public cv1 K;
    public boolean K0;
    public Runnable L;
    public int L0;
    public Runnable M;
    public boolean M0;
    public boolean N;
    public final Runnable N0;
    public final ArrayList O;
    public bk9 O0;
    public hk9 P;
    public z87 P0;
    public em9 Q;
    public ValueAnimator Q0;
    public View R;
    public float R0;
    public View S;
    public tj9 S0;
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
    public lz1 c0;
    public int d;
    public ImageView d0;
    public boolean e;
    public ka4 e0;
    public final String f;
    public LinearLayout f0;
    public final ArrayList g0;
    public CharSequence h;
    public ImageView h0;
    public lsb i0;
    public LinearLayout j0;
    public ik9 k0;
    public int l0;
    public final ArrayList m0;
    public CharSequence n;
    public LinearLayout n0;
    public LinearLayout o0;
    public LinearLayout p0;
    public jk9 q0;
    public a77 r;
    public jk9 r0;
    public ha2 s;
    public jk9 s0;
    public jk9 t0;
    public jk9 u0;
    public jk9 v0;
    public pr1 w;
    public FrameLayout w0;
    public final Rect x;
    public s59 x0;
    public jl0 y;
    public jw5 y0;
    public pi3 z0;

    public nk9(Editable editable) {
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
        this.N0 = new wj9(this, (byte) 0);
        this.a = editable;
    }

    public static String c0(int i) {
        if (i == 1) {
            return xd6.M0(2131754849, null);
        }
        if (i == 2) {
            return xd6.M0(2131754855, null);
        }
        if (i == 4) {
            return xd6.M0(2131754850, null);
        }
        if (i == 7) {
            return xd6.M0(2131754859, null);
        }
        if (i != 9) {
            return null;
        }
        return xd6.M0(2131754864, null);
    }

    public static String e0(int i) {
        if (i == 1) {
            return xd6.M0(2131753656, null);
        }
        if (i == 2) {
            return xd6.M0(2131748833, null);
        }
        if (i == 16) {
            return xd6.M0(2131743536, null);
        }
        if (i == 8) {
            return xd6.M0(2131744082, null);
        }
        if (i == 256) {
            return xd6.M0(2131744911, null);
        }
        if (i == 4) {
            return xd6.M0(2131748096, null);
        }
        if (i == 65536) {
            return xd6.M0(2131749049, null);
        }
        if (i == 16384) {
            return xd6.M0(2131744070, null);
        }
        if (i == 32768) {
            return xd6.M0(2131743972, null);
        }
        return null;
    }

    public static void q0(trb trbVar, Context context, final Runnable runnable, final Runnable runnable2) {
        final byte b = 1;
        final byte b2 = 0;
        final nx0 h = jl9.h(1, trbVar, context, false);
        LinearLayout i = jl9.i(context, 1);
        h.O = i;
        ImageView k = se4.k(context, R.drawable.large_article);
        k.setScaleType(ImageView.ScaleType.CENTER);
        int M = hl.M(80.0f);
        int i2 = xrb.Fi;
        ShapeDrawable K = xrb.K(M, xrb.v0(i2, trbVar));
        rsb M2 = vsb.M(i2);
        k.setBackground(K);
        vsb.j(k, K, M2, null, trbVar);
        i.addView(k, rwe.t(80, 80, 1, 0, 18, 0, 0));
        TextView textView = new TextView(context);
        textView.setText(xd6.M0(2131754026, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(hl.o());
        textView.setGravity(17);
        int i3 = xrb.G6;
        vsb.X(textView, i3, trbVar);
        TextView m = tn8.m(i, textView, rwe.t(-1, -2, 49, 25, 16, 25, 0), context);
        m.setText(hl.T2(xd6.M0(2131754027, null)));
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        vsb.X(m, i3, trbVar);
        i.addView(m, rwe.t(-1, -2, 49, 25, 11, 25, 0));
        d51 i4 = irb.i(24, trbVar, context, true);
        i4.setText(xd6.M0(2131754028, null));
        i.addView(i4, rwe.t(-1, 48, 49, 14, 31, 14, 0));
        d51 i5 = irb.i(24, trbVar, context, false);
        i5.setText(xd6.M0(2131754029, null));
        i.addView(i5, rwe.t(-1, 48, 49, 14, 2, 14, 6));
        h.show();
        i4.setOnClickListener(new View.OnClickListener() { // from class: xj9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                Runnable runnable3 = runnable2;
                nx0 nx0Var = h;
                switch (b3) {
                    case 0:
                        nx0Var.dismiss();
                        runnable3.run();
                        break;
                    default:
                        nx0Var.dismiss();
                        runnable3.run();
                        break;
                }
            }
        });
        i5.setOnClickListener(new View.OnClickListener() { // from class: xj9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                Runnable runnable3 = runnable;
                nx0 nx0Var = h;
                switch (b3) {
                    case 0:
                        nx0Var.dismiss();
                        runnable3.run();
                        break;
                    default:
                        nx0Var.dismiss();
                        runnable3.run();
                        break;
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0() {
        mk0 P2;
        int i;
        int size;
        int i2;
        ypb textSelectionHelper = this.Q.getTextSelectionHelper();
        if (textSelectionHelper == null || !textSelectionHelper.w()) {
            P2 = this.Q.P2();
        } else {
            int i3 = textSelectionHelper.p0;
            P2 = i3 == textSelectionHelper.s0 ? this.Q.D4(i3) : null;
        }
        if (this.Q.Q2() == null) {
            if (P2 != null) {
                if (!P2.a() && !P2.b() && !P2.c()) {
                    TL_iv.PageBlock pageBlock = P2.b;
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
                                jk9 jk9Var = (jk9) obj;
                                int intValue = ((Integer) jk9Var.getTag()).intValue();
                                jk9Var.setSelected(i == intValue);
                                if (i == intValue) {
                                    jk9Var.setEnabled(true);
                                    if (P2 == null) {
                                        jk9Var.a();
                                    } else if (i == 1) {
                                        TL_iv.PageBlock pageBlock2 = P2.b;
                                        if (pageBlock2 instanceof TL_iv.pageBlockHeading1) {
                                            jk9Var.e(R.drawable.iv_h1);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockHeading2) {
                                            jk9Var.e(R.drawable.iv_h2);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockHeading3) {
                                            jk9Var.e(R.drawable.iv_h3);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockHeading4) {
                                            jk9Var.e(R.drawable.iv_h4);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockHeading5) {
                                            jk9Var.e(R.drawable.iv_h5);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockHeading6) {
                                            jk9Var.e(R.drawable.iv_h6);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockPreformatted) {
                                            jk9Var.e(R.drawable.iv_code);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockBlockquote) {
                                            jk9Var.e(R.drawable.iv_quote);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockPullquote) {
                                            jk9Var.e(R.drawable.iv_pullquote);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockFooter) {
                                            jk9Var.e(R.drawable.iv_footer);
                                        } else {
                                            jk9Var.a();
                                        }
                                    } else if (i == 2) {
                                        if (P2.a()) {
                                            jk9Var.e(R.drawable.iv_todo);
                                        } else if (P2.c()) {
                                            jk9Var.e(R.drawable.iv_ordered_list);
                                        } else {
                                            jk9Var.a();
                                        }
                                    } else if (i == 8) {
                                        jk9Var.e(R.drawable.iv_details);
                                    } else {
                                        jk9Var.a();
                                    }
                                } else {
                                    jk9Var.setEnabled(i != 4);
                                    jk9Var.a();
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

    public final void B0(int i, boolean z) {
        if (this.L0 == i) {
            return;
        }
        this.L0 = i;
        LinearLayout linearLayout = this.b0;
        if (z) {
            linearLayout.setVisibility(0);
            ViewPropertyAnimator duration = this.b0.animate().alpha(this.L0 == 0 ? 1.0f : 0.0f).scaleX(this.L0 == 0 ? 1.0f : 0.8f).scaleY(this.L0 == 0 ? 1.0f : 0.8f).translationY(this.L0 == 0 ? 0.0f : hl.M(30.0f)).setDuration(420L);
            v43 v43Var = v43.h;
            duration.setInterpolator(v43Var).withEndAction(new wj9(this, (byte) 1)).start();
            this.i0.setVisibility(0);
            this.i0.animate().alpha(this.L0 == 1 ? 1.0f : 0.0f).scaleX(this.L0 == 1 ? 1.0f : 0.8f).scaleY(this.L0 == 1 ? 1.0f : 0.8f).translationY(this.L0 == 1 ? 0.0f : hl.M(30.0f)).setDuration(420L).setInterpolator(v43Var).withEndAction(new wj9(this, (byte) 2)).start();
            this.w0.setVisibility(0);
            this.w0.animate().alpha(this.L0 == 2 ? 1.0f : 0.0f).scaleX(this.L0 == 2 ? 1.0f : 0.8f).scaleY(this.L0 == 2 ? 1.0f : 0.8f).setDuration(420L).setInterpolator(v43Var).withEndAction(new wj9(this, (byte) 3)).start();
            return;
        }
        linearLayout.setVisibility(i == 0 ? 0 : 8);
        this.b0.setAlpha(i == 0 ? 1.0f : 0.0f);
        this.b0.setScaleX(i == 0 ? 1.0f : 0.8f);
        this.b0.setScaleY(i == 0 ? 1.0f : 0.8f);
        this.b0.setTranslationY(i == 0 ? 0.0f : hl.M(30.0f));
        this.i0.setVisibility(i == 1 ? 0 : 8);
        this.i0.setAlpha(i == 1 ? 1.0f : 0.0f);
        this.i0.setScaleX(i == 1 ? 1.0f : 0.8f);
        this.i0.setScaleY(i == 1 ? 1.0f : 0.8f);
        this.i0.setTranslationY(i == 1 ? 0.0f : hl.M(30.0f));
        this.w0.setVisibility(i != 2 ? 8 : 0);
        this.w0.setAlpha(i == 2 ? 1.0f : 0.0f);
        this.w0.setScaleX(i == 2 ? 1.0f : 0.8f);
        this.w0.setScaleY(i == 2 ? 1.0f : 0.8f);
    }

    public final void C0() {
        boolean z;
        boolean z2;
        int max;
        int max2;
        ypb textSelectionHelper = this.Q.getTextSelectionHelper();
        ArrayList arrayList = this.m0;
        if (arrayList.isEmpty() || textSelectionHelper == null || !textSelectionHelper.w()) {
            return;
        }
        jk9 jk9Var = this.v0;
        boolean z3 = false;
        if (jk9Var != null) {
            em9 em9Var = this.Q;
            int[] G4 = em9Var.G4();
            jk9Var.setSelected(G4 != null && em9Var.G3(G4[0], G4[1]));
        }
        boolean K3 = this.Q.K3();
        em9 em9Var2 = this.Q;
        if (K3) {
            ypb textSelectionHelper2 = em9Var2.getTextSelectionHelper();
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
                jk9 jk9Var2 = (jk9) obj;
                jk9Var2.setSelected(this.Q.J3(((Integer) jk9Var2.getTag()).intValue(), i, i2, i4, i3, i5));
            }
            boolean z4 = i2 == i3;
            tj9 T4 = z4 ? this.Q.T4(i, i2) : null;
            int max3 = Math.max(0, Math.min(i4, i5));
            int max4 = T4 == null ? 0 : Math.max(0, Math.min(Math.max(i4, i5), T4.length()));
            jk9 jk9Var3 = this.r0;
            if (jk9Var3 != null) {
                jk9Var3.setSelected(T4 != null && max3 < max4 && cq9.h(T4.getText(), max3, max4));
            }
            jk9 jk9Var4 = this.t0;
            if (jk9Var4 != null) {
                if (T4 != null && max3 < max4 && cq9.g(T4.getText(), max3, max4)) {
                    z3 = true;
                }
                jk9Var4.setSelected(z3);
            }
            w0(true);
            x0(z4, this.Q.j2());
            return;
        }
        if (em9Var2.v3()) {
            ypb textSelectionHelper3 = this.Q.getTextSelectionHelper();
            tj9 r2 = this.Q.r2(textSelectionHelper3.p0);
            int i7 = textSelectionHelper3.r0;
            int i8 = textSelectionHelper3.u0;
            if (r2 == null) {
                max2 = 0;
                max = 0;
            } else {
                max = Math.max(0, Math.min(Math.min(i7, i8), r2.length()));
                max2 = Math.max(0, Math.min(Math.max(i7, i8), r2.length()));
            }
            int size2 = arrayList.size();
            int i9 = 0;
            while (i9 < size2) {
                Object obj2 = arrayList.get(i9);
                i9++;
                jk9 jk9Var5 = (jk9) obj2;
                jk9Var5.setSelected((r2 == null || max >= max2 || (r2.c(max, max2) & ((Integer) jk9Var5.getTag()).intValue()) == 0) ? false : true);
            }
            jk9 jk9Var6 = this.r0;
            if (jk9Var6 != null) {
                jk9Var6.setSelected(r2 != null && max < max2 && cq9.h(r2.getText(), max, max2));
            }
            jk9 jk9Var7 = this.t0;
            if (jk9Var7 != null) {
                if (r2 != null && max < max2 && cq9.g(r2.getText(), max, max2)) {
                    z3 = true;
                }
                jk9Var7.setSelected(z3);
            }
            w0(true);
            x0(true, this.Q.j2());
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
            jk9 jk9Var8 = (jk9) arrayList.get(i14);
            jk9Var8.setSelected(z5 && this.Q.I3(((Integer) jk9Var8.getTag()).intValue(), i10, i12, i11, i13));
            i14 = i15;
        }
        w0(!this.Q.H3());
        jk9 jk9Var9 = this.r0;
        if (jk9Var9 != null) {
            if (z5) {
                Editable M4 = this.Q.M4(i10, i12, i11, i13);
                if (M4 == null ? false : cq9.h(M4, Math.max(0, Math.min(i12, i13)), Math.max(i12, i13))) {
                    z2 = true;
                    jk9Var9.setSelected(z2);
                }
            }
            z2 = false;
            jk9Var9.setSelected(z2);
        }
        jk9 jk9Var10 = this.t0;
        if (jk9Var10 != null) {
            if (z5) {
                Editable M42 = this.Q.M4(i10, i12, i11, i13);
                if (M42 == null ? false : cq9.g(M42, Math.max(0, Math.min(i12, i13)), Math.max(i12, i13))) {
                    z = true;
                    jk9Var10.setSelected(z);
                }
            }
            z = false;
            jk9Var10.setSelected(z);
        }
        if (z5 && i10 == i11) {
            z3 = true;
        }
        x0(z3, this.Q.j2());
    }

    public final void D0() {
        boolean p2 = this.Q.p2();
        rk9 rk9Var = this.Q.R3;
        boolean z = (rk9Var == null || rk9Var.c.isEmpty()) ? false : true;
        ImageView imageView = this.W;
        if (imageView != null) {
            imageView.setEnabled(p2);
            this.W.setAlpha(p2 ? 1.0f : 0.35f);
        }
        ImageView imageView2 = this.X;
        if (imageView2 != null) {
            imageView2.setEnabled(z);
            this.X.setAlpha(z ? 1.0f : 0.35f);
        }
    }

    public final void E0() {
        int i = 0;
        boolean z = (ef7.s1(this.currentAccount).D4() || wec.h(this.currentAccount).p()) ? false : true;
        ArrayList arrayList = this.O;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((jk9) obj).setPremiumLocked(z);
        }
    }

    public final void F0() {
        if (this.z0 == null) {
            return;
        }
        boolean L3 = this.Q.L3();
        this.z0.setEnabled(L3);
        tn8.s(this.z0.animate(), L3 ? 1.0f : 0.5f, 150L);
    }

    public final jk9 Y(int i, int i2, boolean z) {
        jk9 jk9Var = new jk9(i, getResourceProvider(), this.f0.getContext());
        if (z) {
            jk9Var.d();
            this.O.add(jk9Var);
        }
        jk9Var.setTag(Integer.valueOf(i2));
        jk9Var.setContentDescription(c0(i2));
        this.g0.add(jk9Var);
        LinearLayout linearLayout = this.f0;
        linearLayout.addView(jk9Var, rwe.t(38, 38, 16, linearLayout.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
        return jk9Var;
    }

    public final void Z(Context context, int i, int i2, boolean z) {
        jk9 jk9Var = new jk9(i, getResourceProvider(), context);
        if (z) {
            jk9Var.d();
            this.O.add(jk9Var);
        }
        jk9Var.setTag(Integer.valueOf(i2));
        jk9Var.setContentDescription(e0(i2));
        jk9Var.setOnClickListener(new w0(this, i2, (byte) 22));
        this.m0.add(jk9Var);
        LinearLayout linearLayout = this.j0;
        linearLayout.addView(jk9Var, rwe.t(38, 38, 16, linearLayout.getChildCount() > 0 ? 2 : 0, 0, 0, 0));
    }

    public final void a0(boolean z) {
        ValueAnimator valueAnimator = this.Q0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.Q0 = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.R0, z ? 1.0f : 0.0f);
        this.Q0 = ofFloat;
        ofFloat.addUpdateListener(new yj9(this, (byte) 1));
        this.Q0.setInterpolator(v43.h);
        this.Q0.setDuration(250L);
        this.Q0.start();
    }

    public final void b0() {
        FrameLayout.LayoutParams layoutParams;
        a34 a34Var = this.B0;
        if (a34Var == null || (layoutParams = (FrameLayout.LayoutParams) a34Var.getLayoutParams()) == null) {
            return;
        }
        int round = Math.round((((this.P == null ? f0() : Math.max(f0(), ((r2.getMeasuredHeight() - this.P.getPaddingTop()) - hl.M(240.0f)) - this.U0)) - r1) * this.R0) + f0());
        if (layoutParams.height != round) {
            layoutParams.height = round;
            this.B0.setLayoutParams(layoutParams);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.actionBar.setCastShadows(false);
        this.actionBar.setAddToContainer(false);
        ArrayList arrayList = this.O;
        arrayList.clear();
        this.P = new hk9(this, context);
        byte b = 1;
        setHasOwnBackground(true);
        this.P.setFocusable(true);
        this.P.setFocusableInTouchMode(true);
        if (Build.VERSION.SDK_INT >= 26) {
            this.P.setDefaultFocusHighlightEnabled(false);
        }
        this.F0 = ef7.d1().getInt("kbd_height", hl.M(200.0f));
        this.G0 = ef7.d1().getInt("kbd_height_land3", hl.M(200.0f));
        ak9 ak9Var = new ak9();
        this.I0 = ak9Var;
        this.P.r.add(ak9Var);
        byte b2 = 3;
        em9 em9Var = new em9(context, this.currentAccount, getResourceProvider(), new eb9(this, b2));
        this.Q = em9Var;
        em9Var.setFileRefParentObject(this.r);
        this.P.addView(this.Q, rwe.e(-1, -1, lq7.D1));
        this.P.addView(this.Q.getOverlayView(), rwe.c(-1.0f, -1));
        TL_iv.RichMessage richMessage = this.b;
        if (richMessage != null) {
            em9 em9Var2 = this.Q;
            ArrayList arrayList2 = em9Var2.t3;
            em9Var2.s3 = richMessage;
            em9.V2(arrayList2, richMessage.blocks, em9Var2.u3);
            em9Var2.V3();
            for (int i = 0; i < arrayList2.size(); i++) {
                em9Var2.z4((mk0) arrayList2.get(i));
            }
            em9Var2.g3.O(false);
        } else {
            String str = this.f;
            if (str != null) {
                em9 em9Var3 = this.Q;
                CharSequence charSequence = this.h;
                CharSequence charSequence2 = this.n;
                HashMap hashMap = em9Var3.u3;
                ArrayList arrayList3 = em9Var3.t3;
                if (!TextUtils.isEmpty(charSequence)) {
                    em9.V2(arrayList3, jn9.b(charSequence), hashMap);
                }
                arrayList3.addAll(em9Var3.A4(lm9.z(str, hashMap)));
                if (!TextUtils.isEmpty(charSequence2)) {
                    em9.V2(arrayList3, jn9.b(charSequence2), hashMap);
                }
                em9Var3.V3();
                em9Var3.g3.O(false);
            } else {
                Editable editable = this.a;
                if (editable != null) {
                    this.Q.setInitialText(editable);
                }
            }
        }
        rk9 rk9Var = this.Q.R3;
        if (rk9Var != null) {
            rk9Var.j();
        }
        View view = new View(context);
        this.R = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i2 = xrb.d6;
        view.setBackground(new GradientDrawable(orientation, new int[]{getThemedColor(i2), xrb.p1(0.0f, getThemedColor(i2))}));
        this.P.addView(this.R, rwe.e(-1, 68, 55));
        View view2 = new View(context);
        this.S = view2;
        view2.setBackground(new GradientDrawable(orientation, new int[]{xrb.p1(0.0f, getThemedColor(i2)), getThemedColor(i2)}));
        this.P.addView(this.S, rwe.e(-1, 68, 87));
        FrameLayout frameLayout = new FrameLayout(context);
        this.T = frameLayout;
        frameLayout.setClipChildren(false);
        this.T.setClipToPadding(false);
        this.P.addView(this.T, rwe.e(-1, 68, 55));
        ImageView imageView = new ImageView(context);
        this.U = imageView;
        imageView.setImageResource(R.drawable.ic_ab_back);
        ImageView imageView2 = this.U;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        ImageView imageView3 = this.U;
        int themedColor = getThemedColor(i2);
        int themedColor2 = getThemedColor(i2);
        int i3 = xrb.i6;
        imageView3.setBackground(new mk9(xrb.Z(themedColor, xrb.v(themedColor2, getThemedColor(i3)), hl.M(22.0f), hl.M(22.0f))));
        ImageView imageView4 = this.U;
        int i4 = xrb.G6;
        trb resourceProvider = getResourceProvider();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        vsb.s(imageView4, i4, resourceProvider, mode);
        c3f.a(this.U);
        this.U.setContentDescription(xd6.M0(2131754874, null));
        this.U.setOnClickListener(new vj9(this, (byte) 2));
        this.T.addView(this.U, rwe.d(44, 44.0f, 51, 8.0f, 8.0f, 8.0f, 8.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.V = linearLayout;
        linearLayout.setOrientation(0);
        this.V.setBackground(new mk9(xrb.b0(hl.M(22.0f), getThemedColor(i2))));
        this.T.addView(this.V, rwe.d(82, 44.0f, 53, 8.0f, 8.0f, 8.0f, 8.0f));
        ImageView imageView5 = new ImageView(context);
        this.W = imageView5;
        imageView5.setImageResource(R.drawable.iv_undo);
        this.W.setScaleType(scaleType);
        vsb.R(this.W, xrb.f0(getThemedColor(i3), 1, -1), null, vsb.M(i3), getResourceProvider());
        vsb.s(this.W, i4, getResourceProvider(), mode);
        c3f.a(this.W);
        this.W.setContentDescription(xd6.M0(2131743534, null));
        this.W.setOnClickListener(new vj9(this, b2));
        this.V.addView(this.W, rwe.r(41, 41, 16));
        ImageView imageView6 = new ImageView(context);
        this.X = imageView6;
        imageView6.setImageResource(R.drawable.iv_redo);
        this.X.setScaleType(scaleType);
        vsb.R(this.X, xrb.f0(getThemedColor(i3), 1, -1), null, vsb.M(i3), getResourceProvider());
        vsb.s(this.X, i4, getResourceProvider(), mode);
        c3f.a(this.X);
        this.X.setContentDescription(xd6.M0(2131746061, null));
        this.X.setOnClickListener(new vj9(this, (byte) 4));
        this.V.addView(this.X, rwe.r(41, 41, 16));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.Z = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.Z.setClipToPadding(false);
        this.P.addView(this.Z, rwe.e(-1, lq7.p2, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.a0 = frameLayout3;
        frameLayout3.setClipChildren(false);
        this.a0.setClipToPadding(false);
        this.Z.addView(this.a0, rwe.e(-1, lq7.p2, 87));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.b0 = linearLayout2;
        linearLayout2.setClipToPadding(false);
        this.b0.setClipChildren(false);
        this.b0.setPadding(hl.M(8.0f), hl.M(8.0f), hl.M(8.0f), hl.M(8.0f));
        this.a0.addView(this.b0, rwe.e(-1, 60, 87));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.Y = frameLayout4;
        this.a0.addView(frameLayout4, rwe.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 60.0f));
        ImageView imageView7 = new ImageView(context);
        this.d0 = imageView7;
        imageView7.setImageDrawable(new hc(context));
        this.d0.setScaleType(scaleType);
        vsb.s(this.d0, i4, getResourceProvider(), mode);
        this.d0.setBackground(new mk9(xrb.Z(getThemedColor(i2), xrb.v(getThemedColor(i2), getThemedColor(i3)), hl.M(22.0f), hl.M(22.0f))));
        this.b0.addView(this.d0, rwe.q(44, 44, 0.0f, 19, 0, 0, 8, 0));
        c3f.a(this.d0);
        this.d0.setContentDescription(xd6.M0(2131755003, null));
        this.d0.setOnClickListener(new vj9(this, (byte) 5));
        FrameLayout frameLayout5 = new FrameLayout(context);
        frameLayout5.setClipToPadding(false);
        frameLayout5.setClipChildren(false);
        FrameLayout frameLayout6 = new FrameLayout(context);
        frameLayout6.setBackground(new mk9(xrb.b0(hl.M(22.0f), getThemedColor(i2))));
        frameLayout5.addView(frameLayout6, rwe.e(-2, 44, 81));
        ka4 ka4Var = new ka4(context, (byte) 1);
        this.e0 = ka4Var;
        ka4Var.setClipToOutline(true);
        this.e0.setOutlineProvider(new yi((byte) 13));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.f0 = linearLayout3;
        linearLayout3.setPadding(hl.M(2.0f), 0, hl.M(2.0f), 0);
        this.f0.setOrientation(0);
        this.e0.addView(this.f0);
        frameLayout6.addView(this.e0, rwe.c(-1.0f, -1));
        lz1 lz1Var = new lz1(context, 24);
        this.c0 = lz1Var;
        lz1Var.setPadding(hl.M(7.0f), hl.M(7.0f), hl.M(7.0f), hl.M(7.0f));
        vsb.s(this.c0, i4, getResourceProvider(), mode);
        vsb.R(this.c0, xrb.Z(getThemedColor(i2), getThemedColor(i3), hl.M(20.0f), hl.M(20.0f)), vsb.M(i2), vsb.M(i3), getResourceProvider());
        this.c0.j(jz1.e, false);
        this.f0.addView(this.c0, rwe.r(38, 38, 16));
        c3f.a(this.c0);
        this.c0.setContentDescription(xd6.M0(2131754880, null));
        byte b3 = 6;
        this.c0.setOnClickListener(new vj9(this, b3));
        Y(R.drawable.iv_text, 1, false).setOnClickListener(new b19(this, context, b3));
        Y(R.drawable.iv_lists, 2, true).setOnClickListener(new vj9(this, (byte) 7));
        Y(R.drawable.iv_table, 4, true).setOnClickListener(new vj9(this, (byte) 8));
        Y(R.drawable.iv_math, 7, true).setOnClickListener(new vj9(this, (byte) 9));
        ImageView imageView8 = new ImageView(context);
        this.h0 = imageView8;
        imageView8.setImageResource(R.drawable.outline_poll_attach_24);
        this.h0.setScaleType(scaleType);
        vsb.s(this.h0, i4, getResourceProvider(), mode);
        vsb.R(this.h0, xrb.Z(getThemedColor(i2), getThemedColor(i3), hl.M(20.0f), hl.M(20.0f)), vsb.M(i2), vsb.M(i3), getResourceProvider());
        this.f0.addView(this.h0, rwe.t(38, 38, 16, 2, 0, 0, 0));
        c3f.a(this.h0);
        this.h0.setContentDescription(xd6.M0(2131754917, null));
        this.h0.setOnClickListener(new vj9(this, (byte) 11));
        this.b0.addView(frameLayout5, rwe.l(1.0f, 0, 44));
        lsb lsbVar = new lsb((byte) 13, context, this);
        this.i0 = lsbVar;
        lsbVar.setOrientation(0);
        this.i0.setClipToPadding(false);
        this.i0.setClipChildren(false);
        this.i0.setPadding(hl.M(8.0f), hl.M(8.0f), hl.M(8.0f), hl.M(8.0f));
        this.Z.addView(this.i0, rwe.e(-2, 60, 81));
        FrameLayout frameLayout7 = new FrameLayout(context);
        this.w0 = frameLayout7;
        frameLayout7.setClipChildren(false);
        this.w0.setClipToPadding(false);
        this.w0.setPadding(hl.M(8.0f), hl.M(8.0f), hl.M(8.0f), hl.M(8.0f));
        this.Z.addView(this.w0, rwe.e(80, 60, 81));
        s59 s59Var = new s59(context);
        this.x0 = s59Var;
        s59Var.f(R.raw.group_pip_delete_icon, hl.M(16.0f), hl.M(16.0f), null);
        p59 animatedDrawable = this.x0.getAnimatedDrawable();
        if (animatedDrawable != null) {
            animatedDrawable.h = true;
            animatedDrawable.F(0);
            animatedDrawable.K(0);
        }
        this.x0.setScaleType(scaleType);
        vsb.s(this.x0, i4, getResourceProvider(), mode);
        this.x0.setBackground(new mk9(xrb.b0(hl.M(22.0f), getThemedColor(i2))));
        this.w0.addView(this.x0, rwe.e(-1, -1, lq7.D1));
        FrameLayout frameLayout8 = new FrameLayout(context);
        frameLayout8.setBackground(new mk9(xrb.b0(hl.M(22.0f), getThemedColor(i2))));
        this.i0.addView(frameLayout8, rwe.c(44.0f, -2));
        ik9 ik9Var = new ik9(this, context);
        this.k0 = ik9Var;
        ik9Var.setHorizontalScrollBarEnabled(false);
        this.k0.setClipToOutline(true);
        byte b4 = 14;
        this.k0.setOutlineProvider(new yi(b4));
        frameLayout8.addView(this.k0, rwe.c(-1.0f, -1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.j0 = linearLayout4;
        linearLayout4.setOrientation(0);
        this.j0.setPadding(hl.M(2.0f), 0, hl.M(2.0f), 0);
        this.k0.addView(this.j0, new FrameLayout.LayoutParams(-2, -1));
        Z(context, R.drawable.formatting_bold, 1, false);
        Z(context, R.drawable.formatting_italic, 2, false);
        Z(context, R.drawable.formatting_underline, 16, false);
        Z(context, R.drawable.formatting_strikethrough, 8, false);
        Z(context, R.drawable.formatting_spoiler, 256, false);
        Z(context, R.drawable.iv_code, 4, false);
        Z(context, R.drawable.formatting_marked, 65536, true);
        Z(context, R.drawable.iv_sub, TLObject.FLAG_14, true);
        Z(context, R.drawable.iv_super, 32768, true);
        jk9 jk9Var = new jk9(R.drawable.iv_quote, getResourceProvider(), context);
        this.v0 = jk9Var;
        jk9Var.setContentDescription(xd6.M0(2131746159, null));
        this.v0.setOnClickListener(new vj9(this, (byte) 12));
        LinearLayout linearLayout5 = this.j0;
        linearLayout5.addView(this.v0, rwe.t(38, 38, 16, linearLayout5.getChildCount() > 0 ? 2 : 0, 0, 0, 0));
        jk9 jk9Var2 = new jk9(R.drawable.iv_button, getResourceProvider(), context);
        this.s0 = jk9Var2;
        jk9Var2.setContentDescription(xd6.M0(2131745730, null));
        this.s0.setOnClickListener(new vj9(this, (byte) 13));
        LinearLayout linearLayout6 = this.j0;
        linearLayout6.addView(this.s0, rwe.t(38, 38, 16, linearLayout6.getChildCount() > 0 ? 2 : 0, 0, 0, 0));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.o0 = linearLayout7;
        linearLayout7.setOrientation(0);
        this.o0.setPadding(hl.M(2.0f), 0, hl.M(2.0f), 0);
        this.o0.setBackground(new mk9(xrb.b0(hl.M(22.0f), getThemedColor(i2))));
        this.i0.addView(this.o0, rwe.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        jk9 jk9Var3 = new jk9(R.drawable.media_link_24, getResourceProvider(), context);
        this.r0 = jk9Var3;
        jk9Var3.setContentDescription(xd6.M0(2131751701, null));
        this.r0.setOnClickListener(new vj9(this, b4));
        this.o0.addView(this.r0, rwe.r(38, 38, 16));
        jk9 jk9Var4 = new jk9(R.drawable.msg_calendar2, getResourceProvider(), context);
        this.t0 = jk9Var4;
        jk9Var4.setContentDescription(xd6.M0(2131754857, null));
        this.t0.setOnClickListener(new vj9(this, (byte) 15));
        this.o0.addView(this.t0, rwe.r(38, 38, 16));
        LinearLayout linearLayout8 = new LinearLayout(context);
        this.p0 = linearLayout8;
        linearLayout8.setOrientation(0);
        this.p0.setPadding(hl.M(2.0f), 0, hl.M(2.0f), 0);
        this.p0.setBackground(new mk9(xrb.b0(hl.M(22.0f), getThemedColor(i2))));
        this.i0.addView(this.p0, rwe.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        jk9 jk9Var5 = new jk9(R.drawable.iv_math, getResourceProvider(), context);
        this.u0 = jk9Var5;
        jk9Var5.d();
        arrayList.add(this.u0);
        this.u0.setContentDescription(xd6.M0(2131754859, null));
        this.u0.setOnClickListener(new vj9(this, (byte) 16));
        this.p0.addView(this.u0, rwe.r(38, 38, 16));
        LinearLayout linearLayout9 = new LinearLayout(context);
        this.n0 = linearLayout9;
        linearLayout9.setOrientation(0);
        this.n0.setPadding(hl.M(2.0f), 0, hl.M(2.0f), 0);
        this.n0.setBackground(new mk9(xrb.b0(hl.M(22.0f), getThemedColor(i2))));
        this.i0.addView(this.n0, 0, rwe.d(-2, 44.0f, 80, 0.0f, 0.0f, 8.0f, 0.0f));
        jk9 jk9Var6 = new jk9(0, getResourceProvider(), context);
        this.q0 = jk9Var6;
        jk9Var6.setImageDrawable(new hc(context));
        this.q0.setContentDescription(xd6.M0(2131755003, null));
        this.q0.setOnClickListener(new vj9(this, (byte) 0));
        this.n0.addView(this.q0, rwe.r(38, 38, 16));
        pi3 pi3Var = new pi3(this, context, this.r != null ? R.drawable.input_done : h0() ? R.drawable.input_schedule : R.drawable.send_plane_24, getResourceProvider());
        this.z0 = pi3Var;
        pi3Var.setBackground(new mk9(xrb.b0(hl.M(22.0f), getThemedColor(xrb.Pe))));
        c3f.a(this.z0);
        this.b0.addView(this.z0, rwe.q(44, 44, 0.0f, 5, 8, 0, 0, 0));
        this.z0.setContentDescription(xd6.M0(2131745360, null));
        this.z0.setOnClickListener(new vj9(this, b));
        this.z0.setOnLongClickListener(new ys(this, (byte) 13));
        pi3 pi3Var2 = this.z0;
        if (pi3Var2 != null) {
            pi3Var2.setLocked(i0());
        }
        this.P.setPadding(0, hl.m, 0, 0);
        d0();
        B0(0, false);
        D0();
        this.P.getViewTreeObserver().addOnGlobalFocusChangeListener(new v72(this, (byte) 2));
        E0();
        if (this.e) {
            this.Q.B2();
            this.e = false;
        }
        hk9 hk9Var = this.P;
        this.fragmentView = hk9Var;
        return hk9Var;
    }

    public final void d0() {
        FrameLayout.LayoutParams layoutParams;
        a34 a34Var = this.B0;
        if (a34Var != null && (layoutParams = (FrameLayout.LayoutParams) a34Var.getLayoutParams()) != null) {
            int i = layoutParams.bottomMargin;
            int i2 = this.U0;
            if (i != i2) {
                layoutParams.bottomMargin = i2;
                this.B0.setLayoutParams(layoutParams);
            }
        }
        b0();
        int max = Math.max(Math.max(this.E0, this.U0), this.V0);
        this.Q.setPadding(0, hl.M(60.0f), 0, hl.M(110.0f) + max);
        em9 em9Var = this.Q;
        int i3 = this.U0;
        int i4 = this.V0;
        int i5 = this.E0;
        em9Var.W3 = i3;
        em9Var.X3 = i4;
        em9Var.Y3 = i5;
        this.Z.setTranslationY(-max);
        this.S.setTranslationY(r0 + this.U0);
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.i5) {
            pi3 pi3Var = this.z0;
            if (pi3Var != null) {
                pi3Var.setLocked(i0());
            }
            E0();
        }
    }

    public final int f0() {
        Point point = hl.q;
        int i = point.x > point.y ? this.G0 : this.F0;
        return i <= 0 ? hl.M(200.0f) : i;
    }

    public final void g0(boolean z) {
        if (this.D0) {
            this.D0 = false;
            a34 a34Var = this.B0;
            if (a34Var != null) {
                a34Var.r(false);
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
        a34 a34Var2 = this.B0;
        if (a34Var2 != null) {
            a34Var2.setTranslationY(0.0f);
            this.B0.setVisibility(8);
        }
        if (this.C0 || this.E0 != 0) {
            this.C0 = false;
            this.E0 = 0;
            d0();
        }
        lz1 lz1Var = this.c0;
        if (lz1Var != null) {
            lz1Var.j(jz1.e, z);
        }
    }

    public final boolean h0() {
        cv1 cv1Var;
        return this.r == null && (cv1Var = this.K) != null && cv1Var.V7();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean hideKeyboardOnShow() {
        return false;
    }

    public final boolean i0() {
        if (ef7.s1(this.currentAccount).D4() || wec.h(this.currentAccount).p()) {
            return false;
        }
        em9 em9Var = this.Q;
        return jn9.d(em9Var.t3, em9Var.u3);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        em9 em9Var = this.Q;
        if (em9Var == null || !em9Var.v3.w()) {
            return super.isSwipeBackEnabled(motionEvent);
        }
        return false;
    }

    public final void j0(Context context, View view) {
        jw5 jw5Var = this.y0;
        if (jw5Var != null) {
            jw5Var.v();
            this.y0 = null;
        }
        final byte b = 0;
        final byte b2 = 1;
        boolean z = (ef7.s1(this.currentAccount).D4() || wec.h(this.currentAccount).p()) ? false : true;
        final mk0 P2 = this.Q.P2();
        final jw5 L = jw5.L(this, view);
        L.b0 = true;
        jw5 M = L.M();
        byte b3 = 10;
        M.b(R.drawable.ic_ab_back, xd6.M0(2131753741, null), new xn1(L, b3), false);
        M.k();
        M.i(P2 != null && (P2.b instanceof TL_iv.pageBlockHeading1), R.drawable.iv_h1, null, xd6.M0(2131754015, null), new Runnable(this) { // from class: zj9
            public final /* synthetic */ nk9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b4 = b;
                jw5 jw5Var2 = L;
                mk0 mk0Var = P2;
                nk9 nk9Var = this.b;
                switch (b4) {
                    case 0:
                        nk9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading1());
                        jw5Var2.v();
                        break;
                    case 1:
                        nk9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading2());
                        jw5Var2.v();
                        break;
                    case 2:
                        nk9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading3());
                        jw5Var2.v();
                        break;
                    case 3:
                        nk9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading4());
                        jw5Var2.v();
                        break;
                    case 4:
                        nk9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading5());
                        jw5Var2.v();
                        break;
                    default:
                        nk9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading6());
                        jw5Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(hl.o1("fonts/mw_bold.ttf"));
        final byte b4 = 2;
        M.B().a.setTextSize(1, qia.S0 + 2);
        M.i(P2 != null && (P2.b instanceof TL_iv.pageBlockHeading2), R.drawable.iv_h2, null, xd6.M0(2131754014, null), new Runnable(this) { // from class: zj9
            public final /* synthetic */ nk9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b2;
                jw5 jw5Var2 = L;
                mk0 mk0Var = P2;
                nk9 nk9Var = this.b;
                switch (b42) {
                    case 0:
                        nk9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading1());
                        jw5Var2.v();
                        break;
                    case 1:
                        nk9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading2());
                        jw5Var2.v();
                        break;
                    case 2:
                        nk9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading3());
                        jw5Var2.v();
                        break;
                    case 3:
                        nk9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading4());
                        jw5Var2.v();
                        break;
                    case 4:
                        nk9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading5());
                        jw5Var2.v();
                        break;
                    default:
                        nk9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading6());
                        jw5Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(hl.o1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, qia.S0 + 1);
        M.i(P2 != null && (P2.b instanceof TL_iv.pageBlockHeading3), R.drawable.iv_h3, null, xd6.M0(2131754013, null), new Runnable(this) { // from class: zj9
            public final /* synthetic */ nk9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b4;
                jw5 jw5Var2 = L;
                mk0 mk0Var = P2;
                nk9 nk9Var = this.b;
                switch (b42) {
                    case 0:
                        nk9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading1());
                        jw5Var2.v();
                        break;
                    case 1:
                        nk9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading2());
                        jw5Var2.v();
                        break;
                    case 2:
                        nk9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading3());
                        jw5Var2.v();
                        break;
                    case 3:
                        nk9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading4());
                        jw5Var2.v();
                        break;
                    case 4:
                        nk9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading5());
                        jw5Var2.v();
                        break;
                    default:
                        nk9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading6());
                        jw5Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(hl.o1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, qia.S0);
        final byte b5 = 3;
        M.i(P2 != null && (P2.b instanceof TL_iv.pageBlockHeading4), R.drawable.iv_h4, null, xd6.M0(2131754012, null), new Runnable(this) { // from class: zj9
            public final /* synthetic */ nk9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b5;
                jw5 jw5Var2 = L;
                mk0 mk0Var = P2;
                nk9 nk9Var = this.b;
                switch (b42) {
                    case 0:
                        nk9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading1());
                        jw5Var2.v();
                        break;
                    case 1:
                        nk9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading2());
                        jw5Var2.v();
                        break;
                    case 2:
                        nk9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading3());
                        jw5Var2.v();
                        break;
                    case 3:
                        nk9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading4());
                        jw5Var2.v();
                        break;
                    case 4:
                        nk9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading5());
                        jw5Var2.v();
                        break;
                    default:
                        nk9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading6());
                        jw5Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(hl.o1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, qia.S0 - 1);
        final byte b6 = 4;
        M.i(P2 != null && (P2.b instanceof TL_iv.pageBlockHeading5), R.drawable.iv_h5, null, xd6.M0(2131754011, null), new Runnable(this) { // from class: zj9
            public final /* synthetic */ nk9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b6;
                jw5 jw5Var2 = L;
                mk0 mk0Var = P2;
                nk9 nk9Var = this.b;
                switch (b42) {
                    case 0:
                        nk9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading1());
                        jw5Var2.v();
                        break;
                    case 1:
                        nk9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading2());
                        jw5Var2.v();
                        break;
                    case 2:
                        nk9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading3());
                        jw5Var2.v();
                        break;
                    case 3:
                        nk9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading4());
                        jw5Var2.v();
                        break;
                    case 4:
                        nk9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading5());
                        jw5Var2.v();
                        break;
                    default:
                        nk9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading6());
                        jw5Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(hl.o1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, qia.S0 - 2);
        final byte b7 = 5;
        M.i(P2 != null && (P2.b instanceof TL_iv.pageBlockHeading6), R.drawable.iv_h6, null, xd6.M0(2131754010, null), new Runnable(this) { // from class: zj9
            public final /* synthetic */ nk9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b7;
                jw5 jw5Var2 = L;
                mk0 mk0Var = P2;
                nk9 nk9Var = this.b;
                switch (b42) {
                    case 0:
                        nk9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading1());
                        jw5Var2.v();
                        break;
                    case 1:
                        nk9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading2());
                        jw5Var2.v();
                        break;
                    case 2:
                        nk9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading3());
                        jw5Var2.v();
                        break;
                    case 3:
                        nk9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading4());
                        jw5Var2.v();
                        break;
                    case 4:
                        nk9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading5());
                        jw5Var2.v();
                        break;
                    default:
                        nk9Var.Q.b5(mk0Var, new TL_iv.pageBlockHeading6());
                        jw5Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(hl.o1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, qia.S0 - 3);
        boolean z2 = P2 != null && em9.B3(P2.b);
        lk9 lk9Var = new lk9(context, R.drawable.iv_h);
        lk9Var.a(z);
        int i = xrb.G8;
        lk9Var.d = i;
        L.i(z2, 0, lk9Var, xd6.M0(2131754016, null), new b10(L, M, b3));
        L.B().a.setTypeface(hl.o());
        L.B().setPadding(hl.M(xd6.a0 ? 18.0f : 9.0f), 0, hl.M(xd6.a0 ? 9.0f : 18.0f), 0);
        L.i(P2 != null && (P2.b instanceof TL_iv.pageBlockParagraph), R.drawable.iv_text2, null, xd6.M0(2131753973, null), new uj9(this, P2, b6));
        L.i(P2 != null && (P2.b instanceof TL_iv.pageBlockBlockquote), R.drawable.iv_quote, null, xd6.M0(2131753981, null), new uj9(this, P2, (byte) 5));
        boolean z3 = P2 != null && (P2.b instanceof TL_iv.pageBlockPullquote);
        lk9 lk9Var2 = new lk9(context, R.drawable.iv_pullquote);
        lk9Var2.a(z);
        lk9Var2.d = i;
        L.i(z3, 0, lk9Var2, xd6.M0(2131753982, null), new uj9(this, P2, b2));
        L.B().setPadding(hl.M(xd6.a0 ? 18.0f : 9.0f), 0, hl.M(xd6.a0 ? 9.0f : 18.0f), 0);
        L.i(P2 != null && (P2.b instanceof TL_iv.pageBlockPreformatted), R.drawable.iv_code, null, xd6.M0(2131754040, null), new uj9(this, P2, b4));
        boolean z4 = P2 != null && (P2.b instanceof TL_iv.pageBlockFooter);
        lk9 lk9Var3 = new lk9(context, R.drawable.iv_footer);
        lk9Var3.a(z);
        lk9Var3.d = i;
        L.i(z4, 0, lk9Var3, xd6.M0(2131754017, null), new uj9(this, P2, b5));
        L.B().setPadding(hl.M(xd6.a0 ? 18.0f : 9.0f), 0, hl.M(xd6.a0 ? 9.0f : 18.0f), 0);
        L.c0();
        this.y0 = L;
    }

    public final void k0() {
        sl9 sl9Var = this.Q.v3;
        if (sl9Var != null && sl9Var.w()) {
            n0();
        } else {
            new mi9(this.currentAccount, getResourceProvider(), new uk7(this, (byte) 29), getParentActivity()).show();
        }
    }

    public final void l0(a77 a77Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, long j, a77 a77Var2, a77 a77Var3, ru1 ru1Var, boolean z, int i, int i2, u8a u8aVar, long j2) {
        int i3 = this.currentAccount;
        if (a77Var == null) {
            kba.Q(k5.a(i3), arrayList, arrayList2, arrayList3, arrayList4, j, a77Var2, a77Var3, ru1Var, z, i, i2, u8aVar, 0L, j2, 0L);
            return;
        }
        k5 a = k5.a(i3);
        cv1 cv1Var = this.K;
        gp3 gp3Var = kba.J;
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
            kba.j(pageBlock2, identityHashMap);
        }
        kba.B(a.a).u(a77Var, richMessage, arrayList4, cv1Var, false);
    }

    public final /* synthetic */ void m0() {
        if (wec.h(this.currentAccount).p()) {
            return;
        }
        showDialog(new io8((e) this, 43, true));
    }

    public final void n0() {
        vl9 f2 = this.Q.f2();
        if (f2 != null) {
            TL_iv.RichMessage a = f2.a();
            if (a.blocks.isEmpty()) {
                return;
            }
            b1 b1Var = new b1(getParentActivity(), getResourceProvider());
            b1Var.p1(a);
            b1Var.f2 = new df2(f2, (byte) 20);
            b1Var.show();
        }
    }

    public final boolean o0(View view) {
        cv1 cv1Var = this.K;
        if (cv1Var != null && this.r == null && !cv1Var.V7() && this.Q.j3() && !this.Q.l3()) {
            if (!this.Q.L3()) {
                F0();
                return false;
            }
            ArrayList<TL_iv.PageBlock> Y2 = this.Q.Y2();
            if (!Y2.isEmpty()) {
                z87 z87Var = this.P0;
                if (z87Var != null) {
                    z87Var.f(false);
                    this.P0 = null;
                }
                z87 z87Var2 = new z87(getParentActivity(), getResourceProvider());
                this.P0 = z87Var2;
                z87Var2.setOnDismissListener(new oo8(this, (byte) 4));
                long a = this.K.a();
                a77 a77Var = this.K.F5;
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.id = 0;
                tL_message.out = true;
                tL_message.peer_id = ef7.s1(this.currentAccount).y1(a);
                tL_message.from_id = ef7.s1(this.currentAccount).y1(wec.h(this.currentAccount).e());
                tL_message.flags2 |= TLObject.FLAG_13;
                TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
                tL_message.rich_message = richMessage;
                richMessage.blocks = Y2;
                richMessage.photos = this.Q.A2();
                tL_message.rich_message.documents = this.Q.x2();
                if (a77Var != null && !a77Var.p) {
                    TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                    tL_messageReplyHeader.flags |= 16;
                    tL_messageReplyHeader.reply_to_msg_id = a77Var.e1();
                    tL_message.reply_to = tL_messageReplyHeader;
                }
                a77 a77Var2 = new a77(this.currentAccount, tL_message, false, false);
                if (a77Var != null && !a77Var.p) {
                    a77Var2.C = a77Var;
                }
                a77Var2.B0 = true;
                a77Var2.W2 = Boolean.TRUE;
                a77Var2.n0(null);
                a77Var2.w1 = true;
                this.P0.r(se4.u(a77Var2));
                this.z0.setScaleX(1.0f);
                this.z0.setScaleY(1.0f);
                ez1 s = this.P0.s(this.z0, true, new vj9(this, (byte) 10));
                if (s != null) {
                    s.setBackground(new mk9(xrb.b0(hl.M(22.0f), getThemedColor(xrb.Fi))));
                    z87 z87Var3 = this.P0;
                    int M = hl.M(44.0f);
                    z87Var3.p0 = true;
                    z87Var3.Y = M;
                }
                jw5 K = jw5.K(this, this.z0);
                boolean D = jfc.D(this.K.i());
                if (this.K.L4()) {
                    K.b(R.drawable.msg_calendar2, xd6.M0(D ? 2131745234 : 2131745579, null), new jt((Object) this, a, (byte) 28), false);
                    if (!D && a > 0) {
                        K.b(R.drawable.msg_online, xd6.M0(2131745306, null), new wj9(this, (byte) 5), false);
                    }
                }
                if (!D) {
                    K.b(R.drawable.input_notify_off, xd6.M0(2131745303, null), new wj9(this, (byte) 6), false);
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

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        if (i2 == -1) {
            if (i == 21) {
                if (intent == null || intent.getData() == null) {
                    return;
                }
                em9 em9Var = this.Q;
                Uri data = intent.getData();
                if (data == null) {
                    em9Var.getClass();
                    return;
                } else {
                    if (em9Var.getContext() != null) {
                        Utilities.e.c(new c39(em9Var, data, (byte) 24));
                        return;
                    }
                    return;
                }
            }
            if (i == 1 || i == 14) {
                if (intent == null || intent.getData() == null) {
                    return;
                }
                this.Q.c2(intent.getData());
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
                a34 a34Var = this.B0;
                if (a34Var != null) {
                    a34Var.r(false);
                    this.B0.y();
                }
                a0(false);
                return false;
            }
        } else {
            if (this.C0) {
                g0(true);
                return false;
            }
            if (!this.Q.E2()) {
                return super.onBackPressed(z);
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final AnimatorSet onCustomTransitionAnimation(boolean z, Runnable runnable) {
        if (!z && !this.W0) {
            r0();
            this.W0 = true;
        }
        if (hl.P1() || this.s == null || this.w == null) {
            return super.onCustomTransitionAnimation(z, runnable);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        ha2 ha2Var = this.s;
        this.y = ha2Var.r;
        byte b = 0;
        ha2Var.e = false;
        ha2Var.invalidate();
        this.w.setAlpha(0.0f);
        this.w.p2.setVisibility(4);
        z0();
        float f = z ? 0.0f : 1.0f;
        this.J = f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
        this.F = true;
        this.P.invalidate();
        ofFloat.addUpdateListener(new yj9(this, b));
        ofFloat.addListener(new fh8((Object) this, (Object) runnable, (byte) 9));
        FrameLayout frameLayout = this.T;
        if (z) {
            Property property = View.ALPHA;
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property, 0.0f, 1.0f);
            FrameLayout frameLayout2 = this.T;
            Property property2 = View.TRANSLATION_Y;
            animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(frameLayout2, (Property<FrameLayout, Float>) property2, -hl.M(16.0f), 0.0f), ObjectAnimator.ofFloat(this.a0, (Property<FrameLayout, Float>) property, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.a0, (Property<FrameLayout, Float>) property2, hl.M(16.0f), 0.0f), ObjectAnimator.ofFloat(this.Q, (Property<em9, Float>) property, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.R, (Property<View, Float>) property, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.S, (Property<View, Float>) property, 0.0f, 1.0f));
        } else {
            Property property3 = View.ALPHA;
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property3, 0.0f);
            FrameLayout frameLayout3 = this.T;
            Property property4 = View.TRANSLATION_Y;
            animatorSet.playTogether(ofFloat, ofFloat3, ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property4, -hl.M(16.0f)), ObjectAnimator.ofFloat(this.a0, (Property<FrameLayout, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.a0, (Property<FrameLayout, Float>) property4, hl.M(16.0f), 0.0f), ObjectAnimator.ofFloat(this.Q, (Property<em9, Float>) property3, 1.0f, 0.0f), ObjectAnimator.ofFloat(this.R, (Property<View, Float>) property3, 1.0f, 0.0f), ObjectAnimator.ofFloat(this.S, (Property<View, Float>) property3, 1.0f, 0.0f));
        }
        animatorSet.setDuration(420L);
        animatorSet.setInterpolator(v43.h);
        this.P.post(new zs(animatorSet, (byte) 1));
        return animatorSet;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        lq7.f(this.currentAccount).b(this, lq7.i5);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        ak9 ak9Var;
        lq7.f(this.currentAccount).n(this, lq7.i5);
        if (!this.W0) {
            r0();
            this.W0 = true;
        }
        bk9 bk9Var = this.O0;
        if (bk9Var != null) {
            this.O0 = null;
            hl.d3(bk9Var);
        }
        z87 z87Var = this.P0;
        if (z87Var != null) {
            z87Var.g();
            this.P0 = null;
        }
        em9 em9Var = this.Q;
        if (em9Var != null) {
            em9Var.F2();
        }
        m1c m1cVar = this.A0;
        if (m1cVar != null) {
            m1cVar.a();
        }
        super.onFragmentDestroy();
        a34 a34Var = this.B0;
        if (a34Var != null) {
            a34Var.z();
        }
        hk9 hk9Var = this.P;
        if (hk9Var == null || (ak9Var = this.I0) == null) {
            return;
        }
        hk9Var.r.remove(ak9Var);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.U0 = i4;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.S.getLayoutParams();
        layoutParams.height = hl.M(68.0f) + this.U0;
        this.S.setLayoutParams(layoutParams);
        d0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a7d onInsetsInternal(View view, a7d a7dVar) {
        jw5 jw5Var;
        os5 f = a7dVar.a.f(3);
        int i = a7dVar.a.f(8).d;
        this.V0 = i;
        int i2 = i - f.d;
        boolean z = this.H0;
        boolean z2 = i2 > hl.M(20.0f);
        this.H0 = z2;
        if (z2 && i2 > hl.M(50.0f) && !hl.E && !hl.P1()) {
            Point point = hl.q;
            if (point.x > point.y) {
                this.G0 = i2;
                ef7.d1().edit().putInt("kbd_height_land3", this.G0).commit();
            } else {
                this.F0 = i2;
                ef7.d1().edit().putInt("kbd_height", this.F0).commit();
            }
        }
        if (this.H0 && !z && this.C0 && !this.D0) {
            g0(false);
        }
        if (!this.H0 && z && (jw5Var = this.y0) != null) {
            jw5Var.v();
            this.y0 = null;
        }
        onInsets(f.a, f.b, f.c, f.d);
        return a7d.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            int i = xrb.d6;
            int themedColor = getThemedColor(i);
            int i2 = xrb.i6;
            int themedColor2 = getThemedColor(i2);
            int i3 = xrb.Pe;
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
                view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{getThemedColor(i), xrb.p1(0.0f, getThemedColor(i))}));
            }
            View view2 = this.S;
            if (view2 != null) {
                view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{xrb.p1(0.0f, getThemedColor(i)), getThemedColor(i)}));
            }
            ImageView imageView = this.U;
            if (imageView != null) {
                imageView.setBackground(new mk9(xrb.Z(getThemedColor(i), xrb.v(getThemedColor(i), getThemedColor(i2)), hl.M(22.0f), hl.M(22.0f))));
            }
            LinearLayout linearLayout = this.V;
            if (linearLayout != null) {
                linearLayout.setBackground(new mk9(xrb.b0(hl.M(22.0f), getThemedColor(i))));
            }
            ImageView imageView2 = this.d0;
            if (imageView2 != null) {
                imageView2.setBackground(new mk9(xrb.Z(getThemedColor(i), xrb.v(getThemedColor(i), getThemedColor(i2)), hl.M(22.0f), hl.M(22.0f))));
            }
            s59 s59Var = this.x0;
            if (s59Var != null) {
                s59Var.setBackground(new mk9(xrb.b0(hl.M(22.0f), getThemedColor(i))));
            }
            LinearLayout linearLayout2 = this.o0;
            if (linearLayout2 != null) {
                linearLayout2.setBackground(new mk9(xrb.b0(hl.M(22.0f), getThemedColor(i))));
            }
            LinearLayout linearLayout3 = this.p0;
            if (linearLayout3 != null) {
                linearLayout3.setBackground(new mk9(xrb.b0(hl.M(22.0f), getThemedColor(i))));
            }
            LinearLayout linearLayout4 = this.n0;
            if (linearLayout4 != null) {
                linearLayout4.setBackground(new mk9(xrb.b0(hl.M(22.0f), getThemedColor(i))));
            }
            pi3 pi3Var = this.z0;
            if (pi3Var != null) {
                pi3Var.setBackground(new mk9(xrb.b0(hl.M(22.0f), getThemedColor(i3))));
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        em9 em9Var;
        int i;
        em9 em9Var2;
        super.onTransitionAnimationStart(z, z2);
        if (z && !z2 && (i = this.c) >= 0 && (em9Var2 = this.Q) != null) {
            int i2 = this.d;
            this.d = -1;
            this.c = -1;
            if (em9Var2.X1(i, i2)) {
                return;
            }
            em9Var2.post(new bl9(em9Var2, i, i2, (byte) 0));
            return;
        }
        if (!z || z2) {
            return;
        }
        if ((this.b == null && this.f == null) || (em9Var = this.Q) == null || em9Var.Z2()) {
            return;
        }
        em9Var.post(new t72(em9Var, (byte) 5));
    }

    public final void p0(int i, int i2) {
        em9 em9Var = this.Q;
        em9Var.k4 = em9Var.P2();
        s12 s12Var = new s12(getParentActivity(), this, false, false, true, getResourceProvider());
        s12Var.W3 = new ek9(this, s12Var);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = s12Var.d2;
        chatAttachAlertPhotoLayout.setIncludeVideosInGallery(true);
        chatAttachAlertPhotoLayout.getClass();
        ChatAttachAlertPhotoLayout.i0();
        s12Var.u1(1, true);
        s12Var.Q0(i);
        s12Var.t4 = new dk9(this, s12Var);
        s12Var.S1 = new dk9(this, s12Var);
        s12Var.R1 = new fk9(this, s12Var);
        s12Var.a1();
        if (i2 != 0) {
            s12Var.k1(i2);
        }
        s12Var.w0(true);
        s12Var.show();
    }

    public final boolean r0() {
        Runnable runnable;
        if (this.K == null || this.r != null || !this.Q.p2()) {
            return false;
        }
        TL_iv.RichMessage h2 = this.N ? null : this.Q.h2();
        if (h2 == null && (runnable = this.M) != null) {
            runnable.run();
        }
        pr1 pr1Var = this.K.a0;
        if (h2 != null && !this.N) {
            em9 em9Var = this.Q;
            if (em9Var.j3() && !jn9.d(em9Var.t3, em9Var.u3) && pr1Var != null) {
                SpannableStringBuilder g = jn9.g(this.Q.t3);
                cv1 cv1Var = pr1Var.E3;
                if (pr1Var.F0 == null) {
                    return true;
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(g);
                bw3.m(spannableStringBuilder, pr1Var.F0.getPaint().getFontMetricsInt(), false, null, 0);
                hm[] hmVarArr = (hm[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), hm.class);
                if (hmVarArr != null) {
                    for (hm hmVar : hmVarArr) {
                        hmVar.applyFontMetrics(pr1Var.F0.getPaint().getFontMetricsInt(), wl.f());
                    }
                }
                f59.c(spannableStringBuilder);
                if (cv1Var != null) {
                    CharSequence[] charSequenceArr = {new SpannableStringBuilder(spannableStringBuilder)};
                    qu6.d0(pr1Var.R).U1(cv1Var.a(), cv1Var.M5(cv1Var.F5), charSequenceArr[0], qu6.d0(pr1Var.R).Y(charSequenceArr, true, false), null, null, null, 0L, false, false, null);
                }
                pr1Var.setRichDraftPreview(null);
                if (pr1Var.F0.getText() != null) {
                    pr1Var.F0.getText().clear();
                }
                pr1Var.setFieldText(spannableStringBuilder);
                return true;
            }
        }
        qu6 mediaDataController = getMediaDataController();
        long a = this.K.a();
        cv1 cv1Var2 = this.K;
        mediaDataController.U1(a, cv1Var2.M5(cv1Var2.F5), "", null, null, null, null, 0L, false, false, h2);
        TL_iv.RichMessage richMessage = h2;
        if (pr1Var == null) {
            return true;
        }
        pr1Var.setRichDraftPreview(richMessage);
        return true;
    }

    public final tj9 s0() {
        tj9 focusedEditTextOrNull = this.Q.getFocusedEditTextOrNull();
        if (focusedEditTextOrNull == null) {
            tj9 tj9Var = this.S0;
            return tj9Var != null ? tj9Var : this.Q.O2();
        }
        this.S0 = focusedEditTextOrNull;
        this.T0 = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
        return focusedEditTextOrNull;
    }

    public final int t0(tj9 tj9Var) {
        return (tj9Var != this.S0 || this.Q.getFocusedEditTextOrNull() == tj9Var) ? Math.max(0, tj9Var.getSelectionEnd()) : Math.min(this.T0, tj9Var.length());
    }

    public final void u0() {
        byte b = 0;
        if (!i0()) {
            if (h0()) {
                jj.J(getParentActivity(), this.K.a(), new du8((Object) this, (byte) 6), getResourceProvider());
                return;
            } else {
                v0(0, 0, true);
                return;
            }
        }
        Activity parentActivity = getParentActivity();
        em9 em9Var = this.Q;
        Objects.requireNonNull(em9Var);
        q0(getResourceProvider(), parentActivity, new t72(em9Var, b), new wj9(this, (byte) 4));
    }

    /* JADX WARN: Type inference failed for: r0v19, types: [bk9] */
    public final void v0(final int i, final int i2, final boolean z) {
        pr1 pr1Var;
        az1 az1Var;
        if (i0()) {
            Activity parentActivity = getParentActivity();
            em9 em9Var = this.Q;
            Objects.requireNonNull(em9Var);
            q0(getResourceProvider(), parentActivity, new t72(em9Var, (byte) 0), new wj9(this, (byte) 4));
            return;
        }
        if (this.K == null || !this.Q.j3() || this.Q.l3()) {
            return;
        }
        if (!this.Q.L3()) {
            F0();
            return;
        }
        if (!ef7.s1(this.currentAccount).D4()) {
            pr1 pr1Var2 = this.K.a0;
            if (pr1Var2 != null) {
                this.N = true;
                Runnable runnable = this.L;
                if (runnable != null) {
                    runnable.run();
                }
                pr1Var2.D1(jn9.g(this.Q.t3), z, i, i2);
                finishFragment();
                return;
            }
            return;
        }
        this.N = true;
        final ArrayList Y2 = this.Q.Y2();
        if (Y2.isEmpty()) {
            return;
        }
        final ArrayList A2 = this.Q.A2();
        final ArrayList x2 = this.Q.x2();
        final ArrayList a = in9.a(this.currentAccount, Y2);
        final long a2 = this.K.a();
        cv1 cv1Var = this.K;
        final a77 a77Var = cv1Var.F5;
        final a77 a77Var2 = cv1Var.m4;
        final ru1 ru1Var = cv1Var.D5;
        final long i7 = cv1Var.i7();
        final u8a W6 = this.K.W6();
        final a77 a77Var3 = this.r;
        ?? r0 = new Runnable() { // from class: bk9
            @Override // java.lang.Runnable
            public final void run() {
                nk9.this.l0(a77Var3, Y2, A2, x2, a, a2, a77Var, a77Var2, ru1Var, z, i, i2, W6, i7);
            }
        };
        Runnable runnable2 = this.L;
        if (runnable2 != null) {
            runnable2.run();
        }
        if (a77Var3 == null && (pr1Var = this.K.a0) != null && (az1Var = pr1Var.O3) != null) {
            az1Var.x(null, z, i, i2, 0L);
        }
        if (i == 0 || a77Var3 != null) {
            r0.run();
            finishFragment();
        } else {
            this.O0 = r0;
            finishFragment();
        }
    }

    public final void w0(boolean z) {
        ArrayList arrayList = this.m0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            jk9 jk9Var = (jk9) obj;
            if (((Integer) jk9Var.getTag()).intValue() == 1) {
                jk9Var.setEnabled(z);
            }
        }
    }

    public final void x0(boolean z, boolean z2) {
        jk9 jk9Var = this.r0;
        if (jk9Var != null) {
            jk9Var.setEnabled(z);
        }
        jk9 jk9Var2 = this.s0;
        if (jk9Var2 != null) {
            jk9Var2.setEnabled(z2);
        }
        jk9 jk9Var3 = this.t0;
        if (jk9Var3 != null) {
            jk9Var3.setEnabled(z);
        }
        jk9 jk9Var4 = this.u0;
        if (jk9Var4 != null) {
            jk9Var4.setEnabled(z);
        }
    }

    public final void y0(boolean z, boolean z2) {
        if (this.K0 == z && z2) {
            return;
        }
        this.K0 = z;
        float f = z ? 1.15f : 1.0f;
        s59 s59Var = this.x0;
        if (z2) {
            s59Var.animate().scaleX(f).scaleY(f).setDuration(180L).setInterpolator(v43.h).start();
        } else {
            s59Var.animate().cancel();
            this.x0.setScaleX(f);
            this.x0.setScaleY(f);
        }
        vsb.s(this.x0, z ? xrb.q7 : xrb.G6, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        p59 animatedDrawable = this.x0.getAnimatedDrawable();
        if (animatedDrawable != null) {
            if (z) {
                if (animatedDrawable.b0 > 34) {
                    animatedDrawable.I(0, false, false);
                }
                animatedDrawable.K(33);
            } else {
                animatedDrawable.K(0);
            }
            animatedDrawable.start();
        }
    }

    public final void z0() {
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
        this.I[0] = (int) (r0[0] - (this.w.F0.getX() - hl.M(16.0f)));
    }

    public nk9(String str) {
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
        this.N0 = new wj9(this, (byte) 0);
        this.f = str;
    }

    public nk9(TL_iv.RichMessage richMessage) {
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
        this.N0 = new wj9(this, (byte) 0);
        this.b = richMessage;
    }
}

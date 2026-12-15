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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class tp9 extends e implements nv7 {
    public x7c A0;
    public o54 B0;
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
    public fp9 I0;
    public float J;
    public int J0;
    public gw1 K;
    public boolean K0;
    public Runnable L;
    public int L0;
    public Runnable M;
    public boolean M0;
    public boolean N;
    public final Runnable N0;
    public final ArrayList O;
    public gp9 O0;
    public np9 P;
    public bd7 P0;
    public jr9 Q;
    public ValueAnimator Q0;
    public View R;
    public float R0;
    public View S;
    public yo9 S0;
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
    public p02 c0;
    public int d;
    public ImageView d0;
    public boolean e;
    public vc4 e0;
    public final String f;
    public LinearLayout f0;
    public final ArrayList g0;
    public CharSequence h;
    public ImageView h0;
    public qyb i0;
    public LinearLayout j0;
    public op9 k0;
    public int l0;
    public final ArrayList m0;
    public CharSequence n;
    public LinearLayout n0;
    public LinearLayout o0;
    public LinearLayout p0;
    public pp9 q0;
    public ab7 r;
    public pp9 r0;
    public ac2 s;
    public pp9 s0;
    public pp9 t0;
    public pp9 u0;
    public pp9 v0;
    public ws1 w;
    public FrameLayout w0;
    public final Rect x;
    public gb9 x0;
    public rm0 y;
    public s06 y0;
    public yk3 z0;

    public tp9(Editable editable) {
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
        this.N0 = new bp9(this, (byte) 0);
        this.a = editable;
    }

    public static String e0(int i) {
        if (i == 1) {
            return hi6.M0(2131754849, null);
        }
        if (i == 2) {
            return hi6.M0(2131754855, null);
        }
        if (i == 4) {
            return hi6.M0(2131754850, null);
        }
        if (i == 7) {
            return hi6.M0(2131754859, null);
        }
        if (i != 9) {
            return null;
        }
        return hi6.M0(2131754864, null);
    }

    public static String g0(int i) {
        if (i == 1) {
            return hi6.M0(2131753658, null);
        }
        if (i == 2) {
            return hi6.M0(2131748808, null);
        }
        if (i == 16) {
            return hi6.M0(2131743447, null);
        }
        if (i == 8) {
            return hi6.M0(2131743993, null);
        }
        if (i == 256) {
            return hi6.M0(2131744822, null);
        }
        if (i == 4) {
            return hi6.M0(2131748061, null);
        }
        if (i == 65536) {
            return hi6.M0(2131749024, null);
        }
        if (i == 16384) {
            return hi6.M0(2131743981, null);
        }
        if (i == 32768) {
            return hi6.M0(2131743883, null);
        }
        return null;
    }

    public static void s0(yxb yxbVar, Context context, Runnable runnable, Runnable runnable2) {
        vy0 g = ps9.g(1, yxbVar, context, false);
        LinearLayout i = ps9.i(context, 1);
        g.N = i;
        ImageView k = io4.k(context, R.drawable.large_article);
        k.setScaleType(ImageView.ScaleType.CENTER);
        int M = bm.M(80.0f);
        int i2 = cyb.xi;
        ShapeDrawable H = cyb.H(M, cyb.u0(i2, yxbVar));
        azb M2 = ezb.M(i2);
        k.setBackground(H);
        ezb.j(k, H, M2, null, yxbVar);
        i.addView(k, h3f.t(80, 80, 1, 0, 18, 0, 0));
        TextView textView = new TextView(context);
        textView.setText(hi6.M0(2131754026, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        textView.setGravity(17);
        int i3 = cyb.A6;
        ezb.X(textView, i3, yxbVar);
        TextView m = ct8.m(i, textView, h3f.t(-1, -2, 49, 25, 16, 25, 0), context);
        m.setText(bm.V2(hi6.M0(2131754027, null)));
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        ezb.X(m, i3, yxbVar);
        i.addView(m, h3f.t(-1, -2, 49, 25, 11, 25, 0));
        o61 i4 = j4c.i(24, yxbVar, context, true);
        i4.setText(hi6.M0(2131754028, null));
        i.addView(i4, h3f.t(-1, 48, 49, 14, 31, 14, 0));
        o61 i5 = j4c.i(24, yxbVar, context, false);
        i5.setText(hi6.M0(2131754029, null));
        i.addView(i5, h3f.t(-1, 48, 49, 14, 2, 14, 6));
        g.show();
        i4.setOnClickListener(new cp9(g, runnable2, (byte) 0));
        i5.setOnClickListener(new cp9(g, runnable, (byte) 1));
    }

    public final void A0(boolean z, boolean z2) {
        if (this.K0 == z && z2) {
            return;
        }
        this.K0 = z;
        float f = z ? 1.15f : 1.0f;
        gb9 gb9Var = this.x0;
        if (z2) {
            gb9Var.animate().scaleX(f).scaleY(f).setDuration(180L).setInterpolator(f73.h).start();
        } else {
            gb9Var.animate().cancel();
            this.x0.setScaleX(f);
            this.x0.setScaleY(f);
        }
        ezb.s(this.x0, z ? cyb.k7 : cyb.A6, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        db9 animatedDrawable = this.x0.getAnimatedDrawable();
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

    public final void B0() {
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
        this.I[0] = (int) (r0[0] - (this.w.F0.getX() - bm.M(16.0f)));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C0() {
        wl0 T2;
        int i;
        int size;
        int i2;
        fwb textSelectionHelper = this.Q.getTextSelectionHelper();
        if (textSelectionHelper == null || !textSelectionHelper.w()) {
            T2 = this.Q.T2();
        } else {
            int i3 = textSelectionHelper.p0;
            T2 = i3 == textSelectionHelper.s0 ? this.Q.H4(i3) : null;
        }
        if (this.Q.U2() == null) {
            if (T2 != null) {
                if (!T2.a() && !T2.b() && !T2.c()) {
                    TL_iv.PageBlock pageBlock = T2.b;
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
                                pp9 pp9Var = (pp9) obj;
                                int intValue = ((Integer) pp9Var.getTag()).intValue();
                                pp9Var.setSelected(i == intValue);
                                if (i == intValue) {
                                    pp9Var.setEnabled(true);
                                    if (T2 == null) {
                                        pp9Var.a();
                                    } else if (i == 1) {
                                        TL_iv.PageBlock pageBlock2 = T2.b;
                                        if (pageBlock2 instanceof TL_iv.pageBlockHeading1) {
                                            pp9Var.e(R.drawable.iv_h1);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockHeading2) {
                                            pp9Var.e(R.drawable.iv_h2);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockHeading3) {
                                            pp9Var.e(R.drawable.iv_h3);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockHeading4) {
                                            pp9Var.e(R.drawable.iv_h4);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockHeading5) {
                                            pp9Var.e(R.drawable.iv_h5);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockHeading6) {
                                            pp9Var.e(R.drawable.iv_h6);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockPreformatted) {
                                            pp9Var.e(R.drawable.iv_code);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockBlockquote) {
                                            pp9Var.e(R.drawable.iv_quote);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockPullquote) {
                                            pp9Var.e(R.drawable.iv_pullquote);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockFooter) {
                                            pp9Var.e(R.drawable.iv_footer);
                                        } else {
                                            pp9Var.a();
                                        }
                                    } else if (i == 2) {
                                        if (T2.a()) {
                                            pp9Var.e(R.drawable.iv_todo);
                                        } else if (T2.c()) {
                                            pp9Var.e(R.drawable.iv_ordered_list);
                                        } else {
                                            pp9Var.a();
                                        }
                                    } else if (i == 8) {
                                        pp9Var.e(R.drawable.iv_details);
                                    } else {
                                        pp9Var.a();
                                    }
                                } else {
                                    pp9Var.setEnabled(i != 4);
                                    pp9Var.a();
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

    public final void D0(int i, boolean z) {
        if (this.L0 == i) {
            return;
        }
        this.L0 = i;
        LinearLayout linearLayout = this.b0;
        if (z) {
            linearLayout.setVisibility(0);
            ViewPropertyAnimator duration = this.b0.animate().alpha(this.L0 == 0 ? 1.0f : 0.0f).scaleX(this.L0 == 0 ? 1.0f : 0.8f).scaleY(this.L0 == 0 ? 1.0f : 0.8f).translationY(this.L0 == 0 ? 0.0f : bm.M(30.0f)).setDuration(420L);
            f73 f73Var = f73.h;
            duration.setInterpolator(f73Var).withEndAction(new bp9(this, (byte) 1)).start();
            this.i0.setVisibility(0);
            this.i0.animate().alpha(this.L0 == 1 ? 1.0f : 0.0f).scaleX(this.L0 == 1 ? 1.0f : 0.8f).scaleY(this.L0 == 1 ? 1.0f : 0.8f).translationY(this.L0 == 1 ? 0.0f : bm.M(30.0f)).setDuration(420L).setInterpolator(f73Var).withEndAction(new bp9(this, (byte) 2)).start();
            this.w0.setVisibility(0);
            this.w0.animate().alpha(this.L0 == 2 ? 1.0f : 0.0f).scaleX(this.L0 == 2 ? 1.0f : 0.8f).scaleY(this.L0 == 2 ? 1.0f : 0.8f).setDuration(420L).setInterpolator(f73Var).withEndAction(new bp9(this, (byte) 3)).start();
            return;
        }
        linearLayout.setVisibility(i == 0 ? 0 : 8);
        this.b0.setAlpha(i == 0 ? 1.0f : 0.0f);
        this.b0.setScaleX(i == 0 ? 1.0f : 0.8f);
        this.b0.setScaleY(i == 0 ? 1.0f : 0.8f);
        this.b0.setTranslationY(i == 0 ? 0.0f : bm.M(30.0f));
        this.i0.setVisibility(i == 1 ? 0 : 8);
        this.i0.setAlpha(i == 1 ? 1.0f : 0.0f);
        this.i0.setScaleX(i == 1 ? 1.0f : 0.8f);
        this.i0.setScaleY(i == 1 ? 1.0f : 0.8f);
        this.i0.setTranslationY(i == 1 ? 0.0f : bm.M(30.0f));
        this.w0.setVisibility(i != 2 ? 8 : 0);
        this.w0.setAlpha(i == 2 ? 1.0f : 0.0f);
        this.w0.setScaleX(i == 2 ? 1.0f : 0.8f);
        this.w0.setScaleY(i == 2 ? 1.0f : 0.8f);
    }

    public final void E0() {
        boolean z;
        boolean z2;
        int max;
        int max2;
        fwb textSelectionHelper = this.Q.getTextSelectionHelper();
        ArrayList arrayList = this.m0;
        if (arrayList.isEmpty() || textSelectionHelper == null || !textSelectionHelper.w()) {
            return;
        }
        pp9 pp9Var = this.v0;
        boolean z3 = false;
        if (pp9Var != null) {
            jr9 jr9Var = this.Q;
            int[] K4 = jr9Var.K4();
            pp9Var.setSelected(K4 != null && jr9Var.K3(K4[0], K4[1]));
        }
        boolean O3 = this.Q.O3();
        jr9 jr9Var2 = this.Q;
        if (O3) {
            fwb textSelectionHelper2 = jr9Var2.getTextSelectionHelper();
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
                pp9 pp9Var2 = (pp9) obj;
                pp9Var2.setSelected(this.Q.N3(((Integer) pp9Var2.getTag()).intValue(), i, i2, i4, i3, i5));
            }
            boolean z4 = i2 == i3;
            yo9 X4 = z4 ? this.Q.X4(i, i2) : null;
            int max3 = Math.max(0, Math.min(i4, i5));
            int max4 = X4 == null ? 0 : Math.max(0, Math.min(Math.max(i4, i5), X4.length()));
            pp9 pp9Var3 = this.r0;
            if (pp9Var3 != null) {
                pp9Var3.setSelected(X4 != null && max3 < max4 && hv9.h(X4.getText(), max3, max4));
            }
            pp9 pp9Var4 = this.t0;
            if (pp9Var4 != null) {
                if (X4 != null && max3 < max4 && hv9.g(X4.getText(), max3, max4)) {
                    z3 = true;
                }
                pp9Var4.setSelected(z3);
            }
            y0(true);
            z0(z4, this.Q.n2());
            return;
        }
        if (jr9Var2.z3()) {
            fwb textSelectionHelper3 = this.Q.getTextSelectionHelper();
            yo9 v2 = this.Q.v2(textSelectionHelper3.p0);
            int i7 = textSelectionHelper3.r0;
            int i8 = textSelectionHelper3.u0;
            if (v2 == null) {
                max2 = 0;
                max = 0;
            } else {
                max = Math.max(0, Math.min(Math.min(i7, i8), v2.length()));
                max2 = Math.max(0, Math.min(Math.max(i7, i8), v2.length()));
            }
            int size2 = arrayList.size();
            int i9 = 0;
            while (i9 < size2) {
                Object obj2 = arrayList.get(i9);
                i9++;
                pp9 pp9Var5 = (pp9) obj2;
                pp9Var5.setSelected((v2 == null || max >= max2 || (v2.c(max, max2) & ((Integer) pp9Var5.getTag()).intValue()) == 0) ? false : true);
            }
            pp9 pp9Var6 = this.r0;
            if (pp9Var6 != null) {
                pp9Var6.setSelected(v2 != null && max < max2 && hv9.h(v2.getText(), max, max2));
            }
            pp9 pp9Var7 = this.t0;
            if (pp9Var7 != null) {
                if (v2 != null && max < max2 && hv9.g(v2.getText(), max, max2)) {
                    z3 = true;
                }
                pp9Var7.setSelected(z3);
            }
            y0(true);
            z0(true, this.Q.n2());
            return;
        }
        int i10 = textSelectionHelper.p0;
        int i11 = textSelectionHelper.s0;
        int i12 = textSelectionHelper.r0;
        int i13 = textSelectionHelper.u0;
        boolean z5 = i10 >= 0 && i11 >= 0 && i11 >= i10 && i11 < this.Q.y4.size();
        int size3 = arrayList.size();
        int i14 = 0;
        while (i14 < size3) {
            int i15 = i14 + 1;
            pp9 pp9Var8 = (pp9) arrayList.get(i14);
            pp9Var8.setSelected(z5 && this.Q.M3(((Integer) pp9Var8.getTag()).intValue(), i10, i12, i11, i13));
            i14 = i15;
        }
        y0(!this.Q.L3());
        pp9 pp9Var9 = this.r0;
        if (pp9Var9 != null) {
            if (z5) {
                Editable Q4 = this.Q.Q4(i10, i12, i11, i13);
                if (Q4 == null ? false : hv9.h(Q4, Math.max(0, Math.min(i12, i13)), Math.max(i12, i13))) {
                    z2 = true;
                    pp9Var9.setSelected(z2);
                }
            }
            z2 = false;
            pp9Var9.setSelected(z2);
        }
        pp9 pp9Var10 = this.t0;
        if (pp9Var10 != null) {
            if (z5) {
                Editable Q42 = this.Q.Q4(i10, i12, i11, i13);
                if (Q42 == null ? false : hv9.g(Q42, Math.max(0, Math.min(i12, i13)), Math.max(i12, i13))) {
                    z = true;
                    pp9Var10.setSelected(z);
                }
            }
            z = false;
            pp9Var10.setSelected(z);
        }
        if (z5 && i10 == i11) {
            z3 = true;
        }
        z0(z3, this.Q.n2());
    }

    public final void F0() {
        boolean t2 = this.Q.t2();
        xp9 xp9Var = this.Q.S3;
        boolean z = (xp9Var == null || xp9Var.c.isEmpty()) ? false : true;
        ImageView imageView = this.W;
        if (imageView != null) {
            imageView.setEnabled(t2);
            this.W.setAlpha(t2 ? 1.0f : 0.35f);
        }
        ImageView imageView2 = this.X;
        if (imageView2 != null) {
            imageView2.setEnabled(z);
            this.X.setAlpha(z ? 1.0f : 0.35f);
        }
    }

    public final void G0() {
        int i = 0;
        boolean z = (lj7.s1(this.currentAccount).E4() || dlc.h(this.currentAccount).p()) ? false : true;
        ArrayList arrayList = this.O;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((pp9) obj).setPremiumLocked(z);
        }
    }

    public final void H0() {
        if (this.z0 == null) {
            return;
        }
        boolean P3 = this.Q.P3();
        this.z0.setEnabled(P3);
        ct8.t(this.z0.animate(), P3 ? 1.0f : 0.5f, 150L);
    }

    public final pp9 a0(int i, int i2, boolean z) {
        pp9 pp9Var = new pp9(i, getResourceProvider(), this.f0.getContext());
        if (z) {
            pp9Var.d();
            this.O.add(pp9Var);
        }
        pp9Var.setTag(Integer.valueOf(i2));
        pp9Var.setContentDescription(e0(i2));
        this.g0.add(pp9Var);
        LinearLayout linearLayout = this.f0;
        linearLayout.addView(pp9Var, h3f.t(38, 38, 16, linearLayout.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
        return pp9Var;
    }

    public final void b0(Context context, int i, int i2, boolean z) {
        pp9 pp9Var = new pp9(i, getResourceProvider(), context);
        if (z) {
            pp9Var.d();
            this.O.add(pp9Var);
        }
        pp9Var.setTag(Integer.valueOf(i2));
        pp9Var.setContentDescription(g0(i2));
        pp9Var.setOnClickListener(new w0(this, i2, (byte) 24));
        this.m0.add(pp9Var);
        LinearLayout linearLayout = this.j0;
        linearLayout.addView(pp9Var, h3f.t(38, 38, 16, linearLayout.getChildCount() > 0 ? 2 : 0, 0, 0, 0));
    }

    public final void c0(boolean z) {
        ValueAnimator valueAnimator = this.Q0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.Q0 = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.R0, z ? 1.0f : 0.0f);
        this.Q0 = ofFloat;
        ofFloat.addUpdateListener(new dp9(this, (byte) 1));
        this.Q0.setInterpolator(f73.h);
        this.Q0.setDuration(250L);
        this.Q0.start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 0;
        this.actionBar.setCastShadows(false);
        this.actionBar.setAddToContainer(false);
        ArrayList arrayList = this.O;
        arrayList.clear();
        this.P = new np9(this, context);
        byte b2 = 1;
        setHasOwnBackground(true);
        this.P.setFocusable(true);
        this.P.setFocusableInTouchMode(true);
        if (Build.VERSION.SDK_INT >= 26) {
            this.P.setDefaultFocusHighlightEnabled(false);
        }
        this.F0 = lj7.d1().getInt("kbd_height", bm.M(200.0f));
        this.G0 = lj7.d1().getInt("kbd_height_land3", bm.M(200.0f));
        fp9 fp9Var = new fp9();
        this.I0 = fp9Var;
        this.P.r.add(fp9Var);
        jr9 jr9Var = new jr9(context, this.currentAccount, getResourceProvider(), new kx8((Object) this, (byte) 9));
        this.Q = jr9Var;
        jr9Var.setFileRefParentObject(this.r);
        this.P.addView(this.Q, h3f.e(-1, -1, rv7.D1));
        this.P.addView(this.Q.getOverlayView(), h3f.c(-1.0f, -1));
        TL_iv.RichMessage richMessage = this.b;
        if (richMessage != null) {
            jr9 jr9Var2 = this.Q;
            ArrayList arrayList2 = jr9Var2.u3;
            jr9Var2.t3 = richMessage;
            jr9.Z2(arrayList2, richMessage.blocks, jr9Var2.v3);
            jr9Var2.Z3();
            for (int i = 0; i < arrayList2.size(); i++) {
                jr9Var2.D4((wl0) arrayList2.get(i));
            }
            jr9Var2.h3.O(false);
        } else {
            String str = this.f;
            if (str != null) {
                jr9 jr9Var3 = this.Q;
                CharSequence charSequence = this.h;
                CharSequence charSequence2 = this.n;
                HashMap hashMap = jr9Var3.v3;
                ArrayList arrayList3 = jr9Var3.u3;
                if (!TextUtils.isEmpty(charSequence)) {
                    jr9.Z2(arrayList3, os9.b(charSequence), hashMap);
                }
                arrayList3.addAll(jr9Var3.E4(qr9.z(str, hashMap)));
                if (!TextUtils.isEmpty(charSequence2)) {
                    jr9.Z2(arrayList3, os9.b(charSequence2), hashMap);
                }
                jr9Var3.Z3();
                jr9Var3.h3.O(false);
            } else {
                Editable editable = this.a;
                if (editable != null) {
                    this.Q.setInitialText(editable);
                }
            }
        }
        xp9 xp9Var = this.Q.S3;
        if (xp9Var != null) {
            xp9Var.j();
        }
        View view = new View(context);
        this.R = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i2 = cyb.X5;
        view.setBackground(new GradientDrawable(orientation, new int[]{getThemedColor(i2), cyb.p1(0.0f, getThemedColor(i2))}));
        this.P.addView(this.R, h3f.e(-1, 68, 55));
        View view2 = new View(context);
        this.S = view2;
        view2.setBackground(new GradientDrawable(orientation, new int[]{cyb.p1(0.0f, getThemedColor(i2)), getThemedColor(i2)}));
        this.P.addView(this.S, h3f.e(-1, 68, 87));
        FrameLayout frameLayout = new FrameLayout(context);
        this.T = frameLayout;
        frameLayout.setClipChildren(false);
        this.T.setClipToPadding(false);
        this.P.addView(this.T, h3f.e(-1, 68, 55));
        ImageView imageView = new ImageView(context);
        this.U = imageView;
        imageView.setImageResource(R.drawable.ic_ab_back);
        ImageView imageView2 = this.U;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        ImageView imageView3 = this.U;
        int themedColor = getThemedColor(i2);
        int themedColor2 = getThemedColor(i2);
        int i3 = cyb.c6;
        imageView3.setBackground(new sp9(cyb.W(themedColor, cyb.s(themedColor2, getThemedColor(i3)), bm.M(22.0f), bm.M(22.0f))));
        ImageView imageView4 = this.U;
        int i4 = cyb.A6;
        yxb resourceProvider = getResourceProvider();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        ezb.s(imageView4, i4, resourceProvider, mode);
        r9f.a(this.U);
        this.U.setContentDescription(hi6.M0(2131754874, null));
        this.U.setOnClickListener(new ap9(this, (byte) 2));
        this.T.addView(this.U, h3f.d(44, 44.0f, 51, 8.0f, 8.0f, 8.0f, 8.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.V = linearLayout;
        linearLayout.setOrientation(0);
        this.V.setBackground(new sp9(cyb.Y(bm.M(22.0f), getThemedColor(i2))));
        this.T.addView(this.V, h3f.d(82, 44.0f, 53, 8.0f, 8.0f, 8.0f, 8.0f));
        ImageView imageView5 = new ImageView(context);
        this.W = imageView5;
        imageView5.setImageResource(R.drawable.iv_undo);
        this.W.setScaleType(scaleType);
        ezb.R(this.W, cyb.c0(getThemedColor(i3), 1, -1), null, ezb.M(i3), getResourceProvider());
        ezb.s(this.W, i4, getResourceProvider(), mode);
        r9f.a(this.W);
        this.W.setContentDescription(hi6.M0(2131743445, null));
        this.W.setOnClickListener(new ap9(this, (byte) 3));
        this.V.addView(this.W, h3f.r(41, 41, 16));
        ImageView imageView6 = new ImageView(context);
        this.X = imageView6;
        imageView6.setImageResource(R.drawable.iv_redo);
        this.X.setScaleType(scaleType);
        ezb.R(this.X, cyb.c0(getThemedColor(i3), 1, -1), null, ezb.M(i3), getResourceProvider());
        ezb.s(this.X, i4, getResourceProvider(), mode);
        r9f.a(this.X);
        this.X.setContentDescription(hi6.M0(2131745984, null));
        this.X.setOnClickListener(new ap9(this, (byte) 4));
        this.V.addView(this.X, h3f.r(41, 41, 16));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.Z = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.Z.setClipToPadding(false);
        this.P.addView(this.Z, h3f.e(-1, rv7.p2, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.a0 = frameLayout3;
        frameLayout3.setClipChildren(false);
        this.a0.setClipToPadding(false);
        this.Z.addView(this.a0, h3f.e(-1, rv7.p2, 87));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.b0 = linearLayout2;
        linearLayout2.setClipToPadding(false);
        this.b0.setClipChildren(false);
        this.b0.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        this.a0.addView(this.b0, h3f.e(-1, 60, 87));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.Y = frameLayout4;
        this.a0.addView(frameLayout4, h3f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 60.0f));
        ImageView imageView7 = new ImageView(context);
        this.d0 = imageView7;
        imageView7.setImageDrawable(new sc(context));
        this.d0.setScaleType(scaleType);
        ezb.s(this.d0, i4, getResourceProvider(), mode);
        this.d0.setBackground(new sp9(cyb.W(getThemedColor(i2), cyb.s(getThemedColor(i2), getThemedColor(i3)), bm.M(22.0f), bm.M(22.0f))));
        this.b0.addView(this.d0, h3f.q(44, 44, 0.0f, 19, 0, 0, 8, 0));
        r9f.a(this.d0);
        this.d0.setContentDescription(hi6.M0(2131755003, null));
        this.d0.setOnClickListener(new ap9(this, (byte) 5));
        FrameLayout frameLayout5 = new FrameLayout(context);
        frameLayout5.setClipToPadding(false);
        frameLayout5.setClipChildren(false);
        FrameLayout frameLayout6 = new FrameLayout(context);
        frameLayout6.setBackground(new sp9(cyb.Y(bm.M(22.0f), getThemedColor(i2))));
        frameLayout5.addView(frameLayout6, h3f.e(-2, 44, 81));
        vc4 vc4Var = new vc4(context, (byte) 1);
        this.e0 = vc4Var;
        vc4Var.setClipToOutline(true);
        this.e0.setOutlineProvider(new sj((byte) 13));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.f0 = linearLayout3;
        linearLayout3.setPadding(bm.M(2.0f), 0, bm.M(2.0f), 0);
        this.f0.setOrientation(0);
        this.e0.addView(this.f0);
        frameLayout6.addView(this.e0, h3f.c(-1.0f, -1));
        p02 p02Var = new p02(context, 24);
        this.c0 = p02Var;
        p02Var.setPadding(bm.M(7.0f), bm.M(7.0f), bm.M(7.0f), bm.M(7.0f));
        ezb.s(this.c0, i4, getResourceProvider(), mode);
        ezb.R(this.c0, cyb.W(getThemedColor(i2), getThemedColor(i3), bm.M(20.0f), bm.M(20.0f)), ezb.M(i2), ezb.M(i3), getResourceProvider());
        this.c0.j(n02.e, false);
        this.f0.addView(this.c0, h3f.r(38, 38, 16));
        r9f.a(this.c0);
        this.c0.setContentDescription(hi6.M0(2131754880, null));
        this.c0.setOnClickListener(new ap9(this, (byte) 6));
        a0(R.drawable.iv_text, 1, false).setOnClickListener(new ky8(this, context, (byte) 8));
        a0(R.drawable.iv_lists, 2, true).setOnClickListener(new ap9(this, (byte) 7));
        a0(R.drawable.iv_table, 4, true).setOnClickListener(new ap9(this, (byte) 8));
        a0(R.drawable.iv_math, 7, true).setOnClickListener(new ap9(this, (byte) 9));
        ImageView imageView8 = new ImageView(context);
        this.h0 = imageView8;
        imageView8.setImageResource(R.drawable.outline_poll_attach_24);
        this.h0.setScaleType(scaleType);
        ezb.s(this.h0, i4, getResourceProvider(), mode);
        ezb.R(this.h0, cyb.W(getThemedColor(i2), getThemedColor(i3), bm.M(20.0f), bm.M(20.0f)), ezb.M(i2), ezb.M(i3), getResourceProvider());
        this.f0.addView(this.h0, h3f.t(38, 38, 16, 2, 0, 0, 0));
        r9f.a(this.h0);
        this.h0.setContentDescription(hi6.M0(2131754917, null));
        this.h0.setOnClickListener(new ap9(this, (byte) 11));
        this.b0.addView(frameLayout5, h3f.l(1.0f, 0, 44));
        qyb qybVar = new qyb((byte) 12, context, this);
        this.i0 = qybVar;
        qybVar.setOrientation(0);
        this.i0.setClipToPadding(false);
        this.i0.setClipChildren(false);
        this.i0.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        this.Z.addView(this.i0, h3f.e(-2, 60, 81));
        FrameLayout frameLayout7 = new FrameLayout(context);
        this.w0 = frameLayout7;
        frameLayout7.setClipChildren(false);
        this.w0.setClipToPadding(false);
        this.w0.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        this.Z.addView(this.w0, h3f.e(80, 60, 81));
        gb9 gb9Var = new gb9(context);
        this.x0 = gb9Var;
        gb9Var.f(R.raw.group_pip_delete_icon, bm.M(16.0f), bm.M(16.0f), null);
        db9 animatedDrawable = this.x0.getAnimatedDrawable();
        if (animatedDrawable != null) {
            animatedDrawable.h = true;
            animatedDrawable.G(0);
            animatedDrawable.L(0);
        }
        this.x0.setScaleType(scaleType);
        ezb.s(this.x0, i4, getResourceProvider(), mode);
        this.x0.setBackground(new sp9(cyb.Y(bm.M(22.0f), getThemedColor(i2))));
        this.w0.addView(this.x0, h3f.e(-1, -1, rv7.D1));
        FrameLayout frameLayout8 = new FrameLayout(context);
        frameLayout8.setBackground(new sp9(cyb.Y(bm.M(22.0f), getThemedColor(i2))));
        this.i0.addView(frameLayout8, h3f.c(44.0f, -2));
        op9 op9Var = new op9(this, context);
        this.k0 = op9Var;
        op9Var.setHorizontalScrollBarEnabled(false);
        this.k0.setClipToOutline(true);
        byte b3 = 14;
        this.k0.setOutlineProvider(new sj(b3));
        frameLayout8.addView(this.k0, h3f.c(-1.0f, -1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.j0 = linearLayout4;
        linearLayout4.setOrientation(0);
        this.j0.setPadding(bm.M(2.0f), 0, bm.M(2.0f), 0);
        this.k0.addView(this.j0, new FrameLayout.LayoutParams(-2, -1));
        b0(context, R.drawable.formatting_bold, 1, false);
        b0(context, R.drawable.formatting_italic, 2, false);
        b0(context, R.drawable.formatting_underline, 16, false);
        b0(context, R.drawable.formatting_strikethrough, 8, false);
        b0(context, R.drawable.formatting_spoiler, 256, false);
        b0(context, R.drawable.iv_code, 4, false);
        b0(context, R.drawable.formatting_marked, 65536, true);
        b0(context, R.drawable.iv_sub, TLObject.FLAG_14, true);
        b0(context, R.drawable.iv_super, 32768, true);
        pp9 pp9Var = new pp9(R.drawable.iv_quote, getResourceProvider(), context);
        this.v0 = pp9Var;
        pp9Var.setContentDescription(hi6.M0(2131746082, null));
        this.v0.setOnClickListener(new ap9(this, (byte) 12));
        LinearLayout linearLayout5 = this.j0;
        linearLayout5.addView(this.v0, h3f.t(38, 38, 16, linearLayout5.getChildCount() > 0 ? 2 : 0, 0, 0, 0));
        pp9 pp9Var2 = new pp9(R.drawable.iv_button, getResourceProvider(), context);
        this.s0 = pp9Var2;
        pp9Var2.setContentDescription(hi6.M0(2131745650, null));
        this.s0.setOnClickListener(new ap9(this, (byte) 13));
        LinearLayout linearLayout6 = this.j0;
        linearLayout6.addView(this.s0, h3f.t(38, 38, 16, linearLayout6.getChildCount() > 0 ? 2 : 0, 0, 0, 0));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.o0 = linearLayout7;
        linearLayout7.setOrientation(0);
        this.o0.setPadding(bm.M(2.0f), 0, bm.M(2.0f), 0);
        this.o0.setBackground(new sp9(cyb.Y(bm.M(22.0f), getThemedColor(i2))));
        this.i0.addView(this.o0, h3f.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        pp9 pp9Var3 = new pp9(R.drawable.media_link_24, getResourceProvider(), context);
        this.r0 = pp9Var3;
        pp9Var3.setContentDescription(hi6.M0(2131751703, null));
        this.r0.setOnClickListener(new ap9(this, b3));
        this.o0.addView(this.r0, h3f.r(38, 38, 16));
        pp9 pp9Var4 = new pp9(R.drawable.msg_calendar2, getResourceProvider(), context);
        this.t0 = pp9Var4;
        pp9Var4.setContentDescription(hi6.M0(2131754857, null));
        this.t0.setOnClickListener(new ap9(this, (byte) 15));
        this.o0.addView(this.t0, h3f.r(38, 38, 16));
        LinearLayout linearLayout8 = new LinearLayout(context);
        this.p0 = linearLayout8;
        linearLayout8.setOrientation(0);
        this.p0.setPadding(bm.M(2.0f), 0, bm.M(2.0f), 0);
        this.p0.setBackground(new sp9(cyb.Y(bm.M(22.0f), getThemedColor(i2))));
        this.i0.addView(this.p0, h3f.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        pp9 pp9Var5 = new pp9(R.drawable.iv_math, getResourceProvider(), context);
        this.u0 = pp9Var5;
        pp9Var5.d();
        arrayList.add(this.u0);
        this.u0.setContentDescription(hi6.M0(2131754859, null));
        this.u0.setOnClickListener(new ap9(this, (byte) 16));
        this.p0.addView(this.u0, h3f.r(38, 38, 16));
        LinearLayout linearLayout9 = new LinearLayout(context);
        this.n0 = linearLayout9;
        linearLayout9.setOrientation(0);
        this.n0.setPadding(bm.M(2.0f), 0, bm.M(2.0f), 0);
        this.n0.setBackground(new sp9(cyb.Y(bm.M(22.0f), getThemedColor(i2))));
        this.i0.addView(this.n0, 0, h3f.d(-2, 44.0f, 80, 0.0f, 0.0f, 8.0f, 0.0f));
        pp9 pp9Var6 = new pp9(0, getResourceProvider(), context);
        this.q0 = pp9Var6;
        pp9Var6.setImageDrawable(new sc(context));
        this.q0.setContentDescription(hi6.M0(2131755003, null));
        this.q0.setOnClickListener(new ap9(this, b));
        this.n0.addView(this.q0, h3f.r(38, 38, 16));
        yk3 yk3Var = new yk3(this, context, this.r != null ? R.drawable.input_done : j0() ? R.drawable.input_schedule : R.drawable.send_plane_24, getResourceProvider());
        this.z0 = yk3Var;
        yk3Var.setBackground(new sp9(cyb.Y(bm.M(22.0f), getThemedColor(cyb.Je))));
        r9f.a(this.z0);
        this.b0.addView(this.z0, h3f.q(44, 44, 0.0f, 5, 8, 0, 0, 0));
        this.z0.setContentDescription(hi6.M0(2131745274, null));
        this.z0.setOnClickListener(new ap9(this, b2));
        this.z0.setOnLongClickListener(new yt(this, (byte) 13));
        yk3 yk3Var2 = this.z0;
        if (yk3Var2 != null) {
            yk3Var2.setLocked(k0());
        }
        this.P.setPadding(0, bm.m, 0, 0);
        f0();
        D0(0, false);
        F0();
        this.P.getViewTreeObserver().addOnGlobalFocusChangeListener(new k92(this, (byte) 2));
        G0();
        if (this.e) {
            this.Q.F2();
            this.e = false;
        }
        np9 np9Var = this.P;
        this.fragmentView = np9Var;
        return np9Var;
    }

    public final void d0() {
        FrameLayout.LayoutParams layoutParams;
        o54 o54Var = this.B0;
        if (o54Var == null || (layoutParams = (FrameLayout.LayoutParams) o54Var.getLayoutParams()) == null) {
            return;
        }
        int round = Math.round((((this.P == null ? h0() : Math.max(h0(), ((r2.getMeasuredHeight() - this.P.getPaddingTop()) - bm.M(240.0f)) - this.U0)) - r1) * this.R0) + h0());
        if (layoutParams.height != round) {
            layoutParams.height = round;
            this.B0.setLayoutParams(layoutParams);
        }
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rv7.k5) {
            yk3 yk3Var = this.z0;
            if (yk3Var != null) {
                yk3Var.setLocked(k0());
            }
            G0();
        }
    }

    public final void f0() {
        FrameLayout.LayoutParams layoutParams;
        o54 o54Var = this.B0;
        if (o54Var != null && (layoutParams = (FrameLayout.LayoutParams) o54Var.getLayoutParams()) != null) {
            int i = layoutParams.bottomMargin;
            int i2 = this.U0;
            if (i != i2) {
                layoutParams.bottomMargin = i2;
                this.B0.setLayoutParams(layoutParams);
            }
        }
        d0();
        int max = Math.max(Math.max(this.E0, this.U0), this.V0);
        this.Q.setPadding(0, bm.M(60.0f), 0, bm.M(110.0f) + max);
        jr9 jr9Var = this.Q;
        int i3 = this.U0;
        int i4 = this.V0;
        int i5 = this.E0;
        jr9Var.X3 = i3;
        jr9Var.Y3 = i4;
        jr9Var.Z3 = i5;
        this.Z.setTranslationY(-max);
        this.S.setTranslationY(r0 + this.U0);
    }

    public final int h0() {
        Point point = bm.q;
        int i = point.x > point.y ? this.G0 : this.F0;
        return i <= 0 ? bm.M(200.0f) : i;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean hideKeyboardOnShow() {
        return false;
    }

    public final void i0(boolean z) {
        if (this.D0) {
            this.D0 = false;
            o54 o54Var = this.B0;
            if (o54Var != null) {
                o54Var.r(false);
                this.B0.z();
            }
        }
        ValueAnimator valueAnimator = this.Q0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.Q0 = null;
        }
        this.R0 = 0.0f;
        this.S0 = null;
        o54 o54Var2 = this.B0;
        if (o54Var2 != null) {
            o54Var2.setTranslationY(0.0f);
            this.B0.setVisibility(8);
        }
        if (this.C0 || this.E0 != 0) {
            this.C0 = false;
            this.E0 = 0;
            f0();
        }
        p02 p02Var = this.c0;
        if (p02Var != null) {
            p02Var.j(n02.e, z);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        jr9 jr9Var = this.Q;
        if (jr9Var == null || !jr9Var.w3.w()) {
            return super.isSwipeBackEnabled(motionEvent);
        }
        return false;
    }

    public final boolean j0() {
        gw1 gw1Var;
        return this.r == null && (gw1Var = this.K) != null && gw1Var.T7();
    }

    public final boolean k0() {
        if (lj7.s1(this.currentAccount).E4() || dlc.h(this.currentAccount).p()) {
            return false;
        }
        jr9 jr9Var = this.Q;
        return os9.d(jr9Var.u3, jr9Var.v3);
    }

    public final void l0(Context context, View view) {
        s06 s06Var = this.y0;
        if (s06Var != null) {
            s06Var.v();
            this.y0 = null;
        }
        final byte b = 0;
        final byte b2 = 1;
        boolean z = (lj7.s1(this.currentAccount).E4() || dlc.h(this.currentAccount).p()) ? false : true;
        final wl0 T2 = this.Q.T2();
        final s06 L = s06.L(this, view);
        L.h0 = true;
        s06 M = L.M();
        M.b(R.drawable.ic_ab_back, hi6.M0(2131753742, null), new uo1(L, (byte) 6), false);
        M.k();
        M.i(T2 != null && (T2.b instanceof TL_iv.pageBlockHeading1), R.drawable.iv_h1, null, hi6.M0(2131754015, null), new Runnable(this) { // from class: ep9
            public final /* synthetic */ tp9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                s06 s06Var2 = L;
                wl0 wl0Var = T2;
                tp9 tp9Var = this.b;
                switch (b3) {
                    case 0:
                        tp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading1());
                        s06Var2.v();
                        break;
                    case 1:
                        tp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading2());
                        s06Var2.v();
                        break;
                    case 2:
                        tp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading3());
                        s06Var2.v();
                        break;
                    case 3:
                        tp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading4());
                        s06Var2.v();
                        break;
                    case 4:
                        tp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading5());
                        s06Var2.v();
                        break;
                    default:
                        tp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading6());
                        s06Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(bm.q1("fonts/mw_bold.ttf"));
        final byte b3 = 2;
        M.B().a.setTextSize(1, goa.S0 + 2);
        M.i(T2 != null && (T2.b instanceof TL_iv.pageBlockHeading2), R.drawable.iv_h2, null, hi6.M0(2131754014, null), new Runnable(this) { // from class: ep9
            public final /* synthetic */ tp9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b2;
                s06 s06Var2 = L;
                wl0 wl0Var = T2;
                tp9 tp9Var = this.b;
                switch (b32) {
                    case 0:
                        tp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading1());
                        s06Var2.v();
                        break;
                    case 1:
                        tp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading2());
                        s06Var2.v();
                        break;
                    case 2:
                        tp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading3());
                        s06Var2.v();
                        break;
                    case 3:
                        tp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading4());
                        s06Var2.v();
                        break;
                    case 4:
                        tp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading5());
                        s06Var2.v();
                        break;
                    default:
                        tp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading6());
                        s06Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(bm.q1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, goa.S0 + 1);
        M.i(T2 != null && (T2.b instanceof TL_iv.pageBlockHeading3), R.drawable.iv_h3, null, hi6.M0(2131754013, null), new Runnable(this) { // from class: ep9
            public final /* synthetic */ tp9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b3;
                s06 s06Var2 = L;
                wl0 wl0Var = T2;
                tp9 tp9Var = this.b;
                switch (b32) {
                    case 0:
                        tp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading1());
                        s06Var2.v();
                        break;
                    case 1:
                        tp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading2());
                        s06Var2.v();
                        break;
                    case 2:
                        tp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading3());
                        s06Var2.v();
                        break;
                    case 3:
                        tp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading4());
                        s06Var2.v();
                        break;
                    case 4:
                        tp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading5());
                        s06Var2.v();
                        break;
                    default:
                        tp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading6());
                        s06Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(bm.q1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, goa.S0);
        final byte b4 = 3;
        M.i(T2 != null && (T2.b instanceof TL_iv.pageBlockHeading4), R.drawable.iv_h4, null, hi6.M0(2131754012, null), new Runnable(this) { // from class: ep9
            public final /* synthetic */ tp9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b4;
                s06 s06Var2 = L;
                wl0 wl0Var = T2;
                tp9 tp9Var = this.b;
                switch (b32) {
                    case 0:
                        tp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading1());
                        s06Var2.v();
                        break;
                    case 1:
                        tp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading2());
                        s06Var2.v();
                        break;
                    case 2:
                        tp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading3());
                        s06Var2.v();
                        break;
                    case 3:
                        tp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading4());
                        s06Var2.v();
                        break;
                    case 4:
                        tp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading5());
                        s06Var2.v();
                        break;
                    default:
                        tp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading6());
                        s06Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(bm.q1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, goa.S0 - 1);
        final byte b5 = 4;
        M.i(T2 != null && (T2.b instanceof TL_iv.pageBlockHeading5), R.drawable.iv_h5, null, hi6.M0(2131754011, null), new Runnable(this) { // from class: ep9
            public final /* synthetic */ tp9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b5;
                s06 s06Var2 = L;
                wl0 wl0Var = T2;
                tp9 tp9Var = this.b;
                switch (b32) {
                    case 0:
                        tp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading1());
                        s06Var2.v();
                        break;
                    case 1:
                        tp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading2());
                        s06Var2.v();
                        break;
                    case 2:
                        tp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading3());
                        s06Var2.v();
                        break;
                    case 3:
                        tp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading4());
                        s06Var2.v();
                        break;
                    case 4:
                        tp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading5());
                        s06Var2.v();
                        break;
                    default:
                        tp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading6());
                        s06Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(bm.q1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, goa.S0 - 2);
        final byte b6 = 5;
        M.i(T2 != null && (T2.b instanceof TL_iv.pageBlockHeading6), R.drawable.iv_h6, null, hi6.M0(2131754010, null), new Runnable(this) { // from class: ep9
            public final /* synthetic */ tp9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b6;
                s06 s06Var2 = L;
                wl0 wl0Var = T2;
                tp9 tp9Var = this.b;
                switch (b32) {
                    case 0:
                        tp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading1());
                        s06Var2.v();
                        break;
                    case 1:
                        tp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading2());
                        s06Var2.v();
                        break;
                    case 2:
                        tp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading3());
                        s06Var2.v();
                        break;
                    case 3:
                        tp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading4());
                        s06Var2.v();
                        break;
                    case 4:
                        tp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading5());
                        s06Var2.v();
                        break;
                    default:
                        tp9Var.Q.f5(wl0Var, new TL_iv.pageBlockHeading6());
                        s06Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(bm.q1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, goa.S0 - 3);
        boolean z2 = T2 != null && jr9.F3(T2.b);
        rp9 rp9Var = new rp9(context, R.drawable.iv_h);
        rp9Var.a(z);
        int i = cyb.A8;
        rp9Var.d = i;
        L.i(z2, 0, rp9Var, hi6.M0(2131754016, null), new j20(L, M, (byte) 10));
        L.B().a.setTypeface(bm.o());
        L.B().setPadding(bm.M(hi6.a0 ? 18.0f : 9.0f), 0, bm.M(hi6.a0 ? 9.0f : 18.0f), 0);
        L.i(T2 != null && (T2.b instanceof TL_iv.pageBlockParagraph), R.drawable.iv_text2, null, hi6.M0(2131753973, null), new zo9(this, T2, b5));
        L.i(T2 != null && (T2.b instanceof TL_iv.pageBlockBlockquote), R.drawable.iv_quote, null, hi6.M0(2131753981, null), new zo9(this, T2, (byte) 5));
        boolean z3 = T2 != null && (T2.b instanceof TL_iv.pageBlockPullquote);
        rp9 rp9Var2 = new rp9(context, R.drawable.iv_pullquote);
        rp9Var2.a(z);
        rp9Var2.d = i;
        L.i(z3, 0, rp9Var2, hi6.M0(2131753982, null), new zo9(this, T2, b2));
        L.B().setPadding(bm.M(hi6.a0 ? 18.0f : 9.0f), 0, bm.M(hi6.a0 ? 9.0f : 18.0f), 0);
        L.i(T2 != null && (T2.b instanceof TL_iv.pageBlockPreformatted), R.drawable.iv_code, null, hi6.M0(2131754040, null), new zo9(this, T2, b3));
        boolean z4 = T2 != null && (T2.b instanceof TL_iv.pageBlockFooter);
        rp9 rp9Var3 = new rp9(context, R.drawable.iv_footer);
        rp9Var3.a(z);
        rp9Var3.d = i;
        L.i(z4, 0, rp9Var3, hi6.M0(2131754017, null), new zo9(this, T2, b4));
        L.B().setPadding(bm.M(hi6.a0 ? 18.0f : 9.0f), 0, bm.M(hi6.a0 ? 9.0f : 18.0f), 0);
        L.c0();
        this.y0 = L;
    }

    public final void m0() {
        xq9 xq9Var = this.Q.w3;
        if (xq9Var != null && xq9Var.w()) {
            p0();
        } else {
            new qn9(this.currentAccount, getResourceProvider(), new hp9(this, (byte) 0), getParentActivity()).show();
        }
    }

    public final void n0(ab7 ab7Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, long j, ab7 ab7Var2, ab7 ab7Var3, vv1 vv1Var, boolean z, int i, int i2, aea aeaVar, long j2) {
        int i3 = this.currentAccount;
        if (ab7Var == null) {
            qga.Q(k5.a(i3), arrayList, arrayList2, arrayList3, arrayList4, j, ab7Var2, ab7Var3, vv1Var, z, i, i2, aeaVar, 0L, j2, 0L);
            return;
        }
        k5 a = k5.a(i3);
        gw1 gw1Var = this.K;
        sr3 sr3Var = qga.J;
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
            qga.j(pageBlock2, identityHashMap);
        }
        qga.B(a.a).u(ab7Var, richMessage, arrayList4, gw1Var, false);
    }

    public final /* synthetic */ void o0() {
        if (dlc.h(this.currentAccount).p()) {
            return;
        }
        showDialog(new rt8((e) this, 43, true));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        if (i2 == -1) {
            byte b = 14;
            if (i == 21) {
                if (intent == null || intent.getData() == null) {
                    return;
                }
                jr9 jr9Var = this.Q;
                Uri data = intent.getData();
                if (data == null) {
                    jr9Var.getClass();
                    return;
                } else {
                    if (jr9Var.getContext() != null) {
                        Utilities.e.b(new dk9(jr9Var, data, b));
                        return;
                    }
                    return;
                }
            }
            if (i == 1 || i == 14) {
                if (intent == null || intent.getData() == null) {
                    return;
                }
                this.Q.g2(intent.getData());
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
                o54 o54Var = this.B0;
                if (o54Var != null) {
                    o54Var.r(false);
                    this.B0.z();
                }
                c0(false);
                return false;
            }
        } else {
            if (this.C0) {
                i0(true);
                return false;
            }
            if (!this.Q.I2()) {
                return super.onBackPressed(z);
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final AnimatorSet onCustomTransitionAnimation(boolean z, Runnable runnable) {
        if (!z && !this.W0) {
            t0();
            this.W0 = true;
        }
        if (bm.R1() || this.s == null || this.w == null) {
            return super.onCustomTransitionAnimation(z, runnable);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        ac2 ac2Var = this.s;
        this.y = ac2Var.r;
        byte b = 0;
        ac2Var.e = false;
        ac2Var.invalidate();
        this.w.setAlpha(0.0f);
        this.w.p2.setVisibility(4);
        B0();
        float f = z ? 0.0f : 1.0f;
        this.J = f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
        this.F = true;
        this.P.invalidate();
        ofFloat.addUpdateListener(new dp9(this, b));
        ofFloat.addListener(new z88((Object) this, (Object) runnable, (byte) 11));
        FrameLayout frameLayout = this.T;
        if (z) {
            Property property = View.ALPHA;
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property, 0.0f, 1.0f);
            FrameLayout frameLayout2 = this.T;
            Property property2 = View.TRANSLATION_Y;
            animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(frameLayout2, (Property<FrameLayout, Float>) property2, -bm.M(16.0f), 0.0f), ObjectAnimator.ofFloat(this.a0, (Property<FrameLayout, Float>) property, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.a0, (Property<FrameLayout, Float>) property2, bm.M(16.0f), 0.0f), ObjectAnimator.ofFloat(this.Q, (Property<jr9, Float>) property, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.R, (Property<View, Float>) property, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.S, (Property<View, Float>) property, 0.0f, 1.0f));
        } else {
            Property property3 = View.ALPHA;
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property3, 0.0f);
            FrameLayout frameLayout3 = this.T;
            Property property4 = View.TRANSLATION_Y;
            animatorSet.playTogether(ofFloat, ofFloat3, ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property4, -bm.M(16.0f)), ObjectAnimator.ofFloat(this.a0, (Property<FrameLayout, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.a0, (Property<FrameLayout, Float>) property4, bm.M(16.0f), 0.0f), ObjectAnimator.ofFloat(this.Q, (Property<jr9, Float>) property3, 1.0f, 0.0f), ObjectAnimator.ofFloat(this.R, (Property<View, Float>) property3, 1.0f, 0.0f), ObjectAnimator.ofFloat(this.S, (Property<View, Float>) property3, 1.0f, 0.0f));
        }
        animatorSet.setDuration(420L);
        animatorSet.setInterpolator(f73.h);
        this.P.post(new zt(animatorSet, (byte) 1));
        return animatorSet;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        rv7.f(this.currentAccount).b(this, rv7.k5);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        fp9 fp9Var;
        rv7.f(this.currentAccount).n(this, rv7.k5);
        if (!this.W0) {
            t0();
            this.W0 = true;
        }
        gp9 gp9Var = this.O0;
        if (gp9Var != null) {
            this.O0 = null;
            bm.f3(gp9Var);
        }
        bd7 bd7Var = this.P0;
        if (bd7Var != null) {
            bd7Var.g();
            this.P0 = null;
        }
        jr9 jr9Var = this.Q;
        if (jr9Var != null) {
            jr9Var.J2();
        }
        x7c x7cVar = this.A0;
        if (x7cVar != null) {
            x7cVar.a();
        }
        super.onFragmentDestroy();
        o54 o54Var = this.B0;
        if (o54Var != null) {
            o54Var.A();
        }
        np9 np9Var = this.P;
        if (np9Var == null || (fp9Var = this.I0) == null) {
            return;
        }
        np9Var.r.remove(fp9Var);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.U0 = i4;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.S.getLayoutParams();
        layoutParams.height = bm.M(68.0f) + this.U0;
        this.S.setLayoutParams(layoutParams);
        f0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ndd onInsetsInternal(View view, ndd nddVar) {
        s06 s06Var;
        uw5 f = nddVar.a.f(3);
        int i = nddVar.a.f(8).d;
        this.V0 = i;
        int i2 = i - f.d;
        boolean z = this.H0;
        boolean z2 = i2 > bm.M(20.0f);
        this.H0 = z2;
        if (z2 && i2 > bm.M(50.0f) && !bm.E && !bm.R1()) {
            Point point = bm.q;
            if (point.x > point.y) {
                this.G0 = i2;
                lj7.d1().edit().putInt("kbd_height_land3", this.G0).commit();
            } else {
                this.F0 = i2;
                lj7.d1().edit().putInt("kbd_height", this.F0).commit();
            }
        }
        if (this.H0 && !z && this.C0 && !this.D0) {
            i0(false);
        }
        if (!this.H0 && z && (s06Var = this.y0) != null) {
            s06Var.v();
            this.y0 = null;
        }
        onInsets(f.a, f.b, f.c, f.d);
        return ndd.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            int i = cyb.X5;
            int themedColor = getThemedColor(i);
            int i2 = cyb.c6;
            int themedColor2 = getThemedColor(i2);
            int i3 = cyb.Je;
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
                view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{getThemedColor(i), cyb.p1(0.0f, getThemedColor(i))}));
            }
            View view2 = this.S;
            if (view2 != null) {
                view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{cyb.p1(0.0f, getThemedColor(i)), getThemedColor(i)}));
            }
            ImageView imageView = this.U;
            if (imageView != null) {
                imageView.setBackground(new sp9(cyb.W(getThemedColor(i), cyb.s(getThemedColor(i), getThemedColor(i2)), bm.M(22.0f), bm.M(22.0f))));
            }
            LinearLayout linearLayout = this.V;
            if (linearLayout != null) {
                linearLayout.setBackground(new sp9(cyb.Y(bm.M(22.0f), getThemedColor(i))));
            }
            ImageView imageView2 = this.d0;
            if (imageView2 != null) {
                imageView2.setBackground(new sp9(cyb.W(getThemedColor(i), cyb.s(getThemedColor(i), getThemedColor(i2)), bm.M(22.0f), bm.M(22.0f))));
            }
            gb9 gb9Var = this.x0;
            if (gb9Var != null) {
                gb9Var.setBackground(new sp9(cyb.Y(bm.M(22.0f), getThemedColor(i))));
            }
            LinearLayout linearLayout2 = this.o0;
            if (linearLayout2 != null) {
                linearLayout2.setBackground(new sp9(cyb.Y(bm.M(22.0f), getThemedColor(i))));
            }
            LinearLayout linearLayout3 = this.p0;
            if (linearLayout3 != null) {
                linearLayout3.setBackground(new sp9(cyb.Y(bm.M(22.0f), getThemedColor(i))));
            }
            LinearLayout linearLayout4 = this.n0;
            if (linearLayout4 != null) {
                linearLayout4.setBackground(new sp9(cyb.Y(bm.M(22.0f), getThemedColor(i))));
            }
            yk3 yk3Var = this.z0;
            if (yk3Var != null) {
                yk3Var.setBackground(new sp9(cyb.Y(bm.M(22.0f), getThemedColor(i3))));
            }
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        jr9 jr9Var;
        int i;
        jr9 jr9Var2;
        super.onTransitionAnimationStart(z, z2);
        if (z && !z2 && (i = this.c) >= 0 && (jr9Var2 = this.Q) != null) {
            int i2 = this.d;
            this.d = -1;
            this.c = -1;
            if (jr9Var2.b2(i, i2)) {
                return;
            }
            jr9Var2.post(new iq9(jr9Var2, i, i2, (byte) 0));
            return;
        }
        if (!z || z2) {
            return;
        }
        if ((this.b == null && this.f == null) || (jr9Var = this.Q) == null || jr9Var.d3()) {
            return;
        }
        jr9Var.post(new i92(jr9Var, (byte) 5));
    }

    public final void p0() {
        ar9 j2 = this.Q.j2();
        if (j2 != null) {
            TL_iv.RichMessage a = j2.a();
            if (a.blocks.isEmpty()) {
                return;
            }
            b1 b1Var = new b1(getParentActivity(), getResourceProvider());
            b1Var.j1(a);
            b1Var.b2 = new ah2(j2, (byte) 21);
            b1Var.show();
        }
    }

    public final boolean q0(View view) {
        gw1 gw1Var = this.K;
        if (gw1Var != null && this.r == null && !gw1Var.T7() && this.Q.n3() && !this.Q.p3()) {
            if (!this.Q.P3()) {
                H0();
                return false;
            }
            ArrayList<TL_iv.PageBlock> c3 = this.Q.c3();
            if (!c3.isEmpty()) {
                bd7 bd7Var = this.P0;
                if (bd7Var != null) {
                    bd7Var.f(false);
                    this.P0 = null;
                }
                bd7 bd7Var2 = new bd7(getParentActivity(), getResourceProvider());
                this.P0 = bd7Var2;
                byte b = 5;
                bd7Var2.setOnDismissListener(new yi8(this, b));
                long a = this.K.a();
                ab7 ab7Var = this.K.F5;
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.id = 0;
                tL_message.out = true;
                tL_message.peer_id = lj7.s1(this.currentAccount).y1(a);
                tL_message.from_id = lj7.s1(this.currentAccount).y1(dlc.h(this.currentAccount).e());
                tL_message.flags2 |= TLObject.FLAG_13;
                TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
                tL_message.rich_message = richMessage;
                richMessage.blocks = c3;
                richMessage.photos = this.Q.E2();
                tL_message.rich_message.documents = this.Q.B2();
                if (ab7Var != null && !ab7Var.p) {
                    TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                    tL_messageReplyHeader.flags |= 16;
                    tL_messageReplyHeader.reply_to_msg_id = ab7Var.f1();
                    tL_message.reply_to = tL_messageReplyHeader;
                }
                ab7 ab7Var2 = new ab7(this.currentAccount, tL_message, false, false);
                if (ab7Var != null && !ab7Var.p) {
                    ab7Var2.C = ab7Var;
                }
                ab7Var2.B0 = true;
                ab7Var2.X2 = Boolean.TRUE;
                ab7Var2.n0(null);
                ab7Var2.w1 = true;
                this.P0.r(io4.t(ab7Var2));
                this.z0.setScaleX(1.0f);
                this.z0.setScaleY(1.0f);
                i02 s = this.P0.s(this.z0, true, new ap9(this, (byte) 10));
                if (s != null) {
                    s.setBackground(new sp9(cyb.Y(bm.M(22.0f), getThemedColor(cyb.xi))));
                    bd7 bd7Var3 = this.P0;
                    int M = bm.M(44.0f);
                    bd7Var3.p0 = true;
                    bd7Var3.Y = M;
                }
                s06 K = s06.K(this, this.z0);
                boolean D = rlc.D(this.K.h());
                if (this.K.L4()) {
                    K.b(R.drawable.msg_calendar2, hi6.M0(D ? 2131745148 : 2131745499, null), new hu((Object) this, a, (byte) 28), false);
                    if (!D && a > 0) {
                        K.b(R.drawable.msg_online, hi6.M0(2131745220, null), new bp9(this, b), false);
                    }
                }
                if (!D) {
                    K.b(R.drawable.input_notify_off, hi6.M0(2131745217, null), new bp9(this, (byte) 6), false);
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

    public final void r0(int i, int i2) {
        jr9 jr9Var = this.Q;
        jr9Var.l4 = jr9Var.T2();
        b32 b32Var = new b32(getParentActivity(), this, false, false, true, getResourceProvider());
        b32Var.d3 = new kp9(this, b32Var);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = b32Var.p1;
        chatAttachAlertPhotoLayout.setIncludeVideosInGallery(true);
        chatAttachAlertPhotoLayout.getClass();
        ChatAttachAlertPhotoLayout.E0();
        b32Var.X0(1, true);
        b32Var.a0(i);
        b32Var.v4 = new jp9(this, b32Var);
        b32Var.Z0 = new jp9(this, b32Var);
        b32Var.Y0 = new lp9(this, b32Var);
        b32Var.v0();
        if (i2 != 0) {
            b32Var.I0(i2);
        }
        b32Var.v(true, false);
        b32Var.show();
    }

    public final boolean t0() {
        Runnable runnable;
        if (this.K == null || this.r != null || !this.Q.t2()) {
            return false;
        }
        TL_iv.RichMessage l2 = this.N ? null : this.Q.l2();
        if (l2 == null && (runnable = this.M) != null) {
            runnable.run();
        }
        ws1 ws1Var = this.K.a0;
        if (l2 != null && !this.N) {
            jr9 jr9Var = this.Q;
            if (jr9Var.n3() && !os9.d(jr9Var.u3, jr9Var.v3) && ws1Var != null) {
                SpannableStringBuilder g = os9.g(this.Q.u3);
                gw1 gw1Var = ws1Var.E3;
                if (ws1Var.F0 == null) {
                    return true;
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(g);
                qy3.m(spannableStringBuilder, ws1Var.F0.getPaint().getFontMetricsInt(), false, null, 0);
                bn[] bnVarArr = (bn[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), bn.class);
                if (bnVarArr != null) {
                    for (bn bnVar : bnVarArr) {
                        bnVar.applyFontMetrics(ws1Var.F0.getPaint().getFontMetricsInt(), qm.f());
                    }
                }
                ta9.c(spannableStringBuilder);
                if (gw1Var != null) {
                    CharSequence[] charSequenceArr = {new SpannableStringBuilder(spannableStringBuilder)};
                    py6.d0(ws1Var.R).U1(gw1Var.a(), gw1Var.M5(gw1Var.F5), charSequenceArr[0], py6.d0(ws1Var.R).Y(charSequenceArr, true, false), null, null, null, 0L, false, false, null);
                }
                ws1Var.setRichDraftPreview(null);
                if (ws1Var.F0.getText() != null) {
                    ws1Var.F0.getText().clear();
                }
                ws1Var.setFieldText(spannableStringBuilder);
                return true;
            }
        }
        py6 mediaDataController = getMediaDataController();
        long a = this.K.a();
        gw1 gw1Var2 = this.K;
        mediaDataController.U1(a, gw1Var2.M5(gw1Var2.F5), "", null, null, null, null, 0L, false, false, l2);
        TL_iv.RichMessage richMessage = l2;
        if (ws1Var == null) {
            return true;
        }
        ws1Var.setRichDraftPreview(richMessage);
        return true;
    }

    public final yo9 u0() {
        yo9 focusedEditTextOrNull = this.Q.getFocusedEditTextOrNull();
        if (focusedEditTextOrNull == null) {
            yo9 yo9Var = this.S0;
            return yo9Var != null ? yo9Var : this.Q.S2();
        }
        this.S0 = focusedEditTextOrNull;
        this.T0 = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
        return focusedEditTextOrNull;
    }

    public final int v0(yo9 yo9Var) {
        return (yo9Var != this.S0 || this.Q.getFocusedEditTextOrNull() == yo9Var) ? Math.max(0, yo9Var.getSelectionEnd()) : Math.min(this.T0, yo9Var.length());
    }

    public final void w0() {
        byte b = 4;
        byte b2 = 0;
        if (!k0()) {
            if (j0()) {
                dk.I(getParentActivity(), this.K.a(), new r89(this, b), getResourceProvider());
                return;
            } else {
                x0(0, 0, true);
                return;
            }
        }
        Activity parentActivity = getParentActivity();
        jr9 jr9Var = this.Q;
        Objects.requireNonNull(jr9Var);
        s0(getResourceProvider(), parentActivity, new i92(jr9Var, b2), new bp9(this, b));
    }

    /* JADX WARN: Type inference failed for: r0v19, types: [gp9] */
    public final void x0(final int i, final int i2, final boolean z) {
        ws1 ws1Var;
        e02 e02Var;
        if (k0()) {
            Activity parentActivity = getParentActivity();
            jr9 jr9Var = this.Q;
            Objects.requireNonNull(jr9Var);
            s0(getResourceProvider(), parentActivity, new i92(jr9Var, (byte) 0), new bp9(this, (byte) 4));
            return;
        }
        if (this.K == null || !this.Q.n3() || this.Q.p3()) {
            return;
        }
        if (!this.Q.P3()) {
            H0();
            return;
        }
        if (!lj7.s1(this.currentAccount).E4()) {
            ws1 ws1Var2 = this.K.a0;
            if (ws1Var2 != null) {
                this.N = true;
                Runnable runnable = this.L;
                if (runnable != null) {
                    runnable.run();
                }
                ws1Var2.C1(os9.g(this.Q.u3), z, i, i2);
                finishFragment();
                return;
            }
            return;
        }
        this.N = true;
        final ArrayList c3 = this.Q.c3();
        if (c3.isEmpty()) {
            return;
        }
        final ArrayList E2 = this.Q.E2();
        final ArrayList B2 = this.Q.B2();
        final ArrayList a = ns9.a(this.currentAccount, c3);
        final long a2 = this.K.a();
        gw1 gw1Var = this.K;
        final ab7 ab7Var = gw1Var.F5;
        final ab7 ab7Var2 = gw1Var.m4;
        final vv1 vv1Var = gw1Var.D5;
        final long i7 = gw1Var.i7();
        final aea W6 = this.K.W6();
        final ab7 ab7Var3 = this.r;
        ?? r0 = new Runnable() { // from class: gp9
            @Override // java.lang.Runnable
            public final void run() {
                tp9.this.n0(ab7Var3, c3, E2, B2, a, a2, ab7Var, ab7Var2, vv1Var, z, i, i2, W6, i7);
            }
        };
        Runnable runnable2 = this.L;
        if (runnable2 != null) {
            runnable2.run();
        }
        if (ab7Var3 == null && (ws1Var = this.K.a0) != null && (e02Var = ws1Var.O3) != null) {
            e02Var.p(null, z, i, i2, 0L);
        }
        if (i == 0 || ab7Var3 != null) {
            r0.run();
            finishFragment();
        } else {
            this.O0 = r0;
            finishFragment();
        }
    }

    public final void y0(boolean z) {
        ArrayList arrayList = this.m0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            pp9 pp9Var = (pp9) obj;
            if (((Integer) pp9Var.getTag()).intValue() == 1) {
                pp9Var.setEnabled(z);
            }
        }
    }

    public final void z0(boolean z, boolean z2) {
        pp9 pp9Var = this.r0;
        if (pp9Var != null) {
            pp9Var.setEnabled(z);
        }
        pp9 pp9Var2 = this.s0;
        if (pp9Var2 != null) {
            pp9Var2.setEnabled(z2);
        }
        pp9 pp9Var3 = this.t0;
        if (pp9Var3 != null) {
            pp9Var3.setEnabled(z);
        }
        pp9 pp9Var4 = this.u0;
        if (pp9Var4 != null) {
            pp9Var4.setEnabled(z);
        }
    }

    public tp9(String str) {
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
        this.N0 = new bp9(this, (byte) 0);
        this.f = str;
    }

    public tp9(TL_iv.RichMessage richMessage) {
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
        this.N0 = new bp9(this, (byte) 0);
        this.b = richMessage;
    }
}

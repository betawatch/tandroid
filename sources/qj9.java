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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class qj9 extends e implements kp7 {
    public ds2 A0;
    public t34 B0;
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
    public cj9 I0;
    public float J;
    public int J0;
    public zv1 K;
    public boolean K0;
    public Runnable L;
    public int L0;
    public Runnable M;
    public boolean M0;
    public boolean N;
    public final Runnable N0;
    public final ArrayList O;
    public dj9 O0;
    public jj9 P;
    public r87 P0;
    public hl9 Q;
    public ValueAnimator Q0;
    public View R;
    public float R0;
    public View S;
    public vi9 S0;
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
    public h02 c0;
    public int d;
    public ImageView d0;
    public boolean e;
    public kj9 e0;
    public final String f;
    public LinearLayout f0;
    public final ArrayList g0;
    public CharSequence h;
    public ImageView h0;
    public qrb i0;
    public LinearLayout j0;
    public lj9 k0;
    public int l0;
    public final ArrayList m0;
    public CharSequence n;
    public LinearLayout n0;
    public LinearLayout o0;
    public LinearLayout p0;
    public mj9 q0;
    public s67 r;
    public mj9 r0;
    public db2 s;
    public mj9 s0;
    public mj9 t0;
    public mj9 u0;
    public mj9 v0;
    public ns1 w;
    public FrameLayout w0;
    public final Rect x;
    public t49 x0;
    public jm0 y;
    public bw5 y0;
    public kj3 z0;

    public qj9(Editable editable) {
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
        this.N0 = new yi9(this, (byte) 0);
        this.a = editable;
    }

    public static String d0(int i) {
        if (i == 1) {
            return nd6.M0(2131754849, null);
        }
        if (i == 2) {
            return nd6.M0(2131754855, null);
        }
        if (i == 4) {
            return nd6.M0(2131754850, null);
        }
        if (i == 7) {
            return nd6.M0(2131754859, null);
        }
        if (i != 9) {
            return null;
        }
        return nd6.M0(2131754864, null);
    }

    public static String f0(int i) {
        if (i == 1) {
            return nd6.M0(2131753632, null);
        }
        if (i == 2) {
            return nd6.M0(2131748809, null);
        }
        if (i == 16) {
            return nd6.M0(2131743512, null);
        }
        if (i == 8) {
            return nd6.M0(2131744058, null);
        }
        if (i == 256) {
            return nd6.M0(2131744887, null);
        }
        if (i == 4) {
            return nd6.M0(2131748072, null);
        }
        if (i == 65536) {
            return nd6.M0(2131749025, null);
        }
        if (i == 16384) {
            return nd6.M0(2131744046, null);
        }
        if (i == 32768) {
            return nd6.M0(2131743948, null);
        }
        return null;
    }

    public static void r0(wqb wqbVar, Context context, final Runnable runnable, final Runnable runnable2) {
        final byte b = 1;
        final byte b2 = 0;
        final my0 h = mk9.h(1, wqbVar, context, false);
        LinearLayout j = mk9.j(context, 1);
        h.O = j;
        ImageView k = te4.k(context, R.drawable.large_article);
        k.setScaleType(ImageView.ScaleType.CENTER);
        int L = hm.L(80.0f);
        int i = brb.Fi;
        ShapeDrawable K = brb.K(L, brb.v0(i, wqbVar));
        wrb M = asb.M(i);
        k.setBackground(K);
        asb.j(k, K, M, null, wqbVar);
        j.addView(k, dve.t(80, 80, 1, 0, 18, 0, 0));
        TextView textView = new TextView(context);
        textView.setText(nd6.M0(2131754002, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(hm.o());
        textView.setGravity(17);
        int i2 = brb.G6;
        asb.X(textView, i2, wqbVar);
        TextView m = um8.m(j, textView, dve.t(-1, -2, 49, 25, 16, 25, 0), context);
        m.setText(hm.S2(nd6.M0(2131754003, null)));
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        asb.X(m, i2, wqbVar);
        j.addView(m, dve.t(-1, -2, 49, 25, 11, 25, 0));
        c61 i3 = yqb.i(24, wqbVar, context, true);
        i3.setText(nd6.M0(2131754004, null));
        j.addView(i3, dve.t(-1, 48, 49, 14, 31, 14, 0));
        c61 i4 = yqb.i(24, wqbVar, context, false);
        i4.setText(nd6.M0(2131754005, null));
        j.addView(i4, dve.t(-1, 48, 49, 14, 2, 14, 6));
        h.show();
        i3.setOnClickListener(new View.OnClickListener() { // from class: zi9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                Runnable runnable3 = runnable2;
                my0 my0Var = h;
                switch (b3) {
                    case 0:
                        my0Var.dismiss();
                        runnable3.run();
                        break;
                    default:
                        my0Var.dismiss();
                        runnable3.run();
                        break;
                }
            }
        });
        i4.setOnClickListener(new View.OnClickListener() { // from class: zi9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                Runnable runnable3 = runnable;
                my0 my0Var = h;
                switch (b3) {
                    case 0:
                        my0Var.dismiss();
                        runnable3.run();
                        break;
                    default:
                        my0Var.dismiss();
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
        this.I[0] = (int) (r0[0] - (this.w.F0.getX() - hm.L(16.0f)));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B0() {
        ml0 O2;
        int i;
        int size;
        int i2;
        cpb textSelectionHelper = this.Q.getTextSelectionHelper();
        if (textSelectionHelper == null || !textSelectionHelper.w()) {
            O2 = this.Q.O2();
        } else {
            int i3 = textSelectionHelper.p0;
            O2 = i3 == textSelectionHelper.s0 ? this.Q.C4(i3) : null;
        }
        if (this.Q.P2() == null) {
            if (O2 != null) {
                if (!O2.a() && !O2.b() && !O2.c()) {
                    TL_iv.PageBlock pageBlock = O2.b;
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
                                mj9 mj9Var = (mj9) obj;
                                int intValue = ((Integer) mj9Var.getTag()).intValue();
                                mj9Var.setSelected(i == intValue);
                                if (i == intValue) {
                                    mj9Var.setEnabled(true);
                                    if (O2 == null) {
                                        mj9Var.a();
                                    } else if (i == 1) {
                                        TL_iv.PageBlock pageBlock2 = O2.b;
                                        if (pageBlock2 instanceof TL_iv.pageBlockHeading1) {
                                            mj9Var.e(R.drawable.iv_h1);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockHeading2) {
                                            mj9Var.e(R.drawable.iv_h2);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockHeading3) {
                                            mj9Var.e(R.drawable.iv_h3);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockHeading4) {
                                            mj9Var.e(R.drawable.iv_h4);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockHeading5) {
                                            mj9Var.e(R.drawable.iv_h5);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockHeading6) {
                                            mj9Var.e(R.drawable.iv_h6);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockPreformatted) {
                                            mj9Var.e(R.drawable.iv_code);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockBlockquote) {
                                            mj9Var.e(R.drawable.iv_quote);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockPullquote) {
                                            mj9Var.e(R.drawable.iv_pullquote);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockFooter) {
                                            mj9Var.e(R.drawable.iv_footer);
                                        } else {
                                            mj9Var.a();
                                        }
                                    } else if (i == 2) {
                                        if (O2.a()) {
                                            mj9Var.e(R.drawable.iv_todo);
                                        } else if (O2.c()) {
                                            mj9Var.e(R.drawable.iv_ordered_list);
                                        } else {
                                            mj9Var.a();
                                        }
                                    } else if (i == 8) {
                                        mj9Var.e(R.drawable.iv_details);
                                    } else {
                                        mj9Var.a();
                                    }
                                } else {
                                    mj9Var.setEnabled(i != 4);
                                    mj9Var.a();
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
            ViewPropertyAnimator duration = this.b0.animate().alpha(this.L0 == 0 ? 1.0f : 0.0f).scaleX(this.L0 == 0 ? 1.0f : 0.8f).scaleY(this.L0 == 0 ? 1.0f : 0.8f).translationY(this.L0 == 0 ? 0.0f : hm.L(30.0f)).setDuration(420L);
            r53 r53Var = r53.h;
            duration.setInterpolator(r53Var).withEndAction(new yi9(this, (byte) 1)).start();
            this.i0.setVisibility(0);
            this.i0.animate().alpha(this.L0 == 1 ? 1.0f : 0.0f).scaleX(this.L0 == 1 ? 1.0f : 0.8f).scaleY(this.L0 == 1 ? 1.0f : 0.8f).translationY(this.L0 == 1 ? 0.0f : hm.L(30.0f)).setDuration(420L).setInterpolator(r53Var).withEndAction(new yi9(this, (byte) 2)).start();
            this.w0.setVisibility(0);
            this.w0.animate().alpha(this.L0 == 2 ? 1.0f : 0.0f).scaleX(this.L0 == 2 ? 1.0f : 0.8f).scaleY(this.L0 == 2 ? 1.0f : 0.8f).setDuration(420L).setInterpolator(r53Var).withEndAction(new yi9(this, (byte) 3)).start();
            return;
        }
        linearLayout.setVisibility(i == 0 ? 0 : 8);
        this.b0.setAlpha(i == 0 ? 1.0f : 0.0f);
        this.b0.setScaleX(i == 0 ? 1.0f : 0.8f);
        this.b0.setScaleY(i == 0 ? 1.0f : 0.8f);
        this.b0.setTranslationY(i == 0 ? 0.0f : hm.L(30.0f));
        this.i0.setVisibility(i == 1 ? 0 : 8);
        this.i0.setAlpha(i == 1 ? 1.0f : 0.0f);
        this.i0.setScaleX(i == 1 ? 1.0f : 0.8f);
        this.i0.setScaleY(i == 1 ? 1.0f : 0.8f);
        this.i0.setTranslationY(i == 1 ? 0.0f : hm.L(30.0f));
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
        cpb textSelectionHelper = this.Q.getTextSelectionHelper();
        ArrayList arrayList = this.m0;
        if (arrayList.isEmpty() || textSelectionHelper == null || !textSelectionHelper.w()) {
            return;
        }
        mj9 mj9Var = this.v0;
        boolean z3 = false;
        if (mj9Var != null) {
            hl9 hl9Var = this.Q;
            int[] F4 = hl9Var.F4();
            mj9Var.setSelected(F4 != null && hl9Var.F3(F4[0], F4[1]));
        }
        boolean J3 = this.Q.J3();
        hl9 hl9Var2 = this.Q;
        if (J3) {
            cpb textSelectionHelper2 = hl9Var2.getTextSelectionHelper();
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
                mj9 mj9Var2 = (mj9) obj;
                mj9Var2.setSelected(this.Q.I3(((Integer) mj9Var2.getTag()).intValue(), i, i2, i4, i3, i5));
            }
            boolean z4 = i2 == i3;
            vi9 S4 = z4 ? this.Q.S4(i, i2) : null;
            int max3 = Math.max(0, Math.min(i4, i5));
            int max4 = S4 == null ? 0 : Math.max(0, Math.min(Math.max(i4, i5), S4.length()));
            mj9 mj9Var3 = this.r0;
            if (mj9Var3 != null) {
                mj9Var3.setSelected(S4 != null && max3 < max4 && ep9.h(S4.getText(), max3, max4));
            }
            mj9 mj9Var4 = this.t0;
            if (mj9Var4 != null) {
                if (S4 != null && max3 < max4 && ep9.g(S4.getText(), max3, max4)) {
                    z3 = true;
                }
                mj9Var4.setSelected(z3);
            }
            x0(true);
            y0(z4, this.Q.i2());
            return;
        }
        if (hl9Var2.u3()) {
            cpb textSelectionHelper3 = this.Q.getTextSelectionHelper();
            vi9 q2 = this.Q.q2(textSelectionHelper3.p0);
            int i7 = textSelectionHelper3.r0;
            int i8 = textSelectionHelper3.u0;
            if (q2 == null) {
                max2 = 0;
                max = 0;
            } else {
                max = Math.max(0, Math.min(Math.min(i7, i8), q2.length()));
                max2 = Math.max(0, Math.min(Math.max(i7, i8), q2.length()));
            }
            int size2 = arrayList.size();
            int i9 = 0;
            while (i9 < size2) {
                Object obj2 = arrayList.get(i9);
                i9++;
                mj9 mj9Var5 = (mj9) obj2;
                mj9Var5.setSelected((q2 == null || max >= max2 || (q2.c(max, max2) & ((Integer) mj9Var5.getTag()).intValue()) == 0) ? false : true);
            }
            mj9 mj9Var6 = this.r0;
            if (mj9Var6 != null) {
                mj9Var6.setSelected(q2 != null && max < max2 && ep9.h(q2.getText(), max, max2));
            }
            mj9 mj9Var7 = this.t0;
            if (mj9Var7 != null) {
                if (q2 != null && max < max2 && ep9.g(q2.getText(), max, max2)) {
                    z3 = true;
                }
                mj9Var7.setSelected(z3);
            }
            x0(true);
            y0(true, this.Q.i2());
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
            mj9 mj9Var8 = (mj9) arrayList.get(i14);
            mj9Var8.setSelected(z5 && this.Q.H3(((Integer) mj9Var8.getTag()).intValue(), i10, i12, i11, i13));
            i14 = i15;
        }
        x0(!this.Q.G3());
        mj9 mj9Var9 = this.r0;
        if (mj9Var9 != null) {
            if (z5) {
                Editable L4 = this.Q.L4(i10, i12, i11, i13);
                if (L4 == null ? false : ep9.h(L4, Math.max(0, Math.min(i12, i13)), Math.max(i12, i13))) {
                    z2 = true;
                    mj9Var9.setSelected(z2);
                }
            }
            z2 = false;
            mj9Var9.setSelected(z2);
        }
        mj9 mj9Var10 = this.t0;
        if (mj9Var10 != null) {
            if (z5) {
                Editable L42 = this.Q.L4(i10, i12, i11, i13);
                if (L42 == null ? false : ep9.g(L42, Math.max(0, Math.min(i12, i13)), Math.max(i12, i13))) {
                    z = true;
                    mj9Var10.setSelected(z);
                }
            }
            z = false;
            mj9Var10.setSelected(z);
        }
        if (z5 && i10 == i11) {
            z3 = true;
        }
        y0(z3, this.Q.i2());
    }

    public final void E0() {
        boolean o2 = this.Q.o2();
        uj9 uj9Var = this.Q.R3;
        boolean z = (uj9Var == null || uj9Var.c.isEmpty()) ? false : true;
        ImageView imageView = this.W;
        if (imageView != null) {
            imageView.setEnabled(o2);
            this.W.setAlpha(o2 ? 1.0f : 0.35f);
        }
        ImageView imageView2 = this.X;
        if (imageView2 != null) {
            imageView2.setEnabled(z);
            this.X.setAlpha(z ? 1.0f : 0.35f);
        }
    }

    public final void F0() {
        int i = 0;
        boolean z = (ye7.t1(this.currentAccount).E4() || aec.h(this.currentAccount).p()) ? false : true;
        ArrayList arrayList = this.O;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((mj9) obj).setPremiumLocked(z);
        }
    }

    public final void G0() {
        if (this.z0 == null) {
            return;
        }
        boolean K3 = this.Q.K3();
        this.z0.setEnabled(K3);
        um8.s(this.z0.animate(), K3 ? 1.0f : 0.5f, 150L);
    }

    public final mj9 Z(int i, int i2, boolean z) {
        mj9 mj9Var = new mj9(i, getResourceProvider(), this.f0.getContext());
        if (z) {
            mj9Var.d();
            this.O.add(mj9Var);
        }
        mj9Var.setTag(Integer.valueOf(i2));
        mj9Var.setContentDescription(d0(i2));
        this.g0.add(mj9Var);
        LinearLayout linearLayout = this.f0;
        linearLayout.addView(mj9Var, dve.t(38, 38, 16, linearLayout.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
        return mj9Var;
    }

    public final void a0(Context context, int i, int i2, boolean z) {
        mj9 mj9Var = new mj9(i, getResourceProvider(), context);
        if (z) {
            mj9Var.d();
            this.O.add(mj9Var);
        }
        mj9Var.setTag(Integer.valueOf(i2));
        mj9Var.setContentDescription(f0(i2));
        mj9Var.setOnClickListener(new w0(this, i2, (byte) 22));
        this.m0.add(mj9Var);
        LinearLayout linearLayout = this.j0;
        linearLayout.addView(mj9Var, dve.t(38, 38, 16, linearLayout.getChildCount() > 0 ? 2 : 0, 0, 0, 0));
    }

    public final void b0(boolean z) {
        ValueAnimator valueAnimator = this.Q0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.Q0 = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.R0, z ? 1.0f : 0.0f);
        this.Q0 = ofFloat;
        ofFloat.addUpdateListener(new aj9(this, (byte) 1));
        this.Q0.setInterpolator(r53.h);
        this.Q0.setDuration(250L);
        this.Q0.start();
    }

    public final void c0() {
        FrameLayout.LayoutParams layoutParams;
        t34 t34Var = this.B0;
        if (t34Var == null || (layoutParams = (FrameLayout.LayoutParams) t34Var.getLayoutParams()) == null) {
            return;
        }
        int round = Math.round((((this.P == null ? g0() : Math.max(g0(), ((r2.getMeasuredHeight() - this.P.getPaddingTop()) - hm.L(240.0f)) - this.U0)) - r1) * this.R0) + g0());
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
        this.P = new jj9(this, context);
        byte b = 1;
        setHasOwnBackground(true);
        this.P.setFocusable(true);
        this.P.setFocusableInTouchMode(true);
        if (Build.VERSION.SDK_INT >= 26) {
            this.P.setDefaultFocusHighlightEnabled(false);
        }
        this.F0 = ye7.e1().getInt("kbd_height", hm.L(200.0f));
        this.G0 = ye7.e1().getInt("kbd_height_land3", hm.L(200.0f));
        cj9 cj9Var = new cj9();
        this.I0 = cj9Var;
        this.P.r.add(cj9Var);
        byte b2 = 3;
        hl9 hl9Var = new hl9(context, this.currentAccount, getResourceProvider(), new ha9(this, b2));
        this.Q = hl9Var;
        hl9Var.setFileRefParentObject(this.r);
        this.P.addView(this.Q, dve.e(-1, -1, op7.D1));
        this.P.addView(this.Q.getOverlayView(), dve.c(-1.0f, -1));
        TL_iv.RichMessage richMessage = this.b;
        if (richMessage != null) {
            hl9 hl9Var2 = this.Q;
            ArrayList arrayList2 = hl9Var2.t3;
            hl9Var2.s3 = richMessage;
            hl9.U2(arrayList2, richMessage.blocks, hl9Var2.u3);
            hl9Var2.U3();
            for (int i = 0; i < arrayList2.size(); i++) {
                hl9Var2.y4((ml0) arrayList2.get(i));
            }
            hl9Var2.g3.O(false);
        } else {
            String str = this.f;
            if (str != null) {
                hl9 hl9Var3 = this.Q;
                CharSequence charSequence = this.h;
                CharSequence charSequence2 = this.n;
                HashMap hashMap = hl9Var3.u3;
                ArrayList arrayList3 = hl9Var3.t3;
                if (!TextUtils.isEmpty(charSequence)) {
                    hl9.U2(arrayList3, mm9.b(charSequence), hashMap);
                }
                arrayList3.addAll(hl9Var3.z4(ol9.z(str, hashMap)));
                if (!TextUtils.isEmpty(charSequence2)) {
                    hl9.U2(arrayList3, mm9.b(charSequence2), hashMap);
                }
                hl9Var3.U3();
                hl9Var3.g3.O(false);
            } else {
                Editable editable = this.a;
                if (editable != null) {
                    this.Q.setInitialText(editable);
                }
            }
        }
        uj9 uj9Var = this.Q.R3;
        if (uj9Var != null) {
            uj9Var.j();
        }
        View view = new View(context);
        this.R = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i2 = brb.d6;
        view.setBackground(new GradientDrawable(orientation, new int[]{getThemedColor(i2), brb.p1(0.0f, getThemedColor(i2))}));
        this.P.addView(this.R, dve.e(-1, 68, 55));
        View view2 = new View(context);
        this.S = view2;
        view2.setBackground(new GradientDrawable(orientation, new int[]{brb.p1(0.0f, getThemedColor(i2)), getThemedColor(i2)}));
        this.P.addView(this.S, dve.e(-1, 68, 87));
        FrameLayout frameLayout = new FrameLayout(context);
        this.T = frameLayout;
        frameLayout.setClipChildren(false);
        this.T.setClipToPadding(false);
        this.P.addView(this.T, dve.e(-1, 68, 55));
        ImageView imageView = new ImageView(context);
        this.U = imageView;
        imageView.setImageResource(R.drawable.ic_ab_back);
        ImageView imageView2 = this.U;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        ImageView imageView3 = this.U;
        int themedColor = getThemedColor(i2);
        int themedColor2 = getThemedColor(i2);
        int i3 = brb.i6;
        imageView3.setBackground(new pj9(brb.Z(themedColor, brb.v(themedColor2, getThemedColor(i3)), hm.L(22.0f), hm.L(22.0f))));
        ImageView imageView4 = this.U;
        int i4 = brb.G6;
        wqb resourceProvider = getResourceProvider();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        asb.s(imageView4, i4, resourceProvider, mode);
        s1f.a(this.U);
        this.U.setContentDescription(nd6.M0(2131754874, null));
        this.U.setOnClickListener(new xi9(this, (byte) 2));
        this.T.addView(this.U, dve.d(44, 44.0f, 51, 8.0f, 8.0f, 8.0f, 8.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.V = linearLayout;
        linearLayout.setOrientation(0);
        this.V.setBackground(new pj9(brb.b0(hm.L(22.0f), getThemedColor(i2))));
        this.T.addView(this.V, dve.d(82, 44.0f, 53, 8.0f, 8.0f, 8.0f, 8.0f));
        ImageView imageView5 = new ImageView(context);
        this.W = imageView5;
        imageView5.setImageResource(R.drawable.iv_undo);
        this.W.setScaleType(scaleType);
        asb.R(this.W, brb.f0(getThemedColor(i3), 1, -1), null, asb.M(i3), getResourceProvider());
        asb.s(this.W, i4, getResourceProvider(), mode);
        s1f.a(this.W);
        this.W.setContentDescription(nd6.M0(2131743510, null));
        this.W.setOnClickListener(new xi9(this, b2));
        this.V.addView(this.W, dve.r(41, 41, 16));
        ImageView imageView6 = new ImageView(context);
        this.X = imageView6;
        imageView6.setImageResource(R.drawable.iv_redo);
        this.X.setScaleType(scaleType);
        asb.R(this.X, brb.f0(getThemedColor(i3), 1, -1), null, asb.M(i3), getResourceProvider());
        asb.s(this.X, i4, getResourceProvider(), mode);
        s1f.a(this.X);
        this.X.setContentDescription(nd6.M0(2131746037, null));
        this.X.setOnClickListener(new xi9(this, (byte) 4));
        this.V.addView(this.X, dve.r(41, 41, 16));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.Z = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.Z.setClipToPadding(false);
        this.P.addView(this.Z, dve.e(-1, op7.p2, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.a0 = frameLayout3;
        frameLayout3.setClipChildren(false);
        this.a0.setClipToPadding(false);
        this.Z.addView(this.a0, dve.e(-1, op7.p2, 87));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.b0 = linearLayout2;
        linearLayout2.setClipToPadding(false);
        this.b0.setClipChildren(false);
        this.b0.setPadding(hm.L(8.0f), hm.L(8.0f), hm.L(8.0f), hm.L(8.0f));
        this.a0.addView(this.b0, dve.e(-1, 60, 87));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.Y = frameLayout4;
        this.a0.addView(frameLayout4, dve.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 60.0f));
        ImageView imageView7 = new ImageView(context);
        this.d0 = imageView7;
        imageView7.setImageDrawable(new id(context));
        this.d0.setScaleType(scaleType);
        asb.s(this.d0, i4, getResourceProvider(), mode);
        this.d0.setBackground(new pj9(brb.Z(getThemedColor(i2), brb.v(getThemedColor(i2), getThemedColor(i3)), hm.L(22.0f), hm.L(22.0f))));
        this.b0.addView(this.d0, dve.q(44, 44, 0.0f, 19, 0, 0, 8, 0));
        s1f.a(this.d0);
        this.d0.setContentDescription(nd6.M0(2131755003, null));
        this.d0.setOnClickListener(new xi9(this, (byte) 5));
        FrameLayout frameLayout5 = new FrameLayout(context);
        frameLayout5.setClipToPadding(false);
        frameLayout5.setClipChildren(false);
        FrameLayout frameLayout6 = new FrameLayout(context);
        frameLayout6.setBackground(new pj9(brb.b0(hm.L(22.0f), getThemedColor(i2))));
        frameLayout5.addView(frameLayout6, dve.e(-2, 44, 81));
        kj9 kj9Var = new kj9(context, (byte) 0);
        this.e0 = kj9Var;
        kj9Var.setClipToOutline(true);
        this.e0.setOutlineProvider(new yj((byte) 13));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.f0 = linearLayout3;
        linearLayout3.setPadding(hm.L(2.0f), 0, hm.L(2.0f), 0);
        this.f0.setOrientation(0);
        this.e0.addView(this.f0);
        frameLayout6.addView(this.e0, dve.c(-1.0f, -1));
        h02 h02Var = new h02(context, 24);
        this.c0 = h02Var;
        h02Var.setPadding(hm.L(7.0f), hm.L(7.0f), hm.L(7.0f), hm.L(7.0f));
        asb.s(this.c0, i4, getResourceProvider(), mode);
        asb.R(this.c0, brb.Z(getThemedColor(i2), getThemedColor(i3), hm.L(20.0f), hm.L(20.0f)), asb.M(i2), asb.M(i3), getResourceProvider());
        this.c0.j(f02.e, false);
        this.f0.addView(this.c0, dve.r(38, 38, 16));
        s1f.a(this.c0);
        this.c0.setContentDescription(nd6.M0(2131754880, null));
        this.c0.setOnClickListener(new xi9(this, (byte) 6));
        Z(R.drawable.iv_text, 1, false).setOnClickListener(new y09(this, context, (byte) 5));
        Z(R.drawable.iv_lists, 2, true).setOnClickListener(new xi9(this, (byte) 7));
        Z(R.drawable.iv_table, 4, true).setOnClickListener(new xi9(this, (byte) 8));
        Z(R.drawable.iv_math, 7, true).setOnClickListener(new xi9(this, (byte) 9));
        ImageView imageView8 = new ImageView(context);
        this.h0 = imageView8;
        imageView8.setImageResource(R.drawable.outline_poll_attach_24);
        this.h0.setScaleType(scaleType);
        asb.s(this.h0, i4, getResourceProvider(), mode);
        asb.R(this.h0, brb.Z(getThemedColor(i2), getThemedColor(i3), hm.L(20.0f), hm.L(20.0f)), asb.M(i2), asb.M(i3), getResourceProvider());
        this.f0.addView(this.h0, dve.t(38, 38, 16, 2, 0, 0, 0));
        s1f.a(this.h0);
        this.h0.setContentDescription(nd6.M0(2131754917, null));
        this.h0.setOnClickListener(new xi9(this, (byte) 11));
        this.b0.addView(frameLayout5, dve.l(1.0f, 0, 44));
        qrb qrbVar = new qrb((byte) 13, context, this);
        this.i0 = qrbVar;
        qrbVar.setOrientation(0);
        this.i0.setClipToPadding(false);
        this.i0.setClipChildren(false);
        this.i0.setPadding(hm.L(8.0f), hm.L(8.0f), hm.L(8.0f), hm.L(8.0f));
        this.Z.addView(this.i0, dve.e(-2, 60, 81));
        FrameLayout frameLayout7 = new FrameLayout(context);
        this.w0 = frameLayout7;
        frameLayout7.setClipChildren(false);
        this.w0.setClipToPadding(false);
        this.w0.setPadding(hm.L(8.0f), hm.L(8.0f), hm.L(8.0f), hm.L(8.0f));
        this.Z.addView(this.w0, dve.e(80, 60, 81));
        t49 t49Var = new t49(context);
        this.x0 = t49Var;
        t49Var.f(R.raw.group_pip_delete_icon, hm.L(16.0f), hm.L(16.0f), null);
        q49 animatedDrawable = this.x0.getAnimatedDrawable();
        if (animatedDrawable != null) {
            animatedDrawable.h = true;
            animatedDrawable.F(0);
            animatedDrawable.K(0);
        }
        this.x0.setScaleType(scaleType);
        asb.s(this.x0, i4, getResourceProvider(), mode);
        this.x0.setBackground(new pj9(brb.b0(hm.L(22.0f), getThemedColor(i2))));
        this.w0.addView(this.x0, dve.e(-1, -1, op7.D1));
        FrameLayout frameLayout8 = new FrameLayout(context);
        frameLayout8.setBackground(new pj9(brb.b0(hm.L(22.0f), getThemedColor(i2))));
        this.i0.addView(frameLayout8, dve.c(44.0f, -2));
        lj9 lj9Var = new lj9(this, context);
        this.k0 = lj9Var;
        lj9Var.setHorizontalScrollBarEnabled(false);
        this.k0.setClipToOutline(true);
        byte b3 = 14;
        this.k0.setOutlineProvider(new yj(b3));
        frameLayout8.addView(this.k0, dve.c(-1.0f, -1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.j0 = linearLayout4;
        linearLayout4.setOrientation(0);
        this.j0.setPadding(hm.L(2.0f), 0, hm.L(2.0f), 0);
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
        mj9 mj9Var = new mj9(R.drawable.iv_quote, getResourceProvider(), context);
        this.v0 = mj9Var;
        mj9Var.setContentDescription(nd6.M0(2131746135, null));
        this.v0.setOnClickListener(new xi9(this, (byte) 12));
        LinearLayout linearLayout5 = this.j0;
        linearLayout5.addView(this.v0, dve.t(38, 38, 16, linearLayout5.getChildCount() > 0 ? 2 : 0, 0, 0, 0));
        mj9 mj9Var2 = new mj9(R.drawable.iv_button, getResourceProvider(), context);
        this.s0 = mj9Var2;
        mj9Var2.setContentDescription(nd6.M0(2131745706, null));
        this.s0.setOnClickListener(new xi9(this, (byte) 13));
        LinearLayout linearLayout6 = this.j0;
        linearLayout6.addView(this.s0, dve.t(38, 38, 16, linearLayout6.getChildCount() > 0 ? 2 : 0, 0, 0, 0));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.o0 = linearLayout7;
        linearLayout7.setOrientation(0);
        this.o0.setPadding(hm.L(2.0f), 0, hm.L(2.0f), 0);
        this.o0.setBackground(new pj9(brb.b0(hm.L(22.0f), getThemedColor(i2))));
        this.i0.addView(this.o0, dve.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        mj9 mj9Var3 = new mj9(R.drawable.media_link_24, getResourceProvider(), context);
        this.r0 = mj9Var3;
        mj9Var3.setContentDescription(nd6.M0(2131751677, null));
        this.r0.setOnClickListener(new xi9(this, b3));
        this.o0.addView(this.r0, dve.r(38, 38, 16));
        mj9 mj9Var4 = new mj9(R.drawable.msg_calendar2, getResourceProvider(), context);
        this.t0 = mj9Var4;
        mj9Var4.setContentDescription(nd6.M0(2131754857, null));
        this.t0.setOnClickListener(new xi9(this, (byte) 15));
        this.o0.addView(this.t0, dve.r(38, 38, 16));
        LinearLayout linearLayout8 = new LinearLayout(context);
        this.p0 = linearLayout8;
        linearLayout8.setOrientation(0);
        this.p0.setPadding(hm.L(2.0f), 0, hm.L(2.0f), 0);
        this.p0.setBackground(new pj9(brb.b0(hm.L(22.0f), getThemedColor(i2))));
        this.i0.addView(this.p0, dve.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        mj9 mj9Var5 = new mj9(R.drawable.iv_math, getResourceProvider(), context);
        this.u0 = mj9Var5;
        mj9Var5.d();
        arrayList.add(this.u0);
        this.u0.setContentDescription(nd6.M0(2131754859, null));
        this.u0.setOnClickListener(new xi9(this, (byte) 16));
        this.p0.addView(this.u0, dve.r(38, 38, 16));
        LinearLayout linearLayout9 = new LinearLayout(context);
        this.n0 = linearLayout9;
        linearLayout9.setOrientation(0);
        this.n0.setPadding(hm.L(2.0f), 0, hm.L(2.0f), 0);
        this.n0.setBackground(new pj9(brb.b0(hm.L(22.0f), getThemedColor(i2))));
        this.i0.addView(this.n0, 0, dve.d(-2, 44.0f, 80, 0.0f, 0.0f, 8.0f, 0.0f));
        mj9 mj9Var6 = new mj9(0, getResourceProvider(), context);
        this.q0 = mj9Var6;
        mj9Var6.setImageDrawable(new id(context));
        this.q0.setContentDescription(nd6.M0(2131755003, null));
        this.q0.setOnClickListener(new xi9(this, (byte) 0));
        this.n0.addView(this.q0, dve.r(38, 38, 16));
        kj3 kj3Var = new kj3(this, context, this.r != null ? R.drawable.input_done : i0() ? R.drawable.input_schedule : R.drawable.send_plane_24, getResourceProvider());
        this.z0 = kj3Var;
        kj3Var.setBackground(new pj9(brb.b0(hm.L(22.0f), getThemedColor(brb.Pe))));
        s1f.a(this.z0);
        this.b0.addView(this.z0, dve.q(44, 44, 0.0f, 5, 8, 0, 0, 0));
        this.z0.setContentDescription(nd6.M0(2131745336, null));
        this.z0.setOnClickListener(new xi9(this, b));
        this.z0.setOnLongClickListener(new zt(this, (byte) 13));
        kj3 kj3Var2 = this.z0;
        if (kj3Var2 != null) {
            kj3Var2.setLocked(j0());
        }
        this.P.setPadding(0, hm.m, 0, 0);
        e0();
        C0(0, false);
        E0();
        this.P.getViewTreeObserver().addOnGlobalFocusChangeListener(new r82(this, (byte) 2));
        F0();
        if (this.e) {
            this.Q.A2();
            this.e = false;
        }
        jj9 jj9Var = this.P;
        this.fragmentView = jj9Var;
        return jj9Var;
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.i5) {
            kj3 kj3Var = this.z0;
            if (kj3Var != null) {
                kj3Var.setLocked(j0());
            }
            F0();
        }
    }

    public final void e0() {
        FrameLayout.LayoutParams layoutParams;
        t34 t34Var = this.B0;
        if (t34Var != null && (layoutParams = (FrameLayout.LayoutParams) t34Var.getLayoutParams()) != null) {
            int i = layoutParams.bottomMargin;
            int i2 = this.U0;
            if (i != i2) {
                layoutParams.bottomMargin = i2;
                this.B0.setLayoutParams(layoutParams);
            }
        }
        c0();
        int max = Math.max(Math.max(this.E0, this.U0), this.V0);
        this.Q.setPadding(0, hm.L(60.0f), 0, hm.L(110.0f) + max);
        hl9 hl9Var = this.Q;
        int i3 = this.U0;
        int i4 = this.V0;
        int i5 = this.E0;
        hl9Var.W3 = i3;
        hl9Var.X3 = i4;
        hl9Var.Y3 = i5;
        this.Z.setTranslationY(-max);
        this.S.setTranslationY(r0 + this.U0);
    }

    public final int g0() {
        Point point = hm.q;
        int i = point.x > point.y ? this.G0 : this.F0;
        return i <= 0 ? hm.L(200.0f) : i;
    }

    public final void h0(boolean z) {
        if (this.D0) {
            this.D0 = false;
            t34 t34Var = this.B0;
            if (t34Var != null) {
                t34Var.r(false);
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
        t34 t34Var2 = this.B0;
        if (t34Var2 != null) {
            t34Var2.setTranslationY(0.0f);
            this.B0.setVisibility(8);
        }
        if (this.C0 || this.E0 != 0) {
            this.C0 = false;
            this.E0 = 0;
            e0();
        }
        h02 h02Var = this.c0;
        if (h02Var != null) {
            h02Var.j(f02.e, z);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean hideKeyboardOnShow() {
        return false;
    }

    public final boolean i0() {
        zv1 zv1Var;
        return this.r == null && (zv1Var = this.K) != null && zv1Var.X7();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        hl9 hl9Var = this.Q;
        if (hl9Var == null || !hl9Var.v3.w()) {
            return super.isSwipeBackEnabled(motionEvent);
        }
        return false;
    }

    public final boolean j0() {
        if (ye7.t1(this.currentAccount).E4() || aec.h(this.currentAccount).p()) {
            return false;
        }
        hl9 hl9Var = this.Q;
        return mm9.d(hl9Var.t3, hl9Var.u3);
    }

    public final void k0(Context context, View view) {
        bw5 bw5Var = this.y0;
        if (bw5Var != null) {
            bw5Var.u();
            this.y0 = null;
        }
        final byte b = 0;
        final byte b2 = 1;
        boolean z = (ye7.t1(this.currentAccount).E4() || aec.h(this.currentAccount).p()) ? false : true;
        final ml0 O2 = this.Q.O2();
        final bw5 J = bw5.J(this, view);
        J.W = true;
        bw5 K = J.K();
        K.b(R.drawable.ic_ab_back, nd6.M0(2131753717, null), new vo1(J, (byte) 10), false);
        K.j();
        K.i(O2 != null && (O2.b instanceof TL_iv.pageBlockHeading1), R.drawable.iv_h1, null, nd6.M0(2131753991, null), new Runnable(this) { // from class: bj9
            public final /* synthetic */ qj9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                bw5 bw5Var2 = J;
                ml0 ml0Var = O2;
                qj9 qj9Var = this.b;
                switch (b3) {
                    case 0:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading1());
                        bw5Var2.u();
                        break;
                    case 1:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading2());
                        bw5Var2.u();
                        break;
                    case 2:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading3());
                        bw5Var2.u();
                        break;
                    case 3:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading4());
                        bw5Var2.u();
                        break;
                    case 4:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading5());
                        bw5Var2.u();
                        break;
                    default:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading6());
                        bw5Var2.u();
                        break;
                }
            }
        });
        K.z().a.setTypeface(hm.n1("fonts/mw_bold.ttf"));
        final byte b3 = 2;
        K.z().a.setTextSize(1, rha.S0 + 2);
        K.i(O2 != null && (O2.b instanceof TL_iv.pageBlockHeading2), R.drawable.iv_h2, null, nd6.M0(2131753990, null), new Runnable(this) { // from class: bj9
            public final /* synthetic */ qj9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b2;
                bw5 bw5Var2 = J;
                ml0 ml0Var = O2;
                qj9 qj9Var = this.b;
                switch (b32) {
                    case 0:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading1());
                        bw5Var2.u();
                        break;
                    case 1:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading2());
                        bw5Var2.u();
                        break;
                    case 2:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading3());
                        bw5Var2.u();
                        break;
                    case 3:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading4());
                        bw5Var2.u();
                        break;
                    case 4:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading5());
                        bw5Var2.u();
                        break;
                    default:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading6());
                        bw5Var2.u();
                        break;
                }
            }
        });
        K.z().a.setTypeface(hm.n1("fonts/mw_bold.ttf"));
        K.z().a.setTextSize(1, rha.S0 + 1);
        K.i(O2 != null && (O2.b instanceof TL_iv.pageBlockHeading3), R.drawable.iv_h3, null, nd6.M0(2131753989, null), new Runnable(this) { // from class: bj9
            public final /* synthetic */ qj9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b3;
                bw5 bw5Var2 = J;
                ml0 ml0Var = O2;
                qj9 qj9Var = this.b;
                switch (b32) {
                    case 0:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading1());
                        bw5Var2.u();
                        break;
                    case 1:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading2());
                        bw5Var2.u();
                        break;
                    case 2:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading3());
                        bw5Var2.u();
                        break;
                    case 3:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading4());
                        bw5Var2.u();
                        break;
                    case 4:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading5());
                        bw5Var2.u();
                        break;
                    default:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading6());
                        bw5Var2.u();
                        break;
                }
            }
        });
        K.z().a.setTypeface(hm.n1("fonts/mw_bold.ttf"));
        K.z().a.setTextSize(1, rha.S0);
        final byte b4 = 3;
        K.i(O2 != null && (O2.b instanceof TL_iv.pageBlockHeading4), R.drawable.iv_h4, null, nd6.M0(2131753988, null), new Runnable(this) { // from class: bj9
            public final /* synthetic */ qj9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b4;
                bw5 bw5Var2 = J;
                ml0 ml0Var = O2;
                qj9 qj9Var = this.b;
                switch (b32) {
                    case 0:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading1());
                        bw5Var2.u();
                        break;
                    case 1:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading2());
                        bw5Var2.u();
                        break;
                    case 2:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading3());
                        bw5Var2.u();
                        break;
                    case 3:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading4());
                        bw5Var2.u();
                        break;
                    case 4:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading5());
                        bw5Var2.u();
                        break;
                    default:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading6());
                        bw5Var2.u();
                        break;
                }
            }
        });
        K.z().a.setTypeface(hm.n1("fonts/mw_bold.ttf"));
        K.z().a.setTextSize(1, rha.S0 - 1);
        final byte b5 = 4;
        K.i(O2 != null && (O2.b instanceof TL_iv.pageBlockHeading5), R.drawable.iv_h5, null, nd6.M0(2131753987, null), new Runnable(this) { // from class: bj9
            public final /* synthetic */ qj9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b5;
                bw5 bw5Var2 = J;
                ml0 ml0Var = O2;
                qj9 qj9Var = this.b;
                switch (b32) {
                    case 0:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading1());
                        bw5Var2.u();
                        break;
                    case 1:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading2());
                        bw5Var2.u();
                        break;
                    case 2:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading3());
                        bw5Var2.u();
                        break;
                    case 3:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading4());
                        bw5Var2.u();
                        break;
                    case 4:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading5());
                        bw5Var2.u();
                        break;
                    default:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading6());
                        bw5Var2.u();
                        break;
                }
            }
        });
        K.z().a.setTypeface(hm.n1("fonts/mw_bold.ttf"));
        K.z().a.setTextSize(1, rha.S0 - 2);
        final byte b6 = 5;
        K.i(O2 != null && (O2.b instanceof TL_iv.pageBlockHeading6), R.drawable.iv_h6, null, nd6.M0(2131753986, null), new Runnable(this) { // from class: bj9
            public final /* synthetic */ qj9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b6;
                bw5 bw5Var2 = J;
                ml0 ml0Var = O2;
                qj9 qj9Var = this.b;
                switch (b32) {
                    case 0:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading1());
                        bw5Var2.u();
                        break;
                    case 1:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading2());
                        bw5Var2.u();
                        break;
                    case 2:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading3());
                        bw5Var2.u();
                        break;
                    case 3:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading4());
                        bw5Var2.u();
                        break;
                    case 4:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading5());
                        bw5Var2.u();
                        break;
                    default:
                        qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockHeading6());
                        bw5Var2.u();
                        break;
                }
            }
        });
        K.z().a.setTypeface(hm.n1("fonts/mw_bold.ttf"));
        K.z().a.setTextSize(1, rha.S0 - 3);
        boolean z2 = O2 != null && hl9.A3(O2.b);
        oj9 oj9Var = new oj9(context, R.drawable.iv_h);
        oj9Var.a(z);
        int i = brb.G8;
        oj9Var.d = i;
        J.i(z2, 0, oj9Var, nd6.M0(2131753992, null), new b20(J, K, (byte) 8));
        J.z().a.setTypeface(hm.o());
        J.z().setPadding(hm.L(nd6.a0 ? 18.0f : 9.0f), 0, hm.L(nd6.a0 ? 9.0f : 18.0f), 0);
        J.i(O2 != null && (O2.b instanceof TL_iv.pageBlockParagraph), R.drawable.iv_text2, null, nd6.M0(2131753949, null), new wi9(this, O2, b5));
        J.i(O2 != null && (O2.b instanceof TL_iv.pageBlockBlockquote), R.drawable.iv_quote, null, nd6.M0(2131753957, null), new wi9(this, O2, (byte) 5));
        boolean z3 = O2 != null && (O2.b instanceof TL_iv.pageBlockPullquote);
        oj9 oj9Var2 = new oj9(context, R.drawable.iv_pullquote);
        oj9Var2.a(z);
        oj9Var2.d = i;
        J.i(z3, 0, oj9Var2, nd6.M0(2131753958, null), new wi9(this, O2, b2));
        J.z().setPadding(hm.L(nd6.a0 ? 18.0f : 9.0f), 0, hm.L(nd6.a0 ? 9.0f : 18.0f), 0);
        J.i(O2 != null && (O2.b instanceof TL_iv.pageBlockPreformatted), R.drawable.iv_code, null, nd6.M0(2131754016, null), new wi9(this, O2, b3));
        boolean z4 = O2 != null && (O2.b instanceof TL_iv.pageBlockFooter);
        oj9 oj9Var3 = new oj9(context, R.drawable.iv_footer);
        oj9Var3.a(z);
        oj9Var3.d = i;
        J.i(z4, 0, oj9Var3, nd6.M0(2131753993, null), new wi9(this, O2, b4));
        J.z().setPadding(hm.L(nd6.a0 ? 18.0f : 9.0f), 0, hm.L(nd6.a0 ? 9.0f : 18.0f), 0);
        J.a0();
        this.y0 = J;
    }

    public final void l0() {
        vk9 vk9Var = this.Q.v3;
        if (vk9Var != null && vk9Var.w()) {
            o0();
        } else {
            new oh9(this.currentAccount, getResourceProvider(), new nk7(this, (byte) 29), getParentActivity()).show();
        }
    }

    public final void m0(s67 s67Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, long j, s67 s67Var2, s67 s67Var3, ov1 ov1Var, boolean z, int i, int i2, u7a u7aVar, long j2) {
        int i3 = this.currentAccount;
        if (s67Var == null) {
            jaa.Q(k5.a(i3), arrayList, arrayList2, arrayList3, arrayList4, j, s67Var2, s67Var3, ov1Var, z, i, i2, u7aVar, 0L, j2, 0L);
            return;
        }
        k5 a = k5.a(i3);
        zv1 zv1Var = this.K;
        aq3 aq3Var = jaa.J;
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
            jaa.j(pageBlock2, identityHashMap);
        }
        jaa.B(a.a).u(s67Var, richMessage, arrayList4, zv1Var, false);
    }

    public final /* synthetic */ void n0() {
        if (aec.h(this.currentAccount).p()) {
            return;
        }
        showDialog(new jn8((e) this, 43, true));
    }

    public final void o0() {
        yk9 e2 = this.Q.e2();
        if (e2 != null) {
            TL_iv.RichMessage a = e2.a();
            if (a.blocks.isEmpty()) {
                return;
            }
            b1 b1Var = new b1(getParentActivity(), getResourceProvider());
            b1Var.p1(a);
            b1Var.f2 = new zf2(e2, (byte) 20);
            b1Var.show();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        if (i2 == -1) {
            byte b = 21;
            if (i == 21) {
                if (intent == null || intent.getData() == null) {
                    return;
                }
                hl9 hl9Var = this.Q;
                Uri data = intent.getData();
                if (data == null) {
                    hl9Var.getClass();
                    return;
                } else {
                    if (hl9Var.getContext() != null) {
                        Utilities.e.c(new d29(hl9Var, data, b));
                        return;
                    }
                    return;
                }
            }
            if (i == 1 || i == 14) {
                if (intent == null || intent.getData() == null) {
                    return;
                }
                this.Q.b2(intent.getData());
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
                t34 t34Var = this.B0;
                if (t34Var != null) {
                    t34Var.r(false);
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
            if (!this.Q.D2()) {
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
        if (hm.O1() || this.s == null || this.w == null) {
            return super.onCustomTransitionAnimation(z, runnable);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        db2 db2Var = this.s;
        this.y = db2Var.r;
        byte b = 0;
        db2Var.e = false;
        db2Var.invalidate();
        this.w.setAlpha(0.0f);
        this.w.p2.setVisibility(4);
        A0();
        float f = z ? 0.0f : 1.0f;
        this.J = f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
        this.F = true;
        this.P.invalidate();
        ofFloat.addUpdateListener(new aj9(this, b));
        ofFloat.addListener(new gg8((Object) this, (Object) runnable, (byte) 9));
        FrameLayout frameLayout = this.T;
        if (z) {
            Property property = View.ALPHA;
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property, 0.0f, 1.0f);
            FrameLayout frameLayout2 = this.T;
            Property property2 = View.TRANSLATION_Y;
            animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(frameLayout2, (Property<FrameLayout, Float>) property2, -hm.L(16.0f), 0.0f), ObjectAnimator.ofFloat(this.a0, (Property<FrameLayout, Float>) property, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.a0, (Property<FrameLayout, Float>) property2, hm.L(16.0f), 0.0f), ObjectAnimator.ofFloat(this.Q, (Property<hl9, Float>) property, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.R, (Property<View, Float>) property, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.S, (Property<View, Float>) property, 0.0f, 1.0f));
        } else {
            Property property3 = View.ALPHA;
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property3, 0.0f);
            FrameLayout frameLayout3 = this.T;
            Property property4 = View.TRANSLATION_Y;
            animatorSet.playTogether(ofFloat, ofFloat3, ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property4, -hm.L(16.0f)), ObjectAnimator.ofFloat(this.a0, (Property<FrameLayout, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.a0, (Property<FrameLayout, Float>) property4, hm.L(16.0f), 0.0f), ObjectAnimator.ofFloat(this.Q, (Property<hl9, Float>) property3, 1.0f, 0.0f), ObjectAnimator.ofFloat(this.R, (Property<View, Float>) property3, 1.0f, 0.0f), ObjectAnimator.ofFloat(this.S, (Property<View, Float>) property3, 1.0f, 0.0f));
        }
        animatorSet.setDuration(420L);
        animatorSet.setInterpolator(r53.h);
        this.P.post(new au(animatorSet, (byte) 1));
        return animatorSet;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        op7.f(this.currentAccount).b(this, op7.i5);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        cj9 cj9Var;
        op7.f(this.currentAccount).n(this, op7.i5);
        if (!this.W0) {
            s0();
            this.W0 = true;
        }
        dj9 dj9Var = this.O0;
        if (dj9Var != null) {
            this.O0 = null;
            hm.c3(dj9Var);
        }
        r87 r87Var = this.P0;
        if (r87Var != null) {
            r87Var.g();
            this.P0 = null;
        }
        hl9 hl9Var = this.Q;
        if (hl9Var != null) {
            hl9Var.E2();
        }
        ds2 ds2Var = this.A0;
        if (ds2Var != null) {
            ds2Var.m();
        }
        super.onFragmentDestroy();
        t34 t34Var = this.B0;
        if (t34Var != null) {
            t34Var.z();
        }
        jj9 jj9Var = this.P;
        if (jj9Var == null || (cj9Var = this.I0) == null) {
            return;
        }
        jj9Var.r.remove(cj9Var);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.U0 = i4;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.S.getLayoutParams();
        layoutParams.height = hm.L(68.0f) + this.U0;
        this.S.setLayoutParams(layoutParams);
        e0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final t5d onInsetsInternal(View view, t5d t5dVar) {
        bw5 bw5Var;
        gs5 f = t5dVar.a.f(3);
        int i = t5dVar.a.f(8).d;
        this.V0 = i;
        int i2 = i - f.d;
        boolean z = this.H0;
        boolean z2 = i2 > hm.L(20.0f);
        this.H0 = z2;
        if (z2 && i2 > hm.L(50.0f) && !hm.E && !hm.O1()) {
            Point point = hm.q;
            if (point.x > point.y) {
                this.G0 = i2;
                ye7.e1().edit().putInt("kbd_height_land3", this.G0).commit();
            } else {
                this.F0 = i2;
                ye7.e1().edit().putInt("kbd_height", this.F0).commit();
            }
        }
        if (this.H0 && !z && this.C0 && !this.D0) {
            h0(false);
        }
        if (!this.H0 && z && (bw5Var = this.y0) != null) {
            bw5Var.u();
            this.y0 = null;
        }
        onInsets(f.a, f.b, f.c, f.d);
        return t5d.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            int i = brb.d6;
            int themedColor = getThemedColor(i);
            int i2 = brb.i6;
            int themedColor2 = getThemedColor(i2);
            int i3 = brb.Pe;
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
                view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{getThemedColor(i), brb.p1(0.0f, getThemedColor(i))}));
            }
            View view2 = this.S;
            if (view2 != null) {
                view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{brb.p1(0.0f, getThemedColor(i)), getThemedColor(i)}));
            }
            ImageView imageView = this.U;
            if (imageView != null) {
                imageView.setBackground(new pj9(brb.Z(getThemedColor(i), brb.v(getThemedColor(i), getThemedColor(i2)), hm.L(22.0f), hm.L(22.0f))));
            }
            LinearLayout linearLayout = this.V;
            if (linearLayout != null) {
                linearLayout.setBackground(new pj9(brb.b0(hm.L(22.0f), getThemedColor(i))));
            }
            ImageView imageView2 = this.d0;
            if (imageView2 != null) {
                imageView2.setBackground(new pj9(brb.Z(getThemedColor(i), brb.v(getThemedColor(i), getThemedColor(i2)), hm.L(22.0f), hm.L(22.0f))));
            }
            t49 t49Var = this.x0;
            if (t49Var != null) {
                t49Var.setBackground(new pj9(brb.b0(hm.L(22.0f), getThemedColor(i))));
            }
            LinearLayout linearLayout2 = this.o0;
            if (linearLayout2 != null) {
                linearLayout2.setBackground(new pj9(brb.b0(hm.L(22.0f), getThemedColor(i))));
            }
            LinearLayout linearLayout3 = this.p0;
            if (linearLayout3 != null) {
                linearLayout3.setBackground(new pj9(brb.b0(hm.L(22.0f), getThemedColor(i))));
            }
            LinearLayout linearLayout4 = this.n0;
            if (linearLayout4 != null) {
                linearLayout4.setBackground(new pj9(brb.b0(hm.L(22.0f), getThemedColor(i))));
            }
            kj3 kj3Var = this.z0;
            if (kj3Var != null) {
                kj3Var.setBackground(new pj9(brb.b0(hm.L(22.0f), getThemedColor(i3))));
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        hl9 hl9Var;
        int i;
        hl9 hl9Var2;
        super.onTransitionAnimationStart(z, z2);
        if (z && !z2 && (i = this.c) >= 0 && (hl9Var2 = this.Q) != null) {
            int i2 = this.d;
            this.d = -1;
            this.c = -1;
            if (hl9Var2.W1(i, i2)) {
                return;
            }
            hl9Var2.post(new ek9(hl9Var2, i, i2, (byte) 0));
            return;
        }
        if (!z || z2) {
            return;
        }
        if ((this.b == null && this.f == null) || (hl9Var = this.Q) == null || hl9Var.Y2()) {
            return;
        }
        hl9Var.post(new p82(hl9Var, (byte) 5));
    }

    public final boolean p0(View view) {
        zv1 zv1Var = this.K;
        if (zv1Var != null && this.r == null && !zv1Var.X7() && this.Q.i3() && !this.Q.k3()) {
            if (!this.Q.K3()) {
                G0();
                return false;
            }
            ArrayList<TL_iv.PageBlock> X2 = this.Q.X2();
            if (!X2.isEmpty()) {
                r87 r87Var = this.P0;
                if (r87Var != null) {
                    r87Var.f(false);
                    this.P0 = null;
                }
                r87 r87Var2 = new r87(getParentActivity(), getResourceProvider());
                this.P0 = r87Var2;
                r87Var2.setOnDismissListener(new pn8(this, (byte) 4));
                long a = this.K.a();
                s67 s67Var = this.K.F5;
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.id = 0;
                tL_message.out = true;
                tL_message.peer_id = ye7.t1(this.currentAccount).z1(a);
                tL_message.from_id = ye7.t1(this.currentAccount).z1(aec.h(this.currentAccount).e());
                tL_message.flags2 |= TLObject.FLAG_13;
                TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
                tL_message.rich_message = richMessage;
                richMessage.blocks = X2;
                richMessage.photos = this.Q.z2();
                tL_message.rich_message.documents = this.Q.w2();
                if (s67Var != null && !s67Var.p) {
                    TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                    tL_messageReplyHeader.flags |= 16;
                    tL_messageReplyHeader.reply_to_msg_id = s67Var.e1();
                    tL_message.reply_to = tL_messageReplyHeader;
                }
                s67 s67Var2 = new s67(this.currentAccount, tL_message, false, false);
                if (s67Var != null && !s67Var.p) {
                    s67Var2.C = s67Var;
                }
                s67Var2.B0 = true;
                s67Var2.W2 = Boolean.TRUE;
                s67Var2.n0(null);
                s67Var2.w1 = true;
                this.P0.r(te4.t(s67Var2));
                this.z0.setScaleX(1.0f);
                this.z0.setScaleY(1.0f);
                a02 s = this.P0.s(this.z0, true, new xi9(this, (byte) 10));
                if (s != null) {
                    s.setBackground(new pj9(brb.b0(hm.L(22.0f), getThemedColor(brb.Fi))));
                    r87 r87Var3 = this.P0;
                    int L = hm.L(44.0f);
                    r87Var3.p0 = true;
                    r87Var3.Y = L;
                }
                bw5 I = bw5.I(this, this.z0);
                boolean D = nec.D(this.K.i());
                if (this.K.M4()) {
                    I.b(R.drawable.msg_calendar2, nd6.M0(D ? 2131745210 : 2131745555, null), new ju((Object) this, a, (byte) 28), false);
                    if (!D && a > 0) {
                        I.b(R.drawable.msg_online, nd6.M0(2131745282, null), new yi9(this, (byte) 5), false);
                    }
                }
                if (!D) {
                    I.b(R.drawable.input_notify_off, nd6.M0(2131745279, null), new yi9(this, (byte) 6), false);
                }
                I.Z();
                this.P0.q(I);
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
        hl9 hl9Var = this.Q;
        hl9Var.k4 = hl9Var.O2();
        o22 o22Var = new o22(getParentActivity(), this, false, false, true, getResourceProvider());
        o22Var.W3 = new gj9(this, o22Var);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = o22Var.d2;
        chatAttachAlertPhotoLayout.setIncludeVideosInGallery(true);
        chatAttachAlertPhotoLayout.getClass();
        ChatAttachAlertPhotoLayout.i0();
        o22Var.u1(1, true);
        o22Var.Q0(i);
        o22Var.t4 = new fj9(this, o22Var);
        o22Var.S1 = new fj9(this, o22Var);
        o22Var.R1 = new hj9(this, o22Var);
        o22Var.a1();
        if (i2 != 0) {
            o22Var.k1(i2);
        }
        o22Var.w0(true);
        o22Var.show();
    }

    public final boolean s0() {
        Runnable runnable;
        if (this.K == null || this.r != null || !this.Q.o2()) {
            return false;
        }
        TL_iv.RichMessage g2 = this.N ? null : this.Q.g2();
        if (g2 == null && (runnable = this.M) != null) {
            runnable.run();
        }
        ns1 ns1Var = this.K.a0;
        if (g2 != null && !this.N) {
            hl9 hl9Var = this.Q;
            if (hl9Var.i3() && !mm9.d(hl9Var.t3, hl9Var.u3) && ns1Var != null) {
                SpannableStringBuilder g = mm9.g(this.Q.t3);
                zv1 zv1Var = ns1Var.E3;
                if (ns1Var.F0 == null) {
                    return true;
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(g);
                uw3.m(spannableStringBuilder, ns1Var.F0.getPaint().getFontMetricsInt(), false, null, 0);
                hn[] hnVarArr = (hn[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), hn.class);
                if (hnVarArr != null) {
                    for (hn hnVar : hnVarArr) {
                        hnVar.applyFontMetrics(ns1Var.F0.getPaint().getFontMetricsInt(), wm.f());
                    }
                }
                g49.c(spannableStringBuilder);
                if (zv1Var != null) {
                    CharSequence[] charSequenceArr = {new SpannableStringBuilder(spannableStringBuilder)};
                    iu6.d0(ns1Var.R).U1(zv1Var.a(), zv1Var.N5(zv1Var.F5), charSequenceArr[0], iu6.d0(ns1Var.R).Y(charSequenceArr, true, false), null, null, null, 0L, false, false, null);
                }
                ns1Var.setRichDraftPreview(null);
                if (ns1Var.F0.getText() != null) {
                    ns1Var.F0.getText().clear();
                }
                ns1Var.setFieldText(spannableStringBuilder);
                return true;
            }
        }
        iu6 mediaDataController = getMediaDataController();
        long a = this.K.a();
        zv1 zv1Var2 = this.K;
        mediaDataController.U1(a, zv1Var2.N5(zv1Var2.F5), "", null, null, null, null, 0L, false, false, g2);
        TL_iv.RichMessage richMessage = g2;
        if (ns1Var == null) {
            return true;
        }
        ns1Var.setRichDraftPreview(richMessage);
        return true;
    }

    public final vi9 t0() {
        vi9 focusedEditTextOrNull = this.Q.getFocusedEditTextOrNull();
        if (focusedEditTextOrNull == null) {
            vi9 vi9Var = this.S0;
            return vi9Var != null ? vi9Var : this.Q.N2();
        }
        this.S0 = focusedEditTextOrNull;
        this.T0 = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
        return focusedEditTextOrNull;
    }

    public final int u0(vi9 vi9Var) {
        return (vi9Var != this.S0 || this.Q.getFocusedEditTextOrNull() == vi9Var) ? Math.max(0, vi9Var.getSelectionEnd()) : Math.min(this.T0, vi9Var.length());
    }

    public final void v0() {
        byte b = 0;
        if (!j0()) {
            if (i0()) {
                jk.J(getParentActivity(), this.K.a(), new et8((Object) this, (byte) 6), getResourceProvider());
                return;
            } else {
                w0(0, 0, true);
                return;
            }
        }
        Activity parentActivity = getParentActivity();
        hl9 hl9Var = this.Q;
        Objects.requireNonNull(hl9Var);
        r0(getResourceProvider(), parentActivity, new p82(hl9Var, b), new yi9(this, (byte) 4));
    }

    /* JADX WARN: Type inference failed for: r0v19, types: [dj9] */
    public final void w0(final int i, final int i2, final boolean z) {
        ns1 ns1Var;
        xz1 xz1Var;
        if (j0()) {
            Activity parentActivity = getParentActivity();
            hl9 hl9Var = this.Q;
            Objects.requireNonNull(hl9Var);
            r0(getResourceProvider(), parentActivity, new p82(hl9Var, (byte) 0), new yi9(this, (byte) 4));
            return;
        }
        if (this.K == null || !this.Q.i3() || this.Q.k3()) {
            return;
        }
        if (!this.Q.K3()) {
            G0();
            return;
        }
        if (!ye7.t1(this.currentAccount).E4()) {
            ns1 ns1Var2 = this.K.a0;
            if (ns1Var2 != null) {
                this.N = true;
                Runnable runnable = this.L;
                if (runnable != null) {
                    runnable.run();
                }
                ns1Var2.F1(mm9.g(this.Q.t3), z, i, i2);
                finishFragment();
                return;
            }
            return;
        }
        this.N = true;
        final ArrayList X2 = this.Q.X2();
        if (X2.isEmpty()) {
            return;
        }
        final ArrayList z2 = this.Q.z2();
        final ArrayList w2 = this.Q.w2();
        final ArrayList a = lm9.a(this.currentAccount, X2);
        final long a2 = this.K.a();
        zv1 zv1Var = this.K;
        final s67 s67Var = zv1Var.F5;
        final s67 s67Var2 = zv1Var.m4;
        final ov1 ov1Var = zv1Var.D5;
        final long k7 = zv1Var.k7();
        final u7a X6 = this.K.X6();
        final s67 s67Var3 = this.r;
        ?? r0 = new Runnable() { // from class: dj9
            @Override // java.lang.Runnable
            public final void run() {
                qj9.this.m0(s67Var3, X2, z2, w2, a, a2, s67Var, s67Var2, ov1Var, z, i, i2, X6, k7);
            }
        };
        Runnable runnable2 = this.L;
        if (runnable2 != null) {
            runnable2.run();
        }
        if (s67Var3 == null && (ns1Var = this.K.a0) != null && (xz1Var = ns1Var.O3) != null) {
            xz1Var.w(null, z, i, i2, 0L);
        }
        if (i == 0 || s67Var3 != null) {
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
            mj9 mj9Var = (mj9) obj;
            if (((Integer) mj9Var.getTag()).intValue() == 1) {
                mj9Var.setEnabled(z);
            }
        }
    }

    public final void y0(boolean z, boolean z2) {
        mj9 mj9Var = this.r0;
        if (mj9Var != null) {
            mj9Var.setEnabled(z);
        }
        mj9 mj9Var2 = this.s0;
        if (mj9Var2 != null) {
            mj9Var2.setEnabled(z2);
        }
        mj9 mj9Var3 = this.t0;
        if (mj9Var3 != null) {
            mj9Var3.setEnabled(z);
        }
        mj9 mj9Var4 = this.u0;
        if (mj9Var4 != null) {
            mj9Var4.setEnabled(z);
        }
    }

    public final void z0(boolean z, boolean z2) {
        if (this.K0 == z && z2) {
            return;
        }
        this.K0 = z;
        float f = z ? 1.15f : 1.0f;
        t49 t49Var = this.x0;
        if (z2) {
            t49Var.animate().scaleX(f).scaleY(f).setDuration(180L).setInterpolator(r53.h).start();
        } else {
            t49Var.animate().cancel();
            this.x0.setScaleX(f);
            this.x0.setScaleY(f);
        }
        asb.s(this.x0, z ? brb.q7 : brb.G6, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        q49 animatedDrawable = this.x0.getAnimatedDrawable();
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

    public qj9(String str) {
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
        this.N0 = new yi9(this, (byte) 0);
        this.f = str;
    }

    public qj9(TL_iv.RichMessage richMessage) {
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
        this.N0 = new yi9(this, (byte) 0);
        this.b = richMessage;
    }
}

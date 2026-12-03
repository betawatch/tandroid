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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class hm9 extends e implements as7 {
    public o3c A0;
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
    public ul9 I0;
    public float J;
    public int J0;
    public cw1 K;
    public boolean K0;
    public Runnable L;
    public int L0;
    public Runnable M;
    public boolean M0;
    public boolean N;
    public final Runnable N0;
    public final ArrayList O;
    public vl9 O0;
    public bm9 P;
    public ua7 P0;
    public xn9 Q;
    public ValueAnimator Q0;
    public View R;
    public float R0;
    public View S;
    public nl9 S0;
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
    public k02 c0;
    public int d;
    public ImageView d0;
    public boolean e;
    public ac4 e0;
    public final String f;
    public LinearLayout f0;
    public final ArrayList g0;
    public CharSequence h;
    public ImageView h0;
    public kub i0;
    public LinearLayout j0;
    public cm9 k0;
    public int l0;
    public final ArrayList m0;
    public CharSequence n;
    public LinearLayout n0;
    public LinearLayout o0;
    public LinearLayout p0;
    public dm9 q0;
    public u87 r;
    public dm9 r0;
    public pb2 s;
    public dm9 s0;
    public dm9 t0;
    public dm9 u0;
    public dm9 v0;
    public os1 w;
    public FrameLayout w0;
    public final Rect x;
    public o79 x0;
    public hm0 y;
    public dy5 y0;
    public ck3 z0;

    public hm9(Editable editable) {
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
        this.N0 = new ql9(this, (byte) 0);
        this.a = editable;
    }

    public static String d0(int i) {
        if (i == 1) {
            return qf6.M0(2131754849, null);
        }
        if (i == 2) {
            return qf6.M0(2131754855, null);
        }
        if (i == 4) {
            return qf6.M0(2131754850, null);
        }
        if (i == 7) {
            return qf6.M0(2131754859, null);
        }
        if (i != 9) {
            return null;
        }
        return qf6.M0(2131754864, null);
    }

    public static String f0(int i) {
        if (i == 1) {
            return qf6.M0(2131753656, null);
        }
        if (i == 2) {
            return qf6.M0(2131748833, null);
        }
        if (i == 16) {
            return qf6.M0(2131743528, null);
        }
        if (i == 8) {
            return qf6.M0(2131744074, null);
        }
        if (i == 256) {
            return qf6.M0(2131744903, null);
        }
        if (i == 4) {
            return qf6.M0(2131748093, null);
        }
        if (i == 65536) {
            return qf6.M0(2131749049, null);
        }
        if (i == 16384) {
            return qf6.M0(2131744062, null);
        }
        if (i == 32768) {
            return qf6.M0(2131743964, null);
        }
        return null;
    }

    public static void r0(stb stbVar, Context context, final Runnable runnable, final Runnable runnable2) {
        final byte b = 1;
        final byte b2 = 0;
        final ly0 g = ep9.g(1, stbVar, context, false);
        LinearLayout i = ep9.i(context, 1);
        g.N = i;
        ImageView k = en4.k(context, R.drawable.large_article);
        k.setScaleType(ImageView.ScaleType.CENTER);
        int M = pl.M(80.0f);
        int i2 = wtb.Fi;
        ShapeDrawable K = wtb.K(M, wtb.v0(i2, stbVar));
        qub M2 = uub.M(i2);
        k.setBackground(K);
        uub.j(k, K, M2, null, stbVar);
        i.addView(k, sye.t(80, 80, 1, 0, 18, 0, 0));
        TextView textView = new TextView(context);
        textView.setText(qf6.M0(2131754026, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pl.o());
        textView.setGravity(17);
        int i3 = wtb.G6;
        uub.X(textView, i3, stbVar);
        TextView m = op8.m(i, textView, sye.t(-1, -2, 49, 25, 16, 25, 0), context);
        m.setText(pl.U2(qf6.M0(2131754027, null)));
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        uub.X(m, i3, stbVar);
        i.addView(m, sye.t(-1, -2, 49, 25, 11, 25, 0));
        b61 i4 = zzb.i(24, stbVar, context, true);
        i4.setText(qf6.M0(2131754028, null));
        i.addView(i4, sye.t(-1, 48, 49, 14, 31, 14, 0));
        b61 i5 = zzb.i(24, stbVar, context, false);
        i5.setText(qf6.M0(2131754029, null));
        i.addView(i5, sye.t(-1, 48, 49, 14, 2, 14, 6));
        g.show();
        i4.setOnClickListener(new View.OnClickListener() { // from class: rl9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                Runnable runnable3 = runnable2;
                ly0 ly0Var = g;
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
        i5.setOnClickListener(new View.OnClickListener() { // from class: rl9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                Runnable runnable3 = runnable;
                ly0 ly0Var = g;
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
        kl0 T2;
        int i;
        int size;
        int i2;
        zrb textSelectionHelper = this.Q.getTextSelectionHelper();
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
                                dm9 dm9Var = (dm9) obj;
                                int intValue = ((Integer) dm9Var.getTag()).intValue();
                                dm9Var.setSelected(i == intValue);
                                if (i == intValue) {
                                    dm9Var.setEnabled(true);
                                    if (T2 == null) {
                                        dm9Var.a();
                                    } else if (i == 1) {
                                        TL_iv.PageBlock pageBlock2 = T2.b;
                                        if (pageBlock2 instanceof TL_iv.pageBlockHeading1) {
                                            dm9Var.e(R.drawable.iv_h1);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockHeading2) {
                                            dm9Var.e(R.drawable.iv_h2);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockHeading3) {
                                            dm9Var.e(R.drawable.iv_h3);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockHeading4) {
                                            dm9Var.e(R.drawable.iv_h4);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockHeading5) {
                                            dm9Var.e(R.drawable.iv_h5);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockHeading6) {
                                            dm9Var.e(R.drawable.iv_h6);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockPreformatted) {
                                            dm9Var.e(R.drawable.iv_code);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockBlockquote) {
                                            dm9Var.e(R.drawable.iv_quote);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockPullquote) {
                                            dm9Var.e(R.drawable.iv_pullquote);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockFooter) {
                                            dm9Var.e(R.drawable.iv_footer);
                                        } else {
                                            dm9Var.a();
                                        }
                                    } else if (i == 2) {
                                        if (T2.a()) {
                                            dm9Var.e(R.drawable.iv_todo);
                                        } else if (T2.c()) {
                                            dm9Var.e(R.drawable.iv_ordered_list);
                                        } else {
                                            dm9Var.a();
                                        }
                                    } else if (i == 8) {
                                        dm9Var.e(R.drawable.iv_details);
                                    } else {
                                        dm9Var.a();
                                    }
                                } else {
                                    dm9Var.setEnabled(i != 4);
                                    dm9Var.a();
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
            k63 k63Var = k63.h;
            duration.setInterpolator(k63Var).withEndAction(new ql9(this, (byte) 1)).start();
            this.i0.setVisibility(0);
            this.i0.animate().alpha(this.L0 == 1 ? 1.0f : 0.0f).scaleX(this.L0 == 1 ? 1.0f : 0.8f).scaleY(this.L0 == 1 ? 1.0f : 0.8f).translationY(this.L0 == 1 ? 0.0f : pl.M(30.0f)).setDuration(420L).setInterpolator(k63Var).withEndAction(new ql9(this, (byte) 2)).start();
            this.w0.setVisibility(0);
            this.w0.animate().alpha(this.L0 == 2 ? 1.0f : 0.0f).scaleX(this.L0 == 2 ? 1.0f : 0.8f).scaleY(this.L0 == 2 ? 1.0f : 0.8f).setDuration(420L).setInterpolator(k63Var).withEndAction(new ql9(this, (byte) 3)).start();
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
        zrb textSelectionHelper = this.Q.getTextSelectionHelper();
        ArrayList arrayList = this.m0;
        if (arrayList.isEmpty() || textSelectionHelper == null || !textSelectionHelper.w()) {
            return;
        }
        dm9 dm9Var = this.v0;
        boolean z3 = false;
        if (dm9Var != null) {
            xn9 xn9Var = this.Q;
            int[] K4 = xn9Var.K4();
            dm9Var.setSelected(K4 != null && xn9Var.K3(K4[0], K4[1]));
        }
        boolean O3 = this.Q.O3();
        xn9 xn9Var2 = this.Q;
        if (O3) {
            zrb textSelectionHelper2 = xn9Var2.getTextSelectionHelper();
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
                dm9 dm9Var2 = (dm9) obj;
                dm9Var2.setSelected(this.Q.N3(((Integer) dm9Var2.getTag()).intValue(), i, i2, i4, i3, i5));
            }
            boolean z4 = i2 == i3;
            nl9 X4 = z4 ? this.Q.X4(i, i2) : null;
            int max3 = Math.max(0, Math.min(i4, i5));
            int max4 = X4 == null ? 0 : Math.max(0, Math.min(Math.max(i4, i5), X4.length()));
            dm9 dm9Var3 = this.r0;
            if (dm9Var3 != null) {
                dm9Var3.setSelected(X4 != null && max3 < max4 && wr9.h(X4.getText(), max3, max4));
            }
            dm9 dm9Var4 = this.t0;
            if (dm9Var4 != null) {
                if (X4 != null && max3 < max4 && wr9.g(X4.getText(), max3, max4)) {
                    z3 = true;
                }
                dm9Var4.setSelected(z3);
            }
            x0(true);
            y0(z4, this.Q.n2());
            return;
        }
        if (xn9Var2.z3()) {
            zrb textSelectionHelper3 = this.Q.getTextSelectionHelper();
            nl9 v2 = this.Q.v2(textSelectionHelper3.p0);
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
                dm9 dm9Var5 = (dm9) obj2;
                dm9Var5.setSelected((v2 == null || max >= max2 || (v2.c(max, max2) & ((Integer) dm9Var5.getTag()).intValue()) == 0) ? false : true);
            }
            dm9 dm9Var6 = this.r0;
            if (dm9Var6 != null) {
                dm9Var6.setSelected(v2 != null && max < max2 && wr9.h(v2.getText(), max, max2));
            }
            dm9 dm9Var7 = this.t0;
            if (dm9Var7 != null) {
                if (v2 != null && max < max2 && wr9.g(v2.getText(), max, max2)) {
                    z3 = true;
                }
                dm9Var7.setSelected(z3);
            }
            x0(true);
            y0(true, this.Q.n2());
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
            dm9 dm9Var8 = (dm9) arrayList.get(i14);
            dm9Var8.setSelected(z5 && this.Q.M3(((Integer) dm9Var8.getTag()).intValue(), i10, i12, i11, i13));
            i14 = i15;
        }
        x0(!this.Q.L3());
        dm9 dm9Var9 = this.r0;
        if (dm9Var9 != null) {
            if (z5) {
                Editable Q4 = this.Q.Q4(i10, i12, i11, i13);
                if (Q4 == null ? false : wr9.h(Q4, Math.max(0, Math.min(i12, i13)), Math.max(i12, i13))) {
                    z2 = true;
                    dm9Var9.setSelected(z2);
                }
            }
            z2 = false;
            dm9Var9.setSelected(z2);
        }
        dm9 dm9Var10 = this.t0;
        if (dm9Var10 != null) {
            if (z5) {
                Editable Q42 = this.Q.Q4(i10, i12, i11, i13);
                if (Q42 == null ? false : wr9.g(Q42, Math.max(0, Math.min(i12, i13)), Math.max(i12, i13))) {
                    z = true;
                    dm9Var10.setSelected(z);
                }
            }
            z = false;
            dm9Var10.setSelected(z);
        }
        if (z5 && i10 == i11) {
            z3 = true;
        }
        y0(z3, this.Q.n2());
    }

    public final void E0() {
        boolean t2 = this.Q.t2();
        lm9 lm9Var = this.Q.R3;
        boolean z = (lm9Var == null || lm9Var.c.isEmpty()) ? false : true;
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

    public final void F0() {
        int i = 0;
        boolean z = (ah7.s1(this.currentAccount).E4() || ygc.h(this.currentAccount).p()) ? false : true;
        ArrayList arrayList = this.O;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((dm9) obj).setPremiumLocked(z);
        }
    }

    public final void G0() {
        if (this.z0 == null) {
            return;
        }
        boolean P3 = this.Q.P3();
        this.z0.setEnabled(P3);
        op8.s(this.z0.animate(), P3 ? 1.0f : 0.5f, 150L);
    }

    public final dm9 Z(int i, int i2, boolean z) {
        dm9 dm9Var = new dm9(i, getResourceProvider(), this.f0.getContext());
        if (z) {
            dm9Var.d();
            this.O.add(dm9Var);
        }
        dm9Var.setTag(Integer.valueOf(i2));
        dm9Var.setContentDescription(d0(i2));
        this.g0.add(dm9Var);
        LinearLayout linearLayout = this.f0;
        linearLayout.addView(dm9Var, sye.t(38, 38, 16, linearLayout.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
        return dm9Var;
    }

    public final void a0(Context context, int i, int i2, boolean z) {
        dm9 dm9Var = new dm9(i, getResourceProvider(), context);
        if (z) {
            dm9Var.d();
            this.O.add(dm9Var);
        }
        dm9Var.setTag(Integer.valueOf(i2));
        dm9Var.setContentDescription(f0(i2));
        dm9Var.setOnClickListener(new w0(this, i2, (byte) 23));
        this.m0.add(dm9Var);
        LinearLayout linearLayout = this.j0;
        linearLayout.addView(dm9Var, sye.t(38, 38, 16, linearLayout.getChildCount() > 0 ? 2 : 0, 0, 0, 0));
    }

    public final void b0(boolean z) {
        ValueAnimator valueAnimator = this.Q0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.Q0 = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.R0, z ? 1.0f : 0.0f);
        this.Q0 = ofFloat;
        ofFloat.addUpdateListener(new sl9(this, (byte) 1));
        this.Q0.setInterpolator(k63.h);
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
        this.P = new bm9(this, context);
        byte b2 = 1;
        setHasOwnBackground(true);
        this.P.setFocusable(true);
        this.P.setFocusableInTouchMode(true);
        if (Build.VERSION.SDK_INT >= 26) {
            this.P.setDefaultFocusHighlightEnabled(false);
        }
        this.F0 = ah7.d1().getInt("kbd_height", pl.M(200.0f));
        this.G0 = ah7.d1().getInt("kbd_height_land3", pl.M(200.0f));
        ul9 ul9Var = new ul9();
        this.I0 = ul9Var;
        this.P.r.add(ul9Var);
        xn9 xn9Var = new xn9(context, this.currentAccount, getResourceProvider(), new gw8((Object) this, (byte) 7));
        this.Q = xn9Var;
        xn9Var.setFileRefParentObject(this.r);
        this.P.addView(this.Q, sye.e(-1, -1, es7.D1));
        this.P.addView(this.Q.getOverlayView(), sye.c(-1.0f, -1));
        TL_iv.RichMessage richMessage = this.b;
        if (richMessage != null) {
            xn9 xn9Var2 = this.Q;
            ArrayList arrayList2 = xn9Var2.t3;
            xn9Var2.s3 = richMessage;
            xn9.Z2(arrayList2, richMessage.blocks, xn9Var2.u3);
            xn9Var2.Z3();
            for (int i = 0; i < arrayList2.size(); i++) {
                xn9Var2.D4((kl0) arrayList2.get(i));
            }
            xn9Var2.g3.O(false);
        } else {
            String str = this.f;
            if (str != null) {
                xn9 xn9Var3 = this.Q;
                CharSequence charSequence = this.h;
                CharSequence charSequence2 = this.n;
                HashMap hashMap = xn9Var3.u3;
                ArrayList arrayList3 = xn9Var3.t3;
                if (!TextUtils.isEmpty(charSequence)) {
                    xn9.Z2(arrayList3, dp9.b(charSequence), hashMap);
                }
                arrayList3.addAll(xn9Var3.E4(eo9.z(str, hashMap)));
                if (!TextUtils.isEmpty(charSequence2)) {
                    xn9.Z2(arrayList3, dp9.b(charSequence2), hashMap);
                }
                xn9Var3.Z3();
                xn9Var3.g3.O(false);
            } else {
                Editable editable = this.a;
                if (editable != null) {
                    this.Q.setInitialText(editable);
                }
            }
        }
        lm9 lm9Var = this.Q.R3;
        if (lm9Var != null) {
            lm9Var.j();
        }
        View view = new View(context);
        this.R = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i2 = wtb.d6;
        view.setBackground(new GradientDrawable(orientation, new int[]{getThemedColor(i2), wtb.p1(0.0f, getThemedColor(i2))}));
        this.P.addView(this.R, sye.e(-1, 68, 55));
        View view2 = new View(context);
        this.S = view2;
        view2.setBackground(new GradientDrawable(orientation, new int[]{wtb.p1(0.0f, getThemedColor(i2)), getThemedColor(i2)}));
        this.P.addView(this.S, sye.e(-1, 68, 87));
        FrameLayout frameLayout = new FrameLayout(context);
        this.T = frameLayout;
        frameLayout.setClipChildren(false);
        this.T.setClipToPadding(false);
        this.P.addView(this.T, sye.e(-1, 68, 55));
        ImageView imageView = new ImageView(context);
        this.U = imageView;
        imageView.setImageResource(R.drawable.ic_ab_back);
        ImageView imageView2 = this.U;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        ImageView imageView3 = this.U;
        int themedColor = getThemedColor(i2);
        int themedColor2 = getThemedColor(i2);
        int i3 = wtb.i6;
        imageView3.setBackground(new gm9(wtb.Z(themedColor, wtb.v(themedColor2, getThemedColor(i3)), pl.M(22.0f), pl.M(22.0f))));
        ImageView imageView4 = this.U;
        int i4 = wtb.G6;
        stb resourceProvider = getResourceProvider();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        uub.s(imageView4, i4, resourceProvider, mode);
        d5f.a(this.U);
        this.U.setContentDescription(qf6.M0(2131754874, null));
        this.U.setOnClickListener(new pl9(this, (byte) 2));
        this.T.addView(this.U, sye.d(44, 44.0f, 51, 8.0f, 8.0f, 8.0f, 8.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.V = linearLayout;
        linearLayout.setOrientation(0);
        this.V.setBackground(new gm9(wtb.b0(pl.M(22.0f), getThemedColor(i2))));
        this.T.addView(this.V, sye.d(82, 44.0f, 53, 8.0f, 8.0f, 8.0f, 8.0f));
        ImageView imageView5 = new ImageView(context);
        this.W = imageView5;
        imageView5.setImageResource(R.drawable.iv_undo);
        this.W.setScaleType(scaleType);
        uub.R(this.W, wtb.f0(getThemedColor(i3), 1, -1), null, uub.M(i3), getResourceProvider());
        uub.s(this.W, i4, getResourceProvider(), mode);
        d5f.a(this.W);
        this.W.setContentDescription(qf6.M0(2131743526, null));
        this.W.setOnClickListener(new pl9(this, (byte) 3));
        this.V.addView(this.W, sye.r(41, 41, 16));
        ImageView imageView6 = new ImageView(context);
        this.X = imageView6;
        imageView6.setImageResource(R.drawable.iv_redo);
        this.X.setScaleType(scaleType);
        uub.R(this.X, wtb.f0(getThemedColor(i3), 1, -1), null, uub.M(i3), getResourceProvider());
        uub.s(this.X, i4, getResourceProvider(), mode);
        d5f.a(this.X);
        this.X.setContentDescription(qf6.M0(2131746056, null));
        this.X.setOnClickListener(new pl9(this, (byte) 4));
        this.V.addView(this.X, sye.r(41, 41, 16));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.Z = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.Z.setClipToPadding(false);
        this.P.addView(this.Z, sye.e(-1, es7.p2, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.a0 = frameLayout3;
        frameLayout3.setClipChildren(false);
        this.a0.setClipToPadding(false);
        this.Z.addView(this.a0, sye.e(-1, es7.p2, 87));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.b0 = linearLayout2;
        linearLayout2.setClipToPadding(false);
        this.b0.setClipChildren(false);
        this.b0.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
        this.a0.addView(this.b0, sye.e(-1, 60, 87));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.Y = frameLayout4;
        this.a0.addView(frameLayout4, sye.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 60.0f));
        ImageView imageView7 = new ImageView(context);
        this.d0 = imageView7;
        imageView7.setImageDrawable(new pc(context));
        this.d0.setScaleType(scaleType);
        uub.s(this.d0, i4, getResourceProvider(), mode);
        this.d0.setBackground(new gm9(wtb.Z(getThemedColor(i2), wtb.v(getThemedColor(i2), getThemedColor(i3)), pl.M(22.0f), pl.M(22.0f))));
        this.b0.addView(this.d0, sye.q(44, 44, 0.0f, 19, 0, 0, 8, 0));
        d5f.a(this.d0);
        this.d0.setContentDescription(qf6.M0(2131755003, null));
        this.d0.setOnClickListener(new pl9(this, (byte) 5));
        FrameLayout frameLayout5 = new FrameLayout(context);
        frameLayout5.setClipToPadding(false);
        frameLayout5.setClipChildren(false);
        FrameLayout frameLayout6 = new FrameLayout(context);
        frameLayout6.setBackground(new gm9(wtb.b0(pl.M(22.0f), getThemedColor(i2))));
        frameLayout5.addView(frameLayout6, sye.e(-2, 44, 81));
        ac4 ac4Var = new ac4(context, (byte) 1);
        this.e0 = ac4Var;
        ac4Var.setClipToOutline(true);
        this.e0.setOutlineProvider(new gj((byte) 13));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.f0 = linearLayout3;
        linearLayout3.setPadding(pl.M(2.0f), 0, pl.M(2.0f), 0);
        this.f0.setOrientation(0);
        this.e0.addView(this.f0);
        frameLayout6.addView(this.e0, sye.c(-1.0f, -1));
        k02 k02Var = new k02(context, 24);
        this.c0 = k02Var;
        k02Var.setPadding(pl.M(7.0f), pl.M(7.0f), pl.M(7.0f), pl.M(7.0f));
        uub.s(this.c0, i4, getResourceProvider(), mode);
        uub.R(this.c0, wtb.Z(getThemedColor(i2), getThemedColor(i3), pl.M(20.0f), pl.M(20.0f)), uub.M(i2), uub.M(i3), getResourceProvider());
        this.c0.j(i02.e, false);
        this.f0.addView(this.c0, sye.r(38, 38, 16));
        d5f.a(this.c0);
        this.c0.setContentDescription(qf6.M0(2131754880, null));
        byte b3 = 6;
        this.c0.setOnClickListener(new pl9(this, b3));
        Z(R.drawable.iv_text, 1, false).setOnClickListener(new w29(this, context, b3));
        Z(R.drawable.iv_lists, 2, true).setOnClickListener(new pl9(this, (byte) 7));
        Z(R.drawable.iv_table, 4, true).setOnClickListener(new pl9(this, (byte) 8));
        Z(R.drawable.iv_math, 7, true).setOnClickListener(new pl9(this, (byte) 9));
        ImageView imageView8 = new ImageView(context);
        this.h0 = imageView8;
        imageView8.setImageResource(R.drawable.outline_poll_attach_24);
        this.h0.setScaleType(scaleType);
        uub.s(this.h0, i4, getResourceProvider(), mode);
        uub.R(this.h0, wtb.Z(getThemedColor(i2), getThemedColor(i3), pl.M(20.0f), pl.M(20.0f)), uub.M(i2), uub.M(i3), getResourceProvider());
        this.f0.addView(this.h0, sye.t(38, 38, 16, 2, 0, 0, 0));
        d5f.a(this.h0);
        this.h0.setContentDescription(qf6.M0(2131754917, null));
        this.h0.setOnClickListener(new pl9(this, (byte) 11));
        this.b0.addView(frameLayout5, sye.l(1.0f, 0, 44));
        kub kubVar = new kub((byte) 13, context, this);
        this.i0 = kubVar;
        kubVar.setOrientation(0);
        this.i0.setClipToPadding(false);
        this.i0.setClipChildren(false);
        this.i0.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
        this.Z.addView(this.i0, sye.e(-2, 60, 81));
        FrameLayout frameLayout7 = new FrameLayout(context);
        this.w0 = frameLayout7;
        frameLayout7.setClipChildren(false);
        this.w0.setClipToPadding(false);
        this.w0.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
        this.Z.addView(this.w0, sye.e(80, 60, 81));
        o79 o79Var = new o79(context);
        this.x0 = o79Var;
        o79Var.f(R.raw.group_pip_delete_icon, pl.M(16.0f), pl.M(16.0f), null);
        l79 animatedDrawable = this.x0.getAnimatedDrawable();
        if (animatedDrawable != null) {
            animatedDrawable.h = true;
            animatedDrawable.G(0);
            animatedDrawable.L(0);
        }
        this.x0.setScaleType(scaleType);
        uub.s(this.x0, i4, getResourceProvider(), mode);
        this.x0.setBackground(new gm9(wtb.b0(pl.M(22.0f), getThemedColor(i2))));
        this.w0.addView(this.x0, sye.e(-1, -1, es7.D1));
        FrameLayout frameLayout8 = new FrameLayout(context);
        frameLayout8.setBackground(new gm9(wtb.b0(pl.M(22.0f), getThemedColor(i2))));
        this.i0.addView(frameLayout8, sye.c(44.0f, -2));
        cm9 cm9Var = new cm9(this, context);
        this.k0 = cm9Var;
        cm9Var.setHorizontalScrollBarEnabled(false);
        this.k0.setClipToOutline(true);
        byte b4 = 14;
        this.k0.setOutlineProvider(new gj(b4));
        frameLayout8.addView(this.k0, sye.c(-1.0f, -1));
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
        dm9 dm9Var = new dm9(R.drawable.iv_quote, getResourceProvider(), context);
        this.v0 = dm9Var;
        dm9Var.setContentDescription(qf6.M0(2131746154, null));
        this.v0.setOnClickListener(new pl9(this, (byte) 12));
        LinearLayout linearLayout5 = this.j0;
        linearLayout5.addView(this.v0, sye.t(38, 38, 16, linearLayout5.getChildCount() > 0 ? 2 : 0, 0, 0, 0));
        dm9 dm9Var2 = new dm9(R.drawable.iv_button, getResourceProvider(), context);
        this.s0 = dm9Var2;
        dm9Var2.setContentDescription(qf6.M0(2131745723, null));
        this.s0.setOnClickListener(new pl9(this, (byte) 13));
        LinearLayout linearLayout6 = this.j0;
        linearLayout6.addView(this.s0, sye.t(38, 38, 16, linearLayout6.getChildCount() > 0 ? 2 : 0, 0, 0, 0));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.o0 = linearLayout7;
        linearLayout7.setOrientation(0);
        this.o0.setPadding(pl.M(2.0f), 0, pl.M(2.0f), 0);
        this.o0.setBackground(new gm9(wtb.b0(pl.M(22.0f), getThemedColor(i2))));
        this.i0.addView(this.o0, sye.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        dm9 dm9Var3 = new dm9(R.drawable.media_link_24, getResourceProvider(), context);
        this.r0 = dm9Var3;
        dm9Var3.setContentDescription(qf6.M0(2131751701, null));
        this.r0.setOnClickListener(new pl9(this, b4));
        this.o0.addView(this.r0, sye.r(38, 38, 16));
        dm9 dm9Var4 = new dm9(R.drawable.msg_calendar2, getResourceProvider(), context);
        this.t0 = dm9Var4;
        dm9Var4.setContentDescription(qf6.M0(2131754857, null));
        this.t0.setOnClickListener(new pl9(this, (byte) 15));
        this.o0.addView(this.t0, sye.r(38, 38, 16));
        LinearLayout linearLayout8 = new LinearLayout(context);
        this.p0 = linearLayout8;
        linearLayout8.setOrientation(0);
        this.p0.setPadding(pl.M(2.0f), 0, pl.M(2.0f), 0);
        this.p0.setBackground(new gm9(wtb.b0(pl.M(22.0f), getThemedColor(i2))));
        this.i0.addView(this.p0, sye.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        dm9 dm9Var5 = new dm9(R.drawable.iv_math, getResourceProvider(), context);
        this.u0 = dm9Var5;
        dm9Var5.d();
        arrayList.add(this.u0);
        this.u0.setContentDescription(qf6.M0(2131754859, null));
        this.u0.setOnClickListener(new pl9(this, (byte) 16));
        this.p0.addView(this.u0, sye.r(38, 38, 16));
        LinearLayout linearLayout9 = new LinearLayout(context);
        this.n0 = linearLayout9;
        linearLayout9.setOrientation(0);
        this.n0.setPadding(pl.M(2.0f), 0, pl.M(2.0f), 0);
        this.n0.setBackground(new gm9(wtb.b0(pl.M(22.0f), getThemedColor(i2))));
        this.i0.addView(this.n0, 0, sye.d(-2, 44.0f, 80, 0.0f, 0.0f, 8.0f, 0.0f));
        dm9 dm9Var6 = new dm9(0, getResourceProvider(), context);
        this.q0 = dm9Var6;
        dm9Var6.setImageDrawable(new pc(context));
        this.q0.setContentDescription(qf6.M0(2131755003, null));
        this.q0.setOnClickListener(new pl9(this, b));
        this.n0.addView(this.q0, sye.r(38, 38, 16));
        ck3 ck3Var = new ck3(this, context, this.r != null ? R.drawable.input_done : i0() ? R.drawable.input_schedule : R.drawable.send_plane_24, getResourceProvider());
        this.z0 = ck3Var;
        ck3Var.setBackground(new gm9(wtb.b0(pl.M(22.0f), getThemedColor(wtb.Pe))));
        d5f.a(this.z0);
        this.b0.addView(this.z0, sye.q(44, 44, 0.0f, 5, 8, 0, 0, 0));
        this.z0.setContentDescription(qf6.M0(2131745353, null));
        this.z0.setOnClickListener(new pl9(this, b2));
        this.z0.setOnLongClickListener(new mt(this, (byte) 13));
        ck3 ck3Var2 = this.z0;
        if (ck3Var2 != null) {
            ck3Var2.setLocked(j0());
        }
        this.P.setPadding(0, pl.m, 0, 0);
        e0();
        C0(0, false);
        E0();
        this.P.getViewTreeObserver().addOnGlobalFocusChangeListener(new e92(this, (byte) 2));
        F0();
        if (this.e) {
            this.Q.F2();
            this.e = false;
        }
        bm9 bm9Var = this.P;
        this.fragmentView = bm9Var;
        return bm9Var;
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.i5) {
            ck3 ck3Var = this.z0;
            if (ck3Var != null) {
                ck3Var.setLocked(j0());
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
        xn9 xn9Var = this.Q;
        int i3 = this.U0;
        int i4 = this.V0;
        int i5 = this.E0;
        xn9Var.W3 = i3;
        xn9Var.X3 = i4;
        xn9Var.Y3 = i5;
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
        k02 k02Var = this.c0;
        if (k02Var != null) {
            k02Var.j(i02.e, z);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean hideKeyboardOnShow() {
        return false;
    }

    public final boolean i0() {
        cw1 cw1Var;
        return this.r == null && (cw1Var = this.K) != null && cw1Var.W7();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        xn9 xn9Var = this.Q;
        if (xn9Var == null || !xn9Var.v3.w()) {
            return super.isSwipeBackEnabled(motionEvent);
        }
        return false;
    }

    public final boolean j0() {
        if (ah7.s1(this.currentAccount).E4() || ygc.h(this.currentAccount).p()) {
            return false;
        }
        xn9 xn9Var = this.Q;
        return dp9.d(xn9Var.t3, xn9Var.u3);
    }

    public final void k0(Context context, View view) {
        dy5 dy5Var = this.y0;
        if (dy5Var != null) {
            dy5Var.v();
            this.y0 = null;
        }
        final byte b = 0;
        final byte b2 = 1;
        boolean z = (ah7.s1(this.currentAccount).E4() || ygc.h(this.currentAccount).p()) ? false : true;
        final kl0 T2 = this.Q.T2();
        final dy5 L = dy5.L(this, view);
        L.b0 = true;
        dy5 M = L.M();
        byte b3 = 10;
        M.b(R.drawable.ic_ab_back, qf6.M0(2131753741, null), new jo1(L, b3), false);
        M.k();
        M.i(T2 != null && (T2.b instanceof TL_iv.pageBlockHeading1), R.drawable.iv_h1, null, qf6.M0(2131754015, null), new Runnable(this) { // from class: tl9
            public final /* synthetic */ hm9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b4 = b;
                dy5 dy5Var2 = L;
                kl0 kl0Var = T2;
                hm9 hm9Var = this.b;
                switch (b4) {
                    case 0:
                        hm9Var.Q.f5(kl0Var, new TL_iv.pageBlockHeading1());
                        dy5Var2.v();
                        break;
                    case 1:
                        hm9Var.Q.f5(kl0Var, new TL_iv.pageBlockHeading2());
                        dy5Var2.v();
                        break;
                    case 2:
                        hm9Var.Q.f5(kl0Var, new TL_iv.pageBlockHeading3());
                        dy5Var2.v();
                        break;
                    case 3:
                        hm9Var.Q.f5(kl0Var, new TL_iv.pageBlockHeading4());
                        dy5Var2.v();
                        break;
                    case 4:
                        hm9Var.Q.f5(kl0Var, new TL_iv.pageBlockHeading5());
                        dy5Var2.v();
                        break;
                    default:
                        hm9Var.Q.f5(kl0Var, new TL_iv.pageBlockHeading6());
                        dy5Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(pl.p1("fonts/mw_bold.ttf"));
        final byte b4 = 2;
        M.B().a.setTextSize(1, mka.R0 + 2);
        M.i(T2 != null && (T2.b instanceof TL_iv.pageBlockHeading2), R.drawable.iv_h2, null, qf6.M0(2131754014, null), new Runnable(this) { // from class: tl9
            public final /* synthetic */ hm9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b2;
                dy5 dy5Var2 = L;
                kl0 kl0Var = T2;
                hm9 hm9Var = this.b;
                switch (b42) {
                    case 0:
                        hm9Var.Q.f5(kl0Var, new TL_iv.pageBlockHeading1());
                        dy5Var2.v();
                        break;
                    case 1:
                        hm9Var.Q.f5(kl0Var, new TL_iv.pageBlockHeading2());
                        dy5Var2.v();
                        break;
                    case 2:
                        hm9Var.Q.f5(kl0Var, new TL_iv.pageBlockHeading3());
                        dy5Var2.v();
                        break;
                    case 3:
                        hm9Var.Q.f5(kl0Var, new TL_iv.pageBlockHeading4());
                        dy5Var2.v();
                        break;
                    case 4:
                        hm9Var.Q.f5(kl0Var, new TL_iv.pageBlockHeading5());
                        dy5Var2.v();
                        break;
                    default:
                        hm9Var.Q.f5(kl0Var, new TL_iv.pageBlockHeading6());
                        dy5Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(pl.p1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, mka.R0 + 1);
        M.i(T2 != null && (T2.b instanceof TL_iv.pageBlockHeading3), R.drawable.iv_h3, null, qf6.M0(2131754013, null), new Runnable(this) { // from class: tl9
            public final /* synthetic */ hm9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b4;
                dy5 dy5Var2 = L;
                kl0 kl0Var = T2;
                hm9 hm9Var = this.b;
                switch (b42) {
                    case 0:
                        hm9Var.Q.f5(kl0Var, new TL_iv.pageBlockHeading1());
                        dy5Var2.v();
                        break;
                    case 1:
                        hm9Var.Q.f5(kl0Var, new TL_iv.pageBlockHeading2());
                        dy5Var2.v();
                        break;
                    case 2:
                        hm9Var.Q.f5(kl0Var, new TL_iv.pageBlockHeading3());
                        dy5Var2.v();
                        break;
                    case 3:
                        hm9Var.Q.f5(kl0Var, new TL_iv.pageBlockHeading4());
                        dy5Var2.v();
                        break;
                    case 4:
                        hm9Var.Q.f5(kl0Var, new TL_iv.pageBlockHeading5());
                        dy5Var2.v();
                        break;
                    default:
                        hm9Var.Q.f5(kl0Var, new TL_iv.pageBlockHeading6());
                        dy5Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(pl.p1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, mka.R0);
        final byte b5 = 3;
        M.i(T2 != null && (T2.b instanceof TL_iv.pageBlockHeading4), R.drawable.iv_h4, null, qf6.M0(2131754012, null), new Runnable(this) { // from class: tl9
            public final /* synthetic */ hm9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b5;
                dy5 dy5Var2 = L;
                kl0 kl0Var = T2;
                hm9 hm9Var = this.b;
                switch (b42) {
                    case 0:
                        hm9Var.Q.f5(kl0Var, new TL_iv.pageBlockHeading1());
                        dy5Var2.v();
                        break;
                    case 1:
                        hm9Var.Q.f5(kl0Var, new TL_iv.pageBlockHeading2());
                        dy5Var2.v();
                        break;
                    case 2:
                        hm9Var.Q.f5(kl0Var, new TL_iv.pageBlockHeading3());
                        dy5Var2.v();
                        break;
                    case 3:
                        hm9Var.Q.f5(kl0Var, new TL_iv.pageBlockHeading4());
                        dy5Var2.v();
                        break;
                    case 4:
                        hm9Var.Q.f5(kl0Var, new TL_iv.pageBlockHeading5());
                        dy5Var2.v();
                        break;
                    default:
                        hm9Var.Q.f5(kl0Var, new TL_iv.pageBlockHeading6());
                        dy5Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(pl.p1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, mka.R0 - 1);
        final byte b6 = 4;
        M.i(T2 != null && (T2.b instanceof TL_iv.pageBlockHeading5), R.drawable.iv_h5, null, qf6.M0(2131754011, null), new Runnable(this) { // from class: tl9
            public final /* synthetic */ hm9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b6;
                dy5 dy5Var2 = L;
                kl0 kl0Var = T2;
                hm9 hm9Var = this.b;
                switch (b42) {
                    case 0:
                        hm9Var.Q.f5(kl0Var, new TL_iv.pageBlockHeading1());
                        dy5Var2.v();
                        break;
                    case 1:
                        hm9Var.Q.f5(kl0Var, new TL_iv.pageBlockHeading2());
                        dy5Var2.v();
                        break;
                    case 2:
                        hm9Var.Q.f5(kl0Var, new TL_iv.pageBlockHeading3());
                        dy5Var2.v();
                        break;
                    case 3:
                        hm9Var.Q.f5(kl0Var, new TL_iv.pageBlockHeading4());
                        dy5Var2.v();
                        break;
                    case 4:
                        hm9Var.Q.f5(kl0Var, new TL_iv.pageBlockHeading5());
                        dy5Var2.v();
                        break;
                    default:
                        hm9Var.Q.f5(kl0Var, new TL_iv.pageBlockHeading6());
                        dy5Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(pl.p1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, mka.R0 - 2);
        final byte b7 = 5;
        M.i(T2 != null && (T2.b instanceof TL_iv.pageBlockHeading6), R.drawable.iv_h6, null, qf6.M0(2131754010, null), new Runnable(this) { // from class: tl9
            public final /* synthetic */ hm9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b7;
                dy5 dy5Var2 = L;
                kl0 kl0Var = T2;
                hm9 hm9Var = this.b;
                switch (b42) {
                    case 0:
                        hm9Var.Q.f5(kl0Var, new TL_iv.pageBlockHeading1());
                        dy5Var2.v();
                        break;
                    case 1:
                        hm9Var.Q.f5(kl0Var, new TL_iv.pageBlockHeading2());
                        dy5Var2.v();
                        break;
                    case 2:
                        hm9Var.Q.f5(kl0Var, new TL_iv.pageBlockHeading3());
                        dy5Var2.v();
                        break;
                    case 3:
                        hm9Var.Q.f5(kl0Var, new TL_iv.pageBlockHeading4());
                        dy5Var2.v();
                        break;
                    case 4:
                        hm9Var.Q.f5(kl0Var, new TL_iv.pageBlockHeading5());
                        dy5Var2.v();
                        break;
                    default:
                        hm9Var.Q.f5(kl0Var, new TL_iv.pageBlockHeading6());
                        dy5Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(pl.p1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, mka.R0 - 3);
        boolean z2 = T2 != null && xn9.F3(T2.b);
        fm9 fm9Var = new fm9(context, R.drawable.iv_h);
        fm9Var.a(z);
        int i = wtb.G8;
        fm9Var.d = i;
        L.i(z2, 0, fm9Var, qf6.M0(2131754016, null), new a20(L, M, b3));
        L.B().a.setTypeface(pl.o());
        L.B().setPadding(pl.M(qf6.a0 ? 18.0f : 9.0f), 0, pl.M(qf6.a0 ? 9.0f : 18.0f), 0);
        L.i(T2 != null && (T2.b instanceof TL_iv.pageBlockParagraph), R.drawable.iv_text2, null, qf6.M0(2131753973, null), new ol9(this, T2, b6));
        L.i(T2 != null && (T2.b instanceof TL_iv.pageBlockBlockquote), R.drawable.iv_quote, null, qf6.M0(2131753981, null), new ol9(this, T2, (byte) 5));
        boolean z3 = T2 != null && (T2.b instanceof TL_iv.pageBlockPullquote);
        fm9 fm9Var2 = new fm9(context, R.drawable.iv_pullquote);
        fm9Var2.a(z);
        fm9Var2.d = i;
        L.i(z3, 0, fm9Var2, qf6.M0(2131753982, null), new ol9(this, T2, b2));
        L.B().setPadding(pl.M(qf6.a0 ? 18.0f : 9.0f), 0, pl.M(qf6.a0 ? 9.0f : 18.0f), 0);
        L.i(T2 != null && (T2.b instanceof TL_iv.pageBlockPreformatted), R.drawable.iv_code, null, qf6.M0(2131754040, null), new ol9(this, T2, b4));
        boolean z4 = T2 != null && (T2.b instanceof TL_iv.pageBlockFooter);
        fm9 fm9Var3 = new fm9(context, R.drawable.iv_footer);
        fm9Var3.a(z);
        fm9Var3.d = i;
        L.i(z4, 0, fm9Var3, qf6.M0(2131754017, null), new ol9(this, T2, b5));
        L.B().setPadding(pl.M(qf6.a0 ? 18.0f : 9.0f), 0, pl.M(qf6.a0 ? 9.0f : 18.0f), 0);
        L.c0();
        this.y0 = L;
    }

    public final void l0() {
        ln9 ln9Var = this.Q.v3;
        if (ln9Var != null && ln9Var.w()) {
            o0();
        } else {
            new gk9(this.currentAccount, getResourceProvider(), new lm7(this, (byte) 29), getParentActivity()).show();
        }
    }

    public final void m0(u87 u87Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, long j, u87 u87Var2, u87 u87Var3, rv1 rv1Var, boolean z, int i, int i2, naa naaVar, long j2) {
        int i3 = this.currentAccount;
        if (u87Var == null) {
            dda.Q(k5.a(i3), arrayList, arrayList2, arrayList3, arrayList4, j, u87Var2, u87Var3, rv1Var, z, i, i2, naaVar, 0L, j2, 0L);
            return;
        }
        k5 a = k5.a(i3);
        cw1 cw1Var = this.K;
        vq3 vq3Var = dda.J;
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
            dda.j(pageBlock2, identityHashMap);
        }
        dda.B(a.a).u(u87Var, richMessage, arrayList4, cw1Var, false);
    }

    public final /* synthetic */ void n0() {
        if (ygc.h(this.currentAccount).p()) {
            return;
        }
        showDialog(new dq8((e) this, 43, true));
    }

    public final void o0() {
        on9 j2 = this.Q.j2();
        if (j2 != null) {
            TL_iv.RichMessage a = j2.a();
            if (a.blocks.isEmpty()) {
                return;
            }
            b1 b1Var = new b1(getParentActivity(), getResourceProvider());
            b1Var.j1(a);
            b1Var.b2 = new kg2(j2, (byte) 20);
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
                xn9 xn9Var = this.Q;
                Uri data = intent.getData();
                if (data == null) {
                    xn9Var.getClass();
                    return;
                } else {
                    if (xn9Var.getContext() != null) {
                        Utilities.e.b(new s49(xn9Var, data, (byte) 25));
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
            if (!this.Q.I2()) {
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
        pb2 pb2Var = this.s;
        this.y = pb2Var.r;
        byte b = 0;
        pb2Var.e = false;
        pb2Var.invalidate();
        this.w.setAlpha(0.0f);
        this.w.p2.setVisibility(4);
        A0();
        float f = z ? 0.0f : 1.0f;
        this.J = f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
        this.F = true;
        this.P.invalidate();
        ofFloat.addUpdateListener(new sl9(this, b));
        ofFloat.addListener(new aj8((Object) this, (Object) runnable, (byte) 9));
        FrameLayout frameLayout = this.T;
        if (z) {
            Property property = View.ALPHA;
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property, 0.0f, 1.0f);
            FrameLayout frameLayout2 = this.T;
            Property property2 = View.TRANSLATION_Y;
            animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(frameLayout2, (Property<FrameLayout, Float>) property2, -pl.M(16.0f), 0.0f), ObjectAnimator.ofFloat(this.a0, (Property<FrameLayout, Float>) property, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.a0, (Property<FrameLayout, Float>) property2, pl.M(16.0f), 0.0f), ObjectAnimator.ofFloat(this.Q, (Property<xn9, Float>) property, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.R, (Property<View, Float>) property, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.S, (Property<View, Float>) property, 0.0f, 1.0f));
        } else {
            Property property3 = View.ALPHA;
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property3, 0.0f);
            FrameLayout frameLayout3 = this.T;
            Property property4 = View.TRANSLATION_Y;
            animatorSet.playTogether(ofFloat, ofFloat3, ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property4, -pl.M(16.0f)), ObjectAnimator.ofFloat(this.a0, (Property<FrameLayout, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.a0, (Property<FrameLayout, Float>) property4, pl.M(16.0f), 0.0f), ObjectAnimator.ofFloat(this.Q, (Property<xn9, Float>) property3, 1.0f, 0.0f), ObjectAnimator.ofFloat(this.R, (Property<View, Float>) property3, 1.0f, 0.0f), ObjectAnimator.ofFloat(this.S, (Property<View, Float>) property3, 1.0f, 0.0f));
        }
        animatorSet.setDuration(420L);
        animatorSet.setInterpolator(k63.h);
        this.P.post(new nt(animatorSet, (byte) 1));
        return animatorSet;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        es7.f(this.currentAccount).b(this, es7.i5);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        ul9 ul9Var;
        es7.f(this.currentAccount).n(this, es7.i5);
        if (!this.W0) {
            s0();
            this.W0 = true;
        }
        vl9 vl9Var = this.O0;
        if (vl9Var != null) {
            this.O0 = null;
            pl.e3(vl9Var);
        }
        ua7 ua7Var = this.P0;
        if (ua7Var != null) {
            ua7Var.g();
            this.P0 = null;
        }
        xn9 xn9Var = this.Q;
        if (xn9Var != null) {
            xn9Var.J2();
        }
        o3c o3cVar = this.A0;
        if (o3cVar != null) {
            o3cVar.a();
        }
        super.onFragmentDestroy();
        s44 s44Var = this.B0;
        if (s44Var != null) {
            s44Var.z();
        }
        bm9 bm9Var = this.P;
        if (bm9Var == null || (ul9Var = this.I0) == null) {
            return;
        }
        bm9Var.r.remove(ul9Var);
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
    public final d9d onInsetsInternal(View view, d9d d9dVar) {
        dy5 dy5Var;
        gu5 f = d9dVar.a.f(3);
        int i = d9dVar.a.f(8).d;
        this.V0 = i;
        int i2 = i - f.d;
        boolean z = this.H0;
        boolean z2 = i2 > pl.M(20.0f);
        this.H0 = z2;
        if (z2 && i2 > pl.M(50.0f) && !pl.E && !pl.Q1()) {
            Point point = pl.q;
            if (point.x > point.y) {
                this.G0 = i2;
                ah7.d1().edit().putInt("kbd_height_land3", this.G0).commit();
            } else {
                this.F0 = i2;
                ah7.d1().edit().putInt("kbd_height", this.F0).commit();
            }
        }
        if (this.H0 && !z && this.C0 && !this.D0) {
            h0(false);
        }
        if (!this.H0 && z && (dy5Var = this.y0) != null) {
            dy5Var.v();
            this.y0 = null;
        }
        onInsets(f.a, f.b, f.c, f.d);
        return d9d.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            int i = wtb.d6;
            int themedColor = getThemedColor(i);
            int i2 = wtb.i6;
            int themedColor2 = getThemedColor(i2);
            int i3 = wtb.Pe;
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
                view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{getThemedColor(i), wtb.p1(0.0f, getThemedColor(i))}));
            }
            View view2 = this.S;
            if (view2 != null) {
                view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{wtb.p1(0.0f, getThemedColor(i)), getThemedColor(i)}));
            }
            ImageView imageView = this.U;
            if (imageView != null) {
                imageView.setBackground(new gm9(wtb.Z(getThemedColor(i), wtb.v(getThemedColor(i), getThemedColor(i2)), pl.M(22.0f), pl.M(22.0f))));
            }
            LinearLayout linearLayout = this.V;
            if (linearLayout != null) {
                linearLayout.setBackground(new gm9(wtb.b0(pl.M(22.0f), getThemedColor(i))));
            }
            ImageView imageView2 = this.d0;
            if (imageView2 != null) {
                imageView2.setBackground(new gm9(wtb.Z(getThemedColor(i), wtb.v(getThemedColor(i), getThemedColor(i2)), pl.M(22.0f), pl.M(22.0f))));
            }
            o79 o79Var = this.x0;
            if (o79Var != null) {
                o79Var.setBackground(new gm9(wtb.b0(pl.M(22.0f), getThemedColor(i))));
            }
            LinearLayout linearLayout2 = this.o0;
            if (linearLayout2 != null) {
                linearLayout2.setBackground(new gm9(wtb.b0(pl.M(22.0f), getThemedColor(i))));
            }
            LinearLayout linearLayout3 = this.p0;
            if (linearLayout3 != null) {
                linearLayout3.setBackground(new gm9(wtb.b0(pl.M(22.0f), getThemedColor(i))));
            }
            LinearLayout linearLayout4 = this.n0;
            if (linearLayout4 != null) {
                linearLayout4.setBackground(new gm9(wtb.b0(pl.M(22.0f), getThemedColor(i))));
            }
            ck3 ck3Var = this.z0;
            if (ck3Var != null) {
                ck3Var.setBackground(new gm9(wtb.b0(pl.M(22.0f), getThemedColor(i3))));
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        xn9 xn9Var;
        int i;
        xn9 xn9Var2;
        super.onTransitionAnimationStart(z, z2);
        if (z && !z2 && (i = this.c) >= 0 && (xn9Var2 = this.Q) != null) {
            int i2 = this.d;
            this.d = -1;
            this.c = -1;
            if (xn9Var2.b2(i, i2)) {
                return;
            }
            xn9Var2.post(new vm9(xn9Var2, i, i2, (byte) 0));
            return;
        }
        if (!z || z2) {
            return;
        }
        if ((this.b == null && this.f == null) || (xn9Var = this.Q) == null || xn9Var.d3()) {
            return;
        }
        xn9Var.post(new c92(xn9Var, (byte) 5));
    }

    public final boolean p0(View view) {
        cw1 cw1Var = this.K;
        if (cw1Var != null && this.r == null && !cw1Var.W7() && this.Q.n3() && !this.Q.p3()) {
            if (!this.Q.P3()) {
                G0();
                return false;
            }
            ArrayList<TL_iv.PageBlock> c3 = this.Q.c3();
            if (!c3.isEmpty()) {
                ua7 ua7Var = this.P0;
                if (ua7Var != null) {
                    ua7Var.f(false);
                    this.P0 = null;
                }
                ua7 ua7Var2 = new ua7(getParentActivity(), getResourceProvider());
                this.P0 = ua7Var2;
                byte b = 5;
                ua7Var2.setOnDismissListener(new jf8(this, b));
                long a = this.K.a();
                u87 u87Var = this.K.F5;
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.id = 0;
                tL_message.out = true;
                tL_message.peer_id = ah7.s1(this.currentAccount).y1(a);
                tL_message.from_id = ah7.s1(this.currentAccount).y1(ygc.h(this.currentAccount).e());
                tL_message.flags2 |= TLObject.FLAG_13;
                TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
                tL_message.rich_message = richMessage;
                richMessage.blocks = c3;
                richMessage.photos = this.Q.E2();
                tL_message.rich_message.documents = this.Q.B2();
                if (u87Var != null && !u87Var.p) {
                    TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                    tL_messageReplyHeader.flags |= 16;
                    tL_messageReplyHeader.reply_to_msg_id = u87Var.f1();
                    tL_message.reply_to = tL_messageReplyHeader;
                }
                u87 u87Var2 = new u87(this.currentAccount, tL_message, false, false);
                if (u87Var != null && !u87Var.p) {
                    u87Var2.C = u87Var;
                }
                u87Var2.B0 = true;
                u87Var2.W2 = Boolean.TRUE;
                u87Var2.n0(null);
                u87Var2.w1 = true;
                this.P0.r(en4.t(u87Var2));
                this.z0.setScaleX(1.0f);
                this.z0.setScaleY(1.0f);
                d02 s = this.P0.s(this.z0, true, new pl9(this, (byte) 10));
                if (s != null) {
                    s.setBackground(new gm9(wtb.b0(pl.M(22.0f), getThemedColor(wtb.Fi))));
                    ua7 ua7Var3 = this.P0;
                    int M = pl.M(44.0f);
                    ua7Var3.p0 = true;
                    ua7Var3.Y = M;
                }
                dy5 K = dy5.K(this, this.z0);
                boolean D = mhc.D(this.K.i());
                if (this.K.M4()) {
                    K.b(R.drawable.msg_calendar2, qf6.M0(D ? 2131745227 : 2131745572, null), new wt((Object) this, a, (byte) 28), false);
                    if (!D && a > 0) {
                        K.b(R.drawable.msg_online, qf6.M0(2131745299, null), new ql9(this, b), false);
                    }
                }
                if (!D) {
                    K.b(R.drawable.input_notify_off, qf6.M0(2131745296, null), new ql9(this, (byte) 6), false);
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
        xn9 xn9Var = this.Q;
        xn9Var.k4 = xn9Var.T2();
        x22 x22Var = new x22(getParentActivity(), this, false, false, true, getResourceProvider());
        x22Var.d3 = new yl9(this, x22Var);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = x22Var.p1;
        chatAttachAlertPhotoLayout.setIncludeVideosInGallery(true);
        chatAttachAlertPhotoLayout.getClass();
        ChatAttachAlertPhotoLayout.x0();
        x22Var.X0(1, true);
        x22Var.a0(i);
        x22Var.v4 = new xl9(this, x22Var);
        x22Var.Z0 = new xl9(this, x22Var);
        x22Var.Y0 = new zl9(this, x22Var);
        x22Var.v0();
        if (i2 != 0) {
            x22Var.I0(i2);
        }
        x22Var.u(true, false);
        x22Var.show();
    }

    public final boolean s0() {
        Runnable runnable;
        if (this.K == null || this.r != null || !this.Q.t2()) {
            return false;
        }
        TL_iv.RichMessage l2 = this.N ? null : this.Q.l2();
        if (l2 == null && (runnable = this.M) != null) {
            runnable.run();
        }
        os1 os1Var = this.K.a0;
        if (l2 != null && !this.N) {
            xn9 xn9Var = this.Q;
            if (xn9Var.n3() && !dp9.d(xn9Var.t3, xn9Var.u3) && os1Var != null) {
                SpannableStringBuilder g = dp9.g(this.Q.t3);
                cw1 cw1Var = os1Var.E3;
                if (os1Var.F0 == null) {
                    return true;
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(g);
                tx3.m(spannableStringBuilder, os1Var.F0.getPaint().getFontMetricsInt(), false, null, 0);
                pm[] pmVarArr = (pm[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), pm.class);
                if (pmVarArr != null) {
                    for (pm pmVar : pmVarArr) {
                        pmVar.applyFontMetrics(os1Var.F0.getPaint().getFontMetricsInt(), em.f());
                    }
                }
                b79.c(spannableStringBuilder);
                if (cw1Var != null) {
                    CharSequence[] charSequenceArr = {new SpannableStringBuilder(spannableStringBuilder)};
                    iw6.d0(os1Var.R).U1(cw1Var.a(), cw1Var.N5(cw1Var.F5), charSequenceArr[0], iw6.d0(os1Var.R).Y(charSequenceArr, true, false), null, null, null, 0L, false, false, null);
                }
                os1Var.setRichDraftPreview(null);
                if (os1Var.F0.getText() != null) {
                    os1Var.F0.getText().clear();
                }
                os1Var.setFieldText(spannableStringBuilder);
                return true;
            }
        }
        iw6 mediaDataController = getMediaDataController();
        long a = this.K.a();
        cw1 cw1Var2 = this.K;
        mediaDataController.U1(a, cw1Var2.N5(cw1Var2.F5), "", null, null, null, null, 0L, false, false, l2);
        TL_iv.RichMessage richMessage = l2;
        if (os1Var == null) {
            return true;
        }
        os1Var.setRichDraftPreview(richMessage);
        return true;
    }

    public final nl9 t0() {
        nl9 focusedEditTextOrNull = this.Q.getFocusedEditTextOrNull();
        if (focusedEditTextOrNull == null) {
            nl9 nl9Var = this.S0;
            return nl9Var != null ? nl9Var : this.Q.S2();
        }
        this.S0 = focusedEditTextOrNull;
        this.T0 = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
        return focusedEditTextOrNull;
    }

    public final int u0(nl9 nl9Var) {
        return (nl9Var != this.S0 || this.Q.getFocusedEditTextOrNull() == nl9Var) ? Math.max(0, nl9Var.getSelectionEnd()) : Math.min(this.T0, nl9Var.length());
    }

    public final void v0() {
        byte b = 0;
        if (!j0()) {
            if (i0()) {
                rj.I(getParentActivity(), this.K.a(), new yc9((Object) this, (byte) 2), getResourceProvider());
                return;
            } else {
                w0(0, 0, true);
                return;
            }
        }
        Activity parentActivity = getParentActivity();
        xn9 xn9Var = this.Q;
        Objects.requireNonNull(xn9Var);
        r0(getResourceProvider(), parentActivity, new c92(xn9Var, b), new ql9(this, (byte) 4));
    }

    /* JADX WARN: Type inference failed for: r0v19, types: [vl9] */
    public final void w0(final int i, final int i2, final boolean z) {
        os1 os1Var;
        a02 a02Var;
        if (j0()) {
            Activity parentActivity = getParentActivity();
            xn9 xn9Var = this.Q;
            Objects.requireNonNull(xn9Var);
            r0(getResourceProvider(), parentActivity, new c92(xn9Var, (byte) 0), new ql9(this, (byte) 4));
            return;
        }
        if (this.K == null || !this.Q.n3() || this.Q.p3()) {
            return;
        }
        if (!this.Q.P3()) {
            G0();
            return;
        }
        if (!ah7.s1(this.currentAccount).E4()) {
            os1 os1Var2 = this.K.a0;
            if (os1Var2 != null) {
                this.N = true;
                Runnable runnable = this.L;
                if (runnable != null) {
                    runnable.run();
                }
                os1Var2.C1(dp9.g(this.Q.t3), z, i, i2);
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
        final ArrayList a = cp9.a(this.currentAccount, c3);
        final long a2 = this.K.a();
        cw1 cw1Var = this.K;
        final u87 u87Var = cw1Var.F5;
        final u87 u87Var2 = cw1Var.m4;
        final rv1 rv1Var = cw1Var.D5;
        final long j7 = cw1Var.j7();
        final naa X6 = this.K.X6();
        final u87 u87Var3 = this.r;
        ?? r0 = new Runnable() { // from class: vl9
            @Override // java.lang.Runnable
            public final void run() {
                hm9.this.m0(u87Var3, c3, E2, B2, a, a2, u87Var, u87Var2, rv1Var, z, i, i2, X6, j7);
            }
        };
        Runnable runnable2 = this.L;
        if (runnable2 != null) {
            runnable2.run();
        }
        if (u87Var3 == null && (os1Var = this.K.a0) != null && (a02Var = os1Var.O3) != null) {
            a02Var.w(null, z, i, i2, 0L);
        }
        if (i == 0 || u87Var3 != null) {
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
            dm9 dm9Var = (dm9) obj;
            if (((Integer) dm9Var.getTag()).intValue() == 1) {
                dm9Var.setEnabled(z);
            }
        }
    }

    public final void y0(boolean z, boolean z2) {
        dm9 dm9Var = this.r0;
        if (dm9Var != null) {
            dm9Var.setEnabled(z);
        }
        dm9 dm9Var2 = this.s0;
        if (dm9Var2 != null) {
            dm9Var2.setEnabled(z2);
        }
        dm9 dm9Var3 = this.t0;
        if (dm9Var3 != null) {
            dm9Var3.setEnabled(z);
        }
        dm9 dm9Var4 = this.u0;
        if (dm9Var4 != null) {
            dm9Var4.setEnabled(z);
        }
    }

    public final void z0(boolean z, boolean z2) {
        if (this.K0 == z && z2) {
            return;
        }
        this.K0 = z;
        float f = z ? 1.15f : 1.0f;
        o79 o79Var = this.x0;
        if (z2) {
            o79Var.animate().scaleX(f).scaleY(f).setDuration(180L).setInterpolator(k63.h).start();
        } else {
            o79Var.animate().cancel();
            this.x0.setScaleX(f);
            this.x0.setScaleY(f);
        }
        uub.s(this.x0, z ? wtb.q7 : wtb.G6, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        l79 animatedDrawable = this.x0.getAnimatedDrawable();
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

    public hm9(String str) {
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
        this.N0 = new ql9(this, (byte) 0);
        this.f = str;
    }

    public hm9(TL_iv.RichMessage richMessage) {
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
        this.N0 = new ql9(this, (byte) 0);
        this.b = richMessage;
    }
}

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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class ql9 extends e implements jr7 {
    public t2c A0;
    public x34 B0;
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
    public dl9 I0;
    public float J;
    public int J0;
    public ov1 K;
    public boolean K0;
    public Runnable L;
    public int L0;
    public Runnable M;
    public boolean M0;
    public boolean N;
    public final Runnable N0;
    public final ArrayList O;
    public el9 O0;
    public kl9 P;
    public aa7 P0;
    public hn9 Q;
    public ValueAnimator Q0;
    public View R;
    public float R0;
    public View S;
    public wk9 S0;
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
    public wz1 c0;
    public int d;
    public ImageView d0;
    public boolean e;
    public gb4 e0;
    public final String f;
    public LinearLayout f0;
    public final ArrayList g0;
    public CharSequence h;
    public ImageView h0;
    public qtb i0;
    public LinearLayout j0;
    public ll9 k0;
    public int l0;
    public final ArrayList m0;
    public CharSequence n;
    public LinearLayout n0;
    public LinearLayout o0;
    public LinearLayout p0;
    public ml9 q0;
    public a87 r;
    public ml9 r0;
    public bb2 s;
    public ml9 s0;
    public ml9 t0;
    public ml9 u0;
    public ml9 v0;
    public as1 w;
    public FrameLayout w0;
    public final Rect x;
    public u69 x0;
    public ul0 y;
    public ix5 y0;
    public ij3 z0;

    public ql9(Editable editable) {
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
        this.N0 = new zk9(this, (byte) 0);
        this.a = editable;
    }

    public static String c0(int i) {
        if (i == 1) {
            return ve6.M0(2131754849, null);
        }
        if (i == 2) {
            return ve6.M0(2131754855, null);
        }
        if (i == 4) {
            return ve6.M0(2131754850, null);
        }
        if (i == 7) {
            return ve6.M0(2131754859, null);
        }
        if (i != 9) {
            return null;
        }
        return ve6.M0(2131754864, null);
    }

    public static String e0(int i) {
        if (i == 1) {
            return ve6.M0(2131753656, null);
        }
        if (i == 2) {
            return ve6.M0(2131748833, null);
        }
        if (i == 16) {
            return ve6.M0(2131743536, null);
        }
        if (i == 8) {
            return ve6.M0(2131744082, null);
        }
        if (i == 256) {
            return ve6.M0(2131744911, null);
        }
        if (i == 4) {
            return ve6.M0(2131748096, null);
        }
        if (i == 65536) {
            return ve6.M0(2131749049, null);
        }
        if (i == 16384) {
            return ve6.M0(2131744070, null);
        }
        if (i == 32768) {
            return ve6.M0(2131743972, null);
        }
        return null;
    }

    public static void q0(ysb ysbVar, Context context, final Runnable runnable, final Runnable runnable2) {
        final byte b = 1;
        final byte b2 = 0;
        final yx0 h = mm9.h(1, ysbVar, context, false);
        LinearLayout i = mm9.i(context, 1);
        h.N = i;
        ImageView k = of4.k(context, R.drawable.large_article);
        k.setScaleType(ImageView.ScaleType.CENTER);
        int M = gl.M(80.0f);
        int i2 = ctb.Fi;
        ShapeDrawable K = ctb.K(M, ctb.v0(i2, ysbVar));
        wtb M2 = aub.M(i2);
        k.setBackground(K);
        aub.j(k, K, M2, null, ysbVar);
        i.addView(k, uxe.t(80, 80, 1, 0, 18, 0, 0));
        TextView textView = new TextView(context);
        textView.setText(ve6.M0(2131754026, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(gl.o());
        textView.setGravity(17);
        int i3 = ctb.G6;
        aub.X(textView, i3, ysbVar);
        TextView m = yo8.m(i, textView, uxe.t(-1, -2, 49, 25, 16, 25, 0), context);
        m.setText(gl.T2(ve6.M0(2131754027, null)));
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        aub.X(m, i3, ysbVar);
        i.addView(m, uxe.t(-1, -2, 49, 25, 11, 25, 0));
        o51 i4 = nsb.i(24, ysbVar, context, true);
        i4.setText(ve6.M0(2131754028, null));
        i.addView(i4, uxe.t(-1, 48, 49, 14, 31, 14, 0));
        o51 i5 = nsb.i(24, ysbVar, context, false);
        i5.setText(ve6.M0(2131754029, null));
        i.addView(i5, uxe.t(-1, 48, 49, 14, 2, 14, 6));
        h.show();
        i4.setOnClickListener(new View.OnClickListener() { // from class: al9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                Runnable runnable3 = runnable2;
                yx0 yx0Var = h;
                switch (b3) {
                    case 0:
                        yx0Var.dismiss();
                        runnable3.run();
                        break;
                    default:
                        yx0Var.dismiss();
                        runnable3.run();
                        break;
                }
            }
        });
        i5.setOnClickListener(new View.OnClickListener() { // from class: al9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                Runnable runnable3 = runnable;
                yx0 yx0Var = h;
                switch (b3) {
                    case 0:
                        yx0Var.dismiss();
                        runnable3.run();
                        break;
                    default:
                        yx0Var.dismiss();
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
        xk0 S2;
        int i;
        int size;
        int i2;
        erb textSelectionHelper = this.Q.getTextSelectionHelper();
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
                                ml9 ml9Var = (ml9) obj;
                                int intValue = ((Integer) ml9Var.getTag()).intValue();
                                ml9Var.setSelected(i == intValue);
                                if (i == intValue) {
                                    ml9Var.setEnabled(true);
                                    if (S2 == null) {
                                        ml9Var.a();
                                    } else if (i == 1) {
                                        TL_iv.PageBlock pageBlock2 = S2.b;
                                        if (pageBlock2 instanceof TL_iv.pageBlockHeading1) {
                                            ml9Var.e(R.drawable.iv_h1);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockHeading2) {
                                            ml9Var.e(R.drawable.iv_h2);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockHeading3) {
                                            ml9Var.e(R.drawable.iv_h3);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockHeading4) {
                                            ml9Var.e(R.drawable.iv_h4);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockHeading5) {
                                            ml9Var.e(R.drawable.iv_h5);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockHeading6) {
                                            ml9Var.e(R.drawable.iv_h6);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockPreformatted) {
                                            ml9Var.e(R.drawable.iv_code);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockBlockquote) {
                                            ml9Var.e(R.drawable.iv_quote);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockPullquote) {
                                            ml9Var.e(R.drawable.iv_pullquote);
                                        } else if (pageBlock2 instanceof TL_iv.pageBlockFooter) {
                                            ml9Var.e(R.drawable.iv_footer);
                                        } else {
                                            ml9Var.a();
                                        }
                                    } else if (i == 2) {
                                        if (S2.a()) {
                                            ml9Var.e(R.drawable.iv_todo);
                                        } else if (S2.c()) {
                                            ml9Var.e(R.drawable.iv_ordered_list);
                                        } else {
                                            ml9Var.a();
                                        }
                                    } else if (i == 8) {
                                        ml9Var.e(R.drawable.iv_details);
                                    } else {
                                        ml9Var.a();
                                    }
                                } else {
                                    ml9Var.setEnabled(i != 4);
                                    ml9Var.a();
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
            ViewPropertyAnimator duration = this.b0.animate().alpha(this.L0 == 0 ? 1.0f : 0.0f).scaleX(this.L0 == 0 ? 1.0f : 0.8f).scaleY(this.L0 == 0 ? 1.0f : 0.8f).translationY(this.L0 == 0 ? 0.0f : gl.M(30.0f)).setDuration(420L);
            q53 q53Var = q53.h;
            duration.setInterpolator(q53Var).withEndAction(new zk9(this, (byte) 1)).start();
            this.i0.setVisibility(0);
            this.i0.animate().alpha(this.L0 == 1 ? 1.0f : 0.0f).scaleX(this.L0 == 1 ? 1.0f : 0.8f).scaleY(this.L0 == 1 ? 1.0f : 0.8f).translationY(this.L0 == 1 ? 0.0f : gl.M(30.0f)).setDuration(420L).setInterpolator(q53Var).withEndAction(new zk9(this, (byte) 2)).start();
            this.w0.setVisibility(0);
            this.w0.animate().alpha(this.L0 == 2 ? 1.0f : 0.0f).scaleX(this.L0 == 2 ? 1.0f : 0.8f).scaleY(this.L0 == 2 ? 1.0f : 0.8f).setDuration(420L).setInterpolator(q53Var).withEndAction(new zk9(this, (byte) 3)).start();
            return;
        }
        linearLayout.setVisibility(i == 0 ? 0 : 8);
        this.b0.setAlpha(i == 0 ? 1.0f : 0.0f);
        this.b0.setScaleX(i == 0 ? 1.0f : 0.8f);
        this.b0.setScaleY(i == 0 ? 1.0f : 0.8f);
        this.b0.setTranslationY(i == 0 ? 0.0f : gl.M(30.0f));
        this.i0.setVisibility(i == 1 ? 0 : 8);
        this.i0.setAlpha(i == 1 ? 1.0f : 0.0f);
        this.i0.setScaleX(i == 1 ? 1.0f : 0.8f);
        this.i0.setScaleY(i == 1 ? 1.0f : 0.8f);
        this.i0.setTranslationY(i == 1 ? 0.0f : gl.M(30.0f));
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
        erb textSelectionHelper = this.Q.getTextSelectionHelper();
        ArrayList arrayList = this.m0;
        if (arrayList.isEmpty() || textSelectionHelper == null || !textSelectionHelper.w()) {
            return;
        }
        ml9 ml9Var = this.v0;
        boolean z3 = false;
        if (ml9Var != null) {
            hn9 hn9Var = this.Q;
            int[] J4 = hn9Var.J4();
            ml9Var.setSelected(J4 != null && hn9Var.J3(J4[0], J4[1]));
        }
        boolean N3 = this.Q.N3();
        hn9 hn9Var2 = this.Q;
        if (N3) {
            erb textSelectionHelper2 = hn9Var2.getTextSelectionHelper();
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
                ml9 ml9Var2 = (ml9) obj;
                ml9Var2.setSelected(this.Q.M3(((Integer) ml9Var2.getTag()).intValue(), i, i2, i4, i3, i5));
            }
            boolean z4 = i2 == i3;
            wk9 W4 = z4 ? this.Q.W4(i, i2) : null;
            int max3 = Math.max(0, Math.min(i4, i5));
            int max4 = W4 == null ? 0 : Math.max(0, Math.min(Math.max(i4, i5), W4.length()));
            ml9 ml9Var3 = this.r0;
            if (ml9Var3 != null) {
                ml9Var3.setSelected(W4 != null && max3 < max4 && fr9.h(W4.getText(), max3, max4));
            }
            ml9 ml9Var4 = this.t0;
            if (ml9Var4 != null) {
                if (W4 != null && max3 < max4 && fr9.g(W4.getText(), max3, max4)) {
                    z3 = true;
                }
                ml9Var4.setSelected(z3);
            }
            w0(true);
            x0(z4, this.Q.m2());
            return;
        }
        if (hn9Var2.y3()) {
            erb textSelectionHelper3 = this.Q.getTextSelectionHelper();
            wk9 u2 = this.Q.u2(textSelectionHelper3.p0);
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
                ml9 ml9Var5 = (ml9) obj2;
                ml9Var5.setSelected((u2 == null || max >= max2 || (u2.c(max, max2) & ((Integer) ml9Var5.getTag()).intValue()) == 0) ? false : true);
            }
            ml9 ml9Var6 = this.r0;
            if (ml9Var6 != null) {
                ml9Var6.setSelected(u2 != null && max < max2 && fr9.h(u2.getText(), max, max2));
            }
            ml9 ml9Var7 = this.t0;
            if (ml9Var7 != null) {
                if (u2 != null && max < max2 && fr9.g(u2.getText(), max, max2)) {
                    z3 = true;
                }
                ml9Var7.setSelected(z3);
            }
            w0(true);
            x0(true, this.Q.m2());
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
            ml9 ml9Var8 = (ml9) arrayList.get(i14);
            ml9Var8.setSelected(z5 && this.Q.L3(((Integer) ml9Var8.getTag()).intValue(), i10, i12, i11, i13));
            i14 = i15;
        }
        w0(!this.Q.K3());
        ml9 ml9Var9 = this.r0;
        if (ml9Var9 != null) {
            if (z5) {
                Editable P4 = this.Q.P4(i10, i12, i11, i13);
                if (P4 == null ? false : fr9.h(P4, Math.max(0, Math.min(i12, i13)), Math.max(i12, i13))) {
                    z2 = true;
                    ml9Var9.setSelected(z2);
                }
            }
            z2 = false;
            ml9Var9.setSelected(z2);
        }
        ml9 ml9Var10 = this.t0;
        if (ml9Var10 != null) {
            if (z5) {
                Editable P42 = this.Q.P4(i10, i12, i11, i13);
                if (P42 == null ? false : fr9.g(P42, Math.max(0, Math.min(i12, i13)), Math.max(i12, i13))) {
                    z = true;
                    ml9Var10.setSelected(z);
                }
            }
            z = false;
            ml9Var10.setSelected(z);
        }
        if (z5 && i10 == i11) {
            z3 = true;
        }
        x0(z3, this.Q.m2());
    }

    public final void D0() {
        boolean s2 = this.Q.s2();
        ul9 ul9Var = this.Q.R3;
        boolean z = (ul9Var == null || ul9Var.c.isEmpty()) ? false : true;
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

    public final void E0() {
        int i = 0;
        boolean z = (fg7.s1(this.currentAccount).D4() || bgc.h(this.currentAccount).p()) ? false : true;
        ArrayList arrayList = this.O;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ml9) obj).setPremiumLocked(z);
        }
    }

    public final void F0() {
        if (this.z0 == null) {
            return;
        }
        boolean O3 = this.Q.O3();
        this.z0.setEnabled(O3);
        yo8.s(this.z0.animate(), O3 ? 1.0f : 0.5f, 150L);
    }

    public final ml9 Y(int i, int i2, boolean z) {
        ml9 ml9Var = new ml9(i, getResourceProvider(), this.f0.getContext());
        if (z) {
            ml9Var.d();
            this.O.add(ml9Var);
        }
        ml9Var.setTag(Integer.valueOf(i2));
        ml9Var.setContentDescription(c0(i2));
        this.g0.add(ml9Var);
        LinearLayout linearLayout = this.f0;
        linearLayout.addView(ml9Var, uxe.t(38, 38, 16, linearLayout.getChildCount() == 0 ? 0 : 2, 0, 0, 0));
        return ml9Var;
    }

    public final void Z(Context context, int i, int i2, boolean z) {
        ml9 ml9Var = new ml9(i, getResourceProvider(), context);
        if (z) {
            ml9Var.d();
            this.O.add(ml9Var);
        }
        ml9Var.setTag(Integer.valueOf(i2));
        ml9Var.setContentDescription(e0(i2));
        ml9Var.setOnClickListener(new w0(this, i2, (byte) 22));
        this.m0.add(ml9Var);
        LinearLayout linearLayout = this.j0;
        linearLayout.addView(ml9Var, uxe.t(38, 38, 16, linearLayout.getChildCount() > 0 ? 2 : 0, 0, 0, 0));
    }

    public final void a0(boolean z) {
        ValueAnimator valueAnimator = this.Q0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.Q0 = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.R0, z ? 1.0f : 0.0f);
        this.Q0 = ofFloat;
        ofFloat.addUpdateListener(new bl9(this, (byte) 1));
        this.Q0.setInterpolator(q53.h);
        this.Q0.setDuration(250L);
        this.Q0.start();
    }

    public final void b0() {
        FrameLayout.LayoutParams layoutParams;
        x34 x34Var = this.B0;
        if (x34Var == null || (layoutParams = (FrameLayout.LayoutParams) x34Var.getLayoutParams()) == null) {
            return;
        }
        int round = Math.round((((this.P == null ? f0() : Math.max(f0(), ((r2.getMeasuredHeight() - this.P.getPaddingTop()) - gl.M(240.0f)) - this.U0)) - r1) * this.R0) + f0());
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
        this.P = new kl9(this, context);
        byte b = 1;
        setHasOwnBackground(true);
        this.P.setFocusable(true);
        this.P.setFocusableInTouchMode(true);
        if (Build.VERSION.SDK_INT >= 26) {
            this.P.setDefaultFocusHighlightEnabled(false);
        }
        this.F0 = fg7.d1().getInt("kbd_height", gl.M(200.0f));
        this.G0 = fg7.d1().getInt("kbd_height_land3", gl.M(200.0f));
        dl9 dl9Var = new dl9();
        this.I0 = dl9Var;
        this.P.r.add(dl9Var);
        byte b2 = 4;
        hn9 hn9Var = new hn9(context, this.currentAccount, getResourceProvider(), new ac9(this, b2));
        this.Q = hn9Var;
        hn9Var.setFileRefParentObject(this.r);
        this.P.addView(this.Q, uxe.e(-1, -1, nr7.D1));
        this.P.addView(this.Q.getOverlayView(), uxe.c(-1.0f, -1));
        TL_iv.RichMessage richMessage = this.b;
        if (richMessage != null) {
            hn9 hn9Var2 = this.Q;
            ArrayList arrayList2 = hn9Var2.t3;
            hn9Var2.s3 = richMessage;
            hn9.Y2(arrayList2, richMessage.blocks, hn9Var2.u3);
            hn9Var2.Y3();
            for (int i = 0; i < arrayList2.size(); i++) {
                hn9Var2.C4((xk0) arrayList2.get(i));
            }
            hn9Var2.g3.O(false);
        } else {
            String str = this.f;
            if (str != null) {
                hn9 hn9Var3 = this.Q;
                CharSequence charSequence = this.h;
                CharSequence charSequence2 = this.n;
                HashMap hashMap = hn9Var3.u3;
                ArrayList arrayList3 = hn9Var3.t3;
                if (!TextUtils.isEmpty(charSequence)) {
                    hn9.Y2(arrayList3, mo9.b(charSequence), hashMap);
                }
                arrayList3.addAll(hn9Var3.D4(on9.z(str, hashMap)));
                if (!TextUtils.isEmpty(charSequence2)) {
                    hn9.Y2(arrayList3, mo9.b(charSequence2), hashMap);
                }
                hn9Var3.Y3();
                hn9Var3.g3.O(false);
            } else {
                Editable editable = this.a;
                if (editable != null) {
                    this.Q.setInitialText(editable);
                }
            }
        }
        ul9 ul9Var = this.Q.R3;
        if (ul9Var != null) {
            ul9Var.j();
        }
        View view = new View(context);
        this.R = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i2 = ctb.d6;
        view.setBackground(new GradientDrawable(orientation, new int[]{getThemedColor(i2), ctb.p1(0.0f, getThemedColor(i2))}));
        this.P.addView(this.R, uxe.e(-1, 68, 55));
        View view2 = new View(context);
        this.S = view2;
        view2.setBackground(new GradientDrawable(orientation, new int[]{ctb.p1(0.0f, getThemedColor(i2)), getThemedColor(i2)}));
        this.P.addView(this.S, uxe.e(-1, 68, 87));
        FrameLayout frameLayout = new FrameLayout(context);
        this.T = frameLayout;
        frameLayout.setClipChildren(false);
        this.T.setClipToPadding(false);
        this.P.addView(this.T, uxe.e(-1, 68, 55));
        ImageView imageView = new ImageView(context);
        this.U = imageView;
        imageView.setImageResource(R.drawable.ic_ab_back);
        ImageView imageView2 = this.U;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        ImageView imageView3 = this.U;
        int themedColor = getThemedColor(i2);
        int themedColor2 = getThemedColor(i2);
        int i3 = ctb.i6;
        imageView3.setBackground(new pl9(ctb.Z(themedColor, ctb.v(themedColor2, getThemedColor(i3)), gl.M(22.0f), gl.M(22.0f))));
        ImageView imageView4 = this.U;
        int i4 = ctb.G6;
        ysb resourceProvider = getResourceProvider();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        aub.s(imageView4, i4, resourceProvider, mode);
        f4f.a(this.U);
        this.U.setContentDescription(ve6.M0(2131754874, null));
        this.U.setOnClickListener(new yk9(this, (byte) 2));
        this.T.addView(this.U, uxe.d(44, 44.0f, 51, 8.0f, 8.0f, 8.0f, 8.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.V = linearLayout;
        linearLayout.setOrientation(0);
        this.V.setBackground(new pl9(ctb.b0(gl.M(22.0f), getThemedColor(i2))));
        this.T.addView(this.V, uxe.d(82, 44.0f, 53, 8.0f, 8.0f, 8.0f, 8.0f));
        ImageView imageView5 = new ImageView(context);
        this.W = imageView5;
        imageView5.setImageResource(R.drawable.iv_undo);
        this.W.setScaleType(scaleType);
        aub.R(this.W, ctb.f0(getThemedColor(i3), 1, -1), null, aub.M(i3), getResourceProvider());
        aub.s(this.W, i4, getResourceProvider(), mode);
        f4f.a(this.W);
        this.W.setContentDescription(ve6.M0(2131743534, null));
        this.W.setOnClickListener(new yk9(this, (byte) 3));
        this.V.addView(this.W, uxe.r(41, 41, 16));
        ImageView imageView6 = new ImageView(context);
        this.X = imageView6;
        imageView6.setImageResource(R.drawable.iv_redo);
        this.X.setScaleType(scaleType);
        aub.R(this.X, ctb.f0(getThemedColor(i3), 1, -1), null, aub.M(i3), getResourceProvider());
        aub.s(this.X, i4, getResourceProvider(), mode);
        f4f.a(this.X);
        this.X.setContentDescription(ve6.M0(2131746061, null));
        this.X.setOnClickListener(new yk9(this, b2));
        this.V.addView(this.X, uxe.r(41, 41, 16));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.Z = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.Z.setClipToPadding(false);
        this.P.addView(this.Z, uxe.e(-1, nr7.p2, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.a0 = frameLayout3;
        frameLayout3.setClipChildren(false);
        this.a0.setClipToPadding(false);
        this.Z.addView(this.a0, uxe.e(-1, nr7.p2, 87));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.b0 = linearLayout2;
        linearLayout2.setClipToPadding(false);
        this.b0.setClipChildren(false);
        this.b0.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        this.a0.addView(this.b0, uxe.e(-1, 60, 87));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.Y = frameLayout4;
        this.a0.addView(frameLayout4, uxe.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 60.0f));
        ImageView imageView7 = new ImageView(context);
        this.d0 = imageView7;
        imageView7.setImageDrawable(new gc(context));
        this.d0.setScaleType(scaleType);
        aub.s(this.d0, i4, getResourceProvider(), mode);
        this.d0.setBackground(new pl9(ctb.Z(getThemedColor(i2), ctb.v(getThemedColor(i2), getThemedColor(i3)), gl.M(22.0f), gl.M(22.0f))));
        this.b0.addView(this.d0, uxe.q(44, 44, 0.0f, 19, 0, 0, 8, 0));
        f4f.a(this.d0);
        this.d0.setContentDescription(ve6.M0(2131755003, null));
        this.d0.setOnClickListener(new yk9(this, (byte) 5));
        FrameLayout frameLayout5 = new FrameLayout(context);
        frameLayout5.setClipToPadding(false);
        frameLayout5.setClipChildren(false);
        FrameLayout frameLayout6 = new FrameLayout(context);
        frameLayout6.setBackground(new pl9(ctb.b0(gl.M(22.0f), getThemedColor(i2))));
        frameLayout5.addView(frameLayout6, uxe.e(-2, 44, 81));
        gb4 gb4Var = new gb4(context, (byte) 1);
        this.e0 = gb4Var;
        gb4Var.setClipToOutline(true);
        this.e0.setOutlineProvider(new xi((byte) 13));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.f0 = linearLayout3;
        linearLayout3.setPadding(gl.M(2.0f), 0, gl.M(2.0f), 0);
        this.f0.setOrientation(0);
        this.e0.addView(this.f0);
        frameLayout6.addView(this.e0, uxe.c(-1.0f, -1));
        wz1 wz1Var = new wz1(context, 24);
        this.c0 = wz1Var;
        wz1Var.setPadding(gl.M(7.0f), gl.M(7.0f), gl.M(7.0f), gl.M(7.0f));
        aub.s(this.c0, i4, getResourceProvider(), mode);
        aub.R(this.c0, ctb.Z(getThemedColor(i2), getThemedColor(i3), gl.M(20.0f), gl.M(20.0f)), aub.M(i2), aub.M(i3), getResourceProvider());
        this.c0.j(uz1.e, false);
        this.f0.addView(this.c0, uxe.r(38, 38, 16));
        f4f.a(this.c0);
        this.c0.setContentDescription(ve6.M0(2131754880, null));
        byte b3 = 6;
        this.c0.setOnClickListener(new yk9(this, b3));
        Y(R.drawable.iv_text, 1, false).setOnClickListener(new e29(this, context, b3));
        Y(R.drawable.iv_lists, 2, true).setOnClickListener(new yk9(this, (byte) 7));
        Y(R.drawable.iv_table, 4, true).setOnClickListener(new yk9(this, (byte) 8));
        Y(R.drawable.iv_math, 7, true).setOnClickListener(new yk9(this, (byte) 9));
        ImageView imageView8 = new ImageView(context);
        this.h0 = imageView8;
        imageView8.setImageResource(R.drawable.outline_poll_attach_24);
        this.h0.setScaleType(scaleType);
        aub.s(this.h0, i4, getResourceProvider(), mode);
        aub.R(this.h0, ctb.Z(getThemedColor(i2), getThemedColor(i3), gl.M(20.0f), gl.M(20.0f)), aub.M(i2), aub.M(i3), getResourceProvider());
        this.f0.addView(this.h0, uxe.t(38, 38, 16, 2, 0, 0, 0));
        f4f.a(this.h0);
        this.h0.setContentDescription(ve6.M0(2131754917, null));
        this.h0.setOnClickListener(new yk9(this, (byte) 11));
        this.b0.addView(frameLayout5, uxe.l(1.0f, 0, 44));
        qtb qtbVar = new qtb((byte) 13, context, this);
        this.i0 = qtbVar;
        qtbVar.setOrientation(0);
        this.i0.setClipToPadding(false);
        this.i0.setClipChildren(false);
        this.i0.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        this.Z.addView(this.i0, uxe.e(-2, 60, 81));
        FrameLayout frameLayout7 = new FrameLayout(context);
        this.w0 = frameLayout7;
        frameLayout7.setClipChildren(false);
        this.w0.setClipToPadding(false);
        this.w0.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        this.Z.addView(this.w0, uxe.e(80, 60, 81));
        u69 u69Var = new u69(context);
        this.x0 = u69Var;
        u69Var.f(R.raw.group_pip_delete_icon, gl.M(16.0f), gl.M(16.0f), null);
        r69 animatedDrawable = this.x0.getAnimatedDrawable();
        if (animatedDrawable != null) {
            animatedDrawable.h = true;
            animatedDrawable.F(0);
            animatedDrawable.K(0);
        }
        this.x0.setScaleType(scaleType);
        aub.s(this.x0, i4, getResourceProvider(), mode);
        this.x0.setBackground(new pl9(ctb.b0(gl.M(22.0f), getThemedColor(i2))));
        this.w0.addView(this.x0, uxe.e(-1, -1, nr7.D1));
        FrameLayout frameLayout8 = new FrameLayout(context);
        frameLayout8.setBackground(new pl9(ctb.b0(gl.M(22.0f), getThemedColor(i2))));
        this.i0.addView(frameLayout8, uxe.c(44.0f, -2));
        ll9 ll9Var = new ll9(this, context);
        this.k0 = ll9Var;
        ll9Var.setHorizontalScrollBarEnabled(false);
        this.k0.setClipToOutline(true);
        byte b4 = 14;
        this.k0.setOutlineProvider(new xi(b4));
        frameLayout8.addView(this.k0, uxe.c(-1.0f, -1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.j0 = linearLayout4;
        linearLayout4.setOrientation(0);
        this.j0.setPadding(gl.M(2.0f), 0, gl.M(2.0f), 0);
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
        ml9 ml9Var = new ml9(R.drawable.iv_quote, getResourceProvider(), context);
        this.v0 = ml9Var;
        ml9Var.setContentDescription(ve6.M0(2131746159, null));
        this.v0.setOnClickListener(new yk9(this, (byte) 12));
        LinearLayout linearLayout5 = this.j0;
        linearLayout5.addView(this.v0, uxe.t(38, 38, 16, linearLayout5.getChildCount() > 0 ? 2 : 0, 0, 0, 0));
        ml9 ml9Var2 = new ml9(R.drawable.iv_button, getResourceProvider(), context);
        this.s0 = ml9Var2;
        ml9Var2.setContentDescription(ve6.M0(2131745730, null));
        this.s0.setOnClickListener(new yk9(this, (byte) 13));
        LinearLayout linearLayout6 = this.j0;
        linearLayout6.addView(this.s0, uxe.t(38, 38, 16, linearLayout6.getChildCount() > 0 ? 2 : 0, 0, 0, 0));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.o0 = linearLayout7;
        linearLayout7.setOrientation(0);
        this.o0.setPadding(gl.M(2.0f), 0, gl.M(2.0f), 0);
        this.o0.setBackground(new pl9(ctb.b0(gl.M(22.0f), getThemedColor(i2))));
        this.i0.addView(this.o0, uxe.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        ml9 ml9Var3 = new ml9(R.drawable.media_link_24, getResourceProvider(), context);
        this.r0 = ml9Var3;
        ml9Var3.setContentDescription(ve6.M0(2131751701, null));
        this.r0.setOnClickListener(new yk9(this, b4));
        this.o0.addView(this.r0, uxe.r(38, 38, 16));
        ml9 ml9Var4 = new ml9(R.drawable.msg_calendar2, getResourceProvider(), context);
        this.t0 = ml9Var4;
        ml9Var4.setContentDescription(ve6.M0(2131754857, null));
        this.t0.setOnClickListener(new yk9(this, (byte) 15));
        this.o0.addView(this.t0, uxe.r(38, 38, 16));
        LinearLayout linearLayout8 = new LinearLayout(context);
        this.p0 = linearLayout8;
        linearLayout8.setOrientation(0);
        this.p0.setPadding(gl.M(2.0f), 0, gl.M(2.0f), 0);
        this.p0.setBackground(new pl9(ctb.b0(gl.M(22.0f), getThemedColor(i2))));
        this.i0.addView(this.p0, uxe.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        ml9 ml9Var5 = new ml9(R.drawable.iv_math, getResourceProvider(), context);
        this.u0 = ml9Var5;
        ml9Var5.d();
        arrayList.add(this.u0);
        this.u0.setContentDescription(ve6.M0(2131754859, null));
        this.u0.setOnClickListener(new yk9(this, (byte) 16));
        this.p0.addView(this.u0, uxe.r(38, 38, 16));
        LinearLayout linearLayout9 = new LinearLayout(context);
        this.n0 = linearLayout9;
        linearLayout9.setOrientation(0);
        this.n0.setPadding(gl.M(2.0f), 0, gl.M(2.0f), 0);
        this.n0.setBackground(new pl9(ctb.b0(gl.M(22.0f), getThemedColor(i2))));
        this.i0.addView(this.n0, 0, uxe.d(-2, 44.0f, 80, 0.0f, 0.0f, 8.0f, 0.0f));
        ml9 ml9Var6 = new ml9(0, getResourceProvider(), context);
        this.q0 = ml9Var6;
        ml9Var6.setImageDrawable(new gc(context));
        this.q0.setContentDescription(ve6.M0(2131755003, null));
        this.q0.setOnClickListener(new yk9(this, (byte) 0));
        this.n0.addView(this.q0, uxe.r(38, 38, 16));
        ij3 ij3Var = new ij3(this, context, this.r != null ? R.drawable.input_done : h0() ? R.drawable.input_schedule : R.drawable.send_plane_24, getResourceProvider());
        this.z0 = ij3Var;
        ij3Var.setBackground(new pl9(ctb.b0(gl.M(22.0f), getThemedColor(ctb.Pe))));
        f4f.a(this.z0);
        this.b0.addView(this.z0, uxe.q(44, 44, 0.0f, 5, 8, 0, 0, 0));
        this.z0.setContentDescription(ve6.M0(2131745360, null));
        this.z0.setOnClickListener(new yk9(this, b));
        this.z0.setOnLongClickListener(new xs(this, (byte) 13));
        ij3 ij3Var2 = this.z0;
        if (ij3Var2 != null) {
            ij3Var2.setLocked(i0());
        }
        this.P.setPadding(0, gl.m, 0, 0);
        d0();
        B0(0, false);
        D0();
        this.P.getViewTreeObserver().addOnGlobalFocusChangeListener(new q82(this, (byte) 2));
        E0();
        if (this.e) {
            this.Q.E2();
            this.e = false;
        }
        kl9 kl9Var = this.P;
        this.fragmentView = kl9Var;
        return kl9Var;
    }

    public final void d0() {
        FrameLayout.LayoutParams layoutParams;
        x34 x34Var = this.B0;
        if (x34Var != null && (layoutParams = (FrameLayout.LayoutParams) x34Var.getLayoutParams()) != null) {
            int i = layoutParams.bottomMargin;
            int i2 = this.U0;
            if (i != i2) {
                layoutParams.bottomMargin = i2;
                this.B0.setLayoutParams(layoutParams);
            }
        }
        b0();
        int max = Math.max(Math.max(this.E0, this.U0), this.V0);
        this.Q.setPadding(0, gl.M(60.0f), 0, gl.M(110.0f) + max);
        hn9 hn9Var = this.Q;
        int i3 = this.U0;
        int i4 = this.V0;
        int i5 = this.E0;
        hn9Var.W3 = i3;
        hn9Var.X3 = i4;
        hn9Var.Y3 = i5;
        this.Z.setTranslationY(-max);
        this.S.setTranslationY(r0 + this.U0);
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == nr7.i5) {
            ij3 ij3Var = this.z0;
            if (ij3Var != null) {
                ij3Var.setLocked(i0());
            }
            E0();
        }
    }

    public final int f0() {
        Point point = gl.q;
        int i = point.x > point.y ? this.G0 : this.F0;
        return i <= 0 ? gl.M(200.0f) : i;
    }

    public final void g0(boolean z) {
        if (this.D0) {
            this.D0 = false;
            x34 x34Var = this.B0;
            if (x34Var != null) {
                x34Var.r(false);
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
        x34 x34Var2 = this.B0;
        if (x34Var2 != null) {
            x34Var2.setTranslationY(0.0f);
            this.B0.setVisibility(8);
        }
        if (this.C0 || this.E0 != 0) {
            this.C0 = false;
            this.E0 = 0;
            d0();
        }
        wz1 wz1Var = this.c0;
        if (wz1Var != null) {
            wz1Var.j(uz1.e, z);
        }
    }

    public final boolean h0() {
        ov1 ov1Var;
        return this.r == null && (ov1Var = this.K) != null && ov1Var.V7();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean hideKeyboardOnShow() {
        return false;
    }

    public final boolean i0() {
        if (fg7.s1(this.currentAccount).D4() || bgc.h(this.currentAccount).p()) {
            return false;
        }
        hn9 hn9Var = this.Q;
        return mo9.d(hn9Var.t3, hn9Var.u3);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        hn9 hn9Var = this.Q;
        if (hn9Var == null || !hn9Var.v3.w()) {
            return super.isSwipeBackEnabled(motionEvent);
        }
        return false;
    }

    public final void j0(Context context, View view) {
        ix5 ix5Var = this.y0;
        if (ix5Var != null) {
            ix5Var.v();
            this.y0 = null;
        }
        final byte b = 0;
        final byte b2 = 1;
        boolean z = (fg7.s1(this.currentAccount).D4() || bgc.h(this.currentAccount).p()) ? false : true;
        final xk0 S2 = this.Q.S2();
        final ix5 L = ix5.L(this, view);
        L.b0 = true;
        ix5 M = L.M();
        byte b3 = 10;
        M.b(R.drawable.ic_ab_back, ve6.M0(2131753741, null), new jo1(L, b3), false);
        M.k();
        M.i(S2 != null && (S2.b instanceof TL_iv.pageBlockHeading1), R.drawable.iv_h1, null, ve6.M0(2131754015, null), new Runnable(this) { // from class: cl9
            public final /* synthetic */ ql9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b4 = b;
                ix5 ix5Var2 = L;
                xk0 xk0Var = S2;
                ql9 ql9Var = this.b;
                switch (b4) {
                    case 0:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading1());
                        ix5Var2.v();
                        break;
                    case 1:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading2());
                        ix5Var2.v();
                        break;
                    case 2:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading3());
                        ix5Var2.v();
                        break;
                    case 3:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading4());
                        ix5Var2.v();
                        break;
                    case 4:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading5());
                        ix5Var2.v();
                        break;
                    default:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading6());
                        ix5Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(gl.o1("fonts/mw_bold.ttf"));
        final byte b4 = 2;
        M.B().a.setTextSize(1, vja.S0 + 2);
        M.i(S2 != null && (S2.b instanceof TL_iv.pageBlockHeading2), R.drawable.iv_h2, null, ve6.M0(2131754014, null), new Runnable(this) { // from class: cl9
            public final /* synthetic */ ql9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b2;
                ix5 ix5Var2 = L;
                xk0 xk0Var = S2;
                ql9 ql9Var = this.b;
                switch (b42) {
                    case 0:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading1());
                        ix5Var2.v();
                        break;
                    case 1:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading2());
                        ix5Var2.v();
                        break;
                    case 2:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading3());
                        ix5Var2.v();
                        break;
                    case 3:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading4());
                        ix5Var2.v();
                        break;
                    case 4:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading5());
                        ix5Var2.v();
                        break;
                    default:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading6());
                        ix5Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(gl.o1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, vja.S0 + 1);
        M.i(S2 != null && (S2.b instanceof TL_iv.pageBlockHeading3), R.drawable.iv_h3, null, ve6.M0(2131754013, null), new Runnable(this) { // from class: cl9
            public final /* synthetic */ ql9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b4;
                ix5 ix5Var2 = L;
                xk0 xk0Var = S2;
                ql9 ql9Var = this.b;
                switch (b42) {
                    case 0:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading1());
                        ix5Var2.v();
                        break;
                    case 1:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading2());
                        ix5Var2.v();
                        break;
                    case 2:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading3());
                        ix5Var2.v();
                        break;
                    case 3:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading4());
                        ix5Var2.v();
                        break;
                    case 4:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading5());
                        ix5Var2.v();
                        break;
                    default:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading6());
                        ix5Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(gl.o1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, vja.S0);
        final byte b5 = 3;
        M.i(S2 != null && (S2.b instanceof TL_iv.pageBlockHeading4), R.drawable.iv_h4, null, ve6.M0(2131754012, null), new Runnable(this) { // from class: cl9
            public final /* synthetic */ ql9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b5;
                ix5 ix5Var2 = L;
                xk0 xk0Var = S2;
                ql9 ql9Var = this.b;
                switch (b42) {
                    case 0:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading1());
                        ix5Var2.v();
                        break;
                    case 1:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading2());
                        ix5Var2.v();
                        break;
                    case 2:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading3());
                        ix5Var2.v();
                        break;
                    case 3:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading4());
                        ix5Var2.v();
                        break;
                    case 4:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading5());
                        ix5Var2.v();
                        break;
                    default:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading6());
                        ix5Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(gl.o1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, vja.S0 - 1);
        final byte b6 = 4;
        M.i(S2 != null && (S2.b instanceof TL_iv.pageBlockHeading5), R.drawable.iv_h5, null, ve6.M0(2131754011, null), new Runnable(this) { // from class: cl9
            public final /* synthetic */ ql9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b6;
                ix5 ix5Var2 = L;
                xk0 xk0Var = S2;
                ql9 ql9Var = this.b;
                switch (b42) {
                    case 0:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading1());
                        ix5Var2.v();
                        break;
                    case 1:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading2());
                        ix5Var2.v();
                        break;
                    case 2:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading3());
                        ix5Var2.v();
                        break;
                    case 3:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading4());
                        ix5Var2.v();
                        break;
                    case 4:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading5());
                        ix5Var2.v();
                        break;
                    default:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading6());
                        ix5Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(gl.o1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, vja.S0 - 2);
        final byte b7 = 5;
        M.i(S2 != null && (S2.b instanceof TL_iv.pageBlockHeading6), R.drawable.iv_h6, null, ve6.M0(2131754010, null), new Runnable(this) { // from class: cl9
            public final /* synthetic */ ql9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b7;
                ix5 ix5Var2 = L;
                xk0 xk0Var = S2;
                ql9 ql9Var = this.b;
                switch (b42) {
                    case 0:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading1());
                        ix5Var2.v();
                        break;
                    case 1:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading2());
                        ix5Var2.v();
                        break;
                    case 2:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading3());
                        ix5Var2.v();
                        break;
                    case 3:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading4());
                        ix5Var2.v();
                        break;
                    case 4:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading5());
                        ix5Var2.v();
                        break;
                    default:
                        ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockHeading6());
                        ix5Var2.v();
                        break;
                }
            }
        });
        M.B().a.setTypeface(gl.o1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, vja.S0 - 3);
        boolean z2 = S2 != null && hn9.E3(S2.b);
        ol9 ol9Var = new ol9(context, R.drawable.iv_h);
        ol9Var.a(z);
        int i = ctb.G8;
        ol9Var.d = i;
        L.i(z2, 0, ol9Var, ve6.M0(2131754016, null), new m10(L, M, b3));
        L.B().a.setTypeface(gl.o());
        L.B().setPadding(gl.M(ve6.a0 ? 18.0f : 9.0f), 0, gl.M(ve6.a0 ? 9.0f : 18.0f), 0);
        L.i(S2 != null && (S2.b instanceof TL_iv.pageBlockParagraph), R.drawable.iv_text2, null, ve6.M0(2131753973, null), new xk9(this, S2, b6));
        L.i(S2 != null && (S2.b instanceof TL_iv.pageBlockBlockquote), R.drawable.iv_quote, null, ve6.M0(2131753981, null), new xk9(this, S2, (byte) 5));
        boolean z3 = S2 != null && (S2.b instanceof TL_iv.pageBlockPullquote);
        ol9 ol9Var2 = new ol9(context, R.drawable.iv_pullquote);
        ol9Var2.a(z);
        ol9Var2.d = i;
        L.i(z3, 0, ol9Var2, ve6.M0(2131753982, null), new xk9(this, S2, b2));
        L.B().setPadding(gl.M(ve6.a0 ? 18.0f : 9.0f), 0, gl.M(ve6.a0 ? 9.0f : 18.0f), 0);
        L.i(S2 != null && (S2.b instanceof TL_iv.pageBlockPreformatted), R.drawable.iv_code, null, ve6.M0(2131754040, null), new xk9(this, S2, b4));
        boolean z4 = S2 != null && (S2.b instanceof TL_iv.pageBlockFooter);
        ol9 ol9Var3 = new ol9(context, R.drawable.iv_footer);
        ol9Var3.a(z);
        ol9Var3.d = i;
        L.i(z4, 0, ol9Var3, ve6.M0(2131754017, null), new xk9(this, S2, b5));
        L.B().setPadding(gl.M(ve6.a0 ? 18.0f : 9.0f), 0, gl.M(ve6.a0 ? 9.0f : 18.0f), 0);
        L.c0();
        this.y0 = L;
    }

    public final void k0() {
        vm9 vm9Var = this.Q.v3;
        if (vm9Var != null && vm9Var.w()) {
            n0();
        } else {
            new qj9(this.currentAccount, getResourceProvider(), new vl7(this, (byte) 29), getParentActivity()).show();
        }
    }

    public final void l0(a87 a87Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, long j, a87 a87Var2, a87 a87Var3, dv1 dv1Var, boolean z, int i, int i2, x9a x9aVar, long j2) {
        int i3 = this.currentAccount;
        if (a87Var == null) {
            nca.Q(k5.a(i3), arrayList, arrayList2, arrayList3, arrayList4, j, a87Var2, a87Var3, dv1Var, z, i, i2, x9aVar, 0L, j2, 0L);
            return;
        }
        k5 a = k5.a(i3);
        ov1 ov1Var = this.K;
        aq3 aq3Var = nca.J;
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
            nca.j(pageBlock2, identityHashMap);
        }
        nca.B(a.a).u(a87Var, richMessage, arrayList4, ov1Var, false);
    }

    public final /* synthetic */ void m0() {
        if (bgc.h(this.currentAccount).p()) {
            return;
        }
        showDialog(new np8((e) this, 43, true));
    }

    public final void n0() {
        ym9 i2 = this.Q.i2();
        if (i2 != null) {
            TL_iv.RichMessage a = i2.a();
            if (a.blocks.isEmpty()) {
                return;
            }
            b1 b1Var = new b1(getParentActivity(), getResourceProvider());
            b1Var.j1(a);
            b1Var.b2 = new wf2(i2, (byte) 20);
            b1Var.show();
        }
    }

    public final boolean o0(View view) {
        ov1 ov1Var = this.K;
        if (ov1Var != null && this.r == null && !ov1Var.V7() && this.Q.m3() && !this.Q.o3()) {
            if (!this.Q.O3()) {
                F0();
                return false;
            }
            ArrayList<TL_iv.PageBlock> b3 = this.Q.b3();
            if (!b3.isEmpty()) {
                aa7 aa7Var = this.P0;
                if (aa7Var != null) {
                    aa7Var.f(false);
                    this.P0 = null;
                }
                aa7 aa7Var2 = new aa7(getParentActivity(), getResourceProvider());
                this.P0 = aa7Var2;
                byte b = 5;
                aa7Var2.setOnDismissListener(new se8(this, b));
                long a = this.K.a();
                a87 a87Var = this.K.F5;
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.id = 0;
                tL_message.out = true;
                tL_message.peer_id = fg7.s1(this.currentAccount).y1(a);
                tL_message.from_id = fg7.s1(this.currentAccount).y1(bgc.h(this.currentAccount).e());
                tL_message.flags2 |= TLObject.FLAG_13;
                TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
                tL_message.rich_message = richMessage;
                richMessage.blocks = b3;
                richMessage.photos = this.Q.D2();
                tL_message.rich_message.documents = this.Q.A2();
                if (a87Var != null && !a87Var.p) {
                    TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                    tL_messageReplyHeader.flags |= 16;
                    tL_messageReplyHeader.reply_to_msg_id = a87Var.e1();
                    tL_message.reply_to = tL_messageReplyHeader;
                }
                a87 a87Var2 = new a87(this.currentAccount, tL_message, false, false);
                if (a87Var != null && !a87Var.p) {
                    a87Var2.C = a87Var;
                }
                a87Var2.B0 = true;
                a87Var2.W2 = Boolean.TRUE;
                a87Var2.n0(null);
                a87Var2.w1 = true;
                this.P0.r(of4.u(a87Var2));
                this.z0.setScaleX(1.0f);
                this.z0.setScaleY(1.0f);
                pz1 s = this.P0.s(this.z0, true, new yk9(this, (byte) 10));
                if (s != null) {
                    s.setBackground(new pl9(ctb.b0(gl.M(22.0f), getThemedColor(ctb.Fi))));
                    aa7 aa7Var3 = this.P0;
                    int M = gl.M(44.0f);
                    aa7Var3.p0 = true;
                    aa7Var3.Y = M;
                }
                ix5 K = ix5.K(this, this.z0);
                boolean D = ogc.D(this.K.i());
                if (this.K.L4()) {
                    K.b(R.drawable.msg_calendar2, ve6.M0(D ? 2131745234 : 2131745579, null), new ht((Object) this, a, (byte) 28), false);
                    if (!D && a > 0) {
                        K.b(R.drawable.msg_online, ve6.M0(2131745306, null), new zk9(this, b), false);
                    }
                }
                if (!D) {
                    K.b(R.drawable.input_notify_off, ve6.M0(2131745303, null), new zk9(this, (byte) 6), false);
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
                hn9 hn9Var = this.Q;
                Uri data = intent.getData();
                if (data == null) {
                    hn9Var.getClass();
                    return;
                } else {
                    if (hn9Var.getContext() != null) {
                        Utilities.e.c(new f49(hn9Var, data, (byte) 24));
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
                x34 x34Var = this.B0;
                if (x34Var != null) {
                    x34Var.r(false);
                    this.B0.z();
                }
                a0(false);
                return false;
            }
        } else {
            if (this.C0) {
                g0(true);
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
            r0();
            this.W0 = true;
        }
        if (gl.P1() || this.s == null || this.w == null) {
            return super.onCustomTransitionAnimation(z, runnable);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        bb2 bb2Var = this.s;
        this.y = bb2Var.r;
        byte b = 0;
        bb2Var.e = false;
        bb2Var.invalidate();
        this.w.setAlpha(0.0f);
        this.w.p2.setVisibility(4);
        z0();
        float f = z ? 0.0f : 1.0f;
        this.J = f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
        this.F = true;
        this.P.invalidate();
        ofFloat.addUpdateListener(new bl9(this, b));
        ofFloat.addListener(new ji8((Object) this, (Object) runnable, (byte) 9));
        FrameLayout frameLayout = this.T;
        if (z) {
            Property property = View.ALPHA;
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property, 0.0f, 1.0f);
            FrameLayout frameLayout2 = this.T;
            Property property2 = View.TRANSLATION_Y;
            animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(frameLayout2, (Property<FrameLayout, Float>) property2, -gl.M(16.0f), 0.0f), ObjectAnimator.ofFloat(this.a0, (Property<FrameLayout, Float>) property, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.a0, (Property<FrameLayout, Float>) property2, gl.M(16.0f), 0.0f), ObjectAnimator.ofFloat(this.Q, (Property<hn9, Float>) property, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.R, (Property<View, Float>) property, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.S, (Property<View, Float>) property, 0.0f, 1.0f));
        } else {
            Property property3 = View.ALPHA;
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property3, 0.0f);
            FrameLayout frameLayout3 = this.T;
            Property property4 = View.TRANSLATION_Y;
            animatorSet.playTogether(ofFloat, ofFloat3, ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property4, -gl.M(16.0f)), ObjectAnimator.ofFloat(this.a0, (Property<FrameLayout, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.a0, (Property<FrameLayout, Float>) property4, gl.M(16.0f), 0.0f), ObjectAnimator.ofFloat(this.Q, (Property<hn9, Float>) property3, 1.0f, 0.0f), ObjectAnimator.ofFloat(this.R, (Property<View, Float>) property3, 1.0f, 0.0f), ObjectAnimator.ofFloat(this.S, (Property<View, Float>) property3, 1.0f, 0.0f));
        }
        animatorSet.setDuration(420L);
        animatorSet.setInterpolator(q53.h);
        this.P.post(new ys(animatorSet, (byte) 1));
        return animatorSet;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        nr7.f(this.currentAccount).b(this, nr7.i5);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        dl9 dl9Var;
        nr7.f(this.currentAccount).n(this, nr7.i5);
        if (!this.W0) {
            r0();
            this.W0 = true;
        }
        el9 el9Var = this.O0;
        if (el9Var != null) {
            this.O0 = null;
            gl.d3(el9Var);
        }
        aa7 aa7Var = this.P0;
        if (aa7Var != null) {
            aa7Var.g();
            this.P0 = null;
        }
        hn9 hn9Var = this.Q;
        if (hn9Var != null) {
            hn9Var.I2();
        }
        t2c t2cVar = this.A0;
        if (t2cVar != null) {
            t2cVar.a();
        }
        super.onFragmentDestroy();
        x34 x34Var = this.B0;
        if (x34Var != null) {
            x34Var.A();
        }
        kl9 kl9Var = this.P;
        if (kl9Var == null || (dl9Var = this.I0) == null) {
            return;
        }
        kl9Var.r.remove(dl9Var);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.U0 = i4;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.S.getLayoutParams();
        layoutParams.height = gl.M(68.0f) + this.U0;
        this.S.setLayoutParams(layoutParams);
        d0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final e8d onInsetsInternal(View view, e8d e8dVar) {
        ix5 ix5Var;
        lt5 f = e8dVar.a.f(3);
        int i = e8dVar.a.f(8).d;
        this.V0 = i;
        int i2 = i - f.d;
        boolean z = this.H0;
        boolean z2 = i2 > gl.M(20.0f);
        this.H0 = z2;
        if (z2 && i2 > gl.M(50.0f) && !gl.E && !gl.P1()) {
            Point point = gl.q;
            if (point.x > point.y) {
                this.G0 = i2;
                fg7.d1().edit().putInt("kbd_height_land3", this.G0).commit();
            } else {
                this.F0 = i2;
                fg7.d1().edit().putInt("kbd_height", this.F0).commit();
            }
        }
        if (this.H0 && !z && this.C0 && !this.D0) {
            g0(false);
        }
        if (!this.H0 && z && (ix5Var = this.y0) != null) {
            ix5Var.v();
            this.y0 = null;
        }
        onInsets(f.a, f.b, f.c, f.d);
        return e8d.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            int i = ctb.d6;
            int themedColor = getThemedColor(i);
            int i2 = ctb.i6;
            int themedColor2 = getThemedColor(i2);
            int i3 = ctb.Pe;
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
                view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{getThemedColor(i), ctb.p1(0.0f, getThemedColor(i))}));
            }
            View view2 = this.S;
            if (view2 != null) {
                view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{ctb.p1(0.0f, getThemedColor(i)), getThemedColor(i)}));
            }
            ImageView imageView = this.U;
            if (imageView != null) {
                imageView.setBackground(new pl9(ctb.Z(getThemedColor(i), ctb.v(getThemedColor(i), getThemedColor(i2)), gl.M(22.0f), gl.M(22.0f))));
            }
            LinearLayout linearLayout = this.V;
            if (linearLayout != null) {
                linearLayout.setBackground(new pl9(ctb.b0(gl.M(22.0f), getThemedColor(i))));
            }
            ImageView imageView2 = this.d0;
            if (imageView2 != null) {
                imageView2.setBackground(new pl9(ctb.Z(getThemedColor(i), ctb.v(getThemedColor(i), getThemedColor(i2)), gl.M(22.0f), gl.M(22.0f))));
            }
            u69 u69Var = this.x0;
            if (u69Var != null) {
                u69Var.setBackground(new pl9(ctb.b0(gl.M(22.0f), getThemedColor(i))));
            }
            LinearLayout linearLayout2 = this.o0;
            if (linearLayout2 != null) {
                linearLayout2.setBackground(new pl9(ctb.b0(gl.M(22.0f), getThemedColor(i))));
            }
            LinearLayout linearLayout3 = this.p0;
            if (linearLayout3 != null) {
                linearLayout3.setBackground(new pl9(ctb.b0(gl.M(22.0f), getThemedColor(i))));
            }
            LinearLayout linearLayout4 = this.n0;
            if (linearLayout4 != null) {
                linearLayout4.setBackground(new pl9(ctb.b0(gl.M(22.0f), getThemedColor(i))));
            }
            ij3 ij3Var = this.z0;
            if (ij3Var != null) {
                ij3Var.setBackground(new pl9(ctb.b0(gl.M(22.0f), getThemedColor(i3))));
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        hn9 hn9Var;
        int i;
        hn9 hn9Var2;
        super.onTransitionAnimationStart(z, z2);
        if (z && !z2 && (i = this.c) >= 0 && (hn9Var2 = this.Q) != null) {
            int i2 = this.d;
            this.d = -1;
            this.c = -1;
            if (hn9Var2.a2(i, i2)) {
                return;
            }
            hn9Var2.post(new em9(hn9Var2, i, i2, (byte) 0));
            return;
        }
        if (!z || z2) {
            return;
        }
        if ((this.b == null && this.f == null) || (hn9Var = this.Q) == null || hn9Var.c3()) {
            return;
        }
        hn9Var.post(new o82(hn9Var, (byte) 5));
    }

    public final void p0(int i, int i2) {
        hn9 hn9Var = this.Q;
        hn9Var.k4 = hn9Var.S2();
        j22 j22Var = new j22(getParentActivity(), this, false, false, true, getResourceProvider());
        j22Var.d3 = new hl9(this, j22Var);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = j22Var.p1;
        chatAttachAlertPhotoLayout.setIncludeVideosInGallery(true);
        chatAttachAlertPhotoLayout.getClass();
        ChatAttachAlertPhotoLayout.x0();
        j22Var.X0(1, true);
        j22Var.a0(i);
        j22Var.v4 = new gl9(this, j22Var);
        j22Var.Z0 = new gl9(this, j22Var);
        j22Var.Y0 = new il9(this, j22Var);
        j22Var.v0();
        if (i2 != 0) {
            j22Var.I0(i2);
        }
        j22Var.u(true, false);
        j22Var.show();
    }

    public final boolean r0() {
        Runnable runnable;
        if (this.K == null || this.r != null || !this.Q.s2()) {
            return false;
        }
        TL_iv.RichMessage k2 = this.N ? null : this.Q.k2();
        if (k2 == null && (runnable = this.M) != null) {
            runnable.run();
        }
        as1 as1Var = this.K.a0;
        if (k2 != null && !this.N) {
            hn9 hn9Var = this.Q;
            if (hn9Var.m3() && !mo9.d(hn9Var.t3, hn9Var.u3) && as1Var != null) {
                SpannableStringBuilder g = mo9.g(this.Q.t3);
                ov1 ov1Var = as1Var.E3;
                if (as1Var.F0 == null) {
                    return true;
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(g);
                zw3.m(spannableStringBuilder, as1Var.F0.getPaint().getFontMetricsInt(), false, null, 0);
                gm[] gmVarArr = (gm[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), gm.class);
                if (gmVarArr != null) {
                    for (gm gmVar : gmVarArr) {
                        gmVar.applyFontMetrics(as1Var.F0.getPaint().getFontMetricsInt(), vl.f());
                    }
                }
                h69.c(spannableStringBuilder);
                if (ov1Var != null) {
                    CharSequence[] charSequenceArr = {new SpannableStringBuilder(spannableStringBuilder)};
                    ov6.d0(as1Var.R).U1(ov1Var.a(), ov1Var.M5(ov1Var.F5), charSequenceArr[0], ov6.d0(as1Var.R).Y(charSequenceArr, true, false), null, null, null, 0L, false, false, null);
                }
                as1Var.setRichDraftPreview(null);
                if (as1Var.F0.getText() != null) {
                    as1Var.F0.getText().clear();
                }
                as1Var.setFieldText(spannableStringBuilder);
                return true;
            }
        }
        ov6 mediaDataController = getMediaDataController();
        long a = this.K.a();
        ov1 ov1Var2 = this.K;
        mediaDataController.U1(a, ov1Var2.M5(ov1Var2.F5), "", null, null, null, null, 0L, false, false, k2);
        TL_iv.RichMessage richMessage = k2;
        if (as1Var == null) {
            return true;
        }
        as1Var.setRichDraftPreview(richMessage);
        return true;
    }

    public final wk9 s0() {
        wk9 focusedEditTextOrNull = this.Q.getFocusedEditTextOrNull();
        if (focusedEditTextOrNull == null) {
            wk9 wk9Var = this.S0;
            return wk9Var != null ? wk9Var : this.Q.R2();
        }
        this.S0 = focusedEditTextOrNull;
        this.T0 = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
        return focusedEditTextOrNull;
    }

    public final int t0(wk9 wk9Var) {
        return (wk9Var != this.S0 || this.Q.getFocusedEditTextOrNull() == wk9Var) ? Math.max(0, wk9Var.getSelectionEnd()) : Math.min(this.T0, wk9Var.length());
    }

    public final void u0() {
        byte b = 0;
        if (!i0()) {
            if (h0()) {
                ij.I(getParentActivity(), this.K.a(), new wm8((Object) this, (byte) 8), getResourceProvider());
                return;
            } else {
                v0(0, 0, true);
                return;
            }
        }
        Activity parentActivity = getParentActivity();
        hn9 hn9Var = this.Q;
        Objects.requireNonNull(hn9Var);
        q0(getResourceProvider(), parentActivity, new o82(hn9Var, b), new zk9(this, (byte) 4));
    }

    /* JADX WARN: Type inference failed for: r0v19, types: [el9] */
    public final void v0(final int i, final int i2, final boolean z) {
        as1 as1Var;
        mz1 mz1Var;
        if (i0()) {
            Activity parentActivity = getParentActivity();
            hn9 hn9Var = this.Q;
            Objects.requireNonNull(hn9Var);
            q0(getResourceProvider(), parentActivity, new o82(hn9Var, (byte) 0), new zk9(this, (byte) 4));
            return;
        }
        if (this.K == null || !this.Q.m3() || this.Q.o3()) {
            return;
        }
        if (!this.Q.O3()) {
            F0();
            return;
        }
        if (!fg7.s1(this.currentAccount).D4()) {
            as1 as1Var2 = this.K.a0;
            if (as1Var2 != null) {
                this.N = true;
                Runnable runnable = this.L;
                if (runnable != null) {
                    runnable.run();
                }
                as1Var2.D1(mo9.g(this.Q.t3), z, i, i2);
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
        final ArrayList a = lo9.a(this.currentAccount, b3);
        final long a2 = this.K.a();
        ov1 ov1Var = this.K;
        final a87 a87Var = ov1Var.F5;
        final a87 a87Var2 = ov1Var.m4;
        final dv1 dv1Var = ov1Var.D5;
        final long i7 = ov1Var.i7();
        final x9a W6 = this.K.W6();
        final a87 a87Var3 = this.r;
        ?? r0 = new Runnable() { // from class: el9
            @Override // java.lang.Runnable
            public final void run() {
                ql9.this.l0(a87Var3, b3, D2, A2, a, a2, a87Var, a87Var2, dv1Var, z, i, i2, W6, i7);
            }
        };
        Runnable runnable2 = this.L;
        if (runnable2 != null) {
            runnable2.run();
        }
        if (a87Var3 == null && (as1Var = this.K.a0) != null && (mz1Var = as1Var.O3) != null) {
            mz1Var.w(null, z, i, i2, 0L);
        }
        if (i == 0 || a87Var3 != null) {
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
            ml9 ml9Var = (ml9) obj;
            if (((Integer) ml9Var.getTag()).intValue() == 1) {
                ml9Var.setEnabled(z);
            }
        }
    }

    public final void x0(boolean z, boolean z2) {
        ml9 ml9Var = this.r0;
        if (ml9Var != null) {
            ml9Var.setEnabled(z);
        }
        ml9 ml9Var2 = this.s0;
        if (ml9Var2 != null) {
            ml9Var2.setEnabled(z2);
        }
        ml9 ml9Var3 = this.t0;
        if (ml9Var3 != null) {
            ml9Var3.setEnabled(z);
        }
        ml9 ml9Var4 = this.u0;
        if (ml9Var4 != null) {
            ml9Var4.setEnabled(z);
        }
    }

    public final void y0(boolean z, boolean z2) {
        if (this.K0 == z && z2) {
            return;
        }
        this.K0 = z;
        float f = z ? 1.15f : 1.0f;
        u69 u69Var = this.x0;
        if (z2) {
            u69Var.animate().scaleX(f).scaleY(f).setDuration(180L).setInterpolator(q53.h).start();
        } else {
            u69Var.animate().cancel();
            this.x0.setScaleX(f);
            this.x0.setScaleY(f);
        }
        aub.s(this.x0, z ? ctb.q7 : ctb.G6, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        r69 animatedDrawable = this.x0.getAnimatedDrawable();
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
        this.I[0] = (int) (r0[0] - (this.w.F0.getX() - gl.M(16.0f)));
    }

    public ql9(String str) {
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
        this.N0 = new zk9(this, (byte) 0);
        this.f = str;
    }

    public ql9(TL_iv.RichMessage richMessage) {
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
        this.N0 = new zk9(this, (byte) 0);
        this.b = richMessage;
    }
}

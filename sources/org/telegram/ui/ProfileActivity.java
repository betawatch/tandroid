package org.telegram.ui;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Property;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.Comparator$-CC;
import j$.util.Comparator$-EL;
import j$.util.Objects;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.Premium.LimitPreviewView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public class ProfileActivity extends org.telegram.ui.ActionBar.e implements nt7, ll3, upa, as5, roa, pn6 {
    public static final RectF a7 = new RectF();
    public static final int b7 = pl.M(16.0f);
    public hvb A0;
    public boolean A1;
    public String A2;
    public int A3;
    public int A4;
    public SpannableStringBuilder A5;
    public CharSequence A6;
    public byte B0;
    public boolean B1;
    public long B2;
    public int B3;
    public int B4;
    public SpannableStringBuilder B5;
    public boolean B6;
    public lr5 C0;
    public lm6 C1;
    public int C2;
    public int C3;
    public int C4;
    public b61[] C5;
    public float C6;
    public int D0;
    public boolean D1;
    public ArrayList D2;
    public int D3;
    public int D4;
    public i71 D5;
    public float D6;
    public Drawable E;
    public int E0;
    public long E1;
    public TLRPC.EncryptedChat E2;
    public int E3;
    public int E4;
    public FrameLayout E5;
    public float E6;
    public Long F;
    public int F0;
    public float F1;
    public TLRPC.Chat F2;
    public int F3;
    public int F4;
    public b61 F5;
    public float F6;
    public cm G;
    public boolean G0;
    public boolean G1;
    public TL_bots.BotInfo G2;
    public int G3;
    public int G4;
    public float G5;
    public yy8 G6;
    public cm H;
    public boolean H0;
    public boolean H1;
    public TLRPC.ChannelParticipant H2;
    public int H3;
    public int H4;
    public View H5;
    public fz8 H6;
    public Drawable I;
    public boolean I0;
    public boolean I1;
    public TL_account.TL_password I2;
    public int I3;
    public int I4;
    public int I5;
    public ok5 I6;
    public d63 J;
    public boolean J0;
    public byte J1;
    public TLRPC.FileLocation J2;
    public int J3;
    public int J4;
    public int J5;
    public int J6;
    public d63 K;
    public final boolean[] K0;
    public boolean K1;
    public TLRPC.FileLocation K2;
    public int K3;
    public int K4;
    public int K5;
    public Boolean K6;
    public p0a L;
    public boolean L0;
    public boolean L1;
    public lr5 L2;
    public int L3;
    public boolean L4;
    public int L5;
    public TLRPC.TL_emojiStatusCollectible L6;
    public UndoView M;
    public boolean M0;
    public boolean M1;
    public final Rect M2;
    public int M3;
    public boolean M4;
    public mm0 M5;
    public int M6;
    public ny8 N;
    public boolean N0;
    public boolean N1;
    public dsb N2;
    public int N3;
    public int N4;
    public final vp8 N5;
    public boolean N6;
    public wx8 O;
    public boolean O0;
    public boolean O1;
    public int O2;
    public int O3;
    public int O4;
    public iz8 O5;
    public int O6;
    public gab P;
    public ImageView P0;
    public boolean P1;
    public int P2;
    public int P3;
    public int P4;
    public float P5;
    public int P6;
    public boolean Q;
    public usa Q0;
    public float Q1;
    public int Q2;
    public int Q3;
    public int Q4;
    public int Q5;
    public int Q6;
    public tpa R;
    public usa R0;
    public float R1;
    public int R2;
    public int R3;
    public boolean R4;
    public float R5;
    public final g35 R6;
    public boolean S;
    public usa S0;
    public float S1;
    public int S2;
    public int S3;
    public boolean S4;
    public final dn0 S5;
    public final jm0 S6;
    public p2b T;
    public usa T0;
    public float T1;
    public int T2;
    public int T3;
    public int T4;
    public hx8 T5;
    public ch0 T6;
    public fx8 U;
    public usa U0;
    public int U1;
    public int U2;
    public int U3;
    public final ArrayList U4;
    public AnimatorSet U5;
    public final Paint U6;
    public u89 V;
    public b8 V0;
    public float V1;
    public int V2;
    public int V3;
    public final ArrayList V4;
    public AnimatorSet V5;
    public Drawable V6;
    public u89 W;
    public b8 W0;
    public ValueAnimator W1;
    public int W2;
    public int W3;
    public byte W4;
    public float W5;
    public Drawable W6;
    public ok5 X;
    public b8 X0;
    public boolean X1;
    public int X2;
    public int X3;
    public boolean X4;
    public boolean X5;
    public Drawable X6;
    public k66 Y;
    public ImageView Y0;
    public g54 Y1;
    public int Y2;
    public int Y3;
    public boolean Y4;
    public final ex8 Y5;
    public no2 Y6;
    public fu Z;
    public b8 Z0;
    public final HashMap Z1;
    public int Z2;
    public int Z3;
    public dx8 Z4;
    public View Z5;
    public final int[] Z6;
    public pw8 a;
    public rv8 a0;
    public y70 a1;
    public float a2;
    public int a3;
    public int a4;
    public View a5;
    public int a6;
    public td9 b;
    public fh7 b0;
    public float b1;
    public float b2;
    public int b3;
    public int b4;
    public float b5;
    public int b6;
    private int botPermissionBiometry;
    private int botPermissionEmojiStatus;
    private int botPermissionLocation;
    public rw8 c;
    public l19 c0;
    public int c1;
    public float c2;
    public int c3;
    public int c4;
    public int c5;
    public CharSequence c6;
    public my8 d;
    public bz8 d0;
    public az8 d1;
    public float d2;
    public int d3;
    public int d4;
    public int d5;
    public boolean d6;
    public xy8 e;
    public mn e0;
    public long e1;
    public float e2;
    public int e3;
    public int e4;
    public int e5;
    public final cx8 e6;
    public ot1 f;
    public yw8 f0;
    public long f1;
    public float f2;
    public int f3;
    public int f4;
    public long f5;
    public float[] f6;
    public AnimatorSet g0;
    public long g1;
    public float g2;
    public int g3;
    public int g4;
    public boolean g5;
    public float g6;
    public String h;
    public yf5 h0;
    public boolean h1;
    public float h2;
    public int h3;
    public int h4;
    public boolean h5;
    public float h6;
    public ImageView i0;
    public long i1;
    public float i2;
    public int i3;
    public int i4;
    public String i5;
    public boolean i6;
    public ImageView j0;
    public boolean j1;
    public float j2;
    public int j3;
    public int j4;
    public String j5;
    public gy8 j6;
    public ImageView k0;
    public boolean k1;
    public ValueAnimator k2;
    public int k3;
    public int k4;
    public String k5;
    public float k6;
    public ImageView l0;
    public boolean l1;
    public float l2;
    public int l3;
    public int l4;
    public rl3 l5;
    public final RectF l6;
    public e0c m0;
    public long m1;
    public float m2;
    public int m3;
    public int m4;
    public l02 m5;
    public float m6;
    public String n;
    public oz8 n0;
    public boolean n1;
    public final float[] n2;
    public int n3;
    public int n4;
    public final HashSet n5;
    public ah7 n6;
    public zw8 o0;
    public boolean o1;
    public boolean o2;
    public int o3;
    public int o4;
    public ey8 o5;
    public final SparseIntArray o6;
    public oy8 p0;
    public boolean p1;
    public boolean p2;
    public int p3;
    public int p4;
    public final ex8 p5;
    public int p6;
    public pc0 q0;
    public boolean q1;
    public boolean q2;
    public int q3;
    public int q4;
    public final lx8 q5;
    public AnimatorSet q6;
    public ax8 r;
    public bs5 r0;
    public boolean r1;
    public final Paint r2;
    public int r3;
    public int r4;
    public boolean r5;
    public int r6;
    public x89 s;
    public int s0;
    public boolean s1;
    public boolean s2;
    public int s3;
    public int s4;
    public ux8 s5;
    public int s6;
    public e0c t0;
    public boolean t1;
    public rr0 t2;
    public int t3;
    public int t4;
    public float t5;
    public boolean t6;
    public c19 u0;
    public int u1;
    public sp0 u2;
    public int u3;
    public int u4;
    public float u5;
    public boolean u6;
    public bx8 v0;
    public boolean v1;
    public TLRPC.ChatFull v2;
    public int v3;
    public int v4;
    public boolean v5;
    public boolean v6;
    public AnimatorSet w;
    public y09 w0;
    public boolean w1;
    public TLRPC.UserFull w2;
    public int w3;
    public int w4;
    public boolean w5;
    public x89 w6;
    public Drawable x;
    public View x0;
    public boolean x1;
    public lz8 x2;
    public int x3;
    public int x4;
    public ImageReceiver x5;
    public final int[] x6;
    public Drawable y;
    public final xw8 y0;
    public int y1;
    public boolean y2;
    public int y3;
    public int y4;
    public FrameLayout y5;
    public float y6;
    public final Paint z0;
    public boolean z1;
    public cz8 z2;
    public int z3;
    public int z4;
    public FrameLayout[] z5;
    public CharSequence z6;

    public ProfileActivity(Bundle bundle, tpa tpaVar) {
        super(bundle);
        this.h = null;
        this.n = null;
        this.x0 = null;
        this.y0 = new xw8(this, (byte) 0);
        this.z0 = new Paint(1);
        this.K0 = new boolean[1];
        this.b1 = 1.0f;
        this.C1 = new lm6();
        this.M1 = true;
        this.N1 = false;
        this.O1 = false;
        this.P1 = false;
        this.R1 = 1.0f;
        this.Z1 = new HashMap();
        byte b = 2;
        this.n2 = new float[]{0.0f, 1.0f};
        this.r2 = new Paint();
        this.C2 = -1;
        this.M2 = new Rect();
        this.U4 = new ArrayList();
        this.V4 = new ArrayList();
        this.W4 = (byte) 0;
        this.X4 = true;
        this.Y4 = true;
        this.c5 = 0;
        this.d5 = 0;
        this.e5 = 0;
        this.f5 = 0L;
        this.n5 = new HashSet();
        this.p5 = new ex8(this, (byte) 0);
        this.q5 = new lx8(this);
        this.N5 = new vp8(this, b);
        this.R5 = 1.0f;
        this.S5 = new dn0(0, new sv8(this, (byte) 7), j63.h, 380L, true);
        this.Y5 = new ex8(this, (byte) 1);
        this.e6 = new cx8(this, b);
        this.f6 = null;
        this.l6 = new RectF();
        this.o6 = new SparseIntArray();
        this.q6 = null;
        this.r6 = -1;
        this.x6 = new int[3];
        this.y6 = -1.0f;
        g35 g35Var = new g35();
        this.R6 = g35Var;
        jm0 jm0Var = new jm0(g35Var, g35Var, g35Var);
        this.S6 = jm0Var;
        this.U6 = new Paint();
        this.Z6 = new int[7];
        this.R = tpaVar;
        jm0Var.g = new gf9(0, false);
    }

    public static void F1(View view, Canvas canvas, RectF rectF, ViewGroup viewGroup) {
        if (view == null || view.getVisibility() != 0 || view.getAlpha() <= 0.0f) {
            return;
        }
        RectF rectF2 = a7;
        if (pqc.c(view, viewGroup, rectF2) && RectF.intersects(rectF2, rectF)) {
            sl0.b(new ks0(view, (byte) 7), canvas, rectF, view, viewGroup, (int) (view.getAlpha() * 255.0f));
        }
    }

    public static void M2(String str, StringBuilder sb) {
        String[] supportedTypes;
        try {
            int codecCount = MediaCodecList.getCodecCount();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < codecCount; i++) {
                MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i);
                if (codecInfoAt != null && (supportedTypes = codecInfoAt.getSupportedTypes()) != null) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= supportedTypes.length) {
                            break;
                        } else if (supportedTypes[i2].equals(str)) {
                            (codecInfoAt.isEncoder() ? arrayList2 : arrayList).add(Integer.valueOf(i));
                        } else {
                            i2++;
                        }
                    }
                }
            }
            if (arrayList.isEmpty() && arrayList2.isEmpty()) {
                return;
            }
            sb.append("\n");
            sb.append(arrayList.size());
            sb.append("+");
            sb.append(arrayList2.size());
            sb.append(" ");
            sb.append(str.substring(6));
            sb.append(" codecs:\n");
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                if (i3 > 0) {
                    sb.append("\n");
                }
                MediaCodecInfo codecInfoAt2 = MediaCodecList.getCodecInfoAt(((Integer) arrayList.get(i3)).intValue());
                sb.append("{d} ");
                sb.append(codecInfoAt2.getName());
                sb.append(" (");
                if (Build.VERSION.SDK_INT >= 29) {
                    if (codecInfoAt2.isHardwareAccelerated()) {
                        sb.append("gpu");
                    }
                    if (codecInfoAt2.isSoftwareOnly()) {
                        sb.append("cpu");
                    }
                    if (codecInfoAt2.isVendor()) {
                        sb.append(", v");
                    }
                }
                MediaCodecInfo.CodecCapabilities capabilitiesForType = codecInfoAt2.getCapabilitiesForType(str);
                sb.append("; mi=");
                sb.append(capabilitiesForType.getMaxSupportedInstances());
                sb.append(")");
            }
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                if (i4 > 0 || !arrayList.isEmpty()) {
                    sb.append("\n");
                }
                MediaCodecInfo codecInfoAt3 = MediaCodecList.getCodecInfoAt(((Integer) arrayList2.get(i4)).intValue());
                sb.append("{e} ");
                sb.append(codecInfoAt3.getName());
                sb.append(" (");
                if (Build.VERSION.SDK_INT >= 29) {
                    if (codecInfoAt3.isHardwareAccelerated()) {
                        sb.append("gpu");
                    }
                    if (codecInfoAt3.isSoftwareOnly()) {
                        sb.append("cpu");
                    }
                    if (codecInfoAt3.isVendor()) {
                        sb.append(", v");
                    }
                }
                MediaCodecInfo.CodecCapabilities capabilitiesForType2 = codecInfoAt3.getCapabilitiesForType(str);
                sb.append("; mi=");
                sb.append(capabilitiesForType2.getMaxSupportedInstances());
                sb.append(")");
            }
            sb.append("\n");
        } catch (Exception unused) {
        }
    }

    public static SpannableStringBuilder P1(String str, int i, hvb hvbVar) {
        int v0 = lvb.v0(i, hvbVar);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        px8 px8Var = new px8(9);
        px8Var.w = str;
        if (px8Var.c != null) {
            px8Var.c = null;
            px8Var.a();
        }
        px8Var.f = v0;
        px8Var.n = false;
        spannableStringBuilder.setSpan(px8Var, 0, spannableStringBuilder.length(), 0);
        pi4[] pi4VarArr = (pi4[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), pi4.class);
        if (pi4VarArr != null) {
            for (pi4 pi4Var : pi4VarArr) {
                pi4Var.getClass();
                pi4Var.f = lvb.v0(i, hvbVar);
                pi4Var.r = i;
                pi4Var.s = hvbVar;
                pi4Var.n = true;
            }
        }
        return spannableStringBuilder;
    }

    public static ProfileActivity Q2(long j) {
        Bundle bundle = new Bundle();
        if (j >= 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        return new ProfileActivity(bundle, null);
    }

    public static void m3(Activity activity, boolean z) {
        if (activity == null) {
            return;
        }
        qd qdVar = new qd(3, null, activity);
        qdVar.j0 = false;
        qdVar.show();
        Utilities.e.b(new dw6((Object) qdVar, z, (Object) activity, (byte) 16));
    }

    public static void p3(FrameLayout frameLayout, float f) {
        frameLayout.animate().cancel();
        frameLayout.setTranslationY(b7 * f);
        frameLayout.setAlpha(1.0f - f);
        frameLayout.setVisibility(f < 1.0f ? 0 : 4);
    }

    public static void u3(int i, View view) {
        if (view == null || view.getLayoutParams() == null || view.getLayoutParams().height == i) {
            return;
        }
        view.getLayoutParams().height = i;
        if (view.isLaidOut()) {
            view.setBottom(view.getTop() + i);
        } else {
            view.requestLayout();
        }
    }

    public static void v3(usa usaVar, boolean z, boolean z2) {
        if (xq8.A(usaVar)) {
            usaVar.Y(z, z2);
        } else if (usaVar != null) {
            usaVar.setVisibility(z ? 0 : 8);
        }
    }

    public final int A1(int i, Boolean bool) {
        if (this.n6 == null) {
            return i;
        }
        int v0 = lvb.v0(lvb.s8, this.A0);
        int f = mo2.f(0.5f, this.n6.m(lvb.I.o()), this.n6.n(lvb.I.o()));
        if (lvb.c1(v0)) {
            return lvb.C(lvb.I.o(), v0, f, i, (bool == null || bool.booleanValue()) ? f : lvb.p1(0.7f, f));
        }
        return (bool == null || bool.booleanValue()) ? f : lvb.a(-0.2f, 0.2f, lvb.p1(0.7f, f));
    }

    public final void A2() {
        TLRPC.Document e;
        u31 h;
        if (this.K2 == null) {
            int i = 0;
            if (!this.q1 || getMessagesController().N3()) {
                if (T1()) {
                    return;
                }
                a3(false);
                return;
            }
            ArrayList l = getMessagesController().j4.l(this.f1);
            if (l != null) {
                TLRPC.TL_forumTopic tL_forumTopic = null;
                while (tL_forumTopic == null) {
                    if (i >= l.size()) {
                        return;
                    }
                    TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) l.get(i);
                    if (tL_forumTopic2 != null && tL_forumTopic2.id == this.g1) {
                        tL_forumTopic = tL_forumTopic2;
                    }
                    i++;
                }
                long j = tL_forumTopic.icon_emoji_id;
                if (j == 0 || (e = em.e(this.currentAccount, j)) == null || (h = c41.b0(this).h(e, 1, new xv8(this, (byte) 3))) == null) {
                    return;
                }
                h.j();
            }
        }
    }

    public final void A3(View view, float f) {
        if (this.p2) {
            if (this.q2) {
                this.a.A0(0, ((view.getTop() - this.a.getMeasuredWidth()) - X1()) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? pl.m : 0), j63.h);
                return;
            } else {
                this.a.A0(0, view.getTop() - d2(), j63.h);
                return;
            }
        }
        boolean z = X1() > 0;
        if (z) {
            float f2 = this.Q1;
            if (f2 > 0.0f && ((f2 < d2() * 0.6f || f < -1000.0f) && this.Q1 > X1() * 0.6f)) {
                this.a.A0(0, (int) (this.Q1 - X1()), j63.h);
                return;
            }
        }
        if (z) {
            float f3 = this.Q1;
            if (f3 > 0.0f && f3 < X1() * 0.6f) {
                this.a.A0(0, (int) this.Q1, j63.h);
                return;
            }
        }
        if (!z) {
            float f4 = this.Q1;
            if (f4 > 0.0f && f < -1000.0f) {
                this.a.A0(0, (int) f4, j63.h);
                return;
            }
        }
        if (this.Q1 > 0.0f) {
            this.a.A0(0, view.getTop() - d2(), j63.h);
        }
    }

    @Override // pn6
    public final k35 B() {
        return getBaseSimpleGlass().f();
    }

    public final void B1() {
        int f;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar == null || this.f == null || this.d1 == null || this.T0 == null || this.Q0 == null || this.R0 == null || this.S0 == null || this.p0 == null) {
            return;
        }
        Float valueOf = Float.valueOf(this.W5);
        ex8 ex8Var = this.Y5;
        ex8Var.getClass();
        ex8Var.a(aVar, valueOf);
        if (this.W5 > 0.0f || this.l2 <= 0.0f) {
            return;
        }
        ot1 ot1Var = this.f;
        int i = -1;
        if (this.n6 != null) {
            f = -1;
        } else {
            f = mo2.f(this.l2, lvb.v0(lvb.mi, this.A0), -1);
        }
        ot1Var.setTextColor(f);
        org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
        if (this.n6 == null) {
            i = mo2.f(this.l2, lvb.v0(lvb.v8, this.A0), -1);
        }
        aVar2.L(i, false);
    }

    public final void B2(TLRPC.TL_error tL_error, TLObject tLObject, String str) {
        if (tL_error == null) {
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(getUserConfig().e()));
            if (X1 == null) {
                X1 = getUserConfig().f();
                if (X1 == null) {
                    return;
                } else {
                    getMessagesController().j4(X1, false, false);
                }
            } else {
                getUserConfig().v(X1);
            }
            TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
            ArrayList<TLRPC.PhotoSize> arrayList = tL_photos_photo.photo.sizes;
            TLRPC.PhotoSize x = ze4.x(arrayList, rt7.f2, false, null, false);
            TLRPC.PhotoSize x2 = ze4.x(arrayList, 800, false, null, false);
            TLRPC.VideoSize y = tL_photos_photo.photo.video_sizes.isEmpty() ? null : ze4.y(1000, tL_photos_photo.photo.video_sizes);
            TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
            X1.photo = tL_userProfilePhoto;
            tL_userProfilePhoto.photo_id = tL_photos_photo.photo.id;
            if (x != null) {
                tL_userProfilePhoto.photo_small = x.location;
            }
            if (x2 != null) {
                tL_userProfilePhoto.photo_big = x2.location;
            }
            if (x != null && this.J2 != null) {
                ze4.H(this.currentAccount);
                File L = ze4.L(x, null, true, true);
                ze4.H(this.currentAccount);
                ze4.L(this.J2, null, true, true).renameTo(L);
                StringBuilder sb = new StringBuilder();
                sb.append(this.J2.volume_id);
                sb.append("_");
                String k = io9.k(sb, this.J2.local_id, "@50_50");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(x.location.volume_id);
                sb2.append("_");
                kr5.z().P(k, io9.k(sb2, x.location.local_id, "@50_50"), lr5.m(this.currentAccount, 1, X1));
            }
            if (y != null && str != null) {
                ze4.H(this.currentAccount);
                new File(str).renameTo(ze4.L(y, "mp4", true, true));
            } else if (x2 != null && this.K2 != null) {
                ze4.H(this.currentAccount);
                File L2 = ze4.L(x2, null, true, true);
                ze4.H(this.currentAccount);
                ze4.L(this.K2, null, true, true).renameTo(L2);
            }
            getMessagesController().U0(X1.id);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(X1);
            getMessagesStorage().o1(arrayList2, null, false, true);
            TLRPC.UserFull Y1 = getMessagesController().Y1(this.e1);
            if (Y1 != null) {
                Y1.profile_photo = tL_photos_photo.photo;
                getMessagesStorage().m2(Y1, false);
            }
        }
        this.p2 = (pl.Q1() || this.o2 || !this.f0.getImageReceiver().E() || pl.C1()) ? false : true;
        this.J2 = null;
        this.K2 = null;
        zw8 zw8Var = this.o0;
        zw8Var.I0 = true;
        zw8Var.L0 = this.L2;
        zw8Var.r1 = null;
        zw8Var.s1 = null;
        zw8Var.setCreateThumbFromParent(false);
        e4(true);
        C3(false, true);
        getNotificationCenter().k(2, Integer.valueOf(kh7.u5));
        getNotificationCenter().k(rt7.l0, new Object[0]);
        getUserConfig().u(true);
    }

    public final void B3() {
        dh0 baseSimpleGlass = getBaseSimpleGlass();
        iz8 iz8Var = new iz8(this.glassEngine, baseSimpleGlass);
        this.O5 = iz8Var;
        az8 az8Var = this.d1;
        if (az8Var != null) {
            int i = az8Var.I;
            boolean z = az8Var.c;
            if (iz8Var.i != i || iz8Var.j != z) {
                iz8Var.i = i;
                iz8Var.j = z;
                iz8Var.a();
            }
        }
        this.O5.b(this.P5);
        rv8 rv8Var = this.a0;
        if (rv8Var != null) {
            rv8Var.setGlassFactory(this.O5.c);
        }
        l19 l19Var = this.c0;
        if (l19Var != null) {
            l19Var.setGlassFactory(this.O5.c);
        }
        this.simpleActionBar.setButtonsGlass(this.O5.d);
        this.simpleActionBar.setMenuGlassStroke(false);
        baseSimpleGlass.k(this.s5, this.simpleActionBar, this.A0);
        nsa nsaVar = this.simpleActionBar;
        iz8 iz8Var2 = this.O5;
        jm0 jm0Var = iz8Var2.e;
        i35 i35Var = iz8Var2.f;
        nsaVar.B0 = jm0Var;
        nsaVar.C0 = i35Var;
        nsaVar.setBackground(null);
        this.M5 = x1e.l(this.A0);
        this.simpleActionBar.setButtonsGlassColorProvider(this.N5);
        W3();
        baseSimpleGlass.o = this.T6;
        View view = new View(getParentActivity());
        this.Z5 = view;
        view.setAlpha(0.0f);
        this.s5.getViewTreeObserver().addOnPreDrawListener(new et1(this, (byte) 5));
        this.O.f(this.Z5);
        View view2 = this.Z5;
        view2.setBackground(baseSimpleGlass.b(view2));
        View view3 = new View(getParentActivity());
        this.H5 = view3;
        view3.setBackground(baseSimpleGlass.b(view3));
        ux8 ux8Var = this.s5;
        ux8Var.addView(this.H5, ux8Var.indexOfChild(this.Z), j0f.e(-1, 0, 48));
        this.glassEngine.b(this.a);
        this.O.setPagesGlassEngine(this.glassEngine);
        this.O.setOnTopPanelShiftChanged(new ha6(this, (byte) 22));
        z1();
        T3();
    }

    public final void C1() {
        if (this.f6 != null) {
            ValueAnimator valueAnimator = this.k2;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.k2.cancel();
            }
            float l = Utilities.l(this.Q1 / this.F1);
            if (l > 0.0f) {
                float f = (l - 0.5f) / 0.5f;
                float translationY = this.actionBar.getTranslationY() + (((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + (this.actionBar.getOccupyStatusBar() ? pl.m : 0)) - pl.M(21.0f));
                this.c2 = pl.T1(0.42f, this.f6[0], l);
                this.a2 = pl.T1(this.k6, this.f6[1], l);
                this.b2 = pl.T1(translationY, this.f6[2], l);
                this.d2 = pl.T1(this.f6[11], 0.0f, l);
                this.Y.setScaleX(this.c2);
                this.Y.setScaleY(this.c2);
                this.Y.setTranslationX(this.a2);
                this.Y.setTranslationY(this.b2);
                p2b p2bVar = this.T;
                if (p2bVar != null) {
                    p2bVar.setAlpha(l);
                }
                this.f0.setAlpha(1.0f);
                this.Y.setAlpha(1.0f);
                bx8 bx8Var = this.v0;
                if (bx8Var != null) {
                    bx8Var.invalidate();
                }
                y09 y09Var = this.w0;
                if (y09Var != null) {
                    y09Var.e = pl.T1(0.0f, this.f6[4], f);
                    this.w0.f = pl.T1(0.0f, this.f6[5], l);
                    y09 y09Var2 = this.w0;
                    y09Var2.h = true;
                    y09Var2.invalidate();
                }
                yy8 yy8Var = this.G6;
                if (yy8Var != null) {
                    yy8Var.setAlpha((int) pl.T1(0.0f, this.f6[6], l));
                }
                float M = (((this.c2 * 100.0f) / 42.0f) * pl.M(42.0f)) - pl.M(42.0f);
                this.i0.setTranslationX(this.Y.getX() + pl.M(16.0f) + M);
                this.i0.setTranslationY(this.Y.getY() + pl.M(-10.0f) + M);
                this.j0.setTranslationX(this.Y.getX() + pl.M(28.0f) + M);
                this.j0.setTranslationY(this.Y.getY() + pl.M(26.5f) + M);
                this.k0.setTranslationX(this.Y.getX() + pl.M(28.0f) + M);
                this.k0.setTranslationY(this.Y.getY() + pl.M(24.0f) + M);
                this.l0.setTranslationX(this.Y.getX() + pl.M(28.0f) + M);
                this.l0.setTranslationY(this.Y.getY() + pl.M(24.0f) + M);
                float T1 = pl.T1(j2(0), this.f6[7], l);
                float floor = ((float) Math.floor(this.actionBar.getTranslationY() + (((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + (this.actionBar.getOccupyStatusBar() ? pl.m : 0)) - (pl.p * 21.0f)))) + pl.M(1.3f);
                float O = pl.O(22.7f) + floor;
                this.f2 = pl.T1(floor, this.f6[8], l);
                this.h2 = pl.T1(O, this.f6[9], l);
                float M2 = (this.k6 - pl.M(109.0f)) + pl.M(48.0f);
                float T12 = pl.T1(k2(M2, 0, this.f), this.f6[12], l);
                float T13 = pl.T1(k2(M2 + this.u5, 1, this.r) - this.u5, this.f6[13], l);
                this.f.setTranslationX(T12);
                this.f.setTranslationY(this.f2);
                this.r.setTranslationX(this.u5 + T13);
                this.r.setTranslationY(this.h2);
                this.e2 = T12;
                this.g2 = T13;
                this.f.setScaleX(T1);
                this.f.setScaleY(T1);
                float T14 = pl.T1(j2(1), 1.0f, l);
                this.r.setScaleX(T14);
                this.r.setScaleY(T14);
                K3();
                Q3(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? pl.m : 0));
                P2((int) this.f6[10], l, true);
                rv8 rv8Var = this.a0;
                if (rv8Var != null) {
                    rv8Var.setAlpha(pl.T1(0.0f, this.f6[3], f));
                }
            }
        }
    }

    public final /* synthetic */ void C2(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2) {
        if (inputFile == null && inputFile2 == null && videoSize == null) {
            TLRPC.FileLocation fileLocation = photoSize.location;
            this.J2 = fileLocation;
            this.K2 = photoSize2.location;
            this.f0.n(lr5.e(fileLocation), "50_50", this.q0, null);
            if (this.P2 != -1) {
                f4();
                my8 my8Var = this.d;
                if (my8Var != null) {
                    my8Var.f();
                }
                O2(true);
            }
            zw8 zw8Var = this.o0;
            lr5 e = lr5.e(this.K2);
            this.L2 = e;
            zw8Var.A(e, lr5.e(this.J2));
            C3(true, false);
        } else {
            if (this.J2 == null) {
                return;
            }
            TLRPC.TL_photos_uploadProfilePhoto tL_photos_uploadProfilePhoto = new TLRPC.TL_photos_uploadProfilePhoto();
            if (inputFile != null) {
                tL_photos_uploadProfilePhoto.file = inputFile;
                tL_photos_uploadProfilePhoto.flags |= 1;
            }
            if (inputFile2 != null) {
                tL_photos_uploadProfilePhoto.video = inputFile2;
                int i = tL_photos_uploadProfilePhoto.flags;
                tL_photos_uploadProfilePhoto.video_start_ts = d;
                tL_photos_uploadProfilePhoto.flags = i | 6;
            }
            if (videoSize != null) {
                tL_photos_uploadProfilePhoto.video_emoji_markup = videoSize;
                tL_photos_uploadProfilePhoto.flags |= 16;
            }
            this.p6 = getConnectionsManager().sendRequest(tL_photos_uploadProfilePhoto, new cq7(this, str, (byte) 14));
        }
        this.actionBar.w().requestLayout();
    }

    public final void C3(boolean z, boolean z2) {
        if (this.h0 == null) {
            return;
        }
        AnimatorSet animatorSet = this.g0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.g0 = null;
        }
        if (!z2) {
            yf5 yf5Var = this.h0;
            if (z) {
                yf5Var.setAlpha(1.0f);
                this.h0.setVisibility(0);
                return;
            } else {
                yf5Var.setAlpha(0.0f);
                this.h0.setVisibility(4);
                return;
            }
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.g0 = animatorSet2;
        yf5 yf5Var2 = this.h0;
        byte b = 1;
        if (z) {
            yf5Var2.setVisibility(0);
            this.g0.playTogether(ObjectAnimator.ofFloat(this.h0, (Property<yf5, Float>) View.ALPHA, 1.0f));
        } else {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(yf5Var2, (Property<yf5, Float>) View.ALPHA, 0.0f));
        }
        this.g0.setDuration(180L);
        this.g0.addListener(new nx8(this, z, b));
        this.g0.start();
    }

    public final float D1() {
        return Utilities.l((this.Q1 - X1()) / e2());
    }

    public final void D2(TLObject tLObject, TLRPC.UserFull userFull, TL_account.TL_birthday tL_birthday, TLRPC.TL_error tL_error) {
        String str;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            u31 Q = c41.b0(this).Q(R.raw.contact_check, 36, ag6.M0(2131746532, null));
            Q.j = 5000;
            Q.j();
            return;
        }
        int i = userFull.flags2;
        if (tL_birthday == null) {
            userFull.flags2 = i & (-33);
        } else {
            userFull.flags2 = i | 32;
        }
        userFull.birthday = tL_birthday;
        getMessagesStorage().m2(userFull, false);
        if (tL_error == null || (str = tL_error.text) == null || !str.startsWith("FLOOD_WAIT_")) {
            zt2.u(null, 2131743475, c41.b0(this), R.raw.error, 36);
            return;
        }
        if (getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            String M0 = ag6.M0(2131746528, null);
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = M0;
            qdVar.U = ag6.M0(2131746529, null);
            alertDialog$Builder.j(ag6.M0(2131747505, null), null);
            showDialog(qdVar);
        }
    }

    public final void D3() {
        ly0 ly0Var;
        yx0 yx0Var;
        int i;
        TextView[] textViewArr;
        final byte b;
        Activity parentActivity = getParentActivity();
        final TLRPC.UserFull userFull = this.w2;
        if (userFull == null || userFull.stars_rating == null) {
            return;
        }
        byte b2 = 0;
        hvb hvbVar = null;
        ly0 i2 = xq8.i(getParentActivity(), false, 1, null);
        yx0 yx0Var2 = i2.w0;
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        final LimitPreviewView limitPreviewView = new LimitPreviewView(getParentActivity(), R.drawable.filled_rating_crown, 0, 0, this.A0);
        limitPreviewView.setHideNegativeValues(a() != nic.h(this.currentAccount).e());
        limitPreviewView.setStarRating(userFull.stars_rating);
        limitPreviewView.setTranslationY(-pl.M(14.0f));
        linearLayout.addView(limitPreviewView, j0f.t(-1, -2, 17, 0, 20, 0, 10));
        if (userFull.stars_my_pending_rating != null) {
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            linearLayout.addView(frameLayout, j0f.t(-1, -2, 17, 40, -12, 40, 20));
            int i3 = 2;
            ya6[] ya6VarArr = new ya6[2];
            int i4 = 0;
            while (i4 < i3) {
                int i5 = i3;
                byte b3 = b2;
                a31 a31Var = new a31(parentActivity, hvbVar, (byte) 6);
                ya6VarArr[i4] = a31Var;
                a31Var.setGravity(17);
                ya6VarArr[i4].setTextSize(1, 12.0f);
                jwb.X(ya6VarArr[i4], lvb.y6, null);
                jwb.G(ya6VarArr[i4], lvb.Xc, null);
                frameLayout.addView(ya6VarArr[i4], j0f.e(-1, -1, rt7.D1));
                ya6VarArr[i4].setAlpha(i4 == 0 ? 1.0f : 0.0f);
                ya6VarArr[i4].setScaleX(i4 == 0 ? 1.0f : 0.8f);
                ya6VarArr[i4].setScaleY(i4 == 0 ? 1.0f : 0.8f);
                i4++;
                i3 = i5;
                b2 = b3;
            }
            final byte b4 = b2;
            int i6 = i3;
            final wm7 wm7Var = new wm7(ya6VarArr, (byte) 19);
            byte b5 = a() == nic.h(this.currentAccount).e() ? (byte) 1 : b4;
            long j = userFull.stars_rating.stars;
            TL_stars.Tl_starsRating tl_starsRating = userFull.stars_my_pending_rating;
            byte b6 = b5;
            long j2 = (-j) - (tl_starsRating != null ? tl_starsRating.stars - j : 0L);
            int max = Math.max(1, (userFull.stars_my_pending_rating_date - ConnectionsManager.getInstance(this.currentAccount).getCurrentTime()) / 86400);
            long j3 = userFull.stars_my_pending_rating.stars;
            long j4 = userFull.stars_rating.stars;
            long j5 = j3 - j4;
            if ((j4 >= 0 || b6 != 0) && (b6 == 0 || j2 <= 0)) {
                ly0Var = i2;
                textViewArr = ya6VarArr;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                String H = ag6.H(',', "StarRatingFuture", max);
                String H2 = ag6.H(',', "StarRatingFuturePendingPoints", (int) j5);
                CharSequence[] charSequenceArr = new CharSequence[3];
                charSequenceArr[b4] = H;
                charSequenceArr[1] = "\n";
                charSequenceArr[i6] = H2;
                spannableStringBuilder.append(TextUtils.concat(charSequenceArr));
                spannableStringBuilder.append((CharSequence) " ");
                yx0Var = yx0Var2;
                spannableStringBuilder.append((CharSequence) pl.F2(pl.P2(ag6.M0(2131744784, null), -1, i6, new Runnable() { // from class: iw8
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b8 = b4;
                        wm7 wm7Var2 = wm7Var;
                        TLRPC.UserFull userFull2 = userFull;
                        LimitPreviewView limitPreviewView2 = limitPreviewView;
                        switch (b8) {
                            case 0:
                                RectF rectF = ProfileActivity.a7;
                                limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                wm7Var2.a(Boolean.TRUE);
                                break;
                            default:
                                RectF rectF2 = ProfileActivity.a7;
                                limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                                wm7Var2.a(Boolean.FALSE);
                                break;
                        }
                    }
                }, null), true));
                b = b4;
                textViewArr[b4].setOnClickListener(new View.OnClickListener() { // from class: jw8
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b8 = b;
                        wm7 wm7Var2 = wm7Var;
                        TLRPC.UserFull userFull2 = userFull;
                        LimitPreviewView limitPreviewView2 = limitPreviewView;
                        switch (b8) {
                            case 0:
                                RectF rectF = ProfileActivity.a7;
                                limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                wm7Var2.a(Boolean.TRUE);
                                break;
                            default:
                                RectF rectF2 = ProfileActivity.a7;
                                limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                                wm7Var2.a(Boolean.FALSE);
                                break;
                        }
                    }
                });
                textViewArr[b].setText(spannableStringBuilder);
            } else {
                textViewArr = ya6VarArr;
                ly0Var = i2;
                jwb.X(ya6VarArr[b4], lvb.q7, null);
                if (b6 != 0) {
                    textViewArr[b4].setText(pl.U2(ag6.H(',', "StarRatingLevelNegativeYou", (int) j2)));
                } else {
                    TextView textView = textViewArr[b4];
                    Object[] objArr = new Object[1];
                    objArr[b4] = uh3.k(nic.t0, a());
                    textView.setText(pl.U2(ag6.a0(null, null, 2131744770, objArr)));
                }
                yx0Var = yx0Var2;
                b = b4;
            }
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            String H3 = ag6.H(',', "StarRatingFuturePreview1", max);
            String H4 = ag6.H(',', "StarRatingFuturePreview2", (int) j5);
            CharSequence[] charSequenceArr2 = new CharSequence[3];
            charSequenceArr2[b] = H3;
            final byte b8 = 1;
            charSequenceArr2[1] = "\n";
            charSequenceArr2[2] = H4;
            spannableStringBuilder2.append(TextUtils.concat(charSequenceArr2));
            spannableStringBuilder2.append((CharSequence) " ");
            spannableStringBuilder2.append((CharSequence) pl.F2(pl.P2(ag6.M0(2131744783, null), -1, 2, new Runnable() { // from class: iw8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b82 = b8;
                    wm7 wm7Var2 = wm7Var;
                    TLRPC.UserFull userFull2 = userFull;
                    LimitPreviewView limitPreviewView2 = limitPreviewView;
                    switch (b82) {
                        case 0:
                            RectF rectF = ProfileActivity.a7;
                            limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                            wm7Var2.a(Boolean.TRUE);
                            break;
                        default:
                            RectF rectF2 = ProfileActivity.a7;
                            limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                            wm7Var2.a(Boolean.FALSE);
                            break;
                    }
                }
            }, null), true));
            textViewArr[1].setOnClickListener(new View.OnClickListener() { // from class: jw8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b82 = b8;
                    wm7 wm7Var2 = wm7Var;
                    TLRPC.UserFull userFull2 = userFull;
                    LimitPreviewView limitPreviewView2 = limitPreviewView;
                    switch (b82) {
                        case 0:
                            RectF rectF = ProfileActivity.a7;
                            limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                            wm7Var2.a(Boolean.TRUE);
                            break;
                        default:
                            RectF rectF2 = ProfileActivity.a7;
                            limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                            wm7Var2.a(Boolean.FALSE);
                            break;
                    }
                }
            });
            textViewArr[1].setText(spannableStringBuilder2);
        } else {
            ly0Var = i2;
            yx0Var = yx0Var2;
        }
        TextView textView2 = new TextView(parentActivity);
        textView2.setTypeface(pl.o());
        textView2.setGravity(17);
        textView2.setText(ag6.M0(2131744765, null));
        textView2.setTextSize(1, 20.0f);
        int i7 = lvb.G6;
        jwb.X(textView2, i7, this.A0);
        linearLayout.addView(textView2, j0f.t(-1, -2, 17, 20, 0, 20, 6));
        TextView textView3 = new TextView(parentActivity);
        textView3.setGravity(17);
        if (userFull.id == nic.h(this.currentAccount).e()) {
            textView3.setText(pl.U2(ag6.M0(2131744766, null)));
            i = 1;
        } else {
            i = 1;
            io9.q(null, null, 2131744796, new Object[]{uh3.k(nic.t0, a())}, textView3);
        }
        textView3.setTextSize(i, 14.0f);
        jwb.X(textView3, i7, this.A0);
        linearLayout.addView(textView3, j0f.t(-1, -2, 17, 20, 0, 20, 12));
        nr8 nr8Var = new nr8(parentActivity, this.A0);
        nr8Var.a.l(ag6.M0(2131744764, null), false);
        String M0 = ag6.M0(2131744799, null);
        int i8 = lvb.Fi;
        nr8Var.b.setText(ag6.V(null, null, 2131744795, P1(M0, i8, this.A0)));
        nr8Var.d.setVisibility(8);
        ImageView imageView = nr8Var.c;
        imageView.setImageResource(R.drawable.menu_gift);
        hvb hvbVar2 = this.A0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        jwb.s(imageView, i7, hvbVar2, mode);
        linearLayout.addView(nr8Var, j0f.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
        nr8 nr8Var2 = new nr8(parentActivity, this.A0);
        nr8Var2.a.l(ag6.M0(2131744763, null), false);
        nr8Var2.b.setText(ag6.V(null, null, 2131744794, P1(ag6.M0(2131744799, null), i8, this.A0)));
        nr8Var2.d.setVisibility(8);
        ImageView imageView2 = nr8Var2.c;
        imageView2.setImageResource(R.drawable.menu_stars_gift);
        jwb.s(imageView2, i7, this.A0, mode);
        linearLayout.addView(nr8Var2, j0f.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
        nr8 nr8Var3 = new nr8(parentActivity, this.A0);
        nr8Var3.a.l(ag6.M0(2131744762, null), false);
        String M02 = ag6.M0(2131744797, null);
        int f = lvb.I.o() ? mo2.f(0.25f, lvb.v0(lvb.m6, this.A0), -16777216) : lvb.v0(lvb.y6, this.A0);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(M02);
        px8 px8Var = new px8(9);
        px8Var.w = M02;
        if (px8Var.c != null) {
            px8Var.c = null;
            px8Var.a();
        }
        px8Var.f = f;
        px8Var.n = false;
        spannableStringBuilder3.setSpan(px8Var, 0, spannableStringBuilder3.length(), 0);
        nr8Var3.b.setText(ag6.V(null, null, 2131744793, spannableStringBuilder3));
        nr8Var3.d.setVisibility(8);
        ImageView imageView3 = nr8Var3.c;
        imageView3.setImageResource(R.drawable.menu_refund);
        jwb.s(imageView3, i7, this.A0, mode);
        linearLayout.addView(nr8Var3, j0f.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
        b61 b61Var = new b61(this.A0, parentActivity, true);
        b61Var.setOnClickListener(new wz(yx0Var, (byte) 1));
        b61Var.i(d2b.f2(ag6.M0(2131743484, null)), false, true);
        linearLayout.addView(b61Var, j0f.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
        ly0 ly0Var2 = ly0Var;
        ly0Var2.N = linearLayout;
        ly0Var2.show();
    }

    public final void E1() {
        this.b2 = this.actionBar.getTranslationY() + ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? pl.m : 0)) - pl.M(21.0f));
        this.c2 = 1.38f;
        this.d2 = 0.0f;
        W1();
        h3();
        P2(0, 1.0f, true);
        this.e2 = (this.a.getMeasuredWidth() / 2.0f) - (((this.f.getExactWidth() * 1.12f) * 0.5f) + ((FrameLayout.LayoutParams) this.f.getLayoutParams()).leftMargin);
        this.g2 = (this.a.getMeasuredWidth() / 2.0f) - ((this.r.getExactWidth() * 0.5f) + (((FrameLayout.LayoutParams) this.r.getLayoutParams()).leftMargin + (this.v5 ? 0 : this.r.getPaddingLeft())));
        this.D6 = this.v5 ? 0.0f : this.r.getPaddingLeft();
        if (this.J1 != 2) {
            this.v0.setAlpha(1.0f);
        }
        this.Y.setAlpha(1.0f);
        this.f0.setAlpha(1.0f);
    }

    public final boolean E2(boolean[] zArr, boolean z, org.telegram.ui.ActionBar.e eVar, TLRPC.TL_error tL_error) {
        zArr[0] = false;
        if (tL_error == null || !"INVITE_REQUEST_SENT".equals(tL_error.text)) {
            return true;
        }
        kh7.s1(this.currentAccount).Z3.edit().putLong("dialog_join_requested_time_" + this.i1, System.currentTimeMillis()).commit();
        Activity parentActivity = getParentActivity();
        boolean z2 = ne2.T(this.F2) && !this.F2.megagroup;
        int i = q06.p1;
        q06.z0(parentActivity, this, c41.b0(this), z2);
        if (!z || this.P4 != -1) {
            f4();
            my8 my8Var = this.d;
            if (my8Var != null) {
                my8Var.f();
            }
        }
        if (eVar instanceof bw1) {
            ((bw1) eVar).Xb(false, true);
        }
        return false;
    }

    public final void E3() {
        Long l;
        if (this.T5 != null) {
            return;
        }
        w7a[] w7aVarArr = new w7a[1];
        Rect rect = pl.Q;
        ot1 ot1Var = this.f;
        if (ot1Var != null) {
            Drawable rightDrawable = ot1Var.getRightDrawable();
            ot1 ot1Var2 = this.f;
            if (rightDrawable == null) {
                rect.set(ot1Var2.getWidth() - 1, (this.f.getHeight() / 2) - 1, this.f.getWidth() + 1, (this.f.getHeight() / 2) + 1);
            } else {
                rect.set(ot1Var2.getRightDrawable().getBounds());
                rect.offset((int) ((this.f.getScaleX() - 1.0f) * rect.centerX()), 0);
                rect.offset((int) this.f.getX(), (int) this.f.getY());
            }
        }
        int i = this.f.getScaleX() < 1.5f ? 16 : 32;
        int M = (-(this.Z.getHeight() - rect.centerY())) - pl.M(i);
        float M2 = pl.M(324.0f);
        Point point = pl.q;
        int min = (int) Math.min(M2, point.x * 0.95f);
        int centerX = rect.centerX();
        int b = p1f.b(centerX - (min / 2), 0, point.x - min);
        gx8 gx8Var = new gx8(this, this, getParentActivity(), Integer.valueOf(Math.max(0, centerX - b)), this.F2 == null ? 0 : 9, this.A0, i, w7aVarArr);
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e1));
        if (X1 != null) {
            gx8Var.setExpireDateHint(uh3.g(X1.emoji_status));
        }
        Long l2 = this.F;
        if (l2 != null) {
            gx8Var.setSelected(l2);
        } else {
            cm cmVar = this.G;
            if (cmVar != null) {
                Drawable drawable = cmVar.f[0];
                if (drawable instanceof em) {
                    l = Long.valueOf(((em) drawable).h());
                    gx8Var.setSelected(l);
                }
            }
            l = null;
            gx8Var.setSelected(l);
        }
        gx8Var.setSaveState(3);
        gx8Var.y(this.G, this.f);
        hx8 hx8Var = new hx8(this, gx8Var);
        this.T5 = hx8Var;
        w7aVarArr[0] = hx8Var;
        int[] iArr = new int[2];
        ot1 ot1Var3 = this.f;
        if (ot1Var3 != null) {
            ot1Var3.getLocationOnScreen(iArr);
        }
        w7aVarArr[0].showAsDropDown(this.fragmentView, b, M, 51);
        w7aVarArr[0].a();
    }

    @Override // ll3
    public final boolean F() {
        return false;
    }

    public final void F2(TLRPC.User user, String str, boolean z, boolean z2) {
        crb.c(getParentActivity(), this.currentAccount, a(), user, str, z, z2, this.A0);
    }

    public final void F3() {
        int i = 0;
        this.O.L0.setReordering(false);
        wx8 wx8Var = this.O;
        zna znaVar = wx8Var.L0;
        if (wx8Var.y1 != null && znaVar != null) {
            boolean p0 = wx8Var.p0();
            ArrayList arrayList = new ArrayList();
            ArrayList<Integer> tabIds = znaVar.getTabIds();
            int size = tabIds.size();
            while (i < size) {
                Integer num = tabIds.get(i);
                i++;
                TLRPC.ProfileTab a0 = bqa.a0(num.intValue(), p0);
                if (a0 != null) {
                    arrayList.add(a0);
                }
            }
        }
        this.O.S1(true);
        this.E5.animate().translationY(pl.M(69.0f)).setDuration(180L).setInterpolator(j63.h).withEndAction(new ha6(this, (byte) 17)).start();
        c41.b0(this).Q(R.raw.contact_check, 36, "Tab order changed.").j();
    }

    public final void G1() {
        ue9 ue9Var;
        View view;
        if (this.a.getVisibility() == 0) {
            if (this.Q) {
                this.O.setVisibleHeight(this.a.getMeasuredHeight() - this.O.getTop());
            }
            if (this.a.getChildCount() <= 0 || this.G1) {
                return;
            }
            int i = 0;
            while (true) {
                if (i >= this.a.getChildCount()) {
                    view = null;
                    break;
                } else {
                    if (RecyclerView.S(this.a.getChildAt(i)) == 0) {
                        view = this.a.getChildAt(i);
                        break;
                    }
                    i++;
                }
            }
            if (view != null) {
                pw8 pw8Var = this.a;
                View G = pw8Var.G(view);
                ue9Var = (dd9) (G != null ? pw8Var.U(G) : null);
            }
            int top = view == null ? 0 : view.getTop();
            int i2 = (top < 0 || (ue9Var != null ? ue9Var.b() : -1) != 0) ? 0 : top;
            float a = view == null ? 1.0f : p1f.a((-top) / pl.M(12.0f), 0.0f, 1.0f);
            if (this.R5 != a) {
                this.R5 = a;
                V3();
            }
            byte b = 1;
            boolean z = this.r0 == null && this.actionBar.o0;
            int i3 = this.N4;
            if (i3 != -1 && !z) {
                dd9 dd9Var = (dd9) this.a.L(i3);
                z = dd9Var != null && dd9Var.a.getTop() <= 0;
            }
            if (this.X5 != z) {
                this.X5 = z;
                H1();
                AnimatorSet animatorSet = this.U5;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                AnimatorSet animatorSet2 = this.V5;
                if (animatorSet2 != null) {
                    animatorSet2.cancel();
                }
                X3(true);
                d4();
                i4(false);
                ArrayList arrayList = new ArrayList();
                arrayList.add(ObjectAnimator.ofFloat(this.actionBar, this.Y5, z ? 1.0f : 0.0f));
                this.O.L0.setOpen(z);
                if (z) {
                    arrayList.add(ObjectAnimator.ofFloat(this, this.p5, 0.0f));
                }
                if (this.v0 != null || this.w0 != null) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new fw8(this, b));
                    arrayList.add(ofFloat);
                }
                J1();
                AnimatorSet animatorSet3 = new AnimatorSet();
                this.U5 = animatorSet3;
                animatorSet3.playTogether(arrayList);
                this.U5.setInterpolator(j63.f);
                this.U5.addListener(new cx8(this, b));
                this.U5.setDuration(150L);
                this.U5.start();
                rt7.e().k(rt7.w4, Boolean.TRUE);
            }
            float f = i2;
            if (this.Q1 == f || this.H1) {
                return;
            }
            this.Q1 = f;
            this.d1.invalidate();
            if (this.J1 != 0) {
                this.M1 = this.Q1 > ((float) X1());
            }
            O2(true);
        }
    }

    public final /* synthetic */ void G2() {
        kh7.s1(this.currentAccount).j0(null);
        this.V.I(0);
        this.W.I(0);
    }

    public final void G3() {
        if (!this.q2) {
            ax8 ax8Var = this.r;
            if (ax8Var != null) {
                Object tag = ax8Var.getTag();
                boolean z = tag instanceof Integer;
                ax8 ax8Var2 = this.r;
                if (z) {
                    ax8Var2.setTextColor(A1(lvb.v0(((Integer) tag).intValue(), this.A0), Boolean.valueOf(this.K0[0])));
                } else {
                    ax8Var2.setTextColor(A1(lvb.v0(lvb.B8, this.A0), Boolean.TRUE));
                }
            }
            Drawable drawable = this.x;
            if (drawable != null) {
                drawable.setColorFilter(this.n6 != null ? -1 : lvb.v0(lvb.gd, this.A0), PorterDuff.Mode.MULTIPLY);
            }
            p0a p0aVar = this.L;
            if (p0aVar != null) {
                p0aVar.b(lvb.v0(lvb.h8, this.A0));
            }
            ot1 ot1Var = this.f;
            if (ot1Var != null) {
                ot1Var.setTextColor(lvb.v0(lvb.mi, this.A0));
            }
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null) {
                aVar.L(this.n6 == null ? lvb.v0(lvb.v8, this.A0) : -1, false);
                this.actionBar.K(this.n6 != null ? 553648127 : lvb.v0(lvb.f8, this.A0), false);
            }
        }
        M3();
        m4();
    }

    public final void H1() {
        wx8 wx8Var = this.O;
        if (wx8Var != null) {
            wx8Var.setPagesVisibleOverscanTop((this.X5 || this.W5 > 0.0f) ? ConnectionsManager.DEFAULT_DATACENTER_ID : 0);
        }
    }

    public final void H2(TLRPC.User user) {
        if (this.a4 >= 0) {
            if (this.N4 == -1) {
                f4();
                this.d.f();
            } else {
                Z3(false, false);
            }
        }
        if (this.N4 == -1) {
            if (this.o2 || pl.Q1()) {
                this.a.setPadding(0, d2(), 0, 0);
                this.k2.cancel();
                float[] fArr = this.n2;
                fArr[0] = 1.0f;
                fArr[1] = 0.0f;
                o3(1.0f);
                this.Q1 = d2();
            } else {
                int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? pl.m : 0);
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.a.getMeasuredWidth(), TLObject.FLAG_30);
                int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(this.a.getMeasuredHeight(), 0);
                int i = 0;
                int i2 = 0;
                while (true) {
                    my8 my8Var = this.d;
                    if (i >= my8Var.e.O2) {
                        break;
                    }
                    ue9 a = my8Var.a(null, my8Var.d(i));
                    View view = a.a;
                    this.d.t(a, i);
                    view.measure(makeMeasureSpec, makeMeasureSpec2);
                    i2 += view.getMeasuredHeight();
                    i++;
                }
                int max = Math.max(0, this.fragmentView.getMeasuredHeight() - ((d2() + i2) + currentActionBarHeight));
                pw8 pw8Var = this.a;
                pw8Var.setPadding(0, pw8Var.getPaddingTop(), 0, max);
            }
        }
        this.M.m(this.i1, user, 8);
    }

    public final void H3() {
        k66 k66Var;
        if (this.a0 == null || this.r == null) {
            return;
        }
        int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? pl.m : 0);
        rv8 rv8Var = this.a0;
        boolean z = this.G1;
        rv8Var.e = z;
        if (z && this.J1 == 2 && (k66Var = this.Y) != null) {
            this.a0.f = this.Y.getY() + (this.Y.getScaleY() * k66Var.getHeight());
            this.a0.setAlpha(this.T1);
            rv8 rv8Var2 = this.a0;
            float measuredWidth = this.a.getMeasuredWidth();
            rv8Var2.x = pl.M(74.0f);
            rv8Var2.setTranslationY(measuredWidth);
            rv8Var2.invalidate();
        } else {
            rv8Var.f = -1.0f;
            float f = currentActionBarHeight;
            float M = (this.Q1 + f) - pl.M((this.L4 || this.M4) ? 25.0f : 0.0f);
            float min = Math.min(pl.M(74.0f), M - f);
            rv8 rv8Var3 = this.a0;
            rv8Var3.x = min;
            rv8Var3.setTranslationY(M - min);
            rv8Var3.invalidate();
        }
        ImageView imageView = this.P0;
        if (imageView == null || imageView.getTag() == null) {
            return;
        }
        this.a0.getClass();
        if (this.P0.getVisibility() == 0) {
            this.P0.setVisibility(8);
        }
        if (this.P0.getTag() instanceof s7) {
            ((s7) this.P0.getTag()).setAlpha(1.0f);
        }
    }

    @Override // as5
    public final void I(float f) {
        yf5 yf5Var = this.h0;
        if (yf5Var == null) {
            return;
        }
        yf5Var.setProgress(f);
        this.o0.O(this.L2, f);
    }

    public final void I1() {
        byte b = this.J1;
        float f = 0.0f;
        if (b == 1 && (!this.r5 || this.G1)) {
            this.y6 = 0.0f;
        } else if (b != 2 || (this.r5 && !this.G1)) {
            long j = this.e1;
            long j2 = nic.h(this.currentAccount).n;
            float f2 = this.l2;
            float f3 = this.t5;
            if (j == j2) {
                this.y6 = (1.0f - f3) * f2;
            } else {
                this.y6 = f2 * f3;
            }
        } else {
            ax8 ax8Var = this.r;
            this.y6 = ax8Var == null ? 0.0f : ax8Var.getAlpha();
        }
        boolean z = this.e1 == nic.h(this.currentAccount).n;
        if (z && this.v5) {
            this.u5 = pl.M(28.0f) * this.y6;
            ax8 ax8Var2 = this.r;
            if (ax8Var2 != null) {
                ax8Var2.setTranslationX(g2(this.C6, this.E6));
                this.Z.invalidate();
            }
        }
        if (z) {
            if (this.v5) {
                f = this.l2;
            }
        } else if (this.w5) {
            f = this.y6;
        }
        yy8 yy8Var = this.G6;
        if (yy8Var != null) {
            yy8Var.e = 1.0f - f;
            yy8Var.invalidateSelf();
        }
        this.B6 = f > 0.5f;
        d4();
    }

    public final void I2(ValueAnimator valueAnimator, float f, boolean z) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.V1 = floatValue;
        float f2 = (floatValue - 0.5f) / 0.5f;
        float f3 = (0.5f - floatValue) / 0.5f;
        if (f2 < 0.0f) {
            f2 = 0.0f;
        }
        if (f3 < 0.0f) {
            f3 = 0.0f;
        }
        float f4 = -f;
        this.U1 = (int) ((1.0f - floatValue) * f4);
        this.b.setTranslationY(floatValue * f);
        this.P.setTranslationY(f * this.V1);
        this.a.setTranslationY((1.0f - this.V1) * f4);
        this.a.setScaleX(1.0f - ((1.0f - this.V1) * 0.01f));
        this.a.setScaleY(1.0f - ((1.0f - this.V1) * 0.01f));
        this.a.setAlpha(this.V1);
        O2(true);
        this.a.setAlpha(f2);
        this.b.setAlpha(1.0f - this.V1);
        this.b.setScaleX((this.V1 * 0.05f) + 1.0f);
        this.b.setScaleY((this.V1 * 0.05f) + 1.0f);
        this.P.setAlpha(1.0f - f2);
        this.Y.setAlpha(f2);
        this.f0.setAlpha(f2);
        bx8 bx8Var = this.v0;
        if (bx8Var != null) {
            bx8Var.setAlpha(f2);
        }
        this.f.setAlpha(f2);
        this.r.setAlpha(this.X5 ? 0.0f : f2);
        this.U0.getSearchField().setAlpha(f3);
        if (z && this.V1 < 0.7f) {
            usa usaVar = this.U0;
            if (usaVar.G.getWidth() != 0 && !usaVar.e.isFocused()) {
                usaVar.e.requestFocus();
                pl.G3(usaVar.e);
            }
        }
        this.U0.getSearchContainer().setVisibility(this.V1 < 0.5f ? 0 : 8);
        int i = this.V1 > 0.5f ? 0 : 8;
        usa usaVar2 = this.T0;
        if (usaVar2 != null) {
            usaVar2.setVisibility(i);
            this.T0.setAlpha(f2);
        }
        this.U0.setVisibility(i);
        this.actionBar.F(this.V1 < 0.5f);
        usa usaVar3 = this.T0;
        if (usaVar3 != null) {
            usaVar3.setAlpha(f2);
        }
        this.U0.setAlpha(f2);
        this.d1.invalidate();
        this.fragmentView.invalidate();
    }

    public final void I3() {
        if (this.Z0 == null || this.a1 == null) {
            return;
        }
        TLRPC.UserFull userFull = this.w2;
        int i = (userFull == null && this.v2 == null) ? 0 : userFull != null ? userFull.ttl_period : this.v2.ttl_period;
        this.t0.b(i);
        this.a1.u(i);
    }

    public final void J1() {
        p2b p2bVar = this.T;
        if (p2bVar != null) {
            p2bVar.setVisibility(!this.X5 && this.d6);
        }
    }

    public final void J2() {
        ia7.b(getParentActivity(), this.currentAccount, a(), true, null, new ha6(this, (byte) 24), this.A0);
    }

    public final void J3() {
        if (this.y5 != null) {
            wx8 wx8Var = this.O;
            boolean z = ((wx8Var == null || !wx8Var.isAttachedToWindow()) ? (float) pl.M(72.0f) : ((float) pl.M(232.0f)) - (((float) this.a.getMeasuredHeight()) - this.O.getY())) <= 0.0f;
            dn0 dn0Var = this.S5;
            dn0Var.a(z, true);
            float f = dn0Var.e;
            this.y5.setTranslationY(pl.W1(f, pl.M(60.0f), 0));
            this.y5.setAlpha(f);
            this.y5.setVisibility(f <= 0.0f ? 4 : 0);
            u31 u31Var = u31.x;
            if (u31Var != null) {
                u31Var.l();
            }
        }
    }

    @Override // roa
    public final void K() {
        k3(false);
    }

    public final void K1(int i) {
        boolean x0 = bqa.x0(this.O.getClosestTab());
        if (i == this.M6 && x0 == this.N6) {
            return;
        }
        this.M6 = i;
        this.N6 = x0;
        if (x0) {
            b61[] b61VarArr = this.C5;
            if (i > 0) {
                b61VarArr[0].i(ag6.G(i, "HideStoriesFromAlbum", new Object[0]), true, true);
                return;
            } else {
                b61VarArr[0].i(this.B5, true, true);
                return;
            }
        }
        if (i > 0 || !kh7.s1(this.currentAccount).l5()) {
            this.C5[0].i(ag6.G(i, "ArchiveStories", new Object[0]), true, true);
        } else {
            this.C5[0].i(this.A5, true, true);
        }
    }

    public final void K2(TLRPC.EmojiStatus emojiStatus, TLRPC.User user, ot1 ot1Var) {
        lr5 b;
        String str;
        if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            l11.u(getParentActivity(), "https://" + getMessagesController().P2 + "/nft/" + ((TLRPC.TL_emojiStatusCollectible) emojiStatus).slug);
            return;
        }
        zr8 zr8Var = new zr8(this, this.currentAccount, user, null, null, this.A0);
        ot1Var.getLocationOnScreen(new int[2]);
        zr8Var.m2 = ot1Var.j0;
        zr8Var.n2 = ot1Var.k0;
        zr8Var.q2 = ot1Var.getScaleX();
        zr8Var.o2 = ot1Var.getLeft();
        zr8Var.p2 = ot1Var.getTop();
        zr8Var.r2 = ot1Var;
        Drawable rightDrawable = ot1Var.getRightDrawable();
        cm cmVar = this.G;
        if (rightDrawable == cmVar && cmVar != null) {
            Drawable drawable = cmVar.f[0];
            if (drawable instanceof em) {
                zr8Var.q2 *= 0.98f;
                TLRPC.Document document = ((em) drawable).e;
                if (document != null) {
                    bf0 bf0Var = new bf0(getParentActivity());
                    pnb d = nr3.d(document.thumbs, lvb.m6, 0.2f, false);
                    TLRPC.PhotoSize x = ze4.x(document.thumbs, 90, false, null, false);
                    if ("video/webm".equals(document.mime_type)) {
                        b = lr5.b(document);
                        if (d != null) {
                            d.e = 512;
                            d.f = 512;
                        }
                        str = "160_160_g";
                    } else {
                        if (d != null && e97.L2(document, false)) {
                            d.e = 512;
                            d.f = 512;
                        }
                        b = lr5.b(document);
                        str = "160_160";
                    }
                    lr5 lr5Var = b;
                    String str2 = str;
                    bf0Var.setLayerNum(7);
                    bf0Var.setRoundRadius(pl.M(4.0f));
                    bf0Var.k(lr5Var, str2, lr5.c(x, document), "140_140", d, document);
                    if (((em) this.G.f[0]).c()) {
                        bf0Var.setColorFilter(new PorterDuffColorFilter(lvb.v0(lvb.v6, this.A0), PorterDuff.Mode.SRC_IN));
                        zr8Var.t2 = e97.j1(document);
                    } else {
                        zr8Var.t2 = e97.j1(document);
                    }
                    zr8Var.s2 = bf0Var;
                    zr8Var.v2 = true;
                }
            }
        }
        showDialog(zr8Var);
    }

    public final void K3() {
        ok5 ok5Var = this.I6;
        if (ok5Var != null) {
            ok5Var.p(0.0f, (this.f.getScaleX() * this.f.getRightDrawableX()) + this.f.getX() + (-ok5Var.getPaddingLeft()));
            float U1 = pl.U1(this.m2, this.n2);
            this.I6.setTranslationY(((this.f.getY() + (-r2.getPaddingBottom())) - pl.M(24.0f)) + pl.W1(U1, pl.M(6.0f), -pl.M(12.0f)));
            this.I6.i(mo2.f(U1, this.J6, 1342177280));
            boolean z = this.Q1 >= ((float) pl.M(82.0f));
            Boolean bool = this.K6;
            if (bool == null || bool.booleanValue() != z) {
                ViewPropertyAnimator animate = this.I6.animate();
                this.K6 = Boolean.valueOf(z);
                xq8.t(animate.alpha(z ? 1.0f : 0.0f), j63.g, 200L);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:211:0x03cd, code lost:
    
        if (ne2.q0(r1, kh7.s1(r1).j4.f(r2.id, r13)) != false) goto L166;
     */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0468  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x046a  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x06ae  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x071b  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x06df  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0756  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0761  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0782  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x079b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x07c2  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0856  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0746  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void L1(boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        TLRPC.ChatFull chatFull;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        boolean z14;
        TLRPC.TL_chatAdminRights tL_chatAdminRights2;
        boolean z15;
        TLRPC.ChatFull chatFull2;
        bs5 bs5Var;
        rv8 rv8Var;
        boolean z16;
        boolean z17;
        boolean z18;
        long j;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar == null || this.T0 == null) {
            return;
        }
        Context context = aVar.getContext();
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.T0.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        }
        this.O0 = false;
        this.M0 = false;
        this.L0 = false;
        this.N0 = false;
        this.A1 = false;
        boolean z19 = true;
        if (this.e1 == 0) {
            if (this.f1 != 0) {
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.f1));
                this.p1 = false;
                if (this.g1 == 0 && ne2.w(1, M0)) {
                    M1(context);
                }
                if (ne2.T(M0)) {
                    if (this.q1) {
                        int i = this.currentAccount;
                        long j2 = this.g1;
                        if (!ne2.y(15, M0)) {
                            if (M0 != null && M0.forum) {
                            }
                        }
                        this.O0 = true;
                    } else if (ne2.N(M0) || (M0.megagroup && ne2.w(1, M0))) {
                        this.O0 = true;
                    }
                    if (this.v2 != null) {
                        if (ne2.w(14, M0) && this.v2.call == null) {
                            this.T0.e(15, R.drawable.msg_voicechat, (!M0.megagroup || M0.gigagroup) ? ag6.M0(2131744502, null) : ag6.M0(2131744500, null));
                            this.p1 = true;
                            if (!M0.megagroup || M0.gigagroup) {
                                z15 = false;
                                z12 = true;
                                chatFull2 = this.v2;
                                if ((!chatFull2.can_view_stats || chatFull2.can_view_revenue || chatFull2.can_view_stars_revenue || getMessagesController().O1().i(a())) && this.g1 == 0) {
                                    this.T0.e(19, R.drawable.msg_stats, ag6.M0(2131744490, null));
                                }
                                le2 g1 = getMessagesController().g1(this.f1, false, null);
                                this.M0 = g1 == null;
                                z11 = g1 == null || z15;
                            } else {
                                z15 = true;
                            }
                        } else {
                            z15 = false;
                        }
                        z12 = false;
                        chatFull2 = this.v2;
                        if (!chatFull2.can_view_stats) {
                        }
                        this.T0.e(19, R.drawable.msg_stats, ag6.M0(2131744490, null));
                        le2 g12 = getMessagesController().g1(this.f1, false, null);
                        this.M0 = g12 == null;
                        if (g12 == null) {
                        }
                    } else {
                        z11 = false;
                        z12 = false;
                    }
                    getMessagesController().O1();
                    if (M0 == null || !ne2.R(M0) || (!M0.creator && ((tL_chatAdminRights2 = M0.admin_rights) == null || !tL_chatAdminRights2.post_stories))) {
                        getMessagesController().O1();
                        if (M0 != null && ne2.R(M0) && (M0.creator || ((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.edit_stories))) {
                            this.T0.e(39, R.drawable.msg_archive, ag6.M0(2131747484, null));
                        }
                        z13 = false;
                    } else {
                        this.T0.e(39, R.drawable.msg_archive, ag6.M0(2131747484, null));
                        z13 = true;
                    }
                    if (!M0.megagroup) {
                        if (ne2.t0(M0)) {
                            this.T0.e(10, R.drawable.msg_share, ag6.M0(2131752955, null));
                            z3 = !M0.creator;
                        } else {
                            z3 = false;
                        }
                        boolean z20 = e21.a;
                        if (getMessagesController().O3()) {
                            z14 = false;
                        } else {
                            o4b.v(this.currentAccount, false).U();
                            this.T0.e(38, R.drawable.msg_gift_premium, ag6.M0(2131746310, null));
                            usa usaVar = this.T0;
                            TLRPC.ChatFull chatFull3 = this.v2;
                            usaVar.Q(38, chatFull3 != null && chatFull3.stargifts_available);
                            z14 = true;
                        }
                        TLRPC.ChatFull chatFull4 = this.v2;
                        if (chatFull4 == null || chatFull4.linked_chat_id == 0) {
                            z6 = false;
                        } else {
                            this.T0.e(22, R.drawable.msg_discussion, ag6.M0(2131743148, null));
                            z6 = true;
                        }
                        if (this.g1 == 0) {
                            this.T0.e(14, R.drawable.msg_home, ag6.M0(2131754383, null));
                        }
                        TLRPC.Chat chat = this.F2;
                        if (chat.creator) {
                            this.T0.a(-1);
                            this.T0.e(7, R.drawable.msg_leave, ag6.M0(2131748747, null));
                            this.T0.e(45, R.drawable.msg_delete, ag6.M0(2131752388, null)).c(lvb.q7, lvb.p7);
                        } else if (chat.left || chat.kicked) {
                            z8 = z14;
                            z7 = z12;
                            z4 = z13;
                            z19 = false;
                            z5 = z11;
                        } else {
                            this.T0.e(7, R.drawable.msg_leave, ag6.M0(2131748747, null));
                        }
                        z8 = z14;
                        z7 = z12;
                        z4 = z13;
                        z19 = false;
                        z5 = z11;
                        z2 = true;
                        bs5Var = this.r0;
                        usa usaVar2 = this.T0;
                        if (bs5Var == null) {
                        }
                        if (q2()) {
                        }
                        if (this.e1 != 0) {
                            b8 e = this.T0.e(24, R.drawable.msg_report, ag6.M0(2131745903, null));
                            int i2 = lvb.p7;
                            e.c(i2, i2);
                        }
                        if (z19) {
                            this.T0.e(31, R.drawable.msg_leave, ag6.M0(2131748486, null));
                        }
                        if (!this.q2) {
                        }
                        this.L0 = this.M0;
                        rv8Var = this.a0;
                        if (rv8Var == null) {
                        }
                        X3(z);
                        i4(z16);
                    }
                    TLRPC.ChatFull chatFull5 = this.v2;
                    if (chatFull5 == null || !chatFull5.participants_hidden || ne2.N(M0)) {
                        this.A1 = true;
                        this.T0.e(17, R.drawable.msg_search, ag6.M0(2131745429, null));
                    }
                    if (this.q1) {
                        int i3 = this.currentAccount;
                        long j3 = this.g1;
                        if (j3 != 1 && ne2.e(i3, M0, kh7.s1(i3).j4.f(M0.id, j3))) {
                            this.T0.e(23, R.drawable.msg_delete, ag6.J0(1, "DeleteTopics"));
                        }
                    }
                    if (this.g1 == 0) {
                        this.T0.e(14, R.drawable.msg_home, ag6.M0(2131754383, null));
                    }
                    if (M0.creator) {
                        this.T0.a(-1);
                        this.T0.e(7, R.drawable.msg_leave, ag6.M0(2131748734, null));
                        this.T0.e(45, R.drawable.msg_delete, ag6.M0(2131751487, null)).c(lvb.q7, lvb.p7);
                    } else if (M0.left || M0.kicked || this.q1) {
                        z7 = z12;
                        z4 = z13;
                        z3 = false;
                        z19 = false;
                        z6 = false;
                        z8 = false;
                        z5 = z11;
                    } else {
                        this.T0.e(7, R.drawable.msg_leave, ag6.M0(2131748734, null));
                    }
                    z7 = z12;
                    z4 = z13;
                    z3 = false;
                    z19 = false;
                    z6 = false;
                    z8 = false;
                    z5 = z11;
                    z2 = true;
                    bs5Var = this.r0;
                    usa usaVar22 = this.T0;
                    if (bs5Var == null) {
                        usaVar22.e(33, R.drawable.msg_openprofile, ag6.M0(2131745214, null));
                        this.T0.e(21, R.drawable.msg_gallery, ag6.M0(2131745601, null));
                        this.T0.e(35, R.drawable.msg_delete, ag6.M0(2131751555, null));
                    } else {
                        usaVar22.e(21, R.drawable.msg_gallery, ag6.M0(2131745601, null));
                    }
                    if (q2()) {
                        this.T0.u(21);
                    }
                    if (this.e1 != 0 && !this.s2 && !this.s1) {
                        b8 e2 = this.T0.e(24, R.drawable.msg_report, ag6.M0(2131745903, null));
                        int i22 = lvb.p7;
                        e2.c(i22, i22);
                    }
                    if (z19 && !this.s1) {
                        this.T0.e(31, R.drawable.msg_leave, ag6.M0(2131748486, null));
                    }
                    if (!this.q2) {
                        this.T0.u(21);
                        this.T0.u(33);
                        this.T0.S(36);
                        this.T0.u(34);
                        this.T0.u(35);
                    }
                    this.L0 = this.M0;
                    rv8Var = this.a0;
                    if (rv8Var == null) {
                        rv8Var.G = true;
                        rv8Var.o(4, z3);
                        this.a0.o(5, this.M0);
                        this.a0.o(6, this.N0);
                        this.a0.o(2, z6);
                        this.a0.o(9, z2);
                        this.a0.o(12, z4);
                        this.a0.o(10, z5);
                        this.a0.o(11, z7);
                        this.a0.o(3, z8);
                        z16 = false;
                        this.N0 = false;
                        this.M0 = false;
                        if (!z6) {
                            if (this.q1) {
                                this.a0.o(0, true);
                            } else {
                                if (this.f1 != 0) {
                                    TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(this.f1));
                                    if (ne2.c0(M02) || ne2.n0(M02)) {
                                        z16 = false;
                                        this.a0.o(0, true);
                                    } else if (!ne2.T(M02)) {
                                        z16 = false;
                                        this.a0.o(0, true);
                                    }
                                }
                                z16 = false;
                            }
                        }
                        rv8 rv8Var2 = this.a0;
                        if (rv8Var2.G) {
                            rv8Var2.G = z16;
                            rv8Var2.d();
                        }
                    } else {
                        z16 = false;
                    }
                    X3(z);
                    i4(z16);
                }
                if (this.v2 != null) {
                    if (ne2.w(14, M0) && this.v2.call == null) {
                        this.T0.e(15, R.drawable.msg_voicechat, ag6.M0(2131744500, null));
                        this.p1 = true;
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    le2 g13 = getMessagesController().g1(this.f1, false, null);
                    this.M0 = g13 != null;
                    if (g13 != null || z10) {
                        z9 = true;
                        if (ne2.w(1, M0)) {
                            this.O0 = true;
                        }
                        if (!ne2.k0(M0) && !ne2.l0(M0) && ((chatFull = this.v2) == null || !chatFull.participants_hidden || ne2.N(M0))) {
                            this.A1 = true;
                            this.T0.e(17, R.drawable.msg_search, ag6.M0(2131745429, null));
                        }
                        if (this.g1 == 0) {
                            this.T0.e(14, R.drawable.msg_home, ag6.M0(2131754383, null));
                        }
                        this.T0.e(7, R.drawable.msg_leave, ag6.M0(2131751530, null));
                        z5 = z9;
                        z2 = true;
                        z3 = false;
                        z4 = false;
                    }
                }
                z9 = false;
                if (ne2.w(1, M0)) {
                }
                if (!ne2.k0(M0)) {
                    this.A1 = true;
                    this.T0.e(17, R.drawable.msg_search, ag6.M0(2131745429, null));
                }
                if (this.g1 == 0) {
                }
                this.T0.e(7, R.drawable.msg_leave, ag6.M0(2131751530, null));
                z5 = z9;
                z2 = true;
                z3 = false;
                z4 = false;
            } else {
                z2 = false;
                z3 = false;
                z4 = false;
                z5 = false;
            }
            z19 = false;
            z6 = false;
            z7 = false;
            z8 = false;
            bs5Var = this.r0;
            usa usaVar222 = this.T0;
            if (bs5Var == null) {
            }
            if (q2()) {
            }
            if (this.e1 != 0) {
            }
            if (z19) {
            }
            if (!this.q2) {
            }
            this.L0 = this.M0;
            rv8Var = this.a0;
            if (rv8Var == null) {
            }
            X3(z);
            i4(z16);
        }
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e1));
        if (X1 == null) {
            return;
        }
        if (bjc.D(X1)) {
            if (this.s1) {
                rv8 rv8Var3 = this.a0;
                if (rv8Var3 != null) {
                    this.O0 = !(rv8Var3.F == 6);
                } else {
                    this.O0 = true;
                }
            }
            if (!this.J0) {
                this.T0.e(30, R.drawable.msg_edit, ag6.M0(2131751235, null));
                if (this.r0 != null) {
                    this.T0.e(36, R.drawable.msg_addphoto, ag6.M0(2131754385, null));
                }
            }
            this.V0 = this.T0.e(40, R.drawable.menu_profile_colors, ag6.M0(2131746354, null));
            L3();
            if (this.s1) {
                this.X0 = this.T0.e(43, R.drawable.menu_username_change, ag6.M0(2131746294, null));
                this.W0 = this.T0.e(42, R.drawable.msg_link2, ag6.M0(2131746353, null));
                Y3();
            }
            z17 = false;
            z18 = false;
        } else {
            if (X1.bot && X1.bot_can_edit) {
                this.O0 = true;
            }
            TLRPC.UserFull userFull = this.w2;
            if (userFull != null && userFull.phone_calls_available) {
                this.M0 = true;
                this.N0 = userFull.video_calls_available;
            }
            if (!this.s2 && getContactsController().g0.get(Long.valueOf(this.e1)) != null) {
                if (this.E2 == null) {
                    M1(context);
                }
                if (!TextUtils.isEmpty(X1.phone)) {
                    this.T0.e(3, R.drawable.msg_share, ag6.M0(2131745133, null));
                }
                this.T0.e(2, R.drawable.msg_block, !this.k1 ? ag6.M0(2131753678, null) : ag6.M0(2131743507, null));
                this.T0.e(4, R.drawable.msg_edit, ag6.M0(2131751239, null));
                this.T0.e(5, R.drawable.msg_delete, ag6.M0(2131751509, null));
            } else if (kh7.K2(X1)) {
                if (this.k1) {
                    this.T0.e(2, R.drawable.msg_block, ag6.M0(2131743507, null));
                }
                this.T0.e(14, R.drawable.msg_home, ag6.M0(2131754383, null));
            } else if (a() != 489000) {
                if (this.E2 == null) {
                    M1(context);
                }
                this.T0.e(14, R.drawable.msg_home, ag6.M0(2131754383, null));
                boolean z21 = this.s2;
                usa usaVar3 = this.T0;
                if (z21) {
                    usaVar3.e(10, R.drawable.msg_share, ag6.M0(2131752955, null));
                    z17 = true;
                } else {
                    usaVar3.e(1, R.drawable.msg_addcontact, ag6.M0(2131754446, null));
                    z17 = false;
                }
                if (!TextUtils.isEmpty(X1.phone)) {
                    this.T0.e(3, R.drawable.msg_share, ag6.M0(2131745133, null));
                }
                boolean z22 = this.s2;
                usa usaVar4 = this.T0;
                if (z22) {
                    usaVar4.e(44, R.drawable.menu_privacy_policy, ag6.M0(2131752986, null));
                    boolean o2 = o2();
                    usa usaVar5 = this.T0;
                    if (o2) {
                        usaVar5.S(44);
                    } else {
                        usaVar5.u(44);
                    }
                    b8 e3 = this.T0.e(24, R.drawable.msg_report, ag6.M0(2131745903, null));
                    int i4 = lvb.p7;
                    e3.c(i4, i4);
                    boolean z23 = this.k1;
                    usa usaVar6 = this.T0;
                    if (z23) {
                        usaVar6.e(2, R.drawable.msg_retry, ag6.M0(2131752968, null));
                    } else {
                        usaVar6.e(2, R.drawable.msg_block2, ag6.M0(2131751531, null)).c(i4, i4);
                    }
                } else {
                    usaVar4.e(2, R.drawable.msg_block, !this.k1 ? ag6.M0(2131753678, null) : ag6.M0(2131743507, null));
                }
                if (!bjc.z(X1) && !this.s2 && this.E2 == null && !this.k1) {
                    j = this.e1;
                    if (j != 333000 && j != 777000 && j != 42777) {
                        boolean z24 = e21.a;
                        if (!X1.self || X1.bot || kh7.K2(X1) || getMessagesController().O3()) {
                            z18 = false;
                        } else {
                            o4b.v(this.currentAccount, false).U();
                            this.T0.e(38, R.drawable.msg_gift_premium, ag6.M0(2131746311, null));
                            z18 = true;
                        }
                        if (getMessagesController().n4.x0.f && !kh7.K2(X1) && !bjc.C(X1.id)) {
                            this.T0.e(48, R.drawable.ic_gram, ag6.M0(2131742589, null));
                        }
                        this.T0.e(20, R.drawable.msg_secret, ag6.M0(2131744510, null));
                        usa usaVar7 = this.T0;
                        TL_account.RequirementToContact P2 = getMessagesController().P2(this.e1);
                        usaVar7.Q(20, P2 != null || (P2 instanceof TL_account.requirementToContactEmpty));
                        if (this.w2 != null) {
                            this.T0.e(46, R.drawable.menu_share_off_24, ag6.M0(2131751385, null));
                            this.T0.e(47, R.drawable.menu_share_on_24, ag6.M0(2131751107, null));
                            TLRPC.UserFull userFull2 = this.w2;
                            boolean z25 = (userFull2.noforwards_my_enabled || userFull2.noforwards_peer_enabled) ? false : true;
                            this.T0.Q(46, z25);
                            this.T0.Q(47, !z25);
                        }
                        if (!this.s2 && getContactsController().g0.get(Long.valueOf(this.e1)) != null) {
                            this.T0.e(14, R.drawable.msg_home, ag6.M0(2131754383, null));
                        }
                        z19 = false;
                    }
                }
                z18 = false;
                if (!this.s2) {
                    this.T0.e(14, R.drawable.msg_home, ag6.M0(2131754383, null));
                }
                z19 = false;
            }
            z17 = false;
            if (!bjc.z(X1)) {
                j = this.e1;
                if (j != 333000) {
                    boolean z242 = e21.a;
                    if (X1.self) {
                    }
                    z18 = false;
                    if (getMessagesController().n4.x0.f) {
                        this.T0.e(48, R.drawable.ic_gram, ag6.M0(2131742589, null));
                    }
                    this.T0.e(20, R.drawable.msg_secret, ag6.M0(2131744510, null));
                    usa usaVar72 = this.T0;
                    TL_account.RequirementToContact P22 = getMessagesController().P2(this.e1);
                    usaVar72.Q(20, P22 != null || (P22 instanceof TL_account.requirementToContactEmpty));
                    if (this.w2 != null) {
                    }
                    if (!this.s2) {
                    }
                    z19 = false;
                }
            }
            z18 = false;
            if (!this.s2) {
            }
            z19 = false;
        }
        z8 = z18;
        z4 = false;
        z5 = false;
        z6 = false;
        z7 = false;
        z3 = z17;
        z2 = false;
        bs5Var = this.r0;
        usa usaVar2222 = this.T0;
        if (bs5Var == null) {
        }
        if (q2()) {
        }
        if (this.e1 != 0) {
        }
        if (z19) {
        }
        if (!this.q2) {
        }
        this.L0 = this.M0;
        rv8Var = this.a0;
        if (rv8Var == null) {
        }
        X3(z);
        i4(z16);
    }

    public final void L2(boolean z) {
        boolean c0 = ne2.c0(this.F2);
        TLRPC.Chat chat = this.F2;
        rj.r(this, false, chat, null, false, c0 || z || (chat != null && chat.creator), z, !c0, new sv8(this, (byte) 11));
    }

    public final void L3() {
        if (getParentActivity() == null || this.V0 == null) {
            return;
        }
        if (getUserConfig().p()) {
            this.V0.setIcon(R.drawable.menu_profile_colors);
            return;
        }
        Drawable drawable = getParentActivity().getDrawable(R.drawable.menu_profile_colors_locked);
        drawable.setColorFilter(new PorterDuffColorFilter(lvb.v0(lvb.F8, this.A0), PorterDuff.Mode.SRC_IN));
        this.X6 = drawable;
        Drawable drawable2 = getParentActivity().getDrawable(R.drawable.msg_gallery_locked2);
        drawable2.setColorFilter(new PorterDuffColorFilter(mo2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
        this.V0.setIcon(new lb8(drawable, drawable2, pl.M(1.0f), -pl.M(1.0f)));
    }

    public final void M1(Context context) {
        int i;
        this.a1 = new y70(context, this.T0.getPopupLayout().getSwipeBack(), new qj4((Object) this, (byte) 29), false, 0, this.A0);
        if (this.i1 > 0 || this.e1 > 0) {
            int v0 = lvb.v0(lvb.n6, this.A0);
            y70 y70Var = this.a1;
            ya6 ya6Var = (ya6) y70Var.e;
            if (ya6Var != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) ag6.M0(2131753833, null));
                spannableStringBuilder.append((CharSequence) "\n\n");
                spannableStringBuilder.append((CharSequence) pl.M2(ag6.M0(2131753832, null), v0, new f00(y70Var, (byte) 6)));
                ya6Var.setText(spannableStringBuilder);
            }
        }
        TLRPC.UserFull userFull = this.w2;
        if (userFull == null) {
            TLRPC.ChatFull chatFull = this.v2;
            i = chatFull != null ? chatFull.ttl_period : 0;
        } else {
            i = userFull.ttl_period;
        }
        e0c a = e0c.a(i);
        this.t0 = a;
        this.Z0 = this.T0.i(0, a, ag6.M0(2131753831, null), (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.a1.b);
        this.T0.a(-1);
        I3();
    }

    public final void M3() {
        N3(this.m6);
    }

    public final void N1() {
        if (this.fragmentView == null || !this.v6 || this.z2 == null || getParentActivity() == null) {
            return;
        }
        fz8 fz8Var = this.H6;
        if (fz8Var != null) {
            fz8Var.b(this.z2);
            this.H6.invalidate();
        } else {
            fz8 fz8Var2 = new fz8(this, this.z2);
            this.H6 = fz8Var2;
            ((FrameLayout) this.fragmentView).addView(fz8Var2, j0f.e(-1, -1, 55));
        }
    }

    public final boolean N2() {
        return getMessagesController().O1().J(a()) && !this.q1;
    }

    public final void N3(float f) {
        int S0;
        ah7 ah7Var = this.n6;
        if (ah7Var != null) {
            S0 = mo2.f(0.25f, ah7Var.m(lvb.I.o()), -1);
        } else {
            S0 = pl.S0(this.W5, 1.0f, lvb.v0(lvb.qi, this.A0), lvb.v0(lvb.Fj, this.A0));
        }
        int f2 = mo2.f(f, S0, -1);
        int i = lvb.Fj;
        int f3 = mo2.f(Math.max(this.W5, this.G5), f2, lvb.v0(i, this.A0));
        cm cmVar = this.G;
        if (cmVar != null) {
            cmVar.k(Integer.valueOf(f3));
        }
        cm cmVar2 = this.H;
        if (cmVar2 != null) {
            cmVar2.k(Integer.valueOf(mo2.f(this.W5, mo2.f(f, S0, -1711276033), lvb.v0(i, this.A0))));
        }
        this.e0.setColor(f3);
        this.m6 = f;
    }

    public final void O1(Context context) {
        nsa nsaVar = this.simpleActionBar;
        if (nsaVar != null) {
            pl.D2(nsaVar);
        }
        mx8 mx8Var = new mx8(this, context, this.A0);
        this.simpleActionBar = mx8Var;
        mx8Var.setTitlesAlpha(0.0f);
        if (!this.r5 && !this.J0 && this.J1 != 0 && this.M1 && !this.N1) {
            this.simpleActionBar.setAlpha(0.0f);
        }
        this.simpleActionBar.setOccupyStatusBar(this.actionBar.getOccupyStatusBar());
        this.simpleActionBar.setMenuOverlayProvider(new wg0(this, (byte) 5));
        boolean z = this.J0;
        nsa nsaVar2 = this.simpleActionBar;
        if (z) {
            nsaVar2.setBackButtonImage(R.drawable.outline_header_qr_24);
            this.simpleActionBar.setBackButtonContentDescription(ag6.M0(2131746174, null));
        } else {
            nsaVar2.setBackButtonImage(R.drawable.ic_ab_back);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ku8(this, (byte) 3));
        if (this.J0) {
            return;
        }
        View backButton = this.simpleActionBar.getBackButton();
        backButton.setOnLongClickListener(new v0(this, backButton, (byte) 7));
    }

    public final void O2(boolean z) {
        float f;
        float f2;
        bf0 currentItemView;
        float f3;
        float f4;
        TLRPC.ChatFull chatFull;
        this.glassEngine.g();
        int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? pl.m : 0);
        float D1 = D1();
        S3();
        pw8 pw8Var = this.a;
        if (pw8Var != null && !this.G1) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) pw8Var.getLayoutParams();
            if (layoutParams.topMargin != currentActionBarHeight) {
                layoutParams.topMargin = currentActionBarHeight;
                this.a.setLayoutParams(layoutParams);
            }
        }
        l4(z);
        if (this.Y != null) {
            this.a.setTopGlowOffset((int) this.Q1);
            this.a.setOverScrollMode((this.Q1 <= ((float) d2()) || this.Q1 >= ((float) ((X1() + this.a.getMeasuredWidth()) - currentActionBarHeight))) ? 0 : 2);
        }
        if (this.Y != null && !this.i6 && this.G1) {
            C1();
            return;
        }
        int d2 = d2();
        if (this.Y != null) {
            if (this.a0 != null && this.f1 != 0) {
                this.a0.o(2, (!ne2.T(this.F2) || this.F2.megagroup || (chatFull = this.v2) == null || chatFull.linked_chat_id == 0) ? false : true);
            }
            l4(z);
            float translationY = this.actionBar.getTranslationY() + (io9.u(D1, 1.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f, this.actionBar.getOccupyStatusBar() ? pl.m : 0) - pl.M(21.0f));
            if (this.G1) {
                this.b2 = translationY;
            } else {
                c19 c19Var = this.u0;
                if (c19Var != null) {
                    f4 = -pl.M(29.0f);
                    ct7 ct7Var = c19Var.n;
                    if (ct7Var != null && ct7Var.c) {
                        f4 = ct7Var.e.centerY();
                    }
                } else {
                    f4 = -pl.M(29.0f);
                }
                this.b2 = pl.T1(f4, this.actionBar.getTranslationY() + ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? pl.m : 0)) - pl.M(21.0f)), D1);
            }
            float f5 = this.G1 ? this.S1 : this.Q1;
            float f6 = d2;
            if (f5 > f6 || this.q2) {
                f = 2.0f;
                float x = wx6.x(f5 - f6, (this.a.getMeasuredWidth() - currentActionBarHeight) - e2(), 1.0f, 0.0f);
                this.i2 = x;
                f2 = 18.0f;
                this.c2 = (pl.T1(2.2857144f, 3.2857144f, Math.min(1.0f, x * 3.0f)) / 100.0f) * 42.0f;
                this.d2 = 0.0f;
                bx8 bx8Var = this.v0;
                if (bx8Var != null) {
                    bx8Var.invalidate();
                }
                y09 y09Var = this.w0;
                if (y09Var != null) {
                    y09Var.invalidate();
                }
                float min = Math.min(pl.O(2000.0f), Math.max(pl.O(1100.0f), Math.abs(this.j2))) / pl.O(1100.0f);
                X1();
                boolean z2 = this.p2;
                int i = rt7.w4;
                float[] fArr = this.n2;
                if (!z2 || (!this.G0 && this.i2 < 0.33f)) {
                    if (this.q2) {
                        this.q2 = false;
                        rt7.e().k(i, Boolean.TRUE);
                        X3(true);
                        usa usaVar = this.T0;
                        if (usaVar != null) {
                            usaVar.u(21);
                            if (this.r0 != null) {
                                this.T0.u(33);
                                this.T0.u(34);
                                this.T0.u(35);
                                this.T0.S(36);
                                this.T0.S(31);
                            }
                        }
                        usa usaVar2 = this.U0;
                        if (usaVar2 != null) {
                            usaVar2.setEnabled(!this.z1);
                        }
                        this.N.f(false, min);
                        this.p0.b(min);
                        this.k2.cancel();
                        this.f0.getImageReceiver().u0 = true;
                        this.f0.getImageReceiver().w0(false);
                        float U1 = pl.U1(this.m2, fArr);
                        fArr[0] = U1;
                        fArr[1] = 0.0f;
                        this.k2.setInterpolator(j63.j);
                        boolean z3 = this.o2;
                        ValueAnimator valueAnimator = this.k2;
                        if (z3) {
                            valueAnimator.setDuration(0L);
                        } else {
                            valueAnimator.setDuration((long) ((U1 * 250.0f) / min));
                        }
                        this.d1.setBackgroundColor(lvb.v0(lvb.a7, this.A0));
                        if (!this.I0 && (currentItemView = this.o0.getCurrentItemView()) != null) {
                            boolean z4 = currentItemView.getImageReceiver().t() instanceof ykc;
                            yw8 yw8Var = this.f0;
                            if (z4) {
                                yw8Var.b0 = false;
                            } else {
                                yw8Var.b0 = true;
                                yw8Var.setForegroundImageDrawable(currentItemView.getImageReceiver().u());
                            }
                        }
                        this.k2.addListener(new cx8(this, (byte) 5));
                        this.f0.setForegroundAlpha(1.0f);
                        this.Y.setVisibility(0);
                        this.o0.setAlpha(0.0f);
                        this.k2.start();
                        this.P1 = false;
                        try {
                            this.Y.performHapticFeedback(3, 1);
                        } catch (Exception unused) {
                        }
                    }
                    this.Y.setScaleX(this.c2);
                    this.Y.setScaleY(this.c2);
                    W1();
                    ValueAnimator valueAnimator2 = this.k2;
                    if (valueAnimator2 == null || !valueAnimator2.isRunning()) {
                        h3();
                        this.f.setTranslationY(this.f2);
                        this.r.setTranslationX(g2(this.g2, this.D6));
                        this.r.setTranslationY(h2(this.h2));
                        K3();
                    }
                } else {
                    if (!this.q2) {
                        if (this.T0 != null) {
                            boolean q2 = q2();
                            usa usaVar3 = this.T0;
                            if (q2) {
                                usaVar3.u(21);
                            } else {
                                usaVar3.S(21);
                            }
                            if (this.r0 != null) {
                                this.T0.S(36);
                                this.T0.S(34);
                                this.T0.S(35);
                                this.T0.u(33);
                                this.T0.u(31);
                            }
                        }
                        usa usaVar4 = this.U0;
                        if (usaVar4 != null) {
                            usaVar4.setEnabled(false);
                        }
                        this.q2 = true;
                        rt7.e().k(i, Boolean.TRUE);
                        X3(true);
                        this.N.f(true, min);
                        this.p0.b(min);
                        this.o0.setCreateThumbFromParent(true);
                        this.o0.getAdapter().g();
                        this.k2.cancel();
                        float U12 = pl.U1(this.m2, fArr);
                        fArr[0] = U12;
                        fArr[1] = 1.0f;
                        bx8 bx8Var2 = this.v0;
                        if (bx8Var2 == null || bx8Var2.x.isEmpty()) {
                            this.k2.setInterpolator(j63.j);
                            this.k2.setDuration((long) (((1.0f - U12) * 250.0f) / min));
                        } else {
                            this.k2.setInterpolator(new xa4((byte) 1));
                            this.k2.setDuration((long) ((((1.0f - U12) * 1.3f) * 250.0f) / min));
                        }
                        this.k2.addListener(new cx8(this, (byte) 4));
                        View m = this.c.m(0);
                        if (!this.P1 && m != null) {
                            this.O1 = true;
                            this.a.B0(((m.getTop() - this.a.getMeasuredWidth()) - X1()) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? pl.m : 0), (int) this.k2.getDuration(), (Interpolator) this.k2.getInterpolator());
                            this.a.P0 = false;
                        }
                        this.g6 = this.f.getTranslationY();
                        this.h6 = this.r.getTranslationY();
                        this.k2.start();
                        this.o0.setAlpha(0.0f);
                        this.o0.setVisibility(0);
                        try {
                            this.Y.performHapticFeedback(0, 1);
                        } catch (Exception unused2) {
                        }
                    }
                    ViewGroup.LayoutParams layoutParams2 = this.o0.getLayoutParams();
                    int i2 = layoutParams2.height;
                    layoutParams2.width = this.a.getMeasuredWidth();
                    float f7 = currentActionBarHeight + f5;
                    int i3 = (int) f7;
                    layoutParams2.height = i3;
                    if (i2 != i3) {
                        this.o0.requestLayout();
                    }
                    if (!this.k2.isRunning()) {
                        float M = (this.G1 && this.J1 == 2) ? (-(1.0f - this.T1)) * pl.M(50.0f) : 0.0f;
                        this.f.setTranslationX(pl.O(18.0f) - this.f.getLeft());
                        this.f.setTranslationY((((f7 - X1()) - pl.O(30.0f)) - this.f.getBottom()) + M);
                        this.r.setTranslationX(g2(pl.O(16.0f) - this.r.getLeft(), 0.0f));
                        this.r.setTranslationY(h2((((f7 - X1()) - pl.O(10.0f)) - this.r.getBottom()) + M));
                        K3();
                    }
                }
            } else {
                f = 2.0f;
                f2 = 18.0f;
            }
            boolean z5 = this.G1;
            if (z5 && this.J1 == 2) {
                float f8 = this.k6;
                float translationY2 = this.actionBar.getTranslationY() + (((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / f) + (this.actionBar.getOccupyStatusBar() ? pl.m : 0)) - (pl.p * 21.0f));
                this.f.setPivotY(r6.getMeasuredHeight());
                this.f.setScaleX(1.38f);
                this.f.setScaleY(1.38f);
                this.c2 = pl.W1(this.T1, 42, rt7.T1) / 100.0f;
                this.d2 = 0.0f;
                bx8 bx8Var3 = this.v0;
                if (bx8Var3 != null) {
                    bx8Var3.setExpandProgress(1.0f);
                }
                y09 y09Var2 = this.w0;
                if (y09Var2 != null) {
                    y09Var2.setExpandProgress(1.0f);
                }
                this.f0.setRoundRadiusForExpand((int) pl.T1(m2(), 0.0f, this.T1));
                this.Y.setTranslationX(pl.T1(f8, 0.0f, this.T1));
                this.Y.setTranslationY(pl.T1((float) Math.ceil(translationY2), 0.0f, this.T1));
                float measuredWidth = ((this.c2 * 100.0f) / 42.0f) * (this.Y.getMeasuredWidth() - pl.M(42.0f));
                this.i0.setTranslationX(this.Y.getX() + pl.M(16.0f) + measuredWidth);
                this.i0.setTranslationY(this.Y.getY() + pl.M(-10.0f) + measuredWidth);
                this.j0.setTranslationX(this.Y.getX() + pl.M(28.0f) + measuredWidth);
                this.j0.setTranslationY(this.Y.getY() + pl.M(26.5f) + measuredWidth);
                this.k0.setTranslationX(this.Y.getX() + pl.M(28.0f) + measuredWidth);
                this.k0.setTranslationY(this.Y.getY() + pl.M(24.0f) + measuredWidth);
                this.l0.setTranslationX(this.Y.getX() + pl.M(28.0f) + measuredWidth);
                this.l0.setTranslationY(this.Y.getY() + pl.M(24.0f) + measuredWidth);
                this.Y.setScaleX(this.c2);
                this.Y.setScaleY(this.c2);
                this.o0.setAlpha(0.0f);
                this.o0.setVisibility(0);
                yw8 yw8Var2 = this.f0;
                float f9 = this.T1;
                float f10 = this.c2;
                yw8Var2.I = f9;
                yw8Var2.J = f10;
                yw8Var2.H = true;
                this.N.e(false, f9);
                this.actionBar.L(mo2.f(this.T1, this.n6 != null ? -1 : lvb.v0(lvb.v8, this.A0), -1), false);
                p0a p0aVar = this.L;
                if (p0aVar != null) {
                    p0aVar.b(mo2.f(this.T1, lvb.v0(lvb.h8, this.A0), -1275068417));
                }
                Drawable drawable = this.x;
                if (drawable != null) {
                    drawable.setColorFilter(this.n6 == null ? mo2.f(this.T1, lvb.v0(lvb.gd, this.A0), -1) : -1, PorterDuff.Mode.MULTIPLY);
                }
                d63 d63Var = this.J;
                if (d63Var != null) {
                    d63Var.a(this.T1);
                    this.f.invalidate();
                }
                d63 d63Var2 = this.K;
                if (d63Var2 != null) {
                    d63Var2.a(this.T1);
                    this.f.invalidate();
                }
                N3(this.T1);
                FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.Y.getLayoutParams();
                layoutParams3.width = (int) pl.T1(pl.O(100.0f), this.a.getMeasuredWidth() / this.c2, this.T1);
                layoutParams3.height = (int) pl.T1(pl.O(100.0f), (this.Q1 + currentActionBarHeight) / this.c2, this.T1);
                this.Y.requestLayout();
                K3();
            } else if (f5 <= f6) {
                if (z5) {
                    this.c2 = pl.W1(D1, 42, 96) / 100.0f;
                    this.d2 = 0.0f;
                    f3 = 1.0f;
                } else {
                    c19 c19Var2 = this.u0;
                    this.c2 = pl.T1(c19Var2 != null ? c19Var2.getHiddenAvatarSizeDp() : 24.0f, 96.0f, D1) / 100.0f;
                    f3 = 1.0f;
                    this.d2 = 1.0f - D1;
                }
                rv8 rv8Var = this.a0;
                if (rv8Var != null) {
                    if (this.G1) {
                        rv8Var.setAlpha(this.T1);
                    } else {
                        rv8Var.setAlpha(f3);
                    }
                }
                bx8 bx8Var4 = this.v0;
                if (bx8Var4 != null) {
                    bx8Var4.invalidate();
                }
                y09 y09Var3 = this.w0;
                if (y09Var3 != null) {
                    y09Var3.h = this.G1;
                    float l = Utilities.l((D1 - 0.3f) / 0.7f);
                    if (y09Var3.f != l) {
                        y09Var3.f = l;
                        y09Var3.invalidate();
                    }
                }
                float T1 = this.G1 ? pl.T1(j2(0), 1.12f, D1) : (0.12f * D1) + 1.0f;
                ValueAnimator valueAnimator3 = this.k2;
                if (valueAnimator3 == null || !valueAnimator3.isRunning()) {
                    this.Y.setScaleX(this.c2);
                    this.Y.setScaleY(this.c2);
                    W1();
                    this.Y.setTranslationY((float) Math.ceil(this.b2));
                    float M2 = (((this.c2 * 100.0f) / 42.0f) * pl.M(42.0f)) - pl.M(42.0f);
                    this.i0.setTranslationX(this.Y.getX() + pl.M(16.0f) + M2);
                    this.i0.setTranslationY(this.Y.getY() + pl.M(-10.0f) + M2);
                    this.j0.setTranslationX(this.Y.getX() + pl.M(28.0f) + M2);
                    this.j0.setTranslationY(this.Y.getY() + pl.M(26.5f) + M2);
                    this.k0.setTranslationX(this.Y.getX() + pl.M(28.0f) + M2);
                    this.k0.setTranslationY(this.Y.getY() + pl.M(24.0f) + M2);
                    this.l0.setTranslationX(this.Y.getX() + pl.M(28.0f) + M2);
                    this.l0.setTranslationY(this.Y.getY() + pl.M(24.0f) + M2);
                } else {
                    ValueAnimator valueAnimator4 = this.k2;
                    cx8 cx8Var = this.e6;
                    valueAnimator4.removeListener(cx8Var);
                    this.k2.addListener(cx8Var);
                }
                float O = ((pl.O(8.0f) + (this.Y.getScaleY() * this.Y.getHeight())) * (this.G1 ? this.T1 : D1)) + ((float) Math.floor(translationY));
                this.f2 = tg4.A(1.0f, this.T1, 0.0f, (pl.M(7.0f) * D1) + pl.M(1.3f) + O);
                this.h2 = (((float) Math.floor(pl.p * 11.0f)) * D1) + O + pl.M(24.0f);
                float M3 = this.G1 ? (this.k6 - pl.M(109.0f)) + pl.M(48.0f) : -pl.O(46.0f);
                yy8 yy8Var = this.G6;
                if (yy8Var != null) {
                    yy8Var.setAlpha((int) (255.0f * D1));
                }
                int measuredWidth2 = this.a.getMeasuredWidth();
                this.f.setScaleX(T1);
                this.f.setScaleY(T1);
                float T12 = this.G1 ? pl.T1(j2(1), 1.0f, D1) : 1.0f;
                this.r.setScaleX(T12);
                this.r.setScaleY(T12);
                P2(0, D1, false);
                FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
                float f11 = measuredWidth2 / f;
                float min2 = f11 - (((Math.min(this.f.getExactWidth(), layoutParams4.width) * T1) * 0.5f) + layoutParams4.leftMargin);
                float f12 = ((FrameLayout.LayoutParams) this.r.getLayoutParams()).width;
                float paddingLeft = (this.v5 || this.r.getExactWidth() > (f12 - ((float) this.r.getPaddingLeft())) - ((float) this.r.getPaddingRight())) ? 0.0f : this.r.getPaddingLeft();
                float min3 = f11 - ((Math.min(this.r.getExactWidth(), f12) * 0.5f) + (r7.leftMargin + paddingLeft));
                this.e2 = min2;
                this.g2 = min3;
                this.D6 = paddingLeft;
                if (this.G1) {
                    min2 = pl.T1(k2(M3, 0, this.f), min2, D1);
                    min3 = pl.T1(k2(M3, 1, this.r), min3, D1);
                }
                ValueAnimator valueAnimator5 = this.k2;
                if (valueAnimator5 == null || !valueAnimator5.isRunning()) {
                    this.f.setTranslationX(min2);
                    this.f.setTranslationY(this.f2);
                    this.r.setTranslationX(g2(min3, this.D6 * D1));
                    this.r.setTranslationY(h2(this.h2));
                }
                FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
                int i4 = layoutParams5.width;
                int min4 = Math.min(layoutParams5.width, (int) ((((pl.Q1() ? pl.M(490.0f) : pl.q.x) - pl.M(f2)) / this.f.getScaleX()) - (this.f.getTranslationX() + layoutParams5.leftMargin)));
                layoutParams5.width = min4;
                if (min4 != i4) {
                    this.f.requestLayout();
                }
                K3();
            }
            ValueAnimator valueAnimator6 = this.k2;
            if (valueAnimator6 == null || !valueAnimator6.isRunning()) {
                P2(0, D1, true);
            }
        }
        Q3(currentActionBarHeight);
        if (D1 >= 1.0f) {
            this.f0.setAlpha(1.0f);
        }
    }

    public final void O3() {
        this.e0.setScaleX(this.f.getScaleX());
        this.e0.setScaleY(this.f.getScaleY());
        this.e0.b((this.f.getScaleX() * this.f.getRightDrawableX()) + this.f.getX(), (this.f.getHeight() - (this.f.getScaleY() * (this.f.getHeight() - this.f.getRightDrawableY()))) + this.f.getY());
    }

    @Override // as5
    public final void P(boolean z, boolean z2) {
        yf5 yf5Var = this.h0;
        if (yf5Var == null) {
            return;
        }
        yf5Var.setProgress(0.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P2(int i, float f, boolean z) {
        float scaleX;
        float f2;
        int i2;
        int i3;
        int ceil;
        ValueAnimator valueAnimator;
        if (this.Q1 > d2() || ((valueAnimator = this.k2) != null && valueAnimator.isRunning())) {
            scaleX = this.f.getScaleX();
        } else {
            if (f < 1.0f) {
                f2 = 1.12f;
                scaleX = 1.0f;
                int M = !pl.Q1() ? pl.M(490.0f) : pl.q.x;
                nsa nsaVar = this.simpleActionBar;
                int max = M - (((int) Math.max(pl.M(64.0f), (nsaVar == null ? nsaVar.D().getTargetPillWidth() : pl.M(46.0f)) + pl.M(18.0f))) << 1);
                int i4 = (int) (max / (i == 0 ? scaleX : 1.0f));
                if (i == 0) {
                    i2 = i;
                } else {
                    int M2 = M - (pl.M(18.0f) << 1);
                    int i5 = (int) (M2 / f2);
                    i2 = M2;
                    i = i5;
                }
                j63 j63Var = j63.i;
                int W1 = pl.W1(j63Var.getInterpolation(f), i4, i);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f.getLayoutParams();
                int i6 = layoutParams.width;
                layoutParams.width = (int) Math.ceil(W1);
                if (z) {
                    int min = Math.min(layoutParams.width, (int) (((M - pl.M(18.0f)) / this.f.getScaleX()) - (this.f.getTranslationX() + layoutParams.leftMargin)));
                    layoutParams.width = min;
                    if (min != i6) {
                        this.f.requestLayout();
                    }
                }
                int W12 = pl.W1(j63Var.getInterpolation(f), max, i2);
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.r.getLayoutParams();
                i3 = layoutParams2.width;
                ceil = (int) Math.ceil(W12);
                layoutParams2.width = ceil;
                if (i3 == ceil) {
                    this.r.requestLayout();
                    return;
                }
                return;
            }
            scaleX = Math.max(this.f.getScaleX(), 1.12f);
        }
        f2 = scaleX;
        if (!pl.Q1()) {
        }
        nsa nsaVar2 = this.simpleActionBar;
        int max2 = M - (((int) Math.max(pl.M(64.0f), (nsaVar2 == null ? nsaVar2.D().getTargetPillWidth() : pl.M(46.0f)) + pl.M(18.0f))) << 1);
        int i42 = (int) (max2 / (i == 0 ? scaleX : 1.0f));
        if (i == 0) {
        }
        j63 j63Var2 = j63.i;
        int W13 = pl.W1(j63Var2.getInterpolation(f), i42, i);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
        int i62 = layoutParams3.width;
        layoutParams3.width = (int) Math.ceil(W13);
        if (z) {
        }
        int W122 = pl.W1(j63Var2.getInterpolation(f), max2, i2);
        FrameLayout.LayoutParams layoutParams22 = (FrameLayout.LayoutParams) this.r.getLayoutParams();
        i3 = layoutParams22.width;
        ceil = (int) Math.ceil(W122);
        layoutParams22.width = ceil;
        if (i3 == ceil) {
        }
    }

    public final void P3() {
        if (this.q1 || !ne2.c0(this.F2)) {
            return;
        }
        qv7 notificationsController = getNotificationsController();
        notificationsController.getMessagesStorage().a.b(new kg2((Object) notificationsController, -this.f1, (Object) new kw8(this, (byte) 0), (byte) 6));
    }

    public final void Q1(float f) {
        ValueAnimator ofFloat;
        boolean z = f > 0.0f;
        this.fragmentView.invalidate();
        AnimatorSet animatorSet = this.q6;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.q6 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        byte b = 2;
        if (z) {
            ofFloat = ValueAnimator.ofFloat(0.0f, f);
            arrayList.add(ofFloat);
        } else {
            ofFloat = ValueAnimator.ofFloat(this.y0.getAlpha() / 255.0f, 0.0f);
            arrayList.add(ofFloat);
        }
        ofFloat.addUpdateListener(new fw8(this, b));
        this.q6.playTogether(arrayList);
        this.q6.setDuration(z ? 150L : 220L);
        if (!z) {
            this.q6.addListener(new cx8(this, (byte) 6));
        }
        this.q6.start();
    }

    public final void Q3(float f) {
        ny8 ny8Var;
        ValueAnimator valueAnimator;
        if (this.q2 || ((ny8Var = this.N) != null && (valueAnimator = ny8Var.h) != null && valueAnimator.isRunning())) {
            ViewGroup.LayoutParams layoutParams = this.N.getLayoutParams();
            layoutParams.width = this.a.getMeasuredWidth();
            layoutParams.height = (int) (this.Q1 + f);
            this.N.requestLayout();
        }
        az8 az8Var = this.d1;
        if (az8Var != null) {
            az8Var.F.setTranslate(0.0f, this.b2 - az8Var.y);
            az8 az8Var2 = this.d1;
            RadialGradient radialGradient = az8Var2.E;
            if (radialGradient != null) {
                radialGradient.setLocalMatrix(az8Var2.F);
            }
            this.d1.invalidate();
        }
        O3();
        H3();
        a4();
    }

    @Override // upa
    public final void R() {
        tpa tpaVar;
        wx8 wx8Var = this.O;
        if (wx8Var != null && (tpaVar = this.R) != null) {
            wx8Var.setNewMediaCounts(tpaVar.c);
        }
        if (this.d != null) {
            Z3(false, false);
        }
        W();
        if (this.w2 != null) {
            resumeDelayedFragmentAnimation();
        }
    }

    public final void R1(int i, View view) {
        ny5 K = ny5.K(this, view);
        K.Z(this.a.Z0(view, false));
        K.w = false;
        K.l(R.drawable.msg_copy, ag6.M0(2131751724, null), new ha6(this, (byte) 5), this.w2 != null);
        K.b(R.drawable.msg_edit, ag6.M0(2131751292, null), new ha6(this, (byte) 6), false);
        K.b(R.drawable.msg_delete, ag6.M0(2131745995, null), new yi7((Object) this, i, (byte) 11), true);
        K.c0();
    }

    public final void R2(boolean z) {
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e1));
        if (X1 != null) {
            if (this.s2 && !kh7.K2(X1)) {
                if (!this.k1 || z) {
                    rj.r(this, false, this.F2, X1, this.E2 != null, true, false, true, new mw8(this, X1));
                    return;
                } else {
                    getMessagesController().u5(new ha6(this, (byte) 26), this.e1);
                    finishFragment();
                    return;
                }
            }
            if (this.k1) {
                getMessagesController().u5(null, this.e1);
                if (c41.a(this)) {
                    c41.d(this, false).j();
                    return;
                }
                return;
            }
            if (this.l1) {
                rj.g0(this, this.e1, X1, null, this.E2, false, null, new ag1(this, (byte) 5), this.A0);
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.A0, getParentActivity());
            String M0 = ag6.M0(2131753677, null);
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = M0;
            qdVar.U = pl.U2(ag6.a0("AreYouSureBlockContact2", null, 2131754104, ix2.m(0, X1.first_name, X1.last_name)));
            alertDialog$Builder.j(ag6.M0(2131753678, null), new sv8(this, (byte) 10));
            alertDialog$Builder.g(ag6.M0(2131752562, null), null);
            showDialog(qdVar);
            TextView textView = (TextView) qdVar.c(-1);
            if (textView != null) {
                jwb.X(textView, lvb.q7, this.A0);
            }
        }
    }

    public final void R3() {
        float min = Math.min(this.d2, 0.25f) / 0.25f;
        boolean z = this.q1;
        c19 c19Var = this.u0;
        if (z) {
            c19Var.setAlpha(1.0f - min);
            this.u0.setBlurIntensity(0.0f);
            this.u0.setGooeyEnabled(false);
            this.u0.setVisibility(this.d2 >= 1.0f ? 8 : 0);
        } else {
            c19Var.setHideProgress(this.d2);
        }
        bx8 bx8Var = this.v0;
        if (bx8Var != null && this.J1 != 2) {
            float f = this.d2;
            bx8Var.setAlpha(f > 0.0f ? pl.T1(1.0f, 0.0f, pl.z1(f, 0.0f, 0.5f)) : 1.0f);
        }
        T3();
    }

    public final boolean S1(final int i, View view) {
        TLRPC.User f;
        String str;
        TLRPC.TL_businessLocation tL_businessLocation;
        final byte b = 0;
        if (this.s1 && (f = getUserConfig().f()) != null) {
            final TLRPC.UserFull userFull = this.w2;
            if (userFull == null) {
                userFull = getMessagesController().Y1(f.id);
            }
            if (userFull != null) {
                String M0 = ag6.M0(2131751724, null);
                String M02 = ag6.M0(2131743788, null);
                if (i == this.L3 || i == this.K3 || i == this.X2) {
                    str = userFull.about;
                    if (i == this.X2) {
                        M02 = ag6.M0(2131753706, null);
                    }
                } else if (i == this.P3) {
                    str = b08.k0(this.currentAccount, f, userFull.business_work_hours);
                    M0 = ag6.M0(2131746339, null);
                    M02 = ag6.M0(2131752734, null);
                } else if (i == this.Q3) {
                    str = userFull.business_location.address;
                    M0 = ag6.M0(2131746334, null);
                    M02 = ag6.M0(2131752666, null);
                } else if (i == this.M3) {
                    str = bjc.p(f);
                    if (str != null) {
                        str = "@".concat(str);
                    }
                    M0 = ag6.M0(2131746352, null);
                    M02 = ag6.M0(2131743261, null);
                } else if (i == this.H3) {
                    str = f.phone;
                    M02 = ag6.M0(2131746969, null);
                } else if (i == this.V2) {
                    str = UserInfoActivity.d0(this.w2.birthday);
                    M02 = ag6.M0(2131753701, null);
                } else {
                    str = null;
                }
                ny5 K = ny5.K(this, view);
                K.Z(this.a.Z0(view, false));
                K.w = false;
                K.i = (byte) 3;
                if (i == this.Q3 && (tL_businessLocation = userFull.business_location) != null) {
                    if (tL_businessLocation.geo_point != null) {
                        K.b(R.drawable.msg_view_file, ag6.M0(2131746330, null), new ha6(this, (byte) 7), false);
                    }
                    K.b(R.drawable.msg_map, ag6.M0(2131746332, null), new ha6(this, (byte) 9), false);
                }
                byte b2 = 12;
                if (str != null) {
                    K.b(R.drawable.msg_copy, M0, new bc8(this, str, M02, b2), false);
                }
                final byte b3 = 1;
                if (i == this.P3) {
                    K.b(R.drawable.msg_edit, ag6.M0(2131746338, null), new ha6(this, (byte) 10), false);
                    K.b(R.drawable.msg_delete, ag6.M0(2131746337, null), new Runnable(this) { // from class: zv8
                        public final /* synthetic */ ProfileActivity b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b;
                            final int i2 = i;
                            final TLRPC.UserFull userFull2 = userFull;
                            final ProfileActivity profileActivity = this.b;
                            switch (b4) {
                                case 0:
                                    RectF rectF = ProfileActivity.a7;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M03 = ag6.M0(2131752735, null);
                                    qd qdVar = alertDialog$Builder.a;
                                    qdVar.S = M03;
                                    qdVar.U = ag6.M0(2131752736, null);
                                    final byte b5 = 1;
                                    alertDialog$Builder.j(ag6.M0(2131745995, null), new nd() { // from class: cw8
                                        @Override // nd
                                        public final void n(qd qdVar2, int i3) {
                                            byte b6 = b5;
                                            int i4 = i2;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b6) {
                                                case 0:
                                                    RectF rectF2 = ProfileActivity.a7;
                                                    TL_account.updateBusinessLocation updatebusinesslocation = new TL_account.updateBusinessLocation();
                                                    userFull3.business_location = null;
                                                    userFull3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinesslocation, new dw8(profileActivity2, (byte) 1));
                                                    profileActivity2.f4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF3 = ProfileActivity.a7;
                                                    TL_account.updateBusinessWorkHours updatebusinessworkhours = new TL_account.updateBusinessWorkHours();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinessworkhours, new dw8(profileActivity2, (byte) 0));
                                                    profileActivity2.f4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                                    profileActivity.showDialog(qdVar);
                                    break;
                                default:
                                    RectF rectF2 = ProfileActivity.a7;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = ag6.M0(2131752667, null);
                                    qd qdVar2 = alertDialog$Builder2.a;
                                    qdVar2.S = M04;
                                    qdVar2.U = ag6.M0(2131752668, null);
                                    final byte b6 = 0;
                                    alertDialog$Builder2.j(ag6.M0(2131745995, null), new nd() { // from class: cw8
                                        @Override // nd
                                        public final void n(qd qdVar22, int i3) {
                                            byte b62 = b6;
                                            int i4 = i2;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b62) {
                                                case 0:
                                                    RectF rectF22 = ProfileActivity.a7;
                                                    TL_account.updateBusinessLocation updatebusinesslocation = new TL_account.updateBusinessLocation();
                                                    userFull3.business_location = null;
                                                    userFull3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinesslocation, new dw8(profileActivity2, (byte) 1));
                                                    profileActivity2.f4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF3 = ProfileActivity.a7;
                                                    TL_account.updateBusinessWorkHours updatebusinessworkhours = new TL_account.updateBusinessWorkHours();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinessworkhours, new dw8(profileActivity2, (byte) 0));
                                                    profileActivity2.f4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(ag6.M0(2131752562, null), null);
                                    profileActivity.showDialog(qdVar2);
                                    break;
                            }
                        }
                    }, true);
                } else if (i == this.Q3) {
                    K.b(R.drawable.msg_edit, ag6.M0(2131746333, null), new ha6(this, (byte) 11), false);
                    K.b(R.drawable.msg_delete, ag6.M0(2131746331, null), new Runnable(this) { // from class: zv8
                        public final /* synthetic */ ProfileActivity b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b3;
                            final int i2 = i;
                            final TLRPC.UserFull userFull2 = userFull;
                            final ProfileActivity profileActivity = this.b;
                            switch (b4) {
                                case 0:
                                    RectF rectF = ProfileActivity.a7;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M03 = ag6.M0(2131752735, null);
                                    qd qdVar = alertDialog$Builder.a;
                                    qdVar.S = M03;
                                    qdVar.U = ag6.M0(2131752736, null);
                                    final byte b5 = 1;
                                    alertDialog$Builder.j(ag6.M0(2131745995, null), new nd() { // from class: cw8
                                        @Override // nd
                                        public final void n(qd qdVar22, int i3) {
                                            byte b62 = b5;
                                            int i4 = i2;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b62) {
                                                case 0:
                                                    RectF rectF22 = ProfileActivity.a7;
                                                    TL_account.updateBusinessLocation updatebusinesslocation = new TL_account.updateBusinessLocation();
                                                    userFull3.business_location = null;
                                                    userFull3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinesslocation, new dw8(profileActivity2, (byte) 1));
                                                    profileActivity2.f4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF3 = ProfileActivity.a7;
                                                    TL_account.updateBusinessWorkHours updatebusinessworkhours = new TL_account.updateBusinessWorkHours();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinessworkhours, new dw8(profileActivity2, (byte) 0));
                                                    profileActivity2.f4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                                    profileActivity.showDialog(qdVar);
                                    break;
                                default:
                                    RectF rectF2 = ProfileActivity.a7;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = ag6.M0(2131752667, null);
                                    qd qdVar2 = alertDialog$Builder2.a;
                                    qdVar2.S = M04;
                                    qdVar2.U = ag6.M0(2131752668, null);
                                    final byte b6 = 0;
                                    alertDialog$Builder2.j(ag6.M0(2131745995, null), new nd() { // from class: cw8
                                        @Override // nd
                                        public final void n(qd qdVar22, int i3) {
                                            byte b62 = b6;
                                            int i4 = i2;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b62) {
                                                case 0:
                                                    RectF rectF22 = ProfileActivity.a7;
                                                    TL_account.updateBusinessLocation updatebusinesslocation = new TL_account.updateBusinessLocation();
                                                    userFull3.business_location = null;
                                                    userFull3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinesslocation, new dw8(profileActivity2, (byte) 1));
                                                    profileActivity2.f4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF3 = ProfileActivity.a7;
                                                    TL_account.updateBusinessWorkHours updatebusinessworkhours = new TL_account.updateBusinessWorkHours();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinessworkhours, new dw8(profileActivity2, (byte) 0));
                                                    profileActivity2.f4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(ag6.M0(2131752562, null), null);
                                    profileActivity.showDialog(qdVar2);
                                    break;
                            }
                        }
                    }, true);
                } else if (i == this.M3) {
                    K.b(R.drawable.msg_edit, ag6.M0(2131746294, null), new ha6(this, b2), false);
                } else if (i == this.L3 || i == this.K3 || i == this.X2) {
                    K.b(R.drawable.msg_edit, ag6.M0(2131746351, null), new ha6(this, (byte) 13), false);
                } else if (i == this.H3) {
                    K.b(R.drawable.menu_storage_path, ag6.M0(2131746320, null), new ha6(this, (byte) 14), false);
                } else if (i == this.V2) {
                    K.b(R.drawable.msg_edit, ag6.M0(2131746399, null), new Runnable(this) { // from class: yv8
                        public final /* synthetic */ ProfileActivity b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b;
                            final TLRPC.UserFull userFull2 = userFull;
                            final ProfileActivity profileActivity = this.b;
                            switch (b4) {
                                case 0:
                                    RectF rectF = ProfileActivity.a7;
                                    profileActivity.showDialog((ly0) rj.l(profileActivity.getParentActivity(), ag6.M0(2131751195, null), ag6.M0(2131751200, null), userFull2.birthday, new d75(profileActivity, userFull2, (byte) 21), new ha6(profileActivity, (byte) 15), false, false, profileActivity.A0).a);
                                    break;
                                case 1:
                                    RectF rectF2 = ProfileActivity.a7;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M03 = ag6.M0(2131753702, null);
                                    qd qdVar = alertDialog$Builder.a;
                                    qdVar.S = M03;
                                    qdVar.U = ag6.M0(2131753703, null);
                                    final byte b5 = 1;
                                    alertDialog$Builder.j(ag6.M0(2131745995, null), new nd() { // from class: aw8
                                        @Override // nd
                                        public final void n(qd qdVar2, int i2) {
                                            byte b6 = b5;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b6) {
                                                case 0:
                                                    RectF rectF3 = ProfileActivity.a7;
                                                    TL_account.updatePersonalChannel updatepersonalchannel = new TL_account.updatePersonalChannel();
                                                    updatepersonalchannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                    userFull3.personal_channel_id = 0L;
                                                    userFull3.personal_channel_message = 0;
                                                    userFull3.flags2 &= -65;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new dw8(profileActivity2, (byte) 2));
                                                    profileActivity2.Z3(false, false);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.a7;
                                                    TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                    userFull3.birthday = null;
                                                    userFull3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().j2();
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new dw8(profileActivity2, (byte) 3));
                                                    profileActivity2.Z3(false, false);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                                    profileActivity.showDialog(qdVar);
                                    break;
                                default:
                                    RectF rectF3 = ProfileActivity.a7;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = ag6.M0(2131746356, null);
                                    qd qdVar2 = alertDialog$Builder2.a;
                                    qdVar2.S = M04;
                                    qdVar2.U = ag6.M0(2131746357, null);
                                    final byte b6 = 0;
                                    alertDialog$Builder2.j(ag6.M0(2131745995, null), new nd() { // from class: aw8
                                        @Override // nd
                                        public final void n(qd qdVar22, int i2) {
                                            byte b62 = b6;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b62) {
                                                case 0:
                                                    RectF rectF32 = ProfileActivity.a7;
                                                    TL_account.updatePersonalChannel updatepersonalchannel = new TL_account.updatePersonalChannel();
                                                    updatepersonalchannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                    userFull3.personal_channel_id = 0L;
                                                    userFull3.personal_channel_message = 0;
                                                    userFull3.flags2 &= -65;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new dw8(profileActivity2, (byte) 2));
                                                    profileActivity2.Z3(false, false);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.a7;
                                                    TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                    userFull3.birthday = null;
                                                    userFull3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().j2();
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new dw8(profileActivity2, (byte) 3));
                                                    profileActivity2.Z3(false, false);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(ag6.M0(2131752562, null), null);
                                    profileActivity.showDialog(qdVar2);
                                    break;
                            }
                        }
                    }, false);
                    K.b(R.drawable.msg_delete, ag6.M0(2131745995, null), new Runnable(this) { // from class: yv8
                        public final /* synthetic */ ProfileActivity b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b3;
                            final TLRPC.UserFull userFull2 = userFull;
                            final ProfileActivity profileActivity = this.b;
                            switch (b4) {
                                case 0:
                                    RectF rectF = ProfileActivity.a7;
                                    profileActivity.showDialog((ly0) rj.l(profileActivity.getParentActivity(), ag6.M0(2131751195, null), ag6.M0(2131751200, null), userFull2.birthday, new d75(profileActivity, userFull2, (byte) 21), new ha6(profileActivity, (byte) 15), false, false, profileActivity.A0).a);
                                    break;
                                case 1:
                                    RectF rectF2 = ProfileActivity.a7;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M03 = ag6.M0(2131753702, null);
                                    qd qdVar = alertDialog$Builder.a;
                                    qdVar.S = M03;
                                    qdVar.U = ag6.M0(2131753703, null);
                                    final byte b5 = 1;
                                    alertDialog$Builder.j(ag6.M0(2131745995, null), new nd() { // from class: aw8
                                        @Override // nd
                                        public final void n(qd qdVar22, int i2) {
                                            byte b62 = b5;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b62) {
                                                case 0:
                                                    RectF rectF32 = ProfileActivity.a7;
                                                    TL_account.updatePersonalChannel updatepersonalchannel = new TL_account.updatePersonalChannel();
                                                    updatepersonalchannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                    userFull3.personal_channel_id = 0L;
                                                    userFull3.personal_channel_message = 0;
                                                    userFull3.flags2 &= -65;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new dw8(profileActivity2, (byte) 2));
                                                    profileActivity2.Z3(false, false);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.a7;
                                                    TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                    userFull3.birthday = null;
                                                    userFull3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().j2();
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new dw8(profileActivity2, (byte) 3));
                                                    profileActivity2.Z3(false, false);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                                    profileActivity.showDialog(qdVar);
                                    break;
                                default:
                                    RectF rectF3 = ProfileActivity.a7;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = ag6.M0(2131746356, null);
                                    qd qdVar2 = alertDialog$Builder2.a;
                                    qdVar2.S = M04;
                                    qdVar2.U = ag6.M0(2131746357, null);
                                    final byte b6 = 0;
                                    alertDialog$Builder2.j(ag6.M0(2131745995, null), new nd() { // from class: aw8
                                        @Override // nd
                                        public final void n(qd qdVar22, int i2) {
                                            byte b62 = b6;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b62) {
                                                case 0:
                                                    RectF rectF32 = ProfileActivity.a7;
                                                    TL_account.updatePersonalChannel updatepersonalchannel = new TL_account.updatePersonalChannel();
                                                    updatepersonalchannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                    userFull3.personal_channel_id = 0L;
                                                    userFull3.personal_channel_message = 0;
                                                    userFull3.flags2 &= -65;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new dw8(profileActivity2, (byte) 2));
                                                    profileActivity2.Z3(false, false);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.a7;
                                                    TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                    userFull3.birthday = null;
                                                    userFull3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().j2();
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new dw8(profileActivity2, (byte) 3));
                                                    profileActivity2.Z3(false, false);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(ag6.M0(2131752562, null), null);
                                    profileActivity.showDialog(qdVar2);
                                    break;
                            }
                        }
                    }, true);
                } else if (i == this.R2) {
                    TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(userFull.personal_channel_id));
                    if (M03 != null && ne2.K(M03, false) != null) {
                        K.b(R.drawable.msg_copy, ag6.M0(2131746355, null), new ro8(this, M03, (byte) 18), false);
                    }
                    K.b(R.drawable.msg_edit, ag6.M0(2131746358, null), new ha6(this, (byte) 8), false);
                    final byte b4 = 2;
                    K.b(R.drawable.msg_delete, ag6.M0(2131745995, null), new Runnable(this) { // from class: yv8
                        public final /* synthetic */ ProfileActivity b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b42 = b4;
                            final TLRPC.UserFull userFull2 = userFull;
                            final ProfileActivity profileActivity = this.b;
                            switch (b42) {
                                case 0:
                                    RectF rectF = ProfileActivity.a7;
                                    profileActivity.showDialog((ly0) rj.l(profileActivity.getParentActivity(), ag6.M0(2131751195, null), ag6.M0(2131751200, null), userFull2.birthday, new d75(profileActivity, userFull2, (byte) 21), new ha6(profileActivity, (byte) 15), false, false, profileActivity.A0).a);
                                    break;
                                case 1:
                                    RectF rectF2 = ProfileActivity.a7;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M032 = ag6.M0(2131753702, null);
                                    qd qdVar = alertDialog$Builder.a;
                                    qdVar.S = M032;
                                    qdVar.U = ag6.M0(2131753703, null);
                                    final byte b5 = 1;
                                    alertDialog$Builder.j(ag6.M0(2131745995, null), new nd() { // from class: aw8
                                        @Override // nd
                                        public final void n(qd qdVar22, int i2) {
                                            byte b62 = b5;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b62) {
                                                case 0:
                                                    RectF rectF32 = ProfileActivity.a7;
                                                    TL_account.updatePersonalChannel updatepersonalchannel = new TL_account.updatePersonalChannel();
                                                    updatepersonalchannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                    userFull3.personal_channel_id = 0L;
                                                    userFull3.personal_channel_message = 0;
                                                    userFull3.flags2 &= -65;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new dw8(profileActivity2, (byte) 2));
                                                    profileActivity2.Z3(false, false);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.a7;
                                                    TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                    userFull3.birthday = null;
                                                    userFull3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().j2();
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new dw8(profileActivity2, (byte) 3));
                                                    profileActivity2.Z3(false, false);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                                    profileActivity.showDialog(qdVar);
                                    break;
                                default:
                                    RectF rectF3 = ProfileActivity.a7;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = ag6.M0(2131746356, null);
                                    qd qdVar2 = alertDialog$Builder2.a;
                                    qdVar2.S = M04;
                                    qdVar2.U = ag6.M0(2131746357, null);
                                    final byte b6 = 0;
                                    alertDialog$Builder2.j(ag6.M0(2131745995, null), new nd() { // from class: aw8
                                        @Override // nd
                                        public final void n(qd qdVar22, int i2) {
                                            byte b62 = b6;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b62) {
                                                case 0:
                                                    RectF rectF32 = ProfileActivity.a7;
                                                    TL_account.updatePersonalChannel updatepersonalchannel = new TL_account.updatePersonalChannel();
                                                    updatepersonalchannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                    userFull3.personal_channel_id = 0L;
                                                    userFull3.personal_channel_message = 0;
                                                    userFull3.flags2 &= -65;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new dw8(profileActivity2, (byte) 2));
                                                    profileActivity2.Z3(false, false);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.a7;
                                                    TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                    userFull3.birthday = null;
                                                    userFull3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().j2();
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new dw8(profileActivity2, (byte) 3));
                                                    profileActivity2.Z3(false, false);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(ag6.M0(2131752562, null), null);
                                    profileActivity.showDialog(qdVar2);
                                    break;
                            }
                        }
                    }, true);
                }
                if (K.A() > 0) {
                    K.c0();
                    return true;
                }
            }
        }
        return false;
    }

    public final void S2(boolean z) {
        boolean z2 = false;
        if (this.e1 != 0) {
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e1));
            if (X1 != null) {
                TLRPC.UserFull userFull = this.w2;
                if (userFull != null && userFull.video_calls_available) {
                    z2 = true;
                }
                psc.m(X1, z, z2, getParentActivity(), this.w2, getAccountInstance());
                return;
            }
            return;
        }
        if (this.f1 != 0) {
            le2 g1 = getMessagesController().g1(this.f1, false, null);
            TLRPC.Chat chat = this.F2;
            if (g1 != null) {
                psc.l(chat, null, false, null, getParentActivity(), this, getAccountInstance());
                return;
            }
            k5 accountInstance = getAccountInstance();
            if (getParentActivity() != null) {
                i06.y0(getParentActivity(), -chat.id, accountInstance, new wa8((Object) chat, (Object) this, (Object) accountInstance, (byte) 20));
            }
        }
    }

    public final void S3() {
        if (this.simpleActionBar != null) {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null && aVar.getVisibility() != 4) {
                this.actionBar.setVisibility(4);
            }
            float D1 = 1.0f - ((1.0f - D1()) * this.simpleActionBar.getActionModeFactor());
            fu fuVar = this.Z;
            if (fuVar == null || this.R1 == D1) {
                return;
            }
            this.R1 = D1;
            fuVar.invalidate();
        }
    }

    public final boolean T1() {
        View view;
        if ((this.J0 || (!pl.Q1() && !this.o2)) && this.f0.getImageReceiver().E() && !pl.C1()) {
            this.G0 = true;
            this.p2 = true;
            int i = 0;
            while (true) {
                if (i >= this.a.getChildCount()) {
                    view = null;
                    break;
                }
                if (RecyclerView.S(this.a.getChildAt(i)) == 0) {
                    view = this.a.getChildAt(i);
                    break;
                }
                i++;
            }
            if (view != null) {
                pw8 pw8Var = this.a;
                View G = pw8Var.G(view);
                ue9 U = G != null ? pw8Var.U(G) : null;
                if (U != null) {
                    Integer num = (Integer) this.Z1.get(Integer.valueOf(U.b()));
                    if (num != null) {
                        this.P1 = true;
                        this.a.A0(0, -(((this.a.getPaddingTop() - view.getTop()) - this.actionBar.getMeasuredHeight()) + num.intValue()), j63.h);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void T2() {
        TLRPC.UserFull userFull = this.w2;
        if (userFull == null || !bjc.c(userFull)) {
            if (this.F2 != null) {
                qk5.h.a();
            }
            showDialog(new q15(getParentActivity(), this.currentAccount, a(), null, null));
        } else {
            org.telegram.ui.ActionBar.e S = LaunchActivity.S();
            if (S != null) {
                a10.v(ag6.a0(null, null, 2131743338, uh3.s(a())), c41.b0(S), R.raw.error, 36);
            }
        }
    }

    public final void T3() {
        float f = 0.0f;
        if (!this.q1 && !this.G1) {
            int X1 = X1();
            f = X1 > 0 ? p1f.a(1.0f - (this.Q1 / X1), 0.0f, 1.0f) : p1f.a((this.d2 - 0.6f) / 0.4f, 0.0f, 1.0f);
        }
        float f2 = this.G5;
        if (f2 != f) {
            boolean z = ((f2 > 0.5f ? 1 : (f2 == 0.5f ? 0 : -1)) > 0) != ((f > 0.5f ? 1 : (f == 0.5f ? 0 : -1)) > 0);
            this.G5 = f;
            ot1 ot1Var = this.f;
            if (ot1Var != null) {
                ot1Var.setTextColor(this.J5);
            }
            ax8 ax8Var = this.r;
            if (ax8Var != null) {
                ax8Var.setTextColor(this.K5);
            }
            M3();
            if (z) {
                rt7.e().k(rt7.w4, Boolean.TRUE);
            }
            az8 az8Var = this.d1;
            if (az8Var != null) {
                az8Var.invalidate();
            }
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
        }
        W3();
        V3();
    }

    public final void U1() {
        TLRPC.Chat chat = this.F2;
        if (chat == null || !chat.megagroup) {
            return;
        }
        TLRPC.ChatFull chatFull = this.v2;
        if (!(chatFull instanceof TLRPC.TL_channelFull) || chatFull.participants == null) {
            return;
        }
        for (int i = 0; i < this.v2.participants.participants.size(); i++) {
            TLRPC.ChatParticipant chatParticipant = this.v2.participants.participants.get(i);
            this.C1.k(chatParticipant.user_id, chatParticipant);
        }
    }

    public final void U2(boolean z) {
        boolean[] zArr = {true};
        getMessagesController().k(this.F2.id, getUserConfig().f(), null, this, true, new dw6((Object) this, z, (Object) zArr, (byte) 15), new ig((Object) this, (Object) zArr, z, (Object) this.parentLayout.getLastFragment(), (byte) 5));
        rt7.e().k(rt7.N4, new Object[0]);
    }

    public final void U3() {
        wx8 wx8Var = this.O;
        if (wx8Var == null || this.b6 == 0) {
            return;
        }
        int topPanelShift = wx8Var.getTopPanelShift();
        int i = 0;
        if (topPanelShift > 0 && this.O.isAttachedToWindow()) {
            if (this.O.getParent() == this.a) {
                topPanelShift = Math.max(0, topPanelShift - Math.max(0, (int) this.O.getY()));
            }
            i = topPanelShift;
        }
        int i2 = this.b6 + i;
        u3(i2, this.H5);
        u3(i2, this.Z5);
    }

    @Override // as5
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        pl.e3(new zi1((as5) this, inputFile, inputFile2, videoSize, d, str, photoSize2, photoSize, (byte) 5));
    }

    public final boolean V1() {
        zo5 zo5Var;
        if (this.J1 == 0 || (zo5Var = this.parentLayout) == null || zo5Var.getFragmentStack() == null || this.parentLayout.getFragmentStack().size() < 2 || !(this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2) instanceof bw1)) {
            return false;
        }
        finishFragment();
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x0052, code lost:
    
        if (r18 <= pl.M(76.0f)) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void V2(View view, float f, float f2, boolean z) {
        long j;
        float f3;
        float f4;
        long j2 = this.i1;
        if (j2 == 0) {
            j2 = this.e1;
            if (j2 == 0) {
                j2 = -this.f1;
            }
        }
        long j3 = j2;
        boolean p2 = getMessagesController().p2(j3, this.g1, null);
        if (z) {
            if (this.q1 || p2) {
                boolean z2 = !p2;
                getNotificationsController().G(j3, this.g1, z2);
                c41.A(this, z2, null).j();
                P3();
                this.a0.setNotifications(p2);
                return;
            }
        } else if (ag6.a0) {
        }
        if (ag6.a0 || f < view.getMeasuredWidth() - pl.M(76.0f)) {
            ee2 ee2Var = new ee2(getParentActivity(), this.currentAccount, null, true, new oi2((Object) this, j3, (byte) 5), this.A0);
            ee2Var.e(j3, this.g1, this.n5);
            if (pl.Q1()) {
                ViewGroup view2 = this.parentLayout.getView();
                f3 = view2.getX() + view2.getPaddingLeft() + f;
                f4 = view2.getY() + view2.getPaddingTop() + f2;
            } else {
                f3 = f;
                f4 = f2;
            }
            if (z) {
                f4 += this.a0.getHeight() - pl.M(12.0f);
            }
            ee2Var.d(this, view, f3, f4, z);
            return;
        }
        cv7 cv7Var = (cv7) view;
        boolean z3 = cv7Var.e.h;
        boolean z4 = !z3;
        boolean x = getNotificationsController().x(j3, null, false, false);
        String p = qv7.p(j3, this.g1, false);
        int i = this.currentAccount;
        if (z3) {
            SharedPreferences.Editor edit = kh7.s1(i).Z3.edit();
            if (x) {
                edit.putInt("notify2_" + p, 2);
                j = 1;
            } else {
                edit.remove("notify2_" + p);
                j = 0L;
            }
            getNotificationsController().N(j3);
            if (this.g1 == 0) {
                getMessagesStorage().H1(j3, j);
                TLRPC.Dialog dialog = (TLRPC.Dialog) getMessagesController().T.f(j3);
                if (dialog != null) {
                    TLRPC.TL_peerNotifySettings tL_peerNotifySettings = new TLRPC.TL_peerNotifySettings();
                    dialog.notify_settings = tL_peerNotifySettings;
                    if (x) {
                        tL_peerNotifySettings.mute_until = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    }
                }
            }
            edit.apply();
        } else {
            SharedPreferences.Editor edit2 = kh7.s1(i).Z3.edit();
            if (x) {
                edit2.remove("notify2_" + p);
            } else {
                edit2.putInt("notify2_" + p, 0);
            }
            if (this.g1 == 0) {
                getMessagesStorage().H1(j3, 0L);
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) getMessagesController().T.f(j3);
                if (dialog2 != null) {
                    dialog2.notify_settings = new TLRPC.TL_peerNotifySettings();
                }
            }
            edit2.apply();
        }
        P3();
        getNotificationsController().c0(j3, this.g1, true);
        cv7Var.setChecked(z4);
        b4(true);
    }

    public final void V3() {
        if (this.H5 == null || this.Z5 == null) {
            return;
        }
        wx8 wx8Var = this.O;
        boolean z = wx8Var != null && wx8Var.getParent() == this.a && this.O.isAttachedToWindow();
        float max = Math.max(Math.min(this.G5, this.R5), this.W5);
        this.H5.setAlpha(z ? 0.0f : max);
        this.H5.setVisibility((z || max <= 0.0f) ? 8 : 0);
        View view = this.Z5;
        if (!z) {
            max = 0.0f;
        }
        view.setAlpha(max);
        if (z) {
            this.Z5.setTranslationY(-(this.O.getY() + this.a.getY()));
        }
    }

    @Override // roa
    public final void W() {
        int i;
        int i2;
        wx8 wx8Var = this.O;
        if (wx8Var == null || this.r == null) {
            return;
        }
        int closestTab = wx8Var.getClosestTab();
        int[] iArr = this.R.c;
        if (closestTab == 0) {
            if (iArr[7] <= 0 && iArr[6] <= 0) {
                int i3 = iArr[0];
                if (i3 <= 0) {
                    x3(ag6.M0(2131745081, null));
                    return;
                } else {
                    x3(ag6.G(i3, "Media", new Object[0]));
                    return;
                }
            }
            if (this.O.getPhotosVideosTypeFilter() == 1 || iArr[7] <= 0) {
                x3(ag6.G(iArr[6], "Photos", new Object[0]));
                return;
            }
            if (this.O.getPhotosVideosTypeFilter() == 2 || (i2 = iArr[6]) <= 0) {
                x3(ag6.G(iArr[7], "Videos", new Object[0]));
                return;
            }
            x3(ag6.G(i2, "Photos", new Object[0]) + ", " + ag6.G(iArr[7], "Videos", new Object[0]));
            return;
        }
        if (closestTab == 1) {
            int i4 = iArr[1];
            if (i4 <= 0) {
                x3(ag6.M0(2131750783, null));
                return;
            } else {
                x3(ag6.G(i4, "Files", new Object[0]));
                return;
            }
        }
        if (closestTab == 2) {
            int i5 = iArr[2];
            if (i5 <= 0) {
                x3(ag6.M0(2131743116, null));
                return;
            } else {
                x3(ag6.G(i5, "Voice", new Object[0]));
                return;
            }
        }
        if (closestTab == 3) {
            int i6 = iArr[3];
            if (i6 <= 0) {
                x3(ag6.M0(2131745083, null));
                return;
            } else {
                x3(ag6.G(i6, "Links", new Object[0]));
                return;
            }
        }
        if (closestTab == 4) {
            int i7 = iArr[4];
            if (i7 <= 0) {
                x3(ag6.M0(2131748062, null));
                return;
            } else {
                x3(ag6.G(i7, "MusicFiles", new Object[0]));
                return;
            }
        }
        if (closestTab == 5) {
            int i8 = iArr[5];
            if (i8 <= 0) {
                x3(ag6.M0(2131754875, null));
                return;
            } else {
                x3(ag6.G(i8, "GIFs", new Object[0]));
                return;
            }
        }
        if (closestTab == 6) {
            x3(ag6.G(this.w2.common_chats_count, "CommonGroups", new Object[0]));
            return;
        }
        if (closestTab == 7) {
            x3(this.r.getText());
            return;
        }
        if (closestTab == 8 || bqa.x0(closestTab)) {
            boolean z = this.s2;
            wx8 wx8Var2 = this.O;
            if (z) {
                x3(wx8Var2.Q(false));
                return;
            } else if (wx8Var2.Y(closestTab) > 0) {
                x3(ag6.G(this.O.Y(closestTab), "ProfileStoriesCount", new Object[0]));
                return;
            } else {
                x3(ag6.M0(2131746299, null));
                return;
            }
        }
        if (closestTab == 13) {
            x3(this.O.Q(true));
            return;
        }
        if (closestTab == 9) {
            x3(ag6.G(this.O.Y(closestTab), "ProfileStoriesArchiveCount", new Object[0]));
            return;
        }
        if (closestTab == 10) {
            mg7 L0 = kh7.s1(this.currentAccount).L0(a());
            x3(ag6.G(L0 == null ? 0 : L0.b.size() + L0.c, this.s2 ? "Bots" : "Channels", new Object[0]));
            return;
        }
        if (closestTab != 12) {
            if (closestTab == 14) {
                ana anaVar = this.O.b0;
                x3(ag6.H(',', "ProfileGiftsCount", anaVar != null ? anaVar.getGiftsCount() : 0));
                return;
            } else {
                if (closestTab == 15) {
                    int i9 = iArr[8];
                    if (i9 <= 0) {
                        x3(ag6.M0(2131745075, null));
                        return;
                    } else {
                        x3(ag6.H(',', "ProfilePollsCount", i9));
                        return;
                    }
                }
                return;
            }
        }
        e0a F1 = getMessagesController().F1();
        long a = a();
        ArrayList arrayList = F1.j;
        int i10 = 0;
        while (true) {
            if (i10 >= arrayList.size()) {
                i = 0;
                break;
            }
            d0a d0aVar = (d0a) arrayList.get(i10);
            if (d0aVar.a == a) {
                i = d0aVar.e;
                break;
            }
            i10++;
        }
        x3(ag6.G(Math.max(1, i), "SavedMessagesCount", new Object[0]));
    }

    public final void W1() {
        if (this.a == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Y.getLayoutParams();
        float g = cq1.g(layoutParams.width, this.c2, 0.5f, this.a.getMeasuredWidth() / 2.0f);
        this.a2 = g;
        if (this.G1) {
            g = pl.T1(this.k6, g, this.T1);
            this.a2 = g;
        }
        this.Y.setTranslationX(g);
    }

    public final void W2() {
        String str;
        TLRPC.UserFull userFull;
        try {
            if (this.e1 != 0) {
                TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e1));
                if (X1 == null) {
                    return;
                }
                if (this.G2 == null || (userFull = this.w2) == null || TextUtils.isEmpty(userFull.about)) {
                    str = String.format("https://" + getMessagesController().P2 + "/%s", bjc.p(X1));
                } else {
                    str = String.format("%s https://" + getMessagesController().P2 + "/%s", this.w2.about, bjc.p(X1));
                }
            } else if (this.f1 != 0) {
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.f1));
                if (M0 == null) {
                    return;
                }
                TLRPC.ChatFull chatFull = this.v2;
                if (chatFull == null || TextUtils.isEmpty(chatFull.about)) {
                    str = String.format("https://" + getMessagesController().P2 + "/%s", ne2.K(M0, false));
                } else {
                    str = String.format("%s\nhttps://" + getMessagesController().P2 + "/%s", this.v2.about, ne2.K(M0, false));
                }
            } else {
                str = null;
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("text/plain");
            intent.putExtra("android.intent.extra.TEXT", str);
            startActivityForResult(Intent.createChooser(intent, ag6.M0(2131752955, null)), 500);
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    public final void W3() {
        if (this.simpleActionBar == null || this.M5 == null) {
            return;
        }
        iz8 iz8Var = this.O5;
        if (iz8Var != null) {
            float f2 = f2();
            if (iz8Var.l != f2) {
                iz8Var.l = f2;
                iz8Var.a();
            }
        }
        int f = mo2.f(f2(), this.I5, lvb.v0(lvb.G6, this.A0));
        if (this.L5 != f) {
            this.L5 = f;
            this.simpleActionBar.c0(f, false);
        }
        int Q1 = this.N5.Q1();
        if (this.Q5 != Q1) {
            this.Q5 = Q1;
            this.simpleActionBar.g0();
        }
    }

    public final int X1() {
        if (this.e1 == 0 || this.r0 == null || this.s1) {
            return pl.M(74 + ((this.L4 || this.M4) ? 25 : 0));
        }
        return 0;
    }

    public final void X2(View view) {
        View view2 = (View) view.getParent();
        if (view2.getTag() != null && ((Integer) view2.getTag()).intValue() == this.M3) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", this.f1);
            bundle.putLong("user_id", this.e1);
            presentFragment(new l69(bundle));
            return;
        }
        if (view2.getTag() == null || ((Integer) view2.getTag()).intValue() != this.V2) {
            return;
        }
        if (this.e1 == getUserConfig().e()) {
            presentFragment(new PremiumPreviewFragment(0, "my_profile_gift"));
        } else if (bjc.c(this.w2)) {
            a10.v(ag6.a0(null, null, 2131743338, uh3.s(this.e1)), c41.b0(this), R.raw.error, 36);
        } else {
            showDialog(new q15(getParentActivity(), this.currentAccount, this.e1, null, null));
        }
    }

    public final void X3(boolean z) {
        wx8 wx8Var;
        if (this.T0 != null) {
            boolean z2 = false;
            boolean z3 = !this.X5 && ((wx8Var = this.O) == null || !wx8Var.s0());
            boolean z4 = this.q2;
            v3(this.Q0, z3 && !z4 && this.M0, z);
            v3(this.R0, z3 && !z4 && this.N0, z);
            v3(this.S0, z3 && this.O0, z);
            wx8 wx8Var2 = this.O;
            boolean z5 = (wx8Var2 == null || wx8Var2.J == null || !wx8Var2.h0(wx8Var2.getClosestTab()) || this.O.s0()) ? false : true;
            v3(this.T0, z3, z && !z5);
            wx8 wx8Var3 = this.O;
            if (wx8Var3 != null) {
                boolean z6 = this.X5;
                if (z && !z5) {
                    z2 = true;
                }
                if (wx8Var3.s2 != z6) {
                    wx8Var3.s2 = z6;
                    wx8Var3.C(z, z2);
                }
            }
        }
    }

    @Override // roa
    public final boolean Y() {
        return this.A1;
    }

    public final int Y1(ImageReceiver imageReceiver) {
        return imageReceiver.t() instanceof ykc ? ((ykc) imageReceiver.t()).a.a() : pl.p(this.f0.getImageReceiver().n());
    }

    public final void Y2() {
        u89 u89Var;
        if (this.e1 == 0) {
            c3();
            return;
        }
        if (this.r0 == null) {
            b3();
            return;
        }
        TLRPC.User X1 = kh7.s1(this.currentAccount).X1(Long.valueOf(nic.h(this.currentAccount).e()));
        if (X1 == null) {
            X1 = nic.h(this.currentAccount).f();
        }
        if (X1 != null) {
            bs5 bs5Var = this.r0;
            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
            bs5Var.n((userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) ? false : true, new ha6(this, (byte) 25), new rg8(this, (byte) 3), 0);
            this.V.I(0);
            this.V.L(43);
            this.W.I(0);
            this.W.L(43);
            rv8 rv8Var = this.a0;
            if (rv8Var != null) {
                ov8 i = rv8.i(14, rv8Var.a);
                if (i != null && (u89Var = i.k) != null) {
                    u89Var.start();
                }
            } else {
                this.s.d();
            }
            dsb dsbVar = this.N2;
            if (dsbVar != null) {
                dsbVar.getImageView().d();
            }
        }
    }

    public final void Y3() {
        TLRPC.User X1;
        if (!this.s1 || this.X0 == null || this.W0 == null || (X1 = getMessagesController().X1(Long.valueOf(this.e1))) == null) {
            return;
        }
        boolean z = bjc.p(X1) != null;
        this.X0.setIcon(z ? R.drawable.menu_username_change : R.drawable.menu_username_set);
        this.X0.setText(ag6.M0(z ? 2131746294 : 2131746293, null));
        this.W0.setVisibility(bjc.p(X1) == null ? 8 : 0);
    }

    public final cm Z1(long j) {
        if (this.H == null) {
            cm cmVar = new cm(pl.M(17.0f), 2, this.f, false);
            this.H = cmVar;
            int M = pl.M(1.0f);
            cmVar.J = 0;
            cmVar.K = M;
            if (this.H0) {
                this.H.a();
            }
        }
        cm cmVar2 = this.H;
        if (j != 0) {
            cmVar2.j(j, false);
        } else {
            cmVar2.g(null, false);
        }
        M3();
        return this.H;
    }

    public final void Z2() {
        Bundle l = zt2.l("addToGroup", true);
        l.putLong("chatId", this.F2.id);
        ug5 ug5Var = new ug5(l);
        TLRPC.ChatFull chatFull = this.v2;
        ug5Var.J = chatFull;
        if (chatFull != null && chatFull.participants != null) {
            lm6 lm6Var = new lm6();
            for (int i = 0; i < this.v2.participants.participants.size(); i++) {
                lm6Var.k(this.v2.participants.participants.get(i).user_id, null);
            }
            ug5Var.K = lm6Var;
        }
        ug5Var.y = new sv8(this, (byte) 9);
        presentFragment(ug5Var);
    }

    public final void Z3(boolean z, boolean z2) {
        if (this.d == null) {
            if (z) {
                c4(false);
            }
            f4();
            return;
        }
        if (!z2 && this.a.isInLayout()) {
            pw8 pw8Var = this.a;
            if (pw8Var.H) {
                pw8Var.post(new z98((byte) 2, (Object) this, z));
                return;
            }
            return;
        }
        zx8 zx8Var = new zx8(this);
        zx8Var.a = this.O2;
        zx8Var.e(zx8Var.b);
        ArrayList arrayList = zx8Var.d;
        arrayList.clear();
        ArrayList arrayList2 = zx8Var.e;
        arrayList2.clear();
        arrayList.addAll(this.U4);
        arrayList2.addAll(this.V4);
        zx8Var.f = this.x4;
        zx8Var.g = this.y4;
        if (z) {
            c4(false);
        }
        j3();
        f4();
        zx8Var.e(zx8Var.c);
        try {
            j48.a(zx8Var, true).c(this.d);
        } catch (Exception e) {
            ef4.g(e, true);
            this.d.f();
        }
        int i = this.r6;
        if (i >= 0) {
            this.c.g1(i, this.s6 - this.a.getPaddingTop());
        }
        pl.X3(this.a);
    }

    public final long a() {
        long j = this.i1;
        if (j != 0) {
            return j;
        }
        long j2 = this.e1;
        return j2 != 0 ? j2 : -this.f1;
    }

    public final void a2(boolean z) {
        lm6 lm6Var;
        if (this.B1 || (lm6Var = this.C1) == null || this.v2 == null) {
            return;
        }
        this.B1 = true;
        final int i = (lm6Var.m() == 0 || !z) ? 0 : rt7.W4;
        final TLRPC.TL_channels_getParticipants tL_channels_getParticipants = new TLRPC.TL_channels_getParticipants();
        tL_channels_getParticipants.channel = getMessagesController().h1(this.f1);
        tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsRecent();
        tL_channels_getParticipants.offset = z ? 0 : this.C1.m();
        tL_channels_getParticipants.limit = rt7.d3;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_channels_getParticipants, new RequestDelegate() { // from class: lw8
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                RectF rectF = ProfileActivity.a7;
                pl.f3(new vv8(ProfileActivity.this, tL_error, tLObject, tL_channels_getParticipants, (byte) 1), i);
            }
        }), this.classGuid);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0079, code lost:
    
        if ((r5 instanceof org.telegram.tgnet.TLRPC.TL_photo) == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0099, code lost:
    
        if (r8 != false) goto L48;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a3(boolean z) {
        TLRPC.Chat M0;
        TLRPC.ChatPhoto chatPhoto;
        TLRPC.FileLocation fileLocation;
        TLRPC.VideoSize y;
        TLRPC.ChatFull chatFull;
        TLRPC.FileLocation fileLocation2;
        TLRPC.VideoSize y2;
        TLRPC.UserFull userFull;
        TLRPC.Photo photo;
        if (this.a.getScrollState() != 1 || z) {
            zw8 zw8Var = this.o0;
            int realPosition = zw8Var != null ? zw8Var.getRealPosition() : 0;
            zw8 zw8Var2 = this.o0;
            lr5 lr5Var = null;
            lr5 G = zw8Var2 != null ? zw8Var2.G(realPosition) : null;
            zw8 zw8Var3 = this.o0;
            TLRPC.Photo F = zw8Var3 != null ? zw8Var3.F(realPosition) : null;
            long j = this.e1;
            lx8 lx8Var = this.q5;
            if (j == 0) {
                if (this.f1 == 0 || (chatPhoto = (M0 = getMessagesController().M0(Long.valueOf(this.f1))).photo) == null || chatPhoto.photo_big == null) {
                    return;
                }
                PhotoViewer.r0().T1(null, this, null);
                TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                int i = chatPhoto2.dc_id;
                if (i != 0) {
                    chatPhoto2.photo_big.dc_id = i;
                }
                if (G == null || (fileLocation = G.f) == null) {
                    fileLocation = chatPhoto2.photo_big;
                }
                TLRPC.FileLocation fileLocation3 = fileLocation;
                if (F == null && (chatFull = this.v2) != null) {
                    TLRPC.Photo photo2 = chatFull.chat_photo;
                    if (photo2 instanceof TLRPC.TL_photo) {
                        F = photo2;
                    }
                }
                if (F != null && !F.video_sizes.isEmpty() && (y = ze4.y(1000, F.video_sizes)) != null) {
                    lr5Var = lr5.j(y, F);
                }
                PhotoViewer.r0().m1(null, fileLocation3, G, lr5Var, null, null, null, 0, lx8Var, null, 0L, 0L, 0L, true, null, null);
                return;
            }
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e1));
            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
            if (userProfilePhoto == null || userProfilePhoto.photo_big == null) {
                return;
            }
            PhotoViewer.r0().T1(null, this, null);
            TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
            int i2 = userProfilePhoto2.dc_id;
            if (i2 != 0) {
                userProfilePhoto2.photo_big.dc_id = i2;
            }
            if (G == null || (fileLocation2 = G.f) == null) {
                fileLocation2 = userProfilePhoto2.photo_big;
            }
            TLRPC.FileLocation fileLocation4 = fileLocation2;
            if (F == null && (userFull = this.w2) != null) {
                if (userProfilePhoto2.personal) {
                    photo = userFull.personal_photo;
                }
                photo = userFull.profile_photo;
                boolean z2 = photo instanceof TLRPC.TL_photo;
                if (!z2 || photo.id != userProfilePhoto2.photo_id) {
                    TLRPC.Photo photo3 = userFull.fallback_photo;
                    if ((photo3 instanceof TLRPC.TL_photo) && photo3.id == userProfilePhoto2.photo_id) {
                        F = photo3;
                    }
                }
                F = photo;
            }
            if (F != null && !F.video_sizes.isEmpty() && (y2 = ze4.y(1000, F.video_sizes)) != null) {
                lr5Var = lr5.j(y2, F);
            }
            PhotoViewer.r0().m1(null, fileLocation4, G, lr5Var, null, null, null, 0, lx8Var, null, 0L, 0L, 0L, true, null, null);
        }
    }

    public final void a4() {
        if (this.c0 == null || this.r == null) {
            return;
        }
        int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? pl.m : 0);
        boolean z = this.G1;
        if (z && this.J1 == 2 && this.Y != null) {
            this.c0.setAlpha(this.T1);
            this.c0.f(pl.M(74.0f) + this.a.getMeasuredWidth(), X1() - pl.M(74.0f));
            return;
        }
        if (z) {
            this.c0.setAlpha(this.T1);
        }
        float f = currentActionBarHeight;
        float M = this.Q1 + f + pl.M(74.0f);
        float min = Math.min(X1(), M - f);
        this.c0.f(M - min, min - pl.M(74.0f));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(lvb.m6));
        hashSet.add(Integer.valueOf(lvb.z6));
        hashSet.add(Integer.valueOf(lvb.e7));
        hashSet.add(Integer.valueOf(lvb.f7));
        hashSet.add(Integer.valueOf(lvb.L6));
        hashSet.add(Integer.valueOf(lvb.K6));
        hashSet.add(Integer.valueOf(lvb.J6));
        hashSet.add(Integer.valueOf(lvb.yj));
        hashSet.add(Integer.valueOf(lvb.xj));
        hashSet.add(Integer.valueOf(lvb.wj));
        hashSet.add(Integer.valueOf(lvb.U7));
        hashSet.add(Integer.valueOf(lvb.T7));
        hashSet.add(Integer.valueOf(lvb.S7));
        hashSet.add(Integer.valueOf(lvb.R7));
        hashSet.add(Integer.valueOf(lvb.Q7));
        hashSet.add(Integer.valueOf(lvb.P7));
        hashSet.add(Integer.valueOf(lvb.O7));
        hashSet.add(Integer.valueOf(lvb.J7));
        hashSet.add(Integer.valueOf(lvb.li));
        hashSet.add(Integer.valueOf(lvb.I6));
        hashSet.add(Integer.valueOf(lvb.i6));
        hashSet.add(Integer.valueOf(lvb.h8));
        hashSet.add(Integer.valueOf(lvb.si));
        hashSet.add(Integer.valueOf(lvb.mi));
        hashSet.add(Integer.valueOf(lvb.gd));
        hashSet.add(Integer.valueOf(lvb.f8));
    }

    public final cm b2(TLRPC.EmojiStatus emojiStatus, boolean z) {
        if (this.G == null) {
            cm cmVar = new cm(pl.M(24.0f), 2, this.f, false);
            this.G = cmVar;
            if (this.H0) {
                cmVar.a();
            }
        }
        if (this.G.d()) {
            z = false;
        }
        this.F = null;
        if (emojiStatus instanceof TLRPC.TL_emojiStatus) {
            TLRPC.TL_emojiStatus tL_emojiStatus = (TLRPC.TL_emojiStatus) emojiStatus;
            if ((tL_emojiStatus.flags & 1) == 0 || tL_emojiStatus.until > ((int) (System.currentTimeMillis() / 1000))) {
                this.G.j(tL_emojiStatus.document_id, z);
                this.G.m(false, z);
            } else {
                this.G.g(i2(), z);
                this.G.m(false, z);
            }
        } else if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
            if ((tL_emojiStatusCollectible.flags & 1) == 0 || tL_emojiStatusCollectible.until > ((int) (System.currentTimeMillis() / 1000))) {
                this.F = Long.valueOf(tL_emojiStatusCollectible.collectible_id);
                this.G.j(tL_emojiStatusCollectible.document_id, z);
                this.G.m(true, z);
            } else {
                this.G.g(i2(), z);
                this.G.m(false, z);
            }
        } else {
            this.G.g(i2(), z);
            this.G.m(false, z);
        }
        M3();
        return this.G;
    }

    public final void b3() {
        TLRPC.User X1;
        if (this.e1 == 0 || V1() || (X1 = getMessagesController().X1(Long.valueOf(this.e1))) == null || (X1 instanceof TLRPC.TL_userEmpty)) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", this.e1);
        if (getMessagesController().C(bundle, this, null, null)) {
            boolean z = this.arguments.getBoolean("removeFragmentOnChatOpen", true);
            if (!pl.Q1() && z) {
                rt7 notificationCenter = getNotificationCenter();
                int i = rt7.s;
                notificationCenter.n(this, i);
                getNotificationCenter().k(i, new Object[0]);
            }
            int i2 = getArguments().getInt("nearby_distance", -1);
            if (i2 >= 0) {
                bundle.putInt("nearby_distance", i2);
            }
            bw1 bw1Var = new bw1(bundle);
            sw6 mediaDataController = getMediaDataController();
            TLRPC.Document document = mediaDataController.z0;
            mediaDataController.p1();
            bw1Var.aa = document;
            bw1Var.ba = false;
            presentFragment(bw1Var, z);
            if (!pl.Q1() || this.J0) {
                return;
            }
            finishFragment();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0066, code lost:
    
        if ((r0 - getConnectionsManager().getCurrentTime()) <= 0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0079, code lost:
    
        if (r6 == 1) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b4(boolean z) {
        int i;
        my8 my8Var;
        if (z && (i = this.O3) >= 0 && (my8Var = this.d) != null) {
            my8Var.g(i);
        }
        rv8 rv8Var = this.a0;
        if (rv8Var == null || this.s1) {
            return;
        }
        SharedPreferences sharedPreferences = kh7.s1(this.currentAccount).Z3;
        long j = this.i1;
        if (j == 0) {
            j = this.e1;
            if (j == 0) {
                j = -this.f1;
            }
        }
        long j2 = j;
        boolean z2 = false;
        String p = qv7.p(j2, this.g1, false);
        boolean contains = sharedPreferences.contains("notify2_" + p);
        int g = wx6.g("notify2_", p, sharedPreferences, 0);
        int g2 = wx6.g("notifyuntil_", p, sharedPreferences, 0);
        if (g != 3 || g2 == Integer.MAX_VALUE) {
            if (g == 0) {
                if (!contains) {
                    z2 = getNotificationsController().x(j2, null, false, false);
                }
                z2 = true;
            }
        }
        rv8Var.setNotifications(z2);
    }

    public final int c2() {
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        return org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + ((aVar == null || !aVar.getOccupyStatusBar()) ? 0 : pl.m);
    }

    public final void c3() {
        TLRPC.ChatFull chatFull = this.v2;
        if (chatFull == null || chatFull.linked_chat_id == 0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", this.v2.linked_chat_id);
        if (getMessagesController().C(bundle, this, null, null)) {
            presentFragment(new bw1(bundle));
        }
    }

    public final void c4(boolean z) {
        byte b;
        int i;
        TLRPC.UserStatus userStatus;
        boolean z2;
        int i2 = 0;
        this.C2 = 0;
        int currentTime = getConnectionsManager().getCurrentTime();
        this.D2.clear();
        TLRPC.ChatFull chatFull = this.v2;
        if (!(chatFull instanceof TLRPC.TL_chatFull) && (!((z2 = chatFull instanceof TLRPC.TL_channelFull)) || chatFull.participants_count > 200 || chatFull.participants == null)) {
            if (!z2 || chatFull.participants_count <= 200) {
                return;
            }
            this.C2 = chatFull.online_count;
            return;
        }
        ArrayList arrayList = new ArrayList();
        while (true) {
            b = 1;
            if (i2 < this.v2.participants.participants.size()) {
                TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.v2.participants.participants.get(i2).user_id));
                if (X1 != null && (userStatus = X1.status) != null && ((userStatus.expires > currentTime || X1.id == getUserConfig().e()) && X1.status.expires > 10000)) {
                    this.C2++;
                }
                this.D2.add(Integer.valueOf(i2));
                if (X1 != null) {
                    if (X1.bot) {
                        i = -110;
                    } else if (X1.self) {
                        i = 50000 + currentTime;
                    } else {
                        TLRPC.UserStatus userStatus2 = X1.status;
                        if (userStatus2 != null) {
                            i = userStatus2.expires;
                        }
                    }
                    i2 = tg4.g(i, i2, 1, arrayList);
                }
                i = TLObject.FLAG_31;
                i2 = tg4.g(i, i2, 1, arrayList);
            } else {
                try {
                    break;
                } catch (Exception e) {
                    ef4.g(e, true);
                }
            }
        }
        Collections.sort(this.D2, Comparator$-EL.reversed(Comparator$-CC.comparingInt(new uo1(arrayList, b))));
        if (z && this.d != null && this.x4 > 0) {
            pl.X3(this.a);
        }
        if (this.O == null || this.N4 == -1) {
            return;
        }
        if ((this.D2.size() > 5 || this.W4 == 2) && this.W4 != 1) {
            this.O.l1(this.D2, this.v2);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        if (this.O.y0()) {
            return super.canBeginSlide();
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void clearViews() {
        this.n6 = null;
        super.clearViews();
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002a, code lost:
    
        if (r1 != null) goto L17;
     */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final org.telegram.ui.ActionBar.a createActionBar(Context context) {
        zo5 zo5Var;
        zo5 zo5Var2;
        LaunchActivity launchActivity;
        zv1 zv1Var;
        i14 i14Var;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        org.telegram.ui.ActionBar.e lastFragment = this.parentLayout.getLastFragment();
        if ((lastFragment instanceof bw1) && (zv1Var = ((bw1) lastFragment).Da) != null && (i14Var = zv1Var.f) != null) {
            if (i14Var != null) {
                TLRPC.ChatTheme chatTheme = i14Var.d;
                if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
                    TL_stars.StarGift starGift = ((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                    }
                }
                tL_starGiftUnique = null;
            }
            this.A0 = lastFragment.getResourceProvider();
        }
        v20 v20Var = new v20(this, context, this.A0, (byte) 5);
        boolean z = true;
        v20Var.setForceSkipTouches(true);
        v20Var.setBackgroundColor(0);
        v20Var.K(this.n6 != null ? 553648127 : lvb.v0(lvb.f8, this.A0), false);
        int i = lvb.v8;
        v20Var.L(lvb.v0(i, this.A0), false);
        v20Var.L(lvb.v0(i, this.A0), true);
        v20Var.setCastShadows(false);
        v20Var.setAddToContainer(false);
        v20Var.setClipContent(true);
        if (!this.J0 && (((zo5Var = this.parentLayout) == null || !((ActionBarLayout) zo5Var).b) && ((pl.Q1() || this.inBubbleMode) && (!pl.Q1() || this.inBubbleMode || (zo5Var2 = this.parentLayout) == null || (launchActivity = LaunchActivity.H1) == null || zo5Var2 != launchActivity.r0)))) {
            z = false;
        }
        v20Var.setOccupyStatusBar(z);
        if (!this.J0) {
            v20Var.setBackButtonDrawable(new ee0(false));
            v20Var.getBackButton().setTranslationX(pl.M(2.0f));
            ImageView backButton = v20Var.getBackButton();
            backButton.setOnLongClickListener(new v0(this, backButton, (byte) 6));
            return v20Var;
        }
        v20Var.setBackButtonDrawable(new ee0(false));
        v20Var.getBackButton().setTranslationX(pl.M(2.0f));
        v20Var.e.setContentDescription(ag6.M0(2131746174, null));
        v20Var.e.setImageResource(R.drawable.outline_header_qr_24);
        v20Var.e.setColorFilter(lvb.v0(i, this.A0), PorterDuff.Mode.SRC_IN);
        v20Var.e.setOnClickListener(new wv8(this, (byte) 4));
        return v20Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0035, code lost:
    
        if (r4 != null) goto L17;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v273, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v278 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [boolean, byte, int] */
    /* JADX WARN: Type inference failed for: r14v3 */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        jm0 jm0Var;
        int i;
        TLRPC.UserFull userFull;
        TLRPC.ChatFull chatFull;
        ?? r14;
        TLRPC.Document document;
        int i2;
        Object obj;
        hvb hvbVar;
        int i3;
        TLRPC.UserFull userFull2;
        TLRPC.ChatParticipants chatParticipants;
        zv1 zv1Var;
        i14 i14Var;
        lvb.X(context);
        ?? r0 = 0;
        lvb.J(context, false);
        org.telegram.ui.ActionBar.e lastFragment = this.parentLayout.getLastFragment();
        StateListAnimator stateListAnimator = null;
        if ((lastFragment instanceof bw1) && (zv1Var = ((bw1) lastFragment).Da) != null && (i14Var = zv1Var.f) != null) {
            if (i14Var != null) {
                TLRPC.ChatTheme chatTheme = i14Var.d;
                if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
                    TL_stars.StarGift starGift = ((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift;
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = starGift instanceof TL_stars.TL_starGiftUnique ? (TL_stars.TL_starGiftUnique) starGift : null;
                }
            }
            this.A0 = lastFragment.getResourceProvider();
        }
        this.U1 = 0;
        this.V1 = 1.0f;
        this.X1 = false;
        this.hasOwnBackground = true;
        this.Q1 = d2();
        this.actionBar.setActionBarMenuOnItemClick(new sx8(this, context));
        wx8 wx8Var = this.O;
        if (wx8Var != null) {
            wx8Var.P0();
        }
        long j = this.i1;
        if (j == 0) {
            j = this.e1;
            if (j == 0) {
                j = -this.f1;
            }
        }
        this.fragmentView = new ux8(this, context);
        pqc pqcVar = new pqc(this.fragmentView);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        jm0 jm0Var2 = this.S6;
        jm0Var2.e(pqcVar, viewGroup);
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        if (this.s1) {
            this.y5 = new FrameLayout(context);
            this.z5 = new FrameLayout[2];
            this.C5 = new b61[2];
            int i4 = 0;
            for (int i5 = 2; i4 < i5; i5 = 2) {
                yx8 yx8Var = new yx8(context);
                hm0 b = getBaseSimpleGlass().c.b(yx8Var, new am0(lvb.d6, this.A0));
                b.r(pl.M(8.0f));
                b.s(pl.M(22.0f));
                yx8Var.setBackground(b);
                this.z5[i4] = new FrameLayout(context);
                this.C5[i4] = new b61(context, this.A0);
                this.C5[i4].setRoundRadius(pl.M(19.0f));
                this.C5[i4].setUseWrapContent(true);
                this.C5[i4].setPadding(pl.M(16.0f), r0, pl.M(16.0f), r0);
                if (i4 == 0) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
                    this.A5 = spannableStringBuilder;
                    spannableStringBuilder.setSpan(new no2(R.drawable.filled_premium_camera), r0, 1, 33);
                    this.A5.append((CharSequence) "  ").append((CharSequence) ag6.L0(2131744407));
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("c");
                    this.B5 = spannableStringBuilder2;
                    spannableStringBuilder2.setSpan(new no2(R.drawable.filled_add_album), r0, 1, 33);
                    this.B5.append((CharSequence) "  ").append((CharSequence) ag6.L0(2131744402));
                    this.C5[i4].h(this.A5, r0);
                } else {
                    this.C5[i4].h(ag6.L0(2131744081), r0);
                }
                yx8Var.setOnClickListener(new w0(this, i4, (byte) 21));
                x6f.b(yx8Var, 0.02f, 1.2f);
                this.C5[i4].setStateListAnimator(stateListAnimator);
                yx8Var.addView(this.C5[i4], j0f.e(-2, -1, 17));
                this.z5[i4].addView(yx8Var, j0f.e(-2, 60, 1));
                this.y5.addView(this.z5[i4], j0f.e(-1, -1, 87));
                if (i4 == 1 || !getMessagesController().l5()) {
                    p3(this.z5[i4], 1.0f);
                }
                i4++;
                r0 = 0;
                stateListAnimator = null;
            }
        }
        TLRPC.ChatFull chatFull2 = this.v2;
        ArrayList arrayList = (chatFull2 == null || (chatParticipants = chatFull2.participants) == null || chatParticipants.participants.size() <= 5) ? null : this.D2;
        if (this.x1) {
            jm0Var = jm0Var2;
            i = 6;
        } else if (this.t1 && (((userFull = this.w2) != null && userFull.stargifts_count > 0) || ((chatFull = this.v2) != null && chatFull.stargifts_count > 0))) {
            this.w1 = true;
            jm0Var = jm0Var2;
            i = 14;
        } else if (this.r1) {
            jm0Var = jm0Var2;
            i = 10;
        } else {
            jm0Var = jm0Var2;
            i = arrayList != null ? 7 : -1;
        }
        O1(context);
        jm0 jm0Var3 = jm0Var;
        tpa tpaVar = this.R;
        TLRPC.UserFull userFull3 = this.w2;
        long j2 = j;
        wx8 wx8Var2 = new wx8(this, context, j2, tpaVar, userFull3 != null ? userFull3.common_chats_count : 0, this.D2, this.v2, userFull3, i, this.y1, this, this, this.A0, getBaseSimpleGlass().c);
        this.O = wx8Var2;
        wx8Var2.setLayoutParams(new ge9(-1, -1));
        byte b2 = 4;
        byte b3 = 3;
        if (this.e1 == 0 || this.r0 == null || this.s1) {
            this.c0 = new l19(context);
            bz8 bz8Var = new bz8(context);
            this.d0 = bz8Var;
            this.c0.setTrailingView(bz8Var);
            iz8 iz8Var = this.O5;
            if (iz8Var != null) {
                this.c0.setGlassFactory(iz8Var.c);
            }
            this.d0.setOnClickListener(new wv8(this, (byte) 2));
            this.c0.setColor(this.n6);
            TLRPC.UserFull userFull4 = this.w2;
            if (userFull4 != null && (document = userFull4.saved_music) != null) {
                this.c0.setMusicDocument(document);
            }
            this.c0.setOnClickListener(new wv8(this, b3));
            this.a0 = new rv8(context, pl.M(74.0f));
            n3();
            r14 = 0;
            b4(false);
            this.a0.setOnActionClickListener(new sv8(this, b2));
        } else {
            r14 = 0;
        }
        tsa D = this.simpleActionBar.D();
        if (this.e1 == getUserConfig().n && !this.s1 && ix2.r(this.currentAccount).v(7) == null) {
            ix2.r(this.currentAccount).C();
        }
        byte b4 = 20;
        if (this.r0 != null && !this.s1) {
            usa a = D.a(32, R.drawable.outline_header_search);
            a.M();
            a.K(new p20(this, b4));
            this.U0 = a;
            a.setContentDescription(ag6.L0(2131745431));
            this.U0.setSearchFieldHint(ag6.L0(2131745431));
            this.O.getSearchItem().setVisibility(8);
            if (this.O.getSearchOptionsItem() != null) {
                this.O.getSearchOptionsItem().setVisibility(8);
            }
            if (this.O.getSaveItem() != null) {
                this.O.getSaveItem().setVisibility(8);
            }
            if (this.n1) {
                this.U0.setVisibility(8);
            }
        }
        usa a2 = D.a(16, R.drawable.profile_video);
        this.R0 = a2;
        a2.setContentDescription(ag6.L0(2131743207));
        if (this.f1 != 0) {
            this.Q0 = D.a(15, R.drawable.msg_voicechat2);
            boolean W = ne2.W(this.F2);
            usa usaVar = this.Q0;
            if (W) {
                usaVar.setContentDescription(ag6.L0(2131743040));
            } else {
                usaVar.setContentDescription(ag6.L0(2131742899));
            }
        } else {
            usa a3 = D.a(15, R.drawable.call);
            this.Q0 = a3;
            a3.setContentDescription(ag6.L0(2131752607));
        }
        if (this.s1) {
            usa a4 = D.a(41, R.drawable.group_edit_profile);
            this.S0 = a4;
            a4.setContentDescription(ag6.L0(2131751292));
        } else {
            usa a5 = D.a(12, R.drawable.group_edit_profile);
            this.S0 = a5;
            a5.setContentDescription(ag6.L0(2131751292));
        }
        usa a6 = D.a(10, R.drawable.ic_ab_other);
        this.T0 = a6;
        a6.setSubMenuDelegate(new ct8(this, (byte) 1));
        ImageView imageView = new ImageView(context);
        this.Y0 = imageView;
        jwb.s(imageView, lvb.v8, this.A0, PorterDuff.Mode.MULTIPLY);
        pl.S3(0.8f, this.Y0, r14, r14);
        this.Y0.setImageResource(R.drawable.msg_mini_autodelete_timer);
        this.T0.addView(this.Y0, j0f.d(12, 12.0f, 19, 8.0f, 2.0f, 0.0f, 0.0f));
        this.T0.setContentDescription(ag6.L0(2131754834));
        this.T0.L(jm0Var3, x1e.h(this.resourceProvider));
        if (this.a == null || this.r0 == null) {
            i2 = -1;
            obj = null;
        } else {
            int K0 = this.c.K0();
            View m = this.c.m(K0);
            if (m != null) {
                m.getTop();
                this.a.getPaddingTop();
            } else {
                K0 = -1;
            }
            i2 = K0;
            obj = this.s.getTag();
        }
        L1(r14);
        this.d = new my8(this, context);
        this.e = new xy8(this, context);
        pc0 pc0Var = new pc0();
        this.q0 = pc0Var;
        pc0Var.p = 2.3809524f;
        pc0Var.l = true;
        this.fragmentView.setWillNotDraw(r14);
        ux8 ux8Var = (ux8) this.fragmentView;
        this.s5 = ux8Var;
        ux8Var.setClipChildren(r14);
        pw8 pw8Var = new pw8(this, context, this.A0);
        this.a = pw8Var;
        pw8Var.setLegacySections(r14);
        this.a.x1();
        pw8 pw8Var2 = this.a;
        pw8Var2.getClass();
        pw8Var2.setSectionsOverscanTop(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + pl.m);
        pw8 pw8Var3 = this.a;
        int i6 = lvb.a7;
        jwb.h(i6, this.A0, pw8Var3);
        this.a.setVerticalScrollBarEnabled(r14);
        cpc cpcVar = new cpc(this.a, (ViewGroup) this.fragmentView, new kg5(this, (byte) 1));
        cpcVar.h = true;
        qw8 qw8Var = new qw8(this);
        this.a.setItemAnimator(qw8Var);
        qw8Var.e = (short) 320;
        qw8Var.d = (short) 320;
        qw8Var.c = (short) 320;
        qw8Var.m = r14;
        qw8Var.C = r14;
        j63 j63Var = j63.h;
        qw8Var.o(j63Var);
        this.a.setClipToPadding(r14);
        this.a.setClipChildren(r14);
        this.a.setHideIfEmpty(r14);
        rw8 rw8Var = new rw8(this);
        this.c = rw8Var;
        rw8Var.i1(1);
        rw8 rw8Var2 = this.c;
        rw8Var2.r = r14;
        this.a.setLayoutManager(rw8Var2);
        this.a.setGlowColor(r14);
        this.a.setAdapter(this.d);
        frameLayout.addView(this.a, j0f.e(-1, -1, 51));
        this.a.setOnItemClickListener(new ot0((Object) this, (Object) context, j2, (byte) 6));
        this.a.setOnItemLongClickListener(new uw8(this, context));
        if (this.r1 || this.t1 || this.x1) {
            f4();
            K();
            this.t6 = true;
            this.r6 = this.N4;
            this.s6 = r14;
        }
        if (this.U0 != null) {
            td9 td9Var = new td9(context);
            this.b = td9Var;
            td9Var.setVerticalScrollBarEnabled(r14);
            this.b.setLayoutManager(new g96(1, r14));
            jwb.H(this.b, lvb.e8, this.A0);
            this.b.setAdapter(this.e);
            hvbVar = null;
            this.b.setItemAnimator(null);
            this.b.setVisibility(8);
            this.b.setLayoutAnimation(null);
            jwb.h(lvb.d6, this.A0, this.b);
            frameLayout.addView(this.b, j0f.e(-1, -1, 51));
            this.b.setOnItemClickListener(new fk4(this, (byte) 26));
            this.b.setOnItemLongClickListener(new sv8(this, (byte) 5));
            this.b.setOnScrollListener(new vw8(this, r14));
            this.b.v1(1, true);
            gab gabVar = new gab(context);
            this.P = gabVar;
            gabVar.setAnimateLayoutChange(true);
            this.P.e.setVisibility(8);
            this.P.setVisibility(8);
            frameLayout.addView(this.P);
            this.e.H();
        } else {
            hvbVar = null;
        }
        if (this.E1 != 0) {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.E1));
            if (this.H2 == null) {
                TLRPC.TL_channels_getParticipant tL_channels_getParticipant = new TLRPC.TL_channels_getParticipant();
                tL_channels_getParticipant.channel = kh7.i1(M0);
                tL_channels_getParticipant.participant = getMessagesController().j1(this.e1);
                getConnectionsManager().sendRequest(tL_channels_getParticipant, new dw8(this, (byte) 4));
            }
            byte b5 = 29;
            b6 b6Var = new b6(context, b5);
            b6Var.setWillNotDraw(r14);
            b6Var.setPadding(r14, r14, r14, pl.n);
            frameLayout.addView(b6Var, j0f.a(-1.0f, (pl.n / pl.p) + 51.0f, 83));
            b6Var.setOnClickListener(new cy5(this, M0, b5));
            TextView textView = new TextView(context);
            jwb.X(textView, lvb.p7, this.A0);
            textView.setTextSize(1, 15.0f);
            textView.setGravity(17);
            textView.setTypeface(pl.o());
            textView.setText(ag6.L0(2131753713));
            b6Var.addView(textView, j0f.d(-2, -2.0f, 17, 0.0f, 1.0f, 0.0f, 0.0f));
            this.a.setPadding(r14, d2(), r14, pl.M(48.0f));
            this.a.setBottomGlowOffset(pl.M(48.0f));
        } else {
            this.a.setPadding(r14, d2(), r14, r14);
        }
        az8 az8Var = new az8(this, context);
        this.d1 = az8Var;
        az8Var.a(this.n6, r14);
        this.d1.setBackgroundColor(getThemedColor(i6));
        frameLayout.addView(this.d1);
        mn mnVar = new mn(context);
        this.e0 = mnVar;
        mnVar.setPivotX(pl.M(30.0f));
        this.e0.setPivotY(pl.M(30.0f));
        this.Y = new k66((byte) 16, context, this);
        this.Z = new fu((byte) 23, context, (Object) this);
        ImageReceiver imageReceiver = new ImageReceiver(this.Z);
        this.x5 = imageReceiver;
        imageReceiver.q0(pl.M(11.0f));
        pl.S3(1.0f, this.Z, true, r14);
        this.Z.setClipChildren(r14);
        frameLayout.addView(this.Z, j0f.d(-1, -1.0f, 8388611, 0.0f, 0.0f, 0.0f, 0.0f));
        this.Y.setPivotX(0.0f);
        this.Y.setPivotY(0.0f);
        c19 c19Var = new c19(context);
        this.u0 = c19Var;
        c19Var.addView(this.Y, j0f.e(100, 100, 51));
        this.Z.addView(this.u0, j0f.c(-1.0f, -1));
        yw8 yw8Var = new yw8(context);
        this.f0 = yw8Var;
        yw8Var.v(X1());
        this.f0.getImageReceiver().x0 = true;
        this.f0.setRoundRadiusForExpand(m2());
        this.f0.setPivotX(0.0f);
        this.f0.setPivotY(0.0f);
        this.Y.addView(this.f0, j0f.c(-1.0f, -1));
        this.f0.setOnClickListener(new wv8(this, (byte) 9));
        this.f0.setHasStories(N2());
        this.f0.setOnLongClickListener(new mt(this, (byte) 11));
        yf5 yf5Var = new yf5(this, context);
        this.h0 = yf5Var;
        yf5Var.setSize(pl.M(26.0f));
        this.h0.setProgressColor(-1);
        this.h0.setNoProgress(r14);
        this.Y.addView(this.h0, j0f.c(-1.0f, -1));
        ImageView imageView2 = new ImageView(context);
        this.i0 = imageView2;
        imageView2.setPadding(pl.M(10.0f), pl.M(10.0f), pl.M(5.0f), pl.M(5.0f));
        ImageView imageView3 = this.i0;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType);
        this.i0.setAlpha(0.0f);
        this.i0.setScaleX(0.85f);
        this.i0.setScaleY(0.85f);
        ImageView imageView4 = this.i0;
        e0c e0cVar = new e0c(context, hvbVar);
        this.m0 = e0cVar;
        imageView4.setImageDrawable(e0cVar);
        this.i0.setTranslationY(-1.0f);
        frameLayout.addView(this.i0, j0f.e(34, 34, 51));
        ImageView imageView5 = new ImageView(context);
        this.j0 = imageView5;
        imageView5.setScaleType(scaleType);
        this.j0.setAlpha(0.0f);
        this.j0.setImageDrawable(new rl0());
        frameLayout.addView(this.j0, j0f.e(16, 16, 51));
        ImageView imageView6 = new ImageView(context);
        this.k0 = imageView6;
        imageView6.setImageResource(R.drawable.star_small_outline);
        jwb.s(this.k0, lvb.s8, this.A0, PorterDuff.Mode.SRC_IN);
        this.k0.setAlpha(0.0f);
        this.k0.setScaleY(0.0f);
        this.k0.setScaleX(0.0f);
        frameLayout.addView(this.k0, j0f.e(20, 20, 51));
        ImageView imageView7 = new ImageView(context);
        this.l0 = imageView7;
        imageView7.setImageResource(R.drawable.star_small_inner);
        this.l0.setAlpha(0.0f);
        this.l0.setScaleY(0.0f);
        this.l0.setScaleX(0.0f);
        frameLayout.addView(this.l0, j0f.e(20, 20, 51));
        h4();
        C3(r14, r14);
        zw8 zw8Var = this.o0;
        if (zw8Var != null) {
            zw8Var.K();
        }
        oz8 oz8Var = this.n0;
        if (oz8Var != null) {
            oz8Var.c();
        }
        this.N = new ny8(this, context);
        oz8 oz8Var2 = new oz8(context);
        this.n0 = oz8Var2;
        oz8Var2.setSize(X1());
        long j3 = this.e1;
        if (j3 == 0) {
            j3 = -this.f1;
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        pw8 pw8Var4 = this.a;
        yw8 yw8Var2 = this.f0;
        getClassGuid();
        this.o0 = new zw8(this, context, j3, aVar, pw8Var4, yw8Var2, this.N, this.n0);
        if (this.e1 != getUserConfig().n && (userFull2 = this.w2) != null) {
            this.t5 = userFull2.profile_photo == null ? 0.0f : 1.0f;
        }
        if (!this.q1) {
            this.o0.setChatInfo(this.v2);
        }
        this.Z.addView(this.o0);
        this.Z.addView(this.n0, j0f.c(138.0f, -1));
        this.Z.addView(this.N);
        rv8 rv8Var = this.a0;
        if (rv8Var != null) {
            this.Z.addView(rv8Var, j0f.c(-1.0f, -1));
        }
        l19 l19Var = this.c0;
        if (l19Var != null) {
            this.Z.addView(l19Var, j0f.c(-1.0f, -1));
            this.Z.addView(this.d0, j0f.c(-1.0f, -1));
        }
        this.f0.setAvatarsViewPager(this.o0);
        oy8 oy8Var = new oy8(this, context);
        this.p0 = oy8Var;
        this.Z.addView(oy8Var, j0f.c(-1.0f, -1));
        frameLayout.addView(this.actionBar);
        ot1 ot1Var = new ot1((byte) 3, context, this);
        this.f = ot1Var;
        ot1Var.setTextColor(getThemedColor(lvb.mi));
        this.f.setPadding(r14, pl.M(6.0f), r14, pl.M(4.0f));
        this.f.setTextSizePx(pl.M(17.5f));
        this.f.setGravity(3);
        this.f.setTypeface(pl.o());
        this.f.setLeftDrawableTopPadding(-pl.M(1.3f));
        this.f.setPivotX(0.0f);
        this.f.setPivotY(0.0f);
        this.f.setScrollNonFitText(true);
        this.f.setFocusable(true);
        this.f.setEllipsizeByGradient(true);
        this.Z.addView(this.f, j0f.d(-2, -2.0f, 51, 109.0f, -6.0f, 0.0f, 0.0f));
        ax8 ax8Var = new ax8(this, context);
        this.r = ax8Var;
        ax8Var.setEllipsizeByGradient(true);
        this.r.setTextColor(A1(getThemedColor(lvb.B8), null));
        this.r.setTextSizePx(pl.M(13.5f));
        this.r.setGravity(3);
        this.r.setPivotX(pl.M(8.0f));
        this.r.setPivotY(pl.M(8.0f));
        this.r.setPadding(pl.M(4.0f), pl.M(2.0f), pl.M(4.0f), pl.M(2.0f));
        this.r.setFocusable(true);
        this.Z.addView(this.r, j0f.d(-2, -2.0f, 51, 105.0f, -2.0f, 4.0f, 0.0f));
        I1();
        this.Z.addView(this.e0);
        p2b p2bVar = new p2b(context);
        this.T = p2bVar;
        p2bVar.setLayoutParams(j0f.d(32, 32.0f, 3, 103.0f, -2.0f, 0.0f, 0.0f));
        this.T.setResourcesProvider(this.A0);
        J1();
        this.T.setDelegate(new sv8(this, (byte) 8));
        this.T.setOnClickListener(new wv8(this, (byte) 10));
        TLRPC.UserFull userFull5 = this.w2;
        if (userFull5 != null) {
            this.T.set(userFull5.stars_rating);
        }
        this.Z.addView(this.T);
        int i7 = i2;
        this.v0 = new bx8(this, context, this.currentAccount, a(), this.q1, this.Y, this.f0, this.A0, context);
        i4(r14);
        TLRPC.UserFull userFull6 = this.w2;
        if (userFull6 != null) {
            this.v0.setStories(userFull6.stories);
        } else {
            TLRPC.ChatFull chatFull3 = this.v2;
            if (chatFull3 != null) {
                this.v0.setStories(chatFull3.stories);
            }
        }
        yw8 yw8Var3 = this.f0;
        if (yw8Var3 != null) {
            yw8Var3.setHasStories(N2());
        }
        this.Z.addView(this.v0, j0f.c(-1.0f, -1));
        y09 y09Var = new y09(context, this.currentAccount, a(), this.Y);
        this.w0 = y09Var;
        this.Z.addView(y09Var, (int) r14, j0f.c(-1.0f, -1));
        e4(true);
        x89 x89Var = new x89(context);
        this.s = x89Var;
        if (this.a0 != null) {
            x89Var.setVisibility(8);
        }
        n4();
        if (this.e1 == 0) {
            this.s.setImageResource(R.drawable.profile_discuss);
            this.s.setContentDescription(ag6.L0(2131743148));
        } else if (this.r0 != null) {
            this.V = new u89(R.raw.camera_outline, pl.M(56.0f), pl.M(56.0f), false, null);
            this.W = new u89(R.raw.camera_outline, pl.M(42.0f), pl.M(42.0f), false, null);
            rv8 rv8Var2 = this.a0;
            if (rv8Var2 != null) {
                rv8Var2.e();
                this.a0.a();
                this.a0.b();
                this.a0.c();
                rv8 rv8Var3 = this.a0;
                if (rv8Var3.G) {
                    rv8Var3.G = r14;
                    rv8Var3.d();
                }
            } else {
                this.s.setAnimation(this.V);
                this.s.setContentDescription(ag6.L0(2131754901));
                this.s.setPadding(pl.M(2.0f), r14, r14, pl.M(2.0f));
            }
        } else {
            rv8 rv8Var4 = this.a0;
            if (rv8Var4 != 0) {
                rv8Var4.o(r14, true);
            }
            this.s.setImageResource(R.drawable.profile_newmsg);
            this.s.setContentDescription(ag6.L0(2131754814));
        }
        this.s.setScaleType(scaleType);
        frameLayout.addView(this.s, j0f.d(60, 60.0f, 53, 0.0f, 0.0f, 16.0f, 0.0f));
        this.s.setOnClickListener(new wv8(this, (byte) 11));
        O2(r14);
        if (i7 != -1 && obj != null) {
            this.s.setTag(Integer.valueOf((int) r14));
            this.s.setScaleX(0.2f);
            this.s.setScaleY(0.2f);
            this.s.setAlpha(0.0f);
        }
        this.a.setOnScrollListener(new vw8(this, (byte) 1));
        UndoView undoView = new UndoView(context, null, r14, this.A0);
        this.M = undoView;
        frameLayout.addView(undoView, j0f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.k2 = ofFloat;
        ofFloat.addUpdateListener(new fw8(this, (byte) 3));
        this.k2.setInterpolator(j63Var);
        this.k2.addListener(new cx8(this, r14));
        f4();
        W();
        ok5 ok5Var = new ok5(getContext(), 3);
        ok5Var.q(true);
        ok5Var.h = pl.M(310.0f);
        ok5Var.d = 2300L;
        ok5Var.U = true;
        ok5Var.e = true;
        ok5Var.n(11.0f, 6.0f, 11.0f, 7.0f);
        ok5Var.v0 = pl.M(4.0f);
        this.X = ok5Var;
        ok5Var.setPadding(pl.M(8.0f), r14, pl.M(8.0f), r14);
        this.X.l(getBaseSimpleGlass().c);
        frameLayout.addView(this.X, j0f.e(-1, rt7.f2, 55));
        this.O.setForwardRestrictedHint(this.X);
        dx8 dx8Var = new dx8(this, (ViewGroup) getParentActivity().getWindow().getDecorView(), frameLayout);
        this.Z4 = dx8Var;
        dx8Var.E = new or3(this);
        this.o0.setPinchToZoomHelper(dx8Var);
        this.y0.setAlpha(r14);
        this.z0.setColor(getThemedColor(lvb.i6));
        k4();
        fx8 fx8Var = new fx8(r14, context, this);
        this.U = fx8Var;
        int i8 = lvb.d6;
        fx8Var.setForeground(new ColorDrawable(mo2.o(getThemedColor(i8), 100)));
        this.U.setFocusable((boolean) r14);
        this.U.setImportantForAccessibility(2);
        this.U.setOnClickListener(new wv8(this, r14));
        this.U.setVisibility(8);
        this.U.setFitsSystemWindows(true);
        this.s5.addView(this.U, j0f.c(-1.0f, -1));
        N1();
        if (this.s1) {
            i3 = 87;
            this.s5.addView(this.y5, j0f.e(-1, 60, 87));
        } else {
            i3 = 87;
        }
        rv8 rv8Var5 = this.a0;
        if (rv8Var5 != null && rv8Var5.k()) {
            ImageView imageView8 = new ImageView(context);
            this.P0 = imageView8;
            imageView8.setScaleType(scaleType);
            this.P0.setImageResource(R.drawable.call);
            this.P0.setVisibility(8);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(pl.M(48.0f), org.telegram.ui.ActionBar.a.getCurrentActionBarHeight());
            layoutParams.topMargin = this.actionBar.getOccupyStatusBar() ? pl.m : r14;
            layoutParams.setMarginEnd(layoutParams.width);
            layoutParams.gravity = 8388613;
            frameLayout.addView(this.P0, layoutParams);
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.E5 = frameLayout2;
        jwb.h(i8, this.A0, frameLayout2);
        View view = new View(context);
        jwb.h(lvb.d7, this.A0, view);
        this.E5.addView(view, j0f.d(-1, 1.0f / pl.p, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.F5 = new b61(context, this.A0);
        this.F5.h(ag6.L0(2131745618), r14);
        this.E5.addView(this.F5, j0f.d(-1, 48.0f, rt7.D1, 10.0f, (1.0f / pl.p) + 10.0f, 10.0f, 10.0f));
        this.F5.setOnClickListener(new wv8(this, (byte) 1));
        this.E5.setVisibility(8);
        this.E5.setTranslationY(pl.M(69.0f));
        this.s5.addView(this.E5, j0f.e(-1, -2, i3));
        this.T6 = new ch0(this, cpcVar, (byte) 8);
        B3();
        View view2 = this.fragmentView;
        sv8 sv8Var = new sv8(this, (byte) 3);
        WeakHashMap weakHashMap = zoc.a;
        roc.i(view2, sv8Var);
        return this.fragmentView;
    }

    @Override // as5
    public final boolean d() {
        return true;
    }

    public final int d2() {
        return X1() + e2();
    }

    public final void d3(boolean z) {
        TLRPC.TL_businessLocation tL_businessLocation;
        TLRPC.UserFull userFull = this.w2;
        if (userFull == null || (tL_businessLocation = userFull.business_location) == null) {
            return;
        }
        byte b = 0;
        if (tL_businessLocation.geo_point == null || z) {
            boolean z2 = e21.a;
            org.telegram.messenger.a.q();
            try {
                getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?q=" + this.w2.business_location.address, new Object[0]))));
                return;
            } catch (Exception e) {
                ef4.g(e, true);
                return;
            }
        }
        ox8 ox8Var = new ox8(3, b);
        ox8Var.setResourceProvider(this.A0);
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.local_id = -1;
        tL_message.peer_id = getMessagesController().y1(a());
        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
        TLRPC.TL_businessLocation tL_businessLocation2 = this.w2.business_location;
        tL_messageMediaGeo.geo = tL_businessLocation2.geo_point;
        tL_messageMediaGeo.address = tL_businessLocation2.address;
        tL_message.media = tL_messageMediaGeo;
        ox8Var.V0 = false;
        ox8Var.G0(new e97(nic.t0, tL_message, false, false));
        presentFragment(ox8Var);
    }

    public final void d4() {
        CharSequence charSequence;
        ax8 ax8Var = this.r;
        if (ax8Var != null) {
            if ((!this.X5 || (charSequence = this.c6) == null) && (!this.B6 || (charSequence = this.A6) == null)) {
                charSequence = this.z6;
            }
            if (!ax8Var.o(charSequence, !this.G1) || this.fragmentView == null) {
                return;
            }
            O2(false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatParticipant chatParticipant;
        my8 my8Var;
        zo5 zo5Var;
        TLRPC.ChatFull chatFull;
        TLRPC.User X1;
        TLRPC.ChatFull chatFull2;
        TLRPC.ChatFull chatFull3;
        TLRPC.Chat chat;
        pw8 pw8Var;
        pw8 pw8Var2;
        dd9 dd9Var;
        byte b = 22;
        if (i == rt7.G5 || i == rt7.s3) {
            if (ne2.R(kh7.s1(this.currentAccount).M0(Long.valueOf(this.f1)))) {
                getMessagesController().O1().j(a(), new zm0(b), false, this.A0);
                return;
            }
            return;
        }
        int i3 = 0;
        r8 = false;
        boolean z = false;
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = kh7.u5;
            Object[] objArr2 = ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0 && (intValue & TLObject.FLAG_19) == 0) ? false : true;
            if (this.e1 != 0) {
                if (objArr2 != false) {
                    e4(true);
                }
                if ((intValue & 1024) == 0 || (pw8Var2 = this.a) == null || (dd9Var = (dd9) pw8Var2.M(this.H3, false)) == null) {
                    return;
                }
                this.d.t(dd9Var, this.H3);
                return;
            }
            if (this.f1 != 0) {
                int i5 = intValue & TLObject.FLAG_13;
                if (i5 != 0 || (intValue & 8) != 0 || (intValue & 16) != 0 || (intValue & 32) != 0 || (intValue & 4) != 0 || (524288 & intValue) != 0) {
                    if (i5 != 0) {
                        Z3(true, false);
                    } else {
                        c4(true);
                    }
                    e4(true);
                }
                if (!objArr2 == true || (pw8Var = this.a) == null) {
                    return;
                }
                int childCount = pw8Var.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt = this.a.getChildAt(i6);
                    if (childAt instanceof kic) {
                        ((kic) childAt).i(intValue);
                    }
                }
                return;
            }
            return;
        }
        if (i == rt7.i1) {
            Long l = (Long) objArr[0];
            if (this.v2 == null || (chat = this.F2) == null || chat.id != l.longValue()) {
                return;
            }
            this.v2.online_count = ((Integer) objArr[1]).intValue();
            c4(true);
            e4(false);
            return;
        }
        if (i == rt7.N || i == rt7.d1) {
            L1(true);
            return;
        }
        if (i == rt7.c0) {
            if (this.j1) {
                pl.e3(new ro8(this, objArr, b));
                return;
            }
            return;
        }
        if (i == rt7.a0) {
            TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) objArr[0];
            TLRPC.EncryptedChat encryptedChat2 = this.E2;
            if (encryptedChat2 == null || encryptedChat.id != encryptedChat2.id) {
                return;
            }
            this.E2 = encryptedChat;
            Z3(false, false);
            g54 g54Var = this.Y1;
            if (g54Var != null) {
                g54Var.i();
                return;
            }
            return;
        }
        if (i == rt7.i0) {
            boolean z2 = this.k1;
            boolean z3 = getMessagesController().z0.indexOfKey(this.e1) >= 0;
            this.k1 = z3;
            if (z2 != z3) {
                L1(true);
                Z3(false, false);
                return;
            }
            return;
        }
        if (i == rt7.x2) {
            Long l2 = (Long) objArr[0];
            if (this.F2 != null) {
                long longValue = l2.longValue();
                TLRPC.Chat chat2 = this.F2;
                if (longValue == chat2.id && ne2.w(14, chat2)) {
                    TLRPC.ChatFull N0 = kh7.s1(this.currentAccount).N0(l2.longValue());
                    if (N0 != null) {
                        TLRPC.ChatFull chatFull4 = this.v2;
                        if (chatFull4 != null) {
                            N0.participants = chatFull4.participants;
                        }
                        this.v2 = N0;
                    }
                    wx8 wx8Var = this.O;
                    if (wx8Var != null) {
                        wx8Var.setChatInfo(this.v2);
                    }
                    TLRPC.ChatFull chatFull5 = this.v2;
                    if (chatFull5 != null) {
                        TLRPC.InputGroupCall inputGroupCall = chatFull5.call;
                        boolean z4 = this.p1;
                        if (inputGroupCall != null ? z4 : !z4) {
                            L1(false);
                        }
                    }
                    bx8 bx8Var = this.v0;
                    if (bx8Var != null && (chatFull3 = this.v2) != null) {
                        bx8Var.setStories(chatFull3.stories);
                    }
                    y09 y09Var = this.w0;
                    if (y09Var != null) {
                        y09Var.a();
                    }
                    yw8 yw8Var = this.f0;
                    if (yw8Var != null) {
                        yw8Var.setHasStories(N2());
                    }
                    if (l2.longValue() != 0) {
                        boolean z5 = e21.a;
                        r7 = (getMessagesController().O3() || (chatFull2 = this.v2) == null || !chatFull2.stargifts_available) ? false : true;
                        this.T0.Q(38, r7);
                        rv8 rv8Var = this.a0;
                        if (rv8Var != null) {
                            rv8Var.o(3, r7);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (i == rt7.V) {
            TLRPC.ChatFull chatFull6 = (TLRPC.ChatFull) objArr[0];
            if (this.e1 != 0 && (X1 = getMessagesController().X1(Long.valueOf(this.e1))) != null && chatFull6.id == X1.linked_community_id) {
                Z3(true, false);
            }
            TLRPC.Chat chat3 = this.F2;
            if (chat3 != null && chatFull6.id == chat3.linked_community_id) {
                Z3(true, false);
            }
            if (chatFull6.id == this.f1) {
                boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
                TLRPC.ChatFull chatFull7 = this.v2;
                if ((chatFull7 instanceof TLRPC.TL_channelFull) && chatFull6.participants == null) {
                    chatFull6.participants = chatFull7.participants;
                }
                Object[] objArr3 = chatFull7 == null && (chatFull6 instanceof TLRPC.TL_channelFull);
                this.v2 = chatFull6;
                if (this.m1 == 0) {
                    long j = chatFull6.migrated_from_chat_id;
                    if (j != 0) {
                        this.m1 = -j;
                        getMediaDataController().f0(0, this.classGuid, this.m1, this.g1, true);
                    }
                }
                U1();
                zw8 zw8Var = this.o0;
                if (zw8Var != null && !this.q1) {
                    zw8Var.setChatInfo(this.v2);
                }
                Z3(true, false);
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.f1));
                if (M0 != null) {
                    this.F2 = M0;
                    L1(true);
                }
                g54 g54Var2 = this.Y1;
                if (g54Var2 != null) {
                    g54Var2.i();
                }
                if (this.F2.megagroup && (objArr3 != false || !booleanValue)) {
                    a2(true);
                }
                I3();
                k4();
                bx8 bx8Var2 = this.v0;
                if (bx8Var2 != null && (chatFull = this.v2) != null) {
                    bx8Var2.setStories(chatFull.stories);
                }
                y09 y09Var2 = this.w0;
                if (y09Var2 != null) {
                    y09Var2.a();
                }
                yw8 yw8Var2 = this.f0;
                if (yw8Var2 != null) {
                    yw8Var2.setHasStories(N2());
                }
                wx8 wx8Var2 = this.O;
                if (wx8Var2 != null) {
                    wx8Var2.setChatInfo(this.v2);
                    return;
                }
                return;
            }
            return;
        }
        if (i == rt7.s) {
            removeSelfFromStack(true);
            return;
        }
        if (i == rt7.u) {
            long longValue2 = ((Long) objArr[0]).longValue();
            boolean booleanValue2 = ((Boolean) objArr[1]).booleanValue();
            if (longValue2 == a() && (zo5Var = this.parentLayout) != null && zo5Var.getFragmentStack().contains(this)) {
                if (booleanValue2 || this.parentLayout.getLastFragment() != this) {
                    if (this.parentLayout.getLastFragment() == this) {
                        finishFragment();
                        return;
                    } else {
                        removeSelfFromStack(true);
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i == rt7.F0) {
            TL_bots.BotInfo botInfo = (TL_bots.BotInfo) objArr[0];
            if (botInfo.user_id == this.e1) {
                this.G2 = botInfo;
                Z3(false, false);
                return;
            }
            return;
        }
        if (i == rt7.G0) {
            if (((Long) objArr[0]).longValue() == this.e1) {
                TLRPC.UserFull userFull = (TLRPC.UserFull) objArr[1];
                this.w2 = userFull;
                p2b p2bVar = this.T;
                if (p2bVar != null) {
                    p2bVar.set(userFull.stars_rating);
                }
                bx8 bx8Var3 = this.v0;
                if (bx8Var3 != null) {
                    bx8Var3.setStories(this.w2.stories);
                }
                y09 y09Var3 = this.w0;
                if (y09Var3 != null) {
                    y09Var3.a();
                }
                yw8 yw8Var3 = this.f0;
                if (yw8Var3 != null) {
                    yw8Var3.setHasStories(N2());
                }
                wx8 wx8Var3 = this.O;
                if (wx8Var3 != null) {
                    wx8Var3.setUserInfo(this.w2);
                }
                if (this.r0 != null) {
                    if (this.d != null && !TextUtils.equals(this.w2.about, this.A2)) {
                        this.d.g(this.X2);
                    }
                    if (this.s1) {
                        Z3(false, false);
                    }
                } else {
                    if (this.G1 || this.L0) {
                        this.I1 = true;
                    } else {
                        L1(true);
                    }
                    Z3(false, false);
                    wx8 wx8Var4 = this.O;
                    if (wx8Var4 != null) {
                        wx8Var4.setCommonGroupsCount(this.w2.common_chats_count);
                        W();
                        tpa tpaVar = this.R;
                        if (tpaVar == null || tpaVar.E) {
                            resumeDelayedFragmentAnimation();
                            O2(true);
                        }
                    }
                }
                I3();
                k4();
                if (this.x2 == null && !s2()) {
                    lz8 lz8Var = new lz8(this.currentAccount);
                    this.x2 = lz8Var;
                    ha6 ha6Var = new ha6(this, (byte) 18);
                    if (lz8Var.c) {
                        ha6Var.run();
                    } else {
                        lz8Var.h.add(ha6Var);
                    }
                    this.x2.b(this.w2);
                }
                if (!s2()) {
                    cz8 cz8Var = this.z2;
                    cz8 c = cz8.c(this.currentAccount, this.w2, cz8Var);
                    this.z2 = c;
                    this.y2 = c != cz8Var;
                    if (c != null) {
                        ha6 ha6Var2 = new ha6(this, (byte) 19);
                        if (c.b) {
                            ha6Var2.run();
                        } else {
                            c.h.add(ha6Var2);
                        }
                    }
                }
                if (this.T0 != null) {
                    boolean o2 = o2();
                    usa usaVar = this.T0;
                    if (o2) {
                        usaVar.S(44);
                    } else {
                        usaVar.u(44);
                    }
                    TLRPC.UserFull userFull2 = this.w2;
                    if (!userFull2.noforwards_my_enabled && !userFull2.noforwards_peer_enabled) {
                        z = true;
                    }
                    this.T0.Q(46, z);
                    this.T0.Q(47, !z);
                    return;
                }
                return;
            }
            return;
        }
        if (i == rt7.m0) {
            return;
        }
        if (i == 1) {
            if (((Boolean) objArr[2]).booleanValue() || a() != ((Long) objArr[0]).longValue()) {
                return;
            }
            ArrayList arrayList = (ArrayList) objArr[1];
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                e97 e97Var = (e97) arrayList.get(i7);
                if (this.E2 != null) {
                    TLRPC.MessageAction messageAction = e97Var.k.action;
                    if ((messageAction instanceof TLRPC.TL_messageEncryptedAction) && (messageAction.encryptedAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL) && (my8Var = this.d) != null) {
                        my8Var.f();
                    }
                }
            }
            return;
        }
        if (i == rt7.n4) {
            pw8 pw8Var3 = this.a;
            if (pw8Var3 != null) {
                pw8Var3.l1();
                return;
            }
            return;
        }
        if (i == rt7.C4) {
            Z3(false, false);
            return;
        }
        if (i == rt7.u1) {
            int i8 = this.d3;
            int i9 = this.b3;
            int i10 = this.Z2;
            f4();
            my8 my8Var2 = this.d;
            if (my8Var2 != null) {
                if (i8 == this.d3 && i9 == this.b3 && i10 == this.Z2) {
                    return;
                }
                my8Var2.f();
                return;
            }
            return;
        }
        if (i == rt7.v5) {
            if (this.q1) {
                e4(false);
                return;
            }
            return;
        }
        if (i == rt7.F1) {
            xy8 xy8Var = this.e;
            if (xy8Var != null) {
                xy8Var.c = xy8.I(this);
                this.e.w.clear();
                this.e.K();
                xy8 xy8Var2 = this.e;
                xy8Var2.J(xy8Var2.E);
                return;
            }
            return;
        }
        if (i == rt7.e0) {
            e4(false);
            return;
        }
        if (i == rt7.A5 || i == rt7.K5) {
            yw8 yw8Var4 = this.f0;
            if (yw8Var4 != null) {
                yw8Var4.setHasStories(N2());
                this.f0.setRoundRadiusForExpand((int) pl.T1(m2(), 0.0f, this.l2));
            }
            bx8 bx8Var4 = this.v0;
            if (bx8Var4 != null) {
                TLRPC.UserFull userFull3 = this.w2;
                if (userFull3 != null) {
                    bx8Var4.setStories(userFull3.stories);
                    return;
                }
                TLRPC.ChatFull chatFull8 = this.v2;
                if (chatFull8 != null) {
                    bx8Var4.setStories(chatFull8.stories);
                    return;
                }
                return;
            }
            return;
        }
        byte b2 = 20;
        if (i == rt7.l3) {
            usa usaVar2 = this.T0;
            if (usaVar2 != null) {
                TL_account.RequirementToContact P2 = getMessagesController().P2(this.e1);
                if (P2 != null && !(P2 instanceof TL_account.requirementToContactEmpty)) {
                    r7 = false;
                }
                usaVar2.Q(20, r7);
            }
            L3();
            return;
        }
        if (i == rt7.k5) {
            L3();
            return;
        }
        if (i == rt7.B3) {
            Z3(false, false);
            return;
        }
        if (i == rt7.F3) {
            Z3(false, false);
            return;
        }
        if (i == rt7.G3) {
            Z3(false, false);
            return;
        }
        if (i == rt7.A1) {
            if (a() == ((Long) objArr[0]).longValue()) {
                zo5 zo5Var2 = this.parentLayout;
                if (zo5Var2 == null || zo5Var2.getLastFragment() != this) {
                    removeSelfFromStack();
                    return;
                } else {
                    finishFragment();
                    return;
                }
            }
            return;
        }
        if (i == rt7.i3) {
            long longValue3 = ((Long) objArr[0]).longValue();
            if (this.N4 >= 0 || longValue3 != a()) {
                return;
            }
            f4();
            W();
            my8 my8Var3 = this.d;
            if (my8Var3 != null) {
                my8Var3.f();
                return;
            }
            return;
        }
        if (i == rt7.J3) {
            if (((Long) objArr[0]).longValue() != a() || s2()) {
                return;
            }
            if (this.N4 >= 0) {
                wx8 wx8Var5 = this.O;
                if (wx8Var5 != null) {
                    wx8Var5.S1(true);
                    return;
                }
                return;
            }
            f4();
            W();
            my8 my8Var4 = this.d;
            if (my8Var4 != null) {
                my8Var4.f();
            }
            pl.e3(new ha6(this, b2));
            return;
        }
        if (i == rt7.Z3) {
            if (((Long) objArr[0]).longValue() != a() || this.e1 <= 0) {
                return;
            }
            TLRPC.UserFull Y1 = getMessagesController().Y1(this.e1);
            if (Y1 != null) {
                this.w2 = Y1;
            }
            f4();
            W();
            pw8 pw8Var4 = this.a;
            if (pw8Var4 != null && pw8Var4.e0()) {
                this.a.post(new ha6(this, (byte) 21));
                return;
            }
            my8 my8Var5 = this.d;
            if (my8Var5 != null) {
                my8Var5.f();
                return;
            }
            return;
        }
        if (i != rt7.a4) {
            return;
        }
        long longValue4 = ((Long) objArr[0]).longValue();
        long longValue5 = ((Long) objArr[1]).longValue();
        TLRPC.Chat chat4 = this.F2;
        if (chat4 == null || chat4.id != longValue4) {
            return;
        }
        String str = (String) objArr[2];
        lm6 lm6Var = this.C1;
        if (lm6Var != null && (chatParticipant = (TLRPC.ChatParticipant) lm6Var.f(longValue5)) != null) {
            chatParticipant.setRank(longValue5, str);
        }
        TLRPC.ChannelParticipant channelParticipant = this.H2;
        if (channelParticipant != null && channelParticipant.user_id == longValue5) {
            channelParticipant.rank = str;
        }
        while (true) {
            ArrayList arrayList2 = this.U4;
            if (i3 >= arrayList2.size()) {
                pl.X3(this.a);
                return;
            } else {
                ((TLRPC.ChatParticipant) arrayList2.get(i3)).setRank(longValue5, str);
                i3++;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void dismissCurrentDialog() {
        bs5 bs5Var = this.r0;
        if (bs5Var == null || !bs5Var.f(this.visibleDialog)) {
            super.dismissCurrentDialog();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean dismissDialogOnPause(Dialog dialog) {
        bs5 bs5Var = this.r0;
        return (bs5Var == null || dialog != bs5Var.c) && super.dismissDialogOnPause(dialog);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override // roa
    public final td9 e() {
        return this.a;
    }

    public final int e2() {
        return X1() == 0 ? pl.M(168.0f) : pl.M(152.0f);
    }

    public final void e3(int i, TLRPC.User user, TLRPC.ChatParticipant chatParticipant, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z) {
        boolean[] zArr = new boolean[1];
        ix8 ix8Var = new ix8(this, user.id, this.f1, tL_chatAdminRights, this.F2.default_banned_rights, tL_chatBannedRights, str, i, zArr, user);
        ix8Var.Y0 = new jx8(this, i, chatParticipant, z, zArr);
        presentFragment(ix8Var);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(50:(1:285)(1:87)|88|(1:91)|(1:283)(1:97)|98|(2:100|(2:102|(1:104))(2:223|(1:230)(1:229)))(2:231|(1:233)(2:234|(1:282)(2:240|(1:242)(2:243|(2:245|(1:247)(1:248))(40:249|(1:251)(1:281)|252|(1:280)(1:266)|267|(2:269|(4:271|(1:279)(1:275)|276|(1:278)))|106|(1:222)(1:110)|111|112|113|(1:115)|116|(1:118)|119|(3:121|(1:123)|124)(1:219)|125|(1:127)(1:218)|128|(2:130|(1:132))(1:217)|133|(3:213|(1:215)|216)(2:137|(1:139)(1:212))|140|(2:208|(1:210)(1:211))(1:144)|(1:207)(1:150)|151|(1:206)|154|(2:156|(1:158))|159|(2:161|(1:163))|164|(3:166|(2:168|(1:194)(1:174))(1:195)|175)(4:196|(1:205)(1:202)|203|204)|176|(1:178)|179|(1:193)(1:185)|186|(1:188)|189)))))|105|106|(1:108)|222|111|112|113|(0)|116|(0)|119|(0)(0)|125|(0)(0)|128|(0)(0)|133|(1:135)|213|(0)|216|140|(1:142)|208|(0)(0)|(1:146)|207|151|(0)|206|154|(0)|159|(0)|164|(0)(0)|176|(0)|179|(2:181|183)|193|186|(0)|189) */
    /* JADX WARN: Code restructure failed: missing block: B:334:0x065c, code lost:
    
        if (r33.v2.can_view_participants != false) goto L336;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0401  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0455  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0499  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x04bb A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:156:0x04c6  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x04e2  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0510  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0588  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0597  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x05b0  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0542  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0480  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0490  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x042b  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x03f7  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x03cb  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x01cb A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:295:0x05b6  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x07fb  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0839  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x0872  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x08e3  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x0934  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x0951  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x0995  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x09ae  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x09c1  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x0aac  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x09cc  */
    /* JADX WARN: Removed duplicated region for block: B:435:0x0943  */
    /* JADX WARN: Removed duplicated region for block: B:439:0x0928  */
    /* JADX WARN: Removed duplicated region for block: B:443:0x08b6  */
    /* JADX WARN: Removed duplicated region for block: B:445:0x0855 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:452:0x083f  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01c8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e4(boolean z) {
        Object obj;
        boolean z2;
        String str;
        CharSequence G;
        TLRPC.ChatParticipants chatParticipants;
        boolean z3;
        CharSequence charSequence;
        boolean l;
        boolean z4;
        long f;
        long j;
        lr5 m;
        lr5 m2;
        lr5 C;
        View m3;
        TLRPC.Chat chat;
        lr5 lr5Var;
        int i;
        TLRPC.VideoSize videoSize;
        ykc ykcVar;
        TLRPC.User user;
        lr5 lr5Var2;
        lr5 lr5Var3;
        TLRPC.User user2;
        TLRPC.UserStatus userStatus;
        boolean z5;
        nsa nsaVar;
        yy8 yy8Var;
        Drawable drawable;
        boolean z6;
        boolean F2;
        boolean z7;
        boolean z8;
        l02 l02Var;
        String str2;
        TL_stars.Tl_starsRating tl_starsRating;
        TL_stars.Tl_starsRating tl_starsRating2;
        lr5 lr5Var4;
        rl3 rl3Var;
        jk3 jk3Var;
        if (this.Y == null || this.f == null || getParentActivity() == null) {
            return;
        }
        zo5 zo5Var = this.parentLayout;
        if (zo5Var == null || zo5Var.getFragmentStack().size() < 2) {
            obj = null;
        } else {
            Object obj2 = (org.telegram.ui.ActionBar.e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2);
            obj = obj2 instanceof l02 ? obj2 : null;
            if (obj2 instanceof qn6) {
                obj2 = ((qn6) obj2).N;
            }
            if ((obj2 instanceof rl3) && (jk3Var = (rl3Var = (rl3) obj2).H3) != null) {
                qk3 qk3Var = jk3Var.a;
                if (xq8.A(qk3Var)) {
                    this.l5 = rl3Var;
                    obj = qk3Var;
                }
            }
        }
        if (obj instanceof bw1) {
            bw1 bw1Var = (bw1) obj;
            if (bw1Var.p1 != null && bw1Var.g4 == 8) {
                z2 = true;
                this.v5 = false;
                this.w5 = false;
                str = "";
                if (this.e1 == 0) {
                    TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e1));
                    if (X1 == null) {
                        return;
                    }
                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                    boolean z9 = userProfilePhoto != null && userProfilePhoto.personal;
                    TLRPC.FileLocation fileLocation = userProfilePhoto != null ? userProfilePhoto.photo_big : null;
                    this.q0.q(X1);
                    boolean z10 = z9;
                    TLRPC.EmojiStatus emojiStatus = getMessagesController().L2(X1.id) ? null : X1.emoji_status;
                    ah7 ah7Var = this.n6;
                    ah7 a = ah7.a(emojiStatus);
                    this.n6 = a;
                    if (a == null) {
                        int n = bjc.n(X1);
                        bh7 bh7Var = kh7.s1(this.currentAccount).I3;
                        a = bh7Var == null ? null : bh7Var.d(n);
                        this.n6 = a;
                    }
                    if (ah7Var != a) {
                        m4();
                    }
                    az8 az8Var = this.d1;
                    if (az8Var != null) {
                        boolean z11 = emojiStatus instanceof TLRPC.TL_emojiStatusCollectible;
                        az8Var.b(z11 ? ((TLRPC.TL_emojiStatusCollectible) emojiStatus).pattern_document_id : bjc.m(X1), z11);
                    }
                    p2b p2bVar = this.T;
                    if (p2bVar != null) {
                        p2bVar.b.a(this.n6);
                        p2bVar.invalidate();
                    }
                    s3(emojiStatus instanceof TLRPC.TL_emojiStatusCollectible ? emojiStatus : null);
                    lr5 m4 = lr5.m(nic.t0, 0, X1);
                    lr5 m5 = lr5.m(nic.t0, 1, X1);
                    lr5 m6 = lr5.m(nic.t0, 4, X1);
                    TLRPC.UserFull userFull = this.w2;
                    if (userFull != null) {
                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                        videoSize = ze4.T((userProfilePhoto2 == null || !userProfilePhoto2.personal) ? userFull.profile_photo : userFull.personal_photo);
                        if (videoSize != null) {
                            ykcVar = new ykc(videoSize, X1.premium, 2);
                            lr5 C2 = this.o0.C(m5, m4);
                            if (this.J2 == null) {
                                this.o0.H(ykcVar, m4, m5, z);
                            }
                            if (this.K2 == null) {
                                if (videoSize != null) {
                                    this.f0.setImageDrawable(ykcVar);
                                } else {
                                    if (m6 == null || X1.photo.personal) {
                                        user = X1;
                                        lr5Var3 = m5;
                                        yw8 yw8Var = this.f0;
                                        yw8Var.a.Y(C2, "g", m4, "100_100", lr5Var3, "50_50", this.q0, 0L, null, user, 1);
                                        lr5Var2 = m4;
                                        yw8Var.f();
                                    } else {
                                        this.f0.getImageReceiver().z1 = true;
                                        yw8 yw8Var2 = this.f0;
                                        user = X1;
                                        lr5Var3 = m5;
                                        yw8Var2.a.Y(m6, "avatar", m4, "50_50", lr5Var3, "50_50", this.q0, 0L, null, user, 1);
                                        yw8Var2.f();
                                        lr5Var2 = m4;
                                    }
                                    int i2 = this.P2;
                                    if (lr5Var3 == null ? i2 == -1 : i2 != -1) {
                                        Z3(false, false);
                                        O2(true);
                                    }
                                    if (lr5Var2 != null || ((lr5Var4 = this.C0) != null && lr5Var2.s == lr5Var4.s)) {
                                        user2 = user;
                                    } else {
                                        this.C0 = lr5Var2;
                                        TLRPC.User user3 = user;
                                        getFileLoader().X(lr5Var2, user3, null, 0, 1);
                                        user2 = user3;
                                    }
                                    CharSequence r = bjc.r(user2);
                                    if (user2.id != getUserConfig().e()) {
                                        long j2 = user2.id;
                                        if (j2 == 489000) {
                                            str = ag6.M0(2131743212, null);
                                        } else if (j2 == 333000 || j2 == 777000 || j2 == 42777) {
                                            str = ag6.M0(2131745233, null);
                                        } else if (kh7.K2(user2)) {
                                            str = ag6.M0(2131743919, null);
                                        } else if (this.s2) {
                                            int i3 = user2.bot_active_users;
                                            str = i3 != 0 ? ag6.H(',', "BotUsers", i3) : bjc.e(user2);
                                        } else {
                                            boolean[] zArr = this.K0;
                                            zArr[0] = false;
                                            str = ag6.d0(this.currentAccount, user2, zArr, z10 ? new boolean[1] : null);
                                            boolean z12 = (zArr[0] || getUserConfig().p() || (userStatus = user2.status) == null || (!(userStatus instanceof TLRPC.TL_userStatusRecently) && !(userStatus instanceof TLRPC.TL_userStatusLastMonth) && !(userStatus instanceof TLRPC.TL_userStatusLastWeek)) || !userStatus.by_me) ? false : true;
                                            ax8 ax8Var = this.r;
                                            z5 = z12;
                                            if (ax8Var != null) {
                                                z5 = z12;
                                                if (!this.X5) {
                                                    int i4 = (zArr[0] && this.n6 == null) ? lvb.si : lvb.B8;
                                                    ax8Var.setTag(Integer.valueOf(i4));
                                                    z5 = z12;
                                                    if (!this.q2) {
                                                        this.r.setTextColor(A1(lvb.v0(i4, this.A0), Boolean.valueOf(zArr[0])));
                                                        z5 = z12;
                                                    }
                                                }
                                            }
                                            TLRPC.UserProfilePhoto userProfilePhoto3 = user2.photo;
                                            this.w5 = userProfilePhoto3 == null && userProfilePhoto3.personal;
                                            r = ux3.m(r, this.f.getPaint().getFontMetricsInt(), false, null, 0);
                                            if (z2) {
                                                this.f0.setAnimateFromImageReceiver(((bw1) obj).p1.getAvatarImageView().getImageReceiver());
                                            }
                                            this.f.l(r, false);
                                            nsaVar = this.simpleActionBar;
                                            if (nsaVar != null) {
                                                nsaVar.setTitle(r);
                                            }
                                            this.r.setDrawablePadding(pl.M(9.0f));
                                            this.r.setRightDrawableInside(true);
                                            ax8 ax8Var2 = this.r;
                                            if (z5) {
                                                yy8Var = null;
                                            } else {
                                                if (this.G6 == null) {
                                                    yy8 yy8Var2 = new yy8(ag6.M0(2131744488, null));
                                                    this.G6 = yy8Var2;
                                                    yy8Var2.setAlpha((int) (Math.min(1.0f, this.Q1 / d2()) * 255.0f));
                                                    this.G6.a(mo2.f(this.l2, lvb.p1(0.5f, lvb.a(0.18f, -0.1f, this.c1)), 603979775));
                                                }
                                                yy8Var = this.G6;
                                            }
                                            ax8Var2.i(yy8Var);
                                            this.r.setRightDrawableOnClick(!z5 ? new wv8(this, (byte) 5) : null);
                                            if (this.E2 == null) {
                                                drawable = this.x;
                                                if (drawable == null) {
                                                    drawable = lvb.l4.getConstantState().newDrawable().mutate();
                                                    this.x = drawable;
                                                }
                                            } else {
                                                drawable = null;
                                            }
                                            this.f.setRightDrawableOutside(false);
                                            z6 = user2.scam;
                                            if (!z6 || user2.fake) {
                                                ot1 ot1Var = this.f;
                                                int i5 = !z6 ? 1 : 0;
                                                if (this.L == null) {
                                                    p0a p0aVar = new p0a(i5);
                                                    this.L = p0aVar;
                                                    p0aVar.b(lvb.v0(lvb.h8, this.A0));
                                                }
                                                ot1Var.j(this.L);
                                                this.n = ag6.M0(2131745534, null);
                                            } else {
                                                boolean z13 = user2.verified;
                                                ot1 ot1Var2 = this.f;
                                                if (z13) {
                                                    ot1Var2.j(n2());
                                                    this.n = ag6.M0(2131754734, null);
                                                } else {
                                                    ot1Var2.j(null);
                                                    this.n = null;
                                                }
                                            }
                                            if (!kh7.K2(user2) || uh3.f(emojiStatus) == 0) {
                                                getMessagesController().getClass();
                                                F2 = kh7.F2(user2);
                                                ot1 ot1Var3 = this.f;
                                                if (F2) {
                                                    ot1Var3.i(null);
                                                    this.h = null;
                                                    z7 = false;
                                                    z8 = false;
                                                } else {
                                                    ot1Var3.i(b2(null, true));
                                                    this.h = ag6.M0(2131754797, null);
                                                    z7 = true;
                                                    z8 = false;
                                                }
                                            } else {
                                                this.f.i(b2(emojiStatus, true));
                                                this.h = ag6.M0(2131754797, null);
                                                z8 = true;
                                                z7 = false;
                                            }
                                            if (drawable == null || this.E2 != null || user2.bot_verification_icon == 0) {
                                                this.f.setLeftDrawableOutside(false);
                                            } else {
                                                this.f.setLeftDrawableOutside(true);
                                                drawable = Z1(user2.bot_verification_icon);
                                            }
                                            this.f.setLeftDrawable(drawable);
                                            if (!z8 || z7) {
                                                this.f.setRightDrawableOutside(true);
                                            }
                                            if (user2.self) {
                                                getMessagesController().getClass();
                                                if (kh7.F2(user2)) {
                                                    this.f.setRightDrawableOnClick(new wv8(this, (byte) 6));
                                                }
                                            }
                                            if (!user2.self) {
                                                getMessagesController().getClass();
                                                if (kh7.F2(user2)) {
                                                    ot1 ot1Var4 = this.f;
                                                    TLRPC.User user4 = user2;
                                                    user2 = user4;
                                                    ot1Var4.setRightDrawableOnClick(new kg((Object) this, (Object) emojiStatus, (Object) user4, (Object) ot1Var4, (byte) 15));
                                                }
                                            }
                                            if (this.e1 != nic.h(this.currentAccount).n) {
                                                if (this.v5) {
                                                    TLRPC.UserFull userFull2 = this.w2;
                                                    if (userFull2 == null || (tl_starsRating = userFull2.stars_rating) == null || tl_starsRating.stars >= 0) {
                                                        str2 = null;
                                                        str = ag6.M0(2131747500, null);
                                                    } else {
                                                        str2 = null;
                                                        str = ag6.M0(2131744771, null).toLowerCase(Locale.ROOT);
                                                    }
                                                } else {
                                                    str2 = null;
                                                }
                                                this.A6 = ag6.M0(2131750799, str2);
                                            } else {
                                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                                                spannableStringBuilder.append((CharSequence) " d ");
                                                TLRPC.UserProfilePhoto userProfilePhoto4 = user2.photo;
                                                spannableStringBuilder.append((CharSequence) ag6.M0((userProfilePhoto4 != null && userProfilePhoto4.personal && userProfilePhoto4.has_video) ? 2131751644 : 2131751645, null));
                                                spannableStringBuilder.setSpan(new qr3(), str.length() + 1, str.length() + 2, 0);
                                                this.A6 = spannableStringBuilder;
                                            }
                                            this.z6 = str;
                                            d4();
                                            l02Var = this.m5;
                                            if (l02Var != null) {
                                                l02Var.s();
                                            }
                                            this.f0.getImageReceiver().v0(PhotoViewer.S0(fileLocation) && (getLastStoryViewer() == null || getLastStoryViewer().t0.a != this.f0), this.v0 != null);
                                        }
                                    } else if (bjc.s(this.w2)) {
                                        this.v5 = true;
                                        TLRPC.PhotoSize x = ze4.x(this.w2.fallback_photo.sizes, 1000, false, null, false);
                                        if (x != null) {
                                            this.x5.c0(lr5.i(x, this.w2.fallback_photo), "50_50", null, 0L, null, nic.h(this.currentAccount).f(), 0);
                                        }
                                    } else {
                                        TLRPC.UserFull userFull3 = this.w2;
                                        str = (userFull3 == null || (tl_starsRating2 = userFull3.stars_rating) == null || tl_starsRating2.stars >= 0) ? ag6.M0(2131747500, null) : ag6.M0(2131744771, null).toLowerCase(Locale.ROOT);
                                    }
                                    z5 = false;
                                    TLRPC.UserProfilePhoto userProfilePhoto32 = user2.photo;
                                    this.w5 = userProfilePhoto32 == null && userProfilePhoto32.personal;
                                    r = ux3.m(r, this.f.getPaint().getFontMetricsInt(), false, null, 0);
                                    if (z2) {
                                    }
                                    this.f.l(r, false);
                                    nsaVar = this.simpleActionBar;
                                    if (nsaVar != null) {
                                    }
                                    this.r.setDrawablePadding(pl.M(9.0f));
                                    this.r.setRightDrawableInside(true);
                                    ax8 ax8Var22 = this.r;
                                    if (z5) {
                                    }
                                    ax8Var22.i(yy8Var);
                                    this.r.setRightDrawableOnClick(!z5 ? new wv8(this, (byte) 5) : null);
                                    if (this.E2 == null) {
                                    }
                                    this.f.setRightDrawableOutside(false);
                                    z6 = user2.scam;
                                    if (z6) {
                                    }
                                    ot1 ot1Var5 = this.f;
                                    int i52 = !z6 ? 1 : 0;
                                    if (this.L == null) {
                                    }
                                    ot1Var5.j(this.L);
                                    this.n = ag6.M0(2131745534, null);
                                    if (kh7.K2(user2)) {
                                    }
                                    getMessagesController().getClass();
                                    F2 = kh7.F2(user2);
                                    ot1 ot1Var32 = this.f;
                                    if (F2) {
                                    }
                                    if (drawable == null) {
                                    }
                                    this.f.setLeftDrawableOutside(false);
                                    this.f.setLeftDrawable(drawable);
                                    if (!z8) {
                                    }
                                    this.f.setRightDrawableOutside(true);
                                    if (user2.self) {
                                    }
                                    if (!user2.self) {
                                    }
                                    if (this.e1 != nic.h(this.currentAccount).n) {
                                    }
                                    this.z6 = str;
                                    d4();
                                    l02Var = this.m5;
                                    if (l02Var != null) {
                                    }
                                    this.f0.getImageReceiver().v0(PhotoViewer.S0(fileLocation) && (getLastStoryViewer() == null || getLastStoryViewer().t0.a != this.f0), this.v0 != null);
                                }
                            }
                            user = X1;
                            lr5Var2 = m4;
                            lr5Var3 = m5;
                            int i22 = this.P2;
                            if (lr5Var3 == null) {
                                Z3(false, false);
                                O2(true);
                                if (lr5Var2 != null) {
                                }
                                user2 = user;
                                CharSequence r2 = bjc.r(user2);
                                if (user2.id != getUserConfig().e()) {
                                }
                                z5 = false;
                                TLRPC.UserProfilePhoto userProfilePhoto322 = user2.photo;
                                this.w5 = userProfilePhoto322 == null && userProfilePhoto322.personal;
                                r2 = ux3.m(r2, this.f.getPaint().getFontMetricsInt(), false, null, 0);
                                if (z2) {
                                }
                                this.f.l(r2, false);
                                nsaVar = this.simpleActionBar;
                                if (nsaVar != null) {
                                }
                                this.r.setDrawablePadding(pl.M(9.0f));
                                this.r.setRightDrawableInside(true);
                                ax8 ax8Var222 = this.r;
                                if (z5) {
                                }
                                ax8Var222.i(yy8Var);
                                this.r.setRightDrawableOnClick(!z5 ? new wv8(this, (byte) 5) : null);
                                if (this.E2 == null) {
                                }
                                this.f.setRightDrawableOutside(false);
                                z6 = user2.scam;
                                if (z6) {
                                }
                                ot1 ot1Var52 = this.f;
                                int i522 = !z6 ? 1 : 0;
                                if (this.L == null) {
                                }
                                ot1Var52.j(this.L);
                                this.n = ag6.M0(2131745534, null);
                                if (kh7.K2(user2)) {
                                }
                                getMessagesController().getClass();
                                F2 = kh7.F2(user2);
                                ot1 ot1Var322 = this.f;
                                if (F2) {
                                }
                                if (drawable == null) {
                                }
                                this.f.setLeftDrawableOutside(false);
                                this.f.setLeftDrawable(drawable);
                                if (!z8) {
                                }
                                this.f.setRightDrawableOutside(true);
                                if (user2.self) {
                                }
                                if (!user2.self) {
                                }
                                if (this.e1 != nic.h(this.currentAccount).n) {
                                }
                                this.z6 = str;
                                d4();
                                l02Var = this.m5;
                                if (l02Var != null) {
                                }
                                this.f0.getImageReceiver().v0(PhotoViewer.S0(fileLocation) && (getLastStoryViewer() == null || getLastStoryViewer().t0.a != this.f0), this.v0 != null);
                            } else {
                                Z3(false, false);
                                O2(true);
                                if (lr5Var2 != null) {
                                }
                                user2 = user;
                                CharSequence r22 = bjc.r(user2);
                                if (user2.id != getUserConfig().e()) {
                                }
                                z5 = false;
                                TLRPC.UserProfilePhoto userProfilePhoto3222 = user2.photo;
                                this.w5 = userProfilePhoto3222 == null && userProfilePhoto3222.personal;
                                r22 = ux3.m(r22, this.f.getPaint().getFontMetricsInt(), false, null, 0);
                                if (z2) {
                                }
                                this.f.l(r22, false);
                                nsaVar = this.simpleActionBar;
                                if (nsaVar != null) {
                                }
                                this.r.setDrawablePadding(pl.M(9.0f));
                                this.r.setRightDrawableInside(true);
                                ax8 ax8Var2222 = this.r;
                                if (z5) {
                                }
                                ax8Var2222.i(yy8Var);
                                this.r.setRightDrawableOnClick(!z5 ? new wv8(this, (byte) 5) : null);
                                if (this.E2 == null) {
                                }
                                this.f.setRightDrawableOutside(false);
                                z6 = user2.scam;
                                if (z6) {
                                }
                                ot1 ot1Var522 = this.f;
                                int i5222 = !z6 ? 1 : 0;
                                if (this.L == null) {
                                }
                                ot1Var522.j(this.L);
                                this.n = ag6.M0(2131745534, null);
                                if (kh7.K2(user2)) {
                                }
                                getMessagesController().getClass();
                                F2 = kh7.F2(user2);
                                ot1 ot1Var3222 = this.f;
                                if (F2) {
                                }
                                if (drawable == null) {
                                }
                                this.f.setLeftDrawableOutside(false);
                                this.f.setLeftDrawable(drawable);
                                if (!z8) {
                                }
                                this.f.setRightDrawableOutside(true);
                                if (user2.self) {
                                }
                                if (!user2.self) {
                                }
                                if (this.e1 != nic.h(this.currentAccount).n) {
                                }
                                this.z6 = str;
                                d4();
                                l02Var = this.m5;
                                if (l02Var != null) {
                                }
                                this.f0.getImageReceiver().v0(PhotoViewer.S0(fileLocation) && (getLastStoryViewer() == null || getLastStoryViewer().t0.a != this.f0), this.v0 != null);
                            }
                        }
                    } else {
                        videoSize = null;
                    }
                    ykcVar = null;
                    lr5 C22 = this.o0.C(m5, m4);
                    if (this.J2 == null) {
                    }
                    if (this.K2 == null) {
                    }
                    user = X1;
                    lr5Var2 = m4;
                    lr5Var3 = m5;
                    int i222 = this.P2;
                    if (lr5Var3 == null) {
                    }
                } else if (this.f1 != 0) {
                    TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.f1));
                    if (M0 != null) {
                        this.F2 = M0;
                    } else {
                        M0 = this.F2;
                    }
                    g54 g54Var = this.Y1;
                    if (g54Var != null) {
                        g54Var.i();
                    }
                    ah7 ah7Var2 = this.n6;
                    ah7 a2 = ah7.a(M0.emoji_status);
                    this.n6 = a2;
                    if (a2 == null) {
                        int I = ne2.I(M0);
                        bh7 bh7Var2 = kh7.s1(this.currentAccount).I3;
                        a2 = bh7Var2 == null ? null : bh7Var2.d(I);
                        this.n6 = a2;
                    }
                    if (ah7Var2 != a2) {
                        m4();
                    }
                    az8 az8Var2 = this.d1;
                    if (az8Var2 != null) {
                        az8Var2.b(ne2.J(M0), M0.emoji_status instanceof TLRPC.TL_emojiStatusCollectible);
                    }
                    TLRPC.EmojiStatus emojiStatus2 = M0.emoji_status;
                    s3(emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible ? (TLRPC.TL_emojiStatusCollectible) emojiStatus2 : null);
                    TLRPC.TL_forumTopic f2 = this.q1 ? getMessagesController().j4.f(this.f1, this.g1) : null;
                    if (ne2.T(M0)) {
                        if (!this.q1) {
                            TLRPC.ChatFull chatFull = this.v2;
                            if (chatFull != null) {
                                TLRPC.Chat chat2 = this.F2;
                                if (!chat2.megagroup) {
                                    if (chatFull.participants_count != 0) {
                                        if (!ne2.N(chat2)) {
                                        }
                                    }
                                }
                            }
                            G = this.F2.megagroup ? ag6.M0(2131748522, null).toLowerCase() : ne2.t0(M0) ? ag6.M0(2131752280, null).toLowerCase() : ag6.M0(2131752291, null).toLowerCase();
                        }
                        if (this.q1) {
                            int i6 = f2 != null ? f2.totalMessagesCount - 1 : 0;
                            if (i6 > 0) {
                                ag6.G(i6, "messages", Integer.valueOf(i6));
                            } else {
                                ag6.a0("TopicProfileStatus", null, 2131743608, M0.title);
                            }
                            SpannableString spannableString = new SpannableString(">");
                            spannableString.setSpan(new no2(R.drawable.arrow_newchat, 0), 0, 1, 33);
                            G = new SpannableStringBuilder(M0.title).append(' ').append((CharSequence) spannableString);
                            z3 = true;
                            if (z2) {
                                bw1 bw1Var2 = (bw1) obj;
                                boolean z14 = bw1Var2.p1.getSubtitleTextView() instanceof gta;
                                rr1 rr1Var = bw1Var2.p1;
                                if (z14) {
                                    ((gta) rr1Var.getSubtitleTextView()).getText();
                                } else if (rr1Var.getSubtitleTextView() instanceof vn) {
                                    ((vn) bw1Var2.p1.getSubtitleTextView()).getText();
                                }
                                this.f0.setAnimateFromImageReceiver(bw1Var2.p1.getAvatarImageView().getImageReceiver());
                            }
                            if (!this.q1) {
                                charSequence = f2 != null ? f2.title : "";
                            } else if (ne2.p0(M0)) {
                                charSequence = ag6.M0(2131752176, null);
                            } else {
                                charSequence = M0.title;
                                if (charSequence == null) {
                                    charSequence = null;
                                }
                            }
                            if (charSequence == null) {
                                try {
                                    charSequence = ux3.m(charSequence, this.f.getPaint().getFontMetricsInt(), false, null, 0);
                                } catch (Exception unused) {
                                }
                                l = this.f.l(charSequence, false);
                                nsa nsaVar2 = this.simpleActionBar;
                                if (nsaVar2 != null) {
                                    nsaVar2.setTitle(charSequence);
                                }
                            } else {
                                l = false;
                            }
                            this.f.setLeftDrawableOutside(false);
                            this.f.setLeftDrawable((Drawable) null);
                            this.f.setRightDrawableOutside(false);
                            this.f.setRightDrawableOnClick(null);
                            this.n = null;
                            z4 = M0.scam;
                            if (!z4 || M0.fake) {
                                ot1 ot1Var6 = this.f;
                                int i7 = !z4 ? 1 : 0;
                                if (this.L == null) {
                                    p0a p0aVar2 = new p0a(i7);
                                    this.L = p0aVar2;
                                    p0aVar2.b(lvb.v0(lvb.h8, this.A0));
                                }
                                ot1Var6.j(this.L);
                                this.h = ag6.M0(2131745534, null);
                            } else {
                                boolean z15 = M0.verified;
                                ot1 ot1Var7 = this.f;
                                if (z15) {
                                    ot1Var7.j(n2());
                                    this.h = ag6.M0(2131754734, null);
                                } else {
                                    ot1Var7.j(null);
                                    this.h = null;
                                }
                            }
                            f = uh3.f(M0.emoji_status);
                            ot1 ot1Var8 = this.f;
                            if (f == 0) {
                                ot1Var8.i(b2(M0.emoji_status, false));
                                this.f.setRightDrawableOutside(true);
                                this.h = null;
                                if (ne2.w(1, M0)) {
                                    this.f.setRightDrawableOnClick(new wv8(this, (byte) 7));
                                    if (this.S) {
                                        this.S = true;
                                        getMediaDataController().a1();
                                    }
                                } else {
                                    TLRPC.EmojiStatus emojiStatus3 = M0.emoji_status;
                                    if (emojiStatus3 instanceof TLRPC.TL_emojiStatusCollectible) {
                                        this.f.setRightDrawableOnClick(new gw8(this, ((TLRPC.TL_emojiStatusCollectible) emojiStatus3).slug, r9 ? (byte) 1 : (byte) 0));
                                    }
                                }
                            } else {
                                ot1Var8.i(null);
                            }
                            j = M0.bot_verification_icon;
                            ot1 ot1Var9 = this.f;
                            if (j == 0) {
                                ot1Var9.setLeftDrawableOutside(true);
                                this.f.setLeftDrawable(Z1(M0.bot_verification_icon));
                            } else {
                                ot1Var9.setLeftDrawable((Drawable) null);
                            }
                            if (ne2.d0(this.currentAccount, this.i1)) {
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                spannableStringBuilder2.append((CharSequence) "* ");
                                spannableStringBuilder2.setSpan(new no2(R.drawable.mini_ephemeral_hidden_16, 0), 0, 1, 33);
                                spannableStringBuilder2.append((CharSequence) ag6.M0(2131751883, null));
                                spannableStringBuilder2.append((CharSequence) " * ");
                                int length = spannableStringBuilder2.length();
                                spannableStringBuilder2.setSpan(new qr3(), length - 2, length - 1, 33);
                                spannableStringBuilder2.append(G);
                                G = spannableStringBuilder2;
                            }
                            this.z6 = G;
                            this.A6 = null;
                            d4();
                            if (this.q1) {
                                ax8 ax8Var3 = this.r;
                                if (z3) {
                                    ax8Var3.setOnClickListener(new wv8(this, (byte) 8));
                                } else {
                                    ax8Var3.setOnClickListener(null);
                                    this.r.setClickable(false);
                                }
                            }
                            if (l) {
                                O2(true);
                            }
                            TLRPC.ChatPhoto chatPhoto = M0.photo;
                            TLRPC.FileLocation fileLocation2 = (chatPhoto != null || this.q1) ? null : chatPhoto.photo_big;
                            if (!this.q1) {
                                tr4.q(this.f0, f2, true, true, this.A0);
                                m2 = null;
                                C = null;
                                m = null;
                            } else if (ne2.p0(this.F2)) {
                                TLRPC.Chat u1 = getMessagesController().u1(this.F2.id);
                                this.q0.p(u1);
                                m = lr5.m(this.currentAccount, 0, u1);
                                m2 = lr5.m(this.currentAccount, 1, u1);
                                C = this.o0.C(m2, m);
                            } else {
                                this.q0.p(M0);
                                m = lr5.m(this.currentAccount, 0, M0);
                                m2 = lr5.m(this.currentAccount, 1, M0);
                                zw8 zw8Var = this.o0;
                                C = zw8Var != null ? zw8Var.C(m2, m) : null;
                            }
                            boolean H = this.o0.H(null, m, m2, z);
                            if ((m != null || H) && this.q2 && (m3 = this.c.m(0)) != null) {
                                this.a.A0(0, m3.getTop() - d2(), j63.h);
                            }
                            String str3 = (C == null && C.p == 2) ? "g" : null;
                            if (this.K2 == null || this.q1) {
                                chat = M0;
                            } else {
                                TLRPC.Chat chat3 = M0;
                                this.f0.k(C, str3, m2, "50_50", this.q0, chat3);
                                chat = chat3;
                            }
                            if (m != null && ((lr5Var = this.C0) == null || m.s != lr5Var.s)) {
                                this.C0 = m;
                                getFileLoader().X(m, chat, null, 0, 1);
                            }
                            this.f0.getImageReceiver().v0(PhotoViewer.S0(fileLocation2) && (getLastStoryViewer() == null || getLastStoryViewer().t0.a != this.f0), this.v0 != null);
                        } else if (!this.F2.megagroup) {
                            ag6.S(new int[1], this.v2.participants_count);
                            boolean z16 = this.F2.megagroup;
                            TLRPC.ChatFull chatFull2 = this.v2;
                            if (z16) {
                                ag6.G(chatFull2.participants_count, "Members", new Object[0]);
                                G = ag6.H(',', "Members", this.v2.participants_count);
                            } else {
                                ag6.G(chatFull2.participants_count, "Subscribers", new Object[0]);
                                G = ag6.H(',', "Subscribers", this.v2.participants_count);
                            }
                        } else if (this.C2 <= 1 || (i = this.v2.participants_count) == 0) {
                            int i8 = this.v2.participants_count;
                            if (i8 == 0) {
                                G = M0.has_geo ? ag6.M0(2131748385, null).toLowerCase() : ne2.t0(M0) ? ag6.M0(2131748381, null).toLowerCase() : ag6.M0(2131748384, null).toLowerCase();
                            } else {
                                ag6.G(i8, "Members", new Object[0]);
                                G = ag6.H(',', "Members", this.v2.participants_count);
                            }
                        } else {
                            ag6.G(i, "Members", new Object[0]);
                            ag6.G(Math.min(this.C2, this.v2.participants_count), "OnlineCount", new Object[0]);
                            G = wx6.o(ag6.H(',', "Members", this.v2.participants_count), ", ", ag6.H(',', "OnlineCount", Math.min(this.C2, this.v2.participants_count)));
                        }
                    } else if (ne2.k0(M0)) {
                        G = ag6.M0(2131742328, null);
                    } else if (ne2.l0(M0)) {
                        G = ag6.M0(2131742334, null);
                    } else {
                        int i9 = M0.participants_count;
                        TLRPC.ChatFull chatFull3 = this.v2;
                        if (chatFull3 != null && (chatParticipants = chatFull3.participants) != null) {
                            i9 = chatParticipants.participants.size();
                        }
                        G = (i9 == 0 || this.C2 <= 1) ? ag6.G(i9, "Members", new Object[0]) : wx6.o(ag6.G(i9, "Members", new Object[0]), ", ", ag6.G(this.C2, "OnlineCount", new Object[0]));
                    }
                    z3 = false;
                    if (z2) {
                    }
                    if (!this.q1) {
                    }
                    if (charSequence == null) {
                    }
                    this.f.setLeftDrawableOutside(false);
                    this.f.setLeftDrawable((Drawable) null);
                    this.f.setRightDrawableOutside(false);
                    this.f.setRightDrawableOnClick(null);
                    this.n = null;
                    z4 = M0.scam;
                    if (z4) {
                    }
                    ot1 ot1Var62 = this.f;
                    int i72 = !z4 ? 1 : 0;
                    if (this.L == null) {
                    }
                    ot1Var62.j(this.L);
                    this.h = ag6.M0(2131745534, null);
                    f = uh3.f(M0.emoji_status);
                    ot1 ot1Var82 = this.f;
                    if (f == 0) {
                    }
                    j = M0.bot_verification_icon;
                    ot1 ot1Var92 = this.f;
                    if (j == 0) {
                    }
                    if (ne2.d0(this.currentAccount, this.i1)) {
                    }
                    this.z6 = G;
                    this.A6 = null;
                    d4();
                    if (this.q1) {
                    }
                    if (l) {
                    }
                    TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                    if (chatPhoto2 != null) {
                    }
                    if (!this.q1) {
                    }
                    boolean H2 = this.o0.H(null, m, m2, z);
                    if (m != null) {
                    }
                    this.a.A0(0, m3.getTop() - d2(), j63.h);
                    if (C == null) {
                    }
                    if (this.K2 == null) {
                    }
                    chat = M0;
                    if (m != null) {
                        this.C0 = m;
                        getFileLoader().X(m, chat, null, 0, 1);
                    }
                    this.f0.getImageReceiver().v0(PhotoViewer.S0(fileLocation2) && (getLastStoryViewer() == null || getLastStoryViewer().t0.a != this.f0), this.v0 != null);
                }
                O2(true);
            }
        }
        z2 = false;
        this.v5 = false;
        this.w5 = false;
        str = "";
        if (this.e1 == 0) {
        }
        O2(true);
    }

    @Override // roa
    public final TLRPC.Chat f() {
        return this.F2;
    }

    public final float f2() {
        return Math.max(this.G5, this.W5);
    }

    public final void f3(String str, q1 q1Var) {
        if (str.startsWith("@")) {
            getMessagesController().I3(str.substring(1), this, 0, q1Var);
            return;
        }
        if (str.startsWith("#") || str.startsWith("$")) {
            rl3 rl3Var = new rl3(null);
            rl3Var.p2 = str;
            presentFragment(rl3Var);
        } else {
            if (!str.startsWith("/") || this.parentLayout.getFragmentStack().size() <= 1) {
                return;
            }
            org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2);
            if (eVar instanceof bw1) {
                finishFragment();
                ((bw1) eVar).a0.K1(null, str, false, false);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x0202, code lost:
    
        if ((r4 instanceof org.telegram.tgnet.TLRPC.TL_fileLocationToBeDeprecated) == false) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0b4e, code lost:
    
        if ((d2() + (r2 + r3)) < r18.a.getMeasuredHeight()) goto L670;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0175, code lost:
    
        if (r10.b.isEmpty() == false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0195, code lost:
    
        r9 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0193, code lost:
    
        if (r10.b.isEmpty() == false) goto L68;
     */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0b17  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0b23  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0b3a  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0b42  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0b56  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0b5f  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0b67  */
    /* JADX WARN: Removed duplicated region for block: B:185:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0b35  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x0548  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0550  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x0559  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x069f  */
    /* JADX WARN: Removed duplicated region for block: B:430:0x06e2  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:553:0x091f  */
    /* JADX WARN: Removed duplicated region for block: B:601:0x0b09  */
    /* JADX WARN: Removed duplicated region for block: B:629:0x0a4b  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x019f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f4() {
        boolean z;
        TLRPC.ChatFull chatFull;
        TLRPC.ChatParticipants chatParticipants;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        TLRPC.ChatFull chatFull2;
        TLRPC.ChatFull chatFull3;
        TLRPC.ChatParticipants chatParticipants2;
        ArrayList<TLRPC.ChatParticipant> arrayList;
        TLRPC.ChatFull chatFull4;
        int i;
        pw8 pw8Var;
        rv8 rv8Var;
        l19 l19Var;
        int i2;
        long j;
        boolean z2;
        TLRPC.UserFull userFull;
        boolean z3;
        TLRPC.UserFull userFull2;
        TL_payments.starRefProgram starrefprogram;
        lz8 lz8Var;
        TLRPC.UserFull userFull3;
        TLRPC.ChatFull chatFull5;
        TLRPC.UserFull userFull4;
        TLRPC.ChatFull chatFull6;
        TLRPC.UserFull userFull5;
        TL_bots.BotInfo botInfo;
        TLRPC.UserFull userFull6;
        TLRPC.UserFull userFull7;
        b4(false);
        int i3 = this.O2;
        this.O2 = 0;
        this.P2 = -1;
        this.Q2 = -1;
        this.T2 = -1;
        this.U2 = -1;
        this.V2 = -1;
        this.W2 = -1;
        this.X2 = -1;
        this.R2 = -1;
        this.S2 = -1;
        this.Y2 = -1;
        this.b3 = -1;
        this.c3 = -1;
        this.Z2 = -1;
        this.a3 = -1;
        this.d3 = -1;
        this.e3 = -1;
        this.f3 = -1;
        this.g3 = -1;
        this.h3 = -1;
        this.f4 = -1;
        this.g4 = -1;
        this.h4 = -1;
        this.i4 = -1;
        this.j4 = -1;
        this.k4 = -1;
        this.i3 = -1;
        this.j3 = -1;
        this.k3 = -1;
        this.l3 = -1;
        this.m3 = -1;
        this.n3 = -1;
        this.o3 = -1;
        this.p3 = -1;
        this.q3 = -1;
        this.r3 = -1;
        this.s3 = -1;
        this.t3 = -1;
        this.u3 = -1;
        this.v3 = -1;
        this.w3 = -1;
        this.x3 = -1;
        this.y3 = -1;
        this.z3 = -1;
        this.A3 = -1;
        this.l4 = -1;
        this.q4 = -1;
        this.botPermissionBiometry = -1;
        this.botPermissionEmojiStatus = -1;
        this.botPermissionLocation = -1;
        this.s4 = -1;
        this.m4 = -1;
        this.n4 = -1;
        this.o4 = -1;
        this.p4 = -1;
        this.V3 = -1;
        this.W3 = -1;
        this.Y3 = -1;
        this.X3 = -1;
        this.a4 = -1;
        this.B3 = -1;
        this.C3 = -1;
        this.E3 = -1;
        this.F3 = -1;
        this.G3 = -1;
        this.H3 = -1;
        this.I3 = -1;
        this.K3 = -1;
        this.J3 = -1;
        this.L3 = -1;
        this.M3 = -1;
        this.t4 = -1;
        this.u4 = -1;
        this.N3 = -1;
        this.Z3 = -1;
        this.O3 = -1;
        this.Q3 = -1;
        this.P3 = -1;
        this.S3 = -1;
        this.T3 = -1;
        this.U3 = -1;
        this.v4 = -1;
        this.D3 = -1;
        this.b4 = -1;
        this.c4 = -1;
        this.d4 = -1;
        this.e4 = -1;
        this.w4 = -1;
        this.x4 = -1;
        this.y4 = -1;
        this.z4 = -1;
        this.A4 = -1;
        this.B4 = -1;
        this.C4 = -1;
        this.J4 = -1;
        this.K4 = -1;
        this.H4 = -1;
        this.N4 = -1;
        this.R3 = -1;
        this.D4 = -1;
        this.E4 = -1;
        this.F4 = -1;
        this.G4 = -1;
        this.I4 = -1;
        this.L4 = false;
        boolean z4 = true;
        this.M4 = (this.e1 == 0 || (userFull7 = this.w2) == null || userFull7.wallet_card == null || (this.r0 != null && !this.s1)) ? false : true;
        this.O4 = -1;
        this.P4 = -1;
        this.Q4 = -1;
        ArrayList arrayList2 = this.U4;
        arrayList2.clear();
        ArrayList arrayList3 = this.V4;
        arrayList3.clear();
        tpa tpaVar = this.R;
        if (tpaVar != null) {
            int[] iArr = tpaVar.c;
            int i4 = 0;
            while (true) {
                if (i4 >= iArr.length) {
                    z = false;
                    break;
                } else {
                    if (iArr[i4] > 0) {
                        z = true;
                        break;
                    }
                    i4++;
                }
            }
            if (!z) {
                z = this.R.f;
            }
            if (!z) {
                this.R.getClass();
            }
            if (!z && (userFull6 = this.w2) != null) {
                z = userFull6.stories_pinned_available;
            }
            if (!z && (userFull5 = this.w2) != null && (botInfo = userFull5.bot_info) != null) {
                z = botInfo.has_preview_medias;
            }
            if (!z && (((userFull4 = this.w2) != null && userFull4.stargifts_count > 0) || ((chatFull6 = this.v2) != null && chatFull6.stargifts_count > 0))) {
                z = true;
            }
            if (!z && (chatFull5 = this.v2) != null) {
                z = chatFull5.stories_pinned_available;
            }
            if (!z) {
                long j2 = this.f1;
                if (j2 != 0) {
                    mg7 L0 = kh7.s1(this.currentAccount).L0(-j2);
                    if (L0 != null) {
                    }
                }
                if (this.s2) {
                    long j3 = this.e1;
                    if (j3 != 0) {
                        mg7 L02 = kh7.s1(this.currentAccount).L0(j3);
                        if (L02 != null) {
                        }
                    }
                }
            }
            if (this.e1 == 0) {
                TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e1));
                TLRPC.UserFull userFull8 = this.w2;
                if (userFull8 != null && userFull8.saved_music != null && (this.r0 == null || this.s1)) {
                    this.L4 = true;
                }
                if (this.B3 < 0 && this.C3 < 0) {
                    if (this.L4 || this.M4 || this.n6 != null || this.a0 == null) {
                        int i5 = this.O2;
                        this.O2 = i5 + 1;
                        this.C3 = i5;
                    } else {
                        int i6 = this.O2;
                        this.O2 = i6 + 1;
                        this.B3 = i6;
                    }
                }
                if (!bjc.D(X1) || this.s1) {
                    String p = bjc.p(X1);
                    TLRPC.UserFull userFull9 = this.w2;
                    boolean z5 = ((userFull9 == null || TextUtils.isEmpty(userFull9.about)) && (X1 == null || TextUtils.isEmpty(p))) ? false : true;
                    boolean z6 = (X1 == null || (TextUtils.isEmpty(X1.phone) && TextUtils.isEmpty(this.i5))) ? false : true;
                    if (!this.s2 && (userFull3 = this.w2) != null && userFull3.unofficial_security_risk) {
                        int i7 = this.O2;
                        this.m4 = i7;
                        this.O2 = i7 + 2;
                        this.n4 = i7 + 1;
                    }
                    TLRPC.UserFull userFull10 = this.w2;
                    if (userFull10 == null || (userFull10.flags2 & 64) == 0 || ((lz8Var = this.x2) != null && lz8Var.c && lz8Var.d.isEmpty())) {
                        j = 0;
                    } else {
                        j = 0;
                        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.w2.personal_channel_id));
                        if (M0 != null && (ne2.t0(M0) || !ne2.r0(M0))) {
                            int i8 = this.O2;
                            this.R2 = i8;
                            this.O2 = i8 + 2;
                            this.S2 = i8 + 1;
                        }
                    }
                    if (!this.s2 && (z6 || !z5)) {
                        int i9 = this.O2;
                        this.O2 = i9 + 1;
                        this.H3 = i9;
                    }
                    TLRPC.UserFull userFull11 = this.w2;
                    if (userFull11 != null && !TextUtils.isEmpty(userFull11.about)) {
                        int i10 = this.O2;
                        this.O2 = i10 + 1;
                        this.K3 = i10;
                    }
                    if (X1 != null && p != null) {
                        int i11 = this.O2;
                        this.O2 = i11 + 1;
                        this.M3 = i11;
                    }
                    TLRPC.UserFull userFull12 = this.w2;
                    if (userFull12 != null) {
                        if (userFull12.birthday != null) {
                            int i12 = this.O2;
                            this.O2 = i12 + 1;
                            this.V2 = i12;
                        }
                        if (userFull12.business_work_hours != null) {
                            int i13 = this.O2;
                            this.O2 = i13 + 1;
                            this.P3 = i13;
                        }
                        if (userFull12.business_location != null) {
                            int i14 = this.O2;
                            this.O2 = i14 + 1;
                            this.Q3 = i14;
                        }
                        if (userFull12.note != null) {
                            int i15 = this.O2;
                            this.O2 = i15 + 1;
                            this.I3 = i15;
                        }
                    }
                    if (this.a0 == null && this.e1 != getUserConfig().e()) {
                        int i16 = this.O2;
                        this.O2 = i16 + 1;
                        this.O3 = i16;
                    }
                    boolean z7 = this.s2;
                    if (z7 && X1 != null && X1.bot_has_main_app) {
                        int i17 = this.O2;
                        this.O2 = i17 + 1;
                        this.l4 = i17;
                    }
                    int i18 = this.O2;
                    int i19 = i18 + 1;
                    this.O2 = i19;
                    this.S3 = i18;
                    if (X1 != null && X1.linked_community_id != j) {
                        this.o4 = i19;
                        this.O2 = i18 + 3;
                        this.p4 = i18 + 2;
                    }
                    if (z7 && (userFull2 = this.w2) != null && (starrefprogram = userFull2.starref_program) != null && (starrefprogram.flags & 2) == 0 && getMessagesController().n4.N2.f()) {
                        int i20 = this.O2;
                        this.T3 = i20;
                        this.O2 = i20 + 2;
                        this.U3 = i20 + 1;
                    }
                    if (this.s2) {
                        if (this.t2 == null && getContext() != null) {
                            this.t2 = rr0.d(getContext(), this.currentAccount, this.e1);
                        }
                        if (this.u2 == null && getContext() != null) {
                            this.u2 = sp0.b(getContext(), this.currentAccount, this.e1);
                        }
                        rr0 rr0Var = this.t2;
                        boolean z8 = rr0Var != null && rr0Var.d;
                        sp0 sp0Var = this.u2;
                        boolean z9 = sp0Var != null && sp0Var.f;
                        TLRPC.UserFull userFull13 = this.w2;
                        if (userFull13 == null || !userFull13.bot_can_manage_emoji_status) {
                            if (!ija.d((Activity) getContext(), this.currentAccount, this.e1)) {
                                z3 = false;
                                if (!z3 || z8 || z9) {
                                    int i21 = this.O2;
                                    int i22 = i21 + 1;
                                    this.O2 = i22;
                                    this.q4 = i21;
                                    if (z3) {
                                        int i23 = i21 + 2;
                                        this.O2 = i23;
                                        this.botPermissionEmojiStatus = i22;
                                        i22 = i23;
                                    }
                                    if (z8) {
                                        int i24 = i22 + 1;
                                        this.O2 = i24;
                                        this.botPermissionLocation = i22;
                                        i22 = i24;
                                    }
                                    if (z9) {
                                        int i25 = i22 + 1;
                                        this.O2 = i25;
                                        this.botPermissionBiometry = i22;
                                        i22 = i25;
                                    }
                                    this.O2 = i22 + 1;
                                    this.s4 = i22;
                                }
                            }
                        }
                        z3 = true;
                        if (!z3) {
                        }
                        int i212 = this.O2;
                        int i222 = i212 + 1;
                        this.O2 = i222;
                        this.q4 = i212;
                        if (z3) {
                        }
                        if (z8) {
                        }
                        if (z9) {
                        }
                        this.O2 = i222 + 1;
                        this.s4 = i222;
                    }
                    TLRPC.EncryptedChat encryptedChat = this.E2;
                    if (encryptedChat instanceof TLRPC.TL_encryptedChat) {
                        int i26 = this.O2;
                        this.t4 = i26;
                        this.u4 = i26 + 1;
                        this.O2 = i26 + 3;
                        this.v4 = i26 + 2;
                    }
                    if (X1 != null && !this.s2 && encryptedChat == null && X1.id != getUserConfig().e() && this.k1) {
                        int i27 = this.O2;
                        this.O4 = i27;
                        this.O2 = i27 + 2;
                        this.Q4 = i27 + 1;
                    }
                    if (this.s2 && X1 != null && X1.bot && X1.bot_can_edit) {
                        int i28 = this.O2;
                        this.b4 = i28;
                        this.O2 = i28 + 2;
                        this.c4 = i28 + 1;
                    }
                    if (X1 != null && X1.bot) {
                        TLRPC.UserFull userFull14 = this.w2;
                        if (userFull14 != null && userFull14.can_view_revenue && ju0.g(this.currentAccount).i(this.e1) > j) {
                            int i29 = this.O2;
                            this.O2 = i29 + 1;
                            this.F4 = i29;
                        }
                        if (ju0.g(this.currentAccount).c(this.e1).amount > j || !ju0.g(this.currentAccount).k(this.e1).a[0].isEmpty()) {
                            int i30 = this.O2;
                            this.O2 = i30 + 1;
                            this.E4 = i30;
                        }
                    }
                    if (X1 != null && this.s2 && !X1.bot_nochats) {
                        int i31 = this.O2;
                        this.d4 = i31;
                        this.O2 = i31 + 2;
                        this.e4 = i31 + 1;
                    } else if (this.E4 >= 0) {
                        z2 = true;
                        if (!this.s1 && this.h5 && X1 != null && !X1.contact && !X1.bot && !bjc.C(X1.id)) {
                            int i32 = this.O2;
                            this.O2 = i32 + 1;
                            this.a4 = i32;
                            z2 = true;
                        }
                        if (!this.s1 && this.e5 != 0 && this.f5 < j && ne2.y(13, getMessagesController().M0(Long.valueOf(-this.f5)))) {
                            int i33 = this.O2;
                            this.O2 = i33 + 1;
                            this.X3 = i33;
                            z2 = true;
                        }
                        if (!this.s1 || this.e5 == 0 || ix2.r(this.currentAccount).x(this.e1)) {
                            z4 = z2;
                        } else {
                            int i34 = this.O2;
                            this.O2 = i34 + 1;
                            this.Y3 = i34;
                        }
                        if (z4) {
                            int i35 = this.O2;
                            this.O2 = i35 + 1;
                            this.Z3 = i35;
                        }
                        if (!z || ((X1 != null && X1.bot && X1.bot_can_edit && X1.bot_has_main_app) || (!((userFull = this.w2) == null || userFull.common_chats_count == 0) || this.s1))) {
                            int i36 = this.O2;
                            this.O2 = i36 + 1;
                            this.N4 = i36;
                        } else if (this.Q4 == -1 && this.o1) {
                            int i37 = this.O2;
                            this.V3 = i37;
                            this.O2 = i37 + 2;
                            this.Q4 = i37 + 1;
                        }
                    }
                    z2 = false;
                    if (!this.s1) {
                        int i322 = this.O2;
                        this.O2 = i322 + 1;
                        this.a4 = i322;
                        z2 = true;
                    }
                    if (!this.s1) {
                        int i332 = this.O2;
                        this.O2 = i332 + 1;
                        this.X3 = i332;
                        z2 = true;
                    }
                    if (this.s1) {
                    }
                    z4 = z2;
                    if (z4) {
                    }
                    if (z) {
                    }
                    int i362 = this.O2;
                    this.O2 = i362 + 1;
                    this.N4 = i362;
                } else {
                    if (this.K2 == null) {
                        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                        if (userProfilePhoto != null) {
                            TLRPC.FileLocation fileLocation = userProfilePhoto.photo_big;
                            if (!(fileLocation instanceof TLRPC.TL_fileLocation_layer97)) {
                            }
                        }
                        zw8 zw8Var = this.o0;
                        if (zw8Var == null || zw8Var.getRealCount() == 0) {
                            int i38 = this.O2;
                            this.P2 = i38;
                            this.O2 = i38 + 2;
                            this.Q2 = i38 + 1;
                        }
                    }
                    int i39 = this.O2;
                    this.T2 = i39;
                    this.U2 = i39 + 1;
                    this.W2 = i39 + 2;
                    this.X2 = i39 + 3;
                    this.O2 = i39 + 5;
                    this.e3 = i39 + 4;
                    Set set = getMessagesController().x3;
                    if (set.contains("PREMIUM_GRACE")) {
                        int i40 = this.O2;
                        this.Z2 = i40;
                        this.O2 = i40 + 2;
                        this.a3 = i40 + 1;
                    } else if (set.contains("VALIDATE_PHONE_NUMBER")) {
                        int i41 = this.O2;
                        this.b3 = i41;
                        this.O2 = i41 + 2;
                        this.Y2 = i41 + 1;
                    } else if (set.contains("VALIDATE_PASSWORD")) {
                        int i42 = this.O2;
                        this.d3 = i42;
                        this.O2 = i42 + 2;
                        this.c3 = i42 + 1;
                    }
                    int i43 = this.O2;
                    this.f3 = i43;
                    this.k3 = i43 + 1;
                    this.i3 = i43 + 2;
                    this.g3 = i43 + 3;
                    this.j3 = i43 + 4;
                    this.O2 = i43 + 6;
                    this.m3 = i43 + 5;
                    if (getMessagesController().n4.S0.f() || !getMessagesController().I0.isEmpty()) {
                        int i44 = this.O2;
                        this.O2 = i44 + 1;
                        this.l3 = i44;
                    }
                    int i45 = this.O2;
                    this.o3 = i45;
                    this.h3 = i45 + 1;
                    this.O2 = i45 + 3;
                    this.p3 = i45 + 2;
                    if (!getMessagesController().N3()) {
                        int i46 = this.O2;
                        this.O2 = i46 + 1;
                        this.f4 = i46;
                    }
                    if (getMessagesController().j5()) {
                        int i47 = this.O2;
                        this.O2 = i47 + 1;
                        this.g4 = i47;
                    }
                    o4b.v(this.currentAccount, true).m();
                    org.telegram.messenger.a.m();
                    int i48 = this.O2;
                    this.O2 = i48 + 1;
                    this.h4 = i48;
                    if (!getMessagesController().N3()) {
                        int i49 = this.O2;
                        this.O2 = i49 + 1;
                        this.i4 = i49;
                    }
                    if (!getMessagesController().O3()) {
                        int i50 = this.O2;
                        this.O2 = i50 + 1;
                        this.j4 = i50;
                    }
                    if (this.f4 >= 0 || this.g4 >= 0 || this.h4 >= 0 || this.i4 >= 0 || this.j4 >= 0) {
                        int i51 = this.O2;
                        this.O2 = i51 + 1;
                        this.k4 = i51;
                    }
                    int i52 = this.O2;
                    this.q3 = i52;
                    this.r3 = i52 + 1;
                    this.s3 = i52 + 2;
                    int i53 = i52 + 4;
                    this.O2 = i53;
                    this.t3 = i52 + 3;
                    boolean z10 = e21.a;
                    if (z10) {
                        this.u3 = i53;
                        i53 = i52 + 6;
                        this.O2 = i53;
                        this.v3 = i52 + 5;
                    }
                    if (z10) {
                        this.w3 = i53;
                        int i54 = i53 + 2;
                        this.x3 = i53 + 1;
                        i53 += 3;
                        this.O2 = i53;
                        this.y3 = i54;
                    }
                    this.z3 = i53;
                    this.O2 = i53 + 2;
                    this.A3 = i53 + 1;
                }
            } else if (this.q1) {
                if (this.B3 < 0 && this.C3 < 0) {
                    if (this.L4 || this.M4 || this.n6 != null || this.a0 == null) {
                        int i55 = this.O2;
                        this.O2 = i55 + 1;
                        this.C3 = i55;
                    } else {
                        int i56 = this.O2;
                        this.O2 = i56 + 1;
                        this.B3 = i56;
                    }
                }
                int i57 = this.O2;
                int i58 = i57 + 1;
                this.O2 = i58;
                this.M3 = i57;
                if (this.a0 == null) {
                    int i59 = i57 + 2;
                    this.O2 = i59;
                    this.R3 = i58;
                    i58 = i59;
                }
                int i60 = i58 + 1;
                this.O2 = i60;
                this.S3 = i58;
                if (z) {
                    this.O2 = i58 + 2;
                    this.N4 = i60;
                }
            } else if (this.f1 != 0) {
                TLRPC.ChatFull chatFull7 = this.v2;
                if ((chatFull7 != null && (!TextUtils.isEmpty(chatFull7.about) || (this.v2.location instanceof TLRPC.TL_channelLocation))) || ne2.t0(this.F2)) {
                    if (this.B3 < 0 && this.C3 < 0) {
                        if (this.L4 || this.M4 || this.n6 != null || this.a0 == null) {
                            int i61 = this.O2;
                            this.O2 = i61 + 1;
                            this.C3 = i61;
                        } else {
                            int i62 = this.O2;
                            this.O2 = i62 + 1;
                            this.B3 = i62;
                        }
                    }
                    if (this.a0 == null) {
                        int i63 = this.O2;
                        this.O2 = i63 + 1;
                        this.E3 = i63;
                    }
                    TLRPC.ChatFull chatFull8 = this.v2;
                    if (chatFull8 != null) {
                        if (!TextUtils.isEmpty(chatFull8.about)) {
                            int i64 = this.O2;
                            this.O2 = i64 + 1;
                            this.L3 = i64;
                        }
                        if (this.v2.location instanceof TLRPC.TL_channelLocation) {
                            int i65 = this.O2;
                            this.O2 = i65 + 1;
                            this.J3 = i65;
                        }
                    }
                    if (ne2.t0(this.F2)) {
                        int i66 = this.O2;
                        this.O2 = i66 + 1;
                        this.M3 = i66;
                    }
                }
                if (this.B3 < 0 && this.C3 < 0) {
                    if (this.L4 || this.M4 || this.n6 != null || this.a0 == null) {
                        int i67 = this.O2;
                        this.O2 = i67 + 1;
                        this.C3 = i67;
                    } else {
                        int i68 = this.O2;
                        this.O2 = i68 + 1;
                        this.B3 = i68;
                    }
                }
                if (this.a0 == null) {
                    if (this.E3 != -1) {
                        int i69 = this.O2;
                        this.O2 = i69 + 1;
                        this.N3 = i69;
                    }
                    int i70 = this.O2;
                    this.O2 = i70 + 1;
                    this.O3 = i70;
                }
                int i71 = this.O2;
                if (i71 > 0) {
                    int i72 = i71 + 1;
                    this.O2 = i72;
                    this.S3 = i71;
                    i71 = i72;
                }
                TLRPC.Chat chat = this.F2;
                if (chat != null && chat.linked_community_id != 0) {
                    this.o4 = i71;
                    this.O2 = i71 + 2;
                    this.p4 = i71 + 1;
                }
                if (ne2.T(chat)) {
                    TLRPC.Chat chat2 = this.F2;
                    if (!chat2.megagroup) {
                        TLRPC.ChatFull chatFull9 = this.v2;
                        if (chatFull9 != null && (chat2.creator || chatFull9.can_view_participants)) {
                            if (this.a0 == null) {
                                int i73 = this.O2;
                                this.O2 = i73 + 1;
                                this.w4 = i73;
                            }
                            int i74 = this.O2;
                            int i75 = i74 + 1;
                            this.O2 = i75;
                            this.A4 = i74;
                            if (chatFull9.requests_pending > 0) {
                                int i76 = i74 + 2;
                                this.O2 = i76;
                                this.B4 = i75;
                                i75 = i76;
                            }
                            int i77 = i75 + 1;
                            this.O2 = i77;
                            this.C4 = i75;
                            if (chatFull9.banned_count != 0 || chatFull9.kicked_count != 0) {
                                this.O2 = i75 + 2;
                                this.J4 = i77;
                            }
                            if ((chatFull9.can_view_stars_revenue && (ju0.g(this.currentAccount).c(-this.f1).amount > 0 || !ju0.g(this.currentAccount).k(-this.f1).a[0].isEmpty())) || ((chatFull4 = this.v2) != null && chatFull4.can_view_revenue && ju0.g(this.currentAccount).i(-this.f1) > 0)) {
                                int i78 = this.O2;
                                this.O2 = i78 + 1;
                                this.G4 = i78;
                            }
                            int i79 = this.O2;
                            this.D4 = i79;
                            this.O2 = i79 + 2;
                            this.H4 = i79 + 1;
                        }
                        if (ne2.T(this.F2)) {
                            TLRPC.ChatFull chatFull10 = this.v2;
                            if (chatFull10 != null) {
                                if (this.q1 || (chatParticipants = chatFull10.participants) == null || chatParticipants.participants == null || (chatParticipants instanceof TLRPC.TL_chatParticipantsForbidden)) {
                                    if (!ne2.r0(this.F2) && ne2.w(3, this.F2) && this.v2.participants_hidden) {
                                        int i80 = this.O2;
                                        this.z4 = i80;
                                        this.O2 = i80 + 2;
                                        this.K4 = i80 + 1;
                                    }
                                    wx8 wx8Var = this.O;
                                    if (wx8Var != null) {
                                        wx8Var.H1();
                                    }
                                } else {
                                    if (ne2.w(3, this.F2) || (tL_chatBannedRights = this.F2.default_banned_rights) == null || !tL_chatBannedRights.invite_users) {
                                        int i81 = this.O2;
                                        this.O2 = i81 + 1;
                                        this.z4 = i81;
                                    }
                                    if (this.v2.participants.participants.size() <= 5 || !z) {
                                        if (this.z4 == -1 && this.a0 == null) {
                                            int i82 = this.O2;
                                            this.O2 = i82 + 1;
                                            this.w4 = i82;
                                        }
                                        int i83 = this.O2;
                                        this.x4 = i83;
                                        int size = this.v2.participants.participants.size() + i83;
                                        this.y4 = size;
                                        this.O2 = size + 1;
                                        this.K4 = size;
                                        arrayList2.addAll(this.v2.participants.participants);
                                        ArrayList arrayList4 = this.D2;
                                        if (arrayList4 != null) {
                                            arrayList3.addAll(arrayList4);
                                        }
                                        wx8 wx8Var2 = this.O;
                                        if (wx8Var2 != null) {
                                            wx8Var2.l1(null, null);
                                        }
                                    } else {
                                        if (this.z4 != -1) {
                                            int i84 = this.O2;
                                            this.O2 = i84 + 1;
                                            this.K4 = i84;
                                        }
                                        wx8 wx8Var3 = this.O;
                                        if (wx8Var3 != null) {
                                            wx8Var3.l1(this.D2, this.v2);
                                        }
                                    }
                                }
                            }
                        } else {
                            if (this.q1 || (chatFull3 = this.v2) == null || !this.F2.megagroup || (chatParticipants2 = chatFull3.participants) == null || (arrayList = chatParticipants2.participants) == null || arrayList.isEmpty()) {
                                if (!ne2.r0(this.F2) && ne2.w(3, this.F2) && (chatFull2 = this.v2) != null && chatFull2.participants_hidden) {
                                    int i85 = this.O2;
                                    this.z4 = i85;
                                    this.O2 = i85 + 2;
                                    this.K4 = i85 + 1;
                                }
                                wx8 wx8Var4 = this.O;
                                if (wx8Var4 != null) {
                                    wx8Var4.H1();
                                }
                            } else {
                                if (!ne2.r0(this.F2) && ne2.w(3, this.F2) && this.v2.participants_count < getMessagesController().S2) {
                                    int i86 = this.O2;
                                    this.O2 = i86 + 1;
                                    this.z4 = i86;
                                }
                                int size2 = this.v2.participants.participants.size();
                                if ((size2 <= 5 || !z || this.W4 == 1) && this.W4 != 2) {
                                    if (this.z4 == -1 && this.a0 == null) {
                                        int i87 = this.O2;
                                        this.O2 = i87 + 1;
                                        this.w4 = i87;
                                    }
                                    int i88 = this.O2;
                                    this.x4 = i88;
                                    int i89 = i88 + size2;
                                    this.y4 = i89;
                                    this.O2 = i89 + 1;
                                    this.K4 = i89;
                                    arrayList2.addAll(this.v2.participants.participants);
                                    ArrayList arrayList5 = this.D2;
                                    if (arrayList5 != null) {
                                        arrayList3.addAll(arrayList5);
                                    }
                                    this.W4 = (byte) 1;
                                    wx8 wx8Var5 = this.O;
                                    if (wx8Var5 != null) {
                                        wx8Var5.l1(null, null);
                                    }
                                } else {
                                    if (this.z4 != -1) {
                                        int i90 = this.O2;
                                        this.O2 = i90 + 1;
                                        this.K4 = i90;
                                    }
                                    if (this.O != null) {
                                        if (!this.D2.isEmpty()) {
                                            this.W4 = (byte) 2;
                                        }
                                        this.O.l1(this.D2, this.v2);
                                    }
                                }
                            }
                            if (this.Q4 == -1) {
                                TLRPC.Chat chat3 = this.F2;
                                if (chat3.left && !chat3.kicked) {
                                    long j4 = kh7.w1(this.currentAccount).getLong("dialog_join_requested_time_" + this.i1, -1L);
                                    if (j4 <= 0 || System.currentTimeMillis() - j4 >= 120000) {
                                        rv8 rv8Var2 = this.a0;
                                        if (rv8Var2 == null || !rv8Var2.f()) {
                                            int i91 = this.O2;
                                            this.P4 = i91;
                                            this.O2 = i91 + 2;
                                            this.Q4 = i91 + 1;
                                        }
                                        if (z) {
                                            int i92 = this.O2;
                                            this.O2 = i92 + 1;
                                            this.N4 = i92;
                                        }
                                        if (this.N4 == -1) {
                                            int i93 = this.O2;
                                            this.O2 = i93 + 1;
                                            this.D3 = i93;
                                        }
                                        if (this.actionBar != null) {
                                            i = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? pl.m : 0);
                                        } else {
                                            i = 0;
                                        }
                                        if (this.a != null && i3 <= this.O2) {
                                            i2 = this.F0;
                                            if (i2 != 0) {
                                            }
                                            pw8Var = this.a;
                                            if (pw8Var != null) {
                                                pw8Var.setTranslateSelectorPosition(this.P3);
                                            }
                                            rv8Var = this.a0;
                                            if (rv8Var != null) {
                                                rv8Var.o(7, z4);
                                            }
                                            l19Var = this.c0;
                                            if (l19Var != null) {
                                                TLRPC.UserFull userFull15 = this.w2;
                                                if (userFull15 != null) {
                                                    l19Var.setMusicDocument(userFull15.saved_music);
                                                }
                                                this.c0.setVisibility(this.L4 ? 0 : 8);
                                                if (this.M4) {
                                                    this.d0.setBalance(this.w2.wallet_card.balance);
                                                }
                                                this.d0.setVisibility(this.M4 ? 0 : 8);
                                                this.c0.invalidate();
                                                this.d0.invalidate();
                                                return;
                                            }
                                            return;
                                        }
                                        this.D0 = 0;
                                        pw8Var = this.a;
                                        if (pw8Var != null) {
                                        }
                                        rv8Var = this.a0;
                                        if (rv8Var != null) {
                                        }
                                        l19Var = this.c0;
                                        if (l19Var != null) {
                                        }
                                    }
                                }
                            }
                        }
                        z4 = false;
                        if (z) {
                        }
                        if (this.N4 == -1) {
                        }
                        if (this.actionBar != null) {
                        }
                        if (this.a != null) {
                            i2 = this.F0;
                            if (i2 != 0) {
                            }
                            pw8Var = this.a;
                            if (pw8Var != null) {
                            }
                            rv8Var = this.a0;
                            if (rv8Var != null) {
                            }
                            l19Var = this.c0;
                            if (l19Var != null) {
                            }
                        }
                        this.D0 = 0;
                        pw8Var = this.a;
                        if (pw8Var != null) {
                        }
                        rv8Var = this.a0;
                        if (rv8Var != null) {
                        }
                        l19Var = this.c0;
                        if (l19Var != null) {
                        }
                    }
                }
                TLRPC.ChatFull chatFull11 = this.v2;
                if ((chatFull11 != null && chatFull11.can_view_stars_revenue && (ju0.g(this.currentAccount).c(-this.f1).amount > 0 || !ju0.g(this.currentAccount).k(-this.f1).a[0].isEmpty())) || ((chatFull = this.v2) != null && chatFull.can_view_revenue && ju0.g(this.currentAccount).i(-this.f1) > 0)) {
                    int i94 = this.O2;
                    this.G4 = i94;
                    this.O2 = i94 + 2;
                    this.H4 = i94 + 1;
                }
                if (ne2.T(this.F2)) {
                }
                z4 = false;
                if (z) {
                }
                if (this.N4 == -1) {
                }
                if (this.actionBar != null) {
                }
                if (this.a != null) {
                }
                this.D0 = 0;
                pw8Var = this.a;
                if (pw8Var != null) {
                }
                rv8Var = this.a0;
                if (rv8Var != null) {
                }
                l19Var = this.c0;
                if (l19Var != null) {
                }
            }
            z4 = false;
            if (this.N4 == -1) {
            }
            if (this.actionBar != null) {
            }
            if (this.a != null) {
            }
            this.D0 = 0;
            pw8Var = this.a;
            if (pw8Var != null) {
            }
            rv8Var = this.a0;
            if (rv8Var != null) {
            }
            l19Var = this.c0;
            if (l19Var != null) {
            }
        }
        z = false;
        if (!z) {
            z = userFull6.stories_pinned_available;
        }
        if (!z) {
            z = botInfo.has_preview_medias;
        }
        if (!z) {
            z = true;
        }
        if (!z) {
            z = chatFull5.stories_pinned_available;
        }
        if (!z) {
        }
        if (this.e1 == 0) {
        }
        z4 = false;
        if (this.N4 == -1) {
        }
        if (this.actionBar != null) {
        }
        if (this.a != null) {
        }
        this.D0 = 0;
        pw8Var = this.a;
        if (pw8Var != null) {
        }
        rv8Var = this.a0;
        if (rv8Var != null) {
        }
        l19Var = this.c0;
        if (l19Var != null) {
        }
    }

    @Override // roa
    public final boolean g(TLRPC.ChatParticipant chatParticipant, boolean z, boolean z2, View view) {
        boolean z3;
        boolean z4;
        String str;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        TLRPC.Chat chat;
        boolean z11;
        TLRPC.ChannelParticipant channelParticipant;
        boolean z12;
        byte b = 0;
        if (getParentActivity() != null) {
            if (z) {
                TLRPC.User X1 = getMessagesController().X1(Long.valueOf(chatParticipant.user_id));
                if (X1 != null) {
                    long j = chatParticipant.user_id;
                    this.B2 = j;
                    boolean z13 = j == getUserConfig().e();
                    if (ne2.T(this.F2)) {
                        channelParticipant = ((TLRPC.TL_chatChannelParticipant) chatParticipant).channelParticipant;
                        str = channelParticipant.rank;
                        z7 = channelParticipant instanceof TLRPC.TL_channelParticipantCreator;
                        z6 = z7 || (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin);
                        z3 = z13;
                        getMessagesController().X1(Long.valueOf(chatParticipant.user_id));
                        z9 = ne2.w(4, this.F2);
                        z10 = ne2.w(25, this.F2) && (!z6 || ((!z7 && channelParticipant.can_edit) || z3));
                        if (z7 || ((channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !channelParticipant.can_edit)) {
                            z9 = false;
                            z10 = false;
                        }
                        if ((z3 || (channelParticipant instanceof TLRPC.TL_channelParticipantSelf)) && ne2.h(this.F2)) {
                            z10 = true;
                        }
                        z8 = ne2.w(2, this.F2) && (!((channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) || z7) || channelParticipant.can_edit);
                        chat = this.F2;
                        z4 = true;
                        z11 = chat.gigagroup ? false : z8;
                        z5 = channelParticipant instanceof TLRPC.TL_channelParticipantAdmin;
                    } else {
                        z3 = z13;
                        z4 = true;
                        str = chatParticipant.rank;
                        z5 = chatParticipant instanceof TLRPC.TL_chatParticipantAdmin;
                        z6 = z5 || (chatParticipant instanceof TLRPC.TL_chatParticipantCreator);
                        z7 = chatParticipant instanceof TLRPC.TL_chatParticipantCreator;
                        TLRPC.Chat chat2 = this.F2;
                        z8 = chat2.creator || ((chatParticipant instanceof TLRPC.TL_chatParticipant) && (ne2.w(2, chat2) || chatParticipant.inviter_id == getUserConfig().e()));
                        TLRPC.Chat chat3 = this.F2;
                        z9 = chat3.creator;
                        z10 = (ne2.w(25, chat3) && (!z6 || ((!z7 && chatParticipant.inviter_id == getUserConfig().e()) || z3))) || (z3 && ne2.h(this.F2));
                        chat = this.F2;
                        z11 = chat.creator;
                        channelParticipant = null;
                    }
                    if (!z3) {
                        z12 = z8;
                    } else if (ne2.h(chat) || (z6 && ne2.w(25, this.F2))) {
                        z9 = false;
                        z11 = false;
                        z12 = false;
                        z10 = z4;
                    } else {
                        z9 = false;
                        z11 = false;
                        z12 = false;
                    }
                    boolean z14 = (z9 || z10 || z11 || z12) ? z4 : false;
                    if (z2 || !z14) {
                        return z14;
                    }
                    TLRPC.ChannelParticipant channelParticipant2 = channelParticipant;
                    boolean z15 = z5;
                    tv8 tv8Var = new tv8(this, channelParticipant2, X1, chatParticipant, z15, str);
                    String str2 = str;
                    Drawable Z0 = view.getParent() instanceof td9 ? ((td9) view.getParent()).Z0(view, false) : null;
                    ny5 K = ny5.K(this, view);
                    K.Z(Z0);
                    K.w = false;
                    K.l(R.drawable.msg_discussion, ag6.M0(2131745273, null), new uv8(this, X1, b), !z3);
                    if (!z3 && (z9 || z10 || z11 || z12)) {
                        K.k();
                    }
                    K.l((z6 || !TextUtils.isEmpty(str2)) ? R.drawable.menu_tag_edit : R.drawable.menu_tag_plus, ag6.M0(z6 ? 2131751259 : TextUtils.isEmpty(str2) ? 2131754393 : 2131751232, null), new u27(this, X1, str2, z6, z7), z10);
                    K.l(R.drawable.msg_admins, ag6.M0(z15 ? 2131751261 : 2131745219, null), new vj8(tv8Var, (byte) 14), z9);
                    K.l(R.drawable.msg_permissions, ag6.M0(2131752513, null), new kv7(this, channelParticipant2, chatParticipant, X1, tv8Var, (byte) 10), z11);
                    K.m(R.drawable.msg_remove, new ro8(this, chatParticipant, (byte) 16), ag6.M0(2131748801, null), z12, true);
                    K.i0 = rt7.T2;
                    K.c0();
                    return z4;
                }
            } else if (chatParticipant.user_id != getUserConfig().e()) {
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", chatParticipant.user_id);
                bundle.putBoolean("preload_messages", true);
                presentFragment(new ProfileActivity(bundle, null));
                return true;
            }
        }
        return false;
    }

    public final float g2(float f, float f2) {
        this.C6 = f;
        this.E6 = f2;
        byte b = this.J1;
        float l = Utilities.l(b == 2 ? 1.0f : (this.T1 >= 1.0f || b == 0) ? this.l2 : 0.0f);
        p2b p2bVar = this.T;
        return Math.max(0.0f, (l2() + this.u5) * l) + tg4.A(1.0f, l, f2 * (p2bVar != null ? p2bVar.getVisibilityFactor() : 0.0f), f);
    }

    /* JADX WARN: Removed duplicated region for block: B:152:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x044a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g3(float f, float f2, int i, View view) {
        TLRPC.Chat M0;
        String K;
        TLRPC.TL_username b;
        String sb;
        String str;
        TLRPC.UserFull userFull;
        TLRPC.UserFull userFull2;
        String str2;
        float f3;
        float f4;
        ViewGroup view2;
        View view3 = view;
        byte b2 = 2;
        String str3 = "";
        String str4 = null;
        byte b3 = 1;
        if (i == this.M3 || i == this.W2) {
            if (this.e1 == 0) {
                if (this.f1 != 0 && (M0 = getMessagesController().M0(Long.valueOf(this.f1))) != null && (this.g1 != 0 || ne2.t0(M0))) {
                    K = ne2.K(M0, false);
                    b = uh3.b(K, M0.usernames);
                    if (this.e1 != 0) {
                    }
                }
                return false;
            }
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e1));
            K = bjc.p(X1);
            if (X1 != null && K != null) {
                b = uh3.b(K, X1.usernames);
                if (this.e1 != 0) {
                    TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(this.f1));
                    if (ne2.t0(M02)) {
                        StringBuilder sb2 = new StringBuilder("https://");
                        sb2.append(getMessagesController().P2);
                        sb2.append("/");
                        sb2.append(ne2.K(M02, false));
                        if (this.g1 != 0) {
                            str3 = "/" + this.g1;
                        }
                        sb2.append(str3);
                        sb = sb2.toString();
                    } else {
                        StringBuilder sb3 = new StringBuilder("https://");
                        sb3.append(getMessagesController().P2);
                        sb3.append("/c/");
                        sb3.append(M02.id);
                        if (this.g1 != 0) {
                            str3 = "/" + this.g1;
                        }
                        sb3.append(str3);
                        sb = sb3.toString();
                    }
                    kx8 kx8Var = new kx8(this, getParentActivity(), sb, sb);
                    showDialog(kx8Var);
                    if (b != null && !b.editable) {
                        TL_fragment.TL_getCollectibleInfo tL_getCollectibleInfo = new TL_fragment.TL_getCollectibleInfo();
                        TL_fragment.TL_inputCollectibleUsername tL_inputCollectibleUsername = new TL_fragment.TL_inputCollectibleUsername();
                        tL_inputCollectibleUsername.username = b.username;
                        tL_getCollectibleInfo.collectible = tL_inputCollectibleUsername;
                        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getCollectibleInfo, new du8(this, b, kx8Var, b2)), getClassGuid());
                        return true;
                    }
                } else if (!S1(i, view3)) {
                    if (b != null && !b.editable) {
                        TL_fragment.TL_getCollectibleInfo tL_getCollectibleInfo2 = new TL_fragment.TL_getCollectibleInfo();
                        TL_fragment.TL_inputCollectibleUsername tL_inputCollectibleUsername2 = new TL_fragment.TL_inputCollectibleUsername();
                        tL_inputCollectibleUsername2.username = b.username;
                        tL_getCollectibleInfo2.collectible = tL_inputCollectibleUsername2;
                        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getCollectibleInfo2, new cq7(this, b, (byte) 12)), getClassGuid());
                        return true;
                    }
                    try {
                        c41.b0(this).i(ag6.M0(2131743261, null)).j();
                        ((ClipboardManager) org.telegram.messenger.a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", "@" + K));
                        return true;
                    } catch (Exception e) {
                        ef4.g(e, true);
                        return true;
                    }
                }
            }
            return false;
            return true;
        }
        if (i != this.I3) {
            if (i == this.H3 || i == this.U2) {
                if (!S1(i, view3)) {
                    TLRPC.User X12 = getMessagesController().X1(Long.valueOf(this.e1));
                    if (X12 != null && (str = X12.phone) != null && str.length() != 0 && getParentActivity() != null) {
                        byte b4 = 3;
                        if (i == this.H3 && X12.phone.startsWith("888")) {
                            TL_fragment.TL_inputCollectiblePhone tL_inputCollectiblePhone = new TL_fragment.TL_inputCollectiblePhone();
                            String str5 = X12.phone;
                            tL_inputCollectiblePhone.phone = str5;
                            TL_fragment.TL_getCollectibleInfo tL_getCollectibleInfo3 = new TL_fragment.TL_getCollectibleInfo();
                            tL_getCollectibleInfo3.collectible = tL_inputCollectiblePhone;
                            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getCollectibleInfo3, new du8(this, str5, X12, b4)), getClassGuid());
                            return true;
                        }
                        ny5 K2 = ny5.K(this, view3);
                        K2.Z(this.a.Z0(view3, false));
                        K2.w = false;
                        if (i == this.H3) {
                            TLRPC.UserFull userFull3 = this.w2;
                            if (userFull3 != null && userFull3.phone_calls_available) {
                                K2.b(R.drawable.msg_calls, ag6.M0(2131752573, null), new uv8(this, X12, b3), false);
                                if (this.w2.video_calls_available) {
                                    K2.b(R.drawable.msg_videocall, ag6.M0(2131743204, null), new uv8(this, X12, b2), false);
                                }
                            }
                            if (!this.g5) {
                                K2.b(R.drawable.msg_calls_regular, ag6.M0(2131752607, null), new uv8(this, X12, b4), false);
                            }
                        }
                        K2.b(R.drawable.msg_copy, ag6.M0(2131751724, null), new uv8(this, X12, (byte) 4), false);
                        if (this.g5) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(pl.U2(ag6.M0(2131754235, null)));
                            int indexOf = TextUtils.indexOf((CharSequence) spannableStringBuilder, '*');
                            int lastIndexOf = TextUtils.lastIndexOf(spannableStringBuilder, '*');
                            if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
                                spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                                spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                                int i2 = lastIndexOf - 1;
                                spannableStringBuilder.setSpan(new ofc(pl.o()), indexOf, i2, 33);
                                spannableStringBuilder.setSpan(new jr4(lvb.I6, this.A0), indexOf, i2, 33);
                            }
                            K2.k();
                            byte b5 = 13;
                            K2.p(13, pl.M(200.0f), spannableStringBuilder);
                            if (K2.C() instanceof TextView) {
                                TextView textView = (TextView) K2.C();
                                int i3 = lvb.I5;
                                jwb.R(textView, lvb.Y(lvb.v0(i3, this.A0), 0, 6), null, jwb.M(i3), this.A0);
                                textView.setOnClickListener(new w10(b5));
                            }
                        }
                        K2.c0();
                        return true;
                    }
                }
                return true;
            }
            if (i == this.L3 || i == this.K3 || i == this.J3 || i == this.X2) {
                if (i != this.X2 || ((userFull = this.w2) != null && !TextUtils.isEmpty(userFull.about))) {
                    if (!S1(i, view3)) {
                        if (view3 instanceof t1) {
                            t1 t1Var = (t1) view3;
                            if (t1Var.c0 && t1Var.W <= 0.0f) {
                                t1Var.h();
                                return false;
                            }
                        }
                        if (i == this.J3) {
                            TLRPC.ChatFull chatFull = this.v2;
                            if (chatFull != null) {
                                TLRPC.ChannelLocation channelLocation = chatFull.location;
                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                    str4 = ((TLRPC.TL_channelLocation) channelLocation).address;
                                }
                            }
                        } else if (i == this.L3) {
                            TLRPC.ChatFull chatFull2 = this.v2;
                            if (chatFull2 != null) {
                                str4 = chatFull2.about;
                            }
                        } else {
                            TLRPC.UserFull userFull4 = this.w2;
                            if (userFull4 != null) {
                                str4 = userFull4.about;
                            }
                        }
                        String str6 = str4;
                        if (!TextUtils.isEmpty(str6)) {
                            String[] strArr = {"und"};
                            boolean s = kh7.s1(this.currentAccount).l4.s();
                            boolean[] zArr = {i == this.X2 || i == this.L3 || i == this.K3};
                            String C0 = dbc.C0();
                            eu euVar = new eu(this, view3, str6, i, zArr, strArr, C0);
                            if (zArr[0]) {
                                a0f.b(str6, new ox1(this, strArr, zArr, C0, s, euVar), new r58((Object) euVar, (byte) 17), false);
                                return true;
                            }
                            euVar.run();
                            return true;
                        }
                    }
                    return true;
                }
            } else if ((i == this.P3 || i == this.Q3) && getParentActivity() != null && (userFull2 = this.w2) != null) {
                if (i != this.P3) {
                    if (i == this.Q3 && !S1(i, view3)) {
                        TLRPC.TL_businessLocation tL_businessLocation = this.w2.business_location;
                        if (tL_businessLocation != null) {
                            str2 = tL_businessLocation.address;
                            String str7 = str2;
                            AtomicReference atomicReference = new AtomicReference();
                            c0 c0Var = new c0(R.drawable.popup_fixed_alert, 0, this.A0, getParentActivity());
                            c0Var.U = new Path();
                            c0Var.setFitItems(true);
                            s7.c(false, false, c0Var, R.drawable.msg_copy, ag6.M0(2131751724, null), false, this.A0).setOnClickListener(new rf((org.telegram.ui.ActionBar.e) this, (Object) atomicReference, (Serializable) str7, i, (byte) 6));
                            n8 n8Var = new n8(c0Var, -2, -2);
                            n8Var.e = true;
                            n8Var.c = (short) 220;
                            n8Var.setOutsideTouchable(true);
                            n8Var.setClippingEnabled(true);
                            n8Var.setAnimationStyle(R.style.PopupContextAnimation);
                            n8Var.setFocusable(true);
                            c0Var.measure(View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), TLObject.FLAG_31));
                            n8Var.setInputMethodMode(2);
                            n8Var.getContentView().setFocusableInTouchMode(true);
                            atomicReference.set(n8Var);
                            f3 = f;
                            f4 = f2;
                            while (view3 != null) {
                                f3 += view3.getX();
                                f4 += view3.getY();
                                view3 = (View) view3.getParent();
                            }
                            if (pl.Q1()) {
                                f3 += view2.getX() + view2.getPaddingLeft();
                                f4 += view2.getY() + view2.getPaddingTop();
                            }
                            n8Var.showAtLocation(getFragmentView(), 0, (int) (f3 - (c0Var.getMeasuredWidth() / 2.0f)), (int) f4);
                            n8Var.b();
                            return true;
                        }
                    }
                    return true;
                }
                TL_account.TL_businessWorkHours tL_businessWorkHours = userFull2.business_work_hours;
                if (tL_businessWorkHours != null) {
                    str2 = b08.k0(this.currentAccount, userFull2.user, tL_businessWorkHours);
                    String str72 = str2;
                    AtomicReference atomicReference2 = new AtomicReference();
                    c0 c0Var2 = new c0(R.drawable.popup_fixed_alert, 0, this.A0, getParentActivity());
                    c0Var2.U = new Path();
                    c0Var2.setFitItems(true);
                    s7.c(false, false, c0Var2, R.drawable.msg_copy, ag6.M0(2131751724, null), false, this.A0).setOnClickListener(new rf((org.telegram.ui.ActionBar.e) this, (Object) atomicReference2, (Serializable) str72, i, (byte) 6));
                    n8 n8Var2 = new n8(c0Var2, -2, -2);
                    n8Var2.e = true;
                    n8Var2.c = (short) 220;
                    n8Var2.setOutsideTouchable(true);
                    n8Var2.setClippingEnabled(true);
                    n8Var2.setAnimationStyle(R.style.PopupContextAnimation);
                    n8Var2.setFocusable(true);
                    c0Var2.measure(View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), TLObject.FLAG_31));
                    n8Var2.setInputMethodMode(2);
                    n8Var2.getContentView().setFocusableInTouchMode(true);
                    atomicReference2.set(n8Var2);
                    f3 = f;
                    f4 = f2;
                    while (view3 != null && view3 != getFragmentView()) {
                        f3 += view3.getX();
                        f4 += view3.getY();
                        view3 = (View) view3.getParent();
                    }
                    if (pl.Q1() && (view2 = this.parentLayout.getView()) != null) {
                        f3 += view2.getX() + view2.getPaddingLeft();
                        f4 += view2.getY() + view2.getPaddingTop();
                    }
                    n8Var2.showAtLocation(getFragmentView(), 0, (int) (f3 - (c0Var2.getMeasuredWidth() / 2.0f)), (int) f4);
                    n8Var2.b();
                    return true;
                }
            }
        }
        return false;
    }

    public final void g4(boolean z) {
        int i = z ? 8 : 0;
        this.a.setVisibility(i);
        this.b.setVisibility(z ? 0 : 8);
        this.U0.getSearchContainer().setVisibility(z ? 0 : 8);
        y09 y09Var = this.w0;
        if (y09Var != null) {
            y09Var.setActive(!z);
        }
        this.actionBar.F(z);
        this.Y.setVisibility(i);
        bx8 bx8Var = this.v0;
        if (bx8Var != null) {
            bx8Var.setVisibility(i);
        }
        this.f.setVisibility(i);
        this.r.setVisibility(i);
        usa usaVar = this.T0;
        if (usaVar != null) {
            usaVar.setAlpha(1.0f);
            this.T0.setVisibility(i);
        }
        this.U0.setVisibility(i);
        this.f0.setAlpha(1.0f);
        this.Y.setAlpha(1.0f);
        bx8 bx8Var2 = this.v0;
        if (bx8Var2 != null) {
            bx8Var2.setAlpha(1.0f);
        }
        y09 y09Var2 = this.w0;
        if (y09Var2 != null) {
            y09Var2.setAlpha(1.0f);
        }
        this.f.setAlpha(1.0f);
        this.r.setAlpha(this.X5 ? 0.0f : 1.0f);
        this.U0.setAlpha(1.0f);
        this.a.setAlpha(1.0f);
        this.b.setAlpha(1.0f);
        this.P.setAlpha(1.0f);
        if (z) {
            this.b.setEmptyView(this.P);
        } else {
            this.P.setVisibility(8);
        }
    }

    public float getAvatarAnimationProgress() {
        return this.T1;
    }

    @Override // as5
    public final pj8 getCloseIntoObject() {
        return null;
    }

    @Override // as5
    public final String getInitialSearchString() {
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final hvb getResourceProvider() {
        return this.A0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        if (this.A0 != null) {
            return null;
        }
        s10 s10Var = new s10(this, (byte) 15);
        ArrayList arrayList = new ArrayList();
        wx8 wx8Var = this.O;
        if (wx8Var != null) {
            arrayList.addAll(wx8Var.getThemeDescriptions());
        }
        arrayList.add(new lwb(this.d1, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.a7));
        arrayList.add(new lwb(this.f0, 0, (Class[]) null, (Paint) null, new Drawable[]{this.q0}, (kwb) null, lvb.d8));
        arrayList.add(new lwb(this.s, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.ni));
        arrayList.add(new lwb(this.s, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.oi));
        arrayList.add(new lwb(this.s, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.pi));
        arrayList.add(new lwb(this.a, 262144, new Class[]{dsb.class}, new String[]{"textView"}, (Drawable[]) null, (kwb) null, lvb.x6));
        arrayList.add(new lwb(this.a, 262144, new Class[]{dsb.class}, new String[]{"textView"}, (Drawable[]) null, (kwb) null, lvb.p7));
        arrayList.add(new lwb(this.a, 262144, new Class[]{dsb.class}, new String[]{"textView"}, (Drawable[]) null, (kwb) null, lvb.o6));
        arrayList.add(new lwb(this.a, 262144, new Class[]{dsb.class}, new String[]{"textView"}, (Drawable[]) null, (kwb) null, lvb.u6));
        arrayList.add(new lwb(this.a, 262144, new Class[]{dsb.class}, new String[]{"imageView"}, (Drawable[]) null, (kwb) null, lvb.v6));
        arrayList.add(new lwb(this.a, 0, new Class[]{aja.class}, new String[]{"detailTextView"}, (Drawable[]) null, (kwb) null, lvb.z6));
        int i = lvb.Ji;
        arrayList.add(new lwb(this.a, 0, new Class[]{aja.class}, new String[]{"yesButton"}, (Drawable[]) null, (kwb) null, i));
        int i2 = lvb.Fi;
        arrayList.add(new lwb(this.a, 131072, new Class[]{aja.class}, new String[]{"yesButton"}, (Drawable[]) null, (kwb) null, i2));
        int i3 = lvb.Hi;
        arrayList.add(new lwb(this.a, 196608, new Class[]{aja.class}, new String[]{"yesButton"}, (Drawable[]) null, (kwb) null, i3));
        arrayList.add(new lwb(this.a, 0, new Class[]{aja.class}, new String[]{"noButton"}, (Drawable[]) null, (kwb) null, i));
        arrayList.add(new lwb(this.a, 131072, new Class[]{aja.class}, new String[]{"noButton"}, (Drawable[]) null, (kwb) null, i2));
        arrayList.add(new lwb(this.a, 196608, new Class[]{aja.class}, new String[]{"noButton"}, (Drawable[]) null, (kwb) null, i3));
        arrayList.add(new lwb(this.a, 0, new Class[]{cv7.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, lvb.M6));
        arrayList.add(new lwb(this.a, 0, new Class[]{cv7.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, lvb.N6));
        arrayList.add(new lwb(this.a, 0, new Class[]{kic.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, s10Var, lvb.n6));
        boolean z = this.X5;
        ot1 ot1Var = this.f;
        Drawable drawable = this.I;
        if (z) {
            arrayList.add(new lwb(ot1Var, 0, (Class[]) null, (Paint) null, new Drawable[]{drawable}, (kwb) null, lvb.Fj));
            arrayList.add(new lwb(this.f, 0, (Class[]) null, (Paint) null, new Drawable[]{this.y}, (kwb) null, lvb.d6));
            return arrayList;
        }
        arrayList.add(new lwb(ot1Var, 0, (Class[]) null, (Paint) null, new Drawable[]{drawable}, (kwb) null, lvb.ri));
        arrayList.add(new lwb(this.f, 0, (Class[]) null, (Paint) null, new Drawable[]{this.y}, (kwb) null, lvb.qi));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getThemedColor(int i) {
        return lvb.v0(i, this.A0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Drawable getThemedDrawable(String str) {
        hvb hvbVar = this.A0;
        Drawable drawable = hvbVar != null ? hvbVar.getDrawable(str) : null;
        return drawable != null ? drawable : super.getThemedDrawable(str);
    }

    public final float h2(float f) {
        this.F6 = f;
        byte b = this.J1;
        return tg4.A(1.0f, Utilities.l(b == 2 ? 1.0f : (this.T1 >= 1.0f || b == 0) ? this.l2 : 0.0f), this.T != null ? this.T.getVisibilityFactor() * pl.M(3.0f) : 0.0f, f);
    }

    public final void h3() {
        ValueAnimator valueAnimator;
        if (!this.q2 || (valueAnimator = this.k2) == null || !valueAnimator.isRunning()) {
            i3(D1(), org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? pl.m : 0));
        } else {
            this.f2 = this.g6;
            this.h2 = this.h6;
        }
    }

    public final void h4() {
        ImageView imageView;
        TLRPC.Chat chat;
        if (this.k0 == null || (imageView = this.l0) == null) {
            return;
        }
        if (!this.L1 || (chat = this.F2) == null || (chat.flags2 & 2048) == 0) {
            imageView.setTag(null);
            this.l0.setVisibility(8);
            this.k0.setTag(null);
            this.k0.setVisibility(8);
            return;
        }
        imageView.setTag(1);
        this.l0.setVisibility(0);
        this.k0.setTag(1);
        this.k0.setVisibility(0);
    }

    public final d63 i2() {
        d63 d63Var = this.K;
        if (d63Var != null) {
            return d63Var;
        }
        Drawable mutate = getParentActivity().getDrawable(R.drawable.msg_premium_liststar).mutate();
        this.E = mutate;
        mutate.setColorFilter(lvb.v0(lvb.qi, this.A0), PorterDuff.Mode.MULTIPLY);
        d63 d63Var2 = new d63(this.E, getParentActivity().getDrawable(R.drawable.msg_premium_prolfilestar).mutate());
        this.K = d63Var2;
        return d63Var2;
    }

    public final void i3(float f, float f2) {
        float max = Math.max(0.0f, Math.min(1.0f, (this.Q1 - d2()) / ((this.a.getMeasuredWidth() - f2) - e2())));
        float O = ((pl.O(8.0f) + (pl.M(42.0f) * ((this.Q1 >= ((float) d2()) || max >= 0.33f) ? pl.T1(2.2857144f, 3.2857144f, Math.min(1.0f, max * 3.0f)) : a10.z(f, 72.0f, 24.0f, 42.0f)))) * f) + ((float) Math.floor(this.actionBar.getTranslationY() + (io9.u(f, 1.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f, this.actionBar.getOccupyStatusBar() ? pl.m : 0) - (pl.p * 21.0f))));
        this.f2 = (pl.M(7.0f) * f) + pl.M(1.3f) + O;
        this.h2 = (((float) Math.floor(pl.p * 11.0f)) * f) + O + pl.M(24.0f);
    }

    public final void i4(boolean z) {
        org.telegram.ui.ActionBar.a aVar;
        if ((this.v0 == null && this.w0 == null) || (aVar = this.actionBar) == null || this.simpleActionBar == null) {
            return;
        }
        float f = aVar.getOccupyStatusBar() ? pl.m : 0.0f;
        int M = pl.M(7.0f);
        float right = this.simpleActionBar.getBackButton().getRight() + M;
        float menuPillLeft = this.simpleActionBar.getMenuPillLeft() - M;
        bx8 bx8Var = this.v0;
        if (bx8Var != null) {
            float y = cq1.y(this.actionBar.getHeight(), f, 2.0f, f);
            boolean z2 = Math.abs(right - bx8Var.g0) > 0.1f || Math.abs(menuPillLeft - bx8Var.h0) > 0.1f || Math.abs(y - bx8Var.i0) > 0.1f;
            bx8Var.g0 = right;
            bx8Var.h0 = menuPillLeft;
            if (z) {
                bx8Var.n0.e(true, menuPillLeft);
            }
            bx8Var.i0 = y;
            if (z2) {
                bx8Var.invalidate();
            }
        }
        y09 y09Var = this.w0;
        if (y09Var != null) {
            float y2 = cq1.y(this.actionBar.getHeight(), f, 2.0f, f);
            int e2 = e2();
            boolean z3 = Math.abs(right - y09Var.r) > 0.1f || Math.abs(menuPillLeft - y09Var.s) > 0.1f || Math.abs(y2 - y09Var.w) > 0.1f;
            y09Var.r = right;
            y09Var.s = menuPillLeft;
            if (z) {
                y09Var.E.e(true, menuPillLeft);
            }
            y09Var.w = y2;
            y09Var.y = e2 + y2;
            if (z3) {
                y09Var.invalidate();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isActionBarCrossfadeEnabled() {
        return !this.q2;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        int v0;
        if (this.q2) {
            return false;
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null && aVar.C()) {
            v0 = lvb.v0(lvb.w8, this.A0);
        } else if (this.X5 || this.G5 > 0.5f) {
            v0 = lvb.v0(lvb.d6, this.A0);
        } else {
            ah7 ah7Var = this.n6;
            v0 = ah7Var != null ? ah7Var.d(lvb.I.o()) : lvb.v0(lvb.s8, this.A0);
        }
        return mo2.h(v0) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0032, code lost:
    
        if (r3.contains((int) r7.getX(), ((int) r7.getY()) - r6.actionBar.getMeasuredHeight()) != false) goto L18;
     */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        wx8 wx8Var;
        zw8 zw8Var = this.o0;
        Rect rect = this.M2;
        if (zw8Var != null && zw8Var.getVisibility() == 0 && this.o0.getRealCount() > 1) {
            this.o0.getHitRect(rect);
            if (motionEvent != null) {
            }
        }
        if (this.N4 != -1 && (wx8Var = this.O) != null) {
            if (wx8Var.y0()) {
                this.O.getHitRect(rect);
                if (motionEvent == null || rect.contains((int) motionEvent.getX(), ((int) motionEvent.getY()) - this.actionBar.getMeasuredHeight())) {
                    wx8 wx8Var2 = this.O;
                    return wx8Var2.getSelectedTab() == wx8Var2.L0.getFirstTabId();
                }
            }
            return false;
        }
        return true;
    }

    @Override // pn6
    public final k35 j() {
        return getBaseSimpleGlass().e();
    }

    public final float j2(int i) {
        View subtitleTextView;
        gta gtaVar;
        l02 l02Var = this.m5;
        if (l02Var == null || (l02Var instanceof bw1) || l02Var.q() == null) {
            return 1.0f;
        }
        t92 q = this.m5.q();
        if (i == 0) {
            subtitleTextView = q.getTitleTextView();
            gtaVar = this.f;
        } else {
            subtitleTextView = q.getSubtitleTextView();
            gtaVar = this.r;
        }
        float textSize = gtaVar.getPaint().getTextSize();
        if (!(subtitleTextView instanceof gta) || textSize <= 0.0f) {
            return 1.0f;
        }
        return ((gta) subtitleTextView).getPaint().getTextSize() / textSize;
    }

    public final void j3() {
        pw8 pw8Var = this.a;
        if (pw8Var == null || this.c == null || pw8Var.getChildCount() <= 0 || this.t6) {
            return;
        }
        View view = null;
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        int i2 = -1;
        for (int i3 = 0; i3 < this.a.getChildCount(); i3++) {
            int S = RecyclerView.S(this.a.getChildAt(i3));
            View childAt = this.a.getChildAt(i3);
            if (S != -1 && childAt.getTop() < i) {
                i = childAt.getTop();
                i2 = S;
                view = childAt;
            }
        }
        if (view != null) {
            this.r6 = i2;
            int top = view.getTop();
            this.s6 = top;
            if (this.r6 == 0 && !this.p2 && top > d2()) {
                this.s6 = d2();
            }
            this.c.g1(i2, view.getTop() - this.a.getPaddingTop());
        }
    }

    public final void j4() {
        try {
            fx8 fx8Var = this.U;
            if (fx8Var != null && (fx8Var.getForeground() instanceof ColorDrawable)) {
                ((ColorDrawable) this.U.getForeground()).setColor(mo2.o(lvb.v0(lvb.d6, this.A0), 100));
            }
            float f = this.W5;
            Drawable drawable = this.E;
            int[] iArr = this.Z6;
            if (drawable != null) {
                int S0 = pl.S0(f, 1.0f, lvb.v0(lvb.qi, this.A0), lvb.v0(lvb.Fj, this.A0));
                int i = iArr[6];
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                if (S0 != i) {
                    drawable.setColorFilter(new PorterDuffColorFilter(S0, mode));
                }
                iArr[6] = S0;
            }
            Drawable drawable2 = this.V6;
            if (drawable2 != null) {
                int v0 = lvb.v0(lvb.V6, this.A0);
                int i2 = iArr[3];
                PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
                if (v0 != i2) {
                    drawable2.setColorFilter(new PorterDuffColorFilter(v0, mode2));
                }
                iArr[3] = v0;
            }
            Drawable drawable3 = this.W6;
            if (drawable3 != null) {
                int v02 = lvb.v0(lvb.v8, this.A0);
                int i3 = iArr[4];
                PorterDuff.Mode mode3 = PorterDuff.Mode.MULTIPLY;
                if (v02 != i3) {
                    drawable3.setColorFilter(new PorterDuffColorFilter(v02, mode3));
                }
                iArr[4] = v02;
            }
            Drawable drawable4 = this.X6;
            if (drawable4 != null) {
                int v03 = lvb.v0(lvb.F8, this.A0);
                int i4 = iArr[5];
                PorterDuff.Mode mode4 = PorterDuff.Mode.SRC_IN;
                if (v03 != i4) {
                    drawable4.setColorFilter(new PorterDuffColorFilter(v03, mode4));
                }
                iArr[5] = v03;
            }
            no2 no2Var = this.Y6;
            if (no2Var != null) {
                no2Var.y = lvb.v0(lvb.nk, this.A0);
                if (this.a != null) {
                    for (int i5 = 0; i5 < this.a.getChildCount(); i5++) {
                        View childAt = this.a.getChildAt(i5);
                        if (childAt != null) {
                            childAt.invalidate();
                        }
                    }
                }
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    public final float k2(float f, int i, View view) {
        float left;
        int paddingLeft;
        l02 l02Var = this.m5;
        if (l02Var != null && !(l02Var instanceof bw1) && this.fragmentView != null && (view.getParent() instanceof View)) {
            t92 q = this.m5.q();
            org.telegram.ui.ActionBar.a actionBar = ((org.telegram.ui.ActionBar.e) this.m5).getActionBar();
            View view2 = null;
            if (i == 0) {
                if (q != null) {
                    view2 = q.getTitleTextView();
                }
            } else if (i == 1) {
                if (q != null) {
                    view2 = q.getSubtitleTextView();
                }
            } else if (actionBar != null) {
                view2 = actionBar.getBackButton();
            }
            if (view2 != null) {
                rl3 rl3Var = this.l5;
                View D = (rl3Var == null || rl3Var.getFragmentView() == null) ? this.m5.D() : this.l5.getFragmentView();
                RectF rectF = this.l6;
                if (pqc.c(view2, D, rectF)) {
                    float f2 = rectF.left;
                    if (pqc.c((View) view.getParent(), this.fragmentView, rectF)) {
                        if (i == 2) {
                            left = rectF.left;
                            paddingLeft = view.getLeft();
                        } else {
                            f2 += view2.getPaddingLeft();
                            left = rectF.left + view.getLeft();
                            paddingLeft = view.getPaddingLeft();
                        }
                        return f2 - (left + paddingLeft);
                    }
                }
            }
        }
        return f;
    }

    public final void k3(boolean z) {
        int i = this.N4;
        if (i >= 0) {
            if (!z) {
                this.c.g1(i, -this.a.getPaddingTop());
                return;
            }
            i96 i96Var = new i96(getParentActivity(), 2, 0.6f);
            i96Var.a = this.N4;
            i96Var.p = -this.a.getPaddingTop();
            this.c.v0(i96Var);
        }
    }

    public final void k4() {
        TLRPC.UserFull userFull;
        if (this.Y0 == null) {
            return;
        }
        pl.V3(this.Y0, this.E2 == null && (((userFull = this.w2) != null && userFull.ttl_period > 0) || (this.v2 != null && ne2.y(13, this.F2) && this.v2.ttl_period > 0)), 0.8f, true, this.r5);
    }

    public final float l2() {
        if (this.T == null) {
            return 0.0f;
        }
        return this.T.getVisibilityFactor() * pl.M(22.0f);
    }

    public final ValueAnimator l3(final boolean z) {
        if (z) {
            pl.X2(getParentActivity(), this.classGuid);
            pl.i3(getParentActivity(), this.classGuid);
        }
        ValueAnimator valueAnimator = this.W1;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.W1.cancel();
        }
        y09 y09Var = this.w0;
        if (y09Var != null) {
            y09Var.setActive(!z);
        }
        byte b = 0;
        final ValueAnimator ofFloat = ValueAnimator.ofFloat(this.V1, z ? 0.0f : 1.0f);
        final float f = this.Q1;
        this.b.setTranslationY(f);
        this.b.setVisibility(0);
        this.U0.setVisibility(0);
        this.a.setVisibility(0);
        O2(true);
        this.Y.setVisibility(0);
        this.f.setVisibility(0);
        this.r.setVisibility(0);
        this.actionBar.F(this.V1 > 0.5f);
        int i = this.V1 > 0.5f ? 0 : 8;
        usa usaVar = this.T0;
        if (usaVar != null) {
            usaVar.setVisibility(i);
        }
        this.U0.setVisibility(i);
        this.U0.getSearchContainer().setVisibility(this.V1 <= 0.5f ? 0 : 8);
        this.b.setEmptyView(this.P);
        this.Y.setClickable(false);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ow8
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                RectF rectF = ProfileActivity.a7;
                ProfileActivity.this.I2(ofFloat, f, z);
            }
        });
        ofFloat.addListener(new nx8(this, z, b));
        if (!z) {
            this.Y4 = true;
            j3();
            pl.W2(getParentActivity(), this.classGuid);
            this.P.setPreventMoving(true);
        }
        ofFloat.setDuration(220L);
        ofFloat.setInterpolator(j63.f);
        this.W1 = ofFloat;
        return ofFloat;
    }

    public final void l4(boolean z) {
        boolean z2;
        TLRPC.ChatFull chatFull;
        float D1 = D1();
        this.d6 = D1 > 0.2f && !this.X1 && (this.r0 == null || this.P2 == -1);
        J1();
        x89 x89Var = this.s;
        if (x89Var == null || x89Var.getVisibility() == 8) {
            z2 = false;
        } else {
            this.s.setTranslationY((((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? pl.m : 0)) + this.Q1) + this.U1) - pl.M(29.5f));
            z2 = D1 > 0.2f && !this.X1 && !this.s1 && (this.r0 == null || this.P2 == -1);
            if (z2 && this.f1 != 0) {
                z2 = (!ne2.T(this.F2) || this.F2.megagroup || (chatFull = this.v2) == null || chatFull.linked_chat_id == 0 || (this.E3 == -1 && this.F3 == -1)) ? false : true;
            }
            if (!this.G1) {
                if (z2 != (this.s.getTag() == null)) {
                    x89 x89Var2 = this.s;
                    if (z2) {
                        x89Var2.setTag(null);
                    } else {
                        x89Var2.setTag(0);
                    }
                    AnimatorSet animatorSet = this.w;
                    if (animatorSet != null) {
                        this.w = null;
                        animatorSet.cancel();
                    }
                    if (z) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        this.w = animatorSet2;
                        byte b = 3;
                        if (z2) {
                            animatorSet2.setInterpolator(new DecelerateInterpolator());
                            this.w.playTogether(ObjectAnimator.ofFloat(this.s, (Property<x89, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.s, (Property<x89, Float>) View.SCALE_Y, 1.0f), ObjectAnimator.ofFloat(this.s, (Property<x89, Float>) View.ALPHA, 1.0f));
                        } else {
                            animatorSet2.setInterpolator(new AccelerateInterpolator());
                            this.w.playTogether(ObjectAnimator.ofFloat(this.s, (Property<x89, Float>) View.SCALE_X, 0.2f), ObjectAnimator.ofFloat(this.s, (Property<x89, Float>) View.SCALE_Y, 0.2f), ObjectAnimator.ofFloat(this.s, (Property<x89, Float>) View.ALPHA, 0.0f));
                        }
                        this.w.setDuration(150L);
                        this.w.addListener(new cx8(this, b));
                        this.w.start();
                    } else {
                        this.s.setScaleX(z2 ? 1.0f : 0.2f);
                        this.s.setScaleY(z2 ? 1.0f : 0.2f);
                        this.s.setAlpha(z2 ? 1.0f : 0.0f);
                    }
                }
            }
        }
        bx8 bx8Var = this.v0;
        if (bx8Var != null) {
            float measuredWidth = this.Z.getMeasuredWidth() - pl.M(40.0f);
            int i = this.actionBar.getOccupyStatusBar() ? pl.m : 0;
            bx8Var.j0 = measuredWidth;
            bx8Var.l0 = z2;
            bx8Var.k0 = (org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + i;
            bx8Var.invalidate();
        }
        y09 y09Var = this.w0;
        if (y09Var != null) {
            y09Var.setExpandCoords(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? pl.m : 0) + this.Q1 + this.U1);
        }
    }

    public final int m2() {
        if (this.q1) {
            return 0;
        }
        if (this.f1 == 0 || !ne2.c0(getMessagesController().M0(Long.valueOf(this.f1)))) {
            return pl.M(50.0f);
        }
        return pl.M(N2() ? 24.0f : 38.0f);
    }

    public final void m4() {
        ana anaVar;
        zna znaVar;
        ya6 ya6Var;
        int v0;
        this.o6.clear();
        az8 az8Var = this.d1;
        if (az8Var != null) {
            az8Var.a(this.n6, true);
        }
        ax8 ax8Var = this.r;
        if (ax8Var != null) {
            this.r.setTextColor(mo2.f(this.l2, A1(ax8Var.getTag() instanceof Integer ? lvb.v0(((Integer) this.r.getTag()).intValue(), this.A0) : lvb.v0(lvb.B8, this.A0), Boolean.valueOf(this.K0[0])), -1275068417));
        }
        yy8 yy8Var = this.G6;
        if (yy8Var != null) {
            yy8Var.a(mo2.f(this.l2, lvb.p1(0.5f, lvb.a(0.18f, -0.1f, this.c1)), 603979775));
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.L(mo2.f(this.W5, this.n6 != null ? -1 : lvb.v0(lvb.v8, this.A0), lvb.v0(lvb.y8, this.A0)), false);
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            ah7 ah7Var = this.n6;
            aVar2.K(mo2.f(this.W5, ah7Var != null ? 1090519039 : ah7Var != null ? 553648127 : lvb.v0(lvb.f8, this.A0), lvb.v0(lvb.z8, this.A0)), false);
        }
        if (this.y != null) {
            ah7 ah7Var2 = this.n6;
            if (ah7Var2 != null) {
                int g = ah7Var2.g();
                boolean o = this.n6.o(lvb.I.o());
                ah7 ah7Var3 = this.n6;
                v0 = lvb.a(0.1f, lvb.I.o() ? -0.1f : -0.08f, mo2.f(0.4f, g, o ? ah7Var3.k() : ah7Var3.i()));
            } else {
                v0 = lvb.v0(lvb.qi, this.A0);
            }
            this.y.setColorFilter(pl.S0(this.W5, 1.0f, v0, lvb.v0(lvb.Fj, this.A0)), PorterDuff.Mode.MULTIPLY);
        }
        if (this.I != null) {
            this.I.setColorFilter(pl.S0(this.W5, 1.0f, this.n6 != null ? -1 : lvb.v0(lvb.ri, this.A0), lvb.v0(lvb.d6, this.A0)), PorterDuff.Mode.MULTIPLY);
        }
        ot1 ot1Var = this.f;
        if (ot1Var != null) {
            ot1Var.setTextColor(mo2.f(this.l2, mo2.f(this.W5, this.n6 != null ? -1 : lvb.v0(lvb.mi, this.A0), lvb.v0(lvb.Fj, this.A0)), -1));
        }
        y70 y70Var = this.a1;
        if (y70Var != null && (ya6Var = (ya6) y70Var.e) != null) {
            ya6Var.invalidate();
        }
        Drawable drawable = this.x;
        if (drawable != null) {
            drawable.setColorFilter(this.n6 == null ? mo2.f(this.T1, lvb.v0(lvb.gd, this.A0), -1) : -1, PorterDuff.Mode.MULTIPLY);
        }
        l19 l19Var = this.c0;
        if (l19Var != null) {
            l19Var.setColor(this.n6);
        }
        pl.e0(this.a, new xv8(this, (byte) 2));
        wx8 wx8Var = this.O;
        if (wx8Var != null && (znaVar = wx8Var.L0) != null) {
            znaVar.updateColors();
        }
        wx8 wx8Var2 = this.O;
        if (wx8Var2 != null && (anaVar = wx8Var2.b0) != null) {
            anaVar.o();
        }
        n4();
        M3();
        bx8 bx8Var = this.v0;
        if (bx8Var != null) {
            bx8Var.f(true, true);
        }
        y09 y09Var = this.w0;
        if (y09Var != null) {
            y09Var.a();
        }
    }

    public final d63 n2() {
        d63 d63Var = this.J;
        if (d63Var != null) {
            return d63Var;
        }
        this.y = lvb.Q1.getConstantState().newDrawable().mutate();
        this.I = lvb.R1.getConstantState().newDrawable().mutate();
        ah7 ah7Var = this.n6;
        if (ah7Var != null) {
            boolean o = ah7Var.o(lvb.I.o());
            ah7 ah7Var2 = this.n6;
            int a = lvb.a(0.1f, lvb.I.o() ? -0.1f : -0.08f, o ? ah7Var2.k() : ah7Var2.i());
            Drawable drawable = this.y;
            int S0 = pl.S0(this.W5, 1.0f, a, lvb.v0(lvb.Fj, this.A0));
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            drawable.setColorFilter(S0, mode);
            this.I.setColorFilter(pl.S0(this.W5, 1.0f, -1, lvb.v0(lvb.d6, this.A0)), mode);
        }
        d63 d63Var2 = new d63(new qo2(this.y, this.I), getParentActivity().getDrawable(R.drawable.verified_profile));
        this.J = d63Var2;
        return d63Var2;
    }

    public final void n3() {
        rv8 rv8Var = this.a0;
        if (rv8Var != null) {
            if (this.s1) {
                rv8Var.F = (byte) 6;
                return;
            }
            if (this.q1) {
                rv8Var.F = (byte) 5;
                return;
            }
            if (this.s2) {
                rv8Var.F = (byte) 2;
                return;
            }
            if (this.e1 != 0) {
                rv8Var.F = (byte) 0;
                return;
            }
            if (this.f1 != 0) {
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.f1));
                if (!ne2.T(M0)) {
                    this.a0.F = (byte) 3;
                    return;
                }
                boolean n0 = ne2.n0(M0);
                rv8 rv8Var2 = this.a0;
                if (n0) {
                    rv8Var2.F = (byte) 3;
                } else if (ne2.c0(M0)) {
                    rv8Var2.F = (byte) 4;
                } else {
                    rv8Var2.F = (byte) 1;
                }
            }
        }
    }

    public final void n4() {
        if (this.s != null) {
            try {
                int v0 = lvb.v0(lvb.oi, this.A0);
                int v02 = lvb.v0(lvb.pi, this.A0);
                int v03 = lvb.v0(lvb.ni, this.A0);
                if (this.n6 != null && lvb.c1(v0)) {
                    v0 = lvb.a(0.05f, -0.04f, this.n6.c(false));
                    ah7 ah7Var = this.n6;
                    if (ah7Var != null) {
                        int d = ah7Var.d(lvb.I.o());
                        v02 = lvb.C(lvb.I.o(), lvb.v0(lvb.v6, this.A0), d, v02, d);
                    }
                    v03 = -1;
                }
                x89 x89Var = this.w6;
                x89 x89Var2 = this.s;
                int[] iArr = this.x6;
                if (x89Var == x89Var2 && iArr[0] == v0 && iArr[1] == v02 && iArr[2] == v03) {
                    return;
                }
                this.w6 = x89Var2;
                iArr[0] = v0;
                iArr[1] = v02;
                iArr[2] = v03;
                Drawable mutate = this.fragmentView.getContext().getResources().getDrawable(R.drawable.floating_shadow_profile).mutate();
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                mutate.setColorFilter(new PorterDuffColorFilter(-16777216, mode));
                qo2 qo2Var = new qo2(mutate, lvb.h0(pl.M(56.0f), v0, v02), 0, 0);
                int M = pl.M(56.0f);
                int M2 = pl.M(56.0f);
                qo2Var.e = M;
                qo2Var.f = M2;
                this.s.setBackground(qo2Var);
                this.s.setColorFilter(new PorterDuffColorFilter(v03, mode));
            } catch (Exception unused) {
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean needDelayOpenAnimation() {
        return this.J1 == 0;
    }

    public final boolean o2() {
        TLRPC.UserFull userFull;
        TL_bots.BotInfo botInfo;
        int i = 0;
        if (!this.s2 || (userFull = this.w2) == null || (botInfo = userFull.bot_info) == null) {
            return false;
        }
        if (botInfo.privacy_policy_url != null) {
            return true;
        }
        ArrayList<TLRPC.BotCommand> arrayList = botInfo.commands;
        int size = arrayList.size();
        while (i < size) {
            TLRPC.BotCommand botCommand = arrayList.get(i);
            i++;
            if ("privacy".equals(botCommand.command)) {
                return true;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o3(float f) {
        int v0;
        boolean z;
        yy8 yy8Var;
        int i;
        int f2;
        y09 y09Var;
        az8 az8Var;
        if (this.actionBar != null) {
            this.glassEngine.g();
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? pl.m : 0);
            this.m2 = f;
            float U1 = pl.U1(f, this.n2);
            this.l2 = U1;
            I1();
            this.Y.setScaleX(this.c2);
            this.Y.setScaleY(this.c2);
            this.Y.setTranslationY(pl.T1((float) Math.ceil(this.b2), 0.0f, U1));
            this.f0.setRoundRadiusForExpand((int) pl.T1(m2(), 0.0f, U1));
            yw8 yw8Var = this.f0;
            float f3 = this.c2;
            boolean z2 = this.q2;
            yw8Var.I = U1;
            yw8Var.J = f3;
            yw8Var.H = z2;
            bx8 bx8Var = this.v0;
            if (bx8Var != null) {
                bx8Var.setExpandProgress(U1);
            }
            y09 y09Var2 = this.w0;
            if (y09Var2 != null) {
                y09Var2.setExpandProgress(U1);
            }
            p2b p2bVar = this.T;
            if (p2bVar != null) {
                p2bVar.setParentExpanded(U1);
            }
            rv8 rv8Var = this.a0;
            if (rv8Var != null) {
                rv8Var.setParentExpanded(U1);
            }
            q3(U1);
            l19 l19Var = this.c0;
            if (l19Var != null) {
                l19Var.setParentExpanded(U1);
            }
            usa usaVar = this.U0;
            if (usaVar != null) {
                float f4 = 1.0f - U1;
                usaVar.setAlpha(f4);
                this.U0.setScaleY(f4);
                this.U0.setVisibility(0);
                usa usaVar2 = this.U0;
                usaVar2.setClickable(usaVar2.getAlpha() > 0.5f);
            }
            float D1 = D1();
            if (D1 >= 1.0f) {
                this.f0.setAlpha(1.0f);
            }
            if (!this.q2) {
                i3(D1, currentActionBarHeight);
            } else if (this.Q1 >= e2() && this.i2 < 0.33f) {
                h3();
            }
            p0a p0aVar = this.L;
            if (p0aVar != null) {
                p0aVar.b(mo2.f(U1, lvb.v0(lvb.h8, this.A0), -1275068417));
            }
            Drawable drawable = this.x;
            if (drawable != null) {
                drawable.setColorFilter(this.n6 != null ? -1 : mo2.f(U1, lvb.v0(lvb.gd, this.A0), -1), PorterDuff.Mode.MULTIPLY);
            }
            d63 d63Var = this.J;
            if (d63Var != null) {
                d63Var.a(U1);
            }
            d63 d63Var2 = this.K;
            if (d63Var2 != null) {
                d63Var2.a(U1);
            }
            N3(U1);
            float f5 = this.e2;
            float f6 = this.g2;
            float O = pl.O(8.0f);
            float O2 = pl.O(this.q2 ? 8.0f : -24.0f);
            float O3 = pl.O(18.0f) - ((FrameLayout.LayoutParams) this.f.getLayoutParams()).leftMargin;
            float f7 = currentActionBarHeight;
            float X1 = (((this.Q1 + f7) - X1()) - pl.O(30.0f)) - this.f.getBottom();
            float y = cq1.y(O3, f5, 2.0f, O + f5);
            float f8 = this.f2;
            float f9 = 1.0f - U1;
            float f10 = f9 * f9;
            float f11 = f9 * 2.0f * U1;
            float f12 = (y * f11) + (f5 * f10);
            float f13 = U1 * U1;
            float f14 = (O3 * f13) + f12;
            float y2 = (X1 * f13) + (cq1.y(X1, f8, 2.0f, O2 + f8) * f11) + (f8 * f10);
            float O4 = pl.O(16.0f) - ((FrameLayout.LayoutParams) this.r.getLayoutParams()).leftMargin;
            float X12 = (((this.Q1 + f7) - X1()) - pl.O(10.0f)) - this.r.getBottom();
            float y3 = cq1.y(O4, f6, 2.0f, O + f6);
            float f15 = this.h2;
            float f16 = (O4 * f13) + (y3 * f11) + (f6 * f10);
            float y4 = (f13 * X12) + (f11 * cq1.y(X12, f15, 2.0f, O2 + f15)) + (f10 * f15);
            float floor = ((float) Math.floor(this.actionBar.getTranslationY() + (((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + (this.actionBar.getOccupyStatusBar() ? pl.m : 0)) - (pl.p * 21.0f)))) + pl.M(1.3f);
            float O5 = pl.O(22.7f) + floor;
            this.f.setTranslationX(f14);
            this.f.setTranslationY(Math.max(floor, y2));
            this.r.setTranslationX(g2(f16, Math.min(1.0f, D1) * this.D6));
            this.r.setTranslationY(h2(Math.max(O5, y4)));
            H3();
            a4();
            Object tag = this.r.getTag();
            if (tag instanceof Integer) {
                Integer num = (Integer) tag;
                v0 = lvb.v0(num.intValue(), this.A0);
                if (num.intValue() == lvb.si) {
                    z = true;
                    this.r.setTextColor(mo2.f(U1, A1(v0, Boolean.valueOf(z)), -1275068417));
                    if (this.Q1 > e2()) {
                        this.f.setPivotY(pl.W1(U1, 0, r4.getMeasuredHeight()));
                        float f17 = (0.12f * D1) + 1.0f;
                        this.f.setScaleX(pl.T1(f17, 1.38f, U1));
                        this.f.setScaleY(pl.T1(f17, 1.38f, U1));
                    }
                    P2(0, Math.min(1.0f, D1), true);
                    yy8Var = this.G6;
                    if (yy8Var != null) {
                        yy8Var.a(mo2.f(this.l2, lvb.p1(0.5f, lvb.a(0.18f, -0.1f, this.c1)), 603979775));
                    }
                    ot1 ot1Var = this.f;
                    if (this.n6 == null) {
                        f2 = -1;
                        i = -1;
                    } else {
                        i = -1;
                        f2 = mo2.f(this.l2, lvb.v0(lvb.mi, this.A0), -1);
                    }
                    ot1Var.setTextColor(f2);
                    this.actionBar.L(this.n6 == null ? i : mo2.f(U1, lvb.v0(lvb.v8, this.A0), i), false);
                    this.actionBar.setMenuOffsetSuppressed(true);
                    this.f0.setForegroundAlpha(U1);
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Y.getLayoutParams();
                    layoutParams.width = (int) pl.T1(pl.O(100.0f), this.a.getMeasuredWidth() / this.c2, U1);
                    layoutParams.height = (int) pl.T1(pl.O(100.0f), (this.Q1 + f7) / this.c2, U1);
                    W1();
                    this.Y.requestLayout();
                    y09Var = this.w0;
                    if (y09Var != null) {
                        y09Var.setExpandProgress(U1);
                    }
                    K3();
                    az8Var = this.d1;
                    if (az8Var == null && az8Var.L) {
                        az8Var.invalidate();
                        return;
                    }
                }
            } else {
                v0 = lvb.v0(lvb.B8, this.A0);
            }
            z = false;
            this.r.setTextColor(mo2.f(U1, A1(v0, Boolean.valueOf(z)), -1275068417));
            if (this.Q1 > e2()) {
            }
            P2(0, Math.min(1.0f, D1), true);
            yy8Var = this.G6;
            if (yy8Var != null) {
            }
            ot1 ot1Var2 = this.f;
            if (this.n6 == null) {
            }
            ot1Var2.setTextColor(f2);
            this.actionBar.L(this.n6 == null ? i : mo2.f(U1, lvb.v0(lvb.v8, this.A0), i), false);
            this.actionBar.setMenuOffsetSuppressed(true);
            this.f0.setForegroundAlpha(U1);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.Y.getLayoutParams();
            layoutParams2.width = (int) pl.T1(pl.O(100.0f), this.a.getMeasuredWidth() / this.c2, U1);
            layoutParams2.height = (int) pl.T1(pl.O(100.0f), (this.Q1 + f7) / this.c2, U1);
            W1();
            this.Y.requestLayout();
            y09Var = this.w0;
            if (y09Var != null) {
            }
            K3();
            az8Var = this.d1;
            if (az8Var == null) {
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        bs5 bs5Var = this.r0;
        if (bs5Var != null) {
            bs5Var.h(i, i2, intent);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        wx8 wx8Var;
        zna znaVar;
        if (super.onBackPressed(z)) {
            wx8 wx8Var2 = this.O;
            if (wx8Var2 == null || (znaVar = wx8Var2.L0) == null || !znaVar.o0) {
                if (wx8Var2 == null || !wx8Var2.s0()) {
                    if (this.N4 == -1 || (wx8Var = this.O) == null || !wx8Var.F1) {
                        return this.actionBar.isEnabled();
                    }
                    if (z) {
                        wx8Var.F(true);
                    }
                } else if (z) {
                    if (!this.O.i0()) {
                        this.O.J();
                        return false;
                    }
                    if (getParentActivity() != null && this.visibleDialog == null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.A0, getParentActivity());
                        String M0 = ag6.M0(2131745950, null);
                        qd qdVar = alertDialog$Builder.a;
                        qdVar.S = M0;
                        qdVar.U = ag6.M0(2131745951, null);
                        alertDialog$Builder.j(ag6.M0(2131751363, null), new sv8(this, (byte) 6));
                        alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                        showDialog(qdVar);
                        TextView textView = (TextView) qdVar.c(-1);
                        if (textView != null) {
                            jwb.X(textView, lvb.q7, this.A0);
                            return false;
                        }
                    }
                }
            } else if (z) {
                F3();
                return false;
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        UndoView undoView = this.M;
        if (undoView != null) {
            undoView.d(0, true);
        }
        super.onBecomeFullyHidden();
        this.v6 = false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        View view;
        super.onBecomeFullyVisible();
        n4();
        this.v6 = true;
        N1();
        if (!this.J0 || this.r5 || (view = this.fragmentView) == null) {
            return;
        }
        this.r5 = true;
        this.Y4 = true;
        view.requestLayout();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        View m;
        super.onConfigurationChanged(configuration);
        wx8 wx8Var = this.O;
        if (wx8Var != null) {
            wx8Var.onConfigurationChanged(configuration);
        }
        p2();
        if (this.o2 && this.q2 && (m = this.c.m(0)) != null) {
            this.a.scrollBy(0, m.getTop() - d2());
        }
        View view = this.fragmentView;
        if (view == null) {
            return;
        }
        view.getViewTreeObserver().addOnPreDrawListener(new gb(this, (byte) 10));
    }

    /* JADX WARN: Code restructure failed: missing block: B:173:0x0535, code lost:
    
        if (((gta) r0.getSubtitleTextView()).getLeftDrawable() != null) goto L191;
     */
    /* JADX WARN: Removed duplicated region for block: B:280:0x088d  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0877  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AnimatorSet onCustomTransitionAnimation(boolean z, Runnable runnable) {
        org.telegram.ui.ActionBar.a aVar;
        s7 s7Var;
        fz8 fz8Var;
        s7 s7Var2;
        Object obj;
        r6 r6Var;
        s7 j;
        String str;
        long j2;
        float f;
        float f2;
        float f3;
        boolean z2;
        TLRPC.Chat chat;
        rl3 rl3Var;
        jk3 jk3Var;
        if (!this.J0) {
            f4();
            if (this.J1 != 0 && this.M1 && !this.q2 && !this.N1) {
                ImageView imageView = this.j0;
                if (imageView != null) {
                    imageView.setAlpha(1.0f);
                }
                ImageView imageView2 = this.i0;
                if (imageView2 != null) {
                    imageView2.setAlpha(1.0f);
                }
                ImageView imageView3 = this.l0;
                if (imageView3 != null) {
                    imageView3.setAlpha(1.0f);
                    this.l0.setScaleX(1.0f);
                    this.l0.setScaleY(1.0f);
                }
                ImageView imageView4 = this.k0;
                if (imageView4 != null) {
                    imageView4.setAlpha(1.0f);
                    this.k0.setScaleX(1.0f);
                    this.k0.setScaleY(1.0f);
                }
                this.l5 = null;
                zo5 zo5Var = this.parentLayout;
                if (zo5Var != null && zo5Var.getFragmentStack().size() >= 2) {
                    Object obj2 = (org.telegram.ui.ActionBar.e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2);
                    if (obj2 instanceof l02) {
                        this.m5 = (l02) obj2;
                    }
                    if (obj2 instanceof qn6) {
                        obj2 = ((qn6) obj2).N;
                    }
                    if ((obj2 instanceof rl3) && (jk3Var = (rl3Var = (rl3) obj2).H3) != null) {
                        qk3 qk3Var = jk3Var.a;
                        if (xq8.A(qk3Var)) {
                            this.l5 = rl3Var;
                            this.m5 = qk3Var;
                        }
                    }
                }
                Object obj3 = this.m5;
                if (obj3 == null || ((org.telegram.ui.ActionBar.e) obj3).getActionBar() == null) {
                    aVar = null;
                } else {
                    aVar = ((org.telegram.ui.ActionBar.e) this.m5).getActionBar();
                    aVar.setSkipDrawChild(true);
                }
                l02 l02Var = this.m5;
                byte b = 0;
                boolean z3 = (l02Var instanceof bw1) && ((bw1) l02Var).e != null;
                if (l02Var != null) {
                    ImageView imageView5 = this.j0;
                    if (imageView5 != null) {
                        if (!(l02Var instanceof bw1) || (chat = ((bw1) l02Var).e) == null || chat.linked_community_id == 0) {
                            imageView5.setTag(null);
                            this.j0.setVisibility(8);
                        } else {
                            imageView5.setTag(1);
                            this.j0.setVisibility(0);
                        }
                    }
                    if (this.m0 != null) {
                        l02 l02Var2 = this.m5;
                        if ((l02Var2 instanceof bw1) && ne2.p0(((bw1) l02Var2).e)) {
                            this.i0.setTag(null);
                            this.i0.setVisibility(8);
                        } else {
                            TLRPC.EncryptedChat encryptedChat = this.E2;
                            if (encryptedChat != null) {
                                this.m0.b(encryptedChat.ttl);
                                this.i0.setTag(1);
                                this.i0.setVisibility(0);
                            } else {
                                TLRPC.UserFull userFull = this.w2;
                                if (userFull != null) {
                                    this.m0.b(userFull.ttl_period);
                                    if (!this.K1 || this.w2.ttl_period == 0) {
                                        this.i0.setTag(null);
                                        this.i0.setVisibility(8);
                                    } else {
                                        this.i0.setTag(1);
                                        this.i0.setVisibility(0);
                                    }
                                } else {
                                    TLRPC.ChatFull chatFull = this.v2;
                                    if (chatFull != null) {
                                        this.m0.b(chatFull.ttl_period);
                                        if (!this.K1 || this.v2.ttl_period == 0) {
                                            this.i0.setTag(null);
                                            this.i0.setVisibility(8);
                                        } else {
                                            this.i0.setTag(1);
                                            this.i0.setVisibility(0);
                                        }
                                    } else {
                                        this.i0.setTag(null);
                                        this.i0.setVisibility(8);
                                    }
                                }
                            }
                        }
                    }
                    h4();
                }
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.setDuration(this.J1 == 2 ? 250L : 180L);
                this.a.setLayerType(2, null);
                if (z) {
                    this.k6 = 0.0f;
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.r.getLayoutParams();
                    s7Var = null;
                    layoutParams.rightMargin = (int) ((pl.p * (-21.0f)) + pl.M(8.0f));
                    this.r.setLayoutParams(layoutParams);
                    if (this.J1 != 2) {
                        j2 = 0;
                        int ceil = (int) Math.ceil((pl.p * 21.0f) + (pl.q.x - pl.M(117.0f)));
                        float measureText = (this.f.getPaint().measureText(this.f.getText().toString()) * 1.12f) + this.f.getSideDrawablesSize();
                        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
                        if (ceil < measureText) {
                            f = 1.0f;
                            str = "avatarAnimationProgress";
                            layoutParams2.width = (int) Math.ceil(r3 / 1.12f);
                        } else {
                            f = 1.0f;
                            str = "avatarAnimationProgress";
                            layoutParams2.width = -2;
                        }
                        this.f.setLayoutParams(layoutParams2);
                        this.S1 = d2();
                    } else {
                        str = "avatarAnimationProgress";
                        j2 = 0;
                        f = 1.0f;
                        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
                        layoutParams3.width = (int) ((pl.q.x - pl.M(32.0f)) / 1.38f);
                        this.f.setLayoutParams(layoutParams3);
                    }
                    this.fragmentView.setBackgroundColor(0);
                    setAvatarAnimationProgress(0.0f);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(ObjectAnimator.ofFloat(this, str, 0.0f, 1.0f));
                    x89 x89Var = this.s;
                    if (x89Var != null && x89Var.getTag() == null) {
                        this.s.setScaleX(0.2f);
                        this.s.setScaleY(0.2f);
                        this.s.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.s, (Property<x89, Float>) View.SCALE_X, f));
                        arrayList.add(ObjectAnimator.ofFloat(this.s, (Property<x89, Float>) View.SCALE_Y, f));
                        arrayList.add(ObjectAnimator.ofFloat(this.s, (Property<x89, Float>) View.ALPHA, f));
                    }
                    bx8 bx8Var = this.v0;
                    if (bx8Var != null && this.J1 == 2) {
                        bx8Var.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.v0, (Property<bx8, Float>) View.ALPHA, f));
                    }
                    if (this.J1 == 2) {
                        this.s0 = Y1(this.f0.getImageReceiver());
                        this.f.setTextColor(-1);
                        this.r.setTextColor(-1275068417);
                        this.actionBar.K(1090519039, false);
                        yy8 yy8Var = this.G6;
                        if (yy8Var != null) {
                            yy8Var.a(603979775);
                        }
                        ny8 ny8Var = this.N;
                        ny8Var.F = true;
                        ny8Var.setVisibility(0);
                    }
                    byte b2 = this.J1;
                    ot1 ot1Var = this.f;
                    if (b2 == 2) {
                        ot1Var.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.f, (Property<ot1, Float>) View.ALPHA, f));
                    } else {
                        ot1Var.setAlpha(f);
                    }
                    if (this.v0 != null) {
                        long a = a();
                        bx8 bx8Var2 = this.v0;
                        if (a > j2) {
                            bx8Var2.setAlpha(0.0f);
                            f2 = 1.0f;
                            arrayList.add(ObjectAnimator.ofFloat(this.v0, (Property<bx8, Float>) View.ALPHA, 1.0f));
                        } else {
                            f2 = 1.0f;
                            bx8Var2.setAlpha(1.0f);
                            this.v0.setFragmentTransitionProgress(0.0f);
                            arrayList.add(ObjectAnimator.ofFloat(this.v0, "fragmentTransitionProgress", 1.0f));
                        }
                    } else {
                        f2 = 1.0f;
                    }
                    y09 y09Var = this.w0;
                    if (y09Var != null) {
                        y09Var.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.w0, (Property<y09, Float>) View.ALPHA, f2));
                    }
                    if (this.i0.getTag() != null) {
                        arrayList.add(ObjectAnimator.ofFloat(this.i0, (Property<ImageView, Float>) View.ALPHA, 1.0f, 0.0f));
                        arrayList.add(ObjectAnimator.ofFloat(this.i0, (Property<ImageView, Float>) View.SCALE_X, 0.85f, 0.0f));
                        arrayList.add(ObjectAnimator.ofFloat(this.i0, (Property<ImageView, Float>) View.SCALE_Y, 0.85f, 0.0f));
                    }
                    if (this.j0.getTag() != null) {
                        arrayList.add(ObjectAnimator.ofFloat(this.j0, (Property<ImageView, Float>) View.ALPHA, 1.0f, 0.0f));
                        arrayList.add(ObjectAnimator.ofFloat(this.j0, (Property<ImageView, Float>) View.SCALE_X, 1.0f, 0.0f));
                        arrayList.add(ObjectAnimator.ofFloat(this.j0, (Property<ImageView, Float>) View.SCALE_Y, 1.0f, 0.0f));
                    }
                    if (this.l0.getTag() != null) {
                        arrayList.add(ObjectAnimator.ofFloat(this.l0, (Property<ImageView, Float>) View.ALPHA, 1.0f, 0.0f));
                        arrayList.add(ObjectAnimator.ofFloat(this.l0, (Property<ImageView, Float>) View.SCALE_X, 1.0f, 0.0f));
                        arrayList.add(ObjectAnimator.ofFloat(this.l0, (Property<ImageView, Float>) View.SCALE_Y, 1.0f, 0.0f));
                    }
                    if (this.k0.getTag() != null) {
                        arrayList.add(ObjectAnimator.ofFloat(this.k0, (Property<ImageView, Float>) View.ALPHA, 1.0f, 0.0f));
                        arrayList.add(ObjectAnimator.ofFloat(this.k0, (Property<ImageView, Float>) View.SCALE_X, 1.0f, 0.0f));
                        arrayList.add(ObjectAnimator.ofFloat(this.k0, (Property<ImageView, Float>) View.SCALE_Y, 1.0f, 0.0f));
                    }
                    if (this.M0 && (this.f1 != j2 || z3)) {
                        this.Q0.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.Q0, (Property<usa, Float>) View.ALPHA, 1.0f));
                    }
                    if (this.N0) {
                        this.R0.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.R0, (Property<usa, Float>) View.ALPHA, 1.0f));
                    }
                    if (this.O0) {
                        this.S0.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.S0, (Property<usa, Float>) View.ALPHA, 1.0f));
                    }
                    if (this.Y0.getTag() != null) {
                        this.Y0.setAlpha(0.0f);
                        f3 = 1.0f;
                        arrayList.add(ObjectAnimator.ofFloat(this.Y0, (Property<ImageView, Float>) View.ALPHA, 1.0f));
                    } else {
                        f3 = 1.0f;
                    }
                    yw8 yw8Var = this.f0;
                    if (yw8Var != null) {
                        yw8Var.setCrossfadeProgress(f3);
                        arrayList.add(ObjectAnimator.ofFloat(this.f0, xx8.h0, 0.0f));
                    }
                    l02 l02Var3 = this.m5;
                    if (l02Var3 != null) {
                        t92 q = l02Var3.q();
                        if (q != null) {
                            p92 p92Var = q.e;
                            rl3 rl3Var2 = this.l5;
                            View D = (rl3Var2 == null || rl3Var2.getFragmentView() == null) ? this.m5.D() : this.l5.getFragmentView();
                            RectF rectF = this.l6;
                            this.k6 = pqc.c(p92Var, D, rectF) ? rectF.left : 0.0f;
                            if (q.getSubtitleTextView() instanceof gta) {
                            }
                        }
                        if (!q.T[0] && !r2(q)) {
                            z2 = false;
                            setAvatarAnimationProgress(0.0f);
                        }
                        View subtitleTextView = q.getSubtitleTextView();
                        this.a5 = subtitleTextView;
                        this.b5 = ((this.m5 instanceof bw1) || subtitleTextView == null) ? 0.0f : this.r.getPaddingLeft() - this.a5.getPaddingLeft();
                        this.Z.invalidate();
                        this.r.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.r, (Property<ax8, Float>) View.ALPHA, 1.0f));
                        z2 = true;
                        setAvatarAnimationProgress(0.0f);
                    } else {
                        z2 = false;
                    }
                    if (!z2) {
                        byte b3 = this.J1;
                        ax8 ax8Var = this.r;
                        if (b3 == 2) {
                            ax8Var.setAlpha(0.0f);
                            arrayList.add(ObjectAnimator.ofFloat(this.r, (Property<ax8, Float>) View.ALPHA, 1.0f));
                        } else {
                            ax8Var.setAlpha(1.0f);
                        }
                    }
                    animatorSet.playTogether(arrayList);
                } else {
                    s7Var = null;
                    this.S1 = this.Q1;
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(ObjectAnimator.ofFloat(this, "avatarAnimationProgress", 1.0f, 0.0f));
                    x89 x89Var2 = this.s;
                    if (x89Var2 != null) {
                        arrayList2.add(ObjectAnimator.ofFloat(x89Var2, (Property<x89, Float>) View.SCALE_X, 0.2f));
                        arrayList2.add(ObjectAnimator.ofFloat(this.s, (Property<x89, Float>) View.SCALE_Y, 0.2f));
                        arrayList2.add(ObjectAnimator.ofFloat(this.s, (Property<x89, Float>) View.ALPHA, 0.0f));
                    }
                    if (this.J1 == 2) {
                        arrayList2.add(ObjectAnimator.ofFloat(this.f, (Property<ot1, Float>) View.ALPHA, 0.0f));
                    }
                    bx8 bx8Var3 = this.v0;
                    if (bx8Var3 != null) {
                        if (this.i1 > 0) {
                            arrayList2.add(ObjectAnimator.ofFloat(bx8Var3, (Property<bx8, Float>) View.ALPHA, 0.0f));
                        } else {
                            arrayList2.add(ObjectAnimator.ofFloat(bx8Var3, "fragmentTransitionProgress", 0.0f));
                        }
                    }
                    y09 y09Var2 = this.w0;
                    if (y09Var2 != null) {
                        arrayList2.add(ObjectAnimator.ofFloat(y09Var2, (Property<y09, Float>) View.ALPHA, 0.0f));
                    }
                    if (this.i0.getTag() != null) {
                        this.i0.setAlpha(0.0f);
                        arrayList2.add(ObjectAnimator.ofFloat(this.i0, (Property<ImageView, Float>) View.ALPHA, 0.0f, 1.0f));
                        arrayList2.add(ObjectAnimator.ofFloat(this.i0, (Property<ImageView, Float>) View.SCALE_X, 0.0f, 0.85f));
                        arrayList2.add(ObjectAnimator.ofFloat(this.i0, (Property<ImageView, Float>) View.SCALE_Y, 0.0f, 0.85f));
                    }
                    if (this.j0.getTag() != null) {
                        this.j0.setAlpha(0.0f);
                        arrayList2.add(ObjectAnimator.ofFloat(this.j0, (Property<ImageView, Float>) View.ALPHA, 0.0f, 1.0f));
                        arrayList2.add(ObjectAnimator.ofFloat(this.j0, (Property<ImageView, Float>) View.SCALE_X, 0.0f, 1.0f));
                        arrayList2.add(ObjectAnimator.ofFloat(this.j0, (Property<ImageView, Float>) View.SCALE_Y, 0.0f, 1.0f));
                    }
                    if (this.l0.getTag() != null) {
                        this.l0.setAlpha(0.0f);
                        arrayList2.add(ObjectAnimator.ofFloat(this.l0, (Property<ImageView, Float>) View.ALPHA, 0.0f, 1.0f));
                        arrayList2.add(ObjectAnimator.ofFloat(this.l0, (Property<ImageView, Float>) View.SCALE_X, 0.0f, 1.0f));
                        arrayList2.add(ObjectAnimator.ofFloat(this.l0, (Property<ImageView, Float>) View.SCALE_Y, 0.0f, 1.0f));
                    }
                    if (this.k0.getTag() != null) {
                        this.k0.setAlpha(0.0f);
                        arrayList2.add(ObjectAnimator.ofFloat(this.k0, (Property<ImageView, Float>) View.ALPHA, 0.0f, 1.0f));
                        arrayList2.add(ObjectAnimator.ofFloat(this.k0, (Property<ImageView, Float>) View.SCALE_X, 0.0f, 1.0f));
                        arrayList2.add(ObjectAnimator.ofFloat(this.k0, (Property<ImageView, Float>) View.SCALE_Y, 0.0f, 1.0f));
                    }
                    if (this.M0 && (this.f1 != 0 || z3)) {
                        this.Q0.setAlpha(1.0f);
                        arrayList2.add(ObjectAnimator.ofFloat(this.Q0, (Property<usa, Float>) View.ALPHA, 0.0f));
                    }
                    if (this.N0) {
                        this.R0.setAlpha(1.0f);
                        arrayList2.add(ObjectAnimator.ofFloat(this.R0, (Property<usa, Float>) View.ALPHA, 0.0f));
                    }
                    if (this.O0) {
                        this.S0.setAlpha(1.0f);
                        arrayList2.add(ObjectAnimator.ofFloat(this.S0, (Property<usa, Float>) View.ALPHA, 0.0f));
                    }
                    ImageView imageView6 = this.Y0;
                    if (imageView6 != null) {
                        arrayList2.add(ObjectAnimator.ofFloat(imageView6, (Property<ImageView, Float>) View.ALPHA, imageView6.getAlpha(), 0.0f));
                    }
                    yw8 yw8Var2 = this.f0;
                    if (yw8Var2 != null) {
                        arrayList2.add(ObjectAnimator.ofFloat(yw8Var2, xx8.h0, 1.0f));
                    }
                    org.telegram.ui.ActionBar.e eVar = this.parentLayout.getFragmentStack().size() > 1 ? (org.telegram.ui.ActionBar.e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2) : null;
                    if (eVar instanceof bw1) {
                        bw1 bw1Var = (bw1) eVar;
                        rr1 rr1Var = bw1Var.p1;
                        pl.L(rr1Var, new bc8((Object) this, (Object) rr1Var, (Object) bw1Var, (byte) 13));
                        View subtitleTextView2 = rr1Var.getSubtitleTextView();
                        if (((subtitleTextView2 instanceof gta) && ((gta) subtitleTextView2).getLeftDrawable() != null) || rr1Var.T[0] || r2(rr1Var)) {
                            this.a5 = rr1Var.getSubtitleTextView();
                            this.Z.invalidate();
                            arrayList2.add(ObjectAnimator.ofFloat(this.r, (Property<ax8, Float>) View.ALPHA, 0.0f));
                            animatorSet.playTogether(arrayList2);
                            fz8Var = this.H6;
                            if (fz8Var != null) {
                                fz8Var.animate().alpha(0.0f).setDuration(200L).setInterpolator(j63.h).start();
                            }
                        }
                        if (this.J1 == 2) {
                            arrayList2.add(ObjectAnimator.ofFloat(this.r, (Property<ax8, Float>) View.ALPHA, 0.0f));
                        }
                        animatorSet.playTogether(arrayList2);
                        fz8Var = this.H6;
                        if (fz8Var != null) {
                        }
                    } else {
                        l02 l02Var4 = this.m5;
                        if (l02Var4 != null && l02Var4.q() != null) {
                            t92 q2 = this.m5.q();
                            pl.L(q2, new ro8(this, q2, (byte) 20));
                            if (r2(q2)) {
                                View subtitleTextView3 = q2.getSubtitleTextView();
                                this.a5 = subtitleTextView3;
                                this.b5 = ((this.m5 instanceof bw1) || subtitleTextView3 == null) ? 0.0f : this.r.getPaddingLeft() - this.a5.getPaddingLeft();
                                this.Z.invalidate();
                                arrayList2.add(ObjectAnimator.ofFloat(this.r, (Property<ax8, Float>) View.ALPHA, 0.0f));
                                animatorSet.playTogether(arrayList2);
                                fz8Var = this.H6;
                                if (fz8Var != null) {
                                }
                            }
                        }
                        if (this.J1 == 2) {
                        }
                        animatorSet.playTogether(arrayList2);
                        fz8Var = this.H6;
                        if (fz8Var != null) {
                        }
                    }
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new fw8(this, b));
                animatorSet.playTogether(ofFloat);
                if (this.P0 == null || (obj = this.m5) == null || (r6Var = ((org.telegram.ui.ActionBar.e) obj).getActionBar().F) == null || (j = r6Var.j(32)) == null || j.getVisibility() != 0) {
                    s7Var2 = s7Var;
                } else {
                    j.setAlpha(0.0f);
                    if (z) {
                        this.P0.setVisibility(0);
                    }
                    this.P0.setTag(j);
                    s7Var2 = j;
                }
                animatorSet.addListener(new b22(this, aVar, s7Var2, runnable, (byte) 4));
                animatorSet.setInterpolator(this.J1 == 2 ? j63.f : new DecelerateInterpolator());
                pl.f3(new nt(animatorSet, (byte) 1), 50L);
                return animatorSet;
            }
        }
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        pw8 pw8Var = this.a;
        if (pw8Var != null) {
            pw8Var.l1();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x044b  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0459  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0452  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onFragmentCreate() {
        long e;
        tpa tpaVar;
        my8 my8Var;
        this.e1 = this.arguments.getLong("user_id", 0L);
        this.f1 = this.arguments.getLong("chat_id", 0L);
        this.g1 = this.arguments.getLong("topic_id", 0L);
        this.h1 = this.arguments.getBoolean("saved", false);
        this.r1 = this.arguments.getBoolean("similar", false);
        this.q1 = this.g1 != 0;
        this.E1 = this.arguments.getLong("ban_chat_id", 0L);
        this.e5 = this.arguments.getInt("report_reaction_message_id", 0);
        this.f5 = this.arguments.getLong("report_reaction_from_dialog_id", 0L);
        this.h5 = this.arguments.getBoolean("show_add_to_contacts", true);
        this.i5 = nd8.i(this.arguments.getString("vcard_phone"), false);
        this.j5 = this.arguments.getString("vcard_first_name");
        this.k5 = this.arguments.getString("vcard_last_name");
        this.l1 = this.arguments.getBoolean("reportSpam", false);
        this.s1 = this.arguments.getBoolean("my_profile", false);
        this.t1 = this.arguments.getBoolean("open_gifts", false);
        this.v1 = this.arguments.getBoolean("open_gifts_upgradable", false);
        this.u1 = this.arguments.getInt("open_gifts_collection", 0);
        this.x1 = this.arguments.getBoolean("open_common", false);
        this.y1 = this.arguments.getInt("open_story_album_id", -1);
        this.J0 = this.arguments.getBoolean("hasMainTabs", false);
        if (!this.n1) {
            boolean z = this.arguments.getBoolean("expandPhoto", false);
            this.n1 = z;
            if (z) {
                this.l2 = 1.0f;
                this.o1 = true;
            }
        }
        if (this.e1 == 0) {
            if (this.f1 != 0) {
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.f1));
                this.F2 = M0;
                if (M0 == null) {
                    CountDownLatch countDownLatch = new CountDownLatch(1);
                    getMessagesStorage().a.b(new ro8(this, countDownLatch, (byte) 21));
                    try {
                        countDownLatch.await();
                    } catch (Exception e2) {
                        ef4.g(e2, true);
                    }
                    if (this.F2 != null) {
                        getMessagesController().b4(this.F2, true);
                    }
                }
                g54 g54Var = this.Y1;
                if (g54Var != null) {
                    g54Var.i();
                }
                if (this.F2.megagroup) {
                    a2(true);
                } else {
                    this.C1 = null;
                }
                getNotificationCenter().b(this, rt7.V);
                getNotificationCenter().b(this, rt7.i1);
                getNotificationCenter().b(this, rt7.x2);
                getNotificationCenter().b(this, rt7.d1);
                getNotificationCenter().b(this, rt7.s3);
                rt7.e().b(this, rt7.G5);
                this.D2 = new ArrayList();
                c4(true);
                if (this.v2 == null) {
                    this.v2 = getMessagesController().N0(this.f1);
                }
                if (ne2.T(this.F2)) {
                    getMessagesController().e3(this.classGuid, this.f1, true);
                } else if (this.v2 == null) {
                    this.v2 = getMessagesStorage().F0(this.f1, false, null, false, false, 0);
                }
                P3();
                e = getUserConfig().e();
                if (this.e1 != e) {
                }
                this.s1 = true;
                tpaVar = this.R;
                if (tpaVar != null) {
                    tpaVar.b(this);
                    this.R = null;
                    tpaVar = null;
                }
                if (tpaVar == null) {
                }
                tpaVar.y.add(this);
                getNotificationCenter().b(this, 2);
                getNotificationCenter().b(this, 1);
                getNotificationCenter().b(this, rt7.s);
                getNotificationCenter().b(this, rt7.u);
                getNotificationCenter().b(this, rt7.v5);
                getNotificationCenter().b(this, rt7.F1);
                getNotificationCenter().b(this, rt7.e0);
                getNotificationCenter().b(this, rt7.A5);
                getNotificationCenter().b(this, rt7.K5);
                getNotificationCenter().b(this, rt7.l3);
                getNotificationCenter().b(this, rt7.k5);
                getNotificationCenter().b(this, rt7.B3);
                getNotificationCenter().b(this, rt7.F3);
                getNotificationCenter().b(this, rt7.G3);
                getNotificationCenter().b(this, rt7.A1);
                getNotificationCenter().b(this, rt7.i3);
                getNotificationCenter().b(this, rt7.J3);
                getNotificationCenter().b(this, rt7.Z3);
                getNotificationCenter().b(this, rt7.a4);
                rt7.e().b(this, rt7.n4);
                f4();
                my8Var = this.d;
                if (my8Var != null) {
                }
                if (this.arguments.containsKey("preload_messages")) {
                }
                if (this.e1 != 0) {
                    getConnectionsManager().sendRequest(new TL_account.getPassword(), new dw8(this, (byte) 5));
                }
                setBulletinDelegate(new ty(this, (byte) 17));
                if (this.e1 != 0) {
                    getMessagesController().R0(null);
                }
                n3();
                this.O6 = !this.J0 ? pl.M(72.0f) : 0;
                this.P6 = this.J0 ? pl.M(64.0f) : 0;
                return true;
            }
            return false;
        }
        long j = this.arguments.getLong("dialog_id", 0L);
        this.i1 = j;
        if (j != 0) {
            this.E2 = getMessagesController().a1(Integer.valueOf((int) (this.i1 & 4294967295L)));
        }
        g54 g54Var2 = this.Y1;
        if (g54Var2 != null) {
            g54Var2.i();
        }
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e1));
        if (X1 != null) {
            getNotificationCenter().b(this, rt7.N);
            getNotificationCenter().b(this, rt7.u1);
            getNotificationCenter().b(this, rt7.c0);
            getNotificationCenter().b(this, rt7.a0);
            getNotificationCenter().b(this, rt7.i0);
            getNotificationCenter().b(this, rt7.F0);
            getNotificationCenter().b(this, rt7.G0);
            getNotificationCenter().b(this, rt7.m0);
            rt7.e().b(this, rt7.C4);
            this.k1 = getMessagesController().z0.indexOfKey(this.e1) >= 0;
            if (X1.bot) {
                this.s2 = true;
                sw6 mediaDataController = getMediaDataController();
                long j2 = X1.id;
                mediaDataController.J0(j2, j2, true, this.classGuid, null);
            }
            this.w2 = getMessagesController().Y1(this.e1);
            getMessagesController().f3(getMessagesController().X1(Long.valueOf(this.e1)), this.classGuid, true, null);
            this.C1 = null;
            if (bjc.D(X1)) {
                bs5 bs5Var = new bs5(0, true, true);
                this.r0 = bs5Var;
                bs5Var.I = true;
                bs5Var.a = this;
                bs5Var.b = this;
                getMediaDataController().z();
                getMessagesController().l3();
                getMessagesController().o3(this.classGuid, getUserConfig().f(), true);
            }
            this.c5 = this.arguments.getInt("actionBarColor", 0);
            e = getUserConfig().e();
            if ((this.e1 != e || this.i1 == e) && !this.s1) {
                this.s1 = true;
            }
            tpaVar = this.R;
            if (tpaVar != null && tpaVar.s != this.g1) {
                tpaVar.b(this);
                this.R = null;
                tpaVar = null;
            }
            if (tpaVar == null) {
                tpaVar = new tpa(this);
                this.R = tpaVar;
            }
            tpaVar.y.add(this);
            getNotificationCenter().b(this, 2);
            getNotificationCenter().b(this, 1);
            getNotificationCenter().b(this, rt7.s);
            getNotificationCenter().b(this, rt7.u);
            getNotificationCenter().b(this, rt7.v5);
            getNotificationCenter().b(this, rt7.F1);
            getNotificationCenter().b(this, rt7.e0);
            getNotificationCenter().b(this, rt7.A5);
            getNotificationCenter().b(this, rt7.K5);
            getNotificationCenter().b(this, rt7.l3);
            getNotificationCenter().b(this, rt7.k5);
            getNotificationCenter().b(this, rt7.B3);
            getNotificationCenter().b(this, rt7.F3);
            getNotificationCenter().b(this, rt7.G3);
            getNotificationCenter().b(this, rt7.A1);
            getNotificationCenter().b(this, rt7.i3);
            getNotificationCenter().b(this, rt7.J3);
            getNotificationCenter().b(this, rt7.Z3);
            getNotificationCenter().b(this, rt7.a4);
            rt7.e().b(this, rt7.n4);
            f4();
            my8Var = this.d;
            if (my8Var != null) {
                my8Var.f();
            }
            if (this.arguments.containsKey("preload_messages")) {
                getMessagesController().r0(this.e1, 0, null);
            }
            if (this.e1 != 0 && bjc.D(getMessagesController().X1(Long.valueOf(this.e1)))) {
                getConnectionsManager().sendRequest(new TL_account.getPassword(), new dw8(this, (byte) 5));
            }
            setBulletinDelegate(new ty(this, (byte) 17));
            if (this.e1 != 0 && bjc.D(getMessagesController().X1(Long.valueOf(this.e1))) && !this.s1) {
                getMessagesController().R0(null);
            }
            n3();
            this.O6 = !this.J0 ? pl.M(72.0f) : 0;
            this.P6 = this.J0 ? pl.M(64.0f) : 0;
            return true;
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        wx8 wx8Var = this.O;
        if (wx8Var != null) {
            wx8Var.P0();
        }
        tpa tpaVar = this.R;
        if (tpaVar != null) {
            tpaVar.b(this);
        }
        tpa tpaVar2 = this.R;
        if (tpaVar2 != null) {
            tpaVar2.y.remove(this);
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, rt7.s);
        getNotificationCenter().n(this, rt7.u);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, rt7.v5);
        getNotificationCenter().n(this, rt7.F1);
        getNotificationCenter().n(this, rt7.e0);
        getNotificationCenter().n(this, rt7.A5);
        getNotificationCenter().n(this, rt7.K5);
        getNotificationCenter().n(this, rt7.l3);
        getNotificationCenter().n(this, rt7.k5);
        getNotificationCenter().n(this, rt7.B3);
        getNotificationCenter().n(this, rt7.F3);
        getNotificationCenter().n(this, rt7.G3);
        getNotificationCenter().n(this, rt7.A1);
        getNotificationCenter().n(this, rt7.i3);
        getNotificationCenter().n(this, rt7.J3);
        getNotificationCenter().n(this, rt7.Z3);
        getNotificationCenter().n(this, rt7.a4);
        rt7.e().n(this, rt7.n4);
        zw8 zw8Var = this.o0;
        if (zw8Var != null) {
            zw8Var.K();
        }
        oz8 oz8Var = this.n0;
        if (oz8Var != null) {
            oz8Var.c();
        }
        this.f6 = null;
        if (this.e1 != 0) {
            getNotificationCenter().n(this, rt7.u1);
            getNotificationCenter().n(this, rt7.N);
            getNotificationCenter().n(this, rt7.c0);
            getNotificationCenter().n(this, rt7.a0);
            getNotificationCenter().n(this, rt7.i0);
            getNotificationCenter().n(this, rt7.F0);
            getNotificationCenter().n(this, rt7.G0);
            getNotificationCenter().n(this, rt7.m0);
            rt7.e().n(this, rt7.C4);
            getMessagesController().j1.remove(Long.valueOf(this.e1));
        } else if (this.f1 != 0) {
            rt7.e().n(this, rt7.G5);
            getNotificationCenter().n(this, rt7.s3);
            getNotificationCenter().n(this, rt7.V);
            getNotificationCenter().n(this, rt7.i1);
            getNotificationCenter().n(this, rt7.x2);
            getNotificationCenter().n(this, rt7.d1);
        }
        yw8 yw8Var = this.f0;
        if (yw8Var != null) {
            yw8Var.setImageDrawable(null);
        }
        bs5 bs5Var = this.r0;
        if (bs5Var != null) {
            bs5Var.c();
        }
        dx8 dx8Var = this.Z4;
        if (dx8Var != null) {
            dx8Var.c();
        }
        cz8 cz8Var = this.z2;
        if (cz8Var != null && this.y2) {
            cz8Var.b(true);
            this.z2 = null;
        }
        i71 i71Var = this.D5;
        if (i71Var != null) {
            this.D5 = null;
            pl.e3(i71Var);
        }
        setBulletinDelegate(null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        koa koaVar;
        super.onPause();
        UndoView undoView = this.M;
        if (undoView != null) {
            undoView.d(0, true);
        }
        bs5 bs5Var = this.r0;
        if (bs5Var != null) {
            bs5Var.i();
        }
        g54 g54Var = this.Y1;
        if (g54Var != null) {
            g54Var.g();
        }
        wx8 wx8Var = this.O;
        if (wx8Var == null || (koaVar = wx8Var.W) == null) {
            return;
        }
        koaVar.e = false;
        if (koaVar.c != null) {
            koaVar.a.onPause();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        boolean z;
        boolean z2;
        bs5 bs5Var = this.r0;
        if (bs5Var != null) {
            bs5Var.j(i, strArr, iArr);
        }
        if (i != 101 && i != 102) {
            if (i != 103 || this.F2 == null) {
                return;
            }
            int i2 = 0;
            while (true) {
                if (i2 >= iArr.length) {
                    z2 = true;
                    break;
                } else {
                    if (iArr[i2] != 0) {
                        z2 = false;
                        break;
                    }
                    i2++;
                }
            }
            if (iArr.length <= 0 || !z2) {
                psc.h(getParentActivity(), null, i);
                return;
            } else {
                psc.l(this.F2, null, getMessagesController().g1(this.f1, false, null) == null, null, getParentActivity(), this, getAccountInstance());
                return;
            }
        }
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e1));
        if (X1 == null) {
            return;
        }
        int i3 = 0;
        while (true) {
            if (i3 >= iArr.length) {
                z = true;
                break;
            } else {
                if (iArr[i3] != 0) {
                    z = false;
                    break;
                }
                i3++;
            }
        }
        if (iArr.length <= 0 || !z) {
            psc.h(getParentActivity(), null, i);
            return;
        }
        boolean z3 = i == 102;
        TLRPC.UserFull userFull = this.w2;
        psc.m(X1, z3, userFull != null && userFull.video_calls_available, getParentActivity(), this.w2, getAccountInstance());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        TLRPC.User X1;
        fx8 fx8Var;
        super.onResume();
        wx8 wx8Var = this.O;
        if (wx8Var != null) {
            wx8Var.e1 = true;
            joa joaVar = wx8Var.K;
            if (joaVar != null) {
                joaVar.f();
            }
            opa opaVar = wx8Var.N;
            if (opaVar != null) {
                opaVar.f();
            }
            ppa ppaVar = wx8Var.M;
            if (ppaVar != null) {
                ppaVar.X(false);
            }
            for (int i = 0; i < wx8Var.n0.length; i++) {
                wx8Var.P(i);
            }
            koa koaVar = wx8Var.W;
            if (koaVar != null) {
                koaVar.e = true;
                if (koaVar.c != null) {
                    koaVar.a.onResume();
                }
            }
        }
        p2();
        my8 my8Var = this.d;
        if (my8Var != null) {
            this.X4 = true;
            my8Var.f();
        }
        if (!((ActionBarLayout) this.parentLayout).w() && (fx8Var = this.U) != null && fx8Var.getVisibility() == 0) {
            this.U.setVisibility(8);
            this.U.setBackground(null);
        }
        bs5 bs5Var = this.r0;
        if (bs5Var != null) {
            bs5Var.k();
            setParentActivityTitle(ag6.M0(2131745167, null));
        }
        e4(true);
        View view = this.fragmentView;
        if (view != null) {
            view.getViewTreeObserver().addOnPreDrawListener(new gb(this, (byte) 10));
        }
        ot1 ot1Var = this.f;
        if (ot1Var != null) {
            setParentActivityTitle(ot1Var.getText());
        }
        if (this.e1 != 0 && (X1 = getMessagesController().X1(Long.valueOf(this.e1))) != null && X1.photo == null && this.Q1 >= d2()) {
            this.k2.cancel();
            float[] fArr = this.n2;
            fArr[0] = 1.0f;
            fArr[1] = 0.0f;
            o3(1.0f);
            this.o0.setVisibility(8);
            this.Q1 = d2();
            this.p2 = false;
            this.c.g1(0, d2() - this.a.getPaddingTop());
        }
        g54 g54Var = this.Y1;
        if (g54Var != null) {
            g54Var.a();
        }
        Y3();
        O2(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            this.z0.setColor(lvb.v0(lvb.i6, this.A0));
            G3();
            j4();
            B1();
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        nsa nsaVar;
        if (z && (nsaVar = this.simpleActionBar) != null) {
            nsaVar.setAlpha(1.0f);
        }
        if (z) {
            if (!z2) {
                byte b = this.J1;
                if (b != 0 && this.M1) {
                    if (b == 1) {
                        this.l2 = 0.0f;
                        p2b p2bVar = this.T;
                        if (p2bVar != null) {
                            p2bVar.setParentExpanded(0.0f);
                        }
                        rv8 rv8Var = this.a0;
                        if (rv8Var != null) {
                            rv8Var.setParentExpanded(0.0f);
                        }
                        q3(0.0f);
                        l19 l19Var = this.c0;
                        if (l19Var != null) {
                            l19Var.setParentExpanded(0.0f);
                        }
                    }
                    this.G1 = false;
                    G1();
                    if (this.I1) {
                        L1(true);
                    }
                }
                if (!this.r5) {
                    this.r5 = true;
                    this.Y4 = true;
                    this.fragmentView.requestLayout();
                }
            }
            getNotificationCenter().j(this.T4);
            fx8 fx8Var = this.U;
            if (fx8Var != null && fx8Var.getVisibility() == 0) {
                this.U.setVisibility(8);
                this.U.setBackground(null);
            }
        }
        this.H1 = false;
        I1();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        super.onTransitionAnimationProgress(z, f);
        fx8 fx8Var = this.U;
        if (fx8Var == null || fx8Var.getVisibility() != 0) {
            return;
        }
        fx8 fx8Var2 = this.U;
        if (z) {
            fx8Var2.setAlpha(1.0f - f);
        } else {
            fx8Var2.setAlpha(f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        ImageView imageView;
        rv8 rv8Var;
        super.onTransitionAnimationStart(z, z2);
        this.i6 = z;
        if (z && (rv8Var = this.a0) != null) {
            ArrayList arrayList = rv8Var.a;
            if (rv8Var.F == 6) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ov8 ov8Var = (ov8) arrayList.get(i);
                    u89 u89Var = ov8Var.k;
                    if (u89Var != null) {
                        if (ov8Var.a == 15) {
                            u89Var.I(14);
                        } else {
                            u89Var.I(0);
                        }
                        ov8Var.k.start();
                    }
                }
            }
        }
        if (!z && (imageView = this.P0) != null && imageView.getTag() != null && (this.P0.getTag() instanceof s7)) {
            ((s7) this.P0.getTag()).setAlpha(1.0f);
        }
        if (z ? !z2 : z2) {
            if (this.J1 != 0 && this.M1 && !this.q2) {
                this.G1 = true;
                if (!z) {
                    float[] fArr = this.f6;
                    if (fArr == null) {
                        fArr = new float[14];
                        this.f6 = fArr;
                    }
                    this.F1 = this.Q1;
                    fArr[0] = this.Y.getScaleX();
                    this.f6[1] = this.Y.getTranslationX();
                    this.f6[2] = this.Y.getTranslationY();
                    rv8 rv8Var2 = this.a0;
                    if (rv8Var2 != null) {
                        this.f6[3] = rv8Var2.getAlpha();
                    }
                    y09 y09Var = this.w0;
                    if (y09Var != null) {
                        float[] fArr2 = this.f6;
                        fArr2[4] = y09Var.e;
                        fArr2[5] = y09Var.f;
                    }
                    if (this.G6 != null) {
                        this.f6[6] = r0.getAlpha();
                    }
                    this.f6[7] = this.f.getScaleX();
                    this.f6[8] = this.f.getTranslationY();
                    this.f6[9] = this.r.getTranslationY();
                    this.f6[10] = this.f.getLayoutParams().width;
                    float[] fArr3 = this.f6;
                    fArr3[11] = this.d2;
                    fArr3[12] = this.f.getTranslationX();
                    this.f6[13] = this.r.getTranslationX();
                    ok5 ok5Var = this.I6;
                    if (ok5Var != null) {
                        ok5Var.f(true);
                    }
                }
            }
        }
        if (z) {
            if (this.r0 != null) {
                this.T4 = getNotificationCenter().p(new int[]{rt7.r, rt7.s, rt7.Y, rt7.Z, rt7.G0, rt7.w4}, this.T4, true);
            } else {
                this.T4 = getNotificationCenter().p(new int[]{rt7.r, rt7.s, rt7.Y, rt7.Z, rt7.w4}, this.T4, true);
            }
            if (!z2 && getParentActivity() != null) {
                this.d5 = getParentActivity().getWindow().getNavigationBarColor();
            }
        }
        this.H1 = true;
        I1();
    }

    public final void p2() {
        Point point = new Point();
        getParentActivity().getWindowManager().getDefaultDisplay().getSize(point);
        this.o2 = point.x > point.y;
    }

    public final boolean q2() {
        if (this.F2 != null) {
            return getMessagesController().m2(this.F2);
        }
        kh7 messagesController = getMessagesController();
        TLRPC.UserFull userFull = this.w2;
        messagesController.getClass();
        return kh7.Q2(userFull);
    }

    public final void q3(float f) {
        this.P5 = f;
        iz8 iz8Var = this.O5;
        if (iz8Var != null) {
            iz8Var.b(f);
        }
        W3();
    }

    @Override // ll3
    public final boolean r(rl3 rl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, f7c f7cVar) {
        long j = ((zj7) arrayList.get(0)).a;
        Bundle l = zt2.l("scrollToTopOnResume", true);
        if (uh3.B(j)) {
            l.putInt("enc_id", (int) (4294967295L & j));
        } else if (uh3.D(j)) {
            l.putLong("user_id", j);
        } else if (uh3.y(j)) {
            l.putLong("chat_id", -j);
        }
        if (!getMessagesController().C(l, rl3Var, null, null)) {
            return false;
        }
        rt7 notificationCenter = getNotificationCenter();
        int i3 = rt7.s;
        notificationCenter.n(this, i3);
        getNotificationCenter().k(i3, new Object[0]);
        presentFragment(new bw1(l), true);
        removeSelfFromStack();
        getSendMessagesHelper().q0(iea.g(getMessagesController().X1(Long.valueOf(this.e1)), j, null, null, null, null, z2, i, i2));
        if (!TextUtils.isEmpty(charSequence)) {
            kea.Z(k5.a(this.currentAccount), charSequence, j, 0L, z2, i, i2);
        }
        return true;
    }

    public final boolean r2(t92 t92Var) {
        l02 l02Var = this.m5;
        if (((l02Var instanceof bw1) && !((bw1) l02Var).x4) || !(t92Var.getSubtitleTextView() instanceof gta)) {
            return false;
        }
        return !TextUtils.equals(((gta) t92Var.getSubtitleTextView()).getText() != null ? r3.toString() : null, this.r.getText() != null ? this.r.getText().toString() : null);
    }

    public final void r3(TLRPC.ChatFull chatFull) {
        TLRPC.ChatFull chatFull2;
        TLRPC.ChatFull chatFull3;
        this.v2 = chatFull;
        if (chatFull != null) {
            long j = chatFull.migrated_from_chat_id;
            if (j != 0 && this.m1 == 0) {
                this.m1 = -j;
                getMediaDataController().g0(this.m1, this.classGuid, this.g1);
            }
        }
        wx8 wx8Var = this.O;
        if (wx8Var != null) {
            wx8Var.setChatInfo(this.v2);
        }
        zw8 zw8Var = this.o0;
        if (zw8Var != null && !this.q1) {
            zw8Var.setChatInfo(this.v2);
        }
        bx8 bx8Var = this.v0;
        if (bx8Var != null && (chatFull3 = this.v2) != null) {
            bx8Var.setStories(chatFull3.stories);
        }
        y09 y09Var = this.w0;
        if (y09Var != null) {
            y09Var.a();
        }
        yw8 yw8Var = this.f0;
        if (yw8Var != null) {
            yw8Var.setHasStories(N2());
        }
        U1();
        if (this.f1 != 0) {
            boolean z = e21.a;
            boolean z2 = (getMessagesController().O3() || (chatFull2 = this.v2) == null || !chatFull2.stargifts_available) ? false : true;
            this.T0.Q(38, z2);
            rv8 rv8Var = this.a0;
            if (rv8Var != null) {
                rv8Var.o(3, z2);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        bs5 bs5Var = this.r0;
        if (bs5Var != null) {
            bs5Var.f = bundle.getString("path");
        }
    }

    public final boolean s2() {
        return (this.r0 == null || this.s1) ? false : true;
    }

    public final void s3(TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible) {
        TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2;
        if (this.Z == null || (tL_emojiStatusCollectible2 = this.L6) == tL_emojiStatusCollectible) {
            return;
        }
        if (tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible == null || tL_emojiStatusCollectible2.collectible_id != tL_emojiStatusCollectible.collectible_id) {
            this.L6 = tL_emojiStatusCollectible;
            ok5 ok5Var = this.I6;
            byte b = 1;
            if (ok5Var != null) {
                ok5Var.f(true);
            }
            if (tL_emojiStatusCollectible == null || TextUtils.isEmpty(tL_emojiStatusCollectible.slug)) {
                return;
            }
            this.K6 = null;
            this.I6 = new ok5(getParentActivity(), 3);
            this.J6 = lvb.v(tL_emojiStatusCollectible.center_color | (-16777216), lvb.p1(0.5f, tL_emojiStatusCollectible.pattern_color | (-16777216)));
            this.I6.setPadding(pl.M(4.0f), 0, pl.M(4.0f), pl.M(2.0f));
            this.I6.k(lvb.p1(0.5f, tL_emojiStatusCollectible.text_color | (-16777216)));
            this.Z.addView(this.I6, j0f.c(24.0f, -1));
            this.I6.v(9.33f);
            ok5 ok5Var2 = this.I6;
            Typeface o = pl.o();
            ok5Var2.I.x(o);
            ok5Var2.K.setTypeface(o);
            this.I6.u(tL_emojiStatusCollectible.title);
            ok5 ok5Var3 = this.I6;
            ok5Var3.d = -1L;
            ok5Var3.n(5.66f, 2.66f, 5.66f, 2.66f);
            ok5 ok5Var4 = this.I6;
            ok5Var4.getClass();
            ok5Var4.E = pl.O(4.0f);
            ok5Var4.F = pl.O(2.66f);
            this.I6.s();
            this.I6.r(16.0f);
            this.I6.w();
            this.I6.setOnClickListener(new gw8(this, tL_emojiStatusCollectible.slug, b));
            if (this.Q1 < pl.M(82.0f)) {
                this.K6 = Boolean.FALSE;
                this.I6.setAlpha(0.0f);
            }
            K3();
            ok5 ok5Var5 = this.I6;
            Objects.requireNonNull(ok5Var5);
            pl.f3(new ch(ok5Var5, (byte) 7), 6000L);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        bs5 bs5Var = this.r0;
        if (bs5Var == null || (str = bs5Var.f) == null) {
            return;
        }
        bundle.putString("path", str);
    }

    public void setAvatarAnimationProgress(float f) {
        int v0;
        int v02;
        int v03;
        this.l2 = f;
        this.T1 = f;
        I1();
        nsa nsaVar = this.simpleActionBar;
        if (nsaVar != null) {
            nsaVar.setAlpha(f);
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.getBackButton().setTranslationX(pl.T1(k2(pl.M(2.0f), 2, this.actionBar.getBackButton()), pl.M(2.0f), f));
        }
        if (this.J1 == 2) {
            this.f0.setProgressToExpand(f);
            rv8 rv8Var = this.a0;
            if (rv8Var != null) {
                rv8Var.setParentExpanded(f);
            }
            q3(f);
            l19 l19Var = this.c0;
            if (l19Var != null) {
                l19Var.setParentExpanded(f);
            }
            p2b p2bVar = this.T;
            if (p2bVar != null) {
                p2bVar.setParentExpanded(f);
            }
            H3();
            a4();
        }
        this.a.setAlpha(f);
        this.a.setTranslationX(pl.M(48.0f) - (pl.M(48.0f) * f));
        if (this.J1 != 2 || (v0 = this.s0) == 0) {
            if (this.e1 == 0) {
                if (ne2.S(this.currentAccount, this.f1)) {
                    boolean z = this.F2.megagroup;
                }
            }
            hvb hvbVar = this.A0;
            int[][] iArr = pc0.L;
            v0 = lvb.v0(lvb.a7, hvbVar);
        }
        int i = this.c5;
        if (i == 0) {
            i = lvb.v0(lvb.s8, this.A0);
        }
        this.d1.setBackgroundColor(mo2.f(f, mo2.o(i, 0), v0));
        e0c e0cVar = this.m0;
        int f2 = mo2.f(f, i, v0);
        e0cVar.k = true;
        e0cVar.b.setColor(f2);
        if (this.n6 != null) {
            v02 = -1;
        } else {
            if (this.e1 == 0) {
                if (ne2.S(this.currentAccount, this.f1)) {
                    boolean z2 = this.F2.megagroup;
                }
            }
            hvb hvbVar2 = this.A0;
            int[][] iArr2 = pc0.L;
            v02 = lvb.v0(lvb.g8, hvbVar2);
        }
        this.actionBar.L(mo2.f(this.T1, lvb.v0(lvb.v8, this.A0), v02), false);
        int v04 = this.n6 == null ? lvb.v0(lvb.mi, this.A0) : -1;
        int v05 = lvb.v0(lvb.A8, this.A0);
        ot1 ot1Var = this.f;
        if (ot1Var != null && this.J1 != 2) {
            ot1Var.setTextColor(mo2.f(f, v05, v04));
        }
        boolean[] zArr = this.K0;
        if (zArr[0]) {
            v03 = lvb.v0(lvb.si, this.A0);
        } else {
            if (this.e1 == 0) {
                if (ne2.S(this.currentAccount, this.f1)) {
                    boolean z3 = this.F2.megagroup;
                }
            }
            hvb hvbVar3 = this.A0;
            int[][] iArr3 = pc0.L;
            v03 = lvb.v0(lvb.h8, hvbVar3);
        }
        int v06 = lvb.v0(zArr[0] ? lvb.pa : lvb.B8, this.A0);
        ax8 ax8Var = this.r;
        if (ax8Var != null && this.J1 != 2) {
            ax8Var.setTextColor(mo2.f(f, v06, A1(v03, Boolean.valueOf(zArr[0]))));
        }
        this.Q1 = this.S1 * f;
        long j = this.e1;
        if (j == 0) {
            j = this.f1;
        }
        hvb hvbVar4 = this.A0;
        int[][] iArr4 = pc0.L;
        int v07 = lvb.v0(lvb.p8[pc0.d(j)], hvbVar4);
        long j2 = this.e1;
        if (j2 == 0) {
            j2 = this.f1;
        }
        int c = pc0.c(j2);
        if (v07 != c) {
            this.q0.g(mo2.f(f, c, v07));
            this.f0.invalidate();
        }
        int i2 = this.d5;
        if (i2 != 0) {
            setNavigationBarColor(mo2.f(f, i2, getNavigationBarColor()));
        }
        this.d1.invalidate();
        O2(true);
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        gy8 gy8Var = this.j6;
        if (gy8Var != null) {
            gy8Var.invalidate();
        }
        if (a() > 0) {
            yw8 yw8Var = this.f0;
            if (yw8Var != null) {
                yw8Var.setProgressToStoriesInsets(this.T1);
            }
            bx8 bx8Var = this.v0;
            if (bx8Var != null) {
                bx8Var.setProgressToStoriesInsets(this.T1);
            }
            y09 y09Var = this.w0;
            if (y09Var != null) {
                y09Var.setProgressToStoriesInsets(this.T1);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setParentLayout(zo5 zo5Var) {
        super.setParentLayout(zo5Var);
        g54 g54Var = this.Y1;
        if (g54Var != null) {
            g54Var.g();
            this.Y1 = null;
        }
        if (zo5Var == null || zo5Var.getParentActivity() == null) {
            return;
        }
        this.Y1 = new g54(zo5Var.getParentActivity().getWindow(), new sv8(this, (byte) 0));
    }

    @Override // ll3
    public final boolean t(rl3 rl3Var) {
        return false;
    }

    public final void t2() {
        boolean z;
        TLRPC.Document document;
        if (this.b0 == null) {
            if (MediaController.z().R0 != null && MediaController.z().R0.a == this.currentAccount && MediaController.z().R0.b == a()) {
                this.b0 = MediaController.z().R0;
            } else {
                fh7 fh7Var = new fh7(this.currentAccount, a());
                this.b0 = fh7Var;
                TLRPC.UserFull userFull = this.w2;
                if (userFull != null && (document = userFull.saved_music) != null) {
                    ArrayList arrayList = fh7Var.c;
                    arrayList.clear();
                    fh7Var.b();
                    arrayList.add(0, fh7Var.d(document));
                }
            }
        }
        if (this.b0.c.isEmpty()) {
            return;
        }
        if (MediaController.z().R0 == this.b0 && MediaController.z().H((e97) this.b0.c.get(0))) {
            z = true;
        } else {
            MediaController.z().k();
            z = false;
        }
        MediaController.z().R0 = this.b0;
        MediaController.z().S0.clear();
        MediaController.z().S0.addAll(this.b0.c);
        if (!z) {
            MediaController.z().V((e97) this.b0.c.get(0));
        }
        showDialog(new g30(getParentActivity(), this.A0));
    }

    public final void t3(boolean z) {
        Drawable t = this.f0.getImageReceiver().t();
        String str = null;
        if (t instanceof ykc) {
            this.f0.w(null, null, t);
            return;
        }
        if (t instanceof tm) {
            tm tmVar = (tm) t;
            this.f0.w(null, null, tmVar);
            if (z) {
                tmVar.f(this.f0);
                return;
            }
            return;
        }
        lr5 D = this.o0.D(0);
        if (D != null && D.p == 2) {
            str = "avatar";
        }
        this.f0.w(D, str, t);
    }

    @Override // roa
    public final boolean u() {
        return this.i6;
    }

    public final void u2(float f, float f2, int i) {
        byte b = 0;
        switch (i) {
            case 0:
                boolean z = this.q1;
                if (!z) {
                    if (this.e1 == 0) {
                        if (this.f1 != 0) {
                            if (!ne2.c0(getMessagesController().M0(Long.valueOf(this.f1)))) {
                                if (!V1()) {
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", this.f1);
                                    if (getMessagesController().C(bundle, this, null, null)) {
                                        presentFragment(new bw1(bundle), false);
                                        break;
                                    }
                                }
                            } else {
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", this.f1);
                                if (getMessagesController().C(bundle2, this, null, null)) {
                                    presentFragment(new bw1(bundle2), false);
                                    break;
                                }
                            }
                        }
                    } else {
                        b3();
                        break;
                    }
                } else if (z) {
                    V1();
                    break;
                }
                break;
            case 1:
                V2(this.a0, f, f2, true);
                break;
            case 2:
                c3();
                break;
            case 3:
                T2();
                break;
            case 4:
                W2();
                break;
            case 5:
            case 10:
            case 11:
                S2(false);
                break;
            case 6:
                S2(true);
                break;
            case 7:
                U2(true);
                break;
            case 8:
                di9.A0(a(), this);
                break;
            case 9:
                L2(false);
                break;
            case 12:
                getMessagesController().a4.edit().putBoolean("story_keep", true).apply();
                qd qdVar = new qd(3, this.A0, getParentActivity());
                qdVar.q(200L);
                kh7.s1(this.currentAccount).O1().j(a(), new d75(this, qdVar, (byte) 22), true, this.A0);
                break;
            case 13:
                R2(true);
                break;
            case 14:
                Y2();
                break;
            case 15:
                TLRPC.User f3 = getUserConfig().f();
                if (f3 != null) {
                    ny5 K = ny5.K(this, this.a0);
                    K.w = false;
                    K.i = (byte) 3;
                    K.b(R.drawable.msg_qrcode, ag6.M0(2131746174, null), new ha6(this, (byte) 27), false);
                    K.b(R.drawable.msg_copy, ag6.M0(2131746352, null), new nw8(f3, b), false);
                    K.b(R.drawable.msg_edit, ag6.M0(2131746294, null), new ha6(this, (byte) 28), false);
                    K.n0 = true;
                    K.d0(f - pl.M(8.0f), this.a0.getMeasuredHeight() - pl.M(16.0f));
                    K.c0();
                    break;
                }
                break;
            case 16:
                presentFragment(new UserInfoActivity());
                break;
            case 17:
                presentFragment(new nia(null));
                break;
        }
    }

    @Override // pn6
    public final void v() {
        this.a.C0(0);
    }

    public final /* synthetic */ void v2(Context context, long j, TL_payments.connectedBotStarRef connectedbotstarref) {
        int i = this.currentAccount;
        if (connectedbotstarref == null) {
            oh1.J0(context, i, this.w2.starref_program, getUserConfig().e(), this.A0, false);
        } else {
            oh1.K0(context, i, connectedbotstarref, j, this.A0);
        }
    }

    public final void w2(Boolean bool) {
        long j = this.e1;
        if (j == 0) {
            long j2 = this.f1;
            j = j2 != 0 ? -j2 : this.i1;
        }
        long j3 = j;
        boolean booleanValue = bool.booleanValue();
        int i = this.currentAccount;
        if (booleanValue) {
            kh7.s1(i).U(this.f5, j3);
        } else {
            kh7.s1(i).f0(this.f5, this.e5, j3);
        }
        this.e5 = 0;
        Z3(false, false);
        b31 b31Var = new b31(getParentActivity(), this.A0);
        b31Var.h(R.raw.chats_infotip, new String[0]);
        b31Var.b.setText(ag6.M0(2131746078, null));
        c41.b0(this).b(b31Var, 1500).j();
    }

    public final void w3(ey8 ey8Var) {
        if (this.o5 == ey8Var) {
            return;
        }
        this.o5 = ey8Var;
        pl.e0(this.a, new xv8(this, (byte) 0));
    }

    @Override // as5
    public final boolean x() {
        return false;
    }

    public final void x2(ii2[] ii2VarArr) {
        TLRPC.TL_messages_reportReaction tL_messages_reportReaction = new TLRPC.TL_messages_reportReaction();
        tL_messages_reportReaction.user_id = getMessagesController().o1(this.e1);
        tL_messages_reportReaction.peer = getMessagesController().j1(this.f5);
        tL_messages_reportReaction.id = this.e5;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_reportReaction, new ng2((byte) 4));
        ii2 ii2Var = ii2VarArr[0];
        if (ii2Var != null && ii2Var.b()) {
            getMessagesController().d0(-this.f5, getMessagesController().X1(Long.valueOf(this.e1)));
        }
        this.e5 = 0;
        Z3(false, false);
        c41.b0(this).E(this.A0).j();
    }

    public final void x3(CharSequence charSequence) {
        this.c6 = charSequence;
        d4();
    }

    public final void y2(Context context, long j, View view, int i, float f, float f2) {
        TLRPC.User X1;
        my8 my8Var;
        if (getParentActivity() != null) {
            this.a.G0();
            if (i == this.T3) {
                TLRPC.User X12 = getMessagesController().X1(Long.valueOf(this.e1));
                TLRPC.UserFull userFull = this.w2;
                if (userFull != null && userFull.starref_program != null) {
                    long e = getUserConfig().e();
                    ju0.g(this.currentAccount).f(getParentActivity(), e, this.e1, new bcc((Object) this, (Object) context, e, (byte) 7));
                    return;
                } else {
                    if (X12 == null || !X12.bot_can_edit) {
                        return;
                    }
                    presentFragment(new cc(this.e1));
                    return;
                }
            }
            byte b = 1;
            if (i == this.R3) {
                boolean z = !getMessagesController().p2(j, this.g1, null);
                getNotificationsController().G(j, this.g1, z);
                c41.A(this, z, null).j();
                P3();
                int i2 = this.R3;
                if (i2 < 0 || (my8Var = this.d) == null) {
                    return;
                }
                my8Var.g(i2);
                return;
            }
            if (i == this.a4) {
                TLRPC.User X13 = getMessagesController().X1(Long.valueOf(this.e1));
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", X13.id);
                bundle.putBoolean("addContact", true);
                bundle.putString("phone", this.i5);
                bundle.putString("first_name_card", this.j5);
                bundle.putString("last_name_card", this.k5);
                yv2 yv2Var = new yv2(bundle, this.A0);
                yv2Var.P = new mw8(this, X13);
                presentFragment(yv2Var);
                return;
            }
            if (i == this.X3) {
                TextView textView = (TextView) rj.f0(getParentActivity(), ag6.M0(2131751465, null), ag6.M0(2131751549, null), ag6.M0(2131751548, null), ag6.M0(2131751555, null), new xv8(this, b), this.A0, false).c(-1);
                if (textView != null) {
                    jwb.X(textView, lvb.q7, null);
                    return;
                }
                return;
            }
            byte b2 = 9;
            byte b3 = 2;
            if (i == this.Y3) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.A0, getParentActivity());
                String M0 = ag6.M0(2131745883, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                qdVar.U = ag6.M0(2131745904, null);
                TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(-this.f5));
                ii2[] ii2VarArr = new ii2[1];
                if (M02 != null && ne2.w(2, M02)) {
                    LinearLayout linearLayout = new LinearLayout(getParentActivity());
                    linearLayout.setOrientation(1);
                    ii2 ii2Var = new ii2(1, this.A0, getParentActivity());
                    ii2VarArr[0] = ii2Var;
                    ii2Var.setBackgroundDrawable(lvb.L0(false));
                    ii2VarArr[0].e(ag6.M0(2131753712, null), "", true, false, false);
                    ii2VarArr[0].setPadding(ag6.a0 ? pl.M(16.0f) : pl.M(8.0f), 0, ag6.a0 ? pl.M(8.0f) : pl.M(16.0f), 0);
                    linearLayout.addView(ii2VarArr[0], j0f.o(-1, -2));
                    ii2VarArr[0].setOnClickListener(new re(ii2VarArr, (byte) 4));
                    alertDialog$Builder.n(linearLayout);
                }
                alertDialog$Builder.j(ag6.M0(2131745902, null), new ue8((Object) this, (Object) ii2VarArr, (byte) 12));
                alertDialog$Builder.g(ag6.M0(2131752562, null), new ab8(b2));
                TextView textView2 = (TextView) alertDialog$Builder.o().c(-1);
                if (textView2 != null) {
                    jwb.X(textView2, lvb.q7, null);
                    return;
                }
                return;
            }
            if (i == this.u4) {
                Bundle bundle2 = new Bundle();
                bundle2.putInt("chat_id", (int) (this.i1 & 4294967295L));
                presentFragment(new cq5(bundle2));
                return;
            }
            if (i == this.t4) {
                showDialog(rj.S(getParentActivity(), this.E2, this.A0).a);
                return;
            }
            if (i == this.O3) {
                V2(view, f, f2, false);
                return;
            }
            if (i == this.O4) {
                getMessagesController().u5(null, this.e1);
                if (c41.a(this)) {
                    c41.d(this, false).j();
                    return;
                }
                return;
            }
            if (i == this.b4) {
                ir0.a(this, this.currentAccount, getMessagesController().X1(Long.valueOf(this.e1)));
                return;
            }
            if (i == this.d4) {
                try {
                    this.actionBar.getActionBarMenuOnItemClick().b(9);
                    return;
                } catch (Exception e2) {
                    ef4.g(e2, true);
                    return;
                }
            }
            if (i == this.V3) {
                Y2();
                return;
            }
            if (i == this.W3) {
                di9.A0(a(), this);
                return;
            }
            if (i >= this.x4 && i < this.y4) {
                boolean isEmpty = this.D2.isEmpty();
                TLRPC.ChatFull chatFull = this.v2;
                g(!isEmpty ? chatFull.participants.participants.get(((Integer) this.D2.get(i - this.x4)).intValue()) : chatFull.participants.participants.get(i - this.x4), false, false, view);
                return;
            }
            if (i == this.z4) {
                Z2();
                return;
            }
            if (i == this.M3) {
                g3(f, f2, i, view);
                return;
            }
            if (i == this.o4) {
                if (this.F2 != null) {
                    showDialog(new oq2(this, this.F2.linked_community_id, null, null));
                    return;
                } else {
                    if (this.e1 == 0 || (X1 = getMessagesController().X1(Long.valueOf(this.e1))) == null) {
                        return;
                    }
                    showDialog(new oq2(this, X1.linked_community_id, null, null));
                    return;
                }
            }
            if (i == this.J3) {
                if (this.v2.location instanceof TLRPC.TL_channelLocation) {
                    gh6 gh6Var = new gh6(5);
                    long j2 = this.f1;
                    TLRPC.TL_channelLocation tL_channelLocation = (TLRPC.TL_channelLocation) this.v2.location;
                    gh6Var.m0 = -j2;
                    gh6Var.H0 = tL_channelLocation;
                    presentFragment(gh6Var);
                    return;
                }
                return;
            }
            if (i == this.P4) {
                U2(false);
                return;
            }
            if (i == this.A4) {
                Bundle bundle3 = new Bundle();
                bundle3.putLong("chat_id", this.f1);
                bundle3.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                rh2 rh2Var = new rh2(bundle3);
                rh2Var.B0(this.v2);
                presentFragment(rh2Var);
                return;
            }
            if (i == this.B4) {
                presentFragment(new pv0(this.f1));
                return;
            }
            if (i == this.C4) {
                Bundle bundle4 = new Bundle();
                bundle4.putLong("chat_id", this.f1);
                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                rh2 rh2Var2 = new rh2(bundle4);
                rh2Var2.B0(this.v2);
                presentFragment(rh2Var2);
                return;
            }
            if (i == this.D4) {
                this.S0.performClick();
                return;
            }
            if (i == this.E4) {
                presentFragment(new zt0(0, this.e1));
                return;
            }
            if (i == this.F4) {
                presentFragment(new zt0(1, this.e1));
                return;
            }
            if (i == this.G4) {
                Bundle bundle5 = new Bundle();
                bundle5.putLong("chat_id", this.f1);
                bundle5.putBoolean("start_from_monetization", true);
                presentFragment(new c9b(bundle5));
                return;
            }
            if (i == this.J4) {
                Bundle bundle6 = new Bundle();
                bundle6.putLong("chat_id", this.f1);
                bundle6.putInt(TeXSymbolParser.TYPE_ATTR, 0);
                rh2 rh2Var3 = new rh2(bundle6);
                rh2Var3.B0(this.v2);
                presentFragment(rh2Var3);
                return;
            }
            if (i == this.g3) {
                presentFragment(new NotificationsSettingsActivity());
                return;
            }
            if (i == this.i3) {
                PrivacySettingsActivity privacySettingsActivity = new PrivacySettingsActivity();
                TL_account.TL_password tL_password = this.I2;
                privacySettingsActivity.d = tL_password;
                if (tL_password != null) {
                    privacySettingsActivity.B0();
                }
                presentFragment(privacySettingsActivity);
                return;
            }
            if (i == this.j3) {
                presentFragment(new DataSettingsActivity());
                return;
            }
            if (i == this.k3) {
                presentFragment(new ThemeActivity(0));
                return;
            }
            if (i == this.l3) {
                presentFragment(new FiltersSetupActivity());
                return;
            }
            if (i == this.n3) {
                presentFragment(new StickersActivity(0, null));
                return;
            }
            if (i == this.m3) {
                presentFragment(new zc6());
                return;
            }
            if (i == this.o3) {
                presentFragment(new SessionsActivity(0));
                return;
            }
            if (i == this.r3) {
                showDialog(rj.R(this, this.A0));
                return;
            }
            if (i == this.s3) {
                l11.u(getParentActivity(), ag6.M0(2131743834, null));
                return;
            }
            if (i == this.t3) {
                l11.u(getParentActivity(), ag6.M0(2131746457, null));
                return;
            }
            if (i == this.w3) {
                m3(getParentActivity(), false);
                return;
            }
            if (i == this.x3) {
                m3(getParentActivity(), true);
                return;
            }
            if (i == this.y3) {
                ef4.a();
                return;
            }
            if (i == this.z3) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, this.A0, getParentActivity());
                    String M03 = ag6.M0(2131754105, null);
                    qd qdVar2 = alertDialog$Builder2.a;
                    qdVar2.U = M03;
                    qdVar2.S = ag6.M0(R.string.AppName, null);
                    alertDialog$Builder2.j(ag6.M0(2131747505, null), new sv8(this, b3));
                    alertDialog$Builder2.g(ag6.M0(2131752562, null), null);
                    showDialog(qdVar2);
                    return;
                }
                return;
            }
            if (i == this.h3) {
                presentFragment(new LanguageSelectActivity());
                return;
            }
            if (i == this.W2) {
                presentFragment(new wf1(null));
                return;
            }
            if (i == this.X2) {
                presentFragment(new UserInfoActivity());
                return;
            }
            if (i == this.U2) {
                presentFragment(new v8(3));
                return;
            }
            if (i == this.P2) {
                Y2();
                return;
            }
            if (i == this.f4) {
                presentFragment(new PremiumPreviewFragment(0, "settings"));
                return;
            }
            if (i == this.g4) {
                presentFragment(new t6b());
                return;
            }
            if (i == this.h4) {
                presentFragment(new cpb());
                return;
            }
            if (i == this.i4) {
                presentFragment(new PremiumPreviewFragment(1, "settings"));
                return;
            }
            if (i == this.j4) {
                t05.a1(false, ok0.a(this.currentAccount).b());
                return;
            }
            if (i == this.botPermissionLocation) {
                rr0 rr0Var = this.t2;
                if (rr0Var != null) {
                    rr0Var.k(!rr0Var.f(), new ro8(this, view, (byte) 17));
                    return;
                }
                return;
            }
            if (i == this.botPermissionBiometry) {
                sp0 sp0Var = this.u2;
                if (sp0Var != null) {
                    boolean z2 = !sp0Var.e;
                    sp0Var.f = true;
                    sp0Var.e = z2;
                    sp0Var.i();
                    ((dsb) view).setChecked(this.u2.e);
                    return;
                }
                return;
            }
            if (i == this.botPermissionEmojiStatus) {
                dsb dsbVar = (dsb) view;
                dsbVar.setChecked(!dsbVar.d());
                if (this.r4 > 0) {
                    getConnectionsManager().cancelRequest(this.r4, true);
                }
                TL_bots.toggleUserEmojiStatusPermission toggleuseremojistatuspermission = new TL_bots.toggleUserEmojiStatusPermission();
                toggleuseremojistatuspermission.bot = getMessagesController().o1(this.e1);
                boolean d = dsbVar.d();
                toggleuseremojistatuspermission.enabled = d;
                TLRPC.UserFull userFull2 = this.w2;
                if (userFull2 != null) {
                    userFull2.bot_can_manage_emoji_status = d;
                }
                int sendRequest = getConnectionsManager().sendRequest(toggleuseremojistatuspermission, new cq7(this, r0, (byte) 13));
                this.r4 = sendRequest;
                int[] iArr = {sendRequest};
                return;
            }
            if (i == this.P3) {
                this.R4 = !this.R4;
                j3();
                view.requestLayout();
                this.d.g(this.P3);
                int i3 = this.r6;
                if (i3 >= 0) {
                    this.c.g1(i3, this.s6 - this.a.getPaddingTop());
                    return;
                }
                return;
            }
            if (i == this.Q3) {
                d3(false);
                return;
            }
            if (i == this.R2) {
                if (this.w2 != null) {
                    Bundle bundle7 = new Bundle();
                    bundle7.putLong("chat_id", this.w2.personal_channel_id);
                    presentFragment(new bw1(bundle7));
                    return;
                }
                return;
            }
            if (i != this.V2) {
                if (i == this.I3) {
                    R1(i, view);
                    return;
                } else {
                    g3(f, f2, i, view);
                    return;
                }
            }
            fz8 fz8Var = this.H6;
            if ((fz8Var == null || !fz8Var.a()) && !S1(i, view)) {
                nsb nsbVar = (nsb) view;
                if (nsbVar.d.getDrawable() != null) {
                    X2(nsbVar.getImageView());
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void y3(int i) {
        SharedPreferences e1 = kh7.e1();
        if (pl.Q1()) {
            return;
        }
        this.K1 = i != 0;
        this.L1 = i != 0;
        h4();
        if (e1.getBoolean("view_animations", true)) {
            this.J1 = i;
        } else if (i == 2) {
            this.n1 = true;
        }
    }

    public final void z1() {
        org.telegram.ui.ActionBar.a aVar;
        if (this.O == null || (aVar = this.actionBar) == null) {
            return;
        }
        int i = aVar.getOccupyStatusBar() ? pl.m : 0;
        int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i;
        int[] iArr = bqa.v2;
        int y = wx6.y(6.666f, dh0.h(currentActionBarHeight - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()), currentActionBarHeight);
        int g = dh0.g(i) + currentActionBarHeight + y;
        this.a6 = g;
        this.O.m1(y, g, dh0.g(this.Q6), this.Q6 + this.O6);
        this.b6 = pl.M(44.0f) + currentActionBarHeight;
        U3();
        H1();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void z2(int i) {
        boolean z;
        if (i >= 0) {
            Object valueOf = Integer.valueOf(this.U2);
            xy8 xy8Var = this.e;
            if (xy8Var.x) {
                int size = xy8Var.r.size();
                xy8 xy8Var2 = this.e;
                if (i < size) {
                    valueOf = xy8Var2.r.get(i);
                } else {
                    int k = zt2.k(1, i, xy8Var2.r);
                    if (k >= 0 && k < this.e.s.size()) {
                        valueOf = this.e.s.get(k);
                    }
                }
            } else {
                if (!xy8Var.w.isEmpty()) {
                    i--;
                }
                if (i < 0 || i >= this.e.w.size()) {
                    int k2 = zt2.k(1, i, this.e.w);
                    if (k2 >= 0 && k2 < this.e.d.size()) {
                        valueOf = this.e.d.get(k2);
                        z = false;
                        if (!(valueOf instanceof wy8)) {
                            wy8 wy8Var = (wy8) valueOf;
                            zo5 parentLayout = getParentLayout();
                            wy8Var.b.run();
                            pl.h3(parentLayout, wy8Var.c);
                        } else if (valueOf instanceof xg7) {
                            rt7.f(this.currentAccount).k(rt7.e1, this.e.F, ((xg7) valueOf).c);
                        }
                        if (z || valueOf == null) {
                        }
                        this.e.E(valueOf);
                        return;
                    }
                } else {
                    valueOf = this.e.w.get(i);
                }
            }
            z = true;
            if (!(valueOf instanceof wy8)) {
            }
            if (z) {
            }
        }
    }

    public final void z3(TLRPC.UserFull userFull, lz8 lz8Var, cz8 cz8Var) {
        this.w2 = userFull;
        p2b p2bVar = this.T;
        if (p2bVar != null) {
            p2bVar.set(userFull.stars_rating);
        }
        bx8 bx8Var = this.v0;
        if (bx8Var != null) {
            bx8Var.setStories(this.w2.stories);
        }
        y09 y09Var = this.w0;
        if (y09Var != null) {
            y09Var.a();
        }
        yw8 yw8Var = this.f0;
        if (yw8Var != null) {
            yw8Var.setHasStories(N2());
        }
        wx8 wx8Var = this.O;
        if (wx8Var != null) {
            wx8Var.setUserInfo(this.w2);
        }
        lz8 lz8Var2 = this.x2;
        if (lz8Var2 == null) {
            this.x2 = lz8Var;
        } else {
            lz8Var = lz8Var2;
        }
        if (lz8Var == null) {
            lz8Var = new lz8(this.currentAccount);
            this.x2 = lz8Var;
        }
        ha6 ha6Var = new ha6(this, (byte) 23);
        if (lz8Var.c) {
            ha6Var.run();
        } else {
            lz8Var.h.add(ha6Var);
        }
        this.x2.b(this.w2);
        cz8 cz8Var2 = this.z2;
        if (cz8Var2 == null) {
            this.z2 = cz8Var;
        } else {
            cz8Var = cz8Var2;
        }
        boolean z = true;
        if (cz8Var == null) {
            cz8Var = cz8.c(this.currentAccount, this.w2, cz8Var);
            this.z2 = cz8Var;
            this.y2 = cz8Var != null;
        }
        if (cz8Var != null) {
            ha6 ha6Var2 = new ha6(this, (byte) 19);
            if (cz8Var.b) {
                ha6Var2.run();
            } else {
                cz8Var.h.add(ha6Var2);
            }
        }
        usa usaVar = this.T0;
        if (usaVar != null) {
            TL_account.RequirementToContact P2 = getMessagesController().P2(this.e1);
            if (P2 != null && !(P2 instanceof TL_account.requirementToContactEmpty)) {
                z = false;
            }
            usaVar.Q(20, z);
            boolean o2 = o2();
            usa usaVar2 = this.T0;
            if (o2) {
                usaVar2.S(44);
            } else {
                usaVar2.u(44);
            }
        }
    }

    @Override // pn6
    public final void G() {
    }

    @Override // as5
    public final void U() {
    }

    public ProfileActivity(Bundle bundle) {
        this(bundle, null);
    }
}

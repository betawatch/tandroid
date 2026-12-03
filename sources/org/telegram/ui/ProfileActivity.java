package org.telegram.ui;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public class ProfileActivity extends org.telegram.ui.ActionBar.e implements as7, ll3, noa, sr5, ina, en6 {
    public static final RectF Z6 = new RectF();
    public static final int a7 = ol.M(16.0f);
    public stb A0;
    public boolean A1;
    public String A2;
    public int A3;
    public int A4;
    public SpannableStringBuilder A5;
    public boolean A6;
    public byte B0;
    public boolean B1;
    public long B2;
    public int B3;
    public int B4;
    public SpannableStringBuilder B5;
    public float B6;
    public dr5 C0;
    public am6 C1;
    public int C2;
    public int C3;
    public int C4;
    public a61[] C5;
    public float C6;
    public int D0;
    public boolean D1;
    public ArrayList D2;
    public int D3;
    public int D4;
    public h71 D5;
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
    public a61 F5;
    public qx8 F6;
    public bm G;
    public boolean G0;
    public boolean G1;
    public TL_bots.BotInfo G2;
    public int G3;
    public int G4;
    public float G5;
    public xx8 G6;
    public bm H;
    public boolean H0;
    public boolean H1;
    public TLRPC.ChannelParticipant H2;
    public int H3;
    public int H4;
    public View H5;
    public fk5 H6;
    public Drawable I;
    public boolean I0;
    public boolean I1;
    public TL_account.TL_password I2;
    public int I3;
    public int I4;
    public int I5;
    public int I6;
    public d63 J;
    public boolean J0;
    public byte J1;
    public TLRPC.FileLocation J2;
    public int J3;
    public int J4;
    public int J5;
    public Boolean J6;
    public d63 K;
    public final boolean[] K0;
    public boolean K1;
    public TLRPC.FileLocation K2;
    public int K3;
    public int K4;
    public int K5;
    public TLRPC.TL_emojiStatusCollectible K6;
    public iz9 L;
    public boolean L0;
    public boolean L1;
    public dr5 L2;
    public int L3;
    public boolean L4;
    public int L5;
    public int L6;
    public UndoView M;
    public boolean M0;
    public boolean M1;
    public final Rect M2;
    public int M3;
    public boolean M4;
    public lm0 M5;
    public boolean M6;
    public hx8 N;
    public boolean N0;
    public boolean N1;
    public qqb N2;
    public int N3;
    public int N4;
    public final yt8 N5;
    public int N6;
    public qw8 O;
    public boolean O0;
    public boolean O1;
    public int O2;
    public int O3;
    public int O4;
    public ay8 O5;
    public int O6;
    public t8b P;
    public ImageView P0;
    public boolean P1;
    public int P2;
    public int P3;
    public int P4;
    public float P5;
    public int P6;
    public boolean Q;
    public ira Q0;
    public float Q1;
    public int Q2;
    public int Q3;
    public int Q4;
    public int Q5;
    public final x25 Q6;
    public moa R;
    public ira R0;
    public float R1;
    public int R2;
    public int R3;
    public boolean R4;
    public float R5;
    public final im0 R6;
    public boolean S;
    public ira S0;
    public float S1;
    public int S2;
    public int S3;
    public boolean S4;
    public final cn0 S5;
    public bh0 S6;
    public c1b T;
    public ira T0;
    public float T1;
    public int T2;
    public int T3;
    public int T4;
    public aw8 T5;
    public final Paint T6;
    public yv8 U;
    public ira U0;
    public int U1;
    public int U2;
    public int U3;
    public final ArrayList U4;
    public AnimatorSet U5;
    public Drawable U6;
    public l79 V;
    public a8 V0;
    public float V1;
    public int V2;
    public int V3;
    public final ArrayList V4;
    public AnimatorSet V5;
    public Drawable V6;
    public l79 W;
    public a8 W0;
    public ValueAnimator W1;
    public int W2;
    public int W3;
    public byte W4;
    public float W5;
    public Drawable W6;
    public fk5 X;
    public a8 X0;
    public boolean X1;
    public int X2;
    public int X3;
    public boolean X4;
    public boolean X5;
    public mo2 X6;
    public a66 Y;
    public ImageView Y0;
    public f54 Y1;
    public int Y2;
    public int Y3;
    public boolean Y4;
    public final xv8 Y5;
    public final int[] Y6;
    public eu Z;
    public a8 Z0;
    public final HashMap Z1;
    public int Z2;
    public int Z3;
    public wv8 Z4;
    public View Z5;
    public iv8 a;
    public ku8 a0;
    public x70 a1;
    public float a2;
    public int a3;
    public int a4;
    public View a5;
    public int a6;
    public mc9 b;
    public ug7 b0;
    public float b1;
    public float b2;
    public int b3;
    public int b4;
    public float b5;
    public int b6;
    private int botPermissionBiometry;
    private int botPermissionEmojiStatus;
    private int botPermissionLocation;
    public kv8 c;
    public d09 c0;
    public int c1;
    public float c2;
    public int c3;
    public int c4;
    public int c5;
    public CharSequence c6;
    public gx8 d;
    public tx8 d0;
    public sx8 d1;
    public float d2;
    public int d3;
    public int d4;
    public int d5;
    public boolean d6;
    public px8 e;
    public ln e0;
    public long e1;
    public float e2;
    public int e3;
    public int e4;
    public int e5;
    public final vv8 e6;
    public ot1 f;
    public rv8 f0;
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
    public qf5 h0;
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
    public ax8 j6;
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
    public pyb m0;
    public long m1;
    public float m2;
    public int m3;
    public int m4;
    public l02 m5;
    public float m6;
    public String n;
    public gy8 n0;
    public boolean n1;
    public final float[] n2;
    public int n3;
    public int n4;
    public final HashSet n5;
    public pg7 n6;
    public sv8 o0;
    public boolean o1;
    public boolean o2;
    public int o3;
    public int o4;
    public yw8 o5;
    public final SparseIntArray o6;
    public ix8 p0;
    public boolean p1;
    public boolean p2;
    public int p3;
    public int p4;
    public final xv8 p5;
    public int p6;
    public oc0 q0;
    public boolean q1;
    public boolean q2;
    public int q3;
    public int q4;
    public final ew8 q5;
    public AnimatorSet q6;
    public tv8 r;
    public tr5 r0;
    public boolean r1;
    public final Paint r2;
    public int r3;
    public int r4;
    public boolean r5;
    public int r6;
    public o79 s;
    public int s0;
    public boolean s1;
    public boolean s2;
    public int s3;
    public int s4;
    public ow8 s5;
    public int s6;
    public pyb t0;
    public boolean t1;
    public qr0 t2;
    public int t3;
    public int t4;
    public float t5;
    public boolean t6;
    public uz8 u0;
    public int u1;
    public rp0 u2;
    public int u3;
    public int u4;
    public float u5;
    public boolean u6;
    public uv8 v0;
    public boolean v1;
    public TLRPC.ChatFull v2;
    public int v3;
    public int v4;
    public boolean v5;
    public o79 v6;
    public AnimatorSet w;
    public qz8 w0;
    public boolean w1;
    public TLRPC.UserFull w2;
    public int w3;
    public int w4;
    public boolean w5;
    public final int[] w6;
    public Drawable x;
    public View x0;
    public boolean x1;
    public dy8 x2;
    public int x3;
    public int x4;
    public ImageReceiver x5;
    public float x6;
    public Drawable y;
    public final qv8 y0;
    public int y1;
    public boolean y2;
    public int y3;
    public int y4;
    public FrameLayout y5;
    public CharSequence y6;
    public final Paint z0;
    public boolean z1;
    public ux8 z2;
    public int z3;
    public int z4;
    public FrameLayout[] z5;
    public CharSequence z6;

    public ProfileActivity(Bundle bundle, moa moaVar) {
        super(bundle);
        this.h = null;
        this.n = null;
        this.x0 = null;
        this.y0 = new qv8(this, (byte) 0);
        this.z0 = new Paint(1);
        this.K0 = new boolean[1];
        this.b1 = 1.0f;
        this.C1 = new am6();
        this.M1 = true;
        this.N1 = false;
        this.O1 = false;
        this.P1 = false;
        this.R1 = 1.0f;
        this.Z1 = new HashMap();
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
        this.p5 = new xv8(this, (byte) 0);
        this.q5 = new ew8(this);
        this.N5 = new yt8(this, (byte) 1);
        this.R5 = 1.0f;
        this.S5 = new cn0(0, new lu8(this, (byte) 6), j63.h, 380L, true);
        this.Y5 = new xv8(this, (byte) 1);
        this.e6 = new vv8(this, (byte) 2);
        this.f6 = null;
        this.l6 = new RectF();
        this.o6 = new SparseIntArray();
        this.q6 = null;
        this.r6 = -1;
        this.w6 = new int[3];
        this.x6 = -1.0f;
        x25 x25Var = new x25();
        this.Q6 = x25Var;
        im0 im0Var = new im0(x25Var, x25Var, x25Var);
        this.R6 = im0Var;
        this.T6 = new Paint();
        this.Y6 = new int[7];
        this.R = moaVar;
        im0Var.g = new be9(0, false);
    }

    public static void F1(View view, Canvas canvas, RectF rectF, ViewGroup viewGroup) {
        if (view == null || view.getVisibility() != 0 || view.getAlpha() <= 0.0f) {
            return;
        }
        RectF rectF2 = Z6;
        if (zoc.c(view, viewGroup, rectF2) && RectF.intersects(rectF2, rectF)) {
            rl0.b(new js0(view, (byte) 7), canvas, rectF, view, viewGroup, (int) (view.getAlpha() * 255.0f));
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

    public static SpannableStringBuilder P1(String str, int i, stb stbVar) {
        int v0 = xtb.v0(i, stbVar);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        jw8 jw8Var = new jw8(9);
        jw8Var.w = str;
        if (jw8Var.c != null) {
            jw8Var.c = null;
            jw8Var.a();
        }
        jw8Var.f = v0;
        jw8Var.n = false;
        spannableStringBuilder.setSpan(jw8Var, 0, spannableStringBuilder.length(), 0);
        fi4[] fi4VarArr = (fi4[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), fi4.class);
        if (fi4VarArr != null) {
            for (fi4 fi4Var : fi4VarArr) {
                fi4Var.getClass();
                fi4Var.f = xtb.v0(i, stbVar);
                fi4Var.r = i;
                fi4Var.s = stbVar;
                fi4Var.n = true;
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
        pd pdVar = new pd(3, null, activity);
        pdVar.j0 = false;
        pdVar.show();
        Utilities.e.c(new sv6((Object) pdVar, z, (Object) activity, (byte) 16));
    }

    public static void p3(FrameLayout frameLayout, float f) {
        frameLayout.animate().cancel();
        frameLayout.setTranslationY(a7 * f);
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

    public static void v3(ira iraVar, boolean z, boolean z2) {
        if (op8.A(iraVar)) {
            iraVar.Y(z, z2);
        } else if (iraVar != null) {
            iraVar.setVisibility(z ? 0 : 8);
        }
    }

    @Override // en6
    public final b35 A() {
        return getBaseSimpleGlass().f();
    }

    public final int A1(int i, Boolean bool) {
        if (this.n6 == null) {
            return i;
        }
        int v0 = xtb.v0(xtb.s8, this.A0);
        int f = lo2.f(0.5f, this.n6.m(xtb.I.o()), this.n6.n(xtb.I.o()));
        if (xtb.c1(v0)) {
            return xtb.C(xtb.I.o(), v0, f, i, (bool == null || bool.booleanValue()) ? f : xtb.p1(0.7f, f));
        }
        return (bool == null || bool.booleanValue()) ? f : xtb.a(-0.2f, 0.2f, xtb.p1(0.7f, f));
    }

    public final void A2() {
        TLRPC.Document e;
        t31 h;
        if (this.K2 == null) {
            int i = 0;
            if (!this.q1 || getMessagesController().L3()) {
                if (T1()) {
                    return;
                }
                a3(false);
                return;
            }
            ArrayList l = getMessagesController().h4.l(this.f1);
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
                if (j == 0 || (e = dm.e(this.currentAccount, j)) == null || (h = b41.b0(this).h(e, 1, new qu8(this, (byte) 3))) == null) {
                    return;
                }
                h.j();
            }
        }
    }

    public final void A3(View view, float f) {
        if (this.p2) {
            if (this.q2) {
                this.a.A0(0, ((view.getTop() - this.a.getMeasuredWidth()) - X1()) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? ol.m : 0), j63.h);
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

    public final void B1() {
        int f;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar == null || this.f == null || this.d1 == null || this.T0 == null || this.Q0 == null || this.R0 == null || this.S0 == null || this.p0 == null) {
            return;
        }
        float f2 = this.W5;
        xv8 xv8Var = this.Y5;
        xv8Var.getClass();
        xv8Var.b(aVar, f2);
        if (this.W5 > 0.0f || this.l2 <= 0.0f) {
            return;
        }
        ot1 ot1Var = this.f;
        int i = -1;
        if (this.n6 != null) {
            f = -1;
        } else {
            f = lo2.f(this.l2, xtb.v0(xtb.mi, this.A0), -1);
        }
        ot1Var.setTextColor(f);
        org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
        if (this.n6 == null) {
            i = lo2.f(this.l2, xtb.v0(xtb.v8, this.A0), -1);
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
                    getMessagesController().h4(X1, false, false);
                }
            } else {
                getUserConfig().v(X1);
            }
            TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
            ArrayList<TLRPC.PhotoSize> arrayList = tL_photos_photo.photo.sizes;
            TLRPC.PhotoSize x = qe4.x(arrayList, es7.f2, false, null, false);
            TLRPC.PhotoSize x2 = qe4.x(arrayList, 800, false, null, false);
            TLRPC.VideoSize y = tL_photos_photo.photo.video_sizes.isEmpty() ? null : qe4.y(1000, tL_photos_photo.photo.video_sizes);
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
                qe4.H(this.currentAccount);
                File L = qe4.L(x, null, true, true);
                qe4.H(this.currentAccount);
                qe4.L(this.J2, null, true, true).renameTo(L);
                StringBuilder sb = new StringBuilder();
                sb.append(this.J2.volume_id);
                sb.append("_");
                String l = dn9.l(sb, this.J2.local_id, "@50_50");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(x.location.volume_id);
                sb2.append("_");
                cr5.z().P(l, dn9.l(sb2, x.location.local_id, "@50_50"), dr5.m(this.currentAccount, 1, X1));
            }
            if (y != null && str != null) {
                qe4.H(this.currentAccount);
                new File(str).renameTo(qe4.L(y, "mp4", true, true));
            } else if (x2 != null && this.K2 != null) {
                qe4.H(this.currentAccount);
                File L2 = qe4.L(x2, null, true, true);
                qe4.H(this.currentAccount);
                qe4.L(this.K2, null, true, true).renameTo(L2);
            }
            getMessagesController().U0(X1.id);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(X1);
            getMessagesStorage().n1(arrayList2, null, false, true);
            TLRPC.UserFull Y1 = getMessagesController().Y1(this.e1);
            if (Y1 != null) {
                Y1.profile_photo = tL_photos_photo.photo;
                getMessagesStorage().l2(Y1, false);
            }
        }
        this.p2 = (ol.P1() || this.o2 || !this.f0.getImageReceiver().E() || ol.B1()) ? false : true;
        this.J2 = null;
        this.K2 = null;
        sv8 sv8Var = this.o0;
        sv8Var.I0 = true;
        sv8Var.L0 = this.L2;
        sv8Var.r1 = null;
        sv8Var.s1 = null;
        sv8Var.setCreateThumbFromParent(false);
        e4(true);
        C3(false, true);
        getNotificationCenter().k(2, Integer.valueOf(zg7.s5));
        getNotificationCenter().k(es7.j0, new Object[0]);
        getUserConfig().u(true);
    }

    public final void B3() {
        ch0 baseSimpleGlass = getBaseSimpleGlass();
        ay8 ay8Var = new ay8(this.glassEngine, baseSimpleGlass);
        this.O5 = ay8Var;
        sx8 sx8Var = this.d1;
        if (sx8Var != null) {
            int i = sx8Var.I;
            boolean z = sx8Var.c;
            if (ay8Var.i != i || ay8Var.j != z) {
                ay8Var.i = i;
                ay8Var.j = z;
                ay8Var.a();
            }
        }
        this.O5.b(this.P5);
        ku8 ku8Var = this.a0;
        if (ku8Var != null) {
            ku8Var.setGlassFactory(this.O5.c);
        }
        d09 d09Var = this.c0;
        if (d09Var != null) {
            d09Var.setGlassFactory(this.O5.c);
        }
        this.simpleActionBar.setButtonsGlass(this.O5.d);
        this.simpleActionBar.setMenuGlassStroke(false);
        baseSimpleGlass.k(this.s5, this.simpleActionBar, this.A0);
        bra braVar = this.simpleActionBar;
        ay8 ay8Var2 = this.O5;
        im0 im0Var = ay8Var2.e;
        z25 z25Var = ay8Var2.f;
        braVar.B0 = im0Var;
        braVar.C0 = z25Var;
        braVar.setBackground(null);
        this.M5 = i0e.l(this.A0);
        this.simpleActionBar.setButtonsGlassColorProvider(this.N5);
        W3();
        baseSimpleGlass.o = this.S6;
        View view = new View(getParentActivity());
        this.Z5 = view;
        view.setAlpha(0.0f);
        this.s5.getViewTreeObserver().addOnPreDrawListener(new et1(this, (byte) 5));
        this.O.e(this.Z5);
        View view2 = this.Z5;
        view2.setBackground(baseSimpleGlass.b(view2));
        View view3 = new View(getParentActivity());
        this.H5 = view3;
        view3.setBackground(baseSimpleGlass.b(view3));
        ow8 ow8Var = this.s5;
        ow8Var.addView(this.H5, ow8Var.indexOfChild(this.Z), tye.e(-1, 0, 48));
        this.glassEngine.b(this.a);
        this.O.setPagesGlassEngine(this.glassEngine);
        this.O.setOnTopPanelShiftChanged(new w96(this, (byte) 21));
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
                float translationY = this.actionBar.getTranslationY() + (((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + (this.actionBar.getOccupyStatusBar() ? ol.m : 0)) - ol.M(21.0f));
                this.c2 = ol.S1(0.42f, this.f6[0], l);
                this.a2 = ol.S1(this.k6, this.f6[1], l);
                this.b2 = ol.S1(translationY, this.f6[2], l);
                this.d2 = ol.S1(this.f6[11], 0.0f, l);
                this.Y.setScaleX(this.c2);
                this.Y.setScaleY(this.c2);
                this.Y.setTranslationX(this.a2);
                this.Y.setTranslationY(this.b2);
                c1b c1bVar = this.T;
                if (c1bVar != null) {
                    c1bVar.setAlpha(l);
                }
                this.f0.setAlpha(1.0f);
                this.Y.setAlpha(1.0f);
                uv8 uv8Var = this.v0;
                if (uv8Var != null) {
                    uv8Var.invalidate();
                }
                qz8 qz8Var = this.w0;
                if (qz8Var != null) {
                    qz8Var.e = ol.S1(0.0f, this.f6[4], f);
                    this.w0.f = ol.S1(0.0f, this.f6[5], l);
                    qz8 qz8Var2 = this.w0;
                    qz8Var2.h = true;
                    qz8Var2.invalidate();
                }
                qx8 qx8Var = this.F6;
                if (qx8Var != null) {
                    qx8Var.setAlpha((int) ol.S1(0.0f, this.f6[6], l));
                }
                float M = (((this.c2 * 100.0f) / 42.0f) * ol.M(42.0f)) - ol.M(42.0f);
                this.i0.setTranslationX(this.Y.getX() + ol.M(16.0f) + M);
                this.i0.setTranslationY(this.Y.getY() + ol.M(-10.0f) + M);
                this.j0.setTranslationX(this.Y.getX() + ol.M(28.0f) + M);
                this.j0.setTranslationY(this.Y.getY() + ol.M(26.5f) + M);
                this.k0.setTranslationX(this.Y.getX() + ol.M(28.0f) + M);
                this.k0.setTranslationY(this.Y.getY() + ol.M(24.0f) + M);
                this.l0.setTranslationX(this.Y.getX() + ol.M(28.0f) + M);
                this.l0.setTranslationY(this.Y.getY() + ol.M(24.0f) + M);
                float S1 = ol.S1(j2(0), this.f6[7], l);
                float floor = ((float) Math.floor(this.actionBar.getTranslationY() + (((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + (this.actionBar.getOccupyStatusBar() ? ol.m : 0)) - (ol.p * 21.0f)))) + ol.M(1.3f);
                float O = ol.O(22.7f) + floor;
                this.f2 = ol.S1(floor, this.f6[8], l);
                this.h2 = ol.S1(O, this.f6[9], l);
                float M2 = (this.k6 - ol.M(109.0f)) + ol.M(48.0f);
                float S12 = ol.S1(k2(M2, 0, this.f), this.f6[12], l);
                float S13 = ol.S1(k2(M2 + this.u5, 1, this.r) - this.u5, this.f6[13], l);
                this.f.setTranslationX(S12);
                this.f.setTranslationY(this.f2);
                this.r.setTranslationX(this.u5 + S13);
                this.r.setTranslationY(this.h2);
                this.e2 = S12;
                this.g2 = S13;
                this.f.setScaleX(S1);
                this.f.setScaleY(S1);
                float S14 = ol.S1(j2(1), 1.0f, l);
                this.r.setScaleX(S14);
                this.r.setScaleY(S14);
                K3();
                Q3(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? ol.m : 0));
                P2((int) this.f6[10], l, true);
                ku8 ku8Var = this.a0;
                if (ku8Var != null) {
                    ku8Var.setAlpha(ol.S1(0.0f, this.f6[3], f));
                }
            }
        }
    }

    public final /* synthetic */ void C2(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2) {
        if (inputFile == null && inputFile2 == null && videoSize == null) {
            TLRPC.FileLocation fileLocation = photoSize.location;
            this.J2 = fileLocation;
            this.K2 = photoSize2.location;
            this.f0.n(dr5.e(fileLocation), "50_50", this.q0, null);
            if (this.P2 != -1) {
                f4();
                gx8 gx8Var = this.d;
                if (gx8Var != null) {
                    gx8Var.f();
                }
                O2(true);
            }
            sv8 sv8Var = this.o0;
            dr5 e = dr5.e(this.K2);
            this.L2 = e;
            sv8Var.A(e, dr5.e(this.J2));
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
            this.p6 = getConnectionsManager().sendRequest(tL_photos_uploadProfilePhoto, new rp7(this, str, (byte) 14));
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
            qf5 qf5Var = this.h0;
            if (z) {
                qf5Var.setAlpha(1.0f);
                this.h0.setVisibility(0);
                return;
            } else {
                qf5Var.setAlpha(0.0f);
                this.h0.setVisibility(4);
                return;
            }
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.g0 = animatorSet2;
        qf5 qf5Var2 = this.h0;
        byte b = 1;
        if (z) {
            qf5Var2.setVisibility(0);
            this.g0.playTogether(ObjectAnimator.ofFloat(this.h0, (Property<qf5, Float>) View.ALPHA, 1.0f));
        } else {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(qf5Var2, (Property<qf5, Float>) View.ALPHA, 0.0f));
        }
        this.g0.setDuration(180L);
        this.g0.addListener(new hw8(this, z, b));
        this.g0.start();
    }

    public final float D1() {
        return Utilities.l((this.Q1 - X1()) / e2());
    }

    public final void D2(TLObject tLObject, TLRPC.UserFull userFull, TL_account.TL_birthday tL_birthday, TLRPC.TL_error tL_error) {
        String str;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            t31 Q = b41.b0(this).Q(R.raw.contact_check, 36, pf6.M0(2131746572, null));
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
        getMessagesStorage().l2(userFull, false);
        if (tL_error == null || (str = tL_error.text) == null || !str.startsWith("FLOOD_WAIT_")) {
            wt2.v(null, 2131743520, b41.b0(this), R.raw.error, 36);
            return;
        }
        if (getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            String M0 = pf6.M0(2131746568, null);
            pd pdVar = alertDialog$Builder.a;
            pdVar.S = M0;
            pdVar.U = pf6.M0(2131746569, null);
            alertDialog$Builder.j(pf6.M0(2131747545, null), null);
            showDialog(pdVar);
        }
    }

    public final void D3() {
        ky0 ky0Var;
        xx0 xx0Var;
        int i;
        TextView[] textViewArr;
        final byte b;
        Activity parentActivity = getParentActivity();
        final TLRPC.UserFull userFull = this.w2;
        if (userFull == null || userFull.stars_rating == null) {
            return;
        }
        byte b2 = 0;
        stb stbVar = null;
        ky0 i2 = op8.i(getParentActivity(), false, 1, null);
        xx0 xx0Var2 = i2.w0;
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        final LimitPreviewView limitPreviewView = new LimitPreviewView(getParentActivity(), R.drawable.filled_rating_crown, 0, 0, this.A0);
        limitPreviewView.setHideNegativeValues(a() != ygc.h(this.currentAccount).e());
        limitPreviewView.setStarRating(userFull.stars_rating);
        limitPreviewView.setTranslationY(-ol.M(14.0f));
        linearLayout.addView(limitPreviewView, tye.t(-1, -2, 17, 0, 20, 0, 10));
        if (userFull.stars_my_pending_rating != null) {
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            linearLayout.addView(frameLayout, tye.t(-1, -2, 17, 40, -12, 40, 20));
            int i3 = 2;
            na6[] na6VarArr = new na6[2];
            int i4 = 0;
            while (i4 < i3) {
                int i5 = i3;
                byte b3 = b2;
                z21 z21Var = new z21(parentActivity, stbVar, (byte) 6);
                na6VarArr[i4] = z21Var;
                z21Var.setGravity(17);
                na6VarArr[i4].setTextSize(1, 12.0f);
                vub.X(na6VarArr[i4], xtb.y6, null);
                vub.G(na6VarArr[i4], xtb.Xc, null);
                frameLayout.addView(na6VarArr[i4], tye.e(-1, -1, es7.D1));
                na6VarArr[i4].setAlpha(i4 == 0 ? 1.0f : 0.0f);
                na6VarArr[i4].setScaleX(i4 == 0 ? 1.0f : 0.8f);
                na6VarArr[i4].setScaleY(i4 == 0 ? 1.0f : 0.8f);
                i4++;
                i3 = i5;
                b2 = b3;
            }
            final byte b4 = b2;
            int i6 = i3;
            final lm7 lm7Var = new lm7(na6VarArr, (byte) 20);
            byte b5 = a() == ygc.h(this.currentAccount).e() ? (byte) 1 : b4;
            long j = userFull.stars_rating.stars;
            TL_stars.Tl_starsRating tl_starsRating = userFull.stars_my_pending_rating;
            byte b6 = b5;
            long j2 = (-j) - (tl_starsRating != null ? tl_starsRating.stars - j : 0L);
            int max = Math.max(1, (userFull.stars_my_pending_rating_date - ConnectionsManager.getInstance(this.currentAccount).getCurrentTime()) / 86400);
            long j3 = userFull.stars_my_pending_rating.stars;
            long j4 = userFull.stars_rating.stars;
            long j5 = j3 - j4;
            if ((j4 >= 0 || b6 != 0) && (b6 == 0 || j2 <= 0)) {
                ky0Var = i2;
                textViewArr = na6VarArr;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                String H = pf6.H(',', "StarRatingFuture", max);
                String H2 = pf6.H(',', "StarRatingFuturePendingPoints", (int) j5);
                CharSequence[] charSequenceArr = new CharSequence[3];
                charSequenceArr[b4] = H;
                charSequenceArr[1] = "\n";
                charSequenceArr[i6] = H2;
                spannableStringBuilder.append(TextUtils.concat(charSequenceArr));
                spannableStringBuilder.append((CharSequence) " ");
                xx0Var = xx0Var2;
                spannableStringBuilder.append((CharSequence) ol.E2(ol.O2(pf6.M0(2131744829, null), -1, i6, new Runnable() { // from class: bv8
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b7 = b4;
                        lm7 lm7Var2 = lm7Var;
                        TLRPC.UserFull userFull2 = userFull;
                        LimitPreviewView limitPreviewView2 = limitPreviewView;
                        switch (b7) {
                            case 0:
                                RectF rectF = ProfileActivity.Z6;
                                limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                lm7Var2.a(Boolean.TRUE);
                                break;
                            default:
                                RectF rectF2 = ProfileActivity.Z6;
                                limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                                lm7Var2.a(Boolean.FALSE);
                                break;
                        }
                    }
                }, null), true));
                b = b4;
                textViewArr[b4].setOnClickListener(new View.OnClickListener() { // from class: cv8
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b7 = b;
                        lm7 lm7Var2 = lm7Var;
                        TLRPC.UserFull userFull2 = userFull;
                        LimitPreviewView limitPreviewView2 = limitPreviewView;
                        switch (b7) {
                            case 0:
                                RectF rectF = ProfileActivity.Z6;
                                limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                lm7Var2.a(Boolean.TRUE);
                                break;
                            default:
                                RectF rectF2 = ProfileActivity.Z6;
                                limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                                lm7Var2.a(Boolean.FALSE);
                                break;
                        }
                    }
                });
                textViewArr[b].setText(spannableStringBuilder);
            } else {
                textViewArr = na6VarArr;
                ky0Var = i2;
                vub.X(na6VarArr[b4], xtb.q7, null);
                if (b6 != 0) {
                    textViewArr[b4].setText(ol.T2(pf6.H(',', "StarRatingLevelNegativeYou", (int) j2)));
                } else {
                    TextView textView = textViewArr[b4];
                    Object[] objArr = new Object[1];
                    objArr[b4] = uh3.k(ygc.t0, a());
                    textView.setText(ol.T2(pf6.a0(null, null, 2131744815, objArr)));
                }
                xx0Var = xx0Var2;
                b = b4;
            }
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            String H3 = pf6.H(',', "StarRatingFuturePreview1", max);
            String H4 = pf6.H(',', "StarRatingFuturePreview2", (int) j5);
            CharSequence[] charSequenceArr2 = new CharSequence[3];
            charSequenceArr2[b] = H3;
            final byte b7 = 1;
            charSequenceArr2[1] = "\n";
            charSequenceArr2[2] = H4;
            spannableStringBuilder2.append(TextUtils.concat(charSequenceArr2));
            spannableStringBuilder2.append((CharSequence) " ");
            spannableStringBuilder2.append((CharSequence) ol.E2(ol.O2(pf6.M0(2131744828, null), -1, 2, new Runnable() { // from class: bv8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b72 = b7;
                    lm7 lm7Var2 = lm7Var;
                    TLRPC.UserFull userFull2 = userFull;
                    LimitPreviewView limitPreviewView2 = limitPreviewView;
                    switch (b72) {
                        case 0:
                            RectF rectF = ProfileActivity.Z6;
                            limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                            lm7Var2.a(Boolean.TRUE);
                            break;
                        default:
                            RectF rectF2 = ProfileActivity.Z6;
                            limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                            lm7Var2.a(Boolean.FALSE);
                            break;
                    }
                }
            }, null), true));
            textViewArr[1].setOnClickListener(new View.OnClickListener() { // from class: cv8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b72 = b7;
                    lm7 lm7Var2 = lm7Var;
                    TLRPC.UserFull userFull2 = userFull;
                    LimitPreviewView limitPreviewView2 = limitPreviewView;
                    switch (b72) {
                        case 0:
                            RectF rectF = ProfileActivity.Z6;
                            limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                            lm7Var2.a(Boolean.TRUE);
                            break;
                        default:
                            RectF rectF2 = ProfileActivity.Z6;
                            limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                            lm7Var2.a(Boolean.FALSE);
                            break;
                    }
                }
            });
            textViewArr[1].setText(spannableStringBuilder2);
        } else {
            ky0Var = i2;
            xx0Var = xx0Var2;
        }
        TextView textView2 = new TextView(parentActivity);
        textView2.setTypeface(ol.o());
        textView2.setGravity(17);
        textView2.setText(pf6.M0(2131744810, null));
        textView2.setTextSize(1, 20.0f);
        int i7 = xtb.G6;
        vub.X(textView2, i7, this.A0);
        linearLayout.addView(textView2, tye.t(-1, -2, 17, 20, 0, 20, 6));
        TextView textView3 = new TextView(parentActivity);
        textView3.setGravity(17);
        if (userFull.id == ygc.h(this.currentAccount).e()) {
            textView3.setText(ol.T2(pf6.M0(2131744811, null)));
            i = 1;
        } else {
            i = 1;
            dn9.r(null, null, 2131744841, new Object[]{uh3.k(ygc.t0, a())}, textView3);
        }
        textView3.setTextSize(i, 14.0f);
        vub.X(textView3, i7, this.A0);
        linearLayout.addView(textView3, tye.t(-1, -2, 17, 20, 0, 20, 12));
        eq8 eq8Var = new eq8(parentActivity, this.A0);
        eq8Var.a.l(pf6.M0(2131744809, null), false);
        String M0 = pf6.M0(2131744844, null);
        int i8 = xtb.Fi;
        eq8Var.b.setText(pf6.V(null, null, 2131744840, P1(M0, i8, this.A0)));
        eq8Var.d.setVisibility(8);
        ImageView imageView = eq8Var.c;
        imageView.setImageResource(R.drawable.menu_gift);
        stb stbVar2 = this.A0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        vub.s(imageView, i7, stbVar2, mode);
        linearLayout.addView(eq8Var, tye.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
        eq8 eq8Var2 = new eq8(parentActivity, this.A0);
        eq8Var2.a.l(pf6.M0(2131744808, null), false);
        eq8Var2.b.setText(pf6.V(null, null, 2131744839, P1(pf6.M0(2131744844, null), i8, this.A0)));
        eq8Var2.d.setVisibility(8);
        ImageView imageView2 = eq8Var2.c;
        imageView2.setImageResource(R.drawable.menu_stars_gift);
        vub.s(imageView2, i7, this.A0, mode);
        linearLayout.addView(eq8Var2, tye.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
        eq8 eq8Var3 = new eq8(parentActivity, this.A0);
        eq8Var3.a.l(pf6.M0(2131744807, null), false);
        String M02 = pf6.M0(2131744842, null);
        int f = xtb.I.o() ? lo2.f(0.25f, xtb.v0(xtb.m6, this.A0), -16777216) : xtb.v0(xtb.y6, this.A0);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(M02);
        jw8 jw8Var = new jw8(9);
        jw8Var.w = M02;
        if (jw8Var.c != null) {
            jw8Var.c = null;
            jw8Var.a();
        }
        jw8Var.f = f;
        jw8Var.n = false;
        spannableStringBuilder3.setSpan(jw8Var, 0, spannableStringBuilder3.length(), 0);
        eq8Var3.b.setText(pf6.V(null, null, 2131744838, spannableStringBuilder3));
        eq8Var3.d.setVisibility(8);
        ImageView imageView3 = eq8Var3.c;
        imageView3.setImageResource(R.drawable.menu_refund);
        vub.s(imageView3, i7, this.A0, mode);
        linearLayout.addView(eq8Var3, tye.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
        a61 a61Var = new a61(this.A0, parentActivity, true);
        a61Var.setOnClickListener(new vz(xx0Var, (byte) 1));
        a61Var.i(q0b.f2(pf6.M0(2131743529, null)), false, true);
        linearLayout.addView(a61Var, tye.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
        ky0 ky0Var2 = ky0Var;
        ky0Var2.N = linearLayout;
        ky0Var2.show();
    }

    public final void E1() {
        this.b2 = this.actionBar.getTranslationY() + ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? ol.m : 0)) - ol.M(21.0f));
        this.c2 = 1.38f;
        this.d2 = 0.0f;
        W1();
        h3();
        P2(0, 1.0f, true);
        this.e2 = (this.a.getMeasuredWidth() / 2.0f) - (((this.f.getExactWidth() * 1.12f) * 0.5f) + ((FrameLayout.LayoutParams) this.f.getLayoutParams()).leftMargin);
        this.g2 = (this.a.getMeasuredWidth() / 2.0f) - ((this.r.getExactWidth() * 0.5f) + (((FrameLayout.LayoutParams) this.r.getLayoutParams()).leftMargin + (this.v5 ? 0 : this.r.getPaddingLeft())));
        this.C6 = this.v5 ? 0.0f : this.r.getPaddingLeft();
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
        zg7.s1(this.currentAccount).X3.edit().putLong("dialog_join_requested_time_" + this.i1, System.currentTimeMillis()).commit();
        Activity parentActivity = getParentActivity();
        boolean z2 = ne2.T(this.F2) && !this.F2.megagroup;
        int i = g06.p1;
        g06.z0(parentActivity, this, b41.b0(this), z2);
        if (!z || this.P4 != -1) {
            f4();
            gx8 gx8Var = this.d;
            if (gx8Var != null) {
                gx8Var.f();
            }
        }
        if (eVar instanceof bw1) {
            ((bw1) eVar).Wb(false, true);
        }
        return false;
    }

    public final void E3() {
        Long l;
        if (this.T5 != null) {
            return;
        }
        o6a[] o6aVarArr = new o6a[1];
        Rect rect = ol.Q;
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
        int M = (-(this.Z.getHeight() - rect.centerY())) - ol.M(i);
        float M2 = ol.M(324.0f);
        Point point = ol.q;
        int min = (int) Math.min(M2, point.x * 0.95f);
        int centerX = rect.centerX();
        int b = zze.b(centerX - (min / 2), 0, point.x - min);
        zv8 zv8Var = new zv8(this, this, getParentActivity(), Integer.valueOf(Math.max(0, centerX - b)), this.F2 == null ? 0 : 9, this.A0, i, o6aVarArr);
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e1));
        if (X1 != null) {
            zv8Var.setExpireDateHint(uh3.g(X1.emoji_status));
        }
        Long l2 = this.F;
        if (l2 != null) {
            zv8Var.setSelected(l2);
        } else {
            bm bmVar = this.G;
            if (bmVar != null) {
                Drawable drawable = bmVar.f[0];
                if (drawable instanceof dm) {
                    l = Long.valueOf(((dm) drawable).h());
                    zv8Var.setSelected(l);
                }
            }
            l = null;
            zv8Var.setSelected(l);
        }
        zv8Var.setSaveState(3);
        zv8Var.y(this.G, this.f);
        aw8 aw8Var = new aw8(this, zv8Var);
        this.T5 = aw8Var;
        o6aVarArr[0] = aw8Var;
        int[] iArr = new int[2];
        ot1 ot1Var3 = this.f;
        if (ot1Var3 != null) {
            ot1Var3.getLocationOnScreen(iArr);
        }
        o6aVarArr[0].showAsDropDown(this.fragmentView, b, M, 51);
        o6aVarArr[0].a();
    }

    @Override // ll3
    public final boolean F() {
        return false;
    }

    public final void F2(TLRPC.User user, String str, boolean z, boolean z2) {
        ppb.c(getParentActivity(), this.currentAccount, a(), user, str, z, z2, this.A0);
    }

    public final void F3() {
        int i = 0;
        this.O.L0.setReordering(false);
        qw8 qw8Var = this.O;
        qma qmaVar = qw8Var.L0;
        if (qw8Var.y1 != null && qmaVar != null) {
            boolean m0 = qw8Var.m0();
            ArrayList arrayList = new ArrayList();
            ArrayList<Integer> tabIds = qmaVar.getTabIds();
            int size = tabIds.size();
            while (i < size) {
                Integer num = tabIds.get(i);
                i++;
                TLRPC.ProfileTab Y = uoa.Y(num.intValue(), m0);
                if (Y != null) {
                    arrayList.add(Y);
                }
            }
        }
        this.O.N1(true);
        this.E5.animate().translationY(ol.M(69.0f)).setDuration(180L).setInterpolator(j63.h).withEndAction(new w96(this, (byte) 16)).start();
        b41.b0(this).Q(R.raw.contact_check, 36, "Tab order changed.").j();
    }

    public final void G1() {
        pd9 pd9Var;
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
                iv8 iv8Var = this.a;
                View G = iv8Var.G(view);
                pd9Var = (wb9) (G != null ? iv8Var.U(G) : null);
            }
            int top = view == null ? 0 : view.getTop();
            int i2 = (top < 0 || (pd9Var != null ? pd9Var.b() : -1) != 0) ? 0 : top;
            float a = view == null ? 1.0f : zze.a((-top) / ol.M(12.0f), 0.0f, 1.0f);
            if (this.R5 != a) {
                this.R5 = a;
                V3();
            }
            byte b = 1;
            boolean z = this.r0 == null && this.actionBar.o0;
            int i3 = this.N4;
            if (i3 != -1 && !z) {
                wb9 wb9Var = (wb9) this.a.L(i3);
                z = wb9Var != null && wb9Var.a.getTop() <= 0;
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
                    ofFloat.addUpdateListener(new yu8(this, b));
                    arrayList.add(ofFloat);
                }
                J1();
                AnimatorSet animatorSet3 = new AnimatorSet();
                this.U5 = animatorSet3;
                animatorSet3.playTogether(arrayList);
                this.U5.setInterpolator(j63.f);
                this.U5.addListener(new vv8(this, b));
                this.U5.setDuration(150L);
                this.U5.start();
                es7.e().k(es7.u4, Boolean.TRUE);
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
        zg7.s1(this.currentAccount).j0(null);
        this.V.H(0);
        this.W.H(0);
    }

    public final void G3() {
        if (!this.q2) {
            tv8 tv8Var = this.r;
            if (tv8Var != null) {
                Object tag = tv8Var.getTag();
                boolean z = tag instanceof Integer;
                tv8 tv8Var2 = this.r;
                if (z) {
                    tv8Var2.setTextColor(A1(xtb.v0(((Integer) tag).intValue(), this.A0), Boolean.valueOf(this.K0[0])));
                } else {
                    tv8Var2.setTextColor(A1(xtb.v0(xtb.B8, this.A0), Boolean.TRUE));
                }
            }
            Drawable drawable = this.x;
            if (drawable != null) {
                drawable.setColorFilter(this.n6 != null ? -1 : xtb.v0(xtb.gd, this.A0), PorterDuff.Mode.MULTIPLY);
            }
            iz9 iz9Var = this.L;
            if (iz9Var != null) {
                iz9Var.b(xtb.v0(xtb.h8, this.A0));
            }
            ot1 ot1Var = this.f;
            if (ot1Var != null) {
                ot1Var.setTextColor(xtb.v0(xtb.mi, this.A0));
            }
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null) {
                aVar.L(this.n6 == null ? xtb.v0(xtb.v8, this.A0) : -1, false);
                this.actionBar.K(this.n6 != null ? 553648127 : xtb.v0(xtb.f8, this.A0), false);
            }
        }
        M3();
        m4();
    }

    public final void H1() {
        qw8 qw8Var = this.O;
        if (qw8Var != null) {
            qw8Var.setPagesVisibleOverscanTop((this.X5 || this.W5 > 0.0f) ? ConnectionsManager.DEFAULT_DATACENTER_ID : 0);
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
            if (this.o2 || ol.P1()) {
                this.a.setPadding(0, d2(), 0, 0);
                this.k2.cancel();
                float[] fArr = this.n2;
                fArr[0] = 1.0f;
                fArr[1] = 0.0f;
                o3(1.0f);
                this.Q1 = d2();
            } else {
                int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? ol.m : 0);
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.a.getMeasuredWidth(), TLObject.FLAG_30);
                int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(this.a.getMeasuredHeight(), 0);
                int i = 0;
                int i2 = 0;
                while (true) {
                    gx8 gx8Var = this.d;
                    if (i >= gx8Var.e.O2) {
                        break;
                    }
                    pd9 a = gx8Var.a(null, gx8Var.d(i));
                    View view = a.a;
                    this.d.t(a, i);
                    view.measure(makeMeasureSpec, makeMeasureSpec2);
                    i2 += view.getMeasuredHeight();
                    i++;
                }
                int max = Math.max(0, this.fragmentView.getMeasuredHeight() - ((d2() + i2) + currentActionBarHeight));
                iv8 iv8Var = this.a;
                iv8Var.setPadding(0, iv8Var.getPaddingTop(), 0, max);
            }
        }
        this.M.m(this.i1, user, 8);
    }

    public final void H3() {
        a66 a66Var;
        if (this.a0 == null || this.r == null) {
            return;
        }
        int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? ol.m : 0);
        ku8 ku8Var = this.a0;
        boolean z = this.G1;
        ku8Var.e = z;
        if (z && this.J1 == 2 && (a66Var = this.Y) != null) {
            this.a0.f = this.Y.getY() + (this.Y.getScaleY() * a66Var.getHeight());
            this.a0.setAlpha(this.T1);
            ku8 ku8Var2 = this.a0;
            float measuredWidth = this.a.getMeasuredWidth();
            ku8Var2.x = ol.M(74.0f);
            ku8Var2.setTranslationY(measuredWidth);
            ku8Var2.invalidate();
        } else {
            ku8Var.f = -1.0f;
            float f = currentActionBarHeight;
            float M = (this.Q1 + f) - ol.M((this.L4 || this.M4) ? 25.0f : 0.0f);
            float min = Math.min(ol.M(74.0f), M - f);
            ku8 ku8Var3 = this.a0;
            ku8Var3.x = min;
            ku8Var3.setTranslationY(M - min);
            ku8Var3.invalidate();
        }
        ImageView imageView = this.P0;
        if (imageView == null || imageView.getTag() == null) {
            return;
        }
        this.a0.getClass();
        if (this.P0.getVisibility() == 0) {
            this.P0.setVisibility(8);
        }
        if (this.P0.getTag() instanceof r7) {
            ((r7) this.P0.getTag()).setAlpha(1.0f);
        }
    }

    public final void I1() {
        byte b = this.J1;
        float f = 0.0f;
        if (b == 1 && (!this.r5 || this.G1)) {
            this.x6 = 0.0f;
        } else if (b != 2 || (this.r5 && !this.G1)) {
            long j = this.e1;
            long j2 = ygc.h(this.currentAccount).n;
            float f2 = this.l2;
            float f3 = this.t5;
            if (j == j2) {
                this.x6 = (1.0f - f3) * f2;
            } else {
                this.x6 = f2 * f3;
            }
        } else {
            tv8 tv8Var = this.r;
            this.x6 = tv8Var == null ? 0.0f : tv8Var.getAlpha();
        }
        boolean z = this.e1 == ygc.h(this.currentAccount).n;
        if (z && this.v5) {
            this.u5 = ol.M(28.0f) * this.x6;
            tv8 tv8Var2 = this.r;
            if (tv8Var2 != null) {
                tv8Var2.setTranslationX(g2(this.B6, this.D6));
                this.Z.invalidate();
            }
        }
        if (z) {
            if (this.v5) {
                f = this.l2;
            }
        } else if (this.w5) {
            f = this.x6;
        }
        qx8 qx8Var = this.F6;
        if (qx8Var != null) {
            qx8Var.e = 1.0f - f;
            qx8Var.invalidateSelf();
        }
        this.A6 = f > 0.5f;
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
        uv8 uv8Var = this.v0;
        if (uv8Var != null) {
            uv8Var.setAlpha(f2);
        }
        this.f.setAlpha(f2);
        this.r.setAlpha(this.X5 ? 0.0f : f2);
        this.U0.getSearchField().setAlpha(f3);
        if (z && this.V1 < 0.7f) {
            ira iraVar = this.U0;
            if (iraVar.G.getWidth() != 0 && !iraVar.e.isFocused()) {
                iraVar.e.requestFocus();
                ol.F3(iraVar.e);
            }
        }
        this.U0.getSearchContainer().setVisibility(this.V1 < 0.5f ? 0 : 8);
        int i = this.V1 > 0.5f ? 0 : 8;
        ira iraVar2 = this.T0;
        if (iraVar2 != null) {
            iraVar2.setVisibility(i);
            this.T0.setAlpha(f2);
        }
        this.U0.setVisibility(i);
        this.actionBar.F(this.V1 < 0.5f);
        ira iraVar3 = this.T0;
        if (iraVar3 != null) {
            iraVar3.setAlpha(f2);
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

    @Override // sr5
    public final void J(float f) {
        qf5 qf5Var = this.h0;
        if (qf5Var == null) {
            return;
        }
        qf5Var.setProgress(f);
        this.o0.O(this.L2, f);
    }

    public final void J1() {
        c1b c1bVar = this.T;
        if (c1bVar != null) {
            c1bVar.setVisibility(!this.X5 && this.d6);
        }
    }

    public final void J2() {
        x97.b(getParentActivity(), this.currentAccount, a(), true, null, new w96(this, (byte) 23), this.A0);
    }

    public final void J3() {
        if (this.y5 != null) {
            qw8 qw8Var = this.O;
            boolean z = ((qw8Var == null || !qw8Var.isAttachedToWindow()) ? (float) ol.M(72.0f) : ((float) ol.M(232.0f)) - (((float) this.a.getMeasuredHeight()) - this.O.getY())) <= 0.0f;
            cn0 cn0Var = this.S5;
            cn0Var.a(z, true);
            float f = cn0Var.e;
            this.y5.setTranslationY(ol.V1(f, ol.M(60.0f), 0));
            this.y5.setAlpha(f);
            this.y5.setVisibility(f <= 0.0f ? 4 : 0);
            t31 t31Var = t31.x;
            if (t31Var != null) {
                t31Var.l();
            }
        }
    }

    @Override // ina
    public final void K() {
        k3(false);
    }

    public final void K1(int i) {
        boolean t0 = uoa.t0(this.O.getClosestTab());
        if (i == this.L6 && t0 == this.M6) {
            return;
        }
        this.L6 = i;
        this.M6 = t0;
        if (t0) {
            a61[] a61VarArr = this.C5;
            if (i > 0) {
                a61VarArr[0].i(pf6.G(i, "HideStoriesFromAlbum", new Object[0]), true, true);
                return;
            } else {
                a61VarArr[0].i(this.B5, true, true);
                return;
            }
        }
        if (i > 0 || !zg7.s1(this.currentAccount).j5()) {
            this.C5[0].i(pf6.G(i, "ArchiveStories", new Object[0]), true, true);
        } else {
            this.C5[0].i(this.A5, true, true);
        }
    }

    public final void K2(TLRPC.EmojiStatus emojiStatus, TLRPC.User user, ot1 ot1Var) {
        dr5 b;
        String str;
        if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            k11.u(getParentActivity(), "https://" + getMessagesController().N2 + "/nft/" + ((TLRPC.TL_emojiStatusCollectible) emojiStatus).slug);
            return;
        }
        qq8 qq8Var = new qq8(this, this.currentAccount, user, null, null, this.A0);
        ot1Var.getLocationOnScreen(new int[2]);
        qq8Var.m2 = ot1Var.i0;
        qq8Var.n2 = ot1Var.j0;
        qq8Var.q2 = ot1Var.getScaleX();
        qq8Var.o2 = ot1Var.getLeft();
        qq8Var.p2 = ot1Var.getTop();
        qq8Var.r2 = ot1Var;
        Drawable rightDrawable = ot1Var.getRightDrawable();
        bm bmVar = this.G;
        if (rightDrawable == bmVar && bmVar != null) {
            Drawable drawable = bmVar.f[0];
            if (drawable instanceof dm) {
                qq8Var.q2 *= 0.98f;
                TLRPC.Document document = ((dm) drawable).e;
                if (document != null) {
                    af0 af0Var = new af0(getParentActivity());
                    cmb d = mr3.d(document.thumbs, xtb.m6, 0.2f, false);
                    TLRPC.PhotoSize x = qe4.x(document.thumbs, 90, false, null, false);
                    if ("video/webm".equals(document.mime_type)) {
                        b = dr5.b(document);
                        if (d != null) {
                            d.e = 512;
                            d.f = 512;
                        }
                        str = "160_160_g";
                    } else {
                        if (d != null && t87.K2(document, false)) {
                            d.e = 512;
                            d.f = 512;
                        }
                        b = dr5.b(document);
                        str = "160_160";
                    }
                    dr5 dr5Var = b;
                    String str2 = str;
                    af0Var.setLayerNum(7);
                    af0Var.setRoundRadius(ol.M(4.0f));
                    af0Var.k(dr5Var, str2, dr5.c(x, document), "140_140", d, document);
                    if (((dm) this.G.f[0]).c()) {
                        af0Var.setColorFilter(new PorterDuffColorFilter(xtb.v0(xtb.v6, this.A0), PorterDuff.Mode.SRC_IN));
                        qq8Var.t2 = t87.i1(document);
                    } else {
                        qq8Var.t2 = t87.i1(document);
                    }
                    qq8Var.s2 = af0Var;
                    qq8Var.v2 = true;
                }
            }
        }
        showDialog(qq8Var);
    }

    public final void K3() {
        fk5 fk5Var = this.H6;
        if (fk5Var != null) {
            fk5Var.p(0.0f, (this.f.getScaleX() * this.f.getRightDrawableX()) + this.f.getX() + (-fk5Var.getPaddingLeft()));
            float T1 = ol.T1(this.m2, this.n2);
            this.H6.setTranslationY(((this.f.getY() + (-r2.getPaddingBottom())) - ol.M(24.0f)) + ol.V1(T1, ol.M(6.0f), -ol.M(12.0f)));
            this.H6.i(lo2.f(T1, this.I6, 1342177280));
            boolean z = this.Q1 >= ((float) ol.M(82.0f));
            Boolean bool = this.J6;
            if (bool == null || bool.booleanValue() != z) {
                ViewPropertyAnimator animate = this.H6.animate();
                this.J6 = Boolean.valueOf(z);
                op8.t(animate.alpha(z ? 1.0f : 0.0f), j63.g, 200L);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:211:0x03cd, code lost:
    
        if (ne2.q0(r1, zg7.s1(r1).h4.f(r2.id, r13)) != false) goto L166;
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
        tr5 tr5Var;
        ku8 ku8Var;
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
                            this.T0.e(15, R.drawable.msg_voicechat, (!M0.megagroup || M0.gigagroup) ? pf6.M0(2131744547, null) : pf6.M0(2131744545, null));
                            this.p1 = true;
                            if (!M0.megagroup || M0.gigagroup) {
                                z15 = false;
                                z12 = true;
                                chatFull2 = this.v2;
                                if ((!chatFull2.can_view_stats || chatFull2.can_view_revenue || chatFull2.can_view_stars_revenue || getMessagesController().O1().i(a())) && this.g1 == 0) {
                                    this.T0.e(19, R.drawable.msg_stats, pf6.M0(2131744535, null));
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
                        this.T0.e(19, R.drawable.msg_stats, pf6.M0(2131744535, null));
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
                            this.T0.e(39, R.drawable.msg_archive, pf6.M0(2131747524, null));
                        }
                        z13 = false;
                    } else {
                        this.T0.e(39, R.drawable.msg_archive, pf6.M0(2131747524, null));
                        z13 = true;
                    }
                    if (!M0.megagroup) {
                        if (ne2.t0(M0)) {
                            this.T0.e(10, R.drawable.msg_share, pf6.M0(2131752955, null));
                            z3 = !M0.creator;
                        } else {
                            z3 = false;
                        }
                        boolean z20 = d21.a;
                        if (getMessagesController().M3()) {
                            z14 = false;
                        } else {
                            c3b.v(this.currentAccount, false).U();
                            this.T0.e(38, R.drawable.msg_gift_premium, pf6.M0(2131746350, null));
                            ira iraVar = this.T0;
                            TLRPC.ChatFull chatFull3 = this.v2;
                            iraVar.Q(38, chatFull3 != null && chatFull3.stargifts_available);
                            z14 = true;
                        }
                        TLRPC.ChatFull chatFull4 = this.v2;
                        if (chatFull4 == null || chatFull4.linked_chat_id == 0) {
                            z6 = false;
                        } else {
                            this.T0.e(22, R.drawable.msg_discussion, pf6.M0(2131743193, null));
                            z6 = true;
                        }
                        if (this.g1 == 0) {
                            this.T0.e(14, R.drawable.msg_home, pf6.M0(2131754383, null));
                        }
                        TLRPC.Chat chat = this.F2;
                        if (chat.creator) {
                            this.T0.a(-1);
                            this.T0.e(7, R.drawable.msg_leave, pf6.M0(2131748747, null));
                            this.T0.e(45, R.drawable.msg_delete, pf6.M0(2131752388, null)).c(xtb.q7, xtb.p7);
                        } else if (chat.left || chat.kicked) {
                            z8 = z14;
                            z7 = z12;
                            z4 = z13;
                            z19 = false;
                            z5 = z11;
                        } else {
                            this.T0.e(7, R.drawable.msg_leave, pf6.M0(2131748747, null));
                        }
                        z8 = z14;
                        z7 = z12;
                        z4 = z13;
                        z19 = false;
                        z5 = z11;
                        z2 = true;
                        tr5Var = this.r0;
                        ira iraVar2 = this.T0;
                        if (tr5Var == null) {
                        }
                        if (q2()) {
                        }
                        if (this.e1 != 0) {
                            a8 e = this.T0.e(24, R.drawable.msg_report, pf6.M0(2131745945, null));
                            int i2 = xtb.p7;
                            e.c(i2, i2);
                        }
                        if (z19) {
                            this.T0.e(31, R.drawable.msg_leave, pf6.M0(2131748486, null));
                        }
                        if (!this.q2) {
                        }
                        this.L0 = this.M0;
                        ku8Var = this.a0;
                        if (ku8Var == null) {
                        }
                        X3(z);
                        i4(z16);
                    }
                    TLRPC.ChatFull chatFull5 = this.v2;
                    if (chatFull5 == null || !chatFull5.participants_hidden || ne2.N(M0)) {
                        this.A1 = true;
                        this.T0.e(17, R.drawable.msg_search, pf6.M0(2131745472, null));
                    }
                    if (this.q1) {
                        int i3 = this.currentAccount;
                        long j3 = this.g1;
                        if (j3 != 1 && ne2.e(i3, M0, zg7.s1(i3).h4.f(M0.id, j3))) {
                            this.T0.e(23, R.drawable.msg_delete, pf6.J0(1, "DeleteTopics"));
                        }
                    }
                    if (this.g1 == 0) {
                        this.T0.e(14, R.drawable.msg_home, pf6.M0(2131754383, null));
                    }
                    if (M0.creator) {
                        this.T0.a(-1);
                        this.T0.e(7, R.drawable.msg_leave, pf6.M0(2131748734, null));
                        this.T0.e(45, R.drawable.msg_delete, pf6.M0(2131751487, null)).c(xtb.q7, xtb.p7);
                    } else if (M0.left || M0.kicked || this.q1) {
                        z7 = z12;
                        z4 = z13;
                        z3 = false;
                        z19 = false;
                        z6 = false;
                        z8 = false;
                        z5 = z11;
                    } else {
                        this.T0.e(7, R.drawable.msg_leave, pf6.M0(2131748734, null));
                    }
                    z7 = z12;
                    z4 = z13;
                    z3 = false;
                    z19 = false;
                    z6 = false;
                    z8 = false;
                    z5 = z11;
                    z2 = true;
                    tr5Var = this.r0;
                    ira iraVar22 = this.T0;
                    if (tr5Var == null) {
                        iraVar22.e(33, R.drawable.msg_openprofile, pf6.M0(2131745257, null));
                        this.T0.e(21, R.drawable.msg_gallery, pf6.M0(2131745644, null));
                        this.T0.e(35, R.drawable.msg_delete, pf6.M0(2131751555, null));
                    } else {
                        iraVar22.e(21, R.drawable.msg_gallery, pf6.M0(2131745644, null));
                    }
                    if (q2()) {
                        this.T0.u(21);
                    }
                    if (this.e1 != 0 && !this.s2 && !this.s1) {
                        a8 e2 = this.T0.e(24, R.drawable.msg_report, pf6.M0(2131745945, null));
                        int i22 = xtb.p7;
                        e2.c(i22, i22);
                    }
                    if (z19 && !this.s1) {
                        this.T0.e(31, R.drawable.msg_leave, pf6.M0(2131748486, null));
                    }
                    if (!this.q2) {
                        this.T0.u(21);
                        this.T0.u(33);
                        this.T0.S(36);
                        this.T0.u(34);
                        this.T0.u(35);
                    }
                    this.L0 = this.M0;
                    ku8Var = this.a0;
                    if (ku8Var == null) {
                        ku8Var.G = true;
                        ku8Var.o(4, z3);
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
                        ku8 ku8Var2 = this.a0;
                        if (ku8Var2.G) {
                            ku8Var2.G = z16;
                            ku8Var2.d();
                        }
                    } else {
                        z16 = false;
                    }
                    X3(z);
                    i4(z16);
                }
                if (this.v2 != null) {
                    if (ne2.w(14, M0) && this.v2.call == null) {
                        this.T0.e(15, R.drawable.msg_voicechat, pf6.M0(2131744545, null));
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
                            this.T0.e(17, R.drawable.msg_search, pf6.M0(2131745472, null));
                        }
                        if (this.g1 == 0) {
                            this.T0.e(14, R.drawable.msg_home, pf6.M0(2131754383, null));
                        }
                        this.T0.e(7, R.drawable.msg_leave, pf6.M0(2131751530, null));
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
                    this.T0.e(17, R.drawable.msg_search, pf6.M0(2131745472, null));
                }
                if (this.g1 == 0) {
                }
                this.T0.e(7, R.drawable.msg_leave, pf6.M0(2131751530, null));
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
            tr5Var = this.r0;
            ira iraVar222 = this.T0;
            if (tr5Var == null) {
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
            ku8Var = this.a0;
            if (ku8Var == null) {
            }
            X3(z);
            i4(z16);
        }
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e1));
        if (X1 == null) {
            return;
        }
        if (mhc.D(X1)) {
            if (this.s1) {
                ku8 ku8Var3 = this.a0;
                if (ku8Var3 != null) {
                    this.O0 = !(ku8Var3.F == 6);
                } else {
                    this.O0 = true;
                }
            }
            if (!this.J0) {
                this.T0.e(30, R.drawable.msg_edit, pf6.M0(2131751235, null));
                if (this.r0 != null) {
                    this.T0.e(36, R.drawable.msg_addphoto, pf6.M0(2131754385, null));
                }
            }
            this.V0 = this.T0.e(40, R.drawable.menu_profile_colors, pf6.M0(2131746394, null));
            L3();
            if (this.s1) {
                this.X0 = this.T0.e(43, R.drawable.menu_username_change, pf6.M0(2131746334, null));
                this.W0 = this.T0.e(42, R.drawable.msg_link2, pf6.M0(2131746393, null));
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
                    this.T0.e(3, R.drawable.msg_share, pf6.M0(2131745176, null));
                }
                this.T0.e(2, R.drawable.msg_block, !this.k1 ? pf6.M0(2131753678, null) : pf6.M0(2131743552, null));
                this.T0.e(4, R.drawable.msg_edit, pf6.M0(2131751239, null));
                this.T0.e(5, R.drawable.msg_delete, pf6.M0(2131751509, null));
            } else if (zg7.J2(X1)) {
                if (this.k1) {
                    this.T0.e(2, R.drawable.msg_block, pf6.M0(2131743552, null));
                }
                this.T0.e(14, R.drawable.msg_home, pf6.M0(2131754383, null));
            } else if (a() != 489000) {
                if (this.E2 == null) {
                    M1(context);
                }
                this.T0.e(14, R.drawable.msg_home, pf6.M0(2131754383, null));
                boolean z21 = this.s2;
                ira iraVar3 = this.T0;
                if (z21) {
                    iraVar3.e(10, R.drawable.msg_share, pf6.M0(2131752955, null));
                    z17 = true;
                } else {
                    iraVar3.e(1, R.drawable.msg_addcontact, pf6.M0(2131754446, null));
                    z17 = false;
                }
                if (!TextUtils.isEmpty(X1.phone)) {
                    this.T0.e(3, R.drawable.msg_share, pf6.M0(2131745176, null));
                }
                boolean z22 = this.s2;
                ira iraVar4 = this.T0;
                if (z22) {
                    iraVar4.e(44, R.drawable.menu_privacy_policy, pf6.M0(2131752986, null));
                    boolean o2 = o2();
                    ira iraVar5 = this.T0;
                    if (o2) {
                        iraVar5.S(44);
                    } else {
                        iraVar5.u(44);
                    }
                    a8 e3 = this.T0.e(24, R.drawable.msg_report, pf6.M0(2131745945, null));
                    int i4 = xtb.p7;
                    e3.c(i4, i4);
                    boolean z23 = this.k1;
                    ira iraVar6 = this.T0;
                    if (z23) {
                        iraVar6.e(2, R.drawable.msg_retry, pf6.M0(2131752968, null));
                    } else {
                        iraVar6.e(2, R.drawable.msg_block2, pf6.M0(2131751531, null)).c(i4, i4);
                    }
                } else {
                    iraVar4.e(2, R.drawable.msg_block, !this.k1 ? pf6.M0(2131753678, null) : pf6.M0(2131743552, null));
                }
                if (!mhc.z(X1) && !this.s2 && this.E2 == null && !this.k1) {
                    j = this.e1;
                    if (j != 333000 && j != 777000 && j != 42777) {
                        boolean z24 = d21.a;
                        if (!X1.self || X1.bot || zg7.J2(X1) || getMessagesController().M3()) {
                            z18 = false;
                        } else {
                            c3b.v(this.currentAccount, false).U();
                            this.T0.e(38, R.drawable.msg_gift_premium, pf6.M0(2131746351, null));
                            z18 = true;
                        }
                        if (getMessagesController().l4.v0.f && !zg7.J2(X1) && !mhc.C(X1.id)) {
                            this.T0.e(48, R.drawable.ic_gram, pf6.M0(2131742634, null));
                        }
                        this.T0.e(20, R.drawable.msg_secret, pf6.M0(2131744555, null));
                        ira iraVar7 = this.T0;
                        TL_account.RequirementToContact O2 = getMessagesController().O2(this.e1);
                        iraVar7.Q(20, O2 != null || (O2 instanceof TL_account.requirementToContactEmpty));
                        if (this.w2 != null) {
                            this.T0.e(46, R.drawable.menu_share_off_24, pf6.M0(2131751385, null));
                            this.T0.e(47, R.drawable.menu_share_on_24, pf6.M0(2131751107, null));
                            TLRPC.UserFull userFull2 = this.w2;
                            boolean z25 = (userFull2.noforwards_my_enabled || userFull2.noforwards_peer_enabled) ? false : true;
                            this.T0.Q(46, z25);
                            this.T0.Q(47, !z25);
                        }
                        if (!this.s2 && getContactsController().g0.get(Long.valueOf(this.e1)) != null) {
                            this.T0.e(14, R.drawable.msg_home, pf6.M0(2131754383, null));
                        }
                        z19 = false;
                    }
                }
                z18 = false;
                if (!this.s2) {
                    this.T0.e(14, R.drawable.msg_home, pf6.M0(2131754383, null));
                }
                z19 = false;
            }
            z17 = false;
            if (!mhc.z(X1)) {
                j = this.e1;
                if (j != 333000) {
                    boolean z242 = d21.a;
                    if (X1.self) {
                    }
                    z18 = false;
                    if (getMessagesController().l4.v0.f) {
                        this.T0.e(48, R.drawable.ic_gram, pf6.M0(2131742634, null));
                    }
                    this.T0.e(20, R.drawable.msg_secret, pf6.M0(2131744555, null));
                    ira iraVar72 = this.T0;
                    TL_account.RequirementToContact O22 = getMessagesController().O2(this.e1);
                    iraVar72.Q(20, O22 != null || (O22 instanceof TL_account.requirementToContactEmpty));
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
        tr5Var = this.r0;
        ira iraVar2222 = this.T0;
        if (tr5Var == null) {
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
        ku8Var = this.a0;
        if (ku8Var == null) {
        }
        X3(z);
        i4(z16);
    }

    public final void L2(boolean z) {
        boolean c0 = ne2.c0(this.F2);
        TLRPC.Chat chat = this.F2;
        qj.r(this, false, chat, null, false, c0 || z || (chat != null && chat.creator), z, !c0, new lu8(this, (byte) 10));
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
        drawable.setColorFilter(new PorterDuffColorFilter(xtb.v0(xtb.F8, this.A0), PorterDuff.Mode.SRC_IN));
        this.W6 = drawable;
        Drawable drawable2 = getParentActivity().getDrawable(R.drawable.msg_gallery_locked2);
        drawable2.setColorFilter(new PorterDuffColorFilter(lo2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
        this.V0.setIcon(new ca8(drawable, drawable2, ol.M(1.0f), -ol.M(1.0f)));
    }

    public final void M1(Context context) {
        int i;
        this.a1 = new x70(context, this.T0.getPopupLayout().getSwipeBack(), new gw8((Object) this, (byte) 0), false, 0, this.A0);
        if (this.i1 > 0 || this.e1 > 0) {
            int v0 = xtb.v0(xtb.n6, this.A0);
            x70 x70Var = this.a1;
            na6 na6Var = (na6) x70Var.e;
            if (na6Var != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) pf6.M0(2131753833, null));
                spannableStringBuilder.append((CharSequence) "\n\n");
                spannableStringBuilder.append((CharSequence) ol.L2(pf6.M0(2131753832, null), v0, new e00(x70Var, (byte) 6)));
                na6Var.setText(spannableStringBuilder);
            }
        }
        TLRPC.UserFull userFull = this.w2;
        if (userFull == null) {
            TLRPC.ChatFull chatFull = this.v2;
            i = chatFull != null ? chatFull.ttl_period : 0;
        } else {
            i = userFull.ttl_period;
        }
        pyb a = pyb.a(i);
        this.t0 = a;
        this.Z0 = this.T0.i(0, a, pf6.M0(2131753831, null), (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.a1.b);
        this.T0.a(-1);
        I3();
    }

    public final void M3() {
        N3(this.m6);
    }

    public final void N1() {
        if (this.fragmentView == null || !this.u6 || this.z2 == null || getParentActivity() == null) {
            return;
        }
        xx8 xx8Var = this.G6;
        if (xx8Var != null) {
            xx8Var.b(this.z2);
            this.G6.invalidate();
        } else {
            xx8 xx8Var2 = new xx8(this, this.z2);
            this.G6 = xx8Var2;
            ((FrameLayout) this.fragmentView).addView(xx8Var2, tye.e(-1, -1, 55));
        }
    }

    public final boolean N2() {
        return getMessagesController().O1().J(a()) && !this.q1;
    }

    public final void N3(float f) {
        int S0;
        pg7 pg7Var = this.n6;
        if (pg7Var != null) {
            S0 = lo2.f(0.25f, pg7Var.m(xtb.I.o()), -1);
        } else {
            S0 = ol.S0(this.W5, 1.0f, xtb.v0(xtb.qi, this.A0), xtb.v0(xtb.Fj, this.A0));
        }
        int f2 = lo2.f(f, S0, -1);
        int i = xtb.Fj;
        int f3 = lo2.f(Math.max(this.W5, this.G5), f2, xtb.v0(i, this.A0));
        bm bmVar = this.G;
        if (bmVar != null) {
            bmVar.k(Integer.valueOf(f3));
        }
        bm bmVar2 = this.H;
        if (bmVar2 != null) {
            bmVar2.k(Integer.valueOf(lo2.f(this.W5, lo2.f(f, S0, -1711276033), xtb.v0(i, this.A0))));
        }
        this.e0.setColor(f3);
        this.m6 = f;
    }

    public final void O1(Context context) {
        bra braVar = this.simpleActionBar;
        if (braVar != null) {
            ol.C2(braVar);
        }
        fw8 fw8Var = new fw8(this, context, this.A0);
        this.simpleActionBar = fw8Var;
        fw8Var.setTitlesAlpha(0.0f);
        if (!this.r5 && !this.J0 && this.J1 != 0 && this.M1 && !this.N1) {
            this.simpleActionBar.setAlpha(0.0f);
        }
        this.simpleActionBar.setOccupyStatusBar(this.actionBar.getOccupyStatusBar());
        this.simpleActionBar.setMenuOverlayProvider(new vg0(this, (byte) 5));
        boolean z = this.J0;
        bra braVar2 = this.simpleActionBar;
        if (z) {
            braVar2.setBackButtonImage(R.drawable.outline_header_qr_24);
            this.simpleActionBar.setBackButtonContentDescription(pf6.M0(2131746214, null));
        } else {
            braVar2.setBackButtonImage(R.drawable.ic_ab_back);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new bt8(this, (byte) 3));
        if (this.J0) {
            return;
        }
        View backButton = this.simpleActionBar.getBackButton();
        backButton.setOnLongClickListener(new v0(this, backButton, (byte) 7));
    }

    public final void O2(boolean z) {
        float f;
        float f2;
        af0 currentItemView;
        float f3;
        float f4;
        TLRPC.ChatFull chatFull;
        this.glassEngine.g();
        int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? ol.m : 0);
        float D1 = D1();
        S3();
        iv8 iv8Var = this.a;
        if (iv8Var != null && !this.G1) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) iv8Var.getLayoutParams();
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
            float translationY = this.actionBar.getTranslationY() + (dn9.v(D1, 1.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f, this.actionBar.getOccupyStatusBar() ? ol.m : 0) - ol.M(21.0f));
            if (this.G1) {
                this.b2 = translationY;
            } else {
                uz8 uz8Var = this.u0;
                if (uz8Var != null) {
                    f4 = -ol.M(29.0f);
                    pr7 pr7Var = uz8Var.n;
                    if (pr7Var != null && pr7Var.c) {
                        f4 = pr7Var.e.centerY();
                    }
                } else {
                    f4 = -ol.M(29.0f);
                }
                this.b2 = ol.S1(f4, this.actionBar.getTranslationY() + ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? ol.m : 0)) - ol.M(21.0f)), D1);
            }
            float f5 = this.G1 ? this.S1 : this.Q1;
            float f6 = d2;
            if (f5 > f6 || this.q2) {
                f = 2.0f;
                float w = ny6.w(f5 - f6, (this.a.getMeasuredWidth() - currentActionBarHeight) - e2(), 1.0f, 0.0f);
                this.i2 = w;
                f2 = 18.0f;
                this.c2 = (ol.S1(2.2857144f, 3.2857144f, Math.min(1.0f, w * 3.0f)) / 100.0f) * 42.0f;
                this.d2 = 0.0f;
                uv8 uv8Var = this.v0;
                if (uv8Var != null) {
                    uv8Var.invalidate();
                }
                qz8 qz8Var = this.w0;
                if (qz8Var != null) {
                    qz8Var.invalidate();
                }
                float min = Math.min(ol.O(2000.0f), Math.max(ol.O(1100.0f), Math.abs(this.j2))) / ol.O(1100.0f);
                X1();
                boolean z2 = this.p2;
                int i = es7.u4;
                float[] fArr = this.n2;
                if (!z2 || (!this.G0 && this.i2 < 0.33f)) {
                    if (this.q2) {
                        this.q2 = false;
                        es7.e().k(i, Boolean.TRUE);
                        ira iraVar = this.T0;
                        if (iraVar != null) {
                            iraVar.u(21);
                            if (this.r0 != null) {
                                this.T0.u(33);
                                this.T0.u(34);
                                this.T0.u(35);
                                this.T0.S(36);
                                this.T0.S(31);
                            }
                        }
                        ira iraVar2 = this.U0;
                        if (iraVar2 != null) {
                            iraVar2.setEnabled(!this.z1);
                        }
                        this.N.f(false, min);
                        this.p0.b(min);
                        this.k2.cancel();
                        this.f0.getImageReceiver().u0 = true;
                        this.f0.getImageReceiver().w0(false);
                        float T1 = ol.T1(this.m2, fArr);
                        fArr[0] = T1;
                        fArr[1] = 0.0f;
                        this.k2.setInterpolator(j63.j);
                        boolean z3 = this.o2;
                        ValueAnimator valueAnimator = this.k2;
                        if (z3) {
                            valueAnimator.setDuration(0L);
                        } else {
                            valueAnimator.setDuration((long) ((T1 * 250.0f) / min));
                        }
                        this.d1.setBackgroundColor(xtb.v0(xtb.a7, this.A0));
                        if (!this.I0 && (currentItemView = this.o0.getCurrentItemView()) != null) {
                            boolean z4 = currentItemView.getImageReceiver().t() instanceof jjc;
                            rv8 rv8Var = this.f0;
                            if (z4) {
                                rv8Var.b0 = false;
                            } else {
                                rv8Var.b0 = true;
                                rv8Var.setForegroundImageDrawable(currentItemView.getImageReceiver().u());
                            }
                        }
                        this.k2.addListener(new vv8(this, (byte) 5));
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
                        this.r.setTranslationX(g2(this.g2, this.C6));
                        this.r.setTranslationY(h2(this.h2));
                        K3();
                    }
                } else {
                    if (!this.q2) {
                        if (this.T0 != null) {
                            boolean q2 = q2();
                            ira iraVar3 = this.T0;
                            if (q2) {
                                iraVar3.u(21);
                            } else {
                                iraVar3.S(21);
                            }
                            if (this.r0 != null) {
                                this.T0.S(36);
                                this.T0.S(34);
                                this.T0.S(35);
                                this.T0.u(33);
                                this.T0.u(31);
                            }
                        }
                        ira iraVar4 = this.U0;
                        if (iraVar4 != null) {
                            iraVar4.setEnabled(false);
                        }
                        this.q2 = true;
                        es7.e().k(i, Boolean.TRUE);
                        this.N.f(true, min);
                        this.p0.b(min);
                        this.o0.setCreateThumbFromParent(true);
                        this.o0.getAdapter().g();
                        this.k2.cancel();
                        float T12 = ol.T1(this.m2, fArr);
                        fArr[0] = T12;
                        fArr[1] = 1.0f;
                        uv8 uv8Var2 = this.v0;
                        if (uv8Var2 == null || uv8Var2.x.isEmpty()) {
                            this.k2.setInterpolator(j63.j);
                            this.k2.setDuration((long) (((1.0f - T12) * 250.0f) / min));
                        } else {
                            this.k2.setInterpolator(new ya4((byte) 1));
                            this.k2.setDuration((long) ((((1.0f - T12) * 1.3f) * 250.0f) / min));
                        }
                        this.k2.addListener(new vv8(this, (byte) 4));
                        View m = this.c.m(0);
                        if (!this.P1 && m != null) {
                            this.O1 = true;
                            this.a.B0(((m.getTop() - this.a.getMeasuredWidth()) - X1()) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? ol.m : 0), (int) this.k2.getDuration(), (Interpolator) this.k2.getInterpolator());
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
                        float M = (this.G1 && this.J1 == 2) ? (-(1.0f - this.T1)) * ol.M(50.0f) : 0.0f;
                        this.f.setTranslationX(ol.O(18.0f) - this.f.getLeft());
                        this.f.setTranslationY((((f7 - X1()) - ol.O(30.0f)) - this.f.getBottom()) + M);
                        this.r.setTranslationX(g2(ol.O(16.0f) - this.r.getLeft(), 0.0f));
                        this.r.setTranslationY(h2((((f7 - X1()) - ol.O(10.0f)) - this.r.getBottom()) + M));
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
                float translationY2 = this.actionBar.getTranslationY() + (((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / f) + (this.actionBar.getOccupyStatusBar() ? ol.m : 0)) - (ol.p * 21.0f));
                this.f.setPivotY(r6.getMeasuredHeight());
                this.f.setScaleX(1.38f);
                this.f.setScaleY(1.38f);
                this.c2 = ol.V1(this.T1, 42, es7.T1) / 100.0f;
                this.d2 = 0.0f;
                uv8 uv8Var3 = this.v0;
                if (uv8Var3 != null) {
                    uv8Var3.setExpandProgress(1.0f);
                }
                qz8 qz8Var2 = this.w0;
                if (qz8Var2 != null) {
                    qz8Var2.setExpandProgress(1.0f);
                }
                this.f0.setRoundRadiusForExpand((int) ol.S1(m2(), 0.0f, this.T1));
                this.Y.setTranslationX(ol.S1(f8, 0.0f, this.T1));
                this.Y.setTranslationY(ol.S1((float) Math.ceil(translationY2), 0.0f, this.T1));
                float measuredWidth = ((this.c2 * 100.0f) / 42.0f) * (this.Y.getMeasuredWidth() - ol.M(42.0f));
                this.i0.setTranslationX(this.Y.getX() + ol.M(16.0f) + measuredWidth);
                this.i0.setTranslationY(this.Y.getY() + ol.M(-10.0f) + measuredWidth);
                this.j0.setTranslationX(this.Y.getX() + ol.M(28.0f) + measuredWidth);
                this.j0.setTranslationY(this.Y.getY() + ol.M(26.5f) + measuredWidth);
                this.k0.setTranslationX(this.Y.getX() + ol.M(28.0f) + measuredWidth);
                this.k0.setTranslationY(this.Y.getY() + ol.M(24.0f) + measuredWidth);
                this.l0.setTranslationX(this.Y.getX() + ol.M(28.0f) + measuredWidth);
                this.l0.setTranslationY(this.Y.getY() + ol.M(24.0f) + measuredWidth);
                this.Y.setScaleX(this.c2);
                this.Y.setScaleY(this.c2);
                this.o0.setAlpha(0.0f);
                this.o0.setVisibility(0);
                rv8 rv8Var2 = this.f0;
                float f9 = this.T1;
                float f10 = this.c2;
                rv8Var2.I = f9;
                rv8Var2.J = f10;
                rv8Var2.H = true;
                this.N.e(false, f9);
                this.actionBar.L(lo2.f(this.T1, this.n6 != null ? -1 : xtb.v0(xtb.v8, this.A0), -1), false);
                iz9 iz9Var = this.L;
                if (iz9Var != null) {
                    iz9Var.b(lo2.f(this.T1, xtb.v0(xtb.h8, this.A0), -1275068417));
                }
                Drawable drawable = this.x;
                if (drawable != null) {
                    drawable.setColorFilter(this.n6 == null ? lo2.f(this.T1, xtb.v0(xtb.gd, this.A0), -1) : -1, PorterDuff.Mode.MULTIPLY);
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
                layoutParams3.width = (int) ol.S1(ol.O(100.0f), this.a.getMeasuredWidth() / this.c2, this.T1);
                layoutParams3.height = (int) ol.S1(ol.O(100.0f), (this.Q1 + currentActionBarHeight) / this.c2, this.T1);
                this.Y.requestLayout();
                K3();
            } else if (f5 <= f6) {
                if (z5) {
                    this.c2 = ol.V1(D1, 42, 96) / 100.0f;
                    this.d2 = 0.0f;
                    f3 = 1.0f;
                } else {
                    uz8 uz8Var2 = this.u0;
                    this.c2 = ol.S1(uz8Var2 != null ? uz8Var2.getHiddenAvatarSizeDp() : 24.0f, 96.0f, D1) / 100.0f;
                    f3 = 1.0f;
                    this.d2 = 1.0f - D1;
                }
                ku8 ku8Var = this.a0;
                if (ku8Var != null) {
                    if (this.G1) {
                        ku8Var.setAlpha(this.T1);
                    } else {
                        ku8Var.setAlpha(f3);
                    }
                }
                uv8 uv8Var4 = this.v0;
                if (uv8Var4 != null) {
                    uv8Var4.invalidate();
                }
                qz8 qz8Var3 = this.w0;
                if (qz8Var3 != null) {
                    qz8Var3.h = this.G1;
                    float l = Utilities.l((D1 - 0.3f) / 0.7f);
                    if (qz8Var3.f != l) {
                        qz8Var3.f = l;
                        qz8Var3.invalidate();
                    }
                }
                float S1 = this.G1 ? ol.S1(j2(0), 1.12f, D1) : (0.12f * D1) + 1.0f;
                ValueAnimator valueAnimator3 = this.k2;
                if (valueAnimator3 == null || !valueAnimator3.isRunning()) {
                    this.Y.setScaleX(this.c2);
                    this.Y.setScaleY(this.c2);
                    W1();
                    this.Y.setTranslationY((float) Math.ceil(this.b2));
                    float M2 = (((this.c2 * 100.0f) / 42.0f) * ol.M(42.0f)) - ol.M(42.0f);
                    this.i0.setTranslationX(this.Y.getX() + ol.M(16.0f) + M2);
                    this.i0.setTranslationY(this.Y.getY() + ol.M(-10.0f) + M2);
                    this.j0.setTranslationX(this.Y.getX() + ol.M(28.0f) + M2);
                    this.j0.setTranslationY(this.Y.getY() + ol.M(26.5f) + M2);
                    this.k0.setTranslationX(this.Y.getX() + ol.M(28.0f) + M2);
                    this.k0.setTranslationY(this.Y.getY() + ol.M(24.0f) + M2);
                    this.l0.setTranslationX(this.Y.getX() + ol.M(28.0f) + M2);
                    this.l0.setTranslationY(this.Y.getY() + ol.M(24.0f) + M2);
                } else {
                    ValueAnimator valueAnimator4 = this.k2;
                    vv8 vv8Var = this.e6;
                    valueAnimator4.removeListener(vv8Var);
                    this.k2.addListener(vv8Var);
                }
                float O = ((ol.O(8.0f) + (this.Y.getScaleY() * this.Y.getHeight())) * (this.G1 ? this.T1 : D1)) + ((float) Math.floor(translationY));
                this.f2 = jg4.A(1.0f, this.T1, 0.0f, (ol.M(7.0f) * D1) + ol.M(1.3f) + O);
                this.h2 = (((float) Math.floor(ol.p * 11.0f)) * D1) + O + ol.M(24.0f);
                float M3 = this.G1 ? (this.k6 - ol.M(109.0f)) + ol.M(48.0f) : -ol.O(46.0f);
                qx8 qx8Var = this.F6;
                if (qx8Var != null) {
                    qx8Var.setAlpha((int) (255.0f * D1));
                }
                int measuredWidth2 = this.a.getMeasuredWidth();
                this.f.setScaleX(S1);
                this.f.setScaleY(S1);
                float S12 = this.G1 ? ol.S1(j2(1), 1.0f, D1) : 1.0f;
                this.r.setScaleX(S12);
                this.r.setScaleY(S12);
                P2(0, D1, false);
                FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
                float f11 = measuredWidth2 / f;
                float min2 = f11 - (((Math.min(this.f.getExactWidth(), layoutParams4.width) * S1) * 0.5f) + layoutParams4.leftMargin);
                float f12 = ((FrameLayout.LayoutParams) this.r.getLayoutParams()).width;
                float paddingLeft = (this.v5 || this.r.getExactWidth() > (f12 - ((float) this.r.getPaddingLeft())) - ((float) this.r.getPaddingRight())) ? 0.0f : this.r.getPaddingLeft();
                float min3 = f11 - ((Math.min(this.r.getExactWidth(), f12) * 0.5f) + (r7.leftMargin + paddingLeft));
                this.e2 = min2;
                this.g2 = min3;
                this.C6 = paddingLeft;
                if (this.G1) {
                    min2 = ol.S1(k2(M3, 0, this.f), min2, D1);
                    min3 = ol.S1(k2(M3, 1, this.r), min3, D1);
                }
                ValueAnimator valueAnimator5 = this.k2;
                if (valueAnimator5 == null || !valueAnimator5.isRunning()) {
                    this.f.setTranslationX(min2);
                    this.f.setTranslationY(this.f2);
                    this.r.setTranslationX(g2(min3, this.C6 * D1));
                    this.r.setTranslationY(h2(this.h2));
                }
                FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
                int i4 = layoutParams5.width;
                int min4 = Math.min(layoutParams5.width, (int) ((((ol.P1() ? ol.M(490.0f) : ol.q.x) - ol.M(f2)) / this.f.getScaleX()) - (this.f.getTranslationX() + layoutParams5.leftMargin)));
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

    @Override // sr5
    public final void P(boolean z, boolean z2) {
        qf5 qf5Var = this.h0;
        if (qf5Var == null) {
            return;
        }
        qf5Var.setProgress(0.0f);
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
                int M = !ol.P1() ? ol.M(490.0f) : ol.q.x;
                bra braVar = this.simpleActionBar;
                int max = M - (((int) Math.max(ol.M(64.0f), (braVar == null ? braVar.E().getTargetPillWidth() : ol.M(46.0f)) + ol.M(18.0f))) << 1);
                int i4 = (int) (max / (i == 0 ? scaleX : 1.0f));
                if (i == 0) {
                    i2 = i;
                } else {
                    int M2 = M - (ol.M(18.0f) << 1);
                    int i5 = (int) (M2 / f2);
                    i2 = M2;
                    i = i5;
                }
                j63 j63Var = j63.i;
                int V1 = ol.V1(j63Var.getInterpolation(f), i4, i);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f.getLayoutParams();
                int i6 = layoutParams.width;
                layoutParams.width = (int) Math.ceil(V1);
                if (z) {
                    int min = Math.min(layoutParams.width, (int) (((M - ol.M(18.0f)) / this.f.getScaleX()) - (this.f.getTranslationX() + layoutParams.leftMargin)));
                    layoutParams.width = min;
                    if (min != i6) {
                        this.f.requestLayout();
                    }
                }
                int V12 = ol.V1(j63Var.getInterpolation(f), max, i2);
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.r.getLayoutParams();
                i3 = layoutParams2.width;
                ceil = (int) Math.ceil(V12);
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
        if (!ol.P1()) {
        }
        bra braVar2 = this.simpleActionBar;
        int max2 = M - (((int) Math.max(ol.M(64.0f), (braVar2 == null ? braVar2.E().getTargetPillWidth() : ol.M(46.0f)) + ol.M(18.0f))) << 1);
        int i42 = (int) (max2 / (i == 0 ? scaleX : 1.0f));
        if (i == 0) {
        }
        j63 j63Var2 = j63.i;
        int V13 = ol.V1(j63Var2.getInterpolation(f), i42, i);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
        int i62 = layoutParams3.width;
        layoutParams3.width = (int) Math.ceil(V13);
        if (z) {
        }
        int V122 = ol.V1(j63Var2.getInterpolation(f), max2, i2);
        FrameLayout.LayoutParams layoutParams22 = (FrameLayout.LayoutParams) this.r.getLayoutParams();
        i3 = layoutParams22.width;
        ceil = (int) Math.ceil(V122);
        layoutParams22.width = ceil;
        if (i3 == ceil) {
        }
    }

    public final void P3() {
        if (this.q1 || !ne2.c0(this.F2)) {
            return;
        }
        fu7 notificationsController = getNotificationsController();
        notificationsController.getMessagesStorage().a.c(new kg2((Object) notificationsController, -this.f1, (Object) new dv8(this, (byte) 0), (byte) 6));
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
        ofFloat.addUpdateListener(new yu8(this, b));
        this.q6.playTogether(arrayList);
        this.q6.setDuration(z ? 150L : 220L);
        if (!z) {
            this.q6.addListener(new vv8(this, (byte) 6));
        }
        this.q6.start();
    }

    public final void Q3(float f) {
        hx8 hx8Var;
        ValueAnimator valueAnimator;
        if (this.q2 || ((hx8Var = this.N) != null && (valueAnimator = hx8Var.h) != null && valueAnimator.isRunning())) {
            ViewGroup.LayoutParams layoutParams = this.N.getLayoutParams();
            layoutParams.width = this.a.getMeasuredWidth();
            layoutParams.height = (int) (this.Q1 + f);
            this.N.requestLayout();
        }
        sx8 sx8Var = this.d1;
        if (sx8Var != null) {
            sx8Var.F.setTranslate(0.0f, this.b2 - sx8Var.y);
            sx8 sx8Var2 = this.d1;
            RadialGradient radialGradient = sx8Var2.E;
            if (radialGradient != null) {
                radialGradient.setLocalMatrix(sx8Var2.F);
            }
            this.d1.invalidate();
        }
        O3();
        H3();
        a4();
    }

    @Override // noa
    public final void R() {
        moa moaVar;
        qw8 qw8Var = this.O;
        if (qw8Var != null && (moaVar = this.R) != null) {
            qw8Var.setNewMediaCounts(moaVar.c);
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
        cy5 K = cy5.K(this, view);
        K.Z(this.a.Z0(view, false));
        K.w = false;
        K.l(R.drawable.msg_copy, pf6.M0(2131751724, null), new w96(this, (byte) 4), this.w2 != null);
        K.b(R.drawable.msg_edit, pf6.M0(2131751292, null), new w96(this, (byte) 5), false);
        K.b(R.drawable.msg_delete, pf6.M0(2131746035, null), new ni7((Object) this, i, (byte) 9), true);
        K.c0();
    }

    public final void R2(boolean z) {
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e1));
        if (X1 != null) {
            if (this.s2 && !zg7.J2(X1)) {
                if (!this.k1 || z) {
                    qj.r(this, false, this.F2, X1, this.E2 != null, true, false, true, new fv8(this, X1));
                    return;
                } else {
                    getMessagesController().s5(new w96(this, (byte) 25), this.e1);
                    finishFragment();
                    return;
                }
            }
            if (this.k1) {
                getMessagesController().s5(null, this.e1);
                if (b41.a(this)) {
                    b41.d(this, false).j();
                    return;
                }
                return;
            }
            if (this.l1) {
                qj.g0(this, this.e1, X1, null, this.E2, false, null, new ag1(this, (byte) 5), this.A0);
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.A0, getParentActivity());
            String M0 = pf6.M0(2131753677, null);
            pd pdVar = alertDialog$Builder.a;
            pdVar.S = M0;
            pdVar.U = ol.T2(pf6.a0("AreYouSureBlockContact2", null, 2131754104, ix2.m(0, X1.first_name, X1.last_name)));
            alertDialog$Builder.j(pf6.M0(2131753678, null), new lu8(this, (byte) 9));
            alertDialog$Builder.g(pf6.M0(2131752562, null), null);
            showDialog(pdVar);
            TextView textView = (TextView) pdVar.c(-1);
            if (textView != null) {
                vub.X(textView, xtb.q7, this.A0);
            }
        }
    }

    public final void R3() {
        float min = Math.min(this.d2, 0.25f) / 0.25f;
        boolean z = this.q1;
        uz8 uz8Var = this.u0;
        if (z) {
            uz8Var.setAlpha(1.0f - min);
            this.u0.setBlurIntensity(0.0f);
            this.u0.setGooeyEnabled(false);
            this.u0.setVisibility(this.d2 >= 1.0f ? 8 : 0);
        } else {
            uz8Var.setHideProgress(this.d2);
        }
        uv8 uv8Var = this.v0;
        if (uv8Var != null && this.J1 != 2) {
            float f = this.d2;
            uv8Var.setAlpha(f > 0.0f ? ol.S1(1.0f, 0.0f, ol.y1(f, 0.0f, 0.5f)) : 1.0f);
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
                String M0 = pf6.M0(2131751724, null);
                String M02 = pf6.M0(2131743833, null);
                if (i == this.L3 || i == this.K3 || i == this.X2) {
                    str = userFull.about;
                    if (i == this.X2) {
                        M02 = pf6.M0(2131753706, null);
                    }
                } else if (i == this.P3) {
                    str = ty7.k0(this.currentAccount, f, userFull.business_work_hours);
                    M0 = pf6.M0(2131746379, null);
                    M02 = pf6.M0(2131752734, null);
                } else if (i == this.Q3) {
                    str = userFull.business_location.address;
                    M0 = pf6.M0(2131746374, null);
                    M02 = pf6.M0(2131752666, null);
                } else if (i == this.M3) {
                    str = mhc.p(f);
                    if (str != null) {
                        str = "@".concat(str);
                    }
                    M0 = pf6.M0(2131746392, null);
                    M02 = pf6.M0(2131743306, null);
                } else if (i == this.H3) {
                    str = f.phone;
                    M02 = pf6.M0(2131747009, null);
                } else if (i == this.V2) {
                    str = UserInfoActivity.d0(this.w2.birthday);
                    M02 = pf6.M0(2131753701, null);
                } else {
                    str = null;
                }
                cy5 K = cy5.K(this, view);
                K.Z(this.a.Z0(view, false));
                K.w = false;
                K.i = (byte) 3;
                byte b2 = 8;
                if (i == this.Q3 && (tL_businessLocation = userFull.business_location) != null) {
                    if (tL_businessLocation.geo_point != null) {
                        K.b(R.drawable.msg_view_file, pf6.M0(2131746370, null), new w96(this, (byte) 6), false);
                    }
                    K.b(R.drawable.msg_map, pf6.M0(2131746372, null), new w96(this, b2), false);
                }
                byte b3 = 11;
                if (str != null) {
                    K.b(R.drawable.msg_copy, M0, new bb8(this, str, M02, b3), false);
                }
                final byte b4 = 1;
                if (i == this.P3) {
                    K.b(R.drawable.msg_edit, pf6.M0(2131746378, null), new w96(this, (byte) 9), false);
                    K.b(R.drawable.msg_delete, pf6.M0(2131746377, null), new Runnable(this) { // from class: su8
                        public final /* synthetic */ ProfileActivity b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b5 = b;
                            final int i2 = i;
                            final TLRPC.UserFull userFull2 = userFull;
                            final ProfileActivity profileActivity = this.b;
                            switch (b5) {
                                case 0:
                                    RectF rectF = ProfileActivity.Z6;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M03 = pf6.M0(2131752735, null);
                                    pd pdVar = alertDialog$Builder.a;
                                    pdVar.S = M03;
                                    pdVar.U = pf6.M0(2131752736, null);
                                    final byte b6 = 0;
                                    alertDialog$Builder.j(pf6.M0(2131746035, null), new md() { // from class: uu8
                                        @Override // md
                                        public final void n(pd pdVar2, int i3) {
                                            byte b7 = b6;
                                            int i4 = i2;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b7) {
                                                case 0:
                                                    RectF rectF2 = ProfileActivity.Z6;
                                                    TL_account.updateBusinessWorkHours updatebusinessworkhours = new TL_account.updateBusinessWorkHours();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinessworkhours, new wu8(profileActivity2, (byte) 0));
                                                    profileActivity2.f4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF3 = ProfileActivity.Z6;
                                                    TL_account.updateBusinessLocation updatebusinesslocation = new TL_account.updateBusinessLocation();
                                                    userFull3.business_location = null;
                                                    userFull3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinesslocation, new wu8(profileActivity2, (byte) 3));
                                                    profileActivity2.f4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                                    profileActivity.showDialog(pdVar);
                                    break;
                                default:
                                    RectF rectF2 = ProfileActivity.Z6;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = pf6.M0(2131752667, null);
                                    pd pdVar2 = alertDialog$Builder2.a;
                                    pdVar2.S = M04;
                                    pdVar2.U = pf6.M0(2131752668, null);
                                    final byte b7 = 1;
                                    alertDialog$Builder2.j(pf6.M0(2131746035, null), new md() { // from class: uu8
                                        @Override // md
                                        public final void n(pd pdVar22, int i3) {
                                            byte b72 = b7;
                                            int i4 = i2;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b72) {
                                                case 0:
                                                    RectF rectF22 = ProfileActivity.Z6;
                                                    TL_account.updateBusinessWorkHours updatebusinessworkhours = new TL_account.updateBusinessWorkHours();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinessworkhours, new wu8(profileActivity2, (byte) 0));
                                                    profileActivity2.f4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF3 = ProfileActivity.Z6;
                                                    TL_account.updateBusinessLocation updatebusinesslocation = new TL_account.updateBusinessLocation();
                                                    userFull3.business_location = null;
                                                    userFull3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinesslocation, new wu8(profileActivity2, (byte) 3));
                                                    profileActivity2.f4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(pf6.M0(2131752562, null), null);
                                    profileActivity.showDialog(pdVar2);
                                    break;
                            }
                        }
                    }, true);
                } else if (i == this.Q3) {
                    K.b(R.drawable.msg_edit, pf6.M0(2131746373, null), new w96(this, (byte) 10), false);
                    K.b(R.drawable.msg_delete, pf6.M0(2131746371, null), new Runnable(this) { // from class: su8
                        public final /* synthetic */ ProfileActivity b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b5 = b4;
                            final int i2 = i;
                            final TLRPC.UserFull userFull2 = userFull;
                            final ProfileActivity profileActivity = this.b;
                            switch (b5) {
                                case 0:
                                    RectF rectF = ProfileActivity.Z6;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M03 = pf6.M0(2131752735, null);
                                    pd pdVar = alertDialog$Builder.a;
                                    pdVar.S = M03;
                                    pdVar.U = pf6.M0(2131752736, null);
                                    final byte b6 = 0;
                                    alertDialog$Builder.j(pf6.M0(2131746035, null), new md() { // from class: uu8
                                        @Override // md
                                        public final void n(pd pdVar22, int i3) {
                                            byte b72 = b6;
                                            int i4 = i2;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b72) {
                                                case 0:
                                                    RectF rectF22 = ProfileActivity.Z6;
                                                    TL_account.updateBusinessWorkHours updatebusinessworkhours = new TL_account.updateBusinessWorkHours();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinessworkhours, new wu8(profileActivity2, (byte) 0));
                                                    profileActivity2.f4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF3 = ProfileActivity.Z6;
                                                    TL_account.updateBusinessLocation updatebusinesslocation = new TL_account.updateBusinessLocation();
                                                    userFull3.business_location = null;
                                                    userFull3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinesslocation, new wu8(profileActivity2, (byte) 3));
                                                    profileActivity2.f4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                                    profileActivity.showDialog(pdVar);
                                    break;
                                default:
                                    RectF rectF2 = ProfileActivity.Z6;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = pf6.M0(2131752667, null);
                                    pd pdVar2 = alertDialog$Builder2.a;
                                    pdVar2.S = M04;
                                    pdVar2.U = pf6.M0(2131752668, null);
                                    final byte b7 = 1;
                                    alertDialog$Builder2.j(pf6.M0(2131746035, null), new md() { // from class: uu8
                                        @Override // md
                                        public final void n(pd pdVar22, int i3) {
                                            byte b72 = b7;
                                            int i4 = i2;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b72) {
                                                case 0:
                                                    RectF rectF22 = ProfileActivity.Z6;
                                                    TL_account.updateBusinessWorkHours updatebusinessworkhours = new TL_account.updateBusinessWorkHours();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinessworkhours, new wu8(profileActivity2, (byte) 0));
                                                    profileActivity2.f4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF3 = ProfileActivity.Z6;
                                                    TL_account.updateBusinessLocation updatebusinesslocation = new TL_account.updateBusinessLocation();
                                                    userFull3.business_location = null;
                                                    userFull3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinesslocation, new wu8(profileActivity2, (byte) 3));
                                                    profileActivity2.f4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(pf6.M0(2131752562, null), null);
                                    profileActivity.showDialog(pdVar2);
                                    break;
                            }
                        }
                    }, true);
                } else if (i == this.M3) {
                    K.b(R.drawable.msg_edit, pf6.M0(2131746334, null), new w96(this, b3), false);
                } else if (i == this.L3 || i == this.K3 || i == this.X2) {
                    K.b(R.drawable.msg_edit, pf6.M0(2131746391, null), new w96(this, (byte) 12), false);
                } else if (i == this.H3) {
                    K.b(R.drawable.menu_storage_path, pf6.M0(2131746360, null), new w96(this, (byte) 13), false);
                } else if (i == this.V2) {
                    K.b(R.drawable.msg_edit, pf6.M0(2131746439, null), new Runnable(this) { // from class: ru8
                        public final /* synthetic */ ProfileActivity b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b5 = b;
                            final TLRPC.UserFull userFull2 = userFull;
                            final ProfileActivity profileActivity = this.b;
                            switch (b5) {
                                case 0:
                                    RectF rectF = ProfileActivity.Z6;
                                    profileActivity.showDialog((ky0) qj.l(profileActivity.getParentActivity(), pf6.M0(2131751195, null), pf6.M0(2131751200, null), userFull2.birthday, new u65(profileActivity, userFull2, (byte) 21), new w96(profileActivity, (byte) 14), false, false, profileActivity.A0).a);
                                    break;
                                case 1:
                                    RectF rectF2 = ProfileActivity.Z6;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M03 = pf6.M0(2131753702, null);
                                    pd pdVar = alertDialog$Builder.a;
                                    pdVar.S = M03;
                                    pdVar.U = pf6.M0(2131753703, null);
                                    final byte b6 = 1;
                                    alertDialog$Builder.j(pf6.M0(2131746035, null), new md() { // from class: tu8
                                        @Override // md
                                        public final void n(pd pdVar2, int i2) {
                                            byte b7 = b6;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b7) {
                                                case 0:
                                                    RectF rectF3 = ProfileActivity.Z6;
                                                    TL_account.updatePersonalChannel updatepersonalchannel = new TL_account.updatePersonalChannel();
                                                    updatepersonalchannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                    userFull3.personal_channel_id = 0L;
                                                    userFull3.personal_channel_message = 0;
                                                    userFull3.flags2 &= -65;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new wu8(profileActivity2, (byte) 1));
                                                    profileActivity2.Z3(false, false);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.Z6;
                                                    TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                    userFull3.birthday = null;
                                                    userFull3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().j2();
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new wu8(profileActivity2, (byte) 2));
                                                    profileActivity2.Z3(false, false);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                                    profileActivity.showDialog(pdVar);
                                    break;
                                default:
                                    RectF rectF3 = ProfileActivity.Z6;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = pf6.M0(2131746396, null);
                                    pd pdVar2 = alertDialog$Builder2.a;
                                    pdVar2.S = M04;
                                    pdVar2.U = pf6.M0(2131746397, null);
                                    final byte b7 = 0;
                                    alertDialog$Builder2.j(pf6.M0(2131746035, null), new md() { // from class: tu8
                                        @Override // md
                                        public final void n(pd pdVar22, int i2) {
                                            byte b72 = b7;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b72) {
                                                case 0:
                                                    RectF rectF32 = ProfileActivity.Z6;
                                                    TL_account.updatePersonalChannel updatepersonalchannel = new TL_account.updatePersonalChannel();
                                                    updatepersonalchannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                    userFull3.personal_channel_id = 0L;
                                                    userFull3.personal_channel_message = 0;
                                                    userFull3.flags2 &= -65;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new wu8(profileActivity2, (byte) 1));
                                                    profileActivity2.Z3(false, false);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.Z6;
                                                    TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                    userFull3.birthday = null;
                                                    userFull3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().j2();
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new wu8(profileActivity2, (byte) 2));
                                                    profileActivity2.Z3(false, false);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(pf6.M0(2131752562, null), null);
                                    profileActivity.showDialog(pdVar2);
                                    break;
                            }
                        }
                    }, false);
                    K.b(R.drawable.msg_delete, pf6.M0(2131746035, null), new Runnable(this) { // from class: ru8
                        public final /* synthetic */ ProfileActivity b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b5 = b4;
                            final TLRPC.UserFull userFull2 = userFull;
                            final ProfileActivity profileActivity = this.b;
                            switch (b5) {
                                case 0:
                                    RectF rectF = ProfileActivity.Z6;
                                    profileActivity.showDialog((ky0) qj.l(profileActivity.getParentActivity(), pf6.M0(2131751195, null), pf6.M0(2131751200, null), userFull2.birthday, new u65(profileActivity, userFull2, (byte) 21), new w96(profileActivity, (byte) 14), false, false, profileActivity.A0).a);
                                    break;
                                case 1:
                                    RectF rectF2 = ProfileActivity.Z6;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M03 = pf6.M0(2131753702, null);
                                    pd pdVar = alertDialog$Builder.a;
                                    pdVar.S = M03;
                                    pdVar.U = pf6.M0(2131753703, null);
                                    final byte b6 = 1;
                                    alertDialog$Builder.j(pf6.M0(2131746035, null), new md() { // from class: tu8
                                        @Override // md
                                        public final void n(pd pdVar22, int i2) {
                                            byte b72 = b6;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b72) {
                                                case 0:
                                                    RectF rectF32 = ProfileActivity.Z6;
                                                    TL_account.updatePersonalChannel updatepersonalchannel = new TL_account.updatePersonalChannel();
                                                    updatepersonalchannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                    userFull3.personal_channel_id = 0L;
                                                    userFull3.personal_channel_message = 0;
                                                    userFull3.flags2 &= -65;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new wu8(profileActivity2, (byte) 1));
                                                    profileActivity2.Z3(false, false);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.Z6;
                                                    TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                    userFull3.birthday = null;
                                                    userFull3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().j2();
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new wu8(profileActivity2, (byte) 2));
                                                    profileActivity2.Z3(false, false);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                                    profileActivity.showDialog(pdVar);
                                    break;
                                default:
                                    RectF rectF3 = ProfileActivity.Z6;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = pf6.M0(2131746396, null);
                                    pd pdVar2 = alertDialog$Builder2.a;
                                    pdVar2.S = M04;
                                    pdVar2.U = pf6.M0(2131746397, null);
                                    final byte b7 = 0;
                                    alertDialog$Builder2.j(pf6.M0(2131746035, null), new md() { // from class: tu8
                                        @Override // md
                                        public final void n(pd pdVar22, int i2) {
                                            byte b72 = b7;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b72) {
                                                case 0:
                                                    RectF rectF32 = ProfileActivity.Z6;
                                                    TL_account.updatePersonalChannel updatepersonalchannel = new TL_account.updatePersonalChannel();
                                                    updatepersonalchannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                    userFull3.personal_channel_id = 0L;
                                                    userFull3.personal_channel_message = 0;
                                                    userFull3.flags2 &= -65;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new wu8(profileActivity2, (byte) 1));
                                                    profileActivity2.Z3(false, false);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.Z6;
                                                    TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                    userFull3.birthday = null;
                                                    userFull3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().j2();
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new wu8(profileActivity2, (byte) 2));
                                                    profileActivity2.Z3(false, false);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(pf6.M0(2131752562, null), null);
                                    profileActivity.showDialog(pdVar2);
                                    break;
                            }
                        }
                    }, true);
                } else if (i == this.R2) {
                    TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(userFull.personal_channel_id));
                    if (M03 != null && ne2.K(M03, false) != null) {
                        K.b(R.drawable.msg_copy, pf6.M0(2131746395, null), new ns8(this, M03, b2), false);
                    }
                    K.b(R.drawable.msg_edit, pf6.M0(2131746398, null), new w96(this, (byte) 7), false);
                    final byte b5 = 2;
                    K.b(R.drawable.msg_delete, pf6.M0(2131746035, null), new Runnable(this) { // from class: ru8
                        public final /* synthetic */ ProfileActivity b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b52 = b5;
                            final TLRPC.UserFull userFull2 = userFull;
                            final ProfileActivity profileActivity = this.b;
                            switch (b52) {
                                case 0:
                                    RectF rectF = ProfileActivity.Z6;
                                    profileActivity.showDialog((ky0) qj.l(profileActivity.getParentActivity(), pf6.M0(2131751195, null), pf6.M0(2131751200, null), userFull2.birthday, new u65(profileActivity, userFull2, (byte) 21), new w96(profileActivity, (byte) 14), false, false, profileActivity.A0).a);
                                    break;
                                case 1:
                                    RectF rectF2 = ProfileActivity.Z6;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M032 = pf6.M0(2131753702, null);
                                    pd pdVar = alertDialog$Builder.a;
                                    pdVar.S = M032;
                                    pdVar.U = pf6.M0(2131753703, null);
                                    final byte b6 = 1;
                                    alertDialog$Builder.j(pf6.M0(2131746035, null), new md() { // from class: tu8
                                        @Override // md
                                        public final void n(pd pdVar22, int i2) {
                                            byte b72 = b6;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b72) {
                                                case 0:
                                                    RectF rectF32 = ProfileActivity.Z6;
                                                    TL_account.updatePersonalChannel updatepersonalchannel = new TL_account.updatePersonalChannel();
                                                    updatepersonalchannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                    userFull3.personal_channel_id = 0L;
                                                    userFull3.personal_channel_message = 0;
                                                    userFull3.flags2 &= -65;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new wu8(profileActivity2, (byte) 1));
                                                    profileActivity2.Z3(false, false);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.Z6;
                                                    TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                    userFull3.birthday = null;
                                                    userFull3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().j2();
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new wu8(profileActivity2, (byte) 2));
                                                    profileActivity2.Z3(false, false);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                                    profileActivity.showDialog(pdVar);
                                    break;
                                default:
                                    RectF rectF3 = ProfileActivity.Z6;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = pf6.M0(2131746396, null);
                                    pd pdVar2 = alertDialog$Builder2.a;
                                    pdVar2.S = M04;
                                    pdVar2.U = pf6.M0(2131746397, null);
                                    final byte b7 = 0;
                                    alertDialog$Builder2.j(pf6.M0(2131746035, null), new md() { // from class: tu8
                                        @Override // md
                                        public final void n(pd pdVar22, int i2) {
                                            byte b72 = b7;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b72) {
                                                case 0:
                                                    RectF rectF32 = ProfileActivity.Z6;
                                                    TL_account.updatePersonalChannel updatepersonalchannel = new TL_account.updatePersonalChannel();
                                                    updatepersonalchannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                    userFull3.personal_channel_id = 0L;
                                                    userFull3.personal_channel_message = 0;
                                                    userFull3.flags2 &= -65;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new wu8(profileActivity2, (byte) 1));
                                                    profileActivity2.Z3(false, false);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.Z6;
                                                    TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                    userFull3.birthday = null;
                                                    userFull3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().j2();
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new wu8(profileActivity2, (byte) 2));
                                                    profileActivity2.Z3(false, false);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(pf6.M0(2131752562, null), null);
                                    profileActivity.showDialog(pdVar2);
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
                brc.m(X1, z, z2, getParentActivity(), this.w2, getAccountInstance());
                return;
            }
            return;
        }
        if (this.f1 != 0) {
            le2 g1 = getMessagesController().g1(this.f1, false, null);
            TLRPC.Chat chat = this.F2;
            if (g1 != null) {
                brc.l(chat, null, false, null, getParentActivity(), this, getAccountInstance());
                return;
            }
            k5 accountInstance = getAccountInstance();
            if (getParentActivity() != null) {
                yz5.y0(getParentActivity(), -chat.id, accountInstance, new o98((Object) chat, (Object) this, (Object) accountInstance, (byte) 20));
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
            eu euVar = this.Z;
            if (euVar == null || this.R1 == D1) {
                return;
            }
            this.R1 = D1;
            euVar.invalidate();
        }
    }

    public final boolean T1() {
        View view;
        if ((this.J0 || (!ol.P1() && !this.o2)) && this.f0.getImageReceiver().E() && !ol.B1()) {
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
                iv8 iv8Var = this.a;
                View G = iv8Var.G(view);
                pd9 U = G != null ? iv8Var.U(G) : null;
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
        if (userFull == null || !mhc.c(userFull)) {
            if (this.F2 != null) {
                hk5.h.a();
            }
            showDialog(new h15(getParentActivity(), this.currentAccount, a(), null, null));
        } else {
            org.telegram.ui.ActionBar.e S = LaunchActivity.S();
            if (S != null) {
                z00.v(pf6.a0(null, null, 2131743383, uh3.s(a())), b41.b0(S), R.raw.error, 36);
            }
        }
    }

    public final void T3() {
        float f = 0.0f;
        if (!this.q1 && !this.G1) {
            int X1 = X1();
            f = X1 > 0 ? zze.a(1.0f - (this.Q1 / X1), 0.0f, 1.0f) : zze.a((this.d2 - 0.6f) / 0.4f, 0.0f, 1.0f);
        }
        float f2 = this.G5;
        if (f2 != f) {
            boolean z = ((f2 > 0.5f ? 1 : (f2 == 0.5f ? 0 : -1)) > 0) != ((f > 0.5f ? 1 : (f == 0.5f ? 0 : -1)) > 0);
            this.G5 = f;
            ot1 ot1Var = this.f;
            if (ot1Var != null) {
                ot1Var.setTextColor(this.J5);
            }
            tv8 tv8Var = this.r;
            if (tv8Var != null) {
                tv8Var.setTextColor(this.K5);
            }
            M3();
            if (z) {
                es7.e().k(es7.u4, Boolean.TRUE);
            }
            sx8 sx8Var = this.d1;
            if (sx8Var != null) {
                sx8Var.invalidate();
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
        getMessagesController().k(this.F2.id, getUserConfig().f(), null, this, true, new sv6((Object) this, z, (Object) zArr, (byte) 15), new hg((Object) this, (Object) zArr, z, (Object) this.parentLayout.getLastFragment(), (byte) 5));
        es7.e().k(es7.L4, new Object[0]);
    }

    public final void U3() {
        qw8 qw8Var = this.O;
        if (qw8Var == null || this.b6 == 0) {
            return;
        }
        int topPanelShift = qw8Var.getTopPanelShift();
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

    @Override // sr5
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        ol.d3(new zi1((sr5) this, inputFile, inputFile2, videoSize, d, str, photoSize2, photoSize, (byte) 5));
    }

    public final boolean V1() {
        ro5 ro5Var;
        if (this.J1 == 0 || (ro5Var = this.parentLayout) == null || ro5Var.getFragmentStack() == null || this.parentLayout.getFragmentStack().size() < 2 || !(this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2) instanceof bw1)) {
            return false;
        }
        finishFragment();
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x0052, code lost:
    
        if (r18 <= ol.M(76.0f)) goto L23;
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
                b41.A(this, z2, null).j();
                P3();
                this.a0.setNotifications(p2);
                return;
            }
        } else if (pf6.a0) {
        }
        if (pf6.a0 || f < view.getMeasuredWidth() - ol.M(76.0f)) {
            ee2 ee2Var = new ee2(getParentActivity(), this.currentAccount, null, true, new oi2((Object) this, j3, (byte) 5), this.A0);
            ee2Var.e(j3, this.g1, this.n5);
            if (ol.P1()) {
                ViewGroup view2 = this.parentLayout.getView();
                f3 = view2.getX() + view2.getPaddingLeft() + f;
                f4 = view2.getY() + view2.getPaddingTop() + f2;
            } else {
                f3 = f;
                f4 = f2;
            }
            if (z) {
                f4 += this.a0.getHeight() - ol.M(12.0f);
            }
            ee2Var.d(this, view, f3, f4, z);
            return;
        }
        qt7 qt7Var = (qt7) view;
        boolean z3 = qt7Var.e.h;
        boolean z4 = !z3;
        boolean x = getNotificationsController().x(j3, null, false, false);
        String p = fu7.p(j3, this.g1, false);
        int i = this.currentAccount;
        if (z3) {
            SharedPreferences.Editor edit = zg7.s1(i).X3.edit();
            if (x) {
                edit.putInt("notify2_" + p, 2);
                j = 1;
            } else {
                edit.remove("notify2_" + p);
                j = 0L;
            }
            getNotificationsController().N(j3);
            if (this.g1 == 0) {
                getMessagesStorage().G1(j3, j);
                TLRPC.Dialog dialog = (TLRPC.Dialog) getMessagesController().R.f(j3);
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
            SharedPreferences.Editor edit2 = zg7.s1(i).X3.edit();
            if (x) {
                edit2.remove("notify2_" + p);
            } else {
                edit2.putInt("notify2_" + p, 0);
            }
            if (this.g1 == 0) {
                getMessagesStorage().G1(j3, 0L);
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) getMessagesController().R.f(j3);
                if (dialog2 != null) {
                    dialog2.notify_settings = new TLRPC.TL_peerNotifySettings();
                }
            }
            edit2.apply();
        }
        P3();
        getNotificationsController().c0(j3, this.g1, true);
        qt7Var.setChecked(z4);
        b4(true);
    }

    public final void V3() {
        if (this.H5 == null || this.Z5 == null) {
            return;
        }
        qw8 qw8Var = this.O;
        boolean z = qw8Var != null && qw8Var.getParent() == this.a && this.O.isAttachedToWindow();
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

    @Override // ina
    public final void W() {
        int i;
        int i2;
        qw8 qw8Var = this.O;
        if (qw8Var == null || this.r == null) {
            return;
        }
        int closestTab = qw8Var.getClosestTab();
        int[] iArr = this.R.c;
        if (closestTab == 0) {
            if (iArr[7] <= 0 && iArr[6] <= 0) {
                int i3 = iArr[0];
                if (i3 <= 0) {
                    x3(pf6.M0(2131745124, null));
                    return;
                } else {
                    x3(pf6.G(i3, "Media", new Object[0]));
                    return;
                }
            }
            if (this.O.getPhotosVideosTypeFilter() == 1 || iArr[7] <= 0) {
                x3(pf6.G(iArr[6], "Photos", new Object[0]));
                return;
            }
            if (this.O.getPhotosVideosTypeFilter() == 2 || (i2 = iArr[6]) <= 0) {
                x3(pf6.G(iArr[7], "Videos", new Object[0]));
                return;
            }
            x3(pf6.G(i2, "Photos", new Object[0]) + ", " + pf6.G(iArr[7], "Videos", new Object[0]));
            return;
        }
        if (closestTab == 1) {
            int i4 = iArr[1];
            if (i4 <= 0) {
                x3(pf6.M0(2131750783, null));
                return;
            } else {
                x3(pf6.G(i4, "Files", new Object[0]));
                return;
            }
        }
        if (closestTab == 2) {
            int i5 = iArr[2];
            if (i5 <= 0) {
                x3(pf6.M0(2131743161, null));
                return;
            } else {
                x3(pf6.G(i5, "Voice", new Object[0]));
                return;
            }
        }
        if (closestTab == 3) {
            int i6 = iArr[3];
            if (i6 <= 0) {
                x3(pf6.M0(2131745126, null));
                return;
            } else {
                x3(pf6.G(i6, "Links", new Object[0]));
                return;
            }
        }
        if (closestTab == 4) {
            int i7 = iArr[4];
            if (i7 <= 0) {
                x3(pf6.M0(2131748062, null));
                return;
            } else {
                x3(pf6.G(i7, "MusicFiles", new Object[0]));
                return;
            }
        }
        if (closestTab == 5) {
            int i8 = iArr[5];
            if (i8 <= 0) {
                x3(pf6.M0(2131754875, null));
                return;
            } else {
                x3(pf6.G(i8, "GIFs", new Object[0]));
                return;
            }
        }
        if (closestTab == 6) {
            x3(pf6.G(this.w2.common_chats_count, "CommonGroups", new Object[0]));
            return;
        }
        if (closestTab == 7) {
            x3(this.r.getText());
            return;
        }
        if (closestTab == 8 || uoa.t0(closestTab)) {
            boolean z = this.s2;
            qw8 qw8Var2 = this.O;
            if (z) {
                x3(qw8Var2.O(false));
                return;
            } else if (qw8Var2.W(closestTab) > 0) {
                x3(pf6.G(this.O.W(closestTab), "ProfileStoriesCount", new Object[0]));
                return;
            } else {
                x3(pf6.M0(2131746339, null));
                return;
            }
        }
        if (closestTab == 13) {
            x3(this.O.O(true));
            return;
        }
        if (closestTab == 9) {
            x3(pf6.G(this.O.W(closestTab), "ProfileStoriesArchiveCount", new Object[0]));
            return;
        }
        if (closestTab == 10) {
            bg7 L0 = zg7.s1(this.currentAccount).L0(a());
            x3(pf6.G(L0 == null ? 0 : L0.b.size() + L0.c, this.s2 ? "Bots" : "Channels", new Object[0]));
            return;
        }
        if (closestTab != 12) {
            if (closestTab == 14) {
                rla rlaVar = this.O.b0;
                x3(pf6.H(',', "ProfileGiftsCount", rlaVar != null ? rlaVar.getGiftsCount() : 0));
                return;
            } else {
                if (closestTab == 15) {
                    int i9 = iArr[8];
                    if (i9 <= 0) {
                        x3(pf6.M0(2131745118, null));
                        return;
                    } else {
                        x3(pf6.H(',', "ProfilePollsCount", i9));
                        return;
                    }
                }
                return;
            }
        }
        xy9 F1 = getMessagesController().F1();
        long a = a();
        ArrayList arrayList = F1.j;
        int i10 = 0;
        while (true) {
            if (i10 >= arrayList.size()) {
                i = 0;
                break;
            }
            wy9 wy9Var = (wy9) arrayList.get(i10);
            if (wy9Var.a == a) {
                i = wy9Var.e;
                break;
            }
            i10++;
        }
        x3(pf6.G(Math.max(1, i), "SavedMessagesCount", new Object[0]));
    }

    public final void W1() {
        if (this.a == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Y.getLayoutParams();
        float v = cq1.v(layoutParams.width, this.c2, 0.5f, this.a.getMeasuredWidth() / 2.0f);
        this.a2 = v;
        if (this.G1) {
            v = ol.S1(this.k6, v, this.T1);
            this.a2 = v;
        }
        this.Y.setTranslationX(v);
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
                    str = String.format("https://" + getMessagesController().N2 + "/%s", mhc.p(X1));
                } else {
                    str = String.format("%s https://" + getMessagesController().N2 + "/%s", this.w2.about, mhc.p(X1));
                }
            } else if (this.f1 != 0) {
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.f1));
                if (M0 == null) {
                    return;
                }
                TLRPC.ChatFull chatFull = this.v2;
                if (chatFull == null || TextUtils.isEmpty(chatFull.about)) {
                    str = String.format("https://" + getMessagesController().N2 + "/%s", ne2.K(M0, false));
                } else {
                    str = String.format("%s\nhttps://" + getMessagesController().N2 + "/%s", this.v2.about, ne2.K(M0, false));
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
            startActivityForResult(Intent.createChooser(intent, pf6.M0(2131752955, null)), 500);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    public final void W3() {
        if (this.simpleActionBar == null || this.M5 == null) {
            return;
        }
        ay8 ay8Var = this.O5;
        if (ay8Var != null) {
            float f2 = f2();
            if (ay8Var.l != f2) {
                ay8Var.l = f2;
                ay8Var.a();
            }
        }
        int f = lo2.f(f2(), this.I5, xtb.v0(xtb.G6, this.A0));
        if (this.L5 != f) {
            this.L5 = f;
            this.simpleActionBar.d0(f, false);
        }
        int Q1 = this.N5.Q1();
        if (this.Q5 != Q1) {
            this.Q5 = Q1;
            this.simpleActionBar.h0();
        }
    }

    public final int X1() {
        if (this.e1 == 0 || this.r0 == null || this.s1) {
            return ol.M(74 + ((this.L4 || this.M4) ? 25 : 0));
        }
        return 0;
    }

    public final void X2(View view) {
        View view2 = (View) view.getParent();
        if (view2.getTag() != null && ((Integer) view2.getTag()).intValue() == this.M3) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", this.f1);
            bundle.putLong("user_id", this.e1);
            presentFragment(new c59(bundle));
            return;
        }
        if (view2.getTag() == null || ((Integer) view2.getTag()).intValue() != this.V2) {
            return;
        }
        if (this.e1 == getUserConfig().e()) {
            presentFragment(new PremiumPreviewFragment(0, "my_profile_gift"));
        } else if (mhc.c(this.w2)) {
            z00.v(pf6.a0(null, null, 2131743383, uh3.s(this.e1)), b41.b0(this), R.raw.error, 36);
        } else {
            showDialog(new h15(getParentActivity(), this.currentAccount, this.e1, null, null));
        }
    }

    public final void X3(boolean z) {
        qw8 qw8Var;
        if (this.T0 != null) {
            boolean z2 = false;
            boolean z3 = !this.X5 && ((qw8Var = this.O) == null || !qw8Var.o0());
            boolean z4 = this.q2;
            v3(this.Q0, z3 && !z4 && this.M0, z);
            v3(this.R0, z3 && !z4 && this.N0, z);
            v3(this.S0, z3 && this.O0, z);
            qw8 qw8Var2 = this.O;
            boolean z5 = (qw8Var2 == null || qw8Var2.J == null || !qw8Var2.f0(qw8Var2.getClosestTab()) || this.O.o0()) ? false : true;
            v3(this.T0, z3, z && !z5);
            qw8 qw8Var3 = this.O;
            if (qw8Var3 != null) {
                boolean z6 = this.X5;
                if (z && !z5) {
                    z2 = true;
                }
                if (qw8Var3.q2 != z6) {
                    qw8Var3.q2 = z6;
                    qw8Var3.B(z, z2);
                }
            }
        }
    }

    @Override // ina
    public final boolean Y() {
        return this.A1;
    }

    public final int Y1(ImageReceiver imageReceiver) {
        return imageReceiver.t() instanceof jjc ? ((jjc) imageReceiver.t()).a.a() : ol.p(this.f0.getImageReceiver().n());
    }

    public final void Y2() {
        l79 l79Var;
        if (this.e1 == 0) {
            c3();
            return;
        }
        if (this.r0 == null) {
            b3();
            return;
        }
        TLRPC.User X1 = zg7.s1(this.currentAccount).X1(Long.valueOf(ygc.h(this.currentAccount).e()));
        if (X1 == null) {
            X1 = ygc.h(this.currentAccount).f();
        }
        if (X1 != null) {
            tr5 tr5Var = this.r0;
            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
            tr5Var.n((userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) ? false : true, new w96(this, (byte) 24), new jf8(this, (byte) 3), 0);
            this.V.H(0);
            this.V.K(43);
            this.W.H(0);
            this.W.K(43);
            ku8 ku8Var = this.a0;
            if (ku8Var != null) {
                hu8 i = ku8.i(14, ku8Var.a);
                if (i != null && (l79Var = i.k) != null) {
                    l79Var.start();
                }
            } else {
                this.s.d();
            }
            qqb qqbVar = this.N2;
            if (qqbVar != null) {
                qqbVar.getImageView().d();
            }
        }
    }

    public final void Y3() {
        TLRPC.User X1;
        if (!this.s1 || this.X0 == null || this.W0 == null || (X1 = getMessagesController().X1(Long.valueOf(this.e1))) == null) {
            return;
        }
        boolean z = mhc.p(X1) != null;
        this.X0.setIcon(z ? R.drawable.menu_username_change : R.drawable.menu_username_set);
        this.X0.setText(pf6.M0(z ? 2131746334 : 2131746333, null));
        this.W0.setVisibility(mhc.p(X1) == null ? 8 : 0);
    }

    public final bm Z1(long j) {
        if (this.H == null) {
            bm bmVar = new bm(ol.M(17.0f), 2, this.f, false);
            this.H = bmVar;
            int M = ol.M(1.0f);
            bmVar.J = 0;
            bmVar.K = M;
            if (this.H0) {
                this.H.a();
            }
        }
        bm bmVar2 = this.H;
        if (j != 0) {
            bmVar2.j(j, false);
        } else {
            bmVar2.g(null, false);
        }
        M3();
        return this.H;
    }

    public final void Z2() {
        Bundle l = wt2.l("addToGroup", true);
        l.putLong("chatId", this.F2.id);
        mg5 mg5Var = new mg5(l);
        TLRPC.ChatFull chatFull = this.v2;
        mg5Var.J = chatFull;
        if (chatFull != null && chatFull.participants != null) {
            am6 am6Var = new am6();
            for (int i = 0; i < this.v2.participants.participants.size(); i++) {
                am6Var.k(this.v2.participants.participants.get(i).user_id, null);
            }
            mg5Var.K = am6Var;
        }
        mg5Var.y = new lu8(this, (byte) 8);
        presentFragment(mg5Var);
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
            iv8 iv8Var = this.a;
            if (iv8Var.H) {
                iv8Var.post(new r88((byte) 2, (Object) this, z));
                return;
            }
            return;
        }
        tw8 tw8Var = new tw8(this);
        tw8Var.a = this.O2;
        tw8Var.e(tw8Var.b);
        ArrayList arrayList = tw8Var.d;
        arrayList.clear();
        ArrayList arrayList2 = tw8Var.e;
        arrayList2.clear();
        arrayList.addAll(this.U4);
        arrayList2.addAll(this.V4);
        tw8Var.f = this.x4;
        tw8Var.g = this.y4;
        if (z) {
            c4(false);
        }
        j3();
        f4();
        tw8Var.e(tw8Var.c);
        try {
            b38.a(tw8Var, true).c(this.d);
        } catch (Exception e) {
            ve4.g(e, true);
            this.d.f();
        }
        int i = this.r6;
        if (i >= 0) {
            this.c.g1(i, this.s6 - this.a.getPaddingTop());
        }
        ol.W3(this.a);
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
        am6 am6Var;
        if (this.B1 || (am6Var = this.C1) == null || this.v2 == null) {
            return;
        }
        this.B1 = true;
        final int i = (am6Var.m() == 0 || !z) ? 0 : es7.W4;
        final TLRPC.TL_channels_getParticipants tL_channels_getParticipants = new TLRPC.TL_channels_getParticipants();
        tL_channels_getParticipants.channel = getMessagesController().h1(this.f1);
        tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsRecent();
        tL_channels_getParticipants.offset = z ? 0 : this.C1.m();
        tL_channels_getParticipants.limit = es7.d3;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_channels_getParticipants, new RequestDelegate() { // from class: ev8
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                RectF rectF = ProfileActivity.Z6;
                ol.e3(new ou8(ProfileActivity.this, tL_error, tLObject, tL_channels_getParticipants, (byte) 1), i);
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
            sv8 sv8Var = this.o0;
            int realPosition = sv8Var != null ? sv8Var.getRealPosition() : 0;
            sv8 sv8Var2 = this.o0;
            dr5 dr5Var = null;
            dr5 G = sv8Var2 != null ? sv8Var2.G(realPosition) : null;
            sv8 sv8Var3 = this.o0;
            TLRPC.Photo F = sv8Var3 != null ? sv8Var3.F(realPosition) : null;
            long j = this.e1;
            ew8 ew8Var = this.q5;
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
                if (F != null && !F.video_sizes.isEmpty() && (y = qe4.y(1000, F.video_sizes)) != null) {
                    dr5Var = dr5.j(y, F);
                }
                PhotoViewer.r0().m1(null, fileLocation3, G, dr5Var, null, null, null, 0, ew8Var, null, 0L, 0L, 0L, true, null, null);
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
            if (F != null && !F.video_sizes.isEmpty() && (y2 = qe4.y(1000, F.video_sizes)) != null) {
                dr5Var = dr5.j(y2, F);
            }
            PhotoViewer.r0().m1(null, fileLocation4, G, dr5Var, null, null, null, 0, ew8Var, null, 0L, 0L, 0L, true, null, null);
        }
    }

    public final void a4() {
        if (this.c0 == null || this.r == null) {
            return;
        }
        int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? ol.m : 0);
        boolean z = this.G1;
        if (z && this.J1 == 2 && this.Y != null) {
            this.c0.setAlpha(this.T1);
            this.c0.f(ol.M(74.0f) + this.a.getMeasuredWidth(), X1() - ol.M(74.0f));
            return;
        }
        if (z) {
            this.c0.setAlpha(this.T1);
        }
        float f = currentActionBarHeight;
        float M = this.Q1 + f + ol.M(74.0f);
        float min = Math.min(X1(), M - f);
        this.c0.f(M - min, min - ol.M(74.0f));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xtb.m6));
        hashSet.add(Integer.valueOf(xtb.z6));
        hashSet.add(Integer.valueOf(xtb.e7));
        hashSet.add(Integer.valueOf(xtb.f7));
        hashSet.add(Integer.valueOf(xtb.L6));
        hashSet.add(Integer.valueOf(xtb.K6));
        hashSet.add(Integer.valueOf(xtb.J6));
        hashSet.add(Integer.valueOf(xtb.yj));
        hashSet.add(Integer.valueOf(xtb.xj));
        hashSet.add(Integer.valueOf(xtb.wj));
        hashSet.add(Integer.valueOf(xtb.U7));
        hashSet.add(Integer.valueOf(xtb.T7));
        hashSet.add(Integer.valueOf(xtb.S7));
        hashSet.add(Integer.valueOf(xtb.R7));
        hashSet.add(Integer.valueOf(xtb.Q7));
        hashSet.add(Integer.valueOf(xtb.P7));
        hashSet.add(Integer.valueOf(xtb.O7));
        hashSet.add(Integer.valueOf(xtb.J7));
        hashSet.add(Integer.valueOf(xtb.li));
        hashSet.add(Integer.valueOf(xtb.I6));
        hashSet.add(Integer.valueOf(xtb.i6));
        hashSet.add(Integer.valueOf(xtb.h8));
        hashSet.add(Integer.valueOf(xtb.si));
        hashSet.add(Integer.valueOf(xtb.mi));
        hashSet.add(Integer.valueOf(xtb.gd));
        hashSet.add(Integer.valueOf(xtb.f8));
    }

    public final bm b2(TLRPC.EmojiStatus emojiStatus, boolean z) {
        if (this.G == null) {
            bm bmVar = new bm(ol.M(24.0f), 2, this.f, false);
            this.G = bmVar;
            if (this.H0) {
                bmVar.a();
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
            if (!ol.P1() && z) {
                es7 notificationCenter = getNotificationCenter();
                int i = es7.s;
                notificationCenter.n(this, i);
                getNotificationCenter().k(i, new Object[0]);
            }
            int i2 = getArguments().getInt("nearby_distance", -1);
            if (i2 >= 0) {
                bundle.putInt("nearby_distance", i2);
            }
            bw1 bw1Var = new bw1(bundle);
            hw6 mediaDataController = getMediaDataController();
            TLRPC.Document document = mediaDataController.z0;
            mediaDataController.p1();
            bw1Var.aa = document;
            bw1Var.ba = false;
            presentFragment(bw1Var, z);
            if (!ol.P1() || this.J0) {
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
        gx8 gx8Var;
        if (z && (i = this.O3) >= 0 && (gx8Var = this.d) != null) {
            gx8Var.g(i);
        }
        ku8 ku8Var = this.a0;
        if (ku8Var == null || this.s1) {
            return;
        }
        SharedPreferences sharedPreferences = zg7.s1(this.currentAccount).X3;
        long j = this.i1;
        if (j == 0) {
            j = this.e1;
            if (j == 0) {
                j = -this.f1;
            }
        }
        long j2 = j;
        boolean z2 = false;
        String p = fu7.p(j2, this.g1, false);
        boolean contains = sharedPreferences.contains("notify2_" + p);
        int g = ny6.g("notify2_", p, sharedPreferences, 0);
        int g2 = ny6.g("notifyuntil_", p, sharedPreferences, 0);
        if (g != 3 || g2 == Integer.MAX_VALUE) {
            if (g == 0) {
                if (!contains) {
                    z2 = getNotificationsController().x(j2, null, false, false);
                }
                z2 = true;
            }
        }
        ku8Var.setNotifications(z2);
    }

    public final int c2() {
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        return org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + ((aVar == null || !aVar.getOccupyStatusBar()) ? 0 : ol.m);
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
                    i2 = jg4.g(i, i2, 1, arrayList);
                }
                i = TLObject.FLAG_31;
                i2 = jg4.g(i, i2, 1, arrayList);
            } else {
                try {
                    break;
                } catch (Exception e) {
                    ve4.g(e, true);
                }
            }
        }
        Collections.sort(this.D2, Comparator$-EL.reversed(Comparator$-CC.comparingInt(new lo1(arrayList, b))));
        if (z && this.d != null && this.x4 > 0) {
            ol.W3(this.a);
        }
        if (this.O == null || this.N4 == -1) {
            return;
        }
        if ((this.D2.size() > 5 || this.W4 == 2) && this.W4 != 1) {
            this.O.h1(this.D2, this.v2);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        if (this.O.u0()) {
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
        ro5 ro5Var;
        ro5 ro5Var2;
        LaunchActivity launchActivity;
        zv1 zv1Var;
        h14 h14Var;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        org.telegram.ui.ActionBar.e lastFragment = this.parentLayout.getLastFragment();
        if ((lastFragment instanceof bw1) && (zv1Var = ((bw1) lastFragment).Da) != null && (h14Var = zv1Var.f) != null) {
            if (h14Var != null) {
                TLRPC.ChatTheme chatTheme = h14Var.d;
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
        u20 u20Var = new u20(this, context, this.A0, (byte) 5);
        boolean z = true;
        u20Var.setForceSkipTouches(true);
        u20Var.setBackgroundColor(0);
        u20Var.K(this.n6 != null ? 553648127 : xtb.v0(xtb.f8, this.A0), false);
        int i = xtb.v8;
        u20Var.L(xtb.v0(i, this.A0), false);
        u20Var.L(xtb.v0(i, this.A0), true);
        u20Var.setCastShadows(false);
        u20Var.setAddToContainer(false);
        u20Var.setClipContent(true);
        if (!this.J0 && (((ro5Var = this.parentLayout) == null || !((ActionBarLayout) ro5Var).b) && ((ol.P1() || this.inBubbleMode) && (!ol.P1() || this.inBubbleMode || (ro5Var2 = this.parentLayout) == null || (launchActivity = LaunchActivity.H1) == null || ro5Var2 != launchActivity.r0)))) {
            z = false;
        }
        u20Var.setOccupyStatusBar(z);
        if (!this.J0) {
            u20Var.setBackButtonDrawable(new de0(false));
            u20Var.getBackButton().setTranslationX(ol.M(2.0f));
            ImageView backButton = u20Var.getBackButton();
            backButton.setOnLongClickListener(new v0(this, backButton, (byte) 6));
            return u20Var;
        }
        u20Var.setBackButtonDrawable(new de0(false));
        u20Var.getBackButton().setTranslationX(ol.M(2.0f));
        u20Var.e.setContentDescription(pf6.M0(2131746214, null));
        u20Var.e.setImageResource(R.drawable.outline_header_qr_24);
        u20Var.e.setColorFilter(xtb.v0(i, this.A0), PorterDuff.Mode.SRC_IN);
        u20Var.e.setOnClickListener(new pu8(this, (byte) 4));
        return u20Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0034, code lost:
    
        if (r4 != null) goto L17;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v262, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v269 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2, types: [boolean, byte, int] */
    /* JADX WARN: Type inference failed for: r13v4 */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        im0 im0Var;
        int i;
        TLRPC.UserFull userFull;
        TLRPC.ChatFull chatFull;
        ?? r13;
        TLRPC.Document document;
        int i2;
        Object obj;
        int i3;
        TLRPC.UserFull userFull2;
        TLRPC.ChatParticipants chatParticipants;
        zv1 zv1Var;
        h14 h14Var;
        xtb.X(context);
        ?? r0 = 0;
        xtb.J(context, false);
        org.telegram.ui.ActionBar.e lastFragment = this.parentLayout.getLastFragment();
        if ((lastFragment instanceof bw1) && (zv1Var = ((bw1) lastFragment).Da) != null && (h14Var = zv1Var.f) != null) {
            if (h14Var != null) {
                TLRPC.ChatTheme chatTheme = h14Var.d;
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
        this.actionBar.setActionBarMenuOnItemClick(new mw8(this, context));
        qw8 qw8Var = this.O;
        if (qw8Var != null) {
            qw8Var.L0();
        }
        long j = this.i1;
        if (j == 0) {
            j = this.e1;
            if (j == 0) {
                j = -this.f1;
            }
        }
        this.fragmentView = new ow8(this, context);
        zoc zocVar = new zoc(this.fragmentView);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        im0 im0Var2 = this.R6;
        im0Var2.e(zocVar, viewGroup);
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        byte b = 20;
        if (this.s1) {
            this.y5 = new FrameLayout(context);
            this.z5 = new FrameLayout[2];
            this.C5 = new a61[2];
            int i4 = 0;
            for (int i5 = 2; i4 < i5; i5 = 2) {
                sw8 sw8Var = new sw8(context);
                gm0 b2 = getBaseSimpleGlass().c.b(sw8Var, new zl0(xtb.d6, this.A0));
                b2.r(ol.M(8.0f));
                b2.s(ol.M(22.0f));
                sw8Var.setBackground(b2);
                this.z5[i4] = new FrameLayout(context);
                this.C5[i4] = new a61(context, this.A0);
                this.C5[i4].setRoundRadius(ol.M(19.0f));
                this.C5[i4].setUseWrapContent(true);
                this.C5[i4].setPadding(ol.M(16.0f), r0, ol.M(16.0f), r0);
                if (i4 == 0) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
                    this.A5 = spannableStringBuilder;
                    spannableStringBuilder.setSpan(new mo2(R.drawable.filled_premium_camera), r0, 1, 33);
                    this.A5.append((CharSequence) "  ").append((CharSequence) pf6.L0(2131744452));
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("c");
                    this.B5 = spannableStringBuilder2;
                    spannableStringBuilder2.setSpan(new mo2(R.drawable.filled_add_album), r0, 1, 33);
                    this.B5.append((CharSequence) "  ").append((CharSequence) pf6.L0(2131744447));
                    this.C5[i4].h(this.A5, r0);
                } else {
                    this.C5[i4].h(pf6.L0(2131744126), r0);
                }
                sw8Var.setOnClickListener(new w0(this, i4, b));
                e5f.b(sw8Var, 0.02f, 1.2f);
                this.C5[i4].setStateListAnimator(null);
                sw8Var.addView(this.C5[i4], tye.e(-2, -1, 17));
                this.z5[i4].addView(sw8Var, tye.e(-2, 60, 1));
                this.y5.addView(this.z5[i4], tye.e(-1, -1, 87));
                if (i4 == 1 || !getMessagesController().j5()) {
                    p3(this.z5[i4], 1.0f);
                }
                i4++;
                r0 = 0;
                b = 20;
            }
        }
        TLRPC.ChatFull chatFull2 = this.v2;
        ArrayList arrayList = (chatFull2 == null || (chatParticipants = chatFull2.participants) == null || chatParticipants.participants.size() <= 5) ? null : this.D2;
        if (this.x1) {
            im0Var = im0Var2;
            i = 6;
        } else if (this.t1 && (((userFull = this.w2) != null && userFull.stargifts_count > 0) || ((chatFull = this.v2) != null && chatFull.stargifts_count > 0))) {
            this.w1 = true;
            im0Var = im0Var2;
            i = 14;
        } else if (this.r1) {
            im0Var = im0Var2;
            i = 10;
        } else {
            im0Var = im0Var2;
            i = arrayList != null ? 7 : -1;
        }
        O1(context);
        im0 im0Var3 = im0Var;
        moa moaVar = this.R;
        TLRPC.UserFull userFull3 = this.w2;
        long j2 = j;
        qw8 qw8Var2 = new qw8(this, context, j2, moaVar, userFull3 != null ? userFull3.common_chats_count : 0, this.D2, this.v2, userFull3, i, this.y1, this, this, this.A0, getBaseSimpleGlass().c);
        this.O = qw8Var2;
        qw8Var2.setLayoutParams(new bd9(-1, -1));
        byte b3 = 4;
        byte b4 = 3;
        if (this.e1 == 0 || this.r0 == null || this.s1) {
            this.c0 = new d09(context);
            tx8 tx8Var = new tx8(context);
            this.d0 = tx8Var;
            this.c0.setTrailingView(tx8Var);
            ay8 ay8Var = this.O5;
            if (ay8Var != null) {
                this.c0.setGlassFactory(ay8Var.c);
            }
            this.d0.setOnClickListener(new pu8(this, (byte) 2));
            this.c0.setColor(this.n6);
            TLRPC.UserFull userFull4 = this.w2;
            if (userFull4 != null && (document = userFull4.saved_music) != null) {
                this.c0.setMusicDocument(document);
            }
            this.c0.setOnClickListener(new pu8(this, b4));
            this.a0 = new ku8(context, ol.M(74.0f));
            n3();
            r13 = 0;
            b4(false);
            this.a0.setOnActionClickListener(new lu8(this, b3));
        } else {
            r13 = 0;
        }
        hra E = this.simpleActionBar.E();
        if (this.e1 == getUserConfig().n && !this.s1 && ix2.r(this.currentAccount).v(7) == null) {
            ix2.r(this.currentAccount).C();
        }
        if (this.r0 != null && !this.s1) {
            ira a = E.a(32, R.drawable.outline_header_search);
            a.M();
            a.K(new o20(this, (byte) 19));
            this.U0 = a;
            a.setContentDescription(pf6.L0(2131745474));
            this.U0.setSearchFieldHint(pf6.L0(2131745474));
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
        ira a2 = E.a(16, R.drawable.profile_video);
        this.R0 = a2;
        a2.setContentDescription(pf6.L0(2131743252));
        if (this.f1 != 0) {
            this.Q0 = E.a(15, R.drawable.msg_voicechat2);
            boolean W = ne2.W(this.F2);
            ira iraVar = this.Q0;
            if (W) {
                iraVar.setContentDescription(pf6.L0(2131743085));
            } else {
                iraVar.setContentDescription(pf6.L0(2131742944));
            }
        } else {
            ira a3 = E.a(15, R.drawable.call);
            this.Q0 = a3;
            a3.setContentDescription(pf6.L0(2131752607));
        }
        if (this.s1) {
            ira a4 = E.a(41, R.drawable.group_edit_profile);
            this.S0 = a4;
            a4.setContentDescription(pf6.L0(2131751292));
        } else {
            ira a5 = E.a(12, R.drawable.group_edit_profile);
            this.S0 = a5;
            a5.setContentDescription(pf6.L0(2131751292));
        }
        ira a6 = E.a(10, R.drawable.ic_ab_other);
        this.T0 = a6;
        a6.setSubMenuDelegate(new gj4((Object) this, (byte) 27));
        ImageView imageView = new ImageView(context);
        this.Y0 = imageView;
        vub.s(imageView, xtb.v8, this.A0, PorterDuff.Mode.MULTIPLY);
        ol.R3(0.8f, this.Y0, r13, r13);
        this.Y0.setImageResource(R.drawable.msg_mini_autodelete_timer);
        this.T0.addView(this.Y0, tye.d(12, 12.0f, 19, 8.0f, 2.0f, 0.0f, 0.0f));
        this.T0.setContentDescription(pf6.L0(2131754834));
        this.T0.L(im0Var3, i0e.h(this.resourceProvider));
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
        L1(r13);
        this.d = new gx8(this, context);
        this.e = new px8(this, context);
        oc0 oc0Var = new oc0();
        this.q0 = oc0Var;
        oc0Var.p = 2.3809524f;
        oc0Var.l = true;
        this.fragmentView.setWillNotDraw(r13);
        ow8 ow8Var = (ow8) this.fragmentView;
        this.s5 = ow8Var;
        ow8Var.setClipChildren(r13);
        iv8 iv8Var = new iv8(this, context, this.A0);
        this.a = iv8Var;
        iv8Var.setLegacySections(r13);
        this.a.y1();
        iv8 iv8Var2 = this.a;
        iv8Var2.getClass();
        iv8Var2.setSectionsOverscanTop(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + ol.m);
        iv8 iv8Var3 = this.a;
        int i6 = xtb.a7;
        vub.h(i6, this.A0, iv8Var3);
        this.a.setVerticalScrollBarEnabled(r13);
        nnc nncVar = new nnc(this.a, (ViewGroup) this.fragmentView, new cg5(this, (byte) 1));
        nncVar.h = true;
        jv8 jv8Var = new jv8(this);
        this.a.setItemAnimator(jv8Var);
        jv8Var.e = (short) 320;
        jv8Var.d = (short) 320;
        jv8Var.c = (short) 320;
        jv8Var.m = r13;
        jv8Var.C = r13;
        j63 j63Var = j63.h;
        jv8Var.o(j63Var);
        this.a.setClipToPadding(r13);
        this.a.setClipChildren(r13);
        this.a.setHideIfEmpty(r13);
        kv8 kv8Var = new kv8(this);
        this.c = kv8Var;
        kv8Var.i1(1);
        kv8 kv8Var2 = this.c;
        kv8Var2.r = r13;
        this.a.setLayoutManager(kv8Var2);
        this.a.setGlowColor(r13);
        this.a.setAdapter(this.d);
        frameLayout.addView(this.a, tye.e(-1, -1, 51));
        this.a.setOnItemClickListener(new nt0((Object) this, (Object) context, j2, (byte) 6));
        this.a.setOnItemLongClickListener(new nv8(this, context));
        if (this.r1 || this.t1 || this.x1) {
            f4();
            K();
            this.t6 = true;
            this.r6 = this.N4;
            this.s6 = r13;
        }
        byte b5 = 26;
        if (this.U0 != null) {
            mc9 mc9Var = new mc9(context);
            this.b = mc9Var;
            mc9Var.setVerticalScrollBarEnabled(r13);
            this.b.setLayoutManager(new v86(1, r13));
            vub.H(this.b, xtb.e8, this.A0);
            this.b.setAdapter(this.e);
            this.b.setItemAnimator(null);
            this.b.setVisibility(8);
            this.b.setLayoutAnimation(null);
            vub.h(xtb.d6, this.A0, this.b);
            frameLayout.addView(this.b, tye.e(-1, -1, 51));
            this.b.setOnItemClickListener(new vj4(this, b5));
            this.b.setOnItemLongClickListener(new lu8(this, (byte) 5));
            this.b.setOnScrollListener(new ov8(this, r13));
            this.b.w1(1, true);
            t8b t8bVar = new t8b(context);
            this.P = t8bVar;
            t8bVar.setAnimateLayoutChange(true);
            this.P.e.setVisibility(8);
            this.P.setVisibility(8);
            frameLayout.addView(this.P);
            this.e.G();
        }
        if (this.E1 != 0) {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.E1));
            if (this.H2 == null) {
                TLRPC.TL_channels_getParticipant tL_channels_getParticipant = new TLRPC.TL_channels_getParticipant();
                tL_channels_getParticipant.channel = zg7.i1(M0);
                tL_channels_getParticipant.participant = getMessagesController().j1(this.e1);
                getConnectionsManager().sendRequest(tL_channels_getParticipant, new wu8(this, (byte) 4));
            }
            b6 b6Var = new b6(context, (byte) 29);
            b6Var.setWillNotDraw(r13);
            b6Var.setPadding(r13, r13, r13, ol.n);
            frameLayout.addView(b6Var, tye.a(-1.0f, (ol.n / ol.p) + 51.0f, 83));
            b6Var.setOnClickListener(new rz5(this, M0, (byte) 28));
            TextView textView = new TextView(context);
            vub.X(textView, xtb.p7, this.A0);
            textView.setTextSize(1, 15.0f);
            textView.setGravity(17);
            textView.setTypeface(ol.o());
            textView.setText(pf6.L0(2131753713));
            b6Var.addView(textView, tye.d(-2, -2.0f, 17, 0.0f, 1.0f, 0.0f, 0.0f));
            this.a.setPadding(r13, d2(), r13, ol.M(48.0f));
            this.a.setBottomGlowOffset(ol.M(48.0f));
        } else {
            this.a.setPadding(r13, d2(), r13, r13);
        }
        sx8 sx8Var = new sx8(this, context);
        this.d1 = sx8Var;
        sx8Var.a(this.n6, r13);
        this.d1.setBackgroundColor(getThemedColor(i6));
        frameLayout.addView(this.d1);
        ln lnVar = new ln(context);
        this.e0 = lnVar;
        lnVar.setPivotX(ol.M(30.0f));
        this.e0.setPivotY(ol.M(30.0f));
        this.Y = new a66((byte) 16, context, this);
        this.Z = new eu((byte) 23, context, (Object) this);
        ImageReceiver imageReceiver = new ImageReceiver(this.Z);
        this.x5 = imageReceiver;
        imageReceiver.q0(ol.M(11.0f));
        ol.R3(1.0f, this.Z, true, r13);
        this.Z.setClipChildren(r13);
        frameLayout.addView(this.Z, tye.d(-1, -1.0f, 8388611, 0.0f, 0.0f, 0.0f, 0.0f));
        this.Y.setPivotX(0.0f);
        this.Y.setPivotY(0.0f);
        uz8 uz8Var = new uz8(context);
        this.u0 = uz8Var;
        uz8Var.addView(this.Y, tye.e(100, 100, 51));
        this.Z.addView(this.u0, tye.c(-1.0f, -1));
        rv8 rv8Var = new rv8(context);
        this.f0 = rv8Var;
        rv8Var.v(X1());
        this.f0.getImageReceiver().x0 = true;
        this.f0.setRoundRadiusForExpand(m2());
        this.f0.setPivotX(0.0f);
        this.f0.setPivotY(0.0f);
        this.Y.addView(this.f0, tye.c(-1.0f, -1));
        this.f0.setOnClickListener(new pu8(this, (byte) 9));
        this.f0.setHasStories(N2());
        this.f0.setOnLongClickListener(new lt(this, (byte) 11));
        qf5 qf5Var = new qf5(this, context);
        this.h0 = qf5Var;
        qf5Var.setSize(ol.M(26.0f));
        this.h0.setProgressColor(-1);
        this.h0.setNoProgress(r13);
        this.Y.addView(this.h0, tye.c(-1.0f, -1));
        ImageView imageView2 = new ImageView(context);
        this.i0 = imageView2;
        imageView2.setPadding(ol.M(10.0f), ol.M(10.0f), ol.M(5.0f), ol.M(5.0f));
        ImageView imageView3 = this.i0;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType);
        this.i0.setAlpha(0.0f);
        this.i0.setScaleX(0.85f);
        this.i0.setScaleY(0.85f);
        ImageView imageView4 = this.i0;
        pyb pybVar = new pyb(context, null);
        this.m0 = pybVar;
        imageView4.setImageDrawable(pybVar);
        this.i0.setTranslationY(-1.0f);
        frameLayout.addView(this.i0, tye.e(34, 34, 51));
        ImageView imageView5 = new ImageView(context);
        this.j0 = imageView5;
        imageView5.setScaleType(scaleType);
        this.j0.setAlpha(0.0f);
        this.j0.setImageDrawable(new ql0());
        frameLayout.addView(this.j0, tye.e(16, 16, 51));
        ImageView imageView6 = new ImageView(context);
        this.k0 = imageView6;
        imageView6.setImageResource(R.drawable.star_small_outline);
        vub.s(this.k0, xtb.s8, this.A0, PorterDuff.Mode.SRC_IN);
        this.k0.setAlpha(0.0f);
        this.k0.setScaleY(0.0f);
        this.k0.setScaleX(0.0f);
        frameLayout.addView(this.k0, tye.e(20, 20, 51));
        ImageView imageView7 = new ImageView(context);
        this.l0 = imageView7;
        imageView7.setImageResource(R.drawable.star_small_inner);
        this.l0.setAlpha(0.0f);
        this.l0.setScaleY(0.0f);
        this.l0.setScaleX(0.0f);
        frameLayout.addView(this.l0, tye.e(20, 20, 51));
        h4();
        C3(r13, r13);
        sv8 sv8Var = this.o0;
        if (sv8Var != null) {
            sv8Var.K();
        }
        gy8 gy8Var = this.n0;
        if (gy8Var != null) {
            gy8Var.c();
        }
        this.N = new hx8(this, context);
        gy8 gy8Var2 = new gy8(context);
        this.n0 = gy8Var2;
        gy8Var2.setSize(X1());
        long j3 = this.e1;
        if (j3 == 0) {
            j3 = -this.f1;
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        iv8 iv8Var4 = this.a;
        rv8 rv8Var2 = this.f0;
        getClassGuid();
        int i7 = i2;
        this.o0 = new sv8(this, context, j3, aVar, iv8Var4, rv8Var2, this.N, this.n0);
        if (this.e1 != getUserConfig().n && (userFull2 = this.w2) != null) {
            this.t5 = userFull2.profile_photo == null ? 0.0f : 1.0f;
        }
        if (!this.q1) {
            this.o0.setChatInfo(this.v2);
        }
        this.Z.addView(this.o0);
        this.Z.addView(this.n0, tye.c(138.0f, -1));
        this.Z.addView(this.N);
        ku8 ku8Var = this.a0;
        if (ku8Var != null) {
            this.Z.addView(ku8Var, tye.c(-1.0f, -1));
        }
        d09 d09Var = this.c0;
        if (d09Var != null) {
            this.Z.addView(d09Var, tye.c(-1.0f, -1));
            this.Z.addView(this.d0, tye.c(-1.0f, -1));
        }
        this.f0.setAvatarsViewPager(this.o0);
        ix8 ix8Var = new ix8(this, context);
        this.p0 = ix8Var;
        this.Z.addView(ix8Var, tye.c(-1.0f, -1));
        frameLayout.addView(this.actionBar);
        ot1 ot1Var = new ot1((byte) 3, context, this);
        this.f = ot1Var;
        ot1Var.setTextColor(getThemedColor(xtb.mi));
        this.f.setPadding(r13, ol.M(6.0f), r13, ol.M(4.0f));
        this.f.setTextSizePx(ol.M(17.5f));
        this.f.setGravity(3);
        this.f.setTypeface(ol.o());
        this.f.setLeftDrawableTopPadding(-ol.M(1.3f));
        this.f.setPivotX(0.0f);
        this.f.setPivotY(0.0f);
        this.f.setScrollNonFitText(true);
        this.f.setFocusable(true);
        this.f.setEllipsizeByGradient(true);
        this.Z.addView(this.f, tye.d(-2, -2.0f, 51, 109.0f, -6.0f, 0.0f, 0.0f));
        tv8 tv8Var = new tv8(this, context);
        this.r = tv8Var;
        tv8Var.setEllipsizeByGradient(true);
        this.r.setTextColor(A1(getThemedColor(xtb.B8), null));
        this.r.setTextSizePx(ol.M(13.5f));
        this.r.setGravity(3);
        this.r.setPivotX(ol.M(8.0f));
        this.r.setPivotY(ol.M(8.0f));
        this.r.setPadding(ol.M(4.0f), ol.M(2.0f), ol.M(4.0f), ol.M(2.0f));
        this.r.setFocusable(true);
        this.Z.addView(this.r, tye.d(-2, -2.0f, 51, 105.0f, -2.0f, 4.0f, 0.0f));
        I1();
        this.Z.addView(this.e0);
        c1b c1bVar = new c1b(context);
        this.T = c1bVar;
        c1bVar.setLayoutParams(tye.d(32, 32.0f, 3, 103.0f, -2.0f, 0.0f, 0.0f));
        this.T.setResourcesProvider(this.A0);
        J1();
        this.T.setDelegate(new lu8(this, (byte) 7));
        this.T.setOnClickListener(new pu8(this, (byte) 10));
        TLRPC.UserFull userFull5 = this.w2;
        if (userFull5 != null) {
            this.T.set(userFull5.stars_rating);
        }
        this.Z.addView(this.T);
        this.v0 = new uv8(this, context, this.currentAccount, a(), this.q1, this.Y, this.f0, this.A0, context);
        i4(r13);
        TLRPC.UserFull userFull6 = this.w2;
        if (userFull6 != null) {
            this.v0.setStories(userFull6.stories);
        } else {
            TLRPC.ChatFull chatFull3 = this.v2;
            if (chatFull3 != null) {
                this.v0.setStories(chatFull3.stories);
            }
        }
        rv8 rv8Var3 = this.f0;
        if (rv8Var3 != null) {
            rv8Var3.setHasStories(N2());
        }
        this.Z.addView(this.v0, tye.c(-1.0f, -1));
        qz8 qz8Var = new qz8(context, this.currentAccount, a(), this.Y);
        this.w0 = qz8Var;
        this.Z.addView(qz8Var, (int) r13, tye.c(-1.0f, -1));
        byte b6 = 1;
        e4(true);
        o79 o79Var = new o79(context);
        this.s = o79Var;
        if (this.a0 != null) {
            o79Var.setVisibility(8);
        }
        n4();
        if (this.e1 == 0) {
            this.s.setImageResource(R.drawable.profile_discuss);
            this.s.setContentDescription(pf6.L0(2131743193));
        } else if (this.r0 != null) {
            this.V = new l79(R.raw.camera_outline, ol.M(56.0f), ol.M(56.0f), false, null);
            this.W = new l79(R.raw.camera_outline, ol.M(42.0f), ol.M(42.0f), false, null);
            ku8 ku8Var2 = this.a0;
            if (ku8Var2 != null) {
                ku8Var2.e();
                this.a0.a();
                this.a0.b();
                this.a0.c();
                ku8 ku8Var3 = this.a0;
                if (ku8Var3.G) {
                    ku8Var3.G = r13;
                    ku8Var3.d();
                }
            } else {
                this.s.setAnimation(this.V);
                this.s.setContentDescription(pf6.L0(2131754901));
                this.s.setPadding(ol.M(2.0f), r13, r13, ol.M(2.0f));
            }
        } else {
            ku8 ku8Var4 = this.a0;
            if (ku8Var4 != 0) {
                ku8Var4.o(r13, true);
            }
            this.s.setImageResource(R.drawable.profile_newmsg);
            this.s.setContentDescription(pf6.L0(2131754814));
        }
        this.s.setScaleType(scaleType);
        frameLayout.addView(this.s, tye.d(60, 60.0f, 53, 0.0f, 0.0f, 16.0f, 0.0f));
        this.s.setOnClickListener(new pu8(this, (byte) 11));
        O2(r13);
        if (i7 != -1 && obj != null) {
            this.s.setTag(Integer.valueOf((int) r13));
            this.s.setScaleX(0.2f);
            this.s.setScaleY(0.2f);
            this.s.setAlpha(0.0f);
        }
        this.a.setOnScrollListener(new ov8(this, b6));
        UndoView undoView = new UndoView(context, null, r13, this.A0);
        this.M = undoView;
        frameLayout.addView(undoView, tye.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.k2 = ofFloat;
        ofFloat.addUpdateListener(new yu8(this, (byte) 3));
        this.k2.setInterpolator(j63Var);
        this.k2.addListener(new vv8(this, r13));
        f4();
        W();
        fk5 fk5Var = new fk5(getContext(), 3);
        fk5Var.q(true);
        fk5Var.h = ol.M(310.0f);
        fk5Var.d = 2300L;
        fk5Var.U = true;
        fk5Var.e = true;
        fk5Var.n(11.0f, 6.0f, 11.0f, 7.0f);
        fk5Var.v0 = ol.M(4.0f);
        this.X = fk5Var;
        fk5Var.setPadding(ol.M(8.0f), r13, ol.M(8.0f), r13);
        this.X.l(getBaseSimpleGlass().c);
        frameLayout.addView(this.X, tye.e(-1, es7.f2, 55));
        this.O.setForwardRestrictedHint(this.X);
        wv8 wv8Var = new wv8(this, (ViewGroup) getParentActivity().getWindow().getDecorView(), frameLayout);
        this.Z4 = wv8Var;
        wv8Var.E = new zo3((Object) this, (byte) 26);
        this.o0.setPinchToZoomHelper(wv8Var);
        this.y0.setAlpha(r13);
        this.z0.setColor(getThemedColor(xtb.i6));
        k4();
        yv8 yv8Var = new yv8(r13, context, this);
        this.U = yv8Var;
        int i8 = xtb.d6;
        yv8Var.setForeground(new ColorDrawable(lo2.o(getThemedColor(i8), 100)));
        this.U.setFocusable((boolean) r13);
        this.U.setImportantForAccessibility(2);
        this.U.setOnClickListener(new pu8(this, r13));
        this.U.setVisibility(8);
        this.U.setFitsSystemWindows(true);
        this.s5.addView(this.U, tye.c(-1.0f, -1));
        N1();
        if (this.s1) {
            i3 = 87;
            this.s5.addView(this.y5, tye.e(-1, 60, 87));
        } else {
            i3 = 87;
        }
        ku8 ku8Var5 = this.a0;
        if (ku8Var5 != null && ku8Var5.k()) {
            ImageView imageView8 = new ImageView(context);
            this.P0 = imageView8;
            imageView8.setScaleType(scaleType);
            this.P0.setImageResource(R.drawable.call);
            this.P0.setVisibility(8);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(ol.M(48.0f), org.telegram.ui.ActionBar.a.getCurrentActionBarHeight());
            layoutParams.topMargin = this.actionBar.getOccupyStatusBar() ? ol.m : r13;
            layoutParams.setMarginEnd(layoutParams.width);
            layoutParams.gravity = 8388613;
            frameLayout.addView(this.P0, layoutParams);
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.E5 = frameLayout2;
        vub.h(i8, this.A0, frameLayout2);
        View view = new View(context);
        vub.h(xtb.d7, this.A0, view);
        this.E5.addView(view, tye.d(-1, 1.0f / ol.p, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.F5 = new a61(context, this.A0);
        this.F5.h(pf6.L0(2131745661), r13);
        this.E5.addView(this.F5, tye.d(-1, 48.0f, es7.D1, 10.0f, (1.0f / ol.p) + 10.0f, 10.0f, 10.0f));
        this.F5.setOnClickListener(new pu8(this, b6));
        this.E5.setVisibility(8);
        this.E5.setTranslationY(ol.M(69.0f));
        this.s5.addView(this.E5, tye.e(-1, -2, i3));
        this.S6 = new bh0(this, nncVar, (byte) 8);
        B3();
        View view2 = this.fragmentView;
        lu8 lu8Var = new lu8(this, (byte) 3);
        WeakHashMap weakHashMap = knc.a;
        cnc.i(view2, lu8Var);
        return this.fragmentView;
    }

    @Override // sr5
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
            boolean z2 = d21.a;
            org.telegram.messenger.a.q();
            try {
                getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?q=" + this.w2.business_location.address, new Object[0]))));
                return;
            } catch (Exception e) {
                ve4.g(e, true);
                return;
            }
        }
        iw8 iw8Var = new iw8(3, b);
        iw8Var.setResourceProvider(this.A0);
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.local_id = -1;
        tL_message.peer_id = getMessagesController().y1(a());
        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
        TLRPC.TL_businessLocation tL_businessLocation2 = this.w2.business_location;
        tL_messageMediaGeo.geo = tL_businessLocation2.geo_point;
        tL_messageMediaGeo.address = tL_businessLocation2.address;
        tL_message.media = tL_messageMediaGeo;
        iw8Var.V0 = false;
        iw8Var.G0(new t87(ygc.t0, tL_message, false, false));
        presentFragment(iw8Var);
    }

    public final void d4() {
        CharSequence charSequence;
        tv8 tv8Var = this.r;
        if (tv8Var != null) {
            if ((!this.X5 || (charSequence = this.c6) == null) && (!this.A6 || (charSequence = this.z6) == null)) {
                charSequence = this.y6;
            }
            if (!tv8Var.o(charSequence, !this.G1) || this.fragmentView == null) {
                return;
            }
            O2(false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatParticipant chatParticipant;
        gx8 gx8Var;
        ro5 ro5Var;
        TLRPC.ChatFull chatFull;
        TLRPC.User X1;
        TLRPC.ChatFull chatFull2;
        TLRPC.ChatFull chatFull3;
        TLRPC.Chat chat;
        iv8 iv8Var;
        iv8 iv8Var2;
        wb9 wb9Var;
        if (i == es7.E5 || i == es7.q3) {
            if (ne2.R(zg7.s1(this.currentAccount).M0(Long.valueOf(this.f1)))) {
                getMessagesController().O1().j(a(), new ym0((byte) 22), false, this.A0);
                return;
            }
            return;
        }
        int i3 = 0;
        r3 = false;
        boolean z = false;
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = zg7.s5;
            Object[] objArr2 = ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0 && (intValue & TLObject.FLAG_19) == 0) ? false : true;
            if (this.e1 != 0) {
                if (objArr2 != false) {
                    e4(true);
                }
                if ((intValue & 1024) == 0 || (iv8Var2 = this.a) == null || (wb9Var = (wb9) iv8Var2.M(this.H3, false)) == null) {
                    return;
                }
                this.d.t(wb9Var, this.H3);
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
                if (!objArr2 == true || (iv8Var = this.a) == null) {
                    return;
                }
                int childCount = iv8Var.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt = this.a.getChildAt(i6);
                    if (childAt instanceof vgc) {
                        ((vgc) childAt).i(intValue);
                    }
                }
                return;
            }
            return;
        }
        if (i == es7.g1) {
            Long l = (Long) objArr[0];
            if (this.v2 == null || (chat = this.F2) == null || chat.id != l.longValue()) {
                return;
            }
            this.v2.online_count = ((Integer) objArr[1]).intValue();
            c4(true);
            e4(false);
            return;
        }
        if (i == es7.N || i == es7.b1) {
            L1(true);
            return;
        }
        if (i == es7.a0) {
            if (this.j1) {
                ol.d3(new ns8(this, objArr, (byte) 12));
                return;
            }
            return;
        }
        if (i == es7.Y) {
            TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) objArr[0];
            TLRPC.EncryptedChat encryptedChat2 = this.E2;
            if (encryptedChat2 == null || encryptedChat.id != encryptedChat2.id) {
                return;
            }
            this.E2 = encryptedChat;
            Z3(false, false);
            f54 f54Var = this.Y1;
            if (f54Var != null) {
                f54Var.i();
                return;
            }
            return;
        }
        if (i == es7.g0) {
            boolean z2 = this.k1;
            boolean z3 = getMessagesController().x0.indexOfKey(this.e1) >= 0;
            this.k1 = z3;
            if (z2 != z3) {
                L1(true);
                Z3(false, false);
                return;
            }
            return;
        }
        if (i == es7.v2) {
            Long l2 = (Long) objArr[0];
            if (this.F2 != null) {
                long longValue = l2.longValue();
                TLRPC.Chat chat2 = this.F2;
                if (longValue == chat2.id && ne2.w(14, chat2)) {
                    TLRPC.ChatFull N0 = zg7.s1(this.currentAccount).N0(l2.longValue());
                    if (N0 != null) {
                        TLRPC.ChatFull chatFull4 = this.v2;
                        if (chatFull4 != null) {
                            N0.participants = chatFull4.participants;
                        }
                        this.v2 = N0;
                    }
                    qw8 qw8Var = this.O;
                    if (qw8Var != null) {
                        qw8Var.setChatInfo(this.v2);
                    }
                    TLRPC.ChatFull chatFull5 = this.v2;
                    if (chatFull5 != null) {
                        TLRPC.InputGroupCall inputGroupCall = chatFull5.call;
                        boolean z4 = this.p1;
                        if (inputGroupCall != null ? z4 : !z4) {
                            L1(false);
                        }
                    }
                    uv8 uv8Var = this.v0;
                    if (uv8Var != null && (chatFull3 = this.v2) != null) {
                        uv8Var.setStories(chatFull3.stories);
                    }
                    qz8 qz8Var = this.w0;
                    if (qz8Var != null) {
                        qz8Var.a();
                    }
                    rv8 rv8Var = this.f0;
                    if (rv8Var != null) {
                        rv8Var.setHasStories(N2());
                    }
                    if (l2.longValue() != 0) {
                        boolean z5 = d21.a;
                        r2 = (getMessagesController().M3() || (chatFull2 = this.v2) == null || !chatFull2.stargifts_available) ? false : true;
                        this.T0.Q(38, r2);
                        ku8 ku8Var = this.a0;
                        if (ku8Var != null) {
                            ku8Var.o(3, r2);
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
        if (i == es7.T) {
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
                sv8 sv8Var = this.o0;
                if (sv8Var != null && !this.q1) {
                    sv8Var.setChatInfo(this.v2);
                }
                Z3(true, false);
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.f1));
                if (M0 != null) {
                    this.F2 = M0;
                    L1(true);
                }
                f54 f54Var2 = this.Y1;
                if (f54Var2 != null) {
                    f54Var2.i();
                }
                if (this.F2.megagroup && (objArr3 != false || !booleanValue)) {
                    a2(true);
                }
                I3();
                k4();
                uv8 uv8Var2 = this.v0;
                if (uv8Var2 != null && (chatFull = this.v2) != null) {
                    uv8Var2.setStories(chatFull.stories);
                }
                qz8 qz8Var2 = this.w0;
                if (qz8Var2 != null) {
                    qz8Var2.a();
                }
                rv8 rv8Var2 = this.f0;
                if (rv8Var2 != null) {
                    rv8Var2.setHasStories(N2());
                }
                qw8 qw8Var2 = this.O;
                if (qw8Var2 != null) {
                    qw8Var2.setChatInfo(this.v2);
                    return;
                }
                return;
            }
            return;
        }
        if (i == es7.s) {
            removeSelfFromStack(true);
            return;
        }
        if (i == es7.u) {
            long longValue2 = ((Long) objArr[0]).longValue();
            boolean booleanValue2 = ((Boolean) objArr[1]).booleanValue();
            if (longValue2 == a() && (ro5Var = this.parentLayout) != null && ro5Var.getFragmentStack().contains(this)) {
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
        if (i == es7.D0) {
            TL_bots.BotInfo botInfo = (TL_bots.BotInfo) objArr[0];
            if (botInfo.user_id == this.e1) {
                this.G2 = botInfo;
                Z3(false, false);
                return;
            }
            return;
        }
        if (i == es7.E0) {
            if (((Long) objArr[0]).longValue() == this.e1) {
                TLRPC.UserFull userFull = (TLRPC.UserFull) objArr[1];
                this.w2 = userFull;
                c1b c1bVar = this.T;
                if (c1bVar != null) {
                    c1bVar.set(userFull.stars_rating);
                }
                uv8 uv8Var3 = this.v0;
                if (uv8Var3 != null) {
                    uv8Var3.setStories(this.w2.stories);
                }
                qz8 qz8Var3 = this.w0;
                if (qz8Var3 != null) {
                    qz8Var3.a();
                }
                rv8 rv8Var3 = this.f0;
                if (rv8Var3 != null) {
                    rv8Var3.setHasStories(N2());
                }
                qw8 qw8Var3 = this.O;
                if (qw8Var3 != null) {
                    qw8Var3.setUserInfo(this.w2);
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
                    qw8 qw8Var4 = this.O;
                    if (qw8Var4 != null) {
                        qw8Var4.setCommonGroupsCount(this.w2.common_chats_count);
                        W();
                        moa moaVar = this.R;
                        if (moaVar == null || moaVar.E) {
                            resumeDelayedFragmentAnimation();
                            O2(true);
                        }
                    }
                }
                I3();
                k4();
                if (this.x2 == null && !s2()) {
                    dy8 dy8Var = new dy8(this.currentAccount);
                    this.x2 = dy8Var;
                    w96 w96Var = new w96(this, (byte) 17);
                    if (dy8Var.c) {
                        w96Var.run();
                    } else {
                        dy8Var.h.add(w96Var);
                    }
                    this.x2.b(this.w2);
                }
                if (!s2()) {
                    ux8 ux8Var = this.z2;
                    ux8 c = ux8.c(this.currentAccount, this.w2, ux8Var);
                    this.z2 = c;
                    this.y2 = c != ux8Var;
                    if (c != null) {
                        w96 w96Var2 = new w96(this, (byte) 18);
                        if (c.b) {
                            w96Var2.run();
                        } else {
                            c.h.add(w96Var2);
                        }
                    }
                }
                if (this.T0 != null) {
                    boolean o2 = o2();
                    ira iraVar = this.T0;
                    if (o2) {
                        iraVar.S(44);
                    } else {
                        iraVar.u(44);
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
        if (i == es7.k0) {
            return;
        }
        if (i == 1) {
            if (((Boolean) objArr[2]).booleanValue() || a() != ((Long) objArr[0]).longValue()) {
                return;
            }
            ArrayList arrayList = (ArrayList) objArr[1];
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                t87 t87Var = (t87) arrayList.get(i7);
                if (this.E2 != null) {
                    TLRPC.MessageAction messageAction = t87Var.k.action;
                    if ((messageAction instanceof TLRPC.TL_messageEncryptedAction) && (messageAction.encryptedAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL) && (gx8Var = this.d) != null) {
                        gx8Var.f();
                    }
                }
            }
            return;
        }
        if (i == es7.l4) {
            iv8 iv8Var3 = this.a;
            if (iv8Var3 != null) {
                iv8Var3.m1();
                return;
            }
            return;
        }
        if (i == es7.A4) {
            Z3(false, false);
            return;
        }
        if (i == es7.s1) {
            int i8 = this.d3;
            int i9 = this.b3;
            int i10 = this.Z2;
            f4();
            gx8 gx8Var2 = this.d;
            if (gx8Var2 != null) {
                if (i8 == this.d3 && i9 == this.b3 && i10 == this.Z2) {
                    return;
                }
                gx8Var2.f();
                return;
            }
            return;
        }
        if (i == es7.t5) {
            if (this.q1) {
                e4(false);
                return;
            }
            return;
        }
        if (i == es7.D1) {
            px8 px8Var = this.e;
            if (px8Var != null) {
                px8Var.c = px8.H(this);
                this.e.w.clear();
                this.e.J();
                px8 px8Var2 = this.e;
                px8Var2.I(px8Var2.E);
                return;
            }
            return;
        }
        if (i == es7.c0) {
            e4(false);
            return;
        }
        if (i == es7.y5 || i == es7.I5) {
            rv8 rv8Var4 = this.f0;
            if (rv8Var4 != null) {
                rv8Var4.setHasStories(N2());
                this.f0.setRoundRadiusForExpand((int) ol.S1(m2(), 0.0f, this.l2));
            }
            uv8 uv8Var4 = this.v0;
            if (uv8Var4 != null) {
                TLRPC.UserFull userFull3 = this.w2;
                if (userFull3 != null) {
                    uv8Var4.setStories(userFull3.stories);
                    return;
                }
                TLRPC.ChatFull chatFull8 = this.v2;
                if (chatFull8 != null) {
                    uv8Var4.setStories(chatFull8.stories);
                    return;
                }
                return;
            }
            return;
        }
        byte b = 20;
        if (i == es7.j3) {
            ira iraVar2 = this.T0;
            if (iraVar2 != null) {
                TL_account.RequirementToContact O2 = getMessagesController().O2(this.e1);
                if (O2 != null && !(O2 instanceof TL_account.requirementToContactEmpty)) {
                    r2 = false;
                }
                iraVar2.Q(20, r2);
            }
            L3();
            return;
        }
        if (i == es7.i5) {
            L3();
            return;
        }
        if (i == es7.z3) {
            Z3(false, false);
            return;
        }
        if (i == es7.D3) {
            Z3(false, false);
            return;
        }
        if (i == es7.E3) {
            Z3(false, false);
            return;
        }
        if (i == es7.y1) {
            if (a() == ((Long) objArr[0]).longValue()) {
                ro5 ro5Var2 = this.parentLayout;
                if (ro5Var2 == null || ro5Var2.getLastFragment() != this) {
                    removeSelfFromStack();
                    return;
                } else {
                    finishFragment();
                    return;
                }
            }
            return;
        }
        if (i == es7.g3) {
            long longValue3 = ((Long) objArr[0]).longValue();
            if (this.N4 >= 0 || longValue3 != a()) {
                return;
            }
            f4();
            W();
            gx8 gx8Var3 = this.d;
            if (gx8Var3 != null) {
                gx8Var3.f();
                return;
            }
            return;
        }
        if (i == es7.H3) {
            if (((Long) objArr[0]).longValue() != a() || s2()) {
                return;
            }
            if (this.N4 >= 0) {
                qw8 qw8Var5 = this.O;
                if (qw8Var5 != null) {
                    qw8Var5.N1(true);
                    return;
                }
                return;
            }
            f4();
            W();
            gx8 gx8Var4 = this.d;
            if (gx8Var4 != null) {
                gx8Var4.f();
            }
            ol.d3(new w96(this, (byte) 19));
            return;
        }
        if (i == es7.X3) {
            if (((Long) objArr[0]).longValue() != a() || this.e1 <= 0) {
                return;
            }
            TLRPC.UserFull Y1 = getMessagesController().Y1(this.e1);
            if (Y1 != null) {
                this.w2 = Y1;
            }
            f4();
            W();
            iv8 iv8Var4 = this.a;
            if (iv8Var4 != null && iv8Var4.e0()) {
                this.a.post(new w96(this, b));
                return;
            }
            gx8 gx8Var5 = this.d;
            if (gx8Var5 != null) {
                gx8Var5.f();
                return;
            }
            return;
        }
        if (i != es7.Y3) {
            return;
        }
        long longValue4 = ((Long) objArr[0]).longValue();
        long longValue5 = ((Long) objArr[1]).longValue();
        TLRPC.Chat chat4 = this.F2;
        if (chat4 == null || chat4.id != longValue4) {
            return;
        }
        String str = (String) objArr[2];
        am6 am6Var = this.C1;
        if (am6Var != null && (chatParticipant = (TLRPC.ChatParticipant) am6Var.f(longValue5)) != null) {
            chatParticipant.setRank(longValue5, str);
        }
        TLRPC.ChannelParticipant channelParticipant = this.H2;
        if (channelParticipant != null && channelParticipant.user_id == longValue5) {
            channelParticipant.rank = str;
        }
        while (true) {
            ArrayList arrayList2 = this.U4;
            if (i3 >= arrayList2.size()) {
                ol.W3(this.a);
                return;
            } else {
                ((TLRPC.ChatParticipant) arrayList2.get(i3)).setRank(longValue5, str);
                i3++;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void dismissCurrentDialog() {
        tr5 tr5Var = this.r0;
        if (tr5Var == null || !tr5Var.f(this.visibleDialog)) {
            super.dismissCurrentDialog();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean dismissDialogOnPause(Dialog dialog) {
        tr5 tr5Var = this.r0;
        return (tr5Var == null || dialog != tr5Var.c) && super.dismissDialogOnPause(dialog);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override // ina
    public final mc9 e() {
        return this.a;
    }

    public final int e2() {
        return X1() == 0 ? ol.M(168.0f) : ol.M(152.0f);
    }

    public final void e3(int i, TLRPC.User user, TLRPC.ChatParticipant chatParticipant, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z) {
        boolean[] zArr = new boolean[1];
        bw8 bw8Var = new bw8(this, user.id, this.f1, tL_chatAdminRights, this.F2.default_banned_rights, tL_chatBannedRights, str, i, zArr, user);
        bw8Var.Y0 = new cw8(this, i, chatParticipant, z, zArr);
        presentFragment(bw8Var);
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
        dr5 m;
        dr5 m2;
        dr5 C;
        View m3;
        TLRPC.Chat chat;
        dr5 dr5Var;
        int i;
        TLRPC.VideoSize videoSize;
        jjc jjcVar;
        TLRPC.User user;
        dr5 dr5Var2;
        dr5 dr5Var3;
        TLRPC.User user2;
        TLRPC.UserStatus userStatus;
        boolean z5;
        bra braVar;
        qx8 qx8Var;
        Drawable drawable;
        boolean z6;
        boolean E2;
        boolean z7;
        boolean z8;
        l02 l02Var;
        String str2;
        TL_stars.Tl_starsRating tl_starsRating;
        TL_stars.Tl_starsRating tl_starsRating2;
        dr5 dr5Var4;
        rl3 rl3Var;
        jk3 jk3Var;
        if (this.Y == null || this.f == null || getParentActivity() == null) {
            return;
        }
        ro5 ro5Var = this.parentLayout;
        if (ro5Var == null || ro5Var.getFragmentStack().size() < 2) {
            obj = null;
        } else {
            Object obj2 = (org.telegram.ui.ActionBar.e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2);
            obj = obj2 instanceof l02 ? obj2 : null;
            if (obj2 instanceof fn6) {
                obj2 = ((fn6) obj2).N;
            }
            if ((obj2 instanceof rl3) && (jk3Var = (rl3Var = (rl3) obj2).H3) != null) {
                qk3 qk3Var = jk3Var.a;
                if (op8.A(qk3Var)) {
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
                    TLRPC.EmojiStatus emojiStatus = getMessagesController().K2(X1.id) ? null : X1.emoji_status;
                    pg7 pg7Var = this.n6;
                    pg7 a = pg7.a(emojiStatus);
                    this.n6 = a;
                    if (a == null) {
                        int n = mhc.n(X1);
                        qg7 qg7Var = zg7.s1(this.currentAccount).G3;
                        a = qg7Var == null ? null : qg7Var.d(n);
                        this.n6 = a;
                    }
                    if (pg7Var != a) {
                        m4();
                    }
                    sx8 sx8Var = this.d1;
                    if (sx8Var != null) {
                        boolean z11 = emojiStatus instanceof TLRPC.TL_emojiStatusCollectible;
                        sx8Var.b(z11 ? ((TLRPC.TL_emojiStatusCollectible) emojiStatus).pattern_document_id : mhc.m(X1), z11);
                    }
                    c1b c1bVar = this.T;
                    if (c1bVar != null) {
                        c1bVar.b.a(this.n6);
                        c1bVar.invalidate();
                    }
                    s3(emojiStatus instanceof TLRPC.TL_emojiStatusCollectible ? emojiStatus : null);
                    dr5 m4 = dr5.m(ygc.t0, 0, X1);
                    dr5 m5 = dr5.m(ygc.t0, 1, X1);
                    dr5 m6 = dr5.m(ygc.t0, 4, X1);
                    TLRPC.UserFull userFull = this.w2;
                    if (userFull != null) {
                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                        videoSize = qe4.T((userProfilePhoto2 == null || !userProfilePhoto2.personal) ? userFull.profile_photo : userFull.personal_photo);
                        if (videoSize != null) {
                            jjcVar = new jjc(videoSize, X1.premium, 2);
                            dr5 C2 = this.o0.C(m5, m4);
                            if (this.J2 == null) {
                                this.o0.H(jjcVar, m4, m5, z);
                            }
                            if (this.K2 == null) {
                                if (videoSize != null) {
                                    this.f0.setImageDrawable(jjcVar);
                                } else {
                                    if (m6 == null || X1.photo.personal) {
                                        user = X1;
                                        dr5Var3 = m5;
                                        rv8 rv8Var = this.f0;
                                        rv8Var.a.Y(C2, "g", m4, "100_100", dr5Var3, "50_50", this.q0, 0L, null, user, 1);
                                        dr5Var2 = m4;
                                        rv8Var.f();
                                    } else {
                                        this.f0.getImageReceiver().z1 = true;
                                        rv8 rv8Var2 = this.f0;
                                        user = X1;
                                        dr5Var3 = m5;
                                        rv8Var2.a.Y(m6, "avatar", m4, "50_50", dr5Var3, "50_50", this.q0, 0L, null, user, 1);
                                        rv8Var2.f();
                                        dr5Var2 = m4;
                                    }
                                    int i2 = this.P2;
                                    if (dr5Var3 == null ? i2 == -1 : i2 != -1) {
                                        Z3(false, false);
                                        O2(true);
                                    }
                                    if (dr5Var2 != null || ((dr5Var4 = this.C0) != null && dr5Var2.s == dr5Var4.s)) {
                                        user2 = user;
                                    } else {
                                        this.C0 = dr5Var2;
                                        TLRPC.User user3 = user;
                                        getFileLoader().X(dr5Var2, user3, null, 0, 1);
                                        user2 = user3;
                                    }
                                    CharSequence r = mhc.r(user2);
                                    if (user2.id != getUserConfig().e()) {
                                        long j2 = user2.id;
                                        if (j2 == 489000) {
                                            str = pf6.M0(2131743257, null);
                                        } else if (j2 == 333000 || j2 == 777000 || j2 == 42777) {
                                            str = pf6.M0(2131745276, null);
                                        } else if (zg7.J2(user2)) {
                                            str = pf6.M0(2131743964, null);
                                        } else if (this.s2) {
                                            int i3 = user2.bot_active_users;
                                            str = i3 != 0 ? pf6.H(',', "BotUsers", i3) : mhc.e(user2);
                                        } else {
                                            boolean[] zArr = this.K0;
                                            zArr[0] = false;
                                            str = pf6.d0(this.currentAccount, user2, zArr, z10 ? new boolean[1] : null);
                                            boolean z12 = (zArr[0] || getUserConfig().p() || (userStatus = user2.status) == null || (!(userStatus instanceof TLRPC.TL_userStatusRecently) && !(userStatus instanceof TLRPC.TL_userStatusLastMonth) && !(userStatus instanceof TLRPC.TL_userStatusLastWeek)) || !userStatus.by_me) ? false : true;
                                            tv8 tv8Var = this.r;
                                            z5 = z12;
                                            if (tv8Var != null) {
                                                z5 = z12;
                                                if (!this.X5) {
                                                    int i4 = (zArr[0] && this.n6 == null) ? xtb.si : xtb.B8;
                                                    tv8Var.setTag(Integer.valueOf(i4));
                                                    z5 = z12;
                                                    if (!this.q2) {
                                                        this.r.setTextColor(A1(xtb.v0(i4, this.A0), Boolean.valueOf(zArr[0])));
                                                        z5 = z12;
                                                    }
                                                }
                                            }
                                            TLRPC.UserProfilePhoto userProfilePhoto3 = user2.photo;
                                            this.w5 = userProfilePhoto3 == null && userProfilePhoto3.personal;
                                            r = sx3.m(r, this.f.getPaint().getFontMetricsInt(), false, null, 0);
                                            if (z2) {
                                                this.f0.setAnimateFromImageReceiver(((bw1) obj).p1.getAvatarImageView().getImageReceiver());
                                            }
                                            this.f.l(r, false);
                                            braVar = this.simpleActionBar;
                                            if (braVar != null) {
                                                braVar.setTitle(r);
                                            }
                                            this.r.setDrawablePadding(ol.M(9.0f));
                                            this.r.setRightDrawableInside(true);
                                            tv8 tv8Var2 = this.r;
                                            if (z5) {
                                                qx8Var = null;
                                            } else {
                                                if (this.F6 == null) {
                                                    qx8 qx8Var2 = new qx8(pf6.M0(2131744533, null));
                                                    this.F6 = qx8Var2;
                                                    qx8Var2.setAlpha((int) (Math.min(1.0f, this.Q1 / d2()) * 255.0f));
                                                    this.F6.a(lo2.f(this.l2, xtb.p1(0.5f, xtb.a(0.18f, -0.1f, this.c1)), 603979775));
                                                }
                                                qx8Var = this.F6;
                                            }
                                            tv8Var2.i(qx8Var);
                                            this.r.setRightDrawableOnClick(!z5 ? new pu8(this, (byte) 5) : null);
                                            if (this.E2 == null) {
                                                drawable = this.x;
                                                if (drawable == null) {
                                                    drawable = xtb.l4.getConstantState().newDrawable().mutate();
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
                                                    iz9 iz9Var = new iz9(i5);
                                                    this.L = iz9Var;
                                                    iz9Var.b(xtb.v0(xtb.h8, this.A0));
                                                }
                                                ot1Var.j(this.L);
                                                this.n = pf6.M0(2131745577, null);
                                            } else {
                                                boolean z13 = user2.verified;
                                                ot1 ot1Var2 = this.f;
                                                if (z13) {
                                                    ot1Var2.j(n2());
                                                    this.n = pf6.M0(2131754734, null);
                                                } else {
                                                    ot1Var2.j(null);
                                                    this.n = null;
                                                }
                                            }
                                            if (!zg7.J2(user2) || uh3.f(emojiStatus) == 0) {
                                                getMessagesController().getClass();
                                                E2 = zg7.E2(user2);
                                                ot1 ot1Var3 = this.f;
                                                if (E2) {
                                                    ot1Var3.i(null);
                                                    this.h = null;
                                                    z7 = false;
                                                    z8 = false;
                                                } else {
                                                    ot1Var3.i(b2(null, true));
                                                    this.h = pf6.M0(2131754797, null);
                                                    z7 = true;
                                                    z8 = false;
                                                }
                                            } else {
                                                this.f.i(b2(emojiStatus, true));
                                                this.h = pf6.M0(2131754797, null);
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
                                                if (zg7.E2(user2)) {
                                                    this.f.setRightDrawableOnClick(new pu8(this, (byte) 6));
                                                }
                                            }
                                            if (!user2.self) {
                                                getMessagesController().getClass();
                                                if (zg7.E2(user2)) {
                                                    ot1 ot1Var4 = this.f;
                                                    TLRPC.User user4 = user2;
                                                    user2 = user4;
                                                    ot1Var4.setRightDrawableOnClick(new jg((Object) this, (Object) emojiStatus, (Object) user4, (Object) ot1Var4, (byte) 14));
                                                }
                                            }
                                            if (this.e1 != ygc.h(this.currentAccount).n) {
                                                if (this.v5) {
                                                    TLRPC.UserFull userFull2 = this.w2;
                                                    if (userFull2 == null || (tl_starsRating = userFull2.stars_rating) == null || tl_starsRating.stars >= 0) {
                                                        str2 = null;
                                                        str = pf6.M0(2131747540, null);
                                                    } else {
                                                        str2 = null;
                                                        str = pf6.M0(2131744816, null).toLowerCase(Locale.ROOT);
                                                    }
                                                } else {
                                                    str2 = null;
                                                }
                                                this.z6 = pf6.M0(2131750799, str2);
                                            } else {
                                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                                                spannableStringBuilder.append((CharSequence) " d ");
                                                TLRPC.UserProfilePhoto userProfilePhoto4 = user2.photo;
                                                spannableStringBuilder.append((CharSequence) pf6.M0((userProfilePhoto4 != null && userProfilePhoto4.personal && userProfilePhoto4.has_video) ? 2131751644 : 2131751645, null));
                                                spannableStringBuilder.setSpan(new or3(), str.length() + 1, str.length() + 2, 0);
                                                this.z6 = spannableStringBuilder;
                                            }
                                            this.y6 = str;
                                            d4();
                                            l02Var = this.m5;
                                            if (l02Var != null) {
                                                l02Var.s();
                                            }
                                            this.f0.getImageReceiver().v0(PhotoViewer.S0(fileLocation) && (getLastStoryViewer() == null || getLastStoryViewer().t0.a != this.f0), this.v0 != null);
                                        }
                                    } else if (mhc.s(this.w2)) {
                                        this.v5 = true;
                                        TLRPC.PhotoSize x = qe4.x(this.w2.fallback_photo.sizes, 1000, false, null, false);
                                        if (x != null) {
                                            this.x5.c0(dr5.i(x, this.w2.fallback_photo), "50_50", null, 0L, null, ygc.h(this.currentAccount).f(), 0);
                                        }
                                    } else {
                                        TLRPC.UserFull userFull3 = this.w2;
                                        str = (userFull3 == null || (tl_starsRating2 = userFull3.stars_rating) == null || tl_starsRating2.stars >= 0) ? pf6.M0(2131747540, null) : pf6.M0(2131744816, null).toLowerCase(Locale.ROOT);
                                    }
                                    z5 = false;
                                    TLRPC.UserProfilePhoto userProfilePhoto32 = user2.photo;
                                    this.w5 = userProfilePhoto32 == null && userProfilePhoto32.personal;
                                    r = sx3.m(r, this.f.getPaint().getFontMetricsInt(), false, null, 0);
                                    if (z2) {
                                    }
                                    this.f.l(r, false);
                                    braVar = this.simpleActionBar;
                                    if (braVar != null) {
                                    }
                                    this.r.setDrawablePadding(ol.M(9.0f));
                                    this.r.setRightDrawableInside(true);
                                    tv8 tv8Var22 = this.r;
                                    if (z5) {
                                    }
                                    tv8Var22.i(qx8Var);
                                    this.r.setRightDrawableOnClick(!z5 ? new pu8(this, (byte) 5) : null);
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
                                    this.n = pf6.M0(2131745577, null);
                                    if (zg7.J2(user2)) {
                                    }
                                    getMessagesController().getClass();
                                    E2 = zg7.E2(user2);
                                    ot1 ot1Var32 = this.f;
                                    if (E2) {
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
                                    if (this.e1 != ygc.h(this.currentAccount).n) {
                                    }
                                    this.y6 = str;
                                    d4();
                                    l02Var = this.m5;
                                    if (l02Var != null) {
                                    }
                                    this.f0.getImageReceiver().v0(PhotoViewer.S0(fileLocation) && (getLastStoryViewer() == null || getLastStoryViewer().t0.a != this.f0), this.v0 != null);
                                }
                            }
                            user = X1;
                            dr5Var2 = m4;
                            dr5Var3 = m5;
                            int i22 = this.P2;
                            if (dr5Var3 == null) {
                                Z3(false, false);
                                O2(true);
                                if (dr5Var2 != null) {
                                }
                                user2 = user;
                                CharSequence r2 = mhc.r(user2);
                                if (user2.id != getUserConfig().e()) {
                                }
                                z5 = false;
                                TLRPC.UserProfilePhoto userProfilePhoto322 = user2.photo;
                                this.w5 = userProfilePhoto322 == null && userProfilePhoto322.personal;
                                r2 = sx3.m(r2, this.f.getPaint().getFontMetricsInt(), false, null, 0);
                                if (z2) {
                                }
                                this.f.l(r2, false);
                                braVar = this.simpleActionBar;
                                if (braVar != null) {
                                }
                                this.r.setDrawablePadding(ol.M(9.0f));
                                this.r.setRightDrawableInside(true);
                                tv8 tv8Var222 = this.r;
                                if (z5) {
                                }
                                tv8Var222.i(qx8Var);
                                this.r.setRightDrawableOnClick(!z5 ? new pu8(this, (byte) 5) : null);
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
                                this.n = pf6.M0(2131745577, null);
                                if (zg7.J2(user2)) {
                                }
                                getMessagesController().getClass();
                                E2 = zg7.E2(user2);
                                ot1 ot1Var322 = this.f;
                                if (E2) {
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
                                if (this.e1 != ygc.h(this.currentAccount).n) {
                                }
                                this.y6 = str;
                                d4();
                                l02Var = this.m5;
                                if (l02Var != null) {
                                }
                                this.f0.getImageReceiver().v0(PhotoViewer.S0(fileLocation) && (getLastStoryViewer() == null || getLastStoryViewer().t0.a != this.f0), this.v0 != null);
                            } else {
                                Z3(false, false);
                                O2(true);
                                if (dr5Var2 != null) {
                                }
                                user2 = user;
                                CharSequence r22 = mhc.r(user2);
                                if (user2.id != getUserConfig().e()) {
                                }
                                z5 = false;
                                TLRPC.UserProfilePhoto userProfilePhoto3222 = user2.photo;
                                this.w5 = userProfilePhoto3222 == null && userProfilePhoto3222.personal;
                                r22 = sx3.m(r22, this.f.getPaint().getFontMetricsInt(), false, null, 0);
                                if (z2) {
                                }
                                this.f.l(r22, false);
                                braVar = this.simpleActionBar;
                                if (braVar != null) {
                                }
                                this.r.setDrawablePadding(ol.M(9.0f));
                                this.r.setRightDrawableInside(true);
                                tv8 tv8Var2222 = this.r;
                                if (z5) {
                                }
                                tv8Var2222.i(qx8Var);
                                this.r.setRightDrawableOnClick(!z5 ? new pu8(this, (byte) 5) : null);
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
                                this.n = pf6.M0(2131745577, null);
                                if (zg7.J2(user2)) {
                                }
                                getMessagesController().getClass();
                                E2 = zg7.E2(user2);
                                ot1 ot1Var3222 = this.f;
                                if (E2) {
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
                                if (this.e1 != ygc.h(this.currentAccount).n) {
                                }
                                this.y6 = str;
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
                    jjcVar = null;
                    dr5 C22 = this.o0.C(m5, m4);
                    if (this.J2 == null) {
                    }
                    if (this.K2 == null) {
                    }
                    user = X1;
                    dr5Var2 = m4;
                    dr5Var3 = m5;
                    int i222 = this.P2;
                    if (dr5Var3 == null) {
                    }
                } else if (this.f1 != 0) {
                    TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.f1));
                    if (M0 != null) {
                        this.F2 = M0;
                    } else {
                        M0 = this.F2;
                    }
                    f54 f54Var = this.Y1;
                    if (f54Var != null) {
                        f54Var.i();
                    }
                    pg7 pg7Var2 = this.n6;
                    pg7 a2 = pg7.a(M0.emoji_status);
                    this.n6 = a2;
                    if (a2 == null) {
                        int I = ne2.I(M0);
                        qg7 qg7Var2 = zg7.s1(this.currentAccount).G3;
                        a2 = qg7Var2 == null ? null : qg7Var2.d(I);
                        this.n6 = a2;
                    }
                    if (pg7Var2 != a2) {
                        m4();
                    }
                    sx8 sx8Var2 = this.d1;
                    if (sx8Var2 != null) {
                        sx8Var2.b(ne2.J(M0), M0.emoji_status instanceof TLRPC.TL_emojiStatusCollectible);
                    }
                    TLRPC.EmojiStatus emojiStatus2 = M0.emoji_status;
                    s3(emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible ? (TLRPC.TL_emojiStatusCollectible) emojiStatus2 : null);
                    TLRPC.TL_forumTopic f2 = this.q1 ? getMessagesController().h4.f(this.f1, this.g1) : null;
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
                            G = this.F2.megagroup ? pf6.M0(2131748522, null).toLowerCase() : ne2.t0(M0) ? pf6.M0(2131752280, null).toLowerCase() : pf6.M0(2131752291, null).toLowerCase();
                        }
                        if (this.q1) {
                            int i6 = f2 != null ? f2.totalMessagesCount - 1 : 0;
                            if (i6 > 0) {
                                pf6.G(i6, "messages", Integer.valueOf(i6));
                            } else {
                                pf6.a0("TopicProfileStatus", null, 2131743653, M0.title);
                            }
                            SpannableString spannableString = new SpannableString(">");
                            spannableString.setSpan(new mo2(R.drawable.arrow_newchat, 0), 0, 1, 33);
                            G = new SpannableStringBuilder(M0.title).append(' ').append((CharSequence) spannableString);
                            z3 = true;
                            if (z2) {
                                bw1 bw1Var2 = (bw1) obj;
                                boolean z14 = bw1Var2.p1.getSubtitleTextView() instanceof ura;
                                rr1 rr1Var = bw1Var2.p1;
                                if (z14) {
                                    ((ura) rr1Var.getSubtitleTextView()).getText();
                                } else if (rr1Var.getSubtitleTextView() instanceof un) {
                                    ((un) bw1Var2.p1.getSubtitleTextView()).getText();
                                }
                                this.f0.setAnimateFromImageReceiver(bw1Var2.p1.getAvatarImageView().getImageReceiver());
                            }
                            if (!this.q1) {
                                charSequence = f2 != null ? f2.title : "";
                            } else if (ne2.p0(M0)) {
                                charSequence = pf6.M0(2131752176, null);
                            } else {
                                charSequence = M0.title;
                                if (charSequence == null) {
                                    charSequence = null;
                                }
                            }
                            if (charSequence == null) {
                                try {
                                    charSequence = sx3.m(charSequence, this.f.getPaint().getFontMetricsInt(), false, null, 0);
                                } catch (Exception unused) {
                                }
                                l = this.f.l(charSequence, false);
                                bra braVar2 = this.simpleActionBar;
                                if (braVar2 != null) {
                                    braVar2.setTitle(charSequence);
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
                                    iz9 iz9Var2 = new iz9(i7);
                                    this.L = iz9Var2;
                                    iz9Var2.b(xtb.v0(xtb.h8, this.A0));
                                }
                                ot1Var6.j(this.L);
                                this.h = pf6.M0(2131745577, null);
                            } else {
                                boolean z15 = M0.verified;
                                ot1 ot1Var7 = this.f;
                                if (z15) {
                                    ot1Var7.j(n2());
                                    this.h = pf6.M0(2131754734, null);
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
                                    this.f.setRightDrawableOnClick(new pu8(this, (byte) 7));
                                    if (this.S) {
                                        this.S = true;
                                        getMediaDataController().a1();
                                    }
                                } else {
                                    TLRPC.EmojiStatus emojiStatus3 = M0.emoji_status;
                                    if (emojiStatus3 instanceof TLRPC.TL_emojiStatusCollectible) {
                                        this.f.setRightDrawableOnClick(new zu8(this, ((TLRPC.TL_emojiStatusCollectible) emojiStatus3).slug, r9 ? (byte) 1 : (byte) 0));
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
                                spannableStringBuilder2.setSpan(new mo2(R.drawable.mini_ephemeral_hidden_16, 0), 0, 1, 33);
                                spannableStringBuilder2.append((CharSequence) pf6.M0(2131751883, null));
                                spannableStringBuilder2.append((CharSequence) " * ");
                                int length = spannableStringBuilder2.length();
                                spannableStringBuilder2.setSpan(new or3(), length - 2, length - 1, 33);
                                spannableStringBuilder2.append(G);
                                G = spannableStringBuilder2;
                            }
                            this.y6 = G;
                            this.z6 = null;
                            d4();
                            if (this.q1) {
                                tv8 tv8Var3 = this.r;
                                if (z3) {
                                    tv8Var3.setOnClickListener(new pu8(this, (byte) 8));
                                } else {
                                    tv8Var3.setOnClickListener(null);
                                    this.r.setClickable(false);
                                }
                            }
                            if (l) {
                                O2(true);
                            }
                            TLRPC.ChatPhoto chatPhoto = M0.photo;
                            TLRPC.FileLocation fileLocation2 = (chatPhoto != null || this.q1) ? null : chatPhoto.photo_big;
                            if (!this.q1) {
                                kr4.q(this.f0, f2, true, true, this.A0);
                                m2 = null;
                                C = null;
                                m = null;
                            } else if (ne2.p0(this.F2)) {
                                TLRPC.Chat u1 = getMessagesController().u1(this.F2.id);
                                this.q0.p(u1);
                                m = dr5.m(this.currentAccount, 0, u1);
                                m2 = dr5.m(this.currentAccount, 1, u1);
                                C = this.o0.C(m2, m);
                            } else {
                                this.q0.p(M0);
                                m = dr5.m(this.currentAccount, 0, M0);
                                m2 = dr5.m(this.currentAccount, 1, M0);
                                sv8 sv8Var = this.o0;
                                C = sv8Var != null ? sv8Var.C(m2, m) : null;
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
                            if (m != null && ((dr5Var = this.C0) == null || m.s != dr5Var.s)) {
                                this.C0 = m;
                                getFileLoader().X(m, chat, null, 0, 1);
                            }
                            this.f0.getImageReceiver().v0(PhotoViewer.S0(fileLocation2) && (getLastStoryViewer() == null || getLastStoryViewer().t0.a != this.f0), this.v0 != null);
                        } else if (!this.F2.megagroup) {
                            pf6.S(new int[1], this.v2.participants_count);
                            boolean z16 = this.F2.megagroup;
                            TLRPC.ChatFull chatFull2 = this.v2;
                            if (z16) {
                                pf6.G(chatFull2.participants_count, "Members", new Object[0]);
                                G = pf6.H(',', "Members", this.v2.participants_count);
                            } else {
                                pf6.G(chatFull2.participants_count, "Subscribers", new Object[0]);
                                G = pf6.H(',', "Subscribers", this.v2.participants_count);
                            }
                        } else if (this.C2 <= 1 || (i = this.v2.participants_count) == 0) {
                            int i8 = this.v2.participants_count;
                            if (i8 == 0) {
                                G = M0.has_geo ? pf6.M0(2131748385, null).toLowerCase() : ne2.t0(M0) ? pf6.M0(2131748381, null).toLowerCase() : pf6.M0(2131748384, null).toLowerCase();
                            } else {
                                pf6.G(i8, "Members", new Object[0]);
                                G = pf6.H(',', "Members", this.v2.participants_count);
                            }
                        } else {
                            pf6.G(i, "Members", new Object[0]);
                            pf6.G(Math.min(this.C2, this.v2.participants_count), "OnlineCount", new Object[0]);
                            G = jg4.y(pf6.H(',', "Members", this.v2.participants_count), ", ", pf6.H(',', "OnlineCount", Math.min(this.C2, this.v2.participants_count)));
                        }
                    } else if (ne2.k0(M0)) {
                        G = pf6.M0(2131742373, null);
                    } else if (ne2.l0(M0)) {
                        G = pf6.M0(2131742379, null);
                    } else {
                        int i9 = M0.participants_count;
                        TLRPC.ChatFull chatFull3 = this.v2;
                        if (chatFull3 != null && (chatParticipants = chatFull3.participants) != null) {
                            i9 = chatParticipants.participants.size();
                        }
                        G = (i9 == 0 || this.C2 <= 1) ? pf6.G(i9, "Members", new Object[0]) : jg4.y(pf6.G(i9, "Members", new Object[0]), ", ", pf6.G(this.C2, "OnlineCount", new Object[0]));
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
                    this.h = pf6.M0(2131745577, null);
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
                    this.y6 = G;
                    this.z6 = null;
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

    @Override // ina
    public final TLRPC.Chat f() {
        return this.F2;
    }

    public final float f2() {
        return Math.max(this.G5, this.W5);
    }

    public final void f3(String str, q1 q1Var) {
        if (str.startsWith("@")) {
            getMessagesController().G3(str.substring(1), this, 0, q1Var);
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
                ((bw1) eVar).a0.L1(null, str, false, false);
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
        iv8 iv8Var;
        ku8 ku8Var;
        d09 d09Var;
        int i2;
        long j;
        boolean z2;
        TLRPC.UserFull userFull;
        boolean z3;
        TLRPC.UserFull userFull2;
        TL_payments.starRefProgram starrefprogram;
        dy8 dy8Var;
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
        moa moaVar = this.R;
        if (moaVar != null) {
            int[] iArr = moaVar.c;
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
                    bg7 L0 = zg7.s1(this.currentAccount).L0(-j2);
                    if (L0 != null) {
                    }
                }
                if (this.s2) {
                    long j3 = this.e1;
                    if (j3 != 0) {
                        bg7 L02 = zg7.s1(this.currentAccount).L0(j3);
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
                if (!mhc.D(X1) || this.s1) {
                    String p = mhc.p(X1);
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
                    if (userFull10 == null || (userFull10.flags2 & 64) == 0 || ((dy8Var = this.x2) != null && dy8Var.c && dy8Var.d.isEmpty())) {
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
                    if (z7 && (userFull2 = this.w2) != null && (starrefprogram = userFull2.starref_program) != null && (starrefprogram.flags & 2) == 0 && getMessagesController().l4.L2.f()) {
                        int i20 = this.O2;
                        this.T3 = i20;
                        this.O2 = i20 + 2;
                        this.U3 = i20 + 1;
                    }
                    if (this.s2) {
                        if (this.t2 == null && getContext() != null) {
                            this.t2 = qr0.d(getContext(), this.currentAccount, this.e1);
                        }
                        if (this.u2 == null && getContext() != null) {
                            this.u2 = rp0.b(getContext(), this.currentAccount, this.e1);
                        }
                        qr0 qr0Var = this.t2;
                        boolean z8 = qr0Var != null && qr0Var.d;
                        rp0 rp0Var = this.u2;
                        boolean z9 = rp0Var != null && rp0Var.f;
                        TLRPC.UserFull userFull13 = this.w2;
                        if (userFull13 == null || !userFull13.bot_can_manage_emoji_status) {
                            if (!bia.d((Activity) getContext(), this.currentAccount, this.e1)) {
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
                        if (userFull14 != null && userFull14.can_view_revenue && iu0.g(this.currentAccount).i(this.e1) > j) {
                            int i29 = this.O2;
                            this.O2 = i29 + 1;
                            this.F4 = i29;
                        }
                        if (iu0.g(this.currentAccount).c(this.e1).amount > j || !iu0.g(this.currentAccount).k(this.e1).a[0].isEmpty()) {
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
                        if (!this.s1 && this.h5 && X1 != null && !X1.contact && !X1.bot && !mhc.C(X1.id)) {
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
                        sv8 sv8Var = this.o0;
                        if (sv8Var == null || sv8Var.getRealCount() == 0) {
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
                    Set set = getMessagesController().v3;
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
                    if (getMessagesController().l4.Q0.f() || !getMessagesController().G0.isEmpty()) {
                        int i44 = this.O2;
                        this.O2 = i44 + 1;
                        this.l3 = i44;
                    }
                    int i45 = this.O2;
                    this.o3 = i45;
                    this.h3 = i45 + 1;
                    this.O2 = i45 + 3;
                    this.p3 = i45 + 2;
                    if (!getMessagesController().L3()) {
                        int i46 = this.O2;
                        this.O2 = i46 + 1;
                        this.f4 = i46;
                    }
                    if (getMessagesController().h5()) {
                        int i47 = this.O2;
                        this.O2 = i47 + 1;
                        this.g4 = i47;
                    }
                    c3b.v(this.currentAccount, true).m();
                    org.telegram.messenger.a.m();
                    int i48 = this.O2;
                    this.O2 = i48 + 1;
                    this.h4 = i48;
                    if (!getMessagesController().L3()) {
                        int i49 = this.O2;
                        this.O2 = i49 + 1;
                        this.i4 = i49;
                    }
                    if (!getMessagesController().M3()) {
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
                    boolean z10 = d21.a;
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
                            if ((chatFull9.can_view_stars_revenue && (iu0.g(this.currentAccount).c(-this.f1).amount > 0 || !iu0.g(this.currentAccount).k(-this.f1).a[0].isEmpty())) || ((chatFull4 = this.v2) != null && chatFull4.can_view_revenue && iu0.g(this.currentAccount).i(-this.f1) > 0)) {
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
                                    qw8 qw8Var = this.O;
                                    if (qw8Var != null) {
                                        qw8Var.C1();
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
                                        qw8 qw8Var2 = this.O;
                                        if (qw8Var2 != null) {
                                            qw8Var2.h1(null, null);
                                        }
                                    } else {
                                        if (this.z4 != -1) {
                                            int i84 = this.O2;
                                            this.O2 = i84 + 1;
                                            this.K4 = i84;
                                        }
                                        qw8 qw8Var3 = this.O;
                                        if (qw8Var3 != null) {
                                            qw8Var3.h1(this.D2, this.v2);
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
                                qw8 qw8Var4 = this.O;
                                if (qw8Var4 != null) {
                                    qw8Var4.C1();
                                }
                            } else {
                                if (!ne2.r0(this.F2) && ne2.w(3, this.F2) && this.v2.participants_count < getMessagesController().Q2) {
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
                                    qw8 qw8Var5 = this.O;
                                    if (qw8Var5 != null) {
                                        qw8Var5.h1(null, null);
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
                                        this.O.h1(this.D2, this.v2);
                                    }
                                }
                            }
                            if (this.Q4 == -1) {
                                TLRPC.Chat chat3 = this.F2;
                                if (chat3.left && !chat3.kicked) {
                                    long j4 = zg7.w1(this.currentAccount).getLong("dialog_join_requested_time_" + this.i1, -1L);
                                    if (j4 <= 0 || System.currentTimeMillis() - j4 >= 120000) {
                                        ku8 ku8Var2 = this.a0;
                                        if (ku8Var2 == null || !ku8Var2.f()) {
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
                                            i = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? ol.m : 0);
                                        } else {
                                            i = 0;
                                        }
                                        if (this.a != null && i3 <= this.O2) {
                                            i2 = this.F0;
                                            if (i2 != 0) {
                                            }
                                            iv8Var = this.a;
                                            if (iv8Var != null) {
                                                iv8Var.setTranslateSelectorPosition(this.P3);
                                            }
                                            ku8Var = this.a0;
                                            if (ku8Var != null) {
                                                ku8Var.o(7, z4);
                                            }
                                            d09Var = this.c0;
                                            if (d09Var != null) {
                                                TLRPC.UserFull userFull15 = this.w2;
                                                if (userFull15 != null) {
                                                    d09Var.setMusicDocument(userFull15.saved_music);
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
                                        iv8Var = this.a;
                                        if (iv8Var != null) {
                                        }
                                        ku8Var = this.a0;
                                        if (ku8Var != null) {
                                        }
                                        d09Var = this.c0;
                                        if (d09Var != null) {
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
                            iv8Var = this.a;
                            if (iv8Var != null) {
                            }
                            ku8Var = this.a0;
                            if (ku8Var != null) {
                            }
                            d09Var = this.c0;
                            if (d09Var != null) {
                            }
                        }
                        this.D0 = 0;
                        iv8Var = this.a;
                        if (iv8Var != null) {
                        }
                        ku8Var = this.a0;
                        if (ku8Var != null) {
                        }
                        d09Var = this.c0;
                        if (d09Var != null) {
                        }
                    }
                }
                TLRPC.ChatFull chatFull11 = this.v2;
                if ((chatFull11 != null && chatFull11.can_view_stars_revenue && (iu0.g(this.currentAccount).c(-this.f1).amount > 0 || !iu0.g(this.currentAccount).k(-this.f1).a[0].isEmpty())) || ((chatFull = this.v2) != null && chatFull.can_view_revenue && iu0.g(this.currentAccount).i(-this.f1) > 0)) {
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
                iv8Var = this.a;
                if (iv8Var != null) {
                }
                ku8Var = this.a0;
                if (ku8Var != null) {
                }
                d09Var = this.c0;
                if (d09Var != null) {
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
            iv8Var = this.a;
            if (iv8Var != null) {
            }
            ku8Var = this.a0;
            if (ku8Var != null) {
            }
            d09Var = this.c0;
            if (d09Var != null) {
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
        iv8Var = this.a;
        if (iv8Var != null) {
        }
        ku8Var = this.a0;
        if (ku8Var != null) {
        }
        d09Var = this.c0;
        if (d09Var != null) {
        }
    }

    @Override // ina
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
                    mu8 mu8Var = new mu8(this, channelParticipant2, X1, chatParticipant, z15, str);
                    String str2 = str;
                    Drawable Z0 = view.getParent() instanceof mc9 ? ((mc9) view.getParent()).Z0(view, false) : null;
                    cy5 K = cy5.K(this, view);
                    K.Z(Z0);
                    K.w = false;
                    K.l(R.drawable.msg_discussion, pf6.M0(2131745316, null), new nu8(this, X1, b), !z3);
                    if (!z3 && (z9 || z10 || z11 || z12)) {
                        K.k();
                    }
                    K.l((z6 || !TextUtils.isEmpty(str2)) ? R.drawable.menu_tag_edit : R.drawable.menu_tag_plus, pf6.M0(z6 ? 2131751259 : TextUtils.isEmpty(str2) ? 2131754393 : 2131751232, null), new j27(this, X1, str2, z6, z7), z10);
                    K.l(R.drawable.msg_admins, pf6.M0(z15 ? 2131751261 : 2131745262, null), new rj8(mu8Var, (byte) 9), z9);
                    K.l(R.drawable.msg_permissions, pf6.M0(2131752513, null), new zt7(this, channelParticipant2, chatParticipant, X1, mu8Var, (byte) 10), z11);
                    K.m(R.drawable.msg_remove, new ns8(this, chatParticipant, (byte) 6), pf6.M0(2131748801, null), z12, true);
                    K.d0 = es7.T2;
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
        this.B6 = f;
        this.D6 = f2;
        byte b = this.J1;
        float l = Utilities.l(b == 2 ? 1.0f : (this.T1 >= 1.0f || b == 0) ? this.l2 : 0.0f);
        c1b c1bVar = this.T;
        return Math.max(0.0f, (l2() + this.u5) * l) + jg4.A(1.0f, l, f2 * (c1bVar != null ? c1bVar.getVisibilityFactor() : 0.0f), f);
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
            K = mhc.p(X1);
            if (X1 != null && K != null) {
                b = uh3.b(K, X1.usernames);
                if (this.e1 != 0) {
                    TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(this.f1));
                    if (ne2.t0(M02)) {
                        StringBuilder sb2 = new StringBuilder("https://");
                        sb2.append(getMessagesController().N2);
                        sb2.append("/");
                        sb2.append(ne2.K(M02, false));
                        if (this.g1 != 0) {
                            str3 = "/" + this.g1;
                        }
                        sb2.append(str3);
                        sb = sb2.toString();
                    } else {
                        StringBuilder sb3 = new StringBuilder("https://");
                        sb3.append(getMessagesController().N2);
                        sb3.append("/c/");
                        sb3.append(M02.id);
                        if (this.g1 != 0) {
                            str3 = "/" + this.g1;
                        }
                        sb3.append(str3);
                        sb = sb3.toString();
                    }
                    dw8 dw8Var = new dw8(this, getParentActivity(), sb, sb);
                    showDialog(dw8Var);
                    if (b != null && !b.editable) {
                        TL_fragment.TL_getCollectibleInfo tL_getCollectibleInfo = new TL_fragment.TL_getCollectibleInfo();
                        TL_fragment.TL_inputCollectibleUsername tL_inputCollectibleUsername = new TL_fragment.TL_inputCollectibleUsername();
                        tL_inputCollectibleUsername.username = b.username;
                        tL_getCollectibleInfo.collectible = tL_inputCollectibleUsername;
                        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getCollectibleInfo, new ts8(this, b, dw8Var, b2)), getClassGuid());
                        return true;
                    }
                } else if (!S1(i, view3)) {
                    if (b != null && !b.editable) {
                        TL_fragment.TL_getCollectibleInfo tL_getCollectibleInfo2 = new TL_fragment.TL_getCollectibleInfo();
                        TL_fragment.TL_inputCollectibleUsername tL_inputCollectibleUsername2 = new TL_fragment.TL_inputCollectibleUsername();
                        tL_inputCollectibleUsername2.username = b.username;
                        tL_getCollectibleInfo2.collectible = tL_inputCollectibleUsername2;
                        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getCollectibleInfo2, new rp7(this, b, (byte) 12)), getClassGuid());
                        return true;
                    }
                    try {
                        b41.b0(this).i(pf6.M0(2131743306, null)).j();
                        ((ClipboardManager) org.telegram.messenger.a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", "@" + K));
                        return true;
                    } catch (Exception e) {
                        ve4.g(e, true);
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
                            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getCollectibleInfo3, new ts8(this, str5, X12, b4)), getClassGuid());
                            return true;
                        }
                        cy5 K2 = cy5.K(this, view3);
                        K2.Z(this.a.Z0(view3, false));
                        K2.w = false;
                        if (i == this.H3) {
                            TLRPC.UserFull userFull3 = this.w2;
                            if (userFull3 != null && userFull3.phone_calls_available) {
                                K2.b(R.drawable.msg_calls, pf6.M0(2131752573, null), new nu8(this, X12, b3), false);
                                if (this.w2.video_calls_available) {
                                    K2.b(R.drawable.msg_videocall, pf6.M0(2131743249, null), new nu8(this, X12, b2), false);
                                }
                            }
                            if (!this.g5) {
                                K2.b(R.drawable.msg_calls_regular, pf6.M0(2131752607, null), new nu8(this, X12, b4), false);
                            }
                        }
                        K2.b(R.drawable.msg_copy, pf6.M0(2131751724, null), new nu8(this, X12, (byte) 4), false);
                        if (this.g5) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ol.T2(pf6.M0(2131754235, null)));
                            int indexOf = TextUtils.indexOf((CharSequence) spannableStringBuilder, '*');
                            int lastIndexOf = TextUtils.lastIndexOf(spannableStringBuilder, '*');
                            if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
                                spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                                spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                                int i2 = lastIndexOf - 1;
                                spannableStringBuilder.setSpan(new zdc(ol.o()), indexOf, i2, 33);
                                spannableStringBuilder.setSpan(new ar4(xtb.I6, this.A0), indexOf, i2, 33);
                            }
                            K2.k();
                            byte b5 = 13;
                            K2.p(13, ol.M(200.0f), spannableStringBuilder);
                            if (K2.C() instanceof TextView) {
                                TextView textView = (TextView) K2.C();
                                int i3 = xtb.I5;
                                vub.R(textView, xtb.Y(xtb.v0(i3, this.A0), 0, 6), null, vub.M(i3), this.A0);
                                textView.setOnClickListener(new v10(b5));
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
                            boolean r = zg7.s1(this.currentAccount).j4.r();
                            boolean[] zArr = {i == this.X2 || i == this.L3 || i == this.K3};
                            String B0 = p9c.B0();
                            du duVar = new du(this, view3, str6, i, zArr, strArr, B0);
                            if (zArr[0]) {
                                kye.b(str6, new ox1(this, strArr, zArr, B0, r, duVar), new i48((Object) duVar, (byte) 17), false);
                                return true;
                            }
                            duVar.run();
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
                            r7.c(false, false, c0Var, R.drawable.msg_copy, pf6.M0(2131751724, null), false, this.A0).setOnClickListener(new qf((org.telegram.ui.ActionBar.e) this, (Object) atomicReference, (Serializable) str7, i, (byte) 6));
                            m8 m8Var = new m8(c0Var, -2, -2);
                            m8Var.e = true;
                            m8Var.c = (short) 220;
                            m8Var.setOutsideTouchable(true);
                            m8Var.setClippingEnabled(true);
                            m8Var.setAnimationStyle(R.style.PopupContextAnimation);
                            m8Var.setFocusable(true);
                            c0Var.measure(View.MeasureSpec.makeMeasureSpec(ol.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ol.M(1000.0f), TLObject.FLAG_31));
                            m8Var.setInputMethodMode(2);
                            m8Var.getContentView().setFocusableInTouchMode(true);
                            atomicReference.set(m8Var);
                            f3 = f;
                            f4 = f2;
                            while (view3 != null) {
                                f3 += view3.getX();
                                f4 += view3.getY();
                                view3 = (View) view3.getParent();
                            }
                            if (ol.P1()) {
                                f3 += view2.getX() + view2.getPaddingLeft();
                                f4 += view2.getY() + view2.getPaddingTop();
                            }
                            m8Var.showAtLocation(getFragmentView(), 0, (int) (f3 - (c0Var.getMeasuredWidth() / 2.0f)), (int) f4);
                            m8Var.b();
                            return true;
                        }
                    }
                    return true;
                }
                TL_account.TL_businessWorkHours tL_businessWorkHours = userFull2.business_work_hours;
                if (tL_businessWorkHours != null) {
                    str2 = ty7.k0(this.currentAccount, userFull2.user, tL_businessWorkHours);
                    String str72 = str2;
                    AtomicReference atomicReference2 = new AtomicReference();
                    c0 c0Var2 = new c0(R.drawable.popup_fixed_alert, 0, this.A0, getParentActivity());
                    c0Var2.U = new Path();
                    c0Var2.setFitItems(true);
                    r7.c(false, false, c0Var2, R.drawable.msg_copy, pf6.M0(2131751724, null), false, this.A0).setOnClickListener(new qf((org.telegram.ui.ActionBar.e) this, (Object) atomicReference2, (Serializable) str72, i, (byte) 6));
                    m8 m8Var2 = new m8(c0Var2, -2, -2);
                    m8Var2.e = true;
                    m8Var2.c = (short) 220;
                    m8Var2.setOutsideTouchable(true);
                    m8Var2.setClippingEnabled(true);
                    m8Var2.setAnimationStyle(R.style.PopupContextAnimation);
                    m8Var2.setFocusable(true);
                    c0Var2.measure(View.MeasureSpec.makeMeasureSpec(ol.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ol.M(1000.0f), TLObject.FLAG_31));
                    m8Var2.setInputMethodMode(2);
                    m8Var2.getContentView().setFocusableInTouchMode(true);
                    atomicReference2.set(m8Var2);
                    f3 = f;
                    f4 = f2;
                    while (view3 != null && view3 != getFragmentView()) {
                        f3 += view3.getX();
                        f4 += view3.getY();
                        view3 = (View) view3.getParent();
                    }
                    if (ol.P1() && (view2 = this.parentLayout.getView()) != null) {
                        f3 += view2.getX() + view2.getPaddingLeft();
                        f4 += view2.getY() + view2.getPaddingTop();
                    }
                    m8Var2.showAtLocation(getFragmentView(), 0, (int) (f3 - (c0Var2.getMeasuredWidth() / 2.0f)), (int) f4);
                    m8Var2.b();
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
        qz8 qz8Var = this.w0;
        if (qz8Var != null) {
            qz8Var.setActive(!z);
        }
        this.actionBar.F(z);
        this.Y.setVisibility(i);
        uv8 uv8Var = this.v0;
        if (uv8Var != null) {
            uv8Var.setVisibility(i);
        }
        this.f.setVisibility(i);
        this.r.setVisibility(i);
        ira iraVar = this.T0;
        if (iraVar != null) {
            iraVar.setAlpha(1.0f);
            this.T0.setVisibility(i);
        }
        this.U0.setVisibility(i);
        this.f0.setAlpha(1.0f);
        this.Y.setAlpha(1.0f);
        uv8 uv8Var2 = this.v0;
        if (uv8Var2 != null) {
            uv8Var2.setAlpha(1.0f);
        }
        qz8 qz8Var2 = this.w0;
        if (qz8Var2 != null) {
            qz8Var2.setAlpha(1.0f);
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

    @Override // sr5
    public final ii8 getCloseIntoObject() {
        return null;
    }

    @Override // sr5
    public final String getInitialSearchString() {
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final stb getResourceProvider() {
        return this.A0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        if (this.A0 != null) {
            return null;
        }
        r10 r10Var = new r10(this, (byte) 15);
        ArrayList arrayList = new ArrayList();
        qw8 qw8Var = this.O;
        if (qw8Var != null) {
            arrayList.addAll(qw8Var.getThemeDescriptions());
        }
        arrayList.add(new xub(this.d1, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.a7));
        arrayList.add(new xub(this.f0, 0, (Class[]) null, (Paint) null, new Drawable[]{this.q0}, (wub) null, xtb.d8));
        arrayList.add(new xub(this.s, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.ni));
        arrayList.add(new xub(this.s, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.oi));
        arrayList.add(new xub(this.s, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.pi));
        arrayList.add(new xub(this.a, 262144, new Class[]{qqb.class}, new String[]{"textView"}, (Drawable[]) null, (wub) null, xtb.x6));
        arrayList.add(new xub(this.a, 262144, new Class[]{qqb.class}, new String[]{"textView"}, (Drawable[]) null, (wub) null, xtb.p7));
        arrayList.add(new xub(this.a, 262144, new Class[]{qqb.class}, new String[]{"textView"}, (Drawable[]) null, (wub) null, xtb.o6));
        arrayList.add(new xub(this.a, 262144, new Class[]{qqb.class}, new String[]{"textView"}, (Drawable[]) null, (wub) null, xtb.u6));
        arrayList.add(new xub(this.a, 262144, new Class[]{qqb.class}, new String[]{"imageView"}, (Drawable[]) null, (wub) null, xtb.v6));
        arrayList.add(new xub(this.a, 0, new Class[]{tha.class}, new String[]{"detailTextView"}, (Drawable[]) null, (wub) null, xtb.z6));
        int i = xtb.Ji;
        arrayList.add(new xub(this.a, 0, new Class[]{tha.class}, new String[]{"yesButton"}, (Drawable[]) null, (wub) null, i));
        int i2 = xtb.Fi;
        arrayList.add(new xub(this.a, 131072, new Class[]{tha.class}, new String[]{"yesButton"}, (Drawable[]) null, (wub) null, i2));
        int i3 = xtb.Hi;
        arrayList.add(new xub(this.a, 196608, new Class[]{tha.class}, new String[]{"yesButton"}, (Drawable[]) null, (wub) null, i3));
        arrayList.add(new xub(this.a, 0, new Class[]{tha.class}, new String[]{"noButton"}, (Drawable[]) null, (wub) null, i));
        arrayList.add(new xub(this.a, 131072, new Class[]{tha.class}, new String[]{"noButton"}, (Drawable[]) null, (wub) null, i2));
        arrayList.add(new xub(this.a, 196608, new Class[]{tha.class}, new String[]{"noButton"}, (Drawable[]) null, (wub) null, i3));
        arrayList.add(new xub(this.a, 0, new Class[]{qt7.class}, new String[]{"checkBox"}, (Drawable[]) null, (wub) null, xtb.M6));
        arrayList.add(new xub(this.a, 0, new Class[]{qt7.class}, new String[]{"checkBox"}, (Drawable[]) null, (wub) null, xtb.N6));
        arrayList.add(new xub(this.a, 0, new Class[]{vgc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, r10Var, xtb.n6));
        boolean z = this.X5;
        ot1 ot1Var = this.f;
        Drawable drawable = this.I;
        if (z) {
            arrayList.add(new xub(ot1Var, 0, (Class[]) null, (Paint) null, new Drawable[]{drawable}, (wub) null, xtb.Fj));
            arrayList.add(new xub(this.f, 0, (Class[]) null, (Paint) null, new Drawable[]{this.y}, (wub) null, xtb.d6));
            return arrayList;
        }
        arrayList.add(new xub(ot1Var, 0, (Class[]) null, (Paint) null, new Drawable[]{drawable}, (wub) null, xtb.ri));
        arrayList.add(new xub(this.f, 0, (Class[]) null, (Paint) null, new Drawable[]{this.y}, (wub) null, xtb.qi));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getThemedColor(int i) {
        return xtb.v0(i, this.A0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Drawable getThemedDrawable(String str) {
        stb stbVar = this.A0;
        Drawable drawable = stbVar != null ? stbVar.getDrawable(str) : null;
        return drawable != null ? drawable : super.getThemedDrawable(str);
    }

    public final float h2(float f) {
        this.E6 = f;
        byte b = this.J1;
        return jg4.A(1.0f, Utilities.l(b == 2 ? 1.0f : (this.T1 >= 1.0f || b == 0) ? this.l2 : 0.0f), this.T != null ? this.T.getVisibilityFactor() * ol.M(3.0f) : 0.0f, f);
    }

    public final void h3() {
        ValueAnimator valueAnimator;
        if (!this.q2 || (valueAnimator = this.k2) == null || !valueAnimator.isRunning()) {
            i3(D1(), org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? ol.m : 0));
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
        mutate.setColorFilter(xtb.v0(xtb.qi, this.A0), PorterDuff.Mode.MULTIPLY);
        d63 d63Var2 = new d63(this.E, getParentActivity().getDrawable(R.drawable.msg_premium_prolfilestar).mutate());
        this.K = d63Var2;
        return d63Var2;
    }

    public final void i3(float f, float f2) {
        float max = Math.max(0.0f, Math.min(1.0f, (this.Q1 - d2()) / ((this.a.getMeasuredWidth() - f2) - e2())));
        float O = ((ol.O(8.0f) + (ol.M(42.0f) * ((this.Q1 >= ((float) d2()) || max >= 0.33f) ? ol.S1(2.2857144f, 3.2857144f, Math.min(1.0f, max * 3.0f)) : z00.z(f, 72.0f, 24.0f, 42.0f)))) * f) + ((float) Math.floor(this.actionBar.getTranslationY() + (dn9.v(f, 1.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f, this.actionBar.getOccupyStatusBar() ? ol.m : 0) - (ol.p * 21.0f))));
        this.f2 = (ol.M(7.0f) * f) + ol.M(1.3f) + O;
        this.h2 = (((float) Math.floor(ol.p * 11.0f)) * f) + O + ol.M(24.0f);
    }

    public final void i4(boolean z) {
        org.telegram.ui.ActionBar.a aVar;
        if ((this.v0 == null && this.w0 == null) || (aVar = this.actionBar) == null || this.simpleActionBar == null) {
            return;
        }
        float f = aVar.getOccupyStatusBar() ? ol.m : 0.0f;
        int M = ol.M(7.0f);
        float right = this.simpleActionBar.getBackButton().getRight() + M;
        float menuPillLeft = this.simpleActionBar.getMenuPillLeft() - M;
        uv8 uv8Var = this.v0;
        if (uv8Var != null) {
            float z2 = cq1.z(this.actionBar.getHeight(), f, 2.0f, f);
            boolean z3 = Math.abs(right - uv8Var.g0) > 0.1f || Math.abs(menuPillLeft - uv8Var.h0) > 0.1f || Math.abs(z2 - uv8Var.i0) > 0.1f;
            uv8Var.g0 = right;
            uv8Var.h0 = menuPillLeft;
            if (z) {
                uv8Var.n0.e(true, menuPillLeft);
            }
            uv8Var.i0 = z2;
            if (z3) {
                uv8Var.invalidate();
            }
        }
        qz8 qz8Var = this.w0;
        if (qz8Var != null) {
            float z4 = cq1.z(this.actionBar.getHeight(), f, 2.0f, f);
            int e2 = e2();
            boolean z5 = Math.abs(right - qz8Var.r) > 0.1f || Math.abs(menuPillLeft - qz8Var.s) > 0.1f || Math.abs(z4 - qz8Var.w) > 0.1f;
            qz8Var.r = right;
            qz8Var.s = menuPillLeft;
            if (z) {
                qz8Var.E.e(true, menuPillLeft);
            }
            qz8Var.w = z4;
            qz8Var.y = e2 + z4;
            if (z5) {
                qz8Var.invalidate();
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
        if (aVar != null && aVar.B()) {
            v0 = xtb.v0(xtb.w8, this.A0);
        } else if (this.X5 || this.G5 > 0.5f) {
            v0 = xtb.v0(xtb.d6, this.A0);
        } else {
            pg7 pg7Var = this.n6;
            v0 = pg7Var != null ? pg7Var.d(xtb.I.o()) : xtb.v0(xtb.s8, this.A0);
        }
        return lo2.h(v0) > 0.699999988079071d;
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
        qw8 qw8Var;
        sv8 sv8Var = this.o0;
        Rect rect = this.M2;
        if (sv8Var != null && sv8Var.getVisibility() == 0 && this.o0.getRealCount() > 1) {
            this.o0.getHitRect(rect);
            if (motionEvent != null) {
            }
        }
        if (this.N4 != -1 && (qw8Var = this.O) != null) {
            if (qw8Var.u0()) {
                this.O.getHitRect(rect);
                if (motionEvent == null || rect.contains((int) motionEvent.getX(), ((int) motionEvent.getY()) - this.actionBar.getMeasuredHeight())) {
                    qw8 qw8Var2 = this.O;
                    return qw8Var2.getSelectedTab() == qw8Var2.L0.getFirstTabId();
                }
            }
            return false;
        }
        return true;
    }

    @Override // en6
    public final b35 j() {
        return getBaseSimpleGlass().e();
    }

    public final float j2(int i) {
        View subtitleTextView;
        ura uraVar;
        l02 l02Var = this.m5;
        if (l02Var == null || (l02Var instanceof bw1) || l02Var.q() == null) {
            return 1.0f;
        }
        t92 q = this.m5.q();
        if (i == 0) {
            subtitleTextView = q.getTitleTextView();
            uraVar = this.f;
        } else {
            subtitleTextView = q.getSubtitleTextView();
            uraVar = this.r;
        }
        float textSize = uraVar.getPaint().getTextSize();
        if (!(subtitleTextView instanceof ura) || textSize <= 0.0f) {
            return 1.0f;
        }
        return ((ura) subtitleTextView).getPaint().getTextSize() / textSize;
    }

    public final void j3() {
        iv8 iv8Var = this.a;
        if (iv8Var == null || this.c == null || iv8Var.getChildCount() <= 0 || this.t6) {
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
            yv8 yv8Var = this.U;
            if (yv8Var != null && (yv8Var.getForeground() instanceof ColorDrawable)) {
                ((ColorDrawable) this.U.getForeground()).setColor(lo2.o(xtb.v0(xtb.d6, this.A0), 100));
            }
            float f = this.W5;
            Drawable drawable = this.E;
            int[] iArr = this.Y6;
            if (drawable != null) {
                int S0 = ol.S0(f, 1.0f, xtb.v0(xtb.qi, this.A0), xtb.v0(xtb.Fj, this.A0));
                int i = iArr[6];
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                if (S0 != i) {
                    drawable.setColorFilter(new PorterDuffColorFilter(S0, mode));
                }
                iArr[6] = S0;
            }
            Drawable drawable2 = this.U6;
            if (drawable2 != null) {
                int v0 = xtb.v0(xtb.V6, this.A0);
                int i2 = iArr[3];
                PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
                if (v0 != i2) {
                    drawable2.setColorFilter(new PorterDuffColorFilter(v0, mode2));
                }
                iArr[3] = v0;
            }
            Drawable drawable3 = this.V6;
            if (drawable3 != null) {
                int v02 = xtb.v0(xtb.v8, this.A0);
                int i3 = iArr[4];
                PorterDuff.Mode mode3 = PorterDuff.Mode.MULTIPLY;
                if (v02 != i3) {
                    drawable3.setColorFilter(new PorterDuffColorFilter(v02, mode3));
                }
                iArr[4] = v02;
            }
            Drawable drawable4 = this.W6;
            if (drawable4 != null) {
                int v03 = xtb.v0(xtb.F8, this.A0);
                int i4 = iArr[5];
                PorterDuff.Mode mode4 = PorterDuff.Mode.SRC_IN;
                if (v03 != i4) {
                    drawable4.setColorFilter(new PorterDuffColorFilter(v03, mode4));
                }
                iArr[5] = v03;
            }
            mo2 mo2Var = this.X6;
            if (mo2Var != null) {
                mo2Var.y = xtb.v0(xtb.nk, this.A0);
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
            ve4.g(e, true);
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
                View C = (rl3Var == null || rl3Var.getFragmentView() == null) ? this.m5.C() : this.l5.getFragmentView();
                RectF rectF = this.l6;
                if (zoc.c(view2, C, rectF)) {
                    float f2 = rectF.left;
                    if (zoc.c((View) view.getParent(), this.fragmentView, rectF)) {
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
            x86 x86Var = new x86(getParentActivity(), 2, 0.6f);
            x86Var.a = this.N4;
            x86Var.p = -this.a.getPaddingTop();
            this.c.v0(x86Var);
        }
    }

    public final void k4() {
        TLRPC.UserFull userFull;
        if (this.Y0 == null) {
            return;
        }
        ol.U3(this.Y0, this.E2 == null && (((userFull = this.w2) != null && userFull.ttl_period > 0) || (this.v2 != null && ne2.y(13, this.F2) && this.v2.ttl_period > 0)), 0.8f, true, this.r5);
    }

    public final float l2() {
        if (this.T == null) {
            return 0.0f;
        }
        return this.T.getVisibilityFactor() * ol.M(22.0f);
    }

    public final ValueAnimator l3(final boolean z) {
        if (z) {
            ol.W2(getParentActivity(), this.classGuid);
            ol.h3(getParentActivity(), this.classGuid);
        }
        ValueAnimator valueAnimator = this.W1;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.W1.cancel();
        }
        qz8 qz8Var = this.w0;
        if (qz8Var != null) {
            qz8Var.setActive(!z);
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
        ira iraVar = this.T0;
        if (iraVar != null) {
            iraVar.setVisibility(i);
        }
        this.U0.setVisibility(i);
        this.U0.getSearchContainer().setVisibility(this.V1 <= 0.5f ? 0 : 8);
        this.b.setEmptyView(this.P);
        this.Y.setClickable(false);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: hv8
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                RectF rectF = ProfileActivity.Z6;
                ProfileActivity.this.I2(ofFloat, f, z);
            }
        });
        ofFloat.addListener(new hw8(this, z, b));
        if (!z) {
            this.Y4 = true;
            j3();
            ol.V2(getParentActivity(), this.classGuid);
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
        o79 o79Var = this.s;
        if (o79Var == null || o79Var.getVisibility() == 8) {
            z2 = false;
        } else {
            this.s.setTranslationY((((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? ol.m : 0)) + this.Q1) + this.U1) - ol.M(29.5f));
            z2 = D1 > 0.2f && !this.X1 && !this.s1 && (this.r0 == null || this.P2 == -1);
            if (z2 && this.f1 != 0) {
                z2 = (!ne2.T(this.F2) || this.F2.megagroup || (chatFull = this.v2) == null || chatFull.linked_chat_id == 0 || (this.E3 == -1 && this.F3 == -1)) ? false : true;
            }
            if (!this.G1) {
                if (z2 != (this.s.getTag() == null)) {
                    o79 o79Var2 = this.s;
                    if (z2) {
                        o79Var2.setTag(null);
                    } else {
                        o79Var2.setTag(0);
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
                            this.w.playTogether(ObjectAnimator.ofFloat(this.s, (Property<o79, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.s, (Property<o79, Float>) View.SCALE_Y, 1.0f), ObjectAnimator.ofFloat(this.s, (Property<o79, Float>) View.ALPHA, 1.0f));
                        } else {
                            animatorSet2.setInterpolator(new AccelerateInterpolator());
                            this.w.playTogether(ObjectAnimator.ofFloat(this.s, (Property<o79, Float>) View.SCALE_X, 0.2f), ObjectAnimator.ofFloat(this.s, (Property<o79, Float>) View.SCALE_Y, 0.2f), ObjectAnimator.ofFloat(this.s, (Property<o79, Float>) View.ALPHA, 0.0f));
                        }
                        this.w.setDuration(150L);
                        this.w.addListener(new vv8(this, b));
                        this.w.start();
                    } else {
                        this.s.setScaleX(z2 ? 1.0f : 0.2f);
                        this.s.setScaleY(z2 ? 1.0f : 0.2f);
                        this.s.setAlpha(z2 ? 1.0f : 0.0f);
                    }
                }
            }
        }
        uv8 uv8Var = this.v0;
        if (uv8Var != null) {
            float measuredWidth = this.Z.getMeasuredWidth() - ol.M(40.0f);
            int i = this.actionBar.getOccupyStatusBar() ? ol.m : 0;
            uv8Var.j0 = measuredWidth;
            uv8Var.l0 = z2;
            uv8Var.k0 = (org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + i;
            uv8Var.invalidate();
        }
        qz8 qz8Var = this.w0;
        if (qz8Var != null) {
            qz8Var.setExpandCoords(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? ol.m : 0) + this.Q1 + this.U1);
        }
    }

    public final int m2() {
        if (this.q1) {
            return 0;
        }
        if (this.f1 == 0 || !ne2.c0(getMessagesController().M0(Long.valueOf(this.f1)))) {
            return ol.M(50.0f);
        }
        return ol.M(N2() ? 24.0f : 38.0f);
    }

    public final void m4() {
        rla rlaVar;
        qma qmaVar;
        na6 na6Var;
        int v0;
        this.o6.clear();
        sx8 sx8Var = this.d1;
        if (sx8Var != null) {
            sx8Var.a(this.n6, true);
        }
        tv8 tv8Var = this.r;
        if (tv8Var != null) {
            this.r.setTextColor(lo2.f(this.l2, A1(tv8Var.getTag() instanceof Integer ? xtb.v0(((Integer) this.r.getTag()).intValue(), this.A0) : xtb.v0(xtb.B8, this.A0), Boolean.valueOf(this.K0[0])), -1275068417));
        }
        qx8 qx8Var = this.F6;
        if (qx8Var != null) {
            qx8Var.a(lo2.f(this.l2, xtb.p1(0.5f, xtb.a(0.18f, -0.1f, this.c1)), 603979775));
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.L(lo2.f(this.W5, this.n6 != null ? -1 : xtb.v0(xtb.v8, this.A0), xtb.v0(xtb.y8, this.A0)), false);
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            pg7 pg7Var = this.n6;
            aVar2.K(lo2.f(this.W5, pg7Var != null ? 1090519039 : pg7Var != null ? 553648127 : xtb.v0(xtb.f8, this.A0), xtb.v0(xtb.z8, this.A0)), false);
        }
        if (this.y != null) {
            pg7 pg7Var2 = this.n6;
            if (pg7Var2 != null) {
                int g = pg7Var2.g();
                boolean o = this.n6.o(xtb.I.o());
                pg7 pg7Var3 = this.n6;
                v0 = xtb.a(0.1f, xtb.I.o() ? -0.1f : -0.08f, lo2.f(0.4f, g, o ? pg7Var3.k() : pg7Var3.i()));
            } else {
                v0 = xtb.v0(xtb.qi, this.A0);
            }
            this.y.setColorFilter(ol.S0(this.W5, 1.0f, v0, xtb.v0(xtb.Fj, this.A0)), PorterDuff.Mode.MULTIPLY);
        }
        if (this.I != null) {
            this.I.setColorFilter(ol.S0(this.W5, 1.0f, this.n6 != null ? -1 : xtb.v0(xtb.ri, this.A0), xtb.v0(xtb.d6, this.A0)), PorterDuff.Mode.MULTIPLY);
        }
        ot1 ot1Var = this.f;
        if (ot1Var != null) {
            ot1Var.setTextColor(lo2.f(this.l2, lo2.f(this.W5, this.n6 != null ? -1 : xtb.v0(xtb.mi, this.A0), xtb.v0(xtb.Fj, this.A0)), -1));
        }
        x70 x70Var = this.a1;
        if (x70Var != null && (na6Var = (na6) x70Var.e) != null) {
            na6Var.invalidate();
        }
        Drawable drawable = this.x;
        if (drawable != null) {
            drawable.setColorFilter(this.n6 == null ? lo2.f(this.T1, xtb.v0(xtb.gd, this.A0), -1) : -1, PorterDuff.Mode.MULTIPLY);
        }
        d09 d09Var = this.c0;
        if (d09Var != null) {
            d09Var.setColor(this.n6);
        }
        ol.e0(this.a, new qu8(this, (byte) 2));
        qw8 qw8Var = this.O;
        if (qw8Var != null && (qmaVar = qw8Var.L0) != null) {
            qmaVar.updateColors();
        }
        qw8 qw8Var2 = this.O;
        if (qw8Var2 != null && (rlaVar = qw8Var2.b0) != null) {
            rlaVar.m();
        }
        n4();
        M3();
        uv8 uv8Var = this.v0;
        if (uv8Var != null) {
            uv8Var.f(true, true);
        }
        qz8 qz8Var = this.w0;
        if (qz8Var != null) {
            qz8Var.a();
        }
    }

    public final d63 n2() {
        d63 d63Var = this.J;
        if (d63Var != null) {
            return d63Var;
        }
        this.y = xtb.Q1.getConstantState().newDrawable().mutate();
        this.I = xtb.R1.getConstantState().newDrawable().mutate();
        pg7 pg7Var = this.n6;
        if (pg7Var != null) {
            boolean o = pg7Var.o(xtb.I.o());
            pg7 pg7Var2 = this.n6;
            int a = xtb.a(0.1f, xtb.I.o() ? -0.1f : -0.08f, o ? pg7Var2.k() : pg7Var2.i());
            Drawable drawable = this.y;
            int S0 = ol.S0(this.W5, 1.0f, a, xtb.v0(xtb.Fj, this.A0));
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            drawable.setColorFilter(S0, mode);
            this.I.setColorFilter(ol.S0(this.W5, 1.0f, -1, xtb.v0(xtb.d6, this.A0)), mode);
        }
        d63 d63Var2 = new d63(new po2(this.y, this.I), getParentActivity().getDrawable(R.drawable.verified_profile));
        this.J = d63Var2;
        return d63Var2;
    }

    public final void n3() {
        ku8 ku8Var = this.a0;
        if (ku8Var != null) {
            if (this.s1) {
                ku8Var.F = (byte) 6;
                return;
            }
            if (this.q1) {
                ku8Var.F = (byte) 5;
                return;
            }
            if (this.s2) {
                ku8Var.F = (byte) 2;
                return;
            }
            if (this.e1 != 0) {
                ku8Var.F = (byte) 0;
                return;
            }
            if (this.f1 != 0) {
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.f1));
                if (!ne2.T(M0)) {
                    this.a0.F = (byte) 3;
                    return;
                }
                boolean n0 = ne2.n0(M0);
                ku8 ku8Var2 = this.a0;
                if (n0) {
                    ku8Var2.F = (byte) 3;
                } else if (ne2.c0(M0)) {
                    ku8Var2.F = (byte) 4;
                } else {
                    ku8Var2.F = (byte) 1;
                }
            }
        }
    }

    public final void n4() {
        if (this.s != null) {
            try {
                int v0 = xtb.v0(xtb.oi, this.A0);
                int v02 = xtb.v0(xtb.pi, this.A0);
                int v03 = xtb.v0(xtb.ni, this.A0);
                if (this.n6 != null && xtb.c1(v0)) {
                    v0 = xtb.a(0.05f, -0.04f, this.n6.c(false));
                    pg7 pg7Var = this.n6;
                    if (pg7Var != null) {
                        int d = pg7Var.d(xtb.I.o());
                        v02 = xtb.C(xtb.I.o(), xtb.v0(xtb.v6, this.A0), d, v02, d);
                    }
                    v03 = -1;
                }
                o79 o79Var = this.v6;
                o79 o79Var2 = this.s;
                int[] iArr = this.w6;
                if (o79Var == o79Var2 && iArr[0] == v0 && iArr[1] == v02 && iArr[2] == v03) {
                    return;
                }
                this.v6 = o79Var2;
                iArr[0] = v0;
                iArr[1] = v02;
                iArr[2] = v03;
                Drawable mutate = this.fragmentView.getContext().getResources().getDrawable(R.drawable.floating_shadow_profile).mutate();
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                mutate.setColorFilter(new PorterDuffColorFilter(-16777216, mode));
                po2 po2Var = new po2(mutate, xtb.h0(ol.M(56.0f), v0, v02), 0, 0);
                int M = ol.M(56.0f);
                int M2 = ol.M(56.0f);
                po2Var.e = M;
                po2Var.f = M2;
                this.s.setBackground(po2Var);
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
        qx8 qx8Var;
        int i;
        int f2;
        qz8 qz8Var;
        sx8 sx8Var;
        if (this.actionBar != null) {
            this.glassEngine.g();
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? ol.m : 0);
            this.m2 = f;
            float T1 = ol.T1(f, this.n2);
            this.l2 = T1;
            I1();
            this.Y.setScaleX(this.c2);
            this.Y.setScaleY(this.c2);
            this.Y.setTranslationY(ol.S1((float) Math.ceil(this.b2), 0.0f, T1));
            this.f0.setRoundRadiusForExpand((int) ol.S1(m2(), 0.0f, T1));
            rv8 rv8Var = this.f0;
            float f3 = this.c2;
            boolean z2 = this.q2;
            rv8Var.I = T1;
            rv8Var.J = f3;
            rv8Var.H = z2;
            uv8 uv8Var = this.v0;
            if (uv8Var != null) {
                uv8Var.setExpandProgress(T1);
            }
            qz8 qz8Var2 = this.w0;
            if (qz8Var2 != null) {
                qz8Var2.setExpandProgress(T1);
            }
            c1b c1bVar = this.T;
            if (c1bVar != null) {
                c1bVar.setParentExpanded(T1);
            }
            ku8 ku8Var = this.a0;
            if (ku8Var != null) {
                ku8Var.setParentExpanded(T1);
            }
            q3(T1);
            d09 d09Var = this.c0;
            if (d09Var != null) {
                d09Var.setParentExpanded(T1);
            }
            ira iraVar = this.U0;
            if (iraVar != null) {
                float f4 = 1.0f - T1;
                iraVar.setAlpha(f4);
                this.U0.setScaleY(f4);
                this.U0.setVisibility(0);
                ira iraVar2 = this.U0;
                iraVar2.setClickable(iraVar2.getAlpha() > 0.5f);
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
            iz9 iz9Var = this.L;
            if (iz9Var != null) {
                iz9Var.b(lo2.f(T1, xtb.v0(xtb.h8, this.A0), -1275068417));
            }
            Drawable drawable = this.x;
            if (drawable != null) {
                drawable.setColorFilter(this.n6 != null ? -1 : lo2.f(T1, xtb.v0(xtb.gd, this.A0), -1), PorterDuff.Mode.MULTIPLY);
            }
            d63 d63Var = this.J;
            if (d63Var != null) {
                d63Var.a(T1);
            }
            d63 d63Var2 = this.K;
            if (d63Var2 != null) {
                d63Var2.a(T1);
            }
            N3(T1);
            float f5 = this.e2;
            float f6 = this.g2;
            float O = ol.O(8.0f);
            float O2 = ol.O(this.q2 ? 8.0f : -24.0f);
            float O3 = ol.O(18.0f) - ((FrameLayout.LayoutParams) this.f.getLayoutParams()).leftMargin;
            float f7 = currentActionBarHeight;
            float X1 = (((this.Q1 + f7) - X1()) - ol.O(30.0f)) - this.f.getBottom();
            float z3 = cq1.z(O3, f5, 2.0f, O + f5);
            float f8 = this.f2;
            float f9 = 1.0f - T1;
            float f10 = f9 * f9;
            float f11 = f9 * 2.0f * T1;
            float f12 = (z3 * f11) + (f5 * f10);
            float f13 = T1 * T1;
            float f14 = (O3 * f13) + f12;
            float z4 = (X1 * f13) + (cq1.z(X1, f8, 2.0f, O2 + f8) * f11) + (f8 * f10);
            float O4 = ol.O(16.0f) - ((FrameLayout.LayoutParams) this.r.getLayoutParams()).leftMargin;
            float X12 = (((this.Q1 + f7) - X1()) - ol.O(10.0f)) - this.r.getBottom();
            float z5 = cq1.z(O4, f6, 2.0f, O + f6);
            float f15 = this.h2;
            float f16 = (O4 * f13) + (z5 * f11) + (f6 * f10);
            float z6 = (f13 * X12) + (f11 * cq1.z(X12, f15, 2.0f, O2 + f15)) + (f10 * f15);
            float floor = ((float) Math.floor(this.actionBar.getTranslationY() + (((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + (this.actionBar.getOccupyStatusBar() ? ol.m : 0)) - (ol.p * 21.0f)))) + ol.M(1.3f);
            float O5 = ol.O(22.7f) + floor;
            this.f.setTranslationX(f14);
            this.f.setTranslationY(Math.max(floor, z4));
            this.r.setTranslationX(g2(f16, Math.min(1.0f, D1) * this.C6));
            this.r.setTranslationY(h2(Math.max(O5, z6)));
            H3();
            a4();
            Object tag = this.r.getTag();
            if (tag instanceof Integer) {
                Integer num = (Integer) tag;
                v0 = xtb.v0(num.intValue(), this.A0);
                if (num.intValue() == xtb.si) {
                    z = true;
                    this.r.setTextColor(lo2.f(T1, A1(v0, Boolean.valueOf(z)), -1275068417));
                    if (this.Q1 > e2()) {
                        this.f.setPivotY(ol.V1(T1, 0, r4.getMeasuredHeight()));
                        float f17 = (0.12f * D1) + 1.0f;
                        this.f.setScaleX(ol.S1(f17, 1.38f, T1));
                        this.f.setScaleY(ol.S1(f17, 1.38f, T1));
                    }
                    P2(0, Math.min(1.0f, D1), true);
                    qx8Var = this.F6;
                    if (qx8Var != null) {
                        qx8Var.a(lo2.f(this.l2, xtb.p1(0.5f, xtb.a(0.18f, -0.1f, this.c1)), 603979775));
                    }
                    ot1 ot1Var = this.f;
                    if (this.n6 == null) {
                        f2 = -1;
                        i = -1;
                    } else {
                        i = -1;
                        f2 = lo2.f(this.l2, xtb.v0(xtb.mi, this.A0), -1);
                    }
                    ot1Var.setTextColor(f2);
                    this.actionBar.L(this.n6 == null ? i : lo2.f(T1, xtb.v0(xtb.v8, this.A0), i), false);
                    this.actionBar.setMenuOffsetSuppressed(true);
                    this.f0.setForegroundAlpha(T1);
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Y.getLayoutParams();
                    layoutParams.width = (int) ol.S1(ol.O(100.0f), this.a.getMeasuredWidth() / this.c2, T1);
                    layoutParams.height = (int) ol.S1(ol.O(100.0f), (this.Q1 + f7) / this.c2, T1);
                    W1();
                    this.Y.requestLayout();
                    qz8Var = this.w0;
                    if (qz8Var != null) {
                        qz8Var.setExpandProgress(T1);
                    }
                    K3();
                    sx8Var = this.d1;
                    if (sx8Var == null && sx8Var.L) {
                        sx8Var.invalidate();
                        return;
                    }
                }
            } else {
                v0 = xtb.v0(xtb.B8, this.A0);
            }
            z = false;
            this.r.setTextColor(lo2.f(T1, A1(v0, Boolean.valueOf(z)), -1275068417));
            if (this.Q1 > e2()) {
            }
            P2(0, Math.min(1.0f, D1), true);
            qx8Var = this.F6;
            if (qx8Var != null) {
            }
            ot1 ot1Var2 = this.f;
            if (this.n6 == null) {
            }
            ot1Var2.setTextColor(f2);
            this.actionBar.L(this.n6 == null ? i : lo2.f(T1, xtb.v0(xtb.v8, this.A0), i), false);
            this.actionBar.setMenuOffsetSuppressed(true);
            this.f0.setForegroundAlpha(T1);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.Y.getLayoutParams();
            layoutParams2.width = (int) ol.S1(ol.O(100.0f), this.a.getMeasuredWidth() / this.c2, T1);
            layoutParams2.height = (int) ol.S1(ol.O(100.0f), (this.Q1 + f7) / this.c2, T1);
            W1();
            this.Y.requestLayout();
            qz8Var = this.w0;
            if (qz8Var != null) {
            }
            K3();
            sx8Var = this.d1;
            if (sx8Var == null) {
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        tr5 tr5Var = this.r0;
        if (tr5Var != null) {
            tr5Var.h(i, i2, intent);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        qma qmaVar;
        if (super.onBackPressed(z)) {
            qw8 qw8Var = this.O;
            if (qw8Var == null || (qmaVar = qw8Var.L0) == null || !qmaVar.o0) {
                if (this.N4 == -1 || qw8Var == null || !qw8Var.F1) {
                    return this.actionBar.isEnabled();
                }
                if (z) {
                    qw8Var.E(true);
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
        this.u6 = false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        View view;
        super.onBecomeFullyVisible();
        n4();
        this.u6 = true;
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
        qw8 qw8Var = this.O;
        if (qw8Var != null) {
            qw8Var.onConfigurationChanged(configuration);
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
    
        if (((ura) r0.getSubtitleTextView()).getLeftDrawable() != null) goto L191;
     */
    /* JADX WARN: Removed duplicated region for block: B:280:0x088d  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0877  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AnimatorSet onCustomTransitionAnimation(boolean z, Runnable runnable) {
        org.telegram.ui.ActionBar.a aVar;
        r7 r7Var;
        xx8 xx8Var;
        r7 r7Var2;
        Object obj;
        r6 r6Var;
        r7 j;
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
                ro5 ro5Var = this.parentLayout;
                if (ro5Var != null && ro5Var.getFragmentStack().size() >= 2) {
                    Object obj2 = (org.telegram.ui.ActionBar.e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2);
                    if (obj2 instanceof l02) {
                        this.m5 = (l02) obj2;
                    }
                    if (obj2 instanceof fn6) {
                        obj2 = ((fn6) obj2).N;
                    }
                    if ((obj2 instanceof rl3) && (jk3Var = (rl3Var = (rl3) obj2).H3) != null) {
                        qk3 qk3Var = jk3Var.a;
                        if (op8.A(qk3Var)) {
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
                    r7Var = null;
                    layoutParams.rightMargin = (int) ((ol.p * (-21.0f)) + ol.M(8.0f));
                    this.r.setLayoutParams(layoutParams);
                    if (this.J1 != 2) {
                        j2 = 0;
                        int ceil = (int) Math.ceil((ol.p * 21.0f) + (ol.q.x - ol.M(117.0f)));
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
                        layoutParams3.width = (int) ((ol.q.x - ol.M(32.0f)) / 1.38f);
                        this.f.setLayoutParams(layoutParams3);
                    }
                    this.fragmentView.setBackgroundColor(0);
                    setAvatarAnimationProgress(0.0f);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(ObjectAnimator.ofFloat(this, str, 0.0f, 1.0f));
                    o79 o79Var = this.s;
                    if (o79Var != null && o79Var.getTag() == null) {
                        this.s.setScaleX(0.2f);
                        this.s.setScaleY(0.2f);
                        this.s.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.s, (Property<o79, Float>) View.SCALE_X, f));
                        arrayList.add(ObjectAnimator.ofFloat(this.s, (Property<o79, Float>) View.SCALE_Y, f));
                        arrayList.add(ObjectAnimator.ofFloat(this.s, (Property<o79, Float>) View.ALPHA, f));
                    }
                    uv8 uv8Var = this.v0;
                    if (uv8Var != null && this.J1 == 2) {
                        uv8Var.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.v0, (Property<uv8, Float>) View.ALPHA, f));
                    }
                    if (this.J1 == 2) {
                        this.s0 = Y1(this.f0.getImageReceiver());
                        this.f.setTextColor(-1);
                        this.r.setTextColor(-1275068417);
                        this.actionBar.K(1090519039, false);
                        qx8 qx8Var = this.F6;
                        if (qx8Var != null) {
                            qx8Var.a(603979775);
                        }
                        hx8 hx8Var = this.N;
                        hx8Var.F = true;
                        hx8Var.setVisibility(0);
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
                        uv8 uv8Var2 = this.v0;
                        if (a > j2) {
                            uv8Var2.setAlpha(0.0f);
                            f2 = 1.0f;
                            arrayList.add(ObjectAnimator.ofFloat(this.v0, (Property<uv8, Float>) View.ALPHA, 1.0f));
                        } else {
                            f2 = 1.0f;
                            uv8Var2.setAlpha(1.0f);
                            this.v0.setFragmentTransitionProgress(0.0f);
                            arrayList.add(ObjectAnimator.ofFloat(this.v0, "fragmentTransitionProgress", 1.0f));
                        }
                    } else {
                        f2 = 1.0f;
                    }
                    qz8 qz8Var = this.w0;
                    if (qz8Var != null) {
                        qz8Var.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.w0, (Property<qz8, Float>) View.ALPHA, f2));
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
                        arrayList.add(ObjectAnimator.ofFloat(this.Q0, (Property<ira, Float>) View.ALPHA, 1.0f));
                    }
                    if (this.N0) {
                        this.R0.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.R0, (Property<ira, Float>) View.ALPHA, 1.0f));
                    }
                    if (this.O0) {
                        this.S0.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.S0, (Property<ira, Float>) View.ALPHA, 1.0f));
                    }
                    if (this.Y0.getTag() != null) {
                        this.Y0.setAlpha(0.0f);
                        f3 = 1.0f;
                        arrayList.add(ObjectAnimator.ofFloat(this.Y0, (Property<ImageView, Float>) View.ALPHA, 1.0f));
                    } else {
                        f3 = 1.0f;
                    }
                    rv8 rv8Var = this.f0;
                    if (rv8Var != null) {
                        rv8Var.setCrossfadeProgress(f3);
                        arrayList.add(ObjectAnimator.ofFloat(this.f0, rw8.h0, 0.0f));
                    }
                    l02 l02Var3 = this.m5;
                    if (l02Var3 != null) {
                        t92 q = l02Var3.q();
                        if (q != null) {
                            p92 p92Var = q.e;
                            rl3 rl3Var2 = this.l5;
                            View C = (rl3Var2 == null || rl3Var2.getFragmentView() == null) ? this.m5.C() : this.l5.getFragmentView();
                            RectF rectF = this.l6;
                            this.k6 = zoc.c(p92Var, C, rectF) ? rectF.left : 0.0f;
                            if (q.getSubtitleTextView() instanceof ura) {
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
                        arrayList.add(ObjectAnimator.ofFloat(this.r, (Property<tv8, Float>) View.ALPHA, 1.0f));
                        z2 = true;
                        setAvatarAnimationProgress(0.0f);
                    } else {
                        z2 = false;
                    }
                    if (!z2) {
                        byte b3 = this.J1;
                        tv8 tv8Var = this.r;
                        if (b3 == 2) {
                            tv8Var.setAlpha(0.0f);
                            arrayList.add(ObjectAnimator.ofFloat(this.r, (Property<tv8, Float>) View.ALPHA, 1.0f));
                        } else {
                            tv8Var.setAlpha(1.0f);
                        }
                    }
                    animatorSet.playTogether(arrayList);
                } else {
                    r7Var = null;
                    this.S1 = this.Q1;
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(ObjectAnimator.ofFloat(this, "avatarAnimationProgress", 1.0f, 0.0f));
                    o79 o79Var2 = this.s;
                    if (o79Var2 != null) {
                        arrayList2.add(ObjectAnimator.ofFloat(o79Var2, (Property<o79, Float>) View.SCALE_X, 0.2f));
                        arrayList2.add(ObjectAnimator.ofFloat(this.s, (Property<o79, Float>) View.SCALE_Y, 0.2f));
                        arrayList2.add(ObjectAnimator.ofFloat(this.s, (Property<o79, Float>) View.ALPHA, 0.0f));
                    }
                    if (this.J1 == 2) {
                        arrayList2.add(ObjectAnimator.ofFloat(this.f, (Property<ot1, Float>) View.ALPHA, 0.0f));
                    }
                    uv8 uv8Var3 = this.v0;
                    if (uv8Var3 != null) {
                        if (this.i1 > 0) {
                            arrayList2.add(ObjectAnimator.ofFloat(uv8Var3, (Property<uv8, Float>) View.ALPHA, 0.0f));
                        } else {
                            arrayList2.add(ObjectAnimator.ofFloat(uv8Var3, "fragmentTransitionProgress", 0.0f));
                        }
                    }
                    qz8 qz8Var2 = this.w0;
                    if (qz8Var2 != null) {
                        arrayList2.add(ObjectAnimator.ofFloat(qz8Var2, (Property<qz8, Float>) View.ALPHA, 0.0f));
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
                        arrayList2.add(ObjectAnimator.ofFloat(this.Q0, (Property<ira, Float>) View.ALPHA, 0.0f));
                    }
                    if (this.N0) {
                        this.R0.setAlpha(1.0f);
                        arrayList2.add(ObjectAnimator.ofFloat(this.R0, (Property<ira, Float>) View.ALPHA, 0.0f));
                    }
                    if (this.O0) {
                        this.S0.setAlpha(1.0f);
                        arrayList2.add(ObjectAnimator.ofFloat(this.S0, (Property<ira, Float>) View.ALPHA, 0.0f));
                    }
                    ImageView imageView6 = this.Y0;
                    if (imageView6 != null) {
                        arrayList2.add(ObjectAnimator.ofFloat(imageView6, (Property<ImageView, Float>) View.ALPHA, imageView6.getAlpha(), 0.0f));
                    }
                    rv8 rv8Var2 = this.f0;
                    if (rv8Var2 != null) {
                        arrayList2.add(ObjectAnimator.ofFloat(rv8Var2, rw8.h0, 1.0f));
                    }
                    org.telegram.ui.ActionBar.e eVar = this.parentLayout.getFragmentStack().size() > 1 ? (org.telegram.ui.ActionBar.e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2) : null;
                    if (eVar instanceof bw1) {
                        bw1 bw1Var = (bw1) eVar;
                        rr1 rr1Var = bw1Var.p1;
                        ol.L(rr1Var, new bb8((Object) this, (Object) rr1Var, (Object) bw1Var, (byte) 12));
                        View subtitleTextView2 = rr1Var.getSubtitleTextView();
                        if (((subtitleTextView2 instanceof ura) && ((ura) subtitleTextView2).getLeftDrawable() != null) || rr1Var.T[0] || r2(rr1Var)) {
                            this.a5 = rr1Var.getSubtitleTextView();
                            this.Z.invalidate();
                            arrayList2.add(ObjectAnimator.ofFloat(this.r, (Property<tv8, Float>) View.ALPHA, 0.0f));
                            animatorSet.playTogether(arrayList2);
                            xx8Var = this.G6;
                            if (xx8Var != null) {
                                xx8Var.animate().alpha(0.0f).setDuration(200L).setInterpolator(j63.h).start();
                            }
                        }
                        if (this.J1 == 2) {
                            arrayList2.add(ObjectAnimator.ofFloat(this.r, (Property<tv8, Float>) View.ALPHA, 0.0f));
                        }
                        animatorSet.playTogether(arrayList2);
                        xx8Var = this.G6;
                        if (xx8Var != null) {
                        }
                    } else {
                        l02 l02Var4 = this.m5;
                        if (l02Var4 != null && l02Var4.q() != null) {
                            t92 q2 = this.m5.q();
                            ol.L(q2, new ns8(this, q2, (byte) 10));
                            if (r2(q2)) {
                                View subtitleTextView3 = q2.getSubtitleTextView();
                                this.a5 = subtitleTextView3;
                                this.b5 = ((this.m5 instanceof bw1) || subtitleTextView3 == null) ? 0.0f : this.r.getPaddingLeft() - this.a5.getPaddingLeft();
                                this.Z.invalidate();
                                arrayList2.add(ObjectAnimator.ofFloat(this.r, (Property<tv8, Float>) View.ALPHA, 0.0f));
                                animatorSet.playTogether(arrayList2);
                                xx8Var = this.G6;
                                if (xx8Var != null) {
                                }
                            }
                        }
                        if (this.J1 == 2) {
                        }
                        animatorSet.playTogether(arrayList2);
                        xx8Var = this.G6;
                        if (xx8Var != null) {
                        }
                    }
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new yu8(this, b));
                animatorSet.playTogether(ofFloat);
                if (this.P0 == null || (obj = this.m5) == null || (r6Var = ((org.telegram.ui.ActionBar.e) obj).getActionBar().F) == null || (j = r6Var.j(32)) == null || j.getVisibility() != 0) {
                    r7Var2 = r7Var;
                } else {
                    j.setAlpha(0.0f);
                    if (z) {
                        this.P0.setVisibility(0);
                    }
                    this.P0.setTag(j);
                    r7Var2 = j;
                }
                animatorSet.addListener(new b22(this, aVar, r7Var2, runnable, (byte) 4));
                animatorSet.setInterpolator(this.J1 == 2 ? j63.f : new DecelerateInterpolator());
                ol.e3(new mt(animatorSet, (byte) 1), 50L);
                return animatorSet;
            }
        }
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        iv8 iv8Var = this.a;
        if (iv8Var != null) {
            iv8Var.m1();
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
        moa moaVar;
        gx8 gx8Var;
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
        this.i5 = fc8.i(this.arguments.getString("vcard_phone"), false);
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
                    getMessagesStorage().a.c(new ns8(this, countDownLatch, (byte) 11));
                    try {
                        countDownLatch.await();
                    } catch (Exception e2) {
                        ve4.g(e2, true);
                    }
                    if (this.F2 != null) {
                        getMessagesController().Z3(this.F2, true);
                    }
                }
                f54 f54Var = this.Y1;
                if (f54Var != null) {
                    f54Var.i();
                }
                if (this.F2.megagroup) {
                    a2(true);
                } else {
                    this.C1 = null;
                }
                getNotificationCenter().b(this, es7.T);
                getNotificationCenter().b(this, es7.g1);
                getNotificationCenter().b(this, es7.v2);
                getNotificationCenter().b(this, es7.b1);
                getNotificationCenter().b(this, es7.q3);
                es7.e().b(this, es7.E5);
                this.D2 = new ArrayList();
                c4(true);
                if (this.v2 == null) {
                    this.v2 = getMessagesController().N0(this.f1);
                }
                if (ne2.T(this.F2)) {
                    getMessagesController().d3(this.classGuid, this.f1, true);
                } else if (this.v2 == null) {
                    this.v2 = getMessagesStorage().F0(this.f1, false, null, false, false, 0);
                }
                P3();
                e = getUserConfig().e();
                if (this.e1 != e) {
                }
                this.s1 = true;
                moaVar = this.R;
                if (moaVar != null) {
                    moaVar.b(this);
                    this.R = null;
                    moaVar = null;
                }
                if (moaVar == null) {
                }
                moaVar.y.add(this);
                getNotificationCenter().b(this, 2);
                getNotificationCenter().b(this, 1);
                getNotificationCenter().b(this, es7.s);
                getNotificationCenter().b(this, es7.u);
                getNotificationCenter().b(this, es7.t5);
                getNotificationCenter().b(this, es7.D1);
                getNotificationCenter().b(this, es7.c0);
                getNotificationCenter().b(this, es7.y5);
                getNotificationCenter().b(this, es7.I5);
                getNotificationCenter().b(this, es7.j3);
                getNotificationCenter().b(this, es7.i5);
                getNotificationCenter().b(this, es7.z3);
                getNotificationCenter().b(this, es7.D3);
                getNotificationCenter().b(this, es7.E3);
                getNotificationCenter().b(this, es7.y1);
                getNotificationCenter().b(this, es7.g3);
                getNotificationCenter().b(this, es7.H3);
                getNotificationCenter().b(this, es7.X3);
                getNotificationCenter().b(this, es7.Y3);
                es7.e().b(this, es7.l4);
                f4();
                gx8Var = this.d;
                if (gx8Var != null) {
                }
                if (this.arguments.containsKey("preload_messages")) {
                }
                if (this.e1 != 0) {
                    getConnectionsManager().sendRequest(new TL_account.getPassword(), new wu8(this, (byte) 5));
                }
                setBulletinDelegate(new sy(this, (byte) 17));
                if (this.e1 != 0) {
                    getMessagesController().R0(null);
                }
                n3();
                this.N6 = !this.J0 ? ol.M(72.0f) : 0;
                this.O6 = this.J0 ? ol.M(64.0f) : 0;
                return true;
            }
            return false;
        }
        long j = this.arguments.getLong("dialog_id", 0L);
        this.i1 = j;
        if (j != 0) {
            this.E2 = getMessagesController().a1(Integer.valueOf((int) (this.i1 & 4294967295L)));
        }
        f54 f54Var2 = this.Y1;
        if (f54Var2 != null) {
            f54Var2.i();
        }
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e1));
        if (X1 != null) {
            getNotificationCenter().b(this, es7.N);
            getNotificationCenter().b(this, es7.s1);
            getNotificationCenter().b(this, es7.a0);
            getNotificationCenter().b(this, es7.Y);
            getNotificationCenter().b(this, es7.g0);
            getNotificationCenter().b(this, es7.D0);
            getNotificationCenter().b(this, es7.E0);
            getNotificationCenter().b(this, es7.k0);
            es7.e().b(this, es7.A4);
            this.k1 = getMessagesController().x0.indexOfKey(this.e1) >= 0;
            if (X1.bot) {
                this.s2 = true;
                hw6 mediaDataController = getMediaDataController();
                long j2 = X1.id;
                mediaDataController.J0(j2, j2, true, this.classGuid, null);
            }
            this.w2 = getMessagesController().Y1(this.e1);
            getMessagesController().e3(getMessagesController().X1(Long.valueOf(this.e1)), this.classGuid, true, null);
            this.C1 = null;
            if (mhc.D(X1)) {
                tr5 tr5Var = new tr5(0, true, true);
                this.r0 = tr5Var;
                tr5Var.I = true;
                tr5Var.a = this;
                tr5Var.b = this;
                getMediaDataController().z();
                getMessagesController().k3();
                getMessagesController().n3(this.classGuid, getUserConfig().f(), true);
            }
            this.c5 = this.arguments.getInt("actionBarColor", 0);
            e = getUserConfig().e();
            if ((this.e1 != e || this.i1 == e) && !this.s1) {
                this.s1 = true;
            }
            moaVar = this.R;
            if (moaVar != null && moaVar.s != this.g1) {
                moaVar.b(this);
                this.R = null;
                moaVar = null;
            }
            if (moaVar == null) {
                moaVar = new moa(this);
                this.R = moaVar;
            }
            moaVar.y.add(this);
            getNotificationCenter().b(this, 2);
            getNotificationCenter().b(this, 1);
            getNotificationCenter().b(this, es7.s);
            getNotificationCenter().b(this, es7.u);
            getNotificationCenter().b(this, es7.t5);
            getNotificationCenter().b(this, es7.D1);
            getNotificationCenter().b(this, es7.c0);
            getNotificationCenter().b(this, es7.y5);
            getNotificationCenter().b(this, es7.I5);
            getNotificationCenter().b(this, es7.j3);
            getNotificationCenter().b(this, es7.i5);
            getNotificationCenter().b(this, es7.z3);
            getNotificationCenter().b(this, es7.D3);
            getNotificationCenter().b(this, es7.E3);
            getNotificationCenter().b(this, es7.y1);
            getNotificationCenter().b(this, es7.g3);
            getNotificationCenter().b(this, es7.H3);
            getNotificationCenter().b(this, es7.X3);
            getNotificationCenter().b(this, es7.Y3);
            es7.e().b(this, es7.l4);
            f4();
            gx8Var = this.d;
            if (gx8Var != null) {
                gx8Var.f();
            }
            if (this.arguments.containsKey("preload_messages")) {
                getMessagesController().r0(this.e1, 0, null);
            }
            if (this.e1 != 0 && mhc.D(getMessagesController().X1(Long.valueOf(this.e1)))) {
                getConnectionsManager().sendRequest(new TL_account.getPassword(), new wu8(this, (byte) 5));
            }
            setBulletinDelegate(new sy(this, (byte) 17));
            if (this.e1 != 0 && mhc.D(getMessagesController().X1(Long.valueOf(this.e1))) && !this.s1) {
                getMessagesController().R0(null);
            }
            n3();
            this.N6 = !this.J0 ? ol.M(72.0f) : 0;
            this.O6 = this.J0 ? ol.M(64.0f) : 0;
            return true;
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        qw8 qw8Var = this.O;
        if (qw8Var != null) {
            qw8Var.L0();
        }
        moa moaVar = this.R;
        if (moaVar != null) {
            moaVar.b(this);
        }
        moa moaVar2 = this.R;
        if (moaVar2 != null) {
            moaVar2.y.remove(this);
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, es7.s);
        getNotificationCenter().n(this, es7.u);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, es7.t5);
        getNotificationCenter().n(this, es7.D1);
        getNotificationCenter().n(this, es7.c0);
        getNotificationCenter().n(this, es7.y5);
        getNotificationCenter().n(this, es7.I5);
        getNotificationCenter().n(this, es7.j3);
        getNotificationCenter().n(this, es7.i5);
        getNotificationCenter().n(this, es7.z3);
        getNotificationCenter().n(this, es7.D3);
        getNotificationCenter().n(this, es7.E3);
        getNotificationCenter().n(this, es7.y1);
        getNotificationCenter().n(this, es7.g3);
        getNotificationCenter().n(this, es7.H3);
        getNotificationCenter().n(this, es7.X3);
        getNotificationCenter().n(this, es7.Y3);
        es7.e().n(this, es7.l4);
        sv8 sv8Var = this.o0;
        if (sv8Var != null) {
            sv8Var.K();
        }
        gy8 gy8Var = this.n0;
        if (gy8Var != null) {
            gy8Var.c();
        }
        this.f6 = null;
        if (this.e1 != 0) {
            getNotificationCenter().n(this, es7.s1);
            getNotificationCenter().n(this, es7.N);
            getNotificationCenter().n(this, es7.a0);
            getNotificationCenter().n(this, es7.Y);
            getNotificationCenter().n(this, es7.g0);
            getNotificationCenter().n(this, es7.D0);
            getNotificationCenter().n(this, es7.E0);
            getNotificationCenter().n(this, es7.k0);
            es7.e().n(this, es7.A4);
            getMessagesController().h1.remove(Long.valueOf(this.e1));
        } else if (this.f1 != 0) {
            es7.e().n(this, es7.E5);
            getNotificationCenter().n(this, es7.q3);
            getNotificationCenter().n(this, es7.T);
            getNotificationCenter().n(this, es7.g1);
            getNotificationCenter().n(this, es7.v2);
            getNotificationCenter().n(this, es7.b1);
        }
        rv8 rv8Var = this.f0;
        if (rv8Var != null) {
            rv8Var.setImageDrawable(null);
        }
        tr5 tr5Var = this.r0;
        if (tr5Var != null) {
            tr5Var.c();
        }
        wv8 wv8Var = this.Z4;
        if (wv8Var != null) {
            wv8Var.c();
        }
        ux8 ux8Var = this.z2;
        if (ux8Var != null && this.y2) {
            ux8Var.b(true);
            this.z2 = null;
        }
        h71 h71Var = this.D5;
        if (h71Var != null) {
            this.D5 = null;
            ol.d3(h71Var);
        }
        setBulletinDelegate(null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        bna bnaVar;
        super.onPause();
        UndoView undoView = this.M;
        if (undoView != null) {
            undoView.d(0, true);
        }
        tr5 tr5Var = this.r0;
        if (tr5Var != null) {
            tr5Var.i();
        }
        f54 f54Var = this.Y1;
        if (f54Var != null) {
            f54Var.g();
        }
        qw8 qw8Var = this.O;
        if (qw8Var == null || (bnaVar = qw8Var.W) == null) {
            return;
        }
        bnaVar.e = false;
        if (bnaVar.c != null) {
            bnaVar.a.onPause();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        boolean z;
        boolean z2;
        tr5 tr5Var = this.r0;
        if (tr5Var != null) {
            tr5Var.j(i, strArr, iArr);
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
                brc.h(getParentActivity(), null, i);
                return;
            } else {
                brc.l(this.F2, null, getMessagesController().g1(this.f1, false, null) == null, null, getParentActivity(), this, getAccountInstance());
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
            brc.h(getParentActivity(), null, i);
            return;
        }
        boolean z3 = i == 102;
        TLRPC.UserFull userFull = this.w2;
        brc.m(X1, z3, userFull != null && userFull.video_calls_available, getParentActivity(), this.w2, getAccountInstance());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        TLRPC.User X1;
        yv8 yv8Var;
        super.onResume();
        qw8 qw8Var = this.O;
        if (qw8Var != null) {
            qw8Var.e1 = true;
            ana anaVar = qw8Var.K;
            if (anaVar != null) {
                anaVar.f();
            }
            hoa hoaVar = qw8Var.N;
            if (hoaVar != null) {
                hoaVar.f();
            }
            ioa ioaVar = qw8Var.M;
            if (ioaVar != null) {
                ioaVar.X(false);
            }
            for (int i = 0; i < qw8Var.n0.length; i++) {
                qw8Var.N(i);
            }
            bna bnaVar = qw8Var.W;
            if (bnaVar != null) {
                bnaVar.e = true;
                if (bnaVar.c != null) {
                    bnaVar.a.onResume();
                }
            }
        }
        p2();
        gx8 gx8Var = this.d;
        if (gx8Var != null) {
            this.X4 = true;
            gx8Var.f();
        }
        if (!((ActionBarLayout) this.parentLayout).w() && (yv8Var = this.U) != null && yv8Var.getVisibility() == 0) {
            this.U.setVisibility(8);
            this.U.setBackground(null);
        }
        tr5 tr5Var = this.r0;
        if (tr5Var != null) {
            tr5Var.k();
            setParentActivityTitle(pf6.M0(2131745210, null));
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
        f54 f54Var = this.Y1;
        if (f54Var != null) {
            f54Var.a();
        }
        Y3();
        O2(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            this.z0.setColor(xtb.v0(xtb.i6, this.A0));
            G3();
            j4();
            B1();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        bra braVar;
        if (z && (braVar = this.simpleActionBar) != null) {
            braVar.setAlpha(1.0f);
        }
        if (z) {
            if (!z2) {
                byte b = this.J1;
                if (b != 0 && this.M1) {
                    if (b == 1) {
                        this.l2 = 0.0f;
                        c1b c1bVar = this.T;
                        if (c1bVar != null) {
                            c1bVar.setParentExpanded(0.0f);
                        }
                        ku8 ku8Var = this.a0;
                        if (ku8Var != null) {
                            ku8Var.setParentExpanded(0.0f);
                        }
                        q3(0.0f);
                        d09 d09Var = this.c0;
                        if (d09Var != null) {
                            d09Var.setParentExpanded(0.0f);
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
            yv8 yv8Var = this.U;
            if (yv8Var != null && yv8Var.getVisibility() == 0) {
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
        yv8 yv8Var = this.U;
        if (yv8Var == null || yv8Var.getVisibility() != 0) {
            return;
        }
        yv8 yv8Var2 = this.U;
        if (z) {
            yv8Var2.setAlpha(1.0f - f);
        } else {
            yv8Var2.setAlpha(f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        ImageView imageView;
        ku8 ku8Var;
        super.onTransitionAnimationStart(z, z2);
        this.i6 = z;
        if (z && (ku8Var = this.a0) != null) {
            ArrayList arrayList = ku8Var.a;
            if (ku8Var.F == 6) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    hu8 hu8Var = (hu8) arrayList.get(i);
                    l79 l79Var = hu8Var.k;
                    if (l79Var != null) {
                        if (hu8Var.a == 15) {
                            l79Var.H(14);
                        } else {
                            l79Var.H(0);
                        }
                        hu8Var.k.start();
                    }
                }
            }
        }
        if (!z && (imageView = this.P0) != null && imageView.getTag() != null && (this.P0.getTag() instanceof r7)) {
            ((r7) this.P0.getTag()).setAlpha(1.0f);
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
                    ku8 ku8Var2 = this.a0;
                    if (ku8Var2 != null) {
                        this.f6[3] = ku8Var2.getAlpha();
                    }
                    qz8 qz8Var = this.w0;
                    if (qz8Var != null) {
                        float[] fArr2 = this.f6;
                        fArr2[4] = qz8Var.e;
                        fArr2[5] = qz8Var.f;
                    }
                    if (this.F6 != null) {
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
                    fk5 fk5Var = this.H6;
                    if (fk5Var != null) {
                        fk5Var.f(true);
                    }
                }
            }
        }
        if (z) {
            if (this.r0 != null) {
                this.T4 = getNotificationCenter().p(new int[]{es7.r, es7.s, es7.W, es7.X, es7.E0, es7.u4}, this.T4, true);
            } else {
                this.T4 = getNotificationCenter().p(new int[]{es7.r, es7.s, es7.W, es7.X, es7.u4}, this.T4, true);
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
        zg7 messagesController = getMessagesController();
        TLRPC.UserFull userFull = this.w2;
        messagesController.getClass();
        return zg7.P2(userFull);
    }

    public final void q3(float f) {
        this.P5 = f;
        ay8 ay8Var = this.O5;
        if (ay8Var != null) {
            ay8Var.b(f);
        }
        W3();
    }

    @Override // ll3
    public final boolean r(rl3 rl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, r5c r5cVar) {
        long j = ((oj7) arrayList.get(0)).a;
        Bundle l = wt2.l("scrollToTopOnResume", true);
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
        es7 notificationCenter = getNotificationCenter();
        int i3 = es7.s;
        notificationCenter.n(this, i3);
        getNotificationCenter().k(i3, new Object[0]);
        presentFragment(new bw1(l), true);
        removeSelfFromStack();
        getSendMessagesHelper().q0(bda.g(getMessagesController().X1(Long.valueOf(this.e1)), j, null, null, null, null, z2, i, i2));
        if (!TextUtils.isEmpty(charSequence)) {
            dda.Z(k5.a(this.currentAccount), charSequence, j, 0L, z2, i, i2);
        }
        return true;
    }

    public final boolean r2(t92 t92Var) {
        l02 l02Var = this.m5;
        if (((l02Var instanceof bw1) && !((bw1) l02Var).x4) || !(t92Var.getSubtitleTextView() instanceof ura)) {
            return false;
        }
        return !TextUtils.equals(((ura) t92Var.getSubtitleTextView()).getText() != null ? r3.toString() : null, this.r.getText() != null ? this.r.getText().toString() : null);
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
        qw8 qw8Var = this.O;
        if (qw8Var != null) {
            qw8Var.setChatInfo(this.v2);
        }
        sv8 sv8Var = this.o0;
        if (sv8Var != null && !this.q1) {
            sv8Var.setChatInfo(this.v2);
        }
        uv8 uv8Var = this.v0;
        if (uv8Var != null && (chatFull3 = this.v2) != null) {
            uv8Var.setStories(chatFull3.stories);
        }
        qz8 qz8Var = this.w0;
        if (qz8Var != null) {
            qz8Var.a();
        }
        rv8 rv8Var = this.f0;
        if (rv8Var != null) {
            rv8Var.setHasStories(N2());
        }
        U1();
        if (this.f1 != 0) {
            boolean z = d21.a;
            boolean z2 = (getMessagesController().M3() || (chatFull2 = this.v2) == null || !chatFull2.stargifts_available) ? false : true;
            this.T0.Q(38, z2);
            ku8 ku8Var = this.a0;
            if (ku8Var != null) {
                ku8Var.o(3, z2);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        tr5 tr5Var = this.r0;
        if (tr5Var != null) {
            tr5Var.f = bundle.getString("path");
        }
    }

    public final boolean s2() {
        return (this.r0 == null || this.s1) ? false : true;
    }

    public final void s3(TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible) {
        TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2;
        if (this.Z == null || (tL_emojiStatusCollectible2 = this.K6) == tL_emojiStatusCollectible) {
            return;
        }
        if (tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible == null || tL_emojiStatusCollectible2.collectible_id != tL_emojiStatusCollectible.collectible_id) {
            this.K6 = tL_emojiStatusCollectible;
            fk5 fk5Var = this.H6;
            byte b = 1;
            if (fk5Var != null) {
                fk5Var.f(true);
            }
            if (tL_emojiStatusCollectible == null || TextUtils.isEmpty(tL_emojiStatusCollectible.slug)) {
                return;
            }
            this.J6 = null;
            this.H6 = new fk5(getParentActivity(), 3);
            this.I6 = xtb.v(tL_emojiStatusCollectible.center_color | (-16777216), xtb.p1(0.5f, tL_emojiStatusCollectible.pattern_color | (-16777216)));
            this.H6.setPadding(ol.M(4.0f), 0, ol.M(4.0f), ol.M(2.0f));
            this.H6.k(xtb.p1(0.5f, tL_emojiStatusCollectible.text_color | (-16777216)));
            this.Z.addView(this.H6, tye.c(24.0f, -1));
            this.H6.v(9.33f);
            fk5 fk5Var2 = this.H6;
            Typeface o = ol.o();
            fk5Var2.I.x(o);
            fk5Var2.K.setTypeface(o);
            this.H6.u(tL_emojiStatusCollectible.title);
            fk5 fk5Var3 = this.H6;
            fk5Var3.d = -1L;
            fk5Var3.n(5.66f, 2.66f, 5.66f, 2.66f);
            fk5 fk5Var4 = this.H6;
            fk5Var4.getClass();
            fk5Var4.E = ol.O(4.0f);
            fk5Var4.F = ol.O(2.66f);
            this.H6.s();
            this.H6.r(16.0f);
            this.H6.w();
            this.H6.setOnClickListener(new zu8(this, tL_emojiStatusCollectible.slug, b));
            if (this.Q1 < ol.M(82.0f)) {
                this.J6 = Boolean.FALSE;
                this.H6.setAlpha(0.0f);
            }
            K3();
            fk5 fk5Var5 = this.H6;
            Objects.requireNonNull(fk5Var5);
            ol.e3(new bh(fk5Var5, (byte) 7), 6000L);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        tr5 tr5Var = this.r0;
        if (tr5Var == null || (str = tr5Var.f) == null) {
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
        bra braVar = this.simpleActionBar;
        if (braVar != null) {
            braVar.setAlpha(f);
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.getBackButton().setTranslationX(ol.S1(k2(ol.M(2.0f), 2, this.actionBar.getBackButton()), ol.M(2.0f), f));
        }
        if (this.J1 == 2) {
            this.f0.setProgressToExpand(f);
            ku8 ku8Var = this.a0;
            if (ku8Var != null) {
                ku8Var.setParentExpanded(f);
            }
            q3(f);
            d09 d09Var = this.c0;
            if (d09Var != null) {
                d09Var.setParentExpanded(f);
            }
            c1b c1bVar = this.T;
            if (c1bVar != null) {
                c1bVar.setParentExpanded(f);
            }
            H3();
            a4();
        }
        this.a.setAlpha(f);
        this.a.setTranslationX(ol.M(48.0f) - (ol.M(48.0f) * f));
        if (this.J1 != 2 || (v0 = this.s0) == 0) {
            if (this.e1 == 0) {
                if (ne2.S(this.currentAccount, this.f1)) {
                    boolean z = this.F2.megagroup;
                }
            }
            stb stbVar = this.A0;
            int[][] iArr = oc0.L;
            v0 = xtb.v0(xtb.a7, stbVar);
        }
        int i = this.c5;
        if (i == 0) {
            i = xtb.v0(xtb.s8, this.A0);
        }
        this.d1.setBackgroundColor(lo2.f(f, lo2.o(i, 0), v0));
        pyb pybVar = this.m0;
        int f2 = lo2.f(f, i, v0);
        pybVar.k = true;
        pybVar.b.setColor(f2);
        if (this.n6 != null) {
            v02 = -1;
        } else {
            if (this.e1 == 0) {
                if (ne2.S(this.currentAccount, this.f1)) {
                    boolean z2 = this.F2.megagroup;
                }
            }
            stb stbVar2 = this.A0;
            int[][] iArr2 = oc0.L;
            v02 = xtb.v0(xtb.g8, stbVar2);
        }
        this.actionBar.L(lo2.f(this.T1, xtb.v0(xtb.v8, this.A0), v02), false);
        int v04 = this.n6 == null ? xtb.v0(xtb.mi, this.A0) : -1;
        int v05 = xtb.v0(xtb.A8, this.A0);
        ot1 ot1Var = this.f;
        if (ot1Var != null && this.J1 != 2) {
            ot1Var.setTextColor(lo2.f(f, v05, v04));
        }
        boolean[] zArr = this.K0;
        if (zArr[0]) {
            v03 = xtb.v0(xtb.si, this.A0);
        } else {
            if (this.e1 == 0) {
                if (ne2.S(this.currentAccount, this.f1)) {
                    boolean z3 = this.F2.megagroup;
                }
            }
            stb stbVar3 = this.A0;
            int[][] iArr3 = oc0.L;
            v03 = xtb.v0(xtb.h8, stbVar3);
        }
        int v06 = xtb.v0(zArr[0] ? xtb.pa : xtb.B8, this.A0);
        tv8 tv8Var = this.r;
        if (tv8Var != null && this.J1 != 2) {
            tv8Var.setTextColor(lo2.f(f, v06, A1(v03, Boolean.valueOf(zArr[0]))));
        }
        this.Q1 = this.S1 * f;
        long j = this.e1;
        if (j == 0) {
            j = this.f1;
        }
        stb stbVar4 = this.A0;
        int[][] iArr4 = oc0.L;
        int v07 = xtb.v0(xtb.p8[oc0.d(j)], stbVar4);
        long j2 = this.e1;
        if (j2 == 0) {
            j2 = this.f1;
        }
        int c = oc0.c(j2);
        if (v07 != c) {
            this.q0.g(lo2.f(f, c, v07));
            this.f0.invalidate();
        }
        int i2 = this.d5;
        if (i2 != 0) {
            setNavigationBarColor(lo2.f(f, i2, getNavigationBarColor()));
        }
        this.d1.invalidate();
        O2(true);
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        ax8 ax8Var = this.j6;
        if (ax8Var != null) {
            ax8Var.invalidate();
        }
        if (a() > 0) {
            rv8 rv8Var = this.f0;
            if (rv8Var != null) {
                rv8Var.setProgressToStoriesInsets(this.T1);
            }
            uv8 uv8Var = this.v0;
            if (uv8Var != null) {
                uv8Var.setProgressToStoriesInsets(this.T1);
            }
            qz8 qz8Var = this.w0;
            if (qz8Var != null) {
                qz8Var.setProgressToStoriesInsets(this.T1);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setParentLayout(ro5 ro5Var) {
        super.setParentLayout(ro5Var);
        f54 f54Var = this.Y1;
        if (f54Var != null) {
            f54Var.g();
            this.Y1 = null;
        }
        if (ro5Var == null || ro5Var.getParentActivity() == null) {
            return;
        }
        this.Y1 = new f54(ro5Var.getParentActivity().getWindow(), new lu8(this, (byte) 0));
    }

    @Override // ll3
    public final boolean t(rl3 rl3Var) {
        return false;
    }

    public final void t2() {
        boolean z;
        TLRPC.Document document;
        if (this.b0 == null) {
            if (MediaController.y().R0 != null && MediaController.y().R0.a == this.currentAccount && MediaController.y().R0.b == a()) {
                this.b0 = MediaController.y().R0;
            } else {
                ug7 ug7Var = new ug7(this.currentAccount, a());
                this.b0 = ug7Var;
                TLRPC.UserFull userFull = this.w2;
                if (userFull != null && (document = userFull.saved_music) != null) {
                    ArrayList arrayList = ug7Var.c;
                    arrayList.clear();
                    ug7Var.b();
                    arrayList.add(0, ug7Var.d(document));
                }
            }
        }
        if (this.b0.c.isEmpty()) {
            return;
        }
        if (MediaController.y().R0 == this.b0 && MediaController.y().G((t87) this.b0.c.get(0))) {
            z = true;
        } else {
            MediaController.y().k();
            z = false;
        }
        MediaController.y().R0 = this.b0;
        MediaController.y().S0.clear();
        MediaController.y().S0.addAll(this.b0.c);
        if (!z) {
            MediaController.y().U((t87) this.b0.c.get(0));
        }
        showDialog(new f30(getParentActivity(), this.A0));
    }

    public final void t3(boolean z) {
        Drawable t = this.f0.getImageReceiver().t();
        String str = null;
        if (t instanceof jjc) {
            this.f0.w(null, null, t);
            return;
        }
        if (t instanceof sm) {
            sm smVar = (sm) t;
            this.f0.w(null, null, smVar);
            if (z) {
                smVar.f(this.f0);
                return;
            }
            return;
        }
        dr5 D = this.o0.D(0);
        if (D != null && D.p == 2) {
            str = "avatar";
        }
        this.f0.w(D, str, t);
    }

    @Override // ina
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
                yg9.A0(a(), this);
                break;
            case 9:
                L2(false);
                break;
            case 12:
                getMessagesController().Y3.edit().putBoolean("story_keep", true).apply();
                pd pdVar = new pd(3, this.A0, getParentActivity());
                pdVar.q(200L);
                zg7.s1(this.currentAccount).O1().j(a(), new u65(this, pdVar, (byte) 22), true, this.A0);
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
                    cy5 K = cy5.K(this, this.a0);
                    K.w = false;
                    K.i = (byte) 3;
                    K.b(R.drawable.msg_qrcode, pf6.M0(2131746214, null), new w96(this, (byte) 26), false);
                    K.b(R.drawable.msg_copy, pf6.M0(2131746392, null), new gv8(f3, b), false);
                    K.b(R.drawable.msg_edit, pf6.M0(2131746334, null), new w96(this, (byte) 27), false);
                    K.h0 = true;
                    K.d0(f - ol.M(8.0f), this.a0.getMeasuredHeight() - ol.M(16.0f));
                    K.c0();
                    break;
                }
                break;
            case 16:
                presentFragment(new UserInfoActivity());
                break;
            case 17:
                presentFragment(new gha(null));
                break;
        }
    }

    @Override // en6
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
            zg7.s1(i).U(this.f5, j3);
        } else {
            zg7.s1(i).f0(this.f5, this.e5, j3);
        }
        this.e5 = 0;
        Z3(false, false);
        a31 a31Var = new a31(getParentActivity(), this.A0);
        a31Var.h(R.raw.chats_infotip, new String[0]);
        a31Var.b.setText(pf6.M0(2131746118, null));
        b41.b0(this).b(a31Var, 1500).j();
    }

    public final void w3(yw8 yw8Var) {
        if (this.o5 == yw8Var) {
            return;
        }
        this.o5 = yw8Var;
        ol.e0(this.a, new qu8(this, (byte) 0));
    }

    @Override // sr5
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
        b41.b0(this).E(this.A0).j();
    }

    public final void x3(CharSequence charSequence) {
        this.c6 = charSequence;
        d4();
    }

    public final void y2(Context context, long j, View view, int i, float f, float f2) {
        TLRPC.User X1;
        gx8 gx8Var;
        if (getParentActivity() != null) {
            this.a.G0();
            if (i == this.T3) {
                TLRPC.User X12 = getMessagesController().X1(Long.valueOf(this.e1));
                TLRPC.UserFull userFull = this.w2;
                if (userFull != null && userFull.starref_program != null) {
                    long e = getUserConfig().e();
                    iu0.g(this.currentAccount).f(getParentActivity(), e, this.e1, new oac((Object) this, (Object) context, e, (byte) 7));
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
                b41.A(this, z, null).j();
                P3();
                int i2 = this.R3;
                if (i2 < 0 || (gx8Var = this.d) == null) {
                    return;
                }
                gx8Var.g(i2);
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
                yv2Var.P = new fv8(this, X13);
                presentFragment(yv2Var);
                return;
            }
            if (i == this.X3) {
                TextView textView = (TextView) qj.f0(getParentActivity(), pf6.M0(2131751465, null), pf6.M0(2131751549, null), pf6.M0(2131751548, null), pf6.M0(2131751555, null), new qu8(this, b), this.A0, false).c(-1);
                if (textView != null) {
                    vub.X(textView, xtb.q7, null);
                    return;
                }
                return;
            }
            byte b2 = 2;
            if (i == this.Y3) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.A0, getParentActivity());
                String M0 = pf6.M0(2131745925, null);
                pd pdVar = alertDialog$Builder.a;
                pdVar.S = M0;
                pdVar.U = pf6.M0(2131745946, null);
                TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(-this.f5));
                ii2[] ii2VarArr = new ii2[1];
                byte b3 = 4;
                if (M02 != null && ne2.w(2, M02)) {
                    LinearLayout linearLayout = new LinearLayout(getParentActivity());
                    linearLayout.setOrientation(1);
                    ii2 ii2Var = new ii2(1, this.A0, getParentActivity());
                    ii2VarArr[0] = ii2Var;
                    ii2Var.setBackgroundDrawable(xtb.L0(false));
                    ii2VarArr[0].e(pf6.M0(2131753712, null), "", true, false, false);
                    ii2VarArr[0].setPadding(pf6.a0 ? ol.M(16.0f) : ol.M(8.0f), 0, pf6.a0 ? ol.M(8.0f) : ol.M(16.0f), 0);
                    linearLayout.addView(ii2VarArr[0], tye.o(-1, -2));
                    ii2VarArr[0].setOnClickListener(new qe(ii2VarArr, b3));
                    alertDialog$Builder.n(linearLayout);
                }
                alertDialog$Builder.j(pf6.M0(2131745944, null), new md8((Object) this, (Object) ii2VarArr, (byte) 12));
                alertDialog$Builder.g(pf6.M0(2131752562, null), new zf8(b3));
                TextView textView2 = (TextView) alertDialog$Builder.o().c(-1);
                if (textView2 != null) {
                    vub.X(textView2, xtb.q7, null);
                    return;
                }
                return;
            }
            if (i == this.u4) {
                Bundle bundle2 = new Bundle();
                bundle2.putInt("chat_id", (int) (this.i1 & 4294967295L));
                presentFragment(new up5(bundle2));
                return;
            }
            if (i == this.t4) {
                showDialog(qj.S(getParentActivity(), this.E2, this.A0).a);
                return;
            }
            if (i == this.O3) {
                V2(view, f, f2, false);
                return;
            }
            if (i == this.O4) {
                getMessagesController().s5(null, this.e1);
                if (b41.a(this)) {
                    b41.d(this, false).j();
                    return;
                }
                return;
            }
            if (i == this.b4) {
                hr0.a(this, this.currentAccount, getMessagesController().X1(Long.valueOf(this.e1)));
                return;
            }
            if (i == this.d4) {
                try {
                    this.actionBar.getActionBarMenuOnItemClick().b(9);
                    return;
                } catch (Exception e2) {
                    ve4.g(e2, true);
                    return;
                }
            }
            if (i == this.V3) {
                Y2();
                return;
            }
            if (i == this.W3) {
                yg9.A0(a(), this);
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
                    showDialog(new nq2(this, this.F2.linked_community_id, null, null));
                    return;
                } else {
                    if (this.e1 == 0 || (X1 = getMessagesController().X1(Long.valueOf(this.e1))) == null) {
                        return;
                    }
                    showDialog(new nq2(this, X1.linked_community_id, null, null));
                    return;
                }
            }
            if (i == this.J3) {
                if (this.v2.location instanceof TLRPC.TL_channelLocation) {
                    vg6 vg6Var = new vg6(5);
                    long j2 = this.f1;
                    TLRPC.TL_channelLocation tL_channelLocation = (TLRPC.TL_channelLocation) this.v2.location;
                    vg6Var.m0 = -j2;
                    vg6Var.H0 = tL_channelLocation;
                    presentFragment(vg6Var);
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
                presentFragment(new ov0(this.f1));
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
                presentFragment(new yt0(0, this.e1));
                return;
            }
            if (i == this.F4) {
                presentFragment(new yt0(1, this.e1));
                return;
            }
            if (i == this.G4) {
                Bundle bundle5 = new Bundle();
                bundle5.putLong("chat_id", this.f1);
                bundle5.putBoolean("start_from_monetization", true);
                presentFragment(new p7b(bundle5));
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
                presentFragment(new oc6());
                return;
            }
            if (i == this.o3) {
                presentFragment(new SessionsActivity(0));
                return;
            }
            if (i == this.r3) {
                showDialog(qj.R(this, this.A0));
                return;
            }
            if (i == this.s3) {
                k11.u(getParentActivity(), pf6.M0(2131743879, null));
                return;
            }
            if (i == this.t3) {
                k11.u(getParentActivity(), pf6.M0(2131746497, null));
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
                ve4.a();
                return;
            }
            if (i == this.z3) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, this.A0, getParentActivity());
                    String M03 = pf6.M0(2131754105, null);
                    pd pdVar2 = alertDialog$Builder2.a;
                    pdVar2.U = M03;
                    pdVar2.S = pf6.M0(R.string.AppName, null);
                    alertDialog$Builder2.j(pf6.M0(2131747545, null), new lu8(this, b2));
                    alertDialog$Builder2.g(pf6.M0(2131752562, null), null);
                    showDialog(pdVar2);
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
                presentFragment(new u8(3));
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
                presentFragment(new f5b());
                return;
            }
            if (i == this.h4) {
                presentFragment(new pnb());
                return;
            }
            if (i == this.i4) {
                presentFragment(new PremiumPreviewFragment(1, "settings"));
                return;
            }
            if (i == this.j4) {
                k05.a1(false, nk0.a(this.currentAccount).b());
                return;
            }
            if (i == this.botPermissionLocation) {
                qr0 qr0Var = this.t2;
                if (qr0Var != null) {
                    qr0Var.k(!qr0Var.f(), new ns8(this, view, (byte) 7));
                    return;
                }
                return;
            }
            if (i == this.botPermissionBiometry) {
                rp0 rp0Var = this.u2;
                if (rp0Var != null) {
                    boolean z2 = !rp0Var.e;
                    rp0Var.f = true;
                    rp0Var.e = z2;
                    rp0Var.i();
                    ((qqb) view).setChecked(this.u2.e);
                    return;
                }
                return;
            }
            if (i == this.botPermissionEmojiStatus) {
                qqb qqbVar = (qqb) view;
                qqbVar.setChecked(!qqbVar.d());
                if (this.r4 > 0) {
                    getConnectionsManager().cancelRequest(this.r4, true);
                }
                TL_bots.toggleUserEmojiStatusPermission toggleuseremojistatuspermission = new TL_bots.toggleUserEmojiStatusPermission();
                toggleuseremojistatuspermission.bot = getMessagesController().o1(this.e1);
                boolean d = qqbVar.d();
                toggleuseremojistatuspermission.enabled = d;
                TLRPC.UserFull userFull2 = this.w2;
                if (userFull2 != null) {
                    userFull2.bot_can_manage_emoji_status = d;
                }
                int sendRequest = getConnectionsManager().sendRequest(toggleuseremojistatuspermission, new rp7(this, r0, (byte) 13));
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
            xx8 xx8Var = this.G6;
            if ((xx8Var == null || !xx8Var.a()) && !S1(i, view)) {
                arb arbVar = (arb) view;
                if (arbVar.d.getDrawable() != null) {
                    X2(arbVar.getImageView());
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void y3(int i) {
        SharedPreferences e1 = zg7.e1();
        if (ol.P1()) {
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
        int i = aVar.getOccupyStatusBar() ? ol.m : 0;
        int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i;
        int[] iArr = uoa.t2;
        int x = ny6.x(6.666f, ch0.h(currentActionBarHeight - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()), currentActionBarHeight);
        int g = ch0.g(i) + currentActionBarHeight + x;
        this.a6 = g;
        this.O.i1(x, g, ch0.g(this.P6), this.P6 + this.N6);
        this.b6 = ol.M(44.0f) + currentActionBarHeight;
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
            px8 px8Var = this.e;
            if (px8Var.x) {
                int size = px8Var.r.size();
                px8 px8Var2 = this.e;
                if (i < size) {
                    valueOf = px8Var2.r.get(i);
                } else {
                    int k = wt2.k(1, i, px8Var2.r);
                    if (k >= 0 && k < this.e.s.size()) {
                        valueOf = this.e.s.get(k);
                    }
                }
            } else {
                if (!px8Var.w.isEmpty()) {
                    i--;
                }
                if (i < 0 || i >= this.e.w.size()) {
                    int k2 = wt2.k(1, i, this.e.w);
                    if (k2 >= 0 && k2 < this.e.d.size()) {
                        valueOf = this.e.d.get(k2);
                        z = false;
                        if (!(valueOf instanceof ox8)) {
                            ox8 ox8Var = (ox8) valueOf;
                            ro5 parentLayout = getParentLayout();
                            ox8Var.b.run();
                            ol.g3(parentLayout, ox8Var.c);
                        } else if (valueOf instanceof mg7) {
                            es7.f(this.currentAccount).k(es7.c1, this.e.F, ((mg7) valueOf).c);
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
            if (!(valueOf instanceof ox8)) {
            }
            if (z) {
            }
        }
    }

    public final void z3(TLRPC.UserFull userFull, dy8 dy8Var, ux8 ux8Var) {
        this.w2 = userFull;
        c1b c1bVar = this.T;
        if (c1bVar != null) {
            c1bVar.set(userFull.stars_rating);
        }
        uv8 uv8Var = this.v0;
        if (uv8Var != null) {
            uv8Var.setStories(this.w2.stories);
        }
        qz8 qz8Var = this.w0;
        if (qz8Var != null) {
            qz8Var.a();
        }
        rv8 rv8Var = this.f0;
        if (rv8Var != null) {
            rv8Var.setHasStories(N2());
        }
        qw8 qw8Var = this.O;
        if (qw8Var != null) {
            qw8Var.setUserInfo(this.w2);
        }
        dy8 dy8Var2 = this.x2;
        if (dy8Var2 == null) {
            this.x2 = dy8Var;
        } else {
            dy8Var = dy8Var2;
        }
        if (dy8Var == null) {
            dy8Var = new dy8(this.currentAccount);
            this.x2 = dy8Var;
        }
        w96 w96Var = new w96(this, (byte) 22);
        if (dy8Var.c) {
            w96Var.run();
        } else {
            dy8Var.h.add(w96Var);
        }
        this.x2.b(this.w2);
        ux8 ux8Var2 = this.z2;
        if (ux8Var2 == null) {
            this.z2 = ux8Var;
        } else {
            ux8Var = ux8Var2;
        }
        boolean z = true;
        if (ux8Var == null) {
            ux8Var = ux8.c(this.currentAccount, this.w2, ux8Var);
            this.z2 = ux8Var;
            this.y2 = ux8Var != null;
        }
        if (ux8Var != null) {
            w96 w96Var2 = new w96(this, (byte) 18);
            if (ux8Var.b) {
                w96Var2.run();
            } else {
                ux8Var.h.add(w96Var2);
            }
        }
        ira iraVar = this.T0;
        if (iraVar != null) {
            TL_account.RequirementToContact O2 = getMessagesController().O2(this.e1);
            if (O2 != null && !(O2 instanceof TL_account.requirementToContactEmpty)) {
                z = false;
            }
            iraVar.Q(20, z);
            boolean o2 = o2();
            ira iraVar2 = this.T0;
            if (o2) {
                iraVar2.S(44);
            } else {
                iraVar2.u(44);
            }
        }
    }

    @Override // en6
    public final void H() {
    }

    @Override // sr5
    public final void U() {
    }

    public ProfileActivity(Bundle bundle) {
        this(bundle, null);
    }
}

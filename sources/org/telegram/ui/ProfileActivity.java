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
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public class ProfileActivity extends org.telegram.ui.ActionBar.e implements zu7, vl3, dra, lt5, ypa, bp6 {
    public static final RectF s7 = new RectF();
    public static final int t7 = bm.M(16.0f);
    public iwb A0;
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
    public xz8 B6;
    public ws5 C0;
    public wn6 C1;
    public int C2;
    public int C3;
    public int C4;
    public l61[] C5;
    public float C6;
    public int D0;
    public boolean D1;
    public ArrayList D2;
    public int D3;
    public int D4;
    public s71 D5;
    public final RectF D6;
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
    public l61 F5;
    public ni7 F6;
    public om G;
    public boolean G0;
    public boolean G1;
    public TL_bots.BotInfo G2;
    public int G3;
    public int G4;
    public final s09 G5;
    public final SparseIntArray G6;
    public om H;
    public boolean H0;
    public boolean H1;
    public TLRPC.ChannelParticipant H2;
    public int H3;
    public int H4;
    public final boolean H5;
    public int H6;
    public Drawable I;
    public boolean I0;
    public boolean I1;
    public TL_account.TL_password I2;
    public int I3;
    public int I4;
    public float I5;
    public AnimatorSet I6;
    public n63 J;
    public boolean J0;
    public byte J1;
    public TLRPC.FileLocation J2;
    public int J3;
    public int J4;
    public float J5;
    public int J6;
    public n63 K;
    public final boolean[] K0;
    public boolean K1;
    public TLRPC.FileLocation K2;
    public int K3;
    public int K4;
    public float K5;
    public int K6;
    public v1a L;
    public boolean L0;
    public boolean L1;
    public ws5 L2;
    public int L3;
    public boolean L4;
    public boolean L5;
    public boolean L6;
    public UndoView M;
    public boolean M0;
    public boolean M1;
    public final Rect M2;
    public int M3;
    public boolean M4;
    public ValueAnimator M5;
    public boolean M6;
    public e09 N;
    public boolean N0;
    public boolean N1;
    public gtb N2;
    public int N3;
    public int N4;
    public final Paint N5;
    public boolean N6;
    public by8 O;
    public boolean O0;
    public boolean O1;
    public int O2;
    public int O3;
    public int O4;
    public final nz8 O5;
    public la9 O6;
    public kbb P;
    public ImageView P0;
    public boolean P1;
    public int P2;
    public int P3;
    public int P4;
    public boolean P5;
    public final int[] P6;
    public boolean Q;
    public eua Q0;
    public float Q1;
    public int Q2;
    public int Q3;
    public int Q4;
    public final ty8 Q5;
    public float Q6;
    public cra R;
    public eua R0;
    public float R1;
    public int R2;
    public int R3;
    public boolean R4;
    public final s45 R5;
    public CharSequence R6;
    public boolean S;
    public eua S0;
    public float S1;
    public int S2;
    public int S3;
    public boolean S4;
    public e45 S5;
    public CharSequence S6;
    public t3b T;
    public eua T0;
    public float T1;
    public int T2;
    public int T3;
    public int T4;
    public e45 T5;
    public boolean T6;
    public uy8 U;
    public eua U0;
    public int U1;
    public int U2;
    public int U3;
    public final ArrayList U4;
    public float U5;
    public float U6;
    public ia9 V;
    public c8 V0;
    public float V1;
    public int V2;
    public int V3;
    public final ArrayList V4;
    public View V5;
    public float V6;
    public ia9 W;
    public c8 W0;
    public ValueAnimator W1;
    public int W2;
    public int W3;
    public byte W4;
    public int W5;
    public float W6;
    public yl5 X;
    public c8 X0;
    public boolean X1;
    public int X2;
    public int X3;
    public boolean X4;
    public int X5;
    public float X6;
    public i46 Y;
    public ImageView Y0;
    public o54 Y1;
    public int Y2;
    public int Y3;
    public boolean Y4;
    public int Y5;
    public p09 Y6;
    public pu Z;
    public c8 Z0;
    public final HashMap Z1;
    public int Z2;
    public int Z3;
    public sy8 Z4;
    public int Z5;
    public x09 Z6;
    public dy8 a;
    public bx8 a0;
    public i80 a1;
    public float a2;
    public int a3;
    public int a4;
    public View a5;
    public wm0 a6;
    public yl5 a7;
    public hf9 b;
    public si7 b0;
    public float b1;
    public float b2;
    public int b3;
    public int b4;
    public float b5;
    public final wl8 b6;
    public int b7;
    private int botPermissionBiometry;
    private int botPermissionEmojiStatus;
    private int botPermissionLocation;
    public fy8 c;
    public d39 c0;
    public int c1;
    public float c2;
    public int c3;
    public int c4;
    public int c5;
    public final vy8 c6;
    public Boolean c7;
    public d09 d;
    public t09 d0;
    public r09 d1;
    public float d2;
    public int d3;
    public int d4;
    public int d5;
    public wm0 d6;
    public TLRPC.TL_emojiStatusCollectible d7;
    public o09 e;
    public yn e0;
    public long e1;
    public float e2;
    public int e3;
    public int e4;
    public int e5;
    public mz8[] e6;
    public int e7;
    public xt1 f;
    public my8 f0;
    public long f1;
    public float f2;
    public int f3;
    public int f4;
    public long f5;
    public a19 f6;
    public boolean f7;
    public AnimatorSet g0;
    public long g1;
    public float g2;
    public int g3;
    public int g4;
    public boolean g5;
    public float g6;
    public int g7;
    public String h;
    public ih5 h0;
    public boolean h1;
    public float h2;
    public int h3;
    public int h4;
    public boolean h5;
    public int h6;
    public int h7;
    public ImageView i0;
    public long i1;
    public float i2;
    public int i3;
    public int i4;
    public String i5;
    public float i6;
    public int i7;
    public ImageView j0;
    public boolean j1;
    public float j2;
    public int j3;
    public int j4;
    public String j5;
    public final nn0 j6;
    public final r45 j7;
    public ImageView k0;
    public boolean k1;
    public ValueAnimator k2;
    public int k3;
    public int k4;
    public String k5;
    public xy8 k6;
    public final sm0 k7;
    public ImageView l0;
    public boolean l1;
    public float l2;
    public int l3;
    public int l4;
    public bm3 l5;
    public AnimatorSet l6;
    public mh0 l7;
    public f1c m0;
    public long m1;
    public float m2;
    public int m3;
    public int m4;
    public u02 m5;
    public AnimatorSet m6;
    public final Paint m7;
    public String n;
    public g19 n0;
    public boolean n1;
    public final float[] n2;
    public int n3;
    public int n4;
    public final HashSet n5;
    public float n6;
    public Drawable n7;
    public ny8 o0;
    public boolean o1;
    public boolean o2;
    public int o3;
    public int o4;
    public vz8 o5;
    public boolean o6;
    public Drawable o7;
    public g09 p0;
    public boolean p1;
    public boolean p2;
    public int p3;
    public int p4;
    public final qy8 p5;
    public final qy8 p6;
    public Drawable p7;
    public zc0 q0;
    public boolean q1;
    public boolean q2;
    public int q3;
    public int q4;
    public final zy8 q5;
    public View q6;
    public wo2 q7;
    public oy8 r;
    public mt5 r0;
    public boolean r1;
    public final Paint r2;
    public int r3;
    public int r4;
    public boolean r5;
    public int r6;
    public final int[] r7;
    public la9 s;
    public int s0;
    public boolean s1;
    public boolean s2;
    public int s3;
    public int s4;
    public kz8 s5;
    public int s6;
    public f1c t0;
    public boolean t1;
    public bs0 t2;
    public int t3;
    public int t4;
    public float t5;
    public CharSequence t6;
    public u29 u0;
    public int u1;
    public cq0 u2;
    public int u3;
    public int u4;
    public float u5;
    public boolean u6;
    public py8 v0;
    public boolean v1;
    public TLRPC.ChatFull v2;
    public int v3;
    public int v4;
    public boolean v5;
    public final ry8 v6;
    public AnimatorSet w;
    public q29 w0;
    public boolean w1;
    public TLRPC.UserFull w2;
    public int w3;
    public int w4;
    public boolean w5;
    public float[] w6;
    public Drawable x;
    public View x0;
    public boolean x1;
    public d19 x2;
    public int x3;
    public int x4;
    public ImageReceiver x5;
    public float x6;
    public Drawable y;
    public final ky8 y0;
    public int y1;
    public boolean y2;
    public int y3;
    public int y4;
    public FrameLayout y5;
    public float y6;
    public final Paint z0;
    public boolean z1;
    public u09 z2;
    public int z3;
    public int z4;
    public FrameLayout[] z5;
    public final float[] z6;

    public ProfileActivity(Bundle bundle, cra craVar) {
        super(bundle);
        this.h = null;
        this.n = null;
        this.x0 = null;
        this.y0 = new ky8(this, (byte) 0);
        this.z0 = new Paint(1);
        this.K0 = new boolean[1];
        this.b1 = 1.0f;
        this.C1 = new wn6();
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
        this.p5 = new qy8(this, (byte) 0);
        this.q5 = new zy8(this);
        this.G5 = new s09();
        this.H5 = bna.n;
        this.N5 = new Paint();
        this.O5 = new nz8(this);
        this.Q5 = new ty8(this);
        this.R5 = new s45();
        this.b6 = new wl8(this, b);
        this.c6 = new vy8(this);
        this.i6 = 1.0f;
        this.j6 = new nn0(0, new cx8(this, (byte) 8), t63.h, 380L, true);
        this.p6 = new qy8(this, (byte) 1);
        this.v6 = new ry8(this, b);
        this.w6 = null;
        this.z6 = new float[2];
        this.D6 = new RectF();
        this.G6 = new SparseIntArray();
        this.I6 = null;
        this.J6 = -1;
        this.P6 = new int[3];
        this.Q6 = -1.0f;
        r45 r45Var = new r45();
        this.j7 = r45Var;
        sm0 sm0Var = new sm0(r45Var, r45Var, r45Var);
        this.k7 = sm0Var;
        this.m7 = new Paint();
        this.r7 = new int[7];
        this.R = craVar;
        sm0Var.g = new ug9(0, false);
    }

    public static void E3(int i, View view) {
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

    public static void F3(eua euaVar, boolean z, boolean z2) {
        if (js8.A(euaVar)) {
            euaVar.Y(z, z2);
        } else if (euaVar != null) {
            euaVar.setVisibility(z ? 0 : 8);
        }
    }

    public static void K1(View view, Canvas canvas, RectF rectF, ViewGroup viewGroup) {
        if (view == null || view.getVisibility() != 0 || view.getAlpha() <= 0.0f) {
            return;
        }
        RectF rectF2 = s7;
        if (prc.c(view, viewGroup, rectF2) && RectF.intersects(rectF2, rectF)) {
            dm0.b(new us0(view, (byte) 7), canvas, rectF, view, viewGroup, (int) (view.getAlpha() * 255.0f));
        }
    }

    public static SpannableStringBuilder U1(String str, int i, iwb iwbVar) {
        int w0 = nwb.w0(i, iwbVar);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        fz8 fz8Var = new fz8(9);
        fz8Var.w = str;
        if (fz8Var.c != null) {
            fz8Var.c = null;
            fz8Var.a();
        }
        fz8Var.f = w0;
        fz8Var.n = false;
        spannableStringBuilder.setSpan(fz8Var, 0, spannableStringBuilder.length(), 0);
        xi4[] xi4VarArr = (xi4[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), xi4.class);
        if (xi4VarArr != null) {
            for (xi4 xi4Var : xi4VarArr) {
                xi4Var.getClass();
                xi4Var.f = nwb.w0(i, iwbVar);
                xi4Var.r = i;
                xi4Var.s = iwbVar;
                xi4Var.n = true;
            }
        }
        return spannableStringBuilder;
    }

    public static void W2(String str, StringBuilder sb) {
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

    public static ProfileActivity a3(long j) {
        Bundle bundle = new Bundle();
        if (j >= 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        return new ProfileActivity(bundle, null);
    }

    public static void w3(Activity activity, boolean z) {
        if (activity == null) {
            return;
        }
        de deVar = new de(3, null, activity);
        deVar.j0 = false;
        deVar.show();
        Utilities.e.b(new ox6((Object) deVar, z, (Object) activity, (byte) 17));
    }

    public static void z2(View view) {
        if (view instanceof RecyclerView) {
            view.invalidate();
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                z2(viewGroup.getChildAt(i));
            }
        }
    }

    public static void z3(FrameLayout frameLayout, float f) {
        frameLayout.animate().cancel();
        frameLayout.setTranslationY(t7 * f);
        frameLayout.setAlpha(1.0f - f);
        frameLayout.setVisibility(f < 1.0f ? 0 : 4);
    }

    public final boolean A2() {
        if (this.F2 != null) {
            return getMessagesController().m2(this.F2);
        }
        xi7 messagesController = getMessagesController();
        TLRPC.UserFull userFull = this.w2;
        messagesController.getClass();
        return xi7.Q2(userFull);
    }

    public final void A3(float f) {
        this.g6 = f;
        a19 a19Var = this.f6;
        if (a19Var != null) {
            a19Var.c(f);
        }
        g4();
    }

    @Override // bp6
    public final v45 B() {
        return getBaseSimpleGlass().f();
    }

    public final boolean B2(ca2 ca2Var) {
        u02 u02Var = this.m5;
        if (((u02Var instanceof kw1) && !((kw1) u02Var).x4) || !(ca2Var.getSubtitleTextView() instanceof qua)) {
            return false;
        }
        return !TextUtils.equals(((qua) ca2Var.getSubtitleTextView()).getText() != null ? r3.toString() : null, this.r.getText() != null ? this.r.getText().toString() : null);
    }

    public final void B3(TLRPC.ChatFull chatFull) {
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
        by8 by8Var = this.O;
        if (by8Var != null) {
            by8Var.setChatInfo(this.v2);
        }
        ny8 ny8Var = this.o0;
        if (ny8Var != null && !this.q1) {
            ny8Var.setChatInfo(this.v2);
        }
        py8 py8Var = this.v0;
        if (py8Var != null && (chatFull3 = this.v2) != null) {
            py8Var.setStories(chatFull3.stories);
        }
        q29 q29Var = this.w0;
        if (q29Var != null) {
            q29Var.c();
        }
        my8 my8Var = this.f0;
        if (my8Var != null) {
            my8Var.setHasStories(X2());
        }
        a2();
        if (this.f1 != 0) {
            boolean z = o21.a;
            boolean z2 = (getMessagesController().O3() || (chatFull2 = this.v2) == null || !chatFull2.stargifts_available) ? false : true;
            this.T0.Q(38, z2);
            bx8 bx8Var = this.a0;
            if (bx8Var != null) {
                bx8Var.o(3, z2);
            }
        }
    }

    public final boolean C2() {
        return (this.r0 == null || this.s1) ? false : true;
    }

    public final void C3(TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible) {
        TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2;
        if (this.Z == null || (tL_emojiStatusCollectible2 = this.d7) == tL_emojiStatusCollectible) {
            return;
        }
        if (tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible == null || tL_emojiStatusCollectible2.collectible_id != tL_emojiStatusCollectible.collectible_id) {
            this.d7 = tL_emojiStatusCollectible;
            yl5 yl5Var = this.a7;
            byte b = 1;
            if (yl5Var != null) {
                yl5Var.f(true);
            }
            if (tL_emojiStatusCollectible == null || TextUtils.isEmpty(tL_emojiStatusCollectible.slug)) {
                return;
            }
            this.c7 = null;
            this.a7 = new yl5(getParentActivity(), 3);
            this.b7 = nwb.v(tL_emojiStatusCollectible.center_color | (-16777216), nwb.r1(0.5f, tL_emojiStatusCollectible.pattern_color | (-16777216)));
            this.a7.setPadding(bm.M(4.0f), 0, bm.M(4.0f), bm.M(2.0f));
            this.a7.k(nwb.r1(0.5f, tL_emojiStatusCollectible.text_color | (-16777216)));
            this.Z.addView(this.a7, k1f.c(24.0f, -1));
            this.a7.v(9.33f);
            yl5 yl5Var2 = this.a7;
            Typeface o = bm.o();
            yl5Var2.I.x(o);
            yl5Var2.K.setTypeface(o);
            this.a7.u(tL_emojiStatusCollectible.title);
            yl5 yl5Var3 = this.a7;
            yl5Var3.d = -1L;
            yl5Var3.n(5.66f, 2.66f, 5.66f, 2.66f);
            yl5 yl5Var4 = this.a7;
            yl5Var4.getClass();
            yl5Var4.E = bm.O(4.0f);
            yl5Var4.F = bm.O(2.66f);
            this.a7.s();
            this.a7.r(16.0f);
            this.a7.w();
            this.a7.setOnClickListener(new rx8(this, tL_emojiStatusCollectible.slug, b));
            if (this.Q1 < bm.M(82.0f)) {
                this.c7 = Boolean.FALSE;
                this.a7.setAlpha(0.0f);
            }
            U3();
            yl5 yl5Var5 = this.a7;
            Objects.requireNonNull(yl5Var5);
            bm.g3(new oh(yl5Var5, (byte) 7), 6000L);
        }
    }

    public final void D1() {
        dy8 dy8Var = this.a;
        if (dy8Var != null) {
            lxb.c0(dy8Var, true);
            by8 by8Var = this.O;
            byte b = 12;
            if (by8Var != null && by8Var.getParent() != this.a) {
                lxb.c0(this.O, true);
                bm.d0(this.O, new jn0(b));
            }
            bm.e0(this.a, new jn0(b));
            this.a.invalidate();
            xt1 xt1Var = this.f;
            if (xt1Var != null) {
                xt1Var.setTextColor(this.X5);
            }
            oy8 oy8Var = this.r;
            if (oy8Var != null) {
                oy8Var.setTextColor(this.Y5);
            }
            W3();
            g4();
            t4();
            by8 by8Var2 = this.O;
            if (by8Var2 != null) {
                gpa gpaVar = by8Var2.L0;
                if (gpaVar != null) {
                    gpaVar.updateColors();
                }
                cpa cpaVar = by8Var2.U0;
                if (cpaVar != null) {
                    cpaVar.updateColors();
                }
                em3 em3Var = by8Var2.S0;
                if (em3Var != null) {
                    em3Var.invalidate();
                }
            }
            if (this.P5 != isLightStatusBar()) {
                this.P5 = !this.P5;
                dv7.e().k(dv7.w4, Boolean.TRUE);
            }
        }
    }

    public final void D2() {
        boolean z;
        TLRPC.Document document;
        if (this.b0 == null) {
            if (MediaController.z().R0 != null && MediaController.z().R0.a == this.currentAccount && MediaController.z().R0.b == a()) {
                this.b0 = MediaController.z().R0;
            } else {
                si7 si7Var = new si7(this.currentAccount, a());
                this.b0 = si7Var;
                TLRPC.UserFull userFull = this.w2;
                if (userFull != null && (document = userFull.saved_music) != null) {
                    ArrayList arrayList = si7Var.c;
                    arrayList.clear();
                    si7Var.b();
                    arrayList.add(0, si7Var.d(document));
                }
            }
        }
        if (this.b0.c.isEmpty()) {
            return;
        }
        if (MediaController.z().R0 == this.b0 && MediaController.z().H((pa7) this.b0.c.get(0))) {
            z = true;
        } else {
            MediaController.z().k();
            z = false;
        }
        MediaController.z().R0 = this.b0;
        MediaController.z().S0.clear();
        MediaController.z().S0.addAll(this.b0.c);
        if (!z) {
            MediaController.z().V((pa7) this.b0.c.get(0));
        }
        showDialog(new q30(getParentActivity(), this.A0));
    }

    public final void D3(boolean z) {
        Drawable t = this.f0.getImageReceiver().t();
        String str = null;
        if (t instanceof zlc) {
            this.f0.w(null, null, t);
            return;
        }
        if (t instanceof fn) {
            fn fnVar = (fn) t;
            this.f0.w(null, null, fnVar);
            if (z) {
                fnVar.f(this.f0);
                return;
            }
            return;
        }
        ws5 D = this.o0.D(0);
        if (D != null && D.p == 2) {
            str = "avatar";
        }
        this.f0.w(D, str, t);
    }

    public final void E1() {
        org.telegram.ui.ActionBar.a aVar;
        if (this.O == null || (aVar = this.actionBar) == null) {
            return;
        }
        int i = aVar.getOccupyStatusBar() ? bm.m : 0;
        int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i;
        int[] iArr = kra.y2;
        int x = j07.x(6.666f, nh0.h(currentActionBarHeight - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()), currentActionBarHeight);
        this.r6 = nh0.g(i) + currentActionBarHeight + x;
        boolean z = this.H5;
        if (z) {
            this.O.setPagesBackground(new so4((Object) this, (byte) 29));
        }
        this.O.m1(x, this.r6, nh0.g(this.i7), this.i7 + this.g7);
        if (!z) {
            currentActionBarHeight += bm.M(44.0f);
        }
        this.s6 = currentActionBarHeight;
        e4();
        M1();
    }

    public final void E2(float f, float f2, int i) {
        byte b = 0;
        switch (i) {
            case 0:
                boolean z = this.q1;
                if (!z) {
                    if (this.e1 == 0) {
                        if (this.f1 != 0) {
                            if (!we2.c0(getMessagesController().M0(Long.valueOf(this.f1)))) {
                                if (!b2()) {
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", this.f1);
                                    if (getMessagesController().C(bundle, this, null, null)) {
                                        presentFragment(new kw1(bundle), false);
                                        break;
                                    }
                                }
                            } else {
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", this.f1);
                                if (getMessagesController().C(bundle2, this, null, null)) {
                                    presentFragment(new kw1(bundle2), false);
                                    break;
                                }
                            }
                        }
                    } else {
                        l3();
                        break;
                    }
                } else if (z) {
                    b2();
                    break;
                }
                break;
            case 1:
                f3(this.a0, f, f2, true);
                break;
            case 2:
                m3();
                break;
            case 3:
                d3();
                break;
            case 4:
                g3();
                break;
            case 5:
            case 10:
            case 11:
                c3(false);
                break;
            case 6:
                c3(true);
                break;
            case 7:
                e3(true);
                break;
            case 8:
                tj9.A0(a(), this);
                break;
            case 9:
                V2(false);
                break;
            case 12:
                getMessagesController().a4.edit().putBoolean("story_keep", true).apply();
                de deVar = new de(3, this.A0, getParentActivity());
                deVar.r(200L);
                xi7.s1(this.currentAccount).O1().j(a(), new u75(this, deVar, (byte) 23), true, this.A0);
                break;
            case 13:
                b3(true);
                break;
            case 14:
                i3();
                break;
            case 15:
                TLRPC.User f3 = getUserConfig().f();
                if (f3 != null) {
                    wz5 K = wz5.K(this, this.a0);
                    K.w = false;
                    K.i = (byte) 3;
                    K.b(R.drawable.msg_qrcode, kh6.M0(2131746166, null), new sb6(this, (byte) 26), false);
                    K.b(R.drawable.msg_copy, kh6.M0(2131746344, null), new xx8(f3, b), false);
                    K.b(R.drawable.msg_edit, kh6.M0(2131746286, null), new sb6(this, (byte) 27), false);
                    K.o0 = true;
                    K.d0(f - bm.M(8.0f), this.a0.getMeasuredHeight() - bm.M(16.0f));
                    K.c0();
                    break;
                }
                break;
            case 16:
                presentFragment(new UserInfoActivity());
                break;
            case 17:
                presentFragment(new tja(null));
                break;
        }
    }

    public final int F1(int i, Boolean bool) {
        if (this.F6 == null) {
            return i;
        }
        int w0 = nwb.w0(nwb.s8, this.A0);
        int f = vo2.f(0.5f, this.F6.m(nwb.I.o()), this.F6.n(nwb.I.o()));
        if (nwb.e1(w0)) {
            return nwb.C(nwb.I.o(), w0, f, i, (bool == null || bool.booleanValue()) ? f : nwb.r1(0.7f, f));
        }
        return (bool == null || bool.booleanValue()) ? f : nwb.a(-0.2f, 0.2f, nwb.r1(0.7f, f));
    }

    public final /* synthetic */ void F2(Context context, long j, TL_payments.connectedBotStarRef connectedbotstarref) {
        int i = this.currentAccount;
        if (connectedbotstarref == null) {
            yh1.J0(context, i, this.w2.starref_program, getUserConfig().e(), this.A0, false);
        } else {
            yh1.K0(context, i, connectedbotstarref, j, this.A0);
        }
    }

    @Override // vl3
    public final boolean G() {
        return false;
    }

    public final void G1() {
        int f;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar == null || this.f == null || this.d1 == null || this.T0 == null || this.Q0 == null || this.R0 == null || this.S0 == null || this.p0 == null) {
            return;
        }
        Float valueOf = Float.valueOf(this.n6);
        qy8 qy8Var = this.p6;
        qy8Var.getClass();
        qy8Var.a(aVar, valueOf);
        if (this.n6 > 0.0f || this.l2 <= 0.0f) {
            return;
        }
        xt1 xt1Var = this.f;
        int i = -1;
        if (this.F6 != null) {
            f = -1;
        } else {
            f = vo2.f(this.l2, nwb.w0(nwb.ki, this.A0), -1);
        }
        xt1Var.setTextColor(f);
        org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
        if (this.F6 == null) {
            i = vo2.f(this.l2, nwb.w0(nwb.v8, this.A0), -1);
        }
        aVar2.L(i, false);
    }

    public final void G2(Boolean bool) {
        long j = this.e1;
        if (j == 0) {
            long j2 = this.f1;
            j = j2 != 0 ? -j2 : this.i1;
        }
        long j3 = j;
        boolean booleanValue = bool.booleanValue();
        int i = this.currentAccount;
        if (booleanValue) {
            xi7.s1(i).U(this.f5, j3);
        } else {
            xi7.s1(i).f0(this.f5, this.e5, j3);
        }
        this.e5 = 0;
        j4(false, false);
        l31 l31Var = new l31(getParentActivity(), this.A0);
        l31Var.h(R.raw.chats_infotip, new String[0]);
        l31Var.b.setText(kh6.M0(2131746070, null));
        m41.b0(this).b(l31Var, 1500).j();
    }

    public final void G3(vz8 vz8Var) {
        if (this.o5 == vz8Var) {
            return;
        }
        this.o5 = vz8Var;
        bm.e0(this.a, new hx8(this, (byte) 0));
    }

    public final void H1() {
        if (this.w6 != null) {
            ValueAnimator valueAnimator = this.k2;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.k2.cancel();
            }
            float l = Utilities.l(this.Q1 / this.F1);
            if (l > 0.0f) {
                float f = (l - 0.5f) / 0.5f;
                float translationY = this.actionBar.getTranslationY() + (((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + (this.actionBar.getOccupyStatusBar() ? bm.m : 0)) - bm.M(21.0f));
                this.c2 = bm.U1(0.42f, this.w6[0], l);
                this.a2 = bm.U1(this.C6, this.w6[1], l);
                this.b2 = bm.U1(translationY, this.w6[2], l);
                this.d2 = bm.U1(this.w6[11], 0.0f, l);
                this.Y.setScaleX(this.c2);
                this.Y.setScaleY(this.c2);
                this.Y.setTranslationX(this.a2);
                this.Y.setTranslationY(this.b2);
                t3b t3bVar = this.T;
                if (t3bVar != null) {
                    t3bVar.setAlpha(l);
                }
                this.f0.setAlpha(1.0f);
                this.Y.setAlpha(1.0f);
                py8 py8Var = this.v0;
                if (py8Var != null) {
                    py8Var.invalidate();
                }
                q29 q29Var = this.w0;
                if (q29Var != null) {
                    q29Var.h = bm.U1(0.0f, this.w6[4], f);
                    this.w0.n = bm.U1(0.0f, this.w6[5], l);
                    q29 q29Var2 = this.w0;
                    q29Var2.r = true;
                    q29Var2.invalidate();
                }
                p09 p09Var = this.Y6;
                if (p09Var != null) {
                    p09Var.setAlpha((int) bm.U1(0.0f, this.w6[6], l));
                }
                float M = (((this.c2 * 100.0f) / 42.0f) * bm.M(42.0f)) - bm.M(42.0f);
                this.i0.setTranslationX(this.Y.getX() + bm.M(16.0f) + M);
                this.i0.setTranslationY(this.Y.getY() + bm.M(-10.0f) + M);
                this.j0.setTranslationX(this.Y.getX() + bm.M(28.0f) + M);
                this.j0.setTranslationY(this.Y.getY() + bm.M(26.5f) + M);
                this.k0.setTranslationX(this.Y.getX() + bm.M(28.0f) + M);
                this.k0.setTranslationY(this.Y.getY() + bm.M(24.0f) + M);
                this.l0.setTranslationX(this.Y.getX() + bm.M(28.0f) + M);
                this.l0.setTranslationY(this.Y.getY() + bm.M(24.0f) + M);
                float U1 = bm.U1(s2(0), this.w6[7], l);
                float floor = ((float) Math.floor(this.actionBar.getTranslationY() + (((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + (this.actionBar.getOccupyStatusBar() ? bm.m : 0)) - (bm.p * 21.0f)))) + bm.M(1.3f);
                float O = bm.O(22.7f) + floor;
                this.f2 = bm.U1(floor, this.w6[8], l);
                this.h2 = bm.U1(O, this.w6[9], l);
                float M2 = (this.C6 - bm.M(109.0f)) + bm.M(48.0f);
                float U12 = bm.U1(t2(M2, 0, this.f), this.w6[12], l);
                float U13 = bm.U1(t2(M2 + this.u5, 1, this.r) - this.u5, this.w6[13], l);
                this.f.setTranslationX(U12);
                this.f.setTranslationY(this.f2);
                this.r.setTranslationX(this.u5 + U13);
                this.r.setTranslationY(this.h2);
                this.e2 = U12;
                this.g2 = U13;
                this.f.setScaleX(U1);
                this.f.setScaleY(U1);
                float U14 = bm.U1(s2(1), 1.0f, l);
                this.r.setScaleX(U14);
                this.r.setScaleY(U14);
                U3();
                a4(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? bm.m : 0));
                Z2((int) this.w6[10], l, true);
                bx8 bx8Var = this.a0;
                if (bx8Var != null) {
                    bx8Var.setAlpha(bm.U1(0.0f, this.w6[3], f));
                }
            }
        }
    }

    public final void H2(ri2[] ri2VarArr) {
        TLRPC.TL_messages_reportReaction tL_messages_reportReaction = new TLRPC.TL_messages_reportReaction();
        tL_messages_reportReaction.user_id = getMessagesController().o1(this.e1);
        tL_messages_reportReaction.peer = getMessagesController().j1(this.f5);
        tL_messages_reportReaction.id = this.e5;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_reportReaction, new wg2((byte) 4));
        ri2 ri2Var = ri2VarArr[0];
        if (ri2Var != null && ri2Var.b()) {
            getMessagesController().d0(-this.f5, getMessagesController().X1(Long.valueOf(this.e1)));
        }
        this.e5 = 0;
        j4(false, false);
        m41.b0(this).E(this.A0).j();
    }

    public final void H3(CharSequence charSequence) {
        this.t6 = charSequence;
        n4();
    }

    public final float I1() {
        return Utilities.l((this.Q1 - d2()) / o2());
    }

    public final void I2(Context context, long j, View view, int i, float f, float f2) {
        TLRPC.User X1;
        d09 d09Var;
        if (getParentActivity() != null) {
            this.a.G0();
            if (i == this.T3) {
                TLRPC.User X12 = getMessagesController().X1(Long.valueOf(this.e1));
                TLRPC.UserFull userFull = this.w2;
                if (userFull != null && userFull.starref_program != null) {
                    long e = getUserConfig().e();
                    tu0.g(this.currentAccount).f(getParentActivity(), e, this.e1, new bdc((Object) this, (Object) context, e, (byte) 7));
                    return;
                } else {
                    if (X12 == null || !X12.bot_can_edit) {
                        return;
                    }
                    presentFragment(new fc(this.e1));
                    return;
                }
            }
            byte b = 1;
            if (i == this.R3) {
                boolean z = !getMessagesController().p2(j, this.g1, null);
                getNotificationsController().G(j, this.g1, z);
                m41.A(this, z, null).j();
                Z3();
                int i2 = this.R3;
                if (i2 < 0 || (d09Var = this.d) == null) {
                    return;
                }
                d09Var.g(i2);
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
                iw2 iw2Var = new iw2(bundle, this.A0);
                iw2Var.P = new yx8(this, X13);
                presentFragment(iw2Var);
                return;
            }
            if (i == this.X3) {
                TextView textView = (TextView) dk.f0(getParentActivity(), kh6.M0(2131751466, null), kh6.M0(2131751550, null), kh6.M0(2131751549, null), kh6.M0(2131751556, null), new hx8(this, b), this.A0, false).d(-1);
                if (textView != null) {
                    lxb.X(textView, nwb.q7, null);
                    return;
                }
                return;
            }
            byte b2 = 9;
            byte b3 = 2;
            if (i == this.Y3) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.A0, getParentActivity());
                String M0 = kh6.M0(2131745875, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = kh6.M0(2131745896, null);
                TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(-this.f5));
                ri2[] ri2VarArr = new ri2[1];
                if (M02 != null && we2.w(2, M02)) {
                    LinearLayout linearLayout = new LinearLayout(getParentActivity());
                    linearLayout.setOrientation(1);
                    ri2 ri2Var = new ri2(1, this.A0, getParentActivity());
                    ri2VarArr[0] = ri2Var;
                    ri2Var.setBackgroundDrawable(nwb.M0(false));
                    ri2VarArr[0].e(kh6.M0(2131753712, null), "", true, false, false);
                    ri2VarArr[0].setPadding(kh6.a0 ? bm.M(16.0f) : bm.M(8.0f), 0, kh6.a0 ? bm.M(8.0f) : bm.M(16.0f), 0);
                    linearLayout.addView(ri2VarArr[0], k1f.o(-1, -2));
                    ri2VarArr[0].setOnClickListener(new df(ri2VarArr, (byte) 4));
                    alertDialog$Builder.n(linearLayout);
                }
                alertDialog$Builder.j(kh6.M0(2131745894, null), new gg8((Object) this, (Object) ri2VarArr, (byte) 12));
                alertDialog$Builder.g(kh6.M0(2131752563, null), new mc8(b2));
                TextView textView2 = (TextView) alertDialog$Builder.o().d(-1);
                if (textView2 != null) {
                    lxb.X(textView2, nwb.q7, null);
                    return;
                }
                return;
            }
            if (i == this.u4) {
                Bundle bundle2 = new Bundle();
                bundle2.putInt("chat_id", (int) (this.i1 & 4294967295L));
                presentFragment(new nr5(bundle2));
                return;
            }
            if (i == this.t4) {
                showDialog(dk.S(getParentActivity(), this.E2, this.A0).a);
                return;
            }
            if (i == this.O3) {
                f3(view, f, f2, false);
                return;
            }
            if (i == this.O4) {
                getMessagesController().u5(null, this.e1);
                if (m41.a(this)) {
                    m41.d(this, false).j();
                    return;
                }
                return;
            }
            if (i == this.b4) {
                sr0.a(this, this.currentAccount, getMessagesController().X1(Long.valueOf(this.e1)));
                return;
            }
            if (i == this.d4) {
                try {
                    this.actionBar.getActionBarMenuOnItemClick().b(9);
                    return;
                } catch (Exception e2) {
                    mf4.g(e2, true);
                    return;
                }
            }
            if (i == this.V3) {
                i3();
                return;
            }
            if (i == this.W3) {
                tj9.A0(a(), this);
                return;
            }
            if (i >= this.x4 && i < this.y4) {
                boolean isEmpty = this.D2.isEmpty();
                TLRPC.ChatFull chatFull = this.v2;
                g(!isEmpty ? chatFull.participants.participants.get(((Integer) this.D2.get(i - this.x4)).intValue()) : chatFull.participants.participants.get(i - this.x4), false, false, view);
                return;
            }
            if (i == this.z4) {
                j3();
                return;
            }
            if (i == this.M3) {
                q3(f, f2, i, view);
                return;
            }
            if (i == this.o4) {
                if (this.F2 != null) {
                    showDialog(new xq2(this, this.F2.linked_community_id, null, null));
                    return;
                } else {
                    if (this.e1 == 0 || (X1 = getMessagesController().X1(Long.valueOf(this.e1))) == null) {
                        return;
                    }
                    showDialog(new xq2(this, X1.linked_community_id, null, null));
                    return;
                }
            }
            if (i == this.J3) {
                if (this.v2.location instanceof TLRPC.TL_channelLocation) {
                    qi6 qi6Var = new qi6(5);
                    long j2 = this.f1;
                    TLRPC.TL_channelLocation tL_channelLocation = (TLRPC.TL_channelLocation) this.v2.location;
                    qi6Var.m0 = -j2;
                    qi6Var.H0 = tL_channelLocation;
                    presentFragment(qi6Var);
                    return;
                }
                return;
            }
            if (i == this.P4) {
                e3(false);
                return;
            }
            if (i == this.A4) {
                Bundle bundle3 = new Bundle();
                bundle3.putLong("chat_id", this.f1);
                bundle3.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                ai2 ai2Var = new ai2(bundle3);
                ai2Var.B0(this.v2);
                presentFragment(ai2Var);
                return;
            }
            if (i == this.B4) {
                presentFragment(new zv0(this.f1));
                return;
            }
            if (i == this.C4) {
                Bundle bundle4 = new Bundle();
                bundle4.putLong("chat_id", this.f1);
                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                ai2 ai2Var2 = new ai2(bundle4);
                ai2Var2.B0(this.v2);
                presentFragment(ai2Var2);
                return;
            }
            if (i == this.D4) {
                this.S0.performClick();
                return;
            }
            if (i == this.E4) {
                presentFragment(new ju0(0, this.e1));
                return;
            }
            if (i == this.F4) {
                presentFragment(new ju0(1, this.e1));
                return;
            }
            if (i == this.G4) {
                Bundle bundle5 = new Bundle();
                bundle5.putLong("chat_id", this.f1);
                bundle5.putBoolean("start_from_monetization", true);
                presentFragment(new hab(bundle5));
                return;
            }
            if (i == this.J4) {
                Bundle bundle6 = new Bundle();
                bundle6.putLong("chat_id", this.f1);
                bundle6.putInt(TeXSymbolParser.TYPE_ATTR, 0);
                ai2 ai2Var3 = new ai2(bundle6);
                ai2Var3.B0(this.v2);
                presentFragment(ai2Var3);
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
                presentFragment(new je6());
                return;
            }
            if (i == this.o3) {
                presentFragment(new SessionsActivity(0));
                return;
            }
            if (i == this.r3) {
                showDialog(dk.R(this, this.A0));
                return;
            }
            if (i == this.s3) {
                v11.u(getParentActivity(), kh6.M0(2131743826, null));
                return;
            }
            if (i == this.t3) {
                v11.u(getParentActivity(), kh6.M0(2131746449, null));
                return;
            }
            if (i == this.w3) {
                w3(getParentActivity(), false);
                return;
            }
            if (i == this.x3) {
                w3(getParentActivity(), true);
                return;
            }
            if (i == this.y3) {
                mf4.a();
                return;
            }
            if (i == this.z3) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, this.A0, getParentActivity());
                    String M03 = kh6.M0(2131754105, null);
                    de deVar2 = alertDialog$Builder2.a;
                    deVar2.U = M03;
                    deVar2.S = kh6.M0(R.string.AppName, null);
                    alertDialog$Builder2.j(kh6.M0(2131747497, null), new cx8(this, b3));
                    alertDialog$Builder2.g(kh6.M0(2131752563, null), null);
                    showDialog(deVar2);
                    return;
                }
                return;
            }
            if (i == this.h3) {
                presentFragment(new LanguageSelectActivity());
                return;
            }
            if (i == this.W2) {
                presentFragment(new gg1(null));
                return;
            }
            if (i == this.X2) {
                presentFragment(new UserInfoActivity());
                return;
            }
            if (i == this.U2) {
                presentFragment(new w8(3));
                return;
            }
            if (i == this.P2) {
                i3();
                return;
            }
            if (i == this.f4) {
                presentFragment(new PremiumPreviewFragment(0, "settings"));
                return;
            }
            if (i == this.g4) {
                presentFragment(new y7b());
                return;
            }
            if (i == this.h4) {
                presentFragment(new gqb());
                return;
            }
            if (i == this.i4) {
                presentFragment(new PremiumPreviewFragment(1, "settings"));
                return;
            }
            if (i == this.j4) {
                d25.a1(false, yk0.a(this.currentAccount).b());
                return;
            }
            if (i == this.botPermissionLocation) {
                bs0 bs0Var = this.t2;
                if (bs0Var != null) {
                    bs0Var.k(!bs0Var.f(), new kk8(this, view, (byte) 21));
                    return;
                }
                return;
            }
            if (i == this.botPermissionBiometry) {
                cq0 cq0Var = this.u2;
                if (cq0Var != null) {
                    boolean z2 = !cq0Var.e;
                    cq0Var.f = true;
                    cq0Var.e = z2;
                    cq0Var.i();
                    ((gtb) view).setChecked(this.u2.e);
                    return;
                }
                return;
            }
            if (i == this.botPermissionEmojiStatus) {
                gtb gtbVar = (gtb) view;
                gtbVar.setChecked(!gtbVar.d());
                if (this.r4 > 0) {
                    getConnectionsManager().cancelRequest(this.r4, true);
                }
                TL_bots.toggleUserEmojiStatusPermission toggleuseremojistatuspermission = new TL_bots.toggleUserEmojiStatusPermission();
                toggleuseremojistatuspermission.bot = getMessagesController().o1(this.e1);
                boolean d = gtbVar.d();
                toggleuseremojistatuspermission.enabled = d;
                TLRPC.UserFull userFull2 = this.w2;
                if (userFull2 != null) {
                    userFull2.bot_can_manage_emoji_status = d;
                }
                int sendRequest = getConnectionsManager().sendRequest(toggleuseremojistatuspermission, new qr7(this, r0, (byte) 13));
                this.r4 = sendRequest;
                int[] iArr = {sendRequest};
                return;
            }
            if (i == this.P3) {
                this.R4 = !this.R4;
                t3();
                view.requestLayout();
                this.d.g(this.P3);
                int i3 = this.J6;
                if (i3 >= 0) {
                    this.c.g1(i3, this.K6 - this.a.getPaddingTop());
                    return;
                }
                return;
            }
            if (i == this.Q3) {
                n3(false);
                return;
            }
            if (i == this.R2) {
                if (this.w2 != null) {
                    Bundle bundle7 = new Bundle();
                    bundle7.putLong("chat_id", this.w2.personal_channel_id);
                    presentFragment(new kw1(bundle7));
                    return;
                }
                return;
            }
            if (i != this.V2) {
                if (i == this.I3) {
                    X1(i, view);
                    return;
                } else {
                    q3(f, f2, i, view);
                    return;
                }
            }
            x09 x09Var = this.Z6;
            if ((x09Var == null || !x09Var.a()) && !Y1(i, view)) {
                qtb qtbVar = (qtb) view;
                if (qtbVar.d.getDrawable() != null) {
                    h3(qtbVar.getImageView());
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void I3(int i) {
        SharedPreferences e1 = xi7.e1();
        if (bm.R1()) {
            return;
        }
        this.K1 = i != 0;
        this.L1 = i != 0;
        r4();
        if (e1.getBoolean("view_animations", true)) {
            this.J1 = i;
        } else if (i == 2) {
            this.n1 = true;
        }
    }

    @Override // lt5
    public final void J(float f) {
        ih5 ih5Var = this.h0;
        if (ih5Var == null) {
            return;
        }
        ih5Var.setProgress(f);
        this.o0.O(this.L2, f);
    }

    public final void J1() {
        this.b2 = this.actionBar.getTranslationY() + ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? bm.m : 0)) - bm.M(21.0f));
        this.c2 = 1.38f;
        this.d2 = 0.0f;
        c2();
        r3();
        Z2(0, 1.0f, true);
        this.e2 = (this.a.getMeasuredWidth() / 2.0f) - (((this.f.getExactWidth() * 1.12f) * 0.5f) + ((FrameLayout.LayoutParams) this.f.getLayoutParams()).leftMargin);
        this.g2 = (this.a.getMeasuredWidth() / 2.0f) - ((this.r.getExactWidth() * 0.5f) + (((FrameLayout.LayoutParams) this.r.getLayoutParams()).leftMargin + (this.v5 ? 0 : this.r.getPaddingLeft())));
        this.V6 = this.v5 ? 0.0f : this.r.getPaddingLeft();
        if (this.J1 != 2) {
            this.v0.setAlpha(1.0f);
        }
        this.Y.setAlpha(1.0f);
        this.f0.setAlpha(1.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void J2(int i) {
        boolean z;
        if (i >= 0) {
            Object valueOf = Integer.valueOf(this.U2);
            o09 o09Var = this.e;
            if (o09Var.x) {
                int size = o09Var.r.size();
                o09 o09Var2 = this.e;
                if (i < size) {
                    valueOf = o09Var2.r.get(i);
                } else {
                    int j = lu2.j(1, i, o09Var2.r);
                    if (j >= 0 && j < this.e.s.size()) {
                        valueOf = this.e.s.get(j);
                    }
                }
            } else {
                if (!o09Var.w.isEmpty()) {
                    i--;
                }
                if (i < 0 || i >= this.e.w.size()) {
                    int j2 = lu2.j(1, i, this.e.w);
                    if (j2 >= 0 && j2 < this.e.d.size()) {
                        valueOf = this.e.d.get(j2);
                        z = false;
                        if (!(valueOf instanceof n09)) {
                            n09 n09Var = (n09) valueOf;
                            jq5 parentLayout = getParentLayout();
                            n09Var.b.run();
                            bm.i3(parentLayout, n09Var.c);
                        } else if (valueOf instanceof ki7) {
                            dv7.f(this.currentAccount).k(dv7.e1, this.e.F, ((ki7) valueOf).c);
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
            if (!(valueOf instanceof n09)) {
            }
            if (z) {
            }
        }
    }

    public final void J3(TLRPC.UserFull userFull, d19 d19Var, u09 u09Var) {
        this.w2 = userFull;
        t3b t3bVar = this.T;
        if (t3bVar != null) {
            t3bVar.set(userFull.stars_rating);
        }
        py8 py8Var = this.v0;
        if (py8Var != null) {
            py8Var.setStories(this.w2.stories);
        }
        q29 q29Var = this.w0;
        if (q29Var != null) {
            q29Var.c();
        }
        my8 my8Var = this.f0;
        if (my8Var != null) {
            my8Var.setHasStories(X2());
        }
        by8 by8Var = this.O;
        if (by8Var != null) {
            by8Var.setUserInfo(this.w2);
        }
        d19 d19Var2 = this.x2;
        if (d19Var2 == null) {
            this.x2 = d19Var;
        } else {
            d19Var = d19Var2;
        }
        if (d19Var == null) {
            d19Var = new d19(this.currentAccount);
            this.x2 = d19Var;
        }
        sb6 sb6Var = new sb6(this, (byte) 24);
        if (d19Var.c) {
            sb6Var.run();
        } else {
            d19Var.h.add(sb6Var);
        }
        this.x2.b(this.w2);
        u09 u09Var2 = this.z2;
        if (u09Var2 == null) {
            this.z2 = u09Var;
        } else {
            u09Var = u09Var2;
        }
        boolean z = true;
        if (u09Var == null) {
            u09Var = u09.c(this.currentAccount, this.w2, u09Var);
            this.z2 = u09Var;
            this.y2 = u09Var != null;
        }
        byte b = 20;
        if (u09Var != null) {
            sb6 sb6Var2 = new sb6(this, b);
            if (u09Var.b) {
                sb6Var2.run();
            } else {
                u09Var.h.add(sb6Var2);
            }
        }
        eua euaVar = this.T0;
        if (euaVar != null) {
            TL_account.RequirementToContact P2 = getMessagesController().P2(this.e1);
            if (P2 != null && !(P2 instanceof TL_account.requirementToContactEmpty)) {
                z = false;
            }
            euaVar.Q(20, z);
            boolean x2 = x2();
            eua euaVar2 = this.T0;
            if (x2) {
                euaVar2.S(44);
            } else {
                euaVar2.u(44);
            }
        }
    }

    @Override // ypa
    public final void K() {
        u3(false);
    }

    public final void K2() {
        TLRPC.Document e;
        e41 h;
        if (this.K2 == null) {
            int i = 0;
            if (!this.q1 || getMessagesController().N3()) {
                if (Z1()) {
                    return;
                }
                k3(false);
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
                if (j == 0 || (e = qm.e(this.currentAccount, j)) == null || (h = m41.b0(this).h(e, 1, new hx8(this, (byte) 3))) == null) {
                    return;
                }
                h.j();
            }
        }
    }

    public final void K3(View view, float f) {
        if (this.p2) {
            if (this.q2) {
                this.a.A0(0, ((view.getTop() - this.a.getMeasuredWidth()) - d2()) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? bm.m : 0), t63.h);
                return;
            } else {
                this.a.A0(0, view.getTop() - n2(), t63.h);
                return;
            }
        }
        boolean z = d2() > 0;
        if (z) {
            float f2 = this.Q1;
            if (f2 > 0.0f && ((f2 < n2() * 0.6f || f < -1000.0f) && this.Q1 > d2() * 0.6f)) {
                this.a.A0(0, (int) (this.Q1 - d2()), t63.h);
                return;
            }
        }
        if (z) {
            float f3 = this.Q1;
            if (f3 > 0.0f && f3 < d2() * 0.6f) {
                this.a.A0(0, (int) this.Q1, t63.h);
                return;
            }
        }
        if (!z) {
            float f4 = this.Q1;
            if (f4 > 0.0f && f < -1000.0f) {
                this.a.A0(0, (int) f4, t63.h);
                return;
            }
        }
        if (this.Q1 > 0.0f) {
            this.a.A0(0, view.getTop() - n2(), t63.h);
        }
    }

    public final void L1() {
        ig9 ig9Var;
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
                dy8 dy8Var = this.a;
                View G = dy8Var.G(view);
                ig9Var = (re9) (G != null ? dy8Var.U(G) : null);
            }
            int top = view == null ? 0 : view.getTop();
            int i2 = (top < 0 || (ig9Var != null ? ig9Var.b() : -1) != 0) ? 0 : top;
            float a = view == null ? 1.0f : r2f.a((-top) / bm.M(12.0f), 0.0f, 1.0f);
            if (this.i6 != a) {
                this.i6 = a;
                f4();
            }
            byte b = 1;
            boolean z = this.r0 == null && this.actionBar.o0;
            int i3 = this.N4;
            if (i3 != -1 && !z) {
                re9 re9Var = (re9) this.a.L(i3);
                z = re9Var != null && re9Var.a.getTop() <= 0;
            }
            if (this.o6 != z) {
                this.o6 = z;
                M1();
                AnimatorSet animatorSet = this.l6;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                AnimatorSet animatorSet2 = this.m6;
                if (animatorSet2 != null) {
                    animatorSet2.cancel();
                }
                h4(true);
                n4();
                s4(false);
                ArrayList arrayList = new ArrayList();
                arrayList.add(ObjectAnimator.ofFloat(this.actionBar, this.p6, z ? 1.0f : 0.0f));
                this.O.L0.setOpen(z);
                if (z) {
                    arrayList.add(ObjectAnimator.ofFloat(this, this.p5, 0.0f));
                }
                if (this.v0 != null || this.w0 != null) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new fx8(this, (byte) 2));
                    arrayList.add(ofFloat);
                }
                O1();
                AnimatorSet animatorSet3 = new AnimatorSet();
                this.l6 = animatorSet3;
                animatorSet3.playTogether(arrayList);
                this.l6.setInterpolator(t63.f);
                this.l6.addListener(new ry8(this, b));
                this.l6.setDuration(150L);
                this.l6.start();
                dv7.e().k(dv7.w4, Boolean.TRUE);
            }
            float f = i2;
            if (this.Q1 == f || this.H1) {
                return;
            }
            this.Q1 = f;
            this.d1.invalidate();
            if (this.J1 != 0) {
                this.M1 = this.Q1 > ((float) d2());
            }
            Y2(true);
        }
    }

    public final void L2(TLRPC.TL_error tL_error, TLObject tLObject, String str) {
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
            TLRPC.PhotoSize x = hf4.x(arrayList, dv7.f2, false, null, false);
            TLRPC.PhotoSize x2 = hf4.x(arrayList, 800, false, null, false);
            TLRPC.VideoSize y = tL_photos_photo.photo.video_sizes.isEmpty() ? null : hf4.y(1000, tL_photos_photo.photo.video_sizes);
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
                hf4.H(this.currentAccount);
                File L = hf4.L(x, null, true, true);
                hf4.H(this.currentAccount);
                hf4.L(this.J2, null, true, true).renameTo(L);
                StringBuilder sb = new StringBuilder();
                sb.append(this.J2.volume_id);
                sb.append("_");
                String l = op9.l(sb, this.J2.local_id, "@50_50");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(x.location.volume_id);
                sb2.append("_");
                vs5.z().P(l, op9.l(sb2, x.location.local_id, "@50_50"), ws5.m(this.currentAccount, 1, X1));
            }
            if (y != null && str != null) {
                hf4.H(this.currentAccount);
                new File(str).renameTo(hf4.L(y, "mp4", true, true));
            } else if (x2 != null && this.K2 != null) {
                hf4.H(this.currentAccount);
                File L2 = hf4.L(x2, null, true, true);
                hf4.H(this.currentAccount);
                hf4.L(this.K2, null, true, true).renameTo(L2);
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
        this.p2 = (bm.R1() || this.o2 || !this.f0.getImageReceiver().E() || bm.D1()) ? false : true;
        this.J2 = null;
        this.K2 = null;
        ny8 ny8Var = this.o0;
        ny8Var.I0 = true;
        ny8Var.L0 = this.L2;
        ny8Var.r1 = null;
        ny8Var.s1 = null;
        ny8Var.setCreateThumbFromParent(false);
        o4(true);
        M3(false, true);
        getNotificationCenter().k(2, Integer.valueOf(xi7.w5));
        getNotificationCenter().k(dv7.l0, new Object[0]);
        getUserConfig().u(true);
    }

    public final void L3() {
        View[] viewArr;
        wl8 wl8Var;
        nh0 baseSimpleGlass = getBaseSimpleGlass();
        a19 a19Var = new a19(this.glassEngine, baseSimpleGlass);
        this.f6 = a19Var;
        boolean z = this.H5;
        if (z && a19Var.l != (wl8Var = this.G5.r)) {
            a19Var.l = wl8Var;
            a19Var.b();
        }
        a19 a19Var2 = this.f6;
        float f2 = f2();
        if (a19Var2.o != f2) {
            a19Var2.o = f2;
            a19Var2.b();
        }
        vy8 vy8Var = this.c6;
        if (z) {
            by8 by8Var = this.O;
            sm0 sm0Var = this.f6.g;
            em3 em3Var = by8Var.S0;
            gpa gpaVar = by8Var.L0;
            if (gpaVar != null) {
                qm0 c = sm0Var.c(gpaVar, vy8Var, false);
                c.s(bm.M(18.0f));
                c.r(bm.M(6.666f));
                gpaVar.setBlurredBackground(c);
                gpaVar.invalidate();
                if (em3Var != null) {
                    qm0 c2 = sm0Var.c(em3Var, vy8Var, false);
                    c2.s(bm.M(24.0f));
                    c2.r(bm.M(7.0f));
                    em3Var.setBlurredBackground(c2);
                    em3Var.invalidate();
                }
                by8Var.f2 = sm0Var;
                by8Var.g2 = vy8Var;
                goa goaVar = by8Var.b0;
                if (goaVar != null) {
                    goaVar.k(sm0Var, vy8Var);
                }
            }
        }
        if (z && (viewArr = this.e6) != null) {
            for (View view : viewArr) {
                qm0 c3 = this.f6.g.c(view, vy8Var, false);
                c3.r(bm.M(8.0f));
                c3.s(bm.M(22.0f));
                view.setBackground(c3);
            }
        }
        r09 r09Var = this.d1;
        if (r09Var != null) {
            a19 a19Var3 = this.f6;
            int i = r09Var.I;
            boolean z2 = r09Var.c;
            if (a19Var3.j != i || a19Var3.k != z2) {
                a19Var3.j = i;
                a19Var3.k = z2;
                a19Var3.b();
            }
        }
        this.f6.c(this.g6);
        bx8 bx8Var = this.a0;
        if (bx8Var != null) {
            bx8Var.setGlassFactory(this.f6.c);
        }
        d39 d39Var = this.c0;
        if (d39Var != null) {
            d39Var.setGlassFactory(this.f6.c);
        }
        this.simpleActionBar.setButtonsGlass(this.f6.d);
        this.simpleActionBar.setMenuGlassStroke(false);
        baseSimpleGlass.k(this.s5, this.simpleActionBar, this.A0);
        xta xtaVar = this.simpleActionBar;
        a19 a19Var4 = this.f6;
        sm0 sm0Var2 = a19Var4.e;
        t45 t45Var = a19Var4.f;
        xtaVar.B0 = sm0Var2;
        xtaVar.C0 = t45Var;
        xtaVar.setBackground(null);
        this.a6 = v2e.l(this.A0);
        this.simpleActionBar.setButtonsGlassColorProvider(this.b6);
        g4();
        baseSimpleGlass.p = this.l7;
        View view2 = new View(getParentActivity());
        this.q6 = view2;
        view2.setAlpha(0.0f);
        this.s5.getViewTreeObserver().addOnPreDrawListener(new nd(this, (byte) 7));
        this.O.f(this.q6);
        int w0 = nwb.w0(nwb.a7, this.A0);
        s45 s45Var = this.R5;
        s45Var.a(w0);
        e45 b = baseSimpleGlass.b(this.q6);
        this.T5 = b;
        if (z) {
            b.H = s45Var;
            b.w = true;
            b.updateColors();
            b.invalidateSelf();
        }
        this.q6.setBackground(this.T5);
        View view3 = new View(getParentActivity());
        this.V5 = view3;
        e45 b2 = baseSimpleGlass.b(view3);
        this.S5 = b2;
        if (z) {
            b2.H = s45Var;
            b2.w = true;
            b2.updateColors();
            b2.invalidateSelf();
        }
        this.V5.setBackground(this.S5);
        kz8 kz8Var = this.s5;
        kz8Var.addView(this.V5, kz8Var.indexOfChild(this.Z), k1f.e(-1, 0, 48));
        this.glassEngine.b(this.a);
        this.O.setPagesGlassEngine(this.glassEngine);
        this.O.setOnTopPanelShiftChanged(new sb6(this, (byte) 23));
        E1();
        d4();
    }

    public final void M1() {
        by8 by8Var = this.O;
        if (by8Var != null) {
            by8Var.setPagesVisibleOverscanTop((this.o6 || this.n6 > 0.0f) ? ConnectionsManager.DEFAULT_DATACENTER_ID : 0);
        }
    }

    public final /* synthetic */ void M2(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2) {
        if (inputFile == null && inputFile2 == null && videoSize == null) {
            TLRPC.FileLocation fileLocation = photoSize.location;
            this.J2 = fileLocation;
            this.K2 = photoSize2.location;
            this.f0.n(ws5.e(fileLocation), "50_50", this.q0, null);
            if (this.P2 != -1) {
                p4();
                d09 d09Var = this.d;
                if (d09Var != null) {
                    d09Var.f();
                }
                Y2(true);
            }
            ny8 ny8Var = this.o0;
            ws5 e = ws5.e(this.K2);
            this.L2 = e;
            ny8Var.A(e, ws5.e(this.J2));
            M3(true, false);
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
            this.H6 = getConnectionsManager().sendRequest(tL_photos_uploadProfilePhoto, new qr7(this, str, (byte) 14));
        }
        this.actionBar.x().requestLayout();
    }

    public final void M3(boolean z, boolean z2) {
        if (this.h0 == null) {
            return;
        }
        AnimatorSet animatorSet = this.g0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.g0 = null;
        }
        if (!z2) {
            ih5 ih5Var = this.h0;
            if (z) {
                ih5Var.setAlpha(1.0f);
                this.h0.setVisibility(0);
                return;
            } else {
                ih5Var.setAlpha(0.0f);
                this.h0.setVisibility(4);
                return;
            }
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.g0 = animatorSet2;
        ih5 ih5Var2 = this.h0;
        byte b = 1;
        if (z) {
            ih5Var2.setVisibility(0);
            this.g0.playTogether(ObjectAnimator.ofFloat(this.h0, (Property<ih5, Float>) View.ALPHA, 1.0f));
        } else {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(ih5Var2, (Property<ih5, Float>) View.ALPHA, 0.0f));
        }
        this.g0.setDuration(180L);
        this.g0.addListener(new dz8(this, z, b));
        this.g0.start();
    }

    public final void N1() {
        byte b = this.J1;
        float f = 0.0f;
        if (b == 1 && (!this.r5 || this.G1)) {
            this.Q6 = 0.0f;
        } else if (b != 2 || (this.r5 && !this.G1)) {
            long j = this.e1;
            long j2 = njc.h(this.currentAccount).n;
            float f2 = this.l2;
            float f3 = this.t5;
            if (j == j2) {
                this.Q6 = (1.0f - f3) * f2;
            } else {
                this.Q6 = f2 * f3;
            }
        } else {
            oy8 oy8Var = this.r;
            this.Q6 = oy8Var == null ? 0.0f : oy8Var.getAlpha();
        }
        boolean z = this.e1 == njc.h(this.currentAccount).n;
        if (z && this.v5) {
            this.u5 = bm.M(28.0f) * this.Q6;
            oy8 oy8Var2 = this.r;
            if (oy8Var2 != null) {
                oy8Var2.setTranslationX(p2(this.U6, this.W6));
                this.Z.invalidate();
            }
        }
        if (z) {
            if (this.v5) {
                f = this.l2;
            }
        } else if (this.w5) {
            f = this.Q6;
        }
        p09 p09Var = this.Y6;
        if (p09Var != null) {
            p09Var.e = 1.0f - f;
            p09Var.invalidateSelf();
        }
        this.T6 = f > 0.5f;
        n4();
    }

    public final void N2(TLObject tLObject, TLRPC.UserFull userFull, TL_account.TL_birthday tL_birthday, TLRPC.TL_error tL_error) {
        String str;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            e41 Q = m41.b0(this).Q(R.raw.contact_check, 36, kh6.M0(2131746524, null));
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
            lu2.u(null, 2131743467, m41.b0(this), R.raw.error, 36);
            return;
        }
        if (getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            String M0 = kh6.M0(2131746520, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = kh6.M0(2131746521, null);
            alertDialog$Builder.j(kh6.M0(2131747497, null), null);
            showDialog(deVar);
        }
    }

    public final void N3() {
        vy0 vy0Var;
        iy0 iy0Var;
        int i;
        TextView[] textViewArr;
        final byte b;
        Activity parentActivity = getParentActivity();
        final TLRPC.UserFull userFull = this.w2;
        if (userFull == null || userFull.stars_rating == null) {
            return;
        }
        byte b2 = 0;
        iwb iwbVar = null;
        vy0 i2 = js8.i(getParentActivity(), false, 1, null);
        iy0 iy0Var2 = i2.w0;
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        final LimitPreviewView limitPreviewView = new LimitPreviewView(getParentActivity(), R.drawable.filled_rating_crown, 0, 0, this.A0);
        limitPreviewView.setHideNegativeValues(a() != njc.h(this.currentAccount).e());
        limitPreviewView.setStarRating(userFull.stars_rating);
        limitPreviewView.setTranslationY(-bm.M(14.0f));
        linearLayout.addView(limitPreviewView, k1f.t(-1, -2, 17, 0, 20, 0, 10));
        if (userFull.stars_my_pending_rating != null) {
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            linearLayout.addView(frameLayout, k1f.t(-1, -2, 17, 40, -12, 40, 20));
            int i3 = 2;
            ic6[] ic6VarArr = new ic6[2];
            int i4 = 0;
            while (i4 < i3) {
                int i5 = i3;
                byte b3 = b2;
                k31 k31Var = new k31(parentActivity, iwbVar, (byte) 6);
                ic6VarArr[i4] = k31Var;
                k31Var.setGravity(17);
                ic6VarArr[i4].setTextSize(1, 12.0f);
                lxb.X(ic6VarArr[i4], nwb.y6, null);
                lxb.G(ic6VarArr[i4], nwb.Xc, null);
                frameLayout.addView(ic6VarArr[i4], k1f.e(-1, -1, dv7.D1));
                ic6VarArr[i4].setAlpha(i4 == 0 ? 1.0f : 0.0f);
                ic6VarArr[i4].setScaleX(i4 == 0 ? 1.0f : 0.8f);
                ic6VarArr[i4].setScaleY(i4 == 0 ? 1.0f : 0.8f);
                i4++;
                i3 = i5;
                b2 = b3;
            }
            final byte b4 = b2;
            int i6 = i3;
            final io7 io7Var = new io7(ic6VarArr, (byte) 19);
            byte b5 = a() == njc.h(this.currentAccount).e() ? (byte) 1 : b4;
            long j = userFull.stars_rating.stars;
            TL_stars.Tl_starsRating tl_starsRating = userFull.stars_my_pending_rating;
            byte b6 = b5;
            long j2 = (-j) - (tl_starsRating != null ? tl_starsRating.stars - j : 0L);
            int max = Math.max(1, (userFull.stars_my_pending_rating_date - ConnectionsManager.getInstance(this.currentAccount).getCurrentTime()) / 86400);
            long j3 = userFull.stars_my_pending_rating.stars;
            long j4 = userFull.stars_rating.stars;
            long j5 = j3 - j4;
            if ((j4 >= 0 || b6 != 0) && (b6 == 0 || j2 <= 0)) {
                vy0Var = i2;
                textViewArr = ic6VarArr;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                String H = kh6.H(',', "StarRatingFuture", max);
                String H2 = kh6.H(',', "StarRatingFuturePendingPoints", (int) j5);
                CharSequence[] charSequenceArr = new CharSequence[3];
                charSequenceArr[b4] = H;
                charSequenceArr[1] = "\n";
                charSequenceArr[i6] = H2;
                spannableStringBuilder.append(TextUtils.concat(charSequenceArr));
                spannableStringBuilder.append((CharSequence) " ");
                iy0Var = iy0Var2;
                spannableStringBuilder.append((CharSequence) bm.G2(bm.Q2(kh6.M0(2131744776, null), -1, i6, new Runnable() { // from class: sx8
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b7 = b4;
                        io7 io7Var2 = io7Var;
                        TLRPC.UserFull userFull2 = userFull;
                        LimitPreviewView limitPreviewView2 = limitPreviewView;
                        switch (b7) {
                            case 0:
                                RectF rectF = ProfileActivity.s7;
                                limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                io7Var2.a(Boolean.TRUE);
                                break;
                            default:
                                RectF rectF2 = ProfileActivity.s7;
                                limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                                io7Var2.a(Boolean.FALSE);
                                break;
                        }
                    }
                }, null), true));
                b = b4;
                textViewArr[b4].setOnClickListener(new View.OnClickListener() { // from class: tx8
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b7 = b;
                        io7 io7Var2 = io7Var;
                        TLRPC.UserFull userFull2 = userFull;
                        LimitPreviewView limitPreviewView2 = limitPreviewView;
                        switch (b7) {
                            case 0:
                                RectF rectF = ProfileActivity.s7;
                                limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                io7Var2.a(Boolean.TRUE);
                                break;
                            default:
                                RectF rectF2 = ProfileActivity.s7;
                                limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                                io7Var2.a(Boolean.FALSE);
                                break;
                        }
                    }
                });
                textViewArr[b].setText(spannableStringBuilder);
            } else {
                textViewArr = ic6VarArr;
                vy0Var = i2;
                lxb.X(ic6VarArr[b4], nwb.q7, null);
                if (b6 != 0) {
                    textViewArr[b4].setText(bm.V2(kh6.H(',', "StarRatingLevelNegativeYou", (int) j2)));
                } else {
                    TextView textView = textViewArr[b4];
                    Object[] objArr = new Object[1];
                    objArr[b4] = gi3.k(njc.t0, a());
                    textView.setText(bm.V2(kh6.a0(null, null, 2131744762, objArr)));
                }
                iy0Var = iy0Var2;
                b = b4;
            }
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            String H3 = kh6.H(',', "StarRatingFuturePreview1", max);
            String H4 = kh6.H(',', "StarRatingFuturePreview2", (int) j5);
            CharSequence[] charSequenceArr2 = new CharSequence[3];
            charSequenceArr2[b] = H3;
            final byte b7 = 1;
            charSequenceArr2[1] = "\n";
            charSequenceArr2[2] = H4;
            spannableStringBuilder2.append(TextUtils.concat(charSequenceArr2));
            spannableStringBuilder2.append((CharSequence) " ");
            spannableStringBuilder2.append((CharSequence) bm.G2(bm.Q2(kh6.M0(2131744775, null), -1, 2, new Runnable() { // from class: sx8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b72 = b7;
                    io7 io7Var2 = io7Var;
                    TLRPC.UserFull userFull2 = userFull;
                    LimitPreviewView limitPreviewView2 = limitPreviewView;
                    switch (b72) {
                        case 0:
                            RectF rectF = ProfileActivity.s7;
                            limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                            io7Var2.a(Boolean.TRUE);
                            break;
                        default:
                            RectF rectF2 = ProfileActivity.s7;
                            limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                            io7Var2.a(Boolean.FALSE);
                            break;
                    }
                }
            }, null), true));
            textViewArr[1].setOnClickListener(new View.OnClickListener() { // from class: tx8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b72 = b7;
                    io7 io7Var2 = io7Var;
                    TLRPC.UserFull userFull2 = userFull;
                    LimitPreviewView limitPreviewView2 = limitPreviewView;
                    switch (b72) {
                        case 0:
                            RectF rectF = ProfileActivity.s7;
                            limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                            io7Var2.a(Boolean.TRUE);
                            break;
                        default:
                            RectF rectF2 = ProfileActivity.s7;
                            limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                            io7Var2.a(Boolean.FALSE);
                            break;
                    }
                }
            });
            textViewArr[1].setText(spannableStringBuilder2);
        } else {
            vy0Var = i2;
            iy0Var = iy0Var2;
        }
        TextView textView2 = new TextView(parentActivity);
        textView2.setTypeface(bm.o());
        textView2.setGravity(17);
        textView2.setText(kh6.M0(2131744757, null));
        textView2.setTextSize(1, 20.0f);
        int i7 = nwb.G6;
        lxb.X(textView2, i7, this.A0);
        linearLayout.addView(textView2, k1f.t(-1, -2, 17, 20, 0, 20, 6));
        TextView textView3 = new TextView(parentActivity);
        textView3.setGravity(17);
        if (userFull.id == njc.h(this.currentAccount).e()) {
            textView3.setText(bm.V2(kh6.M0(2131744758, null)));
            i = 1;
        } else {
            i = 1;
            op9.r(null, null, 2131744788, new Object[]{gi3.k(njc.t0, a())}, textView3);
        }
        textView3.setTextSize(i, 14.0f);
        lxb.X(textView3, i7, this.A0);
        linearLayout.addView(textView3, k1f.t(-1, -2, 17, 20, 0, 20, 12));
        zs8 zs8Var = new zs8(parentActivity, this.A0);
        zs8Var.a.l(kh6.M0(2131744756, null), false);
        String M0 = kh6.M0(2131744791, null);
        int i8 = nwb.Di;
        zs8Var.b.setText(kh6.V(null, null, 2131744787, U1(M0, i8, this.A0)));
        zs8Var.d.setVisibility(8);
        ImageView imageView = zs8Var.c;
        imageView.setImageResource(R.drawable.menu_gift);
        iwb iwbVar2 = this.A0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        lxb.s(imageView, i7, iwbVar2, mode);
        linearLayout.addView(zs8Var, k1f.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
        zs8 zs8Var2 = new zs8(parentActivity, this.A0);
        zs8Var2.a.l(kh6.M0(2131744755, null), false);
        zs8Var2.b.setText(kh6.V(null, null, 2131744786, U1(kh6.M0(2131744791, null), i8, this.A0)));
        zs8Var2.d.setVisibility(8);
        ImageView imageView2 = zs8Var2.c;
        imageView2.setImageResource(R.drawable.menu_stars_gift);
        lxb.s(imageView2, i7, this.A0, mode);
        linearLayout.addView(zs8Var2, k1f.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
        zs8 zs8Var3 = new zs8(parentActivity, this.A0);
        zs8Var3.a.l(kh6.M0(2131744754, null), false);
        String M02 = kh6.M0(2131744789, null);
        int f = nwb.I.o() ? vo2.f(0.25f, nwb.w0(nwb.m6, this.A0), -16777216) : nwb.w0(nwb.y6, this.A0);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(M02);
        fz8 fz8Var = new fz8(9);
        fz8Var.w = M02;
        if (fz8Var.c != null) {
            fz8Var.c = null;
            fz8Var.a();
        }
        fz8Var.f = f;
        fz8Var.n = false;
        spannableStringBuilder3.setSpan(fz8Var, 0, spannableStringBuilder3.length(), 0);
        zs8Var3.b.setText(kh6.V(null, null, 2131744785, spannableStringBuilder3));
        zs8Var3.d.setVisibility(8);
        ImageView imageView3 = zs8Var3.c;
        imageView3.setImageResource(R.drawable.menu_refund);
        lxb.s(imageView3, i7, this.A0, mode);
        linearLayout.addView(zs8Var3, k1f.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
        l61 l61Var = new l61(this.A0, parentActivity, true);
        l61Var.setOnClickListener(new h00(iy0Var, (byte) 1));
        l61Var.i(h3b.f2(kh6.M0(2131743476, null)), false, true);
        linearLayout.addView(l61Var, k1f.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
        vy0 vy0Var2 = vy0Var;
        vy0Var2.N = linearLayout;
        vy0Var2.show();
    }

    public final void O1() {
        t3b t3bVar = this.T;
        if (t3bVar != null) {
            t3bVar.setVisibility(!this.o6 && this.u6);
        }
    }

    public final boolean O2(boolean[] zArr, boolean z, org.telegram.ui.ActionBar.e eVar, TLRPC.TL_error tL_error) {
        zArr[0] = false;
        if (tL_error == null || !"INVITE_REQUEST_SENT".equals(tL_error.text)) {
            return true;
        }
        xi7.s1(this.currentAccount).Z3.edit().putLong("dialog_join_requested_time_" + this.i1, System.currentTimeMillis()).commit();
        Activity parentActivity = getParentActivity();
        boolean z2 = we2.T(this.F2) && !this.F2.megagroup;
        int i = z16.p1;
        z16.z0(parentActivity, this, m41.b0(this), z2);
        if (!z || this.P4 != -1) {
            p4();
            d09 d09Var = this.d;
            if (d09Var != null) {
                d09Var.f();
            }
        }
        if (eVar instanceof kw1) {
            ((kw1) eVar).Xb(false, true);
        }
        return false;
    }

    public final void O3() {
        Long l;
        if (this.k6 != null) {
            return;
        }
        c9a[] c9aVarArr = new c9a[1];
        Rect rect = bm.Q;
        xt1 xt1Var = this.f;
        if (xt1Var != null) {
            Drawable rightDrawable = xt1Var.getRightDrawable();
            xt1 xt1Var2 = this.f;
            if (rightDrawable == null) {
                rect.set(xt1Var2.getWidth() - 1, (this.f.getHeight() / 2) - 1, this.f.getWidth() + 1, (this.f.getHeight() / 2) + 1);
            } else {
                rect.set(xt1Var2.getRightDrawable().getBounds());
                rect.offset((int) ((this.f.getScaleX() - 1.0f) * rect.centerX()), 0);
                rect.offset((int) this.f.getX(), (int) this.f.getY());
            }
        }
        int i = this.f.getScaleX() < 1.5f ? 16 : 32;
        int M = (-(this.Z.getHeight() - rect.centerY())) - bm.M(i);
        float M2 = bm.M(324.0f);
        Point point = bm.q;
        int min = (int) Math.min(M2, point.x * 0.95f);
        int centerX = rect.centerX();
        int b = r2f.b(centerX - (min / 2), 0, point.x - min);
        wy8 wy8Var = new wy8(this, this, getParentActivity(), Integer.valueOf(Math.max(0, centerX - b)), this.F2 == null ? 0 : 9, this.A0, i, c9aVarArr);
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e1));
        if (X1 != null) {
            wy8Var.setExpireDateHint(gi3.g(X1.emoji_status));
        }
        Long l2 = this.F;
        if (l2 != null) {
            wy8Var.setSelected(l2);
        } else {
            om omVar = this.G;
            if (omVar != null) {
                Drawable drawable = omVar.f[0];
                if (drawable instanceof qm) {
                    l = Long.valueOf(((qm) drawable).h());
                    wy8Var.setSelected(l);
                }
            }
            l = null;
            wy8Var.setSelected(l);
        }
        wy8Var.setSaveState(3);
        wy8Var.y(this.G, this.f);
        xy8 xy8Var = new xy8(this, wy8Var);
        this.k6 = xy8Var;
        c9aVarArr[0] = xy8Var;
        int[] iArr = new int[2];
        xt1 xt1Var3 = this.f;
        if (xt1Var3 != null) {
            xt1Var3.getLocationOnScreen(iArr);
        }
        c9aVarArr[0].showAsDropDown(this.fragmentView, b, M, 51);
        c9aVarArr[0].a();
    }

    @Override // lt5
    public final void P(boolean z, boolean z2) {
        ih5 ih5Var = this.h0;
        if (ih5Var == null) {
            return;
        }
        ih5Var.setProgress(0.0f);
    }

    public final void P1(int i) {
        boolean x0 = kra.x0(this.O.getClosestTab());
        if (i == this.e7 && x0 == this.f7) {
            return;
        }
        this.e7 = i;
        this.f7 = x0;
        if (x0) {
            l61[] l61VarArr = this.C5;
            if (i > 0) {
                l61VarArr[0].i(kh6.G(i, "HideStoriesFromAlbum", new Object[0]), true, true);
                return;
            } else {
                l61VarArr[0].i(this.B5, true, true);
                return;
            }
        }
        if (i > 0 || !xi7.s1(this.currentAccount).l5()) {
            this.C5[0].i(kh6.G(i, "ArchiveStories", new Object[0]), true, true);
        } else {
            this.C5[0].i(this.A5, true, true);
        }
    }

    public final void P2(TLRPC.User user, String str, boolean z, boolean z2) {
        esb.c(getParentActivity(), this.currentAccount, a(), user, str, z, z2, this.A0);
    }

    public final void P3() {
        int i = 0;
        this.O.L0.setReordering(false);
        by8 by8Var = this.O;
        gpa gpaVar = by8Var.L0;
        if (by8Var.y1 != null && gpaVar != null) {
            boolean p0 = by8Var.p0();
            ArrayList arrayList = new ArrayList();
            ArrayList<Integer> tabIds = gpaVar.getTabIds();
            int size = tabIds.size();
            while (i < size) {
                Integer num = tabIds.get(i);
                i++;
                TLRPC.ProfileTab a0 = kra.a0(num.intValue(), p0);
                if (a0 != null) {
                    arrayList.add(a0);
                }
            }
        }
        this.O.S1(true);
        this.E5.animate().translationY(bm.M(69.0f)).setDuration(180L).setInterpolator(t63.h).withEndAction(new sb6(this, (byte) 17)).start();
        m41.b0(this).Q(R.raw.contact_check, 36, "Tab order changed.").j();
    }

    /* JADX WARN: Code restructure failed: missing block: B:211:0x03cd, code lost:
    
        if (we2.q0(r1, xi7.s1(r1).j4.f(r2.id, r13)) != false) goto L166;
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
    public final void Q1(boolean z) {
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
        mt5 mt5Var;
        bx8 bx8Var;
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
                if (this.g1 == 0 && we2.w(1, M0)) {
                    R1(context);
                }
                if (we2.T(M0)) {
                    if (this.q1) {
                        int i = this.currentAccount;
                        long j2 = this.g1;
                        if (!we2.y(15, M0)) {
                            if (M0 != null && M0.forum) {
                            }
                        }
                        this.O0 = true;
                    } else if (we2.N(M0) || (M0.megagroup && we2.w(1, M0))) {
                        this.O0 = true;
                    }
                    if (this.v2 != null) {
                        if (we2.w(14, M0) && this.v2.call == null) {
                            this.T0.e(15, R.drawable.msg_voicechat, (!M0.megagroup || M0.gigagroup) ? kh6.M0(2131744494, null) : kh6.M0(2131744492, null));
                            this.p1 = true;
                            if (!M0.megagroup || M0.gigagroup) {
                                z15 = false;
                                z12 = true;
                                chatFull2 = this.v2;
                                if ((!chatFull2.can_view_stats || chatFull2.can_view_revenue || chatFull2.can_view_stars_revenue || getMessagesController().O1().i(a())) && this.g1 == 0) {
                                    this.T0.e(19, R.drawable.msg_stats, kh6.M0(2131744482, null));
                                }
                                ue2 g1 = getMessagesController().g1(this.f1, false, null);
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
                        this.T0.e(19, R.drawable.msg_stats, kh6.M0(2131744482, null));
                        ue2 g12 = getMessagesController().g1(this.f1, false, null);
                        this.M0 = g12 == null;
                        if (g12 == null) {
                        }
                    } else {
                        z11 = false;
                        z12 = false;
                    }
                    getMessagesController().O1();
                    if (M0 == null || !we2.R(M0) || (!M0.creator && ((tL_chatAdminRights2 = M0.admin_rights) == null || !tL_chatAdminRights2.post_stories))) {
                        getMessagesController().O1();
                        if (M0 != null && we2.R(M0) && (M0.creator || ((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.edit_stories))) {
                            this.T0.e(39, R.drawable.msg_archive, kh6.M0(2131747476, null));
                        }
                        z13 = false;
                    } else {
                        this.T0.e(39, R.drawable.msg_archive, kh6.M0(2131747476, null));
                        z13 = true;
                    }
                    if (!M0.megagroup) {
                        if (we2.t0(M0)) {
                            this.T0.e(10, R.drawable.msg_share, kh6.M0(2131752956, null));
                            z3 = !M0.creator;
                        } else {
                            z3 = false;
                        }
                        boolean z20 = o21.a;
                        if (getMessagesController().O3()) {
                            z14 = false;
                        } else {
                            s5b.v(this.currentAccount, false).U();
                            this.T0.e(38, R.drawable.msg_gift_premium, kh6.M0(2131746302, null));
                            eua euaVar = this.T0;
                            TLRPC.ChatFull chatFull3 = this.v2;
                            euaVar.Q(38, chatFull3 != null && chatFull3.stargifts_available);
                            z14 = true;
                        }
                        TLRPC.ChatFull chatFull4 = this.v2;
                        if (chatFull4 == null || chatFull4.linked_chat_id == 0) {
                            z6 = false;
                        } else {
                            this.T0.e(22, R.drawable.msg_discussion, kh6.M0(2131743140, null));
                            z6 = true;
                        }
                        if (this.g1 == 0) {
                            this.T0.e(14, R.drawable.msg_home, kh6.M0(2131754383, null));
                        }
                        TLRPC.Chat chat = this.F2;
                        if (chat.creator) {
                            this.T0.a(-1);
                            this.T0.e(7, R.drawable.msg_leave, kh6.M0(2131748739, null));
                            this.T0.e(45, R.drawable.msg_delete, kh6.M0(2131752389, null)).c(nwb.q7, nwb.p7);
                        } else if (chat.left || chat.kicked) {
                            z8 = z14;
                            z7 = z12;
                            z4 = z13;
                            z19 = false;
                            z5 = z11;
                        } else {
                            this.T0.e(7, R.drawable.msg_leave, kh6.M0(2131748739, null));
                        }
                        z8 = z14;
                        z7 = z12;
                        z4 = z13;
                        z19 = false;
                        z5 = z11;
                        z2 = true;
                        mt5Var = this.r0;
                        eua euaVar2 = this.T0;
                        if (mt5Var == null) {
                        }
                        if (A2()) {
                        }
                        if (this.e1 != 0) {
                            c8 e = this.T0.e(24, R.drawable.msg_report, kh6.M0(2131745895, null));
                            int i2 = nwb.p7;
                            e.c(i2, i2);
                        }
                        if (z19) {
                            this.T0.e(31, R.drawable.msg_leave, kh6.M0(2131748478, null));
                        }
                        if (!this.q2) {
                        }
                        this.L0 = this.M0;
                        bx8Var = this.a0;
                        if (bx8Var == null) {
                        }
                        h4(z);
                        s4(z16);
                    }
                    TLRPC.ChatFull chatFull5 = this.v2;
                    if (chatFull5 == null || !chatFull5.participants_hidden || we2.N(M0)) {
                        this.A1 = true;
                        this.T0.e(17, R.drawable.msg_search, kh6.M0(2131745421, null));
                    }
                    if (this.q1) {
                        int i3 = this.currentAccount;
                        long j3 = this.g1;
                        if (j3 != 1 && we2.e(i3, M0, xi7.s1(i3).j4.f(M0.id, j3))) {
                            this.T0.e(23, R.drawable.msg_delete, kh6.J0(1, "DeleteTopics"));
                        }
                    }
                    if (this.g1 == 0) {
                        this.T0.e(14, R.drawable.msg_home, kh6.M0(2131754383, null));
                    }
                    if (M0.creator) {
                        this.T0.a(-1);
                        this.T0.e(7, R.drawable.msg_leave, kh6.M0(2131748726, null));
                        this.T0.e(45, R.drawable.msg_delete, kh6.M0(2131751488, null)).c(nwb.q7, nwb.p7);
                    } else if (M0.left || M0.kicked || this.q1) {
                        z7 = z12;
                        z4 = z13;
                        z3 = false;
                        z19 = false;
                        z6 = false;
                        z8 = false;
                        z5 = z11;
                    } else {
                        this.T0.e(7, R.drawable.msg_leave, kh6.M0(2131748726, null));
                    }
                    z7 = z12;
                    z4 = z13;
                    z3 = false;
                    z19 = false;
                    z6 = false;
                    z8 = false;
                    z5 = z11;
                    z2 = true;
                    mt5Var = this.r0;
                    eua euaVar22 = this.T0;
                    if (mt5Var == null) {
                        euaVar22.e(33, R.drawable.msg_openprofile, kh6.M0(2131745206, null));
                        this.T0.e(21, R.drawable.msg_gallery, kh6.M0(2131745593, null));
                        this.T0.e(35, R.drawable.msg_delete, kh6.M0(2131751556, null));
                    } else {
                        euaVar22.e(21, R.drawable.msg_gallery, kh6.M0(2131745593, null));
                    }
                    if (A2()) {
                        this.T0.u(21);
                    }
                    if (this.e1 != 0 && !this.s2 && !this.s1) {
                        c8 e2 = this.T0.e(24, R.drawable.msg_report, kh6.M0(2131745895, null));
                        int i22 = nwb.p7;
                        e2.c(i22, i22);
                    }
                    if (z19 && !this.s1) {
                        this.T0.e(31, R.drawable.msg_leave, kh6.M0(2131748478, null));
                    }
                    if (!this.q2) {
                        this.T0.u(21);
                        this.T0.u(33);
                        this.T0.S(36);
                        this.T0.u(34);
                        this.T0.u(35);
                    }
                    this.L0 = this.M0;
                    bx8Var = this.a0;
                    if (bx8Var == null) {
                        bx8Var.G = true;
                        bx8Var.o(4, z3);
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
                                    if (we2.c0(M02) || we2.n0(M02)) {
                                        z16 = false;
                                        this.a0.o(0, true);
                                    } else if (!we2.T(M02)) {
                                        z16 = false;
                                        this.a0.o(0, true);
                                    }
                                }
                                z16 = false;
                            }
                        }
                        bx8 bx8Var2 = this.a0;
                        if (bx8Var2.G) {
                            bx8Var2.G = z16;
                            bx8Var2.d();
                        }
                    } else {
                        z16 = false;
                    }
                    h4(z);
                    s4(z16);
                }
                if (this.v2 != null) {
                    if (we2.w(14, M0) && this.v2.call == null) {
                        this.T0.e(15, R.drawable.msg_voicechat, kh6.M0(2131744492, null));
                        this.p1 = true;
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    ue2 g13 = getMessagesController().g1(this.f1, false, null);
                    this.M0 = g13 != null;
                    if (g13 != null || z10) {
                        z9 = true;
                        if (we2.w(1, M0)) {
                            this.O0 = true;
                        }
                        if (!we2.k0(M0) && !we2.l0(M0) && ((chatFull = this.v2) == null || !chatFull.participants_hidden || we2.N(M0))) {
                            this.A1 = true;
                            this.T0.e(17, R.drawable.msg_search, kh6.M0(2131745421, null));
                        }
                        if (this.g1 == 0) {
                            this.T0.e(14, R.drawable.msg_home, kh6.M0(2131754383, null));
                        }
                        this.T0.e(7, R.drawable.msg_leave, kh6.M0(2131751531, null));
                        z5 = z9;
                        z2 = true;
                        z3 = false;
                        z4 = false;
                    }
                }
                z9 = false;
                if (we2.w(1, M0)) {
                }
                if (!we2.k0(M0)) {
                    this.A1 = true;
                    this.T0.e(17, R.drawable.msg_search, kh6.M0(2131745421, null));
                }
                if (this.g1 == 0) {
                }
                this.T0.e(7, R.drawable.msg_leave, kh6.M0(2131751531, null));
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
            mt5Var = this.r0;
            eua euaVar222 = this.T0;
            if (mt5Var == null) {
            }
            if (A2()) {
            }
            if (this.e1 != 0) {
            }
            if (z19) {
            }
            if (!this.q2) {
            }
            this.L0 = this.M0;
            bx8Var = this.a0;
            if (bx8Var == null) {
            }
            h4(z);
            s4(z16);
        }
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e1));
        if (X1 == null) {
            return;
        }
        if (bkc.D(X1)) {
            if (this.s1) {
                bx8 bx8Var3 = this.a0;
                if (bx8Var3 != null) {
                    this.O0 = !(bx8Var3.F == 6);
                } else {
                    this.O0 = true;
                }
            }
            if (!this.J0) {
                this.T0.e(30, R.drawable.msg_edit, kh6.M0(2131751236, null));
                if (this.r0 != null) {
                    this.T0.e(36, R.drawable.msg_addphoto, kh6.M0(2131754385, null));
                }
            }
            this.V0 = this.T0.e(40, R.drawable.menu_profile_colors, kh6.M0(2131746346, null));
            V3();
            if (this.s1) {
                this.X0 = this.T0.e(43, R.drawable.menu_username_change, kh6.M0(2131746286, null));
                this.W0 = this.T0.e(42, R.drawable.msg_link2, kh6.M0(2131746345, null));
                i4();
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
                    R1(context);
                }
                if (!TextUtils.isEmpty(X1.phone)) {
                    this.T0.e(3, R.drawable.msg_share, kh6.M0(2131745125, null));
                }
                this.T0.e(2, R.drawable.msg_block, !this.k1 ? kh6.M0(2131753678, null) : kh6.M0(2131743499, null));
                this.T0.e(4, R.drawable.msg_edit, kh6.M0(2131751240, null));
                this.T0.e(5, R.drawable.msg_delete, kh6.M0(2131751510, null));
            } else if (xi7.K2(X1)) {
                if (this.k1) {
                    this.T0.e(2, R.drawable.msg_block, kh6.M0(2131743499, null));
                }
                this.T0.e(14, R.drawable.msg_home, kh6.M0(2131754383, null));
            } else if (a() != 489000) {
                if (this.E2 == null) {
                    R1(context);
                }
                this.T0.e(14, R.drawable.msg_home, kh6.M0(2131754383, null));
                boolean z21 = this.s2;
                eua euaVar3 = this.T0;
                if (z21) {
                    euaVar3.e(10, R.drawable.msg_share, kh6.M0(2131752956, null));
                    z17 = true;
                } else {
                    euaVar3.e(1, R.drawable.msg_addcontact, kh6.M0(2131754446, null));
                    z17 = false;
                }
                if (!TextUtils.isEmpty(X1.phone)) {
                    this.T0.e(3, R.drawable.msg_share, kh6.M0(2131745125, null));
                }
                boolean z22 = this.s2;
                eua euaVar4 = this.T0;
                if (z22) {
                    euaVar4.e(44, R.drawable.menu_privacy_policy, kh6.M0(2131752987, null));
                    boolean x2 = x2();
                    eua euaVar5 = this.T0;
                    if (x2) {
                        euaVar5.S(44);
                    } else {
                        euaVar5.u(44);
                    }
                    c8 e3 = this.T0.e(24, R.drawable.msg_report, kh6.M0(2131745895, null));
                    int i4 = nwb.p7;
                    e3.c(i4, i4);
                    boolean z23 = this.k1;
                    eua euaVar6 = this.T0;
                    if (z23) {
                        euaVar6.e(2, R.drawable.msg_retry, kh6.M0(2131752969, null));
                    } else {
                        euaVar6.e(2, R.drawable.msg_block2, kh6.M0(2131751532, null)).c(i4, i4);
                    }
                } else {
                    euaVar4.e(2, R.drawable.msg_block, !this.k1 ? kh6.M0(2131753678, null) : kh6.M0(2131743499, null));
                }
                if (!bkc.z(X1) && !this.s2 && this.E2 == null && !this.k1) {
                    j = this.e1;
                    if (j != 333000 && j != 777000 && j != 42777) {
                        boolean z24 = o21.a;
                        if (!X1.self || X1.bot || xi7.K2(X1) || getMessagesController().O3()) {
                            z18 = false;
                        } else {
                            s5b.v(this.currentAccount, false).U();
                            this.T0.e(38, R.drawable.msg_gift_premium, kh6.M0(2131746303, null));
                            z18 = true;
                        }
                        if (getMessagesController().n4.x0.f && !xi7.K2(X1) && !bkc.C(X1.id)) {
                            this.T0.e(48, R.drawable.ic_gram, kh6.M0(2131742581, null));
                        }
                        this.T0.e(20, R.drawable.msg_secret, kh6.M0(2131744502, null));
                        eua euaVar7 = this.T0;
                        TL_account.RequirementToContact P2 = getMessagesController().P2(this.e1);
                        euaVar7.Q(20, P2 != null || (P2 instanceof TL_account.requirementToContactEmpty));
                        if (this.w2 != null) {
                            this.T0.e(46, R.drawable.menu_share_off_24, kh6.M0(2131751386, null));
                            this.T0.e(47, R.drawable.menu_share_on_24, kh6.M0(2131751108, null));
                            TLRPC.UserFull userFull2 = this.w2;
                            boolean z25 = (userFull2.noforwards_my_enabled || userFull2.noforwards_peer_enabled) ? false : true;
                            this.T0.Q(46, z25);
                            this.T0.Q(47, !z25);
                        }
                        if (!this.s2 && getContactsController().g0.get(Long.valueOf(this.e1)) != null) {
                            this.T0.e(14, R.drawable.msg_home, kh6.M0(2131754383, null));
                        }
                        z19 = false;
                    }
                }
                z18 = false;
                if (!this.s2) {
                    this.T0.e(14, R.drawable.msg_home, kh6.M0(2131754383, null));
                }
                z19 = false;
            }
            z17 = false;
            if (!bkc.z(X1)) {
                j = this.e1;
                if (j != 333000) {
                    boolean z242 = o21.a;
                    if (X1.self) {
                    }
                    z18 = false;
                    if (getMessagesController().n4.x0.f) {
                        this.T0.e(48, R.drawable.ic_gram, kh6.M0(2131742581, null));
                    }
                    this.T0.e(20, R.drawable.msg_secret, kh6.M0(2131744502, null));
                    eua euaVar72 = this.T0;
                    TL_account.RequirementToContact P22 = getMessagesController().P2(this.e1);
                    euaVar72.Q(20, P22 != null || (P22 instanceof TL_account.requirementToContactEmpty));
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
        mt5Var = this.r0;
        eua euaVar2222 = this.T0;
        if (mt5Var == null) {
        }
        if (A2()) {
        }
        if (this.e1 != 0) {
        }
        if (z19) {
        }
        if (!this.q2) {
        }
        this.L0 = this.M0;
        bx8Var = this.a0;
        if (bx8Var == null) {
        }
        h4(z);
        s4(z16);
    }

    public final /* synthetic */ void Q2() {
        xi7.s1(this.currentAccount).j0(null);
        this.V.I(0);
        this.W.I(0);
    }

    public final void Q3() {
        if (!this.q2) {
            oy8 oy8Var = this.r;
            if (oy8Var != null) {
                Object tag = oy8Var.getTag();
                boolean z = tag instanceof Integer;
                oy8 oy8Var2 = this.r;
                if (z) {
                    oy8Var2.setTextColor(F1(nwb.w0(((Integer) tag).intValue(), this.A0), Boolean.valueOf(this.K0[0])));
                } else {
                    oy8Var2.setTextColor(F1(nwb.w0(nwb.B8, this.A0), Boolean.TRUE));
                }
            }
            Drawable drawable = this.x;
            if (drawable != null) {
                drawable.setColorFilter(this.F6 != null ? -1 : nwb.w0(nwb.gd, this.A0), PorterDuff.Mode.MULTIPLY);
            }
            v1a v1aVar = this.L;
            if (v1aVar != null) {
                v1aVar.b(nwb.w0(nwb.h8, this.A0));
            }
            xt1 xt1Var = this.f;
            if (xt1Var != null) {
                xt1Var.setTextColor(nwb.w0(nwb.ki, this.A0));
            }
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null) {
                aVar.L(this.F6 == null ? nwb.w0(nwb.v8, this.A0) : -1, false);
                this.actionBar.K(this.F6 != null ? 553648127 : nwb.w0(nwb.f8, this.A0), false);
            }
        }
        W3();
        w4();
    }

    @Override // dra
    public final void R() {
        cra craVar;
        by8 by8Var = this.O;
        if (by8Var != null && (craVar = this.R) != null) {
            by8Var.setNewMediaCounts(craVar.c);
        }
        if (this.d != null) {
            j4(false, false);
        }
        W();
        if (this.w2 != null) {
            resumeDelayedFragmentAnimation();
        }
    }

    public final void R1(Context context) {
        int i;
        this.a1 = new i80(context, this.T0.getPopupLayout().getSwipeBack(), new cy8(this), false, 0, this.A0);
        if (this.i1 > 0 || this.e1 > 0) {
            int w0 = nwb.w0(nwb.n6, this.A0);
            i80 i80Var = this.a1;
            ic6 ic6Var = (ic6) i80Var.e;
            if (ic6Var != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) kh6.M0(2131753833, null));
                spannableStringBuilder.append((CharSequence) "\n\n");
                spannableStringBuilder.append((CharSequence) bm.N2(kh6.M0(2131753832, null), w0, new bz(i80Var, (byte) 8)));
                ic6Var.setText(spannableStringBuilder);
            }
        }
        TLRPC.UserFull userFull = this.w2;
        if (userFull == null) {
            TLRPC.ChatFull chatFull = this.v2;
            i = chatFull != null ? chatFull.ttl_period : 0;
        } else {
            i = userFull.ttl_period;
        }
        f1c a = f1c.a(i);
        this.t0 = a;
        this.Z0 = this.T0.i(0, a, kh6.M0(2131753831, null), (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.a1.b);
        this.T0.a(-1);
        S3();
    }

    public final void R2(TLRPC.User user) {
        if (this.a4 >= 0) {
            if (this.N4 == -1) {
                p4();
                this.d.f();
            } else {
                j4(false, false);
            }
        }
        if (this.N4 == -1) {
            if (this.o2 || bm.R1()) {
                this.a.setPadding(0, n2(), 0, 0);
                this.k2.cancel();
                float[] fArr = this.n2;
                fArr[0] = 1.0f;
                fArr[1] = 0.0f;
                y3(1.0f);
                this.Q1 = n2();
            } else {
                int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? bm.m : 0);
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.a.getMeasuredWidth(), TLObject.FLAG_30);
                int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(this.a.getMeasuredHeight(), 0);
                int i = 0;
                int i2 = 0;
                while (true) {
                    d09 d09Var = this.d;
                    if (i >= d09Var.f.O2) {
                        break;
                    }
                    ig9 a = d09Var.a(null, d09Var.d(i));
                    View view = a.a;
                    this.d.t(a, i);
                    view.measure(makeMeasureSpec, makeMeasureSpec2);
                    i2 += view.getMeasuredHeight();
                    i++;
                }
                int max = Math.max(0, this.fragmentView.getMeasuredHeight() - ((n2() + i2) + currentActionBarHeight));
                dy8 dy8Var = this.a;
                dy8Var.setPadding(0, dy8Var.getPaddingTop(), 0, max);
            }
        }
        this.M.m(this.i1, user, 8);
    }

    public final void R3() {
        i46 i46Var;
        if (this.a0 == null || this.r == null) {
            return;
        }
        int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? bm.m : 0);
        bx8 bx8Var = this.a0;
        boolean z = this.G1;
        bx8Var.e = z;
        if (z && this.J1 == 2 && (i46Var = this.Y) != null) {
            this.a0.f = this.Y.getY() + (this.Y.getScaleY() * i46Var.getHeight());
            this.a0.setAlpha(this.T1);
            bx8 bx8Var2 = this.a0;
            float measuredWidth = this.a.getMeasuredWidth();
            bx8Var2.x = bm.M(74.0f);
            bx8Var2.setTranslationY(measuredWidth);
            bx8Var2.invalidate();
        } else {
            bx8Var.f = -1.0f;
            float f = currentActionBarHeight;
            float M = (this.Q1 + f) - bm.M((this.L4 || this.M4) ? 25.0f : 0.0f);
            float min = Math.min(bm.M(74.0f), M - f);
            bx8 bx8Var3 = this.a0;
            bx8Var3.x = min;
            bx8Var3.setTranslationY(M - min);
            bx8Var3.invalidate();
        }
        ImageView imageView = this.P0;
        if (imageView == null || imageView.getTag() == null) {
            return;
        }
        this.a0.getClass();
        if (this.P0.getVisibility() == 0) {
            this.P0.setVisibility(8);
        }
        if (this.P0.getTag() instanceof t7) {
            ((t7) this.P0.getTag()).setAlpha(1.0f);
        }
    }

    public final void S1() {
        if (this.fragmentView == null || !this.N6 || this.z2 == null || getParentActivity() == null) {
            return;
        }
        x09 x09Var = this.Z6;
        if (x09Var != null) {
            x09Var.b(this.z2);
            this.Z6.invalidate();
        } else {
            x09 x09Var2 = new x09(this, this.z2);
            this.Z6 = x09Var2;
            ((FrameLayout) this.fragmentView).addView(x09Var2, k1f.e(-1, -1, 55));
        }
    }

    public final void S2(ValueAnimator valueAnimator, float f, boolean z) {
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
        Y2(true);
        this.a.setAlpha(f2);
        this.b.setAlpha(1.0f - this.V1);
        this.b.setScaleX((this.V1 * 0.05f) + 1.0f);
        this.b.setScaleY((this.V1 * 0.05f) + 1.0f);
        this.P.setAlpha(1.0f - f2);
        this.Y.setAlpha(f2);
        this.f0.setAlpha(f2);
        py8 py8Var = this.v0;
        if (py8Var != null) {
            py8Var.setAlpha(f2);
        }
        this.f.setAlpha(f2);
        this.r.setAlpha(this.o6 ? 0.0f : f2);
        this.U0.getSearchField().setAlpha(f3);
        if (z && this.V1 < 0.7f) {
            eua euaVar = this.U0;
            if (euaVar.G.getWidth() != 0 && !euaVar.e.isFocused()) {
                euaVar.e.requestFocus();
                bm.H3(euaVar.e);
            }
        }
        this.U0.getSearchContainer().setVisibility(this.V1 < 0.5f ? 0 : 8);
        int i = this.V1 > 0.5f ? 0 : 8;
        eua euaVar2 = this.T0;
        if (euaVar2 != null) {
            euaVar2.setVisibility(i);
            this.T0.setAlpha(f2);
        }
        this.U0.setVisibility(i);
        this.actionBar.G(this.V1 < 0.5f);
        eua euaVar3 = this.T0;
        if (euaVar3 != null) {
            euaVar3.setAlpha(f2);
        }
        this.U0.setAlpha(f2);
        this.d1.invalidate();
        this.fragmentView.invalidate();
    }

    public final void S3() {
        if (this.Z0 == null || this.a1 == null) {
            return;
        }
        TLRPC.UserFull userFull = this.w2;
        int i = (userFull == null && this.v2 == null) ? 0 : userFull != null ? userFull.ttl_period : this.v2.ttl_period;
        this.t0.b(i);
        this.a1.u(i);
    }

    public final void T1(Context context) {
        xta xtaVar = this.simpleActionBar;
        if (xtaVar != null) {
            bm.E2(xtaVar);
        }
        cz8 cz8Var = new cz8(this, context, this.A0);
        this.simpleActionBar = cz8Var;
        cz8Var.setTitlesAlpha(0.0f);
        if (!this.r5 && !this.J0 && this.J1 != 0 && this.M1 && !this.N1) {
            this.simpleActionBar.setAlpha(0.0f);
        }
        this.simpleActionBar.setOccupyStatusBar(this.actionBar.getOccupyStatusBar());
        this.simpleActionBar.setMenuOverlayProvider(new gh0(this, (byte) 5));
        boolean z = this.J0;
        xta xtaVar2 = this.simpleActionBar;
        if (z) {
            xtaVar2.setBackButtonImage(R.drawable.outline_header_qr_24);
            this.simpleActionBar.setBackButtonContentDescription(kh6.M0(2131746166, null));
        } else {
            xtaVar2.setBackButtonImage(R.drawable.ic_ab_back);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new vv8(this, (byte) 3));
        if (this.J0) {
            return;
        }
        View backButton = this.simpleActionBar.getBackButton();
        backButton.setOnLongClickListener(new v0(this, backButton, (byte) 9));
    }

    public final void T2() {
        tb7.b(getParentActivity(), this.currentAccount, a(), true, null, new sb6(this, (byte) 18), this.A0);
    }

    public final void T3() {
        if (this.y5 != null) {
            by8 by8Var = this.O;
            boolean z = ((by8Var == null || !by8Var.isAttachedToWindow()) ? (float) bm.M(72.0f) : ((float) bm.M(232.0f)) - (((float) this.a.getMeasuredHeight()) - this.O.getY())) <= 0.0f;
            nn0 nn0Var = this.j6;
            nn0Var.a(z, true);
            float f = nn0Var.e;
            this.y5.setTranslationY(bm.X1(f, bm.M(60.0f), 0));
            this.y5.setAlpha(f);
            this.y5.setVisibility(f <= 0.0f ? 4 : 0);
            e41 e41Var = e41.x;
            if (e41Var != null) {
                e41Var.l();
            }
        }
    }

    public final void U2(TLRPC.EmojiStatus emojiStatus, TLRPC.User user, xt1 xt1Var) {
        ws5 b;
        String str;
        if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            v11.u(getParentActivity(), "https://" + getMessagesController().P2 + "/nft/" + ((TLRPC.TL_emojiStatusCollectible) emojiStatus).slug);
            return;
        }
        lt8 lt8Var = new lt8(this, this.currentAccount, user, null, null, this.A0);
        xt1Var.getLocationOnScreen(new int[2]);
        lt8Var.m2 = xt1Var.j0;
        lt8Var.n2 = xt1Var.k0;
        lt8Var.q2 = xt1Var.getScaleX();
        lt8Var.o2 = xt1Var.getLeft();
        lt8Var.p2 = xt1Var.getTop();
        lt8Var.r2 = xt1Var;
        Drawable rightDrawable = xt1Var.getRightDrawable();
        om omVar = this.G;
        if (rightDrawable == omVar && omVar != null) {
            Drawable drawable = omVar.f[0];
            if (drawable instanceof qm) {
                lt8Var.q2 *= 0.98f;
                TLRPC.Document document = ((qm) drawable).e;
                if (document != null) {
                    lf0 lf0Var = new lf0(getParentActivity());
                    tob d = vr3.d(document.thumbs, nwb.m6, 0.2f, false);
                    TLRPC.PhotoSize x = hf4.x(document.thumbs, 90, false, null, false);
                    if ("video/webm".equals(document.mime_type)) {
                        b = ws5.b(document);
                        if (d != null) {
                            d.e = 512;
                            d.f = 512;
                        }
                        str = "160_160_g";
                    } else {
                        if (d != null && pa7.L2(document, false)) {
                            d.e = 512;
                            d.f = 512;
                        }
                        b = ws5.b(document);
                        str = "160_160";
                    }
                    ws5 ws5Var = b;
                    String str2 = str;
                    lf0Var.setLayerNum(7);
                    lf0Var.setRoundRadius(bm.M(4.0f));
                    lf0Var.k(ws5Var, str2, ws5.c(x, document), "140_140", d, document);
                    if (((qm) this.G.f[0]).c()) {
                        lf0Var.setColorFilter(new PorterDuffColorFilter(nwb.w0(nwb.v6, this.A0), PorterDuff.Mode.SRC_IN));
                        lt8Var.t2 = pa7.j1(document);
                    } else {
                        lt8Var.t2 = pa7.j1(document);
                    }
                    lt8Var.s2 = lf0Var;
                    lt8Var.v2 = true;
                }
            }
        }
        showDialog(lt8Var);
    }

    public final void U3() {
        yl5 yl5Var = this.a7;
        if (yl5Var != null) {
            yl5Var.p(0.0f, (this.f.getScaleX() * this.f.getRightDrawableX()) + this.f.getX() + (-yl5Var.getPaddingLeft()));
            float V1 = bm.V1(this.m2, this.n2);
            this.a7.setTranslationY(((this.f.getY() + (-r2.getPaddingBottom())) - bm.M(24.0f)) + bm.X1(V1, bm.M(6.0f), -bm.M(12.0f)));
            this.a7.i(vo2.f(V1, this.b7, 1342177280));
            boolean z = this.Q1 >= ((float) bm.M(82.0f));
            Boolean bool = this.c7;
            if (bool == null || bool.booleanValue() != z) {
                ViewPropertyAnimator animate = this.a7.animate();
                this.c7 = Boolean.valueOf(z);
                js8.t(animate.alpha(z ? 1.0f : 0.0f), t63.g, 200L);
            }
        }
    }

    @Override // lt5
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        bm.f3(new jj1((lt5) this, inputFile, inputFile2, videoSize, d, str, photoSize2, photoSize, (byte) 5));
    }

    public final void V1(float f) {
        ValueAnimator ofFloat;
        boolean z = f > 0.0f;
        this.fragmentView.invalidate();
        AnimatorSet animatorSet = this.I6;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.I6 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        if (z) {
            ofFloat = ValueAnimator.ofFloat(0.0f, f);
            arrayList.add(ofFloat);
        } else {
            ofFloat = ValueAnimator.ofFloat(this.y0.getAlpha() / 255.0f, 0.0f);
            arrayList.add(ofFloat);
        }
        ofFloat.addUpdateListener(new fx8(this, (byte) 4));
        this.I6.playTogether(arrayList);
        this.I6.setDuration(z ? 150L : 220L);
        if (!z) {
            this.I6.addListener(new ry8(this, (byte) 7));
        }
        this.I6.start();
    }

    public final void V2(boolean z) {
        boolean c0 = we2.c0(this.F2);
        TLRPC.Chat chat = this.F2;
        dk.r(this, false, chat, null, false, c0 || z || (chat != null && chat.creator), z, !c0, new cx8(this, (byte) 12));
    }

    public final void V3() {
        if (getParentActivity() == null || this.V0 == null) {
            return;
        }
        if (getUserConfig().p()) {
            this.V0.setIcon(R.drawable.menu_profile_colors);
            return;
        }
        Drawable drawable = getParentActivity().getDrawable(R.drawable.menu_profile_colors_locked);
        drawable.setColorFilter(new PorterDuffColorFilter(nwb.w0(nwb.F8, this.A0), PorterDuff.Mode.SRC_IN));
        this.p7 = drawable;
        Drawable drawable2 = getParentActivity().getDrawable(R.drawable.msg_gallery_locked2);
        drawable2.setColorFilter(new PorterDuffColorFilter(vo2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
        this.V0.setIcon(new xc8(drawable, drawable2, bm.M(1.0f), -bm.M(1.0f)));
    }

    @Override // ypa
    public final void W() {
        int i;
        int i2;
        by8 by8Var = this.O;
        if (by8Var == null || this.r == null) {
            return;
        }
        int closestTab = by8Var.getClosestTab();
        int[] iArr = this.R.c;
        if (closestTab == 0) {
            if (iArr[7] <= 0 && iArr[6] <= 0) {
                int i3 = iArr[0];
                if (i3 <= 0) {
                    H3(kh6.M0(2131745073, null));
                    return;
                } else {
                    H3(kh6.G(i3, "Media", new Object[0]));
                    return;
                }
            }
            if (this.O.getPhotosVideosTypeFilter() == 1 || iArr[7] <= 0) {
                H3(kh6.G(iArr[6], "Photos", new Object[0]));
                return;
            }
            if (this.O.getPhotosVideosTypeFilter() == 2 || (i2 = iArr[6]) <= 0) {
                H3(kh6.G(iArr[7], "Videos", new Object[0]));
                return;
            }
            H3(kh6.G(i2, "Photos", new Object[0]) + ", " + kh6.G(iArr[7], "Videos", new Object[0]));
            return;
        }
        if (closestTab == 1) {
            int i4 = iArr[1];
            if (i4 <= 0) {
                H3(kh6.M0(2131750784, null));
                return;
            } else {
                H3(kh6.G(i4, "Files", new Object[0]));
                return;
            }
        }
        if (closestTab == 2) {
            int i5 = iArr[2];
            if (i5 <= 0) {
                H3(kh6.M0(2131743108, null));
                return;
            } else {
                H3(kh6.G(i5, "Voice", new Object[0]));
                return;
            }
        }
        if (closestTab == 3) {
            int i6 = iArr[3];
            if (i6 <= 0) {
                H3(kh6.M0(2131745075, null));
                return;
            } else {
                H3(kh6.G(i6, "Links", new Object[0]));
                return;
            }
        }
        if (closestTab == 4) {
            int i7 = iArr[4];
            if (i7 <= 0) {
                H3(kh6.M0(2131748054, null));
                return;
            } else {
                H3(kh6.G(i7, "MusicFiles", new Object[0]));
                return;
            }
        }
        if (closestTab == 5) {
            int i8 = iArr[5];
            if (i8 <= 0) {
                H3(kh6.M0(2131754875, null));
                return;
            } else {
                H3(kh6.G(i8, "GIFs", new Object[0]));
                return;
            }
        }
        if (closestTab == 6) {
            H3(kh6.G(this.w2.common_chats_count, "CommonGroups", new Object[0]));
            return;
        }
        if (closestTab == 7) {
            H3(this.r.getText());
            return;
        }
        if (closestTab == 8 || kra.x0(closestTab)) {
            boolean z = this.s2;
            by8 by8Var2 = this.O;
            if (z) {
                H3(by8Var2.Q(false));
                return;
            } else if (by8Var2.Y(closestTab) > 0) {
                H3(kh6.G(this.O.Y(closestTab), "ProfileStoriesCount", new Object[0]));
                return;
            } else {
                H3(kh6.M0(2131746291, null));
                return;
            }
        }
        if (closestTab == 13) {
            H3(this.O.Q(true));
            return;
        }
        if (closestTab == 9) {
            H3(kh6.G(this.O.Y(closestTab), "ProfileStoriesArchiveCount", new Object[0]));
            return;
        }
        if (closestTab == 10) {
            zh7 L0 = xi7.s1(this.currentAccount).L0(a());
            H3(kh6.G(L0 == null ? 0 : L0.b.size() + L0.c, this.s2 ? "Bots" : "Channels", new Object[0]));
            return;
        }
        if (closestTab != 12) {
            if (closestTab == 14) {
                goa goaVar = this.O.b0;
                H3(kh6.H(',', "ProfileGiftsCount", goaVar != null ? goaVar.getGiftsCount() : 0));
                return;
            } else {
                if (closestTab == 15) {
                    int i9 = iArr[8];
                    if (i9 <= 0) {
                        H3(kh6.M0(2131745067, null));
                        return;
                    } else {
                        H3(kh6.H(',', "ProfilePollsCount", i9));
                        return;
                    }
                }
                return;
            }
        }
        k1a F1 = getMessagesController().F1();
        long a = a();
        ArrayList arrayList = F1.j;
        int i10 = 0;
        while (true) {
            if (i10 >= arrayList.size()) {
                i = 0;
                break;
            }
            j1a j1aVar = (j1a) arrayList.get(i10);
            if (j1aVar.a == a) {
                i = j1aVar.e;
                break;
            }
            i10++;
        }
        H3(kh6.G(Math.max(1, i), "SavedMessagesCount", new Object[0]));
    }

    public final void W1(Canvas canvas, hf9 hf9Var, RectF rectF, float f, float f2, float f3) {
        Canvas canvas2;
        float f4;
        float f5;
        RectF rectF2;
        float f22 = f2();
        if (f22 < 1.0f) {
            f5 = f2;
            hf9.T0(canvas, rectF, f, f5, (1.0f - f22) * f3, this.A0);
            canvas2 = canvas;
            rectF2 = rectF;
            f4 = f;
        } else {
            canvas2 = canvas;
            f4 = f;
            f5 = f2;
            rectF2 = rectF;
        }
        float f6 = 0.0f;
        if (f22 <= 0.0f || this.fragmentView == null) {
            return;
        }
        View view = hf9Var;
        float f7 = 0.0f;
        while (view != null && view != this.fragmentView) {
            f6 += view.getX() - view.getScrollX();
            f7 += view.getY() - view.getScrollY();
            view = view.getParent() instanceof View ? (View) view.getParent() : null;
        }
        float f8 = f3 * f22;
        float scrollX = f6 + hf9Var.getScrollX();
        float scrollY = f7 + hf9Var.getScrollY();
        s09 s09Var = this.G5;
        Matrix matrix = s09Var.g;
        r45 r45Var = s09Var.h;
        if (s09Var.b != null) {
            matrix.set(s09Var.f);
            matrix.postTranslate(-scrollX, -scrollY);
            r45Var.b.set(matrix);
            r45Var.a(f4, f5, f8, canvas2, rectF2);
        }
    }

    public final void W3() {
        X3(this.E6);
    }

    public final void X1(int i, View view) {
        wz5 K = wz5.K(this, view);
        K.Z(this.a.a1(view, false));
        K.w = false;
        K.l(R.drawable.msg_copy, kh6.M0(2131751725, null), new sb6(this, (byte) 5), this.w2 != null);
        K.b(R.drawable.msg_edit, kh6.M0(2131751293, null), new sb6(this, (byte) 6), false);
        K.b(R.drawable.msg_delete, kh6.M0(2131745987, null), new xh7((Object) this, i, (byte) 12), true);
        K.c0();
    }

    public final boolean X2() {
        return getMessagesController().O1().J(a()) && !this.q1;
    }

    public final void X3(float f) {
        int T0;
        ni7 ni7Var = this.F6;
        if (ni7Var != null) {
            T0 = vo2.f(0.25f, ni7Var.m(nwb.I.o()), -1);
        } else {
            T0 = bm.T0(this.n6, 1.0f, nwb.w0(nwb.oi, this.A0), nwb.w0(nwb.Dj, this.A0));
        }
        int i = nwb.Dj;
        int f2 = vo2.f(this.K5, nwb.w0(i, this.A0), -1);
        int f3 = vo2.f(Math.max(this.n6, this.U5), vo2.f(f, T0, -1), f2);
        om omVar = this.G;
        if (omVar != null) {
            omVar.k(Integer.valueOf(f3));
        }
        om omVar2 = this.H;
        if (omVar2 != null) {
            omVar2.k(Integer.valueOf(vo2.f(this.n6, vo2.f(f, T0, -1711276033), nwb.w0(i, this.A0))));
        }
        this.e0.setColor(f3);
        this.E6 = f;
    }

    @Override // ypa
    public final boolean Y() {
        return this.A1;
    }

    public final boolean Y1(final int i, View view) {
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
                String M0 = kh6.M0(2131751725, null);
                String M02 = kh6.M0(2131743780, null);
                if (i == this.L3 || i == this.K3 || i == this.X2) {
                    str = userFull.about;
                    if (i == this.X2) {
                        M02 = kh6.M0(2131753706, null);
                    }
                } else if (i == this.P3) {
                    str = n18.k0(this.currentAccount, f, userFull.business_work_hours);
                    M0 = kh6.M0(2131746331, null);
                    M02 = kh6.M0(2131752735, null);
                } else if (i == this.Q3) {
                    str = userFull.business_location.address;
                    M0 = kh6.M0(2131746326, null);
                    M02 = kh6.M0(2131752667, null);
                } else if (i == this.M3) {
                    str = bkc.p(f);
                    if (str != null) {
                        str = "@".concat(str);
                    }
                    M0 = kh6.M0(2131746344, null);
                    M02 = kh6.M0(2131743253, null);
                } else if (i == this.H3) {
                    str = f.phone;
                    M02 = kh6.M0(2131746961, null);
                } else if (i == this.V2) {
                    str = UserInfoActivity.d0(this.w2.birthday);
                    M02 = kh6.M0(2131753701, null);
                } else {
                    str = null;
                }
                wz5 K = wz5.K(this, view);
                K.Z(this.a.a1(view, false));
                K.w = false;
                K.i = (byte) 3;
                if (i == this.Q3 && (tL_businessLocation = userFull.business_location) != null) {
                    if (tL_businessLocation.geo_point != null) {
                        K.b(R.drawable.msg_view_file, kh6.M0(2131746322, null), new sb6(this, (byte) 7), false);
                    }
                    K.b(R.drawable.msg_map, kh6.M0(2131746324, null), new sb6(this, (byte) 9), false);
                }
                byte b2 = 12;
                if (str != null) {
                    K.b(R.drawable.msg_copy, M0, new wd8(this, str, M02, b2), false);
                }
                final byte b3 = 1;
                if (i == this.P3) {
                    K.b(R.drawable.msg_edit, kh6.M0(2131746330, null), new sb6(this, (byte) 10), false);
                    K.b(R.drawable.msg_delete, kh6.M0(2131746329, null), new Runnable(this) { // from class: kx8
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
                                    RectF rectF = ProfileActivity.s7;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M03 = kh6.M0(2131752736, null);
                                    de deVar = alertDialog$Builder.a;
                                    deVar.S = M03;
                                    deVar.U = kh6.M0(2131752737, null);
                                    final byte b5 = 1;
                                    alertDialog$Builder.j(kh6.M0(2131745987, null), new vd() { // from class: mx8
                                        @Override // vd
                                        public final void m(de deVar2, int i3) {
                                            byte b6 = b5;
                                            int i4 = i2;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b6) {
                                                case 0:
                                                    RectF rectF2 = ProfileActivity.s7;
                                                    TL_account.updateBusinessLocation updatebusinesslocation = new TL_account.updateBusinessLocation();
                                                    userFull3.business_location = null;
                                                    userFull3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinesslocation, new ox8(profileActivity2, (byte) 2));
                                                    profileActivity2.p4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF3 = ProfileActivity.s7;
                                                    TL_account.updateBusinessWorkHours updatebusinessworkhours = new TL_account.updateBusinessWorkHours();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinessworkhours, new ox8(profileActivity2, (byte) 1));
                                                    profileActivity2.p4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                                    profileActivity.showDialog(deVar);
                                    break;
                                default:
                                    RectF rectF2 = ProfileActivity.s7;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = kh6.M0(2131752668, null);
                                    de deVar2 = alertDialog$Builder2.a;
                                    deVar2.S = M04;
                                    deVar2.U = kh6.M0(2131752669, null);
                                    final byte b6 = 0;
                                    alertDialog$Builder2.j(kh6.M0(2131745987, null), new vd() { // from class: mx8
                                        @Override // vd
                                        public final void m(de deVar22, int i3) {
                                            byte b62 = b6;
                                            int i4 = i2;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b62) {
                                                case 0:
                                                    RectF rectF22 = ProfileActivity.s7;
                                                    TL_account.updateBusinessLocation updatebusinesslocation = new TL_account.updateBusinessLocation();
                                                    userFull3.business_location = null;
                                                    userFull3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinesslocation, new ox8(profileActivity2, (byte) 2));
                                                    profileActivity2.p4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF3 = ProfileActivity.s7;
                                                    TL_account.updateBusinessWorkHours updatebusinessworkhours = new TL_account.updateBusinessWorkHours();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinessworkhours, new ox8(profileActivity2, (byte) 1));
                                                    profileActivity2.p4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(kh6.M0(2131752563, null), null);
                                    profileActivity.showDialog(deVar2);
                                    break;
                            }
                        }
                    }, true);
                } else if (i == this.Q3) {
                    K.b(R.drawable.msg_edit, kh6.M0(2131746325, null), new sb6(this, (byte) 11), false);
                    K.b(R.drawable.msg_delete, kh6.M0(2131746323, null), new Runnable(this) { // from class: kx8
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
                                    RectF rectF = ProfileActivity.s7;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M03 = kh6.M0(2131752736, null);
                                    de deVar = alertDialog$Builder.a;
                                    deVar.S = M03;
                                    deVar.U = kh6.M0(2131752737, null);
                                    final byte b5 = 1;
                                    alertDialog$Builder.j(kh6.M0(2131745987, null), new vd() { // from class: mx8
                                        @Override // vd
                                        public final void m(de deVar22, int i3) {
                                            byte b62 = b5;
                                            int i4 = i2;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b62) {
                                                case 0:
                                                    RectF rectF22 = ProfileActivity.s7;
                                                    TL_account.updateBusinessLocation updatebusinesslocation = new TL_account.updateBusinessLocation();
                                                    userFull3.business_location = null;
                                                    userFull3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinesslocation, new ox8(profileActivity2, (byte) 2));
                                                    profileActivity2.p4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF3 = ProfileActivity.s7;
                                                    TL_account.updateBusinessWorkHours updatebusinessworkhours = new TL_account.updateBusinessWorkHours();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinessworkhours, new ox8(profileActivity2, (byte) 1));
                                                    profileActivity2.p4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                                    profileActivity.showDialog(deVar);
                                    break;
                                default:
                                    RectF rectF2 = ProfileActivity.s7;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = kh6.M0(2131752668, null);
                                    de deVar2 = alertDialog$Builder2.a;
                                    deVar2.S = M04;
                                    deVar2.U = kh6.M0(2131752669, null);
                                    final byte b6 = 0;
                                    alertDialog$Builder2.j(kh6.M0(2131745987, null), new vd() { // from class: mx8
                                        @Override // vd
                                        public final void m(de deVar22, int i3) {
                                            byte b62 = b6;
                                            int i4 = i2;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b62) {
                                                case 0:
                                                    RectF rectF22 = ProfileActivity.s7;
                                                    TL_account.updateBusinessLocation updatebusinesslocation = new TL_account.updateBusinessLocation();
                                                    userFull3.business_location = null;
                                                    userFull3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinesslocation, new ox8(profileActivity2, (byte) 2));
                                                    profileActivity2.p4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF3 = ProfileActivity.s7;
                                                    TL_account.updateBusinessWorkHours updatebusinessworkhours = new TL_account.updateBusinessWorkHours();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinessworkhours, new ox8(profileActivity2, (byte) 1));
                                                    profileActivity2.p4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(kh6.M0(2131752563, null), null);
                                    profileActivity.showDialog(deVar2);
                                    break;
                            }
                        }
                    }, true);
                } else if (i == this.M3) {
                    K.b(R.drawable.msg_edit, kh6.M0(2131746286, null), new sb6(this, b2), false);
                } else if (i == this.L3 || i == this.K3 || i == this.X2) {
                    K.b(R.drawable.msg_edit, kh6.M0(2131746343, null), new sb6(this, (byte) 13), false);
                } else if (i == this.H3) {
                    K.b(R.drawable.menu_storage_path, kh6.M0(2131746312, null), new sb6(this, (byte) 14), false);
                } else if (i == this.V2) {
                    K.b(R.drawable.msg_edit, kh6.M0(2131746391, null), new Runnable(this) { // from class: jx8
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
                                    RectF rectF = ProfileActivity.s7;
                                    profileActivity.showDialog((vy0) dk.l(profileActivity.getParentActivity(), kh6.M0(2131751196, null), kh6.M0(2131751201, null), userFull2.birthday, new u75(profileActivity, userFull2, (byte) 22), new sb6(profileActivity, (byte) 15), false, false, profileActivity.A0).a);
                                    break;
                                case 1:
                                    RectF rectF2 = ProfileActivity.s7;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M03 = kh6.M0(2131753702, null);
                                    de deVar = alertDialog$Builder.a;
                                    deVar.S = M03;
                                    deVar.U = kh6.M0(2131753703, null);
                                    final byte b5 = 1;
                                    alertDialog$Builder.j(kh6.M0(2131745987, null), new vd() { // from class: lx8
                                        @Override // vd
                                        public final void m(de deVar2, int i2) {
                                            byte b6 = b5;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b6) {
                                                case 0:
                                                    RectF rectF3 = ProfileActivity.s7;
                                                    TL_account.updatePersonalChannel updatepersonalchannel = new TL_account.updatePersonalChannel();
                                                    updatepersonalchannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                    userFull3.personal_channel_id = 0L;
                                                    userFull3.personal_channel_message = 0;
                                                    userFull3.flags2 &= -65;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new ox8(profileActivity2, (byte) 0));
                                                    profileActivity2.j4(false, false);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.s7;
                                                    TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                    userFull3.birthday = null;
                                                    userFull3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().j2();
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new ox8(profileActivity2, (byte) 3));
                                                    profileActivity2.j4(false, false);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                                    profileActivity.showDialog(deVar);
                                    break;
                                default:
                                    RectF rectF3 = ProfileActivity.s7;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = kh6.M0(2131746348, null);
                                    de deVar2 = alertDialog$Builder2.a;
                                    deVar2.S = M04;
                                    deVar2.U = kh6.M0(2131746349, null);
                                    final byte b6 = 0;
                                    alertDialog$Builder2.j(kh6.M0(2131745987, null), new vd() { // from class: lx8
                                        @Override // vd
                                        public final void m(de deVar22, int i2) {
                                            byte b62 = b6;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b62) {
                                                case 0:
                                                    RectF rectF32 = ProfileActivity.s7;
                                                    TL_account.updatePersonalChannel updatepersonalchannel = new TL_account.updatePersonalChannel();
                                                    updatepersonalchannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                    userFull3.personal_channel_id = 0L;
                                                    userFull3.personal_channel_message = 0;
                                                    userFull3.flags2 &= -65;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new ox8(profileActivity2, (byte) 0));
                                                    profileActivity2.j4(false, false);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.s7;
                                                    TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                    userFull3.birthday = null;
                                                    userFull3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().j2();
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new ox8(profileActivity2, (byte) 3));
                                                    profileActivity2.j4(false, false);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(kh6.M0(2131752563, null), null);
                                    profileActivity.showDialog(deVar2);
                                    break;
                            }
                        }
                    }, false);
                    K.b(R.drawable.msg_delete, kh6.M0(2131745987, null), new Runnable(this) { // from class: jx8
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
                                    RectF rectF = ProfileActivity.s7;
                                    profileActivity.showDialog((vy0) dk.l(profileActivity.getParentActivity(), kh6.M0(2131751196, null), kh6.M0(2131751201, null), userFull2.birthday, new u75(profileActivity, userFull2, (byte) 22), new sb6(profileActivity, (byte) 15), false, false, profileActivity.A0).a);
                                    break;
                                case 1:
                                    RectF rectF2 = ProfileActivity.s7;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M03 = kh6.M0(2131753702, null);
                                    de deVar = alertDialog$Builder.a;
                                    deVar.S = M03;
                                    deVar.U = kh6.M0(2131753703, null);
                                    final byte b5 = 1;
                                    alertDialog$Builder.j(kh6.M0(2131745987, null), new vd() { // from class: lx8
                                        @Override // vd
                                        public final void m(de deVar22, int i2) {
                                            byte b62 = b5;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b62) {
                                                case 0:
                                                    RectF rectF32 = ProfileActivity.s7;
                                                    TL_account.updatePersonalChannel updatepersonalchannel = new TL_account.updatePersonalChannel();
                                                    updatepersonalchannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                    userFull3.personal_channel_id = 0L;
                                                    userFull3.personal_channel_message = 0;
                                                    userFull3.flags2 &= -65;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new ox8(profileActivity2, (byte) 0));
                                                    profileActivity2.j4(false, false);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.s7;
                                                    TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                    userFull3.birthday = null;
                                                    userFull3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().j2();
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new ox8(profileActivity2, (byte) 3));
                                                    profileActivity2.j4(false, false);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                                    profileActivity.showDialog(deVar);
                                    break;
                                default:
                                    RectF rectF3 = ProfileActivity.s7;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = kh6.M0(2131746348, null);
                                    de deVar2 = alertDialog$Builder2.a;
                                    deVar2.S = M04;
                                    deVar2.U = kh6.M0(2131746349, null);
                                    final byte b6 = 0;
                                    alertDialog$Builder2.j(kh6.M0(2131745987, null), new vd() { // from class: lx8
                                        @Override // vd
                                        public final void m(de deVar22, int i2) {
                                            byte b62 = b6;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b62) {
                                                case 0:
                                                    RectF rectF32 = ProfileActivity.s7;
                                                    TL_account.updatePersonalChannel updatepersonalchannel = new TL_account.updatePersonalChannel();
                                                    updatepersonalchannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                    userFull3.personal_channel_id = 0L;
                                                    userFull3.personal_channel_message = 0;
                                                    userFull3.flags2 &= -65;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new ox8(profileActivity2, (byte) 0));
                                                    profileActivity2.j4(false, false);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.s7;
                                                    TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                    userFull3.birthday = null;
                                                    userFull3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().j2();
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new ox8(profileActivity2, (byte) 3));
                                                    profileActivity2.j4(false, false);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(kh6.M0(2131752563, null), null);
                                    profileActivity.showDialog(deVar2);
                                    break;
                            }
                        }
                    }, true);
                } else if (i == this.R2) {
                    TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(userFull.personal_channel_id));
                    if (M03 != null && we2.K(M03, false) != null) {
                        K.b(R.drawable.msg_copy, kh6.M0(2131746347, null), new kk8(this, M03, (byte) 20), false);
                    }
                    K.b(R.drawable.msg_edit, kh6.M0(2131746350, null), new sb6(this, (byte) 8), false);
                    final byte b4 = 2;
                    K.b(R.drawable.msg_delete, kh6.M0(2131745987, null), new Runnable(this) { // from class: jx8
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
                                    RectF rectF = ProfileActivity.s7;
                                    profileActivity.showDialog((vy0) dk.l(profileActivity.getParentActivity(), kh6.M0(2131751196, null), kh6.M0(2131751201, null), userFull2.birthday, new u75(profileActivity, userFull2, (byte) 22), new sb6(profileActivity, (byte) 15), false, false, profileActivity.A0).a);
                                    break;
                                case 1:
                                    RectF rectF2 = ProfileActivity.s7;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M032 = kh6.M0(2131753702, null);
                                    de deVar = alertDialog$Builder.a;
                                    deVar.S = M032;
                                    deVar.U = kh6.M0(2131753703, null);
                                    final byte b5 = 1;
                                    alertDialog$Builder.j(kh6.M0(2131745987, null), new vd() { // from class: lx8
                                        @Override // vd
                                        public final void m(de deVar22, int i2) {
                                            byte b62 = b5;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b62) {
                                                case 0:
                                                    RectF rectF32 = ProfileActivity.s7;
                                                    TL_account.updatePersonalChannel updatepersonalchannel = new TL_account.updatePersonalChannel();
                                                    updatepersonalchannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                    userFull3.personal_channel_id = 0L;
                                                    userFull3.personal_channel_message = 0;
                                                    userFull3.flags2 &= -65;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new ox8(profileActivity2, (byte) 0));
                                                    profileActivity2.j4(false, false);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.s7;
                                                    TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                    userFull3.birthday = null;
                                                    userFull3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().j2();
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new ox8(profileActivity2, (byte) 3));
                                                    profileActivity2.j4(false, false);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                                    profileActivity.showDialog(deVar);
                                    break;
                                default:
                                    RectF rectF3 = ProfileActivity.s7;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = kh6.M0(2131746348, null);
                                    de deVar2 = alertDialog$Builder2.a;
                                    deVar2.S = M04;
                                    deVar2.U = kh6.M0(2131746349, null);
                                    final byte b6 = 0;
                                    alertDialog$Builder2.j(kh6.M0(2131745987, null), new vd() { // from class: lx8
                                        @Override // vd
                                        public final void m(de deVar22, int i2) {
                                            byte b62 = b6;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b62) {
                                                case 0:
                                                    RectF rectF32 = ProfileActivity.s7;
                                                    TL_account.updatePersonalChannel updatepersonalchannel = new TL_account.updatePersonalChannel();
                                                    updatepersonalchannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                    userFull3.personal_channel_id = 0L;
                                                    userFull3.personal_channel_message = 0;
                                                    userFull3.flags2 &= -65;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new ox8(profileActivity2, (byte) 0));
                                                    profileActivity2.j4(false, false);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.s7;
                                                    TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                    userFull3.birthday = null;
                                                    userFull3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().j2();
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new ox8(profileActivity2, (byte) 3));
                                                    profileActivity2.j4(false, false);
                                                    profileActivity2.getMessagesStorage().m2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(kh6.M0(2131752563, null), null);
                                    profileActivity.showDialog(deVar2);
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

    public final void Y2(boolean z) {
        float f;
        float f2;
        lf0 currentItemView;
        float f3;
        float f4;
        TLRPC.ChatFull chatFull;
        this.glassEngine.g();
        int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? bm.m : 0);
        float I1 = I1();
        c4();
        dy8 dy8Var = this.a;
        if (dy8Var != null && !this.G1) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) dy8Var.getLayoutParams();
            if (layoutParams.topMargin != currentActionBarHeight) {
                layoutParams.topMargin = currentActionBarHeight;
                this.a.setLayoutParams(layoutParams);
            }
        }
        v4(z);
        if (this.Y != null) {
            this.a.setTopGlowOffset((int) this.Q1);
            this.a.setOverScrollMode((this.Q1 <= ((float) n2()) || this.Q1 >= ((float) ((d2() + this.a.getMeasuredWidth()) - currentActionBarHeight))) ? 0 : 2);
        }
        if (this.Y != null && !this.A6 && this.G1) {
            H1();
            return;
        }
        int n2 = n2();
        if (this.Y != null) {
            if (this.a0 != null && this.f1 != 0) {
                this.a0.o(2, (!we2.T(this.F2) || this.F2.megagroup || (chatFull = this.v2) == null || chatFull.linked_chat_id == 0) ? false : true);
            }
            v4(z);
            float translationY = this.actionBar.getTranslationY() + (op9.v(I1, 1.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f, this.actionBar.getOccupyStatusBar() ? bm.m : 0) - bm.M(21.0f));
            if (this.G1) {
                this.b2 = translationY;
            } else {
                u29 u29Var = this.u0;
                if (u29Var != null) {
                    f4 = -bm.M(29.0f);
                    ou7 ou7Var = u29Var.n;
                    if (ou7Var != null && ou7Var.c) {
                        f4 = ou7Var.e.centerY();
                    }
                } else {
                    f4 = -bm.M(29.0f);
                }
                this.b2 = bm.U1(f4, this.actionBar.getTranslationY() + ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? bm.m : 0)) - bm.M(21.0f)), I1);
            }
            float f5 = this.G1 ? this.S1 : this.Q1;
            float f6 = n2;
            if (f5 > f6 || this.q2) {
                f = 2.0f;
                float w = j07.w(f5 - f6, (this.a.getMeasuredWidth() - currentActionBarHeight) - o2(), 1.0f, 0.0f);
                this.i2 = w;
                f2 = 18.0f;
                this.c2 = (bm.U1(2.2857144f, 3.2857144f, Math.min(1.0f, w * 3.0f)) / 100.0f) * 42.0f;
                this.d2 = 0.0f;
                py8 py8Var = this.v0;
                if (py8Var != null) {
                    py8Var.invalidate();
                }
                q29 q29Var = this.w0;
                if (q29Var != null) {
                    q29Var.invalidate();
                }
                float min = Math.min(bm.O(2000.0f), Math.max(bm.O(1100.0f), Math.abs(this.j2))) / bm.O(1100.0f);
                d2();
                boolean z2 = this.p2;
                int i = dv7.w4;
                float[] fArr = this.n2;
                if (!z2 || (!this.G0 && this.i2 < 0.33f)) {
                    if (this.q2) {
                        this.q2 = false;
                        dv7.e().k(i, Boolean.TRUE);
                        h4(true);
                        eua euaVar = this.T0;
                        if (euaVar != null) {
                            euaVar.u(21);
                            if (this.r0 != null) {
                                this.T0.u(33);
                                this.T0.u(34);
                                this.T0.u(35);
                                this.T0.S(36);
                                this.T0.S(31);
                            }
                        }
                        eua euaVar2 = this.U0;
                        if (euaVar2 != null) {
                            euaVar2.setEnabled(!this.z1);
                        }
                        this.N.f(false, min);
                        this.p0.b(min);
                        this.k2.cancel();
                        this.f0.getImageReceiver().u0 = true;
                        this.f0.getImageReceiver().w0(false);
                        float V1 = bm.V1(this.m2, fArr);
                        fArr[0] = V1;
                        fArr[1] = 0.0f;
                        this.k2.setInterpolator(t63.j);
                        boolean z3 = this.o2;
                        ValueAnimator valueAnimator = this.k2;
                        if (z3) {
                            valueAnimator.setDuration(0L);
                        } else {
                            valueAnimator.setDuration((long) ((V1 * 250.0f) / min));
                        }
                        this.d1.setBackgroundColor(nwb.w0(nwb.a7, this.A0));
                        if (!this.I0 && (currentItemView = this.o0.getCurrentItemView()) != null) {
                            boolean z4 = currentItemView.getImageReceiver().t() instanceof zlc;
                            my8 my8Var = this.f0;
                            if (z4) {
                                my8Var.b0 = false;
                            } else {
                                my8Var.b0 = true;
                                my8Var.setForegroundImageDrawable(currentItemView.getImageReceiver().u());
                            }
                        }
                        this.k2.addListener(new ry8(this, (byte) 6));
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
                    c2();
                    ValueAnimator valueAnimator2 = this.k2;
                    if (valueAnimator2 == null || !valueAnimator2.isRunning()) {
                        r3();
                        this.f.setTranslationY(this.f2);
                        this.r.setTranslationX(p2(this.g2, this.V6));
                        this.r.setTranslationY(q2(this.h2));
                        U3();
                    }
                } else {
                    if (!this.q2) {
                        if (this.T0 != null) {
                            boolean A2 = A2();
                            eua euaVar3 = this.T0;
                            if (A2) {
                                euaVar3.u(21);
                            } else {
                                euaVar3.S(21);
                            }
                            if (this.r0 != null) {
                                this.T0.S(36);
                                this.T0.S(34);
                                this.T0.S(35);
                                this.T0.u(33);
                                this.T0.u(31);
                            }
                        }
                        eua euaVar4 = this.U0;
                        if (euaVar4 != null) {
                            euaVar4.setEnabled(false);
                        }
                        this.q2 = true;
                        dv7.e().k(i, Boolean.TRUE);
                        h4(true);
                        this.N.f(true, min);
                        this.p0.b(min);
                        this.o0.setCreateThumbFromParent(true);
                        this.o0.getAdapter().g();
                        this.k2.cancel();
                        float V12 = bm.V1(this.m2, fArr);
                        fArr[0] = V12;
                        fArr[1] = 1.0f;
                        py8 py8Var2 = this.v0;
                        if (py8Var2 == null || py8Var2.x.isEmpty()) {
                            this.k2.setInterpolator(t63.j);
                            this.k2.setDuration((long) (((1.0f - V12) * 250.0f) / min));
                        } else {
                            this.k2.setInterpolator(new fb4((byte) 1));
                            this.k2.setDuration((long) ((((1.0f - V12) * 1.3f) * 250.0f) / min));
                        }
                        this.k2.addListener(new ry8(this, (byte) 5));
                        View m = this.c.m(0);
                        if (!this.P1 && m != null) {
                            this.O1 = true;
                            this.a.B0(((m.getTop() - this.a.getMeasuredWidth()) - d2()) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? bm.m : 0), (int) this.k2.getDuration(), (Interpolator) this.k2.getInterpolator());
                            this.a.P0 = false;
                        }
                        this.x6 = this.f.getTranslationY();
                        this.y6 = this.r.getTranslationY();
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
                        float M = (this.G1 && this.J1 == 2) ? (-(1.0f - this.T1)) * bm.M(50.0f) : 0.0f;
                        this.f.setTranslationX(bm.O(18.0f) - this.f.getLeft());
                        this.f.setTranslationY((((f7 - d2()) - bm.O(30.0f)) - this.f.getBottom()) + M);
                        this.r.setTranslationX(p2(bm.O(16.0f) - this.r.getLeft(), 0.0f));
                        this.r.setTranslationY(q2((((f7 - d2()) - bm.O(10.0f)) - this.r.getBottom()) + M));
                        U3();
                    }
                }
            } else {
                f = 2.0f;
                f2 = 18.0f;
            }
            boolean z5 = this.G1;
            if (z5 && this.J1 == 2) {
                float f8 = this.C6;
                float translationY2 = this.actionBar.getTranslationY() + (((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / f) + (this.actionBar.getOccupyStatusBar() ? bm.m : 0)) - (bm.p * 21.0f));
                this.f.setPivotY(r6.getMeasuredHeight());
                this.f.setScaleX(1.38f);
                this.f.setScaleY(1.38f);
                this.c2 = bm.X1(this.T1, 42, dv7.T1) / 100.0f;
                this.d2 = 0.0f;
                py8 py8Var3 = this.v0;
                if (py8Var3 != null) {
                    py8Var3.setExpandProgress(1.0f);
                }
                q29 q29Var2 = this.w0;
                if (q29Var2 != null) {
                    q29Var2.setExpandProgress(1.0f);
                }
                this.f0.setRoundRadiusForExpand((int) bm.U1(v2(), 0.0f, this.T1));
                this.Y.setTranslationX(bm.U1(f8, 0.0f, this.T1));
                this.Y.setTranslationY(bm.U1((float) Math.ceil(translationY2), 0.0f, this.T1));
                float measuredWidth = ((this.c2 * 100.0f) / 42.0f) * (this.Y.getMeasuredWidth() - bm.M(42.0f));
                this.i0.setTranslationX(this.Y.getX() + bm.M(16.0f) + measuredWidth);
                this.i0.setTranslationY(this.Y.getY() + bm.M(-10.0f) + measuredWidth);
                this.j0.setTranslationX(this.Y.getX() + bm.M(28.0f) + measuredWidth);
                this.j0.setTranslationY(this.Y.getY() + bm.M(26.5f) + measuredWidth);
                this.k0.setTranslationX(this.Y.getX() + bm.M(28.0f) + measuredWidth);
                this.k0.setTranslationY(this.Y.getY() + bm.M(24.0f) + measuredWidth);
                this.l0.setTranslationX(this.Y.getX() + bm.M(28.0f) + measuredWidth);
                this.l0.setTranslationY(this.Y.getY() + bm.M(24.0f) + measuredWidth);
                this.Y.setScaleX(this.c2);
                this.Y.setScaleY(this.c2);
                this.o0.setAlpha(0.0f);
                this.o0.setVisibility(0);
                my8 my8Var2 = this.f0;
                float f9 = this.T1;
                float f10 = this.c2;
                my8Var2.I = f9;
                my8Var2.J = f10;
                my8Var2.H = true;
                this.N.e(false, f9);
                this.actionBar.L(vo2.f(this.T1, this.F6 != null ? -1 : nwb.w0(nwb.v8, this.A0), -1), false);
                v1a v1aVar = this.L;
                if (v1aVar != null) {
                    v1aVar.b(vo2.f(this.T1, nwb.w0(nwb.h8, this.A0), -1275068417));
                }
                Drawable drawable = this.x;
                if (drawable != null) {
                    drawable.setColorFilter(this.F6 == null ? vo2.f(this.T1, nwb.w0(nwb.gd, this.A0), -1) : -1, PorterDuff.Mode.MULTIPLY);
                }
                n63 n63Var = this.J;
                if (n63Var != null) {
                    n63Var.a(this.T1);
                    this.f.invalidate();
                }
                n63 n63Var2 = this.K;
                if (n63Var2 != null) {
                    n63Var2.a(this.T1);
                    this.f.invalidate();
                }
                X3(this.T1);
                FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.Y.getLayoutParams();
                layoutParams3.width = (int) bm.U1(bm.O(100.0f), this.a.getMeasuredWidth() / this.c2, this.T1);
                layoutParams3.height = (int) bm.U1(bm.O(100.0f), (this.Q1 + currentActionBarHeight) / this.c2, this.T1);
                this.Y.requestLayout();
                U3();
            } else if (f5 <= f6) {
                if (z5) {
                    this.c2 = bm.X1(I1, 42, 96) / 100.0f;
                    this.d2 = 0.0f;
                    f3 = 1.0f;
                } else {
                    u29 u29Var2 = this.u0;
                    this.c2 = bm.U1(u29Var2 != null ? u29Var2.getHiddenAvatarSizeDp() : 24.0f, 96.0f, I1) / 100.0f;
                    f3 = 1.0f;
                    this.d2 = 1.0f - I1;
                }
                bx8 bx8Var = this.a0;
                if (bx8Var != null) {
                    if (this.G1) {
                        bx8Var.setAlpha(this.T1);
                    } else {
                        bx8Var.setAlpha(f3);
                    }
                }
                py8 py8Var4 = this.v0;
                if (py8Var4 != null) {
                    py8Var4.invalidate();
                }
                q29 q29Var3 = this.w0;
                if (q29Var3 != null) {
                    q29Var3.r = this.G1;
                    float l = Utilities.l((I1 - 0.3f) / 0.7f);
                    if (q29Var3.n != l) {
                        q29Var3.n = l;
                        q29Var3.invalidate();
                    }
                }
                float U1 = this.G1 ? bm.U1(s2(0), 1.12f, I1) : (0.12f * I1) + 1.0f;
                ValueAnimator valueAnimator3 = this.k2;
                if (valueAnimator3 == null || !valueAnimator3.isRunning()) {
                    this.Y.setScaleX(this.c2);
                    this.Y.setScaleY(this.c2);
                    c2();
                    this.Y.setTranslationY((float) Math.ceil(this.b2));
                    float M2 = (((this.c2 * 100.0f) / 42.0f) * bm.M(42.0f)) - bm.M(42.0f);
                    this.i0.setTranslationX(this.Y.getX() + bm.M(16.0f) + M2);
                    this.i0.setTranslationY(this.Y.getY() + bm.M(-10.0f) + M2);
                    this.j0.setTranslationX(this.Y.getX() + bm.M(28.0f) + M2);
                    this.j0.setTranslationY(this.Y.getY() + bm.M(26.5f) + M2);
                    this.k0.setTranslationX(this.Y.getX() + bm.M(28.0f) + M2);
                    this.k0.setTranslationY(this.Y.getY() + bm.M(24.0f) + M2);
                    this.l0.setTranslationX(this.Y.getX() + bm.M(28.0f) + M2);
                    this.l0.setTranslationY(this.Y.getY() + bm.M(24.0f) + M2);
                } else {
                    ValueAnimator valueAnimator4 = this.k2;
                    ry8 ry8Var = this.v6;
                    valueAnimator4.removeListener(ry8Var);
                    this.k2.addListener(ry8Var);
                }
                float O = ((bm.O(8.0f) + (this.Y.getScaleY() * this.Y.getHeight())) * (this.G1 ? this.T1 : I1)) + ((float) Math.floor(translationY));
                this.f2 = bh4.A(1.0f, this.T1, 0.0f, (bm.M(7.0f) * I1) + bm.M(1.3f) + O);
                this.h2 = (((float) Math.floor(bm.p * 11.0f)) * I1) + O + bm.M(24.0f);
                float M3 = this.G1 ? (this.C6 - bm.M(109.0f)) + bm.M(48.0f) : -bm.O(46.0f);
                p09 p09Var = this.Y6;
                if (p09Var != null) {
                    p09Var.setAlpha((int) (255.0f * I1));
                }
                int measuredWidth2 = this.a.getMeasuredWidth();
                this.f.setScaleX(U1);
                this.f.setScaleY(U1);
                float U12 = this.G1 ? bm.U1(s2(1), 1.0f, I1) : 1.0f;
                this.r.setScaleX(U12);
                this.r.setScaleY(U12);
                Z2(0, I1, false);
                FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
                float f11 = measuredWidth2 / f;
                float min2 = f11 - (((Math.min(this.f.getExactWidth(), layoutParams4.width) * U1) * 0.5f) + layoutParams4.leftMargin);
                float f12 = ((FrameLayout.LayoutParams) this.r.getLayoutParams()).width;
                float paddingLeft = (this.v5 || this.r.getExactWidth() > (f12 - ((float) this.r.getPaddingLeft())) - ((float) this.r.getPaddingRight())) ? 0.0f : this.r.getPaddingLeft();
                float min3 = f11 - ((Math.min(this.r.getExactWidth(), f12) * 0.5f) + (r7.leftMargin + paddingLeft));
                this.e2 = min2;
                this.g2 = min3;
                this.V6 = paddingLeft;
                if (this.G1) {
                    min2 = bm.U1(t2(M3, 0, this.f), min2, I1);
                    min3 = bm.U1(t2(M3, 1, this.r), min3, I1);
                }
                ValueAnimator valueAnimator5 = this.k2;
                if (valueAnimator5 == null || !valueAnimator5.isRunning()) {
                    this.f.setTranslationX(min2);
                    this.f.setTranslationY(this.f2);
                    this.r.setTranslationX(p2(min3, this.V6 * I1));
                    this.r.setTranslationY(q2(this.h2));
                }
                FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
                int i4 = layoutParams5.width;
                int min4 = Math.min(layoutParams5.width, (int) ((((bm.R1() ? bm.M(490.0f) : bm.q.x) - bm.M(f2)) / this.f.getScaleX()) - (this.f.getTranslationX() + layoutParams5.leftMargin)));
                layoutParams5.width = min4;
                if (min4 != i4) {
                    this.f.requestLayout();
                }
                U3();
            }
            ValueAnimator valueAnimator6 = this.k2;
            if (valueAnimator6 == null || !valueAnimator6.isRunning()) {
                Z2(0, I1, true);
            }
        }
        a4(currentActionBarHeight);
        if (I1 >= 1.0f) {
            this.f0.setAlpha(1.0f);
        }
    }

    public final void Y3() {
        this.e0.setScaleX(this.f.getScaleX());
        this.e0.setScaleY(this.f.getScaleY());
        this.e0.b((this.f.getScaleX() * this.f.getRightDrawableX()) + this.f.getX(), (this.f.getHeight() - (this.f.getScaleY() * (this.f.getHeight() - this.f.getRightDrawableY()))) + this.f.getY());
    }

    public final boolean Z1() {
        View view;
        if ((this.J0 || (!bm.R1() && !this.o2)) && this.f0.getImageReceiver().E() && !bm.D1()) {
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
                dy8 dy8Var = this.a;
                View G = dy8Var.G(view);
                ig9 U = G != null ? dy8Var.U(G) : null;
                if (U != null) {
                    Integer num = (Integer) this.Z1.get(Integer.valueOf(U.b()));
                    if (num != null) {
                        this.P1 = true;
                        this.a.A0(0, -(((this.a.getPaddingTop() - view.getTop()) - this.actionBar.getMeasuredHeight()) + num.intValue()), t63.h);
                        return true;
                    }
                }
            }
        }
        return false;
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
    public final void Z2(int i, float f, boolean z) {
        float scaleX;
        float f2;
        int i2;
        int i3;
        int ceil;
        ValueAnimator valueAnimator;
        if (this.Q1 > n2() || ((valueAnimator = this.k2) != null && valueAnimator.isRunning())) {
            scaleX = this.f.getScaleX();
        } else {
            if (f < 1.0f) {
                f2 = 1.12f;
                scaleX = 1.0f;
                int M = !bm.R1() ? bm.M(490.0f) : bm.q.x;
                xta xtaVar = this.simpleActionBar;
                int max = M - (((int) Math.max(bm.M(64.0f), (xtaVar == null ? xtaVar.E().getTargetPillWidth() : bm.M(46.0f)) + bm.M(18.0f))) << 1);
                int i4 = (int) (max / (i == 0 ? scaleX : 1.0f));
                if (i == 0) {
                    i2 = i;
                } else {
                    int M2 = M - (bm.M(18.0f) << 1);
                    int i5 = (int) (M2 / f2);
                    i2 = M2;
                    i = i5;
                }
                t63 t63Var = t63.i;
                int X1 = bm.X1(t63Var.getInterpolation(f), i4, i);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f.getLayoutParams();
                int i6 = layoutParams.width;
                layoutParams.width = (int) Math.ceil(X1);
                if (z) {
                    int min = Math.min(layoutParams.width, (int) (((M - bm.M(18.0f)) / this.f.getScaleX()) - (this.f.getTranslationX() + layoutParams.leftMargin)));
                    layoutParams.width = min;
                    if (min != i6) {
                        this.f.requestLayout();
                    }
                }
                int X12 = bm.X1(t63Var.getInterpolation(f), max, i2);
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.r.getLayoutParams();
                i3 = layoutParams2.width;
                ceil = (int) Math.ceil(X12);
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
        if (!bm.R1()) {
        }
        xta xtaVar2 = this.simpleActionBar;
        int max2 = M - (((int) Math.max(bm.M(64.0f), (xtaVar2 == null ? xtaVar2.E().getTargetPillWidth() : bm.M(46.0f)) + bm.M(18.0f))) << 1);
        int i42 = (int) (max2 / (i == 0 ? scaleX : 1.0f));
        if (i == 0) {
        }
        t63 t63Var2 = t63.i;
        int X13 = bm.X1(t63Var2.getInterpolation(f), i42, i);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
        int i62 = layoutParams3.width;
        layoutParams3.width = (int) Math.ceil(X13);
        if (z) {
        }
        int X122 = bm.X1(t63Var2.getInterpolation(f), max2, i2);
        FrameLayout.LayoutParams layoutParams22 = (FrameLayout.LayoutParams) this.r.getLayoutParams();
        i3 = layoutParams22.width;
        ceil = (int) Math.ceil(X122);
        layoutParams22.width = ceil;
        if (i3 == ceil) {
        }
    }

    public final void Z3() {
        if (this.q1 || !we2.c0(this.F2)) {
            return;
        }
        cx7 notificationsController = getNotificationsController();
        notificationsController.getMessagesStorage().a.b(new tg2((Object) notificationsController, -this.f1, (Object) new ux8(this, (byte) 0), (byte) 6));
    }

    public final long a() {
        long j = this.i1;
        if (j != 0) {
            return j;
        }
        long j2 = this.e1;
        return j2 != 0 ? j2 : -this.f1;
    }

    public final void a2() {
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

    public final void a4(float f) {
        e09 e09Var;
        ValueAnimator valueAnimator;
        if (this.q2 || ((e09Var = this.N) != null && (valueAnimator = e09Var.h) != null && valueAnimator.isRunning())) {
            ViewGroup.LayoutParams layoutParams = this.N.getLayoutParams();
            layoutParams.width = this.a.getMeasuredWidth();
            layoutParams.height = (int) (this.Q1 + f);
            this.N.requestLayout();
        }
        r09 r09Var = this.d1;
        if (r09Var != null) {
            r09Var.F.setTranslate(0.0f, this.b2 - r09Var.y);
            r09 r09Var2 = this.d1;
            RadialGradient radialGradient = r09Var2.E;
            if (radialGradient != null) {
                radialGradient.setLocalMatrix(r09Var2.F);
            }
            this.d1.invalidate();
        }
        Y3();
        R3();
        k4();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(nwb.m6));
        hashSet.add(Integer.valueOf(nwb.z6));
        hashSet.add(Integer.valueOf(nwb.e7));
        hashSet.add(Integer.valueOf(nwb.f7));
        hashSet.add(Integer.valueOf(nwb.L6));
        hashSet.add(Integer.valueOf(nwb.K6));
        hashSet.add(Integer.valueOf(nwb.J6));
        hashSet.add(Integer.valueOf(nwb.wj));
        hashSet.add(Integer.valueOf(nwb.vj));
        hashSet.add(Integer.valueOf(nwb.uj));
        hashSet.add(Integer.valueOf(nwb.U7));
        hashSet.add(Integer.valueOf(nwb.T7));
        hashSet.add(Integer.valueOf(nwb.S7));
        hashSet.add(Integer.valueOf(nwb.R7));
        hashSet.add(Integer.valueOf(nwb.Q7));
        hashSet.add(Integer.valueOf(nwb.P7));
        hashSet.add(Integer.valueOf(nwb.O7));
        hashSet.add(Integer.valueOf(nwb.J7));
        hashSet.add(Integer.valueOf(nwb.ji));
        hashSet.add(Integer.valueOf(nwb.I6));
        hashSet.add(Integer.valueOf(nwb.i6));
        hashSet.add(Integer.valueOf(nwb.h8));
        hashSet.add(Integer.valueOf(nwb.qi));
        hashSet.add(Integer.valueOf(nwb.ki));
        hashSet.add(Integer.valueOf(nwb.gd));
        hashSet.add(Integer.valueOf(nwb.f8));
    }

    public final boolean b2() {
        jq5 jq5Var;
        if (this.J1 == 0 || (jq5Var = this.parentLayout) == null || jq5Var.getFragmentStack() == null || this.parentLayout.getFragmentStack().size() < 2 || !(this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2) instanceof kw1)) {
            return false;
        }
        finishFragment();
        return true;
    }

    public final void b3(boolean z) {
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e1));
        if (X1 != null) {
            if (this.s2 && !xi7.K2(X1)) {
                if (!this.k1 || z) {
                    dk.r(this, false, this.F2, X1, this.E2 != null, true, false, true, new yx8(this, X1));
                    return;
                } else {
                    getMessagesController().u5(new sb6(this, (byte) 28), this.e1);
                    finishFragment();
                    return;
                }
            }
            if (this.k1) {
                getMessagesController().u5(null, this.e1);
                if (m41.a(this)) {
                    m41.d(this, false).j();
                    return;
                }
                return;
            }
            if (this.l1) {
                dk.g0(this, this.e1, X1, null, this.E2, false, null, new kg1(this, (byte) 5), this.A0);
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.A0, getParentActivity());
            String M0 = kh6.M0(2131753677, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = bm.V2(kh6.a0("AreYouSureBlockContact2", null, 2131754104, sx2.m(0, X1.first_name, X1.last_name)));
            alertDialog$Builder.j(kh6.M0(2131753678, null), new cx8(this, (byte) 11));
            alertDialog$Builder.g(kh6.M0(2131752563, null), null);
            showDialog(deVar);
            TextView textView = (TextView) deVar.d(-1);
            if (textView != null) {
                lxb.X(textView, nwb.q7, this.A0);
            }
        }
    }

    public final void b4() {
        float min = Math.min(this.d2, 0.25f) / 0.25f;
        boolean z = this.q1;
        u29 u29Var = this.u0;
        if (z) {
            u29Var.setAlpha(1.0f - min);
            this.u0.setBlurIntensity(0.0f);
            this.u0.setGooeyEnabled(false);
            this.u0.setVisibility(this.d2 >= 1.0f ? 8 : 0);
        } else {
            u29Var.setHideProgress(this.d2);
        }
        py8 py8Var = this.v0;
        if (py8Var != null && this.J1 != 2) {
            float f = this.d2;
            py8Var.setAlpha(f > 0.0f ? bm.U1(1.0f, 0.0f, bm.A1(f, 0.0f, 0.5f)) : 1.0f);
        }
        d4();
    }

    public final void c2() {
        if (this.a == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Y.getLayoutParams();
        float h = nq1.h(layoutParams.width, this.c2, 0.5f, this.a.getMeasuredWidth() / 2.0f);
        this.a2 = h;
        if (this.G1) {
            h = bm.U1(this.C6, h, this.T1);
            this.a2 = h;
        }
        this.Y.setTranslationX(h);
    }

    public final void c3(boolean z) {
        boolean z2 = false;
        if (this.e1 != 0) {
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e1));
            if (X1 != null) {
                TLRPC.UserFull userFull = this.w2;
                if (userFull != null && userFull.video_calls_available) {
                    z2 = true;
                }
                ptc.m(X1, z, z2, getParentActivity(), this.w2, getAccountInstance());
                return;
            }
            return;
        }
        if (this.f1 != 0) {
            ue2 g1 = getMessagesController().g1(this.f1, false, null);
            TLRPC.Chat chat = this.F2;
            if (g1 != null) {
                ptc.l(chat, null, false, null, getParentActivity(), this, getAccountInstance());
                return;
            }
            k5 accountInstance = getAccountInstance();
            if (getParentActivity() != null) {
                r16.y0(getParentActivity(), -chat.id, accountInstance, new ic8((Object) chat, (Object) this, (Object) accountInstance, (byte) 20));
            }
        }
    }

    public final void c4() {
        if (this.simpleActionBar != null) {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null && aVar.getVisibility() != 4) {
                this.actionBar.setVisibility(4);
            }
            float I1 = 1.0f - ((1.0f - I1()) * this.simpleActionBar.getActionModeFactor());
            pu puVar = this.Z;
            if (puVar == null || this.R1 == I1) {
                return;
            }
            this.R1 = I1;
            puVar.invalidate();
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
        this.F6 = null;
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
        jq5 jq5Var;
        jq5 jq5Var2;
        LaunchActivity launchActivity;
        iw1 iw1Var;
        r14 r14Var;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        org.telegram.ui.ActionBar.e lastFragment = this.parentLayout.getLastFragment();
        if ((lastFragment instanceof kw1) && (iw1Var = ((kw1) lastFragment).Da) != null && (r14Var = iw1Var.f) != null) {
            if (r14Var != null) {
                TLRPC.ChatTheme chatTheme = r14Var.d;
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
        f30 f30Var = new f30(this, context, this.A0, (byte) 5);
        boolean z = true;
        f30Var.setForceSkipTouches(true);
        f30Var.setBackgroundColor(0);
        f30Var.K(this.F6 != null ? 553648127 : nwb.w0(nwb.f8, this.A0), false);
        int i = nwb.v8;
        f30Var.L(nwb.w0(i, this.A0), false);
        f30Var.L(nwb.w0(i, this.A0), true);
        f30Var.setCastShadows(false);
        f30Var.setAddToContainer(false);
        f30Var.setClipContent(true);
        if (!this.J0 && (((jq5Var = this.parentLayout) == null || !((ActionBarLayout) jq5Var).b) && ((bm.R1() || this.inBubbleMode) && (!bm.R1() || this.inBubbleMode || (jq5Var2 = this.parentLayout) == null || (launchActivity = LaunchActivity.H1) == null || jq5Var2 != launchActivity.r0)))) {
            z = false;
        }
        f30Var.setOccupyStatusBar(z);
        if (!this.J0) {
            f30Var.setBackButtonDrawable(new oe0(false));
            f30Var.getBackButton().setTranslationX(bm.M(2.0f));
            ImageView backButton = f30Var.getBackButton();
            backButton.setOnLongClickListener(new v0(this, backButton, (byte) 8));
            return f30Var;
        }
        f30Var.setBackButtonDrawable(new oe0(false));
        f30Var.getBackButton().setTranslationX(bm.M(2.0f));
        f30Var.e.setContentDescription(kh6.M0(2131746166, null));
        f30Var.e.setImageResource(R.drawable.outline_header_qr_24);
        f30Var.e.setColorFilter(nwb.w0(i, this.A0), PorterDuff.Mode.SRC_IN);
        f30Var.e.setOnClickListener(new ix8(this, (byte) 4));
        return f30Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0035, code lost:
    
        if (r4 != null) goto L17;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v287, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v292 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2, types: [boolean, byte, int] */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r9v35 */
    /* JADX WARN: Type inference failed for: r9v36, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r9v37 */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        sm0 sm0Var;
        int i;
        TLRPC.UserFull userFull;
        TLRPC.ChatFull chatFull;
        ?? r13;
        TLRPC.Document document;
        int i2;
        Object obj;
        iwb iwbVar;
        byte b;
        ?? r9;
        int i3;
        TLRPC.UserFull userFull2;
        TLRPC.ChatParticipants chatParticipants;
        iw1 iw1Var;
        r14 r14Var;
        nwb.X(context);
        ?? r0 = 0;
        nwb.J(context, false);
        org.telegram.ui.ActionBar.e lastFragment = this.parentLayout.getLastFragment();
        StateListAnimator stateListAnimator = null;
        if ((lastFragment instanceof kw1) && (iw1Var = ((kw1) lastFragment).Da) != null && (r14Var = iw1Var.f) != null) {
            if (r14Var != null) {
                TLRPC.ChatTheme chatTheme = r14Var.d;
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
        this.Q1 = n2();
        this.actionBar.setActionBarMenuOnItemClick(new iz8(this, context));
        by8 by8Var = this.O;
        if (by8Var != null) {
            by8Var.P0();
        }
        long j = this.i1;
        if (j == 0) {
            j = this.e1;
            if (j == 0) {
                j = -this.f1;
            }
        }
        this.fragmentView = new kz8(this, context);
        prc prcVar = new prc(this.fragmentView);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        sm0 sm0Var2 = this.k7;
        sm0Var2.e(prcVar, viewGroup);
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        if (this.s1) {
            this.y5 = new FrameLayout(context);
            this.z5 = new FrameLayout[2];
            this.C5 = new l61[2];
            this.e6 = new mz8[2];
            int i4 = 0;
            for (int i5 = 2; i4 < i5; i5 = 2) {
                mz8[] mz8VarArr = this.e6;
                mz8 mz8Var = new mz8(context);
                mz8VarArr[i4] = mz8Var;
                qm0 b2 = getBaseSimpleGlass().c.b(mz8Var, new jm0(nwb.d6, this.A0));
                b2.r(bm.M(8.0f));
                b2.s(bm.M(22.0f));
                mz8Var.setBackground(b2);
                this.z5[i4] = new FrameLayout(context);
                this.C5[i4] = new l61(context, this.A0);
                this.C5[i4].setRoundRadius(bm.M(19.0f));
                this.C5[i4].setUseWrapContent(true);
                this.C5[i4].setPadding(bm.M(16.0f), r0, bm.M(16.0f), r0);
                if (i4 == 0) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
                    this.A5 = spannableStringBuilder;
                    spannableStringBuilder.setSpan(new wo2(R.drawable.filled_premium_camera), r0, 1, 33);
                    this.A5.append((CharSequence) "  ").append((CharSequence) kh6.L0(2131744399));
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("c");
                    this.B5 = spannableStringBuilder2;
                    spannableStringBuilder2.setSpan(new wo2(R.drawable.filled_add_album), r0, 1, 33);
                    this.B5.append((CharSequence) "  ").append((CharSequence) kh6.L0(2131744394));
                    this.C5[i4].h(this.A5, r0);
                } else {
                    this.C5[i4].h(kh6.L0(2131744073), r0);
                }
                mz8Var.setOnClickListener(new w0(this, i4, (byte) 21));
                w7f.b(mz8Var, 0.02f, 1.2f);
                this.C5[i4].setStateListAnimator(stateListAnimator);
                mz8Var.addView(this.C5[i4], k1f.e(-2, -1, 17));
                this.z5[i4].addView(mz8Var, k1f.e(-2, 60, 1));
                this.y5.addView(this.z5[i4], k1f.e(-1, -1, 87));
                if (i4 == 1 || !getMessagesController().l5()) {
                    z3(this.z5[i4], 1.0f);
                }
                i4++;
                r0 = 0;
                stateListAnimator = null;
            }
        }
        TLRPC.ChatFull chatFull2 = this.v2;
        ArrayList arrayList = (chatFull2 == null || (chatParticipants = chatFull2.participants) == null || chatParticipants.participants.size() <= 5) ? null : this.D2;
        if (this.x1) {
            sm0Var = sm0Var2;
            i = 6;
        } else if (this.t1 && (((userFull = this.w2) != null && userFull.stargifts_count > 0) || ((chatFull = this.v2) != null && chatFull.stargifts_count > 0))) {
            this.w1 = true;
            sm0Var = sm0Var2;
            i = 14;
        } else if (this.r1) {
            sm0Var = sm0Var2;
            i = 10;
        } else {
            sm0Var = sm0Var2;
            i = arrayList != null ? 7 : -1;
        }
        T1(context);
        sm0 sm0Var3 = sm0Var;
        cra craVar = this.R;
        TLRPC.UserFull userFull3 = this.w2;
        long j2 = j;
        by8 by8Var2 = new by8(this, context, j2, craVar, userFull3 != null ? userFull3.common_chats_count : 0, this.D2, this.v2, userFull3, i, this.y1, this, this, this.O5, getBaseSimpleGlass().c);
        this.O = by8Var2;
        by8Var2.setLayoutParams(new uf9(-1, -1));
        byte b3 = 4;
        byte b4 = 3;
        if (this.e1 == 0 || this.r0 == null || this.s1) {
            this.c0 = new d39(context);
            t09 t09Var = new t09(context);
            this.d0 = t09Var;
            this.c0.setTrailingView(t09Var);
            a19 a19Var = this.f6;
            if (a19Var != null) {
                this.c0.setGlassFactory(a19Var.c);
            }
            this.d0.setOnClickListener(new ix8(this, (byte) 2));
            this.c0.setColor(this.F6);
            TLRPC.UserFull userFull4 = this.w2;
            if (userFull4 != null && (document = userFull4.saved_music) != null) {
                this.c0.setMusicDocument(document);
            }
            this.c0.setOnClickListener(new ix8(this, b4));
            this.a0 = new bx8(context, bm.M(74.0f));
            x3();
            r13 = 0;
            l4(false);
            this.a0.setOnActionClickListener(new cx8(this, b3));
        } else {
            r13 = 0;
        }
        dua E = this.simpleActionBar.E();
        if (this.e1 == getUserConfig().n && !this.s1 && sx2.r(this.currentAccount).v(7) == null) {
            sx2.r(this.currentAccount).C();
        }
        byte b5 = 20;
        if (this.r0 != null && !this.s1) {
            eua a = E.a(32, R.drawable.outline_header_search);
            a.M();
            a.K(new z20(this, b5));
            this.U0 = a;
            a.setContentDescription(kh6.L0(2131745423));
            this.U0.setSearchFieldHint(kh6.L0(2131745423));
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
        eua a2 = E.a(16, R.drawable.profile_video);
        this.R0 = a2;
        a2.setContentDescription(kh6.L0(2131743199));
        if (this.f1 != 0) {
            this.Q0 = E.a(15, R.drawable.msg_voicechat2);
            boolean W = we2.W(this.F2);
            eua euaVar = this.Q0;
            if (W) {
                euaVar.setContentDescription(kh6.L0(2131743032));
            } else {
                euaVar.setContentDescription(kh6.L0(2131742891));
            }
        } else {
            eua a3 = E.a(15, R.drawable.call);
            this.Q0 = a3;
            a3.setContentDescription(kh6.L0(2131752608));
        }
        if (this.s1) {
            eua a4 = E.a(41, R.drawable.group_edit_profile);
            this.S0 = a4;
            a4.setContentDescription(kh6.L0(2131751293));
        } else {
            eua a5 = E.a(12, R.drawable.group_edit_profile);
            this.S0 = a5;
            a5.setContentDescription(kh6.L0(2131751293));
        }
        eua a6 = E.a(10, R.drawable.ic_ab_other);
        this.T0 = a6;
        a6.setSubMenuDelegate(new cy8(this));
        ImageView imageView = new ImageView(context);
        this.Y0 = imageView;
        lxb.s(imageView, nwb.v8, this.A0, PorterDuff.Mode.MULTIPLY);
        bm.T3(0.8f, this.Y0, r13, r13);
        this.Y0.setImageResource(R.drawable.msg_mini_autodelete_timer);
        this.T0.addView(this.Y0, k1f.d(12, 12.0f, 19, 8.0f, 2.0f, 0.0f, 0.0f));
        this.T0.setContentDescription(kh6.L0(2131754834));
        this.T0.L(sm0Var3, v2e.h(this.resourceProvider));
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
        Q1(r13);
        this.d = new d09(this, context);
        this.e = new o09(this, context);
        zc0 zc0Var = new zc0();
        this.q0 = zc0Var;
        zc0Var.p = 2.3809524f;
        byte b6 = 1;
        zc0Var.l = true;
        this.fragmentView.setWillNotDraw(r13);
        kz8 kz8Var = (kz8) this.fragmentView;
        this.s5 = kz8Var;
        kz8Var.setClipChildren(r13);
        dy8 dy8Var = new dy8(this, context, this.A0);
        this.a = dy8Var;
        dy8Var.setLegacySections(r13);
        this.a.y1();
        dy8 dy8Var2 = this.a;
        dy8Var2.getClass();
        dy8Var2.setSectionsOverscanTop(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + bm.m);
        this.a.setSectionsBackgroundDrawer(new cx8(this, (byte) 5));
        this.a.setVerticalScrollBarEnabled(r13);
        dqc dqcVar = new dqc(this.a, (ViewGroup) this.fragmentView, new uh5(this, (byte) 1));
        dqcVar.h = true;
        ey8 ey8Var = new ey8(this);
        this.a.setItemAnimator(ey8Var);
        ey8Var.e = (short) 320;
        ey8Var.d = (short) 320;
        ey8Var.c = (short) 320;
        ey8Var.m = r13;
        ey8Var.C = r13;
        t63 t63Var = t63.h;
        ey8Var.o(t63Var);
        this.a.setClipToPadding(r13);
        this.a.setClipChildren(r13);
        this.a.setHideIfEmpty(r13);
        fy8 fy8Var = new fy8(this);
        this.c = fy8Var;
        fy8Var.i1(1);
        fy8 fy8Var2 = this.c;
        fy8Var2.r = r13;
        this.a.setLayoutManager(fy8Var2);
        this.a.setGlowColor(r13);
        this.a.setAdapter(this.d);
        frameLayout.addView(this.a, k1f.e(-1, -1, 51));
        this.a.setOnItemClickListener(new yt0((Object) this, (Object) context, j2, (byte) 6));
        this.a.setOnItemLongClickListener(new iy8(this, context));
        if (this.r1 || this.t1 || this.x1) {
            p4();
            K();
            this.L6 = true;
            this.J6 = this.N4;
            this.K6 = r13;
        }
        if (this.U0 != null) {
            hf9 hf9Var = new hf9(context);
            this.b = hf9Var;
            hf9Var.setVerticalScrollBarEnabled(r13);
            this.b.setLayoutManager(new ra6(1, r13));
            lxb.H(this.b, nwb.e8, this.A0);
            this.b.setAdapter(this.e);
            iwbVar = null;
            this.b.setItemAnimator(null);
            this.b.setVisibility(8);
            this.b.setLayoutAnimation(null);
            lxb.h(nwb.d6, this.A0, this.b);
            frameLayout.addView(this.b, k1f.e(-1, -1, 51));
            this.b.setOnItemClickListener(new lk4(this, (byte) 27));
            this.b.setOnItemLongClickListener(new cx8(this, (byte) 6));
            this.b.setOnScrollListener(new jy8(this, r13));
            this.b.w1(1, true);
            kbb kbbVar = new kbb(context);
            this.P = kbbVar;
            kbbVar.setAnimateLayoutChange(true);
            this.P.e.setVisibility(8);
            this.P.setVisibility(8);
            frameLayout.addView(this.P);
            this.e.H();
        } else {
            iwbVar = null;
        }
        if (this.E1 != 0) {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.E1));
            if (this.H2 == null) {
                TLRPC.TL_channels_getParticipant tL_channels_getParticipant = new TLRPC.TL_channels_getParticipant();
                tL_channels_getParticipant.channel = xi7.i1(M0);
                tL_channels_getParticipant.participant = getMessagesController().j1(this.e1);
                getConnectionsManager().sendRequest(tL_channels_getParticipant, new ox8(this, (byte) 4));
            }
            b6 b6Var = new b6(context, (byte) 29);
            b6Var.setWillNotDraw(r13);
            b6Var.setPadding(r13, r13, r13, bm.n);
            frameLayout.addView(b6Var, k1f.a(-1.0f, (bm.n / bm.p) + 51.0f, 83));
            b6Var.setOnClickListener(new px8(this, M0, b6));
            TextView textView = new TextView(context);
            lxb.X(textView, nwb.p7, this.A0);
            textView.setTextSize(1, 15.0f);
            b = 17;
            textView.setGravity(17);
            textView.setTypeface(bm.o());
            textView.setText(kh6.L0(2131753713));
            b6Var.addView(textView, k1f.d(-2, -2.0f, 17, 0.0f, 1.0f, 0.0f, 0.0f));
            this.a.setPadding(r13, n2(), r13, bm.M(48.0f));
            this.a.setBottomGlowOffset(bm.M(48.0f));
        } else {
            b = 17;
            this.a.setPadding(r13, n2(), r13, r13);
        }
        r09 r09Var = new r09(this, context);
        this.d1 = r09Var;
        r09Var.a(this.F6, r13);
        this.d1.setBackgroundColor(getThemedColor(nwb.a7));
        frameLayout.addView(this.d1);
        yn ynVar = new yn(context);
        this.e0 = ynVar;
        ynVar.setPivotX(bm.M(30.0f));
        this.e0.setPivotY(bm.M(30.0f));
        this.Y = new i46(b, context, this);
        this.Z = new pu((byte) 23, context, (Object) this);
        ImageReceiver imageReceiver = new ImageReceiver(this.Z);
        this.x5 = imageReceiver;
        imageReceiver.q0(bm.M(11.0f));
        bm.T3(1.0f, this.Z, true, r13);
        this.Z.setClipChildren(r13);
        frameLayout.addView(this.Z, k1f.d(-1, -1.0f, 8388611, 0.0f, 0.0f, 0.0f, 0.0f));
        this.Y.setPivotX(0.0f);
        this.Y.setPivotY(0.0f);
        u29 u29Var = new u29(context);
        this.u0 = u29Var;
        u29Var.addView(this.Y, k1f.e(100, 100, 51));
        this.Z.addView(this.u0, k1f.c(-1.0f, -1));
        my8 my8Var = new my8(context);
        this.f0 = my8Var;
        my8Var.v(d2());
        this.f0.getImageReceiver().x0 = true;
        this.f0.setRoundRadiusForExpand(v2());
        this.f0.setPivotX(0.0f);
        this.f0.setPivotY(0.0f);
        this.Y.addView(this.f0, k1f.c(-1.0f, -1));
        this.f0.setOnClickListener(new ix8(this, (byte) 9));
        this.f0.setHasStories(X2());
        this.f0.setOnLongClickListener(new xt(this, (byte) 11));
        ih5 ih5Var = new ih5(this, context);
        this.h0 = ih5Var;
        ih5Var.setSize(bm.M(26.0f));
        this.h0.setProgressColor(-1);
        this.h0.setNoProgress(r13);
        this.Y.addView(this.h0, k1f.c(-1.0f, -1));
        ImageView imageView2 = new ImageView(context);
        this.i0 = imageView2;
        imageView2.setPadding(bm.M(10.0f), bm.M(10.0f), bm.M(5.0f), bm.M(5.0f));
        ImageView imageView3 = this.i0;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType);
        this.i0.setAlpha(0.0f);
        this.i0.setScaleX(0.85f);
        this.i0.setScaleY(0.85f);
        ImageView imageView4 = this.i0;
        f1c f1cVar = new f1c(context, iwbVar);
        this.m0 = f1cVar;
        imageView4.setImageDrawable(f1cVar);
        this.i0.setTranslationY(-1.0f);
        frameLayout.addView(this.i0, k1f.e(34, 34, 51));
        ImageView imageView5 = new ImageView(context);
        this.j0 = imageView5;
        imageView5.setScaleType(scaleType);
        this.j0.setAlpha(0.0f);
        this.j0.setImageDrawable(new cm0());
        frameLayout.addView(this.j0, k1f.e(16, 16, 51));
        ImageView imageView6 = new ImageView(context);
        this.k0 = imageView6;
        imageView6.setImageResource(R.drawable.star_small_outline);
        lxb.s(this.k0, nwb.s8, this.A0, PorterDuff.Mode.SRC_IN);
        this.k0.setAlpha(0.0f);
        this.k0.setScaleY(0.0f);
        this.k0.setScaleX(0.0f);
        frameLayout.addView(this.k0, k1f.e(20, 20, 51));
        ImageView imageView7 = new ImageView(context);
        this.l0 = imageView7;
        imageView7.setImageResource(R.drawable.star_small_inner);
        this.l0.setAlpha(0.0f);
        this.l0.setScaleY(0.0f);
        this.l0.setScaleX(0.0f);
        frameLayout.addView(this.l0, k1f.e(20, 20, 51));
        r4();
        M3(r13, r13);
        ny8 ny8Var = this.o0;
        if (ny8Var != null) {
            ny8Var.K();
        }
        g19 g19Var = this.n0;
        if (g19Var != null) {
            g19Var.c();
        }
        this.N = new e09(this, context);
        g19 g19Var2 = new g19(context);
        this.n0 = g19Var2;
        g19Var2.setSize(d2());
        long j3 = this.e1;
        if (j3 == 0) {
            j3 = -this.f1;
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        long j4 = j3;
        dy8 dy8Var3 = this.a;
        my8 my8Var2 = this.f0;
        getClassGuid();
        this.o0 = new ny8(this, context, j4, aVar, dy8Var3, my8Var2, this.N, this.n0);
        if (this.e1 != getUserConfig().n && (userFull2 = this.w2) != null) {
            this.t5 = userFull2.profile_photo == null ? 0.0f : 1.0f;
        }
        if (!this.q1) {
            this.o0.setChatInfo(this.v2);
        }
        this.Z.addView(this.o0);
        this.Z.addView(this.n0, k1f.c(138.0f, -1));
        this.Z.addView(this.N);
        bx8 bx8Var = this.a0;
        if (bx8Var != null) {
            this.Z.addView(bx8Var, k1f.c(-1.0f, -1));
        }
        d39 d39Var = this.c0;
        if (d39Var != null) {
            this.Z.addView(d39Var, k1f.c(-1.0f, -1));
            this.Z.addView(this.d0, k1f.c(-1.0f, -1));
        }
        this.f0.setAvatarsViewPager(this.o0);
        g09 g09Var = new g09(this, context);
        this.p0 = g09Var;
        this.Z.addView(g09Var, k1f.c(-1.0f, -1));
        frameLayout.addView(this.actionBar);
        xt1 xt1Var = new xt1((byte) 3, context, this);
        this.f = xt1Var;
        xt1Var.setTextColor(getThemedColor(nwb.ki));
        this.f.setPadding(0, bm.M(6.0f), 0, bm.M(4.0f));
        this.f.setTextSizePx(bm.M(17.5f));
        this.f.setGravity(3);
        this.f.setTypeface(bm.o());
        this.f.setLeftDrawableTopPadding(-bm.M(1.3f));
        this.f.setPivotX(0.0f);
        this.f.setPivotY(0.0f);
        this.f.setScrollNonFitText(true);
        this.f.setFocusable(true);
        this.f.setEllipsizeByGradient(true);
        this.Z.addView(this.f, k1f.d(-2, -2.0f, 51, 109.0f, -6.0f, 0.0f, 0.0f));
        oy8 oy8Var = new oy8(this, context);
        this.r = oy8Var;
        oy8Var.setEllipsizeByGradient(true);
        this.r.setTextColor(F1(getThemedColor(nwb.B8), null));
        this.r.setTextSizePx(bm.M(13.5f));
        this.r.setGravity(3);
        this.r.setPivotX(bm.M(8.0f));
        this.r.setPivotY(bm.M(8.0f));
        this.r.setPadding(bm.M(4.0f), bm.M(2.0f), bm.M(4.0f), bm.M(2.0f));
        this.r.setFocusable(true);
        this.Z.addView(this.r, k1f.d(-2, -2.0f, 51, 105.0f, -2.0f, 4.0f, 0.0f));
        N1();
        this.Z.addView(this.e0);
        t3b t3bVar = new t3b(context);
        this.T = t3bVar;
        t3bVar.setLayoutParams(k1f.d(32, 32.0f, 3, 103.0f, -2.0f, 0.0f, 0.0f));
        this.T.setResourcesProvider(this.A0);
        O1();
        byte b7 = 10;
        this.T.setDelegate(new cx8(this, b7));
        this.T.setOnClickListener(new ix8(this, b7));
        TLRPC.UserFull userFull5 = this.w2;
        if (userFull5 != null) {
            this.T.set(userFull5.stars_rating);
        }
        this.Z.addView(this.T);
        int i6 = i2;
        this.v0 = new py8(this, context, this.currentAccount, a(), this.q1, this.Y, this.f0, this.A0, context);
        s4(false);
        TLRPC.UserFull userFull6 = this.w2;
        if (userFull6 != null) {
            this.v0.setStories(userFull6.stories);
        } else {
            TLRPC.ChatFull chatFull3 = this.v2;
            if (chatFull3 != null) {
                this.v0.setStories(chatFull3.stories);
            }
        }
        my8 my8Var3 = this.f0;
        if (my8Var3 != null) {
            my8Var3.setHasStories(X2());
        }
        this.Z.addView(this.v0, k1f.c(-1.0f, -1));
        q29 q29Var = new q29(context, this.currentAccount, a(), this.Y);
        this.w0 = q29Var;
        q29Var.setBubbles(this.H5);
        this.Z.addView(this.w0, 0, k1f.c(-1.0f, -1));
        View frontLayer = this.w0.getFrontLayer();
        if (frontLayer != null) {
            pu puVar = this.Z;
            r9 = 1;
            puVar.addView(frontLayer, puVar.indexOfChild(this.u0) + 1, k1f.c(-1.0f, -1));
        } else {
            r9 = 1;
        }
        o4(r9);
        la9 la9Var = new la9(context);
        this.s = la9Var;
        if (this.a0 != null) {
            la9Var.setVisibility(8);
        }
        x4();
        if (this.e1 == 0) {
            this.s.setImageResource(R.drawable.profile_discuss);
            this.s.setContentDescription(kh6.L0(2131743140));
        } else if (this.r0 != null) {
            this.V = new ia9(R.raw.camera_outline, bm.M(56.0f), bm.M(56.0f), false, null);
            this.W = new ia9(R.raw.camera_outline, bm.M(42.0f), bm.M(42.0f), false, null);
            bx8 bx8Var2 = this.a0;
            if (bx8Var2 != null) {
                bx8Var2.e();
                this.a0.a();
                this.a0.b();
                this.a0.c();
                bx8 bx8Var3 = this.a0;
                if (bx8Var3.G) {
                    bx8Var3.G = false;
                    bx8Var3.d();
                }
            } else {
                this.s.setAnimation(this.V);
                this.s.setContentDescription(kh6.L0(2131754901));
                this.s.setPadding(bm.M(2.0f), 0, 0, bm.M(2.0f));
            }
        } else {
            bx8 bx8Var4 = this.a0;
            if (bx8Var4 != 0) {
                bx8Var4.o(0, r9);
            }
            this.s.setImageResource(R.drawable.profile_newmsg);
            this.s.setContentDescription(kh6.L0(2131754814));
        }
        this.s.setScaleType(scaleType);
        frameLayout.addView(this.s, k1f.d(60, 60.0f, 53, 0.0f, 0.0f, 16.0f, 0.0f));
        this.s.setOnClickListener(new ix8(this, (byte) 11));
        Y2(false);
        if (i6 != -1 && obj != null) {
            this.s.setTag(0);
            this.s.setScaleX(0.2f);
            this.s.setScaleY(0.2f);
            this.s.setAlpha(0.0f);
        }
        this.a.setOnScrollListener(new jy8(this, r9));
        UndoView undoView = new UndoView(context, null, false, this.A0);
        this.M = undoView;
        frameLayout.addView(undoView, k1f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.k2 = ofFloat;
        byte b8 = 0;
        ofFloat.addUpdateListener(new fx8(this, b8));
        this.k2.setInterpolator(t63Var);
        this.k2.addListener(new ry8(this, b8));
        p4();
        W();
        yl5 yl5Var = new yl5(getContext(), 3);
        yl5Var.q(r9);
        yl5Var.h = bm.M(310.0f);
        yl5Var.d = 2300L;
        yl5Var.U = r9;
        yl5Var.e = r9;
        yl5Var.n(11.0f, 6.0f, 11.0f, 7.0f);
        yl5Var.v0 = bm.M(4.0f);
        this.X = yl5Var;
        yl5Var.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        this.X.l(getBaseSimpleGlass().c);
        frameLayout.addView(this.X, k1f.e(-1, dv7.f2, 55));
        this.O.setForwardRestrictedHint(this.X);
        sy8 sy8Var = new sy8(this, (ViewGroup) getParentActivity().getWindow().getDecorView(), frameLayout);
        this.Z4 = sy8Var;
        sy8Var.E = new ty8(this);
        this.o0.setPinchToZoomHelper(sy8Var);
        byte b9 = 0;
        this.y0.setAlpha(0);
        this.z0.setColor(getThemedColor(nwb.i6));
        u4();
        uy8 uy8Var = new uy8(b9, context, this);
        this.U = uy8Var;
        int i7 = nwb.d6;
        uy8Var.setForeground(new ColorDrawable(vo2.o(getThemedColor(i7), 100)));
        this.U.setFocusable(false);
        this.U.setImportantForAccessibility(2);
        this.U.setOnClickListener(new ix8(this, b9));
        this.U.setVisibility(8);
        this.U.setFitsSystemWindows(r9);
        this.s5.addView(this.U, k1f.c(-1.0f, -1));
        S1();
        if (this.s1) {
            i3 = 87;
            this.s5.addView(this.y5, k1f.e(-1, 60, 87));
        } else {
            i3 = 87;
        }
        bx8 bx8Var5 = this.a0;
        if (bx8Var5 != null && bx8Var5.k()) {
            this.P0 = new ImageView(context);
            this.P0.setScaleType(scaleType);
            this.P0.setImageResource(R.drawable.call);
            this.P0.setVisibility(8);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(bm.M(48.0f), org.telegram.ui.ActionBar.a.getCurrentActionBarHeight());
            layoutParams.topMargin = this.actionBar.getOccupyStatusBar() ? bm.m : 0;
            layoutParams.setMarginEnd(layoutParams.width);
            layoutParams.gravity = 8388613;
            frameLayout.addView(this.P0, layoutParams);
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.E5 = frameLayout2;
        lxb.h(i7, this.A0, frameLayout2);
        View view = new View(context);
        lxb.h(nwb.d7, this.A0, view);
        this.E5.addView(view, k1f.d(-1, 1.0f / bm.p, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.F5 = new l61(context, this.A0);
        this.F5.h(kh6.L0(2131745610), false);
        this.E5.addView(this.F5, k1f.d(-1, 48.0f, dv7.D1, 10.0f, (1.0f / bm.p) + 10.0f, 10.0f, 10.0f));
        this.F5.setOnClickListener(new ix8(this, r9));
        this.E5.setVisibility(8);
        this.E5.setTranslationY(bm.M(69.0f));
        this.s5.addView(this.E5, k1f.e(-1, -2, i3));
        this.l7 = new mh0(this, dqcVar, (byte) 8);
        L3();
        View view2 = this.fragmentView;
        cx8 cx8Var = new cx8(this, (byte) 3);
        WeakHashMap weakHashMap = aqc.a;
        spc.i(view2, cx8Var);
        return this.fragmentView;
    }

    @Override // ypa
    public final hf9 d() {
        return this.a;
    }

    public final int d2() {
        if (this.e1 == 0 || this.r0 == null || this.s1) {
            return bm.M(74 + ((this.L4 || this.M4) ? 25 : 0));
        }
        return 0;
    }

    public final void d3() {
        TLRPC.UserFull userFull = this.w2;
        if (userFull == null || !bkc.c(userFull)) {
            if (this.F2 != null) {
                am5.h.a();
            }
            showDialog(new a35(getParentActivity(), this.currentAccount, a(), null, null));
        } else {
            org.telegram.ui.ActionBar.e S = LaunchActivity.S();
            if (S != null) {
                k10.v(kh6.a0(null, null, 2131743330, gi3.s(a())), m41.b0(S), R.raw.error, 36);
            }
        }
    }

    public final void d4() {
        float f = 0.0f;
        if (!this.q1 && !this.G1) {
            int d2 = d2();
            f = d2 > 0 ? r2f.a(1.0f - (this.Q1 / d2), 0.0f, 1.0f) : r2f.a((this.d2 - 0.6f) / 0.4f, 0.0f, 1.0f);
        }
        float f2 = this.U5;
        if (f2 != f) {
            boolean z = ((f2 > 0.5f ? 1 : (f2 == 0.5f ? 0 : -1)) > 0) != ((f > 0.5f ? 1 : (f == 0.5f ? 0 : -1)) > 0);
            this.U5 = f;
            xt1 xt1Var = this.f;
            if (xt1Var != null) {
                xt1Var.setTextColor(this.X5);
            }
            oy8 oy8Var = this.r;
            if (oy8Var != null) {
                oy8Var.setTextColor(this.Y5);
            }
            W3();
            if (z) {
                dv7.e().k(dv7.w4, Boolean.TRUE);
            }
            r09 r09Var = this.d1;
            if (r09Var != null) {
                r09Var.invalidate();
            }
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
        }
        g4();
        f4();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatParticipant chatParticipant;
        d09 d09Var;
        jq5 jq5Var;
        TLRPC.ChatFull chatFull;
        TLRPC.User X1;
        TLRPC.ChatFull chatFull2;
        TLRPC.ChatFull chatFull3;
        TLRPC.Chat chat;
        dy8 dy8Var;
        dy8 dy8Var2;
        re9 re9Var;
        byte b = 22;
        if (i == dv7.G5 || i == dv7.s3) {
            if (we2.R(xi7.s1(this.currentAccount).M0(Long.valueOf(this.f1)))) {
                getMessagesController().O1().j(a(), new jn0(b), false, this.A0);
                return;
            }
            return;
        }
        int i3 = 0;
        r8 = false;
        boolean z = false;
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = xi7.w5;
            Object[] objArr2 = ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0 && (intValue & TLObject.FLAG_19) == 0) ? false : true;
            if (this.e1 != 0) {
                if (objArr2 != false) {
                    o4(true);
                }
                if ((intValue & 1024) == 0 || (dy8Var2 = this.a) == null || (re9Var = (re9) dy8Var2.M(this.H3, false)) == null) {
                    return;
                }
                this.d.t(re9Var, this.H3);
                return;
            }
            if (this.f1 != 0) {
                int i5 = intValue & TLObject.FLAG_13;
                if (i5 != 0 || (intValue & 8) != 0 || (intValue & 16) != 0 || (intValue & 32) != 0 || (intValue & 4) != 0 || (524288 & intValue) != 0) {
                    if (i5 != 0) {
                        j4(true, false);
                    } else {
                        m4(true);
                    }
                    o4(true);
                }
                if (!objArr2 == true || (dy8Var = this.a) == null) {
                    return;
                }
                int childCount = dy8Var.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt = this.a.getChildAt(i6);
                    if (childAt instanceof kjc) {
                        ((kjc) childAt).i(intValue);
                    }
                }
                return;
            }
            return;
        }
        if (i == dv7.i1) {
            Long l = (Long) objArr[0];
            if (this.v2 == null || (chat = this.F2) == null || chat.id != l.longValue()) {
                return;
            }
            this.v2.online_count = ((Integer) objArr[1]).intValue();
            m4(true);
            o4(false);
            return;
        }
        if (i == dv7.N || i == dv7.d1) {
            Q1(true);
            return;
        }
        if (i == dv7.c0) {
            if (this.j1) {
                bm.f3(new kk8(this, objArr, (byte) 26));
                return;
            }
            return;
        }
        if (i == dv7.a0) {
            TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) objArr[0];
            TLRPC.EncryptedChat encryptedChat2 = this.E2;
            if (encryptedChat2 == null || encryptedChat.id != encryptedChat2.id) {
                return;
            }
            this.E2 = encryptedChat;
            j4(false, false);
            o54 o54Var = this.Y1;
            if (o54Var != null) {
                o54Var.i();
                return;
            }
            return;
        }
        if (i == dv7.i0) {
            boolean z2 = this.k1;
            boolean z3 = getMessagesController().z0.indexOfKey(this.e1) >= 0;
            this.k1 = z3;
            if (z2 != z3) {
                Q1(true);
                j4(false, false);
                return;
            }
            return;
        }
        if (i == dv7.x2) {
            Long l2 = (Long) objArr[0];
            if (this.F2 != null) {
                long longValue = l2.longValue();
                TLRPC.Chat chat2 = this.F2;
                if (longValue == chat2.id && we2.w(14, chat2)) {
                    TLRPC.ChatFull N0 = xi7.s1(this.currentAccount).N0(l2.longValue());
                    if (N0 != null) {
                        TLRPC.ChatFull chatFull4 = this.v2;
                        if (chatFull4 != null) {
                            N0.participants = chatFull4.participants;
                        }
                        this.v2 = N0;
                    }
                    by8 by8Var = this.O;
                    if (by8Var != null) {
                        by8Var.setChatInfo(this.v2);
                    }
                    TLRPC.ChatFull chatFull5 = this.v2;
                    if (chatFull5 != null) {
                        TLRPC.InputGroupCall inputGroupCall = chatFull5.call;
                        boolean z4 = this.p1;
                        if (inputGroupCall != null ? z4 : !z4) {
                            Q1(false);
                        }
                    }
                    py8 py8Var = this.v0;
                    if (py8Var != null && (chatFull3 = this.v2) != null) {
                        py8Var.setStories(chatFull3.stories);
                    }
                    q29 q29Var = this.w0;
                    if (q29Var != null) {
                        q29Var.c();
                    }
                    my8 my8Var = this.f0;
                    if (my8Var != null) {
                        my8Var.setHasStories(X2());
                    }
                    if (l2.longValue() != 0) {
                        boolean z5 = o21.a;
                        r7 = (getMessagesController().O3() || (chatFull2 = this.v2) == null || !chatFull2.stargifts_available) ? false : true;
                        this.T0.Q(38, r7);
                        bx8 bx8Var = this.a0;
                        if (bx8Var != null) {
                            bx8Var.o(3, r7);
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
        if (i == dv7.V) {
            TLRPC.ChatFull chatFull6 = (TLRPC.ChatFull) objArr[0];
            if (this.e1 != 0 && (X1 = getMessagesController().X1(Long.valueOf(this.e1))) != null && chatFull6.id == X1.linked_community_id) {
                j4(true, false);
            }
            TLRPC.Chat chat3 = this.F2;
            if (chat3 != null && chatFull6.id == chat3.linked_community_id) {
                j4(true, false);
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
                a2();
                ny8 ny8Var = this.o0;
                if (ny8Var != null && !this.q1) {
                    ny8Var.setChatInfo(this.v2);
                }
                j4(true, false);
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.f1));
                if (M0 != null) {
                    this.F2 = M0;
                    Q1(true);
                }
                o54 o54Var2 = this.Y1;
                if (o54Var2 != null) {
                    o54Var2.i();
                }
                if (this.F2.megagroup && (objArr3 != false || !booleanValue)) {
                    h2(true);
                }
                S3();
                u4();
                py8 py8Var2 = this.v0;
                if (py8Var2 != null && (chatFull = this.v2) != null) {
                    py8Var2.setStories(chatFull.stories);
                }
                q29 q29Var2 = this.w0;
                if (q29Var2 != null) {
                    q29Var2.c();
                }
                my8 my8Var2 = this.f0;
                if (my8Var2 != null) {
                    my8Var2.setHasStories(X2());
                }
                by8 by8Var2 = this.O;
                if (by8Var2 != null) {
                    by8Var2.setChatInfo(this.v2);
                    return;
                }
                return;
            }
            return;
        }
        if (i == dv7.s) {
            removeSelfFromStack(true);
            return;
        }
        if (i == dv7.u) {
            long longValue2 = ((Long) objArr[0]).longValue();
            boolean booleanValue2 = ((Boolean) objArr[1]).booleanValue();
            if (longValue2 == a() && (jq5Var = this.parentLayout) != null && jq5Var.getFragmentStack().contains(this)) {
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
        if (i == dv7.F0) {
            TL_bots.BotInfo botInfo = (TL_bots.BotInfo) objArr[0];
            if (botInfo.user_id == this.e1) {
                this.G2 = botInfo;
                j4(false, false);
                return;
            }
            return;
        }
        byte b2 = 20;
        if (i == dv7.G0) {
            if (((Long) objArr[0]).longValue() == this.e1) {
                TLRPC.UserFull userFull = (TLRPC.UserFull) objArr[1];
                this.w2 = userFull;
                t3b t3bVar = this.T;
                if (t3bVar != null) {
                    t3bVar.set(userFull.stars_rating);
                }
                py8 py8Var3 = this.v0;
                if (py8Var3 != null) {
                    py8Var3.setStories(this.w2.stories);
                }
                q29 q29Var3 = this.w0;
                if (q29Var3 != null) {
                    q29Var3.c();
                }
                my8 my8Var3 = this.f0;
                if (my8Var3 != null) {
                    my8Var3.setHasStories(X2());
                }
                by8 by8Var3 = this.O;
                if (by8Var3 != null) {
                    by8Var3.setUserInfo(this.w2);
                }
                if (this.r0 != null) {
                    if (this.d != null && !TextUtils.equals(this.w2.about, this.A2)) {
                        this.d.g(this.X2);
                    }
                    if (this.s1) {
                        j4(false, false);
                    }
                } else {
                    if (this.G1 || this.L0) {
                        this.I1 = true;
                    } else {
                        Q1(true);
                    }
                    j4(false, false);
                    by8 by8Var4 = this.O;
                    if (by8Var4 != null) {
                        by8Var4.setCommonGroupsCount(this.w2.common_chats_count);
                        W();
                        cra craVar = this.R;
                        if (craVar == null || craVar.E) {
                            resumeDelayedFragmentAnimation();
                            Y2(true);
                        }
                    }
                }
                S3();
                u4();
                if (this.x2 == null && !C2()) {
                    d19 d19Var = new d19(this.currentAccount);
                    this.x2 = d19Var;
                    sb6 sb6Var = new sb6(this, (byte) 19);
                    if (d19Var.c) {
                        sb6Var.run();
                    } else {
                        d19Var.h.add(sb6Var);
                    }
                    this.x2.b(this.w2);
                }
                if (!C2()) {
                    u09 u09Var = this.z2;
                    u09 c = u09.c(this.currentAccount, this.w2, u09Var);
                    this.z2 = c;
                    this.y2 = c != u09Var;
                    if (c != null) {
                        sb6 sb6Var2 = new sb6(this, b2);
                        if (c.b) {
                            sb6Var2.run();
                        } else {
                            c.h.add(sb6Var2);
                        }
                    }
                }
                if (this.T0 != null) {
                    boolean x2 = x2();
                    eua euaVar = this.T0;
                    if (x2) {
                        euaVar.S(44);
                    } else {
                        euaVar.u(44);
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
        if (i == dv7.m0) {
            return;
        }
        if (i == 1) {
            if (((Boolean) objArr[2]).booleanValue() || a() != ((Long) objArr[0]).longValue()) {
                return;
            }
            ArrayList arrayList = (ArrayList) objArr[1];
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                pa7 pa7Var = (pa7) arrayList.get(i7);
                if (this.E2 != null) {
                    TLRPC.MessageAction messageAction = pa7Var.k.action;
                    if ((messageAction instanceof TLRPC.TL_messageEncryptedAction) && (messageAction.encryptedAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL) && (d09Var = this.d) != null) {
                        d09Var.f();
                    }
                }
            }
            return;
        }
        if (i == dv7.n4) {
            dy8 dy8Var3 = this.a;
            if (dy8Var3 != null) {
                dy8Var3.m1();
                return;
            }
            return;
        }
        if (i == dv7.C4) {
            j4(false, false);
            return;
        }
        if (i == dv7.u1) {
            int i8 = this.d3;
            int i9 = this.b3;
            int i10 = this.Z2;
            p4();
            d09 d09Var2 = this.d;
            if (d09Var2 != null) {
                if (i8 == this.d3 && i9 == this.b3 && i10 == this.Z2) {
                    return;
                }
                d09Var2.f();
                return;
            }
            return;
        }
        if (i == dv7.v5) {
            if (this.q1) {
                o4(false);
                return;
            }
            return;
        }
        if (i == dv7.F1) {
            o09 o09Var = this.e;
            if (o09Var != null) {
                o09Var.c = o09.I(this);
                this.e.w.clear();
                this.e.K();
                o09 o09Var2 = this.e;
                o09Var2.J(o09Var2.E);
                return;
            }
            return;
        }
        if (i == dv7.e0) {
            o4(false);
            return;
        }
        if (i == dv7.A5 || i == dv7.K5) {
            my8 my8Var4 = this.f0;
            if (my8Var4 != null) {
                my8Var4.setHasStories(X2());
                this.f0.setRoundRadiusForExpand((int) bm.U1(v2(), 0.0f, this.l2));
            }
            py8 py8Var4 = this.v0;
            if (py8Var4 != null) {
                TLRPC.UserFull userFull3 = this.w2;
                if (userFull3 != null) {
                    py8Var4.setStories(userFull3.stories);
                    return;
                }
                TLRPC.ChatFull chatFull8 = this.v2;
                if (chatFull8 != null) {
                    py8Var4.setStories(chatFull8.stories);
                    return;
                }
                return;
            }
            return;
        }
        if (i == dv7.l3) {
            eua euaVar2 = this.T0;
            if (euaVar2 != null) {
                TL_account.RequirementToContact P2 = getMessagesController().P2(this.e1);
                if (P2 != null && !(P2 instanceof TL_account.requirementToContactEmpty)) {
                    r7 = false;
                }
                euaVar2.Q(20, r7);
            }
            V3();
            return;
        }
        if (i == dv7.k5) {
            V3();
            return;
        }
        if (i == dv7.B3) {
            j4(false, false);
            return;
        }
        if (i == dv7.F3) {
            j4(false, false);
            return;
        }
        if (i == dv7.G3) {
            j4(false, false);
            return;
        }
        if (i == dv7.A1) {
            if (a() == ((Long) objArr[0]).longValue()) {
                jq5 jq5Var2 = this.parentLayout;
                if (jq5Var2 == null || jq5Var2.getLastFragment() != this) {
                    removeSelfFromStack();
                    return;
                } else {
                    finishFragment();
                    return;
                }
            }
            return;
        }
        if (i == dv7.i3) {
            long longValue3 = ((Long) objArr[0]).longValue();
            if (this.N4 >= 0 || longValue3 != a()) {
                return;
            }
            p4();
            W();
            d09 d09Var3 = this.d;
            if (d09Var3 != null) {
                d09Var3.f();
                return;
            }
            return;
        }
        if (i == dv7.J3) {
            if (((Long) objArr[0]).longValue() != a() || C2()) {
                return;
            }
            if (this.N4 >= 0) {
                by8 by8Var5 = this.O;
                if (by8Var5 != null) {
                    by8Var5.S1(true);
                    return;
                }
                return;
            }
            p4();
            W();
            d09 d09Var4 = this.d;
            if (d09Var4 != null) {
                d09Var4.f();
            }
            bm.f3(new sb6(this, (byte) 21));
            return;
        }
        if (i == dv7.Z3) {
            if (((Long) objArr[0]).longValue() != a() || this.e1 <= 0) {
                return;
            }
            TLRPC.UserFull Y1 = getMessagesController().Y1(this.e1);
            if (Y1 != null) {
                this.w2 = Y1;
            }
            p4();
            W();
            dy8 dy8Var4 = this.a;
            if (dy8Var4 != null && dy8Var4.e0()) {
                this.a.post(new sb6(this, b));
                return;
            }
            d09 d09Var5 = this.d;
            if (d09Var5 != null) {
                d09Var5.f();
                return;
            }
            return;
        }
        if (i != dv7.a4) {
            return;
        }
        long longValue4 = ((Long) objArr[0]).longValue();
        long longValue5 = ((Long) objArr[1]).longValue();
        TLRPC.Chat chat4 = this.F2;
        if (chat4 == null || chat4.id != longValue4) {
            return;
        }
        String str = (String) objArr[2];
        wn6 wn6Var = this.C1;
        if (wn6Var != null && (chatParticipant = (TLRPC.ChatParticipant) wn6Var.f(longValue5)) != null) {
            chatParticipant.setRank(longValue5, str);
        }
        TLRPC.ChannelParticipant channelParticipant = this.H2;
        if (channelParticipant != null && channelParticipant.user_id == longValue5) {
            channelParticipant.rank = str;
        }
        while (true) {
            ArrayList arrayList2 = this.U4;
            if (i3 >= arrayList2.size()) {
                bm.Y3(this.a);
                return;
            } else {
                ((TLRPC.ChatParticipant) arrayList2.get(i3)).setRank(longValue5, str);
                i3++;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void dismissCurrentDialog() {
        mt5 mt5Var = this.r0;
        if (mt5Var == null || !mt5Var.f(this.visibleDialog)) {
            super.dismissCurrentDialog();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean dismissDialogOnPause(Dialog dialog) {
        mt5 mt5Var = this.r0;
        return (mt5Var == null || dialog != mt5Var.c) && super.dismissDialogOnPause(dialog);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override // lt5
    public final boolean e() {
        return true;
    }

    public final int e2(ImageReceiver imageReceiver) {
        return imageReceiver.t() instanceof zlc ? ((zlc) imageReceiver.t()).a.a() : bm.p(this.f0.getImageReceiver().n());
    }

    public final void e3(boolean z) {
        boolean[] zArr = {true};
        getMessagesController().k(this.F2.id, getUserConfig().f(), null, this, true, new ox6((Object) this, z, (Object) zArr, (byte) 16), new ug((Object) this, (Object) zArr, z, (Object) this.parentLayout.getLastFragment(), (byte) 5));
        dv7.e().k(dv7.N4, new Object[0]);
    }

    public final void e4() {
        by8 by8Var = this.O;
        if (by8Var == null || this.s6 == 0) {
            return;
        }
        int i = 0;
        if (by8Var.isAttachedToWindow()) {
            int max = Math.max(0, this.O.getTopPanelShift()) + (this.H5 ? bm.M(44.0f) : 0);
            i = this.O.getParent() == this.a ? Math.max(0, max - Math.max(0, (int) this.O.getY())) : max;
        }
        int i2 = this.s6 + i;
        E3(i2, this.V5);
        E3(i2, this.q6);
    }

    @Override // ypa
    public final TLRPC.Chat f() {
        return this.F2;
    }

    public final float f2() {
        if (this.G5.a != null) {
            return this.I5;
        }
        return 0.0f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x0052, code lost:
    
        if (r18 <= bm.M(76.0f)) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f3(View view, float f, float f2, boolean z) {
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
                m41.A(this, z2, null).j();
                Z3();
                this.a0.setNotifications(p2);
                return;
            }
        } else if (kh6.a0) {
        }
        if (kh6.a0 || f < view.getMeasuredWidth() - bm.M(76.0f)) {
            ne2 ne2Var = new ne2(getParentActivity(), this.currentAccount, null, true, new xi2((Object) this, j3, (byte) 5), this.A0);
            ne2Var.e(j3, this.g1, this.n5);
            if (bm.R1()) {
                ViewGroup view2 = this.parentLayout.getView();
                f3 = view2.getX() + view2.getPaddingLeft() + f;
                f4 = view2.getY() + view2.getPaddingTop() + f2;
            } else {
                f3 = f;
                f4 = f2;
            }
            if (z) {
                f4 += this.a0.getHeight() - bm.M(12.0f);
            }
            ne2Var.d(this, view, f3, f4, z);
            return;
        }
        ow7 ow7Var = (ow7) view;
        boolean z3 = ow7Var.e.h;
        boolean z4 = !z3;
        boolean x = getNotificationsController().x(j3, null, false, false);
        String p = cx7.p(j3, this.g1, false);
        int i = this.currentAccount;
        if (z3) {
            SharedPreferences.Editor edit = xi7.s1(i).Z3.edit();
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
            SharedPreferences.Editor edit2 = xi7.s1(i).Z3.edit();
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
        Z3();
        getNotificationsController().c0(j3, this.g1, true);
        ow7Var.setChecked(z4);
        l4(true);
    }

    public final void f4() {
        if (this.V5 == null || this.q6 == null) {
            return;
        }
        if (this.H5) {
            int w0 = nwb.w0(nwb.a7, this.A0);
            float f2 = f2();
            if (f2 > 0.0f) {
                Bitmap bitmap = this.G5.a;
                w0 = vo2.f(f2, w0, bitmap == null ? 0 : bitmap.getPixel(bitmap.getWidth() / 2, 0));
            }
            s45 s45Var = this.R5;
            if (s45Var.b != w0) {
                s45Var.a(w0);
                e45[] e45VarArr = {this.S5, this.T5};
                for (int i = 0; i < 2; i++) {
                    e45 e45Var = e45VarArr[i];
                    if (e45Var != null) {
                        e45Var.updateColors();
                        e45Var.invalidateSelf();
                    }
                }
            }
        }
        by8 by8Var = this.O;
        boolean z = by8Var != null && by8Var.getParent() == this.a && this.O.isAttachedToWindow();
        float max = Math.max(Math.min(this.U5, this.i6), this.n6);
        this.V5.setAlpha(z ? 0.0f : max);
        this.V5.setVisibility((z || max <= 0.0f) ? 8 : 0);
        this.q6.setAlpha(z ? max : 0.0f);
        if (z) {
            this.q6.setTranslationY(-(this.O.getY() + this.a.getY()));
        }
    }

    @Override // ypa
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
                    if (we2.T(this.F2)) {
                        channelParticipant = ((TLRPC.TL_chatChannelParticipant) chatParticipant).channelParticipant;
                        str = channelParticipant.rank;
                        z7 = channelParticipant instanceof TLRPC.TL_channelParticipantCreator;
                        z6 = z7 || (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin);
                        z3 = z13;
                        getMessagesController().X1(Long.valueOf(chatParticipant.user_id));
                        z9 = we2.w(4, this.F2);
                        z10 = we2.w(25, this.F2) && (!z6 || ((!z7 && channelParticipant.can_edit) || z3));
                        if (z7 || ((channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !channelParticipant.can_edit)) {
                            z9 = false;
                            z10 = false;
                        }
                        if ((z3 || (channelParticipant instanceof TLRPC.TL_channelParticipantSelf)) && we2.h(this.F2)) {
                            z10 = true;
                        }
                        z8 = we2.w(2, this.F2) && (!((channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) || z7) || channelParticipant.can_edit);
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
                        z8 = chat2.creator || ((chatParticipant instanceof TLRPC.TL_chatParticipant) && (we2.w(2, chat2) || chatParticipant.inviter_id == getUserConfig().e()));
                        TLRPC.Chat chat3 = this.F2;
                        z9 = chat3.creator;
                        z10 = (we2.w(25, chat3) && (!z6 || ((!z7 && chatParticipant.inviter_id == getUserConfig().e()) || z3))) || (z3 && we2.h(this.F2));
                        chat = this.F2;
                        z11 = chat.creator;
                        channelParticipant = null;
                    }
                    if (!z3) {
                        z12 = z8;
                    } else if (we2.h(chat) || (z6 && we2.w(25, this.F2))) {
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
                    dx8 dx8Var = new dx8(this, channelParticipant2, X1, chatParticipant, z15, str);
                    String str2 = str;
                    Drawable a1 = view.getParent() instanceof hf9 ? ((hf9) view.getParent()).a1(view, false) : null;
                    wz5 K = wz5.K(this, view);
                    K.Z(a1);
                    K.w = false;
                    K.l(R.drawable.msg_discussion, kh6.M0(2131745265, null), new ex8(this, X1, b), !z3);
                    if (!z3 && (z9 || z10 || z11 || z12)) {
                        K.k();
                    }
                    K.l((z6 || !TextUtils.isEmpty(str2)) ? R.drawable.menu_tag_edit : R.drawable.menu_tag_plus, kh6.M0(z6 ? 2131751260 : TextUtils.isEmpty(str2) ? 2131754393 : 2131751233, null), new e47(this, X1, str2, z6, z7), z10);
                    byte b2 = 19;
                    K.l(R.drawable.msg_admins, kh6.M0(z15 ? 2131751262 : 2131745211, null), new mk8(dx8Var, b2), z9);
                    K.l(R.drawable.msg_permissions, kh6.M0(2131752514, null), new ww7(this, channelParticipant2, chatParticipant, X1, dx8Var, (byte) 10), z11);
                    K.m(R.drawable.msg_remove, new kk8(this, chatParticipant, b2), kh6.M0(2131748793, null), z12, true);
                    K.j0 = dv7.T2;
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

    public final om g2(long j) {
        if (this.H == null) {
            om omVar = new om(bm.M(17.0f), 2, this.f, false);
            this.H = omVar;
            int M = bm.M(1.0f);
            omVar.J = 0;
            omVar.K = M;
            if (this.H0) {
                this.H.a();
            }
        }
        om omVar2 = this.H;
        if (j != 0) {
            omVar2.j(j, false);
        } else {
            omVar2.g(null, false);
        }
        W3();
        return this.H;
    }

    public final void g3() {
        String str;
        TLRPC.UserFull userFull;
        try {
            if (this.e1 != 0) {
                TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e1));
                if (X1 == null) {
                    return;
                }
                if (this.G2 == null || (userFull = this.w2) == null || TextUtils.isEmpty(userFull.about)) {
                    str = String.format("https://" + getMessagesController().P2 + "/%s", bkc.p(X1));
                } else {
                    str = String.format("%s https://" + getMessagesController().P2 + "/%s", this.w2.about, bkc.p(X1));
                }
            } else if (this.f1 != 0) {
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.f1));
                if (M0 == null) {
                    return;
                }
                TLRPC.ChatFull chatFull = this.v2;
                if (chatFull == null || TextUtils.isEmpty(chatFull.about)) {
                    str = String.format("https://" + getMessagesController().P2 + "/%s", we2.K(M0, false));
                } else {
                    str = String.format("%s\nhttps://" + getMessagesController().P2 + "/%s", this.v2.about, we2.K(M0, false));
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
            startActivityForResult(Intent.createChooser(intent, kh6.M0(2131752956, null)), 500);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    public final void g4() {
        if (this.simpleActionBar == null || this.a6 == null) {
            return;
        }
        a19 a19Var = this.f6;
        if (a19Var != null) {
            float m2 = m2();
            if (a19Var.n != m2) {
                a19Var.n = m2;
                a19Var.b();
            }
            a19 a19Var2 = this.f6;
            float f2 = f2();
            if (a19Var2.o != f2) {
                a19Var2.o = f2;
                a19Var2.b();
            }
        }
        int f = vo2.f(Math.max(this.U5, this.n6), this.W5, i2(nwb.G6));
        if (this.Z5 != f) {
            this.Z5 = f;
            this.simpleActionBar.d0(f, false);
        }
        int Z1 = this.b6.Z1();
        if (this.h6 != Z1) {
            this.h6 = Z1;
            this.simpleActionBar.h0();
        }
    }

    public float getAvatarAnimationProgress() {
        return this.T1;
    }

    @Override // lt5
    public final el8 getCloseIntoObject() {
        return null;
    }

    @Override // lt5
    public final String getInitialSearchString() {
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final im0 getItemOptionsGlassColors() {
        return this.Q5;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final iwb getResourceProvider() {
        return this.A0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        if (this.A0 != null) {
            return null;
        }
        c20 c20Var = new c20(this, (byte) 15);
        ArrayList arrayList = new ArrayList();
        by8 by8Var = this.O;
        if (by8Var != null) {
            arrayList.addAll(by8Var.getThemeDescriptions());
        }
        arrayList.add(new nxb(this.d1, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.a7));
        arrayList.add(new nxb(this.f0, 0, (Class[]) null, (Paint) null, new Drawable[]{this.q0}, (mxb) null, nwb.d8));
        arrayList.add(new nxb(this.s, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.li));
        arrayList.add(new nxb(this.s, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.mi));
        arrayList.add(new nxb(this.s, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.ni));
        arrayList.add(new nxb(this.a, 262144, new Class[]{gtb.class}, new String[]{"textView"}, (Drawable[]) null, (mxb) null, nwb.x6));
        arrayList.add(new nxb(this.a, 262144, new Class[]{gtb.class}, new String[]{"textView"}, (Drawable[]) null, (mxb) null, nwb.p7));
        arrayList.add(new nxb(this.a, 262144, new Class[]{gtb.class}, new String[]{"textView"}, (Drawable[]) null, (mxb) null, nwb.o6));
        arrayList.add(new nxb(this.a, 262144, new Class[]{gtb.class}, new String[]{"textView"}, (Drawable[]) null, (mxb) null, nwb.u6));
        arrayList.add(new nxb(this.a, 262144, new Class[]{gtb.class}, new String[]{"imageView"}, (Drawable[]) null, (mxb) null, nwb.v6));
        arrayList.add(new nxb(this.a, 0, new Class[]{gka.class}, new String[]{"detailTextView"}, (Drawable[]) null, (mxb) null, nwb.z6));
        int i = nwb.Hi;
        arrayList.add(new nxb(this.a, 0, new Class[]{gka.class}, new String[]{"yesButton"}, (Drawable[]) null, (mxb) null, i));
        int i2 = nwb.Di;
        arrayList.add(new nxb(this.a, 131072, new Class[]{gka.class}, new String[]{"yesButton"}, (Drawable[]) null, (mxb) null, i2));
        int i3 = nwb.Fi;
        arrayList.add(new nxb(this.a, 196608, new Class[]{gka.class}, new String[]{"yesButton"}, (Drawable[]) null, (mxb) null, i3));
        arrayList.add(new nxb(this.a, 0, new Class[]{gka.class}, new String[]{"noButton"}, (Drawable[]) null, (mxb) null, i));
        arrayList.add(new nxb(this.a, 131072, new Class[]{gka.class}, new String[]{"noButton"}, (Drawable[]) null, (mxb) null, i2));
        arrayList.add(new nxb(this.a, 196608, new Class[]{gka.class}, new String[]{"noButton"}, (Drawable[]) null, (mxb) null, i3));
        arrayList.add(new nxb(this.a, 0, new Class[]{ow7.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, nwb.M6));
        arrayList.add(new nxb(this.a, 0, new Class[]{ow7.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, nwb.N6));
        arrayList.add(new nxb(this.a, 0, new Class[]{kjc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, c20Var, nwb.n6));
        boolean z = this.o6;
        xt1 xt1Var = this.f;
        Drawable drawable = this.I;
        if (z) {
            arrayList.add(new nxb(xt1Var, 0, (Class[]) null, (Paint) null, new Drawable[]{drawable}, (mxb) null, nwb.Dj));
            arrayList.add(new nxb(this.f, 0, (Class[]) null, (Paint) null, new Drawable[]{this.y}, (mxb) null, nwb.d6));
            return arrayList;
        }
        arrayList.add(new nxb(xt1Var, 0, (Class[]) null, (Paint) null, new Drawable[]{drawable}, (mxb) null, nwb.pi));
        arrayList.add(new nxb(this.f, 0, (Class[]) null, (Paint) null, new Drawable[]{this.y}, (mxb) null, nwb.oi));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getThemedColor(int i) {
        return nwb.w0(i, this.A0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Drawable getThemedDrawable(String str) {
        iwb iwbVar = this.A0;
        Drawable drawable = iwbVar != null ? iwbVar.getDrawable(str) : null;
        return drawable != null ? drawable : super.getThemedDrawable(str);
    }

    public final void h2(boolean z) {
        wn6 wn6Var;
        if (this.B1 || (wn6Var = this.C1) == null || this.v2 == null) {
            return;
        }
        this.B1 = true;
        final int i = (wn6Var.m() == 0 || !z) ? 0 : dv7.W4;
        final TLRPC.TL_channels_getParticipants tL_channels_getParticipants = new TLRPC.TL_channels_getParticipants();
        tL_channels_getParticipants.channel = getMessagesController().h1(this.f1);
        tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsRecent();
        tL_channels_getParticipants.offset = z ? 0 : this.C1.m();
        tL_channels_getParticipants.limit = dv7.d3;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_channels_getParticipants, new RequestDelegate() { // from class: wx8
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                RectF rectF = ProfileActivity.s7;
                bm.g3(new gx8(ProfileActivity.this, tL_error, tLObject, tL_channels_getParticipants, (byte) 1), i);
            }
        }), this.classGuid);
    }

    public final void h3(View view) {
        View view2 = (View) view.getParent();
        if (view2.getTag() != null && ((Integer) view2.getTag()).intValue() == this.M3) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", this.f1);
            bundle.putLong("user_id", this.e1);
            presentFragment(new a89(bundle));
            return;
        }
        if (view2.getTag() == null || ((Integer) view2.getTag()).intValue() != this.V2) {
            return;
        }
        if (this.e1 == getUserConfig().e()) {
            presentFragment(new PremiumPreviewFragment(0, "my_profile_gift"));
        } else if (bkc.c(this.w2)) {
            k10.v(kh6.a0(null, null, 2131743330, gi3.s(this.e1)), m41.b0(this), R.raw.error, 36);
        } else {
            showDialog(new a35(getParentActivity(), this.currentAccount, this.e1, null, null));
        }
    }

    public final void h4(boolean z) {
        by8 by8Var;
        if (this.T0 != null) {
            boolean z2 = false;
            boolean z3 = !this.o6 && ((by8Var = this.O) == null || !by8Var.s0());
            boolean z4 = this.q2;
            F3(this.Q0, z3 && !z4 && this.M0, z);
            F3(this.R0, z3 && !z4 && this.N0, z);
            F3(this.S0, z3 && this.O0, z);
            by8 by8Var2 = this.O;
            boolean z5 = (by8Var2 == null || by8Var2.J == null || !by8Var2.h0(by8Var2.getClosestTab()) || this.O.s0()) ? false : true;
            F3(this.T0, z3, z && !z5);
            by8 by8Var3 = this.O;
            if (by8Var3 != null) {
                boolean z6 = this.o6;
                if (z && !z5) {
                    z2 = true;
                }
                if (by8Var3.v2 != z6) {
                    by8Var3.v2 = z6;
                    by8Var3.C(z, z2);
                }
            }
        }
    }

    public final int i2(int i) {
        int i2;
        int w0 = nwb.w0(i, this.A0);
        float f = this.K5;
        if (f > 0.0f) {
            if (i == nwb.G6 || i == nwb.j5 || i == nwb.n6 || i == nwb.o6 || i == nwb.p6 || i == nwb.q6 || i == nwb.r6 || i == nwb.s6 || i == nwb.t6 || i == nwb.u6 || i == nwb.v6 || i == nwb.X8 || i == nwb.J6 || i == nwb.v8 || i == nwb.V6 || i == nwb.ui || i == nwb.Xc || i == nwb.Xl || i == nwb.zi || i == nwb.xi || i == nwb.u7 || i == nwb.t7 || i == nwb.w7 || i == nwb.Wl) {
                i2 = -1;
            } else {
                i2 = -922746881;
                if (i != nwb.o9 && i != nwb.p9 && i != nwb.m9 && i != nwb.x7) {
                    if (i != nwb.ji && i != nwb.ce && i != nwb.Ji) {
                        if (i == nwb.Ce || i == nwb.K6) {
                            i2 = 872415231;
                        } else if (i == nwb.M6) {
                            i2 = 1090519039;
                        } else if (i == nwb.c7) {
                            i2 = 452984831;
                        } else if (i == nwb.yi) {
                            i2 = 352321535;
                        } else if (i == nwb.e7) {
                            i2 = 268435455;
                        } else if (i == nwb.ti) {
                            i2 = -1275068417;
                        } else if (i == nwb.l8) {
                            i2 = -4655688;
                        } else if (i == nwb.p7) {
                            i2 = -18248;
                        } else if (i != nwb.L6 && i != nwb.I6) {
                            if (i != nwb.y6 && i != nwb.z6 && i != nwb.A6 && i != nwb.B6 && i != nwb.C6 && i != nwb.D6 && i != nwb.E6 && i != nwb.F6 && i != nwb.H6 && i != nwb.m6 && i != nwb.p5 && i != nwb.q5 && i != nwb.r5 && i != nwb.g9 && i != nwb.q9 && i != nwb.f7) {
                                if (i == nwb.d7) {
                                    i2 = 620756991;
                                } else if (i == nwb.i6 || i == nwb.j6) {
                                    i2 = 536870911;
                                } else if (i == nwb.G8 || i == nwb.Ai) {
                                    i2 = 184549375;
                                } else if (i == nwb.a6) {
                                    i2 = 0;
                                }
                            }
                        }
                    }
                    i2 = -1627389953;
                }
            }
            return f >= 1.0f ? i2 : vo2.f(f, w0, i2);
        }
        return w0;
    }

    public final void i3() {
        ia9 ia9Var;
        if (this.e1 == 0) {
            m3();
            return;
        }
        if (this.r0 == null) {
            l3();
            return;
        }
        TLRPC.User X1 = xi7.s1(this.currentAccount).X1(Long.valueOf(njc.h(this.currentAccount).e()));
        if (X1 == null) {
            X1 = njc.h(this.currentAccount).f();
        }
        if (X1 != null) {
            mt5 mt5Var = this.r0;
            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
            mt5Var.n((userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) ? false : true, new sb6(this, (byte) 25), new di8(this, (byte) 3), 0);
            this.V.I(0);
            this.V.L(43);
            this.W.I(0);
            this.W.L(43);
            bx8 bx8Var = this.a0;
            if (bx8Var != null) {
                yw8 i = bx8.i(14, bx8Var.a);
                if (i != null && (ia9Var = i.k) != null) {
                    ia9Var.start();
                }
            } else {
                this.s.d();
            }
            gtb gtbVar = this.N2;
            if (gtbVar != null) {
                gtbVar.getImageView().d();
            }
        }
    }

    public final void i4() {
        TLRPC.User X1;
        if (!this.s1 || this.X0 == null || this.W0 == null || (X1 = getMessagesController().X1(Long.valueOf(this.e1))) == null) {
            return;
        }
        boolean z = bkc.p(X1) != null;
        this.X0.setIcon(z ? R.drawable.menu_username_change : R.drawable.menu_username_set);
        this.X0.setText(kh6.M0(z ? 2131746286 : 2131746285, null));
        this.W0.setVisibility(bkc.p(X1) == null ? 8 : 0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isActionBarCrossfadeEnabled() {
        return !this.q2;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        int w0;
        if (this.q2) {
            return false;
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null && aVar.C()) {
            w0 = nwb.w0(nwb.w8, this.A0);
        } else {
            if (this.L5 && f2() > 0.5f) {
                return false;
            }
            if (this.o6 || this.U5 > 0.5f) {
                w0 = nwb.w0(nwb.d6, this.A0);
            } else {
                ni7 ni7Var = this.F6;
                w0 = ni7Var != null ? ni7Var.d(nwb.I.o()) : nwb.w0(nwb.s8, this.A0);
            }
        }
        return vo2.h(w0) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0053, code lost:
    
        if (r3.contains((int) r7.getX(), ((int) r7.getY()) - r6.actionBar.getMeasuredHeight()) != false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0021, code lost:
    
        if (r6.w0.b(r7.getX() - r0[0], r7.getY() - r0[1]) == false) goto L7;
     */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        by8 by8Var;
        if (this.w0 != null && motionEvent != null) {
            float[] fArr = this.z6;
            k2(fArr);
        }
        ny8 ny8Var = this.o0;
        Rect rect = this.M2;
        if (ny8Var != null && ny8Var.getVisibility() == 0 && this.o0.getRealCount() > 1) {
            this.o0.getHitRect(rect);
            if (motionEvent != null) {
            }
        }
        if (this.N4 != -1 && (by8Var = this.O) != null) {
            if (by8Var.y0()) {
                this.O.getHitRect(rect);
                if (motionEvent == null || rect.contains((int) motionEvent.getX(), ((int) motionEvent.getY()) - this.actionBar.getMeasuredHeight())) {
                    by8 by8Var2 = this.O;
                    return by8Var2.getSelectedTab() == by8Var2.L0.getFirstTabId();
                }
            }
            return false;
        }
        return true;
    }

    @Override // bp6
    public final v45 j() {
        return getBaseSimpleGlass().e();
    }

    public final om j2(TLRPC.EmojiStatus emojiStatus, boolean z) {
        if (this.G == null) {
            om omVar = new om(bm.M(24.0f), 2, this.f, false);
            this.G = omVar;
            if (this.H0) {
                omVar.a();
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
                this.G.g(r2(), z);
                this.G.m(false, z);
            }
        } else if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
            if ((tL_emojiStatusCollectible.flags & 1) == 0 || tL_emojiStatusCollectible.until > ((int) (System.currentTimeMillis() / 1000))) {
                this.F = Long.valueOf(tL_emojiStatusCollectible.collectible_id);
                this.G.j(tL_emojiStatusCollectible.document_id, z);
                this.G.m(true, z);
            } else {
                this.G.g(r2(), z);
                this.G.m(false, z);
            }
        } else {
            this.G.g(r2(), z);
            this.G.m(false, z);
        }
        W3();
        return this.G;
    }

    public final void j3() {
        Bundle k = lu2.k("addToGroup", true);
        k.putLong("chatId", this.F2.id);
        ei5 ei5Var = new ei5(k);
        TLRPC.ChatFull chatFull = this.v2;
        ei5Var.J = chatFull;
        if (chatFull != null && chatFull.participants != null) {
            wn6 wn6Var = new wn6();
            for (int i = 0; i < this.v2.participants.participants.size(); i++) {
                wn6Var.k(this.v2.participants.participants.get(i).user_id, null);
            }
            ei5Var.K = wn6Var;
        }
        ei5Var.y = new cx8(this, (byte) 9);
        presentFragment(ei5Var);
    }

    public final void j4(boolean z, boolean z2) {
        if (this.d == null) {
            if (z) {
                m4(false);
            }
            p4();
            return;
        }
        if (!z2 && this.a.isInLayout()) {
            dy8 dy8Var = this.a;
            if (dy8Var.H) {
                dy8Var.post(new lb8((byte) 2, (Object) this, z));
                return;
            }
            return;
        }
        oz8 oz8Var = new oz8(this);
        oz8Var.a = this.O2;
        oz8Var.e(oz8Var.b);
        ArrayList arrayList = oz8Var.d;
        arrayList.clear();
        ArrayList arrayList2 = oz8Var.e;
        arrayList2.clear();
        arrayList.addAll(this.U4);
        arrayList2.addAll(this.V4);
        oz8Var.f = this.x4;
        oz8Var.g = this.y4;
        if (z) {
            m4(false);
        }
        t3();
        p4();
        oz8Var.e(oz8Var.c);
        try {
            x58.a(oz8Var, true).c(this.d);
        } catch (Exception e) {
            mf4.g(e, true);
            this.d.f();
        }
        int i = this.J6;
        if (i >= 0) {
            this.c.g1(i, this.K6 - this.a.getPaddingTop());
        }
        bm.Y3(this.a);
    }

    public final void k2(float[] fArr) {
        View view = this.w0;
        float f = 0.0f;
        float f2 = 0.0f;
        while (view != null && view != this.fragmentView) {
            f += view.getX();
            f2 += view.getY();
            if (!(view.getParent() instanceof View)) {
                break;
            }
            view = (View) view.getParent();
            f -= view.getScrollX();
            f2 -= view.getScrollY();
        }
        fArr[0] = f;
        fArr[1] = f2;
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
    public final void k3(boolean z) {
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
            ny8 ny8Var = this.o0;
            int realPosition = ny8Var != null ? ny8Var.getRealPosition() : 0;
            ny8 ny8Var2 = this.o0;
            ws5 ws5Var = null;
            ws5 G = ny8Var2 != null ? ny8Var2.G(realPosition) : null;
            ny8 ny8Var3 = this.o0;
            TLRPC.Photo F = ny8Var3 != null ? ny8Var3.F(realPosition) : null;
            long j = this.e1;
            zy8 zy8Var = this.q5;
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
                if (F != null && !F.video_sizes.isEmpty() && (y = hf4.y(1000, F.video_sizes)) != null) {
                    ws5Var = ws5.j(y, F);
                }
                PhotoViewer.r0().m1(null, fileLocation3, G, ws5Var, null, null, null, 0, zy8Var, null, 0L, 0L, 0L, true, null, null);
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
            if (F != null && !F.video_sizes.isEmpty() && (y2 = hf4.y(1000, F.video_sizes)) != null) {
                ws5Var = ws5.j(y2, F);
            }
            PhotoViewer.r0().m1(null, fileLocation4, G, ws5Var, null, null, null, 0, zy8Var, null, 0L, 0L, 0L, true, null, null);
        }
    }

    public final void k4() {
        if (this.c0 == null || this.r == null) {
            return;
        }
        int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? bm.m : 0);
        boolean z = this.G1;
        if (z && this.J1 == 2 && this.Y != null) {
            this.c0.setAlpha(this.T1);
            this.c0.f(bm.M(74.0f) + this.a.getMeasuredWidth(), d2() - bm.M(74.0f));
            return;
        }
        if (z) {
            this.c0.setAlpha(this.T1);
        }
        float f = currentActionBarHeight;
        float M = this.Q1 + f + bm.M(74.0f);
        float min = Math.min(d2(), M - f);
        this.c0.f(M - min, min - bm.M(74.0f));
    }

    public final int l2() {
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        return org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + ((aVar == null || !aVar.getOccupyStatusBar()) ? 0 : bm.m);
    }

    public final void l3() {
        TLRPC.User X1;
        if (this.e1 == 0 || b2() || (X1 = getMessagesController().X1(Long.valueOf(this.e1))) == null || (X1 instanceof TLRPC.TL_userEmpty)) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", this.e1);
        if (getMessagesController().C(bundle, this, null, null)) {
            boolean z = this.arguments.getBoolean("removeFragmentOnChatOpen", true);
            if (!bm.R1() && z) {
                dv7 notificationCenter = getNotificationCenter();
                int i = dv7.s;
                notificationCenter.n(this, i);
                getNotificationCenter().k(i, new Object[0]);
            }
            int i2 = getArguments().getInt("nearby_distance", -1);
            if (i2 >= 0) {
                bundle.putInt("nearby_distance", i2);
            }
            kw1 kw1Var = new kw1(bundle);
            dy6 mediaDataController = getMediaDataController();
            TLRPC.Document document = mediaDataController.z0;
            mediaDataController.p1();
            kw1Var.aa = document;
            kw1Var.ba = false;
            presentFragment(kw1Var, z);
            if (!bm.R1() || this.J0) {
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
    public final void l4(boolean z) {
        int i;
        d09 d09Var;
        if (z && (i = this.O3) >= 0 && (d09Var = this.d) != null) {
            d09Var.g(i);
        }
        bx8 bx8Var = this.a0;
        if (bx8Var == null || this.s1) {
            return;
        }
        SharedPreferences sharedPreferences = xi7.s1(this.currentAccount).Z3;
        long j = this.i1;
        if (j == 0) {
            j = this.e1;
            if (j == 0) {
                j = -this.f1;
            }
        }
        long j2 = j;
        boolean z2 = false;
        String p = cx7.p(j2, this.g1, false);
        boolean contains = sharedPreferences.contains("notify2_" + p);
        int g = j07.g("notify2_", p, sharedPreferences, 0);
        int g2 = j07.g("notifyuntil_", p, sharedPreferences, 0);
        if (g != 3 || g2 == Integer.MAX_VALUE) {
            if (g == 0) {
                if (!contains) {
                    z2 = getNotificationsController().x(j2, null, false, false);
                }
                z2 = true;
            }
        }
        bx8Var.setNotifications(z2);
    }

    public final float m2() {
        return (1.0f - f2()) * Math.max(this.U5, this.n6);
    }

    public final void m3() {
        TLRPC.ChatFull chatFull = this.v2;
        if (chatFull == null || chatFull.linked_chat_id == 0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", this.v2.linked_chat_id);
        if (getMessagesController().C(bundle, this, null, null)) {
            presentFragment(new kw1(bundle));
        }
    }

    public final void m4(boolean z) {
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
                    i2 = bh4.g(i, i2, 1, arrayList);
                }
                i = TLObject.FLAG_31;
                i2 = bh4.g(i, i2, 1, arrayList);
            } else {
                try {
                    break;
                } catch (Exception e) {
                    mf4.g(e, true);
                }
            }
        }
        Collections.sort(this.D2, Comparator$-EL.reversed(Comparator$-CC.comparingInt(new fp1(arrayList, b))));
        if (z && this.d != null && this.x4 > 0) {
            bm.Y3(this.a);
        }
        if (this.O == null || this.N4 == -1) {
            return;
        }
        if ((this.D2.size() > 5 || this.W4 == 2) && this.W4 != 1) {
            this.O.l1(this.D2, this.v2);
        }
    }

    public final int n2() {
        return d2() + o2();
    }

    public final void n3(boolean z) {
        TLRPC.TL_businessLocation tL_businessLocation;
        TLRPC.UserFull userFull = this.w2;
        if (userFull == null || (tL_businessLocation = userFull.business_location) == null) {
            return;
        }
        byte b = 0;
        if (tL_businessLocation.geo_point == null || z) {
            boolean z2 = o21.a;
            org.telegram.messenger.a.q();
            try {
                getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?q=" + this.w2.business_location.address, new Object[0]))));
                return;
            } catch (Exception e) {
                mf4.g(e, true);
                return;
            }
        }
        ez8 ez8Var = new ez8(3, b);
        ez8Var.setResourceProvider(this.A0);
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.local_id = -1;
        tL_message.peer_id = getMessagesController().y1(a());
        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
        TLRPC.TL_businessLocation tL_businessLocation2 = this.w2.business_location;
        tL_messageMediaGeo.geo = tL_businessLocation2.geo_point;
        tL_messageMediaGeo.address = tL_businessLocation2.address;
        tL_message.media = tL_messageMediaGeo;
        ez8Var.V0 = false;
        ez8Var.G0(new pa7(njc.t0, tL_message, false, false));
        presentFragment(ez8Var);
    }

    public final void n4() {
        CharSequence charSequence;
        oy8 oy8Var = this.r;
        if (oy8Var != null) {
            if ((!this.o6 || (charSequence = this.t6) == null) && (!this.T6 || (charSequence = this.S6) == null)) {
                charSequence = this.R6;
            }
            if (!oy8Var.o(charSequence, !this.G1) || this.fragmentView == null) {
                return;
            }
            Y2(false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean needDelayOpenAnimation() {
        return this.J1 == 0;
    }

    public final int o2() {
        return d2() == 0 ? bm.M(168.0f) : bm.M(152.0f);
    }

    public final void o3(int i, TLRPC.User user, TLRPC.ChatParticipant chatParticipant, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z) {
        boolean[] zArr = new boolean[1];
        yy8 yy8Var = new yy8(this, user.id, this.f1, tL_chatAdminRights, this.F2.default_banned_rights, tL_chatBannedRights, str, i, zArr, user);
        yy8Var.Y0 = new az8(this, i, chatParticipant, z, zArr);
        presentFragment(yy8Var);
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
    public final void o4(boolean z) {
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
        ws5 m;
        ws5 m2;
        ws5 C;
        View m3;
        TLRPC.Chat chat;
        ws5 ws5Var;
        int i;
        TLRPC.VideoSize videoSize;
        zlc zlcVar;
        TLRPC.User user;
        ws5 ws5Var2;
        ws5 ws5Var3;
        TLRPC.User user2;
        TLRPC.UserStatus userStatus;
        boolean z5;
        xta xtaVar;
        p09 p09Var;
        Drawable drawable;
        boolean z6;
        boolean F2;
        boolean z7;
        boolean z8;
        u02 u02Var;
        String str2;
        TL_stars.Tl_starsRating tl_starsRating;
        TL_stars.Tl_starsRating tl_starsRating2;
        ws5 ws5Var4;
        bm3 bm3Var;
        tk3 tk3Var;
        if (this.Y == null || this.f == null || getParentActivity() == null) {
            return;
        }
        jq5 jq5Var = this.parentLayout;
        if (jq5Var == null || jq5Var.getFragmentStack().size() < 2) {
            obj = null;
        } else {
            Object obj2 = (org.telegram.ui.ActionBar.e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2);
            obj = obj2 instanceof u02 ? obj2 : null;
            if (obj2 instanceof cp6) {
                obj2 = ((cp6) obj2).N;
            }
            if ((obj2 instanceof bm3) && (tk3Var = (bm3Var = (bm3) obj2).H3) != null) {
                al3 al3Var = tk3Var.a;
                if (js8.A(al3Var)) {
                    this.l5 = bm3Var;
                    obj = al3Var;
                }
            }
        }
        if (obj instanceof kw1) {
            kw1 kw1Var = (kw1) obj;
            if (kw1Var.p1 != null && kw1Var.g4 == 8) {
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
                    ni7 ni7Var = this.F6;
                    ni7 a = ni7.a(emojiStatus);
                    this.F6 = a;
                    if (a == null) {
                        int n = bkc.n(X1);
                        oi7 oi7Var = xi7.s1(this.currentAccount).I3;
                        a = oi7Var == null ? null : oi7Var.d(n);
                        this.F6 = a;
                    }
                    if (ni7Var != a) {
                        w4();
                    }
                    r09 r09Var = this.d1;
                    if (r09Var != null) {
                        boolean z11 = emojiStatus instanceof TLRPC.TL_emojiStatusCollectible;
                        r09Var.b(z11 ? ((TLRPC.TL_emojiStatusCollectible) emojiStatus).pattern_document_id : bkc.m(X1), z11);
                    }
                    t3b t3bVar = this.T;
                    if (t3bVar != null) {
                        t3bVar.b.a(this.F6);
                        t3bVar.invalidate();
                    }
                    C3(emojiStatus instanceof TLRPC.TL_emojiStatusCollectible ? emojiStatus : null);
                    ws5 m4 = ws5.m(njc.t0, 0, X1);
                    ws5 m5 = ws5.m(njc.t0, 1, X1);
                    ws5 m6 = ws5.m(njc.t0, 4, X1);
                    TLRPC.UserFull userFull = this.w2;
                    if (userFull != null) {
                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                        videoSize = hf4.T((userProfilePhoto2 == null || !userProfilePhoto2.personal) ? userFull.profile_photo : userFull.personal_photo);
                        if (videoSize != null) {
                            zlcVar = new zlc(videoSize, X1.premium, 2);
                            ws5 C2 = this.o0.C(m5, m4);
                            if (this.J2 == null) {
                                this.o0.H(zlcVar, m4, m5, z);
                            }
                            if (this.K2 == null) {
                                if (videoSize != null) {
                                    this.f0.setImageDrawable(zlcVar);
                                } else {
                                    if (m6 == null || X1.photo.personal) {
                                        user = X1;
                                        ws5Var3 = m5;
                                        my8 my8Var = this.f0;
                                        my8Var.a.Y(C2, "g", m4, "100_100", ws5Var3, "50_50", this.q0, 0L, null, user, 1);
                                        ws5Var2 = m4;
                                        my8Var.f();
                                    } else {
                                        this.f0.getImageReceiver().z1 = true;
                                        my8 my8Var2 = this.f0;
                                        user = X1;
                                        ws5Var3 = m5;
                                        my8Var2.a.Y(m6, "avatar", m4, "50_50", ws5Var3, "50_50", this.q0, 0L, null, user, 1);
                                        my8Var2.f();
                                        ws5Var2 = m4;
                                    }
                                    int i2 = this.P2;
                                    if (ws5Var3 == null ? i2 == -1 : i2 != -1) {
                                        j4(false, false);
                                        Y2(true);
                                    }
                                    if (ws5Var2 != null || ((ws5Var4 = this.C0) != null && ws5Var2.s == ws5Var4.s)) {
                                        user2 = user;
                                    } else {
                                        this.C0 = ws5Var2;
                                        TLRPC.User user3 = user;
                                        getFileLoader().X(ws5Var2, user3, null, 0, 1);
                                        user2 = user3;
                                    }
                                    CharSequence r = bkc.r(user2);
                                    if (user2.id != getUserConfig().e()) {
                                        long j2 = user2.id;
                                        if (j2 == 489000) {
                                            str = kh6.M0(2131743204, null);
                                        } else if (j2 == 333000 || j2 == 777000 || j2 == 42777) {
                                            str = kh6.M0(2131745225, null);
                                        } else if (xi7.K2(user2)) {
                                            str = kh6.M0(2131743911, null);
                                        } else if (this.s2) {
                                            int i3 = user2.bot_active_users;
                                            str = i3 != 0 ? kh6.H(',', "BotUsers", i3) : bkc.e(user2);
                                        } else {
                                            boolean[] zArr = this.K0;
                                            zArr[0] = false;
                                            str = kh6.d0(this.currentAccount, user2, zArr, z10 ? new boolean[1] : null);
                                            boolean z12 = (zArr[0] || getUserConfig().p() || (userStatus = user2.status) == null || (!(userStatus instanceof TLRPC.TL_userStatusRecently) && !(userStatus instanceof TLRPC.TL_userStatusLastMonth) && !(userStatus instanceof TLRPC.TL_userStatusLastWeek)) || !userStatus.by_me) ? false : true;
                                            oy8 oy8Var = this.r;
                                            z5 = z12;
                                            if (oy8Var != null) {
                                                z5 = z12;
                                                if (!this.o6) {
                                                    int i4 = (zArr[0] && this.F6 == null) ? nwb.qi : nwb.B8;
                                                    oy8Var.setTag(Integer.valueOf(i4));
                                                    z5 = z12;
                                                    if (!this.q2) {
                                                        this.r.setTextColor(F1(nwb.w0(i4, this.A0), Boolean.valueOf(zArr[0])));
                                                        z5 = z12;
                                                    }
                                                }
                                            }
                                            TLRPC.UserProfilePhoto userProfilePhoto3 = user2.photo;
                                            this.w5 = userProfilePhoto3 == null && userProfilePhoto3.personal;
                                            r = dy3.m(r, this.f.getPaint().getFontMetricsInt(), false, null, 0);
                                            if (z2) {
                                                this.f0.setAnimateFromImageReceiver(((kw1) obj).p1.getAvatarImageView().getImageReceiver());
                                            }
                                            this.f.l(r, false);
                                            xtaVar = this.simpleActionBar;
                                            if (xtaVar != null) {
                                                xtaVar.setTitle(r);
                                            }
                                            this.r.setDrawablePadding(bm.M(9.0f));
                                            this.r.setRightDrawableInside(true);
                                            oy8 oy8Var2 = this.r;
                                            if (z5) {
                                                p09Var = null;
                                            } else {
                                                if (this.Y6 == null) {
                                                    p09 p09Var2 = new p09(kh6.M0(2131744480, null));
                                                    this.Y6 = p09Var2;
                                                    p09Var2.setAlpha((int) (Math.min(1.0f, this.Q1 / n2()) * 255.0f));
                                                    this.Y6.a(vo2.f(this.l2, nwb.r1(0.5f, nwb.a(0.18f, -0.1f, this.c1)), 603979775));
                                                }
                                                p09Var = this.Y6;
                                            }
                                            oy8Var2.i(p09Var);
                                            this.r.setRightDrawableOnClick(!z5 ? new ix8(this, (byte) 5) : null);
                                            if (this.E2 == null) {
                                                drawable = this.x;
                                                if (drawable == null) {
                                                    drawable = nwb.l4.getConstantState().newDrawable().mutate();
                                                    this.x = drawable;
                                                }
                                            } else {
                                                drawable = null;
                                            }
                                            this.f.setRightDrawableOutside(false);
                                            z6 = user2.scam;
                                            if (!z6 || user2.fake) {
                                                xt1 xt1Var = this.f;
                                                int i5 = !z6 ? 1 : 0;
                                                if (this.L == null) {
                                                    v1a v1aVar = new v1a(i5);
                                                    this.L = v1aVar;
                                                    v1aVar.b(nwb.w0(nwb.h8, this.A0));
                                                }
                                                xt1Var.j(this.L);
                                                this.n = kh6.M0(2131745526, null);
                                            } else {
                                                boolean z13 = user2.verified;
                                                xt1 xt1Var2 = this.f;
                                                if (z13) {
                                                    xt1Var2.j(w2());
                                                    this.n = kh6.M0(2131754734, null);
                                                } else {
                                                    xt1Var2.j(null);
                                                    this.n = null;
                                                }
                                            }
                                            if (!xi7.K2(user2) || gi3.f(emojiStatus) == 0) {
                                                getMessagesController().getClass();
                                                F2 = xi7.F2(user2);
                                                xt1 xt1Var3 = this.f;
                                                if (F2) {
                                                    xt1Var3.i(null);
                                                    this.h = null;
                                                    z7 = false;
                                                    z8 = false;
                                                } else {
                                                    xt1Var3.i(j2(null, true));
                                                    this.h = kh6.M0(2131754797, null);
                                                    z7 = true;
                                                    z8 = false;
                                                }
                                            } else {
                                                this.f.i(j2(emojiStatus, true));
                                                this.h = kh6.M0(2131754797, null);
                                                z8 = true;
                                                z7 = false;
                                            }
                                            if (drawable == null || this.E2 != null || user2.bot_verification_icon == 0) {
                                                this.f.setLeftDrawableOutside(false);
                                            } else {
                                                this.f.setLeftDrawableOutside(true);
                                                drawable = g2(user2.bot_verification_icon);
                                            }
                                            this.f.setLeftDrawable(drawable);
                                            if (!z8 || z7) {
                                                this.f.setRightDrawableOutside(true);
                                            }
                                            if (user2.self) {
                                                getMessagesController().getClass();
                                                if (xi7.F2(user2)) {
                                                    this.f.setRightDrawableOnClick(new ix8(this, (byte) 6));
                                                }
                                            }
                                            if (!user2.self) {
                                                getMessagesController().getClass();
                                                if (xi7.F2(user2)) {
                                                    xt1 xt1Var4 = this.f;
                                                    TLRPC.User user4 = user2;
                                                    user2 = user4;
                                                    xt1Var4.setRightDrawableOnClick(new wg((Object) this, (Object) emojiStatus, (Object) user4, (Object) xt1Var4, (byte) 15));
                                                }
                                            }
                                            if (this.e1 != njc.h(this.currentAccount).n) {
                                                if (this.v5) {
                                                    TLRPC.UserFull userFull2 = this.w2;
                                                    if (userFull2 == null || (tl_starsRating = userFull2.stars_rating) == null || tl_starsRating.stars >= 0) {
                                                        str2 = null;
                                                        str = kh6.M0(2131747492, null);
                                                    } else {
                                                        str2 = null;
                                                        str = kh6.M0(2131744763, null).toLowerCase(Locale.ROOT);
                                                    }
                                                } else {
                                                    str2 = null;
                                                }
                                                this.S6 = kh6.M0(2131750800, str2);
                                            } else {
                                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                                                spannableStringBuilder.append((CharSequence) " d ");
                                                TLRPC.UserProfilePhoto userProfilePhoto4 = user2.photo;
                                                spannableStringBuilder.append((CharSequence) kh6.M0((userProfilePhoto4 != null && userProfilePhoto4.personal && userProfilePhoto4.has_video) ? 2131751645 : 2131751646, null));
                                                spannableStringBuilder.setSpan(new yr3(), str.length() + 1, str.length() + 2, 0);
                                                this.S6 = spannableStringBuilder;
                                            }
                                            this.R6 = str;
                                            n4();
                                            u02Var = this.m5;
                                            if (u02Var != null) {
                                                u02Var.s();
                                            }
                                            this.f0.getImageReceiver().v0(PhotoViewer.S0(fileLocation) && (getLastStoryViewer() == null || getLastStoryViewer().t0.a != this.f0), this.v0 != null);
                                        }
                                    } else if (bkc.s(this.w2)) {
                                        this.v5 = true;
                                        TLRPC.PhotoSize x = hf4.x(this.w2.fallback_photo.sizes, 1000, false, null, false);
                                        if (x != null) {
                                            this.x5.c0(ws5.i(x, this.w2.fallback_photo), "50_50", null, 0L, null, njc.h(this.currentAccount).f(), 0);
                                        }
                                    } else {
                                        TLRPC.UserFull userFull3 = this.w2;
                                        str = (userFull3 == null || (tl_starsRating2 = userFull3.stars_rating) == null || tl_starsRating2.stars >= 0) ? kh6.M0(2131747492, null) : kh6.M0(2131744763, null).toLowerCase(Locale.ROOT);
                                    }
                                    z5 = false;
                                    TLRPC.UserProfilePhoto userProfilePhoto32 = user2.photo;
                                    this.w5 = userProfilePhoto32 == null && userProfilePhoto32.personal;
                                    r = dy3.m(r, this.f.getPaint().getFontMetricsInt(), false, null, 0);
                                    if (z2) {
                                    }
                                    this.f.l(r, false);
                                    xtaVar = this.simpleActionBar;
                                    if (xtaVar != null) {
                                    }
                                    this.r.setDrawablePadding(bm.M(9.0f));
                                    this.r.setRightDrawableInside(true);
                                    oy8 oy8Var22 = this.r;
                                    if (z5) {
                                    }
                                    oy8Var22.i(p09Var);
                                    this.r.setRightDrawableOnClick(!z5 ? new ix8(this, (byte) 5) : null);
                                    if (this.E2 == null) {
                                    }
                                    this.f.setRightDrawableOutside(false);
                                    z6 = user2.scam;
                                    if (z6) {
                                    }
                                    xt1 xt1Var5 = this.f;
                                    int i52 = !z6 ? 1 : 0;
                                    if (this.L == null) {
                                    }
                                    xt1Var5.j(this.L);
                                    this.n = kh6.M0(2131745526, null);
                                    if (xi7.K2(user2)) {
                                    }
                                    getMessagesController().getClass();
                                    F2 = xi7.F2(user2);
                                    xt1 xt1Var32 = this.f;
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
                                    if (this.e1 != njc.h(this.currentAccount).n) {
                                    }
                                    this.R6 = str;
                                    n4();
                                    u02Var = this.m5;
                                    if (u02Var != null) {
                                    }
                                    this.f0.getImageReceiver().v0(PhotoViewer.S0(fileLocation) && (getLastStoryViewer() == null || getLastStoryViewer().t0.a != this.f0), this.v0 != null);
                                }
                            }
                            user = X1;
                            ws5Var2 = m4;
                            ws5Var3 = m5;
                            int i22 = this.P2;
                            if (ws5Var3 == null) {
                                j4(false, false);
                                Y2(true);
                                if (ws5Var2 != null) {
                                }
                                user2 = user;
                                CharSequence r2 = bkc.r(user2);
                                if (user2.id != getUserConfig().e()) {
                                }
                                z5 = false;
                                TLRPC.UserProfilePhoto userProfilePhoto322 = user2.photo;
                                this.w5 = userProfilePhoto322 == null && userProfilePhoto322.personal;
                                r2 = dy3.m(r2, this.f.getPaint().getFontMetricsInt(), false, null, 0);
                                if (z2) {
                                }
                                this.f.l(r2, false);
                                xtaVar = this.simpleActionBar;
                                if (xtaVar != null) {
                                }
                                this.r.setDrawablePadding(bm.M(9.0f));
                                this.r.setRightDrawableInside(true);
                                oy8 oy8Var222 = this.r;
                                if (z5) {
                                }
                                oy8Var222.i(p09Var);
                                this.r.setRightDrawableOnClick(!z5 ? new ix8(this, (byte) 5) : null);
                                if (this.E2 == null) {
                                }
                                this.f.setRightDrawableOutside(false);
                                z6 = user2.scam;
                                if (z6) {
                                }
                                xt1 xt1Var52 = this.f;
                                int i522 = !z6 ? 1 : 0;
                                if (this.L == null) {
                                }
                                xt1Var52.j(this.L);
                                this.n = kh6.M0(2131745526, null);
                                if (xi7.K2(user2)) {
                                }
                                getMessagesController().getClass();
                                F2 = xi7.F2(user2);
                                xt1 xt1Var322 = this.f;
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
                                if (this.e1 != njc.h(this.currentAccount).n) {
                                }
                                this.R6 = str;
                                n4();
                                u02Var = this.m5;
                                if (u02Var != null) {
                                }
                                this.f0.getImageReceiver().v0(PhotoViewer.S0(fileLocation) && (getLastStoryViewer() == null || getLastStoryViewer().t0.a != this.f0), this.v0 != null);
                            } else {
                                j4(false, false);
                                Y2(true);
                                if (ws5Var2 != null) {
                                }
                                user2 = user;
                                CharSequence r22 = bkc.r(user2);
                                if (user2.id != getUserConfig().e()) {
                                }
                                z5 = false;
                                TLRPC.UserProfilePhoto userProfilePhoto3222 = user2.photo;
                                this.w5 = userProfilePhoto3222 == null && userProfilePhoto3222.personal;
                                r22 = dy3.m(r22, this.f.getPaint().getFontMetricsInt(), false, null, 0);
                                if (z2) {
                                }
                                this.f.l(r22, false);
                                xtaVar = this.simpleActionBar;
                                if (xtaVar != null) {
                                }
                                this.r.setDrawablePadding(bm.M(9.0f));
                                this.r.setRightDrawableInside(true);
                                oy8 oy8Var2222 = this.r;
                                if (z5) {
                                }
                                oy8Var2222.i(p09Var);
                                this.r.setRightDrawableOnClick(!z5 ? new ix8(this, (byte) 5) : null);
                                if (this.E2 == null) {
                                }
                                this.f.setRightDrawableOutside(false);
                                z6 = user2.scam;
                                if (z6) {
                                }
                                xt1 xt1Var522 = this.f;
                                int i5222 = !z6 ? 1 : 0;
                                if (this.L == null) {
                                }
                                xt1Var522.j(this.L);
                                this.n = kh6.M0(2131745526, null);
                                if (xi7.K2(user2)) {
                                }
                                getMessagesController().getClass();
                                F2 = xi7.F2(user2);
                                xt1 xt1Var3222 = this.f;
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
                                if (this.e1 != njc.h(this.currentAccount).n) {
                                }
                                this.R6 = str;
                                n4();
                                u02Var = this.m5;
                                if (u02Var != null) {
                                }
                                this.f0.getImageReceiver().v0(PhotoViewer.S0(fileLocation) && (getLastStoryViewer() == null || getLastStoryViewer().t0.a != this.f0), this.v0 != null);
                            }
                        }
                    } else {
                        videoSize = null;
                    }
                    zlcVar = null;
                    ws5 C22 = this.o0.C(m5, m4);
                    if (this.J2 == null) {
                    }
                    if (this.K2 == null) {
                    }
                    user = X1;
                    ws5Var2 = m4;
                    ws5Var3 = m5;
                    int i222 = this.P2;
                    if (ws5Var3 == null) {
                    }
                } else if (this.f1 != 0) {
                    TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.f1));
                    if (M0 != null) {
                        this.F2 = M0;
                    } else {
                        M0 = this.F2;
                    }
                    o54 o54Var = this.Y1;
                    if (o54Var != null) {
                        o54Var.i();
                    }
                    ni7 ni7Var2 = this.F6;
                    ni7 a2 = ni7.a(M0.emoji_status);
                    this.F6 = a2;
                    if (a2 == null) {
                        int I = we2.I(M0);
                        oi7 oi7Var2 = xi7.s1(this.currentAccount).I3;
                        a2 = oi7Var2 == null ? null : oi7Var2.d(I);
                        this.F6 = a2;
                    }
                    if (ni7Var2 != a2) {
                        w4();
                    }
                    r09 r09Var2 = this.d1;
                    if (r09Var2 != null) {
                        r09Var2.b(we2.J(M0), M0.emoji_status instanceof TLRPC.TL_emojiStatusCollectible);
                    }
                    TLRPC.EmojiStatus emojiStatus2 = M0.emoji_status;
                    C3(emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible ? (TLRPC.TL_emojiStatusCollectible) emojiStatus2 : null);
                    TLRPC.TL_forumTopic f2 = this.q1 ? getMessagesController().j4.f(this.f1, this.g1) : null;
                    if (we2.T(M0)) {
                        if (!this.q1) {
                            TLRPC.ChatFull chatFull = this.v2;
                            if (chatFull != null) {
                                TLRPC.Chat chat2 = this.F2;
                                if (!chat2.megagroup) {
                                    if (chatFull.participants_count != 0) {
                                        if (!we2.N(chat2)) {
                                        }
                                    }
                                }
                            }
                            G = this.F2.megagroup ? kh6.M0(2131748514, null).toLowerCase() : we2.t0(M0) ? kh6.M0(2131752281, null).toLowerCase() : kh6.M0(2131752292, null).toLowerCase();
                        }
                        if (this.q1) {
                            int i6 = f2 != null ? f2.totalMessagesCount - 1 : 0;
                            if (i6 > 0) {
                                kh6.G(i6, "messages", Integer.valueOf(i6));
                            } else {
                                kh6.a0("TopicProfileStatus", null, 2131743600, M0.title);
                            }
                            SpannableString spannableString = new SpannableString(">");
                            spannableString.setSpan(new wo2(R.drawable.arrow_newchat, 0), 0, 1, 33);
                            G = new SpannableStringBuilder(M0.title).append(' ').append((CharSequence) spannableString);
                            z3 = true;
                            if (z2) {
                                kw1 kw1Var2 = (kw1) obj;
                                boolean z14 = kw1Var2.p1.getSubtitleTextView() instanceof qua;
                                cs1 cs1Var = kw1Var2.p1;
                                if (z14) {
                                    ((qua) cs1Var.getSubtitleTextView()).getText();
                                } else if (cs1Var.getSubtitleTextView() instanceof io) {
                                    ((io) kw1Var2.p1.getSubtitleTextView()).getText();
                                }
                                this.f0.setAnimateFromImageReceiver(kw1Var2.p1.getAvatarImageView().getImageReceiver());
                            }
                            if (!this.q1) {
                                charSequence = f2 != null ? f2.title : "";
                            } else if (we2.p0(M0)) {
                                charSequence = kh6.M0(2131752177, null);
                            } else {
                                charSequence = M0.title;
                                if (charSequence == null) {
                                    charSequence = null;
                                }
                            }
                            if (charSequence == null) {
                                try {
                                    charSequence = dy3.m(charSequence, this.f.getPaint().getFontMetricsInt(), false, null, 0);
                                } catch (Exception unused) {
                                }
                                l = this.f.l(charSequence, false);
                                xta xtaVar2 = this.simpleActionBar;
                                if (xtaVar2 != null) {
                                    xtaVar2.setTitle(charSequence);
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
                                xt1 xt1Var6 = this.f;
                                int i7 = !z4 ? 1 : 0;
                                if (this.L == null) {
                                    v1a v1aVar2 = new v1a(i7);
                                    this.L = v1aVar2;
                                    v1aVar2.b(nwb.w0(nwb.h8, this.A0));
                                }
                                xt1Var6.j(this.L);
                                this.h = kh6.M0(2131745526, null);
                            } else {
                                boolean z15 = M0.verified;
                                xt1 xt1Var7 = this.f;
                                if (z15) {
                                    xt1Var7.j(w2());
                                    this.h = kh6.M0(2131754734, null);
                                } else {
                                    xt1Var7.j(null);
                                    this.h = null;
                                }
                            }
                            f = gi3.f(M0.emoji_status);
                            xt1 xt1Var8 = this.f;
                            if (f == 0) {
                                xt1Var8.i(j2(M0.emoji_status, false));
                                this.f.setRightDrawableOutside(true);
                                this.h = null;
                                if (we2.w(1, M0)) {
                                    this.f.setRightDrawableOnClick(new ix8(this, (byte) 7));
                                    if (this.S) {
                                        this.S = true;
                                        getMediaDataController().a1();
                                    }
                                } else {
                                    TLRPC.EmojiStatus emojiStatus3 = M0.emoji_status;
                                    if (emojiStatus3 instanceof TLRPC.TL_emojiStatusCollectible) {
                                        this.f.setRightDrawableOnClick(new rx8(this, ((TLRPC.TL_emojiStatusCollectible) emojiStatus3).slug, r9 ? (byte) 1 : (byte) 0));
                                    }
                                }
                            } else {
                                xt1Var8.i(null);
                            }
                            j = M0.bot_verification_icon;
                            xt1 xt1Var9 = this.f;
                            if (j == 0) {
                                xt1Var9.setLeftDrawableOutside(true);
                                this.f.setLeftDrawable(g2(M0.bot_verification_icon));
                            } else {
                                xt1Var9.setLeftDrawable((Drawable) null);
                            }
                            if (we2.d0(this.currentAccount, this.i1)) {
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                spannableStringBuilder2.append((CharSequence) "* ");
                                spannableStringBuilder2.setSpan(new wo2(R.drawable.mini_ephemeral_hidden_16, 0), 0, 1, 33);
                                spannableStringBuilder2.append((CharSequence) kh6.M0(2131751884, null));
                                spannableStringBuilder2.append((CharSequence) " * ");
                                int length = spannableStringBuilder2.length();
                                spannableStringBuilder2.setSpan(new yr3(), length - 2, length - 1, 33);
                                spannableStringBuilder2.append(G);
                                G = spannableStringBuilder2;
                            }
                            this.R6 = G;
                            this.S6 = null;
                            n4();
                            if (this.q1) {
                                oy8 oy8Var3 = this.r;
                                if (z3) {
                                    oy8Var3.setOnClickListener(new ix8(this, (byte) 8));
                                } else {
                                    oy8Var3.setOnClickListener(null);
                                    this.r.setClickable(false);
                                }
                            }
                            if (l) {
                                Y2(true);
                            }
                            TLRPC.ChatPhoto chatPhoto = M0.photo;
                            TLRPC.FileLocation fileLocation2 = (chatPhoto != null || this.q1) ? null : chatPhoto.photo_big;
                            if (!this.q1) {
                                bs4.q(this.f0, f2, true, true, this.A0);
                                m2 = null;
                                C = null;
                                m = null;
                            } else if (we2.p0(this.F2)) {
                                TLRPC.Chat u1 = getMessagesController().u1(this.F2.id);
                                this.q0.p(u1);
                                m = ws5.m(this.currentAccount, 0, u1);
                                m2 = ws5.m(this.currentAccount, 1, u1);
                                C = this.o0.C(m2, m);
                            } else {
                                this.q0.p(M0);
                                m = ws5.m(this.currentAccount, 0, M0);
                                m2 = ws5.m(this.currentAccount, 1, M0);
                                ny8 ny8Var = this.o0;
                                C = ny8Var != null ? ny8Var.C(m2, m) : null;
                            }
                            boolean H = this.o0.H(null, m, m2, z);
                            if ((m != null || H) && this.q2 && (m3 = this.c.m(0)) != null) {
                                this.a.A0(0, m3.getTop() - n2(), t63.h);
                            }
                            String str3 = (C == null && C.p == 2) ? "g" : null;
                            if (this.K2 == null || this.q1) {
                                chat = M0;
                            } else {
                                TLRPC.Chat chat3 = M0;
                                this.f0.k(C, str3, m2, "50_50", this.q0, chat3);
                                chat = chat3;
                            }
                            if (m != null && ((ws5Var = this.C0) == null || m.s != ws5Var.s)) {
                                this.C0 = m;
                                getFileLoader().X(m, chat, null, 0, 1);
                            }
                            this.f0.getImageReceiver().v0(PhotoViewer.S0(fileLocation2) && (getLastStoryViewer() == null || getLastStoryViewer().t0.a != this.f0), this.v0 != null);
                        } else if (!this.F2.megagroup) {
                            kh6.S(new int[1], this.v2.participants_count);
                            boolean z16 = this.F2.megagroup;
                            TLRPC.ChatFull chatFull2 = this.v2;
                            if (z16) {
                                kh6.G(chatFull2.participants_count, "Members", new Object[0]);
                                G = kh6.H(',', "Members", this.v2.participants_count);
                            } else {
                                kh6.G(chatFull2.participants_count, "Subscribers", new Object[0]);
                                G = kh6.H(',', "Subscribers", this.v2.participants_count);
                            }
                        } else if (this.C2 <= 1 || (i = this.v2.participants_count) == 0) {
                            int i8 = this.v2.participants_count;
                            if (i8 == 0) {
                                G = M0.has_geo ? kh6.M0(2131748377, null).toLowerCase() : we2.t0(M0) ? kh6.M0(2131748373, null).toLowerCase() : kh6.M0(2131748376, null).toLowerCase();
                            } else {
                                kh6.G(i8, "Members", new Object[0]);
                                G = kh6.H(',', "Members", this.v2.participants_count);
                            }
                        } else {
                            kh6.G(i, "Members", new Object[0]);
                            kh6.G(Math.min(this.C2, this.v2.participants_count), "OnlineCount", new Object[0]);
                            G = bh4.y(kh6.H(',', "Members", this.v2.participants_count), ", ", kh6.H(',', "OnlineCount", Math.min(this.C2, this.v2.participants_count)));
                        }
                    } else if (we2.k0(M0)) {
                        G = kh6.M0(2131742320, null);
                    } else if (we2.l0(M0)) {
                        G = kh6.M0(2131742326, null);
                    } else {
                        int i9 = M0.participants_count;
                        TLRPC.ChatFull chatFull3 = this.v2;
                        if (chatFull3 != null && (chatParticipants = chatFull3.participants) != null) {
                            i9 = chatParticipants.participants.size();
                        }
                        G = (i9 == 0 || this.C2 <= 1) ? kh6.G(i9, "Members", new Object[0]) : bh4.y(kh6.G(i9, "Members", new Object[0]), ", ", kh6.G(this.C2, "OnlineCount", new Object[0]));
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
                    xt1 xt1Var62 = this.f;
                    int i72 = !z4 ? 1 : 0;
                    if (this.L == null) {
                    }
                    xt1Var62.j(this.L);
                    this.h = kh6.M0(2131745526, null);
                    f = gi3.f(M0.emoji_status);
                    xt1 xt1Var82 = this.f;
                    if (f == 0) {
                    }
                    j = M0.bot_verification_icon;
                    xt1 xt1Var92 = this.f;
                    if (j == 0) {
                    }
                    if (we2.d0(this.currentAccount, this.i1)) {
                    }
                    this.R6 = G;
                    this.S6 = null;
                    n4();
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
                    this.a.A0(0, m3.getTop() - n2(), t63.h);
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
                Y2(true);
            }
        }
        z2 = false;
        this.v5 = false;
        this.w5 = false;
        str = "";
        if (this.e1 == 0) {
        }
        Y2(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        mt5 mt5Var = this.r0;
        if (mt5Var != null) {
            mt5Var.h(i, i2, intent);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        by8 by8Var;
        gpa gpaVar;
        if (super.onBackPressed(z)) {
            by8 by8Var2 = this.O;
            if (by8Var2 == null || (gpaVar = by8Var2.L0) == null || !gpaVar.o0) {
                if (by8Var2 == null || !by8Var2.s0()) {
                    if (this.N4 == -1 || (by8Var = this.O) == null || !by8Var.F1) {
                        return this.actionBar.isEnabled();
                    }
                    if (z) {
                        by8Var.F(true);
                    }
                } else if (z) {
                    if (!this.O.i0()) {
                        this.O.J();
                        return false;
                    }
                    if (getParentActivity() != null && this.visibleDialog == null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.A0, getParentActivity());
                        String M0 = kh6.M0(2131745942, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.S = M0;
                        deVar.U = kh6.M0(2131745943, null);
                        alertDialog$Builder.j(kh6.M0(2131751364, null), new cx8(this, (byte) 7));
                        alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                        showDialog(deVar);
                        TextView textView = (TextView) deVar.d(-1);
                        if (textView != null) {
                            lxb.X(textView, nwb.q7, this.A0);
                            return false;
                        }
                    }
                }
            } else if (z) {
                P3();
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
        this.N6 = false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        View view;
        super.onBecomeFullyVisible();
        x4();
        this.N6 = true;
        S1();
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
        by8 by8Var = this.O;
        if (by8Var != null) {
            by8Var.onConfigurationChanged(configuration);
        }
        y2();
        if (this.o2 && this.q2 && (m = this.c.m(0)) != null) {
            this.a.scrollBy(0, m.getTop() - n2());
        }
        View view = this.fragmentView;
        if (view == null) {
            return;
        }
        view.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 10));
    }

    /* JADX WARN: Code restructure failed: missing block: B:173:0x0535, code lost:
    
        if (((qua) r0.getSubtitleTextView()).getLeftDrawable() != null) goto L191;
     */
    /* JADX WARN: Removed duplicated region for block: B:280:0x088d  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0877  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AnimatorSet onCustomTransitionAnimation(boolean z, Runnable runnable) {
        org.telegram.ui.ActionBar.a aVar;
        t7 t7Var;
        x09 x09Var;
        t7 t7Var2;
        Object obj;
        s6 s6Var;
        t7 j;
        String str;
        long j2;
        float f;
        float f2;
        float f3;
        boolean z2;
        TLRPC.Chat chat;
        bm3 bm3Var;
        tk3 tk3Var;
        byte b = 1;
        if (!this.J0) {
            p4();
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
                jq5 jq5Var = this.parentLayout;
                if (jq5Var != null && jq5Var.getFragmentStack().size() >= 2) {
                    Object obj2 = (org.telegram.ui.ActionBar.e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2);
                    if (obj2 instanceof u02) {
                        this.m5 = (u02) obj2;
                    }
                    if (obj2 instanceof cp6) {
                        obj2 = ((cp6) obj2).N;
                    }
                    if ((obj2 instanceof bm3) && (tk3Var = (bm3Var = (bm3) obj2).H3) != null) {
                        al3 al3Var = tk3Var.a;
                        if (js8.A(al3Var)) {
                            this.l5 = bm3Var;
                            this.m5 = al3Var;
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
                u02 u02Var = this.m5;
                boolean z3 = (u02Var instanceof kw1) && ((kw1) u02Var).e != null;
                if (u02Var != null) {
                    ImageView imageView5 = this.j0;
                    if (imageView5 != null) {
                        if (!(u02Var instanceof kw1) || (chat = ((kw1) u02Var).e) == null || chat.linked_community_id == 0) {
                            imageView5.setTag(null);
                            this.j0.setVisibility(8);
                        } else {
                            imageView5.setTag(1);
                            this.j0.setVisibility(0);
                        }
                    }
                    if (this.m0 != null) {
                        u02 u02Var2 = this.m5;
                        if ((u02Var2 instanceof kw1) && we2.p0(((kw1) u02Var2).e)) {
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
                    r4();
                }
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.setDuration(this.J1 == 2 ? 250L : 180L);
                this.a.setLayerType(2, null);
                if (z) {
                    this.C6 = 0.0f;
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.r.getLayoutParams();
                    t7Var = null;
                    layoutParams.rightMargin = (int) ((bm.p * (-21.0f)) + bm.M(8.0f));
                    this.r.setLayoutParams(layoutParams);
                    if (this.J1 != 2) {
                        j2 = 0;
                        int ceil = (int) Math.ceil((bm.p * 21.0f) + (bm.q.x - bm.M(117.0f)));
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
                        this.S1 = n2();
                    } else {
                        str = "avatarAnimationProgress";
                        j2 = 0;
                        f = 1.0f;
                        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
                        layoutParams3.width = (int) ((bm.q.x - bm.M(32.0f)) / 1.38f);
                        this.f.setLayoutParams(layoutParams3);
                    }
                    this.fragmentView.setBackgroundColor(0);
                    setAvatarAnimationProgress(0.0f);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(ObjectAnimator.ofFloat(this, str, 0.0f, 1.0f));
                    la9 la9Var = this.s;
                    if (la9Var != null && la9Var.getTag() == null) {
                        this.s.setScaleX(0.2f);
                        this.s.setScaleY(0.2f);
                        this.s.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.s, (Property<la9, Float>) View.SCALE_X, f));
                        arrayList.add(ObjectAnimator.ofFloat(this.s, (Property<la9, Float>) View.SCALE_Y, f));
                        arrayList.add(ObjectAnimator.ofFloat(this.s, (Property<la9, Float>) View.ALPHA, f));
                    }
                    py8 py8Var = this.v0;
                    if (py8Var != null && this.J1 == 2) {
                        py8Var.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.v0, (Property<py8, Float>) View.ALPHA, f));
                    }
                    if (this.J1 == 2) {
                        this.s0 = e2(this.f0.getImageReceiver());
                        this.f.setTextColor(-1);
                        this.r.setTextColor(-1275068417);
                        this.actionBar.K(1090519039, false);
                        p09 p09Var = this.Y6;
                        if (p09Var != null) {
                            p09Var.a(603979775);
                        }
                        e09 e09Var = this.N;
                        e09Var.F = true;
                        e09Var.setVisibility(0);
                    }
                    byte b2 = this.J1;
                    xt1 xt1Var = this.f;
                    if (b2 == 2) {
                        xt1Var.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.f, (Property<xt1, Float>) View.ALPHA, f));
                    } else {
                        xt1Var.setAlpha(f);
                    }
                    if (this.v0 != null) {
                        long a = a();
                        py8 py8Var2 = this.v0;
                        if (a > j2) {
                            py8Var2.setAlpha(0.0f);
                            f2 = 1.0f;
                            arrayList.add(ObjectAnimator.ofFloat(this.v0, (Property<py8, Float>) View.ALPHA, 1.0f));
                        } else {
                            f2 = 1.0f;
                            py8Var2.setAlpha(1.0f);
                            this.v0.setFragmentTransitionProgress(0.0f);
                            arrayList.add(ObjectAnimator.ofFloat(this.v0, "fragmentTransitionProgress", 1.0f));
                        }
                    } else {
                        f2 = 1.0f;
                    }
                    q29 q29Var = this.w0;
                    if (q29Var != null) {
                        q29Var.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.w0, (Property<q29, Float>) View.ALPHA, f2));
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
                        arrayList.add(ObjectAnimator.ofFloat(this.Q0, (Property<eua, Float>) View.ALPHA, 1.0f));
                    }
                    if (this.N0) {
                        this.R0.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.R0, (Property<eua, Float>) View.ALPHA, 1.0f));
                    }
                    if (this.O0) {
                        this.S0.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.S0, (Property<eua, Float>) View.ALPHA, 1.0f));
                    }
                    if (this.Y0.getTag() != null) {
                        this.Y0.setAlpha(0.0f);
                        f3 = 1.0f;
                        arrayList.add(ObjectAnimator.ofFloat(this.Y0, (Property<ImageView, Float>) View.ALPHA, 1.0f));
                    } else {
                        f3 = 1.0f;
                    }
                    my8 my8Var = this.f0;
                    if (my8Var != null) {
                        my8Var.setCrossfadeProgress(f3);
                        arrayList.add(ObjectAnimator.ofFloat(this.f0, lz8.h0, 0.0f));
                    }
                    u02 u02Var3 = this.m5;
                    if (u02Var3 != null) {
                        ca2 q = u02Var3.q();
                        if (q != null) {
                            y92 y92Var = q.e;
                            bm3 bm3Var2 = this.l5;
                            View E = (bm3Var2 == null || bm3Var2.getFragmentView() == null) ? this.m5.E() : this.l5.getFragmentView();
                            RectF rectF = this.D6;
                            this.C6 = prc.c(y92Var, E, rectF) ? rectF.left : 0.0f;
                            if (q.getSubtitleTextView() instanceof qua) {
                            }
                        }
                        if (!q.T[0] && !B2(q)) {
                            z2 = false;
                            setAvatarAnimationProgress(0.0f);
                        }
                        View subtitleTextView = q.getSubtitleTextView();
                        this.a5 = subtitleTextView;
                        this.b5 = ((this.m5 instanceof kw1) || subtitleTextView == null) ? 0.0f : this.r.getPaddingLeft() - this.a5.getPaddingLeft();
                        this.Z.invalidate();
                        this.r.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.r, (Property<oy8, Float>) View.ALPHA, 1.0f));
                        z2 = true;
                        setAvatarAnimationProgress(0.0f);
                    } else {
                        z2 = false;
                    }
                    if (!z2) {
                        byte b3 = this.J1;
                        oy8 oy8Var = this.r;
                        if (b3 == 2) {
                            oy8Var.setAlpha(0.0f);
                            arrayList.add(ObjectAnimator.ofFloat(this.r, (Property<oy8, Float>) View.ALPHA, 1.0f));
                        } else {
                            oy8Var.setAlpha(1.0f);
                        }
                    }
                    animatorSet.playTogether(arrayList);
                } else {
                    t7Var = null;
                    this.S1 = this.Q1;
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(ObjectAnimator.ofFloat(this, "avatarAnimationProgress", 1.0f, 0.0f));
                    la9 la9Var2 = this.s;
                    if (la9Var2 != null) {
                        arrayList2.add(ObjectAnimator.ofFloat(la9Var2, (Property<la9, Float>) View.SCALE_X, 0.2f));
                        arrayList2.add(ObjectAnimator.ofFloat(this.s, (Property<la9, Float>) View.SCALE_Y, 0.2f));
                        arrayList2.add(ObjectAnimator.ofFloat(this.s, (Property<la9, Float>) View.ALPHA, 0.0f));
                    }
                    if (this.J1 == 2) {
                        arrayList2.add(ObjectAnimator.ofFloat(this.f, (Property<xt1, Float>) View.ALPHA, 0.0f));
                    }
                    py8 py8Var3 = this.v0;
                    if (py8Var3 != null) {
                        if (this.i1 > 0) {
                            arrayList2.add(ObjectAnimator.ofFloat(py8Var3, (Property<py8, Float>) View.ALPHA, 0.0f));
                        } else {
                            arrayList2.add(ObjectAnimator.ofFloat(py8Var3, "fragmentTransitionProgress", 0.0f));
                        }
                    }
                    q29 q29Var2 = this.w0;
                    if (q29Var2 != null) {
                        arrayList2.add(ObjectAnimator.ofFloat(q29Var2, (Property<q29, Float>) View.ALPHA, 0.0f));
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
                        arrayList2.add(ObjectAnimator.ofFloat(this.Q0, (Property<eua, Float>) View.ALPHA, 0.0f));
                    }
                    if (this.N0) {
                        this.R0.setAlpha(1.0f);
                        arrayList2.add(ObjectAnimator.ofFloat(this.R0, (Property<eua, Float>) View.ALPHA, 0.0f));
                    }
                    if (this.O0) {
                        this.S0.setAlpha(1.0f);
                        arrayList2.add(ObjectAnimator.ofFloat(this.S0, (Property<eua, Float>) View.ALPHA, 0.0f));
                    }
                    ImageView imageView6 = this.Y0;
                    if (imageView6 != null) {
                        arrayList2.add(ObjectAnimator.ofFloat(imageView6, (Property<ImageView, Float>) View.ALPHA, imageView6.getAlpha(), 0.0f));
                    }
                    my8 my8Var2 = this.f0;
                    if (my8Var2 != null) {
                        arrayList2.add(ObjectAnimator.ofFloat(my8Var2, lz8.h0, 1.0f));
                    }
                    org.telegram.ui.ActionBar.e eVar = this.parentLayout.getFragmentStack().size() > 1 ? (org.telegram.ui.ActionBar.e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2) : null;
                    if (eVar instanceof kw1) {
                        kw1 kw1Var = (kw1) eVar;
                        cs1 cs1Var = kw1Var.p1;
                        bm.L(cs1Var, new wd8((Object) this, (Object) cs1Var, (Object) kw1Var, (byte) 13));
                        View subtitleTextView2 = cs1Var.getSubtitleTextView();
                        if (((subtitleTextView2 instanceof qua) && ((qua) subtitleTextView2).getLeftDrawable() != null) || cs1Var.T[0] || B2(cs1Var)) {
                            this.a5 = cs1Var.getSubtitleTextView();
                            this.Z.invalidate();
                            arrayList2.add(ObjectAnimator.ofFloat(this.r, (Property<oy8, Float>) View.ALPHA, 0.0f));
                            animatorSet.playTogether(arrayList2);
                            x09Var = this.Z6;
                            if (x09Var != null) {
                                x09Var.animate().alpha(0.0f).setDuration(200L).setInterpolator(t63.h).start();
                            }
                        }
                        if (this.J1 == 2) {
                            arrayList2.add(ObjectAnimator.ofFloat(this.r, (Property<oy8, Float>) View.ALPHA, 0.0f));
                        }
                        animatorSet.playTogether(arrayList2);
                        x09Var = this.Z6;
                        if (x09Var != null) {
                        }
                    } else {
                        u02 u02Var4 = this.m5;
                        if (u02Var4 != null && u02Var4.q() != null) {
                            ca2 q2 = this.m5.q();
                            bm.L(q2, new kk8(this, q2, (byte) 23));
                            if (B2(q2)) {
                                View subtitleTextView3 = q2.getSubtitleTextView();
                                this.a5 = subtitleTextView3;
                                this.b5 = ((this.m5 instanceof kw1) || subtitleTextView3 == null) ? 0.0f : this.r.getPaddingLeft() - this.a5.getPaddingLeft();
                                this.Z.invalidate();
                                arrayList2.add(ObjectAnimator.ofFloat(this.r, (Property<oy8, Float>) View.ALPHA, 0.0f));
                                animatorSet.playTogether(arrayList2);
                                x09Var = this.Z6;
                                if (x09Var != null) {
                                }
                            }
                        }
                        if (this.J1 == 2) {
                        }
                        animatorSet.playTogether(arrayList2);
                        x09Var = this.Z6;
                        if (x09Var != null) {
                        }
                    }
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new fx8(this, b));
                animatorSet.playTogether(ofFloat);
                if (this.P0 == null || (obj = this.m5) == null || (s6Var = ((org.telegram.ui.ActionBar.e) obj).getActionBar().F) == null || (j = s6Var.j(32)) == null || j.getVisibility() != 0) {
                    t7Var2 = t7Var;
                } else {
                    j.setAlpha(0.0f);
                    if (z) {
                        this.P0.setVisibility(0);
                    }
                    this.P0.setTag(j);
                    t7Var2 = j;
                }
                animatorSet.addListener(new k22(this, aVar, t7Var2, runnable, (byte) 4));
                animatorSet.setInterpolator(this.J1 == 2 ? t63.f : new DecelerateInterpolator());
                bm.g3(new yt(animatorSet, (byte) 1), 50L);
                return animatorSet;
            }
        }
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        dy8 dy8Var = this.a;
        if (dy8Var != null) {
            dy8Var.m1();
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
        cra craVar;
        d09 d09Var;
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
        this.i5 = ze8.i(this.arguments.getString("vcard_phone"), false);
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
                    getMessagesStorage().a.b(new kk8(this, countDownLatch, (byte) 24));
                    try {
                        countDownLatch.await();
                    } catch (Exception e2) {
                        mf4.g(e2, true);
                    }
                    if (this.F2 != null) {
                        getMessagesController().b4(this.F2, true);
                    }
                }
                o54 o54Var = this.Y1;
                if (o54Var != null) {
                    o54Var.i();
                }
                if (this.F2.megagroup) {
                    h2(true);
                } else {
                    this.C1 = null;
                }
                getNotificationCenter().b(this, dv7.V);
                getNotificationCenter().b(this, dv7.i1);
                getNotificationCenter().b(this, dv7.x2);
                getNotificationCenter().b(this, dv7.d1);
                getNotificationCenter().b(this, dv7.s3);
                dv7.e().b(this, dv7.G5);
                this.D2 = new ArrayList();
                m4(true);
                if (this.v2 == null) {
                    this.v2 = getMessagesController().N0(this.f1);
                }
                if (we2.T(this.F2)) {
                    getMessagesController().e3(this.classGuid, this.f1, true);
                } else if (this.v2 == null) {
                    this.v2 = getMessagesStorage().F0(this.f1, false, null, false, false, 0);
                }
                Z3();
                e = getUserConfig().e();
                if (this.e1 != e) {
                }
                this.s1 = true;
                craVar = this.R;
                if (craVar != null) {
                    craVar.b(this);
                    this.R = null;
                    craVar = null;
                }
                if (craVar == null) {
                }
                craVar.y.add(this);
                getNotificationCenter().b(this, 2);
                getNotificationCenter().b(this, 1);
                getNotificationCenter().b(this, dv7.s);
                getNotificationCenter().b(this, dv7.u);
                getNotificationCenter().b(this, dv7.v5);
                getNotificationCenter().b(this, dv7.F1);
                getNotificationCenter().b(this, dv7.e0);
                getNotificationCenter().b(this, dv7.A5);
                getNotificationCenter().b(this, dv7.K5);
                getNotificationCenter().b(this, dv7.l3);
                getNotificationCenter().b(this, dv7.k5);
                getNotificationCenter().b(this, dv7.B3);
                getNotificationCenter().b(this, dv7.F3);
                getNotificationCenter().b(this, dv7.G3);
                getNotificationCenter().b(this, dv7.A1);
                getNotificationCenter().b(this, dv7.i3);
                getNotificationCenter().b(this, dv7.J3);
                getNotificationCenter().b(this, dv7.Z3);
                getNotificationCenter().b(this, dv7.a4);
                dv7.e().b(this, dv7.n4);
                p4();
                d09Var = this.d;
                if (d09Var != null) {
                }
                if (this.arguments.containsKey("preload_messages")) {
                }
                if (this.e1 != 0) {
                    getConnectionsManager().sendRequest(new TL_account.getPassword(), new ox8(this, (byte) 5));
                }
                setBulletinDelegate(new ez(this, (byte) 17));
                if (this.e1 != 0) {
                    getMessagesController().R0(null);
                }
                x3();
                this.g7 = !this.J0 ? bm.M(72.0f) : 0;
                this.h7 = this.J0 ? bm.M(64.0f) : 0;
                return true;
            }
            return false;
        }
        long j = this.arguments.getLong("dialog_id", 0L);
        this.i1 = j;
        if (j != 0) {
            this.E2 = getMessagesController().a1(Integer.valueOf((int) (this.i1 & 4294967295L)));
        }
        o54 o54Var2 = this.Y1;
        if (o54Var2 != null) {
            o54Var2.i();
        }
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e1));
        if (X1 != null) {
            getNotificationCenter().b(this, dv7.N);
            getNotificationCenter().b(this, dv7.u1);
            getNotificationCenter().b(this, dv7.c0);
            getNotificationCenter().b(this, dv7.a0);
            getNotificationCenter().b(this, dv7.i0);
            getNotificationCenter().b(this, dv7.F0);
            getNotificationCenter().b(this, dv7.G0);
            getNotificationCenter().b(this, dv7.m0);
            dv7.e().b(this, dv7.C4);
            this.k1 = getMessagesController().z0.indexOfKey(this.e1) >= 0;
            if (X1.bot) {
                this.s2 = true;
                dy6 mediaDataController = getMediaDataController();
                long j2 = X1.id;
                mediaDataController.J0(j2, j2, true, this.classGuid, null);
            }
            this.w2 = getMessagesController().Y1(this.e1);
            getMessagesController().f3(getMessagesController().X1(Long.valueOf(this.e1)), this.classGuid, true, null);
            this.C1 = null;
            if (bkc.D(X1)) {
                mt5 mt5Var = new mt5(0, true, true);
                this.r0 = mt5Var;
                mt5Var.I = true;
                mt5Var.a = this;
                mt5Var.b = this;
                getMediaDataController().z();
                getMessagesController().l3();
                getMessagesController().o3(this.classGuid, getUserConfig().f(), true);
            }
            this.c5 = this.arguments.getInt("actionBarColor", 0);
            e = getUserConfig().e();
            if ((this.e1 != e || this.i1 == e) && !this.s1) {
                this.s1 = true;
            }
            craVar = this.R;
            if (craVar != null && craVar.s != this.g1) {
                craVar.b(this);
                this.R = null;
                craVar = null;
            }
            if (craVar == null) {
                craVar = new cra(this);
                this.R = craVar;
            }
            craVar.y.add(this);
            getNotificationCenter().b(this, 2);
            getNotificationCenter().b(this, 1);
            getNotificationCenter().b(this, dv7.s);
            getNotificationCenter().b(this, dv7.u);
            getNotificationCenter().b(this, dv7.v5);
            getNotificationCenter().b(this, dv7.F1);
            getNotificationCenter().b(this, dv7.e0);
            getNotificationCenter().b(this, dv7.A5);
            getNotificationCenter().b(this, dv7.K5);
            getNotificationCenter().b(this, dv7.l3);
            getNotificationCenter().b(this, dv7.k5);
            getNotificationCenter().b(this, dv7.B3);
            getNotificationCenter().b(this, dv7.F3);
            getNotificationCenter().b(this, dv7.G3);
            getNotificationCenter().b(this, dv7.A1);
            getNotificationCenter().b(this, dv7.i3);
            getNotificationCenter().b(this, dv7.J3);
            getNotificationCenter().b(this, dv7.Z3);
            getNotificationCenter().b(this, dv7.a4);
            dv7.e().b(this, dv7.n4);
            p4();
            d09Var = this.d;
            if (d09Var != null) {
                d09Var.f();
            }
            if (this.arguments.containsKey("preload_messages")) {
                getMessagesController().r0(this.e1, 0, null);
            }
            if (this.e1 != 0 && bkc.D(getMessagesController().X1(Long.valueOf(this.e1)))) {
                getConnectionsManager().sendRequest(new TL_account.getPassword(), new ox8(this, (byte) 5));
            }
            setBulletinDelegate(new ez(this, (byte) 17));
            if (this.e1 != 0 && bkc.D(getMessagesController().X1(Long.valueOf(this.e1))) && !this.s1) {
                getMessagesController().R0(null);
            }
            x3();
            this.g7 = !this.J0 ? bm.M(72.0f) : 0;
            this.h7 = this.J0 ? bm.M(64.0f) : 0;
            return true;
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        by8 by8Var = this.O;
        if (by8Var != null) {
            by8Var.P0();
        }
        cra craVar = this.R;
        if (craVar != null) {
            craVar.b(this);
        }
        cra craVar2 = this.R;
        if (craVar2 != null) {
            craVar2.y.remove(this);
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, dv7.s);
        getNotificationCenter().n(this, dv7.u);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, dv7.v5);
        getNotificationCenter().n(this, dv7.F1);
        getNotificationCenter().n(this, dv7.e0);
        getNotificationCenter().n(this, dv7.A5);
        getNotificationCenter().n(this, dv7.K5);
        getNotificationCenter().n(this, dv7.l3);
        getNotificationCenter().n(this, dv7.k5);
        getNotificationCenter().n(this, dv7.B3);
        getNotificationCenter().n(this, dv7.F3);
        getNotificationCenter().n(this, dv7.G3);
        getNotificationCenter().n(this, dv7.A1);
        getNotificationCenter().n(this, dv7.i3);
        getNotificationCenter().n(this, dv7.J3);
        getNotificationCenter().n(this, dv7.Z3);
        getNotificationCenter().n(this, dv7.a4);
        dv7.e().n(this, dv7.n4);
        ny8 ny8Var = this.o0;
        if (ny8Var != null) {
            ny8Var.K();
        }
        g19 g19Var = this.n0;
        if (g19Var != null) {
            g19Var.c();
        }
        this.w6 = null;
        if (this.e1 != 0) {
            getNotificationCenter().n(this, dv7.u1);
            getNotificationCenter().n(this, dv7.N);
            getNotificationCenter().n(this, dv7.c0);
            getNotificationCenter().n(this, dv7.a0);
            getNotificationCenter().n(this, dv7.i0);
            getNotificationCenter().n(this, dv7.F0);
            getNotificationCenter().n(this, dv7.G0);
            getNotificationCenter().n(this, dv7.m0);
            dv7.e().n(this, dv7.C4);
            getMessagesController().j1.remove(Long.valueOf(this.e1));
        } else if (this.f1 != 0) {
            dv7.e().n(this, dv7.G5);
            getNotificationCenter().n(this, dv7.s3);
            getNotificationCenter().n(this, dv7.V);
            getNotificationCenter().n(this, dv7.i1);
            getNotificationCenter().n(this, dv7.x2);
            getNotificationCenter().n(this, dv7.d1);
        }
        my8 my8Var = this.f0;
        if (my8Var != null) {
            my8Var.setImageDrawable(null);
        }
        mt5 mt5Var = this.r0;
        if (mt5Var != null) {
            mt5Var.c();
        }
        sy8 sy8Var = this.Z4;
        if (sy8Var != null) {
            sy8Var.c();
        }
        u09 u09Var = this.z2;
        if (u09Var != null && this.y2) {
            u09Var.b(true);
            this.z2 = null;
        }
        s71 s71Var = this.D5;
        if (s71Var != null) {
            this.D5 = null;
            bm.f3(s71Var);
        }
        setBulletinDelegate(null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        rpa rpaVar;
        super.onPause();
        UndoView undoView = this.M;
        if (undoView != null) {
            undoView.d(0, true);
        }
        mt5 mt5Var = this.r0;
        if (mt5Var != null) {
            mt5Var.i();
        }
        o54 o54Var = this.Y1;
        if (o54Var != null) {
            o54Var.g();
        }
        by8 by8Var = this.O;
        if (by8Var == null || (rpaVar = by8Var.W) == null) {
            return;
        }
        rpaVar.e = false;
        if (rpaVar.c != null) {
            rpaVar.a.onPause();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        boolean z;
        boolean z2;
        mt5 mt5Var = this.r0;
        if (mt5Var != null) {
            mt5Var.j(i, strArr, iArr);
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
                ptc.h(getParentActivity(), null, i);
                return;
            } else {
                ptc.l(this.F2, null, getMessagesController().g1(this.f1, false, null) == null, null, getParentActivity(), this, getAccountInstance());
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
            ptc.h(getParentActivity(), null, i);
            return;
        }
        boolean z3 = i == 102;
        TLRPC.UserFull userFull = this.w2;
        ptc.m(X1, z3, userFull != null && userFull.video_calls_available, getParentActivity(), this.w2, getAccountInstance());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        TLRPC.User X1;
        uy8 uy8Var;
        super.onResume();
        by8 by8Var = this.O;
        if (by8Var != null) {
            by8Var.e1 = true;
            qpa qpaVar = by8Var.K;
            if (qpaVar != null) {
                qpaVar.f();
            }
            xqa xqaVar = by8Var.N;
            if (xqaVar != null) {
                xqaVar.f();
            }
            yqa yqaVar = by8Var.M;
            if (yqaVar != null) {
                yqaVar.X(false);
            }
            for (int i = 0; i < by8Var.n0.length; i++) {
                by8Var.P(i);
            }
            rpa rpaVar = by8Var.W;
            if (rpaVar != null) {
                rpaVar.e = true;
                if (rpaVar.c != null) {
                    rpaVar.a.onResume();
                }
            }
        }
        y2();
        d09 d09Var = this.d;
        if (d09Var != null) {
            this.X4 = true;
            d09Var.f();
        }
        if (!((ActionBarLayout) this.parentLayout).w() && (uy8Var = this.U) != null && uy8Var.getVisibility() == 0) {
            this.U.setVisibility(8);
            this.U.setBackground(null);
        }
        mt5 mt5Var = this.r0;
        if (mt5Var != null) {
            mt5Var.k();
            setParentActivityTitle(kh6.M0(2131745159, null));
        }
        o4(true);
        View view = this.fragmentView;
        if (view != null) {
            view.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 10));
        }
        xt1 xt1Var = this.f;
        if (xt1Var != null) {
            setParentActivityTitle(xt1Var.getText());
        }
        if (this.e1 != 0 && (X1 = getMessagesController().X1(Long.valueOf(this.e1))) != null && X1.photo == null && this.Q1 >= n2()) {
            this.k2.cancel();
            float[] fArr = this.n2;
            fArr[0] = 1.0f;
            fArr[1] = 0.0f;
            y3(1.0f);
            this.o0.setVisibility(8);
            this.Q1 = n2();
            this.p2 = false;
            this.c.g1(0, n2() - this.a.getPaddingTop());
        }
        o54 o54Var = this.Y1;
        if (o54Var != null) {
            o54Var.a();
        }
        i4();
        Y2(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            this.z0.setColor(nwb.w0(nwb.i6, this.A0));
            Q3();
            t4();
            G1();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        xta xtaVar;
        if (z && (xtaVar = this.simpleActionBar) != null) {
            xtaVar.setAlpha(1.0f);
        }
        if (z) {
            if (!z2) {
                byte b = this.J1;
                if (b != 0 && this.M1) {
                    if (b == 1) {
                        this.l2 = 0.0f;
                        t3b t3bVar = this.T;
                        if (t3bVar != null) {
                            t3bVar.setParentExpanded(0.0f);
                        }
                        bx8 bx8Var = this.a0;
                        if (bx8Var != null) {
                            bx8Var.setParentExpanded(0.0f);
                        }
                        A3(0.0f);
                        d39 d39Var = this.c0;
                        if (d39Var != null) {
                            d39Var.setParentExpanded(0.0f);
                        }
                    }
                    this.G1 = false;
                    L1();
                    if (this.I1) {
                        Q1(true);
                    }
                }
                if (!this.r5) {
                    this.r5 = true;
                    this.Y4 = true;
                    this.fragmentView.requestLayout();
                }
            }
            getNotificationCenter().j(this.T4);
            uy8 uy8Var = this.U;
            if (uy8Var != null && uy8Var.getVisibility() == 0) {
                this.U.setVisibility(8);
                this.U.setBackground(null);
            }
        }
        this.H1 = false;
        N1();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        super.onTransitionAnimationProgress(z, f);
        uy8 uy8Var = this.U;
        if (uy8Var == null || uy8Var.getVisibility() != 0) {
            return;
        }
        uy8 uy8Var2 = this.U;
        if (z) {
            uy8Var2.setAlpha(1.0f - f);
        } else {
            uy8Var2.setAlpha(f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        ImageView imageView;
        bx8 bx8Var;
        super.onTransitionAnimationStart(z, z2);
        this.A6 = z;
        if (z && (bx8Var = this.a0) != null) {
            ArrayList arrayList = bx8Var.a;
            if (bx8Var.F == 6) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    yw8 yw8Var = (yw8) arrayList.get(i);
                    ia9 ia9Var = yw8Var.k;
                    if (ia9Var != null) {
                        if (yw8Var.a == 15) {
                            ia9Var.I(14);
                        } else {
                            ia9Var.I(0);
                        }
                        yw8Var.k.start();
                    }
                }
            }
        }
        if (!z && (imageView = this.P0) != null && imageView.getTag() != null && (this.P0.getTag() instanceof t7)) {
            ((t7) this.P0.getTag()).setAlpha(1.0f);
        }
        if (z ? !z2 : z2) {
            if (this.J1 != 0 && this.M1 && !this.q2) {
                this.G1 = true;
                if (!z) {
                    float[] fArr = this.w6;
                    if (fArr == null) {
                        fArr = new float[14];
                        this.w6 = fArr;
                    }
                    this.F1 = this.Q1;
                    fArr[0] = this.Y.getScaleX();
                    this.w6[1] = this.Y.getTranslationX();
                    this.w6[2] = this.Y.getTranslationY();
                    bx8 bx8Var2 = this.a0;
                    if (bx8Var2 != null) {
                        this.w6[3] = bx8Var2.getAlpha();
                    }
                    q29 q29Var = this.w0;
                    if (q29Var != null) {
                        float[] fArr2 = this.w6;
                        fArr2[4] = q29Var.h;
                        fArr2[5] = q29Var.n;
                    }
                    if (this.Y6 != null) {
                        this.w6[6] = r0.getAlpha();
                    }
                    this.w6[7] = this.f.getScaleX();
                    this.w6[8] = this.f.getTranslationY();
                    this.w6[9] = this.r.getTranslationY();
                    this.w6[10] = this.f.getLayoutParams().width;
                    float[] fArr3 = this.w6;
                    fArr3[11] = this.d2;
                    fArr3[12] = this.f.getTranslationX();
                    this.w6[13] = this.r.getTranslationX();
                    yl5 yl5Var = this.a7;
                    if (yl5Var != null) {
                        yl5Var.f(true);
                    }
                }
            }
        }
        if (z) {
            if (this.r0 != null) {
                this.T4 = getNotificationCenter().p(new int[]{dv7.r, dv7.s, dv7.Y, dv7.Z, dv7.G0, dv7.w4}, this.T4, true);
            } else {
                this.T4 = getNotificationCenter().p(new int[]{dv7.r, dv7.s, dv7.Y, dv7.Z, dv7.w4}, this.T4, true);
            }
            if (!z2 && getParentActivity() != null) {
                this.d5 = getParentActivity().getWindow().getNavigationBarColor();
            }
        }
        this.H1 = true;
        N1();
    }

    public final float p2(float f, float f2) {
        this.U6 = f;
        this.W6 = f2;
        byte b = this.J1;
        float l = Utilities.l(b == 2 ? 1.0f : (this.T1 >= 1.0f || b == 0) ? this.l2 : 0.0f);
        t3b t3bVar = this.T;
        return Math.max(0.0f, (u2() + this.u5) * l) + bh4.A(1.0f, l, f2 * (t3bVar != null ? t3bVar.getVisibilityFactor() : 0.0f), f);
    }

    public final void p3(String str, q1 q1Var) {
        if (str.startsWith("@")) {
            getMessagesController().I3(str.substring(1), this, 0, q1Var);
            return;
        }
        if (str.startsWith("#") || str.startsWith("$")) {
            bm3 bm3Var = new bm3(null);
            bm3Var.p2 = str;
            presentFragment(bm3Var);
        } else {
            if (!str.startsWith("/") || this.parentLayout.getFragmentStack().size() <= 1) {
                return;
            }
            org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2);
            if (eVar instanceof kw1) {
                finishFragment();
                ((kw1) eVar).a0.K1(null, str, false, false);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x0202, code lost:
    
        if ((r4 instanceof org.telegram.tgnet.TLRPC.TL_fileLocationToBeDeprecated) == false) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0b4e, code lost:
    
        if ((n2() + (r2 + r3)) < r18.a.getMeasuredHeight()) goto L670;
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
    public final void p4() {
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
        dy8 dy8Var;
        bx8 bx8Var;
        d39 d39Var;
        int i2;
        long j;
        boolean z2;
        TLRPC.UserFull userFull;
        boolean z3;
        TLRPC.UserFull userFull2;
        TL_payments.starRefProgram starrefprogram;
        d19 d19Var;
        TLRPC.UserFull userFull3;
        TLRPC.ChatFull chatFull5;
        TLRPC.UserFull userFull4;
        TLRPC.ChatFull chatFull6;
        TLRPC.UserFull userFull5;
        TL_bots.BotInfo botInfo;
        TLRPC.UserFull userFull6;
        TLRPC.UserFull userFull7;
        l4(false);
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
        cra craVar = this.R;
        if (craVar != null) {
            int[] iArr = craVar.c;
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
                    zh7 L0 = xi7.s1(this.currentAccount).L0(-j2);
                    if (L0 != null) {
                    }
                }
                if (this.s2) {
                    long j3 = this.e1;
                    if (j3 != 0) {
                        zh7 L02 = xi7.s1(this.currentAccount).L0(j3);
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
                    if (this.L4 || this.M4 || this.F6 != null || this.a0 == null) {
                        int i5 = this.O2;
                        this.O2 = i5 + 1;
                        this.C3 = i5;
                    } else {
                        int i6 = this.O2;
                        this.O2 = i6 + 1;
                        this.B3 = i6;
                    }
                }
                if (!bkc.D(X1) || this.s1) {
                    String p = bkc.p(X1);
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
                    if (userFull10 == null || (userFull10.flags2 & 64) == 0 || ((d19Var = this.x2) != null && d19Var.c && d19Var.d.isEmpty())) {
                        j = 0;
                    } else {
                        j = 0;
                        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.w2.personal_channel_id));
                        if (M0 != null && (we2.t0(M0) || !we2.r0(M0))) {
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
                            this.t2 = bs0.d(getContext(), this.currentAccount, this.e1);
                        }
                        if (this.u2 == null && getContext() != null) {
                            this.u2 = cq0.b(getContext(), this.currentAccount, this.e1);
                        }
                        bs0 bs0Var = this.t2;
                        boolean z8 = bs0Var != null && bs0Var.d;
                        cq0 cq0Var = this.u2;
                        boolean z9 = cq0Var != null && cq0Var.f;
                        TLRPC.UserFull userFull13 = this.w2;
                        if (userFull13 == null || !userFull13.bot_can_manage_emoji_status) {
                            if (!oka.d((Activity) getContext(), this.currentAccount, this.e1)) {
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
                        if (userFull14 != null && userFull14.can_view_revenue && tu0.g(this.currentAccount).i(this.e1) > j) {
                            int i29 = this.O2;
                            this.O2 = i29 + 1;
                            this.F4 = i29;
                        }
                        if (tu0.g(this.currentAccount).c(this.e1).amount > j || !tu0.g(this.currentAccount).k(this.e1).a[0].isEmpty()) {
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
                        if (!this.s1 && this.h5 && X1 != null && !X1.contact && !X1.bot && !bkc.C(X1.id)) {
                            int i32 = this.O2;
                            this.O2 = i32 + 1;
                            this.a4 = i32;
                            z2 = true;
                        }
                        if (!this.s1 && this.e5 != 0 && this.f5 < j && we2.y(13, getMessagesController().M0(Long.valueOf(-this.f5)))) {
                            int i33 = this.O2;
                            this.O2 = i33 + 1;
                            this.X3 = i33;
                            z2 = true;
                        }
                        if (!this.s1 || this.e5 == 0 || sx2.r(this.currentAccount).x(this.e1)) {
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
                        ny8 ny8Var = this.o0;
                        if (ny8Var == null || ny8Var.getRealCount() == 0) {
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
                    s5b.v(this.currentAccount, true).m();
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
                    boolean z10 = o21.a;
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
                    if (this.L4 || this.M4 || this.F6 != null || this.a0 == null) {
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
                if ((chatFull7 != null && (!TextUtils.isEmpty(chatFull7.about) || (this.v2.location instanceof TLRPC.TL_channelLocation))) || we2.t0(this.F2)) {
                    if (this.B3 < 0 && this.C3 < 0) {
                        if (this.L4 || this.M4 || this.F6 != null || this.a0 == null) {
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
                    if (we2.t0(this.F2)) {
                        int i66 = this.O2;
                        this.O2 = i66 + 1;
                        this.M3 = i66;
                    }
                }
                if (this.B3 < 0 && this.C3 < 0) {
                    if (this.L4 || this.M4 || this.F6 != null || this.a0 == null) {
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
                if (we2.T(chat)) {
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
                            if ((chatFull9.can_view_stars_revenue && (tu0.g(this.currentAccount).c(-this.f1).amount > 0 || !tu0.g(this.currentAccount).k(-this.f1).a[0].isEmpty())) || ((chatFull4 = this.v2) != null && chatFull4.can_view_revenue && tu0.g(this.currentAccount).i(-this.f1) > 0)) {
                                int i78 = this.O2;
                                this.O2 = i78 + 1;
                                this.G4 = i78;
                            }
                            int i79 = this.O2;
                            this.D4 = i79;
                            this.O2 = i79 + 2;
                            this.H4 = i79 + 1;
                        }
                        if (we2.T(this.F2)) {
                            TLRPC.ChatFull chatFull10 = this.v2;
                            if (chatFull10 != null) {
                                if (this.q1 || (chatParticipants = chatFull10.participants) == null || chatParticipants.participants == null || (chatParticipants instanceof TLRPC.TL_chatParticipantsForbidden)) {
                                    if (!we2.r0(this.F2) && we2.w(3, this.F2) && this.v2.participants_hidden) {
                                        int i80 = this.O2;
                                        this.z4 = i80;
                                        this.O2 = i80 + 2;
                                        this.K4 = i80 + 1;
                                    }
                                    by8 by8Var = this.O;
                                    if (by8Var != null) {
                                        by8Var.H1();
                                    }
                                } else {
                                    if (we2.w(3, this.F2) || (tL_chatBannedRights = this.F2.default_banned_rights) == null || !tL_chatBannedRights.invite_users) {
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
                                        by8 by8Var2 = this.O;
                                        if (by8Var2 != null) {
                                            by8Var2.l1(null, null);
                                        }
                                    } else {
                                        if (this.z4 != -1) {
                                            int i84 = this.O2;
                                            this.O2 = i84 + 1;
                                            this.K4 = i84;
                                        }
                                        by8 by8Var3 = this.O;
                                        if (by8Var3 != null) {
                                            by8Var3.l1(this.D2, this.v2);
                                        }
                                    }
                                }
                            }
                        } else {
                            if (this.q1 || (chatFull3 = this.v2) == null || !this.F2.megagroup || (chatParticipants2 = chatFull3.participants) == null || (arrayList = chatParticipants2.participants) == null || arrayList.isEmpty()) {
                                if (!we2.r0(this.F2) && we2.w(3, this.F2) && (chatFull2 = this.v2) != null && chatFull2.participants_hidden) {
                                    int i85 = this.O2;
                                    this.z4 = i85;
                                    this.O2 = i85 + 2;
                                    this.K4 = i85 + 1;
                                }
                                by8 by8Var4 = this.O;
                                if (by8Var4 != null) {
                                    by8Var4.H1();
                                }
                            } else {
                                if (!we2.r0(this.F2) && we2.w(3, this.F2) && this.v2.participants_count < getMessagesController().S2) {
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
                                    by8 by8Var5 = this.O;
                                    if (by8Var5 != null) {
                                        by8Var5.l1(null, null);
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
                                    long j4 = xi7.w1(this.currentAccount).getLong("dialog_join_requested_time_" + this.i1, -1L);
                                    if (j4 <= 0 || System.currentTimeMillis() - j4 >= 120000) {
                                        bx8 bx8Var2 = this.a0;
                                        if (bx8Var2 == null || !bx8Var2.f()) {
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
                                            i = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? bm.m : 0);
                                        } else {
                                            i = 0;
                                        }
                                        if (this.a != null && i3 <= this.O2) {
                                            i2 = this.F0;
                                            if (i2 != 0) {
                                            }
                                            dy8Var = this.a;
                                            if (dy8Var != null) {
                                                dy8Var.setTranslateSelectorPosition(this.P3);
                                            }
                                            bx8Var = this.a0;
                                            if (bx8Var != null) {
                                                bx8Var.o(7, z4);
                                            }
                                            d39Var = this.c0;
                                            if (d39Var != null) {
                                                TLRPC.UserFull userFull15 = this.w2;
                                                if (userFull15 != null) {
                                                    d39Var.setMusicDocument(userFull15.saved_music);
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
                                        dy8Var = this.a;
                                        if (dy8Var != null) {
                                        }
                                        bx8Var = this.a0;
                                        if (bx8Var != null) {
                                        }
                                        d39Var = this.c0;
                                        if (d39Var != null) {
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
                            dy8Var = this.a;
                            if (dy8Var != null) {
                            }
                            bx8Var = this.a0;
                            if (bx8Var != null) {
                            }
                            d39Var = this.c0;
                            if (d39Var != null) {
                            }
                        }
                        this.D0 = 0;
                        dy8Var = this.a;
                        if (dy8Var != null) {
                        }
                        bx8Var = this.a0;
                        if (bx8Var != null) {
                        }
                        d39Var = this.c0;
                        if (d39Var != null) {
                        }
                    }
                }
                TLRPC.ChatFull chatFull11 = this.v2;
                if ((chatFull11 != null && chatFull11.can_view_stars_revenue && (tu0.g(this.currentAccount).c(-this.f1).amount > 0 || !tu0.g(this.currentAccount).k(-this.f1).a[0].isEmpty())) || ((chatFull = this.v2) != null && chatFull.can_view_revenue && tu0.g(this.currentAccount).i(-this.f1) > 0)) {
                    int i94 = this.O2;
                    this.G4 = i94;
                    this.O2 = i94 + 2;
                    this.H4 = i94 + 1;
                }
                if (we2.T(this.F2)) {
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
                dy8Var = this.a;
                if (dy8Var != null) {
                }
                bx8Var = this.a0;
                if (bx8Var != null) {
                }
                d39Var = this.c0;
                if (d39Var != null) {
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
            dy8Var = this.a;
            if (dy8Var != null) {
            }
            bx8Var = this.a0;
            if (bx8Var != null) {
            }
            d39Var = this.c0;
            if (d39Var != null) {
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
        dy8Var = this.a;
        if (dy8Var != null) {
        }
        bx8Var = this.a0;
        if (bx8Var != null) {
        }
        d39Var = this.c0;
        if (d39Var != null) {
        }
    }

    public final float q2(float f) {
        this.X6 = f;
        byte b = this.J1;
        return bh4.A(1.0f, Utilities.l(b == 2 ? 1.0f : (this.T1 >= 1.0f || b == 0) ? this.l2 : 0.0f), this.T != null ? this.T.getVisibilityFactor() * bm.M(3.0f) : 0.0f, f);
    }

    /* JADX WARN: Removed duplicated region for block: B:152:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x044a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean q3(float f, float f2, int i, View view) {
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
                if (this.f1 != 0 && (M0 = getMessagesController().M0(Long.valueOf(this.f1))) != null && (this.g1 != 0 || we2.t0(M0))) {
                    K = we2.K(M0, false);
                    b = gi3.b(K, M0.usernames);
                    if (this.e1 != 0) {
                    }
                }
                return false;
            }
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e1));
            K = bkc.p(X1);
            if (X1 != null && K != null) {
                b = gi3.b(K, X1.usernames);
                if (this.e1 != 0) {
                    TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(this.f1));
                    if (we2.t0(M02)) {
                        StringBuilder sb2 = new StringBuilder("https://");
                        sb2.append(getMessagesController().P2);
                        sb2.append("/");
                        sb2.append(we2.K(M02, false));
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
                    bz8 bz8Var = new bz8(this, getParentActivity(), sb, sb);
                    showDialog(bz8Var);
                    if (b != null && !b.editable) {
                        TL_fragment.TL_getCollectibleInfo tL_getCollectibleInfo = new TL_fragment.TL_getCollectibleInfo();
                        TL_fragment.TL_inputCollectibleUsername tL_inputCollectibleUsername = new TL_fragment.TL_inputCollectibleUsername();
                        tL_inputCollectibleUsername.username = b.username;
                        tL_getCollectibleInfo.collectible = tL_inputCollectibleUsername;
                        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getCollectibleInfo, new ov8(this, b, bz8Var, b2)), getClassGuid());
                        return true;
                    }
                } else if (!Y1(i, view3)) {
                    if (b != null && !b.editable) {
                        TL_fragment.TL_getCollectibleInfo tL_getCollectibleInfo2 = new TL_fragment.TL_getCollectibleInfo();
                        TL_fragment.TL_inputCollectibleUsername tL_inputCollectibleUsername2 = new TL_fragment.TL_inputCollectibleUsername();
                        tL_inputCollectibleUsername2.username = b.username;
                        tL_getCollectibleInfo2.collectible = tL_inputCollectibleUsername2;
                        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getCollectibleInfo2, new qr7(this, b, (byte) 12)), getClassGuid());
                        return true;
                    }
                    try {
                        m41.b0(this).i(kh6.M0(2131743253, null)).j();
                        ((ClipboardManager) org.telegram.messenger.a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", "@" + K));
                        return true;
                    } catch (Exception e) {
                        mf4.g(e, true);
                        return true;
                    }
                }
            }
            return false;
            return true;
        }
        if (i != this.I3) {
            if (i == this.H3 || i == this.U2) {
                if (!Y1(i, view3)) {
                    TLRPC.User X12 = getMessagesController().X1(Long.valueOf(this.e1));
                    if (X12 != null && (str = X12.phone) != null && str.length() != 0 && getParentActivity() != null) {
                        byte b4 = 3;
                        if (i == this.H3 && X12.phone.startsWith("888")) {
                            TL_fragment.TL_inputCollectiblePhone tL_inputCollectiblePhone = new TL_fragment.TL_inputCollectiblePhone();
                            String str5 = X12.phone;
                            tL_inputCollectiblePhone.phone = str5;
                            TL_fragment.TL_getCollectibleInfo tL_getCollectibleInfo3 = new TL_fragment.TL_getCollectibleInfo();
                            tL_getCollectibleInfo3.collectible = tL_inputCollectiblePhone;
                            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getCollectibleInfo3, new ov8(this, str5, X12, b4)), getClassGuid());
                            return true;
                        }
                        wz5 K2 = wz5.K(this, view3);
                        K2.Z(this.a.a1(view3, false));
                        K2.w = false;
                        if (i == this.H3) {
                            TLRPC.UserFull userFull3 = this.w2;
                            if (userFull3 != null && userFull3.phone_calls_available) {
                                K2.b(R.drawable.msg_calls, kh6.M0(2131752574, null), new ex8(this, X12, b3), false);
                                if (this.w2.video_calls_available) {
                                    K2.b(R.drawable.msg_videocall, kh6.M0(2131743196, null), new ex8(this, X12, b2), false);
                                }
                            }
                            if (!this.g5) {
                                K2.b(R.drawable.msg_calls_regular, kh6.M0(2131752608, null), new ex8(this, X12, b4), false);
                            }
                        }
                        K2.b(R.drawable.msg_copy, kh6.M0(2131751725, null), new ex8(this, X12, (byte) 4), false);
                        if (this.g5) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(bm.V2(kh6.M0(2131754235, null)));
                            int indexOf = TextUtils.indexOf((CharSequence) spannableStringBuilder, '*');
                            int lastIndexOf = TextUtils.lastIndexOf(spannableStringBuilder, '*');
                            if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
                                spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                                spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                                int i2 = lastIndexOf - 1;
                                spannableStringBuilder.setSpan(new pgc(bm.o()), indexOf, i2, 33);
                                spannableStringBuilder.setSpan(new rr4(nwb.I6, this.A0), indexOf, i2, 33);
                            }
                            K2.k();
                            byte b5 = 13;
                            K2.p(13, bm.M(200.0f), spannableStringBuilder);
                            if (K2.C() instanceof TextView) {
                                TextView textView = (TextView) K2.C();
                                int i3 = nwb.I5;
                                lxb.R(textView, nwb.Y(nwb.w0(i3, this.A0), 0, 6), null, lxb.M(i3), this.A0);
                                textView.setOnClickListener(new g20(b5));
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
                    if (!Y1(i, view3)) {
                        if (view3 instanceof t1) {
                            t1 t1Var = (t1) view3;
                            if (t1Var.h0 && t1Var.e0 <= 0.0f) {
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
                            boolean s = xi7.s1(this.currentAccount).l4.s();
                            boolean[] zArr = {i == this.X2 || i == this.L3 || i == this.K3};
                            String C0 = dcc.C0();
                            ou ouVar = new ou(this, view3, str6, i, zArr, strArr, C0);
                            if (zArr[0]) {
                                z0f.b(str6, new yx1(this, strArr, zArr, C0, s, ouVar), new p68((Object) ouVar, (byte) 18), false);
                                return true;
                            }
                            ouVar.run();
                            return true;
                        }
                    }
                    return true;
                }
            } else if ((i == this.P3 || i == this.Q3) && getParentActivity() != null && (userFull2 = this.w2) != null) {
                if (i != this.P3) {
                    if (i == this.Q3 && !Y1(i, view3)) {
                        TLRPC.TL_businessLocation tL_businessLocation = this.w2.business_location;
                        if (tL_businessLocation != null) {
                            str2 = tL_businessLocation.address;
                            String str7 = str2;
                            AtomicReference atomicReference = new AtomicReference();
                            c0 c0Var = new c0(R.drawable.popup_fixed_alert, 0, this.A0, getParentActivity());
                            c0Var.U = new Path();
                            c0Var.setFitItems(true);
                            t7.c(false, false, c0Var, R.drawable.msg_copy, kh6.M0(2131751725, null), false, this.A0).setOnClickListener(new dg((org.telegram.ui.ActionBar.e) this, (Object) atomicReference, (Serializable) str7, i, (byte) 6));
                            o8 o8Var = new o8(c0Var, -2, -2);
                            o8Var.e = true;
                            o8Var.c = (short) 220;
                            o8Var.setOutsideTouchable(true);
                            o8Var.setClippingEnabled(true);
                            o8Var.setAnimationStyle(R.style.PopupContextAnimation);
                            o8Var.setFocusable(true);
                            c0Var.measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31));
                            o8Var.setInputMethodMode(2);
                            o8Var.getContentView().setFocusableInTouchMode(true);
                            atomicReference.set(o8Var);
                            f3 = f;
                            f4 = f2;
                            while (view3 != null) {
                                f3 += view3.getX();
                                f4 += view3.getY();
                                view3 = (View) view3.getParent();
                            }
                            if (bm.R1()) {
                                f3 += view2.getX() + view2.getPaddingLeft();
                                f4 += view2.getY() + view2.getPaddingTop();
                            }
                            o8Var.showAtLocation(getFragmentView(), 0, (int) (f3 - (c0Var.getMeasuredWidth() / 2.0f)), (int) f4);
                            o8Var.b();
                            return true;
                        }
                    }
                    return true;
                }
                TL_account.TL_businessWorkHours tL_businessWorkHours = userFull2.business_work_hours;
                if (tL_businessWorkHours != null) {
                    str2 = n18.k0(this.currentAccount, userFull2.user, tL_businessWorkHours);
                    String str72 = str2;
                    AtomicReference atomicReference2 = new AtomicReference();
                    c0 c0Var2 = new c0(R.drawable.popup_fixed_alert, 0, this.A0, getParentActivity());
                    c0Var2.U = new Path();
                    c0Var2.setFitItems(true);
                    t7.c(false, false, c0Var2, R.drawable.msg_copy, kh6.M0(2131751725, null), false, this.A0).setOnClickListener(new dg((org.telegram.ui.ActionBar.e) this, (Object) atomicReference2, (Serializable) str72, i, (byte) 6));
                    o8 o8Var2 = new o8(c0Var2, -2, -2);
                    o8Var2.e = true;
                    o8Var2.c = (short) 220;
                    o8Var2.setOutsideTouchable(true);
                    o8Var2.setClippingEnabled(true);
                    o8Var2.setAnimationStyle(R.style.PopupContextAnimation);
                    o8Var2.setFocusable(true);
                    c0Var2.measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31));
                    o8Var2.setInputMethodMode(2);
                    o8Var2.getContentView().setFocusableInTouchMode(true);
                    atomicReference2.set(o8Var2);
                    f3 = f;
                    f4 = f2;
                    while (view3 != null && view3 != getFragmentView()) {
                        f3 += view3.getX();
                        f4 += view3.getY();
                        view3 = (View) view3.getParent();
                    }
                    if (bm.R1() && (view2 = this.parentLayout.getView()) != null) {
                        f3 += view2.getX() + view2.getPaddingLeft();
                        f4 += view2.getY() + view2.getPaddingTop();
                    }
                    o8Var2.showAtLocation(getFragmentView(), 0, (int) (f3 - (c0Var2.getMeasuredWidth() / 2.0f)), (int) f4);
                    o8Var2.b();
                    return true;
                }
            }
        }
        return false;
    }

    public final void q4(boolean z) {
        int i = z ? 8 : 0;
        this.a.setVisibility(i);
        this.b.setVisibility(z ? 0 : 8);
        this.U0.getSearchContainer().setVisibility(z ? 0 : 8);
        q29 q29Var = this.w0;
        if (q29Var != null) {
            q29Var.setActive(!z);
        }
        this.actionBar.G(z);
        this.Y.setVisibility(i);
        py8 py8Var = this.v0;
        if (py8Var != null) {
            py8Var.setVisibility(i);
        }
        this.f.setVisibility(i);
        this.r.setVisibility(i);
        eua euaVar = this.T0;
        if (euaVar != null) {
            euaVar.setAlpha(1.0f);
            this.T0.setVisibility(i);
        }
        this.U0.setVisibility(i);
        this.f0.setAlpha(1.0f);
        this.Y.setAlpha(1.0f);
        py8 py8Var2 = this.v0;
        if (py8Var2 != null) {
            py8Var2.setAlpha(1.0f);
        }
        q29 q29Var2 = this.w0;
        if (q29Var2 != null) {
            q29Var2.setAlpha(1.0f);
        }
        this.f.setAlpha(1.0f);
        this.r.setAlpha(this.o6 ? 0.0f : 1.0f);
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

    @Override // vl3
    public final boolean r(bm3 bm3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, f8c f8cVar) {
        long j = ((ll7) arrayList.get(0)).a;
        Bundle k = lu2.k("scrollToTopOnResume", true);
        if (gi3.B(j)) {
            k.putInt("enc_id", (int) (4294967295L & j));
        } else if (gi3.D(j)) {
            k.putLong("user_id", j);
        } else if (gi3.y(j)) {
            k.putLong("chat_id", -j);
        }
        if (!getMessagesController().C(k, bm3Var, null, null)) {
            return false;
        }
        dv7 notificationCenter = getNotificationCenter();
        int i3 = dv7.s;
        notificationCenter.n(this, i3);
        getNotificationCenter().k(i3, new Object[0]);
        presentFragment(new kw1(k), true);
        removeSelfFromStack();
        getSendMessagesHelper().q0(ofa.g(getMessagesController().X1(Long.valueOf(this.e1)), j, null, null, null, null, z2, i, i2));
        if (!TextUtils.isEmpty(charSequence)) {
            qfa.Z(k5.a(this.currentAccount), charSequence, j, 0L, z2, i, i2);
        }
        return true;
    }

    public final n63 r2() {
        n63 n63Var = this.K;
        if (n63Var != null) {
            return n63Var;
        }
        Drawable mutate = getParentActivity().getDrawable(R.drawable.msg_premium_liststar).mutate();
        this.E = mutate;
        mutate.setColorFilter(nwb.w0(nwb.oi, this.A0), PorterDuff.Mode.MULTIPLY);
        n63 n63Var2 = new n63(this.E, getParentActivity().getDrawable(R.drawable.msg_premium_prolfilestar).mutate());
        this.K = n63Var2;
        return n63Var2;
    }

    public final void r3() {
        ValueAnimator valueAnimator;
        if (!this.q2 || (valueAnimator = this.k2) == null || !valueAnimator.isRunning()) {
            s3(I1(), org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? bm.m : 0));
        } else {
            this.f2 = this.x6;
            this.h2 = this.y6;
        }
    }

    public final void r4() {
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

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        mt5 mt5Var = this.r0;
        if (mt5Var != null) {
            mt5Var.f = bundle.getString("path");
        }
    }

    public final float s2(int i) {
        View subtitleTextView;
        qua quaVar;
        u02 u02Var = this.m5;
        if (u02Var == null || (u02Var instanceof kw1) || u02Var.q() == null) {
            return 1.0f;
        }
        ca2 q = this.m5.q();
        if (i == 0) {
            subtitleTextView = q.getTitleTextView();
            quaVar = this.f;
        } else {
            subtitleTextView = q.getSubtitleTextView();
            quaVar = this.r;
        }
        float textSize = quaVar.getPaint().getTextSize();
        if (!(subtitleTextView instanceof qua) || textSize <= 0.0f) {
            return 1.0f;
        }
        return ((qua) subtitleTextView).getPaint().getTextSize() / textSize;
    }

    public final void s3(float f, float f2) {
        float max = Math.max(0.0f, Math.min(1.0f, (this.Q1 - n2()) / ((this.a.getMeasuredWidth() - f2) - o2())));
        float O = ((bm.O(8.0f) + (bm.M(42.0f) * ((this.Q1 >= ((float) n2()) || max >= 0.33f) ? bm.U1(2.2857144f, 3.2857144f, Math.min(1.0f, max * 3.0f)) : k10.z(f, 72.0f, 24.0f, 42.0f)))) * f) + ((float) Math.floor(this.actionBar.getTranslationY() + (op9.v(f, 1.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f, this.actionBar.getOccupyStatusBar() ? bm.m : 0) - (bm.p * 21.0f))));
        this.f2 = (bm.M(7.0f) * f) + bm.M(1.3f) + O;
        this.h2 = (((float) Math.floor(bm.p * 11.0f)) * f) + O + bm.M(24.0f);
    }

    public final void s4(boolean z) {
        org.telegram.ui.ActionBar.a aVar;
        if ((this.v0 == null && this.w0 == null) || (aVar = this.actionBar) == null || this.simpleActionBar == null) {
            return;
        }
        float f = aVar.getOccupyStatusBar() ? bm.m : 0.0f;
        int M = bm.M(7.0f);
        float right = this.simpleActionBar.getBackButton().getRight() + M;
        float menuPillLeft = this.simpleActionBar.getMenuPillLeft() - M;
        py8 py8Var = this.v0;
        if (py8Var != null) {
            float y = nq1.y(this.actionBar.getHeight(), f, 2.0f, f);
            boolean z2 = Math.abs(right - py8Var.g0) > 0.1f || Math.abs(menuPillLeft - py8Var.h0) > 0.1f || Math.abs(y - py8Var.i0) > 0.1f;
            py8Var.g0 = right;
            py8Var.h0 = menuPillLeft;
            if (z) {
                py8Var.n0.e(true, menuPillLeft);
            }
            py8Var.i0 = y;
            if (z2) {
                py8Var.invalidate();
            }
        }
        q29 q29Var = this.w0;
        if (q29Var != null) {
            float y2 = nq1.y(this.actionBar.getHeight(), f, 2.0f, f);
            int o2 = o2();
            boolean z3 = Math.abs(right - q29Var.w) > 0.1f || Math.abs(menuPillLeft - q29Var.x) > 0.1f || Math.abs(y2 - q29Var.y) > 0.1f;
            q29Var.w = right;
            q29Var.x = menuPillLeft;
            if (z) {
                q29Var.G.e(true, menuPillLeft);
            }
            q29Var.y = y2;
            q29Var.F = o2 + y2;
            if (z3) {
                q29Var.invalidate();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        mt5 mt5Var = this.r0;
        if (mt5Var == null || (str = mt5Var.f) == null) {
            return;
        }
        bundle.putString("path", str);
    }

    public void setAvatarAnimationProgress(float f) {
        int w0;
        int w02;
        int w03;
        this.l2 = f;
        this.T1 = f;
        N1();
        xta xtaVar = this.simpleActionBar;
        if (xtaVar != null) {
            xtaVar.setAlpha(f);
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.getBackButton().setTranslationX(bm.U1(t2(bm.M(2.0f), 2, this.actionBar.getBackButton()), bm.M(2.0f), f));
        }
        if (this.J1 == 2) {
            this.f0.setProgressToExpand(f);
            bx8 bx8Var = this.a0;
            if (bx8Var != null) {
                bx8Var.setParentExpanded(f);
            }
            A3(f);
            d39 d39Var = this.c0;
            if (d39Var != null) {
                d39Var.setParentExpanded(f);
            }
            t3b t3bVar = this.T;
            if (t3bVar != null) {
                t3bVar.setParentExpanded(f);
            }
            R3();
            k4();
        }
        this.a.setAlpha(f);
        this.a.setTranslationX(bm.M(48.0f) - (bm.M(48.0f) * f));
        if (this.J1 != 2 || (w0 = this.s0) == 0) {
            if (this.e1 == 0) {
                if (we2.S(this.currentAccount, this.f1)) {
                    boolean z = this.F2.megagroup;
                }
            }
            iwb iwbVar = this.A0;
            int[][] iArr = zc0.L;
            w0 = nwb.w0(nwb.a7, iwbVar);
        }
        int i = this.c5;
        if (i == 0) {
            i = nwb.w0(nwb.s8, this.A0);
        }
        this.d1.setBackgroundColor(vo2.f(f, vo2.o(i, 0), w0));
        f1c f1cVar = this.m0;
        int f2 = vo2.f(f, i, w0);
        f1cVar.k = true;
        f1cVar.b.setColor(f2);
        if (this.F6 != null) {
            w02 = -1;
        } else {
            if (this.e1 == 0) {
                if (we2.S(this.currentAccount, this.f1)) {
                    boolean z2 = this.F2.megagroup;
                }
            }
            iwb iwbVar2 = this.A0;
            int[][] iArr2 = zc0.L;
            w02 = nwb.w0(nwb.g8, iwbVar2);
        }
        this.actionBar.L(vo2.f(this.T1, nwb.w0(nwb.v8, this.A0), w02), false);
        int w04 = this.F6 == null ? nwb.w0(nwb.ki, this.A0) : -1;
        int w05 = nwb.w0(nwb.A8, this.A0);
        xt1 xt1Var = this.f;
        if (xt1Var != null && this.J1 != 2) {
            xt1Var.setTextColor(vo2.f(f, w05, w04));
        }
        boolean[] zArr = this.K0;
        if (zArr[0]) {
            w03 = nwb.w0(nwb.qi, this.A0);
        } else {
            if (this.e1 == 0) {
                if (we2.S(this.currentAccount, this.f1)) {
                    boolean z3 = this.F2.megagroup;
                }
            }
            iwb iwbVar3 = this.A0;
            int[][] iArr3 = zc0.L;
            w03 = nwb.w0(nwb.h8, iwbVar3);
        }
        int w06 = nwb.w0(zArr[0] ? nwb.pa : nwb.B8, this.A0);
        oy8 oy8Var = this.r;
        if (oy8Var != null && this.J1 != 2) {
            oy8Var.setTextColor(vo2.f(f, w06, F1(w03, Boolean.valueOf(zArr[0]))));
        }
        this.Q1 = this.S1 * f;
        long j = this.e1;
        if (j == 0) {
            j = this.f1;
        }
        iwb iwbVar4 = this.A0;
        int[][] iArr4 = zc0.L;
        int w07 = nwb.w0(nwb.p8[zc0.d(j)], iwbVar4);
        long j2 = this.e1;
        if (j2 == 0) {
            j2 = this.f1;
        }
        int c = zc0.c(j2);
        if (w07 != c) {
            this.q0.g(vo2.f(f, c, w07));
            this.f0.invalidate();
        }
        int i2 = this.d5;
        if (i2 != 0) {
            setNavigationBarColor(vo2.f(f, i2, getNavigationBarColor()));
        }
        this.d1.invalidate();
        Y2(true);
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        xz8 xz8Var = this.B6;
        if (xz8Var != null) {
            xz8Var.invalidate();
        }
        if (a() > 0) {
            my8 my8Var = this.f0;
            if (my8Var != null) {
                my8Var.setProgressToStoriesInsets(this.T1);
            }
            py8 py8Var = this.v0;
            if (py8Var != null) {
                py8Var.setProgressToStoriesInsets(this.T1);
            }
            q29 q29Var = this.w0;
            if (q29Var != null) {
                q29Var.setProgressToStoriesInsets(this.T1);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setParentLayout(jq5 jq5Var) {
        super.setParentLayout(jq5Var);
        o54 o54Var = this.Y1;
        if (o54Var != null) {
            o54Var.g();
            this.Y1 = null;
        }
        if (jq5Var == null || jq5Var.getParentActivity() == null) {
            return;
        }
        this.Y1 = new o54(jq5Var.getParentActivity().getWindow(), new cx8(this, (byte) 0));
    }

    public final float t2(float f, int i, View view) {
        float left;
        int paddingLeft;
        u02 u02Var = this.m5;
        if (u02Var != null && !(u02Var instanceof kw1) && this.fragmentView != null && (view.getParent() instanceof View)) {
            ca2 q = this.m5.q();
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
                bm3 bm3Var = this.l5;
                View E = (bm3Var == null || bm3Var.getFragmentView() == null) ? this.m5.E() : this.l5.getFragmentView();
                RectF rectF = this.D6;
                if (prc.c(view2, E, rectF)) {
                    float f2 = rectF.left;
                    if (prc.c((View) view.getParent(), this.fragmentView, rectF)) {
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

    public final void t3() {
        dy8 dy8Var = this.a;
        if (dy8Var == null || this.c == null || dy8Var.getChildCount() <= 0 || this.L6) {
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
            this.J6 = i2;
            int top = view.getTop();
            this.K6 = top;
            if (this.J6 == 0 && !this.p2 && top > n2()) {
                this.K6 = n2();
            }
            this.c.g1(i2, view.getTop() - this.a.getPaddingTop());
        }
    }

    public final void t4() {
        try {
            uy8 uy8Var = this.U;
            if (uy8Var != null && (uy8Var.getForeground() instanceof ColorDrawable)) {
                ((ColorDrawable) this.U.getForeground()).setColor(vo2.o(nwb.w0(nwb.d6, this.A0), 100));
            }
            float f = this.n6;
            Drawable drawable = this.E;
            int[] iArr = this.r7;
            if (drawable != null) {
                int T0 = bm.T0(f, 1.0f, nwb.w0(nwb.oi, this.A0), nwb.w0(nwb.Dj, this.A0));
                int i = iArr[6];
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                if (T0 != i) {
                    drawable.setColorFilter(new PorterDuffColorFilter(T0, mode));
                }
                iArr[6] = T0;
            }
            Drawable drawable2 = this.n7;
            if (drawable2 != null) {
                int i2 = i2(nwb.V6);
                int i3 = iArr[3];
                PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
                if (i2 != i3) {
                    drawable2.setColorFilter(new PorterDuffColorFilter(i2, mode2));
                }
                iArr[3] = i2;
            }
            Drawable drawable3 = this.o7;
            if (drawable3 != null) {
                int i22 = i2(nwb.v8);
                int i4 = iArr[4];
                PorterDuff.Mode mode3 = PorterDuff.Mode.MULTIPLY;
                if (i22 != i4) {
                    drawable3.setColorFilter(new PorterDuffColorFilter(i22, mode3));
                }
                iArr[4] = i22;
            }
            Drawable drawable4 = this.p7;
            if (drawable4 != null) {
                int w0 = nwb.w0(nwb.F8, this.A0);
                int i5 = iArr[5];
                PorterDuff.Mode mode4 = PorterDuff.Mode.SRC_IN;
                if (w0 != i5) {
                    drawable4.setColorFilter(new PorterDuffColorFilter(w0, mode4));
                }
                iArr[5] = w0;
            }
            wo2 wo2Var = this.q7;
            if (wo2Var != null) {
                wo2Var.y = nwb.w0(nwb.lk, this.A0);
                if (this.a != null) {
                    for (int i6 = 0; i6 < this.a.getChildCount(); i6++) {
                        View childAt = this.a.getChildAt(i6);
                        if (childAt != null) {
                            childAt.invalidate();
                        }
                    }
                }
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // vl3
    public final boolean u(bm3 bm3Var) {
        return false;
    }

    public final float u2() {
        if (this.T == null) {
            return 0.0f;
        }
        return this.T.getVisibilityFactor() * bm.M(22.0f);
    }

    public final void u3(boolean z) {
        int i = this.N4;
        if (i >= 0) {
            if (!z) {
                this.c.g1(i, -this.a.getPaddingTop());
                return;
            }
            ta6 ta6Var = new ta6(getParentActivity(), 2, 0.6f);
            ta6Var.a = this.N4;
            ta6Var.p = -this.a.getPaddingTop();
            this.c.v0(ta6Var);
        }
    }

    public final void u4() {
        TLRPC.UserFull userFull;
        if (this.Y0 == null) {
            return;
        }
        bm.W3(this.Y0, this.E2 == null && (((userFull = this.w2) != null && userFull.ttl_period > 0) || (this.v2 != null && we2.y(13, this.F2) && this.v2.ttl_period > 0)), 0.8f, true, this.r5);
    }

    @Override // ypa
    public final boolean v() {
        return this.A6;
    }

    public final int v2() {
        if (this.q1) {
            return 0;
        }
        if (this.f1 == 0 || !we2.c0(getMessagesController().M0(Long.valueOf(this.f1)))) {
            return bm.M(50.0f);
        }
        return bm.M(X2() ? 24.0f : 38.0f);
    }

    public final ValueAnimator v3(final boolean z) {
        if (z) {
            bm.Y2(getParentActivity(), this.classGuid);
            bm.j3(getParentActivity(), this.classGuid);
        }
        ValueAnimator valueAnimator = this.W1;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.W1.cancel();
        }
        q29 q29Var = this.w0;
        if (q29Var != null) {
            q29Var.setActive(!z);
        }
        byte b = 0;
        final ValueAnimator ofFloat = ValueAnimator.ofFloat(this.V1, z ? 0.0f : 1.0f);
        final float f = this.Q1;
        this.b.setTranslationY(f);
        this.b.setVisibility(0);
        this.U0.setVisibility(0);
        this.a.setVisibility(0);
        Y2(true);
        this.Y.setVisibility(0);
        this.f.setVisibility(0);
        this.r.setVisibility(0);
        this.actionBar.G(this.V1 > 0.5f);
        int i = this.V1 > 0.5f ? 0 : 8;
        eua euaVar = this.T0;
        if (euaVar != null) {
            euaVar.setVisibility(i);
        }
        this.U0.setVisibility(i);
        this.U0.getSearchContainer().setVisibility(this.V1 <= 0.5f ? 0 : 8);
        this.b.setEmptyView(this.P);
        this.Y.setClickable(false);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: zx8
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                RectF rectF = ProfileActivity.s7;
                ProfileActivity.this.S2(ofFloat, f, z);
            }
        });
        ofFloat.addListener(new dz8(this, z, b));
        if (!z) {
            this.Y4 = true;
            t3();
            bm.X2(getParentActivity(), this.classGuid);
            this.P.setPreventMoving(true);
        }
        ofFloat.setDuration(220L);
        ofFloat.setInterpolator(t63.f);
        this.W1 = ofFloat;
        return ofFloat;
    }

    public final void v4(boolean z) {
        boolean z2;
        TLRPC.ChatFull chatFull;
        float I1 = I1();
        this.u6 = I1 > 0.2f && !this.X1 && (this.r0 == null || this.P2 == -1);
        O1();
        la9 la9Var = this.s;
        if (la9Var == null || la9Var.getVisibility() == 8) {
            z2 = false;
        } else {
            this.s.setTranslationY((((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? bm.m : 0)) + this.Q1) + this.U1) - bm.M(29.5f));
            z2 = I1 > 0.2f && !this.X1 && !this.s1 && (this.r0 == null || this.P2 == -1);
            if (z2 && this.f1 != 0) {
                z2 = (!we2.T(this.F2) || this.F2.megagroup || (chatFull = this.v2) == null || chatFull.linked_chat_id == 0 || (this.E3 == -1 && this.F3 == -1)) ? false : true;
            }
            if (!this.G1) {
                if (z2 != (this.s.getTag() == null)) {
                    la9 la9Var2 = this.s;
                    if (z2) {
                        la9Var2.setTag(null);
                    } else {
                        la9Var2.setTag(0);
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
                            this.w.playTogether(ObjectAnimator.ofFloat(this.s, (Property<la9, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.s, (Property<la9, Float>) View.SCALE_Y, 1.0f), ObjectAnimator.ofFloat(this.s, (Property<la9, Float>) View.ALPHA, 1.0f));
                        } else {
                            animatorSet2.setInterpolator(new AccelerateInterpolator());
                            this.w.playTogether(ObjectAnimator.ofFloat(this.s, (Property<la9, Float>) View.SCALE_X, 0.2f), ObjectAnimator.ofFloat(this.s, (Property<la9, Float>) View.SCALE_Y, 0.2f), ObjectAnimator.ofFloat(this.s, (Property<la9, Float>) View.ALPHA, 0.0f));
                        }
                        this.w.setDuration(150L);
                        this.w.addListener(new ry8(this, b));
                        this.w.start();
                    } else {
                        this.s.setScaleX(z2 ? 1.0f : 0.2f);
                        this.s.setScaleY(z2 ? 1.0f : 0.2f);
                        this.s.setAlpha(z2 ? 1.0f : 0.0f);
                    }
                }
            }
        }
        py8 py8Var = this.v0;
        if (py8Var != null) {
            float measuredWidth = this.Z.getMeasuredWidth() - bm.M(40.0f);
            int i = this.actionBar.getOccupyStatusBar() ? bm.m : 0;
            py8Var.j0 = measuredWidth;
            py8Var.l0 = z2;
            py8Var.k0 = (org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + i;
            py8Var.invalidate();
        }
        q29 q29Var = this.w0;
        if (q29Var != null) {
            q29Var.setExpandCoords(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? bm.m : 0) + this.Q1 + this.U1);
        }
    }

    @Override // bp6
    public final void w() {
        this.a.C0(0);
    }

    public final n63 w2() {
        n63 n63Var = this.J;
        if (n63Var != null) {
            return n63Var;
        }
        this.y = nwb.Q1.getConstantState().newDrawable().mutate();
        this.I = nwb.R1.getConstantState().newDrawable().mutate();
        ni7 ni7Var = this.F6;
        if (ni7Var != null) {
            boolean o = ni7Var.o(nwb.I.o());
            ni7 ni7Var2 = this.F6;
            int a = nwb.a(0.1f, nwb.I.o() ? -0.1f : -0.08f, o ? ni7Var2.k() : ni7Var2.i());
            Drawable drawable = this.y;
            int T0 = bm.T0(this.n6, 1.0f, a, nwb.w0(nwb.Dj, this.A0));
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            drawable.setColorFilter(T0, mode);
            this.I.setColorFilter(bm.T0(this.n6, 1.0f, -1, nwb.w0(nwb.d6, this.A0)), mode);
        }
        n63 n63Var2 = new n63(new zo2(this.y, this.I), getParentActivity().getDrawable(R.drawable.verified_profile));
        this.J = n63Var2;
        return n63Var2;
    }

    public final void w4() {
        goa goaVar;
        gpa gpaVar;
        ic6 ic6Var;
        int w0;
        this.G6.clear();
        r09 r09Var = this.d1;
        if (r09Var != null) {
            r09Var.a(this.F6, true);
        }
        oy8 oy8Var = this.r;
        if (oy8Var != null) {
            this.r.setTextColor(vo2.f(this.l2, F1(oy8Var.getTag() instanceof Integer ? nwb.w0(((Integer) this.r.getTag()).intValue(), this.A0) : nwb.w0(nwb.B8, this.A0), Boolean.valueOf(this.K0[0])), -1275068417));
        }
        p09 p09Var = this.Y6;
        if (p09Var != null) {
            p09Var.a(vo2.f(this.l2, nwb.r1(0.5f, nwb.a(0.18f, -0.1f, this.c1)), 603979775));
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.L(vo2.f(this.n6, this.F6 != null ? -1 : nwb.w0(nwb.v8, this.A0), nwb.w0(nwb.y8, this.A0)), false);
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            ni7 ni7Var = this.F6;
            aVar2.K(vo2.f(this.n6, ni7Var != null ? 1090519039 : ni7Var != null ? 553648127 : nwb.w0(nwb.f8, this.A0), nwb.w0(nwb.z8, this.A0)), false);
        }
        if (this.y != null) {
            ni7 ni7Var2 = this.F6;
            if (ni7Var2 != null) {
                int g = ni7Var2.g();
                boolean o = this.F6.o(nwb.I.o());
                ni7 ni7Var3 = this.F6;
                w0 = nwb.a(0.1f, nwb.I.o() ? -0.1f : -0.08f, vo2.f(0.4f, g, o ? ni7Var3.k() : ni7Var3.i()));
            } else {
                w0 = nwb.w0(nwb.oi, this.A0);
            }
            this.y.setColorFilter(bm.T0(this.n6, 1.0f, w0, nwb.w0(nwb.Dj, this.A0)), PorterDuff.Mode.MULTIPLY);
        }
        if (this.I != null) {
            this.I.setColorFilter(bm.T0(this.n6, 1.0f, this.F6 != null ? -1 : nwb.w0(nwb.pi, this.A0), nwb.w0(nwb.d6, this.A0)), PorterDuff.Mode.MULTIPLY);
        }
        xt1 xt1Var = this.f;
        if (xt1Var != null) {
            xt1Var.setTextColor(vo2.f(this.l2, vo2.f(this.n6, this.F6 != null ? -1 : nwb.w0(nwb.ki, this.A0), nwb.w0(nwb.Dj, this.A0)), -1));
        }
        i80 i80Var = this.a1;
        if (i80Var != null && (ic6Var = (ic6) i80Var.e) != null) {
            ic6Var.invalidate();
        }
        Drawable drawable = this.x;
        if (drawable != null) {
            drawable.setColorFilter(this.F6 == null ? vo2.f(this.T1, nwb.w0(nwb.gd, this.A0), -1) : -1, PorterDuff.Mode.MULTIPLY);
        }
        d39 d39Var = this.c0;
        if (d39Var != null) {
            d39Var.setColor(this.F6);
        }
        bm.e0(this.a, new hx8(this, (byte) 2));
        by8 by8Var = this.O;
        if (by8Var != null && (gpaVar = by8Var.L0) != null) {
            gpaVar.updateColors();
        }
        by8 by8Var2 = this.O;
        if (by8Var2 != null && (goaVar = by8Var2.b0) != null) {
            goaVar.p();
        }
        x4();
        W3();
        py8 py8Var = this.v0;
        if (py8Var != null) {
            py8Var.f(true, true);
        }
        q29 q29Var = this.w0;
        if (q29Var != null) {
            q29Var.c();
        }
    }

    public final boolean x2() {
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

    public final void x3() {
        bx8 bx8Var = this.a0;
        if (bx8Var != null) {
            if (this.s1) {
                bx8Var.F = (byte) 6;
                return;
            }
            if (this.q1) {
                bx8Var.F = (byte) 5;
                return;
            }
            if (this.s2) {
                bx8Var.F = (byte) 2;
                return;
            }
            if (this.e1 != 0) {
                bx8Var.F = (byte) 0;
                return;
            }
            if (this.f1 != 0) {
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.f1));
                if (!we2.T(M0)) {
                    this.a0.F = (byte) 3;
                    return;
                }
                boolean n0 = we2.n0(M0);
                bx8 bx8Var2 = this.a0;
                if (n0) {
                    bx8Var2.F = (byte) 3;
                } else if (we2.c0(M0)) {
                    bx8Var2.F = (byte) 4;
                } else {
                    bx8Var2.F = (byte) 1;
                }
            }
        }
    }

    public final void x4() {
        if (this.s != null) {
            try {
                int w0 = nwb.w0(nwb.mi, this.A0);
                int w02 = nwb.w0(nwb.ni, this.A0);
                int w03 = nwb.w0(nwb.li, this.A0);
                if (this.F6 != null && nwb.e1(w0)) {
                    w0 = nwb.a(0.05f, -0.04f, this.F6.c(false));
                    ni7 ni7Var = this.F6;
                    if (ni7Var != null) {
                        int d = ni7Var.d(nwb.I.o());
                        w02 = nwb.C(nwb.I.o(), nwb.w0(nwb.v6, this.A0), d, w02, d);
                    }
                    w03 = -1;
                }
                la9 la9Var = this.O6;
                la9 la9Var2 = this.s;
                int[] iArr = this.P6;
                if (la9Var == la9Var2 && iArr[0] == w0 && iArr[1] == w02 && iArr[2] == w03) {
                    return;
                }
                this.O6 = la9Var2;
                iArr[0] = w0;
                iArr[1] = w02;
                iArr[2] = w03;
                Drawable mutate = this.fragmentView.getContext().getResources().getDrawable(R.drawable.floating_shadow_profile).mutate();
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                mutate.setColorFilter(new PorterDuffColorFilter(-16777216, mode));
                zo2 zo2Var = new zo2(mutate, nwb.h0(bm.M(56.0f), w0, w02), 0, 0);
                int M = bm.M(56.0f);
                int M2 = bm.M(56.0f);
                zo2Var.e = M;
                zo2Var.f = M2;
                this.s.setBackground(zo2Var);
                this.s.setColorFilter(new PorterDuffColorFilter(w03, mode));
            } catch (Exception unused) {
            }
        }
    }

    @Override // lt5
    public final boolean y() {
        return false;
    }

    public final void y2() {
        Point point = new Point();
        getParentActivity().getWindowManager().getDefaultDisplay().getSize(point);
        this.o2 = point.x > point.y;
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
    public final void y3(float f) {
        int w0;
        boolean z;
        p09 p09Var;
        int i;
        int f2;
        q29 q29Var;
        r09 r09Var;
        if (this.actionBar != null) {
            this.glassEngine.g();
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? bm.m : 0);
            this.m2 = f;
            float V1 = bm.V1(f, this.n2);
            this.l2 = V1;
            N1();
            this.Y.setScaleX(this.c2);
            this.Y.setScaleY(this.c2);
            this.Y.setTranslationY(bm.U1((float) Math.ceil(this.b2), 0.0f, V1));
            this.f0.setRoundRadiusForExpand((int) bm.U1(v2(), 0.0f, V1));
            my8 my8Var = this.f0;
            float f3 = this.c2;
            boolean z2 = this.q2;
            my8Var.I = V1;
            my8Var.J = f3;
            my8Var.H = z2;
            py8 py8Var = this.v0;
            if (py8Var != null) {
                py8Var.setExpandProgress(V1);
            }
            q29 q29Var2 = this.w0;
            if (q29Var2 != null) {
                q29Var2.setExpandProgress(V1);
            }
            t3b t3bVar = this.T;
            if (t3bVar != null) {
                t3bVar.setParentExpanded(V1);
            }
            bx8 bx8Var = this.a0;
            if (bx8Var != null) {
                bx8Var.setParentExpanded(V1);
            }
            A3(V1);
            d39 d39Var = this.c0;
            if (d39Var != null) {
                d39Var.setParentExpanded(V1);
            }
            eua euaVar = this.U0;
            if (euaVar != null) {
                float f4 = 1.0f - V1;
                euaVar.setAlpha(f4);
                this.U0.setScaleY(f4);
                this.U0.setVisibility(0);
                eua euaVar2 = this.U0;
                euaVar2.setClickable(euaVar2.getAlpha() > 0.5f);
            }
            float I1 = I1();
            if (I1 >= 1.0f) {
                this.f0.setAlpha(1.0f);
            }
            if (!this.q2) {
                s3(I1, currentActionBarHeight);
            } else if (this.Q1 >= o2() && this.i2 < 0.33f) {
                r3();
            }
            v1a v1aVar = this.L;
            if (v1aVar != null) {
                v1aVar.b(vo2.f(V1, nwb.w0(nwb.h8, this.A0), -1275068417));
            }
            Drawable drawable = this.x;
            if (drawable != null) {
                drawable.setColorFilter(this.F6 != null ? -1 : vo2.f(V1, nwb.w0(nwb.gd, this.A0), -1), PorterDuff.Mode.MULTIPLY);
            }
            n63 n63Var = this.J;
            if (n63Var != null) {
                n63Var.a(V1);
            }
            n63 n63Var2 = this.K;
            if (n63Var2 != null) {
                n63Var2.a(V1);
            }
            X3(V1);
            float f5 = this.e2;
            float f6 = this.g2;
            float O = bm.O(8.0f);
            float O2 = bm.O(this.q2 ? 8.0f : -24.0f);
            float O3 = bm.O(18.0f) - ((FrameLayout.LayoutParams) this.f.getLayoutParams()).leftMargin;
            float f7 = currentActionBarHeight;
            float d2 = (((this.Q1 + f7) - d2()) - bm.O(30.0f)) - this.f.getBottom();
            float y = nq1.y(O3, f5, 2.0f, O + f5);
            float f8 = this.f2;
            float f9 = 1.0f - V1;
            float f10 = f9 * f9;
            float f11 = f9 * 2.0f * V1;
            float f12 = (y * f11) + (f5 * f10);
            float f13 = V1 * V1;
            float f14 = (O3 * f13) + f12;
            float y2 = (d2 * f13) + (nq1.y(d2, f8, 2.0f, O2 + f8) * f11) + (f8 * f10);
            float O4 = bm.O(16.0f) - ((FrameLayout.LayoutParams) this.r.getLayoutParams()).leftMargin;
            float d22 = (((this.Q1 + f7) - d2()) - bm.O(10.0f)) - this.r.getBottom();
            float y3 = nq1.y(O4, f6, 2.0f, O + f6);
            float f15 = this.h2;
            float f16 = (O4 * f13) + (y3 * f11) + (f6 * f10);
            float y4 = (f13 * d22) + (f11 * nq1.y(d22, f15, 2.0f, O2 + f15)) + (f10 * f15);
            float floor = ((float) Math.floor(this.actionBar.getTranslationY() + (((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + (this.actionBar.getOccupyStatusBar() ? bm.m : 0)) - (bm.p * 21.0f)))) + bm.M(1.3f);
            float O5 = bm.O(22.7f) + floor;
            this.f.setTranslationX(f14);
            this.f.setTranslationY(Math.max(floor, y2));
            this.r.setTranslationX(p2(f16, Math.min(1.0f, I1) * this.V6));
            this.r.setTranslationY(q2(Math.max(O5, y4)));
            R3();
            k4();
            Object tag = this.r.getTag();
            if (tag instanceof Integer) {
                Integer num = (Integer) tag;
                w0 = nwb.w0(num.intValue(), this.A0);
                if (num.intValue() == nwb.qi) {
                    z = true;
                    this.r.setTextColor(vo2.f(V1, F1(w0, Boolean.valueOf(z)), -1275068417));
                    if (this.Q1 > o2()) {
                        this.f.setPivotY(bm.X1(V1, 0, r4.getMeasuredHeight()));
                        float f17 = (0.12f * I1) + 1.0f;
                        this.f.setScaleX(bm.U1(f17, 1.38f, V1));
                        this.f.setScaleY(bm.U1(f17, 1.38f, V1));
                    }
                    Z2(0, Math.min(1.0f, I1), true);
                    p09Var = this.Y6;
                    if (p09Var != null) {
                        p09Var.a(vo2.f(this.l2, nwb.r1(0.5f, nwb.a(0.18f, -0.1f, this.c1)), 603979775));
                    }
                    xt1 xt1Var = this.f;
                    if (this.F6 == null) {
                        f2 = -1;
                        i = -1;
                    } else {
                        i = -1;
                        f2 = vo2.f(this.l2, nwb.w0(nwb.ki, this.A0), -1);
                    }
                    xt1Var.setTextColor(f2);
                    this.actionBar.L(this.F6 == null ? i : vo2.f(V1, nwb.w0(nwb.v8, this.A0), i), false);
                    this.actionBar.setMenuOffsetSuppressed(true);
                    this.f0.setForegroundAlpha(V1);
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Y.getLayoutParams();
                    layoutParams.width = (int) bm.U1(bm.O(100.0f), this.a.getMeasuredWidth() / this.c2, V1);
                    layoutParams.height = (int) bm.U1(bm.O(100.0f), (this.Q1 + f7) / this.c2, V1);
                    c2();
                    this.Y.requestLayout();
                    q29Var = this.w0;
                    if (q29Var != null) {
                        q29Var.setExpandProgress(V1);
                    }
                    U3();
                    r09Var = this.d1;
                    if (r09Var == null && r09Var.L) {
                        r09Var.invalidate();
                        return;
                    }
                }
            } else {
                w0 = nwb.w0(nwb.B8, this.A0);
            }
            z = false;
            this.r.setTextColor(vo2.f(V1, F1(w0, Boolean.valueOf(z)), -1275068417));
            if (this.Q1 > o2()) {
            }
            Z2(0, Math.min(1.0f, I1), true);
            p09Var = this.Y6;
            if (p09Var != null) {
            }
            xt1 xt1Var2 = this.f;
            if (this.F6 == null) {
            }
            xt1Var2.setTextColor(f2);
            this.actionBar.L(this.F6 == null ? i : vo2.f(V1, nwb.w0(nwb.v8, this.A0), i), false);
            this.actionBar.setMenuOffsetSuppressed(true);
            this.f0.setForegroundAlpha(V1);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.Y.getLayoutParams();
            layoutParams2.width = (int) bm.U1(bm.O(100.0f), this.a.getMeasuredWidth() / this.c2, V1);
            layoutParams2.height = (int) bm.U1(bm.O(100.0f), (this.Q1 + f7) / this.c2, V1);
            c2();
            this.Y.requestLayout();
            q29Var = this.w0;
            if (q29Var != null) {
            }
            U3();
            r09Var = this.d1;
            if (r09Var == null) {
            }
        }
    }

    @Override // bp6
    public final void H() {
    }

    @Override // lt5
    public final void U() {
    }

    public ProfileActivity(Bundle bundle) {
        this(bundle, null);
    }
}

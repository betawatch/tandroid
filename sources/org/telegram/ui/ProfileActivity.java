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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public class ProfileActivity extends org.telegram.ui.ActionBar.e implements kv7, hm3, gsa, fu5, ara, vp6 {
    public static final RectF s7 = new RectF();
    public static final int t7 = bm.M(16.0f);
    public rxb A0;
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
    public p09 B6;
    public qt5 C0;
    public ro6 C1;
    public int C2;
    public int C3;
    public int C4;
    public o61[] C5;
    public float C6;
    public int D0;
    public boolean D1;
    public ArrayList D2;
    public int D3;
    public int D4;
    public v71 D5;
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
    public o61 F5;
    public xi7 F6;
    public om G;
    public boolean G0;
    public boolean G1;
    public TL_bots.BotInfo G2;
    public int G3;
    public int G4;
    public final k19 G5;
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
    public z63 J;
    public boolean J0;
    public byte J1;
    public TLRPC.FileLocation J2;
    public int J3;
    public int J4;
    public float J5;
    public int J6;
    public z63 K;
    public final boolean[] K0;
    public boolean K1;
    public TLRPC.FileLocation K2;
    public int K3;
    public int K4;
    public float K5;
    public int K6;
    public s2a L;
    public boolean L0;
    public boolean L1;
    public qt5 L2;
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
    public x09 N;
    public boolean N0;
    public boolean N1;
    public pub N2;
    public int N3;
    public int N4;
    public final Paint N5;
    public boolean N6;
    public sy8 O;
    public boolean O0;
    public boolean O1;
    public int O2;
    public int O3;
    public int O4;
    public final f09 O5;
    public db9 O6;
    public tcb P;
    public ImageView P0;
    public boolean P1;
    public int P2;
    public int P3;
    public int P4;
    public boolean P5;
    public final int[] P6;
    public boolean Q;
    public fva Q0;
    public float Q1;
    public int Q2;
    public int Q3;
    public int Q4;
    public final kz8 Q5;
    public float Q6;
    public fsa R;
    public fva R0;
    public float R1;
    public int R2;
    public int R3;
    public boolean R4;
    public final g55 R5;
    public CharSequence R6;
    public boolean S;
    public fva S0;
    public float S1;
    public int S2;
    public int S3;
    public boolean S4;
    public p45 S5;
    public CharSequence S6;
    public b5b T;
    public fva T0;
    public float T1;
    public int T2;
    public int T3;
    public int T4;
    public p45 T5;
    public boolean T6;
    public lz8 U;
    public fva U0;
    public int U1;
    public int U2;
    public int U3;
    public final ArrayList U4;
    public float U5;
    public float U6;
    public ab9 V;
    public c8 V0;
    public float V1;
    public int V2;
    public int V3;
    public final ArrayList V4;
    public View V5;
    public float V6;
    public ab9 W;
    public c8 W0;
    public ValueAnimator W1;
    public int W2;
    public int W3;
    public byte W4;
    public int W5;
    public float W6;
    public sm5 X;
    public c8 X0;
    public boolean X1;
    public int X2;
    public int X3;
    public boolean X4;
    public int X5;
    public float X6;
    public q86 Y;
    public ImageView Y0;
    public a64 Y1;
    public int Y2;
    public int Y3;
    public boolean Y4;
    public int Y5;
    public h19 Y6;
    public j7a Z;
    public c8 Z0;
    public final HashMap Z1;
    public int Z2;
    public int Z3;
    public jz8 Z4;
    public int Z5;
    public p19 Z6;
    public uy8 a;
    public sx8 a0;
    public j80 a1;
    public float a2;
    public int a3;
    public int a4;
    public View a5;
    public xm0 a6;
    public sm5 a7;
    public ag9 b;
    public dj7 b0;
    public float b1;
    public float b2;
    public int b3;
    public int b4;
    public float b5;
    public final hx8 b6;
    public int b7;
    private int botPermissionBiometry;
    private int botPermissionEmojiStatus;
    private int botPermissionLocation;
    public wy8 c;
    public v39 c0;
    public int c1;
    public float c2;
    public int c3;
    public int c4;
    public int c5;
    public final mz8 c6;
    public Boolean c7;
    public v09 d;
    public l19 d0;
    public j19 d1;
    public float d2;
    public int d3;
    public int d4;
    public int d5;
    public xm0 d6;
    public TLRPC.TL_emojiStatusCollectible d7;
    public g19 e;
    public yn e0;
    public long e1;
    public float e2;
    public int e3;
    public int e4;
    public int e5;
    public e09[] e6;
    public int e7;
    public ut1 f;
    public dz8 f0;
    public long f1;
    public float f2;
    public int f3;
    public int f4;
    public long f5;
    public s19 f6;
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
    public di5 h0;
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
    public final on0 j6;
    public final f55 j7;
    public ImageView k0;
    public boolean k1;
    public ValueAnimator k2;
    public int k3;
    public int k4;
    public String k5;
    public oz8 k6;
    public final tm0 k7;
    public ImageView l0;
    public boolean l1;
    public float l2;
    public int l3;
    public int l4;
    public nm3 l5;
    public AnimatorSet l6;
    public nh0 l7;
    public r2c m0;
    public long m1;
    public float m2;
    public int m3;
    public int m4;
    public r02 m5;
    public AnimatorSet m6;
    public final Paint m7;
    public String n;
    public y19 n0;
    public boolean n1;
    public final float[] n2;
    public int n3;
    public int n4;
    public final HashSet n5;
    public float n6;
    public Drawable n7;
    public ez8 o0;
    public boolean o1;
    public boolean o2;
    public int o3;
    public int o4;
    public n09 o5;
    public boolean o6;
    public Drawable o7;
    public y09 p0;
    public boolean p1;
    public boolean p2;
    public int p3;
    public int p4;
    public final hz8 p5;
    public final hz8 p6;
    public Drawable p7;
    public ad0 q0;
    public boolean q1;
    public boolean q2;
    public int q3;
    public int q4;
    public final qz8 q5;
    public View q6;
    public ip2 q7;
    public fz8 r;
    public gu5 r0;
    public boolean r1;
    public final Paint r2;
    public int r3;
    public int r4;
    public boolean r5;
    public int r6;
    public final int[] r7;
    public db9 s;
    public int s0;
    public boolean s1;
    public boolean s2;
    public int s3;
    public int s4;
    public c09 s5;
    public int s6;
    public r2c t0;
    public boolean t1;
    public cs0 t2;
    public int t3;
    public int t4;
    public float t5;
    public CharSequence t6;
    public m39 u0;
    public int u1;
    public dq0 u2;
    public int u3;
    public int u4;
    public float u5;
    public boolean u6;
    public gz8 v0;
    public boolean v1;
    public TLRPC.ChatFull v2;
    public int v3;
    public int v4;
    public boolean v5;
    public final iz8 v6;
    public AnimatorSet w;
    public i39 w0;
    public boolean w1;
    public TLRPC.UserFull w2;
    public int w3;
    public int w4;
    public boolean w5;
    public float[] w6;
    public Drawable x;
    public View x0;
    public boolean x1;
    public v19 x2;
    public int x3;
    public int x4;
    public ImageReceiver x5;
    public float x6;
    public Drawable y;
    public final bz8 y0;
    public int y1;
    public boolean y2;
    public int y3;
    public int y4;
    public FrameLayout y5;
    public float y6;
    public final Paint z0;
    public boolean z1;
    public m19 z2;
    public int z3;
    public int z4;
    public FrameLayout[] z5;
    public final float[] z6;

    public ProfileActivity(Bundle bundle, fsa fsaVar) {
        super(bundle);
        this.h = null;
        this.n = null;
        this.x0 = null;
        this.y0 = new bz8(this, (byte) 0);
        this.z0 = new Paint(1);
        this.K0 = new boolean[1];
        this.b1 = 1.0f;
        this.C1 = new ro6();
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
        this.p5 = new hz8(this, (byte) 0);
        this.q5 = new qz8(this);
        this.G5 = new k19();
        this.H5 = doa.n;
        this.N5 = new Paint();
        this.O5 = new f09(this);
        this.Q5 = new kz8(this);
        this.R5 = new g55();
        this.b6 = new hx8((Object) this, (byte) 1);
        this.c6 = new mz8(this);
        this.i6 = 1.0f;
        this.j6 = new on0(0, new tx8(this, (byte) 8), f73.h, 380L, true);
        this.p6 = new hz8(this, (byte) 1);
        this.v6 = new iz8(this, (byte) 2);
        this.w6 = null;
        this.z6 = new float[2];
        this.D6 = new RectF();
        this.G6 = new SparseIntArray();
        this.I6 = null;
        this.J6 = -1;
        this.P6 = new int[3];
        this.Q6 = -1.0f;
        f55 f55Var = new f55();
        this.j7 = f55Var;
        tm0 tm0Var = new tm0(f55Var, f55Var, f55Var);
        this.k7 = tm0Var;
        this.m7 = new Paint();
        this.r7 = new int[7];
        this.R = fsaVar;
        tm0Var.g = new nh9(0, false);
    }

    public static void A2(View view) {
        if (view instanceof RecyclerView) {
            view.invalidate();
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                A2(viewGroup.getChildAt(i));
            }
        }
    }

    public static void A3(FrameLayout frameLayout, float f) {
        frameLayout.animate().cancel();
        frameLayout.setTranslationY(t7 * f);
        frameLayout.setAlpha(1.0f - f);
        frameLayout.setVisibility(f < 1.0f ? 0 : 4);
    }

    public static void F3(int i, View view) {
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

    public static void G3(fva fvaVar, boolean z, boolean z2) {
        if (zs8.B(fvaVar)) {
            fvaVar.Y(z, z2);
        } else if (fvaVar != null) {
            fvaVar.setVisibility(z ? 0 : 8);
        }
    }

    public static void L1(View view, Canvas canvas, RectF rectF, ViewGroup viewGroup) {
        if (view == null || view.getVisibility() != 0 || view.getAlpha() <= 0.0f) {
            return;
        }
        RectF rectF2 = s7;
        if (ysc.c(view, viewGroup, rectF2) && RectF.intersects(rectF2, rectF)) {
            em0.b(new jc0(view, (byte) 8), canvas, rectF, view, viewGroup, (int) (view.getAlpha() * 255.0f));
        }
    }

    public static SpannableStringBuilder V1(String str, int i, rxb rxbVar) {
        int u0 = vxb.u0(i, rxbVar);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        xz8 xz8Var = new xz8(9);
        xz8Var.w = str;
        if (xz8Var.c != null) {
            xz8Var.c = null;
            xz8Var.a();
        }
        xz8Var.f = u0;
        xz8Var.n = false;
        spannableStringBuilder.setSpan(xz8Var, 0, spannableStringBuilder.length(), 0);
        ij4[] ij4VarArr = (ij4[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ij4.class);
        if (ij4VarArr != null) {
            for (ij4 ij4Var : ij4VarArr) {
                ij4Var.getClass();
                ij4Var.f = vxb.u0(i, rxbVar);
                ij4Var.r = i;
                ij4Var.s = rxbVar;
                ij4Var.n = true;
            }
        }
        return spannableStringBuilder;
    }

    public static void X2(String str, StringBuilder sb) {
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

    public static ProfileActivity b3(long j) {
        Bundle bundle = new Bundle();
        if (j >= 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        return new ProfileActivity(bundle, null);
    }

    public static void x3(Activity activity, boolean z) {
        if (activity == null) {
            return;
        }
        de deVar = new de(3, null, activity);
        deVar.j0 = false;
        deVar.show();
        Utilities.e.b(new ey6((Object) deVar, z, (Object) activity, (byte) 16));
    }

    @Override // vp6
    public final k55 B() {
        return getBaseSimpleGlass().f();
    }

    public final boolean B2() {
        if (this.F2 != null) {
            return getMessagesController().m2(this.F2);
        }
        ij7 messagesController = getMessagesController();
        TLRPC.UserFull userFull = this.w2;
        messagesController.getClass();
        return ij7.Q2(userFull);
    }

    public final void B3(float f) {
        this.g6 = f;
        s19 s19Var = this.f6;
        if (s19Var != null) {
            s19Var.c(f);
        }
        h4();
    }

    public final boolean C2(aa2 aa2Var) {
        r02 r02Var = this.m5;
        if (((r02Var instanceof gw1) && !((gw1) r02Var).x4) || !(aa2Var.getSubtitleTextView() instanceof sva)) {
            return false;
        }
        return !TextUtils.equals(((sva) aa2Var.getSubtitleTextView()).getText() != null ? r3.toString() : null, this.r.getText() != null ? this.r.getText().toString() : null);
    }

    public final void C3(TLRPC.ChatFull chatFull) {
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
        sy8 sy8Var = this.O;
        if (sy8Var != null) {
            sy8Var.setChatInfo(this.v2);
        }
        ez8 ez8Var = this.o0;
        if (ez8Var != null && !this.q1) {
            ez8Var.setChatInfo(this.v2);
        }
        gz8 gz8Var = this.v0;
        if (gz8Var != null && (chatFull3 = this.v2) != null) {
            gz8Var.setStories(chatFull3.stories);
        }
        i39 i39Var = this.w0;
        if (i39Var != null) {
            i39Var.c();
        }
        dz8 dz8Var = this.f0;
        if (dz8Var != null) {
            dz8Var.setHasStories(Y2());
        }
        b2();
        if (this.f1 != 0) {
            boolean z = o21.a;
            boolean z2 = (getMessagesController().O3() || (chatFull2 = this.v2) == null || !chatFull2.stargifts_available) ? false : true;
            this.T0.Q(38, z2);
            sx8 sx8Var = this.a0;
            if (sx8Var != null) {
                sx8Var.o(3, z2);
            }
        }
    }

    public final boolean D2() {
        return (this.r0 == null || this.s1) ? false : true;
    }

    public final void D3(TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible) {
        TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2;
        if (this.Z == null || (tL_emojiStatusCollectible2 = this.d7) == tL_emojiStatusCollectible) {
            return;
        }
        if (tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible == null || tL_emojiStatusCollectible2.collectible_id != tL_emojiStatusCollectible.collectible_id) {
            this.d7 = tL_emojiStatusCollectible;
            sm5 sm5Var = this.a7;
            byte b = 1;
            if (sm5Var != null) {
                sm5Var.f(true);
            }
            if (tL_emojiStatusCollectible == null || TextUtils.isEmpty(tL_emojiStatusCollectible.slug)) {
                return;
            }
            this.c7 = null;
            this.a7 = new sm5(getParentActivity(), 3);
            this.b7 = vxb.s(tL_emojiStatusCollectible.center_color | (-16777216), vxb.p1(0.5f, tL_emojiStatusCollectible.pattern_color | (-16777216)));
            this.a7.setPadding(bm.M(4.0f), 0, bm.M(4.0f), bm.M(2.0f));
            this.a7.k(vxb.p1(0.5f, tL_emojiStatusCollectible.text_color | (-16777216)));
            this.Z.addView(this.a7, x2f.c(24.0f, -1));
            this.a7.v(9.33f);
            sm5 sm5Var2 = this.a7;
            Typeface o = bm.o();
            sm5Var2.I.x(o);
            sm5Var2.K.setTypeface(o);
            this.a7.u(tL_emojiStatusCollectible.title);
            sm5 sm5Var3 = this.a7;
            sm5Var3.d = -1L;
            sm5Var3.n(5.66f, 2.66f, 5.66f, 2.66f);
            sm5 sm5Var4 = this.a7;
            sm5Var4.getClass();
            sm5Var4.E = bm.O(4.0f);
            sm5Var4.F = bm.O(2.66f);
            this.a7.s();
            this.a7.r(16.0f);
            this.a7.w();
            this.a7.setOnClickListener(new iy8(this, tL_emojiStatusCollectible.slug, b));
            if (this.Q1 < bm.M(82.0f)) {
                this.c7 = Boolean.FALSE;
                this.a7.setAlpha(0.0f);
            }
            V3();
            sm5 sm5Var5 = this.a7;
            Objects.requireNonNull(sm5Var5);
            bm.g3(new oh(sm5Var5, (byte) 7), 6000L);
        }
    }

    public final void E1() {
        uy8 uy8Var = this.a;
        if (uy8Var != null) {
            xyb.c0(uy8Var, true);
            sy8 sy8Var = this.O;
            byte b = 12;
            if (sy8Var != null && sy8Var.getParent() != this.a) {
                xyb.c0(this.O, true);
                bm.d0(this.O, new jn0(b));
            }
            bm.e0(this.a, new jn0(b));
            this.a.invalidate();
            ut1 ut1Var = this.f;
            if (ut1Var != null) {
                ut1Var.setTextColor(this.X5);
            }
            fz8 fz8Var = this.r;
            if (fz8Var != null) {
                fz8Var.setTextColor(this.Y5);
            }
            X3();
            h4();
            u4();
            sy8 sy8Var2 = this.O;
            if (sy8Var2 != null) {
                iqa iqaVar = sy8Var2.L0;
                if (iqaVar != null) {
                    iqaVar.updateColors();
                }
                eqa eqaVar = sy8Var2.U0;
                if (eqaVar != null) {
                    eqaVar.updateColors();
                }
                qm3 qm3Var = sy8Var2.S0;
                if (qm3Var != null) {
                    qm3Var.invalidate();
                }
            }
            if (this.P5 != isLightStatusBar()) {
                this.P5 = !this.P5;
                ov7.e().k(ov7.w4, Boolean.TRUE);
            }
        }
    }

    public final void E2() {
        boolean z;
        TLRPC.Document document;
        if (this.b0 == null) {
            if (MediaController.y().R0 != null && MediaController.y().R0.a == this.currentAccount && MediaController.y().R0.b == a()) {
                this.b0 = MediaController.y().R0;
            } else {
                dj7 dj7Var = new dj7(this.currentAccount, a());
                this.b0 = dj7Var;
                TLRPC.UserFull userFull = this.w2;
                if (userFull != null && (document = userFull.saved_music) != null) {
                    ArrayList arrayList = dj7Var.c;
                    arrayList.clear();
                    dj7Var.b();
                    arrayList.add(0, dj7Var.d(document));
                }
            }
        }
        if (this.b0.c.isEmpty()) {
            return;
        }
        if (MediaController.y().R0 == this.b0 && MediaController.y().H((xa7) this.b0.c.get(0))) {
            z = true;
        } else {
            MediaController.y().j();
            z = false;
        }
        MediaController.y().R0 = this.b0;
        MediaController.y().S0.clear();
        MediaController.y().S0.addAll(this.b0.c);
        if (!z) {
            MediaController.y().Q((xa7) this.b0.c.get(0));
        }
        showDialog(new p30(getParentActivity(), this.A0));
    }

    public final void E3(boolean z) {
        Drawable t = this.f0.getImageReceiver().t();
        String str = null;
        if (t instanceof jnc) {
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
        qt5 D = this.o0.D(0);
        if (D != null && D.p == 2) {
            str = "avatar";
        }
        this.f0.w(D, str, t);
    }

    public final void F1() {
        org.telegram.ui.ActionBar.a aVar;
        if (this.O == null || (aVar = this.actionBar) == null) {
            return;
        }
        byte b = 0;
        int i = aVar.getOccupyStatusBar() ? bm.m : 0;
        int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i;
        int[] iArr = nsa.y2;
        int x = a37.x(6.666f, oh0.h(currentActionBarHeight - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()), currentActionBarHeight);
        this.r6 = oh0.g(i) + currentActionBarHeight + x;
        boolean z = this.H5;
        if (z) {
            this.O.setPagesBackground(new uz8(this, b));
        }
        this.O.m1(x, this.r6, oh0.g(this.i7), this.i7 + this.g7);
        if (!z) {
            currentActionBarHeight += bm.M(44.0f);
        }
        this.s6 = currentActionBarHeight;
        f4();
        N1();
    }

    public final void F2(float f, float f2, int i) {
        byte b = 0;
        switch (i) {
            case 0:
                boolean z = this.q1;
                if (!z) {
                    if (this.e1 == 0) {
                        if (this.f1 != 0) {
                            if (!bf2.c0(getMessagesController().M0(Long.valueOf(this.f1)))) {
                                if (!c2()) {
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", this.f1);
                                    if (getMessagesController().C(bundle, this, null, null)) {
                                        presentFragment(new gw1(bundle), false);
                                        break;
                                    }
                                }
                            } else {
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", this.f1);
                                if (getMessagesController().C(bundle2, this, null, null)) {
                                    presentFragment(new gw1(bundle2), false);
                                    break;
                                }
                            }
                        }
                    } else {
                        m3();
                        break;
                    }
                } else if (z) {
                    c2();
                    break;
                }
                break;
            case 1:
                g3(this.a0, f, f2, true);
                break;
            case 2:
                n3();
                break;
            case 3:
                e3();
                break;
            case 4:
                h3();
                break;
            case 5:
            case 10:
            case 11:
                d3(false);
                break;
            case 6:
                d3(true);
                break;
            case 7:
                f3(true);
                break;
            case 8:
                lk9.A0(a(), this);
                break;
            case 9:
                W2(false);
                break;
            case 12:
                getMessagesController().a4.edit().putBoolean("story_keep", true).apply();
                de deVar = new de(3, this.A0, getParentActivity());
                deVar.r(200L);
                ij7.s1(this.currentAccount).O1().j(a(), new j85(this, deVar, (byte) 24), true, this.A0);
                break;
            case 13:
                c3(true);
                break;
            case 14:
                j3();
                break;
            case 15:
                TLRPC.User f3 = getUserConfig().f();
                if (f3 != null) {
                    q06 K = q06.K(this, this.a0);
                    K.w = false;
                    K.i = (byte) 3;
                    K.b(R.drawable.msg_qrcode, fi6.M0(2131746142, null), new nc6(this, (byte) 26), false);
                    K.b(R.drawable.msg_copy, fi6.M0(2131746320, null), new oy8(f3, b), false);
                    K.b(R.drawable.msg_edit, fi6.M0(2131746262, null), new nc6(this, (byte) 27), false);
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
                presentFragment(new wka(null));
                break;
        }
    }

    @Override // hm3
    public final boolean G() {
        return false;
    }

    public final int G1(int i, Boolean bool) {
        if (this.F6 == null) {
            return i;
        }
        int u0 = vxb.u0(vxb.m8, this.A0);
        int f = hp2.f(0.5f, this.F6.m(vxb.I.o()), this.F6.n(vxb.I.o()));
        if (vxb.c1(u0)) {
            return vxb.z(vxb.I.o(), u0, f, i, (bool == null || bool.booleanValue()) ? f : vxb.p1(0.7f, f));
        }
        return (bool == null || bool.booleanValue()) ? f : vxb.a(-0.2f, 0.2f, vxb.p1(0.7f, f));
    }

    public final /* synthetic */ void G2(Context context, long j, TL_payments.connectedBotStarRef connectedbotstarref) {
        int i = this.currentAccount;
        if (connectedbotstarref == null) {
            zh1.K0(context, i, this.w2.starref_program, getUserConfig().e(), this.A0, false);
        } else {
            zh1.L0(context, i, connectedbotstarref, j, this.A0);
        }
    }

    public final void H1() {
        int f;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar == null || this.f == null || this.d1 == null || this.T0 == null || this.Q0 == null || this.R0 == null || this.S0 == null || this.p0 == null) {
            return;
        }
        Float valueOf = Float.valueOf(this.n6);
        hz8 hz8Var = this.p6;
        hz8Var.getClass();
        hz8Var.a(aVar, valueOf);
        if (this.n6 > 0.0f || this.l2 <= 0.0f) {
            return;
        }
        ut1 ut1Var = this.f;
        int i = -1;
        if (this.F6 != null) {
            f = -1;
        } else {
            f = hp2.f(this.l2, vxb.u0(vxb.ei, this.A0), -1);
        }
        ut1Var.setTextColor(f);
        org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
        if (this.F6 == null) {
            i = hp2.f(this.l2, vxb.u0(vxb.p8, this.A0), -1);
        }
        aVar2.L(i, false);
    }

    public final void H2(Boolean bool) {
        long j = this.e1;
        if (j == 0) {
            long j2 = this.f1;
            j = j2 != 0 ? -j2 : this.i1;
        }
        long j3 = j;
        boolean booleanValue = bool.booleanValue();
        int i = this.currentAccount;
        if (booleanValue) {
            ij7.s1(i).U(this.f5, j3);
        } else {
            ij7.s1(i).f0(this.f5, this.e5, j3);
        }
        this.e5 = 0;
        k4(false, false);
        l31 l31Var = new l31(getParentActivity(), this.A0);
        l31Var.h(R.raw.chats_infotip, new String[0]);
        l31Var.b.setText(fi6.M0(2131746046, null));
        m41.b0(this).b(l31Var, 1500).j();
    }

    public final void H3(n09 n09Var) {
        if (this.o5 == n09Var) {
            return;
        }
        this.o5 = n09Var;
        bm.e0(this.a, new yx8(this, (byte) 0));
    }

    public final void I1() {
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
                b5b b5bVar = this.T;
                if (b5bVar != null) {
                    b5bVar.setAlpha(l);
                }
                this.f0.setAlpha(1.0f);
                this.Y.setAlpha(1.0f);
                gz8 gz8Var = this.v0;
                if (gz8Var != null) {
                    gz8Var.invalidate();
                }
                i39 i39Var = this.w0;
                if (i39Var != null) {
                    i39Var.h = bm.U1(0.0f, this.w6[4], f);
                    this.w0.n = bm.U1(0.0f, this.w6[5], l);
                    i39 i39Var2 = this.w0;
                    i39Var2.r = true;
                    i39Var2.invalidate();
                }
                h19 h19Var = this.Y6;
                if (h19Var != null) {
                    h19Var.setAlpha((int) bm.U1(0.0f, this.w6[6], l));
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
                float U1 = bm.U1(t2(0), this.w6[7], l);
                float floor = ((float) Math.floor(this.actionBar.getTranslationY() + (((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + (this.actionBar.getOccupyStatusBar() ? bm.m : 0)) - (bm.p * 21.0f)))) + bm.M(1.3f);
                float O = bm.O(22.7f) + floor;
                this.f2 = bm.U1(floor, this.w6[8], l);
                this.h2 = bm.U1(O, this.w6[9], l);
                float M2 = (this.C6 - bm.M(109.0f)) + bm.M(48.0f);
                float U12 = bm.U1(u2(M2, 0, this.f), this.w6[12], l);
                float U13 = bm.U1(u2(M2 + this.u5, 1, this.r) - this.u5, this.w6[13], l);
                this.f.setTranslationX(U12);
                this.f.setTranslationY(this.f2);
                this.r.setTranslationX(this.u5 + U13);
                this.r.setTranslationY(this.h2);
                this.e2 = U12;
                this.g2 = U13;
                this.f.setScaleX(U1);
                this.f.setScaleY(U1);
                float U14 = bm.U1(t2(1), 1.0f, l);
                this.r.setScaleX(U14);
                this.r.setScaleY(U14);
                V3();
                b4(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? bm.m : 0));
                a3((int) this.w6[10], l, true);
                sx8 sx8Var = this.a0;
                if (sx8Var != null) {
                    sx8Var.setAlpha(bm.U1(0.0f, this.w6[3], f));
                }
            }
        }
    }

    public final void I2(dj2[] dj2VarArr) {
        TLRPC.TL_messages_reportReaction tL_messages_reportReaction = new TLRPC.TL_messages_reportReaction();
        tL_messages_reportReaction.user_id = getMessagesController().o1(this.e1);
        tL_messages_reportReaction.peer = getMessagesController().j1(this.f5);
        tL_messages_reportReaction.id = this.e5;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_reportReaction, new eh2((byte) 4));
        dj2 dj2Var = dj2VarArr[0];
        if (dj2Var != null && dj2Var.b()) {
            getMessagesController().d0(-this.f5, getMessagesController().X1(Long.valueOf(this.e1)));
        }
        this.e5 = 0;
        k4(false, false);
        m41.b0(this).E(this.A0).j();
    }

    public final void I3(CharSequence charSequence) {
        this.t6 = charSequence;
        o4();
    }

    @Override // fu5
    public final void J(float f) {
        di5 di5Var = this.h0;
        if (di5Var == null) {
            return;
        }
        di5Var.setProgress(f);
        this.o0.O(this.L2, f);
    }

    public final float J1() {
        return Utilities.l((this.Q1 - e2()) / p2());
    }

    public final void J2(Context context, long j, View view, int i, float f, float f2) {
        TLRPC.User X1;
        v09 v09Var;
        if (getParentActivity() != null) {
            this.a.H0();
            if (i == this.T3) {
                TLRPC.User X12 = getMessagesController().X1(Long.valueOf(this.e1));
                TLRPC.UserFull userFull = this.w2;
                if (userFull != null && userFull.starref_program != null) {
                    long e = getUserConfig().e();
                    tu0.g(this.currentAccount).f(getParentActivity(), e, this.e1, new oec((Object) this, (Object) context, e, (byte) 7));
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
                a4();
                int i2 = this.R3;
                if (i2 < 0 || (v09Var = this.d) == null) {
                    return;
                }
                v09Var.g(i2);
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
                tw2 tw2Var = new tw2(bundle, this.A0);
                tw2Var.P = new py8(this, X13);
                presentFragment(tw2Var);
                return;
            }
            if (i == this.X3) {
                TextView textView = (TextView) dk.f0(getParentActivity(), fi6.M0(2131751467, null), fi6.M0(2131751551, null), fi6.M0(2131751550, null), fi6.M0(2131751557, null), new yx8(this, b), this.A0, false).d(-1);
                if (textView != null) {
                    xyb.X(textView, vxb.k7, null);
                    return;
                }
                return;
            }
            byte b2 = 2;
            if (i == this.Y3) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.A0, getParentActivity());
                String M0 = fi6.M0(2131745851, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = fi6.M0(2131745872, null);
                TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(-this.f5));
                dj2[] dj2VarArr = new dj2[1];
                if (M02 != null && bf2.w(2, M02)) {
                    LinearLayout linearLayout = new LinearLayout(getParentActivity());
                    linearLayout.setOrientation(1);
                    dj2 dj2Var = new dj2(1, this.A0, getParentActivity());
                    dj2VarArr[0] = dj2Var;
                    dj2Var.setBackgroundDrawable(vxb.K0(false));
                    dj2VarArr[0].e(fi6.M0(2131753713, null), "", true, false, false);
                    dj2VarArr[0].setPadding(fi6.a0 ? bm.M(16.0f) : bm.M(8.0f), 0, fi6.a0 ? bm.M(8.0f) : bm.M(16.0f), 0);
                    linearLayout.addView(dj2VarArr[0], x2f.o(-1, -2));
                    dj2VarArr[0].setOnClickListener(new df(dj2VarArr, (byte) 4));
                    alertDialog$Builder.n(linearLayout);
                }
                alertDialog$Builder.j(fi6.M0(2131745870, null), new me8((Object) this, (Object) dj2VarArr, (byte) 14));
                alertDialog$Builder.g(fi6.M0(2131752564, null), new fd8((byte) 10));
                TextView textView2 = (TextView) alertDialog$Builder.o().d(-1);
                if (textView2 != null) {
                    xyb.X(textView2, vxb.k7, null);
                    return;
                }
                return;
            }
            if (i == this.u4) {
                Bundle bundle2 = new Bundle();
                bundle2.putInt("chat_id", (int) (this.i1 & 4294967295L));
                presentFragment(new hs5(bundle2));
                return;
            }
            if (i == this.t4) {
                showDialog(dk.S(getParentActivity(), this.E2, this.A0).a);
                return;
            }
            if (i == this.O3) {
                g3(view, f, f2, false);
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
                tr0.a(this, this.currentAccount, getMessagesController().X1(Long.valueOf(this.e1)));
                return;
            }
            if (i == this.d4) {
                try {
                    this.actionBar.getActionBarMenuOnItemClick().b(9);
                    return;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    return;
                }
            }
            if (i == this.V3) {
                j3();
                return;
            }
            if (i == this.W3) {
                lk9.A0(a(), this);
                return;
            }
            if (i >= this.x4 && i < this.y4) {
                boolean isEmpty = this.D2.isEmpty();
                TLRPC.ChatFull chatFull = this.v2;
                g(!isEmpty ? chatFull.participants.participants.get(((Integer) this.D2.get(i - this.x4)).intValue()) : chatFull.participants.participants.get(i - this.x4), false, false, view);
                return;
            }
            if (i == this.z4) {
                k3();
                return;
            }
            if (i == this.M3) {
                r3(f, f2, i, view);
                return;
            }
            if (i == this.o4) {
                if (this.F2 != null) {
                    showDialog(new ir2(this, this.F2.linked_community_id, null, null));
                    return;
                } else {
                    if (this.e1 == 0 || (X1 = getMessagesController().X1(Long.valueOf(this.e1))) == null) {
                        return;
                    }
                    showDialog(new ir2(this, X1.linked_community_id, null, null));
                    return;
                }
            }
            if (i == this.J3) {
                if (this.v2.location instanceof TLRPC.TL_channelLocation) {
                    lj6 lj6Var = new lj6(5);
                    long j2 = this.f1;
                    TLRPC.TL_channelLocation tL_channelLocation = (TLRPC.TL_channelLocation) this.v2.location;
                    lj6Var.m0 = -j2;
                    lj6Var.H0 = tL_channelLocation;
                    presentFragment(lj6Var);
                    return;
                }
                return;
            }
            if (i == this.P4) {
                f3(false);
                return;
            }
            if (i == this.A4) {
                Bundle bundle3 = new Bundle();
                bundle3.putLong("chat_id", this.f1);
                bundle3.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                ji2 ji2Var = new ji2(bundle3);
                ji2Var.C0(this.v2);
                presentFragment(ji2Var);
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
                ji2 ji2Var2 = new ji2(bundle4);
                ji2Var2.C0(this.v2);
                presentFragment(ji2Var2);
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
                presentFragment(new pbb(bundle5));
                return;
            }
            if (i == this.J4) {
                Bundle bundle6 = new Bundle();
                bundle6.putLong("chat_id", this.f1);
                bundle6.putInt(TeXSymbolParser.TYPE_ATTR, 0);
                ji2 ji2Var3 = new ji2(bundle6);
                ji2Var3.C0(this.v2);
                presentFragment(ji2Var3);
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
                    privacySettingsActivity.C0();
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
                presentFragment(new ef6());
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
                v11.u(getParentActivity(), fi6.M0(2131743796, null));
                return;
            }
            if (i == this.t3) {
                v11.u(getParentActivity(), fi6.M0(2131746425, null));
                return;
            }
            if (i == this.w3) {
                x3(getParentActivity(), false);
                return;
            }
            if (i == this.x3) {
                x3(getParentActivity(), true);
                return;
            }
            if (i == this.y3) {
                zf4.a();
                return;
            }
            if (i == this.z3) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, this.A0, getParentActivity());
                    String M03 = fi6.M0(2131754105, null);
                    de deVar2 = alertDialog$Builder2.a;
                    deVar2.U = M03;
                    deVar2.S = fi6.M0(R.string.AppName, null);
                    alertDialog$Builder2.j(fi6.M0(2131747473, null), new tx8(this, b2));
                    alertDialog$Builder2.g(fi6.M0(2131752564, null), null);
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
                presentFragment(new ig1(null));
                return;
            }
            if (i == this.X2) {
                presentFragment(new UserInfoActivity());
                return;
            }
            if (i == this.U2) {
                presentFragment(new x8(3));
                return;
            }
            if (i == this.P2) {
                j3();
                return;
            }
            if (i == this.f4) {
                presentFragment(new PremiumPreviewFragment(0, "settings"));
                return;
            }
            if (i == this.g4) {
                presentFragment(new g9b());
                return;
            }
            if (i == this.h4) {
                presentFragment(new nrb());
                return;
            }
            if (i == this.i4) {
                presentFragment(new PremiumPreviewFragment(1, "settings"));
                return;
            }
            if (i == this.j4) {
                r25.a1(false, zk0.a(this.currentAccount).b());
                return;
            }
            if (i == this.botPermissionLocation) {
                cs0 cs0Var = this.t2;
                if (cs0Var != null) {
                    cs0Var.k(!cs0Var.f(), new bl8(this, view, (byte) 21));
                    return;
                }
                return;
            }
            if (i == this.botPermissionBiometry) {
                dq0 dq0Var = this.u2;
                if (dq0Var != null) {
                    boolean z2 = !dq0Var.e;
                    dq0Var.f = true;
                    dq0Var.e = z2;
                    dq0Var.i();
                    ((pub) view).setChecked(this.u2.e);
                    return;
                }
                return;
            }
            if (i == this.botPermissionEmojiStatus) {
                pub pubVar = (pub) view;
                pubVar.setChecked(!pubVar.d());
                if (this.r4 > 0) {
                    getConnectionsManager().cancelRequest(this.r4, true);
                }
                TL_bots.toggleUserEmojiStatusPermission toggleuseremojistatuspermission = new TL_bots.toggleUserEmojiStatusPermission();
                toggleuseremojistatuspermission.bot = getMessagesController().o1(this.e1);
                boolean d = pubVar.d();
                toggleuseremojistatuspermission.enabled = d;
                TLRPC.UserFull userFull2 = this.w2;
                if (userFull2 != null) {
                    userFull2.bot_can_manage_emoji_status = d;
                }
                int sendRequest = getConnectionsManager().sendRequest(toggleuseremojistatuspermission, new zr7(this, r0, (byte) 13));
                this.r4 = sendRequest;
                int[] iArr = {sendRequest};
                return;
            }
            if (i == this.P3) {
                this.R4 = !this.R4;
                u3();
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
                o3(false);
                return;
            }
            if (i == this.R2) {
                if (this.w2 != null) {
                    Bundle bundle7 = new Bundle();
                    bundle7.putLong("chat_id", this.w2.personal_channel_id);
                    presentFragment(new gw1(bundle7));
                    return;
                }
                return;
            }
            if (i != this.V2) {
                if (i == this.I3) {
                    Y1(i, view);
                    return;
                } else {
                    r3(f, f2, i, view);
                    return;
                }
            }
            p19 p19Var = this.Z6;
            if ((p19Var == null || !p19Var.a()) && !Z1(i, view)) {
                zub zubVar = (zub) view;
                if (zubVar.d.getDrawable() != null) {
                    i3(zubVar.getImageView());
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void J3(int i) {
        SharedPreferences e1 = ij7.e1();
        if (bm.R1()) {
            return;
        }
        this.K1 = i != 0;
        this.L1 = i != 0;
        s4();
        if (e1.getBoolean("view_animations", true)) {
            this.J1 = i;
        } else if (i == 2) {
            this.n1 = true;
        }
    }

    @Override // ara
    public final void K() {
        v3(false);
    }

    public final void K1() {
        this.b2 = this.actionBar.getTranslationY() + ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? bm.m : 0)) - bm.M(21.0f));
        this.c2 = 1.38f;
        this.d2 = 0.0f;
        d2();
        s3();
        a3(0, 1.0f, true);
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
    public final void K2(int i) {
        boolean z;
        if (i >= 0) {
            Object valueOf = Integer.valueOf(this.U2);
            g19 g19Var = this.e;
            if (g19Var.x) {
                int size = g19Var.r.size();
                g19 g19Var2 = this.e;
                if (i < size) {
                    valueOf = g19Var2.r.get(i);
                } else {
                    int i2 = zu2.i(1, i, g19Var2.r);
                    if (i2 >= 0 && i2 < this.e.s.size()) {
                        valueOf = this.e.s.get(i2);
                    }
                }
            } else {
                if (!g19Var.w.isEmpty()) {
                    i--;
                }
                if (i < 0 || i >= this.e.w.size()) {
                    int i3 = zu2.i(1, i, this.e.w);
                    if (i3 >= 0 && i3 < this.e.d.size()) {
                        valueOf = this.e.d.get(i3);
                        z = false;
                        if (!(valueOf instanceof f19)) {
                            f19 f19Var = (f19) valueOf;
                            dr5 parentLayout = getParentLayout();
                            f19Var.b.run();
                            bm.i3(parentLayout, f19Var.c);
                        } else if (valueOf instanceof ui7) {
                            ov7.f(this.currentAccount).k(ov7.e1, this.e.F, ((ui7) valueOf).c);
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
            if (!(valueOf instanceof f19)) {
            }
            if (z) {
            }
        }
    }

    public final void K3(TLRPC.UserFull userFull, v19 v19Var, m19 m19Var) {
        this.w2 = userFull;
        b5b b5bVar = this.T;
        if (b5bVar != null) {
            b5bVar.set(userFull.stars_rating);
        }
        gz8 gz8Var = this.v0;
        if (gz8Var != null) {
            gz8Var.setStories(this.w2.stories);
        }
        i39 i39Var = this.w0;
        if (i39Var != null) {
            i39Var.c();
        }
        dz8 dz8Var = this.f0;
        if (dz8Var != null) {
            dz8Var.setHasStories(Y2());
        }
        sy8 sy8Var = this.O;
        if (sy8Var != null) {
            sy8Var.setUserInfo(this.w2);
        }
        v19 v19Var2 = this.x2;
        if (v19Var2 == null) {
            this.x2 = v19Var;
        } else {
            v19Var = v19Var2;
        }
        if (v19Var == null) {
            v19Var = new v19(this.currentAccount);
            this.x2 = v19Var;
        }
        nc6 nc6Var = new nc6(this, (byte) 24);
        if (v19Var.c) {
            nc6Var.run();
        } else {
            v19Var.h.add(nc6Var);
        }
        this.x2.b(this.w2);
        m19 m19Var2 = this.z2;
        if (m19Var2 == null) {
            this.z2 = m19Var;
        } else {
            m19Var = m19Var2;
        }
        boolean z = true;
        if (m19Var == null) {
            m19Var = m19.c(this.currentAccount, this.w2, m19Var);
            this.z2 = m19Var;
            this.y2 = m19Var != null;
        }
        byte b = 20;
        if (m19Var != null) {
            nc6 nc6Var2 = new nc6(this, b);
            if (m19Var.b) {
                nc6Var2.run();
            } else {
                m19Var.h.add(nc6Var2);
            }
        }
        fva fvaVar = this.T0;
        if (fvaVar != null) {
            TL_account.RequirementToContact P2 = getMessagesController().P2(this.e1);
            if (P2 != null && !(P2 instanceof TL_account.requirementToContactEmpty)) {
                z = false;
            }
            fvaVar.Q(20, z);
            boolean y2 = y2();
            fva fvaVar2 = this.T0;
            if (y2) {
                fvaVar2.S(44);
            } else {
                fvaVar2.u(44);
            }
        }
    }

    public final void L2() {
        TLRPC.Document e;
        e41 h;
        if (this.K2 == null) {
            int i = 0;
            if (!this.q1 || getMessagesController().N3()) {
                if (a2()) {
                    return;
                }
                l3(false);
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
                if (j == 0 || (e = qm.e(this.currentAccount, j)) == null || (h = m41.b0(this).h(e, 1, new yx8(this, (byte) 3))) == null) {
                    return;
                }
                h.j();
            }
        }
    }

    public final void L3(View view, float f) {
        if (this.p2) {
            if (this.q2) {
                this.a.B0(0, ((view.getTop() - this.a.getMeasuredWidth()) - e2()) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? bm.m : 0), f73.h);
                return;
            } else {
                this.a.B0(0, view.getTop() - o2(), f73.h);
                return;
            }
        }
        boolean z = e2() > 0;
        if (z) {
            float f2 = this.Q1;
            if (f2 > 0.0f && ((f2 < o2() * 0.6f || f < -1000.0f) && this.Q1 > e2() * 0.6f)) {
                this.a.B0(0, (int) (this.Q1 - e2()), f73.h);
                return;
            }
        }
        if (z) {
            float f3 = this.Q1;
            if (f3 > 0.0f && f3 < e2() * 0.6f) {
                this.a.B0(0, (int) this.Q1, f73.h);
                return;
            }
        }
        if (!z) {
            float f4 = this.Q1;
            if (f4 > 0.0f && f < -1000.0f) {
                this.a.B0(0, (int) f4, f73.h);
                return;
            }
        }
        if (this.Q1 > 0.0f) {
            this.a.B0(0, view.getTop() - o2(), f73.h);
        }
    }

    public final void M1() {
        bh9 bh9Var;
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
                    if (RecyclerView.T(this.a.getChildAt(i)) == 0) {
                        view = this.a.getChildAt(i);
                        break;
                    }
                    i++;
                }
            }
            if (view != null) {
                uy8 uy8Var = this.a;
                View H = uy8Var.H(view);
                bh9Var = (kf9) (H != null ? uy8Var.V(H) : null);
            }
            int top = view == null ? 0 : view.getTop();
            int i2 = (top < 0 || (bh9Var != null ? bh9Var.b() : -1) != 0) ? 0 : top;
            float a = view == null ? 1.0f : c4f.a((-top) / bm.M(12.0f), 0.0f, 1.0f);
            if (this.i6 != a) {
                this.i6 = a;
                g4();
            }
            byte b = 1;
            boolean z = this.r0 == null && this.actionBar.o0;
            int i3 = this.N4;
            if (i3 != -1 && !z) {
                kf9 kf9Var = (kf9) this.a.M(i3);
                z = kf9Var != null && kf9Var.a.getTop() <= 0;
            }
            if (this.o6 != z) {
                this.o6 = z;
                N1();
                AnimatorSet animatorSet = this.l6;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                AnimatorSet animatorSet2 = this.m6;
                if (animatorSet2 != null) {
                    animatorSet2.cancel();
                }
                i4(true);
                o4();
                t4(false);
                ArrayList arrayList = new ArrayList();
                arrayList.add(ObjectAnimator.ofFloat(this.actionBar, this.p6, z ? 1.0f : 0.0f));
                this.O.L0.setOpen(z);
                if (z) {
                    arrayList.add(ObjectAnimator.ofFloat(this, this.p5, 0.0f));
                }
                if (this.v0 != null || this.w0 != null) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new wx8(this, (byte) 2));
                    arrayList.add(ofFloat);
                }
                P1();
                AnimatorSet animatorSet3 = new AnimatorSet();
                this.l6 = animatorSet3;
                animatorSet3.playTogether(arrayList);
                this.l6.setInterpolator(f73.f);
                this.l6.addListener(new iz8(this, b));
                this.l6.setDuration(150L);
                this.l6.start();
                ov7.e().k(ov7.w4, Boolean.TRUE);
            }
            float f = i2;
            if (this.Q1 == f || this.H1) {
                return;
            }
            this.Q1 = f;
            this.d1.invalidate();
            if (this.J1 != 0) {
                this.M1 = this.Q1 > ((float) e2());
            }
            Z2(true);
        }
    }

    public final void M2(TLRPC.TL_error tL_error, TLObject tLObject, String str) {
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
            TLRPC.PhotoSize x = uf4.x(arrayList, ov7.f2, false, null, false);
            TLRPC.PhotoSize x2 = uf4.x(arrayList, 800, false, null, false);
            TLRPC.VideoSize y = tL_photos_photo.photo.video_sizes.isEmpty() ? null : uf4.y(1000, tL_photos_photo.photo.video_sizes);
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
                uf4.H(this.currentAccount);
                File L = uf4.L(x, null, true, true);
                uf4.H(this.currentAccount);
                uf4.L(this.J2, null, true, true).renameTo(L);
                StringBuilder sb = new StringBuilder();
                sb.append(this.J2.volume_id);
                sb.append("_");
                String k = ms9.k(sb, this.J2.local_id, "@50_50");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(x.location.volume_id);
                sb2.append("_");
                pt5.z().P(k, ms9.k(sb2, x.location.local_id, "@50_50"), qt5.m(this.currentAccount, 1, X1));
            }
            if (y != null && str != null) {
                uf4.H(this.currentAccount);
                new File(str).renameTo(uf4.L(y, "mp4", true, true));
            } else if (x2 != null && this.K2 != null) {
                uf4.H(this.currentAccount);
                File L2 = uf4.L(x2, null, true, true);
                uf4.H(this.currentAccount);
                uf4.L(this.K2, null, true, true).renameTo(L2);
            }
            getMessagesController().U0(X1.id);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(X1);
            getMessagesStorage().p1(arrayList2, null, false, true);
            TLRPC.UserFull Y1 = getMessagesController().Y1(this.e1);
            if (Y1 != null) {
                Y1.profile_photo = tL_photos_photo.photo;
                getMessagesStorage().o2(Y1, false);
            }
        }
        this.p2 = (bm.R1() || this.o2 || !this.f0.getImageReceiver().E() || bm.D1()) ? false : true;
        this.J2 = null;
        this.K2 = null;
        ez8 ez8Var = this.o0;
        ez8Var.I0 = true;
        ez8Var.L0 = this.L2;
        ez8Var.r1 = null;
        ez8Var.s1 = null;
        ez8Var.setCreateThumbFromParent(false);
        p4(true);
        N3(false, true);
        getNotificationCenter().k(2, Integer.valueOf(ij7.w5));
        getNotificationCenter().k(ov7.l0, new Object[0]);
        getUserConfig().u(true);
    }

    public final void M3() {
        View[] viewArr;
        hx8 hx8Var;
        oh0 baseSimpleGlass = getBaseSimpleGlass();
        s19 s19Var = new s19(this.glassEngine, baseSimpleGlass);
        this.f6 = s19Var;
        boolean z = this.H5;
        if (z && s19Var.l != (hx8Var = this.G5.r)) {
            s19Var.l = hx8Var;
            s19Var.b();
        }
        s19 s19Var2 = this.f6;
        float g2 = g2();
        if (s19Var2.o != g2) {
            s19Var2.o = g2;
            s19Var2.b();
        }
        mz8 mz8Var = this.c6;
        if (z) {
            sy8 sy8Var = this.O;
            tm0 tm0Var = this.f6.g;
            qm3 qm3Var = sy8Var.S0;
            iqa iqaVar = sy8Var.L0;
            if (iqaVar != null) {
                rm0 c = tm0Var.c(iqaVar, mz8Var, false);
                c.s(bm.M(18.0f));
                c.r(bm.M(6.666f));
                iqaVar.setBlurredBackground(c);
                iqaVar.invalidate();
                if (qm3Var != null) {
                    rm0 c2 = tm0Var.c(qm3Var, mz8Var, false);
                    c2.s(bm.M(24.0f));
                    c2.r(bm.M(7.0f));
                    qm3Var.setBlurredBackground(c2);
                    qm3Var.invalidate();
                }
                sy8Var.f2 = tm0Var;
                sy8Var.g2 = mz8Var;
                ipa ipaVar = sy8Var.b0;
                if (ipaVar != null) {
                    ipaVar.k(tm0Var, mz8Var);
                }
            }
        }
        if (z && (viewArr = this.e6) != null) {
            for (View view : viewArr) {
                rm0 c3 = this.f6.g.c(view, mz8Var, false);
                c3.r(bm.M(8.0f));
                c3.s(bm.M(22.0f));
                view.setBackground(c3);
            }
        }
        j19 j19Var = this.d1;
        if (j19Var != null) {
            s19 s19Var3 = this.f6;
            int i = j19Var.I;
            boolean z2 = j19Var.c;
            if (s19Var3.j != i || s19Var3.k != z2) {
                s19Var3.j = i;
                s19Var3.k = z2;
                s19Var3.b();
            }
        }
        this.f6.c(this.g6);
        sx8 sx8Var = this.a0;
        if (sx8Var != null) {
            sx8Var.setGlassFactory(this.f6.c);
        }
        v39 v39Var = this.c0;
        if (v39Var != null) {
            v39Var.setGlassFactory(this.f6.c);
        }
        this.simpleActionBar.setButtonsGlass(this.f6.d);
        this.simpleActionBar.setMenuGlassStroke(false);
        baseSimpleGlass.k(this.s5, this.simpleActionBar, this.A0);
        yua yuaVar = this.simpleActionBar;
        s19 s19Var4 = this.f6;
        tm0 tm0Var2 = s19Var4.e;
        h55 h55Var = s19Var4.f;
        yuaVar.B0 = tm0Var2;
        yuaVar.C0 = h55Var;
        yuaVar.setBackground(null);
        this.a6 = g4e.l(this.A0);
        this.simpleActionBar.setButtonsGlassColorProvider(this.b6);
        h4();
        baseSimpleGlass.p = this.l7;
        View view2 = new View(getParentActivity());
        this.q6 = view2;
        view2.setAlpha(0.0f);
        this.s5.getViewTreeObserver().addOnPreDrawListener(new nd(this, (byte) 7));
        this.O.f(this.q6);
        int u0 = vxb.u0(vxb.U6, this.A0);
        g55 g55Var = this.R5;
        g55Var.a(u0);
        p45 b = baseSimpleGlass.b(this.q6);
        this.T5 = b;
        if (z) {
            b.H = g55Var;
            b.w = true;
            b.updateColors();
            b.invalidateSelf();
        }
        this.q6.setBackground(this.T5);
        View view3 = new View(getParentActivity());
        this.V5 = view3;
        p45 b2 = baseSimpleGlass.b(view3);
        this.S5 = b2;
        if (z) {
            b2.H = g55Var;
            b2.w = true;
            b2.updateColors();
            b2.invalidateSelf();
        }
        this.V5.setBackground(this.S5);
        c09 c09Var = this.s5;
        c09Var.addView(this.V5, c09Var.indexOfChild(this.Z), x2f.e(-1, 0, 48));
        this.glassEngine.b(this.a);
        this.O.setPagesGlassEngine(this.glassEngine);
        this.O.setOnTopPanelShiftChanged(new nc6(this, (byte) 23));
        F1();
        e4();
    }

    public final void N1() {
        sy8 sy8Var = this.O;
        if (sy8Var != null) {
            sy8Var.setPagesVisibleOverscanTop((this.o6 || this.n6 > 0.0f) ? ConnectionsManager.DEFAULT_DATACENTER_ID : 0);
        }
    }

    public final /* synthetic */ void N2(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, double d, String str) {
        if (inputFile == null && inputFile2 == null && videoSize == null) {
            TLRPC.FileLocation fileLocation = photoSize.location;
            this.J2 = fileLocation;
            this.K2 = photoSize2.location;
            this.f0.n(qt5.e(fileLocation), "50_50", this.q0, null);
            if (this.P2 != -1) {
                q4();
                v09 v09Var = this.d;
                if (v09Var != null) {
                    v09Var.f();
                }
                Z2(true);
            }
            ez8 ez8Var = this.o0;
            qt5 e = qt5.e(this.K2);
            this.L2 = e;
            ez8Var.A(e, qt5.e(this.J2));
            N3(true, false);
        } else {
            if (this.J2 == null) {
                return;
            }
            if (photoSize != null) {
                this.J2 = photoSize.location;
            }
            if (photoSize2 != null) {
                this.K2 = photoSize2.location;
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
            this.H6 = getConnectionsManager().sendRequest(tL_photos_uploadProfilePhoto, new zr7(this, str, (byte) 14));
        }
        this.actionBar.x().requestLayout();
    }

    public final void N3(boolean z, boolean z2) {
        if (this.h0 == null) {
            return;
        }
        AnimatorSet animatorSet = this.g0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.g0 = null;
        }
        if (!z2) {
            di5 di5Var = this.h0;
            if (z) {
                di5Var.setAlpha(1.0f);
                this.h0.setVisibility(0);
                return;
            } else {
                di5Var.setAlpha(0.0f);
                this.h0.setVisibility(4);
                return;
            }
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.g0 = animatorSet2;
        di5 di5Var2 = this.h0;
        byte b = 1;
        if (z) {
            di5Var2.setVisibility(0);
            this.g0.playTogether(ObjectAnimator.ofFloat(this.h0, (Property<di5, Float>) View.ALPHA, 1.0f));
        } else {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(di5Var2, (Property<di5, Float>) View.ALPHA, 0.0f));
        }
        this.g0.setDuration(180L);
        this.g0.addListener(new vz8(this, z, b));
        this.g0.start();
    }

    public final void O1() {
        byte b = this.J1;
        float f = 0.0f;
        if (b == 1 && (!this.r5 || this.G1)) {
            this.Q6 = 0.0f;
        } else if (b != 2 || (this.r5 && !this.G1)) {
            long j = this.e1;
            long j2 = wkc.h(this.currentAccount).n;
            float f2 = this.l2;
            float f3 = this.t5;
            if (j == j2) {
                this.Q6 = (1.0f - f3) * f2;
            } else {
                this.Q6 = f2 * f3;
            }
        } else {
            fz8 fz8Var = this.r;
            this.Q6 = fz8Var == null ? 0.0f : fz8Var.getAlpha();
        }
        boolean z = this.e1 == wkc.h(this.currentAccount).n;
        if (z && this.v5) {
            this.u5 = bm.M(28.0f) * this.Q6;
            fz8 fz8Var2 = this.r;
            if (fz8Var2 != null) {
                fz8Var2.setTranslationX(q2(this.U6, this.W6));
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
        h19 h19Var = this.Y6;
        if (h19Var != null) {
            h19Var.e = 1.0f - f;
            h19Var.invalidateSelf();
        }
        this.T6 = f > 0.5f;
        o4();
    }

    public final void O2(TLObject tLObject, TLRPC.UserFull userFull, TL_account.TL_birthday tL_birthday, TLRPC.TL_error tL_error) {
        String str;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            e41 Q = m41.b0(this).Q(R.raw.contact_check, 36, fi6.M0(2131746500, null));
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
        getMessagesStorage().o2(userFull, false);
        if (tL_error == null || (str = tL_error.text) == null || !str.startsWith("FLOOD_WAIT_")) {
            zu2.u(null, 2131743437, m41.b0(this), R.raw.error, 36);
            return;
        }
        if (getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            String M0 = fi6.M0(2131746496, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = fi6.M0(2131746497, null);
            alertDialog$Builder.j(fi6.M0(2131747473, null), null);
            showDialog(deVar);
        }
    }

    public final void O3() {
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
        rxb rxbVar = null;
        vy0 i2 = zs8.i(getParentActivity(), false, 1, null);
        iy0 iy0Var2 = i2.w0;
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        final LimitPreviewView limitPreviewView = new LimitPreviewView(getParentActivity(), R.drawable.filled_rating_crown, 0, 0, this.A0);
        limitPreviewView.setHideNegativeValues(a() != wkc.h(this.currentAccount).e());
        limitPreviewView.setStarRating(userFull.stars_rating);
        limitPreviewView.setTranslationY(-bm.M(14.0f));
        linearLayout.addView(limitPreviewView, x2f.t(-1, -2, 17, 0, 20, 0, 10));
        if (userFull.stars_my_pending_rating != null) {
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            linearLayout.addView(frameLayout, x2f.t(-1, -2, 17, 40, -12, 40, 20));
            int i3 = 2;
            dd6[] dd6VarArr = new dd6[2];
            int i4 = 0;
            while (i4 < i3) {
                int i5 = i3;
                byte b3 = b2;
                k31 k31Var = new k31(parentActivity, rxbVar, (byte) 6);
                dd6VarArr[i4] = k31Var;
                k31Var.setGravity(17);
                dd6VarArr[i4].setTextSize(1, 12.0f);
                xyb.X(dd6VarArr[i4], vxb.s6, null);
                xyb.G(dd6VarArr[i4], vxb.Rc, null);
                frameLayout.addView(dd6VarArr[i4], x2f.e(-1, -1, ov7.D1));
                dd6VarArr[i4].setAlpha(i4 == 0 ? 1.0f : 0.0f);
                dd6VarArr[i4].setScaleX(i4 == 0 ? 1.0f : 0.8f);
                dd6VarArr[i4].setScaleY(i4 == 0 ? 1.0f : 0.8f);
                i4++;
                i3 = i5;
                b2 = b3;
            }
            final byte b4 = b2;
            int i6 = i3;
            final lc7 lc7Var = new lc7(dd6VarArr, (byte) 20);
            byte b5 = a() == wkc.h(this.currentAccount).e() ? (byte) 1 : b4;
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
                textViewArr = dd6VarArr;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                String H = fi6.H(',', "StarRatingFuture", max);
                String H2 = fi6.H(',', "StarRatingFuturePendingPoints", (int) j5);
                CharSequence[] charSequenceArr = new CharSequence[3];
                charSequenceArr[b4] = H;
                charSequenceArr[1] = "\n";
                charSequenceArr[i6] = H2;
                spannableStringBuilder.append(TextUtils.concat(charSequenceArr));
                spannableStringBuilder.append((CharSequence) " ");
                iy0Var = iy0Var2;
                spannableStringBuilder.append((CharSequence) bm.G2(bm.Q2(fi6.M0(2131744746, null), -1, i6, new Runnable() { // from class: jy8
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b7 = b4;
                        lc7 lc7Var2 = lc7Var;
                        TLRPC.UserFull userFull2 = userFull;
                        LimitPreviewView limitPreviewView2 = limitPreviewView;
                        switch (b7) {
                            case 0:
                                RectF rectF = ProfileActivity.s7;
                                limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                lc7Var2.a(Boolean.TRUE);
                                break;
                            default:
                                RectF rectF2 = ProfileActivity.s7;
                                limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                                lc7Var2.a(Boolean.FALSE);
                                break;
                        }
                    }
                }, null), true));
                b = b4;
                textViewArr[b4].setOnClickListener(new View.OnClickListener() { // from class: ky8
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b7 = b;
                        lc7 lc7Var2 = lc7Var;
                        TLRPC.UserFull userFull2 = userFull;
                        LimitPreviewView limitPreviewView2 = limitPreviewView;
                        switch (b7) {
                            case 0:
                                RectF rectF = ProfileActivity.s7;
                                limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                lc7Var2.a(Boolean.TRUE);
                                break;
                            default:
                                RectF rectF2 = ProfileActivity.s7;
                                limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                                lc7Var2.a(Boolean.FALSE);
                                break;
                        }
                    }
                });
                textViewArr[b].setText(spannableStringBuilder);
            } else {
                textViewArr = dd6VarArr;
                vy0Var = i2;
                xyb.X(dd6VarArr[b4], vxb.k7, null);
                if (b6 != 0) {
                    textViewArr[b4].setText(bm.V2(fi6.H(',', "StarRatingLevelNegativeYou", (int) j2)));
                } else {
                    TextView textView = textViewArr[b4];
                    Object[] objArr = new Object[1];
                    objArr[b4] = ri3.k(wkc.t0, a());
                    textView.setText(bm.V2(fi6.a0(null, null, 2131744732, objArr)));
                }
                iy0Var = iy0Var2;
                b = b4;
            }
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            String H3 = fi6.H(',', "StarRatingFuturePreview1", max);
            String H4 = fi6.H(',', "StarRatingFuturePreview2", (int) j5);
            CharSequence[] charSequenceArr2 = new CharSequence[3];
            charSequenceArr2[b] = H3;
            final byte b7 = 1;
            charSequenceArr2[1] = "\n";
            charSequenceArr2[2] = H4;
            spannableStringBuilder2.append(TextUtils.concat(charSequenceArr2));
            spannableStringBuilder2.append((CharSequence) " ");
            spannableStringBuilder2.append((CharSequence) bm.G2(bm.Q2(fi6.M0(2131744745, null), -1, 2, new Runnable() { // from class: jy8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b72 = b7;
                    lc7 lc7Var2 = lc7Var;
                    TLRPC.UserFull userFull2 = userFull;
                    LimitPreviewView limitPreviewView2 = limitPreviewView;
                    switch (b72) {
                        case 0:
                            RectF rectF = ProfileActivity.s7;
                            limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                            lc7Var2.a(Boolean.TRUE);
                            break;
                        default:
                            RectF rectF2 = ProfileActivity.s7;
                            limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                            lc7Var2.a(Boolean.FALSE);
                            break;
                    }
                }
            }, null), true));
            textViewArr[1].setOnClickListener(new View.OnClickListener() { // from class: ky8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b72 = b7;
                    lc7 lc7Var2 = lc7Var;
                    TLRPC.UserFull userFull2 = userFull;
                    LimitPreviewView limitPreviewView2 = limitPreviewView;
                    switch (b72) {
                        case 0:
                            RectF rectF = ProfileActivity.s7;
                            limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                            lc7Var2.a(Boolean.TRUE);
                            break;
                        default:
                            RectF rectF2 = ProfileActivity.s7;
                            limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                            lc7Var2.a(Boolean.FALSE);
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
        textView2.setText(fi6.M0(2131744727, null));
        textView2.setTextSize(1, 20.0f);
        int i7 = vxb.A6;
        xyb.X(textView2, i7, this.A0);
        linearLayout.addView(textView2, x2f.t(-1, -2, 17, 20, 0, 20, 6));
        TextView textView3 = new TextView(parentActivity);
        textView3.setGravity(17);
        if (userFull.id == wkc.h(this.currentAccount).e()) {
            textView3.setText(bm.V2(fi6.M0(2131744728, null)));
            i = 1;
        } else {
            i = 1;
            ms9.q(null, null, 2131744758, new Object[]{ri3.k(wkc.t0, a())}, textView3);
        }
        textView3.setTextSize(i, 14.0f);
        xyb.X(textView3, i7, this.A0);
        linearLayout.addView(textView3, x2f.t(-1, -2, 17, 20, 0, 20, 12));
        pt8 pt8Var = new pt8(parentActivity, this.A0);
        pt8Var.a.l(fi6.M0(2131744726, null), false);
        String M0 = fi6.M0(2131744761, null);
        int i8 = vxb.xi;
        pt8Var.b.setText(fi6.V(null, null, 2131744757, V1(M0, i8, this.A0)));
        pt8Var.d.setVisibility(8);
        ImageView imageView = pt8Var.c;
        imageView.setImageResource(R.drawable.menu_gift);
        rxb rxbVar2 = this.A0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        xyb.s(imageView, i7, rxbVar2, mode);
        linearLayout.addView(pt8Var, x2f.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
        pt8 pt8Var2 = new pt8(parentActivity, this.A0);
        pt8Var2.a.l(fi6.M0(2131744725, null), false);
        pt8Var2.b.setText(fi6.V(null, null, 2131744756, V1(fi6.M0(2131744761, null), i8, this.A0)));
        pt8Var2.d.setVisibility(8);
        ImageView imageView2 = pt8Var2.c;
        imageView2.setImageResource(R.drawable.menu_stars_gift);
        xyb.s(imageView2, i7, this.A0, mode);
        linearLayout.addView(pt8Var2, x2f.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
        pt8 pt8Var3 = new pt8(parentActivity, this.A0);
        pt8Var3.a.l(fi6.M0(2131744724, null), false);
        String M02 = fi6.M0(2131744759, null);
        int f = vxb.I.o() ? hp2.f(0.25f, vxb.u0(vxb.g6, this.A0), -16777216) : vxb.u0(vxb.s6, this.A0);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(M02);
        xz8 xz8Var = new xz8(9);
        xz8Var.w = M02;
        if (xz8Var.c != null) {
            xz8Var.c = null;
            xz8Var.a();
        }
        xz8Var.f = f;
        xz8Var.n = false;
        spannableStringBuilder3.setSpan(xz8Var, 0, spannableStringBuilder3.length(), 0);
        pt8Var3.b.setText(fi6.V(null, null, 2131744755, spannableStringBuilder3));
        pt8Var3.d.setVisibility(8);
        ImageView imageView3 = pt8Var3.c;
        imageView3.setImageResource(R.drawable.menu_refund);
        xyb.s(imageView3, i7, this.A0, mode);
        linearLayout.addView(pt8Var3, x2f.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
        o61 o61Var = new o61(this.A0, parentActivity, true);
        o61Var.setOnClickListener(new h00(iy0Var, (byte) 1));
        o61Var.i(p4b.g2(fi6.M0(2131743446, null)), false, true);
        linearLayout.addView(o61Var, x2f.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
        vy0 vy0Var2 = vy0Var;
        vy0Var2.N = linearLayout;
        vy0Var2.show();
    }

    @Override // fu5
    public final void P(boolean z, boolean z2) {
        di5 di5Var = this.h0;
        if (di5Var == null) {
            return;
        }
        di5Var.setProgress(0.0f);
    }

    public final void P1() {
        b5b b5bVar = this.T;
        if (b5bVar != null) {
            b5bVar.setVisibility(!this.o6 && this.u6);
        }
    }

    public final boolean P2(boolean[] zArr, boolean z, org.telegram.ui.ActionBar.e eVar, TLRPC.TL_error tL_error) {
        zArr[0] = false;
        if (tL_error == null || !"INVITE_REQUEST_SENT".equals(tL_error.text)) {
            return true;
        }
        ij7.s1(this.currentAccount).Z3.edit().putLong("dialog_join_requested_time_" + this.i1, System.currentTimeMillis()).commit();
        Activity parentActivity = getParentActivity();
        boolean z2 = bf2.T(this.F2) && !this.F2.megagroup;
        int i = t26.p1;
        t26.z0(parentActivity, this, m41.b0(this), z2);
        if (!z || this.P4 != -1) {
            q4();
            v09 v09Var = this.d;
            if (v09Var != null) {
                v09Var.f();
            }
        }
        if (eVar instanceof gw1) {
            ((gw1) eVar).Vb(false, true);
        }
        return false;
    }

    public final void P3() {
        Long l;
        if (this.k6 != null) {
            return;
        }
        y9a[] y9aVarArr = new y9a[1];
        Rect rect = bm.Q;
        ut1 ut1Var = this.f;
        if (ut1Var != null) {
            Drawable rightDrawable = ut1Var.getRightDrawable();
            ut1 ut1Var2 = this.f;
            if (rightDrawable == null) {
                rect.set(ut1Var2.getWidth() - 1, (this.f.getHeight() / 2) - 1, this.f.getWidth() + 1, (this.f.getHeight() / 2) + 1);
            } else {
                rect.set(ut1Var2.getRightDrawable().getBounds());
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
        int b = c4f.b(centerX - (min / 2), 0, point.x - min);
        nz8 nz8Var = new nz8(this, this, getParentActivity(), Integer.valueOf(Math.max(0, centerX - b)), this.F2 == null ? 0 : 9, this.A0, i, y9aVarArr);
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e1));
        if (X1 != null) {
            nz8Var.setExpireDateHint(ri3.g(X1.emoji_status));
        }
        Long l2 = this.F;
        if (l2 != null) {
            nz8Var.setSelected(l2);
        } else {
            om omVar = this.G;
            if (omVar != null) {
                Drawable drawable = omVar.f[0];
                if (drawable instanceof qm) {
                    l = Long.valueOf(((qm) drawable).h());
                    nz8Var.setSelected(l);
                }
            }
            l = null;
            nz8Var.setSelected(l);
        }
        nz8Var.setSaveState(3);
        nz8Var.y(this.G, this.f);
        oz8 oz8Var = new oz8(this, nz8Var);
        this.k6 = oz8Var;
        y9aVarArr[0] = oz8Var;
        int[] iArr = new int[2];
        ut1 ut1Var3 = this.f;
        if (ut1Var3 != null) {
            ut1Var3.getLocationOnScreen(iArr);
        }
        y9aVarArr[0].showAsDropDown(this.fragmentView, b, M, 51);
        y9aVarArr[0].a();
    }

    public final void Q1(int i) {
        boolean x0 = nsa.x0(this.O.getClosestTab());
        if (i == this.e7 && x0 == this.f7) {
            return;
        }
        this.e7 = i;
        this.f7 = x0;
        if (x0) {
            o61[] o61VarArr = this.C5;
            if (i > 0) {
                o61VarArr[0].i(fi6.G(i, "HideStoriesFromAlbum", new Object[0]), true, true);
                return;
            } else {
                o61VarArr[0].i(this.B5, true, true);
                return;
            }
        }
        if (i > 0 || !ij7.s1(this.currentAccount).l5()) {
            this.C5[0].i(fi6.G(i, "ArchiveStories", new Object[0]), true, true);
        } else {
            this.C5[0].i(this.A5, true, true);
        }
    }

    public final void Q2(TLRPC.User user, String str, boolean z, boolean z2) {
        mtb.c(getParentActivity(), this.currentAccount, a(), user, str, z, z2, this.A0);
    }

    public final void Q3() {
        int i = 0;
        this.O.L0.setReordering(false);
        sy8 sy8Var = this.O;
        iqa iqaVar = sy8Var.L0;
        if (sy8Var.y1 != null && iqaVar != null) {
            boolean p0 = sy8Var.p0();
            ArrayList arrayList = new ArrayList();
            ArrayList<Integer> tabIds = iqaVar.getTabIds();
            int size = tabIds.size();
            while (i < size) {
                Integer num = tabIds.get(i);
                i++;
                TLRPC.ProfileTab a0 = nsa.a0(num.intValue(), p0);
                if (a0 != null) {
                    arrayList.add(a0);
                }
            }
        }
        this.O.S1(true);
        this.E5.animate().translationY(bm.M(69.0f)).setDuration(180L).setInterpolator(f73.h).withEndAction(new nc6(this, (byte) 17)).start();
        m41.b0(this).Q(R.raw.contact_check, 36, "Tab order changed.").j();
    }

    @Override // gsa
    public final void R() {
        fsa fsaVar;
        sy8 sy8Var = this.O;
        if (sy8Var != null && (fsaVar = this.R) != null) {
            sy8Var.setNewMediaCounts(fsaVar.c);
        }
        if (this.d != null) {
            k4(false, false);
        }
        W();
        if (this.w2 != null) {
            resumeDelayedFragmentAnimation();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:211:0x03cd, code lost:
    
        if (bf2.q0(r1, ij7.s1(r1).j4.f(r2.id, r13)) != false) goto L166;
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
    public final void R1(boolean z) {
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
        gu5 gu5Var;
        sx8 sx8Var;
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
                if (this.g1 == 0 && bf2.w(1, M0)) {
                    S1(context);
                }
                if (bf2.T(M0)) {
                    if (this.q1) {
                        int i = this.currentAccount;
                        long j2 = this.g1;
                        if (!bf2.y(15, M0)) {
                            if (M0 != null && M0.forum) {
                            }
                        }
                        this.O0 = true;
                    } else if (bf2.N(M0) || (M0.megagroup && bf2.w(1, M0))) {
                        this.O0 = true;
                    }
                    if (this.v2 != null) {
                        if (bf2.w(14, M0) && this.v2.call == null) {
                            this.T0.e(15, R.drawable.msg_voicechat, (!M0.megagroup || M0.gigagroup) ? fi6.M0(2131744464, null) : fi6.M0(2131744462, null));
                            this.p1 = true;
                            if (!M0.megagroup || M0.gigagroup) {
                                z15 = false;
                                z12 = true;
                                chatFull2 = this.v2;
                                if ((!chatFull2.can_view_stats || chatFull2.can_view_revenue || chatFull2.can_view_stars_revenue || getMessagesController().O1().i(a())) && this.g1 == 0) {
                                    this.T0.e(19, R.drawable.msg_stats, fi6.M0(2131744452, null));
                                }
                                ze2 g1 = getMessagesController().g1(this.f1, false, null);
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
                        this.T0.e(19, R.drawable.msg_stats, fi6.M0(2131744452, null));
                        ze2 g12 = getMessagesController().g1(this.f1, false, null);
                        this.M0 = g12 == null;
                        if (g12 == null) {
                        }
                    } else {
                        z11 = false;
                        z12 = false;
                    }
                    getMessagesController().O1();
                    if (M0 == null || !bf2.R(M0) || (!M0.creator && ((tL_chatAdminRights2 = M0.admin_rights) == null || !tL_chatAdminRights2.post_stories))) {
                        getMessagesController().O1();
                        if (M0 != null && bf2.R(M0) && (M0.creator || ((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.edit_stories))) {
                            this.T0.e(39, R.drawable.msg_archive, fi6.M0(2131747452, null));
                        }
                        z13 = false;
                    } else {
                        this.T0.e(39, R.drawable.msg_archive, fi6.M0(2131747452, null));
                        z13 = true;
                    }
                    if (!M0.megagroup) {
                        if (bf2.t0(M0)) {
                            this.T0.e(10, R.drawable.msg_share, fi6.M0(2131752957, null));
                            z3 = !M0.creator;
                        } else {
                            z3 = false;
                        }
                        boolean z20 = o21.a;
                        if (getMessagesController().O3()) {
                            z14 = false;
                        } else {
                            a7b.v(this.currentAccount, false).U();
                            this.T0.e(38, R.drawable.msg_gift_premium, fi6.M0(2131746278, null));
                            fva fvaVar = this.T0;
                            TLRPC.ChatFull chatFull3 = this.v2;
                            fvaVar.Q(38, chatFull3 != null && chatFull3.stargifts_available);
                            z14 = true;
                        }
                        TLRPC.ChatFull chatFull4 = this.v2;
                        if (chatFull4 == null || chatFull4.linked_chat_id == 0) {
                            z6 = false;
                        } else {
                            this.T0.e(22, R.drawable.msg_discussion, fi6.M0(2131743110, null));
                            z6 = true;
                        }
                        if (this.g1 == 0) {
                            this.T0.e(14, R.drawable.msg_home, fi6.M0(2131754383, null));
                        }
                        TLRPC.Chat chat = this.F2;
                        if (chat.creator) {
                            this.T0.a(-1);
                            this.T0.e(7, R.drawable.msg_leave, fi6.M0(2131748722, null));
                            this.T0.e(45, R.drawable.msg_delete, fi6.M0(2131752390, null)).c(vxb.k7, vxb.j7);
                        } else if (chat.left || chat.kicked) {
                            z8 = z14;
                            z7 = z12;
                            z4 = z13;
                            z19 = false;
                            z5 = z11;
                        } else {
                            this.T0.e(7, R.drawable.msg_leave, fi6.M0(2131748722, null));
                        }
                        z8 = z14;
                        z7 = z12;
                        z4 = z13;
                        z19 = false;
                        z5 = z11;
                        z2 = true;
                        gu5Var = this.r0;
                        fva fvaVar2 = this.T0;
                        if (gu5Var == null) {
                        }
                        if (B2()) {
                        }
                        if (this.e1 != 0) {
                            c8 e = this.T0.e(24, R.drawable.msg_report, fi6.M0(2131745871, null));
                            int i2 = vxb.j7;
                            e.c(i2, i2);
                        }
                        if (z19) {
                            this.T0.e(31, R.drawable.msg_leave, fi6.M0(2131748461, null));
                        }
                        if (!this.q2) {
                        }
                        this.L0 = this.M0;
                        sx8Var = this.a0;
                        if (sx8Var == null) {
                        }
                        i4(z);
                        t4(z16);
                    }
                    TLRPC.ChatFull chatFull5 = this.v2;
                    if (chatFull5 == null || !chatFull5.participants_hidden || bf2.N(M0)) {
                        this.A1 = true;
                        this.T0.e(17, R.drawable.msg_search, fi6.M0(2131745397, null));
                    }
                    if (this.q1) {
                        int i3 = this.currentAccount;
                        long j3 = this.g1;
                        if (j3 != 1 && bf2.e(i3, M0, ij7.s1(i3).j4.f(M0.id, j3))) {
                            this.T0.e(23, R.drawable.msg_delete, fi6.J0(1, "DeleteTopics"));
                        }
                    }
                    if (this.g1 == 0) {
                        this.T0.e(14, R.drawable.msg_home, fi6.M0(2131754383, null));
                    }
                    if (M0.creator) {
                        this.T0.a(-1);
                        this.T0.e(7, R.drawable.msg_leave, fi6.M0(2131748709, null));
                        this.T0.e(45, R.drawable.msg_delete, fi6.M0(2131751489, null)).c(vxb.k7, vxb.j7);
                    } else if (M0.left || M0.kicked || this.q1) {
                        z7 = z12;
                        z4 = z13;
                        z3 = false;
                        z19 = false;
                        z6 = false;
                        z8 = false;
                        z5 = z11;
                    } else {
                        this.T0.e(7, R.drawable.msg_leave, fi6.M0(2131748709, null));
                    }
                    z7 = z12;
                    z4 = z13;
                    z3 = false;
                    z19 = false;
                    z6 = false;
                    z8 = false;
                    z5 = z11;
                    z2 = true;
                    gu5Var = this.r0;
                    fva fvaVar22 = this.T0;
                    if (gu5Var == null) {
                        fvaVar22.e(33, R.drawable.msg_openprofile, fi6.M0(2131745176, null));
                        this.T0.e(21, R.drawable.msg_gallery, fi6.M0(2131745569, null));
                        this.T0.e(35, R.drawable.msg_delete, fi6.M0(2131751557, null));
                    } else {
                        fvaVar22.e(21, R.drawable.msg_gallery, fi6.M0(2131745569, null));
                    }
                    if (B2()) {
                        this.T0.u(21);
                    }
                    if (this.e1 != 0 && !this.s2 && !this.s1) {
                        c8 e2 = this.T0.e(24, R.drawable.msg_report, fi6.M0(2131745871, null));
                        int i22 = vxb.j7;
                        e2.c(i22, i22);
                    }
                    if (z19 && !this.s1) {
                        this.T0.e(31, R.drawable.msg_leave, fi6.M0(2131748461, null));
                    }
                    if (!this.q2) {
                        this.T0.u(21);
                        this.T0.u(33);
                        this.T0.S(36);
                        this.T0.u(34);
                        this.T0.u(35);
                    }
                    this.L0 = this.M0;
                    sx8Var = this.a0;
                    if (sx8Var == null) {
                        sx8Var.G = true;
                        sx8Var.o(4, z3);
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
                                    if (bf2.c0(M02) || bf2.n0(M02)) {
                                        z16 = false;
                                        this.a0.o(0, true);
                                    } else if (!bf2.T(M02)) {
                                        z16 = false;
                                        this.a0.o(0, true);
                                    }
                                }
                                z16 = false;
                            }
                        }
                        sx8 sx8Var2 = this.a0;
                        if (sx8Var2.G) {
                            sx8Var2.G = z16;
                            sx8Var2.d();
                        }
                    } else {
                        z16 = false;
                    }
                    i4(z);
                    t4(z16);
                }
                if (this.v2 != null) {
                    if (bf2.w(14, M0) && this.v2.call == null) {
                        this.T0.e(15, R.drawable.msg_voicechat, fi6.M0(2131744462, null));
                        this.p1 = true;
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    ze2 g13 = getMessagesController().g1(this.f1, false, null);
                    this.M0 = g13 != null;
                    if (g13 != null || z10) {
                        z9 = true;
                        if (bf2.w(1, M0)) {
                            this.O0 = true;
                        }
                        if (!bf2.k0(M0) && !bf2.l0(M0) && ((chatFull = this.v2) == null || !chatFull.participants_hidden || bf2.N(M0))) {
                            this.A1 = true;
                            this.T0.e(17, R.drawable.msg_search, fi6.M0(2131745397, null));
                        }
                        if (this.g1 == 0) {
                            this.T0.e(14, R.drawable.msg_home, fi6.M0(2131754383, null));
                        }
                        this.T0.e(7, R.drawable.msg_leave, fi6.M0(2131751532, null));
                        z5 = z9;
                        z2 = true;
                        z3 = false;
                        z4 = false;
                    }
                }
                z9 = false;
                if (bf2.w(1, M0)) {
                }
                if (!bf2.k0(M0)) {
                    this.A1 = true;
                    this.T0.e(17, R.drawable.msg_search, fi6.M0(2131745397, null));
                }
                if (this.g1 == 0) {
                }
                this.T0.e(7, R.drawable.msg_leave, fi6.M0(2131751532, null));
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
            gu5Var = this.r0;
            fva fvaVar222 = this.T0;
            if (gu5Var == null) {
            }
            if (B2()) {
            }
            if (this.e1 != 0) {
            }
            if (z19) {
            }
            if (!this.q2) {
            }
            this.L0 = this.M0;
            sx8Var = this.a0;
            if (sx8Var == null) {
            }
            i4(z);
            t4(z16);
        }
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e1));
        if (X1 == null) {
            return;
        }
        if (klc.D(X1)) {
            if (this.s1) {
                sx8 sx8Var3 = this.a0;
                if (sx8Var3 != null) {
                    this.O0 = !(sx8Var3.F == 6);
                } else {
                    this.O0 = true;
                }
            }
            if (!this.J0) {
                this.T0.e(30, R.drawable.msg_edit, fi6.M0(2131751237, null));
                if (this.r0 != null) {
                    this.T0.e(36, R.drawable.msg_addphoto, fi6.M0(2131754385, null));
                }
            }
            this.V0 = this.T0.e(40, R.drawable.menu_profile_colors, fi6.M0(2131746322, null));
            W3();
            if (this.s1) {
                this.X0 = this.T0.e(43, R.drawable.menu_username_change, fi6.M0(2131746262, null));
                this.W0 = this.T0.e(42, R.drawable.msg_link2, fi6.M0(2131746321, null));
                j4();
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
                    S1(context);
                }
                if (!TextUtils.isEmpty(X1.phone)) {
                    this.T0.e(3, R.drawable.msg_share, fi6.M0(2131745095, null));
                }
                this.T0.e(2, R.drawable.msg_block, !this.k1 ? fi6.M0(2131753679, null) : fi6.M0(2131743469, null));
                this.T0.e(4, R.drawable.msg_edit, fi6.M0(2131751241, null));
                this.T0.e(5, R.drawable.msg_delete, fi6.M0(2131751511, null));
            } else if (ij7.K2(X1)) {
                if (this.k1) {
                    this.T0.e(2, R.drawable.msg_block, fi6.M0(2131743469, null));
                }
                this.T0.e(14, R.drawable.msg_home, fi6.M0(2131754383, null));
            } else if (a() != 489000) {
                if (this.E2 == null) {
                    S1(context);
                }
                this.T0.e(14, R.drawable.msg_home, fi6.M0(2131754383, null));
                boolean z21 = this.s2;
                fva fvaVar3 = this.T0;
                if (z21) {
                    fvaVar3.e(10, R.drawable.msg_share, fi6.M0(2131752957, null));
                    z17 = true;
                } else {
                    fvaVar3.e(1, R.drawable.msg_addcontact, fi6.M0(2131754446, null));
                    z17 = false;
                }
                if (!TextUtils.isEmpty(X1.phone)) {
                    this.T0.e(3, R.drawable.msg_share, fi6.M0(2131745095, null));
                }
                boolean z22 = this.s2;
                fva fvaVar4 = this.T0;
                if (z22) {
                    fvaVar4.e(44, R.drawable.menu_privacy_policy, fi6.M0(2131752988, null));
                    boolean y2 = y2();
                    fva fvaVar5 = this.T0;
                    if (y2) {
                        fvaVar5.S(44);
                    } else {
                        fvaVar5.u(44);
                    }
                    c8 e3 = this.T0.e(24, R.drawable.msg_report, fi6.M0(2131745871, null));
                    int i4 = vxb.j7;
                    e3.c(i4, i4);
                    boolean z23 = this.k1;
                    fva fvaVar6 = this.T0;
                    if (z23) {
                        fvaVar6.e(2, R.drawable.msg_retry, fi6.M0(2131752970, null));
                    } else {
                        fvaVar6.e(2, R.drawable.msg_block2, fi6.M0(2131751533, null)).c(i4, i4);
                    }
                } else {
                    fvaVar4.e(2, R.drawable.msg_block, !this.k1 ? fi6.M0(2131753679, null) : fi6.M0(2131743469, null));
                }
                if (!klc.z(X1) && !this.s2 && this.E2 == null && !this.k1) {
                    j = this.e1;
                    if (j != 333000 && j != 777000 && j != 42777) {
                        boolean z24 = o21.a;
                        if (!X1.self || X1.bot || ij7.K2(X1) || getMessagesController().O3()) {
                            z18 = false;
                        } else {
                            a7b.v(this.currentAccount, false).U();
                            this.T0.e(38, R.drawable.msg_gift_premium, fi6.M0(2131746279, null));
                            z18 = true;
                        }
                        if (getMessagesController().n4.w0.f && !ij7.K2(X1) && !klc.C(X1.id)) {
                            this.T0.e(48, R.drawable.ic_gram, fi6.M0(2131742550, null));
                        }
                        this.T0.e(20, R.drawable.msg_secret, fi6.M0(2131744472, null));
                        fva fvaVar7 = this.T0;
                        TL_account.RequirementToContact P2 = getMessagesController().P2(this.e1);
                        fvaVar7.Q(20, P2 != null || (P2 instanceof TL_account.requirementToContactEmpty));
                        if (this.w2 != null) {
                            this.T0.e(46, R.drawable.menu_share_off_24, fi6.M0(2131751387, null));
                            this.T0.e(47, R.drawable.menu_share_on_24, fi6.M0(2131751109, null));
                            TLRPC.UserFull userFull2 = this.w2;
                            boolean z25 = (userFull2.noforwards_my_enabled || userFull2.noforwards_peer_enabled) ? false : true;
                            this.T0.Q(46, z25);
                            this.T0.Q(47, !z25);
                        }
                        if (!this.s2 && getContactsController().g0.get(Long.valueOf(this.e1)) != null) {
                            this.T0.e(14, R.drawable.msg_home, fi6.M0(2131754383, null));
                        }
                        z19 = false;
                    }
                }
                z18 = false;
                if (!this.s2) {
                    this.T0.e(14, R.drawable.msg_home, fi6.M0(2131754383, null));
                }
                z19 = false;
            }
            z17 = false;
            if (!klc.z(X1)) {
                j = this.e1;
                if (j != 333000) {
                    boolean z242 = o21.a;
                    if (X1.self) {
                    }
                    z18 = false;
                    if (getMessagesController().n4.w0.f) {
                        this.T0.e(48, R.drawable.ic_gram, fi6.M0(2131742550, null));
                    }
                    this.T0.e(20, R.drawable.msg_secret, fi6.M0(2131744472, null));
                    fva fvaVar72 = this.T0;
                    TL_account.RequirementToContact P22 = getMessagesController().P2(this.e1);
                    fvaVar72.Q(20, P22 != null || (P22 instanceof TL_account.requirementToContactEmpty));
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
        gu5Var = this.r0;
        fva fvaVar2222 = this.T0;
        if (gu5Var == null) {
        }
        if (B2()) {
        }
        if (this.e1 != 0) {
        }
        if (z19) {
        }
        if (!this.q2) {
        }
        this.L0 = this.M0;
        sx8Var = this.a0;
        if (sx8Var == null) {
        }
        i4(z);
        t4(z16);
    }

    public final /* synthetic */ void R2() {
        ij7.s1(this.currentAccount).j0(null);
        this.V.I(0);
        this.W.I(0);
    }

    public final void R3() {
        if (!this.q2) {
            fz8 fz8Var = this.r;
            if (fz8Var != null) {
                Object tag = fz8Var.getTag();
                boolean z = tag instanceof Integer;
                fz8 fz8Var2 = this.r;
                if (z) {
                    fz8Var2.setTextColor(G1(vxb.u0(((Integer) tag).intValue(), this.A0), Boolean.valueOf(this.K0[0])));
                } else {
                    fz8Var2.setTextColor(G1(vxb.u0(vxb.v8, this.A0), Boolean.TRUE));
                }
            }
            Drawable drawable = this.x;
            if (drawable != null) {
                drawable.setColorFilter(this.F6 != null ? -1 : vxb.u0(vxb.ad, this.A0), PorterDuff.Mode.MULTIPLY);
            }
            s2a s2aVar = this.L;
            if (s2aVar != null) {
                s2aVar.b(vxb.u0(vxb.b8, this.A0));
            }
            ut1 ut1Var = this.f;
            if (ut1Var != null) {
                ut1Var.setTextColor(vxb.u0(vxb.ei, this.A0));
            }
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null) {
                aVar.L(this.F6 == null ? vxb.u0(vxb.p8, this.A0) : -1, false);
                this.actionBar.K(this.F6 != null ? 553648127 : vxb.u0(vxb.Z7, this.A0), false);
            }
        }
        X3();
        x4();
    }

    public final void S1(Context context) {
        int i;
        this.a1 = new j80(context, this.T0.getPopupLayout().getSwipeBack(), new ty8(this), false, 0, this.A0);
        if (this.i1 > 0 || this.e1 > 0) {
            int u0 = vxb.u0(vxb.h6, this.A0);
            j80 j80Var = this.a1;
            dd6 dd6Var = (dd6) j80Var.e;
            if (dd6Var != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) fi6.M0(2131753834, null));
                spannableStringBuilder.append((CharSequence) "\n\n");
                spannableStringBuilder.append((CharSequence) bm.N2(fi6.M0(2131753833, null), u0, new uz(j80Var, (byte) 7)));
                dd6Var.setText(spannableStringBuilder);
            }
        }
        TLRPC.UserFull userFull = this.w2;
        if (userFull == null) {
            TLRPC.ChatFull chatFull = this.v2;
            i = chatFull != null ? chatFull.ttl_period : 0;
        } else {
            i = userFull.ttl_period;
        }
        r2c a = r2c.a(i);
        this.t0 = a;
        this.Z0 = this.T0.i(0, a, fi6.M0(2131753832, null), (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.a1.b);
        this.T0.a(-1);
        T3();
    }

    public final void S2(TLRPC.User user) {
        if (this.a4 >= 0) {
            if (this.N4 == -1) {
                q4();
                this.d.f();
            } else {
                k4(false, false);
            }
        }
        if (this.N4 == -1) {
            if (this.o2 || bm.R1()) {
                this.a.setPadding(0, o2(), 0, 0);
                this.k2.cancel();
                float[] fArr = this.n2;
                fArr[0] = 1.0f;
                fArr[1] = 0.0f;
                z3(1.0f);
                this.Q1 = o2();
            } else {
                int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? bm.m : 0);
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.a.getMeasuredWidth(), TLObject.FLAG_30);
                int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(this.a.getMeasuredHeight(), 0);
                int i = 0;
                int i2 = 0;
                while (true) {
                    v09 v09Var = this.d;
                    if (i >= v09Var.f.O2) {
                        break;
                    }
                    bh9 a = v09Var.a(null, v09Var.d(i));
                    View view = a.a;
                    this.d.t(a, i);
                    view.measure(makeMeasureSpec, makeMeasureSpec2);
                    i2 += view.getMeasuredHeight();
                    i++;
                }
                int max = Math.max(0, this.fragmentView.getMeasuredHeight() - ((o2() + i2) + currentActionBarHeight));
                uy8 uy8Var = this.a;
                uy8Var.setPadding(0, uy8Var.getPaddingTop(), 0, max);
            }
        }
        this.M.m(this.i1, user, 8);
    }

    public final void S3() {
        q86 q86Var;
        if (this.a0 == null || this.r == null) {
            return;
        }
        int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? bm.m : 0);
        sx8 sx8Var = this.a0;
        boolean z = this.G1;
        sx8Var.e = z;
        if (z && this.J1 == 2 && (q86Var = this.Y) != null) {
            this.a0.f = this.Y.getY() + (this.Y.getScaleY() * q86Var.getHeight());
            this.a0.setAlpha(this.T1);
            sx8 sx8Var2 = this.a0;
            float measuredWidth = this.a.getMeasuredWidth();
            sx8Var2.x = bm.M(74.0f);
            sx8Var2.setTranslationY(measuredWidth);
            sx8Var2.invalidate();
        } else {
            sx8Var.f = -1.0f;
            float f = currentActionBarHeight;
            float M = (this.Q1 + f) - bm.M((this.L4 || this.M4) ? 25.0f : 0.0f);
            float min = Math.min(bm.M(74.0f), M - f);
            sx8 sx8Var3 = this.a0;
            sx8Var3.x = min;
            sx8Var3.setTranslationY(M - min);
            sx8Var3.invalidate();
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

    public final void T1() {
        if (this.fragmentView == null || !this.N6 || this.z2 == null || getParentActivity() == null) {
            return;
        }
        p19 p19Var = this.Z6;
        if (p19Var != null) {
            p19Var.b(this.z2);
            this.Z6.invalidate();
        } else {
            p19 p19Var2 = new p19(this, this.z2);
            this.Z6 = p19Var2;
            ((FrameLayout) this.fragmentView).addView(p19Var2, x2f.e(-1, -1, 55));
        }
    }

    public final void T2(ValueAnimator valueAnimator, float f, boolean z) {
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
        Z2(true);
        this.a.setAlpha(f2);
        this.b.setAlpha(1.0f - this.V1);
        this.b.setScaleX((this.V1 * 0.05f) + 1.0f);
        this.b.setScaleY((this.V1 * 0.05f) + 1.0f);
        this.P.setAlpha(1.0f - f2);
        this.Y.setAlpha(f2);
        this.f0.setAlpha(f2);
        gz8 gz8Var = this.v0;
        if (gz8Var != null) {
            gz8Var.setAlpha(f2);
        }
        this.f.setAlpha(f2);
        this.r.setAlpha(this.o6 ? 0.0f : f2);
        this.U0.getSearchField().setAlpha(f3);
        if (z && this.V1 < 0.7f) {
            fva fvaVar = this.U0;
            if (fvaVar.G.getWidth() != 0 && !fvaVar.e.isFocused()) {
                fvaVar.e.requestFocus();
                bm.H3(fvaVar.e);
            }
        }
        this.U0.getSearchContainer().setVisibility(this.V1 < 0.5f ? 0 : 8);
        int i = this.V1 > 0.5f ? 0 : 8;
        fva fvaVar2 = this.T0;
        if (fvaVar2 != null) {
            fvaVar2.setVisibility(i);
            this.T0.setAlpha(f2);
        }
        this.U0.setVisibility(i);
        this.actionBar.G(this.V1 < 0.5f);
        fva fvaVar3 = this.T0;
        if (fvaVar3 != null) {
            fvaVar3.setAlpha(f2);
        }
        this.U0.setAlpha(f2);
        this.d1.invalidate();
        this.fragmentView.invalidate();
    }

    public final void T3() {
        if (this.Z0 == null || this.a1 == null) {
            return;
        }
        TLRPC.UserFull userFull = this.w2;
        int i = (userFull == null && this.v2 == null) ? 0 : userFull != null ? userFull.ttl_period : this.v2.ttl_period;
        this.t0.b(i);
        this.a1.u(i);
    }

    public final void U1(Context context) {
        yua yuaVar = this.simpleActionBar;
        if (yuaVar != null) {
            bm.E2(yuaVar);
        }
        tz8 tz8Var = new tz8(this, context, this.A0);
        this.simpleActionBar = tz8Var;
        tz8Var.setTitlesAlpha(0.0f);
        if (!this.r5 && !this.J0 && this.J1 != 0 && this.M1 && !this.N1) {
            this.simpleActionBar.setAlpha(0.0f);
        }
        this.simpleActionBar.setOccupyStatusBar(this.actionBar.getOccupyStatusBar());
        this.simpleActionBar.setMenuOverlayProvider(new gh0(this, (byte) 5));
        boolean z = this.J0;
        yua yuaVar2 = this.simpleActionBar;
        if (z) {
            yuaVar2.setBackButtonImage(R.drawable.outline_header_qr_24);
            this.simpleActionBar.setBackButtonContentDescription(fi6.M0(2131746142, null));
        } else {
            yuaVar2.setBackButtonImage(R.drawable.ic_ab_back);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new lw8(this, (byte) 3));
        if (this.J0) {
            return;
        }
        View backButton = this.simpleActionBar.getBackButton();
        backButton.setOnLongClickListener(new v0(this, backButton, (byte) 9));
    }

    public final void U2() {
        bc7.b(getParentActivity(), this.currentAccount, a(), true, null, new nc6(this, (byte) 18), this.A0);
    }

    public final void U3() {
        if (this.y5 != null) {
            sy8 sy8Var = this.O;
            boolean z = ((sy8Var == null || !sy8Var.isAttachedToWindow()) ? (float) bm.M(72.0f) : ((float) bm.M(232.0f)) - (((float) this.a.getMeasuredHeight()) - this.O.getY())) <= 0.0f;
            on0 on0Var = this.j6;
            on0Var.a(z, true);
            float f = on0Var.e;
            this.y5.setTranslationY(bm.X1(f, bm.M(60.0f), 0));
            this.y5.setAlpha(f);
            this.y5.setVisibility(f <= 0.0f ? 4 : 0);
            e41 e41Var = e41.x;
            if (e41Var != null) {
                e41Var.l();
            }
        }
    }

    @Override // fu5
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        bm.f3(new nj1((org.telegram.ui.ActionBar.e) this, inputFile, inputFile2, videoSize, photoSize2, photoSize, d, str, (byte) 5));
    }

    public final void V2(TLRPC.EmojiStatus emojiStatus, TLRPC.User user, ut1 ut1Var) {
        qt5 b;
        String str;
        if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            v11.u(getParentActivity(), "https://" + getMessagesController().P2 + "/nft/" + ((TLRPC.TL_emojiStatusCollectible) emojiStatus).slug);
            return;
        }
        bu8 bu8Var = new bu8(this, this.currentAccount, user, null, null, this.A0);
        ut1Var.getLocationOnScreen(new int[2]);
        bu8Var.m2 = ut1Var.j0;
        bu8Var.n2 = ut1Var.k0;
        bu8Var.q2 = ut1Var.getScaleX();
        bu8Var.o2 = ut1Var.getLeft();
        bu8Var.p2 = ut1Var.getTop();
        bu8Var.r2 = ut1Var;
        Drawable rightDrawable = ut1Var.getRightDrawable();
        om omVar = this.G;
        if (rightDrawable == omVar && omVar != null) {
            Drawable drawable = omVar.f[0];
            if (drawable instanceof qm) {
                bu8Var.q2 *= 0.98f;
                TLRPC.Document document = ((qm) drawable).e;
                if (document != null) {
                    mf0 mf0Var = new mf0(getParentActivity());
                    aqb d = is3.d(document.thumbs, vxb.g6, 0.2f, false);
                    TLRPC.PhotoSize x = uf4.x(document.thumbs, 90, false, null, false);
                    if ("video/webm".equals(document.mime_type)) {
                        b = qt5.b(document);
                        if (d != null) {
                            d.e = 512;
                            d.f = 512;
                        }
                        str = "160_160_g";
                    } else {
                        if (d != null && xa7.M2(document, false)) {
                            d.e = 512;
                            d.f = 512;
                        }
                        b = qt5.b(document);
                        str = "160_160";
                    }
                    qt5 qt5Var = b;
                    String str2 = str;
                    mf0Var.setLayerNum(7);
                    mf0Var.setRoundRadius(bm.M(4.0f));
                    mf0Var.k(qt5Var, str2, qt5.c(x, document), "140_140", d, document);
                    if (((qm) this.G.f[0]).c()) {
                        mf0Var.setColorFilter(new PorterDuffColorFilter(vxb.u0(vxb.p6, this.A0), PorterDuff.Mode.SRC_IN));
                        bu8Var.t2 = xa7.j1(document);
                    } else {
                        bu8Var.t2 = xa7.j1(document);
                    }
                    bu8Var.s2 = mf0Var;
                    bu8Var.v2 = true;
                }
            }
        }
        showDialog(bu8Var);
    }

    public final void V3() {
        sm5 sm5Var = this.a7;
        if (sm5Var != null) {
            sm5Var.p(0.0f, (this.f.getScaleX() * this.f.getRightDrawableX()) + this.f.getX() + (-sm5Var.getPaddingLeft()));
            float V1 = bm.V1(this.m2, this.n2);
            this.a7.setTranslationY(((this.f.getY() + (-r2.getPaddingBottom())) - bm.M(24.0f)) + bm.X1(V1, bm.M(6.0f), -bm.M(12.0f)));
            this.a7.i(hp2.f(V1, this.b7, 1342177280));
            boolean z = this.Q1 >= ((float) bm.M(82.0f));
            Boolean bool = this.c7;
            if (bool == null || bool.booleanValue() != z) {
                ViewPropertyAnimator animate = this.a7.animate();
                this.c7 = Boolean.valueOf(z);
                zs8.u(animate.alpha(z ? 1.0f : 0.0f), f73.g, 200L);
            }
        }
    }

    @Override // ara
    public final void W() {
        int i;
        int i2;
        sy8 sy8Var = this.O;
        if (sy8Var == null || this.r == null) {
            return;
        }
        int closestTab = sy8Var.getClosestTab();
        int[] iArr = this.R.c;
        if (closestTab == 0) {
            if (iArr[7] <= 0 && iArr[6] <= 0) {
                int i3 = iArr[0];
                if (i3 <= 0) {
                    I3(fi6.M0(2131745043, null));
                    return;
                } else {
                    I3(fi6.G(i3, "Media", new Object[0]));
                    return;
                }
            }
            if (this.O.getPhotosVideosTypeFilter() == 1 || iArr[7] <= 0) {
                I3(fi6.G(iArr[6], "Photos", new Object[0]));
                return;
            }
            if (this.O.getPhotosVideosTypeFilter() == 2 || (i2 = iArr[6]) <= 0) {
                I3(fi6.G(iArr[7], "Videos", new Object[0]));
                return;
            }
            I3(fi6.G(i2, "Photos", new Object[0]) + ", " + fi6.G(iArr[7], "Videos", new Object[0]));
            return;
        }
        if (closestTab == 1) {
            int i4 = iArr[1];
            if (i4 <= 0) {
                I3(fi6.M0(2131750785, null));
                return;
            } else {
                I3(fi6.G(i4, "Files", new Object[0]));
                return;
            }
        }
        if (closestTab == 2) {
            int i5 = iArr[2];
            if (i5 <= 0) {
                I3(fi6.M0(2131743078, null));
                return;
            } else {
                I3(fi6.G(i5, "Voice", new Object[0]));
                return;
            }
        }
        if (closestTab == 3) {
            int i6 = iArr[3];
            if (i6 <= 0) {
                I3(fi6.M0(2131745045, null));
                return;
            } else {
                I3(fi6.G(i6, "Links", new Object[0]));
                return;
            }
        }
        if (closestTab == 4) {
            int i7 = iArr[4];
            if (i7 <= 0) {
                I3(fi6.M0(2131748030, null));
                return;
            } else {
                I3(fi6.G(i7, "MusicFiles", new Object[0]));
                return;
            }
        }
        if (closestTab == 5) {
            int i8 = iArr[5];
            if (i8 <= 0) {
                I3(fi6.M0(2131754875, null));
                return;
            } else {
                I3(fi6.G(i8, "GIFs", new Object[0]));
                return;
            }
        }
        if (closestTab == 6) {
            I3(fi6.G(this.w2.common_chats_count, "CommonGroups", new Object[0]));
            return;
        }
        if (closestTab == 7) {
            I3(this.r.getText());
            return;
        }
        if (closestTab == 8 || nsa.x0(closestTab)) {
            boolean z = this.s2;
            sy8 sy8Var2 = this.O;
            if (z) {
                I3(sy8Var2.Q(false));
                return;
            } else if (sy8Var2.Y(closestTab) > 0) {
                I3(fi6.G(this.O.Y(closestTab), "ProfileStoriesCount", new Object[0]));
                return;
            } else {
                I3(fi6.M0(2131746267, null));
                return;
            }
        }
        if (closestTab == 13) {
            I3(this.O.Q(true));
            return;
        }
        if (closestTab == 9) {
            I3(fi6.G(this.O.Y(closestTab), "ProfileStoriesArchiveCount", new Object[0]));
            return;
        }
        if (closestTab == 10) {
            ii7 L0 = ij7.s1(this.currentAccount).L0(a());
            I3(fi6.G(L0 == null ? 0 : L0.b.size() + L0.c, this.s2 ? "Bots" : "Channels", new Object[0]));
            return;
        }
        if (closestTab != 12) {
            if (closestTab == 14) {
                ipa ipaVar = this.O.b0;
                I3(fi6.H(',', "ProfileGiftsCount", ipaVar != null ? ipaVar.getGiftsCount() : 0));
                return;
            } else {
                if (closestTab == 15) {
                    int i9 = iArr[8];
                    if (i9 <= 0) {
                        I3(fi6.M0(2131745037, null));
                        return;
                    } else {
                        I3(fi6.H(',', "ProfilePollsCount", i9));
                        return;
                    }
                }
                return;
            }
        }
        h2a F1 = getMessagesController().F1();
        long a = a();
        ArrayList arrayList = F1.j;
        int i10 = 0;
        while (true) {
            if (i10 >= arrayList.size()) {
                i = 0;
                break;
            }
            g2a g2aVar = (g2a) arrayList.get(i10);
            if (g2aVar.a == a) {
                i = g2aVar.e;
                break;
            }
            i10++;
        }
        I3(fi6.G(Math.max(1, i), "SavedMessagesCount", new Object[0]));
    }

    public final void W1(float f) {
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
        ofFloat.addUpdateListener(new wx8(this, (byte) 4));
        this.I6.playTogether(arrayList);
        this.I6.setDuration(z ? 150L : 220L);
        if (!z) {
            this.I6.addListener(new iz8(this, (byte) 7));
        }
        this.I6.start();
    }

    public final void W2(boolean z) {
        boolean c0 = bf2.c0(this.F2);
        TLRPC.Chat chat = this.F2;
        dk.r(this, false, chat, null, false, c0 || z || (chat != null && chat.creator), z, !c0, new tx8(this, (byte) 12));
    }

    public final void W3() {
        if (getParentActivity() == null || this.V0 == null) {
            return;
        }
        if (getUserConfig().p()) {
            this.V0.setIcon(R.drawable.menu_profile_colors);
            return;
        }
        Drawable drawable = getParentActivity().getDrawable(R.drawable.menu_profile_colors_locked);
        drawable.setColorFilter(new PorterDuffColorFilter(vxb.u0(vxb.z8, this.A0), PorterDuff.Mode.SRC_IN));
        this.p7 = drawable;
        Drawable drawable2 = getParentActivity().getDrawable(R.drawable.msg_gallery_locked2);
        drawable2.setColorFilter(new PorterDuffColorFilter(hp2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
        this.V0.setIcon(new qd8(drawable, drawable2, bm.M(1.0f), -bm.M(1.0f)));
    }

    public final void X1(Canvas canvas, ag9 ag9Var, RectF rectF, float f, float f2, float f3) {
        Canvas canvas2;
        float f4;
        float f5;
        RectF rectF2;
        float g2 = g2();
        if (g2 < 1.0f) {
            f5 = f2;
            ag9.U0(canvas, rectF, f, f5, (1.0f - g2) * f3, this.A0);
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
        if (g2 <= 0.0f || this.fragmentView == null) {
            return;
        }
        View view = ag9Var;
        float f7 = 0.0f;
        while (view != null && view != this.fragmentView) {
            f6 += view.getX() - view.getScrollX();
            f7 += view.getY() - view.getScrollY();
            view = view.getParent() instanceof View ? (View) view.getParent() : null;
        }
        float f8 = f3 * g2;
        float scrollX = f6 + ag9Var.getScrollX();
        float scrollY = f7 + ag9Var.getScrollY();
        k19 k19Var = this.G5;
        Matrix matrix = k19Var.g;
        f55 f55Var = k19Var.h;
        if (k19Var.b != null) {
            matrix.set(k19Var.f);
            matrix.postTranslate(-scrollX, -scrollY);
            f55Var.d(matrix);
            f55Var.a(f4, f5, f8, canvas2, rectF2);
        }
    }

    public final void X3() {
        Y3(this.E6);
    }

    @Override // ara
    public final boolean Y() {
        return this.A1;
    }

    public final void Y1(int i, View view) {
        q06 K = q06.K(this, view);
        K.Z(this.a.b1(view, false));
        K.w = false;
        K.l(R.drawable.msg_copy, fi6.M0(2131751726, null), new nc6(this, (byte) 5), this.w2 != null);
        K.b(R.drawable.msg_edit, fi6.M0(2131751294, null), new nc6(this, (byte) 6), false);
        K.b(R.drawable.msg_delete, fi6.M0(2131745963, null), new gi7((Object) this, i, (byte) 12), true);
        K.c0();
    }

    public final boolean Y2() {
        return getMessagesController().O1().J(a()) && !this.q1;
    }

    public final void Y3(float f) {
        int T0;
        xi7 xi7Var = this.F6;
        if (xi7Var != null) {
            T0 = hp2.f(0.25f, xi7Var.m(vxb.I.o()), -1);
        } else {
            T0 = bm.T0(this.n6, 1.0f, vxb.u0(vxb.ii, this.A0), vxb.u0(vxb.xj, this.A0));
        }
        int i = vxb.xj;
        int f2 = hp2.f(this.K5, vxb.u0(i, this.A0), -1);
        int f3 = hp2.f(Math.max(this.n6, this.U5), hp2.f(f, T0, -1), f2);
        om omVar = this.G;
        if (omVar != null) {
            omVar.k(Integer.valueOf(f3));
        }
        om omVar2 = this.H;
        if (omVar2 != null) {
            omVar2.k(Integer.valueOf(hp2.f(this.n6, hp2.f(f, T0, -1711276033), vxb.u0(i, this.A0))));
        }
        this.e0.setColor(f3);
        this.E6 = f;
    }

    public final boolean Z1(final int i, View view) {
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
                String M0 = fi6.M0(2131751726, null);
                String M02 = fi6.M0(2131743750, null);
                if (i == this.L3 || i == this.K3 || i == this.X2) {
                    str = userFull.about;
                    if (i == this.X2) {
                        M02 = fi6.M0(2131753707, null);
                    }
                } else if (i == this.P3) {
                    str = e28.l0(this.currentAccount, f, userFull.business_work_hours);
                    M0 = fi6.M0(2131746307, null);
                    M02 = fi6.M0(2131752736, null);
                } else if (i == this.Q3) {
                    str = userFull.business_location.address;
                    M0 = fi6.M0(2131746302, null);
                    M02 = fi6.M0(2131752668, null);
                } else if (i == this.M3) {
                    str = klc.p(f);
                    if (str != null) {
                        str = "@".concat(str);
                    }
                    M0 = fi6.M0(2131746320, null);
                    M02 = fi6.M0(2131743223, null);
                } else if (i == this.H3) {
                    str = f.phone;
                    M02 = fi6.M0(2131746937, null);
                } else if (i == this.V2) {
                    str = UserInfoActivity.e0(this.w2.birthday);
                    M02 = fi6.M0(2131753702, null);
                } else {
                    str = null;
                }
                q06 K = q06.K(this, view);
                K.Z(this.a.b1(view, false));
                K.w = false;
                K.i = (byte) 3;
                if (i == this.Q3 && (tL_businessLocation = userFull.business_location) != null) {
                    if (tL_businessLocation.geo_point != null) {
                        K.b(R.drawable.msg_view_file, fi6.M0(2131746298, null), new nc6(this, (byte) 7), false);
                    }
                    K.b(R.drawable.msg_map, fi6.M0(2131746300, null), new nc6(this, (byte) 9), false);
                }
                if (str != null) {
                    K.b(R.drawable.msg_copy, M0, new ra8((Object) this, (Object) str, (Object) M02, (byte) 16), false);
                }
                final byte b2 = 1;
                if (i == this.P3) {
                    K.b(R.drawable.msg_edit, fi6.M0(2131746306, null), new nc6(this, (byte) 10), false);
                    K.b(R.drawable.msg_delete, fi6.M0(2131746305, null), new Runnable(this) { // from class: by8
                        public final /* synthetic */ ProfileActivity b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b;
                            final int i2 = i;
                            final TLRPC.UserFull userFull2 = userFull;
                            final ProfileActivity profileActivity = this.b;
                            switch (b3) {
                                case 0:
                                    RectF rectF = ProfileActivity.s7;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M03 = fi6.M0(2131752737, null);
                                    de deVar = alertDialog$Builder.a;
                                    deVar.S = M03;
                                    deVar.U = fi6.M0(2131752738, null);
                                    final byte b4 = 1;
                                    alertDialog$Builder.j(fi6.M0(2131745963, null), new vd() { // from class: ey8
                                        @Override // vd
                                        public final void o(de deVar2, int i3) {
                                            byte b5 = b4;
                                            int i4 = i2;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b5) {
                                                case 0:
                                                    RectF rectF2 = ProfileActivity.s7;
                                                    TL_account.updateBusinessLocation updatebusinesslocation = new TL_account.updateBusinessLocation();
                                                    userFull3.business_location = null;
                                                    userFull3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinesslocation, new fy8(profileActivity2, (byte) 2));
                                                    profileActivity2.q4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().o2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF3 = ProfileActivity.s7;
                                                    TL_account.updateBusinessWorkHours updatebusinessworkhours = new TL_account.updateBusinessWorkHours();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinessworkhours, new fy8(profileActivity2, (byte) 1));
                                                    profileActivity2.q4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().o2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                                    profileActivity.showDialog(deVar);
                                    break;
                                default:
                                    RectF rectF2 = ProfileActivity.s7;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = fi6.M0(2131752669, null);
                                    de deVar2 = alertDialog$Builder2.a;
                                    deVar2.S = M04;
                                    deVar2.U = fi6.M0(2131752670, null);
                                    final byte b5 = 0;
                                    alertDialog$Builder2.j(fi6.M0(2131745963, null), new vd() { // from class: ey8
                                        @Override // vd
                                        public final void o(de deVar22, int i3) {
                                            byte b52 = b5;
                                            int i4 = i2;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b52) {
                                                case 0:
                                                    RectF rectF22 = ProfileActivity.s7;
                                                    TL_account.updateBusinessLocation updatebusinesslocation = new TL_account.updateBusinessLocation();
                                                    userFull3.business_location = null;
                                                    userFull3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinesslocation, new fy8(profileActivity2, (byte) 2));
                                                    profileActivity2.q4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().o2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF3 = ProfileActivity.s7;
                                                    TL_account.updateBusinessWorkHours updatebusinessworkhours = new TL_account.updateBusinessWorkHours();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinessworkhours, new fy8(profileActivity2, (byte) 1));
                                                    profileActivity2.q4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().o2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(fi6.M0(2131752564, null), null);
                                    profileActivity.showDialog(deVar2);
                                    break;
                            }
                        }
                    }, true);
                } else if (i == this.Q3) {
                    K.b(R.drawable.msg_edit, fi6.M0(2131746301, null), new nc6(this, (byte) 11), false);
                    K.b(R.drawable.msg_delete, fi6.M0(2131746299, null), new Runnable(this) { // from class: by8
                        public final /* synthetic */ ProfileActivity b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            final int i2 = i;
                            final TLRPC.UserFull userFull2 = userFull;
                            final ProfileActivity profileActivity = this.b;
                            switch (b3) {
                                case 0:
                                    RectF rectF = ProfileActivity.s7;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M03 = fi6.M0(2131752737, null);
                                    de deVar = alertDialog$Builder.a;
                                    deVar.S = M03;
                                    deVar.U = fi6.M0(2131752738, null);
                                    final byte b4 = 1;
                                    alertDialog$Builder.j(fi6.M0(2131745963, null), new vd() { // from class: ey8
                                        @Override // vd
                                        public final void o(de deVar22, int i3) {
                                            byte b52 = b4;
                                            int i4 = i2;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b52) {
                                                case 0:
                                                    RectF rectF22 = ProfileActivity.s7;
                                                    TL_account.updateBusinessLocation updatebusinesslocation = new TL_account.updateBusinessLocation();
                                                    userFull3.business_location = null;
                                                    userFull3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinesslocation, new fy8(profileActivity2, (byte) 2));
                                                    profileActivity2.q4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().o2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF3 = ProfileActivity.s7;
                                                    TL_account.updateBusinessWorkHours updatebusinessworkhours = new TL_account.updateBusinessWorkHours();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinessworkhours, new fy8(profileActivity2, (byte) 1));
                                                    profileActivity2.q4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().o2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                                    profileActivity.showDialog(deVar);
                                    break;
                                default:
                                    RectF rectF2 = ProfileActivity.s7;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = fi6.M0(2131752669, null);
                                    de deVar2 = alertDialog$Builder2.a;
                                    deVar2.S = M04;
                                    deVar2.U = fi6.M0(2131752670, null);
                                    final byte b5 = 0;
                                    alertDialog$Builder2.j(fi6.M0(2131745963, null), new vd() { // from class: ey8
                                        @Override // vd
                                        public final void o(de deVar22, int i3) {
                                            byte b52 = b5;
                                            int i4 = i2;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b52) {
                                                case 0:
                                                    RectF rectF22 = ProfileActivity.s7;
                                                    TL_account.updateBusinessLocation updatebusinesslocation = new TL_account.updateBusinessLocation();
                                                    userFull3.business_location = null;
                                                    userFull3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinesslocation, new fy8(profileActivity2, (byte) 2));
                                                    profileActivity2.q4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().o2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF3 = ProfileActivity.s7;
                                                    TL_account.updateBusinessWorkHours updatebusinessworkhours = new TL_account.updateBusinessWorkHours();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinessworkhours, new fy8(profileActivity2, (byte) 1));
                                                    profileActivity2.q4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().o2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(fi6.M0(2131752564, null), null);
                                    profileActivity.showDialog(deVar2);
                                    break;
                            }
                        }
                    }, true);
                } else if (i == this.M3) {
                    K.b(R.drawable.msg_edit, fi6.M0(2131746262, null), new nc6(this, (byte) 12), false);
                } else if (i == this.L3 || i == this.K3 || i == this.X2) {
                    K.b(R.drawable.msg_edit, fi6.M0(2131746319, null), new nc6(this, (byte) 13), false);
                } else if (i == this.H3) {
                    K.b(R.drawable.menu_storage_path, fi6.M0(2131746288, null), new nc6(this, (byte) 14), false);
                } else if (i == this.V2) {
                    K.b(R.drawable.msg_edit, fi6.M0(2131746367, null), new Runnable(this) { // from class: ay8
                        public final /* synthetic */ ProfileActivity b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b;
                            final TLRPC.UserFull userFull2 = userFull;
                            final ProfileActivity profileActivity = this.b;
                            switch (b3) {
                                case 0:
                                    RectF rectF = ProfileActivity.s7;
                                    profileActivity.showDialog((vy0) dk.l(profileActivity.getParentActivity(), fi6.M0(2131751197, null), fi6.M0(2131751202, null), userFull2.birthday, new j85(profileActivity, userFull2, (byte) 23), new nc6(profileActivity, (byte) 15), false, false, profileActivity.A0).a);
                                    break;
                                case 1:
                                    RectF rectF2 = ProfileActivity.s7;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M03 = fi6.M0(2131753703, null);
                                    de deVar = alertDialog$Builder.a;
                                    deVar.S = M03;
                                    deVar.U = fi6.M0(2131753704, null);
                                    final byte b4 = 1;
                                    alertDialog$Builder.j(fi6.M0(2131745963, null), new vd() { // from class: dy8
                                        @Override // vd
                                        public final void o(de deVar2, int i2) {
                                            byte b5 = b4;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b5) {
                                                case 0:
                                                    RectF rectF3 = ProfileActivity.s7;
                                                    TL_account.updatePersonalChannel updatepersonalchannel = new TL_account.updatePersonalChannel();
                                                    updatepersonalchannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                    userFull3.personal_channel_id = 0L;
                                                    userFull3.personal_channel_message = 0;
                                                    userFull3.flags2 &= -65;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new fy8(profileActivity2, (byte) 0));
                                                    profileActivity2.k4(false, false);
                                                    profileActivity2.getMessagesStorage().o2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.s7;
                                                    TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                    userFull3.birthday = null;
                                                    userFull3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().j2();
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new fy8(profileActivity2, (byte) 3));
                                                    profileActivity2.k4(false, false);
                                                    profileActivity2.getMessagesStorage().o2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                                    profileActivity.showDialog(deVar);
                                    break;
                                default:
                                    RectF rectF3 = ProfileActivity.s7;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = fi6.M0(2131746324, null);
                                    de deVar2 = alertDialog$Builder2.a;
                                    deVar2.S = M04;
                                    deVar2.U = fi6.M0(2131746325, null);
                                    final byte b5 = 0;
                                    alertDialog$Builder2.j(fi6.M0(2131745963, null), new vd() { // from class: dy8
                                        @Override // vd
                                        public final void o(de deVar22, int i2) {
                                            byte b52 = b5;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b52) {
                                                case 0:
                                                    RectF rectF32 = ProfileActivity.s7;
                                                    TL_account.updatePersonalChannel updatepersonalchannel = new TL_account.updatePersonalChannel();
                                                    updatepersonalchannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                    userFull3.personal_channel_id = 0L;
                                                    userFull3.personal_channel_message = 0;
                                                    userFull3.flags2 &= -65;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new fy8(profileActivity2, (byte) 0));
                                                    profileActivity2.k4(false, false);
                                                    profileActivity2.getMessagesStorage().o2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.s7;
                                                    TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                    userFull3.birthday = null;
                                                    userFull3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().j2();
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new fy8(profileActivity2, (byte) 3));
                                                    profileActivity2.k4(false, false);
                                                    profileActivity2.getMessagesStorage().o2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(fi6.M0(2131752564, null), null);
                                    profileActivity.showDialog(deVar2);
                                    break;
                            }
                        }
                    }, false);
                    K.b(R.drawable.msg_delete, fi6.M0(2131745963, null), new Runnable(this) { // from class: ay8
                        public final /* synthetic */ ProfileActivity b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            final TLRPC.UserFull userFull2 = userFull;
                            final ProfileActivity profileActivity = this.b;
                            switch (b3) {
                                case 0:
                                    RectF rectF = ProfileActivity.s7;
                                    profileActivity.showDialog((vy0) dk.l(profileActivity.getParentActivity(), fi6.M0(2131751197, null), fi6.M0(2131751202, null), userFull2.birthday, new j85(profileActivity, userFull2, (byte) 23), new nc6(profileActivity, (byte) 15), false, false, profileActivity.A0).a);
                                    break;
                                case 1:
                                    RectF rectF2 = ProfileActivity.s7;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M03 = fi6.M0(2131753703, null);
                                    de deVar = alertDialog$Builder.a;
                                    deVar.S = M03;
                                    deVar.U = fi6.M0(2131753704, null);
                                    final byte b4 = 1;
                                    alertDialog$Builder.j(fi6.M0(2131745963, null), new vd() { // from class: dy8
                                        @Override // vd
                                        public final void o(de deVar22, int i2) {
                                            byte b52 = b4;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b52) {
                                                case 0:
                                                    RectF rectF32 = ProfileActivity.s7;
                                                    TL_account.updatePersonalChannel updatepersonalchannel = new TL_account.updatePersonalChannel();
                                                    updatepersonalchannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                    userFull3.personal_channel_id = 0L;
                                                    userFull3.personal_channel_message = 0;
                                                    userFull3.flags2 &= -65;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new fy8(profileActivity2, (byte) 0));
                                                    profileActivity2.k4(false, false);
                                                    profileActivity2.getMessagesStorage().o2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.s7;
                                                    TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                    userFull3.birthday = null;
                                                    userFull3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().j2();
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new fy8(profileActivity2, (byte) 3));
                                                    profileActivity2.k4(false, false);
                                                    profileActivity2.getMessagesStorage().o2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                                    profileActivity.showDialog(deVar);
                                    break;
                                default:
                                    RectF rectF3 = ProfileActivity.s7;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = fi6.M0(2131746324, null);
                                    de deVar2 = alertDialog$Builder2.a;
                                    deVar2.S = M04;
                                    deVar2.U = fi6.M0(2131746325, null);
                                    final byte b5 = 0;
                                    alertDialog$Builder2.j(fi6.M0(2131745963, null), new vd() { // from class: dy8
                                        @Override // vd
                                        public final void o(de deVar22, int i2) {
                                            byte b52 = b5;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b52) {
                                                case 0:
                                                    RectF rectF32 = ProfileActivity.s7;
                                                    TL_account.updatePersonalChannel updatepersonalchannel = new TL_account.updatePersonalChannel();
                                                    updatepersonalchannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                    userFull3.personal_channel_id = 0L;
                                                    userFull3.personal_channel_message = 0;
                                                    userFull3.flags2 &= -65;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new fy8(profileActivity2, (byte) 0));
                                                    profileActivity2.k4(false, false);
                                                    profileActivity2.getMessagesStorage().o2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.s7;
                                                    TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                    userFull3.birthday = null;
                                                    userFull3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().j2();
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new fy8(profileActivity2, (byte) 3));
                                                    profileActivity2.k4(false, false);
                                                    profileActivity2.getMessagesStorage().o2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(fi6.M0(2131752564, null), null);
                                    profileActivity.showDialog(deVar2);
                                    break;
                            }
                        }
                    }, true);
                } else if (i == this.R2) {
                    TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(userFull.personal_channel_id));
                    if (M03 != null && bf2.K(M03, false) != null) {
                        K.b(R.drawable.msg_copy, fi6.M0(2131746323, null), new bl8(this, M03, (byte) 20), false);
                    }
                    K.b(R.drawable.msg_edit, fi6.M0(2131746326, null), new nc6(this, (byte) 8), false);
                    final byte b3 = 2;
                    K.b(R.drawable.msg_delete, fi6.M0(2131745963, null), new Runnable(this) { // from class: ay8
                        public final /* synthetic */ ProfileActivity b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b32 = b3;
                            final TLRPC.UserFull userFull2 = userFull;
                            final ProfileActivity profileActivity = this.b;
                            switch (b32) {
                                case 0:
                                    RectF rectF = ProfileActivity.s7;
                                    profileActivity.showDialog((vy0) dk.l(profileActivity.getParentActivity(), fi6.M0(2131751197, null), fi6.M0(2131751202, null), userFull2.birthday, new j85(profileActivity, userFull2, (byte) 23), new nc6(profileActivity, (byte) 15), false, false, profileActivity.A0).a);
                                    break;
                                case 1:
                                    RectF rectF2 = ProfileActivity.s7;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M032 = fi6.M0(2131753703, null);
                                    de deVar = alertDialog$Builder.a;
                                    deVar.S = M032;
                                    deVar.U = fi6.M0(2131753704, null);
                                    final byte b4 = 1;
                                    alertDialog$Builder.j(fi6.M0(2131745963, null), new vd() { // from class: dy8
                                        @Override // vd
                                        public final void o(de deVar22, int i2) {
                                            byte b52 = b4;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b52) {
                                                case 0:
                                                    RectF rectF32 = ProfileActivity.s7;
                                                    TL_account.updatePersonalChannel updatepersonalchannel = new TL_account.updatePersonalChannel();
                                                    updatepersonalchannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                    userFull3.personal_channel_id = 0L;
                                                    userFull3.personal_channel_message = 0;
                                                    userFull3.flags2 &= -65;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new fy8(profileActivity2, (byte) 0));
                                                    profileActivity2.k4(false, false);
                                                    profileActivity2.getMessagesStorage().o2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.s7;
                                                    TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                    userFull3.birthday = null;
                                                    userFull3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().j2();
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new fy8(profileActivity2, (byte) 3));
                                                    profileActivity2.k4(false, false);
                                                    profileActivity2.getMessagesStorage().o2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                                    profileActivity.showDialog(deVar);
                                    break;
                                default:
                                    RectF rectF3 = ProfileActivity.s7;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = fi6.M0(2131746324, null);
                                    de deVar2 = alertDialog$Builder2.a;
                                    deVar2.S = M04;
                                    deVar2.U = fi6.M0(2131746325, null);
                                    final byte b5 = 0;
                                    alertDialog$Builder2.j(fi6.M0(2131745963, null), new vd() { // from class: dy8
                                        @Override // vd
                                        public final void o(de deVar22, int i2) {
                                            byte b52 = b5;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b52) {
                                                case 0:
                                                    RectF rectF32 = ProfileActivity.s7;
                                                    TL_account.updatePersonalChannel updatepersonalchannel = new TL_account.updatePersonalChannel();
                                                    updatepersonalchannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                    userFull3.personal_channel_id = 0L;
                                                    userFull3.personal_channel_message = 0;
                                                    userFull3.flags2 &= -65;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new fy8(profileActivity2, (byte) 0));
                                                    profileActivity2.k4(false, false);
                                                    profileActivity2.getMessagesStorage().o2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.s7;
                                                    TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                    userFull3.birthday = null;
                                                    userFull3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().j2();
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new fy8(profileActivity2, (byte) 3));
                                                    profileActivity2.k4(false, false);
                                                    profileActivity2.getMessagesStorage().o2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(fi6.M0(2131752564, null), null);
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

    public final void Z2(boolean z) {
        float f;
        float f2;
        mf0 currentItemView;
        float f3;
        float f4;
        TLRPC.ChatFull chatFull;
        this.glassEngine.g();
        int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? bm.m : 0);
        float J1 = J1();
        d4();
        uy8 uy8Var = this.a;
        if (uy8Var != null && !this.G1) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) uy8Var.getLayoutParams();
            if (layoutParams.topMargin != currentActionBarHeight) {
                layoutParams.topMargin = currentActionBarHeight;
                this.a.setLayoutParams(layoutParams);
            }
        }
        w4(z);
        if (this.Y != null) {
            this.a.setTopGlowOffset((int) this.Q1);
            this.a.setOverScrollMode((this.Q1 <= ((float) o2()) || this.Q1 >= ((float) ((e2() + this.a.getMeasuredWidth()) - currentActionBarHeight))) ? 0 : 2);
        }
        if (this.Y != null && !this.A6 && this.G1) {
            I1();
            return;
        }
        int o2 = o2();
        if (this.Y != null) {
            if (this.a0 != null && this.f1 != 0) {
                this.a0.o(2, (!bf2.T(this.F2) || this.F2.megagroup || (chatFull = this.v2) == null || chatFull.linked_chat_id == 0) ? false : true);
            }
            w4(z);
            float translationY = this.actionBar.getTranslationY() + (ms9.u(J1, 1.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f, this.actionBar.getOccupyStatusBar() ? bm.m : 0) - bm.M(21.0f));
            if (this.G1) {
                this.b2 = translationY;
            } else {
                m39 m39Var = this.u0;
                if (m39Var != null) {
                    f4 = -bm.M(29.0f);
                    yu7 yu7Var = m39Var.n;
                    if (yu7Var != null && yu7Var.c) {
                        f4 = yu7Var.e.centerY();
                    }
                } else {
                    f4 = -bm.M(29.0f);
                }
                this.b2 = bm.U1(f4, this.actionBar.getTranslationY() + ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? bm.m : 0)) - bm.M(21.0f)), J1);
            }
            float f5 = this.G1 ? this.S1 : this.Q1;
            float f6 = o2;
            if (f5 > f6 || this.q2) {
                f = 2.0f;
                float d = a37.d(f5 - f6, (this.a.getMeasuredWidth() - currentActionBarHeight) - p2(), 1.0f, 0.0f);
                this.i2 = d;
                f2 = 18.0f;
                this.c2 = (bm.U1(2.2857144f, 3.2857144f, Math.min(1.0f, d * 3.0f)) / 100.0f) * 42.0f;
                this.d2 = 0.0f;
                gz8 gz8Var = this.v0;
                if (gz8Var != null) {
                    gz8Var.invalidate();
                }
                i39 i39Var = this.w0;
                if (i39Var != null) {
                    i39Var.invalidate();
                }
                float min = Math.min(bm.O(2000.0f), Math.max(bm.O(1100.0f), Math.abs(this.j2))) / bm.O(1100.0f);
                e2();
                boolean z2 = this.p2;
                int i = ov7.w4;
                float[] fArr = this.n2;
                if (!z2 || (!this.G0 && this.i2 < 0.33f)) {
                    if (this.q2) {
                        this.q2 = false;
                        ov7.e().k(i, Boolean.TRUE);
                        i4(true);
                        fva fvaVar = this.T0;
                        if (fvaVar != null) {
                            fvaVar.u(21);
                            if (this.r0 != null) {
                                this.T0.u(33);
                                this.T0.u(34);
                                this.T0.u(35);
                                this.T0.S(36);
                                this.T0.S(31);
                            }
                        }
                        fva fvaVar2 = this.U0;
                        if (fvaVar2 != null) {
                            fvaVar2.setEnabled(!this.z1);
                        }
                        this.N.f(false, min);
                        this.p0.b(min);
                        this.k2.cancel();
                        this.f0.getImageReceiver().u0 = true;
                        this.f0.getImageReceiver().w0(false);
                        float V1 = bm.V1(this.m2, fArr);
                        fArr[0] = V1;
                        fArr[1] = 0.0f;
                        this.k2.setInterpolator(f73.j);
                        boolean z3 = this.o2;
                        ValueAnimator valueAnimator = this.k2;
                        if (z3) {
                            valueAnimator.setDuration(0L);
                        } else {
                            valueAnimator.setDuration((long) ((V1 * 250.0f) / min));
                        }
                        this.d1.setBackgroundColor(vxb.u0(vxb.U6, this.A0));
                        if (!this.I0 && (currentItemView = this.o0.getCurrentItemView()) != null) {
                            boolean z4 = currentItemView.getImageReceiver().t() instanceof jnc;
                            dz8 dz8Var = this.f0;
                            if (z4) {
                                dz8Var.b0 = false;
                            } else {
                                dz8Var.b0 = true;
                                dz8Var.setForegroundImageDrawable(currentItemView.getImageReceiver().u());
                            }
                        }
                        this.k2.addListener(new iz8(this, (byte) 6));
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
                    d2();
                    ValueAnimator valueAnimator2 = this.k2;
                    if (valueAnimator2 == null || !valueAnimator2.isRunning()) {
                        s3();
                        this.f.setTranslationY(this.f2);
                        this.r.setTranslationX(q2(this.g2, this.V6));
                        this.r.setTranslationY(r2(this.h2));
                        V3();
                    }
                } else {
                    if (!this.q2) {
                        if (this.T0 != null) {
                            boolean B2 = B2();
                            fva fvaVar3 = this.T0;
                            if (B2) {
                                fvaVar3.u(21);
                            } else {
                                fvaVar3.S(21);
                            }
                            if (this.r0 != null) {
                                this.T0.S(36);
                                this.T0.S(34);
                                this.T0.S(35);
                                this.T0.u(33);
                                this.T0.u(31);
                            }
                        }
                        fva fvaVar4 = this.U0;
                        if (fvaVar4 != null) {
                            fvaVar4.setEnabled(false);
                        }
                        this.q2 = true;
                        ov7.e().k(i, Boolean.TRUE);
                        i4(true);
                        this.N.f(true, min);
                        this.p0.b(min);
                        this.o0.setCreateThumbFromParent(true);
                        this.o0.getAdapter().g();
                        this.k2.cancel();
                        float V12 = bm.V1(this.m2, fArr);
                        fArr[0] = V12;
                        fArr[1] = 1.0f;
                        gz8 gz8Var2 = this.v0;
                        if (gz8Var2 == null || gz8Var2.x.isEmpty()) {
                            this.k2.setInterpolator(f73.j);
                            this.k2.setDuration((long) (((1.0f - V12) * 250.0f) / min));
                        } else {
                            this.k2.setInterpolator(new sb4((byte) 1));
                            this.k2.setDuration((long) ((((1.0f - V12) * 1.3f) * 250.0f) / min));
                        }
                        this.k2.addListener(new iz8(this, (byte) 5));
                        View m = this.c.m(0);
                        if (!this.P1 && m != null) {
                            this.O1 = true;
                            this.a.C0(((m.getTop() - this.a.getMeasuredWidth()) - e2()) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? bm.m : 0), (int) this.k2.getDuration(), (Interpolator) this.k2.getInterpolator());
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
                        this.f.setTranslationY((((f7 - e2()) - bm.O(30.0f)) - this.f.getBottom()) + M);
                        this.r.setTranslationX(q2(bm.O(16.0f) - this.r.getLeft(), 0.0f));
                        this.r.setTranslationY(r2((((f7 - e2()) - bm.O(10.0f)) - this.r.getBottom()) + M));
                        V3();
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
                this.c2 = bm.X1(this.T1, 42, ov7.T1) / 100.0f;
                this.d2 = 0.0f;
                gz8 gz8Var3 = this.v0;
                if (gz8Var3 != null) {
                    gz8Var3.setExpandProgress(1.0f);
                }
                i39 i39Var2 = this.w0;
                if (i39Var2 != null) {
                    i39Var2.setExpandProgress(1.0f);
                }
                this.f0.setRoundRadiusForExpand((int) bm.U1(w2(), 0.0f, this.T1));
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
                dz8 dz8Var2 = this.f0;
                float f9 = this.T1;
                float f10 = this.c2;
                dz8Var2.I = f9;
                dz8Var2.J = f10;
                dz8Var2.H = true;
                this.N.e(false, f9);
                this.actionBar.L(hp2.f(this.T1, this.F6 != null ? -1 : vxb.u0(vxb.p8, this.A0), -1), false);
                s2a s2aVar = this.L;
                if (s2aVar != null) {
                    s2aVar.b(hp2.f(this.T1, vxb.u0(vxb.b8, this.A0), -1275068417));
                }
                Drawable drawable = this.x;
                if (drawable != null) {
                    drawable.setColorFilter(this.F6 == null ? hp2.f(this.T1, vxb.u0(vxb.ad, this.A0), -1) : -1, PorterDuff.Mode.MULTIPLY);
                }
                z63 z63Var = this.J;
                if (z63Var != null) {
                    z63Var.a(this.T1);
                    this.f.invalidate();
                }
                z63 z63Var2 = this.K;
                if (z63Var2 != null) {
                    z63Var2.a(this.T1);
                    this.f.invalidate();
                }
                Y3(this.T1);
                FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.Y.getLayoutParams();
                layoutParams3.width = (int) bm.U1(bm.O(100.0f), this.a.getMeasuredWidth() / this.c2, this.T1);
                layoutParams3.height = (int) bm.U1(bm.O(100.0f), (this.Q1 + currentActionBarHeight) / this.c2, this.T1);
                this.Y.requestLayout();
                V3();
            } else if (f5 <= f6) {
                if (z5) {
                    this.c2 = bm.X1(J1, 42, 96) / 100.0f;
                    this.d2 = 0.0f;
                    f3 = 1.0f;
                } else {
                    m39 m39Var2 = this.u0;
                    this.c2 = bm.U1(m39Var2 != null ? m39Var2.getHiddenAvatarSizeDp() : 24.0f, 96.0f, J1) / 100.0f;
                    f3 = 1.0f;
                    this.d2 = 1.0f - J1;
                }
                sx8 sx8Var = this.a0;
                if (sx8Var != null) {
                    if (this.G1) {
                        sx8Var.setAlpha(this.T1);
                    } else {
                        sx8Var.setAlpha(f3);
                    }
                }
                gz8 gz8Var4 = this.v0;
                if (gz8Var4 != null) {
                    gz8Var4.invalidate();
                }
                i39 i39Var3 = this.w0;
                if (i39Var3 != null) {
                    i39Var3.r = this.G1;
                    float l = Utilities.l((J1 - 0.3f) / 0.7f);
                    if (i39Var3.n != l) {
                        i39Var3.n = l;
                        i39Var3.invalidate();
                    }
                }
                float U1 = this.G1 ? bm.U1(t2(0), 1.12f, J1) : (0.12f * J1) + 1.0f;
                ValueAnimator valueAnimator3 = this.k2;
                if (valueAnimator3 == null || !valueAnimator3.isRunning()) {
                    this.Y.setScaleX(this.c2);
                    this.Y.setScaleY(this.c2);
                    d2();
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
                    iz8 iz8Var = this.v6;
                    valueAnimator4.removeListener(iz8Var);
                    this.k2.addListener(iz8Var);
                }
                float O = ((bm.O(8.0f) + (this.Y.getScaleY() * this.Y.getHeight())) * (this.G1 ? this.T1 : J1)) + ((float) Math.floor(translationY));
                this.f2 = go4.z(1.0f, this.T1, 0.0f, (bm.M(7.0f) * J1) + bm.M(1.3f) + O);
                this.h2 = (((float) Math.floor(bm.p * 11.0f)) * J1) + O + bm.M(24.0f);
                float M3 = this.G1 ? (this.C6 - bm.M(109.0f)) + bm.M(48.0f) : -bm.O(46.0f);
                h19 h19Var = this.Y6;
                if (h19Var != null) {
                    h19Var.setAlpha((int) (255.0f * J1));
                }
                int measuredWidth2 = this.a.getMeasuredWidth();
                this.f.setScaleX(U1);
                this.f.setScaleY(U1);
                float U12 = this.G1 ? bm.U1(t2(1), 1.0f, J1) : 1.0f;
                this.r.setScaleX(U12);
                this.r.setScaleY(U12);
                a3(0, J1, false);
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
                    min2 = bm.U1(u2(M3, 0, this.f), min2, J1);
                    min3 = bm.U1(u2(M3, 1, this.r), min3, J1);
                }
                ValueAnimator valueAnimator5 = this.k2;
                if (valueAnimator5 == null || !valueAnimator5.isRunning()) {
                    this.f.setTranslationX(min2);
                    this.f.setTranslationY(this.f2);
                    this.r.setTranslationX(q2(min3, this.V6 * J1));
                    this.r.setTranslationY(r2(this.h2));
                }
                FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
                int i4 = layoutParams5.width;
                int min4 = Math.min(layoutParams5.width, (int) ((((bm.R1() ? bm.M(490.0f) : bm.q.x) - bm.M(f2)) / this.f.getScaleX()) - (this.f.getTranslationX() + layoutParams5.leftMargin)));
                layoutParams5.width = min4;
                if (min4 != i4) {
                    this.f.requestLayout();
                }
                V3();
            }
            ValueAnimator valueAnimator6 = this.k2;
            if (valueAnimator6 == null || !valueAnimator6.isRunning()) {
                a3(0, J1, true);
            }
        }
        b4(currentActionBarHeight);
        if (J1 >= 1.0f) {
            this.f0.setAlpha(1.0f);
        }
    }

    public final void Z3() {
        this.e0.setScaleX(this.f.getScaleX());
        this.e0.setScaleY(this.f.getScaleY());
        this.e0.b((this.f.getScaleX() * this.f.getRightDrawableX()) + this.f.getX(), (this.f.getHeight() - (this.f.getScaleY() * (this.f.getHeight() - this.f.getRightDrawableY()))) + this.f.getY());
    }

    public final long a() {
        long j = this.i1;
        if (j != 0) {
            return j;
        }
        long j2 = this.e1;
        return j2 != 0 ? j2 : -this.f1;
    }

    public final boolean a2() {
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
                if (RecyclerView.T(this.a.getChildAt(i)) == 0) {
                    view = this.a.getChildAt(i);
                    break;
                }
                i++;
            }
            if (view != null) {
                uy8 uy8Var = this.a;
                View H = uy8Var.H(view);
                bh9 V = H != null ? uy8Var.V(H) : null;
                if (V != null) {
                    Integer num = (Integer) this.Z1.get(Integer.valueOf(V.b()));
                    if (num != null) {
                        this.P1 = true;
                        this.a.B0(0, -(((this.a.getPaddingTop() - view.getTop()) - this.actionBar.getMeasuredHeight()) + num.intValue()), f73.h);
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
    public final void a3(int i, float f, boolean z) {
        float scaleX;
        float f2;
        int i2;
        int i3;
        int ceil;
        ValueAnimator valueAnimator;
        if (this.Q1 > o2() || ((valueAnimator = this.k2) != null && valueAnimator.isRunning())) {
            scaleX = this.f.getScaleX();
        } else {
            if (f < 1.0f) {
                f2 = 1.12f;
                scaleX = 1.0f;
                int M = !bm.R1() ? bm.M(490.0f) : bm.q.x;
                yua yuaVar = this.simpleActionBar;
                int max = M - (((int) Math.max(bm.M(64.0f), (yuaVar == null ? yuaVar.D().getTargetPillWidth() : bm.M(46.0f)) + bm.M(18.0f))) << 1);
                int i4 = (int) (max / (i == 0 ? scaleX : 1.0f));
                if (i == 0) {
                    i2 = i;
                } else {
                    int M2 = M - (bm.M(18.0f) << 1);
                    int i5 = (int) (M2 / f2);
                    i2 = M2;
                    i = i5;
                }
                f73 f73Var = f73.i;
                int X1 = bm.X1(f73Var.getInterpolation(f), i4, i);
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
                int X12 = bm.X1(f73Var.getInterpolation(f), max, i2);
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
        yua yuaVar2 = this.simpleActionBar;
        int max2 = M - (((int) Math.max(bm.M(64.0f), (yuaVar2 == null ? yuaVar2.D().getTargetPillWidth() : bm.M(46.0f)) + bm.M(18.0f))) << 1);
        int i42 = (int) (max2 / (i == 0 ? scaleX : 1.0f));
        if (i == 0) {
        }
        f73 f73Var2 = f73.i;
        int X13 = bm.X1(f73Var2.getInterpolation(f), i42, i);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
        int i62 = layoutParams3.width;
        layoutParams3.width = (int) Math.ceil(X13);
        if (z) {
        }
        int X122 = bm.X1(f73Var2.getInterpolation(f), max2, i2);
        FrameLayout.LayoutParams layoutParams22 = (FrameLayout.LayoutParams) this.r.getLayoutParams();
        i3 = layoutParams22.width;
        ceil = (int) Math.ceil(X122);
        layoutParams22.width = ceil;
        if (i3 == ceil) {
        }
    }

    public final void a4() {
        if (this.q1 || !bf2.c0(this.F2)) {
            return;
        }
        mx7 notificationsController = getNotificationsController();
        notificationsController.getMessagesStorage().a.b(new bh2((Object) notificationsController, -this.f1, (Object) new ly8(this, (byte) 0), (byte) 6));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(vxb.g6));
        hashSet.add(Integer.valueOf(vxb.t6));
        hashSet.add(Integer.valueOf(vxb.Y6));
        hashSet.add(Integer.valueOf(vxb.Z6));
        hashSet.add(Integer.valueOf(vxb.F6));
        hashSet.add(Integer.valueOf(vxb.E6));
        hashSet.add(Integer.valueOf(vxb.D6));
        hashSet.add(Integer.valueOf(vxb.qj));
        hashSet.add(Integer.valueOf(vxb.pj));
        hashSet.add(Integer.valueOf(vxb.oj));
        hashSet.add(Integer.valueOf(vxb.O7));
        hashSet.add(Integer.valueOf(vxb.N7));
        hashSet.add(Integer.valueOf(vxb.M7));
        hashSet.add(Integer.valueOf(vxb.L7));
        hashSet.add(Integer.valueOf(vxb.K7));
        hashSet.add(Integer.valueOf(vxb.J7));
        hashSet.add(Integer.valueOf(vxb.I7));
        hashSet.add(Integer.valueOf(vxb.D7));
        hashSet.add(Integer.valueOf(vxb.di));
        hashSet.add(Integer.valueOf(vxb.C6));
        hashSet.add(Integer.valueOf(vxb.c6));
        hashSet.add(Integer.valueOf(vxb.b8));
        hashSet.add(Integer.valueOf(vxb.ki));
        hashSet.add(Integer.valueOf(vxb.ei));
        hashSet.add(Integer.valueOf(vxb.ad));
        hashSet.add(Integer.valueOf(vxb.Z7));
    }

    public final void b2() {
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

    public final void b4(float f) {
        x09 x09Var;
        ValueAnimator valueAnimator;
        if (this.q2 || ((x09Var = this.N) != null && (valueAnimator = x09Var.h) != null && valueAnimator.isRunning())) {
            ViewGroup.LayoutParams layoutParams = this.N.getLayoutParams();
            layoutParams.width = this.a.getMeasuredWidth();
            layoutParams.height = (int) (this.Q1 + f);
            this.N.requestLayout();
        }
        j19 j19Var = this.d1;
        if (j19Var != null) {
            j19Var.F.setTranslate(0.0f, this.b2 - j19Var.y);
            j19 j19Var2 = this.d1;
            RadialGradient radialGradient = j19Var2.E;
            if (radialGradient != null) {
                radialGradient.setLocalMatrix(j19Var2.F);
            }
            this.d1.invalidate();
        }
        Z3();
        S3();
        l4();
    }

    public final boolean c2() {
        dr5 dr5Var;
        if (this.J1 == 0 || (dr5Var = this.parentLayout) == null || dr5Var.getFragmentStack() == null || this.parentLayout.getFragmentStack().size() < 2 || !(this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2) instanceof gw1)) {
            return false;
        }
        finishFragment();
        return true;
    }

    public final void c3(boolean z) {
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e1));
        if (X1 != null) {
            if (this.s2 && !ij7.K2(X1)) {
                if (!this.k1 || z) {
                    dk.r(this, false, this.F2, X1, this.E2 != null, true, false, true, new py8(this, X1));
                    return;
                } else {
                    getMessagesController().u5(new nc6(this, (byte) 28), this.e1);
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
                dk.g0(this, this.e1, X1, null, this.E2, false, null, new mg1(this, (byte) 5), this.A0);
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.A0, getParentActivity());
            String M0 = fi6.M0(2131753678, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = bm.V2(fi6.a0("AreYouSureBlockContact2", null, 2131754104, by2.m(0, X1.first_name, X1.last_name)));
            alertDialog$Builder.j(fi6.M0(2131753679, null), new tx8(this, (byte) 11));
            alertDialog$Builder.g(fi6.M0(2131752564, null), null);
            showDialog(deVar);
            TextView textView = (TextView) deVar.d(-1);
            if (textView != null) {
                xyb.X(textView, vxb.k7, this.A0);
            }
        }
    }

    public final void c4() {
        float min = Math.min(this.d2, 0.25f) / 0.25f;
        boolean z = this.q1;
        m39 m39Var = this.u0;
        if (z) {
            m39Var.setAlpha(1.0f - min);
            this.u0.setBlurIntensity(0.0f);
            this.u0.setGooeyEnabled(false);
            this.u0.setVisibility(this.d2 >= 1.0f ? 8 : 0);
        } else {
            m39Var.setHideProgress(this.d2);
        }
        gz8 gz8Var = this.v0;
        if (gz8Var != null && this.J1 != 2) {
            float f = this.d2;
            gz8Var.setAlpha(f > 0.0f ? bm.U1(1.0f, 0.0f, bm.A1(f, 0.0f, 0.5f)) : 1.0f);
        }
        e4();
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
        dr5 dr5Var;
        dr5 dr5Var2;
        LaunchActivity launchActivity;
        ew1 ew1Var;
        c24 c24Var;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        org.telegram.ui.ActionBar.e lastFragment = this.parentLayout.getLastFragment();
        if ((lastFragment instanceof gw1) && (ew1Var = ((gw1) lastFragment).Ga) != null && (c24Var = ew1Var.f) != null) {
            if (c24Var != null) {
                TLRPC.ChatTheme chatTheme = c24Var.d;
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
        e30 e30Var = new e30(this, context, this.A0, (byte) 5);
        boolean z = true;
        e30Var.setForceSkipTouches(true);
        e30Var.setBackgroundColor(0);
        e30Var.K(this.F6 != null ? 553648127 : vxb.u0(vxb.Z7, this.A0), false);
        int i = vxb.p8;
        e30Var.L(vxb.u0(i, this.A0), false);
        e30Var.L(vxb.u0(i, this.A0), true);
        e30Var.setCastShadows(false);
        e30Var.setAddToContainer(false);
        e30Var.setClipContent(true);
        if (!this.J0 && (((dr5Var = this.parentLayout) == null || !((ActionBarLayout) dr5Var).b) && ((bm.R1() || this.inBubbleMode) && (!bm.R1() || this.inBubbleMode || (dr5Var2 = this.parentLayout) == null || (launchActivity = LaunchActivity.I1) == null || dr5Var2 != launchActivity.r0)))) {
            z = false;
        }
        e30Var.setOccupyStatusBar(z);
        if (!this.J0) {
            e30Var.setBackButtonDrawable(new pe0(false));
            e30Var.getBackButton().setTranslationX(bm.M(2.0f));
            ImageView backButton = e30Var.getBackButton();
            backButton.setOnLongClickListener(new v0(this, backButton, (byte) 8));
            return e30Var;
        }
        e30Var.setBackButtonDrawable(new pe0(false));
        e30Var.getBackButton().setTranslationX(bm.M(2.0f));
        e30Var.e.setContentDescription(fi6.M0(2131746142, null));
        e30Var.e.setImageResource(R.drawable.outline_header_qr_24);
        e30Var.e.setColorFilter(vxb.u0(i, this.A0), PorterDuff.Mode.SRC_IN);
        e30Var.e.setOnClickListener(new zx8(this, (byte) 4));
        return e30Var;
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
        tm0 tm0Var;
        int i;
        TLRPC.UserFull userFull;
        TLRPC.ChatFull chatFull;
        ?? r13;
        TLRPC.Document document;
        int i2;
        Object obj;
        rxb rxbVar;
        ?? r9;
        int i3;
        TLRPC.UserFull userFull2;
        TLRPC.ChatParticipants chatParticipants;
        ew1 ew1Var;
        c24 c24Var;
        vxb.U(context);
        ?? r0 = 0;
        vxb.G(context, false);
        org.telegram.ui.ActionBar.e lastFragment = this.parentLayout.getLastFragment();
        StateListAnimator stateListAnimator = null;
        if ((lastFragment instanceof gw1) && (ew1Var = ((gw1) lastFragment).Ga) != null && (c24Var = ew1Var.f) != null) {
            if (c24Var != null) {
                TLRPC.ChatTheme chatTheme = c24Var.d;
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
        this.Q1 = o2();
        this.actionBar.setActionBarMenuOnItemClick(new a09(this, context));
        sy8 sy8Var = this.O;
        if (sy8Var != null) {
            sy8Var.P0();
        }
        long j = this.i1;
        if (j == 0) {
            j = this.e1;
            if (j == 0) {
                j = -this.f1;
            }
        }
        this.fragmentView = new c09(this, context);
        ysc yscVar = new ysc(this.fragmentView);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        tm0 tm0Var2 = this.k7;
        tm0Var2.e(yscVar, viewGroup);
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        if (this.s1) {
            this.y5 = new FrameLayout(context);
            this.z5 = new FrameLayout[2];
            this.C5 = new o61[2];
            this.e6 = new e09[2];
            int i4 = 0;
            for (int i5 = 2; i4 < i5; i5 = 2) {
                e09[] e09VarArr = this.e6;
                e09 e09Var = new e09(context);
                e09VarArr[i4] = e09Var;
                rm0 b = getBaseSimpleGlass().c.b(e09Var, new km0(vxb.X5, this.A0));
                b.r(bm.M(8.0f));
                b.s(bm.M(22.0f));
                e09Var.setBackground(b);
                this.z5[i4] = new FrameLayout(context);
                this.C5[i4] = new o61(context, this.A0);
                this.C5[i4].setRoundRadius(bm.M(19.0f));
                this.C5[i4].setUseWrapContent(true);
                this.C5[i4].setPadding(bm.M(16.0f), r0, bm.M(16.0f), r0);
                if (i4 == 0) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
                    this.A5 = spannableStringBuilder;
                    spannableStringBuilder.setSpan(new ip2(R.drawable.filled_premium_camera), r0, 1, 33);
                    this.A5.append((CharSequence) "  ").append((CharSequence) fi6.L0(2131744369));
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("c");
                    this.B5 = spannableStringBuilder2;
                    spannableStringBuilder2.setSpan(new ip2(R.drawable.filled_add_album), r0, 1, 33);
                    this.B5.append((CharSequence) "  ").append((CharSequence) fi6.L0(2131744364));
                    this.C5[i4].h(this.A5, r0);
                } else {
                    this.C5[i4].h(fi6.L0(2131744043), r0);
                }
                e09Var.setOnClickListener(new w0(this, i4, (byte) 21));
                h9f.b(e09Var, 0.02f, 1.2f);
                this.C5[i4].setStateListAnimator(stateListAnimator);
                e09Var.addView(this.C5[i4], x2f.e(-2, -1, 17));
                this.z5[i4].addView(e09Var, x2f.e(-2, 60, 1));
                this.y5.addView(this.z5[i4], x2f.e(-1, -1, 87));
                if (i4 == 1 || !getMessagesController().l5()) {
                    A3(this.z5[i4], 1.0f);
                }
                i4++;
                r0 = 0;
                stateListAnimator = null;
            }
        }
        TLRPC.ChatFull chatFull2 = this.v2;
        ArrayList arrayList = (chatFull2 == null || (chatParticipants = chatFull2.participants) == null || chatParticipants.participants.size() <= 5) ? null : this.D2;
        if (this.x1) {
            tm0Var = tm0Var2;
            i = 6;
        } else if (this.t1 && (((userFull = this.w2) != null && userFull.stargifts_count > 0) || ((chatFull = this.v2) != null && chatFull.stargifts_count > 0))) {
            this.w1 = true;
            tm0Var = tm0Var2;
            i = 14;
        } else if (this.r1) {
            tm0Var = tm0Var2;
            i = 10;
        } else {
            tm0Var = tm0Var2;
            i = arrayList != null ? 7 : -1;
        }
        U1(context);
        tm0 tm0Var3 = tm0Var;
        fsa fsaVar = this.R;
        TLRPC.UserFull userFull3 = this.w2;
        long j2 = j;
        sy8 sy8Var2 = new sy8(this, context, j2, fsaVar, userFull3 != null ? userFull3.common_chats_count : 0, this.D2, this.v2, userFull3, i, this.y1, this, this, this.O5, getBaseSimpleGlass().c);
        this.O = sy8Var2;
        sy8Var2.setLayoutParams(new ng9(-1, -1));
        byte b2 = 4;
        byte b3 = 3;
        if (this.e1 == 0 || this.r0 == null || this.s1) {
            this.c0 = new v39(context);
            l19 l19Var = new l19(context);
            this.d0 = l19Var;
            this.c0.setTrailingView(l19Var);
            s19 s19Var = this.f6;
            if (s19Var != null) {
                this.c0.setGlassFactory(s19Var.c);
            }
            this.d0.setOnClickListener(new zx8(this, (byte) 2));
            this.c0.setColor(this.F6);
            TLRPC.UserFull userFull4 = this.w2;
            if (userFull4 != null && (document = userFull4.saved_music) != null) {
                this.c0.setMusicDocument(document);
            }
            this.c0.setOnClickListener(new zx8(this, b3));
            this.a0 = new sx8(context, bm.M(74.0f));
            y3();
            r13 = 0;
            m4(false);
            this.a0.setOnActionClickListener(new tx8(this, b2));
        } else {
            r13 = 0;
        }
        eva D = this.simpleActionBar.D();
        if (this.e1 == getUserConfig().n && !this.s1 && by2.r(this.currentAccount).v(7) == null) {
            by2.r(this.currentAccount).C();
        }
        byte b4 = 20;
        if (this.r0 != null && !this.s1) {
            fva a = D.a(32, R.drawable.outline_header_search);
            a.M();
            a.K(new y20(this, b4));
            this.U0 = a;
            a.setContentDescription(fi6.L0(2131745399));
            this.U0.setSearchFieldHint(fi6.L0(2131745399));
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
        fva a2 = D.a(16, R.drawable.profile_video);
        this.R0 = a2;
        a2.setContentDescription(fi6.L0(2131743169));
        if (this.f1 != 0) {
            this.Q0 = D.a(15, R.drawable.msg_voicechat2);
            boolean W = bf2.W(this.F2);
            fva fvaVar = this.Q0;
            if (W) {
                fvaVar.setContentDescription(fi6.L0(2131743001));
            } else {
                fvaVar.setContentDescription(fi6.L0(2131742860));
            }
        } else {
            fva a3 = D.a(15, R.drawable.call);
            this.Q0 = a3;
            a3.setContentDescription(fi6.L0(2131752609));
        }
        if (this.s1) {
            fva a4 = D.a(41, R.drawable.group_edit_profile);
            this.S0 = a4;
            a4.setContentDescription(fi6.L0(2131751294));
        } else {
            fva a5 = D.a(12, R.drawable.group_edit_profile);
            this.S0 = a5;
            a5.setContentDescription(fi6.L0(2131751294));
        }
        fva a6 = D.a(10, R.drawable.ic_ab_other);
        this.T0 = a6;
        a6.setSubMenuDelegate(new ty8(this));
        ImageView imageView = new ImageView(context);
        this.Y0 = imageView;
        xyb.s(imageView, vxb.p8, this.A0, PorterDuff.Mode.MULTIPLY);
        bm.T3(0.8f, this.Y0, r13, r13);
        this.Y0.setImageResource(R.drawable.msg_mini_autodelete_timer);
        this.T0.addView(this.Y0, x2f.d(12, 12.0f, 19, 8.0f, 2.0f, 0.0f, 0.0f));
        this.T0.setContentDescription(fi6.L0(2131754834));
        this.T0.L(tm0Var3, g4e.h(this.resourceProvider));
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
        R1(r13);
        this.d = new v09(this, context);
        this.e = new g19(this, context);
        ad0 ad0Var = new ad0();
        this.q0 = ad0Var;
        ad0Var.p = 2.3809524f;
        byte b5 = 1;
        ad0Var.l = true;
        this.fragmentView.setWillNotDraw(r13);
        c09 c09Var = (c09) this.fragmentView;
        this.s5 = c09Var;
        c09Var.setClipChildren(r13);
        uy8 uy8Var = new uy8(this, context, this.A0);
        this.a = uy8Var;
        uy8Var.setLegacySections(r13);
        this.a.y1();
        uy8 uy8Var2 = this.a;
        uy8Var2.getClass();
        uy8Var2.setSectionsOverscanTop(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + bm.m);
        this.a.setSectionsBackgroundDrawer(new tx8(this, (byte) 5));
        this.a.setVerticalScrollBarEnabled(r13);
        mrc mrcVar = new mrc(this.a, (ViewGroup) this.fragmentView, new pi5(this, (byte) 1));
        mrcVar.h = true;
        vy8 vy8Var = new vy8(this);
        this.a.setItemAnimator(vy8Var);
        vy8Var.e = (short) 320;
        vy8Var.d = (short) 320;
        vy8Var.c = (short) 320;
        vy8Var.m = r13;
        vy8Var.C = r13;
        f73 f73Var = f73.h;
        vy8Var.o(f73Var);
        this.a.setClipToPadding(r13);
        this.a.setClipChildren(r13);
        this.a.setHideIfEmpty(r13);
        wy8 wy8Var = new wy8(this);
        this.c = wy8Var;
        wy8Var.i1(1);
        wy8 wy8Var2 = this.c;
        wy8Var2.r = r13;
        this.a.setLayoutManager(wy8Var2);
        this.a.setGlowColor(r13);
        this.a.setAdapter(this.d);
        frameLayout.addView(this.a, x2f.e(-1, -1, 51));
        this.a.setOnItemClickListener(new yt0((Object) this, (Object) context, j2, (byte) 6));
        this.a.setOnItemLongClickListener(new zy8(this, context));
        if (this.r1 || this.t1 || this.x1) {
            q4();
            K();
            this.L6 = true;
            this.J6 = this.N4;
            this.K6 = r13;
        }
        if (this.U0 != null) {
            ag9 ag9Var = new ag9(context);
            this.b = ag9Var;
            ag9Var.setVerticalScrollBarEnabled(r13);
            this.b.setLayoutManager(new lb6(1, r13));
            xyb.H(this.b, vxb.Y7, this.A0);
            this.b.setAdapter(this.e);
            rxbVar = null;
            this.b.setItemAnimator(null);
            this.b.setVisibility(8);
            this.b.setLayoutAnimation(null);
            xyb.h(vxb.X5, this.A0, this.b);
            frameLayout.addView(this.b, x2f.e(-1, -1, 51));
            this.b.setOnItemClickListener(new xk4(this, (byte) 27));
            this.b.setOnItemLongClickListener(new tx8(this, (byte) 6));
            this.b.setOnScrollListener(new az8(this, r13));
            this.b.w1(1, true);
            tcb tcbVar = new tcb(context);
            this.P = tcbVar;
            tcbVar.setAnimateLayoutChange(true);
            this.P.e.setVisibility(8);
            this.P.setVisibility(8);
            frameLayout.addView(this.P);
            this.e.H();
        } else {
            rxbVar = null;
        }
        if (this.E1 != 0) {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.E1));
            if (this.H2 == null) {
                TLRPC.TL_channels_getParticipant tL_channels_getParticipant = new TLRPC.TL_channels_getParticipant();
                tL_channels_getParticipant.channel = ij7.i1(M0);
                tL_channels_getParticipant.participant = getMessagesController().j1(this.e1);
                getConnectionsManager().sendRequest(tL_channels_getParticipant, new fy8(this, (byte) 4));
            }
            b6 b6Var = new b6(context, (byte) 29);
            b6Var.setWillNotDraw(r13);
            b6Var.setPadding(r13, r13, r13, bm.n);
            frameLayout.addView(b6Var, x2f.a(-1.0f, (bm.n / bm.p) + 51.0f, 83));
            b6Var.setOnClickListener(new gy8(this, M0, b5));
            TextView textView = new TextView(context);
            xyb.X(textView, vxb.j7, this.A0);
            textView.setTextSize(1, 15.0f);
            textView.setGravity(17);
            textView.setTypeface(bm.o());
            textView.setText(fi6.L0(2131753714));
            b6Var.addView(textView, x2f.d(-2, -2.0f, 17, 0.0f, 1.0f, 0.0f, 0.0f));
            this.a.setPadding(r13, o2(), r13, bm.M(48.0f));
            this.a.setBottomGlowOffset(bm.M(48.0f));
        } else {
            this.a.setPadding(r13, o2(), r13, r13);
        }
        j19 j19Var = new j19(this, context);
        this.d1 = j19Var;
        j19Var.a(this.F6, r13);
        this.d1.setBackgroundColor(getThemedColor(vxb.U6));
        frameLayout.addView(this.d1);
        yn ynVar = new yn(context);
        this.e0 = ynVar;
        ynVar.setPivotX(bm.M(30.0f));
        this.e0.setPivotY(bm.M(30.0f));
        this.Y = new q86((byte) 16, context, this);
        this.Z = new j7a((byte) 24, context, (Object) this);
        ImageReceiver imageReceiver = new ImageReceiver(this.Z);
        this.x5 = imageReceiver;
        imageReceiver.q0(bm.M(11.0f));
        bm.T3(1.0f, this.Z, true, r13);
        this.Z.setClipChildren(r13);
        frameLayout.addView(this.Z, x2f.d(-1, -1.0f, 8388611, 0.0f, 0.0f, 0.0f, 0.0f));
        this.Y.setPivotX(0.0f);
        this.Y.setPivotY(0.0f);
        m39 m39Var = new m39(context);
        this.u0 = m39Var;
        m39Var.addView(this.Y, x2f.e(100, 100, 51));
        this.Z.addView(this.u0, x2f.c(-1.0f, -1));
        dz8 dz8Var = new dz8(context);
        this.f0 = dz8Var;
        dz8Var.v(e2());
        this.f0.getImageReceiver().x0 = true;
        this.f0.setRoundRadiusForExpand(w2());
        this.f0.setPivotX(0.0f);
        this.f0.setPivotY(0.0f);
        this.Y.addView(this.f0, x2f.c(-1.0f, -1));
        this.f0.setOnClickListener(new zx8(this, (byte) 9));
        this.f0.setHasStories(Y2());
        this.f0.setOnLongClickListener(new yt(this, (byte) 11));
        di5 di5Var = new di5(this, context);
        this.h0 = di5Var;
        di5Var.setSize(bm.M(26.0f));
        this.h0.setProgressColor(-1);
        this.h0.setNoProgress(r13);
        this.Y.addView(this.h0, x2f.c(-1.0f, -1));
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
        r2c r2cVar = new r2c(context, rxbVar);
        this.m0 = r2cVar;
        imageView4.setImageDrawable(r2cVar);
        this.i0.setTranslationY(-1.0f);
        frameLayout.addView(this.i0, x2f.e(34, 34, 51));
        ImageView imageView5 = new ImageView(context);
        this.j0 = imageView5;
        imageView5.setScaleType(scaleType);
        this.j0.setAlpha(0.0f);
        this.j0.setImageDrawable(new dm0());
        frameLayout.addView(this.j0, x2f.e(16, 16, 51));
        ImageView imageView6 = new ImageView(context);
        this.k0 = imageView6;
        imageView6.setImageResource(R.drawable.star_small_outline);
        xyb.s(this.k0, vxb.m8, this.A0, PorterDuff.Mode.SRC_IN);
        this.k0.setAlpha(0.0f);
        this.k0.setScaleY(0.0f);
        this.k0.setScaleX(0.0f);
        frameLayout.addView(this.k0, x2f.e(20, 20, 51));
        ImageView imageView7 = new ImageView(context);
        this.l0 = imageView7;
        imageView7.setImageResource(R.drawable.star_small_inner);
        this.l0.setAlpha(0.0f);
        this.l0.setScaleY(0.0f);
        this.l0.setScaleX(0.0f);
        frameLayout.addView(this.l0, x2f.e(20, 20, 51));
        s4();
        N3(r13, r13);
        ez8 ez8Var = this.o0;
        if (ez8Var != null) {
            ez8Var.K();
        }
        y19 y19Var = this.n0;
        if (y19Var != null) {
            y19Var.c();
        }
        this.N = new x09(this, context);
        y19 y19Var2 = new y19(context);
        this.n0 = y19Var2;
        y19Var2.setSize(e2());
        long j3 = this.e1;
        if (j3 == 0) {
            j3 = -this.f1;
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        long j4 = j3;
        uy8 uy8Var3 = this.a;
        dz8 dz8Var2 = this.f0;
        getClassGuid();
        this.o0 = new ez8(this, context, j4, aVar, uy8Var3, dz8Var2, this.N, this.n0);
        if (this.e1 != getUserConfig().n && (userFull2 = this.w2) != null) {
            this.t5 = userFull2.profile_photo == null ? 0.0f : 1.0f;
        }
        if (!this.q1) {
            this.o0.setChatInfo(this.v2);
        }
        this.Z.addView(this.o0);
        this.Z.addView(this.n0, x2f.c(138.0f, -1));
        this.Z.addView(this.N);
        sx8 sx8Var = this.a0;
        if (sx8Var != null) {
            this.Z.addView(sx8Var, x2f.c(-1.0f, -1));
        }
        v39 v39Var = this.c0;
        if (v39Var != null) {
            this.Z.addView(v39Var, x2f.c(-1.0f, -1));
            this.Z.addView(this.d0, x2f.c(-1.0f, -1));
        }
        this.f0.setAvatarsViewPager(this.o0);
        y09 y09Var = new y09(this, context);
        this.p0 = y09Var;
        this.Z.addView(y09Var, x2f.c(-1.0f, -1));
        frameLayout.addView(this.actionBar);
        ut1 ut1Var = new ut1((byte) 3, context, this);
        this.f = ut1Var;
        ut1Var.setTextColor(getThemedColor(vxb.ei));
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
        this.Z.addView(this.f, x2f.d(-2, -2.0f, 51, 109.0f, -6.0f, 0.0f, 0.0f));
        fz8 fz8Var = new fz8(this, context);
        this.r = fz8Var;
        fz8Var.setEllipsizeByGradient(true);
        this.r.setTextColor(G1(getThemedColor(vxb.v8), null));
        this.r.setTextSizePx(bm.M(13.5f));
        this.r.setGravity(3);
        this.r.setPivotX(bm.M(8.0f));
        this.r.setPivotY(bm.M(8.0f));
        this.r.setPadding(bm.M(4.0f), bm.M(2.0f), bm.M(4.0f), bm.M(2.0f));
        this.r.setFocusable(true);
        this.Z.addView(this.r, x2f.d(-2, -2.0f, 51, 105.0f, -2.0f, 4.0f, 0.0f));
        O1();
        this.Z.addView(this.e0);
        b5b b5bVar = new b5b(context);
        this.T = b5bVar;
        b5bVar.setLayoutParams(x2f.d(32, 32.0f, 3, 103.0f, -2.0f, 0.0f, 0.0f));
        this.T.setResourcesProvider(this.A0);
        P1();
        byte b6 = 10;
        this.T.setDelegate(new tx8(this, b6));
        this.T.setOnClickListener(new zx8(this, b6));
        TLRPC.UserFull userFull5 = this.w2;
        if (userFull5 != null) {
            this.T.set(userFull5.stars_rating);
        }
        this.Z.addView(this.T);
        int i6 = i2;
        this.v0 = new gz8(this, context, this.currentAccount, a(), this.q1, this.Y, this.f0, this.A0, context);
        t4(false);
        TLRPC.UserFull userFull6 = this.w2;
        if (userFull6 != null) {
            this.v0.setStories(userFull6.stories);
        } else {
            TLRPC.ChatFull chatFull3 = this.v2;
            if (chatFull3 != null) {
                this.v0.setStories(chatFull3.stories);
            }
        }
        dz8 dz8Var3 = this.f0;
        if (dz8Var3 != null) {
            dz8Var3.setHasStories(Y2());
        }
        this.Z.addView(this.v0, x2f.c(-1.0f, -1));
        i39 i39Var = new i39(context, this.currentAccount, a(), this.Y);
        this.w0 = i39Var;
        i39Var.setBubbles(this.H5);
        this.Z.addView(this.w0, 0, x2f.c(-1.0f, -1));
        View frontLayer = this.w0.getFrontLayer();
        if (frontLayer != null) {
            j7a j7aVar = this.Z;
            r9 = 1;
            j7aVar.addView(frontLayer, j7aVar.indexOfChild(this.u0) + 1, x2f.c(-1.0f, -1));
        } else {
            r9 = 1;
        }
        p4(r9);
        db9 db9Var = new db9(context);
        this.s = db9Var;
        if (this.a0 != null) {
            db9Var.setVisibility(8);
        }
        y4();
        if (this.e1 == 0) {
            this.s.setImageResource(R.drawable.profile_discuss);
            this.s.setContentDescription(fi6.L0(2131743110));
        } else if (this.r0 != null) {
            this.V = new ab9(R.raw.camera_outline, bm.M(56.0f), bm.M(56.0f), false, null);
            this.W = new ab9(R.raw.camera_outline, bm.M(42.0f), bm.M(42.0f), false, null);
            sx8 sx8Var2 = this.a0;
            if (sx8Var2 != null) {
                sx8Var2.e();
                this.a0.a();
                this.a0.b();
                this.a0.c();
                sx8 sx8Var3 = this.a0;
                if (sx8Var3.G) {
                    sx8Var3.G = false;
                    sx8Var3.d();
                }
            } else {
                this.s.setAnimation(this.V);
                this.s.setContentDescription(fi6.L0(2131754901));
                this.s.setPadding(bm.M(2.0f), 0, 0, bm.M(2.0f));
            }
        } else {
            sx8 sx8Var4 = this.a0;
            if (sx8Var4 != 0) {
                sx8Var4.o(0, r9);
            }
            this.s.setImageResource(R.drawable.profile_newmsg);
            this.s.setContentDescription(fi6.L0(2131754814));
        }
        this.s.setScaleType(scaleType);
        frameLayout.addView(this.s, x2f.d(60, 60.0f, 53, 0.0f, 0.0f, 16.0f, 0.0f));
        this.s.setOnClickListener(new zx8(this, (byte) 11));
        Z2(false);
        if (i6 != -1 && obj != null) {
            this.s.setTag(0);
            this.s.setScaleX(0.2f);
            this.s.setScaleY(0.2f);
            this.s.setAlpha(0.0f);
        }
        this.a.setOnScrollListener(new az8(this, r9));
        UndoView undoView = new UndoView(context, null, false, this.A0);
        this.M = undoView;
        frameLayout.addView(undoView, x2f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.k2 = ofFloat;
        byte b7 = 0;
        ofFloat.addUpdateListener(new wx8(this, b7));
        this.k2.setInterpolator(f73Var);
        this.k2.addListener(new iz8(this, b7));
        q4();
        W();
        sm5 sm5Var = new sm5(getContext(), 3);
        sm5Var.q(r9);
        sm5Var.h = bm.M(310.0f);
        sm5Var.d = 2300L;
        sm5Var.U = r9;
        sm5Var.e = r9;
        sm5Var.n(11.0f, 6.0f, 11.0f, 7.0f);
        sm5Var.v0 = bm.M(4.0f);
        this.X = sm5Var;
        sm5Var.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        this.X.l(getBaseSimpleGlass().c);
        frameLayout.addView(this.X, x2f.e(-1, ov7.f2, 55));
        this.O.setForwardRestrictedHint(this.X);
        jz8 jz8Var = new jz8(this, (ViewGroup) getParentActivity().getWindow().getDecorView(), frameLayout);
        this.Z4 = jz8Var;
        jz8Var.E = new kz8(this);
        this.o0.setPinchToZoomHelper(jz8Var);
        byte b8 = 0;
        this.y0.setAlpha(0);
        this.z0.setColor(getThemedColor(vxb.c6));
        v4();
        lz8 lz8Var = new lz8(b8, context, this);
        this.U = lz8Var;
        int i7 = vxb.X5;
        lz8Var.setForeground(new ColorDrawable(hp2.o(getThemedColor(i7), 100)));
        this.U.setFocusable(false);
        this.U.setImportantForAccessibility(2);
        this.U.setOnClickListener(new zx8(this, b8));
        this.U.setVisibility(8);
        this.U.setFitsSystemWindows(r9);
        this.s5.addView(this.U, x2f.c(-1.0f, -1));
        T1();
        if (this.s1) {
            i3 = 87;
            this.s5.addView(this.y5, x2f.e(-1, 60, 87));
        } else {
            i3 = 87;
        }
        sx8 sx8Var5 = this.a0;
        if (sx8Var5 != null && sx8Var5.k()) {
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
        xyb.h(i7, this.A0, frameLayout2);
        View view = new View(context);
        xyb.h(vxb.X6, this.A0, view);
        this.E5.addView(view, x2f.d(-1, 1.0f / bm.p, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.F5 = new o61(context, this.A0);
        this.F5.h(fi6.L0(2131745586), false);
        this.E5.addView(this.F5, x2f.d(-1, 48.0f, ov7.D1, 10.0f, (1.0f / bm.p) + 10.0f, 10.0f, 10.0f));
        this.F5.setOnClickListener(new zx8(this, r9));
        this.E5.setVisibility(8);
        this.E5.setTranslationY(bm.M(69.0f));
        this.s5.addView(this.E5, x2f.e(-1, -2, i3));
        this.l7 = new nh0(this, mrcVar, (byte) 8);
        M3();
        View view2 = this.fragmentView;
        tx8 tx8Var = new tx8(this, (byte) 3);
        WeakHashMap weakHashMap = jrc.a;
        brc.i(view2, tx8Var);
        return this.fragmentView;
    }

    @Override // ara
    public final ag9 d() {
        return this.a;
    }

    public final void d2() {
        if (this.a == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Y.getLayoutParams();
        float i = ds1.i(layoutParams.width, this.c2, 0.5f, this.a.getMeasuredWidth() / 2.0f);
        this.a2 = i;
        if (this.G1) {
            i = bm.U1(this.C6, i, this.T1);
            this.a2 = i;
        }
        this.Y.setTranslationX(i);
    }

    public final void d3(boolean z) {
        boolean z2 = false;
        if (this.e1 != 0) {
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e1));
            if (X1 != null) {
                TLRPC.UserFull userFull = this.w2;
                if (userFull != null && userFull.video_calls_available) {
                    z2 = true;
                }
                zuc.m(X1, z, z2, getParentActivity(), this.w2, getAccountInstance());
                return;
            }
            return;
        }
        if (this.f1 != 0) {
            ze2 g1 = getMessagesController().g1(this.f1, false, null);
            TLRPC.Chat chat = this.F2;
            if (g1 != null) {
                zuc.l(chat, null, false, null, getParentActivity(), this, getAccountInstance());
                return;
            }
            k5 accountInstance = getAccountInstance();
            if (getParentActivity() != null) {
                l26.y0(getParentActivity(), -chat.id, accountInstance, new bd8((Object) chat, (Object) this, (Object) accountInstance, (byte) 20));
            }
        }
    }

    public final void d4() {
        if (this.simpleActionBar != null) {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null && aVar.getVisibility() != 4) {
                this.actionBar.setVisibility(4);
            }
            float J1 = 1.0f - ((1.0f - J1()) * this.simpleActionBar.getActionModeFactor());
            j7a j7aVar = this.Z;
            if (j7aVar == null || this.R1 == J1) {
                return;
            }
            this.R1 = J1;
            j7aVar.invalidate();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatParticipant chatParticipant;
        v09 v09Var;
        dr5 dr5Var;
        TLRPC.ChatFull chatFull;
        TLRPC.User X1;
        TLRPC.ChatFull chatFull2;
        TLRPC.ChatFull chatFull3;
        TLRPC.Chat chat;
        uy8 uy8Var;
        uy8 uy8Var2;
        kf9 kf9Var;
        byte b = 21;
        if (i == ov7.G5 || i == ov7.s3) {
            if (bf2.R(ij7.s1(this.currentAccount).M0(Long.valueOf(this.f1)))) {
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
            int i4 = ij7.w5;
            Object[] objArr2 = ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0 && (intValue & TLObject.FLAG_19) == 0) ? false : true;
            if (this.e1 != 0) {
                if (objArr2 != false) {
                    p4(true);
                }
                if ((intValue & 1024) == 0 || (uy8Var2 = this.a) == null || (kf9Var = (kf9) uy8Var2.N(this.H3, false)) == null) {
                    return;
                }
                this.d.t(kf9Var, this.H3);
                return;
            }
            if (this.f1 != 0) {
                int i5 = intValue & TLObject.FLAG_13;
                if (i5 != 0 || (intValue & 8) != 0 || (intValue & 16) != 0 || (intValue & 32) != 0 || (intValue & 4) != 0 || (524288 & intValue) != 0) {
                    if (i5 != 0) {
                        k4(true, false);
                    } else {
                        n4(true);
                    }
                    p4(true);
                }
                if (!objArr2 == true || (uy8Var = this.a) == null) {
                    return;
                }
                int childCount = uy8Var.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt = this.a.getChildAt(i6);
                    if (childAt instanceof tkc) {
                        ((tkc) childAt).i(intValue);
                    }
                }
                return;
            }
            return;
        }
        if (i == ov7.i1) {
            Long l = (Long) objArr[0];
            if (this.v2 == null || (chat = this.F2) == null || chat.id != l.longValue()) {
                return;
            }
            this.v2.online_count = ((Integer) objArr[1]).intValue();
            n4(true);
            p4(false);
            return;
        }
        if (i == ov7.N || i == ov7.d1) {
            R1(true);
            return;
        }
        if (i == ov7.c0) {
            if (this.j1) {
                bm.f3(new bl8(this, objArr, (byte) 26));
                return;
            }
            return;
        }
        if (i == ov7.a0) {
            TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) objArr[0];
            TLRPC.EncryptedChat encryptedChat2 = this.E2;
            if (encryptedChat2 == null || encryptedChat.id != encryptedChat2.id) {
                return;
            }
            this.E2 = encryptedChat;
            k4(false, false);
            a64 a64Var = this.Y1;
            if (a64Var != null) {
                a64Var.i();
                return;
            }
            return;
        }
        if (i == ov7.i0) {
            boolean z2 = this.k1;
            boolean z3 = getMessagesController().z0.indexOfKey(this.e1) >= 0;
            this.k1 = z3;
            if (z2 != z3) {
                R1(true);
                k4(false, false);
                return;
            }
            return;
        }
        if (i == ov7.x2) {
            Long l2 = (Long) objArr[0];
            if (this.F2 != null) {
                long longValue = l2.longValue();
                TLRPC.Chat chat2 = this.F2;
                if (longValue == chat2.id && bf2.w(14, chat2)) {
                    TLRPC.ChatFull N0 = ij7.s1(this.currentAccount).N0(l2.longValue());
                    if (N0 != null) {
                        TLRPC.ChatFull chatFull4 = this.v2;
                        if (chatFull4 != null) {
                            N0.participants = chatFull4.participants;
                        }
                        this.v2 = N0;
                    }
                    sy8 sy8Var = this.O;
                    if (sy8Var != null) {
                        sy8Var.setChatInfo(this.v2);
                    }
                    TLRPC.ChatFull chatFull5 = this.v2;
                    if (chatFull5 != null) {
                        TLRPC.InputGroupCall inputGroupCall = chatFull5.call;
                        boolean z4 = this.p1;
                        if (inputGroupCall != null ? z4 : !z4) {
                            R1(false);
                        }
                    }
                    gz8 gz8Var = this.v0;
                    if (gz8Var != null && (chatFull3 = this.v2) != null) {
                        gz8Var.setStories(chatFull3.stories);
                    }
                    i39 i39Var = this.w0;
                    if (i39Var != null) {
                        i39Var.c();
                    }
                    dz8 dz8Var = this.f0;
                    if (dz8Var != null) {
                        dz8Var.setHasStories(Y2());
                    }
                    if (l2.longValue() != 0) {
                        boolean z5 = o21.a;
                        r7 = (getMessagesController().O3() || (chatFull2 = this.v2) == null || !chatFull2.stargifts_available) ? false : true;
                        this.T0.Q(38, r7);
                        sx8 sx8Var = this.a0;
                        if (sx8Var != null) {
                            sx8Var.o(3, r7);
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
        if (i == ov7.V) {
            TLRPC.ChatFull chatFull6 = (TLRPC.ChatFull) objArr[0];
            if (this.e1 != 0 && (X1 = getMessagesController().X1(Long.valueOf(this.e1))) != null && chatFull6.id == X1.linked_community_id) {
                k4(true, false);
            }
            TLRPC.Chat chat3 = this.F2;
            if (chat3 != null && chatFull6.id == chat3.linked_community_id) {
                k4(true, false);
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
                b2();
                ez8 ez8Var = this.o0;
                if (ez8Var != null && !this.q1) {
                    ez8Var.setChatInfo(this.v2);
                }
                k4(true, false);
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.f1));
                if (M0 != null) {
                    this.F2 = M0;
                    R1(true);
                }
                a64 a64Var2 = this.Y1;
                if (a64Var2 != null) {
                    a64Var2.i();
                }
                if (this.F2.megagroup && (objArr3 != false || !booleanValue)) {
                    i2(true);
                }
                T3();
                v4();
                gz8 gz8Var2 = this.v0;
                if (gz8Var2 != null && (chatFull = this.v2) != null) {
                    gz8Var2.setStories(chatFull.stories);
                }
                i39 i39Var2 = this.w0;
                if (i39Var2 != null) {
                    i39Var2.c();
                }
                dz8 dz8Var2 = this.f0;
                if (dz8Var2 != null) {
                    dz8Var2.setHasStories(Y2());
                }
                sy8 sy8Var2 = this.O;
                if (sy8Var2 != null) {
                    sy8Var2.setChatInfo(this.v2);
                    return;
                }
                return;
            }
            return;
        }
        if (i == ov7.s) {
            removeSelfFromStack(true);
            return;
        }
        if (i == ov7.u) {
            long longValue2 = ((Long) objArr[0]).longValue();
            boolean booleanValue2 = ((Boolean) objArr[1]).booleanValue();
            if (longValue2 == a() && (dr5Var = this.parentLayout) != null && dr5Var.getFragmentStack().contains(this)) {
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
        if (i == ov7.F0) {
            TL_bots.BotInfo botInfo = (TL_bots.BotInfo) objArr[0];
            if (botInfo.user_id == this.e1) {
                this.G2 = botInfo;
                k4(false, false);
                return;
            }
            return;
        }
        byte b2 = 20;
        if (i == ov7.G0) {
            if (((Long) objArr[0]).longValue() == this.e1) {
                TLRPC.UserFull userFull = (TLRPC.UserFull) objArr[1];
                this.w2 = userFull;
                b5b b5bVar = this.T;
                if (b5bVar != null) {
                    b5bVar.set(userFull.stars_rating);
                }
                gz8 gz8Var3 = this.v0;
                if (gz8Var3 != null) {
                    gz8Var3.setStories(this.w2.stories);
                }
                i39 i39Var3 = this.w0;
                if (i39Var3 != null) {
                    i39Var3.c();
                }
                dz8 dz8Var3 = this.f0;
                if (dz8Var3 != null) {
                    dz8Var3.setHasStories(Y2());
                }
                sy8 sy8Var3 = this.O;
                if (sy8Var3 != null) {
                    sy8Var3.setUserInfo(this.w2);
                }
                if (this.r0 != null) {
                    if (this.d != null && !TextUtils.equals(this.w2.about, this.A2)) {
                        this.d.g(this.X2);
                    }
                    if (this.s1) {
                        k4(false, false);
                    }
                } else {
                    if (this.G1 || this.L0) {
                        this.I1 = true;
                    } else {
                        R1(true);
                    }
                    k4(false, false);
                    sy8 sy8Var4 = this.O;
                    if (sy8Var4 != null) {
                        sy8Var4.setCommonGroupsCount(this.w2.common_chats_count);
                        W();
                        fsa fsaVar = this.R;
                        if (fsaVar == null || fsaVar.E) {
                            resumeDelayedFragmentAnimation();
                            Z2(true);
                        }
                    }
                }
                T3();
                v4();
                if (this.x2 == null && !D2()) {
                    v19 v19Var = new v19(this.currentAccount);
                    this.x2 = v19Var;
                    nc6 nc6Var = new nc6(this, (byte) 19);
                    if (v19Var.c) {
                        nc6Var.run();
                    } else {
                        v19Var.h.add(nc6Var);
                    }
                    this.x2.b(this.w2);
                }
                if (!D2()) {
                    m19 m19Var = this.z2;
                    m19 c = m19.c(this.currentAccount, this.w2, m19Var);
                    this.z2 = c;
                    this.y2 = c != m19Var;
                    if (c != null) {
                        nc6 nc6Var2 = new nc6(this, b2);
                        if (c.b) {
                            nc6Var2.run();
                        } else {
                            c.h.add(nc6Var2);
                        }
                    }
                }
                if (this.T0 != null) {
                    boolean y2 = y2();
                    fva fvaVar = this.T0;
                    if (y2) {
                        fvaVar.S(44);
                    } else {
                        fvaVar.u(44);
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
        if (i == ov7.m0) {
            return;
        }
        if (i == 1) {
            if (((Boolean) objArr[2]).booleanValue() || a() != ((Long) objArr[0]).longValue()) {
                return;
            }
            ArrayList arrayList = (ArrayList) objArr[1];
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                xa7 xa7Var = (xa7) arrayList.get(i7);
                if (this.E2 != null) {
                    TLRPC.MessageAction messageAction = xa7Var.k.action;
                    if ((messageAction instanceof TLRPC.TL_messageEncryptedAction) && (messageAction.encryptedAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL) && (v09Var = this.d) != null) {
                        v09Var.f();
                    }
                }
            }
            return;
        }
        if (i == ov7.n4) {
            uy8 uy8Var3 = this.a;
            if (uy8Var3 != null) {
                uy8Var3.m1();
                return;
            }
            return;
        }
        if (i == ov7.C4) {
            k4(false, false);
            return;
        }
        if (i == ov7.u1) {
            int i8 = this.d3;
            int i9 = this.b3;
            int i10 = this.Z2;
            q4();
            v09 v09Var2 = this.d;
            if (v09Var2 != null) {
                if (i8 == this.d3 && i9 == this.b3 && i10 == this.Z2) {
                    return;
                }
                v09Var2.f();
                return;
            }
            return;
        }
        if (i == ov7.v5) {
            if (this.q1) {
                p4(false);
                return;
            }
            return;
        }
        if (i == ov7.F1) {
            g19 g19Var = this.e;
            if (g19Var != null) {
                g19Var.c = g19.I(this);
                this.e.w.clear();
                this.e.K();
                g19 g19Var2 = this.e;
                g19Var2.J(g19Var2.E);
                return;
            }
            return;
        }
        if (i == ov7.e0) {
            p4(false);
            return;
        }
        if (i == ov7.A5 || i == ov7.K5) {
            dz8 dz8Var4 = this.f0;
            if (dz8Var4 != null) {
                dz8Var4.setHasStories(Y2());
                this.f0.setRoundRadiusForExpand((int) bm.U1(w2(), 0.0f, this.l2));
            }
            gz8 gz8Var4 = this.v0;
            if (gz8Var4 != null) {
                TLRPC.UserFull userFull3 = this.w2;
                if (userFull3 != null) {
                    gz8Var4.setStories(userFull3.stories);
                    return;
                }
                TLRPC.ChatFull chatFull8 = this.v2;
                if (chatFull8 != null) {
                    gz8Var4.setStories(chatFull8.stories);
                    return;
                }
                return;
            }
            return;
        }
        if (i == ov7.l3) {
            fva fvaVar2 = this.T0;
            if (fvaVar2 != null) {
                TL_account.RequirementToContact P2 = getMessagesController().P2(this.e1);
                if (P2 != null && !(P2 instanceof TL_account.requirementToContactEmpty)) {
                    r7 = false;
                }
                fvaVar2.Q(20, r7);
            }
            W3();
            return;
        }
        if (i == ov7.k5) {
            W3();
            return;
        }
        if (i == ov7.B3) {
            k4(false, false);
            return;
        }
        if (i == ov7.F3) {
            k4(false, false);
            return;
        }
        if (i == ov7.G3) {
            k4(false, false);
            return;
        }
        if (i == ov7.A1) {
            if (a() == ((Long) objArr[0]).longValue()) {
                dr5 dr5Var2 = this.parentLayout;
                if (dr5Var2 == null || dr5Var2.getLastFragment() != this) {
                    removeSelfFromStack();
                    return;
                } else {
                    finishFragment();
                    return;
                }
            }
            return;
        }
        if (i == ov7.i3) {
            long longValue3 = ((Long) objArr[0]).longValue();
            if (this.N4 >= 0 || longValue3 != a()) {
                return;
            }
            q4();
            W();
            v09 v09Var3 = this.d;
            if (v09Var3 != null) {
                v09Var3.f();
                return;
            }
            return;
        }
        if (i == ov7.J3) {
            if (((Long) objArr[0]).longValue() != a() || D2()) {
                return;
            }
            if (this.N4 >= 0) {
                sy8 sy8Var5 = this.O;
                if (sy8Var5 != null) {
                    sy8Var5.S1(true);
                    return;
                }
                return;
            }
            q4();
            W();
            v09 v09Var4 = this.d;
            if (v09Var4 != null) {
                v09Var4.f();
            }
            bm.f3(new nc6(this, b));
            return;
        }
        if (i == ov7.Z3) {
            if (((Long) objArr[0]).longValue() != a() || this.e1 <= 0) {
                return;
            }
            TLRPC.UserFull Y1 = getMessagesController().Y1(this.e1);
            if (Y1 != null) {
                this.w2 = Y1;
            }
            q4();
            W();
            uy8 uy8Var4 = this.a;
            if (uy8Var4 != null && uy8Var4.f0()) {
                this.a.post(new nc6(this, (byte) 22));
                return;
            }
            v09 v09Var5 = this.d;
            if (v09Var5 != null) {
                v09Var5.f();
                return;
            }
            return;
        }
        if (i != ov7.a4) {
            return;
        }
        long longValue4 = ((Long) objArr[0]).longValue();
        long longValue5 = ((Long) objArr[1]).longValue();
        TLRPC.Chat chat4 = this.F2;
        if (chat4 == null || chat4.id != longValue4) {
            return;
        }
        String str = (String) objArr[2];
        ro6 ro6Var = this.C1;
        if (ro6Var != null && (chatParticipant = (TLRPC.ChatParticipant) ro6Var.f(longValue5)) != null) {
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
        gu5 gu5Var = this.r0;
        if (gu5Var == null || !gu5Var.f(this.visibleDialog)) {
            super.dismissCurrentDialog();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean dismissDialogOnPause(Dialog dialog) {
        gu5 gu5Var = this.r0;
        return (gu5Var == null || dialog != gu5Var.c) && super.dismissDialogOnPause(dialog);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override // fu5
    public final boolean e() {
        return true;
    }

    public final int e2() {
        if (this.e1 == 0 || this.r0 == null || this.s1) {
            return bm.M(74 + ((this.L4 || this.M4) ? 25 : 0));
        }
        return 0;
    }

    public final void e3() {
        TLRPC.UserFull userFull = this.w2;
        if (userFull == null || !klc.c(userFull)) {
            if (this.F2 != null) {
                um5.h.a();
            }
            showDialog(new n35(getParentActivity(), this.currentAccount, a(), null, null));
        } else {
            org.telegram.ui.ActionBar.e S = LaunchActivity.S();
            if (S != null) {
                o40.w(fi6.a0(null, null, 2131743300, ri3.s(a())), m41.b0(S), R.raw.error, 36);
            }
        }
    }

    public final void e4() {
        float f = 0.0f;
        if (!this.q1 && !this.G1) {
            int e2 = e2();
            f = e2 > 0 ? c4f.a(1.0f - (this.Q1 / e2), 0.0f, 1.0f) : c4f.a((this.d2 - 0.6f) / 0.4f, 0.0f, 1.0f);
        }
        float f2 = this.U5;
        if (f2 != f) {
            boolean z = ((f2 > 0.5f ? 1 : (f2 == 0.5f ? 0 : -1)) > 0) != ((f > 0.5f ? 1 : (f == 0.5f ? 0 : -1)) > 0);
            this.U5 = f;
            ut1 ut1Var = this.f;
            if (ut1Var != null) {
                ut1Var.setTextColor(this.X5);
            }
            fz8 fz8Var = this.r;
            if (fz8Var != null) {
                fz8Var.setTextColor(this.Y5);
            }
            X3();
            if (z) {
                ov7.e().k(ov7.w4, Boolean.TRUE);
            }
            j19 j19Var = this.d1;
            if (j19Var != null) {
                j19Var.invalidate();
            }
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
        }
        h4();
        g4();
    }

    @Override // ara
    public final TLRPC.Chat f() {
        return this.F2;
    }

    public final int f2(ImageReceiver imageReceiver) {
        return imageReceiver.t() instanceof jnc ? ((jnc) imageReceiver.t()).a.a() : bm.p(this.f0.getImageReceiver().n());
    }

    public final void f3(boolean z) {
        boolean[] zArr = {true};
        getMessagesController().k(this.F2.id, getUserConfig().f(), null, this, true, new ey6((Object) this, z, (Object) zArr, (byte) 15), new ug((Object) this, (Object) zArr, z, (Object) this.parentLayout.getLastFragment(), (byte) 5));
        ov7.e().k(ov7.N4, new Object[0]);
    }

    public final void f4() {
        sy8 sy8Var = this.O;
        if (sy8Var == null || this.s6 == 0) {
            return;
        }
        int i = 0;
        if (sy8Var.isAttachedToWindow()) {
            int max = Math.max(0, this.O.getTopPanelShift()) + (this.H5 ? bm.M(44.0f) : 0);
            i = this.O.getParent() == this.a ? Math.max(0, max - Math.max(0, (int) this.O.getY())) : max;
        }
        int i2 = this.s6 + i;
        F3(i2, this.V5);
        F3(i2, this.q6);
    }

    @Override // ara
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
                    if (bf2.T(this.F2)) {
                        channelParticipant = ((TLRPC.TL_chatChannelParticipant) chatParticipant).channelParticipant;
                        str = channelParticipant.rank;
                        z7 = channelParticipant instanceof TLRPC.TL_channelParticipantCreator;
                        z6 = z7 || (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin);
                        z3 = z13;
                        getMessagesController().X1(Long.valueOf(chatParticipant.user_id));
                        z9 = bf2.w(4, this.F2);
                        z10 = bf2.w(25, this.F2) && (!z6 || ((!z7 && channelParticipant.can_edit) || z3));
                        if (z7 || ((channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !channelParticipant.can_edit)) {
                            z9 = false;
                            z10 = false;
                        }
                        if ((z3 || (channelParticipant instanceof TLRPC.TL_channelParticipantSelf)) && bf2.h(this.F2)) {
                            z10 = true;
                        }
                        z8 = bf2.w(2, this.F2) && (!((channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) || z7) || channelParticipant.can_edit);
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
                        z8 = chat2.creator || ((chatParticipant instanceof TLRPC.TL_chatParticipant) && (bf2.w(2, chat2) || chatParticipant.inviter_id == getUserConfig().e()));
                        TLRPC.Chat chat3 = this.F2;
                        z9 = chat3.creator;
                        z10 = (bf2.w(25, chat3) && (!z6 || ((!z7 && chatParticipant.inviter_id == getUserConfig().e()) || z3))) || (z3 && bf2.h(this.F2));
                        chat = this.F2;
                        z11 = chat.creator;
                        channelParticipant = null;
                    }
                    if (!z3) {
                        z12 = z8;
                    } else if (bf2.h(chat) || (z6 && bf2.w(25, this.F2))) {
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
                    ux8 ux8Var = new ux8(this, channelParticipant2, X1, chatParticipant, z15, str);
                    String str2 = str;
                    Drawable b1 = view.getParent() instanceof ag9 ? ((ag9) view.getParent()).b1(view, false) : null;
                    q06 K = q06.K(this, view);
                    K.Z(b1);
                    K.w = false;
                    K.l(R.drawable.msg_discussion, fi6.M0(2131745235, null), new vx8(this, X1, b), !z3);
                    if (!z3 && (z9 || z10 || z11 || z12)) {
                        K.k();
                    }
                    K.l((z6 || !TextUtils.isEmpty(str2)) ? R.drawable.menu_tag_edit : R.drawable.menu_tag_plus, fi6.M0(z6 ? 2131751261 : TextUtils.isEmpty(str2) ? 2131754393 : 2131751234, null), new o47(this, X1, str2, z6, z7), z10);
                    byte b2 = 19;
                    K.l(R.drawable.msg_admins, fi6.M0(z15 ? 2131751263 : 2131745181, null), new dl8(ux8Var, b2), z9);
                    K.l(R.drawable.msg_permissions, fi6.M0(2131752515, null), new y88((Object) this, (Object) channelParticipant2, (Object) chatParticipant, (Object) X1, (Object) ux8Var, (byte) 9), z11);
                    K.m(R.drawable.msg_remove, new bl8(this, chatParticipant, b2), fi6.M0(2131748776, null), z12, true);
                    K.j0 = ov7.T2;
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

    public final float g2() {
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
    public final void g3(View view, float f, float f2, boolean z) {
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
                a4();
                this.a0.setNotifications(p2);
                return;
            }
        } else if (fi6.a0) {
        }
        if (fi6.a0 || f < view.getMeasuredWidth() - bm.M(76.0f)) {
            se2 se2Var = new se2(getParentActivity(), this.currentAccount, null, true, new jj2((Object) this, j3, (byte) 6), this.A0);
            se2Var.e(j3, this.g1, this.n5);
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
            se2Var.d(this, view, f3, f4, z);
            return;
        }
        zw7 zw7Var = (zw7) view;
        boolean z3 = zw7Var.e.h;
        boolean z4 = !z3;
        boolean x = getNotificationsController().x(j3, null, false, false);
        String p = mx7.p(j3, this.g1, false);
        int i = this.currentAccount;
        if (z3) {
            SharedPreferences.Editor edit = ij7.s1(i).Z3.edit();
            if (x) {
                edit.putInt("notify2_" + p, 2);
                j = 1;
            } else {
                edit.remove("notify2_" + p);
                j = 0L;
            }
            getNotificationsController().N(j3);
            if (this.g1 == 0) {
                getMessagesStorage().I1(j3, j);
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
            SharedPreferences.Editor edit2 = ij7.s1(i).Z3.edit();
            if (x) {
                edit2.remove("notify2_" + p);
            } else {
                edit2.putInt("notify2_" + p, 0);
            }
            if (this.g1 == 0) {
                getMessagesStorage().I1(j3, 0L);
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) getMessagesController().T.f(j3);
                if (dialog2 != null) {
                    dialog2.notify_settings = new TLRPC.TL_peerNotifySettings();
                }
            }
            edit2.apply();
        }
        a4();
        getNotificationsController().c0(j3, this.g1, true);
        zw7Var.setChecked(z4);
        m4(true);
    }

    public final void g4() {
        if (this.V5 == null || this.q6 == null) {
            return;
        }
        if (this.H5) {
            int u0 = vxb.u0(vxb.U6, this.A0);
            float g2 = g2();
            if (g2 > 0.0f) {
                Bitmap bitmap = this.G5.a;
                u0 = hp2.f(g2, u0, bitmap == null ? 0 : bitmap.getPixel(bitmap.getWidth() / 2, 0));
            }
            g55 g55Var = this.R5;
            if (g55Var.b != u0) {
                g55Var.a(u0);
                p45[] p45VarArr = {this.S5, this.T5};
                for (int i = 0; i < 2; i++) {
                    p45 p45Var = p45VarArr[i];
                    if (p45Var != null) {
                        p45Var.updateColors();
                        p45Var.invalidateSelf();
                    }
                }
            }
        }
        sy8 sy8Var = this.O;
        boolean z = sy8Var != null && sy8Var.getParent() == this.a && this.O.isAttachedToWindow();
        float max = Math.max(Math.min(this.U5, this.i6), this.n6);
        this.V5.setAlpha(z ? 0.0f : max);
        this.V5.setVisibility((z || max <= 0.0f) ? 8 : 0);
        this.q6.setAlpha(z ? max : 0.0f);
        if (z) {
            this.q6.setTranslationY(-(this.O.getY() + this.a.getY()));
        }
    }

    public float getAvatarAnimationProgress() {
        return this.T1;
    }

    @Override // fu5
    public final vl8 getCloseIntoObject() {
        return null;
    }

    @Override // fu5
    public final String getInitialSearchString() {
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final jm0 getItemOptionsGlassColors() {
        return this.Q5;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final rxb getResourceProvider() {
        return this.A0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        if (this.A0 != null) {
            return null;
        }
        b20 b20Var = new b20(this, (byte) 15);
        ArrayList arrayList = new ArrayList();
        sy8 sy8Var = this.O;
        if (sy8Var != null) {
            arrayList.addAll(sy8Var.getThemeDescriptions());
        }
        arrayList.add(new zyb(this.d1, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.U6));
        arrayList.add(new zyb(this.f0, 0, (Class[]) null, (Paint) null, new Drawable[]{this.q0}, (yyb) null, vxb.X7));
        arrayList.add(new zyb(this.s, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.fi));
        arrayList.add(new zyb(this.s, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.gi));
        arrayList.add(new zyb(this.s, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.hi));
        arrayList.add(new zyb(this.a, 262144, new Class[]{pub.class}, new String[]{"textView"}, (Drawable[]) null, (yyb) null, vxb.r6));
        arrayList.add(new zyb(this.a, 262144, new Class[]{pub.class}, new String[]{"textView"}, (Drawable[]) null, (yyb) null, vxb.j7));
        arrayList.add(new zyb(this.a, 262144, new Class[]{pub.class}, new String[]{"textView"}, (Drawable[]) null, (yyb) null, vxb.i6));
        arrayList.add(new zyb(this.a, 262144, new Class[]{pub.class}, new String[]{"textView"}, (Drawable[]) null, (yyb) null, vxb.o6));
        arrayList.add(new zyb(this.a, 262144, new Class[]{pub.class}, new String[]{"imageView"}, (Drawable[]) null, (yyb) null, vxb.p6));
        arrayList.add(new zyb(this.a, 0, new Class[]{jla.class}, new String[]{"detailTextView"}, (Drawable[]) null, (yyb) null, vxb.t6));
        int i = vxb.Bi;
        arrayList.add(new zyb(this.a, 0, new Class[]{jla.class}, new String[]{"yesButton"}, (Drawable[]) null, (yyb) null, i));
        int i2 = vxb.xi;
        arrayList.add(new zyb(this.a, 131072, new Class[]{jla.class}, new String[]{"yesButton"}, (Drawable[]) null, (yyb) null, i2));
        int i3 = vxb.zi;
        arrayList.add(new zyb(this.a, 196608, new Class[]{jla.class}, new String[]{"yesButton"}, (Drawable[]) null, (yyb) null, i3));
        arrayList.add(new zyb(this.a, 0, new Class[]{jla.class}, new String[]{"noButton"}, (Drawable[]) null, (yyb) null, i));
        arrayList.add(new zyb(this.a, 131072, new Class[]{jla.class}, new String[]{"noButton"}, (Drawable[]) null, (yyb) null, i2));
        arrayList.add(new zyb(this.a, 196608, new Class[]{jla.class}, new String[]{"noButton"}, (Drawable[]) null, (yyb) null, i3));
        arrayList.add(new zyb(this.a, 0, new Class[]{zw7.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, vxb.G6));
        arrayList.add(new zyb(this.a, 0, new Class[]{zw7.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, vxb.H6));
        arrayList.add(new zyb(this.a, 0, new Class[]{tkc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, b20Var, vxb.h6));
        boolean z = this.o6;
        ut1 ut1Var = this.f;
        Drawable drawable = this.I;
        if (z) {
            arrayList.add(new zyb(ut1Var, 0, (Class[]) null, (Paint) null, new Drawable[]{drawable}, (yyb) null, vxb.xj));
            arrayList.add(new zyb(this.f, 0, (Class[]) null, (Paint) null, new Drawable[]{this.y}, (yyb) null, vxb.X5));
            return arrayList;
        }
        arrayList.add(new zyb(ut1Var, 0, (Class[]) null, (Paint) null, new Drawable[]{drawable}, (yyb) null, vxb.ji));
        arrayList.add(new zyb(this.f, 0, (Class[]) null, (Paint) null, new Drawable[]{this.y}, (yyb) null, vxb.ii));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getThemedColor(int i) {
        return vxb.u0(i, this.A0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Drawable getThemedDrawable(String str) {
        rxb rxbVar = this.A0;
        Drawable drawable = rxbVar != null ? rxbVar.getDrawable(str) : null;
        return drawable != null ? drawable : super.getThemedDrawable(str);
    }

    public final om h2(long j) {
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
        X3();
        return this.H;
    }

    public final void h3() {
        String str;
        TLRPC.UserFull userFull;
        try {
            if (this.e1 != 0) {
                TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e1));
                if (X1 == null) {
                    return;
                }
                if (this.G2 == null || (userFull = this.w2) == null || TextUtils.isEmpty(userFull.about)) {
                    str = String.format("https://" + getMessagesController().P2 + "/%s", klc.p(X1));
                } else {
                    str = String.format("%s https://" + getMessagesController().P2 + "/%s", this.w2.about, klc.p(X1));
                }
            } else if (this.f1 != 0) {
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.f1));
                if (M0 == null) {
                    return;
                }
                TLRPC.ChatFull chatFull = this.v2;
                if (chatFull == null || TextUtils.isEmpty(chatFull.about)) {
                    str = String.format("https://" + getMessagesController().P2 + "/%s", bf2.K(M0, false));
                } else {
                    str = String.format("%s\nhttps://" + getMessagesController().P2 + "/%s", this.v2.about, bf2.K(M0, false));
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
            startActivityForResult(Intent.createChooser(intent, fi6.M0(2131752957, null)), 500);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final void h4() {
        if (this.simpleActionBar == null || this.a6 == null) {
            return;
        }
        s19 s19Var = this.f6;
        if (s19Var != null) {
            float n2 = n2();
            if (s19Var.n != n2) {
                s19Var.n = n2;
                s19Var.b();
            }
            s19 s19Var2 = this.f6;
            float g2 = g2();
            if (s19Var2.o != g2) {
                s19Var2.o = g2;
                s19Var2.b();
            }
        }
        int f = hp2.f(Math.max(this.U5, this.n6), this.W5, j2(vxb.A6));
        if (this.Z5 != f) {
            this.Z5 = f;
            this.simpleActionBar.c0(f, false);
        }
        int K1 = this.b6.K1();
        if (this.h6 != K1) {
            this.h6 = K1;
            this.simpleActionBar.g0();
        }
    }

    public final void i2(boolean z) {
        ro6 ro6Var;
        if (this.B1 || (ro6Var = this.C1) == null || this.v2 == null) {
            return;
        }
        this.B1 = true;
        final int i = (ro6Var.m() == 0 || !z) ? 0 : ov7.W4;
        final TLRPC.TL_channels_getParticipants tL_channels_getParticipants = new TLRPC.TL_channels_getParticipants();
        tL_channels_getParticipants.channel = getMessagesController().h1(this.f1);
        tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsRecent();
        tL_channels_getParticipants.offset = z ? 0 : this.C1.m();
        tL_channels_getParticipants.limit = ov7.d3;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_channels_getParticipants, new RequestDelegate() { // from class: ny8
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                RectF rectF = ProfileActivity.s7;
                bm.g3(new xx8(ProfileActivity.this, tL_error, tLObject, tL_channels_getParticipants, (byte) 1), i);
            }
        }), this.classGuid);
    }

    public final void i3(View view) {
        View view2 = (View) view.getParent();
        if (view2.getTag() != null && ((Integer) view2.getTag()).intValue() == this.M3) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", this.f1);
            bundle.putLong("user_id", this.e1);
            presentFragment(new s89(bundle));
            return;
        }
        if (view2.getTag() == null || ((Integer) view2.getTag()).intValue() != this.V2) {
            return;
        }
        if (this.e1 == getUserConfig().e()) {
            presentFragment(new PremiumPreviewFragment(0, "my_profile_gift"));
        } else if (klc.c(this.w2)) {
            o40.w(fi6.a0(null, null, 2131743300, ri3.s(this.e1)), m41.b0(this), R.raw.error, 36);
        } else {
            showDialog(new n35(getParentActivity(), this.currentAccount, this.e1, null, null));
        }
    }

    public final void i4(boolean z) {
        sy8 sy8Var;
        if (this.T0 != null) {
            boolean z2 = false;
            boolean z3 = !this.o6 && ((sy8Var = this.O) == null || !sy8Var.s0());
            boolean z4 = this.q2;
            G3(this.Q0, z3 && !z4 && this.M0, z);
            G3(this.R0, z3 && !z4 && this.N0, z);
            G3(this.S0, z3 && this.O0, z);
            sy8 sy8Var2 = this.O;
            boolean z5 = (sy8Var2 == null || sy8Var2.J == null || !sy8Var2.h0(sy8Var2.getClosestTab()) || this.O.s0()) ? false : true;
            G3(this.T0, z3, z && !z5);
            sy8 sy8Var3 = this.O;
            if (sy8Var3 != null) {
                boolean z6 = this.o6;
                if (z && !z5) {
                    z2 = true;
                }
                if (sy8Var3.v2 != z6) {
                    sy8Var3.v2 = z6;
                    sy8Var3.C(z, z2);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isActionBarCrossfadeEnabled() {
        return !this.q2;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        int u0;
        if (this.q2) {
            return false;
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null && aVar.C()) {
            u0 = vxb.u0(vxb.q8, this.A0);
        } else {
            if (this.L5 && g2() > 0.5f) {
                return false;
            }
            if (this.o6 || this.U5 > 0.5f) {
                u0 = vxb.u0(vxb.X5, this.A0);
            } else {
                xi7 xi7Var = this.F6;
                u0 = xi7Var != null ? xi7Var.d(vxb.I.o()) : vxb.u0(vxb.m8, this.A0);
            }
        }
        return hp2.h(u0) > 0.699999988079071d;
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
        sy8 sy8Var;
        if (this.w0 != null && motionEvent != null) {
            float[] fArr = this.z6;
            l2(fArr);
        }
        ez8 ez8Var = this.o0;
        Rect rect = this.M2;
        if (ez8Var != null && ez8Var.getVisibility() == 0 && this.o0.getRealCount() > 1) {
            this.o0.getHitRect(rect);
            if (motionEvent != null) {
            }
        }
        if (this.N4 != -1 && (sy8Var = this.O) != null) {
            if (sy8Var.y0()) {
                this.O.getHitRect(rect);
                if (motionEvent == null || rect.contains((int) motionEvent.getX(), ((int) motionEvent.getY()) - this.actionBar.getMeasuredHeight())) {
                    sy8 sy8Var2 = this.O;
                    return sy8Var2.getSelectedTab() == sy8Var2.L0.getFirstTabId();
                }
            }
            return false;
        }
        return true;
    }

    @Override // vp6
    public final k55 j() {
        return getBaseSimpleGlass().e();
    }

    public final int j2(int i) {
        int i2;
        int u0 = vxb.u0(i, this.A0);
        float f = this.K5;
        if (f > 0.0f) {
            if (i == vxb.A6 || i == vxb.d5 || i == vxb.h6 || i == vxb.i6 || i == vxb.j6 || i == vxb.k6 || i == vxb.l6 || i == vxb.m6 || i == vxb.n6 || i == vxb.o6 || i == vxb.p6 || i == vxb.R8 || i == vxb.D6 || i == vxb.p8 || i == vxb.P6 || i == vxb.oi || i == vxb.Rc || i == vxb.Rl || i == vxb.ti || i == vxb.ri || i == vxb.o7 || i == vxb.n7 || i == vxb.q7 || i == vxb.Ql) {
                i2 = -1;
            } else {
                i2 = -922746881;
                if (i != vxb.i9 && i != vxb.j9 && i != vxb.g9 && i != vxb.r7) {
                    if (i != vxb.di && i != vxb.Wd && i != vxb.Di) {
                        if (i == vxb.we || i == vxb.E6) {
                            i2 = 872415231;
                        } else if (i == vxb.G6) {
                            i2 = 1090519039;
                        } else if (i == vxb.W6) {
                            i2 = 452984831;
                        } else if (i == vxb.si) {
                            i2 = 352321535;
                        } else if (i == vxb.Y6) {
                            i2 = 268435455;
                        } else if (i == vxb.ni) {
                            i2 = -1275068417;
                        } else if (i == vxb.f8) {
                            i2 = -4655688;
                        } else if (i == vxb.j7) {
                            i2 = -18248;
                        } else if (i != vxb.F6 && i != vxb.C6) {
                            if (i != vxb.s6 && i != vxb.t6 && i != vxb.u6 && i != vxb.v6 && i != vxb.w6 && i != vxb.x6 && i != vxb.y6 && i != vxb.z6 && i != vxb.B6 && i != vxb.g6 && i != vxb.j5 && i != vxb.k5 && i != vxb.l5 && i != vxb.a9 && i != vxb.k9 && i != vxb.Z6) {
                                if (i == vxb.X6) {
                                    i2 = 620756991;
                                } else if (i == vxb.c6 || i == vxb.d6) {
                                    i2 = 536870911;
                                } else if (i == vxb.A8 || i == vxb.ui) {
                                    i2 = 184549375;
                                } else if (i == vxb.U5) {
                                    i2 = 0;
                                }
                            }
                        }
                    }
                    i2 = -1627389953;
                }
            }
            return f >= 1.0f ? i2 : hp2.f(f, u0, i2);
        }
        return u0;
    }

    public final void j3() {
        ab9 ab9Var;
        if (this.e1 == 0) {
            n3();
            return;
        }
        if (this.r0 == null) {
            m3();
            return;
        }
        TLRPC.User X1 = ij7.s1(this.currentAccount).X1(Long.valueOf(wkc.h(this.currentAccount).e()));
        if (X1 == null) {
            X1 = wkc.h(this.currentAccount).f();
        }
        if (X1 != null) {
            gu5 gu5Var = this.r0;
            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
            gu5Var.n((userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) ? false : true, new nc6(this, (byte) 25), new vi8(this, (byte) 3), 0);
            this.V.I(0);
            this.V.L(43);
            this.W.I(0);
            this.W.L(43);
            sx8 sx8Var = this.a0;
            if (sx8Var != null) {
                px8 i = sx8.i(14, sx8Var.a);
                if (i != null && (ab9Var = i.k) != null) {
                    ab9Var.start();
                }
            } else {
                this.s.d();
            }
            pub pubVar = this.N2;
            if (pubVar != null) {
                pubVar.getImageView().d();
            }
        }
    }

    public final void j4() {
        TLRPC.User X1;
        if (!this.s1 || this.X0 == null || this.W0 == null || (X1 = getMessagesController().X1(Long.valueOf(this.e1))) == null) {
            return;
        }
        boolean z = klc.p(X1) != null;
        this.X0.setIcon(z ? R.drawable.menu_username_change : R.drawable.menu_username_set);
        this.X0.setText(fi6.M0(z ? 2131746262 : 2131746261, null));
        this.W0.setVisibility(klc.p(X1) == null ? 8 : 0);
    }

    public final om k2(TLRPC.EmojiStatus emojiStatus, boolean z) {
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
                this.G.g(s2(), z);
                this.G.m(false, z);
            }
        } else if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
            if ((tL_emojiStatusCollectible.flags & 1) == 0 || tL_emojiStatusCollectible.until > ((int) (System.currentTimeMillis() / 1000))) {
                this.F = Long.valueOf(tL_emojiStatusCollectible.collectible_id);
                this.G.j(tL_emojiStatusCollectible.document_id, z);
                this.G.m(true, z);
            } else {
                this.G.g(s2(), z);
                this.G.m(false, z);
            }
        } else {
            this.G.g(s2(), z);
            this.G.m(false, z);
        }
        X3();
        return this.G;
    }

    public final void k3() {
        Bundle j = zu2.j("addToGroup", true);
        j.putLong("chatId", this.F2.id);
        zi5 zi5Var = new zi5(j);
        TLRPC.ChatFull chatFull = this.v2;
        zi5Var.J = chatFull;
        if (chatFull != null && chatFull.participants != null) {
            ro6 ro6Var = new ro6();
            for (int i = 0; i < this.v2.participants.participants.size(); i++) {
                ro6Var.k(this.v2.participants.participants.get(i).user_id, null);
            }
            zi5Var.K = ro6Var;
        }
        zi5Var.y = new tx8(this, (byte) 9);
        presentFragment(zi5Var);
    }

    public final void k4(boolean z, boolean z2) {
        if (this.d == null) {
            if (z) {
                n4(false);
            }
            q4();
            return;
        }
        if (!z2 && this.a.isInLayout()) {
            uy8 uy8Var = this.a;
            if (uy8Var.H) {
                uy8Var.post(new ec8((byte) 2, (Object) this, z));
                return;
            }
            return;
        }
        g09 g09Var = new g09(this);
        g09Var.a = this.O2;
        g09Var.e(g09Var.b);
        ArrayList arrayList = g09Var.d;
        arrayList.clear();
        ArrayList arrayList2 = g09Var.e;
        arrayList2.clear();
        arrayList.addAll(this.U4);
        arrayList2.addAll(this.V4);
        g09Var.f = this.x4;
        g09Var.g = this.y4;
        if (z) {
            n4(false);
        }
        u3();
        q4();
        g09Var.e(g09Var.c);
        try {
            n68.a(g09Var, true).c(this.d);
        } catch (Exception e) {
            zf4.g(e, true);
            this.d.f();
        }
        int i = this.J6;
        if (i >= 0) {
            this.c.g1(i, this.K6 - this.a.getPaddingTop());
        }
        bm.Y3(this.a);
    }

    public final void l2(float[] fArr) {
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
    public final void l3(boolean z) {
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
            ez8 ez8Var = this.o0;
            int realPosition = ez8Var != null ? ez8Var.getRealPosition() : 0;
            ez8 ez8Var2 = this.o0;
            qt5 qt5Var = null;
            qt5 G = ez8Var2 != null ? ez8Var2.G(realPosition) : null;
            ez8 ez8Var3 = this.o0;
            TLRPC.Photo F = ez8Var3 != null ? ez8Var3.F(realPosition) : null;
            long j = this.e1;
            qz8 qz8Var = this.q5;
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
                if (F != null && !F.video_sizes.isEmpty() && (y = uf4.y(1000, F.video_sizes)) != null) {
                    qt5Var = qt5.j(y, F);
                }
                PhotoViewer.r0().m1(null, fileLocation3, G, qt5Var, null, null, null, 0, qz8Var, null, 0L, 0L, 0L, true, null, null);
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
            if (F != null && !F.video_sizes.isEmpty() && (y2 = uf4.y(1000, F.video_sizes)) != null) {
                qt5Var = qt5.j(y2, F);
            }
            PhotoViewer.r0().m1(null, fileLocation4, G, qt5Var, null, null, null, 0, qz8Var, null, 0L, 0L, 0L, true, null, null);
        }
    }

    public final void l4() {
        if (this.c0 == null || this.r == null) {
            return;
        }
        int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? bm.m : 0);
        boolean z = this.G1;
        if (z && this.J1 == 2 && this.Y != null) {
            this.c0.setAlpha(this.T1);
            this.c0.f(bm.M(74.0f) + this.a.getMeasuredWidth(), e2() - bm.M(74.0f));
            return;
        }
        if (z) {
            this.c0.setAlpha(this.T1);
        }
        float f = currentActionBarHeight;
        float M = this.Q1 + f + bm.M(74.0f);
        float min = Math.min(e2(), M - f);
        this.c0.f(M - min, min - bm.M(74.0f));
    }

    public final int m2() {
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        return org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + ((aVar == null || !aVar.getOccupyStatusBar()) ? 0 : bm.m);
    }

    public final void m3() {
        TLRPC.User X1;
        if (this.e1 == 0 || c2() || (X1 = getMessagesController().X1(Long.valueOf(this.e1))) == null || (X1 instanceof TLRPC.TL_userEmpty)) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", this.e1);
        if (getMessagesController().C(bundle, this, null, null)) {
            boolean z = this.arguments.getBoolean("removeFragmentOnChatOpen", true);
            if (!bm.R1() && z) {
                ov7 notificationCenter = getNotificationCenter();
                int i = ov7.s;
                notificationCenter.n(this, i);
                getNotificationCenter().k(i, new Object[0]);
            }
            int i2 = getArguments().getInt("nearby_distance", -1);
            if (i2 >= 0) {
                bundle.putInt("nearby_distance", i2);
            }
            gw1 gw1Var = new gw1(bundle);
            my6 mediaDataController = getMediaDataController();
            TLRPC.Document document = mediaDataController.z0;
            mediaDataController.p1();
            gw1Var.da = document;
            gw1Var.ea = false;
            presentFragment(gw1Var, z);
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
    public final void m4(boolean z) {
        int i;
        v09 v09Var;
        if (z && (i = this.O3) >= 0 && (v09Var = this.d) != null) {
            v09Var.g(i);
        }
        sx8 sx8Var = this.a0;
        if (sx8Var == null || this.s1) {
            return;
        }
        SharedPreferences sharedPreferences = ij7.s1(this.currentAccount).Z3;
        long j = this.i1;
        if (j == 0) {
            j = this.e1;
            if (j == 0) {
                j = -this.f1;
            }
        }
        long j2 = j;
        boolean z2 = false;
        String p = mx7.p(j2, this.g1, false);
        boolean contains = sharedPreferences.contains("notify2_" + p);
        int g = a37.g("notify2_", p, sharedPreferences, 0);
        int g2 = a37.g("notifyuntil_", p, sharedPreferences, 0);
        if (g != 3 || g2 == Integer.MAX_VALUE) {
            if (g == 0) {
                if (!contains) {
                    z2 = getNotificationsController().x(j2, null, false, false);
                }
                z2 = true;
            }
        }
        sx8Var.setNotifications(z2);
    }

    public final float n2() {
        return (1.0f - g2()) * Math.max(this.U5, this.n6);
    }

    public final void n3() {
        TLRPC.ChatFull chatFull = this.v2;
        if (chatFull == null || chatFull.linked_chat_id == 0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", this.v2.linked_chat_id);
        if (getMessagesController().C(bundle, this, null, null)) {
            presentFragment(new gw1(bundle));
        }
    }

    public final void n4(boolean z) {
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
                    i2 = go4.g(i, i2, 1, arrayList);
                }
                i = TLObject.FLAG_31;
                i2 = go4.g(i, i2, 1, arrayList);
            } else {
                try {
                    break;
                } catch (Exception e) {
                    zf4.g(e, true);
                }
            }
        }
        Collections.sort(this.D2, Comparator$-EL.reversed(Comparator$-CC.comparingInt(new ap1(arrayList, b))));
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

    @Override // org.telegram.ui.ActionBar.e
    public final boolean needDelayOpenAnimation() {
        return this.J1 == 0;
    }

    public final int o2() {
        return e2() + p2();
    }

    public final void o3(boolean z) {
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
                zf4.g(e, true);
                return;
            }
        }
        wz8 wz8Var = new wz8(3, b);
        wz8Var.setResourceProvider(this.A0);
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.local_id = -1;
        tL_message.peer_id = getMessagesController().y1(a());
        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
        TLRPC.TL_businessLocation tL_businessLocation2 = this.w2.business_location;
        tL_messageMediaGeo.geo = tL_businessLocation2.geo_point;
        tL_messageMediaGeo.address = tL_businessLocation2.address;
        tL_message.media = tL_messageMediaGeo;
        wz8Var.V0 = false;
        wz8Var.H0(new xa7(wkc.t0, tL_message, false, false));
        presentFragment(wz8Var);
    }

    public final void o4() {
        CharSequence charSequence;
        fz8 fz8Var = this.r;
        if (fz8Var != null) {
            if ((!this.o6 || (charSequence = this.t6) == null) && (!this.T6 || (charSequence = this.S6) == null)) {
                charSequence = this.R6;
            }
            if (!fz8Var.o(charSequence, !this.G1) || this.fragmentView == null) {
                return;
            }
            Z2(false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        gu5 gu5Var = this.r0;
        if (gu5Var != null) {
            gu5Var.h(i, i2, intent);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        sy8 sy8Var;
        iqa iqaVar;
        if (super.onBackPressed(z)) {
            sy8 sy8Var2 = this.O;
            if (sy8Var2 == null || (iqaVar = sy8Var2.L0) == null || !iqaVar.p0) {
                if (sy8Var2 == null || !sy8Var2.s0()) {
                    if (this.N4 == -1 || (sy8Var = this.O) == null || !sy8Var.F1) {
                        return this.actionBar.isEnabled();
                    }
                    if (z) {
                        sy8Var.F(true);
                    }
                } else if (z) {
                    if (!this.O.i0()) {
                        this.O.J();
                        return false;
                    }
                    if (getParentActivity() != null && this.visibleDialog == null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.A0, getParentActivity());
                        String M0 = fi6.M0(2131745918, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.S = M0;
                        deVar.U = fi6.M0(2131745919, null);
                        alertDialog$Builder.j(fi6.M0(2131751365, null), new tx8(this, (byte) 7));
                        alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                        showDialog(deVar);
                        TextView textView = (TextView) deVar.d(-1);
                        if (textView != null) {
                            xyb.X(textView, vxb.k7, this.A0);
                            return false;
                        }
                    }
                }
            } else if (z) {
                Q3();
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
        y4();
        this.N6 = true;
        T1();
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
        sy8 sy8Var = this.O;
        if (sy8Var != null) {
            sy8Var.onConfigurationChanged(configuration);
        }
        z2();
        if (this.o2 && this.q2 && (m = this.c.m(0)) != null) {
            this.a.scrollBy(0, m.getTop() - o2());
        }
        View view = this.fragmentView;
        if (view == null) {
            return;
        }
        view.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 9));
    }

    /* JADX WARN: Code restructure failed: missing block: B:173:0x0535, code lost:
    
        if (((sva) r0.getSubtitleTextView()).getLeftDrawable() != null) goto L191;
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
        p19 p19Var;
        t7 t7Var2;
        Object obj;
        s6 s6Var;
        t7 i;
        String str;
        long j;
        float f;
        float f2;
        float f3;
        boolean z2;
        TLRPC.Chat chat;
        nm3 nm3Var;
        fl3 fl3Var;
        byte b = 1;
        if (!this.J0) {
            q4();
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
                dr5 dr5Var = this.parentLayout;
                if (dr5Var != null && dr5Var.getFragmentStack().size() >= 2) {
                    Object obj2 = (org.telegram.ui.ActionBar.e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2);
                    if (obj2 instanceof r02) {
                        this.m5 = (r02) obj2;
                    }
                    if (obj2 instanceof wp6) {
                        obj2 = ((wp6) obj2).N;
                    }
                    if ((obj2 instanceof nm3) && (fl3Var = (nm3Var = (nm3) obj2).H3) != null) {
                        ml3 ml3Var = fl3Var.a;
                        if (zs8.B(ml3Var)) {
                            this.l5 = nm3Var;
                            this.m5 = ml3Var;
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
                r02 r02Var = this.m5;
                boolean z3 = (r02Var instanceof gw1) && ((gw1) r02Var).e != null;
                if (r02Var != null) {
                    ImageView imageView5 = this.j0;
                    if (imageView5 != null) {
                        if (!(r02Var instanceof gw1) || (chat = ((gw1) r02Var).e) == null || chat.linked_community_id == 0) {
                            imageView5.setTag(null);
                            this.j0.setVisibility(8);
                        } else {
                            imageView5.setTag(1);
                            this.j0.setVisibility(0);
                        }
                    }
                    if (this.m0 != null) {
                        r02 r02Var2 = this.m5;
                        if ((r02Var2 instanceof gw1) && bf2.p0(((gw1) r02Var2).e)) {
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
                    s4();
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
                        j = 0;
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
                        this.S1 = o2();
                    } else {
                        str = "avatarAnimationProgress";
                        j = 0;
                        f = 1.0f;
                        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
                        layoutParams3.width = (int) ((bm.q.x - bm.M(32.0f)) / 1.38f);
                        this.f.setLayoutParams(layoutParams3);
                    }
                    this.fragmentView.setBackgroundColor(0);
                    setAvatarAnimationProgress(0.0f);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(ObjectAnimator.ofFloat(this, str, 0.0f, 1.0f));
                    db9 db9Var = this.s;
                    if (db9Var != null && db9Var.getTag() == null) {
                        this.s.setScaleX(0.2f);
                        this.s.setScaleY(0.2f);
                        this.s.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.s, (Property<db9, Float>) View.SCALE_X, f));
                        arrayList.add(ObjectAnimator.ofFloat(this.s, (Property<db9, Float>) View.SCALE_Y, f));
                        arrayList.add(ObjectAnimator.ofFloat(this.s, (Property<db9, Float>) View.ALPHA, f));
                    }
                    gz8 gz8Var = this.v0;
                    if (gz8Var != null && this.J1 == 2) {
                        gz8Var.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.v0, (Property<gz8, Float>) View.ALPHA, f));
                    }
                    if (this.J1 == 2) {
                        this.s0 = f2(this.f0.getImageReceiver());
                        this.f.setTextColor(-1);
                        this.r.setTextColor(-1275068417);
                        this.actionBar.K(1090519039, false);
                        h19 h19Var = this.Y6;
                        if (h19Var != null) {
                            h19Var.a(603979775);
                        }
                        x09 x09Var = this.N;
                        x09Var.F = true;
                        x09Var.setVisibility(0);
                    }
                    byte b2 = this.J1;
                    ut1 ut1Var = this.f;
                    if (b2 == 2) {
                        ut1Var.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.f, (Property<ut1, Float>) View.ALPHA, f));
                    } else {
                        ut1Var.setAlpha(f);
                    }
                    if (this.v0 != null) {
                        long a = a();
                        gz8 gz8Var2 = this.v0;
                        if (a > j) {
                            gz8Var2.setAlpha(0.0f);
                            f2 = 1.0f;
                            arrayList.add(ObjectAnimator.ofFloat(this.v0, (Property<gz8, Float>) View.ALPHA, 1.0f));
                        } else {
                            f2 = 1.0f;
                            gz8Var2.setAlpha(1.0f);
                            this.v0.setFragmentTransitionProgress(0.0f);
                            arrayList.add(ObjectAnimator.ofFloat(this.v0, "fragmentTransitionProgress", 1.0f));
                        }
                    } else {
                        f2 = 1.0f;
                    }
                    i39 i39Var = this.w0;
                    if (i39Var != null) {
                        i39Var.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.w0, (Property<i39, Float>) View.ALPHA, f2));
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
                    if (this.M0 && (this.f1 != j || z3)) {
                        this.Q0.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.Q0, (Property<fva, Float>) View.ALPHA, 1.0f));
                    }
                    if (this.N0) {
                        this.R0.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.R0, (Property<fva, Float>) View.ALPHA, 1.0f));
                    }
                    if (this.O0) {
                        this.S0.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.S0, (Property<fva, Float>) View.ALPHA, 1.0f));
                    }
                    if (this.Y0.getTag() != null) {
                        this.Y0.setAlpha(0.0f);
                        f3 = 1.0f;
                        arrayList.add(ObjectAnimator.ofFloat(this.Y0, (Property<ImageView, Float>) View.ALPHA, 1.0f));
                    } else {
                        f3 = 1.0f;
                    }
                    dz8 dz8Var = this.f0;
                    if (dz8Var != null) {
                        dz8Var.setCrossfadeProgress(f3);
                        arrayList.add(ObjectAnimator.ofFloat(this.f0, d09.h0, 0.0f));
                    }
                    r02 r02Var3 = this.m5;
                    if (r02Var3 != null) {
                        aa2 q = r02Var3.q();
                        if (q != null) {
                            w92 w92Var = q.e;
                            nm3 nm3Var2 = this.l5;
                            View D = (nm3Var2 == null || nm3Var2.getFragmentView() == null) ? this.m5.D() : this.l5.getFragmentView();
                            RectF rectF = this.D6;
                            this.C6 = ysc.c(w92Var, D, rectF) ? rectF.left : 0.0f;
                            if (q.getSubtitleTextView() instanceof sva) {
                            }
                        }
                        if (!q.T[0] && !C2(q)) {
                            z2 = false;
                            setAvatarAnimationProgress(0.0f);
                        }
                        View subtitleTextView = q.getSubtitleTextView();
                        this.a5 = subtitleTextView;
                        this.b5 = ((this.m5 instanceof gw1) || subtitleTextView == null) ? 0.0f : this.r.getPaddingLeft() - this.a5.getPaddingLeft();
                        this.Z.invalidate();
                        this.r.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.r, (Property<fz8, Float>) View.ALPHA, 1.0f));
                        z2 = true;
                        setAvatarAnimationProgress(0.0f);
                    } else {
                        z2 = false;
                    }
                    if (!z2) {
                        byte b3 = this.J1;
                        fz8 fz8Var = this.r;
                        if (b3 == 2) {
                            fz8Var.setAlpha(0.0f);
                            arrayList.add(ObjectAnimator.ofFloat(this.r, (Property<fz8, Float>) View.ALPHA, 1.0f));
                        } else {
                            fz8Var.setAlpha(1.0f);
                        }
                    }
                    animatorSet.playTogether(arrayList);
                } else {
                    t7Var = null;
                    this.S1 = this.Q1;
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(ObjectAnimator.ofFloat(this, "avatarAnimationProgress", 1.0f, 0.0f));
                    db9 db9Var2 = this.s;
                    if (db9Var2 != null) {
                        arrayList2.add(ObjectAnimator.ofFloat(db9Var2, (Property<db9, Float>) View.SCALE_X, 0.2f));
                        arrayList2.add(ObjectAnimator.ofFloat(this.s, (Property<db9, Float>) View.SCALE_Y, 0.2f));
                        arrayList2.add(ObjectAnimator.ofFloat(this.s, (Property<db9, Float>) View.ALPHA, 0.0f));
                    }
                    if (this.J1 == 2) {
                        arrayList2.add(ObjectAnimator.ofFloat(this.f, (Property<ut1, Float>) View.ALPHA, 0.0f));
                    }
                    gz8 gz8Var3 = this.v0;
                    if (gz8Var3 != null) {
                        if (this.i1 > 0) {
                            arrayList2.add(ObjectAnimator.ofFloat(gz8Var3, (Property<gz8, Float>) View.ALPHA, 0.0f));
                        } else {
                            arrayList2.add(ObjectAnimator.ofFloat(gz8Var3, "fragmentTransitionProgress", 0.0f));
                        }
                    }
                    i39 i39Var2 = this.w0;
                    if (i39Var2 != null) {
                        arrayList2.add(ObjectAnimator.ofFloat(i39Var2, (Property<i39, Float>) View.ALPHA, 0.0f));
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
                        arrayList2.add(ObjectAnimator.ofFloat(this.Q0, (Property<fva, Float>) View.ALPHA, 0.0f));
                    }
                    if (this.N0) {
                        this.R0.setAlpha(1.0f);
                        arrayList2.add(ObjectAnimator.ofFloat(this.R0, (Property<fva, Float>) View.ALPHA, 0.0f));
                    }
                    if (this.O0) {
                        this.S0.setAlpha(1.0f);
                        arrayList2.add(ObjectAnimator.ofFloat(this.S0, (Property<fva, Float>) View.ALPHA, 0.0f));
                    }
                    ImageView imageView6 = this.Y0;
                    if (imageView6 != null) {
                        arrayList2.add(ObjectAnimator.ofFloat(imageView6, (Property<ImageView, Float>) View.ALPHA, imageView6.getAlpha(), 0.0f));
                    }
                    dz8 dz8Var2 = this.f0;
                    if (dz8Var2 != null) {
                        arrayList2.add(ObjectAnimator.ofFloat(dz8Var2, d09.h0, 1.0f));
                    }
                    org.telegram.ui.ActionBar.e eVar = this.parentLayout.getFragmentStack().size() > 1 ? (org.telegram.ui.ActionBar.e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2) : null;
                    if (eVar instanceof gw1) {
                        gw1 gw1Var = (gw1) eVar;
                        yr1 yr1Var = gw1Var.p1;
                        bm.L(yr1Var, new ra8((Object) this, (Object) yr1Var, (Object) gw1Var, (byte) 17));
                        View subtitleTextView2 = yr1Var.getSubtitleTextView();
                        if (((subtitleTextView2 instanceof sva) && ((sva) subtitleTextView2).getLeftDrawable() != null) || yr1Var.T[0] || C2(yr1Var)) {
                            this.a5 = yr1Var.getSubtitleTextView();
                            this.Z.invalidate();
                            arrayList2.add(ObjectAnimator.ofFloat(this.r, (Property<fz8, Float>) View.ALPHA, 0.0f));
                            animatorSet.playTogether(arrayList2);
                            p19Var = this.Z6;
                            if (p19Var != null) {
                                p19Var.animate().alpha(0.0f).setDuration(200L).setInterpolator(f73.h).start();
                            }
                        }
                        if (this.J1 == 2) {
                            arrayList2.add(ObjectAnimator.ofFloat(this.r, (Property<fz8, Float>) View.ALPHA, 0.0f));
                        }
                        animatorSet.playTogether(arrayList2);
                        p19Var = this.Z6;
                        if (p19Var != null) {
                        }
                    } else {
                        r02 r02Var4 = this.m5;
                        if (r02Var4 != null && r02Var4.q() != null) {
                            aa2 q2 = this.m5.q();
                            bm.L(q2, new bl8(this, q2, (byte) 23));
                            if (C2(q2)) {
                                View subtitleTextView3 = q2.getSubtitleTextView();
                                this.a5 = subtitleTextView3;
                                this.b5 = ((this.m5 instanceof gw1) || subtitleTextView3 == null) ? 0.0f : this.r.getPaddingLeft() - this.a5.getPaddingLeft();
                                this.Z.invalidate();
                                arrayList2.add(ObjectAnimator.ofFloat(this.r, (Property<fz8, Float>) View.ALPHA, 0.0f));
                                animatorSet.playTogether(arrayList2);
                                p19Var = this.Z6;
                                if (p19Var != null) {
                                }
                            }
                        }
                        if (this.J1 == 2) {
                        }
                        animatorSet.playTogether(arrayList2);
                        p19Var = this.Z6;
                        if (p19Var != null) {
                        }
                    }
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new wx8(this, b));
                animatorSet.playTogether(ofFloat);
                if (this.P0 == null || (obj = this.m5) == null || (s6Var = ((org.telegram.ui.ActionBar.e) obj).getActionBar().F) == null || (i = s6Var.i(32)) == null || i.getVisibility() != 0) {
                    t7Var2 = t7Var;
                } else {
                    i.setAlpha(0.0f);
                    if (z) {
                        this.P0.setVisibility(0);
                    }
                    this.P0.setTag(i);
                    t7Var2 = i;
                }
                animatorSet.addListener(new g22(this, aVar, t7Var2, runnable, (byte) 4));
                animatorSet.setInterpolator(this.J1 == 2 ? f73.f : new DecelerateInterpolator());
                bm.g3(new zt(animatorSet, (byte) 1), 50L);
                return animatorSet;
            }
        }
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        uy8 uy8Var = this.a;
        if (uy8Var != null) {
            uy8Var.m1();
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
        fsa fsaVar;
        v09 v09Var;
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
        this.i5 = sf8.i(this.arguments.getString("vcard_phone"), false);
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
                    getMessagesStorage().a.b(new bl8(this, countDownLatch, (byte) 24));
                    try {
                        countDownLatch.await();
                    } catch (Exception e2) {
                        zf4.g(e2, true);
                    }
                    if (this.F2 != null) {
                        getMessagesController().b4(this.F2, true);
                    }
                }
                a64 a64Var = this.Y1;
                if (a64Var != null) {
                    a64Var.i();
                }
                if (this.F2.megagroup) {
                    i2(true);
                } else {
                    this.C1 = null;
                }
                getNotificationCenter().b(this, ov7.V);
                getNotificationCenter().b(this, ov7.i1);
                getNotificationCenter().b(this, ov7.x2);
                getNotificationCenter().b(this, ov7.d1);
                getNotificationCenter().b(this, ov7.s3);
                ov7.e().b(this, ov7.G5);
                this.D2 = new ArrayList();
                n4(true);
                if (this.v2 == null) {
                    this.v2 = getMessagesController().N0(this.f1);
                }
                if (bf2.T(this.F2)) {
                    getMessagesController().e3(this.classGuid, this.f1, true);
                } else if (this.v2 == null) {
                    this.v2 = getMessagesStorage().G0(this.f1, false, null, false, false, 0);
                }
                a4();
                e = getUserConfig().e();
                if (this.e1 != e) {
                }
                this.s1 = true;
                fsaVar = this.R;
                if (fsaVar != null) {
                    fsaVar.b(this);
                    this.R = null;
                    fsaVar = null;
                }
                if (fsaVar == null) {
                }
                fsaVar.y.add(this);
                getNotificationCenter().b(this, 2);
                getNotificationCenter().b(this, 1);
                getNotificationCenter().b(this, ov7.s);
                getNotificationCenter().b(this, ov7.u);
                getNotificationCenter().b(this, ov7.v5);
                getNotificationCenter().b(this, ov7.F1);
                getNotificationCenter().b(this, ov7.e0);
                getNotificationCenter().b(this, ov7.A5);
                getNotificationCenter().b(this, ov7.K5);
                getNotificationCenter().b(this, ov7.l3);
                getNotificationCenter().b(this, ov7.k5);
                getNotificationCenter().b(this, ov7.B3);
                getNotificationCenter().b(this, ov7.F3);
                getNotificationCenter().b(this, ov7.G3);
                getNotificationCenter().b(this, ov7.A1);
                getNotificationCenter().b(this, ov7.i3);
                getNotificationCenter().b(this, ov7.J3);
                getNotificationCenter().b(this, ov7.Z3);
                getNotificationCenter().b(this, ov7.a4);
                ov7.e().b(this, ov7.n4);
                q4();
                v09Var = this.d;
                if (v09Var != null) {
                }
                if (this.arguments.containsKey("preload_messages")) {
                }
                if (this.e1 != 0) {
                    getConnectionsManager().sendRequest(new TL_account.getPassword(), new fy8(this, (byte) 5));
                }
                setBulletinDelegate(new dz(this, (byte) 18));
                if (this.e1 != 0) {
                    getMessagesController().R0(null);
                }
                y3();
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
        a64 a64Var2 = this.Y1;
        if (a64Var2 != null) {
            a64Var2.i();
        }
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e1));
        if (X1 != null) {
            getNotificationCenter().b(this, ov7.N);
            getNotificationCenter().b(this, ov7.u1);
            getNotificationCenter().b(this, ov7.c0);
            getNotificationCenter().b(this, ov7.a0);
            getNotificationCenter().b(this, ov7.i0);
            getNotificationCenter().b(this, ov7.F0);
            getNotificationCenter().b(this, ov7.G0);
            getNotificationCenter().b(this, ov7.m0);
            ov7.e().b(this, ov7.C4);
            this.k1 = getMessagesController().z0.indexOfKey(this.e1) >= 0;
            if (X1.bot) {
                this.s2 = true;
                my6 mediaDataController = getMediaDataController();
                long j2 = X1.id;
                mediaDataController.J0(j2, j2, true, this.classGuid, null);
            }
            this.w2 = getMessagesController().Y1(this.e1);
            getMessagesController().f3(getMessagesController().X1(Long.valueOf(this.e1)), this.classGuid, true, null);
            this.C1 = null;
            if (klc.D(X1)) {
                gu5 gu5Var = new gu5(0, true, true);
                this.r0 = gu5Var;
                gu5Var.I = true;
                gu5Var.a = this;
                gu5Var.b = this;
                getMediaDataController().z();
                getMessagesController().l3();
                getMessagesController().o3(this.classGuid, getUserConfig().f(), true);
            }
            this.c5 = this.arguments.getInt("actionBarColor", 0);
            e = getUserConfig().e();
            if ((this.e1 != e || this.i1 == e) && !this.s1) {
                this.s1 = true;
            }
            fsaVar = this.R;
            if (fsaVar != null && fsaVar.s != this.g1) {
                fsaVar.b(this);
                this.R = null;
                fsaVar = null;
            }
            if (fsaVar == null) {
                fsaVar = new fsa(this);
                this.R = fsaVar;
            }
            fsaVar.y.add(this);
            getNotificationCenter().b(this, 2);
            getNotificationCenter().b(this, 1);
            getNotificationCenter().b(this, ov7.s);
            getNotificationCenter().b(this, ov7.u);
            getNotificationCenter().b(this, ov7.v5);
            getNotificationCenter().b(this, ov7.F1);
            getNotificationCenter().b(this, ov7.e0);
            getNotificationCenter().b(this, ov7.A5);
            getNotificationCenter().b(this, ov7.K5);
            getNotificationCenter().b(this, ov7.l3);
            getNotificationCenter().b(this, ov7.k5);
            getNotificationCenter().b(this, ov7.B3);
            getNotificationCenter().b(this, ov7.F3);
            getNotificationCenter().b(this, ov7.G3);
            getNotificationCenter().b(this, ov7.A1);
            getNotificationCenter().b(this, ov7.i3);
            getNotificationCenter().b(this, ov7.J3);
            getNotificationCenter().b(this, ov7.Z3);
            getNotificationCenter().b(this, ov7.a4);
            ov7.e().b(this, ov7.n4);
            q4();
            v09Var = this.d;
            if (v09Var != null) {
                v09Var.f();
            }
            if (this.arguments.containsKey("preload_messages")) {
                getMessagesController().r0(this.e1, 0, null);
            }
            if (this.e1 != 0 && klc.D(getMessagesController().X1(Long.valueOf(this.e1)))) {
                getConnectionsManager().sendRequest(new TL_account.getPassword(), new fy8(this, (byte) 5));
            }
            setBulletinDelegate(new dz(this, (byte) 18));
            if (this.e1 != 0 && klc.D(getMessagesController().X1(Long.valueOf(this.e1))) && !this.s1) {
                getMessagesController().R0(null);
            }
            y3();
            this.g7 = !this.J0 ? bm.M(72.0f) : 0;
            this.h7 = this.J0 ? bm.M(64.0f) : 0;
            return true;
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        sy8 sy8Var = this.O;
        if (sy8Var != null) {
            sy8Var.P0();
        }
        fsa fsaVar = this.R;
        if (fsaVar != null) {
            fsaVar.b(this);
        }
        fsa fsaVar2 = this.R;
        if (fsaVar2 != null) {
            fsaVar2.y.remove(this);
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, ov7.s);
        getNotificationCenter().n(this, ov7.u);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, ov7.v5);
        getNotificationCenter().n(this, ov7.F1);
        getNotificationCenter().n(this, ov7.e0);
        getNotificationCenter().n(this, ov7.A5);
        getNotificationCenter().n(this, ov7.K5);
        getNotificationCenter().n(this, ov7.l3);
        getNotificationCenter().n(this, ov7.k5);
        getNotificationCenter().n(this, ov7.B3);
        getNotificationCenter().n(this, ov7.F3);
        getNotificationCenter().n(this, ov7.G3);
        getNotificationCenter().n(this, ov7.A1);
        getNotificationCenter().n(this, ov7.i3);
        getNotificationCenter().n(this, ov7.J3);
        getNotificationCenter().n(this, ov7.Z3);
        getNotificationCenter().n(this, ov7.a4);
        ov7.e().n(this, ov7.n4);
        ez8 ez8Var = this.o0;
        if (ez8Var != null) {
            ez8Var.K();
        }
        y19 y19Var = this.n0;
        if (y19Var != null) {
            y19Var.c();
        }
        this.w6 = null;
        if (this.e1 != 0) {
            getNotificationCenter().n(this, ov7.u1);
            getNotificationCenter().n(this, ov7.N);
            getNotificationCenter().n(this, ov7.c0);
            getNotificationCenter().n(this, ov7.a0);
            getNotificationCenter().n(this, ov7.i0);
            getNotificationCenter().n(this, ov7.F0);
            getNotificationCenter().n(this, ov7.G0);
            getNotificationCenter().n(this, ov7.m0);
            ov7.e().n(this, ov7.C4);
            getMessagesController().j1.remove(Long.valueOf(this.e1));
        } else if (this.f1 != 0) {
            ov7.e().n(this, ov7.G5);
            getNotificationCenter().n(this, ov7.s3);
            getNotificationCenter().n(this, ov7.V);
            getNotificationCenter().n(this, ov7.i1);
            getNotificationCenter().n(this, ov7.x2);
            getNotificationCenter().n(this, ov7.d1);
        }
        dz8 dz8Var = this.f0;
        if (dz8Var != null) {
            dz8Var.setImageDrawable(null);
        }
        gu5 gu5Var = this.r0;
        if (gu5Var != null) {
            gu5Var.c();
        }
        jz8 jz8Var = this.Z4;
        if (jz8Var != null) {
            jz8Var.c();
        }
        m19 m19Var = this.z2;
        if (m19Var != null && this.y2) {
            m19Var.b(true);
            this.z2 = null;
        }
        v71 v71Var = this.D5;
        if (v71Var != null) {
            this.D5 = null;
            bm.f3(v71Var);
        }
        setBulletinDelegate(null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        tqa tqaVar;
        super.onPause();
        UndoView undoView = this.M;
        if (undoView != null) {
            undoView.d(0, true);
        }
        gu5 gu5Var = this.r0;
        if (gu5Var != null) {
            gu5Var.i();
        }
        a64 a64Var = this.Y1;
        if (a64Var != null) {
            a64Var.g();
        }
        sy8 sy8Var = this.O;
        if (sy8Var == null || (tqaVar = sy8Var.W) == null) {
            return;
        }
        tqaVar.e = false;
        if (tqaVar.c != null) {
            tqaVar.a.onPause();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        boolean z;
        boolean z2;
        gu5 gu5Var = this.r0;
        if (gu5Var != null) {
            gu5Var.j(i, strArr, iArr);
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
                zuc.h(getParentActivity(), null, i);
                return;
            } else {
                zuc.l(this.F2, null, getMessagesController().g1(this.f1, false, null) == null, null, getParentActivity(), this, getAccountInstance());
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
            zuc.h(getParentActivity(), null, i);
            return;
        }
        boolean z3 = i == 102;
        TLRPC.UserFull userFull = this.w2;
        zuc.m(X1, z3, userFull != null && userFull.video_calls_available, getParentActivity(), this.w2, getAccountInstance());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        TLRPC.User X1;
        lz8 lz8Var;
        super.onResume();
        sy8 sy8Var = this.O;
        if (sy8Var != null) {
            sy8Var.e1 = true;
            sqa sqaVar = sy8Var.K;
            if (sqaVar != null) {
                sqaVar.f();
            }
            asa asaVar = sy8Var.N;
            if (asaVar != null) {
                asaVar.f();
            }
            bsa bsaVar = sy8Var.M;
            if (bsaVar != null) {
                bsaVar.X(false);
            }
            for (int i = 0; i < sy8Var.n0.length; i++) {
                sy8Var.P(i);
            }
            tqa tqaVar = sy8Var.W;
            if (tqaVar != null) {
                tqaVar.e = true;
                if (tqaVar.c != null) {
                    tqaVar.a.onResume();
                }
            }
        }
        z2();
        v09 v09Var = this.d;
        if (v09Var != null) {
            this.X4 = true;
            v09Var.f();
        }
        if (!((ActionBarLayout) this.parentLayout).v() && (lz8Var = this.U) != null && lz8Var.getVisibility() == 0) {
            this.U.setVisibility(8);
            this.U.setBackground(null);
        }
        gu5 gu5Var = this.r0;
        if (gu5Var != null) {
            gu5Var.k();
            setParentActivityTitle(fi6.M0(2131745129, null));
        }
        p4(true);
        View view = this.fragmentView;
        if (view != null) {
            view.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 9));
        }
        ut1 ut1Var = this.f;
        if (ut1Var != null) {
            setParentActivityTitle(ut1Var.getText());
        }
        if (this.e1 != 0 && (X1 = getMessagesController().X1(Long.valueOf(this.e1))) != null && X1.photo == null && this.Q1 >= o2()) {
            this.k2.cancel();
            float[] fArr = this.n2;
            fArr[0] = 1.0f;
            fArr[1] = 0.0f;
            z3(1.0f);
            this.o0.setVisibility(8);
            this.Q1 = o2();
            this.p2 = false;
            this.c.g1(0, o2() - this.a.getPaddingTop());
        }
        a64 a64Var = this.Y1;
        if (a64Var != null) {
            a64Var.a();
        }
        j4();
        Z2(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            this.z0.setColor(vxb.u0(vxb.c6, this.A0));
            R3();
            u4();
            H1();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        yua yuaVar;
        if (z && (yuaVar = this.simpleActionBar) != null) {
            yuaVar.setAlpha(1.0f);
        }
        if (z) {
            if (!z2) {
                byte b = this.J1;
                if (b != 0 && this.M1) {
                    if (b == 1) {
                        this.l2 = 0.0f;
                        b5b b5bVar = this.T;
                        if (b5bVar != null) {
                            b5bVar.setParentExpanded(0.0f);
                        }
                        sx8 sx8Var = this.a0;
                        if (sx8Var != null) {
                            sx8Var.setParentExpanded(0.0f);
                        }
                        B3(0.0f);
                        v39 v39Var = this.c0;
                        if (v39Var != null) {
                            v39Var.setParentExpanded(0.0f);
                        }
                    }
                    this.G1 = false;
                    M1();
                    if (this.I1) {
                        R1(true);
                    }
                }
                if (!this.r5) {
                    this.r5 = true;
                    this.Y4 = true;
                    this.fragmentView.requestLayout();
                }
            }
            getNotificationCenter().j(this.T4);
            lz8 lz8Var = this.U;
            if (lz8Var != null && lz8Var.getVisibility() == 0) {
                this.U.setVisibility(8);
                this.U.setBackground(null);
            }
        }
        this.H1 = false;
        O1();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        super.onTransitionAnimationProgress(z, f);
        lz8 lz8Var = this.U;
        if (lz8Var == null || lz8Var.getVisibility() != 0) {
            return;
        }
        lz8 lz8Var2 = this.U;
        if (z) {
            lz8Var2.setAlpha(1.0f - f);
        } else {
            lz8Var2.setAlpha(f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        ImageView imageView;
        sx8 sx8Var;
        super.onTransitionAnimationStart(z, z2);
        this.A6 = z;
        if (z && (sx8Var = this.a0) != null) {
            ArrayList arrayList = sx8Var.a;
            if (sx8Var.F == 6) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    px8 px8Var = (px8) arrayList.get(i);
                    ab9 ab9Var = px8Var.k;
                    if (ab9Var != null) {
                        if (px8Var.a == 15) {
                            ab9Var.I(14);
                        } else {
                            ab9Var.I(0);
                        }
                        px8Var.k.start();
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
                    sx8 sx8Var2 = this.a0;
                    if (sx8Var2 != null) {
                        this.w6[3] = sx8Var2.getAlpha();
                    }
                    i39 i39Var = this.w0;
                    if (i39Var != null) {
                        float[] fArr2 = this.w6;
                        fArr2[4] = i39Var.h;
                        fArr2[5] = i39Var.n;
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
                    sm5 sm5Var = this.a7;
                    if (sm5Var != null) {
                        sm5Var.f(true);
                    }
                }
            }
        }
        if (z) {
            if (this.r0 != null) {
                this.T4 = getNotificationCenter().p(new int[]{ov7.r, ov7.s, ov7.Y, ov7.Z, ov7.G0, ov7.w4}, this.T4, true);
            } else {
                this.T4 = getNotificationCenter().p(new int[]{ov7.r, ov7.s, ov7.Y, ov7.Z, ov7.w4}, this.T4, true);
            }
            if (!z2 && getParentActivity() != null) {
                this.d5 = getParentActivity().getWindow().getNavigationBarColor();
            }
        }
        this.H1 = true;
        O1();
    }

    public final int p2() {
        return e2() == 0 ? bm.M(168.0f) : bm.M(152.0f);
    }

    public final void p3(int i, TLRPC.User user, TLRPC.ChatParticipant chatParticipant, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z) {
        boolean[] zArr = new boolean[1];
        pz8 pz8Var = new pz8(this, user.id, this.f1, tL_chatAdminRights, this.F2.default_banned_rights, tL_chatBannedRights, str, i, zArr, user);
        pz8Var.Y0 = new rz8(this, i, chatParticipant, z, zArr);
        presentFragment(pz8Var);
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
    public final void p4(boolean z) {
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
        qt5 m;
        qt5 m2;
        qt5 C;
        View m3;
        TLRPC.Chat chat;
        qt5 qt5Var;
        int i;
        TLRPC.VideoSize videoSize;
        jnc jncVar;
        TLRPC.User user;
        qt5 qt5Var2;
        qt5 qt5Var3;
        TLRPC.User user2;
        TLRPC.UserStatus userStatus;
        boolean z5;
        yua yuaVar;
        h19 h19Var;
        Drawable drawable;
        boolean z6;
        boolean F2;
        boolean z7;
        boolean z8;
        r02 r02Var;
        String str2;
        TL_stars.Tl_starsRating tl_starsRating;
        TL_stars.Tl_starsRating tl_starsRating2;
        qt5 qt5Var4;
        nm3 nm3Var;
        fl3 fl3Var;
        if (this.Y == null || this.f == null || getParentActivity() == null) {
            return;
        }
        dr5 dr5Var = this.parentLayout;
        if (dr5Var == null || dr5Var.getFragmentStack().size() < 2) {
            obj = null;
        } else {
            Object obj2 = (org.telegram.ui.ActionBar.e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2);
            obj = obj2 instanceof r02 ? obj2 : null;
            if (obj2 instanceof wp6) {
                obj2 = ((wp6) obj2).N;
            }
            if ((obj2 instanceof nm3) && (fl3Var = (nm3Var = (nm3) obj2).H3) != null) {
                ml3 ml3Var = fl3Var.a;
                if (zs8.B(ml3Var)) {
                    this.l5 = nm3Var;
                    obj = ml3Var;
                }
            }
        }
        if (obj instanceof gw1) {
            gw1 gw1Var = (gw1) obj;
            if (gw1Var.p1 != null && gw1Var.g4 == 8) {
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
                    xi7 xi7Var = this.F6;
                    xi7 a = xi7.a(emojiStatus);
                    this.F6 = a;
                    if (a == null) {
                        int n = klc.n(X1);
                        yi7 yi7Var = ij7.s1(this.currentAccount).I3;
                        a = yi7Var == null ? null : yi7Var.d(n);
                        this.F6 = a;
                    }
                    if (xi7Var != a) {
                        x4();
                    }
                    j19 j19Var = this.d1;
                    if (j19Var != null) {
                        boolean z11 = emojiStatus instanceof TLRPC.TL_emojiStatusCollectible;
                        j19Var.b(z11 ? ((TLRPC.TL_emojiStatusCollectible) emojiStatus).pattern_document_id : klc.m(X1), z11);
                    }
                    b5b b5bVar = this.T;
                    if (b5bVar != null) {
                        b5bVar.b.a(this.F6);
                        b5bVar.invalidate();
                    }
                    D3(emojiStatus instanceof TLRPC.TL_emojiStatusCollectible ? emojiStatus : null);
                    qt5 m4 = qt5.m(wkc.t0, 0, X1);
                    qt5 m5 = qt5.m(wkc.t0, 1, X1);
                    qt5 m6 = qt5.m(wkc.t0, 4, X1);
                    TLRPC.UserFull userFull = this.w2;
                    if (userFull != null) {
                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                        videoSize = uf4.T((userProfilePhoto2 == null || !userProfilePhoto2.personal) ? userFull.profile_photo : userFull.personal_photo);
                        if (videoSize != null) {
                            jncVar = new jnc(videoSize, X1.premium, 2);
                            qt5 C2 = this.o0.C(m5, m4);
                            if (this.J2 == null) {
                                this.o0.H(jncVar, m4, m5, z);
                            }
                            if (this.K2 == null) {
                                if (videoSize != null) {
                                    this.f0.setImageDrawable(jncVar);
                                } else {
                                    if (m6 == null || X1.photo.personal) {
                                        user = X1;
                                        qt5Var3 = m5;
                                        dz8 dz8Var = this.f0;
                                        dz8Var.a.Y(C2, "g", m4, "100_100", qt5Var3, "50_50", this.q0, 0L, null, user, 1);
                                        qt5Var2 = m4;
                                        dz8Var.f();
                                    } else {
                                        this.f0.getImageReceiver().z1 = true;
                                        dz8 dz8Var2 = this.f0;
                                        user = X1;
                                        qt5Var3 = m5;
                                        dz8Var2.a.Y(m6, "avatar", m4, "50_50", qt5Var3, "50_50", this.q0, 0L, null, user, 1);
                                        dz8Var2.f();
                                        qt5Var2 = m4;
                                    }
                                    int i2 = this.P2;
                                    if (qt5Var3 == null ? i2 == -1 : i2 != -1) {
                                        k4(false, false);
                                        Z2(true);
                                    }
                                    if (qt5Var2 != null || ((qt5Var4 = this.C0) != null && qt5Var2.s == qt5Var4.s)) {
                                        user2 = user;
                                    } else {
                                        this.C0 = qt5Var2;
                                        TLRPC.User user3 = user;
                                        getFileLoader().X(qt5Var2, user3, null, 0, 1);
                                        user2 = user3;
                                    }
                                    CharSequence r = klc.r(user2);
                                    if (user2.id != getUserConfig().e()) {
                                        long j2 = user2.id;
                                        if (j2 == 489000) {
                                            str = fi6.M0(2131743174, null);
                                        } else if (j2 == 333000 || j2 == 777000 || j2 == 42777) {
                                            str = fi6.M0(2131745195, null);
                                        } else if (ij7.K2(user2)) {
                                            str = fi6.M0(2131743881, null);
                                        } else if (this.s2) {
                                            int i3 = user2.bot_active_users;
                                            str = i3 != 0 ? fi6.H(',', "BotUsers", i3) : klc.e(user2);
                                        } else {
                                            boolean[] zArr = this.K0;
                                            zArr[0] = false;
                                            str = fi6.d0(this.currentAccount, user2, zArr, z10 ? new boolean[1] : null);
                                            boolean z12 = (zArr[0] || getUserConfig().p() || (userStatus = user2.status) == null || (!(userStatus instanceof TLRPC.TL_userStatusRecently) && !(userStatus instanceof TLRPC.TL_userStatusLastMonth) && !(userStatus instanceof TLRPC.TL_userStatusLastWeek)) || !userStatus.by_me) ? false : true;
                                            fz8 fz8Var = this.r;
                                            z5 = z12;
                                            if (fz8Var != null) {
                                                z5 = z12;
                                                if (!this.o6) {
                                                    int i4 = (zArr[0] && this.F6 == null) ? vxb.ki : vxb.v8;
                                                    fz8Var.setTag(Integer.valueOf(i4));
                                                    z5 = z12;
                                                    if (!this.q2) {
                                                        this.r.setTextColor(G1(vxb.u0(i4, this.A0), Boolean.valueOf(zArr[0])));
                                                        z5 = z12;
                                                    }
                                                }
                                            }
                                            TLRPC.UserProfilePhoto userProfilePhoto3 = user2.photo;
                                            this.w5 = userProfilePhoto3 == null && userProfilePhoto3.personal;
                                            r = oy3.m(r, this.f.getPaint().getFontMetricsInt(), false, null, 0);
                                            if (z2) {
                                                this.f0.setAnimateFromImageReceiver(((gw1) obj).p1.getAvatarImageView().getImageReceiver());
                                            }
                                            this.f.l(r, false);
                                            yuaVar = this.simpleActionBar;
                                            if (yuaVar != null) {
                                                yuaVar.setTitle(r);
                                            }
                                            this.r.setDrawablePadding(bm.M(9.0f));
                                            this.r.setRightDrawableInside(true);
                                            fz8 fz8Var2 = this.r;
                                            if (z5) {
                                                h19Var = null;
                                            } else {
                                                if (this.Y6 == null) {
                                                    h19 h19Var2 = new h19(fi6.M0(2131744450, null));
                                                    this.Y6 = h19Var2;
                                                    h19Var2.setAlpha((int) (Math.min(1.0f, this.Q1 / o2()) * 255.0f));
                                                    this.Y6.a(hp2.f(this.l2, vxb.p1(0.5f, vxb.a(0.18f, -0.1f, this.c1)), 603979775));
                                                }
                                                h19Var = this.Y6;
                                            }
                                            fz8Var2.i(h19Var);
                                            this.r.setRightDrawableOnClick(!z5 ? new zx8(this, (byte) 5) : null);
                                            if (this.E2 == null) {
                                                drawable = this.x;
                                                if (drawable == null) {
                                                    drawable = vxb.f4.getConstantState().newDrawable().mutate();
                                                    this.x = drawable;
                                                }
                                            } else {
                                                drawable = null;
                                            }
                                            this.f.setRightDrawableOutside(false);
                                            z6 = user2.scam;
                                            if (!z6 || user2.fake) {
                                                ut1 ut1Var = this.f;
                                                int i5 = !z6 ? 1 : 0;
                                                if (this.L == null) {
                                                    s2a s2aVar = new s2a(i5);
                                                    this.L = s2aVar;
                                                    s2aVar.b(vxb.u0(vxb.b8, this.A0));
                                                }
                                                ut1Var.j(this.L);
                                                this.n = fi6.M0(2131745502, null);
                                            } else {
                                                boolean z13 = user2.verified;
                                                ut1 ut1Var2 = this.f;
                                                if (z13) {
                                                    ut1Var2.j(x2());
                                                    this.n = fi6.M0(2131754734, null);
                                                } else {
                                                    ut1Var2.j(null);
                                                    this.n = null;
                                                }
                                            }
                                            if (!ij7.K2(user2) || ri3.f(emojiStatus) == 0) {
                                                getMessagesController().getClass();
                                                F2 = ij7.F2(user2);
                                                ut1 ut1Var3 = this.f;
                                                if (F2) {
                                                    ut1Var3.i(null);
                                                    this.h = null;
                                                    z7 = false;
                                                    z8 = false;
                                                } else {
                                                    ut1Var3.i(k2(null, true));
                                                    this.h = fi6.M0(2131754797, null);
                                                    z7 = true;
                                                    z8 = false;
                                                }
                                            } else {
                                                this.f.i(k2(emojiStatus, true));
                                                this.h = fi6.M0(2131754797, null);
                                                z8 = true;
                                                z7 = false;
                                            }
                                            if (drawable == null || this.E2 != null || user2.bot_verification_icon == 0) {
                                                this.f.setLeftDrawableOutside(false);
                                            } else {
                                                this.f.setLeftDrawableOutside(true);
                                                drawable = h2(user2.bot_verification_icon);
                                            }
                                            this.f.setLeftDrawable(drawable);
                                            if (!z8 || z7) {
                                                this.f.setRightDrawableOutside(true);
                                            }
                                            if (user2.self) {
                                                getMessagesController().getClass();
                                                if (ij7.F2(user2)) {
                                                    this.f.setRightDrawableOnClick(new zx8(this, (byte) 6));
                                                }
                                            }
                                            if (!user2.self) {
                                                getMessagesController().getClass();
                                                if (ij7.F2(user2)) {
                                                    ut1 ut1Var4 = this.f;
                                                    TLRPC.User user4 = user2;
                                                    user2 = user4;
                                                    ut1Var4.setRightDrawableOnClick(new wg((Object) this, (Object) emojiStatus, (Object) user4, (Object) ut1Var4, (byte) 15));
                                                }
                                            }
                                            if (this.e1 != wkc.h(this.currentAccount).n) {
                                                if (this.v5) {
                                                    TLRPC.UserFull userFull2 = this.w2;
                                                    if (userFull2 == null || (tl_starsRating = userFull2.stars_rating) == null || tl_starsRating.stars >= 0) {
                                                        str2 = null;
                                                        str = fi6.M0(2131747468, null);
                                                    } else {
                                                        str2 = null;
                                                        str = fi6.M0(2131744733, null).toLowerCase(Locale.ROOT);
                                                    }
                                                } else {
                                                    str2 = null;
                                                }
                                                this.S6 = fi6.M0(2131750801, str2);
                                            } else {
                                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                                                spannableStringBuilder.append((CharSequence) " d ");
                                                TLRPC.UserProfilePhoto userProfilePhoto4 = user2.photo;
                                                spannableStringBuilder.append((CharSequence) fi6.M0((userProfilePhoto4 != null && userProfilePhoto4.personal && userProfilePhoto4.has_video) ? 2131751646 : 2131751647, null));
                                                spannableStringBuilder.setSpan(new ks3(), str.length() + 1, str.length() + 2, 0);
                                                this.S6 = spannableStringBuilder;
                                            }
                                            this.R6 = str;
                                            o4();
                                            r02Var = this.m5;
                                            if (r02Var != null) {
                                                r02Var.s();
                                            }
                                            this.f0.getImageReceiver().v0(PhotoViewer.S0(fileLocation) && (getLastStoryViewer() == null || getLastStoryViewer().t0.a != this.f0), this.v0 != null);
                                        }
                                    } else if (klc.s(this.w2)) {
                                        this.v5 = true;
                                        TLRPC.PhotoSize x = uf4.x(this.w2.fallback_photo.sizes, 1000, false, null, false);
                                        if (x != null) {
                                            this.x5.c0(qt5.i(x, this.w2.fallback_photo), "50_50", null, 0L, null, wkc.h(this.currentAccount).f(), 0);
                                        }
                                    } else {
                                        TLRPC.UserFull userFull3 = this.w2;
                                        str = (userFull3 == null || (tl_starsRating2 = userFull3.stars_rating) == null || tl_starsRating2.stars >= 0) ? fi6.M0(2131747468, null) : fi6.M0(2131744733, null).toLowerCase(Locale.ROOT);
                                    }
                                    z5 = false;
                                    TLRPC.UserProfilePhoto userProfilePhoto32 = user2.photo;
                                    this.w5 = userProfilePhoto32 == null && userProfilePhoto32.personal;
                                    r = oy3.m(r, this.f.getPaint().getFontMetricsInt(), false, null, 0);
                                    if (z2) {
                                    }
                                    this.f.l(r, false);
                                    yuaVar = this.simpleActionBar;
                                    if (yuaVar != null) {
                                    }
                                    this.r.setDrawablePadding(bm.M(9.0f));
                                    this.r.setRightDrawableInside(true);
                                    fz8 fz8Var22 = this.r;
                                    if (z5) {
                                    }
                                    fz8Var22.i(h19Var);
                                    this.r.setRightDrawableOnClick(!z5 ? new zx8(this, (byte) 5) : null);
                                    if (this.E2 == null) {
                                    }
                                    this.f.setRightDrawableOutside(false);
                                    z6 = user2.scam;
                                    if (z6) {
                                    }
                                    ut1 ut1Var5 = this.f;
                                    int i52 = !z6 ? 1 : 0;
                                    if (this.L == null) {
                                    }
                                    ut1Var5.j(this.L);
                                    this.n = fi6.M0(2131745502, null);
                                    if (ij7.K2(user2)) {
                                    }
                                    getMessagesController().getClass();
                                    F2 = ij7.F2(user2);
                                    ut1 ut1Var32 = this.f;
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
                                    if (this.e1 != wkc.h(this.currentAccount).n) {
                                    }
                                    this.R6 = str;
                                    o4();
                                    r02Var = this.m5;
                                    if (r02Var != null) {
                                    }
                                    this.f0.getImageReceiver().v0(PhotoViewer.S0(fileLocation) && (getLastStoryViewer() == null || getLastStoryViewer().t0.a != this.f0), this.v0 != null);
                                }
                            }
                            user = X1;
                            qt5Var2 = m4;
                            qt5Var3 = m5;
                            int i22 = this.P2;
                            if (qt5Var3 == null) {
                                k4(false, false);
                                Z2(true);
                                if (qt5Var2 != null) {
                                }
                                user2 = user;
                                CharSequence r2 = klc.r(user2);
                                if (user2.id != getUserConfig().e()) {
                                }
                                z5 = false;
                                TLRPC.UserProfilePhoto userProfilePhoto322 = user2.photo;
                                this.w5 = userProfilePhoto322 == null && userProfilePhoto322.personal;
                                r2 = oy3.m(r2, this.f.getPaint().getFontMetricsInt(), false, null, 0);
                                if (z2) {
                                }
                                this.f.l(r2, false);
                                yuaVar = this.simpleActionBar;
                                if (yuaVar != null) {
                                }
                                this.r.setDrawablePadding(bm.M(9.0f));
                                this.r.setRightDrawableInside(true);
                                fz8 fz8Var222 = this.r;
                                if (z5) {
                                }
                                fz8Var222.i(h19Var);
                                this.r.setRightDrawableOnClick(!z5 ? new zx8(this, (byte) 5) : null);
                                if (this.E2 == null) {
                                }
                                this.f.setRightDrawableOutside(false);
                                z6 = user2.scam;
                                if (z6) {
                                }
                                ut1 ut1Var52 = this.f;
                                int i522 = !z6 ? 1 : 0;
                                if (this.L == null) {
                                }
                                ut1Var52.j(this.L);
                                this.n = fi6.M0(2131745502, null);
                                if (ij7.K2(user2)) {
                                }
                                getMessagesController().getClass();
                                F2 = ij7.F2(user2);
                                ut1 ut1Var322 = this.f;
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
                                if (this.e1 != wkc.h(this.currentAccount).n) {
                                }
                                this.R6 = str;
                                o4();
                                r02Var = this.m5;
                                if (r02Var != null) {
                                }
                                this.f0.getImageReceiver().v0(PhotoViewer.S0(fileLocation) && (getLastStoryViewer() == null || getLastStoryViewer().t0.a != this.f0), this.v0 != null);
                            } else {
                                k4(false, false);
                                Z2(true);
                                if (qt5Var2 != null) {
                                }
                                user2 = user;
                                CharSequence r22 = klc.r(user2);
                                if (user2.id != getUserConfig().e()) {
                                }
                                z5 = false;
                                TLRPC.UserProfilePhoto userProfilePhoto3222 = user2.photo;
                                this.w5 = userProfilePhoto3222 == null && userProfilePhoto3222.personal;
                                r22 = oy3.m(r22, this.f.getPaint().getFontMetricsInt(), false, null, 0);
                                if (z2) {
                                }
                                this.f.l(r22, false);
                                yuaVar = this.simpleActionBar;
                                if (yuaVar != null) {
                                }
                                this.r.setDrawablePadding(bm.M(9.0f));
                                this.r.setRightDrawableInside(true);
                                fz8 fz8Var2222 = this.r;
                                if (z5) {
                                }
                                fz8Var2222.i(h19Var);
                                this.r.setRightDrawableOnClick(!z5 ? new zx8(this, (byte) 5) : null);
                                if (this.E2 == null) {
                                }
                                this.f.setRightDrawableOutside(false);
                                z6 = user2.scam;
                                if (z6) {
                                }
                                ut1 ut1Var522 = this.f;
                                int i5222 = !z6 ? 1 : 0;
                                if (this.L == null) {
                                }
                                ut1Var522.j(this.L);
                                this.n = fi6.M0(2131745502, null);
                                if (ij7.K2(user2)) {
                                }
                                getMessagesController().getClass();
                                F2 = ij7.F2(user2);
                                ut1 ut1Var3222 = this.f;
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
                                if (this.e1 != wkc.h(this.currentAccount).n) {
                                }
                                this.R6 = str;
                                o4();
                                r02Var = this.m5;
                                if (r02Var != null) {
                                }
                                this.f0.getImageReceiver().v0(PhotoViewer.S0(fileLocation) && (getLastStoryViewer() == null || getLastStoryViewer().t0.a != this.f0), this.v0 != null);
                            }
                        }
                    } else {
                        videoSize = null;
                    }
                    jncVar = null;
                    qt5 C22 = this.o0.C(m5, m4);
                    if (this.J2 == null) {
                    }
                    if (this.K2 == null) {
                    }
                    user = X1;
                    qt5Var2 = m4;
                    qt5Var3 = m5;
                    int i222 = this.P2;
                    if (qt5Var3 == null) {
                    }
                } else if (this.f1 != 0) {
                    TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.f1));
                    if (M0 != null) {
                        this.F2 = M0;
                    } else {
                        M0 = this.F2;
                    }
                    a64 a64Var = this.Y1;
                    if (a64Var != null) {
                        a64Var.i();
                    }
                    xi7 xi7Var2 = this.F6;
                    xi7 a2 = xi7.a(M0.emoji_status);
                    this.F6 = a2;
                    if (a2 == null) {
                        int I = bf2.I(M0);
                        yi7 yi7Var2 = ij7.s1(this.currentAccount).I3;
                        a2 = yi7Var2 == null ? null : yi7Var2.d(I);
                        this.F6 = a2;
                    }
                    if (xi7Var2 != a2) {
                        x4();
                    }
                    j19 j19Var2 = this.d1;
                    if (j19Var2 != null) {
                        j19Var2.b(bf2.J(M0), M0.emoji_status instanceof TLRPC.TL_emojiStatusCollectible);
                    }
                    TLRPC.EmojiStatus emojiStatus2 = M0.emoji_status;
                    D3(emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible ? (TLRPC.TL_emojiStatusCollectible) emojiStatus2 : null);
                    TLRPC.TL_forumTopic f2 = this.q1 ? getMessagesController().j4.f(this.f1, this.g1) : null;
                    if (bf2.T(M0)) {
                        if (!this.q1) {
                            TLRPC.ChatFull chatFull = this.v2;
                            if (chatFull != null) {
                                TLRPC.Chat chat2 = this.F2;
                                if (!chat2.megagroup) {
                                    if (chatFull.participants_count != 0) {
                                        if (!bf2.N(chat2)) {
                                        }
                                    }
                                }
                            }
                            G = this.F2.megagroup ? fi6.M0(2131748497, null).toLowerCase() : bf2.t0(M0) ? fi6.M0(2131752282, null).toLowerCase() : fi6.M0(2131752293, null).toLowerCase();
                        }
                        if (this.q1) {
                            int i6 = f2 != null ? f2.totalMessagesCount - 1 : 0;
                            if (i6 > 0) {
                                fi6.G(i6, "messages", Integer.valueOf(i6));
                            } else {
                                fi6.a0("TopicProfileStatus", null, 2131743570, M0.title);
                            }
                            SpannableString spannableString = new SpannableString(">");
                            spannableString.setSpan(new ip2(R.drawable.arrow_newchat, 0), 0, 1, 33);
                            G = new SpannableStringBuilder(M0.title).append(' ').append((CharSequence) spannableString);
                            z3 = true;
                            if (z2) {
                                gw1 gw1Var2 = (gw1) obj;
                                boolean z14 = gw1Var2.p1.getSubtitleTextView() instanceof sva;
                                yr1 yr1Var = gw1Var2.p1;
                                if (z14) {
                                    ((sva) yr1Var.getSubtitleTextView()).getText();
                                } else if (yr1Var.getSubtitleTextView() instanceof jo) {
                                    ((jo) gw1Var2.p1.getSubtitleTextView()).getText();
                                }
                                this.f0.setAnimateFromImageReceiver(gw1Var2.p1.getAvatarImageView().getImageReceiver());
                            }
                            if (!this.q1) {
                                charSequence = f2 != null ? f2.title : "";
                            } else if (bf2.p0(M0)) {
                                charSequence = fi6.M0(2131752178, null);
                            } else {
                                charSequence = M0.title;
                                if (charSequence == null) {
                                    charSequence = null;
                                }
                            }
                            if (charSequence == null) {
                                try {
                                    charSequence = oy3.m(charSequence, this.f.getPaint().getFontMetricsInt(), false, null, 0);
                                } catch (Exception unused) {
                                }
                                l = this.f.l(charSequence, false);
                                yua yuaVar2 = this.simpleActionBar;
                                if (yuaVar2 != null) {
                                    yuaVar2.setTitle(charSequence);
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
                                ut1 ut1Var6 = this.f;
                                int i7 = !z4 ? 1 : 0;
                                if (this.L == null) {
                                    s2a s2aVar2 = new s2a(i7);
                                    this.L = s2aVar2;
                                    s2aVar2.b(vxb.u0(vxb.b8, this.A0));
                                }
                                ut1Var6.j(this.L);
                                this.h = fi6.M0(2131745502, null);
                            } else {
                                boolean z15 = M0.verified;
                                ut1 ut1Var7 = this.f;
                                if (z15) {
                                    ut1Var7.j(x2());
                                    this.h = fi6.M0(2131754734, null);
                                } else {
                                    ut1Var7.j(null);
                                    this.h = null;
                                }
                            }
                            f = ri3.f(M0.emoji_status);
                            ut1 ut1Var8 = this.f;
                            if (f == 0) {
                                ut1Var8.i(k2(M0.emoji_status, false));
                                this.f.setRightDrawableOutside(true);
                                this.h = null;
                                if (bf2.w(1, M0)) {
                                    this.f.setRightDrawableOnClick(new zx8(this, (byte) 7));
                                    if (this.S) {
                                        this.S = true;
                                        getMediaDataController().a1();
                                    }
                                } else {
                                    TLRPC.EmojiStatus emojiStatus3 = M0.emoji_status;
                                    if (emojiStatus3 instanceof TLRPC.TL_emojiStatusCollectible) {
                                        this.f.setRightDrawableOnClick(new iy8(this, ((TLRPC.TL_emojiStatusCollectible) emojiStatus3).slug, r9 ? (byte) 1 : (byte) 0));
                                    }
                                }
                            } else {
                                ut1Var8.i(null);
                            }
                            j = M0.bot_verification_icon;
                            ut1 ut1Var9 = this.f;
                            if (j == 0) {
                                ut1Var9.setLeftDrawableOutside(true);
                                this.f.setLeftDrawable(h2(M0.bot_verification_icon));
                            } else {
                                ut1Var9.setLeftDrawable((Drawable) null);
                            }
                            if (bf2.d0(this.currentAccount, this.i1)) {
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                spannableStringBuilder2.append((CharSequence) "* ");
                                spannableStringBuilder2.setSpan(new ip2(R.drawable.mini_ephemeral_hidden_16, 0), 0, 1, 33);
                                spannableStringBuilder2.append((CharSequence) fi6.M0(2131751885, null));
                                spannableStringBuilder2.append((CharSequence) " * ");
                                int length = spannableStringBuilder2.length();
                                spannableStringBuilder2.setSpan(new ks3(), length - 2, length - 1, 33);
                                spannableStringBuilder2.append(G);
                                G = spannableStringBuilder2;
                            }
                            this.R6 = G;
                            this.S6 = null;
                            o4();
                            if (this.q1) {
                                fz8 fz8Var3 = this.r;
                                if (z3) {
                                    fz8Var3.setOnClickListener(new zx8(this, (byte) 8));
                                } else {
                                    fz8Var3.setOnClickListener(null);
                                    this.r.setClickable(false);
                                }
                            }
                            if (l) {
                                Z2(true);
                            }
                            TLRPC.ChatPhoto chatPhoto = M0.photo;
                            TLRPC.FileLocation fileLocation2 = (chatPhoto != null || this.q1) ? null : chatPhoto.photo_big;
                            if (!this.q1) {
                                ms4.p(this.f0, f2, true, true, this.A0);
                                m2 = null;
                                C = null;
                                m = null;
                            } else if (bf2.p0(this.F2)) {
                                TLRPC.Chat u1 = getMessagesController().u1(this.F2.id);
                                this.q0.p(u1);
                                m = qt5.m(this.currentAccount, 0, u1);
                                m2 = qt5.m(this.currentAccount, 1, u1);
                                C = this.o0.C(m2, m);
                            } else {
                                this.q0.p(M0);
                                m = qt5.m(this.currentAccount, 0, M0);
                                m2 = qt5.m(this.currentAccount, 1, M0);
                                ez8 ez8Var = this.o0;
                                C = ez8Var != null ? ez8Var.C(m2, m) : null;
                            }
                            boolean H = this.o0.H(null, m, m2, z);
                            if ((m != null || H) && this.q2 && (m3 = this.c.m(0)) != null) {
                                this.a.B0(0, m3.getTop() - o2(), f73.h);
                            }
                            String str3 = (C == null && C.p == 2) ? "g" : null;
                            if (this.K2 == null || this.q1) {
                                chat = M0;
                            } else {
                                TLRPC.Chat chat3 = M0;
                                this.f0.k(C, str3, m2, "50_50", this.q0, chat3);
                                chat = chat3;
                            }
                            if (m != null && ((qt5Var = this.C0) == null || m.s != qt5Var.s)) {
                                this.C0 = m;
                                getFileLoader().X(m, chat, null, 0, 1);
                            }
                            this.f0.getImageReceiver().v0(PhotoViewer.S0(fileLocation2) && (getLastStoryViewer() == null || getLastStoryViewer().t0.a != this.f0), this.v0 != null);
                        } else if (!this.F2.megagroup) {
                            fi6.S(new int[1], this.v2.participants_count);
                            boolean z16 = this.F2.megagroup;
                            TLRPC.ChatFull chatFull2 = this.v2;
                            if (z16) {
                                fi6.G(chatFull2.participants_count, "Members", new Object[0]);
                                G = fi6.H(',', "Members", this.v2.participants_count);
                            } else {
                                fi6.G(chatFull2.participants_count, "Subscribers", new Object[0]);
                                G = fi6.H(',', "Subscribers", this.v2.participants_count);
                            }
                        } else if (this.C2 <= 1 || (i = this.v2.participants_count) == 0) {
                            int i8 = this.v2.participants_count;
                            if (i8 == 0) {
                                G = M0.has_geo ? fi6.M0(2131748360, null).toLowerCase() : bf2.t0(M0) ? fi6.M0(2131748356, null).toLowerCase() : fi6.M0(2131748359, null).toLowerCase();
                            } else {
                                fi6.G(i8, "Members", new Object[0]);
                                G = fi6.H(',', "Members", this.v2.participants_count);
                            }
                        } else {
                            fi6.G(i, "Members", new Object[0]);
                            fi6.G(Math.min(this.C2, this.v2.participants_count), "OnlineCount", new Object[0]);
                            G = go4.x(fi6.H(',', "Members", this.v2.participants_count), ", ", fi6.H(',', "OnlineCount", Math.min(this.C2, this.v2.participants_count)));
                        }
                    } else if (bf2.k0(M0)) {
                        G = fi6.M0(2131742286, null);
                    } else if (bf2.l0(M0)) {
                        G = fi6.M0(2131742292, null);
                    } else {
                        int i9 = M0.participants_count;
                        TLRPC.ChatFull chatFull3 = this.v2;
                        if (chatFull3 != null && (chatParticipants = chatFull3.participants) != null) {
                            i9 = chatParticipants.participants.size();
                        }
                        G = (i9 == 0 || this.C2 <= 1) ? fi6.G(i9, "Members", new Object[0]) : go4.x(fi6.G(i9, "Members", new Object[0]), ", ", fi6.G(this.C2, "OnlineCount", new Object[0]));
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
                    ut1 ut1Var62 = this.f;
                    int i72 = !z4 ? 1 : 0;
                    if (this.L == null) {
                    }
                    ut1Var62.j(this.L);
                    this.h = fi6.M0(2131745502, null);
                    f = ri3.f(M0.emoji_status);
                    ut1 ut1Var82 = this.f;
                    if (f == 0) {
                    }
                    j = M0.bot_verification_icon;
                    ut1 ut1Var92 = this.f;
                    if (j == 0) {
                    }
                    if (bf2.d0(this.currentAccount, this.i1)) {
                    }
                    this.R6 = G;
                    this.S6 = null;
                    o4();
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
                    this.a.B0(0, m3.getTop() - o2(), f73.h);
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
                Z2(true);
            }
        }
        z2 = false;
        this.v5 = false;
        this.w5 = false;
        str = "";
        if (this.e1 == 0) {
        }
        Z2(true);
    }

    public final float q2(float f, float f2) {
        this.U6 = f;
        this.W6 = f2;
        byte b = this.J1;
        float l = Utilities.l(b == 2 ? 1.0f : (this.T1 >= 1.0f || b == 0) ? this.l2 : 0.0f);
        b5b b5bVar = this.T;
        return Math.max(0.0f, (v2() + this.u5) * l) + go4.z(1.0f, l, f2 * (b5bVar != null ? b5bVar.getVisibilityFactor() : 0.0f), f);
    }

    public final void q3(String str, q1 q1Var) {
        if (str.startsWith("@")) {
            getMessagesController().I3(str.substring(1), this, 0, q1Var);
            return;
        }
        if (str.startsWith("#") || str.startsWith("$")) {
            nm3 nm3Var = new nm3(null);
            nm3Var.p2 = str;
            presentFragment(nm3Var);
        } else {
            if (!str.startsWith("/") || this.parentLayout.getFragmentStack().size() <= 1) {
                return;
            }
            org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2);
            if (eVar instanceof gw1) {
                finishFragment();
                ((gw1) eVar).a0.K1(null, str, false, false);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x0202, code lost:
    
        if ((r4 instanceof org.telegram.tgnet.TLRPC.TL_fileLocationToBeDeprecated) == false) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0b4e, code lost:
    
        if ((o2() + (r2 + r3)) < r18.a.getMeasuredHeight()) goto L670;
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
    public final void q4() {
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
        uy8 uy8Var;
        sx8 sx8Var;
        v39 v39Var;
        int i2;
        long j;
        boolean z2;
        TLRPC.UserFull userFull;
        boolean z3;
        TLRPC.UserFull userFull2;
        TL_payments.starRefProgram starrefprogram;
        v19 v19Var;
        TLRPC.UserFull userFull3;
        TLRPC.ChatFull chatFull5;
        TLRPC.UserFull userFull4;
        TLRPC.ChatFull chatFull6;
        TLRPC.UserFull userFull5;
        TL_bots.BotInfo botInfo;
        TLRPC.UserFull userFull6;
        TLRPC.UserFull userFull7;
        m4(false);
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
        fsa fsaVar = this.R;
        if (fsaVar != null) {
            int[] iArr = fsaVar.c;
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
                    ii7 L0 = ij7.s1(this.currentAccount).L0(-j2);
                    if (L0 != null) {
                    }
                }
                if (this.s2) {
                    long j3 = this.e1;
                    if (j3 != 0) {
                        ii7 L02 = ij7.s1(this.currentAccount).L0(j3);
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
                if (!klc.D(X1) || this.s1) {
                    String p = klc.p(X1);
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
                    if (userFull10 == null || (userFull10.flags2 & 64) == 0 || ((v19Var = this.x2) != null && v19Var.c && v19Var.d.isEmpty())) {
                        j = 0;
                    } else {
                        j = 0;
                        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.w2.personal_channel_id));
                        if (M0 != null && (bf2.t0(M0) || !bf2.r0(M0))) {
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
                    if (z7 && (userFull2 = this.w2) != null && (starrefprogram = userFull2.starref_program) != null && (starrefprogram.flags & 2) == 0 && getMessagesController().n4.L2.f()) {
                        int i20 = this.O2;
                        this.T3 = i20;
                        this.O2 = i20 + 2;
                        this.U3 = i20 + 1;
                    }
                    if (this.s2) {
                        if (this.t2 == null && getContext() != null) {
                            this.t2 = cs0.d(getContext(), this.currentAccount, this.e1);
                        }
                        if (this.u2 == null && getContext() != null) {
                            this.u2 = dq0.b(getContext(), this.currentAccount, this.e1);
                        }
                        cs0 cs0Var = this.t2;
                        boolean z8 = cs0Var != null && cs0Var.d;
                        dq0 dq0Var = this.u2;
                        boolean z9 = dq0Var != null && dq0Var.f;
                        TLRPC.UserFull userFull13 = this.w2;
                        if (userFull13 == null || !userFull13.bot_can_manage_emoji_status) {
                            if (!sla.d((Activity) getContext(), this.currentAccount, this.e1)) {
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
                        if (!this.s1 && this.h5 && X1 != null && !X1.contact && !X1.bot && !klc.C(X1.id)) {
                            int i32 = this.O2;
                            this.O2 = i32 + 1;
                            this.a4 = i32;
                            z2 = true;
                        }
                        if (!this.s1 && this.e5 != 0 && this.f5 < j && bf2.y(13, getMessagesController().M0(Long.valueOf(-this.f5)))) {
                            int i33 = this.O2;
                            this.O2 = i33 + 1;
                            this.X3 = i33;
                            z2 = true;
                        }
                        if (!this.s1 || this.e5 == 0 || by2.r(this.currentAccount).x(this.e1)) {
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
                        ez8 ez8Var = this.o0;
                        if (ez8Var == null || ez8Var.getRealCount() == 0) {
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
                    if (getMessagesController().n4.Q0.f() || !getMessagesController().I0.isEmpty()) {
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
                    a7b.v(this.currentAccount, true).m();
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
                if ((chatFull7 != null && (!TextUtils.isEmpty(chatFull7.about) || (this.v2.location instanceof TLRPC.TL_channelLocation))) || bf2.t0(this.F2)) {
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
                    if (bf2.t0(this.F2)) {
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
                if (bf2.T(chat)) {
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
                        if (bf2.T(this.F2)) {
                            TLRPC.ChatFull chatFull10 = this.v2;
                            if (chatFull10 != null) {
                                if (this.q1 || (chatParticipants = chatFull10.participants) == null || chatParticipants.participants == null || (chatParticipants instanceof TLRPC.TL_chatParticipantsForbidden)) {
                                    if (!bf2.r0(this.F2) && bf2.w(3, this.F2) && this.v2.participants_hidden) {
                                        int i80 = this.O2;
                                        this.z4 = i80;
                                        this.O2 = i80 + 2;
                                        this.K4 = i80 + 1;
                                    }
                                    sy8 sy8Var = this.O;
                                    if (sy8Var != null) {
                                        sy8Var.H1();
                                    }
                                } else {
                                    if (bf2.w(3, this.F2) || (tL_chatBannedRights = this.F2.default_banned_rights) == null || !tL_chatBannedRights.invite_users) {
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
                                        sy8 sy8Var2 = this.O;
                                        if (sy8Var2 != null) {
                                            sy8Var2.l1(null, null);
                                        }
                                    } else {
                                        if (this.z4 != -1) {
                                            int i84 = this.O2;
                                            this.O2 = i84 + 1;
                                            this.K4 = i84;
                                        }
                                        sy8 sy8Var3 = this.O;
                                        if (sy8Var3 != null) {
                                            sy8Var3.l1(this.D2, this.v2);
                                        }
                                    }
                                }
                            }
                        } else {
                            if (this.q1 || (chatFull3 = this.v2) == null || !this.F2.megagroup || (chatParticipants2 = chatFull3.participants) == null || (arrayList = chatParticipants2.participants) == null || arrayList.isEmpty()) {
                                if (!bf2.r0(this.F2) && bf2.w(3, this.F2) && (chatFull2 = this.v2) != null && chatFull2.participants_hidden) {
                                    int i85 = this.O2;
                                    this.z4 = i85;
                                    this.O2 = i85 + 2;
                                    this.K4 = i85 + 1;
                                }
                                sy8 sy8Var4 = this.O;
                                if (sy8Var4 != null) {
                                    sy8Var4.H1();
                                }
                            } else {
                                if (!bf2.r0(this.F2) && bf2.w(3, this.F2) && this.v2.participants_count < getMessagesController().S2) {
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
                                    sy8 sy8Var5 = this.O;
                                    if (sy8Var5 != null) {
                                        sy8Var5.l1(null, null);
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
                                    long j4 = ij7.w1(this.currentAccount).getLong("dialog_join_requested_time_" + this.i1, -1L);
                                    if (j4 <= 0 || System.currentTimeMillis() - j4 >= 120000) {
                                        sx8 sx8Var2 = this.a0;
                                        if (sx8Var2 == null || !sx8Var2.f()) {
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
                                            uy8Var = this.a;
                                            if (uy8Var != null) {
                                                uy8Var.setTranslateSelectorPosition(this.P3);
                                            }
                                            sx8Var = this.a0;
                                            if (sx8Var != null) {
                                                sx8Var.o(7, z4);
                                            }
                                            v39Var = this.c0;
                                            if (v39Var != null) {
                                                TLRPC.UserFull userFull15 = this.w2;
                                                if (userFull15 != null) {
                                                    v39Var.setMusicDocument(userFull15.saved_music);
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
                                        uy8Var = this.a;
                                        if (uy8Var != null) {
                                        }
                                        sx8Var = this.a0;
                                        if (sx8Var != null) {
                                        }
                                        v39Var = this.c0;
                                        if (v39Var != null) {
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
                            uy8Var = this.a;
                            if (uy8Var != null) {
                            }
                            sx8Var = this.a0;
                            if (sx8Var != null) {
                            }
                            v39Var = this.c0;
                            if (v39Var != null) {
                            }
                        }
                        this.D0 = 0;
                        uy8Var = this.a;
                        if (uy8Var != null) {
                        }
                        sx8Var = this.a0;
                        if (sx8Var != null) {
                        }
                        v39Var = this.c0;
                        if (v39Var != null) {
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
                if (bf2.T(this.F2)) {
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
                uy8Var = this.a;
                if (uy8Var != null) {
                }
                sx8Var = this.a0;
                if (sx8Var != null) {
                }
                v39Var = this.c0;
                if (v39Var != null) {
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
            uy8Var = this.a;
            if (uy8Var != null) {
            }
            sx8Var = this.a0;
            if (sx8Var != null) {
            }
            v39Var = this.c0;
            if (v39Var != null) {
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
        uy8Var = this.a;
        if (uy8Var != null) {
        }
        sx8Var = this.a0;
        if (sx8Var != null) {
        }
        v39Var = this.c0;
        if (v39Var != null) {
        }
    }

    @Override // hm3
    public final boolean r(nm3 nm3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, s9c s9cVar) {
        long j = ((vl7) arrayList.get(0)).a;
        Bundle j2 = zu2.j("scrollToTopOnResume", true);
        if (ri3.B(j)) {
            j2.putInt("enc_id", (int) (4294967295L & j));
        } else if (ri3.D(j)) {
            j2.putLong("user_id", j);
        } else if (ri3.y(j)) {
            j2.putLong("chat_id", -j);
        }
        if (!getMessagesController().C(j2, nm3Var, null, null)) {
            return false;
        }
        ov7 notificationCenter = getNotificationCenter();
        int i3 = ov7.s;
        notificationCenter.n(this, i3);
        getNotificationCenter().k(i3, new Object[0]);
        presentFragment(new gw1(j2), true);
        removeSelfFromStack();
        getSendMessagesHelper().q0(lga.g(getMessagesController().X1(Long.valueOf(this.e1)), j, null, null, null, null, z2, i, i2));
        if (!TextUtils.isEmpty(charSequence)) {
            nga.Z(k5.a(this.currentAccount), charSequence, j, 0L, z2, i, i2);
        }
        return true;
    }

    public final float r2(float f) {
        this.X6 = f;
        byte b = this.J1;
        return go4.z(1.0f, Utilities.l(b == 2 ? 1.0f : (this.T1 >= 1.0f || b == 0) ? this.l2 : 0.0f), this.T != null ? this.T.getVisibilityFactor() * bm.M(3.0f) : 0.0f, f);
    }

    /* JADX WARN: Removed duplicated region for block: B:152:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x044a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r3(float f, float f2, int i, View view) {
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
                if (this.f1 != 0 && (M0 = getMessagesController().M0(Long.valueOf(this.f1))) != null && (this.g1 != 0 || bf2.t0(M0))) {
                    K = bf2.K(M0, false);
                    b = ri3.b(K, M0.usernames);
                    if (this.e1 != 0) {
                    }
                }
                return false;
            }
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e1));
            K = klc.p(X1);
            if (X1 != null && K != null) {
                b = ri3.b(K, X1.usernames);
                if (this.e1 != 0) {
                    TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(this.f1));
                    if (bf2.t0(M02)) {
                        StringBuilder sb2 = new StringBuilder("https://");
                        sb2.append(getMessagesController().P2);
                        sb2.append("/");
                        sb2.append(bf2.K(M02, false));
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
                    sz8 sz8Var = new sz8(this, getParentActivity(), sb, sb);
                    showDialog(sz8Var);
                    if (b != null && !b.editable) {
                        TL_fragment.TL_getCollectibleInfo tL_getCollectibleInfo = new TL_fragment.TL_getCollectibleInfo();
                        TL_fragment.TL_inputCollectibleUsername tL_inputCollectibleUsername = new TL_fragment.TL_inputCollectibleUsername();
                        tL_inputCollectibleUsername.username = b.username;
                        tL_getCollectibleInfo.collectible = tL_inputCollectibleUsername;
                        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getCollectibleInfo, new ew8(this, b, sz8Var, b2)), getClassGuid());
                        return true;
                    }
                } else if (!Z1(i, view3)) {
                    if (b != null && !b.editable) {
                        TL_fragment.TL_getCollectibleInfo tL_getCollectibleInfo2 = new TL_fragment.TL_getCollectibleInfo();
                        TL_fragment.TL_inputCollectibleUsername tL_inputCollectibleUsername2 = new TL_fragment.TL_inputCollectibleUsername();
                        tL_inputCollectibleUsername2.username = b.username;
                        tL_getCollectibleInfo2.collectible = tL_inputCollectibleUsername2;
                        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getCollectibleInfo2, new zr7(this, b, (byte) 12)), getClassGuid());
                        return true;
                    }
                    try {
                        m41.b0(this).i(fi6.M0(2131743223, null)).j();
                        ((ClipboardManager) org.telegram.messenger.a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", "@" + K));
                        return true;
                    } catch (Exception e) {
                        zf4.g(e, true);
                        return true;
                    }
                }
            }
            return false;
            return true;
        }
        if (i != this.I3) {
            if (i == this.H3 || i == this.U2) {
                if (!Z1(i, view3)) {
                    TLRPC.User X12 = getMessagesController().X1(Long.valueOf(this.e1));
                    if (X12 != null && (str = X12.phone) != null && str.length() != 0 && getParentActivity() != null) {
                        byte b4 = 3;
                        if (i == this.H3 && X12.phone.startsWith("888")) {
                            TL_fragment.TL_inputCollectiblePhone tL_inputCollectiblePhone = new TL_fragment.TL_inputCollectiblePhone();
                            String str5 = X12.phone;
                            tL_inputCollectiblePhone.phone = str5;
                            TL_fragment.TL_getCollectibleInfo tL_getCollectibleInfo3 = new TL_fragment.TL_getCollectibleInfo();
                            tL_getCollectibleInfo3.collectible = tL_inputCollectiblePhone;
                            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getCollectibleInfo3, new ew8(this, str5, X12, b4)), getClassGuid());
                            return true;
                        }
                        q06 K2 = q06.K(this, view3);
                        K2.Z(this.a.b1(view3, false));
                        K2.w = false;
                        if (i == this.H3) {
                            TLRPC.UserFull userFull3 = this.w2;
                            if (userFull3 != null && userFull3.phone_calls_available) {
                                K2.b(R.drawable.msg_calls, fi6.M0(2131752575, null), new vx8(this, X12, b3), false);
                                if (this.w2.video_calls_available) {
                                    K2.b(R.drawable.msg_videocall, fi6.M0(2131743166, null), new vx8(this, X12, b2), false);
                                }
                            }
                            if (!this.g5) {
                                K2.b(R.drawable.msg_calls_regular, fi6.M0(2131752609, null), new vx8(this, X12, b4), false);
                            }
                        }
                        K2.b(R.drawable.msg_copy, fi6.M0(2131751726, null), new vx8(this, X12, (byte) 4), false);
                        if (this.g5) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(bm.V2(fi6.M0(2131754235, null)));
                            int indexOf = TextUtils.indexOf((CharSequence) spannableStringBuilder, '*');
                            int lastIndexOf = TextUtils.lastIndexOf(spannableStringBuilder, '*');
                            if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
                                spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                                spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                                int i2 = lastIndexOf - 1;
                                spannableStringBuilder.setSpan(new whc(bm.o()), indexOf, i2, 33);
                                spannableStringBuilder.setSpan(new cs4(vxb.C6, this.A0), indexOf, i2, 33);
                            }
                            K2.k();
                            byte b5 = 13;
                            K2.p(13, bm.M(200.0f), spannableStringBuilder);
                            if (K2.C() instanceof TextView) {
                                TextView textView = (TextView) K2.C();
                                int i3 = vxb.C5;
                                xyb.R(textView, vxb.V(vxb.u0(i3, this.A0), 0, 6), null, xyb.M(i3), this.A0);
                                textView.setOnClickListener(new f20(b5));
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
                    if (!Z1(i, view3)) {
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
                            boolean s = ij7.s1(this.currentAccount).l4.s();
                            boolean[] zArr = {i == this.X2 || i == this.L3 || i == this.K3};
                            String C0 = qdc.C0();
                            pu puVar = new pu(this, view3, str6, i, zArr, strArr, C0);
                            if (zArr[0]) {
                                q2f.b(str6, new ux1(this, strArr, zArr, C0, s, puVar), new u78((Object) puVar, (byte) 17), false);
                                return true;
                            }
                            puVar.run();
                            return true;
                        }
                    }
                    return true;
                }
            } else if ((i == this.P3 || i == this.Q3) && getParentActivity() != null && (userFull2 = this.w2) != null) {
                if (i != this.P3) {
                    if (i == this.Q3 && !Z1(i, view3)) {
                        TLRPC.TL_businessLocation tL_businessLocation = this.w2.business_location;
                        if (tL_businessLocation != null) {
                            str2 = tL_businessLocation.address;
                            String str7 = str2;
                            AtomicReference atomicReference = new AtomicReference();
                            c0 c0Var = new c0(R.drawable.popup_fixed_alert, 0, this.A0, getParentActivity());
                            c0Var.U = new Path();
                            c0Var.setFitItems(true);
                            t7.c(false, false, c0Var, R.drawable.msg_copy, fi6.M0(2131751726, null), false, this.A0).setOnClickListener(new dg((org.telegram.ui.ActionBar.e) this, (Object) atomicReference, (Serializable) str7, i, (byte) 6));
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
                    str2 = e28.l0(this.currentAccount, userFull2.user, tL_businessWorkHours);
                    String str72 = str2;
                    AtomicReference atomicReference2 = new AtomicReference();
                    c0 c0Var2 = new c0(R.drawable.popup_fixed_alert, 0, this.A0, getParentActivity());
                    c0Var2.U = new Path();
                    c0Var2.setFitItems(true);
                    t7.c(false, false, c0Var2, R.drawable.msg_copy, fi6.M0(2131751726, null), false, this.A0).setOnClickListener(new dg((org.telegram.ui.ActionBar.e) this, (Object) atomicReference2, (Serializable) str72, i, (byte) 6));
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

    public final void r4(boolean z) {
        int i = z ? 8 : 0;
        this.a.setVisibility(i);
        this.b.setVisibility(z ? 0 : 8);
        this.U0.getSearchContainer().setVisibility(z ? 0 : 8);
        i39 i39Var = this.w0;
        if (i39Var != null) {
            i39Var.setActive(!z);
        }
        this.actionBar.G(z);
        this.Y.setVisibility(i);
        gz8 gz8Var = this.v0;
        if (gz8Var != null) {
            gz8Var.setVisibility(i);
        }
        this.f.setVisibility(i);
        this.r.setVisibility(i);
        fva fvaVar = this.T0;
        if (fvaVar != null) {
            fvaVar.setAlpha(1.0f);
            this.T0.setVisibility(i);
        }
        this.U0.setVisibility(i);
        this.f0.setAlpha(1.0f);
        this.Y.setAlpha(1.0f);
        gz8 gz8Var2 = this.v0;
        if (gz8Var2 != null) {
            gz8Var2.setAlpha(1.0f);
        }
        i39 i39Var2 = this.w0;
        if (i39Var2 != null) {
            i39Var2.setAlpha(1.0f);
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

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        gu5 gu5Var = this.r0;
        if (gu5Var != null) {
            gu5Var.f = bundle.getString("path");
        }
    }

    public final z63 s2() {
        z63 z63Var = this.K;
        if (z63Var != null) {
            return z63Var;
        }
        Drawable mutate = getParentActivity().getDrawable(R.drawable.msg_premium_liststar).mutate();
        this.E = mutate;
        mutate.setColorFilter(vxb.u0(vxb.ii, this.A0), PorterDuff.Mode.MULTIPLY);
        z63 z63Var2 = new z63(this.E, getParentActivity().getDrawable(R.drawable.msg_premium_prolfilestar).mutate());
        this.K = z63Var2;
        return z63Var2;
    }

    public final void s3() {
        ValueAnimator valueAnimator;
        if (!this.q2 || (valueAnimator = this.k2) == null || !valueAnimator.isRunning()) {
            t3(J1(), org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? bm.m : 0));
        } else {
            this.f2 = this.x6;
            this.h2 = this.y6;
        }
    }

    public final void s4() {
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
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        gu5 gu5Var = this.r0;
        if (gu5Var == null || (str = gu5Var.f) == null) {
            return;
        }
        bundle.putString("path", str);
    }

    public void setAvatarAnimationProgress(float f) {
        int u0;
        int u02;
        int u03;
        this.l2 = f;
        this.T1 = f;
        O1();
        yua yuaVar = this.simpleActionBar;
        if (yuaVar != null) {
            yuaVar.setAlpha(f);
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.getBackButton().setTranslationX(bm.U1(u2(bm.M(2.0f), 2, this.actionBar.getBackButton()), bm.M(2.0f), f));
        }
        if (this.J1 == 2) {
            this.f0.setProgressToExpand(f);
            sx8 sx8Var = this.a0;
            if (sx8Var != null) {
                sx8Var.setParentExpanded(f);
            }
            B3(f);
            v39 v39Var = this.c0;
            if (v39Var != null) {
                v39Var.setParentExpanded(f);
            }
            b5b b5bVar = this.T;
            if (b5bVar != null) {
                b5bVar.setParentExpanded(f);
            }
            S3();
            l4();
        }
        this.a.setAlpha(f);
        this.a.setTranslationX(bm.M(48.0f) - (bm.M(48.0f) * f));
        if (this.J1 != 2 || (u0 = this.s0) == 0) {
            if (this.e1 == 0) {
                if (bf2.S(this.currentAccount, this.f1)) {
                    boolean z = this.F2.megagroup;
                }
            }
            rxb rxbVar = this.A0;
            int[][] iArr = ad0.L;
            u0 = vxb.u0(vxb.U6, rxbVar);
        }
        int i = this.c5;
        if (i == 0) {
            i = vxb.u0(vxb.m8, this.A0);
        }
        this.d1.setBackgroundColor(hp2.f(f, hp2.o(i, 0), u0));
        r2c r2cVar = this.m0;
        int f2 = hp2.f(f, i, u0);
        r2cVar.k = true;
        r2cVar.b.setColor(f2);
        if (this.F6 != null) {
            u02 = -1;
        } else {
            if (this.e1 == 0) {
                if (bf2.S(this.currentAccount, this.f1)) {
                    boolean z2 = this.F2.megagroup;
                }
            }
            rxb rxbVar2 = this.A0;
            int[][] iArr2 = ad0.L;
            u02 = vxb.u0(vxb.a8, rxbVar2);
        }
        this.actionBar.L(hp2.f(this.T1, vxb.u0(vxb.p8, this.A0), u02), false);
        int u04 = this.F6 == null ? vxb.u0(vxb.ei, this.A0) : -1;
        int u05 = vxb.u0(vxb.u8, this.A0);
        ut1 ut1Var = this.f;
        if (ut1Var != null && this.J1 != 2) {
            ut1Var.setTextColor(hp2.f(f, u05, u04));
        }
        boolean[] zArr = this.K0;
        if (zArr[0]) {
            u03 = vxb.u0(vxb.ki, this.A0);
        } else {
            if (this.e1 == 0) {
                if (bf2.S(this.currentAccount, this.f1)) {
                    boolean z3 = this.F2.megagroup;
                }
            }
            rxb rxbVar3 = this.A0;
            int[][] iArr3 = ad0.L;
            u03 = vxb.u0(vxb.b8, rxbVar3);
        }
        int u06 = vxb.u0(zArr[0] ? vxb.ja : vxb.v8, this.A0);
        fz8 fz8Var = this.r;
        if (fz8Var != null && this.J1 != 2) {
            fz8Var.setTextColor(hp2.f(f, u06, G1(u03, Boolean.valueOf(zArr[0]))));
        }
        this.Q1 = this.S1 * f;
        long j = this.e1;
        if (j == 0) {
            j = this.f1;
        }
        rxb rxbVar4 = this.A0;
        int[][] iArr4 = ad0.L;
        int u07 = vxb.u0(vxb.j8[ad0.d(j)], rxbVar4);
        long j2 = this.e1;
        if (j2 == 0) {
            j2 = this.f1;
        }
        int c = ad0.c(j2);
        if (u07 != c) {
            this.q0.g(hp2.f(f, c, u07));
            this.f0.invalidate();
        }
        int i2 = this.d5;
        if (i2 != 0) {
            setNavigationBarColor(hp2.f(f, i2, getNavigationBarColor()));
        }
        this.d1.invalidate();
        Z2(true);
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        p09 p09Var = this.B6;
        if (p09Var != null) {
            p09Var.invalidate();
        }
        if (a() > 0) {
            dz8 dz8Var = this.f0;
            if (dz8Var != null) {
                dz8Var.setProgressToStoriesInsets(this.T1);
            }
            gz8 gz8Var = this.v0;
            if (gz8Var != null) {
                gz8Var.setProgressToStoriesInsets(this.T1);
            }
            i39 i39Var = this.w0;
            if (i39Var != null) {
                i39Var.setProgressToStoriesInsets(this.T1);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setParentLayout(dr5 dr5Var) {
        super.setParentLayout(dr5Var);
        a64 a64Var = this.Y1;
        if (a64Var != null) {
            a64Var.g();
            this.Y1 = null;
        }
        if (dr5Var == null || dr5Var.getParentActivity() == null) {
            return;
        }
        this.Y1 = new a64(dr5Var.getParentActivity().getWindow(), new tx8(this, (byte) 0));
    }

    @Override // ara
    public final boolean t() {
        return this.A6;
    }

    public final float t2(int i) {
        View subtitleTextView;
        sva svaVar;
        r02 r02Var = this.m5;
        if (r02Var == null || (r02Var instanceof gw1) || r02Var.q() == null) {
            return 1.0f;
        }
        aa2 q = this.m5.q();
        if (i == 0) {
            subtitleTextView = q.getTitleTextView();
            svaVar = this.f;
        } else {
            subtitleTextView = q.getSubtitleTextView();
            svaVar = this.r;
        }
        float textSize = svaVar.getPaint().getTextSize();
        if (!(subtitleTextView instanceof sva) || textSize <= 0.0f) {
            return 1.0f;
        }
        return ((sva) subtitleTextView).getPaint().getTextSize() / textSize;
    }

    public final void t3(float f, float f2) {
        float max = Math.max(0.0f, Math.min(1.0f, (this.Q1 - o2()) / ((this.a.getMeasuredWidth() - f2) - p2())));
        float O = ((bm.O(8.0f) + (bm.M(42.0f) * ((this.Q1 >= ((float) o2()) || max >= 0.33f) ? bm.U1(2.2857144f, 3.2857144f, Math.min(1.0f, max * 3.0f)) : o40.A(f, 72.0f, 24.0f, 42.0f)))) * f) + ((float) Math.floor(this.actionBar.getTranslationY() + (ms9.u(f, 1.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f, this.actionBar.getOccupyStatusBar() ? bm.m : 0) - (bm.p * 21.0f))));
        this.f2 = (bm.M(7.0f) * f) + bm.M(1.3f) + O;
        this.h2 = (((float) Math.floor(bm.p * 11.0f)) * f) + O + bm.M(24.0f);
    }

    public final void t4(boolean z) {
        org.telegram.ui.ActionBar.a aVar;
        if ((this.v0 == null && this.w0 == null) || (aVar = this.actionBar) == null || this.simpleActionBar == null) {
            return;
        }
        float f = aVar.getOccupyStatusBar() ? bm.m : 0.0f;
        int M = bm.M(7.0f);
        float right = this.simpleActionBar.getBackButton().getRight() + M;
        float menuPillLeft = this.simpleActionBar.getMenuPillLeft() - M;
        gz8 gz8Var = this.v0;
        if (gz8Var != null) {
            float y = ds1.y(this.actionBar.getHeight(), f, 2.0f, f);
            boolean z2 = Math.abs(right - gz8Var.g0) > 0.1f || Math.abs(menuPillLeft - gz8Var.h0) > 0.1f || Math.abs(y - gz8Var.i0) > 0.1f;
            gz8Var.g0 = right;
            gz8Var.h0 = menuPillLeft;
            if (z) {
                gz8Var.n0.e(true, menuPillLeft);
            }
            gz8Var.i0 = y;
            if (z2) {
                gz8Var.invalidate();
            }
        }
        i39 i39Var = this.w0;
        if (i39Var != null) {
            float y2 = ds1.y(this.actionBar.getHeight(), f, 2.0f, f);
            int p2 = p2();
            boolean z3 = Math.abs(right - i39Var.w) > 0.1f || Math.abs(menuPillLeft - i39Var.x) > 0.1f || Math.abs(y2 - i39Var.y) > 0.1f;
            i39Var.w = right;
            i39Var.x = menuPillLeft;
            if (z) {
                i39Var.G.e(true, menuPillLeft);
            }
            i39Var.y = y2;
            i39Var.F = p2 + y2;
            if (z3) {
                i39Var.invalidate();
            }
        }
    }

    @Override // hm3
    public final boolean u(nm3 nm3Var) {
        return false;
    }

    public final float u2(float f, int i, View view) {
        float left;
        int paddingLeft;
        r02 r02Var = this.m5;
        if (r02Var != null && !(r02Var instanceof gw1) && this.fragmentView != null && (view.getParent() instanceof View)) {
            aa2 q = this.m5.q();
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
                nm3 nm3Var = this.l5;
                View D = (nm3Var == null || nm3Var.getFragmentView() == null) ? this.m5.D() : this.l5.getFragmentView();
                RectF rectF = this.D6;
                if (ysc.c(view2, D, rectF)) {
                    float f2 = rectF.left;
                    if (ysc.c((View) view.getParent(), this.fragmentView, rectF)) {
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

    public final void u3() {
        uy8 uy8Var = this.a;
        if (uy8Var == null || this.c == null || uy8Var.getChildCount() <= 0 || this.L6) {
            return;
        }
        View view = null;
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        int i2 = -1;
        for (int i3 = 0; i3 < this.a.getChildCount(); i3++) {
            int T = RecyclerView.T(this.a.getChildAt(i3));
            View childAt = this.a.getChildAt(i3);
            if (T != -1 && childAt.getTop() < i) {
                i = childAt.getTop();
                i2 = T;
                view = childAt;
            }
        }
        if (view != null) {
            this.J6 = i2;
            int top = view.getTop();
            this.K6 = top;
            if (this.J6 == 0 && !this.p2 && top > o2()) {
                this.K6 = o2();
            }
            this.c.g1(i2, view.getTop() - this.a.getPaddingTop());
        }
    }

    public final void u4() {
        try {
            lz8 lz8Var = this.U;
            if (lz8Var != null && (lz8Var.getForeground() instanceof ColorDrawable)) {
                ((ColorDrawable) this.U.getForeground()).setColor(hp2.o(vxb.u0(vxb.X5, this.A0), 100));
            }
            float f = this.n6;
            Drawable drawable = this.E;
            int[] iArr = this.r7;
            if (drawable != null) {
                int T0 = bm.T0(f, 1.0f, vxb.u0(vxb.ii, this.A0), vxb.u0(vxb.xj, this.A0));
                int i = iArr[6];
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                if (T0 != i) {
                    drawable.setColorFilter(new PorterDuffColorFilter(T0, mode));
                }
                iArr[6] = T0;
            }
            Drawable drawable2 = this.n7;
            if (drawable2 != null) {
                int j2 = j2(vxb.P6);
                int i2 = iArr[3];
                PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
                if (j2 != i2) {
                    drawable2.setColorFilter(new PorterDuffColorFilter(j2, mode2));
                }
                iArr[3] = j2;
            }
            Drawable drawable3 = this.o7;
            if (drawable3 != null) {
                int j22 = j2(vxb.p8);
                int i3 = iArr[4];
                PorterDuff.Mode mode3 = PorterDuff.Mode.MULTIPLY;
                if (j22 != i3) {
                    drawable3.setColorFilter(new PorterDuffColorFilter(j22, mode3));
                }
                iArr[4] = j22;
            }
            Drawable drawable4 = this.p7;
            if (drawable4 != null) {
                int u0 = vxb.u0(vxb.z8, this.A0);
                int i4 = iArr[5];
                PorterDuff.Mode mode4 = PorterDuff.Mode.SRC_IN;
                if (u0 != i4) {
                    drawable4.setColorFilter(new PorterDuffColorFilter(u0, mode4));
                }
                iArr[5] = u0;
            }
            ip2 ip2Var = this.q7;
            if (ip2Var != null) {
                ip2Var.y = vxb.u0(vxb.fk, this.A0);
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
            zf4.g(e, true);
        }
    }

    @Override // vp6
    public final void v() {
        this.a.D0(0);
    }

    public final float v2() {
        if (this.T == null) {
            return 0.0f;
        }
        return this.T.getVisibilityFactor() * bm.M(22.0f);
    }

    public final void v3(boolean z) {
        int i = this.N4;
        if (i >= 0) {
            if (!z) {
                this.c.g1(i, -this.a.getPaddingTop());
                return;
            }
            nb6 nb6Var = new nb6(getParentActivity(), 2, 0.6f);
            nb6Var.a = this.N4;
            nb6Var.p = -this.a.getPaddingTop();
            this.c.v0(nb6Var);
        }
    }

    public final void v4() {
        TLRPC.UserFull userFull;
        if (this.Y0 == null) {
            return;
        }
        bm.W3(this.Y0, this.E2 == null && (((userFull = this.w2) != null && userFull.ttl_period > 0) || (this.v2 != null && bf2.y(13, this.F2) && this.v2.ttl_period > 0)), 0.8f, true, this.r5);
    }

    public final int w2() {
        if (this.q1) {
            return 0;
        }
        if (this.f1 == 0 || !bf2.c0(getMessagesController().M0(Long.valueOf(this.f1)))) {
            return bm.M(50.0f);
        }
        return bm.M(Y2() ? 24.0f : 38.0f);
    }

    public final ValueAnimator w3(final boolean z) {
        if (z) {
            bm.Y2(getParentActivity(), this.classGuid);
            bm.j3(getParentActivity(), this.classGuid);
        }
        ValueAnimator valueAnimator = this.W1;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.W1.cancel();
        }
        i39 i39Var = this.w0;
        if (i39Var != null) {
            i39Var.setActive(!z);
        }
        byte b = 0;
        final ValueAnimator ofFloat = ValueAnimator.ofFloat(this.V1, z ? 0.0f : 1.0f);
        final float f = this.Q1;
        this.b.setTranslationY(f);
        this.b.setVisibility(0);
        this.U0.setVisibility(0);
        this.a.setVisibility(0);
        Z2(true);
        this.Y.setVisibility(0);
        this.f.setVisibility(0);
        this.r.setVisibility(0);
        this.actionBar.G(this.V1 > 0.5f);
        int i = this.V1 > 0.5f ? 0 : 8;
        fva fvaVar = this.T0;
        if (fvaVar != null) {
            fvaVar.setVisibility(i);
        }
        this.U0.setVisibility(i);
        this.U0.getSearchContainer().setVisibility(this.V1 <= 0.5f ? 0 : 8);
        this.b.setEmptyView(this.P);
        this.Y.setClickable(false);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: qy8
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                RectF rectF = ProfileActivity.s7;
                ProfileActivity.this.T2(ofFloat, f, z);
            }
        });
        ofFloat.addListener(new vz8(this, z, b));
        if (!z) {
            this.Y4 = true;
            u3();
            bm.X2(getParentActivity(), this.classGuid);
            this.P.setPreventMoving(true);
        }
        ofFloat.setDuration(220L);
        ofFloat.setInterpolator(f73.f);
        this.W1 = ofFloat;
        return ofFloat;
    }

    public final void w4(boolean z) {
        boolean z2;
        TLRPC.ChatFull chatFull;
        float J1 = J1();
        this.u6 = J1 > 0.2f && !this.X1 && (this.r0 == null || this.P2 == -1);
        P1();
        db9 db9Var = this.s;
        if (db9Var == null || db9Var.getVisibility() == 8) {
            z2 = false;
        } else {
            this.s.setTranslationY((((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? bm.m : 0)) + this.Q1) + this.U1) - bm.M(29.5f));
            z2 = J1 > 0.2f && !this.X1 && !this.s1 && (this.r0 == null || this.P2 == -1);
            if (z2 && this.f1 != 0) {
                z2 = (!bf2.T(this.F2) || this.F2.megagroup || (chatFull = this.v2) == null || chatFull.linked_chat_id == 0 || (this.E3 == -1 && this.F3 == -1)) ? false : true;
            }
            if (!this.G1) {
                if (z2 != (this.s.getTag() == null)) {
                    db9 db9Var2 = this.s;
                    if (z2) {
                        db9Var2.setTag(null);
                    } else {
                        db9Var2.setTag(0);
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
                            this.w.playTogether(ObjectAnimator.ofFloat(this.s, (Property<db9, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.s, (Property<db9, Float>) View.SCALE_Y, 1.0f), ObjectAnimator.ofFloat(this.s, (Property<db9, Float>) View.ALPHA, 1.0f));
                        } else {
                            animatorSet2.setInterpolator(new AccelerateInterpolator());
                            this.w.playTogether(ObjectAnimator.ofFloat(this.s, (Property<db9, Float>) View.SCALE_X, 0.2f), ObjectAnimator.ofFloat(this.s, (Property<db9, Float>) View.SCALE_Y, 0.2f), ObjectAnimator.ofFloat(this.s, (Property<db9, Float>) View.ALPHA, 0.0f));
                        }
                        this.w.setDuration(150L);
                        this.w.addListener(new iz8(this, b));
                        this.w.start();
                    } else {
                        this.s.setScaleX(z2 ? 1.0f : 0.2f);
                        this.s.setScaleY(z2 ? 1.0f : 0.2f);
                        this.s.setAlpha(z2 ? 1.0f : 0.0f);
                    }
                }
            }
        }
        gz8 gz8Var = this.v0;
        if (gz8Var != null) {
            float measuredWidth = this.Z.getMeasuredWidth() - bm.M(40.0f);
            int i = this.actionBar.getOccupyStatusBar() ? bm.m : 0;
            gz8Var.j0 = measuredWidth;
            gz8Var.l0 = z2;
            gz8Var.k0 = (org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + i;
            gz8Var.invalidate();
        }
        i39 i39Var = this.w0;
        if (i39Var != null) {
            i39Var.setExpandCoords(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? bm.m : 0) + this.Q1 + this.U1);
        }
    }

    public final z63 x2() {
        z63 z63Var = this.J;
        if (z63Var != null) {
            return z63Var;
        }
        this.y = vxb.O1.getConstantState().newDrawable().mutate();
        this.I = vxb.P1.getConstantState().newDrawable().mutate();
        xi7 xi7Var = this.F6;
        if (xi7Var != null) {
            boolean o = xi7Var.o(vxb.I.o());
            xi7 xi7Var2 = this.F6;
            int a = vxb.a(0.1f, vxb.I.o() ? -0.1f : -0.08f, o ? xi7Var2.k() : xi7Var2.i());
            Drawable drawable = this.y;
            int T0 = bm.T0(this.n6, 1.0f, a, vxb.u0(vxb.xj, this.A0));
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            drawable.setColorFilter(T0, mode);
            this.I.setColorFilter(bm.T0(this.n6, 1.0f, -1, vxb.u0(vxb.X5, this.A0)), mode);
        }
        z63 z63Var2 = new z63(new lp2(this.y, this.I), getParentActivity().getDrawable(R.drawable.verified_profile));
        this.J = z63Var2;
        return z63Var2;
    }

    public final void x4() {
        ipa ipaVar;
        iqa iqaVar;
        dd6 dd6Var;
        int u0;
        this.G6.clear();
        j19 j19Var = this.d1;
        if (j19Var != null) {
            j19Var.a(this.F6, true);
        }
        fz8 fz8Var = this.r;
        if (fz8Var != null) {
            this.r.setTextColor(hp2.f(this.l2, G1(fz8Var.getTag() instanceof Integer ? vxb.u0(((Integer) this.r.getTag()).intValue(), this.A0) : vxb.u0(vxb.v8, this.A0), Boolean.valueOf(this.K0[0])), -1275068417));
        }
        h19 h19Var = this.Y6;
        if (h19Var != null) {
            h19Var.a(hp2.f(this.l2, vxb.p1(0.5f, vxb.a(0.18f, -0.1f, this.c1)), 603979775));
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.L(hp2.f(this.n6, this.F6 != null ? -1 : vxb.u0(vxb.p8, this.A0), vxb.u0(vxb.s8, this.A0)), false);
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            xi7 xi7Var = this.F6;
            aVar2.K(hp2.f(this.n6, xi7Var != null ? 1090519039 : xi7Var != null ? 553648127 : vxb.u0(vxb.Z7, this.A0), vxb.u0(vxb.t8, this.A0)), false);
        }
        if (this.y != null) {
            xi7 xi7Var2 = this.F6;
            if (xi7Var2 != null) {
                int g = xi7Var2.g();
                boolean o = this.F6.o(vxb.I.o());
                xi7 xi7Var3 = this.F6;
                u0 = vxb.a(0.1f, vxb.I.o() ? -0.1f : -0.08f, hp2.f(0.4f, g, o ? xi7Var3.k() : xi7Var3.i()));
            } else {
                u0 = vxb.u0(vxb.ii, this.A0);
            }
            this.y.setColorFilter(bm.T0(this.n6, 1.0f, u0, vxb.u0(vxb.xj, this.A0)), PorterDuff.Mode.MULTIPLY);
        }
        if (this.I != null) {
            this.I.setColorFilter(bm.T0(this.n6, 1.0f, this.F6 != null ? -1 : vxb.u0(vxb.ji, this.A0), vxb.u0(vxb.X5, this.A0)), PorterDuff.Mode.MULTIPLY);
        }
        ut1 ut1Var = this.f;
        if (ut1Var != null) {
            ut1Var.setTextColor(hp2.f(this.l2, hp2.f(this.n6, this.F6 != null ? -1 : vxb.u0(vxb.ei, this.A0), vxb.u0(vxb.xj, this.A0)), -1));
        }
        j80 j80Var = this.a1;
        if (j80Var != null && (dd6Var = (dd6) j80Var.e) != null) {
            dd6Var.invalidate();
        }
        Drawable drawable = this.x;
        if (drawable != null) {
            drawable.setColorFilter(this.F6 == null ? hp2.f(this.T1, vxb.u0(vxb.ad, this.A0), -1) : -1, PorterDuff.Mode.MULTIPLY);
        }
        v39 v39Var = this.c0;
        if (v39Var != null) {
            v39Var.setColor(this.F6);
        }
        bm.e0(this.a, new yx8(this, (byte) 2));
        sy8 sy8Var = this.O;
        if (sy8Var != null && (iqaVar = sy8Var.L0) != null) {
            iqaVar.updateColors();
        }
        sy8 sy8Var2 = this.O;
        if (sy8Var2 != null && (ipaVar = sy8Var2.b0) != null) {
            ipaVar.p();
        }
        y4();
        X3();
        gz8 gz8Var = this.v0;
        if (gz8Var != null) {
            gz8Var.f(true, true);
        }
        i39 i39Var = this.w0;
        if (i39Var != null) {
            i39Var.c();
        }
    }

    @Override // fu5
    public final boolean y() {
        return false;
    }

    public final boolean y2() {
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

    public final void y3() {
        sx8 sx8Var = this.a0;
        if (sx8Var != null) {
            if (this.s1) {
                sx8Var.F = (byte) 6;
                return;
            }
            if (this.q1) {
                sx8Var.F = (byte) 5;
                return;
            }
            if (this.s2) {
                sx8Var.F = (byte) 2;
                return;
            }
            if (this.e1 != 0) {
                sx8Var.F = (byte) 0;
                return;
            }
            if (this.f1 != 0) {
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.f1));
                if (!bf2.T(M0)) {
                    this.a0.F = (byte) 3;
                    return;
                }
                boolean n0 = bf2.n0(M0);
                sx8 sx8Var2 = this.a0;
                if (n0) {
                    sx8Var2.F = (byte) 3;
                } else if (bf2.c0(M0)) {
                    sx8Var2.F = (byte) 4;
                } else {
                    sx8Var2.F = (byte) 1;
                }
            }
        }
    }

    public final void y4() {
        if (this.s != null) {
            try {
                int u0 = vxb.u0(vxb.gi, this.A0);
                int u02 = vxb.u0(vxb.hi, this.A0);
                int u03 = vxb.u0(vxb.fi, this.A0);
                if (this.F6 != null && vxb.c1(u0)) {
                    u0 = vxb.a(0.05f, -0.04f, this.F6.c(false));
                    xi7 xi7Var = this.F6;
                    if (xi7Var != null) {
                        int d = xi7Var.d(vxb.I.o());
                        u02 = vxb.z(vxb.I.o(), vxb.u0(vxb.p6, this.A0), d, u02, d);
                    }
                    u03 = -1;
                }
                db9 db9Var = this.O6;
                db9 db9Var2 = this.s;
                int[] iArr = this.P6;
                if (db9Var == db9Var2 && iArr[0] == u0 && iArr[1] == u02 && iArr[2] == u03) {
                    return;
                }
                this.O6 = db9Var2;
                iArr[0] = u0;
                iArr[1] = u02;
                iArr[2] = u03;
                Drawable mutate = this.fragmentView.getContext().getResources().getDrawable(R.drawable.floating_shadow_profile).mutate();
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                mutate.setColorFilter(new PorterDuffColorFilter(-16777216, mode));
                lp2 lp2Var = new lp2(mutate, vxb.f0(bm.M(56.0f), u0, u02), 0, 0);
                int M = bm.M(56.0f);
                int M2 = bm.M(56.0f);
                lp2Var.e = M;
                lp2Var.f = M2;
                this.s.setBackground(lp2Var);
                this.s.setColorFilter(new PorterDuffColorFilter(u03, mode));
            } catch (Exception unused) {
            }
        }
    }

    public final void z2() {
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
    public final void z3(float f) {
        int u0;
        boolean z;
        h19 h19Var;
        int i;
        int f2;
        i39 i39Var;
        j19 j19Var;
        if (this.actionBar != null) {
            this.glassEngine.g();
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? bm.m : 0);
            this.m2 = f;
            float V1 = bm.V1(f, this.n2);
            this.l2 = V1;
            O1();
            this.Y.setScaleX(this.c2);
            this.Y.setScaleY(this.c2);
            this.Y.setTranslationY(bm.U1((float) Math.ceil(this.b2), 0.0f, V1));
            this.f0.setRoundRadiusForExpand((int) bm.U1(w2(), 0.0f, V1));
            dz8 dz8Var = this.f0;
            float f3 = this.c2;
            boolean z2 = this.q2;
            dz8Var.I = V1;
            dz8Var.J = f3;
            dz8Var.H = z2;
            gz8 gz8Var = this.v0;
            if (gz8Var != null) {
                gz8Var.setExpandProgress(V1);
            }
            i39 i39Var2 = this.w0;
            if (i39Var2 != null) {
                i39Var2.setExpandProgress(V1);
            }
            b5b b5bVar = this.T;
            if (b5bVar != null) {
                b5bVar.setParentExpanded(V1);
            }
            sx8 sx8Var = this.a0;
            if (sx8Var != null) {
                sx8Var.setParentExpanded(V1);
            }
            B3(V1);
            v39 v39Var = this.c0;
            if (v39Var != null) {
                v39Var.setParentExpanded(V1);
            }
            fva fvaVar = this.U0;
            if (fvaVar != null) {
                float f4 = 1.0f - V1;
                fvaVar.setAlpha(f4);
                this.U0.setScaleY(f4);
                this.U0.setVisibility(0);
                fva fvaVar2 = this.U0;
                fvaVar2.setClickable(fvaVar2.getAlpha() > 0.5f);
            }
            float J1 = J1();
            if (J1 >= 1.0f) {
                this.f0.setAlpha(1.0f);
            }
            if (!this.q2) {
                t3(J1, currentActionBarHeight);
            } else if (this.Q1 >= p2() && this.i2 < 0.33f) {
                s3();
            }
            s2a s2aVar = this.L;
            if (s2aVar != null) {
                s2aVar.b(hp2.f(V1, vxb.u0(vxb.b8, this.A0), -1275068417));
            }
            Drawable drawable = this.x;
            if (drawable != null) {
                drawable.setColorFilter(this.F6 != null ? -1 : hp2.f(V1, vxb.u0(vxb.ad, this.A0), -1), PorterDuff.Mode.MULTIPLY);
            }
            z63 z63Var = this.J;
            if (z63Var != null) {
                z63Var.a(V1);
            }
            z63 z63Var2 = this.K;
            if (z63Var2 != null) {
                z63Var2.a(V1);
            }
            Y3(V1);
            float f5 = this.e2;
            float f6 = this.g2;
            float O = bm.O(8.0f);
            float O2 = bm.O(this.q2 ? 8.0f : -24.0f);
            float O3 = bm.O(18.0f) - ((FrameLayout.LayoutParams) this.f.getLayoutParams()).leftMargin;
            float f7 = currentActionBarHeight;
            float e2 = (((this.Q1 + f7) - e2()) - bm.O(30.0f)) - this.f.getBottom();
            float y = ds1.y(O3, f5, 2.0f, O + f5);
            float f8 = this.f2;
            float f9 = 1.0f - V1;
            float f10 = f9 * f9;
            float f11 = f9 * 2.0f * V1;
            float f12 = (y * f11) + (f5 * f10);
            float f13 = V1 * V1;
            float f14 = (O3 * f13) + f12;
            float y2 = (e2 * f13) + (ds1.y(e2, f8, 2.0f, O2 + f8) * f11) + (f8 * f10);
            float O4 = bm.O(16.0f) - ((FrameLayout.LayoutParams) this.r.getLayoutParams()).leftMargin;
            float e22 = (((this.Q1 + f7) - e2()) - bm.O(10.0f)) - this.r.getBottom();
            float y3 = ds1.y(O4, f6, 2.0f, O + f6);
            float f15 = this.h2;
            float f16 = (O4 * f13) + (y3 * f11) + (f6 * f10);
            float y4 = (f13 * e22) + (f11 * ds1.y(e22, f15, 2.0f, O2 + f15)) + (f10 * f15);
            float floor = ((float) Math.floor(this.actionBar.getTranslationY() + (((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + (this.actionBar.getOccupyStatusBar() ? bm.m : 0)) - (bm.p * 21.0f)))) + bm.M(1.3f);
            float O5 = bm.O(22.7f) + floor;
            this.f.setTranslationX(f14);
            this.f.setTranslationY(Math.max(floor, y2));
            this.r.setTranslationX(q2(f16, Math.min(1.0f, J1) * this.V6));
            this.r.setTranslationY(r2(Math.max(O5, y4)));
            S3();
            l4();
            Object tag = this.r.getTag();
            if (tag instanceof Integer) {
                Integer num = (Integer) tag;
                u0 = vxb.u0(num.intValue(), this.A0);
                if (num.intValue() == vxb.ki) {
                    z = true;
                    this.r.setTextColor(hp2.f(V1, G1(u0, Boolean.valueOf(z)), -1275068417));
                    if (this.Q1 > p2()) {
                        this.f.setPivotY(bm.X1(V1, 0, r4.getMeasuredHeight()));
                        float f17 = (0.12f * J1) + 1.0f;
                        this.f.setScaleX(bm.U1(f17, 1.38f, V1));
                        this.f.setScaleY(bm.U1(f17, 1.38f, V1));
                    }
                    a3(0, Math.min(1.0f, J1), true);
                    h19Var = this.Y6;
                    if (h19Var != null) {
                        h19Var.a(hp2.f(this.l2, vxb.p1(0.5f, vxb.a(0.18f, -0.1f, this.c1)), 603979775));
                    }
                    ut1 ut1Var = this.f;
                    if (this.F6 == null) {
                        f2 = -1;
                        i = -1;
                    } else {
                        i = -1;
                        f2 = hp2.f(this.l2, vxb.u0(vxb.ei, this.A0), -1);
                    }
                    ut1Var.setTextColor(f2);
                    this.actionBar.L(this.F6 == null ? i : hp2.f(V1, vxb.u0(vxb.p8, this.A0), i), false);
                    this.actionBar.setMenuOffsetSuppressed(true);
                    this.f0.setForegroundAlpha(V1);
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Y.getLayoutParams();
                    layoutParams.width = (int) bm.U1(bm.O(100.0f), this.a.getMeasuredWidth() / this.c2, V1);
                    layoutParams.height = (int) bm.U1(bm.O(100.0f), (this.Q1 + f7) / this.c2, V1);
                    d2();
                    this.Y.requestLayout();
                    i39Var = this.w0;
                    if (i39Var != null) {
                        i39Var.setExpandProgress(V1);
                    }
                    V3();
                    j19Var = this.d1;
                    if (j19Var == null && j19Var.L) {
                        j19Var.invalidate();
                        return;
                    }
                }
            } else {
                u0 = vxb.u0(vxb.v8, this.A0);
            }
            z = false;
            this.r.setTextColor(hp2.f(V1, G1(u0, Boolean.valueOf(z)), -1275068417));
            if (this.Q1 > p2()) {
            }
            a3(0, Math.min(1.0f, J1), true);
            h19Var = this.Y6;
            if (h19Var != null) {
            }
            ut1 ut1Var2 = this.f;
            if (this.F6 == null) {
            }
            ut1Var2.setTextColor(f2);
            this.actionBar.L(this.F6 == null ? i : hp2.f(V1, vxb.u0(vxb.p8, this.A0), i), false);
            this.actionBar.setMenuOffsetSuppressed(true);
            this.f0.setForegroundAlpha(V1);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.Y.getLayoutParams();
            layoutParams2.width = (int) bm.U1(bm.O(100.0f), this.a.getMeasuredWidth() / this.c2, V1);
            layoutParams2.height = (int) bm.U1(bm.O(100.0f), (this.Q1 + f7) / this.c2, V1);
            d2();
            this.Y.requestLayout();
            i39Var = this.w0;
            if (i39Var != null) {
            }
            V3();
            j19Var = this.d1;
            if (j19Var == null) {
            }
        }
    }

    @Override // vp6
    public final void H() {
    }

    @Override // fu5
    public final void U() {
    }

    public ProfileActivity(Bundle bundle) {
        this(bundle, null);
    }
}

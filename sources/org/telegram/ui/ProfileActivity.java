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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class ProfileActivity extends org.telegram.ui.ActionBar.e implements r18, vo3, f0b, ez5, aza, hv6 {
    public static final RectF v7 = new RectF();
    public static final int w7 = cm.M(16.0f);
    public View A0;
    public boolean A1;
    public t89 A2;
    public int A3;
    public int A4;
    public ImageReceiver A5;
    public float A6;
    public final b69 B0;
    public int B1;
    public boolean B2;
    public int B3;
    public int B4;
    public FrameLayout B5;
    public float B6;
    public final Paint C0;
    public boolean C1;
    public k89 C2;
    public int C3;
    public int C4;
    public FrameLayout[] C5;
    public final float[] C6;
    public f6c D0;
    public boolean D1;
    public String D2;
    public int D3;
    public int D4;
    public SpannableStringBuilder D5;
    public boolean D6;
    public byte E0;
    public boolean E1;
    public long E2;
    public int E3;
    public int E4;
    public SpannableStringBuilder E5;
    public m79 E6;
    public qy5 F0;
    public cu6 F1;
    public int F2;
    public int F3;
    public int F4;
    public f71[] F5;
    public float F6;
    public int G0;
    public boolean G1;
    public ArrayList G2;
    public int G3;
    public int G4;
    public m81 G5;
    public final RectF G6;
    public Drawable H;
    public int H0;
    public long H1;
    public TLRPC.EncryptedChat H2;
    public int H3;
    public int H4;
    public FrameLayout H5;
    public float H6;
    public Long I;
    public int I0;
    public float I1;
    public TLRPC.Chat I2;
    public int I3;
    public int I4;
    public f71 I5;
    public uo7 I6;
    public pm J;
    public boolean J0;
    public boolean J1;
    public TL_bots.BotInfo J2;
    public int J3;
    public int J4;
    public final i89 J5;
    public final SparseIntArray J6;
    public pm K;
    public boolean K0;
    public boolean K1;
    public TLRPC.ChannelParticipant K2;
    public int K3;
    public int K4;
    public final boolean K5;
    public int K6;
    public Drawable L;
    public boolean L0;
    public boolean L1;
    public TL_account.TL_password L2;
    public int L3;
    public int L4;
    public float L5;
    public AnimatorSet L6;
    public c83 M;
    public boolean M0;
    public byte M1;
    public TLRPC.FileLocation M2;
    public int M3;
    public int M4;
    public float M5;
    public int M6;
    public c83 N;
    public final boolean[] N0;
    public boolean N1;
    public TLRPC.FileLocation N2;
    public int N3;
    public int N4;
    public float N5;
    public int N6;
    public oaa O;
    public boolean O0;
    public boolean O1;
    public qy5 O2;
    public int O3;
    public boolean O4;
    public boolean O5;
    public boolean O6;
    public UndoView P;
    public boolean P0;
    public boolean P1;
    public final Rect P2;
    public int P3;
    public boolean P4;
    public ValueAnimator P5;
    public boolean P6;
    public u79 Q;
    public boolean Q0;
    public boolean Q1;
    public b3c Q2;
    public int Q3;
    public int Q4;
    public final Paint Q5;
    public boolean Q6;
    public s59 R;
    public boolean R0;
    public boolean R1;
    public int R2;
    public int R3;
    public int R4;
    public final e79 R5;
    public ei9 R6;
    public rkb S;
    public ImageView S0;
    public boolean S1;
    public int S2;
    public int S3;
    public int S4;
    public boolean S5;
    public final int[] S6;
    public boolean T;
    public g3b T0;
    public float T1;
    public int T2;
    public int T3;
    public int T4;
    public final k69 T5;
    public float T6;
    public e0b U;
    public g3b U0;
    public float U1;
    public int U2;
    public int U3;
    public boolean U4;
    public final y95 U5;
    public CharSequence U6;
    public boolean V;
    public g3b V0;
    public float V1;
    public int V2;
    public int V3;
    public boolean V4;
    public h95 V5;
    public CharSequence V6;
    public bdb W;
    public g3b W0;
    public float W1;
    public int W2;
    public int W3;
    public int W4;
    public h95 W5;
    public boolean W6;
    public l69 X;
    public g3b X0;
    public int X1;
    public int X2;
    public int X3;
    public final ArrayList X4;
    public float X5;
    public float X6;
    public bi9 Y;
    public c8 Y0;
    public float Y1;
    public int Y2;
    public int Y3;
    public final ArrayList Y4;
    public View Y5;
    public float Y6;
    public bi9 Z;
    public c8 Z0;
    public ValueAnimator Z1;
    public int Z2;
    public int Z3;
    public byte Z4;
    public int Z5;
    public float Z6;
    public u59 a;
    public pr5 a0;
    public c8 a1;
    public boolean a2;
    public int a3;
    public int a4;
    public boolean a5;
    public int a6;
    public float a7;
    public bn9 b;
    public la6 b0;
    public ImageView b1;
    public w84 b2;
    public int b3;
    public int b4;
    public boolean b5;
    public int b6;
    public f89 b7;
    private int botPermissionBiometry;
    private int botPermissionEmojiStatus;
    private int botPermissionLocation;
    public w59 c;
    public gfa c0;
    public c8 c1;
    public final HashMap c2;
    public int c3;
    public int c4;
    public j69 c5;
    public int c6;
    public n89 c7;
    public s79 d;
    public r49 d0;
    public u80 d1;
    public float d2;
    public int d3;
    public int d4;
    public View d5;
    public nn0 d6;
    public pr5 d7;
    public e89 e;
    public zo7 e0;
    public float e1;
    public float e2;
    public int e3;
    public int e4;
    public float e5;
    public final kf8 e6;
    public int e7;
    public mu1 f;
    public ta9 f0;
    public int f1;
    public float f2;
    public int f3;
    public int f4;
    public int f5;
    public final m69 f6;
    public Boolean f7;
    public j89 g0;
    public h89 g1;
    public float g2;
    public int g3;
    public int g4;
    public int g5;
    public nn0 g6;
    public TLRPC.TL_emojiStatusCollectible g7;
    public String h;
    public zn h0;
    public long h1;
    public float h2;
    public int h3;
    public int h4;
    public int h5;
    public d79[] h6;
    public int h7;
    public d69 i0;
    public long i1;
    public float i2;
    public int i3;
    public int i4;
    public long i5;
    public q89 i6;
    public boolean i7;
    public AnimatorSet j0;
    public long j1;
    public float j2;
    public int j3;
    public int j4;
    public boolean j5;
    public float j6;
    public int j7;
    public bn5 k0;
    public boolean k1;
    public float k2;
    public int k3;
    public int k4;
    public boolean k5;
    public int k6;
    public int k7;
    public ImageView l0;
    public long l1;
    public float l2;
    public int l3;
    public int l4;
    public String l5;
    public float l6;
    public int l7;
    public ImageView m0;
    public boolean m1;
    public float m2;
    public int m3;
    public int m4;
    public String m5;
    public final fo0 m6;
    public final x95 m7;
    public String n;
    public ImageView n0;
    public boolean n1;
    public ValueAnimator n2;
    public int n3;
    public int n4;
    public String n5;
    public o69 n6;
    public final jn0 n7;
    public ImageView o0;
    public boolean o1;
    public float o2;
    public int o3;
    public int o4;
    public bp3 o5;
    public AnimatorSet o6;
    public yh0 o7;
    public mbc p0;
    public long p1;
    public float p2;
    public int p3;
    public int p4;
    public t12 p5;
    public AnimatorSet p6;
    public final Paint p7;
    public w89 q0;
    public boolean q1;
    public final float[] q2;
    public int q3;
    public int q4;
    public final HashSet q5;
    public float q6;
    public Drawable q7;
    public f69 r;
    public e69 r0;
    public boolean r1;
    public boolean r2;
    public int r3;
    public int r4;
    public k79 r5;
    public boolean r6;
    public Drawable r7;
    public ei9 s;
    public w79 s0;
    public boolean s1;
    public boolean s2;
    public int s3;
    public int s4;
    public final h69 s5;
    public final h69 s6;
    public Drawable s7;
    public ld0 t0;
    public boolean t1;
    public boolean t2;
    public int t3;
    public int t4;
    public final q69 t5;
    public View t6;
    public mq2 t7;
    public fz5 u0;
    public boolean u1;
    public final Paint u2;
    public int u3;
    public int u4;
    public boolean u5;
    public int u6;
    public final int[] u7;
    public int v0;
    public boolean v1;
    public boolean v2;
    public int v3;
    public int v4;
    public b79 v5;
    public int v6;
    public AnimatorSet w;
    public mbc w0;
    public boolean w1;
    public ss0 w2;
    public int w3;
    public int w4;
    public float w5;
    public CharSequence w6;
    public Drawable x;
    public ka9 x0;
    public int x1;
    public tq0 x2;
    public int x3;
    public int x4;
    public float x5;
    public boolean x6;
    public Drawable y;
    public g69 y0;
    public boolean y1;
    public TLRPC.ChatFull y2;
    public int y3;
    public int y4;
    public boolean y5;
    public final i69 y6;
    public ga9 z0;
    public boolean z1;
    public TLRPC.UserFull z2;
    public int z3;
    public int z4;
    public boolean z5;
    public float[] z6;

    public ProfileActivity(Bundle bundle, e0b e0bVar) {
        super(bundle);
        this.h = null;
        this.n = null;
        this.A0 = null;
        this.B0 = new b69(this, (byte) 0);
        this.C0 = new Paint(1);
        this.N0 = new boolean[1];
        this.e1 = 1.0f;
        this.F1 = new cu6();
        this.P1 = true;
        this.Q1 = false;
        this.R1 = false;
        this.S1 = false;
        this.U1 = 1.0f;
        this.c2 = new HashMap();
        this.q2 = new float[]{0.0f, 1.0f};
        this.u2 = new Paint();
        this.F2 = -1;
        this.P2 = new Rect();
        this.X4 = new ArrayList();
        this.Y4 = new ArrayList();
        this.Z4 = (byte) 0;
        this.a5 = true;
        this.b5 = true;
        this.f5 = 0;
        this.g5 = 0;
        this.h5 = 0;
        this.i5 = 0L;
        this.q5 = new HashSet();
        this.s5 = new h69(this, (byte) 0);
        this.t5 = new q69(this);
        this.J5 = new i89();
        this.K5 = hwa.n;
        this.Q5 = new Paint();
        this.R5 = new e79(this);
        this.T5 = new k69(this);
        this.U5 = new y95();
        byte b = 8;
        this.e6 = new kf8(this, b);
        this.f6 = new m69(this);
        this.l6 = 1.0f;
        this.m6 = new fo0(0, new s49(this, b), i83.h, 380L, true);
        this.s6 = new h69(this, (byte) 1);
        this.y6 = new i69(this, (byte) 2);
        this.z6 = null;
        this.C6 = new float[2];
        this.G6 = new RectF();
        this.J6 = new SparseIntArray();
        this.L6 = null;
        this.M6 = -1;
        this.S6 = new int[3];
        this.T6 = -1.0f;
        x95 x95Var = new x95();
        this.m7 = x95Var;
        jn0 jn0Var = new jn0(x95Var, x95Var, x95Var);
        this.n7 = jn0Var;
        this.p7 = new Paint();
        this.u7 = new int[7];
        this.U = e0bVar;
        jn0Var.g = new oo9(0, false);
    }

    public static void E3(Activity activity, boolean z) {
        if (activity == null) {
            return;
        }
        ee eeVar = new ee(3, null, activity);
        eeVar.m0 = false;
        eeVar.show();
        Utilities.e.b(new w37((Object) eeVar, z, (Object) activity, (byte) 17));
    }

    public static void H2(View view) {
        if (view instanceof RecyclerView) {
            view.invalidate();
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                H2(viewGroup.getChildAt(i));
            }
        }
    }

    public static void H3(FrameLayout frameLayout, float f) {
        frameLayout.animate().cancel();
        frameLayout.setTranslationY(w7 * f);
        frameLayout.setAlpha(1.0f - f);
        frameLayout.setVisibility(f < 1.0f ? 0 : 4);
    }

    public static void M3(int i, View view) {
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

    public static void N3(g3b g3bVar, boolean z, boolean z2) {
        if (wz8.B(g3bVar)) {
            g3bVar.Y(z, z2);
        } else if (g3bVar != null) {
            g3bVar.setVisibility(z ? 0 : 8);
        }
    }

    public static void S1(View view, Canvas canvas, RectF rectF, ViewGroup viewGroup) {
        if (view == null || view.getVisibility() != 0 || view.getAlpha() <= 0.0f) {
            return;
        }
        RectF rectF2 = v7;
        if (s3d.c(view, viewGroup, rectF2) && RectF.intersects(rectF2, rectF)) {
            um0.b(new uc0(view, (byte) 8), canvas, rectF, view, viewGroup, (int) (view.getAlpha() * 255.0f));
        }
    }

    public static SpannableStringBuilder c2(String str, int i, f6c f6cVar) {
        int u0 = j6c.u0(i, f6cVar);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        w69 w69Var = new w69(9);
        w69Var.w = str;
        if (w69Var.c != null) {
            w69Var.c = null;
            w69Var.a();
        }
        w69Var.f = u0;
        w69Var.n = false;
        spannableStringBuilder.setSpan(w69Var, 0, spannableStringBuilder.length(), 0);
        zm4[] zm4VarArr = (zm4[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), zm4.class);
        if (zm4VarArr != null) {
            for (zm4 zm4Var : zm4VarArr) {
                zm4Var.getClass();
                zm4Var.f = j6c.u0(i, f6cVar);
                zm4Var.r = i;
                zm4Var.s = f6cVar;
                zm4Var.n = true;
            }
        }
        return spannableStringBuilder;
    }

    public static void e3(String str, StringBuilder sb) {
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

    public static ProfileActivity i3(long j) {
        Bundle bundle = new Bundle();
        if (j >= 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        return new ProfileActivity(bundle, null);
    }

    @Override // ez5
    public final boolean A() {
        return false;
    }

    public final float A2(int i) {
        View subtitleTextView;
        t3b t3bVar;
        t12 t12Var = this.p5;
        if (t12Var == null || (t12Var instanceof zw1) || t12Var.r() == null) {
            return 1.0f;
        }
        db2 r = this.p5.r();
        if (i == 0) {
            subtitleTextView = r.getTitleTextView();
            t3bVar = this.f;
        } else {
            subtitleTextView = r.getSubtitleTextView();
            t3bVar = this.r;
        }
        float textSize = t3bVar.getPaint().getTextSize();
        if (!(subtitleTextView instanceof t3b) || textSize <= 0.0f) {
            return 1.0f;
        }
        return ((t3b) subtitleTextView).getPaint().getTextSize() / textSize;
    }

    public final void A3(float f, float f2) {
        float max = Math.max(0.0f, Math.min(1.0f, (this.T1 - v2()) / ((this.a.getMeasuredWidth() - f2) - w2())));
        float O = ((cm.O(8.0f) + (cm.M(42.0f) * ((this.T1 >= ((float) v2()) || max >= 0.33f) ? cm.U1(2.2857144f, 3.2857144f, Math.min(1.0f, max * 3.0f)) : y40.A(f, 72.0f, 24.0f, 42.0f)))) * f) + ((float) Math.floor(this.actionBar.getTranslationY() + (cyb.e(f, 1.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f, this.actionBar.getOccupyStatusBar() ? cm.m : 0) - (cm.p * 21.0f))));
        this.i2 = (cm.M(7.0f) * f) + cm.M(1.3f) + O;
        this.k2 = (((float) Math.floor(cm.p * 11.0f)) * f) + O + cm.M(24.0f);
    }

    public final void A4(boolean z) {
        org.telegram.ui.ActionBar.a aVar;
        if ((this.y0 == null && this.z0 == null) || (aVar = this.actionBar) == null || this.simpleActionBar == null) {
            return;
        }
        float f = aVar.getOccupyStatusBar() ? cm.m : 0.0f;
        int M = cm.M(7.0f);
        float right = this.simpleActionBar.getBackButton().getRight() + M;
        float menuPillLeft = this.simpleActionBar.getMenuPillLeft() - M;
        g69 g69Var = this.y0;
        if (g69Var != null) {
            float x = fr1.x(this.actionBar.getHeight(), f, 2.0f, f);
            boolean z2 = Math.abs(right - g69Var.j0) > 0.1f || Math.abs(menuPillLeft - g69Var.k0) > 0.1f || Math.abs(x - g69Var.l0) > 0.1f;
            g69Var.j0 = right;
            g69Var.k0 = menuPillLeft;
            if (z) {
                g69Var.q0.e(true, menuPillLeft);
            }
            g69Var.l0 = x;
            if (z2) {
                g69Var.invalidate();
            }
        }
        ga9 ga9Var = this.z0;
        if (ga9Var != null) {
            float x2 = fr1.x(this.actionBar.getHeight(), f, 2.0f, f);
            int w2 = w2();
            boolean z3 = Math.abs(right - ga9Var.w) > 0.1f || Math.abs(menuPillLeft - ga9Var.x) > 0.1f || Math.abs(x2 - ga9Var.y) > 0.1f;
            ga9Var.w = right;
            ga9Var.x = menuPillLeft;
            if (z) {
                ga9Var.J.e(true, menuPillLeft);
            }
            ga9Var.y = x2;
            ga9Var.I = w2 + x2;
            if (z3) {
                ga9Var.invalidate();
            }
        }
    }

    public final float B2(float f, int i, View view) {
        float left;
        int paddingLeft;
        t12 t12Var = this.p5;
        if (t12Var != null && !(t12Var instanceof zw1) && this.fragmentView != null && (view.getParent() instanceof View)) {
            db2 r = this.p5.r();
            org.telegram.ui.ActionBar.a actionBar = ((org.telegram.ui.ActionBar.e) this.p5).getActionBar();
            View view2 = null;
            if (i == 0) {
                if (r != null) {
                    view2 = r.getTitleTextView();
                }
            } else if (i == 1) {
                if (r != null) {
                    view2 = r.getSubtitleTextView();
                }
            } else if (actionBar != null) {
                view2 = actionBar.getBackButton();
            }
            if (view2 != null) {
                bp3 bp3Var = this.o5;
                View G = (bp3Var == null || bp3Var.getFragmentView() == null) ? this.p5.G() : this.o5.getFragmentView();
                RectF rectF = this.G6;
                if (s3d.c(view2, G, rectF)) {
                    float f2 = rectF.left;
                    if (s3d.c((View) view.getParent(), this.fragmentView, rectF)) {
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

    public final void B3() {
        u59 u59Var = this.a;
        if (u59Var == null || this.c == null || u59Var.getChildCount() <= 0 || this.O6) {
            return;
        }
        View view = null;
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        int i2 = -1;
        for (int i3 = 0; i3 < this.a.getChildCount(); i3++) {
            int U = RecyclerView.U(this.a.getChildAt(i3));
            View childAt = this.a.getChildAt(i3);
            if (U != -1 && childAt.getTop() < i) {
                i = childAt.getTop();
                i2 = U;
                view = childAt;
            }
        }
        if (view != null) {
            this.M6 = i2;
            int top = view.getTop();
            this.N6 = top;
            if (this.M6 == 0 && !this.s2 && top > v2()) {
                this.N6 = v2();
            }
            this.c.g1(i2, view.getTop() - this.a.getPaddingTop());
        }
    }

    public final void B4() {
        try {
            l69 l69Var = this.X;
            if (l69Var != null && (l69Var.getForeground() instanceof ColorDrawable)) {
                ((ColorDrawable) this.X.getForeground()).setColor(lq2.o(j6c.u0(j6c.X5, this.D0), 100));
            }
            float f = this.q6;
            Drawable drawable = this.H;
            int[] iArr = this.u7;
            if (drawable != null) {
                int T0 = cm.T0(f, 1.0f, j6c.u0(j6c.ii, this.D0), j6c.u0(j6c.xj, this.D0));
                int i = iArr[6];
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                if (T0 != i) {
                    drawable.setColorFilter(new PorterDuffColorFilter(T0, mode));
                }
                iArr[6] = T0;
            }
            Drawable drawable2 = this.q7;
            if (drawable2 != null) {
                int q2 = q2(j6c.P6);
                int i2 = iArr[3];
                PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
                if (q2 != i2) {
                    drawable2.setColorFilter(new PorterDuffColorFilter(q2, mode2));
                }
                iArr[3] = q2;
            }
            Drawable drawable3 = this.r7;
            if (drawable3 != null) {
                int q22 = q2(j6c.p8);
                int i3 = iArr[4];
                PorterDuff.Mode mode3 = PorterDuff.Mode.MULTIPLY;
                if (q22 != i3) {
                    drawable3.setColorFilter(new PorterDuffColorFilter(q22, mode3));
                }
                iArr[4] = q22;
            }
            Drawable drawable4 = this.s7;
            if (drawable4 != null) {
                int u0 = j6c.u0(j6c.z8, this.D0);
                int i4 = iArr[5];
                PorterDuff.Mode mode4 = PorterDuff.Mode.SRC_IN;
                if (u0 != i4) {
                    drawable4.setColorFilter(new PorterDuffColorFilter(u0, mode4));
                }
                iArr[5] = u0;
            }
            mq2 mq2Var = this.t7;
            if (mq2Var != null) {
                mq2Var.y = j6c.u0(j6c.fk, this.D0);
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
            pj4.g(e, true);
        }
    }

    public final float C2() {
        if (this.W == null) {
            return 0.0f;
        }
        return this.W.getVisibilityFactor() * cm.M(22.0f);
    }

    public final void C3(boolean z) {
        int i = this.Q4;
        if (i >= 0) {
            if (!z) {
                this.c.g1(i, -this.a.getPaddingTop());
                return;
            }
            wg6 wg6Var = new wg6(getParentActivity(), 2, 0.6f);
            wg6Var.a = this.Q4;
            wg6Var.p = -this.a.getPaddingTop();
            this.c.v0(wg6Var);
        }
    }

    public final void C4() {
        TLRPC.UserFull userFull;
        if (this.b1 == null) {
            return;
        }
        cm.W3(this.b1, this.H2 == null && (((userFull = this.z2) != null && userFull.ttl_period > 0) || (this.y2 != null && dg2.y(13, this.I2) && this.y2.ttl_period > 0)), 0.8f, true, this.u5);
    }

    public final int D2() {
        if (this.t1) {
            return 0;
        }
        if (this.i1 == 0 || !dg2.c0(getMessagesController().M0(Long.valueOf(this.i1)))) {
            return cm.M(50.0f);
        }
        return cm.M(f3() ? 24.0f : 38.0f);
    }

    public final ValueAnimator D3(final boolean z) {
        if (z) {
            cm.Y2(getParentActivity(), this.classGuid);
            cm.j3(getParentActivity(), this.classGuid);
        }
        ValueAnimator valueAnimator = this.Z1;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.Z1.cancel();
        }
        ga9 ga9Var = this.z0;
        if (ga9Var != null) {
            ga9Var.setActive(!z);
        }
        byte b = 0;
        final ValueAnimator ofFloat = ValueAnimator.ofFloat(this.Y1, z ? 0.0f : 1.0f);
        final float f = this.T1;
        this.b.setTranslationY(f);
        this.b.setVisibility(0);
        this.X0.setVisibility(0);
        this.a.setVisibility(0);
        g3(true);
        this.b0.setVisibility(0);
        this.f.setVisibility(0);
        this.r.setVisibility(0);
        this.actionBar.E(this.Y1 > 0.5f);
        int i = this.Y1 > 0.5f ? 0 : 8;
        g3b g3bVar = this.W0;
        if (g3bVar != null) {
            g3bVar.setVisibility(i);
        }
        this.X0.setVisibility(i);
        this.X0.getSearchContainer().setVisibility(this.Y1 <= 0.5f ? 0 : 8);
        this.b.setEmptyView(this.S);
        this.b0.setClickable(false);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: q59
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                RectF rectF = ProfileActivity.v7;
                ProfileActivity.this.a3(ofFloat, f, z);
            }
        });
        ofFloat.addListener(new u69(this, z, b));
        if (!z) {
            this.b5 = true;
            B3();
            cm.X2(getParentActivity(), this.classGuid);
            this.S.setPreventMoving(true);
        }
        ofFloat.setDuration(220L);
        ofFloat.setInterpolator(i83.f);
        this.Z1 = ofFloat;
        return ofFloat;
    }

    public final void D4(boolean z) {
        boolean z2;
        TLRPC.ChatFull chatFull;
        float Q1 = Q1();
        this.x6 = Q1 > 0.2f && !this.a2 && (this.u0 == null || this.S2 == -1);
        W1();
        ei9 ei9Var = this.s;
        if (ei9Var == null || ei9Var.getVisibility() == 8) {
            z2 = false;
        } else {
            this.s.setTranslationY((((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? cm.m : 0)) + this.T1) + this.X1) - cm.M(29.5f));
            z2 = Q1 > 0.2f && !this.a2 && !this.v1 && (this.u0 == null || this.S2 == -1);
            if (z2 && this.i1 != 0) {
                z2 = (!dg2.T(this.I2) || this.I2.megagroup || (chatFull = this.y2) == null || chatFull.linked_chat_id == 0 || (this.H3 == -1 && this.I3 == -1)) ? false : true;
            }
            if (!this.J1) {
                if (z2 != (this.s.getTag() == null)) {
                    ei9 ei9Var2 = this.s;
                    if (z2) {
                        ei9Var2.setTag(null);
                    } else {
                        ei9Var2.setTag(0);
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
                            this.w.playTogether(ObjectAnimator.ofFloat(this.s, (Property<ei9, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.s, (Property<ei9, Float>) View.SCALE_Y, 1.0f), ObjectAnimator.ofFloat(this.s, (Property<ei9, Float>) View.ALPHA, 1.0f));
                        } else {
                            animatorSet2.setInterpolator(new AccelerateInterpolator());
                            this.w.playTogether(ObjectAnimator.ofFloat(this.s, (Property<ei9, Float>) View.SCALE_X, 0.2f), ObjectAnimator.ofFloat(this.s, (Property<ei9, Float>) View.SCALE_Y, 0.2f), ObjectAnimator.ofFloat(this.s, (Property<ei9, Float>) View.ALPHA, 0.0f));
                        }
                        this.w.setDuration(150L);
                        this.w.addListener(new i69(this, b));
                        this.w.start();
                    } else {
                        this.s.setScaleX(z2 ? 1.0f : 0.2f);
                        this.s.setScaleY(z2 ? 1.0f : 0.2f);
                        this.s.setAlpha(z2 ? 1.0f : 0.0f);
                    }
                }
            }
        }
        g69 g69Var = this.y0;
        if (g69Var != null) {
            float measuredWidth = this.c0.getMeasuredWidth() - cm.M(40.0f);
            int i = this.actionBar.getOccupyStatusBar() ? cm.m : 0;
            g69Var.m0 = measuredWidth;
            g69Var.o0 = z2;
            g69Var.n0 = (org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + i;
            g69Var.invalidate();
        }
        ga9 ga9Var = this.z0;
        if (ga9Var != null) {
            ga9Var.setExpandCoords(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? cm.m : 0) + this.T1 + this.X1);
        }
    }

    @Override // hv6
    public final ca5 E() {
        return getBaseSimpleGlass().f();
    }

    public final c83 E2() {
        c83 c83Var = this.M;
        if (c83Var != null) {
            return c83Var;
        }
        this.y = j6c.O1.getConstantState().newDrawable().mutate();
        this.L = j6c.P1.getConstantState().newDrawable().mutate();
        uo7 uo7Var = this.I6;
        if (uo7Var != null) {
            boolean o = uo7Var.o(j6c.I.o());
            uo7 uo7Var2 = this.I6;
            int a = j6c.a(0.1f, j6c.I.o() ? -0.1f : -0.08f, o ? uo7Var2.k() : uo7Var2.i());
            Drawable drawable = this.y;
            int T0 = cm.T0(this.q6, 1.0f, a, j6c.u0(j6c.xj, this.D0));
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            drawable.setColorFilter(T0, mode);
            this.L.setColorFilter(cm.T0(this.q6, 1.0f, -1, j6c.u0(j6c.X5, this.D0)), mode);
        }
        c83 c83Var2 = new c83(new pq2(this.y, this.L), getParentActivity().getDrawable(R.drawable.verified_profile));
        this.M = c83Var2;
        return c83Var2;
    }

    public final void E4() {
        mxa mxaVar;
        hya hyaVar;
        mi6 mi6Var;
        int u0;
        this.J6.clear();
        h89 h89Var = this.g1;
        if (h89Var != null) {
            h89Var.a(this.I6, true);
        }
        f69 f69Var = this.r;
        if (f69Var != null) {
            this.r.setTextColor(lq2.f(this.o2, N1(f69Var.getTag() instanceof Integer ? j6c.u0(((Integer) this.r.getTag()).intValue(), this.D0) : j6c.u0(j6c.v8, this.D0), Boolean.valueOf(this.N0[0])), -1275068417));
        }
        f89 f89Var = this.b7;
        if (f89Var != null) {
            f89Var.a(lq2.f(this.o2, j6c.p1(0.5f, j6c.a(0.18f, -0.1f, this.f1)), 603979775));
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.J(lq2.f(this.q6, this.I6 != null ? -1 : j6c.u0(j6c.p8, this.D0), j6c.u0(j6c.s8, this.D0)), false);
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            uo7 uo7Var = this.I6;
            aVar2.I(lq2.f(this.q6, uo7Var != null ? 1090519039 : uo7Var != null ? 553648127 : j6c.u0(j6c.Z7, this.D0), j6c.u0(j6c.t8, this.D0)), false);
        }
        if (this.y != null) {
            uo7 uo7Var2 = this.I6;
            if (uo7Var2 != null) {
                int g = uo7Var2.g();
                boolean o = this.I6.o(j6c.I.o());
                uo7 uo7Var3 = this.I6;
                u0 = j6c.a(0.1f, j6c.I.o() ? -0.1f : -0.08f, lq2.f(0.4f, g, o ? uo7Var3.k() : uo7Var3.i()));
            } else {
                u0 = j6c.u0(j6c.ii, this.D0);
            }
            this.y.setColorFilter(cm.T0(this.q6, 1.0f, u0, j6c.u0(j6c.xj, this.D0)), PorterDuff.Mode.MULTIPLY);
        }
        if (this.L != null) {
            this.L.setColorFilter(cm.T0(this.q6, 1.0f, this.I6 != null ? -1 : j6c.u0(j6c.ji, this.D0), j6c.u0(j6c.X5, this.D0)), PorterDuff.Mode.MULTIPLY);
        }
        mu1 mu1Var = this.f;
        if (mu1Var != null) {
            mu1Var.setTextColor(lq2.f(this.o2, lq2.f(this.q6, this.I6 != null ? -1 : j6c.u0(j6c.ei, this.D0), j6c.u0(j6c.xj, this.D0)), -1));
        }
        u80 u80Var = this.d1;
        if (u80Var != null && (mi6Var = (mi6) u80Var.e) != null) {
            mi6Var.invalidate();
        }
        Drawable drawable = this.x;
        if (drawable != null) {
            drawable.setColorFilter(this.I6 == null ? lq2.f(this.W1, j6c.u0(j6c.ad, this.D0), -1) : -1, PorterDuff.Mode.MULTIPLY);
        }
        ta9 ta9Var = this.f0;
        if (ta9Var != null) {
            ta9Var.setColor(this.I6);
        }
        cm.e0(this.a, new x49(this, (byte) 2));
        s59 s59Var = this.R;
        if (s59Var != null && (hyaVar = s59Var.z0) != null) {
            hyaVar.updateColors();
        }
        s59 s59Var2 = this.R;
        if (s59Var2 != null && (mxaVar = s59Var2.O) != null) {
            mxaVar.p();
        }
        F4();
        e4();
        g69 g69Var = this.y0;
        if (g69Var != null) {
            g69Var.f(true, true);
        }
        ga9 ga9Var = this.z0;
        if (ga9Var != null) {
            ga9Var.c();
        }
    }

    public final boolean F2() {
        TLRPC.UserFull userFull;
        TL_bots.BotInfo botInfo;
        int i = 0;
        if (!this.v2 || (userFull = this.z2) == null || (botInfo = userFull.bot_info) == null) {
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

    public final void F3() {
        r49 r49Var = this.d0;
        if (r49Var != null) {
            if (this.v1) {
                r49Var.I = (byte) 6;
                return;
            }
            if (this.t1) {
                r49Var.I = (byte) 5;
                return;
            }
            if (this.v2) {
                r49Var.I = (byte) 2;
                return;
            }
            if (this.h1 != 0) {
                r49Var.I = (byte) 0;
                return;
            }
            if (this.i1 != 0) {
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.i1));
                if (!dg2.T(M0)) {
                    this.d0.I = (byte) 3;
                    return;
                }
                boolean n0 = dg2.n0(M0);
                r49 r49Var2 = this.d0;
                if (n0) {
                    r49Var2.I = (byte) 3;
                } else if (dg2.c0(M0)) {
                    r49Var2.I = (byte) 4;
                } else {
                    r49Var2.I = (byte) 1;
                }
            }
        }
    }

    public final void F4() {
        if (this.s != null) {
            try {
                int u0 = j6c.u0(j6c.gi, this.D0);
                int u02 = j6c.u0(j6c.hi, this.D0);
                int u03 = j6c.u0(j6c.fi, this.D0);
                if (this.I6 != null && j6c.c1(u0)) {
                    u0 = j6c.a(0.05f, -0.04f, this.I6.c(false));
                    uo7 uo7Var = this.I6;
                    if (uo7Var != null) {
                        int d = uo7Var.d(j6c.I.o());
                        u02 = j6c.z(j6c.I.o(), j6c.u0(j6c.p6, this.D0), d, u02, d);
                    }
                    u03 = -1;
                }
                ei9 ei9Var = this.R6;
                ei9 ei9Var2 = this.s;
                int[] iArr = this.S6;
                if (ei9Var == ei9Var2 && iArr[0] == u0 && iArr[1] == u02 && iArr[2] == u03) {
                    return;
                }
                this.R6 = ei9Var2;
                iArr[0] = u0;
                iArr[1] = u02;
                iArr[2] = u03;
                Drawable mutate = this.fragmentView.getContext().getResources().getDrawable(R.drawable.floating_shadow_profile).mutate();
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                mutate.setColorFilter(new PorterDuffColorFilter(-16777216, mode));
                pq2 pq2Var = new pq2(mutate, j6c.f0(cm.M(56.0f), u0, u02), 0, 0);
                int M = cm.M(56.0f);
                int M2 = cm.M(56.0f);
                pq2Var.e = M;
                pq2Var.f = M2;
                this.s.setBackground(pq2Var);
                this.s.setColorFilter(new PorterDuffColorFilter(u03, mode));
            } catch (Exception unused) {
            }
        }
    }

    public final void G2() {
        Point point = new Point();
        getParentActivity().getWindowManager().getDefaultDisplay().getSize(point);
        this.r2 = point.x > point.y;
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
    public final void G3(float f) {
        int u0;
        boolean z;
        f89 f89Var;
        int i;
        int f2;
        ga9 ga9Var;
        h89 h89Var;
        if (this.actionBar != null) {
            this.glassEngine.g();
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? cm.m : 0);
            this.p2 = f;
            float V1 = cm.V1(f, this.q2);
            this.o2 = V1;
            V1();
            this.b0.setScaleX(this.f2);
            this.b0.setScaleY(this.f2);
            this.b0.setTranslationY(cm.U1((float) Math.ceil(this.e2), 0.0f, V1));
            this.i0.setRoundRadiusForExpand((int) cm.U1(D2(), 0.0f, V1));
            d69 d69Var = this.i0;
            float f3 = this.f2;
            boolean z2 = this.t2;
            d69Var.L = V1;
            d69Var.M = f3;
            d69Var.K = z2;
            g69 g69Var = this.y0;
            if (g69Var != null) {
                g69Var.setExpandProgress(V1);
            }
            ga9 ga9Var2 = this.z0;
            if (ga9Var2 != null) {
                ga9Var2.setExpandProgress(V1);
            }
            bdb bdbVar = this.W;
            if (bdbVar != null) {
                bdbVar.setParentExpanded(V1);
            }
            r49 r49Var = this.d0;
            if (r49Var != null) {
                r49Var.setParentExpanded(V1);
            }
            I3(V1);
            ta9 ta9Var = this.f0;
            if (ta9Var != null) {
                ta9Var.setParentExpanded(V1);
            }
            g3b g3bVar = this.X0;
            if (g3bVar != null) {
                float f4 = 1.0f - V1;
                g3bVar.setAlpha(f4);
                this.X0.setScaleY(f4);
                this.X0.setVisibility(0);
                g3b g3bVar2 = this.X0;
                g3bVar2.setClickable(g3bVar2.getAlpha() > 0.5f);
            }
            float Q1 = Q1();
            if (Q1 >= 1.0f) {
                this.i0.setAlpha(1.0f);
            }
            if (!this.t2) {
                A3(Q1, currentActionBarHeight);
            } else if (this.T1 >= w2() && this.l2 < 0.33f) {
                z3();
            }
            oaa oaaVar = this.O;
            if (oaaVar != null) {
                oaaVar.b(lq2.f(V1, j6c.u0(j6c.b8, this.D0), -1275068417));
            }
            Drawable drawable = this.x;
            if (drawable != null) {
                drawable.setColorFilter(this.I6 != null ? -1 : lq2.f(V1, j6c.u0(j6c.ad, this.D0), -1), PorterDuff.Mode.MULTIPLY);
            }
            c83 c83Var = this.M;
            if (c83Var != null) {
                c83Var.a(V1);
            }
            c83 c83Var2 = this.N;
            if (c83Var2 != null) {
                c83Var2.a(V1);
            }
            f4(V1);
            float f5 = this.h2;
            float f6 = this.j2;
            float O = cm.O(8.0f);
            float O2 = cm.O(this.t2 ? 8.0f : -24.0f);
            float O3 = cm.O(18.0f) - ((FrameLayout.LayoutParams) this.f.getLayoutParams()).leftMargin;
            float f7 = currentActionBarHeight;
            float l2 = (((this.T1 + f7) - l2()) - cm.O(30.0f)) - this.f.getBottom();
            float x = fr1.x(O3, f5, 2.0f, O + f5);
            float f8 = this.i2;
            float f9 = 1.0f - V1;
            float f10 = f9 * f9;
            float f11 = f9 * 2.0f * V1;
            float f12 = (x * f11) + (f5 * f10);
            float f13 = V1 * V1;
            float f14 = (O3 * f13) + f12;
            float x2 = (l2 * f13) + (fr1.x(l2, f8, 2.0f, O2 + f8) * f11) + (f8 * f10);
            float O4 = cm.O(16.0f) - ((FrameLayout.LayoutParams) this.r.getLayoutParams()).leftMargin;
            float l22 = (((this.T1 + f7) - l2()) - cm.O(10.0f)) - this.r.getBottom();
            float x3 = fr1.x(O4, f6, 2.0f, O + f6);
            float f15 = this.k2;
            float f16 = (O4 * f13) + (x3 * f11) + (f6 * f10);
            float x4 = (f13 * l22) + (f11 * fr1.x(l22, f15, 2.0f, O2 + f15)) + (f10 * f15);
            float floor = ((float) Math.floor(this.actionBar.getTranslationY() + (((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + (this.actionBar.getOccupyStatusBar() ? cm.m : 0)) - (cm.p * 21.0f)))) + cm.M(1.3f);
            float O5 = cm.O(22.7f) + floor;
            this.f.setTranslationX(f14);
            this.f.setTranslationY(Math.max(floor, x2));
            this.r.setTranslationX(x2(f16, Math.min(1.0f, Q1) * this.Y6));
            this.r.setTranslationY(y2(Math.max(O5, x4)));
            Z3();
            s4();
            Object tag = this.r.getTag();
            if (tag instanceof Integer) {
                Integer num = (Integer) tag;
                u0 = j6c.u0(num.intValue(), this.D0);
                if (num.intValue() == j6c.ki) {
                    z = true;
                    this.r.setTextColor(lq2.f(V1, N1(u0, Boolean.valueOf(z)), -1275068417));
                    if (this.T1 > w2()) {
                        this.f.setPivotY(cm.X1(V1, 0, r4.getMeasuredHeight()));
                        float f17 = (0.12f * Q1) + 1.0f;
                        this.f.setScaleX(cm.U1(f17, 1.38f, V1));
                        this.f.setScaleY(cm.U1(f17, 1.38f, V1));
                    }
                    h3(0, Math.min(1.0f, Q1), true);
                    f89Var = this.b7;
                    if (f89Var != null) {
                        f89Var.a(lq2.f(this.o2, j6c.p1(0.5f, j6c.a(0.18f, -0.1f, this.f1)), 603979775));
                    }
                    mu1 mu1Var = this.f;
                    if (this.I6 == null) {
                        f2 = -1;
                        i = -1;
                    } else {
                        i = -1;
                        f2 = lq2.f(this.o2, j6c.u0(j6c.ei, this.D0), -1);
                    }
                    mu1Var.setTextColor(f2);
                    this.actionBar.J(this.I6 == null ? i : lq2.f(V1, j6c.u0(j6c.p8, this.D0), i), false);
                    this.actionBar.setMenuOffsetSuppressed(true);
                    this.i0.setForegroundAlpha(V1);
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b0.getLayoutParams();
                    layoutParams.width = (int) cm.U1(cm.O(100.0f), this.a.getMeasuredWidth() / this.f2, V1);
                    layoutParams.height = (int) cm.U1(cm.O(100.0f), (this.T1 + f7) / this.f2, V1);
                    k2();
                    this.b0.requestLayout();
                    ga9Var = this.z0;
                    if (ga9Var != null) {
                        ga9Var.setExpandProgress(V1);
                    }
                    c4();
                    h89Var = this.g1;
                    if (h89Var == null && h89Var.O) {
                        h89Var.invalidate();
                        return;
                    }
                }
            } else {
                u0 = j6c.u0(j6c.v8, this.D0);
            }
            z = false;
            this.r.setTextColor(lq2.f(V1, N1(u0, Boolean.valueOf(z)), -1275068417));
            if (this.T1 > w2()) {
            }
            h3(0, Math.min(1.0f, Q1), true);
            f89Var = this.b7;
            if (f89Var != null) {
            }
            mu1 mu1Var2 = this.f;
            if (this.I6 == null) {
            }
            mu1Var2.setTextColor(f2);
            this.actionBar.J(this.I6 == null ? i : lq2.f(V1, j6c.u0(j6c.p8, this.D0), i), false);
            this.actionBar.setMenuOffsetSuppressed(true);
            this.i0.setForegroundAlpha(V1);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.b0.getLayoutParams();
            layoutParams2.width = (int) cm.U1(cm.O(100.0f), this.a.getMeasuredWidth() / this.f2, V1);
            layoutParams2.height = (int) cm.U1(cm.O(100.0f), (this.T1 + f7) / this.f2, V1);
            k2();
            this.b0.requestLayout();
            ga9Var = this.z0;
            if (ga9Var != null) {
            }
            c4();
            h89Var = this.g1;
            if (h89Var == null) {
            }
        }
    }

    @Override // vo3
    public final boolean I() {
        return false;
    }

    public final boolean I2() {
        if (this.I2 != null) {
            return getMessagesController().m2(this.I2);
        }
        ep7 messagesController = getMessagesController();
        TLRPC.UserFull userFull = this.z2;
        messagesController.getClass();
        return ep7.Q2(userFull);
    }

    public final void I3(float f) {
        this.j6 = f;
        q89 q89Var = this.i6;
        if (q89Var != null) {
            q89Var.c(f);
        }
        o4();
    }

    public final boolean J2(db2 db2Var) {
        t12 t12Var = this.p5;
        if (((t12Var instanceof zw1) && !((zw1) t12Var).A4) || !(db2Var.getSubtitleTextView() instanceof t3b)) {
            return false;
        }
        return !TextUtils.equals(((t3b) db2Var.getSubtitleTextView()).getText() != null ? r3.toString() : null, this.r.getText() != null ? this.r.getText().toString() : null);
    }

    public final void J3(TLRPC.ChatFull chatFull) {
        TLRPC.ChatFull chatFull2;
        TLRPC.ChatFull chatFull3;
        this.y2 = chatFull;
        if (chatFull != null) {
            long j = chatFull.migrated_from_chat_id;
            if (j != 0 && this.p1 == 0) {
                this.p1 = -j;
                getMediaDataController().g0(this.p1, this.classGuid, this.j1);
            }
        }
        s59 s59Var = this.R;
        if (s59Var != null) {
            s59Var.setChatInfo(this.y2);
        }
        e69 e69Var = this.r0;
        if (e69Var != null && !this.t1) {
            e69Var.setChatInfo(this.y2);
        }
        g69 g69Var = this.y0;
        if (g69Var != null && (chatFull3 = this.y2) != null) {
            g69Var.setStories(chatFull3.stories);
        }
        ga9 ga9Var = this.z0;
        if (ga9Var != null) {
            ga9Var.c();
        }
        d69 d69Var = this.i0;
        if (d69Var != null) {
            d69Var.setHasStories(f3());
        }
        i2();
        if (this.i1 != 0) {
            boolean z = g31.a;
            boolean z2 = (getMessagesController().O3() || (chatFull2 = this.y2) == null || !chatFull2.stargifts_available) ? false : true;
            this.W0.Q(38, z2);
            r49 r49Var = this.d0;
            if (r49Var != null) {
                r49Var.o(3, z2);
            }
        }
    }

    public final boolean K2() {
        return (this.u0 == null || this.v1) ? false : true;
    }

    public final void K3(TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible) {
        TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2;
        if (this.c0 == null || (tL_emojiStatusCollectible2 = this.g7) == tL_emojiStatusCollectible) {
            return;
        }
        if (tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible == null || tL_emojiStatusCollectible2.collectible_id != tL_emojiStatusCollectible.collectible_id) {
            this.g7 = tL_emojiStatusCollectible;
            pr5 pr5Var = this.d7;
            byte b = 1;
            if (pr5Var != null) {
                pr5Var.f(true);
            }
            if (tL_emojiStatusCollectible == null || TextUtils.isEmpty(tL_emojiStatusCollectible.slug)) {
                return;
            }
            this.f7 = null;
            this.d7 = new pr5(getParentActivity(), 3);
            this.e7 = j6c.s(tL_emojiStatusCollectible.center_color | (-16777216), j6c.p1(0.5f, tL_emojiStatusCollectible.pattern_color | (-16777216)));
            this.d7.setPadding(cm.M(4.0f), 0, cm.M(4.0f), cm.M(2.0f));
            this.d7.k(j6c.p1(0.5f, tL_emojiStatusCollectible.text_color | (-16777216)));
            this.c0.addView(this.d7, zdf.c(24.0f, -1));
            this.d7.w(9.33f);
            pr5 pr5Var2 = this.d7;
            Typeface o = cm.o();
            pr5Var2.L.x(o);
            pr5Var2.N.setTypeface(o);
            this.d7.v(tL_emojiStatusCollectible.title);
            pr5 pr5Var3 = this.d7;
            pr5Var3.d = -1L;
            pr5Var3.o(5.66f, 2.66f, 5.66f, 2.66f);
            pr5 pr5Var4 = this.d7;
            pr5Var4.getClass();
            pr5Var4.H = cm.O(4.0f);
            pr5Var4.I = cm.O(2.66f);
            this.d7.t();
            this.d7.s(16.0f);
            this.d7.x();
            this.d7.setOnClickListener(new i59(this, tL_emojiStatusCollectible.slug, b));
            if (this.T1 < cm.M(82.0f)) {
                this.f7 = Boolean.FALSE;
                this.d7.setAlpha(0.0f);
            }
            c4();
            pr5 pr5Var5 = this.d7;
            Objects.requireNonNull(pr5Var5);
            cm.g3(new ph(pr5Var5, (byte) 7), 6000L);
        }
    }

    public final void L1() {
        u59 u59Var = this.a;
        if (u59Var != null) {
            m7c.c0(u59Var, true);
            s59 s59Var = this.R;
            byte b = 12;
            if (s59Var != null && s59Var.getParent() != this.a) {
                m7c.c0(this.R, true);
                cm.d0(this.R, new ao0(b));
            }
            cm.e0(this.a, new ao0(b));
            this.a.invalidate();
            mu1 mu1Var = this.f;
            if (mu1Var != null) {
                mu1Var.setTextColor(this.a6);
            }
            f69 f69Var = this.r;
            if (f69Var != null) {
                f69Var.setTextColor(this.b6);
            }
            e4();
            o4();
            B4();
            s59 s59Var2 = this.R;
            if (s59Var2 != null) {
                hya hyaVar = s59Var2.z0;
                if (hyaVar != null) {
                    hyaVar.updateColors();
                }
                eya eyaVar = s59Var2.I0;
                if (eyaVar != null) {
                    eyaVar.updateColors();
                }
                ep3 ep3Var = s59Var2.G0;
                if (ep3Var != null) {
                    ep3Var.invalidate();
                }
            }
            if (this.S5 != isLightStatusBar()) {
                this.S5 = !this.S5;
                v18.e().k(v18.w4, Boolean.TRUE);
            }
        }
    }

    public final void L2() {
        boolean z;
        TLRPC.Document document;
        if (this.e0 == null) {
            if (MediaController.x().U0 != null && MediaController.x().U0.a == this.currentAccount && MediaController.x().U0.b == a()) {
                this.e0 = MediaController.x().U0;
            } else {
                zo7 zo7Var = new zo7(this.currentAccount, a());
                this.e0 = zo7Var;
                TLRPC.UserFull userFull = this.z2;
                if (userFull != null && (document = userFull.saved_music) != null) {
                    ArrayList arrayList = zo7Var.c;
                    arrayList.clear();
                    zo7Var.b();
                    arrayList.add(0, zo7Var.d(document));
                }
            }
        }
        if (this.e0.c.isEmpty()) {
            return;
        }
        if (MediaController.x().U0 == this.e0 && MediaController.x().H((ug7) this.e0.c.get(0))) {
            z = true;
        } else {
            MediaController.x().j();
            z = false;
        }
        MediaController.x().U0 = this.e0;
        MediaController.x().V0.clear();
        MediaController.x().V0.addAll(this.e0.c);
        if (!z) {
            MediaController.x().Q((ug7) this.e0.c.get(0));
        }
        showDialog(new z30(getParentActivity(), this.D0));
    }

    public final void L3(boolean z) {
        Drawable s = this.i0.getImageReceiver().s();
        String str = null;
        if (s instanceof rwc) {
            this.i0.w(null, null, s);
            return;
        }
        if (s instanceof gn) {
            gn gnVar = (gn) s;
            this.i0.w(null, null, gnVar);
            if (z) {
                gnVar.f(this.i0);
                return;
            }
            return;
        }
        qy5 D = this.r0.D(0);
        if (D != null && D.p == 2) {
            str = "avatar";
        }
        this.i0.w(D, str, s);
    }

    @Override // ez5
    public final void M(float f) {
        bn5 bn5Var = this.k0;
        if (bn5Var == null) {
            return;
        }
        bn5Var.setProgress(f);
        this.r0.O(this.O2, f);
    }

    public final void M1() {
        org.telegram.ui.ActionBar.a aVar;
        if (this.R == null || (aVar = this.actionBar) == null) {
            return;
        }
        int i = aVar.getOccupyStatusBar() ? cm.m : 0;
        int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i;
        int[] iArr = m0b.h2;
        int y = ny6.y(6.666f, zh0.h(currentActionBarHeight - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()), currentActionBarHeight);
        this.u6 = zh0.g(i) + currentActionBarHeight + y;
        boolean z = this.K5;
        if (z) {
            this.R.setPagesBackground(new br4((Object) this, (byte) 29));
        }
        this.R.n1(y, this.u6, zh0.g(this.l7), this.l7 + this.j7);
        if (!z) {
            currentActionBarHeight += cm.M(44.0f);
        }
        this.v6 = currentActionBarHeight;
        m4();
        U1();
    }

    public final void M2(float f, float f2, int i) {
        byte b = 0;
        switch (i) {
            case 0:
                boolean z = this.t1;
                if (!z) {
                    if (this.h1 == 0) {
                        if (this.i1 != 0) {
                            if (!dg2.c0(getMessagesController().M0(Long.valueOf(this.i1)))) {
                                if (!j2()) {
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", this.i1);
                                    if (getMessagesController().C(bundle, this, null, null)) {
                                        presentFragment(new zw1(bundle), false);
                                        break;
                                    }
                                }
                            } else {
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", this.i1);
                                if (getMessagesController().C(bundle2, this, null, null)) {
                                    presentFragment(new zw1(bundle2), false);
                                    break;
                                }
                            }
                        }
                    } else {
                        t3();
                        break;
                    }
                } else if (z) {
                    j2();
                    break;
                }
                break;
            case 1:
                n3(this.d0, f, f2, true);
                break;
            case 2:
                u3();
                break;
            case 3:
                l3();
                break;
            case 4:
                o3();
                break;
            case 5:
            case 10:
            case 11:
                k3(false);
                break;
            case 6:
                k3(true);
                break;
            case 7:
                m3(true);
                break;
            case 8:
                or9.A0(a(), this);
                break;
            case 9:
                d3(false);
                break;
            case 12:
                getMessagesController().d4.edit().putBoolean("story_keep", true).apply();
                ee eeVar = new ee(3, this.D0, getParentActivity());
                eeVar.r(200L);
                ep7.s1(this.currentAccount).O1().j(a(), new cd5(this, eeVar, (byte) 24), true, this.D0);
                break;
            case 13:
                j3(true);
                break;
            case 14:
                q3();
                break;
            case 15:
                TLRPC.User f3 = getUserConfig().f();
                if (f3 != null) {
                    y56 K = y56.K(this, this.d0);
                    K.w = false;
                    K.i = (byte) 3;
                    K.b(R.drawable.msg_qrcode, on6.M0(2131746106, null), new wh6(this, (byte) 26), false);
                    K.b(R.drawable.msg_copy, on6.M0(2131746284, null), new o59(f3, b), false);
                    K.b(R.drawable.msg_edit, on6.M0(2131746226, null), new wh6(this, (byte) 27), false);
                    K.o0 = true;
                    K.d0(f - cm.M(8.0f), this.d0.getMeasuredHeight() - cm.M(16.0f));
                    K.c0();
                    break;
                }
                break;
            case 16:
                presentFragment(new UserInfoActivity());
                break;
            case 17:
                presentFragment(new ata(null));
                break;
        }
    }

    @Override // aza
    public final void N() {
        C3(false);
    }

    public final int N1(int i, Boolean bool) {
        if (this.I6 == null) {
            return i;
        }
        int u0 = j6c.u0(j6c.m8, this.D0);
        int f = lq2.f(0.5f, this.I6.m(j6c.I.o()), this.I6.n(j6c.I.o()));
        if (j6c.c1(u0)) {
            return j6c.z(j6c.I.o(), u0, f, i, (bool == null || bool.booleanValue()) ? f : j6c.p1(0.7f, f));
        }
        return (bool == null || bool.booleanValue()) ? f : j6c.a(-0.2f, 0.2f, j6c.p1(0.7f, f));
    }

    public final /* synthetic */ void N2(Context context, long j, TL_payments.connectedBotStarRef connectedbotstarref) {
        int i = this.currentAccount;
        if (connectedbotstarref == null) {
            ti1.R0(context, i, this.z2.starref_program, getUserConfig().e(), this.D0, false);
        } else {
            ti1.S0(context, i, connectedbotstarref, j, this.D0);
        }
    }

    public final void O1() {
        int f;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar == null || this.f == null || this.g1 == null || this.W0 == null || this.T0 == null || this.U0 == null || this.V0 == null || this.s0 == null) {
            return;
        }
        float f2 = this.q6;
        h69 h69Var = this.s6;
        h69Var.getClass();
        h69Var.b(aVar, f2);
        if (this.q6 > 0.0f || this.o2 <= 0.0f) {
            return;
        }
        mu1 mu1Var = this.f;
        int i = -1;
        if (this.I6 != null) {
            f = -1;
        } else {
            f = lq2.f(this.o2, j6c.u0(j6c.ei, this.D0), -1);
        }
        mu1Var.setTextColor(f);
        org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
        if (this.I6 == null) {
            i = lq2.f(this.o2, j6c.u0(j6c.p8, this.D0), -1);
        }
        aVar2.J(i, false);
    }

    public final void O2(Boolean bool) {
        long j = this.h1;
        if (j == 0) {
            long j2 = this.i1;
            j = j2 != 0 ? -j2 : this.l1;
        }
        long j3 = j;
        boolean booleanValue = bool.booleanValue();
        int i = this.currentAccount;
        if (booleanValue) {
            ep7.s1(i).U(this.i5, j3);
        } else {
            ep7.s1(i).f0(this.i5, this.h5, j3);
        }
        this.h5 = 0;
        r4(false, false);
        d41 d41Var = new d41(getParentActivity(), this.D0);
        d41Var.h(R.raw.chats_infotip, new String[0]);
        d41Var.b.setText(on6.M0(2131746010, null));
        d51.b0(this).b(d41Var, 1500).j();
    }

    public final void O3(k79 k79Var) {
        if (this.r5 == k79Var) {
            return;
        }
        this.r5 = k79Var;
        cm.e0(this.a, new x49(this, (byte) 0));
    }

    public final void P1() {
        if (this.z6 != null) {
            ValueAnimator valueAnimator = this.n2;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.n2.cancel();
            }
            float l = Utilities.l(this.T1 / this.I1);
            if (l > 0.0f) {
                float f = (l - 0.5f) / 0.5f;
                float translationY = this.actionBar.getTranslationY() + (((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + (this.actionBar.getOccupyStatusBar() ? cm.m : 0)) - cm.M(21.0f));
                this.f2 = cm.U1(0.42f, this.z6[0], l);
                this.d2 = cm.U1(this.F6, this.z6[1], l);
                this.e2 = cm.U1(translationY, this.z6[2], l);
                this.g2 = cm.U1(this.z6[11], 0.0f, l);
                this.b0.setScaleX(this.f2);
                this.b0.setScaleY(this.f2);
                this.b0.setTranslationX(this.d2);
                this.b0.setTranslationY(this.e2);
                bdb bdbVar = this.W;
                if (bdbVar != null) {
                    bdbVar.setAlpha(l);
                }
                this.i0.setAlpha(1.0f);
                this.b0.setAlpha(1.0f);
                g69 g69Var = this.y0;
                if (g69Var != null) {
                    g69Var.invalidate();
                }
                ga9 ga9Var = this.z0;
                if (ga9Var != null) {
                    ga9Var.h = cm.U1(0.0f, this.z6[4], f);
                    this.z0.n = cm.U1(0.0f, this.z6[5], l);
                    ga9 ga9Var2 = this.z0;
                    ga9Var2.r = true;
                    ga9Var2.invalidate();
                }
                f89 f89Var = this.b7;
                if (f89Var != null) {
                    f89Var.setAlpha((int) cm.U1(0.0f, this.z6[6], l));
                }
                float M = (((this.f2 * 100.0f) / 42.0f) * cm.M(42.0f)) - cm.M(42.0f);
                this.l0.setTranslationX(this.b0.getX() + cm.M(16.0f) + M);
                this.l0.setTranslationY(this.b0.getY() + cm.M(-10.0f) + M);
                this.m0.setTranslationX(this.b0.getX() + cm.M(28.0f) + M);
                this.m0.setTranslationY(this.b0.getY() + cm.M(26.5f) + M);
                this.n0.setTranslationX(this.b0.getX() + cm.M(28.0f) + M);
                this.n0.setTranslationY(this.b0.getY() + cm.M(24.0f) + M);
                this.o0.setTranslationX(this.b0.getX() + cm.M(28.0f) + M);
                this.o0.setTranslationY(this.b0.getY() + cm.M(24.0f) + M);
                float U1 = cm.U1(A2(0), this.z6[7], l);
                float floor = ((float) Math.floor(this.actionBar.getTranslationY() + (((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + (this.actionBar.getOccupyStatusBar() ? cm.m : 0)) - (cm.p * 21.0f)))) + cm.M(1.3f);
                float O = cm.O(22.7f) + floor;
                this.i2 = cm.U1(floor, this.z6[8], l);
                this.k2 = cm.U1(O, this.z6[9], l);
                float M2 = (this.F6 - cm.M(109.0f)) + cm.M(48.0f);
                float U12 = cm.U1(B2(M2, 0, this.f), this.z6[12], l);
                float U13 = cm.U1(B2(M2 + this.x5, 1, this.r) - this.x5, this.z6[13], l);
                this.f.setTranslationX(U12);
                this.f.setTranslationY(this.i2);
                this.r.setTranslationX(this.x5 + U13);
                this.r.setTranslationY(this.k2);
                this.h2 = U12;
                this.j2 = U13;
                this.f.setScaleX(U1);
                this.f.setScaleY(U1);
                float U14 = cm.U1(A2(1), 1.0f, l);
                this.r.setScaleX(U14);
                this.r.setScaleY(U14);
                c4();
                i4(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? cm.m : 0));
                h3((int) this.z6[10], l, true);
                r49 r49Var = this.d0;
                if (r49Var != null) {
                    r49Var.setAlpha(cm.U1(0.0f, this.z6[3], f));
                }
            }
        }
    }

    public final void P2(gk2[] gk2VarArr) {
        TLRPC.TL_messages_reportReaction tL_messages_reportReaction = new TLRPC.TL_messages_reportReaction();
        tL_messages_reportReaction.user_id = getMessagesController().o1(this.h1);
        tL_messages_reportReaction.peer = getMessagesController().j1(this.i5);
        tL_messages_reportReaction.id = this.h5;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_reportReaction, new hi2((byte) 4));
        gk2 gk2Var = gk2VarArr[0];
        if (gk2Var != null && gk2Var.b()) {
            getMessagesController().d0(-this.i5, getMessagesController().X1(Long.valueOf(this.h1)));
        }
        this.h5 = 0;
        r4(false, false);
        d51.b0(this).E(this.D0).j();
    }

    public final void P3(CharSequence charSequence) {
        this.w6 = charSequence;
        v4();
    }

    public final float Q1() {
        return Utilities.l((this.T1 - l2()) / w2());
    }

    public final void Q2(Context context, long j, View view, int i, float f, float f2) {
        TLRPC.User X1;
        s79 s79Var;
        if (getParentActivity() != null) {
            this.a.I0();
            if (i == this.W3) {
                TLRPC.User X12 = getMessagesController().X1(Long.valueOf(this.h1));
                TLRPC.UserFull userFull = this.z2;
                if (userFull != null && userFull.starref_program != null) {
                    long e = getUserConfig().e();
                    hv0.g(this.currentAccount).f(getParentActivity(), e, this.h1, new pnc((Object) this, (Object) context, e, (byte) 7));
                    return;
                } else {
                    if (X12 == null || !X12.bot_can_edit) {
                        return;
                    }
                    presentFragment(new fc(this.h1));
                    return;
                }
            }
            byte b = 1;
            if (i == this.U3) {
                boolean z = !getMessagesController().p2(j, this.j1, null);
                getNotificationsController().G(j, this.j1, z);
                d51.A(this, z, null).j();
                h4();
                int i2 = this.U3;
                if (i2 < 0 || (s79Var = this.d) == null) {
                    return;
                }
                s79Var.g(i2);
                return;
            }
            if (i == this.d4) {
                TLRPC.User X13 = getMessagesController().X1(Long.valueOf(this.h1));
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", X13.id);
                bundle.putBoolean("addContact", true);
                bundle.putString("phone", this.l5);
                bundle.putString("first_name_card", this.m5);
                bundle.putString("last_name_card", this.n5);
                yx2 yx2Var = new yx2(bundle, this.D0);
                yx2Var.S = new p59(this, X13);
                presentFragment(yx2Var);
                return;
            }
            if (i == this.a4) {
                TextView textView = (TextView) ek.f0(getParentActivity(), on6.M0(2131751467, null), on6.M0(2131751551, null), on6.M0(2131751550, null), on6.M0(2131751557, null), new x49(this, b), this.D0, false).d(-1);
                if (textView != null) {
                    m7c.X(textView, j6c.k7, null);
                    return;
                }
                return;
            }
            byte b2 = 2;
            if (i == this.b4) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.D0, getParentActivity());
                String M0 = on6.M0(2131745815, null);
                ee eeVar = alertDialog$Builder.a;
                eeVar.V = M0;
                eeVar.X = on6.M0(2131745836, null);
                TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(-this.i5));
                gk2[] gk2VarArr = new gk2[1];
                if (M02 != null && dg2.w(2, M02)) {
                    LinearLayout linearLayout = new LinearLayout(getParentActivity());
                    linearLayout.setOrientation(1);
                    gk2 gk2Var = new gk2(1, this.D0, getParentActivity());
                    gk2VarArr[0] = gk2Var;
                    gk2Var.setBackgroundDrawable(j6c.K0(false));
                    gk2VarArr[0].e(on6.M0(2131753713, null), "", true, false, false);
                    gk2VarArr[0].setPadding(on6.a0 ? cm.M(16.0f) : cm.M(8.0f), 0, on6.a0 ? cm.M(8.0f) : cm.M(16.0f), 0);
                    linearLayout.addView(gk2VarArr[0], zdf.o(-1, -2));
                    gk2VarArr[0].setOnClickListener(new ef(gk2VarArr, (byte) 4));
                    alertDialog$Builder.n(linearLayout);
                }
                byte b3 = 15;
                alertDialog$Builder.j(on6.M0(2131745834, null), new kk8(this, gk2VarArr, b3));
                alertDialog$Builder.g(on6.M0(2131752564, null), new ce8(b3));
                TextView textView2 = (TextView) alertDialog$Builder.o().d(-1);
                if (textView2 != null) {
                    m7c.X(textView2, j6c.k7, null);
                    return;
                }
                return;
            }
            if (i == this.x4) {
                Bundle bundle2 = new Bundle();
                bundle2.putInt("chat_id", (int) (this.l1 & 4294967295L));
                presentFragment(new ex5(bundle2));
                return;
            }
            if (i == this.w4) {
                showDialog(ek.S(getParentActivity(), this.H2, this.D0).a);
                return;
            }
            if (i == this.R3) {
                n3(view, f, f2, false);
                return;
            }
            if (i == this.R4) {
                getMessagesController().u5(null, this.h1);
                if (d51.a(this)) {
                    d51.d(this, false).j();
                    return;
                }
                return;
            }
            if (i == this.e4) {
                js0.a(this, this.currentAccount, getMessagesController().X1(Long.valueOf(this.h1)));
                return;
            }
            if (i == this.g4) {
                try {
                    this.actionBar.getActionBarMenuOnItemClick().b(9);
                    return;
                } catch (Exception e2) {
                    pj4.g(e2, true);
                    return;
                }
            }
            if (i == this.Y3) {
                q3();
                return;
            }
            if (i == this.Z3) {
                or9.A0(a(), this);
                return;
            }
            if (i >= this.A4 && i < this.B4) {
                boolean isEmpty = this.G2.isEmpty();
                TLRPC.ChatFull chatFull = this.y2;
                h(!isEmpty ? chatFull.participants.participants.get(((Integer) this.G2.get(i - this.A4)).intValue()) : chatFull.participants.participants.get(i - this.A4), false, false, view);
                return;
            }
            if (i == this.C4) {
                r3();
                return;
            }
            if (i == this.P3) {
                y3(f, f2, i, view);
                return;
            }
            if (i == this.r4) {
                if (this.I2 != null) {
                    showDialog(new ns2(this, this.I2.linked_community_id, null, null));
                    return;
                } else {
                    if (this.h1 == 0 || (X1 = getMessagesController().X1(Long.valueOf(this.h1))) == null) {
                        return;
                    }
                    showDialog(new ns2(this, X1.linked_community_id, null, null));
                    return;
                }
            }
            byte b4 = 5;
            if (i == this.M3) {
                if (this.y2.location instanceof TLRPC.TL_channelLocation) {
                    vo6 vo6Var = new vo6(5);
                    long j2 = this.i1;
                    TLRPC.TL_channelLocation tL_channelLocation = (TLRPC.TL_channelLocation) this.y2.location;
                    vo6Var.p0 = -j2;
                    vo6Var.K0 = tL_channelLocation;
                    presentFragment(vo6Var);
                    return;
                }
                return;
            }
            if (i == this.S4) {
                m3(false);
                return;
            }
            if (i == this.D4) {
                Bundle bundle3 = new Bundle();
                bundle3.putLong("chat_id", this.i1);
                bundle3.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                mj2 mj2Var = new mj2(bundle3);
                mj2Var.J0(this.y2);
                presentFragment(mj2Var);
                return;
            }
            if (i == this.E4) {
                presentFragment(new nw0(this.i1));
                return;
            }
            if (i == this.F4) {
                Bundle bundle4 = new Bundle();
                bundle4.putLong("chat_id", this.i1);
                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                mj2 mj2Var2 = new mj2(bundle4);
                mj2Var2.J0(this.y2);
                presentFragment(mj2Var2);
                return;
            }
            if (i == this.G4) {
                this.V0.performClick();
                return;
            }
            if (i == this.H4) {
                presentFragment(new xu0(0, this.h1));
                return;
            }
            if (i == this.I4) {
                presentFragment(new xu0(1, this.h1));
                return;
            }
            if (i == this.J4) {
                Bundle bundle5 = new Bundle();
                bundle5.putLong("chat_id", this.i1);
                bundle5.putBoolean("start_from_monetization", true);
                presentFragment(new njb(bundle5));
                return;
            }
            if (i == this.M4) {
                Bundle bundle6 = new Bundle();
                bundle6.putLong("chat_id", this.i1);
                bundle6.putInt(TeXSymbolParser.TYPE_ATTR, 0);
                mj2 mj2Var3 = new mj2(bundle6);
                mj2Var3.J0(this.y2);
                presentFragment(mj2Var3);
                return;
            }
            if (i == this.j3) {
                presentFragment(new NotificationsSettingsActivity());
                return;
            }
            if (i == this.l3) {
                PrivacySettingsActivity privacySettingsActivity = new PrivacySettingsActivity();
                TL_account.TL_password tL_password = this.L2;
                privacySettingsActivity.d = tL_password;
                if (tL_password != null) {
                    privacySettingsActivity.J0();
                }
                presentFragment(privacySettingsActivity);
                return;
            }
            if (i == this.m3) {
                presentFragment(new DataSettingsActivity());
                return;
            }
            if (i == this.n3) {
                presentFragment(new ThemeActivity(0));
                return;
            }
            if (i == this.o3) {
                presentFragment(new FiltersSetupActivity());
                return;
            }
            if (i == this.q3) {
                presentFragment(new StickersActivity(0, null));
                return;
            }
            if (i == this.p3) {
                presentFragment(new nk6());
                return;
            }
            if (i == this.r3) {
                presentFragment(new SessionsActivity(0));
                return;
            }
            if (i == this.u3) {
                showDialog(ek.R(this, this.D0));
                return;
            }
            if (i == this.v3) {
                l21.u(getParentActivity(), on6.M0(2131743760, null));
                return;
            }
            if (i == this.w3) {
                l21.u(getParentActivity(), on6.M0(2131746389, null));
                return;
            }
            if (i == this.z3) {
                E3(getParentActivity(), false);
                return;
            }
            if (i == this.A3) {
                E3(getParentActivity(), true);
                return;
            }
            if (i == this.B3) {
                pj4.a();
                return;
            }
            if (i == this.C3) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, this.D0, getParentActivity());
                    String M03 = on6.M0(2131754105, null);
                    ee eeVar2 = alertDialog$Builder2.a;
                    eeVar2.X = M03;
                    eeVar2.V = on6.M0(R.string.AppName, null);
                    alertDialog$Builder2.j(on6.M0(2131747437, null), new s49(this, b2));
                    alertDialog$Builder2.g(on6.M0(2131752564, null), null);
                    showDialog(eeVar2);
                    return;
                }
                return;
            }
            if (i == this.k3) {
                presentFragment(new LanguageSelectActivity());
                return;
            }
            if (i == this.Z2) {
                presentFragment(new ch1(null));
                return;
            }
            if (i == this.a3) {
                presentFragment(new UserInfoActivity());
                return;
            }
            if (i == this.X2) {
                presentFragment(new x8(3));
                return;
            }
            if (i == this.S2) {
                q3();
                return;
            }
            if (i == this.i4) {
                presentFragment(new PremiumPreviewFragment(0, "settings"));
                return;
            }
            if (i == this.j4) {
                presentFragment(new fhb());
                return;
            }
            if (i == this.k4) {
                presentFragment(new c0c());
                return;
            }
            if (i == this.l4) {
                presentFragment(new PremiumPreviewFragment(1, "settings"));
                return;
            }
            if (i == this.m4) {
                y65.b1(false, kl0.a(this.currentAccount).b());
                return;
            }
            if (i == this.botPermissionLocation) {
                ss0 ss0Var = this.w2;
                if (ss0Var != null) {
                    ss0Var.k(!ss0Var.f(), new k39(this, view, b4));
                    return;
                }
                return;
            }
            if (i == this.botPermissionBiometry) {
                tq0 tq0Var = this.x2;
                if (tq0Var != null) {
                    boolean z2 = !tq0Var.e;
                    tq0Var.f = true;
                    tq0Var.e = z2;
                    tq0Var.i();
                    ((b3c) view).setChecked(this.x2.e);
                    return;
                }
                return;
            }
            if (i == this.botPermissionEmojiStatus) {
                b3c b3cVar = (b3c) view;
                b3cVar.setChecked(!b3cVar.d());
                if (this.u4 > 0) {
                    getConnectionsManager().cancelRequest(this.u4, true);
                }
                TL_bots.toggleUserEmojiStatusPermission toggleuseremojistatuspermission = new TL_bots.toggleUserEmojiStatusPermission();
                toggleuseremojistatuspermission.bot = getMessagesController().o1(this.h1);
                boolean d = b3cVar.d();
                toggleuseremojistatuspermission.enabled = d;
                TLRPC.UserFull userFull2 = this.z2;
                if (userFull2 != null) {
                    userFull2.bot_can_manage_emoji_status = d;
                }
                int sendRequest = getConnectionsManager().sendRequest(toggleuseremojistatuspermission, new ym7(this, r0, (byte) 14));
                this.u4 = sendRequest;
                int[] iArr = {sendRequest};
                return;
            }
            if (i == this.S3) {
                this.U4 = !this.U4;
                B3();
                view.requestLayout();
                this.d.g(this.S3);
                int i3 = this.M6;
                if (i3 >= 0) {
                    this.c.g1(i3, this.N6 - this.a.getPaddingTop());
                    return;
                }
                return;
            }
            if (i == this.T3) {
                v3(false);
                return;
            }
            if (i == this.U2) {
                if (this.z2 != null) {
                    Bundle bundle7 = new Bundle();
                    bundle7.putLong("chat_id", this.z2.personal_channel_id);
                    presentFragment(new zw1(bundle7));
                    return;
                }
                return;
            }
            if (i != this.Y2) {
                if (i == this.L3) {
                    f2(i, view);
                    return;
                } else {
                    y3(f, f2, i, view);
                    return;
                }
            }
            n89 n89Var = this.c7;
            if ((n89Var == null || !n89Var.a()) && !g2(i, view)) {
                l3c l3cVar = (l3c) view;
                if (l3cVar.d.getDrawable() != null) {
                    p3(l3cVar.getImageView());
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Q3(int i) {
        SharedPreferences e1 = ep7.e1();
        if (cm.R1()) {
            return;
        }
        this.N1 = i != 0;
        this.O1 = i != 0;
        z4();
        if (e1.getBoolean("view_animations", true)) {
            this.M1 = i;
        } else if (i == 2) {
            this.q1 = true;
        }
    }

    public final void R1() {
        this.e2 = this.actionBar.getTranslationY() + ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? cm.m : 0)) - cm.M(21.0f));
        this.f2 = 1.38f;
        this.g2 = 0.0f;
        k2();
        z3();
        h3(0, 1.0f, true);
        this.h2 = (this.a.getMeasuredWidth() / 2.0f) - (((this.f.getExactWidth() * 1.12f) * 0.5f) + ((FrameLayout.LayoutParams) this.f.getLayoutParams()).leftMargin);
        this.j2 = (this.a.getMeasuredWidth() / 2.0f) - ((this.r.getExactWidth() * 0.5f) + (((FrameLayout.LayoutParams) this.r.getLayoutParams()).leftMargin + (this.y5 ? 0 : this.r.getPaddingLeft())));
        this.Y6 = this.y5 ? 0.0f : this.r.getPaddingLeft();
        if (this.M1 != 2) {
            this.y0.setAlpha(1.0f);
        }
        this.b0.setAlpha(1.0f);
        this.i0.setAlpha(1.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void R2(int i) {
        boolean z;
        if (i >= 0) {
            Object valueOf = Integer.valueOf(this.X2);
            e89 e89Var = this.e;
            if (e89Var.x) {
                int size = e89Var.r.size();
                e89 e89Var2 = this.e;
                if (i < size) {
                    valueOf = e89Var2.r.get(i);
                } else {
                    int l = xv2.l(1, i, e89Var2.r);
                    if (l >= 0 && l < this.e.s.size()) {
                        valueOf = this.e.s.get(l);
                    }
                }
            } else {
                if (!e89Var.w.isEmpty()) {
                    i--;
                }
                if (i < 0 || i >= this.e.w.size()) {
                    int l2 = xv2.l(1, i, this.e.w);
                    if (l2 >= 0 && l2 < this.e.d.size()) {
                        valueOf = this.e.d.get(l2);
                        z = false;
                        if (!(valueOf instanceof d89)) {
                            d89 d89Var = (d89) valueOf;
                            aw5 parentLayout = getParentLayout();
                            d89Var.b.run();
                            cm.i3(parentLayout, d89Var.c);
                        } else if (valueOf instanceof ro7) {
                            v18.f(this.currentAccount).k(v18.e1, this.e.I, ((ro7) valueOf).c);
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
            if (!(valueOf instanceof d89)) {
            }
            if (z) {
            }
        }
    }

    public final void R3(TLRPC.UserFull userFull, t89 t89Var, k89 k89Var) {
        this.z2 = userFull;
        bdb bdbVar = this.W;
        if (bdbVar != null) {
            bdbVar.set(userFull.stars_rating);
        }
        g69 g69Var = this.y0;
        if (g69Var != null) {
            g69Var.setStories(this.z2.stories);
        }
        ga9 ga9Var = this.z0;
        if (ga9Var != null) {
            ga9Var.c();
        }
        d69 d69Var = this.i0;
        if (d69Var != null) {
            d69Var.setHasStories(f3());
        }
        s59 s59Var = this.R;
        if (s59Var != null) {
            s59Var.setUserInfo(this.z2);
        }
        t89 t89Var2 = this.A2;
        if (t89Var2 == null) {
            this.A2 = t89Var;
        } else {
            t89Var = t89Var2;
        }
        if (t89Var == null) {
            t89Var = new t89(this.currentAccount);
            this.A2 = t89Var;
        }
        wh6 wh6Var = new wh6(this, (byte) 24);
        if (t89Var.c) {
            wh6Var.run();
        } else {
            t89Var.h.add(wh6Var);
        }
        this.A2.b(this.z2);
        k89 k89Var2 = this.C2;
        if (k89Var2 == null) {
            this.C2 = k89Var;
        } else {
            k89Var = k89Var2;
        }
        boolean z = true;
        if (k89Var == null) {
            k89Var = k89.c(this.currentAccount, this.z2, k89Var);
            this.C2 = k89Var;
            this.B2 = k89Var != null;
        }
        byte b = 20;
        if (k89Var != null) {
            wh6 wh6Var2 = new wh6(this, b);
            if (k89Var.b) {
                wh6Var2.run();
            } else {
                k89Var.h.add(wh6Var2);
            }
        }
        g3b g3bVar = this.W0;
        if (g3bVar != null) {
            TL_account.RequirementToContact P2 = getMessagesController().P2(this.h1);
            if (P2 != null && !(P2 instanceof TL_account.requirementToContactEmpty)) {
                z = false;
            }
            g3bVar.Q(20, z);
            boolean F2 = F2();
            g3b g3bVar2 = this.W0;
            if (F2) {
                g3bVar2.S(44);
            } else {
                g3bVar2.u(44);
            }
        }
    }

    public final void S2() {
        TLRPC.Document e;
        w41 h;
        if (this.N2 == null) {
            int i = 0;
            if (!this.t1 || getMessagesController().N3()) {
                if (h2()) {
                    return;
                }
                s3(false);
                return;
            }
            ArrayList l = getMessagesController().m4.l(this.i1);
            if (l != null) {
                TLRPC.TL_forumTopic tL_forumTopic = null;
                while (tL_forumTopic == null) {
                    if (i >= l.size()) {
                        return;
                    }
                    TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) l.get(i);
                    if (tL_forumTopic2 != null && tL_forumTopic2.id == this.j1) {
                        tL_forumTopic = tL_forumTopic2;
                    }
                    i++;
                }
                long j = tL_forumTopic.icon_emoji_id;
                if (j == 0 || (e = rm.e(this.currentAccount, j)) == null || (h = d51.b0(this).h(e, 1, new x49(this, (byte) 3))) == null) {
                    return;
                }
                h.j();
            }
        }
    }

    public final void S3(View view, float f) {
        if (this.s2) {
            if (this.t2) {
                this.a.C0(0, ((view.getTop() - this.a.getMeasuredWidth()) - l2()) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? cm.m : 0), i83.h);
                return;
            } else {
                this.a.C0(0, view.getTop() - v2(), i83.h);
                return;
            }
        }
        boolean z = l2() > 0;
        if (z) {
            float f2 = this.T1;
            if (f2 > 0.0f && ((f2 < v2() * 0.6f || f < -1000.0f) && this.T1 > l2() * 0.6f)) {
                this.a.C0(0, (int) (this.T1 - l2()), i83.h);
                return;
            }
        }
        if (z) {
            float f3 = this.T1;
            if (f3 > 0.0f && f3 < l2() * 0.6f) {
                this.a.C0(0, (int) this.T1, i83.h);
                return;
            }
        }
        if (!z) {
            float f4 = this.T1;
            if (f4 > 0.0f && f < -1000.0f) {
                this.a.C0(0, (int) f4, i83.h);
                return;
            }
        }
        if (this.T1 > 0.0f) {
            this.a.C0(0, view.getTop() - v2(), i83.h);
        }
    }

    public final void T1() {
        co9 co9Var;
        View view;
        if (this.a.getVisibility() == 0) {
            if (this.T) {
                this.R.setVisibleHeight(this.a.getMeasuredHeight() - this.R.getTop());
            }
            if (this.a.getChildCount() <= 0 || this.J1) {
                return;
            }
            int i = 0;
            while (true) {
                if (i >= this.a.getChildCount()) {
                    view = null;
                    break;
                } else {
                    if (RecyclerView.U(this.a.getChildAt(i)) == 0) {
                        view = this.a.getChildAt(i);
                        break;
                    }
                    i++;
                }
            }
            if (view != null) {
                u59 u59Var = this.a;
                View I = u59Var.I(view);
                co9Var = (lm9) (I != null ? u59Var.W(I) : null);
            }
            int top = view == null ? 0 : view.getTop();
            int i2 = (top < 0 || (co9Var != null ? co9Var.b() : -1) != 0) ? 0 : top;
            float a = view == null ? 1.0f : dff.a((-top) / cm.M(12.0f), 0.0f, 1.0f);
            if (this.l6 != a) {
                this.l6 = a;
                n4();
            }
            byte b = 1;
            boolean z = this.u0 == null && this.actionBar.r0;
            int i3 = this.Q4;
            if (i3 != -1 && !z) {
                lm9 lm9Var = (lm9) this.a.N(i3);
                z = lm9Var != null && lm9Var.a.getTop() <= 0;
            }
            if (this.r6 != z) {
                this.r6 = z;
                U1();
                AnimatorSet animatorSet = this.o6;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                AnimatorSet animatorSet2 = this.p6;
                if (animatorSet2 != null) {
                    animatorSet2.cancel();
                }
                p4(true);
                v4();
                A4(false);
                ArrayList arrayList = new ArrayList();
                arrayList.add(ObjectAnimator.ofFloat(this.actionBar, this.s6, z ? 1.0f : 0.0f));
                this.R.z0.setOpen(z);
                if (z) {
                    arrayList.add(ObjectAnimator.ofFloat(this, this.s5, 0.0f));
                }
                if (this.y0 != null || this.z0 != null) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new v49(this, (byte) 2));
                    arrayList.add(ofFloat);
                }
                W1();
                AnimatorSet animatorSet3 = new AnimatorSet();
                this.o6 = animatorSet3;
                animatorSet3.playTogether(arrayList);
                this.o6.setInterpolator(i83.f);
                this.o6.addListener(new i69(this, b));
                this.o6.setDuration(150L);
                this.o6.start();
                v18.e().k(v18.w4, Boolean.TRUE);
            }
            float f = i2;
            if (this.T1 == f || this.K1) {
                return;
            }
            this.T1 = f;
            this.g1.invalidate();
            if (this.M1 != 0) {
                this.P1 = this.T1 > ((float) l2());
            }
            g3(true);
        }
    }

    public final void T2(TLRPC.TL_error tL_error, TLObject tLObject, String str) {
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
            TLRPC.PhotoSize x = kj4.x(arrayList, v18.f2, false, null, false);
            TLRPC.PhotoSize x2 = kj4.x(arrayList, 800, false, null, false);
            TLRPC.VideoSize y = tL_photos_photo.photo.video_sizes.isEmpty() ? null : kj4.y(1000, tL_photos_photo.photo.video_sizes);
            TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
            X1.photo = tL_userProfilePhoto;
            tL_userProfilePhoto.photo_id = tL_photos_photo.photo.id;
            if (x != null) {
                tL_userProfilePhoto.photo_small = x.location;
            }
            if (x2 != null) {
                tL_userProfilePhoto.photo_big = x2.location;
            }
            if (x != null && this.M2 != null) {
                kj4.H(this.currentAccount);
                File L = kj4.L(x, null, true, true);
                kj4.H(this.currentAccount);
                kj4.L(this.M2, null, true, true).renameTo(L);
                StringBuilder sb = new StringBuilder();
                sb.append(this.M2.volume_id);
                sb.append("_");
                String h = cyb.h(sb, this.M2.local_id, "@50_50");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(x.location.volume_id);
                sb2.append("_");
                py5.z().P(h, cyb.h(sb2, x.location.local_id, "@50_50"), qy5.m(this.currentAccount, 1, X1));
            }
            if (y != null && str != null) {
                kj4.H(this.currentAccount);
                new File(str).renameTo(kj4.L(y, "mp4", true, true));
            } else if (x2 != null && this.N2 != null) {
                kj4.H(this.currentAccount);
                File L2 = kj4.L(x2, null, true, true);
                kj4.H(this.currentAccount);
                kj4.L(this.N2, null, true, true).renameTo(L2);
            }
            getMessagesController().U0(X1.id);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(X1);
            getMessagesStorage().q1(arrayList2, null, false, true);
            TLRPC.UserFull Y1 = getMessagesController().Y1(this.h1);
            if (Y1 != null) {
                Y1.profile_photo = tL_photos_photo.photo;
                getMessagesStorage().p2(Y1, false);
            }
        }
        this.s2 = (cm.R1() || this.r2 || !this.i0.getImageReceiver().D() || cm.D1()) ? false : true;
        this.M2 = null;
        this.N2 = null;
        e69 e69Var = this.r0;
        e69Var.L0 = true;
        e69Var.O0 = this.O2;
        e69Var.u1 = null;
        e69Var.v1 = null;
        e69Var.setCreateThumbFromParent(false);
        w4(true);
        U3(false, true);
        getNotificationCenter().k(2, Integer.valueOf(ep7.z5));
        getNotificationCenter().k(v18.l0, new Object[0]);
        getUserConfig().u(true);
    }

    public final void T3() {
        View[] viewArr;
        kf8 kf8Var;
        zh0 baseSimpleGlass = getBaseSimpleGlass();
        q89 q89Var = new q89(this.glassEngine, baseSimpleGlass);
        this.i6 = q89Var;
        boolean z = this.K5;
        if (z && q89Var.l != (kf8Var = this.J5.r)) {
            q89Var.l = kf8Var;
            q89Var.b();
        }
        q89 q89Var2 = this.i6;
        float n2 = n2();
        if (q89Var2.o != n2) {
            q89Var2.o = n2;
            q89Var2.b();
        }
        m69 m69Var = this.f6;
        if (z) {
            s59 s59Var = this.R;
            jn0 jn0Var = this.i6.g;
            ep3 ep3Var = s59Var.G0;
            hya hyaVar = s59Var.z0;
            if (hyaVar != null) {
                hn0 c = jn0Var.c(hyaVar, m69Var, false);
                c.s(cm.M(18.0f));
                c.r(cm.M(6.666f));
                hyaVar.setBlurredBackground(c);
                hyaVar.invalidate();
                if (ep3Var != null) {
                    hn0 c2 = jn0Var.c(ep3Var, m69Var, false);
                    c2.s(cm.M(24.0f));
                    c2.r(cm.M(7.0f));
                    ep3Var.setBlurredBackground(c2);
                    ep3Var.invalidate();
                }
                s59Var.O1 = jn0Var;
                s59Var.P1 = m69Var;
                mxa mxaVar = s59Var.O;
                if (mxaVar != null) {
                    mxaVar.k(jn0Var, m69Var);
                }
            }
        }
        if (z && (viewArr = this.h6) != null) {
            for (View view : viewArr) {
                hn0 c3 = this.i6.g.c(view, m69Var, false);
                c3.r(cm.M(8.0f));
                c3.s(cm.M(22.0f));
                view.setBackground(c3);
            }
        }
        h89 h89Var = this.g1;
        if (h89Var != null) {
            q89 q89Var3 = this.i6;
            int i = h89Var.L;
            boolean z2 = h89Var.c;
            if (q89Var3.j != i || q89Var3.k != z2) {
                q89Var3.j = i;
                q89Var3.k = z2;
                q89Var3.b();
            }
        }
        this.i6.c(this.j6);
        r49 r49Var = this.d0;
        if (r49Var != null) {
            r49Var.setGlassFactory(this.i6.c);
        }
        ta9 ta9Var = this.f0;
        if (ta9Var != null) {
            ta9Var.setGlassFactory(this.i6.c);
        }
        this.simpleActionBar.setButtonsGlass(this.i6.d);
        this.simpleActionBar.setMenuGlassStroke(false);
        baseSimpleGlass.k(this.v5, this.simpleActionBar, this.D0);
        z2b z2bVar = this.simpleActionBar;
        q89 q89Var4 = this.i6;
        jn0 jn0Var2 = q89Var4.e;
        z95 z95Var = q89Var4.f;
        z2bVar.E0 = jn0Var2;
        z2bVar.F0 = z95Var;
        z2bVar.setBackground(null);
        this.d6 = pfe.l(this.D0);
        this.simpleActionBar.setButtonsGlassColorProvider(this.e6);
        o4();
        baseSimpleGlass.p = this.o7;
        View view2 = new View(getParentActivity());
        this.t6 = view2;
        view2.setAlpha(0.0f);
        this.v5.getViewTreeObserver().addOnPreDrawListener(new od(this, (byte) 7));
        this.R.f(this.t6);
        int u0 = j6c.u0(j6c.U6, this.D0);
        y95 y95Var = this.U5;
        y95Var.a(u0);
        h95 b = baseSimpleGlass.b(this.t6);
        this.W5 = b;
        if (z) {
            b.K = y95Var;
            b.w = true;
            b.updateColors();
            b.invalidateSelf();
        }
        this.t6.setBackground(this.W5);
        View view3 = new View(getParentActivity());
        this.Y5 = view3;
        h95 b2 = baseSimpleGlass.b(view3);
        this.V5 = b2;
        if (z) {
            b2.K = y95Var;
            b2.w = true;
            b2.updateColors();
            b2.invalidateSelf();
        }
        this.Y5.setBackground(this.V5);
        b79 b79Var = this.v5;
        b79Var.addView(this.Y5, b79Var.indexOfChild(this.c0), zdf.e(-1, 0, 48));
        this.glassEngine.b(this.a);
        this.R.setPagesGlassEngine(this.glassEngine);
        this.R.setOnTopPanelShiftChanged(new wh6(this, (byte) 23));
        M1();
        l4();
    }

    @Override // ez5
    public final void U(boolean z, boolean z2) {
        bn5 bn5Var = this.k0;
        if (bn5Var == null) {
            return;
        }
        bn5Var.setProgress(0.0f);
    }

    public final void U1() {
        s59 s59Var = this.R;
        if (s59Var != null) {
            s59Var.setPagesVisibleOverscanTop((this.r6 || this.q6 > 0.0f) ? ConnectionsManager.DEFAULT_DATACENTER_ID : 0);
        }
    }

    public final /* synthetic */ void U2(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, double d, String str) {
        if (inputFile == null && inputFile2 == null && videoSize == null) {
            TLRPC.FileLocation fileLocation = photoSize.location;
            this.M2 = fileLocation;
            this.N2 = photoSize2.location;
            this.i0.m(qy5.e(fileLocation), "50_50", this.t0, null);
            if (this.S2 != -1) {
                x4();
                s79 s79Var = this.d;
                if (s79Var != null) {
                    s79Var.f();
                }
                g3(true);
            }
            e69 e69Var = this.r0;
            qy5 e = qy5.e(this.N2);
            this.O2 = e;
            e69Var.A(e, qy5.e(this.M2));
            U3(true, false);
        } else {
            if (this.M2 == null) {
                return;
            }
            if (photoSize != null) {
                this.M2 = photoSize.location;
            }
            if (photoSize2 != null) {
                this.N2 = photoSize2.location;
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
            this.K6 = getConnectionsManager().sendRequest(tL_photos_uploadProfilePhoto, new ym7(this, str, (byte) 15));
        }
        this.actionBar.w().requestLayout();
    }

    public final void U3(boolean z, boolean z2) {
        if (this.k0 == null) {
            return;
        }
        AnimatorSet animatorSet = this.j0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.j0 = null;
        }
        if (!z2) {
            bn5 bn5Var = this.k0;
            if (z) {
                bn5Var.setAlpha(1.0f);
                this.k0.setVisibility(0);
                return;
            } else {
                bn5Var.setAlpha(0.0f);
                this.k0.setVisibility(4);
                return;
            }
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.j0 = animatorSet2;
        bn5 bn5Var2 = this.k0;
        byte b = 1;
        if (z) {
            bn5Var2.setVisibility(0);
            this.j0.playTogether(ObjectAnimator.ofFloat(this.k0, (Property<bn5, Float>) View.ALPHA, 1.0f));
        } else {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(bn5Var2, (Property<bn5, Float>) View.ALPHA, 0.0f));
        }
        this.j0.setDuration(180L);
        this.j0.addListener(new u69(this, z, b));
        this.j0.start();
    }

    public final void V1() {
        byte b = this.M1;
        float f = 0.0f;
        if (b == 1 && (!this.u5 || this.J1)) {
            this.T6 = 0.0f;
        } else if (b != 2 || (this.u5 && !this.J1)) {
            long j = this.h1;
            long j2 = ztc.h(this.currentAccount).n;
            float f2 = this.o2;
            float f3 = this.w5;
            if (j == j2) {
                this.T6 = (1.0f - f3) * f2;
            } else {
                this.T6 = f2 * f3;
            }
        } else {
            f69 f69Var = this.r;
            this.T6 = f69Var == null ? 0.0f : f69Var.getAlpha();
        }
        boolean z = this.h1 == ztc.h(this.currentAccount).n;
        if (z && this.y5) {
            this.x5 = cm.M(28.0f) * this.T6;
            f69 f69Var2 = this.r;
            if (f69Var2 != null) {
                f69Var2.setTranslationX(x2(this.X6, this.Z6));
                this.c0.invalidate();
            }
        }
        if (z) {
            if (this.y5) {
                f = this.o2;
            }
        } else if (this.z5) {
            f = this.T6;
        }
        f89 f89Var = this.b7;
        if (f89Var != null) {
            f89Var.e = 1.0f - f;
            f89Var.invalidateSelf();
        }
        this.W6 = f > 0.5f;
        v4();
    }

    public final void V2(TLObject tLObject, TLRPC.UserFull userFull, TL_account.TL_birthday tL_birthday, TLRPC.TL_error tL_error) {
        String str;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            w41 Q = d51.b0(this).Q(R.raw.contact_check, 36, on6.M0(2131746464, null));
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
        getMessagesStorage().p2(userFull, false);
        if (tL_error == null || (str = tL_error.text) == null || !str.startsWith("FLOOD_WAIT_")) {
            xv2.v(null, 2131743401, d51.b0(this), R.raw.error, 36);
            return;
        }
        if (getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            String M0 = on6.M0(2131746460, null);
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = M0;
            eeVar.X = on6.M0(2131746461, null);
            alertDialog$Builder.j(on6.M0(2131747437, null), null);
            showDialog(eeVar);
        }
    }

    public final void V3() {
        jz0 jz0Var;
        wy0 wy0Var;
        int i;
        TextView[] textViewArr;
        final byte b;
        Activity parentActivity = getParentActivity();
        final TLRPC.UserFull userFull = this.z2;
        if (userFull == null || userFull.stars_rating == null) {
            return;
        }
        byte b2 = 0;
        f6c f6cVar = null;
        jz0 i2 = wz8.i(getParentActivity(), false, 1, null);
        wy0 wy0Var2 = i2.z0;
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        final LimitPreviewView limitPreviewView = new LimitPreviewView(getParentActivity(), R.drawable.filled_rating_crown, 0, 0, this.D0);
        limitPreviewView.setHideNegativeValues(a() != ztc.h(this.currentAccount).e());
        limitPreviewView.setStarRating(userFull.stars_rating);
        limitPreviewView.setTranslationY(-cm.M(14.0f));
        linearLayout.addView(limitPreviewView, zdf.t(-1, -2, 17, 0, 20, 0, 10));
        if (userFull.stars_my_pending_rating != null) {
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            linearLayout.addView(frameLayout, zdf.t(-1, -2, 17, 40, -12, 40, 20));
            int i3 = 2;
            mi6[] mi6VarArr = new mi6[2];
            int i4 = 0;
            while (i4 < i3) {
                int i5 = i3;
                byte b3 = b2;
                c41 c41Var = new c41(parentActivity, f6cVar, (byte) 6);
                mi6VarArr[i4] = c41Var;
                c41Var.setGravity(17);
                mi6VarArr[i4].setTextSize(1, 12.0f);
                m7c.X(mi6VarArr[i4], j6c.s6, null);
                m7c.G(mi6VarArr[i4], j6c.Rc, null);
                frameLayout.addView(mi6VarArr[i4], zdf.e(-1, -1, v18.D1));
                mi6VarArr[i4].setAlpha(i4 == 0 ? 1.0f : 0.0f);
                mi6VarArr[i4].setScaleX(i4 == 0 ? 1.0f : 0.8f);
                mi6VarArr[i4].setScaleY(i4 == 0 ? 1.0f : 0.8f);
                i4++;
                i3 = i5;
                b2 = b3;
            }
            final byte b4 = b2;
            int i6 = i3;
            final hi7 hi7Var = new hi7(mi6VarArr, (byte) 20);
            byte b5 = a() == ztc.h(this.currentAccount).e() ? (byte) 1 : b4;
            long j = userFull.stars_rating.stars;
            TL_stars.Tl_starsRating tl_starsRating = userFull.stars_my_pending_rating;
            byte b6 = b5;
            long j2 = (-j) - (tl_starsRating != null ? tl_starsRating.stars - j : 0L);
            int max = Math.max(1, (userFull.stars_my_pending_rating_date - ConnectionsManager.getInstance(this.currentAccount).getCurrentTime()) / 86400);
            long j3 = userFull.stars_my_pending_rating.stars;
            long j4 = userFull.stars_rating.stars;
            long j5 = j3 - j4;
            if ((j4 >= 0 || b6 != 0) && (b6 == 0 || j2 <= 0)) {
                jz0Var = i2;
                textViewArr = mi6VarArr;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                String H = on6.H(',', "StarRatingFuture", max);
                String H2 = on6.H(',', "StarRatingFuturePendingPoints", (int) j5);
                CharSequence[] charSequenceArr = new CharSequence[3];
                charSequenceArr[b4] = H;
                charSequenceArr[1] = "\n";
                charSequenceArr[i6] = H2;
                spannableStringBuilder.append(TextUtils.concat(charSequenceArr));
                spannableStringBuilder.append((CharSequence) " ");
                wy0Var = wy0Var2;
                spannableStringBuilder.append((CharSequence) cm.G2(cm.Q2(on6.M0(2131744710, null), -1, i6, new Runnable() { // from class: j59
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b7 = b4;
                        hi7 hi7Var2 = hi7Var;
                        TLRPC.UserFull userFull2 = userFull;
                        LimitPreviewView limitPreviewView2 = limitPreviewView;
                        switch (b7) {
                            case 0:
                                RectF rectF = ProfileActivity.v7;
                                limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                hi7Var2.a(Boolean.TRUE);
                                break;
                            default:
                                RectF rectF2 = ProfileActivity.v7;
                                limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                                hi7Var2.a(Boolean.FALSE);
                                break;
                        }
                    }
                }, null), true));
                b = b4;
                textViewArr[b4].setOnClickListener(new View.OnClickListener() { // from class: k59
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b7 = b;
                        hi7 hi7Var2 = hi7Var;
                        TLRPC.UserFull userFull2 = userFull;
                        LimitPreviewView limitPreviewView2 = limitPreviewView;
                        switch (b7) {
                            case 0:
                                RectF rectF = ProfileActivity.v7;
                                limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                hi7Var2.a(Boolean.TRUE);
                                break;
                            default:
                                RectF rectF2 = ProfileActivity.v7;
                                limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                                hi7Var2.a(Boolean.FALSE);
                                break;
                        }
                    }
                });
                textViewArr[b].setText(spannableStringBuilder);
            } else {
                textViewArr = mi6VarArr;
                jz0Var = i2;
                m7c.X(mi6VarArr[b4], j6c.k7, null);
                if (b6 != 0) {
                    textViewArr[b4].setText(cm.V2(on6.H(',', "StarRatingLevelNegativeYou", (int) j2)));
                } else {
                    TextView textView = textViewArr[b4];
                    Object[] objArr = new Object[1];
                    objArr[b4] = gl3.k(ztc.w0, a());
                    textView.setText(cm.V2(on6.a0(null, null, 2131744696, objArr)));
                }
                wy0Var = wy0Var2;
                b = b4;
            }
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            String H3 = on6.H(',', "StarRatingFuturePreview1", max);
            String H4 = on6.H(',', "StarRatingFuturePreview2", (int) j5);
            CharSequence[] charSequenceArr2 = new CharSequence[3];
            charSequenceArr2[b] = H3;
            final byte b7 = 1;
            charSequenceArr2[1] = "\n";
            charSequenceArr2[2] = H4;
            spannableStringBuilder2.append(TextUtils.concat(charSequenceArr2));
            spannableStringBuilder2.append((CharSequence) " ");
            spannableStringBuilder2.append((CharSequence) cm.G2(cm.Q2(on6.M0(2131744709, null), -1, 2, new Runnable() { // from class: j59
                @Override // java.lang.Runnable
                public final void run() {
                    byte b72 = b7;
                    hi7 hi7Var2 = hi7Var;
                    TLRPC.UserFull userFull2 = userFull;
                    LimitPreviewView limitPreviewView2 = limitPreviewView;
                    switch (b72) {
                        case 0:
                            RectF rectF = ProfileActivity.v7;
                            limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                            hi7Var2.a(Boolean.TRUE);
                            break;
                        default:
                            RectF rectF2 = ProfileActivity.v7;
                            limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                            hi7Var2.a(Boolean.FALSE);
                            break;
                    }
                }
            }, null), true));
            textViewArr[1].setOnClickListener(new View.OnClickListener() { // from class: k59
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b72 = b7;
                    hi7 hi7Var2 = hi7Var;
                    TLRPC.UserFull userFull2 = userFull;
                    LimitPreviewView limitPreviewView2 = limitPreviewView;
                    switch (b72) {
                        case 0:
                            RectF rectF = ProfileActivity.v7;
                            limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                            hi7Var2.a(Boolean.TRUE);
                            break;
                        default:
                            RectF rectF2 = ProfileActivity.v7;
                            limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                            hi7Var2.a(Boolean.FALSE);
                            break;
                    }
                }
            });
            textViewArr[1].setText(spannableStringBuilder2);
        } else {
            jz0Var = i2;
            wy0Var = wy0Var2;
        }
        TextView textView2 = new TextView(parentActivity);
        textView2.setTypeface(cm.o());
        textView2.setGravity(17);
        textView2.setText(on6.M0(2131744691, null));
        textView2.setTextSize(1, 20.0f);
        int i7 = j6c.A6;
        m7c.X(textView2, i7, this.D0);
        linearLayout.addView(textView2, zdf.t(-1, -2, 17, 20, 0, 20, 6));
        TextView textView3 = new TextView(parentActivity);
        textView3.setGravity(17);
        if (userFull.id == ztc.h(this.currentAccount).e()) {
            textView3.setText(cm.V2(on6.M0(2131744692, null)));
            i = 1;
        } else {
            i = 1;
            le9.r(null, null, 2131744722, new Object[]{gl3.k(ztc.w0, a())}, textView3);
        }
        textView3.setTextSize(i, 14.0f);
        m7c.X(textView3, i7, this.D0);
        linearLayout.addView(textView3, zdf.t(-1, -2, 17, 20, 0, 20, 12));
        n09 n09Var = new n09(parentActivity, this.D0);
        n09Var.a.l(on6.M0(2131744690, null), false);
        String M0 = on6.M0(2131744725, null);
        int i8 = j6c.xi;
        n09Var.b.setText(on6.V(null, null, 2131744721, c2(M0, i8, this.D0)));
        n09Var.d.setVisibility(8);
        ImageView imageView = n09Var.c;
        imageView.setImageResource(R.drawable.menu_gift);
        f6c f6cVar2 = this.D0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        m7c.s(imageView, i7, f6cVar2, mode);
        linearLayout.addView(n09Var, zdf.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
        n09 n09Var2 = new n09(parentActivity, this.D0);
        n09Var2.a.l(on6.M0(2131744689, null), false);
        n09Var2.b.setText(on6.V(null, null, 2131744720, c2(on6.M0(2131744725, null), i8, this.D0)));
        n09Var2.d.setVisibility(8);
        ImageView imageView2 = n09Var2.c;
        imageView2.setImageResource(R.drawable.menu_stars_gift);
        m7c.s(imageView2, i7, this.D0, mode);
        linearLayout.addView(n09Var2, zdf.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
        n09 n09Var3 = new n09(parentActivity, this.D0);
        n09Var3.a.l(on6.M0(2131744688, null), false);
        String M02 = on6.M0(2131744723, null);
        int f = j6c.I.o() ? lq2.f(0.25f, j6c.u0(j6c.g6, this.D0), -16777216) : j6c.u0(j6c.s6, this.D0);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(M02);
        w69 w69Var = new w69(9);
        w69Var.w = M02;
        if (w69Var.c != null) {
            w69Var.c = null;
            w69Var.a();
        }
        w69Var.f = f;
        w69Var.n = false;
        spannableStringBuilder3.setSpan(w69Var, 0, spannableStringBuilder3.length(), 0);
        n09Var3.b.setText(on6.V(null, null, 2131744719, spannableStringBuilder3));
        n09Var3.d.setVisibility(8);
        ImageView imageView3 = n09Var3.c;
        imageView3.setImageResource(R.drawable.menu_refund);
        m7c.s(imageView3, i7, this.D0, mode);
        linearLayout.addView(n09Var3, zdf.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
        f71 f71Var = new f71(this.D0, parentActivity, true);
        f71Var.setOnClickListener(new n00(wy0Var, (byte) 1));
        f71Var.i(pcb.h2(on6.M0(2131743410, null)), false, true);
        linearLayout.addView(f71Var, zdf.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
        jz0 jz0Var2 = jz0Var;
        jz0Var2.Q = linearLayout;
        jz0Var2.show();
    }

    @Override // f0b
    public final void W() {
        e0b e0bVar;
        s59 s59Var = this.R;
        if (s59Var != null && (e0bVar = this.U) != null) {
            s59Var.setNewMediaCounts(e0bVar.c);
        }
        if (this.d != null) {
            r4(false, false);
        }
        c0();
        if (this.z2 != null) {
            resumeDelayedFragmentAnimation();
        }
    }

    public final void W1() {
        bdb bdbVar = this.W;
        if (bdbVar != null) {
            bdbVar.setVisibility(!this.r6 && this.x6);
        }
    }

    public final boolean W2(boolean[] zArr, boolean z, org.telegram.ui.ActionBar.e eVar, TLRPC.TL_error tL_error) {
        zArr[0] = false;
        if (tL_error == null || !"INVITE_REQUEST_SENT".equals(tL_error.text)) {
            return true;
        }
        ep7.s1(this.currentAccount).c4.edit().putLong("dialog_join_requested_time_" + this.l1, System.currentTimeMillis()).commit();
        Activity parentActivity = getParentActivity();
        boolean z2 = dg2.T(this.I2) && !this.I2.megagroup;
        int i = d86.s1;
        d86.y0(parentActivity, this, d51.b0(this), z2);
        if (!z || this.S4 != -1) {
            x4();
            s79 s79Var = this.d;
            if (s79Var != null) {
                s79Var.f();
            }
        }
        if (eVar instanceof zw1) {
            ((zw1) eVar).dc(false, true);
        }
        return false;
    }

    public final void W3() {
        Long l;
        if (this.n6 != null) {
            return;
        }
        zha[] zhaVarArr = new zha[1];
        Rect rect = cm.Q;
        mu1 mu1Var = this.f;
        if (mu1Var != null) {
            Drawable rightDrawable = mu1Var.getRightDrawable();
            mu1 mu1Var2 = this.f;
            if (rightDrawable == null) {
                rect.set(mu1Var2.getWidth() - 1, (this.f.getHeight() / 2) - 1, this.f.getWidth() + 1, (this.f.getHeight() / 2) + 1);
            } else {
                rect.set(mu1Var2.getRightDrawable().getBounds());
                rect.offset((int) ((this.f.getScaleX() - 1.0f) * rect.centerX()), 0);
                rect.offset((int) this.f.getX(), (int) this.f.getY());
            }
        }
        int i = this.f.getScaleX() < 1.5f ? 16 : 32;
        int M = (-(this.c0.getHeight() - rect.centerY())) - cm.M(i);
        float M2 = cm.M(324.0f);
        Point point = cm.q;
        int min = (int) Math.min(M2, point.x * 0.95f);
        int centerX = rect.centerX();
        int b = dff.b(centerX - (min / 2), 0, point.x - min);
        n69 n69Var = new n69(this, this, getParentActivity(), Integer.valueOf(Math.max(0, centerX - b)), this.I2 == null ? 0 : 9, this.D0, i, zhaVarArr);
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.h1));
        if (X1 != null) {
            n69Var.setExpireDateHint(gl3.g(X1.emoji_status));
        }
        Long l2 = this.I;
        if (l2 != null) {
            n69Var.setSelected(l2);
        } else {
            pm pmVar = this.J;
            if (pmVar != null) {
                Drawable drawable = pmVar.f[0];
                if (drawable instanceof rm) {
                    l = Long.valueOf(((rm) drawable).h());
                    n69Var.setSelected(l);
                }
            }
            l = null;
            n69Var.setSelected(l);
        }
        n69Var.setSaveState(3);
        n69Var.x(this.J, this.f);
        o69 o69Var = new o69(this, n69Var);
        this.n6 = o69Var;
        zhaVarArr[0] = o69Var;
        int[] iArr = new int[2];
        mu1 mu1Var3 = this.f;
        if (mu1Var3 != null) {
            mu1Var3.getLocationOnScreen(iArr);
        }
        zhaVarArr[0].showAsDropDown(this.fragmentView, b, M, 51);
        zhaVarArr[0].a();
    }

    public final void X1(int i) {
        boolean y0 = m0b.y0(this.R.getClosestTab());
        if (i == this.h7 && y0 == this.i7) {
            return;
        }
        this.h7 = i;
        this.i7 = y0;
        if (y0) {
            f71[] f71VarArr = this.F5;
            if (i > 0) {
                f71VarArr[0].i(on6.G(i, "HideStoriesFromAlbum", new Object[0]), true, true);
                return;
            } else {
                f71VarArr[0].i(this.E5, true, true);
                return;
            }
        }
        if (i > 0 || !ep7.s1(this.currentAccount).l5()) {
            this.F5[0].i(on6.G(i, "ArchiveStories", new Object[0]), true, true);
        } else {
            this.F5[0].i(this.D5, true, true);
        }
    }

    public final void X2(TLRPC.User user, String str, boolean z, boolean z2) {
        a2c.c(getParentActivity(), this.currentAccount, a(), user, str, z, z2, this.D0);
    }

    public final void X3() {
        int i = 0;
        this.R.z0.setReordering(false);
        s59 s59Var = this.R;
        hya hyaVar = s59Var.z0;
        if (s59Var.i1 != null && hyaVar != null) {
            boolean o0 = s59Var.o0();
            ArrayList arrayList = new ArrayList();
            ArrayList<Integer> tabIds = hyaVar.getTabIds();
            int size = tabIds.size();
            while (i < size) {
                Integer num = tabIds.get(i);
                i++;
                TLRPC.ProfileTab Y = m0b.Y(num.intValue(), o0);
                if (Y != null) {
                    arrayList.add(Y);
                }
            }
        }
        this.R.R1(true);
        this.H5.animate().translationY(cm.M(69.0f)).setDuration(180L).setInterpolator(i83.h).withEndAction(new wh6(this, (byte) 17)).start();
        d51.b0(this).Q(R.raw.contact_check, 36, "Tab order changed.").j();
    }

    /* JADX WARN: Code restructure failed: missing block: B:211:0x03cd, code lost:
    
        if (dg2.q0(r1, ep7.s1(r1).m4.f(r2.id, r13)) != false) goto L166;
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
    public final void Y1(boolean z) {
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
        fz5 fz5Var;
        r49 r49Var;
        boolean z16;
        boolean z17;
        boolean z18;
        long j;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar == null || this.W0 == null) {
            return;
        }
        Context context = aVar.getContext();
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.W0.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        }
        this.R0 = false;
        this.P0 = false;
        this.O0 = false;
        this.Q0 = false;
        this.D1 = false;
        boolean z19 = true;
        if (this.h1 == 0) {
            if (this.i1 != 0) {
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.i1));
                this.s1 = false;
                if (this.j1 == 0 && dg2.w(1, M0)) {
                    Z1(context);
                }
                if (dg2.T(M0)) {
                    if (this.t1) {
                        int i = this.currentAccount;
                        long j2 = this.j1;
                        if (!dg2.y(15, M0)) {
                            if (M0 != null && M0.forum) {
                            }
                        }
                        this.R0 = true;
                    } else if (dg2.N(M0) || (M0.megagroup && dg2.w(1, M0))) {
                        this.R0 = true;
                    }
                    if (this.y2 != null) {
                        if (dg2.w(14, M0) && this.y2.call == null) {
                            this.W0.e(15, R.drawable.msg_voicechat, (!M0.megagroup || M0.gigagroup) ? on6.M0(2131744428, null) : on6.M0(2131744426, null));
                            this.s1 = true;
                            if (!M0.megagroup || M0.gigagroup) {
                                z15 = false;
                                z12 = true;
                                chatFull2 = this.y2;
                                if ((!chatFull2.can_view_stats || chatFull2.can_view_revenue || chatFull2.can_view_stars_revenue || getMessagesController().O1().i(a())) && this.j1 == 0) {
                                    this.W0.e(19, R.drawable.msg_stats, on6.M0(2131744416, null));
                                }
                                bg2 g1 = getMessagesController().g1(this.i1, false, null);
                                this.P0 = g1 == null;
                                z11 = g1 == null || z15;
                            } else {
                                z15 = true;
                            }
                        } else {
                            z15 = false;
                        }
                        z12 = false;
                        chatFull2 = this.y2;
                        if (!chatFull2.can_view_stats) {
                        }
                        this.W0.e(19, R.drawable.msg_stats, on6.M0(2131744416, null));
                        bg2 g12 = getMessagesController().g1(this.i1, false, null);
                        this.P0 = g12 == null;
                        if (g12 == null) {
                        }
                    } else {
                        z11 = false;
                        z12 = false;
                    }
                    getMessagesController().O1();
                    if (M0 == null || !dg2.R(M0) || (!M0.creator && ((tL_chatAdminRights2 = M0.admin_rights) == null || !tL_chatAdminRights2.post_stories))) {
                        getMessagesController().O1();
                        if (M0 != null && dg2.R(M0) && (M0.creator || ((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.edit_stories))) {
                            this.W0.e(39, R.drawable.msg_archive, on6.M0(2131747416, null));
                        }
                        z13 = false;
                    } else {
                        this.W0.e(39, R.drawable.msg_archive, on6.M0(2131747416, null));
                        z13 = true;
                    }
                    if (!M0.megagroup) {
                        if (dg2.t0(M0)) {
                            this.W0.e(10, R.drawable.msg_share, on6.M0(2131752957, null));
                            z3 = !M0.creator;
                        } else {
                            z3 = false;
                        }
                        boolean z20 = g31.a;
                        if (getMessagesController().O3()) {
                            z14 = false;
                        } else {
                            afb.v(this.currentAccount, false).U();
                            this.W0.e(38, R.drawable.msg_gift_premium, on6.M0(2131746242, null));
                            g3b g3bVar = this.W0;
                            TLRPC.ChatFull chatFull3 = this.y2;
                            g3bVar.Q(38, chatFull3 != null && chatFull3.stargifts_available);
                            z14 = true;
                        }
                        TLRPC.ChatFull chatFull4 = this.y2;
                        if (chatFull4 == null || chatFull4.linked_chat_id == 0) {
                            z6 = false;
                        } else {
                            this.W0.e(22, R.drawable.msg_discussion, on6.M0(2131743074, null));
                            z6 = true;
                        }
                        if (this.j1 == 0) {
                            this.W0.e(14, R.drawable.msg_home, on6.M0(2131754383, null));
                        }
                        TLRPC.Chat chat = this.I2;
                        if (chat.creator) {
                            this.W0.a(-1);
                            this.W0.e(7, R.drawable.msg_leave, on6.M0(2131748686, null));
                            this.W0.e(45, R.drawable.msg_delete, on6.M0(2131752390, null)).c(j6c.k7, j6c.j7);
                        } else if (chat.left || chat.kicked) {
                            z8 = z14;
                            z7 = z12;
                            z4 = z13;
                            z19 = false;
                            z5 = z11;
                        } else {
                            this.W0.e(7, R.drawable.msg_leave, on6.M0(2131748686, null));
                        }
                        z8 = z14;
                        z7 = z12;
                        z4 = z13;
                        z19 = false;
                        z5 = z11;
                        z2 = true;
                        fz5Var = this.u0;
                        g3b g3bVar2 = this.W0;
                        if (fz5Var == null) {
                        }
                        if (I2()) {
                        }
                        if (this.h1 != 0) {
                            c8 e = this.W0.e(24, R.drawable.msg_report, on6.M0(2131745835, null));
                            int i2 = j6c.j7;
                            e.c(i2, i2);
                        }
                        if (z19) {
                            this.W0.e(31, R.drawable.msg_leave, on6.M0(2131748425, null));
                        }
                        if (!this.t2) {
                        }
                        this.O0 = this.P0;
                        r49Var = this.d0;
                        if (r49Var == null) {
                        }
                        p4(z);
                        A4(z16);
                    }
                    TLRPC.ChatFull chatFull5 = this.y2;
                    if (chatFull5 == null || !chatFull5.participants_hidden || dg2.N(M0)) {
                        this.D1 = true;
                        this.W0.e(17, R.drawable.msg_search, on6.M0(2131745361, null));
                    }
                    if (this.t1) {
                        int i3 = this.currentAccount;
                        long j3 = this.j1;
                        if (j3 != 1 && dg2.e(i3, M0, ep7.s1(i3).m4.f(M0.id, j3))) {
                            this.W0.e(23, R.drawable.msg_delete, on6.J0(1, "DeleteTopics"));
                        }
                    }
                    if (this.j1 == 0) {
                        this.W0.e(14, R.drawable.msg_home, on6.M0(2131754383, null));
                    }
                    if (M0.creator) {
                        this.W0.a(-1);
                        this.W0.e(7, R.drawable.msg_leave, on6.M0(2131748673, null));
                        this.W0.e(45, R.drawable.msg_delete, on6.M0(2131751489, null)).c(j6c.k7, j6c.j7);
                    } else if (M0.left || M0.kicked || this.t1) {
                        z7 = z12;
                        z4 = z13;
                        z3 = false;
                        z19 = false;
                        z6 = false;
                        z8 = false;
                        z5 = z11;
                    } else {
                        this.W0.e(7, R.drawable.msg_leave, on6.M0(2131748673, null));
                    }
                    z7 = z12;
                    z4 = z13;
                    z3 = false;
                    z19 = false;
                    z6 = false;
                    z8 = false;
                    z5 = z11;
                    z2 = true;
                    fz5Var = this.u0;
                    g3b g3bVar22 = this.W0;
                    if (fz5Var == null) {
                        g3bVar22.e(33, R.drawable.msg_openprofile, on6.M0(2131745140, null));
                        this.W0.e(21, R.drawable.msg_gallery, on6.M0(2131745533, null));
                        this.W0.e(35, R.drawable.msg_delete, on6.M0(2131751557, null));
                    } else {
                        g3bVar22.e(21, R.drawable.msg_gallery, on6.M0(2131745533, null));
                    }
                    if (I2()) {
                        this.W0.u(21);
                    }
                    if (this.h1 != 0 && !this.v2 && !this.v1) {
                        c8 e2 = this.W0.e(24, R.drawable.msg_report, on6.M0(2131745835, null));
                        int i22 = j6c.j7;
                        e2.c(i22, i22);
                    }
                    if (z19 && !this.v1) {
                        this.W0.e(31, R.drawable.msg_leave, on6.M0(2131748425, null));
                    }
                    if (!this.t2) {
                        this.W0.u(21);
                        this.W0.u(33);
                        this.W0.S(36);
                        this.W0.u(34);
                        this.W0.u(35);
                    }
                    this.O0 = this.P0;
                    r49Var = this.d0;
                    if (r49Var == null) {
                        r49Var.J = true;
                        r49Var.o(4, z3);
                        this.d0.o(5, this.P0);
                        this.d0.o(6, this.Q0);
                        this.d0.o(2, z6);
                        this.d0.o(9, z2);
                        this.d0.o(12, z4);
                        this.d0.o(10, z5);
                        this.d0.o(11, z7);
                        this.d0.o(3, z8);
                        z16 = false;
                        this.Q0 = false;
                        this.P0 = false;
                        if (!z6) {
                            if (this.t1) {
                                this.d0.o(0, true);
                            } else {
                                if (this.i1 != 0) {
                                    TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(this.i1));
                                    if (dg2.c0(M02) || dg2.n0(M02)) {
                                        z16 = false;
                                        this.d0.o(0, true);
                                    } else if (!dg2.T(M02)) {
                                        z16 = false;
                                        this.d0.o(0, true);
                                    }
                                }
                                z16 = false;
                            }
                        }
                        r49 r49Var2 = this.d0;
                        if (r49Var2.J) {
                            r49Var2.J = z16;
                            r49Var2.d();
                        }
                    } else {
                        z16 = false;
                    }
                    p4(z);
                    A4(z16);
                }
                if (this.y2 != null) {
                    if (dg2.w(14, M0) && this.y2.call == null) {
                        this.W0.e(15, R.drawable.msg_voicechat, on6.M0(2131744426, null));
                        this.s1 = true;
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    bg2 g13 = getMessagesController().g1(this.i1, false, null);
                    this.P0 = g13 != null;
                    if (g13 != null || z10) {
                        z9 = true;
                        if (dg2.w(1, M0)) {
                            this.R0 = true;
                        }
                        if (!dg2.k0(M0) && !dg2.l0(M0) && ((chatFull = this.y2) == null || !chatFull.participants_hidden || dg2.N(M0))) {
                            this.D1 = true;
                            this.W0.e(17, R.drawable.msg_search, on6.M0(2131745361, null));
                        }
                        if (this.j1 == 0) {
                            this.W0.e(14, R.drawable.msg_home, on6.M0(2131754383, null));
                        }
                        this.W0.e(7, R.drawable.msg_leave, on6.M0(2131751532, null));
                        z5 = z9;
                        z2 = true;
                        z3 = false;
                        z4 = false;
                    }
                }
                z9 = false;
                if (dg2.w(1, M0)) {
                }
                if (!dg2.k0(M0)) {
                    this.D1 = true;
                    this.W0.e(17, R.drawable.msg_search, on6.M0(2131745361, null));
                }
                if (this.j1 == 0) {
                }
                this.W0.e(7, R.drawable.msg_leave, on6.M0(2131751532, null));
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
            fz5Var = this.u0;
            g3b g3bVar222 = this.W0;
            if (fz5Var == null) {
            }
            if (I2()) {
            }
            if (this.h1 != 0) {
            }
            if (z19) {
            }
            if (!this.t2) {
            }
            this.O0 = this.P0;
            r49Var = this.d0;
            if (r49Var == null) {
            }
            p4(z);
            A4(z16);
        }
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.h1));
        if (X1 == null) {
            return;
        }
        if (muc.D(X1)) {
            if (this.v1) {
                r49 r49Var3 = this.d0;
                if (r49Var3 != null) {
                    this.R0 = !(r49Var3.I == 6);
                } else {
                    this.R0 = true;
                }
            }
            if (!this.M0) {
                this.W0.e(30, R.drawable.msg_edit, on6.M0(2131751237, null));
                if (this.u0 != null) {
                    this.W0.e(36, R.drawable.msg_addphoto, on6.M0(2131754385, null));
                }
            }
            this.Y0 = this.W0.e(40, R.drawable.menu_profile_colors, on6.M0(2131746286, null));
            d4();
            if (this.v1) {
                this.a1 = this.W0.e(43, R.drawable.menu_username_change, on6.M0(2131746226, null));
                this.Z0 = this.W0.e(42, R.drawable.msg_link2, on6.M0(2131746285, null));
                q4();
            }
            z17 = false;
            z18 = false;
        } else {
            if (X1.bot && X1.bot_can_edit) {
                this.R0 = true;
            }
            TLRPC.UserFull userFull = this.z2;
            if (userFull != null && userFull.phone_calls_available) {
                this.P0 = true;
                this.Q0 = userFull.video_calls_available;
            }
            if (!this.v2 && getContactsController().j0.get(Long.valueOf(this.h1)) != null) {
                if (this.H2 == null) {
                    Z1(context);
                }
                if (!TextUtils.isEmpty(X1.phone)) {
                    this.W0.e(3, R.drawable.msg_share, on6.M0(2131745059, null));
                }
                this.W0.e(2, R.drawable.msg_block, !this.n1 ? on6.M0(2131753679, null) : on6.M0(2131743433, null));
                this.W0.e(4, R.drawable.msg_edit, on6.M0(2131751241, null));
                this.W0.e(5, R.drawable.msg_delete, on6.M0(2131751511, null));
            } else if (ep7.K2(X1)) {
                if (this.n1) {
                    this.W0.e(2, R.drawable.msg_block, on6.M0(2131743433, null));
                }
                this.W0.e(14, R.drawable.msg_home, on6.M0(2131754383, null));
            } else if (a() != 489000) {
                if (this.H2 == null) {
                    Z1(context);
                }
                this.W0.e(14, R.drawable.msg_home, on6.M0(2131754383, null));
                boolean z21 = this.v2;
                g3b g3bVar3 = this.W0;
                if (z21) {
                    g3bVar3.e(10, R.drawable.msg_share, on6.M0(2131752957, null));
                    z17 = true;
                } else {
                    g3bVar3.e(1, R.drawable.msg_addcontact, on6.M0(2131754446, null));
                    z17 = false;
                }
                if (!TextUtils.isEmpty(X1.phone)) {
                    this.W0.e(3, R.drawable.msg_share, on6.M0(2131745059, null));
                }
                boolean z22 = this.v2;
                g3b g3bVar4 = this.W0;
                if (z22) {
                    g3bVar4.e(44, R.drawable.menu_privacy_policy, on6.M0(2131752988, null));
                    boolean F2 = F2();
                    g3b g3bVar5 = this.W0;
                    if (F2) {
                        g3bVar5.S(44);
                    } else {
                        g3bVar5.u(44);
                    }
                    c8 e3 = this.W0.e(24, R.drawable.msg_report, on6.M0(2131745835, null));
                    int i4 = j6c.j7;
                    e3.c(i4, i4);
                    boolean z23 = this.n1;
                    g3b g3bVar6 = this.W0;
                    if (z23) {
                        g3bVar6.e(2, R.drawable.msg_retry, on6.M0(2131752970, null));
                    } else {
                        g3bVar6.e(2, R.drawable.msg_block2, on6.M0(2131751533, null)).c(i4, i4);
                    }
                } else {
                    g3bVar4.e(2, R.drawable.msg_block, !this.n1 ? on6.M0(2131753679, null) : on6.M0(2131743433, null));
                }
                if (!muc.z(X1) && !this.v2 && this.H2 == null && !this.n1) {
                    j = this.h1;
                    if (j != 333000 && j != 777000 && j != 42777) {
                        boolean z24 = g31.a;
                        if (!X1.self || X1.bot || ep7.K2(X1) || getMessagesController().O3()) {
                            z18 = false;
                        } else {
                            afb.v(this.currentAccount, false).U();
                            this.W0.e(38, R.drawable.msg_gift_premium, on6.M0(2131746243, null));
                            z18 = true;
                        }
                        if (getMessagesController().q4.x0.f && !ep7.K2(X1) && !muc.C(X1.id)) {
                            this.W0.e(48, R.drawable.ic_gram, on6.M0(2131742512, null));
                        }
                        this.W0.e(20, R.drawable.msg_secret, on6.M0(2131744436, null));
                        g3b g3bVar7 = this.W0;
                        TL_account.RequirementToContact P2 = getMessagesController().P2(this.h1);
                        g3bVar7.Q(20, P2 != null || (P2 instanceof TL_account.requirementToContactEmpty));
                        if (this.z2 != null) {
                            this.W0.e(46, R.drawable.menu_share_off_24, on6.M0(2131751387, null));
                            this.W0.e(47, R.drawable.menu_share_on_24, on6.M0(2131751109, null));
                            TLRPC.UserFull userFull2 = this.z2;
                            boolean z25 = (userFull2.noforwards_my_enabled || userFull2.noforwards_peer_enabled) ? false : true;
                            this.W0.Q(46, z25);
                            this.W0.Q(47, !z25);
                        }
                        if (!this.v2 && getContactsController().j0.get(Long.valueOf(this.h1)) != null) {
                            this.W0.e(14, R.drawable.msg_home, on6.M0(2131754383, null));
                        }
                        z19 = false;
                    }
                }
                z18 = false;
                if (!this.v2) {
                    this.W0.e(14, R.drawable.msg_home, on6.M0(2131754383, null));
                }
                z19 = false;
            }
            z17 = false;
            if (!muc.z(X1)) {
                j = this.h1;
                if (j != 333000) {
                    boolean z242 = g31.a;
                    if (X1.self) {
                    }
                    z18 = false;
                    if (getMessagesController().q4.x0.f) {
                        this.W0.e(48, R.drawable.ic_gram, on6.M0(2131742512, null));
                    }
                    this.W0.e(20, R.drawable.msg_secret, on6.M0(2131744436, null));
                    g3b g3bVar72 = this.W0;
                    TL_account.RequirementToContact P22 = getMessagesController().P2(this.h1);
                    g3bVar72.Q(20, P22 != null || (P22 instanceof TL_account.requirementToContactEmpty));
                    if (this.z2 != null) {
                    }
                    if (!this.v2) {
                    }
                    z19 = false;
                }
            }
            z18 = false;
            if (!this.v2) {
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
        fz5Var = this.u0;
        g3b g3bVar2222 = this.W0;
        if (fz5Var == null) {
        }
        if (I2()) {
        }
        if (this.h1 != 0) {
        }
        if (z19) {
        }
        if (!this.t2) {
        }
        this.O0 = this.P0;
        r49Var = this.d0;
        if (r49Var == null) {
        }
        p4(z);
        A4(z16);
    }

    public final /* synthetic */ void Y2() {
        ep7.s1(this.currentAccount).j0(null);
        this.Y.I(0);
        this.Z.I(0);
    }

    public final void Y3() {
        if (!this.t2) {
            f69 f69Var = this.r;
            if (f69Var != null) {
                Object tag = f69Var.getTag();
                boolean z = tag instanceof Integer;
                f69 f69Var2 = this.r;
                if (z) {
                    f69Var2.setTextColor(N1(j6c.u0(((Integer) tag).intValue(), this.D0), Boolean.valueOf(this.N0[0])));
                } else {
                    f69Var2.setTextColor(N1(j6c.u0(j6c.v8, this.D0), Boolean.TRUE));
                }
            }
            Drawable drawable = this.x;
            if (drawable != null) {
                drawable.setColorFilter(this.I6 != null ? -1 : j6c.u0(j6c.ad, this.D0), PorterDuff.Mode.MULTIPLY);
            }
            oaa oaaVar = this.O;
            if (oaaVar != null) {
                oaaVar.b(j6c.u0(j6c.b8, this.D0));
            }
            mu1 mu1Var = this.f;
            if (mu1Var != null) {
                mu1Var.setTextColor(j6c.u0(j6c.ei, this.D0));
            }
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null) {
                aVar.J(this.I6 == null ? j6c.u0(j6c.p8, this.D0) : -1, false);
                this.actionBar.I(this.I6 != null ? 553648127 : j6c.u0(j6c.Z7, this.D0), false);
            }
        }
        e4();
        E4();
    }

    public final void Z1(Context context) {
        int i;
        this.d1 = new u80(context, this.W0.getPopupLayout().getSwipeBack(), new t59(this), false, 0, this.D0);
        if (this.l1 > 0 || this.h1 > 0) {
            int u0 = j6c.u0(j6c.h6, this.D0);
            u80 u80Var = this.d1;
            mi6 mi6Var = (mi6) u80Var.e;
            if (mi6Var != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) on6.M0(2131753834, null));
                spannableStringBuilder.append((CharSequence) "\n\n");
                spannableStringBuilder.append((CharSequence) cm.N2(on6.M0(2131753833, null), u0, new a00(u80Var, (byte) 7)));
                mi6Var.setText(spannableStringBuilder);
            }
        }
        TLRPC.UserFull userFull = this.z2;
        if (userFull == null) {
            TLRPC.ChatFull chatFull = this.y2;
            i = chatFull != null ? chatFull.ttl_period : 0;
        } else {
            i = userFull.ttl_period;
        }
        mbc a = mbc.a(i);
        this.w0 = a;
        this.c1 = this.W0.i(0, a, on6.M0(2131753832, null), (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.d1.b);
        this.W0.a(-1);
        a4();
    }

    public final void Z2(TLRPC.User user) {
        if (this.d4 >= 0) {
            if (this.Q4 == -1) {
                x4();
                this.d.f();
            } else {
                r4(false, false);
            }
        }
        if (this.Q4 == -1) {
            if (this.r2 || cm.R1()) {
                this.a.setPadding(0, v2(), 0, 0);
                this.n2.cancel();
                float[] fArr = this.q2;
                fArr[0] = 1.0f;
                fArr[1] = 0.0f;
                G3(1.0f);
                this.T1 = v2();
            } else {
                int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? cm.m : 0);
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.a.getMeasuredWidth(), TLObject.FLAG_30);
                int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(this.a.getMeasuredHeight(), 0);
                int i = 0;
                int i2 = 0;
                while (true) {
                    s79 s79Var = this.d;
                    if (i >= s79Var.f.R2) {
                        break;
                    }
                    co9 a = s79Var.a(null, s79Var.d(i));
                    View view = a.a;
                    this.d.t(a, i);
                    view.measure(makeMeasureSpec, makeMeasureSpec2);
                    i2 += view.getMeasuredHeight();
                    i++;
                }
                int max = Math.max(0, this.fragmentView.getMeasuredHeight() - ((v2() + i2) + currentActionBarHeight));
                u59 u59Var = this.a;
                u59Var.setPadding(0, u59Var.getPaddingTop(), 0, max);
            }
        }
        this.P.m(this.l1, user, 8);
    }

    public final void Z3() {
        la6 la6Var;
        if (this.d0 == null || this.r == null) {
            return;
        }
        int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? cm.m : 0);
        r49 r49Var = this.d0;
        boolean z = this.J1;
        r49Var.e = z;
        if (z && this.M1 == 2 && (la6Var = this.b0) != null) {
            this.d0.f = this.b0.getY() + (this.b0.getScaleY() * la6Var.getHeight());
            this.d0.setAlpha(this.W1);
            r49 r49Var2 = this.d0;
            float measuredWidth = this.a.getMeasuredWidth();
            r49Var2.x = cm.M(74.0f);
            r49Var2.setTranslationY(measuredWidth);
            r49Var2.invalidate();
        } else {
            r49Var.f = -1.0f;
            float f = currentActionBarHeight;
            float M = (this.T1 + f) - cm.M((this.O4 || this.P4) ? 25.0f : 0.0f);
            float min = Math.min(cm.M(74.0f), M - f);
            r49 r49Var3 = this.d0;
            r49Var3.x = min;
            r49Var3.setTranslationY(M - min);
            r49Var3.invalidate();
        }
        ImageView imageView = this.S0;
        if (imageView == null || imageView.getTag() == null) {
            return;
        }
        this.d0.getClass();
        if (this.S0.getVisibility() == 0) {
            this.S0.setVisibility(8);
        }
        if (this.S0.getTag() instanceof t7) {
            ((t7) this.S0.getTag()).setAlpha(1.0f);
        }
    }

    public final long a() {
        long j = this.l1;
        if (j != 0) {
            return j;
        }
        long j2 = this.h1;
        return j2 != 0 ? j2 : -this.i1;
    }

    public final void a2() {
        if (this.fragmentView == null || !this.Q6 || this.C2 == null || getParentActivity() == null) {
            return;
        }
        n89 n89Var = this.c7;
        if (n89Var != null) {
            n89Var.b(this.C2);
            this.c7.invalidate();
        } else {
            n89 n89Var2 = new n89(this, this.C2);
            this.c7 = n89Var2;
            ((FrameLayout) this.fragmentView).addView(n89Var2, zdf.e(-1, -1, 55));
        }
    }

    public final void a3(ValueAnimator valueAnimator, float f, boolean z) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.Y1 = floatValue;
        float f2 = (floatValue - 0.5f) / 0.5f;
        float f3 = (0.5f - floatValue) / 0.5f;
        if (f2 < 0.0f) {
            f2 = 0.0f;
        }
        if (f3 < 0.0f) {
            f3 = 0.0f;
        }
        float f4 = -f;
        this.X1 = (int) ((1.0f - floatValue) * f4);
        this.b.setTranslationY(floatValue * f);
        this.S.setTranslationY(f * this.Y1);
        this.a.setTranslationY((1.0f - this.Y1) * f4);
        this.a.setScaleX(1.0f - ((1.0f - this.Y1) * 0.01f));
        this.a.setScaleY(1.0f - ((1.0f - this.Y1) * 0.01f));
        this.a.setAlpha(this.Y1);
        g3(true);
        this.a.setAlpha(f2);
        this.b.setAlpha(1.0f - this.Y1);
        this.b.setScaleX((this.Y1 * 0.05f) + 1.0f);
        this.b.setScaleY((this.Y1 * 0.05f) + 1.0f);
        this.S.setAlpha(1.0f - f2);
        this.b0.setAlpha(f2);
        this.i0.setAlpha(f2);
        g69 g69Var = this.y0;
        if (g69Var != null) {
            g69Var.setAlpha(f2);
        }
        this.f.setAlpha(f2);
        this.r.setAlpha(this.r6 ? 0.0f : f2);
        this.X0.getSearchField().setAlpha(f3);
        if (z && this.Y1 < 0.7f) {
            g3b g3bVar = this.X0;
            if (g3bVar.J.getWidth() != 0 && !g3bVar.e.isFocused()) {
                g3bVar.e.requestFocus();
                cm.H3(g3bVar.e);
            }
        }
        this.X0.getSearchContainer().setVisibility(this.Y1 < 0.5f ? 0 : 8);
        int i = this.Y1 > 0.5f ? 0 : 8;
        g3b g3bVar2 = this.W0;
        if (g3bVar2 != null) {
            g3bVar2.setVisibility(i);
            this.W0.setAlpha(f2);
        }
        this.X0.setVisibility(i);
        this.actionBar.E(this.Y1 < 0.5f);
        g3b g3bVar3 = this.W0;
        if (g3bVar3 != null) {
            g3bVar3.setAlpha(f2);
        }
        this.X0.setAlpha(f2);
        this.g1.invalidate();
        this.fragmentView.invalidate();
    }

    public final void a4() {
        if (this.c1 == null || this.d1 == null) {
            return;
        }
        TLRPC.UserFull userFull = this.z2;
        int i = (userFull == null && this.y2 == null) ? 0 : userFull != null ? userFull.ttl_period : this.y2.ttl_period;
        this.w0.b(i);
        this.d1.u(i);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(j6c.g6));
        hashSet.add(Integer.valueOf(j6c.t6));
        hashSet.add(Integer.valueOf(j6c.Y6));
        hashSet.add(Integer.valueOf(j6c.Z6));
        hashSet.add(Integer.valueOf(j6c.F6));
        hashSet.add(Integer.valueOf(j6c.E6));
        hashSet.add(Integer.valueOf(j6c.D6));
        hashSet.add(Integer.valueOf(j6c.qj));
        hashSet.add(Integer.valueOf(j6c.pj));
        hashSet.add(Integer.valueOf(j6c.oj));
        hashSet.add(Integer.valueOf(j6c.O7));
        hashSet.add(Integer.valueOf(j6c.N7));
        hashSet.add(Integer.valueOf(j6c.M7));
        hashSet.add(Integer.valueOf(j6c.L7));
        hashSet.add(Integer.valueOf(j6c.K7));
        hashSet.add(Integer.valueOf(j6c.J7));
        hashSet.add(Integer.valueOf(j6c.I7));
        hashSet.add(Integer.valueOf(j6c.D7));
        hashSet.add(Integer.valueOf(j6c.di));
        hashSet.add(Integer.valueOf(j6c.C6));
        hashSet.add(Integer.valueOf(j6c.c6));
        hashSet.add(Integer.valueOf(j6c.b8));
        hashSet.add(Integer.valueOf(j6c.ki));
        hashSet.add(Integer.valueOf(j6c.ei));
        hashSet.add(Integer.valueOf(j6c.ad));
        hashSet.add(Integer.valueOf(j6c.Z7));
    }

    @Override // ez5
    public final void b0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        cm.f3(new hk1((org.telegram.ui.ActionBar.e) this, inputFile, inputFile2, videoSize, photoSize2, photoSize, d, str, (byte) 5));
    }

    public final void b2(Context context) {
        z2b z2bVar = this.simpleActionBar;
        if (z2bVar != null) {
            cm.E2(z2bVar);
        }
        t69 t69Var = new t69(this, context, this.D0);
        this.simpleActionBar = t69Var;
        t69Var.setTitlesAlpha(0.0f);
        if (!this.u5 && !this.M0 && this.M1 != 0 && this.P1 && !this.Q1) {
            this.simpleActionBar.setAlpha(0.0f);
        }
        this.simpleActionBar.setOccupyStatusBar(this.actionBar.getOccupyStatusBar());
        this.simpleActionBar.setMenuOverlayProvider(new rh0(this, (byte) 5));
        boolean z = this.M0;
        z2b z2bVar2 = this.simpleActionBar;
        if (z) {
            z2bVar2.setBackButtonImage(R.drawable.outline_header_qr_24);
            this.simpleActionBar.setBackButtonContentDescription(on6.M0(2131746106, null));
        } else {
            z2bVar2.setBackButtonImage(R.drawable.ic_ab_back);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new h39(this, (byte) 4));
        if (this.M0) {
            return;
        }
        View backButton = this.simpleActionBar.getBackButton();
        backButton.setOnLongClickListener(new u0(this, backButton, (byte) 9));
    }

    public final void b3() {
        xh7.b(getParentActivity(), this.currentAccount, a(), true, null, new wh6(this, (byte) 18), this.D0);
    }

    public final void b4() {
        if (this.B5 != null) {
            s59 s59Var = this.R;
            boolean z = ((s59Var == null || !s59Var.isAttachedToWindow()) ? (float) cm.M(72.0f) : ((float) cm.M(232.0f)) - (((float) this.a.getMeasuredHeight()) - this.R.getY())) <= 0.0f;
            fo0 fo0Var = this.m6;
            fo0Var.a(z, true);
            float f = fo0Var.e;
            this.B5.setTranslationY(cm.X1(f, cm.M(60.0f), 0));
            this.B5.setAlpha(f);
            this.B5.setVisibility(f <= 0.0f ? 4 : 0);
            w41 w41Var = w41.x;
            if (w41Var != null) {
                w41Var.l();
            }
        }
    }

    @Override // aza
    public final void c0() {
        int i;
        int i2;
        s59 s59Var = this.R;
        if (s59Var == null || this.r == null) {
            return;
        }
        int closestTab = s59Var.getClosestTab();
        int[] iArr = this.U.c;
        if (closestTab == 0) {
            if (iArr[7] <= 0 && iArr[6] <= 0) {
                int i3 = iArr[0];
                if (i3 <= 0) {
                    P3(on6.M0(2131745007, null));
                    return;
                } else {
                    P3(on6.G(i3, "Media", new Object[0]));
                    return;
                }
            }
            if (this.R.getPhotosVideosTypeFilter() == 1 || iArr[7] <= 0) {
                P3(on6.G(iArr[6], "Photos", new Object[0]));
                return;
            }
            if (this.R.getPhotosVideosTypeFilter() == 2 || (i2 = iArr[6]) <= 0) {
                P3(on6.G(iArr[7], "Videos", new Object[0]));
                return;
            }
            P3(on6.G(i2, "Photos", new Object[0]) + ", " + on6.G(iArr[7], "Videos", new Object[0]));
            return;
        }
        if (closestTab == 1) {
            int i4 = iArr[1];
            if (i4 <= 0) {
                P3(on6.M0(2131750785, null));
                return;
            } else {
                P3(on6.G(i4, "Files", new Object[0]));
                return;
            }
        }
        if (closestTab == 2) {
            int i5 = iArr[2];
            if (i5 <= 0) {
                P3(on6.M0(2131743042, null));
                return;
            } else {
                P3(on6.G(i5, "Voice", new Object[0]));
                return;
            }
        }
        if (closestTab == 3) {
            int i6 = iArr[3];
            if (i6 <= 0) {
                P3(on6.M0(2131745009, null));
                return;
            } else {
                P3(on6.G(i6, "Links", new Object[0]));
                return;
            }
        }
        if (closestTab == 4) {
            int i7 = iArr[4];
            if (i7 <= 0) {
                P3(on6.M0(2131747994, null));
                return;
            } else {
                P3(on6.G(i7, "MusicFiles", new Object[0]));
                return;
            }
        }
        if (closestTab == 5) {
            int i8 = iArr[5];
            if (i8 <= 0) {
                P3(on6.M0(2131754875, null));
                return;
            } else {
                P3(on6.G(i8, "GIFs", new Object[0]));
                return;
            }
        }
        if (closestTab == 6) {
            P3(on6.G(this.z2.common_chats_count, "CommonGroups", new Object[0]));
            return;
        }
        if (closestTab == 7) {
            P3(this.r.getText());
            return;
        }
        if (closestTab == 8 || m0b.y0(closestTab)) {
            boolean z = this.v2;
            s59 s59Var2 = this.R;
            if (z) {
                P3(s59Var2.O(false));
                return;
            } else if (s59Var2.W(closestTab) > 0) {
                P3(on6.G(this.R.W(closestTab), "ProfileStoriesCount", new Object[0]));
                return;
            } else {
                P3(on6.M0(2131746231, null));
                return;
            }
        }
        if (closestTab == 13) {
            P3(this.R.O(true));
            return;
        }
        if (closestTab == 9) {
            P3(on6.G(this.R.W(closestTab), "ProfileStoriesArchiveCount", new Object[0]));
            return;
        }
        if (closestTab == 10) {
            fo7 L0 = ep7.s1(this.currentAccount).L0(a());
            P3(on6.G(L0 == null ? 0 : L0.b.size() + L0.c, this.v2 ? "Bots" : "Channels", new Object[0]));
            return;
        }
        if (closestTab != 12) {
            if (closestTab == 14) {
                mxa mxaVar = this.R.O;
                P3(on6.H(',', "ProfileGiftsCount", mxaVar != null ? mxaVar.getGiftsCount() : 0));
                return;
            } else {
                if (closestTab == 15) {
                    int i9 = iArr[8];
                    if (i9 <= 0) {
                        P3(on6.M0(2131745001, null));
                        return;
                    } else {
                        P3(on6.H(',', "ProfilePollsCount", i9));
                        return;
                    }
                }
                return;
            }
        }
        caa F1 = getMessagesController().F1();
        long a = a();
        ArrayList arrayList = F1.j;
        int i10 = 0;
        while (true) {
            if (i10 >= arrayList.size()) {
                i = 0;
                break;
            }
            baa baaVar = (baa) arrayList.get(i10);
            if (baaVar.a == a) {
                i = baaVar.e;
                break;
            }
            i10++;
        }
        P3(on6.G(Math.max(1, i), "SavedMessagesCount", new Object[0]));
    }

    public final void c3(TLRPC.EmojiStatus emojiStatus, TLRPC.User user, mu1 mu1Var) {
        qy5 b;
        String str;
        if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            l21.u(getParentActivity(), "https://" + getMessagesController().S2 + "/nft/" + ((TLRPC.TL_emojiStatusCollectible) emojiStatus).slug);
            return;
        }
        z09 z09Var = new z09(this, this.currentAccount, user, null, null, this.D0);
        mu1Var.getLocationOnScreen(new int[2]);
        z09Var.p2 = mu1Var.m0;
        z09Var.q2 = mu1Var.n0;
        z09Var.t2 = mu1Var.getScaleX();
        z09Var.r2 = mu1Var.getLeft();
        z09Var.s2 = mu1Var.getTop();
        z09Var.u2 = mu1Var;
        Drawable rightDrawable = mu1Var.getRightDrawable();
        pm pmVar = this.J;
        if (rightDrawable == pmVar && pmVar != null) {
            Drawable drawable = pmVar.f[0];
            if (drawable instanceof rm) {
                z09Var.t2 *= 0.98f;
                TLRPC.Document document = ((rm) drawable).e;
                if (document != null) {
                    xf0 xf0Var = new xf0(getParentActivity());
                    oyb d = av3.d(document.thumbs, j6c.g6, 0.2f, false);
                    TLRPC.PhotoSize x = kj4.x(document.thumbs, 90, false, null, false);
                    if ("video/webm".equals(document.mime_type)) {
                        b = qy5.b(document);
                        if (d != null) {
                            d.d = 512;
                            d.e = 512;
                        }
                        str = "160_160_g";
                    } else {
                        if (d != null && ug7.P2(document, false)) {
                            d.d = 512;
                            d.e = 512;
                        }
                        b = qy5.b(document);
                        str = "160_160";
                    }
                    qy5 qy5Var = b;
                    String str2 = str;
                    xf0Var.setLayerNum(7);
                    xf0Var.setRoundRadius(cm.M(4.0f));
                    xf0Var.k(qy5Var, str2, qy5.c(x, document), "140_140", d, document);
                    if (((rm) this.J.f[0]).c()) {
                        xf0Var.setColorFilter(new PorterDuffColorFilter(j6c.u0(j6c.p6, this.D0), PorterDuff.Mode.SRC_IN));
                        z09Var.w2 = ug7.j1(document);
                    } else {
                        z09Var.w2 = ug7.j1(document);
                    }
                    z09Var.v2 = xf0Var;
                    z09Var.y2 = true;
                }
            }
        }
        showDialog(z09Var);
    }

    public final void c4() {
        pr5 pr5Var = this.d7;
        if (pr5Var != null) {
            pr5Var.q(0.0f, (this.f.getScaleX() * this.f.getRightDrawableX()) + this.f.getX() + (-pr5Var.getPaddingLeft()));
            float V1 = cm.V1(this.p2, this.q2);
            this.d7.setTranslationY(((this.f.getY() + (-r2.getPaddingBottom())) - cm.M(24.0f)) + cm.X1(V1, cm.M(6.0f), -cm.M(12.0f)));
            this.d7.i(lq2.f(V1, this.e7, 1342177280));
            boolean z = this.T1 >= ((float) cm.M(82.0f));
            Boolean bool = this.f7;
            if (bool == null || bool.booleanValue() != z) {
                ViewPropertyAnimator animate = this.d7.animate();
                this.f7 = Boolean.valueOf(z);
                wz8.u(animate.alpha(z ? 1.0f : 0.0f), i83.g, 200L);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        if (this.R.z0()) {
            return super.canBeginSlide();
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void clearViews() {
        this.I6 = null;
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
        aw5 aw5Var;
        aw5 aw5Var2;
        LaunchActivity launchActivity;
        xw1 xw1Var;
        a54 a54Var;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        org.telegram.ui.ActionBar.e lastFragment = this.parentLayout.getLastFragment();
        if ((lastFragment instanceof zw1) && (xw1Var = ((zw1) lastFragment).Ka) != null && (a54Var = xw1Var.f) != null) {
            if (a54Var != null) {
                TLRPC.ChatTheme chatTheme = a54Var.d;
                if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
                    TL_stars.StarGift starGift = ((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                    }
                }
                tL_starGiftUnique = null;
            }
            this.D0 = lastFragment.getResourceProvider();
        }
        o30 o30Var = new o30(this, context, this.D0, (byte) 5);
        boolean z = true;
        o30Var.setForceSkipTouches(true);
        o30Var.setBackgroundColor(0);
        o30Var.I(this.I6 != null ? 553648127 : j6c.u0(j6c.Z7, this.D0), false);
        int i = j6c.p8;
        o30Var.J(j6c.u0(i, this.D0), false);
        o30Var.J(j6c.u0(i, this.D0), true);
        o30Var.setCastShadows(false);
        o30Var.setAddToContainer(false);
        o30Var.setClipContent(true);
        if (!this.M0 && (((aw5Var = this.parentLayout) == null || !((ActionBarLayout) aw5Var).b) && ((cm.R1() || this.inBubbleMode) && (!cm.R1() || this.inBubbleMode || (aw5Var2 = this.parentLayout) == null || (launchActivity = LaunchActivity.L1) == null || aw5Var2 != launchActivity.u0)))) {
            z = false;
        }
        o30Var.setOccupyStatusBar(z);
        if (!this.M0) {
            o30Var.setBackButtonDrawable(new af0(false));
            o30Var.getBackButton().setTranslationX(cm.M(2.0f));
            ImageView backButton = o30Var.getBackButton();
            backButton.setOnLongClickListener(new u0(this, backButton, (byte) 8));
            return o30Var;
        }
        o30Var.setBackButtonDrawable(new af0(false));
        o30Var.getBackButton().setTranslationX(cm.M(2.0f));
        o30Var.e.setContentDescription(on6.M0(2131746106, null));
        o30Var.e.setImageResource(R.drawable.outline_header_qr_24);
        o30Var.e.setColorFilter(j6c.u0(i, this.D0), PorterDuff.Mode.SRC_IN);
        o30Var.e.setOnClickListener(new z49(this, (byte) 4));
        return o30Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0035, code lost:
    
        if (r4 != null) goto L17;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v286, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v291 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2, types: [boolean, byte, int] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v28, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r9v29 */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        jn0 jn0Var;
        int i;
        TLRPC.UserFull userFull;
        TLRPC.ChatFull chatFull;
        ?? r13;
        TLRPC.Document document;
        int i2;
        Object obj;
        f6c f6cVar;
        byte b;
        ?? r9;
        int i3;
        TLRPC.UserFull userFull2;
        TLRPC.ChatParticipants chatParticipants;
        xw1 xw1Var;
        a54 a54Var;
        j6c.U(context);
        ?? r0 = 0;
        j6c.G(context, false);
        org.telegram.ui.ActionBar.e lastFragment = this.parentLayout.getLastFragment();
        StateListAnimator stateListAnimator = null;
        if ((lastFragment instanceof zw1) && (xw1Var = ((zw1) lastFragment).Ka) != null && (a54Var = xw1Var.f) != null) {
            if (a54Var != null) {
                TLRPC.ChatTheme chatTheme = a54Var.d;
                if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
                    TL_stars.StarGift starGift = ((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift;
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = starGift instanceof TL_stars.TL_starGiftUnique ? (TL_stars.TL_starGiftUnique) starGift : null;
                }
            }
            this.D0 = lastFragment.getResourceProvider();
        }
        this.X1 = 0;
        this.Y1 = 1.0f;
        this.a2 = false;
        this.hasOwnBackground = true;
        this.T1 = v2();
        this.actionBar.setActionBarMenuOnItemClick(new z69(this, context));
        s59 s59Var = this.R;
        if (s59Var != null) {
            s59Var.Q0();
        }
        long j = this.l1;
        if (j == 0) {
            j = this.h1;
            if (j == 0) {
                j = -this.i1;
            }
        }
        this.fragmentView = new b79(this, context);
        s3d s3dVar = new s3d(this.fragmentView);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        jn0 jn0Var2 = this.n7;
        jn0Var2.e(s3dVar, viewGroup);
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        if (this.v1) {
            this.B5 = new FrameLayout(context);
            this.C5 = new FrameLayout[2];
            this.F5 = new f71[2];
            this.h6 = new d79[2];
            int i4 = 0;
            for (int i5 = 2; i4 < i5; i5 = 2) {
                d79[] d79VarArr = this.h6;
                d79 d79Var = new d79(context);
                d79VarArr[i4] = d79Var;
                hn0 b2 = getBaseSimpleGlass().c.b(d79Var, new an0(j6c.X5, this.D0));
                b2.r(cm.M(8.0f));
                b2.s(cm.M(22.0f));
                d79Var.setBackground(b2);
                this.C5[i4] = new FrameLayout(context);
                this.F5[i4] = new f71(context, this.D0);
                this.F5[i4].setRoundRadius(cm.M(19.0f));
                this.F5[i4].setUseWrapContent(true);
                this.F5[i4].setPadding(cm.M(16.0f), r0, cm.M(16.0f), r0);
                if (i4 == 0) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
                    this.D5 = spannableStringBuilder;
                    spannableStringBuilder.setSpan(new mq2(R.drawable.filled_premium_camera), r0, 1, 33);
                    this.D5.append((CharSequence) "  ").append((CharSequence) on6.L0(2131744333));
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("c");
                    this.E5 = spannableStringBuilder2;
                    spannableStringBuilder2.setSpan(new mq2(R.drawable.filled_add_album), r0, 1, 33);
                    this.E5.append((CharSequence) "  ").append((CharSequence) on6.L0(2131744328));
                    this.F5[i4].h(this.D5, r0);
                } else {
                    this.F5[i4].h(on6.L0(2131744007), r0);
                }
                d79Var.setOnClickListener(new v0(this, i4, (byte) 21));
                nkf.b(d79Var, 0.02f, 1.2f);
                this.F5[i4].setStateListAnimator(stateListAnimator);
                d79Var.addView(this.F5[i4], zdf.e(-2, -1, 17));
                this.C5[i4].addView(d79Var, zdf.e(-2, 60, 1));
                this.B5.addView(this.C5[i4], zdf.e(-1, -1, 87));
                if (i4 == 1 || !getMessagesController().l5()) {
                    H3(this.C5[i4], 1.0f);
                }
                i4++;
                r0 = 0;
                stateListAnimator = null;
            }
        }
        TLRPC.ChatFull chatFull2 = this.y2;
        ArrayList arrayList = (chatFull2 == null || (chatParticipants = chatFull2.participants) == null || chatParticipants.participants.size() <= 5) ? null : this.G2;
        if (this.A1) {
            jn0Var = jn0Var2;
            i = 6;
        } else if (this.w1 && (((userFull = this.z2) != null && userFull.stargifts_count > 0) || ((chatFull = this.y2) != null && chatFull.stargifts_count > 0))) {
            this.z1 = true;
            jn0Var = jn0Var2;
            i = 14;
        } else if (this.u1) {
            jn0Var = jn0Var2;
            i = 10;
        } else {
            jn0Var = jn0Var2;
            i = arrayList != null ? 7 : -1;
        }
        b2(context);
        jn0 jn0Var3 = jn0Var;
        e0b e0bVar = this.U;
        TLRPC.UserFull userFull3 = this.z2;
        long j2 = j;
        s59 s59Var2 = new s59(this, context, j2, e0bVar, userFull3 != null ? userFull3.common_chats_count : 0, this.G2, this.y2, userFull3, i, this.B1, this, this, this.R5, getBaseSimpleGlass().c);
        this.R = s59Var2;
        s59Var2.setLayoutParams(new on9(-1, -1));
        byte b3 = 4;
        byte b4 = 3;
        if (this.h1 == 0 || this.u0 == null || this.v1) {
            this.f0 = new ta9(context);
            j89 j89Var = new j89(context);
            this.g0 = j89Var;
            this.f0.setTrailingView(j89Var);
            q89 q89Var = this.i6;
            if (q89Var != null) {
                this.f0.setGlassFactory(q89Var.c);
            }
            this.g0.setOnClickListener(new z49(this, (byte) 2));
            this.f0.setColor(this.I6);
            TLRPC.UserFull userFull4 = this.z2;
            if (userFull4 != null && (document = userFull4.saved_music) != null) {
                this.f0.setMusicDocument(document);
            }
            this.f0.setOnClickListener(new z49(this, b4));
            this.d0 = new r49(context, cm.M(74.0f));
            F3();
            r13 = 0;
            t4(false);
            this.d0.setOnActionClickListener(new s49(this, b3));
        } else {
            r13 = 0;
        }
        f3b C = this.simpleActionBar.C();
        if (this.h1 == getUserConfig().n && !this.v1 && gz2.r(this.currentAccount).v(7) == null) {
            gz2.r(this.currentAccount).C();
        }
        byte b5 = 20;
        if (this.u0 != null && !this.v1) {
            g3b a = C.a(32, R.drawable.outline_header_search);
            a.M();
            a.K(new i30(this, b5));
            this.X0 = a;
            a.setContentDescription(on6.L0(2131745363));
            this.X0.setSearchFieldHint(on6.L0(2131745363));
            this.R.getSearchItem().setVisibility(8);
            if (this.R.getSearchOptionsItem() != null) {
                this.R.getSearchOptionsItem().setVisibility(8);
            }
            if (this.R.getSaveItem() != null) {
                this.R.getSaveItem().setVisibility(8);
            }
            if (this.q1) {
                this.X0.setVisibility(8);
            }
        }
        g3b a2 = C.a(16, R.drawable.profile_video);
        this.U0 = a2;
        a2.setContentDescription(on6.L0(2131743133));
        if (this.i1 != 0) {
            this.T0 = C.a(15, R.drawable.msg_voicechat2);
            boolean W = dg2.W(this.I2);
            g3b g3bVar = this.T0;
            if (W) {
                g3bVar.setContentDescription(on6.L0(2131742965));
            } else {
                g3bVar.setContentDescription(on6.L0(2131742824));
            }
        } else {
            g3b a3 = C.a(15, R.drawable.call);
            this.T0 = a3;
            a3.setContentDescription(on6.L0(2131752609));
        }
        if (this.v1) {
            g3b a4 = C.a(41, R.drawable.group_edit_profile);
            this.V0 = a4;
            a4.setContentDescription(on6.L0(2131751294));
        } else {
            g3b a5 = C.a(12, R.drawable.group_edit_profile);
            this.V0 = a5;
            a5.setContentDescription(on6.L0(2131751294));
        }
        g3b a6 = C.a(10, R.drawable.ic_ab_other);
        this.W0 = a6;
        a6.setSubMenuDelegate(new t59(this));
        ImageView imageView = new ImageView(context);
        this.b1 = imageView;
        m7c.s(imageView, j6c.p8, this.D0, PorterDuff.Mode.MULTIPLY);
        cm.T3(0.8f, this.b1, r13, r13);
        this.b1.setImageResource(R.drawable.msg_mini_autodelete_timer);
        this.W0.addView(this.b1, zdf.d(12, 12.0f, 19, 8.0f, 2.0f, 0.0f, 0.0f));
        this.W0.setContentDescription(on6.L0(2131754834));
        this.W0.L(jn0Var3, pfe.h(this.resourceProvider));
        if (this.a == null || this.u0 == null) {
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
        Y1(r13);
        this.d = new s79(this, context);
        this.e = new e89(this, context);
        ld0 ld0Var = new ld0();
        this.t0 = ld0Var;
        ld0Var.p = 2.3809524f;
        byte b6 = 1;
        ld0Var.l = true;
        this.fragmentView.setWillNotDraw(r13);
        b79 b79Var = (b79) this.fragmentView;
        this.v5 = b79Var;
        b79Var.setClipChildren(r13);
        u59 u59Var = new u59(this, context, this.D0);
        this.a = u59Var;
        u59Var.setLegacySections(r13);
        this.a.y1();
        u59 u59Var2 = this.a;
        u59Var2.getClass();
        u59Var2.setSectionsOverscanTop(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + cm.m);
        this.a.setSectionsBackgroundDrawer(new s49(this, (byte) 5));
        this.a.setVerticalScrollBarEnabled(r13);
        f2d f2dVar = new f2d(this.a, (ViewGroup) this.fragmentView, new nn5(this, (byte) 1));
        f2dVar.h = true;
        v59 v59Var = new v59(this);
        this.a.setItemAnimator(v59Var);
        v59Var.e = (short) 320;
        v59Var.d = (short) 320;
        v59Var.c = (short) 320;
        v59Var.m = r13;
        v59Var.C = r13;
        i83 i83Var = i83.h;
        v59Var.o(i83Var);
        this.a.setClipToPadding(r13);
        this.a.setClipChildren(r13);
        this.a.setHideIfEmpty(r13);
        w59 w59Var = new w59(this);
        this.c = w59Var;
        w59Var.i1(1);
        w59 w59Var2 = this.c;
        w59Var2.r = r13;
        this.a.setLayoutManager(w59Var2);
        this.a.setGlowColor(r13);
        this.a.setAdapter(this.d);
        frameLayout.addView(this.a, zdf.e(-1, -1, 51));
        this.a.setOnItemClickListener(new mu0((Object) this, (Object) context, j2, (byte) 6));
        this.a.setOnItemLongClickListener(new z59(this, context));
        if (this.u1 || this.w1 || this.A1) {
            x4();
            N();
            this.O6 = true;
            this.M6 = this.Q4;
            this.N6 = r13;
        }
        if (this.X0 != null) {
            bn9 bn9Var = new bn9(context);
            this.b = bn9Var;
            bn9Var.setVerticalScrollBarEnabled(r13);
            this.b.setLayoutManager(new ug6(1, r13));
            m7c.H(this.b, j6c.Y7, this.D0);
            this.b.setAdapter(this.e);
            f6cVar = null;
            this.b.setItemAnimator(null);
            this.b.setVisibility(8);
            this.b.setLayoutAnimation(null);
            m7c.h(j6c.X5, this.D0, this.b);
            frameLayout.addView(this.b, zdf.e(-1, -1, 51));
            this.b.setOnItemClickListener(new qo4(this, (byte) 27));
            this.b.setOnItemLongClickListener(new s49(this, (byte) 6));
            this.b.setOnScrollListener(new a69(this, r13));
            this.b.w1(1, true);
            rkb rkbVar = new rkb(context);
            this.S = rkbVar;
            rkbVar.setAnimateLayoutChange(true);
            this.S.e.setVisibility(8);
            this.S.setVisibility(8);
            frameLayout.addView(this.S);
            this.e.H();
        } else {
            f6cVar = null;
        }
        if (this.H1 != 0) {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.H1));
            if (this.K2 == null) {
                TLRPC.TL_channels_getParticipant tL_channels_getParticipant = new TLRPC.TL_channels_getParticipant();
                tL_channels_getParticipant.channel = ep7.i1(M0);
                tL_channels_getParticipant.participant = getMessagesController().j1(this.h1);
                getConnectionsManager().sendRequest(tL_channels_getParticipant, new f59(this, (byte) 4));
            }
            b6 b6Var = new b6(context, (byte) 29);
            b6Var.setWillNotDraw(r13);
            b6Var.setPadding(r13, r13, r13, cm.n);
            frameLayout.addView(b6Var, zdf.a(-1.0f, (cm.n / cm.p) + 51.0f, 83));
            b6Var.setOnClickListener(new g59(this, M0, b6));
            TextView textView = new TextView(context);
            m7c.X(textView, j6c.j7, this.D0);
            textView.setTextSize(1, 15.0f);
            b = 17;
            textView.setGravity(17);
            textView.setTypeface(cm.o());
            textView.setText(on6.L0(2131753714));
            b6Var.addView(textView, zdf.d(-2, -2.0f, 17, 0.0f, 1.0f, 0.0f, 0.0f));
            this.a.setPadding(r13, v2(), r13, cm.M(48.0f));
            this.a.setBottomGlowOffset(cm.M(48.0f));
        } else {
            b = 17;
            this.a.setPadding(r13, v2(), r13, r13);
        }
        h89 h89Var = new h89(this, context);
        this.g1 = h89Var;
        h89Var.a(this.I6, r13);
        this.g1.setBackgroundColor(getThemedColor(j6c.U6));
        frameLayout.addView(this.g1);
        zn znVar = new zn(context);
        this.h0 = znVar;
        znVar.setPivotX(cm.M(30.0f));
        this.h0.setPivotY(cm.M(30.0f));
        this.b0 = new la6(b, context, this);
        this.c0 = new gfa((byte) 24, context, (Object) this);
        ImageReceiver imageReceiver = new ImageReceiver(this.c0);
        this.A5 = imageReceiver;
        imageReceiver.p0(cm.M(11.0f));
        cm.T3(1.0f, this.c0, true, r13);
        this.c0.setClipChildren(r13);
        frameLayout.addView(this.c0, zdf.d(-1, -1.0f, 8388611, 0.0f, 0.0f, 0.0f, 0.0f));
        this.b0.setPivotX(0.0f);
        this.b0.setPivotY(0.0f);
        ka9 ka9Var = new ka9(context);
        this.x0 = ka9Var;
        ka9Var.addView(this.b0, zdf.e(100, 100, 51));
        this.c0.addView(this.x0, zdf.c(-1.0f, -1));
        d69 d69Var = new d69(context);
        this.i0 = d69Var;
        d69Var.v(l2());
        this.i0.getImageReceiver().A0 = true;
        this.i0.setRoundRadiusForExpand(D2());
        this.i0.setPivotX(0.0f);
        this.i0.setPivotY(0.0f);
        this.b0.addView(this.i0, zdf.c(-1.0f, -1));
        this.i0.setOnClickListener(new z49(this, (byte) 9));
        this.i0.setHasStories(f3());
        this.i0.setOnLongClickListener(new au(this, (byte) 12));
        bn5 bn5Var = new bn5(this, context);
        this.k0 = bn5Var;
        bn5Var.setSize(cm.M(26.0f));
        this.k0.setProgressColor(-1);
        this.k0.setNoProgress(r13);
        this.b0.addView(this.k0, zdf.c(-1.0f, -1));
        ImageView imageView2 = new ImageView(context);
        this.l0 = imageView2;
        imageView2.setPadding(cm.M(10.0f), cm.M(10.0f), cm.M(5.0f), cm.M(5.0f));
        ImageView imageView3 = this.l0;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType);
        this.l0.setAlpha(0.0f);
        this.l0.setScaleX(0.85f);
        this.l0.setScaleY(0.85f);
        ImageView imageView4 = this.l0;
        mbc mbcVar = new mbc(context, f6cVar);
        this.p0 = mbcVar;
        imageView4.setImageDrawable(mbcVar);
        this.l0.setTranslationY(-1.0f);
        frameLayout.addView(this.l0, zdf.e(34, 34, 51));
        ImageView imageView5 = new ImageView(context);
        this.m0 = imageView5;
        imageView5.setScaleType(scaleType);
        this.m0.setAlpha(0.0f);
        this.m0.setImageDrawable(new tm0());
        frameLayout.addView(this.m0, zdf.e(16, 16, 51));
        ImageView imageView6 = new ImageView(context);
        this.n0 = imageView6;
        imageView6.setImageResource(R.drawable.star_small_outline);
        m7c.s(this.n0, j6c.m8, this.D0, PorterDuff.Mode.SRC_IN);
        this.n0.setAlpha(0.0f);
        this.n0.setScaleY(0.0f);
        this.n0.setScaleX(0.0f);
        frameLayout.addView(this.n0, zdf.e(20, 20, 51));
        ImageView imageView7 = new ImageView(context);
        this.o0 = imageView7;
        imageView7.setImageResource(R.drawable.star_small_inner);
        this.o0.setAlpha(0.0f);
        this.o0.setScaleY(0.0f);
        this.o0.setScaleX(0.0f);
        frameLayout.addView(this.o0, zdf.e(20, 20, 51));
        z4();
        U3(r13, r13);
        e69 e69Var = this.r0;
        if (e69Var != null) {
            e69Var.K();
        }
        w89 w89Var = this.q0;
        if (w89Var != null) {
            w89Var.c();
        }
        this.Q = new u79(this, context);
        w89 w89Var2 = new w89(context);
        this.q0 = w89Var2;
        w89Var2.setSize(l2());
        long j3 = this.h1;
        if (j3 == 0) {
            j3 = -this.i1;
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        u59 u59Var3 = this.a;
        d69 d69Var2 = this.i0;
        getClassGuid();
        this.r0 = new e69(this, context, j3, aVar, u59Var3, d69Var2, this.Q, this.q0);
        if (this.h1 != getUserConfig().n && (userFull2 = this.z2) != null) {
            this.w5 = userFull2.profile_photo == null ? 0.0f : 1.0f;
        }
        if (!this.t1) {
            this.r0.setChatInfo(this.y2);
        }
        this.c0.addView(this.r0);
        this.c0.addView(this.q0, zdf.c(138.0f, -1));
        this.c0.addView(this.Q);
        r49 r49Var = this.d0;
        if (r49Var != null) {
            this.c0.addView(r49Var, zdf.c(-1.0f, -1));
        }
        ta9 ta9Var = this.f0;
        if (ta9Var != null) {
            this.c0.addView(ta9Var, zdf.c(-1.0f, -1));
            this.c0.addView(this.g0, zdf.c(-1.0f, -1));
        }
        this.i0.setAvatarsViewPager(this.r0);
        w79 w79Var = new w79(this, context);
        this.s0 = w79Var;
        this.c0.addView(w79Var, zdf.c(-1.0f, -1));
        frameLayout.addView(this.actionBar);
        mu1 mu1Var = new mu1((byte) 3, context, this);
        this.f = mu1Var;
        mu1Var.setTextColor(getThemedColor(j6c.ei));
        this.f.setPadding(0, cm.M(6.0f), 0, cm.M(4.0f));
        this.f.setTextSizePx(cm.M(17.5f));
        this.f.setGravity(3);
        this.f.setTypeface(cm.o());
        this.f.setLeftDrawableTopPadding(-cm.M(1.3f));
        this.f.setPivotX(0.0f);
        this.f.setPivotY(0.0f);
        this.f.setScrollNonFitText(true);
        this.f.setFocusable(true);
        this.f.setEllipsizeByGradient(true);
        this.c0.addView(this.f, zdf.d(-2, -2.0f, 51, 109.0f, -6.0f, 0.0f, 0.0f));
        f69 f69Var = new f69(this, context);
        this.r = f69Var;
        f69Var.setEllipsizeByGradient(true);
        this.r.setTextColor(N1(getThemedColor(j6c.v8), null));
        this.r.setTextSizePx(cm.M(13.5f));
        this.r.setGravity(3);
        this.r.setPivotX(cm.M(8.0f));
        this.r.setPivotY(cm.M(8.0f));
        this.r.setPadding(cm.M(4.0f), cm.M(2.0f), cm.M(4.0f), cm.M(2.0f));
        this.r.setFocusable(true);
        this.c0.addView(this.r, zdf.d(-2, -2.0f, 51, 105.0f, -2.0f, 4.0f, 0.0f));
        V1();
        this.c0.addView(this.h0);
        bdb bdbVar = new bdb(context);
        this.W = bdbVar;
        bdbVar.setLayoutParams(zdf.d(32, 32.0f, 3, 103.0f, -2.0f, 0.0f, 0.0f));
        this.W.setResourcesProvider(this.D0);
        W1();
        byte b7 = 10;
        this.W.setDelegate(new s49(this, b7));
        this.W.setOnClickListener(new z49(this, b7));
        TLRPC.UserFull userFull5 = this.z2;
        if (userFull5 != null) {
            this.W.set(userFull5.stars_rating);
        }
        this.c0.addView(this.W);
        this.y0 = new g69(this, context, this.currentAccount, a(), this.t1, this.b0, this.i0, this.D0, context);
        A4(false);
        TLRPC.UserFull userFull6 = this.z2;
        if (userFull6 != null) {
            this.y0.setStories(userFull6.stories);
        } else {
            TLRPC.ChatFull chatFull3 = this.y2;
            if (chatFull3 != null) {
                this.y0.setStories(chatFull3.stories);
            }
        }
        d69 d69Var3 = this.i0;
        if (d69Var3 != null) {
            d69Var3.setHasStories(f3());
        }
        this.c0.addView(this.y0, zdf.c(-1.0f, -1));
        ga9 ga9Var = new ga9(context, this.currentAccount, a(), this.b0);
        this.z0 = ga9Var;
        ga9Var.setBubbles(this.K5);
        this.c0.addView(this.z0, 0, zdf.c(-1.0f, -1));
        View frontLayer = this.z0.getFrontLayer();
        if (frontLayer != null) {
            gfa gfaVar = this.c0;
            r9 = 1;
            gfaVar.addView(frontLayer, gfaVar.indexOfChild(this.x0) + 1, zdf.c(-1.0f, -1));
        } else {
            r9 = 1;
        }
        w4(r9);
        ei9 ei9Var = new ei9(context);
        this.s = ei9Var;
        if (this.d0 != null) {
            ei9Var.setVisibility(8);
        }
        F4();
        if (this.h1 == 0) {
            this.s.setImageResource(R.drawable.profile_discuss);
            this.s.setContentDescription(on6.L0(2131743074));
        } else if (this.u0 != null) {
            this.Y = new bi9(R.raw.camera_outline, cm.M(56.0f), cm.M(56.0f), false, null);
            this.Z = new bi9(R.raw.camera_outline, cm.M(42.0f), cm.M(42.0f), false, null);
            r49 r49Var2 = this.d0;
            if (r49Var2 != null) {
                r49Var2.e();
                this.d0.a();
                this.d0.b();
                this.d0.c();
                r49 r49Var3 = this.d0;
                if (r49Var3.J) {
                    r49Var3.J = false;
                    r49Var3.d();
                }
            } else {
                this.s.setAnimation(this.Y);
                this.s.setContentDescription(on6.L0(2131754901));
                this.s.setPadding(cm.M(2.0f), 0, 0, cm.M(2.0f));
            }
        } else {
            r49 r49Var4 = this.d0;
            if (r49Var4 != 0) {
                r49Var4.o(0, r9);
            }
            this.s.setImageResource(R.drawable.profile_newmsg);
            this.s.setContentDescription(on6.L0(2131754814));
        }
        this.s.setScaleType(scaleType);
        frameLayout.addView(this.s, zdf.d(60, 60.0f, 53, 0.0f, 0.0f, 16.0f, 0.0f));
        this.s.setOnClickListener(new z49(this, (byte) 11));
        g3(false);
        if (i2 != -1 && obj != null) {
            this.s.setTag(0);
            this.s.setScaleX(0.2f);
            this.s.setScaleY(0.2f);
            this.s.setAlpha(0.0f);
        }
        this.a.setOnScrollListener(new a69(this, r9));
        UndoView undoView = new UndoView(context, null, false, this.D0);
        this.P = undoView;
        frameLayout.addView(undoView, zdf.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.n2 = ofFloat;
        byte b8 = 0;
        ofFloat.addUpdateListener(new v49(this, b8));
        this.n2.setInterpolator(i83Var);
        this.n2.addListener(new i69(this, b8));
        x4();
        c0();
        pr5 pr5Var = new pr5(getContext(), 3);
        pr5Var.r(r9);
        pr5Var.h = cm.M(310.0f);
        pr5Var.d = 2300L;
        pr5Var.a0 = r9;
        pr5Var.e = r9;
        pr5Var.o(11.0f, 6.0f, 11.0f, 7.0f);
        pr5Var.y0 = cm.M(4.0f);
        this.a0 = pr5Var;
        pr5Var.setPadding(cm.M(8.0f), 0, cm.M(8.0f), 0);
        this.a0.l(getBaseSimpleGlass().c, null);
        frameLayout.addView(this.a0, zdf.e(-1, v18.f2, 55));
        this.R.setForwardRestrictedHint(this.a0);
        j69 j69Var = new j69(this, (ViewGroup) getParentActivity().getWindow().getDecorView(), frameLayout);
        this.c5 = j69Var;
        j69Var.E = new k69(this);
        this.r0.setPinchToZoomHelper(j69Var);
        byte b9 = 0;
        this.B0.setAlpha(0);
        this.C0.setColor(getThemedColor(j6c.c6));
        C4();
        l69 l69Var = new l69(b9, context, this);
        this.X = l69Var;
        int i6 = j6c.X5;
        l69Var.setForeground(new ColorDrawable(lq2.o(getThemedColor(i6), 100)));
        this.X.setFocusable(false);
        this.X.setImportantForAccessibility(2);
        this.X.setOnClickListener(new z49(this, b9));
        this.X.setVisibility(8);
        this.X.setFitsSystemWindows(r9);
        this.v5.addView(this.X, zdf.c(-1.0f, -1));
        a2();
        if (this.v1) {
            i3 = 87;
            this.v5.addView(this.B5, zdf.e(-1, 60, 87));
        } else {
            i3 = 87;
        }
        r49 r49Var5 = this.d0;
        if (r49Var5 != null && r49Var5.k()) {
            this.S0 = new ImageView(context);
            this.S0.setScaleType(scaleType);
            this.S0.setImageResource(R.drawable.call);
            this.S0.setVisibility(8);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(cm.M(48.0f), org.telegram.ui.ActionBar.a.getCurrentActionBarHeight());
            layoutParams.topMargin = this.actionBar.getOccupyStatusBar() ? cm.m : 0;
            layoutParams.setMarginEnd(layoutParams.width);
            layoutParams.gravity = 8388613;
            frameLayout.addView(this.S0, layoutParams);
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.H5 = frameLayout2;
        m7c.h(i6, this.D0, frameLayout2);
        View view = new View(context);
        m7c.h(j6c.X6, this.D0, view);
        this.H5.addView(view, zdf.d(-1, 1.0f / cm.p, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.I5 = new f71(context, this.D0);
        this.I5.h(on6.L0(2131745550), false);
        this.H5.addView(this.I5, zdf.d(-1, 48.0f, v18.D1, 10.0f, (1.0f / cm.p) + 10.0f, 10.0f, 10.0f));
        this.I5.setOnClickListener(new z49(this, r9));
        this.H5.setVisibility(8);
        this.H5.setTranslationY(cm.M(69.0f));
        this.v5.addView(this.H5, zdf.e(-1, -2, i3));
        this.o7 = new yh0(this, f2dVar, (byte) 8);
        T3();
        View view2 = this.fragmentView;
        s49 s49Var = new s49(this, (byte) 3);
        WeakHashMap weakHashMap = c2d.a;
        u1d.i(view2, s49Var);
        return this.fragmentView;
    }

    @Override // aza
    public final bn9 d() {
        return this.a;
    }

    public final void d2(float f) {
        ValueAnimator ofFloat;
        boolean z = f > 0.0f;
        this.fragmentView.invalidate();
        AnimatorSet animatorSet = this.L6;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.L6 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        if (z) {
            ofFloat = ValueAnimator.ofFloat(0.0f, f);
            arrayList.add(ofFloat);
        } else {
            ofFloat = ValueAnimator.ofFloat(this.B0.getAlpha() / 255.0f, 0.0f);
            arrayList.add(ofFloat);
        }
        ofFloat.addUpdateListener(new v49(this, (byte) 4));
        this.L6.playTogether(arrayList);
        this.L6.setDuration(z ? 150L : 220L);
        if (!z) {
            this.L6.addListener(new i69(this, (byte) 7));
        }
        this.L6.start();
    }

    public final void d3(boolean z) {
        boolean c0 = dg2.c0(this.I2);
        TLRPC.Chat chat = this.I2;
        ek.r(this, false, chat, null, false, c0 || z || (chat != null && chat.creator), z, !c0, new s49(this, (byte) 12));
    }

    public final void d4() {
        if (getParentActivity() == null || this.Y0 == null) {
            return;
        }
        if (getUserConfig().p()) {
            this.Y0.setIcon(R.drawable.menu_profile_colors);
            return;
        }
        Drawable drawable = getParentActivity().getDrawable(R.drawable.menu_profile_colors_locked);
        drawable.setColorFilter(new PorterDuffColorFilter(j6c.u0(j6c.z8, this.D0), PorterDuff.Mode.SRC_IN));
        this.s7 = drawable;
        Drawable drawable2 = getParentActivity().getDrawable(R.drawable.msg_gallery_locked2);
        drawable2.setColorFilter(new PorterDuffColorFilter(lq2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
        this.Y0.setIcon(new nk8(drawable, drawable2, cm.M(1.0f), -cm.M(1.0f)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatParticipant chatParticipant;
        s79 s79Var;
        aw5 aw5Var;
        TLRPC.ChatFull chatFull;
        TLRPC.User X1;
        TLRPC.ChatFull chatFull2;
        TLRPC.ChatFull chatFull3;
        TLRPC.Chat chat;
        u59 u59Var;
        u59 u59Var2;
        lm9 lm9Var;
        byte b = 21;
        if (i == v18.G5 || i == v18.s3) {
            if (dg2.R(ep7.s1(this.currentAccount).M0(Long.valueOf(this.i1)))) {
                getMessagesController().O1().j(a(), new ao0(b), false, this.D0);
                return;
            }
            return;
        }
        int i3 = 0;
        r8 = false;
        boolean z = false;
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = ep7.z5;
            Object[] objArr2 = ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0 && (intValue & TLObject.FLAG_19) == 0) ? false : true;
            if (this.h1 != 0) {
                if (objArr2 != false) {
                    w4(true);
                }
                if ((intValue & 1024) == 0 || (u59Var2 = this.a) == null || (lm9Var = (lm9) u59Var2.O(this.K3, false)) == null) {
                    return;
                }
                this.d.t(lm9Var, this.K3);
                return;
            }
            if (this.i1 != 0) {
                int i5 = intValue & TLObject.FLAG_13;
                if (i5 != 0 || (intValue & 8) != 0 || (intValue & 16) != 0 || (intValue & 32) != 0 || (intValue & 4) != 0 || (524288 & intValue) != 0) {
                    if (i5 != 0) {
                        r4(true, false);
                    } else {
                        u4(true);
                    }
                    w4(true);
                }
                if (!objArr2 == true || (u59Var = this.a) == null) {
                    return;
                }
                int childCount = u59Var.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt = this.a.getChildAt(i6);
                    if (childAt instanceof wtc) {
                        ((wtc) childAt).i(intValue);
                    }
                }
                return;
            }
            return;
        }
        if (i == v18.i1) {
            Long l = (Long) objArr[0];
            if (this.y2 == null || (chat = this.I2) == null || chat.id != l.longValue()) {
                return;
            }
            this.y2.online_count = ((Integer) objArr[1]).intValue();
            u4(true);
            w4(false);
            return;
        }
        if (i == v18.N || i == v18.d1) {
            Y1(true);
            return;
        }
        if (i == v18.c0) {
            if (this.m1) {
                cm.f3(new k39(this, objArr, (byte) 10));
                return;
            }
            return;
        }
        if (i == v18.a0) {
            TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) objArr[0];
            TLRPC.EncryptedChat encryptedChat2 = this.H2;
            if (encryptedChat2 == null || encryptedChat.id != encryptedChat2.id) {
                return;
            }
            this.H2 = encryptedChat;
            r4(false, false);
            w84 w84Var = this.b2;
            if (w84Var != null) {
                w84Var.j();
                return;
            }
            return;
        }
        if (i == v18.i0) {
            boolean z2 = this.n1;
            boolean z3 = getMessagesController().C0.indexOfKey(this.h1) >= 0;
            this.n1 = z3;
            if (z2 != z3) {
                Y1(true);
                r4(false, false);
                return;
            }
            return;
        }
        if (i == v18.x2) {
            Long l2 = (Long) objArr[0];
            if (this.I2 != null) {
                long longValue = l2.longValue();
                TLRPC.Chat chat2 = this.I2;
                if (longValue == chat2.id && dg2.w(14, chat2)) {
                    TLRPC.ChatFull N0 = ep7.s1(this.currentAccount).N0(l2.longValue());
                    if (N0 != null) {
                        TLRPC.ChatFull chatFull4 = this.y2;
                        if (chatFull4 != null) {
                            N0.participants = chatFull4.participants;
                        }
                        this.y2 = N0;
                    }
                    s59 s59Var = this.R;
                    if (s59Var != null) {
                        s59Var.setChatInfo(this.y2);
                    }
                    TLRPC.ChatFull chatFull5 = this.y2;
                    if (chatFull5 != null) {
                        TLRPC.InputGroupCall inputGroupCall = chatFull5.call;
                        boolean z4 = this.s1;
                        if (inputGroupCall != null ? z4 : !z4) {
                            Y1(false);
                        }
                    }
                    g69 g69Var = this.y0;
                    if (g69Var != null && (chatFull3 = this.y2) != null) {
                        g69Var.setStories(chatFull3.stories);
                    }
                    ga9 ga9Var = this.z0;
                    if (ga9Var != null) {
                        ga9Var.c();
                    }
                    d69 d69Var = this.i0;
                    if (d69Var != null) {
                        d69Var.setHasStories(f3());
                    }
                    if (l2.longValue() != 0) {
                        boolean z5 = g31.a;
                        r7 = (getMessagesController().O3() || (chatFull2 = this.y2) == null || !chatFull2.stargifts_available) ? false : true;
                        this.W0.Q(38, r7);
                        r49 r49Var = this.d0;
                        if (r49Var != null) {
                            r49Var.o(3, r7);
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
        if (i == v18.V) {
            TLRPC.ChatFull chatFull6 = (TLRPC.ChatFull) objArr[0];
            if (this.h1 != 0 && (X1 = getMessagesController().X1(Long.valueOf(this.h1))) != null && chatFull6.id == X1.linked_community_id) {
                r4(true, false);
            }
            TLRPC.Chat chat3 = this.I2;
            if (chat3 != null && chatFull6.id == chat3.linked_community_id) {
                r4(true, false);
            }
            if (chatFull6.id == this.i1) {
                boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
                TLRPC.ChatFull chatFull7 = this.y2;
                if ((chatFull7 instanceof TLRPC.TL_channelFull) && chatFull6.participants == null) {
                    chatFull6.participants = chatFull7.participants;
                }
                Object[] objArr3 = chatFull7 == null && (chatFull6 instanceof TLRPC.TL_channelFull);
                this.y2 = chatFull6;
                if (this.p1 == 0) {
                    long j = chatFull6.migrated_from_chat_id;
                    if (j != 0) {
                        this.p1 = -j;
                        getMediaDataController().f0(0, this.classGuid, this.p1, this.j1, true);
                    }
                }
                i2();
                e69 e69Var = this.r0;
                if (e69Var != null && !this.t1) {
                    e69Var.setChatInfo(this.y2);
                }
                r4(true, false);
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.i1));
                if (M0 != null) {
                    this.I2 = M0;
                    Y1(true);
                }
                w84 w84Var2 = this.b2;
                if (w84Var2 != null) {
                    w84Var2.j();
                }
                if (this.I2.megagroup && (objArr3 != false || !booleanValue)) {
                    p2(true);
                }
                a4();
                C4();
                g69 g69Var2 = this.y0;
                if (g69Var2 != null && (chatFull = this.y2) != null) {
                    g69Var2.setStories(chatFull.stories);
                }
                ga9 ga9Var2 = this.z0;
                if (ga9Var2 != null) {
                    ga9Var2.c();
                }
                d69 d69Var2 = this.i0;
                if (d69Var2 != null) {
                    d69Var2.setHasStories(f3());
                }
                s59 s59Var2 = this.R;
                if (s59Var2 != null) {
                    s59Var2.setChatInfo(this.y2);
                    return;
                }
                return;
            }
            return;
        }
        if (i == v18.s) {
            removeSelfFromStack(true);
            return;
        }
        if (i == v18.u) {
            long longValue2 = ((Long) objArr[0]).longValue();
            boolean booleanValue2 = ((Boolean) objArr[1]).booleanValue();
            if (longValue2 == a() && (aw5Var = this.parentLayout) != null && aw5Var.getFragmentStack().contains(this)) {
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
        if (i == v18.F0) {
            TL_bots.BotInfo botInfo = (TL_bots.BotInfo) objArr[0];
            if (botInfo.user_id == this.h1) {
                this.J2 = botInfo;
                r4(false, false);
                return;
            }
            return;
        }
        byte b2 = 20;
        if (i == v18.G0) {
            if (((Long) objArr[0]).longValue() == this.h1) {
                TLRPC.UserFull userFull = (TLRPC.UserFull) objArr[1];
                this.z2 = userFull;
                bdb bdbVar = this.W;
                if (bdbVar != null) {
                    bdbVar.set(userFull.stars_rating);
                }
                g69 g69Var3 = this.y0;
                if (g69Var3 != null) {
                    g69Var3.setStories(this.z2.stories);
                }
                ga9 ga9Var3 = this.z0;
                if (ga9Var3 != null) {
                    ga9Var3.c();
                }
                d69 d69Var3 = this.i0;
                if (d69Var3 != null) {
                    d69Var3.setHasStories(f3());
                }
                s59 s59Var3 = this.R;
                if (s59Var3 != null) {
                    s59Var3.setUserInfo(this.z2);
                }
                if (this.u0 != null) {
                    if (this.d != null && !TextUtils.equals(this.z2.about, this.D2)) {
                        this.d.g(this.a3);
                    }
                    if (this.v1) {
                        r4(false, false);
                    }
                } else {
                    if (this.J1 || this.O0) {
                        this.L1 = true;
                    } else {
                        Y1(true);
                    }
                    r4(false, false);
                    s59 s59Var4 = this.R;
                    if (s59Var4 != null) {
                        s59Var4.setCommonGroupsCount(this.z2.common_chats_count);
                        c0();
                        e0b e0bVar = this.U;
                        if (e0bVar == null || e0bVar.H) {
                            resumeDelayedFragmentAnimation();
                            g3(true);
                        }
                    }
                }
                a4();
                C4();
                if (this.A2 == null && !K2()) {
                    t89 t89Var = new t89(this.currentAccount);
                    this.A2 = t89Var;
                    wh6 wh6Var = new wh6(this, (byte) 19);
                    if (t89Var.c) {
                        wh6Var.run();
                    } else {
                        t89Var.h.add(wh6Var);
                    }
                    this.A2.b(this.z2);
                }
                if (!K2()) {
                    k89 k89Var = this.C2;
                    k89 c = k89.c(this.currentAccount, this.z2, k89Var);
                    this.C2 = c;
                    this.B2 = c != k89Var;
                    if (c != null) {
                        wh6 wh6Var2 = new wh6(this, b2);
                        if (c.b) {
                            wh6Var2.run();
                        } else {
                            c.h.add(wh6Var2);
                        }
                    }
                }
                if (this.W0 != null) {
                    boolean F2 = F2();
                    g3b g3bVar = this.W0;
                    if (F2) {
                        g3bVar.S(44);
                    } else {
                        g3bVar.u(44);
                    }
                    TLRPC.UserFull userFull2 = this.z2;
                    if (!userFull2.noforwards_my_enabled && !userFull2.noforwards_peer_enabled) {
                        z = true;
                    }
                    this.W0.Q(46, z);
                    this.W0.Q(47, !z);
                    return;
                }
                return;
            }
            return;
        }
        if (i == v18.m0) {
            return;
        }
        if (i == 1) {
            if (((Boolean) objArr[2]).booleanValue() || a() != ((Long) objArr[0]).longValue()) {
                return;
            }
            ArrayList arrayList = (ArrayList) objArr[1];
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                ug7 ug7Var = (ug7) arrayList.get(i7);
                if (this.H2 != null) {
                    TLRPC.MessageAction messageAction = ug7Var.k.action;
                    if ((messageAction instanceof TLRPC.TL_messageEncryptedAction) && (messageAction.encryptedAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL) && (s79Var = this.d) != null) {
                        s79Var.f();
                    }
                }
            }
            return;
        }
        if (i == v18.n4) {
            u59 u59Var3 = this.a;
            if (u59Var3 != null) {
                u59Var3.m1();
                return;
            }
            return;
        }
        if (i == v18.C4) {
            r4(false, false);
            return;
        }
        if (i == v18.u1) {
            int i8 = this.g3;
            int i9 = this.e3;
            int i10 = this.c3;
            x4();
            s79 s79Var2 = this.d;
            if (s79Var2 != null) {
                if (i8 == this.g3 && i9 == this.e3 && i10 == this.c3) {
                    return;
                }
                s79Var2.f();
                return;
            }
            return;
        }
        if (i == v18.v5) {
            if (this.t1) {
                w4(false);
                return;
            }
            return;
        }
        if (i == v18.F1) {
            e89 e89Var = this.e;
            if (e89Var != null) {
                e89Var.c = e89.I(this);
                this.e.w.clear();
                this.e.K();
                e89 e89Var2 = this.e;
                e89Var2.J(e89Var2.H);
                return;
            }
            return;
        }
        if (i == v18.e0) {
            w4(false);
            return;
        }
        if (i == v18.A5 || i == v18.K5) {
            d69 d69Var4 = this.i0;
            if (d69Var4 != null) {
                d69Var4.setHasStories(f3());
                this.i0.setRoundRadiusForExpand((int) cm.U1(D2(), 0.0f, this.o2));
            }
            g69 g69Var4 = this.y0;
            if (g69Var4 != null) {
                TLRPC.UserFull userFull3 = this.z2;
                if (userFull3 != null) {
                    g69Var4.setStories(userFull3.stories);
                    return;
                }
                TLRPC.ChatFull chatFull8 = this.y2;
                if (chatFull8 != null) {
                    g69Var4.setStories(chatFull8.stories);
                    return;
                }
                return;
            }
            return;
        }
        if (i == v18.l3) {
            g3b g3bVar2 = this.W0;
            if (g3bVar2 != null) {
                TL_account.RequirementToContact P2 = getMessagesController().P2(this.h1);
                if (P2 != null && !(P2 instanceof TL_account.requirementToContactEmpty)) {
                    r7 = false;
                }
                g3bVar2.Q(20, r7);
            }
            d4();
            return;
        }
        if (i == v18.k5) {
            d4();
            return;
        }
        if (i == v18.B3) {
            r4(false, false);
            return;
        }
        if (i == v18.F3) {
            r4(false, false);
            return;
        }
        if (i == v18.G3) {
            r4(false, false);
            return;
        }
        if (i == v18.A1) {
            if (a() == ((Long) objArr[0]).longValue()) {
                aw5 aw5Var2 = this.parentLayout;
                if (aw5Var2 == null || aw5Var2.getLastFragment() != this) {
                    removeSelfFromStack();
                    return;
                } else {
                    finishFragment();
                    return;
                }
            }
            return;
        }
        if (i == v18.i3) {
            long longValue3 = ((Long) objArr[0]).longValue();
            if (this.Q4 >= 0 || longValue3 != a()) {
                return;
            }
            x4();
            c0();
            s79 s79Var3 = this.d;
            if (s79Var3 != null) {
                s79Var3.f();
                return;
            }
            return;
        }
        if (i == v18.J3) {
            if (((Long) objArr[0]).longValue() != a() || K2()) {
                return;
            }
            if (this.Q4 >= 0) {
                s59 s59Var5 = this.R;
                if (s59Var5 != null) {
                    s59Var5.R1(true);
                    return;
                }
                return;
            }
            x4();
            c0();
            s79 s79Var4 = this.d;
            if (s79Var4 != null) {
                s79Var4.f();
            }
            cm.f3(new wh6(this, b));
            return;
        }
        if (i == v18.Z3) {
            if (((Long) objArr[0]).longValue() != a() || this.h1 <= 0) {
                return;
            }
            TLRPC.UserFull Y1 = getMessagesController().Y1(this.h1);
            if (Y1 != null) {
                this.z2 = Y1;
            }
            x4();
            c0();
            u59 u59Var4 = this.a;
            if (u59Var4 != null && u59Var4.g0()) {
                this.a.post(new wh6(this, (byte) 22));
                return;
            }
            s79 s79Var5 = this.d;
            if (s79Var5 != null) {
                s79Var5.f();
                return;
            }
            return;
        }
        if (i != v18.a4) {
            return;
        }
        long longValue4 = ((Long) objArr[0]).longValue();
        long longValue5 = ((Long) objArr[1]).longValue();
        TLRPC.Chat chat4 = this.I2;
        if (chat4 == null || chat4.id != longValue4) {
            return;
        }
        String str = (String) objArr[2];
        cu6 cu6Var = this.F1;
        if (cu6Var != null && (chatParticipant = (TLRPC.ChatParticipant) cu6Var.f(longValue5)) != null) {
            chatParticipant.setRank(longValue5, str);
        }
        TLRPC.ChannelParticipant channelParticipant = this.K2;
        if (channelParticipant != null && channelParticipant.user_id == longValue5) {
            channelParticipant.rank = str;
        }
        while (true) {
            ArrayList arrayList2 = this.X4;
            if (i3 >= arrayList2.size()) {
                cm.Y3(this.a);
                return;
            } else {
                ((TLRPC.ChatParticipant) arrayList2.get(i3)).setRank(longValue5, str);
                i3++;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void dismissCurrentDialog() {
        fz5 fz5Var = this.u0;
        if (fz5Var == null || !fz5Var.f(this.visibleDialog)) {
            super.dismissCurrentDialog();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean dismissDialogOnPause(Dialog dialog) {
        fz5 fz5Var = this.u0;
        return (fz5Var == null || dialog != fz5Var.c) && super.dismissDialogOnPause(dialog);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override // aza
    public final TLRPC.Chat e() {
        return this.I2;
    }

    @Override // aza
    public final boolean e0() {
        return this.D1;
    }

    public final void e2(Canvas canvas, bn9 bn9Var, RectF rectF, float f, float f2, float f3) {
        Canvas canvas2;
        float f4;
        float f5;
        RectF rectF2;
        float n2 = n2();
        if (n2 < 1.0f) {
            f5 = f2;
            bn9.U0(canvas, rectF, f, f5, (1.0f - n2) * f3, this.D0);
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
        if (n2 <= 0.0f || this.fragmentView == null) {
            return;
        }
        View view = bn9Var;
        float f7 = 0.0f;
        while (view != null && view != this.fragmentView) {
            f6 += view.getX() - view.getScrollX();
            f7 += view.getY() - view.getScrollY();
            view = view.getParent() instanceof View ? (View) view.getParent() : null;
        }
        float f8 = f3 * n2;
        float scrollX = f6 + bn9Var.getScrollX();
        float scrollY = f7 + bn9Var.getScrollY();
        i89 i89Var = this.J5;
        Matrix matrix = i89Var.g;
        x95 x95Var = i89Var.h;
        if (i89Var.b != null) {
            matrix.set(i89Var.f);
            matrix.postTranslate(-scrollX, -scrollY);
            x95Var.d(matrix);
            x95Var.a(f4, f5, f8, canvas2, rectF2);
        }
    }

    public final void e4() {
        f4(this.H6);
    }

    @Override // ez5
    public final boolean f() {
        return true;
    }

    public final void f2(int i, View view) {
        y56 K = y56.K(this, view);
        K.Z(this.a.b1(view, false));
        K.w = false;
        K.l(R.drawable.msg_copy, on6.M0(2131751726, null), new wh6(this, (byte) 5), this.z2 != null);
        K.b(R.drawable.msg_edit, on6.M0(2131751294, null), new wh6(this, (byte) 6), false);
        K.b(R.drawable.msg_delete, on6.M0(2131745927, null), new do7((Object) this, i, (byte) 12), true);
        K.c0();
    }

    public final boolean f3() {
        return getMessagesController().O1().J(a()) && !this.t1;
    }

    public final void f4(float f) {
        int T0;
        uo7 uo7Var = this.I6;
        if (uo7Var != null) {
            T0 = lq2.f(0.25f, uo7Var.m(j6c.I.o()), -1);
        } else {
            T0 = cm.T0(this.q6, 1.0f, j6c.u0(j6c.ii, this.D0), j6c.u0(j6c.xj, this.D0));
        }
        int i = j6c.xj;
        int f2 = lq2.f(this.N5, j6c.u0(i, this.D0), -1);
        int f3 = lq2.f(Math.max(this.q6, this.X5), lq2.f(f, T0, -1), f2);
        pm pmVar = this.J;
        if (pmVar != null) {
            pmVar.k(Integer.valueOf(f3));
        }
        pm pmVar2 = this.K;
        if (pmVar2 != null) {
            pmVar2.k(Integer.valueOf(lq2.f(this.q6, lq2.f(f, T0, -1711276033), j6c.u0(i, this.D0))));
        }
        this.h0.setColor(f3);
        this.H6 = f;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0116  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g2(final int i, View view) {
        TLRPC.User f;
        String str;
        String str2;
        y56 K;
        final ProfileActivity profileActivity;
        TLRPC.TL_businessLocation tL_businessLocation;
        final byte b = 0;
        if (this.v1 && (f = getUserConfig().f()) != null) {
            final TLRPC.UserFull userFull = this.z2;
            if (userFull == null) {
                userFull = getMessagesController().Y1(f.id);
            }
            if (userFull != null) {
                String M0 = on6.M0(2131751726, null);
                String M02 = on6.M0(2131743714, null);
                if (i == this.O3 || i == this.N3 || i == this.a3) {
                    str = userFull.about;
                    if (i == this.a3) {
                        M02 = on6.M0(2131753707, null);
                    }
                } else if (i == this.S3) {
                    str = w88.r0(this.currentAccount, f, userFull.business_work_hours);
                    M0 = on6.M0(2131746271, null);
                    M02 = on6.M0(2131752736, null);
                } else if (i == this.T3) {
                    str = userFull.business_location.address;
                    M0 = on6.M0(2131746266, null);
                    M02 = on6.M0(2131752668, null);
                } else if (i == this.P3) {
                    str = muc.p(f);
                    if (str != null) {
                        str = "@".concat(str);
                    }
                    M0 = on6.M0(2131746284, null);
                    M02 = on6.M0(2131743187, null);
                } else if (i == this.K3) {
                    str = f.phone;
                    M02 = on6.M0(2131746901, null);
                } else if (i == this.Y2) {
                    str = UserInfoActivity.k0(this.z2.birthday);
                    M02 = on6.M0(2131753702, null);
                } else {
                    str2 = null;
                    String str3 = M02;
                    K = y56.K(this, view);
                    K.Z(this.a.b1(view, false));
                    K.w = false;
                    K.i = (byte) 3;
                    if (i == this.T3 && (tL_businessLocation = userFull.business_location) != null) {
                        if (tL_businessLocation.geo_point != null) {
                            K.b(R.drawable.msg_view_file, on6.M0(2131746262, null), new wh6(this, (byte) 7), false);
                        }
                        K.b(R.drawable.msg_map, on6.M0(2131746264, null), new wh6(this, (byte) 9), false);
                    }
                    if (str2 == null) {
                        profileActivity = this;
                        K.b(R.drawable.msg_copy, M0, new yf8(profileActivity, str2, str3, false, (byte) 19), false);
                    } else {
                        profileActivity = this;
                    }
                    final byte b2 = 1;
                    if (i != profileActivity.S3) {
                        K.b(R.drawable.msg_edit, on6.M0(2131746270, null), new wh6(profileActivity, (byte) 10), false);
                        K.b(R.drawable.msg_delete, on6.M0(2131746269, null), new Runnable(profileActivity) { // from class: b59
                            public final /* synthetic */ ProfileActivity b;

                            {
                                this.b = profileActivity;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = b;
                                final int i2 = i;
                                final TLRPC.UserFull userFull2 = userFull;
                                final ProfileActivity profileActivity2 = this.b;
                                switch (b3) {
                                    case 0:
                                        RectF rectF = ProfileActivity.v7;
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity2.getParentActivity());
                                        String M03 = on6.M0(2131752737, null);
                                        ee eeVar = alertDialog$Builder.a;
                                        eeVar.V = M03;
                                        eeVar.X = on6.M0(2131752738, null);
                                        final byte b4 = 1;
                                        alertDialog$Builder.j(on6.M0(2131745927, null), new wd() { // from class: d59
                                            @Override // wd
                                            public final void p(ee eeVar2, int i3) {
                                                byte b5 = b4;
                                                int i4 = i2;
                                                TLRPC.UserFull userFull3 = userFull2;
                                                ProfileActivity profileActivity3 = profileActivity2;
                                                switch (b5) {
                                                    case 0:
                                                        RectF rectF2 = ProfileActivity.v7;
                                                        TL_account.updateBusinessLocation updatebusinesslocation = new TL_account.updateBusinessLocation();
                                                        userFull3.business_location = null;
                                                        userFull3.flags2 &= -3;
                                                        profileActivity3.getConnectionsManager().sendRequest(updatebusinesslocation, new f59(profileActivity3, (byte) 2));
                                                        profileActivity3.x4();
                                                        profileActivity3.d.s(i4);
                                                        profileActivity3.getMessagesStorage().p2(userFull3, false);
                                                        break;
                                                    default:
                                                        RectF rectF3 = ProfileActivity.v7;
                                                        TL_account.updateBusinessWorkHours updatebusinessworkhours = new TL_account.updateBusinessWorkHours();
                                                        userFull3.business_work_hours = null;
                                                        userFull3.flags2 &= -2;
                                                        profileActivity3.getConnectionsManager().sendRequest(updatebusinessworkhours, new f59(profileActivity3, (byte) 1));
                                                        profileActivity3.x4();
                                                        profileActivity3.d.s(i4);
                                                        profileActivity3.getMessagesStorage().p2(userFull3, false);
                                                        break;
                                                }
                                            }
                                        });
                                        alertDialog$Builder.g(on6.M0(2131752564, null), null);
                                        profileActivity2.showDialog(eeVar);
                                        break;
                                    default:
                                        RectF rectF2 = ProfileActivity.v7;
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity2.getParentActivity());
                                        String M04 = on6.M0(2131752669, null);
                                        ee eeVar2 = alertDialog$Builder2.a;
                                        eeVar2.V = M04;
                                        eeVar2.X = on6.M0(2131752670, null);
                                        final byte b5 = 0;
                                        alertDialog$Builder2.j(on6.M0(2131745927, null), new wd() { // from class: d59
                                            @Override // wd
                                            public final void p(ee eeVar22, int i3) {
                                                byte b52 = b5;
                                                int i4 = i2;
                                                TLRPC.UserFull userFull3 = userFull2;
                                                ProfileActivity profileActivity3 = profileActivity2;
                                                switch (b52) {
                                                    case 0:
                                                        RectF rectF22 = ProfileActivity.v7;
                                                        TL_account.updateBusinessLocation updatebusinesslocation = new TL_account.updateBusinessLocation();
                                                        userFull3.business_location = null;
                                                        userFull3.flags2 &= -3;
                                                        profileActivity3.getConnectionsManager().sendRequest(updatebusinesslocation, new f59(profileActivity3, (byte) 2));
                                                        profileActivity3.x4();
                                                        profileActivity3.d.s(i4);
                                                        profileActivity3.getMessagesStorage().p2(userFull3, false);
                                                        break;
                                                    default:
                                                        RectF rectF3 = ProfileActivity.v7;
                                                        TL_account.updateBusinessWorkHours updatebusinessworkhours = new TL_account.updateBusinessWorkHours();
                                                        userFull3.business_work_hours = null;
                                                        userFull3.flags2 &= -2;
                                                        profileActivity3.getConnectionsManager().sendRequest(updatebusinessworkhours, new f59(profileActivity3, (byte) 1));
                                                        profileActivity3.x4();
                                                        profileActivity3.d.s(i4);
                                                        profileActivity3.getMessagesStorage().p2(userFull3, false);
                                                        break;
                                                }
                                            }
                                        });
                                        alertDialog$Builder2.g(on6.M0(2131752564, null), null);
                                        profileActivity2.showDialog(eeVar2);
                                        break;
                                }
                            }
                        }, true);
                    } else if (i == profileActivity.T3) {
                        K.b(R.drawable.msg_edit, on6.M0(2131746265, null), new wh6(profileActivity, (byte) 11), false);
                        K.b(R.drawable.msg_delete, on6.M0(2131746263, null), new Runnable(profileActivity) { // from class: b59
                            public final /* synthetic */ ProfileActivity b;

                            {
                                this.b = profileActivity;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = b2;
                                final int i2 = i;
                                final TLRPC.UserFull userFull2 = userFull;
                                final ProfileActivity profileActivity2 = this.b;
                                switch (b3) {
                                    case 0:
                                        RectF rectF = ProfileActivity.v7;
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity2.getParentActivity());
                                        String M03 = on6.M0(2131752737, null);
                                        ee eeVar = alertDialog$Builder.a;
                                        eeVar.V = M03;
                                        eeVar.X = on6.M0(2131752738, null);
                                        final byte b4 = 1;
                                        alertDialog$Builder.j(on6.M0(2131745927, null), new wd() { // from class: d59
                                            @Override // wd
                                            public final void p(ee eeVar22, int i3) {
                                                byte b52 = b4;
                                                int i4 = i2;
                                                TLRPC.UserFull userFull3 = userFull2;
                                                ProfileActivity profileActivity3 = profileActivity2;
                                                switch (b52) {
                                                    case 0:
                                                        RectF rectF22 = ProfileActivity.v7;
                                                        TL_account.updateBusinessLocation updatebusinesslocation = new TL_account.updateBusinessLocation();
                                                        userFull3.business_location = null;
                                                        userFull3.flags2 &= -3;
                                                        profileActivity3.getConnectionsManager().sendRequest(updatebusinesslocation, new f59(profileActivity3, (byte) 2));
                                                        profileActivity3.x4();
                                                        profileActivity3.d.s(i4);
                                                        profileActivity3.getMessagesStorage().p2(userFull3, false);
                                                        break;
                                                    default:
                                                        RectF rectF3 = ProfileActivity.v7;
                                                        TL_account.updateBusinessWorkHours updatebusinessworkhours = new TL_account.updateBusinessWorkHours();
                                                        userFull3.business_work_hours = null;
                                                        userFull3.flags2 &= -2;
                                                        profileActivity3.getConnectionsManager().sendRequest(updatebusinessworkhours, new f59(profileActivity3, (byte) 1));
                                                        profileActivity3.x4();
                                                        profileActivity3.d.s(i4);
                                                        profileActivity3.getMessagesStorage().p2(userFull3, false);
                                                        break;
                                                }
                                            }
                                        });
                                        alertDialog$Builder.g(on6.M0(2131752564, null), null);
                                        profileActivity2.showDialog(eeVar);
                                        break;
                                    default:
                                        RectF rectF2 = ProfileActivity.v7;
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity2.getParentActivity());
                                        String M04 = on6.M0(2131752669, null);
                                        ee eeVar2 = alertDialog$Builder2.a;
                                        eeVar2.V = M04;
                                        eeVar2.X = on6.M0(2131752670, null);
                                        final byte b5 = 0;
                                        alertDialog$Builder2.j(on6.M0(2131745927, null), new wd() { // from class: d59
                                            @Override // wd
                                            public final void p(ee eeVar22, int i3) {
                                                byte b52 = b5;
                                                int i4 = i2;
                                                TLRPC.UserFull userFull3 = userFull2;
                                                ProfileActivity profileActivity3 = profileActivity2;
                                                switch (b52) {
                                                    case 0:
                                                        RectF rectF22 = ProfileActivity.v7;
                                                        TL_account.updateBusinessLocation updatebusinesslocation = new TL_account.updateBusinessLocation();
                                                        userFull3.business_location = null;
                                                        userFull3.flags2 &= -3;
                                                        profileActivity3.getConnectionsManager().sendRequest(updatebusinesslocation, new f59(profileActivity3, (byte) 2));
                                                        profileActivity3.x4();
                                                        profileActivity3.d.s(i4);
                                                        profileActivity3.getMessagesStorage().p2(userFull3, false);
                                                        break;
                                                    default:
                                                        RectF rectF3 = ProfileActivity.v7;
                                                        TL_account.updateBusinessWorkHours updatebusinessworkhours = new TL_account.updateBusinessWorkHours();
                                                        userFull3.business_work_hours = null;
                                                        userFull3.flags2 &= -2;
                                                        profileActivity3.getConnectionsManager().sendRequest(updatebusinessworkhours, new f59(profileActivity3, (byte) 1));
                                                        profileActivity3.x4();
                                                        profileActivity3.d.s(i4);
                                                        profileActivity3.getMessagesStorage().p2(userFull3, false);
                                                        break;
                                                }
                                            }
                                        });
                                        alertDialog$Builder2.g(on6.M0(2131752564, null), null);
                                        profileActivity2.showDialog(eeVar2);
                                        break;
                                }
                            }
                        }, true);
                    } else if (i == profileActivity.P3) {
                        K.b(R.drawable.msg_edit, on6.M0(2131746226, null), new wh6(profileActivity, (byte) 12), false);
                    } else if (i == profileActivity.O3 || i == profileActivity.N3 || i == profileActivity.a3) {
                        K.b(R.drawable.msg_edit, on6.M0(2131746283, null), new wh6(profileActivity, (byte) 13), false);
                    } else if (i == profileActivity.K3) {
                        K.b(R.drawable.menu_storage_path, on6.M0(2131746252, null), new wh6(profileActivity, (byte) 14), false);
                    } else if (i == profileActivity.Y2) {
                        K.b(R.drawable.msg_edit, on6.M0(2131746331, null), new Runnable(profileActivity) { // from class: a59
                            public final /* synthetic */ ProfileActivity b;

                            {
                                this.b = profileActivity;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = b;
                                final TLRPC.UserFull userFull2 = userFull;
                                final ProfileActivity profileActivity2 = this.b;
                                switch (b3) {
                                    case 0:
                                        RectF rectF = ProfileActivity.v7;
                                        profileActivity2.showDialog((jz0) ek.l(profileActivity2.getParentActivity(), on6.M0(2131751197, null), on6.M0(2131751202, null), userFull2.birthday, new cd5(profileActivity2, userFull2, (byte) 23), new wh6(profileActivity2, (byte) 15), false, false, profileActivity2.D0).b);
                                        break;
                                    case 1:
                                        RectF rectF2 = ProfileActivity.v7;
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity2.getParentActivity());
                                        String M03 = on6.M0(2131753703, null);
                                        ee eeVar = alertDialog$Builder.a;
                                        eeVar.V = M03;
                                        eeVar.X = on6.M0(2131753704, null);
                                        final byte b4 = 1;
                                        alertDialog$Builder.j(on6.M0(2131745927, null), new wd() { // from class: c59
                                            @Override // wd
                                            public final void p(ee eeVar2, int i2) {
                                                byte b5 = b4;
                                                TLRPC.UserFull userFull3 = userFull2;
                                                ProfileActivity profileActivity3 = profileActivity2;
                                                switch (b5) {
                                                    case 0:
                                                        RectF rectF3 = ProfileActivity.v7;
                                                        TL_account.updatePersonalChannel updatepersonalchannel = new TL_account.updatePersonalChannel();
                                                        updatepersonalchannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                        userFull3.personal_channel_id = 0L;
                                                        userFull3.personal_channel_message = 0;
                                                        userFull3.flags2 &= -65;
                                                        profileActivity3.getConnectionsManager().sendRequest(updatepersonalchannel, new f59(profileActivity3, (byte) 0));
                                                        profileActivity3.r4(false, false);
                                                        profileActivity3.getMessagesStorage().p2(userFull3, false);
                                                        break;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.v7;
                                                        TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity3.getMessagesController().j2();
                                                        profileActivity3.getConnectionsManager().sendRequest(updatebirthday, new f59(profileActivity3, (byte) 3));
                                                        profileActivity3.r4(false, false);
                                                        profileActivity3.getMessagesStorage().p2(userFull3, false);
                                                        break;
                                                }
                                            }
                                        });
                                        alertDialog$Builder.g(on6.M0(2131752564, null), null);
                                        profileActivity2.showDialog(eeVar);
                                        break;
                                    default:
                                        RectF rectF3 = ProfileActivity.v7;
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity2.getParentActivity());
                                        String M04 = on6.M0(2131746288, null);
                                        ee eeVar2 = alertDialog$Builder2.a;
                                        eeVar2.V = M04;
                                        eeVar2.X = on6.M0(2131746289, null);
                                        final byte b5 = 0;
                                        alertDialog$Builder2.j(on6.M0(2131745927, null), new wd() { // from class: c59
                                            @Override // wd
                                            public final void p(ee eeVar22, int i2) {
                                                byte b52 = b5;
                                                TLRPC.UserFull userFull3 = userFull2;
                                                ProfileActivity profileActivity3 = profileActivity2;
                                                switch (b52) {
                                                    case 0:
                                                        RectF rectF32 = ProfileActivity.v7;
                                                        TL_account.updatePersonalChannel updatepersonalchannel = new TL_account.updatePersonalChannel();
                                                        updatepersonalchannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                        userFull3.personal_channel_id = 0L;
                                                        userFull3.personal_channel_message = 0;
                                                        userFull3.flags2 &= -65;
                                                        profileActivity3.getConnectionsManager().sendRequest(updatepersonalchannel, new f59(profileActivity3, (byte) 0));
                                                        profileActivity3.r4(false, false);
                                                        profileActivity3.getMessagesStorage().p2(userFull3, false);
                                                        break;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.v7;
                                                        TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity3.getMessagesController().j2();
                                                        profileActivity3.getConnectionsManager().sendRequest(updatebirthday, new f59(profileActivity3, (byte) 3));
                                                        profileActivity3.r4(false, false);
                                                        profileActivity3.getMessagesStorage().p2(userFull3, false);
                                                        break;
                                                }
                                            }
                                        });
                                        alertDialog$Builder2.g(on6.M0(2131752564, null), null);
                                        profileActivity2.showDialog(eeVar2);
                                        break;
                                }
                            }
                        }, false);
                        K.b(R.drawable.msg_delete, on6.M0(2131745927, null), new Runnable(profileActivity) { // from class: a59
                            public final /* synthetic */ ProfileActivity b;

                            {
                                this.b = profileActivity;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = b2;
                                final TLRPC.UserFull userFull2 = userFull;
                                final ProfileActivity profileActivity2 = this.b;
                                switch (b3) {
                                    case 0:
                                        RectF rectF = ProfileActivity.v7;
                                        profileActivity2.showDialog((jz0) ek.l(profileActivity2.getParentActivity(), on6.M0(2131751197, null), on6.M0(2131751202, null), userFull2.birthday, new cd5(profileActivity2, userFull2, (byte) 23), new wh6(profileActivity2, (byte) 15), false, false, profileActivity2.D0).b);
                                        break;
                                    case 1:
                                        RectF rectF2 = ProfileActivity.v7;
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity2.getParentActivity());
                                        String M03 = on6.M0(2131753703, null);
                                        ee eeVar = alertDialog$Builder.a;
                                        eeVar.V = M03;
                                        eeVar.X = on6.M0(2131753704, null);
                                        final byte b4 = 1;
                                        alertDialog$Builder.j(on6.M0(2131745927, null), new wd() { // from class: c59
                                            @Override // wd
                                            public final void p(ee eeVar22, int i2) {
                                                byte b52 = b4;
                                                TLRPC.UserFull userFull3 = userFull2;
                                                ProfileActivity profileActivity3 = profileActivity2;
                                                switch (b52) {
                                                    case 0:
                                                        RectF rectF32 = ProfileActivity.v7;
                                                        TL_account.updatePersonalChannel updatepersonalchannel = new TL_account.updatePersonalChannel();
                                                        updatepersonalchannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                        userFull3.personal_channel_id = 0L;
                                                        userFull3.personal_channel_message = 0;
                                                        userFull3.flags2 &= -65;
                                                        profileActivity3.getConnectionsManager().sendRequest(updatepersonalchannel, new f59(profileActivity3, (byte) 0));
                                                        profileActivity3.r4(false, false);
                                                        profileActivity3.getMessagesStorage().p2(userFull3, false);
                                                        break;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.v7;
                                                        TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity3.getMessagesController().j2();
                                                        profileActivity3.getConnectionsManager().sendRequest(updatebirthday, new f59(profileActivity3, (byte) 3));
                                                        profileActivity3.r4(false, false);
                                                        profileActivity3.getMessagesStorage().p2(userFull3, false);
                                                        break;
                                                }
                                            }
                                        });
                                        alertDialog$Builder.g(on6.M0(2131752564, null), null);
                                        profileActivity2.showDialog(eeVar);
                                        break;
                                    default:
                                        RectF rectF3 = ProfileActivity.v7;
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity2.getParentActivity());
                                        String M04 = on6.M0(2131746288, null);
                                        ee eeVar2 = alertDialog$Builder2.a;
                                        eeVar2.V = M04;
                                        eeVar2.X = on6.M0(2131746289, null);
                                        final byte b5 = 0;
                                        alertDialog$Builder2.j(on6.M0(2131745927, null), new wd() { // from class: c59
                                            @Override // wd
                                            public final void p(ee eeVar22, int i2) {
                                                byte b52 = b5;
                                                TLRPC.UserFull userFull3 = userFull2;
                                                ProfileActivity profileActivity3 = profileActivity2;
                                                switch (b52) {
                                                    case 0:
                                                        RectF rectF32 = ProfileActivity.v7;
                                                        TL_account.updatePersonalChannel updatepersonalchannel = new TL_account.updatePersonalChannel();
                                                        updatepersonalchannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                        userFull3.personal_channel_id = 0L;
                                                        userFull3.personal_channel_message = 0;
                                                        userFull3.flags2 &= -65;
                                                        profileActivity3.getConnectionsManager().sendRequest(updatepersonalchannel, new f59(profileActivity3, (byte) 0));
                                                        profileActivity3.r4(false, false);
                                                        profileActivity3.getMessagesStorage().p2(userFull3, false);
                                                        break;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.v7;
                                                        TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity3.getMessagesController().j2();
                                                        profileActivity3.getConnectionsManager().sendRequest(updatebirthday, new f59(profileActivity3, (byte) 3));
                                                        profileActivity3.r4(false, false);
                                                        profileActivity3.getMessagesStorage().p2(userFull3, false);
                                                        break;
                                                }
                                            }
                                        });
                                        alertDialog$Builder2.g(on6.M0(2131752564, null), null);
                                        profileActivity2.showDialog(eeVar2);
                                        break;
                                }
                            }
                        }, true);
                    } else if (i == profileActivity.U2) {
                        TLRPC.Chat M03 = profileActivity.getMessagesController().M0(Long.valueOf(userFull.personal_channel_id));
                        if (M03 != null && dg2.K(M03, false) != null) {
                            K.b(R.drawable.msg_copy, on6.M0(2131746287, null), new k39(profileActivity, M03, (byte) 4), false);
                        }
                        K.b(R.drawable.msg_edit, on6.M0(2131746290, null), new wh6(profileActivity, (byte) 8), false);
                        final byte b3 = 2;
                        K.b(R.drawable.msg_delete, on6.M0(2131745927, null), new Runnable(profileActivity) { // from class: a59
                            public final /* synthetic */ ProfileActivity b;

                            {
                                this.b = profileActivity;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b3;
                                final TLRPC.UserFull userFull2 = userFull;
                                final ProfileActivity profileActivity2 = this.b;
                                switch (b32) {
                                    case 0:
                                        RectF rectF = ProfileActivity.v7;
                                        profileActivity2.showDialog((jz0) ek.l(profileActivity2.getParentActivity(), on6.M0(2131751197, null), on6.M0(2131751202, null), userFull2.birthday, new cd5(profileActivity2, userFull2, (byte) 23), new wh6(profileActivity2, (byte) 15), false, false, profileActivity2.D0).b);
                                        break;
                                    case 1:
                                        RectF rectF2 = ProfileActivity.v7;
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity2.getParentActivity());
                                        String M032 = on6.M0(2131753703, null);
                                        ee eeVar = alertDialog$Builder.a;
                                        eeVar.V = M032;
                                        eeVar.X = on6.M0(2131753704, null);
                                        final byte b4 = 1;
                                        alertDialog$Builder.j(on6.M0(2131745927, null), new wd() { // from class: c59
                                            @Override // wd
                                            public final void p(ee eeVar22, int i2) {
                                                byte b52 = b4;
                                                TLRPC.UserFull userFull3 = userFull2;
                                                ProfileActivity profileActivity3 = profileActivity2;
                                                switch (b52) {
                                                    case 0:
                                                        RectF rectF32 = ProfileActivity.v7;
                                                        TL_account.updatePersonalChannel updatepersonalchannel = new TL_account.updatePersonalChannel();
                                                        updatepersonalchannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                        userFull3.personal_channel_id = 0L;
                                                        userFull3.personal_channel_message = 0;
                                                        userFull3.flags2 &= -65;
                                                        profileActivity3.getConnectionsManager().sendRequest(updatepersonalchannel, new f59(profileActivity3, (byte) 0));
                                                        profileActivity3.r4(false, false);
                                                        profileActivity3.getMessagesStorage().p2(userFull3, false);
                                                        break;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.v7;
                                                        TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity3.getMessagesController().j2();
                                                        profileActivity3.getConnectionsManager().sendRequest(updatebirthday, new f59(profileActivity3, (byte) 3));
                                                        profileActivity3.r4(false, false);
                                                        profileActivity3.getMessagesStorage().p2(userFull3, false);
                                                        break;
                                                }
                                            }
                                        });
                                        alertDialog$Builder.g(on6.M0(2131752564, null), null);
                                        profileActivity2.showDialog(eeVar);
                                        break;
                                    default:
                                        RectF rectF3 = ProfileActivity.v7;
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity2.getParentActivity());
                                        String M04 = on6.M0(2131746288, null);
                                        ee eeVar2 = alertDialog$Builder2.a;
                                        eeVar2.V = M04;
                                        eeVar2.X = on6.M0(2131746289, null);
                                        final byte b5 = 0;
                                        alertDialog$Builder2.j(on6.M0(2131745927, null), new wd() { // from class: c59
                                            @Override // wd
                                            public final void p(ee eeVar22, int i2) {
                                                byte b52 = b5;
                                                TLRPC.UserFull userFull3 = userFull2;
                                                ProfileActivity profileActivity3 = profileActivity2;
                                                switch (b52) {
                                                    case 0:
                                                        RectF rectF32 = ProfileActivity.v7;
                                                        TL_account.updatePersonalChannel updatepersonalchannel = new TL_account.updatePersonalChannel();
                                                        updatepersonalchannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                        userFull3.personal_channel_id = 0L;
                                                        userFull3.personal_channel_message = 0;
                                                        userFull3.flags2 &= -65;
                                                        profileActivity3.getConnectionsManager().sendRequest(updatepersonalchannel, new f59(profileActivity3, (byte) 0));
                                                        profileActivity3.r4(false, false);
                                                        profileActivity3.getMessagesStorage().p2(userFull3, false);
                                                        break;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.v7;
                                                        TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity3.getMessagesController().j2();
                                                        profileActivity3.getConnectionsManager().sendRequest(updatebirthday, new f59(profileActivity3, (byte) 3));
                                                        profileActivity3.r4(false, false);
                                                        profileActivity3.getMessagesStorage().p2(userFull3, false);
                                                        break;
                                                }
                                            }
                                        });
                                        alertDialog$Builder2.g(on6.M0(2131752564, null), null);
                                        profileActivity2.showDialog(eeVar2);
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
                str2 = str;
                String str32 = M02;
                K = y56.K(this, view);
                K.Z(this.a.b1(view, false));
                K.w = false;
                K.i = (byte) 3;
                if (i == this.T3) {
                    if (tL_businessLocation.geo_point != null) {
                    }
                    K.b(R.drawable.msg_map, on6.M0(2131746264, null), new wh6(this, (byte) 9), false);
                }
                if (str2 == null) {
                }
                final byte b22 = 1;
                if (i != profileActivity.S3) {
                }
                if (K.A() > 0) {
                }
            }
        }
        return false;
    }

    public final void g3(boolean z) {
        float f;
        float f2;
        xf0 currentItemView;
        float f3;
        float f4;
        TLRPC.ChatFull chatFull;
        this.glassEngine.g();
        int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? cm.m : 0);
        float Q1 = Q1();
        k4();
        u59 u59Var = this.a;
        if (u59Var != null && !this.J1) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) u59Var.getLayoutParams();
            if (layoutParams.topMargin != currentActionBarHeight) {
                layoutParams.topMargin = currentActionBarHeight;
                this.a.setLayoutParams(layoutParams);
            }
        }
        D4(z);
        if (this.b0 != null) {
            this.a.setTopGlowOffset((int) this.T1);
            this.a.setOverScrollMode((this.T1 <= ((float) v2()) || this.T1 >= ((float) ((l2() + this.a.getMeasuredWidth()) - currentActionBarHeight))) ? 0 : 2);
        }
        if (this.b0 != null && !this.D6 && this.J1) {
            P1();
            return;
        }
        int v2 = v2();
        if (this.b0 != null) {
            if (this.d0 != null && this.i1 != 0) {
                this.d0.o(2, (!dg2.T(this.I2) || this.I2.megagroup || (chatFull = this.y2) == null || chatFull.linked_chat_id == 0) ? false : true);
            }
            D4(z);
            float translationY = this.actionBar.getTranslationY() + (cyb.e(Q1, 1.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f, this.actionBar.getOccupyStatusBar() ? cm.m : 0) - cm.M(21.0f));
            if (this.J1) {
                this.e2 = translationY;
            } else {
                ka9 ka9Var = this.x0;
                if (ka9Var != null) {
                    f4 = -cm.M(29.0f);
                    e18 e18Var = ka9Var.n;
                    if (e18Var != null && e18Var.c) {
                        f4 = e18Var.e.centerY();
                    }
                } else {
                    f4 = -cm.M(29.0f);
                }
                this.e2 = cm.U1(f4, this.actionBar.getTranslationY() + ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? cm.m : 0)) - cm.M(21.0f)), Q1);
            }
            float f5 = this.J1 ? this.V1 : this.T1;
            float f6 = v2;
            if (f5 > f6 || this.t2) {
                f = 2.0f;
                float x = ny6.x(f5 - f6, (this.a.getMeasuredWidth() - currentActionBarHeight) - w2(), 1.0f, 0.0f);
                this.l2 = x;
                f2 = 18.0f;
                this.f2 = (cm.U1(2.2857144f, 3.2857144f, Math.min(1.0f, x * 3.0f)) / 100.0f) * 42.0f;
                this.g2 = 0.0f;
                g69 g69Var = this.y0;
                if (g69Var != null) {
                    g69Var.invalidate();
                }
                ga9 ga9Var = this.z0;
                if (ga9Var != null) {
                    ga9Var.invalidate();
                }
                float min = Math.min(cm.O(2000.0f), Math.max(cm.O(1100.0f), Math.abs(this.m2))) / cm.O(1100.0f);
                l2();
                boolean z2 = this.s2;
                int i = v18.w4;
                float[] fArr = this.q2;
                if (!z2 || (!this.J0 && this.l2 < 0.33f)) {
                    if (this.t2) {
                        this.t2 = false;
                        v18.e().k(i, Boolean.TRUE);
                        p4(true);
                        g3b g3bVar = this.W0;
                        if (g3bVar != null) {
                            g3bVar.u(21);
                            if (this.u0 != null) {
                                this.W0.u(33);
                                this.W0.u(34);
                                this.W0.u(35);
                                this.W0.S(36);
                                this.W0.S(31);
                            }
                        }
                        g3b g3bVar2 = this.X0;
                        if (g3bVar2 != null) {
                            g3bVar2.setEnabled(!this.C1);
                        }
                        this.Q.f(false, min);
                        this.s0.b(min);
                        this.n2.cancel();
                        this.i0.getImageReceiver().x0 = true;
                        this.i0.getImageReceiver().v0(false);
                        float V1 = cm.V1(this.p2, fArr);
                        fArr[0] = V1;
                        fArr[1] = 0.0f;
                        this.n2.setInterpolator(i83.j);
                        boolean z3 = this.r2;
                        ValueAnimator valueAnimator = this.n2;
                        if (z3) {
                            valueAnimator.setDuration(0L);
                        } else {
                            valueAnimator.setDuration((long) ((V1 * 250.0f) / min));
                        }
                        this.g1.setBackgroundColor(j6c.u0(j6c.U6, this.D0));
                        if (!this.L0 && (currentItemView = this.r0.getCurrentItemView()) != null) {
                            boolean z4 = currentItemView.getImageReceiver().s() instanceof rwc;
                            d69 d69Var = this.i0;
                            if (z4) {
                                d69Var.e0 = false;
                            } else {
                                d69Var.e0 = true;
                                d69Var.setForegroundImageDrawable(currentItemView.getImageReceiver().t());
                            }
                        }
                        this.n2.addListener(new i69(this, (byte) 6));
                        this.i0.setForegroundAlpha(1.0f);
                        this.b0.setVisibility(0);
                        this.r0.setAlpha(0.0f);
                        this.n2.start();
                        this.S1 = false;
                        try {
                            this.b0.performHapticFeedback(3, 1);
                        } catch (Exception unused) {
                        }
                    }
                    this.b0.setScaleX(this.f2);
                    this.b0.setScaleY(this.f2);
                    k2();
                    ValueAnimator valueAnimator2 = this.n2;
                    if (valueAnimator2 == null || !valueAnimator2.isRunning()) {
                        z3();
                        this.f.setTranslationY(this.i2);
                        this.r.setTranslationX(x2(this.j2, this.Y6));
                        this.r.setTranslationY(y2(this.k2));
                        c4();
                    }
                } else {
                    if (!this.t2) {
                        if (this.W0 != null) {
                            boolean I2 = I2();
                            g3b g3bVar3 = this.W0;
                            if (I2) {
                                g3bVar3.u(21);
                            } else {
                                g3bVar3.S(21);
                            }
                            if (this.u0 != null) {
                                this.W0.S(36);
                                this.W0.S(34);
                                this.W0.S(35);
                                this.W0.u(33);
                                this.W0.u(31);
                            }
                        }
                        g3b g3bVar4 = this.X0;
                        if (g3bVar4 != null) {
                            g3bVar4.setEnabled(false);
                        }
                        this.t2 = true;
                        v18.e().k(i, Boolean.TRUE);
                        p4(true);
                        this.Q.f(true, min);
                        this.s0.b(min);
                        this.r0.setCreateThumbFromParent(true);
                        this.r0.getAdapter().g();
                        this.n2.cancel();
                        float V12 = cm.V1(this.p2, fArr);
                        fArr[0] = V12;
                        fArr[1] = 1.0f;
                        g69 g69Var2 = this.y0;
                        if (g69Var2 == null || g69Var2.x.isEmpty()) {
                            this.n2.setInterpolator(i83.j);
                            this.n2.setDuration((long) (((1.0f - V12) * 250.0f) / min));
                        } else {
                            this.n2.setInterpolator(new if4((byte) 1));
                            this.n2.setDuration((long) ((((1.0f - V12) * 1.3f) * 250.0f) / min));
                        }
                        this.n2.addListener(new i69(this, (byte) 5));
                        View m = this.c.m(0);
                        if (!this.S1 && m != null) {
                            this.R1 = true;
                            this.a.D0(((m.getTop() - this.a.getMeasuredWidth()) - l2()) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? cm.m : 0), (int) this.n2.getDuration(), (Interpolator) this.n2.getInterpolator());
                            this.a.S0 = false;
                        }
                        this.A6 = this.f.getTranslationY();
                        this.B6 = this.r.getTranslationY();
                        this.n2.start();
                        this.r0.setAlpha(0.0f);
                        this.r0.setVisibility(0);
                        try {
                            this.b0.performHapticFeedback(0, 1);
                        } catch (Exception unused2) {
                        }
                    }
                    ViewGroup.LayoutParams layoutParams2 = this.r0.getLayoutParams();
                    int i2 = layoutParams2.height;
                    layoutParams2.width = this.a.getMeasuredWidth();
                    float f7 = currentActionBarHeight + f5;
                    int i3 = (int) f7;
                    layoutParams2.height = i3;
                    if (i2 != i3) {
                        this.r0.requestLayout();
                    }
                    if (!this.n2.isRunning()) {
                        float M = (this.J1 && this.M1 == 2) ? (-(1.0f - this.W1)) * cm.M(50.0f) : 0.0f;
                        this.f.setTranslationX(cm.O(18.0f) - this.f.getLeft());
                        this.f.setTranslationY((((f7 - l2()) - cm.O(30.0f)) - this.f.getBottom()) + M);
                        this.r.setTranslationX(x2(cm.O(16.0f) - this.r.getLeft(), 0.0f));
                        this.r.setTranslationY(y2((((f7 - l2()) - cm.O(10.0f)) - this.r.getBottom()) + M));
                        c4();
                    }
                }
            } else {
                f = 2.0f;
                f2 = 18.0f;
            }
            boolean z5 = this.J1;
            if (z5 && this.M1 == 2) {
                float f8 = this.F6;
                float translationY2 = this.actionBar.getTranslationY() + (((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / f) + (this.actionBar.getOccupyStatusBar() ? cm.m : 0)) - (cm.p * 21.0f));
                this.f.setPivotY(r6.getMeasuredHeight());
                this.f.setScaleX(1.38f);
                this.f.setScaleY(1.38f);
                this.f2 = cm.X1(this.W1, 42, v18.T1) / 100.0f;
                this.g2 = 0.0f;
                g69 g69Var3 = this.y0;
                if (g69Var3 != null) {
                    g69Var3.setExpandProgress(1.0f);
                }
                ga9 ga9Var2 = this.z0;
                if (ga9Var2 != null) {
                    ga9Var2.setExpandProgress(1.0f);
                }
                this.i0.setRoundRadiusForExpand((int) cm.U1(D2(), 0.0f, this.W1));
                this.b0.setTranslationX(cm.U1(f8, 0.0f, this.W1));
                this.b0.setTranslationY(cm.U1((float) Math.ceil(translationY2), 0.0f, this.W1));
                float measuredWidth = ((this.f2 * 100.0f) / 42.0f) * (this.b0.getMeasuredWidth() - cm.M(42.0f));
                this.l0.setTranslationX(this.b0.getX() + cm.M(16.0f) + measuredWidth);
                this.l0.setTranslationY(this.b0.getY() + cm.M(-10.0f) + measuredWidth);
                this.m0.setTranslationX(this.b0.getX() + cm.M(28.0f) + measuredWidth);
                this.m0.setTranslationY(this.b0.getY() + cm.M(26.5f) + measuredWidth);
                this.n0.setTranslationX(this.b0.getX() + cm.M(28.0f) + measuredWidth);
                this.n0.setTranslationY(this.b0.getY() + cm.M(24.0f) + measuredWidth);
                this.o0.setTranslationX(this.b0.getX() + cm.M(28.0f) + measuredWidth);
                this.o0.setTranslationY(this.b0.getY() + cm.M(24.0f) + measuredWidth);
                this.b0.setScaleX(this.f2);
                this.b0.setScaleY(this.f2);
                this.r0.setAlpha(0.0f);
                this.r0.setVisibility(0);
                d69 d69Var2 = this.i0;
                float f9 = this.W1;
                float f10 = this.f2;
                d69Var2.L = f9;
                d69Var2.M = f10;
                d69Var2.K = true;
                this.Q.e(false, f9);
                this.actionBar.J(lq2.f(this.W1, this.I6 != null ? -1 : j6c.u0(j6c.p8, this.D0), -1), false);
                oaa oaaVar = this.O;
                if (oaaVar != null) {
                    oaaVar.b(lq2.f(this.W1, j6c.u0(j6c.b8, this.D0), -1275068417));
                }
                Drawable drawable = this.x;
                if (drawable != null) {
                    drawable.setColorFilter(this.I6 == null ? lq2.f(this.W1, j6c.u0(j6c.ad, this.D0), -1) : -1, PorterDuff.Mode.MULTIPLY);
                }
                c83 c83Var = this.M;
                if (c83Var != null) {
                    c83Var.a(this.W1);
                    this.f.invalidate();
                }
                c83 c83Var2 = this.N;
                if (c83Var2 != null) {
                    c83Var2.a(this.W1);
                    this.f.invalidate();
                }
                f4(this.W1);
                FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.b0.getLayoutParams();
                layoutParams3.width = (int) cm.U1(cm.O(100.0f), this.a.getMeasuredWidth() / this.f2, this.W1);
                layoutParams3.height = (int) cm.U1(cm.O(100.0f), (this.T1 + currentActionBarHeight) / this.f2, this.W1);
                this.b0.requestLayout();
                c4();
            } else if (f5 <= f6) {
                if (z5) {
                    this.f2 = cm.X1(Q1, 42, 96) / 100.0f;
                    this.g2 = 0.0f;
                    f3 = 1.0f;
                } else {
                    ka9 ka9Var2 = this.x0;
                    this.f2 = cm.U1(ka9Var2 != null ? ka9Var2.getHiddenAvatarSizeDp() : 24.0f, 96.0f, Q1) / 100.0f;
                    f3 = 1.0f;
                    this.g2 = 1.0f - Q1;
                }
                r49 r49Var = this.d0;
                if (r49Var != null) {
                    if (this.J1) {
                        r49Var.setAlpha(this.W1);
                    } else {
                        r49Var.setAlpha(f3);
                    }
                }
                g69 g69Var4 = this.y0;
                if (g69Var4 != null) {
                    g69Var4.invalidate();
                }
                ga9 ga9Var3 = this.z0;
                if (ga9Var3 != null) {
                    ga9Var3.r = this.J1;
                    float l = Utilities.l((Q1 - 0.3f) / 0.7f);
                    if (ga9Var3.n != l) {
                        ga9Var3.n = l;
                        ga9Var3.invalidate();
                    }
                }
                float U1 = this.J1 ? cm.U1(A2(0), 1.12f, Q1) : (0.12f * Q1) + 1.0f;
                ValueAnimator valueAnimator3 = this.n2;
                if (valueAnimator3 == null || !valueAnimator3.isRunning()) {
                    this.b0.setScaleX(this.f2);
                    this.b0.setScaleY(this.f2);
                    k2();
                    this.b0.setTranslationY((float) Math.ceil(this.e2));
                    float M2 = (((this.f2 * 100.0f) / 42.0f) * cm.M(42.0f)) - cm.M(42.0f);
                    this.l0.setTranslationX(this.b0.getX() + cm.M(16.0f) + M2);
                    this.l0.setTranslationY(this.b0.getY() + cm.M(-10.0f) + M2);
                    this.m0.setTranslationX(this.b0.getX() + cm.M(28.0f) + M2);
                    this.m0.setTranslationY(this.b0.getY() + cm.M(26.5f) + M2);
                    this.n0.setTranslationX(this.b0.getX() + cm.M(28.0f) + M2);
                    this.n0.setTranslationY(this.b0.getY() + cm.M(24.0f) + M2);
                    this.o0.setTranslationX(this.b0.getX() + cm.M(28.0f) + M2);
                    this.o0.setTranslationY(this.b0.getY() + cm.M(24.0f) + M2);
                } else {
                    ValueAnimator valueAnimator4 = this.n2;
                    i69 i69Var = this.y6;
                    valueAnimator4.removeListener(i69Var);
                    this.n2.addListener(i69Var);
                }
                float O = ((cm.O(8.0f) + (this.b0.getScaleY() * this.b0.getHeight())) * (this.J1 ? this.W1 : Q1)) + ((float) Math.floor(translationY));
                this.i2 = nk4.z(1.0f, this.W1, 0.0f, (cm.M(7.0f) * Q1) + cm.M(1.3f) + O);
                this.k2 = (((float) Math.floor(cm.p * 11.0f)) * Q1) + O + cm.M(24.0f);
                float M3 = this.J1 ? (this.F6 - cm.M(109.0f)) + cm.M(48.0f) : -cm.O(46.0f);
                f89 f89Var = this.b7;
                if (f89Var != null) {
                    f89Var.setAlpha((int) (255.0f * Q1));
                }
                int measuredWidth2 = this.a.getMeasuredWidth();
                this.f.setScaleX(U1);
                this.f.setScaleY(U1);
                float U12 = this.J1 ? cm.U1(A2(1), 1.0f, Q1) : 1.0f;
                this.r.setScaleX(U12);
                this.r.setScaleY(U12);
                h3(0, Q1, false);
                FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
                float f11 = measuredWidth2 / f;
                float min2 = f11 - (((Math.min(this.f.getExactWidth(), layoutParams4.width) * U1) * 0.5f) + layoutParams4.leftMargin);
                float f12 = ((FrameLayout.LayoutParams) this.r.getLayoutParams()).width;
                float paddingLeft = (this.y5 || this.r.getExactWidth() > (f12 - ((float) this.r.getPaddingLeft())) - ((float) this.r.getPaddingRight())) ? 0.0f : this.r.getPaddingLeft();
                float min3 = f11 - ((Math.min(this.r.getExactWidth(), f12) * 0.5f) + (r7.leftMargin + paddingLeft));
                this.h2 = min2;
                this.j2 = min3;
                this.Y6 = paddingLeft;
                if (this.J1) {
                    min2 = cm.U1(B2(M3, 0, this.f), min2, Q1);
                    min3 = cm.U1(B2(M3, 1, this.r), min3, Q1);
                }
                ValueAnimator valueAnimator5 = this.n2;
                if (valueAnimator5 == null || !valueAnimator5.isRunning()) {
                    this.f.setTranslationX(min2);
                    this.f.setTranslationY(this.i2);
                    this.r.setTranslationX(x2(min3, this.Y6 * Q1));
                    this.r.setTranslationY(y2(this.k2));
                }
                FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
                int i4 = layoutParams5.width;
                int min4 = Math.min(layoutParams5.width, (int) ((((cm.R1() ? cm.M(490.0f) : cm.q.x) - cm.M(f2)) / this.f.getScaleX()) - (this.f.getTranslationX() + layoutParams5.leftMargin)));
                layoutParams5.width = min4;
                if (min4 != i4) {
                    this.f.requestLayout();
                }
                c4();
            }
            ValueAnimator valueAnimator6 = this.n2;
            if (valueAnimator6 == null || !valueAnimator6.isRunning()) {
                h3(0, Q1, true);
            }
        }
        i4(currentActionBarHeight);
        if (Q1 >= 1.0f) {
            this.i0.setAlpha(1.0f);
        }
    }

    public final void g4() {
        this.h0.setScaleX(this.f.getScaleX());
        this.h0.setScaleY(this.f.getScaleY());
        this.h0.b((this.f.getScaleX() * this.f.getRightDrawableX()) + this.f.getX(), (this.f.getHeight() - (this.f.getScaleY() * (this.f.getHeight() - this.f.getRightDrawableY()))) + this.f.getY());
    }

    public float getAvatarAnimationProgress() {
        return this.W1;
    }

    @Override // ez5
    public final qs8 getCloseIntoObject() {
        return null;
    }

    @Override // ez5
    public final String getInitialSearchString() {
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final zm0 getItemOptionsGlassColors() {
        return this.T5;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final f6c getResourceProvider() {
        return this.D0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        if (this.D0 != null) {
            return null;
        }
        l20 l20Var = new l20(this, (byte) 15);
        ArrayList arrayList = new ArrayList();
        s59 s59Var = this.R;
        if (s59Var != null) {
            arrayList.addAll(s59Var.getThemeDescriptions());
        }
        arrayList.add(new o7c(this.g1, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.U6));
        arrayList.add(new o7c(this.i0, 0, (Class[]) null, (Paint) null, new Drawable[]{this.t0}, (n7c) null, j6c.X7));
        arrayList.add(new o7c(this.s, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.fi));
        arrayList.add(new o7c(this.s, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.gi));
        arrayList.add(new o7c(this.s, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.hi));
        arrayList.add(new o7c(this.a, 262144, new Class[]{b3c.class}, new String[]{"textView"}, (Drawable[]) null, (n7c) null, j6c.r6));
        arrayList.add(new o7c(this.a, 262144, new Class[]{b3c.class}, new String[]{"textView"}, (Drawable[]) null, (n7c) null, j6c.j7));
        arrayList.add(new o7c(this.a, 262144, new Class[]{b3c.class}, new String[]{"textView"}, (Drawable[]) null, (n7c) null, j6c.i6));
        arrayList.add(new o7c(this.a, 262144, new Class[]{b3c.class}, new String[]{"textView"}, (Drawable[]) null, (n7c) null, j6c.o6));
        arrayList.add(new o7c(this.a, 262144, new Class[]{b3c.class}, new String[]{"imageView"}, (Drawable[]) null, (n7c) null, j6c.p6));
        arrayList.add(new o7c(this.a, 0, new Class[]{nta.class}, new String[]{"detailTextView"}, (Drawable[]) null, (n7c) null, j6c.t6));
        int i = j6c.Bi;
        arrayList.add(new o7c(this.a, 0, new Class[]{nta.class}, new String[]{"yesButton"}, (Drawable[]) null, (n7c) null, i));
        int i2 = j6c.xi;
        arrayList.add(new o7c(this.a, 131072, new Class[]{nta.class}, new String[]{"yesButton"}, (Drawable[]) null, (n7c) null, i2));
        int i3 = j6c.zi;
        arrayList.add(new o7c(this.a, 196608, new Class[]{nta.class}, new String[]{"yesButton"}, (Drawable[]) null, (n7c) null, i3));
        arrayList.add(new o7c(this.a, 0, new Class[]{nta.class}, new String[]{"noButton"}, (Drawable[]) null, (n7c) null, i));
        arrayList.add(new o7c(this.a, 131072, new Class[]{nta.class}, new String[]{"noButton"}, (Drawable[]) null, (n7c) null, i2));
        arrayList.add(new o7c(this.a, 196608, new Class[]{nta.class}, new String[]{"noButton"}, (Drawable[]) null, (n7c) null, i3));
        arrayList.add(new o7c(this.a, 0, new Class[]{g38.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, j6c.G6));
        arrayList.add(new o7c(this.a, 0, new Class[]{g38.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, j6c.H6));
        arrayList.add(new o7c(this.a, 0, new Class[]{wtc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, l20Var, j6c.h6));
        boolean z = this.r6;
        mu1 mu1Var = this.f;
        Drawable drawable = this.L;
        if (z) {
            arrayList.add(new o7c(mu1Var, 0, (Class[]) null, (Paint) null, new Drawable[]{drawable}, (n7c) null, j6c.xj));
            arrayList.add(new o7c(this.f, 0, (Class[]) null, (Paint) null, new Drawable[]{this.y}, (n7c) null, j6c.X5));
            return arrayList;
        }
        arrayList.add(new o7c(mu1Var, 0, (Class[]) null, (Paint) null, new Drawable[]{drawable}, (n7c) null, j6c.ji));
        arrayList.add(new o7c(this.f, 0, (Class[]) null, (Paint) null, new Drawable[]{this.y}, (n7c) null, j6c.ii));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getThemedColor(int i) {
        return j6c.u0(i, this.D0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Drawable getThemedDrawable(String str) {
        f6c f6cVar = this.D0;
        Drawable drawable = f6cVar != null ? f6cVar.getDrawable(str) : null;
        return drawable != null ? drawable : super.getThemedDrawable(str);
    }

    @Override // aza
    public final boolean h(TLRPC.ChatParticipant chatParticipant, boolean z, boolean z2, View view) {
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
                    this.E2 = j;
                    boolean z13 = j == getUserConfig().e();
                    if (dg2.T(this.I2)) {
                        channelParticipant = ((TLRPC.TL_chatChannelParticipant) chatParticipant).channelParticipant;
                        str = channelParticipant.rank;
                        z7 = channelParticipant instanceof TLRPC.TL_channelParticipantCreator;
                        z6 = z7 || (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin);
                        z3 = z13;
                        getMessagesController().X1(Long.valueOf(chatParticipant.user_id));
                        z9 = dg2.w(4, this.I2);
                        z10 = dg2.w(25, this.I2) && (!z6 || ((!z7 && channelParticipant.can_edit) || z3));
                        if (z7 || ((channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !channelParticipant.can_edit)) {
                            z9 = false;
                            z10 = false;
                        }
                        if ((z3 || (channelParticipant instanceof TLRPC.TL_channelParticipantSelf)) && dg2.h(this.I2)) {
                            z10 = true;
                        }
                        z8 = dg2.w(2, this.I2) && (!((channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) || z7) || channelParticipant.can_edit);
                        chat = this.I2;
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
                        TLRPC.Chat chat2 = this.I2;
                        z8 = chat2.creator || ((chatParticipant instanceof TLRPC.TL_chatParticipant) && (dg2.w(2, chat2) || chatParticipant.inviter_id == getUserConfig().e()));
                        TLRPC.Chat chat3 = this.I2;
                        z9 = chat3.creator;
                        z10 = (dg2.w(25, chat3) && (!z6 || ((!z7 && chatParticipant.inviter_id == getUserConfig().e()) || z3))) || (z3 && dg2.h(this.I2));
                        chat = this.I2;
                        z11 = chat.creator;
                        channelParticipant = null;
                    }
                    if (!z3) {
                        z12 = z8;
                    } else if (dg2.h(chat) || (z6 && dg2.w(25, this.I2))) {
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
                    t49 t49Var = new t49(this, channelParticipant2, X1, chatParticipant, z15, str);
                    String str2 = str;
                    Drawable b1 = view.getParent() instanceof bn9 ? ((bn9) view.getParent()).b1(view, false) : null;
                    y56 K = y56.K(this, view);
                    K.Z(b1);
                    K.w = false;
                    K.l(R.drawable.msg_discussion, on6.M0(2131745199, null), new u49(this, X1, b), !z3);
                    if (!z3 && (z9 || z10 || z11 || z12)) {
                        K.k();
                    }
                    K.l((z6 || !TextUtils.isEmpty(str2)) ? R.drawable.menu_tag_edit : R.drawable.menu_tag_plus, on6.M0(z6 ? 2131751261 : TextUtils.isEmpty(str2) ? 2131754393 : 2131751234, null), new ka7(this, X1, str2, z6, z7), z10);
                    K.l(R.drawable.msg_admins, on6.M0(z15 ? 2131751263 : 2131745145, null), new pr8(t49Var, (byte) 20), z9);
                    K.l(R.drawable.msg_permissions, on6.M0(2131752515, null), new uf8((Object) this, (Object) channelParticipant2, (Object) chatParticipant, (Object) X1, (Object) t49Var, (byte) 9), z11);
                    K.m(R.drawable.msg_remove, new k39(this, chatParticipant, (byte) 3), on6.M0(2131748740, null), z12, true);
                    K.j0 = v18.T2;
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

    public final boolean h2() {
        View view;
        if ((this.M0 || (!cm.R1() && !this.r2)) && this.i0.getImageReceiver().D() && !cm.D1()) {
            this.J0 = true;
            this.s2 = true;
            int i = 0;
            while (true) {
                if (i >= this.a.getChildCount()) {
                    view = null;
                    break;
                }
                if (RecyclerView.U(this.a.getChildAt(i)) == 0) {
                    view = this.a.getChildAt(i);
                    break;
                }
                i++;
            }
            if (view != null) {
                u59 u59Var = this.a;
                View I = u59Var.I(view);
                co9 W = I != null ? u59Var.W(I) : null;
                if (W != null) {
                    Integer num = (Integer) this.c2.get(Integer.valueOf(W.b()));
                    if (num != null) {
                        this.S1 = true;
                        this.a.C0(0, -(((this.a.getPaddingTop() - view.getTop()) - this.actionBar.getMeasuredHeight()) + num.intValue()), i83.h);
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
    public final void h3(int i, float f, boolean z) {
        float scaleX;
        float f2;
        int i2;
        int i3;
        int ceil;
        ValueAnimator valueAnimator;
        if (this.T1 > v2() || ((valueAnimator = this.n2) != null && valueAnimator.isRunning())) {
            scaleX = this.f.getScaleX();
        } else {
            if (f < 1.0f) {
                f2 = 1.12f;
                scaleX = 1.0f;
                int M = !cm.R1() ? cm.M(490.0f) : cm.q.x;
                z2b z2bVar = this.simpleActionBar;
                int max = M - (((int) Math.max(cm.M(64.0f), (z2bVar == null ? z2bVar.C().getTargetPillWidth() : cm.M(46.0f)) + cm.M(18.0f))) << 1);
                int i4 = (int) (max / (i == 0 ? scaleX : 1.0f));
                if (i == 0) {
                    i2 = i;
                } else {
                    int M2 = M - (cm.M(18.0f) << 1);
                    int i5 = (int) (M2 / f2);
                    i2 = M2;
                    i = i5;
                }
                i83 i83Var = i83.i;
                int X1 = cm.X1(i83Var.getInterpolation(f), i4, i);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f.getLayoutParams();
                int i6 = layoutParams.width;
                layoutParams.width = (int) Math.ceil(X1);
                if (z) {
                    int min = Math.min(layoutParams.width, (int) (((M - cm.M(18.0f)) / this.f.getScaleX()) - (this.f.getTranslationX() + layoutParams.leftMargin)));
                    layoutParams.width = min;
                    if (min != i6) {
                        this.f.requestLayout();
                    }
                }
                int X12 = cm.X1(i83Var.getInterpolation(f), max, i2);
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
        if (!cm.R1()) {
        }
        z2b z2bVar2 = this.simpleActionBar;
        int max2 = M - (((int) Math.max(cm.M(64.0f), (z2bVar2 == null ? z2bVar2.C().getTargetPillWidth() : cm.M(46.0f)) + cm.M(18.0f))) << 1);
        int i42 = (int) (max2 / (i == 0 ? scaleX : 1.0f));
        if (i == 0) {
        }
        i83 i83Var2 = i83.i;
        int X13 = cm.X1(i83Var2.getInterpolation(f), i42, i);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
        int i62 = layoutParams3.width;
        layoutParams3.width = (int) Math.ceil(X13);
        if (z) {
        }
        int X122 = cm.X1(i83Var2.getInterpolation(f), max2, i2);
        FrameLayout.LayoutParams layoutParams22 = (FrameLayout.LayoutParams) this.r.getLayoutParams();
        i3 = layoutParams22.width;
        ceil = (int) Math.ceil(X122);
        layoutParams22.width = ceil;
        if (i3 == ceil) {
        }
    }

    public final void h4() {
        if (this.t1 || !dg2.c0(this.I2)) {
            return;
        }
        t38 notificationsController = getNotificationsController();
        notificationsController.getMessagesStorage().a.b(new ei2((Object) notificationsController, -this.i1, (Object) new l59(this, (byte) 0), (byte) 6));
    }

    public final void i2() {
        TLRPC.Chat chat = this.I2;
        if (chat == null || !chat.megagroup) {
            return;
        }
        TLRPC.ChatFull chatFull = this.y2;
        if (!(chatFull instanceof TLRPC.TL_channelFull) || chatFull.participants == null) {
            return;
        }
        for (int i = 0; i < this.y2.participants.participants.size(); i++) {
            TLRPC.ChatParticipant chatParticipant = this.y2.participants.participants.get(i);
            this.F1.k(chatParticipant.user_id, chatParticipant);
        }
    }

    public final void i4(float f) {
        u79 u79Var;
        ValueAnimator valueAnimator;
        if (this.t2 || ((u79Var = this.Q) != null && (valueAnimator = u79Var.h) != null && valueAnimator.isRunning())) {
            ViewGroup.LayoutParams layoutParams = this.Q.getLayoutParams();
            layoutParams.width = this.a.getMeasuredWidth();
            layoutParams.height = (int) (this.T1 + f);
            this.Q.requestLayout();
        }
        h89 h89Var = this.g1;
        if (h89Var != null) {
            h89Var.I.setTranslate(0.0f, this.e2 - h89Var.y);
            h89 h89Var2 = this.g1;
            RadialGradient radialGradient = h89Var2.H;
            if (radialGradient != null) {
                radialGradient.setLocalMatrix(h89Var2.I);
            }
            this.g1.invalidate();
        }
        g4();
        Z3();
        s4();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isActionBarCrossfadeEnabled() {
        return !this.t2;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        int u0;
        if (this.t2) {
            return false;
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null && aVar.B()) {
            u0 = j6c.u0(j6c.q8, this.D0);
        } else {
            if (this.O5 && n2() > 0.5f) {
                return false;
            }
            if (this.r6 || this.X5 > 0.5f) {
                u0 = j6c.u0(j6c.X5, this.D0);
            } else {
                uo7 uo7Var = this.I6;
                u0 = uo7Var != null ? uo7Var.d(j6c.I.o()) : j6c.u0(j6c.m8, this.D0);
            }
        }
        return lq2.h(u0) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0053, code lost:
    
        if (r3.contains((int) r7.getX(), ((int) r7.getY()) - r6.actionBar.getMeasuredHeight()) != false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0021, code lost:
    
        if (r6.z0.b(r7.getX() - r0[0], r7.getY() - r0[1]) == false) goto L7;
     */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        s59 s59Var;
        if (this.z0 != null && motionEvent != null) {
            float[] fArr = this.C6;
            s2(fArr);
        }
        e69 e69Var = this.r0;
        Rect rect = this.P2;
        if (e69Var != null && e69Var.getVisibility() == 0 && this.r0.getRealCount() > 1) {
            this.r0.getHitRect(rect);
            if (motionEvent != null) {
            }
        }
        if (this.Q4 != -1 && (s59Var = this.R) != null) {
            if (s59Var.z0()) {
                this.R.getHitRect(rect);
                if (motionEvent == null || rect.contains((int) motionEvent.getX(), ((int) motionEvent.getY()) - this.actionBar.getMeasuredHeight())) {
                    s59 s59Var2 = this.R;
                    return s59Var2.getSelectedTab() == s59Var2.z0.getFirstTabId();
                }
            }
            return false;
        }
        return true;
    }

    public final boolean j2() {
        aw5 aw5Var;
        if (this.M1 == 0 || (aw5Var = this.parentLayout) == null || aw5Var.getFragmentStack() == null || this.parentLayout.getFragmentStack().size() < 2 || !(this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2) instanceof zw1)) {
            return false;
        }
        finishFragment();
        return true;
    }

    public final void j3(boolean z) {
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.h1));
        if (X1 != null) {
            if (this.v2 && !ep7.K2(X1)) {
                if (!this.n1 || z) {
                    ek.r(this, false, this.I2, X1, this.H2 != null, true, false, true, new p59(this, X1));
                    return;
                } else {
                    getMessagesController().u5(new wh6(this, (byte) 28), this.h1);
                    finishFragment();
                    return;
                }
            }
            if (this.n1) {
                getMessagesController().u5(null, this.h1);
                if (d51.a(this)) {
                    d51.d(this, false).j();
                    return;
                }
                return;
            }
            if (this.o1) {
                ek.g0(this, this.h1, X1, null, this.H2, false, null, new gh1(this, (byte) 5), this.D0);
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.D0, getParentActivity());
            String M0 = on6.M0(2131753678, null);
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = M0;
            eeVar.X = cm.V2(on6.a0("AreYouSureBlockContact2", null, 2131754104, gz2.m(0, X1.first_name, X1.last_name)));
            alertDialog$Builder.j(on6.M0(2131753679, null), new s49(this, (byte) 11));
            alertDialog$Builder.g(on6.M0(2131752564, null), null);
            showDialog(eeVar);
            TextView textView = (TextView) eeVar.d(-1);
            if (textView != null) {
                m7c.X(textView, j6c.k7, this.D0);
            }
        }
    }

    public final void j4() {
        float min = Math.min(this.g2, 0.25f) / 0.25f;
        boolean z = this.t1;
        ka9 ka9Var = this.x0;
        if (z) {
            ka9Var.setAlpha(1.0f - min);
            this.x0.setBlurIntensity(0.0f);
            this.x0.setGooeyEnabled(false);
            this.x0.setVisibility(this.g2 >= 1.0f ? 8 : 0);
        } else {
            ka9Var.setHideProgress(this.g2);
        }
        g69 g69Var = this.y0;
        if (g69Var != null && this.M1 != 2) {
            float f = this.g2;
            g69Var.setAlpha(f > 0.0f ? cm.U1(1.0f, 0.0f, cm.A1(f, 0.0f, 0.5f)) : 1.0f);
        }
        l4();
    }

    @Override // hv6
    public final ca5 k() {
        return getBaseSimpleGlass().e();
    }

    public final void k2() {
        if (this.a == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b0.getLayoutParams();
        float f = fr1.f(layoutParams.width, this.f2, 0.5f, this.a.getMeasuredWidth() / 2.0f);
        this.d2 = f;
        if (this.J1) {
            f = cm.U1(this.F6, f, this.W1);
            this.d2 = f;
        }
        this.b0.setTranslationX(f);
    }

    public final void k3(boolean z) {
        boolean z2 = false;
        if (this.h1 != 0) {
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.h1));
            if (X1 != null) {
                TLRPC.UserFull userFull = this.z2;
                if (userFull != null && userFull.video_calls_available) {
                    z2 = true;
                }
                u5d.m(X1, z, z2, getParentActivity(), this.z2, getAccountInstance());
                return;
            }
            return;
        }
        if (this.i1 != 0) {
            bg2 g1 = getMessagesController().g1(this.i1, false, null);
            TLRPC.Chat chat = this.I2;
            if (g1 != null) {
                u5d.l(chat, null, false, null, getParentActivity(), this, getAccountInstance());
                return;
            }
            k5 accountInstance = getAccountInstance();
            if (getParentActivity() != null) {
                v76.x0(getParentActivity(), -chat.id, accountInstance, new xj8((Object) chat, (Object) this, (Object) accountInstance, (byte) 20));
            }
        }
    }

    public final void k4() {
        if (this.simpleActionBar != null) {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null && aVar.getVisibility() != 4) {
                this.actionBar.setVisibility(4);
            }
            float Q1 = 1.0f - ((1.0f - Q1()) * this.simpleActionBar.getActionModeFactor());
            gfa gfaVar = this.c0;
            if (gfaVar == null || this.U1 == Q1) {
                return;
            }
            this.U1 = Q1;
            gfaVar.invalidate();
        }
    }

    public final int l2() {
        if (this.h1 == 0 || this.u0 == null || this.v1) {
            return cm.M(74 + ((this.O4 || this.P4) ? 25 : 0));
        }
        return 0;
    }

    public final void l3() {
        TLRPC.UserFull userFull = this.z2;
        if (userFull == null || !muc.c(userFull)) {
            if (this.I2 != null) {
                rr5.h.a();
            }
            showDialog(new u75(getParentActivity(), this.currentAccount, a(), null, null));
        } else {
            org.telegram.ui.ActionBar.e S = LaunchActivity.S();
            if (S != null) {
                y40.w(on6.a0(null, null, 2131743264, gl3.s(a())), d51.b0(S), R.raw.error, 36);
            }
        }
    }

    public final void l4() {
        float f = 0.0f;
        if (!this.t1 && !this.J1) {
            int l2 = l2();
            f = l2 > 0 ? dff.a(1.0f - (this.T1 / l2), 0.0f, 1.0f) : dff.a((this.g2 - 0.6f) / 0.4f, 0.0f, 1.0f);
        }
        float f2 = this.X5;
        if (f2 != f) {
            boolean z = ((f2 > 0.5f ? 1 : (f2 == 0.5f ? 0 : -1)) > 0) != ((f > 0.5f ? 1 : (f == 0.5f ? 0 : -1)) > 0);
            this.X5 = f;
            mu1 mu1Var = this.f;
            if (mu1Var != null) {
                mu1Var.setTextColor(this.a6);
            }
            f69 f69Var = this.r;
            if (f69Var != null) {
                f69Var.setTextColor(this.b6);
            }
            e4();
            if (z) {
                v18.e().k(v18.w4, Boolean.TRUE);
            }
            h89 h89Var = this.g1;
            if (h89Var != null) {
                h89Var.invalidate();
            }
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
        }
        o4();
        n4();
    }

    public final int m2(ImageReceiver imageReceiver) {
        return imageReceiver.s() instanceof rwc ? ((rwc) imageReceiver.s()).a.a() : cm.p(this.i0.getImageReceiver().m());
    }

    public final void m3(boolean z) {
        boolean[] zArr = {true};
        getMessagesController().k(this.I2.id, getUserConfig().f(), null, this, true, new w37((Object) this, z, (Object) zArr, (byte) 16), new vg((Object) this, (Object) zArr, z, (Object) this.parentLayout.getLastFragment(), (byte) 5));
        v18.e().k(v18.N4, new Object[0]);
    }

    public final void m4() {
        s59 s59Var = this.R;
        if (s59Var == null || this.v6 == 0) {
            return;
        }
        int i = 0;
        if (s59Var.isAttachedToWindow()) {
            int max = Math.max(0, this.R.getTopPanelShift()) + (this.K5 ? cm.M(44.0f) : 0);
            i = this.R.getParent() == this.a ? Math.max(0, max - Math.max(0, (int) this.R.getY())) : max;
        }
        int i2 = this.v6 + i;
        M3(i2, this.Y5);
        M3(i2, this.t6);
    }

    public final float n2() {
        if (this.J5.a != null) {
            return this.L5;
        }
        return 0.0f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x0052, code lost:
    
        if (r18 <= cm.M(76.0f)) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n3(View view, float f, float f2, boolean z) {
        long j;
        float f3;
        float f4;
        long j2 = this.l1;
        if (j2 == 0) {
            j2 = this.h1;
            if (j2 == 0) {
                j2 = -this.i1;
            }
        }
        long j3 = j2;
        boolean p2 = getMessagesController().p2(j3, this.j1, null);
        if (z) {
            if (this.t1 || p2) {
                boolean z2 = !p2;
                getNotificationsController().G(j3, this.j1, z2);
                d51.A(this, z2, null).j();
                h4();
                this.d0.setNotifications(p2);
                return;
            }
        } else if (on6.a0) {
        }
        if (on6.a0 || f < view.getMeasuredWidth() - cm.M(76.0f)) {
            uf2 uf2Var = new uf2(getParentActivity(), this.currentAccount, null, true, new mk2((Object) this, j3, (byte) 6), this.D0);
            uf2Var.e(j3, this.j1, this.q5);
            if (cm.R1()) {
                ViewGroup view2 = this.parentLayout.getView();
                f3 = view2.getX() + view2.getPaddingLeft() + f;
                f4 = view2.getY() + view2.getPaddingTop() + f2;
            } else {
                f3 = f;
                f4 = f2;
            }
            if (z) {
                f4 += this.d0.getHeight() - cm.M(12.0f);
            }
            uf2Var.d(this, view, f3, f4, z);
            return;
        }
        g38 g38Var = (g38) view;
        boolean z3 = g38Var.e.h;
        boolean z4 = !z3;
        boolean x = getNotificationsController().x(j3, null, false, false);
        String p = t38.p(j3, this.j1, false);
        int i = this.currentAccount;
        if (z3) {
            SharedPreferences.Editor edit = ep7.s1(i).c4.edit();
            if (x) {
                edit.putInt("notify2_" + p, 2);
                j = 1;
            } else {
                edit.remove("notify2_" + p);
                j = 0L;
            }
            getNotificationsController().N(j3);
            if (this.j1 == 0) {
                getMessagesStorage().J1(j3, j);
                TLRPC.Dialog dialog = (TLRPC.Dialog) getMessagesController().W.f(j3);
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
            SharedPreferences.Editor edit2 = ep7.s1(i).c4.edit();
            if (x) {
                edit2.remove("notify2_" + p);
            } else {
                edit2.putInt("notify2_" + p, 0);
            }
            if (this.j1 == 0) {
                getMessagesStorage().J1(j3, 0L);
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) getMessagesController().W.f(j3);
                if (dialog2 != null) {
                    dialog2.notify_settings = new TLRPC.TL_peerNotifySettings();
                }
            }
            edit2.apply();
        }
        h4();
        getNotificationsController().c0(j3, this.j1, true);
        g38Var.setChecked(z4);
        t4(true);
    }

    public final void n4() {
        if (this.Y5 == null || this.t6 == null) {
            return;
        }
        if (this.K5) {
            int u0 = j6c.u0(j6c.U6, this.D0);
            float n2 = n2();
            if (n2 > 0.0f) {
                Bitmap bitmap = this.J5.a;
                u0 = lq2.f(n2, u0, bitmap == null ? 0 : bitmap.getPixel(bitmap.getWidth() / 2, 0));
            }
            y95 y95Var = this.U5;
            if (y95Var.b != u0) {
                y95Var.a(u0);
                h95[] h95VarArr = {this.V5, this.W5};
                for (int i = 0; i < 2; i++) {
                    h95 h95Var = h95VarArr[i];
                    if (h95Var != null) {
                        h95Var.updateColors();
                        h95Var.invalidateSelf();
                    }
                }
            }
        }
        s59 s59Var = this.R;
        boolean z = s59Var != null && s59Var.getParent() == this.a && this.R.isAttachedToWindow();
        float max = Math.max(Math.min(this.X5, this.l6), this.q6);
        this.Y5.setAlpha(z ? 0.0f : max);
        this.Y5.setVisibility((z || max <= 0.0f) ? 8 : 0);
        this.t6.setAlpha(z ? max : 0.0f);
        if (z) {
            this.t6.setTranslationY(-(this.R.getY() + this.a.getY()));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean needDelayOpenAnimation() {
        return this.M1 == 0;
    }

    public final pm o2(long j) {
        if (this.K == null) {
            pm pmVar = new pm(cm.M(17.0f), 2, this.f, false);
            this.K = pmVar;
            int M = cm.M(1.0f);
            pmVar.M = 0;
            pmVar.N = M;
            if (this.K0) {
                this.K.a();
            }
        }
        pm pmVar2 = this.K;
        if (j != 0) {
            pmVar2.j(j, false);
        } else {
            pmVar2.g(null, false);
        }
        e4();
        return this.K;
    }

    public final void o3() {
        String str;
        TLRPC.UserFull userFull;
        try {
            if (this.h1 != 0) {
                TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.h1));
                if (X1 == null) {
                    return;
                }
                if (this.J2 == null || (userFull = this.z2) == null || TextUtils.isEmpty(userFull.about)) {
                    str = String.format("https://" + getMessagesController().S2 + "/%s", muc.p(X1));
                } else {
                    str = String.format("%s https://" + getMessagesController().S2 + "/%s", this.z2.about, muc.p(X1));
                }
            } else if (this.i1 != 0) {
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.i1));
                if (M0 == null) {
                    return;
                }
                TLRPC.ChatFull chatFull = this.y2;
                if (chatFull == null || TextUtils.isEmpty(chatFull.about)) {
                    str = String.format("https://" + getMessagesController().S2 + "/%s", dg2.K(M0, false));
                } else {
                    str = String.format("%s\nhttps://" + getMessagesController().S2 + "/%s", this.y2.about, dg2.K(M0, false));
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
            startActivityForResult(Intent.createChooser(intent, on6.M0(2131752957, null)), 500);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final void o4() {
        if (this.simpleActionBar == null || this.d6 == null) {
            return;
        }
        q89 q89Var = this.i6;
        if (q89Var != null) {
            float u2 = u2();
            if (q89Var.n != u2) {
                q89Var.n = u2;
                q89Var.b();
            }
            q89 q89Var2 = this.i6;
            float n2 = n2();
            if (q89Var2.o != n2) {
                q89Var2.o = n2;
                q89Var2.b();
            }
        }
        int f = lq2.f(Math.max(this.X5, this.q6), this.Z5, q2(j6c.A6));
        if (this.c6 != f) {
            this.c6 = f;
            this.simpleActionBar.b0(f, false);
        }
        int j = this.e6.j();
        if (this.k6 != j) {
            this.k6 = j;
            this.simpleActionBar.f0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        fz5 fz5Var = this.u0;
        if (fz5Var != null) {
            fz5Var.h(i, i2, intent);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        s59 s59Var;
        hya hyaVar;
        if (super.onBackPressed(z)) {
            s59 s59Var2 = this.R;
            if (s59Var2 == null || (hyaVar = s59Var2.z0) == null || !hyaVar.s0) {
                if (s59Var2 == null || !s59Var2.t0()) {
                    if (this.Q4 == -1 || (s59Var = this.R) == null || !s59Var.p1) {
                        return this.actionBar.isEnabled();
                    }
                    if (z) {
                        s59Var.E(true);
                    }
                } else if (z) {
                    if (!this.R.h0()) {
                        this.R.I();
                        return false;
                    }
                    if (getParentActivity() != null && this.visibleDialog == null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.D0, getParentActivity());
                        String M0 = on6.M0(2131745882, null);
                        ee eeVar = alertDialog$Builder.a;
                        eeVar.V = M0;
                        eeVar.X = on6.M0(2131745883, null);
                        alertDialog$Builder.j(on6.M0(2131751365, null), new s49(this, (byte) 7));
                        alertDialog$Builder.g(on6.M0(2131752564, null), null);
                        showDialog(eeVar);
                        TextView textView = (TextView) eeVar.d(-1);
                        if (textView != null) {
                            m7c.X(textView, j6c.k7, this.D0);
                            return false;
                        }
                    }
                }
            } else if (z) {
                X3();
                return false;
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        UndoView undoView = this.P;
        if (undoView != null) {
            undoView.d(0, true);
        }
        super.onBecomeFullyHidden();
        this.Q6 = false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        View view;
        super.onBecomeFullyVisible();
        F4();
        this.Q6 = true;
        a2();
        if (!this.M0 || this.u5 || (view = this.fragmentView) == null) {
            return;
        }
        this.u5 = true;
        this.b5 = true;
        view.requestLayout();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        View m;
        super.onConfigurationChanged(configuration);
        s59 s59Var = this.R;
        if (s59Var != null) {
            s59Var.onConfigurationChanged(configuration);
        }
        G2();
        if (this.r2 && this.t2 && (m = this.c.m(0)) != null) {
            this.a.scrollBy(0, m.getTop() - v2());
        }
        View view = this.fragmentView;
        if (view == null) {
            return;
        }
        view.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 9));
    }

    /* JADX WARN: Code restructure failed: missing block: B:173:0x0535, code lost:
    
        if (((t3b) r0.getSubtitleTextView()).getLeftDrawable() != null) goto L191;
     */
    /* JADX WARN: Removed duplicated region for block: B:280:0x088c  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0876  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AnimatorSet onCustomTransitionAnimation(boolean z, Runnable runnable) {
        org.telegram.ui.ActionBar.a aVar;
        t7 t7Var;
        n89 n89Var;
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
        bp3 bp3Var;
        tn3 tn3Var;
        byte b = 1;
        if (!this.M0) {
            x4();
            if (this.M1 != 0 && this.P1 && !this.t2 && !this.Q1) {
                ImageView imageView = this.m0;
                if (imageView != null) {
                    imageView.setAlpha(1.0f);
                }
                ImageView imageView2 = this.l0;
                if (imageView2 != null) {
                    imageView2.setAlpha(1.0f);
                }
                ImageView imageView3 = this.o0;
                if (imageView3 != null) {
                    imageView3.setAlpha(1.0f);
                    this.o0.setScaleX(1.0f);
                    this.o0.setScaleY(1.0f);
                }
                ImageView imageView4 = this.n0;
                if (imageView4 != null) {
                    imageView4.setAlpha(1.0f);
                    this.n0.setScaleX(1.0f);
                    this.n0.setScaleY(1.0f);
                }
                this.o5 = null;
                aw5 aw5Var = this.parentLayout;
                if (aw5Var != null && aw5Var.getFragmentStack().size() >= 2) {
                    Object obj2 = (org.telegram.ui.ActionBar.e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2);
                    if (obj2 instanceof t12) {
                        this.p5 = (t12) obj2;
                    }
                    if (obj2 instanceof iv6) {
                        obj2 = ((iv6) obj2).Q;
                    }
                    if ((obj2 instanceof bp3) && (tn3Var = (bp3Var = (bp3) obj2).K3) != null) {
                        ao3 ao3Var = tn3Var.a;
                        if (wz8.B(ao3Var)) {
                            this.o5 = bp3Var;
                            this.p5 = ao3Var;
                        }
                    }
                }
                Object obj3 = this.p5;
                if (obj3 == null || ((org.telegram.ui.ActionBar.e) obj3).getActionBar() == null) {
                    aVar = null;
                } else {
                    aVar = ((org.telegram.ui.ActionBar.e) this.p5).getActionBar();
                    aVar.setSkipDrawChild(true);
                }
                t12 t12Var = this.p5;
                boolean z3 = (t12Var instanceof zw1) && ((zw1) t12Var).e != null;
                if (t12Var != null) {
                    ImageView imageView5 = this.m0;
                    if (imageView5 != null) {
                        if (!(t12Var instanceof zw1) || (chat = ((zw1) t12Var).e) == null || chat.linked_community_id == 0) {
                            imageView5.setTag(null);
                            this.m0.setVisibility(8);
                        } else {
                            imageView5.setTag(1);
                            this.m0.setVisibility(0);
                        }
                    }
                    if (this.p0 != null) {
                        t12 t12Var2 = this.p5;
                        if ((t12Var2 instanceof zw1) && dg2.p0(((zw1) t12Var2).e)) {
                            this.l0.setTag(null);
                            this.l0.setVisibility(8);
                        } else {
                            TLRPC.EncryptedChat encryptedChat = this.H2;
                            if (encryptedChat != null) {
                                this.p0.b(encryptedChat.ttl);
                                this.l0.setTag(1);
                                this.l0.setVisibility(0);
                            } else {
                                TLRPC.UserFull userFull = this.z2;
                                if (userFull != null) {
                                    this.p0.b(userFull.ttl_period);
                                    if (!this.N1 || this.z2.ttl_period == 0) {
                                        this.l0.setTag(null);
                                        this.l0.setVisibility(8);
                                    } else {
                                        this.l0.setTag(1);
                                        this.l0.setVisibility(0);
                                    }
                                } else {
                                    TLRPC.ChatFull chatFull = this.y2;
                                    if (chatFull != null) {
                                        this.p0.b(chatFull.ttl_period);
                                        if (!this.N1 || this.y2.ttl_period == 0) {
                                            this.l0.setTag(null);
                                            this.l0.setVisibility(8);
                                        } else {
                                            this.l0.setTag(1);
                                            this.l0.setVisibility(0);
                                        }
                                    } else {
                                        this.l0.setTag(null);
                                        this.l0.setVisibility(8);
                                    }
                                }
                            }
                        }
                    }
                    z4();
                }
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.setDuration(this.M1 == 2 ? 250L : 180L);
                this.a.setLayerType(2, null);
                if (z) {
                    this.F6 = 0.0f;
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.r.getLayoutParams();
                    t7Var = null;
                    layoutParams.rightMargin = (int) ((cm.p * (-21.0f)) + cm.M(8.0f));
                    this.r.setLayoutParams(layoutParams);
                    if (this.M1 != 2) {
                        j = 0;
                        int ceil = (int) Math.ceil((cm.p * 21.0f) + (cm.q.x - cm.M(117.0f)));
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
                        this.V1 = v2();
                    } else {
                        str = "avatarAnimationProgress";
                        j = 0;
                        f = 1.0f;
                        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
                        layoutParams3.width = (int) ((cm.q.x - cm.M(32.0f)) / 1.38f);
                        this.f.setLayoutParams(layoutParams3);
                    }
                    this.fragmentView.setBackgroundColor(0);
                    setAvatarAnimationProgress(0.0f);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(ObjectAnimator.ofFloat(this, str, 0.0f, 1.0f));
                    ei9 ei9Var = this.s;
                    if (ei9Var != null && ei9Var.getTag() == null) {
                        this.s.setScaleX(0.2f);
                        this.s.setScaleY(0.2f);
                        this.s.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.s, (Property<ei9, Float>) View.SCALE_X, f));
                        arrayList.add(ObjectAnimator.ofFloat(this.s, (Property<ei9, Float>) View.SCALE_Y, f));
                        arrayList.add(ObjectAnimator.ofFloat(this.s, (Property<ei9, Float>) View.ALPHA, f));
                    }
                    g69 g69Var = this.y0;
                    if (g69Var != null && this.M1 == 2) {
                        g69Var.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.y0, (Property<g69, Float>) View.ALPHA, f));
                    }
                    if (this.M1 == 2) {
                        this.v0 = m2(this.i0.getImageReceiver());
                        this.f.setTextColor(-1);
                        this.r.setTextColor(-1275068417);
                        this.actionBar.I(1090519039, false);
                        f89 f89Var = this.b7;
                        if (f89Var != null) {
                            f89Var.a(603979775);
                        }
                        u79 u79Var = this.Q;
                        u79Var.I = true;
                        u79Var.setVisibility(0);
                    }
                    byte b2 = this.M1;
                    mu1 mu1Var = this.f;
                    if (b2 == 2) {
                        mu1Var.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.f, (Property<mu1, Float>) View.ALPHA, f));
                    } else {
                        mu1Var.setAlpha(f);
                    }
                    if (this.y0 != null) {
                        long a = a();
                        g69 g69Var2 = this.y0;
                        if (a > j) {
                            g69Var2.setAlpha(0.0f);
                            f2 = 1.0f;
                            arrayList.add(ObjectAnimator.ofFloat(this.y0, (Property<g69, Float>) View.ALPHA, 1.0f));
                        } else {
                            f2 = 1.0f;
                            g69Var2.setAlpha(1.0f);
                            this.y0.setFragmentTransitionProgress(0.0f);
                            arrayList.add(ObjectAnimator.ofFloat(this.y0, "fragmentTransitionProgress", 1.0f));
                        }
                    } else {
                        f2 = 1.0f;
                    }
                    ga9 ga9Var = this.z0;
                    if (ga9Var != null) {
                        ga9Var.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.z0, (Property<ga9, Float>) View.ALPHA, f2));
                    }
                    if (this.l0.getTag() != null) {
                        arrayList.add(ObjectAnimator.ofFloat(this.l0, (Property<ImageView, Float>) View.ALPHA, 1.0f, 0.0f));
                        arrayList.add(ObjectAnimator.ofFloat(this.l0, (Property<ImageView, Float>) View.SCALE_X, 0.85f, 0.0f));
                        arrayList.add(ObjectAnimator.ofFloat(this.l0, (Property<ImageView, Float>) View.SCALE_Y, 0.85f, 0.0f));
                    }
                    if (this.m0.getTag() != null) {
                        arrayList.add(ObjectAnimator.ofFloat(this.m0, (Property<ImageView, Float>) View.ALPHA, 1.0f, 0.0f));
                        arrayList.add(ObjectAnimator.ofFloat(this.m0, (Property<ImageView, Float>) View.SCALE_X, 1.0f, 0.0f));
                        arrayList.add(ObjectAnimator.ofFloat(this.m0, (Property<ImageView, Float>) View.SCALE_Y, 1.0f, 0.0f));
                    }
                    if (this.o0.getTag() != null) {
                        arrayList.add(ObjectAnimator.ofFloat(this.o0, (Property<ImageView, Float>) View.ALPHA, 1.0f, 0.0f));
                        arrayList.add(ObjectAnimator.ofFloat(this.o0, (Property<ImageView, Float>) View.SCALE_X, 1.0f, 0.0f));
                        arrayList.add(ObjectAnimator.ofFloat(this.o0, (Property<ImageView, Float>) View.SCALE_Y, 1.0f, 0.0f));
                    }
                    if (this.n0.getTag() != null) {
                        arrayList.add(ObjectAnimator.ofFloat(this.n0, (Property<ImageView, Float>) View.ALPHA, 1.0f, 0.0f));
                        arrayList.add(ObjectAnimator.ofFloat(this.n0, (Property<ImageView, Float>) View.SCALE_X, 1.0f, 0.0f));
                        arrayList.add(ObjectAnimator.ofFloat(this.n0, (Property<ImageView, Float>) View.SCALE_Y, 1.0f, 0.0f));
                    }
                    if (this.P0 && (this.i1 != j || z3)) {
                        this.T0.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.T0, (Property<g3b, Float>) View.ALPHA, 1.0f));
                    }
                    if (this.Q0) {
                        this.U0.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.U0, (Property<g3b, Float>) View.ALPHA, 1.0f));
                    }
                    if (this.R0) {
                        this.V0.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.V0, (Property<g3b, Float>) View.ALPHA, 1.0f));
                    }
                    if (this.b1.getTag() != null) {
                        this.b1.setAlpha(0.0f);
                        f3 = 1.0f;
                        arrayList.add(ObjectAnimator.ofFloat(this.b1, (Property<ImageView, Float>) View.ALPHA, 1.0f));
                    } else {
                        f3 = 1.0f;
                    }
                    d69 d69Var = this.i0;
                    if (d69Var != null) {
                        d69Var.setCrossfadeProgress(f3);
                        arrayList.add(ObjectAnimator.ofFloat(this.i0, c79.k0, 0.0f));
                    }
                    t12 t12Var3 = this.p5;
                    if (t12Var3 != null) {
                        db2 r = t12Var3.r();
                        if (r != null) {
                            za2 za2Var = r.e;
                            bp3 bp3Var2 = this.o5;
                            View G = (bp3Var2 == null || bp3Var2.getFragmentView() == null) ? this.p5.G() : this.o5.getFragmentView();
                            RectF rectF = this.G6;
                            this.F6 = s3d.c(za2Var, G, rectF) ? rectF.left : 0.0f;
                            if (r.getSubtitleTextView() instanceof t3b) {
                            }
                        }
                        if (!r.W[0] && !J2(r)) {
                            z2 = false;
                            setAvatarAnimationProgress(0.0f);
                        }
                        View subtitleTextView = r.getSubtitleTextView();
                        this.d5 = subtitleTextView;
                        this.e5 = ((this.p5 instanceof zw1) || subtitleTextView == null) ? 0.0f : this.r.getPaddingLeft() - this.d5.getPaddingLeft();
                        this.c0.invalidate();
                        this.r.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.r, (Property<f69, Float>) View.ALPHA, 1.0f));
                        z2 = true;
                        setAvatarAnimationProgress(0.0f);
                    } else {
                        z2 = false;
                    }
                    if (!z2) {
                        byte b3 = this.M1;
                        f69 f69Var = this.r;
                        if (b3 == 2) {
                            f69Var.setAlpha(0.0f);
                            arrayList.add(ObjectAnimator.ofFloat(this.r, (Property<f69, Float>) View.ALPHA, 1.0f));
                        } else {
                            f69Var.setAlpha(1.0f);
                        }
                    }
                    animatorSet.playTogether(arrayList);
                } else {
                    t7Var = null;
                    this.V1 = this.T1;
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(ObjectAnimator.ofFloat(this, "avatarAnimationProgress", 1.0f, 0.0f));
                    ei9 ei9Var2 = this.s;
                    if (ei9Var2 != null) {
                        arrayList2.add(ObjectAnimator.ofFloat(ei9Var2, (Property<ei9, Float>) View.SCALE_X, 0.2f));
                        arrayList2.add(ObjectAnimator.ofFloat(this.s, (Property<ei9, Float>) View.SCALE_Y, 0.2f));
                        arrayList2.add(ObjectAnimator.ofFloat(this.s, (Property<ei9, Float>) View.ALPHA, 0.0f));
                    }
                    if (this.M1 == 2) {
                        arrayList2.add(ObjectAnimator.ofFloat(this.f, (Property<mu1, Float>) View.ALPHA, 0.0f));
                    }
                    g69 g69Var3 = this.y0;
                    if (g69Var3 != null) {
                        if (this.l1 > 0) {
                            arrayList2.add(ObjectAnimator.ofFloat(g69Var3, (Property<g69, Float>) View.ALPHA, 0.0f));
                        } else {
                            arrayList2.add(ObjectAnimator.ofFloat(g69Var3, "fragmentTransitionProgress", 0.0f));
                        }
                    }
                    ga9 ga9Var2 = this.z0;
                    if (ga9Var2 != null) {
                        arrayList2.add(ObjectAnimator.ofFloat(ga9Var2, (Property<ga9, Float>) View.ALPHA, 0.0f));
                    }
                    if (this.l0.getTag() != null) {
                        this.l0.setAlpha(0.0f);
                        arrayList2.add(ObjectAnimator.ofFloat(this.l0, (Property<ImageView, Float>) View.ALPHA, 0.0f, 1.0f));
                        arrayList2.add(ObjectAnimator.ofFloat(this.l0, (Property<ImageView, Float>) View.SCALE_X, 0.0f, 0.85f));
                        arrayList2.add(ObjectAnimator.ofFloat(this.l0, (Property<ImageView, Float>) View.SCALE_Y, 0.0f, 0.85f));
                    }
                    if (this.m0.getTag() != null) {
                        this.m0.setAlpha(0.0f);
                        arrayList2.add(ObjectAnimator.ofFloat(this.m0, (Property<ImageView, Float>) View.ALPHA, 0.0f, 1.0f));
                        arrayList2.add(ObjectAnimator.ofFloat(this.m0, (Property<ImageView, Float>) View.SCALE_X, 0.0f, 1.0f));
                        arrayList2.add(ObjectAnimator.ofFloat(this.m0, (Property<ImageView, Float>) View.SCALE_Y, 0.0f, 1.0f));
                    }
                    if (this.o0.getTag() != null) {
                        this.o0.setAlpha(0.0f);
                        arrayList2.add(ObjectAnimator.ofFloat(this.o0, (Property<ImageView, Float>) View.ALPHA, 0.0f, 1.0f));
                        arrayList2.add(ObjectAnimator.ofFloat(this.o0, (Property<ImageView, Float>) View.SCALE_X, 0.0f, 1.0f));
                        arrayList2.add(ObjectAnimator.ofFloat(this.o0, (Property<ImageView, Float>) View.SCALE_Y, 0.0f, 1.0f));
                    }
                    if (this.n0.getTag() != null) {
                        this.n0.setAlpha(0.0f);
                        arrayList2.add(ObjectAnimator.ofFloat(this.n0, (Property<ImageView, Float>) View.ALPHA, 0.0f, 1.0f));
                        arrayList2.add(ObjectAnimator.ofFloat(this.n0, (Property<ImageView, Float>) View.SCALE_X, 0.0f, 1.0f));
                        arrayList2.add(ObjectAnimator.ofFloat(this.n0, (Property<ImageView, Float>) View.SCALE_Y, 0.0f, 1.0f));
                    }
                    if (this.P0 && (this.i1 != 0 || z3)) {
                        this.T0.setAlpha(1.0f);
                        arrayList2.add(ObjectAnimator.ofFloat(this.T0, (Property<g3b, Float>) View.ALPHA, 0.0f));
                    }
                    if (this.Q0) {
                        this.U0.setAlpha(1.0f);
                        arrayList2.add(ObjectAnimator.ofFloat(this.U0, (Property<g3b, Float>) View.ALPHA, 0.0f));
                    }
                    if (this.R0) {
                        this.V0.setAlpha(1.0f);
                        arrayList2.add(ObjectAnimator.ofFloat(this.V0, (Property<g3b, Float>) View.ALPHA, 0.0f));
                    }
                    ImageView imageView6 = this.b1;
                    if (imageView6 != null) {
                        arrayList2.add(ObjectAnimator.ofFloat(imageView6, (Property<ImageView, Float>) View.ALPHA, imageView6.getAlpha(), 0.0f));
                    }
                    d69 d69Var2 = this.i0;
                    if (d69Var2 != null) {
                        arrayList2.add(ObjectAnimator.ofFloat(d69Var2, c79.k0, 1.0f));
                    }
                    org.telegram.ui.ActionBar.e eVar = this.parentLayout.getFragmentStack().size() > 1 ? (org.telegram.ui.ActionBar.e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2) : null;
                    if (eVar instanceof zw1) {
                        zw1 zw1Var = (zw1) eVar;
                        ss1 ss1Var = zw1Var.s1;
                        cm.L(ss1Var, new yf8((Object) this, (Object) ss1Var, (Object) zw1Var, (byte) 20));
                        View subtitleTextView2 = ss1Var.getSubtitleTextView();
                        if (((subtitleTextView2 instanceof t3b) && ((t3b) subtitleTextView2).getLeftDrawable() != null) || ss1Var.W[0] || J2(ss1Var)) {
                            this.d5 = ss1Var.getSubtitleTextView();
                            this.c0.invalidate();
                            arrayList2.add(ObjectAnimator.ofFloat(this.r, (Property<f69, Float>) View.ALPHA, 0.0f));
                            animatorSet.playTogether(arrayList2);
                            n89Var = this.c7;
                            if (n89Var != null) {
                                n89Var.animate().alpha(0.0f).setDuration(200L).setInterpolator(i83.h).start();
                            }
                        }
                        if (this.M1 == 2) {
                            arrayList2.add(ObjectAnimator.ofFloat(this.r, (Property<f69, Float>) View.ALPHA, 0.0f));
                        }
                        animatorSet.playTogether(arrayList2);
                        n89Var = this.c7;
                        if (n89Var != null) {
                        }
                    } else {
                        t12 t12Var4 = this.p5;
                        if (t12Var4 != null && t12Var4.r() != null) {
                            db2 r2 = this.p5.r();
                            cm.L(r2, new k39(this, r2, (byte) 7));
                            if (J2(r2)) {
                                View subtitleTextView3 = r2.getSubtitleTextView();
                                this.d5 = subtitleTextView3;
                                this.e5 = ((this.p5 instanceof zw1) || subtitleTextView3 == null) ? 0.0f : this.r.getPaddingLeft() - this.d5.getPaddingLeft();
                                this.c0.invalidate();
                                arrayList2.add(ObjectAnimator.ofFloat(this.r, (Property<f69, Float>) View.ALPHA, 0.0f));
                                animatorSet.playTogether(arrayList2);
                                n89Var = this.c7;
                                if (n89Var != null) {
                                }
                            }
                        }
                        if (this.M1 == 2) {
                        }
                        animatorSet.playTogether(arrayList2);
                        n89Var = this.c7;
                        if (n89Var != null) {
                        }
                    }
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new v49(this, b));
                animatorSet.playTogether(ofFloat);
                if (this.S0 == null || (obj = this.p5) == null || (s6Var = ((org.telegram.ui.ActionBar.e) obj).getActionBar().I) == null || (i = s6Var.i(32)) == null || i.getVisibility() != 0) {
                    t7Var2 = t7Var;
                } else {
                    i.setAlpha(0.0f);
                    if (z) {
                        this.S0.setVisibility(0);
                    }
                    this.S0.setTag(i);
                    t7Var2 = i;
                }
                animatorSet.addListener(new i32(this, aVar, t7Var2, runnable, (byte) 4));
                animatorSet.setInterpolator(this.M1 == 2 ? i83.f : new DecelerateInterpolator());
                cm.g3(new bu(animatorSet, (byte) 1), 50L);
                return animatorSet;
            }
        }
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        u59 u59Var = this.a;
        if (u59Var != null) {
            u59Var.m1();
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
        e0b e0bVar;
        s79 s79Var;
        this.h1 = this.arguments.getLong("user_id", 0L);
        this.i1 = this.arguments.getLong("chat_id", 0L);
        this.j1 = this.arguments.getLong("topic_id", 0L);
        this.k1 = this.arguments.getBoolean("saved", false);
        this.u1 = this.arguments.getBoolean("similar", false);
        this.t1 = this.j1 != 0;
        this.H1 = this.arguments.getLong("ban_chat_id", 0L);
        this.h5 = this.arguments.getInt("report_reaction_message_id", 0);
        this.i5 = this.arguments.getLong("report_reaction_from_dialog_id", 0L);
        this.k5 = this.arguments.getBoolean("show_add_to_contacts", true);
        this.l5 = om8.i(this.arguments.getString("vcard_phone"), false);
        this.m5 = this.arguments.getString("vcard_first_name");
        this.n5 = this.arguments.getString("vcard_last_name");
        this.o1 = this.arguments.getBoolean("reportSpam", false);
        this.v1 = this.arguments.getBoolean("my_profile", false);
        this.w1 = this.arguments.getBoolean("open_gifts", false);
        this.y1 = this.arguments.getBoolean("open_gifts_upgradable", false);
        this.x1 = this.arguments.getInt("open_gifts_collection", 0);
        this.A1 = this.arguments.getBoolean("open_common", false);
        this.B1 = this.arguments.getInt("open_story_album_id", -1);
        this.M0 = this.arguments.getBoolean("hasMainTabs", false);
        if (!this.q1) {
            boolean z = this.arguments.getBoolean("expandPhoto", false);
            this.q1 = z;
            if (z) {
                this.o2 = 1.0f;
                this.r1 = true;
            }
        }
        if (this.h1 == 0) {
            if (this.i1 != 0) {
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.i1));
                this.I2 = M0;
                if (M0 == null) {
                    CountDownLatch countDownLatch = new CountDownLatch(1);
                    getMessagesStorage().a.b(new k39(this, countDownLatch, (byte) 8));
                    try {
                        countDownLatch.await();
                    } catch (Exception e2) {
                        pj4.g(e2, true);
                    }
                    if (this.I2 != null) {
                        getMessagesController().b4(this.I2, true);
                    }
                }
                w84 w84Var = this.b2;
                if (w84Var != null) {
                    w84Var.j();
                }
                if (this.I2.megagroup) {
                    p2(true);
                } else {
                    this.F1 = null;
                }
                getNotificationCenter().b(this, v18.V);
                getNotificationCenter().b(this, v18.i1);
                getNotificationCenter().b(this, v18.x2);
                getNotificationCenter().b(this, v18.d1);
                getNotificationCenter().b(this, v18.s3);
                v18.e().b(this, v18.G5);
                this.G2 = new ArrayList();
                u4(true);
                if (this.y2 == null) {
                    this.y2 = getMessagesController().N0(this.i1);
                }
                if (dg2.T(this.I2)) {
                    getMessagesController().e3(this.classGuid, this.i1, true);
                } else if (this.y2 == null) {
                    this.y2 = getMessagesStorage().H0(this.i1, false, null, false, false, 0);
                }
                h4();
                e = getUserConfig().e();
                if (this.h1 != e) {
                }
                this.v1 = true;
                e0bVar = this.U;
                if (e0bVar != null) {
                    e0bVar.b(this);
                    this.U = null;
                    e0bVar = null;
                }
                if (e0bVar == null) {
                }
                e0bVar.y.add(this);
                getNotificationCenter().b(this, 2);
                getNotificationCenter().b(this, 1);
                getNotificationCenter().b(this, v18.s);
                getNotificationCenter().b(this, v18.u);
                getNotificationCenter().b(this, v18.v5);
                getNotificationCenter().b(this, v18.F1);
                getNotificationCenter().b(this, v18.e0);
                getNotificationCenter().b(this, v18.A5);
                getNotificationCenter().b(this, v18.K5);
                getNotificationCenter().b(this, v18.l3);
                getNotificationCenter().b(this, v18.k5);
                getNotificationCenter().b(this, v18.B3);
                getNotificationCenter().b(this, v18.F3);
                getNotificationCenter().b(this, v18.G3);
                getNotificationCenter().b(this, v18.A1);
                getNotificationCenter().b(this, v18.i3);
                getNotificationCenter().b(this, v18.J3);
                getNotificationCenter().b(this, v18.Z3);
                getNotificationCenter().b(this, v18.a4);
                v18.e().b(this, v18.n4);
                x4();
                s79Var = this.d;
                if (s79Var != null) {
                }
                if (this.arguments.containsKey("preload_messages")) {
                }
                if (this.h1 != 0) {
                    getConnectionsManager().sendRequest(new TL_account.getPassword(), new f59(this, (byte) 5));
                }
                setBulletinDelegate(new iz(this, (byte) 18));
                if (this.h1 != 0) {
                    getMessagesController().R0(null);
                }
                F3();
                this.j7 = !this.M0 ? cm.M(72.0f) : 0;
                this.k7 = this.M0 ? cm.M(64.0f) : 0;
                return true;
            }
            return false;
        }
        long j = this.arguments.getLong("dialog_id", 0L);
        this.l1 = j;
        if (j != 0) {
            this.H2 = getMessagesController().a1(Integer.valueOf((int) (this.l1 & 4294967295L)));
        }
        w84 w84Var2 = this.b2;
        if (w84Var2 != null) {
            w84Var2.j();
        }
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.h1));
        if (X1 != null) {
            getNotificationCenter().b(this, v18.N);
            getNotificationCenter().b(this, v18.u1);
            getNotificationCenter().b(this, v18.c0);
            getNotificationCenter().b(this, v18.a0);
            getNotificationCenter().b(this, v18.i0);
            getNotificationCenter().b(this, v18.F0);
            getNotificationCenter().b(this, v18.G0);
            getNotificationCenter().b(this, v18.m0);
            v18.e().b(this, v18.C4);
            this.n1 = getMessagesController().C0.indexOfKey(this.h1) >= 0;
            if (X1.bot) {
                this.v2 = true;
                l47 mediaDataController = getMediaDataController();
                long j2 = X1.id;
                mediaDataController.J0(j2, j2, true, this.classGuid, null);
            }
            this.z2 = getMessagesController().Y1(this.h1);
            getMessagesController().f3(getMessagesController().X1(Long.valueOf(this.h1)), this.classGuid, true, null);
            this.F1 = null;
            if (muc.D(X1)) {
                fz5 fz5Var = new fz5(0, true, true);
                this.u0 = fz5Var;
                fz5Var.L = true;
                fz5Var.a = this;
                fz5Var.b = this;
                getMediaDataController().z();
                getMessagesController().l3();
                getMessagesController().o3(this.classGuid, getUserConfig().f(), true);
            }
            this.f5 = this.arguments.getInt("actionBarColor", 0);
            e = getUserConfig().e();
            if ((this.h1 != e || this.l1 == e) && !this.v1) {
                this.v1 = true;
            }
            e0bVar = this.U;
            if (e0bVar != null && e0bVar.s != this.j1) {
                e0bVar.b(this);
                this.U = null;
                e0bVar = null;
            }
            if (e0bVar == null) {
                e0bVar = new e0b(this);
                this.U = e0bVar;
            }
            e0bVar.y.add(this);
            getNotificationCenter().b(this, 2);
            getNotificationCenter().b(this, 1);
            getNotificationCenter().b(this, v18.s);
            getNotificationCenter().b(this, v18.u);
            getNotificationCenter().b(this, v18.v5);
            getNotificationCenter().b(this, v18.F1);
            getNotificationCenter().b(this, v18.e0);
            getNotificationCenter().b(this, v18.A5);
            getNotificationCenter().b(this, v18.K5);
            getNotificationCenter().b(this, v18.l3);
            getNotificationCenter().b(this, v18.k5);
            getNotificationCenter().b(this, v18.B3);
            getNotificationCenter().b(this, v18.F3);
            getNotificationCenter().b(this, v18.G3);
            getNotificationCenter().b(this, v18.A1);
            getNotificationCenter().b(this, v18.i3);
            getNotificationCenter().b(this, v18.J3);
            getNotificationCenter().b(this, v18.Z3);
            getNotificationCenter().b(this, v18.a4);
            v18.e().b(this, v18.n4);
            x4();
            s79Var = this.d;
            if (s79Var != null) {
                s79Var.f();
            }
            if (this.arguments.containsKey("preload_messages")) {
                getMessagesController().r0(this.h1, 0, null);
            }
            if (this.h1 != 0 && muc.D(getMessagesController().X1(Long.valueOf(this.h1)))) {
                getConnectionsManager().sendRequest(new TL_account.getPassword(), new f59(this, (byte) 5));
            }
            setBulletinDelegate(new iz(this, (byte) 18));
            if (this.h1 != 0 && muc.D(getMessagesController().X1(Long.valueOf(this.h1))) && !this.v1) {
                getMessagesController().R0(null);
            }
            F3();
            this.j7 = !this.M0 ? cm.M(72.0f) : 0;
            this.k7 = this.M0 ? cm.M(64.0f) : 0;
            return true;
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        s59 s59Var = this.R;
        if (s59Var != null) {
            s59Var.Q0();
        }
        e0b e0bVar = this.U;
        if (e0bVar != null) {
            e0bVar.b(this);
        }
        e0b e0bVar2 = this.U;
        if (e0bVar2 != null) {
            e0bVar2.y.remove(this);
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, v18.s);
        getNotificationCenter().n(this, v18.u);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, v18.v5);
        getNotificationCenter().n(this, v18.F1);
        getNotificationCenter().n(this, v18.e0);
        getNotificationCenter().n(this, v18.A5);
        getNotificationCenter().n(this, v18.K5);
        getNotificationCenter().n(this, v18.l3);
        getNotificationCenter().n(this, v18.k5);
        getNotificationCenter().n(this, v18.B3);
        getNotificationCenter().n(this, v18.F3);
        getNotificationCenter().n(this, v18.G3);
        getNotificationCenter().n(this, v18.A1);
        getNotificationCenter().n(this, v18.i3);
        getNotificationCenter().n(this, v18.J3);
        getNotificationCenter().n(this, v18.Z3);
        getNotificationCenter().n(this, v18.a4);
        v18.e().n(this, v18.n4);
        e69 e69Var = this.r0;
        if (e69Var != null) {
            e69Var.K();
        }
        w89 w89Var = this.q0;
        if (w89Var != null) {
            w89Var.c();
        }
        this.z6 = null;
        if (this.h1 != 0) {
            getNotificationCenter().n(this, v18.u1);
            getNotificationCenter().n(this, v18.N);
            getNotificationCenter().n(this, v18.c0);
            getNotificationCenter().n(this, v18.a0);
            getNotificationCenter().n(this, v18.i0);
            getNotificationCenter().n(this, v18.F0);
            getNotificationCenter().n(this, v18.G0);
            getNotificationCenter().n(this, v18.m0);
            v18.e().n(this, v18.C4);
            getMessagesController().m1.remove(Long.valueOf(this.h1));
        } else if (this.i1 != 0) {
            v18.e().n(this, v18.G5);
            getNotificationCenter().n(this, v18.s3);
            getNotificationCenter().n(this, v18.V);
            getNotificationCenter().n(this, v18.i1);
            getNotificationCenter().n(this, v18.x2);
            getNotificationCenter().n(this, v18.d1);
        }
        d69 d69Var = this.i0;
        if (d69Var != null) {
            d69Var.setImageDrawable(null);
        }
        fz5 fz5Var = this.u0;
        if (fz5Var != null) {
            fz5Var.c();
        }
        j69 j69Var = this.c5;
        if (j69Var != null) {
            j69Var.c();
        }
        k89 k89Var = this.C2;
        if (k89Var != null && this.B2) {
            k89Var.b(true);
            this.C2 = null;
        }
        m81 m81Var = this.G5;
        if (m81Var != null) {
            this.G5 = null;
            cm.f3(m81Var);
        }
        setBulletinDelegate(null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        UndoView undoView = this.P;
        if (undoView != null) {
            undoView.d(0, true);
        }
        fz5 fz5Var = this.u0;
        if (fz5Var != null) {
            fz5Var.i();
        }
        w84 w84Var = this.b2;
        if (w84Var != null) {
            w84Var.h();
        }
        s59 s59Var = this.R;
        if (s59Var != null) {
            s59Var.w();
            rya ryaVar = s59Var.M;
            if (ryaVar != null) {
                ryaVar.e = false;
                if (ryaVar.c != null) {
                    ryaVar.a.onPause();
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        boolean z;
        boolean z2;
        fz5 fz5Var = this.u0;
        if (fz5Var != null) {
            fz5Var.j(i, strArr, iArr);
        }
        if (i != 101 && i != 102) {
            if (i != 103 || this.I2 == null) {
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
                u5d.h(getParentActivity(), null, i);
                return;
            } else {
                u5d.l(this.I2, null, getMessagesController().g1(this.i1, false, null) == null, null, getParentActivity(), this, getAccountInstance());
                return;
            }
        }
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.h1));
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
            u5d.h(getParentActivity(), null, i);
            return;
        }
        boolean z3 = i == 102;
        TLRPC.UserFull userFull = this.z2;
        u5d.m(X1, z3, userFull != null && userFull.video_calls_available, getParentActivity(), this.z2, getAccountInstance());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        TLRPC.User X1;
        l69 l69Var;
        super.onResume();
        s59 s59Var = this.R;
        if (s59Var != null) {
            s59Var.S0 = true;
            g0b g0bVar = s59Var.n;
            if (g0bVar != null) {
                g0bVar.f();
            }
            zza zzaVar = s59Var.s;
            if (zzaVar != null) {
                zzaVar.f();
            }
            a0b a0bVar = s59Var.r;
            if (a0bVar != null) {
                a0bVar.X(false);
            }
            for (int i = 0; i < s59Var.b0.length; i++) {
                s59Var.N(i);
            }
            rya ryaVar = s59Var.M;
            if (ryaVar != null) {
                ryaVar.e = true;
                if (ryaVar.c != null) {
                    ryaVar.a.onResume();
                }
            }
        }
        G2();
        s79 s79Var = this.d;
        if (s79Var != null) {
            this.a5 = true;
            s79Var.f();
        }
        if (!((ActionBarLayout) this.parentLayout).v() && (l69Var = this.X) != null && l69Var.getVisibility() == 0) {
            this.X.setVisibility(8);
            this.X.setBackground(null);
        }
        fz5 fz5Var = this.u0;
        if (fz5Var != null) {
            fz5Var.k();
            setParentActivityTitle(on6.M0(2131745093, null));
        }
        w4(true);
        View view = this.fragmentView;
        if (view != null) {
            view.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 9));
        }
        mu1 mu1Var = this.f;
        if (mu1Var != null) {
            setParentActivityTitle(mu1Var.getText());
        }
        if (this.h1 != 0 && (X1 = getMessagesController().X1(Long.valueOf(this.h1))) != null && X1.photo == null && this.T1 >= v2()) {
            this.n2.cancel();
            float[] fArr = this.q2;
            fArr[0] = 1.0f;
            fArr[1] = 0.0f;
            G3(1.0f);
            this.r0.setVisibility(8);
            this.T1 = v2();
            this.s2 = false;
            this.c.g1(0, v2() - this.a.getPaddingTop());
        }
        w84 w84Var = this.b2;
        if (w84Var != null) {
            w84Var.a();
        }
        q4();
        g3(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            this.C0.setColor(j6c.u0(j6c.c6, this.D0));
            Y3();
            B4();
            O1();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        z2b z2bVar;
        if (z && (z2bVar = this.simpleActionBar) != null) {
            z2bVar.setAlpha(1.0f);
        }
        if (z) {
            if (!z2) {
                byte b = this.M1;
                if (b != 0 && this.P1) {
                    if (b == 1) {
                        this.o2 = 0.0f;
                        bdb bdbVar = this.W;
                        if (bdbVar != null) {
                            bdbVar.setParentExpanded(0.0f);
                        }
                        r49 r49Var = this.d0;
                        if (r49Var != null) {
                            r49Var.setParentExpanded(0.0f);
                        }
                        I3(0.0f);
                        ta9 ta9Var = this.f0;
                        if (ta9Var != null) {
                            ta9Var.setParentExpanded(0.0f);
                        }
                    }
                    this.J1 = false;
                    T1();
                    if (this.L1) {
                        Y1(true);
                    }
                }
                if (!this.u5) {
                    this.u5 = true;
                    this.b5 = true;
                    this.fragmentView.requestLayout();
                }
            }
            getNotificationCenter().j(this.W4);
            l69 l69Var = this.X;
            if (l69Var != null && l69Var.getVisibility() == 0) {
                this.X.setVisibility(8);
                this.X.setBackground(null);
            }
        }
        this.K1 = false;
        V1();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        super.onTransitionAnimationProgress(z, f);
        l69 l69Var = this.X;
        if (l69Var == null || l69Var.getVisibility() != 0) {
            return;
        }
        l69 l69Var2 = this.X;
        if (z) {
            l69Var2.setAlpha(1.0f - f);
        } else {
            l69Var2.setAlpha(f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        ImageView imageView;
        r49 r49Var;
        super.onTransitionAnimationStart(z, z2);
        this.D6 = z;
        if (z && (r49Var = this.d0) != null) {
            ArrayList arrayList = r49Var.a;
            if (r49Var.I == 6) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    o49 o49Var = (o49) arrayList.get(i);
                    bi9 bi9Var = o49Var.k;
                    if (bi9Var != null) {
                        if (o49Var.a == 15) {
                            bi9Var.I(14);
                        } else {
                            bi9Var.I(0);
                        }
                        o49Var.k.start();
                    }
                }
            }
        }
        if (!z && (imageView = this.S0) != null && imageView.getTag() != null && (this.S0.getTag() instanceof t7)) {
            ((t7) this.S0.getTag()).setAlpha(1.0f);
        }
        if (z ? !z2 : z2) {
            if (this.M1 != 0 && this.P1 && !this.t2) {
                this.J1 = true;
                if (!z) {
                    float[] fArr = this.z6;
                    if (fArr == null) {
                        fArr = new float[14];
                        this.z6 = fArr;
                    }
                    this.I1 = this.T1;
                    fArr[0] = this.b0.getScaleX();
                    this.z6[1] = this.b0.getTranslationX();
                    this.z6[2] = this.b0.getTranslationY();
                    r49 r49Var2 = this.d0;
                    if (r49Var2 != null) {
                        this.z6[3] = r49Var2.getAlpha();
                    }
                    ga9 ga9Var = this.z0;
                    if (ga9Var != null) {
                        float[] fArr2 = this.z6;
                        fArr2[4] = ga9Var.h;
                        fArr2[5] = ga9Var.n;
                    }
                    if (this.b7 != null) {
                        this.z6[6] = r0.getAlpha();
                    }
                    this.z6[7] = this.f.getScaleX();
                    this.z6[8] = this.f.getTranslationY();
                    this.z6[9] = this.r.getTranslationY();
                    this.z6[10] = this.f.getLayoutParams().width;
                    float[] fArr3 = this.z6;
                    fArr3[11] = this.g2;
                    fArr3[12] = this.f.getTranslationX();
                    this.z6[13] = this.r.getTranslationX();
                    pr5 pr5Var = this.d7;
                    if (pr5Var != null) {
                        pr5Var.f(true);
                    }
                }
            }
        }
        if (z) {
            if (this.u0 != null) {
                this.W4 = getNotificationCenter().p(new int[]{v18.r, v18.s, v18.Y, v18.Z, v18.G0, v18.w4}, this.W4, true);
            } else {
                this.W4 = getNotificationCenter().p(new int[]{v18.r, v18.s, v18.Y, v18.Z, v18.w4}, this.W4, true);
            }
            if (!z2 && getParentActivity() != null) {
                this.g5 = getParentActivity().getWindow().getNavigationBarColor();
            }
        }
        this.K1 = true;
        V1();
    }

    public final void p2(boolean z) {
        cu6 cu6Var;
        if (this.E1 || (cu6Var = this.F1) == null || this.y2 == null) {
            return;
        }
        this.E1 = true;
        final int i = (cu6Var.m() == 0 || !z) ? 0 : v18.W4;
        final TLRPC.TL_channels_getParticipants tL_channels_getParticipants = new TLRPC.TL_channels_getParticipants();
        tL_channels_getParticipants.channel = getMessagesController().h1(this.i1);
        tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsRecent();
        tL_channels_getParticipants.offset = z ? 0 : this.F1.m();
        tL_channels_getParticipants.limit = v18.d3;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_channels_getParticipants, new RequestDelegate() { // from class: n59
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                RectF rectF = ProfileActivity.v7;
                cm.g3(new w49(ProfileActivity.this, tL_error, tLObject, tL_channels_getParticipants, (byte) 1), i);
            }
        }), this.classGuid);
    }

    public final void p3(View view) {
        View view2 = (View) view.getParent();
        if (view2.getTag() != null && ((Integer) view2.getTag()).intValue() == this.P3) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", this.i1);
            bundle.putLong("user_id", this.h1);
            presentFragment(new tf9(bundle));
            return;
        }
        if (view2.getTag() == null || ((Integer) view2.getTag()).intValue() != this.Y2) {
            return;
        }
        if (this.h1 == getUserConfig().e()) {
            presentFragment(new PremiumPreviewFragment(0, "my_profile_gift"));
        } else if (muc.c(this.z2)) {
            y40.w(on6.a0(null, null, 2131743264, gl3.s(this.h1)), d51.b0(this), R.raw.error, 36);
        } else {
            showDialog(new u75(getParentActivity(), this.currentAccount, this.h1, null, null));
        }
    }

    public final void p4(boolean z) {
        s59 s59Var;
        if (this.W0 != null) {
            boolean z2 = false;
            boolean z3 = !this.r6 && ((s59Var = this.R) == null || !s59Var.t0());
            boolean z4 = this.t2;
            N3(this.T0, z3 && !z4 && this.P0, z);
            N3(this.U0, z3 && !z4 && this.Q0, z);
            N3(this.V0, z3 && this.R0, z);
            s59 s59Var2 = this.R;
            boolean z5 = (s59Var2 == null || s59Var2.h == null || !s59Var2.g0(s59Var2.getClosestTab()) || this.R.t0()) ? false : true;
            N3(this.W0, z3, z && !z5);
            s59 s59Var3 = this.R;
            if (s59Var3 != null) {
                boolean z6 = this.r6;
                if (z && !z5) {
                    z2 = true;
                }
                if (s59Var3.e2 != z6) {
                    s59Var3.e2 = z6;
                    s59Var3.B(z, z2);
                }
            }
        }
    }

    public final int q2(int i) {
        int i2;
        int u0 = j6c.u0(i, this.D0);
        float f = this.N5;
        if (f > 0.0f) {
            if (i == j6c.A6 || i == j6c.d5 || i == j6c.h6 || i == j6c.i6 || i == j6c.j6 || i == j6c.k6 || i == j6c.l6 || i == j6c.m6 || i == j6c.n6 || i == j6c.o6 || i == j6c.p6 || i == j6c.R8 || i == j6c.D6 || i == j6c.p8 || i == j6c.P6 || i == j6c.oi || i == j6c.Rc || i == j6c.Rl || i == j6c.ti || i == j6c.ri || i == j6c.o7 || i == j6c.n7 || i == j6c.q7 || i == j6c.Ql) {
                i2 = -1;
            } else {
                i2 = -922746881;
                if (i != j6c.i9 && i != j6c.j9 && i != j6c.g9 && i != j6c.r7) {
                    if (i != j6c.di && i != j6c.Wd && i != j6c.Di) {
                        if (i == j6c.we || i == j6c.E6) {
                            i2 = 872415231;
                        } else if (i == j6c.G6) {
                            i2 = 1090519039;
                        } else if (i == j6c.W6) {
                            i2 = 452984831;
                        } else if (i == j6c.si) {
                            i2 = 352321535;
                        } else if (i == j6c.Y6) {
                            i2 = 268435455;
                        } else if (i == j6c.ni) {
                            i2 = -1275068417;
                        } else if (i == j6c.f8) {
                            i2 = -4655688;
                        } else if (i == j6c.j7) {
                            i2 = -18248;
                        } else if (i != j6c.F6 && i != j6c.C6) {
                            if (i != j6c.s6 && i != j6c.t6 && i != j6c.u6 && i != j6c.v6 && i != j6c.w6 && i != j6c.x6 && i != j6c.y6 && i != j6c.z6 && i != j6c.B6 && i != j6c.g6 && i != j6c.j5 && i != j6c.k5 && i != j6c.l5 && i != j6c.a9 && i != j6c.k9 && i != j6c.Z6) {
                                if (i == j6c.X6) {
                                    i2 = 620756991;
                                } else if (i == j6c.c6 || i == j6c.d6) {
                                    i2 = 536870911;
                                } else if (i == j6c.A8 || i == j6c.ui) {
                                    i2 = 184549375;
                                } else if (i == j6c.U5) {
                                    i2 = 0;
                                }
                            }
                        }
                    }
                    i2 = -1627389953;
                }
            }
            return f >= 1.0f ? i2 : lq2.f(f, u0, i2);
        }
        return u0;
    }

    public final void q3() {
        bi9 bi9Var;
        if (this.h1 == 0) {
            u3();
            return;
        }
        if (this.u0 == null) {
            t3();
            return;
        }
        TLRPC.User X1 = ep7.s1(this.currentAccount).X1(Long.valueOf(ztc.h(this.currentAccount).e()));
        if (X1 == null) {
            X1 = ztc.h(this.currentAccount).f();
        }
        if (X1 != null) {
            fz5 fz5Var = this.u0;
            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
            fz5Var.n((userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) ? false : true, new wh6(this, (byte) 25), new rp8(this, (byte) 3), 0);
            this.Y.I(0);
            this.Y.L(43);
            this.Z.I(0);
            this.Z.L(43);
            r49 r49Var = this.d0;
            if (r49Var != null) {
                o49 i = r49.i(14, r49Var.a);
                if (i != null && (bi9Var = i.k) != null) {
                    bi9Var.start();
                }
            } else {
                this.s.d();
            }
            b3c b3cVar = this.Q2;
            if (b3cVar != null) {
                b3cVar.getImageView().d();
            }
        }
    }

    public final void q4() {
        TLRPC.User X1;
        if (!this.v1 || this.a1 == null || this.Z0 == null || (X1 = getMessagesController().X1(Long.valueOf(this.h1))) == null) {
            return;
        }
        boolean z = muc.p(X1) != null;
        this.a1.setIcon(z ? R.drawable.menu_username_change : R.drawable.menu_username_set);
        this.a1.setText(on6.M0(z ? 2131746226 : 2131746225, null));
        this.Z0.setVisibility(muc.p(X1) == null ? 8 : 0);
    }

    public final pm r2(TLRPC.EmojiStatus emojiStatus, boolean z) {
        if (this.J == null) {
            pm pmVar = new pm(cm.M(24.0f), 2, this.f, false);
            this.J = pmVar;
            if (this.K0) {
                pmVar.a();
            }
        }
        if (this.J.d()) {
            z = false;
        }
        this.I = null;
        if (emojiStatus instanceof TLRPC.TL_emojiStatus) {
            TLRPC.TL_emojiStatus tL_emojiStatus = (TLRPC.TL_emojiStatus) emojiStatus;
            if ((tL_emojiStatus.flags & 1) == 0 || tL_emojiStatus.until > ((int) (System.currentTimeMillis() / 1000))) {
                this.J.j(tL_emojiStatus.document_id, z);
                this.J.m(false, z);
            } else {
                this.J.g(z2(), z);
                this.J.m(false, z);
            }
        } else if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
            if ((tL_emojiStatusCollectible.flags & 1) == 0 || tL_emojiStatusCollectible.until > ((int) (System.currentTimeMillis() / 1000))) {
                this.I = Long.valueOf(tL_emojiStatusCollectible.collectible_id);
                this.J.j(tL_emojiStatusCollectible.document_id, z);
                this.J.m(true, z);
            } else {
                this.J.g(z2(), z);
                this.J.m(false, z);
            }
        } else {
            this.J.g(z2(), z);
            this.J.m(false, z);
        }
        e4();
        return this.J;
    }

    public final void r3() {
        Bundle m = xv2.m("addToGroup", true);
        m.putLong("chatId", this.I2.id);
        xn5 xn5Var = new xn5(m);
        TLRPC.ChatFull chatFull = this.y2;
        xn5Var.M = chatFull;
        if (chatFull != null && chatFull.participants != null) {
            cu6 cu6Var = new cu6();
            for (int i = 0; i < this.y2.participants.participants.size(); i++) {
                cu6Var.k(this.y2.participants.participants.get(i).user_id, null);
            }
            xn5Var.N = cu6Var;
        }
        xn5Var.y = new s49(this, (byte) 9);
        presentFragment(xn5Var);
    }

    public final void r4(boolean z, boolean z2) {
        if (this.d == null) {
            if (z) {
                u4(false);
            }
            x4();
            return;
        }
        if (!z2 && this.a.isInLayout()) {
            u59 u59Var = this.a;
            if (u59Var.K) {
                u59Var.post(new lb8((byte) 3, (Object) this, z));
                return;
            }
            return;
        }
        f79 f79Var = new f79(this);
        f79Var.a = this.R2;
        f79Var.e(f79Var.b);
        ArrayList arrayList = f79Var.d;
        arrayList.clear();
        ArrayList arrayList2 = f79Var.e;
        arrayList2.clear();
        arrayList.addAll(this.X4);
        arrayList2.addAll(this.Y4);
        f79Var.f = this.A4;
        f79Var.g = this.B4;
        if (z) {
            u4(false);
        }
        B3();
        x4();
        f79Var.e(f79Var.c);
        try {
            h18.a(f79Var, true).c(this.d);
        } catch (Exception e) {
            pj4.g(e, true);
            this.d.f();
        }
        int i = this.M6;
        if (i >= 0) {
            this.c.g1(i, this.N6 - this.a.getPaddingTop());
        }
        cm.Y3(this.a);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        fz5 fz5Var = this.u0;
        if (fz5Var != null) {
            fz5Var.f = bundle.getString("path");
        }
    }

    public final void s2(float[] fArr) {
        View view = this.z0;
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
    public final void s3(boolean z) {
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
            e69 e69Var = this.r0;
            int realPosition = e69Var != null ? e69Var.getRealPosition() : 0;
            e69 e69Var2 = this.r0;
            qy5 qy5Var = null;
            qy5 G = e69Var2 != null ? e69Var2.G(realPosition) : null;
            e69 e69Var3 = this.r0;
            TLRPC.Photo F = e69Var3 != null ? e69Var3.F(realPosition) : null;
            long j = this.h1;
            q69 q69Var = this.t5;
            if (j == 0) {
                if (this.i1 == 0 || (chatPhoto = (M0 = getMessagesController().M0(Long.valueOf(this.i1))).photo) == null || chatPhoto.photo_big == null) {
                    return;
                }
                PhotoViewer.q0().T1(null, this, null);
                TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                int i = chatPhoto2.dc_id;
                if (i != 0) {
                    chatPhoto2.photo_big.dc_id = i;
                }
                if (G == null || (fileLocation = G.f) == null) {
                    fileLocation = chatPhoto2.photo_big;
                }
                TLRPC.FileLocation fileLocation3 = fileLocation;
                if (F == null && (chatFull = this.y2) != null) {
                    TLRPC.Photo photo2 = chatFull.chat_photo;
                    if (photo2 instanceof TLRPC.TL_photo) {
                        F = photo2;
                    }
                }
                if (F != null && !F.video_sizes.isEmpty() && (y = kj4.y(1000, F.video_sizes)) != null) {
                    qy5Var = qy5.j(y, F);
                }
                PhotoViewer.q0().m1(null, fileLocation3, G, qy5Var, null, null, null, 0, q69Var, null, 0L, 0L, 0L, true, null, null);
                return;
            }
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.h1));
            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
            if (userProfilePhoto == null || userProfilePhoto.photo_big == null) {
                return;
            }
            PhotoViewer.q0().T1(null, this, null);
            TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
            int i2 = userProfilePhoto2.dc_id;
            if (i2 != 0) {
                userProfilePhoto2.photo_big.dc_id = i2;
            }
            if (G == null || (fileLocation2 = G.f) == null) {
                fileLocation2 = userProfilePhoto2.photo_big;
            }
            TLRPC.FileLocation fileLocation4 = fileLocation2;
            if (F == null && (userFull = this.z2) != null) {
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
            if (F != null && !F.video_sizes.isEmpty() && (y2 = kj4.y(1000, F.video_sizes)) != null) {
                qy5Var = qy5.j(y2, F);
            }
            PhotoViewer.q0().m1(null, fileLocation4, G, qy5Var, null, null, null, 0, q69Var, null, 0L, 0L, 0L, true, null, null);
        }
    }

    public final void s4() {
        if (this.f0 == null || this.r == null) {
            return;
        }
        int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? cm.m : 0);
        boolean z = this.J1;
        if (z && this.M1 == 2 && this.b0 != null) {
            this.f0.setAlpha(this.W1);
            this.f0.f(cm.M(74.0f) + this.a.getMeasuredWidth(), l2() - cm.M(74.0f));
            return;
        }
        if (z) {
            this.f0.setAlpha(this.W1);
        }
        float f = currentActionBarHeight;
        float M = this.T1 + f + cm.M(74.0f);
        float min = Math.min(l2(), M - f);
        this.f0.f(M - min, min - cm.M(74.0f));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        fz5 fz5Var = this.u0;
        if (fz5Var == null || (str = fz5Var.f) == null) {
            return;
        }
        bundle.putString("path", str);
    }

    public void setAvatarAnimationProgress(float f) {
        int u0;
        int u02;
        int u03;
        this.o2 = f;
        this.W1 = f;
        V1();
        z2b z2bVar = this.simpleActionBar;
        if (z2bVar != null) {
            z2bVar.setAlpha(f);
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.getBackButton().setTranslationX(cm.U1(B2(cm.M(2.0f), 2, this.actionBar.getBackButton()), cm.M(2.0f), f));
        }
        if (this.M1 == 2) {
            this.i0.setProgressToExpand(f);
            r49 r49Var = this.d0;
            if (r49Var != null) {
                r49Var.setParentExpanded(f);
            }
            I3(f);
            ta9 ta9Var = this.f0;
            if (ta9Var != null) {
                ta9Var.setParentExpanded(f);
            }
            bdb bdbVar = this.W;
            if (bdbVar != null) {
                bdbVar.setParentExpanded(f);
            }
            Z3();
            s4();
        }
        this.a.setAlpha(f);
        this.a.setTranslationX(cm.M(48.0f) - (cm.M(48.0f) * f));
        if (this.M1 != 2 || (u0 = this.v0) == 0) {
            if (this.h1 == 0) {
                if (dg2.S(this.currentAccount, this.i1)) {
                    boolean z = this.I2.megagroup;
                }
            }
            f6c f6cVar = this.D0;
            int[][] iArr = ld0.L;
            u0 = j6c.u0(j6c.U6, f6cVar);
        }
        int i = this.f5;
        if (i == 0) {
            i = j6c.u0(j6c.m8, this.D0);
        }
        this.g1.setBackgroundColor(lq2.f(f, lq2.o(i, 0), u0));
        mbc mbcVar = this.p0;
        int f2 = lq2.f(f, i, u0);
        mbcVar.k = true;
        mbcVar.b.setColor(f2);
        if (this.I6 != null) {
            u02 = -1;
        } else {
            if (this.h1 == 0) {
                if (dg2.S(this.currentAccount, this.i1)) {
                    boolean z2 = this.I2.megagroup;
                }
            }
            f6c f6cVar2 = this.D0;
            int[][] iArr2 = ld0.L;
            u02 = j6c.u0(j6c.a8, f6cVar2);
        }
        this.actionBar.J(lq2.f(this.W1, j6c.u0(j6c.p8, this.D0), u02), false);
        int u04 = this.I6 == null ? j6c.u0(j6c.ei, this.D0) : -1;
        int u05 = j6c.u0(j6c.u8, this.D0);
        mu1 mu1Var = this.f;
        if (mu1Var != null && this.M1 != 2) {
            mu1Var.setTextColor(lq2.f(f, u05, u04));
        }
        boolean[] zArr = this.N0;
        if (zArr[0]) {
            u03 = j6c.u0(j6c.ki, this.D0);
        } else {
            if (this.h1 == 0) {
                if (dg2.S(this.currentAccount, this.i1)) {
                    boolean z3 = this.I2.megagroup;
                }
            }
            f6c f6cVar3 = this.D0;
            int[][] iArr3 = ld0.L;
            u03 = j6c.u0(j6c.b8, f6cVar3);
        }
        int u06 = j6c.u0(zArr[0] ? j6c.ja : j6c.v8, this.D0);
        f69 f69Var = this.r;
        if (f69Var != null && this.M1 != 2) {
            f69Var.setTextColor(lq2.f(f, u06, N1(u03, Boolean.valueOf(zArr[0]))));
        }
        this.T1 = this.V1 * f;
        long j = this.h1;
        if (j == 0) {
            j = this.i1;
        }
        f6c f6cVar4 = this.D0;
        int[][] iArr4 = ld0.L;
        int u07 = j6c.u0(j6c.j8[ld0.d(j)], f6cVar4);
        long j2 = this.h1;
        if (j2 == 0) {
            j2 = this.i1;
        }
        int c = ld0.c(j2);
        if (u07 != c) {
            this.t0.g(lq2.f(f, c, u07));
            this.i0.invalidate();
        }
        int i2 = this.g5;
        if (i2 != 0) {
            setNavigationBarColor(lq2.f(f, i2, getNavigationBarColor()));
        }
        this.g1.invalidate();
        g3(true);
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        m79 m79Var = this.E6;
        if (m79Var != null) {
            m79Var.invalidate();
        }
        if (a() > 0) {
            d69 d69Var = this.i0;
            if (d69Var != null) {
                d69Var.setProgressToStoriesInsets(this.W1);
            }
            g69 g69Var = this.y0;
            if (g69Var != null) {
                g69Var.setProgressToStoriesInsets(this.W1);
            }
            ga9 ga9Var = this.z0;
            if (ga9Var != null) {
                ga9Var.setProgressToStoriesInsets(this.W1);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setParentLayout(aw5 aw5Var) {
        super.setParentLayout(aw5Var);
        w84 w84Var = this.b2;
        if (w84Var != null) {
            w84Var.h();
            this.b2 = null;
        }
        if (aw5Var == null || aw5Var.getParentActivity() == null) {
            return;
        }
        this.b2 = new w84(aw5Var.getParentActivity().getWindow(), new s49(this, (byte) 0));
    }

    @Override // vo3
    public final boolean t(bp3 bp3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, lic licVar) {
        long j = ((rr7) arrayList.get(0)).a;
        Bundle m = xv2.m("scrollToTopOnResume", true);
        if (gl3.B(j)) {
            m.putInt("enc_id", (int) (4294967295L & j));
        } else if (gl3.D(j)) {
            m.putLong("user_id", j);
        } else if (gl3.y(j)) {
            m.putLong("chat_id", -j);
        }
        if (!getMessagesController().C(m, bp3Var, null, null)) {
            return false;
        }
        v18 notificationCenter = getNotificationCenter();
        int i3 = v18.s;
        notificationCenter.n(this, i3);
        getNotificationCenter().k(i3, new Object[0]);
        presentFragment(new zw1(m), true);
        removeSelfFromStack();
        getSendMessagesHelper().q0(loa.g(getMessagesController().X1(Long.valueOf(this.h1)), j, null, null, null, null, z2, i, i2));
        if (!TextUtils.isEmpty(charSequence)) {
            noa.Z(k5.a(this.currentAccount), charSequence, j, 0L, z2, i, i2);
        }
        return true;
    }

    public final int t2() {
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        return org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + ((aVar == null || !aVar.getOccupyStatusBar()) ? 0 : cm.m);
    }

    public final void t3() {
        TLRPC.User X1;
        if (this.h1 == 0 || j2() || (X1 = getMessagesController().X1(Long.valueOf(this.h1))) == null || (X1 instanceof TLRPC.TL_userEmpty)) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", this.h1);
        if (getMessagesController().C(bundle, this, null, null)) {
            boolean z = this.arguments.getBoolean("removeFragmentOnChatOpen", true);
            if (!cm.R1() && z) {
                v18 notificationCenter = getNotificationCenter();
                int i = v18.s;
                notificationCenter.n(this, i);
                getNotificationCenter().k(i, new Object[0]);
            }
            int i2 = getArguments().getInt("nearby_distance", -1);
            if (i2 >= 0) {
                bundle.putInt("nearby_distance", i2);
            }
            zw1 zw1Var = new zw1(bundle);
            l47 mediaDataController = getMediaDataController();
            TLRPC.Document document = mediaDataController.C0;
            mediaDataController.p1();
            zw1Var.ha = document;
            zw1Var.ia = false;
            presentFragment(zw1Var, z);
            if (!cm.R1() || this.M0) {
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
    public final void t4(boolean z) {
        int i;
        s79 s79Var;
        if (z && (i = this.R3) >= 0 && (s79Var = this.d) != null) {
            s79Var.g(i);
        }
        r49 r49Var = this.d0;
        if (r49Var == null || this.v1) {
            return;
        }
        SharedPreferences sharedPreferences = ep7.s1(this.currentAccount).c4;
        long j = this.l1;
        if (j == 0) {
            j = this.h1;
            if (j == 0) {
                j = -this.i1;
            }
        }
        long j2 = j;
        boolean z2 = false;
        String p = t38.p(j2, this.j1, false);
        boolean contains = sharedPreferences.contains("notify2_" + p);
        int f = ny6.f("notify2_", p, sharedPreferences, 0);
        int f2 = ny6.f("notifyuntil_", p, sharedPreferences, 0);
        if (f != 3 || f2 == Integer.MAX_VALUE) {
            if (f == 0) {
                if (!contains) {
                    z2 = getNotificationsController().x(j2, null, false, false);
                }
                z2 = true;
            }
        }
        r49Var.setNotifications(z2);
    }

    public final float u2() {
        return (1.0f - n2()) * Math.max(this.X5, this.q6);
    }

    public final void u3() {
        TLRPC.ChatFull chatFull = this.y2;
        if (chatFull == null || chatFull.linked_chat_id == 0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", this.y2.linked_chat_id);
        if (getMessagesController().C(bundle, this, null, null)) {
            presentFragment(new zw1(bundle));
        }
    }

    public final void u4(boolean z) {
        byte b;
        int i;
        TLRPC.UserStatus userStatus;
        boolean z2;
        int i2 = 0;
        this.F2 = 0;
        int currentTime = getConnectionsManager().getCurrentTime();
        this.G2.clear();
        TLRPC.ChatFull chatFull = this.y2;
        if (!(chatFull instanceof TLRPC.TL_chatFull) && (!((z2 = chatFull instanceof TLRPC.TL_channelFull)) || chatFull.participants_count > 200 || chatFull.participants == null)) {
            if (!z2 || chatFull.participants_count <= 200) {
                return;
            }
            this.F2 = chatFull.online_count;
            return;
        }
        ArrayList arrayList = new ArrayList();
        while (true) {
            b = 1;
            if (i2 < this.y2.participants.participants.size()) {
                TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.y2.participants.participants.get(i2).user_id));
                if (X1 != null && (userStatus = X1.status) != null && ((userStatus.expires > currentTime || X1.id == getUserConfig().e()) && X1.status.expires > 10000)) {
                    this.F2++;
                }
                this.G2.add(Integer.valueOf(i2));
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
                    i2 = ny6.e(i, i2, 1, arrayList);
                }
                i = TLObject.FLAG_31;
                i2 = ny6.e(i, i2, 1, arrayList);
            } else {
                try {
                    break;
                } catch (Exception e) {
                    pj4.g(e, true);
                }
            }
        }
        Collections.sort(this.G2, Comparator$-EL.reversed(Comparator$-CC.comparingInt(new sp1(arrayList, b))));
        if (z && this.d != null && this.A4 > 0) {
            cm.Y3(this.a);
        }
        if (this.R == null || this.Q4 == -1) {
            return;
        }
        if ((this.G2.size() > 5 || this.Z4 == 2) && this.Z4 != 1) {
            this.R.m1(this.G2, this.y2);
        }
    }

    @Override // vo3
    public final boolean v(bp3 bp3Var) {
        return false;
    }

    public final int v2() {
        return l2() + w2();
    }

    public final void v3(boolean z) {
        TLRPC.TL_businessLocation tL_businessLocation;
        TLRPC.UserFull userFull = this.z2;
        if (userFull == null || (tL_businessLocation = userFull.business_location) == null) {
            return;
        }
        byte b = 0;
        if (tL_businessLocation.geo_point == null || z) {
            boolean z2 = g31.a;
            org.telegram.messenger.a.q();
            try {
                getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?q=" + this.z2.business_location.address, new Object[0]))));
                return;
            } catch (Exception e) {
                pj4.g(e, true);
                return;
            }
        }
        v69 v69Var = new v69(3, b);
        v69Var.setResourceProvider(this.D0);
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.local_id = -1;
        tL_message.peer_id = getMessagesController().y1(a());
        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
        TLRPC.TL_businessLocation tL_businessLocation2 = this.z2.business_location;
        tL_messageMediaGeo.geo = tL_businessLocation2.geo_point;
        tL_messageMediaGeo.address = tL_businessLocation2.address;
        tL_message.media = tL_messageMediaGeo;
        v69Var.Y0 = false;
        v69Var.O0(new ug7(ztc.w0, tL_message, false, false));
        presentFragment(v69Var);
    }

    public final void v4() {
        CharSequence charSequence;
        f69 f69Var = this.r;
        if (f69Var != null) {
            if ((!this.r6 || (charSequence = this.w6) == null) && (!this.W6 || (charSequence = this.V6) == null)) {
                charSequence = this.U6;
            }
            if (!f69Var.o(charSequence, !this.J1) || this.fragmentView == null) {
                return;
            }
            g3(false);
        }
    }

    @Override // aza
    public final boolean w() {
        return this.D6;
    }

    public final int w2() {
        return l2() == 0 ? cm.M(168.0f) : cm.M(152.0f);
    }

    public final void w3(int i, TLRPC.User user, TLRPC.ChatParticipant chatParticipant, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z) {
        boolean[] zArr = new boolean[1];
        p69 p69Var = new p69(this, user.id, this.i1, tL_chatAdminRights, this.I2.default_banned_rights, tL_chatBannedRights, str, i, zArr, user);
        p69Var.b1 = new r69(this, i, chatParticipant, z, zArr);
        presentFragment(p69Var);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(50:(1:285)(1:87)|88|(1:91)|(1:283)(1:97)|98|(2:100|(2:102|(1:104))(2:223|(1:230)(1:229)))(2:231|(1:233)(2:234|(1:282)(2:240|(1:242)(2:243|(2:245|(1:247)(1:248))(40:249|(1:251)(1:281)|252|(1:280)(1:266)|267|(2:269|(4:271|(1:279)(1:275)|276|(1:278)))|106|(1:222)(1:110)|111|112|113|(1:115)|116|(1:118)|119|(3:121|(1:123)|124)(1:219)|125|(1:127)(1:218)|128|(2:130|(1:132))(1:217)|133|(3:213|(1:215)|216)(2:137|(1:139)(1:212))|140|(2:208|(1:210)(1:211))(1:144)|(1:207)(1:150)|151|(1:206)|154|(2:156|(1:158))|159|(2:161|(1:163))|164|(3:166|(2:168|(1:194)(1:174))(1:195)|175)(4:196|(1:205)(1:202)|203|204)|176|(1:178)|179|(1:193)(1:185)|186|(1:188)|189)))))|105|106|(1:108)|222|111|112|113|(0)|116|(0)|119|(0)(0)|125|(0)(0)|128|(0)(0)|133|(1:135)|213|(0)|216|140|(1:142)|208|(0)(0)|(1:146)|207|151|(0)|206|154|(0)|159|(0)|164|(0)(0)|176|(0)|179|(2:181|183)|193|186|(0)|189) */
    /* JADX WARN: Code restructure failed: missing block: B:334:0x065c, code lost:
    
        if (r33.y2.can_view_participants != false) goto L336;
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
    public final void w4(boolean z) {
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
        qy5 m;
        qy5 m2;
        qy5 C;
        View m3;
        TLRPC.Chat chat;
        qy5 qy5Var;
        int i;
        TLRPC.VideoSize videoSize;
        rwc rwcVar;
        TLRPC.User user;
        qy5 qy5Var2;
        qy5 qy5Var3;
        TLRPC.User user2;
        TLRPC.UserStatus userStatus;
        boolean z5;
        z2b z2bVar;
        f89 f89Var;
        Drawable drawable;
        boolean z6;
        boolean F2;
        boolean z7;
        boolean z8;
        t12 t12Var;
        String str2;
        TL_stars.Tl_starsRating tl_starsRating;
        TL_stars.Tl_starsRating tl_starsRating2;
        qy5 qy5Var4;
        bp3 bp3Var;
        tn3 tn3Var;
        if (this.b0 == null || this.f == null || getParentActivity() == null) {
            return;
        }
        aw5 aw5Var = this.parentLayout;
        if (aw5Var == null || aw5Var.getFragmentStack().size() < 2) {
            obj = null;
        } else {
            Object obj2 = (org.telegram.ui.ActionBar.e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2);
            obj = obj2 instanceof t12 ? obj2 : null;
            if (obj2 instanceof iv6) {
                obj2 = ((iv6) obj2).Q;
            }
            if ((obj2 instanceof bp3) && (tn3Var = (bp3Var = (bp3) obj2).K3) != null) {
                ao3 ao3Var = tn3Var.a;
                if (wz8.B(ao3Var)) {
                    this.o5 = bp3Var;
                    obj = ao3Var;
                }
            }
        }
        if (obj instanceof zw1) {
            zw1 zw1Var = (zw1) obj;
            if (zw1Var.s1 != null && zw1Var.j4 == 8) {
                z2 = true;
                this.y5 = false;
                this.z5 = false;
                str = "";
                if (this.h1 == 0) {
                    TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.h1));
                    if (X1 == null) {
                        return;
                    }
                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                    boolean z9 = userProfilePhoto != null && userProfilePhoto.personal;
                    TLRPC.FileLocation fileLocation = userProfilePhoto != null ? userProfilePhoto.photo_big : null;
                    this.t0.q(X1);
                    boolean z10 = z9;
                    TLRPC.EmojiStatus emojiStatus = getMessagesController().L2(X1.id) ? null : X1.emoji_status;
                    uo7 uo7Var = this.I6;
                    uo7 a = uo7.a(emojiStatus);
                    this.I6 = a;
                    if (a == null) {
                        int n = muc.n(X1);
                        vo7 vo7Var = ep7.s1(this.currentAccount).L3;
                        a = vo7Var == null ? null : vo7Var.d(n);
                        this.I6 = a;
                    }
                    if (uo7Var != a) {
                        E4();
                    }
                    h89 h89Var = this.g1;
                    if (h89Var != null) {
                        boolean z11 = emojiStatus instanceof TLRPC.TL_emojiStatusCollectible;
                        h89Var.b(z11 ? ((TLRPC.TL_emojiStatusCollectible) emojiStatus).pattern_document_id : muc.m(X1), z11);
                    }
                    bdb bdbVar = this.W;
                    if (bdbVar != null) {
                        bdbVar.b.a(this.I6);
                        bdbVar.invalidate();
                    }
                    K3(emojiStatus instanceof TLRPC.TL_emojiStatusCollectible ? emojiStatus : null);
                    qy5 m4 = qy5.m(ztc.w0, 0, X1);
                    qy5 m5 = qy5.m(ztc.w0, 1, X1);
                    qy5 m6 = qy5.m(ztc.w0, 4, X1);
                    TLRPC.UserFull userFull = this.z2;
                    if (userFull != null) {
                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                        videoSize = kj4.T((userProfilePhoto2 == null || !userProfilePhoto2.personal) ? userFull.profile_photo : userFull.personal_photo);
                        if (videoSize != null) {
                            rwcVar = new rwc(videoSize, X1.premium, 2);
                            qy5 C2 = this.r0.C(m5, m4);
                            if (this.M2 == null) {
                                this.r0.H(rwcVar, m4, m5, z);
                            }
                            if (this.N2 == null) {
                                if (videoSize != null) {
                                    this.i0.setImageDrawable(rwcVar);
                                } else {
                                    if (m6 == null || X1.photo.personal) {
                                        user = X1;
                                        qy5Var3 = m5;
                                        d69 d69Var = this.i0;
                                        d69Var.a.X(C2, "g", m4, "100_100", qy5Var3, "50_50", this.t0, 0L, null, user, 1);
                                        qy5Var2 = m4;
                                        d69Var.f();
                                    } else {
                                        this.i0.getImageReceiver().B1 = true;
                                        d69 d69Var2 = this.i0;
                                        user = X1;
                                        qy5Var3 = m5;
                                        d69Var2.a.X(m6, "avatar", m4, "50_50", qy5Var3, "50_50", this.t0, 0L, null, user, 1);
                                        d69Var2.f();
                                        qy5Var2 = m4;
                                    }
                                    int i2 = this.S2;
                                    if (qy5Var3 == null ? i2 == -1 : i2 != -1) {
                                        r4(false, false);
                                        g3(true);
                                    }
                                    if (qy5Var2 != null || ((qy5Var4 = this.F0) != null && qy5Var2.s == qy5Var4.s)) {
                                        user2 = user;
                                    } else {
                                        this.F0 = qy5Var2;
                                        TLRPC.User user3 = user;
                                        getFileLoader().X(qy5Var2, user3, null, 0, 1);
                                        user2 = user3;
                                    }
                                    CharSequence r = muc.r(user2);
                                    if (user2.id != getUserConfig().e()) {
                                        long j2 = user2.id;
                                        if (j2 == 489000) {
                                            str = on6.M0(2131743138, null);
                                        } else if (j2 == 333000 || j2 == 777000 || j2 == 42777) {
                                            str = on6.M0(2131745159, null);
                                        } else if (ep7.K2(user2)) {
                                            str = on6.M0(2131743845, null);
                                        } else if (this.v2) {
                                            int i3 = user2.bot_active_users;
                                            str = i3 != 0 ? on6.H(',', "BotUsers", i3) : muc.e(user2);
                                        } else {
                                            boolean[] zArr = this.N0;
                                            zArr[0] = false;
                                            str = on6.d0(this.currentAccount, user2, zArr, z10 ? new boolean[1] : null);
                                            boolean z12 = (zArr[0] || getUserConfig().p() || (userStatus = user2.status) == null || (!(userStatus instanceof TLRPC.TL_userStatusRecently) && !(userStatus instanceof TLRPC.TL_userStatusLastMonth) && !(userStatus instanceof TLRPC.TL_userStatusLastWeek)) || !userStatus.by_me) ? false : true;
                                            f69 f69Var = this.r;
                                            z5 = z12;
                                            if (f69Var != null) {
                                                z5 = z12;
                                                if (!this.r6) {
                                                    int i4 = (zArr[0] && this.I6 == null) ? j6c.ki : j6c.v8;
                                                    f69Var.setTag(Integer.valueOf(i4));
                                                    z5 = z12;
                                                    if (!this.t2) {
                                                        this.r.setTextColor(N1(j6c.u0(i4, this.D0), Boolean.valueOf(zArr[0])));
                                                        z5 = z12;
                                                    }
                                                }
                                            }
                                            TLRPC.UserProfilePhoto userProfilePhoto3 = user2.photo;
                                            this.z5 = userProfilePhoto3 == null && userProfilePhoto3.personal;
                                            r = m14.m(r, this.f.getPaint().getFontMetricsInt(), false, null, 0);
                                            if (z2) {
                                                this.i0.setAnimateFromImageReceiver(((zw1) obj).s1.getAvatarImageView().getImageReceiver());
                                            }
                                            this.f.l(r, false);
                                            z2bVar = this.simpleActionBar;
                                            if (z2bVar != null) {
                                                z2bVar.setTitle(r);
                                            }
                                            this.r.setDrawablePadding(cm.M(9.0f));
                                            this.r.setRightDrawableInside(true);
                                            f69 f69Var2 = this.r;
                                            if (z5) {
                                                f89Var = null;
                                            } else {
                                                if (this.b7 == null) {
                                                    f89 f89Var2 = new f89(on6.M0(2131744414, null));
                                                    this.b7 = f89Var2;
                                                    f89Var2.setAlpha((int) (Math.min(1.0f, this.T1 / v2()) * 255.0f));
                                                    this.b7.a(lq2.f(this.o2, j6c.p1(0.5f, j6c.a(0.18f, -0.1f, this.f1)), 603979775));
                                                }
                                                f89Var = this.b7;
                                            }
                                            f69Var2.i(f89Var);
                                            this.r.setRightDrawableOnClick(!z5 ? new z49(this, (byte) 5) : null);
                                            if (this.H2 == null) {
                                                drawable = this.x;
                                                if (drawable == null) {
                                                    drawable = j6c.f4.getConstantState().newDrawable().mutate();
                                                    this.x = drawable;
                                                }
                                            } else {
                                                drawable = null;
                                            }
                                            this.f.setRightDrawableOutside(false);
                                            z6 = user2.scam;
                                            if (!z6 || user2.fake) {
                                                mu1 mu1Var = this.f;
                                                int i5 = !z6 ? 1 : 0;
                                                if (this.O == null) {
                                                    oaa oaaVar = new oaa(i5);
                                                    this.O = oaaVar;
                                                    oaaVar.b(j6c.u0(j6c.b8, this.D0));
                                                }
                                                mu1Var.j(this.O);
                                                this.n = on6.M0(2131745466, null);
                                            } else {
                                                boolean z13 = user2.verified;
                                                mu1 mu1Var2 = this.f;
                                                if (z13) {
                                                    mu1Var2.j(E2());
                                                    this.n = on6.M0(2131754734, null);
                                                } else {
                                                    mu1Var2.j(null);
                                                    this.n = null;
                                                }
                                            }
                                            if (!ep7.K2(user2) || gl3.f(emojiStatus) == 0) {
                                                getMessagesController().getClass();
                                                F2 = ep7.F2(user2);
                                                mu1 mu1Var3 = this.f;
                                                if (F2) {
                                                    mu1Var3.i(null);
                                                    this.h = null;
                                                    z7 = false;
                                                    z8 = false;
                                                } else {
                                                    mu1Var3.i(r2(null, true));
                                                    this.h = on6.M0(2131754797, null);
                                                    z7 = true;
                                                    z8 = false;
                                                }
                                            } else {
                                                this.f.i(r2(emojiStatus, true));
                                                this.h = on6.M0(2131754797, null);
                                                z8 = true;
                                                z7 = false;
                                            }
                                            if (drawable == null || this.H2 != null || user2.bot_verification_icon == 0) {
                                                this.f.setLeftDrawableOutside(false);
                                            } else {
                                                this.f.setLeftDrawableOutside(true);
                                                drawable = o2(user2.bot_verification_icon);
                                            }
                                            this.f.setLeftDrawable(drawable);
                                            if (!z8 || z7) {
                                                this.f.setRightDrawableOutside(true);
                                            }
                                            if (user2.self) {
                                                getMessagesController().getClass();
                                                if (ep7.F2(user2)) {
                                                    this.f.setRightDrawableOnClick(new z49(this, (byte) 6));
                                                }
                                            }
                                            if (!user2.self) {
                                                getMessagesController().getClass();
                                                if (ep7.F2(user2)) {
                                                    mu1 mu1Var4 = this.f;
                                                    TLRPC.User user4 = user2;
                                                    user2 = user4;
                                                    mu1Var4.setRightDrawableOnClick(new xg((Object) this, (Object) emojiStatus, (Object) user4, (Object) mu1Var4, (byte) 15));
                                                }
                                            }
                                            if (this.h1 != ztc.h(this.currentAccount).n) {
                                                if (this.y5) {
                                                    TLRPC.UserFull userFull2 = this.z2;
                                                    if (userFull2 == null || (tl_starsRating = userFull2.stars_rating) == null || tl_starsRating.stars >= 0) {
                                                        str2 = null;
                                                        str = on6.M0(2131747432, null);
                                                    } else {
                                                        str2 = null;
                                                        str = on6.M0(2131744697, null).toLowerCase(Locale.ROOT);
                                                    }
                                                } else {
                                                    str2 = null;
                                                }
                                                this.V6 = on6.M0(2131750801, str2);
                                            } else {
                                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                                                spannableStringBuilder.append((CharSequence) " d ");
                                                TLRPC.UserProfilePhoto userProfilePhoto4 = user2.photo;
                                                spannableStringBuilder.append((CharSequence) on6.M0((userProfilePhoto4 != null && userProfilePhoto4.personal && userProfilePhoto4.has_video) ? 2131751646 : 2131751647, null));
                                                spannableStringBuilder.setSpan(new dv3(), str.length() + 1, str.length() + 2, 0);
                                                this.V6 = spannableStringBuilder;
                                            }
                                            this.U6 = str;
                                            v4();
                                            t12Var = this.p5;
                                            if (t12Var != null) {
                                                t12Var.s();
                                            }
                                            this.i0.getImageReceiver().u0(PhotoViewer.S0(fileLocation) && (getLastStoryViewer() == null || getLastStoryViewer().w0.a != this.i0), this.y0 != null);
                                        }
                                    } else if (muc.s(this.z2)) {
                                        this.y5 = true;
                                        TLRPC.PhotoSize x = kj4.x(this.z2.fallback_photo.sizes, 1000, false, null, false);
                                        if (x != null) {
                                            this.A5.b0(qy5.i(x, this.z2.fallback_photo), "50_50", null, 0L, null, ztc.h(this.currentAccount).f(), 0);
                                        }
                                    } else {
                                        TLRPC.UserFull userFull3 = this.z2;
                                        str = (userFull3 == null || (tl_starsRating2 = userFull3.stars_rating) == null || tl_starsRating2.stars >= 0) ? on6.M0(2131747432, null) : on6.M0(2131744697, null).toLowerCase(Locale.ROOT);
                                    }
                                    z5 = false;
                                    TLRPC.UserProfilePhoto userProfilePhoto32 = user2.photo;
                                    this.z5 = userProfilePhoto32 == null && userProfilePhoto32.personal;
                                    r = m14.m(r, this.f.getPaint().getFontMetricsInt(), false, null, 0);
                                    if (z2) {
                                    }
                                    this.f.l(r, false);
                                    z2bVar = this.simpleActionBar;
                                    if (z2bVar != null) {
                                    }
                                    this.r.setDrawablePadding(cm.M(9.0f));
                                    this.r.setRightDrawableInside(true);
                                    f69 f69Var22 = this.r;
                                    if (z5) {
                                    }
                                    f69Var22.i(f89Var);
                                    this.r.setRightDrawableOnClick(!z5 ? new z49(this, (byte) 5) : null);
                                    if (this.H2 == null) {
                                    }
                                    this.f.setRightDrawableOutside(false);
                                    z6 = user2.scam;
                                    if (z6) {
                                    }
                                    mu1 mu1Var5 = this.f;
                                    int i52 = !z6 ? 1 : 0;
                                    if (this.O == null) {
                                    }
                                    mu1Var5.j(this.O);
                                    this.n = on6.M0(2131745466, null);
                                    if (ep7.K2(user2)) {
                                    }
                                    getMessagesController().getClass();
                                    F2 = ep7.F2(user2);
                                    mu1 mu1Var32 = this.f;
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
                                    if (this.h1 != ztc.h(this.currentAccount).n) {
                                    }
                                    this.U6 = str;
                                    v4();
                                    t12Var = this.p5;
                                    if (t12Var != null) {
                                    }
                                    this.i0.getImageReceiver().u0(PhotoViewer.S0(fileLocation) && (getLastStoryViewer() == null || getLastStoryViewer().w0.a != this.i0), this.y0 != null);
                                }
                            }
                            user = X1;
                            qy5Var2 = m4;
                            qy5Var3 = m5;
                            int i22 = this.S2;
                            if (qy5Var3 == null) {
                                r4(false, false);
                                g3(true);
                                if (qy5Var2 != null) {
                                }
                                user2 = user;
                                CharSequence r2 = muc.r(user2);
                                if (user2.id != getUserConfig().e()) {
                                }
                                z5 = false;
                                TLRPC.UserProfilePhoto userProfilePhoto322 = user2.photo;
                                this.z5 = userProfilePhoto322 == null && userProfilePhoto322.personal;
                                r2 = m14.m(r2, this.f.getPaint().getFontMetricsInt(), false, null, 0);
                                if (z2) {
                                }
                                this.f.l(r2, false);
                                z2bVar = this.simpleActionBar;
                                if (z2bVar != null) {
                                }
                                this.r.setDrawablePadding(cm.M(9.0f));
                                this.r.setRightDrawableInside(true);
                                f69 f69Var222 = this.r;
                                if (z5) {
                                }
                                f69Var222.i(f89Var);
                                this.r.setRightDrawableOnClick(!z5 ? new z49(this, (byte) 5) : null);
                                if (this.H2 == null) {
                                }
                                this.f.setRightDrawableOutside(false);
                                z6 = user2.scam;
                                if (z6) {
                                }
                                mu1 mu1Var52 = this.f;
                                int i522 = !z6 ? 1 : 0;
                                if (this.O == null) {
                                }
                                mu1Var52.j(this.O);
                                this.n = on6.M0(2131745466, null);
                                if (ep7.K2(user2)) {
                                }
                                getMessagesController().getClass();
                                F2 = ep7.F2(user2);
                                mu1 mu1Var322 = this.f;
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
                                if (this.h1 != ztc.h(this.currentAccount).n) {
                                }
                                this.U6 = str;
                                v4();
                                t12Var = this.p5;
                                if (t12Var != null) {
                                }
                                this.i0.getImageReceiver().u0(PhotoViewer.S0(fileLocation) && (getLastStoryViewer() == null || getLastStoryViewer().w0.a != this.i0), this.y0 != null);
                            } else {
                                r4(false, false);
                                g3(true);
                                if (qy5Var2 != null) {
                                }
                                user2 = user;
                                CharSequence r22 = muc.r(user2);
                                if (user2.id != getUserConfig().e()) {
                                }
                                z5 = false;
                                TLRPC.UserProfilePhoto userProfilePhoto3222 = user2.photo;
                                this.z5 = userProfilePhoto3222 == null && userProfilePhoto3222.personal;
                                r22 = m14.m(r22, this.f.getPaint().getFontMetricsInt(), false, null, 0);
                                if (z2) {
                                }
                                this.f.l(r22, false);
                                z2bVar = this.simpleActionBar;
                                if (z2bVar != null) {
                                }
                                this.r.setDrawablePadding(cm.M(9.0f));
                                this.r.setRightDrawableInside(true);
                                f69 f69Var2222 = this.r;
                                if (z5) {
                                }
                                f69Var2222.i(f89Var);
                                this.r.setRightDrawableOnClick(!z5 ? new z49(this, (byte) 5) : null);
                                if (this.H2 == null) {
                                }
                                this.f.setRightDrawableOutside(false);
                                z6 = user2.scam;
                                if (z6) {
                                }
                                mu1 mu1Var522 = this.f;
                                int i5222 = !z6 ? 1 : 0;
                                if (this.O == null) {
                                }
                                mu1Var522.j(this.O);
                                this.n = on6.M0(2131745466, null);
                                if (ep7.K2(user2)) {
                                }
                                getMessagesController().getClass();
                                F2 = ep7.F2(user2);
                                mu1 mu1Var3222 = this.f;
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
                                if (this.h1 != ztc.h(this.currentAccount).n) {
                                }
                                this.U6 = str;
                                v4();
                                t12Var = this.p5;
                                if (t12Var != null) {
                                }
                                this.i0.getImageReceiver().u0(PhotoViewer.S0(fileLocation) && (getLastStoryViewer() == null || getLastStoryViewer().w0.a != this.i0), this.y0 != null);
                            }
                        }
                    } else {
                        videoSize = null;
                    }
                    rwcVar = null;
                    qy5 C22 = this.r0.C(m5, m4);
                    if (this.M2 == null) {
                    }
                    if (this.N2 == null) {
                    }
                    user = X1;
                    qy5Var2 = m4;
                    qy5Var3 = m5;
                    int i222 = this.S2;
                    if (qy5Var3 == null) {
                    }
                } else if (this.i1 != 0) {
                    TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.i1));
                    if (M0 != null) {
                        this.I2 = M0;
                    } else {
                        M0 = this.I2;
                    }
                    w84 w84Var = this.b2;
                    if (w84Var != null) {
                        w84Var.j();
                    }
                    uo7 uo7Var2 = this.I6;
                    uo7 a2 = uo7.a(M0.emoji_status);
                    this.I6 = a2;
                    if (a2 == null) {
                        int I = dg2.I(M0);
                        vo7 vo7Var2 = ep7.s1(this.currentAccount).L3;
                        a2 = vo7Var2 == null ? null : vo7Var2.d(I);
                        this.I6 = a2;
                    }
                    if (uo7Var2 != a2) {
                        E4();
                    }
                    h89 h89Var2 = this.g1;
                    if (h89Var2 != null) {
                        h89Var2.b(dg2.J(M0), M0.emoji_status instanceof TLRPC.TL_emojiStatusCollectible);
                    }
                    TLRPC.EmojiStatus emojiStatus2 = M0.emoji_status;
                    K3(emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible ? (TLRPC.TL_emojiStatusCollectible) emojiStatus2 : null);
                    TLRPC.TL_forumTopic f2 = this.t1 ? getMessagesController().m4.f(this.i1, this.j1) : null;
                    if (dg2.T(M0)) {
                        if (!this.t1) {
                            TLRPC.ChatFull chatFull = this.y2;
                            if (chatFull != null) {
                                TLRPC.Chat chat2 = this.I2;
                                if (!chat2.megagroup) {
                                    if (chatFull.participants_count != 0) {
                                        if (!dg2.N(chat2)) {
                                        }
                                    }
                                }
                            }
                            G = this.I2.megagroup ? on6.M0(2131748461, null).toLowerCase() : dg2.t0(M0) ? on6.M0(2131752282, null).toLowerCase() : on6.M0(2131752293, null).toLowerCase();
                        }
                        if (this.t1) {
                            int i6 = f2 != null ? f2.totalMessagesCount - 1 : 0;
                            if (i6 > 0) {
                                on6.G(i6, "messages", Integer.valueOf(i6));
                            } else {
                                on6.a0("TopicProfileStatus", null, 2131743534, M0.title);
                            }
                            SpannableString spannableString = new SpannableString(">");
                            spannableString.setSpan(new mq2(R.drawable.arrow_newchat, 0), 0, 1, 33);
                            G = new SpannableStringBuilder(M0.title).append(' ').append((CharSequence) spannableString);
                            z3 = true;
                            if (z2) {
                                zw1 zw1Var2 = (zw1) obj;
                                boolean z14 = zw1Var2.s1.getSubtitleTextView() instanceof t3b;
                                ss1 ss1Var = zw1Var2.s1;
                                if (z14) {
                                    ((t3b) ss1Var.getSubtitleTextView()).getText();
                                } else if (ss1Var.getSubtitleTextView() instanceof ko) {
                                    ((ko) zw1Var2.s1.getSubtitleTextView()).getText();
                                }
                                this.i0.setAnimateFromImageReceiver(zw1Var2.s1.getAvatarImageView().getImageReceiver());
                            }
                            if (!this.t1) {
                                charSequence = f2 != null ? f2.title : "";
                            } else if (dg2.p0(M0)) {
                                charSequence = on6.M0(2131752178, null);
                            } else {
                                charSequence = M0.title;
                                if (charSequence == null) {
                                    charSequence = null;
                                }
                            }
                            if (charSequence == null) {
                                try {
                                    charSequence = m14.m(charSequence, this.f.getPaint().getFontMetricsInt(), false, null, 0);
                                } catch (Exception unused) {
                                }
                                l = this.f.l(charSequence, false);
                                z2b z2bVar2 = this.simpleActionBar;
                                if (z2bVar2 != null) {
                                    z2bVar2.setTitle(charSequence);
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
                                mu1 mu1Var6 = this.f;
                                int i7 = !z4 ? 1 : 0;
                                if (this.O == null) {
                                    oaa oaaVar2 = new oaa(i7);
                                    this.O = oaaVar2;
                                    oaaVar2.b(j6c.u0(j6c.b8, this.D0));
                                }
                                mu1Var6.j(this.O);
                                this.h = on6.M0(2131745466, null);
                            } else {
                                boolean z15 = M0.verified;
                                mu1 mu1Var7 = this.f;
                                if (z15) {
                                    mu1Var7.j(E2());
                                    this.h = on6.M0(2131754734, null);
                                } else {
                                    mu1Var7.j(null);
                                    this.h = null;
                                }
                            }
                            f = gl3.f(M0.emoji_status);
                            mu1 mu1Var8 = this.f;
                            if (f == 0) {
                                mu1Var8.i(r2(M0.emoji_status, false));
                                this.f.setRightDrawableOutside(true);
                                this.h = null;
                                if (dg2.w(1, M0)) {
                                    this.f.setRightDrawableOnClick(new z49(this, (byte) 7));
                                    if (this.V) {
                                        this.V = true;
                                        getMediaDataController().a1();
                                    }
                                } else {
                                    TLRPC.EmojiStatus emojiStatus3 = M0.emoji_status;
                                    if (emojiStatus3 instanceof TLRPC.TL_emojiStatusCollectible) {
                                        this.f.setRightDrawableOnClick(new i59(this, ((TLRPC.TL_emojiStatusCollectible) emojiStatus3).slug, r9 ? (byte) 1 : (byte) 0));
                                    }
                                }
                            } else {
                                mu1Var8.i(null);
                            }
                            j = M0.bot_verification_icon;
                            mu1 mu1Var9 = this.f;
                            if (j == 0) {
                                mu1Var9.setLeftDrawableOutside(true);
                                this.f.setLeftDrawable(o2(M0.bot_verification_icon));
                            } else {
                                mu1Var9.setLeftDrawable((Drawable) null);
                            }
                            if (dg2.d0(this.currentAccount, this.l1)) {
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                spannableStringBuilder2.append((CharSequence) "* ");
                                spannableStringBuilder2.setSpan(new mq2(R.drawable.mini_ephemeral_hidden_16, 0), 0, 1, 33);
                                spannableStringBuilder2.append((CharSequence) on6.M0(2131751885, null));
                                spannableStringBuilder2.append((CharSequence) " * ");
                                int length = spannableStringBuilder2.length();
                                spannableStringBuilder2.setSpan(new dv3(), length - 2, length - 1, 33);
                                spannableStringBuilder2.append(G);
                                G = spannableStringBuilder2;
                            }
                            this.U6 = G;
                            this.V6 = null;
                            v4();
                            if (this.t1) {
                                f69 f69Var3 = this.r;
                                if (z3) {
                                    f69Var3.setOnClickListener(new z49(this, (byte) 8));
                                } else {
                                    f69Var3.setOnClickListener(null);
                                    this.r.setClickable(false);
                                }
                            }
                            if (l) {
                                g3(true);
                            }
                            TLRPC.ChatPhoto chatPhoto = M0.photo;
                            TLRPC.FileLocation fileLocation2 = (chatPhoto != null || this.t1) ? null : chatPhoto.photo_big;
                            if (!this.t1) {
                                lw4.p(this.i0, f2, true, true, this.D0);
                                m2 = null;
                                C = null;
                                m = null;
                            } else if (dg2.p0(this.I2)) {
                                TLRPC.Chat u1 = getMessagesController().u1(this.I2.id);
                                this.t0.p(u1);
                                m = qy5.m(this.currentAccount, 0, u1);
                                m2 = qy5.m(this.currentAccount, 1, u1);
                                C = this.r0.C(m2, m);
                            } else {
                                this.t0.p(M0);
                                m = qy5.m(this.currentAccount, 0, M0);
                                m2 = qy5.m(this.currentAccount, 1, M0);
                                e69 e69Var = this.r0;
                                C = e69Var != null ? e69Var.C(m2, m) : null;
                            }
                            boolean H = this.r0.H(null, m, m2, z);
                            if ((m != null || H) && this.t2 && (m3 = this.c.m(0)) != null) {
                                this.a.C0(0, m3.getTop() - v2(), i83.h);
                            }
                            String str3 = (C == null && C.p == 2) ? "g" : null;
                            if (this.N2 == null || this.t1) {
                                chat = M0;
                            } else {
                                TLRPC.Chat chat3 = M0;
                                this.i0.k(C, str3, m2, "50_50", this.t0, chat3);
                                chat = chat3;
                            }
                            if (m != null && ((qy5Var = this.F0) == null || m.s != qy5Var.s)) {
                                this.F0 = m;
                                getFileLoader().X(m, chat, null, 0, 1);
                            }
                            this.i0.getImageReceiver().u0(PhotoViewer.S0(fileLocation2) && (getLastStoryViewer() == null || getLastStoryViewer().w0.a != this.i0), this.y0 != null);
                        } else if (!this.I2.megagroup) {
                            on6.S(new int[1], this.y2.participants_count);
                            boolean z16 = this.I2.megagroup;
                            TLRPC.ChatFull chatFull2 = this.y2;
                            if (z16) {
                                on6.G(chatFull2.participants_count, "Members", new Object[0]);
                                G = on6.H(',', "Members", this.y2.participants_count);
                            } else {
                                on6.G(chatFull2.participants_count, "Subscribers", new Object[0]);
                                G = on6.H(',', "Subscribers", this.y2.participants_count);
                            }
                        } else if (this.F2 <= 1 || (i = this.y2.participants_count) == 0) {
                            int i8 = this.y2.participants_count;
                            if (i8 == 0) {
                                G = M0.has_geo ? on6.M0(2131748324, null).toLowerCase() : dg2.t0(M0) ? on6.M0(2131748320, null).toLowerCase() : on6.M0(2131748323, null).toLowerCase();
                            } else {
                                on6.G(i8, "Members", new Object[0]);
                                G = on6.H(',', "Members", this.y2.participants_count);
                            }
                        } else {
                            on6.G(i, "Members", new Object[0]);
                            on6.G(Math.min(this.F2, this.y2.participants_count), "OnlineCount", new Object[0]);
                            G = ny6.m(on6.H(',', "Members", this.y2.participants_count), ", ", on6.H(',', "OnlineCount", Math.min(this.F2, this.y2.participants_count)));
                        }
                    } else if (dg2.k0(M0)) {
                        G = on6.M0(2131742248, null);
                    } else if (dg2.l0(M0)) {
                        G = on6.M0(2131742254, null);
                    } else {
                        int i9 = M0.participants_count;
                        TLRPC.ChatFull chatFull3 = this.y2;
                        if (chatFull3 != null && (chatParticipants = chatFull3.participants) != null) {
                            i9 = chatParticipants.participants.size();
                        }
                        G = (i9 == 0 || this.F2 <= 1) ? on6.G(i9, "Members", new Object[0]) : ny6.m(on6.G(i9, "Members", new Object[0]), ", ", on6.G(this.F2, "OnlineCount", new Object[0]));
                    }
                    z3 = false;
                    if (z2) {
                    }
                    if (!this.t1) {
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
                    mu1 mu1Var62 = this.f;
                    int i72 = !z4 ? 1 : 0;
                    if (this.O == null) {
                    }
                    mu1Var62.j(this.O);
                    this.h = on6.M0(2131745466, null);
                    f = gl3.f(M0.emoji_status);
                    mu1 mu1Var82 = this.f;
                    if (f == 0) {
                    }
                    j = M0.bot_verification_icon;
                    mu1 mu1Var92 = this.f;
                    if (j == 0) {
                    }
                    if (dg2.d0(this.currentAccount, this.l1)) {
                    }
                    this.U6 = G;
                    this.V6 = null;
                    v4();
                    if (this.t1) {
                    }
                    if (l) {
                    }
                    TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                    if (chatPhoto2 != null) {
                    }
                    if (!this.t1) {
                    }
                    boolean H2 = this.r0.H(null, m, m2, z);
                    if (m != null) {
                    }
                    this.a.C0(0, m3.getTop() - v2(), i83.h);
                    if (C == null) {
                    }
                    if (this.N2 == null) {
                    }
                    chat = M0;
                    if (m != null) {
                        this.F0 = m;
                        getFileLoader().X(m, chat, null, 0, 1);
                    }
                    this.i0.getImageReceiver().u0(PhotoViewer.S0(fileLocation2) && (getLastStoryViewer() == null || getLastStoryViewer().w0.a != this.i0), this.y0 != null);
                }
                g3(true);
            }
        }
        z2 = false;
        this.y5 = false;
        this.z5 = false;
        str = "";
        if (this.h1 == 0) {
        }
        g3(true);
    }

    @Override // hv6
    public final void x() {
        this.a.E0(0);
    }

    public final float x2(float f, float f2) {
        this.X6 = f;
        this.Z6 = f2;
        byte b = this.M1;
        float l = Utilities.l(b == 2 ? 1.0f : (this.W1 >= 1.0f || b == 0) ? this.o2 : 0.0f);
        bdb bdbVar = this.W;
        return Math.max(0.0f, (C2() + this.x5) * l) + nk4.z(1.0f, l, f2 * (bdbVar != null ? bdbVar.getVisibilityFactor() : 0.0f), f);
    }

    public final void x3(String str, p1 p1Var) {
        if (str.startsWith("@")) {
            getMessagesController().I3(str.substring(1), this, 0, p1Var);
            return;
        }
        if (str.startsWith("#") || str.startsWith("$")) {
            bp3 bp3Var = new bp3(null);
            bp3Var.s2 = str;
            presentFragment(bp3Var);
        } else {
            if (!str.startsWith("/") || this.parentLayout.getFragmentStack().size() <= 1) {
                return;
            }
            org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2);
            if (eVar instanceof zw1) {
                finishFragment();
                ((zw1) eVar).d0.N1(null, str, false, false);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x0202, code lost:
    
        if ((r4 instanceof org.telegram.tgnet.TLRPC.TL_fileLocationToBeDeprecated) == false) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0b4e, code lost:
    
        if ((v2() + (r2 + r3)) < r18.a.getMeasuredHeight()) goto L670;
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
    public final void x4() {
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
        u59 u59Var;
        r49 r49Var;
        ta9 ta9Var;
        int i2;
        long j;
        boolean z2;
        TLRPC.UserFull userFull;
        boolean z3;
        TLRPC.UserFull userFull2;
        TL_payments.starRefProgram starrefprogram;
        t89 t89Var;
        TLRPC.UserFull userFull3;
        TLRPC.ChatFull chatFull5;
        TLRPC.UserFull userFull4;
        TLRPC.ChatFull chatFull6;
        TLRPC.UserFull userFull5;
        TL_bots.BotInfo botInfo;
        TLRPC.UserFull userFull6;
        TLRPC.UserFull userFull7;
        t4(false);
        int i3 = this.R2;
        this.R2 = 0;
        this.S2 = -1;
        this.T2 = -1;
        this.W2 = -1;
        this.X2 = -1;
        this.Y2 = -1;
        this.Z2 = -1;
        this.a3 = -1;
        this.U2 = -1;
        this.V2 = -1;
        this.b3 = -1;
        this.e3 = -1;
        this.f3 = -1;
        this.c3 = -1;
        this.d3 = -1;
        this.g3 = -1;
        this.h3 = -1;
        this.i3 = -1;
        this.j3 = -1;
        this.k3 = -1;
        this.i4 = -1;
        this.j4 = -1;
        this.k4 = -1;
        this.l4 = -1;
        this.m4 = -1;
        this.n4 = -1;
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
        this.B3 = -1;
        this.C3 = -1;
        this.D3 = -1;
        this.o4 = -1;
        this.t4 = -1;
        this.botPermissionBiometry = -1;
        this.botPermissionEmojiStatus = -1;
        this.botPermissionLocation = -1;
        this.v4 = -1;
        this.p4 = -1;
        this.q4 = -1;
        this.r4 = -1;
        this.s4 = -1;
        this.Y3 = -1;
        this.Z3 = -1;
        this.b4 = -1;
        this.a4 = -1;
        this.d4 = -1;
        this.E3 = -1;
        this.F3 = -1;
        this.H3 = -1;
        this.I3 = -1;
        this.J3 = -1;
        this.K3 = -1;
        this.L3 = -1;
        this.N3 = -1;
        this.M3 = -1;
        this.O3 = -1;
        this.P3 = -1;
        this.w4 = -1;
        this.x4 = -1;
        this.Q3 = -1;
        this.c4 = -1;
        this.R3 = -1;
        this.T3 = -1;
        this.S3 = -1;
        this.V3 = -1;
        this.W3 = -1;
        this.X3 = -1;
        this.y4 = -1;
        this.G3 = -1;
        this.e4 = -1;
        this.f4 = -1;
        this.g4 = -1;
        this.h4 = -1;
        this.z4 = -1;
        this.A4 = -1;
        this.B4 = -1;
        this.C4 = -1;
        this.D4 = -1;
        this.E4 = -1;
        this.F4 = -1;
        this.M4 = -1;
        this.N4 = -1;
        this.K4 = -1;
        this.Q4 = -1;
        this.U3 = -1;
        this.G4 = -1;
        this.H4 = -1;
        this.I4 = -1;
        this.J4 = -1;
        this.L4 = -1;
        this.O4 = false;
        boolean z4 = true;
        this.P4 = (this.h1 == 0 || (userFull7 = this.z2) == null || userFull7.wallet_card == null || (this.u0 != null && !this.v1)) ? false : true;
        this.R4 = -1;
        this.S4 = -1;
        this.T4 = -1;
        ArrayList arrayList2 = this.X4;
        arrayList2.clear();
        ArrayList arrayList3 = this.Y4;
        arrayList3.clear();
        e0b e0bVar = this.U;
        if (e0bVar != null) {
            int[] iArr = e0bVar.c;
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
                z = this.U.f;
            }
            if (!z) {
                this.U.getClass();
            }
            if (!z && (userFull6 = this.z2) != null) {
                z = userFull6.stories_pinned_available;
            }
            if (!z && (userFull5 = this.z2) != null && (botInfo = userFull5.bot_info) != null) {
                z = botInfo.has_preview_medias;
            }
            if (!z && (((userFull4 = this.z2) != null && userFull4.stargifts_count > 0) || ((chatFull6 = this.y2) != null && chatFull6.stargifts_count > 0))) {
                z = true;
            }
            if (!z && (chatFull5 = this.y2) != null) {
                z = chatFull5.stories_pinned_available;
            }
            if (!z) {
                long j2 = this.i1;
                if (j2 != 0) {
                    fo7 L0 = ep7.s1(this.currentAccount).L0(-j2);
                    if (L0 != null) {
                    }
                }
                if (this.v2) {
                    long j3 = this.h1;
                    if (j3 != 0) {
                        fo7 L02 = ep7.s1(this.currentAccount).L0(j3);
                        if (L02 != null) {
                        }
                    }
                }
            }
            if (this.h1 == 0) {
                TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.h1));
                TLRPC.UserFull userFull8 = this.z2;
                if (userFull8 != null && userFull8.saved_music != null && (this.u0 == null || this.v1)) {
                    this.O4 = true;
                }
                if (this.E3 < 0 && this.F3 < 0) {
                    if (this.O4 || this.P4 || this.I6 != null || this.d0 == null) {
                        int i5 = this.R2;
                        this.R2 = i5 + 1;
                        this.F3 = i5;
                    } else {
                        int i6 = this.R2;
                        this.R2 = i6 + 1;
                        this.E3 = i6;
                    }
                }
                if (!muc.D(X1) || this.v1) {
                    String p = muc.p(X1);
                    TLRPC.UserFull userFull9 = this.z2;
                    boolean z5 = ((userFull9 == null || TextUtils.isEmpty(userFull9.about)) && (X1 == null || TextUtils.isEmpty(p))) ? false : true;
                    boolean z6 = (X1 == null || (TextUtils.isEmpty(X1.phone) && TextUtils.isEmpty(this.l5))) ? false : true;
                    if (!this.v2 && (userFull3 = this.z2) != null && userFull3.unofficial_security_risk) {
                        int i7 = this.R2;
                        this.p4 = i7;
                        this.R2 = i7 + 2;
                        this.q4 = i7 + 1;
                    }
                    TLRPC.UserFull userFull10 = this.z2;
                    if (userFull10 == null || (userFull10.flags2 & 64) == 0 || ((t89Var = this.A2) != null && t89Var.c && t89Var.d.isEmpty())) {
                        j = 0;
                    } else {
                        j = 0;
                        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.z2.personal_channel_id));
                        if (M0 != null && (dg2.t0(M0) || !dg2.r0(M0))) {
                            int i8 = this.R2;
                            this.U2 = i8;
                            this.R2 = i8 + 2;
                            this.V2 = i8 + 1;
                        }
                    }
                    if (!this.v2 && (z6 || !z5)) {
                        int i9 = this.R2;
                        this.R2 = i9 + 1;
                        this.K3 = i9;
                    }
                    TLRPC.UserFull userFull11 = this.z2;
                    if (userFull11 != null && !TextUtils.isEmpty(userFull11.about)) {
                        int i10 = this.R2;
                        this.R2 = i10 + 1;
                        this.N3 = i10;
                    }
                    if (X1 != null && p != null) {
                        int i11 = this.R2;
                        this.R2 = i11 + 1;
                        this.P3 = i11;
                    }
                    TLRPC.UserFull userFull12 = this.z2;
                    if (userFull12 != null) {
                        if (userFull12.birthday != null) {
                            int i12 = this.R2;
                            this.R2 = i12 + 1;
                            this.Y2 = i12;
                        }
                        if (userFull12.business_work_hours != null) {
                            int i13 = this.R2;
                            this.R2 = i13 + 1;
                            this.S3 = i13;
                        }
                        if (userFull12.business_location != null) {
                            int i14 = this.R2;
                            this.R2 = i14 + 1;
                            this.T3 = i14;
                        }
                        if (userFull12.note != null) {
                            int i15 = this.R2;
                            this.R2 = i15 + 1;
                            this.L3 = i15;
                        }
                    }
                    if (this.d0 == null && this.h1 != getUserConfig().e()) {
                        int i16 = this.R2;
                        this.R2 = i16 + 1;
                        this.R3 = i16;
                    }
                    boolean z7 = this.v2;
                    if (z7 && X1 != null && X1.bot_has_main_app) {
                        int i17 = this.R2;
                        this.R2 = i17 + 1;
                        this.o4 = i17;
                    }
                    int i18 = this.R2;
                    int i19 = i18 + 1;
                    this.R2 = i19;
                    this.V3 = i18;
                    if (X1 != null && X1.linked_community_id != j) {
                        this.r4 = i19;
                        this.R2 = i18 + 3;
                        this.s4 = i18 + 2;
                    }
                    if (z7 && (userFull2 = this.z2) != null && (starrefprogram = userFull2.starref_program) != null && (starrefprogram.flags & 2) == 0 && getMessagesController().q4.M2.f()) {
                        int i20 = this.R2;
                        this.W3 = i20;
                        this.R2 = i20 + 2;
                        this.X3 = i20 + 1;
                    }
                    if (this.v2) {
                        if (this.w2 == null && getContext() != null) {
                            this.w2 = ss0.d(getContext(), this.currentAccount, this.h1);
                        }
                        if (this.x2 == null && getContext() != null) {
                            this.x2 = tq0.b(getContext(), this.currentAccount, this.h1);
                        }
                        ss0 ss0Var = this.w2;
                        boolean z8 = ss0Var != null && ss0Var.d;
                        tq0 tq0Var = this.x2;
                        boolean z9 = tq0Var != null && tq0Var.f;
                        TLRPC.UserFull userFull13 = this.z2;
                        if (userFull13 == null || !userFull13.bot_can_manage_emoji_status) {
                            if (!wta.d((Activity) getContext(), this.currentAccount, this.h1)) {
                                z3 = false;
                                if (!z3 || z8 || z9) {
                                    int i21 = this.R2;
                                    int i22 = i21 + 1;
                                    this.R2 = i22;
                                    this.t4 = i21;
                                    if (z3) {
                                        int i23 = i21 + 2;
                                        this.R2 = i23;
                                        this.botPermissionEmojiStatus = i22;
                                        i22 = i23;
                                    }
                                    if (z8) {
                                        int i24 = i22 + 1;
                                        this.R2 = i24;
                                        this.botPermissionLocation = i22;
                                        i22 = i24;
                                    }
                                    if (z9) {
                                        int i25 = i22 + 1;
                                        this.R2 = i25;
                                        this.botPermissionBiometry = i22;
                                        i22 = i25;
                                    }
                                    this.R2 = i22 + 1;
                                    this.v4 = i22;
                                }
                            }
                        }
                        z3 = true;
                        if (!z3) {
                        }
                        int i212 = this.R2;
                        int i222 = i212 + 1;
                        this.R2 = i222;
                        this.t4 = i212;
                        if (z3) {
                        }
                        if (z8) {
                        }
                        if (z9) {
                        }
                        this.R2 = i222 + 1;
                        this.v4 = i222;
                    }
                    TLRPC.EncryptedChat encryptedChat = this.H2;
                    if (encryptedChat instanceof TLRPC.TL_encryptedChat) {
                        int i26 = this.R2;
                        this.w4 = i26;
                        this.x4 = i26 + 1;
                        this.R2 = i26 + 3;
                        this.y4 = i26 + 2;
                    }
                    if (X1 != null && !this.v2 && encryptedChat == null && X1.id != getUserConfig().e() && this.n1) {
                        int i27 = this.R2;
                        this.R4 = i27;
                        this.R2 = i27 + 2;
                        this.T4 = i27 + 1;
                    }
                    if (this.v2 && X1 != null && X1.bot && X1.bot_can_edit) {
                        int i28 = this.R2;
                        this.e4 = i28;
                        this.R2 = i28 + 2;
                        this.f4 = i28 + 1;
                    }
                    if (X1 != null && X1.bot) {
                        TLRPC.UserFull userFull14 = this.z2;
                        if (userFull14 != null && userFull14.can_view_revenue && hv0.g(this.currentAccount).i(this.h1) > j) {
                            int i29 = this.R2;
                            this.R2 = i29 + 1;
                            this.I4 = i29;
                        }
                        if (hv0.g(this.currentAccount).c(this.h1).amount > j || !hv0.g(this.currentAccount).k(this.h1).a[0].isEmpty()) {
                            int i30 = this.R2;
                            this.R2 = i30 + 1;
                            this.H4 = i30;
                        }
                    }
                    if (X1 != null && this.v2 && !X1.bot_nochats) {
                        int i31 = this.R2;
                        this.g4 = i31;
                        this.R2 = i31 + 2;
                        this.h4 = i31 + 1;
                    } else if (this.H4 >= 0) {
                        z2 = true;
                        if (!this.v1 && this.k5 && X1 != null && !X1.contact && !X1.bot && !muc.C(X1.id)) {
                            int i32 = this.R2;
                            this.R2 = i32 + 1;
                            this.d4 = i32;
                            z2 = true;
                        }
                        if (!this.v1 && this.h5 != 0 && this.i5 < j && dg2.y(13, getMessagesController().M0(Long.valueOf(-this.i5)))) {
                            int i33 = this.R2;
                            this.R2 = i33 + 1;
                            this.a4 = i33;
                            z2 = true;
                        }
                        if (!this.v1 || this.h5 == 0 || gz2.r(this.currentAccount).x(this.h1)) {
                            z4 = z2;
                        } else {
                            int i34 = this.R2;
                            this.R2 = i34 + 1;
                            this.b4 = i34;
                        }
                        if (z4) {
                            int i35 = this.R2;
                            this.R2 = i35 + 1;
                            this.c4 = i35;
                        }
                        if (!z || ((X1 != null && X1.bot && X1.bot_can_edit && X1.bot_has_main_app) || (!((userFull = this.z2) == null || userFull.common_chats_count == 0) || this.v1))) {
                            int i36 = this.R2;
                            this.R2 = i36 + 1;
                            this.Q4 = i36;
                        } else if (this.T4 == -1 && this.r1) {
                            int i37 = this.R2;
                            this.Y3 = i37;
                            this.R2 = i37 + 2;
                            this.T4 = i37 + 1;
                        }
                    }
                    z2 = false;
                    if (!this.v1) {
                        int i322 = this.R2;
                        this.R2 = i322 + 1;
                        this.d4 = i322;
                        z2 = true;
                    }
                    if (!this.v1) {
                        int i332 = this.R2;
                        this.R2 = i332 + 1;
                        this.a4 = i332;
                        z2 = true;
                    }
                    if (this.v1) {
                    }
                    z4 = z2;
                    if (z4) {
                    }
                    if (z) {
                    }
                    int i362 = this.R2;
                    this.R2 = i362 + 1;
                    this.Q4 = i362;
                } else {
                    if (this.N2 == null) {
                        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                        if (userProfilePhoto != null) {
                            TLRPC.FileLocation fileLocation = userProfilePhoto.photo_big;
                            if (!(fileLocation instanceof TLRPC.TL_fileLocation_layer97)) {
                            }
                        }
                        e69 e69Var = this.r0;
                        if (e69Var == null || e69Var.getRealCount() == 0) {
                            int i38 = this.R2;
                            this.S2 = i38;
                            this.R2 = i38 + 2;
                            this.T2 = i38 + 1;
                        }
                    }
                    int i39 = this.R2;
                    this.W2 = i39;
                    this.X2 = i39 + 1;
                    this.Z2 = i39 + 2;
                    this.a3 = i39 + 3;
                    this.R2 = i39 + 5;
                    this.h3 = i39 + 4;
                    Set set = getMessagesController().A3;
                    if (set.contains("PREMIUM_GRACE")) {
                        int i40 = this.R2;
                        this.c3 = i40;
                        this.R2 = i40 + 2;
                        this.d3 = i40 + 1;
                    } else if (set.contains("VALIDATE_PHONE_NUMBER")) {
                        int i41 = this.R2;
                        this.e3 = i41;
                        this.R2 = i41 + 2;
                        this.b3 = i41 + 1;
                    } else if (set.contains("VALIDATE_PASSWORD")) {
                        int i42 = this.R2;
                        this.g3 = i42;
                        this.R2 = i42 + 2;
                        this.f3 = i42 + 1;
                    }
                    int i43 = this.R2;
                    this.i3 = i43;
                    this.n3 = i43 + 1;
                    this.l3 = i43 + 2;
                    this.j3 = i43 + 3;
                    this.m3 = i43 + 4;
                    this.R2 = i43 + 6;
                    this.p3 = i43 + 5;
                    if (getMessagesController().q4.R0.f() || !getMessagesController().L0.isEmpty()) {
                        int i44 = this.R2;
                        this.R2 = i44 + 1;
                        this.o3 = i44;
                    }
                    int i45 = this.R2;
                    this.r3 = i45;
                    this.k3 = i45 + 1;
                    this.R2 = i45 + 3;
                    this.s3 = i45 + 2;
                    if (!getMessagesController().N3()) {
                        int i46 = this.R2;
                        this.R2 = i46 + 1;
                        this.i4 = i46;
                    }
                    if (getMessagesController().j5()) {
                        int i47 = this.R2;
                        this.R2 = i47 + 1;
                        this.j4 = i47;
                    }
                    afb.v(this.currentAccount, true).m();
                    org.telegram.messenger.a.m();
                    int i48 = this.R2;
                    this.R2 = i48 + 1;
                    this.k4 = i48;
                    if (!getMessagesController().N3()) {
                        int i49 = this.R2;
                        this.R2 = i49 + 1;
                        this.l4 = i49;
                    }
                    if (!getMessagesController().O3()) {
                        int i50 = this.R2;
                        this.R2 = i50 + 1;
                        this.m4 = i50;
                    }
                    if (this.i4 >= 0 || this.j4 >= 0 || this.k4 >= 0 || this.l4 >= 0 || this.m4 >= 0) {
                        int i51 = this.R2;
                        this.R2 = i51 + 1;
                        this.n4 = i51;
                    }
                    int i52 = this.R2;
                    this.t3 = i52;
                    this.u3 = i52 + 1;
                    this.v3 = i52 + 2;
                    int i53 = i52 + 4;
                    this.R2 = i53;
                    this.w3 = i52 + 3;
                    boolean z10 = g31.a;
                    if (z10) {
                        this.x3 = i53;
                        i53 = i52 + 6;
                        this.R2 = i53;
                        this.y3 = i52 + 5;
                    }
                    if (z10) {
                        this.z3 = i53;
                        int i54 = i53 + 2;
                        this.A3 = i53 + 1;
                        i53 += 3;
                        this.R2 = i53;
                        this.B3 = i54;
                    }
                    this.C3 = i53;
                    this.R2 = i53 + 2;
                    this.D3 = i53 + 1;
                }
            } else if (this.t1) {
                if (this.E3 < 0 && this.F3 < 0) {
                    if (this.O4 || this.P4 || this.I6 != null || this.d0 == null) {
                        int i55 = this.R2;
                        this.R2 = i55 + 1;
                        this.F3 = i55;
                    } else {
                        int i56 = this.R2;
                        this.R2 = i56 + 1;
                        this.E3 = i56;
                    }
                }
                int i57 = this.R2;
                int i58 = i57 + 1;
                this.R2 = i58;
                this.P3 = i57;
                if (this.d0 == null) {
                    int i59 = i57 + 2;
                    this.R2 = i59;
                    this.U3 = i58;
                    i58 = i59;
                }
                int i60 = i58 + 1;
                this.R2 = i60;
                this.V3 = i58;
                if (z) {
                    this.R2 = i58 + 2;
                    this.Q4 = i60;
                }
            } else if (this.i1 != 0) {
                TLRPC.ChatFull chatFull7 = this.y2;
                if ((chatFull7 != null && (!TextUtils.isEmpty(chatFull7.about) || (this.y2.location instanceof TLRPC.TL_channelLocation))) || dg2.t0(this.I2)) {
                    if (this.E3 < 0 && this.F3 < 0) {
                        if (this.O4 || this.P4 || this.I6 != null || this.d0 == null) {
                            int i61 = this.R2;
                            this.R2 = i61 + 1;
                            this.F3 = i61;
                        } else {
                            int i62 = this.R2;
                            this.R2 = i62 + 1;
                            this.E3 = i62;
                        }
                    }
                    if (this.d0 == null) {
                        int i63 = this.R2;
                        this.R2 = i63 + 1;
                        this.H3 = i63;
                    }
                    TLRPC.ChatFull chatFull8 = this.y2;
                    if (chatFull8 != null) {
                        if (!TextUtils.isEmpty(chatFull8.about)) {
                            int i64 = this.R2;
                            this.R2 = i64 + 1;
                            this.O3 = i64;
                        }
                        if (this.y2.location instanceof TLRPC.TL_channelLocation) {
                            int i65 = this.R2;
                            this.R2 = i65 + 1;
                            this.M3 = i65;
                        }
                    }
                    if (dg2.t0(this.I2)) {
                        int i66 = this.R2;
                        this.R2 = i66 + 1;
                        this.P3 = i66;
                    }
                }
                if (this.E3 < 0 && this.F3 < 0) {
                    if (this.O4 || this.P4 || this.I6 != null || this.d0 == null) {
                        int i67 = this.R2;
                        this.R2 = i67 + 1;
                        this.F3 = i67;
                    } else {
                        int i68 = this.R2;
                        this.R2 = i68 + 1;
                        this.E3 = i68;
                    }
                }
                if (this.d0 == null) {
                    if (this.H3 != -1) {
                        int i69 = this.R2;
                        this.R2 = i69 + 1;
                        this.Q3 = i69;
                    }
                    int i70 = this.R2;
                    this.R2 = i70 + 1;
                    this.R3 = i70;
                }
                int i71 = this.R2;
                if (i71 > 0) {
                    int i72 = i71 + 1;
                    this.R2 = i72;
                    this.V3 = i71;
                    i71 = i72;
                }
                TLRPC.Chat chat = this.I2;
                if (chat != null && chat.linked_community_id != 0) {
                    this.r4 = i71;
                    this.R2 = i71 + 2;
                    this.s4 = i71 + 1;
                }
                if (dg2.T(chat)) {
                    TLRPC.Chat chat2 = this.I2;
                    if (!chat2.megagroup) {
                        TLRPC.ChatFull chatFull9 = this.y2;
                        if (chatFull9 != null && (chat2.creator || chatFull9.can_view_participants)) {
                            if (this.d0 == null) {
                                int i73 = this.R2;
                                this.R2 = i73 + 1;
                                this.z4 = i73;
                            }
                            int i74 = this.R2;
                            int i75 = i74 + 1;
                            this.R2 = i75;
                            this.D4 = i74;
                            if (chatFull9.requests_pending > 0) {
                                int i76 = i74 + 2;
                                this.R2 = i76;
                                this.E4 = i75;
                                i75 = i76;
                            }
                            int i77 = i75 + 1;
                            this.R2 = i77;
                            this.F4 = i75;
                            if (chatFull9.banned_count != 0 || chatFull9.kicked_count != 0) {
                                this.R2 = i75 + 2;
                                this.M4 = i77;
                            }
                            if ((chatFull9.can_view_stars_revenue && (hv0.g(this.currentAccount).c(-this.i1).amount > 0 || !hv0.g(this.currentAccount).k(-this.i1).a[0].isEmpty())) || ((chatFull4 = this.y2) != null && chatFull4.can_view_revenue && hv0.g(this.currentAccount).i(-this.i1) > 0)) {
                                int i78 = this.R2;
                                this.R2 = i78 + 1;
                                this.J4 = i78;
                            }
                            int i79 = this.R2;
                            this.G4 = i79;
                            this.R2 = i79 + 2;
                            this.K4 = i79 + 1;
                        }
                        if (dg2.T(this.I2)) {
                            TLRPC.ChatFull chatFull10 = this.y2;
                            if (chatFull10 != null) {
                                if (this.t1 || (chatParticipants = chatFull10.participants) == null || chatParticipants.participants == null || (chatParticipants instanceof TLRPC.TL_chatParticipantsForbidden)) {
                                    if (!dg2.r0(this.I2) && dg2.w(3, this.I2) && this.y2.participants_hidden) {
                                        int i80 = this.R2;
                                        this.C4 = i80;
                                        this.R2 = i80 + 2;
                                        this.N4 = i80 + 1;
                                    }
                                    s59 s59Var = this.R;
                                    if (s59Var != null) {
                                        s59Var.F1();
                                    }
                                } else {
                                    if (dg2.w(3, this.I2) || (tL_chatBannedRights = this.I2.default_banned_rights) == null || !tL_chatBannedRights.invite_users) {
                                        int i81 = this.R2;
                                        this.R2 = i81 + 1;
                                        this.C4 = i81;
                                    }
                                    if (this.y2.participants.participants.size() <= 5 || !z) {
                                        if (this.C4 == -1 && this.d0 == null) {
                                            int i82 = this.R2;
                                            this.R2 = i82 + 1;
                                            this.z4 = i82;
                                        }
                                        int i83 = this.R2;
                                        this.A4 = i83;
                                        int size = this.y2.participants.participants.size() + i83;
                                        this.B4 = size;
                                        this.R2 = size + 1;
                                        this.N4 = size;
                                        arrayList2.addAll(this.y2.participants.participants);
                                        ArrayList arrayList4 = this.G2;
                                        if (arrayList4 != null) {
                                            arrayList3.addAll(arrayList4);
                                        }
                                        s59 s59Var2 = this.R;
                                        if (s59Var2 != null) {
                                            s59Var2.m1(null, null);
                                        }
                                    } else {
                                        if (this.C4 != -1) {
                                            int i84 = this.R2;
                                            this.R2 = i84 + 1;
                                            this.N4 = i84;
                                        }
                                        s59 s59Var3 = this.R;
                                        if (s59Var3 != null) {
                                            s59Var3.m1(this.G2, this.y2);
                                        }
                                    }
                                }
                            }
                        } else {
                            if (this.t1 || (chatFull3 = this.y2) == null || !this.I2.megagroup || (chatParticipants2 = chatFull3.participants) == null || (arrayList = chatParticipants2.participants) == null || arrayList.isEmpty()) {
                                if (!dg2.r0(this.I2) && dg2.w(3, this.I2) && (chatFull2 = this.y2) != null && chatFull2.participants_hidden) {
                                    int i85 = this.R2;
                                    this.C4 = i85;
                                    this.R2 = i85 + 2;
                                    this.N4 = i85 + 1;
                                }
                                s59 s59Var4 = this.R;
                                if (s59Var4 != null) {
                                    s59Var4.F1();
                                }
                            } else {
                                if (!dg2.r0(this.I2) && dg2.w(3, this.I2) && this.y2.participants_count < getMessagesController().V2) {
                                    int i86 = this.R2;
                                    this.R2 = i86 + 1;
                                    this.C4 = i86;
                                }
                                int size2 = this.y2.participants.participants.size();
                                if ((size2 <= 5 || !z || this.Z4 == 1) && this.Z4 != 2) {
                                    if (this.C4 == -1 && this.d0 == null) {
                                        int i87 = this.R2;
                                        this.R2 = i87 + 1;
                                        this.z4 = i87;
                                    }
                                    int i88 = this.R2;
                                    this.A4 = i88;
                                    int i89 = i88 + size2;
                                    this.B4 = i89;
                                    this.R2 = i89 + 1;
                                    this.N4 = i89;
                                    arrayList2.addAll(this.y2.participants.participants);
                                    ArrayList arrayList5 = this.G2;
                                    if (arrayList5 != null) {
                                        arrayList3.addAll(arrayList5);
                                    }
                                    this.Z4 = (byte) 1;
                                    s59 s59Var5 = this.R;
                                    if (s59Var5 != null) {
                                        s59Var5.m1(null, null);
                                    }
                                } else {
                                    if (this.C4 != -1) {
                                        int i90 = this.R2;
                                        this.R2 = i90 + 1;
                                        this.N4 = i90;
                                    }
                                    if (this.R != null) {
                                        if (!this.G2.isEmpty()) {
                                            this.Z4 = (byte) 2;
                                        }
                                        this.R.m1(this.G2, this.y2);
                                    }
                                }
                            }
                            if (this.T4 == -1) {
                                TLRPC.Chat chat3 = this.I2;
                                if (chat3.left && !chat3.kicked) {
                                    long j4 = ep7.w1(this.currentAccount).getLong("dialog_join_requested_time_" + this.l1, -1L);
                                    if (j4 <= 0 || System.currentTimeMillis() - j4 >= 120000) {
                                        r49 r49Var2 = this.d0;
                                        if (r49Var2 == null || !r49Var2.f()) {
                                            int i91 = this.R2;
                                            this.S4 = i91;
                                            this.R2 = i91 + 2;
                                            this.T4 = i91 + 1;
                                        }
                                        if (z) {
                                            int i92 = this.R2;
                                            this.R2 = i92 + 1;
                                            this.Q4 = i92;
                                        }
                                        if (this.Q4 == -1) {
                                            int i93 = this.R2;
                                            this.R2 = i93 + 1;
                                            this.G3 = i93;
                                        }
                                        if (this.actionBar != null) {
                                            i = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? cm.m : 0);
                                        } else {
                                            i = 0;
                                        }
                                        if (this.a != null && i3 <= this.R2) {
                                            i2 = this.I0;
                                            if (i2 != 0) {
                                            }
                                            u59Var = this.a;
                                            if (u59Var != null) {
                                                u59Var.setTranslateSelectorPosition(this.S3);
                                            }
                                            r49Var = this.d0;
                                            if (r49Var != null) {
                                                r49Var.o(7, z4);
                                            }
                                            ta9Var = this.f0;
                                            if (ta9Var != null) {
                                                TLRPC.UserFull userFull15 = this.z2;
                                                if (userFull15 != null) {
                                                    ta9Var.setMusicDocument(userFull15.saved_music);
                                                }
                                                this.f0.setVisibility(this.O4 ? 0 : 8);
                                                if (this.P4) {
                                                    this.g0.setBalance(this.z2.wallet_card.totalBalance());
                                                }
                                                this.g0.setVisibility(this.P4 ? 0 : 8);
                                                this.f0.invalidate();
                                                this.g0.invalidate();
                                                return;
                                            }
                                            return;
                                        }
                                        this.G0 = 0;
                                        u59Var = this.a;
                                        if (u59Var != null) {
                                        }
                                        r49Var = this.d0;
                                        if (r49Var != null) {
                                        }
                                        ta9Var = this.f0;
                                        if (ta9Var != null) {
                                        }
                                    }
                                }
                            }
                        }
                        z4 = false;
                        if (z) {
                        }
                        if (this.Q4 == -1) {
                        }
                        if (this.actionBar != null) {
                        }
                        if (this.a != null) {
                            i2 = this.I0;
                            if (i2 != 0) {
                            }
                            u59Var = this.a;
                            if (u59Var != null) {
                            }
                            r49Var = this.d0;
                            if (r49Var != null) {
                            }
                            ta9Var = this.f0;
                            if (ta9Var != null) {
                            }
                        }
                        this.G0 = 0;
                        u59Var = this.a;
                        if (u59Var != null) {
                        }
                        r49Var = this.d0;
                        if (r49Var != null) {
                        }
                        ta9Var = this.f0;
                        if (ta9Var != null) {
                        }
                    }
                }
                TLRPC.ChatFull chatFull11 = this.y2;
                if ((chatFull11 != null && chatFull11.can_view_stars_revenue && (hv0.g(this.currentAccount).c(-this.i1).amount > 0 || !hv0.g(this.currentAccount).k(-this.i1).a[0].isEmpty())) || ((chatFull = this.y2) != null && chatFull.can_view_revenue && hv0.g(this.currentAccount).i(-this.i1) > 0)) {
                    int i94 = this.R2;
                    this.J4 = i94;
                    this.R2 = i94 + 2;
                    this.K4 = i94 + 1;
                }
                if (dg2.T(this.I2)) {
                }
                z4 = false;
                if (z) {
                }
                if (this.Q4 == -1) {
                }
                if (this.actionBar != null) {
                }
                if (this.a != null) {
                }
                this.G0 = 0;
                u59Var = this.a;
                if (u59Var != null) {
                }
                r49Var = this.d0;
                if (r49Var != null) {
                }
                ta9Var = this.f0;
                if (ta9Var != null) {
                }
            }
            z4 = false;
            if (this.Q4 == -1) {
            }
            if (this.actionBar != null) {
            }
            if (this.a != null) {
            }
            this.G0 = 0;
            u59Var = this.a;
            if (u59Var != null) {
            }
            r49Var = this.d0;
            if (r49Var != null) {
            }
            ta9Var = this.f0;
            if (ta9Var != null) {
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
        if (this.h1 == 0) {
        }
        z4 = false;
        if (this.Q4 == -1) {
        }
        if (this.actionBar != null) {
        }
        if (this.a != null) {
        }
        this.G0 = 0;
        u59Var = this.a;
        if (u59Var != null) {
        }
        r49Var = this.d0;
        if (r49Var != null) {
        }
        ta9Var = this.f0;
        if (ta9Var != null) {
        }
    }

    public final float y2(float f) {
        this.a7 = f;
        byte b = this.M1;
        return nk4.z(1.0f, Utilities.l(b == 2 ? 1.0f : (this.W1 >= 1.0f || b == 0) ? this.o2 : 0.0f), this.W != null ? this.W.getVisibilityFactor() * cm.M(3.0f) : 0.0f, f);
    }

    /* JADX WARN: Removed duplicated region for block: B:152:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x044e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean y3(float f, float f2, int i, View view) {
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
        byte b2 = 13;
        String str3 = "";
        String str4 = null;
        byte b3 = 1;
        if (i == this.P3 || i == this.Z2) {
            if (this.h1 == 0) {
                if (this.i1 != 0 && (M0 = getMessagesController().M0(Long.valueOf(this.i1))) != null && (this.j1 != 0 || dg2.t0(M0))) {
                    K = dg2.K(M0, false);
                    b = gl3.b(K, M0.usernames);
                    if (this.h1 != 0) {
                    }
                }
                return false;
            }
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.h1));
            K = muc.p(X1);
            if (X1 != null && K != null) {
                b = gl3.b(K, X1.usernames);
                if (this.h1 != 0) {
                    TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(this.i1));
                    if (dg2.t0(M02)) {
                        StringBuilder sb2 = new StringBuilder("https://");
                        sb2.append(getMessagesController().S2);
                        sb2.append("/");
                        sb2.append(dg2.K(M02, false));
                        if (this.j1 != 0) {
                            str3 = "/" + this.j1;
                        }
                        sb2.append(str3);
                        sb = sb2.toString();
                    } else {
                        StringBuilder sb3 = new StringBuilder("https://");
                        sb3.append(getMessagesController().S2);
                        sb3.append("/c/");
                        sb3.append(M02.id);
                        if (this.j1 != 0) {
                            str3 = "/" + this.j1;
                        }
                        sb3.append(str3);
                        sb = sb3.toString();
                    }
                    s69 s69Var = new s69(this, getParentActivity(), sb, sb);
                    showDialog(s69Var);
                    if (b != null && !b.editable) {
                        TL_fragment.TL_getCollectibleInfo tL_getCollectibleInfo = new TL_fragment.TL_getCollectibleInfo();
                        TL_fragment.TL_inputCollectibleUsername tL_inputCollectibleUsername = new TL_fragment.TL_inputCollectibleUsername();
                        tL_inputCollectibleUsername.username = b.username;
                        tL_getCollectibleInfo.collectible = tL_inputCollectibleUsername;
                        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getCollectibleInfo, new nh8((Object) this, (Object) b, (Object) s69Var, (byte) 5)), getClassGuid());
                        return true;
                    }
                } else if (!g2(i, view3)) {
                    if (b != null && !b.editable) {
                        TL_fragment.TL_getCollectibleInfo tL_getCollectibleInfo2 = new TL_fragment.TL_getCollectibleInfo();
                        TL_fragment.TL_inputCollectibleUsername tL_inputCollectibleUsername2 = new TL_fragment.TL_inputCollectibleUsername();
                        tL_inputCollectibleUsername2.username = b.username;
                        tL_getCollectibleInfo2.collectible = tL_inputCollectibleUsername2;
                        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getCollectibleInfo2, new ym7(this, b, b2)), getClassGuid());
                        return true;
                    }
                    try {
                        d51.b0(this).i(on6.M0(2131743187, null)).j();
                        ((ClipboardManager) org.telegram.messenger.a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", "@" + K));
                        return true;
                    } catch (Exception e) {
                        pj4.g(e, true);
                        return true;
                    }
                }
            }
            return false;
            return true;
        }
        if (i != this.L3) {
            byte b4 = 2;
            if (i == this.K3 || i == this.X2) {
                if (!g2(i, view3)) {
                    TLRPC.User X12 = getMessagesController().X1(Long.valueOf(this.h1));
                    if (X12 != null && (str = X12.phone) != null && str.length() != 0 && getParentActivity() != null) {
                        byte b5 = 6;
                        if (i == this.K3 && X12.phone.startsWith("888")) {
                            TL_fragment.TL_inputCollectiblePhone tL_inputCollectiblePhone = new TL_fragment.TL_inputCollectiblePhone();
                            String str5 = X12.phone;
                            tL_inputCollectiblePhone.phone = str5;
                            TL_fragment.TL_getCollectibleInfo tL_getCollectibleInfo3 = new TL_fragment.TL_getCollectibleInfo();
                            tL_getCollectibleInfo3.collectible = tL_inputCollectiblePhone;
                            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getCollectibleInfo3, new nh8(this, str5, X12, b5)), getClassGuid());
                            return true;
                        }
                        y56 K2 = y56.K(this, view3);
                        K2.Z(this.a.b1(view3, false));
                        K2.w = false;
                        if (i == this.K3) {
                            TLRPC.UserFull userFull3 = this.z2;
                            if (userFull3 != null && userFull3.phone_calls_available) {
                                K2.b(R.drawable.msg_calls, on6.M0(2131752575, null), new u49(this, X12, b3), false);
                                if (this.z2.video_calls_available) {
                                    K2.b(R.drawable.msg_videocall, on6.M0(2131743130, null), new u49(this, X12, b4), false);
                                }
                            }
                            if (!this.j5) {
                                K2.b(R.drawable.msg_calls_regular, on6.M0(2131752609, null), new u49(this, X12, (byte) 3), false);
                            }
                        }
                        K2.b(R.drawable.msg_copy, on6.M0(2131751726, null), new u49(this, X12, (byte) 4), false);
                        if (this.j5) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(cm.V2(on6.M0(2131754235, null)));
                            int indexOf = TextUtils.indexOf((CharSequence) spannableStringBuilder, '*');
                            int lastIndexOf = TextUtils.lastIndexOf(spannableStringBuilder, '*');
                            if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
                                spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                                spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                                int i2 = lastIndexOf - 1;
                                spannableStringBuilder.setSpan(new wqc(cm.o()), indexOf, i2, 33);
                                spannableStringBuilder.setSpan(new bw4(j6c.C6, this.D0), indexOf, i2, 33);
                            }
                            K2.k();
                            K2.p(13, cm.M(200.0f), spannableStringBuilder);
                            if (K2.C() instanceof TextView) {
                                TextView textView = (TextView) K2.C();
                                int i3 = j6c.C5;
                                m7c.R(textView, j6c.V(j6c.u0(i3, this.D0), 0, 6), null, m7c.M(i3), this.D0);
                                textView.setOnClickListener(new p20((byte) 14));
                            }
                        }
                        K2.c0();
                        return true;
                    }
                }
                return true;
            }
            if (i == this.O3 || i == this.N3 || i == this.M3 || i == this.a3) {
                if (i != this.a3 || ((userFull = this.z2) != null && !TextUtils.isEmpty(userFull.about))) {
                    if (!g2(i, view3)) {
                        if (view3 instanceof s1) {
                            s1 s1Var = (s1) view3;
                            if (s1Var.k0 && s1Var.h0 <= 0.0f) {
                                s1Var.h();
                                return false;
                            }
                        }
                        if (i == this.M3) {
                            TLRPC.ChatFull chatFull = this.y2;
                            if (chatFull != null) {
                                TLRPC.ChannelLocation channelLocation = chatFull.location;
                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                    str4 = ((TLRPC.TL_channelLocation) channelLocation).address;
                                }
                            }
                        } else if (i == this.O3) {
                            TLRPC.ChatFull chatFull2 = this.y2;
                            if (chatFull2 != null) {
                                str4 = chatFull2.about;
                            }
                        } else {
                            TLRPC.UserFull userFull4 = this.z2;
                            if (userFull4 != null) {
                                str4 = userFull4.about;
                            }
                        }
                        String str6 = str4;
                        if (!TextUtils.isEmpty(str6)) {
                            String[] strArr = {"und"};
                            boolean s = ep7.s1(this.currentAccount).o4.s();
                            boolean[] zArr = {i == this.a3 || i == this.O3 || i == this.N3};
                            String C0 = rmc.C0();
                            ru ruVar = new ru(this, view3, str6, i, zArr, strArr, C0);
                            if (zArr[0]) {
                                tdf.b(str6, new qy1(this, strArr, zArr, C0, s, ruVar), new td8(ruVar, (byte) 19), false);
                                return true;
                            }
                            ruVar.run();
                            return true;
                        }
                    }
                    return true;
                }
            } else if ((i == this.S3 || i == this.T3) && getParentActivity() != null && (userFull2 = this.z2) != null) {
                if (i != this.S3) {
                    if (i == this.T3 && !g2(i, view3)) {
                        TLRPC.TL_businessLocation tL_businessLocation = this.z2.business_location;
                        if (tL_businessLocation != null) {
                            str2 = tL_businessLocation.address;
                            String str7 = str2;
                            AtomicReference atomicReference = new AtomicReference();
                            c0 c0Var = new c0(R.drawable.popup_fixed_alert, 0, this.D0, getParentActivity());
                            c0Var.a0 = new Path();
                            c0Var.setFitItems(true);
                            t7.c(false, false, c0Var, R.drawable.msg_copy, on6.M0(2131751726, null), false, this.D0).setOnClickListener(new eg((org.telegram.ui.ActionBar.e) this, (Object) atomicReference, (Serializable) str7, i, (byte) 6));
                            o8 o8Var = new o8(c0Var, -2, -2);
                            o8Var.e = true;
                            o8Var.c = (short) 220;
                            o8Var.setOutsideTouchable(true);
                            o8Var.setClippingEnabled(true);
                            o8Var.setAnimationStyle(R.style.PopupContextAnimation);
                            o8Var.setFocusable(true);
                            c0Var.measure(View.MeasureSpec.makeMeasureSpec(cm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cm.M(1000.0f), TLObject.FLAG_31));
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
                            if (cm.R1()) {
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
                    str2 = w88.r0(this.currentAccount, userFull2.user, tL_businessWorkHours);
                    String str72 = str2;
                    AtomicReference atomicReference2 = new AtomicReference();
                    c0 c0Var2 = new c0(R.drawable.popup_fixed_alert, 0, this.D0, getParentActivity());
                    c0Var2.a0 = new Path();
                    c0Var2.setFitItems(true);
                    t7.c(false, false, c0Var2, R.drawable.msg_copy, on6.M0(2131751726, null), false, this.D0).setOnClickListener(new eg((org.telegram.ui.ActionBar.e) this, (Object) atomicReference2, (Serializable) str72, i, (byte) 6));
                    o8 o8Var2 = new o8(c0Var2, -2, -2);
                    o8Var2.e = true;
                    o8Var2.c = (short) 220;
                    o8Var2.setOutsideTouchable(true);
                    o8Var2.setClippingEnabled(true);
                    o8Var2.setAnimationStyle(R.style.PopupContextAnimation);
                    o8Var2.setFocusable(true);
                    c0Var2.measure(View.MeasureSpec.makeMeasureSpec(cm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cm.M(1000.0f), TLObject.FLAG_31));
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
                    if (cm.R1() && (view2 = this.parentLayout.getView()) != null) {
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

    public final void y4(boolean z) {
        int i = z ? 8 : 0;
        this.a.setVisibility(i);
        this.b.setVisibility(z ? 0 : 8);
        this.X0.getSearchContainer().setVisibility(z ? 0 : 8);
        ga9 ga9Var = this.z0;
        if (ga9Var != null) {
            ga9Var.setActive(!z);
        }
        this.actionBar.E(z);
        this.b0.setVisibility(i);
        g69 g69Var = this.y0;
        if (g69Var != null) {
            g69Var.setVisibility(i);
        }
        this.f.setVisibility(i);
        this.r.setVisibility(i);
        g3b g3bVar = this.W0;
        if (g3bVar != null) {
            g3bVar.setAlpha(1.0f);
            this.W0.setVisibility(i);
        }
        this.X0.setVisibility(i);
        this.i0.setAlpha(1.0f);
        this.b0.setAlpha(1.0f);
        g69 g69Var2 = this.y0;
        if (g69Var2 != null) {
            g69Var2.setAlpha(1.0f);
        }
        ga9 ga9Var2 = this.z0;
        if (ga9Var2 != null) {
            ga9Var2.setAlpha(1.0f);
        }
        this.f.setAlpha(1.0f);
        this.r.setAlpha(this.r6 ? 0.0f : 1.0f);
        this.X0.setAlpha(1.0f);
        this.a.setAlpha(1.0f);
        this.b.setAlpha(1.0f);
        this.S.setAlpha(1.0f);
        if (z) {
            this.b.setEmptyView(this.S);
        } else {
            this.S.setVisibility(8);
        }
    }

    public final c83 z2() {
        c83 c83Var = this.N;
        if (c83Var != null) {
            return c83Var;
        }
        Drawable mutate = getParentActivity().getDrawable(R.drawable.msg_premium_liststar).mutate();
        this.H = mutate;
        mutate.setColorFilter(j6c.u0(j6c.ii, this.D0), PorterDuff.Mode.MULTIPLY);
        c83 c83Var2 = new c83(this.H, getParentActivity().getDrawable(R.drawable.msg_premium_prolfilestar).mutate());
        this.N = c83Var2;
        return c83Var2;
    }

    public final void z3() {
        ValueAnimator valueAnimator;
        if (!this.t2 || (valueAnimator = this.n2) == null || !valueAnimator.isRunning()) {
            A3(Q1(), org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? cm.m : 0));
        } else {
            this.i2 = this.A6;
            this.k2 = this.B6;
        }
    }

    public final void z4() {
        ImageView imageView;
        TLRPC.Chat chat;
        if (this.n0 == null || (imageView = this.o0) == null) {
            return;
        }
        if (!this.O1 || (chat = this.I2) == null || (chat.flags2 & 2048) == 0) {
            imageView.setTag(null);
            this.o0.setVisibility(8);
            this.n0.setTag(null);
            this.n0.setVisibility(8);
            return;
        }
        imageView.setTag(1);
        this.o0.setVisibility(0);
        this.n0.setTag(1);
        this.n0.setVisibility(0);
    }

    @Override // hv6
    public final void J() {
    }

    @Override // ez5
    public final void a0() {
    }

    public ProfileActivity(Bundle bundle) {
        this(bundle, null);
    }
}

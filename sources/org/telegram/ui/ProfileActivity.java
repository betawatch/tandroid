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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.Premium.LimitPreviewView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class ProfileActivity extends org.telegram.ui.ActionBar.e implements fq7, xj3, tga, ip5, zfa, cl6 {
    public static final RectF o7 = new RectF();
    public static final int p7 = pm.M(16.0f);
    public View A0;
    public boolean A1;
    public mu8 A2;
    public int A3;
    public int A4;
    public boolean A5;
    public float A6;
    public final pa5 B0;
    public int B1;
    public boolean B2;
    public int B3;
    public int B4;
    public bt8 B5;
    public hd7 B6;
    public final Paint C0;
    public boolean C1;
    public ox6 C2;
    public int C3;
    public int C4;
    public float C5;
    public final SparseIntArray C6;
    public ave D0;
    public boolean D1;
    public String D2;
    public int D3;
    public int D4;
    public float D5;
    public int D6;
    public byte E0;
    public boolean E1;
    public long E2;
    public int E3;
    public int E4;
    public boolean E5;
    public AnimatorSet E6;
    public vo5 F0;
    public xj6 F1;
    public int F2;
    public int F3;
    public int F4;
    public boolean F5;
    public int F6;
    public int G0;
    public boolean G1;
    public ArrayList G2;
    public int G3;
    public int G4;
    public ImageReceiver G5;
    public int G6;
    public Drawable H;
    public int H0;
    public long H1;
    public eub H2;
    public int H3;
    public int H4;
    public FrameLayout H5;
    public boolean H6;
    public Long I;
    public int I0;
    public float I1;
    public jlb I2;
    public int I3;
    public int I4;
    public FrameLayout[] I5;
    public boolean I6;
    public cn J;
    public boolean J0;
    public boolean J1;
    public igb J2;
    public int J3;
    public int J4;
    public SpannableStringBuilder J5;
    public boolean J6;
    public cn K;
    public boolean K0;
    public boolean K1;
    public TLRPC.ChannelParticipant K2;
    public int K3;
    public int K4;
    public SpannableStringBuilder K5;
    public p39 K6;
    public Drawable L;
    public boolean L0;
    public boolean L1;
    public oed L2;
    public int L3;
    public int L4;
    public e61[] L5;
    public final int[] L6;
    public k33 M;
    public boolean M0;
    public byte M1;
    public TLRPC.FileLocation M2;
    public int M3;
    public int M4;
    public k71 M5;
    public float M6;
    public k33 N;
    public final boolean[] N0;
    public boolean N1;
    public TLRPC.FileLocation N2;
    public int N3;
    public int N4;
    public FrameLayout N5;
    public CharSequence N6;
    public tt9 O;
    public boolean O0;
    public boolean O1;
    public vo5 O2;
    public int O3;
    public int O4;
    public e61 O5;
    public CharSequence O6;
    public UndoView P;
    public boolean P0;
    public boolean P1;
    public final Rect P2;
    public int P3;
    public int P4;
    public final boolean P5;
    public boolean P6;
    public rt8 Q;
    public boolean Q0;
    public boolean Q1;
    public wre Q2;
    public int Q3;
    public int Q4;
    public final dk8 Q5;
    public float Q6;
    public as8 R;
    public boolean R0;
    public boolean R1;
    public int R2;
    public int R3;
    public int R4;
    public float R5;
    public float R6;
    public r0b S;
    public ImageView S0;
    public boolean S1;
    public int S2;
    public int S3;
    public int S4;
    public View S5;
    public float S6;
    public boolean T;
    public zja T0;
    public float T1;
    public int T2;
    public int T3;
    public boolean T4;
    public int T5;
    public float T6;
    public sga U;
    public zja U0;
    public float U1;
    public int U2;
    public int U3;
    public boolean U4;
    public int U5;
    public bu8 U6;
    public boolean V;
    public zja V0;
    public float V1;
    public int V2;
    public int V3;
    public int V4;
    public int V5;
    public gu8 V6;
    public nta W;
    public zja W0;
    public float W1;
    public int W2;
    public int W3;
    public int W4;
    public int W5;
    public yh5 W6;
    public zf8 X;
    public zja X0;
    public int X1;
    public int X2;
    public int X3;
    public int X4;
    public en0 X5;
    public int X6;
    public n39 Y;
    public c8 Y0;
    public float Y1;
    public int Y2;
    public int Y3;
    public int Y4;
    public final i88 Y5;
    public Boolean Y6;
    public n39 Z;
    public c8 Z0;
    public ValueAnimator Z1;
    public int Z2;
    public int Z3;
    public boolean Z4;
    public eg8[] Z5;
    public ztb Z6;
    public cs8 a;
    public yh5 a0;
    public c8 a1;
    public boolean a2;
    public int a3;
    public int a4;
    public boolean a5;
    public ju8 a6;
    public int a7;
    public a89 b;
    public ks5 b0;
    public ImageView b1;
    public s24 b2;
    public int b3;
    public int b4;
    public int b5;
    public float b6;
    public boolean b7;
    private int botPermissionBiometry;
    private int botPermissionEmojiStatus;
    private int botPermissionLocation;
    public fs8 c;
    public ey9 c0;
    public c8 c1;
    public final HashMap c2;
    public int c3;
    public int c4;
    public final ArrayList c5;
    public int c6;
    public int c7;
    public qt8 d;
    public ar8 d0;
    public w80 d1;
    public float d2;
    public int d3;
    public int d4;
    public final ArrayList d5;
    public float d6;
    public int d7;
    public au8 e;
    public md7 e0;
    public float e1;
    public float e2;
    public int e3;
    public int e4;
    public byte e5;
    public final wn0 e6;
    public int e7;
    public ks1 f;
    public qw8 f0;
    public int f1;
    public float f2;
    public int f3;
    public int f4;
    public boolean f5;
    public ps8 f6;
    public final j25 f7;
    public eu8 g0;
    public du8 g1;
    public float g2;
    public int g3;
    public int g4;
    public boolean g5;
    public AnimatorSet g6;
    public final bn0 g7;
    public String h;
    public no h0;
    public long h1;
    public float h2;
    public int h3;
    public int h4;
    public ta5 h5;
    public AnimatorSet h6;
    public vh0 h7;
    public js8 i0;
    public long i1;
    public float i2;
    public int i3;
    public int i4;
    public View i5;
    public float i6;
    public final Paint i7;
    public AnimatorSet j0;
    public long j1;
    public float j2;
    public int j3;
    public int j4;
    public float j5;
    public boolean j6;
    public Drawable j7;
    public vd5 k0;
    public boolean k1;
    public float k2;
    public int k3;
    public int k4;
    public nka k5;
    public final ns8 k6;
    public Drawable k7;
    public ImageView l0;
    public long l1;
    public float l2;
    public int l3;
    public int l4;
    public int l5;
    public View l6;
    public Drawable l7;
    public ImageView m0;
    public boolean m1;
    public float m2;
    public int m3;
    public int m4;
    public int m5;
    public int m6;
    public jm2 m7;
    public String n;
    public ImageView n0;
    public boolean n1;
    public ValueAnimator n2;
    public int n3;
    public int n4;
    public int n5;
    public int n6;
    public final int[] n7;
    public ImageView o0;
    public boolean o1;
    public float o2;
    public int o3;
    public int o4;
    public long o5;
    public CharSequence o6;
    public zze p0;
    public long p1;
    public float p2;
    public int p3;
    public int p4;
    public boolean p5;
    public boolean p6;
    public ou8 q0;
    public boolean q1;
    public final float[] q2;
    public int q3;
    public int q4;
    public boolean q5;
    public final ms8 q6;
    public ks8 r;
    public ja5 r0;
    public boolean r1;
    public boolean r2;
    public int r3;
    public int r4;
    public String r5;
    public float[] r6;
    public p39 s;
    public st8 s0;
    public boolean s1;
    public boolean s2;
    public int s3;
    public int s4;
    public String s5;
    public float s6;
    public md0 t0;
    public boolean t1;
    public boolean t2;
    public int t3;
    public int t4;
    public String t5;
    public float t6;
    public jp5 u0;
    public boolean u1;
    public final Paint u2;
    public int u3;
    public int u4;
    public dk3 u5;
    public final float[] u6;
    public int v0;
    public boolean v1;
    public boolean v2;
    public int v3;
    public int v4;
    public yy1 v5;
    public final float[] v6;
    public AnimatorSet w;
    public zze w0;
    public boolean w1;
    public ds0 w2;
    public int w3;
    public int w4;
    public final HashSet w5;
    public boolean w6;
    public Drawable x;
    public ew8 x0;
    public int x1;
    public fq0 x2;
    public int x3;
    public int x4;
    public cm x5;
    public kt8 x6;
    public Drawable y;
    public ls8 y0;
    public boolean y1;
    public nlb y2;
    public int y3;
    public int y4;
    public final ns8 y5;
    public float y6;
    public aw8 z0;
    public boolean z1;
    public x8d z2;
    public int z3;
    public int z4;
    public final ss8 z5;
    public final RectF z6;

    public ProfileActivity(Bundle bundle, sga sgaVar) {
        super(bundle);
        this.h = null;
        this.n = null;
        this.A0 = null;
        this.B0 = new pa5(this, (byte) 1);
        this.C0 = new Paint(1);
        this.N0 = new boolean[1];
        this.e1 = 1.0f;
        this.F1 = new xj6();
        this.P1 = true;
        this.Q1 = false;
        this.R1 = false;
        this.S1 = false;
        this.U1 = 1.0f;
        this.c2 = new HashMap();
        byte b = 2;
        this.q2 = new float[]{0.0f, 1.0f};
        this.u2 = new Paint();
        this.F2 = -1;
        this.P2 = new Rect();
        this.c5 = new ArrayList();
        this.d5 = new ArrayList();
        this.e5 = (byte) 0;
        this.f5 = true;
        this.g5 = true;
        this.l5 = 0;
        this.m5 = 0;
        this.n5 = 0;
        this.o5 = 0L;
        this.w5 = new HashSet();
        this.y5 = new ns8(this, (byte) 0);
        this.z5 = new ss8(this);
        this.P5 = yda.o() >= 2;
        this.Q5 = new dk8(this, b);
        this.Y5 = new i88(this, (byte) 8);
        this.d6 = 1.0f;
        this.e6 = new wn0(0, new br8(this, (byte) 7), q33.h, 380L, true);
        this.k6 = new ns8(this, (byte) 1);
        this.q6 = new ms8(this, b);
        this.r6 = null;
        this.u6 = new float[2];
        this.v6 = new float[2];
        this.z6 = new RectF();
        this.C6 = new SparseIntArray();
        this.E6 = null;
        this.F6 = -1;
        this.L6 = new int[3];
        this.M6 = -1.0f;
        j25 j25Var = new j25();
        this.f7 = j25Var;
        bn0 bn0Var = new bn0(j25Var, j25Var, j25Var);
        this.g7 = bn0Var;
        this.i7 = new Paint();
        this.n7 = new int[7];
        this.U = sgaVar;
        bn0Var.g = new l99(0, false);
    }

    public static float D2(nka nkaVar) {
        return (nkaVar.getScaleY() * (nkaVar.getTextOffsetY() - nkaVar.getPivotY())) + nkaVar.getPivotY();
    }

    public static void J3(Activity activity, boolean z) {
        if (activity == null) {
            return;
        }
        bf bfVar = new bf(3, null, activity);
        bfVar.m0 = false;
        bfVar.show();
        Utilities.e.b(new pq6((Object) bfVar, z, (Object) activity, (byte) 17));
    }

    public static boolean L2(x72 x72Var) {
        return (x72Var.getSubtitleTextView() instanceof nka) && O2((nka) x72Var.getSubtitleTextView());
    }

    public static void M3(FrameLayout frameLayout, float f) {
        frameLayout.animate().cancel();
        frameLayout.setTranslationY(p7 * f);
        frameLayout.setAlpha(1.0f - f);
        frameLayout.setVisibility(f < 1.0f ? 0 : 4);
    }

    public static boolean O2(nka nkaVar) {
        CharSequence text = nkaVar.getText();
        return text != null && nkaVar.getMeasuredWidth() > 0 && nkaVar.getPaint().measureText(text.toString()) > ((float) ((nkaVar.getMaxTextWidth() - nkaVar.getPaddingLeft()) - nkaVar.getPaddingRight()));
    }

    public static void R3(int i, View view) {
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

    public static void S1(View view, Canvas canvas, RectF rectF, ViewGroup viewGroup) {
        if (view == null || view.getVisibility() != 0 || view.getAlpha() <= 0.0f) {
            return;
        }
        RectF rectF2 = o7;
        if (vrf.c(view, viewGroup, rectF2) && RectF.intersects(rectF2, rectF)) {
            mm0.b(new wc0(view, (byte) 8), canvas, rectF, view, viewGroup, (int) (view.getAlpha() * 255.0f));
        }
    }

    public static void S3(zja zjaVar, boolean z, boolean z2) {
        if (qm8.B(zjaVar)) {
            zjaVar.Z(z, z2);
        } else if (zjaVar != null) {
            zjaVar.setVisibility(z ? 0 : 8);
        }
    }

    public static SpannableStringBuilder c2(String str, int i, ave aveVar) {
        int u0 = eve.u0(i, aveVar);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        ws8 ws8Var = new ws8(9);
        ws8Var.w = str;
        if (ws8Var.c != null) {
            ws8Var.c = null;
            ws8Var.a();
        }
        ws8Var.f = u0;
        ws8Var.n = false;
        spannableStringBuilder.setSpan(ws8Var, 0, spannableStringBuilder.length(), 0);
        dg4[] dg4VarArr = (dg4[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), dg4.class);
        if (dg4VarArr != null) {
            for (dg4 dg4Var : dg4VarArr) {
                dg4Var.getClass();
                dg4Var.f = eve.u0(i, aveVar);
                dg4Var.r = i;
                dg4Var.s = aveVar;
                dg4Var.n = true;
            }
        }
        return spannableStringBuilder;
    }

    public static void i3(String str, StringBuilder sb) {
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

    public static ProfileActivity m3(long j) {
        Bundle bundle = new Bundle();
        if (j >= 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        return new ProfileActivity(bundle, null);
    }

    @Override // ip5
    public final boolean A() {
        return false;
    }

    public final View A2() {
        dk3 dk3Var = this.u5;
        return (dk3Var == null || dk3Var.getFragmentView() == null) ? this.v5.G() : this.u5.getFragmentView();
    }

    public final void A3(boolean z) {
        fib fibVar;
        x8d x8dVar = this.z2;
        if (x8dVar == null || (fibVar = x8dVar.business_location) == null) {
            return;
        }
        byte b = 0;
        if (fibVar.geo_point == null || z) {
            boolean z2 = i21.a;
            org.telegram.messenger.a.q();
            try {
                getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?q=" + this.z2.business_location.address, new Object[0]))));
                return;
            } catch (Exception e) {
                xc4.g(e, true);
                return;
            }
        }
        vs8 vs8Var = new vs8(3, b);
        vs8Var.setResourceProvider(this.D0);
        lgc lgcVar = new lgc();
        lgcVar.local_id = -1;
        lgcVar.peer_id = getMessagesController().C1(a());
        pec pecVar = new pec();
        fib fibVar2 = this.z2.business_location;
        pecVar.geo = fibVar2.geo_point;
        pecVar.address = fibVar2.address;
        lgcVar.media = pecVar;
        vs8Var.Y0 = false;
        vs8Var.O0(new n57(yhf.w0, lgcVar, false, false));
        presentFragment(vs8Var);
    }

    public final void A4() {
        CharSequence charSequence;
        ks8 ks8Var = this.r;
        if (ks8Var != null) {
            if ((!this.j6 || (charSequence = this.o6) == null) && (!this.P6 || (charSequence = this.O6) == null)) {
                charSequence = this.N6;
            }
            if (!ks8Var.o(charSequence, !this.J1) || this.fragmentView == null) {
                return;
            }
            k3(false);
        }
    }

    public final float B2() {
        if (this.W == null) {
            return 0.0f;
        }
        return this.W.getVisibilityFactor() * pm.M(22.0f);
    }

    public final void B3(int i, w8d w8dVar, qnb qnbVar, klb klbVar, mlb mlbVar, String str, boolean z) {
        boolean[] zArr = new boolean[1];
        qs8 qs8Var = new qs8(this, w8dVar.id, this.i1, klbVar, this.I2.default_banned_rights, mlbVar, str, i, zArr, w8dVar);
        qs8Var.b1 = new rs8(this, i, qnbVar, z, zArr);
        presentFragment(qs8Var);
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
    /* JADX WARN: Removed duplicated region for block: B:370:0x0935  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x0952  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x0996  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x09af  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x09c2  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x0aad  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x09cd  */
    /* JADX WARN: Removed duplicated region for block: B:435:0x0944  */
    /* JADX WARN: Removed duplicated region for block: B:439:0x0929  */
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
    public final void B4(boolean z) {
        Object obj;
        boolean z2;
        String str;
        CharSequence G;
        xnb xnbVar;
        boolean z3;
        CharSequence charSequence;
        boolean l;
        boolean z4;
        long f;
        long j;
        vo5 m;
        vo5 m2;
        vo5 C;
        View m3;
        jlb jlbVar;
        vo5 vo5Var;
        int i;
        hbd hbdVar;
        pkf pkfVar;
        w8d w8dVar;
        vo5 vo5Var2;
        vo5 vo5Var3;
        w8d w8dVar2;
        x9d x9dVar;
        boolean z5;
        sja sjaVar;
        bu8 bu8Var;
        Drawable drawable;
        boolean z6;
        boolean J2;
        boolean z7;
        boolean z8;
        yy1 yy1Var;
        String str2;
        gyc gycVar;
        gyc gycVar2;
        vo5 vo5Var4;
        dk3 dk3Var;
        aj3 aj3Var;
        if (this.b0 == null || this.f == null || getParentActivity() == null) {
            return;
        }
        hm5 hm5Var = this.parentLayout;
        if (hm5Var == null || hm5Var.getFragmentStack().size() < 2) {
            obj = null;
        } else {
            Object obj2 = (org.telegram.ui.ActionBar.e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2);
            obj = obj2 instanceof yy1 ? obj2 : null;
            if (obj2 instanceof dl6) {
                obj2 = ((dl6) obj2).Q;
            }
            if ((obj2 instanceof dk3) && (aj3Var = (dk3Var = (dk3) obj2).K3) != null) {
                fj3 fj3Var = aj3Var.a;
                if (qm8.B(fj3Var)) {
                    this.u5 = dk3Var;
                    obj = fj3Var;
                }
            }
        }
        if (obj instanceof ku1) {
            ku1 ku1Var = (ku1) obj;
            if (ku1Var.t1 != null && ku1Var.k4 == 8) {
                z2 = true;
                this.E5 = false;
                this.F5 = false;
                str = "";
                if (this.h1 == 0) {
                    w8d b2 = getMessagesController().b2(Long.valueOf(this.h1));
                    if (b2 == null) {
                        return;
                    }
                    u9d u9dVar = b2.photo;
                    boolean z9 = u9dVar != null && u9dVar.personal;
                    TLRPC.FileLocation fileLocation = u9dVar != null ? u9dVar.photo_big : null;
                    this.t0.p(b2);
                    boolean z10 = z9;
                    xtb xtbVar = getMessagesController().P2(b2.id) ? null : b2.emoji_status;
                    hd7 hd7Var = this.B6;
                    hd7 a = hd7.a(xtbVar);
                    this.B6 = a;
                    if (a == null) {
                        int n = hif.n(b2);
                        vz0 vz0Var = rd7.w1(this.currentAccount).L3;
                        a = vz0Var == null ? null : vz0Var.g(n);
                        this.B6 = a;
                    }
                    if (hd7Var != a) {
                        J4();
                    }
                    du8 du8Var = this.g1;
                    if (du8Var != null) {
                        boolean z11 = xtbVar instanceof ztb;
                        du8Var.b(z11 ? ((ztb) xtbVar).pattern_document_id : hif.m(b2), z11);
                    }
                    nta ntaVar = this.W;
                    if (ntaVar != null) {
                        ntaVar.b.a(this.B6);
                        ntaVar.invalidate();
                    }
                    P3(xtbVar instanceof ztb ? xtbVar : null);
                    vo5 m4 = vo5.m(yhf.w0, 0, b2);
                    vo5 m5 = vo5.m(yhf.w0, 1, b2);
                    vo5 m6 = vo5.m(yhf.w0, 4, b2);
                    x8d x8dVar = this.z2;
                    if (x8dVar != null) {
                        u9d u9dVar2 = b2.photo;
                        hbdVar = sc4.U((u9dVar2 == null || !u9dVar2.personal) ? x8dVar.profile_photo : x8dVar.personal_photo);
                        if (hbdVar != null) {
                            pkfVar = new pkf(hbdVar, b2.premium, 2);
                            vo5 C2 = this.r0.C(m5, m4);
                            if (this.M2 == null) {
                                this.r0.H(pkfVar, m4, m5, z);
                            }
                            if (this.N2 == null) {
                                if (hbdVar != null) {
                                    this.i0.setImageDrawable(pkfVar);
                                } else {
                                    if (m6 == null || b2.photo.personal) {
                                        w8dVar = b2;
                                        vo5Var3 = m5;
                                        js8 js8Var = this.i0;
                                        js8Var.a.W(C2, "g", m4, "100_100", vo5Var3, "50_50", this.t0, 0L, null, w8dVar, 1);
                                        vo5Var2 = m4;
                                        js8Var.g();
                                    } else {
                                        this.i0.getImageReceiver().B1 = true;
                                        js8 js8Var2 = this.i0;
                                        w8dVar = b2;
                                        vo5Var3 = m5;
                                        js8Var2.a.W(m6, "avatar", m4, "50_50", vo5Var3, "50_50", this.t0, 0L, null, w8dVar, 1);
                                        js8Var2.g();
                                        vo5Var2 = m4;
                                    }
                                    int i2 = this.S2;
                                    if (vo5Var3 == null ? i2 == -1 : i2 != -1) {
                                        w4(false, false);
                                        k3(true);
                                    }
                                    if (vo5Var2 != null || ((vo5Var4 = this.F0) != null && vo5Var2.s == vo5Var4.s)) {
                                        w8dVar2 = w8dVar;
                                    } else {
                                        this.F0 = vo5Var2;
                                        w8d w8dVar3 = w8dVar;
                                        getFileLoader().Y(vo5Var2, w8dVar3, null, 0, 1);
                                        w8dVar2 = w8dVar3;
                                    }
                                    CharSequence r = hif.r(w8dVar2);
                                    if (w8dVar2.id != getUserConfig().e()) {
                                        long j2 = w8dVar2.id;
                                        if (j2 == 489000) {
                                            str = md6.M0(2131742967, null);
                                        } else if (j2 == 333000 || j2 == 777000 || j2 == 42777) {
                                            str = md6.M0(2131745084, null);
                                        } else if (rd7.O2(w8dVar2)) {
                                            str = md6.M0(2131743676, null);
                                        } else if (this.v2) {
                                            int i3 = w8dVar2.bot_active_users;
                                            str = i3 != 0 ? md6.H(',', "BotUsers", i3) : hif.e(w8dVar2);
                                        } else {
                                            boolean[] zArr = this.N0;
                                            zArr[0] = false;
                                            str = md6.d0(this.currentAccount, w8dVar2, zArr, z10 ? new boolean[1] : null);
                                            boolean z12 = (zArr[0] || getUserConfig().p() || (x9dVar = w8dVar2.status) == null || (!(x9dVar instanceof fad) && !(x9dVar instanceof z9d) && !(x9dVar instanceof bad)) || !x9dVar.by_me) ? false : true;
                                            ks8 ks8Var = this.r;
                                            z5 = z12;
                                            if (ks8Var != null) {
                                                z5 = z12;
                                                if (!this.j6) {
                                                    int i4 = (zArr[0] && this.B6 == null) ? eve.ki : eve.v8;
                                                    ks8Var.setTag(Integer.valueOf(i4));
                                                    z5 = z12;
                                                    if (!this.t2) {
                                                        this.r.setTextColor(N1(eve.u0(i4, this.D0), Boolean.valueOf(zArr[0])));
                                                        z5 = z12;
                                                    }
                                                }
                                            }
                                            u9d u9dVar3 = w8dVar2.photo;
                                            this.F5 = u9dVar3 == null && u9dVar3.personal;
                                            r = lw3.m(r, this.f.getPaint().getFontMetricsInt(), false, null, 0);
                                            if (z2) {
                                                this.i0.setAnimateFromImageReceiver(((ku1) obj).t1.getAvatarImageView().getImageReceiver());
                                            }
                                            this.f.l(r, false);
                                            sjaVar = this.simpleActionBar;
                                            if (sjaVar != null) {
                                                sjaVar.setTitle(r);
                                            }
                                            this.r.setDrawablePadding(pm.M(9.0f));
                                            this.r.setRightDrawableInside(true);
                                            ks8 ks8Var2 = this.r;
                                            if (z5) {
                                                bu8Var = null;
                                            } else {
                                                if (this.U6 == null) {
                                                    bu8 bu8Var2 = new bu8(md6.M0(2131744298, null));
                                                    this.U6 = bu8Var2;
                                                    bu8Var2.setAlpha((int) (Math.min(1.0f, this.T1 / r2()) * 255.0f));
                                                    this.U6.a(im2.f(this.o2, eve.q1(0.5f, eve.a(0.18f, -0.1f, this.f1)), 603979775));
                                                }
                                                bu8Var = this.U6;
                                            }
                                            ks8Var2.i(bu8Var);
                                            this.r.setRightDrawableOnClick(!z5 ? new gr8(this, (byte) 6) : null);
                                            if (this.H2 == null) {
                                                drawable = this.x;
                                                if (drawable == null) {
                                                    drawable = eve.f4.getConstantState().newDrawable().mutate();
                                                    this.x = drawable;
                                                }
                                            } else {
                                                drawable = null;
                                            }
                                            this.f.setRightDrawableOutside(false);
                                            z6 = w8dVar2.scam;
                                            if (!z6 || w8dVar2.fake) {
                                                ks1 ks1Var = this.f;
                                                int i5 = !z6 ? 1 : 0;
                                                if (this.O == null) {
                                                    tt9 tt9Var = new tt9(i5);
                                                    this.O = tt9Var;
                                                    tt9Var.b(eve.u0(eve.b8, this.D0));
                                                }
                                                ks1Var.j(this.O);
                                                this.n = md6.M0(2131745391, null);
                                            } else {
                                                boolean z13 = w8dVar2.verified;
                                                ks1 ks1Var2 = this.f;
                                                if (z13) {
                                                    ks1Var2.j(G2());
                                                    this.n = md6.M0(2131754734, null);
                                                } else {
                                                    ks1Var2.j(null);
                                                    this.n = null;
                                                }
                                            }
                                            if (!rd7.O2(w8dVar2) || pth.f(xtbVar) == 0) {
                                                getMessagesController().getClass();
                                                J2 = rd7.J2(w8dVar2);
                                                ks1 ks1Var3 = this.f;
                                                if (J2) {
                                                    ks1Var3.i(null);
                                                    this.h = null;
                                                    z7 = false;
                                                    z8 = false;
                                                } else {
                                                    ks1Var3.i(o2(null, true));
                                                    this.h = md6.M0(2131754797, null);
                                                    z7 = true;
                                                    z8 = false;
                                                }
                                            } else {
                                                this.f.i(o2(xtbVar, true));
                                                this.h = md6.M0(2131754797, null);
                                                z8 = true;
                                                z7 = false;
                                            }
                                            if (drawable == null || this.H2 != null || w8dVar2.bot_verification_icon == 0) {
                                                this.f.setLeftDrawableOutside(false);
                                            } else {
                                                this.f.setLeftDrawableOutside(true);
                                                drawable = m2(w8dVar2.bot_verification_icon);
                                            }
                                            this.f.setLeftDrawable(drawable);
                                            if (!z8 || z7) {
                                                this.f.setRightDrawableOutside(true);
                                            }
                                            if (w8dVar2.self) {
                                                getMessagesController().getClass();
                                                if (rd7.J2(w8dVar2)) {
                                                    this.f.setRightDrawableOnClick(new gr8(this, (byte) 7));
                                                }
                                            }
                                            if (!w8dVar2.self) {
                                                getMessagesController().getClass();
                                                if (rd7.J2(w8dVar2)) {
                                                    ks1 ks1Var4 = this.f;
                                                    w8d w8dVar4 = w8dVar2;
                                                    w8dVar2 = w8dVar4;
                                                    ks1Var4.setRightDrawableOnClick(new xh((Object) this, (Object) xtbVar, (Object) w8dVar4, (Object) ks1Var4, (byte) 15));
                                                }
                                            }
                                            if (this.h1 != yhf.h(this.currentAccount).n) {
                                                if (this.E5) {
                                                    x8d x8dVar2 = this.z2;
                                                    if (x8dVar2 == null || (gycVar = x8dVar2.stars_rating) == null || gycVar.stars >= 0) {
                                                        str2 = null;
                                                        str = md6.M0(2131747358, null);
                                                    } else {
                                                        str2 = null;
                                                        str = md6.M0(2131744590, null).toLowerCase(Locale.ROOT);
                                                    }
                                                } else {
                                                    str2 = null;
                                                }
                                                this.O6 = md6.M0(2131750765, str2);
                                            } else {
                                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                                                spannableStringBuilder.append((CharSequence) " d ");
                                                u9d u9dVar4 = w8dVar2.photo;
                                                spannableStringBuilder.append((CharSequence) md6.M0((u9dVar4 != null && u9dVar4.personal && u9dVar4.has_video) ? 2131751610 : 2131751611, null));
                                                spannableStringBuilder.setSpan(new dq3(), str.length() + 1, str.length() + 2, 0);
                                                this.O6 = spannableStringBuilder;
                                            }
                                            this.N6 = str;
                                            A4();
                                            yy1Var = this.v5;
                                            if (yy1Var != null) {
                                                yy1Var.t();
                                            }
                                            this.i0.getImageReceiver().t0(PhotoViewer.T0(fileLocation) && (getLastStoryViewer() == null || getLastStoryViewer().w0.a != this.i0), this.y0 != null);
                                        }
                                    } else if (hif.s(this.z2)) {
                                        this.E5 = true;
                                        qnc y = sc4.y(this.z2.fallback_photo.sizes, 1000, false, null, false);
                                        if (y != null) {
                                            this.G5.a0(vo5.h(y, this.z2.fallback_photo), "50_50", null, 0L, null, yhf.h(this.currentAccount).f(), 0);
                                        }
                                    } else {
                                        x8d x8dVar3 = this.z2;
                                        str = (x8dVar3 == null || (gycVar2 = x8dVar3.stars_rating) == null || gycVar2.stars >= 0) ? md6.M0(2131747358, null) : md6.M0(2131744590, null).toLowerCase(Locale.ROOT);
                                    }
                                    z5 = false;
                                    u9d u9dVar32 = w8dVar2.photo;
                                    this.F5 = u9dVar32 == null && u9dVar32.personal;
                                    r = lw3.m(r, this.f.getPaint().getFontMetricsInt(), false, null, 0);
                                    if (z2) {
                                    }
                                    this.f.l(r, false);
                                    sjaVar = this.simpleActionBar;
                                    if (sjaVar != null) {
                                    }
                                    this.r.setDrawablePadding(pm.M(9.0f));
                                    this.r.setRightDrawableInside(true);
                                    ks8 ks8Var22 = this.r;
                                    if (z5) {
                                    }
                                    ks8Var22.i(bu8Var);
                                    this.r.setRightDrawableOnClick(!z5 ? new gr8(this, (byte) 6) : null);
                                    if (this.H2 == null) {
                                    }
                                    this.f.setRightDrawableOutside(false);
                                    z6 = w8dVar2.scam;
                                    if (z6) {
                                    }
                                    ks1 ks1Var5 = this.f;
                                    int i52 = !z6 ? 1 : 0;
                                    if (this.O == null) {
                                    }
                                    ks1Var5.j(this.O);
                                    this.n = md6.M0(2131745391, null);
                                    if (rd7.O2(w8dVar2)) {
                                    }
                                    getMessagesController().getClass();
                                    J2 = rd7.J2(w8dVar2);
                                    ks1 ks1Var32 = this.f;
                                    if (J2) {
                                    }
                                    if (drawable == null) {
                                    }
                                    this.f.setLeftDrawableOutside(false);
                                    this.f.setLeftDrawable(drawable);
                                    if (!z8) {
                                    }
                                    this.f.setRightDrawableOutside(true);
                                    if (w8dVar2.self) {
                                    }
                                    if (!w8dVar2.self) {
                                    }
                                    if (this.h1 != yhf.h(this.currentAccount).n) {
                                    }
                                    this.N6 = str;
                                    A4();
                                    yy1Var = this.v5;
                                    if (yy1Var != null) {
                                    }
                                    this.i0.getImageReceiver().t0(PhotoViewer.T0(fileLocation) && (getLastStoryViewer() == null || getLastStoryViewer().w0.a != this.i0), this.y0 != null);
                                }
                            }
                            w8dVar = b2;
                            vo5Var2 = m4;
                            vo5Var3 = m5;
                            int i22 = this.S2;
                            if (vo5Var3 == null) {
                                w4(false, false);
                                k3(true);
                                if (vo5Var2 != null) {
                                }
                                w8dVar2 = w8dVar;
                                CharSequence r2 = hif.r(w8dVar2);
                                if (w8dVar2.id != getUserConfig().e()) {
                                }
                                z5 = false;
                                u9d u9dVar322 = w8dVar2.photo;
                                this.F5 = u9dVar322 == null && u9dVar322.personal;
                                r2 = lw3.m(r2, this.f.getPaint().getFontMetricsInt(), false, null, 0);
                                if (z2) {
                                }
                                this.f.l(r2, false);
                                sjaVar = this.simpleActionBar;
                                if (sjaVar != null) {
                                }
                                this.r.setDrawablePadding(pm.M(9.0f));
                                this.r.setRightDrawableInside(true);
                                ks8 ks8Var222 = this.r;
                                if (z5) {
                                }
                                ks8Var222.i(bu8Var);
                                this.r.setRightDrawableOnClick(!z5 ? new gr8(this, (byte) 6) : null);
                                if (this.H2 == null) {
                                }
                                this.f.setRightDrawableOutside(false);
                                z6 = w8dVar2.scam;
                                if (z6) {
                                }
                                ks1 ks1Var52 = this.f;
                                int i522 = !z6 ? 1 : 0;
                                if (this.O == null) {
                                }
                                ks1Var52.j(this.O);
                                this.n = md6.M0(2131745391, null);
                                if (rd7.O2(w8dVar2)) {
                                }
                                getMessagesController().getClass();
                                J2 = rd7.J2(w8dVar2);
                                ks1 ks1Var322 = this.f;
                                if (J2) {
                                }
                                if (drawable == null) {
                                }
                                this.f.setLeftDrawableOutside(false);
                                this.f.setLeftDrawable(drawable);
                                if (!z8) {
                                }
                                this.f.setRightDrawableOutside(true);
                                if (w8dVar2.self) {
                                }
                                if (!w8dVar2.self) {
                                }
                                if (this.h1 != yhf.h(this.currentAccount).n) {
                                }
                                this.N6 = str;
                                A4();
                                yy1Var = this.v5;
                                if (yy1Var != null) {
                                }
                                this.i0.getImageReceiver().t0(PhotoViewer.T0(fileLocation) && (getLastStoryViewer() == null || getLastStoryViewer().w0.a != this.i0), this.y0 != null);
                            } else {
                                w4(false, false);
                                k3(true);
                                if (vo5Var2 != null) {
                                }
                                w8dVar2 = w8dVar;
                                CharSequence r22 = hif.r(w8dVar2);
                                if (w8dVar2.id != getUserConfig().e()) {
                                }
                                z5 = false;
                                u9d u9dVar3222 = w8dVar2.photo;
                                this.F5 = u9dVar3222 == null && u9dVar3222.personal;
                                r22 = lw3.m(r22, this.f.getPaint().getFontMetricsInt(), false, null, 0);
                                if (z2) {
                                }
                                this.f.l(r22, false);
                                sjaVar = this.simpleActionBar;
                                if (sjaVar != null) {
                                }
                                this.r.setDrawablePadding(pm.M(9.0f));
                                this.r.setRightDrawableInside(true);
                                ks8 ks8Var2222 = this.r;
                                if (z5) {
                                }
                                ks8Var2222.i(bu8Var);
                                this.r.setRightDrawableOnClick(!z5 ? new gr8(this, (byte) 6) : null);
                                if (this.H2 == null) {
                                }
                                this.f.setRightDrawableOutside(false);
                                z6 = w8dVar2.scam;
                                if (z6) {
                                }
                                ks1 ks1Var522 = this.f;
                                int i5222 = !z6 ? 1 : 0;
                                if (this.O == null) {
                                }
                                ks1Var522.j(this.O);
                                this.n = md6.M0(2131745391, null);
                                if (rd7.O2(w8dVar2)) {
                                }
                                getMessagesController().getClass();
                                J2 = rd7.J2(w8dVar2);
                                ks1 ks1Var3222 = this.f;
                                if (J2) {
                                }
                                if (drawable == null) {
                                }
                                this.f.setLeftDrawableOutside(false);
                                this.f.setLeftDrawable(drawable);
                                if (!z8) {
                                }
                                this.f.setRightDrawableOutside(true);
                                if (w8dVar2.self) {
                                }
                                if (!w8dVar2.self) {
                                }
                                if (this.h1 != yhf.h(this.currentAccount).n) {
                                }
                                this.N6 = str;
                                A4();
                                yy1Var = this.v5;
                                if (yy1Var != null) {
                                }
                                this.i0.getImageReceiver().t0(PhotoViewer.T0(fileLocation) && (getLastStoryViewer() == null || getLastStoryViewer().w0.a != this.i0), this.y0 != null);
                            }
                        }
                    } else {
                        hbdVar = null;
                    }
                    pkfVar = null;
                    vo5 C22 = this.r0.C(m5, m4);
                    if (this.M2 == null) {
                    }
                    if (this.N2 == null) {
                    }
                    w8dVar = b2;
                    vo5Var2 = m4;
                    vo5Var3 = m5;
                    int i222 = this.S2;
                    if (vo5Var3 == null) {
                    }
                } else if (this.i1 != 0) {
                    jlb O0 = getMessagesController().O0(Long.valueOf(this.i1));
                    if (O0 != null) {
                        this.I2 = O0;
                    } else {
                        O0 = this.I2;
                    }
                    s24 s24Var = this.b2;
                    if (s24Var != null) {
                        s24Var.j();
                    }
                    hd7 hd7Var2 = this.B6;
                    hd7 a2 = hd7.a(O0.emoji_status);
                    this.B6 = a2;
                    if (a2 == null) {
                        int I = lc2.I(O0);
                        vz0 vz0Var2 = rd7.w1(this.currentAccount).L3;
                        a2 = vz0Var2 == null ? null : vz0Var2.g(I);
                        this.B6 = a2;
                    }
                    if (hd7Var2 != a2) {
                        J4();
                    }
                    du8 du8Var2 = this.g1;
                    if (du8Var2 != null) {
                        du8Var2.b(lc2.J(O0), O0.emoji_status instanceof ztb);
                    }
                    xtb xtbVar2 = O0.emoji_status;
                    P3(xtbVar2 instanceof ztb ? (ztb) xtbVar2 : null);
                    xvb g = this.t1 ? getMessagesController().m4.g(this.i1, this.j1) : null;
                    if (lc2.T(O0)) {
                        if (!this.t1) {
                            nlb nlbVar = this.y2;
                            if (nlbVar != null) {
                                jlb jlbVar2 = this.I2;
                                if (!jlbVar2.megagroup) {
                                    if (nlbVar.participants_count != 0) {
                                        if (!lc2.N(jlbVar2)) {
                                        }
                                    }
                                }
                            }
                            G = this.I2.megagroup ? md6.M0(2131748415, null).toLowerCase() : lc2.t0(O0) ? md6.M0(2131752247, null).toLowerCase() : md6.M0(2131752258, null).toLowerCase();
                        }
                        if (this.t1) {
                            int i6 = g != null ? g.totalMessagesCount - 1 : 0;
                            if (i6 > 0) {
                                md6.G(i6, "messages", Integer.valueOf(i6));
                            } else {
                                md6.a0("TopicProfileStatus", null, 2131743363, O0.title);
                            }
                            SpannableString spannableString = new SpannableString(">");
                            spannableString.setSpan(new jm2(R.drawable.arrow_newchat, 0), 0, 1, 33);
                            G = new SpannableStringBuilder(O0.title).append(' ').append((CharSequence) spannableString);
                            z3 = true;
                            if (z2) {
                                ku1 ku1Var2 = (ku1) obj;
                                boolean z14 = ku1Var2.t1.getSubtitleTextView() instanceof nka;
                                yq1 yq1Var = ku1Var2.t1;
                                if (z14) {
                                    ((nka) yq1Var.getSubtitleTextView()).getText();
                                } else if (yq1Var.getSubtitleTextView() instanceof xo) {
                                    ((xo) ku1Var2.t1.getSubtitleTextView()).getText();
                                }
                                this.i0.setAnimateFromImageReceiver(ku1Var2.t1.getAvatarImageView().getImageReceiver());
                            }
                            if (!this.t1) {
                                charSequence = g != null ? g.title : "";
                            } else if (lc2.p0(O0)) {
                                charSequence = md6.M0(2131752143, null);
                            } else {
                                charSequence = O0.title;
                                if (charSequence == null) {
                                    charSequence = null;
                                }
                            }
                            if (charSequence == null) {
                                try {
                                    charSequence = lw3.m(charSequence, this.f.getPaint().getFontMetricsInt(), false, null, 0);
                                } catch (Exception unused) {
                                }
                                l = this.f.l(charSequence, false);
                                sja sjaVar2 = this.simpleActionBar;
                                if (sjaVar2 != null) {
                                    sjaVar2.setTitle(charSequence);
                                }
                            } else {
                                l = false;
                            }
                            this.f.setLeftDrawableOutside(false);
                            this.f.setLeftDrawable((Drawable) null);
                            this.f.setRightDrawableOutside(false);
                            this.f.setRightDrawableOnClick(null);
                            this.n = null;
                            z4 = O0.scam;
                            if (!z4 || O0.fake) {
                                ks1 ks1Var6 = this.f;
                                int i7 = !z4 ? 1 : 0;
                                if (this.O == null) {
                                    tt9 tt9Var2 = new tt9(i7);
                                    this.O = tt9Var2;
                                    tt9Var2.b(eve.u0(eve.b8, this.D0));
                                }
                                ks1Var6.j(this.O);
                                this.h = md6.M0(2131745391, null);
                            } else {
                                boolean z15 = O0.verified;
                                ks1 ks1Var7 = this.f;
                                if (z15) {
                                    ks1Var7.j(G2());
                                    this.h = md6.M0(2131754734, null);
                                } else {
                                    ks1Var7.j(null);
                                    this.h = null;
                                }
                            }
                            f = pth.f(O0.emoji_status);
                            ks1 ks1Var8 = this.f;
                            if (f == 0) {
                                ks1Var8.i(o2(O0.emoji_status, false));
                                this.f.setRightDrawableOutside(true);
                                this.h = null;
                                if (lc2.w(1, O0)) {
                                    this.f.setRightDrawableOnClick(new gr8(this, (byte) 8));
                                    if (this.V) {
                                        this.V = true;
                                        getMediaDataController().b1();
                                    }
                                } else {
                                    xtb xtbVar3 = O0.emoji_status;
                                    if (xtbVar3 instanceof ztb) {
                                        this.f.setRightDrawableOnClick(new qr8(this, ((ztb) xtbVar3).slug, r9 ? (byte) 1 : (byte) 0));
                                    }
                                }
                            } else {
                                ks1Var8.i(null);
                            }
                            j = O0.bot_verification_icon;
                            ks1 ks1Var9 = this.f;
                            if (j == 0) {
                                ks1Var9.setLeftDrawableOutside(true);
                                this.f.setLeftDrawable(m2(O0.bot_verification_icon));
                            } else {
                                ks1Var9.setLeftDrawable((Drawable) null);
                            }
                            if (lc2.d0(this.currentAccount, this.l1)) {
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                spannableStringBuilder2.append((CharSequence) "* ");
                                spannableStringBuilder2.setSpan(new jm2(R.drawable.mini_ephemeral_hidden_16, 0), 0, 1, 33);
                                spannableStringBuilder2.append((CharSequence) md6.M0(2131751849, null));
                                spannableStringBuilder2.append((CharSequence) " * ");
                                int length = spannableStringBuilder2.length();
                                spannableStringBuilder2.setSpan(new dq3(), length - 2, length - 1, 33);
                                spannableStringBuilder2.append(G);
                                G = spannableStringBuilder2;
                            }
                            this.N6 = G;
                            this.O6 = null;
                            A4();
                            if (this.t1) {
                                ks8 ks8Var3 = this.r;
                                if (z3) {
                                    ks8Var3.setOnClickListener(new gr8(this, (byte) 9));
                                } else {
                                    ks8Var3.setOnClickListener(null);
                                    this.r.setClickable(false);
                                }
                            }
                            if (l) {
                                k3(true);
                            }
                            cob cobVar = O0.photo;
                            TLRPC.FileLocation fileLocation2 = (cobVar != null || this.t1) ? null : cobVar.photo_big;
                            if (!this.t1) {
                                dp4.p(this.i0, g, true, true, this.D0);
                                m2 = null;
                                C = null;
                                m = null;
                            } else if (lc2.p0(this.I2)) {
                                jlb y1 = getMessagesController().y1(this.I2.id);
                                this.t0.o(y1);
                                m = vo5.m(this.currentAccount, 0, y1);
                                m2 = vo5.m(this.currentAccount, 1, y1);
                                C = this.r0.C(m2, m);
                            } else {
                                this.t0.o(O0);
                                m = vo5.m(this.currentAccount, 0, O0);
                                m2 = vo5.m(this.currentAccount, 1, O0);
                                ja5 ja5Var = this.r0;
                                C = ja5Var != null ? ja5Var.C(m2, m) : null;
                            }
                            boolean H = this.r0.H(null, m, m2, z);
                            if ((m != null || H) && this.t2 && (m3 = this.c.m(0)) != null) {
                                this.a.C0(0, m3.getTop() - r2(), q33.h);
                            }
                            String str3 = (C == null && C.p == 2) ? "g" : null;
                            if (this.N2 == null || this.t1) {
                                jlbVar = O0;
                            } else {
                                jlb jlbVar3 = O0;
                                this.i0.k(C, str3, m2, "50_50", this.t0, jlbVar3);
                                jlbVar = jlbVar3;
                            }
                            if (m != null && ((vo5Var = this.F0) == null || m.s != vo5Var.s)) {
                                this.F0 = m;
                                getFileLoader().Y(m, jlbVar, null, 0, 1);
                            }
                            this.i0.getImageReceiver().t0(PhotoViewer.T0(fileLocation2) && (getLastStoryViewer() == null || getLastStoryViewer().w0.a != this.i0), this.y0 != null);
                        } else if (!this.I2.megagroup) {
                            md6.S(new int[1], this.y2.participants_count);
                            boolean z16 = this.I2.megagroup;
                            nlb nlbVar2 = this.y2;
                            if (z16) {
                                md6.G(nlbVar2.participants_count, "Members", new Object[0]);
                                G = md6.H(',', "Members", this.y2.participants_count);
                            } else {
                                md6.G(nlbVar2.participants_count, "Subscribers", new Object[0]);
                                G = md6.H(',', "Subscribers", this.y2.participants_count);
                            }
                        } else if (this.F2 <= 1 || (i = this.y2.participants_count) == 0) {
                            int i8 = this.y2.participants_count;
                            if (i8 == 0) {
                                G = O0.has_geo ? md6.M0(2131748248, null).toLowerCase() : lc2.t0(O0) ? md6.M0(2131748244, null).toLowerCase() : md6.M0(2131748247, null).toLowerCase();
                            } else {
                                md6.G(i8, "Members", new Object[0]);
                                G = md6.H(',', "Members", this.y2.participants_count);
                            }
                        } else {
                            md6.G(i, "Members", new Object[0]);
                            md6.G(Math.min(this.F2, this.y2.participants_count), "OnlineCount", new Object[0]);
                            G = tm6.p(md6.H(',', "Members", this.y2.participants_count), ", ", md6.H(',', "OnlineCount", Math.min(this.F2, this.y2.participants_count)));
                        }
                    } else if (lc2.k0(O0)) {
                        G = md6.M0(2131742076, null);
                    } else if (lc2.l0(O0)) {
                        G = md6.M0(2131742082, null);
                    } else {
                        int i9 = O0.participants_count;
                        nlb nlbVar3 = this.y2;
                        if (nlbVar3 != null && (xnbVar = nlbVar3.participants) != null) {
                            i9 = xnbVar.participants.size();
                        }
                        G = (i9 == 0 || this.F2 <= 1) ? md6.G(i9, "Members", new Object[0]) : tm6.p(md6.G(i9, "Members", new Object[0]), ", ", md6.G(this.F2, "OnlineCount", new Object[0]));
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
                    z4 = O0.scam;
                    if (z4) {
                    }
                    ks1 ks1Var62 = this.f;
                    int i72 = !z4 ? 1 : 0;
                    if (this.O == null) {
                    }
                    ks1Var62.j(this.O);
                    this.h = md6.M0(2131745391, null);
                    f = pth.f(O0.emoji_status);
                    ks1 ks1Var82 = this.f;
                    if (f == 0) {
                    }
                    j = O0.bot_verification_icon;
                    ks1 ks1Var92 = this.f;
                    if (j == 0) {
                    }
                    if (lc2.d0(this.currentAccount, this.l1)) {
                    }
                    this.N6 = G;
                    this.O6 = null;
                    A4();
                    if (this.t1) {
                    }
                    if (l) {
                    }
                    cob cobVar2 = O0.photo;
                    if (cobVar2 != null) {
                    }
                    if (!this.t1) {
                    }
                    boolean H2 = this.r0.H(null, m, m2, z);
                    if (m != null) {
                    }
                    this.a.C0(0, m3.getTop() - r2(), q33.h);
                    if (C == null) {
                    }
                    if (this.N2 == null) {
                    }
                    jlbVar = O0;
                    if (m != null) {
                        this.F0 = m;
                        getFileLoader().Y(m, jlbVar, null, 0, 1);
                    }
                    this.i0.getImageReceiver().t0(PhotoViewer.T0(fileLocation2) && (getLastStoryViewer() == null || getLastStoryViewer().w0.a != this.i0), this.y0 != null);
                }
                k3(true);
            }
        }
        z2 = false;
        this.E5 = false;
        this.F5 = false;
        str = "";
        if (this.h1 == 0) {
        }
        k3(true);
    }

    public final int C2() {
        if (this.t1) {
            return 0;
        }
        if (this.i1 == 0 || !lc2.c0(getMessagesController().O0(Long.valueOf(this.i1)))) {
            return pm.M(50.0f);
        }
        return pm.M(j3() ? 24.0f : 38.0f);
    }

    public final void C3(String str, p1 p1Var) {
        if (str.startsWith("@")) {
            getMessagesController().M3(str.substring(1), this, 0, p1Var);
            return;
        }
        if (str.startsWith("#") || str.startsWith("$")) {
            dk3 dk3Var = new dk3(null);
            dk3Var.s2 = str;
            presentFragment(dk3Var);
        } else {
            if (!str.startsWith("/") || this.parentLayout.getFragmentStack().size() <= 1) {
                return;
            }
            org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2);
            if (eVar instanceof ku1) {
                finishFragment();
                ((ku1) eVar).e0.S1(null, str, false, false);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x020e, code lost:
    
        if ((r4 instanceof org.telegram.tgnet.TLRPC.TL_fileLocationToBeDeprecated) == false) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0bb7, code lost:
    
        if ((r2() + (r2 + r1)) >= r19.a.getMeasuredHeight()) goto L682;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x017f, code lost:
    
        if (r10.b.isEmpty() == false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x019f, code lost:
    
        r9 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x019d, code lost:
    
        if (r10.b.isEmpty() == false) goto L68;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0b7c  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0b88  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0ba1  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0bab  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0bc4  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0bcd  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0bd5  */
    /* JADX WARN: Removed duplicated region for block: B:186:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0b9b  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x05a8  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x05b0  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x05b9  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x0700  */
    /* JADX WARN: Removed duplicated region for block: B:443:0x0743  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:566:0x0982  */
    /* JADX WARN: Removed duplicated region for block: B:614:0x0b6d  */
    /* JADX WARN: Removed duplicated region for block: B:642:0x0aae  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C4() {
        boolean z;
        int i;
        int i2;
        nlb nlbVar;
        xnb xnbVar;
        mlb mlbVar;
        nlb nlbVar2;
        nlb nlbVar3;
        xnb xnbVar2;
        ArrayList<qnb> arrayList;
        nlb nlbVar4;
        int i3;
        int i4;
        cs8 cs8Var;
        ar8 ar8Var;
        qw8 qw8Var;
        int i5;
        int i6;
        x8d x8dVar;
        int i7;
        x8d x8dVar2;
        zxc zxcVar;
        mu8 mu8Var;
        x8d x8dVar3;
        nlb nlbVar5;
        x8d x8dVar4;
        nlb nlbVar6;
        x8d x8dVar5;
        igb igbVar;
        x8d x8dVar6;
        x8d x8dVar7;
        y4(false);
        int i8 = this.R2;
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
        this.p4 = -1;
        this.q4 = -1;
        this.r4 = -1;
        this.s4 = -1;
        this.t4 = -1;
        this.y4 = -1;
        this.botPermissionBiometry = -1;
        this.botPermissionEmojiStatus = -1;
        this.botPermissionLocation = -1;
        this.A4 = -1;
        this.u4 = -1;
        this.v4 = -1;
        this.w4 = -1;
        this.x4 = -1;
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
        this.B4 = -1;
        this.C4 = -1;
        this.Q3 = -1;
        this.c4 = -1;
        this.R3 = -1;
        this.T3 = -1;
        this.S3 = -1;
        this.V3 = -1;
        this.W3 = -1;
        this.X3 = -1;
        this.D4 = -1;
        this.G3 = -1;
        this.e4 = -1;
        this.f4 = -1;
        this.g4 = -1;
        this.h4 = -1;
        this.E4 = -1;
        this.F4 = -1;
        this.G4 = -1;
        this.H4 = -1;
        this.I4 = -1;
        this.J4 = -1;
        this.K4 = -1;
        this.R4 = -1;
        this.S4 = -1;
        this.P4 = -1;
        this.V4 = -1;
        this.U3 = -1;
        this.L4 = -1;
        this.M4 = -1;
        this.N4 = -1;
        this.O4 = -1;
        this.Q4 = -1;
        this.T4 = false;
        boolean z2 = 1;
        int i9 = 1;
        z2 = 1;
        this.U4 = (this.h1 == 0 || (x8dVar7 = this.z2) == null || x8dVar7.wallet_card == null || (this.u0 != null && !this.v1)) ? false : true;
        this.W4 = -1;
        this.X4 = -1;
        this.Y4 = -1;
        ArrayList arrayList2 = this.c5;
        arrayList2.clear();
        ArrayList arrayList3 = this.d5;
        arrayList3.clear();
        sga sgaVar = this.U;
        if (sgaVar != null) {
            int[] iArr = sgaVar.c;
            int i10 = 0;
            while (true) {
                if (i10 >= iArr.length) {
                    z = false;
                    break;
                } else {
                    if (iArr[i10] > 0) {
                        z = true;
                        break;
                    }
                    i10++;
                }
            }
            if (!z) {
                z = this.U.f;
            }
            if (!z) {
                this.U.getClass();
            }
            if (!z && (x8dVar6 = this.z2) != null) {
                z = x8dVar6.stories_pinned_available;
            }
            if (!z && (x8dVar5 = this.z2) != null && (igbVar = x8dVar5.bot_info) != null) {
                z = igbVar.has_preview_medias;
            }
            if (!z && (((x8dVar4 = this.z2) != null && x8dVar4.stargifts_count > 0) || ((nlbVar6 = this.y2) != null && nlbVar6.stargifts_count > 0))) {
                z = true;
            }
            if (!z && (nlbVar5 = this.y2) != null) {
                z = nlbVar5.stories_pinned_available;
            }
            if (!z) {
                long j = this.i1;
                if (j != 0) {
                    sc7 N0 = rd7.w1(this.currentAccount).N0(-j);
                    if (N0 != null) {
                    }
                }
                if (this.v2) {
                    long j2 = this.h1;
                    if (j2 != 0) {
                        sc7 N02 = rd7.w1(this.currentAccount).N0(j2);
                        if (N02 != null) {
                        }
                    }
                }
            }
            if (this.h1 == 0) {
                w8d b2 = getMessagesController().b2(Long.valueOf(this.h1));
                x8d x8dVar8 = this.z2;
                if (x8dVar8 != null && x8dVar8.saved_music != null && (this.u0 == null || this.v1)) {
                    this.T4 = true;
                }
                if (this.E3 < 0 && this.F3 < 0) {
                    if (this.T4 || this.U4 || this.B6 != null || this.d0 == null) {
                        int i11 = this.R2;
                        this.R2 = i11 + 1;
                        this.F3 = i11;
                    } else {
                        int i12 = this.R2;
                        this.R2 = i12 + 1;
                        this.E3 = i12;
                    }
                }
                if (!hif.D(b2) || this.v1) {
                    String p = hif.p(b2);
                    x8d x8dVar9 = this.z2;
                    Object[] objArr = ((x8dVar9 == null || TextUtils.isEmpty(x8dVar9.about)) && (b2 == null || TextUtils.isEmpty(p))) ? false : true;
                    Object[] objArr2 = (b2 == null || (TextUtils.isEmpty(b2.phone) && TextUtils.isEmpty(this.r5))) ? false : true;
                    if (!this.v2 && (x8dVar3 = this.z2) != null && x8dVar3.unofficial_security_risk) {
                        int i13 = this.R2;
                        this.u4 = i13;
                        this.R2 = i13 + 2;
                        this.v4 = i13 + 1;
                    }
                    x8d x8dVar10 = this.z2;
                    if (x8dVar10 == null || (x8dVar10.flags2 & 64) == 0 || ((mu8Var = this.A2) != null && mu8Var.c && mu8Var.d.isEmpty())) {
                        i = 0;
                        i2 = i8;
                    } else {
                        i = 0;
                        i2 = i8;
                        jlb O0 = getMessagesController().O0(Long.valueOf(this.z2.personal_channel_id));
                        if (O0 != null && (lc2.t0(O0) || !lc2.r0(O0))) {
                            int i14 = this.R2;
                            this.U2 = i14;
                            this.R2 = i14 + 2;
                            this.V2 = i14 + 1;
                        }
                    }
                    if (!this.v2 && (objArr2 != false || objArr == false)) {
                        int i15 = this.R2;
                        this.R2 = i15 + 1;
                        this.K3 = i15;
                    }
                    x8d x8dVar11 = this.z2;
                    if (x8dVar11 != null && !TextUtils.isEmpty(x8dVar11.about)) {
                        int i16 = this.R2;
                        this.R2 = i16 + 1;
                        this.N3 = i16;
                    }
                    if (b2 != null && p != null) {
                        int i17 = this.R2;
                        this.R2 = i17 + 1;
                        this.P3 = i17;
                    }
                    x8d x8dVar12 = this.z2;
                    if (x8dVar12 != null) {
                        if (x8dVar12.birthday != null) {
                            int i18 = this.R2;
                            this.R2 = i18 + 1;
                            this.Y2 = i18;
                        }
                        if (x8dVar12.business_work_hours != null) {
                            int i19 = this.R2;
                            this.R2 = i19 + 1;
                            this.S3 = i19;
                        }
                        if (x8dVar12.business_location != null) {
                            int i20 = this.R2;
                            this.R2 = i20 + 1;
                            this.T3 = i20;
                        }
                        if (x8dVar12.note != null) {
                            int i21 = this.R2;
                            this.R2 = i21 + 1;
                            this.L3 = i21;
                        }
                    }
                    if (this.d0 == null && this.h1 != getUserConfig().e()) {
                        int i22 = this.R2;
                        this.R2 = i22 + 1;
                        this.R3 = i22;
                    }
                    if (this.v2 && b2 != null && b2.bot_has_main_app) {
                        int i23 = this.R2;
                        this.R2 = i23 + 1;
                        this.o4 = i23;
                    }
                    dgd dgdVar = J2() ? (dgd) getMessagesController().E0().h : null;
                    if (dgdVar != null && dgdVar.keys.isEmpty()) {
                        int i24 = this.R2;
                        this.R2 = i24 + 1;
                        this.p4 = i24;
                    }
                    int i25 = this.R2;
                    this.R2 = i25 + 1;
                    this.V3 = i25;
                    if (dgdVar != null && !dgdVar.keys.isEmpty()) {
                        int i26 = this.R2;
                        this.q4 = i26;
                        int size = dgdVar.keys.size() + i26;
                        this.r4 = size;
                        this.s4 = size;
                        this.R2 = size + 2;
                        this.t4 = size + 1;
                    }
                    if (b2 != null && b2.linked_community_id != 0) {
                        int i27 = this.R2;
                        this.w4 = i27;
                        this.R2 = i27 + 2;
                        this.x4 = i27 + 1;
                    }
                    if (this.v2 && (x8dVar2 = this.z2) != null && (zxcVar = x8dVar2.starref_program) != null && (zxcVar.flags & 2) == 0 && getMessagesController().r4.U2.f()) {
                        int i28 = this.R2;
                        this.W3 = i28;
                        this.R2 = i28 + 2;
                        this.X3 = i28 + 1;
                    }
                    if (this.v2) {
                        if (this.w2 == null && getContext() != null) {
                            this.w2 = ds0.d(getContext(), this.currentAccount, this.h1);
                        }
                        if (this.x2 == null && getContext() != null) {
                            this.x2 = fq0.b(getContext(), this.currentAccount, this.h1);
                        }
                        ds0 ds0Var = this.w2;
                        int i29 = (ds0Var == null || !ds0Var.d) ? i : 1;
                        fq0 fq0Var = this.x2;
                        int i30 = (fq0Var == null || !fq0Var.f) ? i : 1;
                        x8d x8dVar13 = this.z2;
                        if (x8dVar13 == null || !x8dVar13.bot_can_manage_emoji_status) {
                            if (!tai.d((Activity) getContext(), this.currentAccount, this.h1)) {
                                i7 = i;
                                if (i7 == 0 || i29 != 0 || i30 != 0) {
                                    int i31 = this.R2;
                                    int i32 = i31 + 1;
                                    this.R2 = i32;
                                    this.y4 = i31;
                                    if (i7 != 0) {
                                        int i33 = i31 + 2;
                                        this.R2 = i33;
                                        this.botPermissionEmojiStatus = i32;
                                        i32 = i33;
                                    }
                                    if (i29 != 0) {
                                        int i34 = i32 + 1;
                                        this.R2 = i34;
                                        this.botPermissionLocation = i32;
                                        i32 = i34;
                                    }
                                    if (i30 != 0) {
                                        int i35 = i32 + 1;
                                        this.R2 = i35;
                                        this.botPermissionBiometry = i32;
                                        i32 = i35;
                                    }
                                    this.R2 = i32 + 1;
                                    this.A4 = i32;
                                }
                            }
                        }
                        i7 = 1;
                        if (i7 == 0) {
                        }
                        int i312 = this.R2;
                        int i322 = i312 + 1;
                        this.R2 = i322;
                        this.y4 = i312;
                        if (i7 != 0) {
                        }
                        if (i29 != 0) {
                        }
                        if (i30 != 0) {
                        }
                        this.R2 = i322 + 1;
                        this.A4 = i322;
                    }
                    eub eubVar = this.H2;
                    if (eubVar instanceof fub) {
                        int i36 = this.R2;
                        this.B4 = i36;
                        this.C4 = i36 + 1;
                        this.R2 = i36 + 3;
                        this.D4 = i36 + 2;
                    }
                    if (b2 != null && !this.v2 && eubVar == null && b2.id != getUserConfig().e() && this.n1) {
                        int i37 = this.R2;
                        this.W4 = i37;
                        this.R2 = i37 + 2;
                        this.Y4 = i37 + 1;
                    }
                    if (this.v2 && b2 != null && b2.bot && b2.bot_can_edit) {
                        int i38 = this.R2;
                        this.e4 = i38;
                        this.R2 = i38 + 2;
                        this.f4 = i38 + 1;
                    }
                    if (b2 != null && b2.bot) {
                        x8d x8dVar14 = this.z2;
                        if (x8dVar14 != null && x8dVar14.can_view_revenue && nu0.g(this.currentAccount).i(this.h1) > 0) {
                            int i39 = this.R2;
                            this.R2 = i39 + 1;
                            this.N4 = i39;
                        }
                        if (nu0.g(this.currentAccount).c(this.h1).amount > 0 || !nu0.g(this.currentAccount).k(this.h1).a[i].isEmpty()) {
                            int i40 = this.R2;
                            this.R2 = i40 + 1;
                            this.M4 = i40;
                        }
                    }
                    if (b2 != null && this.v2 && !b2.bot_nochats) {
                        int i41 = this.R2;
                        this.g4 = i41;
                        this.R2 = i41 + 2;
                        this.h4 = i41 + 1;
                    } else if (this.M4 >= 0) {
                        i6 = 1;
                        if (!this.v1 && this.q5 && b2 != null && !b2.contact && !b2.bot && !hif.C(b2.id)) {
                            int i42 = this.R2;
                            this.R2 = i42 + 1;
                            this.d4 = i42;
                            i6 = 1;
                        }
                        if (!this.v1 && this.n5 != 0 && this.o5 < 0 && lc2.y(13, getMessagesController().O0(Long.valueOf(-this.o5)))) {
                            int i43 = this.R2;
                            this.R2 = i43 + 1;
                            this.a4 = i43;
                            i6 = 1;
                        }
                        if (!this.v1 || this.n5 == 0 || wu2.r(this.currentAccount).x(this.h1)) {
                            i9 = i6;
                        } else {
                            int i44 = this.R2;
                            this.R2 = i44 + 1;
                            this.b4 = i44;
                        }
                        if (i9 != 0) {
                            int i45 = this.R2;
                            this.R2 = i45 + 1;
                            this.c4 = i45;
                        }
                        if (!z || ((b2 != null && b2.bot && b2.bot_can_edit && b2.bot_has_main_app) || (!((x8dVar = this.z2) == null || x8dVar.common_chats_count == 0) || this.v1))) {
                            int i46 = this.R2;
                            this.R2 = i46 + 1;
                            this.V4 = i46;
                        } else if (this.Y4 == -1 && this.r1) {
                            int i47 = this.R2;
                            this.Y3 = i47;
                            this.R2 = i47 + 2;
                            this.Y4 = i47 + 1;
                        }
                    }
                    i6 = i;
                    if (!this.v1) {
                        int i422 = this.R2;
                        this.R2 = i422 + 1;
                        this.d4 = i422;
                        i6 = 1;
                    }
                    if (!this.v1) {
                        int i432 = this.R2;
                        this.R2 = i432 + 1;
                        this.a4 = i432;
                        i6 = 1;
                    }
                    if (this.v1) {
                    }
                    i9 = i6;
                    if (i9 != 0) {
                    }
                    if (z) {
                    }
                    int i462 = this.R2;
                    this.R2 = i462 + 1;
                    this.V4 = i462;
                } else {
                    if (this.N2 == null) {
                        u9d u9dVar = b2.photo;
                        if (u9dVar != null) {
                            TLRPC.FileLocation fileLocation = u9dVar.photo_big;
                            if (!(fileLocation instanceof TLRPC.TL_fileLocation_layer97)) {
                            }
                        }
                        ja5 ja5Var = this.r0;
                        if (ja5Var == null || ja5Var.getRealCount() == 0) {
                            int i48 = this.R2;
                            this.S2 = i48;
                            this.R2 = i48 + 2;
                            this.T2 = i48 + 1;
                        }
                    }
                    int i49 = this.R2;
                    this.W2 = i49;
                    this.X2 = i49 + 1;
                    this.Z2 = i49 + 2;
                    this.a3 = i49 + 3;
                    this.R2 = i49 + 5;
                    this.h3 = i49 + 4;
                    Set set = getMessagesController().A3;
                    if (set.contains("PREMIUM_GRACE")) {
                        int i50 = this.R2;
                        this.c3 = i50;
                        this.R2 = i50 + 2;
                        this.d3 = i50 + 1;
                    } else if (set.contains("VALIDATE_PHONE_NUMBER")) {
                        int i51 = this.R2;
                        this.e3 = i51;
                        this.R2 = i51 + 2;
                        this.b3 = i51 + 1;
                    } else if (set.contains("VALIDATE_PASSWORD")) {
                        int i52 = this.R2;
                        this.g3 = i52;
                        this.R2 = i52 + 2;
                        this.f3 = i52 + 1;
                    }
                    int i53 = this.R2;
                    this.i3 = i53;
                    this.n3 = i53 + 1;
                    this.l3 = i53 + 2;
                    this.j3 = i53 + 3;
                    this.m3 = i53 + 4;
                    this.R2 = i53 + 6;
                    this.p3 = i53 + 5;
                    if (getMessagesController().r4.Z0.f() || !getMessagesController().L0.isEmpty()) {
                        int i54 = this.R2;
                        this.R2 = i54 + 1;
                        this.o3 = i54;
                    }
                    int i55 = this.R2;
                    this.r3 = i55;
                    this.k3 = i55 + 1;
                    this.R2 = i55 + 3;
                    this.s3 = i55 + 2;
                    if (!getMessagesController().R3()) {
                        int i56 = this.R2;
                        this.R2 = i56 + 1;
                        this.i4 = i56;
                    }
                    if (getMessagesController().n5()) {
                        int i57 = this.R2;
                        this.R2 = i57 + 1;
                        this.j4 = i57;
                    }
                    nva.v(this.currentAccount, true).m();
                    org.telegram.messenger.a.m();
                    int i58 = this.R2;
                    this.R2 = i58 + 1;
                    this.k4 = i58;
                    if (!getMessagesController().R3()) {
                        int i59 = this.R2;
                        this.R2 = i59 + 1;
                        this.l4 = i59;
                    }
                    if (!getMessagesController().S3()) {
                        int i60 = this.R2;
                        this.R2 = i60 + 1;
                        this.m4 = i60;
                    }
                    if (this.i4 >= 0 || this.j4 >= 0 || this.k4 >= 0 || this.l4 >= 0 || this.m4 >= 0) {
                        int i61 = this.R2;
                        this.R2 = i61 + 1;
                        this.n4 = i61;
                    }
                    int i62 = this.R2;
                    this.t3 = i62;
                    this.u3 = i62 + 1;
                    this.v3 = i62 + 2;
                    int i63 = i62 + 4;
                    this.R2 = i63;
                    this.w3 = i62 + 3;
                    boolean z3 = i21.a;
                    if (z3) {
                        this.x3 = i63;
                        i63 = i62 + 6;
                        this.R2 = i63;
                        this.y3 = i62 + 5;
                    }
                    if (z3) {
                        this.z3 = i63;
                        int i64 = i63 + 2;
                        this.A3 = i63 + 1;
                        i63 += 3;
                        this.R2 = i63;
                        this.B3 = i64;
                    }
                    this.C3 = i63;
                    this.R2 = i63 + 2;
                    this.D3 = i63 + 1;
                    i = 0;
                    i2 = i8;
                }
            } else {
                i = 0;
                i2 = i8;
                if (this.t1) {
                    if (this.E3 < 0 && this.F3 < 0) {
                        if (this.T4 || this.U4 || this.B6 != null || this.d0 == null) {
                            int i65 = this.R2;
                            this.R2 = i65 + 1;
                            this.F3 = i65;
                        } else {
                            int i66 = this.R2;
                            this.R2 = i66 + 1;
                            this.E3 = i66;
                        }
                    }
                    int i67 = this.R2;
                    int i68 = i67 + 1;
                    this.R2 = i68;
                    this.P3 = i67;
                    if (this.d0 == null) {
                        int i69 = i67 + 2;
                        this.R2 = i69;
                        this.U3 = i68;
                        i68 = i69;
                    }
                    int i70 = i68 + 1;
                    this.R2 = i70;
                    this.V3 = i68;
                    if (z) {
                        this.R2 = i68 + 2;
                        this.V4 = i70;
                    }
                } else if (this.i1 != 0) {
                    nlb nlbVar7 = this.y2;
                    if ((nlbVar7 != null && (!TextUtils.isEmpty(nlbVar7.about) || (this.y2.location instanceof zkb))) || lc2.t0(this.I2)) {
                        if (this.E3 < 0 && this.F3 < 0) {
                            if (this.T4 || this.U4 || this.B6 != null || this.d0 == null) {
                                int i71 = this.R2;
                                this.R2 = i71 + 1;
                                this.F3 = i71;
                            } else {
                                int i72 = this.R2;
                                this.R2 = i72 + 1;
                                this.E3 = i72;
                            }
                        }
                        if (this.d0 == null) {
                            int i73 = this.R2;
                            this.R2 = i73 + 1;
                            this.H3 = i73;
                        }
                        nlb nlbVar8 = this.y2;
                        if (nlbVar8 != null) {
                            if (!TextUtils.isEmpty(nlbVar8.about)) {
                                int i74 = this.R2;
                                this.R2 = i74 + 1;
                                this.O3 = i74;
                            }
                            if (this.y2.location instanceof zkb) {
                                int i75 = this.R2;
                                this.R2 = i75 + 1;
                                this.M3 = i75;
                            }
                        }
                        if (lc2.t0(this.I2)) {
                            int i76 = this.R2;
                            this.R2 = i76 + 1;
                            this.P3 = i76;
                        }
                    }
                    if (this.E3 < 0 && this.F3 < 0) {
                        if (this.T4 || this.U4 || this.B6 != null || this.d0 == null) {
                            int i77 = this.R2;
                            this.R2 = i77 + 1;
                            this.F3 = i77;
                        } else {
                            int i78 = this.R2;
                            this.R2 = i78 + 1;
                            this.E3 = i78;
                        }
                    }
                    if (this.d0 == null) {
                        if (this.H3 != -1) {
                            int i79 = this.R2;
                            this.R2 = i79 + 1;
                            this.Q3 = i79;
                        }
                        int i80 = this.R2;
                        this.R2 = i80 + 1;
                        this.R3 = i80;
                    }
                    int i81 = this.R2;
                    if (i81 > 0) {
                        int i82 = i81 + 1;
                        this.R2 = i82;
                        this.V3 = i81;
                        i81 = i82;
                    }
                    jlb jlbVar = this.I2;
                    if (jlbVar != null && jlbVar.linked_community_id != 0) {
                        this.w4 = i81;
                        this.R2 = i81 + 2;
                        this.x4 = i81 + 1;
                    }
                    if (lc2.T(jlbVar)) {
                        jlb jlbVar2 = this.I2;
                        if (!jlbVar2.megagroup) {
                            nlb nlbVar9 = this.y2;
                            if (nlbVar9 != null && (jlbVar2.creator || nlbVar9.can_view_participants)) {
                                if (this.d0 == null) {
                                    int i83 = this.R2;
                                    this.R2 = i83 + 1;
                                    this.E4 = i83;
                                }
                                int i84 = this.R2;
                                int i85 = i84 + 1;
                                this.R2 = i85;
                                this.I4 = i84;
                                if (nlbVar9.requests_pending > 0) {
                                    int i86 = i84 + 2;
                                    this.R2 = i86;
                                    this.J4 = i85;
                                    i85 = i86;
                                }
                                int i87 = i85 + 1;
                                this.R2 = i87;
                                this.K4 = i85;
                                if (nlbVar9.banned_count != 0 || nlbVar9.kicked_count != 0) {
                                    this.R2 = i85 + 2;
                                    this.R4 = i87;
                                }
                                if ((nlbVar9.can_view_stars_revenue && (nu0.g(this.currentAccount).c(-this.i1).amount > 0 || !nu0.g(this.currentAccount).k(-this.i1).a[0].isEmpty())) || ((nlbVar4 = this.y2) != null && nlbVar4.can_view_revenue && nu0.g(this.currentAccount).i(-this.i1) > 0)) {
                                    int i88 = this.R2;
                                    this.R2 = i88 + 1;
                                    this.O4 = i88;
                                }
                                int i89 = this.R2;
                                this.L4 = i89;
                                this.R2 = i89 + 2;
                                this.P4 = i89 + 1;
                            }
                            if (lc2.T(this.I2)) {
                                nlb nlbVar10 = this.y2;
                                if (nlbVar10 != null) {
                                    if (this.t1 || (xnbVar = nlbVar10.participants) == null || xnbVar.participants == null || (xnbVar instanceof znb)) {
                                        if (!lc2.r0(this.I2) && lc2.w(3, this.I2) && this.y2.participants_hidden) {
                                            int i90 = this.R2;
                                            this.H4 = i90;
                                            this.R2 = i90 + 2;
                                            this.S4 = i90 + 1;
                                        }
                                        as8 as8Var = this.R;
                                        if (as8Var != null) {
                                            as8Var.H1();
                                        }
                                    } else {
                                        if (lc2.w(3, this.I2) || (mlbVar = this.I2.default_banned_rights) == null || !mlbVar.invite_users) {
                                            int i91 = this.R2;
                                            this.R2 = i91 + 1;
                                            this.H4 = i91;
                                        }
                                        if (this.y2.participants.participants.size() <= 5 || !z) {
                                            if (this.H4 == -1 && this.d0 == null) {
                                                int i92 = this.R2;
                                                this.R2 = i92 + 1;
                                                this.E4 = i92;
                                            }
                                            int i93 = this.R2;
                                            this.F4 = i93;
                                            int size2 = this.y2.participants.participants.size() + i93;
                                            this.G4 = size2;
                                            this.R2 = size2 + 1;
                                            this.S4 = size2;
                                            arrayList2.addAll(this.y2.participants.participants);
                                            ArrayList arrayList4 = this.G2;
                                            if (arrayList4 != null) {
                                                arrayList3.addAll(arrayList4);
                                            }
                                            as8 as8Var2 = this.R;
                                            if (as8Var2 != null) {
                                                as8Var2.o1(null, null);
                                            }
                                        } else {
                                            if (this.H4 != -1) {
                                                int i94 = this.R2;
                                                this.R2 = i94 + 1;
                                                this.S4 = i94;
                                            }
                                            as8 as8Var3 = this.R;
                                            if (as8Var3 != null) {
                                                as8Var3.o1(this.G2, this.y2);
                                            }
                                        }
                                    }
                                }
                            } else {
                                if (this.t1 || (nlbVar3 = this.y2) == null || !this.I2.megagroup || (xnbVar2 = nlbVar3.participants) == null || (arrayList = xnbVar2.participants) == null || arrayList.isEmpty()) {
                                    if (!lc2.r0(this.I2) && lc2.w(3, this.I2) && (nlbVar2 = this.y2) != null && nlbVar2.participants_hidden) {
                                        int i95 = this.R2;
                                        this.H4 = i95;
                                        this.R2 = i95 + 2;
                                        this.S4 = i95 + 1;
                                    }
                                    as8 as8Var4 = this.R;
                                    if (as8Var4 != null) {
                                        as8Var4.H1();
                                    }
                                } else {
                                    if (!lc2.r0(this.I2) && lc2.w(3, this.I2) && this.y2.participants_count < getMessagesController().V2) {
                                        int i96 = this.R2;
                                        this.R2 = i96 + 1;
                                        this.H4 = i96;
                                    }
                                    int size3 = this.y2.participants.participants.size();
                                    if ((size3 <= 5 || !z || this.e5 == 1) && this.e5 != 2) {
                                        if (this.H4 == -1 && this.d0 == null) {
                                            int i97 = this.R2;
                                            this.R2 = i97 + 1;
                                            this.E4 = i97;
                                        }
                                        int i98 = this.R2;
                                        this.F4 = i98;
                                        int i99 = i98 + size3;
                                        this.G4 = i99;
                                        this.R2 = i99 + 1;
                                        this.S4 = i99;
                                        arrayList2.addAll(this.y2.participants.participants);
                                        ArrayList arrayList5 = this.G2;
                                        if (arrayList5 != null) {
                                            arrayList3.addAll(arrayList5);
                                        }
                                        this.e5 = (byte) 1;
                                        as8 as8Var5 = this.R;
                                        if (as8Var5 != null) {
                                            as8Var5.o1(null, null);
                                        }
                                    } else {
                                        if (this.H4 != -1) {
                                            int i100 = this.R2;
                                            this.R2 = i100 + 1;
                                            this.S4 = i100;
                                        }
                                        if (this.R != null) {
                                            if (!this.G2.isEmpty()) {
                                                this.e5 = (byte) 2;
                                            }
                                            this.R.o1(this.G2, this.y2);
                                        }
                                    }
                                }
                                if (this.Y4 == -1) {
                                    jlb jlbVar3 = this.I2;
                                    if (jlbVar3.left && !jlbVar3.kicked) {
                                        long j3 = rd7.A1(this.currentAccount).getLong("dialog_join_requested_time_" + this.l1, -1L);
                                        if (j3 <= 0 || System.currentTimeMillis() - j3 >= 120000) {
                                            ar8 ar8Var2 = this.d0;
                                            if (ar8Var2 == null || !ar8Var2.f()) {
                                                int i101 = this.R2;
                                                this.X4 = i101;
                                                this.R2 = i101 + 2;
                                                this.Y4 = i101 + 1;
                                            }
                                            if (z) {
                                                int i102 = this.R2;
                                                this.R2 = i102 + 1;
                                                this.V4 = i102;
                                            }
                                            if (this.V4 == -1) {
                                                int i103 = this.R2;
                                                this.R2 = i103 + 1;
                                                this.G3 = i103;
                                            }
                                            if (this.actionBar != null) {
                                                i3 = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? pm.m : i);
                                            } else {
                                                i3 = i;
                                            }
                                            if (this.a != null && i2 <= this.R2) {
                                                i5 = this.I0;
                                                if (i5 != 0) {
                                                }
                                                i4 = i;
                                                cs8Var = this.a;
                                                if (cs8Var != null) {
                                                    cs8Var.setTranslateSelectorPosition(this.S3);
                                                }
                                                ar8Var = this.d0;
                                                if (ar8Var != null) {
                                                    ar8Var.o(7, z2);
                                                }
                                                qw8Var = this.f0;
                                                if (qw8Var != null) {
                                                    x8d x8dVar15 = this.z2;
                                                    if (x8dVar15 != null) {
                                                        qw8Var.setMusicDocument(x8dVar15.saved_music);
                                                    }
                                                    this.f0.setVisibility(this.T4 ? i4 : 8);
                                                    if (this.U4) {
                                                        this.g0.setBalance(odi.a(this.z2.wallet_card));
                                                    }
                                                    eu8 eu8Var = this.g0;
                                                    if (!this.U4) {
                                                        i4 = 8;
                                                    }
                                                    eu8Var.setVisibility(i4);
                                                    this.f0.invalidate();
                                                    this.g0.invalidate();
                                                    return;
                                                }
                                                return;
                                            }
                                            i4 = i;
                                            this.G0 = i4;
                                            cs8Var = this.a;
                                            if (cs8Var != null) {
                                            }
                                            ar8Var = this.d0;
                                            if (ar8Var != null) {
                                            }
                                            qw8Var = this.f0;
                                            if (qw8Var != null) {
                                            }
                                        }
                                    }
                                }
                            }
                            z2 = 0;
                            if (z) {
                            }
                            if (this.V4 == -1) {
                            }
                            if (this.actionBar != null) {
                            }
                            if (this.a != null) {
                                i5 = this.I0;
                                if (i5 != 0) {
                                }
                                i4 = i;
                                cs8Var = this.a;
                                if (cs8Var != null) {
                                }
                                ar8Var = this.d0;
                                if (ar8Var != null) {
                                }
                                qw8Var = this.f0;
                                if (qw8Var != null) {
                                }
                            }
                            i4 = i;
                            this.G0 = i4;
                            cs8Var = this.a;
                            if (cs8Var != null) {
                            }
                            ar8Var = this.d0;
                            if (ar8Var != null) {
                            }
                            qw8Var = this.f0;
                            if (qw8Var != null) {
                            }
                        }
                    }
                    nlb nlbVar11 = this.y2;
                    if ((nlbVar11 != null && nlbVar11.can_view_stars_revenue && (nu0.g(this.currentAccount).c(-this.i1).amount > 0 || !nu0.g(this.currentAccount).k(-this.i1).a[0].isEmpty())) || ((nlbVar = this.y2) != null && nlbVar.can_view_revenue && nu0.g(this.currentAccount).i(-this.i1) > 0)) {
                        int i104 = this.R2;
                        this.O4 = i104;
                        this.R2 = i104 + 2;
                        this.P4 = i104 + 1;
                    }
                    if (lc2.T(this.I2)) {
                    }
                    z2 = 0;
                    if (z) {
                    }
                    if (this.V4 == -1) {
                    }
                    if (this.actionBar != null) {
                    }
                    if (this.a != null) {
                    }
                    i4 = i;
                    this.G0 = i4;
                    cs8Var = this.a;
                    if (cs8Var != null) {
                    }
                    ar8Var = this.d0;
                    if (ar8Var != null) {
                    }
                    qw8Var = this.f0;
                    if (qw8Var != null) {
                    }
                }
            }
            z2 = i;
            if (this.V4 == -1) {
            }
            if (this.actionBar != null) {
            }
            if (this.a != null) {
            }
            i4 = i;
            this.G0 = i4;
            cs8Var = this.a;
            if (cs8Var != null) {
            }
            ar8Var = this.d0;
            if (ar8Var != null) {
            }
            qw8Var = this.f0;
            if (qw8Var != null) {
            }
        }
        z = false;
        if (!z) {
            z = x8dVar6.stories_pinned_available;
        }
        if (!z) {
            z = igbVar.has_preview_medias;
        }
        if (!z) {
            z = true;
        }
        if (!z) {
            z = nlbVar5.stories_pinned_available;
        }
        if (!z) {
        }
        if (this.h1 == 0) {
        }
        z2 = i;
        if (this.V4 == -1) {
        }
        if (this.actionBar != null) {
        }
        if (this.a != null) {
        }
        i4 = i;
        this.G0 = i4;
        cs8Var = this.a;
        if (cs8Var != null) {
        }
        ar8Var = this.d0;
        if (ar8Var != null) {
        }
        qw8Var = this.f0;
        if (qw8Var != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:153:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0458  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean D3(float f, float f2, int i, View view) {
        jlb O0;
        String K;
        wad b;
        String sb;
        String str;
        x8d x8dVar;
        x8d x8dVar2;
        String str2;
        float f3;
        float f4;
        ViewGroup view2;
        View view3 = view;
        String str3 = "";
        String str4 = null;
        byte b2 = 1;
        if (i == this.P3 || i == this.Z2) {
            if (this.h1 == 0) {
                if (this.i1 != 0 && (O0 = getMessagesController().O0(Long.valueOf(this.i1))) != null && (this.j1 != 0 || lc2.t0(O0))) {
                    K = lc2.K(false, O0);
                    b = pth.b(K, O0.usernames);
                    String str5 = K;
                    wad wadVar = b;
                    if (this.h1 != 0) {
                    }
                }
                return false;
            }
            w8d b22 = getMessagesController().b2(Long.valueOf(this.h1));
            K = hif.p(b22);
            if (b22 != null && K != null) {
                b = pth.b(K, b22.usernames);
                String str52 = K;
                wad wadVar2 = b;
                if (this.h1 != 0) {
                    jlb O02 = getMessagesController().O0(Long.valueOf(this.i1));
                    if (lc2.t0(O02)) {
                        StringBuilder sb2 = new StringBuilder("https://");
                        sb2.append(getMessagesController().S2);
                        sb2.append("/");
                        sb2.append(lc2.K(false, O02));
                        if (this.j1 != 0) {
                            str3 = "/" + this.j1;
                        }
                        sb2.append(str3);
                        sb = sb2.toString();
                    } else {
                        StringBuilder sb3 = new StringBuilder("https://");
                        sb3.append(getMessagesController().S2);
                        sb3.append("/c/");
                        sb3.append(O02.id);
                        if (this.j1 != 0) {
                            str3 = "/" + this.j1;
                        }
                        sb3.append(str3);
                        sb = sb3.toString();
                    }
                    String str6 = sb;
                    v vVar = new v((Object) this, getParentActivity(), str6, str6, (byte) 9);
                    showDialog(vVar);
                    if (wadVar2 != null && !wadVar2.editable) {
                        t6e t6eVar = new t6e();
                        bzb bzbVar = new bzb();
                        bzbVar.username = wadVar2.username;
                        t6eVar.collectible = bzbVar;
                        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(t6eVar, new k58((Object) this, (Object) wadVar2, (Object) vVar, (byte) 5)), getClassGuid());
                        return true;
                    }
                } else if (!f2(i, view3)) {
                    if (wadVar2 != null && !wadVar2.editable) {
                        t6e t6eVar2 = new t6e();
                        bzb bzbVar2 = new bzb();
                        bzbVar2.username = wadVar2.username;
                        t6eVar2.collectible = bzbVar2;
                        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(t6eVar2, new c87(this, wadVar2, (byte) 15)), getClassGuid());
                        return true;
                    }
                    try {
                        d41.b0(this).i(md6.M0(2131743016, null)).j();
                        ((ClipboardManager) org.telegram.messenger.a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", "@" + str52));
                        return true;
                    } catch (Exception e) {
                        xc4.g(e, true);
                        return true;
                    }
                }
            }
            return false;
            return true;
        }
        if (i != this.L3) {
            byte b3 = 2;
            if (i == this.K3 || i == this.X2) {
                if (!f2(i, view3)) {
                    w8d b23 = getMessagesController().b2(Long.valueOf(this.h1));
                    if (b23 != null && (str = b23.phone) != null && str.length() != 0 && getParentActivity() != null) {
                        byte b4 = 6;
                        if (i == this.K3 && b23.phone.startsWith("888")) {
                            azb azbVar = new azb();
                            String str7 = b23.phone;
                            azbVar.phone = str7;
                            t6e t6eVar3 = new t6e();
                            t6eVar3.collectible = azbVar;
                            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(t6eVar3, new k58(this, str7, b23, b4)), getClassGuid());
                            return true;
                        }
                        uv5 K2 = uv5.K(this, view3);
                        K2.Z(this.a.c1(view3, false));
                        K2.w = false;
                        if (i == this.K3) {
                            x8d x8dVar3 = this.z2;
                            if (x8dVar3 != null && x8dVar3.phone_calls_available) {
                                K2.b(R.drawable.msg_calls, md6.M0(2131752543, null), new fr8(this, b23, b2), false);
                                if (this.z2.video_calls_available) {
                                    K2.b(R.drawable.msg_videocall, md6.M0(2131742959, null), new fr8(this, b23, b3), false);
                                }
                            }
                            if (!this.p5) {
                                K2.b(R.drawable.msg_calls_regular, md6.M0(2131752577, null), new fr8(this, b23, (byte) 3), false);
                            }
                        }
                        K2.b(R.drawable.msg_copy, md6.M0(2131751690, null), new fr8(this, b23, (byte) 4), false);
                        if (this.p5) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(pm.X2(md6.M0(2131754203, null)));
                            int indexOf = TextUtils.indexOf((CharSequence) spannableStringBuilder, '*');
                            int lastIndexOf = TextUtils.lastIndexOf(spannableStringBuilder, '*');
                            if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
                                spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                                spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                                int i2 = lastIndexOf - 1;
                                spannableStringBuilder.setSpan(new wef(pm.o()), indexOf, i2, 33);
                                spannableStringBuilder.setSpan(new to4(eve.C6, this.D0), indexOf, i2, 33);
                            }
                            K2.k();
                            K2.p(13, pm.M(200.0f), spannableStringBuilder);
                            if (K2.C() instanceof TextView) {
                                TextView textView = (TextView) K2.C();
                                int i3 = eve.C5;
                                fwe.R(textView, eve.W(eve.u0(i3, this.D0), 0, 6), null, fwe.M(i3), this.D0);
                                textView.setOnClickListener(new t20((byte) 14));
                            }
                        }
                        K2.c0();
                        return true;
                    }
                }
                return true;
            }
            if (i == this.O3 || i == this.N3 || i == this.M3 || i == this.a3) {
                if (i != this.a3 || ((x8dVar = this.z2) != null && !TextUtils.isEmpty(x8dVar.about))) {
                    if (!f2(i, view3)) {
                        if (view3 instanceof s1) {
                            s1 s1Var = (s1) view3;
                            if (s1Var.f0 && s1Var.c0 <= 0.0f) {
                                s1Var.h();
                                return false;
                            }
                        }
                        if (i == this.M3) {
                            nlb nlbVar = this.y2;
                            if (nlbVar != null) {
                                ykb ykbVar = nlbVar.location;
                                if (ykbVar instanceof zkb) {
                                    str4 = ((zkb) ykbVar).address;
                                }
                            }
                        } else if (i == this.O3) {
                            nlb nlbVar2 = this.y2;
                            if (nlbVar2 != null) {
                                str4 = nlbVar2.about;
                            }
                        } else {
                            x8d x8dVar4 = this.z2;
                            if (x8dVar4 != null) {
                                str4 = x8dVar4.about;
                            }
                        }
                        String str8 = str4;
                        if (!TextUtils.isEmpty(str8)) {
                            String[] strArr = {"und"};
                            boolean w = rd7.w1(this.currentAccount).o4.w();
                            boolean[] zArr = {i == this.a3 || i == this.O3 || i == this.N3};
                            String E0 = qaf.E0();
                            cv cvVar = new cv(this, view3, str8, i, zArr, strArr, E0);
                            if (zArr[0]) {
                                q06.b(str8, new cv1(this, strArr, zArr, E0, w, cvVar), new ws7(cvVar, (byte) 27), false);
                                return true;
                            }
                            cvVar.run();
                            return true;
                        }
                    }
                    return true;
                }
            } else if ((i == this.S3 || i == this.T3) && getParentActivity() != null && (x8dVar2 = this.z2) != null) {
                if (i != this.S3) {
                    if (i == this.T3 && !f2(i, view3)) {
                        fib fibVar = this.z2.business_location;
                        if (fibVar != null) {
                            str2 = fibVar.address;
                            String str9 = str2;
                            AtomicReference atomicReference = new AtomicReference();
                            z zVar = new z(R.drawable.popup_fixed_alert, 0, this.D0, getParentActivity());
                            zVar.a0 = new Path();
                            zVar.setFitItems(true);
                            t7.c(false, false, zVar, R.drawable.msg_copy, md6.M0(2131751690, null), false, this.D0).setOnClickListener(new eh((org.telegram.ui.ActionBar.e) this, (Object) atomicReference, (Serializable) str9, i, (byte) 6));
                            o8 o8Var = new o8(zVar, -2, -2);
                            o8Var.e = true;
                            o8Var.c = (short) 220;
                            o8Var.setOutsideTouchable(true);
                            o8Var.setClippingEnabled(true);
                            o8Var.setAnimationStyle(R.style.PopupContextAnimation);
                            o8Var.setFocusable(true);
                            zVar.measure(View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), TLObject.FLAG_31));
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
                            if (pm.S1()) {
                                f3 += view2.getX() + view2.getPaddingLeft();
                                f4 += view2.getY() + view2.getPaddingTop();
                            }
                            o8Var.showAtLocation(getFragmentView(), 0, (int) (f3 - (zVar.getMeasuredWidth() / 2.0f)), (int) f4);
                            o8Var.b();
                            return true;
                        }
                    }
                    return true;
                }
                iib iibVar = x8dVar2.business_work_hours;
                if (iibVar != null) {
                    str2 = hx7.u0(this.currentAccount, x8dVar2.user, iibVar);
                    String str92 = str2;
                    AtomicReference atomicReference2 = new AtomicReference();
                    z zVar2 = new z(R.drawable.popup_fixed_alert, 0, this.D0, getParentActivity());
                    zVar2.a0 = new Path();
                    zVar2.setFitItems(true);
                    t7.c(false, false, zVar2, R.drawable.msg_copy, md6.M0(2131751690, null), false, this.D0).setOnClickListener(new eh((org.telegram.ui.ActionBar.e) this, (Object) atomicReference2, (Serializable) str92, i, (byte) 6));
                    o8 o8Var2 = new o8(zVar2, -2, -2);
                    o8Var2.e = true;
                    o8Var2.c = (short) 220;
                    o8Var2.setOutsideTouchable(true);
                    o8Var2.setClippingEnabled(true);
                    o8Var2.setAnimationStyle(R.style.PopupContextAnimation);
                    o8Var2.setFocusable(true);
                    zVar2.measure(View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), TLObject.FLAG_31));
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
                    if (pm.S1() && (view2 = this.parentLayout.getView()) != null) {
                        f3 += view2.getX() + view2.getPaddingLeft();
                        f4 += view2.getY() + view2.getPaddingTop();
                    }
                    o8Var2.showAtLocation(getFragmentView(), 0, (int) (f3 - (zVar2.getMeasuredWidth() / 2.0f)), (int) f4);
                    o8Var2.b();
                    return true;
                }
            }
        }
        return false;
    }

    public final void D4(boolean z) {
        int i = z ? 8 : 0;
        this.a.setVisibility(i);
        this.b.setVisibility(z ? 0 : 8);
        this.X0.getSearchContainer().setVisibility(z ? 0 : 8);
        aw8 aw8Var = this.z0;
        if (aw8Var != null) {
            aw8Var.setActive(!z);
        }
        this.actionBar.G(z);
        this.b0.setVisibility(i);
        ls8 ls8Var = this.y0;
        if (ls8Var != null) {
            ls8Var.setVisibility(i);
        }
        this.f.setVisibility(i);
        this.r.setVisibility(i);
        zja zjaVar = this.W0;
        if (zjaVar != null) {
            zjaVar.setAlpha(1.0f);
            this.W0.setVisibility(i);
        }
        this.X0.setVisibility(i);
        this.i0.setAlpha(1.0f);
        this.b0.setAlpha(1.0f);
        ls8 ls8Var2 = this.y0;
        if (ls8Var2 != null) {
            ls8Var2.setAlpha(1.0f);
        }
        aw8 aw8Var2 = this.z0;
        if (aw8Var2 != null) {
            aw8Var2.setAlpha(1.0f);
        }
        this.f.setAlpha(1.0f);
        this.r.setAlpha(this.j6 ? 0.0f : 1.0f);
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

    @Override // cl6
    public final o25 E() {
        return getBaseSimpleGlass().f();
    }

    public final float E2() {
        if (this.i5 == null) {
            return 0.0f;
        }
        return this.r.getPaddingLeft() - this.i5.getPaddingLeft();
    }

    public final void E3() {
        ValueAnimator valueAnimator;
        if (!this.t2 || (valueAnimator = this.n2) == null || !valueAnimator.isRunning()) {
            F3(Q1(), org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? pm.m : 0));
        } else {
            this.i2 = this.s6;
            this.k2 = this.t6;
        }
    }

    public final void E4() {
        ImageView imageView;
        jlb jlbVar;
        if (this.n0 == null || (imageView = this.o0) == null) {
            return;
        }
        if (!this.O1 || (jlbVar = this.I2) == null || (jlbVar.flags2 & 2048) == 0) {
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

    public final nka F2() {
        yy1 yy1Var;
        nka titleTextView;
        if (this.M1 == 2 || (yy1Var = this.v5) == null || yy1Var.r() == null || (titleTextView = this.v5.r().getTitleTextView()) == null) {
            return null;
        }
        if ((titleTextView.getRightDrawable2() == null || this.f.getRightDrawable2() != null) && !O2(titleTextView)) {
            return null;
        }
        return titleTextView;
    }

    public final void F3(float f, float f2) {
        float max = Math.max(0.0f, Math.min(1.0f, (this.T1 - r2()) / ((this.a.getMeasuredWidth() - f2) - s2())));
        float O = ((pm.O(8.0f) + (pm.M(42.0f) * ((this.T1 >= ((float) r2()) || max >= 0.33f) ? pm.V1(2.2857144f, 3.2857144f, Math.min(1.0f, max * 3.0f)) : b50.A(f, 72.0f, 24.0f, 42.0f)))) * f) + ((float) Math.floor(this.actionBar.getTranslationY() + (dja.v(f, 1.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f, this.actionBar.getOccupyStatusBar() ? pm.m : 0) - (pm.p * 21.0f))));
        this.i2 = (pm.M(7.0f) * f) + pm.M(1.3f) + O;
        this.k2 = (((float) Math.floor(pm.p * 11.0f)) * f) + O + pm.M(24.0f);
    }

    public final void F4(boolean z) {
        org.telegram.ui.ActionBar.a aVar;
        if ((this.y0 == null && this.z0 == null) || (aVar = this.actionBar) == null || this.simpleActionBar == null) {
            return;
        }
        float f = aVar.getOccupyStatusBar() ? pm.m : 0.0f;
        int M = pm.M(7.0f);
        float right = this.simpleActionBar.getBackButton().getRight() + M;
        float menuPillLeft = this.simpleActionBar.getMenuPillLeft() - M;
        ls8 ls8Var = this.y0;
        if (ls8Var != null) {
            float x = op1.x(this.actionBar.getHeight(), f, 2.0f, f);
            boolean z2 = Math.abs(right - ls8Var.j0) > 0.1f || Math.abs(menuPillLeft - ls8Var.k0) > 0.1f || Math.abs(x - ls8Var.l0) > 0.1f;
            ls8Var.j0 = right;
            ls8Var.k0 = menuPillLeft;
            if (z) {
                ls8Var.q0.f(true, menuPillLeft);
            }
            ls8Var.l0 = x;
            if (z2) {
                ls8Var.invalidate();
            }
        }
        aw8 aw8Var = this.z0;
        if (aw8Var != null) {
            float x2 = op1.x(this.actionBar.getHeight(), f, 2.0f, f);
            int s2 = s2();
            boolean z3 = Math.abs(right - aw8Var.y) > 0.1f || Math.abs(menuPillLeft - aw8Var.H) > 0.1f || Math.abs(x2 - aw8Var.I) > 0.1f;
            aw8Var.y = right;
            aw8Var.H = menuPillLeft;
            if (z) {
                aw8Var.L.f(true, menuPillLeft);
            }
            aw8Var.I = x2;
            aw8Var.K = s2 + x2;
            if (z3) {
                aw8Var.invalidate();
            }
        }
    }

    public final k33 G2() {
        k33 k33Var = this.M;
        if (k33Var != null) {
            return k33Var;
        }
        this.y = eve.O1.getConstantState().newDrawable().mutate();
        this.L = eve.P1.getConstantState().newDrawable().mutate();
        hd7 hd7Var = this.B6;
        if (hd7Var != null) {
            boolean o = hd7Var.o(eve.I.o());
            hd7 hd7Var2 = this.B6;
            int a = eve.a(0.1f, eve.I.o() ? -0.1f : -0.08f, o ? hd7Var2.k() : hd7Var2.i());
            Drawable drawable = this.y;
            int U0 = pm.U0(this.i6, 1.0f, a, eve.u0(eve.xj, this.D0));
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            drawable.setColorFilter(U0, mode);
            this.L.setColorFilter(pm.U0(this.i6, 1.0f, -1, eve.u0(eve.X5, this.D0)), mode);
        }
        k33 k33Var2 = new k33(new mm2(this.y, this.L), getParentActivity().getDrawable(R.drawable.verified_profile));
        this.M = k33Var2;
        return k33Var2;
    }

    public final void G3() {
        cs8 cs8Var = this.a;
        if (cs8Var == null || this.c == null || cs8Var.getChildCount() <= 0 || this.H6) {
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
            this.F6 = i2;
            int top = view.getTop();
            this.G6 = top;
            if (this.F6 == 0 && !this.s2 && top > r2()) {
                this.G6 = r2();
            }
            this.c.g1(i2, view.getTop() - this.a.getPaddingTop());
        }
    }

    public final void G4() {
        try {
            zf8 zf8Var = this.X;
            if (zf8Var != null && (zf8Var.getForeground() instanceof ColorDrawable)) {
                ((ColorDrawable) this.X.getForeground()).setColor(im2.p(eve.u0(eve.X5, this.D0), 100));
            }
            float f = this.i6;
            Drawable drawable = this.H;
            int[] iArr = this.n7;
            if (drawable != null) {
                int U0 = pm.U0(f, 1.0f, eve.u0(eve.ii, this.D0), eve.u0(eve.xj, this.D0));
                int i = iArr[6];
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                if (U0 != i) {
                    drawable.setColorFilter(new PorterDuffColorFilter(U0, mode));
                }
                iArr[6] = U0;
            }
            Drawable drawable2 = this.j7;
            if (drawable2 != null) {
                int u0 = eve.u0(eve.P6, this.D0);
                int i2 = iArr[3];
                PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
                if (u0 != i2) {
                    drawable2.setColorFilter(new PorterDuffColorFilter(u0, mode2));
                }
                iArr[3] = u0;
            }
            Drawable drawable3 = this.k7;
            if (drawable3 != null) {
                int u02 = eve.u0(eve.p8, this.D0);
                int i3 = iArr[4];
                PorterDuff.Mode mode3 = PorterDuff.Mode.MULTIPLY;
                if (u02 != i3) {
                    drawable3.setColorFilter(new PorterDuffColorFilter(u02, mode3));
                }
                iArr[4] = u02;
            }
            Drawable drawable4 = this.l7;
            if (drawable4 != null) {
                int u03 = eve.u0(eve.z8, this.D0);
                int i4 = iArr[5];
                PorterDuff.Mode mode4 = PorterDuff.Mode.SRC_IN;
                if (u03 != i4) {
                    drawable4.setColorFilter(new PorterDuffColorFilter(u03, mode4));
                }
                iArr[5] = u03;
            }
            jm2 jm2Var = this.m7;
            if (jm2Var != null) {
                jm2Var.y = eve.u0(eve.fk, this.D0);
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
            xc4.g(e, true);
        }
    }

    public final boolean H2() {
        x8d x8dVar;
        igb igbVar;
        int i = 0;
        if (!this.v2 || (x8dVar = this.z2) == null || (igbVar = x8dVar.bot_info) == null) {
            return false;
        }
        if (igbVar.privacy_policy_url != null) {
            return true;
        }
        ArrayList<fgb> arrayList = igbVar.commands;
        int size = arrayList.size();
        while (i < size) {
            fgb fgbVar = arrayList.get(i);
            i++;
            if ("privacy".equals(fgbVar.command)) {
                return true;
            }
        }
        return true;
    }

    public final void H3(boolean z) {
        int i = this.V4;
        if (i >= 0) {
            if (!z) {
                this.c.g1(i, -this.a.getPaddingTop());
                return;
            }
            j66 j66Var = new j66(getParentActivity(), 2, 0.6f);
            j66Var.a = this.V4;
            j66Var.p = -this.a.getPaddingTop();
            this.c.v0(j66Var);
        }
    }

    public final void H4() {
        x8d x8dVar;
        if (this.b1 == null) {
            return;
        }
        pm.Y3(this.b1, this.H2 == null && (((x8dVar = this.z2) != null && x8dVar.ttl_period > 0) || (this.y2 != null && lc2.y(13, this.I2) && this.y2.ttl_period > 0)), 0.8f, true, this.A5);
    }

    @Override // xj3
    public final boolean I() {
        return false;
    }

    public final void I2() {
        Point point = new Point();
        getParentActivity().getWindowManager().getDefaultDisplay().getSize(point);
        this.r2 = point.x > point.y;
    }

    public final ValueAnimator I3(final boolean z) {
        if (z) {
            pm.a3(getParentActivity(), this.classGuid);
            pm.l3(getParentActivity(), this.classGuid);
        }
        ValueAnimator valueAnimator = this.Z1;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.Z1.cancel();
        }
        aw8 aw8Var = this.z0;
        if (aw8Var != null) {
            aw8Var.setActive(!z);
        }
        byte b = 0;
        final ValueAnimator ofFloat = ValueAnimator.ofFloat(this.Y1, z ? 0.0f : 1.0f);
        final float f = this.T1;
        this.b.setTranslationY(f);
        this.b.setVisibility(0);
        this.X0.setVisibility(0);
        this.a.setVisibility(0);
        k3(true);
        this.b0.setVisibility(0);
        this.f.setVisibility(0);
        this.r.setVisibility(0);
        this.actionBar.G(this.Y1 > 0.5f);
        int i = this.Y1 > 0.5f ? 0 : 8;
        zja zjaVar = this.W0;
        if (zjaVar != null) {
            zjaVar.setVisibility(i);
        }
        this.X0.setVisibility(i);
        this.X0.getSearchContainer().setVisibility(this.Y1 <= 0.5f ? 0 : 8);
        this.b.setEmptyView(this.S);
        this.b0.setClickable(false);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: zr8
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                RectF rectF = ProfileActivity.o7;
                ProfileActivity.this.e3(ofFloat, f, z);
            }
        });
        ofFloat.addListener(new us8(this, z, b));
        if (!z) {
            this.g5 = true;
            G3();
            pm.Z2(getParentActivity(), this.classGuid);
            this.S.setPreventMoving(true);
        }
        ofFloat.setDuration(220L);
        ofFloat.setInterpolator(q33.f);
        this.Z1 = ofFloat;
        return ofFloat;
    }

    public final void I4(boolean z) {
        boolean z2;
        nlb nlbVar;
        float Q1 = Q1();
        this.p6 = Q1 > 0.2f && !this.a2 && (this.u0 == null || this.S2 == -1);
        W1();
        p39 p39Var = this.s;
        if (p39Var == null || p39Var.getVisibility() == 8) {
            z2 = false;
        } else {
            this.s.setTranslationY((((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? pm.m : 0)) + this.T1) + this.X1) - pm.M(29.5f));
            z2 = Q1 > 0.2f && !this.a2 && !this.v1 && (this.u0 == null || this.S2 == -1);
            if (z2 && this.i1 != 0) {
                z2 = (!lc2.T(this.I2) || this.I2.megagroup || (nlbVar = this.y2) == null || nlbVar.linked_chat_id == 0 || (this.H3 == -1 && this.I3 == -1)) ? false : true;
            }
            if (!this.J1) {
                if (z2 != (this.s.getTag() == null)) {
                    p39 p39Var2 = this.s;
                    if (z2) {
                        p39Var2.setTag(null);
                    } else {
                        p39Var2.setTag(0);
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
                            this.w.playTogether(ObjectAnimator.ofFloat(this.s, (Property<p39, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.s, (Property<p39, Float>) View.SCALE_Y, 1.0f), ObjectAnimator.ofFloat(this.s, (Property<p39, Float>) View.ALPHA, 1.0f));
                        } else {
                            animatorSet2.setInterpolator(new AccelerateInterpolator());
                            this.w.playTogether(ObjectAnimator.ofFloat(this.s, (Property<p39, Float>) View.SCALE_X, 0.2f), ObjectAnimator.ofFloat(this.s, (Property<p39, Float>) View.SCALE_Y, 0.2f), ObjectAnimator.ofFloat(this.s, (Property<p39, Float>) View.ALPHA, 0.0f));
                        }
                        this.w.setDuration(150L);
                        this.w.addListener(new ms8(this, b));
                        this.w.start();
                    } else {
                        this.s.setScaleX(z2 ? 1.0f : 0.2f);
                        this.s.setScaleY(z2 ? 1.0f : 0.2f);
                        this.s.setAlpha(z2 ? 1.0f : 0.0f);
                    }
                }
            }
        }
        ls8 ls8Var = this.y0;
        if (ls8Var != null) {
            float measuredWidth = this.c0.getMeasuredWidth() - pm.M(40.0f);
            int i = this.actionBar.getOccupyStatusBar() ? pm.m : 0;
            ls8Var.m0 = measuredWidth;
            ls8Var.o0 = z2;
            ls8Var.n0 = (org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + i;
            ls8Var.invalidate();
        }
        aw8 aw8Var = this.z0;
        if (aw8Var != null) {
            aw8Var.setExpandCoords(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? pm.m : 0) + this.T1 + this.X1);
        }
    }

    public final boolean J2() {
        return this.h1 != 0 && getMessagesController().E0().f(this.h1);
    }

    public final void J4() {
        cfa cfaVar;
        ofa ofaVar;
        x76 x76Var;
        int u0;
        this.C6.clear();
        du8 du8Var = this.g1;
        if (du8Var != null) {
            du8Var.a(this.B6, true);
        }
        ks8 ks8Var = this.r;
        if (ks8Var != null) {
            this.r.setTextColor(im2.f(this.o2, N1(ks8Var.getTag() instanceof Integer ? eve.u0(((Integer) this.r.getTag()).intValue(), this.D0) : eve.u0(eve.v8, this.D0), Boolean.valueOf(this.N0[0])), -1275068417));
        }
        bu8 bu8Var = this.U6;
        if (bu8Var != null) {
            bu8Var.a(im2.f(this.o2, eve.q1(0.5f, eve.a(0.18f, -0.1f, this.f1)), 603979775));
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.M(im2.f(this.i6, this.B6 != null ? -1 : eve.u0(eve.p8, this.D0), eve.u0(eve.s8, this.D0)), false);
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            hd7 hd7Var = this.B6;
            aVar2.L(im2.f(this.i6, hd7Var != null ? 1090519039 : hd7Var != null ? 553648127 : eve.u0(eve.Z7, this.D0), eve.u0(eve.t8, this.D0)), false);
        }
        if (this.y != null) {
            hd7 hd7Var2 = this.B6;
            if (hd7Var2 != null) {
                int g = hd7Var2.g();
                boolean o = this.B6.o(eve.I.o());
                hd7 hd7Var3 = this.B6;
                u0 = eve.a(0.1f, eve.I.o() ? -0.1f : -0.08f, im2.f(0.4f, g, o ? hd7Var3.k() : hd7Var3.i()));
            } else {
                u0 = eve.u0(eve.ii, this.D0);
            }
            this.y.setColorFilter(pm.U0(this.i6, 1.0f, u0, eve.u0(eve.xj, this.D0)), PorterDuff.Mode.MULTIPLY);
        }
        if (this.L != null) {
            this.L.setColorFilter(pm.U0(this.i6, 1.0f, this.B6 != null ? -1 : eve.u0(eve.ji, this.D0), eve.u0(eve.X5, this.D0)), PorterDuff.Mode.MULTIPLY);
        }
        ks1 ks1Var = this.f;
        if (ks1Var != null) {
            ks1Var.setTextColor(im2.f(this.o2, im2.f(this.i6, this.B6 != null ? -1 : eve.u0(eve.ei, this.D0), eve.u0(eve.xj, this.D0)), -1));
        }
        w80 w80Var = this.d1;
        if (w80Var != null && (x76Var = (x76) w80Var.e) != null) {
            x76Var.invalidate();
        }
        Drawable drawable = this.x;
        if (drawable != null) {
            drawable.setColorFilter(this.B6 == null ? im2.f(this.W1, eve.u0(eve.ad, this.D0), -1) : -1, PorterDuff.Mode.MULTIPLY);
        }
        qw8 qw8Var = this.f0;
        if (qw8Var != null) {
            qw8Var.setColor(this.B6);
        }
        pm.e0(this.a, new dr8(this, (byte) 3));
        as8 as8Var = this.R;
        if (as8Var != null && (ofaVar = as8Var.z0) != null) {
            ofaVar.updateColors();
        }
        as8 as8Var2 = this.R;
        if (as8Var2 != null && (cfaVar = as8Var2.O) != null) {
            cfaVar.p();
        }
        K4();
        j4();
        ls8 ls8Var = this.y0;
        if (ls8Var != null) {
            ls8Var.f(true, true);
        }
        aw8 aw8Var = this.z0;
        if (aw8Var != null) {
            aw8Var.c();
        }
    }

    public final boolean K2() {
        if (this.I2 != null) {
            return getMessagesController().q2(this.I2);
        }
        rd7 messagesController = getMessagesController();
        x8d x8dVar = this.z2;
        messagesController.getClass();
        return rd7.S2(x8dVar);
    }

    public final void K3() {
        ar8 ar8Var = this.d0;
        if (ar8Var != null) {
            if (this.v1) {
                ar8Var.I = (byte) 6;
                return;
            }
            if (this.t1) {
                ar8Var.I = (byte) 5;
                return;
            }
            if (this.v2) {
                ar8Var.I = (byte) 2;
                return;
            }
            if (this.h1 != 0) {
                ar8Var.I = (byte) 0;
                return;
            }
            if (this.i1 != 0) {
                jlb O0 = getMessagesController().O0(Long.valueOf(this.i1));
                if (!lc2.T(O0)) {
                    this.d0.I = (byte) 3;
                    return;
                }
                boolean n0 = lc2.n0(O0);
                ar8 ar8Var2 = this.d0;
                if (n0) {
                    ar8Var2.I = (byte) 3;
                } else if (lc2.c0(O0)) {
                    ar8Var2.I = (byte) 4;
                } else {
                    ar8Var2.I = (byte) 1;
                }
            }
        }
    }

    public final void K4() {
        if (this.s != null) {
            try {
                int u0 = eve.u0(eve.gi, this.D0);
                int u02 = eve.u0(eve.hi, this.D0);
                int u03 = eve.u0(eve.fi, this.D0);
                if (this.B6 != null && eve.d1(u0)) {
                    u0 = eve.a(0.05f, -0.04f, this.B6.c(false));
                    hd7 hd7Var = this.B6;
                    if (hd7Var != null) {
                        int d = hd7Var.d(eve.I.o());
                        u02 = eve.z(eve.I.o(), eve.u0(eve.p6, this.D0), d, u02, d);
                    }
                    u03 = -1;
                }
                p39 p39Var = this.K6;
                p39 p39Var2 = this.s;
                int[] iArr = this.L6;
                if (p39Var == p39Var2 && iArr[0] == u0 && iArr[1] == u02 && iArr[2] == u03) {
                    return;
                }
                this.K6 = p39Var2;
                iArr[0] = u0;
                iArr[1] = u02;
                iArr[2] = u03;
                Drawable mutate = this.fragmentView.getContext().getResources().getDrawable(R.drawable.floating_shadow_profile).mutate();
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                mutate.setColorFilter(new PorterDuffColorFilter(-16777216, mode));
                mm2 mm2Var = new mm2(mutate, eve.g0(pm.M(56.0f), u0, u02), 0, 0);
                int M = pm.M(56.0f);
                int M2 = pm.M(56.0f);
                mm2Var.e = M;
                mm2Var.f = M2;
                this.s.setBackground(mm2Var);
                this.s.setColorFilter(new PorterDuffColorFilter(u03, mode));
            } catch (Exception unused) {
            }
        }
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
    public final void L3(float f) {
        int u0;
        boolean z;
        bu8 bu8Var;
        int i;
        int f2;
        aw8 aw8Var;
        du8 du8Var;
        if (this.actionBar != null) {
            this.glassEngine.g();
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? pm.m : 0);
            this.p2 = f;
            float W1 = pm.W1(f, this.q2);
            this.o2 = W1;
            V1();
            this.b0.setScaleX(this.f2);
            this.b0.setScaleY(this.f2);
            this.b0.setTranslationY(pm.V1((float) Math.ceil(this.e2), 0.0f, W1));
            this.i0.setRoundRadiusForExpand((int) pm.V1(C2(), 0.0f, W1));
            js8 js8Var = this.i0;
            float f3 = this.f2;
            boolean z2 = this.t2;
            js8Var.L = W1;
            js8Var.M = f3;
            js8Var.K = z2;
            ls8 ls8Var = this.y0;
            if (ls8Var != null) {
                ls8Var.setExpandProgress(W1);
            }
            aw8 aw8Var2 = this.z0;
            if (aw8Var2 != null) {
                aw8Var2.setExpandProgress(W1);
            }
            nta ntaVar = this.W;
            if (ntaVar != null) {
                ntaVar.setParentExpanded(W1);
            }
            ar8 ar8Var = this.d0;
            if (ar8Var != null) {
                ar8Var.setParentExpanded(W1);
            }
            N3(W1);
            qw8 qw8Var = this.f0;
            if (qw8Var != null) {
                qw8Var.setParentExpanded(W1);
            }
            zja zjaVar = this.X0;
            if (zjaVar != null) {
                float f4 = 1.0f - W1;
                zjaVar.setAlpha(f4);
                this.X0.setScaleY(f4);
                this.X0.setVisibility(0);
                zja zjaVar2 = this.X0;
                zjaVar2.setClickable(zjaVar2.getAlpha() > 0.5f);
            }
            float Q1 = Q1();
            if (Q1 >= 1.0f) {
                this.i0.setAlpha(1.0f);
            }
            if (!this.t2) {
                F3(Q1, currentActionBarHeight);
            } else if (this.T1 >= s2() && this.l2 < 0.33f) {
                E3();
            }
            tt9 tt9Var = this.O;
            if (tt9Var != null) {
                tt9Var.b(im2.f(W1, eve.u0(eve.b8, this.D0), -1275068417));
            }
            Drawable drawable = this.x;
            if (drawable != null) {
                drawable.setColorFilter(this.B6 != null ? -1 : im2.f(W1, eve.u0(eve.ad, this.D0), -1), PorterDuff.Mode.MULTIPLY);
            }
            k33 k33Var = this.M;
            if (k33Var != null) {
                k33Var.a(W1);
            }
            k33 k33Var2 = this.N;
            if (k33Var2 != null) {
                k33Var2.a(W1);
            }
            k4(W1);
            float f5 = this.h2;
            float f6 = this.j2;
            float O = pm.O(8.0f);
            float O2 = pm.O(this.t2 ? 8.0f : -24.0f);
            float O3 = pm.O(18.0f) - ((FrameLayout.LayoutParams) this.f.getLayoutParams()).leftMargin;
            float f7 = currentActionBarHeight;
            float k2 = (((this.T1 + f7) - k2()) - pm.O(30.0f)) - this.f.getBottom();
            float x = op1.x(O3, f5, 2.0f, O + f5);
            float f8 = this.i2;
            float f9 = 1.0f - W1;
            float f10 = f9 * f9;
            float f11 = f9 * 2.0f * W1;
            float f12 = (x * f11) + (f5 * f10);
            float f13 = W1 * W1;
            float f14 = (O3 * f13) + f12;
            float x2 = (k2 * f13) + (op1.x(k2, f8, 2.0f, O2 + f8) * f11) + (f8 * f10);
            float O4 = pm.O(16.0f) - ((FrameLayout.LayoutParams) this.r.getLayoutParams()).leftMargin;
            float k22 = (((this.T1 + f7) - k2()) - pm.O(10.0f)) - this.r.getBottom();
            float x3 = op1.x(O4, f6, 2.0f, O + f6);
            float f15 = this.k2;
            float f16 = (O4 * f13) + (x3 * f11) + (f6 * f10);
            float x4 = (f13 * k22) + (f11 * op1.x(k22, f15, 2.0f, O2 + f15)) + (f10 * f15);
            float floor = ((float) Math.floor(this.actionBar.getTranslationY() + (((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + (this.actionBar.getOccupyStatusBar() ? pm.m : 0)) - (pm.p * 21.0f)))) + pm.M(1.3f);
            float O5 = pm.O(22.7f) + floor;
            this.f.setTranslationX(f14);
            this.f.setTranslationY(Math.max(floor, x2));
            this.r.setTranslationX(u2(f16, Math.min(1.0f, Q1) * this.R6));
            this.r.setTranslationY(v2(Math.max(O5, x4)));
            e4();
            x4();
            Object tag = this.r.getTag();
            if (tag instanceof Integer) {
                Integer num = (Integer) tag;
                u0 = eve.u0(num.intValue(), this.D0);
                if (num.intValue() == eve.ki) {
                    z = true;
                    this.r.setTextColor(im2.f(W1, N1(u0, Boolean.valueOf(z)), -1275068417));
                    if (this.T1 > s2()) {
                        this.f.setPivotY(pm.Y1(W1, 0, r4.getMeasuredHeight()));
                        float f17 = (0.12f * Q1) + 1.0f;
                        this.f.setScaleX(pm.V1(f17, 1.38f, W1));
                        this.f.setScaleY(pm.V1(f17, 1.38f, W1));
                    }
                    l3(0, Math.min(1.0f, Q1), true);
                    bu8Var = this.U6;
                    if (bu8Var != null) {
                        bu8Var.a(im2.f(this.o2, eve.q1(0.5f, eve.a(0.18f, -0.1f, this.f1)), 603979775));
                    }
                    ks1 ks1Var = this.f;
                    if (this.B6 == null) {
                        f2 = -1;
                        i = -1;
                    } else {
                        i = -1;
                        f2 = im2.f(this.o2, eve.u0(eve.ei, this.D0), -1);
                    }
                    ks1Var.setTextColor(f2);
                    this.actionBar.M(this.B6 == null ? i : im2.f(W1, eve.u0(eve.p8, this.D0), i), false);
                    this.actionBar.setMenuOffsetSuppressed(true);
                    this.i0.setForegroundAlpha(W1);
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b0.getLayoutParams();
                    layoutParams.width = (int) pm.V1(pm.O(100.0f), this.a.getMeasuredWidth() / this.f2, W1);
                    layoutParams.height = (int) pm.V1(pm.O(100.0f), (this.T1 + f7) / this.f2, W1);
                    j2();
                    this.b0.requestLayout();
                    aw8Var = this.z0;
                    if (aw8Var != null) {
                        aw8Var.setExpandProgress(W1);
                    }
                    h4();
                    du8Var = this.g1;
                    if (du8Var == null && du8Var.O) {
                        du8Var.invalidate();
                        return;
                    }
                }
            } else {
                u0 = eve.u0(eve.v8, this.D0);
            }
            z = false;
            this.r.setTextColor(im2.f(W1, N1(u0, Boolean.valueOf(z)), -1275068417));
            if (this.T1 > s2()) {
            }
            l3(0, Math.min(1.0f, Q1), true);
            bu8Var = this.U6;
            if (bu8Var != null) {
            }
            ks1 ks1Var2 = this.f;
            if (this.B6 == null) {
            }
            ks1Var2.setTextColor(f2);
            this.actionBar.M(this.B6 == null ? i : im2.f(W1, eve.u0(eve.p8, this.D0), i), false);
            this.actionBar.setMenuOffsetSuppressed(true);
            this.i0.setForegroundAlpha(W1);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.b0.getLayoutParams();
            layoutParams2.width = (int) pm.V1(pm.O(100.0f), this.a.getMeasuredWidth() / this.f2, W1);
            layoutParams2.height = (int) pm.V1(pm.O(100.0f), (this.T1 + f7) / this.f2, W1);
            j2();
            this.b0.requestLayout();
            aw8Var = this.z0;
            if (aw8Var != null) {
            }
            h4();
            du8Var = this.g1;
            if (du8Var == null) {
            }
        }
    }

    @Override // ip5
    public final void M(float f) {
        vd5 vd5Var = this.k0;
        if (vd5Var == null) {
            return;
        }
        vd5Var.setProgress(f);
        this.r0.O(this.O2, f);
    }

    public final void M1() {
        org.telegram.ui.ActionBar.a aVar;
        if (this.R == null || (aVar = this.actionBar) == null) {
            return;
        }
        int i = aVar.getOccupyStatusBar() ? pm.m : 0;
        int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i;
        int[] iArr = yga.i2;
        int B = tm6.B(6.666f, wh0.h(currentActionBarHeight - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()), currentActionBarHeight);
        int g = wh0.g(i) + currentActionBarHeight + B;
        this.m6 = g;
        this.R.p1(B, g, wh0.g(this.e7), this.e7 + this.c7);
        if (!this.P5) {
            currentActionBarHeight += pm.M(44.0f);
        }
        this.n6 = currentActionBarHeight;
        r4();
        U1();
    }

    public final boolean M2(x72 x72Var) {
        yy1 yy1Var = this.v5;
        if (((yy1Var instanceof ku1) && !((ku1) yy1Var).B4) || !(x72Var.getSubtitleTextView() instanceof nka)) {
            return false;
        }
        return !TextUtils.equals(((nka) x72Var.getSubtitleTextView()).getText() != null ? r3.toString() : null, this.r.getText() != null ? this.r.getText().toString() : null);
    }

    @Override // ip5
    public final void N(qzb qzbVar, qzb qzbVar2, double d, String str, qnc qncVar, qnc qncVar2, boolean z, hbd hbdVar) {
        pm.h3(new ni1((org.telegram.ui.ActionBar.e) this, qzbVar, qzbVar2, hbdVar, qncVar2, qncVar, d, str, (byte) 5));
    }

    public final int N1(int i, Boolean bool) {
        if (this.B6 == null) {
            return i;
        }
        int u0 = eve.u0(eve.m8, this.D0);
        int f = im2.f(0.5f, this.B6.m(eve.I.o()), this.B6.n(eve.I.o()));
        if (eve.d1(u0)) {
            return eve.z(eve.I.o(), u0, f, i, (bool == null || bool.booleanValue()) ? f : eve.q1(0.7f, f));
        }
        return (bool == null || bool.booleanValue()) ? f : eve.a(-0.2f, 0.2f, eve.q1(0.7f, f));
    }

    public final boolean N2() {
        return (this.u0 == null || this.v1) ? false : true;
    }

    public final void N3(float f) {
        this.b6 = f;
        ju8 ju8Var = this.a6;
        if (ju8Var != null) {
            ju8Var.c(f);
        }
        t4();
    }

    public final void O1() {
        int f;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar == null || this.f == null || this.g1 == null || this.W0 == null || this.T0 == null || this.U0 == null || this.V0 == null || this.s0 == null) {
            return;
        }
        Float valueOf = Float.valueOf(this.i6);
        ns8 ns8Var = this.k6;
        ns8Var.getClass();
        ns8Var.a(aVar, valueOf);
        if (this.i6 > 0.0f || this.o2 <= 0.0f) {
            return;
        }
        ks1 ks1Var = this.f;
        int i = -1;
        if (this.B6 != null) {
            f = -1;
        } else {
            f = im2.f(this.o2, eve.u0(eve.ei, this.D0), -1);
        }
        ks1Var.setTextColor(f);
        org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
        if (this.B6 == null) {
            i = im2.f(this.o2, eve.u0(eve.p8, this.D0), -1);
        }
        aVar2.M(i, false);
    }

    public final void O3(nlb nlbVar) {
        nlb nlbVar2;
        nlb nlbVar3;
        this.y2 = nlbVar;
        if (nlbVar != null) {
            long j = nlbVar.migrated_from_chat_id;
            if (j != 0 && this.p1 == 0) {
                this.p1 = -j;
                getMediaDataController().h0(this.p1, this.classGuid, this.j1);
            }
        }
        as8 as8Var = this.R;
        if (as8Var != null) {
            as8Var.setChatInfo(this.y2);
        }
        ja5 ja5Var = this.r0;
        if (ja5Var != null && !this.t1) {
            ja5Var.setChatInfo(this.y2);
        }
        ls8 ls8Var = this.y0;
        if (ls8Var != null && (nlbVar3 = this.y2) != null) {
            ls8Var.setStories(nlbVar3.stories);
        }
        aw8 aw8Var = this.z0;
        if (aw8Var != null) {
            aw8Var.c();
        }
        js8 js8Var = this.i0;
        if (js8Var != null) {
            js8Var.setHasStories(j3());
        }
        h2();
        if (this.i1 != 0) {
            boolean z = i21.a;
            boolean z2 = (getMessagesController().S3() || (nlbVar2 = this.y2) == null || !nlbVar2.stargifts_available) ? false : true;
            this.W0.R(38, z2);
            ar8 ar8Var = this.d0;
            if (ar8Var != null) {
                ar8Var.o(3, z2);
            }
        }
    }

    public final void P1() {
        if (this.r6 != null) {
            ValueAnimator valueAnimator = this.n2;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.n2.cancel();
            }
            float l = Utilities.l(this.T1 / this.I1);
            if (l > 0.0f) {
                float f = (l - 0.5f) / 0.5f;
                float translationY = this.actionBar.getTranslationY() + (((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + (this.actionBar.getOccupyStatusBar() ? pm.m : 0)) - pm.M(21.0f));
                this.f2 = pm.V1(0.42f, this.r6[0], l);
                this.d2 = pm.V1(this.y6, this.r6[1], l);
                this.e2 = pm.V1(translationY, this.r6[2], l);
                this.g2 = pm.V1(this.r6[11], 0.0f, l);
                this.b0.setScaleX(this.f2);
                this.b0.setScaleY(this.f2);
                this.b0.setTranslationX(this.d2);
                this.b0.setTranslationY(this.e2);
                nta ntaVar = this.W;
                if (ntaVar != null) {
                    ntaVar.setAlpha(l);
                }
                this.i0.setAlpha(1.0f);
                this.b0.setAlpha(1.0f);
                ls8 ls8Var = this.y0;
                if (ls8Var != null) {
                    ls8Var.invalidate();
                }
                aw8 aw8Var = this.z0;
                if (aw8Var != null) {
                    aw8Var.r = pm.V1(0.0f, this.r6[4], f);
                    this.z0.s = pm.V1(0.0f, this.r6[5], l);
                    aw8 aw8Var2 = this.z0;
                    aw8Var2.w = true;
                    aw8Var2.invalidate();
                }
                bu8 bu8Var = this.U6;
                if (bu8Var != null) {
                    bu8Var.setAlpha((int) pm.V1(0.0f, this.r6[6], l));
                }
                float M = (((this.f2 * 100.0f) / 42.0f) * pm.M(42.0f)) - pm.M(42.0f);
                this.l0.setTranslationX(this.b0.getX() + pm.M(16.0f) + M);
                this.l0.setTranslationY(this.b0.getY() + pm.M(-10.0f) + M);
                this.m0.setTranslationX(this.b0.getX() + pm.M(28.0f) + M);
                this.m0.setTranslationY(this.b0.getY() + pm.M(26.5f) + M);
                this.n0.setTranslationX(this.b0.getX() + pm.M(28.0f) + M);
                this.n0.setTranslationY(this.b0.getY() + pm.M(24.0f) + M);
                this.o0.setTranslationX(this.b0.getX() + pm.M(28.0f) + M);
                this.o0.setTranslationY(this.b0.getY() + pm.M(24.0f) + M);
                float V1 = pm.V1(y2(0), this.r6[7], l);
                float floor = ((float) Math.floor(this.actionBar.getTranslationY() + (((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + (this.actionBar.getOccupyStatusBar() ? pm.m : 0)) - (pm.p * 21.0f)))) + pm.M(1.3f);
                float O = pm.O(22.7f) + floor;
                this.i2 = pm.V1(floor, this.r6[8], l);
                this.k2 = pm.V1(O, this.r6[9], l);
                float M2 = (this.y6 - pm.M(109.0f)) + pm.M(48.0f);
                float V12 = pm.V1(z2(M2, 0, this.f), this.r6[12], l);
                float V13 = pm.V1(z2(M2 + this.D5, 1, this.r) - this.D5, this.r6[13], l);
                this.f.setTranslationX(V12);
                this.f.setTranslationY(this.i2);
                this.r.setTranslationX(this.D5 + V13);
                this.r.setTranslationY(this.k2);
                this.h2 = V12;
                this.j2 = V13;
                this.f.setScaleX(V1);
                this.f.setScaleY(V1);
                float V14 = pm.V1(y2(1), 1.0f, l);
                this.r.setScaleX(V14);
                this.r.setScaleY(V14);
                this.r.setTranslationY(((1.0f - l) * x2()) + this.k2);
                h4();
                n4(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? pm.m : 0));
                l3((int) this.r6[10], l, true);
                ar8 ar8Var = this.d0;
                if (ar8Var != null) {
                    ar8Var.setAlpha(pm.V1(0.0f, this.r6[3], f));
                }
            }
        }
    }

    public final void P2() {
        boolean z;
        dsb dsbVar;
        if (this.e0 == null) {
            if (MediaController.x().U0 != null && MediaController.x().U0.a == this.currentAccount && MediaController.x().U0.b == a()) {
                this.e0 = MediaController.x().U0;
            } else {
                md7 md7Var = new md7(this.currentAccount, a());
                this.e0 = md7Var;
                x8d x8dVar = this.z2;
                if (x8dVar != null && (dsbVar = x8dVar.saved_music) != null) {
                    ArrayList arrayList = md7Var.c;
                    arrayList.clear();
                    md7Var.b();
                    arrayList.add(0, md7Var.d(dsbVar));
                }
            }
        }
        if (this.e0.c.isEmpty()) {
            return;
        }
        if (MediaController.x().U0 == this.e0 && MediaController.x().H((n57) this.e0.c.get(0))) {
            z = true;
        } else {
            MediaController.x().j();
            z = false;
        }
        MediaController.x().U0 = this.e0;
        MediaController.x().V0.clear();
        MediaController.x().V0.addAll(this.e0.c);
        if (!z) {
            MediaController.x().Q((n57) this.e0.c.get(0));
        }
        showDialog(new d40(getParentActivity(), this.D0));
    }

    public final void P3(ztb ztbVar) {
        ztb ztbVar2;
        if (this.c0 == null || (ztbVar2 = this.Z6) == ztbVar) {
            return;
        }
        if (ztbVar2 == null || ztbVar == null || ztbVar2.collectible_id != ztbVar.collectible_id) {
            this.Z6 = ztbVar;
            yh5 yh5Var = this.W6;
            byte b = 1;
            if (yh5Var != null) {
                yh5Var.f(true);
            }
            if (ztbVar == null || TextUtils.isEmpty(ztbVar.slug)) {
                return;
            }
            this.Y6 = null;
            this.W6 = new yh5(getParentActivity(), 3);
            this.X6 = eve.s(ztbVar.center_color | (-16777216), eve.q1(0.5f, ztbVar.pattern_color | (-16777216)));
            this.W6.setPadding(pm.M(4.0f), 0, pm.M(4.0f), pm.M(2.0f));
            this.W6.k(eve.q1(0.5f, ztbVar.text_color | (-16777216)));
            this.c0.addView(this.W6, f2i.c(24.0f, -1));
            this.W6.x(9.33f);
            yh5 yh5Var2 = this.W6;
            Typeface o = pm.o();
            yh5Var2.L.x(o);
            yh5Var2.N.setTypeface(o);
            this.W6.v(ztbVar.title);
            yh5 yh5Var3 = this.W6;
            yh5Var3.d = -1L;
            yh5Var3.o(5.66f, 2.66f, 5.66f, 2.66f);
            yh5 yh5Var4 = this.W6;
            yh5Var4.getClass();
            yh5Var4.H = pm.O(4.0f);
            yh5Var4.I = pm.O(2.66f);
            this.W6.t();
            this.W6.s(16.0f);
            this.W6.y();
            this.W6.setOnClickListener(new qr8(this, ztbVar.slug, b));
            if (this.T1 < pm.M(82.0f)) {
                this.Y6 = Boolean.FALSE;
                this.W6.setAlpha(0.0f);
            }
            h4();
            yh5 yh5Var5 = this.W6;
            Objects.requireNonNull(yh5Var5);
            pm.i3(new qi(yh5Var5, (byte) 7), 6000L);
        }
    }

    @Override // zfa
    public final void Q() {
        H3(false);
    }

    public final float Q1() {
        return Utilities.l((this.T1 - k2()) / s2());
    }

    public final void Q2(float f, float f2, int i) {
        byte b = 1;
        byte b2 = 0;
        switch (i) {
            case 0:
                boolean z = this.t1;
                if (!z) {
                    if (this.h1 == 0) {
                        if (this.i1 != 0) {
                            if (!lc2.c0(getMessagesController().O0(Long.valueOf(this.i1)))) {
                                if (!i2()) {
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", this.i1);
                                    if (getMessagesController().C(bundle, this, null, null)) {
                                        presentFragment(new ku1(bundle), false);
                                        break;
                                    }
                                }
                            } else {
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", this.i1);
                                if (getMessagesController().C(bundle2, this, null, null)) {
                                    presentFragment(new ku1(bundle2), false);
                                    break;
                                }
                            }
                        }
                    } else {
                        y3();
                        break;
                    }
                } else if (z) {
                    i2();
                    break;
                }
                break;
            case 1:
                r3(this.d0, f, f2, true);
                break;
            case 2:
                z3();
                break;
            case 3:
                p3();
                break;
            case 4:
                s3();
                break;
            case 5:
            case 10:
            case 11:
                o3(false);
                break;
            case 6:
                o3(true);
                break;
            case 7:
                q3(true);
                break;
            case 8:
                ic9.B0(a(), this);
                break;
            case 9:
                h3(false);
                break;
            case 12:
                getMessagesController().d4.edit().putBoolean("story_keep", true).apply();
                bf bfVar = new bf(3, this.D0, getParentActivity());
                bfVar.r(200L);
                rd7.w1(this.currentAccount).S1().j(a(), new m55((Object) this, (Object) bfVar, (byte) 25), true, this.D0);
                break;
            case 13:
                n3(true);
                break;
            case 14:
                u3();
                break;
            case 15:
                w8d f3 = getUserConfig().f();
                if (f3 != null) {
                    uv5 K = uv5.K(this, this.d0);
                    K.w = false;
                    K.i = (byte) 3;
                    K.b(R.drawable.msg_qrcode, md6.M0(2131746031, null), new i76(this, (byte) 28), false);
                    K.b(R.drawable.msg_copy, md6.M0(2131746209, null), new yr8(f3, b2), false);
                    K.b(R.drawable.msg_edit, md6.M0(2131746151, null), new pua(this, b), false);
                    K.o0 = true;
                    K.d0(f - pm.M(8.0f), this.d0.getMeasuredHeight() - pm.M(16.0f));
                    K.c0();
                    break;
                }
                break;
            case 16:
                presentFragment(new UserInfoActivity());
                break;
            case 17:
                presentFragment(new xaa(null));
                break;
        }
    }

    public final void Q3(boolean z) {
        Drawable s = this.i0.getImageReceiver().s();
        String str = null;
        if (s instanceof pkf) {
            this.i0.w(null, null, s);
            return;
        }
        if (s instanceof tn) {
            tn tnVar = (tn) s;
            this.i0.w(null, null, tnVar);
            if (z) {
                tnVar.f(this.i0);
                return;
            }
            return;
        }
        vo5 D = this.r0.D(0);
        if (D != null && D.p == 2) {
            str = "avatar";
        }
        this.i0.w(D, str, s);
    }

    public final void R1() {
        this.e2 = this.actionBar.getTranslationY() + ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? pm.m : 0)) - pm.M(21.0f));
        this.f2 = 1.38f;
        this.g2 = 0.0f;
        j2();
        E3();
        l3(0, 1.0f, true);
        this.h2 = (this.a.getMeasuredWidth() / 2.0f) - (((this.f.getExactWidth() * 1.12f) * 0.5f) + ((FrameLayout.LayoutParams) this.f.getLayoutParams()).leftMargin);
        this.j2 = (this.a.getMeasuredWidth() / 2.0f) - ((this.r.getExactWidth() * 0.5f) + (((FrameLayout.LayoutParams) this.r.getLayoutParams()).leftMargin + (this.E5 ? 0 : this.r.getPaddingLeft())));
        this.R6 = this.E5 ? 0.0f : this.r.getPaddingLeft();
        if (this.M1 != 2) {
            this.y0.setAlpha(1.0f);
        }
        this.b0.setAlpha(1.0f);
        this.i0.setAlpha(1.0f);
    }

    public final /* synthetic */ void R2(Context context, long j, opb opbVar) {
        int i = this.currentAccount;
        if (opbVar == null) {
            gh1.R0(context, i, this.z2.starref_program, getUserConfig().e(), this.D0, false);
        } else {
            gh1.S0(context, i, opbVar, j, this.D0);
        }
    }

    public final void S2(Boolean bool) {
        long j = this.h1;
        if (j == 0) {
            long j2 = this.i1;
            j = j2 != 0 ? -j2 : this.l1;
        }
        long j3 = j;
        boolean booleanValue = bool.booleanValue();
        int i = this.currentAccount;
        if (booleanValue) {
            rd7.w1(i).U(this.o5, j3);
        } else {
            rd7.w1(i).g0(this.o5, this.n5, j3);
        }
        this.n5 = 0;
        w4(false, false);
        e31 e31Var = new e31(getParentActivity(), this.D0);
        e31Var.h(R.raw.chats_infotip, new String[0]);
        e31Var.b.setText(md6.M0(2131745935, null));
        d41.b0(this).b(e31Var, 1500).j();
    }

    public final void T1() {
        z89 z89Var;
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
                cs8 cs8Var = this.a;
                View I = cs8Var.I(view);
                z89Var = (k79) (I != null ? cs8Var.W(I) : null);
            }
            int top = view == null ? 0 : view.getTop();
            int i2 = (top < 0 || (z89Var != null ? z89Var.b() : -1) != 0) ? 0 : top;
            float a = view == null ? 1.0f : s3i.a((-top) / pm.M(12.0f), 0.0f, 1.0f);
            if (this.d6 != a) {
                this.d6 = a;
                s4();
            }
            byte b = 1;
            boolean z = this.u0 == null && this.actionBar.r0;
            int i3 = this.V4;
            if (i3 != -1 && !z) {
                k79 k79Var = (k79) this.a.N(i3);
                z = k79Var != null && k79Var.a.getTop() <= 0;
            }
            if (this.j6 != z) {
                this.j6 = z;
                U1();
                AnimatorSet animatorSet = this.g6;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                AnimatorSet animatorSet2 = this.h6;
                if (animatorSet2 != null) {
                    animatorSet2.cancel();
                }
                u4(true);
                A4();
                F4(false);
                ArrayList arrayList = new ArrayList();
                arrayList.add(ObjectAnimator.ofFloat(this.actionBar, this.k6, z ? 1.0f : 0.0f));
                this.R.z0.setOpen(z);
                if (z) {
                    arrayList.add(ObjectAnimator.ofFloat(this, this.y5, 0.0f));
                }
                if (this.y0 != null || this.z0 != null) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.addUpdateListener(new hr8(this, (byte) 2));
                    arrayList.add(ofFloat);
                }
                W1();
                AnimatorSet animatorSet3 = new AnimatorSet();
                this.g6 = animatorSet3;
                animatorSet3.playTogether(arrayList);
                this.g6.setInterpolator(q33.f);
                this.g6.addListener(new ms8(this, b));
                this.g6.setDuration(150L);
                this.g6.start();
                jq7.e().k(jq7.A4, Boolean.TRUE);
            }
            float f = i2;
            if (this.T1 == f || this.K1) {
                return;
            }
            this.T1 = f;
            this.g1.invalidate();
            if (this.M1 != 0) {
                this.P1 = this.T1 > ((float) k2());
            }
            k3(true);
        }
    }

    public final void T2(gg2[] gg2VarArr) {
        cee ceeVar = new cee();
        ceeVar.peer = getMessagesController().n1(this.o5);
        ceeVar.id = this.n5;
        ceeVar.reaction_peer = getMessagesController().n1(this.h1);
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(ceeVar, new gf1((byte) 6));
        gg2 gg2Var = gg2VarArr[0];
        if (gg2Var != null && gg2Var.b()) {
            getMessagesController().e0(-this.o5, getMessagesController().b2(Long.valueOf(this.h1)));
        }
        this.n5 = 0;
        w4(false, false);
        d41.b0(this).E(this.D0).j();
    }

    public final void T3(cm cmVar) {
        if (this.x5 == cmVar) {
            return;
        }
        this.x5 = cmVar;
        pm.e0(this.a, new dr8(this, (byte) 1));
    }

    public final void U1() {
        as8 as8Var = this.R;
        if (as8Var != null) {
            as8Var.setPagesVisibleOverscanTop((this.j6 || this.i6 > 0.0f) ? ConnectionsManager.DEFAULT_DATACENTER_ID : 0);
        }
    }

    public final void U2(Context context, long j, View view, int i, float f, float f2) {
        w8d b2;
        qt8 qt8Var;
        if (getParentActivity() != null) {
            this.a.I0();
            byte b = 3;
            byte b3 = 0;
            if (i >= this.q4 && i < this.r4) {
                oc E0 = getMessagesController().E0();
                int i2 = i - this.q4;
                dgd dgdVar = (dgd) E0.h;
                if (dgdVar == null || i2 >= dgdVar.keys.size()) {
                    return;
                }
                String str = ((dgd) E0.h).keys.get(i2).provider;
                if (TextUtils.equals(str, ((dgd) E0.h).active_provider)) {
                    return;
                }
                dgd dgdVar2 = (dgd) E0.h;
                if (dgdVar2 != null) {
                    dgdVar2.active_provider = str;
                    E0.i();
                }
                a0e a0eVar = new a0e();
                a0eVar.provider = str;
                ConnectionsManager.getInstance(E0.a).sendRequestTyped(a0eVar, new mc(b3), new nc(E0, b));
                return;
            }
            if (i == this.s4) {
                w3();
                return;
            }
            if (i == this.W3) {
                w8d b22 = getMessagesController().b2(Long.valueOf(this.h1));
                x8d x8dVar = this.z2;
                if (x8dVar != null && x8dVar.starref_program != null) {
                    long e = getUserConfig().e();
                    nu0.g(this.currentAccount).f(getParentActivity(), e, this.h1, new rbf((Object) this, (Object) context, e, (byte) 7));
                    return;
                } else {
                    if (b22 == null || !b22.bot_can_edit) {
                        return;
                    }
                    presentFragment(new fc(this.h1));
                    return;
                }
            }
            if (i == this.U3) {
                boolean z = !getMessagesController().t2(j, this.j1, null);
                getNotificationsController().L(j, this.j1, z);
                d41.A(this, z, null).j();
                m4();
                int i3 = this.U3;
                if (i3 < 0 || (qt8Var = this.d) == null) {
                    return;
                }
                qt8Var.g(i3);
                return;
            }
            if (i == this.d4) {
                w8d b23 = getMessagesController().b2(Long.valueOf(this.h1));
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", b23.id);
                bundle.putBoolean("addContact", true);
                bundle.putString("phone", this.r5);
                bundle.putString("first_name_card", this.s5);
                bundle.putString("last_name_card", this.t5);
                pt2 pt2Var = new pt2(bundle, this.D0);
                pt2Var.S = new wr8(this, b23);
                presentFragment(pt2Var);
                return;
            }
            byte b4 = 2;
            if (i == this.a4) {
                TextView textView = (TextView) sk.f0(getParentActivity(), md6.M0(2131751431, null), md6.M0(2131751515, null), md6.M0(2131751514, null), md6.M0(2131751521, null), new dr8(this, b4), this.D0, false).d(-1);
                if (textView != null) {
                    fwe.X(textView, eve.k7, null);
                    return;
                }
                return;
            }
            if (i == this.b4) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.D0, getParentActivity());
                String M0 = md6.M0(2131745740, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = md6.M0(2131745761, null);
                jlb O0 = getMessagesController().O0(Long.valueOf(-this.o5));
                gg2[] gg2VarArr = new gg2[1];
                if (O0 != null && lc2.w(2, O0)) {
                    LinearLayout linearLayout = new LinearLayout(getParentActivity());
                    linearLayout.setOrientation(1);
                    gg2 gg2Var = new gg2(1, this.D0, getParentActivity());
                    gg2VarArr[0] = gg2Var;
                    gg2Var.setBackgroundDrawable(eve.L0(false));
                    gg2VarArr[0].e(md6.M0(2131753681, null), "", true, false, false);
                    gg2VarArr[0].setPadding(md6.a0 ? pm.M(16.0f) : pm.M(8.0f), 0, md6.a0 ? pm.M(8.0f) : pm.M(16.0f), 0);
                    linearLayout.addView(gg2VarArr[0], f2i.o(-1, -2));
                    gg2VarArr[0].setOnClickListener(new cg(gg2VarArr, (byte) 4));
                    alertDialog$Builder.n(linearLayout);
                }
                alertDialog$Builder.j(md6.M0(2131745759, null), new n78((Object) this, (Object) gg2VarArr, (byte) 17));
                alertDialog$Builder.g(md6.M0(2131752532, null), new r28((byte) 14));
                TextView textView2 = (TextView) alertDialog$Builder.o().d(-1);
                if (textView2 != null) {
                    fwe.X(textView2, eve.k7, null);
                    return;
                }
                return;
            }
            if (i == this.C4) {
                Bundle bundle2 = new Bundle();
                bundle2.putInt("chat_id", (int) (this.l1 & 4294967295L));
                presentFragment(new ln5(bundle2));
                return;
            }
            if (i == this.B4) {
                showDialog(sk.S(getParentActivity(), this.H2, this.D0).a);
                return;
            }
            if (i == this.R3) {
                r3(view, f, f2, false);
                return;
            }
            if (i == this.W4) {
                getMessagesController().y5(null, this.h1);
                if (d41.a(this)) {
                    d41.d(this, false).j();
                    return;
                }
                return;
            }
            if (i == this.e4) {
                r3h.a(this, this.currentAccount, getMessagesController().b2(Long.valueOf(this.h1)));
                return;
            }
            if (i == this.g4) {
                try {
                    this.actionBar.getActionBarMenuOnItemClick().b(9);
                    return;
                } catch (Exception e2) {
                    xc4.g(e2, true);
                    return;
                }
            }
            if (i == this.Y3) {
                u3();
                return;
            }
            if (i == this.Z3) {
                ic9.B0(a(), this);
                return;
            }
            if (i >= this.F4 && i < this.G4) {
                boolean isEmpty = this.G2.isEmpty();
                nlb nlbVar = this.y2;
                n(!isEmpty ? nlbVar.participants.participants.get(((Integer) this.G2.get(i - this.F4)).intValue()) : nlbVar.participants.participants.get(i - this.F4), false, false, view);
                return;
            }
            if (i == this.H4) {
                v3();
                return;
            }
            if (i == this.P3) {
                D3(f, f2, i, view);
                return;
            }
            if (i == this.w4) {
                if (this.I2 != null) {
                    showDialog(new jo2(this, this.I2.linked_community_id, null, null));
                    return;
                } else {
                    if (this.h1 == 0 || (b2 = getMessagesController().b2(Long.valueOf(this.h1))) == null) {
                        return;
                    }
                    showDialog(new jo2(this, b2.linked_community_id, null, null));
                    return;
                }
            }
            if (i == this.M3) {
                if (this.y2.location instanceof zkb) {
                    qe6 qe6Var = new qe6(5);
                    long j2 = this.i1;
                    zkb zkbVar = (zkb) this.y2.location;
                    qe6Var.p0 = -j2;
                    qe6Var.K0 = zkbVar;
                    presentFragment(qe6Var);
                    return;
                }
                return;
            }
            if (i == this.X4) {
                q3(false);
                return;
            }
            if (i == this.I4) {
                Bundle bundle3 = new Bundle();
                bundle3.putLong("chat_id", this.i1);
                bundle3.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                nf2 nf2Var = new nf2(bundle3);
                nf2Var.J0(this.y2);
                presentFragment(nf2Var);
                return;
            }
            if (i == this.J4) {
                presentFragment(new sv0(this.i1));
                return;
            }
            if (i == this.K4) {
                Bundle bundle4 = new Bundle();
                bundle4.putLong("chat_id", this.i1);
                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                nf2 nf2Var2 = new nf2(bundle4);
                nf2Var2.J0(this.y2);
                presentFragment(nf2Var2);
                return;
            }
            if (i == this.L4) {
                this.V0.performClick();
                return;
            }
            if (i == this.M4) {
                presentFragment(new du0(0, this.h1));
                return;
            }
            if (i == this.N4) {
                presentFragment(new du0(1, this.h1));
                return;
            }
            if (i == this.O4) {
                Bundle bundle5 = new Bundle();
                bundle5.putLong("chat_id", this.i1);
                bundle5.putBoolean("start_from_monetization", true);
                presentFragment(new tza(bundle5));
                return;
            }
            if (i == this.R4) {
                Bundle bundle6 = new Bundle();
                bundle6.putLong("chat_id", this.i1);
                bundle6.putInt(TeXSymbolParser.TYPE_ATTR, 0);
                nf2 nf2Var3 = new nf2(bundle6);
                nf2Var3.J0(this.y2);
                presentFragment(nf2Var3);
                return;
            }
            if (i == this.j3) {
                presentFragment(new NotificationsSettingsActivity());
                return;
            }
            if (i == this.l3) {
                PrivacySettingsActivity privacySettingsActivity = new PrivacySettingsActivity();
                oed oedVar = this.L2;
                privacySettingsActivity.d = oedVar;
                if (oedVar != null) {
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
                presentFragment(new x96());
                return;
            }
            if (i == this.r3) {
                presentFragment(new SessionsActivity(0));
                return;
            }
            if (i == this.u3) {
                showDialog(sk.R(this, this.D0));
                return;
            }
            if (i == this.v3) {
                i4h.u(getParentActivity(), md6.M0(2131743591, null));
                return;
            }
            if (i == this.w3) {
                i4h.u(getParentActivity(), md6.M0(2131746314, null));
                return;
            }
            if (i == this.z3) {
                J3(getParentActivity(), false);
                return;
            }
            if (i == this.A3) {
                J3(getParentActivity(), true);
                return;
            }
            if (i == this.B3) {
                xc4.a();
                return;
            }
            if (i == this.C3) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, this.D0, getParentActivity());
                    String M02 = md6.M0(2131754073, null);
                    bf bfVar2 = alertDialog$Builder2.a;
                    bfVar2.X = M02;
                    bfVar2.V = md6.M0(R.string.AppName, null);
                    alertDialog$Builder2.j(md6.M0(2131747363, null), new br8(this, b4));
                    alertDialog$Builder2.g(md6.M0(2131752532, null), null);
                    showDialog(bfVar2);
                    return;
                }
                return;
            }
            if (i == this.k3) {
                presentFragment(new LanguageSelectActivity());
                return;
            }
            if (i == this.Z2) {
                presentFragment(new sf1(null));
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
                u3();
                return;
            }
            if (i == this.i4) {
                presentFragment(new PremiumPreviewFragment(0, "settings"));
                return;
            }
            if (i == this.j4) {
                presentFragment(new oxa());
                return;
            }
            if (i == this.k4) {
                presentFragment(new epe());
                return;
            }
            if (i == this.l4) {
                presentFragment(new PremiumPreviewFragment(1, "settings"));
                return;
            }
            if (i == this.m4) {
                mz4.c1(false, el0.a(this.currentAccount).b());
                return;
            }
            if (i == this.botPermissionLocation) {
                ds0 ds0Var = this.w2;
                if (ds0Var != null) {
                    ds0Var.k(!ds0Var.f(), new xo8(this, view, (byte) 10));
                    return;
                }
                return;
            }
            if (i == this.botPermissionBiometry) {
                fq0 fq0Var = this.x2;
                if (fq0Var != null) {
                    boolean z2 = !fq0Var.e;
                    fq0Var.f = true;
                    fq0Var.e = z2;
                    fq0Var.i();
                    ((wre) view).setChecked(this.x2.e);
                    return;
                }
                return;
            }
            if (i == this.botPermissionEmojiStatus) {
                wre wreVar = (wre) view;
                wreVar.setChecked(!wreVar.d());
                if (this.z4 > 0) {
                    getConnectionsManager().cancelRequest(this.z4, true);
                }
                z1e z1eVar = new z1e();
                z1eVar.bot = getMessagesController().s1(this.h1);
                boolean d = wreVar.d();
                z1eVar.enabled = d;
                x8d x8dVar2 = this.z2;
                if (x8dVar2 != null) {
                    x8dVar2.bot_can_manage_emoji_status = d;
                }
                int sendRequest = getConnectionsManager().sendRequest(z1eVar, new c87(this, r1, (byte) 16));
                this.z4 = sendRequest;
                int[] iArr = {sendRequest};
                return;
            }
            if (i == this.S3) {
                this.Z4 = !this.Z4;
                G3();
                view.requestLayout();
                this.d.g(this.S3);
                int i4 = this.F6;
                if (i4 >= 0) {
                    this.c.g1(i4, this.G6 - this.a.getPaddingTop());
                    return;
                }
                return;
            }
            if (i == this.T3) {
                A3(false);
                return;
            }
            if (i == this.U2) {
                if (this.z2 != null) {
                    Bundle bundle7 = new Bundle();
                    bundle7.putLong("chat_id", this.z2.personal_channel_id);
                    presentFragment(new ku1(bundle7));
                    return;
                }
                return;
            }
            if (i != this.Y2) {
                if (i == this.L3) {
                    e2(i, view);
                    return;
                } else {
                    D3(f, f2, i, view);
                    return;
                }
            }
            gu8 gu8Var = this.V6;
            if ((gu8Var == null || !gu8Var.a()) && !f2(i, view)) {
                gse gseVar = (gse) view;
                if (gseVar.d.getDrawable() != null) {
                    t3(gseVar.getImageView());
                }
            }
        }
    }

    public final void U3(CharSequence charSequence) {
        this.o6 = charSequence;
        A4();
    }

    @Override // ip5
    public final void V(boolean z, boolean z2) {
        vd5 vd5Var = this.k0;
        if (vd5Var == null) {
            return;
        }
        vd5Var.setProgress(0.0f);
    }

    public final void V1() {
        byte b = this.M1;
        float f = 0.0f;
        if (b == 1 && (!this.A5 || this.J1)) {
            this.M6 = 0.0f;
        } else if (b != 2 || (this.A5 && !this.J1)) {
            long j = this.h1;
            long j2 = yhf.h(this.currentAccount).n;
            float f2 = this.o2;
            float f3 = this.C5;
            if (j == j2) {
                this.M6 = (1.0f - f3) * f2;
            } else {
                this.M6 = f2 * f3;
            }
        } else {
            ks8 ks8Var = this.r;
            this.M6 = ks8Var == null ? 0.0f : ks8Var.getAlpha();
        }
        boolean z = this.h1 == yhf.h(this.currentAccount).n;
        if (z && this.E5) {
            this.D5 = pm.M(28.0f) * this.M6;
            ks8 ks8Var2 = this.r;
            if (ks8Var2 != null) {
                ks8Var2.setTranslationX(u2(this.Q6, this.S6));
                this.c0.invalidate();
            }
        }
        if (z) {
            if (this.E5) {
                f = this.o2;
            }
        } else if (this.F5) {
            f = this.M6;
        }
        bu8 bu8Var = this.U6;
        if (bu8Var != null) {
            bu8Var.e = 1.0f - f;
            bu8Var.invalidateSelf();
        }
        this.P6 = f > 0.5f;
        A4();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void V2(int i) {
        boolean z;
        if (i >= 0) {
            Object valueOf = Integer.valueOf(this.X2);
            au8 au8Var = this.e;
            if (au8Var.x) {
                int size = au8Var.r.size();
                au8 au8Var2 = this.e;
                if (i < size) {
                    valueOf = au8Var2.r.get(i);
                } else {
                    int l = sr2.l(1, i, au8Var2.r);
                    if (l >= 0 && l < this.e.s.size()) {
                        valueOf = this.e.s.get(l);
                    }
                }
            } else {
                if (!au8Var.w.isEmpty()) {
                    i--;
                }
                if (i < 0 || i >= this.e.w.size()) {
                    int l2 = sr2.l(1, i, this.e.w);
                    if (l2 >= 0 && l2 < this.e.d.size()) {
                        valueOf = this.e.d.get(l2);
                        z = false;
                        if (!(valueOf instanceof zt8)) {
                            zt8 zt8Var = (zt8) valueOf;
                            hm5 parentLayout = getParentLayout();
                            zt8Var.b.run();
                            pm.k3(parentLayout, zt8Var.c);
                        } else if (valueOf instanceof ed7) {
                            jq7.f(this.currentAccount).k(jq7.e1, this.e.I, ((ed7) valueOf).c);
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
            if (!(valueOf instanceof zt8)) {
            }
            if (z) {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void V3(int i) {
        SharedPreferences g1 = rd7.g1();
        if (pm.S1()) {
            return;
        }
        this.N1 = i != 0;
        this.O1 = i != 0;
        E4();
        if (g1.getBoolean("view_animations", true)) {
            this.M1 = i;
        } else if (i == 2) {
            this.q1 = true;
        }
    }

    public final void W1() {
        nta ntaVar = this.W;
        if (ntaVar != null) {
            ntaVar.setVisibility(!this.j6 && this.p6);
        }
    }

    public final void W2() {
        dsb e;
        w31 h;
        if (this.N2 == null) {
            int i = 0;
            if (!this.t1 || getMessagesController().R3()) {
                if (g2()) {
                    return;
                }
                x3(false);
                return;
            }
            ArrayList m = getMessagesController().m4.m(this.i1);
            if (m != null) {
                xvb xvbVar = null;
                while (xvbVar == null) {
                    if (i >= m.size()) {
                        return;
                    }
                    xvb xvbVar2 = (xvb) m.get(i);
                    if (xvbVar2 != null && xvbVar2.id == this.j1) {
                        xvbVar = xvbVar2;
                    }
                    i++;
                }
                long j = xvbVar.icon_emoji_id;
                if (j == 0 || (e = en.e(this.currentAccount, j)) == null || (h = d41.b0(this).h(e, 1, new dr8(this, (byte) 4))) == null) {
                    return;
                }
                h.j();
            }
        }
    }

    public final void W3(x8d x8dVar, mu8 mu8Var, ox6 ox6Var) {
        this.z2 = x8dVar;
        nta ntaVar = this.W;
        if (ntaVar != null) {
            ntaVar.set(x8dVar.stars_rating);
        }
        ls8 ls8Var = this.y0;
        if (ls8Var != null) {
            ls8Var.setStories(this.z2.stories);
        }
        aw8 aw8Var = this.z0;
        if (aw8Var != null) {
            aw8Var.c();
        }
        js8 js8Var = this.i0;
        if (js8Var != null) {
            js8Var.setHasStories(j3());
        }
        as8 as8Var = this.R;
        if (as8Var != null) {
            as8Var.setUserInfo(this.z2);
        }
        mu8 mu8Var2 = this.A2;
        if (mu8Var2 == null) {
            this.A2 = mu8Var;
        } else {
            mu8Var = mu8Var2;
        }
        if (mu8Var == null) {
            mu8Var = new mu8(this.currentAccount);
            this.A2 = mu8Var;
        }
        i76 i76Var = new i76(this, (byte) 25);
        if (mu8Var.c) {
            i76Var.run();
        } else {
            mu8Var.h.add(i76Var);
        }
        this.A2.b(this.z2);
        ox6 ox6Var2 = this.C2;
        if (ox6Var2 == null) {
            this.C2 = ox6Var;
        } else {
            ox6Var = ox6Var2;
        }
        boolean z = true;
        if (ox6Var == null) {
            ox6Var = ox6.e(this.currentAccount, this.z2, ox6Var);
            this.C2 = ox6Var;
            this.B2 = ox6Var != null;
        }
        byte b = 20;
        if (ox6Var != null) {
            i76 i76Var2 = new i76(this, b);
            if (ox6Var.c) {
                i76Var2.run();
            } else {
                ((ArrayList) ox6Var.j).add(i76Var2);
            }
        }
        zja zjaVar = this.W0;
        if (zjaVar != null) {
            jrc R2 = getMessagesController().R2(this.h1);
            if (R2 != null && !(R2 instanceof krc)) {
                z = false;
            }
            zjaVar.R(20, z);
            boolean H2 = H2();
            zja zjaVar2 = this.W0;
            if (H2) {
                zjaVar2.T(44);
            } else {
                zjaVar2.u(44);
            }
        }
    }

    @Override // tga
    public final void X() {
        sga sgaVar;
        as8 as8Var = this.R;
        if (as8Var != null && (sgaVar = this.U) != null) {
            as8Var.setNewMediaCounts(sgaVar.c);
        }
        if (this.d != null) {
            w4(false, false);
        }
        o0();
        if (this.z2 != null) {
            resumeDelayedFragmentAnimation();
        }
    }

    public final void X1(int i) {
        boolean A0 = yga.A0(this.R.getClosestTab());
        if (i == this.a7 && A0 == this.b7) {
            return;
        }
        this.a7 = i;
        this.b7 = A0;
        if (A0) {
            e61[] e61VarArr = this.L5;
            if (i > 0) {
                e61VarArr[0].i(md6.G(i, "HideStoriesFromAlbum", new Object[0]), true, true);
                return;
            } else {
                e61VarArr[0].i(this.K5, true, true);
                return;
            }
        }
        if (i > 0 || !rd7.w1(this.currentAccount).p5()) {
            this.L5[0].i(md6.G(i, "ArchiveStories", new Object[0]), true, true);
        } else {
            this.L5[0].i(this.J5, true, true);
        }
    }

    public final void X2(bvb bvbVar, TLObject tLObject, String str) {
        if (bvbVar == null) {
            w8d b2 = getMessagesController().b2(Long.valueOf(getUserConfig().e()));
            if (b2 == null) {
                b2 = getUserConfig().f();
                if (b2 == null) {
                    return;
                } else {
                    getMessagesController().n4(b2, false, false);
                }
            } else {
                getUserConfig().v(b2);
            }
            psd psdVar = (psd) tLObject;
            ArrayList<qnc> arrayList = psdVar.photo.sizes;
            qnc y = sc4.y(arrayList, jq7.f2, false, null, false);
            qnc y2 = sc4.y(arrayList, 800, false, null, false);
            hbd z = psdVar.photo.video_sizes.isEmpty() ? null : sc4.z(1000, psdVar.photo.video_sizes);
            v9d v9dVar = new v9d();
            b2.photo = v9dVar;
            v9dVar.photo_id = psdVar.photo.id;
            if (y != null) {
                v9dVar.photo_small = y.location;
            }
            if (y2 != null) {
                v9dVar.photo_big = y2.location;
            }
            if (y != null && this.M2 != null) {
                sc4.I(this.currentAccount);
                File M = sc4.M(y, null, true, true);
                sc4.I(this.currentAccount);
                sc4.M(this.M2, null, true, true).renameTo(M);
                StringBuilder sb = new StringBuilder();
                sb.append(this.M2.volume_id);
                sb.append("_");
                String k = dja.k(sb, this.M2.local_id, "@50_50");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(y.location.volume_id);
                sb2.append("_");
                uo5.z().P(k, dja.k(sb2, y.location.local_id, "@50_50"), vo5.m(this.currentAccount, 1, b2));
            }
            if (z != null && str != null) {
                sc4.I(this.currentAccount);
                new File(str).renameTo(sc4.M(z, "mp4", true, true));
            } else if (y2 != null && this.N2 != null) {
                sc4.I(this.currentAccount);
                File M2 = sc4.M(y2, null, true, true);
                sc4.I(this.currentAccount);
                sc4.M(this.N2, null, true, true).renameTo(M2);
            }
            getMessagesController().W0(b2.id);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(b2);
            getMessagesStorage().s1(arrayList2, null, false, true);
            x8d c2 = getMessagesController().c2(this.h1);
            if (c2 != null) {
                c2.profile_photo = psdVar.photo;
                getMessagesStorage().r2(c2, false);
            }
        }
        this.s2 = (pm.S1() || this.r2 || !this.i0.getImageReceiver().D() || pm.E1()) ? false : true;
        this.M2 = null;
        this.N2 = null;
        ja5 ja5Var = this.r0;
        ja5Var.L0 = true;
        ja5Var.O0 = this.O2;
        ja5Var.u1 = null;
        ja5Var.v1 = null;
        ja5Var.setCreateThumbFromParent(false);
        B4(true);
        Z3(false, true);
        getNotificationCenter().k(2, Integer.valueOf(rd7.A5));
        getNotificationCenter().k(jq7.l0, new Object[0]);
        getUserConfig().u(true);
    }

    public final void X3(View view, float f) {
        if (this.s2) {
            if (this.t2) {
                this.a.C0(0, ((view.getTop() - this.a.getMeasuredWidth()) - k2()) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? pm.m : 0), q33.h);
                return;
            } else {
                this.a.C0(0, view.getTop() - r2(), q33.h);
                return;
            }
        }
        boolean z = k2() > 0;
        if (z) {
            float f2 = this.T1;
            if (f2 > 0.0f && ((f2 < r2() * 0.6f || f < -1000.0f) && this.T1 > k2() * 0.6f)) {
                this.a.C0(0, (int) (this.T1 - k2()), q33.h);
                return;
            }
        }
        if (z) {
            float f3 = this.T1;
            if (f3 > 0.0f && f3 < k2() * 0.6f) {
                this.a.C0(0, (int) this.T1, q33.h);
                return;
            }
        }
        if (!z) {
            float f4 = this.T1;
            if (f4 > 0.0f && f < -1000.0f) {
                this.a.C0(0, (int) f4, q33.h);
                return;
            }
        }
        if (this.T1 > 0.0f) {
            this.a.C0(0, view.getTop() - r2(), q33.h);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:211:0x03cd, code lost:
    
        if (lc2.q0(r1, rd7.w1(r1).m4.g(r2.id, r13)) != false) goto L166;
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
        nlb nlbVar;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        klb klbVar;
        boolean z14;
        klb klbVar2;
        boolean z15;
        nlb nlbVar2;
        jp5 jp5Var;
        ar8 ar8Var;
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
                jlb O0 = getMessagesController().O0(Long.valueOf(this.i1));
                this.s1 = false;
                if (this.j1 == 0 && lc2.w(1, O0)) {
                    Z1(context);
                }
                if (lc2.T(O0)) {
                    if (this.t1) {
                        int i = this.currentAccount;
                        long j2 = this.j1;
                        if (!lc2.y(15, O0)) {
                            if (O0 != null && O0.forum) {
                            }
                        }
                        this.R0 = true;
                    } else if (lc2.N(O0) || (O0.megagroup && lc2.w(1, O0))) {
                        this.R0 = true;
                    }
                    if (this.y2 != null) {
                        if (lc2.w(14, O0) && this.y2.call == null) {
                            this.W0.e(15, R.drawable.msg_voicechat, (!O0.megagroup || O0.gigagroup) ? md6.M0(2131744312, null) : md6.M0(2131744310, null));
                            this.s1 = true;
                            if (!O0.megagroup || O0.gigagroup) {
                                z15 = false;
                                z12 = true;
                                nlbVar2 = this.y2;
                                if ((!nlbVar2.can_view_stats || nlbVar2.can_view_revenue || nlbVar2.can_view_stars_revenue || getMessagesController().S1().i(a())) && this.j1 == 0) {
                                    this.W0.e(19, R.drawable.msg_stats, md6.M0(2131744300, null));
                                }
                                jc2 i1 = getMessagesController().i1(this.i1, false, null);
                                this.P0 = i1 == null;
                                z11 = i1 == null || z15;
                            } else {
                                z15 = true;
                            }
                        } else {
                            z15 = false;
                        }
                        z12 = false;
                        nlbVar2 = this.y2;
                        if (!nlbVar2.can_view_stats) {
                        }
                        this.W0.e(19, R.drawable.msg_stats, md6.M0(2131744300, null));
                        jc2 i12 = getMessagesController().i1(this.i1, false, null);
                        this.P0 = i12 == null;
                        if (i12 == null) {
                        }
                    } else {
                        z11 = false;
                        z12 = false;
                    }
                    getMessagesController().S1();
                    if (O0 == null || !lc2.R(O0) || (!O0.creator && ((klbVar2 = O0.admin_rights) == null || !klbVar2.post_stories))) {
                        getMessagesController().S1();
                        if (O0 != null && lc2.R(O0) && (O0.creator || ((klbVar = O0.admin_rights) != null && klbVar.edit_stories))) {
                            this.W0.e(39, R.drawable.msg_archive, md6.M0(2131747342, null));
                        }
                        z13 = false;
                    } else {
                        this.W0.e(39, R.drawable.msg_archive, md6.M0(2131747342, null));
                        z13 = true;
                    }
                    if (!O0.megagroup) {
                        if (lc2.t0(O0)) {
                            this.W0.e(10, R.drawable.msg_share, md6.M0(2131752925, null));
                            z3 = !O0.creator;
                        } else {
                            z3 = false;
                        }
                        boolean z20 = i21.a;
                        if (getMessagesController().S3()) {
                            z14 = false;
                        } else {
                            nva.v(this.currentAccount, false).U();
                            this.W0.e(38, R.drawable.msg_gift_premium, md6.M0(2131746167, null));
                            zja zjaVar = this.W0;
                            nlb nlbVar3 = this.y2;
                            zjaVar.R(38, nlbVar3 != null && nlbVar3.stargifts_available);
                            z14 = true;
                        }
                        nlb nlbVar4 = this.y2;
                        if (nlbVar4 == null || nlbVar4.linked_chat_id == 0) {
                            z6 = false;
                        } else {
                            this.W0.e(22, R.drawable.msg_discussion, md6.M0(2131742902, null));
                            z6 = true;
                        }
                        if (this.j1 == 0) {
                            this.W0.e(14, R.drawable.msg_home, md6.M0(2131754383, null));
                        }
                        jlb jlbVar = this.I2;
                        if (jlbVar.creator) {
                            this.W0.a(-1);
                            this.W0.e(7, R.drawable.msg_leave, md6.M0(2131748640, null));
                            this.W0.e(45, R.drawable.msg_delete, md6.M0(2131752355, null)).c(eve.k7, eve.j7);
                        } else if (jlbVar.left || jlbVar.kicked) {
                            z8 = z14;
                            z7 = z12;
                            z4 = z13;
                            z19 = false;
                            z5 = z11;
                        } else {
                            this.W0.e(7, R.drawable.msg_leave, md6.M0(2131748640, null));
                        }
                        z8 = z14;
                        z7 = z12;
                        z4 = z13;
                        z19 = false;
                        z5 = z11;
                        z2 = true;
                        jp5Var = this.u0;
                        zja zjaVar2 = this.W0;
                        if (jp5Var == null) {
                        }
                        if (K2()) {
                        }
                        if (this.h1 != 0) {
                            c8 e = this.W0.e(24, R.drawable.msg_report, md6.M0(2131745760, null));
                            int i2 = eve.j7;
                            e.c(i2, i2);
                        }
                        if (z19) {
                            this.W0.e(31, R.drawable.msg_leave, md6.M0(2131748349, null));
                        }
                        if (!this.t2) {
                        }
                        this.O0 = this.P0;
                        ar8Var = this.d0;
                        if (ar8Var == null) {
                        }
                        u4(z);
                        F4(z16);
                    }
                    nlb nlbVar5 = this.y2;
                    if (nlbVar5 == null || !nlbVar5.participants_hidden || lc2.N(O0)) {
                        this.D1 = true;
                        this.W0.e(17, R.drawable.msg_search, md6.M0(2131745286, null));
                    }
                    if (this.t1) {
                        int i3 = this.currentAccount;
                        long j3 = this.j1;
                        if (j3 != 1 && lc2.e(i3, O0, rd7.w1(i3).m4.g(O0.id, j3))) {
                            this.W0.e(23, R.drawable.msg_delete, md6.J0(1, "DeleteTopics"));
                        }
                    }
                    if (this.j1 == 0) {
                        this.W0.e(14, R.drawable.msg_home, md6.M0(2131754383, null));
                    }
                    if (O0.creator) {
                        this.W0.a(-1);
                        this.W0.e(7, R.drawable.msg_leave, md6.M0(2131748627, null));
                        this.W0.e(45, R.drawable.msg_delete, md6.M0(2131751453, null)).c(eve.k7, eve.j7);
                    } else if (O0.left || O0.kicked || this.t1) {
                        z7 = z12;
                        z4 = z13;
                        z3 = false;
                        z19 = false;
                        z6 = false;
                        z8 = false;
                        z5 = z11;
                    } else {
                        this.W0.e(7, R.drawable.msg_leave, md6.M0(2131748627, null));
                    }
                    z7 = z12;
                    z4 = z13;
                    z3 = false;
                    z19 = false;
                    z6 = false;
                    z8 = false;
                    z5 = z11;
                    z2 = true;
                    jp5Var = this.u0;
                    zja zjaVar22 = this.W0;
                    if (jp5Var == null) {
                        zjaVar22.e(33, R.drawable.msg_openprofile, md6.M0(2131745065, null));
                        this.W0.e(21, R.drawable.msg_gallery, md6.M0(2131745458, null));
                        this.W0.e(35, R.drawable.msg_delete, md6.M0(2131751521, null));
                    } else {
                        zjaVar22.e(21, R.drawable.msg_gallery, md6.M0(2131745458, null));
                    }
                    if (K2()) {
                        this.W0.u(21);
                    }
                    if (this.h1 != 0 && !this.v2 && !this.v1) {
                        c8 e2 = this.W0.e(24, R.drawable.msg_report, md6.M0(2131745760, null));
                        int i22 = eve.j7;
                        e2.c(i22, i22);
                    }
                    if (z19 && !this.v1) {
                        this.W0.e(31, R.drawable.msg_leave, md6.M0(2131748349, null));
                    }
                    if (!this.t2) {
                        this.W0.u(21);
                        this.W0.u(33);
                        this.W0.T(36);
                        this.W0.u(34);
                        this.W0.u(35);
                    }
                    this.O0 = this.P0;
                    ar8Var = this.d0;
                    if (ar8Var == null) {
                        ar8Var.J = true;
                        ar8Var.o(4, z3);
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
                                    jlb O02 = getMessagesController().O0(Long.valueOf(this.i1));
                                    if (lc2.c0(O02) || lc2.n0(O02)) {
                                        z16 = false;
                                        this.d0.o(0, true);
                                    } else if (!lc2.T(O02)) {
                                        z16 = false;
                                        this.d0.o(0, true);
                                    }
                                }
                                z16 = false;
                            }
                        }
                        ar8 ar8Var2 = this.d0;
                        if (ar8Var2.J) {
                            ar8Var2.J = z16;
                            ar8Var2.d();
                        }
                    } else {
                        z16 = false;
                    }
                    u4(z);
                    F4(z16);
                }
                if (this.y2 != null) {
                    if (lc2.w(14, O0) && this.y2.call == null) {
                        this.W0.e(15, R.drawable.msg_voicechat, md6.M0(2131744310, null));
                        this.s1 = true;
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    jc2 i13 = getMessagesController().i1(this.i1, false, null);
                    this.P0 = i13 != null;
                    if (i13 != null || z10) {
                        z9 = true;
                        if (lc2.w(1, O0)) {
                            this.R0 = true;
                        }
                        if (!lc2.k0(O0) && !lc2.l0(O0) && ((nlbVar = this.y2) == null || !nlbVar.participants_hidden || lc2.N(O0))) {
                            this.D1 = true;
                            this.W0.e(17, R.drawable.msg_search, md6.M0(2131745286, null));
                        }
                        if (this.j1 == 0) {
                            this.W0.e(14, R.drawable.msg_home, md6.M0(2131754383, null));
                        }
                        this.W0.e(7, R.drawable.msg_leave, md6.M0(2131751496, null));
                        z5 = z9;
                        z2 = true;
                        z3 = false;
                        z4 = false;
                    }
                }
                z9 = false;
                if (lc2.w(1, O0)) {
                }
                if (!lc2.k0(O0)) {
                    this.D1 = true;
                    this.W0.e(17, R.drawable.msg_search, md6.M0(2131745286, null));
                }
                if (this.j1 == 0) {
                }
                this.W0.e(7, R.drawable.msg_leave, md6.M0(2131751496, null));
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
            jp5Var = this.u0;
            zja zjaVar222 = this.W0;
            if (jp5Var == null) {
            }
            if (K2()) {
            }
            if (this.h1 != 0) {
            }
            if (z19) {
            }
            if (!this.t2) {
            }
            this.O0 = this.P0;
            ar8Var = this.d0;
            if (ar8Var == null) {
            }
            u4(z);
            F4(z16);
        }
        w8d b2 = getMessagesController().b2(Long.valueOf(this.h1));
        if (b2 == null) {
            return;
        }
        if (hif.D(b2)) {
            if (this.v1) {
                ar8 ar8Var3 = this.d0;
                if (ar8Var3 != null) {
                    this.R0 = !(ar8Var3.I == 6);
                } else {
                    this.R0 = true;
                }
            }
            if (!this.M0) {
                this.W0.e(30, R.drawable.msg_edit, md6.M0(2131751201, null));
                if (this.u0 != null) {
                    this.W0.e(36, R.drawable.msg_addphoto, md6.M0(2131754385, null));
                }
            }
            this.Y0 = this.W0.e(40, R.drawable.menu_profile_colors, md6.M0(2131746211, null));
            i4();
            if (this.v1) {
                this.a1 = this.W0.e(43, R.drawable.menu_username_change, md6.M0(2131746151, null));
                this.Z0 = this.W0.e(42, R.drawable.msg_link2, md6.M0(2131746210, null));
                v4();
            }
            z17 = false;
            z18 = false;
        } else {
            if (b2.bot && b2.bot_can_edit) {
                this.R0 = true;
            }
            x8d x8dVar = this.z2;
            if (x8dVar != null && x8dVar.phone_calls_available) {
                this.P0 = true;
                this.Q0 = x8dVar.video_calls_available;
            }
            if (!this.v2 && getContactsController().j0.get(Long.valueOf(this.h1)) != null) {
                if (this.H2 == null) {
                    Z1(context);
                }
                if (!TextUtils.isEmpty(b2.phone)) {
                    this.W0.e(3, R.drawable.msg_share, md6.M0(2131744984, null));
                }
                this.W0.e(2, R.drawable.msg_block, !this.n1 ? md6.M0(2131753647, null) : md6.M0(2131743262, null));
                this.W0.e(4, R.drawable.msg_edit, md6.M0(2131751205, null));
                this.W0.e(5, R.drawable.msg_delete, md6.M0(2131751475, null));
            } else if (rd7.O2(b2)) {
                if (this.n1) {
                    this.W0.e(2, R.drawable.msg_block, md6.M0(2131743262, null));
                }
                this.W0.e(14, R.drawable.msg_home, md6.M0(2131754383, null));
            } else if (a() != 489000) {
                if (this.H2 == null) {
                    Z1(context);
                }
                this.W0.e(14, R.drawable.msg_home, md6.M0(2131754383, null));
                boolean z21 = this.v2;
                zja zjaVar3 = this.W0;
                if (z21) {
                    zjaVar3.e(10, R.drawable.msg_share, md6.M0(2131752925, null));
                    z17 = true;
                } else {
                    zjaVar3.e(1, R.drawable.msg_addcontact, md6.M0(2131754446, null));
                    z17 = false;
                }
                if (!TextUtils.isEmpty(b2.phone)) {
                    this.W0.e(3, R.drawable.msg_share, md6.M0(2131744984, null));
                }
                boolean z22 = this.v2;
                zja zjaVar4 = this.W0;
                if (z22) {
                    zjaVar4.e(44, R.drawable.menu_privacy_policy, md6.M0(2131752956, null));
                    boolean H2 = H2();
                    zja zjaVar5 = this.W0;
                    if (H2) {
                        zjaVar5.T(44);
                    } else {
                        zjaVar5.u(44);
                    }
                    c8 e3 = this.W0.e(24, R.drawable.msg_report, md6.M0(2131745760, null));
                    int i4 = eve.j7;
                    e3.c(i4, i4);
                    boolean z23 = this.n1;
                    zja zjaVar6 = this.W0;
                    if (z23) {
                        zjaVar6.e(2, R.drawable.msg_retry, md6.M0(2131752938, null));
                    } else {
                        zjaVar6.e(2, R.drawable.msg_block2, md6.M0(2131751497, null)).c(i4, i4);
                    }
                } else {
                    zjaVar4.e(2, R.drawable.msg_block, !this.n1 ? md6.M0(2131753647, null) : md6.M0(2131743262, null));
                }
                if (!hif.z(b2) && !this.v2 && this.H2 == null && !this.n1) {
                    j = this.h1;
                    if (j != 333000 && j != 777000 && j != 42777) {
                        boolean z24 = i21.a;
                        if (!b2.self || b2.bot || rd7.O2(b2) || getMessagesController().S3()) {
                            z18 = false;
                        } else {
                            nva.v(this.currentAccount, false).U();
                            this.W0.e(38, R.drawable.msg_gift_premium, md6.M0(2131746168, null));
                            z18 = true;
                        }
                        if (getMessagesController().r4.D0.f && !rd7.O2(b2) && !hif.C(b2.id)) {
                            this.W0.e(48, R.drawable.ic_gram, md6.M0(2131742340, null));
                        }
                        this.W0.e(20, R.drawable.msg_secret, md6.M0(2131744320, null));
                        zja zjaVar7 = this.W0;
                        jrc R2 = getMessagesController().R2(this.h1);
                        zjaVar7.R(20, R2 != null || (R2 instanceof krc));
                        if (this.z2 != null) {
                            this.W0.e(46, R.drawable.menu_share_off_24, md6.M0(2131751351, null));
                            this.W0.e(47, R.drawable.menu_share_on_24, md6.M0(2131751073, null));
                            x8d x8dVar2 = this.z2;
                            boolean z25 = (x8dVar2.noforwards_my_enabled || x8dVar2.noforwards_peer_enabled) ? false : true;
                            this.W0.R(46, z25);
                            this.W0.R(47, !z25);
                        }
                        if (!this.v2 && getContactsController().j0.get(Long.valueOf(this.h1)) != null) {
                            this.W0.e(14, R.drawable.msg_home, md6.M0(2131754383, null));
                        }
                        z19 = false;
                    }
                }
                z18 = false;
                if (!this.v2) {
                    this.W0.e(14, R.drawable.msg_home, md6.M0(2131754383, null));
                }
                z19 = false;
            }
            z17 = false;
            if (!hif.z(b2)) {
                j = this.h1;
                if (j != 333000) {
                    boolean z242 = i21.a;
                    if (b2.self) {
                    }
                    z18 = false;
                    if (getMessagesController().r4.D0.f) {
                        this.W0.e(48, R.drawable.ic_gram, md6.M0(2131742340, null));
                    }
                    this.W0.e(20, R.drawable.msg_secret, md6.M0(2131744320, null));
                    zja zjaVar72 = this.W0;
                    jrc R22 = getMessagesController().R2(this.h1);
                    zjaVar72.R(20, R22 != null || (R22 instanceof krc));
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
        jp5Var = this.u0;
        zja zjaVar2222 = this.W0;
        if (jp5Var == null) {
        }
        if (K2()) {
        }
        if (this.h1 != 0) {
        }
        if (z19) {
        }
        if (!this.t2) {
        }
        this.O0 = this.P0;
        ar8Var = this.d0;
        if (ar8Var == null) {
        }
        u4(z);
        F4(z16);
    }

    public final void Y2(qzb qzbVar, qzb qzbVar2, hbd hbdVar, qnc qncVar, qnc qncVar2, double d, String str) {
        if (qzbVar == null && qzbVar2 == null && hbdVar == null) {
            TLRPC.FileLocation fileLocation = qncVar.location;
            this.M2 = fileLocation;
            this.N2 = qncVar2.location;
            this.i0.m(vo5.e(fileLocation), "50_50", this.t0, null);
            if (this.S2 != -1) {
                C4();
                qt8 qt8Var = this.d;
                if (qt8Var != null) {
                    qt8Var.f();
                }
                k3(true);
            }
            ja5 ja5Var = this.r0;
            vo5 e = vo5.e(this.N2);
            this.O2 = e;
            ja5Var.A(e, vo5.e(this.M2));
            Z3(true, false);
        } else {
            if (this.M2 == null) {
                return;
            }
            if (qncVar != null) {
                this.M2 = qncVar.location;
            }
            if (qncVar2 != null) {
                this.N2 = qncVar2.location;
            }
            kle kleVar = new kle();
            if (qzbVar != null) {
                kleVar.file = qzbVar;
            }
            if (qzbVar2 != null) {
                kleVar.video = qzbVar2;
                kleVar.video_start_ts = d;
                kleVar.flags |= 4;
            }
            if (hbdVar != null) {
                kleVar.video_emoji_markup = hbdVar;
            }
            this.D6 = getConnectionsManager().sendRequest(kleVar, new c87(this, str, (byte) 17));
        }
        this.actionBar.y().requestLayout();
    }

    public final void Y3() {
        View[] viewArr;
        wh0 baseSimpleGlass = getBaseSimpleGlass();
        this.a6 = new ju8(this.glassEngine, baseSimpleGlass);
        en0 m = n3h.m(this.D0);
        boolean z = this.P5;
        if (z) {
            as8 as8Var = this.R;
            bn0 bn0Var = this.a6.g;
            gk3 gk3Var = as8Var.G0;
            ofa ofaVar = as8Var.z0;
            if (ofaVar != null) {
                zm0 c = bn0Var.c(ofaVar, m, false);
                c.s(pm.M(18.0f));
                c.r(pm.M(6.666f));
                ofaVar.setBlurredBackground(c);
                ofaVar.invalidate();
                if (gk3Var != null) {
                    zm0 c2 = bn0Var.c(gk3Var, m, false);
                    c2.s(pm.M(24.0f));
                    c2.r(pm.M(7.0f));
                    gk3Var.setBlurredBackground(c2);
                    gk3Var.invalidate();
                }
                as8Var.P1 = bn0Var;
                as8Var.Q1 = m;
                cfa cfaVar = as8Var.O;
                if (cfaVar != null) {
                    cfaVar.k(bn0Var, m);
                }
            }
        }
        if (z && (viewArr = this.Z5) != null) {
            for (View view : viewArr) {
                zm0 c3 = this.a6.g.c(view, m, false);
                c3.r(pm.M(8.0f));
                c3.s(pm.M(22.0f));
                view.setBackground(c3);
            }
        }
        du8 du8Var = this.g1;
        if (du8Var != null) {
            ju8 ju8Var = this.a6;
            int i = du8Var.L;
            boolean z2 = du8Var.c;
            if (ju8Var.j != i || ju8Var.k != z2) {
                ju8Var.j = i;
                ju8Var.k = z2;
                ju8Var.b();
            }
        }
        this.a6.c(this.b6);
        ar8 ar8Var = this.d0;
        if (ar8Var != null) {
            ar8Var.setGlassFactory(this.a6.c);
        }
        qw8 qw8Var = this.f0;
        if (qw8Var != null) {
            qw8Var.setGlassFactory(this.a6.c);
        }
        this.simpleActionBar.setButtonsGlass(this.a6.d);
        this.simpleActionBar.setMenuGlassStroke(false);
        baseSimpleGlass.k(this.B5, this.simpleActionBar, this.D0);
        sja sjaVar = this.simpleActionBar;
        ju8 ju8Var2 = this.a6;
        bn0 bn0Var2 = ju8Var2.e;
        l25 l25Var = ju8Var2.f;
        sjaVar.E0 = bn0Var2;
        sjaVar.F0 = l25Var;
        sjaVar.setBackground(null);
        this.X5 = n3h.m(this.D0);
        this.simpleActionBar.setButtonsGlassColorProvider(this.Y5);
        t4();
        baseSimpleGlass.p = this.h7;
        View view2 = new View(getParentActivity());
        this.l6 = view2;
        view2.setAlpha(0.0f);
        this.B5.getViewTreeObserver().addOnPreDrawListener(new gc(this, (byte) 9));
        this.R.f(this.l6);
        View view3 = this.l6;
        view3.setBackground(baseSimpleGlass.b(view3));
        View view4 = new View(getParentActivity());
        this.S5 = view4;
        view4.setBackground(baseSimpleGlass.b(view4));
        bt8 bt8Var = this.B5;
        bt8Var.addView(this.S5, bt8Var.indexOfChild(this.c0), f2i.e(-1, 0, 48));
        this.glassEngine.b(this.a);
        this.R.setPagesGlassEngine(this.glassEngine);
        this.R.setOnTopPanelShiftChanged(new i76(this, (byte) 24));
        M1();
        q4();
    }

    public final void Z1(Context context) {
        int i;
        this.d1 = new w80(context, this.W0.getPopupLayout().getSwipeBack(), (v80) new bs8(this), false, 0, this.D0);
        if (this.l1 > 0 || this.h1 > 0) {
            int u0 = eve.u0(eve.h6, this.D0);
            w80 w80Var = this.d1;
            x76 x76Var = (x76) w80Var.e;
            if (x76Var != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) md6.M0(2131753802, null));
                spannableStringBuilder.append((CharSequence) "\n\n");
                spannableStringBuilder.append((CharSequence) pm.P2(md6.M0(2131753801, null), u0, new lz(w80Var, (byte) 9)));
                x76Var.setText(spannableStringBuilder);
            }
        }
        x8d x8dVar = this.z2;
        if (x8dVar == null) {
            nlb nlbVar = this.y2;
            i = nlbVar != null ? nlbVar.ttl_period : 0;
        } else {
            i = x8dVar.ttl_period;
        }
        zze a = zze.a(i);
        this.w0 = a;
        this.c1 = this.W0.i(0, a, md6.M0(2131753800, null), (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.d1.b);
        this.W0.a(-1);
        f4();
    }

    public final void Z2(TLObject tLObject, x8d x8dVar, wfb wfbVar, bvb bvbVar) {
        String str;
        if (dja.b(xfb.b, tLObject)) {
            w31 Q = d41.b0(this).Q(R.raw.contact_check, 36, md6.M0(2131746389, null));
            Q.j = 5000;
            Q.j();
            return;
        }
        int i = x8dVar.flags2;
        if (wfbVar == null) {
            x8dVar.flags2 = i & (-33);
        } else {
            x8dVar.flags2 = i | 32;
        }
        x8dVar.birthday = wfbVar;
        getMessagesStorage().r2(x8dVar, false);
        if (bvbVar == null || (str = bvbVar.text) == null || !str.startsWith("FLOOD_WAIT_")) {
            sr2.u(null, 2131743230, d41.b0(this), R.raw.error, 36);
            return;
        }
        if (getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            String M0 = md6.M0(2131746385, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = md6.M0(2131746386, null);
            alertDialog$Builder.j(md6.M0(2131747363, null), null);
            showDialog(bfVar);
        }
    }

    public final void Z3(boolean z, boolean z2) {
        if (this.k0 == null) {
            return;
        }
        AnimatorSet animatorSet = this.j0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.j0 = null;
        }
        if (!z2) {
            vd5 vd5Var = this.k0;
            if (z) {
                vd5Var.setAlpha(1.0f);
                this.k0.setVisibility(0);
                return;
            } else {
                vd5Var.setAlpha(0.0f);
                this.k0.setVisibility(4);
                return;
            }
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.j0 = animatorSet2;
        vd5 vd5Var2 = this.k0;
        byte b = 1;
        if (z) {
            vd5Var2.setVisibility(0);
            this.j0.playTogether(ObjectAnimator.ofFloat(this.k0, (Property<vd5, Float>) View.ALPHA, 1.0f));
        } else {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(vd5Var2, (Property<vd5, Float>) View.ALPHA, 0.0f));
        }
        this.j0.setDuration(180L);
        this.j0.addListener(new us8(this, z, b));
        this.j0.start();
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
        if (this.fragmentView == null || !this.J6 || this.C2 == null || getParentActivity() == null) {
            return;
        }
        gu8 gu8Var = this.V6;
        if (gu8Var != null) {
            gu8Var.b(this.C2);
            this.V6.invalidate();
        } else {
            gu8 gu8Var2 = new gu8(this, this.C2);
            this.V6 = gu8Var2;
            ((FrameLayout) this.fragmentView).addView(gu8Var2, f2i.e(-1, -1, 55));
        }
    }

    public final boolean a3(boolean[] zArr, boolean z, org.telegram.ui.ActionBar.e eVar, bvb bvbVar) {
        zArr[0] = false;
        if (bvbVar == null || !"INVITE_REQUEST_SENT".equals(bvbVar.text)) {
            return true;
        }
        rd7.w1(this.currentAccount).c4.edit().putLong("dialog_join_requested_time_" + this.l1, System.currentTimeMillis()).commit();
        Activity parentActivity = getParentActivity();
        boolean z2 = lc2.T(this.I2) && !this.I2.megagroup;
        int i = ux5.s1;
        ux5.A0(parentActivity, this, d41.b0(this), z2);
        if (!z || this.X4 != -1) {
            C4();
            qt8 qt8Var = this.d;
            if (qt8Var != null) {
                qt8Var.f();
            }
        }
        if (eVar instanceof ku1) {
            ((ku1) eVar).nc(false, true);
        }
        return false;
    }

    public final void a4() {
        ny0 ny0Var;
        ay0 ay0Var;
        int i;
        int i2;
        CharSequence charSequence;
        final byte b;
        Activity parentActivity = getParentActivity();
        final x8d x8dVar = this.z2;
        if (x8dVar == null || x8dVar.stars_rating == null) {
            return;
        }
        ave aveVar = null;
        ny0 j = qm8.j(getParentActivity(), false, 1, null);
        ay0 ay0Var2 = j.z0;
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        final LimitPreviewView limitPreviewView = new LimitPreviewView(getParentActivity(), R.drawable.filled_rating_crown, 0, 0, this.D0);
        limitPreviewView.setHideNegativeValues(a() != yhf.h(this.currentAccount).e());
        limitPreviewView.setStarRating(x8dVar.stars_rating);
        limitPreviewView.setTranslationY(-pm.M(14.0f));
        linearLayout.addView(limitPreviewView, f2i.t(-1, -2, 17, 0, 20, 0, 10));
        byte b2 = 8;
        if (x8dVar.stars_my_pending_rating != null) {
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            linearLayout.addView(frameLayout, f2i.t(-1, -2, 17, 40, -12, 40, 20));
            int i3 = 2;
            TextView[] textViewArr = new x76[2];
            final byte b3 = 0;
            int i4 = b3;
            while (true) {
                i2 = i3;
                if (i4 >= i3) {
                    break;
                }
                kk kkVar = new kk(parentActivity, aveVar, b2);
                textViewArr[i4] = kkVar;
                kkVar.setGravity(17);
                textViewArr[i4].setTextSize(1, 12.0f);
                fwe.X(textViewArr[i4], eve.s6, null);
                fwe.G(textViewArr[i4], eve.Rc, null);
                frameLayout.addView(textViewArr[i4], f2i.e(-1, -1, jq7.D1));
                textViewArr[i4].setAlpha(i4 == 0 ? 1.0f : 0.0f);
                textViewArr[i4].setScaleX(i4 == 0 ? 1.0f : 0.8f);
                textViewArr[i4].setScaleY(i4 == 0 ? 1.0f : 0.8f);
                i3 = i2;
                b2 = 8;
                i4++;
            }
            final w57 w57Var = new w57(textViewArr, (byte) 21);
            boolean z = a() == yhf.h(this.currentAccount).e();
            long j2 = x8dVar.stars_rating.stars;
            gyc gycVar = x8dVar.stars_my_pending_rating;
            ay0Var = ay0Var2;
            long j3 = (-j2) - (gycVar != null ? gycVar.stars - j2 : 0L);
            int max = Math.max(1, (x8dVar.stars_my_pending_rating_date - ConnectionsManager.getInstance(this.currentAccount).getCurrentTime()) / 86400);
            long j4 = x8dVar.stars_my_pending_rating.stars;
            long j5 = x8dVar.stars_rating.stars;
            long j6 = j4 - j5;
            if ((j5 >= 0 || z) && (!z || j3 <= 0)) {
                charSequence = " ";
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                String H = md6.H(',', "StarRatingFuture", max);
                String H2 = md6.H(',', "StarRatingFuturePendingPoints", (int) j6);
                CharSequence[] charSequenceArr = new CharSequence[3];
                charSequenceArr[0] = H;
                charSequenceArr[1] = "\n";
                charSequenceArr[i2] = H2;
                spannableStringBuilder.append(TextUtils.concat(charSequenceArr));
                spannableStringBuilder.append(charSequence);
                ny0Var = j;
                spannableStringBuilder.append((CharSequence) pm.I2(pm.S2(md6.M0(2131744603, null), -1, i2, new Runnable() { // from class: sr8
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        w57 w57Var2 = w57Var;
                        x8d x8dVar2 = x8dVar;
                        LimitPreviewView limitPreviewView2 = limitPreviewView;
                        switch (b4) {
                            case 0:
                                RectF rectF = ProfileActivity.o7;
                                limitPreviewView2.d(x8dVar2.stars_rating, x8dVar2.stars_my_pending_rating);
                                w57Var2.a(Boolean.TRUE);
                                break;
                            default:
                                RectF rectF2 = ProfileActivity.o7;
                                limitPreviewView2.d(x8dVar2.stars_my_pending_rating, x8dVar2.stars_rating);
                                w57Var2.a(Boolean.FALSE);
                                break;
                        }
                    }
                }, null), true));
                b = 0;
                textViewArr[0].setOnClickListener(new View.OnClickListener() { // from class: tr8
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b4 = b;
                        w57 w57Var2 = w57Var;
                        x8d x8dVar2 = x8dVar;
                        LimitPreviewView limitPreviewView2 = limitPreviewView;
                        switch (b4) {
                            case 0:
                                RectF rectF = ProfileActivity.o7;
                                limitPreviewView2.d(x8dVar2.stars_rating, x8dVar2.stars_my_pending_rating);
                                w57Var2.a(Boolean.TRUE);
                                break;
                            default:
                                RectF rectF2 = ProfileActivity.o7;
                                limitPreviewView2.d(x8dVar2.stars_my_pending_rating, x8dVar2.stars_rating);
                                w57Var2.a(Boolean.FALSE);
                                break;
                        }
                    }
                });
                textViewArr[0].setText(spannableStringBuilder);
            } else {
                boolean z2 = z;
                fwe.X(textViewArr[0], eve.k7, null);
                if (z2) {
                    textViewArr[0].setText(pm.X2(md6.H(',', "StarRatingLevelNegativeYou", (int) j3)));
                    ny0Var = j;
                    charSequence = " ";
                } else {
                    charSequence = " ";
                    textViewArr[0].setText(pm.X2(md6.a0(null, null, 2131744589, pth.k(yhf.w0, a()))));
                    ny0Var = j;
                }
                b = 0;
            }
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            String H3 = md6.H(',', "StarRatingFuturePreview1", max);
            String H4 = md6.H(',', "StarRatingFuturePreview2", (int) j6);
            CharSequence[] charSequenceArr2 = new CharSequence[3];
            charSequenceArr2[b] = H3;
            final byte b4 = 1;
            charSequenceArr2[1] = "\n";
            charSequenceArr2[2] = H4;
            spannableStringBuilder2.append(TextUtils.concat(charSequenceArr2));
            spannableStringBuilder2.append(charSequence);
            spannableStringBuilder2.append((CharSequence) pm.I2(pm.S2(md6.M0(2131744602, null), -1, 2, new Runnable() { // from class: sr8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b42 = b4;
                    w57 w57Var2 = w57Var;
                    x8d x8dVar2 = x8dVar;
                    LimitPreviewView limitPreviewView2 = limitPreviewView;
                    switch (b42) {
                        case 0:
                            RectF rectF = ProfileActivity.o7;
                            limitPreviewView2.d(x8dVar2.stars_rating, x8dVar2.stars_my_pending_rating);
                            w57Var2.a(Boolean.TRUE);
                            break;
                        default:
                            RectF rectF2 = ProfileActivity.o7;
                            limitPreviewView2.d(x8dVar2.stars_my_pending_rating, x8dVar2.stars_rating);
                            w57Var2.a(Boolean.FALSE);
                            break;
                    }
                }
            }, null), true));
            textViewArr[1].setOnClickListener(new View.OnClickListener() { // from class: tr8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b4;
                    w57 w57Var2 = w57Var;
                    x8d x8dVar2 = x8dVar;
                    LimitPreviewView limitPreviewView2 = limitPreviewView;
                    switch (b42) {
                        case 0:
                            RectF rectF = ProfileActivity.o7;
                            limitPreviewView2.d(x8dVar2.stars_rating, x8dVar2.stars_my_pending_rating);
                            w57Var2.a(Boolean.TRUE);
                            break;
                        default:
                            RectF rectF2 = ProfileActivity.o7;
                            limitPreviewView2.d(x8dVar2.stars_my_pending_rating, x8dVar2.stars_rating);
                            w57Var2.a(Boolean.FALSE);
                            break;
                    }
                }
            });
            textViewArr[1].setText(spannableStringBuilder2);
        } else {
            ny0Var = j;
            ay0Var = ay0Var2;
        }
        TextView textView = new TextView(parentActivity);
        textView.setTypeface(pm.o());
        textView.setGravity(17);
        textView.setText(md6.M0(2131744584, null));
        textView.setTextSize(1, 20.0f);
        int i5 = eve.A6;
        fwe.X(textView, i5, this.D0);
        linearLayout.addView(textView, f2i.t(-1, -2, 17, 20, 0, 20, 6));
        TextView textView2 = new TextView(parentActivity);
        textView2.setGravity(17);
        if (x8dVar.id == yhf.h(this.currentAccount).e()) {
            textView2.setText(pm.X2(md6.M0(2131744585, null)));
            i = 1;
        } else {
            i = 1;
            s98.p(null, null, 2131744615, new Object[]{pth.k(yhf.w0, a())}, textView2);
        }
        textView2.setTextSize(i, 14.0f);
        fwe.X(textView2, i5, this.D0);
        linearLayout.addView(textView2, f2i.t(-1, -2, 17, 20, 0, 20, 12));
        hn8 hn8Var = new hn8(parentActivity, this.D0);
        hn8Var.a.l(md6.M0(2131744583, null), false);
        String M0 = md6.M0(2131744618, null);
        int i6 = eve.xi;
        hn8Var.b.setText(md6.V(null, null, 2131744614, c2(M0, i6, this.D0)));
        hn8Var.d.setVisibility(8);
        ImageView imageView = hn8Var.c;
        imageView.setImageResource(R.drawable.menu_gift);
        ave aveVar2 = this.D0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        fwe.s(imageView, i5, aveVar2, mode);
        linearLayout.addView(hn8Var, f2i.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
        hn8 hn8Var2 = new hn8(parentActivity, this.D0);
        hn8Var2.a.l(md6.M0(2131744582, null), false);
        hn8Var2.b.setText(md6.V(null, null, 2131744613, c2(md6.M0(2131744618, null), i6, this.D0)));
        hn8Var2.d.setVisibility(8);
        ImageView imageView2 = hn8Var2.c;
        imageView2.setImageResource(R.drawable.menu_stars_gift);
        fwe.s(imageView2, i5, this.D0, mode);
        linearLayout.addView(hn8Var2, f2i.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
        hn8 hn8Var3 = new hn8(parentActivity, this.D0);
        hn8Var3.a.l(md6.M0(2131744581, null), false);
        String M02 = md6.M0(2131744616, null);
        int f = eve.I.o() ? im2.f(0.25f, eve.u0(eve.g6, this.D0), -16777216) : eve.u0(eve.s6, this.D0);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(M02);
        ws8 ws8Var = new ws8(9);
        ws8Var.w = M02;
        if (ws8Var.c != null) {
            ws8Var.c = null;
            ws8Var.a();
        }
        ws8Var.f = f;
        ws8Var.n = false;
        spannableStringBuilder3.setSpan(ws8Var, 0, spannableStringBuilder3.length(), 0);
        hn8Var3.b.setText(md6.V(null, null, 2131744612, spannableStringBuilder3));
        hn8Var3.d.setVisibility(8);
        ImageView imageView3 = hn8Var3.c;
        imageView3.setImageResource(R.drawable.menu_refund);
        fwe.s(imageView3, i5, this.D0, mode);
        linearLayout.addView(hn8Var3, f2i.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
        e61 e61Var = new e61(this.D0, parentActivity, true);
        e61Var.setOnClickListener(new r00(ay0Var, (byte) 1));
        e61Var.i(bta.l2(md6.M0(2131743239, null)), false, true);
        linearLayout.addView(e61Var, f2i.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
        ny0 ny0Var2 = ny0Var;
        ny0Var2.Q = linearLayout;
        ny0Var2.show();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eve.g6));
        hashSet.add(Integer.valueOf(eve.t6));
        hashSet.add(Integer.valueOf(eve.Y6));
        hashSet.add(Integer.valueOf(eve.Z6));
        hashSet.add(Integer.valueOf(eve.F6));
        hashSet.add(Integer.valueOf(eve.E6));
        hashSet.add(Integer.valueOf(eve.D6));
        hashSet.add(Integer.valueOf(eve.qj));
        hashSet.add(Integer.valueOf(eve.pj));
        hashSet.add(Integer.valueOf(eve.oj));
        hashSet.add(Integer.valueOf(eve.O7));
        hashSet.add(Integer.valueOf(eve.N7));
        hashSet.add(Integer.valueOf(eve.M7));
        hashSet.add(Integer.valueOf(eve.L7));
        hashSet.add(Integer.valueOf(eve.K7));
        hashSet.add(Integer.valueOf(eve.J7));
        hashSet.add(Integer.valueOf(eve.I7));
        hashSet.add(Integer.valueOf(eve.D7));
        hashSet.add(Integer.valueOf(eve.di));
        hashSet.add(Integer.valueOf(eve.C6));
        hashSet.add(Integer.valueOf(eve.c6));
        hashSet.add(Integer.valueOf(eve.b8));
        hashSet.add(Integer.valueOf(eve.ki));
        hashSet.add(Integer.valueOf(eve.ei));
        hashSet.add(Integer.valueOf(eve.ad));
        hashSet.add(Integer.valueOf(eve.Z7));
    }

    public final void b2(Context context) {
        sja sjaVar = this.simpleActionBar;
        if (sjaVar != null) {
            pm.F2(sjaVar);
        }
        ts8 ts8Var = new ts8(this, context, this.D0);
        this.simpleActionBar = ts8Var;
        ts8Var.setTitlesAlpha(0.0f);
        if (!this.A5 && !this.M0 && this.M1 != 0 && this.P1 && !this.Q1) {
            this.simpleActionBar.setAlpha(0.0f);
        }
        this.simpleActionBar.setOccupyStatusBar(this.actionBar.getOccupyStatusBar());
        this.simpleActionBar.setMenuOverlayProvider(new ph0(this, (byte) 5));
        boolean z = this.M0;
        sja sjaVar2 = this.simpleActionBar;
        if (z) {
            sjaVar2.setBackButtonImage(R.drawable.outline_header_qr_24);
            this.simpleActionBar.setBackButtonContentDescription(md6.M0(2131746031, null));
        } else {
            sjaVar2.setBackButtonImage(R.drawable.ic_ab_back);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new yk8(this, (byte) 10));
        if (this.M0) {
            return;
        }
        View backButton = this.simpleActionBar.getBackButton();
        backButton.setOnLongClickListener(new u0(this, backButton, (byte) 9));
    }

    public final void b3(w8d w8dVar, String str, boolean z, boolean z2) {
        xqe.c(getParentActivity(), this.currentAccount, a(), w8dVar, str, z, z2, this.D0);
    }

    public final void b4() {
        Long l;
        if (this.f6 != null) {
            return;
        }
        u0a[] u0aVarArr = new u0a[1];
        Rect rect = pm.Q;
        ks1 ks1Var = this.f;
        if (ks1Var != null) {
            Drawable rightDrawable = ks1Var.getRightDrawable();
            ks1 ks1Var2 = this.f;
            if (rightDrawable == null) {
                rect.set(ks1Var2.getWidth() - 1, (this.f.getHeight() / 2) - 1, this.f.getWidth() + 1, (this.f.getHeight() / 2) + 1);
            } else {
                rect.set(ks1Var2.getRightDrawable().getBounds());
                rect.offset((int) ((this.f.getScaleX() - 1.0f) * rect.centerX()), 0);
                rect.offset((int) this.f.getX(), (int) this.f.getY());
            }
        }
        int i = this.f.getScaleX() < 1.5f ? 16 : 32;
        int M = (-(this.c0.getHeight() - rect.centerY())) - pm.M(i);
        float M2 = pm.M(324.0f);
        Point point = pm.q;
        int min = (int) Math.min(M2, point.x * 0.95f);
        int centerX = rect.centerX();
        int b = s3i.b(centerX - (min / 2), 0, point.x - min);
        p0 p0Var = new p0(this, this, getParentActivity(), Integer.valueOf(Math.max(0, centerX - b)), this.I2 == null ? 0 : 9, this.D0, i, u0aVarArr);
        w8d b2 = getMessagesController().b2(Long.valueOf(this.h1));
        if (b2 != null) {
            p0Var.setExpireDateHint(pth.g(b2.emoji_status));
        }
        Long l2 = this.I;
        if (l2 != null) {
            p0Var.setSelected(l2);
        } else {
            cn cnVar = this.J;
            if (cnVar != null) {
                Drawable drawable = cnVar.f[0];
                if (drawable instanceof en) {
                    l = Long.valueOf(((en) drawable).h());
                    p0Var.setSelected(l);
                }
            }
            l = null;
            p0Var.setSelected(l);
        }
        p0Var.setSaveState(3);
        p0Var.x(this.J, this.f);
        ps8 ps8Var = new ps8(this, p0Var);
        this.f6 = ps8Var;
        u0aVarArr[0] = ps8Var;
        int[] iArr = new int[2];
        ks1 ks1Var3 = this.f;
        if (ks1Var3 != null) {
            ks1Var3.getLocationOnScreen(iArr);
        }
        u0aVarArr[0].showAsDropDown(this.fragmentView, b, M, 51);
        u0aVarArr[0].a();
    }

    public final /* synthetic */ void c3() {
        rd7.w1(this.currentAccount).k0(null);
        this.Y.I(0);
        this.Z.I(0);
    }

    public final void c4() {
        int i = 0;
        this.R.z0.setReordering(false);
        as8 as8Var = this.R;
        ofa ofaVar = as8Var.z0;
        if (as8Var.k1 != null && ofaVar != null) {
            boolean q0 = as8Var.q0();
            ArrayList arrayList = new ArrayList();
            ArrayList<Integer> tabIds = ofaVar.getTabIds();
            int size = tabIds.size();
            while (i < size) {
                Integer num = tabIds.get(i);
                i++;
                upc a0 = yga.a0(num.intValue(), q0);
                if (a0 != null) {
                    arrayList.add(a0);
                }
            }
        }
        this.R.T1(true);
        this.N5.animate().translationY(pm.M(69.0f)).setDuration(180L).setInterpolator(q33.h).withEndAction(new i76(this, (byte) 18)).start();
        d41.b0(this).Q(R.raw.contact_check, 36, "Tab order changed.").j();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        if (this.R.B0()) {
            return super.canBeginSlide();
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void clearViews() {
        this.B6 = null;
        super.clearViews();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final org.telegram.ui.ActionBar.a createActionBar(Context context) {
        hm5 hm5Var;
        hm5 hm5Var2;
        LaunchActivity launchActivity;
        iu1 iu1Var;
        oz3 oz3Var;
        org.telegram.ui.ActionBar.e lastFragment = this.parentLayout.getLastFragment();
        if ((lastFragment instanceof ku1) && (iu1Var = ((ku1) lastFragment).Na) != null && (oz3Var = iu1Var.f) != null && (oz3Var == null || oz3Var.h() == null)) {
            this.D0 = lastFragment.getResourceProvider();
        }
        s30 s30Var = new s30(this, context, this.D0, (byte) 6);
        boolean z = true;
        s30Var.setForceSkipTouches(true);
        s30Var.setBackgroundColor(0);
        s30Var.L(this.B6 != null ? 553648127 : eve.u0(eve.Z7, this.D0), false);
        int i = eve.p8;
        s30Var.M(eve.u0(i, this.D0), false);
        s30Var.M(eve.u0(i, this.D0), true);
        s30Var.setCastShadows(false);
        s30Var.setAddToContainer(false);
        s30Var.setClipContent(true);
        if (!this.M0 && (((hm5Var = this.parentLayout) == null || !((ActionBarLayout) hm5Var).b) && ((pm.S1() || this.inBubbleMode) && (!pm.S1() || this.inBubbleMode || (hm5Var2 = this.parentLayout) == null || (launchActivity = LaunchActivity.N1) == null || hm5Var2 != launchActivity.u0)))) {
            z = false;
        }
        s30Var.setOccupyStatusBar(z);
        if (!this.M0) {
            s30Var.setBackButtonDrawable(new ye0(false));
            s30Var.getBackButton().setTranslationX(pm.M(2.0f));
            ImageView backButton = s30Var.getBackButton();
            backButton.setOnLongClickListener(new u0(this, backButton, (byte) 8));
            return s30Var;
        }
        s30Var.setBackButtonDrawable(new ye0(false));
        s30Var.getBackButton().setTranslationX(pm.M(2.0f));
        s30Var.e.setContentDescription(md6.M0(2131746031, null));
        s30Var.e.setImageResource(R.drawable.outline_header_qr_24);
        s30Var.e.setColorFilter(eve.u0(i, this.D0), PorterDuff.Mode.SRC_IN);
        s30Var.e.setOnClickListener(new gr8(this, (byte) 5));
        return s30Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v237, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v242 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v4, types: [boolean, byte, int] */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r5v71 */
    /* JADX WARN: Type inference failed for: r5v72, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r5v78 */
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        int i;
        x8d x8dVar;
        nlb nlbVar;
        ?? r12;
        dsb dsbVar;
        int i2;
        Object obj;
        ave aveVar;
        int i3;
        ?? r5;
        int i4;
        x8d x8dVar2;
        xnb xnbVar;
        iu1 iu1Var;
        oz3 oz3Var;
        eve.V(context);
        ?? r0 = 0;
        eve.H(context, false);
        org.telegram.ui.ActionBar.e lastFragment = this.parentLayout.getLastFragment();
        if ((lastFragment instanceof ku1) && (iu1Var = ((ku1) lastFragment).Na) != null && (oz3Var = iu1Var.f) != null && (oz3Var == null || oz3Var.h() == null)) {
            this.D0 = lastFragment.getResourceProvider();
        }
        this.X1 = 0;
        this.Y1 = 1.0f;
        this.a2 = false;
        this.hasOwnBackground = true;
        this.T1 = r2();
        this.actionBar.setActionBarMenuOnItemClick(new zs8(this, context));
        as8 as8Var = this.R;
        if (as8Var != null) {
            as8Var.S0();
        }
        long j = this.l1;
        if (j == 0) {
            j = this.h1;
            if (j == 0) {
                j = -this.i1;
            }
        }
        this.fragmentView = new bt8(this, context);
        vrf vrfVar = new vrf(this.fragmentView);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        bn0 bn0Var = this.g7;
        bn0Var.e(vrfVar, viewGroup);
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        if (this.v1) {
            this.H5 = new FrameLayout(context);
            this.I5 = new FrameLayout[2];
            this.L5 = new e61[2];
            this.Z5 = new eg8[2];
            int i5 = 0;
            for (int i6 = 2; i5 < i6; i6 = 2) {
                eg8[] eg8VarArr = this.Z5;
                eg8 eg8Var = new eg8(context);
                eg8VarArr[i5] = eg8Var;
                zm0 b = getBaseSimpleGlass().c.b(eg8Var, new sm0(eve.X5, this.D0));
                b.r(pm.M(8.0f));
                b.s(pm.M(22.0f));
                eg8Var.setBackground(b);
                this.I5[i5] = new FrameLayout(context);
                this.L5[i5] = new e61(context, this.D0);
                this.L5[i5].setRoundRadius(pm.M(19.0f));
                this.L5[i5].setUseWrapContent(true);
                this.L5[i5].setPadding(pm.M(16.0f), r0, pm.M(16.0f), r0);
                if (i5 == 0) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
                    this.J5 = spannableStringBuilder;
                    spannableStringBuilder.setSpan(new jm2(R.drawable.filled_premium_camera), r0, 1, 33);
                    this.J5.append((CharSequence) "  ").append((CharSequence) md6.L0(2131744192));
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("c");
                    this.K5 = spannableStringBuilder2;
                    spannableStringBuilder2.setSpan(new jm2(R.drawable.filled_add_album), r0, 1, 33);
                    this.K5.append((CharSequence) "  ").append((CharSequence) md6.L0(2131744187));
                    this.L5[i5].h(this.J5, r0);
                } else {
                    this.L5[i5].h(md6.L0(2131743847), r0);
                }
                eg8Var.setOnClickListener(new v0(this, i5, (byte) 21));
                bai.b(eg8Var, 0.02f, 1.2f);
                this.L5[i5].setStateListAnimator(null);
                eg8Var.addView(this.L5[i5], f2i.e(-2, -1, 17));
                this.I5[i5].addView(eg8Var, f2i.e(-2, 60, 1));
                this.H5.addView(this.I5[i5], f2i.e(-1, -1, 87));
                if (i5 == 1 || !getMessagesController().p5()) {
                    M3(this.I5[i5], 1.0f);
                }
                i5++;
                r0 = 0;
            }
        }
        nlb nlbVar2 = this.y2;
        ArrayList arrayList = (nlbVar2 == null || (xnbVar = nlbVar2.participants) == null || xnbVar.participants.size() <= 5) ? null : this.G2;
        if (this.A1) {
            i = 6;
        } else if (!this.w1 || (((x8dVar = this.z2) == null || x8dVar.stargifts_count <= 0) && ((nlbVar = this.y2) == null || nlbVar.stargifts_count <= 0))) {
            i = this.u1 ? 10 : arrayList != null ? 7 : -1;
        } else {
            this.z1 = true;
            i = 14;
        }
        b2(context);
        long j2 = j;
        sga sgaVar = this.U;
        x8d x8dVar3 = this.z2;
        as8 as8Var2 = new as8(this, context, j2, sgaVar, x8dVar3 != null ? x8dVar3.common_chats_count : 0, this.G2, this.y2, x8dVar3, i, this.B1, this, this, this.D0, getBaseSimpleGlass().c);
        this.R = as8Var2;
        as8Var2.setLayoutParams(new l89(-1, -1));
        byte b2 = 4;
        byte b3 = 3;
        if (this.h1 == 0 || this.u0 == null || this.v1) {
            this.f0 = new qw8(context);
            eu8 eu8Var = new eu8(context);
            this.g0 = eu8Var;
            this.f0.setTrailingView(eu8Var);
            ju8 ju8Var = this.a6;
            if (ju8Var != null) {
                this.f0.setGlassFactory(ju8Var.c);
            }
            this.g0.setOnClickListener(new gr8(this, b3));
            this.f0.setColor(this.B6);
            x8d x8dVar4 = this.z2;
            if (x8dVar4 != null && (dsbVar = x8dVar4.saved_music) != null) {
                this.f0.setMusicDocument(dsbVar);
            }
            this.f0.setOnClickListener(new gr8(this, b2));
            this.d0 = new ar8(context, pm.M(74.0f));
            K3();
            r12 = 0;
            y4(false);
            this.d0.setOnActionClickListener(new br8(this, b2));
        } else {
            r12 = 0;
        }
        yja E = this.simpleActionBar.E();
        if (this.h1 == getUserConfig().n && !this.v1 && wu2.r(this.currentAccount).v(7) == null) {
            wu2.r(this.currentAccount).C();
        }
        byte b4 = 20;
        if (this.u0 != null && !this.v1) {
            zja a = E.a(32, R.drawable.outline_header_search);
            a.N();
            a.L(new m30(this, b4));
            this.X0 = a;
            a.setContentDescription(md6.L0(2131745288));
            this.X0.setSearchFieldHint(md6.L0(2131745288));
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
        zja a2 = E.a(16, R.drawable.profile_video);
        this.U0 = a2;
        a2.setContentDescription(md6.L0(2131742962));
        if (this.i1 != 0) {
            this.T0 = E.a(15, R.drawable.msg_voicechat2);
            boolean W = lc2.W(this.I2);
            zja zjaVar = this.T0;
            if (W) {
                zjaVar.setContentDescription(md6.L0(2131742793));
            } else {
                zjaVar.setContentDescription(md6.L0(2131742652));
            }
        } else {
            zja a3 = E.a(15, R.drawable.call);
            this.T0 = a3;
            a3.setContentDescription(md6.L0(2131752577));
        }
        if (this.v1) {
            zja a4 = E.a(41, R.drawable.group_edit_profile);
            this.V0 = a4;
            a4.setContentDescription(md6.L0(2131751258));
        } else {
            zja a5 = E.a(12, R.drawable.group_edit_profile);
            this.V0 = a5;
            a5.setContentDescription(md6.L0(2131751258));
        }
        zja a6 = E.a(10, R.drawable.ic_ab_other);
        this.W0 = a6;
        a6.setSubMenuDelegate(new bs8(this));
        ImageView imageView = new ImageView(context);
        this.b1 = imageView;
        fwe.s(imageView, eve.p8, this.D0, PorterDuff.Mode.MULTIPLY);
        pm.V3(0.8f, this.b1, r12, r12);
        this.b1.setImageResource(R.drawable.msg_mini_autodelete_timer);
        this.W0.addView(this.b1, f2i.d(12, 12.0f, 19, 8.0f, 2.0f, 0.0f, 0.0f));
        this.W0.setContentDescription(md6.L0(2131754834));
        this.W0.M(bn0Var, n3h.h(this.resourceProvider));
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
            obj = this.s.getTag();
            i2 = K0;
        }
        Y1(r12);
        this.d = new qt8(this, context);
        this.e = new au8(this, context);
        md0 md0Var = new md0();
        this.t0 = md0Var;
        md0Var.p = 2.3809524f;
        md0Var.l = true;
        this.fragmentView.setWillNotDraw(r12);
        bt8 bt8Var = (bt8) this.fragmentView;
        this.B5 = bt8Var;
        bt8Var.setClipChildren(r12);
        cs8 cs8Var = new cs8(this, context, this.D0);
        this.a = cs8Var;
        cs8Var.setLegacySections(r12);
        this.a.z1();
        cs8 cs8Var2 = this.a;
        cs8Var2.getClass();
        cs8Var2.setSectionsOverscanTop(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + pm.m);
        this.a.setVerticalScrollBarEnabled(r12);
        hqf hqfVar = new hqf(this.a, (ViewGroup) this.fragmentView, new he5(this, (byte) 1));
        hqfVar.h = true;
        es8 es8Var = new es8(this);
        this.a.setItemAnimator(es8Var);
        es8Var.e = (short) 320;
        es8Var.d = (short) 320;
        es8Var.c = (short) 320;
        es8Var.m = r12;
        es8Var.C = r12;
        q33 q33Var = q33.h;
        es8Var.o(q33Var);
        this.a.setClipToPadding(r12);
        this.a.setClipChildren(r12);
        this.a.setHideIfEmpty(r12);
        fs8 fs8Var = new fs8(this);
        this.c = fs8Var;
        fs8Var.i1(1);
        fs8 fs8Var2 = this.c;
        fs8Var2.r = r12;
        this.a.setLayoutManager(fs8Var2);
        this.a.setGlowColor(r12);
        this.a.setAdapter(this.d);
        frameLayout.addView(this.a, f2i.e(-1, -1, 51));
        this.a.setOnItemClickListener(new tt0((Object) this, (Object) context, j2, (byte) 6));
        this.a.setOnItemLongClickListener(new hs8(this, context));
        if (this.u1 || this.w1 || this.A1) {
            C4();
            Q();
            this.H6 = true;
            this.F6 = this.V4;
            this.G6 = r12;
        }
        if (this.X0 != null) {
            a89 a89Var = new a89(context);
            this.b = a89Var;
            a89Var.setVerticalScrollBarEnabled(r12);
            this.b.setLayoutManager(new h66(1, r12));
            fwe.H(this.b, eve.Y7, this.D0);
            this.b.setAdapter(this.e);
            aveVar = null;
            this.b.setItemAnimator(null);
            this.b.setVisibility(8);
            this.b.setLayoutAnimation(null);
            fwe.h(eve.X5, this.D0, this.b);
            frameLayout.addView(this.b, f2i.e(-1, -1, 51));
            this.b.setOnItemClickListener(new ah4(this, (byte) 28));
            this.b.setOnItemLongClickListener(new br8(this, (byte) 5));
            this.b.setOnScrollListener(new is8(this, r12));
            this.b.x1(1, true);
            r0b r0bVar = new r0b(context);
            this.S = r0bVar;
            r0bVar.setAnimateLayoutChange(true);
            this.S.e.setVisibility(8);
            this.S.setVisibility(8);
            frameLayout.addView(this.S);
            this.e.H();
        } else {
            aveVar = null;
        }
        if (this.H1 != 0) {
            i3 = i2;
            jlb O0 = getMessagesController().O0(Long.valueOf(this.H1));
            if (this.K2 == null) {
                a3e a3eVar = new a3e();
                a3eVar.channel = rd7.k1(O0);
                a3eVar.participant = getMessagesController().n1(this.h1);
                getConnectionsManager().sendRequest(a3eVar, new nr8(this, b2));
            }
            eg8 eg8Var2 = new eg8(context, (byte) 3);
            eg8Var2.setWillNotDraw(r12);
            eg8Var2.setPadding(r12, r12, r12, pm.n);
            frameLayout.addView(eg8Var2, f2i.a(-1.0f, (pm.n / pm.p) + 51.0f, 83));
            eg8Var2.setOnClickListener(new pr8(this, O0, r12));
            TextView textView = new TextView(context);
            fwe.X(textView, eve.j7, this.D0);
            textView.setTextSize(1, 15.0f);
            textView.setGravity(17);
            textView.setTypeface(pm.o());
            textView.setText(md6.L0(2131753682));
            eg8Var2.addView(textView, f2i.d(-2, -2.0f, 17, 0.0f, 1.0f, 0.0f, 0.0f));
            this.a.setPadding(r12, r2(), r12, pm.M(48.0f));
            this.a.setBottomGlowOffset(pm.M(48.0f));
        } else {
            i3 = i2;
            this.a.setPadding(r12, r2(), r12, r12);
        }
        du8 du8Var = new du8(this, context);
        this.g1 = du8Var;
        du8Var.a(this.B6, r12);
        this.g1.setBackgroundColor(getThemedColor(eve.U6));
        frameLayout.addView(this.g1);
        no noVar = new no(context);
        this.h0 = noVar;
        noVar.setPivotX(pm.M(30.0f));
        this.h0.setPivotY(pm.M(30.0f));
        this.b0 = new ks5((byte) 19, context, this);
        this.c0 = new ey9((byte) 26, context, (Object) this);
        ImageReceiver imageReceiver = new ImageReceiver(this.c0);
        this.G5 = imageReceiver;
        imageReceiver.o0(pm.M(11.0f));
        pm.V3(1.0f, this.c0, true, r12);
        this.c0.setClipChildren(r12);
        frameLayout.addView(this.c0, f2i.d(-1, -1.0f, 8388611, 0.0f, 0.0f, 0.0f, 0.0f));
        this.b0.setPivotX(0.0f);
        this.b0.setPivotY(0.0f);
        ew8 ew8Var = new ew8(context);
        this.x0 = ew8Var;
        ew8Var.setClipChildren(r12);
        this.b0.setClipChildren(r12);
        this.x0.addView(this.b0, f2i.e(100, 100, 51));
        this.c0.addView(this.x0, f2i.c(-1.0f, -1));
        js8 js8Var = new js8(context);
        this.i0 = js8Var;
        js8Var.v(k2());
        this.i0.getImageReceiver().A0 = true;
        this.i0.setRoundRadiusForExpand(C2());
        this.i0.setPivotX(0.0f);
        this.i0.setPivotY(0.0f);
        this.b0.addView(this.i0, f2i.c(-1.0f, -1));
        this.i0.setOnClickListener(new gr8(this, (byte) 10));
        this.i0.setHasStories(j3());
        this.i0.setOnLongClickListener(new lu(this, (byte) 12));
        vd5 vd5Var = new vd5(this, context);
        this.k0 = vd5Var;
        vd5Var.setSize(pm.M(26.0f));
        this.k0.setProgressColor(-1);
        this.k0.setNoProgress(r12);
        this.b0.addView(this.k0, f2i.c(-1.0f, -1));
        ImageView imageView2 = new ImageView(context);
        this.l0 = imageView2;
        imageView2.setPadding(pm.M(10.0f), pm.M(10.0f), pm.M(5.0f), pm.M(5.0f));
        ImageView imageView3 = this.l0;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType);
        this.l0.setAlpha(0.0f);
        this.l0.setScaleX(0.85f);
        this.l0.setScaleY(0.85f);
        ImageView imageView4 = this.l0;
        zze zzeVar = new zze(context, aveVar);
        this.p0 = zzeVar;
        imageView4.setImageDrawable(zzeVar);
        this.l0.setTranslationY(-1.0f);
        frameLayout.addView(this.l0, f2i.e(34, 34, 51));
        ImageView imageView5 = new ImageView(context);
        this.m0 = imageView5;
        imageView5.setScaleType(scaleType);
        this.m0.setAlpha(0.0f);
        this.m0.setImageDrawable(new lm0());
        frameLayout.addView(this.m0, f2i.e(16, 16, 51));
        ImageView imageView6 = new ImageView(context);
        this.n0 = imageView6;
        imageView6.setImageResource(R.drawable.star_small_outline);
        fwe.s(this.n0, eve.m8, this.D0, PorterDuff.Mode.SRC_IN);
        this.n0.setAlpha(0.0f);
        this.n0.setScaleY(0.0f);
        this.n0.setScaleX(0.0f);
        frameLayout.addView(this.n0, f2i.e(20, 20, 51));
        ImageView imageView7 = new ImageView(context);
        this.o0 = imageView7;
        imageView7.setImageResource(R.drawable.star_small_inner);
        this.o0.setAlpha(0.0f);
        this.o0.setScaleY(0.0f);
        this.o0.setScaleX(0.0f);
        frameLayout.addView(this.o0, f2i.e(20, 20, 51));
        E4();
        Z3(r12, r12);
        ja5 ja5Var = this.r0;
        if (ja5Var != null) {
            ja5Var.K();
        }
        ou8 ou8Var = this.q0;
        if (ou8Var != null) {
            ou8Var.c();
        }
        this.Q = new rt8(this, context);
        ou8 ou8Var2 = new ou8(context);
        this.q0 = ou8Var2;
        ou8Var2.setSize(k2());
        long j3 = this.h1;
        if (j3 == 0) {
            j3 = -this.i1;
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        long j4 = j3;
        cs8 cs8Var3 = this.a;
        js8 js8Var2 = this.i0;
        getClassGuid();
        this.r0 = new ja5(this, context, j4, aVar, cs8Var3, js8Var2, this.Q, this.q0);
        if (this.h1 != getUserConfig().n && (x8dVar2 = this.z2) != null) {
            this.C5 = x8dVar2.profile_photo == null ? 0.0f : 1.0f;
        }
        if (!this.t1) {
            this.r0.setChatInfo(this.y2);
        }
        this.c0.addView(this.r0);
        this.c0.addView(this.q0, f2i.c(138.0f, -1));
        this.c0.addView(this.Q);
        ar8 ar8Var = this.d0;
        if (ar8Var != null) {
            this.c0.addView(ar8Var, f2i.c(-1.0f, -1));
        }
        qw8 qw8Var = this.f0;
        if (qw8Var != null) {
            this.c0.addView(qw8Var, f2i.c(-1.0f, -1));
            this.c0.addView(this.g0, f2i.c(-1.0f, -1));
        }
        this.i0.setAvatarsViewPager(this.r0);
        st8 st8Var = new st8(this, context);
        this.s0 = st8Var;
        this.c0.addView(st8Var, f2i.c(-1.0f, -1));
        frameLayout.addView(this.actionBar);
        ks1 ks1Var = new ks1((byte) 3, context, this);
        this.f = ks1Var;
        ks1Var.setTextColor(getThemedColor(eve.ei));
        this.f.setPadding(r12, pm.M(6.0f), r12, pm.M(4.0f));
        this.f.setTextSizePx(pm.M(17.5f));
        this.f.setGravity(3);
        this.f.setTypeface(pm.o());
        this.f.setLeftDrawableTopPadding(-pm.M(1.3f));
        this.f.setPivotX(0.0f);
        this.f.setPivotY(0.0f);
        this.f.setScrollNonFitText(true);
        this.f.setFocusable(true);
        this.f.setEllipsizeByGradient(true);
        this.c0.addView(this.f, f2i.d(-2, -2.0f, 51, 109.0f, -6.0f, 0.0f, 0.0f));
        ks8 ks8Var = new ks8(this, context);
        this.r = ks8Var;
        ks8Var.setEllipsizeByGradient(true);
        this.r.setTextColor(N1(getThemedColor(eve.v8), null));
        this.r.setTextSizePx(pm.M(13.5f));
        this.r.setGravity(3);
        this.r.setPivotX(pm.M(8.0f));
        this.r.setPivotY(pm.M(8.0f));
        this.r.setPadding(pm.M(4.0f), pm.M(2.0f), pm.M(4.0f), pm.M(2.0f));
        this.r.setFocusable(true);
        this.c0.addView(this.r, f2i.d(-2, -2.0f, 51, 105.0f, -2.0f, 4.0f, 0.0f));
        V1();
        this.c0.addView(this.h0);
        nta ntaVar = new nta(context);
        this.W = ntaVar;
        ntaVar.setLayoutParams(f2i.d(32, 32.0f, 3, 103.0f, -2.0f, 0.0f, 0.0f));
        this.W.setResourcesProvider(this.D0);
        W1();
        this.W.setDelegate(new br8(this, (byte) 8));
        this.W.setOnClickListener(new gr8(this, (byte) 11));
        x8d x8dVar5 = this.z2;
        if (x8dVar5 != null) {
            this.W.set(x8dVar5.stars_rating);
        }
        this.c0.addView(this.W);
        this.y0 = new ls8(this, context, this.currentAccount, a(), this.t1, this.b0, this.i0, this.D0, context);
        F4(r12);
        x8d x8dVar6 = this.z2;
        if (x8dVar6 != null) {
            this.y0.setStories(x8dVar6.stories);
        } else {
            nlb nlbVar3 = this.y2;
            if (nlbVar3 != null) {
                this.y0.setStories(nlbVar3.stories);
            }
        }
        js8 js8Var3 = this.i0;
        if (js8Var3 != null) {
            js8Var3.setHasStories(j3());
        }
        this.c0.addView(this.y0, f2i.c(-1.0f, -1));
        aw8 aw8Var = new aw8(context, this.currentAccount, a(), this.b0, this.i0);
        this.z0 = aw8Var;
        aw8Var.setBubbles(this.P5);
        this.z0.setClubColor(new xr8(this, r12));
        this.z0.setLensBackground(new br8(this, (byte) 12));
        this.c0.addView(this.z0, (int) r12, f2i.c(-1.0f, -1));
        View frontLayer = this.z0.getFrontLayer();
        if (frontLayer != null) {
            ey9 ey9Var = this.c0;
            r5 = 1;
            ey9Var.addView(frontLayer, ey9Var.indexOfChild(this.x0) + 1, f2i.c(-1.0f, -1));
        } else {
            r5 = 1;
        }
        B4(r5);
        p39 p39Var = new p39(context);
        this.s = p39Var;
        if (this.d0 != null) {
            p39Var.setVisibility(8);
        }
        K4();
        if (this.h1 == 0) {
            this.s.setImageResource(R.drawable.profile_discuss);
            this.s.setContentDescription(md6.L0(2131742902));
        } else if (this.u0 != null) {
            this.Y = new n39(R.raw.camera_outline, pm.M(56.0f), pm.M(56.0f), false, null);
            this.Z = new n39(R.raw.camera_outline, pm.M(42.0f), pm.M(42.0f), false, null);
            ar8 ar8Var2 = this.d0;
            if (ar8Var2 != null) {
                ar8Var2.e();
                this.d0.a();
                this.d0.b();
                this.d0.c();
                ar8 ar8Var3 = this.d0;
                if (ar8Var3.J) {
                    ar8Var3.J = r12;
                    ar8Var3.d();
                }
            } else {
                this.s.setAnimation(this.Y);
                this.s.setContentDescription(md6.L0(2131754901));
                this.s.setPadding(pm.M(2.0f), r12, r12, pm.M(2.0f));
            }
        } else {
            ar8 ar8Var4 = this.d0;
            if (ar8Var4 != 0) {
                ar8Var4.o(r12, r5);
            }
            this.s.setImageResource(R.drawable.profile_newmsg);
            this.s.setContentDescription(md6.L0(2131754814));
        }
        this.s.setScaleType(scaleType);
        frameLayout.addView(this.s, f2i.d(60, 60.0f, 53, 0.0f, 0.0f, 16.0f, 0.0f));
        this.s.setOnClickListener(new gr8(this, r12));
        k3(r12);
        if (i3 != -1 && obj != null) {
            this.s.setTag(Integer.valueOf((int) r12));
            this.s.setScaleX(0.2f);
            this.s.setScaleY(0.2f);
            this.s.setAlpha(0.0f);
        }
        this.a.setOnScrollListener(new is8(this, r5));
        UndoView undoView = new UndoView(context, null, r12, this.D0);
        this.P = undoView;
        frameLayout.addView(undoView, f2i.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        byte b5 = 2;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.n2 = ofFloat;
        ofFloat.addUpdateListener(new hr8(this, r12));
        this.n2.setInterpolator(q33Var);
        this.n2.addListener(new ms8(this, r12));
        C4();
        o0();
        yh5 yh5Var = new yh5(getContext(), 3);
        yh5Var.r(r5);
        yh5Var.h = pm.M(310.0f);
        yh5Var.d = 2300L;
        yh5Var.a0 = r5;
        yh5Var.e = r5;
        yh5Var.o(11.0f, 6.0f, 11.0f, 7.0f);
        yh5Var.y0 = pm.M(4.0f);
        this.a0 = yh5Var;
        yh5Var.setPadding(pm.M(8.0f), r12, pm.M(8.0f), r12);
        this.a0.l(getBaseSimpleGlass().c, null);
        frameLayout.addView(this.a0, f2i.e(-1, jq7.f2, 55));
        this.R.setForwardRestrictedHint(this.a0);
        ta5 ta5Var = new ta5(this, (ViewGroup) getParentActivity().getWindow().getDecorView(), frameLayout, r5);
        this.h5 = ta5Var;
        ta5Var.E = new os8(this);
        this.r0.setPinchToZoomHelper(this.h5);
        this.B0.setAlpha(r12);
        this.C0.setColor(getThemedColor(eve.c6));
        H4();
        zf8 zf8Var = new zf8((byte) 3, context, this);
        this.X = zf8Var;
        int i7 = eve.X5;
        zf8Var.setForeground(new ColorDrawable(im2.p(getThemedColor(i7), 100)));
        this.X.setFocusable((boolean) r12);
        this.X.setImportantForAccessibility(2);
        this.X.setOnClickListener(new gr8(this, r5));
        this.X.setVisibility(8);
        this.X.setFitsSystemWindows(r5);
        this.B5.addView(this.X, f2i.c(-1.0f, -1));
        a2();
        if (this.v1) {
            i4 = 87;
            this.B5.addView(this.H5, f2i.e(-1, 60, 87));
        } else {
            i4 = 87;
        }
        ar8 ar8Var5 = this.d0;
        if (ar8Var5 != null && ar8Var5.k()) {
            this.S0 = new ImageView(context);
            this.S0.setScaleType(scaleType);
            this.S0.setImageResource(R.drawable.call);
            this.S0.setVisibility(8);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(pm.M(48.0f), org.telegram.ui.ActionBar.a.getCurrentActionBarHeight());
            layoutParams.topMargin = this.actionBar.getOccupyStatusBar() ? pm.m : r12;
            layoutParams.setMarginEnd(layoutParams.width);
            layoutParams.gravity = 8388613;
            frameLayout.addView(this.S0, layoutParams);
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.N5 = frameLayout2;
        fwe.h(i7, this.D0, frameLayout2);
        View view = new View(context);
        fwe.h(eve.X6, this.D0, view);
        this.N5.addView(view, f2i.d(-1, 1.0f / pm.p, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.O5 = new e61(context, this.D0);
        this.O5.h(md6.L0(2131745475), r12);
        this.N5.addView(this.O5, f2i.d(-1, 48.0f, jq7.D1, 10.0f, (1.0f / pm.p) + 10.0f, 10.0f, 10.0f));
        this.O5.setOnClickListener(new gr8(this, b5));
        this.N5.setVisibility(8);
        this.N5.setTranslationY(pm.M(69.0f));
        this.B5.addView(this.N5, f2i.e(-1, -2, i4));
        this.h7 = new vh0(this, hqfVar, (byte) 8);
        Y3();
        View view2 = this.fragmentView;
        br8 br8Var = new br8(this, (byte) 3);
        WeakHashMap weakHashMap = eqf.a;
        wpf.i(view2, br8Var);
        return this.fragmentView;
    }

    public final void d2(float f) {
        ValueAnimator ofFloat;
        boolean z = f > 0.0f;
        this.fragmentView.invalidate();
        AnimatorSet animatorSet = this.E6;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.E6 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        if (z) {
            ofFloat = ValueAnimator.ofFloat(0.0f, f);
            arrayList.add(ofFloat);
        } else {
            ofFloat = ValueAnimator.ofFloat(this.B0.getAlpha() / 255.0f, 0.0f);
            arrayList.add(ofFloat);
        }
        ofFloat.addUpdateListener(new hr8(this, (byte) 3));
        this.E6.playTogether(arrayList);
        this.E6.setDuration(z ? 150L : 220L);
        if (!z) {
            this.E6.addListener(new ms8(this, (byte) 6));
        }
        this.E6.start();
    }

    public final void d3(w8d w8dVar) {
        if (this.d4 >= 0) {
            if (this.V4 == -1) {
                C4();
                this.d.f();
            } else {
                w4(false, false);
            }
        }
        if (this.V4 == -1) {
            if (this.r2 || pm.S1()) {
                this.a.setPadding(0, r2(), 0, 0);
                this.n2.cancel();
                float[] fArr = this.q2;
                fArr[0] = 1.0f;
                fArr[1] = 0.0f;
                L3(1.0f);
                this.T1 = r2();
            } else {
                int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? pm.m : 0);
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.a.getMeasuredWidth(), TLObject.FLAG_30);
                int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(this.a.getMeasuredHeight(), 0);
                int i = 0;
                int i2 = 0;
                while (true) {
                    qt8 qt8Var = this.d;
                    if (i >= qt8Var.e.R2) {
                        break;
                    }
                    z89 a = qt8Var.a(null, qt8Var.d(i));
                    View view = a.a;
                    this.d.t(a, i);
                    view.measure(makeMeasureSpec, makeMeasureSpec2);
                    i2 += view.getMeasuredHeight();
                    i++;
                }
                int max = Math.max(0, this.fragmentView.getMeasuredHeight() - ((r2() + i2) + currentActionBarHeight));
                cs8 cs8Var = this.a;
                cs8Var.setPadding(0, cs8Var.getPaddingTop(), 0, max);
            }
        }
        this.P.m(this.l1, w8dVar, 8);
    }

    public final void d4() {
        if (!this.t2) {
            ks8 ks8Var = this.r;
            if (ks8Var != null) {
                Object tag = ks8Var.getTag();
                boolean z = tag instanceof Integer;
                ks8 ks8Var2 = this.r;
                if (z) {
                    ks8Var2.setTextColor(N1(eve.u0(((Integer) tag).intValue(), this.D0), Boolean.valueOf(this.N0[0])));
                } else {
                    ks8Var2.setTextColor(N1(eve.u0(eve.v8, this.D0), Boolean.TRUE));
                }
            }
            Drawable drawable = this.x;
            if (drawable != null) {
                drawable.setColorFilter(this.B6 != null ? -1 : eve.u0(eve.ad, this.D0), PorterDuff.Mode.MULTIPLY);
            }
            tt9 tt9Var = this.O;
            if (tt9Var != null) {
                tt9Var.b(eve.u0(eve.b8, this.D0));
            }
            ks1 ks1Var = this.f;
            if (ks1Var != null) {
                ks1Var.setTextColor(eve.u0(eve.ei, this.D0));
            }
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null) {
                aVar.M(this.B6 == null ? eve.u0(eve.p8, this.D0) : -1, false);
                this.actionBar.L(this.B6 != null ? 553648127 : eve.u0(eve.Z7, this.D0), false);
            }
        }
        j4();
        J4();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        qnb qnbVar;
        qt8 qt8Var;
        hm5 hm5Var;
        nlb nlbVar;
        w8d b2;
        nlb nlbVar2;
        nlb nlbVar3;
        jlb jlbVar;
        cs8 cs8Var;
        cs8 cs8Var2;
        k79 k79Var;
        byte b = 22;
        if (i == jq7.K5 || i == jq7.v3) {
            if (lc2.R(rd7.w1(this.currentAccount).O0(Long.valueOf(this.i1)))) {
                getMessagesController().S1().j(a(), new rn0(b), false, this.D0);
                return;
            }
            return;
        }
        int i3 = 0;
        r8 = false;
        boolean z = false;
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = rd7.A5;
            Object[] objArr2 = ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0 && (intValue & TLObject.FLAG_19) == 0) ? false : true;
            if (this.h1 != 0) {
                if (objArr2 != false) {
                    B4(true);
                }
                if ((intValue & 1024) == 0 || (cs8Var2 = this.a) == null || (k79Var = (k79) cs8Var2.O(this.K3, false)) == null) {
                    return;
                }
                this.d.t(k79Var, this.K3);
                return;
            }
            if (this.i1 != 0) {
                int i5 = intValue & TLObject.FLAG_13;
                if (i5 != 0 || (intValue & 8) != 0 || (intValue & 16) != 0 || (intValue & 32) != 0 || (intValue & 4) != 0 || (524288 & intValue) != 0) {
                    if (i5 != 0) {
                        w4(true, false);
                    } else {
                        z4(true);
                    }
                    B4(true);
                }
                if (!objArr2 == true || (cs8Var = this.a) == null) {
                    return;
                }
                int childCount = cs8Var.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt = this.a.getChildAt(i6);
                    if (childAt instanceof vhf) {
                        ((vhf) childAt).i(intValue);
                    }
                }
                return;
            }
            return;
        }
        if (i == jq7.i1) {
            Long l = (Long) objArr[0];
            if (this.y2 == null || (jlbVar = this.I2) == null || jlbVar.id != l.longValue()) {
                return;
            }
            this.y2.online_count = ((Integer) objArr[1]).intValue();
            z4(true);
            B4(false);
            return;
        }
        if (i == jq7.N || i == jq7.d1) {
            Y1(true);
            return;
        }
        if (i == jq7.c0) {
            if (this.m1) {
                pm.h3(new xo8(this, objArr, (byte) 15));
                return;
            }
            return;
        }
        if (i == jq7.a0) {
            eub eubVar = (eub) objArr[0];
            eub eubVar2 = this.H2;
            if (eubVar2 == null || eubVar.id != eubVar2.id) {
                return;
            }
            this.H2 = eubVar;
            w4(false, false);
            s24 s24Var = this.b2;
            if (s24Var != null) {
                s24Var.j();
                return;
            }
            return;
        }
        if (i == jq7.i0) {
            boolean z2 = this.n1;
            boolean z3 = getMessagesController().C0.indexOfKey(this.h1) >= 0;
            this.n1 = z3;
            if (z2 != z3) {
                Y1(true);
                w4(false, false);
                return;
            }
            return;
        }
        if (i == jq7.x2) {
            Long l2 = (Long) objArr[0];
            if (this.I2 != null) {
                long longValue = l2.longValue();
                jlb jlbVar2 = this.I2;
                if (longValue == jlbVar2.id && lc2.w(14, jlbVar2)) {
                    nlb P0 = rd7.w1(this.currentAccount).P0(l2.longValue());
                    if (P0 != null) {
                        nlb nlbVar4 = this.y2;
                        if (nlbVar4 != null) {
                            P0.participants = nlbVar4.participants;
                        }
                        this.y2 = P0;
                    }
                    as8 as8Var = this.R;
                    if (as8Var != null) {
                        as8Var.setChatInfo(this.y2);
                    }
                    nlb nlbVar5 = this.y2;
                    if (nlbVar5 != null) {
                        j0c j0cVar = nlbVar5.call;
                        boolean z4 = this.s1;
                        if (j0cVar != null ? z4 : !z4) {
                            Y1(false);
                        }
                    }
                    ls8 ls8Var = this.y0;
                    if (ls8Var != null && (nlbVar3 = this.y2) != null) {
                        ls8Var.setStories(nlbVar3.stories);
                    }
                    aw8 aw8Var = this.z0;
                    if (aw8Var != null) {
                        aw8Var.c();
                    }
                    js8 js8Var = this.i0;
                    if (js8Var != null) {
                        js8Var.setHasStories(j3());
                    }
                    if (l2.longValue() != 0) {
                        boolean z5 = i21.a;
                        r7 = (getMessagesController().S3() || (nlbVar2 = this.y2) == null || !nlbVar2.stargifts_available) ? false : true;
                        this.W0.R(38, r7);
                        ar8 ar8Var = this.d0;
                        if (ar8Var != null) {
                            ar8Var.o(3, r7);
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
        if (i == jq7.V) {
            nlb nlbVar6 = (nlb) objArr[0];
            if (this.h1 != 0 && (b2 = getMessagesController().b2(Long.valueOf(this.h1))) != null && nlbVar6.id == b2.linked_community_id) {
                w4(true, false);
            }
            jlb jlbVar3 = this.I2;
            if (jlbVar3 != null && nlbVar6.id == jlbVar3.linked_community_id) {
                w4(true, false);
            }
            if (nlbVar6.id == this.i1) {
                boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
                nlb nlbVar7 = this.y2;
                if ((nlbVar7 instanceof olb) && nlbVar6.participants == null) {
                    nlbVar6.participants = nlbVar7.participants;
                }
                Object[] objArr3 = nlbVar7 == null && (nlbVar6 instanceof olb);
                this.y2 = nlbVar6;
                if (this.p1 == 0) {
                    long j = nlbVar6.migrated_from_chat_id;
                    if (j != 0) {
                        this.p1 = -j;
                        getMediaDataController().g0(0, this.classGuid, this.p1, this.j1, true);
                    }
                }
                h2();
                ja5 ja5Var = this.r0;
                if (ja5Var != null && !this.t1) {
                    ja5Var.setChatInfo(this.y2);
                }
                w4(true, false);
                jlb O0 = getMessagesController().O0(Long.valueOf(this.i1));
                if (O0 != null) {
                    this.I2 = O0;
                    Y1(true);
                }
                s24 s24Var2 = this.b2;
                if (s24Var2 != null) {
                    s24Var2.j();
                }
                if (this.I2.megagroup && (objArr3 != false || !booleanValue)) {
                    n2(true);
                }
                f4();
                H4();
                ls8 ls8Var2 = this.y0;
                if (ls8Var2 != null && (nlbVar = this.y2) != null) {
                    ls8Var2.setStories(nlbVar.stories);
                }
                aw8 aw8Var2 = this.z0;
                if (aw8Var2 != null) {
                    aw8Var2.c();
                }
                js8 js8Var2 = this.i0;
                if (js8Var2 != null) {
                    js8Var2.setHasStories(j3());
                }
                as8 as8Var2 = this.R;
                if (as8Var2 != null) {
                    as8Var2.setChatInfo(this.y2);
                    return;
                }
                return;
            }
            return;
        }
        if (i == jq7.s) {
            removeSelfFromStack(true);
            return;
        }
        if (i == jq7.u) {
            long longValue2 = ((Long) objArr[0]).longValue();
            boolean booleanValue2 = ((Boolean) objArr[1]).booleanValue();
            if (longValue2 == a() && (hm5Var = this.parentLayout) != null && hm5Var.getFragmentStack().contains(this)) {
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
        if (i == jq7.F0) {
            igb igbVar = (igb) objArr[0];
            if (igbVar.user_id == this.h1) {
                this.J2 = igbVar;
                w4(false, false);
                return;
            }
            return;
        }
        byte b3 = 20;
        if (i == jq7.G0) {
            if (((Long) objArr[0]).longValue() == this.h1) {
                x8d x8dVar = (x8d) objArr[1];
                this.z2 = x8dVar;
                nta ntaVar = this.W;
                if (ntaVar != null) {
                    ntaVar.set(x8dVar.stars_rating);
                }
                ls8 ls8Var3 = this.y0;
                if (ls8Var3 != null) {
                    ls8Var3.setStories(this.z2.stories);
                }
                aw8 aw8Var3 = this.z0;
                if (aw8Var3 != null) {
                    aw8Var3.c();
                }
                js8 js8Var3 = this.i0;
                if (js8Var3 != null) {
                    js8Var3.setHasStories(j3());
                }
                as8 as8Var3 = this.R;
                if (as8Var3 != null) {
                    as8Var3.setUserInfo(this.z2);
                }
                if (this.u0 != null) {
                    if (this.d != null && !TextUtils.equals(this.z2.about, this.D2)) {
                        this.d.g(this.a3);
                    }
                    if (this.v1) {
                        w4(false, false);
                    }
                } else {
                    if (this.J1 || this.O0) {
                        this.L1 = true;
                    } else {
                        Y1(true);
                    }
                    w4(false, false);
                    as8 as8Var4 = this.R;
                    if (as8Var4 != null) {
                        as8Var4.setCommonGroupsCount(this.z2.common_chats_count);
                        o0();
                        sga sgaVar = this.U;
                        if (sgaVar == null || sgaVar.H) {
                            resumeDelayedFragmentAnimation();
                            k3(true);
                        }
                    }
                }
                f4();
                H4();
                if (this.A2 == null && !N2()) {
                    mu8 mu8Var = new mu8(this.currentAccount);
                    this.A2 = mu8Var;
                    i76 i76Var = new i76(this, (byte) 19);
                    if (mu8Var.c) {
                        i76Var.run();
                    } else {
                        mu8Var.h.add(i76Var);
                    }
                    this.A2.b(this.z2);
                }
                if (!N2()) {
                    ox6 ox6Var = this.C2;
                    ox6 e = ox6.e(this.currentAccount, this.z2, ox6Var);
                    this.C2 = e;
                    this.B2 = e != ox6Var;
                    if (e != null) {
                        i76 i76Var2 = new i76(this, b3);
                        if (e.c) {
                            i76Var2.run();
                        } else {
                            ((ArrayList) e.j).add(i76Var2);
                        }
                    }
                }
                if (this.W0 != null) {
                    boolean H2 = H2();
                    zja zjaVar = this.W0;
                    if (H2) {
                        zjaVar.T(44);
                    } else {
                        zjaVar.u(44);
                    }
                    x8d x8dVar2 = this.z2;
                    if (!x8dVar2.noforwards_my_enabled && !x8dVar2.noforwards_peer_enabled) {
                        z = true;
                    }
                    this.W0.R(46, z);
                    this.W0.R(47, !z);
                    return;
                }
                return;
            }
            return;
        }
        if (i == jq7.m0) {
            return;
        }
        if (i == 1) {
            if (((Boolean) objArr[2]).booleanValue() || a() != ((Long) objArr[0]).longValue()) {
                return;
            }
            ArrayList arrayList = (ArrayList) objArr[1];
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                n57 n57Var = (n57) arrayList.get(i7);
                if (this.H2 != null) {
                    b9c b9cVar = n57Var.k.action;
                    if ((b9cVar instanceof TLRPC.TL_messageEncryptedAction) && (b9cVar.encryptedAction instanceof kqb) && (qt8Var = this.d) != null) {
                        qt8Var.f();
                    }
                }
            }
            return;
        }
        if (i == jq7.r4) {
            cs8 cs8Var3 = this.a;
            if (cs8Var3 != null) {
                cs8Var3.n1();
                return;
            }
            return;
        }
        if (i == jq7.G4) {
            w4(false, false);
            return;
        }
        if (i == jq7.u1) {
            int i8 = this.g3;
            int i9 = this.e3;
            int i10 = this.c3;
            C4();
            qt8 qt8Var2 = this.d;
            if (qt8Var2 != null) {
                if (i8 == this.g3 && i9 == this.e3 && i10 == this.c3) {
                    return;
                }
                qt8Var2.f();
                return;
            }
            return;
        }
        if (i == jq7.z5) {
            if (this.t1) {
                B4(false);
                return;
            }
            return;
        }
        if (i == jq7.F1) {
            au8 au8Var = this.e;
            if (au8Var != null) {
                au8Var.c = au8.I(this);
                this.e.w.clear();
                this.e.K();
                au8 au8Var2 = this.e;
                au8Var2.J(au8Var2.H);
                return;
            }
            return;
        }
        if (i == jq7.e0) {
            B4(false);
            return;
        }
        if (i == jq7.E5 || i == jq7.O5) {
            js8 js8Var4 = this.i0;
            if (js8Var4 != null) {
                js8Var4.setHasStories(j3());
                this.i0.setRoundRadiusForExpand((int) pm.V1(C2(), 0.0f, this.o2));
            }
            ls8 ls8Var4 = this.y0;
            if (ls8Var4 != null) {
                x8d x8dVar3 = this.z2;
                if (x8dVar3 != null) {
                    ls8Var4.setStories(x8dVar3.stories);
                    return;
                }
                nlb nlbVar8 = this.y2;
                if (nlbVar8 != null) {
                    ls8Var4.setStories(nlbVar8.stories);
                    return;
                }
                return;
            }
            return;
        }
        if (i == jq7.o3) {
            zja zjaVar2 = this.W0;
            if (zjaVar2 != null) {
                jrc R2 = getMessagesController().R2(this.h1);
                if (R2 != null && !(R2 instanceof krc)) {
                    r7 = false;
                }
                zjaVar2.R(20, r7);
            }
            i4();
            return;
        }
        if (i == jq7.o5) {
            i4();
            return;
        }
        if (i == jq7.E3) {
            w4(false, false);
            return;
        }
        if (i == jq7.I3) {
            w4(false, false);
            return;
        }
        if (i == jq7.g4) {
            if (J2()) {
                w4(false, false);
                return;
            }
            return;
        }
        if (i == jq7.J3) {
            w4(false, false);
            return;
        }
        if (i == jq7.A1) {
            if (a() == ((Long) objArr[0]).longValue()) {
                hm5 hm5Var2 = this.parentLayout;
                if (hm5Var2 == null || hm5Var2.getLastFragment() != this) {
                    removeSelfFromStack();
                    return;
                } else {
                    finishFragment();
                    return;
                }
            }
            return;
        }
        if (i == jq7.l3) {
            long longValue3 = ((Long) objArr[0]).longValue();
            if (this.V4 >= 0 || longValue3 != a()) {
                return;
            }
            C4();
            o0();
            qt8 qt8Var3 = this.d;
            if (qt8Var3 != null) {
                qt8Var3.f();
                return;
            }
            return;
        }
        if (i == jq7.M3) {
            if (((Long) objArr[0]).longValue() != a() || N2()) {
                return;
            }
            if (this.V4 >= 0) {
                as8 as8Var5 = this.R;
                if (as8Var5 != null) {
                    as8Var5.T1(true);
                    return;
                }
                return;
            }
            C4();
            o0();
            qt8 qt8Var4 = this.d;
            if (qt8Var4 != null) {
                qt8Var4.f();
            }
            pm.h3(new i76(this, (byte) 21));
            return;
        }
        if (i == jq7.c4) {
            if (((Long) objArr[0]).longValue() != a() || this.h1 <= 0) {
                return;
            }
            x8d c2 = getMessagesController().c2(this.h1);
            if (c2 != null) {
                this.z2 = c2;
            }
            C4();
            o0();
            cs8 cs8Var4 = this.a;
            if (cs8Var4 != null && cs8Var4.g0()) {
                this.a.post(new i76(this, b));
                return;
            }
            qt8 qt8Var5 = this.d;
            if (qt8Var5 != null) {
                qt8Var5.f();
                return;
            }
            return;
        }
        if (i != jq7.d4) {
            return;
        }
        long longValue4 = ((Long) objArr[0]).longValue();
        long longValue5 = ((Long) objArr[1]).longValue();
        jlb jlbVar4 = this.I2;
        if (jlbVar4 == null || jlbVar4.id != longValue4) {
            return;
        }
        String str = (String) objArr[2];
        xj6 xj6Var = this.F1;
        if (xj6Var != null && (qnbVar = (qnb) xj6Var.f(longValue5)) != null) {
            yeb.a(qnbVar, longValue5, str);
        }
        TLRPC.ChannelParticipant channelParticipant = this.K2;
        if (channelParticipant != null && channelParticipant.user_id == longValue5) {
            channelParticipant.rank = str;
        }
        while (true) {
            ArrayList arrayList2 = this.c5;
            if (i3 >= arrayList2.size()) {
                pm.a4(this.a);
                return;
            } else {
                yeb.a((qnb) arrayList2.get(i3), longValue5, str);
                i3++;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void dismissCurrentDialog() {
        jp5 jp5Var = this.u0;
        if (jp5Var == null || !jp5Var.f(this.visibleDialog)) {
            super.dismissCurrentDialog();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean dismissDialogOnPause(Dialog dialog) {
        jp5 jp5Var = this.u0;
        return (jp5Var == null || dialog != jp5Var.c) && super.dismissDialogOnPause(dialog);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override // cl6
    public final o25 e() {
        return getBaseSimpleGlass().e();
    }

    public final void e2(int i, View view) {
        uv5 K = uv5.K(this, view);
        K.Z(this.a.c1(view, false));
        K.w = false;
        K.l(R.drawable.msg_copy, md6.M0(2131751690, null), new i76(this, (byte) 5), this.z2 != null);
        K.b(R.drawable.msg_edit, md6.M0(2131751258, null), new i76(this, (byte) 6), false);
        K.b(R.drawable.msg_delete, md6.M0(2131745852, null), new ff7((Object) this, i, (byte) 11), true);
        K.c0();
    }

    public final void e3(ValueAnimator valueAnimator, float f, boolean z) {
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
        k3(true);
        this.a.setAlpha(f2);
        this.b.setAlpha(1.0f - this.Y1);
        this.b.setScaleX((this.Y1 * 0.05f) + 1.0f);
        this.b.setScaleY((this.Y1 * 0.05f) + 1.0f);
        this.S.setAlpha(1.0f - f2);
        this.b0.setAlpha(f2);
        this.i0.setAlpha(f2);
        ls8 ls8Var = this.y0;
        if (ls8Var != null) {
            ls8Var.setAlpha(f2);
        }
        this.f.setAlpha(f2);
        this.r.setAlpha(this.j6 ? 0.0f : f2);
        this.X0.getSearchField().setAlpha(f3);
        if (z && this.Y1 < 0.7f) {
            zja zjaVar = this.X0;
            if (zjaVar.J.getWidth() != 0 && !zjaVar.e.isFocused()) {
                zjaVar.e.requestFocus();
                pm.J3(zjaVar.e);
            }
        }
        this.X0.getSearchContainer().setVisibility(this.Y1 < 0.5f ? 0 : 8);
        int i = this.Y1 > 0.5f ? 0 : 8;
        zja zjaVar2 = this.W0;
        if (zjaVar2 != null) {
            zjaVar2.setVisibility(i);
            this.W0.setAlpha(f2);
        }
        this.X0.setVisibility(i);
        this.actionBar.G(this.Y1 < 0.5f);
        zja zjaVar3 = this.W0;
        if (zjaVar3 != null) {
            zjaVar3.setAlpha(f2);
        }
        this.X0.setAlpha(f2);
        this.g1.invalidate();
        this.fragmentView.invalidate();
    }

    public final void e4() {
        ks5 ks5Var;
        if (this.d0 == null || this.r == null) {
            return;
        }
        int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? pm.m : 0);
        ar8 ar8Var = this.d0;
        boolean z = this.J1;
        ar8Var.e = z;
        if (z && this.M1 == 2 && (ks5Var = this.b0) != null) {
            this.d0.f = this.b0.getY() + (this.b0.getScaleY() * ks5Var.getHeight());
            this.d0.setAlpha(this.W1);
            ar8 ar8Var2 = this.d0;
            float measuredWidth = this.a.getMeasuredWidth();
            ar8Var2.x = pm.M(74.0f);
            ar8Var2.setTranslationY(measuredWidth);
            ar8Var2.invalidate();
        } else {
            ar8Var.f = -1.0f;
            float f = currentActionBarHeight;
            float M = (this.T1 + f) - pm.M((this.T4 || this.U4) ? 25.0f : 0.0f);
            float min = Math.min(pm.M(74.0f), M - f);
            ar8 ar8Var3 = this.d0;
            ar8Var3.x = min;
            ar8Var3.setTranslationY(M - min);
            ar8Var3.invalidate();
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

    public final boolean f2(final int i, View view) {
        w8d f;
        String str;
        fib fibVar;
        final byte b = 0;
        if (this.v1 && (f = getUserConfig().f()) != null) {
            final x8d x8dVar = this.z2;
            if (x8dVar == null) {
                x8dVar = getMessagesController().c2(f.id);
            }
            if (x8dVar != null) {
                String M0 = md6.M0(2131751690, null);
                String M02 = md6.M0(2131743545, null);
                if (i == this.O3 || i == this.N3 || i == this.a3) {
                    str = x8dVar.about;
                    if (i == this.a3) {
                        M02 = md6.M0(2131753675, null);
                    }
                } else if (i == this.S3) {
                    str = hx7.u0(this.currentAccount, f, x8dVar.business_work_hours);
                    M0 = md6.M0(2131746196, null);
                    M02 = md6.M0(2131752704, null);
                } else if (i == this.T3) {
                    str = x8dVar.business_location.address;
                    M0 = md6.M0(2131746191, null);
                    M02 = md6.M0(2131752636, null);
                } else if (i == this.P3) {
                    str = hif.p(f);
                    if (str != null) {
                        str = "@".concat(str);
                    }
                    M0 = md6.M0(2131746209, null);
                    M02 = md6.M0(2131743016, null);
                } else if (i == this.K3) {
                    str = f.phone;
                    M02 = md6.M0(2131746827, null);
                } else if (i == this.Y2) {
                    str = UserInfoActivity.j0(this.z2.birthday);
                    M02 = md6.M0(2131753670, null);
                } else {
                    str = null;
                }
                uv5 K = uv5.K(this, view);
                K.Z(this.a.c1(view, false));
                K.w = false;
                K.i = (byte) 3;
                if (i == this.T3 && (fibVar = x8dVar.business_location) != null) {
                    if (fibVar.geo_point != null) {
                        K.b(R.drawable.msg_view_file, md6.M0(2131746187, null), new i76(this, (byte) 8), false);
                    }
                    K.b(R.drawable.msg_map, md6.M0(2131746189, null), new i76(this, (byte) 10), false);
                }
                if (str != null) {
                    K.b(R.drawable.msg_copy, M0, new uv7((Object) this, (Object) str, (Object) M02, (byte) 26), false);
                }
                byte b2 = 11;
                final byte b3 = 1;
                if (i == this.S3) {
                    K.b(R.drawable.msg_edit, md6.M0(2131746195, null), new i76(this, b2), false);
                    K.b(R.drawable.msg_delete, md6.M0(2131746194, null), new Runnable(this) { // from class: jr8
                        public final /* synthetic */ ProfileActivity b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b;
                            final int i2 = i;
                            final x8d x8dVar2 = x8dVar;
                            final ProfileActivity profileActivity = this.b;
                            switch (b4) {
                                case 0:
                                    RectF rectF = ProfileActivity.o7;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M03 = md6.M0(2131752705, null);
                                    bf bfVar = alertDialog$Builder.a;
                                    bfVar.V = M03;
                                    bfVar.X = md6.M0(2131752706, null);
                                    final byte b5 = 0;
                                    alertDialog$Builder.j(md6.M0(2131745852, null), new te() { // from class: kr8
                                        @Override // te
                                        public final void r(bf bfVar2, int i3) {
                                            byte b6 = b5;
                                            int i4 = i2;
                                            x8d x8dVar3 = x8dVar2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b6) {
                                                case 0:
                                                    RectF rectF2 = ProfileActivity.o7;
                                                    fzd fzdVar = new fzd();
                                                    x8dVar3.business_work_hours = null;
                                                    x8dVar3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(fzdVar, new nr8(profileActivity2, (byte) 2));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().r2(x8dVar3, false);
                                                    break;
                                                default:
                                                    RectF rectF3 = ProfileActivity.o7;
                                                    ezd ezdVar = new ezd();
                                                    x8dVar3.business_location = null;
                                                    x8dVar3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(ezdVar, new nr8(profileActivity2, (byte) 0));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().r2(x8dVar3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(md6.M0(2131752532, null), null);
                                    profileActivity.showDialog(bfVar);
                                    break;
                                default:
                                    RectF rectF2 = ProfileActivity.o7;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = md6.M0(2131752637, null);
                                    bf bfVar2 = alertDialog$Builder2.a;
                                    bfVar2.V = M04;
                                    bfVar2.X = md6.M0(2131752638, null);
                                    final byte b6 = 1;
                                    alertDialog$Builder2.j(md6.M0(2131745852, null), new te() { // from class: kr8
                                        @Override // te
                                        public final void r(bf bfVar22, int i3) {
                                            byte b62 = b6;
                                            int i4 = i2;
                                            x8d x8dVar3 = x8dVar2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b62) {
                                                case 0:
                                                    RectF rectF22 = ProfileActivity.o7;
                                                    fzd fzdVar = new fzd();
                                                    x8dVar3.business_work_hours = null;
                                                    x8dVar3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(fzdVar, new nr8(profileActivity2, (byte) 2));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().r2(x8dVar3, false);
                                                    break;
                                                default:
                                                    RectF rectF3 = ProfileActivity.o7;
                                                    ezd ezdVar = new ezd();
                                                    x8dVar3.business_location = null;
                                                    x8dVar3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(ezdVar, new nr8(profileActivity2, (byte) 0));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().r2(x8dVar3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(md6.M0(2131752532, null), null);
                                    profileActivity.showDialog(bfVar2);
                                    break;
                            }
                        }
                    }, true);
                } else if (i == this.T3) {
                    K.b(R.drawable.msg_edit, md6.M0(2131746190, null), new i76(this, (byte) 12), false);
                    K.b(R.drawable.msg_delete, md6.M0(2131746188, null), new Runnable(this) { // from class: jr8
                        public final /* synthetic */ ProfileActivity b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b3;
                            final int i2 = i;
                            final x8d x8dVar2 = x8dVar;
                            final ProfileActivity profileActivity = this.b;
                            switch (b4) {
                                case 0:
                                    RectF rectF = ProfileActivity.o7;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M03 = md6.M0(2131752705, null);
                                    bf bfVar = alertDialog$Builder.a;
                                    bfVar.V = M03;
                                    bfVar.X = md6.M0(2131752706, null);
                                    final byte b5 = 0;
                                    alertDialog$Builder.j(md6.M0(2131745852, null), new te() { // from class: kr8
                                        @Override // te
                                        public final void r(bf bfVar22, int i3) {
                                            byte b62 = b5;
                                            int i4 = i2;
                                            x8d x8dVar3 = x8dVar2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b62) {
                                                case 0:
                                                    RectF rectF22 = ProfileActivity.o7;
                                                    fzd fzdVar = new fzd();
                                                    x8dVar3.business_work_hours = null;
                                                    x8dVar3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(fzdVar, new nr8(profileActivity2, (byte) 2));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().r2(x8dVar3, false);
                                                    break;
                                                default:
                                                    RectF rectF3 = ProfileActivity.o7;
                                                    ezd ezdVar = new ezd();
                                                    x8dVar3.business_location = null;
                                                    x8dVar3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(ezdVar, new nr8(profileActivity2, (byte) 0));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().r2(x8dVar3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(md6.M0(2131752532, null), null);
                                    profileActivity.showDialog(bfVar);
                                    break;
                                default:
                                    RectF rectF2 = ProfileActivity.o7;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = md6.M0(2131752637, null);
                                    bf bfVar2 = alertDialog$Builder2.a;
                                    bfVar2.V = M04;
                                    bfVar2.X = md6.M0(2131752638, null);
                                    final byte b6 = 1;
                                    alertDialog$Builder2.j(md6.M0(2131745852, null), new te() { // from class: kr8
                                        @Override // te
                                        public final void r(bf bfVar22, int i3) {
                                            byte b62 = b6;
                                            int i4 = i2;
                                            x8d x8dVar3 = x8dVar2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b62) {
                                                case 0:
                                                    RectF rectF22 = ProfileActivity.o7;
                                                    fzd fzdVar = new fzd();
                                                    x8dVar3.business_work_hours = null;
                                                    x8dVar3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(fzdVar, new nr8(profileActivity2, (byte) 2));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().r2(x8dVar3, false);
                                                    break;
                                                default:
                                                    RectF rectF3 = ProfileActivity.o7;
                                                    ezd ezdVar = new ezd();
                                                    x8dVar3.business_location = null;
                                                    x8dVar3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(ezdVar, new nr8(profileActivity2, (byte) 0));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().r2(x8dVar3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(md6.M0(2131752532, null), null);
                                    profileActivity.showDialog(bfVar2);
                                    break;
                            }
                        }
                    }, true);
                } else if (i == this.P3) {
                    K.b(R.drawable.msg_edit, md6.M0(2131746151, null), new i76(this, (byte) 13), false);
                } else if (i == this.O3 || i == this.N3 || i == this.a3) {
                    K.b(R.drawable.msg_edit, md6.M0(2131746208, null), new i76(this, (byte) 14), false);
                } else if (i == this.K3) {
                    K.b(R.drawable.menu_storage_path, md6.M0(2131746177, null), new i76(this, (byte) 15), false);
                } else if (i == this.Y2) {
                    K.b(R.drawable.msg_edit, md6.M0(2131746256, null), new Runnable(this) { // from class: ir8
                        public final /* synthetic */ ProfileActivity b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b;
                            final x8d x8dVar2 = x8dVar;
                            final ProfileActivity profileActivity = this.b;
                            switch (b4) {
                                case 0:
                                    RectF rectF = ProfileActivity.o7;
                                    profileActivity.showDialog((ny0) sk.l(profileActivity.getParentActivity(), md6.M0(2131751161, null), md6.M0(2131751166, null), x8dVar2.birthday, new m55(profileActivity, x8dVar2, (byte) 24), new i76(profileActivity, (byte) 16), false, false, profileActivity.D0).a);
                                    break;
                                case 1:
                                    RectF rectF2 = ProfileActivity.o7;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M03 = md6.M0(2131753671, null);
                                    bf bfVar = alertDialog$Builder.a;
                                    bfVar.V = M03;
                                    bfVar.X = md6.M0(2131753672, null);
                                    final byte b5 = 1;
                                    alertDialog$Builder.j(md6.M0(2131745852, null), new te() { // from class: lr8
                                        @Override // te
                                        public final void r(bf bfVar2, int i2) {
                                            byte b6 = b5;
                                            x8d x8dVar3 = x8dVar2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b6) {
                                                case 0:
                                                    RectF rectF3 = ProfileActivity.o7;
                                                    lzd lzdVar = new lzd();
                                                    lzdVar.channel = new jyb();
                                                    x8dVar3.personal_channel_id = 0L;
                                                    x8dVar3.personal_channel_message = 0;
                                                    x8dVar3.flags2 &= -65;
                                                    profileActivity2.getConnectionsManager().sendRequest(lzdVar, new nr8(profileActivity2, (byte) 3));
                                                    profileActivity2.w4(false, false);
                                                    profileActivity2.getMessagesStorage().r2(x8dVar3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.o7;
                                                    azd azdVar = new azd();
                                                    x8dVar3.birthday = null;
                                                    x8dVar3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().n2();
                                                    profileActivity2.getConnectionsManager().sendRequest(azdVar, new nr8(profileActivity2, (byte) 1));
                                                    profileActivity2.w4(false, false);
                                                    profileActivity2.getMessagesStorage().r2(x8dVar3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(md6.M0(2131752532, null), null);
                                    profileActivity.showDialog(bfVar);
                                    break;
                                default:
                                    RectF rectF3 = ProfileActivity.o7;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = md6.M0(2131746213, null);
                                    bf bfVar2 = alertDialog$Builder2.a;
                                    bfVar2.V = M04;
                                    bfVar2.X = md6.M0(2131746214, null);
                                    final byte b6 = 0;
                                    alertDialog$Builder2.j(md6.M0(2131745852, null), new te() { // from class: lr8
                                        @Override // te
                                        public final void r(bf bfVar22, int i2) {
                                            byte b62 = b6;
                                            x8d x8dVar3 = x8dVar2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b62) {
                                                case 0:
                                                    RectF rectF32 = ProfileActivity.o7;
                                                    lzd lzdVar = new lzd();
                                                    lzdVar.channel = new jyb();
                                                    x8dVar3.personal_channel_id = 0L;
                                                    x8dVar3.personal_channel_message = 0;
                                                    x8dVar3.flags2 &= -65;
                                                    profileActivity2.getConnectionsManager().sendRequest(lzdVar, new nr8(profileActivity2, (byte) 3));
                                                    profileActivity2.w4(false, false);
                                                    profileActivity2.getMessagesStorage().r2(x8dVar3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.o7;
                                                    azd azdVar = new azd();
                                                    x8dVar3.birthday = null;
                                                    x8dVar3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().n2();
                                                    profileActivity2.getConnectionsManager().sendRequest(azdVar, new nr8(profileActivity2, (byte) 1));
                                                    profileActivity2.w4(false, false);
                                                    profileActivity2.getMessagesStorage().r2(x8dVar3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(md6.M0(2131752532, null), null);
                                    profileActivity.showDialog(bfVar2);
                                    break;
                            }
                        }
                    }, false);
                    K.b(R.drawable.msg_delete, md6.M0(2131745852, null), new Runnable(this) { // from class: ir8
                        public final /* synthetic */ ProfileActivity b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b3;
                            final x8d x8dVar2 = x8dVar;
                            final ProfileActivity profileActivity = this.b;
                            switch (b4) {
                                case 0:
                                    RectF rectF = ProfileActivity.o7;
                                    profileActivity.showDialog((ny0) sk.l(profileActivity.getParentActivity(), md6.M0(2131751161, null), md6.M0(2131751166, null), x8dVar2.birthday, new m55(profileActivity, x8dVar2, (byte) 24), new i76(profileActivity, (byte) 16), false, false, profileActivity.D0).a);
                                    break;
                                case 1:
                                    RectF rectF2 = ProfileActivity.o7;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M03 = md6.M0(2131753671, null);
                                    bf bfVar = alertDialog$Builder.a;
                                    bfVar.V = M03;
                                    bfVar.X = md6.M0(2131753672, null);
                                    final byte b5 = 1;
                                    alertDialog$Builder.j(md6.M0(2131745852, null), new te() { // from class: lr8
                                        @Override // te
                                        public final void r(bf bfVar22, int i2) {
                                            byte b62 = b5;
                                            x8d x8dVar3 = x8dVar2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b62) {
                                                case 0:
                                                    RectF rectF32 = ProfileActivity.o7;
                                                    lzd lzdVar = new lzd();
                                                    lzdVar.channel = new jyb();
                                                    x8dVar3.personal_channel_id = 0L;
                                                    x8dVar3.personal_channel_message = 0;
                                                    x8dVar3.flags2 &= -65;
                                                    profileActivity2.getConnectionsManager().sendRequest(lzdVar, new nr8(profileActivity2, (byte) 3));
                                                    profileActivity2.w4(false, false);
                                                    profileActivity2.getMessagesStorage().r2(x8dVar3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.o7;
                                                    azd azdVar = new azd();
                                                    x8dVar3.birthday = null;
                                                    x8dVar3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().n2();
                                                    profileActivity2.getConnectionsManager().sendRequest(azdVar, new nr8(profileActivity2, (byte) 1));
                                                    profileActivity2.w4(false, false);
                                                    profileActivity2.getMessagesStorage().r2(x8dVar3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(md6.M0(2131752532, null), null);
                                    profileActivity.showDialog(bfVar);
                                    break;
                                default:
                                    RectF rectF3 = ProfileActivity.o7;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = md6.M0(2131746213, null);
                                    bf bfVar2 = alertDialog$Builder2.a;
                                    bfVar2.V = M04;
                                    bfVar2.X = md6.M0(2131746214, null);
                                    final byte b6 = 0;
                                    alertDialog$Builder2.j(md6.M0(2131745852, null), new te() { // from class: lr8
                                        @Override // te
                                        public final void r(bf bfVar22, int i2) {
                                            byte b62 = b6;
                                            x8d x8dVar3 = x8dVar2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b62) {
                                                case 0:
                                                    RectF rectF32 = ProfileActivity.o7;
                                                    lzd lzdVar = new lzd();
                                                    lzdVar.channel = new jyb();
                                                    x8dVar3.personal_channel_id = 0L;
                                                    x8dVar3.personal_channel_message = 0;
                                                    x8dVar3.flags2 &= -65;
                                                    profileActivity2.getConnectionsManager().sendRequest(lzdVar, new nr8(profileActivity2, (byte) 3));
                                                    profileActivity2.w4(false, false);
                                                    profileActivity2.getMessagesStorage().r2(x8dVar3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.o7;
                                                    azd azdVar = new azd();
                                                    x8dVar3.birthday = null;
                                                    x8dVar3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().n2();
                                                    profileActivity2.getConnectionsManager().sendRequest(azdVar, new nr8(profileActivity2, (byte) 1));
                                                    profileActivity2.w4(false, false);
                                                    profileActivity2.getMessagesStorage().r2(x8dVar3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(md6.M0(2131752532, null), null);
                                    profileActivity.showDialog(bfVar2);
                                    break;
                            }
                        }
                    }, true);
                } else if (i == this.U2) {
                    jlb O0 = getMessagesController().O0(Long.valueOf(x8dVar.personal_channel_id));
                    if (O0 != null && lc2.K(false, O0) != null) {
                        K.b(R.drawable.msg_copy, md6.M0(2131746212, null), new xo8(this, O0, b2), false);
                    }
                    K.b(R.drawable.msg_edit, md6.M0(2131746215, null), new i76(this, (byte) 9), false);
                    final byte b4 = 2;
                    K.b(R.drawable.msg_delete, md6.M0(2131745852, null), new Runnable(this) { // from class: ir8
                        public final /* synthetic */ ProfileActivity b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b42 = b4;
                            final x8d x8dVar2 = x8dVar;
                            final ProfileActivity profileActivity = this.b;
                            switch (b42) {
                                case 0:
                                    RectF rectF = ProfileActivity.o7;
                                    profileActivity.showDialog((ny0) sk.l(profileActivity.getParentActivity(), md6.M0(2131751161, null), md6.M0(2131751166, null), x8dVar2.birthday, new m55(profileActivity, x8dVar2, (byte) 24), new i76(profileActivity, (byte) 16), false, false, profileActivity.D0).a);
                                    break;
                                case 1:
                                    RectF rectF2 = ProfileActivity.o7;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M03 = md6.M0(2131753671, null);
                                    bf bfVar = alertDialog$Builder.a;
                                    bfVar.V = M03;
                                    bfVar.X = md6.M0(2131753672, null);
                                    final byte b5 = 1;
                                    alertDialog$Builder.j(md6.M0(2131745852, null), new te() { // from class: lr8
                                        @Override // te
                                        public final void r(bf bfVar22, int i2) {
                                            byte b62 = b5;
                                            x8d x8dVar3 = x8dVar2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b62) {
                                                case 0:
                                                    RectF rectF32 = ProfileActivity.o7;
                                                    lzd lzdVar = new lzd();
                                                    lzdVar.channel = new jyb();
                                                    x8dVar3.personal_channel_id = 0L;
                                                    x8dVar3.personal_channel_message = 0;
                                                    x8dVar3.flags2 &= -65;
                                                    profileActivity2.getConnectionsManager().sendRequest(lzdVar, new nr8(profileActivity2, (byte) 3));
                                                    profileActivity2.w4(false, false);
                                                    profileActivity2.getMessagesStorage().r2(x8dVar3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.o7;
                                                    azd azdVar = new azd();
                                                    x8dVar3.birthday = null;
                                                    x8dVar3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().n2();
                                                    profileActivity2.getConnectionsManager().sendRequest(azdVar, new nr8(profileActivity2, (byte) 1));
                                                    profileActivity2.w4(false, false);
                                                    profileActivity2.getMessagesStorage().r2(x8dVar3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(md6.M0(2131752532, null), null);
                                    profileActivity.showDialog(bfVar);
                                    break;
                                default:
                                    RectF rectF3 = ProfileActivity.o7;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = md6.M0(2131746213, null);
                                    bf bfVar2 = alertDialog$Builder2.a;
                                    bfVar2.V = M04;
                                    bfVar2.X = md6.M0(2131746214, null);
                                    final byte b6 = 0;
                                    alertDialog$Builder2.j(md6.M0(2131745852, null), new te() { // from class: lr8
                                        @Override // te
                                        public final void r(bf bfVar22, int i2) {
                                            byte b62 = b6;
                                            x8d x8dVar3 = x8dVar2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b62) {
                                                case 0:
                                                    RectF rectF32 = ProfileActivity.o7;
                                                    lzd lzdVar = new lzd();
                                                    lzdVar.channel = new jyb();
                                                    x8dVar3.personal_channel_id = 0L;
                                                    x8dVar3.personal_channel_message = 0;
                                                    x8dVar3.flags2 &= -65;
                                                    profileActivity2.getConnectionsManager().sendRequest(lzdVar, new nr8(profileActivity2, (byte) 3));
                                                    profileActivity2.w4(false, false);
                                                    profileActivity2.getMessagesStorage().r2(x8dVar3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.o7;
                                                    azd azdVar = new azd();
                                                    x8dVar3.birthday = null;
                                                    x8dVar3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().n2();
                                                    profileActivity2.getConnectionsManager().sendRequest(azdVar, new nr8(profileActivity2, (byte) 1));
                                                    profileActivity2.w4(false, false);
                                                    profileActivity2.getMessagesStorage().r2(x8dVar3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(md6.M0(2131752532, null), null);
                                    profileActivity.showDialog(bfVar2);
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

    public final void f3() {
        m67.b(getParentActivity(), this.currentAccount, a(), true, null, new i76(this, (byte) 23), this.D0);
    }

    public final void f4() {
        if (this.c1 == null || this.d1 == null) {
            return;
        }
        x8d x8dVar = this.z2;
        int i = (x8dVar == null && this.y2 == null) ? 0 : x8dVar != null ? x8dVar.ttl_period : this.y2.ttl_period;
        this.w0.b(i);
        this.d1.y(i);
    }

    @Override // ip5
    public final boolean g() {
        return true;
    }

    public final boolean g2() {
        View view;
        if ((this.M0 || (!pm.S1() && !this.r2)) && this.i0.getImageReceiver().D() && !pm.E1()) {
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
                cs8 cs8Var = this.a;
                View I = cs8Var.I(view);
                z89 W = I != null ? cs8Var.W(I) : null;
                if (W != null) {
                    Integer num = (Integer) this.c2.get(Integer.valueOf(W.b()));
                    if (num != null) {
                        this.S1 = true;
                        this.a.C0(0, -(((this.a.getPaddingTop() - view.getTop()) - this.actionBar.getMeasuredHeight()) + num.intValue()), q33.h);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void g3(xtb xtbVar, w8d w8dVar, ks1 ks1Var) {
        vo5 b;
        String str;
        if (xtbVar instanceof ztb) {
            i4h.u(getParentActivity(), "https://" + getMessagesController().S2 + "/nft/" + ((ztb) xtbVar).slug);
            return;
        }
        sn8 sn8Var = new sn8(this, this.currentAccount, w8dVar, null, null, this.D0);
        ks1Var.getLocationOnScreen(new int[2]);
        sn8Var.p2 = ks1Var.m0;
        sn8Var.q2 = ks1Var.n0;
        sn8Var.t2 = ks1Var.getScaleX();
        sn8Var.r2 = ks1Var.getLeft();
        sn8Var.s2 = ks1Var.getTop();
        sn8Var.u2 = ks1Var;
        Drawable rightDrawable = ks1Var.getRightDrawable();
        cn cnVar = this.J;
        if (rightDrawable == cnVar && cnVar != null) {
            Drawable drawable = cnVar.f[0];
            if (drawable instanceof en) {
                sn8Var.t2 *= 0.98f;
                dsb dsbVar = ((en) drawable).e;
                if (dsbVar != null) {
                    vf0 vf0Var = new vf0(getParentActivity());
                    aeb f = iuh.f(dsbVar.thumbs, eve.g6, 0.2f, false);
                    qnc y = sc4.y(dsbVar.thumbs, 90, false, null, false);
                    if ("video/webm".equals(dsbVar.mime_type)) {
                        b = vo5.b(dsbVar);
                        if (f != null) {
                            f.d = 512;
                            f.e = 512;
                        }
                        str = "160_160_g";
                    } else {
                        if (f != null && n57.W2(dsbVar, false)) {
                            f.d = 512;
                            f.e = 512;
                        }
                        b = vo5.b(dsbVar);
                        str = "160_160";
                    }
                    vo5 vo5Var = b;
                    String str2 = str;
                    vf0Var.setLayerNum(7);
                    vf0Var.setRoundRadius(pm.M(4.0f));
                    vf0Var.k(vo5Var, str2, vo5.c(y, dsbVar), "140_140", f, dsbVar);
                    if (((en) this.J.f[0]).c()) {
                        vf0Var.setColorFilter(new PorterDuffColorFilter(eve.u0(eve.p6, this.D0), PorterDuff.Mode.SRC_IN));
                        sn8Var.w2 = n57.n1(dsbVar);
                    } else {
                        sn8Var.w2 = n57.n1(dsbVar);
                    }
                    sn8Var.v2 = vf0Var;
                    sn8Var.y2 = true;
                }
            }
        }
        showDialog(sn8Var);
    }

    public final void g4() {
        if (this.H5 != null) {
            as8 as8Var = this.R;
            boolean z = ((as8Var == null || !as8Var.isAttachedToWindow()) ? (float) pm.M(72.0f) : ((float) pm.M(232.0f)) - (((float) this.a.getMeasuredHeight()) - this.R.getY())) <= 0.0f;
            wn0 wn0Var = this.e6;
            wn0Var.a(z, true);
            float f = wn0Var.e;
            this.H5.setTranslationY(pm.Y1(f, pm.M(60.0f), 0));
            this.H5.setAlpha(f);
            this.H5.setVisibility(f <= 0.0f ? 4 : 0);
            w31 w31Var = w31.x;
            if (w31Var != null) {
                w31Var.l();
            }
        }
    }

    public float getAvatarAnimationProgress() {
        return this.W1;
    }

    @Override // ip5
    public final rf8 getCloseIntoObject() {
        return null;
    }

    @Override // ip5
    public final String getInitialSearchString() {
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final rm0 getItemOptionsGlassColors() {
        return this.Q5;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ave getResourceProvider() {
        return this.D0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        if (this.D0 != null) {
            return null;
        }
        p20 p20Var = new p20(this, (byte) 15);
        ArrayList arrayList = new ArrayList();
        as8 as8Var = this.R;
        if (as8Var != null) {
            arrayList.addAll(as8Var.getThemeDescriptions());
        }
        arrayList.add(new hwe(this.g1, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.U6));
        arrayList.add(new hwe(this.i0, 0, (Class[]) null, (Paint) null, new Drawable[]{this.t0}, (gwe) null, eve.X7));
        arrayList.add(new hwe(this.s, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.fi));
        arrayList.add(new hwe(this.s, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.gi));
        arrayList.add(new hwe(this.s, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.hi));
        arrayList.add(new hwe(this.a, 262144, new Class[]{wre.class}, new String[]{"textView"}, (Drawable[]) null, (gwe) null, eve.r6));
        arrayList.add(new hwe(this.a, 262144, new Class[]{wre.class}, new String[]{"textView"}, (Drawable[]) null, (gwe) null, eve.j7));
        arrayList.add(new hwe(this.a, 262144, new Class[]{wre.class}, new String[]{"textView"}, (Drawable[]) null, (gwe) null, eve.i6));
        arrayList.add(new hwe(this.a, 262144, new Class[]{wre.class}, new String[]{"textView"}, (Drawable[]) null, (gwe) null, eve.o6));
        arrayList.add(new hwe(this.a, 262144, new Class[]{wre.class}, new String[]{"imageView"}, (Drawable[]) null, (gwe) null, eve.p6));
        arrayList.add(new hwe(this.a, 0, new Class[]{kba.class}, new String[]{"detailTextView"}, (Drawable[]) null, (gwe) null, eve.t6));
        int i = eve.Bi;
        arrayList.add(new hwe(this.a, 0, new Class[]{kba.class}, new String[]{"yesButton"}, (Drawable[]) null, (gwe) null, i));
        int i2 = eve.xi;
        arrayList.add(new hwe(this.a, 131072, new Class[]{kba.class}, new String[]{"yesButton"}, (Drawable[]) null, (gwe) null, i2));
        int i3 = eve.zi;
        arrayList.add(new hwe(this.a, 196608, new Class[]{kba.class}, new String[]{"yesButton"}, (Drawable[]) null, (gwe) null, i3));
        arrayList.add(new hwe(this.a, 0, new Class[]{kba.class}, new String[]{"noButton"}, (Drawable[]) null, (gwe) null, i));
        arrayList.add(new hwe(this.a, 131072, new Class[]{kba.class}, new String[]{"noButton"}, (Drawable[]) null, (gwe) null, i2));
        arrayList.add(new hwe(this.a, 196608, new Class[]{kba.class}, new String[]{"noButton"}, (Drawable[]) null, (gwe) null, i3));
        arrayList.add(new hwe(this.a, 0, new Class[]{vr7.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, eve.G6));
        arrayList.add(new hwe(this.a, 0, new Class[]{vr7.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, eve.H6));
        arrayList.add(new hwe(this.a, 0, new Class[]{vhf.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, p20Var, eve.h6));
        boolean z = this.j6;
        ks1 ks1Var = this.f;
        Drawable drawable = this.L;
        if (z) {
            arrayList.add(new hwe(ks1Var, 0, (Class[]) null, (Paint) null, new Drawable[]{drawable}, (gwe) null, eve.xj));
            arrayList.add(new hwe(this.f, 0, (Class[]) null, (Paint) null, new Drawable[]{this.y}, (gwe) null, eve.X5));
            return arrayList;
        }
        arrayList.add(new hwe(ks1Var, 0, (Class[]) null, (Paint) null, new Drawable[]{drawable}, (gwe) null, eve.ji));
        arrayList.add(new hwe(this.f, 0, (Class[]) null, (Paint) null, new Drawable[]{this.y}, (gwe) null, eve.ii));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getThemedColor(int i) {
        return eve.u0(i, this.D0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Drawable getThemedDrawable(String str) {
        ave aveVar = this.D0;
        Drawable drawable = aveVar != null ? aveVar.getDrawable(str) : null;
        return drawable != null ? drawable : super.getThemedDrawable(str);
    }

    public final void h2() {
        jlb jlbVar = this.I2;
        if (jlbVar == null || !jlbVar.megagroup) {
            return;
        }
        nlb nlbVar = this.y2;
        if (!(nlbVar instanceof olb) || nlbVar.participants == null) {
            return;
        }
        for (int i = 0; i < this.y2.participants.participants.size(); i++) {
            qnb qnbVar = this.y2.participants.participants.get(i);
            this.F1.k(qnbVar.user_id, qnbVar);
        }
    }

    public final void h3(boolean z) {
        boolean c0 = lc2.c0(this.I2);
        jlb jlbVar = this.I2;
        sk.r(this, false, jlbVar, null, false, c0 || z || (jlbVar != null && jlbVar.creator), z, !c0, new br8(this, (byte) 11));
    }

    public final void h4() {
        yh5 yh5Var = this.W6;
        if (yh5Var != null) {
            yh5Var.q(0.0f, (this.f.getScaleX() * this.f.getRightDrawableX()) + this.f.getX() + (-yh5Var.getPaddingLeft()));
            float W1 = pm.W1(this.p2, this.q2);
            this.W6.setTranslationY(((this.f.getY() + (-r2.getPaddingBottom())) - pm.M(24.0f)) + pm.Y1(W1, pm.M(6.0f), -pm.M(12.0f)));
            this.W6.i(im2.f(W1, this.X6, 1342177280));
            boolean z = this.T1 >= ((float) pm.M(82.0f));
            Boolean bool = this.Y6;
            if (bool == null || bool.booleanValue() != z) {
                ViewPropertyAnimator animate = this.W6.animate();
                this.Y6 = Boolean.valueOf(z);
                qm8.u(animate.alpha(z ? 1.0f : 0.0f), q33.g, 200L);
            }
        }
    }

    public final boolean i2() {
        hm5 hm5Var;
        if (this.M1 == 0 || (hm5Var = this.parentLayout) == null || hm5Var.getFragmentStack() == null || this.parentLayout.getFragmentStack().size() < 2 || !(this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2) instanceof ku1)) {
            return false;
        }
        finishFragment();
        return true;
    }

    public final void i4() {
        if (getParentActivity() == null || this.Y0 == null) {
            return;
        }
        if (getUserConfig().p()) {
            this.Y0.setIcon(R.drawable.menu_profile_colors);
            return;
        }
        Drawable drawable = getParentActivity().getDrawable(R.drawable.menu_profile_colors_locked);
        drawable.setColorFilter(new PorterDuffColorFilter(eve.u0(eve.z8, this.D0), PorterDuff.Mode.SRC_IN));
        this.l7 = drawable;
        Drawable drawable2 = getParentActivity().getDrawable(R.drawable.msg_gallery_locked2);
        drawable2.setColorFilter(new PorterDuffColorFilter(im2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
        this.Y0.setIcon(new z78(drawable, drawable2, pm.M(1.0f), -pm.M(1.0f)));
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
        if (aVar != null && aVar.D()) {
            u0 = eve.u0(eve.q8, this.D0);
        } else if (this.j6 || this.R5 > 0.5f) {
            u0 = eve.u0(eve.X5, this.D0);
        } else {
            hd7 hd7Var = this.B6;
            u0 = hd7Var != null ? hd7Var.d(eve.I.o()) : eve.u0(eve.m8, this.D0);
        }
        return im2.h(u0) > 0.699999988079071d;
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
        as8 as8Var;
        if (this.z0 != null && motionEvent != null) {
            float[] fArr = this.u6;
            p2(fArr);
        }
        ja5 ja5Var = this.r0;
        Rect rect = this.P2;
        if (ja5Var != null && ja5Var.getVisibility() == 0 && this.r0.getRealCount() > 1) {
            this.r0.getHitRect(rect);
            if (motionEvent != null) {
            }
        }
        if (this.V4 != -1 && (as8Var = this.R) != null) {
            if (as8Var.B0()) {
                this.R.getHitRect(rect);
                if (motionEvent == null || rect.contains((int) motionEvent.getX(), ((int) motionEvent.getY()) - this.actionBar.getMeasuredHeight())) {
                    as8 as8Var2 = this.R;
                    return as8Var2.getSelectedTab() == as8Var2.z0.getFirstTabId();
                }
            }
            return false;
        }
        return true;
    }

    @Override // zfa
    public final a89 j() {
        return this.a;
    }

    public final void j2() {
        if (this.a == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b0.getLayoutParams();
        float f = op1.f(layoutParams.width, this.f2, 0.5f, this.a.getMeasuredWidth() / 2.0f);
        this.d2 = f;
        if (this.J1) {
            f = pm.V1(this.y6, f, this.W1);
            this.d2 = f;
        }
        this.b0.setTranslationX(f);
    }

    public final boolean j3() {
        return getMessagesController().S1().J(a()) && !this.t1;
    }

    public final void j4() {
        k4(this.A6);
    }

    @Override // zfa
    public final jlb k() {
        return this.I2;
    }

    public final int k2() {
        if (this.h1 == 0 || this.u0 == null || this.v1) {
            return pm.M(74 + ((this.T4 || this.U4) ? 25 : 0));
        }
        return 0;
    }

    public final void k3(boolean z) {
        float f;
        float f2;
        vf0 currentItemView;
        float f3;
        float f4;
        nlb nlbVar;
        this.glassEngine.g();
        int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? pm.m : 0);
        float Q1 = Q1();
        p4();
        cs8 cs8Var = this.a;
        if (cs8Var != null && !this.J1) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) cs8Var.getLayoutParams();
            if (layoutParams.topMargin != currentActionBarHeight) {
                layoutParams.topMargin = currentActionBarHeight;
                this.a.setLayoutParams(layoutParams);
            }
        }
        I4(z);
        if (this.b0 != null) {
            this.a.setTopGlowOffset((int) this.T1);
            this.a.setOverScrollMode((this.T1 <= ((float) r2()) || this.T1 >= ((float) ((k2() + this.a.getMeasuredWidth()) - currentActionBarHeight))) ? 0 : 2);
        }
        if (this.b0 != null && !this.w6 && this.J1) {
            P1();
            return;
        }
        int r2 = r2();
        if (this.b0 != null) {
            if (this.d0 != null && this.i1 != 0) {
                this.d0.o(2, (!lc2.T(this.I2) || this.I2.megagroup || (nlbVar = this.y2) == null || nlbVar.linked_chat_id == 0) ? false : true);
            }
            I4(z);
            float translationY = this.actionBar.getTranslationY() + (dja.v(Q1, 1.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f, this.actionBar.getOccupyStatusBar() ? pm.m : 0) - pm.M(21.0f));
            if (this.J1) {
                this.e2 = translationY;
            } else {
                ew8 ew8Var = this.x0;
                if (ew8Var != null) {
                    f4 = -pm.M(29.0f);
                    sp7 sp7Var = ew8Var.n;
                    if (sp7Var != null && sp7Var.c) {
                        f4 = sp7Var.e.centerY();
                    }
                } else {
                    f4 = -pm.M(29.0f);
                }
                this.e2 = pm.V1(f4, this.actionBar.getTranslationY() + ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? pm.m : 0)) - pm.M(21.0f)), Q1);
            }
            float f5 = this.J1 ? this.V1 : this.T1;
            float f6 = r2;
            if (f5 > f6 || this.t2) {
                f = 2.0f;
                float A = tm6.A(f5 - f6, (this.a.getMeasuredWidth() - currentActionBarHeight) - s2(), 1.0f, 0.0f);
                this.l2 = A;
                f2 = 18.0f;
                this.f2 = (pm.V1(2.2857144f, 3.2857144f, Math.min(1.0f, A * 3.0f)) / 100.0f) * 42.0f;
                this.g2 = 0.0f;
                ls8 ls8Var = this.y0;
                if (ls8Var != null) {
                    ls8Var.invalidate();
                }
                aw8 aw8Var = this.z0;
                if (aw8Var != null) {
                    aw8Var.invalidate();
                }
                float min = Math.min(pm.O(2000.0f), Math.max(pm.O(1100.0f), Math.abs(this.m2))) / pm.O(1100.0f);
                k2();
                boolean z2 = this.s2;
                int i = jq7.A4;
                float[] fArr = this.q2;
                if (!z2 || (!this.J0 && this.l2 < 0.33f)) {
                    if (this.t2) {
                        this.t2 = false;
                        jq7.e().k(i, Boolean.TRUE);
                        u4(true);
                        zja zjaVar = this.W0;
                        if (zjaVar != null) {
                            zjaVar.u(21);
                            if (this.u0 != null) {
                                this.W0.u(33);
                                this.W0.u(34);
                                this.W0.u(35);
                                this.W0.T(36);
                                this.W0.T(31);
                            }
                        }
                        zja zjaVar2 = this.X0;
                        if (zjaVar2 != null) {
                            zjaVar2.setEnabled(!this.C1);
                        }
                        this.Q.f(false, min);
                        this.s0.b(min);
                        this.n2.cancel();
                        this.i0.getImageReceiver().x0 = true;
                        this.i0.getImageReceiver().u0(false);
                        float W1 = pm.W1(this.p2, fArr);
                        fArr[0] = W1;
                        fArr[1] = 0.0f;
                        this.n2.setInterpolator(q33.j);
                        boolean z3 = this.r2;
                        ValueAnimator valueAnimator = this.n2;
                        if (z3) {
                            valueAnimator.setDuration(0L);
                        } else {
                            valueAnimator.setDuration((long) ((W1 * 250.0f) / min));
                        }
                        this.g1.setBackgroundColor(eve.u0(eve.U6, this.D0));
                        if (!this.L0 && (currentItemView = this.r0.getCurrentItemView()) != null) {
                            boolean z4 = currentItemView.getImageReceiver().s() instanceof pkf;
                            js8 js8Var = this.i0;
                            if (z4) {
                                js8Var.e0 = false;
                            } else {
                                js8Var.e0 = true;
                                js8Var.setForegroundImageDrawable(currentItemView.getImageReceiver().t());
                            }
                        }
                        this.n2.addListener(new ms8(this, (byte) 5));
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
                    j2();
                    ValueAnimator valueAnimator2 = this.n2;
                    if (valueAnimator2 == null || !valueAnimator2.isRunning()) {
                        E3();
                        this.f.setTranslationY(this.i2);
                        this.r.setTranslationX(u2(this.j2, this.R6));
                        this.r.setTranslationY(v2(this.k2));
                        h4();
                    }
                } else {
                    if (!this.t2) {
                        if (this.W0 != null) {
                            boolean K2 = K2();
                            zja zjaVar3 = this.W0;
                            if (K2) {
                                zjaVar3.u(21);
                            } else {
                                zjaVar3.T(21);
                            }
                            if (this.u0 != null) {
                                this.W0.T(36);
                                this.W0.T(34);
                                this.W0.T(35);
                                this.W0.u(33);
                                this.W0.u(31);
                            }
                        }
                        zja zjaVar4 = this.X0;
                        if (zjaVar4 != null) {
                            zjaVar4.setEnabled(false);
                        }
                        this.t2 = true;
                        jq7.e().k(i, Boolean.TRUE);
                        u4(true);
                        this.Q.f(true, min);
                        this.s0.b(min);
                        this.r0.setCreateThumbFromParent(true);
                        this.r0.getAdapter().g();
                        this.n2.cancel();
                        float W12 = pm.W1(this.p2, fArr);
                        fArr[0] = W12;
                        fArr[1] = 1.0f;
                        ls8 ls8Var2 = this.y0;
                        if (ls8Var2 == null || ls8Var2.x.isEmpty()) {
                            this.n2.setInterpolator(q33.j);
                            this.n2.setDuration((long) (((1.0f - W12) * 250.0f) / min));
                        } else {
                            this.n2.setInterpolator(new x84((byte) 1));
                            this.n2.setDuration((long) ((((1.0f - W12) * 1.3f) * 250.0f) / min));
                        }
                        this.n2.addListener(new ms8(this, (byte) 4));
                        View m = this.c.m(0);
                        if (!this.S1 && m != null) {
                            this.R1 = true;
                            this.a.D0(((m.getTop() - this.a.getMeasuredWidth()) - k2()) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? pm.m : 0), (int) this.n2.getDuration(), (Interpolator) this.n2.getInterpolator());
                            this.a.S0 = false;
                        }
                        this.s6 = this.f.getTranslationY();
                        this.t6 = this.r.getTranslationY();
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
                        float M = (this.J1 && this.M1 == 2) ? (-(1.0f - this.W1)) * pm.M(50.0f) : 0.0f;
                        this.f.setTranslationX(pm.O(18.0f) - this.f.getLeft());
                        this.f.setTranslationY((((f7 - k2()) - pm.O(30.0f)) - this.f.getBottom()) + M);
                        this.r.setTranslationX(u2(pm.O(16.0f) - this.r.getLeft(), 0.0f));
                        this.r.setTranslationY(v2((((f7 - k2()) - pm.O(10.0f)) - this.r.getBottom()) + M));
                        h4();
                    }
                }
            } else {
                f = 2.0f;
                f2 = 18.0f;
            }
            boolean z5 = this.J1;
            if (z5 && this.M1 == 2) {
                float f8 = this.y6;
                float translationY2 = this.actionBar.getTranslationY() + (((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / f) + (this.actionBar.getOccupyStatusBar() ? pm.m : 0)) - (pm.p * 21.0f));
                this.f.setPivotY(r6.getMeasuredHeight());
                this.f.setScaleX(1.38f);
                this.f.setScaleY(1.38f);
                this.f2 = pm.Y1(this.W1, 42, jq7.T1) / 100.0f;
                this.g2 = 0.0f;
                ls8 ls8Var3 = this.y0;
                if (ls8Var3 != null) {
                    ls8Var3.setExpandProgress(1.0f);
                }
                aw8 aw8Var2 = this.z0;
                if (aw8Var2 != null) {
                    aw8Var2.setExpandProgress(1.0f);
                }
                this.i0.setRoundRadiusForExpand((int) pm.V1(C2(), 0.0f, this.W1));
                this.b0.setTranslationX(pm.V1(f8, 0.0f, this.W1));
                this.b0.setTranslationY(pm.V1((float) Math.ceil(translationY2), 0.0f, this.W1));
                float measuredWidth = ((this.f2 * 100.0f) / 42.0f) * (this.b0.getMeasuredWidth() - pm.M(42.0f));
                this.l0.setTranslationX(this.b0.getX() + pm.M(16.0f) + measuredWidth);
                this.l0.setTranslationY(this.b0.getY() + pm.M(-10.0f) + measuredWidth);
                this.m0.setTranslationX(this.b0.getX() + pm.M(28.0f) + measuredWidth);
                this.m0.setTranslationY(this.b0.getY() + pm.M(26.5f) + measuredWidth);
                this.n0.setTranslationX(this.b0.getX() + pm.M(28.0f) + measuredWidth);
                this.n0.setTranslationY(this.b0.getY() + pm.M(24.0f) + measuredWidth);
                this.o0.setTranslationX(this.b0.getX() + pm.M(28.0f) + measuredWidth);
                this.o0.setTranslationY(this.b0.getY() + pm.M(24.0f) + measuredWidth);
                this.b0.setScaleX(this.f2);
                this.b0.setScaleY(this.f2);
                this.r0.setAlpha(0.0f);
                this.r0.setVisibility(0);
                js8 js8Var2 = this.i0;
                float f9 = this.W1;
                float f10 = this.f2;
                js8Var2.L = f9;
                js8Var2.M = f10;
                js8Var2.K = true;
                this.Q.e(false, f9);
                this.actionBar.M(im2.f(this.W1, this.B6 != null ? -1 : eve.u0(eve.p8, this.D0), -1), false);
                tt9 tt9Var = this.O;
                if (tt9Var != null) {
                    tt9Var.b(im2.f(this.W1, eve.u0(eve.b8, this.D0), -1275068417));
                }
                Drawable drawable = this.x;
                if (drawable != null) {
                    drawable.setColorFilter(this.B6 == null ? im2.f(this.W1, eve.u0(eve.ad, this.D0), -1) : -1, PorterDuff.Mode.MULTIPLY);
                }
                k33 k33Var = this.M;
                if (k33Var != null) {
                    k33Var.a(this.W1);
                    this.f.invalidate();
                }
                k33 k33Var2 = this.N;
                if (k33Var2 != null) {
                    k33Var2.a(this.W1);
                    this.f.invalidate();
                }
                k4(this.W1);
                FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.b0.getLayoutParams();
                layoutParams3.width = (int) pm.V1(pm.O(100.0f), this.a.getMeasuredWidth() / this.f2, this.W1);
                layoutParams3.height = (int) pm.V1(pm.O(100.0f), (this.T1 + currentActionBarHeight) / this.f2, this.W1);
                this.b0.requestLayout();
                h4();
            } else if (f5 <= f6) {
                if (z5) {
                    this.f2 = pm.Y1(Q1, 42, 96) / 100.0f;
                    this.g2 = 0.0f;
                    f3 = 1.0f;
                } else {
                    ew8 ew8Var2 = this.x0;
                    this.f2 = pm.V1(ew8Var2 != null ? ew8Var2.getHiddenAvatarSizeDp() : 24.0f, 96.0f, Q1) / 100.0f;
                    f3 = 1.0f;
                    this.g2 = 1.0f - Q1;
                }
                ar8 ar8Var = this.d0;
                if (ar8Var != null) {
                    if (this.J1) {
                        ar8Var.setAlpha(this.W1);
                    } else {
                        ar8Var.setAlpha(f3);
                    }
                }
                ls8 ls8Var4 = this.y0;
                if (ls8Var4 != null) {
                    ls8Var4.invalidate();
                }
                aw8 aw8Var3 = this.z0;
                if (aw8Var3 != null) {
                    aw8Var3.w = this.J1;
                    float l = Utilities.l((Q1 - 0.3f) / 0.7f);
                    if (aw8Var3.s != l) {
                        aw8Var3.s = l;
                        aw8Var3.invalidate();
                    }
                }
                float V1 = this.J1 ? pm.V1(y2(0), 1.12f, Q1) : (0.12f * Q1) + 1.0f;
                ValueAnimator valueAnimator3 = this.n2;
                if (valueAnimator3 == null || !valueAnimator3.isRunning()) {
                    this.b0.setScaleX(this.f2);
                    this.b0.setScaleY(this.f2);
                    j2();
                    this.b0.setTranslationY((float) Math.ceil(this.e2));
                    float M2 = (((this.f2 * 100.0f) / 42.0f) * pm.M(42.0f)) - pm.M(42.0f);
                    this.l0.setTranslationX(this.b0.getX() + pm.M(16.0f) + M2);
                    this.l0.setTranslationY(this.b0.getY() + pm.M(-10.0f) + M2);
                    this.m0.setTranslationX(this.b0.getX() + pm.M(28.0f) + M2);
                    this.m0.setTranslationY(this.b0.getY() + pm.M(26.5f) + M2);
                    this.n0.setTranslationX(this.b0.getX() + pm.M(28.0f) + M2);
                    this.n0.setTranslationY(this.b0.getY() + pm.M(24.0f) + M2);
                    this.o0.setTranslationX(this.b0.getX() + pm.M(28.0f) + M2);
                    this.o0.setTranslationY(this.b0.getY() + pm.M(24.0f) + M2);
                } else {
                    ValueAnimator valueAnimator4 = this.n2;
                    ms8 ms8Var = this.q6;
                    valueAnimator4.removeListener(ms8Var);
                    this.n2.addListener(ms8Var);
                }
                float O = ((pm.O(8.0f) + (this.b0.getScaleY() * this.b0.getHeight())) * (this.J1 ? this.W1 : Q1)) + ((float) Math.floor(translationY));
                this.i2 = vd4.A(1.0f, this.W1, 0.0f, (pm.M(7.0f) * Q1) + pm.M(1.3f) + O);
                this.k2 = (((float) Math.floor(pm.p * 11.0f)) * Q1) + O + pm.M(24.0f);
                float M3 = this.J1 ? (this.y6 - pm.M(109.0f)) + pm.M(48.0f) : -pm.O(46.0f);
                bu8 bu8Var = this.U6;
                if (bu8Var != null) {
                    bu8Var.setAlpha((int) (255.0f * Q1));
                }
                int measuredWidth2 = this.a.getMeasuredWidth();
                this.f.setScaleX(V1);
                this.f.setScaleY(V1);
                float V12 = this.J1 ? pm.V1(y2(1), 1.0f, Q1) : 1.0f;
                this.r.setScaleX(V12);
                this.r.setScaleY(V12);
                l3(0, Q1, false);
                FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
                float f11 = measuredWidth2 / f;
                float min2 = f11 - (((Math.min(this.f.getExactWidth(), layoutParams4.width) * V1) * 0.5f) + layoutParams4.leftMargin);
                float f12 = ((FrameLayout.LayoutParams) this.r.getLayoutParams()).width;
                float paddingLeft = (this.E5 || this.r.getExactWidth() > (f12 - ((float) this.r.getPaddingLeft())) - ((float) this.r.getPaddingRight())) ? 0.0f : this.r.getPaddingLeft();
                float min3 = f11 - ((Math.min(this.r.getExactWidth(), f12) * 0.5f) + (r7.leftMargin + paddingLeft));
                this.h2 = min2;
                this.j2 = min3;
                this.R6 = paddingLeft;
                if (this.J1) {
                    min2 = pm.V1(z2(M3, 0, this.f), min2, Q1);
                    min3 = pm.V1(z2(M3, 1, this.r), min3, Q1);
                }
                ValueAnimator valueAnimator5 = this.n2;
                if (valueAnimator5 == null || !valueAnimator5.isRunning()) {
                    this.f.setTranslationX(min2);
                    this.f.setTranslationY(this.i2);
                    this.r.setTranslationX(u2(min3, this.R6 * Q1));
                    this.r.setTranslationY(v2(this.k2));
                    if (this.J1) {
                        ks8 ks8Var = this.r;
                        ks8Var.setTranslationY(((1.0f - Q1) * x2()) + ks8Var.getTranslationY());
                    }
                }
                FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
                int i4 = layoutParams5.width;
                int min4 = Math.min(layoutParams5.width, (int) ((((pm.S1() ? pm.M(490.0f) : pm.q.x) - pm.M(f2)) / this.f.getScaleX()) - (this.f.getTranslationX() + layoutParams5.leftMargin)));
                layoutParams5.width = min4;
                if (min4 != i4) {
                    this.f.requestLayout();
                }
                h4();
            }
            ValueAnimator valueAnimator6 = this.n2;
            if (valueAnimator6 == null || !valueAnimator6.isRunning()) {
                l3(0, Q1, true);
            }
        }
        n4(currentActionBarHeight);
        if (Q1 >= 1.0f) {
            this.i0.setAlpha(1.0f);
        }
    }

    public final void k4(float f) {
        int U0;
        hd7 hd7Var = this.B6;
        if (hd7Var != null) {
            U0 = im2.f(0.25f, hd7Var.m(eve.I.o()), -1);
        } else {
            U0 = pm.U0(this.i6, 1.0f, eve.u0(eve.ii, this.D0), eve.u0(eve.xj, this.D0));
        }
        int f2 = im2.f(f, U0, -1);
        int i = eve.xj;
        int f3 = im2.f(Math.max(this.i6, this.R5), f2, eve.u0(i, this.D0));
        cn cnVar = this.J;
        if (cnVar != null) {
            cnVar.k(Integer.valueOf(f3));
        }
        cn cnVar2 = this.K;
        if (cnVar2 != null) {
            cnVar2.k(Integer.valueOf(im2.f(this.i6, im2.f(f, U0, -1711276033), eve.u0(i, this.D0))));
        }
        this.h0.setColor(f3);
        this.A6 = f;
    }

    public final int l2(ImageReceiver imageReceiver) {
        return imageReceiver.s() instanceof pkf ? ((pkf) imageReceiver.s()).a.a() : pm.p(this.i0.getImageReceiver().m());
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
    public final void l3(int i, float f, boolean z) {
        float scaleX;
        float f2;
        int i2;
        int i3;
        int ceil;
        ValueAnimator valueAnimator;
        if (this.T1 > r2() || ((valueAnimator = this.n2) != null && valueAnimator.isRunning())) {
            scaleX = this.f.getScaleX();
        } else {
            if (f < 1.0f) {
                f2 = 1.12f;
                scaleX = 1.0f;
                int M = !pm.S1() ? pm.M(490.0f) : pm.q.x;
                sja sjaVar = this.simpleActionBar;
                int max = M - (((int) Math.max(pm.M(64.0f), (sjaVar == null ? sjaVar.E().getTargetPillWidth() : pm.M(46.0f)) + pm.M(18.0f))) << 1);
                int i4 = (int) (max / (i == 0 ? scaleX : 1.0f));
                if (i == 0) {
                    i2 = i;
                } else {
                    int M2 = M - (pm.M(18.0f) << 1);
                    int i5 = (int) (M2 / f2);
                    i2 = M2;
                    i = i5;
                }
                q33 q33Var = q33.i;
                int Y1 = pm.Y1(q33Var.getInterpolation(f), i4, i);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f.getLayoutParams();
                int i6 = layoutParams.width;
                layoutParams.width = (int) Math.ceil(Y1);
                if (z) {
                    int min = Math.min(layoutParams.width, (int) (((M - pm.M(18.0f)) / this.f.getScaleX()) - (this.f.getTranslationX() + layoutParams.leftMargin)));
                    layoutParams.width = min;
                    if (min != i6) {
                        this.f.requestLayout();
                    }
                }
                int Y12 = pm.Y1(q33Var.getInterpolation(f), max, i2);
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.r.getLayoutParams();
                i3 = layoutParams2.width;
                ceil = (int) Math.ceil(Y12);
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
        if (!pm.S1()) {
        }
        sja sjaVar2 = this.simpleActionBar;
        int max2 = M - (((int) Math.max(pm.M(64.0f), (sjaVar2 == null ? sjaVar2.E().getTargetPillWidth() : pm.M(46.0f)) + pm.M(18.0f))) << 1);
        int i42 = (int) (max2 / (i == 0 ? scaleX : 1.0f));
        if (i == 0) {
        }
        q33 q33Var2 = q33.i;
        int Y13 = pm.Y1(q33Var2.getInterpolation(f), i42, i);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
        int i62 = layoutParams3.width;
        layoutParams3.width = (int) Math.ceil(Y13);
        if (z) {
        }
        int Y122 = pm.Y1(q33Var2.getInterpolation(f), max2, i2);
        FrameLayout.LayoutParams layoutParams22 = (FrameLayout.LayoutParams) this.r.getLayoutParams();
        i3 = layoutParams22.width;
        ceil = (int) Math.ceil(Y122);
        layoutParams22.width = ceil;
        if (i3 == ceil) {
        }
    }

    public final void l4() {
        this.h0.setScaleX(this.f.getScaleX());
        this.h0.setScaleY(this.f.getScaleY());
        this.h0.b((this.f.getScaleX() * this.f.getRightDrawableX()) + this.f.getX(), (this.f.getHeight() - (this.f.getScaleY() * (this.f.getHeight() - this.f.getRightDrawableY()))) + this.f.getY());
    }

    public final cn m2(long j) {
        if (this.K == null) {
            cn cnVar = new cn(pm.M(17.0f), 2, this.f, false);
            this.K = cnVar;
            int M = pm.M(1.0f);
            cnVar.M = 0;
            cnVar.N = M;
            if (this.K0) {
                this.K.a();
            }
        }
        cn cnVar2 = this.K;
        if (j != 0) {
            cnVar2.j(j, false);
        } else {
            cnVar2.i(null, false);
        }
        j4();
        return this.K;
    }

    public final void m4() {
        if (this.t1 || !lc2.c0(this.I2)) {
            return;
        }
        is7 notificationsController = getNotificationsController();
        notificationsController.getMessagesStorage().a.b(new ge2((Object) notificationsController, -this.i1, (Object) new ur8(this, (byte) 0), (byte) 6));
    }

    @Override // zfa
    public final boolean n(qnb qnbVar, boolean z, boolean z2, View view) {
        boolean z3;
        boolean z4;
        String str;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        jlb jlbVar;
        boolean z11;
        TLRPC.ChannelParticipant channelParticipant;
        boolean z12;
        byte b = 0;
        if (getParentActivity() != null) {
            if (z) {
                w8d b2 = getMessagesController().b2(Long.valueOf(qnbVar.user_id));
                if (b2 != null) {
                    long j = qnbVar.user_id;
                    this.E2 = j;
                    boolean z13 = j == getUserConfig().e();
                    if (lc2.T(this.I2)) {
                        channelParticipant = ((TLRPC.TL_chatChannelParticipant) qnbVar).channelParticipant;
                        str = channelParticipant.rank;
                        z7 = channelParticipant instanceof TLRPC.TL_channelParticipantCreator;
                        z6 = z7 || (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin);
                        z3 = z13;
                        getMessagesController().b2(Long.valueOf(qnbVar.user_id));
                        z9 = lc2.w(4, this.I2);
                        z10 = lc2.w(25, this.I2) && (!z6 || ((!z7 && channelParticipant.can_edit) || z3));
                        if (z7 || ((channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !channelParticipant.can_edit)) {
                            z9 = false;
                            z10 = false;
                        }
                        if ((z3 || (channelParticipant instanceof TLRPC.TL_channelParticipantSelf)) && lc2.h(this.I2)) {
                            z10 = true;
                        }
                        z8 = lc2.w(2, this.I2) && (!((channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) || z7) || channelParticipant.can_edit);
                        jlbVar = this.I2;
                        z4 = true;
                        z11 = jlbVar.gigagroup ? false : z8;
                        z5 = channelParticipant instanceof TLRPC.TL_channelParticipantAdmin;
                    } else {
                        z3 = z13;
                        z4 = true;
                        str = qnbVar.rank;
                        z5 = qnbVar instanceof snb;
                        z6 = z5 || (qnbVar instanceof unb);
                        z7 = qnbVar instanceof unb;
                        jlb jlbVar2 = this.I2;
                        z8 = jlbVar2.creator || ((qnbVar instanceof rnb) && (lc2.w(2, jlbVar2) || qnbVar.inviter_id == getUserConfig().e()));
                        jlb jlbVar3 = this.I2;
                        z9 = jlbVar3.creator;
                        z10 = (lc2.w(25, jlbVar3) && (!z6 || ((!z7 && qnbVar.inviter_id == getUserConfig().e()) || z3))) || (z3 && lc2.h(this.I2));
                        jlbVar = this.I2;
                        z11 = jlbVar.creator;
                        channelParticipant = null;
                    }
                    if (!z3) {
                        z12 = z8;
                    } else if (lc2.h(jlbVar) || (z6 && lc2.w(25, this.I2))) {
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
                    er8 er8Var = new er8(this, channelParticipant2, b2, qnbVar, z15, str);
                    String str2 = str;
                    Drawable c1 = view.getParent() instanceof a89 ? ((a89) view.getParent()).c1(view, false) : null;
                    uv5 K = uv5.K(this, view);
                    K.Z(c1);
                    K.w = false;
                    K.l(R.drawable.msg_discussion, md6.M0(2131745124, null), new fr8(this, b2, b), !z3);
                    if (!z3 && (z9 || z10 || z11 || z12)) {
                        K.k();
                    }
                    K.l((z6 || !TextUtils.isEmpty(str2)) ? R.drawable.menu_tag_edit : R.drawable.menu_tag_plus, md6.M0(z6 ? 2131751225 : TextUtils.isEmpty(str2) ? 2131754393 : 2131751198, null), new vz6(this, b2, str2, z6, z7), z10);
                    K.l(R.drawable.msg_admins, md6.M0(z15 ? 2131751227 : 2131745070, null), new rb8(er8Var, (byte) 26), z9);
                    K.l(R.drawable.msg_permissions, md6.M0(2131752483, null), new wf7(this, channelParticipant2, qnbVar, b2, er8Var, (byte) 12), z11);
                    K.m(R.drawable.msg_remove, new xo8(this, qnbVar, (byte) 8), md6.M0(2131748697, null), z12, true);
                    K.j0 = jq7.T2;
                    K.c0();
                    return z4;
                }
            } else if (qnbVar.user_id != getUserConfig().e()) {
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", qnbVar.user_id);
                bundle.putBoolean("preload_messages", true);
                presentFragment(new ProfileActivity(bundle, null));
                return true;
            }
        }
        return false;
    }

    public final void n2(boolean z) {
        xj6 xj6Var;
        if (this.E1 || (xj6Var = this.F1) == null || this.y2 == null) {
            return;
        }
        this.E1 = true;
        final int i = (xj6Var.m() == 0 || !z) ? 0 : jq7.W4;
        final b3e b3eVar = new b3e();
        b3eVar.channel = getMessagesController().j1(this.i1);
        b3eVar.filter = new elb((byte) 3);
        b3eVar.offset = z ? 0 : this.F1.m();
        b3eVar.limit = jq7.d3;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(b3eVar, new RequestDelegate() { // from class: vr8
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, bvb bvbVar) {
                RectF rectF = ProfileActivity.o7;
                pm.i3(new cr8(ProfileActivity.this, bvbVar, tLObject, b3eVar, (byte) 1), i);
            }
        }), this.classGuid);
    }

    public final void n3(boolean z) {
        w8d b2 = getMessagesController().b2(Long.valueOf(this.h1));
        if (b2 != null) {
            if (this.v2 && !rd7.O2(b2)) {
                if (!this.n1 || z) {
                    sk.r(this, false, this.I2, b2, this.H2 != null, true, false, true, new wr8(this, b2));
                    return;
                } else {
                    getMessagesController().y5(new i76(this, (byte) 27), this.h1);
                    finishFragment();
                    return;
                }
            }
            if (this.n1) {
                getMessagesController().y5(null, this.h1);
                if (d41.a(this)) {
                    d41.d(this, false).j();
                    return;
                }
                return;
            }
            if (this.o1) {
                sk.g0(this, this.h1, b2, null, this.H2, false, null, new vf1(this, (byte) 5), this.D0);
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.D0, getParentActivity());
            String M0 = md6.M0(2131753646, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = pm.X2(md6.a0("AreYouSureBlockContact2", null, 2131754072, wu2.m(0, b2.first_name, b2.last_name)));
            alertDialog$Builder.j(md6.M0(2131753647, null), new br8(this, (byte) 10));
            alertDialog$Builder.g(md6.M0(2131752532, null), null);
            showDialog(bfVar);
            TextView textView = (TextView) bfVar.d(-1);
            if (textView != null) {
                fwe.X(textView, eve.k7, this.D0);
            }
        }
    }

    public final void n4(float f) {
        rt8 rt8Var;
        ValueAnimator valueAnimator;
        if (this.t2 || ((rt8Var = this.Q) != null && (valueAnimator = rt8Var.h) != null && valueAnimator.isRunning())) {
            ViewGroup.LayoutParams layoutParams = this.Q.getLayoutParams();
            layoutParams.width = this.a.getMeasuredWidth();
            layoutParams.height = (int) (this.T1 + f);
            this.Q.requestLayout();
        }
        du8 du8Var = this.g1;
        if (du8Var != null) {
            du8Var.I.setTranslate(0.0f, this.e2 - du8Var.y);
            du8 du8Var2 = this.g1;
            RadialGradient radialGradient = du8Var2.H;
            if (radialGradient != null) {
                radialGradient.setLocalMatrix(du8Var2.I);
            }
            this.g1.invalidate();
        }
        l4();
        e4();
        x4();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean needDelayOpenAnimation() {
        return this.M1 == 0;
    }

    @Override // zfa
    public final void o0() {
        int i;
        int i2;
        as8 as8Var = this.R;
        if (as8Var == null || this.r == null) {
            return;
        }
        int closestTab = as8Var.getClosestTab();
        int[] iArr = this.U.c;
        if (closestTab == 0) {
            if (iArr[7] <= 0 && iArr[6] <= 0) {
                int i3 = iArr[0];
                if (i3 <= 0) {
                    U3(md6.M0(2131744932, null));
                    return;
                } else {
                    U3(md6.G(i3, "Media", new Object[0]));
                    return;
                }
            }
            if (this.R.getPhotosVideosTypeFilter() == 1 || iArr[7] <= 0) {
                U3(md6.G(iArr[6], "Photos", new Object[0]));
                return;
            }
            if (this.R.getPhotosVideosTypeFilter() == 2 || (i2 = iArr[6]) <= 0) {
                U3(md6.G(iArr[7], "Videos", new Object[0]));
                return;
            }
            U3(md6.G(i2, "Photos", new Object[0]) + ", " + md6.G(iArr[7], "Videos", new Object[0]));
            return;
        }
        if (closestTab == 1) {
            int i4 = iArr[1];
            if (i4 <= 0) {
                U3(md6.M0(2131750749, null));
                return;
            } else {
                U3(md6.G(i4, "Files", new Object[0]));
                return;
            }
        }
        if (closestTab == 2) {
            int i5 = iArr[2];
            if (i5 <= 0) {
                U3(md6.M0(2131742870, null));
                return;
            } else {
                U3(md6.G(i5, "Voice", new Object[0]));
                return;
            }
        }
        if (closestTab == 3) {
            int i6 = iArr[3];
            if (i6 <= 0) {
                U3(md6.M0(2131744934, null));
                return;
            } else {
                U3(md6.G(i6, "Links", new Object[0]));
                return;
            }
        }
        if (closestTab == 4) {
            int i7 = iArr[4];
            if (i7 <= 0) {
                U3(md6.M0(2131747920, null));
                return;
            } else {
                U3(md6.G(i7, "MusicFiles", new Object[0]));
                return;
            }
        }
        if (closestTab == 5) {
            int i8 = iArr[5];
            if (i8 <= 0) {
                U3(md6.M0(2131754875, null));
                return;
            } else {
                U3(md6.G(i8, "GIFs", new Object[0]));
                return;
            }
        }
        if (closestTab == 6) {
            U3(md6.G(this.z2.common_chats_count, "CommonGroups", new Object[0]));
            return;
        }
        if (closestTab == 7) {
            U3(this.r.getText());
            return;
        }
        if (closestTab == 8 || yga.A0(closestTab)) {
            boolean z = this.v2;
            as8 as8Var2 = this.R;
            if (z) {
                U3(as8Var2.P(false));
                return;
            } else if (as8Var2.Y(closestTab) > 0) {
                U3(md6.G(this.R.Y(closestTab), "ProfileStoriesCount", new Object[0]));
                return;
            } else {
                U3(md6.M0(2131746156, null));
                return;
            }
        }
        if (closestTab == 13) {
            U3(this.R.P(true));
            return;
        }
        if (closestTab == 9) {
            U3(md6.G(this.R.Y(closestTab), "ProfileStoriesArchiveCount", new Object[0]));
            return;
        }
        if (closestTab == 10) {
            sc7 N0 = rd7.w1(this.currentAccount).N0(a());
            U3(md6.G(N0 == null ? 0 : N0.b.size() + N0.c, this.v2 ? "Bots" : "Channels", new Object[0]));
            return;
        }
        if (closestTab != 12) {
            if (closestTab == 14) {
                cfa cfaVar = this.R.O;
                U3(md6.H(',', "ProfileGiftsCount", cfaVar != null ? cfaVar.getGiftsCount() : 0));
                return;
            } else {
                if (closestTab == 15) {
                    int i9 = iArr[8];
                    if (i9 <= 0) {
                        U3(md6.M0(2131744926, null));
                        return;
                    } else {
                        U3(md6.H(',', "ProfilePollsCount", i9));
                        return;
                    }
                }
                return;
            }
        }
        ht9 J1 = getMessagesController().J1();
        long a = a();
        ArrayList arrayList = J1.j;
        int i10 = 0;
        while (true) {
            if (i10 >= arrayList.size()) {
                i = 0;
                break;
            }
            gt9 gt9Var = (gt9) arrayList.get(i10);
            if (gt9Var.a == a) {
                i = gt9Var.e;
                break;
            }
            i10++;
        }
        U3(md6.G(Math.max(1, i), "SavedMessagesCount", new Object[0]));
    }

    public final cn o2(xtb xtbVar, boolean z) {
        if (this.J == null) {
            cn cnVar = new cn(pm.M(24.0f), 2, this.f, false);
            this.J = cnVar;
            if (this.K0) {
                cnVar.a();
            }
        }
        if (this.J.d()) {
            z = false;
        }
        this.I = null;
        if (xtbVar instanceof ytb) {
            ytb ytbVar = (ytb) xtbVar;
            if ((ytbVar.flags & 1) == 0 || ytbVar.until > ((int) (System.currentTimeMillis() / 1000))) {
                this.J.j(ytbVar.document_id, z);
                this.J.m(false, z);
            } else {
                this.J.i(w2(), z);
                this.J.m(false, z);
            }
        } else if (xtbVar instanceof ztb) {
            ztb ztbVar = (ztb) xtbVar;
            if ((ztbVar.flags & 1) == 0 || ztbVar.until > ((int) (System.currentTimeMillis() / 1000))) {
                this.I = Long.valueOf(ztbVar.collectible_id);
                this.J.j(ztbVar.document_id, z);
                this.J.m(true, z);
            } else {
                this.J.i(w2(), z);
                this.J.m(false, z);
            }
        } else {
            this.J.i(w2(), z);
            this.J.m(false, z);
        }
        j4();
        return this.J;
    }

    public final void o3(boolean z) {
        boolean z2 = false;
        if (this.h1 != 0) {
            w8d b2 = getMessagesController().b2(Long.valueOf(this.h1));
            if (b2 != null) {
                x8d x8dVar = this.z2;
                if (x8dVar != null && x8dVar.video_calls_available) {
                    z2 = true;
                }
                efi.m(b2, z, z2, getParentActivity(), this.z2, getAccountInstance());
                return;
            }
            return;
        }
        if (this.i1 != 0) {
            jc2 i1 = getMessagesController().i1(this.i1, false, null);
            jlb jlbVar = this.I2;
            if (i1 != null) {
                efi.l(jlbVar, null, false, null, getParentActivity(), this, getAccountInstance());
                return;
            }
            l5 accountInstance = getAccountInstance();
            if (getParentActivity() != null) {
                mx5.z0(getParentActivity(), -jlbVar.id, accountInstance, new k78((Object) jlbVar, (Object) this, (Object) accountInstance, (byte) 20));
            }
        }
    }

    public final void o4() {
        float min = Math.min(this.g2, 0.25f) / 0.25f;
        boolean z = this.t1;
        ew8 ew8Var = this.x0;
        if (z) {
            ew8Var.setAlpha(1.0f - min);
            this.x0.setBlurIntensity(0.0f);
            this.x0.setGooeyEnabled(false);
            this.x0.setVisibility(this.g2 >= 1.0f ? 8 : 0);
        } else {
            ew8Var.setHideProgress(this.g2);
        }
        ls8 ls8Var = this.y0;
        if (ls8Var != null && this.M1 != 2) {
            float f = this.g2;
            ls8Var.setAlpha(f > 0.0f ? pm.V1(1.0f, 0.0f, pm.B1(f, 0.0f, 0.5f)) : 1.0f);
        }
        q4();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        jp5 jp5Var = this.u0;
        if (jp5Var != null) {
            jp5Var.h(i, i2, intent);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        as8 as8Var;
        ofa ofaVar;
        if (super.onBackPressed(z)) {
            as8 as8Var2 = this.R;
            if (as8Var2 == null || (ofaVar = as8Var2.z0) == null || !ofaVar.s0) {
                if (as8Var2 == null || !as8Var2.v0()) {
                    if (this.V4 == -1 || (as8Var = this.R) == null || !as8Var.r1) {
                        return this.actionBar.isEnabled();
                    }
                    if (z) {
                        as8Var.E(true);
                    }
                } else if (z) {
                    if (!this.R.j0()) {
                        this.R.J();
                        return false;
                    }
                    if (getParentActivity() != null && this.visibleDialog == null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.D0, getParentActivity());
                        String M0 = md6.M0(2131745807, null);
                        bf bfVar = alertDialog$Builder.a;
                        bfVar.V = M0;
                        bfVar.X = md6.M0(2131745808, null);
                        alertDialog$Builder.j(md6.M0(2131751329, null), new br8(this, (byte) 6));
                        alertDialog$Builder.g(md6.M0(2131752532, null), null);
                        showDialog(bfVar);
                        TextView textView = (TextView) bfVar.d(-1);
                        if (textView != null) {
                            fwe.X(textView, eve.k7, this.D0);
                            return false;
                        }
                    }
                }
            } else if (z) {
                c4();
                return false;
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        UndoView undoView = this.P;
        if (undoView != null) {
            undoView.d(true, 0);
        }
        super.onBecomeFullyHidden();
        this.J6 = false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        View view;
        super.onBecomeFullyVisible();
        K4();
        this.J6 = true;
        a2();
        if (!this.M0 || this.A5 || (view = this.fragmentView) == null) {
            return;
        }
        this.A5 = true;
        this.g5 = true;
        view.requestLayout();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        View m;
        super.onConfigurationChanged(configuration);
        as8 as8Var = this.R;
        if (as8Var != null) {
            as8Var.onConfigurationChanged(configuration);
        }
        I2();
        if (this.r2 && this.t2 && (m = this.c.m(0)) != null) {
            this.a.scrollBy(0, m.getTop() - r2());
        }
        View view = this.fragmentView;
        if (view == null) {
            return;
        }
        view.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 9));
    }

    /* JADX WARN: Code restructure failed: missing block: B:171:0x0540, code lost:
    
        if (((nka) r0.getSubtitleTextView()).getLeftDrawable() != null) goto L190;
     */
    /* JADX WARN: Removed duplicated region for block: B:277:0x089f  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0889  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AnimatorSet onCustomTransitionAnimation(boolean z, Runnable runnable) {
        org.telegram.ui.ActionBar.a aVar;
        t7 t7Var;
        gu8 gu8Var;
        t7 t7Var2;
        Object obj;
        t6 t6Var;
        t7 i;
        String str;
        long j;
        float f;
        float f2;
        float f3;
        boolean z2;
        jlb jlbVar;
        dk3 dk3Var;
        aj3 aj3Var;
        byte b = 1;
        if (!this.M0) {
            C4();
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
                this.u5 = null;
                hm5 hm5Var = this.parentLayout;
                if (hm5Var != null && hm5Var.getFragmentStack().size() >= 2) {
                    Object obj2 = (org.telegram.ui.ActionBar.e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2);
                    if (obj2 instanceof yy1) {
                        this.v5 = (yy1) obj2;
                    }
                    if (obj2 instanceof dl6) {
                        obj2 = ((dl6) obj2).Q;
                    }
                    if ((obj2 instanceof dk3) && (aj3Var = (dk3Var = (dk3) obj2).K3) != null) {
                        fj3 fj3Var = aj3Var.a;
                        if (qm8.B(fj3Var)) {
                            this.u5 = dk3Var;
                            this.v5 = fj3Var;
                        }
                    }
                }
                Object obj3 = this.v5;
                if (obj3 == null || ((org.telegram.ui.ActionBar.e) obj3).getActionBar() == null) {
                    aVar = null;
                } else {
                    aVar = ((org.telegram.ui.ActionBar.e) this.v5).getActionBar();
                    aVar.setSkipDrawChild(true);
                }
                yy1 yy1Var = this.v5;
                boolean z3 = (yy1Var instanceof ku1) && ((ku1) yy1Var).e != null;
                if (yy1Var != null) {
                    ImageView imageView5 = this.m0;
                    if (imageView5 != null) {
                        if (!(yy1Var instanceof ku1) || (jlbVar = ((ku1) yy1Var).e) == null || jlbVar.linked_community_id == 0) {
                            imageView5.setTag(null);
                            this.m0.setVisibility(8);
                        } else {
                            imageView5.setTag(1);
                            this.m0.setVisibility(0);
                        }
                    }
                    if (this.p0 != null) {
                        yy1 yy1Var2 = this.v5;
                        if ((yy1Var2 instanceof ku1) && lc2.p0(((ku1) yy1Var2).e)) {
                            this.l0.setTag(null);
                            this.l0.setVisibility(8);
                        } else {
                            eub eubVar = this.H2;
                            if (eubVar != null) {
                                this.p0.b(eubVar.ttl);
                                this.l0.setTag(1);
                                this.l0.setVisibility(0);
                            } else {
                                x8d x8dVar = this.z2;
                                if (x8dVar != null) {
                                    this.p0.b(x8dVar.ttl_period);
                                    if (!this.N1 || this.z2.ttl_period == 0) {
                                        this.l0.setTag(null);
                                        this.l0.setVisibility(8);
                                    } else {
                                        this.l0.setTag(1);
                                        this.l0.setVisibility(0);
                                    }
                                } else {
                                    nlb nlbVar = this.y2;
                                    if (nlbVar != null) {
                                        this.p0.b(nlbVar.ttl_period);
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
                    E4();
                }
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.setDuration(this.M1 == 2 ? 250L : 180L);
                this.a.setLayerType(2, null);
                if (z) {
                    this.y6 = 0.0f;
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.r.getLayoutParams();
                    t7Var = null;
                    layoutParams.rightMargin = (int) ((pm.p * (-21.0f)) + pm.M(8.0f));
                    this.r.setLayoutParams(layoutParams);
                    if (this.M1 != 2) {
                        j = 0;
                        int ceil = (int) Math.ceil((pm.p * 21.0f) + (pm.q.x - pm.M(117.0f)));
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
                        this.V1 = r2();
                    } else {
                        str = "avatarAnimationProgress";
                        j = 0;
                        f = 1.0f;
                        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
                        layoutParams3.width = (int) ((pm.q.x - pm.M(32.0f)) / 1.38f);
                        this.f.setLayoutParams(layoutParams3);
                    }
                    this.fragmentView.setBackgroundColor(0);
                    setAvatarAnimationProgress(0.0f);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(ObjectAnimator.ofFloat(this, str, 0.0f, 1.0f));
                    p39 p39Var = this.s;
                    if (p39Var != null && p39Var.getTag() == null) {
                        this.s.setScaleX(0.2f);
                        this.s.setScaleY(0.2f);
                        this.s.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.s, (Property<p39, Float>) View.SCALE_X, f));
                        arrayList.add(ObjectAnimator.ofFloat(this.s, (Property<p39, Float>) View.SCALE_Y, f));
                        arrayList.add(ObjectAnimator.ofFloat(this.s, (Property<p39, Float>) View.ALPHA, f));
                    }
                    ls8 ls8Var = this.y0;
                    if (ls8Var != null && this.M1 == 2) {
                        ls8Var.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.y0, (Property<ls8, Float>) View.ALPHA, f));
                    }
                    if (this.M1 == 2) {
                        this.v0 = l2(this.i0.getImageReceiver());
                        this.f.setTextColor(-1);
                        this.r.setTextColor(-1275068417);
                        this.actionBar.L(1090519039, false);
                        bu8 bu8Var = this.U6;
                        if (bu8Var != null) {
                            bu8Var.a(603979775);
                        }
                        rt8 rt8Var = this.Q;
                        rt8Var.I = true;
                        rt8Var.setVisibility(0);
                    }
                    byte b2 = this.M1;
                    ks1 ks1Var = this.f;
                    if (b2 == 2) {
                        ks1Var.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.f, (Property<ks1, Float>) View.ALPHA, f));
                    } else {
                        ks1Var.setAlpha(f);
                    }
                    if (this.y0 != null) {
                        long a = a();
                        ls8 ls8Var2 = this.y0;
                        if (a > j) {
                            ls8Var2.setAlpha(0.0f);
                            f2 = 1.0f;
                            arrayList.add(ObjectAnimator.ofFloat(this.y0, (Property<ls8, Float>) View.ALPHA, 1.0f));
                        } else {
                            f2 = 1.0f;
                            ls8Var2.setAlpha(1.0f);
                            this.y0.setFragmentTransitionProgress(0.0f);
                            arrayList.add(ObjectAnimator.ofFloat(this.y0, "fragmentTransitionProgress", 1.0f));
                        }
                    } else {
                        f2 = 1.0f;
                    }
                    aw8 aw8Var = this.z0;
                    if (aw8Var != null) {
                        aw8Var.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.z0, (Property<aw8, Float>) View.ALPHA, f2));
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
                        arrayList.add(ObjectAnimator.ofFloat(this.T0, (Property<zja, Float>) View.ALPHA, 1.0f));
                    }
                    if (this.Q0) {
                        this.U0.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.U0, (Property<zja, Float>) View.ALPHA, 1.0f));
                    }
                    if (this.R0) {
                        this.V0.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.V0, (Property<zja, Float>) View.ALPHA, 1.0f));
                    }
                    if (this.b1.getTag() != null) {
                        this.b1.setAlpha(0.0f);
                        f3 = 1.0f;
                        arrayList.add(ObjectAnimator.ofFloat(this.b1, (Property<ImageView, Float>) View.ALPHA, 1.0f));
                    } else {
                        f3 = 1.0f;
                    }
                    js8 js8Var = this.i0;
                    if (js8Var != null) {
                        js8Var.setCrossfadeProgress(f3);
                        arrayList.add(ObjectAnimator.ofFloat(this.i0, ct8.k0, 0.0f));
                    }
                    nka F2 = F2();
                    this.k5 = F2;
                    if (F2 != null) {
                        this.f.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.f, (Property<ks1, Float>) View.ALPHA, 1.0f));
                    }
                    yy1 yy1Var3 = this.v5;
                    if (yy1Var3 != null) {
                        x72 r = yy1Var3.r();
                        if (r != null) {
                            u72 u72Var = r.e;
                            View A2 = A2();
                            RectF rectF = this.z6;
                            this.y6 = vrf.c(u72Var, A2, rectF) ? rectF.left : 0.0f;
                            if (r.getSubtitleTextView() instanceof nka) {
                            }
                        }
                        if (!r.W[0] && !M2(r) && !L2(r)) {
                            z2 = false;
                            setAvatarAnimationProgress(0.0f);
                        }
                        this.i5 = r.getSubtitleTextView();
                        this.j5 = E2();
                        this.c0.invalidate();
                        this.r.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.r, (Property<ks8, Float>) View.ALPHA, 1.0f));
                        z2 = true;
                        setAvatarAnimationProgress(0.0f);
                    } else {
                        z2 = false;
                    }
                    if (!z2) {
                        byte b3 = this.M1;
                        ks8 ks8Var = this.r;
                        if (b3 == 2) {
                            ks8Var.setAlpha(0.0f);
                            arrayList.add(ObjectAnimator.ofFloat(this.r, (Property<ks8, Float>) View.ALPHA, 1.0f));
                        } else {
                            ks8Var.setAlpha(1.0f);
                        }
                    }
                    animatorSet.playTogether(arrayList);
                } else {
                    t7Var = null;
                    this.V1 = this.T1;
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(ObjectAnimator.ofFloat(this, "avatarAnimationProgress", 1.0f, 0.0f));
                    p39 p39Var2 = this.s;
                    if (p39Var2 != null) {
                        arrayList2.add(ObjectAnimator.ofFloat(p39Var2, (Property<p39, Float>) View.SCALE_X, 0.2f));
                        arrayList2.add(ObjectAnimator.ofFloat(this.s, (Property<p39, Float>) View.SCALE_Y, 0.2f));
                        arrayList2.add(ObjectAnimator.ofFloat(this.s, (Property<p39, Float>) View.ALPHA, 0.0f));
                    }
                    if (this.M1 == 2) {
                        arrayList2.add(ObjectAnimator.ofFloat(this.f, (Property<ks1, Float>) View.ALPHA, 0.0f));
                    }
                    ls8 ls8Var3 = this.y0;
                    if (ls8Var3 != null) {
                        if (this.l1 > 0) {
                            arrayList2.add(ObjectAnimator.ofFloat(ls8Var3, (Property<ls8, Float>) View.ALPHA, 0.0f));
                        } else {
                            arrayList2.add(ObjectAnimator.ofFloat(ls8Var3, "fragmentTransitionProgress", 0.0f));
                        }
                    }
                    aw8 aw8Var2 = this.z0;
                    if (aw8Var2 != null) {
                        arrayList2.add(ObjectAnimator.ofFloat(aw8Var2, (Property<aw8, Float>) View.ALPHA, 0.0f));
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
                        arrayList2.add(ObjectAnimator.ofFloat(this.T0, (Property<zja, Float>) View.ALPHA, 0.0f));
                    }
                    if (this.Q0) {
                        this.U0.setAlpha(1.0f);
                        arrayList2.add(ObjectAnimator.ofFloat(this.U0, (Property<zja, Float>) View.ALPHA, 0.0f));
                    }
                    if (this.R0) {
                        this.V0.setAlpha(1.0f);
                        arrayList2.add(ObjectAnimator.ofFloat(this.V0, (Property<zja, Float>) View.ALPHA, 0.0f));
                    }
                    ImageView imageView6 = this.b1;
                    if (imageView6 != null) {
                        arrayList2.add(ObjectAnimator.ofFloat(imageView6, (Property<ImageView, Float>) View.ALPHA, imageView6.getAlpha(), 0.0f));
                    }
                    js8 js8Var2 = this.i0;
                    if (js8Var2 != null) {
                        arrayList2.add(ObjectAnimator.ofFloat(js8Var2, ct8.k0, 1.0f));
                    }
                    nka F22 = F2();
                    this.k5 = F22;
                    if (F22 != null) {
                        arrayList2.add(ObjectAnimator.ofFloat(this.f, (Property<ks1, Float>) View.ALPHA, 0.0f));
                    }
                    org.telegram.ui.ActionBar.e eVar = this.parentLayout.getFragmentStack().size() > 1 ? (org.telegram.ui.ActionBar.e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2) : null;
                    if (eVar instanceof ku1) {
                        ku1 ku1Var = (ku1) eVar;
                        yq1 yq1Var = ku1Var.t1;
                        pm.L(yq1Var, new uv7((Object) this, (Object) yq1Var, (Object) ku1Var, (byte) 27));
                        View subtitleTextView = yq1Var.getSubtitleTextView();
                        if (((subtitleTextView instanceof nka) && ((nka) subtitleTextView).getLeftDrawable() != null) || yq1Var.W[0] || M2(yq1Var) || L2(yq1Var)) {
                            this.i5 = yq1Var.getSubtitleTextView();
                            this.j5 = E2();
                            this.c0.invalidate();
                            arrayList2.add(ObjectAnimator.ofFloat(this.r, (Property<ks8, Float>) View.ALPHA, 0.0f));
                            animatorSet.playTogether(arrayList2);
                            gu8Var = this.V6;
                            if (gu8Var != null) {
                                gu8Var.animate().alpha(0.0f).setDuration(200L).setInterpolator(q33.h).start();
                            }
                        }
                        if (this.M1 == 2) {
                            arrayList2.add(ObjectAnimator.ofFloat(this.r, (Property<ks8, Float>) View.ALPHA, 0.0f));
                        }
                        animatorSet.playTogether(arrayList2);
                        gu8Var = this.V6;
                        if (gu8Var != null) {
                        }
                    } else {
                        yy1 yy1Var4 = this.v5;
                        if (yy1Var4 != null && yy1Var4.r() != null) {
                            x72 r2 = this.v5.r();
                            pm.L(r2, new xo8(this, r2, (byte) 13));
                            if (M2(r2) || L2(r2)) {
                                this.i5 = r2.getSubtitleTextView();
                                this.j5 = E2();
                                this.c0.invalidate();
                                arrayList2.add(ObjectAnimator.ofFloat(this.r, (Property<ks8, Float>) View.ALPHA, 0.0f));
                                animatorSet.playTogether(arrayList2);
                                gu8Var = this.V6;
                                if (gu8Var != null) {
                                }
                            }
                        }
                        if (this.M1 == 2) {
                        }
                        animatorSet.playTogether(arrayList2);
                        gu8Var = this.V6;
                        if (gu8Var != null) {
                        }
                    }
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new hr8(this, b));
                animatorSet.playTogether(ofFloat);
                if (this.S0 == null || (obj = this.v5) == null || (t6Var = ((org.telegram.ui.ActionBar.e) obj).getActionBar().I) == null || (i = t6Var.i(32)) == null || i.getVisibility() != 0) {
                    t7Var2 = t7Var;
                } else {
                    i.setAlpha(0.0f);
                    if (z) {
                        this.S0.setVisibility(0);
                    }
                    this.S0.setTag(i);
                    t7Var2 = i;
                }
                animatorSet.addListener(new m02(this, aVar, t7Var2, runnable, (byte) 4));
                animatorSet.setInterpolator(this.M1 == 2 ? q33.f : new DecelerateInterpolator());
                pm.i3(new mu(animatorSet, (byte) 1), 50L);
                return animatorSet;
            }
        }
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        cs8 cs8Var = this.a;
        if (cs8Var != null) {
            cs8Var.n1();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0468  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0476  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x046f  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onFragmentCreate() {
        long e;
        sga sgaVar;
        qt8 qt8Var;
        this.h1 = this.arguments.getLong("user_id", 0L);
        this.i1 = this.arguments.getLong("chat_id", 0L);
        this.j1 = this.arguments.getLong("topic_id", 0L);
        this.k1 = this.arguments.getBoolean("saved", false);
        this.u1 = this.arguments.getBoolean("similar", false);
        this.t1 = this.j1 != 0;
        this.H1 = this.arguments.getLong("ban_chat_id", 0L);
        this.n5 = this.arguments.getInt("report_reaction_message_id", 0);
        this.o5 = this.arguments.getLong("report_reaction_from_dialog_id", 0L);
        this.q5 = this.arguments.getBoolean("show_add_to_contacts", true);
        this.r5 = x98.i(this.arguments.getString("vcard_phone"), false);
        this.s5 = this.arguments.getString("vcard_first_name");
        this.t5 = this.arguments.getString("vcard_last_name");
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
                jlb O0 = getMessagesController().O0(Long.valueOf(this.i1));
                this.I2 = O0;
                if (O0 == null) {
                    CountDownLatch countDownLatch = new CountDownLatch(1);
                    getMessagesStorage().a.b(new xo8(this, countDownLatch, (byte) 14));
                    try {
                        countDownLatch.await();
                    } catch (Exception e2) {
                        xc4.g(e2, true);
                    }
                    if (this.I2 != null) {
                        getMessagesController().f4(true, this.I2);
                    }
                }
                s24 s24Var = this.b2;
                if (s24Var != null) {
                    s24Var.j();
                }
                if (this.I2.megagroup) {
                    n2(true);
                } else {
                    this.F1 = null;
                }
                getNotificationCenter().b(this, jq7.V);
                getNotificationCenter().b(this, jq7.i1);
                getNotificationCenter().b(this, jq7.x2);
                getNotificationCenter().b(this, jq7.d1);
                getNotificationCenter().b(this, jq7.v3);
                jq7.e().b(this, jq7.K5);
                this.G2 = new ArrayList();
                z4(true);
                if (this.y2 == null) {
                    this.y2 = getMessagesController().P0(this.i1);
                }
                if (lc2.T(this.I2)) {
                    getMessagesController().h3(this.classGuid, this.i1, true);
                } else if (this.y2 == null) {
                    this.y2 = getMessagesStorage().J0(this.i1, false, null, false, false, 0);
                }
                m4();
                e = getUserConfig().e();
                if (this.h1 != e) {
                }
                this.v1 = true;
                sgaVar = this.U;
                if (sgaVar != null) {
                    sgaVar.b(this);
                    this.U = null;
                    sgaVar = null;
                }
                if (sgaVar == null) {
                }
                sgaVar.y.add(this);
                getNotificationCenter().b(this, 2);
                getNotificationCenter().b(this, 1);
                getNotificationCenter().b(this, jq7.s);
                getNotificationCenter().b(this, jq7.u);
                getNotificationCenter().b(this, jq7.z5);
                getNotificationCenter().b(this, jq7.F1);
                getNotificationCenter().b(this, jq7.e0);
                getNotificationCenter().b(this, jq7.E5);
                getNotificationCenter().b(this, jq7.O5);
                getNotificationCenter().b(this, jq7.o3);
                getNotificationCenter().b(this, jq7.o5);
                getNotificationCenter().b(this, jq7.E3);
                getNotificationCenter().b(this, jq7.I3);
                getNotificationCenter().b(this, jq7.g4);
                if (J2()) {
                }
                getNotificationCenter().b(this, jq7.J3);
                getNotificationCenter().b(this, jq7.A1);
                getNotificationCenter().b(this, jq7.l3);
                getNotificationCenter().b(this, jq7.M3);
                getNotificationCenter().b(this, jq7.c4);
                getNotificationCenter().b(this, jq7.d4);
                jq7.e().b(this, jq7.r4);
                C4();
                qt8Var = this.d;
                if (qt8Var != null) {
                }
                if (this.arguments.containsKey("preload_messages")) {
                }
                if (this.h1 != 0) {
                    getConnectionsManager().sendRequest(new ywd(), new nr8(this, (byte) 5));
                }
                setBulletinDelegate(new oz(this, (byte) 19));
                if (this.h1 != 0) {
                    getMessagesController().T0(null);
                }
                K3();
                this.c7 = !this.M0 ? pm.M(72.0f) : 0;
                this.d7 = this.M0 ? pm.M(64.0f) : 0;
                return true;
            }
            return false;
        }
        long j = this.arguments.getLong("dialog_id", 0L);
        this.l1 = j;
        if (j != 0) {
            this.H2 = getMessagesController().c1(Integer.valueOf((int) (this.l1 & 4294967295L)));
        }
        s24 s24Var2 = this.b2;
        if (s24Var2 != null) {
            s24Var2.j();
        }
        w8d b2 = getMessagesController().b2(Long.valueOf(this.h1));
        if (b2 != null) {
            getNotificationCenter().b(this, jq7.N);
            getNotificationCenter().b(this, jq7.u1);
            getNotificationCenter().b(this, jq7.c0);
            getNotificationCenter().b(this, jq7.a0);
            getNotificationCenter().b(this, jq7.i0);
            getNotificationCenter().b(this, jq7.F0);
            getNotificationCenter().b(this, jq7.G0);
            getNotificationCenter().b(this, jq7.m0);
            jq7.e().b(this, jq7.G4);
            this.n1 = getMessagesController().C0.indexOfKey(this.h1) >= 0;
            if (b2.bot) {
                this.v2 = true;
                ut6 mediaDataController = getMediaDataController();
                long j2 = b2.id;
                mediaDataController.K0(j2, j2, true, this.classGuid, null);
            }
            this.z2 = getMessagesController().c2(this.h1);
            getMessagesController().i3(getMessagesController().b2(Long.valueOf(this.h1)), this.classGuid, true, null);
            this.F1 = null;
            if (hif.D(b2)) {
                jp5 jp5Var = new jp5(0, true, true);
                this.u0 = jp5Var;
                jp5Var.L = true;
                jp5Var.a = this;
                jp5Var.b = this;
                getMediaDataController().A();
                getMessagesController().o3();
                getMessagesController().r3(this.classGuid, getUserConfig().f(), true);
            }
            this.l5 = this.arguments.getInt("actionBarColor", 0);
            e = getUserConfig().e();
            if ((this.h1 != e || this.l1 == e) && !this.v1) {
                this.v1 = true;
            }
            sgaVar = this.U;
            if (sgaVar != null && sgaVar.s != this.j1) {
                sgaVar.b(this);
                this.U = null;
                sgaVar = null;
            }
            if (sgaVar == null) {
                sgaVar = new sga(this);
                this.U = sgaVar;
            }
            sgaVar.y.add(this);
            getNotificationCenter().b(this, 2);
            getNotificationCenter().b(this, 1);
            getNotificationCenter().b(this, jq7.s);
            getNotificationCenter().b(this, jq7.u);
            getNotificationCenter().b(this, jq7.z5);
            getNotificationCenter().b(this, jq7.F1);
            getNotificationCenter().b(this, jq7.e0);
            getNotificationCenter().b(this, jq7.E5);
            getNotificationCenter().b(this, jq7.O5);
            getNotificationCenter().b(this, jq7.o3);
            getNotificationCenter().b(this, jq7.o5);
            getNotificationCenter().b(this, jq7.E3);
            getNotificationCenter().b(this, jq7.I3);
            getNotificationCenter().b(this, jq7.g4);
            if (J2()) {
                oc E0 = getMessagesController().E0();
                E0.g();
                E0.h();
            }
            getNotificationCenter().b(this, jq7.J3);
            getNotificationCenter().b(this, jq7.A1);
            getNotificationCenter().b(this, jq7.l3);
            getNotificationCenter().b(this, jq7.M3);
            getNotificationCenter().b(this, jq7.c4);
            getNotificationCenter().b(this, jq7.d4);
            jq7.e().b(this, jq7.r4);
            C4();
            qt8Var = this.d;
            if (qt8Var != null) {
                qt8Var.f();
            }
            if (this.arguments.containsKey("preload_messages")) {
                getMessagesController().s0(this.h1, 0, null);
            }
            if (this.h1 != 0 && hif.D(getMessagesController().b2(Long.valueOf(this.h1)))) {
                getConnectionsManager().sendRequest(new ywd(), new nr8(this, (byte) 5));
            }
            setBulletinDelegate(new oz(this, (byte) 19));
            if (this.h1 != 0 && hif.D(getMessagesController().b2(Long.valueOf(this.h1))) && !this.v1) {
                getMessagesController().T0(null);
            }
            K3();
            this.c7 = !this.M0 ? pm.M(72.0f) : 0;
            this.d7 = this.M0 ? pm.M(64.0f) : 0;
            return true;
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        as8 as8Var = this.R;
        if (as8Var != null) {
            as8Var.S0();
        }
        sga sgaVar = this.U;
        if (sgaVar != null) {
            sgaVar.b(this);
        }
        sga sgaVar2 = this.U;
        if (sgaVar2 != null) {
            sgaVar2.y.remove(this);
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, jq7.s);
        getNotificationCenter().n(this, jq7.u);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, jq7.z5);
        getNotificationCenter().n(this, jq7.F1);
        getNotificationCenter().n(this, jq7.e0);
        getNotificationCenter().n(this, jq7.E5);
        getNotificationCenter().n(this, jq7.O5);
        getNotificationCenter().n(this, jq7.o3);
        getNotificationCenter().n(this, jq7.o5);
        getNotificationCenter().n(this, jq7.E3);
        getNotificationCenter().n(this, jq7.I3);
        getNotificationCenter().n(this, jq7.g4);
        getNotificationCenter().n(this, jq7.J3);
        getNotificationCenter().n(this, jq7.A1);
        getNotificationCenter().n(this, jq7.l3);
        getNotificationCenter().n(this, jq7.M3);
        getNotificationCenter().n(this, jq7.c4);
        getNotificationCenter().n(this, jq7.d4);
        jq7.e().n(this, jq7.r4);
        ja5 ja5Var = this.r0;
        if (ja5Var != null) {
            ja5Var.K();
        }
        ou8 ou8Var = this.q0;
        if (ou8Var != null) {
            ou8Var.c();
        }
        this.r6 = null;
        if (this.h1 != 0) {
            getNotificationCenter().n(this, jq7.u1);
            getNotificationCenter().n(this, jq7.N);
            getNotificationCenter().n(this, jq7.c0);
            getNotificationCenter().n(this, jq7.a0);
            getNotificationCenter().n(this, jq7.i0);
            getNotificationCenter().n(this, jq7.F0);
            getNotificationCenter().n(this, jq7.G0);
            getNotificationCenter().n(this, jq7.m0);
            jq7.e().n(this, jq7.G4);
            getMessagesController().m1.remove(Long.valueOf(this.h1));
        } else if (this.i1 != 0) {
            jq7.e().n(this, jq7.K5);
            getNotificationCenter().n(this, jq7.v3);
            getNotificationCenter().n(this, jq7.V);
            getNotificationCenter().n(this, jq7.i1);
            getNotificationCenter().n(this, jq7.x2);
            getNotificationCenter().n(this, jq7.d1);
        }
        js8 js8Var = this.i0;
        if (js8Var != null) {
            js8Var.setImageDrawable(null);
        }
        jp5 jp5Var = this.u0;
        if (jp5Var != null) {
            jp5Var.c();
        }
        ta5 ta5Var = this.h5;
        if (ta5Var != null) {
            ta5Var.c();
        }
        ox6 ox6Var = this.C2;
        if (ox6Var != null && this.B2) {
            ox6Var.c(true);
            this.C2 = null;
        }
        k71 k71Var = this.M5;
        if (k71Var != null) {
            this.M5 = null;
            pm.h3(k71Var);
        }
        setBulletinDelegate(null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        UndoView undoView = this.P;
        if (undoView != null) {
            undoView.d(true, 0);
        }
        jp5 jp5Var = this.u0;
        if (jp5Var != null) {
            jp5Var.i();
        }
        s24 s24Var = this.b2;
        if (s24Var != null) {
            s24Var.g();
        }
        as8 as8Var = this.R;
        if (as8Var != null) {
            as8Var.w();
            ufa ufaVar = as8Var.M;
            if (ufaVar != null) {
                ufaVar.e = false;
                if (ufaVar.c != null) {
                    ufaVar.a.onPause();
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        boolean z;
        boolean z2;
        jp5 jp5Var = this.u0;
        if (jp5Var != null) {
            jp5Var.j(i, strArr, iArr);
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
                efi.h(getParentActivity(), null, i);
                return;
            } else {
                efi.l(this.I2, null, getMessagesController().i1(this.i1, false, null) == null, null, getParentActivity(), this, getAccountInstance());
                return;
            }
        }
        w8d b2 = getMessagesController().b2(Long.valueOf(this.h1));
        if (b2 == null) {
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
            efi.h(getParentActivity(), null, i);
            return;
        }
        boolean z3 = i == 102;
        x8d x8dVar = this.z2;
        efi.m(b2, z3, x8dVar != null && x8dVar.video_calls_available, getParentActivity(), this.z2, getAccountInstance());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        w8d b2;
        zf8 zf8Var;
        super.onResume();
        as8 as8Var = this.R;
        if (as8Var != null) {
            as8Var.U0 = true;
            uga ugaVar = as8Var.n;
            if (ugaVar != null) {
                ugaVar.f();
            }
            oga ogaVar = as8Var.s;
            if (ogaVar != null) {
                ogaVar.f();
            }
            al8 al8Var = as8Var.r;
            if (al8Var != null) {
                al8Var.X(false);
            }
            for (int i = 0; i < as8Var.b0.length; i++) {
                as8Var.O(i);
            }
            ufa ufaVar = as8Var.M;
            if (ufaVar != null) {
                ufaVar.e = true;
                if (ufaVar.c != null) {
                    ufaVar.a.onResume();
                }
            }
        }
        I2();
        qt8 qt8Var = this.d;
        if (qt8Var != null) {
            this.f5 = true;
            qt8Var.f();
        }
        if (!((ActionBarLayout) this.parentLayout).w() && (zf8Var = this.X) != null && zf8Var.getVisibility() == 0) {
            this.X.setVisibility(8);
            this.X.setBackground(null);
        }
        jp5 jp5Var = this.u0;
        if (jp5Var != null) {
            jp5Var.k();
            setParentActivityTitle(md6.M0(2131745018, null));
        }
        B4(true);
        View view = this.fragmentView;
        if (view != null) {
            view.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 9));
        }
        ks1 ks1Var = this.f;
        if (ks1Var != null) {
            setParentActivityTitle(ks1Var.getText());
        }
        if (this.h1 != 0 && (b2 = getMessagesController().b2(Long.valueOf(this.h1))) != null && b2.photo == null && this.T1 >= r2()) {
            this.n2.cancel();
            float[] fArr = this.q2;
            fArr[0] = 1.0f;
            fArr[1] = 0.0f;
            L3(1.0f);
            this.r0.setVisibility(8);
            this.T1 = r2();
            this.s2 = false;
            this.c.g1(0, r2() - this.a.getPaddingTop());
        }
        s24 s24Var = this.b2;
        if (s24Var != null) {
            s24Var.a();
        }
        v4();
        k3(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            this.C0.setColor(eve.u0(eve.c6, this.D0));
            d4();
            G4();
            O1();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        sja sjaVar;
        if (z && (sjaVar = this.simpleActionBar) != null) {
            sjaVar.setAlpha(1.0f);
        }
        if (z) {
            if (!z2) {
                byte b = this.M1;
                if (b != 0 && this.P1) {
                    if (b == 1) {
                        this.o2 = 0.0f;
                        nta ntaVar = this.W;
                        if (ntaVar != null) {
                            ntaVar.setParentExpanded(0.0f);
                        }
                        ar8 ar8Var = this.d0;
                        if (ar8Var != null) {
                            ar8Var.setParentExpanded(0.0f);
                        }
                        N3(0.0f);
                        qw8 qw8Var = this.f0;
                        if (qw8Var != null) {
                            qw8Var.setParentExpanded(0.0f);
                        }
                    }
                    this.J1 = false;
                    T1();
                    if (this.L1) {
                        Y1(true);
                    }
                }
                if (!this.A5) {
                    this.A5 = true;
                    this.g5 = true;
                    this.fragmentView.requestLayout();
                }
            }
            getNotificationCenter().j(this.b5);
            zf8 zf8Var = this.X;
            if (zf8Var != null && zf8Var.getVisibility() == 0) {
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
        zf8 zf8Var = this.X;
        if (zf8Var == null || zf8Var.getVisibility() != 0) {
            return;
        }
        zf8 zf8Var2 = this.X;
        if (z) {
            zf8Var2.setAlpha(1.0f - f);
        } else {
            zf8Var2.setAlpha(f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        ImageView imageView;
        ar8 ar8Var;
        super.onTransitionAnimationStart(z, z2);
        this.w6 = z;
        if (z && (ar8Var = this.d0) != null) {
            ArrayList arrayList = ar8Var.a;
            if (ar8Var.I == 6) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    xq8 xq8Var = (xq8) arrayList.get(i);
                    n39 n39Var = xq8Var.k;
                    if (n39Var != null) {
                        if (xq8Var.a == 15) {
                            n39Var.I(14);
                        } else {
                            n39Var.I(0);
                        }
                        xq8Var.k.start();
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
                    float[] fArr = this.r6;
                    if (fArr == null) {
                        fArr = new float[14];
                        this.r6 = fArr;
                    }
                    this.I1 = this.T1;
                    fArr[0] = this.b0.getScaleX();
                    this.r6[1] = this.b0.getTranslationX();
                    this.r6[2] = this.b0.getTranslationY();
                    ar8 ar8Var2 = this.d0;
                    if (ar8Var2 != null) {
                        this.r6[3] = ar8Var2.getAlpha();
                    }
                    aw8 aw8Var = this.z0;
                    if (aw8Var != null) {
                        float[] fArr2 = this.r6;
                        fArr2[4] = aw8Var.r;
                        fArr2[5] = aw8Var.s;
                    }
                    if (this.U6 != null) {
                        this.r6[6] = r0.getAlpha();
                    }
                    this.r6[7] = this.f.getScaleX();
                    this.r6[8] = this.f.getTranslationY();
                    this.r6[9] = this.r.getTranslationY();
                    this.r6[10] = this.f.getLayoutParams().width;
                    float[] fArr3 = this.r6;
                    fArr3[11] = this.g2;
                    fArr3[12] = this.f.getTranslationX();
                    this.r6[13] = this.r.getTranslationX();
                    yh5 yh5Var = this.W6;
                    if (yh5Var != null) {
                        yh5Var.f(true);
                    }
                }
            }
        }
        if (z) {
            if (this.u0 != null) {
                this.b5 = getNotificationCenter().p(new int[]{jq7.r, jq7.s, jq7.Y, jq7.Z, jq7.G0, jq7.A4}, this.b5, true);
            } else {
                this.b5 = getNotificationCenter().p(new int[]{jq7.r, jq7.s, jq7.Y, jq7.Z, jq7.A4}, this.b5, true);
            }
            if (!z2 && getParentActivity() != null) {
                this.m5 = getParentActivity().getWindow().getNavigationBarColor();
            }
        }
        this.K1 = true;
        V1();
    }

    public final void p2(float[] fArr) {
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

    public final void p3() {
        x8d x8dVar = this.z2;
        if (x8dVar == null || !hif.c(x8dVar)) {
            if (this.I2 != null) {
                ai5.h.a();
            }
            showDialog(new h05(getParentActivity(), this.currentAccount, a(), null, null));
        } else {
            org.telegram.ui.ActionBar.e T = LaunchActivity.T();
            if (T != null) {
                b50.w(md6.a0(null, null, 2131743093, pth.s(a())), d41.b0(T), R.raw.error, 36);
            }
        }
    }

    public final void p4() {
        if (this.simpleActionBar != null) {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null && aVar.getVisibility() != 4) {
                this.actionBar.setVisibility(4);
            }
            float Q1 = 1.0f - ((1.0f - Q1()) * this.simpleActionBar.getActionModeFactor());
            ey9 ey9Var = this.c0;
            if (ey9Var == null || this.U1 == Q1) {
                return;
            }
            this.U1 = Q1;
            ey9Var.invalidate();
        }
    }

    @Override // zfa
    public final boolean q0() {
        return this.D1;
    }

    public final int q2() {
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        return org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + ((aVar == null || !aVar.getOccupyStatusBar()) ? 0 : pm.m);
    }

    public final void q3(boolean z) {
        boolean[] zArr = {true};
        getMessagesController().k(this.I2.id, getUserConfig().f(), null, this, true, new pq6((Object) this, z, (Object) zArr, (byte) 16), new vh((Object) this, (Object) zArr, z, (Object) this.parentLayout.getLastFragment(), (byte) 5));
        jq7.e().k(jq7.R4, new Object[0]);
    }

    public final void q4() {
        float f = 0.0f;
        if (!this.t1 && !this.J1) {
            int k2 = k2();
            f = k2 > 0 ? s3i.a(1.0f - (this.T1 / k2), 0.0f, 1.0f) : s3i.a((this.g2 - 0.6f) / 0.4f, 0.0f, 1.0f);
        }
        float f2 = this.R5;
        if (f2 != f) {
            boolean z = ((f2 > 0.5f ? 1 : (f2 == 0.5f ? 0 : -1)) > 0) != ((f > 0.5f ? 1 : (f == 0.5f ? 0 : -1)) > 0);
            this.R5 = f;
            ks1 ks1Var = this.f;
            if (ks1Var != null) {
                ks1Var.setTextColor(this.U5);
            }
            ks8 ks8Var = this.r;
            if (ks8Var != null) {
                ks8Var.setTextColor(this.V5);
            }
            j4();
            if (z) {
                jq7.e().k(jq7.A4, Boolean.TRUE);
            }
            du8 du8Var = this.g1;
            if (du8Var != null) {
                du8Var.invalidate();
            }
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
        }
        t4();
        s4();
    }

    public final int r2() {
        return k2() + s2();
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x0052, code lost:
    
        if (r18 <= pm.M(76.0f)) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r3(View view, float f, float f2, boolean z) {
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
        boolean t2 = getMessagesController().t2(j3, this.j1, null);
        if (z) {
            if (this.t1 || t2) {
                boolean z2 = !t2;
                getNotificationsController().L(j3, this.j1, z2);
                d41.A(this, z2, null).j();
                m4();
                this.d0.setNotifications(t2);
                return;
            }
        } else if (md6.a0) {
        }
        if (md6.a0 || f < view.getMeasuredWidth() - pm.M(76.0f)) {
            dc2 dc2Var = new dc2(getParentActivity(), this.currentAccount, null, true, new mg2((Object) this, j3, (byte) 6), this.D0);
            dc2Var.e(j3, this.j1, this.w5);
            if (pm.S1()) {
                ViewGroup view2 = this.parentLayout.getView();
                f3 = view2.getX() + view2.getPaddingLeft() + f;
                f4 = view2.getY() + view2.getPaddingTop() + f2;
            } else {
                f3 = f;
                f4 = f2;
            }
            if (z) {
                f4 += this.d0.getHeight() - pm.M(12.0f);
            }
            dc2Var.d(this, view, f3, f4, z);
            return;
        }
        vr7 vr7Var = (vr7) view;
        boolean z3 = vr7Var.e.h;
        boolean z4 = !z3;
        boolean A = getNotificationsController().A(j3, null, false, false);
        String r = is7.r(j3, this.j1, false);
        int i = this.currentAccount;
        if (z3) {
            SharedPreferences.Editor edit = rd7.w1(i).c4.edit();
            if (A) {
                edit.putInt("notify2_" + r, 2);
                j = 1;
            } else {
                edit.remove("notify2_" + r);
                j = 0L;
            }
            getNotificationsController().S(j3);
            if (this.j1 == 0) {
                getMessagesStorage().L1(j3, j);
                krb krbVar = (krb) getMessagesController().W.f(j3);
                if (krbVar != null) {
                    imc imcVar = new imc();
                    krbVar.notify_settings = imcVar;
                    if (A) {
                        imcVar.mute_until = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    }
                }
            }
            edit.apply();
        } else {
            SharedPreferences.Editor edit2 = rd7.w1(i).c4.edit();
            if (A) {
                edit2.remove("notify2_" + r);
            } else {
                edit2.putInt("notify2_" + r, 0);
            }
            if (this.j1 == 0) {
                getMessagesStorage().L1(j3, 0L);
                krb krbVar2 = (krb) getMessagesController().W.f(j3);
                if (krbVar2 != null) {
                    krbVar2.notify_settings = new imc();
                }
            }
            edit2.apply();
        }
        m4();
        getNotificationsController().i0(j3, this.j1, true);
        vr7Var.setChecked(z4);
        y4(true);
    }

    public final void r4() {
        as8 as8Var = this.R;
        if (as8Var == null || this.n6 == 0) {
            return;
        }
        int i = 0;
        if (as8Var.isAttachedToWindow()) {
            int max = Math.max(0, this.R.getTopPanelShift()) + (this.P5 ? pm.M(44.0f) : 0);
            i = this.R.getParent() == this.a ? Math.max(0, max - Math.max(0, (int) this.R.getY())) : max;
        }
        int i2 = this.n6 + i;
        R3(i2, this.S5);
        R3(i2, this.l6);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        jp5 jp5Var = this.u0;
        if (jp5Var != null) {
            jp5Var.f = bundle.getString("path");
        }
    }

    @Override // xj3
    public final boolean s(dk3 dk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, n6f n6fVar) {
        long j = ((gg7) arrayList.get(0)).a;
        Bundle m = sr2.m("scrollToTopOnResume", true);
        if (pth.B(j)) {
            m.putInt("enc_id", (int) (4294967295L & j));
        } else if (pth.D(j)) {
            m.putLong("user_id", j);
        } else if (pth.y(j)) {
            m.putLong("chat_id", -j);
        }
        if (!getMessagesController().C(m, dk3Var, null, null)) {
            return false;
        }
        jq7 notificationCenter = getNotificationCenter();
        int i3 = jq7.s;
        notificationCenter.n(this, i3);
        getNotificationCenter().k(i3, new Object[0]);
        presentFragment(new ku1(m), true);
        removeSelfFromStack();
        getSendMessagesHelper().q0(s6a.e(getMessagesController().b2(Long.valueOf(this.h1)), j, null, null, null, null, z2, i, i2));
        if (!TextUtils.isEmpty(charSequence)) {
            u6a.Z(l5.a(this.currentAccount), charSequence, j, 0L, z2, i, i2);
        }
        return true;
    }

    public final int s2() {
        return k2() == 0 ? pm.M(168.0f) : pm.M(152.0f);
    }

    public final void s3() {
        String str;
        x8d x8dVar;
        try {
            if (this.h1 != 0) {
                w8d b2 = getMessagesController().b2(Long.valueOf(this.h1));
                if (b2 == null) {
                    return;
                }
                if (this.J2 == null || (x8dVar = this.z2) == null || TextUtils.isEmpty(x8dVar.about)) {
                    str = String.format("https://" + getMessagesController().S2 + "/%s", hif.p(b2));
                } else {
                    str = String.format("%s https://" + getMessagesController().S2 + "/%s", this.z2.about, hif.p(b2));
                }
            } else if (this.i1 != 0) {
                jlb O0 = getMessagesController().O0(Long.valueOf(this.i1));
                if (O0 == null) {
                    return;
                }
                nlb nlbVar = this.y2;
                if (nlbVar == null || TextUtils.isEmpty(nlbVar.about)) {
                    str = String.format("https://" + getMessagesController().S2 + "/%s", lc2.K(false, O0));
                } else {
                    str = String.format("%s\nhttps://" + getMessagesController().S2 + "/%s", this.y2.about, lc2.K(false, O0));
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
            startActivityForResult(Intent.createChooser(intent, md6.M0(2131752925, null)), 500);
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    public final void s4() {
        if (this.S5 == null || this.l6 == null) {
            return;
        }
        as8 as8Var = this.R;
        boolean z = as8Var != null && as8Var.getParent() == this.a && this.R.isAttachedToWindow();
        float max = Math.max(Math.min(this.R5, this.d6), this.i6);
        this.S5.setAlpha(z ? 0.0f : max);
        this.S5.setVisibility((z || max <= 0.0f) ? 8 : 0);
        View view = this.l6;
        if (!z) {
            max = 0.0f;
        }
        view.setAlpha(max);
        if (z) {
            this.l6.setTranslationY(-(this.R.getY() + this.a.getY()));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        jp5 jp5Var = this.u0;
        if (jp5Var == null || (str = jp5Var.f) == null) {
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
        sja sjaVar = this.simpleActionBar;
        if (sjaVar != null) {
            sjaVar.setAlpha(f);
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.getBackButton().setTranslationX(pm.V1(z2(pm.M(2.0f), 2, this.actionBar.getBackButton()), pm.M(2.0f), f));
        }
        if (this.M1 == 2) {
            this.i0.setProgressToExpand(f);
            ar8 ar8Var = this.d0;
            if (ar8Var != null) {
                ar8Var.setParentExpanded(f);
            }
            N3(f);
            qw8 qw8Var = this.f0;
            if (qw8Var != null) {
                qw8Var.setParentExpanded(f);
            }
            nta ntaVar = this.W;
            if (ntaVar != null) {
                ntaVar.setParentExpanded(f);
            }
            e4();
            x4();
        }
        this.a.setAlpha(f);
        this.a.setTranslationX(pm.M(48.0f) - (pm.M(48.0f) * f));
        if (this.M1 != 2 || (u0 = this.v0) == 0) {
            if (this.h1 == 0) {
                if (lc2.S(this.currentAccount, this.i1)) {
                    boolean z = this.I2.megagroup;
                }
            }
            ave aveVar = this.D0;
            int[][] iArr = md0.L;
            u0 = eve.u0(eve.U6, aveVar);
        }
        int i = this.l5;
        if (i == 0) {
            i = eve.u0(eve.m8, this.D0);
        }
        this.g1.setBackgroundColor(im2.f(f, im2.p(i, 0), u0));
        zze zzeVar = this.p0;
        int f2 = im2.f(f, i, u0);
        zzeVar.k = true;
        zzeVar.b.setColor(f2);
        if (this.B6 != null) {
            u02 = -1;
        } else {
            if (this.h1 == 0) {
                if (lc2.S(this.currentAccount, this.i1)) {
                    boolean z2 = this.I2.megagroup;
                }
            }
            ave aveVar2 = this.D0;
            int[][] iArr2 = md0.L;
            u02 = eve.u0(eve.a8, aveVar2);
        }
        this.actionBar.M(im2.f(this.W1, eve.u0(eve.p8, this.D0), u02), false);
        int u04 = this.B6 == null ? eve.u0(eve.ei, this.D0) : -1;
        int u05 = eve.u0(eve.u8, this.D0);
        ks1 ks1Var = this.f;
        if (ks1Var != null && this.M1 != 2) {
            ks1Var.setTextColor(im2.f(f, u05, u04));
        }
        boolean[] zArr = this.N0;
        if (zArr[0]) {
            u03 = eve.u0(eve.ki, this.D0);
        } else {
            if (this.h1 == 0) {
                if (lc2.S(this.currentAccount, this.i1)) {
                    boolean z3 = this.I2.megagroup;
                }
            }
            ave aveVar3 = this.D0;
            int[][] iArr3 = md0.L;
            u03 = eve.u0(eve.b8, aveVar3);
        }
        int u06 = eve.u0(zArr[0] ? eve.ja : eve.v8, this.D0);
        ks8 ks8Var = this.r;
        if (ks8Var != null && this.M1 != 2) {
            ks8Var.setTextColor(im2.f(f, u06, N1(u03, Boolean.valueOf(zArr[0]))));
        }
        this.T1 = this.V1 * f;
        long j = this.h1;
        if (j == 0) {
            j = this.i1;
        }
        ave aveVar4 = this.D0;
        int[][] iArr4 = md0.L;
        int u07 = eve.u0(eve.j8[md0.d(j)], aveVar4);
        long j2 = this.h1;
        if (j2 == 0) {
            j2 = this.i1;
        }
        int c = md0.c(j2);
        if (u07 != c) {
            this.t0.g(im2.f(f, c, u07));
            this.i0.invalidate();
        }
        int i2 = this.m5;
        if (i2 != 0) {
            setNavigationBarColor(im2.f(f, i2, getNavigationBarColor()));
        }
        this.g1.invalidate();
        k3(true);
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        kt8 kt8Var = this.x6;
        if (kt8Var != null) {
            kt8Var.invalidate();
        }
        if (a() > 0) {
            js8 js8Var = this.i0;
            if (js8Var != null) {
                js8Var.setProgressToStoriesInsets(this.W1);
            }
            ls8 ls8Var = this.y0;
            if (ls8Var != null) {
                ls8Var.setProgressToStoriesInsets(this.W1);
            }
            aw8 aw8Var = this.z0;
            if (aw8Var != null) {
                aw8Var.setProgressToStoriesInsets(this.W1);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setParentLayout(hm5 hm5Var) {
        super.setParentLayout(hm5Var);
        s24 s24Var = this.b2;
        if (s24Var != null) {
            s24Var.g();
            this.b2 = null;
        }
        if (hm5Var == null || hm5Var.getParentActivity() == null) {
            return;
        }
        this.b2 = new s24(hm5Var.getParentActivity().getWindow(), new br8(this, (byte) 0));
    }

    public final float t2() {
        return Math.max(this.R5, this.i6);
    }

    public final void t3(View view) {
        View view2 = (View) view.getParent();
        if (view2.getTag() != null && ((Integer) view2.getTag()).intValue() == this.P3) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", this.i1);
            bundle.putLong("user_id", this.h1);
            presentFragment(new h19(bundle));
            return;
        }
        if (view2.getTag() == null || ((Integer) view2.getTag()).intValue() != this.Y2) {
            return;
        }
        if (this.h1 == getUserConfig().e()) {
            presentFragment(new PremiumPreviewFragment(0, "my_profile_gift"));
        } else if (hif.c(this.z2)) {
            b50.w(md6.a0(null, null, 2131743093, pth.s(this.h1)), d41.b0(this), R.raw.error, 36);
        } else {
            showDialog(new h05(getParentActivity(), this.currentAccount, this.h1, null, null));
        }
    }

    public final void t4() {
        if (this.simpleActionBar == null || this.X5 == null) {
            return;
        }
        ju8 ju8Var = this.a6;
        if (ju8Var != null) {
            float t2 = t2();
            if (ju8Var.m != t2) {
                ju8Var.m = t2;
                ju8Var.b();
            }
        }
        int f = im2.f(t2(), this.T5, eve.u0(eve.A6, this.D0));
        if (this.W5 != f) {
            this.W5 = f;
            this.simpleActionBar.d0(f, false);
        }
        int m = this.Y5.m();
        if (this.c6 != m) {
            this.c6 = m;
            this.simpleActionBar.i0();
        }
    }

    public final float u2(float f, float f2) {
        this.Q6 = f;
        this.S6 = f2;
        byte b = this.M1;
        float l = Utilities.l(b == 2 ? 1.0f : (this.W1 >= 1.0f || b == 0) ? this.o2 : 0.0f);
        nta ntaVar = this.W;
        return Math.max(0.0f, (B2() + this.D5) * l) + vd4.A(1.0f, l, f2 * (ntaVar != null ? ntaVar.getVisibilityFactor() : 0.0f), f);
    }

    public final void u3() {
        n39 n39Var;
        if (this.h1 == 0) {
            z3();
            return;
        }
        if (this.u0 == null) {
            y3();
            return;
        }
        w8d b2 = rd7.w1(this.currentAccount).b2(Long.valueOf(yhf.h(this.currentAccount).e()));
        if (b2 == null) {
            b2 = yhf.h(this.currentAccount).f();
        }
        if (b2 != null) {
            jp5 jp5Var = this.u0;
            u9d u9dVar = b2.photo;
            jp5Var.n((u9dVar == null || u9dVar.photo_big == null || (u9dVar instanceof w9d)) ? false : true, new i76(this, (byte) 26), new vc8(this, (byte) 3), 0);
            this.Y.I(0);
            this.Y.L(43);
            this.Z.I(0);
            this.Z.L(43);
            ar8 ar8Var = this.d0;
            if (ar8Var != null) {
                xq8 i = ar8.i(14, ar8Var.a);
                if (i != null && (n39Var = i.k) != null) {
                    n39Var.start();
                }
            } else {
                this.s.d();
            }
            wre wreVar = this.Q2;
            if (wreVar != null) {
                wreVar.getImageView().d();
            }
        }
    }

    public final void u4(boolean z) {
        as8 as8Var;
        if (this.W0 != null) {
            boolean z2 = false;
            boolean z3 = !this.j6 && ((as8Var = this.R) == null || !as8Var.v0());
            boolean z4 = this.t2;
            S3(this.T0, z3 && !z4 && this.P0, z);
            S3(this.U0, z3 && !z4 && this.Q0, z);
            S3(this.V0, z3 && this.R0, z);
            as8 as8Var2 = this.R;
            boolean z5 = (as8Var2 == null || as8Var2.h == null || !as8Var2.i0(as8Var2.getClosestTab()) || this.R.v0()) ? false : true;
            S3(this.W0, z3, z && !z5);
            as8 as8Var3 = this.R;
            if (as8Var3 != null) {
                boolean z6 = this.j6;
                if (z && !z5) {
                    z2 = true;
                }
                if (as8Var3.f2 != z6) {
                    as8Var3.f2 = z6;
                    as8Var3.B(z, z2);
                }
            }
        }
    }

    @Override // zfa
    public final boolean v() {
        return this.w6;
    }

    public final float v2(float f) {
        this.T6 = f;
        byte b = this.M1;
        return vd4.A(1.0f, Utilities.l(b == 2 ? 1.0f : (this.W1 >= 1.0f || b == 0) ? this.o2 : 0.0f), this.W != null ? this.W.getVisibilityFactor() * pm.M(3.0f) : 0.0f, f);
    }

    public final void v3() {
        Bundle m = sr2.m("addToGroup", true);
        m.putLong("chatId", this.I2.id);
        qe5 qe5Var = new qe5(m);
        nlb nlbVar = this.y2;
        qe5Var.M = nlbVar;
        if (nlbVar != null && nlbVar.participants != null) {
            xj6 xj6Var = new xj6();
            for (int i = 0; i < this.y2.participants.participants.size(); i++) {
                xj6Var.k(this.y2.participants.participants.get(i).user_id, null);
            }
            qe5Var.N = xj6Var;
        }
        qe5Var.y = new br8(this, (byte) 9);
        presentFragment(qe5Var);
    }

    public final void v4() {
        w8d b2;
        if (!this.v1 || this.a1 == null || this.Z0 == null || (b2 = getMessagesController().b2(Long.valueOf(this.h1))) == null) {
            return;
        }
        boolean z = hif.p(b2) != null;
        this.a1.setIcon(z ? R.drawable.menu_username_change : R.drawable.menu_username_set);
        this.a1.setText(md6.M0(z ? 2131746151 : 2131746150, null));
        this.Z0.setVisibility(hif.p(b2) == null ? 8 : 0);
    }

    @Override // xj3
    public final boolean w(dk3 dk3Var) {
        return false;
    }

    public final k33 w2() {
        k33 k33Var = this.N;
        if (k33Var != null) {
            return k33Var;
        }
        Drawable mutate = getParentActivity().getDrawable(R.drawable.msg_premium_liststar).mutate();
        this.H = mutate;
        mutate.setColorFilter(eve.u0(eve.ii, this.D0), PorterDuff.Mode.MULTIPLY);
        k33 k33Var2 = new k33(this.H, getParentActivity().getDrawable(R.drawable.msg_premium_prolfilestar).mutate());
        this.N = k33Var2;
        return k33Var2;
    }

    public final void w3() {
        if (getParentActivity() == null) {
            return;
        }
        new lc(getParentActivity(), this.currentAccount, new dr8(this, (byte) 0), this.D0).show();
    }

    public final void w4(boolean z, boolean z2) {
        if (this.d == null) {
            if (z) {
                z4(false);
            }
            C4();
            return;
        }
        if (!z2 && this.a.isInLayout()) {
            cs8 cs8Var = this.a;
            if (cs8Var.K) {
                cs8Var.post(new hu7((Object) this, z, (byte) 4));
                return;
            }
            return;
        }
        dt8 dt8Var = new dt8(this);
        dt8Var.a = this.R2;
        dt8Var.e(dt8Var.b);
        ArrayList arrayList = dt8Var.d;
        arrayList.clear();
        ArrayList arrayList2 = dt8Var.e;
        arrayList2.clear();
        arrayList.addAll(this.c5);
        arrayList2.addAll(this.d5);
        dt8Var.f = this.F4;
        dt8Var.g = this.G4;
        if (z) {
            z4(false);
        }
        G3();
        C4();
        dt8Var.e(dt8Var.c);
        try {
            vp7.a(dt8Var, true).c(this.d);
        } catch (Exception e) {
            xc4.g(e, true);
            this.d.f();
        }
        int i = this.F6;
        if (i >= 0) {
            this.c.g1(i, this.G6 - this.a.getPaddingTop());
        }
        pm.a4(this.a);
    }

    @Override // cl6
    public final void x() {
        this.a.E0(0);
    }

    public final float x2() {
        x72 r;
        nka titleTextView;
        yy1 yy1Var = this.v5;
        if (yy1Var == null || yy1Var.r() == null || this.f == null || this.r == null || (titleTextView = (r = this.v5.r()).getTitleTextView()) == null || !(r.getSubtitleTextView() instanceof nka)) {
            return 0.0f;
        }
        nka nkaVar = (nka) r.getSubtitleTextView();
        View A2 = A2();
        RectF rectF = this.z6;
        if (!vrf.c(titleTextView, A2, rectF)) {
            return 0.0f;
        }
        float textOffsetY = rectF.top + titleTextView.getTextOffsetY();
        if (vrf.c(nkaVar, A2, rectF)) {
            return ((rectF.top + nkaVar.getTextOffsetY()) - textOffsetY) - ((D2(this.r) + this.r.getY()) - (D2(this.f) + this.f.getY()));
        }
        return 0.0f;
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
    public final void x3(boolean z) {
        jlb O0;
        cob cobVar;
        TLRPC.FileLocation fileLocation;
        hbd z2;
        nlb nlbVar;
        TLRPC.FileLocation fileLocation2;
        hbd z3;
        x8d x8dVar;
        TLRPC.Photo photo;
        if (this.a.getScrollState() != 1 || z) {
            ja5 ja5Var = this.r0;
            int realPosition = ja5Var != null ? ja5Var.getRealPosition() : 0;
            ja5 ja5Var2 = this.r0;
            vo5 vo5Var = null;
            vo5 G = ja5Var2 != null ? ja5Var2.G(realPosition) : null;
            ja5 ja5Var3 = this.r0;
            TLRPC.Photo F = ja5Var3 != null ? ja5Var3.F(realPosition) : null;
            long j = this.h1;
            ss8 ss8Var = this.z5;
            if (j == 0) {
                if (this.i1 == 0 || (cobVar = (O0 = getMessagesController().O0(Long.valueOf(this.i1))).photo) == null || cobVar.photo_big == null) {
                    return;
                }
                PhotoViewer.s0().U1(null, this, null);
                cob cobVar2 = O0.photo;
                int i = cobVar2.dc_id;
                if (i != 0) {
                    cobVar2.photo_big.dc_id = i;
                }
                if (G == null || (fileLocation = G.f) == null) {
                    fileLocation = cobVar2.photo_big;
                }
                TLRPC.FileLocation fileLocation3 = fileLocation;
                if (F == null && (nlbVar = this.y2) != null) {
                    TLRPC.Photo photo2 = nlbVar.chat_photo;
                    if (photo2 instanceof TLRPC.TL_photo) {
                        F = photo2;
                    }
                }
                if (F != null && !F.video_sizes.isEmpty() && (z2 = sc4.z(1000, F.video_sizes)) != null) {
                    vo5Var = vo5.i(z2, F);
                }
                PhotoViewer.s0().n1(null, fileLocation3, G, vo5Var, null, null, null, 0, ss8Var, null, 0L, 0L, 0L, true, null, null);
                return;
            }
            w8d b2 = getMessagesController().b2(Long.valueOf(this.h1));
            u9d u9dVar = b2.photo;
            if (u9dVar == null || u9dVar.photo_big == null) {
                return;
            }
            PhotoViewer.s0().U1(null, this, null);
            u9d u9dVar2 = b2.photo;
            int i2 = u9dVar2.dc_id;
            if (i2 != 0) {
                u9dVar2.photo_big.dc_id = i2;
            }
            if (G == null || (fileLocation2 = G.f) == null) {
                fileLocation2 = u9dVar2.photo_big;
            }
            TLRPC.FileLocation fileLocation4 = fileLocation2;
            if (F == null && (x8dVar = this.z2) != null) {
                if (u9dVar2.personal) {
                    photo = x8dVar.personal_photo;
                }
                photo = x8dVar.profile_photo;
                boolean z4 = photo instanceof TLRPC.TL_photo;
                if (!z4 || photo.id != u9dVar2.photo_id) {
                    TLRPC.Photo photo3 = x8dVar.fallback_photo;
                    if ((photo3 instanceof TLRPC.TL_photo) && photo3.id == u9dVar2.photo_id) {
                        F = photo3;
                    }
                }
                F = photo;
            }
            if (F != null && !F.video_sizes.isEmpty() && (z3 = sc4.z(1000, F.video_sizes)) != null) {
                vo5Var = vo5.i(z3, F);
            }
            PhotoViewer.s0().n1(null, fileLocation4, G, vo5Var, null, null, null, 0, ss8Var, null, 0L, 0L, 0L, true, null, null);
        }
    }

    public final void x4() {
        if (this.f0 == null || this.r == null) {
            return;
        }
        int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? pm.m : 0);
        boolean z = this.J1;
        if (z && this.M1 == 2 && this.b0 != null) {
            this.f0.setAlpha(this.W1);
            this.f0.f(pm.M(74.0f) + this.a.getMeasuredWidth(), k2() - pm.M(74.0f));
            return;
        }
        if (z) {
            this.f0.setAlpha(this.W1);
        }
        float f = currentActionBarHeight;
        float M = this.T1 + f + pm.M(74.0f);
        float min = Math.min(k2(), M - f);
        this.f0.f(M - min, min - pm.M(74.0f));
    }

    public final float y2(int i) {
        View subtitleTextView;
        nka nkaVar;
        yy1 yy1Var = this.v5;
        if (yy1Var == null || (yy1Var instanceof ku1) || yy1Var.r() == null) {
            return 1.0f;
        }
        x72 r = this.v5.r();
        if (i == 0) {
            subtitleTextView = r.getTitleTextView();
            nkaVar = this.f;
        } else {
            subtitleTextView = r.getSubtitleTextView();
            nkaVar = this.r;
        }
        float textSize = nkaVar.getPaint().getTextSize();
        if (!(subtitleTextView instanceof nka) || textSize <= 0.0f) {
            return 1.0f;
        }
        return ((nka) subtitleTextView).getPaint().getTextSize() / textSize;
    }

    public final void y3() {
        w8d b2;
        if (this.h1 == 0 || i2() || (b2 = getMessagesController().b2(Long.valueOf(this.h1))) == null || (b2 instanceof jad)) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", this.h1);
        if (getMessagesController().C(bundle, this, null, null)) {
            boolean z = this.arguments.getBoolean("removeFragmentOnChatOpen", true);
            if (!pm.S1() && z) {
                jq7 notificationCenter = getNotificationCenter();
                int i = jq7.s;
                notificationCenter.n(this, i);
                getNotificationCenter().k(i, new Object[0]);
            }
            int i2 = getArguments().getInt("nearby_distance", -1);
            if (i2 >= 0) {
                bundle.putInt("nearby_distance", i2);
            }
            ku1 ku1Var = new ku1(bundle);
            ut6 mediaDataController = getMediaDataController();
            dsb dsbVar = mediaDataController.C0;
            mediaDataController.q1();
            ku1Var.ka = dsbVar;
            ku1Var.la = false;
            presentFragment(ku1Var, z);
            if (!pm.S1() || this.M0) {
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
    public final void y4(boolean z) {
        int i;
        qt8 qt8Var;
        if (z && (i = this.R3) >= 0 && (qt8Var = this.d) != null) {
            qt8Var.g(i);
        }
        ar8 ar8Var = this.d0;
        if (ar8Var == null || this.v1) {
            return;
        }
        SharedPreferences sharedPreferences = rd7.w1(this.currentAccount).c4;
        long j = this.l1;
        if (j == 0) {
            j = this.h1;
            if (j == 0) {
                j = -this.i1;
            }
        }
        long j2 = j;
        boolean z2 = false;
        String r = is7.r(j2, this.j1, false);
        boolean contains = sharedPreferences.contains("notify2_" + r);
        int j3 = tm6.j("notify2_", r, sharedPreferences, 0);
        int j4 = tm6.j("notifyuntil_", r, sharedPreferences, 0);
        if (j3 != 3 || j4 == Integer.MAX_VALUE) {
            if (j3 == 0) {
                if (!contains) {
                    z2 = getNotificationsController().A(j2, null, false, false);
                }
                z2 = true;
            }
        }
        ar8Var.setNotifications(z2);
    }

    public final float z2(float f, int i, View view) {
        float left;
        int paddingLeft;
        yy1 yy1Var = this.v5;
        if (yy1Var != null && ((!(yy1Var instanceof ku1) || i != 2) && this.fragmentView != null && (view.getParent() instanceof View))) {
            x72 r = this.v5.r();
            org.telegram.ui.ActionBar.a actionBar = ((org.telegram.ui.ActionBar.e) this.v5).getActionBar();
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
                View A2 = A2();
                RectF rectF = this.z6;
                if (vrf.c(view2, A2, rectF)) {
                    float f2 = rectF.left;
                    if (vrf.c((View) view.getParent(), this.fragmentView, rectF)) {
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

    public final void z3() {
        nlb nlbVar = this.y2;
        if (nlbVar == null || nlbVar.linked_chat_id == 0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", this.y2.linked_chat_id);
        if (getMessagesController().C(bundle, this, null, null)) {
            presentFragment(new ku1(bundle));
        }
    }

    public final void z4(boolean z) {
        byte b;
        int i;
        x9d x9dVar;
        boolean z2;
        int i2 = 0;
        this.F2 = 0;
        int currentTime = getConnectionsManager().getCurrentTime();
        this.G2.clear();
        nlb nlbVar = this.y2;
        if (!(nlbVar instanceof rmb) && (!((z2 = nlbVar instanceof olb)) || nlbVar.participants_count > 200 || nlbVar.participants == null)) {
            if (!z2 || nlbVar.participants_count <= 200) {
                return;
            }
            this.F2 = nlbVar.online_count;
            return;
        }
        ArrayList arrayList = new ArrayList();
        while (true) {
            b = 1;
            if (i2 < this.y2.participants.participants.size()) {
                w8d b2 = getMessagesController().b2(Long.valueOf(this.y2.participants.participants.get(i2).user_id));
                if (b2 != null && (x9dVar = b2.status) != null && ((x9dVar.expires > currentTime || b2.id == getUserConfig().e()) && b2.status.expires > 10000)) {
                    this.F2++;
                }
                this.G2.add(Integer.valueOf(i2));
                if (b2 != null) {
                    if (b2.bot) {
                        i = -110;
                    } else if (b2.self) {
                        i = 50000 + currentTime;
                    } else {
                        x9d x9dVar2 = b2.status;
                        if (x9dVar2 != null) {
                            i = x9dVar2.expires;
                        }
                    }
                    i2 = tm6.i(i, i2, 1, arrayList);
                }
                i = TLObject.FLAG_31;
                i2 = tm6.i(i, i2, 1, arrayList);
            } else {
                try {
                    break;
                } catch (Exception e) {
                    xc4.g(e, true);
                }
            }
        }
        Collections.sort(this.G2, Comparator$-EL.reversed(Comparator$-CC.comparingInt(new do1(arrayList, b))));
        if (z && this.d != null && this.F4 > 0) {
            pm.a4(this.a);
        }
        if (this.R == null || this.V4 == -1) {
            return;
        }
        if ((this.G2.size() > 5 || this.e5 == 2) && this.e5 != 1) {
            this.R.o1(this.G2, this.y2);
        }
    }

    @Override // cl6
    public final void J() {
    }

    @Override // ip5
    public final void b0() {
    }

    public ProfileActivity(Bundle bundle) {
        this(bundle, null);
    }
}

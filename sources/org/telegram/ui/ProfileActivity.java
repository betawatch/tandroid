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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class ProfileActivity extends org.telegram.ui.ActionBar.e implements ss7, dl3, ola, gr5, qka, gn6 {
    public static final RectF o7 = new RectF();
    public static final int p7 = pm.M(16.0f);
    public View A0;
    public boolean A1;
    public ux8 A2;
    public int A3;
    public int A4;
    public boolean A5;
    public float A6;
    public final lc5 B0;
    public int B1;
    public boolean B2;
    public int B3;
    public int B4;
    public hw8 B5;
    public wf7 B6;
    public final Paint C0;
    public boolean C1;
    public lx8 C2;
    public int C3;
    public int C4;
    public float C5;
    public final SparseIntArray C6;
    public wue D0;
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
    public tq5 F0;
    public bm6 F1;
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
    public TLRPC.EncryptedChat H2;
    public int H3;
    public int H4;
    public FrameLayout H5;
    public boolean H6;
    public Long I;
    public int I0;
    public float I1;
    public iqb I2;
    public int I3;
    public int I4;
    public FrameLayout[] I5;
    public boolean I6;
    public cn J;
    public boolean J0;
    public boolean J1;
    public qlb J2;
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
    public d79 K6;
    public Drawable L;
    public boolean L0;
    public boolean L1;
    public led L2;
    public int L3;
    public int L4;
    public k61[] L5;
    public final int[] L6;
    public n43 M;
    public boolean M0;
    public byte M1;
    public TLRPC.FileLocation M2;
    public int M3;
    public int M4;
    public q71 M5;
    public float M6;
    public n43 N;
    public final boolean[] N0;
    public boolean N1;
    public TLRPC.FileLocation N2;
    public int N3;
    public int N4;
    public FrameLayout N5;
    public CharSequence N6;
    public by9 O;
    public boolean O0;
    public boolean O1;
    public tq5 O2;
    public int O3;
    public int O4;
    public k61 O5;
    public CharSequence O6;
    public UndoView P;
    public boolean P0;
    public boolean P1;
    public final Rect P2;
    public int P3;
    public int P4;
    public final boolean P5;
    public boolean P6;
    public xw8 Q;
    public boolean Q0;
    public boolean Q1;
    public rre Q2;
    public int Q3;
    public int Q4;
    public final je8 Q5;
    public float Q6;
    public dv8 R;
    public boolean R0;
    public boolean R1;
    public int R2;
    public int R3;
    public int R4;
    public float R5;
    public float R6;
    public r5b S;
    public ImageView S0;
    public boolean S1;
    public int S2;
    public int S3;
    public int S4;
    public View S5;
    public float S6;
    public boolean T;
    public woa T0;
    public float T1;
    public int T2;
    public int T3;
    public boolean T4;
    public int T5;
    public float T6;
    public nla U;
    public woa U0;
    public float U1;
    public int U2;
    public int U3;
    public boolean U4;
    public int U5;
    public hx8 U6;
    public boolean V;
    public woa V0;
    public float V1;
    public int V2;
    public int V3;
    public int V4;
    public int V5;
    public ox8 V6;
    public lya W;
    public woa W0;
    public float W1;
    public int W2;
    public int W3;
    public int W4;
    public int W5;
    public wj5 W6;
    public ti8 X;
    public woa X0;
    public int X1;
    public int X2;
    public int X3;
    public int X4;
    public hn0 X5;
    public int X6;
    public a79 Y;
    public c8 Y0;
    public float Y1;
    public int Y2;
    public int Y3;
    public int Y4;
    public final ej4 Y5;
    public Boolean Y6;
    public a79 Z;
    public c8 Z0;
    public ValueAnimator Z1;
    public int Z2;
    public int Z3;
    public boolean Z4;
    public yi8[] Z5;
    public twb Z6;
    public fv8 a;
    public wj5 a0;
    public c8 a1;
    public boolean a2;
    public int a3;
    public int a4;
    public boolean a5;
    public rx8 a6;
    public int a7;
    public rb9 b;
    public ju5 b0;
    public ImageView b1;
    public k44 b2;
    public int b3;
    public int b4;
    public int b5;
    public float b6;
    public boolean b7;
    private int botPermissionBiometry;
    private int botPermissionEmojiStatus;
    private int botPermissionLocation;
    public iv8 c;
    public o2a c0;
    public c8 c1;
    public final HashMap c2;
    public int c3;
    public int c4;
    public final ArrayList c5;
    public int c6;
    public int c7;
    public ww8 d;
    public du8 d0;
    public x80 d1;
    public float d2;
    public int d3;
    public int d4;
    public final ArrayList d5;
    public float d6;
    public int d7;
    public gx8 e;
    public bg7 e0;
    public float e1;
    public float e2;
    public int e3;
    public int e4;
    public byte e5;
    public final zn0 e6;
    public int e7;
    public ts1 f;
    public yz8 f0;
    public int f1;
    public float f2;
    public int f3;
    public int f4;
    public boolean f5;
    public vv8 f6;
    public final f45 f7;
    public kx8 g0;
    public jx8 g1;
    public float g2;
    public int g3;
    public int g4;
    public boolean g5;
    public AnimatorSet g6;
    public final en0 g7;
    public String h;
    public no h0;
    public long h1;
    public float h2;
    public int h3;
    public int h4;
    public pc5 h5;
    public AnimatorSet h6;
    public wh0 h7;
    public ov8 i0;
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
    public rf5 k0;
    public boolean k1;
    public float k2;
    public int k3;
    public int k4;
    public kpa k5;
    public final sv8 k6;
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
    public fn2 m7;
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
    public vze p0;
    public long p1;
    public float p2;
    public int p3;
    public int p4;
    public boolean p5;
    public boolean p6;
    public wx8 q0;
    public boolean q1;
    public final float[] q2;
    public int q3;
    public int q4;
    public boolean q5;
    public final rv8 q6;
    public pv8 r;
    public fc5 r0;
    public boolean r1;
    public boolean r2;
    public int r3;
    public int r4;
    public String r5;
    public float[] r6;
    public d79 s;
    public yw8 s0;
    public boolean s1;
    public boolean s2;
    public int s3;
    public int s4;
    public String s5;
    public float s6;
    public nd0 t0;
    public boolean t1;
    public boolean t2;
    public int t3;
    public int t4;
    public String t5;
    public float t6;
    public hr5 u0;
    public boolean u1;
    public final Paint u2;
    public int u3;
    public int u4;
    public jl3 u5;
    public final float[] u6;
    public int v0;
    public boolean v1;
    public boolean v2;
    public int v3;
    public int v4;
    public lz1 v5;
    public final float[] v6;
    public AnimatorSet w;
    public vze w0;
    public boolean w1;
    public gs0 w2;
    public int w3;
    public int w4;
    public final HashSet w5;
    public boolean w6;
    public Drawable x;
    public mz8 x0;
    public int x1;
    public iq0 x2;
    public int x3;
    public int x4;
    public cm x5;
    public qw8 x6;
    public Drawable y;
    public qv8 y0;
    public boolean y1;
    public lqb y2;
    public int y3;
    public int y4;
    public final sv8 y5;
    public float y6;
    public iz8 z0;
    public boolean z1;
    public t8d z2;
    public int z3;
    public int z4;
    public final yv8 z5;
    public final RectF z6;

    public ProfileActivity(Bundle bundle, nla nlaVar) {
        super(bundle);
        this.h = null;
        this.n = null;
        this.A0 = null;
        this.B0 = new lc5(this, (byte) 1);
        this.C0 = new Paint(1);
        this.N0 = new boolean[1];
        this.e1 = 1.0f;
        this.F1 = new bm6();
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
        this.y5 = new sv8(this, (byte) 0);
        this.z5 = new yv8(this);
        this.P5 = oia.o() >= 2;
        this.Q5 = new je8(this, (byte) 4);
        this.Y5 = new ej4(this, (byte) 27);
        this.d6 = 1.0f;
        this.e6 = new zn0(0, new eu8(this, (byte) 7), t43.h, 380L, true);
        this.k6 = new sv8(this, (byte) 1);
        this.q6 = new rv8(this, b);
        this.r6 = null;
        this.u6 = new float[2];
        this.v6 = new float[2];
        this.z6 = new RectF();
        this.C6 = new SparseIntArray();
        this.E6 = null;
        this.F6 = -1;
        this.L6 = new int[3];
        this.M6 = -1.0f;
        f45 f45Var = new f45();
        this.f7 = f45Var;
        en0 en0Var = new en0(f45Var, f45Var, f45Var);
        this.g7 = en0Var;
        this.i7 = new Paint();
        this.n7 = new int[7];
        this.U = nlaVar;
        en0Var.g = new ed9(0, false);
    }

    public static float D2(kpa kpaVar) {
        return (kpaVar.getScaleY() * (kpaVar.getTextOffsetY() - kpaVar.getPivotY())) + kpaVar.getPivotY();
    }

    public static void J3(Activity activity, boolean z) {
        if (activity == null) {
            return;
        }
        bf bfVar = new bf(3, null, activity);
        bfVar.m0 = false;
        bfVar.show();
        Utilities.e.b(new pv6((Object) bfVar, z, (Object) activity, (byte) 17));
    }

    public static boolean L2(o82 o82Var) {
        return (o82Var.getSubtitleTextView() instanceof kpa) && O2((kpa) o82Var.getSubtitleTextView());
    }

    public static void M3(FrameLayout frameLayout, float f) {
        frameLayout.animate().cancel();
        frameLayout.setTranslationY(p7 * f);
        frameLayout.setAlpha(1.0f - f);
        frameLayout.setVisibility(f < 1.0f ? 0 : 4);
    }

    public static boolean O2(kpa kpaVar) {
        CharSequence text = kpaVar.getText();
        return text != null && kpaVar.getMeasuredWidth() > 0 && kpaVar.getPaint().measureText(text.toString()) > ((float) ((kpaVar.getMaxTextWidth() - kpaVar.getPaddingLeft()) - kpaVar.getPaddingRight()));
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
        if (xrf.c(view, viewGroup, rectF2) && RectF.intersects(rectF2, rectF)) {
            pm0.b(new xc0(view, (byte) 8), canvas, rectF, view, viewGroup, (int) (view.getAlpha() * 255.0f));
        }
    }

    public static void S3(woa woaVar, boolean z, boolean z2) {
        if (qp8.B(woaVar)) {
            woaVar.Z(z, z2);
        } else if (woaVar != null) {
            woaVar.setVisibility(z ? 0 : 8);
        }
    }

    public static SpannableStringBuilder c2(String str, int i, wue wueVar) {
        int u0 = ave.u0(i, wueVar);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        cw8 cw8Var = new cw8(9);
        cw8Var.w = str;
        if (cw8Var.c != null) {
            cw8Var.c = null;
            cw8Var.a();
        }
        cw8Var.f = u0;
        cw8Var.n = false;
        spannableStringBuilder.setSpan(cw8Var, 0, spannableStringBuilder.length(), 0);
        wh4[] wh4VarArr = (wh4[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), wh4.class);
        if (wh4VarArr != null) {
            for (wh4 wh4Var : wh4VarArr) {
                wh4Var.getClass();
                wh4Var.f = ave.u0(i, wueVar);
                wh4Var.r = i;
                wh4Var.s = wueVar;
                wh4Var.n = true;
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

    @Override // gr5
    public final boolean A() {
        return false;
    }

    public final View A2() {
        jl3 jl3Var = this.u5;
        return (jl3Var == null || jl3Var.getFragmentView() == null) ? this.v5.H() : this.u5.getFragmentView();
    }

    public final void A3(boolean z) {
        onb onbVar;
        t8d t8dVar = this.z2;
        if (t8dVar == null || (onbVar = t8dVar.business_location) == null) {
            return;
        }
        byte b = 0;
        if (onbVar.geo_point == null || z) {
            boolean z2 = n21.a;
            org.telegram.messenger.a.q();
            try {
                getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?q=" + this.z2.business_location.address, new Object[0]))));
                return;
            } catch (Exception e) {
                qe4.g(e, true);
                return;
            }
        }
        bw8 bw8Var = new bw8(3, b);
        bw8Var.setResourceProvider(this.D0);
        thc thcVar = new thc();
        thcVar.local_id = -1;
        thcVar.peer_id = getMessagesController().C1(a());
        xfc xfcVar = new xfc();
        onb onbVar2 = this.z2.business_location;
        xfcVar.geo = onbVar2.geo_point;
        xfcVar.address = onbVar2.address;
        thcVar.media = xfcVar;
        bw8Var.Y0 = false;
        bw8Var.O0(new z77(zhf.w0, thcVar, false, false));
        presentFragment(bw8Var);
    }

    public final void A4() {
        CharSequence charSequence;
        pv8 pv8Var = this.r;
        if (pv8Var != null) {
            if ((!this.j6 || (charSequence = this.o6) == null) && (!this.P6 || (charSequence = this.O6) == null)) {
                charSequence = this.N6;
            }
            if (!pv8Var.o(charSequence, !this.J1) || this.fragmentView == null) {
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

    public final void B3(int i, s8d s8dVar, ksb ksbVar, jqb jqbVar, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z) {
        boolean[] zArr = new boolean[1];
        wv8 wv8Var = new wv8(this, s8dVar.id, this.i1, jqbVar, this.I2.default_banned_rights, tL_chatBannedRights, str, i, zArr, s8dVar);
        wv8Var.b1 = new xv8(this, i, ksbVar, z, zArr);
        presentFragment(wv8Var);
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
        rsb rsbVar;
        boolean z3;
        CharSequence charSequence;
        boolean l;
        boolean z4;
        long f;
        long j;
        tq5 m;
        tq5 m2;
        tq5 C;
        View m3;
        iqb iqbVar;
        tq5 tq5Var;
        int i;
        dbd dbdVar;
        qkf qkfVar;
        s8d s8dVar;
        tq5 tq5Var2;
        tq5 tq5Var3;
        s8d s8dVar2;
        t9d t9dVar;
        boolean z5;
        poa poaVar;
        hx8 hx8Var;
        Drawable drawable;
        boolean z6;
        boolean J2;
        boolean z7;
        boolean z8;
        lz1 lz1Var;
        String str2;
        dyc dycVar;
        dyc dycVar2;
        tq5 tq5Var4;
        jl3 jl3Var;
        ek3 ek3Var;
        if (this.b0 == null || this.f == null || getParentActivity() == null) {
            return;
        }
        fo5 fo5Var = this.parentLayout;
        if (fo5Var == null || fo5Var.getFragmentStack().size() < 2) {
            obj = null;
        } else {
            Object obj2 = (org.telegram.ui.ActionBar.e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2);
            obj = obj2 instanceof lz1 ? obj2 : null;
            if (obj2 instanceof hn6) {
                obj2 = ((hn6) obj2).Q;
            }
            if ((obj2 instanceof jl3) && (ek3Var = (jl3Var = (jl3) obj2).K3) != null) {
                lk3 lk3Var = ek3Var.a;
                if (qp8.B(lk3Var)) {
                    this.u5 = jl3Var;
                    obj = lk3Var;
                }
            }
        }
        if (obj instanceof wu1) {
            wu1 wu1Var = (wu1) obj;
            if (wu1Var.t1 != null && wu1Var.k4 == 8) {
                z2 = true;
                this.E5 = false;
                this.F5 = false;
                str = "";
                if (this.h1 == 0) {
                    s8d b2 = getMessagesController().b2(Long.valueOf(this.h1));
                    if (b2 == null) {
                        return;
                    }
                    q9d q9dVar = b2.photo;
                    boolean z9 = q9dVar != null && q9dVar.personal;
                    TLRPC.FileLocation fileLocation = q9dVar != null ? q9dVar.photo_big : null;
                    this.t0.p(b2);
                    boolean z10 = z9;
                    rwb rwbVar = getMessagesController().P2(b2.id) ? null : b2.emoji_status;
                    wf7 wf7Var = this.B6;
                    wf7 a = wf7.a(rwbVar);
                    this.B6 = a;
                    if (a == null) {
                        int n = iif.n(b2);
                        a01 a01Var = gg7.w1(this.currentAccount).L3;
                        a = a01Var == null ? null : a01Var.g(n);
                        this.B6 = a;
                    }
                    if (wf7Var != a) {
                        J4();
                    }
                    jx8 jx8Var = this.g1;
                    if (jx8Var != null) {
                        boolean z11 = rwbVar instanceof twb;
                        jx8Var.b(z11 ? ((twb) rwbVar).pattern_document_id : iif.m(b2), z11);
                    }
                    lya lyaVar = this.W;
                    if (lyaVar != null) {
                        lyaVar.b.a(this.B6);
                        lyaVar.invalidate();
                    }
                    P3(rwbVar instanceof twb ? rwbVar : null);
                    tq5 m4 = tq5.m(zhf.w0, 0, b2);
                    tq5 m5 = tq5.m(zhf.w0, 1, b2);
                    tq5 m6 = tq5.m(zhf.w0, 4, b2);
                    t8d t8dVar = this.z2;
                    if (t8dVar != null) {
                        q9d q9dVar2 = b2.photo;
                        dbdVar = le4.U((q9dVar2 == null || !q9dVar2.personal) ? t8dVar.profile_photo : t8dVar.personal_photo);
                        if (dbdVar != null) {
                            qkfVar = new qkf(dbdVar, b2.premium, 2);
                            tq5 C2 = this.r0.C(m5, m4);
                            if (this.M2 == null) {
                                this.r0.H(qkfVar, m4, m5, z);
                            }
                            if (this.N2 == null) {
                                if (dbdVar != null) {
                                    this.i0.setImageDrawable(qkfVar);
                                } else {
                                    if (m6 == null || b2.photo.personal) {
                                        s8dVar = b2;
                                        tq5Var3 = m5;
                                        ov8 ov8Var = this.i0;
                                        ov8Var.a.W(C2, "g", m4, "100_100", tq5Var3, "50_50", this.t0, 0L, null, s8dVar, 1);
                                        tq5Var2 = m4;
                                        ov8Var.f();
                                    } else {
                                        this.i0.getImageReceiver().B1 = true;
                                        ov8 ov8Var2 = this.i0;
                                        s8dVar = b2;
                                        tq5Var3 = m5;
                                        ov8Var2.a.W(m6, "avatar", m4, "50_50", tq5Var3, "50_50", this.t0, 0L, null, s8dVar, 1);
                                        ov8Var2.f();
                                        tq5Var2 = m4;
                                    }
                                    int i2 = this.S2;
                                    if (tq5Var3 == null ? i2 == -1 : i2 != -1) {
                                        w4(false, false);
                                        k3(true);
                                    }
                                    if (tq5Var2 != null || ((tq5Var4 = this.F0) != null && tq5Var2.s == tq5Var4.s)) {
                                        s8dVar2 = s8dVar;
                                    } else {
                                        this.F0 = tq5Var2;
                                        s8d s8dVar3 = s8dVar;
                                        getFileLoader().Y(tq5Var2, s8dVar3, null, 0, 1);
                                        s8dVar2 = s8dVar3;
                                    }
                                    CharSequence r = iif.r(s8dVar2);
                                    if (s8dVar2.id != getUserConfig().e()) {
                                        long j2 = s8dVar2.id;
                                        if (j2 == 489000) {
                                            str = rf6.M0(2131743029, null);
                                        } else if (j2 == 333000 || j2 == 777000 || j2 == 42777) {
                                            str = rf6.M0(2131745084, null);
                                        } else if (gg7.O2(s8dVar2)) {
                                            str = rf6.M0(2131743738, null);
                                        } else if (this.v2) {
                                            int i3 = s8dVar2.bot_active_users;
                                            str = i3 != 0 ? rf6.H(',', "BotUsers", i3) : iif.e(s8dVar2);
                                        } else {
                                            boolean[] zArr = this.N0;
                                            zArr[0] = false;
                                            str = rf6.d0(this.currentAccount, s8dVar2, zArr, z10 ? new boolean[1] : null);
                                            boolean z12 = (zArr[0] || getUserConfig().p() || (t9dVar = s8dVar2.status) == null || (!(t9dVar instanceof bad) && !(t9dVar instanceof v9d) && !(t9dVar instanceof x9d)) || !t9dVar.by_me) ? false : true;
                                            pv8 pv8Var = this.r;
                                            z5 = z12;
                                            if (pv8Var != null) {
                                                z5 = z12;
                                                if (!this.j6) {
                                                    int i4 = (zArr[0] && this.B6 == null) ? ave.ki : ave.v8;
                                                    pv8Var.setTag(Integer.valueOf(i4));
                                                    z5 = z12;
                                                    if (!this.t2) {
                                                        this.r.setTextColor(N1(ave.u0(i4, this.D0), Boolean.valueOf(zArr[0])));
                                                        z5 = z12;
                                                    }
                                                }
                                            }
                                            q9d q9dVar3 = s8dVar2.photo;
                                            this.F5 = q9dVar3 == null && q9dVar3.personal;
                                            r = wx3.m(r, this.f.getPaint().getFontMetricsInt(), false, null, 0);
                                            if (z2) {
                                                this.i0.setAnimateFromImageReceiver(((wu1) obj).t1.getAvatarImageView().getImageReceiver());
                                            }
                                            this.f.l(r, false);
                                            poaVar = this.simpleActionBar;
                                            if (poaVar != null) {
                                                poaVar.setTitle(r);
                                            }
                                            this.r.setDrawablePadding(pm.M(9.0f));
                                            this.r.setRightDrawableInside(true);
                                            pv8 pv8Var2 = this.r;
                                            if (z5) {
                                                hx8Var = null;
                                            } else {
                                                if (this.U6 == null) {
                                                    hx8 hx8Var2 = new hx8(rf6.M0(2131744308, null));
                                                    this.U6 = hx8Var2;
                                                    hx8Var2.setAlpha((int) (Math.min(1.0f, this.T1 / r2()) * 255.0f));
                                                    this.U6.a(en2.f(this.o2, ave.q1(0.5f, ave.a(0.18f, -0.1f, this.f1)), 603979775));
                                                }
                                                hx8Var = this.U6;
                                            }
                                            pv8Var2.i(hx8Var);
                                            this.r.setRightDrawableOnClick(!z5 ? new ju8(this, (byte) 6) : null);
                                            if (this.H2 == null) {
                                                drawable = this.x;
                                                if (drawable == null) {
                                                    drawable = ave.f4.getConstantState().newDrawable().mutate();
                                                    this.x = drawable;
                                                }
                                            } else {
                                                drawable = null;
                                            }
                                            this.f.setRightDrawableOutside(false);
                                            z6 = s8dVar2.scam;
                                            if (!z6 || s8dVar2.fake) {
                                                ts1 ts1Var = this.f;
                                                int i5 = !z6 ? 1 : 0;
                                                if (this.O == null) {
                                                    by9 by9Var = new by9(i5);
                                                    this.O = by9Var;
                                                    by9Var.b(ave.u0(ave.b8, this.D0));
                                                }
                                                ts1Var.j(this.O);
                                                this.n = rf6.M0(2131745391, null);
                                            } else {
                                                boolean z13 = s8dVar2.verified;
                                                ts1 ts1Var2 = this.f;
                                                if (z13) {
                                                    ts1Var2.j(G2());
                                                    this.n = rf6.M0(2131754734, null);
                                                } else {
                                                    ts1Var2.j(null);
                                                    this.n = null;
                                                }
                                            }
                                            if (!gg7.O2(s8dVar2) || nth.f(rwbVar) == 0) {
                                                getMessagesController().getClass();
                                                J2 = gg7.J2(s8dVar2);
                                                ts1 ts1Var3 = this.f;
                                                if (J2) {
                                                    ts1Var3.i(null);
                                                    this.h = null;
                                                    z7 = false;
                                                    z8 = false;
                                                } else {
                                                    ts1Var3.i(o2(null, true));
                                                    this.h = rf6.M0(2131754797, null);
                                                    z7 = true;
                                                    z8 = false;
                                                }
                                            } else {
                                                this.f.i(o2(rwbVar, true));
                                                this.h = rf6.M0(2131754797, null);
                                                z8 = true;
                                                z7 = false;
                                            }
                                            if (drawable == null || this.H2 != null || s8dVar2.bot_verification_icon == 0) {
                                                this.f.setLeftDrawableOutside(false);
                                            } else {
                                                this.f.setLeftDrawableOutside(true);
                                                drawable = m2(s8dVar2.bot_verification_icon);
                                            }
                                            this.f.setLeftDrawable(drawable);
                                            if (!z8 || z7) {
                                                this.f.setRightDrawableOutside(true);
                                            }
                                            if (s8dVar2.self) {
                                                getMessagesController().getClass();
                                                if (gg7.J2(s8dVar2)) {
                                                    this.f.setRightDrawableOnClick(new ju8(this, (byte) 7));
                                                }
                                            }
                                            if (!s8dVar2.self) {
                                                getMessagesController().getClass();
                                                if (gg7.J2(s8dVar2)) {
                                                    ts1 ts1Var4 = this.f;
                                                    s8d s8dVar4 = s8dVar2;
                                                    s8dVar2 = s8dVar4;
                                                    ts1Var4.setRightDrawableOnClick(new vh((Object) this, (Object) rwbVar, (Object) s8dVar4, (Object) ts1Var4, (byte) 15));
                                                }
                                            }
                                            if (this.h1 != zhf.h(this.currentAccount).n) {
                                                if (this.E5) {
                                                    t8d t8dVar2 = this.z2;
                                                    if (t8dVar2 == null || (dycVar = t8dVar2.stars_rating) == null || dycVar.stars >= 0) {
                                                        str2 = null;
                                                        str = rf6.M0(2131747358, null);
                                                    } else {
                                                        str2 = null;
                                                        str = rf6.M0(2131744591, null).toLowerCase(Locale.ROOT);
                                                    }
                                                } else {
                                                    str2 = null;
                                                }
                                                this.O6 = rf6.M0(2131750765, str2);
                                            } else {
                                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                                                spannableStringBuilder.append((CharSequence) " d ");
                                                q9d q9dVar4 = s8dVar2.photo;
                                                spannableStringBuilder.append((CharSequence) rf6.M0((q9dVar4 != null && q9dVar4.personal && q9dVar4.has_video) ? 2131751610 : 2131751611, null));
                                                spannableStringBuilder.setSpan(new nr3(), str.length() + 1, str.length() + 2, 0);
                                                this.O6 = spannableStringBuilder;
                                            }
                                            this.N6 = str;
                                            A4();
                                            lz1Var = this.v5;
                                            if (lz1Var != null) {
                                                lz1Var.s();
                                            }
                                            this.i0.getImageReceiver().t0(PhotoViewer.S0(fileLocation) && (getLastStoryViewer() == null || getLastStoryViewer().w0.a != this.i0), this.y0 != null);
                                        }
                                    } else if (iif.s(this.z2)) {
                                        this.E5 = true;
                                        TLRPC.PhotoSize y = le4.y(this.z2.fallback_photo.sizes, 1000, false, null, false);
                                        if (y != null) {
                                            this.G5.a0(tq5.j(y, this.z2.fallback_photo), "50_50", null, 0L, null, zhf.h(this.currentAccount).f(), 0);
                                        }
                                    } else {
                                        t8d t8dVar3 = this.z2;
                                        str = (t8dVar3 == null || (dycVar2 = t8dVar3.stars_rating) == null || dycVar2.stars >= 0) ? rf6.M0(2131747358, null) : rf6.M0(2131744591, null).toLowerCase(Locale.ROOT);
                                    }
                                    z5 = false;
                                    q9d q9dVar32 = s8dVar2.photo;
                                    this.F5 = q9dVar32 == null && q9dVar32.personal;
                                    r = wx3.m(r, this.f.getPaint().getFontMetricsInt(), false, null, 0);
                                    if (z2) {
                                    }
                                    this.f.l(r, false);
                                    poaVar = this.simpleActionBar;
                                    if (poaVar != null) {
                                    }
                                    this.r.setDrawablePadding(pm.M(9.0f));
                                    this.r.setRightDrawableInside(true);
                                    pv8 pv8Var22 = this.r;
                                    if (z5) {
                                    }
                                    pv8Var22.i(hx8Var);
                                    this.r.setRightDrawableOnClick(!z5 ? new ju8(this, (byte) 6) : null);
                                    if (this.H2 == null) {
                                    }
                                    this.f.setRightDrawableOutside(false);
                                    z6 = s8dVar2.scam;
                                    if (z6) {
                                    }
                                    ts1 ts1Var5 = this.f;
                                    int i52 = !z6 ? 1 : 0;
                                    if (this.O == null) {
                                    }
                                    ts1Var5.j(this.O);
                                    this.n = rf6.M0(2131745391, null);
                                    if (gg7.O2(s8dVar2)) {
                                    }
                                    getMessagesController().getClass();
                                    J2 = gg7.J2(s8dVar2);
                                    ts1 ts1Var32 = this.f;
                                    if (J2) {
                                    }
                                    if (drawable == null) {
                                    }
                                    this.f.setLeftDrawableOutside(false);
                                    this.f.setLeftDrawable(drawable);
                                    if (!z8) {
                                    }
                                    this.f.setRightDrawableOutside(true);
                                    if (s8dVar2.self) {
                                    }
                                    if (!s8dVar2.self) {
                                    }
                                    if (this.h1 != zhf.h(this.currentAccount).n) {
                                    }
                                    this.N6 = str;
                                    A4();
                                    lz1Var = this.v5;
                                    if (lz1Var != null) {
                                    }
                                    this.i0.getImageReceiver().t0(PhotoViewer.S0(fileLocation) && (getLastStoryViewer() == null || getLastStoryViewer().w0.a != this.i0), this.y0 != null);
                                }
                            }
                            s8dVar = b2;
                            tq5Var2 = m4;
                            tq5Var3 = m5;
                            int i22 = this.S2;
                            if (tq5Var3 == null) {
                                w4(false, false);
                                k3(true);
                                if (tq5Var2 != null) {
                                }
                                s8dVar2 = s8dVar;
                                CharSequence r2 = iif.r(s8dVar2);
                                if (s8dVar2.id != getUserConfig().e()) {
                                }
                                z5 = false;
                                q9d q9dVar322 = s8dVar2.photo;
                                this.F5 = q9dVar322 == null && q9dVar322.personal;
                                r2 = wx3.m(r2, this.f.getPaint().getFontMetricsInt(), false, null, 0);
                                if (z2) {
                                }
                                this.f.l(r2, false);
                                poaVar = this.simpleActionBar;
                                if (poaVar != null) {
                                }
                                this.r.setDrawablePadding(pm.M(9.0f));
                                this.r.setRightDrawableInside(true);
                                pv8 pv8Var222 = this.r;
                                if (z5) {
                                }
                                pv8Var222.i(hx8Var);
                                this.r.setRightDrawableOnClick(!z5 ? new ju8(this, (byte) 6) : null);
                                if (this.H2 == null) {
                                }
                                this.f.setRightDrawableOutside(false);
                                z6 = s8dVar2.scam;
                                if (z6) {
                                }
                                ts1 ts1Var52 = this.f;
                                int i522 = !z6 ? 1 : 0;
                                if (this.O == null) {
                                }
                                ts1Var52.j(this.O);
                                this.n = rf6.M0(2131745391, null);
                                if (gg7.O2(s8dVar2)) {
                                }
                                getMessagesController().getClass();
                                J2 = gg7.J2(s8dVar2);
                                ts1 ts1Var322 = this.f;
                                if (J2) {
                                }
                                if (drawable == null) {
                                }
                                this.f.setLeftDrawableOutside(false);
                                this.f.setLeftDrawable(drawable);
                                if (!z8) {
                                }
                                this.f.setRightDrawableOutside(true);
                                if (s8dVar2.self) {
                                }
                                if (!s8dVar2.self) {
                                }
                                if (this.h1 != zhf.h(this.currentAccount).n) {
                                }
                                this.N6 = str;
                                A4();
                                lz1Var = this.v5;
                                if (lz1Var != null) {
                                }
                                this.i0.getImageReceiver().t0(PhotoViewer.S0(fileLocation) && (getLastStoryViewer() == null || getLastStoryViewer().w0.a != this.i0), this.y0 != null);
                            } else {
                                w4(false, false);
                                k3(true);
                                if (tq5Var2 != null) {
                                }
                                s8dVar2 = s8dVar;
                                CharSequence r22 = iif.r(s8dVar2);
                                if (s8dVar2.id != getUserConfig().e()) {
                                }
                                z5 = false;
                                q9d q9dVar3222 = s8dVar2.photo;
                                this.F5 = q9dVar3222 == null && q9dVar3222.personal;
                                r22 = wx3.m(r22, this.f.getPaint().getFontMetricsInt(), false, null, 0);
                                if (z2) {
                                }
                                this.f.l(r22, false);
                                poaVar = this.simpleActionBar;
                                if (poaVar != null) {
                                }
                                this.r.setDrawablePadding(pm.M(9.0f));
                                this.r.setRightDrawableInside(true);
                                pv8 pv8Var2222 = this.r;
                                if (z5) {
                                }
                                pv8Var2222.i(hx8Var);
                                this.r.setRightDrawableOnClick(!z5 ? new ju8(this, (byte) 6) : null);
                                if (this.H2 == null) {
                                }
                                this.f.setRightDrawableOutside(false);
                                z6 = s8dVar2.scam;
                                if (z6) {
                                }
                                ts1 ts1Var522 = this.f;
                                int i5222 = !z6 ? 1 : 0;
                                if (this.O == null) {
                                }
                                ts1Var522.j(this.O);
                                this.n = rf6.M0(2131745391, null);
                                if (gg7.O2(s8dVar2)) {
                                }
                                getMessagesController().getClass();
                                J2 = gg7.J2(s8dVar2);
                                ts1 ts1Var3222 = this.f;
                                if (J2) {
                                }
                                if (drawable == null) {
                                }
                                this.f.setLeftDrawableOutside(false);
                                this.f.setLeftDrawable(drawable);
                                if (!z8) {
                                }
                                this.f.setRightDrawableOutside(true);
                                if (s8dVar2.self) {
                                }
                                if (!s8dVar2.self) {
                                }
                                if (this.h1 != zhf.h(this.currentAccount).n) {
                                }
                                this.N6 = str;
                                A4();
                                lz1Var = this.v5;
                                if (lz1Var != null) {
                                }
                                this.i0.getImageReceiver().t0(PhotoViewer.S0(fileLocation) && (getLastStoryViewer() == null || getLastStoryViewer().w0.a != this.i0), this.y0 != null);
                            }
                        }
                    } else {
                        dbdVar = null;
                    }
                    qkfVar = null;
                    tq5 C22 = this.r0.C(m5, m4);
                    if (this.M2 == null) {
                    }
                    if (this.N2 == null) {
                    }
                    s8dVar = b2;
                    tq5Var2 = m4;
                    tq5Var3 = m5;
                    int i222 = this.S2;
                    if (tq5Var3 == null) {
                    }
                } else if (this.i1 != 0) {
                    iqb O0 = getMessagesController().O0(Long.valueOf(this.i1));
                    if (O0 != null) {
                        this.I2 = O0;
                    } else {
                        O0 = this.I2;
                    }
                    k44 k44Var = this.b2;
                    if (k44Var != null) {
                        k44Var.j();
                    }
                    wf7 wf7Var2 = this.B6;
                    wf7 a2 = wf7.a(O0.emoji_status);
                    this.B6 = a2;
                    if (a2 == null) {
                        int I = gd2.I(O0);
                        a01 a01Var2 = gg7.w1(this.currentAccount).L3;
                        a2 = a01Var2 == null ? null : a01Var2.g(I);
                        this.B6 = a2;
                    }
                    if (wf7Var2 != a2) {
                        J4();
                    }
                    jx8 jx8Var2 = this.g1;
                    if (jx8Var2 != null) {
                        jx8Var2.b(gd2.J(O0), O0.emoji_status instanceof twb);
                    }
                    rwb rwbVar2 = O0.emoji_status;
                    P3(rwbVar2 instanceof twb ? (twb) rwbVar2 : null);
                    fyb g = this.t1 ? getMessagesController().m4.g(this.i1, this.j1) : null;
                    if (gd2.T(O0)) {
                        if (!this.t1) {
                            lqb lqbVar = this.y2;
                            if (lqbVar != null) {
                                iqb iqbVar2 = this.I2;
                                if (!iqbVar2.megagroup) {
                                    if (lqbVar.participants_count != 0) {
                                        if (!gd2.N(iqbVar2)) {
                                        }
                                    }
                                }
                            }
                            G = this.I2.megagroup ? rf6.M0(2131748415, null).toLowerCase() : gd2.t0(O0) ? rf6.M0(2131752247, null).toLowerCase() : rf6.M0(2131752258, null).toLowerCase();
                        }
                        if (this.t1) {
                            int i6 = g != null ? g.totalMessagesCount - 1 : 0;
                            if (i6 > 0) {
                                rf6.G(i6, "messages", Integer.valueOf(i6));
                            } else {
                                rf6.a0("TopicProfileStatus", null, 2131743425, O0.title);
                            }
                            SpannableString spannableString = new SpannableString(">");
                            spannableString.setSpan(new fn2(R.drawable.arrow_newchat, 0), 0, 1, 33);
                            G = new SpannableStringBuilder(O0.title).append(' ').append((CharSequence) spannableString);
                            z3 = true;
                            if (z2) {
                                wu1 wu1Var2 = (wu1) obj;
                                boolean z14 = wu1Var2.t1.getSubtitleTextView() instanceof kpa;
                                fr1 fr1Var = wu1Var2.t1;
                                if (z14) {
                                    ((kpa) fr1Var.getSubtitleTextView()).getText();
                                } else if (fr1Var.getSubtitleTextView() instanceof xo) {
                                    ((xo) wu1Var2.t1.getSubtitleTextView()).getText();
                                }
                                this.i0.setAnimateFromImageReceiver(wu1Var2.t1.getAvatarImageView().getImageReceiver());
                            }
                            if (!this.t1) {
                                charSequence = g != null ? g.title : "";
                            } else if (gd2.p0(O0)) {
                                charSequence = rf6.M0(2131752143, null);
                            } else {
                                charSequence = O0.title;
                                if (charSequence == null) {
                                    charSequence = null;
                                }
                            }
                            if (charSequence == null) {
                                try {
                                    charSequence = wx3.m(charSequence, this.f.getPaint().getFontMetricsInt(), false, null, 0);
                                } catch (Exception unused) {
                                }
                                l = this.f.l(charSequence, false);
                                poa poaVar2 = this.simpleActionBar;
                                if (poaVar2 != null) {
                                    poaVar2.setTitle(charSequence);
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
                                ts1 ts1Var6 = this.f;
                                int i7 = !z4 ? 1 : 0;
                                if (this.O == null) {
                                    by9 by9Var2 = new by9(i7);
                                    this.O = by9Var2;
                                    by9Var2.b(ave.u0(ave.b8, this.D0));
                                }
                                ts1Var6.j(this.O);
                                this.h = rf6.M0(2131745391, null);
                            } else {
                                boolean z15 = O0.verified;
                                ts1 ts1Var7 = this.f;
                                if (z15) {
                                    ts1Var7.j(G2());
                                    this.h = rf6.M0(2131754734, null);
                                } else {
                                    ts1Var7.j(null);
                                    this.h = null;
                                }
                            }
                            f = nth.f(O0.emoji_status);
                            ts1 ts1Var8 = this.f;
                            if (f == 0) {
                                ts1Var8.i(o2(O0.emoji_status, false));
                                this.f.setRightDrawableOutside(true);
                                this.h = null;
                                if (gd2.w(1, O0)) {
                                    this.f.setRightDrawableOnClick(new ju8(this, (byte) 8));
                                    if (this.V) {
                                        this.V = true;
                                        getMediaDataController().b1();
                                    }
                                } else {
                                    rwb rwbVar3 = O0.emoji_status;
                                    if (rwbVar3 instanceof twb) {
                                        this.f.setRightDrawableOnClick(new tu8(this, ((twb) rwbVar3).slug, r9 ? (byte) 1 : (byte) 0));
                                    }
                                }
                            } else {
                                ts1Var8.i(null);
                            }
                            j = O0.bot_verification_icon;
                            ts1 ts1Var9 = this.f;
                            if (j == 0) {
                                ts1Var9.setLeftDrawableOutside(true);
                                this.f.setLeftDrawable(m2(O0.bot_verification_icon));
                            } else {
                                ts1Var9.setLeftDrawable((Drawable) null);
                            }
                            if (gd2.d0(this.currentAccount, this.l1)) {
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                spannableStringBuilder2.append((CharSequence) "* ");
                                spannableStringBuilder2.setSpan(new fn2(R.drawable.mini_ephemeral_hidden_16, 0), 0, 1, 33);
                                spannableStringBuilder2.append((CharSequence) rf6.M0(2131751849, null));
                                spannableStringBuilder2.append((CharSequence) " * ");
                                int length = spannableStringBuilder2.length();
                                spannableStringBuilder2.setSpan(new nr3(), length - 2, length - 1, 33);
                                spannableStringBuilder2.append(G);
                                G = spannableStringBuilder2;
                            }
                            this.N6 = G;
                            this.O6 = null;
                            A4();
                            if (this.t1) {
                                pv8 pv8Var3 = this.r;
                                if (z3) {
                                    pv8Var3.setOnClickListener(new ju8(this, (byte) 9));
                                } else {
                                    pv8Var3.setOnClickListener(null);
                                    this.r.setClickable(false);
                                }
                            }
                            if (l) {
                                k3(true);
                            }
                            wsb wsbVar = O0.photo;
                            TLRPC.FileLocation fileLocation2 = (wsbVar != null || this.t1) ? null : wsbVar.photo_big;
                            if (!this.t1) {
                                xq4.p(this.i0, g, true, true, this.D0);
                                m2 = null;
                                C = null;
                                m = null;
                            } else if (gd2.p0(this.I2)) {
                                iqb y1 = getMessagesController().y1(this.I2.id);
                                this.t0.o(y1);
                                m = tq5.m(this.currentAccount, 0, y1);
                                m2 = tq5.m(this.currentAccount, 1, y1);
                                C = this.r0.C(m2, m);
                            } else {
                                this.t0.o(O0);
                                m = tq5.m(this.currentAccount, 0, O0);
                                m2 = tq5.m(this.currentAccount, 1, O0);
                                fc5 fc5Var = this.r0;
                                C = fc5Var != null ? fc5Var.C(m2, m) : null;
                            }
                            boolean H = this.r0.H(null, m, m2, z);
                            if ((m != null || H) && this.t2 && (m3 = this.c.m(0)) != null) {
                                this.a.C0(0, m3.getTop() - r2(), t43.h);
                            }
                            String str3 = (C == null && C.p == 2) ? "g" : null;
                            if (this.N2 == null || this.t1) {
                                iqbVar = O0;
                            } else {
                                iqb iqbVar3 = O0;
                                this.i0.k(C, str3, m2, "50_50", this.t0, iqbVar3);
                                iqbVar = iqbVar3;
                            }
                            if (m != null && ((tq5Var = this.F0) == null || m.s != tq5Var.s)) {
                                this.F0 = m;
                                getFileLoader().Y(m, iqbVar, null, 0, 1);
                            }
                            this.i0.getImageReceiver().t0(PhotoViewer.S0(fileLocation2) && (getLastStoryViewer() == null || getLastStoryViewer().w0.a != this.i0), this.y0 != null);
                        } else if (!this.I2.megagroup) {
                            rf6.S(new int[1], this.y2.participants_count);
                            boolean z16 = this.I2.megagroup;
                            lqb lqbVar2 = this.y2;
                            if (z16) {
                                rf6.G(lqbVar2.participants_count, "Members", new Object[0]);
                                G = rf6.H(',', "Members", this.y2.participants_count);
                            } else {
                                rf6.G(lqbVar2.participants_count, "Subscribers", new Object[0]);
                                G = rf6.H(',', "Subscribers", this.y2.participants_count);
                            }
                        } else if (this.F2 <= 1 || (i = this.y2.participants_count) == 0) {
                            int i8 = this.y2.participants_count;
                            if (i8 == 0) {
                                G = O0.has_geo ? rf6.M0(2131748248, null).toLowerCase() : gd2.t0(O0) ? rf6.M0(2131748244, null).toLowerCase() : rf6.M0(2131748247, null).toLowerCase();
                            } else {
                                rf6.G(i8, "Members", new Object[0]);
                                G = rf6.H(',', "Members", this.y2.participants_count);
                            }
                        } else {
                            rf6.G(i, "Members", new Object[0]);
                            rf6.G(Math.min(this.F2, this.y2.participants_count), "OnlineCount", new Object[0]);
                            G = zo6.o(rf6.H(',', "Members", this.y2.participants_count), ", ", rf6.H(',', "OnlineCount", Math.min(this.F2, this.y2.participants_count)));
                        }
                    } else if (gd2.k0(O0)) {
                        G = rf6.M0(2131742138, null);
                    } else if (gd2.l0(O0)) {
                        G = rf6.M0(2131742144, null);
                    } else {
                        int i9 = O0.participants_count;
                        lqb lqbVar3 = this.y2;
                        if (lqbVar3 != null && (rsbVar = lqbVar3.participants) != null) {
                            i9 = rsbVar.participants.size();
                        }
                        G = (i9 == 0 || this.F2 <= 1) ? rf6.G(i9, "Members", new Object[0]) : zo6.o(rf6.G(i9, "Members", new Object[0]), ", ", rf6.G(this.F2, "OnlineCount", new Object[0]));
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
                    ts1 ts1Var62 = this.f;
                    int i72 = !z4 ? 1 : 0;
                    if (this.O == null) {
                    }
                    ts1Var62.j(this.O);
                    this.h = rf6.M0(2131745391, null);
                    f = nth.f(O0.emoji_status);
                    ts1 ts1Var82 = this.f;
                    if (f == 0) {
                    }
                    j = O0.bot_verification_icon;
                    ts1 ts1Var92 = this.f;
                    if (j == 0) {
                    }
                    if (gd2.d0(this.currentAccount, this.l1)) {
                    }
                    this.N6 = G;
                    this.O6 = null;
                    A4();
                    if (this.t1) {
                    }
                    if (l) {
                    }
                    wsb wsbVar2 = O0.photo;
                    if (wsbVar2 != null) {
                    }
                    if (!this.t1) {
                    }
                    boolean H2 = this.r0.H(null, m, m2, z);
                    if (m != null) {
                    }
                    this.a.C0(0, m3.getTop() - r2(), t43.h);
                    if (C == null) {
                    }
                    if (this.N2 == null) {
                    }
                    iqbVar = O0;
                    if (m != null) {
                        this.F0 = m;
                        getFileLoader().Y(m, iqbVar, null, 0, 1);
                    }
                    this.i0.getImageReceiver().t0(PhotoViewer.S0(fileLocation2) && (getLastStoryViewer() == null || getLastStoryViewer().w0.a != this.i0), this.y0 != null);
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
        if (this.i1 == 0 || !gd2.c0(getMessagesController().O0(Long.valueOf(this.i1)))) {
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
            jl3 jl3Var = new jl3(null);
            jl3Var.s2 = str;
            presentFragment(jl3Var);
        } else {
            if (!str.startsWith("/") || this.parentLayout.getFragmentStack().size() <= 1) {
                return;
            }
            org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2);
            if (eVar instanceof wu1) {
                finishFragment();
                ((wu1) eVar).e0.S1(null, str, false, false);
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
        lqb lqbVar;
        rsb rsbVar;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        lqb lqbVar2;
        lqb lqbVar3;
        rsb rsbVar2;
        ArrayList<ksb> arrayList;
        lqb lqbVar4;
        int i3;
        int i4;
        fv8 fv8Var;
        du8 du8Var;
        yz8 yz8Var;
        int i5;
        int i6;
        t8d t8dVar;
        int i7;
        t8d t8dVar2;
        wxc wxcVar;
        ux8 ux8Var;
        t8d t8dVar3;
        lqb lqbVar5;
        t8d t8dVar4;
        lqb lqbVar6;
        t8d t8dVar5;
        qlb qlbVar;
        t8d t8dVar6;
        t8d t8dVar7;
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
        this.U4 = (this.h1 == 0 || (t8dVar7 = this.z2) == null || t8dVar7.wallet_card == null || (this.u0 != null && !this.v1)) ? false : true;
        this.W4 = -1;
        this.X4 = -1;
        this.Y4 = -1;
        ArrayList arrayList2 = this.c5;
        arrayList2.clear();
        ArrayList arrayList3 = this.d5;
        arrayList3.clear();
        nla nlaVar = this.U;
        if (nlaVar != null) {
            int[] iArr = nlaVar.c;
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
            if (!z && (t8dVar6 = this.z2) != null) {
                z = t8dVar6.stories_pinned_available;
            }
            if (!z && (t8dVar5 = this.z2) != null && (qlbVar = t8dVar5.bot_info) != null) {
                z = qlbVar.has_preview_medias;
            }
            if (!z && (((t8dVar4 = this.z2) != null && t8dVar4.stargifts_count > 0) || ((lqbVar6 = this.y2) != null && lqbVar6.stargifts_count > 0))) {
                z = true;
            }
            if (!z && (lqbVar5 = this.y2) != null) {
                z = lqbVar5.stories_pinned_available;
            }
            if (!z) {
                long j = this.i1;
                if (j != 0) {
                    hf7 N0 = gg7.w1(this.currentAccount).N0(-j);
                    if (N0 != null) {
                    }
                }
                if (this.v2) {
                    long j2 = this.h1;
                    if (j2 != 0) {
                        hf7 N02 = gg7.w1(this.currentAccount).N0(j2);
                        if (N02 != null) {
                        }
                    }
                }
            }
            if (this.h1 == 0) {
                s8d b2 = getMessagesController().b2(Long.valueOf(this.h1));
                t8d t8dVar8 = this.z2;
                if (t8dVar8 != null && t8dVar8.saved_music != null && (this.u0 == null || this.v1)) {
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
                if (!iif.D(b2) || this.v1) {
                    String p = iif.p(b2);
                    t8d t8dVar9 = this.z2;
                    Object[] objArr = ((t8dVar9 == null || TextUtils.isEmpty(t8dVar9.about)) && (b2 == null || TextUtils.isEmpty(p))) ? false : true;
                    Object[] objArr2 = (b2 == null || (TextUtils.isEmpty(b2.phone) && TextUtils.isEmpty(this.r5))) ? false : true;
                    if (!this.v2 && (t8dVar3 = this.z2) != null && t8dVar3.unofficial_security_risk) {
                        int i13 = this.R2;
                        this.u4 = i13;
                        this.R2 = i13 + 2;
                        this.v4 = i13 + 1;
                    }
                    t8d t8dVar10 = this.z2;
                    if (t8dVar10 == null || (t8dVar10.flags2 & 64) == 0 || ((ux8Var = this.A2) != null && ux8Var.c && ux8Var.d.isEmpty())) {
                        i = 0;
                        i2 = i8;
                    } else {
                        i = 0;
                        i2 = i8;
                        iqb O0 = getMessagesController().O0(Long.valueOf(this.z2.personal_channel_id));
                        if (O0 != null && (gd2.t0(O0) || !gd2.r0(O0))) {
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
                    t8d t8dVar11 = this.z2;
                    if (t8dVar11 != null && !TextUtils.isEmpty(t8dVar11.about)) {
                        int i16 = this.R2;
                        this.R2 = i16 + 1;
                        this.N3 = i16;
                    }
                    if (b2 != null && p != null) {
                        int i17 = this.R2;
                        this.R2 = i17 + 1;
                        this.P3 = i17;
                    }
                    t8d t8dVar12 = this.z2;
                    if (t8dVar12 != null) {
                        if (t8dVar12.birthday != null) {
                            int i18 = this.R2;
                            this.R2 = i18 + 1;
                            this.Y2 = i18;
                        }
                        if (t8dVar12.business_work_hours != null) {
                            int i19 = this.R2;
                            this.R2 = i19 + 1;
                            this.S3 = i19;
                        }
                        if (t8dVar12.business_location != null) {
                            int i20 = this.R2;
                            this.R2 = i20 + 1;
                            this.T3 = i20;
                        }
                        if (t8dVar12.note != null) {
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
                    agd agdVar = J2() ? (agd) getMessagesController().E0().h : null;
                    if (agdVar != null && agdVar.keys.isEmpty()) {
                        int i24 = this.R2;
                        this.R2 = i24 + 1;
                        this.p4 = i24;
                    }
                    int i25 = this.R2;
                    this.R2 = i25 + 1;
                    this.V3 = i25;
                    if (agdVar != null && !agdVar.keys.isEmpty()) {
                        int i26 = this.R2;
                        this.q4 = i26;
                        int size = agdVar.keys.size() + i26;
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
                    if (this.v2 && (t8dVar2 = this.z2) != null && (wxcVar = t8dVar2.starref_program) != null && (wxcVar.flags & 2) == 0 && getMessagesController().r4.U2.f()) {
                        int i28 = this.R2;
                        this.W3 = i28;
                        this.R2 = i28 + 2;
                        this.X3 = i28 + 1;
                    }
                    if (this.v2) {
                        if (this.w2 == null && getContext() != null) {
                            this.w2 = gs0.d(getContext(), this.currentAccount, this.h1);
                        }
                        if (this.x2 == null && getContext() != null) {
                            this.x2 = iq0.b(getContext(), this.currentAccount, this.h1);
                        }
                        gs0 gs0Var = this.w2;
                        int i29 = (gs0Var == null || !gs0Var.d) ? i : 1;
                        iq0 iq0Var = this.x2;
                        int i30 = (iq0Var == null || !iq0Var.f) ? i : 1;
                        t8d t8dVar13 = this.z2;
                        if (t8dVar13 == null || !t8dVar13.bot_can_manage_emoji_status) {
                            if (!ega.d((Activity) getContext(), this.currentAccount, this.h1)) {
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
                    TLRPC.EncryptedChat encryptedChat = this.H2;
                    if (encryptedChat instanceof TLRPC.TL_encryptedChat) {
                        int i36 = this.R2;
                        this.B4 = i36;
                        this.C4 = i36 + 1;
                        this.R2 = i36 + 3;
                        this.D4 = i36 + 2;
                    }
                    if (b2 != null && !this.v2 && encryptedChat == null && b2.id != getUserConfig().e() && this.n1) {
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
                        t8d t8dVar14 = this.z2;
                        if (t8dVar14 != null && t8dVar14.can_view_revenue && qu0.g(this.currentAccount).i(this.h1) > 0) {
                            int i39 = this.R2;
                            this.R2 = i39 + 1;
                            this.N4 = i39;
                        }
                        if (qu0.g(this.currentAccount).c(this.h1).amount > 0 || !qu0.g(this.currentAccount).k(this.h1).a[i].isEmpty()) {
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
                        if (!this.v1 && this.q5 && b2 != null && !b2.contact && !b2.bot && !iif.C(b2.id)) {
                            int i42 = this.R2;
                            this.R2 = i42 + 1;
                            this.d4 = i42;
                            i6 = 1;
                        }
                        if (!this.v1 && this.n5 != 0 && this.o5 < 0 && gd2.y(13, getMessagesController().O0(Long.valueOf(-this.o5)))) {
                            int i43 = this.R2;
                            this.R2 = i43 + 1;
                            this.a4 = i43;
                            i6 = 1;
                        }
                        if (!this.v1 || this.n5 == 0 || uv2.r(this.currentAccount).x(this.h1)) {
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
                        if (!z || ((b2 != null && b2.bot && b2.bot_can_edit && b2.bot_has_main_app) || (!((t8dVar = this.z2) == null || t8dVar.common_chats_count == 0) || this.v1))) {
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
                        q9d q9dVar = b2.photo;
                        if (q9dVar != null) {
                            TLRPC.FileLocation fileLocation = q9dVar.photo_big;
                            if (!(fileLocation instanceof TLRPC.TL_fileLocation_layer97)) {
                            }
                        }
                        fc5 fc5Var = this.r0;
                        if (fc5Var == null || fc5Var.getRealCount() == 0) {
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
                    l0b.v(this.currentAccount, true).m();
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
                    boolean z3 = n21.a;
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
                    lqb lqbVar7 = this.y2;
                    if ((lqbVar7 != null && (!TextUtils.isEmpty(lqbVar7.about) || (this.y2.location instanceof ypb))) || gd2.t0(this.I2)) {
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
                        lqb lqbVar8 = this.y2;
                        if (lqbVar8 != null) {
                            if (!TextUtils.isEmpty(lqbVar8.about)) {
                                int i74 = this.R2;
                                this.R2 = i74 + 1;
                                this.O3 = i74;
                            }
                            if (this.y2.location instanceof ypb) {
                                int i75 = this.R2;
                                this.R2 = i75 + 1;
                                this.M3 = i75;
                            }
                        }
                        if (gd2.t0(this.I2)) {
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
                    iqb iqbVar = this.I2;
                    if (iqbVar != null && iqbVar.linked_community_id != 0) {
                        this.w4 = i81;
                        this.R2 = i81 + 2;
                        this.x4 = i81 + 1;
                    }
                    if (gd2.T(iqbVar)) {
                        iqb iqbVar2 = this.I2;
                        if (!iqbVar2.megagroup) {
                            lqb lqbVar9 = this.y2;
                            if (lqbVar9 != null && (iqbVar2.creator || lqbVar9.can_view_participants)) {
                                if (this.d0 == null) {
                                    int i83 = this.R2;
                                    this.R2 = i83 + 1;
                                    this.E4 = i83;
                                }
                                int i84 = this.R2;
                                int i85 = i84 + 1;
                                this.R2 = i85;
                                this.I4 = i84;
                                if (lqbVar9.requests_pending > 0) {
                                    int i86 = i84 + 2;
                                    this.R2 = i86;
                                    this.J4 = i85;
                                    i85 = i86;
                                }
                                int i87 = i85 + 1;
                                this.R2 = i87;
                                this.K4 = i85;
                                if (lqbVar9.banned_count != 0 || lqbVar9.kicked_count != 0) {
                                    this.R2 = i85 + 2;
                                    this.R4 = i87;
                                }
                                if ((lqbVar9.can_view_stars_revenue && (qu0.g(this.currentAccount).c(-this.i1).amount > 0 || !qu0.g(this.currentAccount).k(-this.i1).a[0].isEmpty())) || ((lqbVar4 = this.y2) != null && lqbVar4.can_view_revenue && qu0.g(this.currentAccount).i(-this.i1) > 0)) {
                                    int i88 = this.R2;
                                    this.R2 = i88 + 1;
                                    this.O4 = i88;
                                }
                                int i89 = this.R2;
                                this.L4 = i89;
                                this.R2 = i89 + 2;
                                this.P4 = i89 + 1;
                            }
                            if (gd2.T(this.I2)) {
                                lqb lqbVar10 = this.y2;
                                if (lqbVar10 != null) {
                                    if (this.t1 || (rsbVar = lqbVar10.participants) == null || rsbVar.participants == null || (rsbVar instanceof tsb)) {
                                        if (!gd2.r0(this.I2) && gd2.w(3, this.I2) && this.y2.participants_hidden) {
                                            int i90 = this.R2;
                                            this.H4 = i90;
                                            this.R2 = i90 + 2;
                                            this.S4 = i90 + 1;
                                        }
                                        dv8 dv8Var = this.R;
                                        if (dv8Var != null) {
                                            dv8Var.H1();
                                        }
                                    } else {
                                        if (gd2.w(3, this.I2) || (tL_chatBannedRights = this.I2.default_banned_rights) == null || !tL_chatBannedRights.invite_users) {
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
                                            dv8 dv8Var2 = this.R;
                                            if (dv8Var2 != null) {
                                                dv8Var2.o1(null, null);
                                            }
                                        } else {
                                            if (this.H4 != -1) {
                                                int i94 = this.R2;
                                                this.R2 = i94 + 1;
                                                this.S4 = i94;
                                            }
                                            dv8 dv8Var3 = this.R;
                                            if (dv8Var3 != null) {
                                                dv8Var3.o1(this.G2, this.y2);
                                            }
                                        }
                                    }
                                }
                            } else {
                                if (this.t1 || (lqbVar3 = this.y2) == null || !this.I2.megagroup || (rsbVar2 = lqbVar3.participants) == null || (arrayList = rsbVar2.participants) == null || arrayList.isEmpty()) {
                                    if (!gd2.r0(this.I2) && gd2.w(3, this.I2) && (lqbVar2 = this.y2) != null && lqbVar2.participants_hidden) {
                                        int i95 = this.R2;
                                        this.H4 = i95;
                                        this.R2 = i95 + 2;
                                        this.S4 = i95 + 1;
                                    }
                                    dv8 dv8Var4 = this.R;
                                    if (dv8Var4 != null) {
                                        dv8Var4.H1();
                                    }
                                } else {
                                    if (!gd2.r0(this.I2) && gd2.w(3, this.I2) && this.y2.participants_count < getMessagesController().V2) {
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
                                        dv8 dv8Var5 = this.R;
                                        if (dv8Var5 != null) {
                                            dv8Var5.o1(null, null);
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
                                    iqb iqbVar3 = this.I2;
                                    if (iqbVar3.left && !iqbVar3.kicked) {
                                        long j3 = gg7.A1(this.currentAccount).getLong("dialog_join_requested_time_" + this.l1, -1L);
                                        if (j3 <= 0 || System.currentTimeMillis() - j3 >= 120000) {
                                            du8 du8Var2 = this.d0;
                                            if (du8Var2 == null || !du8Var2.f()) {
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
                                                fv8Var = this.a;
                                                if (fv8Var != null) {
                                                    fv8Var.setTranslateSelectorPosition(this.S3);
                                                }
                                                du8Var = this.d0;
                                                if (du8Var != null) {
                                                    du8Var.o(7, z2);
                                                }
                                                yz8Var = this.f0;
                                                if (yz8Var != null) {
                                                    t8d t8dVar15 = this.z2;
                                                    if (t8dVar15 != null) {
                                                        yz8Var.setMusicDocument(t8dVar15.saved_music);
                                                    }
                                                    this.f0.setVisibility(this.T4 ? i4 : 8);
                                                    if (this.U4) {
                                                        this.g0.setBalance(dci.a(this.z2.wallet_card));
                                                    }
                                                    kx8 kx8Var = this.g0;
                                                    if (!this.U4) {
                                                        i4 = 8;
                                                    }
                                                    kx8Var.setVisibility(i4);
                                                    this.f0.invalidate();
                                                    this.g0.invalidate();
                                                    return;
                                                }
                                                return;
                                            }
                                            i4 = i;
                                            this.G0 = i4;
                                            fv8Var = this.a;
                                            if (fv8Var != null) {
                                            }
                                            du8Var = this.d0;
                                            if (du8Var != null) {
                                            }
                                            yz8Var = this.f0;
                                            if (yz8Var != null) {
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
                                fv8Var = this.a;
                                if (fv8Var != null) {
                                }
                                du8Var = this.d0;
                                if (du8Var != null) {
                                }
                                yz8Var = this.f0;
                                if (yz8Var != null) {
                                }
                            }
                            i4 = i;
                            this.G0 = i4;
                            fv8Var = this.a;
                            if (fv8Var != null) {
                            }
                            du8Var = this.d0;
                            if (du8Var != null) {
                            }
                            yz8Var = this.f0;
                            if (yz8Var != null) {
                            }
                        }
                    }
                    lqb lqbVar11 = this.y2;
                    if ((lqbVar11 != null && lqbVar11.can_view_stars_revenue && (qu0.g(this.currentAccount).c(-this.i1).amount > 0 || !qu0.g(this.currentAccount).k(-this.i1).a[0].isEmpty())) || ((lqbVar = this.y2) != null && lqbVar.can_view_revenue && qu0.g(this.currentAccount).i(-this.i1) > 0)) {
                        int i104 = this.R2;
                        this.O4 = i104;
                        this.R2 = i104 + 2;
                        this.P4 = i104 + 1;
                    }
                    if (gd2.T(this.I2)) {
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
                    fv8Var = this.a;
                    if (fv8Var != null) {
                    }
                    du8Var = this.d0;
                    if (du8Var != null) {
                    }
                    yz8Var = this.f0;
                    if (yz8Var != null) {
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
            fv8Var = this.a;
            if (fv8Var != null) {
            }
            du8Var = this.d0;
            if (du8Var != null) {
            }
            yz8Var = this.f0;
            if (yz8Var != null) {
            }
        }
        z = false;
        if (!z) {
            z = t8dVar6.stories_pinned_available;
        }
        if (!z) {
            z = qlbVar.has_preview_medias;
        }
        if (!z) {
            z = true;
        }
        if (!z) {
            z = lqbVar5.stories_pinned_available;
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
        fv8Var = this.a;
        if (fv8Var != null) {
        }
        du8Var = this.d0;
        if (du8Var != null) {
        }
        yz8Var = this.f0;
        if (yz8Var != null) {
        }
    }

    @Override // gr5
    public final void D(k1c k1cVar, k1c k1cVar2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, dbd dbdVar) {
        pm.h3(new ui1((org.telegram.ui.ActionBar.e) this, k1cVar, k1cVar2, dbdVar, photoSize2, photoSize, d, str, (byte) 5));
    }

    /* JADX WARN: Removed duplicated region for block: B:153:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0458  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean D3(float f, float f2, int i, View view) {
        iqb O0;
        String K;
        sad b;
        String sb;
        String str;
        t8d t8dVar;
        t8d t8dVar2;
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
                if (this.i1 != 0 && (O0 = getMessagesController().O0(Long.valueOf(this.i1))) != null && (this.j1 != 0 || gd2.t0(O0))) {
                    K = gd2.K(false, O0);
                    b = nth.b(K, O0.usernames);
                    String str5 = K;
                    sad sadVar = b;
                    if (this.h1 != 0) {
                    }
                }
                return false;
            }
            s8d b22 = getMessagesController().b2(Long.valueOf(this.h1));
            K = iif.p(b22);
            if (b22 != null && K != null) {
                b = nth.b(K, b22.usernames);
                String str52 = K;
                sad sadVar2 = b;
                if (this.h1 != 0) {
                    iqb O02 = getMessagesController().O0(Long.valueOf(this.i1));
                    if (gd2.t0(O02)) {
                        StringBuilder sb2 = new StringBuilder("https://");
                        sb2.append(getMessagesController().S2);
                        sb2.append("/");
                        sb2.append(gd2.K(false, O02));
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
                    if (sadVar2 != null && !sadVar2.editable) {
                        o6e o6eVar = new o6e();
                        w0c w0cVar = new w0c();
                        w0cVar.username = sadVar2.username;
                        o6eVar.collectible = w0cVar;
                        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(o6eVar, new z78((Object) this, (Object) sadVar2, (Object) vVar, (byte) 5)), getClassGuid());
                        return true;
                    }
                } else if (!f2(i, view3)) {
                    if (sadVar2 != null && !sadVar2.editable) {
                        o6e o6eVar2 = new o6e();
                        w0c w0cVar2 = new w0c();
                        w0cVar2.username = sadVar2.username;
                        o6eVar2.collectible = w0cVar2;
                        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(o6eVar2, new pa7(this, sadVar2, (byte) 15)), getClassGuid());
                        return true;
                    }
                    try {
                        j41.b0(this).i(rf6.M0(2131743078, null)).j();
                        ((ClipboardManager) org.telegram.messenger.a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", "@" + str52));
                        return true;
                    } catch (Exception e) {
                        qe4.g(e, true);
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
                    s8d b23 = getMessagesController().b2(Long.valueOf(this.h1));
                    if (b23 != null && (str = b23.phone) != null && str.length() != 0 && getParentActivity() != null) {
                        byte b4 = 6;
                        if (i == this.K3 && b23.phone.startsWith("888")) {
                            v0c v0cVar = new v0c();
                            String str7 = b23.phone;
                            v0cVar.phone = str7;
                            o6e o6eVar3 = new o6e();
                            o6eVar3.collectible = v0cVar;
                            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(o6eVar3, new z78(this, str7, b23, b4)), getClassGuid());
                            return true;
                        }
                        wx5 K2 = wx5.K(this, view3);
                        K2.Z(this.a.c1(view3, false));
                        K2.w = false;
                        if (i == this.K3) {
                            t8d t8dVar3 = this.z2;
                            if (t8dVar3 != null && t8dVar3.phone_calls_available) {
                                K2.b(R.drawable.msg_calls, rf6.M0(2131752543, null), new iu8(this, b23, b2), false);
                                if (this.z2.video_calls_available) {
                                    K2.b(R.drawable.msg_videocall, rf6.M0(2131743021, null), new iu8(this, b23, b3), false);
                                }
                            }
                            if (!this.p5) {
                                K2.b(R.drawable.msg_calls_regular, rf6.M0(2131752577, null), new iu8(this, b23, (byte) 3), false);
                            }
                        }
                        K2.b(R.drawable.msg_copy, rf6.M0(2131751690, null), new iu8(this, b23, (byte) 4), false);
                        if (this.p5) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(pm.X2(rf6.M0(2131754203, null)));
                            int indexOf = TextUtils.indexOf((CharSequence) spannableStringBuilder, '*');
                            int lastIndexOf = TextUtils.lastIndexOf(spannableStringBuilder, '*');
                            if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
                                spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                                spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                                int i2 = lastIndexOf - 1;
                                spannableStringBuilder.setSpan(new xef(pm.o()), indexOf, i2, 33);
                                spannableStringBuilder.setSpan(new nq4(ave.C6, this.D0), indexOf, i2, 33);
                            }
                            K2.k();
                            K2.p(13, pm.M(200.0f), spannableStringBuilder);
                            if (K2.C() instanceof TextView) {
                                TextView textView = (TextView) K2.C();
                                int i3 = ave.C5;
                                bwe.R(textView, ave.W(ave.u0(i3, this.D0), 0, 6), null, bwe.M(i3), this.D0);
                                textView.setOnClickListener(new u20((byte) 14));
                            }
                        }
                        K2.c0();
                        return true;
                    }
                }
                return true;
            }
            if (i == this.O3 || i == this.N3 || i == this.M3 || i == this.a3) {
                if (i != this.a3 || ((t8dVar = this.z2) != null && !TextUtils.isEmpty(t8dVar.about))) {
                    if (!f2(i, view3)) {
                        if (view3 instanceof s1) {
                            s1 s1Var = (s1) view3;
                            if (s1Var.f0 && s1Var.c0 <= 0.0f) {
                                s1Var.h();
                                return false;
                            }
                        }
                        if (i == this.M3) {
                            lqb lqbVar = this.y2;
                            if (lqbVar != null) {
                                xpb xpbVar = lqbVar.location;
                                if (xpbVar instanceof ypb) {
                                    str4 = ((ypb) xpbVar).address;
                                }
                            }
                        } else if (i == this.O3) {
                            lqb lqbVar2 = this.y2;
                            if (lqbVar2 != null) {
                                str4 = lqbVar2.about;
                            }
                        } else {
                            t8d t8dVar4 = this.z2;
                            if (t8dVar4 != null) {
                                str4 = t8dVar4.about;
                            }
                        }
                        String str8 = str4;
                        if (!TextUtils.isEmpty(str8)) {
                            String[] strArr = {"und"};
                            boolean w = gg7.w1(this.currentAccount).o4.w();
                            boolean[] zArr = {i == this.a3 || i == this.O3 || i == this.N3};
                            String D0 = paf.D0();
                            cv cvVar = new cv(this, view3, str8, i, zArr, strArr, D0);
                            if (zArr[0]) {
                                t26.b(str8, new kv1(this, strArr, zArr, D0, w, cvVar), new kv7(cvVar, (byte) 27), false);
                                return true;
                            }
                            cvVar.run();
                            return true;
                        }
                    }
                    return true;
                }
            } else if ((i == this.S3 || i == this.T3) && getParentActivity() != null && (t8dVar2 = this.z2) != null) {
                if (i != this.S3) {
                    if (i == this.T3 && !f2(i, view3)) {
                        onb onbVar = this.z2.business_location;
                        if (onbVar != null) {
                            str2 = onbVar.address;
                            String str9 = str2;
                            AtomicReference atomicReference = new AtomicReference();
                            z zVar = new z(R.drawable.popup_fixed_alert, 0, this.D0, getParentActivity());
                            zVar.a0 = new Path();
                            zVar.setFitItems(true);
                            t7.c(false, false, zVar, R.drawable.msg_copy, rf6.M0(2131751690, null), false, this.D0).setOnClickListener(new ch((org.telegram.ui.ActionBar.e) this, (Object) atomicReference, (Serializable) str9, i, (byte) 6));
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
                rnb rnbVar = t8dVar2.business_work_hours;
                if (rnbVar != null) {
                    str2 = xz7.t0(this.currentAccount, t8dVar2.user, rnbVar);
                    String str92 = str2;
                    AtomicReference atomicReference2 = new AtomicReference();
                    z zVar2 = new z(R.drawable.popup_fixed_alert, 0, this.D0, getParentActivity());
                    zVar2.a0 = new Path();
                    zVar2.setFitItems(true);
                    t7.c(false, false, zVar2, R.drawable.msg_copy, rf6.M0(2131751690, null), false, this.D0).setOnClickListener(new ch((org.telegram.ui.ActionBar.e) this, (Object) atomicReference2, (Serializable) str92, i, (byte) 6));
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
        iz8 iz8Var = this.z0;
        if (iz8Var != null) {
            iz8Var.setActive(!z);
        }
        this.actionBar.G(z);
        this.b0.setVisibility(i);
        qv8 qv8Var = this.y0;
        if (qv8Var != null) {
            qv8Var.setVisibility(i);
        }
        this.f.setVisibility(i);
        this.r.setVisibility(i);
        woa woaVar = this.W0;
        if (woaVar != null) {
            woaVar.setAlpha(1.0f);
            this.W0.setVisibility(i);
        }
        this.X0.setVisibility(i);
        this.i0.setAlpha(1.0f);
        this.b0.setAlpha(1.0f);
        qv8 qv8Var2 = this.y0;
        if (qv8Var2 != null) {
            qv8Var2.setAlpha(1.0f);
        }
        iz8 iz8Var2 = this.z0;
        if (iz8Var2 != null) {
            iz8Var2.setAlpha(1.0f);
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
        iqb iqbVar;
        if (this.n0 == null || (imageView = this.o0) == null) {
            return;
        }
        if (!this.O1 || (iqbVar = this.I2) == null || (iqbVar.flags2 & 2048) == 0) {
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

    @Override // gn6
    public final k45 F() {
        return getBaseSimpleGlass().f();
    }

    public final kpa F2() {
        lz1 lz1Var;
        kpa titleTextView;
        if (this.M1 == 2 || (lz1Var = this.v5) == null || lz1Var.r() == null || (titleTextView = this.v5.r().getTitleTextView()) == null) {
            return null;
        }
        if ((titleTextView.getRightDrawable2() == null || this.f.getRightDrawable2() != null) && !O2(titleTextView)) {
            return null;
        }
        return titleTextView;
    }

    public final void F3(float f, float f2) {
        float max = Math.max(0.0f, Math.min(1.0f, (this.T1 - r2()) / ((this.a.getMeasuredWidth() - f2) - s2())));
        float O = ((pm.O(8.0f) + (pm.M(42.0f) * ((this.T1 >= ((float) r2()) || max >= 0.33f) ? pm.V1(2.2857144f, 3.2857144f, Math.min(1.0f, max * 3.0f)) : c50.A(f, 72.0f, 24.0f, 42.0f)))) * f) + ((float) Math.floor(this.actionBar.getTranslationY() + (loa.w(f, 1.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f, this.actionBar.getOccupyStatusBar() ? pm.m : 0) - (pm.p * 21.0f))));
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
        qv8 qv8Var = this.y0;
        if (qv8Var != null) {
            float x = vp1.x(this.actionBar.getHeight(), f, 2.0f, f);
            boolean z2 = Math.abs(right - qv8Var.j0) > 0.1f || Math.abs(menuPillLeft - qv8Var.k0) > 0.1f || Math.abs(x - qv8Var.l0) > 0.1f;
            qv8Var.j0 = right;
            qv8Var.k0 = menuPillLeft;
            if (z) {
                qv8Var.q0.f(true, menuPillLeft);
            }
            qv8Var.l0 = x;
            if (z2) {
                qv8Var.invalidate();
            }
        }
        iz8 iz8Var = this.z0;
        if (iz8Var != null) {
            float x2 = vp1.x(this.actionBar.getHeight(), f, 2.0f, f);
            int s2 = s2();
            boolean z3 = Math.abs(right - iz8Var.y) > 0.1f || Math.abs(menuPillLeft - iz8Var.H) > 0.1f || Math.abs(x2 - iz8Var.I) > 0.1f;
            iz8Var.y = right;
            iz8Var.H = menuPillLeft;
            if (z) {
                iz8Var.L.f(true, menuPillLeft);
            }
            iz8Var.I = x2;
            iz8Var.K = s2 + x2;
            if (z3) {
                iz8Var.invalidate();
            }
        }
    }

    public final n43 G2() {
        n43 n43Var = this.M;
        if (n43Var != null) {
            return n43Var;
        }
        this.y = ave.O1.getConstantState().newDrawable().mutate();
        this.L = ave.P1.getConstantState().newDrawable().mutate();
        wf7 wf7Var = this.B6;
        if (wf7Var != null) {
            boolean o = wf7Var.o(ave.I.o());
            wf7 wf7Var2 = this.B6;
            int a = ave.a(0.1f, ave.I.o() ? -0.1f : -0.08f, o ? wf7Var2.k() : wf7Var2.i());
            Drawable drawable = this.y;
            int U0 = pm.U0(this.i6, 1.0f, a, ave.u0(ave.xj, this.D0));
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            drawable.setColorFilter(U0, mode);
            this.L.setColorFilter(pm.U0(this.i6, 1.0f, -1, ave.u0(ave.X5, this.D0)), mode);
        }
        n43 n43Var2 = new n43(new in2(this.y, this.L), getParentActivity().getDrawable(R.drawable.verified_profile));
        this.M = n43Var2;
        return n43Var2;
    }

    public final void G3() {
        fv8 fv8Var = this.a;
        if (fv8Var == null || this.c == null || fv8Var.getChildCount() <= 0 || this.H6) {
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
            ti8 ti8Var = this.X;
            if (ti8Var != null && (ti8Var.getForeground() instanceof ColorDrawable)) {
                ((ColorDrawable) this.X.getForeground()).setColor(en2.p(ave.u0(ave.X5, this.D0), 100));
            }
            float f = this.i6;
            Drawable drawable = this.H;
            int[] iArr = this.n7;
            if (drawable != null) {
                int U0 = pm.U0(f, 1.0f, ave.u0(ave.ii, this.D0), ave.u0(ave.xj, this.D0));
                int i = iArr[6];
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                if (U0 != i) {
                    drawable.setColorFilter(new PorterDuffColorFilter(U0, mode));
                }
                iArr[6] = U0;
            }
            Drawable drawable2 = this.j7;
            if (drawable2 != null) {
                int u0 = ave.u0(ave.P6, this.D0);
                int i2 = iArr[3];
                PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
                if (u0 != i2) {
                    drawable2.setColorFilter(new PorterDuffColorFilter(u0, mode2));
                }
                iArr[3] = u0;
            }
            Drawable drawable3 = this.k7;
            if (drawable3 != null) {
                int u02 = ave.u0(ave.p8, this.D0);
                int i3 = iArr[4];
                PorterDuff.Mode mode3 = PorterDuff.Mode.MULTIPLY;
                if (u02 != i3) {
                    drawable3.setColorFilter(new PorterDuffColorFilter(u02, mode3));
                }
                iArr[4] = u02;
            }
            Drawable drawable4 = this.l7;
            if (drawable4 != null) {
                int u03 = ave.u0(ave.z8, this.D0);
                int i4 = iArr[5];
                PorterDuff.Mode mode4 = PorterDuff.Mode.SRC_IN;
                if (u03 != i4) {
                    drawable4.setColorFilter(new PorterDuffColorFilter(u03, mode4));
                }
                iArr[5] = u03;
            }
            fn2 fn2Var = this.m7;
            if (fn2Var != null) {
                fn2Var.y = ave.u0(ave.fk, this.D0);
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
            qe4.g(e, true);
        }
    }

    public final boolean H2() {
        t8d t8dVar;
        qlb qlbVar;
        int i = 0;
        if (!this.v2 || (t8dVar = this.z2) == null || (qlbVar = t8dVar.bot_info) == null) {
            return false;
        }
        if (qlbVar.privacy_policy_url != null) {
            return true;
        }
        ArrayList<nlb> arrayList = qlbVar.commands;
        int size = arrayList.size();
        while (i < size) {
            nlb nlbVar = arrayList.get(i);
            i++;
            if ("privacy".equals(nlbVar.command)) {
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
            n86 n86Var = new n86(getParentActivity(), 2, 0.6f);
            n86Var.a = this.V4;
            n86Var.p = -this.a.getPaddingTop();
            this.c.v0(n86Var);
        }
    }

    public final void H4() {
        t8d t8dVar;
        if (this.b1 == null) {
            return;
        }
        pm.Y3(this.b1, this.H2 == null && (((t8dVar = this.z2) != null && t8dVar.ttl_period > 0) || (this.y2 != null && gd2.y(13, this.I2) && this.y2.ttl_period > 0)), 0.8f, true, this.A5);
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
        iz8 iz8Var = this.z0;
        if (iz8Var != null) {
            iz8Var.setActive(!z);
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
        woa woaVar = this.W0;
        if (woaVar != null) {
            woaVar.setVisibility(i);
        }
        this.X0.setVisibility(i);
        this.X0.getSearchContainer().setVisibility(this.Y1 <= 0.5f ? 0 : 8);
        this.b.setEmptyView(this.S);
        this.b0.setClickable(false);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: cv8
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                RectF rectF = ProfileActivity.o7;
                ProfileActivity.this.e3(ofFloat, f, z);
            }
        });
        ofFloat.addListener(new aw8(this, z, b));
        if (!z) {
            this.g5 = true;
            G3();
            pm.Z2(getParentActivity(), this.classGuid);
            this.S.setPreventMoving(true);
        }
        ofFloat.setDuration(220L);
        ofFloat.setInterpolator(t43.f);
        this.Z1 = ofFloat;
        return ofFloat;
    }

    public final void I4(boolean z) {
        boolean z2;
        lqb lqbVar;
        float Q1 = Q1();
        this.p6 = Q1 > 0.2f && !this.a2 && (this.u0 == null || this.S2 == -1);
        W1();
        d79 d79Var = this.s;
        if (d79Var == null || d79Var.getVisibility() == 8) {
            z2 = false;
        } else {
            this.s.setTranslationY((((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? pm.m : 0)) + this.T1) + this.X1) - pm.M(29.5f));
            z2 = Q1 > 0.2f && !this.a2 && !this.v1 && (this.u0 == null || this.S2 == -1);
            if (z2 && this.i1 != 0) {
                z2 = (!gd2.T(this.I2) || this.I2.megagroup || (lqbVar = this.y2) == null || lqbVar.linked_chat_id == 0 || (this.H3 == -1 && this.I3 == -1)) ? false : true;
            }
            if (!this.J1) {
                if (z2 != (this.s.getTag() == null)) {
                    d79 d79Var2 = this.s;
                    if (z2) {
                        d79Var2.setTag(null);
                    } else {
                        d79Var2.setTag(0);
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
                            this.w.playTogether(ObjectAnimator.ofFloat(this.s, (Property<d79, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.s, (Property<d79, Float>) View.SCALE_Y, 1.0f), ObjectAnimator.ofFloat(this.s, (Property<d79, Float>) View.ALPHA, 1.0f));
                        } else {
                            animatorSet2.setInterpolator(new AccelerateInterpolator());
                            this.w.playTogether(ObjectAnimator.ofFloat(this.s, (Property<d79, Float>) View.SCALE_X, 0.2f), ObjectAnimator.ofFloat(this.s, (Property<d79, Float>) View.SCALE_Y, 0.2f), ObjectAnimator.ofFloat(this.s, (Property<d79, Float>) View.ALPHA, 0.0f));
                        }
                        this.w.setDuration(150L);
                        this.w.addListener(new rv8(this, b));
                        this.w.start();
                    } else {
                        this.s.setScaleX(z2 ? 1.0f : 0.2f);
                        this.s.setScaleY(z2 ? 1.0f : 0.2f);
                        this.s.setAlpha(z2 ? 1.0f : 0.0f);
                    }
                }
            }
        }
        qv8 qv8Var = this.y0;
        if (qv8Var != null) {
            float measuredWidth = this.c0.getMeasuredWidth() - pm.M(40.0f);
            int i = this.actionBar.getOccupyStatusBar() ? pm.m : 0;
            qv8Var.m0 = measuredWidth;
            qv8Var.o0 = z2;
            qv8Var.n0 = (org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + i;
            qv8Var.invalidate();
        }
        iz8 iz8Var = this.z0;
        if (iz8Var != null) {
            iz8Var.setExpandCoords(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? pm.m : 0) + this.T1 + this.X1);
        }
    }

    @Override // dl3
    public final boolean J() {
        return false;
    }

    public final boolean J2() {
        return this.h1 != 0 && getMessagesController().E0().f(this.h1);
    }

    public final void J4() {
        sja sjaVar;
        eka ekaVar;
        aa6 aa6Var;
        int u0;
        this.C6.clear();
        jx8 jx8Var = this.g1;
        if (jx8Var != null) {
            jx8Var.a(this.B6, true);
        }
        pv8 pv8Var = this.r;
        if (pv8Var != null) {
            this.r.setTextColor(en2.f(this.o2, N1(pv8Var.getTag() instanceof Integer ? ave.u0(((Integer) this.r.getTag()).intValue(), this.D0) : ave.u0(ave.v8, this.D0), Boolean.valueOf(this.N0[0])), -1275068417));
        }
        hx8 hx8Var = this.U6;
        if (hx8Var != null) {
            hx8Var.a(en2.f(this.o2, ave.q1(0.5f, ave.a(0.18f, -0.1f, this.f1)), 603979775));
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.L(en2.f(this.i6, this.B6 != null ? -1 : ave.u0(ave.p8, this.D0), ave.u0(ave.s8, this.D0)), false);
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            wf7 wf7Var = this.B6;
            aVar2.K(en2.f(this.i6, wf7Var != null ? 1090519039 : wf7Var != null ? 553648127 : ave.u0(ave.Z7, this.D0), ave.u0(ave.t8, this.D0)), false);
        }
        if (this.y != null) {
            wf7 wf7Var2 = this.B6;
            if (wf7Var2 != null) {
                int g = wf7Var2.g();
                boolean o = this.B6.o(ave.I.o());
                wf7 wf7Var3 = this.B6;
                u0 = ave.a(0.1f, ave.I.o() ? -0.1f : -0.08f, en2.f(0.4f, g, o ? wf7Var3.k() : wf7Var3.i()));
            } else {
                u0 = ave.u0(ave.ii, this.D0);
            }
            this.y.setColorFilter(pm.U0(this.i6, 1.0f, u0, ave.u0(ave.xj, this.D0)), PorterDuff.Mode.MULTIPLY);
        }
        if (this.L != null) {
            this.L.setColorFilter(pm.U0(this.i6, 1.0f, this.B6 != null ? -1 : ave.u0(ave.ji, this.D0), ave.u0(ave.X5, this.D0)), PorterDuff.Mode.MULTIPLY);
        }
        ts1 ts1Var = this.f;
        if (ts1Var != null) {
            ts1Var.setTextColor(en2.f(this.o2, en2.f(this.i6, this.B6 != null ? -1 : ave.u0(ave.ei, this.D0), ave.u0(ave.xj, this.D0)), -1));
        }
        x80 x80Var = this.d1;
        if (x80Var != null && (aa6Var = (aa6) x80Var.e) != null) {
            aa6Var.invalidate();
        }
        Drawable drawable = this.x;
        if (drawable != null) {
            drawable.setColorFilter(this.B6 == null ? en2.f(this.W1, ave.u0(ave.ad, this.D0), -1) : -1, PorterDuff.Mode.MULTIPLY);
        }
        yz8 yz8Var = this.f0;
        if (yz8Var != null) {
            yz8Var.setColor(this.B6);
        }
        pm.e0(this.a, new gu8(this, (byte) 3));
        dv8 dv8Var = this.R;
        if (dv8Var != null && (ekaVar = dv8Var.z0) != null) {
            ekaVar.updateColors();
        }
        dv8 dv8Var2 = this.R;
        if (dv8Var2 != null && (sjaVar = dv8Var2.O) != null) {
            sjaVar.p();
        }
        K4();
        j4();
        qv8 qv8Var = this.y0;
        if (qv8Var != null) {
            qv8Var.f(true, true);
        }
        iz8 iz8Var = this.z0;
        if (iz8Var != null) {
            iz8Var.c();
        }
    }

    public final boolean K2() {
        if (this.I2 != null) {
            return getMessagesController().q2(this.I2);
        }
        gg7 messagesController = getMessagesController();
        t8d t8dVar = this.z2;
        messagesController.getClass();
        return gg7.S2(t8dVar);
    }

    public final void K3() {
        du8 du8Var = this.d0;
        if (du8Var != null) {
            if (this.v1) {
                du8Var.I = (byte) 6;
                return;
            }
            if (this.t1) {
                du8Var.I = (byte) 5;
                return;
            }
            if (this.v2) {
                du8Var.I = (byte) 2;
                return;
            }
            if (this.h1 != 0) {
                du8Var.I = (byte) 0;
                return;
            }
            if (this.i1 != 0) {
                iqb O0 = getMessagesController().O0(Long.valueOf(this.i1));
                if (!gd2.T(O0)) {
                    this.d0.I = (byte) 3;
                    return;
                }
                boolean n0 = gd2.n0(O0);
                du8 du8Var2 = this.d0;
                if (n0) {
                    du8Var2.I = (byte) 3;
                } else if (gd2.c0(O0)) {
                    du8Var2.I = (byte) 4;
                } else {
                    du8Var2.I = (byte) 1;
                }
            }
        }
    }

    public final void K4() {
        if (this.s != null) {
            try {
                int u0 = ave.u0(ave.gi, this.D0);
                int u02 = ave.u0(ave.hi, this.D0);
                int u03 = ave.u0(ave.fi, this.D0);
                if (this.B6 != null && ave.d1(u0)) {
                    u0 = ave.a(0.05f, -0.04f, this.B6.c(false));
                    wf7 wf7Var = this.B6;
                    if (wf7Var != null) {
                        int d = wf7Var.d(ave.I.o());
                        u02 = ave.z(ave.I.o(), ave.u0(ave.p6, this.D0), d, u02, d);
                    }
                    u03 = -1;
                }
                d79 d79Var = this.K6;
                d79 d79Var2 = this.s;
                int[] iArr = this.L6;
                if (d79Var == d79Var2 && iArr[0] == u0 && iArr[1] == u02 && iArr[2] == u03) {
                    return;
                }
                this.K6 = d79Var2;
                iArr[0] = u0;
                iArr[1] = u02;
                iArr[2] = u03;
                Drawable mutate = this.fragmentView.getContext().getResources().getDrawable(R.drawable.floating_shadow_profile).mutate();
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                mutate.setColorFilter(new PorterDuffColorFilter(-16777216, mode));
                in2 in2Var = new in2(mutate, ave.g0(pm.M(56.0f), u0, u02), 0, 0);
                int M = pm.M(56.0f);
                int M2 = pm.M(56.0f);
                in2Var.e = M;
                in2Var.f = M2;
                this.s.setBackground(in2Var);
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
        hx8 hx8Var;
        int i;
        int f2;
        iz8 iz8Var;
        jx8 jx8Var;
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
            ov8 ov8Var = this.i0;
            float f3 = this.f2;
            boolean z2 = this.t2;
            ov8Var.L = W1;
            ov8Var.M = f3;
            ov8Var.K = z2;
            qv8 qv8Var = this.y0;
            if (qv8Var != null) {
                qv8Var.setExpandProgress(W1);
            }
            iz8 iz8Var2 = this.z0;
            if (iz8Var2 != null) {
                iz8Var2.setExpandProgress(W1);
            }
            lya lyaVar = this.W;
            if (lyaVar != null) {
                lyaVar.setParentExpanded(W1);
            }
            du8 du8Var = this.d0;
            if (du8Var != null) {
                du8Var.setParentExpanded(W1);
            }
            N3(W1);
            yz8 yz8Var = this.f0;
            if (yz8Var != null) {
                yz8Var.setParentExpanded(W1);
            }
            woa woaVar = this.X0;
            if (woaVar != null) {
                float f4 = 1.0f - W1;
                woaVar.setAlpha(f4);
                this.X0.setScaleY(f4);
                this.X0.setVisibility(0);
                woa woaVar2 = this.X0;
                woaVar2.setClickable(woaVar2.getAlpha() > 0.5f);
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
            by9 by9Var = this.O;
            if (by9Var != null) {
                by9Var.b(en2.f(W1, ave.u0(ave.b8, this.D0), -1275068417));
            }
            Drawable drawable = this.x;
            if (drawable != null) {
                drawable.setColorFilter(this.B6 != null ? -1 : en2.f(W1, ave.u0(ave.ad, this.D0), -1), PorterDuff.Mode.MULTIPLY);
            }
            n43 n43Var = this.M;
            if (n43Var != null) {
                n43Var.a(W1);
            }
            n43 n43Var2 = this.N;
            if (n43Var2 != null) {
                n43Var2.a(W1);
            }
            k4(W1);
            float f5 = this.h2;
            float f6 = this.j2;
            float O = pm.O(8.0f);
            float O2 = pm.O(this.t2 ? 8.0f : -24.0f);
            float O3 = pm.O(18.0f) - ((FrameLayout.LayoutParams) this.f.getLayoutParams()).leftMargin;
            float f7 = currentActionBarHeight;
            float k2 = (((this.T1 + f7) - k2()) - pm.O(30.0f)) - this.f.getBottom();
            float x = vp1.x(O3, f5, 2.0f, O + f5);
            float f8 = this.i2;
            float f9 = 1.0f - W1;
            float f10 = f9 * f9;
            float f11 = f9 * 2.0f * W1;
            float f12 = (x * f11) + (f5 * f10);
            float f13 = W1 * W1;
            float f14 = (O3 * f13) + f12;
            float x2 = (k2 * f13) + (vp1.x(k2, f8, 2.0f, O2 + f8) * f11) + (f8 * f10);
            float O4 = pm.O(16.0f) - ((FrameLayout.LayoutParams) this.r.getLayoutParams()).leftMargin;
            float k22 = (((this.T1 + f7) - k2()) - pm.O(10.0f)) - this.r.getBottom();
            float x3 = vp1.x(O4, f6, 2.0f, O + f6);
            float f15 = this.k2;
            float f16 = (O4 * f13) + (x3 * f11) + (f6 * f10);
            float x4 = (f13 * k22) + (f11 * vp1.x(k22, f15, 2.0f, O2 + f15)) + (f10 * f15);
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
                u0 = ave.u0(num.intValue(), this.D0);
                if (num.intValue() == ave.ki) {
                    z = true;
                    this.r.setTextColor(en2.f(W1, N1(u0, Boolean.valueOf(z)), -1275068417));
                    if (this.T1 > s2()) {
                        this.f.setPivotY(pm.Y1(W1, 0, r4.getMeasuredHeight()));
                        float f17 = (0.12f * Q1) + 1.0f;
                        this.f.setScaleX(pm.V1(f17, 1.38f, W1));
                        this.f.setScaleY(pm.V1(f17, 1.38f, W1));
                    }
                    l3(0, Math.min(1.0f, Q1), true);
                    hx8Var = this.U6;
                    if (hx8Var != null) {
                        hx8Var.a(en2.f(this.o2, ave.q1(0.5f, ave.a(0.18f, -0.1f, this.f1)), 603979775));
                    }
                    ts1 ts1Var = this.f;
                    if (this.B6 == null) {
                        f2 = -1;
                        i = -1;
                    } else {
                        i = -1;
                        f2 = en2.f(this.o2, ave.u0(ave.ei, this.D0), -1);
                    }
                    ts1Var.setTextColor(f2);
                    this.actionBar.L(this.B6 == null ? i : en2.f(W1, ave.u0(ave.p8, this.D0), i), false);
                    this.actionBar.setMenuOffsetSuppressed(true);
                    this.i0.setForegroundAlpha(W1);
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b0.getLayoutParams();
                    layoutParams.width = (int) pm.V1(pm.O(100.0f), this.a.getMeasuredWidth() / this.f2, W1);
                    layoutParams.height = (int) pm.V1(pm.O(100.0f), (this.T1 + f7) / this.f2, W1);
                    j2();
                    this.b0.requestLayout();
                    iz8Var = this.z0;
                    if (iz8Var != null) {
                        iz8Var.setExpandProgress(W1);
                    }
                    h4();
                    jx8Var = this.g1;
                    if (jx8Var == null && jx8Var.O) {
                        jx8Var.invalidate();
                        return;
                    }
                }
            } else {
                u0 = ave.u0(ave.v8, this.D0);
            }
            z = false;
            this.r.setTextColor(en2.f(W1, N1(u0, Boolean.valueOf(z)), -1275068417));
            if (this.T1 > s2()) {
            }
            l3(0, Math.min(1.0f, Q1), true);
            hx8Var = this.U6;
            if (hx8Var != null) {
            }
            ts1 ts1Var2 = this.f;
            if (this.B6 == null) {
            }
            ts1Var2.setTextColor(f2);
            this.actionBar.L(this.B6 == null ? i : en2.f(W1, ave.u0(ave.p8, this.D0), i), false);
            this.actionBar.setMenuOffsetSuppressed(true);
            this.i0.setForegroundAlpha(W1);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.b0.getLayoutParams();
            layoutParams2.width = (int) pm.V1(pm.O(100.0f), this.a.getMeasuredWidth() / this.f2, W1);
            layoutParams2.height = (int) pm.V1(pm.O(100.0f), (this.T1 + f7) / this.f2, W1);
            j2();
            this.b0.requestLayout();
            iz8Var = this.z0;
            if (iz8Var != null) {
            }
            h4();
            jx8Var = this.g1;
            if (jx8Var == null) {
            }
        }
    }

    @Override // gr5
    public final void M(float f) {
        rf5 rf5Var = this.k0;
        if (rf5Var == null) {
            return;
        }
        rf5Var.setProgress(f);
        this.r0.O(this.O2, f);
    }

    public final void M1() {
        org.telegram.ui.ActionBar.a aVar;
        if (this.R == null || (aVar = this.actionBar) == null) {
            return;
        }
        int i = aVar.getOccupyStatusBar() ? pm.m : 0;
        int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i;
        int[] iArr = tla.i2;
        int A = zo6.A(6.666f, xh0.h(currentActionBarHeight - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()), currentActionBarHeight);
        int g = xh0.g(i) + currentActionBarHeight + A;
        this.m6 = g;
        this.R.p1(A, g, xh0.g(this.e7), this.e7 + this.c7);
        if (!this.P5) {
            currentActionBarHeight += pm.M(44.0f);
        }
        this.n6 = currentActionBarHeight;
        r4();
        U1();
    }

    public final boolean M2(o82 o82Var) {
        lz1 lz1Var = this.v5;
        if (((lz1Var instanceof wu1) && !((wu1) lz1Var).B4) || !(o82Var.getSubtitleTextView() instanceof kpa)) {
            return false;
        }
        return !TextUtils.equals(((kpa) o82Var.getSubtitleTextView()).getText() != null ? r3.toString() : null, this.r.getText() != null ? this.r.getText().toString() : null);
    }

    public final int N1(int i, Boolean bool) {
        if (this.B6 == null) {
            return i;
        }
        int u0 = ave.u0(ave.m8, this.D0);
        int f = en2.f(0.5f, this.B6.m(ave.I.o()), this.B6.n(ave.I.o()));
        if (ave.d1(u0)) {
            return ave.z(ave.I.o(), u0, f, i, (bool == null || bool.booleanValue()) ? f : ave.q1(0.7f, f));
        }
        return (bool == null || bool.booleanValue()) ? f : ave.a(-0.2f, 0.2f, ave.q1(0.7f, f));
    }

    public final boolean N2() {
        return (this.u0 == null || this.v1) ? false : true;
    }

    public final void N3(float f) {
        this.b6 = f;
        rx8 rx8Var = this.a6;
        if (rx8Var != null) {
            rx8Var.c(f);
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
        sv8 sv8Var = this.k6;
        sv8Var.getClass();
        sv8Var.a(aVar, valueOf);
        if (this.i6 > 0.0f || this.o2 <= 0.0f) {
            return;
        }
        ts1 ts1Var = this.f;
        int i = -1;
        if (this.B6 != null) {
            f = -1;
        } else {
            f = en2.f(this.o2, ave.u0(ave.ei, this.D0), -1);
        }
        ts1Var.setTextColor(f);
        org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
        if (this.B6 == null) {
            i = en2.f(this.o2, ave.u0(ave.p8, this.D0), -1);
        }
        aVar2.L(i, false);
    }

    public final void O3(lqb lqbVar) {
        lqb lqbVar2;
        lqb lqbVar3;
        this.y2 = lqbVar;
        if (lqbVar != null) {
            long j = lqbVar.migrated_from_chat_id;
            if (j != 0 && this.p1 == 0) {
                this.p1 = -j;
                getMediaDataController().h0(this.p1, this.classGuid, this.j1);
            }
        }
        dv8 dv8Var = this.R;
        if (dv8Var != null) {
            dv8Var.setChatInfo(this.y2);
        }
        fc5 fc5Var = this.r0;
        if (fc5Var != null && !this.t1) {
            fc5Var.setChatInfo(this.y2);
        }
        qv8 qv8Var = this.y0;
        if (qv8Var != null && (lqbVar3 = this.y2) != null) {
            qv8Var.setStories(lqbVar3.stories);
        }
        iz8 iz8Var = this.z0;
        if (iz8Var != null) {
            iz8Var.c();
        }
        ov8 ov8Var = this.i0;
        if (ov8Var != null) {
            ov8Var.setHasStories(j3());
        }
        h2();
        if (this.i1 != 0) {
            boolean z = n21.a;
            boolean z2 = (getMessagesController().S3() || (lqbVar2 = this.y2) == null || !lqbVar2.stargifts_available) ? false : true;
            this.W0.R(38, z2);
            du8 du8Var = this.d0;
            if (du8Var != null) {
                du8Var.o(3, z2);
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
                lya lyaVar = this.W;
                if (lyaVar != null) {
                    lyaVar.setAlpha(l);
                }
                this.i0.setAlpha(1.0f);
                this.b0.setAlpha(1.0f);
                qv8 qv8Var = this.y0;
                if (qv8Var != null) {
                    qv8Var.invalidate();
                }
                iz8 iz8Var = this.z0;
                if (iz8Var != null) {
                    iz8Var.r = pm.V1(0.0f, this.r6[4], f);
                    this.z0.s = pm.V1(0.0f, this.r6[5], l);
                    iz8 iz8Var2 = this.z0;
                    iz8Var2.w = true;
                    iz8Var2.invalidate();
                }
                hx8 hx8Var = this.U6;
                if (hx8Var != null) {
                    hx8Var.setAlpha((int) pm.V1(0.0f, this.r6[6], l));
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
                du8 du8Var = this.d0;
                if (du8Var != null) {
                    du8Var.setAlpha(pm.V1(0.0f, this.r6[3], f));
                }
            }
        }
    }

    public final void P2() {
        boolean z;
        TLRPC.Document document;
        if (this.e0 == null) {
            if (MediaController.x().U0 != null && MediaController.x().U0.a == this.currentAccount && MediaController.x().U0.b == a()) {
                this.e0 = MediaController.x().U0;
            } else {
                bg7 bg7Var = new bg7(this.currentAccount, a());
                this.e0 = bg7Var;
                t8d t8dVar = this.z2;
                if (t8dVar != null && (document = t8dVar.saved_music) != null) {
                    ArrayList arrayList = bg7Var.c;
                    arrayList.clear();
                    bg7Var.b();
                    arrayList.add(0, bg7Var.d(document));
                }
            }
        }
        if (this.e0.c.isEmpty()) {
            return;
        }
        if (MediaController.x().U0 == this.e0 && MediaController.x().H((z77) this.e0.c.get(0))) {
            z = true;
        } else {
            MediaController.x().j();
            z = false;
        }
        MediaController.x().U0 = this.e0;
        MediaController.x().V0.clear();
        MediaController.x().V0.addAll(this.e0.c);
        if (!z) {
            MediaController.x().Q((z77) this.e0.c.get(0));
        }
        showDialog(new e40(getParentActivity(), this.D0));
    }

    public final void P3(twb twbVar) {
        twb twbVar2;
        if (this.c0 == null || (twbVar2 = this.Z6) == twbVar) {
            return;
        }
        if (twbVar2 == null || twbVar == null || twbVar2.collectible_id != twbVar.collectible_id) {
            this.Z6 = twbVar;
            wj5 wj5Var = this.W6;
            byte b = 1;
            if (wj5Var != null) {
                wj5Var.f(true);
            }
            if (twbVar == null || TextUtils.isEmpty(twbVar.slug)) {
                return;
            }
            this.Y6 = null;
            this.W6 = new wj5(getParentActivity(), 3);
            this.X6 = ave.s(twbVar.center_color | (-16777216), ave.q1(0.5f, twbVar.pattern_color | (-16777216)));
            this.W6.setPadding(pm.M(4.0f), 0, pm.M(4.0f), pm.M(2.0f));
            this.W6.k(ave.q1(0.5f, twbVar.text_color | (-16777216)));
            this.c0.addView(this.W6, g2i.c(24.0f, -1));
            this.W6.x(9.33f);
            wj5 wj5Var2 = this.W6;
            Typeface o = pm.o();
            wj5Var2.L.x(o);
            wj5Var2.N.setTypeface(o);
            this.W6.v(twbVar.title);
            wj5 wj5Var3 = this.W6;
            wj5Var3.d = -1L;
            wj5Var3.o(5.66f, 2.66f, 5.66f, 2.66f);
            wj5 wj5Var4 = this.W6;
            wj5Var4.getClass();
            wj5Var4.H = pm.O(4.0f);
            wj5Var4.I = pm.O(2.66f);
            this.W6.t();
            this.W6.s(16.0f);
            this.W6.y();
            this.W6.setOnClickListener(new tu8(this, twbVar.slug, b));
            if (this.T1 < pm.M(82.0f)) {
                this.Y6 = Boolean.FALSE;
                this.W6.setAlpha(0.0f);
            }
            h4();
            wj5 wj5Var5 = this.W6;
            Objects.requireNonNull(wj5Var5);
            pm.i3(new pi(wj5Var5, (byte) 7), 6000L);
        }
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
                            if (!gd2.c0(getMessagesController().O0(Long.valueOf(this.i1)))) {
                                if (!i2()) {
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", this.i1);
                                    if (getMessagesController().C(bundle, this, null, null)) {
                                        presentFragment(new wu1(bundle), false);
                                        break;
                                    }
                                }
                            } else {
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", this.i1);
                                if (getMessagesController().C(bundle2, this, null, null)) {
                                    presentFragment(new wu1(bundle2), false);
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
                bg9.A0(a(), this);
                break;
            case 9:
                h3(false);
                break;
            case 12:
                getMessagesController().d4.edit().putBoolean("story_keep", true).apply();
                bf bfVar = new bf(3, this.D0, getParentActivity());
                bfVar.r(200L);
                gg7.w1(this.currentAccount).S1().j(a(), new i75((Object) this, (Object) bfVar, (byte) 25), true, this.D0);
                break;
            case 13:
                n3(true);
                break;
            case 14:
                u3();
                break;
            case 15:
                s8d f3 = getUserConfig().f();
                if (f3 != null) {
                    wx5 K = wx5.K(this, this.d0);
                    K.w = false;
                    K.i = (byte) 3;
                    K.b(R.drawable.msg_qrcode, rf6.M0(2131746031, null), new l96(this, (byte) 28), false);
                    K.b(R.drawable.msg_copy, rf6.M0(2131746209, null), new bv8(f3, b2), false);
                    K.b(R.drawable.msg_edit, rf6.M0(2131746151, null), new nza(this, b), false);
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
                presentFragment(new jfa(null));
                break;
        }
    }

    public final void Q3(boolean z) {
        Drawable s = this.i0.getImageReceiver().s();
        String str = null;
        if (s instanceof qkf) {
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
        tq5 D = this.r0.D(0);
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

    public final /* synthetic */ void R2(Context context, long j, iub iubVar) {
        int i = this.currentAccount;
        if (iubVar == null) {
            mh1.R0(context, i, this.z2.starref_program, getUserConfig().e(), this.D0, false);
        } else {
            mh1.S0(context, i, iubVar, j, this.D0);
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
            gg7.w1(i).U(this.o5, j3);
        } else {
            gg7.w1(i).g0(this.o5, this.n5, j3);
        }
        this.n5 = 0;
        w4(false, false);
        j31 j31Var = new j31(getParentActivity(), this.D0);
        j31Var.h(R.raw.chats_infotip, new String[0]);
        j31Var.b.setText(rf6.M0(2131745935, null));
        j41.b0(this).b(j31Var, 1500).j();
    }

    @Override // qka
    public final void T() {
        H3(false);
    }

    public final void T1() {
        rc9 rc9Var;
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
                fv8 fv8Var = this.a;
                View I = fv8Var.I(view);
                rc9Var = (bb9) (I != null ? fv8Var.W(I) : null);
            }
            int top = view == null ? 0 : view.getTop();
            int i2 = (top < 0 || (rc9Var != null ? rc9Var.b() : -1) != 0) ? 0 : top;
            float a = view == null ? 1.0f : o3i.a((-top) / pm.M(12.0f), 0.0f, 1.0f);
            if (this.d6 != a) {
                this.d6 = a;
                s4();
            }
            byte b = 1;
            boolean z = this.u0 == null && this.actionBar.r0;
            int i3 = this.V4;
            if (i3 != -1 && !z) {
                bb9 bb9Var = (bb9) this.a.N(i3);
                z = bb9Var != null && bb9Var.a.getTop() <= 0;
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
                    ofFloat.addUpdateListener(new ku8(this, (byte) 2));
                    arrayList.add(ofFloat);
                }
                W1();
                AnimatorSet animatorSet3 = new AnimatorSet();
                this.g6 = animatorSet3;
                animatorSet3.playTogether(arrayList);
                this.g6.setInterpolator(t43.f);
                this.g6.addListener(new rv8(this, b));
                this.g6.setDuration(150L);
                this.g6.start();
                ws7.e().k(ws7.A4, Boolean.TRUE);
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

    public final void T2(bh2[] bh2VarArr) {
        wde wdeVar = new wde();
        wdeVar.peer = getMessagesController().n1(this.o5);
        wdeVar.id = this.n5;
        wdeVar.reaction_peer = getMessagesController().n1(this.h1);
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(wdeVar, new mf1((byte) 6));
        bh2 bh2Var = bh2VarArr[0];
        if (bh2Var != null && bh2Var.b()) {
            getMessagesController().e0(-this.o5, getMessagesController().b2(Long.valueOf(this.h1)));
        }
        this.n5 = 0;
        w4(false, false);
        j41.b0(this).E(this.D0).j();
    }

    public final void T3(cm cmVar) {
        if (this.x5 == cmVar) {
            return;
        }
        this.x5 = cmVar;
        pm.e0(this.a, new gu8(this, (byte) 1));
    }

    public final void U1() {
        dv8 dv8Var = this.R;
        if (dv8Var != null) {
            dv8Var.setPagesVisibleOverscanTop((this.j6 || this.i6 > 0.0f) ? ConnectionsManager.DEFAULT_DATACENTER_ID : 0);
        }
    }

    public final void U2(Context context, long j, View view, int i, float f, float f2) {
        s8d b2;
        ww8 ww8Var;
        if (getParentActivity() != null) {
            this.a.I0();
            byte b = 3;
            byte b3 = 0;
            if (i >= this.q4 && i < this.r4) {
                oc E0 = getMessagesController().E0();
                int i2 = i - this.q4;
                agd agdVar = (agd) E0.h;
                if (agdVar == null || i2 >= agdVar.keys.size()) {
                    return;
                }
                String str = ((agd) E0.h).keys.get(i2).provider;
                if (TextUtils.equals(str, ((agd) E0.h).active_provider)) {
                    return;
                }
                agd agdVar2 = (agd) E0.h;
                if (agdVar2 != null) {
                    agdVar2.active_provider = str;
                    E0.i();
                }
                vzd vzdVar = new vzd();
                vzdVar.provider = str;
                ConnectionsManager.getInstance(E0.a).sendRequestTyped(vzdVar, new mc(b3), new nc(E0, b));
                return;
            }
            if (i == this.s4) {
                w3();
                return;
            }
            if (i == this.W3) {
                s8d b22 = getMessagesController().b2(Long.valueOf(this.h1));
                t8d t8dVar = this.z2;
                if (t8dVar != null && t8dVar.starref_program != null) {
                    long e = getUserConfig().e();
                    qu0.g(this.currentAccount).f(getParentActivity(), e, this.h1, new qbf((Object) this, (Object) context, e, (byte) 7));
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
                getNotificationsController().J(j, this.j1, z);
                j41.A(this, z, null).j();
                m4();
                int i3 = this.U3;
                if (i3 < 0 || (ww8Var = this.d) == null) {
                    return;
                }
                ww8Var.g(i3);
                return;
            }
            if (i == this.d4) {
                s8d b23 = getMessagesController().b2(Long.valueOf(this.h1));
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", b23.id);
                bundle.putBoolean("addContact", true);
                bundle.putString("phone", this.r5);
                bundle.putString("first_name_card", this.s5);
                bundle.putString("last_name_card", this.t5);
                nu2 nu2Var = new nu2(bundle, this.D0);
                nu2Var.S = new zu8(this, b23);
                presentFragment(nu2Var);
                return;
            }
            byte b4 = 2;
            if (i == this.a4) {
                TextView textView = (TextView) sk.f0(getParentActivity(), rf6.M0(2131751431, null), rf6.M0(2131751515, null), rf6.M0(2131751514, null), rf6.M0(2131751521, null), new gu8(this, b4), this.D0, false).d(-1);
                if (textView != null) {
                    bwe.X(textView, ave.k7, null);
                    return;
                }
                return;
            }
            if (i == this.b4) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.D0, getParentActivity());
                String M0 = rf6.M0(2131745740, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = rf6.M0(2131745761, null);
                iqb O0 = getMessagesController().O0(Long.valueOf(-this.o5));
                bh2[] bh2VarArr = new bh2[1];
                if (O0 != null && gd2.w(2, O0)) {
                    LinearLayout linearLayout = new LinearLayout(getParentActivity());
                    linearLayout.setOrientation(1);
                    bh2 bh2Var = new bh2(1, this.D0, getParentActivity());
                    bh2VarArr[0] = bh2Var;
                    bh2Var.setBackgroundDrawable(ave.L0(false));
                    bh2VarArr[0].e(rf6.M0(2131753681, null), "", true, false, false);
                    bh2VarArr[0].setPadding(rf6.a0 ? pm.M(16.0f) : pm.M(8.0f), 0, rf6.a0 ? pm.M(8.0f) : pm.M(16.0f), 0);
                    linearLayout.addView(bh2VarArr[0], g2i.o(-1, -2));
                    bh2VarArr[0].setOnClickListener(new ui(bh2VarArr, (byte) 4));
                    alertDialog$Builder.n(linearLayout);
                }
                alertDialog$Builder.j(rf6.M0(2131745759, null), new ga8((Object) this, (Object) bh2VarArr, (byte) 17));
                alertDialog$Builder.g(rf6.M0(2131752532, null), new h58((byte) 14));
                TextView textView2 = (TextView) alertDialog$Builder.o().d(-1);
                if (textView2 != null) {
                    bwe.X(textView2, ave.k7, null);
                    return;
                }
                return;
            }
            if (i == this.C4) {
                Bundle bundle2 = new Bundle();
                bundle2.putInt("chat_id", (int) (this.l1 & 4294967295L));
                presentFragment(new ip5(bundle2));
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
                if (j41.a(this)) {
                    j41.d(this, false).j();
                    return;
                }
                return;
            }
            if (i == this.e4) {
                y3h.a(this, this.currentAccount, getMessagesController().b2(Long.valueOf(this.h1)));
                return;
            }
            if (i == this.g4) {
                try {
                    this.actionBar.getActionBarMenuOnItemClick().b(9);
                    return;
                } catch (Exception e2) {
                    qe4.g(e2, true);
                    return;
                }
            }
            if (i == this.Y3) {
                u3();
                return;
            }
            if (i == this.Z3) {
                bg9.A0(a(), this);
                return;
            }
            if (i >= this.F4 && i < this.G4) {
                boolean isEmpty = this.G2.isEmpty();
                lqb lqbVar = this.y2;
                n(!isEmpty ? lqbVar.participants.participants.get(((Integer) this.G2.get(i - this.F4)).intValue()) : lqbVar.participants.participants.get(i - this.F4), false, false, view);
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
                    showDialog(new fp2(this, this.I2.linked_community_id, null, null));
                    return;
                } else {
                    if (this.h1 == 0 || (b2 = getMessagesController().b2(Long.valueOf(this.h1))) == null) {
                        return;
                    }
                    showDialog(new fp2(this, b2.linked_community_id, null, null));
                    return;
                }
            }
            if (i == this.M3) {
                if (this.y2.location instanceof ypb) {
                    vg6 vg6Var = new vg6(5);
                    long j2 = this.i1;
                    ypb ypbVar = (ypb) this.y2.location;
                    vg6Var.p0 = -j2;
                    vg6Var.K0 = ypbVar;
                    presentFragment(vg6Var);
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
                ig2 ig2Var = new ig2(bundle3);
                ig2Var.J0(this.y2);
                presentFragment(ig2Var);
                return;
            }
            if (i == this.J4) {
                presentFragment(new wv0(this.i1));
                return;
            }
            if (i == this.K4) {
                Bundle bundle4 = new Bundle();
                bundle4.putLong("chat_id", this.i1);
                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                ig2 ig2Var2 = new ig2(bundle4);
                ig2Var2.J0(this.y2);
                presentFragment(ig2Var2);
                return;
            }
            if (i == this.L4) {
                this.V0.performClick();
                return;
            }
            if (i == this.M4) {
                presentFragment(new gu0(0, this.h1));
                return;
            }
            if (i == this.N4) {
                presentFragment(new gu0(1, this.h1));
                return;
            }
            if (i == this.O4) {
                Bundle bundle5 = new Bundle();
                bundle5.putLong("chat_id", this.i1);
                bundle5.putBoolean("start_from_monetization", true);
                presentFragment(new t4b(bundle5));
                return;
            }
            if (i == this.R4) {
                Bundle bundle6 = new Bundle();
                bundle6.putLong("chat_id", this.i1);
                bundle6.putInt(TeXSymbolParser.TYPE_ATTR, 0);
                ig2 ig2Var3 = new ig2(bundle6);
                ig2Var3.J0(this.y2);
                presentFragment(ig2Var3);
                return;
            }
            if (i == this.j3) {
                presentFragment(new NotificationsSettingsActivity());
                return;
            }
            if (i == this.l3) {
                PrivacySettingsActivity privacySettingsActivity = new PrivacySettingsActivity();
                led ledVar = this.L2;
                privacySettingsActivity.d = ledVar;
                if (ledVar != null) {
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
                presentFragment(new ac6());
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
                j4h.u(getParentActivity(), rf6.M0(2131743653, null));
                return;
            }
            if (i == this.w3) {
                j4h.u(getParentActivity(), rf6.M0(2131746314, null));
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
                qe4.a();
                return;
            }
            if (i == this.C3) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, this.D0, getParentActivity());
                    String M02 = rf6.M0(2131754073, null);
                    bf bfVar2 = alertDialog$Builder2.a;
                    bfVar2.X = M02;
                    bfVar2.V = rf6.M0(R.string.AppName, null);
                    alertDialog$Builder2.j(rf6.M0(2131747363, null), new eu8(this, b4));
                    alertDialog$Builder2.g(rf6.M0(2131752532, null), null);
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
                presentFragment(new yf1(null));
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
                presentFragment(new n2b());
                return;
            }
            if (i == this.k4) {
                presentFragment(new zoe());
                return;
            }
            if (i == this.l4) {
                presentFragment(new PremiumPreviewFragment(1, "settings"));
                return;
            }
            if (i == this.m4) {
                i15.c1(false, gl0.a(this.currentAccount).b());
                return;
            }
            if (i == this.botPermissionLocation) {
                gs0 gs0Var = this.w2;
                if (gs0Var != null) {
                    gs0Var.k(!gs0Var.f(), new as8(this, view, (byte) 10));
                    return;
                }
                return;
            }
            if (i == this.botPermissionBiometry) {
                iq0 iq0Var = this.x2;
                if (iq0Var != null) {
                    boolean z2 = !iq0Var.e;
                    iq0Var.f = true;
                    iq0Var.e = z2;
                    iq0Var.i();
                    ((rre) view).setChecked(this.x2.e);
                    return;
                }
                return;
            }
            if (i == this.botPermissionEmojiStatus) {
                rre rreVar = (rre) view;
                rreVar.setChecked(!rreVar.d());
                if (this.z4 > 0) {
                    getConnectionsManager().cancelRequest(this.z4, true);
                }
                u1e u1eVar = new u1e();
                u1eVar.bot = getMessagesController().s1(this.h1);
                boolean d = rreVar.d();
                u1eVar.enabled = d;
                t8d t8dVar2 = this.z2;
                if (t8dVar2 != null) {
                    t8dVar2.bot_can_manage_emoji_status = d;
                }
                int sendRequest = getConnectionsManager().sendRequest(u1eVar, new pa7(this, r1, (byte) 16));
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
                    presentFragment(new wu1(bundle7));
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
            ox8 ox8Var = this.V6;
            if ((ox8Var == null || !ox8Var.a()) && !f2(i, view)) {
                bse bseVar = (bse) view;
                if (bseVar.d.getDrawable() != null) {
                    t3(bseVar.getImageView());
                }
            }
        }
    }

    public final void U3(CharSequence charSequence) {
        this.o6 = charSequence;
        A4();
    }

    @Override // gr5
    public final void V(boolean z, boolean z2) {
        rf5 rf5Var = this.k0;
        if (rf5Var == null) {
            return;
        }
        rf5Var.setProgress(0.0f);
    }

    public final void V1() {
        byte b = this.M1;
        float f = 0.0f;
        if (b == 1 && (!this.A5 || this.J1)) {
            this.M6 = 0.0f;
        } else if (b != 2 || (this.A5 && !this.J1)) {
            long j = this.h1;
            long j2 = zhf.h(this.currentAccount).n;
            float f2 = this.o2;
            float f3 = this.C5;
            if (j == j2) {
                this.M6 = (1.0f - f3) * f2;
            } else {
                this.M6 = f2 * f3;
            }
        } else {
            pv8 pv8Var = this.r;
            this.M6 = pv8Var == null ? 0.0f : pv8Var.getAlpha();
        }
        boolean z = this.h1 == zhf.h(this.currentAccount).n;
        if (z && this.E5) {
            this.D5 = pm.M(28.0f) * this.M6;
            pv8 pv8Var2 = this.r;
            if (pv8Var2 != null) {
                pv8Var2.setTranslationX(u2(this.Q6, this.S6));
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
        hx8 hx8Var = this.U6;
        if (hx8Var != null) {
            hx8Var.e = 1.0f - f;
            hx8Var.invalidateSelf();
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
            gx8 gx8Var = this.e;
            if (gx8Var.x) {
                int size = gx8Var.r.size();
                gx8 gx8Var2 = this.e;
                if (i < size) {
                    valueOf = gx8Var2.r.get(i);
                } else {
                    int l = os2.l(1, i, gx8Var2.r);
                    if (l >= 0 && l < this.e.s.size()) {
                        valueOf = this.e.s.get(l);
                    }
                }
            } else {
                if (!gx8Var.w.isEmpty()) {
                    i--;
                }
                if (i < 0 || i >= this.e.w.size()) {
                    int l2 = os2.l(1, i, this.e.w);
                    if (l2 >= 0 && l2 < this.e.d.size()) {
                        valueOf = this.e.d.get(l2);
                        z = false;
                        if (!(valueOf instanceof fx8)) {
                            fx8 fx8Var = (fx8) valueOf;
                            fo5 parentLayout = getParentLayout();
                            fx8Var.b.run();
                            pm.k3(parentLayout, fx8Var.c);
                        } else if (valueOf instanceof tf7) {
                            ws7.f(this.currentAccount).k(ws7.e1, this.e.I, ((tf7) valueOf).c);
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
            if (!(valueOf instanceof fx8)) {
            }
            if (z) {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void V3(int i) {
        SharedPreferences g1 = gg7.g1();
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
        lya lyaVar = this.W;
        if (lyaVar != null) {
            lyaVar.setVisibility(!this.j6 && this.p6);
        }
    }

    public final void W2() {
        TLRPC.Document e;
        c41 h;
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
                fyb fybVar = null;
                while (fybVar == null) {
                    if (i >= m.size()) {
                        return;
                    }
                    fyb fybVar2 = (fyb) m.get(i);
                    if (fybVar2 != null && fybVar2.id == this.j1) {
                        fybVar = fybVar2;
                    }
                    i++;
                }
                long j = fybVar.icon_emoji_id;
                if (j == 0 || (e = en.e(this.currentAccount, j)) == null || (h = j41.b0(this).h(e, 1, new gu8(this, (byte) 4))) == null) {
                    return;
                }
                h.j();
            }
        }
    }

    public final void W3(t8d t8dVar, ux8 ux8Var, lx8 lx8Var) {
        this.z2 = t8dVar;
        lya lyaVar = this.W;
        if (lyaVar != null) {
            lyaVar.set(t8dVar.stars_rating);
        }
        qv8 qv8Var = this.y0;
        if (qv8Var != null) {
            qv8Var.setStories(this.z2.stories);
        }
        iz8 iz8Var = this.z0;
        if (iz8Var != null) {
            iz8Var.c();
        }
        ov8 ov8Var = this.i0;
        if (ov8Var != null) {
            ov8Var.setHasStories(j3());
        }
        dv8 dv8Var = this.R;
        if (dv8Var != null) {
            dv8Var.setUserInfo(this.z2);
        }
        ux8 ux8Var2 = this.A2;
        if (ux8Var2 == null) {
            this.A2 = ux8Var;
        } else {
            ux8Var = ux8Var2;
        }
        if (ux8Var == null) {
            ux8Var = new ux8(this.currentAccount);
            this.A2 = ux8Var;
        }
        l96 l96Var = new l96(this, (byte) 25);
        if (ux8Var.c) {
            l96Var.run();
        } else {
            ux8Var.h.add(l96Var);
        }
        this.A2.b(this.z2);
        lx8 lx8Var2 = this.C2;
        if (lx8Var2 == null) {
            this.C2 = lx8Var;
        } else {
            lx8Var = lx8Var2;
        }
        boolean z = true;
        if (lx8Var == null) {
            lx8Var = lx8.c(this.currentAccount, this.z2, lx8Var);
            this.C2 = lx8Var;
            this.B2 = lx8Var != null;
        }
        byte b = 20;
        if (lx8Var != null) {
            l96 l96Var2 = new l96(this, b);
            if (lx8Var.b) {
                l96Var2.run();
            } else {
                lx8Var.h.add(l96Var2);
            }
        }
        woa woaVar = this.W0;
        if (woaVar != null) {
            nrc R2 = getMessagesController().R2(this.h1);
            if (R2 != null && !(R2 instanceof orc)) {
                z = false;
            }
            woaVar.R(20, z);
            boolean H2 = H2();
            woa woaVar2 = this.W0;
            if (H2) {
                woaVar2.T(44);
            } else {
                woaVar2.u(44);
            }
        }
    }

    @Override // ola
    public final void X() {
        nla nlaVar;
        dv8 dv8Var = this.R;
        if (dv8Var != null && (nlaVar = this.U) != null) {
            dv8Var.setNewMediaCounts(nlaVar.c);
        }
        if (this.d != null) {
            w4(false, false);
        }
        g0();
        if (this.z2 != null) {
            resumeDelayedFragmentAnimation();
        }
    }

    public final void X1(int i) {
        boolean A0 = tla.A0(this.R.getClosestTab());
        if (i == this.a7 && A0 == this.b7) {
            return;
        }
        this.a7 = i;
        this.b7 = A0;
        if (A0) {
            k61[] k61VarArr = this.L5;
            if (i > 0) {
                k61VarArr[0].i(rf6.G(i, "HideStoriesFromAlbum", new Object[0]), true, true);
                return;
            } else {
                k61VarArr[0].i(this.K5, true, true);
                return;
            }
        }
        if (i > 0 || !gg7.w1(this.currentAccount).p5()) {
            this.L5[0].i(rf6.G(i, "ArchiveStories", new Object[0]), true, true);
        } else {
            this.L5[0].i(this.J5, true, true);
        }
    }

    public final void X2(jxb jxbVar, TLObject tLObject, String str) {
        if (jxbVar == null) {
            s8d b2 = getMessagesController().b2(Long.valueOf(getUserConfig().e()));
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
            jsd jsdVar = (jsd) tLObject;
            ArrayList<TLRPC.PhotoSize> arrayList = jsdVar.photo.sizes;
            TLRPC.PhotoSize y = le4.y(arrayList, ws7.f2, false, null, false);
            TLRPC.PhotoSize y2 = le4.y(arrayList, 800, false, null, false);
            dbd z = jsdVar.photo.video_sizes.isEmpty() ? null : le4.z(1000, jsdVar.photo.video_sizes);
            r9d r9dVar = new r9d();
            b2.photo = r9dVar;
            r9dVar.photo_id = jsdVar.photo.id;
            if (y != null) {
                r9dVar.photo_small = y.location;
            }
            if (y2 != null) {
                r9dVar.photo_big = y2.location;
            }
            if (y != null && this.M2 != null) {
                le4.I(this.currentAccount);
                File M = le4.M(y, null, true, true);
                le4.I(this.currentAccount);
                le4.M(this.M2, null, true, true).renameTo(M);
                StringBuilder sb = new StringBuilder();
                sb.append(this.M2.volume_id);
                sb.append("_");
                String l = loa.l(sb, this.M2.local_id, "@50_50");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(y.location.volume_id);
                sb2.append("_");
                sq5.z().P(l, loa.l(sb2, y.location.local_id, "@50_50"), tq5.m(this.currentAccount, 1, b2));
            }
            if (z != null && str != null) {
                le4.I(this.currentAccount);
                new File(str).renameTo(le4.M(z, "mp4", true, true));
            } else if (y2 != null && this.N2 != null) {
                le4.I(this.currentAccount);
                File M2 = le4.M(y2, null, true, true);
                le4.I(this.currentAccount);
                le4.M(this.N2, null, true, true).renameTo(M2);
            }
            getMessagesController().W0(b2.id);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(b2);
            getMessagesStorage().s1(arrayList2, null, false, true);
            t8d c2 = getMessagesController().c2(this.h1);
            if (c2 != null) {
                c2.profile_photo = jsdVar.photo;
                getMessagesStorage().r2(c2, false);
            }
        }
        this.s2 = (pm.S1() || this.r2 || !this.i0.getImageReceiver().D() || pm.E1()) ? false : true;
        this.M2 = null;
        this.N2 = null;
        fc5 fc5Var = this.r0;
        fc5Var.L0 = true;
        fc5Var.O0 = this.O2;
        fc5Var.u1 = null;
        fc5Var.v1 = null;
        fc5Var.setCreateThumbFromParent(false);
        B4(true);
        Z3(false, true);
        getNotificationCenter().k(2, Integer.valueOf(gg7.A5));
        getNotificationCenter().k(ws7.l0, new Object[0]);
        getUserConfig().u(true);
    }

    public final void X3(View view, float f) {
        if (this.s2) {
            if (this.t2) {
                this.a.C0(0, ((view.getTop() - this.a.getMeasuredWidth()) - k2()) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? pm.m : 0), t43.h);
                return;
            } else {
                this.a.C0(0, view.getTop() - r2(), t43.h);
                return;
            }
        }
        boolean z = k2() > 0;
        if (z) {
            float f2 = this.T1;
            if (f2 > 0.0f && ((f2 < r2() * 0.6f || f < -1000.0f) && this.T1 > k2() * 0.6f)) {
                this.a.C0(0, (int) (this.T1 - k2()), t43.h);
                return;
            }
        }
        if (z) {
            float f3 = this.T1;
            if (f3 > 0.0f && f3 < k2() * 0.6f) {
                this.a.C0(0, (int) this.T1, t43.h);
                return;
            }
        }
        if (!z) {
            float f4 = this.T1;
            if (f4 > 0.0f && f < -1000.0f) {
                this.a.C0(0, (int) f4, t43.h);
                return;
            }
        }
        if (this.T1 > 0.0f) {
            this.a.C0(0, view.getTop() - r2(), t43.h);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:211:0x03cd, code lost:
    
        if (gd2.q0(r1, gg7.w1(r1).m4.g(r2.id, r13)) != false) goto L166;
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
        lqb lqbVar;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        jqb jqbVar;
        boolean z14;
        jqb jqbVar2;
        boolean z15;
        lqb lqbVar2;
        hr5 hr5Var;
        du8 du8Var;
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
                iqb O0 = getMessagesController().O0(Long.valueOf(this.i1));
                this.s1 = false;
                if (this.j1 == 0 && gd2.w(1, O0)) {
                    Z1(context);
                }
                if (gd2.T(O0)) {
                    if (this.t1) {
                        int i = this.currentAccount;
                        long j2 = this.j1;
                        if (!gd2.y(15, O0)) {
                            if (O0 != null && O0.forum) {
                            }
                        }
                        this.R0 = true;
                    } else if (gd2.N(O0) || (O0.megagroup && gd2.w(1, O0))) {
                        this.R0 = true;
                    }
                    if (this.y2 != null) {
                        if (gd2.w(14, O0) && this.y2.call == null) {
                            this.W0.e(15, R.drawable.msg_voicechat, (!O0.megagroup || O0.gigagroup) ? rf6.M0(2131744322, null) : rf6.M0(2131744320, null));
                            this.s1 = true;
                            if (!O0.megagroup || O0.gigagroup) {
                                z15 = false;
                                z12 = true;
                                lqbVar2 = this.y2;
                                if ((!lqbVar2.can_view_stats || lqbVar2.can_view_revenue || lqbVar2.can_view_stars_revenue || getMessagesController().S1().i(a())) && this.j1 == 0) {
                                    this.W0.e(19, R.drawable.msg_stats, rf6.M0(2131744310, null));
                                }
                                ed2 i1 = getMessagesController().i1(this.i1, false, null);
                                this.P0 = i1 == null;
                                z11 = i1 == null || z15;
                            } else {
                                z15 = true;
                            }
                        } else {
                            z15 = false;
                        }
                        z12 = false;
                        lqbVar2 = this.y2;
                        if (!lqbVar2.can_view_stats) {
                        }
                        this.W0.e(19, R.drawable.msg_stats, rf6.M0(2131744310, null));
                        ed2 i12 = getMessagesController().i1(this.i1, false, null);
                        this.P0 = i12 == null;
                        if (i12 == null) {
                        }
                    } else {
                        z11 = false;
                        z12 = false;
                    }
                    getMessagesController().S1();
                    if (O0 == null || !gd2.R(O0) || (!O0.creator && ((jqbVar2 = O0.admin_rights) == null || !jqbVar2.post_stories))) {
                        getMessagesController().S1();
                        if (O0 != null && gd2.R(O0) && (O0.creator || ((jqbVar = O0.admin_rights) != null && jqbVar.edit_stories))) {
                            this.W0.e(39, R.drawable.msg_archive, rf6.M0(2131747342, null));
                        }
                        z13 = false;
                    } else {
                        this.W0.e(39, R.drawable.msg_archive, rf6.M0(2131747342, null));
                        z13 = true;
                    }
                    if (!O0.megagroup) {
                        if (gd2.t0(O0)) {
                            this.W0.e(10, R.drawable.msg_share, rf6.M0(2131752925, null));
                            z3 = !O0.creator;
                        } else {
                            z3 = false;
                        }
                        boolean z20 = n21.a;
                        if (getMessagesController().S3()) {
                            z14 = false;
                        } else {
                            l0b.v(this.currentAccount, false).U();
                            this.W0.e(38, R.drawable.msg_gift_premium, rf6.M0(2131746167, null));
                            woa woaVar = this.W0;
                            lqb lqbVar3 = this.y2;
                            woaVar.R(38, lqbVar3 != null && lqbVar3.stargifts_available);
                            z14 = true;
                        }
                        lqb lqbVar4 = this.y2;
                        if (lqbVar4 == null || lqbVar4.linked_chat_id == 0) {
                            z6 = false;
                        } else {
                            this.W0.e(22, R.drawable.msg_discussion, rf6.M0(2131742964, null));
                            z6 = true;
                        }
                        if (this.j1 == 0) {
                            this.W0.e(14, R.drawable.msg_home, rf6.M0(2131754383, null));
                        }
                        iqb iqbVar = this.I2;
                        if (iqbVar.creator) {
                            this.W0.a(-1);
                            this.W0.e(7, R.drawable.msg_leave, rf6.M0(2131748640, null));
                            this.W0.e(45, R.drawable.msg_delete, rf6.M0(2131752355, null)).c(ave.k7, ave.j7);
                        } else if (iqbVar.left || iqbVar.kicked) {
                            z8 = z14;
                            z7 = z12;
                            z4 = z13;
                            z19 = false;
                            z5 = z11;
                        } else {
                            this.W0.e(7, R.drawable.msg_leave, rf6.M0(2131748640, null));
                        }
                        z8 = z14;
                        z7 = z12;
                        z4 = z13;
                        z19 = false;
                        z5 = z11;
                        z2 = true;
                        hr5Var = this.u0;
                        woa woaVar2 = this.W0;
                        if (hr5Var == null) {
                        }
                        if (K2()) {
                        }
                        if (this.h1 != 0) {
                            c8 e = this.W0.e(24, R.drawable.msg_report, rf6.M0(2131745760, null));
                            int i2 = ave.j7;
                            e.c(i2, i2);
                        }
                        if (z19) {
                            this.W0.e(31, R.drawable.msg_leave, rf6.M0(2131748349, null));
                        }
                        if (!this.t2) {
                        }
                        this.O0 = this.P0;
                        du8Var = this.d0;
                        if (du8Var == null) {
                        }
                        u4(z);
                        F4(z16);
                    }
                    lqb lqbVar5 = this.y2;
                    if (lqbVar5 == null || !lqbVar5.participants_hidden || gd2.N(O0)) {
                        this.D1 = true;
                        this.W0.e(17, R.drawable.msg_search, rf6.M0(2131745286, null));
                    }
                    if (this.t1) {
                        int i3 = this.currentAccount;
                        long j3 = this.j1;
                        if (j3 != 1 && gd2.e(i3, O0, gg7.w1(i3).m4.g(O0.id, j3))) {
                            this.W0.e(23, R.drawable.msg_delete, rf6.J0(1, "DeleteTopics"));
                        }
                    }
                    if (this.j1 == 0) {
                        this.W0.e(14, R.drawable.msg_home, rf6.M0(2131754383, null));
                    }
                    if (O0.creator) {
                        this.W0.a(-1);
                        this.W0.e(7, R.drawable.msg_leave, rf6.M0(2131748627, null));
                        this.W0.e(45, R.drawable.msg_delete, rf6.M0(2131751453, null)).c(ave.k7, ave.j7);
                    } else if (O0.left || O0.kicked || this.t1) {
                        z7 = z12;
                        z4 = z13;
                        z3 = false;
                        z19 = false;
                        z6 = false;
                        z8 = false;
                        z5 = z11;
                    } else {
                        this.W0.e(7, R.drawable.msg_leave, rf6.M0(2131748627, null));
                    }
                    z7 = z12;
                    z4 = z13;
                    z3 = false;
                    z19 = false;
                    z6 = false;
                    z8 = false;
                    z5 = z11;
                    z2 = true;
                    hr5Var = this.u0;
                    woa woaVar22 = this.W0;
                    if (hr5Var == null) {
                        woaVar22.e(33, R.drawable.msg_openprofile, rf6.M0(2131745065, null));
                        this.W0.e(21, R.drawable.msg_gallery, rf6.M0(2131745458, null));
                        this.W0.e(35, R.drawable.msg_delete, rf6.M0(2131751521, null));
                    } else {
                        woaVar22.e(21, R.drawable.msg_gallery, rf6.M0(2131745458, null));
                    }
                    if (K2()) {
                        this.W0.u(21);
                    }
                    if (this.h1 != 0 && !this.v2 && !this.v1) {
                        c8 e2 = this.W0.e(24, R.drawable.msg_report, rf6.M0(2131745760, null));
                        int i22 = ave.j7;
                        e2.c(i22, i22);
                    }
                    if (z19 && !this.v1) {
                        this.W0.e(31, R.drawable.msg_leave, rf6.M0(2131748349, null));
                    }
                    if (!this.t2) {
                        this.W0.u(21);
                        this.W0.u(33);
                        this.W0.T(36);
                        this.W0.u(34);
                        this.W0.u(35);
                    }
                    this.O0 = this.P0;
                    du8Var = this.d0;
                    if (du8Var == null) {
                        du8Var.J = true;
                        du8Var.o(4, z3);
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
                                    iqb O02 = getMessagesController().O0(Long.valueOf(this.i1));
                                    if (gd2.c0(O02) || gd2.n0(O02)) {
                                        z16 = false;
                                        this.d0.o(0, true);
                                    } else if (!gd2.T(O02)) {
                                        z16 = false;
                                        this.d0.o(0, true);
                                    }
                                }
                                z16 = false;
                            }
                        }
                        du8 du8Var2 = this.d0;
                        if (du8Var2.J) {
                            du8Var2.J = z16;
                            du8Var2.d();
                        }
                    } else {
                        z16 = false;
                    }
                    u4(z);
                    F4(z16);
                }
                if (this.y2 != null) {
                    if (gd2.w(14, O0) && this.y2.call == null) {
                        this.W0.e(15, R.drawable.msg_voicechat, rf6.M0(2131744320, null));
                        this.s1 = true;
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    ed2 i13 = getMessagesController().i1(this.i1, false, null);
                    this.P0 = i13 != null;
                    if (i13 != null || z10) {
                        z9 = true;
                        if (gd2.w(1, O0)) {
                            this.R0 = true;
                        }
                        if (!gd2.k0(O0) && !gd2.l0(O0) && ((lqbVar = this.y2) == null || !lqbVar.participants_hidden || gd2.N(O0))) {
                            this.D1 = true;
                            this.W0.e(17, R.drawable.msg_search, rf6.M0(2131745286, null));
                        }
                        if (this.j1 == 0) {
                            this.W0.e(14, R.drawable.msg_home, rf6.M0(2131754383, null));
                        }
                        this.W0.e(7, R.drawable.msg_leave, rf6.M0(2131751496, null));
                        z5 = z9;
                        z2 = true;
                        z3 = false;
                        z4 = false;
                    }
                }
                z9 = false;
                if (gd2.w(1, O0)) {
                }
                if (!gd2.k0(O0)) {
                    this.D1 = true;
                    this.W0.e(17, R.drawable.msg_search, rf6.M0(2131745286, null));
                }
                if (this.j1 == 0) {
                }
                this.W0.e(7, R.drawable.msg_leave, rf6.M0(2131751496, null));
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
            hr5Var = this.u0;
            woa woaVar222 = this.W0;
            if (hr5Var == null) {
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
            du8Var = this.d0;
            if (du8Var == null) {
            }
            u4(z);
            F4(z16);
        }
        s8d b2 = getMessagesController().b2(Long.valueOf(this.h1));
        if (b2 == null) {
            return;
        }
        if (iif.D(b2)) {
            if (this.v1) {
                du8 du8Var3 = this.d0;
                if (du8Var3 != null) {
                    this.R0 = !(du8Var3.I == 6);
                } else {
                    this.R0 = true;
                }
            }
            if (!this.M0) {
                this.W0.e(30, R.drawable.msg_edit, rf6.M0(2131751201, null));
                if (this.u0 != null) {
                    this.W0.e(36, R.drawable.msg_addphoto, rf6.M0(2131754385, null));
                }
            }
            this.Y0 = this.W0.e(40, R.drawable.menu_profile_colors, rf6.M0(2131746211, null));
            i4();
            if (this.v1) {
                this.a1 = this.W0.e(43, R.drawable.menu_username_change, rf6.M0(2131746151, null));
                this.Z0 = this.W0.e(42, R.drawable.msg_link2, rf6.M0(2131746210, null));
                v4();
            }
            z17 = false;
            z18 = false;
        } else {
            if (b2.bot && b2.bot_can_edit) {
                this.R0 = true;
            }
            t8d t8dVar = this.z2;
            if (t8dVar != null && t8dVar.phone_calls_available) {
                this.P0 = true;
                this.Q0 = t8dVar.video_calls_available;
            }
            if (!this.v2 && getContactsController().j0.get(Long.valueOf(this.h1)) != null) {
                if (this.H2 == null) {
                    Z1(context);
                }
                if (!TextUtils.isEmpty(b2.phone)) {
                    this.W0.e(3, R.drawable.msg_share, rf6.M0(2131744984, null));
                }
                this.W0.e(2, R.drawable.msg_block, !this.n1 ? rf6.M0(2131753647, null) : rf6.M0(2131743324, null));
                this.W0.e(4, R.drawable.msg_edit, rf6.M0(2131751205, null));
                this.W0.e(5, R.drawable.msg_delete, rf6.M0(2131751475, null));
            } else if (gg7.O2(b2)) {
                if (this.n1) {
                    this.W0.e(2, R.drawable.msg_block, rf6.M0(2131743324, null));
                }
                this.W0.e(14, R.drawable.msg_home, rf6.M0(2131754383, null));
            } else if (a() != 489000) {
                if (this.H2 == null) {
                    Z1(context);
                }
                this.W0.e(14, R.drawable.msg_home, rf6.M0(2131754383, null));
                boolean z21 = this.v2;
                woa woaVar3 = this.W0;
                if (z21) {
                    woaVar3.e(10, R.drawable.msg_share, rf6.M0(2131752925, null));
                    z17 = true;
                } else {
                    woaVar3.e(1, R.drawable.msg_addcontact, rf6.M0(2131754446, null));
                    z17 = false;
                }
                if (!TextUtils.isEmpty(b2.phone)) {
                    this.W0.e(3, R.drawable.msg_share, rf6.M0(2131744984, null));
                }
                boolean z22 = this.v2;
                woa woaVar4 = this.W0;
                if (z22) {
                    woaVar4.e(44, R.drawable.menu_privacy_policy, rf6.M0(2131752956, null));
                    boolean H2 = H2();
                    woa woaVar5 = this.W0;
                    if (H2) {
                        woaVar5.T(44);
                    } else {
                        woaVar5.u(44);
                    }
                    c8 e3 = this.W0.e(24, R.drawable.msg_report, rf6.M0(2131745760, null));
                    int i4 = ave.j7;
                    e3.c(i4, i4);
                    boolean z23 = this.n1;
                    woa woaVar6 = this.W0;
                    if (z23) {
                        woaVar6.e(2, R.drawable.msg_retry, rf6.M0(2131752938, null));
                    } else {
                        woaVar6.e(2, R.drawable.msg_block2, rf6.M0(2131751497, null)).c(i4, i4);
                    }
                } else {
                    woaVar4.e(2, R.drawable.msg_block, !this.n1 ? rf6.M0(2131753647, null) : rf6.M0(2131743324, null));
                }
                if (!iif.z(b2) && !this.v2 && this.H2 == null && !this.n1) {
                    j = this.h1;
                    if (j != 333000 && j != 777000 && j != 42777) {
                        boolean z24 = n21.a;
                        if (!b2.self || b2.bot || gg7.O2(b2) || getMessagesController().S3()) {
                            z18 = false;
                        } else {
                            l0b.v(this.currentAccount, false).U();
                            this.W0.e(38, R.drawable.msg_gift_premium, rf6.M0(2131746168, null));
                            z18 = true;
                        }
                        if (getMessagesController().r4.D0.f && !gg7.O2(b2) && !iif.C(b2.id)) {
                            this.W0.e(48, R.drawable.ic_gram, rf6.M0(2131742402, null));
                        }
                        this.W0.e(20, R.drawable.msg_secret, rf6.M0(2131744330, null));
                        woa woaVar7 = this.W0;
                        nrc R2 = getMessagesController().R2(this.h1);
                        woaVar7.R(20, R2 != null || (R2 instanceof orc));
                        if (this.z2 != null) {
                            this.W0.e(46, R.drawable.menu_share_off_24, rf6.M0(2131751351, null));
                            this.W0.e(47, R.drawable.menu_share_on_24, rf6.M0(2131751073, null));
                            t8d t8dVar2 = this.z2;
                            boolean z25 = (t8dVar2.noforwards_my_enabled || t8dVar2.noforwards_peer_enabled) ? false : true;
                            this.W0.R(46, z25);
                            this.W0.R(47, !z25);
                        }
                        if (!this.v2 && getContactsController().j0.get(Long.valueOf(this.h1)) != null) {
                            this.W0.e(14, R.drawable.msg_home, rf6.M0(2131754383, null));
                        }
                        z19 = false;
                    }
                }
                z18 = false;
                if (!this.v2) {
                    this.W0.e(14, R.drawable.msg_home, rf6.M0(2131754383, null));
                }
                z19 = false;
            }
            z17 = false;
            if (!iif.z(b2)) {
                j = this.h1;
                if (j != 333000) {
                    boolean z242 = n21.a;
                    if (b2.self) {
                    }
                    z18 = false;
                    if (getMessagesController().r4.D0.f) {
                        this.W0.e(48, R.drawable.ic_gram, rf6.M0(2131742402, null));
                    }
                    this.W0.e(20, R.drawable.msg_secret, rf6.M0(2131744330, null));
                    woa woaVar72 = this.W0;
                    nrc R22 = getMessagesController().R2(this.h1);
                    woaVar72.R(20, R22 != null || (R22 instanceof orc));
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
        hr5Var = this.u0;
        woa woaVar2222 = this.W0;
        if (hr5Var == null) {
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
        du8Var = this.d0;
        if (du8Var == null) {
        }
        u4(z);
        F4(z16);
    }

    public final void Y2(k1c k1cVar, k1c k1cVar2, dbd dbdVar, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, double d, String str) {
        if (k1cVar == null && k1cVar2 == null && dbdVar == null) {
            TLRPC.FileLocation fileLocation = photoSize.location;
            this.M2 = fileLocation;
            this.N2 = photoSize2.location;
            this.i0.n(tq5.e(fileLocation), "50_50", this.t0, null);
            if (this.S2 != -1) {
                C4();
                ww8 ww8Var = this.d;
                if (ww8Var != null) {
                    ww8Var.f();
                }
                k3(true);
            }
            fc5 fc5Var = this.r0;
            tq5 e = tq5.e(this.N2);
            this.O2 = e;
            fc5Var.A(e, tq5.e(this.M2));
            Z3(true, false);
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
            cle cleVar = new cle();
            if (k1cVar != null) {
                cleVar.file = k1cVar;
                cleVar.flags |= 1;
            }
            if (k1cVar2 != null) {
                cleVar.video = k1cVar2;
                int i = cleVar.flags;
                cleVar.video_start_ts = d;
                cleVar.flags = i | 6;
            }
            if (dbdVar != null) {
                cleVar.video_emoji_markup = dbdVar;
                cleVar.flags |= 16;
            }
            this.D6 = getConnectionsManager().sendRequest(cleVar, new pa7(this, str, (byte) 17));
        }
        this.actionBar.y().requestLayout();
    }

    public final void Y3() {
        View[] viewArr;
        xh0 baseSimpleGlass = getBaseSimpleGlass();
        this.a6 = new rx8(this.glassEngine, baseSimpleGlass);
        hn0 m = u3h.m(this.D0);
        boolean z = this.P5;
        if (z) {
            dv8 dv8Var = this.R;
            en0 en0Var = this.a6.g;
            ml3 ml3Var = dv8Var.G0;
            eka ekaVar = dv8Var.z0;
            if (ekaVar != null) {
                cn0 c = en0Var.c(ekaVar, m, false);
                c.s(pm.M(18.0f));
                c.r(pm.M(6.666f));
                ekaVar.setBlurredBackground(c);
                ekaVar.invalidate();
                if (ml3Var != null) {
                    cn0 c2 = en0Var.c(ml3Var, m, false);
                    c2.s(pm.M(24.0f));
                    c2.r(pm.M(7.0f));
                    ml3Var.setBlurredBackground(c2);
                    ml3Var.invalidate();
                }
                dv8Var.P1 = en0Var;
                dv8Var.Q1 = m;
                sja sjaVar = dv8Var.O;
                if (sjaVar != null) {
                    sjaVar.k(en0Var, m);
                }
            }
        }
        if (z && (viewArr = this.Z5) != null) {
            for (View view : viewArr) {
                cn0 c3 = this.a6.g.c(view, m, false);
                c3.r(pm.M(8.0f));
                c3.s(pm.M(22.0f));
                view.setBackground(c3);
            }
        }
        jx8 jx8Var = this.g1;
        if (jx8Var != null) {
            rx8 rx8Var = this.a6;
            int i = jx8Var.L;
            boolean z2 = jx8Var.c;
            if (rx8Var.j != i || rx8Var.k != z2) {
                rx8Var.j = i;
                rx8Var.k = z2;
                rx8Var.b();
            }
        }
        this.a6.c(this.b6);
        du8 du8Var = this.d0;
        if (du8Var != null) {
            du8Var.setGlassFactory(this.a6.c);
        }
        yz8 yz8Var = this.f0;
        if (yz8Var != null) {
            yz8Var.setGlassFactory(this.a6.c);
        }
        this.simpleActionBar.setButtonsGlass(this.a6.d);
        this.simpleActionBar.setMenuGlassStroke(false);
        baseSimpleGlass.k(this.B5, this.simpleActionBar, this.D0);
        poa poaVar = this.simpleActionBar;
        rx8 rx8Var2 = this.a6;
        en0 en0Var2 = rx8Var2.e;
        h45 h45Var = rx8Var2.f;
        poaVar.E0 = en0Var2;
        poaVar.F0 = h45Var;
        poaVar.setBackground(null);
        this.X5 = u3h.m(this.D0);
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
        hw8 hw8Var = this.B5;
        hw8Var.addView(this.S5, hw8Var.indexOfChild(this.c0), g2i.e(-1, 0, 48));
        this.glassEngine.b(this.a);
        this.R.setPagesGlassEngine(this.glassEngine);
        this.R.setOnTopPanelShiftChanged(new l96(this, (byte) 24));
        M1();
        q4();
    }

    public final void Z1(Context context) {
        int i;
        this.d1 = new x80(context, this.W0.getPopupLayout().getSwipeBack(), new ev8(this), false, 0, this.D0);
        if (this.l1 > 0 || this.h1 > 0) {
            int u0 = ave.u0(ave.h6, this.D0);
            x80 x80Var = this.d1;
            aa6 aa6Var = (aa6) x80Var.e;
            if (aa6Var != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) rf6.M0(2131753802, null));
                spannableStringBuilder.append((CharSequence) "\n\n");
                spannableStringBuilder.append((CharSequence) pm.P2(rf6.M0(2131753801, null), u0, new mz(x80Var, (byte) 9)));
                aa6Var.setText(spannableStringBuilder);
            }
        }
        t8d t8dVar = this.z2;
        if (t8dVar == null) {
            lqb lqbVar = this.y2;
            i = lqbVar != null ? lqbVar.ttl_period : 0;
        } else {
            i = t8dVar.ttl_period;
        }
        vze a = vze.a(i);
        this.w0 = a;
        this.c1 = this.W0.i(0, a, rf6.M0(2131753800, null), (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.d1.b);
        this.W0.a(-1);
        f4();
    }

    public final void Z2(TLObject tLObject, t8d t8dVar, elb elbVar, jxb jxbVar) {
        String str;
        if (loa.d(flb.b, tLObject)) {
            c41 Q = j41.b0(this).Q(R.raw.contact_check, 36, rf6.M0(2131746389, null));
            Q.j = 5000;
            Q.j();
            return;
        }
        int i = t8dVar.flags2;
        if (elbVar == null) {
            t8dVar.flags2 = i & (-33);
        } else {
            t8dVar.flags2 = i | 32;
        }
        t8dVar.birthday = elbVar;
        getMessagesStorage().r2(t8dVar, false);
        if (jxbVar == null || (str = jxbVar.text) == null || !str.startsWith("FLOOD_WAIT_")) {
            os2.v(null, 2131743292, j41.b0(this), R.raw.error, 36);
            return;
        }
        if (getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            String M0 = rf6.M0(2131746385, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = rf6.M0(2131746386, null);
            alertDialog$Builder.j(rf6.M0(2131747363, null), null);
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
            rf5 rf5Var = this.k0;
            if (z) {
                rf5Var.setAlpha(1.0f);
                this.k0.setVisibility(0);
                return;
            } else {
                rf5Var.setAlpha(0.0f);
                this.k0.setVisibility(4);
                return;
            }
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.j0 = animatorSet2;
        rf5 rf5Var2 = this.k0;
        byte b = 1;
        if (z) {
            rf5Var2.setVisibility(0);
            this.j0.playTogether(ObjectAnimator.ofFloat(this.k0, (Property<rf5, Float>) View.ALPHA, 1.0f));
        } else {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(rf5Var2, (Property<rf5, Float>) View.ALPHA, 0.0f));
        }
        this.j0.setDuration(180L);
        this.j0.addListener(new aw8(this, z, b));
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
        ox8 ox8Var = this.V6;
        if (ox8Var != null) {
            ox8Var.b(this.C2);
            this.V6.invalidate();
        } else {
            ox8 ox8Var2 = new ox8(this, this.C2);
            this.V6 = ox8Var2;
            ((FrameLayout) this.fragmentView).addView(ox8Var2, g2i.e(-1, -1, 55));
        }
    }

    public final boolean a3(boolean[] zArr, boolean z, org.telegram.ui.ActionBar.e eVar, jxb jxbVar) {
        zArr[0] = false;
        if (jxbVar == null || !"INVITE_REQUEST_SENT".equals(jxbVar.text)) {
            return true;
        }
        gg7.w1(this.currentAccount).c4.edit().putLong("dialog_join_requested_time_" + this.l1, System.currentTimeMillis()).commit();
        Activity parentActivity = getParentActivity();
        boolean z2 = gd2.T(this.I2) && !this.I2.megagroup;
        int i = wz5.s1;
        wz5.z0(parentActivity, this, j41.b0(this), z2);
        if (!z || this.X4 != -1) {
            C4();
            ww8 ww8Var = this.d;
            if (ww8Var != null) {
                ww8Var.f();
            }
        }
        if (eVar instanceof wu1) {
            ((wu1) eVar).nc(false, true);
        }
        return false;
    }

    public final void a4() {
        sy0 sy0Var;
        fy0 fy0Var;
        int i;
        int i2;
        CharSequence charSequence;
        final byte b;
        Activity parentActivity = getParentActivity();
        final t8d t8dVar = this.z2;
        if (t8dVar == null || t8dVar.stars_rating == null) {
            return;
        }
        wue wueVar = null;
        sy0 j = qp8.j(getParentActivity(), false, 1, null);
        fy0 fy0Var2 = j.z0;
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        final LimitPreviewView limitPreviewView = new LimitPreviewView(getParentActivity(), R.drawable.filled_rating_crown, 0, 0, this.D0);
        limitPreviewView.setHideNegativeValues(a() != zhf.h(this.currentAccount).e());
        limitPreviewView.setStarRating(t8dVar.stars_rating);
        limitPreviewView.setTranslationY(-pm.M(14.0f));
        linearLayout.addView(limitPreviewView, g2i.t(-1, -2, 17, 0, 20, 0, 10));
        byte b2 = 8;
        if (t8dVar.stars_my_pending_rating != null) {
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            linearLayout.addView(frameLayout, g2i.t(-1, -2, 17, 40, -12, 40, 20));
            int i3 = 2;
            TextView[] textViewArr = new aa6[2];
            final byte b3 = 0;
            int i4 = b3;
            while (true) {
                i2 = i3;
                if (i4 >= i3) {
                    break;
                }
                kk kkVar = new kk(parentActivity, wueVar, b2);
                textViewArr[i4] = kkVar;
                kkVar.setGravity(17);
                textViewArr[i4].setTextSize(1, 12.0f);
                bwe.X(textViewArr[i4], ave.s6, null);
                bwe.G(textViewArr[i4], ave.Rc, null);
                frameLayout.addView(textViewArr[i4], g2i.e(-1, -1, ws7.D1));
                textViewArr[i4].setAlpha(i4 == 0 ? 1.0f : 0.0f);
                textViewArr[i4].setScaleX(i4 == 0 ? 1.0f : 0.8f);
                textViewArr[i4].setScaleY(i4 == 0 ? 1.0f : 0.8f);
                i3 = i2;
                b2 = 8;
                i4++;
            }
            final i87 i87Var = new i87(textViewArr, (byte) 21);
            boolean z = a() == zhf.h(this.currentAccount).e();
            long j2 = t8dVar.stars_rating.stars;
            dyc dycVar = t8dVar.stars_my_pending_rating;
            fy0Var = fy0Var2;
            long j3 = (-j2) - (dycVar != null ? dycVar.stars - j2 : 0L);
            int max = Math.max(1, (t8dVar.stars_my_pending_rating_date - ConnectionsManager.getInstance(this.currentAccount).getCurrentTime()) / 86400);
            long j4 = t8dVar.stars_my_pending_rating.stars;
            long j5 = t8dVar.stars_rating.stars;
            long j6 = j4 - j5;
            if ((j5 >= 0 || z) && (!z || j3 <= 0)) {
                charSequence = " ";
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                String H = rf6.H(',', "StarRatingFuture", max);
                String H2 = rf6.H(',', "StarRatingFuturePendingPoints", (int) j6);
                CharSequence[] charSequenceArr = new CharSequence[3];
                charSequenceArr[0] = H;
                charSequenceArr[1] = "\n";
                charSequenceArr[i2] = H2;
                spannableStringBuilder.append(TextUtils.concat(charSequenceArr));
                spannableStringBuilder.append(charSequence);
                sy0Var = j;
                spannableStringBuilder.append((CharSequence) pm.I2(pm.S2(rf6.M0(2131744604, null), -1, i2, new Runnable() { // from class: vu8
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        i87 i87Var2 = i87Var;
                        t8d t8dVar2 = t8dVar;
                        LimitPreviewView limitPreviewView2 = limitPreviewView;
                        switch (b4) {
                            case 0:
                                RectF rectF = ProfileActivity.o7;
                                limitPreviewView2.d(t8dVar2.stars_rating, t8dVar2.stars_my_pending_rating);
                                i87Var2.a(Boolean.TRUE);
                                break;
                            default:
                                RectF rectF2 = ProfileActivity.o7;
                                limitPreviewView2.d(t8dVar2.stars_my_pending_rating, t8dVar2.stars_rating);
                                i87Var2.a(Boolean.FALSE);
                                break;
                        }
                    }
                }, null), true));
                b = 0;
                textViewArr[0].setOnClickListener(new View.OnClickListener() { // from class: wu8
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b4 = b;
                        i87 i87Var2 = i87Var;
                        t8d t8dVar2 = t8dVar;
                        LimitPreviewView limitPreviewView2 = limitPreviewView;
                        switch (b4) {
                            case 0:
                                RectF rectF = ProfileActivity.o7;
                                limitPreviewView2.d(t8dVar2.stars_rating, t8dVar2.stars_my_pending_rating);
                                i87Var2.a(Boolean.TRUE);
                                break;
                            default:
                                RectF rectF2 = ProfileActivity.o7;
                                limitPreviewView2.d(t8dVar2.stars_my_pending_rating, t8dVar2.stars_rating);
                                i87Var2.a(Boolean.FALSE);
                                break;
                        }
                    }
                });
                textViewArr[0].setText(spannableStringBuilder);
            } else {
                boolean z2 = z;
                bwe.X(textViewArr[0], ave.k7, null);
                if (z2) {
                    textViewArr[0].setText(pm.X2(rf6.H(',', "StarRatingLevelNegativeYou", (int) j3)));
                    sy0Var = j;
                    charSequence = " ";
                } else {
                    charSequence = " ";
                    textViewArr[0].setText(pm.X2(rf6.a0(null, null, 2131744590, nth.k(zhf.w0, a()))));
                    sy0Var = j;
                }
                b = 0;
            }
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            String H3 = rf6.H(',', "StarRatingFuturePreview1", max);
            String H4 = rf6.H(',', "StarRatingFuturePreview2", (int) j6);
            CharSequence[] charSequenceArr2 = new CharSequence[3];
            charSequenceArr2[b] = H3;
            final byte b4 = 1;
            charSequenceArr2[1] = "\n";
            charSequenceArr2[2] = H4;
            spannableStringBuilder2.append(TextUtils.concat(charSequenceArr2));
            spannableStringBuilder2.append(charSequence);
            spannableStringBuilder2.append((CharSequence) pm.I2(pm.S2(rf6.M0(2131744603, null), -1, 2, new Runnable() { // from class: vu8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b42 = b4;
                    i87 i87Var2 = i87Var;
                    t8d t8dVar2 = t8dVar;
                    LimitPreviewView limitPreviewView2 = limitPreviewView;
                    switch (b42) {
                        case 0:
                            RectF rectF = ProfileActivity.o7;
                            limitPreviewView2.d(t8dVar2.stars_rating, t8dVar2.stars_my_pending_rating);
                            i87Var2.a(Boolean.TRUE);
                            break;
                        default:
                            RectF rectF2 = ProfileActivity.o7;
                            limitPreviewView2.d(t8dVar2.stars_my_pending_rating, t8dVar2.stars_rating);
                            i87Var2.a(Boolean.FALSE);
                            break;
                    }
                }
            }, null), true));
            textViewArr[1].setOnClickListener(new View.OnClickListener() { // from class: wu8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b4;
                    i87 i87Var2 = i87Var;
                    t8d t8dVar2 = t8dVar;
                    LimitPreviewView limitPreviewView2 = limitPreviewView;
                    switch (b42) {
                        case 0:
                            RectF rectF = ProfileActivity.o7;
                            limitPreviewView2.d(t8dVar2.stars_rating, t8dVar2.stars_my_pending_rating);
                            i87Var2.a(Boolean.TRUE);
                            break;
                        default:
                            RectF rectF2 = ProfileActivity.o7;
                            limitPreviewView2.d(t8dVar2.stars_my_pending_rating, t8dVar2.stars_rating);
                            i87Var2.a(Boolean.FALSE);
                            break;
                    }
                }
            });
            textViewArr[1].setText(spannableStringBuilder2);
        } else {
            sy0Var = j;
            fy0Var = fy0Var2;
        }
        TextView textView = new TextView(parentActivity);
        textView.setTypeface(pm.o());
        textView.setGravity(17);
        textView.setText(rf6.M0(2131744585, null));
        textView.setTextSize(1, 20.0f);
        int i5 = ave.A6;
        bwe.X(textView, i5, this.D0);
        linearLayout.addView(textView, g2i.t(-1, -2, 17, 20, 0, 20, 6));
        TextView textView2 = new TextView(parentActivity);
        textView2.setGravity(17);
        if (t8dVar.id == zhf.h(this.currentAccount).e()) {
            textView2.setText(pm.X2(rf6.M0(2131744586, null)));
            i = 1;
        } else {
            i = 1;
            dd8.p(null, null, 2131744616, new Object[]{nth.k(zhf.w0, a())}, textView2);
        }
        textView2.setTextSize(i, 14.0f);
        bwe.X(textView2, i5, this.D0);
        linearLayout.addView(textView2, g2i.t(-1, -2, 17, 20, 0, 20, 12));
        hq8 hq8Var = new hq8(parentActivity, this.D0);
        hq8Var.a.l(rf6.M0(2131744584, null), false);
        String M0 = rf6.M0(2131744619, null);
        int i6 = ave.xi;
        hq8Var.b.setText(rf6.V(null, null, 2131744615, c2(M0, i6, this.D0)));
        hq8Var.d.setVisibility(8);
        ImageView imageView = hq8Var.c;
        imageView.setImageResource(R.drawable.menu_gift);
        wue wueVar2 = this.D0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        bwe.s(imageView, i5, wueVar2, mode);
        linearLayout.addView(hq8Var, g2i.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
        hq8 hq8Var2 = new hq8(parentActivity, this.D0);
        hq8Var2.a.l(rf6.M0(2131744583, null), false);
        hq8Var2.b.setText(rf6.V(null, null, 2131744614, c2(rf6.M0(2131744619, null), i6, this.D0)));
        hq8Var2.d.setVisibility(8);
        ImageView imageView2 = hq8Var2.c;
        imageView2.setImageResource(R.drawable.menu_stars_gift);
        bwe.s(imageView2, i5, this.D0, mode);
        linearLayout.addView(hq8Var2, g2i.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
        hq8 hq8Var3 = new hq8(parentActivity, this.D0);
        hq8Var3.a.l(rf6.M0(2131744582, null), false);
        String M02 = rf6.M0(2131744617, null);
        int f = ave.I.o() ? en2.f(0.25f, ave.u0(ave.g6, this.D0), -16777216) : ave.u0(ave.s6, this.D0);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(M02);
        cw8 cw8Var = new cw8(9);
        cw8Var.w = M02;
        if (cw8Var.c != null) {
            cw8Var.c = null;
            cw8Var.a();
        }
        cw8Var.f = f;
        cw8Var.n = false;
        spannableStringBuilder3.setSpan(cw8Var, 0, spannableStringBuilder3.length(), 0);
        hq8Var3.b.setText(rf6.V(null, null, 2131744613, spannableStringBuilder3));
        hq8Var3.d.setVisibility(8);
        ImageView imageView3 = hq8Var3.c;
        imageView3.setImageResource(R.drawable.menu_refund);
        bwe.s(imageView3, i5, this.D0, mode);
        linearLayout.addView(hq8Var3, g2i.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
        k61 k61Var = new k61(this.D0, parentActivity, true);
        k61Var.setOnClickListener(new s00(fy0Var, (byte) 1));
        k61Var.i(zxa.l2(rf6.M0(2131743301, null)), false, true);
        linearLayout.addView(k61Var, g2i.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
        sy0 sy0Var2 = sy0Var;
        sy0Var2.Q = linearLayout;
        sy0Var2.show();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.g6));
        hashSet.add(Integer.valueOf(ave.t6));
        hashSet.add(Integer.valueOf(ave.Y6));
        hashSet.add(Integer.valueOf(ave.Z6));
        hashSet.add(Integer.valueOf(ave.F6));
        hashSet.add(Integer.valueOf(ave.E6));
        hashSet.add(Integer.valueOf(ave.D6));
        hashSet.add(Integer.valueOf(ave.qj));
        hashSet.add(Integer.valueOf(ave.pj));
        hashSet.add(Integer.valueOf(ave.oj));
        hashSet.add(Integer.valueOf(ave.O7));
        hashSet.add(Integer.valueOf(ave.N7));
        hashSet.add(Integer.valueOf(ave.M7));
        hashSet.add(Integer.valueOf(ave.L7));
        hashSet.add(Integer.valueOf(ave.K7));
        hashSet.add(Integer.valueOf(ave.J7));
        hashSet.add(Integer.valueOf(ave.I7));
        hashSet.add(Integer.valueOf(ave.D7));
        hashSet.add(Integer.valueOf(ave.di));
        hashSet.add(Integer.valueOf(ave.C6));
        hashSet.add(Integer.valueOf(ave.c6));
        hashSet.add(Integer.valueOf(ave.b8));
        hashSet.add(Integer.valueOf(ave.ki));
        hashSet.add(Integer.valueOf(ave.ei));
        hashSet.add(Integer.valueOf(ave.ad));
        hashSet.add(Integer.valueOf(ave.Z7));
    }

    public final void b2(Context context) {
        poa poaVar = this.simpleActionBar;
        if (poaVar != null) {
            pm.F2(poaVar);
        }
        zv8 zv8Var = new zv8(this, context, this.D0);
        this.simpleActionBar = zv8Var;
        zv8Var.setTitlesAlpha(0.0f);
        if (!this.A5 && !this.M0 && this.M1 != 0 && this.P1 && !this.Q1) {
            this.simpleActionBar.setAlpha(0.0f);
        }
        this.simpleActionBar.setOccupyStatusBar(this.actionBar.getOccupyStatusBar());
        this.simpleActionBar.setMenuOverlayProvider(new qh0(this, (byte) 5));
        boolean z = this.M0;
        poa poaVar2 = this.simpleActionBar;
        if (z) {
            poaVar2.setBackButtonImage(R.drawable.outline_header_qr_24);
            this.simpleActionBar.setBackButtonContentDescription(rf6.M0(2131746031, null));
        } else {
            poaVar2.setBackButtonImage(R.drawable.ic_ab_back);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new po8(this, (byte) 8));
        if (this.M0) {
            return;
        }
        View backButton = this.simpleActionBar.getBackButton();
        backButton.setOnLongClickListener(new u0(this, backButton, (byte) 9));
    }

    public final void b3(s8d s8dVar, String str, boolean z, boolean z2) {
        sqe.c(getParentActivity(), this.currentAccount, a(), s8dVar, str, z, z2, this.D0);
    }

    public final void b4() {
        Long l;
        if (this.f6 != null) {
            return;
        }
        h5a[] h5aVarArr = new h5a[1];
        Rect rect = pm.Q;
        ts1 ts1Var = this.f;
        if (ts1Var != null) {
            Drawable rightDrawable = ts1Var.getRightDrawable();
            ts1 ts1Var2 = this.f;
            if (rightDrawable == null) {
                rect.set(ts1Var2.getWidth() - 1, (this.f.getHeight() / 2) - 1, this.f.getWidth() + 1, (this.f.getHeight() / 2) + 1);
            } else {
                rect.set(ts1Var2.getRightDrawable().getBounds());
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
        int b = o3i.b(centerX - (min / 2), 0, point.x - min);
        uv8 uv8Var = new uv8(this, this, getParentActivity(), Integer.valueOf(Math.max(0, centerX - b)), this.I2 == null ? 0 : 9, this.D0, i, h5aVarArr);
        s8d b2 = getMessagesController().b2(Long.valueOf(this.h1));
        if (b2 != null) {
            uv8Var.setExpireDateHint(nth.g(b2.emoji_status));
        }
        Long l2 = this.I;
        if (l2 != null) {
            uv8Var.setSelected(l2);
        } else {
            cn cnVar = this.J;
            if (cnVar != null) {
                Drawable drawable = cnVar.f[0];
                if (drawable instanceof en) {
                    l = Long.valueOf(((en) drawable).h());
                    uv8Var.setSelected(l);
                }
            }
            l = null;
            uv8Var.setSelected(l);
        }
        uv8Var.setSaveState(3);
        uv8Var.x(this.J, this.f);
        vv8 vv8Var = new vv8(this, uv8Var);
        this.f6 = vv8Var;
        h5aVarArr[0] = vv8Var;
        int[] iArr = new int[2];
        ts1 ts1Var3 = this.f;
        if (ts1Var3 != null) {
            ts1Var3.getLocationOnScreen(iArr);
        }
        h5aVarArr[0].showAsDropDown(this.fragmentView, b, M, 51);
        h5aVarArr[0].a();
    }

    public final /* synthetic */ void c3() {
        gg7.w1(this.currentAccount).k0(null);
        this.Y.I(0);
        this.Z.I(0);
    }

    public final void c4() {
        int i = 0;
        this.R.z0.setReordering(false);
        dv8 dv8Var = this.R;
        eka ekaVar = dv8Var.z0;
        if (dv8Var.k1 != null && ekaVar != null) {
            boolean q0 = dv8Var.q0();
            ArrayList arrayList = new ArrayList();
            ArrayList<Integer> tabIds = ekaVar.getTabIds();
            int size = tabIds.size();
            while (i < size) {
                Integer num = tabIds.get(i);
                i++;
                lqc a0 = tla.a0(num.intValue(), q0);
                if (a0 != null) {
                    arrayList.add(a0);
                }
            }
        }
        this.R.T1(true);
        this.N5.animate().translationY(pm.M(69.0f)).setDuration(180L).setInterpolator(t43.h).withEndAction(new l96(this, (byte) 18)).start();
        j41.b0(this).Q(R.raw.contact_check, 36, "Tab order changed.").j();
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
        fo5 fo5Var;
        fo5 fo5Var2;
        LaunchActivity launchActivity;
        uu1 uu1Var;
        e14 e14Var;
        org.telegram.ui.ActionBar.e lastFragment = this.parentLayout.getLastFragment();
        if ((lastFragment instanceof wu1) && (uu1Var = ((wu1) lastFragment).Na) != null && (e14Var = uu1Var.f) != null && (e14Var == null || e14Var.h() == null)) {
            this.D0 = lastFragment.getResourceProvider();
        }
        t30 t30Var = new t30(this, context, this.D0, (byte) 6);
        boolean z = true;
        t30Var.setForceSkipTouches(true);
        t30Var.setBackgroundColor(0);
        t30Var.K(this.B6 != null ? 553648127 : ave.u0(ave.Z7, this.D0), false);
        int i = ave.p8;
        t30Var.L(ave.u0(i, this.D0), false);
        t30Var.L(ave.u0(i, this.D0), true);
        t30Var.setCastShadows(false);
        t30Var.setAddToContainer(false);
        t30Var.setClipContent(true);
        if (!this.M0 && (((fo5Var = this.parentLayout) == null || !((ActionBarLayout) fo5Var).b) && ((pm.S1() || this.inBubbleMode) && (!pm.S1() || this.inBubbleMode || (fo5Var2 = this.parentLayout) == null || (launchActivity = LaunchActivity.N1) == null || fo5Var2 != launchActivity.u0)))) {
            z = false;
        }
        t30Var.setOccupyStatusBar(z);
        if (!this.M0) {
            t30Var.setBackButtonDrawable(new ze0(false));
            t30Var.getBackButton().setTranslationX(pm.M(2.0f));
            ImageView backButton = t30Var.getBackButton();
            backButton.setOnLongClickListener(new u0(this, backButton, (byte) 8));
            return t30Var;
        }
        t30Var.setBackButtonDrawable(new ze0(false));
        t30Var.getBackButton().setTranslationX(pm.M(2.0f));
        t30Var.e.setContentDescription(rf6.M0(2131746031, null));
        t30Var.e.setImageResource(R.drawable.outline_header_qr_24);
        t30Var.e.setColorFilter(ave.u0(i, this.D0), PorterDuff.Mode.SRC_IN);
        t30Var.e.setOnClickListener(new ju8(this, (byte) 5));
        return t30Var;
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
        t8d t8dVar;
        lqb lqbVar;
        ?? r12;
        TLRPC.Document document;
        int i2;
        Object obj;
        wue wueVar;
        int i3;
        ?? r5;
        int i4;
        t8d t8dVar2;
        rsb rsbVar;
        uu1 uu1Var;
        e14 e14Var;
        ave.V(context);
        ?? r0 = 0;
        ave.H(context, false);
        org.telegram.ui.ActionBar.e lastFragment = this.parentLayout.getLastFragment();
        if ((lastFragment instanceof wu1) && (uu1Var = ((wu1) lastFragment).Na) != null && (e14Var = uu1Var.f) != null && (e14Var == null || e14Var.h() == null)) {
            this.D0 = lastFragment.getResourceProvider();
        }
        this.X1 = 0;
        this.Y1 = 1.0f;
        this.a2 = false;
        this.hasOwnBackground = true;
        this.T1 = r2();
        this.actionBar.setActionBarMenuOnItemClick(new fw8(this, context));
        dv8 dv8Var = this.R;
        if (dv8Var != null) {
            dv8Var.S0();
        }
        long j = this.l1;
        if (j == 0) {
            j = this.h1;
            if (j == 0) {
                j = -this.i1;
            }
        }
        this.fragmentView = new hw8(this, context);
        xrf xrfVar = new xrf(this.fragmentView);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        en0 en0Var = this.g7;
        en0Var.e(xrfVar, viewGroup);
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        if (this.v1) {
            this.H5 = new FrameLayout(context);
            this.I5 = new FrameLayout[2];
            this.L5 = new k61[2];
            this.Z5 = new yi8[2];
            int i5 = 0;
            for (int i6 = 2; i5 < i6; i6 = 2) {
                yi8[] yi8VarArr = this.Z5;
                yi8 yi8Var = new yi8(context);
                yi8VarArr[i5] = yi8Var;
                cn0 b = getBaseSimpleGlass().c.b(yi8Var, new vm0(ave.X5, this.D0));
                b.r(pm.M(8.0f));
                b.s(pm.M(22.0f));
                yi8Var.setBackground(b);
                this.I5[i5] = new FrameLayout(context);
                this.L5[i5] = new k61(context, this.D0);
                this.L5[i5].setRoundRadius(pm.M(19.0f));
                this.L5[i5].setUseWrapContent(true);
                this.L5[i5].setPadding(pm.M(16.0f), r0, pm.M(16.0f), r0);
                if (i5 == 0) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
                    this.J5 = spannableStringBuilder;
                    spannableStringBuilder.setSpan(new fn2(R.drawable.filled_premium_camera), r0, 1, 33);
                    this.J5.append((CharSequence) "  ").append((CharSequence) rf6.L0(2131744227));
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("c");
                    this.K5 = spannableStringBuilder2;
                    spannableStringBuilder2.setSpan(new fn2(R.drawable.filled_add_album), r0, 1, 33);
                    this.K5.append((CharSequence) "  ").append((CharSequence) rf6.L0(2131744222));
                    this.L5[i5].h(this.J5, r0);
                } else {
                    this.L5[i5].h(rf6.L0(2131743900), r0);
                }
                yi8Var.setOnClickListener(new v0(this, i5, (byte) 21));
                u8i.b(yi8Var, 0.02f, 1.2f);
                this.L5[i5].setStateListAnimator(null);
                yi8Var.addView(this.L5[i5], g2i.e(-2, -1, 17));
                this.I5[i5].addView(yi8Var, g2i.e(-2, 60, 1));
                this.H5.addView(this.I5[i5], g2i.e(-1, -1, 87));
                if (i5 == 1 || !getMessagesController().p5()) {
                    M3(this.I5[i5], 1.0f);
                }
                i5++;
                r0 = 0;
            }
        }
        lqb lqbVar2 = this.y2;
        ArrayList arrayList = (lqbVar2 == null || (rsbVar = lqbVar2.participants) == null || rsbVar.participants.size() <= 5) ? null : this.G2;
        if (this.A1) {
            i = 6;
        } else if (!this.w1 || (((t8dVar = this.z2) == null || t8dVar.stargifts_count <= 0) && ((lqbVar = this.y2) == null || lqbVar.stargifts_count <= 0))) {
            i = this.u1 ? 10 : arrayList != null ? 7 : -1;
        } else {
            this.z1 = true;
            i = 14;
        }
        b2(context);
        long j2 = j;
        nla nlaVar = this.U;
        t8d t8dVar3 = this.z2;
        dv8 dv8Var2 = new dv8(this, context, j2, nlaVar, t8dVar3 != null ? t8dVar3.common_chats_count : 0, this.G2, this.y2, t8dVar3, i, this.B1, this, this, this.D0, getBaseSimpleGlass().c);
        this.R = dv8Var2;
        dv8Var2.setLayoutParams(new dc9(-1, -1));
        byte b2 = 4;
        byte b3 = 3;
        if (this.h1 == 0 || this.u0 == null || this.v1) {
            this.f0 = new yz8(context);
            kx8 kx8Var = new kx8(context);
            this.g0 = kx8Var;
            this.f0.setTrailingView(kx8Var);
            rx8 rx8Var = this.a6;
            if (rx8Var != null) {
                this.f0.setGlassFactory(rx8Var.c);
            }
            this.g0.setOnClickListener(new ju8(this, b3));
            this.f0.setColor(this.B6);
            t8d t8dVar4 = this.z2;
            if (t8dVar4 != null && (document = t8dVar4.saved_music) != null) {
                this.f0.setMusicDocument(document);
            }
            this.f0.setOnClickListener(new ju8(this, b2));
            this.d0 = new du8(context, pm.M(74.0f));
            K3();
            r12 = 0;
            y4(false);
            this.d0.setOnActionClickListener(new eu8(this, b2));
        } else {
            r12 = 0;
        }
        voa E = this.simpleActionBar.E();
        if (this.h1 == getUserConfig().n && !this.v1 && uv2.r(this.currentAccount).v(7) == null) {
            uv2.r(this.currentAccount).C();
        }
        byte b4 = 20;
        if (this.u0 != null && !this.v1) {
            woa a = E.a(32, R.drawable.outline_header_search);
            a.N();
            a.L(new n30(this, b4));
            this.X0 = a;
            a.setContentDescription(rf6.L0(2131745288));
            this.X0.setSearchFieldHint(rf6.L0(2131745288));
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
        woa a2 = E.a(16, R.drawable.profile_video);
        this.U0 = a2;
        a2.setContentDescription(rf6.L0(2131743024));
        if (this.i1 != 0) {
            this.T0 = E.a(15, R.drawable.msg_voicechat2);
            boolean W = gd2.W(this.I2);
            woa woaVar = this.T0;
            if (W) {
                woaVar.setContentDescription(rf6.L0(2131742855));
            } else {
                woaVar.setContentDescription(rf6.L0(2131742714));
            }
        } else {
            woa a3 = E.a(15, R.drawable.call);
            this.T0 = a3;
            a3.setContentDescription(rf6.L0(2131752577));
        }
        if (this.v1) {
            woa a4 = E.a(41, R.drawable.group_edit_profile);
            this.V0 = a4;
            a4.setContentDescription(rf6.L0(2131751258));
        } else {
            woa a5 = E.a(12, R.drawable.group_edit_profile);
            this.V0 = a5;
            a5.setContentDescription(rf6.L0(2131751258));
        }
        woa a6 = E.a(10, R.drawable.ic_ab_other);
        this.W0 = a6;
        a6.setSubMenuDelegate(new ev8(this));
        ImageView imageView = new ImageView(context);
        this.b1 = imageView;
        bwe.s(imageView, ave.p8, this.D0, PorterDuff.Mode.MULTIPLY);
        pm.V3(0.8f, this.b1, r12, r12);
        this.b1.setImageResource(R.drawable.msg_mini_autodelete_timer);
        this.W0.addView(this.b1, g2i.d(12, 12.0f, 19, 8.0f, 2.0f, 0.0f, 0.0f));
        this.W0.setContentDescription(rf6.L0(2131754834));
        this.W0.M(en0Var, u3h.h(this.resourceProvider));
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
        this.d = new ww8(this, context);
        this.e = new gx8(this, context);
        nd0 nd0Var = new nd0();
        this.t0 = nd0Var;
        nd0Var.p = 2.3809524f;
        nd0Var.l = true;
        this.fragmentView.setWillNotDraw(r12);
        hw8 hw8Var = (hw8) this.fragmentView;
        this.B5 = hw8Var;
        hw8Var.setClipChildren(r12);
        fv8 fv8Var = new fv8(this, context, this.D0);
        this.a = fv8Var;
        fv8Var.setLegacySections(r12);
        this.a.z1();
        fv8 fv8Var2 = this.a;
        fv8Var2.getClass();
        fv8Var2.setSectionsOverscanTop(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + pm.m);
        this.a.setVerticalScrollBarEnabled(r12);
        iqf iqfVar = new iqf(this.a, (ViewGroup) this.fragmentView, new dg5(this, (byte) 1));
        iqfVar.h = true;
        hv8 hv8Var = new hv8(this);
        this.a.setItemAnimator(hv8Var);
        hv8Var.e = (short) 320;
        hv8Var.d = (short) 320;
        hv8Var.c = (short) 320;
        hv8Var.m = r12;
        hv8Var.C = r12;
        t43 t43Var = t43.h;
        hv8Var.o(t43Var);
        this.a.setClipToPadding(r12);
        this.a.setClipChildren(r12);
        this.a.setHideIfEmpty(r12);
        iv8 iv8Var = new iv8(this);
        this.c = iv8Var;
        iv8Var.i1(1);
        iv8 iv8Var2 = this.c;
        iv8Var2.r = r12;
        this.a.setLayoutManager(iv8Var2);
        this.a.setGlowColor(r12);
        this.a.setAdapter(this.d);
        frameLayout.addView(this.a, g2i.e(-1, -1, 51));
        this.a.setOnItemClickListener(new wt0((Object) this, (Object) context, j2, (byte) 6));
        this.a.setOnItemLongClickListener(new kv8(this, context));
        if (this.u1 || this.w1 || this.A1) {
            C4();
            T();
            this.H6 = true;
            this.F6 = this.V4;
            this.G6 = r12;
        }
        if (this.X0 != null) {
            rb9 rb9Var = new rb9(context);
            this.b = rb9Var;
            rb9Var.setVerticalScrollBarEnabled(r12);
            this.b.setLayoutManager(new l86(1, r12));
            bwe.H(this.b, ave.Y7, this.D0);
            this.b.setAdapter(this.e);
            wueVar = null;
            this.b.setItemAnimator(null);
            this.b.setVisibility(8);
            this.b.setLayoutAnimation(null);
            bwe.h(ave.X5, this.D0, this.b);
            frameLayout.addView(this.b, g2i.e(-1, -1, 51));
            this.b.setOnItemClickListener(new si4(this, (byte) 28));
            this.b.setOnItemLongClickListener(new eu8(this, (byte) 5));
            this.b.setOnScrollListener(new lv8(this, r12));
            this.b.x1(1, true);
            r5b r5bVar = new r5b(context);
            this.S = r5bVar;
            r5bVar.setAnimateLayoutChange(true);
            this.S.e.setVisibility(8);
            this.S.setVisibility(8);
            frameLayout.addView(this.S);
            this.e.H();
        } else {
            wueVar = null;
        }
        if (this.H1 != 0) {
            i3 = i2;
            iqb O0 = getMessagesController().O0(Long.valueOf(this.H1));
            if (this.K2 == null) {
                v2e v2eVar = new v2e();
                v2eVar.channel = gg7.k1(O0);
                v2eVar.participant = getMessagesController().n1(this.h1);
                getConnectionsManager().sendRequest(v2eVar, new qu8(this, b2));
            }
            yi8 yi8Var2 = new yi8(context, (byte) 3);
            yi8Var2.setWillNotDraw(r12);
            yi8Var2.setPadding(r12, r12, r12, pm.n);
            frameLayout.addView(yi8Var2, g2i.a(-1.0f, (pm.n / pm.p) + 51.0f, 83));
            yi8Var2.setOnClickListener(new su8(this, O0, r12));
            TextView textView = new TextView(context);
            bwe.X(textView, ave.j7, this.D0);
            textView.setTextSize(1, 15.0f);
            textView.setGravity(17);
            textView.setTypeface(pm.o());
            textView.setText(rf6.L0(2131753682));
            yi8Var2.addView(textView, g2i.d(-2, -2.0f, 17, 0.0f, 1.0f, 0.0f, 0.0f));
            this.a.setPadding(r12, r2(), r12, pm.M(48.0f));
            this.a.setBottomGlowOffset(pm.M(48.0f));
        } else {
            i3 = i2;
            this.a.setPadding(r12, r2(), r12, r12);
        }
        jx8 jx8Var = new jx8(this, context);
        this.g1 = jx8Var;
        jx8Var.a(this.B6, r12);
        this.g1.setBackgroundColor(getThemedColor(ave.U6));
        frameLayout.addView(this.g1);
        no noVar = new no(context);
        this.h0 = noVar;
        noVar.setPivotX(pm.M(30.0f));
        this.h0.setPivotY(pm.M(30.0f));
        this.b0 = new ju5((byte) 19, context, this);
        this.c0 = new o2a((byte) 26, context, (Object) this);
        ImageReceiver imageReceiver = new ImageReceiver(this.c0);
        this.G5 = imageReceiver;
        imageReceiver.o0(pm.M(11.0f));
        pm.V3(1.0f, this.c0, true, r12);
        this.c0.setClipChildren(r12);
        frameLayout.addView(this.c0, g2i.d(-1, -1.0f, 8388611, 0.0f, 0.0f, 0.0f, 0.0f));
        this.b0.setPivotX(0.0f);
        this.b0.setPivotY(0.0f);
        mz8 mz8Var = new mz8(context);
        this.x0 = mz8Var;
        mz8Var.setClipChildren(r12);
        this.b0.setClipChildren(r12);
        this.x0.addView(this.b0, g2i.e(100, 100, 51));
        this.c0.addView(this.x0, g2i.c(-1.0f, -1));
        ov8 ov8Var = new ov8(context);
        this.i0 = ov8Var;
        ov8Var.v(k2());
        this.i0.getImageReceiver().A0 = true;
        this.i0.setRoundRadiusForExpand(C2());
        this.i0.setPivotX(0.0f);
        this.i0.setPivotY(0.0f);
        this.b0.addView(this.i0, g2i.c(-1.0f, -1));
        this.i0.setOnClickListener(new ju8(this, (byte) 10));
        this.i0.setHasStories(j3());
        this.i0.setOnLongClickListener(new lu(this, (byte) 12));
        rf5 rf5Var = new rf5(this, context);
        this.k0 = rf5Var;
        rf5Var.setSize(pm.M(26.0f));
        this.k0.setProgressColor(-1);
        this.k0.setNoProgress(r12);
        this.b0.addView(this.k0, g2i.c(-1.0f, -1));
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
        vze vzeVar = new vze(context, wueVar);
        this.p0 = vzeVar;
        imageView4.setImageDrawable(vzeVar);
        this.l0.setTranslationY(-1.0f);
        frameLayout.addView(this.l0, g2i.e(34, 34, 51));
        ImageView imageView5 = new ImageView(context);
        this.m0 = imageView5;
        imageView5.setScaleType(scaleType);
        this.m0.setAlpha(0.0f);
        this.m0.setImageDrawable(new om0());
        frameLayout.addView(this.m0, g2i.e(16, 16, 51));
        ImageView imageView6 = new ImageView(context);
        this.n0 = imageView6;
        imageView6.setImageResource(R.drawable.star_small_outline);
        bwe.s(this.n0, ave.m8, this.D0, PorterDuff.Mode.SRC_IN);
        this.n0.setAlpha(0.0f);
        this.n0.setScaleY(0.0f);
        this.n0.setScaleX(0.0f);
        frameLayout.addView(this.n0, g2i.e(20, 20, 51));
        ImageView imageView7 = new ImageView(context);
        this.o0 = imageView7;
        imageView7.setImageResource(R.drawable.star_small_inner);
        this.o0.setAlpha(0.0f);
        this.o0.setScaleY(0.0f);
        this.o0.setScaleX(0.0f);
        frameLayout.addView(this.o0, g2i.e(20, 20, 51));
        E4();
        Z3(r12, r12);
        fc5 fc5Var = this.r0;
        if (fc5Var != null) {
            fc5Var.K();
        }
        wx8 wx8Var = this.q0;
        if (wx8Var != null) {
            wx8Var.c();
        }
        this.Q = new xw8(this, context);
        wx8 wx8Var2 = new wx8(context);
        this.q0 = wx8Var2;
        wx8Var2.setSize(k2());
        long j3 = this.h1;
        if (j3 == 0) {
            j3 = -this.i1;
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        long j4 = j3;
        fv8 fv8Var3 = this.a;
        ov8 ov8Var2 = this.i0;
        getClassGuid();
        this.r0 = new fc5(this, context, j4, aVar, fv8Var3, ov8Var2, this.Q, this.q0);
        if (this.h1 != getUserConfig().n && (t8dVar2 = this.z2) != null) {
            this.C5 = t8dVar2.profile_photo == null ? 0.0f : 1.0f;
        }
        if (!this.t1) {
            this.r0.setChatInfo(this.y2);
        }
        this.c0.addView(this.r0);
        this.c0.addView(this.q0, g2i.c(138.0f, -1));
        this.c0.addView(this.Q);
        du8 du8Var = this.d0;
        if (du8Var != null) {
            this.c0.addView(du8Var, g2i.c(-1.0f, -1));
        }
        yz8 yz8Var = this.f0;
        if (yz8Var != null) {
            this.c0.addView(yz8Var, g2i.c(-1.0f, -1));
            this.c0.addView(this.g0, g2i.c(-1.0f, -1));
        }
        this.i0.setAvatarsViewPager(this.r0);
        yw8 yw8Var = new yw8(this, context);
        this.s0 = yw8Var;
        this.c0.addView(yw8Var, g2i.c(-1.0f, -1));
        frameLayout.addView(this.actionBar);
        ts1 ts1Var = new ts1((byte) 3, context, this);
        this.f = ts1Var;
        ts1Var.setTextColor(getThemedColor(ave.ei));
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
        this.c0.addView(this.f, g2i.d(-2, -2.0f, 51, 109.0f, -6.0f, 0.0f, 0.0f));
        pv8 pv8Var = new pv8(this, context);
        this.r = pv8Var;
        pv8Var.setEllipsizeByGradient(true);
        this.r.setTextColor(N1(getThemedColor(ave.v8), null));
        this.r.setTextSizePx(pm.M(13.5f));
        this.r.setGravity(3);
        this.r.setPivotX(pm.M(8.0f));
        this.r.setPivotY(pm.M(8.0f));
        this.r.setPadding(pm.M(4.0f), pm.M(2.0f), pm.M(4.0f), pm.M(2.0f));
        this.r.setFocusable(true);
        this.c0.addView(this.r, g2i.d(-2, -2.0f, 51, 105.0f, -2.0f, 4.0f, 0.0f));
        V1();
        this.c0.addView(this.h0);
        lya lyaVar = new lya(context);
        this.W = lyaVar;
        lyaVar.setLayoutParams(g2i.d(32, 32.0f, 3, 103.0f, -2.0f, 0.0f, 0.0f));
        this.W.setResourcesProvider(this.D0);
        W1();
        this.W.setDelegate(new eu8(this, (byte) 8));
        this.W.setOnClickListener(new ju8(this, (byte) 11));
        t8d t8dVar5 = this.z2;
        if (t8dVar5 != null) {
            this.W.set(t8dVar5.stars_rating);
        }
        this.c0.addView(this.W);
        this.y0 = new qv8(this, context, this.currentAccount, a(), this.t1, this.b0, this.i0, this.D0, context);
        F4(r12);
        t8d t8dVar6 = this.z2;
        if (t8dVar6 != null) {
            this.y0.setStories(t8dVar6.stories);
        } else {
            lqb lqbVar3 = this.y2;
            if (lqbVar3 != null) {
                this.y0.setStories(lqbVar3.stories);
            }
        }
        ov8 ov8Var3 = this.i0;
        if (ov8Var3 != null) {
            ov8Var3.setHasStories(j3());
        }
        this.c0.addView(this.y0, g2i.c(-1.0f, -1));
        iz8 iz8Var = new iz8(context, this.currentAccount, a(), this.b0, this.i0);
        this.z0 = iz8Var;
        iz8Var.setBubbles(this.P5);
        this.z0.setClubColor(new av8(this, r12));
        this.z0.setLensBackground(new eu8(this, (byte) 12));
        this.c0.addView(this.z0, (int) r12, g2i.c(-1.0f, -1));
        View frontLayer = this.z0.getFrontLayer();
        if (frontLayer != null) {
            o2a o2aVar = this.c0;
            r5 = 1;
            o2aVar.addView(frontLayer, o2aVar.indexOfChild(this.x0) + 1, g2i.c(-1.0f, -1));
        } else {
            r5 = 1;
        }
        B4(r5);
        d79 d79Var = new d79(context);
        this.s = d79Var;
        if (this.d0 != null) {
            d79Var.setVisibility(8);
        }
        K4();
        if (this.h1 == 0) {
            this.s.setImageResource(R.drawable.profile_discuss);
            this.s.setContentDescription(rf6.L0(2131742964));
        } else if (this.u0 != null) {
            this.Y = new a79(R.raw.camera_outline, pm.M(56.0f), pm.M(56.0f), false, null);
            this.Z = new a79(R.raw.camera_outline, pm.M(42.0f), pm.M(42.0f), false, null);
            du8 du8Var2 = this.d0;
            if (du8Var2 != null) {
                du8Var2.e();
                this.d0.a();
                this.d0.b();
                this.d0.c();
                du8 du8Var3 = this.d0;
                if (du8Var3.J) {
                    du8Var3.J = r12;
                    du8Var3.d();
                }
            } else {
                this.s.setAnimation(this.Y);
                this.s.setContentDescription(rf6.L0(2131754901));
                this.s.setPadding(pm.M(2.0f), r12, r12, pm.M(2.0f));
            }
        } else {
            du8 du8Var4 = this.d0;
            if (du8Var4 != 0) {
                du8Var4.o(r12, r5);
            }
            this.s.setImageResource(R.drawable.profile_newmsg);
            this.s.setContentDescription(rf6.L0(2131754814));
        }
        this.s.setScaleType(scaleType);
        frameLayout.addView(this.s, g2i.d(60, 60.0f, 53, 0.0f, 0.0f, 16.0f, 0.0f));
        this.s.setOnClickListener(new ju8(this, r12));
        k3(r12);
        if (i3 != -1 && obj != null) {
            this.s.setTag(Integer.valueOf((int) r12));
            this.s.setScaleX(0.2f);
            this.s.setScaleY(0.2f);
            this.s.setAlpha(0.0f);
        }
        this.a.setOnScrollListener(new lv8(this, r5));
        UndoView undoView = new UndoView(context, null, r12, this.D0);
        this.P = undoView;
        frameLayout.addView(undoView, g2i.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        byte b5 = 2;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.n2 = ofFloat;
        ofFloat.addUpdateListener(new ku8(this, r12));
        this.n2.setInterpolator(t43Var);
        this.n2.addListener(new rv8(this, r12));
        C4();
        g0();
        wj5 wj5Var = new wj5(getContext(), 3);
        wj5Var.r(r5);
        wj5Var.h = pm.M(310.0f);
        wj5Var.d = 2300L;
        wj5Var.a0 = r5;
        wj5Var.e = r5;
        wj5Var.o(11.0f, 6.0f, 11.0f, 7.0f);
        wj5Var.y0 = pm.M(4.0f);
        this.a0 = wj5Var;
        wj5Var.setPadding(pm.M(8.0f), r12, pm.M(8.0f), r12);
        this.a0.l(getBaseSimpleGlass().c, null);
        frameLayout.addView(this.a0, g2i.e(-1, ws7.f2, 55));
        this.R.setForwardRestrictedHint(this.a0);
        pc5 pc5Var = new pc5(this, (ViewGroup) getParentActivity().getWindow().getDecorView(), frameLayout, r5);
        this.h5 = pc5Var;
        pc5Var.E = new tv8(this);
        this.r0.setPinchToZoomHelper(this.h5);
        this.B0.setAlpha(r12);
        this.C0.setColor(getThemedColor(ave.c6));
        H4();
        ti8 ti8Var = new ti8(b5, context, this);
        this.X = ti8Var;
        int i7 = ave.X5;
        ti8Var.setForeground(new ColorDrawable(en2.p(getThemedColor(i7), 100)));
        this.X.setFocusable((boolean) r12);
        this.X.setImportantForAccessibility(2);
        this.X.setOnClickListener(new ju8(this, r5));
        this.X.setVisibility(8);
        this.X.setFitsSystemWindows(r5);
        this.B5.addView(this.X, g2i.c(-1.0f, -1));
        a2();
        if (this.v1) {
            i4 = 87;
            this.B5.addView(this.H5, g2i.e(-1, 60, 87));
        } else {
            i4 = 87;
        }
        du8 du8Var5 = this.d0;
        if (du8Var5 != null && du8Var5.k()) {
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
        bwe.h(i7, this.D0, frameLayout2);
        View view = new View(context);
        bwe.h(ave.X6, this.D0, view);
        this.N5.addView(view, g2i.d(-1, 1.0f / pm.p, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.O5 = new k61(context, this.D0);
        this.O5.h(rf6.L0(2131745475), r12);
        this.N5.addView(this.O5, g2i.d(-1, 48.0f, ws7.D1, 10.0f, (1.0f / pm.p) + 10.0f, 10.0f, 10.0f));
        this.O5.setOnClickListener(new ju8(this, b5));
        this.N5.setVisibility(8);
        this.N5.setTranslationY(pm.M(69.0f));
        this.B5.addView(this.N5, g2i.e(-1, -2, i4));
        this.h7 = new wh0(this, iqfVar, (byte) 8);
        Y3();
        View view2 = this.fragmentView;
        eu8 eu8Var = new eu8(this, (byte) 3);
        WeakHashMap weakHashMap = fqf.a;
        xpf.i(view2, eu8Var);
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
        ofFloat.addUpdateListener(new ku8(this, (byte) 3));
        this.E6.playTogether(arrayList);
        this.E6.setDuration(z ? 150L : 220L);
        if (!z) {
            this.E6.addListener(new rv8(this, (byte) 6));
        }
        this.E6.start();
    }

    public final void d3(s8d s8dVar) {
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
                    ww8 ww8Var = this.d;
                    if (i >= ww8Var.e.R2) {
                        break;
                    }
                    rc9 a = ww8Var.a(null, ww8Var.d(i));
                    View view = a.a;
                    this.d.t(a, i);
                    view.measure(makeMeasureSpec, makeMeasureSpec2);
                    i2 += view.getMeasuredHeight();
                    i++;
                }
                int max = Math.max(0, this.fragmentView.getMeasuredHeight() - ((r2() + i2) + currentActionBarHeight));
                fv8 fv8Var = this.a;
                fv8Var.setPadding(0, fv8Var.getPaddingTop(), 0, max);
            }
        }
        this.P.m(this.l1, s8dVar, 8);
    }

    public final void d4() {
        if (!this.t2) {
            pv8 pv8Var = this.r;
            if (pv8Var != null) {
                Object tag = pv8Var.getTag();
                boolean z = tag instanceof Integer;
                pv8 pv8Var2 = this.r;
                if (z) {
                    pv8Var2.setTextColor(N1(ave.u0(((Integer) tag).intValue(), this.D0), Boolean.valueOf(this.N0[0])));
                } else {
                    pv8Var2.setTextColor(N1(ave.u0(ave.v8, this.D0), Boolean.TRUE));
                }
            }
            Drawable drawable = this.x;
            if (drawable != null) {
                drawable.setColorFilter(this.B6 != null ? -1 : ave.u0(ave.ad, this.D0), PorterDuff.Mode.MULTIPLY);
            }
            by9 by9Var = this.O;
            if (by9Var != null) {
                by9Var.b(ave.u0(ave.b8, this.D0));
            }
            ts1 ts1Var = this.f;
            if (ts1Var != null) {
                ts1Var.setTextColor(ave.u0(ave.ei, this.D0));
            }
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null) {
                aVar.L(this.B6 == null ? ave.u0(ave.p8, this.D0) : -1, false);
                this.actionBar.K(this.B6 != null ? 553648127 : ave.u0(ave.Z7, this.D0), false);
            }
        }
        j4();
        J4();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ksb ksbVar;
        ww8 ww8Var;
        fo5 fo5Var;
        lqb lqbVar;
        s8d b2;
        lqb lqbVar2;
        lqb lqbVar3;
        iqb iqbVar;
        fv8 fv8Var;
        fv8 fv8Var2;
        bb9 bb9Var;
        byte b = 22;
        if (i == ws7.K5 || i == ws7.v3) {
            if (gd2.R(gg7.w1(this.currentAccount).O0(Long.valueOf(this.i1)))) {
                getMessagesController().S1().j(a(), new un0(b), false, this.D0);
                return;
            }
            return;
        }
        int i3 = 0;
        r8 = false;
        boolean z = false;
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = gg7.A5;
            Object[] objArr2 = ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0 && (intValue & TLObject.FLAG_19) == 0) ? false : true;
            if (this.h1 != 0) {
                if (objArr2 != false) {
                    B4(true);
                }
                if ((intValue & 1024) == 0 || (fv8Var2 = this.a) == null || (bb9Var = (bb9) fv8Var2.O(this.K3, false)) == null) {
                    return;
                }
                this.d.t(bb9Var, this.K3);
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
                if (!objArr2 == true || (fv8Var = this.a) == null) {
                    return;
                }
                int childCount = fv8Var.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt = this.a.getChildAt(i6);
                    if (childAt instanceof whf) {
                        ((whf) childAt).i(intValue);
                    }
                }
                return;
            }
            return;
        }
        if (i == ws7.i1) {
            Long l = (Long) objArr[0];
            if (this.y2 == null || (iqbVar = this.I2) == null || iqbVar.id != l.longValue()) {
                return;
            }
            this.y2.online_count = ((Integer) objArr[1]).intValue();
            z4(true);
            B4(false);
            return;
        }
        if (i == ws7.N || i == ws7.d1) {
            Y1(true);
            return;
        }
        if (i == ws7.c0) {
            if (this.m1) {
                pm.h3(new as8(this, objArr, (byte) 15));
                return;
            }
            return;
        }
        if (i == ws7.a0) {
            TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) objArr[0];
            TLRPC.EncryptedChat encryptedChat2 = this.H2;
            if (encryptedChat2 == null || encryptedChat.id != encryptedChat2.id) {
                return;
            }
            this.H2 = encryptedChat;
            w4(false, false);
            k44 k44Var = this.b2;
            if (k44Var != null) {
                k44Var.j();
                return;
            }
            return;
        }
        if (i == ws7.i0) {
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
        if (i == ws7.x2) {
            Long l2 = (Long) objArr[0];
            if (this.I2 != null) {
                long longValue = l2.longValue();
                iqb iqbVar2 = this.I2;
                if (longValue == iqbVar2.id && gd2.w(14, iqbVar2)) {
                    lqb P0 = gg7.w1(this.currentAccount).P0(l2.longValue());
                    if (P0 != null) {
                        lqb lqbVar4 = this.y2;
                        if (lqbVar4 != null) {
                            P0.participants = lqbVar4.participants;
                        }
                        this.y2 = P0;
                    }
                    dv8 dv8Var = this.R;
                    if (dv8Var != null) {
                        dv8Var.setChatInfo(this.y2);
                    }
                    lqb lqbVar5 = this.y2;
                    if (lqbVar5 != null) {
                        c2c c2cVar = lqbVar5.call;
                        boolean z4 = this.s1;
                        if (c2cVar != null ? z4 : !z4) {
                            Y1(false);
                        }
                    }
                    qv8 qv8Var = this.y0;
                    if (qv8Var != null && (lqbVar3 = this.y2) != null) {
                        qv8Var.setStories(lqbVar3.stories);
                    }
                    iz8 iz8Var = this.z0;
                    if (iz8Var != null) {
                        iz8Var.c();
                    }
                    ov8 ov8Var = this.i0;
                    if (ov8Var != null) {
                        ov8Var.setHasStories(j3());
                    }
                    if (l2.longValue() != 0) {
                        boolean z5 = n21.a;
                        r7 = (getMessagesController().S3() || (lqbVar2 = this.y2) == null || !lqbVar2.stargifts_available) ? false : true;
                        this.W0.R(38, r7);
                        du8 du8Var = this.d0;
                        if (du8Var != null) {
                            du8Var.o(3, r7);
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
        if (i == ws7.V) {
            lqb lqbVar6 = (lqb) objArr[0];
            if (this.h1 != 0 && (b2 = getMessagesController().b2(Long.valueOf(this.h1))) != null && lqbVar6.id == b2.linked_community_id) {
                w4(true, false);
            }
            iqb iqbVar3 = this.I2;
            if (iqbVar3 != null && lqbVar6.id == iqbVar3.linked_community_id) {
                w4(true, false);
            }
            if (lqbVar6.id == this.i1) {
                boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
                lqb lqbVar7 = this.y2;
                if ((lqbVar7 instanceof mqb) && lqbVar6.participants == null) {
                    lqbVar6.participants = lqbVar7.participants;
                }
                Object[] objArr3 = lqbVar7 == null && (lqbVar6 instanceof mqb);
                this.y2 = lqbVar6;
                if (this.p1 == 0) {
                    long j = lqbVar6.migrated_from_chat_id;
                    if (j != 0) {
                        this.p1 = -j;
                        getMediaDataController().g0(0, this.classGuid, this.p1, this.j1, true);
                    }
                }
                h2();
                fc5 fc5Var = this.r0;
                if (fc5Var != null && !this.t1) {
                    fc5Var.setChatInfo(this.y2);
                }
                w4(true, false);
                iqb O0 = getMessagesController().O0(Long.valueOf(this.i1));
                if (O0 != null) {
                    this.I2 = O0;
                    Y1(true);
                }
                k44 k44Var2 = this.b2;
                if (k44Var2 != null) {
                    k44Var2.j();
                }
                if (this.I2.megagroup && (objArr3 != false || !booleanValue)) {
                    n2(true);
                }
                f4();
                H4();
                qv8 qv8Var2 = this.y0;
                if (qv8Var2 != null && (lqbVar = this.y2) != null) {
                    qv8Var2.setStories(lqbVar.stories);
                }
                iz8 iz8Var2 = this.z0;
                if (iz8Var2 != null) {
                    iz8Var2.c();
                }
                ov8 ov8Var2 = this.i0;
                if (ov8Var2 != null) {
                    ov8Var2.setHasStories(j3());
                }
                dv8 dv8Var2 = this.R;
                if (dv8Var2 != null) {
                    dv8Var2.setChatInfo(this.y2);
                    return;
                }
                return;
            }
            return;
        }
        if (i == ws7.s) {
            removeSelfFromStack(true);
            return;
        }
        if (i == ws7.u) {
            long longValue2 = ((Long) objArr[0]).longValue();
            boolean booleanValue2 = ((Boolean) objArr[1]).booleanValue();
            if (longValue2 == a() && (fo5Var = this.parentLayout) != null && fo5Var.getFragmentStack().contains(this)) {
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
        if (i == ws7.F0) {
            qlb qlbVar = (qlb) objArr[0];
            if (qlbVar.user_id == this.h1) {
                this.J2 = qlbVar;
                w4(false, false);
                return;
            }
            return;
        }
        byte b3 = 20;
        if (i == ws7.G0) {
            if (((Long) objArr[0]).longValue() == this.h1) {
                t8d t8dVar = (t8d) objArr[1];
                this.z2 = t8dVar;
                lya lyaVar = this.W;
                if (lyaVar != null) {
                    lyaVar.set(t8dVar.stars_rating);
                }
                qv8 qv8Var3 = this.y0;
                if (qv8Var3 != null) {
                    qv8Var3.setStories(this.z2.stories);
                }
                iz8 iz8Var3 = this.z0;
                if (iz8Var3 != null) {
                    iz8Var3.c();
                }
                ov8 ov8Var3 = this.i0;
                if (ov8Var3 != null) {
                    ov8Var3.setHasStories(j3());
                }
                dv8 dv8Var3 = this.R;
                if (dv8Var3 != null) {
                    dv8Var3.setUserInfo(this.z2);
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
                    dv8 dv8Var4 = this.R;
                    if (dv8Var4 != null) {
                        dv8Var4.setCommonGroupsCount(this.z2.common_chats_count);
                        g0();
                        nla nlaVar = this.U;
                        if (nlaVar == null || nlaVar.H) {
                            resumeDelayedFragmentAnimation();
                            k3(true);
                        }
                    }
                }
                f4();
                H4();
                if (this.A2 == null && !N2()) {
                    ux8 ux8Var = new ux8(this.currentAccount);
                    this.A2 = ux8Var;
                    l96 l96Var = new l96(this, (byte) 19);
                    if (ux8Var.c) {
                        l96Var.run();
                    } else {
                        ux8Var.h.add(l96Var);
                    }
                    this.A2.b(this.z2);
                }
                if (!N2()) {
                    lx8 lx8Var = this.C2;
                    lx8 c = lx8.c(this.currentAccount, this.z2, lx8Var);
                    this.C2 = c;
                    this.B2 = c != lx8Var;
                    if (c != null) {
                        l96 l96Var2 = new l96(this, b3);
                        if (c.b) {
                            l96Var2.run();
                        } else {
                            c.h.add(l96Var2);
                        }
                    }
                }
                if (this.W0 != null) {
                    boolean H2 = H2();
                    woa woaVar = this.W0;
                    if (H2) {
                        woaVar.T(44);
                    } else {
                        woaVar.u(44);
                    }
                    t8d t8dVar2 = this.z2;
                    if (!t8dVar2.noforwards_my_enabled && !t8dVar2.noforwards_peer_enabled) {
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
        if (i == ws7.m0) {
            return;
        }
        if (i == 1) {
            if (((Boolean) objArr[2]).booleanValue() || a() != ((Long) objArr[0]).longValue()) {
                return;
            }
            ArrayList arrayList = (ArrayList) objArr[1];
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                z77 z77Var = (z77) arrayList.get(i7);
                if (this.H2 != null) {
                    gac gacVar = z77Var.k.action;
                    if ((gacVar instanceof TLRPC.TL_messageEncryptedAction) && (gacVar.encryptedAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL) && (ww8Var = this.d) != null) {
                        ww8Var.f();
                    }
                }
            }
            return;
        }
        if (i == ws7.r4) {
            fv8 fv8Var3 = this.a;
            if (fv8Var3 != null) {
                fv8Var3.n1();
                return;
            }
            return;
        }
        if (i == ws7.G4) {
            w4(false, false);
            return;
        }
        if (i == ws7.u1) {
            int i8 = this.g3;
            int i9 = this.e3;
            int i10 = this.c3;
            C4();
            ww8 ww8Var2 = this.d;
            if (ww8Var2 != null) {
                if (i8 == this.g3 && i9 == this.e3 && i10 == this.c3) {
                    return;
                }
                ww8Var2.f();
                return;
            }
            return;
        }
        if (i == ws7.z5) {
            if (this.t1) {
                B4(false);
                return;
            }
            return;
        }
        if (i == ws7.F1) {
            gx8 gx8Var = this.e;
            if (gx8Var != null) {
                gx8Var.c = gx8.I(this);
                this.e.w.clear();
                this.e.K();
                gx8 gx8Var2 = this.e;
                gx8Var2.J(gx8Var2.H);
                return;
            }
            return;
        }
        if (i == ws7.e0) {
            B4(false);
            return;
        }
        if (i == ws7.E5 || i == ws7.O5) {
            ov8 ov8Var4 = this.i0;
            if (ov8Var4 != null) {
                ov8Var4.setHasStories(j3());
                this.i0.setRoundRadiusForExpand((int) pm.V1(C2(), 0.0f, this.o2));
            }
            qv8 qv8Var4 = this.y0;
            if (qv8Var4 != null) {
                t8d t8dVar3 = this.z2;
                if (t8dVar3 != null) {
                    qv8Var4.setStories(t8dVar3.stories);
                    return;
                }
                lqb lqbVar8 = this.y2;
                if (lqbVar8 != null) {
                    qv8Var4.setStories(lqbVar8.stories);
                    return;
                }
                return;
            }
            return;
        }
        if (i == ws7.o3) {
            woa woaVar2 = this.W0;
            if (woaVar2 != null) {
                nrc R2 = getMessagesController().R2(this.h1);
                if (R2 != null && !(R2 instanceof orc)) {
                    r7 = false;
                }
                woaVar2.R(20, r7);
            }
            i4();
            return;
        }
        if (i == ws7.o5) {
            i4();
            return;
        }
        if (i == ws7.E3) {
            w4(false, false);
            return;
        }
        if (i == ws7.I3) {
            w4(false, false);
            return;
        }
        if (i == ws7.g4) {
            if (J2()) {
                w4(false, false);
                return;
            }
            return;
        }
        if (i == ws7.J3) {
            w4(false, false);
            return;
        }
        if (i == ws7.A1) {
            if (a() == ((Long) objArr[0]).longValue()) {
                fo5 fo5Var2 = this.parentLayout;
                if (fo5Var2 == null || fo5Var2.getLastFragment() != this) {
                    removeSelfFromStack();
                    return;
                } else {
                    finishFragment();
                    return;
                }
            }
            return;
        }
        if (i == ws7.l3) {
            long longValue3 = ((Long) objArr[0]).longValue();
            if (this.V4 >= 0 || longValue3 != a()) {
                return;
            }
            C4();
            g0();
            ww8 ww8Var3 = this.d;
            if (ww8Var3 != null) {
                ww8Var3.f();
                return;
            }
            return;
        }
        if (i == ws7.M3) {
            if (((Long) objArr[0]).longValue() != a() || N2()) {
                return;
            }
            if (this.V4 >= 0) {
                dv8 dv8Var5 = this.R;
                if (dv8Var5 != null) {
                    dv8Var5.T1(true);
                    return;
                }
                return;
            }
            C4();
            g0();
            ww8 ww8Var4 = this.d;
            if (ww8Var4 != null) {
                ww8Var4.f();
            }
            pm.h3(new l96(this, (byte) 21));
            return;
        }
        if (i == ws7.c4) {
            if (((Long) objArr[0]).longValue() != a() || this.h1 <= 0) {
                return;
            }
            t8d c2 = getMessagesController().c2(this.h1);
            if (c2 != null) {
                this.z2 = c2;
            }
            C4();
            g0();
            fv8 fv8Var4 = this.a;
            if (fv8Var4 != null && fv8Var4.g0()) {
                this.a.post(new l96(this, b));
                return;
            }
            ww8 ww8Var5 = this.d;
            if (ww8Var5 != null) {
                ww8Var5.f();
                return;
            }
            return;
        }
        if (i != ws7.d4) {
            return;
        }
        long longValue4 = ((Long) objArr[0]).longValue();
        long longValue5 = ((Long) objArr[1]).longValue();
        iqb iqbVar4 = this.I2;
        if (iqbVar4 == null || iqbVar4.id != longValue4) {
            return;
        }
        String str = (String) objArr[2];
        bm6 bm6Var = this.F1;
        if (bm6Var != null && (ksbVar = (ksb) bm6Var.f(longValue5)) != null) {
            gkb.a(ksbVar, longValue5, str);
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
                gkb.a((ksb) arrayList2.get(i3), longValue5, str);
                i3++;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void dismissCurrentDialog() {
        hr5 hr5Var = this.u0;
        if (hr5Var == null || !hr5Var.f(this.visibleDialog)) {
            super.dismissCurrentDialog();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean dismissDialogOnPause(Dialog dialog) {
        hr5 hr5Var = this.u0;
        return (hr5Var == null || dialog != hr5Var.c) && super.dismissDialogOnPause(dialog);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override // gr5
    public final boolean e() {
        return true;
    }

    public final void e2(int i, View view) {
        wx5 K = wx5.K(this, view);
        K.Z(this.a.c1(view, false));
        K.w = false;
        K.l(R.drawable.msg_copy, rf6.M0(2131751690, null), new l96(this, (byte) 5), this.z2 != null);
        K.b(R.drawable.msg_edit, rf6.M0(2131751258, null), new l96(this, (byte) 6), false);
        K.b(R.drawable.msg_delete, rf6.M0(2131745852, null), new uh7((Object) this, i, (byte) 11), true);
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
        qv8 qv8Var = this.y0;
        if (qv8Var != null) {
            qv8Var.setAlpha(f2);
        }
        this.f.setAlpha(f2);
        this.r.setAlpha(this.j6 ? 0.0f : f2);
        this.X0.getSearchField().setAlpha(f3);
        if (z && this.Y1 < 0.7f) {
            woa woaVar = this.X0;
            if (woaVar.J.getWidth() != 0 && !woaVar.e.isFocused()) {
                woaVar.e.requestFocus();
                pm.J3(woaVar.e);
            }
        }
        this.X0.getSearchContainer().setVisibility(this.Y1 < 0.5f ? 0 : 8);
        int i = this.Y1 > 0.5f ? 0 : 8;
        woa woaVar2 = this.W0;
        if (woaVar2 != null) {
            woaVar2.setVisibility(i);
            this.W0.setAlpha(f2);
        }
        this.X0.setVisibility(i);
        this.actionBar.G(this.Y1 < 0.5f);
        woa woaVar3 = this.W0;
        if (woaVar3 != null) {
            woaVar3.setAlpha(f2);
        }
        this.X0.setAlpha(f2);
        this.g1.invalidate();
        this.fragmentView.invalidate();
    }

    public final void e4() {
        ju5 ju5Var;
        if (this.d0 == null || this.r == null) {
            return;
        }
        int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? pm.m : 0);
        du8 du8Var = this.d0;
        boolean z = this.J1;
        du8Var.e = z;
        if (z && this.M1 == 2 && (ju5Var = this.b0) != null) {
            this.d0.f = this.b0.getY() + (this.b0.getScaleY() * ju5Var.getHeight());
            this.d0.setAlpha(this.W1);
            du8 du8Var2 = this.d0;
            float measuredWidth = this.a.getMeasuredWidth();
            du8Var2.x = pm.M(74.0f);
            du8Var2.setTranslationY(measuredWidth);
            du8Var2.invalidate();
        } else {
            du8Var.f = -1.0f;
            float f = currentActionBarHeight;
            float M = (this.T1 + f) - pm.M((this.T4 || this.U4) ? 25.0f : 0.0f);
            float min = Math.min(pm.M(74.0f), M - f);
            du8 du8Var3 = this.d0;
            du8Var3.x = min;
            du8Var3.setTranslationY(M - min);
            du8Var3.invalidate();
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

    @Override // qka
    public final rb9 f() {
        return this.a;
    }

    public final boolean f2(final int i, View view) {
        s8d f;
        String str;
        onb onbVar;
        final byte b = 0;
        if (this.v1 && (f = getUserConfig().f()) != null) {
            final t8d t8dVar = this.z2;
            if (t8dVar == null) {
                t8dVar = getMessagesController().c2(f.id);
            }
            if (t8dVar != null) {
                String M0 = rf6.M0(2131751690, null);
                String M02 = rf6.M0(2131743607, null);
                if (i == this.O3 || i == this.N3 || i == this.a3) {
                    str = t8dVar.about;
                    if (i == this.a3) {
                        M02 = rf6.M0(2131753675, null);
                    }
                } else if (i == this.S3) {
                    str = xz7.t0(this.currentAccount, f, t8dVar.business_work_hours);
                    M0 = rf6.M0(2131746196, null);
                    M02 = rf6.M0(2131752704, null);
                } else if (i == this.T3) {
                    str = t8dVar.business_location.address;
                    M0 = rf6.M0(2131746191, null);
                    M02 = rf6.M0(2131752636, null);
                } else if (i == this.P3) {
                    str = iif.p(f);
                    if (str != null) {
                        str = "@".concat(str);
                    }
                    M0 = rf6.M0(2131746209, null);
                    M02 = rf6.M0(2131743078, null);
                } else if (i == this.K3) {
                    str = f.phone;
                    M02 = rf6.M0(2131746827, null);
                } else if (i == this.Y2) {
                    str = UserInfoActivity.k0(this.z2.birthday);
                    M02 = rf6.M0(2131753670, null);
                } else {
                    str = null;
                }
                wx5 K = wx5.K(this, view);
                K.Z(this.a.c1(view, false));
                K.w = false;
                K.i = (byte) 3;
                if (i == this.T3 && (onbVar = t8dVar.business_location) != null) {
                    if (onbVar.geo_point != null) {
                        K.b(R.drawable.msg_view_file, rf6.M0(2131746187, null), new l96(this, (byte) 8), false);
                    }
                    K.b(R.drawable.msg_map, rf6.M0(2131746189, null), new l96(this, (byte) 10), false);
                }
                if (str != null) {
                    K.b(R.drawable.msg_copy, M0, new ky7((Object) this, (Object) str, (Object) M02, (byte) 26), false);
                }
                byte b2 = 11;
                final byte b3 = 1;
                if (i == this.S3) {
                    K.b(R.drawable.msg_edit, rf6.M0(2131746195, null), new l96(this, b2), false);
                    K.b(R.drawable.msg_delete, rf6.M0(2131746194, null), new Runnable(this) { // from class: mu8
                        public final /* synthetic */ ProfileActivity b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b;
                            final int i2 = i;
                            final t8d t8dVar2 = t8dVar;
                            final ProfileActivity profileActivity = this.b;
                            switch (b4) {
                                case 0:
                                    RectF rectF = ProfileActivity.o7;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M03 = rf6.M0(2131752705, null);
                                    bf bfVar = alertDialog$Builder.a;
                                    bfVar.V = M03;
                                    bfVar.X = rf6.M0(2131752706, null);
                                    final byte b5 = 0;
                                    alertDialog$Builder.j(rf6.M0(2131745852, null), new te() { // from class: nu8
                                        @Override // te
                                        public final void q(bf bfVar2, int i3) {
                                            byte b6 = b5;
                                            int i4 = i2;
                                            t8d t8dVar3 = t8dVar2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b6) {
                                                case 0:
                                                    RectF rectF2 = ProfileActivity.o7;
                                                    azd azdVar = new azd();
                                                    t8dVar3.business_work_hours = null;
                                                    t8dVar3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(azdVar, new qu8(profileActivity2, (byte) 2));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().r2(t8dVar3, false);
                                                    break;
                                                default:
                                                    RectF rectF3 = ProfileActivity.o7;
                                                    zyd zydVar = new zyd();
                                                    t8dVar3.business_location = null;
                                                    t8dVar3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(zydVar, new qu8(profileActivity2, (byte) 0));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().r2(t8dVar3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                                    profileActivity.showDialog(bfVar);
                                    break;
                                default:
                                    RectF rectF2 = ProfileActivity.o7;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = rf6.M0(2131752637, null);
                                    bf bfVar2 = alertDialog$Builder2.a;
                                    bfVar2.V = M04;
                                    bfVar2.X = rf6.M0(2131752638, null);
                                    final byte b6 = 1;
                                    alertDialog$Builder2.j(rf6.M0(2131745852, null), new te() { // from class: nu8
                                        @Override // te
                                        public final void q(bf bfVar22, int i3) {
                                            byte b62 = b6;
                                            int i4 = i2;
                                            t8d t8dVar3 = t8dVar2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b62) {
                                                case 0:
                                                    RectF rectF22 = ProfileActivity.o7;
                                                    azd azdVar = new azd();
                                                    t8dVar3.business_work_hours = null;
                                                    t8dVar3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(azdVar, new qu8(profileActivity2, (byte) 2));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().r2(t8dVar3, false);
                                                    break;
                                                default:
                                                    RectF rectF3 = ProfileActivity.o7;
                                                    zyd zydVar = new zyd();
                                                    t8dVar3.business_location = null;
                                                    t8dVar3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(zydVar, new qu8(profileActivity2, (byte) 0));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().r2(t8dVar3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(rf6.M0(2131752532, null), null);
                                    profileActivity.showDialog(bfVar2);
                                    break;
                            }
                        }
                    }, true);
                } else if (i == this.T3) {
                    K.b(R.drawable.msg_edit, rf6.M0(2131746190, null), new l96(this, (byte) 12), false);
                    K.b(R.drawable.msg_delete, rf6.M0(2131746188, null), new Runnable(this) { // from class: mu8
                        public final /* synthetic */ ProfileActivity b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b3;
                            final int i2 = i;
                            final t8d t8dVar2 = t8dVar;
                            final ProfileActivity profileActivity = this.b;
                            switch (b4) {
                                case 0:
                                    RectF rectF = ProfileActivity.o7;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M03 = rf6.M0(2131752705, null);
                                    bf bfVar = alertDialog$Builder.a;
                                    bfVar.V = M03;
                                    bfVar.X = rf6.M0(2131752706, null);
                                    final byte b5 = 0;
                                    alertDialog$Builder.j(rf6.M0(2131745852, null), new te() { // from class: nu8
                                        @Override // te
                                        public final void q(bf bfVar22, int i3) {
                                            byte b62 = b5;
                                            int i4 = i2;
                                            t8d t8dVar3 = t8dVar2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b62) {
                                                case 0:
                                                    RectF rectF22 = ProfileActivity.o7;
                                                    azd azdVar = new azd();
                                                    t8dVar3.business_work_hours = null;
                                                    t8dVar3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(azdVar, new qu8(profileActivity2, (byte) 2));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().r2(t8dVar3, false);
                                                    break;
                                                default:
                                                    RectF rectF3 = ProfileActivity.o7;
                                                    zyd zydVar = new zyd();
                                                    t8dVar3.business_location = null;
                                                    t8dVar3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(zydVar, new qu8(profileActivity2, (byte) 0));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().r2(t8dVar3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                                    profileActivity.showDialog(bfVar);
                                    break;
                                default:
                                    RectF rectF2 = ProfileActivity.o7;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = rf6.M0(2131752637, null);
                                    bf bfVar2 = alertDialog$Builder2.a;
                                    bfVar2.V = M04;
                                    bfVar2.X = rf6.M0(2131752638, null);
                                    final byte b6 = 1;
                                    alertDialog$Builder2.j(rf6.M0(2131745852, null), new te() { // from class: nu8
                                        @Override // te
                                        public final void q(bf bfVar22, int i3) {
                                            byte b62 = b6;
                                            int i4 = i2;
                                            t8d t8dVar3 = t8dVar2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b62) {
                                                case 0:
                                                    RectF rectF22 = ProfileActivity.o7;
                                                    azd azdVar = new azd();
                                                    t8dVar3.business_work_hours = null;
                                                    t8dVar3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(azdVar, new qu8(profileActivity2, (byte) 2));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().r2(t8dVar3, false);
                                                    break;
                                                default:
                                                    RectF rectF3 = ProfileActivity.o7;
                                                    zyd zydVar = new zyd();
                                                    t8dVar3.business_location = null;
                                                    t8dVar3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(zydVar, new qu8(profileActivity2, (byte) 0));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().r2(t8dVar3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(rf6.M0(2131752532, null), null);
                                    profileActivity.showDialog(bfVar2);
                                    break;
                            }
                        }
                    }, true);
                } else if (i == this.P3) {
                    K.b(R.drawable.msg_edit, rf6.M0(2131746151, null), new l96(this, (byte) 13), false);
                } else if (i == this.O3 || i == this.N3 || i == this.a3) {
                    K.b(R.drawable.msg_edit, rf6.M0(2131746208, null), new l96(this, (byte) 14), false);
                } else if (i == this.K3) {
                    K.b(R.drawable.menu_storage_path, rf6.M0(2131746177, null), new l96(this, (byte) 15), false);
                } else if (i == this.Y2) {
                    K.b(R.drawable.msg_edit, rf6.M0(2131746256, null), new Runnable(this) { // from class: lu8
                        public final /* synthetic */ ProfileActivity b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b;
                            final t8d t8dVar2 = t8dVar;
                            final ProfileActivity profileActivity = this.b;
                            switch (b4) {
                                case 0:
                                    RectF rectF = ProfileActivity.o7;
                                    profileActivity.showDialog((sy0) sk.l(profileActivity.getParentActivity(), rf6.M0(2131751161, null), rf6.M0(2131751166, null), t8dVar2.birthday, new i75(profileActivity, t8dVar2, (byte) 24), new l96(profileActivity, (byte) 16), false, false, profileActivity.D0).b);
                                    break;
                                case 1:
                                    RectF rectF2 = ProfileActivity.o7;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M03 = rf6.M0(2131753671, null);
                                    bf bfVar = alertDialog$Builder.a;
                                    bfVar.V = M03;
                                    bfVar.X = rf6.M0(2131753672, null);
                                    final byte b5 = 1;
                                    alertDialog$Builder.j(rf6.M0(2131745852, null), new te() { // from class: ou8
                                        @Override // te
                                        public final void q(bf bfVar2, int i2) {
                                            byte b6 = b5;
                                            t8d t8dVar3 = t8dVar2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b6) {
                                                case 0:
                                                    RectF rectF3 = ProfileActivity.o7;
                                                    gzd gzdVar = new gzd();
                                                    gzdVar.channel = new e0c();
                                                    t8dVar3.personal_channel_id = 0L;
                                                    t8dVar3.personal_channel_message = 0;
                                                    t8dVar3.flags2 &= -65;
                                                    profileActivity2.getConnectionsManager().sendRequest(gzdVar, new qu8(profileActivity2, (byte) 3));
                                                    profileActivity2.w4(false, false);
                                                    profileActivity2.getMessagesStorage().r2(t8dVar3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.o7;
                                                    vyd vydVar = new vyd();
                                                    t8dVar3.birthday = null;
                                                    t8dVar3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().n2();
                                                    profileActivity2.getConnectionsManager().sendRequest(vydVar, new qu8(profileActivity2, (byte) 1));
                                                    profileActivity2.w4(false, false);
                                                    profileActivity2.getMessagesStorage().r2(t8dVar3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                                    profileActivity.showDialog(bfVar);
                                    break;
                                default:
                                    RectF rectF3 = ProfileActivity.o7;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = rf6.M0(2131746213, null);
                                    bf bfVar2 = alertDialog$Builder2.a;
                                    bfVar2.V = M04;
                                    bfVar2.X = rf6.M0(2131746214, null);
                                    final byte b6 = 0;
                                    alertDialog$Builder2.j(rf6.M0(2131745852, null), new te() { // from class: ou8
                                        @Override // te
                                        public final void q(bf bfVar22, int i2) {
                                            byte b62 = b6;
                                            t8d t8dVar3 = t8dVar2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b62) {
                                                case 0:
                                                    RectF rectF32 = ProfileActivity.o7;
                                                    gzd gzdVar = new gzd();
                                                    gzdVar.channel = new e0c();
                                                    t8dVar3.personal_channel_id = 0L;
                                                    t8dVar3.personal_channel_message = 0;
                                                    t8dVar3.flags2 &= -65;
                                                    profileActivity2.getConnectionsManager().sendRequest(gzdVar, new qu8(profileActivity2, (byte) 3));
                                                    profileActivity2.w4(false, false);
                                                    profileActivity2.getMessagesStorage().r2(t8dVar3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.o7;
                                                    vyd vydVar = new vyd();
                                                    t8dVar3.birthday = null;
                                                    t8dVar3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().n2();
                                                    profileActivity2.getConnectionsManager().sendRequest(vydVar, new qu8(profileActivity2, (byte) 1));
                                                    profileActivity2.w4(false, false);
                                                    profileActivity2.getMessagesStorage().r2(t8dVar3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(rf6.M0(2131752532, null), null);
                                    profileActivity.showDialog(bfVar2);
                                    break;
                            }
                        }
                    }, false);
                    K.b(R.drawable.msg_delete, rf6.M0(2131745852, null), new Runnable(this) { // from class: lu8
                        public final /* synthetic */ ProfileActivity b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b3;
                            final t8d t8dVar2 = t8dVar;
                            final ProfileActivity profileActivity = this.b;
                            switch (b4) {
                                case 0:
                                    RectF rectF = ProfileActivity.o7;
                                    profileActivity.showDialog((sy0) sk.l(profileActivity.getParentActivity(), rf6.M0(2131751161, null), rf6.M0(2131751166, null), t8dVar2.birthday, new i75(profileActivity, t8dVar2, (byte) 24), new l96(profileActivity, (byte) 16), false, false, profileActivity.D0).b);
                                    break;
                                case 1:
                                    RectF rectF2 = ProfileActivity.o7;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M03 = rf6.M0(2131753671, null);
                                    bf bfVar = alertDialog$Builder.a;
                                    bfVar.V = M03;
                                    bfVar.X = rf6.M0(2131753672, null);
                                    final byte b5 = 1;
                                    alertDialog$Builder.j(rf6.M0(2131745852, null), new te() { // from class: ou8
                                        @Override // te
                                        public final void q(bf bfVar22, int i2) {
                                            byte b62 = b5;
                                            t8d t8dVar3 = t8dVar2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b62) {
                                                case 0:
                                                    RectF rectF32 = ProfileActivity.o7;
                                                    gzd gzdVar = new gzd();
                                                    gzdVar.channel = new e0c();
                                                    t8dVar3.personal_channel_id = 0L;
                                                    t8dVar3.personal_channel_message = 0;
                                                    t8dVar3.flags2 &= -65;
                                                    profileActivity2.getConnectionsManager().sendRequest(gzdVar, new qu8(profileActivity2, (byte) 3));
                                                    profileActivity2.w4(false, false);
                                                    profileActivity2.getMessagesStorage().r2(t8dVar3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.o7;
                                                    vyd vydVar = new vyd();
                                                    t8dVar3.birthday = null;
                                                    t8dVar3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().n2();
                                                    profileActivity2.getConnectionsManager().sendRequest(vydVar, new qu8(profileActivity2, (byte) 1));
                                                    profileActivity2.w4(false, false);
                                                    profileActivity2.getMessagesStorage().r2(t8dVar3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                                    profileActivity.showDialog(bfVar);
                                    break;
                                default:
                                    RectF rectF3 = ProfileActivity.o7;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = rf6.M0(2131746213, null);
                                    bf bfVar2 = alertDialog$Builder2.a;
                                    bfVar2.V = M04;
                                    bfVar2.X = rf6.M0(2131746214, null);
                                    final byte b6 = 0;
                                    alertDialog$Builder2.j(rf6.M0(2131745852, null), new te() { // from class: ou8
                                        @Override // te
                                        public final void q(bf bfVar22, int i2) {
                                            byte b62 = b6;
                                            t8d t8dVar3 = t8dVar2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b62) {
                                                case 0:
                                                    RectF rectF32 = ProfileActivity.o7;
                                                    gzd gzdVar = new gzd();
                                                    gzdVar.channel = new e0c();
                                                    t8dVar3.personal_channel_id = 0L;
                                                    t8dVar3.personal_channel_message = 0;
                                                    t8dVar3.flags2 &= -65;
                                                    profileActivity2.getConnectionsManager().sendRequest(gzdVar, new qu8(profileActivity2, (byte) 3));
                                                    profileActivity2.w4(false, false);
                                                    profileActivity2.getMessagesStorage().r2(t8dVar3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.o7;
                                                    vyd vydVar = new vyd();
                                                    t8dVar3.birthday = null;
                                                    t8dVar3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().n2();
                                                    profileActivity2.getConnectionsManager().sendRequest(vydVar, new qu8(profileActivity2, (byte) 1));
                                                    profileActivity2.w4(false, false);
                                                    profileActivity2.getMessagesStorage().r2(t8dVar3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(rf6.M0(2131752532, null), null);
                                    profileActivity.showDialog(bfVar2);
                                    break;
                            }
                        }
                    }, true);
                } else if (i == this.U2) {
                    iqb O0 = getMessagesController().O0(Long.valueOf(t8dVar.personal_channel_id));
                    if (O0 != null && gd2.K(false, O0) != null) {
                        K.b(R.drawable.msg_copy, rf6.M0(2131746212, null), new as8(this, O0, b2), false);
                    }
                    K.b(R.drawable.msg_edit, rf6.M0(2131746215, null), new l96(this, (byte) 9), false);
                    final byte b4 = 2;
                    K.b(R.drawable.msg_delete, rf6.M0(2131745852, null), new Runnable(this) { // from class: lu8
                        public final /* synthetic */ ProfileActivity b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b42 = b4;
                            final t8d t8dVar2 = t8dVar;
                            final ProfileActivity profileActivity = this.b;
                            switch (b42) {
                                case 0:
                                    RectF rectF = ProfileActivity.o7;
                                    profileActivity.showDialog((sy0) sk.l(profileActivity.getParentActivity(), rf6.M0(2131751161, null), rf6.M0(2131751166, null), t8dVar2.birthday, new i75(profileActivity, t8dVar2, (byte) 24), new l96(profileActivity, (byte) 16), false, false, profileActivity.D0).b);
                                    break;
                                case 1:
                                    RectF rectF2 = ProfileActivity.o7;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M03 = rf6.M0(2131753671, null);
                                    bf bfVar = alertDialog$Builder.a;
                                    bfVar.V = M03;
                                    bfVar.X = rf6.M0(2131753672, null);
                                    final byte b5 = 1;
                                    alertDialog$Builder.j(rf6.M0(2131745852, null), new te() { // from class: ou8
                                        @Override // te
                                        public final void q(bf bfVar22, int i2) {
                                            byte b62 = b5;
                                            t8d t8dVar3 = t8dVar2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b62) {
                                                case 0:
                                                    RectF rectF32 = ProfileActivity.o7;
                                                    gzd gzdVar = new gzd();
                                                    gzdVar.channel = new e0c();
                                                    t8dVar3.personal_channel_id = 0L;
                                                    t8dVar3.personal_channel_message = 0;
                                                    t8dVar3.flags2 &= -65;
                                                    profileActivity2.getConnectionsManager().sendRequest(gzdVar, new qu8(profileActivity2, (byte) 3));
                                                    profileActivity2.w4(false, false);
                                                    profileActivity2.getMessagesStorage().r2(t8dVar3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.o7;
                                                    vyd vydVar = new vyd();
                                                    t8dVar3.birthday = null;
                                                    t8dVar3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().n2();
                                                    profileActivity2.getConnectionsManager().sendRequest(vydVar, new qu8(profileActivity2, (byte) 1));
                                                    profileActivity2.w4(false, false);
                                                    profileActivity2.getMessagesStorage().r2(t8dVar3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                                    profileActivity.showDialog(bfVar);
                                    break;
                                default:
                                    RectF rectF3 = ProfileActivity.o7;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = rf6.M0(2131746213, null);
                                    bf bfVar2 = alertDialog$Builder2.a;
                                    bfVar2.V = M04;
                                    bfVar2.X = rf6.M0(2131746214, null);
                                    final byte b6 = 0;
                                    alertDialog$Builder2.j(rf6.M0(2131745852, null), new te() { // from class: ou8
                                        @Override // te
                                        public final void q(bf bfVar22, int i2) {
                                            byte b62 = b6;
                                            t8d t8dVar3 = t8dVar2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b62) {
                                                case 0:
                                                    RectF rectF32 = ProfileActivity.o7;
                                                    gzd gzdVar = new gzd();
                                                    gzdVar.channel = new e0c();
                                                    t8dVar3.personal_channel_id = 0L;
                                                    t8dVar3.personal_channel_message = 0;
                                                    t8dVar3.flags2 &= -65;
                                                    profileActivity2.getConnectionsManager().sendRequest(gzdVar, new qu8(profileActivity2, (byte) 3));
                                                    profileActivity2.w4(false, false);
                                                    profileActivity2.getMessagesStorage().r2(t8dVar3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.o7;
                                                    vyd vydVar = new vyd();
                                                    t8dVar3.birthday = null;
                                                    t8dVar3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().n2();
                                                    profileActivity2.getConnectionsManager().sendRequest(vydVar, new qu8(profileActivity2, (byte) 1));
                                                    profileActivity2.w4(false, false);
                                                    profileActivity2.getMessagesStorage().r2(t8dVar3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(rf6.M0(2131752532, null), null);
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
        a97.b(getParentActivity(), this.currentAccount, a(), true, null, new l96(this, (byte) 23), this.D0);
    }

    public final void f4() {
        if (this.c1 == null || this.d1 == null) {
            return;
        }
        t8d t8dVar = this.z2;
        int i = (t8dVar == null && this.y2 == null) ? 0 : t8dVar != null ? t8dVar.ttl_period : this.y2.ttl_period;
        this.w0.b(i);
        this.d1.L(i);
    }

    @Override // qka
    public final iqb g() {
        return this.I2;
    }

    @Override // qka
    public final void g0() {
        int i;
        int i2;
        dv8 dv8Var = this.R;
        if (dv8Var == null || this.r == null) {
            return;
        }
        int closestTab = dv8Var.getClosestTab();
        int[] iArr = this.U.c;
        if (closestTab == 0) {
            if (iArr[7] <= 0 && iArr[6] <= 0) {
                int i3 = iArr[0];
                if (i3 <= 0) {
                    U3(rf6.M0(2131744932, null));
                    return;
                } else {
                    U3(rf6.G(i3, "Media", new Object[0]));
                    return;
                }
            }
            if (this.R.getPhotosVideosTypeFilter() == 1 || iArr[7] <= 0) {
                U3(rf6.G(iArr[6], "Photos", new Object[0]));
                return;
            }
            if (this.R.getPhotosVideosTypeFilter() == 2 || (i2 = iArr[6]) <= 0) {
                U3(rf6.G(iArr[7], "Videos", new Object[0]));
                return;
            }
            U3(rf6.G(i2, "Photos", new Object[0]) + ", " + rf6.G(iArr[7], "Videos", new Object[0]));
            return;
        }
        if (closestTab == 1) {
            int i4 = iArr[1];
            if (i4 <= 0) {
                U3(rf6.M0(2131750749, null));
                return;
            } else {
                U3(rf6.G(i4, "Files", new Object[0]));
                return;
            }
        }
        if (closestTab == 2) {
            int i5 = iArr[2];
            if (i5 <= 0) {
                U3(rf6.M0(2131742932, null));
                return;
            } else {
                U3(rf6.G(i5, "Voice", new Object[0]));
                return;
            }
        }
        if (closestTab == 3) {
            int i6 = iArr[3];
            if (i6 <= 0) {
                U3(rf6.M0(2131744934, null));
                return;
            } else {
                U3(rf6.G(i6, "Links", new Object[0]));
                return;
            }
        }
        if (closestTab == 4) {
            int i7 = iArr[4];
            if (i7 <= 0) {
                U3(rf6.M0(2131747920, null));
                return;
            } else {
                U3(rf6.G(i7, "MusicFiles", new Object[0]));
                return;
            }
        }
        if (closestTab == 5) {
            int i8 = iArr[5];
            if (i8 <= 0) {
                U3(rf6.M0(2131754875, null));
                return;
            } else {
                U3(rf6.G(i8, "GIFs", new Object[0]));
                return;
            }
        }
        if (closestTab == 6) {
            U3(rf6.G(this.z2.common_chats_count, "CommonGroups", new Object[0]));
            return;
        }
        if (closestTab == 7) {
            U3(this.r.getText());
            return;
        }
        if (closestTab == 8 || tla.A0(closestTab)) {
            boolean z = this.v2;
            dv8 dv8Var2 = this.R;
            if (z) {
                U3(dv8Var2.P(false));
                return;
            } else if (dv8Var2.Y(closestTab) > 0) {
                U3(rf6.G(this.R.Y(closestTab), "ProfileStoriesCount", new Object[0]));
                return;
            } else {
                U3(rf6.M0(2131746156, null));
                return;
            }
        }
        if (closestTab == 13) {
            U3(this.R.P(true));
            return;
        }
        if (closestTab == 9) {
            U3(rf6.G(this.R.Y(closestTab), "ProfileStoriesArchiveCount", new Object[0]));
            return;
        }
        if (closestTab == 10) {
            hf7 N0 = gg7.w1(this.currentAccount).N0(a());
            U3(rf6.G(N0 == null ? 0 : N0.b.size() + N0.c, this.v2 ? "Bots" : "Channels", new Object[0]));
            return;
        }
        if (closestTab != 12) {
            if (closestTab == 14) {
                sja sjaVar = this.R.O;
                U3(rf6.H(',', "ProfileGiftsCount", sjaVar != null ? sjaVar.getGiftsCount() : 0));
                return;
            } else {
                if (closestTab == 15) {
                    int i9 = iArr[8];
                    if (i9 <= 0) {
                        U3(rf6.M0(2131744926, null));
                        return;
                    } else {
                        U3(rf6.H(',', "ProfilePollsCount", i9));
                        return;
                    }
                }
                return;
            }
        }
        px9 J1 = getMessagesController().J1();
        long a = a();
        ArrayList arrayList = J1.j;
        int i10 = 0;
        while (true) {
            if (i10 >= arrayList.size()) {
                i = 0;
                break;
            }
            ox9 ox9Var = (ox9) arrayList.get(i10);
            if (ox9Var.a == a) {
                i = ox9Var.e;
                break;
            }
            i10++;
        }
        U3(rf6.G(Math.max(1, i), "SavedMessagesCount", new Object[0]));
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
                fv8 fv8Var = this.a;
                View I = fv8Var.I(view);
                rc9 W = I != null ? fv8Var.W(I) : null;
                if (W != null) {
                    Integer num = (Integer) this.c2.get(Integer.valueOf(W.b()));
                    if (num != null) {
                        this.S1 = true;
                        this.a.C0(0, -(((this.a.getPaddingTop() - view.getTop()) - this.actionBar.getMeasuredHeight()) + num.intValue()), t43.h);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void g3(rwb rwbVar, s8d s8dVar, ts1 ts1Var) {
        tq5 c;
        String str;
        if (rwbVar instanceof twb) {
            j4h.u(getParentActivity(), "https://" + getMessagesController().S2 + "/nft/" + ((twb) rwbVar).slug);
            return;
        }
        sq8 sq8Var = new sq8(this, this.currentAccount, s8dVar, null, null, this.D0);
        ts1Var.getLocationOnScreen(new int[2]);
        sq8Var.p2 = ts1Var.m0;
        sq8Var.q2 = ts1Var.n0;
        sq8Var.t2 = ts1Var.getScaleX();
        sq8Var.r2 = ts1Var.getLeft();
        sq8Var.s2 = ts1Var.getTop();
        sq8Var.u2 = ts1Var;
        Drawable rightDrawable = ts1Var.getRightDrawable();
        cn cnVar = this.J;
        if (rightDrawable == cnVar && cnVar != null) {
            Drawable drawable = cnVar.f[0];
            if (drawable instanceof en) {
                sq8Var.t2 *= 0.98f;
                TLRPC.Document document = ((en) drawable).e;
                if (document != null) {
                    wf0 wf0Var = new wf0(getParentActivity());
                    ijb d = lr3.d(document.thumbs, ave.g6, 0.2f, false);
                    TLRPC.PhotoSize y = le4.y(document.thumbs, 90, false, null, false);
                    if ("video/webm".equals(document.mime_type)) {
                        c = tq5.c(document);
                        if (d != null) {
                            d.d = 512;
                            d.e = 512;
                        }
                        str = "160_160_g";
                    } else {
                        if (d != null && z77.W2(document, false)) {
                            d.d = 512;
                            d.e = 512;
                        }
                        c = tq5.c(document);
                        str = "160_160";
                    }
                    tq5 tq5Var = c;
                    String str2 = str;
                    wf0Var.setLayerNum(7);
                    wf0Var.setRoundRadius(pm.M(4.0f));
                    wf0Var.k(tq5Var, str2, tq5.d(y, document), "140_140", d, document);
                    if (((en) this.J.f[0]).c()) {
                        wf0Var.setColorFilter(new PorterDuffColorFilter(ave.u0(ave.p6, this.D0), PorterDuff.Mode.SRC_IN));
                        sq8Var.w2 = z77.o1(document);
                    } else {
                        sq8Var.w2 = z77.o1(document);
                    }
                    sq8Var.v2 = wf0Var;
                    sq8Var.y2 = true;
                }
            }
        }
        showDialog(sq8Var);
    }

    public final void g4() {
        if (this.H5 != null) {
            dv8 dv8Var = this.R;
            boolean z = ((dv8Var == null || !dv8Var.isAttachedToWindow()) ? (float) pm.M(72.0f) : ((float) pm.M(232.0f)) - (((float) this.a.getMeasuredHeight()) - this.R.getY())) <= 0.0f;
            zn0 zn0Var = this.e6;
            zn0Var.a(z, true);
            float f = zn0Var.e;
            this.H5.setTranslationY(pm.Y1(f, pm.M(60.0f), 0));
            this.H5.setAlpha(f);
            this.H5.setVisibility(f <= 0.0f ? 4 : 0);
            c41 c41Var = c41.x;
            if (c41Var != null) {
                c41Var.l();
            }
        }
    }

    public float getAvatarAnimationProgress() {
        return this.W1;
    }

    @Override // gr5
    public final li8 getCloseIntoObject() {
        return null;
    }

    @Override // gr5
    public final String getInitialSearchString() {
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final um0 getItemOptionsGlassColors() {
        return this.Q5;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final wue getResourceProvider() {
        return this.D0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        if (this.D0 != null) {
            return null;
        }
        q20 q20Var = new q20(this, (byte) 15);
        ArrayList arrayList = new ArrayList();
        dv8 dv8Var = this.R;
        if (dv8Var != null) {
            arrayList.addAll(dv8Var.getThemeDescriptions());
        }
        arrayList.add(new dwe(this.g1, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.U6));
        arrayList.add(new dwe(this.i0, 0, (Class[]) null, (Paint) null, new Drawable[]{this.t0}, (cwe) null, ave.X7));
        arrayList.add(new dwe(this.s, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.fi));
        arrayList.add(new dwe(this.s, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.gi));
        arrayList.add(new dwe(this.s, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.hi));
        arrayList.add(new dwe(this.a, 262144, new Class[]{rre.class}, new String[]{"textView"}, (Drawable[]) null, (cwe) null, ave.r6));
        arrayList.add(new dwe(this.a, 262144, new Class[]{rre.class}, new String[]{"textView"}, (Drawable[]) null, (cwe) null, ave.j7));
        arrayList.add(new dwe(this.a, 262144, new Class[]{rre.class}, new String[]{"textView"}, (Drawable[]) null, (cwe) null, ave.i6));
        arrayList.add(new dwe(this.a, 262144, new Class[]{rre.class}, new String[]{"textView"}, (Drawable[]) null, (cwe) null, ave.o6));
        arrayList.add(new dwe(this.a, 262144, new Class[]{rre.class}, new String[]{"imageView"}, (Drawable[]) null, (cwe) null, ave.p6));
        arrayList.add(new dwe(this.a, 0, new Class[]{wfa.class}, new String[]{"detailTextView"}, (Drawable[]) null, (cwe) null, ave.t6));
        int i = ave.Bi;
        arrayList.add(new dwe(this.a, 0, new Class[]{wfa.class}, new String[]{"yesButton"}, (Drawable[]) null, (cwe) null, i));
        int i2 = ave.xi;
        arrayList.add(new dwe(this.a, 131072, new Class[]{wfa.class}, new String[]{"yesButton"}, (Drawable[]) null, (cwe) null, i2));
        int i3 = ave.zi;
        arrayList.add(new dwe(this.a, 196608, new Class[]{wfa.class}, new String[]{"yesButton"}, (Drawable[]) null, (cwe) null, i3));
        arrayList.add(new dwe(this.a, 0, new Class[]{wfa.class}, new String[]{"noButton"}, (Drawable[]) null, (cwe) null, i));
        arrayList.add(new dwe(this.a, 131072, new Class[]{wfa.class}, new String[]{"noButton"}, (Drawable[]) null, (cwe) null, i2));
        arrayList.add(new dwe(this.a, 196608, new Class[]{wfa.class}, new String[]{"noButton"}, (Drawable[]) null, (cwe) null, i3));
        arrayList.add(new dwe(this.a, 0, new Class[]{iu7.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, ave.G6));
        arrayList.add(new dwe(this.a, 0, new Class[]{iu7.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, ave.H6));
        arrayList.add(new dwe(this.a, 0, new Class[]{whf.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, q20Var, ave.h6));
        boolean z = this.j6;
        ts1 ts1Var = this.f;
        Drawable drawable = this.L;
        if (z) {
            arrayList.add(new dwe(ts1Var, 0, (Class[]) null, (Paint) null, new Drawable[]{drawable}, (cwe) null, ave.xj));
            arrayList.add(new dwe(this.f, 0, (Class[]) null, (Paint) null, new Drawable[]{this.y}, (cwe) null, ave.X5));
            return arrayList;
        }
        arrayList.add(new dwe(ts1Var, 0, (Class[]) null, (Paint) null, new Drawable[]{drawable}, (cwe) null, ave.ji));
        arrayList.add(new dwe(this.f, 0, (Class[]) null, (Paint) null, new Drawable[]{this.y}, (cwe) null, ave.ii));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getThemedColor(int i) {
        return ave.u0(i, this.D0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Drawable getThemedDrawable(String str) {
        wue wueVar = this.D0;
        Drawable drawable = wueVar != null ? wueVar.getDrawable(str) : null;
        return drawable != null ? drawable : super.getThemedDrawable(str);
    }

    @Override // qka
    public final boolean h0() {
        return this.D1;
    }

    public final void h2() {
        iqb iqbVar = this.I2;
        if (iqbVar == null || !iqbVar.megagroup) {
            return;
        }
        lqb lqbVar = this.y2;
        if (!(lqbVar instanceof mqb) || lqbVar.participants == null) {
            return;
        }
        for (int i = 0; i < this.y2.participants.participants.size(); i++) {
            ksb ksbVar = this.y2.participants.participants.get(i);
            this.F1.k(ksbVar.user_id, ksbVar);
        }
    }

    public final void h3(boolean z) {
        boolean c0 = gd2.c0(this.I2);
        iqb iqbVar = this.I2;
        sk.r(this, false, iqbVar, null, false, c0 || z || (iqbVar != null && iqbVar.creator), z, !c0, new eu8(this, (byte) 11));
    }

    public final void h4() {
        wj5 wj5Var = this.W6;
        if (wj5Var != null) {
            wj5Var.q(0.0f, (this.f.getScaleX() * this.f.getRightDrawableX()) + this.f.getX() + (-wj5Var.getPaddingLeft()));
            float W1 = pm.W1(this.p2, this.q2);
            this.W6.setTranslationY(((this.f.getY() + (-r2.getPaddingBottom())) - pm.M(24.0f)) + pm.Y1(W1, pm.M(6.0f), -pm.M(12.0f)));
            this.W6.i(en2.f(W1, this.X6, 1342177280));
            boolean z = this.T1 >= ((float) pm.M(82.0f));
            Boolean bool = this.Y6;
            if (bool == null || bool.booleanValue() != z) {
                ViewPropertyAnimator animate = this.W6.animate();
                this.Y6 = Boolean.valueOf(z);
                qp8.u(animate.alpha(z ? 1.0f : 0.0f), t43.g, 200L);
            }
        }
    }

    public final boolean i2() {
        fo5 fo5Var;
        if (this.M1 == 0 || (fo5Var = this.parentLayout) == null || fo5Var.getFragmentStack() == null || this.parentLayout.getFragmentStack().size() < 2 || !(this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2) instanceof wu1)) {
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
        drawable.setColorFilter(new PorterDuffColorFilter(ave.u0(ave.z8, this.D0), PorterDuff.Mode.SRC_IN));
        this.l7 = drawable;
        Drawable drawable2 = getParentActivity().getDrawable(R.drawable.msg_gallery_locked2);
        drawable2.setColorFilter(new PorterDuffColorFilter(en2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
        this.Y0.setIcon(new sa8(drawable, drawable2, pm.M(1.0f), -pm.M(1.0f)));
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
            u0 = ave.u0(ave.q8, this.D0);
        } else if (this.j6 || this.R5 > 0.5f) {
            u0 = ave.u0(ave.X5, this.D0);
        } else {
            wf7 wf7Var = this.B6;
            u0 = wf7Var != null ? wf7Var.d(ave.I.o()) : ave.u0(ave.m8, this.D0);
        }
        return en2.h(u0) > 0.699999988079071d;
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
        dv8 dv8Var;
        if (this.z0 != null && motionEvent != null) {
            float[] fArr = this.u6;
            p2(fArr);
        }
        fc5 fc5Var = this.r0;
        Rect rect = this.P2;
        if (fc5Var != null && fc5Var.getVisibility() == 0 && this.r0.getRealCount() > 1) {
            this.r0.getHitRect(rect);
            if (motionEvent != null) {
            }
        }
        if (this.V4 != -1 && (dv8Var = this.R) != null) {
            if (dv8Var.B0()) {
                this.R.getHitRect(rect);
                if (motionEvent == null || rect.contains((int) motionEvent.getX(), ((int) motionEvent.getY()) - this.actionBar.getMeasuredHeight())) {
                    dv8 dv8Var2 = this.R;
                    return dv8Var2.getSelectedTab() == dv8Var2.z0.getFirstTabId();
                }
            }
            return false;
        }
        return true;
    }

    @Override // gn6
    public final k45 j() {
        return getBaseSimpleGlass().e();
    }

    public final void j2() {
        if (this.a == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b0.getLayoutParams();
        float f = vp1.f(layoutParams.width, this.f2, 0.5f, this.a.getMeasuredWidth() / 2.0f);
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

    public final int k2() {
        if (this.h1 == 0 || this.u0 == null || this.v1) {
            return pm.M(74 + ((this.T4 || this.U4) ? 25 : 0));
        }
        return 0;
    }

    public final void k3(boolean z) {
        float f;
        float f2;
        wf0 currentItemView;
        float f3;
        float f4;
        lqb lqbVar;
        this.glassEngine.g();
        int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? pm.m : 0);
        float Q1 = Q1();
        p4();
        fv8 fv8Var = this.a;
        if (fv8Var != null && !this.J1) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) fv8Var.getLayoutParams();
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
                this.d0.o(2, (!gd2.T(this.I2) || this.I2.megagroup || (lqbVar = this.y2) == null || lqbVar.linked_chat_id == 0) ? false : true);
            }
            I4(z);
            float translationY = this.actionBar.getTranslationY() + (loa.w(Q1, 1.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f, this.actionBar.getOccupyStatusBar() ? pm.m : 0) - pm.M(21.0f));
            if (this.J1) {
                this.e2 = translationY;
            } else {
                mz8 mz8Var = this.x0;
                if (mz8Var != null) {
                    f4 = -pm.M(29.0f);
                    gs7 gs7Var = mz8Var.n;
                    if (gs7Var != null && gs7Var.c) {
                        f4 = gs7Var.e.centerY();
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
                float z2 = zo6.z(f5 - f6, (this.a.getMeasuredWidth() - currentActionBarHeight) - s2(), 1.0f, 0.0f);
                this.l2 = z2;
                f2 = 18.0f;
                this.f2 = (pm.V1(2.2857144f, 3.2857144f, Math.min(1.0f, z2 * 3.0f)) / 100.0f) * 42.0f;
                this.g2 = 0.0f;
                qv8 qv8Var = this.y0;
                if (qv8Var != null) {
                    qv8Var.invalidate();
                }
                iz8 iz8Var = this.z0;
                if (iz8Var != null) {
                    iz8Var.invalidate();
                }
                float min = Math.min(pm.O(2000.0f), Math.max(pm.O(1100.0f), Math.abs(this.m2))) / pm.O(1100.0f);
                k2();
                boolean z3 = this.s2;
                int i = ws7.A4;
                float[] fArr = this.q2;
                if (!z3 || (!this.J0 && this.l2 < 0.33f)) {
                    if (this.t2) {
                        this.t2 = false;
                        ws7.e().k(i, Boolean.TRUE);
                        u4(true);
                        woa woaVar = this.W0;
                        if (woaVar != null) {
                            woaVar.u(21);
                            if (this.u0 != null) {
                                this.W0.u(33);
                                this.W0.u(34);
                                this.W0.u(35);
                                this.W0.T(36);
                                this.W0.T(31);
                            }
                        }
                        woa woaVar2 = this.X0;
                        if (woaVar2 != null) {
                            woaVar2.setEnabled(!this.C1);
                        }
                        this.Q.f(false, min);
                        this.s0.b(min);
                        this.n2.cancel();
                        this.i0.getImageReceiver().x0 = true;
                        this.i0.getImageReceiver().u0(false);
                        float W1 = pm.W1(this.p2, fArr);
                        fArr[0] = W1;
                        fArr[1] = 0.0f;
                        this.n2.setInterpolator(t43.j);
                        boolean z4 = this.r2;
                        ValueAnimator valueAnimator = this.n2;
                        if (z4) {
                            valueAnimator.setDuration(0L);
                        } else {
                            valueAnimator.setDuration((long) ((W1 * 250.0f) / min));
                        }
                        this.g1.setBackgroundColor(ave.u0(ave.U6, this.D0));
                        if (!this.L0 && (currentItemView = this.r0.getCurrentItemView()) != null) {
                            boolean z5 = currentItemView.getImageReceiver().s() instanceof qkf;
                            ov8 ov8Var = this.i0;
                            if (z5) {
                                ov8Var.e0 = false;
                            } else {
                                ov8Var.e0 = true;
                                ov8Var.setForegroundImageDrawable(currentItemView.getImageReceiver().t());
                            }
                        }
                        this.n2.addListener(new rv8(this, (byte) 5));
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
                            woa woaVar3 = this.W0;
                            if (K2) {
                                woaVar3.u(21);
                            } else {
                                woaVar3.T(21);
                            }
                            if (this.u0 != null) {
                                this.W0.T(36);
                                this.W0.T(34);
                                this.W0.T(35);
                                this.W0.u(33);
                                this.W0.u(31);
                            }
                        }
                        woa woaVar4 = this.X0;
                        if (woaVar4 != null) {
                            woaVar4.setEnabled(false);
                        }
                        this.t2 = true;
                        ws7.e().k(i, Boolean.TRUE);
                        u4(true);
                        this.Q.f(true, min);
                        this.s0.b(min);
                        this.r0.setCreateThumbFromParent(true);
                        this.r0.getAdapter().g();
                        this.n2.cancel();
                        float W12 = pm.W1(this.p2, fArr);
                        fArr[0] = W12;
                        fArr[1] = 1.0f;
                        qv8 qv8Var2 = this.y0;
                        if (qv8Var2 == null || qv8Var2.x.isEmpty()) {
                            this.n2.setInterpolator(t43.j);
                            this.n2.setDuration((long) (((1.0f - W12) * 250.0f) / min));
                        } else {
                            this.n2.setInterpolator(new pa4((byte) 1));
                            this.n2.setDuration((long) ((((1.0f - W12) * 1.3f) * 250.0f) / min));
                        }
                        this.n2.addListener(new rv8(this, (byte) 4));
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
            boolean z6 = this.J1;
            if (z6 && this.M1 == 2) {
                float f8 = this.y6;
                float translationY2 = this.actionBar.getTranslationY() + (((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / f) + (this.actionBar.getOccupyStatusBar() ? pm.m : 0)) - (pm.p * 21.0f));
                this.f.setPivotY(r6.getMeasuredHeight());
                this.f.setScaleX(1.38f);
                this.f.setScaleY(1.38f);
                this.f2 = pm.Y1(this.W1, 42, ws7.T1) / 100.0f;
                this.g2 = 0.0f;
                qv8 qv8Var3 = this.y0;
                if (qv8Var3 != null) {
                    qv8Var3.setExpandProgress(1.0f);
                }
                iz8 iz8Var2 = this.z0;
                if (iz8Var2 != null) {
                    iz8Var2.setExpandProgress(1.0f);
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
                ov8 ov8Var2 = this.i0;
                float f9 = this.W1;
                float f10 = this.f2;
                ov8Var2.L = f9;
                ov8Var2.M = f10;
                ov8Var2.K = true;
                this.Q.e(false, f9);
                this.actionBar.L(en2.f(this.W1, this.B6 != null ? -1 : ave.u0(ave.p8, this.D0), -1), false);
                by9 by9Var = this.O;
                if (by9Var != null) {
                    by9Var.b(en2.f(this.W1, ave.u0(ave.b8, this.D0), -1275068417));
                }
                Drawable drawable = this.x;
                if (drawable != null) {
                    drawable.setColorFilter(this.B6 == null ? en2.f(this.W1, ave.u0(ave.ad, this.D0), -1) : -1, PorterDuff.Mode.MULTIPLY);
                }
                n43 n43Var = this.M;
                if (n43Var != null) {
                    n43Var.a(this.W1);
                    this.f.invalidate();
                }
                n43 n43Var2 = this.N;
                if (n43Var2 != null) {
                    n43Var2.a(this.W1);
                    this.f.invalidate();
                }
                k4(this.W1);
                FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.b0.getLayoutParams();
                layoutParams3.width = (int) pm.V1(pm.O(100.0f), this.a.getMeasuredWidth() / this.f2, this.W1);
                layoutParams3.height = (int) pm.V1(pm.O(100.0f), (this.T1 + currentActionBarHeight) / this.f2, this.W1);
                this.b0.requestLayout();
                h4();
            } else if (f5 <= f6) {
                if (z6) {
                    this.f2 = pm.Y1(Q1, 42, 96) / 100.0f;
                    this.g2 = 0.0f;
                    f3 = 1.0f;
                } else {
                    mz8 mz8Var2 = this.x0;
                    this.f2 = pm.V1(mz8Var2 != null ? mz8Var2.getHiddenAvatarSizeDp() : 24.0f, 96.0f, Q1) / 100.0f;
                    f3 = 1.0f;
                    this.g2 = 1.0f - Q1;
                }
                du8 du8Var = this.d0;
                if (du8Var != null) {
                    if (this.J1) {
                        du8Var.setAlpha(this.W1);
                    } else {
                        du8Var.setAlpha(f3);
                    }
                }
                qv8 qv8Var4 = this.y0;
                if (qv8Var4 != null) {
                    qv8Var4.invalidate();
                }
                iz8 iz8Var3 = this.z0;
                if (iz8Var3 != null) {
                    iz8Var3.w = this.J1;
                    float l = Utilities.l((Q1 - 0.3f) / 0.7f);
                    if (iz8Var3.s != l) {
                        iz8Var3.s = l;
                        iz8Var3.invalidate();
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
                    rv8 rv8Var = this.q6;
                    valueAnimator4.removeListener(rv8Var);
                    this.n2.addListener(rv8Var);
                }
                float O = ((pm.O(8.0f) + (this.b0.getScaleY() * this.b0.getHeight())) * (this.J1 ? this.W1 : Q1)) + ((float) Math.floor(translationY));
                this.i2 = of4.A(1.0f, this.W1, 0.0f, (pm.M(7.0f) * Q1) + pm.M(1.3f) + O);
                this.k2 = (((float) Math.floor(pm.p * 11.0f)) * Q1) + O + pm.M(24.0f);
                float M3 = this.J1 ? (this.y6 - pm.M(109.0f)) + pm.M(48.0f) : -pm.O(46.0f);
                hx8 hx8Var = this.U6;
                if (hx8Var != null) {
                    hx8Var.setAlpha((int) (255.0f * Q1));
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
                        pv8 pv8Var = this.r;
                        pv8Var.setTranslationY(((1.0f - Q1) * x2()) + pv8Var.getTranslationY());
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
        wf7 wf7Var = this.B6;
        if (wf7Var != null) {
            U0 = en2.f(0.25f, wf7Var.m(ave.I.o()), -1);
        } else {
            U0 = pm.U0(this.i6, 1.0f, ave.u0(ave.ii, this.D0), ave.u0(ave.xj, this.D0));
        }
        int f2 = en2.f(f, U0, -1);
        int i = ave.xj;
        int f3 = en2.f(Math.max(this.i6, this.R5), f2, ave.u0(i, this.D0));
        cn cnVar = this.J;
        if (cnVar != null) {
            cnVar.k(Integer.valueOf(f3));
        }
        cn cnVar2 = this.K;
        if (cnVar2 != null) {
            cnVar2.k(Integer.valueOf(en2.f(this.i6, en2.f(f, U0, -1711276033), ave.u0(i, this.D0))));
        }
        this.h0.setColor(f3);
        this.A6 = f;
    }

    public final int l2(ImageReceiver imageReceiver) {
        return imageReceiver.s() instanceof qkf ? ((qkf) imageReceiver.s()).a.a() : pm.p(this.i0.getImageReceiver().m());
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
                poa poaVar = this.simpleActionBar;
                int max = M - (((int) Math.max(pm.M(64.0f), (poaVar == null ? poaVar.E().getTargetPillWidth() : pm.M(46.0f)) + pm.M(18.0f))) << 1);
                int i4 = (int) (max / (i == 0 ? scaleX : 1.0f));
                if (i == 0) {
                    i2 = i;
                } else {
                    int M2 = M - (pm.M(18.0f) << 1);
                    int i5 = (int) (M2 / f2);
                    i2 = M2;
                    i = i5;
                }
                t43 t43Var = t43.i;
                int Y1 = pm.Y1(t43Var.getInterpolation(f), i4, i);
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
                int Y12 = pm.Y1(t43Var.getInterpolation(f), max, i2);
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
        poa poaVar2 = this.simpleActionBar;
        int max2 = M - (((int) Math.max(pm.M(64.0f), (poaVar2 == null ? poaVar2.E().getTargetPillWidth() : pm.M(46.0f)) + pm.M(18.0f))) << 1);
        int i42 = (int) (max2 / (i == 0 ? scaleX : 1.0f));
        if (i == 0) {
        }
        t43 t43Var2 = t43.i;
        int Y13 = pm.Y1(t43Var2.getInterpolation(f), i42, i);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
        int i62 = layoutParams3.width;
        layoutParams3.width = (int) Math.ceil(Y13);
        if (z) {
        }
        int Y122 = pm.Y1(t43Var2.getInterpolation(f), max2, i2);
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
            cnVar2.g(null, false);
        }
        j4();
        return this.K;
    }

    public final void m4() {
        if (this.t1 || !gd2.c0(this.I2)) {
            return;
        }
        vu7 notificationsController = getNotificationsController();
        notificationsController.getMessagesStorage().a.b(new bf2((Object) notificationsController, -this.i1, (Object) new xu8(this, (byte) 0), (byte) 6));
    }

    @Override // qka
    public final boolean n(ksb ksbVar, boolean z, boolean z2, View view) {
        boolean z3;
        boolean z4;
        String str;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        iqb iqbVar;
        boolean z11;
        TLRPC.ChannelParticipant channelParticipant;
        boolean z12;
        byte b = 0;
        if (getParentActivity() != null) {
            if (z) {
                s8d b2 = getMessagesController().b2(Long.valueOf(ksbVar.user_id));
                if (b2 != null) {
                    long j = ksbVar.user_id;
                    this.E2 = j;
                    boolean z13 = j == getUserConfig().e();
                    if (gd2.T(this.I2)) {
                        channelParticipant = ((TLRPC.TL_chatChannelParticipant) ksbVar).channelParticipant;
                        str = channelParticipant.rank;
                        z7 = channelParticipant instanceof TLRPC.TL_channelParticipantCreator;
                        z6 = z7 || (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin);
                        z3 = z13;
                        getMessagesController().b2(Long.valueOf(ksbVar.user_id));
                        z9 = gd2.w(4, this.I2);
                        z10 = gd2.w(25, this.I2) && (!z6 || ((!z7 && channelParticipant.can_edit) || z3));
                        if (z7 || ((channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !channelParticipant.can_edit)) {
                            z9 = false;
                            z10 = false;
                        }
                        if ((z3 || (channelParticipant instanceof TLRPC.TL_channelParticipantSelf)) && gd2.h(this.I2)) {
                            z10 = true;
                        }
                        z8 = gd2.w(2, this.I2) && (!((channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) || z7) || channelParticipant.can_edit);
                        iqbVar = this.I2;
                        z4 = true;
                        z11 = iqbVar.gigagroup ? false : z8;
                        z5 = channelParticipant instanceof TLRPC.TL_channelParticipantAdmin;
                    } else {
                        z3 = z13;
                        z4 = true;
                        str = ksbVar.rank;
                        z5 = ksbVar instanceof msb;
                        z6 = z5 || (ksbVar instanceof osb);
                        z7 = ksbVar instanceof osb;
                        iqb iqbVar2 = this.I2;
                        z8 = iqbVar2.creator || ((ksbVar instanceof lsb) && (gd2.w(2, iqbVar2) || ksbVar.inviter_id == getUserConfig().e()));
                        iqb iqbVar3 = this.I2;
                        z9 = iqbVar3.creator;
                        z10 = (gd2.w(25, iqbVar3) && (!z6 || ((!z7 && ksbVar.inviter_id == getUserConfig().e()) || z3))) || (z3 && gd2.h(this.I2));
                        iqbVar = this.I2;
                        z11 = iqbVar.creator;
                        channelParticipant = null;
                    }
                    if (!z3) {
                        z12 = z8;
                    } else if (gd2.h(iqbVar) || (z6 && gd2.w(25, this.I2))) {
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
                    hu8 hu8Var = new hu8(this, channelParticipant2, b2, ksbVar, z15, str);
                    String str2 = str;
                    Drawable c1 = view.getParent() instanceof rb9 ? ((rb9) view.getParent()).c1(view, false) : null;
                    wx5 K = wx5.K(this, view);
                    K.Z(c1);
                    K.w = false;
                    K.l(R.drawable.msg_discussion, rf6.M0(2131745124, null), new iu8(this, b2, b), !z3);
                    if (!z3 && (z9 || z10 || z11 || z12)) {
                        K.k();
                    }
                    K.l((z6 || !TextUtils.isEmpty(str2)) ? R.drawable.menu_tag_edit : R.drawable.menu_tag_plus, rf6.M0(z6 ? 2131751225 : TextUtils.isEmpty(str2) ? 2131754393 : 2131751198, null), new d27(this, b2, str2, z6, z7), z10);
                    K.l(R.drawable.msg_admins, rf6.M0(z15 ? 2131751227 : 2131745070, null), new ke8(hu8Var, (byte) 27), z9);
                    K.l(R.drawable.msg_permissions, rf6.M0(2131752483, null), new li7(this, channelParticipant2, ksbVar, b2, hu8Var, (byte) 12), z11);
                    K.m(R.drawable.msg_remove, new as8(this, ksbVar, (byte) 8), rf6.M0(2131748697, null), z12, true);
                    K.j0 = ws7.T2;
                    K.c0();
                    return z4;
                }
            } else if (ksbVar.user_id != getUserConfig().e()) {
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", ksbVar.user_id);
                bundle.putBoolean("preload_messages", true);
                presentFragment(new ProfileActivity(bundle, null));
                return true;
            }
        }
        return false;
    }

    public final void n2(boolean z) {
        bm6 bm6Var;
        if (this.E1 || (bm6Var = this.F1) == null || this.y2 == null) {
            return;
        }
        this.E1 = true;
        final int i = (bm6Var.m() == 0 || !z) ? 0 : ws7.W4;
        final w2e w2eVar = new w2e();
        w2eVar.channel = getMessagesController().j1(this.i1);
        w2eVar.filter = new dqb((byte) 3);
        w2eVar.offset = z ? 0 : this.F1.m();
        w2eVar.limit = ws7.d3;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(w2eVar, new RequestDelegate() { // from class: yu8
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, jxb jxbVar) {
                RectF rectF = ProfileActivity.o7;
                pm.i3(new fu8(ProfileActivity.this, jxbVar, tLObject, w2eVar, (byte) 1), i);
            }
        }), this.classGuid);
    }

    public final void n3(boolean z) {
        s8d b2 = getMessagesController().b2(Long.valueOf(this.h1));
        if (b2 != null) {
            if (this.v2 && !gg7.O2(b2)) {
                if (!this.n1 || z) {
                    sk.r(this, false, this.I2, b2, this.H2 != null, true, false, true, new zu8(this, b2));
                    return;
                } else {
                    getMessagesController().y5(new l96(this, (byte) 27), this.h1);
                    finishFragment();
                    return;
                }
            }
            if (this.n1) {
                getMessagesController().y5(null, this.h1);
                if (j41.a(this)) {
                    j41.d(this, false).j();
                    return;
                }
                return;
            }
            if (this.o1) {
                sk.g0(this, this.h1, b2, null, this.H2, false, null, new bg1(this, (byte) 5), this.D0);
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.D0, getParentActivity());
            String M0 = rf6.M0(2131753646, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = pm.X2(rf6.a0("AreYouSureBlockContact2", null, 2131754072, uv2.m(0, b2.first_name, b2.last_name)));
            alertDialog$Builder.j(rf6.M0(2131753647, null), new eu8(this, (byte) 10));
            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
            showDialog(bfVar);
            TextView textView = (TextView) bfVar.d(-1);
            if (textView != null) {
                bwe.X(textView, ave.k7, this.D0);
            }
        }
    }

    public final void n4(float f) {
        xw8 xw8Var;
        ValueAnimator valueAnimator;
        if (this.t2 || ((xw8Var = this.Q) != null && (valueAnimator = xw8Var.h) != null && valueAnimator.isRunning())) {
            ViewGroup.LayoutParams layoutParams = this.Q.getLayoutParams();
            layoutParams.width = this.a.getMeasuredWidth();
            layoutParams.height = (int) (this.T1 + f);
            this.Q.requestLayout();
        }
        jx8 jx8Var = this.g1;
        if (jx8Var != null) {
            jx8Var.I.setTranslate(0.0f, this.e2 - jx8Var.y);
            jx8 jx8Var2 = this.g1;
            RadialGradient radialGradient = jx8Var2.H;
            if (radialGradient != null) {
                radialGradient.setLocalMatrix(jx8Var2.I);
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

    public final cn o2(rwb rwbVar, boolean z) {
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
        if (rwbVar instanceof swb) {
            swb swbVar = (swb) rwbVar;
            if ((swbVar.flags & 1) == 0 || swbVar.until > ((int) (System.currentTimeMillis() / 1000))) {
                this.J.j(swbVar.document_id, z);
                this.J.m(false, z);
            } else {
                this.J.g(w2(), z);
                this.J.m(false, z);
            }
        } else if (rwbVar instanceof twb) {
            twb twbVar = (twb) rwbVar;
            if ((twbVar.flags & 1) == 0 || twbVar.until > ((int) (System.currentTimeMillis() / 1000))) {
                this.I = Long.valueOf(twbVar.collectible_id);
                this.J.j(twbVar.document_id, z);
                this.J.m(true, z);
            } else {
                this.J.g(w2(), z);
                this.J.m(false, z);
            }
        } else {
            this.J.g(w2(), z);
            this.J.m(false, z);
        }
        j4();
        return this.J;
    }

    public final void o3(boolean z) {
        boolean z2 = false;
        if (this.h1 != 0) {
            s8d b2 = getMessagesController().b2(Long.valueOf(this.h1));
            if (b2 != null) {
                t8d t8dVar = this.z2;
                if (t8dVar != null && t8dVar.video_calls_available) {
                    z2 = true;
                }
                pei.m(b2, z, z2, getParentActivity(), this.z2, getAccountInstance());
                return;
            }
            return;
        }
        if (this.i1 != 0) {
            ed2 i1 = getMessagesController().i1(this.i1, false, null);
            iqb iqbVar = this.I2;
            if (i1 != null) {
                pei.l(iqbVar, null, false, null, getParentActivity(), this, getAccountInstance());
                return;
            }
            l5 accountInstance = getAccountInstance();
            if (getParentActivity() != null) {
                oz5.y0(getParentActivity(), -iqbVar.id, accountInstance, new da8((Object) iqbVar, (Object) this, (Object) accountInstance, (byte) 20));
            }
        }
    }

    public final void o4() {
        float min = Math.min(this.g2, 0.25f) / 0.25f;
        boolean z = this.t1;
        mz8 mz8Var = this.x0;
        if (z) {
            mz8Var.setAlpha(1.0f - min);
            this.x0.setBlurIntensity(0.0f);
            this.x0.setGooeyEnabled(false);
            this.x0.setVisibility(this.g2 >= 1.0f ? 8 : 0);
        } else {
            mz8Var.setHideProgress(this.g2);
        }
        qv8 qv8Var = this.y0;
        if (qv8Var != null && this.M1 != 2) {
            float f = this.g2;
            qv8Var.setAlpha(f > 0.0f ? pm.V1(1.0f, 0.0f, pm.B1(f, 0.0f, 0.5f)) : 1.0f);
        }
        q4();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        hr5 hr5Var = this.u0;
        if (hr5Var != null) {
            hr5Var.h(i, i2, intent);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        dv8 dv8Var;
        eka ekaVar;
        if (super.onBackPressed(z)) {
            dv8 dv8Var2 = this.R;
            if (dv8Var2 == null || (ekaVar = dv8Var2.z0) == null || !ekaVar.s0) {
                if (dv8Var2 == null || !dv8Var2.v0()) {
                    if (this.V4 == -1 || (dv8Var = this.R) == null || !dv8Var.r1) {
                        return this.actionBar.isEnabled();
                    }
                    if (z) {
                        dv8Var.E(true);
                    }
                } else if (z) {
                    if (!this.R.j0()) {
                        this.R.J();
                        return false;
                    }
                    if (getParentActivity() != null && this.visibleDialog == null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.D0, getParentActivity());
                        String M0 = rf6.M0(2131745807, null);
                        bf bfVar = alertDialog$Builder.a;
                        bfVar.V = M0;
                        bfVar.X = rf6.M0(2131745808, null);
                        alertDialog$Builder.j(rf6.M0(2131751329, null), new eu8(this, (byte) 6));
                        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                        showDialog(bfVar);
                        TextView textView = (TextView) bfVar.d(-1);
                        if (textView != null) {
                            bwe.X(textView, ave.k7, this.D0);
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
        dv8 dv8Var = this.R;
        if (dv8Var != null) {
            dv8Var.onConfigurationChanged(configuration);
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
    
        if (((kpa) r0.getSubtitleTextView()).getLeftDrawable() != null) goto L190;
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
        ox8 ox8Var;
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
        iqb iqbVar;
        jl3 jl3Var;
        ek3 ek3Var;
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
                fo5 fo5Var = this.parentLayout;
                if (fo5Var != null && fo5Var.getFragmentStack().size() >= 2) {
                    Object obj2 = (org.telegram.ui.ActionBar.e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2);
                    if (obj2 instanceof lz1) {
                        this.v5 = (lz1) obj2;
                    }
                    if (obj2 instanceof hn6) {
                        obj2 = ((hn6) obj2).Q;
                    }
                    if ((obj2 instanceof jl3) && (ek3Var = (jl3Var = (jl3) obj2).K3) != null) {
                        lk3 lk3Var = ek3Var.a;
                        if (qp8.B(lk3Var)) {
                            this.u5 = jl3Var;
                            this.v5 = lk3Var;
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
                lz1 lz1Var = this.v5;
                boolean z3 = (lz1Var instanceof wu1) && ((wu1) lz1Var).e != null;
                if (lz1Var != null) {
                    ImageView imageView5 = this.m0;
                    if (imageView5 != null) {
                        if (!(lz1Var instanceof wu1) || (iqbVar = ((wu1) lz1Var).e) == null || iqbVar.linked_community_id == 0) {
                            imageView5.setTag(null);
                            this.m0.setVisibility(8);
                        } else {
                            imageView5.setTag(1);
                            this.m0.setVisibility(0);
                        }
                    }
                    if (this.p0 != null) {
                        lz1 lz1Var2 = this.v5;
                        if ((lz1Var2 instanceof wu1) && gd2.p0(((wu1) lz1Var2).e)) {
                            this.l0.setTag(null);
                            this.l0.setVisibility(8);
                        } else {
                            TLRPC.EncryptedChat encryptedChat = this.H2;
                            if (encryptedChat != null) {
                                this.p0.b(encryptedChat.ttl);
                                this.l0.setTag(1);
                                this.l0.setVisibility(0);
                            } else {
                                t8d t8dVar = this.z2;
                                if (t8dVar != null) {
                                    this.p0.b(t8dVar.ttl_period);
                                    if (!this.N1 || this.z2.ttl_period == 0) {
                                        this.l0.setTag(null);
                                        this.l0.setVisibility(8);
                                    } else {
                                        this.l0.setTag(1);
                                        this.l0.setVisibility(0);
                                    }
                                } else {
                                    lqb lqbVar = this.y2;
                                    if (lqbVar != null) {
                                        this.p0.b(lqbVar.ttl_period);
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
                    d79 d79Var = this.s;
                    if (d79Var != null && d79Var.getTag() == null) {
                        this.s.setScaleX(0.2f);
                        this.s.setScaleY(0.2f);
                        this.s.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.s, (Property<d79, Float>) View.SCALE_X, f));
                        arrayList.add(ObjectAnimator.ofFloat(this.s, (Property<d79, Float>) View.SCALE_Y, f));
                        arrayList.add(ObjectAnimator.ofFloat(this.s, (Property<d79, Float>) View.ALPHA, f));
                    }
                    qv8 qv8Var = this.y0;
                    if (qv8Var != null && this.M1 == 2) {
                        qv8Var.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.y0, (Property<qv8, Float>) View.ALPHA, f));
                    }
                    if (this.M1 == 2) {
                        this.v0 = l2(this.i0.getImageReceiver());
                        this.f.setTextColor(-1);
                        this.r.setTextColor(-1275068417);
                        this.actionBar.K(1090519039, false);
                        hx8 hx8Var = this.U6;
                        if (hx8Var != null) {
                            hx8Var.a(603979775);
                        }
                        xw8 xw8Var = this.Q;
                        xw8Var.I = true;
                        xw8Var.setVisibility(0);
                    }
                    byte b2 = this.M1;
                    ts1 ts1Var = this.f;
                    if (b2 == 2) {
                        ts1Var.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.f, (Property<ts1, Float>) View.ALPHA, f));
                    } else {
                        ts1Var.setAlpha(f);
                    }
                    if (this.y0 != null) {
                        long a = a();
                        qv8 qv8Var2 = this.y0;
                        if (a > j) {
                            qv8Var2.setAlpha(0.0f);
                            f2 = 1.0f;
                            arrayList.add(ObjectAnimator.ofFloat(this.y0, (Property<qv8, Float>) View.ALPHA, 1.0f));
                        } else {
                            f2 = 1.0f;
                            qv8Var2.setAlpha(1.0f);
                            this.y0.setFragmentTransitionProgress(0.0f);
                            arrayList.add(ObjectAnimator.ofFloat(this.y0, "fragmentTransitionProgress", 1.0f));
                        }
                    } else {
                        f2 = 1.0f;
                    }
                    iz8 iz8Var = this.z0;
                    if (iz8Var != null) {
                        iz8Var.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.z0, (Property<iz8, Float>) View.ALPHA, f2));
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
                        arrayList.add(ObjectAnimator.ofFloat(this.T0, (Property<woa, Float>) View.ALPHA, 1.0f));
                    }
                    if (this.Q0) {
                        this.U0.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.U0, (Property<woa, Float>) View.ALPHA, 1.0f));
                    }
                    if (this.R0) {
                        this.V0.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.V0, (Property<woa, Float>) View.ALPHA, 1.0f));
                    }
                    if (this.b1.getTag() != null) {
                        this.b1.setAlpha(0.0f);
                        f3 = 1.0f;
                        arrayList.add(ObjectAnimator.ofFloat(this.b1, (Property<ImageView, Float>) View.ALPHA, 1.0f));
                    } else {
                        f3 = 1.0f;
                    }
                    ov8 ov8Var = this.i0;
                    if (ov8Var != null) {
                        ov8Var.setCrossfadeProgress(f3);
                        arrayList.add(ObjectAnimator.ofFloat(this.i0, iw8.k0, 0.0f));
                    }
                    kpa F2 = F2();
                    this.k5 = F2;
                    if (F2 != null) {
                        this.f.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.f, (Property<ts1, Float>) View.ALPHA, 1.0f));
                    }
                    lz1 lz1Var3 = this.v5;
                    if (lz1Var3 != null) {
                        o82 r = lz1Var3.r();
                        if (r != null) {
                            l82 l82Var = r.e;
                            View A2 = A2();
                            RectF rectF = this.z6;
                            this.y6 = xrf.c(l82Var, A2, rectF) ? rectF.left : 0.0f;
                            if (r.getSubtitleTextView() instanceof kpa) {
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
                        arrayList.add(ObjectAnimator.ofFloat(this.r, (Property<pv8, Float>) View.ALPHA, 1.0f));
                        z2 = true;
                        setAvatarAnimationProgress(0.0f);
                    } else {
                        z2 = false;
                    }
                    if (!z2) {
                        byte b3 = this.M1;
                        pv8 pv8Var = this.r;
                        if (b3 == 2) {
                            pv8Var.setAlpha(0.0f);
                            arrayList.add(ObjectAnimator.ofFloat(this.r, (Property<pv8, Float>) View.ALPHA, 1.0f));
                        } else {
                            pv8Var.setAlpha(1.0f);
                        }
                    }
                    animatorSet.playTogether(arrayList);
                } else {
                    t7Var = null;
                    this.V1 = this.T1;
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(ObjectAnimator.ofFloat(this, "avatarAnimationProgress", 1.0f, 0.0f));
                    d79 d79Var2 = this.s;
                    if (d79Var2 != null) {
                        arrayList2.add(ObjectAnimator.ofFloat(d79Var2, (Property<d79, Float>) View.SCALE_X, 0.2f));
                        arrayList2.add(ObjectAnimator.ofFloat(this.s, (Property<d79, Float>) View.SCALE_Y, 0.2f));
                        arrayList2.add(ObjectAnimator.ofFloat(this.s, (Property<d79, Float>) View.ALPHA, 0.0f));
                    }
                    if (this.M1 == 2) {
                        arrayList2.add(ObjectAnimator.ofFloat(this.f, (Property<ts1, Float>) View.ALPHA, 0.0f));
                    }
                    qv8 qv8Var3 = this.y0;
                    if (qv8Var3 != null) {
                        if (this.l1 > 0) {
                            arrayList2.add(ObjectAnimator.ofFloat(qv8Var3, (Property<qv8, Float>) View.ALPHA, 0.0f));
                        } else {
                            arrayList2.add(ObjectAnimator.ofFloat(qv8Var3, "fragmentTransitionProgress", 0.0f));
                        }
                    }
                    iz8 iz8Var2 = this.z0;
                    if (iz8Var2 != null) {
                        arrayList2.add(ObjectAnimator.ofFloat(iz8Var2, (Property<iz8, Float>) View.ALPHA, 0.0f));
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
                        arrayList2.add(ObjectAnimator.ofFloat(this.T0, (Property<woa, Float>) View.ALPHA, 0.0f));
                    }
                    if (this.Q0) {
                        this.U0.setAlpha(1.0f);
                        arrayList2.add(ObjectAnimator.ofFloat(this.U0, (Property<woa, Float>) View.ALPHA, 0.0f));
                    }
                    if (this.R0) {
                        this.V0.setAlpha(1.0f);
                        arrayList2.add(ObjectAnimator.ofFloat(this.V0, (Property<woa, Float>) View.ALPHA, 0.0f));
                    }
                    ImageView imageView6 = this.b1;
                    if (imageView6 != null) {
                        arrayList2.add(ObjectAnimator.ofFloat(imageView6, (Property<ImageView, Float>) View.ALPHA, imageView6.getAlpha(), 0.0f));
                    }
                    ov8 ov8Var2 = this.i0;
                    if (ov8Var2 != null) {
                        arrayList2.add(ObjectAnimator.ofFloat(ov8Var2, iw8.k0, 1.0f));
                    }
                    kpa F22 = F2();
                    this.k5 = F22;
                    if (F22 != null) {
                        arrayList2.add(ObjectAnimator.ofFloat(this.f, (Property<ts1, Float>) View.ALPHA, 0.0f));
                    }
                    org.telegram.ui.ActionBar.e eVar = this.parentLayout.getFragmentStack().size() > 1 ? (org.telegram.ui.ActionBar.e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2) : null;
                    if (eVar instanceof wu1) {
                        wu1 wu1Var = (wu1) eVar;
                        fr1 fr1Var = wu1Var.t1;
                        pm.L(fr1Var, new ky7((Object) this, (Object) fr1Var, (Object) wu1Var, (byte) 27));
                        View subtitleTextView = fr1Var.getSubtitleTextView();
                        if (((subtitleTextView instanceof kpa) && ((kpa) subtitleTextView).getLeftDrawable() != null) || fr1Var.W[0] || M2(fr1Var) || L2(fr1Var)) {
                            this.i5 = fr1Var.getSubtitleTextView();
                            this.j5 = E2();
                            this.c0.invalidate();
                            arrayList2.add(ObjectAnimator.ofFloat(this.r, (Property<pv8, Float>) View.ALPHA, 0.0f));
                            animatorSet.playTogether(arrayList2);
                            ox8Var = this.V6;
                            if (ox8Var != null) {
                                ox8Var.animate().alpha(0.0f).setDuration(200L).setInterpolator(t43.h).start();
                            }
                        }
                        if (this.M1 == 2) {
                            arrayList2.add(ObjectAnimator.ofFloat(this.r, (Property<pv8, Float>) View.ALPHA, 0.0f));
                        }
                        animatorSet.playTogether(arrayList2);
                        ox8Var = this.V6;
                        if (ox8Var != null) {
                        }
                    } else {
                        lz1 lz1Var4 = this.v5;
                        if (lz1Var4 != null && lz1Var4.r() != null) {
                            o82 r2 = this.v5.r();
                            pm.L(r2, new as8(this, r2, (byte) 13));
                            if (M2(r2) || L2(r2)) {
                                this.i5 = r2.getSubtitleTextView();
                                this.j5 = E2();
                                this.c0.invalidate();
                                arrayList2.add(ObjectAnimator.ofFloat(this.r, (Property<pv8, Float>) View.ALPHA, 0.0f));
                                animatorSet.playTogether(arrayList2);
                                ox8Var = this.V6;
                                if (ox8Var != null) {
                                }
                            }
                        }
                        if (this.M1 == 2) {
                        }
                        animatorSet.playTogether(arrayList2);
                        ox8Var = this.V6;
                        if (ox8Var != null) {
                        }
                    }
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new ku8(this, b));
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
                animatorSet.addListener(new z02(this, aVar, t7Var2, runnable, (byte) 4));
                animatorSet.setInterpolator(this.M1 == 2 ? t43.f : new DecelerateInterpolator());
                pm.i3(new mu(animatorSet, (byte) 1), 50L);
                return animatorSet;
            }
        }
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        fv8 fv8Var = this.a;
        if (fv8Var != null) {
            fv8Var.n1();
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
        nla nlaVar;
        ww8 ww8Var;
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
        this.r5 = oc8.i(this.arguments.getString("vcard_phone"), false);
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
                iqb O0 = getMessagesController().O0(Long.valueOf(this.i1));
                this.I2 = O0;
                if (O0 == null) {
                    CountDownLatch countDownLatch = new CountDownLatch(1);
                    getMessagesStorage().a.b(new as8(this, countDownLatch, (byte) 14));
                    try {
                        countDownLatch.await();
                    } catch (Exception e2) {
                        qe4.g(e2, true);
                    }
                    if (this.I2 != null) {
                        getMessagesController().f4(true, this.I2);
                    }
                }
                k44 k44Var = this.b2;
                if (k44Var != null) {
                    k44Var.j();
                }
                if (this.I2.megagroup) {
                    n2(true);
                } else {
                    this.F1 = null;
                }
                getNotificationCenter().b(this, ws7.V);
                getNotificationCenter().b(this, ws7.i1);
                getNotificationCenter().b(this, ws7.x2);
                getNotificationCenter().b(this, ws7.d1);
                getNotificationCenter().b(this, ws7.v3);
                ws7.e().b(this, ws7.K5);
                this.G2 = new ArrayList();
                z4(true);
                if (this.y2 == null) {
                    this.y2 = getMessagesController().P0(this.i1);
                }
                if (gd2.T(this.I2)) {
                    getMessagesController().h3(this.classGuid, this.i1, true);
                } else if (this.y2 == null) {
                    this.y2 = getMessagesStorage().J0(this.i1, false, null, false, false, 0);
                }
                m4();
                e = getUserConfig().e();
                if (this.h1 != e) {
                }
                this.v1 = true;
                nlaVar = this.U;
                if (nlaVar != null) {
                    nlaVar.b(this);
                    this.U = null;
                    nlaVar = null;
                }
                if (nlaVar == null) {
                }
                nlaVar.y.add(this);
                getNotificationCenter().b(this, 2);
                getNotificationCenter().b(this, 1);
                getNotificationCenter().b(this, ws7.s);
                getNotificationCenter().b(this, ws7.u);
                getNotificationCenter().b(this, ws7.z5);
                getNotificationCenter().b(this, ws7.F1);
                getNotificationCenter().b(this, ws7.e0);
                getNotificationCenter().b(this, ws7.E5);
                getNotificationCenter().b(this, ws7.O5);
                getNotificationCenter().b(this, ws7.o3);
                getNotificationCenter().b(this, ws7.o5);
                getNotificationCenter().b(this, ws7.E3);
                getNotificationCenter().b(this, ws7.I3);
                getNotificationCenter().b(this, ws7.g4);
                if (J2()) {
                }
                getNotificationCenter().b(this, ws7.J3);
                getNotificationCenter().b(this, ws7.A1);
                getNotificationCenter().b(this, ws7.l3);
                getNotificationCenter().b(this, ws7.M3);
                getNotificationCenter().b(this, ws7.c4);
                getNotificationCenter().b(this, ws7.d4);
                ws7.e().b(this, ws7.r4);
                C4();
                ww8Var = this.d;
                if (ww8Var != null) {
                }
                if (this.arguments.containsKey("preload_messages")) {
                }
                if (this.h1 != 0) {
                    getConnectionsManager().sendRequest(new twd(), new qu8(this, (byte) 5));
                }
                setBulletinDelegate(new pz(this, (byte) 19));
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
        k44 k44Var2 = this.b2;
        if (k44Var2 != null) {
            k44Var2.j();
        }
        s8d b2 = getMessagesController().b2(Long.valueOf(this.h1));
        if (b2 != null) {
            getNotificationCenter().b(this, ws7.N);
            getNotificationCenter().b(this, ws7.u1);
            getNotificationCenter().b(this, ws7.c0);
            getNotificationCenter().b(this, ws7.a0);
            getNotificationCenter().b(this, ws7.i0);
            getNotificationCenter().b(this, ws7.F0);
            getNotificationCenter().b(this, ws7.G0);
            getNotificationCenter().b(this, ws7.m0);
            ws7.e().b(this, ws7.G4);
            this.n1 = getMessagesController().C0.indexOfKey(this.h1) >= 0;
            if (b2.bot) {
                this.v2 = true;
                cw6 mediaDataController = getMediaDataController();
                long j2 = b2.id;
                mediaDataController.K0(j2, j2, true, this.classGuid, null);
            }
            this.z2 = getMessagesController().c2(this.h1);
            getMessagesController().i3(getMessagesController().b2(Long.valueOf(this.h1)), this.classGuid, true, null);
            this.F1 = null;
            if (iif.D(b2)) {
                hr5 hr5Var = new hr5(0, true, true);
                this.u0 = hr5Var;
                hr5Var.L = true;
                hr5Var.a = this;
                hr5Var.b = this;
                getMediaDataController().A();
                getMessagesController().o3();
                getMessagesController().r3(this.classGuid, getUserConfig().f(), true);
            }
            this.l5 = this.arguments.getInt("actionBarColor", 0);
            e = getUserConfig().e();
            if ((this.h1 != e || this.l1 == e) && !this.v1) {
                this.v1 = true;
            }
            nlaVar = this.U;
            if (nlaVar != null && nlaVar.s != this.j1) {
                nlaVar.b(this);
                this.U = null;
                nlaVar = null;
            }
            if (nlaVar == null) {
                nlaVar = new nla(this);
                this.U = nlaVar;
            }
            nlaVar.y.add(this);
            getNotificationCenter().b(this, 2);
            getNotificationCenter().b(this, 1);
            getNotificationCenter().b(this, ws7.s);
            getNotificationCenter().b(this, ws7.u);
            getNotificationCenter().b(this, ws7.z5);
            getNotificationCenter().b(this, ws7.F1);
            getNotificationCenter().b(this, ws7.e0);
            getNotificationCenter().b(this, ws7.E5);
            getNotificationCenter().b(this, ws7.O5);
            getNotificationCenter().b(this, ws7.o3);
            getNotificationCenter().b(this, ws7.o5);
            getNotificationCenter().b(this, ws7.E3);
            getNotificationCenter().b(this, ws7.I3);
            getNotificationCenter().b(this, ws7.g4);
            if (J2()) {
                oc E0 = getMessagesController().E0();
                E0.g();
                E0.h();
            }
            getNotificationCenter().b(this, ws7.J3);
            getNotificationCenter().b(this, ws7.A1);
            getNotificationCenter().b(this, ws7.l3);
            getNotificationCenter().b(this, ws7.M3);
            getNotificationCenter().b(this, ws7.c4);
            getNotificationCenter().b(this, ws7.d4);
            ws7.e().b(this, ws7.r4);
            C4();
            ww8Var = this.d;
            if (ww8Var != null) {
                ww8Var.f();
            }
            if (this.arguments.containsKey("preload_messages")) {
                getMessagesController().s0(this.h1, 0, null);
            }
            if (this.h1 != 0 && iif.D(getMessagesController().b2(Long.valueOf(this.h1)))) {
                getConnectionsManager().sendRequest(new twd(), new qu8(this, (byte) 5));
            }
            setBulletinDelegate(new pz(this, (byte) 19));
            if (this.h1 != 0 && iif.D(getMessagesController().b2(Long.valueOf(this.h1))) && !this.v1) {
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
        dv8 dv8Var = this.R;
        if (dv8Var != null) {
            dv8Var.S0();
        }
        nla nlaVar = this.U;
        if (nlaVar != null) {
            nlaVar.b(this);
        }
        nla nlaVar2 = this.U;
        if (nlaVar2 != null) {
            nlaVar2.y.remove(this);
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, ws7.s);
        getNotificationCenter().n(this, ws7.u);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, ws7.z5);
        getNotificationCenter().n(this, ws7.F1);
        getNotificationCenter().n(this, ws7.e0);
        getNotificationCenter().n(this, ws7.E5);
        getNotificationCenter().n(this, ws7.O5);
        getNotificationCenter().n(this, ws7.o3);
        getNotificationCenter().n(this, ws7.o5);
        getNotificationCenter().n(this, ws7.E3);
        getNotificationCenter().n(this, ws7.I3);
        getNotificationCenter().n(this, ws7.g4);
        getNotificationCenter().n(this, ws7.J3);
        getNotificationCenter().n(this, ws7.A1);
        getNotificationCenter().n(this, ws7.l3);
        getNotificationCenter().n(this, ws7.M3);
        getNotificationCenter().n(this, ws7.c4);
        getNotificationCenter().n(this, ws7.d4);
        ws7.e().n(this, ws7.r4);
        fc5 fc5Var = this.r0;
        if (fc5Var != null) {
            fc5Var.K();
        }
        wx8 wx8Var = this.q0;
        if (wx8Var != null) {
            wx8Var.c();
        }
        this.r6 = null;
        if (this.h1 != 0) {
            getNotificationCenter().n(this, ws7.u1);
            getNotificationCenter().n(this, ws7.N);
            getNotificationCenter().n(this, ws7.c0);
            getNotificationCenter().n(this, ws7.a0);
            getNotificationCenter().n(this, ws7.i0);
            getNotificationCenter().n(this, ws7.F0);
            getNotificationCenter().n(this, ws7.G0);
            getNotificationCenter().n(this, ws7.m0);
            ws7.e().n(this, ws7.G4);
            getMessagesController().m1.remove(Long.valueOf(this.h1));
        } else if (this.i1 != 0) {
            ws7.e().n(this, ws7.K5);
            getNotificationCenter().n(this, ws7.v3);
            getNotificationCenter().n(this, ws7.V);
            getNotificationCenter().n(this, ws7.i1);
            getNotificationCenter().n(this, ws7.x2);
            getNotificationCenter().n(this, ws7.d1);
        }
        ov8 ov8Var = this.i0;
        if (ov8Var != null) {
            ov8Var.setImageDrawable(null);
        }
        hr5 hr5Var = this.u0;
        if (hr5Var != null) {
            hr5Var.c();
        }
        pc5 pc5Var = this.h5;
        if (pc5Var != null) {
            pc5Var.c();
        }
        lx8 lx8Var = this.C2;
        if (lx8Var != null && this.B2) {
            lx8Var.b(true);
            this.C2 = null;
        }
        q71 q71Var = this.M5;
        if (q71Var != null) {
            this.M5 = null;
            pm.h3(q71Var);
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
        hr5 hr5Var = this.u0;
        if (hr5Var != null) {
            hr5Var.i();
        }
        k44 k44Var = this.b2;
        if (k44Var != null) {
            k44Var.g();
        }
        dv8 dv8Var = this.R;
        if (dv8Var != null) {
            dv8Var.w();
            kka kkaVar = dv8Var.M;
            if (kkaVar != null) {
                kkaVar.e = false;
                if (kkaVar.c != null) {
                    kkaVar.a.onPause();
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        boolean z;
        boolean z2;
        hr5 hr5Var = this.u0;
        if (hr5Var != null) {
            hr5Var.j(i, strArr, iArr);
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
                pei.h(getParentActivity(), null, i);
                return;
            } else {
                pei.l(this.I2, null, getMessagesController().i1(this.i1, false, null) == null, null, getParentActivity(), this, getAccountInstance());
                return;
            }
        }
        s8d b2 = getMessagesController().b2(Long.valueOf(this.h1));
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
            pei.h(getParentActivity(), null, i);
            return;
        }
        boolean z3 = i == 102;
        t8d t8dVar = this.z2;
        pei.m(b2, z3, t8dVar != null && t8dVar.video_calls_available, getParentActivity(), this.z2, getAccountInstance());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        s8d b2;
        ti8 ti8Var;
        super.onResume();
        dv8 dv8Var = this.R;
        if (dv8Var != null) {
            dv8Var.U0 = true;
            pla plaVar = dv8Var.n;
            if (plaVar != null) {
                plaVar.f();
            }
            ila ilaVar = dv8Var.s;
            if (ilaVar != null) {
                ilaVar.f();
            }
            jla jlaVar = dv8Var.r;
            if (jlaVar != null) {
                jlaVar.X(false);
            }
            for (int i = 0; i < dv8Var.b0.length; i++) {
                dv8Var.O(i);
            }
            kka kkaVar = dv8Var.M;
            if (kkaVar != null) {
                kkaVar.e = true;
                if (kkaVar.c != null) {
                    kkaVar.a.onResume();
                }
            }
        }
        I2();
        ww8 ww8Var = this.d;
        if (ww8Var != null) {
            this.f5 = true;
            ww8Var.f();
        }
        if (!((ActionBarLayout) this.parentLayout).w() && (ti8Var = this.X) != null && ti8Var.getVisibility() == 0) {
            this.X.setVisibility(8);
            this.X.setBackground(null);
        }
        hr5 hr5Var = this.u0;
        if (hr5Var != null) {
            hr5Var.k();
            setParentActivityTitle(rf6.M0(2131745018, null));
        }
        B4(true);
        View view = this.fragmentView;
        if (view != null) {
            view.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 9));
        }
        ts1 ts1Var = this.f;
        if (ts1Var != null) {
            setParentActivityTitle(ts1Var.getText());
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
        k44 k44Var = this.b2;
        if (k44Var != null) {
            k44Var.a();
        }
        v4();
        k3(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            this.C0.setColor(ave.u0(ave.c6, this.D0));
            d4();
            G4();
            O1();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        poa poaVar;
        if (z && (poaVar = this.simpleActionBar) != null) {
            poaVar.setAlpha(1.0f);
        }
        if (z) {
            if (!z2) {
                byte b = this.M1;
                if (b != 0 && this.P1) {
                    if (b == 1) {
                        this.o2 = 0.0f;
                        lya lyaVar = this.W;
                        if (lyaVar != null) {
                            lyaVar.setParentExpanded(0.0f);
                        }
                        du8 du8Var = this.d0;
                        if (du8Var != null) {
                            du8Var.setParentExpanded(0.0f);
                        }
                        N3(0.0f);
                        yz8 yz8Var = this.f0;
                        if (yz8Var != null) {
                            yz8Var.setParentExpanded(0.0f);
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
            ti8 ti8Var = this.X;
            if (ti8Var != null && ti8Var.getVisibility() == 0) {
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
        ti8 ti8Var = this.X;
        if (ti8Var == null || ti8Var.getVisibility() != 0) {
            return;
        }
        ti8 ti8Var2 = this.X;
        if (z) {
            ti8Var2.setAlpha(1.0f - f);
        } else {
            ti8Var2.setAlpha(f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        ImageView imageView;
        du8 du8Var;
        super.onTransitionAnimationStart(z, z2);
        this.w6 = z;
        if (z && (du8Var = this.d0) != null) {
            ArrayList arrayList = du8Var.a;
            if (du8Var.I == 6) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    au8 au8Var = (au8) arrayList.get(i);
                    a79 a79Var = au8Var.k;
                    if (a79Var != null) {
                        if (au8Var.a == 15) {
                            a79Var.I(14);
                        } else {
                            a79Var.I(0);
                        }
                        au8Var.k.start();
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
                    du8 du8Var2 = this.d0;
                    if (du8Var2 != null) {
                        this.r6[3] = du8Var2.getAlpha();
                    }
                    iz8 iz8Var = this.z0;
                    if (iz8Var != null) {
                        float[] fArr2 = this.r6;
                        fArr2[4] = iz8Var.r;
                        fArr2[5] = iz8Var.s;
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
                    wj5 wj5Var = this.W6;
                    if (wj5Var != null) {
                        wj5Var.f(true);
                    }
                }
            }
        }
        if (z) {
            if (this.u0 != null) {
                this.b5 = getNotificationCenter().p(new int[]{ws7.r, ws7.s, ws7.Y, ws7.Z, ws7.G0, ws7.A4}, this.b5, true);
            } else {
                this.b5 = getNotificationCenter().p(new int[]{ws7.r, ws7.s, ws7.Y, ws7.Z, ws7.A4}, this.b5, true);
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
        t8d t8dVar = this.z2;
        if (t8dVar == null || !iif.c(t8dVar)) {
            if (this.I2 != null) {
                yj5.h.a();
            }
            showDialog(new d25(getParentActivity(), this.currentAccount, a(), null, null));
        } else {
            org.telegram.ui.ActionBar.e T = LaunchActivity.T();
            if (T != null) {
                c50.w(rf6.a0(null, null, 2131743155, nth.s(a())), j41.b0(T), R.raw.error, 36);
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
            o2a o2aVar = this.c0;
            if (o2aVar == null || this.U1 == Q1) {
                return;
            }
            this.U1 = Q1;
            o2aVar.invalidate();
        }
    }

    public final int q2() {
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        return org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + ((aVar == null || !aVar.getOccupyStatusBar()) ? 0 : pm.m);
    }

    public final void q3(boolean z) {
        boolean[] zArr = {true};
        getMessagesController().k(this.I2.id, getUserConfig().f(), null, this, true, new pv6((Object) this, z, (Object) zArr, (byte) 16), new th((Object) this, (Object) zArr, z, (Object) this.parentLayout.getLastFragment(), (byte) 5));
        ws7.e().k(ws7.R4, new Object[0]);
    }

    public final void q4() {
        float f = 0.0f;
        if (!this.t1 && !this.J1) {
            int k2 = k2();
            f = k2 > 0 ? o3i.a(1.0f - (this.T1 / k2), 0.0f, 1.0f) : o3i.a((this.g2 - 0.6f) / 0.4f, 0.0f, 1.0f);
        }
        float f2 = this.R5;
        if (f2 != f) {
            boolean z = ((f2 > 0.5f ? 1 : (f2 == 0.5f ? 0 : -1)) > 0) != ((f > 0.5f ? 1 : (f == 0.5f ? 0 : -1)) > 0);
            this.R5 = f;
            ts1 ts1Var = this.f;
            if (ts1Var != null) {
                ts1Var.setTextColor(this.U5);
            }
            pv8 pv8Var = this.r;
            if (pv8Var != null) {
                pv8Var.setTextColor(this.V5);
            }
            j4();
            if (z) {
                ws7.e().k(ws7.A4, Boolean.TRUE);
            }
            jx8 jx8Var = this.g1;
            if (jx8Var != null) {
                jx8Var.invalidate();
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
                getNotificationsController().J(j3, this.j1, z2);
                j41.A(this, z2, null).j();
                m4();
                this.d0.setNotifications(t2);
                return;
            }
        } else if (rf6.a0) {
        }
        if (rf6.a0 || f < view.getMeasuredWidth() - pm.M(76.0f)) {
            yc2 yc2Var = new yc2(getParentActivity(), this.currentAccount, null, true, new hh2((Object) this, j3, (byte) 6), this.D0);
            yc2Var.e(j3, this.j1, this.w5);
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
            yc2Var.d(this, view, f3, f4, z);
            return;
        }
        iu7 iu7Var = (iu7) view;
        boolean z3 = iu7Var.e.h;
        boolean z4 = !z3;
        boolean A = getNotificationsController().A(j3, null, false, false);
        String r = vu7.r(j3, this.j1, false);
        int i = this.currentAccount;
        if (z3) {
            SharedPreferences.Editor edit = gg7.w1(i).c4.edit();
            if (A) {
                edit.putInt("notify2_" + r, 2);
                j = 1;
            } else {
                edit.remove("notify2_" + r);
                j = 0L;
            }
            getNotificationsController().Q(j3);
            if (this.j1 == 0) {
                getMessagesStorage().L1(j3, j);
                qub qubVar = (qub) getMessagesController().W.f(j3);
                if (qubVar != null) {
                    lnc lncVar = new lnc();
                    qubVar.notify_settings = lncVar;
                    if (A) {
                        lncVar.mute_until = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    }
                }
            }
            edit.apply();
        } else {
            SharedPreferences.Editor edit2 = gg7.w1(i).c4.edit();
            if (A) {
                edit2.remove("notify2_" + r);
            } else {
                edit2.putInt("notify2_" + r, 0);
            }
            if (this.j1 == 0) {
                getMessagesStorage().L1(j3, 0L);
                qub qubVar2 = (qub) getMessagesController().W.f(j3);
                if (qubVar2 != null) {
                    qubVar2.notify_settings = new lnc();
                }
            }
            edit2.apply();
        }
        m4();
        getNotificationsController().g0(j3, this.j1, true);
        iu7Var.setChecked(z4);
        y4(true);
    }

    public final void r4() {
        dv8 dv8Var = this.R;
        if (dv8Var == null || this.n6 == 0) {
            return;
        }
        int i = 0;
        if (dv8Var.isAttachedToWindow()) {
            int max = Math.max(0, this.R.getTopPanelShift()) + (this.P5 ? pm.M(44.0f) : 0);
            i = this.R.getParent() == this.a ? Math.max(0, max - Math.max(0, (int) this.R.getY())) : max;
        }
        int i2 = this.n6 + i;
        R3(i2, this.S5);
        R3(i2, this.l6);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        hr5 hr5Var = this.u0;
        if (hr5Var != null) {
            hr5Var.f = bundle.getString("path");
        }
    }

    public final int s2() {
        return k2() == 0 ? pm.M(168.0f) : pm.M(152.0f);
    }

    public final void s3() {
        String str;
        t8d t8dVar;
        try {
            if (this.h1 != 0) {
                s8d b2 = getMessagesController().b2(Long.valueOf(this.h1));
                if (b2 == null) {
                    return;
                }
                if (this.J2 == null || (t8dVar = this.z2) == null || TextUtils.isEmpty(t8dVar.about)) {
                    str = String.format("https://" + getMessagesController().S2 + "/%s", iif.p(b2));
                } else {
                    str = String.format("%s https://" + getMessagesController().S2 + "/%s", this.z2.about, iif.p(b2));
                }
            } else if (this.i1 != 0) {
                iqb O0 = getMessagesController().O0(Long.valueOf(this.i1));
                if (O0 == null) {
                    return;
                }
                lqb lqbVar = this.y2;
                if (lqbVar == null || TextUtils.isEmpty(lqbVar.about)) {
                    str = String.format("https://" + getMessagesController().S2 + "/%s", gd2.K(false, O0));
                } else {
                    str = String.format("%s\nhttps://" + getMessagesController().S2 + "/%s", this.y2.about, gd2.K(false, O0));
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
            startActivityForResult(Intent.createChooser(intent, rf6.M0(2131752925, null)), 500);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final void s4() {
        if (this.S5 == null || this.l6 == null) {
            return;
        }
        dv8 dv8Var = this.R;
        boolean z = dv8Var != null && dv8Var.getParent() == this.a && this.R.isAttachedToWindow();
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
        hr5 hr5Var = this.u0;
        if (hr5Var == null || (str = hr5Var.f) == null) {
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
        poa poaVar = this.simpleActionBar;
        if (poaVar != null) {
            poaVar.setAlpha(f);
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.getBackButton().setTranslationX(pm.V1(z2(pm.M(2.0f), 2, this.actionBar.getBackButton()), pm.M(2.0f), f));
        }
        if (this.M1 == 2) {
            this.i0.setProgressToExpand(f);
            du8 du8Var = this.d0;
            if (du8Var != null) {
                du8Var.setParentExpanded(f);
            }
            N3(f);
            yz8 yz8Var = this.f0;
            if (yz8Var != null) {
                yz8Var.setParentExpanded(f);
            }
            lya lyaVar = this.W;
            if (lyaVar != null) {
                lyaVar.setParentExpanded(f);
            }
            e4();
            x4();
        }
        this.a.setAlpha(f);
        this.a.setTranslationX(pm.M(48.0f) - (pm.M(48.0f) * f));
        if (this.M1 != 2 || (u0 = this.v0) == 0) {
            if (this.h1 == 0) {
                if (gd2.S(this.currentAccount, this.i1)) {
                    boolean z = this.I2.megagroup;
                }
            }
            wue wueVar = this.D0;
            int[][] iArr = nd0.L;
            u0 = ave.u0(ave.U6, wueVar);
        }
        int i = this.l5;
        if (i == 0) {
            i = ave.u0(ave.m8, this.D0);
        }
        this.g1.setBackgroundColor(en2.f(f, en2.p(i, 0), u0));
        vze vzeVar = this.p0;
        int f2 = en2.f(f, i, u0);
        vzeVar.k = true;
        vzeVar.b.setColor(f2);
        if (this.B6 != null) {
            u02 = -1;
        } else {
            if (this.h1 == 0) {
                if (gd2.S(this.currentAccount, this.i1)) {
                    boolean z2 = this.I2.megagroup;
                }
            }
            wue wueVar2 = this.D0;
            int[][] iArr2 = nd0.L;
            u02 = ave.u0(ave.a8, wueVar2);
        }
        this.actionBar.L(en2.f(this.W1, ave.u0(ave.p8, this.D0), u02), false);
        int u04 = this.B6 == null ? ave.u0(ave.ei, this.D0) : -1;
        int u05 = ave.u0(ave.u8, this.D0);
        ts1 ts1Var = this.f;
        if (ts1Var != null && this.M1 != 2) {
            ts1Var.setTextColor(en2.f(f, u05, u04));
        }
        boolean[] zArr = this.N0;
        if (zArr[0]) {
            u03 = ave.u0(ave.ki, this.D0);
        } else {
            if (this.h1 == 0) {
                if (gd2.S(this.currentAccount, this.i1)) {
                    boolean z3 = this.I2.megagroup;
                }
            }
            wue wueVar3 = this.D0;
            int[][] iArr3 = nd0.L;
            u03 = ave.u0(ave.b8, wueVar3);
        }
        int u06 = ave.u0(zArr[0] ? ave.ja : ave.v8, this.D0);
        pv8 pv8Var = this.r;
        if (pv8Var != null && this.M1 != 2) {
            pv8Var.setTextColor(en2.f(f, u06, N1(u03, Boolean.valueOf(zArr[0]))));
        }
        this.T1 = this.V1 * f;
        long j = this.h1;
        if (j == 0) {
            j = this.i1;
        }
        wue wueVar4 = this.D0;
        int[][] iArr4 = nd0.L;
        int u07 = ave.u0(ave.j8[nd0.d(j)], wueVar4);
        long j2 = this.h1;
        if (j2 == 0) {
            j2 = this.i1;
        }
        int c = nd0.c(j2);
        if (u07 != c) {
            this.t0.g(en2.f(f, c, u07));
            this.i0.invalidate();
        }
        int i2 = this.m5;
        if (i2 != 0) {
            setNavigationBarColor(en2.f(f, i2, getNavigationBarColor()));
        }
        this.g1.invalidate();
        k3(true);
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        qw8 qw8Var = this.x6;
        if (qw8Var != null) {
            qw8Var.invalidate();
        }
        if (a() > 0) {
            ov8 ov8Var = this.i0;
            if (ov8Var != null) {
                ov8Var.setProgressToStoriesInsets(this.W1);
            }
            qv8 qv8Var = this.y0;
            if (qv8Var != null) {
                qv8Var.setProgressToStoriesInsets(this.W1);
            }
            iz8 iz8Var = this.z0;
            if (iz8Var != null) {
                iz8Var.setProgressToStoriesInsets(this.W1);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setParentLayout(fo5 fo5Var) {
        super.setParentLayout(fo5Var);
        k44 k44Var = this.b2;
        if (k44Var != null) {
            k44Var.g();
            this.b2 = null;
        }
        if (fo5Var == null || fo5Var.getParentActivity() == null) {
            return;
        }
        this.b2 = new k44(fo5Var.getParentActivity().getWindow(), new eu8(this, (byte) 0));
    }

    @Override // dl3
    public final boolean t(jl3 jl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, l6f l6fVar) {
        long j = ((vi7) arrayList.get(0)).a;
        Bundle m = os2.m("scrollToTopOnResume", true);
        if (nth.B(j)) {
            m.putInt("enc_id", (int) (4294967295L & j));
        } else if (nth.D(j)) {
            m.putLong("user_id", j);
        } else if (nth.y(j)) {
            m.putLong("chat_id", -j);
        }
        if (!getMessagesController().C(m, jl3Var, null, null)) {
            return false;
        }
        ws7 notificationCenter = getNotificationCenter();
        int i3 = ws7.s;
        notificationCenter.n(this, i3);
        getNotificationCenter().k(i3, new Object[0]);
        presentFragment(new wu1(m), true);
        removeSelfFromStack();
        getSendMessagesHelper().q0(fba.c(getMessagesController().b2(Long.valueOf(this.h1)), j, null, null, null, null, z2, i, i2));
        if (!TextUtils.isEmpty(charSequence)) {
            hba.Z(l5.a(this.currentAccount), charSequence, j, 0L, z2, i, i2);
        }
        return true;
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
            presentFragment(new t49(bundle));
            return;
        }
        if (view2.getTag() == null || ((Integer) view2.getTag()).intValue() != this.Y2) {
            return;
        }
        if (this.h1 == getUserConfig().e()) {
            presentFragment(new PremiumPreviewFragment(0, "my_profile_gift"));
        } else if (iif.c(this.z2)) {
            c50.w(rf6.a0(null, null, 2131743155, nth.s(this.h1)), j41.b0(this), R.raw.error, 36);
        } else {
            showDialog(new d25(getParentActivity(), this.currentAccount, this.h1, null, null));
        }
    }

    public final void t4() {
        if (this.simpleActionBar == null || this.X5 == null) {
            return;
        }
        rx8 rx8Var = this.a6;
        if (rx8Var != null) {
            float t2 = t2();
            if (rx8Var.m != t2) {
                rx8Var.m = t2;
                rx8Var.b();
            }
        }
        int f = en2.f(t2(), this.T5, ave.u0(ave.A6, this.D0));
        if (this.W5 != f) {
            this.W5 = f;
            this.simpleActionBar.d0(f, false);
        }
        int j = this.Y5.j();
        if (this.c6 != j) {
            this.c6 = j;
            this.simpleActionBar.h0();
        }
    }

    public final float u2(float f, float f2) {
        this.Q6 = f;
        this.S6 = f2;
        byte b = this.M1;
        float l = Utilities.l(b == 2 ? 1.0f : (this.W1 >= 1.0f || b == 0) ? this.o2 : 0.0f);
        lya lyaVar = this.W;
        return Math.max(0.0f, (B2() + this.D5) * l) + of4.A(1.0f, l, f2 * (lyaVar != null ? lyaVar.getVisibilityFactor() : 0.0f), f);
    }

    public final void u3() {
        a79 a79Var;
        if (this.h1 == 0) {
            z3();
            return;
        }
        if (this.u0 == null) {
            y3();
            return;
        }
        s8d b2 = gg7.w1(this.currentAccount).b2(Long.valueOf(zhf.h(this.currentAccount).e()));
        if (b2 == null) {
            b2 = zhf.h(this.currentAccount).f();
        }
        if (b2 != null) {
            hr5 hr5Var = this.u0;
            q9d q9dVar = b2.photo;
            hr5Var.n((q9dVar == null || q9dVar.photo_big == null || (q9dVar instanceof s9d)) ? false : true, new l96(this, (byte) 26), new of8(this, (byte) 3), 0);
            this.Y.I(0);
            this.Y.L(43);
            this.Z.I(0);
            this.Z.L(43);
            du8 du8Var = this.d0;
            if (du8Var != null) {
                au8 i = du8.i(14, du8Var.a);
                if (i != null && (a79Var = i.k) != null) {
                    a79Var.start();
                }
            } else {
                this.s.d();
            }
            rre rreVar = this.Q2;
            if (rreVar != null) {
                rreVar.getImageView().d();
            }
        }
    }

    public final void u4(boolean z) {
        dv8 dv8Var;
        if (this.W0 != null) {
            boolean z2 = false;
            boolean z3 = !this.j6 && ((dv8Var = this.R) == null || !dv8Var.v0());
            boolean z4 = this.t2;
            S3(this.T0, z3 && !z4 && this.P0, z);
            S3(this.U0, z3 && !z4 && this.Q0, z);
            S3(this.V0, z3 && this.R0, z);
            dv8 dv8Var2 = this.R;
            boolean z5 = (dv8Var2 == null || dv8Var2.h == null || !dv8Var2.i0(dv8Var2.getClosestTab()) || this.R.v0()) ? false : true;
            S3(this.W0, z3, z && !z5);
            dv8 dv8Var3 = this.R;
            if (dv8Var3 != null) {
                boolean z6 = this.j6;
                if (z && !z5) {
                    z2 = true;
                }
                if (dv8Var3.f2 != z6) {
                    dv8Var3.f2 = z6;
                    dv8Var3.B(z, z2);
                }
            }
        }
    }

    @Override // gn6
    public final void v() {
        this.a.E0(0);
    }

    public final float v2(float f) {
        this.T6 = f;
        byte b = this.M1;
        return of4.A(1.0f, Utilities.l(b == 2 ? 1.0f : (this.W1 >= 1.0f || b == 0) ? this.o2 : 0.0f), this.W != null ? this.W.getVisibilityFactor() * pm.M(3.0f) : 0.0f, f);
    }

    public final void v3() {
        Bundle m = os2.m("addToGroup", true);
        m.putLong("chatId", this.I2.id);
        mg5 mg5Var = new mg5(m);
        lqb lqbVar = this.y2;
        mg5Var.M = lqbVar;
        if (lqbVar != null && lqbVar.participants != null) {
            bm6 bm6Var = new bm6();
            for (int i = 0; i < this.y2.participants.participants.size(); i++) {
                bm6Var.k(this.y2.participants.participants.get(i).user_id, null);
            }
            mg5Var.N = bm6Var;
        }
        mg5Var.y = new eu8(this, (byte) 9);
        presentFragment(mg5Var);
    }

    public final void v4() {
        s8d b2;
        if (!this.v1 || this.a1 == null || this.Z0 == null || (b2 = getMessagesController().b2(Long.valueOf(this.h1))) == null) {
            return;
        }
        boolean z = iif.p(b2) != null;
        this.a1.setIcon(z ? R.drawable.menu_username_change : R.drawable.menu_username_set);
        this.a1.setText(rf6.M0(z ? 2131746151 : 2131746150, null));
        this.Z0.setVisibility(iif.p(b2) == null ? 8 : 0);
    }

    @Override // dl3
    public final boolean w(jl3 jl3Var) {
        return false;
    }

    public final n43 w2() {
        n43 n43Var = this.N;
        if (n43Var != null) {
            return n43Var;
        }
        Drawable mutate = getParentActivity().getDrawable(R.drawable.msg_premium_liststar).mutate();
        this.H = mutate;
        mutate.setColorFilter(ave.u0(ave.ii, this.D0), PorterDuff.Mode.MULTIPLY);
        n43 n43Var2 = new n43(this.H, getParentActivity().getDrawable(R.drawable.msg_premium_prolfilestar).mutate());
        this.N = n43Var2;
        return n43Var2;
    }

    public final void w3() {
        if (getParentActivity() == null) {
            return;
        }
        new lc(getParentActivity(), this.currentAccount, new gu8(this, (byte) 0), this.D0).show();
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
            fv8 fv8Var = this.a;
            if (fv8Var.K) {
                fv8Var.post(new xw7((Object) this, z, (byte) 4));
                return;
            }
            return;
        }
        jw8 jw8Var = new jw8(this);
        jw8Var.a = this.R2;
        jw8Var.e(jw8Var.b);
        ArrayList arrayList = jw8Var.d;
        arrayList.clear();
        ArrayList arrayList2 = jw8Var.e;
        arrayList2.clear();
        arrayList.addAll(this.c5);
        arrayList2.addAll(this.d5);
        jw8Var.f = this.F4;
        jw8Var.g = this.G4;
        if (z) {
            z4(false);
        }
        G3();
        C4();
        jw8Var.e(jw8Var.c);
        try {
            f48.a(jw8Var, true).c(this.d);
        } catch (Exception e) {
            qe4.g(e, true);
            this.d.f();
        }
        int i = this.F6;
        if (i >= 0) {
            this.c.g1(i, this.G6 - this.a.getPaddingTop());
        }
        pm.a4(this.a);
    }

    @Override // qka
    public final boolean x() {
        return this.w6;
    }

    public final float x2() {
        o82 r;
        kpa titleTextView;
        lz1 lz1Var = this.v5;
        if (lz1Var == null || lz1Var.r() == null || this.f == null || this.r == null || (titleTextView = (r = this.v5.r()).getTitleTextView()) == null || !(r.getSubtitleTextView() instanceof kpa)) {
            return 0.0f;
        }
        kpa kpaVar = (kpa) r.getSubtitleTextView();
        View A2 = A2();
        RectF rectF = this.z6;
        if (!xrf.c(titleTextView, A2, rectF)) {
            return 0.0f;
        }
        float textOffsetY = rectF.top + titleTextView.getTextOffsetY();
        if (xrf.c(kpaVar, A2, rectF)) {
            return ((rectF.top + kpaVar.getTextOffsetY()) - textOffsetY) - ((D2(this.r) + this.r.getY()) - (D2(this.f) + this.f.getY()));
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
        iqb O0;
        wsb wsbVar;
        TLRPC.FileLocation fileLocation;
        dbd z2;
        lqb lqbVar;
        TLRPC.FileLocation fileLocation2;
        dbd z3;
        t8d t8dVar;
        TLRPC.Photo photo;
        if (this.a.getScrollState() != 1 || z) {
            fc5 fc5Var = this.r0;
            int realPosition = fc5Var != null ? fc5Var.getRealPosition() : 0;
            fc5 fc5Var2 = this.r0;
            tq5 tq5Var = null;
            tq5 G = fc5Var2 != null ? fc5Var2.G(realPosition) : null;
            fc5 fc5Var3 = this.r0;
            TLRPC.Photo F = fc5Var3 != null ? fc5Var3.F(realPosition) : null;
            long j = this.h1;
            yv8 yv8Var = this.z5;
            if (j == 0) {
                if (this.i1 == 0 || (wsbVar = (O0 = getMessagesController().O0(Long.valueOf(this.i1))).photo) == null || wsbVar.photo_big == null) {
                    return;
                }
                PhotoViewer.q0().U1(null, this, null);
                wsb wsbVar2 = O0.photo;
                int i = wsbVar2.dc_id;
                if (i != 0) {
                    wsbVar2.photo_big.dc_id = i;
                }
                if (G == null || (fileLocation = G.f) == null) {
                    fileLocation = wsbVar2.photo_big;
                }
                TLRPC.FileLocation fileLocation3 = fileLocation;
                if (F == null && (lqbVar = this.y2) != null) {
                    TLRPC.Photo photo2 = lqbVar.chat_photo;
                    if (photo2 instanceof TLRPC.TL_photo) {
                        F = photo2;
                    }
                }
                if (F != null && !F.video_sizes.isEmpty() && (z2 = le4.z(1000, F.video_sizes)) != null) {
                    tq5Var = tq5.h(z2, F);
                }
                PhotoViewer.q0().n1(null, fileLocation3, G, tq5Var, null, null, null, 0, yv8Var, null, 0L, 0L, 0L, true, null, null);
                return;
            }
            s8d b2 = getMessagesController().b2(Long.valueOf(this.h1));
            q9d q9dVar = b2.photo;
            if (q9dVar == null || q9dVar.photo_big == null) {
                return;
            }
            PhotoViewer.q0().U1(null, this, null);
            q9d q9dVar2 = b2.photo;
            int i2 = q9dVar2.dc_id;
            if (i2 != 0) {
                q9dVar2.photo_big.dc_id = i2;
            }
            if (G == null || (fileLocation2 = G.f) == null) {
                fileLocation2 = q9dVar2.photo_big;
            }
            TLRPC.FileLocation fileLocation4 = fileLocation2;
            if (F == null && (t8dVar = this.z2) != null) {
                if (q9dVar2.personal) {
                    photo = t8dVar.personal_photo;
                }
                photo = t8dVar.profile_photo;
                boolean z4 = photo instanceof TLRPC.TL_photo;
                if (!z4 || photo.id != q9dVar2.photo_id) {
                    TLRPC.Photo photo3 = t8dVar.fallback_photo;
                    if ((photo3 instanceof TLRPC.TL_photo) && photo3.id == q9dVar2.photo_id) {
                        F = photo3;
                    }
                }
                F = photo;
            }
            if (F != null && !F.video_sizes.isEmpty() && (z3 = le4.z(1000, F.video_sizes)) != null) {
                tq5Var = tq5.h(z3, F);
            }
            PhotoViewer.q0().n1(null, fileLocation4, G, tq5Var, null, null, null, 0, yv8Var, null, 0L, 0L, 0L, true, null, null);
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
        kpa kpaVar;
        lz1 lz1Var = this.v5;
        if (lz1Var == null || (lz1Var instanceof wu1) || lz1Var.r() == null) {
            return 1.0f;
        }
        o82 r = this.v5.r();
        if (i == 0) {
            subtitleTextView = r.getTitleTextView();
            kpaVar = this.f;
        } else {
            subtitleTextView = r.getSubtitleTextView();
            kpaVar = this.r;
        }
        float textSize = kpaVar.getPaint().getTextSize();
        if (!(subtitleTextView instanceof kpa) || textSize <= 0.0f) {
            return 1.0f;
        }
        return ((kpa) subtitleTextView).getPaint().getTextSize() / textSize;
    }

    public final void y3() {
        s8d b2;
        if (this.h1 == 0 || i2() || (b2 = getMessagesController().b2(Long.valueOf(this.h1))) == null || (b2 instanceof fad)) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", this.h1);
        if (getMessagesController().C(bundle, this, null, null)) {
            boolean z = this.arguments.getBoolean("removeFragmentOnChatOpen", true);
            if (!pm.S1() && z) {
                ws7 notificationCenter = getNotificationCenter();
                int i = ws7.s;
                notificationCenter.n(this, i);
                getNotificationCenter().k(i, new Object[0]);
            }
            int i2 = getArguments().getInt("nearby_distance", -1);
            if (i2 >= 0) {
                bundle.putInt("nearby_distance", i2);
            }
            wu1 wu1Var = new wu1(bundle);
            cw6 mediaDataController = getMediaDataController();
            TLRPC.Document document = mediaDataController.C0;
            mediaDataController.q1();
            wu1Var.ka = document;
            wu1Var.la = false;
            presentFragment(wu1Var, z);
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
        ww8 ww8Var;
        if (z && (i = this.R3) >= 0 && (ww8Var = this.d) != null) {
            ww8Var.g(i);
        }
        du8 du8Var = this.d0;
        if (du8Var == null || this.v1) {
            return;
        }
        SharedPreferences sharedPreferences = gg7.w1(this.currentAccount).c4;
        long j = this.l1;
        if (j == 0) {
            j = this.h1;
            if (j == 0) {
                j = -this.i1;
            }
        }
        long j2 = j;
        boolean z2 = false;
        String r = vu7.r(j2, this.j1, false);
        boolean contains = sharedPreferences.contains("notify2_" + r);
        int i2 = zo6.i("notify2_", r, sharedPreferences, 0);
        int i3 = zo6.i("notifyuntil_", r, sharedPreferences, 0);
        if (i2 != 3 || i3 == Integer.MAX_VALUE) {
            if (i2 == 0) {
                if (!contains) {
                    z2 = getNotificationsController().A(j2, null, false, false);
                }
                z2 = true;
            }
        }
        du8Var.setNotifications(z2);
    }

    public final float z2(float f, int i, View view) {
        float left;
        int paddingLeft;
        lz1 lz1Var = this.v5;
        if (lz1Var != null && ((!(lz1Var instanceof wu1) || i != 2) && this.fragmentView != null && (view.getParent() instanceof View))) {
            o82 r = this.v5.r();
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
                if (xrf.c(view2, A2, rectF)) {
                    float f2 = rectF.left;
                    if (xrf.c((View) view.getParent(), this.fragmentView, rectF)) {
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
        lqb lqbVar = this.y2;
        if (lqbVar == null || lqbVar.linked_chat_id == 0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", this.y2.linked_chat_id);
        if (getMessagesController().C(bundle, this, null, null)) {
            presentFragment(new wu1(bundle));
        }
    }

    public final void z4(boolean z) {
        byte b;
        int i;
        t9d t9dVar;
        boolean z2;
        int i2 = 0;
        this.F2 = 0;
        int currentTime = getConnectionsManager().getCurrentTime();
        this.G2.clear();
        lqb lqbVar = this.y2;
        if (!(lqbVar instanceof lrb) && (!((z2 = lqbVar instanceof mqb)) || lqbVar.participants_count > 200 || lqbVar.participants == null)) {
            if (!z2 || lqbVar.participants_count <= 200) {
                return;
            }
            this.F2 = lqbVar.online_count;
            return;
        }
        ArrayList arrayList = new ArrayList();
        while (true) {
            b = 1;
            if (i2 < this.y2.participants.participants.size()) {
                s8d b2 = getMessagesController().b2(Long.valueOf(this.y2.participants.participants.get(i2).user_id));
                if (b2 != null && (t9dVar = b2.status) != null && ((t9dVar.expires > currentTime || b2.id == getUserConfig().e()) && b2.status.expires > 10000)) {
                    this.F2++;
                }
                this.G2.add(Integer.valueOf(i2));
                if (b2 != null) {
                    if (b2.bot) {
                        i = -110;
                    } else if (b2.self) {
                        i = 50000 + currentTime;
                    } else {
                        t9d t9dVar2 = b2.status;
                        if (t9dVar2 != null) {
                            i = t9dVar2.expires;
                        }
                    }
                    i2 = zo6.h(i, i2, 1, arrayList);
                }
                i = TLObject.FLAG_31;
                i2 = zo6.h(i, i2, 1, arrayList);
            } else {
                try {
                    break;
                } catch (Exception e) {
                    qe4.g(e, true);
                }
            }
        }
        Collections.sort(this.G2, Comparator$-EL.reversed(Comparator$-CC.comparingInt(new ko1(arrayList, b))));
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

    @Override // gn6
    public final void K() {
    }

    @Override // gr5
    public final void b0() {
    }

    public ProfileActivity(Bundle bundle) {
        this(bundle, null);
    }
}

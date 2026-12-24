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
import org.telegram.tgnet.tl.TL_agent;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_account_getPassword;
import org.telegram.tlgen.TLMethod_account_updateBirthday;
import org.telegram.tlgen.TLMethod_account_updateBusinessLocation;
import org.telegram.tlgen.TLMethod_account_updateBusinessWorkHours;
import org.telegram.tlgen.TLMethod_account_updatePersonalChannel;
import org.telegram.tlgen.TLMethod_agent_setActiveProvider;
import org.telegram.tlgen.TLMethod_bots_toggleUserEmojiStatusPermission;
import org.telegram.tlgen.TLMethod_channels_getParticipant;
import org.telegram.tlgen.TLMethod_channels_getParticipants;
import org.telegram.tlgen.TLMethod_fragment_getCollectibleInfo;
import org.telegram.tlgen.TLMethod_photos_uploadProfilePhoto;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.Premium.LimitPreviewView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class ProfileActivity extends org.telegram.ui.ActionBar.e implements f38, aq3, t1b, l06, q0b, rw6 {
    public static final RectF o7 = new RectF();
    public static final int p7 = cn.M(16.0f);
    public View A0;
    public boolean A1;
    public ea9 A2;
    public int A3;
    public int A4;
    public boolean A5;
    public float A6;
    public final p79 B0;
    public int B1;
    public boolean B2;
    public int B3;
    public int B4;
    public m89 B5;
    public fq7 B6;
    public final Paint C0;
    public boolean C1;
    public v99 C2;
    public int C3;
    public int C4;
    public float C5;
    public final SparseIntArray C6;
    public h8c D0;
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
    public xz5 F0;
    public mv6 F1;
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
    public TLRPC.Chat I2;
    public int I3;
    public int I4;
    public FrameLayout[] I5;
    public boolean I6;
    public pn J;
    public boolean J0;
    public boolean J1;
    public TL_bots.BotInfo J2;
    public int J3;
    public int J4;
    public SpannableStringBuilder J5;
    public boolean J6;
    public pn K;
    public boolean K0;
    public boolean K1;
    public TLRPC.ChannelParticipant K2;
    public int K3;
    public int K4;
    public SpannableStringBuilder K5;
    public yj9 K6;
    public Drawable L;
    public boolean L0;
    public boolean L1;
    public TL_account.TL_password L2;
    public int L3;
    public int L4;
    public f81[] L5;
    public final int[] L6;
    public g93 M;
    public boolean M0;
    public byte M1;
    public TLRPC.FileLocation M2;
    public int M3;
    public int M4;
    public m91 M5;
    public float M6;
    public g93 N;
    public final boolean[] N0;
    public boolean N1;
    public TLRPC.FileLocation N2;
    public int N3;
    public int N4;
    public FrameLayout N5;
    public CharSequence N6;
    public cca O;
    public boolean O0;
    public boolean O1;
    public xz5 O2;
    public int O3;
    public int O4;
    public f81 O5;
    public CharSequence O6;
    public UndoView P;
    public boolean P0;
    public boolean P1;
    public final Rect P2;
    public int P3;
    public int P4;
    public final boolean P5;
    public boolean P6;
    public g99 Q;
    public boolean Q0;
    public boolean Q1;
    public c5c Q2;
    public int Q3;
    public int Q4;
    public final dw8 Q5;
    public float Q6;
    public f79 R;
    public boolean R0;
    public boolean R1;
    public int R2;
    public int R3;
    public int R4;
    public float R5;
    public float R6;
    public omb S;
    public ImageView S0;
    public boolean S1;
    public int S2;
    public int S3;
    public int S4;
    public View S5;
    public float S6;
    public boolean T;
    public c5b T0;
    public float T1;
    public int T2;
    public int T3;
    public boolean T4;
    public int T5;
    public float T6;
    public s1b U;
    public c5b U0;
    public float U1;
    public int U2;
    public int U3;
    public boolean U4;
    public int U5;
    public r99 U6;
    public boolean V;
    public c5b V0;
    public float V1;
    public int V2;
    public int V3;
    public int V4;
    public int V5;
    public y99 V6;
    public yeb W;
    public c5b W0;
    public float W1;
    public int W2;
    public int W3;
    public int W4;
    public int W5;
    public ws5 W6;
    public x79 X;
    public c5b X0;
    public int X1;
    public int X2;
    public int X3;
    public int X4;
    public no0 X5;
    public int X6;
    public vj9 Y;
    public c8 Y0;
    public float Y1;
    public int Y2;
    public int Y3;
    public int Y4;
    public final zp8 Y5;
    public Boolean Y6;
    public vj9 Z;
    public c8 Z0;
    public ValueAnimator Z1;
    public int Z2;
    public int Z3;
    public boolean Z4;
    public p89[] Z5;
    public TLRPC.TL_emojiStatusCollectible Z6;
    public h79 a;
    public ws5 a0;
    public c8 a1;
    public boolean a2;
    public int a3;
    public int a4;
    public boolean a5;
    public ba9 a6;
    public int a7;
    public uo9 b;
    public if6 b0;
    public ImageView b1;
    public da4 b2;
    public int b3;
    public int b4;
    public int b5;
    public float b6;
    public boolean b7;
    private int botPermissionBiometry;
    private int botPermissionEmojiStatus;
    private int botPermissionLocation;
    public j79 c;
    public wga c0;
    public c8 c1;
    public final HashMap c2;
    public int c3;
    public int c4;
    public final ArrayList c5;
    public int c6;
    public int c7;
    public e99 d;
    public f69 d0;
    public u90 d1;
    public float d2;
    public int d3;
    public int d4;
    public final ArrayList d5;
    public float d6;
    public int d7;
    public q99 e;
    public kq7 e0;
    public float e1;
    public float e2;
    public int e3;
    public int e4;
    public byte e5;
    public final fp0 e6;
    public int e7;
    public kv1 f;
    public lc9 f0;
    public int f1;
    public float f2;
    public int f3;
    public int f4;
    public boolean f5;
    public z79 f6;
    public final gb5 f7;
    public u99 g0;
    public t99 g1;
    public float g2;
    public int g3;
    public int g4;
    public boolean g5;
    public AnimatorSet g6;
    public final ko0 g7;
    public String h;
    public ap h0;
    public long h1;
    public float h2;
    public int h3;
    public int h4;
    public w79 h5;
    public AnimatorSet h6;
    public yi0 h7;
    public q79 i0;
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
    public io5 k0;
    public boolean k1;
    public float k2;
    public int k3;
    public int k4;
    public p5b k5;
    public final v79 k6;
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
    public pr2 m7;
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
    public rdc p0;
    public long p1;
    public float p2;
    public int p3;
    public int p4;
    public boolean p5;
    public boolean p6;
    public ha9 q0;
    public boolean q1;
    public final float[] q2;
    public int q3;
    public int q4;
    public boolean q5;
    public final u79 q6;
    public s79 r;
    public r79 r0;
    public boolean r1;
    public boolean r2;
    public int r3;
    public int r4;
    public String r5;
    public float[] r6;
    public yj9 s;
    public i99 s0;
    public boolean s1;
    public boolean s2;
    public int s3;
    public int s4;
    public String s5;
    public float s6;
    public le0 t0;
    public boolean t1;
    public boolean t2;
    public int t3;
    public int t4;
    public String t5;
    public float t6;
    public m06 u0;
    public boolean u1;
    public final Paint u2;
    public int u3;
    public int u4;
    public gq3 u5;
    public final float[] u6;
    public int v0;
    public boolean v1;
    public boolean v2;
    public int v3;
    public int v4;
    public q22 v5;
    public final float[] v6;
    public AnimatorSet w;
    public rdc w0;
    public boolean w1;
    public st0 w2;
    public int w3;
    public int w4;
    public final HashSet w5;
    public boolean w6;
    public Drawable x;
    public zb9 x0;
    public int x1;
    public tr0 x2;
    public int x3;
    public int x4;
    public w89 x5;
    public y89 x6;
    public Drawable y;
    public t79 y0;
    public boolean y1;
    public TLRPC.ChatFull y2;
    public int y3;
    public int y4;
    public final v79 y5;
    public float y6;
    public vb9 z0;
    public boolean z1;
    public TLRPC.UserFull z2;
    public int z3;
    public int z4;
    public final d89 z5;
    public final RectF z6;

    public ProfileActivity(Bundle bundle, s1b s1bVar) {
        super(bundle);
        this.h = null;
        this.n = null;
        this.A0 = null;
        this.B0 = new p79(this, (byte) 0);
        this.C0 = new Paint(1);
        this.N0 = new boolean[1];
        this.e1 = 1.0f;
        this.F1 = new mv6();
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
        this.y5 = new v79(this, (byte) 0);
        this.z5 = new d89(this);
        this.P5 = yxa.o() >= 2;
        this.Q5 = new dw8(this, (byte) 3);
        this.Y5 = new zp8(this, (byte) 6);
        this.d6 = 1.0f;
        this.e6 = new fp0(0, new g69(this, (byte) 7), m93.h, 380L, true);
        this.k6 = new v79(this, (byte) 1);
        this.q6 = new u79(this, b);
        this.r6 = null;
        this.u6 = new float[2];
        this.v6 = new float[2];
        this.z6 = new RectF();
        this.C6 = new SparseIntArray();
        this.E6 = null;
        this.F6 = -1;
        this.L6 = new int[3];
        this.M6 = -1.0f;
        gb5 gb5Var = new gb5();
        this.f7 = gb5Var;
        ko0 ko0Var = new ko0(gb5Var, gb5Var, gb5Var);
        this.g7 = ko0Var;
        this.i7 = new Paint();
        this.n7 = new int[7];
        this.U = s1bVar;
        ko0Var.g = new hq9(0, false);
    }

    public static float D2(p5b p5bVar) {
        return (p5bVar.getScaleY() * (p5bVar.getTextOffsetY() - p5bVar.getPivotY())) + p5bVar.getPivotY();
    }

    public static void J3(Activity activity, boolean z) {
        if (activity == null) {
            return;
        }
        ef efVar = new ef(3, null, activity);
        efVar.m0 = false;
        efVar.show();
        Utilities.e.b(new f57((Object) efVar, z, (Object) activity, (byte) 17));
    }

    public static boolean L2(ec2 ec2Var) {
        return (ec2Var.getSubtitleTextView() instanceof p5b) && O2((p5b) ec2Var.getSubtitleTextView());
    }

    public static void M3(FrameLayout frameLayout, float f) {
        frameLayout.animate().cancel();
        frameLayout.setTranslationY(p7 * f);
        frameLayout.setAlpha(1.0f - f);
        frameLayout.setVisibility(f < 1.0f ? 0 : 4);
    }

    public static boolean O2(p5b p5bVar) {
        CharSequence text = p5bVar.getText();
        return text != null && p5bVar.getMeasuredWidth() > 0 && p5bVar.getPaint().measureText(text.toString()) > ((float) ((p5bVar.getMaxTextWidth() - p5bVar.getPaddingLeft()) - p5bVar.getPaddingRight()));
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
        if (c6d.c(view, viewGroup, rectF2) && RectF.intersects(rectF2, rectF)) {
            vn0.b(new ud0(view, (byte) 8), canvas, rectF, view, viewGroup, (int) (view.getAlpha() * 255.0f));
        }
    }

    public static void S3(c5b c5bVar, boolean z, boolean z2) {
        if (j19.B(c5bVar)) {
            c5bVar.Y(z, z2);
        } else if (c5bVar != null) {
            c5bVar.setVisibility(z ? 0 : 8);
        }
    }

    public static SpannableStringBuilder c2(String str, int i, h8c h8cVar) {
        int u0 = l8c.u0(i, h8cVar);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        h89 h89Var = new h89(9);
        h89Var.w = str;
        if (h89Var.c != null) {
            h89Var.c = null;
            h89Var.a();
        }
        h89Var.f = u0;
        h89Var.n = false;
        spannableStringBuilder.setSpan(h89Var, 0, spannableStringBuilder.length(), 0);
        eo4[] eo4VarArr = (eo4[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), eo4.class);
        if (eo4VarArr != null) {
            for (eo4 eo4Var : eo4VarArr) {
                eo4Var.getClass();
                eo4Var.f = l8c.u0(i, h8cVar);
                eo4Var.r = i;
                eo4Var.s = h8cVar;
                eo4Var.n = true;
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

    public final View A2() {
        gq3 gq3Var = this.u5;
        return (gq3Var == null || gq3Var.getFragmentView() == null) ? this.v5.H() : this.u5.getFragmentView();
    }

    public final void A3(boolean z) {
        TLRPC.TL_businessLocation tL_businessLocation;
        TLRPC.UserFull userFull = this.z2;
        if (userFull == null || (tL_businessLocation = userFull.business_location) == null) {
            return;
        }
        byte b = 0;
        if (tL_businessLocation.geo_point == null || z) {
            boolean z2 = g41.a;
            org.telegram.messenger.a.q();
            try {
                getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?q=" + this.z2.business_location.address, new Object[0]))));
                return;
            } catch (Exception e) {
                tk4.g(e, true);
                return;
            }
        }
        g89 g89Var = new g89(3, b);
        g89Var.setResourceProvider(this.D0);
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.local_id = -1;
        tL_message.peer_id = getMessagesController().B1(a());
        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
        TLRPC.TL_businessLocation tL_businessLocation2 = this.z2.business_location;
        tL_messageMediaGeo.geo = tL_businessLocation2.geo_point;
        tL_messageMediaGeo.address = tL_businessLocation2.address;
        tL_message.media = tL_messageMediaGeo;
        g89Var.Y0 = false;
        g89Var.O0(new fi7(hwc.w0, tL_message, false, false));
        presentFragment(g89Var);
    }

    public final void A4() {
        CharSequence charSequence;
        s79 s79Var = this.r;
        if (s79Var != null) {
            if ((!this.j6 || (charSequence = this.o6) == null) && (!this.P6 || (charSequence = this.O6) == null)) {
                charSequence = this.N6;
            }
            if (!s79Var.o(charSequence, !this.J1) || this.fragmentView == null) {
                return;
            }
            k3(false);
        }
    }

    public final float B2() {
        if (this.W == null) {
            return 0.0f;
        }
        return this.W.getVisibilityFactor() * cn.M(22.0f);
    }

    public final void B3(int i, TLRPC.User user, TLRPC.ChatParticipant chatParticipant, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z) {
        boolean[] zArr = new boolean[1];
        a89 a89Var = new a89(this, user.id, this.i1, tL_chatAdminRights, this.I2.default_banned_rights, tL_chatBannedRights, str, i, zArr, user);
        a89Var.b1 = new b89(this, i, chatParticipant, z, zArr);
        presentFragment(a89Var);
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
        TLRPC.ChatParticipants chatParticipants;
        boolean z3;
        CharSequence charSequence;
        boolean l;
        boolean z4;
        long f;
        long j;
        xz5 m;
        xz5 m2;
        xz5 C;
        View m3;
        TLRPC.Chat chat;
        xz5 xz5Var;
        int i;
        TLRPC.VideoSize videoSize;
        dzc dzcVar;
        TLRPC.User user;
        xz5 xz5Var2;
        xz5 xz5Var3;
        TLRPC.User user2;
        TLRPC.UserStatus userStatus;
        boolean z5;
        v4b v4bVar;
        r99 r99Var;
        Drawable drawable;
        boolean z6;
        boolean I2;
        boolean z7;
        boolean z8;
        q22 q22Var;
        String str2;
        TL_stars.Tl_starsRating tl_starsRating;
        TL_stars.Tl_starsRating tl_starsRating2;
        xz5 xz5Var4;
        gq3 gq3Var;
        yo3 yo3Var;
        if (this.b0 == null || this.f == null || getParentActivity() == null) {
            return;
        }
        hx5 hx5Var = this.parentLayout;
        if (hx5Var == null || hx5Var.getFragmentStack().size() < 2) {
            obj = null;
        } else {
            Object obj2 = (org.telegram.ui.ActionBar.e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2);
            obj = obj2 instanceof q22 ? obj2 : null;
            if (obj2 instanceof sw6) {
                obj2 = ((sw6) obj2).Q;
            }
            if ((obj2 instanceof gq3) && (yo3Var = (gq3Var = (gq3) obj2).K3) != null) {
                fp3 fp3Var = yo3Var.a;
                if (j19.B(fp3Var)) {
                    this.u5 = gq3Var;
                    obj = fp3Var;
                }
            }
        }
        if (obj instanceof yx1) {
            yx1 yx1Var = (yx1) obj;
            if (yx1Var.t1 != null && yx1Var.k4 == 8) {
                z2 = true;
                this.E5 = false;
                this.F5 = false;
                str = "";
                if (this.h1 == 0) {
                    TLRPC.User a2 = getMessagesController().a2(Long.valueOf(this.h1));
                    if (a2 == null) {
                        return;
                    }
                    TLRPC.UserProfilePhoto userProfilePhoto = a2.photo;
                    boolean z9 = userProfilePhoto != null && userProfilePhoto.personal;
                    TLRPC.FileLocation fileLocation = userProfilePhoto != null ? userProfilePhoto.photo_big : null;
                    this.t0.q(a2);
                    boolean z10 = z9;
                    TLRPC.EmojiStatus emojiStatus = getMessagesController().O2(a2.id) ? null : a2.emoji_status;
                    fq7 fq7Var = this.B6;
                    fq7 a = fq7.a(emojiStatus);
                    this.B6 = a;
                    if (a == null) {
                        int n = uwc.n(a2);
                        gq7 gq7Var = pq7.v1(this.currentAccount).L3;
                        a = gq7Var == null ? null : gq7Var.d(n);
                        this.B6 = a;
                    }
                    if (fq7Var != a) {
                        J4();
                    }
                    t99 t99Var = this.g1;
                    if (t99Var != null) {
                        boolean z11 = emojiStatus instanceof TLRPC.TL_emojiStatusCollectible;
                        t99Var.b(z11 ? ((TLRPC.TL_emojiStatusCollectible) emojiStatus).pattern_document_id : uwc.m(a2), z11);
                    }
                    yeb yebVar = this.W;
                    if (yebVar != null) {
                        yebVar.b.a(this.B6);
                        yebVar.invalidate();
                    }
                    P3(emojiStatus instanceof TLRPC.TL_emojiStatusCollectible ? emojiStatus : null);
                    xz5 m4 = xz5.m(hwc.w0, 0, a2);
                    xz5 m5 = xz5.m(hwc.w0, 1, a2);
                    xz5 m6 = xz5.m(hwc.w0, 4, a2);
                    TLRPC.UserFull userFull = this.z2;
                    if (userFull != null) {
                        TLRPC.UserProfilePhoto userProfilePhoto2 = a2.photo;
                        videoSize = ok4.U((userProfilePhoto2 == null || !userProfilePhoto2.personal) ? userFull.profile_photo : userFull.personal_photo);
                        if (videoSize != null) {
                            dzcVar = new dzc(videoSize, a2.premium, 2);
                            xz5 C2 = this.r0.C(m5, m4);
                            if (this.M2 == null) {
                                this.r0.H(dzcVar, m4, m5, z);
                            }
                            if (this.N2 == null) {
                                if (videoSize != null) {
                                    this.i0.setImageDrawable(dzcVar);
                                } else {
                                    if (m6 == null || a2.photo.personal) {
                                        user = a2;
                                        xz5Var3 = m5;
                                        q79 q79Var = this.i0;
                                        q79Var.a.X(C2, "g", m4, "100_100", xz5Var3, "50_50", this.t0, 0L, null, user, 1);
                                        xz5Var2 = m4;
                                        q79Var.f();
                                    } else {
                                        this.i0.getImageReceiver().B1 = true;
                                        q79 q79Var2 = this.i0;
                                        user = a2;
                                        xz5Var3 = m5;
                                        q79Var2.a.X(m6, "avatar", m4, "50_50", xz5Var3, "50_50", this.t0, 0L, null, user, 1);
                                        q79Var2.f();
                                        xz5Var2 = m4;
                                    }
                                    int i2 = this.S2;
                                    if (xz5Var3 == null ? i2 == -1 : i2 != -1) {
                                        w4(false, false);
                                        k3(true);
                                    }
                                    if (xz5Var2 != null || ((xz5Var4 = this.F0) != null && xz5Var2.s == xz5Var4.s)) {
                                        user2 = user;
                                    } else {
                                        this.F0 = xz5Var2;
                                        TLRPC.User user3 = user;
                                        getFileLoader().Y(xz5Var2, user3, null, 0, 1);
                                        user2 = user3;
                                    }
                                    CharSequence r = uwc.r(user2);
                                    if (user2.id != getUserConfig().e()) {
                                        long j2 = user2.id;
                                        if (j2 == 489000) {
                                            str = xo6.M0(2131743062, null);
                                        } else if (j2 == 333000 || j2 == 777000 || j2 == 42777) {
                                            str = xo6.M0(2131745114, null);
                                        } else if (pq7.N2(user2)) {
                                            str = xo6.M0(2131743771, null);
                                        } else if (this.v2) {
                                            int i3 = user2.bot_active_users;
                                            str = i3 != 0 ? xo6.H(',', "BotUsers", i3) : uwc.e(user2);
                                        } else {
                                            boolean[] zArr = this.N0;
                                            zArr[0] = false;
                                            str = xo6.d0(this.currentAccount, user2, zArr, z10 ? new boolean[1] : null);
                                            boolean z12 = (zArr[0] || getUserConfig().p() || (userStatus = user2.status) == null || (!(userStatus instanceof TLRPC.TL_userStatusRecently) && !(userStatus instanceof TLRPC.TL_userStatusLastMonth) && !(userStatus instanceof TLRPC.TL_userStatusLastWeek)) || !userStatus.by_me) ? false : true;
                                            s79 s79Var = this.r;
                                            z5 = z12;
                                            if (s79Var != null) {
                                                z5 = z12;
                                                if (!this.j6) {
                                                    int i4 = (zArr[0] && this.B6 == null) ? l8c.ki : l8c.v8;
                                                    s79Var.setTag(Integer.valueOf(i4));
                                                    z5 = z12;
                                                    if (!this.t2) {
                                                        this.r.setTextColor(N1(l8c.u0(i4, this.D0), Boolean.valueOf(zArr[0])));
                                                        z5 = z12;
                                                    }
                                                }
                                            }
                                            TLRPC.UserProfilePhoto userProfilePhoto3 = user2.photo;
                                            this.F5 = userProfilePhoto3 == null && userProfilePhoto3.personal;
                                            r = u24.m(r, this.f.getPaint().getFontMetricsInt(), false, null, 0);
                                            if (z2) {
                                                this.i0.setAnimateFromImageReceiver(((yx1) obj).t1.getAvatarImageView().getImageReceiver());
                                            }
                                            this.f.l(r, false);
                                            v4bVar = this.simpleActionBar;
                                            if (v4bVar != null) {
                                                v4bVar.setTitle(r);
                                            }
                                            this.r.setDrawablePadding(cn.M(9.0f));
                                            this.r.setRightDrawableInside(true);
                                            s79 s79Var2 = this.r;
                                            if (z5) {
                                                r99Var = null;
                                            } else {
                                                if (this.U6 == null) {
                                                    r99 r99Var2 = new r99(xo6.M0(2131744340, null));
                                                    this.U6 = r99Var2;
                                                    r99Var2.setAlpha((int) (Math.min(1.0f, this.T1 / r2()) * 255.0f));
                                                    this.U6.a(or2.f(this.o2, l8c.q1(0.5f, l8c.a(0.18f, -0.1f, this.f1)), 603979775));
                                                }
                                                r99Var = this.U6;
                                            }
                                            s79Var2.i(r99Var);
                                            this.r.setRightDrawableOnClick(!z5 ? new k69(this, (byte) 6) : null);
                                            if (this.H2 == null) {
                                                drawable = this.x;
                                                if (drawable == null) {
                                                    drawable = l8c.f4.getConstantState().newDrawable().mutate();
                                                    this.x = drawable;
                                                }
                                            } else {
                                                drawable = null;
                                            }
                                            this.f.setRightDrawableOutside(false);
                                            z6 = user2.scam;
                                            if (!z6 || user2.fake) {
                                                kv1 kv1Var = this.f;
                                                int i5 = !z6 ? 1 : 0;
                                                if (this.O == null) {
                                                    cca ccaVar = new cca(i5);
                                                    this.O = ccaVar;
                                                    ccaVar.b(l8c.u0(l8c.b8, this.D0));
                                                }
                                                kv1Var.j(this.O);
                                                this.n = xo6.M0(2131745421, null);
                                            } else {
                                                boolean z13 = user2.verified;
                                                kv1 kv1Var2 = this.f;
                                                if (z13) {
                                                    kv1Var2.j(G2());
                                                    this.n = xo6.M0(2131754734, null);
                                                } else {
                                                    kv1Var2.j(null);
                                                    this.n = null;
                                                }
                                            }
                                            if (!pq7.N2(user2) || km3.f(emojiStatus) == 0) {
                                                getMessagesController().getClass();
                                                I2 = pq7.I2(user2);
                                                kv1 kv1Var3 = this.f;
                                                if (I2) {
                                                    kv1Var3.i(null);
                                                    this.h = null;
                                                    z7 = false;
                                                    z8 = false;
                                                } else {
                                                    kv1Var3.i(o2(null, true));
                                                    this.h = xo6.M0(2131754797, null);
                                                    z7 = true;
                                                    z8 = false;
                                                }
                                            } else {
                                                this.f.i(o2(emojiStatus, true));
                                                this.h = xo6.M0(2131754797, null);
                                                z8 = true;
                                                z7 = false;
                                            }
                                            if (drawable == null || this.H2 != null || user2.bot_verification_icon == 0) {
                                                this.f.setLeftDrawableOutside(false);
                                            } else {
                                                this.f.setLeftDrawableOutside(true);
                                                drawable = m2(user2.bot_verification_icon);
                                            }
                                            this.f.setLeftDrawable(drawable);
                                            if (!z8 || z7) {
                                                this.f.setRightDrawableOutside(true);
                                            }
                                            if (user2.self) {
                                                getMessagesController().getClass();
                                                if (pq7.I2(user2)) {
                                                    this.f.setRightDrawableOnClick(new k69(this, (byte) 7));
                                                }
                                            }
                                            if (!user2.self) {
                                                getMessagesController().getClass();
                                                if (pq7.I2(user2)) {
                                                    kv1 kv1Var4 = this.f;
                                                    TLRPC.User user4 = user2;
                                                    user2 = user4;
                                                    kv1Var4.setRightDrawableOnClick(new xh((Object) this, (Object) emojiStatus, (Object) user4, (Object) kv1Var4, (byte) 15));
                                                }
                                            }
                                            if (this.h1 != hwc.h(this.currentAccount).n) {
                                                if (this.E5) {
                                                    TLRPC.UserFull userFull2 = this.z2;
                                                    if (userFull2 == null || (tl_starsRating = userFull2.stars_rating) == null || tl_starsRating.stars >= 0) {
                                                        str2 = null;
                                                        str = xo6.M0(2131747388, null);
                                                    } else {
                                                        str2 = null;
                                                        str = xo6.M0(2131744623, null).toLowerCase(Locale.ROOT);
                                                    }
                                                } else {
                                                    str2 = null;
                                                }
                                                this.O6 = xo6.M0(2131750765, str2);
                                            } else {
                                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                                                spannableStringBuilder.append((CharSequence) " d ");
                                                TLRPC.UserProfilePhoto userProfilePhoto4 = user2.photo;
                                                spannableStringBuilder.append((CharSequence) xo6.M0((userProfilePhoto4 != null && userProfilePhoto4.personal && userProfilePhoto4.has_video) ? 2131751610 : 2131751611, null));
                                                spannableStringBuilder.setSpan(new kw3(), str.length() + 1, str.length() + 2, 0);
                                                this.O6 = spannableStringBuilder;
                                            }
                                            this.N6 = str;
                                            A4();
                                            q22Var = this.v5;
                                            if (q22Var != null) {
                                                q22Var.s();
                                            }
                                            this.i0.getImageReceiver().u0(PhotoViewer.T0(fileLocation) && (getLastStoryViewer() == null || getLastStoryViewer().w0.a != this.i0), this.y0 != null);
                                        }
                                    } else if (uwc.s(this.z2)) {
                                        this.E5 = true;
                                        TLRPC.PhotoSize y = ok4.y(this.z2.fallback_photo.sizes, 1000, false, null, false);
                                        if (y != null) {
                                            this.G5.b0(xz5.i(y, this.z2.fallback_photo), "50_50", null, 0L, null, hwc.h(this.currentAccount).f(), 0);
                                        }
                                    } else {
                                        TLRPC.UserFull userFull3 = this.z2;
                                        str = (userFull3 == null || (tl_starsRating2 = userFull3.stars_rating) == null || tl_starsRating2.stars >= 0) ? xo6.M0(2131747388, null) : xo6.M0(2131744623, null).toLowerCase(Locale.ROOT);
                                    }
                                    z5 = false;
                                    TLRPC.UserProfilePhoto userProfilePhoto32 = user2.photo;
                                    this.F5 = userProfilePhoto32 == null && userProfilePhoto32.personal;
                                    r = u24.m(r, this.f.getPaint().getFontMetricsInt(), false, null, 0);
                                    if (z2) {
                                    }
                                    this.f.l(r, false);
                                    v4bVar = this.simpleActionBar;
                                    if (v4bVar != null) {
                                    }
                                    this.r.setDrawablePadding(cn.M(9.0f));
                                    this.r.setRightDrawableInside(true);
                                    s79 s79Var22 = this.r;
                                    if (z5) {
                                    }
                                    s79Var22.i(r99Var);
                                    this.r.setRightDrawableOnClick(!z5 ? new k69(this, (byte) 6) : null);
                                    if (this.H2 == null) {
                                    }
                                    this.f.setRightDrawableOutside(false);
                                    z6 = user2.scam;
                                    if (z6) {
                                    }
                                    kv1 kv1Var5 = this.f;
                                    int i52 = !z6 ? 1 : 0;
                                    if (this.O == null) {
                                    }
                                    kv1Var5.j(this.O);
                                    this.n = xo6.M0(2131745421, null);
                                    if (pq7.N2(user2)) {
                                    }
                                    getMessagesController().getClass();
                                    I2 = pq7.I2(user2);
                                    kv1 kv1Var32 = this.f;
                                    if (I2) {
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
                                    if (this.h1 != hwc.h(this.currentAccount).n) {
                                    }
                                    this.N6 = str;
                                    A4();
                                    q22Var = this.v5;
                                    if (q22Var != null) {
                                    }
                                    this.i0.getImageReceiver().u0(PhotoViewer.T0(fileLocation) && (getLastStoryViewer() == null || getLastStoryViewer().w0.a != this.i0), this.y0 != null);
                                }
                            }
                            user = a2;
                            xz5Var2 = m4;
                            xz5Var3 = m5;
                            int i22 = this.S2;
                            if (xz5Var3 == null) {
                                w4(false, false);
                                k3(true);
                                if (xz5Var2 != null) {
                                }
                                user2 = user;
                                CharSequence r2 = uwc.r(user2);
                                if (user2.id != getUserConfig().e()) {
                                }
                                z5 = false;
                                TLRPC.UserProfilePhoto userProfilePhoto322 = user2.photo;
                                this.F5 = userProfilePhoto322 == null && userProfilePhoto322.personal;
                                r2 = u24.m(r2, this.f.getPaint().getFontMetricsInt(), false, null, 0);
                                if (z2) {
                                }
                                this.f.l(r2, false);
                                v4bVar = this.simpleActionBar;
                                if (v4bVar != null) {
                                }
                                this.r.setDrawablePadding(cn.M(9.0f));
                                this.r.setRightDrawableInside(true);
                                s79 s79Var222 = this.r;
                                if (z5) {
                                }
                                s79Var222.i(r99Var);
                                this.r.setRightDrawableOnClick(!z5 ? new k69(this, (byte) 6) : null);
                                if (this.H2 == null) {
                                }
                                this.f.setRightDrawableOutside(false);
                                z6 = user2.scam;
                                if (z6) {
                                }
                                kv1 kv1Var52 = this.f;
                                int i522 = !z6 ? 1 : 0;
                                if (this.O == null) {
                                }
                                kv1Var52.j(this.O);
                                this.n = xo6.M0(2131745421, null);
                                if (pq7.N2(user2)) {
                                }
                                getMessagesController().getClass();
                                I2 = pq7.I2(user2);
                                kv1 kv1Var322 = this.f;
                                if (I2) {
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
                                if (this.h1 != hwc.h(this.currentAccount).n) {
                                }
                                this.N6 = str;
                                A4();
                                q22Var = this.v5;
                                if (q22Var != null) {
                                }
                                this.i0.getImageReceiver().u0(PhotoViewer.T0(fileLocation) && (getLastStoryViewer() == null || getLastStoryViewer().w0.a != this.i0), this.y0 != null);
                            } else {
                                w4(false, false);
                                k3(true);
                                if (xz5Var2 != null) {
                                }
                                user2 = user;
                                CharSequence r22 = uwc.r(user2);
                                if (user2.id != getUserConfig().e()) {
                                }
                                z5 = false;
                                TLRPC.UserProfilePhoto userProfilePhoto3222 = user2.photo;
                                this.F5 = userProfilePhoto3222 == null && userProfilePhoto3222.personal;
                                r22 = u24.m(r22, this.f.getPaint().getFontMetricsInt(), false, null, 0);
                                if (z2) {
                                }
                                this.f.l(r22, false);
                                v4bVar = this.simpleActionBar;
                                if (v4bVar != null) {
                                }
                                this.r.setDrawablePadding(cn.M(9.0f));
                                this.r.setRightDrawableInside(true);
                                s79 s79Var2222 = this.r;
                                if (z5) {
                                }
                                s79Var2222.i(r99Var);
                                this.r.setRightDrawableOnClick(!z5 ? new k69(this, (byte) 6) : null);
                                if (this.H2 == null) {
                                }
                                this.f.setRightDrawableOutside(false);
                                z6 = user2.scam;
                                if (z6) {
                                }
                                kv1 kv1Var522 = this.f;
                                int i5222 = !z6 ? 1 : 0;
                                if (this.O == null) {
                                }
                                kv1Var522.j(this.O);
                                this.n = xo6.M0(2131745421, null);
                                if (pq7.N2(user2)) {
                                }
                                getMessagesController().getClass();
                                I2 = pq7.I2(user2);
                                kv1 kv1Var3222 = this.f;
                                if (I2) {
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
                                if (this.h1 != hwc.h(this.currentAccount).n) {
                                }
                                this.N6 = str;
                                A4();
                                q22Var = this.v5;
                                if (q22Var != null) {
                                }
                                this.i0.getImageReceiver().u0(PhotoViewer.T0(fileLocation) && (getLastStoryViewer() == null || getLastStoryViewer().w0.a != this.i0), this.y0 != null);
                            }
                        }
                    } else {
                        videoSize = null;
                    }
                    dzcVar = null;
                    xz5 C22 = this.r0.C(m5, m4);
                    if (this.M2 == null) {
                    }
                    if (this.N2 == null) {
                    }
                    user = a2;
                    xz5Var2 = m4;
                    xz5Var3 = m5;
                    int i222 = this.S2;
                    if (xz5Var3 == null) {
                    }
                } else if (this.i1 != 0) {
                    TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(this.i1));
                    if (N0 != null) {
                        this.I2 = N0;
                    } else {
                        N0 = this.I2;
                    }
                    da4 da4Var = this.b2;
                    if (da4Var != null) {
                        da4Var.j();
                    }
                    fq7 fq7Var2 = this.B6;
                    fq7 a3 = fq7.a(N0.emoji_status);
                    this.B6 = a3;
                    if (a3 == null) {
                        int I = hh2.I(N0);
                        gq7 gq7Var2 = pq7.v1(this.currentAccount).L3;
                        a3 = gq7Var2 == null ? null : gq7Var2.d(I);
                        this.B6 = a3;
                    }
                    if (fq7Var2 != a3) {
                        J4();
                    }
                    t99 t99Var2 = this.g1;
                    if (t99Var2 != null) {
                        t99Var2.b(hh2.J(N0), N0.emoji_status instanceof TLRPC.TL_emojiStatusCollectible);
                    }
                    TLRPC.EmojiStatus emojiStatus2 = N0.emoji_status;
                    P3(emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible ? (TLRPC.TL_emojiStatusCollectible) emojiStatus2 : null);
                    TLRPC.TL_forumTopic g = this.t1 ? getMessagesController().m4.g(this.i1, this.j1) : null;
                    if (hh2.T(N0)) {
                        if (!this.t1) {
                            TLRPC.ChatFull chatFull = this.y2;
                            if (chatFull != null) {
                                TLRPC.Chat chat2 = this.I2;
                                if (!chat2.megagroup) {
                                    if (chatFull.participants_count != 0) {
                                        if (!hh2.N(chat2)) {
                                        }
                                    }
                                }
                            }
                            G = this.I2.megagroup ? xo6.M0(2131748415, null).toLowerCase() : hh2.t0(N0) ? xo6.M0(2131752247, null).toLowerCase() : xo6.M0(2131752258, null).toLowerCase();
                        }
                        if (this.t1) {
                            int i6 = g != null ? g.totalMessagesCount - 1 : 0;
                            if (i6 > 0) {
                                xo6.G(i6, "messages", Integer.valueOf(i6));
                            } else {
                                xo6.a0("TopicProfileStatus", null, 2131743458, N0.title);
                            }
                            SpannableString spannableString = new SpannableString(">");
                            spannableString.setSpan(new pr2(R.drawable.arrow_newchat, 0), 0, 1, 33);
                            G = new SpannableStringBuilder(N0.title).append(' ').append((CharSequence) spannableString);
                            z3 = true;
                            if (z2) {
                                yx1 yx1Var2 = (yx1) obj;
                                boolean z14 = yx1Var2.t1.getSubtitleTextView() instanceof p5b;
                                qt1 qt1Var = yx1Var2.t1;
                                if (z14) {
                                    ((p5b) qt1Var.getSubtitleTextView()).getText();
                                } else if (qt1Var.getSubtitleTextView() instanceof kp) {
                                    ((kp) yx1Var2.t1.getSubtitleTextView()).getText();
                                }
                                this.i0.setAnimateFromImageReceiver(yx1Var2.t1.getAvatarImageView().getImageReceiver());
                            }
                            if (!this.t1) {
                                charSequence = g != null ? g.title : "";
                            } else if (hh2.p0(N0)) {
                                charSequence = xo6.M0(2131752143, null);
                            } else {
                                charSequence = N0.title;
                                if (charSequence == null) {
                                    charSequence = null;
                                }
                            }
                            if (charSequence == null) {
                                try {
                                    charSequence = u24.m(charSequence, this.f.getPaint().getFontMetricsInt(), false, null, 0);
                                } catch (Exception unused) {
                                }
                                l = this.f.l(charSequence, false);
                                v4b v4bVar2 = this.simpleActionBar;
                                if (v4bVar2 != null) {
                                    v4bVar2.setTitle(charSequence);
                                }
                            } else {
                                l = false;
                            }
                            this.f.setLeftDrawableOutside(false);
                            this.f.setLeftDrawable((Drawable) null);
                            this.f.setRightDrawableOutside(false);
                            this.f.setRightDrawableOnClick(null);
                            this.n = null;
                            z4 = N0.scam;
                            if (!z4 || N0.fake) {
                                kv1 kv1Var6 = this.f;
                                int i7 = !z4 ? 1 : 0;
                                if (this.O == null) {
                                    cca ccaVar2 = new cca(i7);
                                    this.O = ccaVar2;
                                    ccaVar2.b(l8c.u0(l8c.b8, this.D0));
                                }
                                kv1Var6.j(this.O);
                                this.h = xo6.M0(2131745421, null);
                            } else {
                                boolean z15 = N0.verified;
                                kv1 kv1Var7 = this.f;
                                if (z15) {
                                    kv1Var7.j(G2());
                                    this.h = xo6.M0(2131754734, null);
                                } else {
                                    kv1Var7.j(null);
                                    this.h = null;
                                }
                            }
                            f = km3.f(N0.emoji_status);
                            kv1 kv1Var8 = this.f;
                            if (f == 0) {
                                kv1Var8.i(o2(N0.emoji_status, false));
                                this.f.setRightDrawableOutside(true);
                                this.h = null;
                                if (hh2.w(1, N0)) {
                                    this.f.setRightDrawableOnClick(new k69(this, (byte) 8));
                                    if (this.V) {
                                        this.V = true;
                                        getMediaDataController().b1();
                                    }
                                } else {
                                    TLRPC.EmojiStatus emojiStatus3 = N0.emoji_status;
                                    if (emojiStatus3 instanceof TLRPC.TL_emojiStatusCollectible) {
                                        this.f.setRightDrawableOnClick(new u69(this, ((TLRPC.TL_emojiStatusCollectible) emojiStatus3).slug, r9 ? (byte) 1 : (byte) 0));
                                    }
                                }
                            } else {
                                kv1Var8.i(null);
                            }
                            j = N0.bot_verification_icon;
                            kv1 kv1Var9 = this.f;
                            if (j == 0) {
                                kv1Var9.setLeftDrawableOutside(true);
                                this.f.setLeftDrawable(m2(N0.bot_verification_icon));
                            } else {
                                kv1Var9.setLeftDrawable((Drawable) null);
                            }
                            if (hh2.d0(this.currentAccount, this.l1)) {
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                spannableStringBuilder2.append((CharSequence) "* ");
                                spannableStringBuilder2.setSpan(new pr2(R.drawable.mini_ephemeral_hidden_16, 0), 0, 1, 33);
                                spannableStringBuilder2.append((CharSequence) xo6.M0(2131751849, null));
                                spannableStringBuilder2.append((CharSequence) " * ");
                                int length = spannableStringBuilder2.length();
                                spannableStringBuilder2.setSpan(new kw3(), length - 2, length - 1, 33);
                                spannableStringBuilder2.append(G);
                                G = spannableStringBuilder2;
                            }
                            this.N6 = G;
                            this.O6 = null;
                            A4();
                            if (this.t1) {
                                s79 s79Var3 = this.r;
                                if (z3) {
                                    s79Var3.setOnClickListener(new k69(this, (byte) 9));
                                } else {
                                    s79Var3.setOnClickListener(null);
                                    this.r.setClickable(false);
                                }
                            }
                            if (l) {
                                k3(true);
                            }
                            TLRPC.ChatPhoto chatPhoto = N0.photo;
                            TLRPC.FileLocation fileLocation2 = (chatPhoto != null || this.t1) ? null : chatPhoto.photo_big;
                            if (!this.t1) {
                                px4.p(this.i0, g, true, true, this.D0);
                                m2 = null;
                                C = null;
                                m = null;
                            } else if (hh2.p0(this.I2)) {
                                TLRPC.Chat x1 = getMessagesController().x1(this.I2.id);
                                this.t0.p(x1);
                                m = xz5.m(this.currentAccount, 0, x1);
                                m2 = xz5.m(this.currentAccount, 1, x1);
                                C = this.r0.C(m2, m);
                            } else {
                                this.t0.p(N0);
                                m = xz5.m(this.currentAccount, 0, N0);
                                m2 = xz5.m(this.currentAccount, 1, N0);
                                r79 r79Var = this.r0;
                                C = r79Var != null ? r79Var.C(m2, m) : null;
                            }
                            boolean H = this.r0.H(null, m, m2, z);
                            if ((m != null || H) && this.t2 && (m3 = this.c.m(0)) != null) {
                                this.a.C0(0, m3.getTop() - r2(), m93.h);
                            }
                            String str3 = (C == null && C.p == 2) ? "g" : null;
                            if (this.N2 == null || this.t1) {
                                chat = N0;
                            } else {
                                TLRPC.Chat chat3 = N0;
                                this.i0.k(C, str3, m2, "50_50", this.t0, chat3);
                                chat = chat3;
                            }
                            if (m != null && ((xz5Var = this.F0) == null || m.s != xz5Var.s)) {
                                this.F0 = m;
                                getFileLoader().Y(m, chat, null, 0, 1);
                            }
                            this.i0.getImageReceiver().u0(PhotoViewer.T0(fileLocation2) && (getLastStoryViewer() == null || getLastStoryViewer().w0.a != this.i0), this.y0 != null);
                        } else if (!this.I2.megagroup) {
                            xo6.S(new int[1], this.y2.participants_count);
                            boolean z16 = this.I2.megagroup;
                            TLRPC.ChatFull chatFull2 = this.y2;
                            if (z16) {
                                xo6.G(chatFull2.participants_count, "Members", new Object[0]);
                                G = xo6.H(',', "Members", this.y2.participants_count);
                            } else {
                                xo6.G(chatFull2.participants_count, "Subscribers", new Object[0]);
                                G = xo6.H(',', "Subscribers", this.y2.participants_count);
                            }
                        } else if (this.F2 <= 1 || (i = this.y2.participants_count) == 0) {
                            int i8 = this.y2.participants_count;
                            if (i8 == 0) {
                                G = N0.has_geo ? xo6.M0(2131748278, null).toLowerCase() : hh2.t0(N0) ? xo6.M0(2131748274, null).toLowerCase() : xo6.M0(2131748277, null).toLowerCase();
                            } else {
                                xo6.G(i8, "Members", new Object[0]);
                                G = xo6.H(',', "Members", this.y2.participants_count);
                            }
                        } else {
                            xo6.G(i, "Members", new Object[0]);
                            xo6.G(Math.min(this.F2, this.y2.participants_count), "OnlineCount", new Object[0]);
                            G = yz6.m(xo6.H(',', "Members", this.y2.participants_count), ", ", xo6.H(',', "OnlineCount", Math.min(this.F2, this.y2.participants_count)));
                        }
                    } else if (hh2.k0(N0)) {
                        G = xo6.M0(2131742172, null);
                    } else if (hh2.l0(N0)) {
                        G = xo6.M0(2131742178, null);
                    } else {
                        int i9 = N0.participants_count;
                        TLRPC.ChatFull chatFull3 = this.y2;
                        if (chatFull3 != null && (chatParticipants = chatFull3.participants) != null) {
                            i9 = chatParticipants.participants.size();
                        }
                        G = (i9 == 0 || this.F2 <= 1) ? xo6.G(i9, "Members", new Object[0]) : yz6.m(xo6.G(i9, "Members", new Object[0]), ", ", xo6.G(this.F2, "OnlineCount", new Object[0]));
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
                    z4 = N0.scam;
                    if (z4) {
                    }
                    kv1 kv1Var62 = this.f;
                    int i72 = !z4 ? 1 : 0;
                    if (this.O == null) {
                    }
                    kv1Var62.j(this.O);
                    this.h = xo6.M0(2131745421, null);
                    f = km3.f(N0.emoji_status);
                    kv1 kv1Var82 = this.f;
                    if (f == 0) {
                    }
                    j = N0.bot_verification_icon;
                    kv1 kv1Var92 = this.f;
                    if (j == 0) {
                    }
                    if (hh2.d0(this.currentAccount, this.l1)) {
                    }
                    this.N6 = G;
                    this.O6 = null;
                    A4();
                    if (this.t1) {
                    }
                    if (l) {
                    }
                    TLRPC.ChatPhoto chatPhoto2 = N0.photo;
                    if (chatPhoto2 != null) {
                    }
                    if (!this.t1) {
                    }
                    boolean H2 = this.r0.H(null, m, m2, z);
                    if (m != null) {
                    }
                    this.a.C0(0, m3.getTop() - r2(), m93.h);
                    if (C == null) {
                    }
                    if (this.N2 == null) {
                    }
                    chat = N0;
                    if (m != null) {
                        this.F0 = m;
                        getFileLoader().Y(m, chat, null, 0, 1);
                    }
                    this.i0.getImageReceiver().u0(PhotoViewer.T0(fileLocation2) && (getLastStoryViewer() == null || getLastStoryViewer().w0.a != this.i0), this.y0 != null);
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

    @Override // l06
    public final boolean C() {
        return false;
    }

    public final int C2() {
        if (this.t1) {
            return 0;
        }
        if (this.i1 == 0 || !hh2.c0(getMessagesController().N0(Long.valueOf(this.i1)))) {
            return cn.M(50.0f);
        }
        return cn.M(j3() ? 24.0f : 38.0f);
    }

    public final void C3(String str, p1 p1Var) {
        if (str.startsWith("@")) {
            getMessagesController().M3(str.substring(1), this, 0, p1Var);
            return;
        }
        if (str.startsWith("#") || str.startsWith("$")) {
            gq3 gq3Var = new gq3(null);
            gq3Var.s2 = str;
            presentFragment(gq3Var);
        } else {
            if (!str.startsWith("/") || this.parentLayout.getFragmentStack().size() <= 1) {
                return;
            }
            org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2);
            if (eVar instanceof yx1) {
                finishFragment();
                ((yx1) eVar).e0.R1(null, str, false, false);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x020e, code lost:
    
        if ((r4 instanceof org.telegram.tgnet.TLRPC.TL_fileLocationToBeDeprecated) == false) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0bb4, code lost:
    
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
    /* JADX WARN: Removed duplicated region for block: B:146:0x0b79  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0b85  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0b9e  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0ba8  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0bc1  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0bca  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0bd2  */
    /* JADX WARN: Removed duplicated region for block: B:186:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0b98  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x05a5  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x05ad  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x05b6  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x06fd  */
    /* JADX WARN: Removed duplicated region for block: B:443:0x0740  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:566:0x097f  */
    /* JADX WARN: Removed duplicated region for block: B:614:0x0b6a  */
    /* JADX WARN: Removed duplicated region for block: B:642:0x0aab  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C4() {
        boolean z;
        int i;
        int i2;
        TLRPC.ChatFull chatFull;
        TLRPC.ChatParticipants chatParticipants;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        TLRPC.ChatFull chatFull2;
        TLRPC.ChatFull chatFull3;
        TLRPC.ChatParticipants chatParticipants2;
        ArrayList<TLRPC.ChatParticipant> arrayList;
        TLRPC.ChatFull chatFull4;
        int i3;
        int i4;
        h79 h79Var;
        f69 f69Var;
        lc9 lc9Var;
        int i5;
        int i6;
        TLRPC.UserFull userFull;
        int i7;
        TLRPC.UserFull userFull2;
        TL_payments.starRefProgram starrefprogram;
        ea9 ea9Var;
        TLRPC.UserFull userFull3;
        TLRPC.ChatFull chatFull5;
        TLRPC.UserFull userFull4;
        TLRPC.ChatFull chatFull6;
        TLRPC.UserFull userFull5;
        TL_bots.BotInfo botInfo;
        TLRPC.UserFull userFull6;
        TLRPC.UserFull userFull7;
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
        this.U4 = (this.h1 == 0 || (userFull7 = this.z2) == null || userFull7.wallet_card == null || (this.u0 != null && !this.v1)) ? false : true;
        this.W4 = -1;
        this.X4 = -1;
        this.Y4 = -1;
        ArrayList arrayList2 = this.c5;
        arrayList2.clear();
        ArrayList arrayList3 = this.d5;
        arrayList3.clear();
        s1b s1bVar = this.U;
        if (s1bVar != null) {
            int[] iArr = s1bVar.c;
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
                long j = this.i1;
                if (j != 0) {
                    qp7 M0 = pq7.v1(this.currentAccount).M0(-j);
                    if (M0 != null) {
                    }
                }
                if (this.v2) {
                    long j2 = this.h1;
                    if (j2 != 0) {
                        qp7 M02 = pq7.v1(this.currentAccount).M0(j2);
                        if (M02 != null) {
                        }
                    }
                }
            }
            if (this.h1 == 0) {
                TLRPC.User a2 = getMessagesController().a2(Long.valueOf(this.h1));
                TLRPC.UserFull userFull8 = this.z2;
                if (userFull8 != null && userFull8.saved_music != null && (this.u0 == null || this.v1)) {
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
                if (!uwc.D(a2) || this.v1) {
                    String p = uwc.p(a2);
                    TLRPC.UserFull userFull9 = this.z2;
                    Object[] objArr = ((userFull9 == null || TextUtils.isEmpty(userFull9.about)) && (a2 == null || TextUtils.isEmpty(p))) ? false : true;
                    Object[] objArr2 = (a2 == null || (TextUtils.isEmpty(a2.phone) && TextUtils.isEmpty(this.r5))) ? false : true;
                    if (!this.v2 && (userFull3 = this.z2) != null && userFull3.unofficial_security_risk) {
                        int i13 = this.R2;
                        this.u4 = i13;
                        this.R2 = i13 + 2;
                        this.v4 = i13 + 1;
                    }
                    TLRPC.UserFull userFull10 = this.z2;
                    if (userFull10 == null || (userFull10.flags2 & 64) == 0 || ((ea9Var = this.A2) != null && ea9Var.c && ea9Var.d.isEmpty())) {
                        i = 0;
                        i2 = i8;
                    } else {
                        i = 0;
                        i2 = i8;
                        TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(this.z2.personal_channel_id));
                        if (N0 != null && (hh2.t0(N0) || !hh2.r0(N0))) {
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
                    TLRPC.UserFull userFull11 = this.z2;
                    if (userFull11 != null && !TextUtils.isEmpty(userFull11.about)) {
                        int i16 = this.R2;
                        this.R2 = i16 + 1;
                        this.N3 = i16;
                    }
                    if (a2 != null && p != null) {
                        int i17 = this.R2;
                        this.R2 = i17 + 1;
                        this.P3 = i17;
                    }
                    TLRPC.UserFull userFull12 = this.z2;
                    if (userFull12 != null) {
                        if (userFull12.birthday != null) {
                            int i18 = this.R2;
                            this.R2 = i18 + 1;
                            this.Y2 = i18;
                        }
                        if (userFull12.business_work_hours != null) {
                            int i19 = this.R2;
                            this.R2 = i19 + 1;
                            this.S3 = i19;
                        }
                        if (userFull12.business_location != null) {
                            int i20 = this.R2;
                            this.R2 = i20 + 1;
                            this.T3 = i20;
                        }
                        if (userFull12.note != null) {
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
                    if (this.v2 && a2 != null && a2.bot_has_main_app) {
                        int i23 = this.R2;
                        this.R2 = i23 + 1;
                        this.o4 = i23;
                    }
                    TL_agent.settings settingsVar = J2() ? getMessagesController().D0().d : null;
                    if (settingsVar != null && settingsVar.keys.isEmpty()) {
                        int i24 = this.R2;
                        this.R2 = i24 + 1;
                        this.p4 = i24;
                    }
                    int i25 = this.R2;
                    this.R2 = i25 + 1;
                    this.V3 = i25;
                    if (settingsVar != null && !settingsVar.keys.isEmpty()) {
                        int i26 = this.R2;
                        this.q4 = i26;
                        int size = settingsVar.keys.size() + i26;
                        this.r4 = size;
                        this.s4 = size;
                        this.R2 = size + 2;
                        this.t4 = size + 1;
                    }
                    if (a2 != null && a2.linked_community_id != 0) {
                        int i27 = this.R2;
                        this.w4 = i27;
                        this.R2 = i27 + 2;
                        this.x4 = i27 + 1;
                    }
                    if (this.v2 && (userFull2 = this.z2) != null && (starrefprogram = userFull2.starref_program) != null && (starrefprogram.flags & 2) == 0 && getMessagesController().r4.R2.f()) {
                        int i28 = this.R2;
                        this.W3 = i28;
                        this.R2 = i28 + 2;
                        this.X3 = i28 + 1;
                    }
                    if (this.v2) {
                        if (this.w2 == null && getContext() != null) {
                            this.w2 = st0.d(getContext(), this.currentAccount, this.h1);
                        }
                        if (this.x2 == null && getContext() != null) {
                            this.x2 = tr0.b(getContext(), this.currentAccount, this.h1);
                        }
                        st0 st0Var = this.w2;
                        int i29 = (st0Var == null || !st0Var.d) ? i : 1;
                        tr0 tr0Var = this.x2;
                        int i30 = (tr0Var == null || !tr0Var.f) ? i : 1;
                        TLRPC.UserFull userFull13 = this.z2;
                        if (userFull13 == null || !userFull13.bot_can_manage_emoji_status) {
                            if (!mva.d((Activity) getContext(), this.currentAccount, this.h1)) {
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
                    if (a2 != null && !this.v2 && encryptedChat == null && a2.id != getUserConfig().e() && this.n1) {
                        int i37 = this.R2;
                        this.W4 = i37;
                        this.R2 = i37 + 2;
                        this.Y4 = i37 + 1;
                    }
                    if (this.v2 && a2 != null && a2.bot && a2.bot_can_edit) {
                        int i38 = this.R2;
                        this.e4 = i38;
                        this.R2 = i38 + 2;
                        this.f4 = i38 + 1;
                    }
                    if (a2 != null && a2.bot) {
                        TLRPC.UserFull userFull14 = this.z2;
                        if (userFull14 != null && userFull14.can_view_revenue && gw0.g(this.currentAccount).i(this.h1) > 0) {
                            int i39 = this.R2;
                            this.R2 = i39 + 1;
                            this.N4 = i39;
                        }
                        if (gw0.g(this.currentAccount).c(this.h1).amount > 0 || !gw0.g(this.currentAccount).k(this.h1).a[i].isEmpty()) {
                            int i40 = this.R2;
                            this.R2 = i40 + 1;
                            this.M4 = i40;
                        }
                    }
                    if (a2 != null && this.v2 && !a2.bot_nochats) {
                        int i41 = this.R2;
                        this.g4 = i41;
                        this.R2 = i41 + 2;
                        this.h4 = i41 + 1;
                    } else if (this.M4 >= 0) {
                        i6 = 1;
                        if (!this.v1 && this.q5 && a2 != null && !a2.contact && !a2.bot && !uwc.C(a2.id)) {
                            int i42 = this.R2;
                            this.R2 = i42 + 1;
                            this.d4 = i42;
                            i6 = 1;
                        }
                        if (!this.v1 && this.n5 != 0 && this.o5 < 0 && hh2.y(13, getMessagesController().N0(Long.valueOf(-this.o5)))) {
                            int i43 = this.R2;
                            this.R2 = i43 + 1;
                            this.a4 = i43;
                            i6 = 1;
                        }
                        if (!this.v1 || this.n5 == 0 || j03.r(this.currentAccount).x(this.h1)) {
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
                        if (!z || ((a2 != null && a2.bot && a2.bot_can_edit && a2.bot_has_main_app) || (!((userFull = this.z2) == null || userFull.common_chats_count == 0) || this.v1))) {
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
                        TLRPC.UserProfilePhoto userProfilePhoto = a2.photo;
                        if (userProfilePhoto != null) {
                            TLRPC.FileLocation fileLocation = userProfilePhoto.photo_big;
                            if (!(fileLocation instanceof TLRPC.TL_fileLocation_layer97)) {
                            }
                        }
                        r79 r79Var = this.r0;
                        if (r79Var == null || r79Var.getRealCount() == 0) {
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
                    if (getMessagesController().r4.W0.f() || !getMessagesController().L0.isEmpty()) {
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
                    ygb.v(this.currentAccount, true).m();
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
                    boolean z3 = g41.a;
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
                    TLRPC.ChatFull chatFull7 = this.y2;
                    if ((chatFull7 != null && (!TextUtils.isEmpty(chatFull7.about) || (this.y2.location instanceof TLRPC.TL_channelLocation))) || hh2.t0(this.I2)) {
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
                        TLRPC.ChatFull chatFull8 = this.y2;
                        if (chatFull8 != null) {
                            if (!TextUtils.isEmpty(chatFull8.about)) {
                                int i74 = this.R2;
                                this.R2 = i74 + 1;
                                this.O3 = i74;
                            }
                            if (this.y2.location instanceof TLRPC.TL_channelLocation) {
                                int i75 = this.R2;
                                this.R2 = i75 + 1;
                                this.M3 = i75;
                            }
                        }
                        if (hh2.t0(this.I2)) {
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
                    TLRPC.Chat chat = this.I2;
                    if (chat != null && chat.linked_community_id != 0) {
                        this.w4 = i81;
                        this.R2 = i81 + 2;
                        this.x4 = i81 + 1;
                    }
                    if (hh2.T(chat)) {
                        TLRPC.Chat chat2 = this.I2;
                        if (!chat2.megagroup) {
                            TLRPC.ChatFull chatFull9 = this.y2;
                            if (chatFull9 != null && (chat2.creator || chatFull9.can_view_participants)) {
                                if (this.d0 == null) {
                                    int i83 = this.R2;
                                    this.R2 = i83 + 1;
                                    this.E4 = i83;
                                }
                                int i84 = this.R2;
                                int i85 = i84 + 1;
                                this.R2 = i85;
                                this.I4 = i84;
                                if (chatFull9.requests_pending > 0) {
                                    int i86 = i84 + 2;
                                    this.R2 = i86;
                                    this.J4 = i85;
                                    i85 = i86;
                                }
                                int i87 = i85 + 1;
                                this.R2 = i87;
                                this.K4 = i85;
                                if (chatFull9.banned_count != 0 || chatFull9.kicked_count != 0) {
                                    this.R2 = i85 + 2;
                                    this.R4 = i87;
                                }
                                if ((chatFull9.can_view_stars_revenue && (gw0.g(this.currentAccount).c(-this.i1).amount > 0 || !gw0.g(this.currentAccount).k(-this.i1).a[0].isEmpty())) || ((chatFull4 = this.y2) != null && chatFull4.can_view_revenue && gw0.g(this.currentAccount).i(-this.i1) > 0)) {
                                    int i88 = this.R2;
                                    this.R2 = i88 + 1;
                                    this.O4 = i88;
                                }
                                int i89 = this.R2;
                                this.L4 = i89;
                                this.R2 = i89 + 2;
                                this.P4 = i89 + 1;
                            }
                            if (hh2.T(this.I2)) {
                                TLRPC.ChatFull chatFull10 = this.y2;
                                if (chatFull10 != null) {
                                    if (this.t1 || (chatParticipants = chatFull10.participants) == null || chatParticipants.participants == null || (chatParticipants instanceof TLRPC.TL_chatParticipantsForbidden)) {
                                        if (!hh2.r0(this.I2) && hh2.w(3, this.I2) && this.y2.participants_hidden) {
                                            int i90 = this.R2;
                                            this.H4 = i90;
                                            this.R2 = i90 + 2;
                                            this.S4 = i90 + 1;
                                        }
                                        f79 f79Var = this.R;
                                        if (f79Var != null) {
                                            f79Var.G1();
                                        }
                                    } else {
                                        if (hh2.w(3, this.I2) || (tL_chatBannedRights = this.I2.default_banned_rights) == null || !tL_chatBannedRights.invite_users) {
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
                                            f79 f79Var2 = this.R;
                                            if (f79Var2 != null) {
                                                f79Var2.n1(null, null);
                                            }
                                        } else {
                                            if (this.H4 != -1) {
                                                int i94 = this.R2;
                                                this.R2 = i94 + 1;
                                                this.S4 = i94;
                                            }
                                            f79 f79Var3 = this.R;
                                            if (f79Var3 != null) {
                                                f79Var3.n1(this.G2, this.y2);
                                            }
                                        }
                                    }
                                }
                            } else {
                                if (this.t1 || (chatFull3 = this.y2) == null || !this.I2.megagroup || (chatParticipants2 = chatFull3.participants) == null || (arrayList = chatParticipants2.participants) == null || arrayList.isEmpty()) {
                                    if (!hh2.r0(this.I2) && hh2.w(3, this.I2) && (chatFull2 = this.y2) != null && chatFull2.participants_hidden) {
                                        int i95 = this.R2;
                                        this.H4 = i95;
                                        this.R2 = i95 + 2;
                                        this.S4 = i95 + 1;
                                    }
                                    f79 f79Var4 = this.R;
                                    if (f79Var4 != null) {
                                        f79Var4.G1();
                                    }
                                } else {
                                    if (!hh2.r0(this.I2) && hh2.w(3, this.I2) && this.y2.participants_count < getMessagesController().V2) {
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
                                        f79 f79Var5 = this.R;
                                        if (f79Var5 != null) {
                                            f79Var5.n1(null, null);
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
                                            this.R.n1(this.G2, this.y2);
                                        }
                                    }
                                }
                                if (this.Y4 == -1) {
                                    TLRPC.Chat chat3 = this.I2;
                                    if (chat3.left && !chat3.kicked) {
                                        long j3 = pq7.z1(this.currentAccount).getLong("dialog_join_requested_time_" + this.l1, -1L);
                                        if (j3 <= 0 || System.currentTimeMillis() - j3 >= 120000) {
                                            f69 f69Var2 = this.d0;
                                            if (f69Var2 == null || !f69Var2.f()) {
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
                                                i3 = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? cn.m : i);
                                            } else {
                                                i3 = i;
                                            }
                                            if (this.a != null && i2 <= this.R2) {
                                                i5 = this.I0;
                                                if (i5 != 0) {
                                                }
                                                i4 = i;
                                                h79Var = this.a;
                                                if (h79Var != null) {
                                                    h79Var.setTranslateSelectorPosition(this.S3);
                                                }
                                                f69Var = this.d0;
                                                if (f69Var != null) {
                                                    f69Var.o(7, z2);
                                                }
                                                lc9Var = this.f0;
                                                if (lc9Var != null) {
                                                    TLRPC.UserFull userFull15 = this.z2;
                                                    if (userFull15 != null) {
                                                        lc9Var.setMusicDocument(userFull15.saved_music);
                                                    }
                                                    this.f0.setVisibility(this.T4 ? i4 : 8);
                                                    if (this.U4) {
                                                        this.g0.setBalance(this.z2.wallet_card.totalBalance());
                                                    }
                                                    u99 u99Var = this.g0;
                                                    if (!this.U4) {
                                                        i4 = 8;
                                                    }
                                                    u99Var.setVisibility(i4);
                                                    this.f0.invalidate();
                                                    this.g0.invalidate();
                                                    return;
                                                }
                                                return;
                                            }
                                            i4 = i;
                                            this.G0 = i4;
                                            h79Var = this.a;
                                            if (h79Var != null) {
                                            }
                                            f69Var = this.d0;
                                            if (f69Var != null) {
                                            }
                                            lc9Var = this.f0;
                                            if (lc9Var != null) {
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
                                h79Var = this.a;
                                if (h79Var != null) {
                                }
                                f69Var = this.d0;
                                if (f69Var != null) {
                                }
                                lc9Var = this.f0;
                                if (lc9Var != null) {
                                }
                            }
                            i4 = i;
                            this.G0 = i4;
                            h79Var = this.a;
                            if (h79Var != null) {
                            }
                            f69Var = this.d0;
                            if (f69Var != null) {
                            }
                            lc9Var = this.f0;
                            if (lc9Var != null) {
                            }
                        }
                    }
                    TLRPC.ChatFull chatFull11 = this.y2;
                    if ((chatFull11 != null && chatFull11.can_view_stars_revenue && (gw0.g(this.currentAccount).c(-this.i1).amount > 0 || !gw0.g(this.currentAccount).k(-this.i1).a[0].isEmpty())) || ((chatFull = this.y2) != null && chatFull.can_view_revenue && gw0.g(this.currentAccount).i(-this.i1) > 0)) {
                        int i104 = this.R2;
                        this.O4 = i104;
                        this.R2 = i104 + 2;
                        this.P4 = i104 + 1;
                    }
                    if (hh2.T(this.I2)) {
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
                    h79Var = this.a;
                    if (h79Var != null) {
                    }
                    f69Var = this.d0;
                    if (f69Var != null) {
                    }
                    lc9Var = this.f0;
                    if (lc9Var != null) {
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
            h79Var = this.a;
            if (h79Var != null) {
            }
            f69Var = this.d0;
            if (f69Var != null) {
            }
            lc9Var = this.f0;
            if (lc9Var != null) {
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
        z2 = i;
        if (this.V4 == -1) {
        }
        if (this.actionBar != null) {
        }
        if (this.a != null) {
        }
        i4 = i;
        this.G0 = i4;
        h79Var = this.a;
        if (h79Var != null) {
        }
        f69Var = this.d0;
        if (f69Var != null) {
        }
        lc9Var = this.f0;
        if (lc9Var != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:152:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x044d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean D3(float f, float f2, int i, View view) {
        TLRPC.Chat N0;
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
        String str3 = "";
        String str4 = null;
        byte b2 = 1;
        if (i == this.P3 || i == this.Z2) {
            if (this.h1 == 0) {
                if (this.i1 != 0 && (N0 = getMessagesController().N0(Long.valueOf(this.i1))) != null && (this.j1 != 0 || hh2.t0(N0))) {
                    K = hh2.K(N0, false);
                    b = km3.b(K, N0.usernames);
                    if (this.h1 != 0) {
                    }
                }
                return false;
            }
            TLRPC.User a2 = getMessagesController().a2(Long.valueOf(this.h1));
            K = uwc.p(a2);
            if (a2 != null && K != null) {
                b = km3.b(K, a2.usernames);
                if (this.h1 != 0) {
                    TLRPC.Chat N02 = getMessagesController().N0(Long.valueOf(this.i1));
                    if (hh2.t0(N02)) {
                        StringBuilder sb2 = new StringBuilder("https://");
                        sb2.append(getMessagesController().S2);
                        sb2.append("/");
                        sb2.append(hh2.K(N02, false));
                        if (this.j1 != 0) {
                            str3 = "/" + this.j1;
                        }
                        sb2.append(str3);
                        sb = sb2.toString();
                    } else {
                        StringBuilder sb3 = new StringBuilder("https://");
                        sb3.append(getMessagesController().S2);
                        sb3.append("/c/");
                        sb3.append(N02.id);
                        if (this.j1 != 0) {
                            str3 = "/" + this.j1;
                        }
                        sb3.append(str3);
                        sb = sb3.toString();
                    }
                    c89 c89Var = new c89(this, getParentActivity(), sb, sb);
                    showDialog(c89Var);
                    if (b != null && !b.editable) {
                        TLMethod_fragment_getCollectibleInfo tLMethod_fragment_getCollectibleInfo = new TLMethod_fragment_getCollectibleInfo();
                        TL_fragment.TL_inputCollectibleUsername tL_inputCollectibleUsername = new TL_fragment.TL_inputCollectibleUsername();
                        tL_inputCollectibleUsername.username = b.username;
                        tLMethod_fragment_getCollectibleInfo.collectible = tL_inputCollectibleUsername;
                        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_fragment_getCollectibleInfo, new zi8((Object) this, (Object) b, (Object) c89Var, (byte) 5)), getClassGuid());
                        return true;
                    }
                } else if (!f2(i, view3)) {
                    if (b != null && !b.editable) {
                        TLMethod_fragment_getCollectibleInfo tLMethod_fragment_getCollectibleInfo2 = new TLMethod_fragment_getCollectibleInfo();
                        TL_fragment.TL_inputCollectibleUsername tL_inputCollectibleUsername2 = new TL_fragment.TL_inputCollectibleUsername();
                        tL_inputCollectibleUsername2.username = b.username;
                        tLMethod_fragment_getCollectibleInfo2.collectible = tL_inputCollectibleUsername2;
                        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_fragment_getCollectibleInfo2, new al7(this, b, (byte) 15)), getClassGuid());
                        return true;
                    }
                    try {
                        d61.b0(this).i(xo6.M0(2131743111, null)).j();
                        ((ClipboardManager) org.telegram.messenger.a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", "@" + K));
                        return true;
                    } catch (Exception e) {
                        tk4.g(e, true);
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
                    TLRPC.User a22 = getMessagesController().a2(Long.valueOf(this.h1));
                    if (a22 != null && (str = a22.phone) != null && str.length() != 0 && getParentActivity() != null) {
                        byte b4 = 6;
                        if (i == this.K3 && a22.phone.startsWith("888")) {
                            TL_fragment.TL_inputCollectiblePhone tL_inputCollectiblePhone = new TL_fragment.TL_inputCollectiblePhone();
                            String str5 = a22.phone;
                            tL_inputCollectiblePhone.phone = str5;
                            TLMethod_fragment_getCollectibleInfo tLMethod_fragment_getCollectibleInfo3 = new TLMethod_fragment_getCollectibleInfo();
                            tLMethod_fragment_getCollectibleInfo3.collectible = tL_inputCollectiblePhone;
                            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_fragment_getCollectibleInfo3, new zi8(this, str5, a22, b4)), getClassGuid());
                            return true;
                        }
                        g76 K2 = g76.K(this, view3);
                        K2.Z(this.a.c1(view3, false));
                        K2.w = false;
                        if (i == this.K3) {
                            TLRPC.UserFull userFull3 = this.z2;
                            if (userFull3 != null && userFull3.phone_calls_available) {
                                K2.b(R.drawable.msg_calls, xo6.M0(2131752543, null), new h69(this, a22, b2), false);
                                if (this.z2.video_calls_available) {
                                    K2.b(R.drawable.msg_videocall, xo6.M0(2131743054, null), new h69(this, a22, b3), false);
                                }
                            }
                            if (!this.p5) {
                                K2.b(R.drawable.msg_calls_regular, xo6.M0(2131752577, null), new h69(this, a22, (byte) 3), false);
                            }
                        }
                        K2.b(R.drawable.msg_copy, xo6.M0(2131751690, null), new h69(this, a22, (byte) 4), false);
                        if (this.p5) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(cn.W2(xo6.M0(2131754203, null)));
                            int indexOf = TextUtils.indexOf((CharSequence) spannableStringBuilder, '*');
                            int lastIndexOf = TextUtils.lastIndexOf(spannableStringBuilder, '*');
                            if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
                                spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                                spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                                int i2 = lastIndexOf - 1;
                                spannableStringBuilder.setSpan(new etc(cn.o()), indexOf, i2, 33);
                                spannableStringBuilder.setSpan(new fx4(l8c.C6, this.D0), indexOf, i2, 33);
                            }
                            K2.k();
                            K2.p(13, cn.M(200.0f), spannableStringBuilder);
                            if (K2.C() instanceof TextView) {
                                TextView textView = (TextView) K2.C();
                                int i3 = l8c.C5;
                                n9c.R(textView, l8c.W(l8c.u0(i3, this.D0), 0, 6), null, n9c.M(i3), this.D0);
                                textView.setOnClickListener(new q30((byte) 14));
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
                    if (!f2(i, view3)) {
                        if (view3 instanceof s1) {
                            s1 s1Var = (s1) view3;
                            if (s1Var.f0 && s1Var.c0 <= 0.0f) {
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
                            boolean s = pq7.v1(this.currentAccount).o4.s();
                            boolean[] zArr = {i == this.a3 || i == this.O3 || i == this.N3};
                            String D0 = voc.D0();
                            rv rvVar = new rv(this, view3, str6, i, zArr, strArr, D0);
                            if (zArr[0]) {
                                ggf.b(str6, new ny1(this, strArr, zArr, D0, s, rvVar), new xc8(rvVar, (byte) 22), false);
                                return true;
                            }
                            rvVar.run();
                            return true;
                        }
                    }
                    return true;
                }
            } else if ((i == this.S3 || i == this.T3) && getParentActivity() != null && (userFull2 = this.z2) != null) {
                if (i != this.S3) {
                    if (i == this.T3 && !f2(i, view3)) {
                        TLRPC.TL_businessLocation tL_businessLocation = this.z2.business_location;
                        if (tL_businessLocation != null) {
                            str2 = tL_businessLocation.address;
                            String str7 = str2;
                            AtomicReference atomicReference = new AtomicReference();
                            c0 c0Var = new c0(R.drawable.popup_fixed_alert, 0, this.D0, getParentActivity());
                            c0Var.a0 = new Path();
                            c0Var.setFitItems(true);
                            t7.c(false, false, c0Var, R.drawable.msg_copy, xo6.M0(2131751690, null), false, this.D0).setOnClickListener(new eh((org.telegram.ui.ActionBar.e) this, (Object) atomicReference, (Serializable) str7, i, (byte) 6));
                            o8 o8Var = new o8(c0Var, -2, -2);
                            o8Var.e = true;
                            o8Var.c = (short) 220;
                            o8Var.setOutsideTouchable(true);
                            o8Var.setClippingEnabled(true);
                            o8Var.setAnimationStyle(R.style.PopupContextAnimation);
                            o8Var.setFocusable(true);
                            c0Var.measure(View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), TLObject.FLAG_31));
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
                            if (cn.S1()) {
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
                    str2 = la8.r0(this.currentAccount, userFull2.user, tL_businessWorkHours);
                    String str72 = str2;
                    AtomicReference atomicReference2 = new AtomicReference();
                    c0 c0Var2 = new c0(R.drawable.popup_fixed_alert, 0, this.D0, getParentActivity());
                    c0Var2.a0 = new Path();
                    c0Var2.setFitItems(true);
                    t7.c(false, false, c0Var2, R.drawable.msg_copy, xo6.M0(2131751690, null), false, this.D0).setOnClickListener(new eh((org.telegram.ui.ActionBar.e) this, (Object) atomicReference2, (Serializable) str72, i, (byte) 6));
                    o8 o8Var2 = new o8(c0Var2, -2, -2);
                    o8Var2.e = true;
                    o8Var2.c = (short) 220;
                    o8Var2.setOutsideTouchable(true);
                    o8Var2.setClippingEnabled(true);
                    o8Var2.setAnimationStyle(R.style.PopupContextAnimation);
                    o8Var2.setFocusable(true);
                    c0Var2.measure(View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), TLObject.FLAG_31));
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
                    if (cn.S1() && (view2 = this.parentLayout.getView()) != null) {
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

    public final void D4(boolean z) {
        int i = z ? 8 : 0;
        this.a.setVisibility(i);
        this.b.setVisibility(z ? 0 : 8);
        this.X0.getSearchContainer().setVisibility(z ? 0 : 8);
        vb9 vb9Var = this.z0;
        if (vb9Var != null) {
            vb9Var.setActive(!z);
        }
        this.actionBar.G(z);
        this.b0.setVisibility(i);
        t79 t79Var = this.y0;
        if (t79Var != null) {
            t79Var.setVisibility(i);
        }
        this.f.setVisibility(i);
        this.r.setVisibility(i);
        c5b c5bVar = this.W0;
        if (c5bVar != null) {
            c5bVar.setAlpha(1.0f);
            this.W0.setVisibility(i);
        }
        this.X0.setVisibility(i);
        this.i0.setAlpha(1.0f);
        this.b0.setAlpha(1.0f);
        t79 t79Var2 = this.y0;
        if (t79Var2 != null) {
            t79Var2.setAlpha(1.0f);
        }
        vb9 vb9Var2 = this.z0;
        if (vb9Var2 != null) {
            vb9Var2.setAlpha(1.0f);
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
            F3(Q1(), org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? cn.m : 0));
        } else {
            this.i2 = this.s6;
            this.k2 = this.t6;
        }
    }

    public final void E4() {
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

    @Override // rw6
    public final lb5 F() {
        return getBaseSimpleGlass().f();
    }

    public final p5b F2() {
        q22 q22Var;
        p5b titleTextView;
        if (this.M1 == 2 || (q22Var = this.v5) == null || q22Var.r() == null || (titleTextView = this.v5.r().getTitleTextView()) == null) {
            return null;
        }
        if ((titleTextView.getRightDrawable2() == null || this.f.getRightDrawable2() != null) && !O2(titleTextView)) {
            return null;
        }
        return titleTextView;
    }

    public final void F3(float f, float f2) {
        float max = Math.max(0.0f, Math.min(1.0f, (this.T1 - r2()) / ((this.a.getMeasuredWidth() - f2) - s2())));
        float O = ((cn.O(8.0f) + (cn.M(42.0f) * ((this.T1 >= ((float) r2()) || max >= 0.33f) ? cn.V1(2.2857144f, 3.2857144f, Math.min(1.0f, max * 3.0f)) : y50.A(f, 72.0f, 24.0f, 42.0f)))) * f) + ((float) Math.floor(this.actionBar.getTranslationY() + (xyb.f(f, 1.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f, this.actionBar.getOccupyStatusBar() ? cn.m : 0) - (cn.p * 21.0f))));
        this.i2 = (cn.M(7.0f) * f) + cn.M(1.3f) + O;
        this.k2 = (((float) Math.floor(cn.p * 11.0f)) * f) + O + cn.M(24.0f);
    }

    public final void F4(boolean z) {
        org.telegram.ui.ActionBar.a aVar;
        if ((this.y0 == null && this.z0 == null) || (aVar = this.actionBar) == null || this.simpleActionBar == null) {
            return;
        }
        float f = aVar.getOccupyStatusBar() ? cn.m : 0.0f;
        int M = cn.M(7.0f);
        float right = this.simpleActionBar.getBackButton().getRight() + M;
        float menuPillLeft = this.simpleActionBar.getMenuPillLeft() - M;
        t79 t79Var = this.y0;
        if (t79Var != null) {
            float x = ds1.x(this.actionBar.getHeight(), f, 2.0f, f);
            boolean z2 = Math.abs(right - t79Var.j0) > 0.1f || Math.abs(menuPillLeft - t79Var.k0) > 0.1f || Math.abs(x - t79Var.l0) > 0.1f;
            t79Var.j0 = right;
            t79Var.k0 = menuPillLeft;
            if (z) {
                t79Var.q0.f(true, menuPillLeft);
            }
            t79Var.l0 = x;
            if (z2) {
                t79Var.invalidate();
            }
        }
        vb9 vb9Var = this.z0;
        if (vb9Var != null) {
            float x2 = ds1.x(this.actionBar.getHeight(), f, 2.0f, f);
            int s2 = s2();
            boolean z3 = Math.abs(right - vb9Var.y) > 0.1f || Math.abs(menuPillLeft - vb9Var.H) > 0.1f || Math.abs(x2 - vb9Var.I) > 0.1f;
            vb9Var.y = right;
            vb9Var.H = menuPillLeft;
            if (z) {
                vb9Var.L.f(true, menuPillLeft);
            }
            vb9Var.I = x2;
            vb9Var.K = s2 + x2;
            if (z3) {
                vb9Var.invalidate();
            }
        }
    }

    public final g93 G2() {
        g93 g93Var = this.M;
        if (g93Var != null) {
            return g93Var;
        }
        this.y = l8c.O1.getConstantState().newDrawable().mutate();
        this.L = l8c.P1.getConstantState().newDrawable().mutate();
        fq7 fq7Var = this.B6;
        if (fq7Var != null) {
            boolean o = fq7Var.o(l8c.I.o());
            fq7 fq7Var2 = this.B6;
            int a = l8c.a(0.1f, l8c.I.o() ? -0.1f : -0.08f, o ? fq7Var2.k() : fq7Var2.i());
            Drawable drawable = this.y;
            int U0 = cn.U0(this.i6, 1.0f, a, l8c.u0(l8c.xj, this.D0));
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            drawable.setColorFilter(U0, mode);
            this.L.setColorFilter(cn.U0(this.i6, 1.0f, -1, l8c.u0(l8c.X5, this.D0)), mode);
        }
        g93 g93Var2 = new g93(new sr2(this.y, this.L), getParentActivity().getDrawable(R.drawable.verified_profile));
        this.M = g93Var2;
        return g93Var2;
    }

    public final void G3() {
        h79 h79Var = this.a;
        if (h79Var == null || this.c == null || h79Var.getChildCount() <= 0 || this.H6) {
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
            x79 x79Var = this.X;
            if (x79Var != null && (x79Var.getForeground() instanceof ColorDrawable)) {
                ((ColorDrawable) this.X.getForeground()).setColor(or2.p(l8c.u0(l8c.X5, this.D0), 100));
            }
            float f = this.i6;
            Drawable drawable = this.H;
            int[] iArr = this.n7;
            if (drawable != null) {
                int U0 = cn.U0(f, 1.0f, l8c.u0(l8c.ii, this.D0), l8c.u0(l8c.xj, this.D0));
                int i = iArr[6];
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                if (U0 != i) {
                    drawable.setColorFilter(new PorterDuffColorFilter(U0, mode));
                }
                iArr[6] = U0;
            }
            Drawable drawable2 = this.j7;
            if (drawable2 != null) {
                int u0 = l8c.u0(l8c.P6, this.D0);
                int i2 = iArr[3];
                PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
                if (u0 != i2) {
                    drawable2.setColorFilter(new PorterDuffColorFilter(u0, mode2));
                }
                iArr[3] = u0;
            }
            Drawable drawable3 = this.k7;
            if (drawable3 != null) {
                int u02 = l8c.u0(l8c.p8, this.D0);
                int i3 = iArr[4];
                PorterDuff.Mode mode3 = PorterDuff.Mode.MULTIPLY;
                if (u02 != i3) {
                    drawable3.setColorFilter(new PorterDuffColorFilter(u02, mode3));
                }
                iArr[4] = u02;
            }
            Drawable drawable4 = this.l7;
            if (drawable4 != null) {
                int u03 = l8c.u0(l8c.z8, this.D0);
                int i4 = iArr[5];
                PorterDuff.Mode mode4 = PorterDuff.Mode.SRC_IN;
                if (u03 != i4) {
                    drawable4.setColorFilter(new PorterDuffColorFilter(u03, mode4));
                }
                iArr[5] = u03;
            }
            pr2 pr2Var = this.m7;
            if (pr2Var != null) {
                pr2Var.y = l8c.u0(l8c.fk, this.D0);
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
            tk4.g(e, true);
        }
    }

    public final boolean H2() {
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

    public final void H3(boolean z) {
        int i = this.V4;
        if (i >= 0) {
            if (!z) {
                this.c.g1(i, -this.a.getPaddingTop());
                return;
            }
            fi6 fi6Var = new fi6(getParentActivity(), 2, 0.6f);
            fi6Var.a = this.V4;
            fi6Var.p = -this.a.getPaddingTop();
            this.c.v0(fi6Var);
        }
    }

    public final void H4() {
        TLRPC.UserFull userFull;
        if (this.b1 == null) {
            return;
        }
        cn.X3(this.b1, this.H2 == null && (((userFull = this.z2) != null && userFull.ttl_period > 0) || (this.y2 != null && hh2.y(13, this.I2) && this.y2.ttl_period > 0)), 0.8f, true, this.A5);
    }

    public final void I2() {
        Point point = new Point();
        getParentActivity().getWindowManager().getDefaultDisplay().getSize(point);
        this.r2 = point.x > point.y;
    }

    public final ValueAnimator I3(final boolean z) {
        if (z) {
            cn.Z2(getParentActivity(), this.classGuid);
            cn.k3(getParentActivity(), this.classGuid);
        }
        ValueAnimator valueAnimator = this.Z1;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.Z1.cancel();
        }
        vb9 vb9Var = this.z0;
        if (vb9Var != null) {
            vb9Var.setActive(!z);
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
        c5b c5bVar = this.W0;
        if (c5bVar != null) {
            c5bVar.setVisibility(i);
        }
        this.X0.setVisibility(i);
        this.X0.getSearchContainer().setVisibility(this.Y1 <= 0.5f ? 0 : 8);
        this.b.setEmptyView(this.S);
        this.b0.setClickable(false);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: d79
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                RectF rectF = ProfileActivity.o7;
                ProfileActivity.this.e3(ofFloat, f, z);
            }
        });
        ofFloat.addListener(new f89(this, z, b));
        if (!z) {
            this.g5 = true;
            G3();
            cn.Y2(getParentActivity(), this.classGuid);
            this.S.setPreventMoving(true);
        }
        ofFloat.setDuration(220L);
        ofFloat.setInterpolator(m93.f);
        this.Z1 = ofFloat;
        return ofFloat;
    }

    public final void I4(boolean z) {
        boolean z2;
        TLRPC.ChatFull chatFull;
        float Q1 = Q1();
        this.p6 = Q1 > 0.2f && !this.a2 && (this.u0 == null || this.S2 == -1);
        W1();
        yj9 yj9Var = this.s;
        if (yj9Var == null || yj9Var.getVisibility() == 8) {
            z2 = false;
        } else {
            this.s.setTranslationY((((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? cn.m : 0)) + this.T1) + this.X1) - cn.M(29.5f));
            z2 = Q1 > 0.2f && !this.a2 && !this.v1 && (this.u0 == null || this.S2 == -1);
            if (z2 && this.i1 != 0) {
                z2 = (!hh2.T(this.I2) || this.I2.megagroup || (chatFull = this.y2) == null || chatFull.linked_chat_id == 0 || (this.H3 == -1 && this.I3 == -1)) ? false : true;
            }
            if (!this.J1) {
                if (z2 != (this.s.getTag() == null)) {
                    yj9 yj9Var2 = this.s;
                    if (z2) {
                        yj9Var2.setTag(null);
                    } else {
                        yj9Var2.setTag(0);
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
                            this.w.playTogether(ObjectAnimator.ofFloat(this.s, (Property<yj9, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.s, (Property<yj9, Float>) View.SCALE_Y, 1.0f), ObjectAnimator.ofFloat(this.s, (Property<yj9, Float>) View.ALPHA, 1.0f));
                        } else {
                            animatorSet2.setInterpolator(new AccelerateInterpolator());
                            this.w.playTogether(ObjectAnimator.ofFloat(this.s, (Property<yj9, Float>) View.SCALE_X, 0.2f), ObjectAnimator.ofFloat(this.s, (Property<yj9, Float>) View.SCALE_Y, 0.2f), ObjectAnimator.ofFloat(this.s, (Property<yj9, Float>) View.ALPHA, 0.0f));
                        }
                        this.w.setDuration(150L);
                        this.w.addListener(new u79(this, b));
                        this.w.start();
                    } else {
                        this.s.setScaleX(z2 ? 1.0f : 0.2f);
                        this.s.setScaleY(z2 ? 1.0f : 0.2f);
                        this.s.setAlpha(z2 ? 1.0f : 0.0f);
                    }
                }
            }
        }
        t79 t79Var = this.y0;
        if (t79Var != null) {
            float measuredWidth = this.c0.getMeasuredWidth() - cn.M(40.0f);
            int i = this.actionBar.getOccupyStatusBar() ? cn.m : 0;
            t79Var.m0 = measuredWidth;
            t79Var.o0 = z2;
            t79Var.n0 = (org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + i;
            t79Var.invalidate();
        }
        vb9 vb9Var = this.z0;
        if (vb9Var != null) {
            vb9Var.setExpandCoords(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? cn.m : 0) + this.T1 + this.X1);
        }
    }

    @Override // aq3
    public final boolean J() {
        return false;
    }

    public final boolean J2() {
        return this.h1 != 0 && getMessagesController().D0().f(this.h1);
    }

    public final void J4() {
        dza dzaVar;
        yza yzaVar;
        vj6 vj6Var;
        int u0;
        this.C6.clear();
        t99 t99Var = this.g1;
        if (t99Var != null) {
            t99Var.a(this.B6, true);
        }
        s79 s79Var = this.r;
        if (s79Var != null) {
            this.r.setTextColor(or2.f(this.o2, N1(s79Var.getTag() instanceof Integer ? l8c.u0(((Integer) this.r.getTag()).intValue(), this.D0) : l8c.u0(l8c.v8, this.D0), Boolean.valueOf(this.N0[0])), -1275068417));
        }
        r99 r99Var = this.U6;
        if (r99Var != null) {
            r99Var.a(or2.f(this.o2, l8c.q1(0.5f, l8c.a(0.18f, -0.1f, this.f1)), 603979775));
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.L(or2.f(this.i6, this.B6 != null ? -1 : l8c.u0(l8c.p8, this.D0), l8c.u0(l8c.s8, this.D0)), false);
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            fq7 fq7Var = this.B6;
            aVar2.K(or2.f(this.i6, fq7Var != null ? 1090519039 : fq7Var != null ? 553648127 : l8c.u0(l8c.Z7, this.D0), l8c.u0(l8c.t8, this.D0)), false);
        }
        if (this.y != null) {
            fq7 fq7Var2 = this.B6;
            if (fq7Var2 != null) {
                int g = fq7Var2.g();
                boolean o = this.B6.o(l8c.I.o());
                fq7 fq7Var3 = this.B6;
                u0 = l8c.a(0.1f, l8c.I.o() ? -0.1f : -0.08f, or2.f(0.4f, g, o ? fq7Var3.k() : fq7Var3.i()));
            } else {
                u0 = l8c.u0(l8c.ii, this.D0);
            }
            this.y.setColorFilter(cn.U0(this.i6, 1.0f, u0, l8c.u0(l8c.xj, this.D0)), PorterDuff.Mode.MULTIPLY);
        }
        if (this.L != null) {
            this.L.setColorFilter(cn.U0(this.i6, 1.0f, this.B6 != null ? -1 : l8c.u0(l8c.ji, this.D0), l8c.u0(l8c.X5, this.D0)), PorterDuff.Mode.MULTIPLY);
        }
        kv1 kv1Var = this.f;
        if (kv1Var != null) {
            kv1Var.setTextColor(or2.f(this.o2, or2.f(this.i6, this.B6 != null ? -1 : l8c.u0(l8c.ei, this.D0), l8c.u0(l8c.xj, this.D0)), -1));
        }
        u90 u90Var = this.d1;
        if (u90Var != null && (vj6Var = (vj6) u90Var.e) != null) {
            vj6Var.invalidate();
        }
        Drawable drawable = this.x;
        if (drawable != null) {
            drawable.setColorFilter(this.B6 == null ? or2.f(this.W1, l8c.u0(l8c.ad, this.D0), -1) : -1, PorterDuff.Mode.MULTIPLY);
        }
        lc9 lc9Var = this.f0;
        if (lc9Var != null) {
            lc9Var.setColor(this.B6);
        }
        cn.e0(this.a, new i69(this, (byte) 3));
        f79 f79Var = this.R;
        if (f79Var != null && (yzaVar = f79Var.z0) != null) {
            yzaVar.updateColors();
        }
        f79 f79Var2 = this.R;
        if (f79Var2 != null && (dzaVar = f79Var2.O) != null) {
            dzaVar.p();
        }
        K4();
        j4();
        t79 t79Var = this.y0;
        if (t79Var != null) {
            t79Var.f(true, true);
        }
        vb9 vb9Var = this.z0;
        if (vb9Var != null) {
            vb9Var.c();
        }
    }

    public final boolean K2() {
        if (this.I2 != null) {
            return getMessagesController().p2(this.I2);
        }
        pq7 messagesController = getMessagesController();
        TLRPC.UserFull userFull = this.z2;
        messagesController.getClass();
        return pq7.T2(userFull);
    }

    public final void K3() {
        f69 f69Var = this.d0;
        if (f69Var != null) {
            if (this.v1) {
                f69Var.I = (byte) 6;
                return;
            }
            if (this.t1) {
                f69Var.I = (byte) 5;
                return;
            }
            if (this.v2) {
                f69Var.I = (byte) 2;
                return;
            }
            if (this.h1 != 0) {
                f69Var.I = (byte) 0;
                return;
            }
            if (this.i1 != 0) {
                TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(this.i1));
                if (!hh2.T(N0)) {
                    this.d0.I = (byte) 3;
                    return;
                }
                boolean n0 = hh2.n0(N0);
                f69 f69Var2 = this.d0;
                if (n0) {
                    f69Var2.I = (byte) 3;
                } else if (hh2.c0(N0)) {
                    f69Var2.I = (byte) 4;
                } else {
                    f69Var2.I = (byte) 1;
                }
            }
        }
    }

    public final void K4() {
        if (this.s != null) {
            try {
                int u0 = l8c.u0(l8c.gi, this.D0);
                int u02 = l8c.u0(l8c.hi, this.D0);
                int u03 = l8c.u0(l8c.fi, this.D0);
                if (this.B6 != null && l8c.d1(u0)) {
                    u0 = l8c.a(0.05f, -0.04f, this.B6.c(false));
                    fq7 fq7Var = this.B6;
                    if (fq7Var != null) {
                        int d = fq7Var.d(l8c.I.o());
                        u02 = l8c.z(l8c.I.o(), l8c.u0(l8c.p6, this.D0), d, u02, d);
                    }
                    u03 = -1;
                }
                yj9 yj9Var = this.K6;
                yj9 yj9Var2 = this.s;
                int[] iArr = this.L6;
                if (yj9Var == yj9Var2 && iArr[0] == u0 && iArr[1] == u02 && iArr[2] == u03) {
                    return;
                }
                this.K6 = yj9Var2;
                iArr[0] = u0;
                iArr[1] = u02;
                iArr[2] = u03;
                Drawable mutate = this.fragmentView.getContext().getResources().getDrawable(R.drawable.floating_shadow_profile).mutate();
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                mutate.setColorFilter(new PorterDuffColorFilter(-16777216, mode));
                sr2 sr2Var = new sr2(mutate, l8c.g0(cn.M(56.0f), u0, u02), 0, 0);
                int M = cn.M(56.0f);
                int M2 = cn.M(56.0f);
                sr2Var.e = M;
                sr2Var.f = M2;
                this.s.setBackground(sr2Var);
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
        r99 r99Var;
        int i;
        int f2;
        vb9 vb9Var;
        t99 t99Var;
        if (this.actionBar != null) {
            this.glassEngine.g();
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? cn.m : 0);
            this.p2 = f;
            float W1 = cn.W1(f, this.q2);
            this.o2 = W1;
            V1();
            this.b0.setScaleX(this.f2);
            this.b0.setScaleY(this.f2);
            this.b0.setTranslationY(cn.V1((float) Math.ceil(this.e2), 0.0f, W1));
            this.i0.setRoundRadiusForExpand((int) cn.V1(C2(), 0.0f, W1));
            q79 q79Var = this.i0;
            float f3 = this.f2;
            boolean z2 = this.t2;
            q79Var.L = W1;
            q79Var.M = f3;
            q79Var.K = z2;
            t79 t79Var = this.y0;
            if (t79Var != null) {
                t79Var.setExpandProgress(W1);
            }
            vb9 vb9Var2 = this.z0;
            if (vb9Var2 != null) {
                vb9Var2.setExpandProgress(W1);
            }
            yeb yebVar = this.W;
            if (yebVar != null) {
                yebVar.setParentExpanded(W1);
            }
            f69 f69Var = this.d0;
            if (f69Var != null) {
                f69Var.setParentExpanded(W1);
            }
            N3(W1);
            lc9 lc9Var = this.f0;
            if (lc9Var != null) {
                lc9Var.setParentExpanded(W1);
            }
            c5b c5bVar = this.X0;
            if (c5bVar != null) {
                float f4 = 1.0f - W1;
                c5bVar.setAlpha(f4);
                this.X0.setScaleY(f4);
                this.X0.setVisibility(0);
                c5b c5bVar2 = this.X0;
                c5bVar2.setClickable(c5bVar2.getAlpha() > 0.5f);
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
            cca ccaVar = this.O;
            if (ccaVar != null) {
                ccaVar.b(or2.f(W1, l8c.u0(l8c.b8, this.D0), -1275068417));
            }
            Drawable drawable = this.x;
            if (drawable != null) {
                drawable.setColorFilter(this.B6 != null ? -1 : or2.f(W1, l8c.u0(l8c.ad, this.D0), -1), PorterDuff.Mode.MULTIPLY);
            }
            g93 g93Var = this.M;
            if (g93Var != null) {
                g93Var.a(W1);
            }
            g93 g93Var2 = this.N;
            if (g93Var2 != null) {
                g93Var2.a(W1);
            }
            k4(W1);
            float f5 = this.h2;
            float f6 = this.j2;
            float O = cn.O(8.0f);
            float O2 = cn.O(this.t2 ? 8.0f : -24.0f);
            float O3 = cn.O(18.0f) - ((FrameLayout.LayoutParams) this.f.getLayoutParams()).leftMargin;
            float f7 = currentActionBarHeight;
            float k2 = (((this.T1 + f7) - k2()) - cn.O(30.0f)) - this.f.getBottom();
            float x = ds1.x(O3, f5, 2.0f, O + f5);
            float f8 = this.i2;
            float f9 = 1.0f - W1;
            float f10 = f9 * f9;
            float f11 = f9 * 2.0f * W1;
            float f12 = (x * f11) + (f5 * f10);
            float f13 = W1 * W1;
            float f14 = (O3 * f13) + f12;
            float x2 = (k2 * f13) + (ds1.x(k2, f8, 2.0f, O2 + f8) * f11) + (f8 * f10);
            float O4 = cn.O(16.0f) - ((FrameLayout.LayoutParams) this.r.getLayoutParams()).leftMargin;
            float k22 = (((this.T1 + f7) - k2()) - cn.O(10.0f)) - this.r.getBottom();
            float x3 = ds1.x(O4, f6, 2.0f, O + f6);
            float f15 = this.k2;
            float f16 = (O4 * f13) + (x3 * f11) + (f6 * f10);
            float x4 = (f13 * k22) + (f11 * ds1.x(k22, f15, 2.0f, O2 + f15)) + (f10 * f15);
            float floor = ((float) Math.floor(this.actionBar.getTranslationY() + (((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + (this.actionBar.getOccupyStatusBar() ? cn.m : 0)) - (cn.p * 21.0f)))) + cn.M(1.3f);
            float O5 = cn.O(22.7f) + floor;
            this.f.setTranslationX(f14);
            this.f.setTranslationY(Math.max(floor, x2));
            this.r.setTranslationX(u2(f16, Math.min(1.0f, Q1) * this.R6));
            this.r.setTranslationY(v2(Math.max(O5, x4)));
            e4();
            x4();
            Object tag = this.r.getTag();
            if (tag instanceof Integer) {
                Integer num = (Integer) tag;
                u0 = l8c.u0(num.intValue(), this.D0);
                if (num.intValue() == l8c.ki) {
                    z = true;
                    this.r.setTextColor(or2.f(W1, N1(u0, Boolean.valueOf(z)), -1275068417));
                    if (this.T1 > s2()) {
                        this.f.setPivotY(cn.Y1(W1, 0, r4.getMeasuredHeight()));
                        float f17 = (0.12f * Q1) + 1.0f;
                        this.f.setScaleX(cn.V1(f17, 1.38f, W1));
                        this.f.setScaleY(cn.V1(f17, 1.38f, W1));
                    }
                    l3(0, Math.min(1.0f, Q1), true);
                    r99Var = this.U6;
                    if (r99Var != null) {
                        r99Var.a(or2.f(this.o2, l8c.q1(0.5f, l8c.a(0.18f, -0.1f, this.f1)), 603979775));
                    }
                    kv1 kv1Var = this.f;
                    if (this.B6 == null) {
                        f2 = -1;
                        i = -1;
                    } else {
                        i = -1;
                        f2 = or2.f(this.o2, l8c.u0(l8c.ei, this.D0), -1);
                    }
                    kv1Var.setTextColor(f2);
                    this.actionBar.L(this.B6 == null ? i : or2.f(W1, l8c.u0(l8c.p8, this.D0), i), false);
                    this.actionBar.setMenuOffsetSuppressed(true);
                    this.i0.setForegroundAlpha(W1);
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b0.getLayoutParams();
                    layoutParams.width = (int) cn.V1(cn.O(100.0f), this.a.getMeasuredWidth() / this.f2, W1);
                    layoutParams.height = (int) cn.V1(cn.O(100.0f), (this.T1 + f7) / this.f2, W1);
                    j2();
                    this.b0.requestLayout();
                    vb9Var = this.z0;
                    if (vb9Var != null) {
                        vb9Var.setExpandProgress(W1);
                    }
                    h4();
                    t99Var = this.g1;
                    if (t99Var == null && t99Var.O) {
                        t99Var.invalidate();
                        return;
                    }
                }
            } else {
                u0 = l8c.u0(l8c.v8, this.D0);
            }
            z = false;
            this.r.setTextColor(or2.f(W1, N1(u0, Boolean.valueOf(z)), -1275068417));
            if (this.T1 > s2()) {
            }
            l3(0, Math.min(1.0f, Q1), true);
            r99Var = this.U6;
            if (r99Var != null) {
            }
            kv1 kv1Var2 = this.f;
            if (this.B6 == null) {
            }
            kv1Var2.setTextColor(f2);
            this.actionBar.L(this.B6 == null ? i : or2.f(W1, l8c.u0(l8c.p8, this.D0), i), false);
            this.actionBar.setMenuOffsetSuppressed(true);
            this.i0.setForegroundAlpha(W1);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.b0.getLayoutParams();
            layoutParams2.width = (int) cn.V1(cn.O(100.0f), this.a.getMeasuredWidth() / this.f2, W1);
            layoutParams2.height = (int) cn.V1(cn.O(100.0f), (this.T1 + f7) / this.f2, W1);
            j2();
            this.b0.requestLayout();
            vb9Var = this.z0;
            if (vb9Var != null) {
            }
            h4();
            t99Var = this.g1;
            if (t99Var == null) {
            }
        }
    }

    @Override // l06
    public final void M(float f) {
        io5 io5Var = this.k0;
        if (io5Var == null) {
            return;
        }
        io5Var.setProgress(f);
        this.r0.O(this.O2, f);
    }

    public final void M1() {
        org.telegram.ui.ActionBar.a aVar;
        if (this.R == null || (aVar = this.actionBar) == null) {
            return;
        }
        int i = aVar.getOccupyStatusBar() ? cn.m : 0;
        int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i;
        int[] iArr = a2b.i2;
        int y = yz6.y(6.666f, zi0.h(currentActionBarHeight - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()), currentActionBarHeight);
        int g = zi0.g(i) + currentActionBarHeight + y;
        this.m6 = g;
        this.R.o1(y, g, zi0.g(this.e7), this.e7 + this.c7);
        if (!this.P5) {
            currentActionBarHeight += cn.M(44.0f);
        }
        this.n6 = currentActionBarHeight;
        r4();
        U1();
    }

    public final boolean M2(ec2 ec2Var) {
        q22 q22Var = this.v5;
        if (((q22Var instanceof yx1) && !((yx1) q22Var).B4) || !(ec2Var.getSubtitleTextView() instanceof p5b)) {
            return false;
        }
        return !TextUtils.equals(((p5b) ec2Var.getSubtitleTextView()).getText() != null ? r3.toString() : null, this.r.getText() != null ? this.r.getText().toString() : null);
    }

    @Override // q0b
    public final void N() {
        H3(false);
    }

    public final int N1(int i, Boolean bool) {
        if (this.B6 == null) {
            return i;
        }
        int u0 = l8c.u0(l8c.m8, this.D0);
        int f = or2.f(0.5f, this.B6.m(l8c.I.o()), this.B6.n(l8c.I.o()));
        if (l8c.d1(u0)) {
            return l8c.z(l8c.I.o(), u0, f, i, (bool == null || bool.booleanValue()) ? f : l8c.q1(0.7f, f));
        }
        return (bool == null || bool.booleanValue()) ? f : l8c.a(-0.2f, 0.2f, l8c.q1(0.7f, f));
    }

    public final boolean N2() {
        return (this.u0 == null || this.v1) ? false : true;
    }

    public final void N3(float f) {
        this.b6 = f;
        ba9 ba9Var = this.a6;
        if (ba9Var != null) {
            ba9Var.c(f);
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
        v79 v79Var = this.k6;
        v79Var.getClass();
        v79Var.a(aVar, valueOf);
        if (this.i6 > 0.0f || this.o2 <= 0.0f) {
            return;
        }
        kv1 kv1Var = this.f;
        int i = -1;
        if (this.B6 != null) {
            f = -1;
        } else {
            f = or2.f(this.o2, l8c.u0(l8c.ei, this.D0), -1);
        }
        kv1Var.setTextColor(f);
        org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
        if (this.B6 == null) {
            i = or2.f(this.o2, l8c.u0(l8c.p8, this.D0), -1);
        }
        aVar2.L(i, false);
    }

    public final void O3(TLRPC.ChatFull chatFull) {
        TLRPC.ChatFull chatFull2;
        TLRPC.ChatFull chatFull3;
        this.y2 = chatFull;
        if (chatFull != null) {
            long j = chatFull.migrated_from_chat_id;
            if (j != 0 && this.p1 == 0) {
                this.p1 = -j;
                getMediaDataController().h0(this.p1, this.classGuid, this.j1);
            }
        }
        f79 f79Var = this.R;
        if (f79Var != null) {
            f79Var.setChatInfo(this.y2);
        }
        r79 r79Var = this.r0;
        if (r79Var != null && !this.t1) {
            r79Var.setChatInfo(this.y2);
        }
        t79 t79Var = this.y0;
        if (t79Var != null && (chatFull3 = this.y2) != null) {
            t79Var.setStories(chatFull3.stories);
        }
        vb9 vb9Var = this.z0;
        if (vb9Var != null) {
            vb9Var.c();
        }
        q79 q79Var = this.i0;
        if (q79Var != null) {
            q79Var.setHasStories(j3());
        }
        h2();
        if (this.i1 != 0) {
            boolean z = g41.a;
            boolean z2 = (getMessagesController().S3() || (chatFull2 = this.y2) == null || !chatFull2.stargifts_available) ? false : true;
            this.W0.Q(38, z2);
            f69 f69Var = this.d0;
            if (f69Var != null) {
                f69Var.o(3, z2);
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
                float translationY = this.actionBar.getTranslationY() + (((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + (this.actionBar.getOccupyStatusBar() ? cn.m : 0)) - cn.M(21.0f));
                this.f2 = cn.V1(0.42f, this.r6[0], l);
                this.d2 = cn.V1(this.y6, this.r6[1], l);
                this.e2 = cn.V1(translationY, this.r6[2], l);
                this.g2 = cn.V1(this.r6[11], 0.0f, l);
                this.b0.setScaleX(this.f2);
                this.b0.setScaleY(this.f2);
                this.b0.setTranslationX(this.d2);
                this.b0.setTranslationY(this.e2);
                yeb yebVar = this.W;
                if (yebVar != null) {
                    yebVar.setAlpha(l);
                }
                this.i0.setAlpha(1.0f);
                this.b0.setAlpha(1.0f);
                t79 t79Var = this.y0;
                if (t79Var != null) {
                    t79Var.invalidate();
                }
                vb9 vb9Var = this.z0;
                if (vb9Var != null) {
                    vb9Var.r = cn.V1(0.0f, this.r6[4], f);
                    this.z0.s = cn.V1(0.0f, this.r6[5], l);
                    vb9 vb9Var2 = this.z0;
                    vb9Var2.w = true;
                    vb9Var2.invalidate();
                }
                r99 r99Var = this.U6;
                if (r99Var != null) {
                    r99Var.setAlpha((int) cn.V1(0.0f, this.r6[6], l));
                }
                float M = (((this.f2 * 100.0f) / 42.0f) * cn.M(42.0f)) - cn.M(42.0f);
                this.l0.setTranslationX(this.b0.getX() + cn.M(16.0f) + M);
                this.l0.setTranslationY(this.b0.getY() + cn.M(-10.0f) + M);
                this.m0.setTranslationX(this.b0.getX() + cn.M(28.0f) + M);
                this.m0.setTranslationY(this.b0.getY() + cn.M(26.5f) + M);
                this.n0.setTranslationX(this.b0.getX() + cn.M(28.0f) + M);
                this.n0.setTranslationY(this.b0.getY() + cn.M(24.0f) + M);
                this.o0.setTranslationX(this.b0.getX() + cn.M(28.0f) + M);
                this.o0.setTranslationY(this.b0.getY() + cn.M(24.0f) + M);
                float V1 = cn.V1(y2(0), this.r6[7], l);
                float floor = ((float) Math.floor(this.actionBar.getTranslationY() + (((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + (this.actionBar.getOccupyStatusBar() ? cn.m : 0)) - (cn.p * 21.0f)))) + cn.M(1.3f);
                float O = cn.O(22.7f) + floor;
                this.i2 = cn.V1(floor, this.r6[8], l);
                this.k2 = cn.V1(O, this.r6[9], l);
                float M2 = (this.y6 - cn.M(109.0f)) + cn.M(48.0f);
                float V12 = cn.V1(z2(M2, 0, this.f), this.r6[12], l);
                float V13 = cn.V1(z2(M2 + this.D5, 1, this.r) - this.D5, this.r6[13], l);
                this.f.setTranslationX(V12);
                this.f.setTranslationY(this.i2);
                this.r.setTranslationX(this.D5 + V13);
                this.r.setTranslationY(this.k2);
                this.h2 = V12;
                this.j2 = V13;
                this.f.setScaleX(V1);
                this.f.setScaleY(V1);
                float V14 = cn.V1(y2(1), 1.0f, l);
                this.r.setScaleX(V14);
                this.r.setScaleY(V14);
                this.r.setTranslationY(((1.0f - l) * x2()) + this.k2);
                h4();
                n4(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? cn.m : 0));
                l3((int) this.r6[10], l, true);
                f69 f69Var = this.d0;
                if (f69Var != null) {
                    f69Var.setAlpha(cn.V1(0.0f, this.r6[3], f));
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
                kq7 kq7Var = new kq7(this.currentAccount, a());
                this.e0 = kq7Var;
                TLRPC.UserFull userFull = this.z2;
                if (userFull != null && (document = userFull.saved_music) != null) {
                    ArrayList arrayList = kq7Var.c;
                    arrayList.clear();
                    kq7Var.b();
                    arrayList.add(0, kq7Var.d(document));
                }
            }
        }
        if (this.e0.c.isEmpty()) {
            return;
        }
        if (MediaController.x().U0 == this.e0 && MediaController.x().H((fi7) this.e0.c.get(0))) {
            z = true;
        } else {
            MediaController.x().j();
            z = false;
        }
        MediaController.x().U0 = this.e0;
        MediaController.x().V0.clear();
        MediaController.x().V0.addAll(this.e0.c);
        if (!z) {
            MediaController.x().Q((fi7) this.e0.c.get(0));
        }
        showDialog(new a50(getParentActivity(), this.D0));
    }

    public final void P3(TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible) {
        TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2;
        if (this.c0 == null || (tL_emojiStatusCollectible2 = this.Z6) == tL_emojiStatusCollectible) {
            return;
        }
        if (tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible == null || tL_emojiStatusCollectible2.collectible_id != tL_emojiStatusCollectible.collectible_id) {
            this.Z6 = tL_emojiStatusCollectible;
            ws5 ws5Var = this.W6;
            byte b = 1;
            if (ws5Var != null) {
                ws5Var.f(true);
            }
            if (tL_emojiStatusCollectible == null || TextUtils.isEmpty(tL_emojiStatusCollectible.slug)) {
                return;
            }
            this.Y6 = null;
            this.W6 = new ws5(getParentActivity(), 3);
            this.X6 = l8c.s(tL_emojiStatusCollectible.center_color | (-16777216), l8c.q1(0.5f, tL_emojiStatusCollectible.pattern_color | (-16777216)));
            this.W6.setPadding(cn.M(4.0f), 0, cn.M(4.0f), cn.M(2.0f));
            this.W6.k(l8c.q1(0.5f, tL_emojiStatusCollectible.text_color | (-16777216)));
            this.c0.addView(this.W6, mgf.c(24.0f, -1));
            this.W6.x(9.33f);
            ws5 ws5Var2 = this.W6;
            Typeface o = cn.o();
            ws5Var2.L.x(o);
            ws5Var2.N.setTypeface(o);
            this.W6.v(tL_emojiStatusCollectible.title);
            ws5 ws5Var3 = this.W6;
            ws5Var3.d = -1L;
            ws5Var3.o(5.66f, 2.66f, 5.66f, 2.66f);
            ws5 ws5Var4 = this.W6;
            ws5Var4.getClass();
            ws5Var4.H = cn.O(4.0f);
            ws5Var4.I = cn.O(2.66f);
            this.W6.t();
            this.W6.s(16.0f);
            this.W6.y();
            this.W6.setOnClickListener(new u69(this, tL_emojiStatusCollectible.slug, b));
            if (this.T1 < cn.M(82.0f)) {
                this.Y6 = Boolean.FALSE;
                this.W6.setAlpha(0.0f);
            }
            h4();
            ws5 ws5Var5 = this.W6;
            Objects.requireNonNull(ws5Var5);
            cn.h3(new pi(ws5Var5, (byte) 7), 6000L);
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
                            if (!hh2.c0(getMessagesController().N0(Long.valueOf(this.i1)))) {
                                if (!i2()) {
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", this.i1);
                                    if (getMessagesController().C(bundle, this, null, null)) {
                                        presentFragment(new yx1(bundle), false);
                                        break;
                                    }
                                }
                            } else {
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", this.i1);
                                if (getMessagesController().C(bundle2, this, null, null)) {
                                    presentFragment(new yx1(bundle2), false);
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
                gt9.B0(a(), this);
                break;
            case 9:
                h3(false);
                break;
            case 12:
                getMessagesController().d4.edit().putBoolean("story_keep", true).apply();
                ef efVar = new ef(3, this.D0, getParentActivity());
                efVar.r(200L);
                pq7.v1(this.currentAccount).R1().j(a(), new je5((Object) this, (Object) efVar, (byte) 27), true, this.D0);
                break;
            case 13:
                n3(true);
                break;
            case 14:
                u3();
                break;
            case 15:
                TLRPC.User f3 = getUserConfig().f();
                if (f3 != null) {
                    g76 K = g76.K(this, this.d0);
                    K.w = false;
                    K.i = (byte) 3;
                    K.b(R.drawable.msg_qrcode, xo6.M0(2131746061, null), new fj6(this, (byte) 28), false);
                    K.b(R.drawable.msg_copy, xo6.M0(2131746239, null), new c79(f3, b2), false);
                    K.b(R.drawable.msg_edit, xo6.M0(2131746181, null), new bgb(this, b), false);
                    K.o0 = true;
                    K.d0(f - cn.M(8.0f), this.d0.getMeasuredHeight() - cn.M(16.0f));
                    K.c0();
                    break;
                }
                break;
            case 16:
                presentFragment(new UserInfoActivity());
                break;
            case 17:
                presentFragment(new rua(null));
                break;
        }
    }

    public final void Q3(boolean z) {
        Drawable s = this.i0.getImageReceiver().s();
        String str = null;
        if (s instanceof dzc) {
            this.i0.w(null, null, s);
            return;
        }
        if (s instanceof ho) {
            ho hoVar = (ho) s;
            this.i0.w(null, null, hoVar);
            if (z) {
                hoVar.f(this.i0);
                return;
            }
            return;
        }
        xz5 D = this.r0.D(0);
        if (D != null && D.p == 2) {
            str = "avatar";
        }
        this.i0.w(D, str, s);
    }

    public final void R1() {
        this.e2 = this.actionBar.getTranslationY() + ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? cn.m : 0)) - cn.M(21.0f));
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

    public final /* synthetic */ void R2(Context context, long j, TL_payments.connectedBotStarRef connectedbotstarref) {
        int i = this.currentAccount;
        if (connectedbotstarref == null) {
            rj1.R0(context, i, this.z2.starref_program, getUserConfig().e(), this.D0, false);
        } else {
            rj1.S0(context, i, connectedbotstarref, j, this.D0);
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
            pq7.v1(i).U(this.o5, j3);
        } else {
            pq7.v1(i).f0(this.o5, this.n5, j3);
        }
        this.n5 = 0;
        w4(false, false);
        d51 d51Var = new d51(getParentActivity(), this.D0);
        d51Var.h(R.raw.chats_infotip, new String[0]);
        d51Var.b.setText(xo6.M0(2131745965, null));
        d61.b0(this).b(d51Var, 1500).j();
    }

    public final void T1() {
        vp9 vp9Var;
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
                h79 h79Var = this.a;
                View I = h79Var.I(view);
                vp9Var = (eo9) (I != null ? h79Var.W(I) : null);
            }
            int top = view == null ? 0 : view.getTop();
            int i2 = (top < 0 || (vp9Var != null ? vp9Var.b() : -1) != 0) ? 0 : top;
            float a = view == null ? 1.0f : qhf.a((-top) / cn.M(12.0f), 0.0f, 1.0f);
            if (this.d6 != a) {
                this.d6 = a;
                s4();
            }
            byte b = 1;
            boolean z = this.u0 == null && this.actionBar.r0;
            int i3 = this.V4;
            if (i3 != -1 && !z) {
                eo9 eo9Var = (eo9) this.a.N(i3);
                z = eo9Var != null && eo9Var.a.getTop() <= 0;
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
                    ofFloat.addUpdateListener(new l69(this, (byte) 2));
                    arrayList.add(ofFloat);
                }
                W1();
                AnimatorSet animatorSet3 = new AnimatorSet();
                this.g6 = animatorSet3;
                animatorSet3.playTogether(arrayList);
                this.g6.setInterpolator(m93.f);
                this.g6.addListener(new u79(this, b));
                this.g6.setDuration(150L);
                this.g6.start();
                j38.e().k(j38.A4, Boolean.TRUE);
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

    public final void T2(jl2[] jl2VarArr) {
        TLRPC.TL_messages_reportReaction tL_messages_reportReaction = new TLRPC.TL_messages_reportReaction();
        tL_messages_reportReaction.user_id = getMessagesController().r1(this.h1);
        tL_messages_reportReaction.peer = getMessagesController().m1(this.o5);
        tL_messages_reportReaction.id = this.n5;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_reportReaction, new lj2((byte) 4));
        jl2 jl2Var = jl2VarArr[0];
        if (jl2Var != null && jl2Var.b()) {
            getMessagesController().d0(-this.o5, getMessagesController().a2(Long.valueOf(this.h1)));
        }
        this.n5 = 0;
        w4(false, false);
        d61.b0(this).E(this.D0).j();
    }

    public final void T3(w89 w89Var) {
        if (this.x5 == w89Var) {
            return;
        }
        this.x5 = w89Var;
        cn.e0(this.a, new i69(this, (byte) 1));
    }

    @Override // l06
    public final void U(boolean z, boolean z2) {
        io5 io5Var = this.k0;
        if (io5Var == null) {
            return;
        }
        io5Var.setProgress(0.0f);
    }

    public final void U1() {
        f79 f79Var = this.R;
        if (f79Var != null) {
            f79Var.setPagesVisibleOverscanTop((this.j6 || this.i6 > 0.0f) ? ConnectionsManager.DEFAULT_DATACENTER_ID : 0);
        }
    }

    public final void U2(Context context, long j, View view, int i, float f, float f2) {
        TLRPC.User a2;
        e99 e99Var;
        if (getParentActivity() != null) {
            this.a.I0();
            byte b = 2;
            byte b2 = 0;
            if (i >= this.q4 && i < this.r4) {
                qc D0 = getMessagesController().D0();
                int i2 = i - this.q4;
                TL_agent.settings settingsVar = D0.d;
                if (settingsVar == null || i2 >= settingsVar.keys.size()) {
                    return;
                }
                String str = D0.d.keys.get(i2).provider;
                if (TextUtils.equals(str, D0.d.active_provider)) {
                    return;
                }
                TL_agent.settings settingsVar2 = D0.d;
                if (settingsVar2 != null) {
                    settingsVar2.active_provider = str;
                    D0.i();
                }
                TLMethod_agent_setActiveProvider tLMethod_agent_setActiveProvider = new TLMethod_agent_setActiveProvider();
                tLMethod_agent_setActiveProvider.provider = str;
                ConnectionsManager.getInstance(D0.a).sendRequestTyped(tLMethod_agent_setActiveProvider, new oc(b2), new pc(D0, b));
                return;
            }
            if (i == this.s4) {
                w3();
                return;
            }
            if (i == this.W3) {
                TLRPC.User a22 = getMessagesController().a2(Long.valueOf(this.h1));
                TLRPC.UserFull userFull = this.z2;
                if (userFull != null && userFull.starref_program != null) {
                    long e = getUserConfig().e();
                    gw0.g(this.currentAccount).f(getParentActivity(), e, this.h1, new vpc((Object) this, (Object) context, e, (byte) 7));
                    return;
                } else {
                    if (a22 == null || !a22.bot_can_edit) {
                        return;
                    }
                    presentFragment(new fc(this.h1));
                    return;
                }
            }
            if (i == this.U3) {
                boolean z = !getMessagesController().s2(j, this.j1, null);
                getNotificationsController().G(j, this.j1, z);
                d61.A(this, z, null).j();
                m4();
                int i3 = this.U3;
                if (i3 < 0 || (e99Var = this.d) == null) {
                    return;
                }
                e99Var.g(i3);
                return;
            }
            if (i == this.d4) {
                TLRPC.User a23 = getMessagesController().a2(Long.valueOf(this.h1));
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", a23.id);
                bundle.putBoolean("addContact", true);
                bundle.putString("phone", this.r5);
                bundle.putString("first_name_card", this.s5);
                bundle.putString("last_name_card", this.t5);
                bz2 bz2Var = new bz2(bundle, this.D0);
                bz2Var.S = new a79(this, a23);
                presentFragment(bz2Var);
                return;
            }
            if (i == this.a4) {
                TextView textView = (TextView) el.f0(getParentActivity(), xo6.M0(2131751431, null), xo6.M0(2131751515, null), xo6.M0(2131751514, null), xo6.M0(2131751521, null), new i69(this, b), this.D0, false).d(-1);
                if (textView != null) {
                    n9c.X(textView, l8c.k7, null);
                    return;
                }
                return;
            }
            byte b3 = 16;
            if (i == this.b4) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.D0, getParentActivity());
                String M0 = xo6.M0(2131745770, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                efVar.X = xo6.M0(2131745791, null);
                TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(-this.o5));
                jl2[] jl2VarArr = new jl2[1];
                if (N0 != null && hh2.w(2, N0)) {
                    LinearLayout linearLayout = new LinearLayout(getParentActivity());
                    linearLayout.setOrientation(1);
                    jl2 jl2Var = new jl2(1, this.D0, getParentActivity());
                    jl2VarArr[0] = jl2Var;
                    jl2Var.setBackgroundDrawable(l8c.L0(false));
                    jl2VarArr[0].e(xo6.M0(2131753681, null), "", true, false, false);
                    jl2VarArr[0].setPadding(xo6.a0 ? cn.M(16.0f) : cn.M(8.0f), 0, xo6.a0 ? cn.M(8.0f) : cn.M(16.0f), 0);
                    linearLayout.addView(jl2VarArr[0], mgf.o(-1, -2));
                    jl2VarArr[0].setOnClickListener(new fg(jl2VarArr, (byte) 4));
                    alertDialog$Builder.n(linearLayout);
                }
                alertDialog$Builder.j(xo6.M0(2131745789, null), new ol8(this, jl2VarArr, b3));
                alertDialog$Builder.g(xo6.M0(2131752532, null), new qf8((byte) 15));
                TextView textView2 = (TextView) alertDialog$Builder.o().d(-1);
                if (textView2 != null) {
                    n9c.X(textView2, l8c.k7, null);
                    return;
                }
                return;
            }
            if (i == this.C4) {
                Bundle bundle2 = new Bundle();
                bundle2.putInt("chat_id", (int) (this.l1 & 4294967295L));
                presentFragment(new ly5(bundle2));
                return;
            }
            if (i == this.B4) {
                showDialog(el.S(getParentActivity(), this.H2, this.D0).a);
                return;
            }
            if (i == this.R3) {
                r3(view, f, f2, false);
                return;
            }
            if (i == this.W4) {
                getMessagesController().y5(null, this.h1);
                if (d61.a(this)) {
                    d61.d(this, false).j();
                    return;
                }
                return;
            }
            if (i == this.e4) {
                jt0.a(this, this.currentAccount, getMessagesController().a2(Long.valueOf(this.h1)));
                return;
            }
            if (i == this.g4) {
                try {
                    this.actionBar.getActionBarMenuOnItemClick().b(9);
                    return;
                } catch (Exception e2) {
                    tk4.g(e2, true);
                    return;
                }
            }
            if (i == this.Y3) {
                u3();
                return;
            }
            if (i == this.Z3) {
                gt9.B0(a(), this);
                return;
            }
            if (i >= this.F4 && i < this.G4) {
                boolean isEmpty = this.G2.isEmpty();
                TLRPC.ChatFull chatFull = this.y2;
                h(!isEmpty ? chatFull.participants.participants.get(((Integer) this.G2.get(i - this.F4)).intValue()) : chatFull.participants.participants.get(i - this.F4), false, false, view);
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
                    showDialog(new qt2(this, this.I2.linked_community_id, null, null));
                    return;
                } else {
                    if (this.h1 == 0 || (a2 = getMessagesController().a2(Long.valueOf(this.h1))) == null) {
                        return;
                    }
                    showDialog(new qt2(this, a2.linked_community_id, null, null));
                    return;
                }
            }
            if (i == this.M3) {
                if (this.y2.location instanceof TLRPC.TL_channelLocation) {
                    eq6 eq6Var = new eq6(5);
                    long j2 = this.i1;
                    TLRPC.TL_channelLocation tL_channelLocation = (TLRPC.TL_channelLocation) this.y2.location;
                    eq6Var.p0 = -j2;
                    eq6Var.K0 = tL_channelLocation;
                    presentFragment(eq6Var);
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
                qk2 qk2Var = new qk2(bundle3);
                qk2Var.J0(this.y2);
                presentFragment(qk2Var);
                return;
            }
            if (i == this.J4) {
                presentFragment(new mx0(this.i1));
                return;
            }
            if (i == this.K4) {
                Bundle bundle4 = new Bundle();
                bundle4.putLong("chat_id", this.i1);
                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                qk2 qk2Var2 = new qk2(bundle4);
                qk2Var2.J0(this.y2);
                presentFragment(qk2Var2);
                return;
            }
            if (i == this.L4) {
                this.V0.performClick();
                return;
            }
            if (i == this.M4) {
                presentFragment(new wv0(0, this.h1));
                return;
            }
            if (i == this.N4) {
                presentFragment(new wv0(1, this.h1));
                return;
            }
            if (i == this.O4) {
                Bundle bundle5 = new Bundle();
                bundle5.putLong("chat_id", this.i1);
                bundle5.putBoolean("start_from_monetization", true);
                presentFragment(new llb(bundle5));
                return;
            }
            if (i == this.R4) {
                Bundle bundle6 = new Bundle();
                bundle6.putLong("chat_id", this.i1);
                bundle6.putInt(TeXSymbolParser.TYPE_ATTR, 0);
                qk2 qk2Var3 = new qk2(bundle6);
                qk2Var3.J0(this.y2);
                presentFragment(qk2Var3);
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
                presentFragment(new wl6());
                return;
            }
            if (i == this.r3) {
                presentFragment(new SessionsActivity(0));
                return;
            }
            if (i == this.u3) {
                showDialog(el.R(this, this.D0));
                return;
            }
            if (i == this.v3) {
                m31.u(getParentActivity(), xo6.M0(2131743686, null));
                return;
            }
            if (i == this.w3) {
                m31.u(getParentActivity(), xo6.M0(2131746344, null));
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
                tk4.a();
                return;
            }
            if (i == this.C3) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, this.D0, getParentActivity());
                    String M02 = xo6.M0(2131754073, null);
                    ef efVar2 = alertDialog$Builder2.a;
                    efVar2.X = M02;
                    efVar2.V = xo6.M0(R.string.AppName, null);
                    alertDialog$Builder2.j(xo6.M0(2131747393, null), new g69(this, b));
                    alertDialog$Builder2.g(xo6.M0(2131752532, null), null);
                    showDialog(efVar2);
                    return;
                }
                return;
            }
            if (i == this.k3) {
                presentFragment(new LanguageSelectActivity());
                return;
            }
            if (i == this.Z2) {
                presentFragment(new ai1(null));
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
                presentFragment(new djb());
                return;
            }
            if (i == this.k4) {
                presentFragment(new d2c());
                return;
            }
            if (i == this.l4) {
                presentFragment(new PremiumPreviewFragment(1, "settings"));
                return;
            }
            if (i == this.m4) {
                g85.c1(false, km0.a(this.currentAccount).b());
                return;
            }
            if (i == this.botPermissionLocation) {
                st0 st0Var = this.w2;
                if (st0Var != null) {
                    st0Var.k(!st0Var.f(), new l49(this, view, (byte) 8));
                    return;
                }
                return;
            }
            if (i == this.botPermissionBiometry) {
                tr0 tr0Var = this.x2;
                if (tr0Var != null) {
                    boolean z2 = !tr0Var.e;
                    tr0Var.f = true;
                    tr0Var.e = z2;
                    tr0Var.i();
                    ((c5c) view).setChecked(this.x2.e);
                    return;
                }
                return;
            }
            if (i == this.botPermissionEmojiStatus) {
                c5c c5cVar = (c5c) view;
                c5cVar.setChecked(!c5cVar.d());
                if (this.z4 > 0) {
                    getConnectionsManager().cancelRequest(this.z4, true);
                }
                TLMethod_bots_toggleUserEmojiStatusPermission tLMethod_bots_toggleUserEmojiStatusPermission = new TLMethod_bots_toggleUserEmojiStatusPermission();
                tLMethod_bots_toggleUserEmojiStatusPermission.bot = getMessagesController().r1(this.h1);
                boolean d = c5cVar.d();
                tLMethod_bots_toggleUserEmojiStatusPermission.enabled = d;
                TLRPC.UserFull userFull2 = this.z2;
                if (userFull2 != null) {
                    userFull2.bot_can_manage_emoji_status = d;
                }
                int sendRequest = getConnectionsManager().sendRequest(tLMethod_bots_toggleUserEmojiStatusPermission, new al7(this, r1, b3));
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
                    presentFragment(new yx1(bundle7));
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
            y99 y99Var = this.V6;
            if ((y99Var == null || !y99Var.a()) && !f2(i, view)) {
                m5c m5cVar = (m5c) view;
                if (m5cVar.d.getDrawable() != null) {
                    t3(m5cVar.getImageView());
                }
            }
        }
    }

    public final void U3(CharSequence charSequence) {
        this.o6 = charSequence;
        A4();
    }

    public final void V1() {
        byte b = this.M1;
        float f = 0.0f;
        if (b == 1 && (!this.A5 || this.J1)) {
            this.M6 = 0.0f;
        } else if (b != 2 || (this.A5 && !this.J1)) {
            long j = this.h1;
            long j2 = hwc.h(this.currentAccount).n;
            float f2 = this.o2;
            float f3 = this.C5;
            if (j == j2) {
                this.M6 = (1.0f - f3) * f2;
            } else {
                this.M6 = f2 * f3;
            }
        } else {
            s79 s79Var = this.r;
            this.M6 = s79Var == null ? 0.0f : s79Var.getAlpha();
        }
        boolean z = this.h1 == hwc.h(this.currentAccount).n;
        if (z && this.E5) {
            this.D5 = cn.M(28.0f) * this.M6;
            s79 s79Var2 = this.r;
            if (s79Var2 != null) {
                s79Var2.setTranslationX(u2(this.Q6, this.S6));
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
        r99 r99Var = this.U6;
        if (r99Var != null) {
            r99Var.e = 1.0f - f;
            r99Var.invalidateSelf();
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
            q99 q99Var = this.e;
            if (q99Var.x) {
                int size = q99Var.r.size();
                q99 q99Var2 = this.e;
                if (i < size) {
                    valueOf = q99Var2.r.get(i);
                } else {
                    int l = ax2.l(1, i, q99Var2.r);
                    if (l >= 0 && l < this.e.s.size()) {
                        valueOf = this.e.s.get(l);
                    }
                }
            } else {
                if (!q99Var.w.isEmpty()) {
                    i--;
                }
                if (i < 0 || i >= this.e.w.size()) {
                    int l2 = ax2.l(1, i, this.e.w);
                    if (l2 >= 0 && l2 < this.e.d.size()) {
                        valueOf = this.e.d.get(l2);
                        z = false;
                        if (!(valueOf instanceof p99)) {
                            p99 p99Var = (p99) valueOf;
                            hx5 parentLayout = getParentLayout();
                            p99Var.b.run();
                            cn.j3(parentLayout, p99Var.c);
                        } else if (valueOf instanceof cq7) {
                            j38.f(this.currentAccount).k(j38.e1, this.e.I, ((cq7) valueOf).c);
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
            if (!(valueOf instanceof p99)) {
            }
            if (z) {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void V3(int i) {
        SharedPreferences f1 = pq7.f1();
        if (cn.S1()) {
            return;
        }
        this.N1 = i != 0;
        this.O1 = i != 0;
        E4();
        if (f1.getBoolean("view_animations", true)) {
            this.M1 = i;
        } else if (i == 2) {
            this.q1 = true;
        }
    }

    @Override // t1b
    public final void W() {
        s1b s1bVar;
        f79 f79Var = this.R;
        if (f79Var != null && (s1bVar = this.U) != null) {
            f79Var.setNewMediaCounts(s1bVar.c);
        }
        if (this.d != null) {
            w4(false, false);
        }
        c0();
        if (this.z2 != null) {
            resumeDelayedFragmentAnimation();
        }
    }

    public final void W1() {
        yeb yebVar = this.W;
        if (yebVar != null) {
            yebVar.setVisibility(!this.j6 && this.p6);
        }
    }

    public final void W2() {
        TLRPC.Document e;
        w51 h;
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
                TLRPC.TL_forumTopic tL_forumTopic = null;
                while (tL_forumTopic == null) {
                    if (i >= m.size()) {
                        return;
                    }
                    TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) m.get(i);
                    if (tL_forumTopic2 != null && tL_forumTopic2.id == this.j1) {
                        tL_forumTopic = tL_forumTopic2;
                    }
                    i++;
                }
                long j = tL_forumTopic.icon_emoji_id;
                if (j == 0 || (e = rn.e(this.currentAccount, j)) == null || (h = d61.b0(this).h(e, 1, new i69(this, (byte) 4))) == null) {
                    return;
                }
                h.j();
            }
        }
    }

    public final void W3(TLRPC.UserFull userFull, ea9 ea9Var, v99 v99Var) {
        this.z2 = userFull;
        yeb yebVar = this.W;
        if (yebVar != null) {
            yebVar.set(userFull.stars_rating);
        }
        t79 t79Var = this.y0;
        if (t79Var != null) {
            t79Var.setStories(this.z2.stories);
        }
        vb9 vb9Var = this.z0;
        if (vb9Var != null) {
            vb9Var.c();
        }
        q79 q79Var = this.i0;
        if (q79Var != null) {
            q79Var.setHasStories(j3());
        }
        f79 f79Var = this.R;
        if (f79Var != null) {
            f79Var.setUserInfo(this.z2);
        }
        ea9 ea9Var2 = this.A2;
        if (ea9Var2 == null) {
            this.A2 = ea9Var;
        } else {
            ea9Var = ea9Var2;
        }
        if (ea9Var == null) {
            ea9Var = new ea9(this.currentAccount);
            this.A2 = ea9Var;
        }
        fj6 fj6Var = new fj6(this, (byte) 25);
        if (ea9Var.c) {
            fj6Var.run();
        } else {
            ea9Var.h.add(fj6Var);
        }
        this.A2.b(this.z2);
        v99 v99Var2 = this.C2;
        if (v99Var2 == null) {
            this.C2 = v99Var;
        } else {
            v99Var = v99Var2;
        }
        boolean z = true;
        if (v99Var == null) {
            v99Var = v99.c(this.currentAccount, this.z2, v99Var);
            this.C2 = v99Var;
            this.B2 = v99Var != null;
        }
        byte b = 20;
        if (v99Var != null) {
            fj6 fj6Var2 = new fj6(this, b);
            if (v99Var.b) {
                fj6Var2.run();
            } else {
                v99Var.h.add(fj6Var2);
            }
        }
        c5b c5bVar = this.W0;
        if (c5bVar != null) {
            TL_account.RequirementToContact S2 = getMessagesController().S2(this.h1);
            if (S2 != null && !(S2 instanceof TL_account.requirementToContactEmpty)) {
                z = false;
            }
            c5bVar.Q(20, z);
            boolean H2 = H2();
            c5b c5bVar2 = this.W0;
            if (H2) {
                c5bVar2.S(44);
            } else {
                c5bVar2.u(44);
            }
        }
    }

    public final void X1(int i) {
        boolean z0 = a2b.z0(this.R.getClosestTab());
        if (i == this.a7 && z0 == this.b7) {
            return;
        }
        this.a7 = i;
        this.b7 = z0;
        if (z0) {
            f81[] f81VarArr = this.L5;
            if (i > 0) {
                f81VarArr[0].i(xo6.G(i, "HideStoriesFromAlbum", new Object[0]), true, true);
                return;
            } else {
                f81VarArr[0].i(this.K5, true, true);
                return;
            }
        }
        if (i > 0 || !pq7.v1(this.currentAccount).p5()) {
            this.L5[0].i(xo6.G(i, "ArchiveStories", new Object[0]), true, true);
        } else {
            this.L5[0].i(this.J5, true, true);
        }
    }

    public final void X2(TLRPC.TL_error tL_error, TLObject tLObject, String str) {
        if (tL_error == null) {
            TLRPC.User a2 = getMessagesController().a2(Long.valueOf(getUserConfig().e()));
            if (a2 == null) {
                a2 = getUserConfig().f();
                if (a2 == null) {
                    return;
                } else {
                    getMessagesController().n4(a2, false, false);
                }
            } else {
                getUserConfig().v(a2);
            }
            TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
            ArrayList<TLRPC.PhotoSize> arrayList = tL_photos_photo.photo.sizes;
            TLRPC.PhotoSize y = ok4.y(arrayList, j38.f2, false, null, false);
            TLRPC.PhotoSize y2 = ok4.y(arrayList, 800, false, null, false);
            TLRPC.VideoSize z = tL_photos_photo.photo.video_sizes.isEmpty() ? null : ok4.z(1000, tL_photos_photo.photo.video_sizes);
            TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
            a2.photo = tL_userProfilePhoto;
            tL_userProfilePhoto.photo_id = tL_photos_photo.photo.id;
            if (y != null) {
                tL_userProfilePhoto.photo_small = y.location;
            }
            if (y2 != null) {
                tL_userProfilePhoto.photo_big = y2.location;
            }
            if (y != null && this.M2 != null) {
                ok4.I(this.currentAccount);
                File M = ok4.M(y, null, true, true);
                ok4.I(this.currentAccount);
                ok4.M(this.M2, null, true, true).renameTo(M);
                StringBuilder sb = new StringBuilder();
                sb.append(this.M2.volume_id);
                sb.append("_");
                String i = xyb.i(sb, this.M2.local_id, "@50_50");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(y.location.volume_id);
                sb2.append("_");
                wz5.z().P(i, xyb.i(sb2, y.location.local_id, "@50_50"), xz5.m(this.currentAccount, 1, a2));
            }
            if (z != null && str != null) {
                ok4.I(this.currentAccount);
                new File(str).renameTo(ok4.M(z, "mp4", true, true));
            } else if (y2 != null && this.N2 != null) {
                ok4.I(this.currentAccount);
                File M2 = ok4.M(y2, null, true, true);
                ok4.I(this.currentAccount);
                ok4.M(this.N2, null, true, true).renameTo(M2);
            }
            getMessagesController().V0(a2.id);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(a2);
            getMessagesStorage().q1(arrayList2, null, false, true);
            TLRPC.UserFull b2 = getMessagesController().b2(this.h1);
            if (b2 != null) {
                b2.profile_photo = tL_photos_photo.photo;
                getMessagesStorage().p2(b2, false);
            }
        }
        this.s2 = (cn.S1() || this.r2 || !this.i0.getImageReceiver().D() || cn.E1()) ? false : true;
        this.M2 = null;
        this.N2 = null;
        r79 r79Var = this.r0;
        r79Var.L0 = true;
        r79Var.O0 = this.O2;
        r79Var.u1 = null;
        r79Var.v1 = null;
        r79Var.setCreateThumbFromParent(false);
        B4(true);
        Z3(false, true);
        getNotificationCenter().k(2, Integer.valueOf(pq7.A5));
        getNotificationCenter().k(j38.l0, new Object[0]);
        getUserConfig().u(true);
    }

    public final void X3(View view, float f) {
        if (this.s2) {
            if (this.t2) {
                this.a.C0(0, ((view.getTop() - this.a.getMeasuredWidth()) - k2()) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? cn.m : 0), m93.h);
                return;
            } else {
                this.a.C0(0, view.getTop() - r2(), m93.h);
                return;
            }
        }
        boolean z = k2() > 0;
        if (z) {
            float f2 = this.T1;
            if (f2 > 0.0f && ((f2 < r2() * 0.6f || f < -1000.0f) && this.T1 > k2() * 0.6f)) {
                this.a.C0(0, (int) (this.T1 - k2()), m93.h);
                return;
            }
        }
        if (z) {
            float f3 = this.T1;
            if (f3 > 0.0f && f3 < k2() * 0.6f) {
                this.a.C0(0, (int) this.T1, m93.h);
                return;
            }
        }
        if (!z) {
            float f4 = this.T1;
            if (f4 > 0.0f && f < -1000.0f) {
                this.a.C0(0, (int) f4, m93.h);
                return;
            }
        }
        if (this.T1 > 0.0f) {
            this.a.C0(0, view.getTop() - r2(), m93.h);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:211:0x03cd, code lost:
    
        if (hh2.q0(r1, pq7.v1(r1).m4.g(r2.id, r13)) != false) goto L166;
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
        m06 m06Var;
        f69 f69Var;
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
                TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(this.i1));
                this.s1 = false;
                if (this.j1 == 0 && hh2.w(1, N0)) {
                    Z1(context);
                }
                if (hh2.T(N0)) {
                    if (this.t1) {
                        int i = this.currentAccount;
                        long j2 = this.j1;
                        if (!hh2.y(15, N0)) {
                            if (N0 != null && N0.forum) {
                            }
                        }
                        this.R0 = true;
                    } else if (hh2.N(N0) || (N0.megagroup && hh2.w(1, N0))) {
                        this.R0 = true;
                    }
                    if (this.y2 != null) {
                        if (hh2.w(14, N0) && this.y2.call == null) {
                            this.W0.e(15, R.drawable.msg_voicechat, (!N0.megagroup || N0.gigagroup) ? xo6.M0(2131744354, null) : xo6.M0(2131744352, null));
                            this.s1 = true;
                            if (!N0.megagroup || N0.gigagroup) {
                                z15 = false;
                                z12 = true;
                                chatFull2 = this.y2;
                                if ((!chatFull2.can_view_stats || chatFull2.can_view_revenue || chatFull2.can_view_stars_revenue || getMessagesController().R1().i(a())) && this.j1 == 0) {
                                    this.W0.e(19, R.drawable.msg_stats, xo6.M0(2131744342, null));
                                }
                                fh2 h1 = getMessagesController().h1(this.i1, false, null);
                                this.P0 = h1 == null;
                                z11 = h1 == null || z15;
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
                        this.W0.e(19, R.drawable.msg_stats, xo6.M0(2131744342, null));
                        fh2 h12 = getMessagesController().h1(this.i1, false, null);
                        this.P0 = h12 == null;
                        if (h12 == null) {
                        }
                    } else {
                        z11 = false;
                        z12 = false;
                    }
                    getMessagesController().R1();
                    if (N0 == null || !hh2.R(N0) || (!N0.creator && ((tL_chatAdminRights2 = N0.admin_rights) == null || !tL_chatAdminRights2.post_stories))) {
                        getMessagesController().R1();
                        if (N0 != null && hh2.R(N0) && (N0.creator || ((tL_chatAdminRights = N0.admin_rights) != null && tL_chatAdminRights.edit_stories))) {
                            this.W0.e(39, R.drawable.msg_archive, xo6.M0(2131747372, null));
                        }
                        z13 = false;
                    } else {
                        this.W0.e(39, R.drawable.msg_archive, xo6.M0(2131747372, null));
                        z13 = true;
                    }
                    if (!N0.megagroup) {
                        if (hh2.t0(N0)) {
                            this.W0.e(10, R.drawable.msg_share, xo6.M0(2131752925, null));
                            z3 = !N0.creator;
                        } else {
                            z3 = false;
                        }
                        boolean z20 = g41.a;
                        if (getMessagesController().S3()) {
                            z14 = false;
                        } else {
                            ygb.v(this.currentAccount, false).U();
                            this.W0.e(38, R.drawable.msg_gift_premium, xo6.M0(2131746197, null));
                            c5b c5bVar = this.W0;
                            TLRPC.ChatFull chatFull3 = this.y2;
                            c5bVar.Q(38, chatFull3 != null && chatFull3.stargifts_available);
                            z14 = true;
                        }
                        TLRPC.ChatFull chatFull4 = this.y2;
                        if (chatFull4 == null || chatFull4.linked_chat_id == 0) {
                            z6 = false;
                        } else {
                            this.W0.e(22, R.drawable.msg_discussion, xo6.M0(2131742998, null));
                            z6 = true;
                        }
                        if (this.j1 == 0) {
                            this.W0.e(14, R.drawable.msg_home, xo6.M0(2131754383, null));
                        }
                        TLRPC.Chat chat = this.I2;
                        if (chat.creator) {
                            this.W0.a(-1);
                            this.W0.e(7, R.drawable.msg_leave, xo6.M0(2131748640, null));
                            this.W0.e(45, R.drawable.msg_delete, xo6.M0(2131752355, null)).c(l8c.k7, l8c.j7);
                        } else if (chat.left || chat.kicked) {
                            z8 = z14;
                            z7 = z12;
                            z4 = z13;
                            z19 = false;
                            z5 = z11;
                        } else {
                            this.W0.e(7, R.drawable.msg_leave, xo6.M0(2131748640, null));
                        }
                        z8 = z14;
                        z7 = z12;
                        z4 = z13;
                        z19 = false;
                        z5 = z11;
                        z2 = true;
                        m06Var = this.u0;
                        c5b c5bVar2 = this.W0;
                        if (m06Var == null) {
                        }
                        if (K2()) {
                        }
                        if (this.h1 != 0) {
                            c8 e = this.W0.e(24, R.drawable.msg_report, xo6.M0(2131745790, null));
                            int i2 = l8c.j7;
                            e.c(i2, i2);
                        }
                        if (z19) {
                            this.W0.e(31, R.drawable.msg_leave, xo6.M0(2131748379, null));
                        }
                        if (!this.t2) {
                        }
                        this.O0 = this.P0;
                        f69Var = this.d0;
                        if (f69Var == null) {
                        }
                        u4(z);
                        F4(z16);
                    }
                    TLRPC.ChatFull chatFull5 = this.y2;
                    if (chatFull5 == null || !chatFull5.participants_hidden || hh2.N(N0)) {
                        this.D1 = true;
                        this.W0.e(17, R.drawable.msg_search, xo6.M0(2131745316, null));
                    }
                    if (this.t1) {
                        int i3 = this.currentAccount;
                        long j3 = this.j1;
                        if (j3 != 1 && hh2.e(i3, N0, pq7.v1(i3).m4.g(N0.id, j3))) {
                            this.W0.e(23, R.drawable.msg_delete, xo6.J0(1, "DeleteTopics"));
                        }
                    }
                    if (this.j1 == 0) {
                        this.W0.e(14, R.drawable.msg_home, xo6.M0(2131754383, null));
                    }
                    if (N0.creator) {
                        this.W0.a(-1);
                        this.W0.e(7, R.drawable.msg_leave, xo6.M0(2131748627, null));
                        this.W0.e(45, R.drawable.msg_delete, xo6.M0(2131751453, null)).c(l8c.k7, l8c.j7);
                    } else if (N0.left || N0.kicked || this.t1) {
                        z7 = z12;
                        z4 = z13;
                        z3 = false;
                        z19 = false;
                        z6 = false;
                        z8 = false;
                        z5 = z11;
                    } else {
                        this.W0.e(7, R.drawable.msg_leave, xo6.M0(2131748627, null));
                    }
                    z7 = z12;
                    z4 = z13;
                    z3 = false;
                    z19 = false;
                    z6 = false;
                    z8 = false;
                    z5 = z11;
                    z2 = true;
                    m06Var = this.u0;
                    c5b c5bVar22 = this.W0;
                    if (m06Var == null) {
                        c5bVar22.e(33, R.drawable.msg_openprofile, xo6.M0(2131745095, null));
                        this.W0.e(21, R.drawable.msg_gallery, xo6.M0(2131745488, null));
                        this.W0.e(35, R.drawable.msg_delete, xo6.M0(2131751521, null));
                    } else {
                        c5bVar22.e(21, R.drawable.msg_gallery, xo6.M0(2131745488, null));
                    }
                    if (K2()) {
                        this.W0.u(21);
                    }
                    if (this.h1 != 0 && !this.v2 && !this.v1) {
                        c8 e2 = this.W0.e(24, R.drawable.msg_report, xo6.M0(2131745790, null));
                        int i22 = l8c.j7;
                        e2.c(i22, i22);
                    }
                    if (z19 && !this.v1) {
                        this.W0.e(31, R.drawable.msg_leave, xo6.M0(2131748379, null));
                    }
                    if (!this.t2) {
                        this.W0.u(21);
                        this.W0.u(33);
                        this.W0.S(36);
                        this.W0.u(34);
                        this.W0.u(35);
                    }
                    this.O0 = this.P0;
                    f69Var = this.d0;
                    if (f69Var == null) {
                        f69Var.J = true;
                        f69Var.o(4, z3);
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
                                    TLRPC.Chat N02 = getMessagesController().N0(Long.valueOf(this.i1));
                                    if (hh2.c0(N02) || hh2.n0(N02)) {
                                        z16 = false;
                                        this.d0.o(0, true);
                                    } else if (!hh2.T(N02)) {
                                        z16 = false;
                                        this.d0.o(0, true);
                                    }
                                }
                                z16 = false;
                            }
                        }
                        f69 f69Var2 = this.d0;
                        if (f69Var2.J) {
                            f69Var2.J = z16;
                            f69Var2.d();
                        }
                    } else {
                        z16 = false;
                    }
                    u4(z);
                    F4(z16);
                }
                if (this.y2 != null) {
                    if (hh2.w(14, N0) && this.y2.call == null) {
                        this.W0.e(15, R.drawable.msg_voicechat, xo6.M0(2131744352, null));
                        this.s1 = true;
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    fh2 h13 = getMessagesController().h1(this.i1, false, null);
                    this.P0 = h13 != null;
                    if (h13 != null || z10) {
                        z9 = true;
                        if (hh2.w(1, N0)) {
                            this.R0 = true;
                        }
                        if (!hh2.k0(N0) && !hh2.l0(N0) && ((chatFull = this.y2) == null || !chatFull.participants_hidden || hh2.N(N0))) {
                            this.D1 = true;
                            this.W0.e(17, R.drawable.msg_search, xo6.M0(2131745316, null));
                        }
                        if (this.j1 == 0) {
                            this.W0.e(14, R.drawable.msg_home, xo6.M0(2131754383, null));
                        }
                        this.W0.e(7, R.drawable.msg_leave, xo6.M0(2131751496, null));
                        z5 = z9;
                        z2 = true;
                        z3 = false;
                        z4 = false;
                    }
                }
                z9 = false;
                if (hh2.w(1, N0)) {
                }
                if (!hh2.k0(N0)) {
                    this.D1 = true;
                    this.W0.e(17, R.drawable.msg_search, xo6.M0(2131745316, null));
                }
                if (this.j1 == 0) {
                }
                this.W0.e(7, R.drawable.msg_leave, xo6.M0(2131751496, null));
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
            m06Var = this.u0;
            c5b c5bVar222 = this.W0;
            if (m06Var == null) {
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
            f69Var = this.d0;
            if (f69Var == null) {
            }
            u4(z);
            F4(z16);
        }
        TLRPC.User a2 = getMessagesController().a2(Long.valueOf(this.h1));
        if (a2 == null) {
            return;
        }
        if (uwc.D(a2)) {
            if (this.v1) {
                f69 f69Var3 = this.d0;
                if (f69Var3 != null) {
                    this.R0 = !(f69Var3.I == 6);
                } else {
                    this.R0 = true;
                }
            }
            if (!this.M0) {
                this.W0.e(30, R.drawable.msg_edit, xo6.M0(2131751201, null));
                if (this.u0 != null) {
                    this.W0.e(36, R.drawable.msg_addphoto, xo6.M0(2131754385, null));
                }
            }
            this.Y0 = this.W0.e(40, R.drawable.menu_profile_colors, xo6.M0(2131746241, null));
            i4();
            if (this.v1) {
                this.a1 = this.W0.e(43, R.drawable.menu_username_change, xo6.M0(2131746181, null));
                this.Z0 = this.W0.e(42, R.drawable.msg_link2, xo6.M0(2131746240, null));
                v4();
            }
            z17 = false;
            z18 = false;
        } else {
            if (a2.bot && a2.bot_can_edit) {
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
                if (!TextUtils.isEmpty(a2.phone)) {
                    this.W0.e(3, R.drawable.msg_share, xo6.M0(2131745014, null));
                }
                this.W0.e(2, R.drawable.msg_block, !this.n1 ? xo6.M0(2131753647, null) : xo6.M0(2131743357, null));
                this.W0.e(4, R.drawable.msg_edit, xo6.M0(2131751205, null));
                this.W0.e(5, R.drawable.msg_delete, xo6.M0(2131751475, null));
            } else if (pq7.N2(a2)) {
                if (this.n1) {
                    this.W0.e(2, R.drawable.msg_block, xo6.M0(2131743357, null));
                }
                this.W0.e(14, R.drawable.msg_home, xo6.M0(2131754383, null));
            } else if (a() != 489000) {
                if (this.H2 == null) {
                    Z1(context);
                }
                this.W0.e(14, R.drawable.msg_home, xo6.M0(2131754383, null));
                boolean z21 = this.v2;
                c5b c5bVar3 = this.W0;
                if (z21) {
                    c5bVar3.e(10, R.drawable.msg_share, xo6.M0(2131752925, null));
                    z17 = true;
                } else {
                    c5bVar3.e(1, R.drawable.msg_addcontact, xo6.M0(2131754446, null));
                    z17 = false;
                }
                if (!TextUtils.isEmpty(a2.phone)) {
                    this.W0.e(3, R.drawable.msg_share, xo6.M0(2131745014, null));
                }
                boolean z22 = this.v2;
                c5b c5bVar4 = this.W0;
                if (z22) {
                    c5bVar4.e(44, R.drawable.menu_privacy_policy, xo6.M0(2131752956, null));
                    boolean H2 = H2();
                    c5b c5bVar5 = this.W0;
                    if (H2) {
                        c5bVar5.S(44);
                    } else {
                        c5bVar5.u(44);
                    }
                    c8 e3 = this.W0.e(24, R.drawable.msg_report, xo6.M0(2131745790, null));
                    int i4 = l8c.j7;
                    e3.c(i4, i4);
                    boolean z23 = this.n1;
                    c5b c5bVar6 = this.W0;
                    if (z23) {
                        c5bVar6.e(2, R.drawable.msg_retry, xo6.M0(2131752938, null));
                    } else {
                        c5bVar6.e(2, R.drawable.msg_block2, xo6.M0(2131751497, null)).c(i4, i4);
                    }
                } else {
                    c5bVar4.e(2, R.drawable.msg_block, !this.n1 ? xo6.M0(2131753647, null) : xo6.M0(2131743357, null));
                }
                if (!uwc.z(a2) && !this.v2 && this.H2 == null && !this.n1) {
                    j = this.h1;
                    if (j != 333000 && j != 777000 && j != 42777) {
                        boolean z24 = g41.a;
                        if (!a2.self || a2.bot || pq7.N2(a2) || getMessagesController().S3()) {
                            z18 = false;
                        } else {
                            ygb.v(this.currentAccount, false).U();
                            this.W0.e(38, R.drawable.msg_gift_premium, xo6.M0(2131746198, null));
                            z18 = true;
                        }
                        if (getMessagesController().r4.B0.f && !pq7.N2(a2) && !uwc.C(a2.id)) {
                            this.W0.e(48, R.drawable.ic_gram, xo6.M0(2131742436, null));
                        }
                        this.W0.e(20, R.drawable.msg_secret, xo6.M0(2131744362, null));
                        c5b c5bVar7 = this.W0;
                        TL_account.RequirementToContact S2 = getMessagesController().S2(this.h1);
                        c5bVar7.Q(20, S2 != null || (S2 instanceof TL_account.requirementToContactEmpty));
                        if (this.z2 != null) {
                            this.W0.e(46, R.drawable.menu_share_off_24, xo6.M0(2131751351, null));
                            this.W0.e(47, R.drawable.menu_share_on_24, xo6.M0(2131751073, null));
                            TLRPC.UserFull userFull2 = this.z2;
                            boolean z25 = (userFull2.noforwards_my_enabled || userFull2.noforwards_peer_enabled) ? false : true;
                            this.W0.Q(46, z25);
                            this.W0.Q(47, !z25);
                        }
                        if (!this.v2 && getContactsController().j0.get(Long.valueOf(this.h1)) != null) {
                            this.W0.e(14, R.drawable.msg_home, xo6.M0(2131754383, null));
                        }
                        z19 = false;
                    }
                }
                z18 = false;
                if (!this.v2) {
                    this.W0.e(14, R.drawable.msg_home, xo6.M0(2131754383, null));
                }
                z19 = false;
            }
            z17 = false;
            if (!uwc.z(a2)) {
                j = this.h1;
                if (j != 333000) {
                    boolean z242 = g41.a;
                    if (a2.self) {
                    }
                    z18 = false;
                    if (getMessagesController().r4.B0.f) {
                        this.W0.e(48, R.drawable.ic_gram, xo6.M0(2131742436, null));
                    }
                    this.W0.e(20, R.drawable.msg_secret, xo6.M0(2131744362, null));
                    c5b c5bVar72 = this.W0;
                    TL_account.RequirementToContact S22 = getMessagesController().S2(this.h1);
                    c5bVar72.Q(20, S22 != null || (S22 instanceof TL_account.requirementToContactEmpty));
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
        m06Var = this.u0;
        c5b c5bVar2222 = this.W0;
        if (m06Var == null) {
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
        f69Var = this.d0;
        if (f69Var == null) {
        }
        u4(z);
        F4(z16);
    }

    public final /* synthetic */ void Y2(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, double d, String str) {
        if (inputFile == null && inputFile2 == null && videoSize == null) {
            TLRPC.FileLocation fileLocation = photoSize.location;
            this.M2 = fileLocation;
            this.N2 = photoSize2.location;
            this.i0.m(xz5.e(fileLocation), "50_50", this.t0, null);
            if (this.S2 != -1) {
                C4();
                e99 e99Var = this.d;
                if (e99Var != null) {
                    e99Var.f();
                }
                k3(true);
            }
            r79 r79Var = this.r0;
            xz5 e = xz5.e(this.N2);
            this.O2 = e;
            r79Var.A(e, xz5.e(this.M2));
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
            TLMethod_photos_uploadProfilePhoto tLMethod_photos_uploadProfilePhoto = new TLMethod_photos_uploadProfilePhoto();
            if (inputFile != null) {
                tLMethod_photos_uploadProfilePhoto.file = inputFile;
                tLMethod_photos_uploadProfilePhoto.flags |= 1;
            }
            if (inputFile2 != null) {
                tLMethod_photos_uploadProfilePhoto.video = inputFile2;
                int i = tLMethod_photos_uploadProfilePhoto.flags;
                tLMethod_photos_uploadProfilePhoto.video_start_ts = d;
                tLMethod_photos_uploadProfilePhoto.flags = i | 6;
            }
            if (videoSize != null) {
                tLMethod_photos_uploadProfilePhoto.video_emoji_markup = videoSize;
                tLMethod_photos_uploadProfilePhoto.flags |= 16;
            }
            this.D6 = getConnectionsManager().sendRequest(tLMethod_photos_uploadProfilePhoto, new al7(this, str, (byte) 17));
        }
        this.actionBar.y().requestLayout();
    }

    public final void Y3() {
        View[] viewArr;
        zi0 baseSimpleGlass = getBaseSimpleGlass();
        this.a6 = new ba9(this.glassEngine, baseSimpleGlass);
        no0 m = fie.m(this.D0);
        boolean z = this.P5;
        if (z) {
            f79 f79Var = this.R;
            ko0 ko0Var = this.a6.g;
            jq3 jq3Var = f79Var.G0;
            yza yzaVar = f79Var.z0;
            if (yzaVar != null) {
                io0 c = ko0Var.c(yzaVar, m, false);
                c.s(cn.M(18.0f));
                c.r(cn.M(6.666f));
                yzaVar.setBlurredBackground(c);
                yzaVar.invalidate();
                if (jq3Var != null) {
                    io0 c2 = ko0Var.c(jq3Var, m, false);
                    c2.s(cn.M(24.0f));
                    c2.r(cn.M(7.0f));
                    jq3Var.setBlurredBackground(c2);
                    jq3Var.invalidate();
                }
                f79Var.P1 = ko0Var;
                f79Var.Q1 = m;
                dza dzaVar = f79Var.O;
                if (dzaVar != null) {
                    dzaVar.k(ko0Var, m);
                }
            }
        }
        if (z && (viewArr = this.Z5) != null) {
            for (View view : viewArr) {
                io0 c3 = this.a6.g.c(view, m, false);
                c3.r(cn.M(8.0f));
                c3.s(cn.M(22.0f));
                view.setBackground(c3);
            }
        }
        t99 t99Var = this.g1;
        if (t99Var != null) {
            ba9 ba9Var = this.a6;
            int i = t99Var.L;
            boolean z2 = t99Var.c;
            if (ba9Var.j != i || ba9Var.k != z2) {
                ba9Var.j = i;
                ba9Var.k = z2;
                ba9Var.b();
            }
        }
        this.a6.c(this.b6);
        f69 f69Var = this.d0;
        if (f69Var != null) {
            f69Var.setGlassFactory(this.a6.c);
        }
        lc9 lc9Var = this.f0;
        if (lc9Var != null) {
            lc9Var.setGlassFactory(this.a6.c);
        }
        this.simpleActionBar.setButtonsGlass(this.a6.d);
        this.simpleActionBar.setMenuGlassStroke(false);
        baseSimpleGlass.k(this.B5, this.simpleActionBar, this.D0);
        v4b v4bVar = this.simpleActionBar;
        ba9 ba9Var2 = this.a6;
        ko0 ko0Var2 = ba9Var2.e;
        ib5 ib5Var = ba9Var2.f;
        v4bVar.E0 = ko0Var2;
        v4bVar.F0 = ib5Var;
        v4bVar.setBackground(null);
        this.X5 = fie.m(this.D0);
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
        m89 m89Var = this.B5;
        m89Var.addView(this.S5, m89Var.indexOfChild(this.c0), mgf.e(-1, 0, 48));
        this.glassEngine.b(this.a);
        this.R.setPagesGlassEngine(this.glassEngine);
        this.R.setOnTopPanelShiftChanged(new fj6(this, (byte) 24));
        M1();
        q4();
    }

    public final void Z1(Context context) {
        int i;
        this.d1 = new u90(context, this.W0.getPopupLayout().getSwipeBack(), new g79(this), false, 0, this.D0);
        if (this.l1 > 0 || this.h1 > 0) {
            int u0 = l8c.u0(l8c.h6, this.D0);
            u90 u90Var = this.d1;
            vj6 vj6Var = (vj6) u90Var.e;
            if (vj6Var != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) xo6.M0(2131753802, null));
                spannableStringBuilder.append((CharSequence) "\n\n");
                spannableStringBuilder.append((CharSequence) cn.O2(xo6.M0(2131753801, null), u0, new h00(u90Var, (byte) 9)));
                vj6Var.setText(spannableStringBuilder);
            }
        }
        TLRPC.UserFull userFull = this.z2;
        if (userFull == null) {
            TLRPC.ChatFull chatFull = this.y2;
            i = chatFull != null ? chatFull.ttl_period : 0;
        } else {
            i = userFull.ttl_period;
        }
        rdc a = rdc.a(i);
        this.w0 = a;
        this.c1 = this.W0.i(0, a, xo6.M0(2131753800, null), (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.d1.b);
        this.W0.a(-1);
        f4();
    }

    public final void Z2(TLObject tLObject, TLRPC.UserFull userFull, TL_account.TL_birthday tL_birthday, TLRPC.TL_error tL_error) {
        String str;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            w51 Q = d61.b0(this).Q(R.raw.contact_check, 36, xo6.M0(2131746419, null));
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
            ax2.v(null, 2131743325, d61.b0(this), R.raw.error, 36);
            return;
        }
        if (getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            String M0 = xo6.M0(2131746415, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = xo6.M0(2131746416, null);
            alertDialog$Builder.j(xo6.M0(2131747393, null), null);
            showDialog(efVar);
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
            io5 io5Var = this.k0;
            if (z) {
                io5Var.setAlpha(1.0f);
                this.k0.setVisibility(0);
                return;
            } else {
                io5Var.setAlpha(0.0f);
                this.k0.setVisibility(4);
                return;
            }
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.j0 = animatorSet2;
        io5 io5Var2 = this.k0;
        byte b = 1;
        if (z) {
            io5Var2.setVisibility(0);
            this.j0.playTogether(ObjectAnimator.ofFloat(this.k0, (Property<io5, Float>) View.ALPHA, 1.0f));
        } else {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(io5Var2, (Property<io5, Float>) View.ALPHA, 0.0f));
        }
        this.j0.setDuration(180L);
        this.j0.addListener(new f89(this, z, b));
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
        y99 y99Var = this.V6;
        if (y99Var != null) {
            y99Var.b(this.C2);
            this.V6.invalidate();
        } else {
            y99 y99Var2 = new y99(this, this.C2);
            this.V6 = y99Var2;
            ((FrameLayout) this.fragmentView).addView(y99Var2, mgf.e(-1, -1, 55));
        }
    }

    public final boolean a3(boolean[] zArr, boolean z, org.telegram.ui.ActionBar.e eVar, TLRPC.TL_error tL_error) {
        zArr[0] = false;
        if (tL_error == null || !"INVITE_REQUEST_SENT".equals(tL_error.text)) {
            return true;
        }
        pq7.v1(this.currentAccount).c4.edit().putLong("dialog_join_requested_time_" + this.l1, System.currentTimeMillis()).commit();
        Activity parentActivity = getParentActivity();
        boolean z2 = hh2.T(this.I2) && !this.I2.megagroup;
        int i = l96.s1;
        l96.A0(parentActivity, this, d61.b0(this), z2);
        if (!z || this.X4 != -1) {
            C4();
            e99 e99Var = this.d;
            if (e99Var != null) {
                e99Var.f();
            }
        }
        if (eVar instanceof yx1) {
            ((yx1) eVar).hc(false, true);
        }
        return false;
    }

    public final void a4() {
        i01 i01Var;
        vz0 vz0Var;
        int i;
        TextView[] textViewArr;
        final byte b;
        Activity parentActivity = getParentActivity();
        final TLRPC.UserFull userFull = this.z2;
        if (userFull == null || userFull.stars_rating == null) {
            return;
        }
        byte b2 = 0;
        h8c h8cVar = null;
        i01 j = j19.j(getParentActivity(), false, 1, null);
        vz0 vz0Var2 = j.z0;
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        final LimitPreviewView limitPreviewView = new LimitPreviewView(getParentActivity(), R.drawable.filled_rating_crown, 0, 0, this.D0);
        limitPreviewView.setHideNegativeValues(a() != hwc.h(this.currentAccount).e());
        limitPreviewView.setStarRating(userFull.stars_rating);
        limitPreviewView.setTranslationY(-cn.M(14.0f));
        linearLayout.addView(limitPreviewView, mgf.t(-1, -2, 17, 0, 20, 0, 10));
        if (userFull.stars_my_pending_rating != null) {
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            linearLayout.addView(frameLayout, mgf.t(-1, -2, 17, 40, -12, 40, 20));
            int i2 = 2;
            vj6[] vj6VarArr = new vj6[2];
            int i3 = 0;
            while (i3 < i2) {
                int i4 = i2;
                byte b3 = b2;
                c51 c51Var = new c51(parentActivity, h8cVar, (byte) 6);
                vj6VarArr[i3] = c51Var;
                c51Var.setGravity(17);
                vj6VarArr[i3].setTextSize(1, 12.0f);
                n9c.X(vj6VarArr[i3], l8c.s6, null);
                n9c.G(vj6VarArr[i3], l8c.Rc, null);
                frameLayout.addView(vj6VarArr[i3], mgf.e(-1, -1, j38.D1));
                vj6VarArr[i3].setAlpha(i3 == 0 ? 1.0f : 0.0f);
                vj6VarArr[i3].setScaleX(i3 == 0 ? 1.0f : 0.8f);
                vj6VarArr[i3].setScaleY(i3 == 0 ? 1.0f : 0.8f);
                i3++;
                i2 = i4;
                b2 = b3;
            }
            final byte b4 = b2;
            int i5 = i2;
            final sj7 sj7Var = new sj7(vj6VarArr, (byte) 20);
            byte b5 = a() == hwc.h(this.currentAccount).e() ? (byte) 1 : b4;
            long j2 = userFull.stars_rating.stars;
            TL_stars.Tl_starsRating tl_starsRating = userFull.stars_my_pending_rating;
            byte b6 = b5;
            long j3 = (-j2) - (tl_starsRating != null ? tl_starsRating.stars - j2 : 0L);
            int max = Math.max(1, (userFull.stars_my_pending_rating_date - ConnectionsManager.getInstance(this.currentAccount).getCurrentTime()) / 86400);
            long j4 = userFull.stars_my_pending_rating.stars;
            long j5 = userFull.stars_rating.stars;
            long j6 = j4 - j5;
            if ((j5 >= 0 || b6 != 0) && (b6 == 0 || j3 <= 0)) {
                i01Var = j;
                textViewArr = vj6VarArr;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                String H = xo6.H(',', "StarRatingFuture", max);
                String H2 = xo6.H(',', "StarRatingFuturePendingPoints", (int) j6);
                CharSequence[] charSequenceArr = new CharSequence[3];
                charSequenceArr[b4] = H;
                charSequenceArr[1] = "\n";
                charSequenceArr[i5] = H2;
                spannableStringBuilder.append(TextUtils.concat(charSequenceArr));
                spannableStringBuilder.append((CharSequence) " ");
                vz0Var = vz0Var2;
                spannableStringBuilder.append((CharSequence) cn.H2(cn.R2(xo6.M0(2131744636, null), -1, i5, new Runnable() { // from class: w69
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b7 = b4;
                        sj7 sj7Var2 = sj7Var;
                        TLRPC.UserFull userFull2 = userFull;
                        LimitPreviewView limitPreviewView2 = limitPreviewView;
                        switch (b7) {
                            case 0:
                                RectF rectF = ProfileActivity.o7;
                                limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                sj7Var2.a(Boolean.TRUE);
                                break;
                            default:
                                RectF rectF2 = ProfileActivity.o7;
                                limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                                sj7Var2.a(Boolean.FALSE);
                                break;
                        }
                    }
                }, null), true));
                b = b4;
                textViewArr[b4].setOnClickListener(new View.OnClickListener() { // from class: x69
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b7 = b;
                        sj7 sj7Var2 = sj7Var;
                        TLRPC.UserFull userFull2 = userFull;
                        LimitPreviewView limitPreviewView2 = limitPreviewView;
                        switch (b7) {
                            case 0:
                                RectF rectF = ProfileActivity.o7;
                                limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                sj7Var2.a(Boolean.TRUE);
                                break;
                            default:
                                RectF rectF2 = ProfileActivity.o7;
                                limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                                sj7Var2.a(Boolean.FALSE);
                                break;
                        }
                    }
                });
                textViewArr[b].setText(spannableStringBuilder);
            } else {
                textViewArr = vj6VarArr;
                i01Var = j;
                n9c.X(vj6VarArr[b4], l8c.k7, null);
                if (b6 != 0) {
                    textViewArr[b4].setText(cn.W2(xo6.H(',', "StarRatingLevelNegativeYou", (int) j3)));
                } else {
                    TextView textView = textViewArr[b4];
                    Object[] objArr = new Object[1];
                    objArr[b4] = km3.k(hwc.w0, a());
                    textView.setText(cn.W2(xo6.a0(null, null, 2131744622, objArr)));
                }
                vz0Var = vz0Var2;
                b = b4;
            }
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            String H3 = xo6.H(',', "StarRatingFuturePreview1", max);
            String H4 = xo6.H(',', "StarRatingFuturePreview2", (int) j6);
            CharSequence[] charSequenceArr2 = new CharSequence[3];
            charSequenceArr2[b] = H3;
            final byte b7 = 1;
            charSequenceArr2[1] = "\n";
            charSequenceArr2[2] = H4;
            spannableStringBuilder2.append(TextUtils.concat(charSequenceArr2));
            spannableStringBuilder2.append((CharSequence) " ");
            spannableStringBuilder2.append((CharSequence) cn.H2(cn.R2(xo6.M0(2131744635, null), -1, 2, new Runnable() { // from class: w69
                @Override // java.lang.Runnable
                public final void run() {
                    byte b72 = b7;
                    sj7 sj7Var2 = sj7Var;
                    TLRPC.UserFull userFull2 = userFull;
                    LimitPreviewView limitPreviewView2 = limitPreviewView;
                    switch (b72) {
                        case 0:
                            RectF rectF = ProfileActivity.o7;
                            limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                            sj7Var2.a(Boolean.TRUE);
                            break;
                        default:
                            RectF rectF2 = ProfileActivity.o7;
                            limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                            sj7Var2.a(Boolean.FALSE);
                            break;
                    }
                }
            }, null), true));
            textViewArr[1].setOnClickListener(new View.OnClickListener() { // from class: x69
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b72 = b7;
                    sj7 sj7Var2 = sj7Var;
                    TLRPC.UserFull userFull2 = userFull;
                    LimitPreviewView limitPreviewView2 = limitPreviewView;
                    switch (b72) {
                        case 0:
                            RectF rectF = ProfileActivity.o7;
                            limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                            sj7Var2.a(Boolean.TRUE);
                            break;
                        default:
                            RectF rectF2 = ProfileActivity.o7;
                            limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                            sj7Var2.a(Boolean.FALSE);
                            break;
                    }
                }
            });
            textViewArr[1].setText(spannableStringBuilder2);
        } else {
            i01Var = j;
            vz0Var = vz0Var2;
        }
        TextView textView2 = new TextView(parentActivity);
        textView2.setTypeface(cn.o());
        textView2.setGravity(17);
        textView2.setText(xo6.M0(2131744617, null));
        textView2.setTextSize(1, 20.0f);
        int i6 = l8c.A6;
        n9c.X(textView2, i6, this.D0);
        linearLayout.addView(textView2, mgf.t(-1, -2, 17, 20, 0, 20, 6));
        TextView textView3 = new TextView(parentActivity);
        textView3.setGravity(17);
        if (userFull.id == hwc.h(this.currentAccount).e()) {
            textView3.setText(cn.W2(xo6.M0(2131744618, null)));
            i = 1;
        } else {
            i = 1;
            dg9.r(null, null, 2131744648, new Object[]{km3.k(hwc.w0, a())}, textView3);
        }
        textView3.setTextSize(i, 14.0f);
        n9c.X(textView3, i6, this.D0);
        linearLayout.addView(textView3, mgf.t(-1, -2, 17, 20, 0, 20, 12));
        a29 a29Var = new a29(parentActivity, this.D0);
        a29Var.a.l(xo6.M0(2131744616, null), false);
        String M0 = xo6.M0(2131744651, null);
        int i7 = l8c.xi;
        a29Var.b.setText(xo6.V(null, null, 2131744647, c2(M0, i7, this.D0)));
        a29Var.d.setVisibility(8);
        ImageView imageView = a29Var.c;
        imageView.setImageResource(R.drawable.menu_gift);
        h8c h8cVar2 = this.D0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        n9c.s(imageView, i6, h8cVar2, mode);
        linearLayout.addView(a29Var, mgf.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
        a29 a29Var2 = new a29(parentActivity, this.D0);
        a29Var2.a.l(xo6.M0(2131744615, null), false);
        a29Var2.b.setText(xo6.V(null, null, 2131744646, c2(xo6.M0(2131744651, null), i7, this.D0)));
        a29Var2.d.setVisibility(8);
        ImageView imageView2 = a29Var2.c;
        imageView2.setImageResource(R.drawable.menu_stars_gift);
        n9c.s(imageView2, i6, this.D0, mode);
        linearLayout.addView(a29Var2, mgf.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
        a29 a29Var3 = new a29(parentActivity, this.D0);
        a29Var3.a.l(xo6.M0(2131744614, null), false);
        String M02 = xo6.M0(2131744649, null);
        int f = l8c.I.o() ? or2.f(0.25f, l8c.u0(l8c.g6, this.D0), -16777216) : l8c.u0(l8c.s6, this.D0);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(M02);
        h89 h89Var = new h89(9);
        h89Var.w = M02;
        if (h89Var.c != null) {
            h89Var.c = null;
            h89Var.a();
        }
        h89Var.f = f;
        h89Var.n = false;
        spannableStringBuilder3.setSpan(h89Var, 0, spannableStringBuilder3.length(), 0);
        a29Var3.b.setText(xo6.V(null, null, 2131744645, spannableStringBuilder3));
        a29Var3.d.setVisibility(8);
        ImageView imageView3 = a29Var3.c;
        imageView3.setImageResource(R.drawable.menu_refund);
        n9c.s(imageView3, i6, this.D0, mode);
        linearLayout.addView(a29Var3, mgf.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
        f81 f81Var = new f81(this.D0, parentActivity, true);
        f81Var.setOnClickListener(new n10(vz0Var, (byte) 1));
        f81Var.i(meb.k2(xo6.M0(2131743334, null)), false, true);
        linearLayout.addView(f81Var, mgf.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
        i01 i01Var2 = i01Var;
        i01Var2.Q = linearLayout;
        i01Var2.show();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(l8c.g6));
        hashSet.add(Integer.valueOf(l8c.t6));
        hashSet.add(Integer.valueOf(l8c.Y6));
        hashSet.add(Integer.valueOf(l8c.Z6));
        hashSet.add(Integer.valueOf(l8c.F6));
        hashSet.add(Integer.valueOf(l8c.E6));
        hashSet.add(Integer.valueOf(l8c.D6));
        hashSet.add(Integer.valueOf(l8c.qj));
        hashSet.add(Integer.valueOf(l8c.pj));
        hashSet.add(Integer.valueOf(l8c.oj));
        hashSet.add(Integer.valueOf(l8c.O7));
        hashSet.add(Integer.valueOf(l8c.N7));
        hashSet.add(Integer.valueOf(l8c.M7));
        hashSet.add(Integer.valueOf(l8c.L7));
        hashSet.add(Integer.valueOf(l8c.K7));
        hashSet.add(Integer.valueOf(l8c.J7));
        hashSet.add(Integer.valueOf(l8c.I7));
        hashSet.add(Integer.valueOf(l8c.D7));
        hashSet.add(Integer.valueOf(l8c.di));
        hashSet.add(Integer.valueOf(l8c.C6));
        hashSet.add(Integer.valueOf(l8c.c6));
        hashSet.add(Integer.valueOf(l8c.b8));
        hashSet.add(Integer.valueOf(l8c.ki));
        hashSet.add(Integer.valueOf(l8c.ei));
        hashSet.add(Integer.valueOf(l8c.ad));
        hashSet.add(Integer.valueOf(l8c.Z7));
    }

    @Override // l06
    public final void b0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        cn.g3(new gl1((org.telegram.ui.ActionBar.e) this, inputFile, inputFile2, videoSize, photoSize2, photoSize, d, str, (byte) 5));
    }

    public final void b2(Context context) {
        v4b v4bVar = this.simpleActionBar;
        if (v4bVar != null) {
            cn.F2(v4bVar);
        }
        e89 e89Var = new e89(this, context, this.D0);
        this.simpleActionBar = e89Var;
        e89Var.setTitlesAlpha(0.0f);
        if (!this.A5 && !this.M0 && this.M1 != 0 && this.P1 && !this.Q1) {
            this.simpleActionBar.setAlpha(0.0f);
        }
        this.simpleActionBar.setOccupyStatusBar(this.actionBar.getOccupyStatusBar());
        this.simpleActionBar.setMenuOverlayProvider(new si0(this, (byte) 5));
        boolean z = this.M0;
        v4b v4bVar2 = this.simpleActionBar;
        if (z) {
            v4bVar2.setBackButtonImage(R.drawable.outline_header_qr_24);
            this.simpleActionBar.setBackButtonContentDescription(xo6.M0(2131746061, null));
        } else {
            v4bVar2.setBackButtonImage(R.drawable.ic_ab_back);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new v49(this, (byte) 4));
        if (this.M0) {
            return;
        }
        View backButton = this.simpleActionBar.getBackButton();
        backButton.setOnLongClickListener(new u0(this, backButton, (byte) 9));
    }

    public final void b3(TLRPC.User user, String str, boolean z, boolean z2) {
        b4c.c(getParentActivity(), this.currentAccount, a(), user, str, z, z2, this.D0);
    }

    public final void b4() {
        Long l;
        if (this.f6 != null) {
            return;
        }
        oja[] ojaVarArr = new oja[1];
        Rect rect = cn.Q;
        kv1 kv1Var = this.f;
        if (kv1Var != null) {
            Drawable rightDrawable = kv1Var.getRightDrawable();
            kv1 kv1Var2 = this.f;
            if (rightDrawable == null) {
                rect.set(kv1Var2.getWidth() - 1, (this.f.getHeight() / 2) - 1, this.f.getWidth() + 1, (this.f.getHeight() / 2) + 1);
            } else {
                rect.set(kv1Var2.getRightDrawable().getBounds());
                rect.offset((int) ((this.f.getScaleX() - 1.0f) * rect.centerX()), 0);
                rect.offset((int) this.f.getX(), (int) this.f.getY());
            }
        }
        int i = this.f.getScaleX() < 1.5f ? 16 : 32;
        int M = (-(this.c0.getHeight() - rect.centerY())) - cn.M(i);
        float M2 = cn.M(324.0f);
        Point point = cn.q;
        int min = (int) Math.min(M2, point.x * 0.95f);
        int centerX = rect.centerX();
        int b = qhf.b(centerX - (min / 2), 0, point.x - min);
        y79 y79Var = new y79(this, this, getParentActivity(), Integer.valueOf(Math.max(0, centerX - b)), this.I2 == null ? 0 : 9, this.D0, i, ojaVarArr);
        TLRPC.User a2 = getMessagesController().a2(Long.valueOf(this.h1));
        if (a2 != null) {
            y79Var.setExpireDateHint(km3.g(a2.emoji_status));
        }
        Long l2 = this.I;
        if (l2 != null) {
            y79Var.setSelected(l2);
        } else {
            pn pnVar = this.J;
            if (pnVar != null) {
                Drawable drawable = pnVar.f[0];
                if (drawable instanceof rn) {
                    l = Long.valueOf(((rn) drawable).h());
                    y79Var.setSelected(l);
                }
            }
            l = null;
            y79Var.setSelected(l);
        }
        y79Var.setSaveState(3);
        y79Var.x(this.J, this.f);
        z79 z79Var = new z79(this, y79Var);
        this.f6 = z79Var;
        ojaVarArr[0] = z79Var;
        int[] iArr = new int[2];
        kv1 kv1Var3 = this.f;
        if (kv1Var3 != null) {
            kv1Var3.getLocationOnScreen(iArr);
        }
        ojaVarArr[0].showAsDropDown(this.fragmentView, b, M, 51);
        ojaVarArr[0].a();
    }

    @Override // q0b
    public final void c0() {
        int i;
        int i2;
        f79 f79Var = this.R;
        if (f79Var == null || this.r == null) {
            return;
        }
        int closestTab = f79Var.getClosestTab();
        int[] iArr = this.U.c;
        if (closestTab == 0) {
            if (iArr[7] <= 0 && iArr[6] <= 0) {
                int i3 = iArr[0];
                if (i3 <= 0) {
                    U3(xo6.M0(2131744962, null));
                    return;
                } else {
                    U3(xo6.G(i3, "Media", new Object[0]));
                    return;
                }
            }
            if (this.R.getPhotosVideosTypeFilter() == 1 || iArr[7] <= 0) {
                U3(xo6.G(iArr[6], "Photos", new Object[0]));
                return;
            }
            if (this.R.getPhotosVideosTypeFilter() == 2 || (i2 = iArr[6]) <= 0) {
                U3(xo6.G(iArr[7], "Videos", new Object[0]));
                return;
            }
            U3(xo6.G(i2, "Photos", new Object[0]) + ", " + xo6.G(iArr[7], "Videos", new Object[0]));
            return;
        }
        if (closestTab == 1) {
            int i4 = iArr[1];
            if (i4 <= 0) {
                U3(xo6.M0(2131750749, null));
                return;
            } else {
                U3(xo6.G(i4, "Files", new Object[0]));
                return;
            }
        }
        if (closestTab == 2) {
            int i5 = iArr[2];
            if (i5 <= 0) {
                U3(xo6.M0(2131742966, null));
                return;
            } else {
                U3(xo6.G(i5, "Voice", new Object[0]));
                return;
            }
        }
        if (closestTab == 3) {
            int i6 = iArr[3];
            if (i6 <= 0) {
                U3(xo6.M0(2131744964, null));
                return;
            } else {
                U3(xo6.G(i6, "Links", new Object[0]));
                return;
            }
        }
        if (closestTab == 4) {
            int i7 = iArr[4];
            if (i7 <= 0) {
                U3(xo6.M0(2131747950, null));
                return;
            } else {
                U3(xo6.G(i7, "MusicFiles", new Object[0]));
                return;
            }
        }
        if (closestTab == 5) {
            int i8 = iArr[5];
            if (i8 <= 0) {
                U3(xo6.M0(2131754875, null));
                return;
            } else {
                U3(xo6.G(i8, "GIFs", new Object[0]));
                return;
            }
        }
        if (closestTab == 6) {
            U3(xo6.G(this.z2.common_chats_count, "CommonGroups", new Object[0]));
            return;
        }
        if (closestTab == 7) {
            U3(this.r.getText());
            return;
        }
        if (closestTab == 8 || a2b.z0(closestTab)) {
            boolean z = this.v2;
            f79 f79Var2 = this.R;
            if (z) {
                U3(f79Var2.P(false));
                return;
            } else if (f79Var2.X(closestTab) > 0) {
                U3(xo6.G(this.R.X(closestTab), "ProfileStoriesCount", new Object[0]));
                return;
            } else {
                U3(xo6.M0(2131746186, null));
                return;
            }
        }
        if (closestTab == 13) {
            U3(this.R.P(true));
            return;
        }
        if (closestTab == 9) {
            U3(xo6.G(this.R.X(closestTab), "ProfileStoriesArchiveCount", new Object[0]));
            return;
        }
        if (closestTab == 10) {
            qp7 M0 = pq7.v1(this.currentAccount).M0(a());
            U3(xo6.G(M0 == null ? 0 : M0.b.size() + M0.c, this.v2 ? "Bots" : "Channels", new Object[0]));
            return;
        }
        if (closestTab != 12) {
            if (closestTab == 14) {
                dza dzaVar = this.R.O;
                U3(xo6.H(',', "ProfileGiftsCount", dzaVar != null ? dzaVar.getGiftsCount() : 0));
                return;
            } else {
                if (closestTab == 15) {
                    int i9 = iArr[8];
                    if (i9 <= 0) {
                        U3(xo6.M0(2131744956, null));
                        return;
                    } else {
                        U3(xo6.H(',', "ProfilePollsCount", i9));
                        return;
                    }
                }
                return;
            }
        }
        qba I1 = getMessagesController().I1();
        long a = a();
        ArrayList arrayList = I1.j;
        int i10 = 0;
        while (true) {
            if (i10 >= arrayList.size()) {
                i = 0;
                break;
            }
            pba pbaVar = (pba) arrayList.get(i10);
            if (pbaVar.a == a) {
                i = pbaVar.e;
                break;
            }
            i10++;
        }
        U3(xo6.G(Math.max(1, i), "SavedMessagesCount", new Object[0]));
    }

    public final /* synthetic */ void c3() {
        pq7.v1(this.currentAccount).j0(null);
        this.Y.I(0);
        this.Z.I(0);
    }

    public final void c4() {
        int i = 0;
        this.R.z0.setReordering(false);
        f79 f79Var = this.R;
        yza yzaVar = f79Var.z0;
        if (f79Var.k1 != null && yzaVar != null) {
            boolean p0 = f79Var.p0();
            ArrayList arrayList = new ArrayList();
            ArrayList<Integer> tabIds = yzaVar.getTabIds();
            int size = tabIds.size();
            while (i < size) {
                Integer num = tabIds.get(i);
                i++;
                TLRPC.ProfileTab Z = a2b.Z(num.intValue(), p0);
                if (Z != null) {
                    arrayList.add(Z);
                }
            }
        }
        this.R.S1(true);
        this.N5.animate().translationY(cn.M(69.0f)).setDuration(180L).setInterpolator(m93.h).withEndAction(new fj6(this, (byte) 18)).start();
        d61.b0(this).Q(R.raw.contact_check, 36, "Tab order changed.").j();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        if (this.R.A0()) {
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
        hx5 hx5Var;
        hx5 hx5Var2;
        LaunchActivity launchActivity;
        wx1 wx1Var;
        h64 h64Var;
        org.telegram.ui.ActionBar.e lastFragment = this.parentLayout.getLastFragment();
        if ((lastFragment instanceof yx1) && (wx1Var = ((yx1) lastFragment).Ma) != null && (h64Var = wx1Var.f) != null && (h64Var == null || h64Var.h() == null)) {
            this.D0 = lastFragment.getResourceProvider();
        }
        byte b = 5;
        p40 p40Var = new p40(this, context, this.D0, b);
        boolean z = true;
        p40Var.setForceSkipTouches(true);
        p40Var.setBackgroundColor(0);
        p40Var.K(this.B6 != null ? 553648127 : l8c.u0(l8c.Z7, this.D0), false);
        int i = l8c.p8;
        p40Var.L(l8c.u0(i, this.D0), false);
        p40Var.L(l8c.u0(i, this.D0), true);
        p40Var.setCastShadows(false);
        p40Var.setAddToContainer(false);
        p40Var.setClipContent(true);
        if (!this.M0 && (((hx5Var = this.parentLayout) == null || !((ActionBarLayout) hx5Var).b) && ((cn.S1() || this.inBubbleMode) && (!cn.S1() || this.inBubbleMode || (hx5Var2 = this.parentLayout) == null || (launchActivity = LaunchActivity.O1) == null || hx5Var2 != launchActivity.u0)))) {
            z = false;
        }
        p40Var.setOccupyStatusBar(z);
        if (!this.M0) {
            p40Var.setBackButtonDrawable(new ag0(false));
            p40Var.getBackButton().setTranslationX(cn.M(2.0f));
            ImageView backButton = p40Var.getBackButton();
            backButton.setOnLongClickListener(new u0(this, backButton, (byte) 8));
            return p40Var;
        }
        p40Var.setBackButtonDrawable(new ag0(false));
        p40Var.getBackButton().setTranslationX(cn.M(2.0f));
        p40Var.e.setContentDescription(xo6.M0(2131746061, null));
        p40Var.e.setImageResource(R.drawable.outline_header_qr_24);
        p40Var.e.setColorFilter(l8c.u0(i, this.D0), PorterDuff.Mode.SRC_IN);
        p40Var.e.setOnClickListener(new k69(this, b));
        return p40Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v246, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v251 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v4, types: [boolean, byte, int] */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r5v60 */
    /* JADX WARN: Type inference failed for: r5v61, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r5v66 */
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        int i;
        TLRPC.UserFull userFull;
        TLRPC.ChatFull chatFull;
        ?? r12;
        TLRPC.Document document;
        int i2;
        Object obj;
        Object obj2;
        ?? r5;
        int i3;
        TLRPC.UserFull userFull2;
        TLRPC.ChatParticipants chatParticipants;
        wx1 wx1Var;
        h64 h64Var;
        l8c.V(context);
        ?? r0 = 0;
        l8c.H(context, false);
        org.telegram.ui.ActionBar.e lastFragment = this.parentLayout.getLastFragment();
        if ((lastFragment instanceof yx1) && (wx1Var = ((yx1) lastFragment).Ma) != null && (h64Var = wx1Var.f) != null && (h64Var == null || h64Var.h() == null)) {
            this.D0 = lastFragment.getResourceProvider();
        }
        this.X1 = 0;
        this.Y1 = 1.0f;
        this.a2 = false;
        this.hasOwnBackground = true;
        this.T1 = r2();
        this.actionBar.setActionBarMenuOnItemClick(new k89(this, context));
        f79 f79Var = this.R;
        if (f79Var != null) {
            f79Var.R0();
        }
        long j = this.l1;
        if (j == 0) {
            j = this.h1;
            if (j == 0) {
                j = -this.i1;
            }
        }
        this.fragmentView = new m89(this, context);
        c6d c6dVar = new c6d(this.fragmentView);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        ko0 ko0Var = this.g7;
        ko0Var.e(c6dVar, viewGroup);
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        if (this.v1) {
            this.H5 = new FrameLayout(context);
            this.I5 = new FrameLayout[2];
            this.L5 = new f81[2];
            this.Z5 = new p89[2];
            int i4 = 0;
            for (int i5 = 2; i4 < i5; i5 = 2) {
                p89[] p89VarArr = this.Z5;
                p89 p89Var = new p89(context);
                p89VarArr[i4] = p89Var;
                io0 b = getBaseSimpleGlass().c.b(p89Var, new bo0(l8c.X5, this.D0));
                b.r(cn.M(8.0f));
                b.s(cn.M(22.0f));
                p89Var.setBackground(b);
                this.I5[i4] = new FrameLayout(context);
                this.L5[i4] = new f81(context, this.D0);
                this.L5[i4].setRoundRadius(cn.M(19.0f));
                this.L5[i4].setUseWrapContent(true);
                this.L5[i4].setPadding(cn.M(16.0f), r0, cn.M(16.0f), r0);
                if (i4 == 0) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
                    this.J5 = spannableStringBuilder;
                    spannableStringBuilder.setSpan(new pr2(R.drawable.filled_premium_camera), r0, 1, 33);
                    this.J5.append((CharSequence) "  ").append((CharSequence) xo6.L0(2131744259));
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("c");
                    this.K5 = spannableStringBuilder2;
                    spannableStringBuilder2.setSpan(new pr2(R.drawable.filled_add_album), r0, 1, 33);
                    this.K5.append((CharSequence) "  ").append((CharSequence) xo6.L0(2131744254));
                    this.L5[i4].h(this.J5, r0);
                } else {
                    this.L5[i4].h(xo6.L0(2131743933), r0);
                }
                p89Var.setOnClickListener(new v0(this, i4, (byte) 21));
                anf.b(p89Var, 0.02f, 1.2f);
                this.L5[i4].setStateListAnimator(null);
                p89Var.addView(this.L5[i4], mgf.e(-2, -1, 17));
                this.I5[i4].addView(p89Var, mgf.e(-2, 60, 1));
                this.H5.addView(this.I5[i4], mgf.e(-1, -1, 87));
                if (i4 == 1 || !getMessagesController().p5()) {
                    M3(this.I5[i4], 1.0f);
                }
                i4++;
                r0 = 0;
            }
        }
        TLRPC.ChatFull chatFull2 = this.y2;
        ArrayList arrayList = (chatFull2 == null || (chatParticipants = chatFull2.participants) == null || chatParticipants.participants.size() <= 5) ? null : this.G2;
        if (this.A1) {
            i = 6;
        } else if (!this.w1 || (((userFull = this.z2) == null || userFull.stargifts_count <= 0) && ((chatFull = this.y2) == null || chatFull.stargifts_count <= 0))) {
            i = this.u1 ? 10 : arrayList != null ? 7 : -1;
        } else {
            this.z1 = true;
            i = 14;
        }
        b2(context);
        long j2 = j;
        s1b s1bVar = this.U;
        TLRPC.UserFull userFull3 = this.z2;
        f79 f79Var2 = new f79(this, context, j2, s1bVar, userFull3 != null ? userFull3.common_chats_count : 0, this.G2, this.y2, userFull3, i, this.B1, this, this, this.D0, getBaseSimpleGlass().c);
        this.R = f79Var2;
        f79Var2.setLayoutParams(new hp9(-1, -1));
        byte b2 = 4;
        byte b3 = 3;
        if (this.h1 == 0 || this.u0 == null || this.v1) {
            this.f0 = new lc9(context);
            u99 u99Var = new u99(context);
            this.g0 = u99Var;
            this.f0.setTrailingView(u99Var);
            ba9 ba9Var = this.a6;
            if (ba9Var != null) {
                this.f0.setGlassFactory(ba9Var.c);
            }
            this.g0.setOnClickListener(new k69(this, b3));
            this.f0.setColor(this.B6);
            TLRPC.UserFull userFull4 = this.z2;
            if (userFull4 != null && (document = userFull4.saved_music) != null) {
                this.f0.setMusicDocument(document);
            }
            this.f0.setOnClickListener(new k69(this, b2));
            this.d0 = new f69(context, cn.M(74.0f));
            K3();
            r12 = 0;
            y4(false);
            this.d0.setOnActionClickListener(new g69(this, b2));
        } else {
            r12 = 0;
        }
        b5b E = this.simpleActionBar.E();
        if (this.h1 == getUserConfig().n && !this.v1 && j03.r(this.currentAccount).v(7) == null) {
            j03.r(this.currentAccount).C();
        }
        byte b4 = 20;
        if (this.u0 != null && !this.v1) {
            c5b a = E.a(32, R.drawable.outline_header_search);
            a.M();
            a.K(new j40(this, b4));
            this.X0 = a;
            a.setContentDescription(xo6.L0(2131745318));
            this.X0.setSearchFieldHint(xo6.L0(2131745318));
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
        c5b a2 = E.a(16, R.drawable.profile_video);
        this.U0 = a2;
        a2.setContentDescription(xo6.L0(2131743057));
        if (this.i1 != 0) {
            this.T0 = E.a(15, R.drawable.msg_voicechat2);
            boolean W = hh2.W(this.I2);
            c5b c5bVar = this.T0;
            if (W) {
                c5bVar.setContentDescription(xo6.L0(2131742889));
            } else {
                c5bVar.setContentDescription(xo6.L0(2131742748));
            }
        } else {
            c5b a3 = E.a(15, R.drawable.call);
            this.T0 = a3;
            a3.setContentDescription(xo6.L0(2131752577));
        }
        if (this.v1) {
            c5b a4 = E.a(41, R.drawable.group_edit_profile);
            this.V0 = a4;
            a4.setContentDescription(xo6.L0(2131751258));
        } else {
            c5b a5 = E.a(12, R.drawable.group_edit_profile);
            this.V0 = a5;
            a5.setContentDescription(xo6.L0(2131751258));
        }
        c5b a6 = E.a(10, R.drawable.ic_ab_other);
        this.W0 = a6;
        a6.setSubMenuDelegate(new g79(this));
        ImageView imageView = new ImageView(context);
        this.b1 = imageView;
        n9c.s(imageView, l8c.p8, this.D0, PorterDuff.Mode.MULTIPLY);
        cn.U3(0.8f, this.b1, r12, r12);
        this.b1.setImageResource(R.drawable.msg_mini_autodelete_timer);
        this.W0.addView(this.b1, mgf.d(12, 12.0f, 19, 8.0f, 2.0f, 0.0f, 0.0f));
        this.W0.setContentDescription(xo6.L0(2131754834));
        this.W0.L(ko0Var, fie.h(this.resourceProvider));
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
        this.d = new e99(this, context);
        this.e = new q99(this, context);
        le0 le0Var = new le0();
        this.t0 = le0Var;
        le0Var.p = 2.3809524f;
        le0Var.l = true;
        this.fragmentView.setWillNotDraw(r12);
        m89 m89Var = (m89) this.fragmentView;
        this.B5 = m89Var;
        m89Var.setClipChildren(r12);
        h79 h79Var = new h79(this, context, this.D0);
        this.a = h79Var;
        h79Var.setLegacySections(r12);
        this.a.z1();
        h79 h79Var2 = this.a;
        h79Var2.getClass();
        h79Var2.setSectionsOverscanTop(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + cn.m);
        this.a.setVerticalScrollBarEnabled(r12);
        p4d p4dVar = new p4d(this.a, (ViewGroup) this.fragmentView, new uo5(this, (byte) 1));
        p4dVar.h = true;
        i79 i79Var = new i79(this);
        this.a.setItemAnimator(i79Var);
        i79Var.e = (short) 320;
        i79Var.d = (short) 320;
        i79Var.c = (short) 320;
        i79Var.m = r12;
        i79Var.C = r12;
        m93 m93Var = m93.h;
        i79Var.o(m93Var);
        this.a.setClipToPadding(r12);
        this.a.setClipChildren(r12);
        this.a.setHideIfEmpty(r12);
        j79 j79Var = new j79(this);
        this.c = j79Var;
        j79Var.i1(1);
        j79 j79Var2 = this.c;
        j79Var2.r = r12;
        this.a.setLayoutManager(j79Var2);
        this.a.setGlowColor(r12);
        this.a.setAdapter(this.d);
        frameLayout.addView(this.a, mgf.e(-1, -1, 51));
        byte b5 = 1;
        this.a.setOnItemClickListener(new mv0((Object) this, (Object) context, j2, (byte) 6));
        this.a.setOnItemLongClickListener(new m79(this, context));
        if (this.u1 || this.w1 || this.A1) {
            C4();
            N();
            this.H6 = true;
            this.F6 = this.V4;
            this.G6 = r12;
        }
        if (this.X0 != null) {
            uo9 uo9Var = new uo9(context);
            this.b = uo9Var;
            uo9Var.setVerticalScrollBarEnabled(r12);
            this.b.setLayoutManager(new di6(1, r12));
            n9c.H(this.b, l8c.Y7, this.D0);
            this.b.setAdapter(this.e);
            this.b.setItemAnimator(null);
            this.b.setVisibility(8);
            this.b.setLayoutAnimation(null);
            n9c.h(l8c.X5, this.D0, this.b);
            frameLayout.addView(this.b, mgf.e(-1, -1, 51));
            this.b.setOnItemClickListener(new ep4(this, (byte) 28));
            this.b.setOnItemLongClickListener(new g69(this, (byte) 5));
            this.b.setOnScrollListener(new n79(this, r12));
            this.b.x1(1, true);
            omb ombVar = new omb(context);
            this.S = ombVar;
            ombVar.setAnimateLayoutChange(true);
            this.S.e.setVisibility(8);
            this.S.setVisibility(8);
            frameLayout.addView(this.S);
            this.e.H();
        }
        if (this.H1 != 0) {
            TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(this.H1));
            if (this.K2 == null) {
                TLMethod_channels_getParticipant tLMethod_channels_getParticipant = new TLMethod_channels_getParticipant();
                tLMethod_channels_getParticipant.channel = pq7.j1(N0);
                obj2 = obj;
                tLMethod_channels_getParticipant.participant = getMessagesController().m1(this.h1);
                getConnectionsManager().sendRequest(tLMethod_channels_getParticipant, new r69(this, (byte) 4));
            } else {
                obj2 = obj;
            }
            b6 b6Var = new b6(context, (byte) 29);
            b6Var.setWillNotDraw(r12);
            b6Var.setPadding(r12, r12, r12, cn.n);
            frameLayout.addView(b6Var, mgf.a(-1.0f, (cn.n / cn.p) + 51.0f, 83));
            b6Var.setOnClickListener(new s69(this, N0, b5));
            TextView textView = new TextView(context);
            n9c.X(textView, l8c.j7, this.D0);
            textView.setTextSize(1, 15.0f);
            textView.setGravity(17);
            textView.setTypeface(cn.o());
            textView.setText(xo6.L0(2131753682));
            b6Var.addView(textView, mgf.d(-2, -2.0f, 17, 0.0f, 1.0f, 0.0f, 0.0f));
            this.a.setPadding(r12, r2(), r12, cn.M(48.0f));
            this.a.setBottomGlowOffset(cn.M(48.0f));
        } else {
            obj2 = obj;
            this.a.setPadding(r12, r2(), r12, r12);
        }
        t99 t99Var = new t99(this, context);
        this.g1 = t99Var;
        t99Var.a(this.B6, r12);
        this.g1.setBackgroundColor(getThemedColor(l8c.U6));
        frameLayout.addView(this.g1);
        ap apVar = new ap(context);
        this.h0 = apVar;
        apVar.setPivotX(cn.M(30.0f));
        this.h0.setPivotY(cn.M(30.0f));
        this.b0 = new if6((byte) 16, context, this);
        this.c0 = new wga((byte) 24, context, (Object) this);
        ImageReceiver imageReceiver = new ImageReceiver(this.c0);
        this.G5 = imageReceiver;
        imageReceiver.p0(cn.M(11.0f));
        cn.U3(1.0f, this.c0, true, r12);
        this.c0.setClipChildren(r12);
        frameLayout.addView(this.c0, mgf.d(-1, -1.0f, 8388611, 0.0f, 0.0f, 0.0f, 0.0f));
        this.b0.setPivotX(0.0f);
        this.b0.setPivotY(0.0f);
        zb9 zb9Var = new zb9(context);
        this.x0 = zb9Var;
        zb9Var.setClipChildren(r12);
        this.b0.setClipChildren(r12);
        this.x0.addView(this.b0, mgf.e(100, 100, 51));
        this.c0.addView(this.x0, mgf.c(-1.0f, -1));
        q79 q79Var = new q79(context);
        this.i0 = q79Var;
        q79Var.v(k2());
        this.i0.getImageReceiver().A0 = true;
        this.i0.setRoundRadiusForExpand(C2());
        this.i0.setPivotX(0.0f);
        this.i0.setPivotY(0.0f);
        this.b0.addView(this.i0, mgf.c(-1.0f, -1));
        this.i0.setOnClickListener(new k69(this, (byte) 10));
        this.i0.setHasStories(j3());
        this.i0.setOnLongClickListener(new av(this, (byte) 12));
        io5 io5Var = new io5(this, context);
        this.k0 = io5Var;
        io5Var.setSize(cn.M(26.0f));
        this.k0.setProgressColor(-1);
        this.k0.setNoProgress(r12);
        this.b0.addView(this.k0, mgf.c(-1.0f, -1));
        ImageView imageView2 = new ImageView(context);
        this.l0 = imageView2;
        imageView2.setPadding(cn.M(10.0f), cn.M(10.0f), cn.M(5.0f), cn.M(5.0f));
        ImageView imageView3 = this.l0;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType);
        this.l0.setAlpha(0.0f);
        this.l0.setScaleX(0.85f);
        this.l0.setScaleY(0.85f);
        ImageView imageView4 = this.l0;
        rdc rdcVar = new rdc(context, null);
        this.p0 = rdcVar;
        imageView4.setImageDrawable(rdcVar);
        this.l0.setTranslationY(-1.0f);
        frameLayout.addView(this.l0, mgf.e(34, 34, 51));
        ImageView imageView5 = new ImageView(context);
        this.m0 = imageView5;
        imageView5.setScaleType(scaleType);
        this.m0.setAlpha(0.0f);
        this.m0.setImageDrawable(new un0());
        frameLayout.addView(this.m0, mgf.e(16, 16, 51));
        ImageView imageView6 = new ImageView(context);
        this.n0 = imageView6;
        imageView6.setImageResource(R.drawable.star_small_outline);
        n9c.s(this.n0, l8c.m8, this.D0, PorterDuff.Mode.SRC_IN);
        this.n0.setAlpha(0.0f);
        this.n0.setScaleY(0.0f);
        this.n0.setScaleX(0.0f);
        frameLayout.addView(this.n0, mgf.e(20, 20, 51));
        ImageView imageView7 = new ImageView(context);
        this.o0 = imageView7;
        imageView7.setImageResource(R.drawable.star_small_inner);
        this.o0.setAlpha(0.0f);
        this.o0.setScaleY(0.0f);
        this.o0.setScaleX(0.0f);
        frameLayout.addView(this.o0, mgf.e(20, 20, 51));
        E4();
        Z3(r12, r12);
        r79 r79Var = this.r0;
        if (r79Var != null) {
            r79Var.K();
        }
        ha9 ha9Var = this.q0;
        if (ha9Var != null) {
            ha9Var.c();
        }
        this.Q = new g99(this, context);
        ha9 ha9Var2 = new ha9(context);
        this.q0 = ha9Var2;
        ha9Var2.setSize(k2());
        long j3 = this.h1;
        if (j3 == 0) {
            j3 = -this.i1;
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        h79 h79Var3 = this.a;
        q79 q79Var2 = this.i0;
        getClassGuid();
        this.r0 = new r79(this, context, j3, aVar, h79Var3, q79Var2, this.Q, this.q0);
        if (this.h1 != getUserConfig().n && (userFull2 = this.z2) != null) {
            this.C5 = userFull2.profile_photo == null ? 0.0f : 1.0f;
        }
        if (!this.t1) {
            this.r0.setChatInfo(this.y2);
        }
        this.c0.addView(this.r0);
        this.c0.addView(this.q0, mgf.c(138.0f, -1));
        this.c0.addView(this.Q);
        f69 f69Var = this.d0;
        if (f69Var != null) {
            this.c0.addView(f69Var, mgf.c(-1.0f, -1));
        }
        lc9 lc9Var = this.f0;
        if (lc9Var != null) {
            this.c0.addView(lc9Var, mgf.c(-1.0f, -1));
            this.c0.addView(this.g0, mgf.c(-1.0f, -1));
        }
        this.i0.setAvatarsViewPager(this.r0);
        i99 i99Var = new i99(this, context);
        this.s0 = i99Var;
        this.c0.addView(i99Var, mgf.c(-1.0f, -1));
        frameLayout.addView(this.actionBar);
        kv1 kv1Var = new kv1((byte) 3, context, this);
        this.f = kv1Var;
        kv1Var.setTextColor(getThemedColor(l8c.ei));
        this.f.setPadding(0, cn.M(6.0f), 0, cn.M(4.0f));
        this.f.setTextSizePx(cn.M(17.5f));
        this.f.setGravity(3);
        this.f.setTypeface(cn.o());
        this.f.setLeftDrawableTopPadding(-cn.M(1.3f));
        this.f.setPivotX(0.0f);
        this.f.setPivotY(0.0f);
        this.f.setScrollNonFitText(true);
        this.f.setFocusable(true);
        this.f.setEllipsizeByGradient(true);
        this.c0.addView(this.f, mgf.d(-2, -2.0f, 51, 109.0f, -6.0f, 0.0f, 0.0f));
        s79 s79Var = new s79(this, context);
        this.r = s79Var;
        s79Var.setEllipsizeByGradient(true);
        this.r.setTextColor(N1(getThemedColor(l8c.v8), null));
        this.r.setTextSizePx(cn.M(13.5f));
        this.r.setGravity(3);
        this.r.setPivotX(cn.M(8.0f));
        this.r.setPivotY(cn.M(8.0f));
        this.r.setPadding(cn.M(4.0f), cn.M(2.0f), cn.M(4.0f), cn.M(2.0f));
        this.r.setFocusable(true);
        this.c0.addView(this.r, mgf.d(-2, -2.0f, 51, 105.0f, -2.0f, 4.0f, 0.0f));
        V1();
        this.c0.addView(this.h0);
        yeb yebVar = new yeb(context);
        this.W = yebVar;
        yebVar.setLayoutParams(mgf.d(32, 32.0f, 3, 103.0f, -2.0f, 0.0f, 0.0f));
        this.W.setResourcesProvider(this.D0);
        W1();
        this.W.setDelegate(new g69(this, (byte) 8));
        this.W.setOnClickListener(new k69(this, (byte) 11));
        TLRPC.UserFull userFull5 = this.z2;
        if (userFull5 != null) {
            this.W.set(userFull5.stars_rating);
        }
        this.c0.addView(this.W);
        this.y0 = new t79(this, context, this.currentAccount, a(), this.t1, this.b0, this.i0, this.D0, context);
        F4(false);
        TLRPC.UserFull userFull6 = this.z2;
        if (userFull6 != null) {
            this.y0.setStories(userFull6.stories);
        } else {
            TLRPC.ChatFull chatFull3 = this.y2;
            if (chatFull3 != null) {
                this.y0.setStories(chatFull3.stories);
            }
        }
        q79 q79Var3 = this.i0;
        if (q79Var3 != null) {
            q79Var3.setHasStories(j3());
        }
        this.c0.addView(this.y0, mgf.c(-1.0f, -1));
        vb9 vb9Var = new vb9(context, this.currentAccount, a(), this.b0, this.i0);
        this.z0 = vb9Var;
        vb9Var.setBubbles(this.P5);
        this.z0.setClubColor(new b79(this, (byte) 0));
        this.z0.setLensBackground(new g69(this, (byte) 12));
        this.c0.addView(this.z0, 0, mgf.c(-1.0f, -1));
        View frontLayer = this.z0.getFrontLayer();
        if (frontLayer != null) {
            wga wgaVar = this.c0;
            r5 = 1;
            wgaVar.addView(frontLayer, wgaVar.indexOfChild(this.x0) + 1, mgf.c(-1.0f, -1));
        } else {
            r5 = 1;
        }
        B4(r5);
        yj9 yj9Var = new yj9(context);
        this.s = yj9Var;
        if (this.d0 != null) {
            yj9Var.setVisibility(8);
        }
        K4();
        if (this.h1 == 0) {
            this.s.setImageResource(R.drawable.profile_discuss);
            this.s.setContentDescription(xo6.L0(2131742998));
        } else if (this.u0 != null) {
            this.Y = new vj9(R.raw.camera_outline, cn.M(56.0f), cn.M(56.0f), false, null);
            this.Z = new vj9(R.raw.camera_outline, cn.M(42.0f), cn.M(42.0f), false, null);
            f69 f69Var2 = this.d0;
            if (f69Var2 != null) {
                f69Var2.e();
                this.d0.a();
                this.d0.b();
                this.d0.c();
                f69 f69Var3 = this.d0;
                if (f69Var3.J) {
                    f69Var3.J = false;
                    f69Var3.d();
                }
            } else {
                this.s.setAnimation(this.Y);
                this.s.setContentDescription(xo6.L0(2131754901));
                this.s.setPadding(cn.M(2.0f), 0, 0, cn.M(2.0f));
            }
        } else {
            f69 f69Var4 = this.d0;
            if (f69Var4 != 0) {
                f69Var4.o(0, r5);
            }
            this.s.setImageResource(R.drawable.profile_newmsg);
            this.s.setContentDescription(xo6.L0(2131754814));
        }
        this.s.setScaleType(scaleType);
        frameLayout.addView(this.s, mgf.d(60, 60.0f, 53, 0.0f, 0.0f, 16.0f, 0.0f));
        this.s.setOnClickListener(new k69(this, (byte) 0));
        k3(false);
        if (i2 != -1 && obj2 != null) {
            this.s.setTag(0);
            this.s.setScaleX(0.2f);
            this.s.setScaleY(0.2f);
            this.s.setAlpha(0.0f);
        }
        this.a.setOnScrollListener(new n79(this, r5));
        UndoView undoView = new UndoView(context, null, false, this.D0);
        this.P = undoView;
        frameLayout.addView(undoView, mgf.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        byte b6 = 2;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.n2 = ofFloat;
        byte b7 = 0;
        ofFloat.addUpdateListener(new l69(this, b7));
        this.n2.setInterpolator(m93Var);
        this.n2.addListener(new u79(this, b7));
        C4();
        c0();
        ws5 ws5Var = new ws5(getContext(), 3);
        ws5Var.r(r5);
        ws5Var.h = cn.M(310.0f);
        ws5Var.d = 2300L;
        ws5Var.a0 = r5;
        ws5Var.e = r5;
        ws5Var.o(11.0f, 6.0f, 11.0f, 7.0f);
        ws5Var.y0 = cn.M(4.0f);
        this.a0 = ws5Var;
        ws5Var.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
        this.a0.l(getBaseSimpleGlass().c, null);
        frameLayout.addView(this.a0, mgf.e(-1, j38.f2, 55));
        this.R.setForwardRestrictedHint(this.a0);
        w79 w79Var = new w79(this, (ViewGroup) getParentActivity().getWindow().getDecorView(), frameLayout);
        this.h5 = w79Var;
        w79Var.E = new r39(this, (byte) r5);
        this.r0.setPinchToZoomHelper(this.h5);
        this.B0.setAlpha(0);
        this.C0.setColor(getThemedColor(l8c.c6));
        H4();
        x79 x79Var = new x79((byte) 0, context, this);
        this.X = x79Var;
        int i6 = l8c.X5;
        x79Var.setForeground(new ColorDrawable(or2.p(getThemedColor(i6), 100)));
        this.X.setFocusable(false);
        this.X.setImportantForAccessibility(2);
        this.X.setOnClickListener(new k69(this, r5));
        this.X.setVisibility(8);
        this.X.setFitsSystemWindows(r5);
        this.B5.addView(this.X, mgf.c(-1.0f, -1));
        a2();
        if (this.v1) {
            i3 = 87;
            this.B5.addView(this.H5, mgf.e(-1, 60, 87));
        } else {
            i3 = 87;
        }
        f69 f69Var5 = this.d0;
        if (f69Var5 != null && f69Var5.k()) {
            this.S0 = new ImageView(context);
            this.S0.setScaleType(scaleType);
            this.S0.setImageResource(R.drawable.call);
            this.S0.setVisibility(8);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(cn.M(48.0f), org.telegram.ui.ActionBar.a.getCurrentActionBarHeight());
            layoutParams.topMargin = this.actionBar.getOccupyStatusBar() ? cn.m : 0;
            layoutParams.setMarginEnd(layoutParams.width);
            layoutParams.gravity = 8388613;
            frameLayout.addView(this.S0, layoutParams);
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.N5 = frameLayout2;
        n9c.h(i6, this.D0, frameLayout2);
        View view = new View(context);
        n9c.h(l8c.X6, this.D0, view);
        this.N5.addView(view, mgf.d(-1, 1.0f / cn.p, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.O5 = new f81(context, this.D0);
        this.O5.h(xo6.L0(2131745505), false);
        this.N5.addView(this.O5, mgf.d(-1, 48.0f, j38.D1, 10.0f, (1.0f / cn.p) + 10.0f, 10.0f, 10.0f));
        this.O5.setOnClickListener(new k69(this, b6));
        this.N5.setVisibility(8);
        this.N5.setTranslationY(cn.M(69.0f));
        this.B5.addView(this.N5, mgf.e(-1, -2, i3));
        this.h7 = new yi0(this, p4dVar, (byte) 8);
        Y3();
        View view2 = this.fragmentView;
        g69 g69Var = new g69(this, (byte) 3);
        WeakHashMap weakHashMap = m4d.a;
        e4d.i(view2, g69Var);
        return this.fragmentView;
    }

    @Override // q0b
    public final uo9 d() {
        return this.a;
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
        ofFloat.addUpdateListener(new l69(this, (byte) 3));
        this.E6.playTogether(arrayList);
        this.E6.setDuration(z ? 150L : 220L);
        if (!z) {
            this.E6.addListener(new u79(this, (byte) 6));
        }
        this.E6.start();
    }

    public final void d3(TLRPC.User user) {
        if (this.d4 >= 0) {
            if (this.V4 == -1) {
                C4();
                this.d.f();
            } else {
                w4(false, false);
            }
        }
        if (this.V4 == -1) {
            if (this.r2 || cn.S1()) {
                this.a.setPadding(0, r2(), 0, 0);
                this.n2.cancel();
                float[] fArr = this.q2;
                fArr[0] = 1.0f;
                fArr[1] = 0.0f;
                L3(1.0f);
                this.T1 = r2();
            } else {
                int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? cn.m : 0);
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.a.getMeasuredWidth(), TLObject.FLAG_30);
                int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(this.a.getMeasuredHeight(), 0);
                int i = 0;
                int i2 = 0;
                while (true) {
                    e99 e99Var = this.d;
                    if (i >= e99Var.e.R2) {
                        break;
                    }
                    vp9 a = e99Var.a(null, e99Var.d(i));
                    View view = a.a;
                    this.d.t(a, i);
                    view.measure(makeMeasureSpec, makeMeasureSpec2);
                    i2 += view.getMeasuredHeight();
                    i++;
                }
                int max = Math.max(0, this.fragmentView.getMeasuredHeight() - ((r2() + i2) + currentActionBarHeight));
                h79 h79Var = this.a;
                h79Var.setPadding(0, h79Var.getPaddingTop(), 0, max);
            }
        }
        this.P.m(this.l1, user, 8);
    }

    public final void d4() {
        if (!this.t2) {
            s79 s79Var = this.r;
            if (s79Var != null) {
                Object tag = s79Var.getTag();
                boolean z = tag instanceof Integer;
                s79 s79Var2 = this.r;
                if (z) {
                    s79Var2.setTextColor(N1(l8c.u0(((Integer) tag).intValue(), this.D0), Boolean.valueOf(this.N0[0])));
                } else {
                    s79Var2.setTextColor(N1(l8c.u0(l8c.v8, this.D0), Boolean.TRUE));
                }
            }
            Drawable drawable = this.x;
            if (drawable != null) {
                drawable.setColorFilter(this.B6 != null ? -1 : l8c.u0(l8c.ad, this.D0), PorterDuff.Mode.MULTIPLY);
            }
            cca ccaVar = this.O;
            if (ccaVar != null) {
                ccaVar.b(l8c.u0(l8c.b8, this.D0));
            }
            kv1 kv1Var = this.f;
            if (kv1Var != null) {
                kv1Var.setTextColor(l8c.u0(l8c.ei, this.D0));
            }
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null) {
                aVar.L(this.B6 == null ? l8c.u0(l8c.p8, this.D0) : -1, false);
                this.actionBar.K(this.B6 != null ? 553648127 : l8c.u0(l8c.Z7, this.D0), false);
            }
        }
        j4();
        J4();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatParticipant chatParticipant;
        e99 e99Var;
        hx5 hx5Var;
        TLRPC.ChatFull chatFull;
        TLRPC.User a2;
        TLRPC.ChatFull chatFull2;
        TLRPC.ChatFull chatFull3;
        TLRPC.Chat chat;
        h79 h79Var;
        h79 h79Var2;
        eo9 eo9Var;
        byte b = 21;
        if (i == j38.K5 || i == j38.v3) {
            if (hh2.R(pq7.v1(this.currentAccount).N0(Long.valueOf(this.i1)))) {
                getMessagesController().R1().j(a(), new ap0(b), false, this.D0);
                return;
            }
            return;
        }
        int i3 = 0;
        r8 = false;
        boolean z = false;
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = pq7.A5;
            Object[] objArr2 = ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0 && (intValue & TLObject.FLAG_19) == 0) ? false : true;
            if (this.h1 != 0) {
                if (objArr2 != false) {
                    B4(true);
                }
                if ((intValue & 1024) == 0 || (h79Var2 = this.a) == null || (eo9Var = (eo9) h79Var2.O(this.K3, false)) == null) {
                    return;
                }
                this.d.t(eo9Var, this.K3);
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
                if (!objArr2 == true || (h79Var = this.a) == null) {
                    return;
                }
                int childCount = h79Var.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt = this.a.getChildAt(i6);
                    if (childAt instanceof ewc) {
                        ((ewc) childAt).i(intValue);
                    }
                }
                return;
            }
            return;
        }
        if (i == j38.i1) {
            Long l = (Long) objArr[0];
            if (this.y2 == null || (chat = this.I2) == null || chat.id != l.longValue()) {
                return;
            }
            this.y2.online_count = ((Integer) objArr[1]).intValue();
            z4(true);
            B4(false);
            return;
        }
        if (i == j38.N || i == j38.d1) {
            Y1(true);
            return;
        }
        if (i == j38.c0) {
            if (this.m1) {
                cn.g3(new l49(this, objArr, (byte) 13));
                return;
            }
            return;
        }
        if (i == j38.a0) {
            TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) objArr[0];
            TLRPC.EncryptedChat encryptedChat2 = this.H2;
            if (encryptedChat2 == null || encryptedChat.id != encryptedChat2.id) {
                return;
            }
            this.H2 = encryptedChat;
            w4(false, false);
            da4 da4Var = this.b2;
            if (da4Var != null) {
                da4Var.j();
                return;
            }
            return;
        }
        if (i == j38.i0) {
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
        if (i == j38.x2) {
            Long l2 = (Long) objArr[0];
            if (this.I2 != null) {
                long longValue = l2.longValue();
                TLRPC.Chat chat2 = this.I2;
                if (longValue == chat2.id && hh2.w(14, chat2)) {
                    TLRPC.ChatFull O0 = pq7.v1(this.currentAccount).O0(l2.longValue());
                    if (O0 != null) {
                        TLRPC.ChatFull chatFull4 = this.y2;
                        if (chatFull4 != null) {
                            O0.participants = chatFull4.participants;
                        }
                        this.y2 = O0;
                    }
                    f79 f79Var = this.R;
                    if (f79Var != null) {
                        f79Var.setChatInfo(this.y2);
                    }
                    TLRPC.ChatFull chatFull5 = this.y2;
                    if (chatFull5 != null) {
                        TLRPC.InputGroupCall inputGroupCall = chatFull5.call;
                        boolean z4 = this.s1;
                        if (inputGroupCall != null ? z4 : !z4) {
                            Y1(false);
                        }
                    }
                    t79 t79Var = this.y0;
                    if (t79Var != null && (chatFull3 = this.y2) != null) {
                        t79Var.setStories(chatFull3.stories);
                    }
                    vb9 vb9Var = this.z0;
                    if (vb9Var != null) {
                        vb9Var.c();
                    }
                    q79 q79Var = this.i0;
                    if (q79Var != null) {
                        q79Var.setHasStories(j3());
                    }
                    if (l2.longValue() != 0) {
                        boolean z5 = g41.a;
                        r7 = (getMessagesController().S3() || (chatFull2 = this.y2) == null || !chatFull2.stargifts_available) ? false : true;
                        this.W0.Q(38, r7);
                        f69 f69Var = this.d0;
                        if (f69Var != null) {
                            f69Var.o(3, r7);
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
        if (i == j38.V) {
            TLRPC.ChatFull chatFull6 = (TLRPC.ChatFull) objArr[0];
            if (this.h1 != 0 && (a2 = getMessagesController().a2(Long.valueOf(this.h1))) != null && chatFull6.id == a2.linked_community_id) {
                w4(true, false);
            }
            TLRPC.Chat chat3 = this.I2;
            if (chat3 != null && chatFull6.id == chat3.linked_community_id) {
                w4(true, false);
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
                        getMediaDataController().g0(0, this.classGuid, this.p1, this.j1, true);
                    }
                }
                h2();
                r79 r79Var = this.r0;
                if (r79Var != null && !this.t1) {
                    r79Var.setChatInfo(this.y2);
                }
                w4(true, false);
                TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(this.i1));
                if (N0 != null) {
                    this.I2 = N0;
                    Y1(true);
                }
                da4 da4Var2 = this.b2;
                if (da4Var2 != null) {
                    da4Var2.j();
                }
                if (this.I2.megagroup && (objArr3 != false || !booleanValue)) {
                    n2(true);
                }
                f4();
                H4();
                t79 t79Var2 = this.y0;
                if (t79Var2 != null && (chatFull = this.y2) != null) {
                    t79Var2.setStories(chatFull.stories);
                }
                vb9 vb9Var2 = this.z0;
                if (vb9Var2 != null) {
                    vb9Var2.c();
                }
                q79 q79Var2 = this.i0;
                if (q79Var2 != null) {
                    q79Var2.setHasStories(j3());
                }
                f79 f79Var2 = this.R;
                if (f79Var2 != null) {
                    f79Var2.setChatInfo(this.y2);
                    return;
                }
                return;
            }
            return;
        }
        if (i == j38.s) {
            removeSelfFromStack(true);
            return;
        }
        if (i == j38.u) {
            long longValue2 = ((Long) objArr[0]).longValue();
            boolean booleanValue2 = ((Boolean) objArr[1]).booleanValue();
            if (longValue2 == a() && (hx5Var = this.parentLayout) != null && hx5Var.getFragmentStack().contains(this)) {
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
        if (i == j38.F0) {
            TL_bots.BotInfo botInfo = (TL_bots.BotInfo) objArr[0];
            if (botInfo.user_id == this.h1) {
                this.J2 = botInfo;
                w4(false, false);
                return;
            }
            return;
        }
        byte b2 = 20;
        if (i == j38.G0) {
            if (((Long) objArr[0]).longValue() == this.h1) {
                TLRPC.UserFull userFull = (TLRPC.UserFull) objArr[1];
                this.z2 = userFull;
                yeb yebVar = this.W;
                if (yebVar != null) {
                    yebVar.set(userFull.stars_rating);
                }
                t79 t79Var3 = this.y0;
                if (t79Var3 != null) {
                    t79Var3.setStories(this.z2.stories);
                }
                vb9 vb9Var3 = this.z0;
                if (vb9Var3 != null) {
                    vb9Var3.c();
                }
                q79 q79Var3 = this.i0;
                if (q79Var3 != null) {
                    q79Var3.setHasStories(j3());
                }
                f79 f79Var3 = this.R;
                if (f79Var3 != null) {
                    f79Var3.setUserInfo(this.z2);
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
                    f79 f79Var4 = this.R;
                    if (f79Var4 != null) {
                        f79Var4.setCommonGroupsCount(this.z2.common_chats_count);
                        c0();
                        s1b s1bVar = this.U;
                        if (s1bVar == null || s1bVar.H) {
                            resumeDelayedFragmentAnimation();
                            k3(true);
                        }
                    }
                }
                f4();
                H4();
                if (this.A2 == null && !N2()) {
                    ea9 ea9Var = new ea9(this.currentAccount);
                    this.A2 = ea9Var;
                    fj6 fj6Var = new fj6(this, (byte) 19);
                    if (ea9Var.c) {
                        fj6Var.run();
                    } else {
                        ea9Var.h.add(fj6Var);
                    }
                    this.A2.b(this.z2);
                }
                if (!N2()) {
                    v99 v99Var = this.C2;
                    v99 c = v99.c(this.currentAccount, this.z2, v99Var);
                    this.C2 = c;
                    this.B2 = c != v99Var;
                    if (c != null) {
                        fj6 fj6Var2 = new fj6(this, b2);
                        if (c.b) {
                            fj6Var2.run();
                        } else {
                            c.h.add(fj6Var2);
                        }
                    }
                }
                if (this.W0 != null) {
                    boolean H2 = H2();
                    c5b c5bVar = this.W0;
                    if (H2) {
                        c5bVar.S(44);
                    } else {
                        c5bVar.u(44);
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
        if (i == j38.m0) {
            return;
        }
        if (i == 1) {
            if (((Boolean) objArr[2]).booleanValue() || a() != ((Long) objArr[0]).longValue()) {
                return;
            }
            ArrayList arrayList = (ArrayList) objArr[1];
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                fi7 fi7Var = (fi7) arrayList.get(i7);
                if (this.H2 != null) {
                    TLRPC.MessageAction messageAction = fi7Var.k.action;
                    if ((messageAction instanceof TLRPC.TL_messageEncryptedAction) && (messageAction.encryptedAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL) && (e99Var = this.d) != null) {
                        e99Var.f();
                    }
                }
            }
            return;
        }
        if (i == j38.r4) {
            h79 h79Var3 = this.a;
            if (h79Var3 != null) {
                h79Var3.n1();
                return;
            }
            return;
        }
        if (i == j38.G4) {
            w4(false, false);
            return;
        }
        if (i == j38.u1) {
            int i8 = this.g3;
            int i9 = this.e3;
            int i10 = this.c3;
            C4();
            e99 e99Var2 = this.d;
            if (e99Var2 != null) {
                if (i8 == this.g3 && i9 == this.e3 && i10 == this.c3) {
                    return;
                }
                e99Var2.f();
                return;
            }
            return;
        }
        if (i == j38.z5) {
            if (this.t1) {
                B4(false);
                return;
            }
            return;
        }
        if (i == j38.F1) {
            q99 q99Var = this.e;
            if (q99Var != null) {
                q99Var.c = q99.I(this);
                this.e.w.clear();
                this.e.K();
                q99 q99Var2 = this.e;
                q99Var2.J(q99Var2.H);
                return;
            }
            return;
        }
        if (i == j38.e0) {
            B4(false);
            return;
        }
        if (i == j38.E5 || i == j38.O5) {
            q79 q79Var4 = this.i0;
            if (q79Var4 != null) {
                q79Var4.setHasStories(j3());
                this.i0.setRoundRadiusForExpand((int) cn.V1(C2(), 0.0f, this.o2));
            }
            t79 t79Var4 = this.y0;
            if (t79Var4 != null) {
                TLRPC.UserFull userFull3 = this.z2;
                if (userFull3 != null) {
                    t79Var4.setStories(userFull3.stories);
                    return;
                }
                TLRPC.ChatFull chatFull8 = this.y2;
                if (chatFull8 != null) {
                    t79Var4.setStories(chatFull8.stories);
                    return;
                }
                return;
            }
            return;
        }
        if (i == j38.o3) {
            c5b c5bVar2 = this.W0;
            if (c5bVar2 != null) {
                TL_account.RequirementToContact S2 = getMessagesController().S2(this.h1);
                if (S2 != null && !(S2 instanceof TL_account.requirementToContactEmpty)) {
                    r7 = false;
                }
                c5bVar2.Q(20, r7);
            }
            i4();
            return;
        }
        if (i == j38.o5) {
            i4();
            return;
        }
        if (i == j38.E3) {
            w4(false, false);
            return;
        }
        if (i == j38.I3) {
            w4(false, false);
            return;
        }
        if (i == j38.g4) {
            if (J2()) {
                w4(false, false);
                return;
            }
            return;
        }
        if (i == j38.J3) {
            w4(false, false);
            return;
        }
        if (i == j38.A1) {
            if (a() == ((Long) objArr[0]).longValue()) {
                hx5 hx5Var2 = this.parentLayout;
                if (hx5Var2 == null || hx5Var2.getLastFragment() != this) {
                    removeSelfFromStack();
                    return;
                } else {
                    finishFragment();
                    return;
                }
            }
            return;
        }
        if (i == j38.l3) {
            long longValue3 = ((Long) objArr[0]).longValue();
            if (this.V4 >= 0 || longValue3 != a()) {
                return;
            }
            C4();
            c0();
            e99 e99Var3 = this.d;
            if (e99Var3 != null) {
                e99Var3.f();
                return;
            }
            return;
        }
        if (i == j38.M3) {
            if (((Long) objArr[0]).longValue() != a() || N2()) {
                return;
            }
            if (this.V4 >= 0) {
                f79 f79Var5 = this.R;
                if (f79Var5 != null) {
                    f79Var5.S1(true);
                    return;
                }
                return;
            }
            C4();
            c0();
            e99 e99Var4 = this.d;
            if (e99Var4 != null) {
                e99Var4.f();
            }
            cn.g3(new fj6(this, b));
            return;
        }
        if (i == j38.c4) {
            if (((Long) objArr[0]).longValue() != a() || this.h1 <= 0) {
                return;
            }
            TLRPC.UserFull b22 = getMessagesController().b2(this.h1);
            if (b22 != null) {
                this.z2 = b22;
            }
            C4();
            c0();
            h79 h79Var4 = this.a;
            if (h79Var4 != null && h79Var4.g0()) {
                this.a.post(new fj6(this, (byte) 22));
                return;
            }
            e99 e99Var5 = this.d;
            if (e99Var5 != null) {
                e99Var5.f();
                return;
            }
            return;
        }
        if (i != j38.d4) {
            return;
        }
        long longValue4 = ((Long) objArr[0]).longValue();
        long longValue5 = ((Long) objArr[1]).longValue();
        TLRPC.Chat chat4 = this.I2;
        if (chat4 == null || chat4.id != longValue4) {
            return;
        }
        String str = (String) objArr[2];
        mv6 mv6Var = this.F1;
        if (mv6Var != null && (chatParticipant = (TLRPC.ChatParticipant) mv6Var.f(longValue5)) != null) {
            chatParticipant.setRank(longValue5, str);
        }
        TLRPC.ChannelParticipant channelParticipant = this.K2;
        if (channelParticipant != null && channelParticipant.user_id == longValue5) {
            channelParticipant.rank = str;
        }
        while (true) {
            ArrayList arrayList2 = this.c5;
            if (i3 >= arrayList2.size()) {
                cn.Z3(this.a);
                return;
            } else {
                ((TLRPC.ChatParticipant) arrayList2.get(i3)).setRank(longValue5, str);
                i3++;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void dismissCurrentDialog() {
        m06 m06Var = this.u0;
        if (m06Var == null || !m06Var.f(this.visibleDialog)) {
            super.dismissCurrentDialog();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean dismissDialogOnPause(Dialog dialog) {
        m06 m06Var = this.u0;
        return (m06Var == null || dialog != m06Var.c) && super.dismissDialogOnPause(dialog);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override // q0b
    public final TLRPC.Chat e() {
        return this.I2;
    }

    @Override // q0b
    public final boolean e0() {
        return this.D1;
    }

    public final void e2(int i, View view) {
        g76 K = g76.K(this, view);
        K.Z(this.a.c1(view, false));
        K.w = false;
        K.l(R.drawable.msg_copy, xo6.M0(2131751690, null), new fj6(this, (byte) 5), this.z2 != null);
        K.b(R.drawable.msg_edit, xo6.M0(2131751258, null), new fj6(this, (byte) 6), false);
        K.b(R.drawable.msg_delete, xo6.M0(2131745882, null), new ds7((Object) this, i, (byte) 11), true);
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
        t79 t79Var = this.y0;
        if (t79Var != null) {
            t79Var.setAlpha(f2);
        }
        this.f.setAlpha(f2);
        this.r.setAlpha(this.j6 ? 0.0f : f2);
        this.X0.getSearchField().setAlpha(f3);
        if (z && this.Y1 < 0.7f) {
            c5b c5bVar = this.X0;
            if (c5bVar.J.getWidth() != 0 && !c5bVar.e.isFocused()) {
                c5bVar.e.requestFocus();
                cn.I3(c5bVar.e);
            }
        }
        this.X0.getSearchContainer().setVisibility(this.Y1 < 0.5f ? 0 : 8);
        int i = this.Y1 > 0.5f ? 0 : 8;
        c5b c5bVar2 = this.W0;
        if (c5bVar2 != null) {
            c5bVar2.setVisibility(i);
            this.W0.setAlpha(f2);
        }
        this.X0.setVisibility(i);
        this.actionBar.G(this.Y1 < 0.5f);
        c5b c5bVar3 = this.W0;
        if (c5bVar3 != null) {
            c5bVar3.setAlpha(f2);
        }
        this.X0.setAlpha(f2);
        this.g1.invalidate();
        this.fragmentView.invalidate();
    }

    public final void e4() {
        if6 if6Var;
        if (this.d0 == null || this.r == null) {
            return;
        }
        int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? cn.m : 0);
        f69 f69Var = this.d0;
        boolean z = this.J1;
        f69Var.e = z;
        if (z && this.M1 == 2 && (if6Var = this.b0) != null) {
            this.d0.f = this.b0.getY() + (this.b0.getScaleY() * if6Var.getHeight());
            this.d0.setAlpha(this.W1);
            f69 f69Var2 = this.d0;
            float measuredWidth = this.a.getMeasuredWidth();
            f69Var2.x = cn.M(74.0f);
            f69Var2.setTranslationY(measuredWidth);
            f69Var2.invalidate();
        } else {
            f69Var.f = -1.0f;
            float f = currentActionBarHeight;
            float M = (this.T1 + f) - cn.M((this.T4 || this.U4) ? 25.0f : 0.0f);
            float min = Math.min(cn.M(74.0f), M - f);
            f69 f69Var3 = this.d0;
            f69Var3.x = min;
            f69Var3.setTranslationY(M - min);
            f69Var3.invalidate();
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

    @Override // l06
    public final boolean f() {
        return true;
    }

    public final boolean f2(final int i, View view) {
        TLRPC.User f;
        String str;
        TLRPC.TL_businessLocation tL_businessLocation;
        final byte b = 0;
        if (this.v1 && (f = getUserConfig().f()) != null) {
            final TLRPC.UserFull userFull = this.z2;
            if (userFull == null) {
                userFull = getMessagesController().b2(f.id);
            }
            if (userFull != null) {
                String M0 = xo6.M0(2131751690, null);
                String M02 = xo6.M0(2131743640, null);
                if (i == this.O3 || i == this.N3 || i == this.a3) {
                    str = userFull.about;
                    if (i == this.a3) {
                        M02 = xo6.M0(2131753675, null);
                    }
                } else if (i == this.S3) {
                    str = la8.r0(this.currentAccount, f, userFull.business_work_hours);
                    M0 = xo6.M0(2131746226, null);
                    M02 = xo6.M0(2131752704, null);
                } else if (i == this.T3) {
                    str = userFull.business_location.address;
                    M0 = xo6.M0(2131746221, null);
                    M02 = xo6.M0(2131752636, null);
                } else if (i == this.P3) {
                    str = uwc.p(f);
                    if (str != null) {
                        str = "@".concat(str);
                    }
                    M0 = xo6.M0(2131746239, null);
                    M02 = xo6.M0(2131743111, null);
                } else if (i == this.K3) {
                    str = f.phone;
                    M02 = xo6.M0(2131746857, null);
                } else if (i == this.Y2) {
                    str = UserInfoActivity.k0(this.z2.birthday);
                    M02 = xo6.M0(2131753670, null);
                } else {
                    str = null;
                }
                g76 K = g76.K(this, view);
                K.Z(this.a.c1(view, false));
                K.w = false;
                K.i = (byte) 3;
                if (i == this.T3 && (tL_businessLocation = userFull.business_location) != null) {
                    if (tL_businessLocation.geo_point != null) {
                        K.b(R.drawable.msg_view_file, xo6.M0(2131746217, null), new fj6(this, (byte) 8), false);
                    }
                    K.b(R.drawable.msg_map, xo6.M0(2131746219, null), new fj6(this, (byte) 10), false);
                }
                if (str != null) {
                    K.b(R.drawable.msg_copy, M0, new r98((byte) 24, (Object) this, (Object) M02, str), false);
                }
                final byte b2 = 1;
                if (i == this.S3) {
                    K.b(R.drawable.msg_edit, xo6.M0(2131746225, null), new fj6(this, (byte) 11), false);
                    K.b(R.drawable.msg_delete, xo6.M0(2131746224, null), new Runnable(this) { // from class: n69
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
                                    RectF rectF = ProfileActivity.o7;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M03 = xo6.M0(2131752705, null);
                                    ef efVar = alertDialog$Builder.a;
                                    efVar.V = M03;
                                    efVar.X = xo6.M0(2131752706, null);
                                    final byte b4 = 0;
                                    alertDialog$Builder.j(xo6.M0(2131745882, null), new we() { // from class: o69
                                        @Override // we
                                        public final void y(ef efVar2, int i3) {
                                            byte b5 = b4;
                                            int i4 = i2;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b5) {
                                                case 0:
                                                    RectF rectF2 = ProfileActivity.o7;
                                                    TLMethod_account_updateBusinessWorkHours tLMethod_account_updateBusinessWorkHours = new TLMethod_account_updateBusinessWorkHours();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updateBusinessWorkHours, new r69(profileActivity2, (byte) 0));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF3 = ProfileActivity.o7;
                                                    TLMethod_account_updateBusinessLocation tLMethod_account_updateBusinessLocation = new TLMethod_account_updateBusinessLocation();
                                                    userFull3.business_location = null;
                                                    userFull3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updateBusinessLocation, new r69(profileActivity2, (byte) 1));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                                    profileActivity.showDialog(efVar);
                                    break;
                                default:
                                    RectF rectF2 = ProfileActivity.o7;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = xo6.M0(2131752637, null);
                                    ef efVar2 = alertDialog$Builder2.a;
                                    efVar2.V = M04;
                                    efVar2.X = xo6.M0(2131752638, null);
                                    final byte b5 = 1;
                                    alertDialog$Builder2.j(xo6.M0(2131745882, null), new we() { // from class: o69
                                        @Override // we
                                        public final void y(ef efVar22, int i3) {
                                            byte b52 = b5;
                                            int i4 = i2;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b52) {
                                                case 0:
                                                    RectF rectF22 = ProfileActivity.o7;
                                                    TLMethod_account_updateBusinessWorkHours tLMethod_account_updateBusinessWorkHours = new TLMethod_account_updateBusinessWorkHours();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updateBusinessWorkHours, new r69(profileActivity2, (byte) 0));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF3 = ProfileActivity.o7;
                                                    TLMethod_account_updateBusinessLocation tLMethod_account_updateBusinessLocation = new TLMethod_account_updateBusinessLocation();
                                                    userFull3.business_location = null;
                                                    userFull3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updateBusinessLocation, new r69(profileActivity2, (byte) 1));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(xo6.M0(2131752532, null), null);
                                    profileActivity.showDialog(efVar2);
                                    break;
                            }
                        }
                    }, true);
                } else if (i == this.T3) {
                    K.b(R.drawable.msg_edit, xo6.M0(2131746220, null), new fj6(this, (byte) 12), false);
                    K.b(R.drawable.msg_delete, xo6.M0(2131746218, null), new Runnable(this) { // from class: n69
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
                                    RectF rectF = ProfileActivity.o7;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M03 = xo6.M0(2131752705, null);
                                    ef efVar = alertDialog$Builder.a;
                                    efVar.V = M03;
                                    efVar.X = xo6.M0(2131752706, null);
                                    final byte b4 = 0;
                                    alertDialog$Builder.j(xo6.M0(2131745882, null), new we() { // from class: o69
                                        @Override // we
                                        public final void y(ef efVar22, int i3) {
                                            byte b52 = b4;
                                            int i4 = i2;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b52) {
                                                case 0:
                                                    RectF rectF22 = ProfileActivity.o7;
                                                    TLMethod_account_updateBusinessWorkHours tLMethod_account_updateBusinessWorkHours = new TLMethod_account_updateBusinessWorkHours();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updateBusinessWorkHours, new r69(profileActivity2, (byte) 0));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF3 = ProfileActivity.o7;
                                                    TLMethod_account_updateBusinessLocation tLMethod_account_updateBusinessLocation = new TLMethod_account_updateBusinessLocation();
                                                    userFull3.business_location = null;
                                                    userFull3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updateBusinessLocation, new r69(profileActivity2, (byte) 1));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                                    profileActivity.showDialog(efVar);
                                    break;
                                default:
                                    RectF rectF2 = ProfileActivity.o7;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = xo6.M0(2131752637, null);
                                    ef efVar2 = alertDialog$Builder2.a;
                                    efVar2.V = M04;
                                    efVar2.X = xo6.M0(2131752638, null);
                                    final byte b5 = 1;
                                    alertDialog$Builder2.j(xo6.M0(2131745882, null), new we() { // from class: o69
                                        @Override // we
                                        public final void y(ef efVar22, int i3) {
                                            byte b52 = b5;
                                            int i4 = i2;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b52) {
                                                case 0:
                                                    RectF rectF22 = ProfileActivity.o7;
                                                    TLMethod_account_updateBusinessWorkHours tLMethod_account_updateBusinessWorkHours = new TLMethod_account_updateBusinessWorkHours();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updateBusinessWorkHours, new r69(profileActivity2, (byte) 0));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF3 = ProfileActivity.o7;
                                                    TLMethod_account_updateBusinessLocation tLMethod_account_updateBusinessLocation = new TLMethod_account_updateBusinessLocation();
                                                    userFull3.business_location = null;
                                                    userFull3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updateBusinessLocation, new r69(profileActivity2, (byte) 1));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(xo6.M0(2131752532, null), null);
                                    profileActivity.showDialog(efVar2);
                                    break;
                            }
                        }
                    }, true);
                } else if (i == this.P3) {
                    K.b(R.drawable.msg_edit, xo6.M0(2131746181, null), new fj6(this, (byte) 13), false);
                } else if (i == this.O3 || i == this.N3 || i == this.a3) {
                    K.b(R.drawable.msg_edit, xo6.M0(2131746238, null), new fj6(this, (byte) 14), false);
                } else if (i == this.K3) {
                    K.b(R.drawable.menu_storage_path, xo6.M0(2131746207, null), new fj6(this, (byte) 15), false);
                } else if (i == this.Y2) {
                    K.b(R.drawable.msg_edit, xo6.M0(2131746286, null), new Runnable(this) { // from class: m69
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
                                    RectF rectF = ProfileActivity.o7;
                                    profileActivity.showDialog((i01) el.l(profileActivity.getParentActivity(), xo6.M0(2131751161, null), xo6.M0(2131751166, null), userFull2.birthday, new je5(profileActivity, userFull2, (byte) 26), new fj6(profileActivity, (byte) 16), false, false, profileActivity.D0).b);
                                    break;
                                case 1:
                                    RectF rectF2 = ProfileActivity.o7;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M03 = xo6.M0(2131753671, null);
                                    ef efVar = alertDialog$Builder.a;
                                    efVar.V = M03;
                                    efVar.X = xo6.M0(2131753672, null);
                                    final byte b4 = 1;
                                    alertDialog$Builder.j(xo6.M0(2131745882, null), new we() { // from class: p69
                                        @Override // we
                                        public final void y(ef efVar2, int i2) {
                                            byte b5 = b4;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b5) {
                                                case 0:
                                                    RectF rectF3 = ProfileActivity.o7;
                                                    TLMethod_account_updatePersonalChannel tLMethod_account_updatePersonalChannel = new TLMethod_account_updatePersonalChannel();
                                                    tLMethod_account_updatePersonalChannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                    userFull3.personal_channel_id = 0L;
                                                    userFull3.personal_channel_message = 0;
                                                    userFull3.flags2 &= -65;
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updatePersonalChannel, new r69(profileActivity2, (byte) 2));
                                                    profileActivity2.w4(false, false);
                                                    profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.o7;
                                                    TLMethod_account_updateBirthday tLMethod_account_updateBirthday = new TLMethod_account_updateBirthday();
                                                    userFull3.birthday = null;
                                                    userFull3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().m2();
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updateBirthday, new r69(profileActivity2, (byte) 3));
                                                    profileActivity2.w4(false, false);
                                                    profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                                    profileActivity.showDialog(efVar);
                                    break;
                                default:
                                    RectF rectF3 = ProfileActivity.o7;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = xo6.M0(2131746243, null);
                                    ef efVar2 = alertDialog$Builder2.a;
                                    efVar2.V = M04;
                                    efVar2.X = xo6.M0(2131746244, null);
                                    final byte b5 = 0;
                                    alertDialog$Builder2.j(xo6.M0(2131745882, null), new we() { // from class: p69
                                        @Override // we
                                        public final void y(ef efVar22, int i2) {
                                            byte b52 = b5;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b52) {
                                                case 0:
                                                    RectF rectF32 = ProfileActivity.o7;
                                                    TLMethod_account_updatePersonalChannel tLMethod_account_updatePersonalChannel = new TLMethod_account_updatePersonalChannel();
                                                    tLMethod_account_updatePersonalChannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                    userFull3.personal_channel_id = 0L;
                                                    userFull3.personal_channel_message = 0;
                                                    userFull3.flags2 &= -65;
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updatePersonalChannel, new r69(profileActivity2, (byte) 2));
                                                    profileActivity2.w4(false, false);
                                                    profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.o7;
                                                    TLMethod_account_updateBirthday tLMethod_account_updateBirthday = new TLMethod_account_updateBirthday();
                                                    userFull3.birthday = null;
                                                    userFull3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().m2();
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updateBirthday, new r69(profileActivity2, (byte) 3));
                                                    profileActivity2.w4(false, false);
                                                    profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(xo6.M0(2131752532, null), null);
                                    profileActivity.showDialog(efVar2);
                                    break;
                            }
                        }
                    }, false);
                    K.b(R.drawable.msg_delete, xo6.M0(2131745882, null), new Runnable(this) { // from class: m69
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
                                    RectF rectF = ProfileActivity.o7;
                                    profileActivity.showDialog((i01) el.l(profileActivity.getParentActivity(), xo6.M0(2131751161, null), xo6.M0(2131751166, null), userFull2.birthday, new je5(profileActivity, userFull2, (byte) 26), new fj6(profileActivity, (byte) 16), false, false, profileActivity.D0).b);
                                    break;
                                case 1:
                                    RectF rectF2 = ProfileActivity.o7;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M03 = xo6.M0(2131753671, null);
                                    ef efVar = alertDialog$Builder.a;
                                    efVar.V = M03;
                                    efVar.X = xo6.M0(2131753672, null);
                                    final byte b4 = 1;
                                    alertDialog$Builder.j(xo6.M0(2131745882, null), new we() { // from class: p69
                                        @Override // we
                                        public final void y(ef efVar22, int i2) {
                                            byte b52 = b4;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b52) {
                                                case 0:
                                                    RectF rectF32 = ProfileActivity.o7;
                                                    TLMethod_account_updatePersonalChannel tLMethod_account_updatePersonalChannel = new TLMethod_account_updatePersonalChannel();
                                                    tLMethod_account_updatePersonalChannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                    userFull3.personal_channel_id = 0L;
                                                    userFull3.personal_channel_message = 0;
                                                    userFull3.flags2 &= -65;
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updatePersonalChannel, new r69(profileActivity2, (byte) 2));
                                                    profileActivity2.w4(false, false);
                                                    profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.o7;
                                                    TLMethod_account_updateBirthday tLMethod_account_updateBirthday = new TLMethod_account_updateBirthday();
                                                    userFull3.birthday = null;
                                                    userFull3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().m2();
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updateBirthday, new r69(profileActivity2, (byte) 3));
                                                    profileActivity2.w4(false, false);
                                                    profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                                    profileActivity.showDialog(efVar);
                                    break;
                                default:
                                    RectF rectF3 = ProfileActivity.o7;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = xo6.M0(2131746243, null);
                                    ef efVar2 = alertDialog$Builder2.a;
                                    efVar2.V = M04;
                                    efVar2.X = xo6.M0(2131746244, null);
                                    final byte b5 = 0;
                                    alertDialog$Builder2.j(xo6.M0(2131745882, null), new we() { // from class: p69
                                        @Override // we
                                        public final void y(ef efVar22, int i2) {
                                            byte b52 = b5;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b52) {
                                                case 0:
                                                    RectF rectF32 = ProfileActivity.o7;
                                                    TLMethod_account_updatePersonalChannel tLMethod_account_updatePersonalChannel = new TLMethod_account_updatePersonalChannel();
                                                    tLMethod_account_updatePersonalChannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                    userFull3.personal_channel_id = 0L;
                                                    userFull3.personal_channel_message = 0;
                                                    userFull3.flags2 &= -65;
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updatePersonalChannel, new r69(profileActivity2, (byte) 2));
                                                    profileActivity2.w4(false, false);
                                                    profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.o7;
                                                    TLMethod_account_updateBirthday tLMethod_account_updateBirthday = new TLMethod_account_updateBirthday();
                                                    userFull3.birthday = null;
                                                    userFull3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().m2();
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updateBirthday, new r69(profileActivity2, (byte) 3));
                                                    profileActivity2.w4(false, false);
                                                    profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(xo6.M0(2131752532, null), null);
                                    profileActivity.showDialog(efVar2);
                                    break;
                            }
                        }
                    }, true);
                } else if (i == this.U2) {
                    TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(userFull.personal_channel_id));
                    byte b3 = 9;
                    if (N0 != null && hh2.K(N0, false) != null) {
                        K.b(R.drawable.msg_copy, xo6.M0(2131746242, null), new l49(this, N0, b3), false);
                    }
                    K.b(R.drawable.msg_edit, xo6.M0(2131746245, null), new fj6(this, b3), false);
                    final byte b4 = 2;
                    K.b(R.drawable.msg_delete, xo6.M0(2131745882, null), new Runnable(this) { // from class: m69
                        public final /* synthetic */ ProfileActivity b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b32 = b4;
                            final TLRPC.UserFull userFull2 = userFull;
                            final ProfileActivity profileActivity = this.b;
                            switch (b32) {
                                case 0:
                                    RectF rectF = ProfileActivity.o7;
                                    profileActivity.showDialog((i01) el.l(profileActivity.getParentActivity(), xo6.M0(2131751161, null), xo6.M0(2131751166, null), userFull2.birthday, new je5(profileActivity, userFull2, (byte) 26), new fj6(profileActivity, (byte) 16), false, false, profileActivity.D0).b);
                                    break;
                                case 1:
                                    RectF rectF2 = ProfileActivity.o7;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M03 = xo6.M0(2131753671, null);
                                    ef efVar = alertDialog$Builder.a;
                                    efVar.V = M03;
                                    efVar.X = xo6.M0(2131753672, null);
                                    final byte b42 = 1;
                                    alertDialog$Builder.j(xo6.M0(2131745882, null), new we() { // from class: p69
                                        @Override // we
                                        public final void y(ef efVar22, int i2) {
                                            byte b52 = b42;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b52) {
                                                case 0:
                                                    RectF rectF32 = ProfileActivity.o7;
                                                    TLMethod_account_updatePersonalChannel tLMethod_account_updatePersonalChannel = new TLMethod_account_updatePersonalChannel();
                                                    tLMethod_account_updatePersonalChannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                    userFull3.personal_channel_id = 0L;
                                                    userFull3.personal_channel_message = 0;
                                                    userFull3.flags2 &= -65;
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updatePersonalChannel, new r69(profileActivity2, (byte) 2));
                                                    profileActivity2.w4(false, false);
                                                    profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.o7;
                                                    TLMethod_account_updateBirthday tLMethod_account_updateBirthday = new TLMethod_account_updateBirthday();
                                                    userFull3.birthday = null;
                                                    userFull3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().m2();
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updateBirthday, new r69(profileActivity2, (byte) 3));
                                                    profileActivity2.w4(false, false);
                                                    profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                                    profileActivity.showDialog(efVar);
                                    break;
                                default:
                                    RectF rectF3 = ProfileActivity.o7;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = xo6.M0(2131746243, null);
                                    ef efVar2 = alertDialog$Builder2.a;
                                    efVar2.V = M04;
                                    efVar2.X = xo6.M0(2131746244, null);
                                    final byte b5 = 0;
                                    alertDialog$Builder2.j(xo6.M0(2131745882, null), new we() { // from class: p69
                                        @Override // we
                                        public final void y(ef efVar22, int i2) {
                                            byte b52 = b5;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b52) {
                                                case 0:
                                                    RectF rectF32 = ProfileActivity.o7;
                                                    TLMethod_account_updatePersonalChannel tLMethod_account_updatePersonalChannel = new TLMethod_account_updatePersonalChannel();
                                                    tLMethod_account_updatePersonalChannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                    userFull3.personal_channel_id = 0L;
                                                    userFull3.personal_channel_message = 0;
                                                    userFull3.flags2 &= -65;
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updatePersonalChannel, new r69(profileActivity2, (byte) 2));
                                                    profileActivity2.w4(false, false);
                                                    profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.o7;
                                                    TLMethod_account_updateBirthday tLMethod_account_updateBirthday = new TLMethod_account_updateBirthday();
                                                    userFull3.birthday = null;
                                                    userFull3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().m2();
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updateBirthday, new r69(profileActivity2, (byte) 3));
                                                    profileActivity2.w4(false, false);
                                                    profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(xo6.M0(2131752532, null), null);
                                    profileActivity.showDialog(efVar2);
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
        ij7.b(getParentActivity(), this.currentAccount, a(), true, null, new fj6(this, (byte) 23), this.D0);
    }

    public final void f4() {
        if (this.c1 == null || this.d1 == null) {
            return;
        }
        TLRPC.UserFull userFull = this.z2;
        int i = (userFull == null && this.y2 == null) ? 0 : userFull != null ? userFull.ttl_period : this.y2.ttl_period;
        this.w0.b(i);
        this.d1.u(i);
    }

    public final boolean g2() {
        View view;
        if ((this.M0 || (!cn.S1() && !this.r2)) && this.i0.getImageReceiver().D() && !cn.E1()) {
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
                h79 h79Var = this.a;
                View I = h79Var.I(view);
                vp9 W = I != null ? h79Var.W(I) : null;
                if (W != null) {
                    Integer num = (Integer) this.c2.get(Integer.valueOf(W.b()));
                    if (num != null) {
                        this.S1 = true;
                        this.a.C0(0, -(((this.a.getPaddingTop() - view.getTop()) - this.actionBar.getMeasuredHeight()) + num.intValue()), m93.h);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void g3(TLRPC.EmojiStatus emojiStatus, TLRPC.User user, kv1 kv1Var) {
        xz5 b;
        String str;
        if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            m31.u(getParentActivity(), "https://" + getMessagesController().S2 + "/nft/" + ((TLRPC.TL_emojiStatusCollectible) emojiStatus).slug);
            return;
        }
        n29 n29Var = new n29(this, this.currentAccount, user, null, null, this.D0);
        kv1Var.getLocationOnScreen(new int[2]);
        n29Var.p2 = kv1Var.m0;
        n29Var.q2 = kv1Var.n0;
        n29Var.t2 = kv1Var.getScaleX();
        n29Var.r2 = kv1Var.getLeft();
        n29Var.s2 = kv1Var.getTop();
        n29Var.u2 = kv1Var;
        Drawable rightDrawable = kv1Var.getRightDrawable();
        pn pnVar = this.J;
        if (rightDrawable == pnVar && pnVar != null) {
            Drawable drawable = pnVar.f[0];
            if (drawable instanceof rn) {
                n29Var.t2 *= 0.98f;
                TLRPC.Document document = ((rn) drawable).e;
                if (document != null) {
                    yg0 yg0Var = new yg0(getParentActivity());
                    q0c d = hw3.d(document.thumbs, l8c.g6, 0.2f, false);
                    TLRPC.PhotoSize y = ok4.y(document.thumbs, 90, false, null, false);
                    if ("video/webm".equals(document.mime_type)) {
                        b = xz5.b(document);
                        if (d != null) {
                            d.d = 512;
                            d.e = 512;
                        }
                        str = "160_160_g";
                    } else {
                        if (d != null && fi7.U2(document, false)) {
                            d.d = 512;
                            d.e = 512;
                        }
                        b = xz5.b(document);
                        str = "160_160";
                    }
                    xz5 xz5Var = b;
                    String str2 = str;
                    yg0Var.setLayerNum(7);
                    yg0Var.setRoundRadius(cn.M(4.0f));
                    yg0Var.k(xz5Var, str2, xz5.c(y, document), "140_140", d, document);
                    if (((rn) this.J.f[0]).c()) {
                        yg0Var.setColorFilter(new PorterDuffColorFilter(l8c.u0(l8c.p6, this.D0), PorterDuff.Mode.SRC_IN));
                        n29Var.w2 = fi7.m1(document);
                    } else {
                        n29Var.w2 = fi7.m1(document);
                    }
                    n29Var.v2 = yg0Var;
                    n29Var.y2 = true;
                }
            }
        }
        showDialog(n29Var);
    }

    public final void g4() {
        if (this.H5 != null) {
            f79 f79Var = this.R;
            boolean z = ((f79Var == null || !f79Var.isAttachedToWindow()) ? (float) cn.M(72.0f) : ((float) cn.M(232.0f)) - (((float) this.a.getMeasuredHeight()) - this.R.getY())) <= 0.0f;
            fp0 fp0Var = this.e6;
            fp0Var.a(z, true);
            float f = fp0Var.e;
            this.H5.setTranslationY(cn.Y1(f, cn.M(60.0f), 0));
            this.H5.setAlpha(f);
            this.H5.setVisibility(f <= 0.0f ? 4 : 0);
            w51 w51Var = w51.x;
            if (w51Var != null) {
                w51Var.l();
            }
        }
    }

    public float getAvatarAnimationProgress() {
        return this.W1;
    }

    @Override // l06
    public final du8 getCloseIntoObject() {
        return null;
    }

    @Override // l06
    public final String getInitialSearchString() {
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ao0 getItemOptionsGlassColors() {
        return this.Q5;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final h8c getResourceProvider() {
        return this.D0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        if (this.D0 != null) {
            return null;
        }
        m30 m30Var = new m30(this, (byte) 15);
        ArrayList arrayList = new ArrayList();
        f79 f79Var = this.R;
        if (f79Var != null) {
            arrayList.addAll(f79Var.getThemeDescriptions());
        }
        arrayList.add(new p9c(this.g1, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.U6));
        arrayList.add(new p9c(this.i0, 0, (Class[]) null, (Paint) null, new Drawable[]{this.t0}, (o9c) null, l8c.X7));
        arrayList.add(new p9c(this.s, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.fi));
        arrayList.add(new p9c(this.s, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.gi));
        arrayList.add(new p9c(this.s, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.hi));
        arrayList.add(new p9c(this.a, 262144, new Class[]{c5c.class}, new String[]{"textView"}, (Drawable[]) null, (o9c) null, l8c.r6));
        arrayList.add(new p9c(this.a, 262144, new Class[]{c5c.class}, new String[]{"textView"}, (Drawable[]) null, (o9c) null, l8c.j7));
        arrayList.add(new p9c(this.a, 262144, new Class[]{c5c.class}, new String[]{"textView"}, (Drawable[]) null, (o9c) null, l8c.i6));
        arrayList.add(new p9c(this.a, 262144, new Class[]{c5c.class}, new String[]{"textView"}, (Drawable[]) null, (o9c) null, l8c.o6));
        arrayList.add(new p9c(this.a, 262144, new Class[]{c5c.class}, new String[]{"imageView"}, (Drawable[]) null, (o9c) null, l8c.p6));
        arrayList.add(new p9c(this.a, 0, new Class[]{eva.class}, new String[]{"detailTextView"}, (Drawable[]) null, (o9c) null, l8c.t6));
        int i = l8c.Bi;
        arrayList.add(new p9c(this.a, 0, new Class[]{eva.class}, new String[]{"yesButton"}, (Drawable[]) null, (o9c) null, i));
        int i2 = l8c.xi;
        arrayList.add(new p9c(this.a, 131072, new Class[]{eva.class}, new String[]{"yesButton"}, (Drawable[]) null, (o9c) null, i2));
        int i3 = l8c.zi;
        arrayList.add(new p9c(this.a, 196608, new Class[]{eva.class}, new String[]{"yesButton"}, (Drawable[]) null, (o9c) null, i3));
        arrayList.add(new p9c(this.a, 0, new Class[]{eva.class}, new String[]{"noButton"}, (Drawable[]) null, (o9c) null, i));
        arrayList.add(new p9c(this.a, 131072, new Class[]{eva.class}, new String[]{"noButton"}, (Drawable[]) null, (o9c) null, i2));
        arrayList.add(new p9c(this.a, 196608, new Class[]{eva.class}, new String[]{"noButton"}, (Drawable[]) null, (o9c) null, i3));
        arrayList.add(new p9c(this.a, 0, new Class[]{u48.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, l8c.G6));
        arrayList.add(new p9c(this.a, 0, new Class[]{u48.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, l8c.H6));
        arrayList.add(new p9c(this.a, 0, new Class[]{ewc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, m30Var, l8c.h6));
        boolean z = this.j6;
        kv1 kv1Var = this.f;
        Drawable drawable = this.L;
        if (z) {
            arrayList.add(new p9c(kv1Var, 0, (Class[]) null, (Paint) null, new Drawable[]{drawable}, (o9c) null, l8c.xj));
            arrayList.add(new p9c(this.f, 0, (Class[]) null, (Paint) null, new Drawable[]{this.y}, (o9c) null, l8c.X5));
            return arrayList;
        }
        arrayList.add(new p9c(kv1Var, 0, (Class[]) null, (Paint) null, new Drawable[]{drawable}, (o9c) null, l8c.ji));
        arrayList.add(new p9c(this.f, 0, (Class[]) null, (Paint) null, new Drawable[]{this.y}, (o9c) null, l8c.ii));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getThemedColor(int i) {
        return l8c.u0(i, this.D0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Drawable getThemedDrawable(String str) {
        h8c h8cVar = this.D0;
        Drawable drawable = h8cVar != null ? h8cVar.getDrawable(str) : null;
        return drawable != null ? drawable : super.getThemedDrawable(str);
    }

    @Override // q0b
    public final boolean h(TLRPC.ChatParticipant chatParticipant, boolean z, boolean z2, View view) {
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        TLRPC.Chat chat;
        boolean z9;
        String str;
        boolean z10;
        boolean z11;
        TLRPC.ChannelParticipant channelParticipant;
        boolean z12;
        byte b = 0;
        if (getParentActivity() != null) {
            if (z) {
                TLRPC.User a2 = getMessagesController().a2(Long.valueOf(chatParticipant.user_id));
                if (a2 != null) {
                    long j = chatParticipant.user_id;
                    this.E2 = j;
                    boolean z13 = j == getUserConfig().e();
                    if (hh2.T(this.I2)) {
                        channelParticipant = ((TLRPC.TL_chatChannelParticipant) chatParticipant).channelParticipant;
                        String str2 = channelParticipant.rank;
                        boolean z14 = channelParticipant instanceof TLRPC.TL_channelParticipantCreator;
                        z5 = z14 || (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin);
                        z3 = z13;
                        getMessagesController().a2(Long.valueOf(chatParticipant.user_id));
                        z7 = hh2.w(4, this.I2);
                        z8 = hh2.w(25, this.I2) && (!z5 || ((!z14 && channelParticipant.can_edit) || z3));
                        if (z14 || ((channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !channelParticipant.can_edit)) {
                            z7 = false;
                            z8 = false;
                        }
                        if ((z3 || (channelParticipant instanceof TLRPC.TL_channelParticipantSelf)) && hh2.h(this.I2)) {
                            z8 = true;
                        }
                        z6 = hh2.w(2, this.I2) && (!((channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) || z14) || channelParticipant.can_edit);
                        chat = this.I2;
                        z4 = true;
                        z9 = chat.gigagroup ? false : z6;
                        str = str2;
                        z10 = channelParticipant instanceof TLRPC.TL_channelParticipantAdmin;
                        z11 = z14;
                    } else {
                        z3 = z13;
                        z4 = true;
                        String str3 = chatParticipant.rank;
                        boolean z15 = chatParticipant instanceof TLRPC.TL_chatParticipantAdmin;
                        z5 = z15 || (chatParticipant instanceof TLRPC.TL_chatParticipantCreator);
                        boolean z16 = chatParticipant instanceof TLRPC.TL_chatParticipantCreator;
                        TLRPC.Chat chat2 = this.I2;
                        z6 = chat2.creator || ((chatParticipant instanceof TLRPC.TL_chatParticipant) && (hh2.w(2, chat2) || chatParticipant.inviter_id == getUserConfig().e()));
                        TLRPC.Chat chat3 = this.I2;
                        z7 = chat3.creator;
                        z8 = (hh2.w(25, chat3) && (!z5 || ((!z16 && chatParticipant.inviter_id == getUserConfig().e()) || z3))) || (z3 && hh2.h(this.I2));
                        chat = this.I2;
                        z9 = chat.creator;
                        str = str3;
                        z10 = z15;
                        z11 = z16;
                        channelParticipant = null;
                    }
                    if (!z3) {
                        z12 = z6;
                    } else if (hh2.h(chat) || (z5 && hh2.w(25, this.I2))) {
                        z7 = false;
                        z9 = false;
                        z12 = false;
                        z8 = z4;
                    } else {
                        z7 = false;
                        z9 = false;
                        z12 = false;
                    }
                    boolean z17 = (z7 || z8 || z9 || z12) ? z4 : false;
                    if (z2 || !z17) {
                        return z17;
                    }
                    TLRPC.ChannelParticipant channelParticipant2 = channelParticipant;
                    e79 e79Var = new e79(this, channelParticipant2, a2, chatParticipant, z10, str);
                    String str4 = str;
                    boolean z18 = z10;
                    Drawable c1 = view.getParent() instanceof uo9 ? ((uo9) view.getParent()).c1(view, false) : null;
                    g76 K = g76.K(this, view);
                    K.Z(c1);
                    K.w = false;
                    K.l(R.drawable.msg_discussion, xo6.M0(2131745154, null), new h69(this, a2, b), !z3);
                    if (!z3 && (z7 || z8 || z9 || z12)) {
                        K.k();
                    }
                    K.l((z5 || !TextUtils.isEmpty(str4)) ? R.drawable.menu_tag_edit : R.drawable.menu_tag_plus, xo6.M0(z5 ? 2131751225 : TextUtils.isEmpty(str4) ? 2131754393 : 2131751198, null), new wb7(this, a2, str4, z5, z11), z8);
                    K.l(R.drawable.msg_admins, xo6.M0(z18 ? 2131751227 : 2131745100, null), new aq8(e79Var, (byte) 25), z7);
                    K.l(R.drawable.msg_permissions, xo6.M0(2131752483, null), new tz7((Object) this, (Object) channelParticipant2, (Object) chatParticipant, (Object) a2, (Object) e79Var, (byte) 11), z9);
                    K.m(R.drawable.msg_remove, new l49(this, chatParticipant, (byte) 6), xo6.M0(2131748694, null), z12, true);
                    K.j0 = j38.T2;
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

    public final void h2() {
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

    public final void h3(boolean z) {
        boolean c0 = hh2.c0(this.I2);
        TLRPC.Chat chat = this.I2;
        el.r(this, false, chat, null, false, c0 || z || (chat != null && chat.creator), z, !c0, new g69(this, (byte) 11));
    }

    public final void h4() {
        ws5 ws5Var = this.W6;
        if (ws5Var != null) {
            ws5Var.q(0.0f, (this.f.getScaleX() * this.f.getRightDrawableX()) + this.f.getX() + (-ws5Var.getPaddingLeft()));
            float W1 = cn.W1(this.p2, this.q2);
            this.W6.setTranslationY(((this.f.getY() + (-r2.getPaddingBottom())) - cn.M(24.0f)) + cn.Y1(W1, cn.M(6.0f), -cn.M(12.0f)));
            this.W6.i(or2.f(W1, this.X6, 1342177280));
            boolean z = this.T1 >= ((float) cn.M(82.0f));
            Boolean bool = this.Y6;
            if (bool == null || bool.booleanValue() != z) {
                ViewPropertyAnimator animate = this.W6.animate();
                this.Y6 = Boolean.valueOf(z);
                j19.u(animate.alpha(z ? 1.0f : 0.0f), m93.g, 200L);
            }
        }
    }

    public final boolean i2() {
        hx5 hx5Var;
        if (this.M1 == 0 || (hx5Var = this.parentLayout) == null || hx5Var.getFragmentStack() == null || this.parentLayout.getFragmentStack().size() < 2 || !(this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2) instanceof yx1)) {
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
        drawable.setColorFilter(new PorterDuffColorFilter(l8c.u0(l8c.z8, this.D0), PorterDuff.Mode.SRC_IN));
        this.l7 = drawable;
        Drawable drawable2 = getParentActivity().getDrawable(R.drawable.msg_gallery_locked2);
        drawable2.setColorFilter(new PorterDuffColorFilter(or2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
        this.Y0.setIcon(new zl8(drawable, drawable2, cn.M(1.0f), -cn.M(1.0f)));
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
            u0 = l8c.u0(l8c.q8, this.D0);
        } else if (this.j6 || this.R5 > 0.5f) {
            u0 = l8c.u0(l8c.X5, this.D0);
        } else {
            fq7 fq7Var = this.B6;
            u0 = fq7Var != null ? fq7Var.d(l8c.I.o()) : l8c.u0(l8c.m8, this.D0);
        }
        return or2.h(u0) > 0.699999988079071d;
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
        f79 f79Var;
        if (this.z0 != null && motionEvent != null) {
            float[] fArr = this.u6;
            p2(fArr);
        }
        r79 r79Var = this.r0;
        Rect rect = this.P2;
        if (r79Var != null && r79Var.getVisibility() == 0 && this.r0.getRealCount() > 1) {
            this.r0.getHitRect(rect);
            if (motionEvent != null) {
            }
        }
        if (this.V4 != -1 && (f79Var = this.R) != null) {
            if (f79Var.A0()) {
                this.R.getHitRect(rect);
                if (motionEvent == null || rect.contains((int) motionEvent.getX(), ((int) motionEvent.getY()) - this.actionBar.getMeasuredHeight())) {
                    f79 f79Var2 = this.R;
                    return f79Var2.getSelectedTab() == f79Var2.z0.getFirstTabId();
                }
            }
            return false;
        }
        return true;
    }

    public final void j2() {
        if (this.a == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b0.getLayoutParams();
        float f = ds1.f(layoutParams.width, this.f2, 0.5f, this.a.getMeasuredWidth() / 2.0f);
        this.d2 = f;
        if (this.J1) {
            f = cn.V1(this.y6, f, this.W1);
            this.d2 = f;
        }
        this.b0.setTranslationX(f);
    }

    public final boolean j3() {
        return getMessagesController().R1().J(a()) && !this.t1;
    }

    public final void j4() {
        k4(this.A6);
    }

    @Override // rw6
    public final lb5 k() {
        return getBaseSimpleGlass().e();
    }

    public final int k2() {
        if (this.h1 == 0 || this.u0 == null || this.v1) {
            return cn.M(74 + ((this.T4 || this.U4) ? 25 : 0));
        }
        return 0;
    }

    public final void k3(boolean z) {
        float f;
        float f2;
        yg0 currentItemView;
        float f3;
        float f4;
        TLRPC.ChatFull chatFull;
        this.glassEngine.g();
        int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? cn.m : 0);
        float Q1 = Q1();
        p4();
        h79 h79Var = this.a;
        if (h79Var != null && !this.J1) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) h79Var.getLayoutParams();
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
                this.d0.o(2, (!hh2.T(this.I2) || this.I2.megagroup || (chatFull = this.y2) == null || chatFull.linked_chat_id == 0) ? false : true);
            }
            I4(z);
            float translationY = this.actionBar.getTranslationY() + (xyb.f(Q1, 1.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f, this.actionBar.getOccupyStatusBar() ? cn.m : 0) - cn.M(21.0f));
            if (this.J1) {
                this.e2 = translationY;
            } else {
                zb9 zb9Var = this.x0;
                if (zb9Var != null) {
                    f4 = -cn.M(29.0f);
                    s28 s28Var = zb9Var.n;
                    if (s28Var != null && s28Var.c) {
                        f4 = s28Var.e.centerY();
                    }
                } else {
                    f4 = -cn.M(29.0f);
                }
                this.e2 = cn.V1(f4, this.actionBar.getTranslationY() + ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? cn.m : 0)) - cn.M(21.0f)), Q1);
            }
            float f5 = this.J1 ? this.V1 : this.T1;
            float f6 = r2;
            if (f5 > f6 || this.t2) {
                f = 2.0f;
                float x = yz6.x(f5 - f6, (this.a.getMeasuredWidth() - currentActionBarHeight) - s2(), 1.0f, 0.0f);
                this.l2 = x;
                f2 = 18.0f;
                this.f2 = (cn.V1(2.2857144f, 3.2857144f, Math.min(1.0f, x * 3.0f)) / 100.0f) * 42.0f;
                this.g2 = 0.0f;
                t79 t79Var = this.y0;
                if (t79Var != null) {
                    t79Var.invalidate();
                }
                vb9 vb9Var = this.z0;
                if (vb9Var != null) {
                    vb9Var.invalidate();
                }
                float min = Math.min(cn.O(2000.0f), Math.max(cn.O(1100.0f), Math.abs(this.m2))) / cn.O(1100.0f);
                k2();
                boolean z2 = this.s2;
                int i = j38.A4;
                float[] fArr = this.q2;
                if (!z2 || (!this.J0 && this.l2 < 0.33f)) {
                    if (this.t2) {
                        this.t2 = false;
                        j38.e().k(i, Boolean.TRUE);
                        u4(true);
                        c5b c5bVar = this.W0;
                        if (c5bVar != null) {
                            c5bVar.u(21);
                            if (this.u0 != null) {
                                this.W0.u(33);
                                this.W0.u(34);
                                this.W0.u(35);
                                this.W0.S(36);
                                this.W0.S(31);
                            }
                        }
                        c5b c5bVar2 = this.X0;
                        if (c5bVar2 != null) {
                            c5bVar2.setEnabled(!this.C1);
                        }
                        this.Q.f(false, min);
                        this.s0.b(min);
                        this.n2.cancel();
                        this.i0.getImageReceiver().x0 = true;
                        this.i0.getImageReceiver().v0(false);
                        float W1 = cn.W1(this.p2, fArr);
                        fArr[0] = W1;
                        fArr[1] = 0.0f;
                        this.n2.setInterpolator(m93.j);
                        boolean z3 = this.r2;
                        ValueAnimator valueAnimator = this.n2;
                        if (z3) {
                            valueAnimator.setDuration(0L);
                        } else {
                            valueAnimator.setDuration((long) ((W1 * 250.0f) / min));
                        }
                        this.g1.setBackgroundColor(l8c.u0(l8c.U6, this.D0));
                        if (!this.L0 && (currentItemView = this.r0.getCurrentItemView()) != null) {
                            boolean z4 = currentItemView.getImageReceiver().s() instanceof dzc;
                            q79 q79Var = this.i0;
                            if (z4) {
                                q79Var.e0 = false;
                            } else {
                                q79Var.e0 = true;
                                q79Var.setForegroundImageDrawable(currentItemView.getImageReceiver().t());
                            }
                        }
                        this.n2.addListener(new u79(this, (byte) 5));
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
                            c5b c5bVar3 = this.W0;
                            if (K2) {
                                c5bVar3.u(21);
                            } else {
                                c5bVar3.S(21);
                            }
                            if (this.u0 != null) {
                                this.W0.S(36);
                                this.W0.S(34);
                                this.W0.S(35);
                                this.W0.u(33);
                                this.W0.u(31);
                            }
                        }
                        c5b c5bVar4 = this.X0;
                        if (c5bVar4 != null) {
                            c5bVar4.setEnabled(false);
                        }
                        this.t2 = true;
                        j38.e().k(i, Boolean.TRUE);
                        u4(true);
                        this.Q.f(true, min);
                        this.s0.b(min);
                        this.r0.setCreateThumbFromParent(true);
                        this.r0.getAdapter().g();
                        this.n2.cancel();
                        float W12 = cn.W1(this.p2, fArr);
                        fArr[0] = W12;
                        fArr[1] = 1.0f;
                        t79 t79Var2 = this.y0;
                        if (t79Var2 == null || t79Var2.x.isEmpty()) {
                            this.n2.setInterpolator(m93.j);
                            this.n2.setDuration((long) (((1.0f - W12) * 250.0f) / min));
                        } else {
                            this.n2.setInterpolator(new mg4((byte) 1));
                            this.n2.setDuration((long) ((((1.0f - W12) * 1.3f) * 250.0f) / min));
                        }
                        this.n2.addListener(new u79(this, (byte) 4));
                        View m = this.c.m(0);
                        if (!this.S1 && m != null) {
                            this.R1 = true;
                            this.a.D0(((m.getTop() - this.a.getMeasuredWidth()) - k2()) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? cn.m : 0), (int) this.n2.getDuration(), (Interpolator) this.n2.getInterpolator());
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
                        float M = (this.J1 && this.M1 == 2) ? (-(1.0f - this.W1)) * cn.M(50.0f) : 0.0f;
                        this.f.setTranslationX(cn.O(18.0f) - this.f.getLeft());
                        this.f.setTranslationY((((f7 - k2()) - cn.O(30.0f)) - this.f.getBottom()) + M);
                        this.r.setTranslationX(u2(cn.O(16.0f) - this.r.getLeft(), 0.0f));
                        this.r.setTranslationY(v2((((f7 - k2()) - cn.O(10.0f)) - this.r.getBottom()) + M));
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
                float translationY2 = this.actionBar.getTranslationY() + (((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / f) + (this.actionBar.getOccupyStatusBar() ? cn.m : 0)) - (cn.p * 21.0f));
                this.f.setPivotY(r6.getMeasuredHeight());
                this.f.setScaleX(1.38f);
                this.f.setScaleY(1.38f);
                this.f2 = cn.Y1(this.W1, 42, j38.T1) / 100.0f;
                this.g2 = 0.0f;
                t79 t79Var3 = this.y0;
                if (t79Var3 != null) {
                    t79Var3.setExpandProgress(1.0f);
                }
                vb9 vb9Var2 = this.z0;
                if (vb9Var2 != null) {
                    vb9Var2.setExpandProgress(1.0f);
                }
                this.i0.setRoundRadiusForExpand((int) cn.V1(C2(), 0.0f, this.W1));
                this.b0.setTranslationX(cn.V1(f8, 0.0f, this.W1));
                this.b0.setTranslationY(cn.V1((float) Math.ceil(translationY2), 0.0f, this.W1));
                float measuredWidth = ((this.f2 * 100.0f) / 42.0f) * (this.b0.getMeasuredWidth() - cn.M(42.0f));
                this.l0.setTranslationX(this.b0.getX() + cn.M(16.0f) + measuredWidth);
                this.l0.setTranslationY(this.b0.getY() + cn.M(-10.0f) + measuredWidth);
                this.m0.setTranslationX(this.b0.getX() + cn.M(28.0f) + measuredWidth);
                this.m0.setTranslationY(this.b0.getY() + cn.M(26.5f) + measuredWidth);
                this.n0.setTranslationX(this.b0.getX() + cn.M(28.0f) + measuredWidth);
                this.n0.setTranslationY(this.b0.getY() + cn.M(24.0f) + measuredWidth);
                this.o0.setTranslationX(this.b0.getX() + cn.M(28.0f) + measuredWidth);
                this.o0.setTranslationY(this.b0.getY() + cn.M(24.0f) + measuredWidth);
                this.b0.setScaleX(this.f2);
                this.b0.setScaleY(this.f2);
                this.r0.setAlpha(0.0f);
                this.r0.setVisibility(0);
                q79 q79Var2 = this.i0;
                float f9 = this.W1;
                float f10 = this.f2;
                q79Var2.L = f9;
                q79Var2.M = f10;
                q79Var2.K = true;
                this.Q.e(false, f9);
                this.actionBar.L(or2.f(this.W1, this.B6 != null ? -1 : l8c.u0(l8c.p8, this.D0), -1), false);
                cca ccaVar = this.O;
                if (ccaVar != null) {
                    ccaVar.b(or2.f(this.W1, l8c.u0(l8c.b8, this.D0), -1275068417));
                }
                Drawable drawable = this.x;
                if (drawable != null) {
                    drawable.setColorFilter(this.B6 == null ? or2.f(this.W1, l8c.u0(l8c.ad, this.D0), -1) : -1, PorterDuff.Mode.MULTIPLY);
                }
                g93 g93Var = this.M;
                if (g93Var != null) {
                    g93Var.a(this.W1);
                    this.f.invalidate();
                }
                g93 g93Var2 = this.N;
                if (g93Var2 != null) {
                    g93Var2.a(this.W1);
                    this.f.invalidate();
                }
                k4(this.W1);
                FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.b0.getLayoutParams();
                layoutParams3.width = (int) cn.V1(cn.O(100.0f), this.a.getMeasuredWidth() / this.f2, this.W1);
                layoutParams3.height = (int) cn.V1(cn.O(100.0f), (this.T1 + currentActionBarHeight) / this.f2, this.W1);
                this.b0.requestLayout();
                h4();
            } else if (f5 <= f6) {
                if (z5) {
                    this.f2 = cn.Y1(Q1, 42, 96) / 100.0f;
                    this.g2 = 0.0f;
                    f3 = 1.0f;
                } else {
                    zb9 zb9Var2 = this.x0;
                    this.f2 = cn.V1(zb9Var2 != null ? zb9Var2.getHiddenAvatarSizeDp() : 24.0f, 96.0f, Q1) / 100.0f;
                    f3 = 1.0f;
                    this.g2 = 1.0f - Q1;
                }
                f69 f69Var = this.d0;
                if (f69Var != null) {
                    if (this.J1) {
                        f69Var.setAlpha(this.W1);
                    } else {
                        f69Var.setAlpha(f3);
                    }
                }
                t79 t79Var4 = this.y0;
                if (t79Var4 != null) {
                    t79Var4.invalidate();
                }
                vb9 vb9Var3 = this.z0;
                if (vb9Var3 != null) {
                    vb9Var3.w = this.J1;
                    float l = Utilities.l((Q1 - 0.3f) / 0.7f);
                    if (vb9Var3.s != l) {
                        vb9Var3.s = l;
                        vb9Var3.invalidate();
                    }
                }
                float V1 = this.J1 ? cn.V1(y2(0), 1.12f, Q1) : (0.12f * Q1) + 1.0f;
                ValueAnimator valueAnimator3 = this.n2;
                if (valueAnimator3 == null || !valueAnimator3.isRunning()) {
                    this.b0.setScaleX(this.f2);
                    this.b0.setScaleY(this.f2);
                    j2();
                    this.b0.setTranslationY((float) Math.ceil(this.e2));
                    float M2 = (((this.f2 * 100.0f) / 42.0f) * cn.M(42.0f)) - cn.M(42.0f);
                    this.l0.setTranslationX(this.b0.getX() + cn.M(16.0f) + M2);
                    this.l0.setTranslationY(this.b0.getY() + cn.M(-10.0f) + M2);
                    this.m0.setTranslationX(this.b0.getX() + cn.M(28.0f) + M2);
                    this.m0.setTranslationY(this.b0.getY() + cn.M(26.5f) + M2);
                    this.n0.setTranslationX(this.b0.getX() + cn.M(28.0f) + M2);
                    this.n0.setTranslationY(this.b0.getY() + cn.M(24.0f) + M2);
                    this.o0.setTranslationX(this.b0.getX() + cn.M(28.0f) + M2);
                    this.o0.setTranslationY(this.b0.getY() + cn.M(24.0f) + M2);
                } else {
                    ValueAnimator valueAnimator4 = this.n2;
                    u79 u79Var = this.q6;
                    valueAnimator4.removeListener(u79Var);
                    this.n2.addListener(u79Var);
                }
                float O = ((cn.O(8.0f) + (this.b0.getScaleY() * this.b0.getHeight())) * (this.J1 ? this.W1 : Q1)) + ((float) Math.floor(translationY));
                this.i2 = rl4.z(1.0f, this.W1, 0.0f, (cn.M(7.0f) * Q1) + cn.M(1.3f) + O);
                this.k2 = (((float) Math.floor(cn.p * 11.0f)) * Q1) + O + cn.M(24.0f);
                float M3 = this.J1 ? (this.y6 - cn.M(109.0f)) + cn.M(48.0f) : -cn.O(46.0f);
                r99 r99Var = this.U6;
                if (r99Var != null) {
                    r99Var.setAlpha((int) (255.0f * Q1));
                }
                int measuredWidth2 = this.a.getMeasuredWidth();
                this.f.setScaleX(V1);
                this.f.setScaleY(V1);
                float V12 = this.J1 ? cn.V1(y2(1), 1.0f, Q1) : 1.0f;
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
                    min2 = cn.V1(z2(M3, 0, this.f), min2, Q1);
                    min3 = cn.V1(z2(M3, 1, this.r), min3, Q1);
                }
                ValueAnimator valueAnimator5 = this.n2;
                if (valueAnimator5 == null || !valueAnimator5.isRunning()) {
                    this.f.setTranslationX(min2);
                    this.f.setTranslationY(this.i2);
                    this.r.setTranslationX(u2(min3, this.R6 * Q1));
                    this.r.setTranslationY(v2(this.k2));
                    if (this.J1) {
                        s79 s79Var = this.r;
                        s79Var.setTranslationY(((1.0f - Q1) * x2()) + s79Var.getTranslationY());
                    }
                }
                FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
                int i4 = layoutParams5.width;
                int min4 = Math.min(layoutParams5.width, (int) ((((cn.S1() ? cn.M(490.0f) : cn.q.x) - cn.M(f2)) / this.f.getScaleX()) - (this.f.getTranslationX() + layoutParams5.leftMargin)));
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
        fq7 fq7Var = this.B6;
        if (fq7Var != null) {
            U0 = or2.f(0.25f, fq7Var.m(l8c.I.o()), -1);
        } else {
            U0 = cn.U0(this.i6, 1.0f, l8c.u0(l8c.ii, this.D0), l8c.u0(l8c.xj, this.D0));
        }
        int f2 = or2.f(f, U0, -1);
        int i = l8c.xj;
        int f3 = or2.f(Math.max(this.i6, this.R5), f2, l8c.u0(i, this.D0));
        pn pnVar = this.J;
        if (pnVar != null) {
            pnVar.k(Integer.valueOf(f3));
        }
        pn pnVar2 = this.K;
        if (pnVar2 != null) {
            pnVar2.k(Integer.valueOf(or2.f(this.i6, or2.f(f, U0, -1711276033), l8c.u0(i, this.D0))));
        }
        this.h0.setColor(f3);
        this.A6 = f;
    }

    public final int l2(ImageReceiver imageReceiver) {
        return imageReceiver.s() instanceof dzc ? ((dzc) imageReceiver.s()).a.a() : cn.p(this.i0.getImageReceiver().m());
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
                int M = !cn.S1() ? cn.M(490.0f) : cn.q.x;
                v4b v4bVar = this.simpleActionBar;
                int max = M - (((int) Math.max(cn.M(64.0f), (v4bVar == null ? v4bVar.E().getTargetPillWidth() : cn.M(46.0f)) + cn.M(18.0f))) << 1);
                int i4 = (int) (max / (i == 0 ? scaleX : 1.0f));
                if (i == 0) {
                    i2 = i;
                } else {
                    int M2 = M - (cn.M(18.0f) << 1);
                    int i5 = (int) (M2 / f2);
                    i2 = M2;
                    i = i5;
                }
                m93 m93Var = m93.i;
                int Y1 = cn.Y1(m93Var.getInterpolation(f), i4, i);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f.getLayoutParams();
                int i6 = layoutParams.width;
                layoutParams.width = (int) Math.ceil(Y1);
                if (z) {
                    int min = Math.min(layoutParams.width, (int) (((M - cn.M(18.0f)) / this.f.getScaleX()) - (this.f.getTranslationX() + layoutParams.leftMargin)));
                    layoutParams.width = min;
                    if (min != i6) {
                        this.f.requestLayout();
                    }
                }
                int Y12 = cn.Y1(m93Var.getInterpolation(f), max, i2);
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
        if (!cn.S1()) {
        }
        v4b v4bVar2 = this.simpleActionBar;
        int max2 = M - (((int) Math.max(cn.M(64.0f), (v4bVar2 == null ? v4bVar2.E().getTargetPillWidth() : cn.M(46.0f)) + cn.M(18.0f))) << 1);
        int i42 = (int) (max2 / (i == 0 ? scaleX : 1.0f));
        if (i == 0) {
        }
        m93 m93Var2 = m93.i;
        int Y13 = cn.Y1(m93Var2.getInterpolation(f), i42, i);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
        int i62 = layoutParams3.width;
        layoutParams3.width = (int) Math.ceil(Y13);
        if (z) {
        }
        int Y122 = cn.Y1(m93Var2.getInterpolation(f), max2, i2);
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

    public final pn m2(long j) {
        if (this.K == null) {
            pn pnVar = new pn(cn.M(17.0f), 2, this.f, false);
            this.K = pnVar;
            int M = cn.M(1.0f);
            pnVar.M = 0;
            pnVar.N = M;
            if (this.K0) {
                this.K.a();
            }
        }
        pn pnVar2 = this.K;
        if (j != 0) {
            pnVar2.j(j, false);
        } else {
            pnVar2.g(null, false);
        }
        j4();
        return this.K;
    }

    public final void m4() {
        if (this.t1 || !hh2.c0(this.I2)) {
            return;
        }
        h58 notificationsController = getNotificationsController();
        notificationsController.getMessagesStorage().a.b(new ij2((Object) notificationsController, -this.i1, (Object) new y69(this, (byte) 0), (byte) 6));
    }

    public final void n2(boolean z) {
        mv6 mv6Var;
        if (this.E1 || (mv6Var = this.F1) == null || this.y2 == null) {
            return;
        }
        this.E1 = true;
        final int i = (mv6Var.m() == 0 || !z) ? 0 : j38.W4;
        final TLMethod_channels_getParticipants tLMethod_channels_getParticipants = new TLMethod_channels_getParticipants();
        tLMethod_channels_getParticipants.channel = getMessagesController().i1(this.i1);
        tLMethod_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsRecent();
        tLMethod_channels_getParticipants.offset = z ? 0 : this.F1.m();
        tLMethod_channels_getParticipants.limit = j38.d3;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_channels_getParticipants, new RequestDelegate() { // from class: z69
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                RectF rectF = ProfileActivity.o7;
                cn.h3(new j69(ProfileActivity.this, tL_error, tLObject, tLMethod_channels_getParticipants, (byte) 1), i);
            }
        }), this.classGuid);
    }

    public final void n3(boolean z) {
        TLRPC.User a2 = getMessagesController().a2(Long.valueOf(this.h1));
        if (a2 != null) {
            if (this.v2 && !pq7.N2(a2)) {
                if (!this.n1 || z) {
                    el.r(this, false, this.I2, a2, this.H2 != null, true, false, true, new a79(this, a2));
                    return;
                } else {
                    getMessagesController().y5(new fj6(this, (byte) 27), this.h1);
                    finishFragment();
                    return;
                }
            }
            if (this.n1) {
                getMessagesController().y5(null, this.h1);
                if (d61.a(this)) {
                    d61.d(this, false).j();
                    return;
                }
                return;
            }
            if (this.o1) {
                el.g0(this, this.h1, a2, null, this.H2, false, null, new ei1(this, (byte) 5), this.D0);
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.D0, getParentActivity());
            String M0 = xo6.M0(2131753646, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = cn.W2(xo6.a0("AreYouSureBlockContact2", null, 2131754072, j03.m(0, a2.first_name, a2.last_name)));
            alertDialog$Builder.j(xo6.M0(2131753647, null), new g69(this, (byte) 10));
            alertDialog$Builder.g(xo6.M0(2131752532, null), null);
            showDialog(efVar);
            TextView textView = (TextView) efVar.d(-1);
            if (textView != null) {
                n9c.X(textView, l8c.k7, this.D0);
            }
        }
    }

    public final void n4(float f) {
        g99 g99Var;
        ValueAnimator valueAnimator;
        if (this.t2 || ((g99Var = this.Q) != null && (valueAnimator = g99Var.h) != null && valueAnimator.isRunning())) {
            ViewGroup.LayoutParams layoutParams = this.Q.getLayoutParams();
            layoutParams.width = this.a.getMeasuredWidth();
            layoutParams.height = (int) (this.T1 + f);
            this.Q.requestLayout();
        }
        t99 t99Var = this.g1;
        if (t99Var != null) {
            t99Var.I.setTranslate(0.0f, this.e2 - t99Var.y);
            t99 t99Var2 = this.g1;
            RadialGradient radialGradient = t99Var2.H;
            if (radialGradient != null) {
                radialGradient.setLocalMatrix(t99Var2.I);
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

    public final pn o2(TLRPC.EmojiStatus emojiStatus, boolean z) {
        if (this.J == null) {
            pn pnVar = new pn(cn.M(24.0f), 2, this.f, false);
            this.J = pnVar;
            if (this.K0) {
                pnVar.a();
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
                this.J.g(w2(), z);
                this.J.m(false, z);
            }
        } else if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
            if ((tL_emojiStatusCollectible.flags & 1) == 0 || tL_emojiStatusCollectible.until > ((int) (System.currentTimeMillis() / 1000))) {
                this.I = Long.valueOf(tL_emojiStatusCollectible.collectible_id);
                this.J.j(tL_emojiStatusCollectible.document_id, z);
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
            TLRPC.User a2 = getMessagesController().a2(Long.valueOf(this.h1));
            if (a2 != null) {
                TLRPC.UserFull userFull = this.z2;
                if (userFull != null && userFull.video_calls_available) {
                    z2 = true;
                }
                d8d.m(a2, z, z2, getParentActivity(), this.z2, getAccountInstance());
                return;
            }
            return;
        }
        if (this.i1 != 0) {
            fh2 h1 = getMessagesController().h1(this.i1, false, null);
            TLRPC.Chat chat = this.I2;
            if (h1 != null) {
                d8d.l(chat, null, false, null, getParentActivity(), this, getAccountInstance());
                return;
            }
            k5 accountInstance = getAccountInstance();
            if (getParentActivity() != null) {
                d96.z0(getParentActivity(), -chat.id, accountInstance, new kl8((Object) chat, (Object) this, (Object) accountInstance, (byte) 20));
            }
        }
    }

    public final void o4() {
        float min = Math.min(this.g2, 0.25f) / 0.25f;
        boolean z = this.t1;
        zb9 zb9Var = this.x0;
        if (z) {
            zb9Var.setAlpha(1.0f - min);
            this.x0.setBlurIntensity(0.0f);
            this.x0.setGooeyEnabled(false);
            this.x0.setVisibility(this.g2 >= 1.0f ? 8 : 0);
        } else {
            zb9Var.setHideProgress(this.g2);
        }
        t79 t79Var = this.y0;
        if (t79Var != null && this.M1 != 2) {
            float f = this.g2;
            t79Var.setAlpha(f > 0.0f ? cn.V1(1.0f, 0.0f, cn.B1(f, 0.0f, 0.5f)) : 1.0f);
        }
        q4();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        m06 m06Var = this.u0;
        if (m06Var != null) {
            m06Var.h(i, i2, intent);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        f79 f79Var;
        yza yzaVar;
        if (super.onBackPressed(z)) {
            f79 f79Var2 = this.R;
            if (f79Var2 == null || (yzaVar = f79Var2.z0) == null || !yzaVar.s0) {
                if (f79Var2 == null || !f79Var2.u0()) {
                    if (this.V4 == -1 || (f79Var = this.R) == null || !f79Var.r1) {
                        return this.actionBar.isEnabled();
                    }
                    if (z) {
                        f79Var.E(true);
                    }
                } else if (z) {
                    if (!this.R.i0()) {
                        this.R.J();
                        return false;
                    }
                    if (getParentActivity() != null && this.visibleDialog == null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.D0, getParentActivity());
                        String M0 = xo6.M0(2131745837, null);
                        ef efVar = alertDialog$Builder.a;
                        efVar.V = M0;
                        efVar.X = xo6.M0(2131745838, null);
                        alertDialog$Builder.j(xo6.M0(2131751329, null), new g69(this, (byte) 6));
                        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                        showDialog(efVar);
                        TextView textView = (TextView) efVar.d(-1);
                        if (textView != null) {
                            n9c.X(textView, l8c.k7, this.D0);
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
            undoView.d(0, true);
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
        f79 f79Var = this.R;
        if (f79Var != null) {
            f79Var.onConfigurationChanged(configuration);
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
    
        if (((p5b) r0.getSubtitleTextView()).getLeftDrawable() != null) goto L190;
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
        y99 y99Var;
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
        gq3 gq3Var;
        yo3 yo3Var;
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
                hx5 hx5Var = this.parentLayout;
                if (hx5Var != null && hx5Var.getFragmentStack().size() >= 2) {
                    Object obj2 = (org.telegram.ui.ActionBar.e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2);
                    if (obj2 instanceof q22) {
                        this.v5 = (q22) obj2;
                    }
                    if (obj2 instanceof sw6) {
                        obj2 = ((sw6) obj2).Q;
                    }
                    if ((obj2 instanceof gq3) && (yo3Var = (gq3Var = (gq3) obj2).K3) != null) {
                        fp3 fp3Var = yo3Var.a;
                        if (j19.B(fp3Var)) {
                            this.u5 = gq3Var;
                            this.v5 = fp3Var;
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
                q22 q22Var = this.v5;
                boolean z3 = (q22Var instanceof yx1) && ((yx1) q22Var).e != null;
                if (q22Var != null) {
                    ImageView imageView5 = this.m0;
                    if (imageView5 != null) {
                        if (!(q22Var instanceof yx1) || (chat = ((yx1) q22Var).e) == null || chat.linked_community_id == 0) {
                            imageView5.setTag(null);
                            this.m0.setVisibility(8);
                        } else {
                            imageView5.setTag(1);
                            this.m0.setVisibility(0);
                        }
                    }
                    if (this.p0 != null) {
                        q22 q22Var2 = this.v5;
                        if ((q22Var2 instanceof yx1) && hh2.p0(((yx1) q22Var2).e)) {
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
                    E4();
                }
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.setDuration(this.M1 == 2 ? 250L : 180L);
                this.a.setLayerType(2, null);
                if (z) {
                    this.y6 = 0.0f;
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.r.getLayoutParams();
                    t7Var = null;
                    layoutParams.rightMargin = (int) ((cn.p * (-21.0f)) + cn.M(8.0f));
                    this.r.setLayoutParams(layoutParams);
                    if (this.M1 != 2) {
                        j = 0;
                        int ceil = (int) Math.ceil((cn.p * 21.0f) + (cn.q.x - cn.M(117.0f)));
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
                        layoutParams3.width = (int) ((cn.q.x - cn.M(32.0f)) / 1.38f);
                        this.f.setLayoutParams(layoutParams3);
                    }
                    this.fragmentView.setBackgroundColor(0);
                    setAvatarAnimationProgress(0.0f);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(ObjectAnimator.ofFloat(this, str, 0.0f, 1.0f));
                    yj9 yj9Var = this.s;
                    if (yj9Var != null && yj9Var.getTag() == null) {
                        this.s.setScaleX(0.2f);
                        this.s.setScaleY(0.2f);
                        this.s.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.s, (Property<yj9, Float>) View.SCALE_X, f));
                        arrayList.add(ObjectAnimator.ofFloat(this.s, (Property<yj9, Float>) View.SCALE_Y, f));
                        arrayList.add(ObjectAnimator.ofFloat(this.s, (Property<yj9, Float>) View.ALPHA, f));
                    }
                    t79 t79Var = this.y0;
                    if (t79Var != null && this.M1 == 2) {
                        t79Var.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.y0, (Property<t79, Float>) View.ALPHA, f));
                    }
                    if (this.M1 == 2) {
                        this.v0 = l2(this.i0.getImageReceiver());
                        this.f.setTextColor(-1);
                        this.r.setTextColor(-1275068417);
                        this.actionBar.K(1090519039, false);
                        r99 r99Var = this.U6;
                        if (r99Var != null) {
                            r99Var.a(603979775);
                        }
                        g99 g99Var = this.Q;
                        g99Var.I = true;
                        g99Var.setVisibility(0);
                    }
                    byte b2 = this.M1;
                    kv1 kv1Var = this.f;
                    if (b2 == 2) {
                        kv1Var.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.f, (Property<kv1, Float>) View.ALPHA, f));
                    } else {
                        kv1Var.setAlpha(f);
                    }
                    if (this.y0 != null) {
                        long a = a();
                        t79 t79Var2 = this.y0;
                        if (a > j) {
                            t79Var2.setAlpha(0.0f);
                            f2 = 1.0f;
                            arrayList.add(ObjectAnimator.ofFloat(this.y0, (Property<t79, Float>) View.ALPHA, 1.0f));
                        } else {
                            f2 = 1.0f;
                            t79Var2.setAlpha(1.0f);
                            this.y0.setFragmentTransitionProgress(0.0f);
                            arrayList.add(ObjectAnimator.ofFloat(this.y0, "fragmentTransitionProgress", 1.0f));
                        }
                    } else {
                        f2 = 1.0f;
                    }
                    vb9 vb9Var = this.z0;
                    if (vb9Var != null) {
                        vb9Var.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.z0, (Property<vb9, Float>) View.ALPHA, f2));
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
                        arrayList.add(ObjectAnimator.ofFloat(this.T0, (Property<c5b, Float>) View.ALPHA, 1.0f));
                    }
                    if (this.Q0) {
                        this.U0.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.U0, (Property<c5b, Float>) View.ALPHA, 1.0f));
                    }
                    if (this.R0) {
                        this.V0.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.V0, (Property<c5b, Float>) View.ALPHA, 1.0f));
                    }
                    if (this.b1.getTag() != null) {
                        this.b1.setAlpha(0.0f);
                        f3 = 1.0f;
                        arrayList.add(ObjectAnimator.ofFloat(this.b1, (Property<ImageView, Float>) View.ALPHA, 1.0f));
                    } else {
                        f3 = 1.0f;
                    }
                    q79 q79Var = this.i0;
                    if (q79Var != null) {
                        q79Var.setCrossfadeProgress(f3);
                        arrayList.add(ObjectAnimator.ofFloat(this.i0, o89.k0, 0.0f));
                    }
                    p5b F2 = F2();
                    this.k5 = F2;
                    if (F2 != null) {
                        this.f.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.f, (Property<kv1, Float>) View.ALPHA, 1.0f));
                    }
                    q22 q22Var3 = this.v5;
                    if (q22Var3 != null) {
                        ec2 r = q22Var3.r();
                        if (r != null) {
                            ac2 ac2Var = r.e;
                            View A2 = A2();
                            RectF rectF = this.z6;
                            this.y6 = c6d.c(ac2Var, A2, rectF) ? rectF.left : 0.0f;
                            if (r.getSubtitleTextView() instanceof p5b) {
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
                        arrayList.add(ObjectAnimator.ofFloat(this.r, (Property<s79, Float>) View.ALPHA, 1.0f));
                        z2 = true;
                        setAvatarAnimationProgress(0.0f);
                    } else {
                        z2 = false;
                    }
                    if (!z2) {
                        byte b3 = this.M1;
                        s79 s79Var = this.r;
                        if (b3 == 2) {
                            s79Var.setAlpha(0.0f);
                            arrayList.add(ObjectAnimator.ofFloat(this.r, (Property<s79, Float>) View.ALPHA, 1.0f));
                        } else {
                            s79Var.setAlpha(1.0f);
                        }
                    }
                    animatorSet.playTogether(arrayList);
                } else {
                    t7Var = null;
                    this.V1 = this.T1;
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(ObjectAnimator.ofFloat(this, "avatarAnimationProgress", 1.0f, 0.0f));
                    yj9 yj9Var2 = this.s;
                    if (yj9Var2 != null) {
                        arrayList2.add(ObjectAnimator.ofFloat(yj9Var2, (Property<yj9, Float>) View.SCALE_X, 0.2f));
                        arrayList2.add(ObjectAnimator.ofFloat(this.s, (Property<yj9, Float>) View.SCALE_Y, 0.2f));
                        arrayList2.add(ObjectAnimator.ofFloat(this.s, (Property<yj9, Float>) View.ALPHA, 0.0f));
                    }
                    if (this.M1 == 2) {
                        arrayList2.add(ObjectAnimator.ofFloat(this.f, (Property<kv1, Float>) View.ALPHA, 0.0f));
                    }
                    t79 t79Var3 = this.y0;
                    if (t79Var3 != null) {
                        if (this.l1 > 0) {
                            arrayList2.add(ObjectAnimator.ofFloat(t79Var3, (Property<t79, Float>) View.ALPHA, 0.0f));
                        } else {
                            arrayList2.add(ObjectAnimator.ofFloat(t79Var3, "fragmentTransitionProgress", 0.0f));
                        }
                    }
                    vb9 vb9Var2 = this.z0;
                    if (vb9Var2 != null) {
                        arrayList2.add(ObjectAnimator.ofFloat(vb9Var2, (Property<vb9, Float>) View.ALPHA, 0.0f));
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
                        arrayList2.add(ObjectAnimator.ofFloat(this.T0, (Property<c5b, Float>) View.ALPHA, 0.0f));
                    }
                    if (this.Q0) {
                        this.U0.setAlpha(1.0f);
                        arrayList2.add(ObjectAnimator.ofFloat(this.U0, (Property<c5b, Float>) View.ALPHA, 0.0f));
                    }
                    if (this.R0) {
                        this.V0.setAlpha(1.0f);
                        arrayList2.add(ObjectAnimator.ofFloat(this.V0, (Property<c5b, Float>) View.ALPHA, 0.0f));
                    }
                    ImageView imageView6 = this.b1;
                    if (imageView6 != null) {
                        arrayList2.add(ObjectAnimator.ofFloat(imageView6, (Property<ImageView, Float>) View.ALPHA, imageView6.getAlpha(), 0.0f));
                    }
                    q79 q79Var2 = this.i0;
                    if (q79Var2 != null) {
                        arrayList2.add(ObjectAnimator.ofFloat(q79Var2, o89.k0, 1.0f));
                    }
                    p5b F22 = F2();
                    this.k5 = F22;
                    if (F22 != null) {
                        arrayList2.add(ObjectAnimator.ofFloat(this.f, (Property<kv1, Float>) View.ALPHA, 0.0f));
                    }
                    org.telegram.ui.ActionBar.e eVar = this.parentLayout.getFragmentStack().size() > 1 ? (org.telegram.ui.ActionBar.e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2) : null;
                    if (eVar instanceof yx1) {
                        yx1 yx1Var = (yx1) eVar;
                        qt1 qt1Var = yx1Var.t1;
                        cn.L(qt1Var, new r98((Object) this, (Object) qt1Var, (Object) yx1Var, (byte) 25));
                        View subtitleTextView = qt1Var.getSubtitleTextView();
                        if (((subtitleTextView instanceof p5b) && ((p5b) subtitleTextView).getLeftDrawable() != null) || qt1Var.W[0] || M2(qt1Var) || L2(qt1Var)) {
                            this.i5 = qt1Var.getSubtitleTextView();
                            this.j5 = E2();
                            this.c0.invalidate();
                            arrayList2.add(ObjectAnimator.ofFloat(this.r, (Property<s79, Float>) View.ALPHA, 0.0f));
                            animatorSet.playTogether(arrayList2);
                            y99Var = this.V6;
                            if (y99Var != null) {
                                y99Var.animate().alpha(0.0f).setDuration(200L).setInterpolator(m93.h).start();
                            }
                        }
                        if (this.M1 == 2) {
                            arrayList2.add(ObjectAnimator.ofFloat(this.r, (Property<s79, Float>) View.ALPHA, 0.0f));
                        }
                        animatorSet.playTogether(arrayList2);
                        y99Var = this.V6;
                        if (y99Var != null) {
                        }
                    } else {
                        q22 q22Var4 = this.v5;
                        if (q22Var4 != null && q22Var4.r() != null) {
                            ec2 r2 = this.v5.r();
                            cn.L(r2, new l49(this, r2, (byte) 11));
                            if (M2(r2) || L2(r2)) {
                                this.i5 = r2.getSubtitleTextView();
                                this.j5 = E2();
                                this.c0.invalidate();
                                arrayList2.add(ObjectAnimator.ofFloat(this.r, (Property<s79, Float>) View.ALPHA, 0.0f));
                                animatorSet.playTogether(arrayList2);
                                y99Var = this.V6;
                                if (y99Var != null) {
                                }
                            }
                        }
                        if (this.M1 == 2) {
                        }
                        animatorSet.playTogether(arrayList2);
                        y99Var = this.V6;
                        if (y99Var != null) {
                        }
                    }
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new l69(this, b));
                animatorSet.playTogether(ofFloat);
                if (this.S0 == null || (obj = this.v5) == null || (s6Var = ((org.telegram.ui.ActionBar.e) obj).getActionBar().I) == null || (i = s6Var.i(32)) == null || i.getVisibility() != 0) {
                    t7Var2 = t7Var;
                } else {
                    i.setAlpha(0.0f);
                    if (z) {
                        this.S0.setVisibility(0);
                    }
                    this.S0.setTag(i);
                    t7Var2 = i;
                }
                animatorSet.addListener(new f42(this, aVar, t7Var2, runnable, (byte) 4));
                animatorSet.setInterpolator(this.M1 == 2 ? m93.f : new DecelerateInterpolator());
                cn.h3(new bv(animatorSet, (byte) 1), 50L);
                return animatorSet;
            }
        }
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        h79 h79Var = this.a;
        if (h79Var != null) {
            h79Var.n1();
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
        s1b s1bVar;
        e99 e99Var;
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
        this.r5 = ao8.i(this.arguments.getString("vcard_phone"), false);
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
                TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(this.i1));
                this.I2 = N0;
                if (N0 == null) {
                    CountDownLatch countDownLatch = new CountDownLatch(1);
                    getMessagesStorage().a.b(new l49(this, countDownLatch, (byte) 12));
                    try {
                        countDownLatch.await();
                    } catch (Exception e2) {
                        tk4.g(e2, true);
                    }
                    if (this.I2 != null) {
                        getMessagesController().f4(this.I2, true);
                    }
                }
                da4 da4Var = this.b2;
                if (da4Var != null) {
                    da4Var.j();
                }
                if (this.I2.megagroup) {
                    n2(true);
                } else {
                    this.F1 = null;
                }
                getNotificationCenter().b(this, j38.V);
                getNotificationCenter().b(this, j38.i1);
                getNotificationCenter().b(this, j38.x2);
                getNotificationCenter().b(this, j38.d1);
                getNotificationCenter().b(this, j38.v3);
                j38.e().b(this, j38.K5);
                this.G2 = new ArrayList();
                z4(true);
                if (this.y2 == null) {
                    this.y2 = getMessagesController().O0(this.i1);
                }
                if (hh2.T(this.I2)) {
                    getMessagesController().i3(this.classGuid, this.i1, true);
                } else if (this.y2 == null) {
                    this.y2 = getMessagesStorage().H0(this.i1, false, null, false, false, 0);
                }
                m4();
                e = getUserConfig().e();
                if (this.h1 != e) {
                }
                this.v1 = true;
                s1bVar = this.U;
                if (s1bVar != null) {
                    s1bVar.b(this);
                    this.U = null;
                    s1bVar = null;
                }
                if (s1bVar == null) {
                }
                s1bVar.y.add(this);
                getNotificationCenter().b(this, 2);
                getNotificationCenter().b(this, 1);
                getNotificationCenter().b(this, j38.s);
                getNotificationCenter().b(this, j38.u);
                getNotificationCenter().b(this, j38.z5);
                getNotificationCenter().b(this, j38.F1);
                getNotificationCenter().b(this, j38.e0);
                getNotificationCenter().b(this, j38.E5);
                getNotificationCenter().b(this, j38.O5);
                getNotificationCenter().b(this, j38.o3);
                getNotificationCenter().b(this, j38.o5);
                getNotificationCenter().b(this, j38.E3);
                getNotificationCenter().b(this, j38.I3);
                getNotificationCenter().b(this, j38.g4);
                if (J2()) {
                }
                getNotificationCenter().b(this, j38.J3);
                getNotificationCenter().b(this, j38.A1);
                getNotificationCenter().b(this, j38.l3);
                getNotificationCenter().b(this, j38.M3);
                getNotificationCenter().b(this, j38.c4);
                getNotificationCenter().b(this, j38.d4);
                j38.e().b(this, j38.r4);
                C4();
                e99Var = this.d;
                if (e99Var != null) {
                }
                if (this.arguments.containsKey("preload_messages")) {
                }
                if (this.h1 != 0) {
                    getConnectionsManager().sendRequest(new TLMethod_account_getPassword(), new r69(this, (byte) 5));
                }
                setBulletinDelegate(new k00(this, (byte) 19));
                if (this.h1 != 0) {
                    getMessagesController().S0(null);
                }
                K3();
                this.c7 = !this.M0 ? cn.M(72.0f) : 0;
                this.d7 = this.M0 ? cn.M(64.0f) : 0;
                return true;
            }
            return false;
        }
        long j = this.arguments.getLong("dialog_id", 0L);
        this.l1 = j;
        if (j != 0) {
            this.H2 = getMessagesController().b1(Integer.valueOf((int) (this.l1 & 4294967295L)));
        }
        da4 da4Var2 = this.b2;
        if (da4Var2 != null) {
            da4Var2.j();
        }
        TLRPC.User a2 = getMessagesController().a2(Long.valueOf(this.h1));
        if (a2 != null) {
            getNotificationCenter().b(this, j38.N);
            getNotificationCenter().b(this, j38.u1);
            getNotificationCenter().b(this, j38.c0);
            getNotificationCenter().b(this, j38.a0);
            getNotificationCenter().b(this, j38.i0);
            getNotificationCenter().b(this, j38.F0);
            getNotificationCenter().b(this, j38.G0);
            getNotificationCenter().b(this, j38.m0);
            j38.e().b(this, j38.G4);
            this.n1 = getMessagesController().C0.indexOfKey(this.h1) >= 0;
            if (a2.bot) {
                this.v2 = true;
                x57 mediaDataController = getMediaDataController();
                long j2 = a2.id;
                mediaDataController.K0(j2, j2, true, this.classGuid, null);
            }
            this.z2 = getMessagesController().b2(this.h1);
            getMessagesController().j3(getMessagesController().a2(Long.valueOf(this.h1)), this.classGuid, true, null);
            this.F1 = null;
            if (uwc.D(a2)) {
                m06 m06Var = new m06(0, true, true);
                this.u0 = m06Var;
                m06Var.L = true;
                m06Var.a = this;
                m06Var.b = this;
                getMediaDataController().A();
                getMessagesController().p3();
                getMessagesController().s3(this.classGuid, getUserConfig().f(), true);
            }
            this.l5 = this.arguments.getInt("actionBarColor", 0);
            e = getUserConfig().e();
            if ((this.h1 != e || this.l1 == e) && !this.v1) {
                this.v1 = true;
            }
            s1bVar = this.U;
            if (s1bVar != null && s1bVar.s != this.j1) {
                s1bVar.b(this);
                this.U = null;
                s1bVar = null;
            }
            if (s1bVar == null) {
                s1bVar = new s1b(this);
                this.U = s1bVar;
            }
            s1bVar.y.add(this);
            getNotificationCenter().b(this, 2);
            getNotificationCenter().b(this, 1);
            getNotificationCenter().b(this, j38.s);
            getNotificationCenter().b(this, j38.u);
            getNotificationCenter().b(this, j38.z5);
            getNotificationCenter().b(this, j38.F1);
            getNotificationCenter().b(this, j38.e0);
            getNotificationCenter().b(this, j38.E5);
            getNotificationCenter().b(this, j38.O5);
            getNotificationCenter().b(this, j38.o3);
            getNotificationCenter().b(this, j38.o5);
            getNotificationCenter().b(this, j38.E3);
            getNotificationCenter().b(this, j38.I3);
            getNotificationCenter().b(this, j38.g4);
            if (J2()) {
                qc D0 = getMessagesController().D0();
                D0.g();
                D0.h();
            }
            getNotificationCenter().b(this, j38.J3);
            getNotificationCenter().b(this, j38.A1);
            getNotificationCenter().b(this, j38.l3);
            getNotificationCenter().b(this, j38.M3);
            getNotificationCenter().b(this, j38.c4);
            getNotificationCenter().b(this, j38.d4);
            j38.e().b(this, j38.r4);
            C4();
            e99Var = this.d;
            if (e99Var != null) {
                e99Var.f();
            }
            if (this.arguments.containsKey("preload_messages")) {
                getMessagesController().r0(this.h1, 0, null);
            }
            if (this.h1 != 0 && uwc.D(getMessagesController().a2(Long.valueOf(this.h1)))) {
                getConnectionsManager().sendRequest(new TLMethod_account_getPassword(), new r69(this, (byte) 5));
            }
            setBulletinDelegate(new k00(this, (byte) 19));
            if (this.h1 != 0 && uwc.D(getMessagesController().a2(Long.valueOf(this.h1))) && !this.v1) {
                getMessagesController().S0(null);
            }
            K3();
            this.c7 = !this.M0 ? cn.M(72.0f) : 0;
            this.d7 = this.M0 ? cn.M(64.0f) : 0;
            return true;
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        f79 f79Var = this.R;
        if (f79Var != null) {
            f79Var.R0();
        }
        s1b s1bVar = this.U;
        if (s1bVar != null) {
            s1bVar.b(this);
        }
        s1b s1bVar2 = this.U;
        if (s1bVar2 != null) {
            s1bVar2.y.remove(this);
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, j38.s);
        getNotificationCenter().n(this, j38.u);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, j38.z5);
        getNotificationCenter().n(this, j38.F1);
        getNotificationCenter().n(this, j38.e0);
        getNotificationCenter().n(this, j38.E5);
        getNotificationCenter().n(this, j38.O5);
        getNotificationCenter().n(this, j38.o3);
        getNotificationCenter().n(this, j38.o5);
        getNotificationCenter().n(this, j38.E3);
        getNotificationCenter().n(this, j38.I3);
        getNotificationCenter().n(this, j38.g4);
        getNotificationCenter().n(this, j38.J3);
        getNotificationCenter().n(this, j38.A1);
        getNotificationCenter().n(this, j38.l3);
        getNotificationCenter().n(this, j38.M3);
        getNotificationCenter().n(this, j38.c4);
        getNotificationCenter().n(this, j38.d4);
        j38.e().n(this, j38.r4);
        r79 r79Var = this.r0;
        if (r79Var != null) {
            r79Var.K();
        }
        ha9 ha9Var = this.q0;
        if (ha9Var != null) {
            ha9Var.c();
        }
        this.r6 = null;
        if (this.h1 != 0) {
            getNotificationCenter().n(this, j38.u1);
            getNotificationCenter().n(this, j38.N);
            getNotificationCenter().n(this, j38.c0);
            getNotificationCenter().n(this, j38.a0);
            getNotificationCenter().n(this, j38.i0);
            getNotificationCenter().n(this, j38.F0);
            getNotificationCenter().n(this, j38.G0);
            getNotificationCenter().n(this, j38.m0);
            j38.e().n(this, j38.G4);
            getMessagesController().m1.remove(Long.valueOf(this.h1));
        } else if (this.i1 != 0) {
            j38.e().n(this, j38.K5);
            getNotificationCenter().n(this, j38.v3);
            getNotificationCenter().n(this, j38.V);
            getNotificationCenter().n(this, j38.i1);
            getNotificationCenter().n(this, j38.x2);
            getNotificationCenter().n(this, j38.d1);
        }
        q79 q79Var = this.i0;
        if (q79Var != null) {
            q79Var.setImageDrawable(null);
        }
        m06 m06Var = this.u0;
        if (m06Var != null) {
            m06Var.c();
        }
        w79 w79Var = this.h5;
        if (w79Var != null) {
            w79Var.c();
        }
        v99 v99Var = this.C2;
        if (v99Var != null && this.B2) {
            v99Var.b(true);
            this.C2 = null;
        }
        m91 m91Var = this.M5;
        if (m91Var != null) {
            this.M5 = null;
            cn.g3(m91Var);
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
        m06 m06Var = this.u0;
        if (m06Var != null) {
            m06Var.i();
        }
        da4 da4Var = this.b2;
        if (da4Var != null) {
            da4Var.h();
        }
        f79 f79Var = this.R;
        if (f79Var != null) {
            f79Var.w();
            i0b i0bVar = f79Var.M;
            if (i0bVar != null) {
                i0bVar.e = false;
                if (i0bVar.c != null) {
                    i0bVar.a.onPause();
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        boolean z;
        boolean z2;
        m06 m06Var = this.u0;
        if (m06Var != null) {
            m06Var.j(i, strArr, iArr);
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
                d8d.h(getParentActivity(), null, i);
                return;
            } else {
                d8d.l(this.I2, null, getMessagesController().h1(this.i1, false, null) == null, null, getParentActivity(), this, getAccountInstance());
                return;
            }
        }
        TLRPC.User a2 = getMessagesController().a2(Long.valueOf(this.h1));
        if (a2 == null) {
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
            d8d.h(getParentActivity(), null, i);
            return;
        }
        boolean z3 = i == 102;
        TLRPC.UserFull userFull = this.z2;
        d8d.m(a2, z3, userFull != null && userFull.video_calls_available, getParentActivity(), this.z2, getAccountInstance());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        TLRPC.User a2;
        x79 x79Var;
        super.onResume();
        f79 f79Var = this.R;
        if (f79Var != null) {
            f79Var.U0 = true;
            u1b u1bVar = f79Var.n;
            if (u1bVar != null) {
                u1bVar.f();
            }
            n1b n1bVar = f79Var.s;
            if (n1bVar != null) {
                n1bVar.f();
            }
            o1b o1bVar = f79Var.r;
            if (o1bVar != null) {
                o1bVar.X(false);
            }
            for (int i = 0; i < f79Var.b0.length; i++) {
                f79Var.O(i);
            }
            i0b i0bVar = f79Var.M;
            if (i0bVar != null) {
                i0bVar.e = true;
                if (i0bVar.c != null) {
                    i0bVar.a.onResume();
                }
            }
        }
        I2();
        e99 e99Var = this.d;
        if (e99Var != null) {
            this.f5 = true;
            e99Var.f();
        }
        if (!((ActionBarLayout) this.parentLayout).w() && (x79Var = this.X) != null && x79Var.getVisibility() == 0) {
            this.X.setVisibility(8);
            this.X.setBackground(null);
        }
        m06 m06Var = this.u0;
        if (m06Var != null) {
            m06Var.k();
            setParentActivityTitle(xo6.M0(2131745048, null));
        }
        B4(true);
        View view = this.fragmentView;
        if (view != null) {
            view.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 9));
        }
        kv1 kv1Var = this.f;
        if (kv1Var != null) {
            setParentActivityTitle(kv1Var.getText());
        }
        if (this.h1 != 0 && (a2 = getMessagesController().a2(Long.valueOf(this.h1))) != null && a2.photo == null && this.T1 >= r2()) {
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
        da4 da4Var = this.b2;
        if (da4Var != null) {
            da4Var.a();
        }
        v4();
        k3(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            this.C0.setColor(l8c.u0(l8c.c6, this.D0));
            d4();
            G4();
            O1();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        v4b v4bVar;
        if (z && (v4bVar = this.simpleActionBar) != null) {
            v4bVar.setAlpha(1.0f);
        }
        if (z) {
            if (!z2) {
                byte b = this.M1;
                if (b != 0 && this.P1) {
                    if (b == 1) {
                        this.o2 = 0.0f;
                        yeb yebVar = this.W;
                        if (yebVar != null) {
                            yebVar.setParentExpanded(0.0f);
                        }
                        f69 f69Var = this.d0;
                        if (f69Var != null) {
                            f69Var.setParentExpanded(0.0f);
                        }
                        N3(0.0f);
                        lc9 lc9Var = this.f0;
                        if (lc9Var != null) {
                            lc9Var.setParentExpanded(0.0f);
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
            x79 x79Var = this.X;
            if (x79Var != null && x79Var.getVisibility() == 0) {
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
        x79 x79Var = this.X;
        if (x79Var == null || x79Var.getVisibility() != 0) {
            return;
        }
        x79 x79Var2 = this.X;
        if (z) {
            x79Var2.setAlpha(1.0f - f);
        } else {
            x79Var2.setAlpha(f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        ImageView imageView;
        f69 f69Var;
        super.onTransitionAnimationStart(z, z2);
        this.w6 = z;
        if (z && (f69Var = this.d0) != null) {
            ArrayList arrayList = f69Var.a;
            if (f69Var.I == 6) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    c69 c69Var = (c69) arrayList.get(i);
                    vj9 vj9Var = c69Var.k;
                    if (vj9Var != null) {
                        if (c69Var.a == 15) {
                            vj9Var.I(14);
                        } else {
                            vj9Var.I(0);
                        }
                        c69Var.k.start();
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
                    f69 f69Var2 = this.d0;
                    if (f69Var2 != null) {
                        this.r6[3] = f69Var2.getAlpha();
                    }
                    vb9 vb9Var = this.z0;
                    if (vb9Var != null) {
                        float[] fArr2 = this.r6;
                        fArr2[4] = vb9Var.r;
                        fArr2[5] = vb9Var.s;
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
                    ws5 ws5Var = this.W6;
                    if (ws5Var != null) {
                        ws5Var.f(true);
                    }
                }
            }
        }
        if (z) {
            if (this.u0 != null) {
                this.b5 = getNotificationCenter().p(new int[]{j38.r, j38.s, j38.Y, j38.Z, j38.G0, j38.A4}, this.b5, true);
            } else {
                this.b5 = getNotificationCenter().p(new int[]{j38.r, j38.s, j38.Y, j38.Z, j38.A4}, this.b5, true);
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
        TLRPC.UserFull userFull = this.z2;
        if (userFull == null || !uwc.c(userFull)) {
            if (this.I2 != null) {
                ys5.h.a();
            }
            showDialog(new c95(getParentActivity(), this.currentAccount, a(), null, null));
        } else {
            org.telegram.ui.ActionBar.e T = LaunchActivity.T();
            if (T != null) {
                y50.w(xo6.a0(null, null, 2131743188, km3.s(a())), d61.b0(T), R.raw.error, 36);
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
            wga wgaVar = this.c0;
            if (wgaVar == null || this.U1 == Q1) {
                return;
            }
            this.U1 = Q1;
            wgaVar.invalidate();
        }
    }

    public final int q2() {
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        return org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + ((aVar == null || !aVar.getOccupyStatusBar()) ? 0 : cn.m);
    }

    public final void q3(boolean z) {
        boolean[] zArr = {true};
        getMessagesController().k(this.I2.id, getUserConfig().f(), null, this, true, new f57((Object) this, z, (Object) zArr, (byte) 16), new vh((Object) this, (Object) zArr, z, (Object) this.parentLayout.getLastFragment(), (byte) 5));
        j38.e().k(j38.R4, new Object[0]);
    }

    public final void q4() {
        float f = 0.0f;
        if (!this.t1 && !this.J1) {
            int k2 = k2();
            f = k2 > 0 ? qhf.a(1.0f - (this.T1 / k2), 0.0f, 1.0f) : qhf.a((this.g2 - 0.6f) / 0.4f, 0.0f, 1.0f);
        }
        float f2 = this.R5;
        if (f2 != f) {
            boolean z = ((f2 > 0.5f ? 1 : (f2 == 0.5f ? 0 : -1)) > 0) != ((f > 0.5f ? 1 : (f == 0.5f ? 0 : -1)) > 0);
            this.R5 = f;
            kv1 kv1Var = this.f;
            if (kv1Var != null) {
                kv1Var.setTextColor(this.U5);
            }
            s79 s79Var = this.r;
            if (s79Var != null) {
                s79Var.setTextColor(this.V5);
            }
            j4();
            if (z) {
                j38.e().k(j38.A4, Boolean.TRUE);
            }
            t99 t99Var = this.g1;
            if (t99Var != null) {
                t99Var.invalidate();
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
    
        if (r18 <= cn.M(76.0f)) goto L23;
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
        boolean s2 = getMessagesController().s2(j3, this.j1, null);
        if (z) {
            if (this.t1 || s2) {
                boolean z2 = !s2;
                getNotificationsController().G(j3, this.j1, z2);
                d61.A(this, z2, null).j();
                m4();
                this.d0.setNotifications(s2);
                return;
            }
        } else if (xo6.a0) {
        }
        if (xo6.a0 || f < view.getMeasuredWidth() - cn.M(76.0f)) {
            yg2 yg2Var = new yg2(getParentActivity(), this.currentAccount, null, true, new pl2((Object) this, j3, (byte) 6), this.D0);
            yg2Var.e(j3, this.j1, this.w5);
            if (cn.S1()) {
                ViewGroup view2 = this.parentLayout.getView();
                f3 = view2.getX() + view2.getPaddingLeft() + f;
                f4 = view2.getY() + view2.getPaddingTop() + f2;
            } else {
                f3 = f;
                f4 = f2;
            }
            if (z) {
                f4 += this.d0.getHeight() - cn.M(12.0f);
            }
            yg2Var.d(this, view, f3, f4, z);
            return;
        }
        u48 u48Var = (u48) view;
        boolean z3 = u48Var.e.h;
        boolean z4 = !z3;
        boolean x = getNotificationsController().x(j3, null, false, false);
        String p = h58.p(j3, this.j1, false);
        int i = this.currentAccount;
        if (z3) {
            SharedPreferences.Editor edit = pq7.v1(i).c4.edit();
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
            SharedPreferences.Editor edit2 = pq7.v1(i).c4.edit();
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
        m4();
        getNotificationsController().c0(j3, this.j1, true);
        u48Var.setChecked(z4);
        y4(true);
    }

    public final void r4() {
        f79 f79Var = this.R;
        if (f79Var == null || this.n6 == 0) {
            return;
        }
        int i = 0;
        if (f79Var.isAttachedToWindow()) {
            int max = Math.max(0, this.R.getTopPanelShift()) + (this.P5 ? cn.M(44.0f) : 0);
            i = this.R.getParent() == this.a ? Math.max(0, max - Math.max(0, (int) this.R.getY())) : max;
        }
        int i2 = this.n6 + i;
        R3(i2, this.S5);
        R3(i2, this.l6);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        m06 m06Var = this.u0;
        if (m06Var != null) {
            m06Var.f = bundle.getString("path");
        }
    }

    public final int s2() {
        return k2() == 0 ? cn.M(168.0f) : cn.M(152.0f);
    }

    public final void s3() {
        String str;
        TLRPC.UserFull userFull;
        try {
            if (this.h1 != 0) {
                TLRPC.User a2 = getMessagesController().a2(Long.valueOf(this.h1));
                if (a2 == null) {
                    return;
                }
                if (this.J2 == null || (userFull = this.z2) == null || TextUtils.isEmpty(userFull.about)) {
                    str = String.format("https://" + getMessagesController().S2 + "/%s", uwc.p(a2));
                } else {
                    str = String.format("%s https://" + getMessagesController().S2 + "/%s", this.z2.about, uwc.p(a2));
                }
            } else if (this.i1 != 0) {
                TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(this.i1));
                if (N0 == null) {
                    return;
                }
                TLRPC.ChatFull chatFull = this.y2;
                if (chatFull == null || TextUtils.isEmpty(chatFull.about)) {
                    str = String.format("https://" + getMessagesController().S2 + "/%s", hh2.K(N0, false));
                } else {
                    str = String.format("%s\nhttps://" + getMessagesController().S2 + "/%s", this.y2.about, hh2.K(N0, false));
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
            startActivityForResult(Intent.createChooser(intent, xo6.M0(2131752925, null)), 500);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    public final void s4() {
        if (this.S5 == null || this.l6 == null) {
            return;
        }
        f79 f79Var = this.R;
        boolean z = f79Var != null && f79Var.getParent() == this.a && this.R.isAttachedToWindow();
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
        m06 m06Var = this.u0;
        if (m06Var == null || (str = m06Var.f) == null) {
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
        v4b v4bVar = this.simpleActionBar;
        if (v4bVar != null) {
            v4bVar.setAlpha(f);
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.getBackButton().setTranslationX(cn.V1(z2(cn.M(2.0f), 2, this.actionBar.getBackButton()), cn.M(2.0f), f));
        }
        if (this.M1 == 2) {
            this.i0.setProgressToExpand(f);
            f69 f69Var = this.d0;
            if (f69Var != null) {
                f69Var.setParentExpanded(f);
            }
            N3(f);
            lc9 lc9Var = this.f0;
            if (lc9Var != null) {
                lc9Var.setParentExpanded(f);
            }
            yeb yebVar = this.W;
            if (yebVar != null) {
                yebVar.setParentExpanded(f);
            }
            e4();
            x4();
        }
        this.a.setAlpha(f);
        this.a.setTranslationX(cn.M(48.0f) - (cn.M(48.0f) * f));
        if (this.M1 != 2 || (u0 = this.v0) == 0) {
            if (this.h1 == 0) {
                if (hh2.S(this.currentAccount, this.i1)) {
                    boolean z = this.I2.megagroup;
                }
            }
            h8c h8cVar = this.D0;
            int[][] iArr = le0.L;
            u0 = l8c.u0(l8c.U6, h8cVar);
        }
        int i = this.l5;
        if (i == 0) {
            i = l8c.u0(l8c.m8, this.D0);
        }
        this.g1.setBackgroundColor(or2.f(f, or2.p(i, 0), u0));
        rdc rdcVar = this.p0;
        int f2 = or2.f(f, i, u0);
        rdcVar.k = true;
        rdcVar.b.setColor(f2);
        if (this.B6 != null) {
            u02 = -1;
        } else {
            if (this.h1 == 0) {
                if (hh2.S(this.currentAccount, this.i1)) {
                    boolean z2 = this.I2.megagroup;
                }
            }
            h8c h8cVar2 = this.D0;
            int[][] iArr2 = le0.L;
            u02 = l8c.u0(l8c.a8, h8cVar2);
        }
        this.actionBar.L(or2.f(this.W1, l8c.u0(l8c.p8, this.D0), u02), false);
        int u04 = this.B6 == null ? l8c.u0(l8c.ei, this.D0) : -1;
        int u05 = l8c.u0(l8c.u8, this.D0);
        kv1 kv1Var = this.f;
        if (kv1Var != null && this.M1 != 2) {
            kv1Var.setTextColor(or2.f(f, u05, u04));
        }
        boolean[] zArr = this.N0;
        if (zArr[0]) {
            u03 = l8c.u0(l8c.ki, this.D0);
        } else {
            if (this.h1 == 0) {
                if (hh2.S(this.currentAccount, this.i1)) {
                    boolean z3 = this.I2.megagroup;
                }
            }
            h8c h8cVar3 = this.D0;
            int[][] iArr3 = le0.L;
            u03 = l8c.u0(l8c.b8, h8cVar3);
        }
        int u06 = l8c.u0(zArr[0] ? l8c.ja : l8c.v8, this.D0);
        s79 s79Var = this.r;
        if (s79Var != null && this.M1 != 2) {
            s79Var.setTextColor(or2.f(f, u06, N1(u03, Boolean.valueOf(zArr[0]))));
        }
        this.T1 = this.V1 * f;
        long j = this.h1;
        if (j == 0) {
            j = this.i1;
        }
        h8c h8cVar4 = this.D0;
        int[][] iArr4 = le0.L;
        int u07 = l8c.u0(l8c.j8[le0.d(j)], h8cVar4);
        long j2 = this.h1;
        if (j2 == 0) {
            j2 = this.i1;
        }
        int c = le0.c(j2);
        if (u07 != c) {
            this.t0.g(or2.f(f, c, u07));
            this.i0.invalidate();
        }
        int i2 = this.m5;
        if (i2 != 0) {
            setNavigationBarColor(or2.f(f, i2, getNavigationBarColor()));
        }
        this.g1.invalidate();
        k3(true);
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        y89 y89Var = this.x6;
        if (y89Var != null) {
            y89Var.invalidate();
        }
        if (a() > 0) {
            q79 q79Var = this.i0;
            if (q79Var != null) {
                q79Var.setProgressToStoriesInsets(this.W1);
            }
            t79 t79Var = this.y0;
            if (t79Var != null) {
                t79Var.setProgressToStoriesInsets(this.W1);
            }
            vb9 vb9Var = this.z0;
            if (vb9Var != null) {
                vb9Var.setProgressToStoriesInsets(this.W1);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setParentLayout(hx5 hx5Var) {
        super.setParentLayout(hx5Var);
        da4 da4Var = this.b2;
        if (da4Var != null) {
            da4Var.h();
            this.b2 = null;
        }
        if (hx5Var == null || hx5Var.getParentActivity() == null) {
            return;
        }
        this.b2 = new da4(hx5Var.getParentActivity().getWindow(), new g69(this, (byte) 0));
    }

    @Override // aq3
    public final boolean t(gq3 gq3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, qkc qkcVar) {
        long j = ((dt7) arrayList.get(0)).a;
        Bundle m = ax2.m("scrollToTopOnResume", true);
        if (km3.B(j)) {
            m.putInt("enc_id", (int) (4294967295L & j));
        } else if (km3.D(j)) {
            m.putLong("user_id", j);
        } else if (km3.y(j)) {
            m.putLong("chat_id", -j);
        }
        if (!getMessagesController().C(m, gq3Var, null, null)) {
            return false;
        }
        j38 notificationCenter = getNotificationCenter();
        int i3 = j38.s;
        notificationCenter.n(this, i3);
        getNotificationCenter().k(i3, new Object[0]);
        presentFragment(new yx1(m), true);
        removeSelfFromStack();
        getSendMessagesHelper().q0(cqa.g(getMessagesController().a2(Long.valueOf(this.h1)), j, null, null, null, null, z2, i, i2));
        if (!TextUtils.isEmpty(charSequence)) {
            eqa.Z(k5.a(this.currentAccount), charSequence, j, 0L, z2, i, i2);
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
            presentFragment(new mh9(bundle));
            return;
        }
        if (view2.getTag() == null || ((Integer) view2.getTag()).intValue() != this.Y2) {
            return;
        }
        if (this.h1 == getUserConfig().e()) {
            presentFragment(new PremiumPreviewFragment(0, "my_profile_gift"));
        } else if (uwc.c(this.z2)) {
            y50.w(xo6.a0(null, null, 2131743188, km3.s(this.h1)), d61.b0(this), R.raw.error, 36);
        } else {
            showDialog(new c95(getParentActivity(), this.currentAccount, this.h1, null, null));
        }
    }

    public final void t4() {
        if (this.simpleActionBar == null || this.X5 == null) {
            return;
        }
        ba9 ba9Var = this.a6;
        if (ba9Var != null) {
            float t2 = t2();
            if (ba9Var.m != t2) {
                ba9Var.m = t2;
                ba9Var.b();
            }
        }
        int f = or2.f(t2(), this.T5, l8c.u0(l8c.A6, this.D0));
        if (this.W5 != f) {
            this.W5 = f;
            this.simpleActionBar.c0(f, false);
        }
        int i = this.Y5.i();
        if (this.c6 != i) {
            this.c6 = i;
            this.simpleActionBar.g0();
        }
    }

    public final float u2(float f, float f2) {
        this.Q6 = f;
        this.S6 = f2;
        byte b = this.M1;
        float l = Utilities.l(b == 2 ? 1.0f : (this.W1 >= 1.0f || b == 0) ? this.o2 : 0.0f);
        yeb yebVar = this.W;
        return Math.max(0.0f, (B2() + this.D5) * l) + rl4.z(1.0f, l, f2 * (yebVar != null ? yebVar.getVisibilityFactor() : 0.0f), f);
    }

    public final void u3() {
        vj9 vj9Var;
        if (this.h1 == 0) {
            z3();
            return;
        }
        if (this.u0 == null) {
            y3();
            return;
        }
        TLRPC.User a2 = pq7.v1(this.currentAccount).a2(Long.valueOf(hwc.h(this.currentAccount).e()));
        if (a2 == null) {
            a2 = hwc.h(this.currentAccount).f();
        }
        if (a2 != null) {
            m06 m06Var = this.u0;
            TLRPC.UserProfilePhoto userProfilePhoto = a2.photo;
            m06Var.n((userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) ? false : true, new fj6(this, (byte) 26), new fr8(this, (byte) 3), 0);
            this.Y.I(0);
            this.Y.L(43);
            this.Z.I(0);
            this.Z.L(43);
            f69 f69Var = this.d0;
            if (f69Var != null) {
                c69 i = f69.i(14, f69Var.a);
                if (i != null && (vj9Var = i.k) != null) {
                    vj9Var.start();
                }
            } else {
                this.s.d();
            }
            c5c c5cVar = this.Q2;
            if (c5cVar != null) {
                c5cVar.getImageView().d();
            }
        }
    }

    public final void u4(boolean z) {
        f79 f79Var;
        if (this.W0 != null) {
            boolean z2 = false;
            boolean z3 = !this.j6 && ((f79Var = this.R) == null || !f79Var.u0());
            boolean z4 = this.t2;
            S3(this.T0, z3 && !z4 && this.P0, z);
            S3(this.U0, z3 && !z4 && this.Q0, z);
            S3(this.V0, z3 && this.R0, z);
            f79 f79Var2 = this.R;
            boolean z5 = (f79Var2 == null || f79Var2.h == null || !f79Var2.h0(f79Var2.getClosestTab()) || this.R.u0()) ? false : true;
            S3(this.W0, z3, z && !z5);
            f79 f79Var3 = this.R;
            if (f79Var3 != null) {
                boolean z6 = this.j6;
                if (z && !z5) {
                    z2 = true;
                }
                if (f79Var3.f2 != z6) {
                    f79Var3.f2 = z6;
                    f79Var3.B(z, z2);
                }
            }
        }
    }

    @Override // aq3
    public final boolean v(gq3 gq3Var) {
        return false;
    }

    public final float v2(float f) {
        this.T6 = f;
        byte b = this.M1;
        return rl4.z(1.0f, Utilities.l(b == 2 ? 1.0f : (this.W1 >= 1.0f || b == 0) ? this.o2 : 0.0f), this.W != null ? this.W.getVisibilityFactor() * cn.M(3.0f) : 0.0f, f);
    }

    public final void v3() {
        Bundle m = ax2.m("addToGroup", true);
        m.putLong("chatId", this.I2.id);
        ep5 ep5Var = new ep5(m);
        TLRPC.ChatFull chatFull = this.y2;
        ep5Var.M = chatFull;
        if (chatFull != null && chatFull.participants != null) {
            mv6 mv6Var = new mv6();
            for (int i = 0; i < this.y2.participants.participants.size(); i++) {
                mv6Var.k(this.y2.participants.participants.get(i).user_id, null);
            }
            ep5Var.N = mv6Var;
        }
        ep5Var.y = new g69(this, (byte) 9);
        presentFragment(ep5Var);
    }

    public final void v4() {
        TLRPC.User a2;
        if (!this.v1 || this.a1 == null || this.Z0 == null || (a2 = getMessagesController().a2(Long.valueOf(this.h1))) == null) {
            return;
        }
        boolean z = uwc.p(a2) != null;
        this.a1.setIcon(z ? R.drawable.menu_username_change : R.drawable.menu_username_set);
        this.a1.setText(xo6.M0(z ? 2131746181 : 2131746180, null));
        this.Z0.setVisibility(uwc.p(a2) == null ? 8 : 0);
    }

    public final g93 w2() {
        g93 g93Var = this.N;
        if (g93Var != null) {
            return g93Var;
        }
        Drawable mutate = getParentActivity().getDrawable(R.drawable.msg_premium_liststar).mutate();
        this.H = mutate;
        mutate.setColorFilter(l8c.u0(l8c.ii, this.D0), PorterDuff.Mode.MULTIPLY);
        g93 g93Var2 = new g93(this.H, getParentActivity().getDrawable(R.drawable.msg_premium_prolfilestar).mutate());
        this.N = g93Var2;
        return g93Var2;
    }

    public final void w3() {
        if (getParentActivity() == null) {
            return;
        }
        new nc(getParentActivity(), this.currentAccount, new i69(this, (byte) 0), this.D0).show();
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
            h79 h79Var = this.a;
            if (h79Var.K) {
                h79Var.post(new ad8((byte) 3, (Object) this, z));
                return;
            }
            return;
        }
        q89 q89Var = new q89(this);
        q89Var.a = this.R2;
        q89Var.e(q89Var.b);
        ArrayList arrayList = q89Var.d;
        arrayList.clear();
        ArrayList arrayList2 = q89Var.e;
        arrayList2.clear();
        arrayList.addAll(this.c5);
        arrayList2.addAll(this.d5);
        q89Var.f = this.F4;
        q89Var.g = this.G4;
        if (z) {
            z4(false);
        }
        G3();
        C4();
        q89Var.e(q89Var.c);
        try {
            v28.a(q89Var, true).c(this.d);
        } catch (Exception e) {
            tk4.g(e, true);
            this.d.f();
        }
        int i = this.F6;
        if (i >= 0) {
            this.c.g1(i, this.G6 - this.a.getPaddingTop());
        }
        cn.Z3(this.a);
    }

    @Override // q0b
    public final boolean x() {
        return this.w6;
    }

    public final float x2() {
        ec2 r;
        p5b titleTextView;
        q22 q22Var = this.v5;
        if (q22Var == null || q22Var.r() == null || this.f == null || this.r == null || (titleTextView = (r = this.v5.r()).getTitleTextView()) == null || !(r.getSubtitleTextView() instanceof p5b)) {
            return 0.0f;
        }
        p5b p5bVar = (p5b) r.getSubtitleTextView();
        View A2 = A2();
        RectF rectF = this.z6;
        if (!c6d.c(titleTextView, A2, rectF)) {
            return 0.0f;
        }
        float textOffsetY = rectF.top + titleTextView.getTextOffsetY();
        if (c6d.c(p5bVar, A2, rectF)) {
            return ((rectF.top + p5bVar.getTextOffsetY()) - textOffsetY) - ((D2(this.r) + this.r.getY()) - (D2(this.f) + this.f.getY()));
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
        TLRPC.Chat N0;
        TLRPC.ChatPhoto chatPhoto;
        TLRPC.FileLocation fileLocation;
        TLRPC.VideoSize z2;
        TLRPC.ChatFull chatFull;
        TLRPC.FileLocation fileLocation2;
        TLRPC.VideoSize z3;
        TLRPC.UserFull userFull;
        TLRPC.Photo photo;
        if (this.a.getScrollState() != 1 || z) {
            r79 r79Var = this.r0;
            int realPosition = r79Var != null ? r79Var.getRealPosition() : 0;
            r79 r79Var2 = this.r0;
            xz5 xz5Var = null;
            xz5 G = r79Var2 != null ? r79Var2.G(realPosition) : null;
            r79 r79Var3 = this.r0;
            TLRPC.Photo F = r79Var3 != null ? r79Var3.F(realPosition) : null;
            long j = this.h1;
            d89 d89Var = this.z5;
            if (j == 0) {
                if (this.i1 == 0 || (chatPhoto = (N0 = getMessagesController().N0(Long.valueOf(this.i1))).photo) == null || chatPhoto.photo_big == null) {
                    return;
                }
                PhotoViewer.r0().U1(null, this, null);
                TLRPC.ChatPhoto chatPhoto2 = N0.photo;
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
                if (F != null && !F.video_sizes.isEmpty() && (z2 = ok4.z(1000, F.video_sizes)) != null) {
                    xz5Var = xz5.j(z2, F);
                }
                PhotoViewer.r0().n1(null, fileLocation3, G, xz5Var, null, null, null, 0, d89Var, null, 0L, 0L, 0L, true, null, null);
                return;
            }
            TLRPC.User a2 = getMessagesController().a2(Long.valueOf(this.h1));
            TLRPC.UserProfilePhoto userProfilePhoto = a2.photo;
            if (userProfilePhoto == null || userProfilePhoto.photo_big == null) {
                return;
            }
            PhotoViewer.r0().U1(null, this, null);
            TLRPC.UserProfilePhoto userProfilePhoto2 = a2.photo;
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
                boolean z4 = photo instanceof TLRPC.TL_photo;
                if (!z4 || photo.id != userProfilePhoto2.photo_id) {
                    TLRPC.Photo photo3 = userFull.fallback_photo;
                    if ((photo3 instanceof TLRPC.TL_photo) && photo3.id == userProfilePhoto2.photo_id) {
                        F = photo3;
                    }
                }
                F = photo;
            }
            if (F != null && !F.video_sizes.isEmpty() && (z3 = ok4.z(1000, F.video_sizes)) != null) {
                xz5Var = xz5.j(z3, F);
            }
            PhotoViewer.r0().n1(null, fileLocation4, G, xz5Var, null, null, null, 0, d89Var, null, 0L, 0L, 0L, true, null, null);
        }
    }

    public final void x4() {
        if (this.f0 == null || this.r == null) {
            return;
        }
        int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? cn.m : 0);
        boolean z = this.J1;
        if (z && this.M1 == 2 && this.b0 != null) {
            this.f0.setAlpha(this.W1);
            this.f0.f(cn.M(74.0f) + this.a.getMeasuredWidth(), k2() - cn.M(74.0f));
            return;
        }
        if (z) {
            this.f0.setAlpha(this.W1);
        }
        float f = currentActionBarHeight;
        float M = this.T1 + f + cn.M(74.0f);
        float min = Math.min(k2(), M - f);
        this.f0.f(M - min, min - cn.M(74.0f));
    }

    @Override // rw6
    public final void y() {
        this.a.E0(0);
    }

    public final float y2(int i) {
        View subtitleTextView;
        p5b p5bVar;
        q22 q22Var = this.v5;
        if (q22Var == null || (q22Var instanceof yx1) || q22Var.r() == null) {
            return 1.0f;
        }
        ec2 r = this.v5.r();
        if (i == 0) {
            subtitleTextView = r.getTitleTextView();
            p5bVar = this.f;
        } else {
            subtitleTextView = r.getSubtitleTextView();
            p5bVar = this.r;
        }
        float textSize = p5bVar.getPaint().getTextSize();
        if (!(subtitleTextView instanceof p5b) || textSize <= 0.0f) {
            return 1.0f;
        }
        return ((p5b) subtitleTextView).getPaint().getTextSize() / textSize;
    }

    public final void y3() {
        TLRPC.User a2;
        if (this.h1 == 0 || i2() || (a2 = getMessagesController().a2(Long.valueOf(this.h1))) == null || (a2 instanceof TLRPC.TL_userEmpty)) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", this.h1);
        if (getMessagesController().C(bundle, this, null, null)) {
            boolean z = this.arguments.getBoolean("removeFragmentOnChatOpen", true);
            if (!cn.S1() && z) {
                j38 notificationCenter = getNotificationCenter();
                int i = j38.s;
                notificationCenter.n(this, i);
                getNotificationCenter().k(i, new Object[0]);
            }
            int i2 = getArguments().getInt("nearby_distance", -1);
            if (i2 >= 0) {
                bundle.putInt("nearby_distance", i2);
            }
            yx1 yx1Var = new yx1(bundle);
            x57 mediaDataController = getMediaDataController();
            TLRPC.Document document = mediaDataController.C0;
            mediaDataController.q1();
            yx1Var.ja = document;
            yx1Var.ka = false;
            presentFragment(yx1Var, z);
            if (!cn.S1() || this.M0) {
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
        e99 e99Var;
        if (z && (i = this.R3) >= 0 && (e99Var = this.d) != null) {
            e99Var.g(i);
        }
        f69 f69Var = this.d0;
        if (f69Var == null || this.v1) {
            return;
        }
        SharedPreferences sharedPreferences = pq7.v1(this.currentAccount).c4;
        long j = this.l1;
        if (j == 0) {
            j = this.h1;
            if (j == 0) {
                j = -this.i1;
            }
        }
        long j2 = j;
        boolean z2 = false;
        String p = h58.p(j2, this.j1, false);
        boolean contains = sharedPreferences.contains("notify2_" + p);
        int f = yz6.f("notify2_", p, sharedPreferences, 0);
        int f2 = yz6.f("notifyuntil_", p, sharedPreferences, 0);
        if (f != 3 || f2 == Integer.MAX_VALUE) {
            if (f == 0) {
                if (!contains) {
                    z2 = getNotificationsController().x(j2, null, false, false);
                }
                z2 = true;
            }
        }
        f69Var.setNotifications(z2);
    }

    public final float z2(float f, int i, View view) {
        float left;
        int paddingLeft;
        q22 q22Var = this.v5;
        if (q22Var != null && ((!(q22Var instanceof yx1) || i != 2) && this.fragmentView != null && (view.getParent() instanceof View))) {
            ec2 r = this.v5.r();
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
                if (c6d.c(view2, A2, rectF)) {
                    float f2 = rectF.left;
                    if (c6d.c((View) view.getParent(), this.fragmentView, rectF)) {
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
        TLRPC.ChatFull chatFull = this.y2;
        if (chatFull == null || chatFull.linked_chat_id == 0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", this.y2.linked_chat_id);
        if (getMessagesController().C(bundle, this, null, null)) {
            presentFragment(new yx1(bundle));
        }
    }

    public final void z4(boolean z) {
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
                TLRPC.User a2 = getMessagesController().a2(Long.valueOf(this.y2.participants.participants.get(i2).user_id));
                if (a2 != null && (userStatus = a2.status) != null && ((userStatus.expires > currentTime || a2.id == getUserConfig().e()) && a2.status.expires > 10000)) {
                    this.F2++;
                }
                this.G2.add(Integer.valueOf(i2));
                if (a2 != null) {
                    if (a2.bot) {
                        i = -110;
                    } else if (a2.self) {
                        i = 50000 + currentTime;
                    } else {
                        TLRPC.UserStatus userStatus2 = a2.status;
                        if (userStatus2 != null) {
                            i = userStatus2.expires;
                        }
                    }
                    i2 = yz6.e(i, i2, 1, arrayList);
                }
                i = TLObject.FLAG_31;
                i2 = yz6.e(i, i2, 1, arrayList);
            } else {
                try {
                    break;
                } catch (Exception e) {
                    tk4.g(e, true);
                }
            }
        }
        Collections.sort(this.G2, Comparator$-EL.reversed(Comparator$-CC.comparingInt(new pq1(arrayList, b))));
        if (z && this.d != null && this.F4 > 0) {
            cn.Z3(this.a);
        }
        if (this.R == null || this.V4 == -1) {
            return;
        }
        if ((this.G2.size() > 5 || this.e5 == 2) && this.e5 != 1) {
            this.R.n1(this.G2, this.y2);
        }
    }

    @Override // rw6
    public final void K() {
    }

    @Override // l06
    public final void a0() {
    }

    public ProfileActivity(Bundle bundle) {
        this(bundle, null);
    }
}

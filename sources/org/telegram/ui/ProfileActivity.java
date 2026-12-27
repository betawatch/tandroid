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
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.Premium.LimitPreviewView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class ProfileActivity extends org.telegram.ui.ActionBar.e implements m28, sp3, m0b, b06, jza, iw6 {
    public static final RectF o7 = new RectF();
    public static final int p7 = an.M(16.0f);
    public View A0;
    public boolean A1;
    public b99 A2;
    public int A3;
    public int A4;
    public boolean A5;
    public float A6;
    public final n69 B0;
    public int B1;
    public boolean B2;
    public int B3;
    public int B4;
    public l79 B5;
    public mp7 B6;
    public final Paint C0;
    public boolean C1;
    public s89 C2;
    public int C3;
    public int C4;
    public float C5;
    public final SparseIntArray C6;
    public bqd D0;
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
    public mz5 F0;
    public dv6 F1;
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
    public nn J;
    public boolean J0;
    public boolean J1;
    public TL_bots.BotInfo J2;
    public int J3;
    public int J4;
    public SpannableStringBuilder J5;
    public boolean J6;
    public nn K;
    public boolean K0;
    public boolean K1;
    public TLRPC.ChannelParticipant K2;
    public int K3;
    public int K4;
    public SpannableStringBuilder K5;
    public ti9 K6;
    public Drawable L;
    public boolean L0;
    public boolean L1;
    public TL_account.TL_password L2;
    public int L3;
    public int L4;
    public y71[] L5;
    public final int[] L6;
    public w83 M;
    public boolean M0;
    public byte M1;
    public TLRPC.FileLocation M2;
    public int M3;
    public int M4;
    public f91 M5;
    public float M6;
    public w83 N;
    public final boolean[] N0;
    public boolean N1;
    public TLRPC.FileLocation N2;
    public int N3;
    public int N4;
    public FrameLayout N5;
    public CharSequence N6;
    public vaa O;
    public boolean O0;
    public boolean O1;
    public mz5 O2;
    public int O3;
    public int O4;
    public y71 O5;
    public CharSequence O6;
    public UndoView P;
    public boolean P0;
    public boolean P1;
    public final Rect P2;
    public int P3;
    public int P4;
    public final boolean P5;
    public boolean P6;
    public d89 Q;
    public boolean Q0;
    public boolean Q1;
    public ymd Q2;
    public int Q3;
    public int Q4;
    public final d79 Q5;
    public float Q6;
    public b69 R;
    public boolean R0;
    public boolean R1;
    public int R2;
    public int R3;
    public int R4;
    public float R5;
    public float R6;
    public ilb S;
    public ImageView S0;
    public boolean S1;
    public int S2;
    public int S3;
    public int S4;
    public View S5;
    public float S6;
    public boolean T;
    public v3b T0;
    public float T1;
    public int T2;
    public int T3;
    public boolean T4;
    public int T5;
    public float T6;
    public l0b U;
    public v3b U0;
    public float U1;
    public int U2;
    public int U3;
    public boolean U4;
    public int U5;
    public o89 U6;
    public boolean V;
    public v3b V0;
    public float V1;
    public int V2;
    public int V3;
    public int V4;
    public int V5;
    public v89 V6;
    public tdb W;
    public v3b W0;
    public float W1;
    public int W2;
    public int W3;
    public int W4;
    public int W5;
    public ls5 W6;
    public v69 X;
    public v3b X0;
    public int X1;
    public int X2;
    public int X3;
    public int X4;
    public jo0 X5;
    public int X6;
    public qi9 Y;
    public c8 Y0;
    public float Y1;
    public int Y2;
    public int Y3;
    public int Y4;
    public final qr8 Y5;
    public Boolean Y6;
    public qi9 Z;
    public c8 Z0;
    public ValueAnimator Z1;
    public int Z2;
    public int Z3;
    public boolean Z4;
    public l69[] Z5;
    public TLRPC.TL_emojiStatusCollectible Z6;
    public d69 a;
    public ls5 a0;
    public c8 a1;
    public boolean a2;
    public int a3;
    public int a4;
    public boolean a5;
    public y89 a6;
    public int a7;
    public pn9 b;
    public ye6 b0;
    public ImageView b1;
    public w94 b2;
    public int b3;
    public int b4;
    public int b5;
    public float b6;
    public boolean b7;
    private int botPermissionBiometry;
    private int botPermissionEmojiStatus;
    private int botPermissionLocation;
    public g69 c;
    public qfa c0;
    public c8 c1;
    public final HashMap c2;
    public int c3;
    public int c4;
    public final ArrayList c5;
    public int c6;
    public int c7;
    public c89 d;
    public b59 d0;
    public s90 d1;
    public float d2;
    public int d3;
    public int d4;
    public final ArrayList d5;
    public float d6;
    public int d7;
    public n89 e;
    public rp7 e0;
    public float e1;
    public float e2;
    public int e3;
    public int e4;
    public byte e5;
    public final bp0 e6;
    public int e7;
    public cv1 f;
    public ib9 f0;
    public int f1;
    public float f2;
    public int f3;
    public int f4;
    public boolean f5;
    public x69 f6;
    public final za5 f7;
    public r89 g0;
    public q89 g1;
    public float g2;
    public int g3;
    public int g4;
    public boolean g5;
    public AnimatorSet g6;
    public final go0 g7;
    public String h;
    public yo h0;
    public long h1;
    public float h2;
    public int h3;
    public int h4;
    public u69 h5;
    public AnimatorSet h6;
    public vi0 h7;
    public o69 i0;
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
    public xn5 k0;
    public boolean k1;
    public float k2;
    public int k3;
    public int k4;
    public j4b k5;
    public final t69 k6;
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
    public gr2 m7;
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
    public ivd p0;
    public long p1;
    public float p2;
    public int p3;
    public int p4;
    public boolean p5;
    public boolean p6;
    public e99 q0;
    public boolean q1;
    public final float[] q2;
    public int q3;
    public int q4;
    public boolean q5;
    public final s69 q6;
    public q69 r;
    public p69 r0;
    public boolean r1;
    public boolean r2;
    public int r3;
    public int r4;
    public String r5;
    public float[] r6;
    public ti9 s;
    public f89 s0;
    public boolean s1;
    public boolean s2;
    public int s3;
    public int s4;
    public String s5;
    public float s6;
    public je0 t0;
    public boolean t1;
    public boolean t2;
    public int t3;
    public int t4;
    public String t5;
    public float t6;
    public c06 u0;
    public boolean u1;
    public final Paint u2;
    public int u3;
    public int u4;
    public yp3 u5;
    public final float[] u6;
    public int v0;
    public boolean v1;
    public boolean v2;
    public int v3;
    public int v4;
    public i22 v5;
    public final float[] v6;
    public AnimatorSet w;
    public ivd w0;
    public boolean w1;
    public nt0 w2;
    public int w3;
    public int w4;
    public final HashSet w5;
    public boolean w6;
    public Drawable x;
    public wa9 x0;
    public int x1;
    public or0 x2;
    public int x3;
    public int x4;
    public u79 x5;
    public w79 x6;
    public Drawable y;
    public r69 y0;
    public boolean y1;
    public TLRPC.ChatFull y2;
    public int y3;
    public int y4;
    public final t69 y5;
    public float y6;
    public sa9 z0;
    public boolean z1;
    public TLRPC.UserFull z2;
    public int z3;
    public int z4;
    public final b79 z5;
    public final RectF z6;

    public ProfileActivity(Bundle bundle, l0b l0bVar) {
        super(bundle);
        this.h = null;
        this.n = null;
        this.A0 = null;
        byte b = 0;
        this.B0 = new n69(this, b);
        this.C0 = new Paint(1);
        this.N0 = new boolean[1];
        this.e1 = 1.0f;
        this.F1 = new dv6();
        this.P1 = true;
        this.Q1 = false;
        this.R1 = false;
        this.S1 = false;
        this.U1 = 1.0f;
        this.c2 = new HashMap();
        byte b2 = 2;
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
        this.y5 = new t69(this, (byte) 0);
        this.z5 = new b79(this);
        this.P5 = pwa.o() >= 2;
        this.Q5 = new d79(this, b);
        this.Y5 = new qr8((Object) this, (byte) 3);
        this.d6 = 1.0f;
        this.e6 = new bp0(0, new c59(this, (byte) 7), c93.h, 380L, true);
        this.k6 = new t69(this, (byte) 1);
        this.q6 = new s69(this, b2);
        this.r6 = null;
        this.u6 = new float[2];
        this.v6 = new float[2];
        this.z6 = new RectF();
        this.C6 = new SparseIntArray();
        this.E6 = null;
        this.F6 = -1;
        this.L6 = new int[3];
        this.M6 = -1.0f;
        za5 za5Var = new za5();
        this.f7 = za5Var;
        go0 go0Var = new go0(za5Var, za5Var, za5Var);
        this.g7 = go0Var;
        this.i7 = new Paint();
        this.n7 = new int[7];
        this.U = l0bVar;
        go0Var.g = new cp9(0, false);
    }

    public static float D2(j4b j4bVar) {
        return (j4bVar.getScaleY() * (j4bVar.getTextOffsetY() - j4bVar.getPivotY())) + j4bVar.getPivotY();
    }

    public static void J3(Activity activity, boolean z) {
        if (activity == null) {
            return;
        }
        df dfVar = new df(3, null, activity);
        dfVar.m0 = false;
        dfVar.show();
        Utilities.e.b(new k47((Object) dfVar, z, (Object) activity, (byte) 17));
    }

    public static boolean L2(vb2 vb2Var) {
        return (vb2Var.getSubtitleTextView() instanceof j4b) && O2((j4b) vb2Var.getSubtitleTextView());
    }

    public static void M3(FrameLayout frameLayout, float f) {
        frameLayout.animate().cancel();
        frameLayout.setTranslationY(p7 * f);
        frameLayout.setAlpha(1.0f - f);
        frameLayout.setVisibility(f < 1.0f ? 0 : 4);
    }

    public static boolean O2(j4b j4bVar) {
        CharSequence text = j4bVar.getText();
        return text != null && j4bVar.getMeasuredWidth() > 0 && j4bVar.getPaint().measureText(text.toString()) > ((float) ((j4bVar.getMaxTextWidth() - j4bVar.getPaddingLeft()) - j4bVar.getPaddingRight()));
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
        if (tne.c(view, viewGroup, rectF2) && RectF.intersects(rectF2, rectF)) {
            rn0.b(new sd0(view, (byte) 8), canvas, rectF, view, viewGroup, (int) (view.getAlpha() * 255.0f));
        }
    }

    public static void S3(v3b v3bVar, boolean z, boolean z2) {
        if (g09.B(v3bVar)) {
            v3bVar.Y(z, z2);
        } else if (v3bVar != null) {
            v3bVar.setVisibility(z ? 0 : 8);
        }
    }

    public static SpannableStringBuilder c2(String str, int i, bqd bqdVar) {
        int u0 = fqd.u0(i, bqdVar);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        g79 g79Var = new g79(9);
        g79Var.w = str;
        if (g79Var.c != null) {
            g79Var.c = null;
            g79Var.a();
        }
        g79Var.f = u0;
        g79Var.n = false;
        spannableStringBuilder.setSpan(g79Var, 0, spannableStringBuilder.length(), 0);
        wn4[] wn4VarArr = (wn4[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), wn4.class);
        if (wn4VarArr != null) {
            for (wn4 wn4Var : wn4VarArr) {
                wn4Var.getClass();
                wn4Var.f = fqd.u0(i, bqdVar);
                wn4Var.r = i;
                wn4Var.s = bqdVar;
                wn4Var.n = true;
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

    @Override // b06
    public final boolean A() {
        return false;
    }

    public final View A2() {
        yp3 yp3Var = this.u5;
        return (yp3Var == null || yp3Var.getFragmentView() == null) ? this.v5.G() : this.u5.getFragmentView();
    }

    public final void A3(boolean z) {
        TLRPC.TL_businessLocation tL_businessLocation;
        TLRPC.UserFull userFull = this.z2;
        if (userFull == null || (tL_businessLocation = userFull.business_location) == null) {
            return;
        }
        byte b = 0;
        if (tL_businessLocation.geo_point == null || z) {
            boolean z2 = z31.a;
            org.telegram.messenger.a.q();
            try {
                getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?q=" + this.z2.business_location.address, new Object[0]))));
                return;
            } catch (Exception e) {
                lk4.g(e, true);
                return;
            }
        }
        f79 f79Var = new f79(3, b);
        f79Var.setResourceProvider(this.D0);
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.local_id = -1;
        tL_message.peer_id = getMessagesController().C1(a());
        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
        TLRPC.TL_businessLocation tL_businessLocation2 = this.z2.business_location;
        tL_messageMediaGeo.geo = tL_businessLocation2.geo_point;
        tL_messageMediaGeo.address = tL_businessLocation2.address;
        tL_message.media = tL_messageMediaGeo;
        f79Var.Y0 = false;
        f79Var.O0(new hh7(aee.w0, tL_message, false, false));
        presentFragment(f79Var);
    }

    public final void A4() {
        CharSequence charSequence;
        q69 q69Var = this.r;
        if (q69Var != null) {
            if ((!this.j6 || (charSequence = this.o6) == null) && (!this.P6 || (charSequence = this.O6) == null)) {
                charSequence = this.N6;
            }
            if (!q69Var.o(charSequence, !this.J1) || this.fragmentView == null) {
                return;
            }
            k3(false);
        }
    }

    public final float B2() {
        if (this.W == null) {
            return 0.0f;
        }
        return this.W.getVisibilityFactor() * an.M(22.0f);
    }

    public final void B3(int i, TLRPC.User user, TLRPC.ChatParticipant chatParticipant, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z) {
        boolean[] zArr = new boolean[1];
        y69 y69Var = new y69(this, user.id, this.i1, tL_chatAdminRights, this.I2.default_banned_rights, tL_chatBannedRights, str, i, zArr, user);
        y69Var.b1 = new z69(this, i, chatParticipant, z, zArr);
        presentFragment(y69Var);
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
        mz5 m;
        mz5 m2;
        mz5 C;
        View m3;
        TLRPC.Chat chat;
        mz5 mz5Var;
        int i;
        TLRPC.VideoSize videoSize;
        xge xgeVar;
        TLRPC.User user;
        mz5 mz5Var2;
        mz5 mz5Var3;
        TLRPC.User user2;
        TLRPC.UserStatus userStatus;
        boolean z5;
        o3b o3bVar;
        o89 o89Var;
        Drawable drawable;
        boolean z6;
        boolean J2;
        boolean z7;
        boolean z8;
        i22 i22Var;
        String str2;
        TL_stars.Tl_starsRating tl_starsRating;
        TL_stars.Tl_starsRating tl_starsRating2;
        mz5 mz5Var4;
        yp3 yp3Var;
        qo3 qo3Var;
        if (this.b0 == null || this.f == null || getParentActivity() == null) {
            return;
        }
        ww5 ww5Var = this.parentLayout;
        if (ww5Var == null || ww5Var.getFragmentStack().size() < 2) {
            obj = null;
        } else {
            Object obj2 = (org.telegram.ui.ActionBar.e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2);
            obj = obj2 instanceof i22 ? obj2 : null;
            if (obj2 instanceof jw6) {
                obj2 = ((jw6) obj2).Q;
            }
            if ((obj2 instanceof yp3) && (qo3Var = (yp3Var = (yp3) obj2).K3) != null) {
                xo3 xo3Var = qo3Var.a;
                if (g09.B(xo3Var)) {
                    this.u5 = yp3Var;
                    obj = xo3Var;
                }
            }
        }
        if (obj instanceof qx1) {
            qx1 qx1Var = (qx1) obj;
            if (qx1Var.t1 != null && qx1Var.k4 == 8) {
                z2 = true;
                this.E5 = false;
                this.F5 = false;
                str = "";
                if (this.h1 == 0) {
                    TLRPC.User b2 = getMessagesController().b2(Long.valueOf(this.h1));
                    if (b2 == null) {
                        return;
                    }
                    TLRPC.UserProfilePhoto userProfilePhoto = b2.photo;
                    boolean z9 = userProfilePhoto != null && userProfilePhoto.personal;
                    TLRPC.FileLocation fileLocation = userProfilePhoto != null ? userProfilePhoto.photo_big : null;
                    this.t0.q(b2);
                    boolean z10 = z9;
                    TLRPC.EmojiStatus emojiStatus = getMessagesController().P2(b2.id) ? null : b2.emoji_status;
                    mp7 mp7Var = this.B6;
                    mp7 a = mp7.a(emojiStatus);
                    this.B6 = a;
                    if (a == null) {
                        int n = nee.n(b2);
                        np7 np7Var = wp7.w1(this.currentAccount).L3;
                        a = np7Var == null ? null : np7Var.d(n);
                        this.B6 = a;
                    }
                    if (mp7Var != a) {
                        J4();
                    }
                    q89 q89Var = this.g1;
                    if (q89Var != null) {
                        boolean z11 = emojiStatus instanceof TLRPC.TL_emojiStatusCollectible;
                        q89Var.b(z11 ? ((TLRPC.TL_emojiStatusCollectible) emojiStatus).pattern_document_id : nee.m(b2), z11);
                    }
                    tdb tdbVar = this.W;
                    if (tdbVar != null) {
                        tdbVar.b.a(this.B6);
                        tdbVar.invalidate();
                    }
                    P3(emojiStatus instanceof TLRPC.TL_emojiStatusCollectible ? emojiStatus : null);
                    mz5 m4 = mz5.m(aee.w0, 0, b2);
                    mz5 m5 = mz5.m(aee.w0, 1, b2);
                    mz5 m6 = mz5.m(aee.w0, 4, b2);
                    TLRPC.UserFull userFull = this.z2;
                    if (userFull != null) {
                        TLRPC.UserProfilePhoto userProfilePhoto2 = b2.photo;
                        videoSize = gk4.U((userProfilePhoto2 == null || !userProfilePhoto2.personal) ? userFull.profile_photo : userFull.personal_photo);
                        if (videoSize != null) {
                            xgeVar = new xge(videoSize, b2.premium, 2);
                            mz5 C2 = this.r0.C(m5, m4);
                            if (this.M2 == null) {
                                this.r0.H(xgeVar, m4, m5, z);
                            }
                            if (this.N2 == null) {
                                if (videoSize != null) {
                                    this.i0.setImageDrawable(xgeVar);
                                } else {
                                    if (m6 == null || b2.photo.personal) {
                                        user = b2;
                                        mz5Var3 = m5;
                                        o69 o69Var = this.i0;
                                        o69Var.a.X(C2, "g", m4, "100_100", mz5Var3, "50_50", this.t0, 0L, null, user, 1);
                                        mz5Var2 = m4;
                                        o69Var.f();
                                    } else {
                                        this.i0.getImageReceiver().B1 = true;
                                        o69 o69Var2 = this.i0;
                                        user = b2;
                                        mz5Var3 = m5;
                                        o69Var2.a.X(m6, "avatar", m4, "50_50", mz5Var3, "50_50", this.t0, 0L, null, user, 1);
                                        o69Var2.f();
                                        mz5Var2 = m4;
                                    }
                                    int i2 = this.S2;
                                    if (mz5Var3 == null ? i2 == -1 : i2 != -1) {
                                        w4(false, false);
                                        k3(true);
                                    }
                                    if (mz5Var2 != null || ((mz5Var4 = this.F0) != null && mz5Var2.s == mz5Var4.s)) {
                                        user2 = user;
                                    } else {
                                        this.F0 = mz5Var2;
                                        TLRPC.User user3 = user;
                                        getFileLoader().Y(mz5Var2, user3, null, 0, 1);
                                        user2 = user3;
                                    }
                                    CharSequence r = nee.r(user2);
                                    if (user2.id != getUserConfig().e()) {
                                        long j2 = user2.id;
                                        if (j2 == 489000) {
                                            str = oo6.M0(2131743065, null);
                                        } else if (j2 == 333000 || j2 == 777000 || j2 == 42777) {
                                            str = oo6.M0(2131745117, null);
                                        } else if (wp7.O2(user2)) {
                                            str = oo6.M0(2131743774, null);
                                        } else if (this.v2) {
                                            int i3 = user2.bot_active_users;
                                            str = i3 != 0 ? oo6.H(',', "BotUsers", i3) : nee.e(user2);
                                        } else {
                                            boolean[] zArr = this.N0;
                                            zArr[0] = false;
                                            str = oo6.d0(this.currentAccount, user2, zArr, z10 ? new boolean[1] : null);
                                            boolean z12 = (zArr[0] || getUserConfig().p() || (userStatus = user2.status) == null || (!(userStatus instanceof TLRPC.TL_userStatusRecently) && !(userStatus instanceof TLRPC.TL_userStatusLastMonth) && !(userStatus instanceof TLRPC.TL_userStatusLastWeek)) || !userStatus.by_me) ? false : true;
                                            q69 q69Var = this.r;
                                            z5 = z12;
                                            if (q69Var != null) {
                                                z5 = z12;
                                                if (!this.j6) {
                                                    int i4 = (zArr[0] && this.B6 == null) ? fqd.ki : fqd.v8;
                                                    q69Var.setTag(Integer.valueOf(i4));
                                                    z5 = z12;
                                                    if (!this.t2) {
                                                        this.r.setTextColor(N1(fqd.u0(i4, this.D0), Boolean.valueOf(zArr[0])));
                                                        z5 = z12;
                                                    }
                                                }
                                            }
                                            TLRPC.UserProfilePhoto userProfilePhoto3 = user2.photo;
                                            this.F5 = userProfilePhoto3 == null && userProfilePhoto3.personal;
                                            r = o24.m(r, this.f.getPaint().getFontMetricsInt(), false, null, 0);
                                            if (z2) {
                                                this.i0.setAnimateFromImageReceiver(((qx1) obj).t1.getAvatarImageView().getImageReceiver());
                                            }
                                            this.f.l(r, false);
                                            o3bVar = this.simpleActionBar;
                                            if (o3bVar != null) {
                                                o3bVar.setTitle(r);
                                            }
                                            this.r.setDrawablePadding(an.M(9.0f));
                                            this.r.setRightDrawableInside(true);
                                            q69 q69Var2 = this.r;
                                            if (z5) {
                                                o89Var = null;
                                            } else {
                                                if (this.U6 == null) {
                                                    o89 o89Var2 = new o89(oo6.M0(2131744343, null));
                                                    this.U6 = o89Var2;
                                                    o89Var2.setAlpha((int) (Math.min(1.0f, this.T1 / r2()) * 255.0f));
                                                    this.U6.a(fr2.f(this.o2, fqd.q1(0.5f, fqd.a(0.18f, -0.1f, this.f1)), 603979775));
                                                }
                                                o89Var = this.U6;
                                            }
                                            q69Var2.i(o89Var);
                                            this.r.setRightDrawableOnClick(!z5 ? new g59(this, (byte) 6) : null);
                                            if (this.H2 == null) {
                                                drawable = this.x;
                                                if (drawable == null) {
                                                    drawable = fqd.f4.getConstantState().newDrawable().mutate();
                                                    this.x = drawable;
                                                }
                                            } else {
                                                drawable = null;
                                            }
                                            this.f.setRightDrawableOutside(false);
                                            z6 = user2.scam;
                                            if (!z6 || user2.fake) {
                                                cv1 cv1Var = this.f;
                                                int i5 = !z6 ? 1 : 0;
                                                if (this.O == null) {
                                                    vaa vaaVar = new vaa(i5);
                                                    this.O = vaaVar;
                                                    vaaVar.b(fqd.u0(fqd.b8, this.D0));
                                                }
                                                cv1Var.j(this.O);
                                                this.n = oo6.M0(2131745424, null);
                                            } else {
                                                boolean z13 = user2.verified;
                                                cv1 cv1Var2 = this.f;
                                                if (z13) {
                                                    cv1Var2.j(G2());
                                                    this.n = oo6.M0(2131754734, null);
                                                } else {
                                                    cv1Var2.j(null);
                                                    this.n = null;
                                                }
                                            }
                                            if (!wp7.O2(user2) || cm3.f(emojiStatus) == 0) {
                                                getMessagesController().getClass();
                                                J2 = wp7.J2(user2);
                                                cv1 cv1Var3 = this.f;
                                                if (J2) {
                                                    cv1Var3.i(null);
                                                    this.h = null;
                                                    z7 = false;
                                                    z8 = false;
                                                } else {
                                                    cv1Var3.i(o2(null, true));
                                                    this.h = oo6.M0(2131754797, null);
                                                    z7 = true;
                                                    z8 = false;
                                                }
                                            } else {
                                                this.f.i(o2(emojiStatus, true));
                                                this.h = oo6.M0(2131754797, null);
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
                                                if (wp7.J2(user2)) {
                                                    this.f.setRightDrawableOnClick(new g59(this, (byte) 7));
                                                }
                                            }
                                            if (!user2.self) {
                                                getMessagesController().getClass();
                                                if (wp7.J2(user2)) {
                                                    cv1 cv1Var4 = this.f;
                                                    TLRPC.User user4 = user2;
                                                    user2 = user4;
                                                    cv1Var4.setRightDrawableOnClick(new wh((Object) this, (Object) emojiStatus, (Object) user4, (Object) cv1Var4, (byte) 15));
                                                }
                                            }
                                            if (this.h1 != aee.h(this.currentAccount).n) {
                                                if (this.E5) {
                                                    TLRPC.UserFull userFull2 = this.z2;
                                                    if (userFull2 == null || (tl_starsRating = userFull2.stars_rating) == null || tl_starsRating.stars >= 0) {
                                                        str2 = null;
                                                        str = oo6.M0(2131747391, null);
                                                    } else {
                                                        str2 = null;
                                                        str = oo6.M0(2131744626, null).toLowerCase(Locale.ROOT);
                                                    }
                                                } else {
                                                    str2 = null;
                                                }
                                                this.O6 = oo6.M0(2131750765, str2);
                                            } else {
                                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                                                spannableStringBuilder.append((CharSequence) " d ");
                                                TLRPC.UserProfilePhoto userProfilePhoto4 = user2.photo;
                                                spannableStringBuilder.append((CharSequence) oo6.M0((userProfilePhoto4 != null && userProfilePhoto4.personal && userProfilePhoto4.has_video) ? 2131751610 : 2131751611, null));
                                                spannableStringBuilder.setSpan(new dw3(), str.length() + 1, str.length() + 2, 0);
                                                this.O6 = spannableStringBuilder;
                                            }
                                            this.N6 = str;
                                            A4();
                                            i22Var = this.v5;
                                            if (i22Var != null) {
                                                i22Var.t();
                                            }
                                            this.i0.getImageReceiver().u0(PhotoViewer.T0(fileLocation) && (getLastStoryViewer() == null || getLastStoryViewer().w0.a != this.i0), this.y0 != null);
                                        }
                                    } else if (nee.s(this.z2)) {
                                        this.E5 = true;
                                        TLRPC.PhotoSize y = gk4.y(this.z2.fallback_photo.sizes, 1000, false, null, false);
                                        if (y != null) {
                                            this.G5.b0(mz5.i(y, this.z2.fallback_photo), "50_50", null, 0L, null, aee.h(this.currentAccount).f(), 0);
                                        }
                                    } else {
                                        TLRPC.UserFull userFull3 = this.z2;
                                        str = (userFull3 == null || (tl_starsRating2 = userFull3.stars_rating) == null || tl_starsRating2.stars >= 0) ? oo6.M0(2131747391, null) : oo6.M0(2131744626, null).toLowerCase(Locale.ROOT);
                                    }
                                    z5 = false;
                                    TLRPC.UserProfilePhoto userProfilePhoto32 = user2.photo;
                                    this.F5 = userProfilePhoto32 == null && userProfilePhoto32.personal;
                                    r = o24.m(r, this.f.getPaint().getFontMetricsInt(), false, null, 0);
                                    if (z2) {
                                    }
                                    this.f.l(r, false);
                                    o3bVar = this.simpleActionBar;
                                    if (o3bVar != null) {
                                    }
                                    this.r.setDrawablePadding(an.M(9.0f));
                                    this.r.setRightDrawableInside(true);
                                    q69 q69Var22 = this.r;
                                    if (z5) {
                                    }
                                    q69Var22.i(o89Var);
                                    this.r.setRightDrawableOnClick(!z5 ? new g59(this, (byte) 6) : null);
                                    if (this.H2 == null) {
                                    }
                                    this.f.setRightDrawableOutside(false);
                                    z6 = user2.scam;
                                    if (z6) {
                                    }
                                    cv1 cv1Var5 = this.f;
                                    int i52 = !z6 ? 1 : 0;
                                    if (this.O == null) {
                                    }
                                    cv1Var5.j(this.O);
                                    this.n = oo6.M0(2131745424, null);
                                    if (wp7.O2(user2)) {
                                    }
                                    getMessagesController().getClass();
                                    J2 = wp7.J2(user2);
                                    cv1 cv1Var32 = this.f;
                                    if (J2) {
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
                                    if (this.h1 != aee.h(this.currentAccount).n) {
                                    }
                                    this.N6 = str;
                                    A4();
                                    i22Var = this.v5;
                                    if (i22Var != null) {
                                    }
                                    this.i0.getImageReceiver().u0(PhotoViewer.T0(fileLocation) && (getLastStoryViewer() == null || getLastStoryViewer().w0.a != this.i0), this.y0 != null);
                                }
                            }
                            user = b2;
                            mz5Var2 = m4;
                            mz5Var3 = m5;
                            int i22 = this.S2;
                            if (mz5Var3 == null) {
                                w4(false, false);
                                k3(true);
                                if (mz5Var2 != null) {
                                }
                                user2 = user;
                                CharSequence r2 = nee.r(user2);
                                if (user2.id != getUserConfig().e()) {
                                }
                                z5 = false;
                                TLRPC.UserProfilePhoto userProfilePhoto322 = user2.photo;
                                this.F5 = userProfilePhoto322 == null && userProfilePhoto322.personal;
                                r2 = o24.m(r2, this.f.getPaint().getFontMetricsInt(), false, null, 0);
                                if (z2) {
                                }
                                this.f.l(r2, false);
                                o3bVar = this.simpleActionBar;
                                if (o3bVar != null) {
                                }
                                this.r.setDrawablePadding(an.M(9.0f));
                                this.r.setRightDrawableInside(true);
                                q69 q69Var222 = this.r;
                                if (z5) {
                                }
                                q69Var222.i(o89Var);
                                this.r.setRightDrawableOnClick(!z5 ? new g59(this, (byte) 6) : null);
                                if (this.H2 == null) {
                                }
                                this.f.setRightDrawableOutside(false);
                                z6 = user2.scam;
                                if (z6) {
                                }
                                cv1 cv1Var52 = this.f;
                                int i522 = !z6 ? 1 : 0;
                                if (this.O == null) {
                                }
                                cv1Var52.j(this.O);
                                this.n = oo6.M0(2131745424, null);
                                if (wp7.O2(user2)) {
                                }
                                getMessagesController().getClass();
                                J2 = wp7.J2(user2);
                                cv1 cv1Var322 = this.f;
                                if (J2) {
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
                                if (this.h1 != aee.h(this.currentAccount).n) {
                                }
                                this.N6 = str;
                                A4();
                                i22Var = this.v5;
                                if (i22Var != null) {
                                }
                                this.i0.getImageReceiver().u0(PhotoViewer.T0(fileLocation) && (getLastStoryViewer() == null || getLastStoryViewer().w0.a != this.i0), this.y0 != null);
                            } else {
                                w4(false, false);
                                k3(true);
                                if (mz5Var2 != null) {
                                }
                                user2 = user;
                                CharSequence r22 = nee.r(user2);
                                if (user2.id != getUserConfig().e()) {
                                }
                                z5 = false;
                                TLRPC.UserProfilePhoto userProfilePhoto3222 = user2.photo;
                                this.F5 = userProfilePhoto3222 == null && userProfilePhoto3222.personal;
                                r22 = o24.m(r22, this.f.getPaint().getFontMetricsInt(), false, null, 0);
                                if (z2) {
                                }
                                this.f.l(r22, false);
                                o3bVar = this.simpleActionBar;
                                if (o3bVar != null) {
                                }
                                this.r.setDrawablePadding(an.M(9.0f));
                                this.r.setRightDrawableInside(true);
                                q69 q69Var2222 = this.r;
                                if (z5) {
                                }
                                q69Var2222.i(o89Var);
                                this.r.setRightDrawableOnClick(!z5 ? new g59(this, (byte) 6) : null);
                                if (this.H2 == null) {
                                }
                                this.f.setRightDrawableOutside(false);
                                z6 = user2.scam;
                                if (z6) {
                                }
                                cv1 cv1Var522 = this.f;
                                int i5222 = !z6 ? 1 : 0;
                                if (this.O == null) {
                                }
                                cv1Var522.j(this.O);
                                this.n = oo6.M0(2131745424, null);
                                if (wp7.O2(user2)) {
                                }
                                getMessagesController().getClass();
                                J2 = wp7.J2(user2);
                                cv1 cv1Var3222 = this.f;
                                if (J2) {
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
                                if (this.h1 != aee.h(this.currentAccount).n) {
                                }
                                this.N6 = str;
                                A4();
                                i22Var = this.v5;
                                if (i22Var != null) {
                                }
                                this.i0.getImageReceiver().u0(PhotoViewer.T0(fileLocation) && (getLastStoryViewer() == null || getLastStoryViewer().w0.a != this.i0), this.y0 != null);
                            }
                        }
                    } else {
                        videoSize = null;
                    }
                    xgeVar = null;
                    mz5 C22 = this.r0.C(m5, m4);
                    if (this.M2 == null) {
                    }
                    if (this.N2 == null) {
                    }
                    user = b2;
                    mz5Var2 = m4;
                    mz5Var3 = m5;
                    int i222 = this.S2;
                    if (mz5Var3 == null) {
                    }
                } else if (this.i1 != 0) {
                    TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(this.i1));
                    if (O0 != null) {
                        this.I2 = O0;
                    } else {
                        O0 = this.I2;
                    }
                    w94 w94Var = this.b2;
                    if (w94Var != null) {
                        w94Var.j();
                    }
                    mp7 mp7Var2 = this.B6;
                    mp7 a2 = mp7.a(O0.emoji_status);
                    this.B6 = a2;
                    if (a2 == null) {
                        int I = xg2.I(O0);
                        np7 np7Var2 = wp7.w1(this.currentAccount).L3;
                        a2 = np7Var2 == null ? null : np7Var2.d(I);
                        this.B6 = a2;
                    }
                    if (mp7Var2 != a2) {
                        J4();
                    }
                    q89 q89Var2 = this.g1;
                    if (q89Var2 != null) {
                        q89Var2.b(xg2.J(O0), O0.emoji_status instanceof TLRPC.TL_emojiStatusCollectible);
                    }
                    TLRPC.EmojiStatus emojiStatus2 = O0.emoji_status;
                    P3(emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible ? (TLRPC.TL_emojiStatusCollectible) emojiStatus2 : null);
                    TLRPC.TL_forumTopic g = this.t1 ? getMessagesController().m4.g(this.i1, this.j1) : null;
                    if (xg2.T(O0)) {
                        if (!this.t1) {
                            TLRPC.ChatFull chatFull = this.y2;
                            if (chatFull != null) {
                                TLRPC.Chat chat2 = this.I2;
                                if (!chat2.megagroup) {
                                    if (chatFull.participants_count != 0) {
                                        if (!xg2.N(chat2)) {
                                        }
                                    }
                                }
                            }
                            G = this.I2.megagroup ? oo6.M0(2131748418, null).toLowerCase() : xg2.t0(O0) ? oo6.M0(2131752247, null).toLowerCase() : oo6.M0(2131752258, null).toLowerCase();
                        }
                        if (this.t1) {
                            int i6 = g != null ? g.totalMessagesCount - 1 : 0;
                            if (i6 > 0) {
                                oo6.G(i6, "messages", Integer.valueOf(i6));
                            } else {
                                oo6.a0("TopicProfileStatus", null, 2131743461, O0.title);
                            }
                            SpannableString spannableString = new SpannableString(">");
                            spannableString.setSpan(new gr2(R.drawable.arrow_newchat, 0), 0, 1, 33);
                            G = new SpannableStringBuilder(O0.title).append(' ').append((CharSequence) spannableString);
                            z3 = true;
                            if (z2) {
                                qx1 qx1Var2 = (qx1) obj;
                                boolean z14 = qx1Var2.t1.getSubtitleTextView() instanceof j4b;
                                jt1 jt1Var = qx1Var2.t1;
                                if (z14) {
                                    ((j4b) jt1Var.getSubtitleTextView()).getText();
                                } else if (jt1Var.getSubtitleTextView() instanceof ip) {
                                    ((ip) qx1Var2.t1.getSubtitleTextView()).getText();
                                }
                                this.i0.setAnimateFromImageReceiver(qx1Var2.t1.getAvatarImageView().getImageReceiver());
                            }
                            if (!this.t1) {
                                charSequence = g != null ? g.title : "";
                            } else if (xg2.p0(O0)) {
                                charSequence = oo6.M0(2131752143, null);
                            } else {
                                charSequence = O0.title;
                                if (charSequence == null) {
                                    charSequence = null;
                                }
                            }
                            if (charSequence == null) {
                                try {
                                    charSequence = o24.m(charSequence, this.f.getPaint().getFontMetricsInt(), false, null, 0);
                                } catch (Exception unused) {
                                }
                                l = this.f.l(charSequence, false);
                                o3b o3bVar2 = this.simpleActionBar;
                                if (o3bVar2 != null) {
                                    o3bVar2.setTitle(charSequence);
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
                                cv1 cv1Var6 = this.f;
                                int i7 = !z4 ? 1 : 0;
                                if (this.O == null) {
                                    vaa vaaVar2 = new vaa(i7);
                                    this.O = vaaVar2;
                                    vaaVar2.b(fqd.u0(fqd.b8, this.D0));
                                }
                                cv1Var6.j(this.O);
                                this.h = oo6.M0(2131745424, null);
                            } else {
                                boolean z15 = O0.verified;
                                cv1 cv1Var7 = this.f;
                                if (z15) {
                                    cv1Var7.j(G2());
                                    this.h = oo6.M0(2131754734, null);
                                } else {
                                    cv1Var7.j(null);
                                    this.h = null;
                                }
                            }
                            f = cm3.f(O0.emoji_status);
                            cv1 cv1Var8 = this.f;
                            if (f == 0) {
                                cv1Var8.i(o2(O0.emoji_status, false));
                                this.f.setRightDrawableOutside(true);
                                this.h = null;
                                if (xg2.w(1, O0)) {
                                    this.f.setRightDrawableOnClick(new g59(this, (byte) 8));
                                    if (this.V) {
                                        this.V = true;
                                        getMediaDataController().b1();
                                    }
                                } else {
                                    TLRPC.EmojiStatus emojiStatus3 = O0.emoji_status;
                                    if (emojiStatus3 instanceof TLRPC.TL_emojiStatusCollectible) {
                                        this.f.setRightDrawableOnClick(new q59(this, ((TLRPC.TL_emojiStatusCollectible) emojiStatus3).slug, r9 ? (byte) 1 : (byte) 0));
                                    }
                                }
                            } else {
                                cv1Var8.i(null);
                            }
                            j = O0.bot_verification_icon;
                            cv1 cv1Var9 = this.f;
                            if (j == 0) {
                                cv1Var9.setLeftDrawableOutside(true);
                                this.f.setLeftDrawable(m2(O0.bot_verification_icon));
                            } else {
                                cv1Var9.setLeftDrawable((Drawable) null);
                            }
                            if (xg2.d0(this.currentAccount, this.l1)) {
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                spannableStringBuilder2.append((CharSequence) "* ");
                                spannableStringBuilder2.setSpan(new gr2(R.drawable.mini_ephemeral_hidden_16, 0), 0, 1, 33);
                                spannableStringBuilder2.append((CharSequence) oo6.M0(2131751849, null));
                                spannableStringBuilder2.append((CharSequence) " * ");
                                int length = spannableStringBuilder2.length();
                                spannableStringBuilder2.setSpan(new dw3(), length - 2, length - 1, 33);
                                spannableStringBuilder2.append(G);
                                G = spannableStringBuilder2;
                            }
                            this.N6 = G;
                            this.O6 = null;
                            A4();
                            if (this.t1) {
                                q69 q69Var3 = this.r;
                                if (z3) {
                                    q69Var3.setOnClickListener(new g59(this, (byte) 9));
                                } else {
                                    q69Var3.setOnClickListener(null);
                                    this.r.setClickable(false);
                                }
                            }
                            if (l) {
                                k3(true);
                            }
                            TLRPC.ChatPhoto chatPhoto = O0.photo;
                            TLRPC.FileLocation fileLocation2 = (chatPhoto != null || this.t1) ? null : chatPhoto.photo_big;
                            if (!this.t1) {
                                ix4.p(this.i0, g, true, true, this.D0);
                                m2 = null;
                                C = null;
                                m = null;
                            } else if (xg2.p0(this.I2)) {
                                TLRPC.Chat y1 = getMessagesController().y1(this.I2.id);
                                this.t0.p(y1);
                                m = mz5.m(this.currentAccount, 0, y1);
                                m2 = mz5.m(this.currentAccount, 1, y1);
                                C = this.r0.C(m2, m);
                            } else {
                                this.t0.p(O0);
                                m = mz5.m(this.currentAccount, 0, O0);
                                m2 = mz5.m(this.currentAccount, 1, O0);
                                p69 p69Var = this.r0;
                                C = p69Var != null ? p69Var.C(m2, m) : null;
                            }
                            boolean H = this.r0.H(null, m, m2, z);
                            if ((m != null || H) && this.t2 && (m3 = this.c.m(0)) != null) {
                                this.a.C0(0, m3.getTop() - r2(), c93.h);
                            }
                            String str3 = (C == null && C.p == 2) ? "g" : null;
                            if (this.N2 == null || this.t1) {
                                chat = O0;
                            } else {
                                TLRPC.Chat chat3 = O0;
                                this.i0.k(C, str3, m2, "50_50", this.t0, chat3);
                                chat = chat3;
                            }
                            if (m != null && ((mz5Var = this.F0) == null || m.s != mz5Var.s)) {
                                this.F0 = m;
                                getFileLoader().Y(m, chat, null, 0, 1);
                            }
                            this.i0.getImageReceiver().u0(PhotoViewer.T0(fileLocation2) && (getLastStoryViewer() == null || getLastStoryViewer().w0.a != this.i0), this.y0 != null);
                        } else if (!this.I2.megagroup) {
                            oo6.S(new int[1], this.y2.participants_count);
                            boolean z16 = this.I2.megagroup;
                            TLRPC.ChatFull chatFull2 = this.y2;
                            if (z16) {
                                oo6.G(chatFull2.participants_count, "Members", new Object[0]);
                                G = oo6.H(',', "Members", this.y2.participants_count);
                            } else {
                                oo6.G(chatFull2.participants_count, "Subscribers", new Object[0]);
                                G = oo6.H(',', "Subscribers", this.y2.participants_count);
                            }
                        } else if (this.F2 <= 1 || (i = this.y2.participants_count) == 0) {
                            int i8 = this.y2.participants_count;
                            if (i8 == 0) {
                                G = O0.has_geo ? oo6.M0(2131748281, null).toLowerCase() : xg2.t0(O0) ? oo6.M0(2131748277, null).toLowerCase() : oo6.M0(2131748280, null).toLowerCase();
                            } else {
                                oo6.G(i8, "Members", new Object[0]);
                                G = oo6.H(',', "Members", this.y2.participants_count);
                            }
                        } else {
                            oo6.G(i, "Members", new Object[0]);
                            oo6.G(Math.min(this.F2, this.y2.participants_count), "OnlineCount", new Object[0]);
                            G = cz6.n(oo6.H(',', "Members", this.y2.participants_count), ", ", oo6.H(',', "OnlineCount", Math.min(this.F2, this.y2.participants_count)));
                        }
                    } else if (xg2.k0(O0)) {
                        G = oo6.M0(2131742175, null);
                    } else if (xg2.l0(O0)) {
                        G = oo6.M0(2131742181, null);
                    } else {
                        int i9 = O0.participants_count;
                        TLRPC.ChatFull chatFull3 = this.y2;
                        if (chatFull3 != null && (chatParticipants = chatFull3.participants) != null) {
                            i9 = chatParticipants.participants.size();
                        }
                        G = (i9 == 0 || this.F2 <= 1) ? oo6.G(i9, "Members", new Object[0]) : cz6.n(oo6.G(i9, "Members", new Object[0]), ", ", oo6.G(this.F2, "OnlineCount", new Object[0]));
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
                    cv1 cv1Var62 = this.f;
                    int i72 = !z4 ? 1 : 0;
                    if (this.O == null) {
                    }
                    cv1Var62.j(this.O);
                    this.h = oo6.M0(2131745424, null);
                    f = cm3.f(O0.emoji_status);
                    cv1 cv1Var82 = this.f;
                    if (f == 0) {
                    }
                    j = O0.bot_verification_icon;
                    cv1 cv1Var92 = this.f;
                    if (j == 0) {
                    }
                    if (xg2.d0(this.currentAccount, this.l1)) {
                    }
                    this.N6 = G;
                    this.O6 = null;
                    A4();
                    if (this.t1) {
                    }
                    if (l) {
                    }
                    TLRPC.ChatPhoto chatPhoto2 = O0.photo;
                    if (chatPhoto2 != null) {
                    }
                    if (!this.t1) {
                    }
                    boolean H2 = this.r0.H(null, m, m2, z);
                    if (m != null) {
                    }
                    this.a.C0(0, m3.getTop() - r2(), c93.h);
                    if (C == null) {
                    }
                    if (this.N2 == null) {
                    }
                    chat = O0;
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

    public final int C2() {
        if (this.t1) {
            return 0;
        }
        if (this.i1 == 0 || !xg2.c0(getMessagesController().O0(Long.valueOf(this.i1)))) {
            return an.M(50.0f);
        }
        return an.M(j3() ? 24.0f : 38.0f);
    }

    public final void C3(String str, p1 p1Var) {
        if (str.startsWith("@")) {
            getMessagesController().O3(str.substring(1), this, 0, p1Var);
            return;
        }
        if (str.startsWith("#") || str.startsWith("$")) {
            yp3 yp3Var = new yp3(null);
            yp3Var.s2 = str;
            presentFragment(yp3Var);
        } else {
            if (!str.startsWith("/") || this.parentLayout.getFragmentStack().size() <= 1) {
                return;
            }
            org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2);
            if (eVar instanceof qx1) {
                finishFragment();
                ((qx1) eVar).e0.R1(null, str, false, false);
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
        d69 d69Var;
        b59 b59Var;
        ib9 ib9Var;
        int i5;
        int i6;
        TLRPC.UserFull userFull;
        int i7;
        TLRPC.UserFull userFull2;
        TL_payments.starRefProgram starrefprogram;
        b99 b99Var;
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
        l0b l0bVar = this.U;
        if (l0bVar != null) {
            int[] iArr = l0bVar.c;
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
                    xo7 N0 = wp7.w1(this.currentAccount).N0(-j);
                    if (N0 != null) {
                    }
                }
                if (this.v2) {
                    long j2 = this.h1;
                    if (j2 != 0) {
                        xo7 N02 = wp7.w1(this.currentAccount).N0(j2);
                        if (N02 != null) {
                        }
                    }
                }
            }
            if (this.h1 == 0) {
                TLRPC.User b2 = getMessagesController().b2(Long.valueOf(this.h1));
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
                if (!nee.D(b2) || this.v1) {
                    String p = nee.p(b2);
                    TLRPC.UserFull userFull9 = this.z2;
                    Object[] objArr = ((userFull9 == null || TextUtils.isEmpty(userFull9.about)) && (b2 == null || TextUtils.isEmpty(p))) ? false : true;
                    Object[] objArr2 = (b2 == null || (TextUtils.isEmpty(b2.phone) && TextUtils.isEmpty(this.r5))) ? false : true;
                    if (!this.v2 && (userFull3 = this.z2) != null && userFull3.unofficial_security_risk) {
                        int i13 = this.R2;
                        this.u4 = i13;
                        this.R2 = i13 + 2;
                        this.v4 = i13 + 1;
                    }
                    TLRPC.UserFull userFull10 = this.z2;
                    if (userFull10 == null || (userFull10.flags2 & 64) == 0 || ((b99Var = this.A2) != null && b99Var.c && b99Var.d.isEmpty())) {
                        i = 0;
                        i2 = i8;
                    } else {
                        i = 0;
                        i2 = i8;
                        TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(this.z2.personal_channel_id));
                        if (O0 != null && (xg2.t0(O0) || !xg2.r0(O0))) {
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
                    if (b2 != null && p != null) {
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
                    if (this.v2 && b2 != null && b2.bot_has_main_app) {
                        int i23 = this.R2;
                        this.R2 = i23 + 1;
                        this.o4 = i23;
                    }
                    TL_agent.settings settingsVar = J2() ? getMessagesController().E0().d : null;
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
                    if (b2 != null && b2.linked_community_id != 0) {
                        int i27 = this.R2;
                        this.w4 = i27;
                        this.R2 = i27 + 2;
                        this.x4 = i27 + 1;
                    }
                    if (this.v2 && (userFull2 = this.z2) != null && (starrefprogram = userFull2.starref_program) != null && (starrefprogram.flags & 2) == 0 && getMessagesController().r4.S2.f()) {
                        int i28 = this.R2;
                        this.W3 = i28;
                        this.R2 = i28 + 2;
                        this.X3 = i28 + 1;
                    }
                    if (this.v2) {
                        if (this.w2 == null && getContext() != null) {
                            this.w2 = nt0.d(getContext(), this.currentAccount, this.h1);
                        }
                        if (this.x2 == null && getContext() != null) {
                            this.x2 = or0.b(getContext(), this.currentAccount, this.h1);
                        }
                        nt0 nt0Var = this.w2;
                        int i29 = (nt0Var == null || !nt0Var.d) ? i : 1;
                        or0 or0Var = this.x2;
                        int i30 = (or0Var == null || !or0Var.f) ? i : 1;
                        TLRPC.UserFull userFull13 = this.z2;
                        if (userFull13 == null || !userFull13.bot_can_manage_emoji_status) {
                            if (!eua.d((Activity) getContext(), this.currentAccount, this.h1)) {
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
                        TLRPC.UserFull userFull14 = this.z2;
                        if (userFull14 != null && userFull14.can_view_revenue && bw0.g(this.currentAccount).i(this.h1) > 0) {
                            int i39 = this.R2;
                            this.R2 = i39 + 1;
                            this.N4 = i39;
                        }
                        if (bw0.g(this.currentAccount).c(this.h1).amount > 0 || !bw0.g(this.currentAccount).k(this.h1).a[i].isEmpty()) {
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
                        if (!this.v1 && this.q5 && b2 != null && !b2.contact && !b2.bot && !nee.C(b2.id)) {
                            int i42 = this.R2;
                            this.R2 = i42 + 1;
                            this.d4 = i42;
                            i6 = 1;
                        }
                        if (!this.v1 && this.n5 != 0 && this.o5 < 0 && xg2.y(13, getMessagesController().O0(Long.valueOf(-this.o5)))) {
                            int i43 = this.R2;
                            this.R2 = i43 + 1;
                            this.a4 = i43;
                            i6 = 1;
                        }
                        if (!this.v1 || this.n5 == 0 || a03.r(this.currentAccount).x(this.h1)) {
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
                        if (!z || ((b2 != null && b2.bot && b2.bot_can_edit && b2.bot_has_main_app) || (!((userFull = this.z2) == null || userFull.common_chats_count == 0) || this.v1))) {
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
                        TLRPC.UserProfilePhoto userProfilePhoto = b2.photo;
                        if (userProfilePhoto != null) {
                            TLRPC.FileLocation fileLocation = userProfilePhoto.photo_big;
                            if (!(fileLocation instanceof TLRPC.TL_fileLocation_layer97)) {
                            }
                        }
                        p69 p69Var = this.r0;
                        if (p69Var == null || p69Var.getRealCount() == 0) {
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
                    if (getMessagesController().r4.X0.f() || !getMessagesController().L0.isEmpty()) {
                        int i54 = this.R2;
                        this.R2 = i54 + 1;
                        this.o3 = i54;
                    }
                    int i55 = this.R2;
                    this.r3 = i55;
                    this.k3 = i55 + 1;
                    this.R2 = i55 + 3;
                    this.s3 = i55 + 2;
                    if (!getMessagesController().T3()) {
                        int i56 = this.R2;
                        this.R2 = i56 + 1;
                        this.i4 = i56;
                    }
                    if (getMessagesController().p5()) {
                        int i57 = this.R2;
                        this.R2 = i57 + 1;
                        this.j4 = i57;
                    }
                    tfb.v(this.currentAccount, true).m();
                    org.telegram.messenger.a.m();
                    int i58 = this.R2;
                    this.R2 = i58 + 1;
                    this.k4 = i58;
                    if (!getMessagesController().T3()) {
                        int i59 = this.R2;
                        this.R2 = i59 + 1;
                        this.l4 = i59;
                    }
                    if (!getMessagesController().U3()) {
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
                    boolean z3 = z31.a;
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
                    if ((chatFull7 != null && (!TextUtils.isEmpty(chatFull7.about) || (this.y2.location instanceof u0c))) || xg2.t0(this.I2)) {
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
                            if (this.y2.location instanceof u0c) {
                                int i75 = this.R2;
                                this.R2 = i75 + 1;
                                this.M3 = i75;
                            }
                        }
                        if (xg2.t0(this.I2)) {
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
                    if (xg2.T(chat)) {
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
                                if ((chatFull9.can_view_stars_revenue && (bw0.g(this.currentAccount).c(-this.i1).amount > 0 || !bw0.g(this.currentAccount).k(-this.i1).a[0].isEmpty())) || ((chatFull4 = this.y2) != null && chatFull4.can_view_revenue && bw0.g(this.currentAccount).i(-this.i1) > 0)) {
                                    int i88 = this.R2;
                                    this.R2 = i88 + 1;
                                    this.O4 = i88;
                                }
                                int i89 = this.R2;
                                this.L4 = i89;
                                this.R2 = i89 + 2;
                                this.P4 = i89 + 1;
                            }
                            if (xg2.T(this.I2)) {
                                TLRPC.ChatFull chatFull10 = this.y2;
                                if (chatFull10 != null) {
                                    if (this.t1 || (chatParticipants = chatFull10.participants) == null || chatParticipants.participants == null || (chatParticipants instanceof TLRPC.TL_chatParticipantsForbidden)) {
                                        if (!xg2.r0(this.I2) && xg2.w(3, this.I2) && this.y2.participants_hidden) {
                                            int i90 = this.R2;
                                            this.H4 = i90;
                                            this.R2 = i90 + 2;
                                            this.S4 = i90 + 1;
                                        }
                                        b69 b69Var = this.R;
                                        if (b69Var != null) {
                                            b69Var.G1();
                                        }
                                    } else {
                                        if (xg2.w(3, this.I2) || (tL_chatBannedRights = this.I2.default_banned_rights) == null || !tL_chatBannedRights.invite_users) {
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
                                            b69 b69Var2 = this.R;
                                            if (b69Var2 != null) {
                                                b69Var2.n1(null, null);
                                            }
                                        } else {
                                            if (this.H4 != -1) {
                                                int i94 = this.R2;
                                                this.R2 = i94 + 1;
                                                this.S4 = i94;
                                            }
                                            b69 b69Var3 = this.R;
                                            if (b69Var3 != null) {
                                                b69Var3.n1(this.G2, this.y2);
                                            }
                                        }
                                    }
                                }
                            } else {
                                if (this.t1 || (chatFull3 = this.y2) == null || !this.I2.megagroup || (chatParticipants2 = chatFull3.participants) == null || (arrayList = chatParticipants2.participants) == null || arrayList.isEmpty()) {
                                    if (!xg2.r0(this.I2) && xg2.w(3, this.I2) && (chatFull2 = this.y2) != null && chatFull2.participants_hidden) {
                                        int i95 = this.R2;
                                        this.H4 = i95;
                                        this.R2 = i95 + 2;
                                        this.S4 = i95 + 1;
                                    }
                                    b69 b69Var4 = this.R;
                                    if (b69Var4 != null) {
                                        b69Var4.G1();
                                    }
                                } else {
                                    if (!xg2.r0(this.I2) && xg2.w(3, this.I2) && this.y2.participants_count < getMessagesController().V2) {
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
                                        b69 b69Var5 = this.R;
                                        if (b69Var5 != null) {
                                            b69Var5.n1(null, null);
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
                                        long j3 = wp7.A1(this.currentAccount).getLong("dialog_join_requested_time_" + this.l1, -1L);
                                        if (j3 <= 0 || System.currentTimeMillis() - j3 >= 120000) {
                                            b59 b59Var2 = this.d0;
                                            if (b59Var2 == null || !b59Var2.f()) {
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
                                                i3 = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? an.m : i);
                                            } else {
                                                i3 = i;
                                            }
                                            if (this.a != null && i2 <= this.R2) {
                                                i5 = this.I0;
                                                if (i5 != 0) {
                                                }
                                                i4 = i;
                                                d69Var = this.a;
                                                if (d69Var != null) {
                                                    d69Var.setTranslateSelectorPosition(this.S3);
                                                }
                                                b59Var = this.d0;
                                                if (b59Var != null) {
                                                    b59Var.o(7, z2);
                                                }
                                                ib9Var = this.f0;
                                                if (ib9Var != null) {
                                                    TLRPC.UserFull userFull15 = this.z2;
                                                    if (userFull15 != null) {
                                                        ib9Var.setMusicDocument(userFull15.saved_music);
                                                    }
                                                    this.f0.setVisibility(this.T4 ? i4 : 8);
                                                    if (this.U4) {
                                                        this.g0.setBalance(this.z2.wallet_card.totalBalance());
                                                    }
                                                    r89 r89Var = this.g0;
                                                    if (!this.U4) {
                                                        i4 = 8;
                                                    }
                                                    r89Var.setVisibility(i4);
                                                    this.f0.invalidate();
                                                    this.g0.invalidate();
                                                    return;
                                                }
                                                return;
                                            }
                                            i4 = i;
                                            this.G0 = i4;
                                            d69Var = this.a;
                                            if (d69Var != null) {
                                            }
                                            b59Var = this.d0;
                                            if (b59Var != null) {
                                            }
                                            ib9Var = this.f0;
                                            if (ib9Var != null) {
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
                                d69Var = this.a;
                                if (d69Var != null) {
                                }
                                b59Var = this.d0;
                                if (b59Var != null) {
                                }
                                ib9Var = this.f0;
                                if (ib9Var != null) {
                                }
                            }
                            i4 = i;
                            this.G0 = i4;
                            d69Var = this.a;
                            if (d69Var != null) {
                            }
                            b59Var = this.d0;
                            if (b59Var != null) {
                            }
                            ib9Var = this.f0;
                            if (ib9Var != null) {
                            }
                        }
                    }
                    TLRPC.ChatFull chatFull11 = this.y2;
                    if ((chatFull11 != null && chatFull11.can_view_stars_revenue && (bw0.g(this.currentAccount).c(-this.i1).amount > 0 || !bw0.g(this.currentAccount).k(-this.i1).a[0].isEmpty())) || ((chatFull = this.y2) != null && chatFull.can_view_revenue && bw0.g(this.currentAccount).i(-this.i1) > 0)) {
                        int i104 = this.R2;
                        this.O4 = i104;
                        this.R2 = i104 + 2;
                        this.P4 = i104 + 1;
                    }
                    if (xg2.T(this.I2)) {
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
                    d69Var = this.a;
                    if (d69Var != null) {
                    }
                    b59Var = this.d0;
                    if (b59Var != null) {
                    }
                    ib9Var = this.f0;
                    if (ib9Var != null) {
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
            d69Var = this.a;
            if (d69Var != null) {
            }
            b59Var = this.d0;
            if (b59Var != null) {
            }
            ib9Var = this.f0;
            if (ib9Var != null) {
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
        d69Var = this.a;
        if (d69Var != null) {
        }
        b59Var = this.d0;
        if (b59Var != null) {
        }
        ib9Var = this.f0;
        if (ib9Var != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:152:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x044a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean D3(float f, float f2, int i, View view) {
        TLRPC.Chat O0;
        String K;
        uec b;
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
        if (i == this.P3 || i == this.Z2) {
            if (this.h1 == 0) {
                if (this.i1 != 0 && (O0 = getMessagesController().O0(Long.valueOf(this.i1))) != null && (this.j1 != 0 || xg2.t0(O0))) {
                    K = xg2.K(O0, false);
                    b = cm3.b(K, O0.usernames);
                    if (this.h1 != 0) {
                    }
                }
                return false;
            }
            TLRPC.User b22 = getMessagesController().b2(Long.valueOf(this.h1));
            K = nee.p(b22);
            if (b22 != null && K != null) {
                b = cm3.b(K, b22.usernames);
                if (this.h1 != 0) {
                    TLRPC.Chat O02 = getMessagesController().O0(Long.valueOf(this.i1));
                    if (xg2.t0(O02)) {
                        StringBuilder sb2 = new StringBuilder("https://");
                        sb2.append(getMessagesController().S2);
                        sb2.append("/");
                        sb2.append(xg2.K(O02, false));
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
                    a79 a79Var = new a79(this, getParentActivity(), sb, sb);
                    showDialog(a79Var);
                    if (b != null && !b.editable) {
                        g1d g1dVar = new g1d();
                        z2c z2cVar = new z2c();
                        z2cVar.username = b.username;
                        g1dVar.collectible = z2cVar;
                        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(g1dVar, new l39(this, b, a79Var, b2)), getClassGuid());
                        return true;
                    }
                } else if (!f2(i, view3)) {
                    if (b != null && !b.editable) {
                        g1d g1dVar2 = new g1d();
                        z2c z2cVar2 = new z2c();
                        z2cVar2.username = b.username;
                        g1dVar2.collectible = z2cVar2;
                        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(g1dVar2, new tn7(this, b, (byte) 14)), getClassGuid());
                        return true;
                    }
                    try {
                        w51.b0(this).i(oo6.M0(2131743114, null)).j();
                        ((ClipboardManager) org.telegram.messenger.a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", "@" + K));
                        return true;
                    } catch (Exception e) {
                        lk4.g(e, true);
                        return true;
                    }
                }
            }
            return false;
            return true;
        }
        if (i != this.L3) {
            if (i == this.K3 || i == this.X2) {
                if (!f2(i, view3)) {
                    TLRPC.User b23 = getMessagesController().b2(Long.valueOf(this.h1));
                    if (b23 != null && (str = b23.phone) != null && str.length() != 0 && getParentActivity() != null) {
                        byte b4 = 3;
                        if (i == this.K3 && b23.phone.startsWith("888")) {
                            y2c y2cVar = new y2c();
                            String str5 = b23.phone;
                            y2cVar.phone = str5;
                            g1d g1dVar3 = new g1d();
                            g1dVar3.collectible = y2cVar;
                            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(g1dVar3, new l39(this, str5, b23, b4)), getClassGuid());
                            return true;
                        }
                        w66 K2 = w66.K(this, view3);
                        K2.Z(this.a.c1(view3, false));
                        K2.w = false;
                        if (i == this.K3) {
                            TLRPC.UserFull userFull3 = this.z2;
                            if (userFull3 != null && userFull3.phone_calls_available) {
                                K2.b(R.drawable.msg_calls, oo6.M0(2131752543, null), new d59(this, b23, b3), false);
                                if (this.z2.video_calls_available) {
                                    K2.b(R.drawable.msg_videocall, oo6.M0(2131743057, null), new d59(this, b23, b2), false);
                                }
                            }
                            if (!this.p5) {
                                K2.b(R.drawable.msg_calls_regular, oo6.M0(2131752577, null), new d59(this, b23, b4), false);
                            }
                        }
                        K2.b(R.drawable.msg_copy, oo6.M0(2131751690, null), new d59(this, b23, (byte) 4), false);
                        if (this.p5) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(an.X2(oo6.M0(2131754203, null)));
                            int indexOf = TextUtils.indexOf((CharSequence) spannableStringBuilder, '*');
                            int lastIndexOf = TextUtils.lastIndexOf(spannableStringBuilder, '*');
                            if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
                                spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                                spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                                int i2 = lastIndexOf - 1;
                                spannableStringBuilder.setSpan(new wae(an.o()), indexOf, i2, 33);
                                spannableStringBuilder.setSpan(new yw4(fqd.C6, this.D0), indexOf, i2, 33);
                            }
                            K2.k();
                            byte b5 = 13;
                            K2.p(13, an.M(200.0f), spannableStringBuilder);
                            if (K2.C() instanceof TextView) {
                                TextView textView = (TextView) K2.C();
                                int i3 = fqd.C5;
                                hrd.R(textView, fqd.W(fqd.u0(i3, this.D0), 0, 6), null, hrd.M(i3), this.D0);
                                textView.setOnClickListener(new o30(b5));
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
                                t0c t0cVar = chatFull.location;
                                if (t0cVar instanceof u0c) {
                                    str4 = ((u0c) t0cVar).address;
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
                            boolean t = wp7.w1(this.currentAccount).o4.t();
                            boolean[] zArr = {i == this.a3 || i == this.O3 || i == this.N3};
                            String D0 = o6e.D0();
                            pv pvVar = new pv(this, view3, str6, i, zArr, strArr, D0);
                            if (zArr[0]) {
                                cyg.b(str6, new fy1(this, strArr, zArr, D0, t, pvVar), new yb8(pvVar, (byte) 21), false);
                                return true;
                            }
                            pvVar.run();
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
                            t7.c(false, false, c0Var, R.drawable.msg_copy, oo6.M0(2131751690, null), false, this.D0).setOnClickListener(new dh((org.telegram.ui.ActionBar.e) this, (Object) atomicReference, (Serializable) str7, i, (byte) 6));
                            o8 o8Var = new o8(c0Var, -2, -2);
                            o8Var.e = true;
                            o8Var.c = (short) 220;
                            o8Var.setOutsideTouchable(true);
                            o8Var.setClippingEnabled(true);
                            o8Var.setAnimationStyle(R.style.PopupContextAnimation);
                            o8Var.setFocusable(true);
                            c0Var.measure(View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), TLObject.FLAG_31));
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
                            if (an.S1()) {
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
                r0c r0cVar = userFull2.business_work_hours;
                if (r0cVar != null) {
                    str2 = j98.s0(this.currentAccount, userFull2.user, r0cVar);
                    String str72 = str2;
                    AtomicReference atomicReference2 = new AtomicReference();
                    c0 c0Var2 = new c0(R.drawable.popup_fixed_alert, 0, this.D0, getParentActivity());
                    c0Var2.a0 = new Path();
                    c0Var2.setFitItems(true);
                    t7.c(false, false, c0Var2, R.drawable.msg_copy, oo6.M0(2131751690, null), false, this.D0).setOnClickListener(new dh((org.telegram.ui.ActionBar.e) this, (Object) atomicReference2, (Serializable) str72, i, (byte) 6));
                    o8 o8Var2 = new o8(c0Var2, -2, -2);
                    o8Var2.e = true;
                    o8Var2.c = (short) 220;
                    o8Var2.setOutsideTouchable(true);
                    o8Var2.setClippingEnabled(true);
                    o8Var2.setAnimationStyle(R.style.PopupContextAnimation);
                    o8Var2.setFocusable(true);
                    c0Var2.measure(View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), TLObject.FLAG_31));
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
                    if (an.S1() && (view2 = this.parentLayout.getView()) != null) {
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
        sa9 sa9Var = this.z0;
        if (sa9Var != null) {
            sa9Var.setActive(!z);
        }
        this.actionBar.G(z);
        this.b0.setVisibility(i);
        r69 r69Var = this.y0;
        if (r69Var != null) {
            r69Var.setVisibility(i);
        }
        this.f.setVisibility(i);
        this.r.setVisibility(i);
        v3b v3bVar = this.W0;
        if (v3bVar != null) {
            v3bVar.setAlpha(1.0f);
            this.W0.setVisibility(i);
        }
        this.X0.setVisibility(i);
        this.i0.setAlpha(1.0f);
        this.b0.setAlpha(1.0f);
        r69 r69Var2 = this.y0;
        if (r69Var2 != null) {
            r69Var2.setAlpha(1.0f);
        }
        sa9 sa9Var2 = this.z0;
        if (sa9Var2 != null) {
            sa9Var2.setAlpha(1.0f);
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

    @Override // iw6
    public final eb5 E() {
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
            F3(Q1(), org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? an.m : 0));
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

    public final j4b F2() {
        i22 i22Var;
        j4b titleTextView;
        if (this.M1 == 2 || (i22Var = this.v5) == null || i22Var.r() == null || (titleTextView = this.v5.r().getTitleTextView()) == null) {
            return null;
        }
        if ((titleTextView.getRightDrawable2() == null || this.f.getRightDrawable2() != null) && !O2(titleTextView)) {
            return null;
        }
        return titleTextView;
    }

    public final void F3(float f, float f2) {
        float max = Math.max(0.0f, Math.min(1.0f, (this.T1 - r2()) / ((this.a.getMeasuredWidth() - f2) - s2())));
        float O = ((an.O(8.0f) + (an.M(42.0f) * ((this.T1 >= ((float) r2()) || max >= 0.33f) ? an.V1(2.2857144f, 3.2857144f, Math.min(1.0f, max * 3.0f)) : w50.A(f, 72.0f, 24.0f, 42.0f)))) * f) + ((float) Math.floor(this.actionBar.getTranslationY() + (uwb.f(f, 1.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f, this.actionBar.getOccupyStatusBar() ? an.m : 0) - (an.p * 21.0f))));
        this.i2 = (an.M(7.0f) * f) + an.M(1.3f) + O;
        this.k2 = (((float) Math.floor(an.p * 11.0f)) * f) + O + an.M(24.0f);
    }

    public final void F4(boolean z) {
        org.telegram.ui.ActionBar.a aVar;
        if ((this.y0 == null && this.z0 == null) || (aVar = this.actionBar) == null || this.simpleActionBar == null) {
            return;
        }
        float f = aVar.getOccupyStatusBar() ? an.m : 0.0f;
        int M = an.M(7.0f);
        float right = this.simpleActionBar.getBackButton().getRight() + M;
        float menuPillLeft = this.simpleActionBar.getMenuPillLeft() - M;
        r69 r69Var = this.y0;
        if (r69Var != null) {
            float x = wr1.x(this.actionBar.getHeight(), f, 2.0f, f);
            boolean z2 = Math.abs(right - r69Var.j0) > 0.1f || Math.abs(menuPillLeft - r69Var.k0) > 0.1f || Math.abs(x - r69Var.l0) > 0.1f;
            r69Var.j0 = right;
            r69Var.k0 = menuPillLeft;
            if (z) {
                r69Var.q0.f(true, menuPillLeft);
            }
            r69Var.l0 = x;
            if (z2) {
                r69Var.invalidate();
            }
        }
        sa9 sa9Var = this.z0;
        if (sa9Var != null) {
            float x2 = wr1.x(this.actionBar.getHeight(), f, 2.0f, f);
            int s2 = s2();
            boolean z3 = Math.abs(right - sa9Var.y) > 0.1f || Math.abs(menuPillLeft - sa9Var.H) > 0.1f || Math.abs(x2 - sa9Var.I) > 0.1f;
            sa9Var.y = right;
            sa9Var.H = menuPillLeft;
            if (z) {
                sa9Var.L.f(true, menuPillLeft);
            }
            sa9Var.I = x2;
            sa9Var.K = s2 + x2;
            if (z3) {
                sa9Var.invalidate();
            }
        }
    }

    public final w83 G2() {
        w83 w83Var = this.M;
        if (w83Var != null) {
            return w83Var;
        }
        this.y = fqd.O1.getConstantState().newDrawable().mutate();
        this.L = fqd.P1.getConstantState().newDrawable().mutate();
        mp7 mp7Var = this.B6;
        if (mp7Var != null) {
            boolean o = mp7Var.o(fqd.I.o());
            mp7 mp7Var2 = this.B6;
            int a = fqd.a(0.1f, fqd.I.o() ? -0.1f : -0.08f, o ? mp7Var2.k() : mp7Var2.i());
            Drawable drawable = this.y;
            int U0 = an.U0(this.i6, 1.0f, a, fqd.u0(fqd.xj, this.D0));
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            drawable.setColorFilter(U0, mode);
            this.L.setColorFilter(an.U0(this.i6, 1.0f, -1, fqd.u0(fqd.X5, this.D0)), mode);
        }
        w83 w83Var2 = new w83(new jr2(this.y, this.L), getParentActivity().getDrawable(R.drawable.verified_profile));
        this.M = w83Var2;
        return w83Var2;
    }

    public final void G3() {
        d69 d69Var = this.a;
        if (d69Var == null || this.c == null || d69Var.getChildCount() <= 0 || this.H6) {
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
            v69 v69Var = this.X;
            if (v69Var != null && (v69Var.getForeground() instanceof ColorDrawable)) {
                ((ColorDrawable) this.X.getForeground()).setColor(fr2.p(fqd.u0(fqd.X5, this.D0), 100));
            }
            float f = this.i6;
            Drawable drawable = this.H;
            int[] iArr = this.n7;
            if (drawable != null) {
                int U0 = an.U0(f, 1.0f, fqd.u0(fqd.ii, this.D0), fqd.u0(fqd.xj, this.D0));
                int i = iArr[6];
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                if (U0 != i) {
                    drawable.setColorFilter(new PorterDuffColorFilter(U0, mode));
                }
                iArr[6] = U0;
            }
            Drawable drawable2 = this.j7;
            if (drawable2 != null) {
                int u0 = fqd.u0(fqd.P6, this.D0);
                int i2 = iArr[3];
                PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
                if (u0 != i2) {
                    drawable2.setColorFilter(new PorterDuffColorFilter(u0, mode2));
                }
                iArr[3] = u0;
            }
            Drawable drawable3 = this.k7;
            if (drawable3 != null) {
                int u02 = fqd.u0(fqd.p8, this.D0);
                int i3 = iArr[4];
                PorterDuff.Mode mode3 = PorterDuff.Mode.MULTIPLY;
                if (u02 != i3) {
                    drawable3.setColorFilter(new PorterDuffColorFilter(u02, mode3));
                }
                iArr[4] = u02;
            }
            Drawable drawable4 = this.l7;
            if (drawable4 != null) {
                int u03 = fqd.u0(fqd.z8, this.D0);
                int i4 = iArr[5];
                PorterDuff.Mode mode4 = PorterDuff.Mode.SRC_IN;
                if (u03 != i4) {
                    drawable4.setColorFilter(new PorterDuffColorFilter(u03, mode4));
                }
                iArr[5] = u03;
            }
            gr2 gr2Var = this.m7;
            if (gr2Var != null) {
                gr2Var.y = fqd.u0(fqd.fk, this.D0);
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
            lk4.g(e, true);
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
            xh6 xh6Var = new xh6(getParentActivity(), 2, 0.6f);
            xh6Var.a = this.V4;
            xh6Var.p = -this.a.getPaddingTop();
            this.c.v0(xh6Var);
        }
    }

    public final void H4() {
        TLRPC.UserFull userFull;
        if (this.b1 == null) {
            return;
        }
        an.Y3(this.b1, this.H2 == null && (((userFull = this.z2) != null && userFull.ttl_period > 0) || (this.y2 != null && xg2.y(13, this.I2) && this.y2.ttl_period > 0)), 0.8f, true, this.A5);
    }

    @Override // sp3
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
            an.a3(getParentActivity(), this.classGuid);
            an.l3(getParentActivity(), this.classGuid);
        }
        ValueAnimator valueAnimator = this.Z1;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.Z1.cancel();
        }
        sa9 sa9Var = this.z0;
        if (sa9Var != null) {
            sa9Var.setActive(!z);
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
        v3b v3bVar = this.W0;
        if (v3bVar != null) {
            v3bVar.setVisibility(i);
        }
        this.X0.setVisibility(i);
        this.X0.getSearchContainer().setVisibility(this.Y1 <= 0.5f ? 0 : 8);
        this.b.setEmptyView(this.S);
        this.b0.setClickable(false);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: z59
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                RectF rectF = ProfileActivity.o7;
                ProfileActivity.this.e3(ofFloat, f, z);
            }
        });
        ofFloat.addListener(new e79(this, z, b));
        if (!z) {
            this.g5 = true;
            G3();
            an.Z2(getParentActivity(), this.classGuid);
            this.S.setPreventMoving(true);
        }
        ofFloat.setDuration(220L);
        ofFloat.setInterpolator(c93.f);
        this.Z1 = ofFloat;
        return ofFloat;
    }

    public final void I4(boolean z) {
        boolean z2;
        TLRPC.ChatFull chatFull;
        float Q1 = Q1();
        this.p6 = Q1 > 0.2f && !this.a2 && (this.u0 == null || this.S2 == -1);
        W1();
        ti9 ti9Var = this.s;
        if (ti9Var == null || ti9Var.getVisibility() == 8) {
            z2 = false;
        } else {
            this.s.setTranslationY((((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? an.m : 0)) + this.T1) + this.X1) - an.M(29.5f));
            z2 = Q1 > 0.2f && !this.a2 && !this.v1 && (this.u0 == null || this.S2 == -1);
            if (z2 && this.i1 != 0) {
                z2 = (!xg2.T(this.I2) || this.I2.megagroup || (chatFull = this.y2) == null || chatFull.linked_chat_id == 0 || (this.H3 == -1 && this.I3 == -1)) ? false : true;
            }
            if (!this.J1) {
                if (z2 != (this.s.getTag() == null)) {
                    ti9 ti9Var2 = this.s;
                    if (z2) {
                        ti9Var2.setTag(null);
                    } else {
                        ti9Var2.setTag(0);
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
                            this.w.playTogether(ObjectAnimator.ofFloat(this.s, (Property<ti9, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.s, (Property<ti9, Float>) View.SCALE_Y, 1.0f), ObjectAnimator.ofFloat(this.s, (Property<ti9, Float>) View.ALPHA, 1.0f));
                        } else {
                            animatorSet2.setInterpolator(new AccelerateInterpolator());
                            this.w.playTogether(ObjectAnimator.ofFloat(this.s, (Property<ti9, Float>) View.SCALE_X, 0.2f), ObjectAnimator.ofFloat(this.s, (Property<ti9, Float>) View.SCALE_Y, 0.2f), ObjectAnimator.ofFloat(this.s, (Property<ti9, Float>) View.ALPHA, 0.0f));
                        }
                        this.w.setDuration(150L);
                        this.w.addListener(new s69(this, b));
                        this.w.start();
                    } else {
                        this.s.setScaleX(z2 ? 1.0f : 0.2f);
                        this.s.setScaleY(z2 ? 1.0f : 0.2f);
                        this.s.setAlpha(z2 ? 1.0f : 0.0f);
                    }
                }
            }
        }
        r69 r69Var = this.y0;
        if (r69Var != null) {
            float measuredWidth = this.c0.getMeasuredWidth() - an.M(40.0f);
            int i = this.actionBar.getOccupyStatusBar() ? an.m : 0;
            r69Var.m0 = measuredWidth;
            r69Var.o0 = z2;
            r69Var.n0 = (org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + i;
            r69Var.invalidate();
        }
        sa9 sa9Var = this.z0;
        if (sa9Var != null) {
            sa9Var.setExpandCoords(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? an.m : 0) + this.T1 + this.X1);
        }
    }

    public final boolean J2() {
        return this.h1 != 0 && getMessagesController().E0().f(this.h1);
    }

    public final void J4() {
        vxa vxaVar;
        qya qyaVar;
        nj6 nj6Var;
        int u0;
        this.C6.clear();
        q89 q89Var = this.g1;
        if (q89Var != null) {
            q89Var.a(this.B6, true);
        }
        q69 q69Var = this.r;
        if (q69Var != null) {
            this.r.setTextColor(fr2.f(this.o2, N1(q69Var.getTag() instanceof Integer ? fqd.u0(((Integer) this.r.getTag()).intValue(), this.D0) : fqd.u0(fqd.v8, this.D0), Boolean.valueOf(this.N0[0])), -1275068417));
        }
        o89 o89Var = this.U6;
        if (o89Var != null) {
            o89Var.a(fr2.f(this.o2, fqd.q1(0.5f, fqd.a(0.18f, -0.1f, this.f1)), 603979775));
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.L(fr2.f(this.i6, this.B6 != null ? -1 : fqd.u0(fqd.p8, this.D0), fqd.u0(fqd.s8, this.D0)), false);
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            mp7 mp7Var = this.B6;
            aVar2.K(fr2.f(this.i6, mp7Var != null ? 1090519039 : mp7Var != null ? 553648127 : fqd.u0(fqd.Z7, this.D0), fqd.u0(fqd.t8, this.D0)), false);
        }
        if (this.y != null) {
            mp7 mp7Var2 = this.B6;
            if (mp7Var2 != null) {
                int g = mp7Var2.g();
                boolean o = this.B6.o(fqd.I.o());
                mp7 mp7Var3 = this.B6;
                u0 = fqd.a(0.1f, fqd.I.o() ? -0.1f : -0.08f, fr2.f(0.4f, g, o ? mp7Var3.k() : mp7Var3.i()));
            } else {
                u0 = fqd.u0(fqd.ii, this.D0);
            }
            this.y.setColorFilter(an.U0(this.i6, 1.0f, u0, fqd.u0(fqd.xj, this.D0)), PorterDuff.Mode.MULTIPLY);
        }
        if (this.L != null) {
            this.L.setColorFilter(an.U0(this.i6, 1.0f, this.B6 != null ? -1 : fqd.u0(fqd.ji, this.D0), fqd.u0(fqd.X5, this.D0)), PorterDuff.Mode.MULTIPLY);
        }
        cv1 cv1Var = this.f;
        if (cv1Var != null) {
            cv1Var.setTextColor(fr2.f(this.o2, fr2.f(this.i6, this.B6 != null ? -1 : fqd.u0(fqd.ei, this.D0), fqd.u0(fqd.xj, this.D0)), -1));
        }
        s90 s90Var = this.d1;
        if (s90Var != null && (nj6Var = (nj6) s90Var.e) != null) {
            nj6Var.invalidate();
        }
        Drawable drawable = this.x;
        if (drawable != null) {
            drawable.setColorFilter(this.B6 == null ? fr2.f(this.W1, fqd.u0(fqd.ad, this.D0), -1) : -1, PorterDuff.Mode.MULTIPLY);
        }
        ib9 ib9Var = this.f0;
        if (ib9Var != null) {
            ib9Var.setColor(this.B6);
        }
        an.e0(this.a, new e59(this, (byte) 3));
        b69 b69Var = this.R;
        if (b69Var != null && (qyaVar = b69Var.z0) != null) {
            qyaVar.updateColors();
        }
        b69 b69Var2 = this.R;
        if (b69Var2 != null && (vxaVar = b69Var2.O) != null) {
            vxaVar.p();
        }
        K4();
        j4();
        r69 r69Var = this.y0;
        if (r69Var != null) {
            r69Var.f(true, true);
        }
        sa9 sa9Var = this.z0;
        if (sa9Var != null) {
            sa9Var.c();
        }
    }

    public final boolean K2() {
        if (this.I2 != null) {
            return getMessagesController().q2(this.I2);
        }
        wp7 messagesController = getMessagesController();
        TLRPC.UserFull userFull = this.z2;
        messagesController.getClass();
        return wp7.U2(userFull);
    }

    public final void K3() {
        b59 b59Var = this.d0;
        if (b59Var != null) {
            if (this.v1) {
                b59Var.I = (byte) 6;
                return;
            }
            if (this.t1) {
                b59Var.I = (byte) 5;
                return;
            }
            if (this.v2) {
                b59Var.I = (byte) 2;
                return;
            }
            if (this.h1 != 0) {
                b59Var.I = (byte) 0;
                return;
            }
            if (this.i1 != 0) {
                TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(this.i1));
                if (!xg2.T(O0)) {
                    this.d0.I = (byte) 3;
                    return;
                }
                boolean n0 = xg2.n0(O0);
                b59 b59Var2 = this.d0;
                if (n0) {
                    b59Var2.I = (byte) 3;
                } else if (xg2.c0(O0)) {
                    b59Var2.I = (byte) 4;
                } else {
                    b59Var2.I = (byte) 1;
                }
            }
        }
    }

    public final void K4() {
        if (this.s != null) {
            try {
                int u0 = fqd.u0(fqd.gi, this.D0);
                int u02 = fqd.u0(fqd.hi, this.D0);
                int u03 = fqd.u0(fqd.fi, this.D0);
                if (this.B6 != null && fqd.d1(u0)) {
                    u0 = fqd.a(0.05f, -0.04f, this.B6.c(false));
                    mp7 mp7Var = this.B6;
                    if (mp7Var != null) {
                        int d = mp7Var.d(fqd.I.o());
                        u02 = fqd.z(fqd.I.o(), fqd.u0(fqd.p6, this.D0), d, u02, d);
                    }
                    u03 = -1;
                }
                ti9 ti9Var = this.K6;
                ti9 ti9Var2 = this.s;
                int[] iArr = this.L6;
                if (ti9Var == ti9Var2 && iArr[0] == u0 && iArr[1] == u02 && iArr[2] == u03) {
                    return;
                }
                this.K6 = ti9Var2;
                iArr[0] = u0;
                iArr[1] = u02;
                iArr[2] = u03;
                Drawable mutate = this.fragmentView.getContext().getResources().getDrawable(R.drawable.floating_shadow_profile).mutate();
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                mutate.setColorFilter(new PorterDuffColorFilter(-16777216, mode));
                jr2 jr2Var = new jr2(mutate, fqd.g0(an.M(56.0f), u0, u02), 0, 0);
                int M = an.M(56.0f);
                int M2 = an.M(56.0f);
                jr2Var.e = M;
                jr2Var.f = M2;
                this.s.setBackground(jr2Var);
                this.s.setColorFilter(new PorterDuffColorFilter(u03, mode));
            } catch (Exception unused) {
            }
        }
    }

    @Override // b06
    public final void L(float f) {
        xn5 xn5Var = this.k0;
        if (xn5Var == null) {
            return;
        }
        xn5Var.setProgress(f);
        this.r0.O(this.O2, f);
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
        o89 o89Var;
        int i;
        int f2;
        sa9 sa9Var;
        q89 q89Var;
        if (this.actionBar != null) {
            this.glassEngine.g();
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? an.m : 0);
            this.p2 = f;
            float W1 = an.W1(f, this.q2);
            this.o2 = W1;
            V1();
            this.b0.setScaleX(this.f2);
            this.b0.setScaleY(this.f2);
            this.b0.setTranslationY(an.V1((float) Math.ceil(this.e2), 0.0f, W1));
            this.i0.setRoundRadiusForExpand((int) an.V1(C2(), 0.0f, W1));
            o69 o69Var = this.i0;
            float f3 = this.f2;
            boolean z2 = this.t2;
            o69Var.L = W1;
            o69Var.M = f3;
            o69Var.K = z2;
            r69 r69Var = this.y0;
            if (r69Var != null) {
                r69Var.setExpandProgress(W1);
            }
            sa9 sa9Var2 = this.z0;
            if (sa9Var2 != null) {
                sa9Var2.setExpandProgress(W1);
            }
            tdb tdbVar = this.W;
            if (tdbVar != null) {
                tdbVar.setParentExpanded(W1);
            }
            b59 b59Var = this.d0;
            if (b59Var != null) {
                b59Var.setParentExpanded(W1);
            }
            N3(W1);
            ib9 ib9Var = this.f0;
            if (ib9Var != null) {
                ib9Var.setParentExpanded(W1);
            }
            v3b v3bVar = this.X0;
            if (v3bVar != null) {
                float f4 = 1.0f - W1;
                v3bVar.setAlpha(f4);
                this.X0.setScaleY(f4);
                this.X0.setVisibility(0);
                v3b v3bVar2 = this.X0;
                v3bVar2.setClickable(v3bVar2.getAlpha() > 0.5f);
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
            vaa vaaVar = this.O;
            if (vaaVar != null) {
                vaaVar.b(fr2.f(W1, fqd.u0(fqd.b8, this.D0), -1275068417));
            }
            Drawable drawable = this.x;
            if (drawable != null) {
                drawable.setColorFilter(this.B6 != null ? -1 : fr2.f(W1, fqd.u0(fqd.ad, this.D0), -1), PorterDuff.Mode.MULTIPLY);
            }
            w83 w83Var = this.M;
            if (w83Var != null) {
                w83Var.a(W1);
            }
            w83 w83Var2 = this.N;
            if (w83Var2 != null) {
                w83Var2.a(W1);
            }
            k4(W1);
            float f5 = this.h2;
            float f6 = this.j2;
            float O = an.O(8.0f);
            float O2 = an.O(this.t2 ? 8.0f : -24.0f);
            float O3 = an.O(18.0f) - ((FrameLayout.LayoutParams) this.f.getLayoutParams()).leftMargin;
            float f7 = currentActionBarHeight;
            float k2 = (((this.T1 + f7) - k2()) - an.O(30.0f)) - this.f.getBottom();
            float x = wr1.x(O3, f5, 2.0f, O + f5);
            float f8 = this.i2;
            float f9 = 1.0f - W1;
            float f10 = f9 * f9;
            float f11 = f9 * 2.0f * W1;
            float f12 = (x * f11) + (f5 * f10);
            float f13 = W1 * W1;
            float f14 = (O3 * f13) + f12;
            float x2 = (k2 * f13) + (wr1.x(k2, f8, 2.0f, O2 + f8) * f11) + (f8 * f10);
            float O4 = an.O(16.0f) - ((FrameLayout.LayoutParams) this.r.getLayoutParams()).leftMargin;
            float k22 = (((this.T1 + f7) - k2()) - an.O(10.0f)) - this.r.getBottom();
            float x3 = wr1.x(O4, f6, 2.0f, O + f6);
            float f15 = this.k2;
            float f16 = (O4 * f13) + (x3 * f11) + (f6 * f10);
            float x4 = (f13 * k22) + (f11 * wr1.x(k22, f15, 2.0f, O2 + f15)) + (f10 * f15);
            float floor = ((float) Math.floor(this.actionBar.getTranslationY() + (((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + (this.actionBar.getOccupyStatusBar() ? an.m : 0)) - (an.p * 21.0f)))) + an.M(1.3f);
            float O5 = an.O(22.7f) + floor;
            this.f.setTranslationX(f14);
            this.f.setTranslationY(Math.max(floor, x2));
            this.r.setTranslationX(u2(f16, Math.min(1.0f, Q1) * this.R6));
            this.r.setTranslationY(v2(Math.max(O5, x4)));
            e4();
            x4();
            Object tag = this.r.getTag();
            if (tag instanceof Integer) {
                Integer num = (Integer) tag;
                u0 = fqd.u0(num.intValue(), this.D0);
                if (num.intValue() == fqd.ki) {
                    z = true;
                    this.r.setTextColor(fr2.f(W1, N1(u0, Boolean.valueOf(z)), -1275068417));
                    if (this.T1 > s2()) {
                        this.f.setPivotY(an.Y1(W1, 0, r4.getMeasuredHeight()));
                        float f17 = (0.12f * Q1) + 1.0f;
                        this.f.setScaleX(an.V1(f17, 1.38f, W1));
                        this.f.setScaleY(an.V1(f17, 1.38f, W1));
                    }
                    l3(0, Math.min(1.0f, Q1), true);
                    o89Var = this.U6;
                    if (o89Var != null) {
                        o89Var.a(fr2.f(this.o2, fqd.q1(0.5f, fqd.a(0.18f, -0.1f, this.f1)), 603979775));
                    }
                    cv1 cv1Var = this.f;
                    if (this.B6 == null) {
                        f2 = -1;
                        i = -1;
                    } else {
                        i = -1;
                        f2 = fr2.f(this.o2, fqd.u0(fqd.ei, this.D0), -1);
                    }
                    cv1Var.setTextColor(f2);
                    this.actionBar.L(this.B6 == null ? i : fr2.f(W1, fqd.u0(fqd.p8, this.D0), i), false);
                    this.actionBar.setMenuOffsetSuppressed(true);
                    this.i0.setForegroundAlpha(W1);
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b0.getLayoutParams();
                    layoutParams.width = (int) an.V1(an.O(100.0f), this.a.getMeasuredWidth() / this.f2, W1);
                    layoutParams.height = (int) an.V1(an.O(100.0f), (this.T1 + f7) / this.f2, W1);
                    j2();
                    this.b0.requestLayout();
                    sa9Var = this.z0;
                    if (sa9Var != null) {
                        sa9Var.setExpandProgress(W1);
                    }
                    h4();
                    q89Var = this.g1;
                    if (q89Var == null && q89Var.O) {
                        q89Var.invalidate();
                        return;
                    }
                }
            } else {
                u0 = fqd.u0(fqd.v8, this.D0);
            }
            z = false;
            this.r.setTextColor(fr2.f(W1, N1(u0, Boolean.valueOf(z)), -1275068417));
            if (this.T1 > s2()) {
            }
            l3(0, Math.min(1.0f, Q1), true);
            o89Var = this.U6;
            if (o89Var != null) {
            }
            cv1 cv1Var2 = this.f;
            if (this.B6 == null) {
            }
            cv1Var2.setTextColor(f2);
            this.actionBar.L(this.B6 == null ? i : fr2.f(W1, fqd.u0(fqd.p8, this.D0), i), false);
            this.actionBar.setMenuOffsetSuppressed(true);
            this.i0.setForegroundAlpha(W1);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.b0.getLayoutParams();
            layoutParams2.width = (int) an.V1(an.O(100.0f), this.a.getMeasuredWidth() / this.f2, W1);
            layoutParams2.height = (int) an.V1(an.O(100.0f), (this.T1 + f7) / this.f2, W1);
            j2();
            this.b0.requestLayout();
            sa9Var = this.z0;
            if (sa9Var != null) {
            }
            h4();
            q89Var = this.g1;
            if (q89Var == null) {
            }
        }
    }

    @Override // jza
    public final void M() {
        H3(false);
    }

    public final void M1() {
        org.telegram.ui.ActionBar.a aVar;
        if (this.R == null || (aVar = this.actionBar) == null) {
            return;
        }
        int i = aVar.getOccupyStatusBar() ? an.m : 0;
        int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i;
        int[] iArr = t0b.i2;
        int z = cz6.z(6.666f, wi0.h(currentActionBarHeight - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()), currentActionBarHeight);
        int g = wi0.g(i) + currentActionBarHeight + z;
        this.m6 = g;
        this.R.o1(z, g, wi0.g(this.e7), this.e7 + this.c7);
        if (!this.P5) {
            currentActionBarHeight += an.M(44.0f);
        }
        this.n6 = currentActionBarHeight;
        r4();
        U1();
    }

    public final boolean M2(vb2 vb2Var) {
        i22 i22Var = this.v5;
        if (((i22Var instanceof qx1) && !((qx1) i22Var).B4) || !(vb2Var.getSubtitleTextView() instanceof j4b)) {
            return false;
        }
        return !TextUtils.equals(((j4b) vb2Var.getSubtitleTextView()).getText() != null ? r3.toString() : null, this.r.getText() != null ? this.r.getText().toString() : null);
    }

    public final int N1(int i, Boolean bool) {
        if (this.B6 == null) {
            return i;
        }
        int u0 = fqd.u0(fqd.m8, this.D0);
        int f = fr2.f(0.5f, this.B6.m(fqd.I.o()), this.B6.n(fqd.I.o()));
        if (fqd.d1(u0)) {
            return fqd.z(fqd.I.o(), u0, f, i, (bool == null || bool.booleanValue()) ? f : fqd.q1(0.7f, f));
        }
        return (bool == null || bool.booleanValue()) ? f : fqd.a(-0.2f, 0.2f, fqd.q1(0.7f, f));
    }

    public final boolean N2() {
        return (this.u0 == null || this.v1) ? false : true;
    }

    public final void N3(float f) {
        this.b6 = f;
        y89 y89Var = this.a6;
        if (y89Var != null) {
            y89Var.c(f);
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
        t69 t69Var = this.k6;
        t69Var.getClass();
        t69Var.a(aVar, valueOf);
        if (this.i6 > 0.0f || this.o2 <= 0.0f) {
            return;
        }
        cv1 cv1Var = this.f;
        int i = -1;
        if (this.B6 != null) {
            f = -1;
        } else {
            f = fr2.f(this.o2, fqd.u0(fqd.ei, this.D0), -1);
        }
        cv1Var.setTextColor(f);
        org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
        if (this.B6 == null) {
            i = fr2.f(this.o2, fqd.u0(fqd.p8, this.D0), -1);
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
        b69 b69Var = this.R;
        if (b69Var != null) {
            b69Var.setChatInfo(this.y2);
        }
        p69 p69Var = this.r0;
        if (p69Var != null && !this.t1) {
            p69Var.setChatInfo(this.y2);
        }
        r69 r69Var = this.y0;
        if (r69Var != null && (chatFull3 = this.y2) != null) {
            r69Var.setStories(chatFull3.stories);
        }
        sa9 sa9Var = this.z0;
        if (sa9Var != null) {
            sa9Var.c();
        }
        o69 o69Var = this.i0;
        if (o69Var != null) {
            o69Var.setHasStories(j3());
        }
        h2();
        if (this.i1 != 0) {
            boolean z = z31.a;
            boolean z2 = (getMessagesController().U3() || (chatFull2 = this.y2) == null || !chatFull2.stargifts_available) ? false : true;
            this.W0.Q(38, z2);
            b59 b59Var = this.d0;
            if (b59Var != null) {
                b59Var.o(3, z2);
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
                float translationY = this.actionBar.getTranslationY() + (((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + (this.actionBar.getOccupyStatusBar() ? an.m : 0)) - an.M(21.0f));
                this.f2 = an.V1(0.42f, this.r6[0], l);
                this.d2 = an.V1(this.y6, this.r6[1], l);
                this.e2 = an.V1(translationY, this.r6[2], l);
                this.g2 = an.V1(this.r6[11], 0.0f, l);
                this.b0.setScaleX(this.f2);
                this.b0.setScaleY(this.f2);
                this.b0.setTranslationX(this.d2);
                this.b0.setTranslationY(this.e2);
                tdb tdbVar = this.W;
                if (tdbVar != null) {
                    tdbVar.setAlpha(l);
                }
                this.i0.setAlpha(1.0f);
                this.b0.setAlpha(1.0f);
                r69 r69Var = this.y0;
                if (r69Var != null) {
                    r69Var.invalidate();
                }
                sa9 sa9Var = this.z0;
                if (sa9Var != null) {
                    sa9Var.r = an.V1(0.0f, this.r6[4], f);
                    this.z0.s = an.V1(0.0f, this.r6[5], l);
                    sa9 sa9Var2 = this.z0;
                    sa9Var2.w = true;
                    sa9Var2.invalidate();
                }
                o89 o89Var = this.U6;
                if (o89Var != null) {
                    o89Var.setAlpha((int) an.V1(0.0f, this.r6[6], l));
                }
                float M = (((this.f2 * 100.0f) / 42.0f) * an.M(42.0f)) - an.M(42.0f);
                this.l0.setTranslationX(this.b0.getX() + an.M(16.0f) + M);
                this.l0.setTranslationY(this.b0.getY() + an.M(-10.0f) + M);
                this.m0.setTranslationX(this.b0.getX() + an.M(28.0f) + M);
                this.m0.setTranslationY(this.b0.getY() + an.M(26.5f) + M);
                this.n0.setTranslationX(this.b0.getX() + an.M(28.0f) + M);
                this.n0.setTranslationY(this.b0.getY() + an.M(24.0f) + M);
                this.o0.setTranslationX(this.b0.getX() + an.M(28.0f) + M);
                this.o0.setTranslationY(this.b0.getY() + an.M(24.0f) + M);
                float V1 = an.V1(y2(0), this.r6[7], l);
                float floor = ((float) Math.floor(this.actionBar.getTranslationY() + (((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + (this.actionBar.getOccupyStatusBar() ? an.m : 0)) - (an.p * 21.0f)))) + an.M(1.3f);
                float O = an.O(22.7f) + floor;
                this.i2 = an.V1(floor, this.r6[8], l);
                this.k2 = an.V1(O, this.r6[9], l);
                float M2 = (this.y6 - an.M(109.0f)) + an.M(48.0f);
                float V12 = an.V1(z2(M2, 0, this.f), this.r6[12], l);
                float V13 = an.V1(z2(M2 + this.D5, 1, this.r) - this.D5, this.r6[13], l);
                this.f.setTranslationX(V12);
                this.f.setTranslationY(this.i2);
                this.r.setTranslationX(this.D5 + V13);
                this.r.setTranslationY(this.k2);
                this.h2 = V12;
                this.j2 = V13;
                this.f.setScaleX(V1);
                this.f.setScaleY(V1);
                float V14 = an.V1(y2(1), 1.0f, l);
                this.r.setScaleX(V14);
                this.r.setScaleY(V14);
                this.r.setTranslationY(((1.0f - l) * x2()) + this.k2);
                h4();
                n4(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? an.m : 0));
                l3((int) this.r6[10], l, true);
                b59 b59Var = this.d0;
                if (b59Var != null) {
                    b59Var.setAlpha(an.V1(0.0f, this.r6[3], f));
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
                rp7 rp7Var = new rp7(this.currentAccount, a());
                this.e0 = rp7Var;
                TLRPC.UserFull userFull = this.z2;
                if (userFull != null && (document = userFull.saved_music) != null) {
                    ArrayList arrayList = rp7Var.c;
                    arrayList.clear();
                    rp7Var.b();
                    arrayList.add(0, rp7Var.d(document));
                }
            }
        }
        if (this.e0.c.isEmpty()) {
            return;
        }
        if (MediaController.x().U0 == this.e0 && MediaController.x().H((hh7) this.e0.c.get(0))) {
            z = true;
        } else {
            MediaController.x().j();
            z = false;
        }
        MediaController.x().U0 = this.e0;
        MediaController.x().V0.clear();
        MediaController.x().V0.addAll(this.e0.c);
        if (!z) {
            MediaController.x().Q((hh7) this.e0.c.get(0));
        }
        showDialog(new y40(getParentActivity(), this.D0));
    }

    public final void P3(TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible) {
        TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2;
        if (this.c0 == null || (tL_emojiStatusCollectible2 = this.Z6) == tL_emojiStatusCollectible) {
            return;
        }
        if (tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible == null || tL_emojiStatusCollectible2.collectible_id != tL_emojiStatusCollectible.collectible_id) {
            this.Z6 = tL_emojiStatusCollectible;
            ls5 ls5Var = this.W6;
            byte b = 1;
            if (ls5Var != null) {
                ls5Var.f(true);
            }
            if (tL_emojiStatusCollectible == null || TextUtils.isEmpty(tL_emojiStatusCollectible.slug)) {
                return;
            }
            this.Y6 = null;
            this.W6 = new ls5(getParentActivity(), 3);
            this.X6 = fqd.s(tL_emojiStatusCollectible.center_color | (-16777216), fqd.q1(0.5f, tL_emojiStatusCollectible.pattern_color | (-16777216)));
            this.W6.setPadding(an.M(4.0f), 0, an.M(4.0f), an.M(2.0f));
            this.W6.k(fqd.q1(0.5f, tL_emojiStatusCollectible.text_color | (-16777216)));
            this.c0.addView(this.W6, hyg.c(24.0f, -1));
            this.W6.x(9.33f);
            ls5 ls5Var2 = this.W6;
            Typeface o = an.o();
            ls5Var2.L.x(o);
            ls5Var2.N.setTypeface(o);
            this.W6.v(tL_emojiStatusCollectible.title);
            ls5 ls5Var3 = this.W6;
            ls5Var3.d = -1L;
            ls5Var3.o(5.66f, 2.66f, 5.66f, 2.66f);
            ls5 ls5Var4 = this.W6;
            ls5Var4.getClass();
            ls5Var4.H = an.O(4.0f);
            ls5Var4.I = an.O(2.66f);
            this.W6.t();
            this.W6.s(16.0f);
            this.W6.y();
            this.W6.setOnClickListener(new q59(this, tL_emojiStatusCollectible.slug, b));
            if (this.T1 < an.M(82.0f)) {
                this.Y6 = Boolean.FALSE;
                this.W6.setAlpha(0.0f);
            }
            h4();
            ls5 ls5Var5 = this.W6;
            Objects.requireNonNull(ls5Var5);
            an.i3(new oi(ls5Var5, (byte) 7), 6000L);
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
                            if (!xg2.c0(getMessagesController().O0(Long.valueOf(this.i1)))) {
                                if (!i2()) {
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", this.i1);
                                    if (getMessagesController().C(bundle, this, null, null)) {
                                        presentFragment(new qx1(bundle), false);
                                        break;
                                    }
                                }
                            } else {
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", this.i1);
                                if (getMessagesController().C(bundle2, this, null, null)) {
                                    presentFragment(new qx1(bundle2), false);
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
                as9.B0(a(), this);
                break;
            case 9:
                h3(false);
                break;
            case 12:
                getMessagesController().d4.edit().putBoolean("story_keep", true).apply();
                df dfVar = new df(3, this.D0, getParentActivity());
                dfVar.r(200L);
                wp7.w1(this.currentAccount).S1().j(a(), new de5((Object) this, (Object) dfVar, (byte) 26), true, this.D0);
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
                    w66 K = w66.K(this, this.d0);
                    K.w = false;
                    K.i = (byte) 3;
                    K.b(R.drawable.msg_qrcode, oo6.M0(2131746064, null), new xi6(this, (byte) 28), false);
                    K.b(R.drawable.msg_copy, oo6.M0(2131746242, null), new y59(f3, b2), false);
                    K.b(R.drawable.msg_edit, oo6.M0(2131746184, null), new web(this, b), false);
                    K.o0 = true;
                    K.d0(f - an.M(8.0f), this.d0.getMeasuredHeight() - an.M(16.0f));
                    K.c0();
                    break;
                }
                break;
            case 16:
                presentFragment(new UserInfoActivity());
                break;
            case 17:
                presentFragment(new jta(null));
                break;
        }
    }

    public final void Q3(boolean z) {
        Drawable s = this.i0.getImageReceiver().s();
        String str = null;
        if (s instanceof xge) {
            this.i0.w(null, null, s);
            return;
        }
        if (s instanceof fo) {
            fo foVar = (fo) s;
            this.i0.w(null, null, foVar);
            if (z) {
                foVar.f(this.i0);
                return;
            }
            return;
        }
        mz5 D = this.r0.D(0);
        if (D != null && D.p == 2) {
            str = "avatar";
        }
        this.i0.w(D, str, s);
    }

    public final void R1() {
        this.e2 = this.actionBar.getTranslationY() + ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? an.m : 0)) - an.M(21.0f));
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

    public final /* synthetic */ void R2(Context context, long j, c1c c1cVar) {
        int i = this.currentAccount;
        if (c1cVar == null) {
            kj1.R0(context, i, this.z2.starref_program, getUserConfig().e(), this.D0, false);
        } else {
            kj1.S0(context, i, c1cVar, j, this.D0);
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
            wp7.w1(i).U(this.o5, j3);
        } else {
            wp7.w1(i).g0(this.o5, this.n5, j3);
        }
        this.n5 = 0;
        w4(false, false);
        w41 w41Var = new w41(getParentActivity(), this.D0);
        w41Var.h(R.raw.chats_infotip, new String[0]);
        w41Var.b.setText(oo6.M0(2131745968, null));
        w51.b0(this).b(w41Var, 1500).j();
    }

    public final void T1() {
        qo9 qo9Var;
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
                d69 d69Var = this.a;
                View I = d69Var.I(view);
                qo9Var = (zm9) (I != null ? d69Var.W(I) : null);
            }
            int top = view == null ? 0 : view.getTop();
            int i2 = (top < 0 || (qo9Var != null ? qo9Var.b() : -1) != 0) ? 0 : top;
            float a = view == null ? 1.0f : lzg.a((-top) / an.M(12.0f), 0.0f, 1.0f);
            if (this.d6 != a) {
                this.d6 = a;
                s4();
            }
            byte b = 1;
            boolean z = this.u0 == null && this.actionBar.r0;
            int i3 = this.V4;
            if (i3 != -1 && !z) {
                zm9 zm9Var = (zm9) this.a.N(i3);
                z = zm9Var != null && zm9Var.a.getTop() <= 0;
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
                    ofFloat.addUpdateListener(new h59(this, (byte) 2));
                    arrayList.add(ofFloat);
                }
                W1();
                AnimatorSet animatorSet3 = new AnimatorSet();
                this.g6 = animatorSet3;
                animatorSet3.playTogether(arrayList);
                this.g6.setInterpolator(c93.f);
                this.g6.addListener(new s69(this, b));
                this.g6.setDuration(150L);
                this.g6.start();
                q28.e().k(q28.A4, Boolean.TRUE);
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

    public final void T2(zk2[] zk2VarArr) {
        q8d q8dVar = new q8d();
        q8dVar.peer = getMessagesController().n1(this.o5);
        q8dVar.id = this.n5;
        q8dVar.reaction_peer = getMessagesController().n1(this.h1);
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(q8dVar, new bj2((byte) 4));
        zk2 zk2Var = zk2VarArr[0];
        if (zk2Var != null && zk2Var.b()) {
            getMessagesController().e0(-this.o5, getMessagesController().b2(Long.valueOf(this.h1)));
        }
        this.n5 = 0;
        w4(false, false);
        w51.b0(this).E(this.D0).j();
    }

    public final void T3(u79 u79Var) {
        if (this.x5 == u79Var) {
            return;
        }
        this.x5 = u79Var;
        an.e0(this.a, new e59(this, (byte) 1));
    }

    @Override // b06
    public final void U(boolean z, boolean z2) {
        xn5 xn5Var = this.k0;
        if (xn5Var == null) {
            return;
        }
        xn5Var.setProgress(0.0f);
    }

    public final void U1() {
        b69 b69Var = this.R;
        if (b69Var != null) {
            b69Var.setPagesVisibleOverscanTop((this.j6 || this.i6 > 0.0f) ? ConnectionsManager.DEFAULT_DATACENTER_ID : 0);
        }
    }

    public final void U2(Context context, long j, View view, int i, float f, float f2) {
        TLRPC.User b2;
        c89 c89Var;
        if (getParentActivity() != null) {
            this.a.I0();
            byte b = 3;
            byte b3 = 0;
            if (i >= this.q4 && i < this.r4) {
                qc E0 = getMessagesController().E0();
                int i2 = i - this.q4;
                TL_agent.settings settingsVar = E0.d;
                if (settingsVar == null || i2 >= settingsVar.keys.size()) {
                    return;
                }
                String str = E0.d.keys.get(i2).provider;
                if (TextUtils.equals(str, E0.d.active_provider)) {
                    return;
                }
                TL_agent.settings settingsVar2 = E0.d;
                if (settingsVar2 != null) {
                    settingsVar2.active_provider = str;
                    E0.i();
                }
                muc mucVar = new muc();
                mucVar.provider = str;
                ConnectionsManager.getInstance(E0.a).sendRequestTyped(mucVar, new oc(b3), new pc(E0, b));
                return;
            }
            if (i == this.s4) {
                w3();
                return;
            }
            if (i == this.W3) {
                TLRPC.User b22 = getMessagesController().b2(Long.valueOf(this.h1));
                TLRPC.UserFull userFull = this.z2;
                if (userFull != null && userFull.starref_program != null) {
                    long e = getUserConfig().e();
                    bw0.g(this.currentAccount).f(getParentActivity(), e, this.h1, new n7e((Object) this, (Object) context, e, (byte) 7));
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
                getNotificationsController().G(j, this.j1, z);
                w51.A(this, z, null).j();
                m4();
                int i3 = this.U3;
                if (i3 < 0 || (c89Var = this.d) == null) {
                    return;
                }
                c89Var.g(i3);
                return;
            }
            if (i == this.d4) {
                TLRPC.User b23 = getMessagesController().b2(Long.valueOf(this.h1));
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", b23.id);
                bundle.putBoolean("addContact", true);
                bundle.putString("phone", this.r5);
                bundle.putString("first_name_card", this.s5);
                bundle.putString("last_name_card", this.t5);
                sy2 sy2Var = new sy2(bundle, this.D0);
                sy2Var.S = new w59(this, b23);
                presentFragment(sy2Var);
                return;
            }
            byte b4 = 2;
            if (i == this.a4) {
                TextView textView = (TextView) dl.f0(getParentActivity(), oo6.M0(2131751431, null), oo6.M0(2131751515, null), oo6.M0(2131751514, null), oo6.M0(2131751521, null), new e59(this, b4), this.D0, false).d(-1);
                if (textView != null) {
                    hrd.X(textView, fqd.k7, null);
                    return;
                }
                return;
            }
            byte b5 = 15;
            if (i == this.b4) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.D0, getParentActivity());
                String M0 = oo6.M0(2131745773, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M0;
                dfVar.X = oo6.M0(2131745794, null);
                TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(-this.o5));
                zk2[] zk2VarArr = new zk2[1];
                if (O0 != null && xg2.w(2, O0)) {
                    LinearLayout linearLayout = new LinearLayout(getParentActivity());
                    linearLayout.setOrientation(1);
                    zk2 zk2Var = new zk2(1, this.D0, getParentActivity());
                    zk2VarArr[0] = zk2Var;
                    zk2Var.setBackgroundDrawable(fqd.L0(false));
                    zk2VarArr[0].e(oo6.M0(2131753681, null), "", true, false, false);
                    zk2VarArr[0].setPadding(oo6.a0 ? an.M(16.0f) : an.M(8.0f), 0, oo6.a0 ? an.M(8.0f) : an.M(16.0f), 0);
                    linearLayout.addView(zk2VarArr[0], hyg.o(-1, -2));
                    zk2VarArr[0].setOnClickListener(new eg(zk2VarArr, (byte) 4));
                    alertDialog$Builder.n(linearLayout);
                }
                alertDialog$Builder.j(oo6.M0(2131745792, null), new hk8((Object) this, (Object) zk2VarArr, (byte) 17));
                alertDialog$Builder.g(oo6.M0(2131752532, null), new le8(b5));
                TextView textView2 = (TextView) alertDialog$Builder.o().d(-1);
                if (textView2 != null) {
                    hrd.X(textView2, fqd.k7, null);
                    return;
                }
                return;
            }
            if (i == this.C4) {
                Bundle bundle2 = new Bundle();
                bundle2.putInt("chat_id", (int) (this.l1 & 4294967295L));
                presentFragment(new ay5(bundle2));
                return;
            }
            if (i == this.B4) {
                showDialog(dl.S(getParentActivity(), this.H2, this.D0).a);
                return;
            }
            if (i == this.R3) {
                r3(view, f, f2, false);
                return;
            }
            if (i == this.W4) {
                getMessagesController().A5(null, this.h1);
                if (w51.a(this)) {
                    w51.d(this, false).j();
                    return;
                }
                return;
            }
            if (i == this.e4) {
                et0.a(this, this.currentAccount, getMessagesController().b2(Long.valueOf(this.h1)));
                return;
            }
            if (i == this.g4) {
                try {
                    this.actionBar.getActionBarMenuOnItemClick().b(9);
                    return;
                } catch (Exception e2) {
                    lk4.g(e2, true);
                    return;
                }
            }
            if (i == this.Y3) {
                u3();
                return;
            }
            if (i == this.Z3) {
                as9.B0(a(), this);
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
                    showDialog(new ht2(this, this.I2.linked_community_id, null, null));
                    return;
                } else {
                    if (this.h1 == 0 || (b2 = getMessagesController().b2(Long.valueOf(this.h1))) == null) {
                        return;
                    }
                    showDialog(new ht2(this, b2.linked_community_id, null, null));
                    return;
                }
            }
            byte b6 = 5;
            if (i == this.M3) {
                if (this.y2.location instanceof u0c) {
                    vp6 vp6Var = new vp6(5);
                    long j2 = this.i1;
                    u0c u0cVar = (u0c) this.y2.location;
                    vp6Var.p0 = -j2;
                    vp6Var.K0 = u0cVar;
                    presentFragment(vp6Var);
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
                gk2 gk2Var = new gk2(bundle3);
                gk2Var.J0(this.y2);
                presentFragment(gk2Var);
                return;
            }
            if (i == this.J4) {
                presentFragment(new hx0(this.i1));
                return;
            }
            if (i == this.K4) {
                Bundle bundle4 = new Bundle();
                bundle4.putLong("chat_id", this.i1);
                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                gk2 gk2Var2 = new gk2(bundle4);
                gk2Var2.J0(this.y2);
                presentFragment(gk2Var2);
                return;
            }
            if (i == this.L4) {
                this.V0.performClick();
                return;
            }
            if (i == this.M4) {
                presentFragment(new rv0(0, this.h1));
                return;
            }
            if (i == this.N4) {
                presentFragment(new rv0(1, this.h1));
                return;
            }
            if (i == this.O4) {
                Bundle bundle5 = new Bundle();
                bundle5.putLong("chat_id", this.i1);
                bundle5.putBoolean("start_from_monetization", true);
                presentFragment(new fkb(bundle5));
                return;
            }
            if (i == this.R4) {
                Bundle bundle6 = new Bundle();
                bundle6.putLong("chat_id", this.i1);
                bundle6.putInt(TeXSymbolParser.TYPE_ATTR, 0);
                gk2 gk2Var3 = new gk2(bundle6);
                gk2Var3.J0(this.y2);
                presentFragment(gk2Var3);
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
                presentFragment(new ol6());
                return;
            }
            if (i == this.r3) {
                presentFragment(new SessionsActivity(0));
                return;
            }
            if (i == this.u3) {
                showDialog(dl.R(this, this.D0));
                return;
            }
            if (i == this.v3) {
                f31.u(getParentActivity(), oo6.M0(2131743689, null));
                return;
            }
            if (i == this.w3) {
                f31.u(getParentActivity(), oo6.M0(2131746347, null));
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
                lk4.a();
                return;
            }
            if (i == this.C3) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, this.D0, getParentActivity());
                    String M02 = oo6.M0(2131754073, null);
                    df dfVar2 = alertDialog$Builder2.a;
                    dfVar2.X = M02;
                    dfVar2.V = oo6.M0(R.string.AppName, null);
                    alertDialog$Builder2.j(oo6.M0(2131747396, null), new c59(this, b4));
                    alertDialog$Builder2.g(oo6.M0(2131752532, null), null);
                    showDialog(dfVar2);
                    return;
                }
                return;
            }
            if (i == this.k3) {
                presentFragment(new LanguageSelectActivity());
                return;
            }
            if (i == this.Z2) {
                presentFragment(new th1(null));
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
                presentFragment(new xhb());
                return;
            }
            if (i == this.k4) {
                presentFragment(new zjd());
                return;
            }
            if (i == this.l4) {
                presentFragment(new PremiumPreviewFragment(1, "settings"));
                return;
            }
            if (i == this.m4) {
                a85.c1(false, hm0.a(this.currentAccount).b());
                return;
            }
            if (i == this.botPermissionLocation) {
                nt0 nt0Var = this.w2;
                if (nt0Var != null) {
                    nt0Var.k(!nt0Var.f(), new s39(this, view, b6));
                    return;
                }
                return;
            }
            if (i == this.botPermissionBiometry) {
                or0 or0Var = this.x2;
                if (or0Var != null) {
                    boolean z2 = !or0Var.e;
                    or0Var.f = true;
                    or0Var.e = z2;
                    or0Var.i();
                    ((ymd) view).setChecked(this.x2.e);
                    return;
                }
                return;
            }
            if (i == this.botPermissionEmojiStatus) {
                ymd ymdVar = (ymd) view;
                ymdVar.setChecked(!ymdVar.d());
                if (this.z4 > 0) {
                    getConnectionsManager().cancelRequest(this.z4, true);
                }
                mwc mwcVar = new mwc();
                mwcVar.bot = getMessagesController().s1(this.h1);
                boolean d = ymdVar.d();
                mwcVar.enabled = d;
                TLRPC.UserFull userFull2 = this.z2;
                if (userFull2 != null) {
                    userFull2.bot_can_manage_emoji_status = d;
                }
                int sendRequest = getConnectionsManager().sendRequest(mwcVar, new tn7(this, r1, b5));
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
                    presentFragment(new qx1(bundle7));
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
            v89 v89Var = this.V6;
            if ((v89Var == null || !v89Var.a()) && !f2(i, view)) {
                ind indVar = (ind) view;
                if (indVar.d.getDrawable() != null) {
                    t3(indVar.getImageView());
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
            long j2 = aee.h(this.currentAccount).n;
            float f2 = this.o2;
            float f3 = this.C5;
            if (j == j2) {
                this.M6 = (1.0f - f3) * f2;
            } else {
                this.M6 = f2 * f3;
            }
        } else {
            q69 q69Var = this.r;
            this.M6 = q69Var == null ? 0.0f : q69Var.getAlpha();
        }
        boolean z = this.h1 == aee.h(this.currentAccount).n;
        if (z && this.E5) {
            this.D5 = an.M(28.0f) * this.M6;
            q69 q69Var2 = this.r;
            if (q69Var2 != null) {
                q69Var2.setTranslationX(u2(this.Q6, this.S6));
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
        o89 o89Var = this.U6;
        if (o89Var != null) {
            o89Var.e = 1.0f - f;
            o89Var.invalidateSelf();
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
            n89 n89Var = this.e;
            if (n89Var.x) {
                int size = n89Var.r.size();
                n89 n89Var2 = this.e;
                if (i < size) {
                    valueOf = n89Var2.r.get(i);
                } else {
                    int l = rw2.l(1, i, n89Var2.r);
                    if (l >= 0 && l < this.e.s.size()) {
                        valueOf = this.e.s.get(l);
                    }
                }
            } else {
                if (!n89Var.w.isEmpty()) {
                    i--;
                }
                if (i < 0 || i >= this.e.w.size()) {
                    int l2 = rw2.l(1, i, this.e.w);
                    if (l2 >= 0 && l2 < this.e.d.size()) {
                        valueOf = this.e.d.get(l2);
                        z = false;
                        if (!(valueOf instanceof m89)) {
                            m89 m89Var = (m89) valueOf;
                            ww5 parentLayout = getParentLayout();
                            m89Var.b.run();
                            an.k3(parentLayout, m89Var.c);
                        } else if (valueOf instanceof jp7) {
                            q28.f(this.currentAccount).k(q28.e1, this.e.I, ((jp7) valueOf).c);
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
            if (!(valueOf instanceof m89)) {
            }
            if (z) {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void V3(int i) {
        SharedPreferences g1 = wp7.g1();
        if (an.S1()) {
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

    @Override // m0b
    public final void W() {
        l0b l0bVar;
        b69 b69Var = this.R;
        if (b69Var != null && (l0bVar = this.U) != null) {
            b69Var.setNewMediaCounts(l0bVar.c);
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
        tdb tdbVar = this.W;
        if (tdbVar != null) {
            tdbVar.setVisibility(!this.j6 && this.p6);
        }
    }

    public final void W2() {
        TLRPC.Document e;
        p51 h;
        if (this.N2 == null) {
            int i = 0;
            if (!this.t1 || getMessagesController().T3()) {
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
                if (j == 0 || (e = pn.e(this.currentAccount, j)) == null || (h = w51.b0(this).h(e, 1, new e59(this, (byte) 4))) == null) {
                    return;
                }
                h.j();
            }
        }
    }

    public final void W3(TLRPC.UserFull userFull, b99 b99Var, s89 s89Var) {
        this.z2 = userFull;
        tdb tdbVar = this.W;
        if (tdbVar != null) {
            tdbVar.set(userFull.stars_rating);
        }
        r69 r69Var = this.y0;
        if (r69Var != null) {
            r69Var.setStories(this.z2.stories);
        }
        sa9 sa9Var = this.z0;
        if (sa9Var != null) {
            sa9Var.c();
        }
        o69 o69Var = this.i0;
        if (o69Var != null) {
            o69Var.setHasStories(j3());
        }
        b69 b69Var = this.R;
        if (b69Var != null) {
            b69Var.setUserInfo(this.z2);
        }
        b99 b99Var2 = this.A2;
        if (b99Var2 == null) {
            this.A2 = b99Var;
        } else {
            b99Var = b99Var2;
        }
        if (b99Var == null) {
            b99Var = new b99(this.currentAccount);
            this.A2 = b99Var;
        }
        xi6 xi6Var = new xi6(this, (byte) 25);
        if (b99Var.c) {
            xi6Var.run();
        } else {
            b99Var.h.add(xi6Var);
        }
        this.A2.b(this.z2);
        s89 s89Var2 = this.C2;
        if (s89Var2 == null) {
            this.C2 = s89Var;
        } else {
            s89Var = s89Var2;
        }
        boolean z = true;
        if (s89Var == null) {
            s89Var = s89.c(this.currentAccount, this.z2, s89Var);
            this.C2 = s89Var;
            this.B2 = s89Var != null;
        }
        byte b = 20;
        if (s89Var != null) {
            xi6 xi6Var2 = new xi6(this, b);
            if (s89Var.b) {
                xi6Var2.run();
            } else {
                s89Var.h.add(xi6Var2);
            }
        }
        v3b v3bVar = this.W0;
        if (v3bVar != null) {
            TL_account.RequirementToContact T2 = getMessagesController().T2(this.h1);
            if (T2 != null && !(T2 instanceof TL_account.requirementToContactEmpty)) {
                z = false;
            }
            v3bVar.Q(20, z);
            boolean H2 = H2();
            v3b v3bVar2 = this.W0;
            if (H2) {
                v3bVar2.S(44);
            } else {
                v3bVar2.u(44);
            }
        }
    }

    public final void X1(int i) {
        boolean z0 = t0b.z0(this.R.getClosestTab());
        if (i == this.a7 && z0 == this.b7) {
            return;
        }
        this.a7 = i;
        this.b7 = z0;
        if (z0) {
            y71[] y71VarArr = this.L5;
            if (i > 0) {
                y71VarArr[0].i(oo6.G(i, "HideStoriesFromAlbum", new Object[0]), true, true);
                return;
            } else {
                y71VarArr[0].i(this.K5, true, true);
                return;
            }
        }
        if (i > 0 || !wp7.w1(this.currentAccount).r5()) {
            this.L5[0].i(oo6.G(i, "ArchiveStories", new Object[0]), true, true);
        } else {
            this.L5[0].i(this.J5, true, true);
        }
    }

    public final void X2(TLRPC.TL_error tL_error, TLObject tLObject, String str) {
        if (tL_error == null) {
            TLRPC.User b2 = getMessagesController().b2(Long.valueOf(getUserConfig().e()));
            if (b2 == null) {
                b2 = getUserConfig().f();
                if (b2 == null) {
                    return;
                } else {
                    getMessagesController().p4(b2, false, false);
                }
            } else {
                getUserConfig().v(b2);
            }
            doc docVar = (doc) tLObject;
            ArrayList<TLRPC.PhotoSize> arrayList = docVar.photo.sizes;
            TLRPC.PhotoSize y = gk4.y(arrayList, q28.f2, false, null, false);
            TLRPC.PhotoSize y2 = gk4.y(arrayList, 800, false, null, false);
            TLRPC.VideoSize z = docVar.photo.video_sizes.isEmpty() ? null : gk4.z(1000, docVar.photo.video_sizes);
            TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
            b2.photo = tL_userProfilePhoto;
            tL_userProfilePhoto.photo_id = docVar.photo.id;
            if (y != null) {
                tL_userProfilePhoto.photo_small = y.location;
            }
            if (y2 != null) {
                tL_userProfilePhoto.photo_big = y2.location;
            }
            if (y != null && this.M2 != null) {
                gk4.I(this.currentAccount);
                File M = gk4.M(y, null, true, true);
                gk4.I(this.currentAccount);
                gk4.M(this.M2, null, true, true).renameTo(M);
                StringBuilder sb = new StringBuilder();
                sb.append(this.M2.volume_id);
                sb.append("_");
                String j = uwb.j(sb, this.M2.local_id, "@50_50");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(y.location.volume_id);
                sb2.append("_");
                lz5.z().P(j, uwb.j(sb2, y.location.local_id, "@50_50"), mz5.m(this.currentAccount, 1, b2));
            }
            if (z != null && str != null) {
                gk4.I(this.currentAccount);
                new File(str).renameTo(gk4.M(z, "mp4", true, true));
            } else if (y2 != null && this.N2 != null) {
                gk4.I(this.currentAccount);
                File M2 = gk4.M(y2, null, true, true);
                gk4.I(this.currentAccount);
                gk4.M(this.N2, null, true, true).renameTo(M2);
            }
            getMessagesController().W0(b2.id);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(b2);
            getMessagesStorage().r1(arrayList2, null, false, true);
            TLRPC.UserFull c2 = getMessagesController().c2(this.h1);
            if (c2 != null) {
                c2.profile_photo = docVar.photo;
                getMessagesStorage().q2(c2, false);
            }
        }
        this.s2 = (an.S1() || this.r2 || !this.i0.getImageReceiver().D() || an.E1()) ? false : true;
        this.M2 = null;
        this.N2 = null;
        p69 p69Var = this.r0;
        p69Var.L0 = true;
        p69Var.O0 = this.O2;
        p69Var.u1 = null;
        p69Var.v1 = null;
        p69Var.setCreateThumbFromParent(false);
        B4(true);
        Z3(false, true);
        getNotificationCenter().k(2, Integer.valueOf(wp7.A5));
        getNotificationCenter().k(q28.l0, new Object[0]);
        getUserConfig().u(true);
    }

    public final void X3(View view, float f) {
        if (this.s2) {
            if (this.t2) {
                this.a.C0(0, ((view.getTop() - this.a.getMeasuredWidth()) - k2()) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? an.m : 0), c93.h);
                return;
            } else {
                this.a.C0(0, view.getTop() - r2(), c93.h);
                return;
            }
        }
        boolean z = k2() > 0;
        if (z) {
            float f2 = this.T1;
            if (f2 > 0.0f && ((f2 < r2() * 0.6f || f < -1000.0f) && this.T1 > k2() * 0.6f)) {
                this.a.C0(0, (int) (this.T1 - k2()), c93.h);
                return;
            }
        }
        if (z) {
            float f3 = this.T1;
            if (f3 > 0.0f && f3 < k2() * 0.6f) {
                this.a.C0(0, (int) this.T1, c93.h);
                return;
            }
        }
        if (!z) {
            float f4 = this.T1;
            if (f4 > 0.0f && f < -1000.0f) {
                this.a.C0(0, (int) f4, c93.h);
                return;
            }
        }
        if (this.T1 > 0.0f) {
            this.a.C0(0, view.getTop() - r2(), c93.h);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:211:0x03cd, code lost:
    
        if (xg2.q0(r1, wp7.w1(r1).m4.g(r2.id, r13)) != false) goto L166;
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
        c06 c06Var;
        b59 b59Var;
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
                TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(this.i1));
                this.s1 = false;
                if (this.j1 == 0 && xg2.w(1, O0)) {
                    Z1(context);
                }
                if (xg2.T(O0)) {
                    if (this.t1) {
                        int i = this.currentAccount;
                        long j2 = this.j1;
                        if (!xg2.y(15, O0)) {
                            if (O0 != null && O0.forum) {
                            }
                        }
                        this.R0 = true;
                    } else if (xg2.N(O0) || (O0.megagroup && xg2.w(1, O0))) {
                        this.R0 = true;
                    }
                    if (this.y2 != null) {
                        if (xg2.w(14, O0) && this.y2.call == null) {
                            this.W0.e(15, R.drawable.msg_voicechat, (!O0.megagroup || O0.gigagroup) ? oo6.M0(2131744357, null) : oo6.M0(2131744355, null));
                            this.s1 = true;
                            if (!O0.megagroup || O0.gigagroup) {
                                z15 = false;
                                z12 = true;
                                chatFull2 = this.y2;
                                if ((!chatFull2.can_view_stats || chatFull2.can_view_revenue || chatFull2.can_view_stars_revenue || getMessagesController().S1().i(a())) && this.j1 == 0) {
                                    this.W0.e(19, R.drawable.msg_stats, oo6.M0(2131744345, null));
                                }
                                vg2 i1 = getMessagesController().i1(this.i1, false, null);
                                this.P0 = i1 == null;
                                z11 = i1 == null || z15;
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
                        this.W0.e(19, R.drawable.msg_stats, oo6.M0(2131744345, null));
                        vg2 i12 = getMessagesController().i1(this.i1, false, null);
                        this.P0 = i12 == null;
                        if (i12 == null) {
                        }
                    } else {
                        z11 = false;
                        z12 = false;
                    }
                    getMessagesController().S1();
                    if (O0 == null || !xg2.R(O0) || (!O0.creator && ((tL_chatAdminRights2 = O0.admin_rights) == null || !tL_chatAdminRights2.post_stories))) {
                        getMessagesController().S1();
                        if (O0 != null && xg2.R(O0) && (O0.creator || ((tL_chatAdminRights = O0.admin_rights) != null && tL_chatAdminRights.edit_stories))) {
                            this.W0.e(39, R.drawable.msg_archive, oo6.M0(2131747375, null));
                        }
                        z13 = false;
                    } else {
                        this.W0.e(39, R.drawable.msg_archive, oo6.M0(2131747375, null));
                        z13 = true;
                    }
                    if (!O0.megagroup) {
                        if (xg2.t0(O0)) {
                            this.W0.e(10, R.drawable.msg_share, oo6.M0(2131752925, null));
                            z3 = !O0.creator;
                        } else {
                            z3 = false;
                        }
                        boolean z20 = z31.a;
                        if (getMessagesController().U3()) {
                            z14 = false;
                        } else {
                            tfb.v(this.currentAccount, false).U();
                            this.W0.e(38, R.drawable.msg_gift_premium, oo6.M0(2131746200, null));
                            v3b v3bVar = this.W0;
                            TLRPC.ChatFull chatFull3 = this.y2;
                            v3bVar.Q(38, chatFull3 != null && chatFull3.stargifts_available);
                            z14 = true;
                        }
                        TLRPC.ChatFull chatFull4 = this.y2;
                        if (chatFull4 == null || chatFull4.linked_chat_id == 0) {
                            z6 = false;
                        } else {
                            this.W0.e(22, R.drawable.msg_discussion, oo6.M0(2131743001, null));
                            z6 = true;
                        }
                        if (this.j1 == 0) {
                            this.W0.e(14, R.drawable.msg_home, oo6.M0(2131754383, null));
                        }
                        TLRPC.Chat chat = this.I2;
                        if (chat.creator) {
                            this.W0.a(-1);
                            this.W0.e(7, R.drawable.msg_leave, oo6.M0(2131748643, null));
                            this.W0.e(45, R.drawable.msg_delete, oo6.M0(2131752355, null)).c(fqd.k7, fqd.j7);
                        } else if (chat.left || chat.kicked) {
                            z8 = z14;
                            z7 = z12;
                            z4 = z13;
                            z19 = false;
                            z5 = z11;
                        } else {
                            this.W0.e(7, R.drawable.msg_leave, oo6.M0(2131748643, null));
                        }
                        z8 = z14;
                        z7 = z12;
                        z4 = z13;
                        z19 = false;
                        z5 = z11;
                        z2 = true;
                        c06Var = this.u0;
                        v3b v3bVar2 = this.W0;
                        if (c06Var == null) {
                        }
                        if (K2()) {
                        }
                        if (this.h1 != 0) {
                            c8 e = this.W0.e(24, R.drawable.msg_report, oo6.M0(2131745793, null));
                            int i2 = fqd.j7;
                            e.c(i2, i2);
                        }
                        if (z19) {
                            this.W0.e(31, R.drawable.msg_leave, oo6.M0(2131748382, null));
                        }
                        if (!this.t2) {
                        }
                        this.O0 = this.P0;
                        b59Var = this.d0;
                        if (b59Var == null) {
                        }
                        u4(z);
                        F4(z16);
                    }
                    TLRPC.ChatFull chatFull5 = this.y2;
                    if (chatFull5 == null || !chatFull5.participants_hidden || xg2.N(O0)) {
                        this.D1 = true;
                        this.W0.e(17, R.drawable.msg_search, oo6.M0(2131745319, null));
                    }
                    if (this.t1) {
                        int i3 = this.currentAccount;
                        long j3 = this.j1;
                        if (j3 != 1 && xg2.e(i3, O0, wp7.w1(i3).m4.g(O0.id, j3))) {
                            this.W0.e(23, R.drawable.msg_delete, oo6.J0(1, "DeleteTopics"));
                        }
                    }
                    if (this.j1 == 0) {
                        this.W0.e(14, R.drawable.msg_home, oo6.M0(2131754383, null));
                    }
                    if (O0.creator) {
                        this.W0.a(-1);
                        this.W0.e(7, R.drawable.msg_leave, oo6.M0(2131748630, null));
                        this.W0.e(45, R.drawable.msg_delete, oo6.M0(2131751453, null)).c(fqd.k7, fqd.j7);
                    } else if (O0.left || O0.kicked || this.t1) {
                        z7 = z12;
                        z4 = z13;
                        z3 = false;
                        z19 = false;
                        z6 = false;
                        z8 = false;
                        z5 = z11;
                    } else {
                        this.W0.e(7, R.drawable.msg_leave, oo6.M0(2131748630, null));
                    }
                    z7 = z12;
                    z4 = z13;
                    z3 = false;
                    z19 = false;
                    z6 = false;
                    z8 = false;
                    z5 = z11;
                    z2 = true;
                    c06Var = this.u0;
                    v3b v3bVar22 = this.W0;
                    if (c06Var == null) {
                        v3bVar22.e(33, R.drawable.msg_openprofile, oo6.M0(2131745098, null));
                        this.W0.e(21, R.drawable.msg_gallery, oo6.M0(2131745491, null));
                        this.W0.e(35, R.drawable.msg_delete, oo6.M0(2131751521, null));
                    } else {
                        v3bVar22.e(21, R.drawable.msg_gallery, oo6.M0(2131745491, null));
                    }
                    if (K2()) {
                        this.W0.u(21);
                    }
                    if (this.h1 != 0 && !this.v2 && !this.v1) {
                        c8 e2 = this.W0.e(24, R.drawable.msg_report, oo6.M0(2131745793, null));
                        int i22 = fqd.j7;
                        e2.c(i22, i22);
                    }
                    if (z19 && !this.v1) {
                        this.W0.e(31, R.drawable.msg_leave, oo6.M0(2131748382, null));
                    }
                    if (!this.t2) {
                        this.W0.u(21);
                        this.W0.u(33);
                        this.W0.S(36);
                        this.W0.u(34);
                        this.W0.u(35);
                    }
                    this.O0 = this.P0;
                    b59Var = this.d0;
                    if (b59Var == null) {
                        b59Var.J = true;
                        b59Var.o(4, z3);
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
                                    TLRPC.Chat O02 = getMessagesController().O0(Long.valueOf(this.i1));
                                    if (xg2.c0(O02) || xg2.n0(O02)) {
                                        z16 = false;
                                        this.d0.o(0, true);
                                    } else if (!xg2.T(O02)) {
                                        z16 = false;
                                        this.d0.o(0, true);
                                    }
                                }
                                z16 = false;
                            }
                        }
                        b59 b59Var2 = this.d0;
                        if (b59Var2.J) {
                            b59Var2.J = z16;
                            b59Var2.d();
                        }
                    } else {
                        z16 = false;
                    }
                    u4(z);
                    F4(z16);
                }
                if (this.y2 != null) {
                    if (xg2.w(14, O0) && this.y2.call == null) {
                        this.W0.e(15, R.drawable.msg_voicechat, oo6.M0(2131744355, null));
                        this.s1 = true;
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    vg2 i13 = getMessagesController().i1(this.i1, false, null);
                    this.P0 = i13 != null;
                    if (i13 != null || z10) {
                        z9 = true;
                        if (xg2.w(1, O0)) {
                            this.R0 = true;
                        }
                        if (!xg2.k0(O0) && !xg2.l0(O0) && ((chatFull = this.y2) == null || !chatFull.participants_hidden || xg2.N(O0))) {
                            this.D1 = true;
                            this.W0.e(17, R.drawable.msg_search, oo6.M0(2131745319, null));
                        }
                        if (this.j1 == 0) {
                            this.W0.e(14, R.drawable.msg_home, oo6.M0(2131754383, null));
                        }
                        this.W0.e(7, R.drawable.msg_leave, oo6.M0(2131751496, null));
                        z5 = z9;
                        z2 = true;
                        z3 = false;
                        z4 = false;
                    }
                }
                z9 = false;
                if (xg2.w(1, O0)) {
                }
                if (!xg2.k0(O0)) {
                    this.D1 = true;
                    this.W0.e(17, R.drawable.msg_search, oo6.M0(2131745319, null));
                }
                if (this.j1 == 0) {
                }
                this.W0.e(7, R.drawable.msg_leave, oo6.M0(2131751496, null));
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
            c06Var = this.u0;
            v3b v3bVar222 = this.W0;
            if (c06Var == null) {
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
            b59Var = this.d0;
            if (b59Var == null) {
            }
            u4(z);
            F4(z16);
        }
        TLRPC.User b2 = getMessagesController().b2(Long.valueOf(this.h1));
        if (b2 == null) {
            return;
        }
        if (nee.D(b2)) {
            if (this.v1) {
                b59 b59Var3 = this.d0;
                if (b59Var3 != null) {
                    this.R0 = !(b59Var3.I == 6);
                } else {
                    this.R0 = true;
                }
            }
            if (!this.M0) {
                this.W0.e(30, R.drawable.msg_edit, oo6.M0(2131751201, null));
                if (this.u0 != null) {
                    this.W0.e(36, R.drawable.msg_addphoto, oo6.M0(2131754385, null));
                }
            }
            this.Y0 = this.W0.e(40, R.drawable.menu_profile_colors, oo6.M0(2131746244, null));
            i4();
            if (this.v1) {
                this.a1 = this.W0.e(43, R.drawable.menu_username_change, oo6.M0(2131746184, null));
                this.Z0 = this.W0.e(42, R.drawable.msg_link2, oo6.M0(2131746243, null));
                v4();
            }
            z17 = false;
            z18 = false;
        } else {
            if (b2.bot && b2.bot_can_edit) {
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
                if (!TextUtils.isEmpty(b2.phone)) {
                    this.W0.e(3, R.drawable.msg_share, oo6.M0(2131745017, null));
                }
                this.W0.e(2, R.drawable.msg_block, !this.n1 ? oo6.M0(2131753647, null) : oo6.M0(2131743360, null));
                this.W0.e(4, R.drawable.msg_edit, oo6.M0(2131751205, null));
                this.W0.e(5, R.drawable.msg_delete, oo6.M0(2131751475, null));
            } else if (wp7.O2(b2)) {
                if (this.n1) {
                    this.W0.e(2, R.drawable.msg_block, oo6.M0(2131743360, null));
                }
                this.W0.e(14, R.drawable.msg_home, oo6.M0(2131754383, null));
            } else if (a() != 489000) {
                if (this.H2 == null) {
                    Z1(context);
                }
                this.W0.e(14, R.drawable.msg_home, oo6.M0(2131754383, null));
                boolean z21 = this.v2;
                v3b v3bVar3 = this.W0;
                if (z21) {
                    v3bVar3.e(10, R.drawable.msg_share, oo6.M0(2131752925, null));
                    z17 = true;
                } else {
                    v3bVar3.e(1, R.drawable.msg_addcontact, oo6.M0(2131754446, null));
                    z17 = false;
                }
                if (!TextUtils.isEmpty(b2.phone)) {
                    this.W0.e(3, R.drawable.msg_share, oo6.M0(2131745017, null));
                }
                boolean z22 = this.v2;
                v3b v3bVar4 = this.W0;
                if (z22) {
                    v3bVar4.e(44, R.drawable.menu_privacy_policy, oo6.M0(2131752956, null));
                    boolean H2 = H2();
                    v3b v3bVar5 = this.W0;
                    if (H2) {
                        v3bVar5.S(44);
                    } else {
                        v3bVar5.u(44);
                    }
                    c8 e3 = this.W0.e(24, R.drawable.msg_report, oo6.M0(2131745793, null));
                    int i4 = fqd.j7;
                    e3.c(i4, i4);
                    boolean z23 = this.n1;
                    v3b v3bVar6 = this.W0;
                    if (z23) {
                        v3bVar6.e(2, R.drawable.msg_retry, oo6.M0(2131752938, null));
                    } else {
                        v3bVar6.e(2, R.drawable.msg_block2, oo6.M0(2131751497, null)).c(i4, i4);
                    }
                } else {
                    v3bVar4.e(2, R.drawable.msg_block, !this.n1 ? oo6.M0(2131753647, null) : oo6.M0(2131743360, null));
                }
                if (!nee.z(b2) && !this.v2 && this.H2 == null && !this.n1) {
                    j = this.h1;
                    if (j != 333000 && j != 777000 && j != 42777) {
                        boolean z24 = z31.a;
                        if (!b2.self || b2.bot || wp7.O2(b2) || getMessagesController().U3()) {
                            z18 = false;
                        } else {
                            tfb.v(this.currentAccount, false).U();
                            this.W0.e(38, R.drawable.msg_gift_premium, oo6.M0(2131746201, null));
                            z18 = true;
                        }
                        if (getMessagesController().r4.C0.f && !wp7.O2(b2) && !nee.C(b2.id)) {
                            this.W0.e(48, R.drawable.ic_gram, oo6.M0(2131742439, null));
                        }
                        this.W0.e(20, R.drawable.msg_secret, oo6.M0(2131744365, null));
                        v3b v3bVar7 = this.W0;
                        TL_account.RequirementToContact T2 = getMessagesController().T2(this.h1);
                        v3bVar7.Q(20, T2 != null || (T2 instanceof TL_account.requirementToContactEmpty));
                        if (this.z2 != null) {
                            this.W0.e(46, R.drawable.menu_share_off_24, oo6.M0(2131751351, null));
                            this.W0.e(47, R.drawable.menu_share_on_24, oo6.M0(2131751073, null));
                            TLRPC.UserFull userFull2 = this.z2;
                            boolean z25 = (userFull2.noforwards_my_enabled || userFull2.noforwards_peer_enabled) ? false : true;
                            this.W0.Q(46, z25);
                            this.W0.Q(47, !z25);
                        }
                        if (!this.v2 && getContactsController().j0.get(Long.valueOf(this.h1)) != null) {
                            this.W0.e(14, R.drawable.msg_home, oo6.M0(2131754383, null));
                        }
                        z19 = false;
                    }
                }
                z18 = false;
                if (!this.v2) {
                    this.W0.e(14, R.drawable.msg_home, oo6.M0(2131754383, null));
                }
                z19 = false;
            }
            z17 = false;
            if (!nee.z(b2)) {
                j = this.h1;
                if (j != 333000) {
                    boolean z242 = z31.a;
                    if (b2.self) {
                    }
                    z18 = false;
                    if (getMessagesController().r4.C0.f) {
                        this.W0.e(48, R.drawable.ic_gram, oo6.M0(2131742439, null));
                    }
                    this.W0.e(20, R.drawable.msg_secret, oo6.M0(2131744365, null));
                    v3b v3bVar72 = this.W0;
                    TL_account.RequirementToContact T22 = getMessagesController().T2(this.h1);
                    v3bVar72.Q(20, T22 != null || (T22 instanceof TL_account.requirementToContactEmpty));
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
        c06Var = this.u0;
        v3b v3bVar2222 = this.W0;
        if (c06Var == null) {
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
        b59Var = this.d0;
        if (b59Var == null) {
        }
        u4(z);
        F4(z16);
    }

    public final void Y2(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, double d, String str) {
        if (inputFile == null && inputFile2 == null && videoSize == null) {
            TLRPC.FileLocation fileLocation = photoSize.location;
            this.M2 = fileLocation;
            this.N2 = photoSize2.location;
            this.i0.m(mz5.e(fileLocation), "50_50", this.t0, null);
            if (this.S2 != -1) {
                C4();
                c89 c89Var = this.d;
                if (c89Var != null) {
                    c89Var.f();
                }
                k3(true);
            }
            p69 p69Var = this.r0;
            mz5 e = mz5.e(this.N2);
            this.O2 = e;
            p69Var.A(e, mz5.e(this.M2));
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
            wfd wfdVar = new wfd();
            if (inputFile != null) {
                wfdVar.file = inputFile;
                wfdVar.flags |= 1;
            }
            if (inputFile2 != null) {
                wfdVar.video = inputFile2;
                int i = wfdVar.flags;
                wfdVar.video_start_ts = d;
                wfdVar.flags = i | 6;
            }
            byte b = 16;
            if (videoSize != null) {
                wfdVar.video_emoji_markup = videoSize;
                wfdVar.flags |= 16;
            }
            this.D6 = getConnectionsManager().sendRequest(wfdVar, new tn7(this, str, b));
        }
        this.actionBar.y().requestLayout();
    }

    public final void Y3() {
        View[] viewArr;
        wi0 baseSimpleGlass = getBaseSimpleGlass();
        this.a6 = new y89(this.glassEngine, baseSimpleGlass);
        jo0 m = d0g.m(this.D0);
        boolean z = this.P5;
        if (z) {
            b69 b69Var = this.R;
            go0 go0Var = this.a6.g;
            bq3 bq3Var = b69Var.G0;
            qya qyaVar = b69Var.z0;
            if (qyaVar != null) {
                eo0 c = go0Var.c(qyaVar, m, false);
                c.s(an.M(18.0f));
                c.r(an.M(6.666f));
                qyaVar.setBlurredBackground(c);
                qyaVar.invalidate();
                if (bq3Var != null) {
                    eo0 c2 = go0Var.c(bq3Var, m, false);
                    c2.s(an.M(24.0f));
                    c2.r(an.M(7.0f));
                    bq3Var.setBlurredBackground(c2);
                    bq3Var.invalidate();
                }
                b69Var.P1 = go0Var;
                b69Var.Q1 = m;
                vxa vxaVar = b69Var.O;
                if (vxaVar != null) {
                    vxaVar.k(go0Var, m);
                }
            }
        }
        if (z && (viewArr = this.Z5) != null) {
            for (View view : viewArr) {
                eo0 c3 = this.a6.g.c(view, m, false);
                c3.r(an.M(8.0f));
                c3.s(an.M(22.0f));
                view.setBackground(c3);
            }
        }
        q89 q89Var = this.g1;
        if (q89Var != null) {
            y89 y89Var = this.a6;
            int i = q89Var.L;
            boolean z2 = q89Var.c;
            if (y89Var.j != i || y89Var.k != z2) {
                y89Var.j = i;
                y89Var.k = z2;
                y89Var.b();
            }
        }
        this.a6.c(this.b6);
        b59 b59Var = this.d0;
        if (b59Var != null) {
            b59Var.setGlassFactory(this.a6.c);
        }
        ib9 ib9Var = this.f0;
        if (ib9Var != null) {
            ib9Var.setGlassFactory(this.a6.c);
        }
        this.simpleActionBar.setButtonsGlass(this.a6.d);
        this.simpleActionBar.setMenuGlassStroke(false);
        baseSimpleGlass.k(this.B5, this.simpleActionBar, this.D0);
        o3b o3bVar = this.simpleActionBar;
        y89 y89Var2 = this.a6;
        go0 go0Var2 = y89Var2.e;
        bb5 bb5Var = y89Var2.f;
        o3bVar.E0 = go0Var2;
        o3bVar.F0 = bb5Var;
        o3bVar.setBackground(null);
        this.X5 = d0g.m(this.D0);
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
        l79 l79Var = this.B5;
        l79Var.addView(this.S5, l79Var.indexOfChild(this.c0), hyg.e(-1, 0, 48));
        this.glassEngine.b(this.a);
        this.R.setPagesGlassEngine(this.glassEngine);
        this.R.setOnTopPanelShiftChanged(new xi6(this, (byte) 24));
        M1();
        q4();
    }

    public final void Z1(Context context) {
        int i;
        this.d1 = new s90(context, this.W0.getPopupLayout().getSwipeBack(), new c69(this), false, 0, this.D0);
        if (this.l1 > 0 || this.h1 > 0) {
            int u0 = fqd.u0(fqd.h6, this.D0);
            s90 s90Var = this.d1;
            nj6 nj6Var = (nj6) s90Var.e;
            if (nj6Var != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) oo6.M0(2131753802, null));
                spannableStringBuilder.append((CharSequence) "\n\n");
                spannableStringBuilder.append((CharSequence) an.P2(oo6.M0(2131753801, null), u0, new f00(s90Var, (byte) 9)));
                nj6Var.setText(spannableStringBuilder);
            }
        }
        TLRPC.UserFull userFull = this.z2;
        if (userFull == null) {
            TLRPC.ChatFull chatFull = this.y2;
            i = chatFull != null ? chatFull.ttl_period : 0;
        } else {
            i = userFull.ttl_period;
        }
        ivd a = ivd.a(i);
        this.w0 = a;
        this.c1 = this.W0.i(0, a, oo6.M0(2131753800, null), (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.d1.b);
        this.W0.a(-1);
        f4();
    }

    public final void Z2(TLObject tLObject, TLRPC.UserFull userFull, TL_account.TL_birthday tL_birthday, TLRPC.TL_error tL_error) {
        String str;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            p51 Q = w51.b0(this).Q(R.raw.contact_check, 36, oo6.M0(2131746422, null));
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
        getMessagesStorage().q2(userFull, false);
        if (tL_error == null || (str = tL_error.text) == null || !str.startsWith("FLOOD_WAIT_")) {
            rw2.v(null, 2131743328, w51.b0(this), R.raw.error, 36);
            return;
        }
        if (getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            String M0 = oo6.M0(2131746418, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = oo6.M0(2131746419, null);
            alertDialog$Builder.j(oo6.M0(2131747396, null), null);
            showDialog(dfVar);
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
            xn5 xn5Var = this.k0;
            if (z) {
                xn5Var.setAlpha(1.0f);
                this.k0.setVisibility(0);
                return;
            } else {
                xn5Var.setAlpha(0.0f);
                this.k0.setVisibility(4);
                return;
            }
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.j0 = animatorSet2;
        xn5 xn5Var2 = this.k0;
        byte b = 1;
        if (z) {
            xn5Var2.setVisibility(0);
            this.j0.playTogether(ObjectAnimator.ofFloat(this.k0, (Property<xn5, Float>) View.ALPHA, 1.0f));
        } else {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(xn5Var2, (Property<xn5, Float>) View.ALPHA, 0.0f));
        }
        this.j0.setDuration(180L);
        this.j0.addListener(new e79(this, z, b));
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
        v89 v89Var = this.V6;
        if (v89Var != null) {
            v89Var.b(this.C2);
            this.V6.invalidate();
        } else {
            v89 v89Var2 = new v89(this, this.C2);
            this.V6 = v89Var2;
            ((FrameLayout) this.fragmentView).addView(v89Var2, hyg.e(-1, -1, 55));
        }
    }

    public final boolean a3(boolean[] zArr, boolean z, org.telegram.ui.ActionBar.e eVar, TLRPC.TL_error tL_error) {
        zArr[0] = false;
        if (tL_error == null || !"INVITE_REQUEST_SENT".equals(tL_error.text)) {
            return true;
        }
        wp7.w1(this.currentAccount).c4.edit().putLong("dialog_join_requested_time_" + this.l1, System.currentTimeMillis()).commit();
        Activity parentActivity = getParentActivity();
        boolean z2 = xg2.T(this.I2) && !this.I2.megagroup;
        int i = b96.s1;
        b96.A0(parentActivity, this, w51.b0(this), z2);
        if (!z || this.X4 != -1) {
            C4();
            c89 c89Var = this.d;
            if (c89Var != null) {
                c89Var.f();
            }
        }
        if (eVar instanceof qx1) {
            ((qx1) eVar).lc(false, true);
        }
        return false;
    }

    public final void a4() {
        d01 d01Var;
        qz0 qz0Var;
        int i;
        TextView[] textViewArr;
        final byte b;
        Activity parentActivity = getParentActivity();
        final TLRPC.UserFull userFull = this.z2;
        if (userFull == null || userFull.stars_rating == null) {
            return;
        }
        byte b2 = 0;
        bqd bqdVar = null;
        d01 j = g09.j(getParentActivity(), false, 1, null);
        qz0 qz0Var2 = j.z0;
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        final LimitPreviewView limitPreviewView = new LimitPreviewView(getParentActivity(), R.drawable.filled_rating_crown, 0, 0, this.D0);
        limitPreviewView.setHideNegativeValues(a() != aee.h(this.currentAccount).e());
        limitPreviewView.setStarRating(userFull.stars_rating);
        limitPreviewView.setTranslationY(-an.M(14.0f));
        linearLayout.addView(limitPreviewView, hyg.t(-1, -2, 17, 0, 20, 0, 10));
        if (userFull.stars_my_pending_rating != null) {
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            linearLayout.addView(frameLayout, hyg.t(-1, -2, 17, 40, -12, 40, 20));
            int i2 = 2;
            nj6[] nj6VarArr = new nj6[2];
            int i3 = 0;
            while (i3 < i2) {
                int i4 = i2;
                byte b3 = b2;
                v41 v41Var = new v41(parentActivity, bqdVar, (byte) 6);
                nj6VarArr[i3] = v41Var;
                v41Var.setGravity(17);
                nj6VarArr[i3].setTextSize(1, 12.0f);
                hrd.X(nj6VarArr[i3], fqd.s6, null);
                hrd.G(nj6VarArr[i3], fqd.Rc, null);
                frameLayout.addView(nj6VarArr[i3], hyg.e(-1, -1, q28.D1));
                nj6VarArr[i3].setAlpha(i3 == 0 ? 1.0f : 0.0f);
                nj6VarArr[i3].setScaleX(i3 == 0 ? 1.0f : 0.8f);
                nj6VarArr[i3].setScaleY(i3 == 0 ? 1.0f : 0.8f);
                i3++;
                i2 = i4;
                b2 = b3;
            }
            final byte b4 = b2;
            int i5 = i2;
            final sh7 sh7Var = new sh7(nj6VarArr, (byte) 21);
            byte b5 = a() == aee.h(this.currentAccount).e() ? (byte) 1 : b4;
            long j2 = userFull.stars_rating.stars;
            TL_stars.Tl_starsRating tl_starsRating = userFull.stars_my_pending_rating;
            byte b6 = b5;
            long j3 = (-j2) - (tl_starsRating != null ? tl_starsRating.stars - j2 : 0L);
            int max = Math.max(1, (userFull.stars_my_pending_rating_date - ConnectionsManager.getInstance(this.currentAccount).getCurrentTime()) / 86400);
            long j4 = userFull.stars_my_pending_rating.stars;
            long j5 = userFull.stars_rating.stars;
            long j6 = j4 - j5;
            if ((j5 >= 0 || b6 != 0) && (b6 == 0 || j3 <= 0)) {
                d01Var = j;
                textViewArr = nj6VarArr;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                String H = oo6.H(',', "StarRatingFuture", max);
                String H2 = oo6.H(',', "StarRatingFuturePendingPoints", (int) j6);
                CharSequence[] charSequenceArr = new CharSequence[3];
                charSequenceArr[b4] = H;
                charSequenceArr[1] = "\n";
                charSequenceArr[i5] = H2;
                spannableStringBuilder.append(TextUtils.concat(charSequenceArr));
                spannableStringBuilder.append((CharSequence) " ");
                qz0Var = qz0Var2;
                spannableStringBuilder.append((CharSequence) an.I2(an.S2(oo6.M0(2131744639, null), -1, i5, new Runnable() { // from class: s59
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b7 = b4;
                        sh7 sh7Var2 = sh7Var;
                        TLRPC.UserFull userFull2 = userFull;
                        LimitPreviewView limitPreviewView2 = limitPreviewView;
                        switch (b7) {
                            case 0:
                                RectF rectF = ProfileActivity.o7;
                                limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                sh7Var2.a(Boolean.TRUE);
                                break;
                            default:
                                RectF rectF2 = ProfileActivity.o7;
                                limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                                sh7Var2.a(Boolean.FALSE);
                                break;
                        }
                    }
                }, null), true));
                b = b4;
                textViewArr[b4].setOnClickListener(new View.OnClickListener() { // from class: t59
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b7 = b;
                        sh7 sh7Var2 = sh7Var;
                        TLRPC.UserFull userFull2 = userFull;
                        LimitPreviewView limitPreviewView2 = limitPreviewView;
                        switch (b7) {
                            case 0:
                                RectF rectF = ProfileActivity.o7;
                                limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                sh7Var2.a(Boolean.TRUE);
                                break;
                            default:
                                RectF rectF2 = ProfileActivity.o7;
                                limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                                sh7Var2.a(Boolean.FALSE);
                                break;
                        }
                    }
                });
                textViewArr[b].setText(spannableStringBuilder);
            } else {
                textViewArr = nj6VarArr;
                d01Var = j;
                hrd.X(nj6VarArr[b4], fqd.k7, null);
                if (b6 != 0) {
                    textViewArr[b4].setText(an.X2(oo6.H(',', "StarRatingLevelNegativeYou", (int) j3)));
                } else {
                    TextView textView = textViewArr[b4];
                    Object[] objArr = new Object[1];
                    objArr[b4] = cm3.k(aee.w0, a());
                    textView.setText(an.X2(oo6.a0(null, null, 2131744625, objArr)));
                }
                qz0Var = qz0Var2;
                b = b4;
            }
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            String H3 = oo6.H(',', "StarRatingFuturePreview1", max);
            String H4 = oo6.H(',', "StarRatingFuturePreview2", (int) j6);
            CharSequence[] charSequenceArr2 = new CharSequence[3];
            charSequenceArr2[b] = H3;
            final byte b7 = 1;
            charSequenceArr2[1] = "\n";
            charSequenceArr2[2] = H4;
            spannableStringBuilder2.append(TextUtils.concat(charSequenceArr2));
            spannableStringBuilder2.append((CharSequence) " ");
            spannableStringBuilder2.append((CharSequence) an.I2(an.S2(oo6.M0(2131744638, null), -1, 2, new Runnable() { // from class: s59
                @Override // java.lang.Runnable
                public final void run() {
                    byte b72 = b7;
                    sh7 sh7Var2 = sh7Var;
                    TLRPC.UserFull userFull2 = userFull;
                    LimitPreviewView limitPreviewView2 = limitPreviewView;
                    switch (b72) {
                        case 0:
                            RectF rectF = ProfileActivity.o7;
                            limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                            sh7Var2.a(Boolean.TRUE);
                            break;
                        default:
                            RectF rectF2 = ProfileActivity.o7;
                            limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                            sh7Var2.a(Boolean.FALSE);
                            break;
                    }
                }
            }, null), true));
            textViewArr[1].setOnClickListener(new View.OnClickListener() { // from class: t59
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b72 = b7;
                    sh7 sh7Var2 = sh7Var;
                    TLRPC.UserFull userFull2 = userFull;
                    LimitPreviewView limitPreviewView2 = limitPreviewView;
                    switch (b72) {
                        case 0:
                            RectF rectF = ProfileActivity.o7;
                            limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                            sh7Var2.a(Boolean.TRUE);
                            break;
                        default:
                            RectF rectF2 = ProfileActivity.o7;
                            limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                            sh7Var2.a(Boolean.FALSE);
                            break;
                    }
                }
            });
            textViewArr[1].setText(spannableStringBuilder2);
        } else {
            d01Var = j;
            qz0Var = qz0Var2;
        }
        TextView textView2 = new TextView(parentActivity);
        textView2.setTypeface(an.o());
        textView2.setGravity(17);
        textView2.setText(oo6.M0(2131744620, null));
        textView2.setTextSize(1, 20.0f);
        int i6 = fqd.A6;
        hrd.X(textView2, i6, this.D0);
        linearLayout.addView(textView2, hyg.t(-1, -2, 17, 20, 0, 20, 6));
        TextView textView3 = new TextView(parentActivity);
        textView3.setGravity(17);
        if (userFull.id == aee.h(this.currentAccount).e()) {
            textView3.setText(an.X2(oo6.M0(2131744621, null)));
            i = 1;
        } else {
            i = 1;
            dd9.q(null, null, 2131744651, new Object[]{cm3.k(aee.w0, a())}, textView3);
        }
        textView3.setTextSize(i, 14.0f);
        hrd.X(textView3, i6, this.D0);
        linearLayout.addView(textView3, hyg.t(-1, -2, 17, 20, 0, 20, 12));
        x09 x09Var = new x09(parentActivity, this.D0);
        x09Var.a.l(oo6.M0(2131744619, null), false);
        String M0 = oo6.M0(2131744654, null);
        int i7 = fqd.xi;
        x09Var.b.setText(oo6.V(null, null, 2131744650, c2(M0, i7, this.D0)));
        x09Var.d.setVisibility(8);
        ImageView imageView = x09Var.c;
        imageView.setImageResource(R.drawable.menu_gift);
        bqd bqdVar2 = this.D0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        hrd.s(imageView, i6, bqdVar2, mode);
        linearLayout.addView(x09Var, hyg.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
        x09 x09Var2 = new x09(parentActivity, this.D0);
        x09Var2.a.l(oo6.M0(2131744618, null), false);
        x09Var2.b.setText(oo6.V(null, null, 2131744649, c2(oo6.M0(2131744654, null), i7, this.D0)));
        x09Var2.d.setVisibility(8);
        ImageView imageView2 = x09Var2.c;
        imageView2.setImageResource(R.drawable.menu_stars_gift);
        hrd.s(imageView2, i6, this.D0, mode);
        linearLayout.addView(x09Var2, hyg.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
        x09 x09Var3 = new x09(parentActivity, this.D0);
        x09Var3.a.l(oo6.M0(2131744617, null), false);
        String M02 = oo6.M0(2131744652, null);
        int f = fqd.I.o() ? fr2.f(0.25f, fqd.u0(fqd.g6, this.D0), -16777216) : fqd.u0(fqd.s6, this.D0);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(M02);
        g79 g79Var = new g79(9);
        g79Var.w = M02;
        if (g79Var.c != null) {
            g79Var.c = null;
            g79Var.a();
        }
        g79Var.f = f;
        g79Var.n = false;
        spannableStringBuilder3.setSpan(g79Var, 0, spannableStringBuilder3.length(), 0);
        x09Var3.b.setText(oo6.V(null, null, 2131744648, spannableStringBuilder3));
        x09Var3.d.setVisibility(8);
        ImageView imageView3 = x09Var3.c;
        imageView3.setImageResource(R.drawable.menu_refund);
        hrd.s(imageView3, i6, this.D0, mode);
        linearLayout.addView(x09Var3, hyg.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
        y71 y71Var = new y71(this.D0, parentActivity, true);
        y71Var.setOnClickListener(new l10(qz0Var, (byte) 1));
        y71Var.i(hdb.k2(oo6.M0(2131743337, null)), false, true);
        linearLayout.addView(y71Var, hyg.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
        d01 d01Var2 = d01Var;
        d01Var2.Q = linearLayout;
        d01Var2.show();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(fqd.g6));
        hashSet.add(Integer.valueOf(fqd.t6));
        hashSet.add(Integer.valueOf(fqd.Y6));
        hashSet.add(Integer.valueOf(fqd.Z6));
        hashSet.add(Integer.valueOf(fqd.F6));
        hashSet.add(Integer.valueOf(fqd.E6));
        hashSet.add(Integer.valueOf(fqd.D6));
        hashSet.add(Integer.valueOf(fqd.qj));
        hashSet.add(Integer.valueOf(fqd.pj));
        hashSet.add(Integer.valueOf(fqd.oj));
        hashSet.add(Integer.valueOf(fqd.O7));
        hashSet.add(Integer.valueOf(fqd.N7));
        hashSet.add(Integer.valueOf(fqd.M7));
        hashSet.add(Integer.valueOf(fqd.L7));
        hashSet.add(Integer.valueOf(fqd.K7));
        hashSet.add(Integer.valueOf(fqd.J7));
        hashSet.add(Integer.valueOf(fqd.I7));
        hashSet.add(Integer.valueOf(fqd.D7));
        hashSet.add(Integer.valueOf(fqd.di));
        hashSet.add(Integer.valueOf(fqd.C6));
        hashSet.add(Integer.valueOf(fqd.c6));
        hashSet.add(Integer.valueOf(fqd.b8));
        hashSet.add(Integer.valueOf(fqd.ki));
        hashSet.add(Integer.valueOf(fqd.ei));
        hashSet.add(Integer.valueOf(fqd.ad));
        hashSet.add(Integer.valueOf(fqd.Z7));
    }

    @Override // b06
    public final void b0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        an.h3(new zk1((org.telegram.ui.ActionBar.e) this, inputFile, inputFile2, videoSize, photoSize2, photoSize, d, str, (byte) 5));
    }

    public final void b2(Context context) {
        o3b o3bVar = this.simpleActionBar;
        if (o3bVar != null) {
            an.F2(o3bVar);
        }
        c79 c79Var = new c79(this, context, this.D0);
        this.simpleActionBar = c79Var;
        c79Var.setTitlesAlpha(0.0f);
        if (!this.A5 && !this.M0 && this.M1 != 0 && this.P1 && !this.Q1) {
            this.simpleActionBar.setAlpha(0.0f);
        }
        this.simpleActionBar.setOccupyStatusBar(this.actionBar.getOccupyStatusBar());
        this.simpleActionBar.setMenuOverlayProvider(new pi0(this, (byte) 5));
        boolean z = this.M0;
        o3b o3bVar2 = this.simpleActionBar;
        if (z) {
            o3bVar2.setBackButtonImage(R.drawable.outline_header_qr_24);
            this.simpleActionBar.setBackButtonContentDescription(oo6.M0(2131746064, null));
        } else {
            o3bVar2.setBackButtonImage(R.drawable.ic_ab_back);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new t39(this, (byte) 3));
        if (this.M0) {
            return;
        }
        View backButton = this.simpleActionBar.getBackButton();
        backButton.setOnLongClickListener(new u0(this, backButton, (byte) 9));
    }

    public final void b3(TLRPC.User user, String str, boolean z, boolean z2) {
        xld.c(getParentActivity(), this.currentAccount, a(), user, str, z, z2, this.D0);
    }

    public final void b4() {
        Long l;
        if (this.f6 != null) {
            return;
        }
        gia[] giaVarArr = new gia[1];
        Rect rect = an.Q;
        cv1 cv1Var = this.f;
        if (cv1Var != null) {
            Drawable rightDrawable = cv1Var.getRightDrawable();
            cv1 cv1Var2 = this.f;
            if (rightDrawable == null) {
                rect.set(cv1Var2.getWidth() - 1, (this.f.getHeight() / 2) - 1, this.f.getWidth() + 1, (this.f.getHeight() / 2) + 1);
            } else {
                rect.set(cv1Var2.getRightDrawable().getBounds());
                rect.offset((int) ((this.f.getScaleX() - 1.0f) * rect.centerX()), 0);
                rect.offset((int) this.f.getX(), (int) this.f.getY());
            }
        }
        int i = this.f.getScaleX() < 1.5f ? 16 : 32;
        int M = (-(this.c0.getHeight() - rect.centerY())) - an.M(i);
        float M2 = an.M(324.0f);
        Point point = an.q;
        int min = (int) Math.min(M2, point.x * 0.95f);
        int centerX = rect.centerX();
        int b = lzg.b(centerX - (min / 2), 0, point.x - min);
        w69 w69Var = new w69(this, this, getParentActivity(), Integer.valueOf(Math.max(0, centerX - b)), this.I2 == null ? 0 : 9, this.D0, i, giaVarArr);
        TLRPC.User b2 = getMessagesController().b2(Long.valueOf(this.h1));
        if (b2 != null) {
            w69Var.setExpireDateHint(cm3.g(b2.emoji_status));
        }
        Long l2 = this.I;
        if (l2 != null) {
            w69Var.setSelected(l2);
        } else {
            nn nnVar = this.J;
            if (nnVar != null) {
                Drawable drawable = nnVar.f[0];
                if (drawable instanceof pn) {
                    l = Long.valueOf(((pn) drawable).h());
                    w69Var.setSelected(l);
                }
            }
            l = null;
            w69Var.setSelected(l);
        }
        w69Var.setSaveState(3);
        w69Var.x(this.J, this.f);
        x69 x69Var = new x69(this, w69Var);
        this.f6 = x69Var;
        giaVarArr[0] = x69Var;
        int[] iArr = new int[2];
        cv1 cv1Var3 = this.f;
        if (cv1Var3 != null) {
            cv1Var3.getLocationOnScreen(iArr);
        }
        giaVarArr[0].showAsDropDown(this.fragmentView, b, M, 51);
        giaVarArr[0].a();
    }

    @Override // jza
    public final void c0() {
        int i;
        int i2;
        b69 b69Var = this.R;
        if (b69Var == null || this.r == null) {
            return;
        }
        int closestTab = b69Var.getClosestTab();
        int[] iArr = this.U.c;
        if (closestTab == 0) {
            if (iArr[7] <= 0 && iArr[6] <= 0) {
                int i3 = iArr[0];
                if (i3 <= 0) {
                    U3(oo6.M0(2131744965, null));
                    return;
                } else {
                    U3(oo6.G(i3, "Media", new Object[0]));
                    return;
                }
            }
            if (this.R.getPhotosVideosTypeFilter() == 1 || iArr[7] <= 0) {
                U3(oo6.G(iArr[6], "Photos", new Object[0]));
                return;
            }
            if (this.R.getPhotosVideosTypeFilter() == 2 || (i2 = iArr[6]) <= 0) {
                U3(oo6.G(iArr[7], "Videos", new Object[0]));
                return;
            }
            U3(oo6.G(i2, "Photos", new Object[0]) + ", " + oo6.G(iArr[7], "Videos", new Object[0]));
            return;
        }
        if (closestTab == 1) {
            int i4 = iArr[1];
            if (i4 <= 0) {
                U3(oo6.M0(2131750749, null));
                return;
            } else {
                U3(oo6.G(i4, "Files", new Object[0]));
                return;
            }
        }
        if (closestTab == 2) {
            int i5 = iArr[2];
            if (i5 <= 0) {
                U3(oo6.M0(2131742969, null));
                return;
            } else {
                U3(oo6.G(i5, "Voice", new Object[0]));
                return;
            }
        }
        if (closestTab == 3) {
            int i6 = iArr[3];
            if (i6 <= 0) {
                U3(oo6.M0(2131744967, null));
                return;
            } else {
                U3(oo6.G(i6, "Links", new Object[0]));
                return;
            }
        }
        if (closestTab == 4) {
            int i7 = iArr[4];
            if (i7 <= 0) {
                U3(oo6.M0(2131747953, null));
                return;
            } else {
                U3(oo6.G(i7, "MusicFiles", new Object[0]));
                return;
            }
        }
        if (closestTab == 5) {
            int i8 = iArr[5];
            if (i8 <= 0) {
                U3(oo6.M0(2131754875, null));
                return;
            } else {
                U3(oo6.G(i8, "GIFs", new Object[0]));
                return;
            }
        }
        if (closestTab == 6) {
            U3(oo6.G(this.z2.common_chats_count, "CommonGroups", new Object[0]));
            return;
        }
        if (closestTab == 7) {
            U3(this.r.getText());
            return;
        }
        if (closestTab == 8 || t0b.z0(closestTab)) {
            boolean z = this.v2;
            b69 b69Var2 = this.R;
            if (z) {
                U3(b69Var2.P(false));
                return;
            } else if (b69Var2.X(closestTab) > 0) {
                U3(oo6.G(this.R.X(closestTab), "ProfileStoriesCount", new Object[0]));
                return;
            } else {
                U3(oo6.M0(2131746189, null));
                return;
            }
        }
        if (closestTab == 13) {
            U3(this.R.P(true));
            return;
        }
        if (closestTab == 9) {
            U3(oo6.G(this.R.X(closestTab), "ProfileStoriesArchiveCount", new Object[0]));
            return;
        }
        if (closestTab == 10) {
            xo7 N0 = wp7.w1(this.currentAccount).N0(a());
            U3(oo6.G(N0 == null ? 0 : N0.b.size() + N0.c, this.v2 ? "Bots" : "Channels", new Object[0]));
            return;
        }
        if (closestTab != 12) {
            if (closestTab == 14) {
                vxa vxaVar = this.R.O;
                U3(oo6.H(',', "ProfileGiftsCount", vxaVar != null ? vxaVar.getGiftsCount() : 0));
                return;
            } else {
                if (closestTab == 15) {
                    int i9 = iArr[8];
                    if (i9 <= 0) {
                        U3(oo6.M0(2131744959, null));
                        return;
                    } else {
                        U3(oo6.H(',', "ProfilePollsCount", i9));
                        return;
                    }
                }
                return;
            }
        }
        jaa J1 = getMessagesController().J1();
        long a = a();
        ArrayList arrayList = J1.j;
        int i10 = 0;
        while (true) {
            if (i10 >= arrayList.size()) {
                i = 0;
                break;
            }
            iaa iaaVar = (iaa) arrayList.get(i10);
            if (iaaVar.a == a) {
                i = iaaVar.e;
                break;
            }
            i10++;
        }
        U3(oo6.G(Math.max(1, i), "SavedMessagesCount", new Object[0]));
    }

    public final /* synthetic */ void c3() {
        wp7.w1(this.currentAccount).k0(null);
        this.Y.I(0);
        this.Z.I(0);
    }

    public final void c4() {
        int i = 0;
        this.R.z0.setReordering(false);
        b69 b69Var = this.R;
        qya qyaVar = b69Var.z0;
        if (b69Var.k1 != null && qyaVar != null) {
            boolean p0 = b69Var.p0();
            ArrayList arrayList = new ArrayList();
            ArrayList<Integer> tabIds = qyaVar.getTabIds();
            int size = tabIds.size();
            while (i < size) {
                Integer num = tabIds.get(i);
                i++;
                w5c Z = t0b.Z(num.intValue(), p0);
                if (Z != null) {
                    arrayList.add(Z);
                }
            }
        }
        this.R.S1(true);
        this.N5.animate().translationY(an.M(69.0f)).setDuration(180L).setInterpolator(c93.h).withEndAction(new xi6(this, (byte) 18)).start();
        w51.b0(this).Q(R.raw.contact_check, 36, "Tab order changed.").j();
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
        ww5 ww5Var;
        ww5 ww5Var2;
        LaunchActivity launchActivity;
        ox1 ox1Var;
        a64 a64Var;
        org.telegram.ui.ActionBar.e lastFragment = this.parentLayout.getLastFragment();
        if ((lastFragment instanceof qx1) && (ox1Var = ((qx1) lastFragment).Na) != null && (a64Var = ox1Var.f) != null && (a64Var == null || a64Var.h() == null)) {
            this.D0 = lastFragment.getResourceProvider();
        }
        byte b = 5;
        n40 n40Var = new n40(this, context, this.D0, b);
        boolean z = true;
        n40Var.setForceSkipTouches(true);
        n40Var.setBackgroundColor(0);
        n40Var.K(this.B6 != null ? 553648127 : fqd.u0(fqd.Z7, this.D0), false);
        int i = fqd.p8;
        n40Var.L(fqd.u0(i, this.D0), false);
        n40Var.L(fqd.u0(i, this.D0), true);
        n40Var.setCastShadows(false);
        n40Var.setAddToContainer(false);
        n40Var.setClipContent(true);
        if (!this.M0 && (((ww5Var = this.parentLayout) == null || !((ActionBarLayout) ww5Var).b) && ((an.S1() || this.inBubbleMode) && (!an.S1() || this.inBubbleMode || (ww5Var2 = this.parentLayout) == null || (launchActivity = LaunchActivity.N1) == null || ww5Var2 != launchActivity.u0)))) {
            z = false;
        }
        n40Var.setOccupyStatusBar(z);
        if (!this.M0) {
            n40Var.setBackButtonDrawable(new yf0(false));
            n40Var.getBackButton().setTranslationX(an.M(2.0f));
            ImageView backButton = n40Var.getBackButton();
            backButton.setOnLongClickListener(new u0(this, backButton, (byte) 8));
            return n40Var;
        }
        n40Var.setBackButtonDrawable(new yf0(false));
        n40Var.getBackButton().setTranslationX(an.M(2.0f));
        n40Var.e.setContentDescription(oo6.M0(2131746064, null));
        n40Var.e.setImageResource(R.drawable.outline_header_qr_24);
        n40Var.e.setColorFilter(fqd.u0(i, this.D0), PorterDuff.Mode.SRC_IN);
        n40Var.e.setOnClickListener(new g59(this, b));
        return n40Var;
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
    /* JADX WARN: Type inference failed for: r5v65 */
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        int i;
        TLRPC.UserFull userFull;
        TLRPC.ChatFull chatFull;
        ?? r12;
        TLRPC.Document document;
        int i2;
        Object obj;
        bqd bqdVar;
        Object obj2;
        ?? r5;
        int i3;
        TLRPC.UserFull userFull2;
        TLRPC.ChatParticipants chatParticipants;
        ox1 ox1Var;
        a64 a64Var;
        fqd.V(context);
        ?? r0 = 0;
        fqd.H(context, false);
        org.telegram.ui.ActionBar.e lastFragment = this.parentLayout.getLastFragment();
        if ((lastFragment instanceof qx1) && (ox1Var = ((qx1) lastFragment).Na) != null && (a64Var = ox1Var.f) != null && (a64Var == null || a64Var.h() == null)) {
            this.D0 = lastFragment.getResourceProvider();
        }
        this.X1 = 0;
        this.Y1 = 1.0f;
        this.a2 = false;
        this.hasOwnBackground = true;
        this.T1 = r2();
        this.actionBar.setActionBarMenuOnItemClick(new j79(this, context));
        b69 b69Var = this.R;
        if (b69Var != null) {
            b69Var.R0();
        }
        long j = this.l1;
        if (j == 0) {
            j = this.h1;
            if (j == 0) {
                j = -this.i1;
            }
        }
        this.fragmentView = new l79(this, context);
        tne tneVar = new tne(this.fragmentView);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        go0 go0Var = this.g7;
        go0Var.e(tneVar, viewGroup);
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        if (this.v1) {
            this.H5 = new FrameLayout(context);
            this.I5 = new FrameLayout[2];
            this.L5 = new y71[2];
            this.Z5 = new l69[2];
            int i4 = 0;
            for (int i5 = 2; i4 < i5; i5 = 2) {
                l69[] l69VarArr = this.Z5;
                l69 l69Var = new l69(context);
                l69VarArr[i4] = l69Var;
                eo0 b = getBaseSimpleGlass().c.b(l69Var, new xn0(fqd.X5, this.D0));
                b.r(an.M(8.0f));
                b.s(an.M(22.0f));
                l69Var.setBackground(b);
                this.I5[i4] = new FrameLayout(context);
                this.L5[i4] = new y71(context, this.D0);
                this.L5[i4].setRoundRadius(an.M(19.0f));
                this.L5[i4].setUseWrapContent(true);
                this.L5[i4].setPadding(an.M(16.0f), r0, an.M(16.0f), r0);
                if (i4 == 0) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
                    this.J5 = spannableStringBuilder;
                    spannableStringBuilder.setSpan(new gr2(R.drawable.filled_premium_camera), r0, 1, 33);
                    this.J5.append((CharSequence) "  ").append((CharSequence) oo6.L0(2131744262));
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("c");
                    this.K5 = spannableStringBuilder2;
                    spannableStringBuilder2.setSpan(new gr2(R.drawable.filled_add_album), r0, 1, 33);
                    this.K5.append((CharSequence) "  ").append((CharSequence) oo6.L0(2131744257));
                    this.L5[i4].h(this.J5, r0);
                } else {
                    this.L5[i4].h(oo6.L0(2131743936), r0);
                }
                l69Var.setOnClickListener(new v0(this, i4, (byte) 21));
                y4h.b(l69Var, 0.02f, 1.2f);
                this.L5[i4].setStateListAnimator(null);
                l69Var.addView(this.L5[i4], hyg.e(-2, -1, 17));
                this.I5[i4].addView(l69Var, hyg.e(-2, 60, 1));
                this.H5.addView(this.I5[i4], hyg.e(-1, -1, 87));
                if (i4 == 1 || !getMessagesController().r5()) {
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
        l0b l0bVar = this.U;
        TLRPC.UserFull userFull3 = this.z2;
        b69 b69Var2 = new b69(this, context, j2, l0bVar, userFull3 != null ? userFull3.common_chats_count : 0, this.G2, this.y2, userFull3, i, this.B1, this, this, this.D0, getBaseSimpleGlass().c);
        this.R = b69Var2;
        b69Var2.setLayoutParams(new co9(-1, -1));
        byte b2 = 4;
        byte b3 = 3;
        if (this.h1 == 0 || this.u0 == null || this.v1) {
            this.f0 = new ib9(context);
            r89 r89Var = new r89(context);
            this.g0 = r89Var;
            this.f0.setTrailingView(r89Var);
            y89 y89Var = this.a6;
            if (y89Var != null) {
                this.f0.setGlassFactory(y89Var.c);
            }
            this.g0.setOnClickListener(new g59(this, b3));
            this.f0.setColor(this.B6);
            TLRPC.UserFull userFull4 = this.z2;
            if (userFull4 != null && (document = userFull4.saved_music) != null) {
                this.f0.setMusicDocument(document);
            }
            this.f0.setOnClickListener(new g59(this, b2));
            this.d0 = new b59(context, an.M(74.0f));
            K3();
            r12 = 0;
            y4(false);
            this.d0.setOnActionClickListener(new c59(this, b2));
        } else {
            r12 = 0;
        }
        u3b E = this.simpleActionBar.E();
        if (this.h1 == getUserConfig().n && !this.v1 && a03.r(this.currentAccount).v(7) == null) {
            a03.r(this.currentAccount).C();
        }
        byte b4 = 20;
        if (this.u0 != null && !this.v1) {
            v3b a = E.a(32, R.drawable.outline_header_search);
            a.M();
            a.K(new h40(this, b4));
            this.X0 = a;
            a.setContentDescription(oo6.L0(2131745321));
            this.X0.setSearchFieldHint(oo6.L0(2131745321));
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
        v3b a2 = E.a(16, R.drawable.profile_video);
        this.U0 = a2;
        a2.setContentDescription(oo6.L0(2131743060));
        if (this.i1 != 0) {
            this.T0 = E.a(15, R.drawable.msg_voicechat2);
            boolean W = xg2.W(this.I2);
            v3b v3bVar = this.T0;
            if (W) {
                v3bVar.setContentDescription(oo6.L0(2131742892));
            } else {
                v3bVar.setContentDescription(oo6.L0(2131742751));
            }
        } else {
            v3b a3 = E.a(15, R.drawable.call);
            this.T0 = a3;
            a3.setContentDescription(oo6.L0(2131752577));
        }
        if (this.v1) {
            v3b a4 = E.a(41, R.drawable.group_edit_profile);
            this.V0 = a4;
            a4.setContentDescription(oo6.L0(2131751258));
        } else {
            v3b a5 = E.a(12, R.drawable.group_edit_profile);
            this.V0 = a5;
            a5.setContentDescription(oo6.L0(2131751258));
        }
        v3b a6 = E.a(10, R.drawable.ic_ab_other);
        this.W0 = a6;
        a6.setSubMenuDelegate(new c69(this));
        ImageView imageView = new ImageView(context);
        this.b1 = imageView;
        hrd.s(imageView, fqd.p8, this.D0, PorterDuff.Mode.MULTIPLY);
        an.V3(0.8f, this.b1, r12, r12);
        this.b1.setImageResource(R.drawable.msg_mini_autodelete_timer);
        this.W0.addView(this.b1, hyg.d(12, 12.0f, 19, 8.0f, 2.0f, 0.0f, 0.0f));
        this.W0.setContentDescription(oo6.L0(2131754834));
        this.W0.L(go0Var, d0g.h(this.resourceProvider));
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
        Y1(r12);
        this.d = new c89(this, context);
        this.e = new n89(this, context);
        je0 je0Var = new je0();
        this.t0 = je0Var;
        je0Var.p = 2.3809524f;
        je0Var.l = true;
        this.fragmentView.setWillNotDraw(r12);
        l79 l79Var = (l79) this.fragmentView;
        this.B5 = l79Var;
        l79Var.setClipChildren(r12);
        d69 d69Var = new d69(this, context, this.D0);
        this.a = d69Var;
        d69Var.setLegacySections(r12);
        this.a.z1();
        d69 d69Var2 = this.a;
        d69Var2.getClass();
        d69Var2.setSectionsOverscanTop(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + an.m);
        this.a.setVerticalScrollBarEnabled(r12);
        gme gmeVar = new gme(this.a, (ViewGroup) this.fragmentView, new jo5(this, (byte) 1));
        gmeVar.h = true;
        f69 f69Var = new f69(this);
        this.a.setItemAnimator(f69Var);
        f69Var.e = (short) 320;
        f69Var.d = (short) 320;
        f69Var.c = (short) 320;
        f69Var.m = r12;
        f69Var.C = r12;
        c93 c93Var = c93.h;
        f69Var.o(c93Var);
        this.a.setClipToPadding(r12);
        this.a.setClipChildren(r12);
        this.a.setHideIfEmpty(r12);
        g69 g69Var = new g69(this);
        this.c = g69Var;
        g69Var.i1(1);
        g69 g69Var2 = this.c;
        g69Var2.r = r12;
        this.a.setLayoutManager(g69Var2);
        this.a.setGlowColor(r12);
        this.a.setAdapter(this.d);
        frameLayout.addView(this.a, hyg.e(-1, -1, 51));
        byte b5 = 1;
        this.a.setOnItemClickListener(new hv0((Object) this, (Object) context, j2, (byte) 6));
        this.a.setOnItemLongClickListener(new j69(this, context));
        if (this.u1 || this.w1 || this.A1) {
            C4();
            M();
            this.H6 = true;
            this.F6 = this.V4;
            this.G6 = r12;
        }
        if (this.X0 != null) {
            pn9 pn9Var = new pn9(context);
            this.b = pn9Var;
            pn9Var.setVerticalScrollBarEnabled(r12);
            this.b.setLayoutManager(new vh6(1, r12));
            hrd.H(this.b, fqd.Y7, this.D0);
            this.b.setAdapter(this.e);
            bqdVar = null;
            this.b.setItemAnimator(null);
            this.b.setVisibility(8);
            this.b.setLayoutAnimation(null);
            hrd.h(fqd.X5, this.D0, this.b);
            frameLayout.addView(this.b, hyg.e(-1, -1, 51));
            this.b.setOnItemClickListener(new to4(this, (byte) 28));
            this.b.setOnItemLongClickListener(new c59(this, (byte) 5));
            this.b.setOnScrollListener(new k69(this, r12));
            this.b.x1(1, true);
            ilb ilbVar = new ilb(context);
            this.S = ilbVar;
            ilbVar.setAnimateLayoutChange(true);
            this.S.e.setVisibility(8);
            this.S.setVisibility(8);
            frameLayout.addView(this.S);
            this.e.H();
        } else {
            bqdVar = null;
        }
        if (this.H1 != 0) {
            TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(this.H1));
            if (this.K2 == null) {
                nxc nxcVar = new nxc();
                nxcVar.channel = wp7.k1(O0);
                obj2 = obj;
                nxcVar.participant = getMessagesController().n1(this.h1);
                getConnectionsManager().sendRequest(nxcVar, new n59(this, (byte) 4));
            } else {
                obj2 = obj;
            }
            l69 l69Var2 = new l69(context, r12);
            l69Var2.setWillNotDraw(r12);
            l69Var2.setPadding(r12, r12, r12, an.n);
            frameLayout.addView(l69Var2, hyg.a(-1.0f, (an.n / an.p) + 51.0f, 83));
            l69Var2.setOnClickListener(new o59(this, O0, b5));
            TextView textView = new TextView(context);
            hrd.X(textView, fqd.j7, this.D0);
            textView.setTextSize(1, 15.0f);
            textView.setGravity(17);
            textView.setTypeface(an.o());
            textView.setText(oo6.L0(2131753682));
            l69Var2.addView(textView, hyg.d(-2, -2.0f, 17, 0.0f, 1.0f, 0.0f, 0.0f));
            this.a.setPadding(r12, r2(), r12, an.M(48.0f));
            this.a.setBottomGlowOffset(an.M(48.0f));
        } else {
            obj2 = obj;
            this.a.setPadding(r12, r2(), r12, r12);
        }
        q89 q89Var = new q89(this, context);
        this.g1 = q89Var;
        q89Var.a(this.B6, r12);
        this.g1.setBackgroundColor(getThemedColor(fqd.U6));
        frameLayout.addView(this.g1);
        yo yoVar = new yo(context);
        this.h0 = yoVar;
        yoVar.setPivotX(an.M(30.0f));
        this.h0.setPivotY(an.M(30.0f));
        this.b0 = new ye6((byte) 16, context, this);
        this.c0 = new qfa((byte) 24, context, (Object) this);
        ImageReceiver imageReceiver = new ImageReceiver(this.c0);
        this.G5 = imageReceiver;
        imageReceiver.p0(an.M(11.0f));
        an.V3(1.0f, this.c0, true, r12);
        this.c0.setClipChildren(r12);
        frameLayout.addView(this.c0, hyg.d(-1, -1.0f, 8388611, 0.0f, 0.0f, 0.0f, 0.0f));
        this.b0.setPivotX(0.0f);
        this.b0.setPivotY(0.0f);
        wa9 wa9Var = new wa9(context);
        this.x0 = wa9Var;
        wa9Var.setClipChildren(r12);
        this.b0.setClipChildren(r12);
        this.x0.addView(this.b0, hyg.e(100, 100, 51));
        this.c0.addView(this.x0, hyg.c(-1.0f, -1));
        o69 o69Var = new o69(context);
        this.i0 = o69Var;
        o69Var.v(k2());
        this.i0.getImageReceiver().A0 = true;
        this.i0.setRoundRadiusForExpand(C2());
        this.i0.setPivotX(0.0f);
        this.i0.setPivotY(0.0f);
        this.b0.addView(this.i0, hyg.c(-1.0f, -1));
        this.i0.setOnClickListener(new g59(this, (byte) 10));
        this.i0.setHasStories(j3());
        this.i0.setOnLongClickListener(new yu(this, (byte) 12));
        xn5 xn5Var = new xn5(this, context);
        this.k0 = xn5Var;
        xn5Var.setSize(an.M(26.0f));
        this.k0.setProgressColor(-1);
        this.k0.setNoProgress(r12);
        this.b0.addView(this.k0, hyg.c(-1.0f, -1));
        ImageView imageView2 = new ImageView(context);
        this.l0 = imageView2;
        imageView2.setPadding(an.M(10.0f), an.M(10.0f), an.M(5.0f), an.M(5.0f));
        ImageView imageView3 = this.l0;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType);
        this.l0.setAlpha(0.0f);
        this.l0.setScaleX(0.85f);
        this.l0.setScaleY(0.85f);
        ImageView imageView4 = this.l0;
        ivd ivdVar = new ivd(context, bqdVar);
        this.p0 = ivdVar;
        imageView4.setImageDrawable(ivdVar);
        this.l0.setTranslationY(-1.0f);
        frameLayout.addView(this.l0, hyg.e(34, 34, 51));
        ImageView imageView5 = new ImageView(context);
        this.m0 = imageView5;
        imageView5.setScaleType(scaleType);
        this.m0.setAlpha(0.0f);
        this.m0.setImageDrawable(new qn0());
        frameLayout.addView(this.m0, hyg.e(16, 16, 51));
        ImageView imageView6 = new ImageView(context);
        this.n0 = imageView6;
        imageView6.setImageResource(R.drawable.star_small_outline);
        hrd.s(this.n0, fqd.m8, this.D0, PorterDuff.Mode.SRC_IN);
        this.n0.setAlpha(0.0f);
        this.n0.setScaleY(0.0f);
        this.n0.setScaleX(0.0f);
        frameLayout.addView(this.n0, hyg.e(20, 20, 51));
        ImageView imageView7 = new ImageView(context);
        this.o0 = imageView7;
        imageView7.setImageResource(R.drawable.star_small_inner);
        this.o0.setAlpha(0.0f);
        this.o0.setScaleY(0.0f);
        this.o0.setScaleX(0.0f);
        frameLayout.addView(this.o0, hyg.e(20, 20, 51));
        E4();
        Z3(r12, r12);
        p69 p69Var = this.r0;
        if (p69Var != null) {
            p69Var.K();
        }
        e99 e99Var = this.q0;
        if (e99Var != null) {
            e99Var.c();
        }
        this.Q = new d89(this, context);
        e99 e99Var2 = new e99(context);
        this.q0 = e99Var2;
        e99Var2.setSize(k2());
        long j3 = this.h1;
        if (j3 == 0) {
            j3 = -this.i1;
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        d69 d69Var3 = this.a;
        o69 o69Var2 = this.i0;
        getClassGuid();
        this.r0 = new p69(this, context, j3, aVar, d69Var3, o69Var2, this.Q, this.q0);
        if (this.h1 != getUserConfig().n && (userFull2 = this.z2) != null) {
            this.C5 = userFull2.profile_photo == null ? 0.0f : 1.0f;
        }
        if (!this.t1) {
            this.r0.setChatInfo(this.y2);
        }
        this.c0.addView(this.r0);
        this.c0.addView(this.q0, hyg.c(138.0f, -1));
        this.c0.addView(this.Q);
        b59 b59Var = this.d0;
        if (b59Var != null) {
            this.c0.addView(b59Var, hyg.c(-1.0f, -1));
        }
        ib9 ib9Var = this.f0;
        if (ib9Var != null) {
            this.c0.addView(ib9Var, hyg.c(-1.0f, -1));
            this.c0.addView(this.g0, hyg.c(-1.0f, -1));
        }
        this.i0.setAvatarsViewPager(this.r0);
        f89 f89Var = new f89(this, context);
        this.s0 = f89Var;
        this.c0.addView(f89Var, hyg.c(-1.0f, -1));
        frameLayout.addView(this.actionBar);
        cv1 cv1Var = new cv1((byte) 3, context, this);
        this.f = cv1Var;
        cv1Var.setTextColor(getThemedColor(fqd.ei));
        this.f.setPadding(r12, an.M(6.0f), r12, an.M(4.0f));
        this.f.setTextSizePx(an.M(17.5f));
        this.f.setGravity(3);
        this.f.setTypeface(an.o());
        this.f.setLeftDrawableTopPadding(-an.M(1.3f));
        this.f.setPivotX(0.0f);
        this.f.setPivotY(0.0f);
        this.f.setScrollNonFitText(true);
        this.f.setFocusable(true);
        this.f.setEllipsizeByGradient(true);
        this.c0.addView(this.f, hyg.d(-2, -2.0f, 51, 109.0f, -6.0f, 0.0f, 0.0f));
        q69 q69Var = new q69(this, context);
        this.r = q69Var;
        q69Var.setEllipsizeByGradient(true);
        this.r.setTextColor(N1(getThemedColor(fqd.v8), null));
        this.r.setTextSizePx(an.M(13.5f));
        this.r.setGravity(3);
        this.r.setPivotX(an.M(8.0f));
        this.r.setPivotY(an.M(8.0f));
        this.r.setPadding(an.M(4.0f), an.M(2.0f), an.M(4.0f), an.M(2.0f));
        this.r.setFocusable(true);
        this.c0.addView(this.r, hyg.d(-2, -2.0f, 51, 105.0f, -2.0f, 4.0f, 0.0f));
        V1();
        this.c0.addView(this.h0);
        tdb tdbVar = new tdb(context);
        this.W = tdbVar;
        tdbVar.setLayoutParams(hyg.d(32, 32.0f, 3, 103.0f, -2.0f, 0.0f, 0.0f));
        this.W.setResourcesProvider(this.D0);
        W1();
        this.W.setDelegate(new c59(this, (byte) 8));
        this.W.setOnClickListener(new g59(this, (byte) 11));
        TLRPC.UserFull userFull5 = this.z2;
        if (userFull5 != null) {
            this.W.set(userFull5.stars_rating);
        }
        this.c0.addView(this.W);
        this.y0 = new r69(this, context, this.currentAccount, a(), this.t1, this.b0, this.i0, this.D0, context);
        F4(r12);
        TLRPC.UserFull userFull6 = this.z2;
        if (userFull6 != null) {
            this.y0.setStories(userFull6.stories);
        } else {
            TLRPC.ChatFull chatFull3 = this.y2;
            if (chatFull3 != null) {
                this.y0.setStories(chatFull3.stories);
            }
        }
        o69 o69Var3 = this.i0;
        if (o69Var3 != null) {
            o69Var3.setHasStories(j3());
        }
        this.c0.addView(this.y0, hyg.c(-1.0f, -1));
        sa9 sa9Var = new sa9(context, this.currentAccount, a(), this.b0, this.i0);
        this.z0 = sa9Var;
        sa9Var.setBubbles(this.P5);
        this.z0.setClubColor(new x59(this, r12));
        this.z0.setLensBackground(new c59(this, (byte) 12));
        this.c0.addView(this.z0, (int) r12, hyg.c(-1.0f, -1));
        View frontLayer = this.z0.getFrontLayer();
        if (frontLayer != null) {
            qfa qfaVar = this.c0;
            r5 = 1;
            qfaVar.addView(frontLayer, qfaVar.indexOfChild(this.x0) + 1, hyg.c(-1.0f, -1));
        } else {
            r5 = 1;
        }
        B4(r5);
        ti9 ti9Var = new ti9(context);
        this.s = ti9Var;
        if (this.d0 != null) {
            ti9Var.setVisibility(8);
        }
        K4();
        if (this.h1 == 0) {
            this.s.setImageResource(R.drawable.profile_discuss);
            this.s.setContentDescription(oo6.L0(2131743001));
        } else if (this.u0 != null) {
            this.Y = new qi9(R.raw.camera_outline, an.M(56.0f), an.M(56.0f), false, null);
            this.Z = new qi9(R.raw.camera_outline, an.M(42.0f), an.M(42.0f), false, null);
            b59 b59Var2 = this.d0;
            if (b59Var2 != null) {
                b59Var2.e();
                this.d0.a();
                this.d0.b();
                this.d0.c();
                b59 b59Var3 = this.d0;
                if (b59Var3.J) {
                    b59Var3.J = r12;
                    b59Var3.d();
                }
            } else {
                this.s.setAnimation(this.Y);
                this.s.setContentDescription(oo6.L0(2131754901));
                this.s.setPadding(an.M(2.0f), r12, r12, an.M(2.0f));
            }
        } else {
            b59 b59Var4 = this.d0;
            if (b59Var4 != 0) {
                b59Var4.o(r12, r5);
            }
            this.s.setImageResource(R.drawable.profile_newmsg);
            this.s.setContentDescription(oo6.L0(2131754814));
        }
        this.s.setScaleType(scaleType);
        frameLayout.addView(this.s, hyg.d(60, 60.0f, 53, 0.0f, 0.0f, 16.0f, 0.0f));
        this.s.setOnClickListener(new g59(this, r12));
        k3(r12);
        if (i2 != -1 && obj2 != null) {
            this.s.setTag(Integer.valueOf((int) r12));
            this.s.setScaleX(0.2f);
            this.s.setScaleY(0.2f);
            this.s.setAlpha(0.0f);
        }
        this.a.setOnScrollListener(new k69(this, r5));
        UndoView undoView = new UndoView(context, null, r12, this.D0);
        this.P = undoView;
        frameLayout.addView(undoView, hyg.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        byte b6 = 2;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.n2 = ofFloat;
        ofFloat.addUpdateListener(new h59(this, r12));
        this.n2.setInterpolator(c93Var);
        this.n2.addListener(new s69(this, r12));
        C4();
        c0();
        ls5 ls5Var = new ls5(getContext(), 3);
        ls5Var.r(r5);
        ls5Var.h = an.M(310.0f);
        ls5Var.d = 2300L;
        ls5Var.a0 = r5;
        ls5Var.e = r5;
        ls5Var.o(11.0f, 6.0f, 11.0f, 7.0f);
        ls5Var.y0 = an.M(4.0f);
        this.a0 = ls5Var;
        ls5Var.setPadding(an.M(8.0f), r12, an.M(8.0f), r12);
        this.a0.l(getBaseSimpleGlass().c, null);
        frameLayout.addView(this.a0, hyg.e(-1, q28.f2, 55));
        this.R.setForwardRestrictedHint(this.a0);
        u69 u69Var = new u69(this, (ViewGroup) getParentActivity().getWindow().getDecorView(), frameLayout);
        this.h5 = u69Var;
        u69Var.E = new zk8(this, (byte) 7);
        this.r0.setPinchToZoomHelper(this.h5);
        this.B0.setAlpha(r12);
        this.C0.setColor(getThemedColor(fqd.c6));
        H4();
        v69 v69Var = new v69(r12, context, this);
        this.X = v69Var;
        int i6 = fqd.X5;
        v69Var.setForeground(new ColorDrawable(fr2.p(getThemedColor(i6), 100)));
        this.X.setFocusable((boolean) r12);
        this.X.setImportantForAccessibility(2);
        this.X.setOnClickListener(new g59(this, r5));
        this.X.setVisibility(8);
        this.X.setFitsSystemWindows(r5);
        this.B5.addView(this.X, hyg.c(-1.0f, -1));
        a2();
        if (this.v1) {
            i3 = 87;
            this.B5.addView(this.H5, hyg.e(-1, 60, 87));
        } else {
            i3 = 87;
        }
        b59 b59Var5 = this.d0;
        if (b59Var5 != null && b59Var5.k()) {
            this.S0 = new ImageView(context);
            this.S0.setScaleType(scaleType);
            this.S0.setImageResource(R.drawable.call);
            this.S0.setVisibility(8);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(an.M(48.0f), org.telegram.ui.ActionBar.a.getCurrentActionBarHeight());
            layoutParams.topMargin = this.actionBar.getOccupyStatusBar() ? an.m : r12;
            layoutParams.setMarginEnd(layoutParams.width);
            layoutParams.gravity = 8388613;
            frameLayout.addView(this.S0, layoutParams);
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.N5 = frameLayout2;
        hrd.h(i6, this.D0, frameLayout2);
        View view = new View(context);
        hrd.h(fqd.X6, this.D0, view);
        this.N5.addView(view, hyg.d(-1, 1.0f / an.p, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.O5 = new y71(context, this.D0);
        this.O5.h(oo6.L0(2131745508), r12);
        this.N5.addView(this.O5, hyg.d(-1, 48.0f, q28.D1, 10.0f, (1.0f / an.p) + 10.0f, 10.0f, 10.0f));
        this.O5.setOnClickListener(new g59(this, b6));
        this.N5.setVisibility(8);
        this.N5.setTranslationY(an.M(69.0f));
        this.B5.addView(this.N5, hyg.e(-1, -2, i3));
        this.h7 = new vi0(this, gmeVar, (byte) 8);
        Y3();
        View view2 = this.fragmentView;
        c59 c59Var = new c59(this, (byte) 3);
        WeakHashMap weakHashMap = dme.a;
        vle.i(view2, c59Var);
        return this.fragmentView;
    }

    @Override // jza
    public final pn9 d() {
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
        ofFloat.addUpdateListener(new h59(this, (byte) 3));
        this.E6.playTogether(arrayList);
        this.E6.setDuration(z ? 150L : 220L);
        if (!z) {
            this.E6.addListener(new s69(this, (byte) 6));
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
            if (this.r2 || an.S1()) {
                this.a.setPadding(0, r2(), 0, 0);
                this.n2.cancel();
                float[] fArr = this.q2;
                fArr[0] = 1.0f;
                fArr[1] = 0.0f;
                L3(1.0f);
                this.T1 = r2();
            } else {
                int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? an.m : 0);
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.a.getMeasuredWidth(), TLObject.FLAG_30);
                int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(this.a.getMeasuredHeight(), 0);
                int i = 0;
                int i2 = 0;
                while (true) {
                    c89 c89Var = this.d;
                    if (i >= c89Var.e.R2) {
                        break;
                    }
                    qo9 a = c89Var.a(null, c89Var.d(i));
                    View view = a.a;
                    this.d.t(a, i);
                    view.measure(makeMeasureSpec, makeMeasureSpec2);
                    i2 += view.getMeasuredHeight();
                    i++;
                }
                int max = Math.max(0, this.fragmentView.getMeasuredHeight() - ((r2() + i2) + currentActionBarHeight));
                d69 d69Var = this.a;
                d69Var.setPadding(0, d69Var.getPaddingTop(), 0, max);
            }
        }
        this.P.m(this.l1, user, 8);
    }

    public final void d4() {
        if (!this.t2) {
            q69 q69Var = this.r;
            if (q69Var != null) {
                Object tag = q69Var.getTag();
                boolean z = tag instanceof Integer;
                q69 q69Var2 = this.r;
                if (z) {
                    q69Var2.setTextColor(N1(fqd.u0(((Integer) tag).intValue(), this.D0), Boolean.valueOf(this.N0[0])));
                } else {
                    q69Var2.setTextColor(N1(fqd.u0(fqd.v8, this.D0), Boolean.TRUE));
                }
            }
            Drawable drawable = this.x;
            if (drawable != null) {
                drawable.setColorFilter(this.B6 != null ? -1 : fqd.u0(fqd.ad, this.D0), PorterDuff.Mode.MULTIPLY);
            }
            vaa vaaVar = this.O;
            if (vaaVar != null) {
                vaaVar.b(fqd.u0(fqd.b8, this.D0));
            }
            cv1 cv1Var = this.f;
            if (cv1Var != null) {
                cv1Var.setTextColor(fqd.u0(fqd.ei, this.D0));
            }
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null) {
                aVar.L(this.B6 == null ? fqd.u0(fqd.p8, this.D0) : -1, false);
                this.actionBar.K(this.B6 != null ? 553648127 : fqd.u0(fqd.Z7, this.D0), false);
            }
        }
        j4();
        J4();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatParticipant chatParticipant;
        c89 c89Var;
        ww5 ww5Var;
        TLRPC.ChatFull chatFull;
        TLRPC.User b2;
        TLRPC.ChatFull chatFull2;
        TLRPC.ChatFull chatFull3;
        TLRPC.Chat chat;
        d69 d69Var;
        d69 d69Var2;
        zm9 zm9Var;
        byte b = 21;
        if (i == q28.K5 || i == q28.v3) {
            if (xg2.R(wp7.w1(this.currentAccount).O0(Long.valueOf(this.i1)))) {
                getMessagesController().S1().j(a(), new wo0(b), false, this.D0);
                return;
            }
            return;
        }
        int i3 = 0;
        r8 = false;
        boolean z = false;
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i4 = wp7.A5;
            Object[] objArr2 = ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0 && (intValue & TLObject.FLAG_19) == 0) ? false : true;
            if (this.h1 != 0) {
                if (objArr2 != false) {
                    B4(true);
                }
                if ((intValue & 1024) == 0 || (d69Var2 = this.a) == null || (zm9Var = (zm9) d69Var2.O(this.K3, false)) == null) {
                    return;
                }
                this.d.t(zm9Var, this.K3);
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
                if (!objArr2 == true || (d69Var = this.a) == null) {
                    return;
                }
                int childCount = d69Var.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt = this.a.getChildAt(i6);
                    if (childAt instanceof xde) {
                        ((xde) childAt).i(intValue);
                    }
                }
                return;
            }
            return;
        }
        if (i == q28.i1) {
            Long l = (Long) objArr[0];
            if (this.y2 == null || (chat = this.I2) == null || chat.id != l.longValue()) {
                return;
            }
            this.y2.online_count = ((Integer) objArr[1]).intValue();
            z4(true);
            B4(false);
            return;
        }
        if (i == q28.N || i == q28.d1) {
            Y1(true);
            return;
        }
        if (i == q28.c0) {
            if (this.m1) {
                an.h3(new s39(this, objArr, (byte) 10));
                return;
            }
            return;
        }
        if (i == q28.a0) {
            TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) objArr[0];
            TLRPC.EncryptedChat encryptedChat2 = this.H2;
            if (encryptedChat2 == null || encryptedChat.id != encryptedChat2.id) {
                return;
            }
            this.H2 = encryptedChat;
            w4(false, false);
            w94 w94Var = this.b2;
            if (w94Var != null) {
                w94Var.j();
                return;
            }
            return;
        }
        if (i == q28.i0) {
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
        if (i == q28.x2) {
            Long l2 = (Long) objArr[0];
            if (this.I2 != null) {
                long longValue = l2.longValue();
                TLRPC.Chat chat2 = this.I2;
                if (longValue == chat2.id && xg2.w(14, chat2)) {
                    TLRPC.ChatFull P0 = wp7.w1(this.currentAccount).P0(l2.longValue());
                    if (P0 != null) {
                        TLRPC.ChatFull chatFull4 = this.y2;
                        if (chatFull4 != null) {
                            P0.participants = chatFull4.participants;
                        }
                        this.y2 = P0;
                    }
                    b69 b69Var = this.R;
                    if (b69Var != null) {
                        b69Var.setChatInfo(this.y2);
                    }
                    TLRPC.ChatFull chatFull5 = this.y2;
                    if (chatFull5 != null) {
                        TLRPC.InputGroupCall inputGroupCall = chatFull5.call;
                        boolean z4 = this.s1;
                        if (inputGroupCall != null ? z4 : !z4) {
                            Y1(false);
                        }
                    }
                    r69 r69Var = this.y0;
                    if (r69Var != null && (chatFull3 = this.y2) != null) {
                        r69Var.setStories(chatFull3.stories);
                    }
                    sa9 sa9Var = this.z0;
                    if (sa9Var != null) {
                        sa9Var.c();
                    }
                    o69 o69Var = this.i0;
                    if (o69Var != null) {
                        o69Var.setHasStories(j3());
                    }
                    if (l2.longValue() != 0) {
                        boolean z5 = z31.a;
                        r7 = (getMessagesController().U3() || (chatFull2 = this.y2) == null || !chatFull2.stargifts_available) ? false : true;
                        this.W0.Q(38, r7);
                        b59 b59Var = this.d0;
                        if (b59Var != null) {
                            b59Var.o(3, r7);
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
        if (i == q28.V) {
            TLRPC.ChatFull chatFull6 = (TLRPC.ChatFull) objArr[0];
            if (this.h1 != 0 && (b2 = getMessagesController().b2(Long.valueOf(this.h1))) != null && chatFull6.id == b2.linked_community_id) {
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
                p69 p69Var = this.r0;
                if (p69Var != null && !this.t1) {
                    p69Var.setChatInfo(this.y2);
                }
                w4(true, false);
                TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(this.i1));
                if (O0 != null) {
                    this.I2 = O0;
                    Y1(true);
                }
                w94 w94Var2 = this.b2;
                if (w94Var2 != null) {
                    w94Var2.j();
                }
                if (this.I2.megagroup && (objArr3 != false || !booleanValue)) {
                    n2(true);
                }
                f4();
                H4();
                r69 r69Var2 = this.y0;
                if (r69Var2 != null && (chatFull = this.y2) != null) {
                    r69Var2.setStories(chatFull.stories);
                }
                sa9 sa9Var2 = this.z0;
                if (sa9Var2 != null) {
                    sa9Var2.c();
                }
                o69 o69Var2 = this.i0;
                if (o69Var2 != null) {
                    o69Var2.setHasStories(j3());
                }
                b69 b69Var2 = this.R;
                if (b69Var2 != null) {
                    b69Var2.setChatInfo(this.y2);
                    return;
                }
                return;
            }
            return;
        }
        if (i == q28.s) {
            removeSelfFromStack(true);
            return;
        }
        if (i == q28.u) {
            long longValue2 = ((Long) objArr[0]).longValue();
            boolean booleanValue2 = ((Boolean) objArr[1]).booleanValue();
            if (longValue2 == a() && (ww5Var = this.parentLayout) != null && ww5Var.getFragmentStack().contains(this)) {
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
        if (i == q28.F0) {
            TL_bots.BotInfo botInfo = (TL_bots.BotInfo) objArr[0];
            if (botInfo.user_id == this.h1) {
                this.J2 = botInfo;
                w4(false, false);
                return;
            }
            return;
        }
        byte b3 = 20;
        if (i == q28.G0) {
            if (((Long) objArr[0]).longValue() == this.h1) {
                TLRPC.UserFull userFull = (TLRPC.UserFull) objArr[1];
                this.z2 = userFull;
                tdb tdbVar = this.W;
                if (tdbVar != null) {
                    tdbVar.set(userFull.stars_rating);
                }
                r69 r69Var3 = this.y0;
                if (r69Var3 != null) {
                    r69Var3.setStories(this.z2.stories);
                }
                sa9 sa9Var3 = this.z0;
                if (sa9Var3 != null) {
                    sa9Var3.c();
                }
                o69 o69Var3 = this.i0;
                if (o69Var3 != null) {
                    o69Var3.setHasStories(j3());
                }
                b69 b69Var3 = this.R;
                if (b69Var3 != null) {
                    b69Var3.setUserInfo(this.z2);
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
                    b69 b69Var4 = this.R;
                    if (b69Var4 != null) {
                        b69Var4.setCommonGroupsCount(this.z2.common_chats_count);
                        c0();
                        l0b l0bVar = this.U;
                        if (l0bVar == null || l0bVar.H) {
                            resumeDelayedFragmentAnimation();
                            k3(true);
                        }
                    }
                }
                f4();
                H4();
                if (this.A2 == null && !N2()) {
                    b99 b99Var = new b99(this.currentAccount);
                    this.A2 = b99Var;
                    xi6 xi6Var = new xi6(this, (byte) 19);
                    if (b99Var.c) {
                        xi6Var.run();
                    } else {
                        b99Var.h.add(xi6Var);
                    }
                    this.A2.b(this.z2);
                }
                if (!N2()) {
                    s89 s89Var = this.C2;
                    s89 c = s89.c(this.currentAccount, this.z2, s89Var);
                    this.C2 = c;
                    this.B2 = c != s89Var;
                    if (c != null) {
                        xi6 xi6Var2 = new xi6(this, b3);
                        if (c.b) {
                            xi6Var2.run();
                        } else {
                            c.h.add(xi6Var2);
                        }
                    }
                }
                if (this.W0 != null) {
                    boolean H2 = H2();
                    v3b v3bVar = this.W0;
                    if (H2) {
                        v3bVar.S(44);
                    } else {
                        v3bVar.u(44);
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
        if (i == q28.m0) {
            return;
        }
        if (i == 1) {
            if (((Boolean) objArr[2]).booleanValue() || a() != ((Long) objArr[0]).longValue()) {
                return;
            }
            ArrayList arrayList = (ArrayList) objArr[1];
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                hh7 hh7Var = (hh7) arrayList.get(i7);
                if (this.H2 != null) {
                    TLRPC.MessageAction messageAction = hh7Var.k.action;
                    if ((messageAction instanceof TLRPC.TL_messageEncryptedAction) && (messageAction.encryptedAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL) && (c89Var = this.d) != null) {
                        c89Var.f();
                    }
                }
            }
            return;
        }
        if (i == q28.r4) {
            d69 d69Var3 = this.a;
            if (d69Var3 != null) {
                d69Var3.n1();
                return;
            }
            return;
        }
        if (i == q28.G4) {
            w4(false, false);
            return;
        }
        if (i == q28.u1) {
            int i8 = this.g3;
            int i9 = this.e3;
            int i10 = this.c3;
            C4();
            c89 c89Var2 = this.d;
            if (c89Var2 != null) {
                if (i8 == this.g3 && i9 == this.e3 && i10 == this.c3) {
                    return;
                }
                c89Var2.f();
                return;
            }
            return;
        }
        if (i == q28.z5) {
            if (this.t1) {
                B4(false);
                return;
            }
            return;
        }
        if (i == q28.F1) {
            n89 n89Var = this.e;
            if (n89Var != null) {
                n89Var.c = n89.I(this);
                this.e.w.clear();
                this.e.K();
                n89 n89Var2 = this.e;
                n89Var2.J(n89Var2.H);
                return;
            }
            return;
        }
        if (i == q28.e0) {
            B4(false);
            return;
        }
        if (i == q28.E5 || i == q28.O5) {
            o69 o69Var4 = this.i0;
            if (o69Var4 != null) {
                o69Var4.setHasStories(j3());
                this.i0.setRoundRadiusForExpand((int) an.V1(C2(), 0.0f, this.o2));
            }
            r69 r69Var4 = this.y0;
            if (r69Var4 != null) {
                TLRPC.UserFull userFull3 = this.z2;
                if (userFull3 != null) {
                    r69Var4.setStories(userFull3.stories);
                    return;
                }
                TLRPC.ChatFull chatFull8 = this.y2;
                if (chatFull8 != null) {
                    r69Var4.setStories(chatFull8.stories);
                    return;
                }
                return;
            }
            return;
        }
        if (i == q28.o3) {
            v3b v3bVar2 = this.W0;
            if (v3bVar2 != null) {
                TL_account.RequirementToContact T2 = getMessagesController().T2(this.h1);
                if (T2 != null && !(T2 instanceof TL_account.requirementToContactEmpty)) {
                    r7 = false;
                }
                v3bVar2.Q(20, r7);
            }
            i4();
            return;
        }
        if (i == q28.o5) {
            i4();
            return;
        }
        if (i == q28.E3) {
            w4(false, false);
            return;
        }
        if (i == q28.I3) {
            w4(false, false);
            return;
        }
        if (i == q28.g4) {
            if (J2()) {
                w4(false, false);
                return;
            }
            return;
        }
        if (i == q28.J3) {
            w4(false, false);
            return;
        }
        if (i == q28.A1) {
            if (a() == ((Long) objArr[0]).longValue()) {
                ww5 ww5Var2 = this.parentLayout;
                if (ww5Var2 == null || ww5Var2.getLastFragment() != this) {
                    removeSelfFromStack();
                    return;
                } else {
                    finishFragment();
                    return;
                }
            }
            return;
        }
        if (i == q28.l3) {
            long longValue3 = ((Long) objArr[0]).longValue();
            if (this.V4 >= 0 || longValue3 != a()) {
                return;
            }
            C4();
            c0();
            c89 c89Var3 = this.d;
            if (c89Var3 != null) {
                c89Var3.f();
                return;
            }
            return;
        }
        if (i == q28.M3) {
            if (((Long) objArr[0]).longValue() != a() || N2()) {
                return;
            }
            if (this.V4 >= 0) {
                b69 b69Var5 = this.R;
                if (b69Var5 != null) {
                    b69Var5.S1(true);
                    return;
                }
                return;
            }
            C4();
            c0();
            c89 c89Var4 = this.d;
            if (c89Var4 != null) {
                c89Var4.f();
            }
            an.h3(new xi6(this, b));
            return;
        }
        if (i == q28.c4) {
            if (((Long) objArr[0]).longValue() != a() || this.h1 <= 0) {
                return;
            }
            TLRPC.UserFull c2 = getMessagesController().c2(this.h1);
            if (c2 != null) {
                this.z2 = c2;
            }
            C4();
            c0();
            d69 d69Var4 = this.a;
            if (d69Var4 != null && d69Var4.g0()) {
                this.a.post(new xi6(this, (byte) 22));
                return;
            }
            c89 c89Var5 = this.d;
            if (c89Var5 != null) {
                c89Var5.f();
                return;
            }
            return;
        }
        if (i != q28.d4) {
            return;
        }
        long longValue4 = ((Long) objArr[0]).longValue();
        long longValue5 = ((Long) objArr[1]).longValue();
        TLRPC.Chat chat4 = this.I2;
        if (chat4 == null || chat4.id != longValue4) {
            return;
        }
        String str = (String) objArr[2];
        dv6 dv6Var = this.F1;
        if (dv6Var != null && (chatParticipant = (TLRPC.ChatParticipant) dv6Var.f(longValue5)) != null) {
            chatParticipant.setRank(longValue5, str);
        }
        TLRPC.ChannelParticipant channelParticipant = this.K2;
        if (channelParticipant != null && channelParticipant.user_id == longValue5) {
            channelParticipant.rank = str;
        }
        while (true) {
            ArrayList arrayList2 = this.c5;
            if (i3 >= arrayList2.size()) {
                an.a4(this.a);
                return;
            } else {
                ((TLRPC.ChatParticipant) arrayList2.get(i3)).setRank(longValue5, str);
                i3++;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void dismissCurrentDialog() {
        c06 c06Var = this.u0;
        if (c06Var == null || !c06Var.f(this.visibleDialog)) {
            super.dismissCurrentDialog();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean dismissDialogOnPause(Dialog dialog) {
        c06 c06Var = this.u0;
        return (c06Var == null || dialog != c06Var.c) && super.dismissDialogOnPause(dialog);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override // jza
    public final TLRPC.Chat e() {
        return this.I2;
    }

    public final void e2(int i, View view) {
        w66 K = w66.K(this, view);
        K.Z(this.a.c1(view, false));
        K.w = false;
        K.l(R.drawable.msg_copy, oo6.M0(2131751690, null), new xi6(this, (byte) 5), this.z2 != null);
        K.b(R.drawable.msg_edit, oo6.M0(2131751258, null), new xi6(this, (byte) 6), false);
        K.b(R.drawable.msg_delete, oo6.M0(2131745885, null), new jr7((Object) this, i, (byte) 11), true);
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
        r69 r69Var = this.y0;
        if (r69Var != null) {
            r69Var.setAlpha(f2);
        }
        this.f.setAlpha(f2);
        this.r.setAlpha(this.j6 ? 0.0f : f2);
        this.X0.getSearchField().setAlpha(f3);
        if (z && this.Y1 < 0.7f) {
            v3b v3bVar = this.X0;
            if (v3bVar.J.getWidth() != 0 && !v3bVar.e.isFocused()) {
                v3bVar.e.requestFocus();
                an.J3(v3bVar.e);
            }
        }
        this.X0.getSearchContainer().setVisibility(this.Y1 < 0.5f ? 0 : 8);
        int i = this.Y1 > 0.5f ? 0 : 8;
        v3b v3bVar2 = this.W0;
        if (v3bVar2 != null) {
            v3bVar2.setVisibility(i);
            this.W0.setAlpha(f2);
        }
        this.X0.setVisibility(i);
        this.actionBar.G(this.Y1 < 0.5f);
        v3b v3bVar3 = this.W0;
        if (v3bVar3 != null) {
            v3bVar3.setAlpha(f2);
        }
        this.X0.setAlpha(f2);
        this.g1.invalidate();
        this.fragmentView.invalidate();
    }

    public final void e4() {
        ye6 ye6Var;
        if (this.d0 == null || this.r == null) {
            return;
        }
        int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? an.m : 0);
        b59 b59Var = this.d0;
        boolean z = this.J1;
        b59Var.e = z;
        if (z && this.M1 == 2 && (ye6Var = this.b0) != null) {
            this.d0.f = this.b0.getY() + (this.b0.getScaleY() * ye6Var.getHeight());
            this.d0.setAlpha(this.W1);
            b59 b59Var2 = this.d0;
            float measuredWidth = this.a.getMeasuredWidth();
            b59Var2.x = an.M(74.0f);
            b59Var2.setTranslationY(measuredWidth);
            b59Var2.invalidate();
        } else {
            b59Var.f = -1.0f;
            float f = currentActionBarHeight;
            float M = (this.T1 + f) - an.M((this.T4 || this.U4) ? 25.0f : 0.0f);
            float min = Math.min(an.M(74.0f), M - f);
            b59 b59Var3 = this.d0;
            b59Var3.x = min;
            b59Var3.setTranslationY(M - min);
            b59Var3.invalidate();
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

    @Override // jza
    public final boolean f0() {
        return this.D1;
    }

    public final boolean f2(final int i, View view) {
        TLRPC.User f;
        String str;
        TLRPC.TL_businessLocation tL_businessLocation;
        final byte b = 0;
        if (this.v1 && (f = getUserConfig().f()) != null) {
            final TLRPC.UserFull userFull = this.z2;
            if (userFull == null) {
                userFull = getMessagesController().c2(f.id);
            }
            if (userFull != null) {
                String M0 = oo6.M0(2131751690, null);
                String M02 = oo6.M0(2131743643, null);
                if (i == this.O3 || i == this.N3 || i == this.a3) {
                    str = userFull.about;
                    if (i == this.a3) {
                        M02 = oo6.M0(2131753675, null);
                    }
                } else if (i == this.S3) {
                    str = j98.s0(this.currentAccount, f, userFull.business_work_hours);
                    M0 = oo6.M0(2131746229, null);
                    M02 = oo6.M0(2131752704, null);
                } else if (i == this.T3) {
                    str = userFull.business_location.address;
                    M0 = oo6.M0(2131746224, null);
                    M02 = oo6.M0(2131752636, null);
                } else if (i == this.P3) {
                    str = nee.p(f);
                    if (str != null) {
                        str = "@".concat(str);
                    }
                    M0 = oo6.M0(2131746242, null);
                    M02 = oo6.M0(2131743114, null);
                } else if (i == this.K3) {
                    str = f.phone;
                    M02 = oo6.M0(2131746860, null);
                } else if (i == this.Y2) {
                    str = UserInfoActivity.l0(this.z2.birthday);
                    M02 = oo6.M0(2131753670, null);
                } else {
                    str = null;
                }
                w66 K = w66.K(this, view);
                K.Z(this.a.c1(view, false));
                K.w = false;
                K.i = (byte) 3;
                if (i == this.T3 && (tL_businessLocation = userFull.business_location) != null) {
                    if (tL_businessLocation.geo_point != null) {
                        K.b(R.drawable.msg_view_file, oo6.M0(2131746220, null), new xi6(this, (byte) 8), false);
                    }
                    K.b(R.drawable.msg_map, oo6.M0(2131746222, null), new xi6(this, (byte) 10), false);
                }
                if (str != null) {
                    K.b(R.drawable.msg_copy, M0, new h98((Object) this, (Object) str, (Object) M02, (byte) 23), false);
                }
                final byte b2 = 1;
                if (i == this.S3) {
                    K.b(R.drawable.msg_edit, oo6.M0(2131746228, null), new xi6(this, (byte) 11), false);
                    K.b(R.drawable.msg_delete, oo6.M0(2131746227, null), new Runnable(this) { // from class: j59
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
                                    String M03 = oo6.M0(2131752705, null);
                                    df dfVar = alertDialog$Builder.a;
                                    dfVar.V = M03;
                                    dfVar.X = oo6.M0(2131752706, null);
                                    final byte b4 = 0;
                                    alertDialog$Builder.j(oo6.M0(2131745885, null), new ve() { // from class: k59
                                        @Override // ve
                                        public final void o(df dfVar2, int i3) {
                                            byte b5 = b4;
                                            int i4 = i2;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b5) {
                                                case 0:
                                                    RectF rectF2 = ProfileActivity.o7;
                                                    qtc qtcVar = new qtc();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(qtcVar, new n59(profileActivity2, (byte) 0));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().q2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF3 = ProfileActivity.o7;
                                                    ptc ptcVar = new ptc();
                                                    userFull3.business_location = null;
                                                    userFull3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(ptcVar, new n59(profileActivity2, (byte) 1));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().q2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                                    profileActivity.showDialog(dfVar);
                                    break;
                                default:
                                    RectF rectF2 = ProfileActivity.o7;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = oo6.M0(2131752637, null);
                                    df dfVar2 = alertDialog$Builder2.a;
                                    dfVar2.V = M04;
                                    dfVar2.X = oo6.M0(2131752638, null);
                                    final byte b5 = 1;
                                    alertDialog$Builder2.j(oo6.M0(2131745885, null), new ve() { // from class: k59
                                        @Override // ve
                                        public final void o(df dfVar22, int i3) {
                                            byte b52 = b5;
                                            int i4 = i2;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b52) {
                                                case 0:
                                                    RectF rectF22 = ProfileActivity.o7;
                                                    qtc qtcVar = new qtc();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(qtcVar, new n59(profileActivity2, (byte) 0));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().q2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF3 = ProfileActivity.o7;
                                                    ptc ptcVar = new ptc();
                                                    userFull3.business_location = null;
                                                    userFull3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(ptcVar, new n59(profileActivity2, (byte) 1));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().q2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(oo6.M0(2131752532, null), null);
                                    profileActivity.showDialog(dfVar2);
                                    break;
                            }
                        }
                    }, true);
                } else if (i == this.T3) {
                    K.b(R.drawable.msg_edit, oo6.M0(2131746223, null), new xi6(this, (byte) 12), false);
                    K.b(R.drawable.msg_delete, oo6.M0(2131746221, null), new Runnable(this) { // from class: j59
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
                                    String M03 = oo6.M0(2131752705, null);
                                    df dfVar = alertDialog$Builder.a;
                                    dfVar.V = M03;
                                    dfVar.X = oo6.M0(2131752706, null);
                                    final byte b4 = 0;
                                    alertDialog$Builder.j(oo6.M0(2131745885, null), new ve() { // from class: k59
                                        @Override // ve
                                        public final void o(df dfVar22, int i3) {
                                            byte b52 = b4;
                                            int i4 = i2;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b52) {
                                                case 0:
                                                    RectF rectF22 = ProfileActivity.o7;
                                                    qtc qtcVar = new qtc();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(qtcVar, new n59(profileActivity2, (byte) 0));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().q2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF3 = ProfileActivity.o7;
                                                    ptc ptcVar = new ptc();
                                                    userFull3.business_location = null;
                                                    userFull3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(ptcVar, new n59(profileActivity2, (byte) 1));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().q2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                                    profileActivity.showDialog(dfVar);
                                    break;
                                default:
                                    RectF rectF2 = ProfileActivity.o7;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = oo6.M0(2131752637, null);
                                    df dfVar2 = alertDialog$Builder2.a;
                                    dfVar2.V = M04;
                                    dfVar2.X = oo6.M0(2131752638, null);
                                    final byte b5 = 1;
                                    alertDialog$Builder2.j(oo6.M0(2131745885, null), new ve() { // from class: k59
                                        @Override // ve
                                        public final void o(df dfVar22, int i3) {
                                            byte b52 = b5;
                                            int i4 = i2;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b52) {
                                                case 0:
                                                    RectF rectF22 = ProfileActivity.o7;
                                                    qtc qtcVar = new qtc();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(qtcVar, new n59(profileActivity2, (byte) 0));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().q2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF3 = ProfileActivity.o7;
                                                    ptc ptcVar = new ptc();
                                                    userFull3.business_location = null;
                                                    userFull3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(ptcVar, new n59(profileActivity2, (byte) 1));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().q2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(oo6.M0(2131752532, null), null);
                                    profileActivity.showDialog(dfVar2);
                                    break;
                            }
                        }
                    }, true);
                } else if (i == this.P3) {
                    K.b(R.drawable.msg_edit, oo6.M0(2131746184, null), new xi6(this, (byte) 13), false);
                } else if (i == this.O3 || i == this.N3 || i == this.a3) {
                    K.b(R.drawable.msg_edit, oo6.M0(2131746241, null), new xi6(this, (byte) 14), false);
                } else if (i == this.K3) {
                    K.b(R.drawable.menu_storage_path, oo6.M0(2131746210, null), new xi6(this, (byte) 15), false);
                } else if (i == this.Y2) {
                    K.b(R.drawable.msg_edit, oo6.M0(2131746289, null), new Runnable(this) { // from class: i59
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
                                    profileActivity.showDialog((d01) dl.l(profileActivity.getParentActivity(), oo6.M0(2131751161, null), oo6.M0(2131751166, null), userFull2.birthday, new de5(profileActivity, userFull2, (byte) 25), new xi6(profileActivity, (byte) 16), false, false, profileActivity.D0).b);
                                    break;
                                case 1:
                                    RectF rectF2 = ProfileActivity.o7;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M03 = oo6.M0(2131753671, null);
                                    df dfVar = alertDialog$Builder.a;
                                    dfVar.V = M03;
                                    dfVar.X = oo6.M0(2131753672, null);
                                    final byte b4 = 1;
                                    alertDialog$Builder.j(oo6.M0(2131745885, null), new ve() { // from class: l59
                                        @Override // ve
                                        public final void o(df dfVar2, int i2) {
                                            byte b5 = b4;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b5) {
                                                case 0:
                                                    RectF rectF3 = ProfileActivity.o7;
                                                    wtc wtcVar = new wtc();
                                                    wtcVar.channel = new TLRPC.TL_inputChannelEmpty();
                                                    userFull3.personal_channel_id = 0L;
                                                    userFull3.personal_channel_message = 0;
                                                    userFull3.flags2 &= -65;
                                                    profileActivity2.getConnectionsManager().sendRequest(wtcVar, new n59(profileActivity2, (byte) 2));
                                                    profileActivity2.w4(false, false);
                                                    profileActivity2.getMessagesStorage().q2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.o7;
                                                    ltc ltcVar = new ltc();
                                                    userFull3.birthday = null;
                                                    userFull3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().n2();
                                                    profileActivity2.getConnectionsManager().sendRequest(ltcVar, new n59(profileActivity2, (byte) 3));
                                                    profileActivity2.w4(false, false);
                                                    profileActivity2.getMessagesStorage().q2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                                    profileActivity.showDialog(dfVar);
                                    break;
                                default:
                                    RectF rectF3 = ProfileActivity.o7;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = oo6.M0(2131746246, null);
                                    df dfVar2 = alertDialog$Builder2.a;
                                    dfVar2.V = M04;
                                    dfVar2.X = oo6.M0(2131746247, null);
                                    final byte b5 = 0;
                                    alertDialog$Builder2.j(oo6.M0(2131745885, null), new ve() { // from class: l59
                                        @Override // ve
                                        public final void o(df dfVar22, int i2) {
                                            byte b52 = b5;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b52) {
                                                case 0:
                                                    RectF rectF32 = ProfileActivity.o7;
                                                    wtc wtcVar = new wtc();
                                                    wtcVar.channel = new TLRPC.TL_inputChannelEmpty();
                                                    userFull3.personal_channel_id = 0L;
                                                    userFull3.personal_channel_message = 0;
                                                    userFull3.flags2 &= -65;
                                                    profileActivity2.getConnectionsManager().sendRequest(wtcVar, new n59(profileActivity2, (byte) 2));
                                                    profileActivity2.w4(false, false);
                                                    profileActivity2.getMessagesStorage().q2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.o7;
                                                    ltc ltcVar = new ltc();
                                                    userFull3.birthday = null;
                                                    userFull3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().n2();
                                                    profileActivity2.getConnectionsManager().sendRequest(ltcVar, new n59(profileActivity2, (byte) 3));
                                                    profileActivity2.w4(false, false);
                                                    profileActivity2.getMessagesStorage().q2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(oo6.M0(2131752532, null), null);
                                    profileActivity.showDialog(dfVar2);
                                    break;
                            }
                        }
                    }, false);
                    K.b(R.drawable.msg_delete, oo6.M0(2131745885, null), new Runnable(this) { // from class: i59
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
                                    profileActivity.showDialog((d01) dl.l(profileActivity.getParentActivity(), oo6.M0(2131751161, null), oo6.M0(2131751166, null), userFull2.birthday, new de5(profileActivity, userFull2, (byte) 25), new xi6(profileActivity, (byte) 16), false, false, profileActivity.D0).b);
                                    break;
                                case 1:
                                    RectF rectF2 = ProfileActivity.o7;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M03 = oo6.M0(2131753671, null);
                                    df dfVar = alertDialog$Builder.a;
                                    dfVar.V = M03;
                                    dfVar.X = oo6.M0(2131753672, null);
                                    final byte b4 = 1;
                                    alertDialog$Builder.j(oo6.M0(2131745885, null), new ve() { // from class: l59
                                        @Override // ve
                                        public final void o(df dfVar22, int i2) {
                                            byte b52 = b4;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b52) {
                                                case 0:
                                                    RectF rectF32 = ProfileActivity.o7;
                                                    wtc wtcVar = new wtc();
                                                    wtcVar.channel = new TLRPC.TL_inputChannelEmpty();
                                                    userFull3.personal_channel_id = 0L;
                                                    userFull3.personal_channel_message = 0;
                                                    userFull3.flags2 &= -65;
                                                    profileActivity2.getConnectionsManager().sendRequest(wtcVar, new n59(profileActivity2, (byte) 2));
                                                    profileActivity2.w4(false, false);
                                                    profileActivity2.getMessagesStorage().q2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.o7;
                                                    ltc ltcVar = new ltc();
                                                    userFull3.birthday = null;
                                                    userFull3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().n2();
                                                    profileActivity2.getConnectionsManager().sendRequest(ltcVar, new n59(profileActivity2, (byte) 3));
                                                    profileActivity2.w4(false, false);
                                                    profileActivity2.getMessagesStorage().q2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                                    profileActivity.showDialog(dfVar);
                                    break;
                                default:
                                    RectF rectF3 = ProfileActivity.o7;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = oo6.M0(2131746246, null);
                                    df dfVar2 = alertDialog$Builder2.a;
                                    dfVar2.V = M04;
                                    dfVar2.X = oo6.M0(2131746247, null);
                                    final byte b5 = 0;
                                    alertDialog$Builder2.j(oo6.M0(2131745885, null), new ve() { // from class: l59
                                        @Override // ve
                                        public final void o(df dfVar22, int i2) {
                                            byte b52 = b5;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b52) {
                                                case 0:
                                                    RectF rectF32 = ProfileActivity.o7;
                                                    wtc wtcVar = new wtc();
                                                    wtcVar.channel = new TLRPC.TL_inputChannelEmpty();
                                                    userFull3.personal_channel_id = 0L;
                                                    userFull3.personal_channel_message = 0;
                                                    userFull3.flags2 &= -65;
                                                    profileActivity2.getConnectionsManager().sendRequest(wtcVar, new n59(profileActivity2, (byte) 2));
                                                    profileActivity2.w4(false, false);
                                                    profileActivity2.getMessagesStorage().q2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.o7;
                                                    ltc ltcVar = new ltc();
                                                    userFull3.birthday = null;
                                                    userFull3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().n2();
                                                    profileActivity2.getConnectionsManager().sendRequest(ltcVar, new n59(profileActivity2, (byte) 3));
                                                    profileActivity2.w4(false, false);
                                                    profileActivity2.getMessagesStorage().q2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(oo6.M0(2131752532, null), null);
                                    profileActivity.showDialog(dfVar2);
                                    break;
                            }
                        }
                    }, true);
                } else if (i == this.U2) {
                    TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(userFull.personal_channel_id));
                    if (O0 != null && xg2.K(O0, false) != null) {
                        K.b(R.drawable.msg_copy, oo6.M0(2131746245, null), new s39(this, O0, (byte) 6), false);
                    }
                    K.b(R.drawable.msg_edit, oo6.M0(2131746248, null), new xi6(this, (byte) 9), false);
                    final byte b3 = 2;
                    K.b(R.drawable.msg_delete, oo6.M0(2131745885, null), new Runnable(this) { // from class: i59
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
                                    RectF rectF = ProfileActivity.o7;
                                    profileActivity.showDialog((d01) dl.l(profileActivity.getParentActivity(), oo6.M0(2131751161, null), oo6.M0(2131751166, null), userFull2.birthday, new de5(profileActivity, userFull2, (byte) 25), new xi6(profileActivity, (byte) 16), false, false, profileActivity.D0).b);
                                    break;
                                case 1:
                                    RectF rectF2 = ProfileActivity.o7;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M03 = oo6.M0(2131753671, null);
                                    df dfVar = alertDialog$Builder.a;
                                    dfVar.V = M03;
                                    dfVar.X = oo6.M0(2131753672, null);
                                    final byte b4 = 1;
                                    alertDialog$Builder.j(oo6.M0(2131745885, null), new ve() { // from class: l59
                                        @Override // ve
                                        public final void o(df dfVar22, int i2) {
                                            byte b52 = b4;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b52) {
                                                case 0:
                                                    RectF rectF32 = ProfileActivity.o7;
                                                    wtc wtcVar = new wtc();
                                                    wtcVar.channel = new TLRPC.TL_inputChannelEmpty();
                                                    userFull3.personal_channel_id = 0L;
                                                    userFull3.personal_channel_message = 0;
                                                    userFull3.flags2 &= -65;
                                                    profileActivity2.getConnectionsManager().sendRequest(wtcVar, new n59(profileActivity2, (byte) 2));
                                                    profileActivity2.w4(false, false);
                                                    profileActivity2.getMessagesStorage().q2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.o7;
                                                    ltc ltcVar = new ltc();
                                                    userFull3.birthday = null;
                                                    userFull3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().n2();
                                                    profileActivity2.getConnectionsManager().sendRequest(ltcVar, new n59(profileActivity2, (byte) 3));
                                                    profileActivity2.w4(false, false);
                                                    profileActivity2.getMessagesStorage().q2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                                    profileActivity.showDialog(dfVar);
                                    break;
                                default:
                                    RectF rectF3 = ProfileActivity.o7;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = oo6.M0(2131746246, null);
                                    df dfVar2 = alertDialog$Builder2.a;
                                    dfVar2.V = M04;
                                    dfVar2.X = oo6.M0(2131746247, null);
                                    final byte b5 = 0;
                                    alertDialog$Builder2.j(oo6.M0(2131745885, null), new ve() { // from class: l59
                                        @Override // ve
                                        public final void o(df dfVar22, int i2) {
                                            byte b52 = b5;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b52) {
                                                case 0:
                                                    RectF rectF32 = ProfileActivity.o7;
                                                    wtc wtcVar = new wtc();
                                                    wtcVar.channel = new TLRPC.TL_inputChannelEmpty();
                                                    userFull3.personal_channel_id = 0L;
                                                    userFull3.personal_channel_message = 0;
                                                    userFull3.flags2 &= -65;
                                                    profileActivity2.getConnectionsManager().sendRequest(wtcVar, new n59(profileActivity2, (byte) 2));
                                                    profileActivity2.w4(false, false);
                                                    profileActivity2.getMessagesStorage().q2(userFull3, false);
                                                    break;
                                                default:
                                                    RectF rectF4 = ProfileActivity.o7;
                                                    ltc ltcVar = new ltc();
                                                    userFull3.birthday = null;
                                                    userFull3.flags2 &= -33;
                                                    profileActivity2.getMessagesController().n2();
                                                    profileActivity2.getConnectionsManager().sendRequest(ltcVar, new n59(profileActivity2, (byte) 3));
                                                    profileActivity2.w4(false, false);
                                                    profileActivity2.getMessagesStorage().q2(userFull3, false);
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(oo6.M0(2131752532, null), null);
                                    profileActivity.showDialog(dfVar2);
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
        li7.b(getParentActivity(), this.currentAccount, a(), true, null, new xi6(this, (byte) 23), this.D0);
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

    @Override // b06
    public final boolean g() {
        return true;
    }

    public final boolean g2() {
        View view;
        if ((this.M0 || (!an.S1() && !this.r2)) && this.i0.getImageReceiver().D() && !an.E1()) {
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
                d69 d69Var = this.a;
                View I = d69Var.I(view);
                qo9 W = I != null ? d69Var.W(I) : null;
                if (W != null) {
                    Integer num = (Integer) this.c2.get(Integer.valueOf(W.b()));
                    if (num != null) {
                        this.S1 = true;
                        this.a.C0(0, -(((this.a.getPaddingTop() - view.getTop()) - this.actionBar.getMeasuredHeight()) + num.intValue()), c93.h);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void g3(TLRPC.EmojiStatus emojiStatus, TLRPC.User user, cv1 cv1Var) {
        mz5 b;
        String str;
        if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            f31.u(getParentActivity(), "https://" + getMessagesController().S2 + "/nft/" + ((TLRPC.TL_emojiStatusCollectible) emojiStatus).slug);
            return;
        }
        j19 j19Var = new j19(this, this.currentAccount, user, null, null, this.D0);
        cv1Var.getLocationOnScreen(new int[2]);
        j19Var.p2 = cv1Var.m0;
        j19Var.q2 = cv1Var.n0;
        j19Var.t2 = cv1Var.getScaleX();
        j19Var.r2 = cv1Var.getLeft();
        j19Var.s2 = cv1Var.getTop();
        j19Var.u2 = cv1Var;
        Drawable rightDrawable = cv1Var.getRightDrawable();
        nn nnVar = this.J;
        if (rightDrawable == nnVar && nnVar != null) {
            Drawable drawable = nnVar.f[0];
            if (drawable instanceof pn) {
                j19Var.t2 *= 0.98f;
                TLRPC.Document document = ((pn) drawable).e;
                if (document != null) {
                    vg0 vg0Var = new vg0(getParentActivity());
                    czb d = aw3.d(document.thumbs, fqd.g6, 0.2f, false);
                    TLRPC.PhotoSize y = gk4.y(document.thumbs, 90, false, null, false);
                    if ("video/webm".equals(document.mime_type)) {
                        b = mz5.b(document);
                        if (d != null) {
                            d.d = 512;
                            d.e = 512;
                        }
                        str = "160_160_g";
                    } else {
                        if (d != null && hh7.U2(document, false)) {
                            d.d = 512;
                            d.e = 512;
                        }
                        b = mz5.b(document);
                        str = "160_160";
                    }
                    mz5 mz5Var = b;
                    String str2 = str;
                    vg0Var.setLayerNum(7);
                    vg0Var.setRoundRadius(an.M(4.0f));
                    vg0Var.k(mz5Var, str2, mz5.c(y, document), "140_140", d, document);
                    if (((pn) this.J.f[0]).c()) {
                        vg0Var.setColorFilter(new PorterDuffColorFilter(fqd.u0(fqd.p6, this.D0), PorterDuff.Mode.SRC_IN));
                        j19Var.w2 = hh7.m1(document);
                    } else {
                        j19Var.w2 = hh7.m1(document);
                    }
                    j19Var.v2 = vg0Var;
                    j19Var.y2 = true;
                }
            }
        }
        showDialog(j19Var);
    }

    public final void g4() {
        if (this.H5 != null) {
            b69 b69Var = this.R;
            boolean z = ((b69Var == null || !b69Var.isAttachedToWindow()) ? (float) an.M(72.0f) : ((float) an.M(232.0f)) - (((float) this.a.getMeasuredHeight()) - this.R.getY())) <= 0.0f;
            bp0 bp0Var = this.e6;
            bp0Var.a(z, true);
            float f = bp0Var.e;
            this.H5.setTranslationY(an.Y1(f, an.M(60.0f), 0));
            this.H5.setAlpha(f);
            this.H5.setVisibility(f <= 0.0f ? 4 : 0);
            p51 p51Var = p51.x;
            if (p51Var != null) {
                p51Var.l();
            }
        }
    }

    public float getAvatarAnimationProgress() {
        return this.W1;
    }

    @Override // b06
    public final zs8 getCloseIntoObject() {
        return null;
    }

    @Override // b06
    public final String getInitialSearchString() {
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final wn0 getItemOptionsGlassColors() {
        return this.Q5;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final bqd getResourceProvider() {
        return this.D0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        if (this.D0 != null) {
            return null;
        }
        k30 k30Var = new k30(this, (byte) 15);
        ArrayList arrayList = new ArrayList();
        b69 b69Var = this.R;
        if (b69Var != null) {
            arrayList.addAll(b69Var.getThemeDescriptions());
        }
        arrayList.add(new jrd(this.g1, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.U6));
        arrayList.add(new jrd(this.i0, 0, (Class[]) null, (Paint) null, new Drawable[]{this.t0}, (ird) null, fqd.X7));
        arrayList.add(new jrd(this.s, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.fi));
        arrayList.add(new jrd(this.s, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.gi));
        arrayList.add(new jrd(this.s, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.hi));
        arrayList.add(new jrd(this.a, 262144, new Class[]{ymd.class}, new String[]{"textView"}, (Drawable[]) null, (ird) null, fqd.r6));
        arrayList.add(new jrd(this.a, 262144, new Class[]{ymd.class}, new String[]{"textView"}, (Drawable[]) null, (ird) null, fqd.j7));
        arrayList.add(new jrd(this.a, 262144, new Class[]{ymd.class}, new String[]{"textView"}, (Drawable[]) null, (ird) null, fqd.i6));
        arrayList.add(new jrd(this.a, 262144, new Class[]{ymd.class}, new String[]{"textView"}, (Drawable[]) null, (ird) null, fqd.o6));
        arrayList.add(new jrd(this.a, 262144, new Class[]{ymd.class}, new String[]{"imageView"}, (Drawable[]) null, (ird) null, fqd.p6));
        arrayList.add(new jrd(this.a, 0, new Class[]{wta.class}, new String[]{"detailTextView"}, (Drawable[]) null, (ird) null, fqd.t6));
        int i = fqd.Bi;
        arrayList.add(new jrd(this.a, 0, new Class[]{wta.class}, new String[]{"yesButton"}, (Drawable[]) null, (ird) null, i));
        int i2 = fqd.xi;
        arrayList.add(new jrd(this.a, 131072, new Class[]{wta.class}, new String[]{"yesButton"}, (Drawable[]) null, (ird) null, i2));
        int i3 = fqd.zi;
        arrayList.add(new jrd(this.a, 196608, new Class[]{wta.class}, new String[]{"yesButton"}, (Drawable[]) null, (ird) null, i3));
        arrayList.add(new jrd(this.a, 0, new Class[]{wta.class}, new String[]{"noButton"}, (Drawable[]) null, (ird) null, i));
        arrayList.add(new jrd(this.a, 131072, new Class[]{wta.class}, new String[]{"noButton"}, (Drawable[]) null, (ird) null, i2));
        arrayList.add(new jrd(this.a, 196608, new Class[]{wta.class}, new String[]{"noButton"}, (Drawable[]) null, (ird) null, i3));
        arrayList.add(new jrd(this.a, 0, new Class[]{b48.class}, new String[]{"checkBox"}, (Drawable[]) null, (ird) null, fqd.G6));
        arrayList.add(new jrd(this.a, 0, new Class[]{b48.class}, new String[]{"checkBox"}, (Drawable[]) null, (ird) null, fqd.H6));
        arrayList.add(new jrd(this.a, 0, new Class[]{xde.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, k30Var, fqd.h6));
        boolean z = this.j6;
        cv1 cv1Var = this.f;
        Drawable drawable = this.L;
        if (z) {
            arrayList.add(new jrd(cv1Var, 0, (Class[]) null, (Paint) null, new Drawable[]{drawable}, (ird) null, fqd.xj));
            arrayList.add(new jrd(this.f, 0, (Class[]) null, (Paint) null, new Drawable[]{this.y}, (ird) null, fqd.X5));
            return arrayList;
        }
        arrayList.add(new jrd(cv1Var, 0, (Class[]) null, (Paint) null, new Drawable[]{drawable}, (ird) null, fqd.ji));
        arrayList.add(new jrd(this.f, 0, (Class[]) null, (Paint) null, new Drawable[]{this.y}, (ird) null, fqd.ii));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getThemedColor(int i) {
        return fqd.u0(i, this.D0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Drawable getThemedDrawable(String str) {
        bqd bqdVar = this.D0;
        Drawable drawable = bqdVar != null ? bqdVar.getDrawable(str) : null;
        return drawable != null ? drawable : super.getThemedDrawable(str);
    }

    @Override // jza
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
                TLRPC.User b2 = getMessagesController().b2(Long.valueOf(chatParticipant.user_id));
                if (b2 != null) {
                    long j = chatParticipant.user_id;
                    this.E2 = j;
                    boolean z13 = j == getUserConfig().e();
                    if (xg2.T(this.I2)) {
                        channelParticipant = ((TLRPC.TL_chatChannelParticipant) chatParticipant).channelParticipant;
                        String str2 = channelParticipant.rank;
                        boolean z14 = channelParticipant instanceof TLRPC.TL_channelParticipantCreator;
                        z5 = z14 || (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin);
                        z3 = z13;
                        getMessagesController().b2(Long.valueOf(chatParticipant.user_id));
                        z7 = xg2.w(4, this.I2);
                        z8 = xg2.w(25, this.I2) && (!z5 || ((!z14 && channelParticipant.can_edit) || z3));
                        if (z14 || ((channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !channelParticipant.can_edit)) {
                            z7 = false;
                            z8 = false;
                        }
                        if ((z3 || (channelParticipant instanceof TLRPC.TL_channelParticipantSelf)) && xg2.h(this.I2)) {
                            z8 = true;
                        }
                        z6 = xg2.w(2, this.I2) && (!((channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) || z14) || channelParticipant.can_edit);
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
                        z6 = chat2.creator || ((chatParticipant instanceof TLRPC.TL_chatParticipant) && (xg2.w(2, chat2) || chatParticipant.inviter_id == getUserConfig().e()));
                        TLRPC.Chat chat3 = this.I2;
                        z7 = chat3.creator;
                        z8 = (xg2.w(25, chat3) && (!z5 || ((!z16 && chatParticipant.inviter_id == getUserConfig().e()) || z3))) || (z3 && xg2.h(this.I2));
                        chat = this.I2;
                        z9 = chat.creator;
                        str = str3;
                        z10 = z15;
                        z11 = z16;
                        channelParticipant = null;
                    }
                    if (!z3) {
                        z12 = z6;
                    } else if (xg2.h(chat) || (z5 && xg2.w(25, this.I2))) {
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
                    a69 a69Var = new a69(this, channelParticipant2, b2, chatParticipant, z10, str);
                    String str4 = str;
                    boolean z18 = z10;
                    Drawable c1 = view.getParent() instanceof pn9 ? ((pn9) view.getParent()).c1(view, false) : null;
                    w66 K = w66.K(this, view);
                    K.Z(c1);
                    K.w = false;
                    K.l(R.drawable.msg_discussion, oo6.M0(2131745157, null), new d59(this, b2, b), !z3);
                    if (!z3 && (z7 || z8 || z9 || z12)) {
                        K.k();
                    }
                    K.l((z5 || !TextUtils.isEmpty(str4)) ? R.drawable.menu_tag_edit : R.drawable.menu_tag_plus, oo6.M0(z5 ? 2131751225 : TextUtils.isEmpty(str4) ? 2131754393 : 2131751198, null), new ab7(this, b2, str4, z5, z11), z8);
                    K.l(R.drawable.msg_admins, oo6.M0(z18 ? 2131751227 : 2131745103, null), new vo8(a69Var, (byte) 25), z7);
                    K.l(R.drawable.msg_permissions, oo6.M0(2131752483, null), new cs7(this, channelParticipant2, chatParticipant, b2, a69Var, (byte) 12), z9);
                    K.m(R.drawable.msg_remove, new s39(this, chatParticipant, (byte) 3), oo6.M0(2131748697, null), z12, true);
                    K.j0 = q28.T2;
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
        boolean c0 = xg2.c0(this.I2);
        TLRPC.Chat chat = this.I2;
        dl.r(this, false, chat, null, false, c0 || z || (chat != null && chat.creator), z, !c0, new c59(this, (byte) 11));
    }

    public final void h4() {
        ls5 ls5Var = this.W6;
        if (ls5Var != null) {
            ls5Var.q(0.0f, (this.f.getScaleX() * this.f.getRightDrawableX()) + this.f.getX() + (-ls5Var.getPaddingLeft()));
            float W1 = an.W1(this.p2, this.q2);
            this.W6.setTranslationY(((this.f.getY() + (-r2.getPaddingBottom())) - an.M(24.0f)) + an.Y1(W1, an.M(6.0f), -an.M(12.0f)));
            this.W6.i(fr2.f(W1, this.X6, 1342177280));
            boolean z = this.T1 >= ((float) an.M(82.0f));
            Boolean bool = this.Y6;
            if (bool == null || bool.booleanValue() != z) {
                ViewPropertyAnimator animate = this.W6.animate();
                this.Y6 = Boolean.valueOf(z);
                g09.u(animate.alpha(z ? 1.0f : 0.0f), c93.g, 200L);
            }
        }
    }

    public final boolean i2() {
        ww5 ww5Var;
        if (this.M1 == 0 || (ww5Var = this.parentLayout) == null || ww5Var.getFragmentStack() == null || this.parentLayout.getFragmentStack().size() < 2 || !(this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2) instanceof qx1)) {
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
        drawable.setColorFilter(new PorterDuffColorFilter(fqd.u0(fqd.z8, this.D0), PorterDuff.Mode.SRC_IN));
        this.l7 = drawable;
        Drawable drawable2 = getParentActivity().getDrawable(R.drawable.msg_gallery_locked2);
        drawable2.setColorFilter(new PorterDuffColorFilter(fr2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
        this.Y0.setIcon(new uk8(drawable, drawable2, an.M(1.0f), -an.M(1.0f)));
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
            u0 = fqd.u0(fqd.q8, this.D0);
        } else if (this.j6 || this.R5 > 0.5f) {
            u0 = fqd.u0(fqd.X5, this.D0);
        } else {
            mp7 mp7Var = this.B6;
            u0 = mp7Var != null ? mp7Var.d(fqd.I.o()) : fqd.u0(fqd.m8, this.D0);
        }
        return fr2.h(u0) > 0.699999988079071d;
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
        b69 b69Var;
        if (this.z0 != null && motionEvent != null) {
            float[] fArr = this.u6;
            p2(fArr);
        }
        p69 p69Var = this.r0;
        Rect rect = this.P2;
        if (p69Var != null && p69Var.getVisibility() == 0 && this.r0.getRealCount() > 1) {
            this.r0.getHitRect(rect);
            if (motionEvent != null) {
            }
        }
        if (this.V4 != -1 && (b69Var = this.R) != null) {
            if (b69Var.A0()) {
                this.R.getHitRect(rect);
                if (motionEvent == null || rect.contains((int) motionEvent.getX(), ((int) motionEvent.getY()) - this.actionBar.getMeasuredHeight())) {
                    b69 b69Var2 = this.R;
                    return b69Var2.getSelectedTab() == b69Var2.z0.getFirstTabId();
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
        float f = wr1.f(layoutParams.width, this.f2, 0.5f, this.a.getMeasuredWidth() / 2.0f);
        this.d2 = f;
        if (this.J1) {
            f = an.V1(this.y6, f, this.W1);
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

    @Override // iw6
    public final eb5 k() {
        return getBaseSimpleGlass().e();
    }

    public final int k2() {
        if (this.h1 == 0 || this.u0 == null || this.v1) {
            return an.M(74 + ((this.T4 || this.U4) ? 25 : 0));
        }
        return 0;
    }

    public final void k3(boolean z) {
        float f;
        float f2;
        vg0 currentItemView;
        float f3;
        float f4;
        TLRPC.ChatFull chatFull;
        this.glassEngine.g();
        int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? an.m : 0);
        float Q1 = Q1();
        p4();
        d69 d69Var = this.a;
        if (d69Var != null && !this.J1) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) d69Var.getLayoutParams();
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
                this.d0.o(2, (!xg2.T(this.I2) || this.I2.megagroup || (chatFull = this.y2) == null || chatFull.linked_chat_id == 0) ? false : true);
            }
            I4(z);
            float translationY = this.actionBar.getTranslationY() + (uwb.f(Q1, 1.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f, this.actionBar.getOccupyStatusBar() ? an.m : 0) - an.M(21.0f));
            if (this.J1) {
                this.e2 = translationY;
            } else {
                wa9 wa9Var = this.x0;
                if (wa9Var != null) {
                    f4 = -an.M(29.0f);
                    z18 z18Var = wa9Var.n;
                    if (z18Var != null && z18Var.c) {
                        f4 = z18Var.e.centerY();
                    }
                } else {
                    f4 = -an.M(29.0f);
                }
                this.e2 = an.V1(f4, this.actionBar.getTranslationY() + ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? an.m : 0)) - an.M(21.0f)), Q1);
            }
            float f5 = this.J1 ? this.V1 : this.T1;
            float f6 = r2;
            if (f5 > f6 || this.t2) {
                f = 2.0f;
                float y = cz6.y(f5 - f6, (this.a.getMeasuredWidth() - currentActionBarHeight) - s2(), 1.0f, 0.0f);
                this.l2 = y;
                f2 = 18.0f;
                this.f2 = (an.V1(2.2857144f, 3.2857144f, Math.min(1.0f, y * 3.0f)) / 100.0f) * 42.0f;
                this.g2 = 0.0f;
                r69 r69Var = this.y0;
                if (r69Var != null) {
                    r69Var.invalidate();
                }
                sa9 sa9Var = this.z0;
                if (sa9Var != null) {
                    sa9Var.invalidate();
                }
                float min = Math.min(an.O(2000.0f), Math.max(an.O(1100.0f), Math.abs(this.m2))) / an.O(1100.0f);
                k2();
                boolean z2 = this.s2;
                int i = q28.A4;
                float[] fArr = this.q2;
                if (!z2 || (!this.J0 && this.l2 < 0.33f)) {
                    if (this.t2) {
                        this.t2 = false;
                        q28.e().k(i, Boolean.TRUE);
                        u4(true);
                        v3b v3bVar = this.W0;
                        if (v3bVar != null) {
                            v3bVar.u(21);
                            if (this.u0 != null) {
                                this.W0.u(33);
                                this.W0.u(34);
                                this.W0.u(35);
                                this.W0.S(36);
                                this.W0.S(31);
                            }
                        }
                        v3b v3bVar2 = this.X0;
                        if (v3bVar2 != null) {
                            v3bVar2.setEnabled(!this.C1);
                        }
                        this.Q.f(false, min);
                        this.s0.b(min);
                        this.n2.cancel();
                        this.i0.getImageReceiver().x0 = true;
                        this.i0.getImageReceiver().v0(false);
                        float W1 = an.W1(this.p2, fArr);
                        fArr[0] = W1;
                        fArr[1] = 0.0f;
                        this.n2.setInterpolator(c93.j);
                        boolean z3 = this.r2;
                        ValueAnimator valueAnimator = this.n2;
                        if (z3) {
                            valueAnimator.setDuration(0L);
                        } else {
                            valueAnimator.setDuration((long) ((W1 * 250.0f) / min));
                        }
                        this.g1.setBackgroundColor(fqd.u0(fqd.U6, this.D0));
                        if (!this.L0 && (currentItemView = this.r0.getCurrentItemView()) != null) {
                            boolean z4 = currentItemView.getImageReceiver().s() instanceof xge;
                            o69 o69Var = this.i0;
                            if (z4) {
                                o69Var.e0 = false;
                            } else {
                                o69Var.e0 = true;
                                o69Var.setForegroundImageDrawable(currentItemView.getImageReceiver().t());
                            }
                        }
                        this.n2.addListener(new s69(this, (byte) 5));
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
                            v3b v3bVar3 = this.W0;
                            if (K2) {
                                v3bVar3.u(21);
                            } else {
                                v3bVar3.S(21);
                            }
                            if (this.u0 != null) {
                                this.W0.S(36);
                                this.W0.S(34);
                                this.W0.S(35);
                                this.W0.u(33);
                                this.W0.u(31);
                            }
                        }
                        v3b v3bVar4 = this.X0;
                        if (v3bVar4 != null) {
                            v3bVar4.setEnabled(false);
                        }
                        this.t2 = true;
                        q28.e().k(i, Boolean.TRUE);
                        u4(true);
                        this.Q.f(true, min);
                        this.s0.b(min);
                        this.r0.setCreateThumbFromParent(true);
                        this.r0.getAdapter().g();
                        this.n2.cancel();
                        float W12 = an.W1(this.p2, fArr);
                        fArr[0] = W12;
                        fArr[1] = 1.0f;
                        r69 r69Var2 = this.y0;
                        if (r69Var2 == null || r69Var2.x.isEmpty()) {
                            this.n2.setInterpolator(c93.j);
                            this.n2.setDuration((long) (((1.0f - W12) * 250.0f) / min));
                        } else {
                            this.n2.setInterpolator(new eg4((byte) 1));
                            this.n2.setDuration((long) ((((1.0f - W12) * 1.3f) * 250.0f) / min));
                        }
                        this.n2.addListener(new s69(this, (byte) 4));
                        View m = this.c.m(0);
                        if (!this.S1 && m != null) {
                            this.R1 = true;
                            this.a.D0(((m.getTop() - this.a.getMeasuredWidth()) - k2()) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? an.m : 0), (int) this.n2.getDuration(), (Interpolator) this.n2.getInterpolator());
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
                        float M = (this.J1 && this.M1 == 2) ? (-(1.0f - this.W1)) * an.M(50.0f) : 0.0f;
                        this.f.setTranslationX(an.O(18.0f) - this.f.getLeft());
                        this.f.setTranslationY((((f7 - k2()) - an.O(30.0f)) - this.f.getBottom()) + M);
                        this.r.setTranslationX(u2(an.O(16.0f) - this.r.getLeft(), 0.0f));
                        this.r.setTranslationY(v2((((f7 - k2()) - an.O(10.0f)) - this.r.getBottom()) + M));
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
                float translationY2 = this.actionBar.getTranslationY() + (((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / f) + (this.actionBar.getOccupyStatusBar() ? an.m : 0)) - (an.p * 21.0f));
                this.f.setPivotY(r6.getMeasuredHeight());
                this.f.setScaleX(1.38f);
                this.f.setScaleY(1.38f);
                this.f2 = an.Y1(this.W1, 42, q28.T1) / 100.0f;
                this.g2 = 0.0f;
                r69 r69Var3 = this.y0;
                if (r69Var3 != null) {
                    r69Var3.setExpandProgress(1.0f);
                }
                sa9 sa9Var2 = this.z0;
                if (sa9Var2 != null) {
                    sa9Var2.setExpandProgress(1.0f);
                }
                this.i0.setRoundRadiusForExpand((int) an.V1(C2(), 0.0f, this.W1));
                this.b0.setTranslationX(an.V1(f8, 0.0f, this.W1));
                this.b0.setTranslationY(an.V1((float) Math.ceil(translationY2), 0.0f, this.W1));
                float measuredWidth = ((this.f2 * 100.0f) / 42.0f) * (this.b0.getMeasuredWidth() - an.M(42.0f));
                this.l0.setTranslationX(this.b0.getX() + an.M(16.0f) + measuredWidth);
                this.l0.setTranslationY(this.b0.getY() + an.M(-10.0f) + measuredWidth);
                this.m0.setTranslationX(this.b0.getX() + an.M(28.0f) + measuredWidth);
                this.m0.setTranslationY(this.b0.getY() + an.M(26.5f) + measuredWidth);
                this.n0.setTranslationX(this.b0.getX() + an.M(28.0f) + measuredWidth);
                this.n0.setTranslationY(this.b0.getY() + an.M(24.0f) + measuredWidth);
                this.o0.setTranslationX(this.b0.getX() + an.M(28.0f) + measuredWidth);
                this.o0.setTranslationY(this.b0.getY() + an.M(24.0f) + measuredWidth);
                this.b0.setScaleX(this.f2);
                this.b0.setScaleY(this.f2);
                this.r0.setAlpha(0.0f);
                this.r0.setVisibility(0);
                o69 o69Var2 = this.i0;
                float f9 = this.W1;
                float f10 = this.f2;
                o69Var2.L = f9;
                o69Var2.M = f10;
                o69Var2.K = true;
                this.Q.e(false, f9);
                this.actionBar.L(fr2.f(this.W1, this.B6 != null ? -1 : fqd.u0(fqd.p8, this.D0), -1), false);
                vaa vaaVar = this.O;
                if (vaaVar != null) {
                    vaaVar.b(fr2.f(this.W1, fqd.u0(fqd.b8, this.D0), -1275068417));
                }
                Drawable drawable = this.x;
                if (drawable != null) {
                    drawable.setColorFilter(this.B6 == null ? fr2.f(this.W1, fqd.u0(fqd.ad, this.D0), -1) : -1, PorterDuff.Mode.MULTIPLY);
                }
                w83 w83Var = this.M;
                if (w83Var != null) {
                    w83Var.a(this.W1);
                    this.f.invalidate();
                }
                w83 w83Var2 = this.N;
                if (w83Var2 != null) {
                    w83Var2.a(this.W1);
                    this.f.invalidate();
                }
                k4(this.W1);
                FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.b0.getLayoutParams();
                layoutParams3.width = (int) an.V1(an.O(100.0f), this.a.getMeasuredWidth() / this.f2, this.W1);
                layoutParams3.height = (int) an.V1(an.O(100.0f), (this.T1 + currentActionBarHeight) / this.f2, this.W1);
                this.b0.requestLayout();
                h4();
            } else if (f5 <= f6) {
                if (z5) {
                    this.f2 = an.Y1(Q1, 42, 96) / 100.0f;
                    this.g2 = 0.0f;
                    f3 = 1.0f;
                } else {
                    wa9 wa9Var2 = this.x0;
                    this.f2 = an.V1(wa9Var2 != null ? wa9Var2.getHiddenAvatarSizeDp() : 24.0f, 96.0f, Q1) / 100.0f;
                    f3 = 1.0f;
                    this.g2 = 1.0f - Q1;
                }
                b59 b59Var = this.d0;
                if (b59Var != null) {
                    if (this.J1) {
                        b59Var.setAlpha(this.W1);
                    } else {
                        b59Var.setAlpha(f3);
                    }
                }
                r69 r69Var4 = this.y0;
                if (r69Var4 != null) {
                    r69Var4.invalidate();
                }
                sa9 sa9Var3 = this.z0;
                if (sa9Var3 != null) {
                    sa9Var3.w = this.J1;
                    float l = Utilities.l((Q1 - 0.3f) / 0.7f);
                    if (sa9Var3.s != l) {
                        sa9Var3.s = l;
                        sa9Var3.invalidate();
                    }
                }
                float V1 = this.J1 ? an.V1(y2(0), 1.12f, Q1) : (0.12f * Q1) + 1.0f;
                ValueAnimator valueAnimator3 = this.n2;
                if (valueAnimator3 == null || !valueAnimator3.isRunning()) {
                    this.b0.setScaleX(this.f2);
                    this.b0.setScaleY(this.f2);
                    j2();
                    this.b0.setTranslationY((float) Math.ceil(this.e2));
                    float M2 = (((this.f2 * 100.0f) / 42.0f) * an.M(42.0f)) - an.M(42.0f);
                    this.l0.setTranslationX(this.b0.getX() + an.M(16.0f) + M2);
                    this.l0.setTranslationY(this.b0.getY() + an.M(-10.0f) + M2);
                    this.m0.setTranslationX(this.b0.getX() + an.M(28.0f) + M2);
                    this.m0.setTranslationY(this.b0.getY() + an.M(26.5f) + M2);
                    this.n0.setTranslationX(this.b0.getX() + an.M(28.0f) + M2);
                    this.n0.setTranslationY(this.b0.getY() + an.M(24.0f) + M2);
                    this.o0.setTranslationX(this.b0.getX() + an.M(28.0f) + M2);
                    this.o0.setTranslationY(this.b0.getY() + an.M(24.0f) + M2);
                } else {
                    ValueAnimator valueAnimator4 = this.n2;
                    s69 s69Var = this.q6;
                    valueAnimator4.removeListener(s69Var);
                    this.n2.addListener(s69Var);
                }
                float O = ((an.O(8.0f) + (this.b0.getScaleY() * this.b0.getHeight())) * (this.J1 ? this.W1 : Q1)) + ((float) Math.floor(translationY));
                this.i2 = jl4.z(1.0f, this.W1, 0.0f, (an.M(7.0f) * Q1) + an.M(1.3f) + O);
                this.k2 = (((float) Math.floor(an.p * 11.0f)) * Q1) + O + an.M(24.0f);
                float M3 = this.J1 ? (this.y6 - an.M(109.0f)) + an.M(48.0f) : -an.O(46.0f);
                o89 o89Var = this.U6;
                if (o89Var != null) {
                    o89Var.setAlpha((int) (255.0f * Q1));
                }
                int measuredWidth2 = this.a.getMeasuredWidth();
                this.f.setScaleX(V1);
                this.f.setScaleY(V1);
                float V12 = this.J1 ? an.V1(y2(1), 1.0f, Q1) : 1.0f;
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
                    min2 = an.V1(z2(M3, 0, this.f), min2, Q1);
                    min3 = an.V1(z2(M3, 1, this.r), min3, Q1);
                }
                ValueAnimator valueAnimator5 = this.n2;
                if (valueAnimator5 == null || !valueAnimator5.isRunning()) {
                    this.f.setTranslationX(min2);
                    this.f.setTranslationY(this.i2);
                    this.r.setTranslationX(u2(min3, this.R6 * Q1));
                    this.r.setTranslationY(v2(this.k2));
                    if (this.J1) {
                        q69 q69Var = this.r;
                        q69Var.setTranslationY(((1.0f - Q1) * x2()) + q69Var.getTranslationY());
                    }
                }
                FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
                int i4 = layoutParams5.width;
                int min4 = Math.min(layoutParams5.width, (int) ((((an.S1() ? an.M(490.0f) : an.q.x) - an.M(f2)) / this.f.getScaleX()) - (this.f.getTranslationX() + layoutParams5.leftMargin)));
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
        mp7 mp7Var = this.B6;
        if (mp7Var != null) {
            U0 = fr2.f(0.25f, mp7Var.m(fqd.I.o()), -1);
        } else {
            U0 = an.U0(this.i6, 1.0f, fqd.u0(fqd.ii, this.D0), fqd.u0(fqd.xj, this.D0));
        }
        int f2 = fr2.f(f, U0, -1);
        int i = fqd.xj;
        int f3 = fr2.f(Math.max(this.i6, this.R5), f2, fqd.u0(i, this.D0));
        nn nnVar = this.J;
        if (nnVar != null) {
            nnVar.k(Integer.valueOf(f3));
        }
        nn nnVar2 = this.K;
        if (nnVar2 != null) {
            nnVar2.k(Integer.valueOf(fr2.f(this.i6, fr2.f(f, U0, -1711276033), fqd.u0(i, this.D0))));
        }
        this.h0.setColor(f3);
        this.A6 = f;
    }

    public final int l2(ImageReceiver imageReceiver) {
        return imageReceiver.s() instanceof xge ? ((xge) imageReceiver.s()).a.a() : an.p(this.i0.getImageReceiver().m());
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
                int M = !an.S1() ? an.M(490.0f) : an.q.x;
                o3b o3bVar = this.simpleActionBar;
                int max = M - (((int) Math.max(an.M(64.0f), (o3bVar == null ? o3bVar.E().getTargetPillWidth() : an.M(46.0f)) + an.M(18.0f))) << 1);
                int i4 = (int) (max / (i == 0 ? scaleX : 1.0f));
                if (i == 0) {
                    i2 = i;
                } else {
                    int M2 = M - (an.M(18.0f) << 1);
                    int i5 = (int) (M2 / f2);
                    i2 = M2;
                    i = i5;
                }
                c93 c93Var = c93.i;
                int Y1 = an.Y1(c93Var.getInterpolation(f), i4, i);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f.getLayoutParams();
                int i6 = layoutParams.width;
                layoutParams.width = (int) Math.ceil(Y1);
                if (z) {
                    int min = Math.min(layoutParams.width, (int) (((M - an.M(18.0f)) / this.f.getScaleX()) - (this.f.getTranslationX() + layoutParams.leftMargin)));
                    layoutParams.width = min;
                    if (min != i6) {
                        this.f.requestLayout();
                    }
                }
                int Y12 = an.Y1(c93Var.getInterpolation(f), max, i2);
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
        if (!an.S1()) {
        }
        o3b o3bVar2 = this.simpleActionBar;
        int max2 = M - (((int) Math.max(an.M(64.0f), (o3bVar2 == null ? o3bVar2.E().getTargetPillWidth() : an.M(46.0f)) + an.M(18.0f))) << 1);
        int i42 = (int) (max2 / (i == 0 ? scaleX : 1.0f));
        if (i == 0) {
        }
        c93 c93Var2 = c93.i;
        int Y13 = an.Y1(c93Var2.getInterpolation(f), i42, i);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
        int i62 = layoutParams3.width;
        layoutParams3.width = (int) Math.ceil(Y13);
        if (z) {
        }
        int Y122 = an.Y1(c93Var2.getInterpolation(f), max2, i2);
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

    public final nn m2(long j) {
        if (this.K == null) {
            nn nnVar = new nn(an.M(17.0f), 2, this.f, false);
            this.K = nnVar;
            int M = an.M(1.0f);
            nnVar.M = 0;
            nnVar.N = M;
            if (this.K0) {
                this.K.a();
            }
        }
        nn nnVar2 = this.K;
        if (j != 0) {
            nnVar2.j(j, false);
        } else {
            nnVar2.g(null, false);
        }
        j4();
        return this.K;
    }

    public final void m4() {
        if (this.t1 || !xg2.c0(this.I2)) {
            return;
        }
        o48 notificationsController = getNotificationsController();
        notificationsController.getMessagesStorage().a.b(new yi2((Object) notificationsController, -this.i1, (Object) new u59(this, (byte) 0), (byte) 6));
    }

    public final void n2(boolean z) {
        dv6 dv6Var;
        if (this.E1 || (dv6Var = this.F1) == null || this.y2 == null) {
            return;
        }
        this.E1 = true;
        final int i = (dv6Var.m() == 0 || !z) ? 0 : q28.W4;
        final oxc oxcVar = new oxc();
        oxcVar.channel = getMessagesController().j1(this.i1);
        oxcVar.filter = new TLRPC.TL_channelParticipantsRecent();
        oxcVar.offset = z ? 0 : this.F1.m();
        oxcVar.limit = q28.d3;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(oxcVar, new RequestDelegate() { // from class: v59
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                RectF rectF = ProfileActivity.o7;
                an.i3(new f59(ProfileActivity.this, tL_error, tLObject, oxcVar, (byte) 1), i);
            }
        }), this.classGuid);
    }

    public final void n3(boolean z) {
        TLRPC.User b2 = getMessagesController().b2(Long.valueOf(this.h1));
        if (b2 != null) {
            if (this.v2 && !wp7.O2(b2)) {
                if (!this.n1 || z) {
                    dl.r(this, false, this.I2, b2, this.H2 != null, true, false, true, new w59(this, b2));
                    return;
                } else {
                    getMessagesController().A5(new xi6(this, (byte) 27), this.h1);
                    finishFragment();
                    return;
                }
            }
            if (this.n1) {
                getMessagesController().A5(null, this.h1);
                if (w51.a(this)) {
                    w51.d(this, false).j();
                    return;
                }
                return;
            }
            if (this.o1) {
                dl.g0(this, this.h1, b2, null, this.H2, false, null, new xh1(this, (byte) 5), this.D0);
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.D0, getParentActivity());
            String M0 = oo6.M0(2131753646, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = an.X2(oo6.a0("AreYouSureBlockContact2", null, 2131754072, a03.m(0, b2.first_name, b2.last_name)));
            alertDialog$Builder.j(oo6.M0(2131753647, null), new c59(this, (byte) 10));
            alertDialog$Builder.g(oo6.M0(2131752532, null), null);
            showDialog(dfVar);
            TextView textView = (TextView) dfVar.d(-1);
            if (textView != null) {
                hrd.X(textView, fqd.k7, this.D0);
            }
        }
    }

    public final void n4(float f) {
        d89 d89Var;
        ValueAnimator valueAnimator;
        if (this.t2 || ((d89Var = this.Q) != null && (valueAnimator = d89Var.h) != null && valueAnimator.isRunning())) {
            ViewGroup.LayoutParams layoutParams = this.Q.getLayoutParams();
            layoutParams.width = this.a.getMeasuredWidth();
            layoutParams.height = (int) (this.T1 + f);
            this.Q.requestLayout();
        }
        q89 q89Var = this.g1;
        if (q89Var != null) {
            q89Var.I.setTranslate(0.0f, this.e2 - q89Var.y);
            q89 q89Var2 = this.g1;
            RadialGradient radialGradient = q89Var2.H;
            if (radialGradient != null) {
                radialGradient.setLocalMatrix(q89Var2.I);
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

    public final nn o2(TLRPC.EmojiStatus emojiStatus, boolean z) {
        if (this.J == null) {
            nn nnVar = new nn(an.M(24.0f), 2, this.f, false);
            this.J = nnVar;
            if (this.K0) {
                nnVar.a();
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
            TLRPC.User b2 = getMessagesController().b2(Long.valueOf(this.h1));
            if (b2 != null) {
                TLRPC.UserFull userFull = this.z2;
                if (userFull != null && userFull.video_calls_available) {
                    z2 = true;
                }
                wpe.m(b2, z, z2, getParentActivity(), this.z2, getAccountInstance());
                return;
            }
            return;
        }
        if (this.i1 != 0) {
            vg2 i1 = getMessagesController().i1(this.i1, false, null);
            TLRPC.Chat chat = this.I2;
            if (i1 != null) {
                wpe.l(chat, null, false, null, getParentActivity(), this, getAccountInstance());
                return;
            }
            k5 accountInstance = getAccountInstance();
            if (getParentActivity() != null) {
                t86.z0(getParentActivity(), -chat.id, accountInstance, new ek8((Object) chat, (Object) this, (Object) accountInstance, (byte) 20));
            }
        }
    }

    public final void o4() {
        float min = Math.min(this.g2, 0.25f) / 0.25f;
        boolean z = this.t1;
        wa9 wa9Var = this.x0;
        if (z) {
            wa9Var.setAlpha(1.0f - min);
            this.x0.setBlurIntensity(0.0f);
            this.x0.setGooeyEnabled(false);
            this.x0.setVisibility(this.g2 >= 1.0f ? 8 : 0);
        } else {
            wa9Var.setHideProgress(this.g2);
        }
        r69 r69Var = this.y0;
        if (r69Var != null && this.M1 != 2) {
            float f = this.g2;
            r69Var.setAlpha(f > 0.0f ? an.V1(1.0f, 0.0f, an.B1(f, 0.0f, 0.5f)) : 1.0f);
        }
        q4();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        c06 c06Var = this.u0;
        if (c06Var != null) {
            c06Var.h(i, i2, intent);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        b69 b69Var;
        qya qyaVar;
        if (super.onBackPressed(z)) {
            b69 b69Var2 = this.R;
            if (b69Var2 == null || (qyaVar = b69Var2.z0) == null || !qyaVar.s0) {
                if (b69Var2 == null || !b69Var2.u0()) {
                    if (this.V4 == -1 || (b69Var = this.R) == null || !b69Var.r1) {
                        return this.actionBar.isEnabled();
                    }
                    if (z) {
                        b69Var.E(true);
                    }
                } else if (z) {
                    if (!this.R.i0()) {
                        this.R.J();
                        return false;
                    }
                    if (getParentActivity() != null && this.visibleDialog == null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.D0, getParentActivity());
                        String M0 = oo6.M0(2131745840, null);
                        df dfVar = alertDialog$Builder.a;
                        dfVar.V = M0;
                        dfVar.X = oo6.M0(2131745841, null);
                        alertDialog$Builder.j(oo6.M0(2131751329, null), new c59(this, (byte) 6));
                        alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                        showDialog(dfVar);
                        TextView textView = (TextView) dfVar.d(-1);
                        if (textView != null) {
                            hrd.X(textView, fqd.k7, this.D0);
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
        b69 b69Var = this.R;
        if (b69Var != null) {
            b69Var.onConfigurationChanged(configuration);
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

    /* JADX WARN: Code restructure failed: missing block: B:172:0x0520, code lost:
    
        if (((j4b) r0.getSubtitleTextView()).getLeftDrawable() != null) goto L188;
     */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0870  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x085a  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AnimatorSet onCustomTransitionAnimation(boolean z, Runnable runnable) {
        org.telegram.ui.ActionBar.a aVar;
        t7 t7Var;
        v89 v89Var;
        t7 t7Var2;
        Object obj;
        s6 s6Var;
        t7 i;
        long j;
        boolean z2;
        TLRPC.Chat chat;
        yp3 yp3Var;
        qo3 qo3Var;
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
                ww5 ww5Var = this.parentLayout;
                if (ww5Var != null && ww5Var.getFragmentStack().size() >= 2) {
                    Object obj2 = (org.telegram.ui.ActionBar.e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2);
                    if (obj2 instanceof i22) {
                        this.v5 = (i22) obj2;
                    }
                    if (obj2 instanceof jw6) {
                        obj2 = ((jw6) obj2).Q;
                    }
                    if ((obj2 instanceof yp3) && (qo3Var = (yp3Var = (yp3) obj2).K3) != null) {
                        xo3 xo3Var = qo3Var.a;
                        if (g09.B(xo3Var)) {
                            this.u5 = yp3Var;
                            this.v5 = xo3Var;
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
                i22 i22Var = this.v5;
                boolean z3 = (i22Var instanceof qx1) && ((qx1) i22Var).e != null;
                byte b2 = 8;
                if (i22Var != null) {
                    ImageView imageView5 = this.m0;
                    if (imageView5 != null) {
                        if (!(i22Var instanceof qx1) || (chat = ((qx1) i22Var).e) == null || chat.linked_community_id == 0) {
                            imageView5.setTag(null);
                            this.m0.setVisibility(8);
                        } else {
                            imageView5.setTag(1);
                            this.m0.setVisibility(0);
                        }
                    }
                    if (this.p0 != null) {
                        i22 i22Var2 = this.v5;
                        if ((i22Var2 instanceof qx1) && xg2.p0(((qx1) i22Var2).e)) {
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
                    layoutParams.rightMargin = (int) ((an.p * (-21.0f)) + an.M(8.0f));
                    this.r.setLayoutParams(layoutParams);
                    if (this.M1 != 2) {
                        j = 0;
                        int ceil = (int) Math.ceil((an.p * 21.0f) + (an.q.x - an.M(117.0f)));
                        float measureText = (this.f.getPaint().measureText(this.f.getText().toString()) * 1.12f) + this.f.getSideDrawablesSize();
                        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
                        if (ceil < measureText) {
                            layoutParams2.width = (int) Math.ceil(r3 / 1.12f);
                        } else {
                            layoutParams2.width = -2;
                        }
                        this.f.setLayoutParams(layoutParams2);
                        this.V1 = r2();
                    } else {
                        j = 0;
                        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
                        layoutParams3.width = (int) ((an.q.x - an.M(32.0f)) / 1.38f);
                        this.f.setLayoutParams(layoutParams3);
                    }
                    this.fragmentView.setBackgroundColor(0);
                    setAvatarAnimationProgress(0.0f);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(ObjectAnimator.ofFloat(this, "avatarAnimationProgress", 0.0f, 1.0f));
                    ti9 ti9Var = this.s;
                    if (ti9Var != null && ti9Var.getTag() == null) {
                        this.s.setScaleX(0.2f);
                        this.s.setScaleY(0.2f);
                        this.s.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.s, (Property<ti9, Float>) View.SCALE_X, 1.0f));
                        arrayList.add(ObjectAnimator.ofFloat(this.s, (Property<ti9, Float>) View.SCALE_Y, 1.0f));
                        arrayList.add(ObjectAnimator.ofFloat(this.s, (Property<ti9, Float>) View.ALPHA, 1.0f));
                    }
                    r69 r69Var = this.y0;
                    if (r69Var != null && this.M1 == 2) {
                        r69Var.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.y0, (Property<r69, Float>) View.ALPHA, 1.0f));
                    }
                    if (this.M1 == 2) {
                        this.v0 = l2(this.i0.getImageReceiver());
                        this.f.setTextColor(-1);
                        this.r.setTextColor(-1275068417);
                        this.actionBar.K(1090519039, false);
                        o89 o89Var = this.U6;
                        if (o89Var != null) {
                            o89Var.a(603979775);
                        }
                        d89 d89Var = this.Q;
                        d89Var.I = true;
                        d89Var.setVisibility(0);
                    }
                    byte b3 = this.M1;
                    cv1 cv1Var = this.f;
                    if (b3 == 2) {
                        cv1Var.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.f, (Property<cv1, Float>) View.ALPHA, 1.0f));
                    } else {
                        cv1Var.setAlpha(1.0f);
                    }
                    if (this.y0 != null) {
                        long a = a();
                        r69 r69Var2 = this.y0;
                        if (a > j) {
                            r69Var2.setAlpha(0.0f);
                            arrayList.add(ObjectAnimator.ofFloat(this.y0, (Property<r69, Float>) View.ALPHA, 1.0f));
                        } else {
                            r69Var2.setAlpha(1.0f);
                            this.y0.setFragmentTransitionProgress(0.0f);
                            arrayList.add(ObjectAnimator.ofFloat(this.y0, "fragmentTransitionProgress", 1.0f));
                        }
                    }
                    sa9 sa9Var = this.z0;
                    if (sa9Var != null) {
                        sa9Var.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.z0, (Property<sa9, Float>) View.ALPHA, 1.0f));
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
                        arrayList.add(ObjectAnimator.ofFloat(this.T0, (Property<v3b, Float>) View.ALPHA, 1.0f));
                    }
                    if (this.Q0) {
                        this.U0.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.U0, (Property<v3b, Float>) View.ALPHA, 1.0f));
                    }
                    if (this.R0) {
                        this.V0.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.V0, (Property<v3b, Float>) View.ALPHA, 1.0f));
                    }
                    if (this.b1.getTag() != null) {
                        this.b1.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.b1, (Property<ImageView, Float>) View.ALPHA, 1.0f));
                    }
                    o69 o69Var = this.i0;
                    if (o69Var != null) {
                        o69Var.setCrossfadeProgress(1.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.i0, n79.k0, 0.0f));
                    }
                    j4b F2 = F2();
                    this.k5 = F2;
                    if (F2 != null) {
                        this.f.setAlpha(0.0f);
                        arrayList.add(ObjectAnimator.ofFloat(this.f, (Property<cv1, Float>) View.ALPHA, 1.0f));
                    }
                    i22 i22Var3 = this.v5;
                    if (i22Var3 != null) {
                        vb2 r = i22Var3.r();
                        if (r != null) {
                            rb2 rb2Var = r.e;
                            View A2 = A2();
                            RectF rectF = this.z6;
                            this.y6 = tne.c(rb2Var, A2, rectF) ? rectF.left : 0.0f;
                            if (r.getSubtitleTextView() instanceof j4b) {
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
                        arrayList.add(ObjectAnimator.ofFloat(this.r, (Property<q69, Float>) View.ALPHA, 1.0f));
                        z2 = true;
                        setAvatarAnimationProgress(0.0f);
                    } else {
                        z2 = false;
                    }
                    if (!z2) {
                        byte b4 = this.M1;
                        q69 q69Var = this.r;
                        if (b4 == 2) {
                            q69Var.setAlpha(0.0f);
                            arrayList.add(ObjectAnimator.ofFloat(this.r, (Property<q69, Float>) View.ALPHA, 1.0f));
                        } else {
                            q69Var.setAlpha(1.0f);
                        }
                    }
                    animatorSet.playTogether(arrayList);
                } else {
                    t7Var = null;
                    this.V1 = this.T1;
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(ObjectAnimator.ofFloat(this, "avatarAnimationProgress", 1.0f, 0.0f));
                    ti9 ti9Var2 = this.s;
                    if (ti9Var2 != null) {
                        arrayList2.add(ObjectAnimator.ofFloat(ti9Var2, (Property<ti9, Float>) View.SCALE_X, 0.2f));
                        arrayList2.add(ObjectAnimator.ofFloat(this.s, (Property<ti9, Float>) View.SCALE_Y, 0.2f));
                        arrayList2.add(ObjectAnimator.ofFloat(this.s, (Property<ti9, Float>) View.ALPHA, 0.0f));
                    }
                    if (this.M1 == 2) {
                        arrayList2.add(ObjectAnimator.ofFloat(this.f, (Property<cv1, Float>) View.ALPHA, 0.0f));
                    }
                    r69 r69Var3 = this.y0;
                    if (r69Var3 != null) {
                        if (this.l1 > 0) {
                            arrayList2.add(ObjectAnimator.ofFloat(r69Var3, (Property<r69, Float>) View.ALPHA, 0.0f));
                        } else {
                            arrayList2.add(ObjectAnimator.ofFloat(r69Var3, "fragmentTransitionProgress", 0.0f));
                        }
                    }
                    sa9 sa9Var2 = this.z0;
                    if (sa9Var2 != null) {
                        arrayList2.add(ObjectAnimator.ofFloat(sa9Var2, (Property<sa9, Float>) View.ALPHA, 0.0f));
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
                        arrayList2.add(ObjectAnimator.ofFloat(this.T0, (Property<v3b, Float>) View.ALPHA, 0.0f));
                    }
                    if (this.Q0) {
                        this.U0.setAlpha(1.0f);
                        arrayList2.add(ObjectAnimator.ofFloat(this.U0, (Property<v3b, Float>) View.ALPHA, 0.0f));
                    }
                    if (this.R0) {
                        this.V0.setAlpha(1.0f);
                        arrayList2.add(ObjectAnimator.ofFloat(this.V0, (Property<v3b, Float>) View.ALPHA, 0.0f));
                    }
                    ImageView imageView6 = this.b1;
                    if (imageView6 != null) {
                        arrayList2.add(ObjectAnimator.ofFloat(imageView6, (Property<ImageView, Float>) View.ALPHA, imageView6.getAlpha(), 0.0f));
                    }
                    o69 o69Var2 = this.i0;
                    if (o69Var2 != null) {
                        arrayList2.add(ObjectAnimator.ofFloat(o69Var2, n79.k0, 1.0f));
                    }
                    j4b F22 = F2();
                    this.k5 = F22;
                    if (F22 != null) {
                        arrayList2.add(ObjectAnimator.ofFloat(this.f, (Property<cv1, Float>) View.ALPHA, 0.0f));
                    }
                    org.telegram.ui.ActionBar.e eVar = this.parentLayout.getFragmentStack().size() > 1 ? (org.telegram.ui.ActionBar.e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2) : null;
                    if (eVar instanceof qx1) {
                        qx1 qx1Var = (qx1) eVar;
                        jt1 jt1Var = qx1Var.t1;
                        an.L(jt1Var, new h98((Object) this, (Object) jt1Var, (Object) qx1Var, (byte) 24));
                        View subtitleTextView = jt1Var.getSubtitleTextView();
                        if (((subtitleTextView instanceof j4b) && ((j4b) subtitleTextView).getLeftDrawable() != null) || jt1Var.W[0] || M2(jt1Var) || L2(jt1Var)) {
                            this.i5 = jt1Var.getSubtitleTextView();
                            this.j5 = E2();
                            this.c0.invalidate();
                            arrayList2.add(ObjectAnimator.ofFloat(this.r, (Property<q69, Float>) View.ALPHA, 0.0f));
                            animatorSet.playTogether(arrayList2);
                            v89Var = this.V6;
                            if (v89Var != null) {
                                v89Var.animate().alpha(0.0f).setDuration(200L).setInterpolator(c93.h).start();
                            }
                        }
                        if (this.M1 == 2) {
                            arrayList2.add(ObjectAnimator.ofFloat(this.r, (Property<q69, Float>) View.ALPHA, 0.0f));
                        }
                        animatorSet.playTogether(arrayList2);
                        v89Var = this.V6;
                        if (v89Var != null) {
                        }
                    } else {
                        i22 i22Var4 = this.v5;
                        if (i22Var4 != null && i22Var4.r() != null) {
                            vb2 r2 = this.v5.r();
                            an.L(r2, new s39(this, r2, b2));
                            if (M2(r2) || L2(r2)) {
                                this.i5 = r2.getSubtitleTextView();
                                this.j5 = E2();
                                this.c0.invalidate();
                                arrayList2.add(ObjectAnimator.ofFloat(this.r, (Property<q69, Float>) View.ALPHA, 0.0f));
                                animatorSet.playTogether(arrayList2);
                                v89Var = this.V6;
                                if (v89Var != null) {
                                }
                            }
                        }
                        if (this.M1 == 2) {
                        }
                        animatorSet.playTogether(arrayList2);
                        v89Var = this.V6;
                        if (v89Var != null) {
                        }
                    }
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new h59(this, b));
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
                animatorSet.addListener(new x32(this, aVar, t7Var2, runnable, (byte) 4));
                animatorSet.setInterpolator(this.M1 == 2 ? c93.f : new DecelerateInterpolator());
                an.i3(new zu(animatorSet, (byte) 1), 50L);
                return animatorSet;
            }
        }
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        d69 d69Var = this.a;
        if (d69Var != null) {
            d69Var.n1();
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
        l0b l0bVar;
        c89 c89Var;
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
        this.r5 = wm8.i(this.arguments.getString("vcard_phone"), false);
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
                TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(this.i1));
                this.I2 = O0;
                if (O0 == null) {
                    CountDownLatch countDownLatch = new CountDownLatch(1);
                    getMessagesStorage().a.b(new s39(this, countDownLatch, (byte) 9));
                    try {
                        countDownLatch.await();
                    } catch (Exception e2) {
                        lk4.g(e2, true);
                    }
                    if (this.I2 != null) {
                        getMessagesController().h4(this.I2, true);
                    }
                }
                w94 w94Var = this.b2;
                if (w94Var != null) {
                    w94Var.j();
                }
                if (this.I2.megagroup) {
                    n2(true);
                } else {
                    this.F1 = null;
                }
                getNotificationCenter().b(this, q28.V);
                getNotificationCenter().b(this, q28.i1);
                getNotificationCenter().b(this, q28.x2);
                getNotificationCenter().b(this, q28.d1);
                getNotificationCenter().b(this, q28.v3);
                q28.e().b(this, q28.K5);
                this.G2 = new ArrayList();
                z4(true);
                if (this.y2 == null) {
                    this.y2 = getMessagesController().P0(this.i1);
                }
                if (xg2.T(this.I2)) {
                    getMessagesController().j3(this.classGuid, this.i1, true);
                } else if (this.y2 == null) {
                    this.y2 = getMessagesStorage().I0(this.i1, false, null, false, false, 0);
                }
                m4();
                e = getUserConfig().e();
                if (this.h1 != e) {
                }
                this.v1 = true;
                l0bVar = this.U;
                if (l0bVar != null) {
                    l0bVar.b(this);
                    this.U = null;
                    l0bVar = null;
                }
                if (l0bVar == null) {
                }
                l0bVar.y.add(this);
                getNotificationCenter().b(this, 2);
                getNotificationCenter().b(this, 1);
                getNotificationCenter().b(this, q28.s);
                getNotificationCenter().b(this, q28.u);
                getNotificationCenter().b(this, q28.z5);
                getNotificationCenter().b(this, q28.F1);
                getNotificationCenter().b(this, q28.e0);
                getNotificationCenter().b(this, q28.E5);
                getNotificationCenter().b(this, q28.O5);
                getNotificationCenter().b(this, q28.o3);
                getNotificationCenter().b(this, q28.o5);
                getNotificationCenter().b(this, q28.E3);
                getNotificationCenter().b(this, q28.I3);
                getNotificationCenter().b(this, q28.g4);
                if (J2()) {
                }
                getNotificationCenter().b(this, q28.J3);
                getNotificationCenter().b(this, q28.A1);
                getNotificationCenter().b(this, q28.l3);
                getNotificationCenter().b(this, q28.M3);
                getNotificationCenter().b(this, q28.c4);
                getNotificationCenter().b(this, q28.d4);
                q28.e().b(this, q28.r4);
                C4();
                c89Var = this.d;
                if (c89Var != null) {
                }
                if (this.arguments.containsKey("preload_messages")) {
                }
                if (this.h1 != 0) {
                    getConnectionsManager().sendRequest(new hrc(), new n59(this, (byte) 5));
                }
                setBulletinDelegate(new i00(this, (byte) 19));
                if (this.h1 != 0) {
                    getMessagesController().T0(null);
                }
                K3();
                this.c7 = !this.M0 ? an.M(72.0f) : 0;
                this.d7 = this.M0 ? an.M(64.0f) : 0;
                return true;
            }
            return false;
        }
        long j = this.arguments.getLong("dialog_id", 0L);
        this.l1 = j;
        if (j != 0) {
            this.H2 = getMessagesController().c1(Integer.valueOf((int) (this.l1 & 4294967295L)));
        }
        w94 w94Var2 = this.b2;
        if (w94Var2 != null) {
            w94Var2.j();
        }
        TLRPC.User b2 = getMessagesController().b2(Long.valueOf(this.h1));
        if (b2 != null) {
            getNotificationCenter().b(this, q28.N);
            getNotificationCenter().b(this, q28.u1);
            getNotificationCenter().b(this, q28.c0);
            getNotificationCenter().b(this, q28.a0);
            getNotificationCenter().b(this, q28.i0);
            getNotificationCenter().b(this, q28.F0);
            getNotificationCenter().b(this, q28.G0);
            getNotificationCenter().b(this, q28.m0);
            q28.e().b(this, q28.G4);
            this.n1 = getMessagesController().C0.indexOfKey(this.h1) >= 0;
            if (b2.bot) {
                this.v2 = true;
                c57 mediaDataController = getMediaDataController();
                long j2 = b2.id;
                mediaDataController.K0(j2, j2, true, this.classGuid, null);
            }
            this.z2 = getMessagesController().c2(this.h1);
            getMessagesController().k3(getMessagesController().b2(Long.valueOf(this.h1)), this.classGuid, true, null);
            this.F1 = null;
            if (nee.D(b2)) {
                c06 c06Var = new c06(0, true, true);
                this.u0 = c06Var;
                c06Var.L = true;
                c06Var.a = this;
                c06Var.b = this;
                getMediaDataController().A();
                getMessagesController().q3();
                getMessagesController().t3(this.classGuid, getUserConfig().f(), true);
            }
            this.l5 = this.arguments.getInt("actionBarColor", 0);
            e = getUserConfig().e();
            if ((this.h1 != e || this.l1 == e) && !this.v1) {
                this.v1 = true;
            }
            l0bVar = this.U;
            if (l0bVar != null && l0bVar.s != this.j1) {
                l0bVar.b(this);
                this.U = null;
                l0bVar = null;
            }
            if (l0bVar == null) {
                l0bVar = new l0b(this);
                this.U = l0bVar;
            }
            l0bVar.y.add(this);
            getNotificationCenter().b(this, 2);
            getNotificationCenter().b(this, 1);
            getNotificationCenter().b(this, q28.s);
            getNotificationCenter().b(this, q28.u);
            getNotificationCenter().b(this, q28.z5);
            getNotificationCenter().b(this, q28.F1);
            getNotificationCenter().b(this, q28.e0);
            getNotificationCenter().b(this, q28.E5);
            getNotificationCenter().b(this, q28.O5);
            getNotificationCenter().b(this, q28.o3);
            getNotificationCenter().b(this, q28.o5);
            getNotificationCenter().b(this, q28.E3);
            getNotificationCenter().b(this, q28.I3);
            getNotificationCenter().b(this, q28.g4);
            if (J2()) {
                qc E0 = getMessagesController().E0();
                E0.g();
                E0.h();
            }
            getNotificationCenter().b(this, q28.J3);
            getNotificationCenter().b(this, q28.A1);
            getNotificationCenter().b(this, q28.l3);
            getNotificationCenter().b(this, q28.M3);
            getNotificationCenter().b(this, q28.c4);
            getNotificationCenter().b(this, q28.d4);
            q28.e().b(this, q28.r4);
            C4();
            c89Var = this.d;
            if (c89Var != null) {
                c89Var.f();
            }
            if (this.arguments.containsKey("preload_messages")) {
                getMessagesController().s0(this.h1, 0, null);
            }
            if (this.h1 != 0 && nee.D(getMessagesController().b2(Long.valueOf(this.h1)))) {
                getConnectionsManager().sendRequest(new hrc(), new n59(this, (byte) 5));
            }
            setBulletinDelegate(new i00(this, (byte) 19));
            if (this.h1 != 0 && nee.D(getMessagesController().b2(Long.valueOf(this.h1))) && !this.v1) {
                getMessagesController().T0(null);
            }
            K3();
            this.c7 = !this.M0 ? an.M(72.0f) : 0;
            this.d7 = this.M0 ? an.M(64.0f) : 0;
            return true;
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        b69 b69Var = this.R;
        if (b69Var != null) {
            b69Var.R0();
        }
        l0b l0bVar = this.U;
        if (l0bVar != null) {
            l0bVar.b(this);
        }
        l0b l0bVar2 = this.U;
        if (l0bVar2 != null) {
            l0bVar2.y.remove(this);
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, q28.s);
        getNotificationCenter().n(this, q28.u);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, q28.z5);
        getNotificationCenter().n(this, q28.F1);
        getNotificationCenter().n(this, q28.e0);
        getNotificationCenter().n(this, q28.E5);
        getNotificationCenter().n(this, q28.O5);
        getNotificationCenter().n(this, q28.o3);
        getNotificationCenter().n(this, q28.o5);
        getNotificationCenter().n(this, q28.E3);
        getNotificationCenter().n(this, q28.I3);
        getNotificationCenter().n(this, q28.g4);
        getNotificationCenter().n(this, q28.J3);
        getNotificationCenter().n(this, q28.A1);
        getNotificationCenter().n(this, q28.l3);
        getNotificationCenter().n(this, q28.M3);
        getNotificationCenter().n(this, q28.c4);
        getNotificationCenter().n(this, q28.d4);
        q28.e().n(this, q28.r4);
        p69 p69Var = this.r0;
        if (p69Var != null) {
            p69Var.K();
        }
        e99 e99Var = this.q0;
        if (e99Var != null) {
            e99Var.c();
        }
        this.r6 = null;
        if (this.h1 != 0) {
            getNotificationCenter().n(this, q28.u1);
            getNotificationCenter().n(this, q28.N);
            getNotificationCenter().n(this, q28.c0);
            getNotificationCenter().n(this, q28.a0);
            getNotificationCenter().n(this, q28.i0);
            getNotificationCenter().n(this, q28.F0);
            getNotificationCenter().n(this, q28.G0);
            getNotificationCenter().n(this, q28.m0);
            q28.e().n(this, q28.G4);
            getMessagesController().m1.remove(Long.valueOf(this.h1));
        } else if (this.i1 != 0) {
            q28.e().n(this, q28.K5);
            getNotificationCenter().n(this, q28.v3);
            getNotificationCenter().n(this, q28.V);
            getNotificationCenter().n(this, q28.i1);
            getNotificationCenter().n(this, q28.x2);
            getNotificationCenter().n(this, q28.d1);
        }
        o69 o69Var = this.i0;
        if (o69Var != null) {
            o69Var.setImageDrawable(null);
        }
        c06 c06Var = this.u0;
        if (c06Var != null) {
            c06Var.c();
        }
        u69 u69Var = this.h5;
        if (u69Var != null) {
            u69Var.c();
        }
        s89 s89Var = this.C2;
        if (s89Var != null && this.B2) {
            s89Var.b(true);
            this.C2 = null;
        }
        f91 f91Var = this.M5;
        if (f91Var != null) {
            this.M5 = null;
            an.h3(f91Var);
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
        c06 c06Var = this.u0;
        if (c06Var != null) {
            c06Var.i();
        }
        w94 w94Var = this.b2;
        if (w94Var != null) {
            w94Var.h();
        }
        b69 b69Var = this.R;
        if (b69Var != null) {
            b69Var.w();
            bza bzaVar = b69Var.M;
            if (bzaVar != null) {
                bzaVar.e = false;
                if (bzaVar.c != null) {
                    bzaVar.a.onPause();
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        boolean z;
        boolean z2;
        c06 c06Var = this.u0;
        if (c06Var != null) {
            c06Var.j(i, strArr, iArr);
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
                wpe.h(getParentActivity(), null, i);
                return;
            } else {
                wpe.l(this.I2, null, getMessagesController().i1(this.i1, false, null) == null, null, getParentActivity(), this, getAccountInstance());
                return;
            }
        }
        TLRPC.User b2 = getMessagesController().b2(Long.valueOf(this.h1));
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
            wpe.h(getParentActivity(), null, i);
            return;
        }
        boolean z3 = i == 102;
        TLRPC.UserFull userFull = this.z2;
        wpe.m(b2, z3, userFull != null && userFull.video_calls_available, getParentActivity(), this.z2, getAccountInstance());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        TLRPC.User b2;
        v69 v69Var;
        super.onResume();
        b69 b69Var = this.R;
        if (b69Var != null) {
            b69Var.U0 = true;
            n0b n0bVar = b69Var.n;
            if (n0bVar != null) {
                n0bVar.f();
            }
            g0b g0bVar = b69Var.s;
            if (g0bVar != null) {
                g0bVar.f();
            }
            h0b h0bVar = b69Var.r;
            if (h0bVar != null) {
                h0bVar.X(false);
            }
            for (int i = 0; i < b69Var.b0.length; i++) {
                b69Var.O(i);
            }
            bza bzaVar = b69Var.M;
            if (bzaVar != null) {
                bzaVar.e = true;
                if (bzaVar.c != null) {
                    bzaVar.a.onResume();
                }
            }
        }
        I2();
        c89 c89Var = this.d;
        if (c89Var != null) {
            this.f5 = true;
            c89Var.f();
        }
        if (!((ActionBarLayout) this.parentLayout).w() && (v69Var = this.X) != null && v69Var.getVisibility() == 0) {
            this.X.setVisibility(8);
            this.X.setBackground(null);
        }
        c06 c06Var = this.u0;
        if (c06Var != null) {
            c06Var.k();
            setParentActivityTitle(oo6.M0(2131745051, null));
        }
        B4(true);
        View view = this.fragmentView;
        if (view != null) {
            view.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 9));
        }
        cv1 cv1Var = this.f;
        if (cv1Var != null) {
            setParentActivityTitle(cv1Var.getText());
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
        w94 w94Var = this.b2;
        if (w94Var != null) {
            w94Var.a();
        }
        v4();
        k3(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            this.C0.setColor(fqd.u0(fqd.c6, this.D0));
            d4();
            G4();
            O1();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        o3b o3bVar;
        if (z && (o3bVar = this.simpleActionBar) != null) {
            o3bVar.setAlpha(1.0f);
        }
        if (z) {
            if (!z2) {
                byte b = this.M1;
                if (b != 0 && this.P1) {
                    if (b == 1) {
                        this.o2 = 0.0f;
                        tdb tdbVar = this.W;
                        if (tdbVar != null) {
                            tdbVar.setParentExpanded(0.0f);
                        }
                        b59 b59Var = this.d0;
                        if (b59Var != null) {
                            b59Var.setParentExpanded(0.0f);
                        }
                        N3(0.0f);
                        ib9 ib9Var = this.f0;
                        if (ib9Var != null) {
                            ib9Var.setParentExpanded(0.0f);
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
            v69 v69Var = this.X;
            if (v69Var != null && v69Var.getVisibility() == 0) {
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
        v69 v69Var = this.X;
        if (v69Var == null || v69Var.getVisibility() != 0) {
            return;
        }
        v69 v69Var2 = this.X;
        if (z) {
            v69Var2.setAlpha(1.0f - f);
        } else {
            v69Var2.setAlpha(f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        ImageView imageView;
        b59 b59Var;
        super.onTransitionAnimationStart(z, z2);
        this.w6 = z;
        if (z && (b59Var = this.d0) != null) {
            ArrayList arrayList = b59Var.a;
            if (b59Var.I == 6) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    y49 y49Var = (y49) arrayList.get(i);
                    qi9 qi9Var = y49Var.k;
                    if (qi9Var != null) {
                        if (y49Var.a == 15) {
                            qi9Var.I(14);
                        } else {
                            qi9Var.I(0);
                        }
                        y49Var.k.start();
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
                    b59 b59Var2 = this.d0;
                    if (b59Var2 != null) {
                        this.r6[3] = b59Var2.getAlpha();
                    }
                    sa9 sa9Var = this.z0;
                    if (sa9Var != null) {
                        float[] fArr2 = this.r6;
                        fArr2[4] = sa9Var.r;
                        fArr2[5] = sa9Var.s;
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
                    ls5 ls5Var = this.W6;
                    if (ls5Var != null) {
                        ls5Var.f(true);
                    }
                }
            }
        }
        if (z) {
            if (this.u0 != null) {
                this.b5 = getNotificationCenter().p(new int[]{q28.r, q28.s, q28.Y, q28.Z, q28.G0, q28.A4}, this.b5, true);
            } else {
                this.b5 = getNotificationCenter().p(new int[]{q28.r, q28.s, q28.Y, q28.Z, q28.A4}, this.b5, true);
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
        if (userFull == null || !nee.c(userFull)) {
            if (this.I2 != null) {
                ns5.h.a();
            }
            showDialog(new w85(getParentActivity(), this.currentAccount, a(), null, null));
        } else {
            org.telegram.ui.ActionBar.e T = LaunchActivity.T();
            if (T != null) {
                w50.w(oo6.a0(null, null, 2131743191, cm3.s(a())), w51.b0(T), R.raw.error, 36);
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
            qfa qfaVar = this.c0;
            if (qfaVar == null || this.U1 == Q1) {
                return;
            }
            this.U1 = Q1;
            qfaVar.invalidate();
        }
    }

    public final int q2() {
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        return org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + ((aVar == null || !aVar.getOccupyStatusBar()) ? 0 : an.m);
    }

    public final void q3(boolean z) {
        boolean[] zArr = {true};
        getMessagesController().k(this.I2.id, getUserConfig().f(), null, this, true, new k47((Object) this, z, (Object) zArr, (byte) 16), new uh((Object) this, (Object) zArr, z, (Object) this.parentLayout.getLastFragment(), (byte) 5));
        q28.e().k(q28.R4, new Object[0]);
    }

    public final void q4() {
        float f = 0.0f;
        if (!this.t1 && !this.J1) {
            int k2 = k2();
            f = k2 > 0 ? lzg.a(1.0f - (this.T1 / k2), 0.0f, 1.0f) : lzg.a((this.g2 - 0.6f) / 0.4f, 0.0f, 1.0f);
        }
        float f2 = this.R5;
        if (f2 != f) {
            boolean z = ((f2 > 0.5f ? 1 : (f2 == 0.5f ? 0 : -1)) > 0) != ((f > 0.5f ? 1 : (f == 0.5f ? 0 : -1)) > 0);
            this.R5 = f;
            cv1 cv1Var = this.f;
            if (cv1Var != null) {
                cv1Var.setTextColor(this.U5);
            }
            q69 q69Var = this.r;
            if (q69Var != null) {
                q69Var.setTextColor(this.V5);
            }
            j4();
            if (z) {
                q28.e().k(q28.A4, Boolean.TRUE);
            }
            q89 q89Var = this.g1;
            if (q89Var != null) {
                q89Var.invalidate();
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
    
        if (r18 <= an.M(76.0f)) goto L23;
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
                getNotificationsController().G(j3, this.j1, z2);
                w51.A(this, z2, null).j();
                m4();
                this.d0.setNotifications(t2);
                return;
            }
        } else if (oo6.a0) {
        }
        if (oo6.a0 || f < view.getMeasuredWidth() - an.M(76.0f)) {
            og2 og2Var = new og2(getParentActivity(), this.currentAccount, null, true, new fl2((Object) this, j3, (byte) 6), this.D0);
            og2Var.e(j3, this.j1, this.w5);
            if (an.S1()) {
                ViewGroup view2 = this.parentLayout.getView();
                f3 = view2.getX() + view2.getPaddingLeft() + f;
                f4 = view2.getY() + view2.getPaddingTop() + f2;
            } else {
                f3 = f;
                f4 = f2;
            }
            if (z) {
                f4 += this.d0.getHeight() - an.M(12.0f);
            }
            og2Var.d(this, view, f3, f4, z);
            return;
        }
        b48 b48Var = (b48) view;
        boolean z3 = b48Var.e.h;
        boolean z4 = !z3;
        boolean x = getNotificationsController().x(j3, null, false, false);
        String p = o48.p(j3, this.j1, false);
        int i = this.currentAccount;
        if (z3) {
            SharedPreferences.Editor edit = wp7.w1(i).c4.edit();
            if (x) {
                edit.putInt("notify2_" + p, 2);
                j = 1;
            } else {
                edit.remove("notify2_" + p);
                j = 0L;
            }
            getNotificationsController().N(j3);
            if (this.j1 == 0) {
                getMessagesStorage().K1(j3, j);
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
            SharedPreferences.Editor edit2 = wp7.w1(i).c4.edit();
            if (x) {
                edit2.remove("notify2_" + p);
            } else {
                edit2.putInt("notify2_" + p, 0);
            }
            if (this.j1 == 0) {
                getMessagesStorage().K1(j3, 0L);
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) getMessagesController().W.f(j3);
                if (dialog2 != null) {
                    dialog2.notify_settings = new TLRPC.TL_peerNotifySettings();
                }
            }
            edit2.apply();
        }
        m4();
        getNotificationsController().c0(j3, this.j1, true);
        b48Var.setChecked(z4);
        y4(true);
    }

    public final void r4() {
        b69 b69Var = this.R;
        if (b69Var == null || this.n6 == 0) {
            return;
        }
        int i = 0;
        if (b69Var.isAttachedToWindow()) {
            int max = Math.max(0, this.R.getTopPanelShift()) + (this.P5 ? an.M(44.0f) : 0);
            i = this.R.getParent() == this.a ? Math.max(0, max - Math.max(0, (int) this.R.getY())) : max;
        }
        int i2 = this.n6 + i;
        R3(i2, this.S5);
        R3(i2, this.l6);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        c06 c06Var = this.u0;
        if (c06Var != null) {
            c06Var.f = bundle.getString("path");
        }
    }

    @Override // sp3
    public final boolean s(yp3 yp3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, h2e h2eVar) {
        long j = ((ls7) arrayList.get(0)).a;
        Bundle m = rw2.m("scrollToTopOnResume", true);
        if (cm3.B(j)) {
            m.putInt("enc_id", (int) (4294967295L & j));
        } else if (cm3.D(j)) {
            m.putLong("user_id", j);
        } else if (cm3.y(j)) {
            m.putLong("chat_id", -j);
        }
        if (!getMessagesController().C(m, yp3Var, null, null)) {
            return false;
        }
        q28 notificationCenter = getNotificationCenter();
        int i3 = q28.s;
        notificationCenter.n(this, i3);
        getNotificationCenter().k(i3, new Object[0]);
        presentFragment(new qx1(m), true);
        removeSelfFromStack();
        getSendMessagesHelper().q0(voa.g(getMessagesController().b2(Long.valueOf(this.h1)), j, null, null, null, null, z2, i, i2));
        if (!TextUtils.isEmpty(charSequence)) {
            xoa.Z(k5.a(this.currentAccount), charSequence, j, 0L, z2, i, i2);
        }
        return true;
    }

    public final int s2() {
        return k2() == 0 ? an.M(168.0f) : an.M(152.0f);
    }

    public final void s3() {
        String str;
        TLRPC.UserFull userFull;
        try {
            if (this.h1 != 0) {
                TLRPC.User b2 = getMessagesController().b2(Long.valueOf(this.h1));
                if (b2 == null) {
                    return;
                }
                if (this.J2 == null || (userFull = this.z2) == null || TextUtils.isEmpty(userFull.about)) {
                    str = String.format("https://" + getMessagesController().S2 + "/%s", nee.p(b2));
                } else {
                    str = String.format("%s https://" + getMessagesController().S2 + "/%s", this.z2.about, nee.p(b2));
                }
            } else if (this.i1 != 0) {
                TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(this.i1));
                if (O0 == null) {
                    return;
                }
                TLRPC.ChatFull chatFull = this.y2;
                if (chatFull == null || TextUtils.isEmpty(chatFull.about)) {
                    str = String.format("https://" + getMessagesController().S2 + "/%s", xg2.K(O0, false));
                } else {
                    str = String.format("%s\nhttps://" + getMessagesController().S2 + "/%s", this.y2.about, xg2.K(O0, false));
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
            startActivityForResult(Intent.createChooser(intent, oo6.M0(2131752925, null)), 500);
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    public final void s4() {
        if (this.S5 == null || this.l6 == null) {
            return;
        }
        b69 b69Var = this.R;
        boolean z = b69Var != null && b69Var.getParent() == this.a && this.R.isAttachedToWindow();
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
        c06 c06Var = this.u0;
        if (c06Var == null || (str = c06Var.f) == null) {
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
        o3b o3bVar = this.simpleActionBar;
        if (o3bVar != null) {
            o3bVar.setAlpha(f);
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.getBackButton().setTranslationX(an.V1(z2(an.M(2.0f), 2, this.actionBar.getBackButton()), an.M(2.0f), f));
        }
        if (this.M1 == 2) {
            this.i0.setProgressToExpand(f);
            b59 b59Var = this.d0;
            if (b59Var != null) {
                b59Var.setParentExpanded(f);
            }
            N3(f);
            ib9 ib9Var = this.f0;
            if (ib9Var != null) {
                ib9Var.setParentExpanded(f);
            }
            tdb tdbVar = this.W;
            if (tdbVar != null) {
                tdbVar.setParentExpanded(f);
            }
            e4();
            x4();
        }
        this.a.setAlpha(f);
        this.a.setTranslationX(an.M(48.0f) - (an.M(48.0f) * f));
        if (this.M1 != 2 || (u0 = this.v0) == 0) {
            if (this.h1 == 0) {
                if (xg2.S(this.currentAccount, this.i1)) {
                    boolean z = this.I2.megagroup;
                }
            }
            bqd bqdVar = this.D0;
            int[][] iArr = je0.L;
            u0 = fqd.u0(fqd.U6, bqdVar);
        }
        int i = this.l5;
        if (i == 0) {
            i = fqd.u0(fqd.m8, this.D0);
        }
        this.g1.setBackgroundColor(fr2.f(f, fr2.p(i, 0), u0));
        ivd ivdVar = this.p0;
        int f2 = fr2.f(f, i, u0);
        ivdVar.k = true;
        ivdVar.b.setColor(f2);
        if (this.B6 != null) {
            u02 = -1;
        } else {
            if (this.h1 == 0) {
                if (xg2.S(this.currentAccount, this.i1)) {
                    boolean z2 = this.I2.megagroup;
                }
            }
            bqd bqdVar2 = this.D0;
            int[][] iArr2 = je0.L;
            u02 = fqd.u0(fqd.a8, bqdVar2);
        }
        this.actionBar.L(fr2.f(this.W1, fqd.u0(fqd.p8, this.D0), u02), false);
        int u04 = this.B6 == null ? fqd.u0(fqd.ei, this.D0) : -1;
        int u05 = fqd.u0(fqd.u8, this.D0);
        cv1 cv1Var = this.f;
        if (cv1Var != null && this.M1 != 2) {
            cv1Var.setTextColor(fr2.f(f, u05, u04));
        }
        boolean[] zArr = this.N0;
        if (zArr[0]) {
            u03 = fqd.u0(fqd.ki, this.D0);
        } else {
            if (this.h1 == 0) {
                if (xg2.S(this.currentAccount, this.i1)) {
                    boolean z3 = this.I2.megagroup;
                }
            }
            bqd bqdVar3 = this.D0;
            int[][] iArr3 = je0.L;
            u03 = fqd.u0(fqd.b8, bqdVar3);
        }
        int u06 = fqd.u0(zArr[0] ? fqd.ja : fqd.v8, this.D0);
        q69 q69Var = this.r;
        if (q69Var != null && this.M1 != 2) {
            q69Var.setTextColor(fr2.f(f, u06, N1(u03, Boolean.valueOf(zArr[0]))));
        }
        this.T1 = this.V1 * f;
        long j = this.h1;
        if (j == 0) {
            j = this.i1;
        }
        bqd bqdVar4 = this.D0;
        int[][] iArr4 = je0.L;
        int u07 = fqd.u0(fqd.j8[je0.d(j)], bqdVar4);
        long j2 = this.h1;
        if (j2 == 0) {
            j2 = this.i1;
        }
        int c = je0.c(j2);
        if (u07 != c) {
            this.t0.g(fr2.f(f, c, u07));
            this.i0.invalidate();
        }
        int i2 = this.m5;
        if (i2 != 0) {
            setNavigationBarColor(fr2.f(f, i2, getNavigationBarColor()));
        }
        this.g1.invalidate();
        k3(true);
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        w79 w79Var = this.x6;
        if (w79Var != null) {
            w79Var.invalidate();
        }
        if (a() > 0) {
            o69 o69Var = this.i0;
            if (o69Var != null) {
                o69Var.setProgressToStoriesInsets(this.W1);
            }
            r69 r69Var = this.y0;
            if (r69Var != null) {
                r69Var.setProgressToStoriesInsets(this.W1);
            }
            sa9 sa9Var = this.z0;
            if (sa9Var != null) {
                sa9Var.setProgressToStoriesInsets(this.W1);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setParentLayout(ww5 ww5Var) {
        super.setParentLayout(ww5Var);
        w94 w94Var = this.b2;
        if (w94Var != null) {
            w94Var.h();
            this.b2 = null;
        }
        if (ww5Var == null || ww5Var.getParentActivity() == null) {
            return;
        }
        this.b2 = new w94(ww5Var.getParentActivity().getWindow(), new c59(this, (byte) 0));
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
            presentFragment(new ig9(bundle));
            return;
        }
        if (view2.getTag() == null || ((Integer) view2.getTag()).intValue() != this.Y2) {
            return;
        }
        if (this.h1 == getUserConfig().e()) {
            presentFragment(new PremiumPreviewFragment(0, "my_profile_gift"));
        } else if (nee.c(this.z2)) {
            w50.w(oo6.a0(null, null, 2131743191, cm3.s(this.h1)), w51.b0(this), R.raw.error, 36);
        } else {
            showDialog(new w85(getParentActivity(), this.currentAccount, this.h1, null, null));
        }
    }

    public final void t4() {
        if (this.simpleActionBar == null || this.X5 == null) {
            return;
        }
        y89 y89Var = this.a6;
        if (y89Var != null) {
            float t2 = t2();
            if (y89Var.m != t2) {
                y89Var.m = t2;
                y89Var.b();
            }
        }
        int f = fr2.f(t2(), this.T5, fqd.u0(fqd.A6, this.D0));
        if (this.W5 != f) {
            this.W5 = f;
            this.simpleActionBar.d0(f, false);
        }
        int l = this.Y5.l();
        if (this.c6 != l) {
            this.c6 = l;
            this.simpleActionBar.i0();
        }
    }

    public final float u2(float f, float f2) {
        this.Q6 = f;
        this.S6 = f2;
        byte b = this.M1;
        float l = Utilities.l(b == 2 ? 1.0f : (this.W1 >= 1.0f || b == 0) ? this.o2 : 0.0f);
        tdb tdbVar = this.W;
        return Math.max(0.0f, (B2() + this.D5) * l) + jl4.z(1.0f, l, f2 * (tdbVar != null ? tdbVar.getVisibilityFactor() : 0.0f), f);
    }

    public final void u3() {
        qi9 qi9Var;
        if (this.h1 == 0) {
            z3();
            return;
        }
        if (this.u0 == null) {
            y3();
            return;
        }
        TLRPC.User b2 = wp7.w1(this.currentAccount).b2(Long.valueOf(aee.h(this.currentAccount).e()));
        if (b2 == null) {
            b2 = aee.h(this.currentAccount).f();
        }
        if (b2 != null) {
            c06 c06Var = this.u0;
            TLRPC.UserProfilePhoto userProfilePhoto = b2.photo;
            c06Var.n((userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) ? false : true, new xi6(this, (byte) 26), new aq8(this, (byte) 3), 0);
            this.Y.I(0);
            this.Y.L(43);
            this.Z.I(0);
            this.Z.L(43);
            b59 b59Var = this.d0;
            if (b59Var != null) {
                y49 i = b59.i(14, b59Var.a);
                if (i != null && (qi9Var = i.k) != null) {
                    qi9Var.start();
                }
            } else {
                this.s.d();
            }
            ymd ymdVar = this.Q2;
            if (ymdVar != null) {
                ymdVar.getImageView().d();
            }
        }
    }

    public final void u4(boolean z) {
        b69 b69Var;
        if (this.W0 != null) {
            boolean z2 = false;
            boolean z3 = !this.j6 && ((b69Var = this.R) == null || !b69Var.u0());
            boolean z4 = this.t2;
            S3(this.T0, z3 && !z4 && this.P0, z);
            S3(this.U0, z3 && !z4 && this.Q0, z);
            S3(this.V0, z3 && this.R0, z);
            b69 b69Var2 = this.R;
            boolean z5 = (b69Var2 == null || b69Var2.h == null || !b69Var2.h0(b69Var2.getClosestTab()) || this.R.u0()) ? false : true;
            S3(this.W0, z3, z && !z5);
            b69 b69Var3 = this.R;
            if (b69Var3 != null) {
                boolean z6 = this.j6;
                if (z && !z5) {
                    z2 = true;
                }
                if (b69Var3.f2 != z6) {
                    b69Var3.f2 = z6;
                    b69Var3.B(z, z2);
                }
            }
        }
    }

    @Override // jza
    public final boolean v() {
        return this.w6;
    }

    public final float v2(float f) {
        this.T6 = f;
        byte b = this.M1;
        return jl4.z(1.0f, Utilities.l(b == 2 ? 1.0f : (this.W1 >= 1.0f || b == 0) ? this.o2 : 0.0f), this.W != null ? this.W.getVisibilityFactor() * an.M(3.0f) : 0.0f, f);
    }

    public final void v3() {
        Bundle m = rw2.m("addToGroup", true);
        m.putLong("chatId", this.I2.id);
        to5 to5Var = new to5(m);
        TLRPC.ChatFull chatFull = this.y2;
        to5Var.M = chatFull;
        if (chatFull != null && chatFull.participants != null) {
            dv6 dv6Var = new dv6();
            for (int i = 0; i < this.y2.participants.participants.size(); i++) {
                dv6Var.k(this.y2.participants.participants.get(i).user_id, null);
            }
            to5Var.N = dv6Var;
        }
        to5Var.y = new c59(this, (byte) 9);
        presentFragment(to5Var);
    }

    public final void v4() {
        TLRPC.User b2;
        if (!this.v1 || this.a1 == null || this.Z0 == null || (b2 = getMessagesController().b2(Long.valueOf(this.h1))) == null) {
            return;
        }
        boolean z = nee.p(b2) != null;
        this.a1.setIcon(z ? R.drawable.menu_username_change : R.drawable.menu_username_set);
        this.a1.setText(oo6.M0(z ? 2131746184 : 2131746183, null));
        this.Z0.setVisibility(nee.p(b2) == null ? 8 : 0);
    }

    @Override // sp3
    public final boolean w(yp3 yp3Var) {
        return false;
    }

    public final w83 w2() {
        w83 w83Var = this.N;
        if (w83Var != null) {
            return w83Var;
        }
        Drawable mutate = getParentActivity().getDrawable(R.drawable.msg_premium_liststar).mutate();
        this.H = mutate;
        mutate.setColorFilter(fqd.u0(fqd.ii, this.D0), PorterDuff.Mode.MULTIPLY);
        w83 w83Var2 = new w83(this.H, getParentActivity().getDrawable(R.drawable.msg_premium_prolfilestar).mutate());
        this.N = w83Var2;
        return w83Var2;
    }

    public final void w3() {
        if (getParentActivity() == null) {
            return;
        }
        new nc(getParentActivity(), this.currentAccount, new e59(this, (byte) 0), this.D0).show();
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
            d69 d69Var = this.a;
            if (d69Var.K) {
                d69Var.post(new hj8((byte) 2, (Object) this, z));
                return;
            }
            return;
        }
        o79 o79Var = new o79(this);
        o79Var.a = this.R2;
        o79Var.e(o79Var.b);
        ArrayList arrayList = o79Var.d;
        arrayList.clear();
        ArrayList arrayList2 = o79Var.e;
        arrayList2.clear();
        arrayList.addAll(this.c5);
        arrayList2.addAll(this.d5);
        o79Var.f = this.F4;
        o79Var.g = this.G4;
        if (z) {
            z4(false);
        }
        G3();
        C4();
        o79Var.e(o79Var.c);
        try {
            oae.b(o79Var, true).c(this.d);
        } catch (Exception e) {
            lk4.g(e, true);
            this.d.f();
        }
        int i = this.F6;
        if (i >= 0) {
            this.c.g1(i, this.G6 - this.a.getPaddingTop());
        }
        an.a4(this.a);
    }

    @Override // iw6
    public final void x() {
        this.a.E0(0);
    }

    public final float x2() {
        vb2 r;
        j4b titleTextView;
        i22 i22Var = this.v5;
        if (i22Var == null || i22Var.r() == null || this.f == null || this.r == null || (titleTextView = (r = this.v5.r()).getTitleTextView()) == null || !(r.getSubtitleTextView() instanceof j4b)) {
            return 0.0f;
        }
        j4b j4bVar = (j4b) r.getSubtitleTextView();
        View A2 = A2();
        RectF rectF = this.z6;
        if (!tne.c(titleTextView, A2, rectF)) {
            return 0.0f;
        }
        float textOffsetY = rectF.top + titleTextView.getTextOffsetY();
        if (tne.c(j4bVar, A2, rectF)) {
            return ((rectF.top + j4bVar.getTextOffsetY()) - textOffsetY) - ((D2(this.r) + this.r.getY()) - (D2(this.f) + this.f.getY()));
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
        TLRPC.Chat O0;
        TLRPC.ChatPhoto chatPhoto;
        TLRPC.FileLocation fileLocation;
        TLRPC.VideoSize z2;
        TLRPC.ChatFull chatFull;
        TLRPC.FileLocation fileLocation2;
        TLRPC.VideoSize z3;
        TLRPC.UserFull userFull;
        TLRPC.Photo photo;
        if (this.a.getScrollState() != 1 || z) {
            p69 p69Var = this.r0;
            int realPosition = p69Var != null ? p69Var.getRealPosition() : 0;
            p69 p69Var2 = this.r0;
            mz5 mz5Var = null;
            mz5 G = p69Var2 != null ? p69Var2.G(realPosition) : null;
            p69 p69Var3 = this.r0;
            TLRPC.Photo F = p69Var3 != null ? p69Var3.F(realPosition) : null;
            long j = this.h1;
            b79 b79Var = this.z5;
            if (j == 0) {
                if (this.i1 == 0 || (chatPhoto = (O0 = getMessagesController().O0(Long.valueOf(this.i1))).photo) == null || chatPhoto.photo_big == null) {
                    return;
                }
                PhotoViewer.s0().U1(null, this, null);
                TLRPC.ChatPhoto chatPhoto2 = O0.photo;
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
                if (F != null && !F.video_sizes.isEmpty() && (z2 = gk4.z(1000, F.video_sizes)) != null) {
                    mz5Var = mz5.j(z2, F);
                }
                PhotoViewer.s0().n1(null, fileLocation3, G, mz5Var, null, null, null, 0, b79Var, null, 0L, 0L, 0L, true, null, null);
                return;
            }
            TLRPC.User b2 = getMessagesController().b2(Long.valueOf(this.h1));
            TLRPC.UserProfilePhoto userProfilePhoto = b2.photo;
            if (userProfilePhoto == null || userProfilePhoto.photo_big == null) {
                return;
            }
            PhotoViewer.s0().U1(null, this, null);
            TLRPC.UserProfilePhoto userProfilePhoto2 = b2.photo;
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
            if (F != null && !F.video_sizes.isEmpty() && (z3 = gk4.z(1000, F.video_sizes)) != null) {
                mz5Var = mz5.j(z3, F);
            }
            PhotoViewer.s0().n1(null, fileLocation4, G, mz5Var, null, null, null, 0, b79Var, null, 0L, 0L, 0L, true, null, null);
        }
    }

    public final void x4() {
        if (this.f0 == null || this.r == null) {
            return;
        }
        int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + (this.actionBar.getOccupyStatusBar() ? an.m : 0);
        boolean z = this.J1;
        if (z && this.M1 == 2 && this.b0 != null) {
            this.f0.setAlpha(this.W1);
            this.f0.f(an.M(74.0f) + this.a.getMeasuredWidth(), k2() - an.M(74.0f));
            return;
        }
        if (z) {
            this.f0.setAlpha(this.W1);
        }
        float f = currentActionBarHeight;
        float M = this.T1 + f + an.M(74.0f);
        float min = Math.min(k2(), M - f);
        this.f0.f(M - min, min - an.M(74.0f));
    }

    public final float y2(int i) {
        View subtitleTextView;
        j4b j4bVar;
        i22 i22Var = this.v5;
        if (i22Var == null || (i22Var instanceof qx1) || i22Var.r() == null) {
            return 1.0f;
        }
        vb2 r = this.v5.r();
        if (i == 0) {
            subtitleTextView = r.getTitleTextView();
            j4bVar = this.f;
        } else {
            subtitleTextView = r.getSubtitleTextView();
            j4bVar = this.r;
        }
        float textSize = j4bVar.getPaint().getTextSize();
        if (!(subtitleTextView instanceof j4b) || textSize <= 0.0f) {
            return 1.0f;
        }
        return ((j4b) subtitleTextView).getPaint().getTextSize() / textSize;
    }

    public final void y3() {
        TLRPC.User b2;
        if (this.h1 == 0 || i2() || (b2 = getMessagesController().b2(Long.valueOf(this.h1))) == null || (b2 instanceof TLRPC.TL_userEmpty)) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", this.h1);
        if (getMessagesController().C(bundle, this, null, null)) {
            boolean z = this.arguments.getBoolean("removeFragmentOnChatOpen", true);
            if (!an.S1() && z) {
                q28 notificationCenter = getNotificationCenter();
                int i = q28.s;
                notificationCenter.n(this, i);
                getNotificationCenter().k(i, new Object[0]);
            }
            int i2 = getArguments().getInt("nearby_distance", -1);
            if (i2 >= 0) {
                bundle.putInt("nearby_distance", i2);
            }
            qx1 qx1Var = new qx1(bundle);
            c57 mediaDataController = getMediaDataController();
            TLRPC.Document document = mediaDataController.C0;
            mediaDataController.q1();
            qx1Var.ka = document;
            qx1Var.la = false;
            presentFragment(qx1Var, z);
            if (!an.S1() || this.M0) {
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
        c89 c89Var;
        if (z && (i = this.R3) >= 0 && (c89Var = this.d) != null) {
            c89Var.g(i);
        }
        b59 b59Var = this.d0;
        if (b59Var == null || this.v1) {
            return;
        }
        SharedPreferences sharedPreferences = wp7.w1(this.currentAccount).c4;
        long j = this.l1;
        if (j == 0) {
            j = this.h1;
            if (j == 0) {
                j = -this.i1;
            }
        }
        long j2 = j;
        boolean z2 = false;
        String p = o48.p(j2, this.j1, false);
        boolean contains = sharedPreferences.contains("notify2_" + p);
        int g = cz6.g("notify2_", p, sharedPreferences, 0);
        int g2 = cz6.g("notifyuntil_", p, sharedPreferences, 0);
        if (g != 3 || g2 == Integer.MAX_VALUE) {
            if (g == 0) {
                if (!contains) {
                    z2 = getNotificationsController().x(j2, null, false, false);
                }
                z2 = true;
            }
        }
        b59Var.setNotifications(z2);
    }

    public final float z2(float f, int i, View view) {
        float left;
        int paddingLeft;
        i22 i22Var = this.v5;
        if (i22Var != null && ((!(i22Var instanceof qx1) || i != 2) && this.fragmentView != null && (view.getParent() instanceof View))) {
            vb2 r = this.v5.r();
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
                if (tne.c(view2, A2, rectF)) {
                    float f2 = rectF.left;
                    if (tne.c((View) view.getParent(), this.fragmentView, rectF)) {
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
            presentFragment(new qx1(bundle));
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
                TLRPC.User b2 = getMessagesController().b2(Long.valueOf(this.y2.participants.participants.get(i2).user_id));
                if (b2 != null && (userStatus = b2.status) != null && ((userStatus.expires > currentTime || b2.id == getUserConfig().e()) && b2.status.expires > 10000)) {
                    this.F2++;
                }
                this.G2.add(Integer.valueOf(i2));
                if (b2 != null) {
                    if (b2.bot) {
                        i = -110;
                    } else if (b2.self) {
                        i = 50000 + currentTime;
                    } else {
                        TLRPC.UserStatus userStatus2 = b2.status;
                        if (userStatus2 != null) {
                            i = userStatus2.expires;
                        }
                    }
                    i2 = cz6.f(i, i2, 1, arrayList);
                }
                i = TLObject.FLAG_31;
                i2 = cz6.f(i, i2, 1, arrayList);
            } else {
                try {
                    break;
                } catch (Exception e) {
                    lk4.g(e, true);
                }
            }
        }
        Collections.sort(this.G2, Comparator$-EL.reversed(Comparator$-CC.comparingInt(new iq1(arrayList, b))));
        if (z && this.d != null && this.F4 > 0) {
            an.a4(this.a);
        }
        if (this.R == null || this.V4 == -1) {
            return;
        }
        if ((this.G2.size() > 5 || this.e5 == 2) && this.e5 != 1) {
            this.R.n1(this.G2, this.y2);
        }
    }

    @Override // iw6
    public final void J() {
    }

    @Override // b06
    public final void a0() {
    }

    public ProfileActivity(Bundle bundle) {
        this(bundle, null);
    }
}
